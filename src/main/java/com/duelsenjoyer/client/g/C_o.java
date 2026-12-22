package com.duelsenjoyer.client.g;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class C_o {
   private static final C_o f_j = new C_o();
   public final com.duelsenjoyer.client.e.C_s f_a = new com.duelsenjoyer.client.e.C_s.I_a()
      .b("friends")
      .d("Players on this list are never attacked or targeted.")
      .a();
   private static final boolean[] f_k = new boolean[C_o.I_a.values().length];
   public static final com.duelsenjoyer.client.e.C_r f_b = new com.duelsenjoyer.client.e.C_r();
   private static final com.duelsenjoyer.client.e.C_q f_l = f_b.a("Look");
   private static final com.duelsenjoyer.client.e.C_q f_m = f_b.a("Protection");
   private static int f_n = -11468886;
   private static int f_o = -11468886;
   private static int f_p = -11468886;
   private static volatile boolean f_q = true;
   private static volatile boolean f_r = true;
   private static volatile boolean f_s = true;
   private static volatile boolean f_t = true;
   public static final com.duelsenjoyer.client.e.C_o<Boolean> f_c = f_l.a(
      new com.duelsenjoyer.client.e.C_c.I_a()
         .b("friend-glow")
         .d("Friends get their own glow / outline colour in Player ESP.")
         .a(true)
         .a(var0 -> f_q = var0)
         .a()
   );
   public static final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.e.C_p> f_d = f_l.a(
      new com.duelsenjoyer.client.e.C_d.I_a()
         .b("glow-color")
         .d("Glow / outline colour of friends.")
         .a(80, 255, 170, 255)
         .a(var0 -> f_n = var0.b() | 0xFF000000)
         .a(() -> f_q)
         .a()
   );
   public static final com.duelsenjoyer.client.e.C_o<Boolean> f_e = f_l.a(
      new com.duelsenjoyer.client.e.C_c.I_a().b("friend-name").d("Friends' nametags use their own colour.").a(true).a(var0 -> f_r = var0).a()
   );
   public static final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.e.C_p> f_f = f_l.a(
      new com.duelsenjoyer.client.e.C_d.I_a()
         .b("name-color")
         .d("Nametag colour of friends.")
         .a(80, 255, 170, 255)
         .a(var0 -> f_o = var0.b() | 0xFF000000)
         .a(() -> f_r)
         .a()
   );
   public static final com.duelsenjoyer.client.e.C_o<Boolean> f_g = f_l.a(
      new com.duelsenjoyer.client.e.C_c.I_a().b("friend-hitbox").d("Friends' hitboxes are drawn in their own colour.").a(true).a(var0 -> f_s = var0).a()
   );
   public static final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.e.C_p> f_h = f_l.a(
      new com.duelsenjoyer.client.e.C_d.I_a()
         .b("hitbox-color")
         .d("Hitbox colour of friends.")
         .a(80, 255, 170, 255)
         .a(var0 -> f_p = var0.b() | 0xFF000000)
         .a(() -> f_s)
         .a()
   );
   public static final com.duelsenjoyer.client.e.C_o<Boolean> f_i = f_l.a(
      new com.duelsenjoyer.client.e.C_c.I_a().b("friend-marker").d("Small friend marker over their head.").a(true).a(var0 -> f_t = var0).a()
   );

   private C_o() {
   }

   public static C_o a() {
      return f_j;
   }

   public static boolean a(C_o.I_a var0) {
      return f_k[var0.ordinal()];
   }

   public static void a(C_o.I_a var0, boolean var1) {
      com.duelsenjoyer.client.e.C_o var2 = f_m.a(var0.key);
      if (var2 != null) {
         var2.e(var1);
      } else {
         f_k[var0.ordinal()] = var1;
      }
   }

   public static boolean a(Entity var0, C_o.I_a var1) {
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
      return !f_k[C_o.I_a.HITBOX.ordinal()];
   }

   public static boolean i() {
      return f_t;
   }

   public static boolean a(Player var0) {
      return f_j.b(var0);
   }

   public static JsonObject j() {
      return f_b.c();
   }

   public static void a(JsonElement var0) {
      if (var0 != null && var0.isJsonObject()) {
         f_b.a(var0.getAsJsonObject());
      }
   }

   public static void k() {
      for (com.duelsenjoyer.client.e.C_q var1 : f_b) {
         for (com.duelsenjoyer.client.e.C_o var3 : var1) {
            var3.f();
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
      return !this.a(var1) && ((com.duelsenjoyer.client.e.C_m<String, java.util.List<String>>)this.f_a).b(var1);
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

      for (C_o.I_a var3 : C_o.I_a.values()) {
         f_m.a(new com.duelsenjoyer.client.e.C_c.I_a().c(var3.label).b(var3.key).d(var3.description).a(true).a(var1 -> f_k[var3.ordinal()] = var1).a());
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
