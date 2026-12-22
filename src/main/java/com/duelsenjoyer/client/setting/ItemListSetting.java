package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class ItemListSetting extends CollectionSetting<Item, List<Item>> {
   public final Predicate<Item> f_a;

   private ItemListSetting(String var1, String var2, String var3, List<Item> var4, Consumer<List<Item>> var5, Setting.I_a var6, Predicate<Item> var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   private boolean testItem(Item var1) {
      if (this.f_a == null) {
         return true;
      }

      try {
         return this.f_a.test(var1);
      } catch (RuntimeException var3) {
         return true;
      }
   }

   protected List<Item> a(List<Item> var1) {
      return new ArrayList<>(var1);
   }

   public String a(Item var1) {
      return BuiltInRegistries.ITEM.getKey(var1).toString();
   }

   public Item b(String var1) {
      Identifier var2 = Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT).replace(' ', '_'));
      if (var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         Item var3 = (Item)BuiltInRegistries.ITEM.getValue(var2);
         return var3 != Items.AIR && this.b(var3) ? var3 : null;
      } else {
         return null;
      }
   }

   @Override
   public Item a(String var1) {
      return this.b(var1);
   }

   @Override
   public List<Item> a() {
      ArrayList<Item> var1 = new ArrayList<>();
      Stream<Item> var2 = BuiltInRegistries.ITEM.stream();

      for (Item var4 : (Iterable<Item>)var2::iterator) {
         if (var4 != Items.AIR && this.testItem(var4)) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static final class I_a extends Setting.I_b<ItemListSetting.I_a, List<Item>, ItemListSetting> {
      private Predicate<Item> f_g;

      public I_a() {
         super(new ArrayList<>());
      }

      public ItemListSetting.I_a a(Item... var1) {
         return this.a(new ArrayList<>(Arrays.asList(var1)));
      }

      public ItemListSetting.I_a a(Predicate<Item> var1) {
         this.f_g = var1;
         return this;
      }

      public ItemListSetting a() {
         return new ItemListSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public ItemListSetting b() {
         return this.a();
      }
   }
}
