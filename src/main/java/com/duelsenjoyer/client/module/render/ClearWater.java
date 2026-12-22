package com.duelsenjoyer.client.module.render;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.material.FogType;

public final class ClearWater extends com.duelsenjoyer.client.module.Module {
   private static ClearWater f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;

   public ClearWater() {
      super(
         com.duelsenjoyer.client.module.Category.f_e,
         "clear-water",
         "Clear Water",
         "Crystal clear view under water: no water fog and no blue overlay while your camera is submerged."
      );
      f_m = this;
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("no-water-fog")
            .c("No Water Fog")
            .d("Removes the fog under water, so you see as far as your render distance.")
            .a(true)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("no-water-overlay")
            .c("No Water Overlay")
            .d("Hides the blue water texture that covers your screen under water.")
            .a(true)
            .a()
      );
   }

   private static ClearWater c() {
      ClearWater var0 = f_m;
      return var0 != null && var0.i() ? var0 : null;
   }

   public static boolean a() {
      ClearWater var0 = c();
      if (var0 != null && var0.f_n.get()) {
         Minecraft var1 = Minecraft.getInstance();
         return var1.gameRenderer != null && var1.gameRenderer.mainCamera() != null && var1.gameRenderer.mainCamera().getFluidInCamera() == FogType.WATER;
      } else {
         return false;
      }
   }

   public static boolean b() {
      ClearWater var0 = c();
      return var0 != null && var0.f_o.get();
   }
}
