package com.duelsenjoyer.client.module.render;

import net.minecraft.world.entity.Entity;

public final class EntityEspColorHelper {
   private EntityEspColorHelper() {
   }

   public static int a(Entity var0) {
      int var1 = EffectEsp.a(var0);
      if (var1 != -1) {
         return var1;
      }

      var1 = PlayerEsp.a(var0);
      if (var1 != -1) {
         return var1;
      }

      var1 = LootEsp.a(var0);
      return var1 != -1 ? var1 : MobEsp.a(var0);
   }
}
