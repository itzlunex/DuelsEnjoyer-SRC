package com.duelsenjoyer.client.module.render;

import java.util.function.Function;

public final class Optimization extends com.duelsenjoyer.client.module.Module {
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_m;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   public final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;

   public Optimization() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "optimization",
         "Cleans up your screen and saves frames: hides distracting overlays, camera effects, weather and explosion particles."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Overlays");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Screen");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("World");
      this.f_m = var1.add(a("fire", "Hides the flames in front of your eyes while you burn.", true));
      this.f_n = var1.add(a("water", "Hides the blue tint while your head is under water.", true));
      this.f_o = var1.add(a("in-wall", "Hides the block texture when your head is inside a block.", true));
      this.f_p = var1.add(a("pumpkin", "Hides the carved pumpkin and powder snow overlay.", true));
      this.f_q = var1.add(a("portal", "Hides the purple swirl inside a Nether portal.", true));
      this.f_r = var1.add(a("nausea", "Removes the wobbly nausea distortion.", true));
      this.f_s = var1.add(a("spyglass", "Hides the dark spyglass frame (the zoom stays).", false));
      this.f_t = var2.add(a("vignette", "Removes the dark shading at the screen edges.", true));
      this.f_u = var2.add(a("hurt-cam", "Stops the camera from shaking when you take damage.", true));
      this.f_v = var2.add(a("totem", "Hides the big totem animation when a totem pops.", false));
      this.f_w = var2.add(a("boss-bar", "Hides boss bars at the top of the screen.", false));
      this.f_x = var2.add(a("scoreboard", "Hides the scoreboard on the right side.", false));
      this.f_y = var3.add(a("weather", "Removes rain, snow and the darker sky during storms.", true));
      this.f_z = var3.add(a("explosions", "Hides explosion particles from TNT, crystals, anchors and creepers.", true));
   }

   private static com.duelsenjoyer.client.setting.Setting<Boolean> a(String var0, String var1, boolean var2) {
      return new com.duelsenjoyer.client.setting.BoolSetting.Builder().name(var0).description(var1).defaultValue(var2).build();
   }

   public static boolean a(Function<Optimization, com.duelsenjoyer.client.setting.Setting<Boolean>> var0) {
      Optimization var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(Optimization.class);
      return var1 != null && var1.isActive() && (Boolean)((com.duelsenjoyer.client.setting.Setting)var0.apply(var1)).get();
   }
}
