package com.duelsenjoyer.client.module.utility;

import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;

public final class StreamProof extends com.duelsenjoyer.client.module.Module {
   private static StreamProof f_m;
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-client-hud")
            .description("Also keeps the client HUD (info HUD, target HUD, notifications ...) out of the stream.")
            .defaultValue(true)
            .build()
      );

   public StreamProof() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "stream-proof",
         "Windows only. You still see the menu, but OBS, Discord and recordings only show the game. Use windowed or borderless, not fullscreen."
      );
      this.runInMainMenu = true;
      this.chatFeedback = false;
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.isActive();
   }

   public static boolean b() {
      return f_m != null && f_m.f_o.get();
   }

   @Override
   public void onActivate() {
      if (Util.getPlatform() != OS.WINDOWS) {
         this.warning("Only works on Windows 10 (2004+) and 11.");
      }
   }
}
