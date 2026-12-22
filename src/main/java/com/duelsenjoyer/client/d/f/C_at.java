package com.duelsenjoyer.client.d.f;

import net.minecraft.world.level.material.FogType;

public final class C_at extends com.duelsenjoyer.client.d.C_b {
   private static C_at f_m;
   private final com.duelsenjoyer.client.e.C_o<Double> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;

   public C_at() {
      super(
         com.duelsenjoyer.client.d.C_a.f_e,
         "static-fov",
         "Static FOV",
         "A fixed field of view up to 140 - no more FOV changes from sprinting, effects or bows."
      );
      f_m = this;
      this.f_j = false;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("fov")
            .c("FOV")
            .d("Field of view in degrees (vanilla allows 30 - 110).")
            .a(Double.valueOf(100.0))
            .a(30.0, 140.0)
            .b(30.0, 140.0)
            .a(0)
            .c()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("underwater-squeeze")
            .d("Keeps the slight vanilla FOV squeeze under water / in lava. Off = always exactly the value above.")
            .a(false)
            .a()
      );
   }

   public static float a(float var0) {
      C_at var1 = f_m;
      if (var1 != null && var1.i()) {
         float var2 = var1.f_n.get().floatValue();
         if (var1.f_o.get() && var1.f_a.gameRenderer != null) {
            FogType var3 = var1.f_a.gameRenderer.mainCamera().getFluidInCamera();
            if (var3 == FogType.WATER || var3 == FogType.LAVA) {
               double var4 = (Double)var1.f_a.options.fovEffectScale().get();
               var2 *= (float)(1.0 + -0.14285713 * var4);
            }
         }

         return var2;
      } else {
         return var0;
      }
   }
}
