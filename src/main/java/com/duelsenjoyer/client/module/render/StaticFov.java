package com.duelsenjoyer.client.module.render;

import net.minecraft.world.level.material.FogType;

public final class StaticFov extends com.duelsenjoyer.client.module.Module {
   private static StaticFov f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;

   public StaticFov() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "static-fov",
         "Static FOV",
         "A fixed field of view up to 140 - no more FOV changes from sprinting, effects or bows."
      );
      f_m = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fov")
            .title("FOV")
            .description("Field of view in degrees (vanilla allows 30 - 110).")
            .defaultValue(Double.valueOf(100.0))
            .range(30.0, 140.0)
            .sliderRange(30.0, 140.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("underwater-squeeze")
            .description("Keeps the slight vanilla FOV squeeze under water / in lava. Off = always exactly the value above.")
            .defaultValue(false)
            .build()
      );
   }

   public static float a(float var0) {
      StaticFov var1 = f_m;
      if (var1 != null && var1.isActive()) {
         float var2 = var1.f_n.get().floatValue();
         if (var1.f_o.get() && var1.mc.gameRenderer != null) {
            FogType var3 = var1.mc.gameRenderer.mainCamera().getFluidInCamera();
            if (var3 == FogType.WATER || var3 == FogType.LAVA) {
               double var4 = (Double)var1.mc.options.fovEffectScale().get();
               var2 *= (float)(1.0 + -0.14285713 * var4);
            }
         }

         return var2;
      } else {
         return var0;
      }
   }
}
