package com.duelsenjoyer.client.module.render;

import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;

public final class SkyPainter extends com.duelsenjoyer.client.module.Module {
   private static SkyPainter f_m;
   private static final long f_n = 1200L;
   private final com.duelsenjoyer.client.setting.Setting<SkyPainter.I_a> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final long f_z = System.currentTimeMillis();
   private float f_A;
   private float f_B;
   private long f_C;
   private volatile float f_D;
   private volatile int f_E;
   private volatile long f_F;
   private com.duelsenjoyer.client.theme.ThemePreset f_G;
   private final SkyDomeRenderer.I_a f_H = new SkyDomeRenderer.I_a();
   private double f_I;
   private double f_J;
   private float f_K;

   public SkyPainter() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "sky-painter",
         "Painted theme skies (soft volumetric-looking clouds, glowing horizons, stars, aurora and a few calm animated details) over the normal sky."
      );
      f_m = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Theme Sky");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Clean Sky");
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("theme-sky"))
                  .description("Painted sky behind the terrain. Match theme = the sky of your GUI theme."))
               .defaultValue(SkyPainter.I_a.MatchTheme))
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("sky-intensity")
            .description("How strongly the theme sky covers the normal sky. 1 = fully.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(2)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("cloud-speed")
            .description("How fast the cloud layers drift. 0 = still.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.0, 6.0)
            .sliderRange(0.0, 4.0)
            .decimalPlaces(1)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("theme-stars")
            .description("Brightness of the twinkling stars of the theme sky. 0 = none.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.0, 1.5)
            .sliderRange(0.0, 1.5)
            .decimalPlaces(2)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("sky-extras")
            .description("Animated details of the theme: shooting stars, aurora, birds, bats, sleigh, fireworks, embers, petals, light rays.")
            .defaultValue(true)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("day-night-blend")
            .description("The theme sky fades out during the day and in rain and comes back at dusk. Off = always shown.")
            .defaultValue(false)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-vanilla-clouds")
            .description("Hides the blocky vanilla clouds while the theme sky is shown.")
            .defaultValue(true)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("match-fog")
            .description("Colours the distance fog like the horizon of the theme sky, so the terrain blends into it.")
            .defaultValue(true)
            .visible(() -> this.f_o.get() != SkyPainter.I_a.Off)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hide-sun").description("Removes the sun from the sky (the theme sky always replaces it).").defaultValue(false).build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hide-moon").description("Removes the moon from the sky (the theme sky always replaces it).").defaultValue(false).build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hide-stars").description("Removes the vanilla stars (the theme sky replaces them with its own anyway).").defaultValue(false).build()
      );
   }

   @Override
   public void onActivate() {
      this.a(1.0F);
   }

   @Override
   public void onDeactivate() {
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
      return !this.isActive() && this.f_B == 0.0F && System.currentTimeMillis() - this.f_C >= 1200L;
   }

   private static SkyPainter w() {
      SkyPainter var0 = f_m;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   private static boolean x() {
      SkyPainter var0 = f_m;
      return var0 != null && var0.f_D > 0.5F;
   }

   public static boolean a() {
      SkyPainter var0 = w();
      return var0 != null && var0.f_w.get() || x();
   }

   public static boolean b() {
      SkyPainter var0 = w();
      return var0 != null && var0.f_x.get() || x();
   }

   public static boolean c() {
      SkyPainter var0 = w();
      return var0 != null && var0.f_y.get() || x() && f_m.f_r.get() > 0.0;
   }

   private com.duelsenjoyer.client.theme.ThemePreset y() {
      SkyPainter.I_a var1 = this.f_o.get();
      return var1 != SkyPainter.I_a.MatchTheme && (var1.preset == null || !var1.preset.locked())
         ? var1.preset
         : com.duelsenjoyer.client.theme.ThemePreset.get(com.duelsenjoyer.client.theme.ThemeManager.f_o);
   }

   public static void a(float var0, float var1) {
      SkyPainter var2 = f_m;
      if (var2 != null && !var2.v()) {
         var2.f_F = System.currentTimeMillis();
         if (var2.f_o.get() == SkyPainter.I_a.Off) {
            var2.f_D = 0.0F;
            SkyTextureGenerator.c();
         } else {
            float var3 = Math.max(0.0F, Math.min(1.0F, var1 * 2.2F));
            float var4 = var2.f_p.get().floatValue() * var2.u();
            if (var2.f_t.get()) {
               var4 *= var3 * (1.0F - var0 * 0.75F);
            }

            com.duelsenjoyer.client.theme.ThemePreset var5 = var2.y();
            var2.f_D = var4;
            if (var5 != var2.f_G) {
               var2.f_G = var5;
               var2.f_E = SkyColorMath.I_a.a(var5).f_s;
            }

            if (!(var4 < 0.01F)) {
               SkyDomeRenderer.I_a var6 = var2.f_H;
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
                  SkyDomeRenderer.a(var6);
               } catch (Throwable var10) {
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(null, 0, false);
                  com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyScenes.back", var10);
               }
            }
         }
      } else {
         if (var2 != null) {
            var2.f_D = 0.0F;
            SkyTextureGenerator.c();
         }
      }
   }

   public static void d() {
      SkyPainter var0 = f_m;
      if (var0 != null && !var0.v()) {
         if (var0.f_o.get() != SkyPainter.I_a.Off && var0.f_H.f_c >= 0.01F && var0.f_D >= 0.01F) {
            try {
               SkyDomeRenderer.b(var0.f_H);
            } catch (Throwable var2) {
               com.duelsenjoyer.client.util.FxTextureRenderer.a(null, 0, false);
               com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyScenes.front", var2);
            }
         }
      }
   }

   static com.duelsenjoyer.client.theme.ThemePreset e() {
      SkyPainter var0 = f_m;
      return var0 != null && !(var0.f_D < 0.01F) && !var0.v() && System.currentTimeMillis() - var0.f_F <= 400L ? var0.f_G : null;
   }

   static float t() {
      SkyPainter var0 = f_m;
      return var0 == null ? 0.0F : var0.f_D;
   }

   public static Object a(EnvironmentAttribute<?> var0, Object var1) {
      SkyPainter var2 = f_m;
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
      AuroraNight("Aurora Night", com.duelsenjoyer.client.theme.ThemePreset.AuroraNight),
      Synthwave("Synthwave", com.duelsenjoyer.client.theme.ThemePreset.Synthwave),
      RainyNight("Rainy Night", com.duelsenjoyer.client.theme.ThemePreset.RainyNight),
      CozyAutumn("Cozy Autumn", com.duelsenjoyer.client.theme.ThemePreset.CozyAutumn),
      DeepSea("Deep Sea", com.duelsenjoyer.client.theme.ThemePreset.DeepSea),
      Sakura("Sakura", com.duelsenjoyer.client.theme.ThemePreset.Sakura),
      Christmas("Christmas", com.duelsenjoyer.client.theme.ThemePreset.Christmas),
      Halloween("Halloween", com.duelsenjoyer.client.theme.ThemePreset.Halloween),
      NewYear("New Year", com.duelsenjoyer.client.theme.ThemePreset.NewYear),
      Summer("Summer", com.duelsenjoyer.client.theme.ThemePreset.Summer),
      Stardust("Stardust", com.duelsenjoyer.client.theme.ThemePreset.Stardust),
      Dreamscape("Dreamscape", com.duelsenjoyer.client.theme.ThemePreset.Dreamscape),
      Media("Media Theme", com.duelsenjoyer.client.theme.ThemePreset.Media);

      private final String display;
      final com.duelsenjoyer.client.theme.ThemePreset preset;

      I_a(String var3, com.duelsenjoyer.client.theme.ThemePreset var4) {
         this.display = var3;
         this.preset = var4;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
