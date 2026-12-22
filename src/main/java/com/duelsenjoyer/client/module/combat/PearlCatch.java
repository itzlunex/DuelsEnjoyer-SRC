package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;

public final class PearlCatch extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_m;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_n;
   private final com.duelsenjoyer.client.setting.Setting<PearlCatch.I_a> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.util.PearlCatchEngine f_u = new com.duelsenjoyer.client.util.PearlCatchEngine();
   private boolean f_v;

   public PearlCatch() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "pearl-catch",
         "Pearl Catch",
         "Catches your own ender pearl in mid-air: throws a wind charge right at the pearl (silent aim), the pearl hits it and you appear exactly there."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Catch");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Visual");
      this.f_m = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("catch-every-throw")
            .c("Catch Every Pearl")
            .d("Every ender pearl you throw while this is on gets caught when it is possible. Off = only pearls thrown with the key below.")
            .a(true)
            .a()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.KeybindSetting.I_a()
            .b("catch-key")
            .c("Throw & Catch Key")
            .d("Throws an ender pearl where you look and the wind charge right after it.")
            .a()
      );
      this.f_o = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("catch-at"))
                     .c("Catch Point"))
                  .d(
                     "Highest = as high up as possible (near the top of the pearl's flight). Soonest = as early as possible, the most reliable. Distance = after the distance below."
                  ))
               .a(PearlCatch.I_a.Highest))
            .a()
      );
      this.f_p = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("catch-distance")
            .c("Catch Distance")
            .d("Distance: how far from you (blocks, horizontal) the pearl is caught.")
            .a(Double.valueOf(8.0))
            .a(2.0, 30.0)
            .b(2.0, 24.0)
            .a(1)
            .a(() -> this.f_o.get() == PearlCatch.I_a.Distance)
            .c()
      );
      this.f_q = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("charges-from-inventory")
            .c("Items From Inventory")
            .d("Also uses wind charges (and pearls for the key) from your main inventory, swapped in and back.")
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
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("hints").c("Hints").d("Short messages above the hotbar (caught, missed, no wind charges ...).").a(true).a()
      );
      this.f_j = false;
   }

   static com.duelsenjoyer.client.util.PlaceHelper.I_h a(PearlCatch.I_a var0) {
      return switch (var0) {
         case Highest -> com.duelsenjoyer.client.util.PlaceHelper.I_h.HIGHEST;
         case Soonest -> com.duelsenjoyer.client.util.PlaceHelper.I_h.SOONEST;
         case Distance -> com.duelsenjoyer.client.util.PlaceHelper.I_h.DISTANCE;
      };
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
      this.f_u.f_g = this.f_m.get();
      this.f_u.f_e = a(this.f_o.get());
      this.f_u.f_f = this.f_p.get();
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
      boolean var3 = var2 != null && this.f_a.gui.screen() == null && this.f_n.get().g();
      if (var3 && !this.f_v && !var2.isSpectator()) {
         this.f_u.a(var2.getYRot(), var2.getXRot(), false);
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

   public enum I_a {
      Highest,
      Soonest,
      Distance;
   }
}
