package com.duelsenjoyer.client.d.f;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.material.FogType;

public final class C_e extends com.duelsenjoyer.client.d.C_b {
   private static C_e f_m;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;

   public C_e() {
      super(
         com.duelsenjoyer.client.d.C_a.f_e,
         "clear-water",
         "Clear Water",
         "Crystal clear view under water: no water fog and no blue overlay while your camera is submerged."
      );
      f_m = this;
      this.f_j = false;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("no-water-fog")
            .c("No Water Fog")
            .d("Removes the fog under water, so you see as far as your render distance.")
            .a(true)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("no-water-overlay")
            .c("No Water Overlay")
            .d("Hides the blue water texture that covers your screen under water.")
            .a(true)
            .a()
      );
   }

   private static C_e c() {
      C_e var0 = f_m;
      return var0 != null && var0.i() ? var0 : null;
   }

   public static boolean a() {
      C_e var0 = c();
      if (var0 != null && var0.f_n.get()) {
         Minecraft var1 = Minecraft.getInstance();
         return var1.gameRenderer != null && var1.gameRenderer.mainCamera() != null && var1.gameRenderer.mainCamera().getFluidInCamera() == FogType.WATER;
      } else {
         return false;
      }
   }

   public static boolean b() {
      C_e var0 = c();
      return var0 != null && var0.f_o.get();
   }
}
