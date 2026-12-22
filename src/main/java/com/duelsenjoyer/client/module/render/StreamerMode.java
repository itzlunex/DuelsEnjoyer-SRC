package com.duelsenjoyer.client.module.render;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class StreamerMode extends com.duelsenjoyer.client.module.Module {
   private static StreamerMode f_m;
   private final com.duelsenjoyer.client.setting.Setting<String> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private Component f_s = Component.literal("Player");
   private String f_t = "Player";

   public StreamerMode() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "streamer-mode",
         "Hides your identity on stream: your name becomes an alias everywhere it appears, optionally no scoreboard and no coordinates."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Hide");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("alias")
            .description("Name shown instead of yours. Use & for colours, e.g. &dSecret.")
            .defaultValue("Player")
            .onChanged(var1x -> this.b(var1x))
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("replace-everywhere")
            .title("Replace Everywhere")
            .description(
               "Replaces your name in every text the game draws: chat, tab list, scoreboard, titles, boss bars, signs, nametags, server menus and the client's own menus."
            )
            .defaultValue(true)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-own-tag")
            .description("Shows your own nametag with the alias in third person, so you can check it.")
            .defaultValue(false)
            .build()
      );
      this.f_q = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-scoreboard")
            .description("Hides the scoreboard sidebar (it often shows your name, balance or coordinates).")
            .defaultValue(true)
            .build()
      );
      this.f_r = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hide-coords").description("Client HUD elements stop showing your coordinates.").defaultValue(true).build());
      this.b(this.f_n.get());
      this.chatFeedback = false;
   }

   private void b(String var1) {
      String var2 = var1 != null && !var1.isBlank() ? var1 : "Player";
      this.f_s = Component.literal(var2.replace('&', '§'));
      String var3 = var2.replaceAll("&[0-9a-fk-orA-FK-OR]", "").replace("&", "");
      this.f_t = var3.isBlank() ? "Player" : var3;
   }

   private static StreamerMode e() {
      StreamerMode var0 = f_m;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   public static boolean a() {
      StreamerMode var0 = e();
      return var0 != null && var0.f_p.get() && !Minecraft.getInstance().options.getCameraType().isFirstPerson();
   }

   public static boolean a(Object var0) {
      return var0 != null && e() != null && var0 == Minecraft.getInstance().player;
   }

   public static Component b() {
      StreamerMode var0 = f_m;
      return (Component)(var0 != null ? var0.f_s : Component.literal("Player"));
   }

   public static String a(String var0) {
      StreamerMode var1 = f_m;
      if (var1 != null && var0 != null && var1.isActive() && var1.f_o.get()) {
         Minecraft var2 = Minecraft.getInstance();
         return var2.getUser() == null ? var0 : a(var0, var2.getUser().getName(), var1.f_t);
      } else {
         return var0;
      }
   }

   static String a(String var0, String var1, String var2) {
      int var3 = var1 == null ? 0 : var1.length();
      if (var3 >= 2 && var0.length() >= var3) {
         StringBuilder var4 = null;
         int var5 = 0;
         int var6 = var0.length() - var3;
         char var7 = Character.toLowerCase(var1.charAt(0));

         for (int var8 = 0; var8 <= var6; var8++) {
            if (Character.toLowerCase(var0.charAt(var8)) == var7
               && var0.regionMatches(true, var8, var1, 0, var3)
               && (var8 <= 0 || !a(var0.charAt(var8 - 1)) || var8 > 1 && var0.charAt(var8 - 2) == 167)
               && (var8 + var3 >= var0.length() || !a(var0.charAt(var8 + var3)))) {
               if (var4 == null) {
                  var4 = new StringBuilder(var0.length() + 8);
               }

               var4.append(var0, var5, var8).append(var2);
               var5 = var8 + var3;
               var8 += var3 - 1;
            }
         }

         return var4 == null ? var0 : var4.append(var0, var5, var0.length()).toString();
      } else {
         return var0;
      }
   }

   private static boolean a(char var0) {
      return var0 == '_' || var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z';
   }

   public static boolean c() {
      StreamerMode var0 = e();
      return var0 != null && var0.f_q.get();
   }

   public static boolean d() {
      StreamerMode var0 = e();
      return var0 != null && var0.f_r.get();
   }
}
