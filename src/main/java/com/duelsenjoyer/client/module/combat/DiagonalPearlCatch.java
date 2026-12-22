package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class DiagonalPearlCatch extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_m;
   private final com.duelsenjoyer.client.setting.Setting<PearlCatch.I_a> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.util.PearlCatchEngine f_u = new com.duelsenjoyer.client.util.PearlCatchEngine();
   private boolean f_v;

   public DiagonalPearlCatch() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "diagonal-pearl-catch",
         "Diagonal Pearl Catch",
         "Press a key while looking where you want to go: throws a pearl that way and a wind charge right at it, so the pearl stops in mid-air and you appear there."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Catch");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Visual");
      this.f_m = var1.a(new com.duelsenjoyer.client.setting.KeybindSetting.I_a().b("launch-key").c("Launch Key").d("Press it while looking where you want to go.").a());
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("catch-at"))
                     .c("Catch Point"))
                  .d(
                     "Highest = as high up as possible (near the top of the pearl's flight). Soonest = as early as possible, the most reliable. Distance = after the distance below."
                  ))
               .a(PearlCatch.I_a.Distance))
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("catch-distance")
            .c("Catch Distance")
            .d("Distance: how far from you (blocks, horizontal) the pearl is caught.")
            .a(Double.valueOf(8.0))
            .a(2.0, 30.0)
            .b(2.0, 24.0)
            .a(1)
            .a(() -> this.f_n.get() == PearlCatch.I_a.Distance)
            .c()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("only-if-catchable")
            .c("Only When Catchable")
            .d("Only throws the pearl when a catch was found for it. Off = throws anyway and catches it if it becomes possible.")
            .a(true)
            .a()
      );
      this.f_q = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("charges-from-inventory")
            .c("Items From Inventory")
            .d("Also uses pearls and wind charges from your main inventory, swapped in and back.")
            .a(true)
            .a()
      );
      this.f_r = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("precision-margin")
            .c("Precision Margin")
            .d("How sure a catch must be before the wind charge is thrown. Higher = only very sure catches, lower = more attempts.")
            .a(Double.valueOf(0.1))
            .a(0.0, 0.35)
            .b(0.0, 0.3)
            .a(2)
            .c()
      );
      this.f_s = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("show-path")
            .c("Show Path")
            .d("Draws the pearl's path, the wind charge's line to it and where you will appear.")
            .a(true)
            .a()
      );
      this.f_t = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hints")
            .c("Hints")
            .d("Short messages above the hotbar (caught, missed, no catch possible ...).")
            .a(true)
            .a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_u.d();
      this.f_v = false;
   }

   @Override
   public void h() {
      this.f_u.d();
   }

   private void a() {
      this.f_u.f_g = false;
      this.f_u.f_e = PearlCatch.a(this.f_n.get());
      this.f_u.f_f = this.f_o.get();
      this.f_u.f_a = this.f_q.get();
      this.f_u.f_d = this.f_r.get();
      this.f_u.f_b = this.f_s.get();
      this.f_u.f_c = this.f_t.get();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      this.a();
      this.f_u.e();
      LocalPlayer var2 = this.f_a.player;
      boolean var3 = var2 != null && this.f_a.gui.screen() == null && this.f_m.get().g();
      if (var3 && !this.f_v && !this.f_u.b() && !var2.isSpectator()) {
         this.f_u.a(var2.getYRot(), Mth.clamp(var2.getXRot(), -89.5F, 89.5F), this.f_p.get());
      }

      this.f_v = var3;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_a var1) {
      this.f_u.f();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      this.f_u.a(var1);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      this.f_u.a(var1);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      this.f_u.a(var1);
   }
}
