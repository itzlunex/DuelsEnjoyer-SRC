package com.duelsenjoyer.client.util.discord;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public final class DiscordF {
   private DiscordF() {
   }

   public static List<DiscordF.I_c> a(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null && var0.has("voice_states") && var0.get("voice_states").isJsonArray()) {
         for (JsonElement var3 : var0.getAsJsonArray("voice_states")) {
            if (var3.isJsonObject()) {
               DiscordF.I_c var4 = DiscordF.I_c.a(var3.getAsJsonObject());
               if (var4 != null) {
                  var1.add(var4);
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public static List<DiscordF.I_b> b(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      JsonArray var2 = var0 != null && var0.has("guilds") && var0.get("guilds").isJsonArray() ? var0.getAsJsonArray("guilds") : null;
      if (var2 != null) {
         for (JsonElement var4 : var2) {
            if (var4.isJsonObject()) {
               String var5 = DiscordB.a(var4.getAsJsonObject(), "id");
               if (!var5.isEmpty()) {
                  var1.add(new DiscordF.I_b(var5, DiscordB.a(var4.getAsJsonObject(), "name")));
               }
            }
         }
      }

      return var1;
   }

   public static List<DiscordF.I_a> a(JsonObject var0, String var1) {
      ArrayList var2 = new ArrayList();
      JsonArray var3 = var0 != null && var0.has("channels") && var0.get("channels").isJsonArray() ? var0.getAsJsonArray("channels") : null;
      if (var3 != null) {
         for (JsonElement var5 : var3) {
            if (var5.isJsonObject()) {
               DiscordF.I_a var6 = DiscordF.I_a.a(var5.getAsJsonObject());
               if (var6 != null && var6.m_a()) {
                  var2.add(new DiscordF.I_a(var6.c(), var6.m_d(), var6.e().isEmpty() ? var1 : var6.e(), var6.f()));
               }
            }
         }
      }

      return var2;
   }

   static JsonObject b(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   static boolean a(JsonObject var0, String var1, boolean var2) {
      try {
         return var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsBoolean() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   static double a(JsonObject var0, String var1, double var2) {
      try {
         return var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsDouble() : var2;
      } catch (RuntimeException var5) {
         return var2;
      }
   }

   public record I_a(String a, String b, String c, int d) {
      public static DiscordF.I_a a(JsonObject var0) {
         if (var0 == null) {
            return null;
         }

         String var1 = DiscordB.a(var0, "id");
         return var1.isEmpty() ? null : new DiscordF.I_a(var1, DiscordB.a(var0, "name"), DiscordB.a(var0, "guild_id"), (int)DiscordF.a(var0, "type", 2.0));
      }

      public boolean m_a() {
         return this.d == 2 || this.d == 13;
      }

      public boolean m_b() {
         return this.d == 1 || this.d == 3;
      }

      public String c() {
         return this.a;
      }

      public String m_d() {
         return this.b;
      }

      public String e() {
         return this.c;
      }

      public int f() {
         return this.d;
      }
   }

   public record I_b(String a, String b) {
   }

   public record I_c(String a, String b, boolean c, boolean d, boolean e, boolean f, boolean g, boolean h, boolean i, int j) {
      public boolean m_a() {
         return this.d || this.f || this.h || this.i;
      }

      public boolean m_b() {
         return this.e || this.g;
      }

      public DiscordF.I_c a(int var1) {
         return new DiscordF.I_c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, var1);
      }

      public DiscordF.I_c a(boolean var1) {
         return new DiscordF.I_c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, var1, this.j);
      }

      public static DiscordF.I_c a(JsonObject var0) {
         if (var0 == null) {
            return null;
         }

         JsonObject var1 = DiscordF.b(var0, "user");
         JsonObject var2 = DiscordF.b(var0, "voice_state");
         String var3 = var1 != null ? DiscordB.a(var1, "id") : "";
         if (var3.isEmpty()) {
            return null;
         }

         String var4 = DiscordB.a(var0, "nick");
         String var5 = !var4.isEmpty() ? var4 : (var1 != null ? DiscordF.I_e.a(var1).a() : "?");
         boolean var6 = var1 != null && DiscordF.a(var1, "bot", false);
         int var7 = (int)Math.round(DiscordF.a(var0, "volume", 100.0));
         return new DiscordF.I_c(
            var3,
            var5,
            var6,
            var2 != null && DiscordF.a(var2, "self_mute", false),
            var2 != null && DiscordF.a(var2, "self_deaf", false),
            var2 != null && DiscordF.a(var2, "mute", false),
            var2 != null && DiscordF.a(var2, "deaf", false),
            var2 != null && DiscordF.a(var2, "suppress", false),
            DiscordF.a(var0, "mute", false),
            var7
         );
      }

      public String m_c() {
         return this.a;
      }

      public String m_d() {
         return this.b;
      }

      public boolean e() {
         return this.c;
      }

      public boolean f() {
         return this.d;
      }

      public boolean g() {
         return this.e;
      }

      public boolean h() {
         return this.f;
      }

      public boolean i() {
         return this.g;
      }

      public boolean m_j() {
         return this.h;
      }

      public boolean k() {
         return this.i;
      }

      public int l() {
         return this.j;
      }
   }

   public record I_d(int b, int c, boolean d, boolean e, String f, boolean g, boolean h, boolean i) {
      public static final DiscordF.I_d a = new DiscordF.I_d(100, 100, false, false, "", false, false, false);

      public boolean a() {
         return "PUSH_TO_TALK".equals(this.f);
      }

      public DiscordF.I_d a(JsonObject var1) {
         if (var1 == null) {
            return this;
         }

         JsonObject var2 = DiscordF.b(var1, "input");
         JsonObject var3 = DiscordF.b(var1, "output");
         JsonObject var4 = DiscordF.b(var1, "mode");
         return new DiscordF.I_d(
            var2 != null && var2.has("volume") ? (int)Math.round(DiscordF.a(var2, "volume", this.b)) : this.b,
            var3 != null && var3.has("volume") ? (int)Math.round(DiscordF.a(var3, "volume", this.c)) : this.c,
            DiscordF.a(var1, "mute", this.d),
            DiscordF.a(var1, "deaf", this.e),
            var4 != null && var4.has("type") ? DiscordB.a(var4, "type") : this.f,
            DiscordF.a(var1, "noise_suppression", this.g),
            DiscordF.a(var1, "echo_cancellation", this.h),
            DiscordF.a(var1, "automatic_gain_control", this.i)
         );
      }

      public DiscordF.I_d a(boolean var1) {
         return new DiscordF.I_d(this.b, this.c, var1, this.e, this.f, this.g, this.h, this.i);
      }

      public DiscordF.I_d b(boolean var1) {
         return new DiscordF.I_d(this.b, this.c, this.d, var1, this.f, this.g, this.h, this.i);
      }

      public DiscordF.I_d a(int var1) {
         return new DiscordF.I_d(var1, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
      }

      public DiscordF.I_d b(int var1) {
         return new DiscordF.I_d(this.b, var1, this.d, this.e, this.f, this.g, this.h, this.i);
      }

      public DiscordF.I_d a(String var1) {
         return new DiscordF.I_d(this.b, this.c, this.d, this.e, var1, this.g, this.h, this.i);
      }

      public DiscordF.I_d a(String var1, boolean var2) {
         return new DiscordF.I_d(
            this.b,
            this.c,
            this.d,
            this.e,
            this.f,
            var1.equals("noise_suppression") ? var2 : this.g,
            var1.equals("echo_cancellation") ? var2 : this.h,
            var1.equals("automatic_gain_control") ? var2 : this.i
         );
      }
   }

   public record I_e(String a, String b, String c) {
      public String a() {
         return this.c != null && !this.c.isBlank() ? this.c : (this.b != null && !this.b.isBlank() ? this.b : "?");
      }

      public static DiscordF.I_e a(JsonObject var0) {
         return var0 == null ? null : new DiscordF.I_e(DiscordB.a(var0, "id"), DiscordB.a(var0, "username"), DiscordB.a(var0, "global_name"));
      }

      public String b() {
         return this.a;
      }

      public String c() {
         return this.b;
      }

      public String d() {
         return this.c;
      }
   }
}
