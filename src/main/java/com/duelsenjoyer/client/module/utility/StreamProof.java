package com.duelsenjoyer.client.module.utility;

import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;

public final class StreamProof extends com.duelsenjoyer.client.module.Module {
   private static StreamProof f_m;
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hide-client-hud")
            .d("Also keeps the client HUD (info HUD, target HUD, notifications ...) out of the stream.")
            .a(true)
            .a()
      );

   public StreamProof() {
      super(
         com.duelsenjoyer.client.module.Category.f_a,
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
