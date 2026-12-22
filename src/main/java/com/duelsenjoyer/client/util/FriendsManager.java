package com.duelsenjoyer.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class FriendsManager {
   private static final FriendsManager f_j = new FriendsManager();
   public final com.duelsenjoyer.client.setting.StringListSetting f_a = new com.duelsenjoyer.client.setting.StringListSetting.Builder()
      .name("friends")
      .description("Players on this list are never attacked or targeted.")
      .build();
   private static final boolean[] f_k = new boolean[FriendsManager.I_a.values().length];
   public static final com.duelsenjoyer.client.setting.Settings f_b = new com.duelsenjoyer.client.setting.Settings();
   private static final com.duelsenjoyer.client.setting.SettingGroup f_l = f_b.createGroup("Look");
   private static final com.duelsenjoyer.client.setting.SettingGroup f_m = f_b.createGroup("Protection");
   private static int f_n = -11468886;
   private static int f_o = -11468886;
   private static int f_p = -11468886;
   private static volatile boolean f_q = true;
   private static volatile boolean f_r = true;
   private static volatile boolean f_s = true;
   private static volatile boolean f_t = true;
   public static final com.duelsenjoyer.client.setting.Setting<Boolean> f_c = f_l.add(
      new com.duelsenjoyer.client.setting.BoolSetting.Builder()
         .name("friend-glow")
         .description("Friends get their own glow / outline colour in Player ESP.")
         .defaultValue(true)
         .onChanged(var0 -> f_q = var0)
         .build()
   );
   public static final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_d = f_l.add(
      new com.duelsenjoyer.client.setting.ColorSetting.Builder()
         .name("glow-color")
         .description("Glow / outline colour of friends.")
         .defaultValue(80, 255, 170, 255)
         .onChanged(var0 -> f_n = var0.b() | 0xFF000000)
         .visible(() -> f_q)
         .build()
   );
   public static final com.duelsenjoyer.client.setting.Setting<Boolean> f_e = f_l.add(
      new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("friend-name").description("Friends' nametags use their own colour.").defaultValue(true).onChanged(var0 -> f_r = var0).build()
   );
   public static final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_f = f_l.add(
      new com.duelsenjoyer.client.setting.ColorSetting.Builder()
         .name("name-color")
         .description("Nametag colour of friends.")
         .defaultValue(80, 255, 170, 255)
         .onChanged(var0 -> f_o = var0.b() | 0xFF000000)
         .visible(() -> f_r)
         .build()
   );
   public static final com.duelsenjoyer.client.setting.Setting<Boolean> f_g = f_l.add(
      new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("friend-hitbox").description("Friends' hitboxes are drawn in their own colour.").defaultValue(true).onChanged(var0 -> f_s = var0).build()
   );
   public static final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_h = f_l.add(
      new com.duelsenjoyer.client.setting.ColorSetting.Builder()
         .name("hitbox-color")
         .description("Hitbox colour of friends.")
         .defaultValue(80, 255, 170, 255)
         .onChanged(var0 -> f_p = var0.b() | 0xFF000000)
         .visible(() -> f_s)
         .build()
   );
   public static final com.duelsenjoyer.client.setting.Setting<Boolean> f_i = f_l.add(
      new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("friend-marker").description("Small friend marker over their head.").defaultValue(true).onChanged(var0 -> f_t = var0).build()
   );

   private FriendsManager() {
   }

   public static FriendsManager a() {
      return f_j;
   }

   public static boolean a(FriendsManager.I_a var0) {
      return f_k[var0.ordinal()];
   }

   public static void a(FriendsManager.I_a var0, boolean var1) {
      com.duelsenjoyer.client.setting.Setting var2 = f_m.get(var0.key);
      if (var2 != null) {
         var2.set(var1);
      } else {
         f_k[var0.ordinal()] = var1;
      }
   }

   public static boolean a(Entity var0, FriendsManager.I_a var1) {
      return var0 instanceof Player var2 && f_k[var1.ordinal()] && f_j.b(var2);
   }

   public static int b() {
      return f_n;
   }

   public static int a(int var0) {
      return f_q ? f_n : (f_r ? f_o : var0);
   }

   public static boolean c() {
      return f_q;
   }

   public static int d() {
      return f_o;
   }

   public static boolean e() {
      return f_r;
   }

   public static int f() {
      return f_p;
   }

   public static boolean g() {
      return f_s;
   }

   public static boolean h() {
      return !f_k[FriendsManager.I_a.HITBOX.ordinal()];
   }

   public static boolean i() {
      return f_t;
   }

   public static boolean a(Player var0) {
      return f_j.b(var0);
   }

   public static JsonObject j() {
      return f_b.toJson();
   }

   public static void a(JsonElement var0) {
      if (var0 != null && var0.isJsonObject()) {
         f_b.fromJson(var0.getAsJsonObject());
      }
   }

   public static void k() {
      for (com.duelsenjoyer.client.setting.SettingGroup var1 : f_b) {
         for (com.duelsenjoyer.client.setting.Setting var3 : var1) {
            var3.reset();
         }
      }
   }

   public boolean b(Player var1) {
      return var1 != null && !this.f_a.get().isEmpty() && this.a(var1.getName().getString());
   }

   public boolean a(String var1) {
      for (String var3 : this.f_a.get()) {
         if (var3.equalsIgnoreCase(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean b(String var1) {
      return !this.a(var1) && ((com.duelsenjoyer.client.setting.CollectionSetting<String, java.util.List<String>>)this.f_a).b(var1);
   }

   public boolean c(String var1) {
      for (String var3 : this.f_a.get()) {
         if (var3.equalsIgnoreCase(var1)) {
            this.f_a.c(var3);
            return true;
         }
      }

      return false;
   }

   static {
      Arrays.fill(f_k, true);

      for (FriendsManager.I_a var3 : FriendsManager.I_a.values()) {
         f_m.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().title(var3.label).name(var3.key).description(var3.description).defaultValue(true).onChanged(var1 -> f_k[var3.ordinal()] = var1).build());
      }
   }

   public enum I_a {
      AIM("never-aim", "Never aim at friends", "Silent Aim and every other rotation toward a player skips friends."),
      AURA("never-attack", "Never attack friends", "Kill Aura and other automatic melee never hit friends."),
      TRIGGER("never-click", "No clicks on friends", "Trigger Bot, Wall Hits, click redirects and Shield Breaker ignore friends."),
      PROJECTILES("never-shoot", "No projectiles at friends", "Wind Charge Aura, Key Pearl and crystals never aim at friends."),
      BLOCKING("never-block", "Don't trap friends", "Auto Lever, Armor Stand Cheat and other modules that place things on players skip friends."),
      HITBOX("normal-hitbox", "Normal hitbox for friends", "Hitboxes does not enlarge friends, so you don't hit them by accident.");

      public final String key;
      public final String label;
      public final String description;

      I_a(String var3, String var4, String var5) {
         this.key = var3;
         this.label = var4;
         this.description = var5;
      }
   }
}
