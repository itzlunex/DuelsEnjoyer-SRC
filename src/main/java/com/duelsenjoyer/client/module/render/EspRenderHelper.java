package com.duelsenjoyer.client.module.render;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

final class EspRenderHelper {
   private EspRenderHelper() {
   }

   static LivingEntity a() {
      LivingEntity var0 = com.duelsenjoyer.client.module.combat.KillAura.a();
      if (var0 == null) {
         var0 = com.duelsenjoyer.client.module.combat.SilentAim.a();
      }

      return var0 != null && var0.isAlive() && !var0.isRemoved() ? var0 : null;
   }

   static boolean a(Entity var0) {
      return var0 != null && var0 == a();
   }

   static float b() {
      return 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 260.0);
   }
}
