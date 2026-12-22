package com.duelsenjoyer.client.module.render;

public final class NoOverlay extends com.duelsenjoyer.client.module.Module {
   private static NoOverlay f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;

   public NoOverlay() {
      super(
         com.duelsenjoyer.client.module.Category.f_e,
         "no-overlay",
         "No Overlay",
         "Removes the dark overlay when your head is inside a block, so you can see through it. Optionally also the fire and underwater overlays."
      );
      f_m = this;
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("in-wall")
            .c("In Wall")
            .d("Hides the block texture covering your screen when your head is inside a block.")
            .a(true)
            .a()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("fire").c("Fire").d("Hides the flames on your screen while you burn.").a(false).a());
      this.f_p = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("water").c("Water").d("Hides the underwater overlay texture.").a(false).a());
   }

   private static NoOverlay d() {
      NoOverlay var0 = f_m;
      return var0 != null && var0.i() ? var0 : null;
   }

   public static boolean a() {
      NoOverlay var0 = d();
      return var0 != null && var0.f_n.get();
   }

   public static boolean b() {
      NoOverlay var0 = d();
      return var0 != null && var0.f_o.get();
   }

   public static boolean c() {
      NoOverlay var0 = d();
      return var0 != null && var0.f_p.get();
   }
}
