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
         com.duelsenjoyer.client.module.Category.COMBAT,
         "pearl-catch",
         "Pearl Catch",
         "Catches your own ender pearl in mid-air: throws a wind charge right at the pearl (silent aim), the pearl hits it and you appear exactly there."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Catch");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Visual");
      this.f_m = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("catch-every-throw")
            .title("Catch Every Pearl")
            .description("Every ender pearl you throw while this is on gets caught when it is possible. Off = only pearls thrown with the key below.")
            .defaultValue(true)
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("catch-key")
            .title("Throw & Catch Key")
            .description("Throws an ender pearl where you look and the wind charge right after it.")
            .build()
      );
      this.f_o = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("catch-at"))
                     .title("Catch Point"))
                  .description(
                     "Highest = as high up as possible (near the top of the pearl's flight). Soonest = as early as possible, the most reliable. Distance = after the distance below."
                  ))
               .defaultValue(PearlCatch.I_a.Highest))
            .build()
      );
      this.f_p = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("catch-distance")
            .title("Catch Distance")
            .description("Distance: how far from you (blocks, horizontal) the pearl is caught.")
            .defaultValue(Double.valueOf(8.0))
            .range(2.0, 30.0)
            .sliderRange(2.0, 24.0)
            .decimalPlaces(1)
            .visible(() -> this.f_o.get() == PearlCatch.I_a.Distance)
            .build()
      );
      this.f_q = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("charges-from-inventory")
            .title("Items From Inventory")
            .description("Also uses wind charges (and pearls for the key) from your main inventory, swapped in and back.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("precision-margin")
            .title("Precision Margin")
            .description("How sure a catch must be before the wind charge is thrown. Higher = only very sure catches, lower = more attempts.")
            .defaultValue(Double.valueOf(0.1))
            .range(0.0, 0.35)
            .sliderRange(0.0, 0.3)
            .decimalPlaces(2)
            .build()
      );
      this.f_s = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-path")
            .title("Show Path")
            .description("Draws the pearl's path, the wind charge's line to it and where you will appear.")
            .defaultValue(true)
            .build()
      );
      this.f_t = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hints").title("Hints").description("Short messages above the hotbar (caught, missed, no wind charges ...).").defaultValue(true).build()
      );
      this.chatFeedback = false;
   }

   static com.duelsenjoyer.client.util.PlaceHelper.I_h a(PearlCatch.I_a var0) {
      return switch (var0) {
         case Highest -> com.duelsenjoyer.client.util.PlaceHelper.I_h.HIGHEST;
         case Soonest -> com.duelsenjoyer.client.util.PlaceHelper.I_h.SOONEST;
         case Distance -> com.duelsenjoyer.client.util.PlaceHelper.I_h.DISTANCE;
      };
   }

   @Override
   public void onActivate() {
      this.f_u.d();
      this.f_v = false;
   }

   @Override
   public void onDeactivate() {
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
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.a();
      this.f_u.e();
      LocalPlayer var2 = this.mc.player;
      boolean var3 = var2 != null && this.mc.gui.screen() == null && this.f_n.get().g();
      if (var3 && !this.f_v && !var2.isSpectator()) {
         this.f_u.a(var2.getYRot(), var2.getXRot(), false);
      }

      this.f_v = var3;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Pre var1) {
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
