package com.duelsenjoyer.client.d.f;

import net.minecraft.world.entity.Entity;

public final class C_ad {
   private C_ad() {
   }

   public static int a(Entity var0) {
      int var1 = C_k.a(var0);
      if (var1 != -1) {
         return var1;
      }

      var1 = C_af.a(var0);
      if (var1 != -1) {
         return var1;
      }

      var1 = C_w.a(var0);
      return var1 != -1 ? var1 : C_y.a(var0);
   }
}
