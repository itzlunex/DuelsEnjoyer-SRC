package com.duelsenjoyer.client.module.combat;

public final class NoHitDelay extends com.duelsenjoyer.client.module.Module {
   private static NoHitDelay f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;

   public NoHitDelay() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "no-hit-delay",
         "No Hit Delay",
         "Removes the delay after missing a hit: you can click again instantly, and a miss no longer resets your attack charge (the server does not reset it either)."
      );
      f_m = this;
      this.f_n = this.settings
         .getDefaultGroup()
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("keep-charge-on-miss")
               .title("Keep Charge On Miss")
               .description("A swing into air does not reset your attack charge (matches the server, which never learns about the miss).")
               .defaultValue(true)
               .build()
         );
      this.chatFeedback = false;
   }

   private static NoHitDelay c() {
      NoHitDelay var0 = f_m;
      return var0 != null ? var0 : com.duelsenjoyer.client.module.ModuleManager.a().a(NoHitDelay.class);
   }

   public static boolean a() {
      NoHitDelay var0 = c();
      return var0 != null && var0.isActive();
   }

   public static boolean b() {
      NoHitDelay var0 = c();
      return var0 != null && var0.isActive() && var0.f_n.get();
   }
}
