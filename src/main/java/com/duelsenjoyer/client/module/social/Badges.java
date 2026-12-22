package com.duelsenjoyer.client.module.social;

public final class Badges extends com.duelsenjoyer.client.module.Module {
   private static Badges f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;

   public Badges() {
      super(
         com.duelsenjoyer.client.module.Category.MISC,
         "badges",
         "Badges",
         "Shows a badge next to the name of everyone who uses this client, and yours to them. Medias get their own badge and an animated name. While it is on, your player name is sent to the client server."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-mine")
            .title("Show My Badge")
            .description("Other client users see your badge. Off = you stay hidden and your name is not sent.")
            .defaultValue(true)
            .onChanged(var0 -> com.duelsenjoyer.client.util.BadgeManager.e())
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-others")
            .title("Show Badges")
            .description("Shows the badges of other client users on name tags and in the tab list.")
            .defaultValue(true)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("animated-names")
            .title("Animated Media Names")
            .description("Names of Medias flow through violet, rose and gold.")
            .defaultValue(true)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("link-discord")
            .title("Link Discord")
            .description("Click to copy your link command, then paste it on our Discord server. Only needed if the client does not know your Discord account yet.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.d();
               }
            })
            .build()
      );
   }

   private void d() {
      this.mc.execute(() -> this.f_q.set(false));
      String var1 = com.duelsenjoyer.client.util.BadgeManager.c();
      if (var1 != null) {
         this.mc.keyboardHandler.setClipboard("/link code:" + var1);
         NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a("Link command copied"), "/link " + var1, com.duelsenjoyer.client.theme.ThemeManager.k());
      } else if (com.duelsenjoyer.client.util.BadgeManager.b()) {
         NotificationToastRenderer.a(
            com.duelsenjoyer.client.Lang.a("Discord linked"),
            com.duelsenjoyer.client.Lang.a(com.duelsenjoyer.client.util.BadgeManager.a() ? "You are Media" : "Client user"),
            com.duelsenjoyer.client.theme.ThemeManager.k()
         );
      } else {
         com.duelsenjoyer.client.util.BadgeManager.e();
         NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a("Badges"), com.duelsenjoyer.client.Lang.a("The client server is not reachable, try again in a moment."), -278748);
      }
   }

   @Override
   public void onActivate() {
      com.duelsenjoyer.client.util.BadgeManager.e();
   }

   @Override
   public void onDeactivate() {
      com.duelsenjoyer.client.util.BadgeManager.e();
   }

   public boolean a() {
      return this.f_n.get();
   }

   public static boolean b() {
      Badges var0 = f_m;
      return var0 != null && var0.isActive() && var0.f_o.get();
   }

   public static boolean c() {
      Badges var0 = f_m;
      return var0 != null && var0.f_p.get();
   }
}
