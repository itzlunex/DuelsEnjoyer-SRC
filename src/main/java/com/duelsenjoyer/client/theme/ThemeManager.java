package com.duelsenjoyer.client.theme;

import com.duelsenjoyer.client.util.BadgeManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.LinkedHashSet;
import java.util.Set;

public final class ThemeManager {
   public static final String f_a = "26.3";
   public static int f_b = -7643914;
   public static int f_c = -5796870;
   public static int f_d = -435221225;
   public static int f_e = -351598317;
   public static int f_f = -15198688;
   public static int f_g = -14541268;
   public static int f_h = -14016188;
   public static int f_i = -657931;
   public static int f_j = -4210753;
   public static int f_k = -7697782;
   public static int f_l = 1090519039;
   public static int f_m = 0;
   public static int f_n = 0;
   public static int f_o = 0;
   public static float f_p = 0.35F;
   public static float f_q = 1.6F;
   public static boolean f_r = true;
   public static boolean f_s = false;
   public static int f_t = 45;
   public static int f_u = 0;
   public static boolean f_v = true;
   public static int f_w = 70;
   public static int f_x = 0;
   public static int f_y = 0;
   public static int f_z = 100;
   public static int f_A = 100;
   public static int f_B = 100;
   public static boolean f_C = true;
   public static int f_D = 0;
   public static final Set<String> f_E = new LinkedHashSet<>();
   public static int f_F;
   public static int f_G = 0;
   public static final ThemeManager.I_e[] f_H = ThemeManager.I_e.values();
   private static final ThemeManager.I_f[] f_J = ThemeManager.I_f.values();
   private static final ThemeManager.I_g[] f_K = ThemeManager.I_g.values();
   private static final ThemeManager.I_b[] f_L = ThemeManager.I_b.values();
   private static final ThemeManager.I_a[] f_M = ThemeManager.I_a.values();
   public static final ThemeManager.I_d[] f_I = ThemeManager.I_d.values();

   public static boolean a(String var0) {
      return f_E.contains(var0);
   }

   public static void b(String var0) {
      if (!f_E.remove(var0)) {
         f_E.add(var0);
      }

      f_F++;
   }

   public static void a(JsonElement var0) {
      if (var0 != null && var0.isJsonObject()) {
         JsonObject var1 = var0.getAsJsonObject();

         try {
            if (var1.has("favorites") && var1.get("favorites").isJsonArray()) {
               f_E.clear();

               for (JsonElement var3 : var1.getAsJsonArray("favorites")) {
                  if (var3.isJsonPrimitive()) {
                     f_E.add(var3.getAsString());
                  }
               }

               f_F++;
            }

            if (var1.has("moduleView")) {
               f_G = "grid".equals(var1.get("moduleView").getAsString()) ? 1 : 0;
            }
         } catch (RuntimeException var4) {
         }
      }
   }

   public static JsonObject a() {
      JsonObject var0 = new JsonObject();
      JsonArray var1 = new JsonArray();

      for (String var3 : f_E) {
         var1.add(var3);
      }

      var0.add("favorites", var1);
      var0.addProperty("moduleView", f_G == 1 ? "grid" : "list");
      return var0;
   }

   public static ThemeManager.I_d b() {
      return f_I[Math.max(0, Math.min(f_I.length - 1, f_D))];
   }

   public static ThemeManager.I_f c() {
      ThemeManager.I_f[] var0 = f_J;
      return var0[Math.max(0, Math.min(var0.length - 1, f_u))];
   }

   public static float d() {
      return Math.max(0, Math.min(200, f_B)) / 100.0F;
   }

   public static float e() {
      return Math.max(0, Math.min(200, f_A)) / 100.0F;
   }

   public static ThemeManager.I_g f() {
      ThemeManager.I_g[] var0 = f_K;
      return var0[Math.max(0, Math.min(var0.length - 1, f_x))];
   }

   public static ThemeManager.I_b g() {
      ThemeManager.I_b[] var0 = f_L;
      return var0[Math.max(0, Math.min(var0.length - 1, f_y))];
   }

   public static float a(float var0) {
      return Math.max(1.0F, var0 * b().duration * 100.0F / Math.max(25, f_z));
   }

   private ThemeManager() {
   }

   public static ThemeManager.I_e h() {
      ThemeManager.I_e[] var0 = f_H;
      ThemeManager.I_e var1 = var0[Math.max(0, Math.min(var0.length - 1, f_n))];
      return var1 == ThemeManager.I_e.Media && !BadgeManager.a() ? ThemeManager.I_e.Aurora : var1;
   }

   public static ThemeManager.I_e i() {
      ThemeManager.I_e var0 = h();
      return var0 != ThemeManager.I_e.None ? var0 : ThemePreset.get(f_o).pattern;
   }

   public static ThemeManager.I_a j() {
      ThemeManager.I_a[] var0 = f_M;
      return var0[Math.max(0, Math.min(var0.length - 1, f_m))];
   }

   public static int k() {
      return switch (j()) {
         case Static -> f_b;
         case Rainbow -> c(0.0F);
         case Pulse -> a(f_b);
      };
   }

   public static int l() {
      return switch (j()) {
         case Static -> f_c;
         case Rainbow -> c(0.18F);
         case Pulse -> a(f_c);
      };
   }

   public static float b(float var0) {
      return f_r ? var0 : 0.0F;
   }

   private static int c(float var0) {
      double var1 = System.currentTimeMillis() / 20000.0 * Math.max(0.01F, f_p) + var0;
      float var3 = (float)(var1 - Math.floor(var1));
      return 0xFF000000 | Color.HSBtoRGB(var3, 0.72F, 1.0F) & 16777215;
   }

   private static int a(int var0) {
      double var1 = 0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 1000.0 * f_q);
      float var3 = 0.55F + 0.45F * (float)var1;
      int var4 = var0 >> 16 & 0xFF;
      int var5 = var0 >> 8 & 0xFF;
      int var6 = var0 & 0xFF;
      return var0 & 0xFF000000 | (int)(var4 * var3) << 16 | (int)(var5 * var3) << 8 | (int)(var6 * var3);
   }

   public static int a(int var0, int var1) {
      return (var1 & 0xFF) << 24 | var0 & 16777215;
   }

   public static int a(int var0, float var1) {
      return a(var0, Math.max(0, Math.min(255, Math.round(var1 * 255.0F))));
   }

   public static int a(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = (int)((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3);
      int var5 = (int)((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3);
      int var6 = (int)((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
      int var7 = (int)((var0 >>> 24) + ((var1 >>> 24) - (var0 >>> 24)) * var3);
      return var7 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   public enum I_a {
      Static,
      Rainbow,
      Pulse;
   }

   public enum I_b {
      Ripple,
      Pulse,
      None;
   }

   public enum I_c {
      None,
      SantaHat,
      WitchHat,
      PartyHat,
      Blossom,
      Leaf,
      Beanie,
      Shades,
      Umbrella,
      Flame,
      Fish,
      SunHat,
      Planet,
      Sparkle,
      Crown;
   }

   public enum I_d {
      Smooth("Smooth", "Eased, critically damped. Calm and polished.", 1.0F, 1.0F, 0.92F, 0.0F, 1.0F),
      Snappy("Snappy", "Quick and crisp, no wobble.", 1.8F, 2.3F, 1.0F, 0.0F, 0.6F),
      Bouncy("Bouncy", "Springy overshoot on everything.", 1.15F, 1.25F, 0.0F, 0.42F, 1.1F),
      Calm("Calm", "Slow, gentle fades.", 0.5F, 0.42F, 1.0F, 0.0F, 1.7F),
      Reduced("Reduced", "Almost instant. For reduced motion.", 7.0F, 7.0F, 1.0F, 0.0F, 0.12F);

      public final String display;
      public final String description;
      public final float rate;
      public final float stiffness;
      public final float minZeta;
      public final float zeta;
      public final float duration;

      I_d(String var3, String var4, float var5, float var6, float var7, float var8, float var9) {
         this.display = var3;
         this.description = var4;
         this.rate = var5;
         this.stiffness = var6;
         this.minZeta = var7;
         this.zeta = var8;
         this.duration = var9;
      }

      public float stiffness(float var1) {
         return var1 * this.stiffness;
      }

      public float damping(float var1, float var2) {
         float var3 = var1 * this.stiffness;
         float var4 = 2.0F * (float)Math.sqrt(Math.max(1.0E-4F, var3));
         float var5 = var2 / (2.0F * (float)Math.sqrt(Math.max(1.0E-4F, var1)));
         if (this.zeta > 0.0F) {
            var5 = Math.min(var5, this.zeta);
         }

         var5 = Math.max(var5, this.minZeta);
         return var5 * var4;
      }
   }

   public enum I_e {
      None("None", "Just the dimmed game."),
      Aurora("Northern Lights", "Dancing aurora curtains over a starry mountain night."),
      Synthwave("Synthwave", "Neon grid racing towards a striped retro sun."),
      Rain("Rainy Night", "Rain streaks, drops running down the glass and city lights."),
      Autumn("Autumn", "Maple leaves tumbling through warm golden light."),
      Snowfall("Snowfall", "Drifting snowflakes, fairy lights and a snow cap."),
      Haunted("Haunted", "Bats, glowing pumpkins and creeping mist."),
      Sakura("Sakura", "Cherry blossom petals tumbling in the wind."),
      Fireworks("Fireworks", "Soft fireworks over a midnight sky."),
      DeepSea("Deep Sea", "Rising bubbles and swaying light rays."),
      Summer("Summer", "Warm sunset dusk, shimmering water light and fireflies."),
      Stardust("Stardust", "Deep space nebula, drifting stars and a shooting-star glint."),
      Dreamscape("Dreamscape", "Pastel aurora, dreamy clouds and floating soft orbs."),
      Media("Studio Lights", "A string of studio lights, liquid gold, spotlights, foil confetti and an equalizer. Only for Medias.");

      public final String display;
      public final String description;

      I_e(String var3, String var4) {
         this.display = var3;
         this.description = var4;
      }
   }

   public enum I_f {
      Creamy("creamy", "Silk", "Soft rounded taps with a warm body."),
      Bubble("bubble", "Droplet", "Bubbly water-drop bloops."),
      Glass("glass", "Crystal", "Shimmering crystal chimes."),
      Marimba("marimba", "Kalimba", "Warm plucked kalimba tines."),
      Thock("thock", "Thock", "Deep, muted keycap thocks."),
      Halo("halo", "Halo", "Minimal pure sine pings."),
      None("", "Silent", "No menu sounds.");

      public final String f_id;
      public final String display;
      public final String description;

      I_f(String var3, String var4, String var5) {
         this.f_id = var3;
         this.display = var4;
         this.description = var5;
      }
   }

   public enum I_g {
      Slide,
      Fade,
      Zoom,
      None;
   }
}
