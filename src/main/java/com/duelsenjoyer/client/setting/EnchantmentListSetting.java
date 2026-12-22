package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public final class EnchantmentListSetting extends CollectionSetting<ResourceKey<Enchantment>, Set<ResourceKey<Enchantment>>> {
   private EnchantmentListSetting(String var1, String var2, String var3, Set<ResourceKey<Enchantment>> var4, Consumer<Set<ResourceKey<Enchantment>>> var5, Setting.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   protected Set<ResourceKey<Enchantment>> a(Set<ResourceKey<Enchantment>> var1) {
      return new LinkedHashSet<>(var1);
   }

   public String a(ResourceKey<Enchantment> var1) {
      return var1.identifier().toString();
   }

   public ResourceKey<Enchantment> b(String var1) {
      Identifier var2 = Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT).replace(' ', '_'));
      return var2 == null ? null : ResourceKey.create(Registries.ENCHANTMENT, var2);
   }

   @Override
   public ResourceKey<Enchantment> a(String var1) {
      return this.b(var1);
   }

   @Override
   public List<ResourceKey<Enchantment>> a() {
      ArrayList var1 = new ArrayList();
      Minecraft var2 = Minecraft.getInstance();
      if (var2.level == null) {
         return var1;
      }

      Registry<Enchantment> var3 = var2.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);

      for (Identifier var5 : var3.keySet()) {
         var1.add(ResourceKey.create(Registries.ENCHANTMENT, var5));
      }

      return var1;
   }

   public static final class I_a extends Setting.I_b<EnchantmentListSetting.I_a, Set<ResourceKey<Enchantment>>, EnchantmentListSetting> {
      public I_a() {
         super(new LinkedHashSet<>());
      }

      public EnchantmentListSetting a() {
         return new EnchantmentListSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public EnchantmentListSetting b() {
         return this.a();
      }
   }
}
