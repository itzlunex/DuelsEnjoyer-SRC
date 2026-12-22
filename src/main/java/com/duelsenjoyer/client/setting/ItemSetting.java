package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class ItemSetting extends Setting<Item> {
   public final Predicate<Item> f_a;

   private ItemSetting(String var1, String var2, String var3, Item var4, Consumer<Item> var5, Setting.I_a var6, Predicate<Item> var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected boolean a(Item var1) {
      return this.f_a == null || this.f_a.test(var1);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(BuiltInRegistries.ITEM.getKey(this.f_k).toString());
   }

   @Override
   public void a(JsonElement var1) {
      Identifier var2 = Identifier.tryParse(var1.getAsString());
      if (var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         this.e((Item)BuiltInRegistries.ITEM.getValue(var2));
      }
   }

   public static final class I_a extends Setting.I_b<ItemSetting.I_a, Item, ItemSetting> {
      private Predicate<Item> f_g;

      public I_a() {
         super(Items.AIR);
      }

      public ItemSetting.I_a a(Predicate<Item> var1) {
         this.f_g = var1;
         return this;
      }

      public ItemSetting a() {
         return new ItemSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public ItemSetting b() {
         return this.a();
      }
   }
}
