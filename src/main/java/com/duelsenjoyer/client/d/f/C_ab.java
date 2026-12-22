package com.duelsenjoyer.client.d.f;

import java.util.function.Function;

public final class C_ab extends com.duelsenjoyer.client.d.C_b {
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_m;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_n;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_p;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_q;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_r;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_s;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_t;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_u;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_v;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_w;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_x;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_y;
   public final com.duelsenjoyer.client.e.C_o<Boolean> f_z;

   public C_ab() {
      super(
         com.duelsenjoyer.client.d.C_a.f_e,
         "optimization",
         "Cleans up your screen and saves frames: hides distracting overlays, camera effects, weather and explosion particles."
      );
      this.f_j = false;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a("Overlays");
      com.duelsenjoyer.client.e.C_q var2 = this.f_f.a("Screen");
      com.duelsenjoyer.client.e.C_q var3 = this.f_f.a("World");
      this.f_m = var1.a(a("fire", "Hides the flames in front of your eyes while you burn.", true));
      this.f_n = var1.a(a("water", "Hides the blue tint while your head is under water.", true));
      this.f_o = var1.a(a("in-wall", "Hides the block texture when your head is inside a block.", true));
      this.f_p = var1.a(a("pumpkin", "Hides the carved pumpkin and powder snow overlay.", true));
      this.f_q = var1.a(a("portal", "Hides the purple swirl inside a Nether portal.", true));
      this.f_r = var1.a(a("nausea", "Removes the wobbly nausea distortion.", true));
      this.f_s = var1.a(a("spyglass", "Hides the dark spyglass frame (the zoom stays).", false));
      this.f_t = var2.a(a("vignette", "Removes the dark shading at the screen edges.", true));
      this.f_u = var2.a(a("hurt-cam", "Stops the camera from shaking when you take damage.", true));
      this.f_v = var2.a(a("totem", "Hides the big totem animation when a totem pops.", false));
      this.f_w = var2.a(a("boss-bar", "Hides boss bars at the top of the screen.", false));
      this.f_x = var2.a(a("scoreboard", "Hides the scoreboard on the right side.", false));
      this.f_y = var3.a(a("weather", "Removes rain, snow and the darker sky during storms.", true));
      this.f_z = var3.a(a("explosions", "Hides explosion particles from TNT, crystals, anchors and creepers.", true));
   }

   private static com.duelsenjoyer.client.e.C_o<Boolean> a(String var0, String var1, boolean var2) {
      return new com.duelsenjoyer.client.e.C_c.I_a().b(var0).d(var1).a(var2).a();
   }

   public static boolean a(Function<C_ab, com.duelsenjoyer.client.e.C_o<Boolean>> var0) {
      C_ab var1 = com.duelsenjoyer.client.d.C_c.a().a(C_ab.class);
      return var1 != null && var1.i() && (Boolean)((com.duelsenjoyer.client.e.C_o)var0.apply(var1)).get();
   }
}
