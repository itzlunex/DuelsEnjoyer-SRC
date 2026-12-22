package com.duelsenjoyer.client.d.f;

import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;

public final class C_am extends com.duelsenjoyer.client.d.C_b {
   private static C_am f_m;
   private static final long f_n = 1200L;
   private final com.duelsenjoyer.client.e.C_o<C_am.I_a> f_o;
   private final com.duelsenjoyer.client.e.C_o<Double> f_p;
   private final com.duelsenjoyer.client.e.C_o<Double> f_q;
   private final com.duelsenjoyer.client.e.C_o<Double> f_r;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_s;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_t;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_u;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_v;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_w;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_x;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_y;
   private final long f_z = System.currentTimeMillis();
   private float f_A;
   private float f_B;
   private long f_C;
   private volatile float f_D;
   private volatile int f_E;
   private volatile long f_F;
   private com.duelsenjoyer.client.f.C_b f_G;
   private final C_an.I_a f_H = new C_an.I_a();
   private double f_I;
   private double f_J;
   private float f_K;

   public C_am() {
      super(
         com.duelsenjoyer.client.d.C_a.f_e,
         "sky-painter",
         "Painted theme skies (soft volumetric-looking clouds, glowing horizons, stars, aurora and a few calm animated details) over the normal sky."
      );
      f_m = this;
      this.f_j = false;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a("Theme Sky");
      com.duelsenjoyer.client.e.C_q var2 = this.f_f.a("Clean Sky");
      this.f_o = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                     .b("theme-sky"))
                  .d("Painted sky behind the terrain. Match theme = the sky of your GUI theme."))
               .a(C_am.I_a.MatchTheme))
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("sky-intensity")
            .d("How strongly the theme sky covers the normal sky. 1 = fully.")
            .a(Double.valueOf(1.0))
            .a(0.0, 1.0)
            .b(0.0, 1.0)
            .a(2)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .c()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("cloud-speed")
            .d("How fast the cloud layers drift. 0 = still.")
            .a(Double.valueOf(1.0))
            .a(0.0, 6.0)
            .b(0.0, 4.0)
            .a(1)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .c()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("theme-stars")
            .d("Brightness of the twinkling stars of the theme sky. 0 = none.")
            .a(Double.valueOf(1.0))
            .a(0.0, 1.5)
            .b(0.0, 1.5)
            .a(2)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .c()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("sky-extras")
            .d("Animated details of the theme: shooting stars, aurora, birds, bats, sleigh, fireworks, embers, petals, light rays.")
            .a(true)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .a()
      );
      this.f_t = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("day-night-blend")
            .d("The theme sky fades out during the day and in rain and comes back at dusk. Off = always shown.")
            .a(false)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .a()
      );
      this.f_u = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("hide-vanilla-clouds")
            .d("Hides the blocky vanilla clouds while the theme sky is shown.")
            .a(true)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .a()
      );
      this.f_v = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("match-fog")
            .d("Colours the distance fog like the horizon of the theme sky, so the terrain blends into it.")
            .a(true)
            .a(() -> this.f_o.get() != C_am.I_a.Off)
            .a()
      );
      this.f_w = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("hide-sun").d("Removes the sun from the sky (the theme sky always replaces it).").a(false).a()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("hide-moon").d("Removes the moon from the sky (the theme sky always replaces it).").a(false).a()
      );
      this.f_y = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("hide-stars").d("Removes the vanilla stars (the theme sky replaces them with its own anyway).").a(false).a()
      );
   }

   @Override
   public void g() {
      this.a(1.0F);
   }

   @Override
   public void h() {
      this.a(0.0F);
   }

   private void a(float var1) {
      this.f_A = this.u();
      this.f_B = var1;
      this.f_C = System.currentTimeMillis();
   }

   private float u() {
      float var1 = Math.min(1.0F, (float)(System.currentTimeMillis() - this.f_C) / 1200.0F);
      return this.f_A + (this.f_B - this.f_A) * var1 * var1 * (3.0F - 2.0F * var1);
   }

   private boolean v() {
      return !this.i() && this.f_B == 0.0F && System.currentTimeMillis() - this.f_C >= 1200L;
   }

   private static C_am w() {
      C_am var0 = f_m;
      return var0 != null && var0.i() ? var0 : null;
   }

   private static boolean x() {
      C_am var0 = f_m;
      return var0 != null && var0.f_D > 0.5F;
   }

   public static boolean a() {
      C_am var0 = w();
      return var0 != null && var0.f_w.get() || x();
   }

   public static boolean b() {
      C_am var0 = w();
      return var0 != null && var0.f_x.get() || x();
   }

   public static boolean c() {
      C_am var0 = w();
      return var0 != null && var0.f_y.get() || x() && f_m.f_r.get() > 0.0;
   }

   private com.duelsenjoyer.client.f.C_b y() {
      C_am.I_a var1 = this.f_o.get();
      return var1 != C_am.I_a.MatchTheme && (var1.preset == null || !var1.preset.locked())
         ? var1.preset
         : com.duelsenjoyer.client.f.C_b.get(com.duelsenjoyer.client.f.C_a.f_o);
   }

   public static void a(float var0, float var1) {
      C_am var2 = f_m;
      if (var2 != null && !var2.v()) {
         var2.f_F = System.currentTimeMillis();
         if (var2.f_o.get() == C_am.I_a.Off) {
            var2.f_D = 0.0F;
            C_ao.c();
         } else {
            float var3 = Math.max(0.0F, Math.min(1.0F, var1 * 2.2F));
            float var4 = var2.f_p.get().floatValue() * var2.u();
            if (var2.f_t.get()) {
               var4 *= var3 * (1.0F - var0 * 0.75F);
            }

            com.duelsenjoyer.client.f.C_b var5 = var2.y();
            var2.f_D = var4;
            if (var5 != var2.f_G) {
               var2.f_G = var5;
               var2.f_E = C_al.I_a.a(var5).f_s;
            }

            if (!(var4 < 0.01F)) {
               C_an.I_a var6 = var2.f_H;
               var6.f_a = var5;
               var6.f_b = (float)(System.currentTimeMillis() - var2.f_z) / 1000.0F;
               var6.f_c = var4;
               var6.f_d = var3;
               var6.f_e = var2.f_r.get().floatValue();
               double var7 = Math.min(1.0, Math.max(0.0, var6.f_b - var2.f_K));
               var2.f_K = var6.f_b;
               var2.f_I = var2.f_I + var7 * var2.f_q.get();
               var2.f_J = var2.f_J + var7 * Math.max(0.15, var2.f_q.get());
               var6.f_f = (float)var2.f_I;
               var6.f_g = (float)var2.f_J;
               var6.f_h = var2.f_s.get();

               try {
                  C_an.a(var6);
               } catch (Throwable var10) {
                  com.duelsenjoyer.client.g.C_p.a(null, 0, false);
                  com.duelsenjoyer.client.g.C_ah.a("SkyScenes.back", var10);
               }
            }
         }
      } else {
         if (var2 != null) {
            var2.f_D = 0.0F;
            C_ao.c();
         }
      }
   }

   public static void d() {
      C_am var0 = f_m;
      if (var0 != null && !var0.v()) {
         if (var0.f_o.get() != C_am.I_a.Off && var0.f_H.f_c >= 0.01F && var0.f_D >= 0.01F) {
            try {
               C_an.b(var0.f_H);
            } catch (Throwable var2) {
               com.duelsenjoyer.client.g.C_p.a(null, 0, false);
               com.duelsenjoyer.client.g.C_ah.a("SkyScenes.front", var2);
            }
         }
      }
   }

   static com.duelsenjoyer.client.f.C_b e() {
      C_am var0 = f_m;
      return var0 != null && !(var0.f_D < 0.01F) && !var0.v() && System.currentTimeMillis() - var0.f_F <= 400L ? var0.f_G : null;
   }

   static float t() {
      C_am var0 = f_m;
      return var0 == null ? 0.0F : var0.f_D;
   }

   public static Object a(EnvironmentAttribute<?> var0, Object var1) {
      C_am var2 = f_m;
      if (var2 != null && var1 != null && var1 instanceof Integer var3) {
         float var4 = var2.f_D;
         if (var4 < 0.01F || var2.v() || System.currentTimeMillis() - var2.f_F > 400L) {
            return var1;
         } else if (var0 == EnvironmentAttributes.CLOUD_COLOR && var2.f_u.get()) {
            int var5 = Math.round((var3 >>> 24) * (1.0F - Math.min(1.0F, var4)));
            return var5 << 24 | var3 & 16777215;
         } else if (var0 == EnvironmentAttributes.FOG_COLOR && var2.f_v.get()) {
            return a(var3, var2.f_E, var4 * 0.9F);
         } else {
            return var0 == EnvironmentAttributes.SKY_COLOR && var2.f_v.get() ? a(var3, var2.f_E, var4 * 0.9F) : var1;
         }
      } else {
         return var1;
      }
   }

   private static int a(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var0 & 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   public enum I_a {
      Off("Off", null),
      MatchTheme("Match theme", null),
      AuroraNight("Aurora Night", com.duelsenjoyer.client.f.C_b.AuroraNight),
      Synthwave("Synthwave", com.duelsenjoyer.client.f.C_b.Synthwave),
      RainyNight("Rainy Night", com.duelsenjoyer.client.f.C_b.RainyNight),
      CozyAutumn("Cozy Autumn", com.duelsenjoyer.client.f.C_b.CozyAutumn),
      DeepSea("Deep Sea", com.duelsenjoyer.client.f.C_b.DeepSea),
      Sakura("Sakura", com.duelsenjoyer.client.f.C_b.Sakura),
      Christmas("Christmas", com.duelsenjoyer.client.f.C_b.Christmas),
      Halloween("Halloween", com.duelsenjoyer.client.f.C_b.Halloween),
      NewYear("New Year", com.duelsenjoyer.client.f.C_b.NewYear),
      Summer("Summer", com.duelsenjoyer.client.f.C_b.Summer),
      Stardust("Stardust", com.duelsenjoyer.client.f.C_b.Stardust),
      Dreamscape("Dreamscape", com.duelsenjoyer.client.f.C_b.Dreamscape),
      Media("Media Theme", com.duelsenjoyer.client.f.C_b.Media);

      private final String display;
      final com.duelsenjoyer.client.f.C_b preset;

      I_a(String var3, com.duelsenjoyer.client.f.C_b var4) {
         this.display = var3;
         this.preset = var4;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
