package com.duelsenjoyer.client.module.render;

import net.minecraft.world.level.material.FogType;

public final class StaticFov extends com.duelsenjoyer.client.module.Module {
   private static StaticFov f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;

   public StaticFov() {
      super(
         com.duelsenjoyer.client.module.Category.f_e,
         "static-fov",
         "Static FOV",
         "A fixed field of view up to 140 - no more FOV changes from sprinting, effects or bows."
      );
      f_m = this;
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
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
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("underwater-squeeze")
            .d("Keeps the slight vanilla FOV squeeze under water / in lava. Off = always exactly the value above.")
            .a(false)
            .a()
      );
   }

   public static float a(float var0) {
      StaticFov var1 = f_m;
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
