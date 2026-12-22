package com.duelsenjoyer.client.d.b;

import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;

public final class C_q extends com.duelsenjoyer.client.d.C_b {
   private static C_q f_m;
   private final com.duelsenjoyer.client.e.C_q f_n = this.f_f.a();
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o = this.f_n
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("hide-client-hud")
            .d("Also keeps the client HUD (info HUD, target HUD, notifications ...) out of the stream.")
            .a(true)
            .a()
      );

   public C_q() {
      super(
         com.duelsenjoyer.client.d.C_a.f_a,
         "stream-proof",
         "Windows only. You still see the menu, but OBS, Discord and recordings only show the game. Use windowed or borderless, not fullscreen."
      );
      this.f_k = true;
      this.f_j = false;
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.i();
   }

   public static boolean b() {
      return f_m != null && f_m.f_o.get();
   }

   @Override
   public void g() {
      if (Util.getPlatform() != OS.WINDOWS) {
         this.b("Only works on Windows 10 (2004+) and 11.");
      }
   }
}
