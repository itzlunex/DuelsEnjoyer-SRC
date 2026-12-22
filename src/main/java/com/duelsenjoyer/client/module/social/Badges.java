package com.duelsenjoyer.client.module.social;

public final class Badges extends com.duelsenjoyer.client.module.Module {
   private static Badges f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;

   public Badges() {
      super(
         com.duelsenjoyer.client.module.Category.f_g,
         "badges",
         "Badges",
         "Shows a badge next to the name of everyone who uses this client, and yours to them. Medias get their own badge and an animated name. While it is on, your player name is sent to the client server."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("show-mine")
            .c("Show My Badge")
            .d("Other client users see your badge. Off = you stay hidden and your name is not sent.")
            .a(true)
            .a(var0 -> com.duelsenjoyer.client.util.BadgeManager.e())
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("show-others")
            .c("Show Badges")
            .d("Shows the badges of other client users on name tags and in the tab list.")
            .a(true)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("animated-names")
            .c("Animated Media Names")
            .d("Names of Medias flow through violet, rose and gold.")
            .a(true)
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("link-discord")
            .c("Link Discord")
            .d("Click to copy your link command, then paste it on our Discord server. Only needed if the client does not know your Discord account yet.")
            .a(false)
            .a(var1x -> {
               if (var1x) {
                  this.d();
               }
            })
            .a()
      );
   }

   private void d() {
      this.f_a.execute(() -> this.f_q.e(false));
      String var1 = com.duelsenjoyer.client.util.BadgeManager.c();
      if (var1 != null) {
         this.f_a.keyboardHandler.setClipboard("/link code:" + var1);
         ClassV.a(com.duelsenjoyer.client.Lang.a("Link command copied"), "/link " + var1, com.duelsenjoyer.client.theme.ThemeManager.k());
      } else if (com.duelsenjoyer.client.util.BadgeManager.b()) {
         ClassV.a(
            com.duelsenjoyer.client.Lang.a("Discord linked"),
            com.duelsenjoyer.client.Lang.a(com.duelsenjoyer.client.util.BadgeManager.a() ? "You are Media" : "Client user"),
            com.duelsenjoyer.client.theme.ThemeManager.k()
         );
      } else {
         com.duelsenjoyer.client.util.BadgeManager.e();
         ClassV.a(com.duelsenjoyer.client.Lang.a("Badges"), com.duelsenjoyer.client.Lang.a("The client server is not reachable, try again in a moment."), -278748);
      }
   }

   @Override
   public void g() {
      com.duelsenjoyer.client.util.BadgeManager.e();
   }

   @Override
   public void h() {
      com.duelsenjoyer.client.util.BadgeManager.e();
   }

   public boolean a() {
      return this.f_n.get();
   }

   public static boolean b() {
      Badges var0 = f_m;
      return var0 != null && var0.i() && var0.f_o.get();
   }

   public static boolean c() {
      Badges var0 = f_m;
      return var0 != null && var0.f_p.get();
   }
}
