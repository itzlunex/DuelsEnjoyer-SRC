package com.duelsenjoyer.client.module.render;

import net.minecraft.resources.Identifier;

final class SkyDomeRenderer {
   static final float f_a = 100.0F;
   private static final float f_f = 1.7453293F;
   private static float f_g;
   private static float f_h;
   private static float f_i;
   private static float f_j;
   private static float f_k;
   private static float f_l;
   private static float f_m;
   private static float f_n;
   private static float f_o;
   private static final int f_p = 72;
   private static final int f_q = 40;
   private static final float[] f_r = new float[42];
   private static final float[] f_s = new float[42];
   private static final float[] f_t = new float[42];
   private static final float[] f_u = new float[73];
   private static final float[] f_v = new float[73];
   private static final int[] f_w;
   static final float f_b = 250.0F;
   static final float f_c = 6.0F;
   static final float f_d = 160.0F;
   static final float f_e = 21.0F;
   private static final int f_x = 1100;
   private static float[] f_y;
   private static float[] f_z;
   private static float[] f_A;
   private static float[] f_B;
   private static int[] f_C;
   private static SkyColorMath.I_a f_D;
   private static final float[][] f_E;
   private static final int[] f_F;
   private static final int f_G = 22;
   private static final int[] f_H;
   private static final int[] f_I;
   private static final int[] f_J;
   private static final int[] f_K;
   private static final int[] f_L;
   private static final int[] f_M;
   private static final int[] f_N;
   private static final int[] f_O;
   private static final int[] f_P;
   private static final int[] f_Q;
   private static final int[] f_R;
   private static final int[] f_S;
   private static final float[] f_T;
   private static final float[] f_U;
   private static final int[] f_V;
   private static final int[] f_W;

   private SkyDomeRenderer() {
   }

   private static void a(double var0, double var2) {
      double var4 = Math.toRadians(var0);
      double var6 = Math.toRadians(var2);
      float var8 = (float)Math.cos(var6);
      float var9 = (float)Math.sin(var6);
      float var10 = (float)(-Math.sin(var4)) * var8;
      float var11 = (float)Math.cos(var4) * var8;
      f_g = var10 * 100.0F;
      f_h = var9 * 100.0F;
      f_i = var11 * 100.0F;
      float var12 = -var11;
      float var13 = var10;
      float var14 = (float)Math.sqrt(var12 * var12 + var13 * var13);
      if (var14 < 1.0E-5F) {
         var12 = 1.0F;
         var13 = 0.0F;
         var14 = 1.0F;
      }

      f_j = var12 / var14;
      f_k = 0.0F;
      f_l = var13 / var14;
      f_m = f_k * var11 - f_l * var9;
      f_n = f_l * var10 - f_j * var11;
      f_o = f_j * var9 - f_k * var10;
   }

   private static void a(float[] var0, float var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      float var8 = f_g + (f_j * var1 + f_m * var2) * 1.7453293F;
      float var9 = f_h + (f_k * var1 + f_n * var2) * 1.7453293F;
      float var10 = f_i + (f_l * var1 + f_o * var2) * 1.7453293F;
      float var11 = (float)Math.cos(var5);
      float var12 = (float)Math.sin(var5);
      float var13 = f_j * var11 + f_m * var12;
      float var14 = f_k * var11 + f_n * var12;
      float var15 = f_l * var11 + f_o * var12;
      float var16 = f_m * var11 - f_j * var12;
      float var17 = f_n * var11 - f_k * var12;
      float var18 = f_o * var11 - f_l * var12;
      com.duelsenjoyer.client.util.FxTextureRenderer.a(
         var8,
         var9,
         var10,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var3 * 1.7453293F,
         var4 * 1.7453293F,
         var7 ? var0[2] : var0[0],
         var0[1],
         var7 ? var0[0] : var0[2],
         var0[3],
         var6
      );
   }

   private static float a(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   private static float b(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   private static float a(float var0, float var1) {
      return Math.max(0.0F, Math.min(1.0F, Math.min(var0, 1.0F - var0) / var1));
   }

   private static float a(int var0) {
      return com.duelsenjoyer.client.util.FxTextureRenderer.a(var0);
   }

   private static void a(Identifier var0, float var1, int var2, boolean var3) {
      if (var0 != null && var2 >>> 24 != 0) {
         for (int var4 = 0; var4 <= 72; var4++) {
            double var5 = Math.toRadians(var4 * 360.0 / 72.0 + var1);
            f_u[var4] = (float)(-Math.sin(var5));
            f_v[var4] = (float)Math.cos(var5);
         }

         int var19 = var3 ? 41 : 40;
         com.duelsenjoyer.client.util.FxTextureRenderer.a();

         for (int var20 = 0; var20 < var19; var20++) {
            float var6 = f_r[var20];
            float var7 = f_s[var20];
            float var8 = f_r[var20 + 1];
            float var9 = f_s[var20 + 1];
            float var10 = f_t[var20];
            float var11 = f_t[var20 + 1];

            for (int var12 = 0; var12 < 72; var12++) {
               float var13 = var12 / 72.0F;
               float var14 = (var12 + 1) / 72.0F;
               float var15 = f_u[var12];
               float var16 = f_v[var12];
               float var17 = f_u[var12 + 1];
               float var18 = f_v[var12 + 1];
               com.duelsenjoyer.client.util.FxTextureRenderer.a(
                  var15 * var7 * 100.0F,
                  var6 * 100.0F,
                  var16 * var7 * 100.0F,
                  var13,
                  var10,
                  var2,
                  var17 * var7 * 100.0F,
                  var6 * 100.0F,
                  var18 * var7 * 100.0F,
                  var14,
                  var10,
                  var2,
                  var17 * var9 * 100.0F,
                  var8 * 100.0F,
                  var18 * var9 * 100.0F,
                  var14,
                  var11,
                  var2,
                  var15 * var9 * 100.0F,
                  var8 * 100.0F,
                  var16 * var9 * 100.0F,
                  var13,
                  var11,
                  var2
               );
            }
         }

         com.duelsenjoyer.client.util.FxTextureRenderer.a(var0, 0, false);
      }
   }

   static void a(SkyDomeRenderer.I_a var0) {
      SkyTextureGenerator.I_a var1 = SkyTextureGenerator.a(var0.f_a);
      if (var1 != null) {
         SkyTextureGenerator.I_a var2 = SkyTextureGenerator.a();
         float var3 = var2 == null ? 1.0F : SkyTextureGenerator.b();
         int var4 = com.duelsenjoyer.client.util.FxTextureRenderer.a(16777215, var0.f_c);
         if (var2 != null) {
            a(var2.f_c, 0.0F, var4, true);
         }

         float var5 = (float)Math.sin(var0.f_b * 0.045F);
         float var6 = (float)Math.sin(var0.f_b * 0.045F + 2.1F);
         float var7 = (float)Math.sin(var0.f_b * 0.045F + 4.2F);
         int var8 = (int)(255.0F * (0.975F + 0.025F * var5)) << 16 | (int)(255.0F * (0.98F + 0.02F * var6)) << 8 | (int)(255.0F * (0.975F + 0.025F * var7));
         a(var1.f_c, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(var8, var0.f_c * var3), true);
         Identifier var9 = com.duelsenjoyer.client.util.FxSpriteRenderer.a();
         if (var9 != null) {
            com.duelsenjoyer.client.theme.ThemePreset var10 = var1.f_a;
            SkyColorMath.I_a var11 = var1.f_b;
            float var12 = var0.f_c * var3;
            com.duelsenjoyer.client.util.FxTextureRenderer.a();
            a(var0, var11, var12);
            a(var0, var11, var10, var12);
            if (var11.f_am > 0.0F) {
               b(var0, var11, var12);
            }

            a(var0, var10, var12);
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var9, 1, false);
            if (var0.f_h
               && (
                  var10 == com.duelsenjoyer.client.theme.ThemePreset.AuroraNight
                     || var10 == com.duelsenjoyer.client.theme.ThemePreset.Christmas
                     || var10 == com.duelsenjoyer.client.theme.ThemePreset.Dreamscape
                     || var10 == com.duelsenjoyer.client.theme.ThemePreset.Media
               )) {
               Identifier var13 = com.duelsenjoyer.client.util.FxSpriteRenderer.b();
               if (var13 != null) {
                  com.duelsenjoyer.client.util.FxTextureRenderer.a();
                  c(var0, var10, var12);
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var13, 1, false);
               }
            }

            com.duelsenjoyer.client.util.FxTextureRenderer.a();
            b(var0, var10, var12);
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var9, 0, false);
         }
      }
   }

   private static int c(float var0) {
      int var1 = var0 < 0.06F ? 0 : (var0 < 0.2F ? 1 : (var0 < 0.42F ? 2 : (var0 < 0.66F ? 3 : (var0 < 0.84F ? 4 : (var0 < 0.95F ? 5 : 6)))));
      return f_w[var1];
   }

   private static void a(SkyDomeRenderer.I_a var0, SkyColorMath.I_a var1, float var2) {
      float var3 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * 0.06F);
      float var4 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * 0.043F + 1.7F);
      a(var0, var1.f_d, var1.f_f, var1.f_g, var1.f_h, var1.f_i, var3, var2);
      a(var0, var1.f_e, var1.f_j, var1.f_k, var1.f_l, var1.f_m, var4, var2);
      if (var1.f_y > 0.0F && var1.f_x < 80.0F) {
         a((double)var1.f_ad, (double)var1.f_x);
         float var5 = 13.0F + 3.0F * var4;
         a(
            com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
            0.0F,
            0.0F,
            var5,
            var5,
            0.0F,
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.f_z, 0.13F * var1.f_y * (0.55F + 0.45F * var3) * var2),
            false
         );
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!(var5 <= 0.0F)) {
         float var8 = 0.16F * var5 * (0.35F + 0.65F * var6) * var7;
         if (!(var8 < 0.004F)) {
            int var9 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, var8);
            float var10 = Math.min(70.0F, var3 * 0.8F);
            float var11 = Math.max(4.0F, var4 * 1.1F);
            if (!(var3 >= 360.0F)) {
               a(var2 + (float)Math.sin(var0.f_b * 0.011F) * 6.0F, 1.0);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, var10, var11, 0.0F, var9, false);
            } else {
               for (int var12 = 0; var12 < 6; var12++) {
                  a(var12 * 60.0F + var0.f_b * 0.2F, 1.0);
                  a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 55.0F, var11, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, var8 * 0.7F), false);
               }
            }
         }
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, SkyColorMath.I_a var1, com.duelsenjoyer.client.theme.ThemePreset var2, float var3) {
      float var4 = var1.f_av > 0.0F ? var1.f_av : (var2 == com.duelsenjoyer.client.theme.ThemePreset.DeepSea ? 0.0F : 0.5F * var0.f_d);
      float var5 = var3 * var4 * var0.f_e * (0.35F + 0.65F * var0.f_d);
      if (!(var5 < 0.01F)) {
         short var6 = 640;

         for (int var7 = 0; var7 < var6; var7++) {
            float var8 = a(var7 * 13 + 101);
            float var9 = a(var7 * 29 + 7);
            float var10 = a(var7 * 7 + 61);
            float var11 = a(var7 * 17 + 3);
            float var12 = (float)Math.toDegrees(Math.asin(0.06 + 0.94 * var9));
            float var13 = (float)Math.pow(var10, 5.0) * 0.75F + 0.25F;
            float var14 = 1.0F - var12 / 90.0F;
            var14 *= var14;
            float var15 = 0.1F + 0.6F * var14;
            float var16 = 1.4F + var11 * 2.2F + 5.0F * var14;
            float var17 = (float)Math.sin(var0.f_b * var16 + var7 * 2.7F);
            float var18 = (float)Math.sin(var0.f_b * var16 * 1.73F + var7 * 1.3F);
            float var19 = 1.0F - var15 * (0.5F + 0.3F * var17 + 0.2F * var18);
            float var20 = var5 * var13 * var19 * Math.min(1.0F, (var12 - 3.0F) / 10.0F);
            if (!(var20 < 0.015F)) {
               a(var8 * 360.0 + var0.f_b * 0.12F, var12);
               float var21 = (0.2F + 0.55F * (float)Math.pow(var10, 4.0)) * (0.85F + 0.15F * var19);
               int var22 = c(var11);
               if (var12 < 30.0F && var13 > 0.4F) {
                  float var25 = (float)Math.sin(var0.f_b * var16 * 2.31F + var7 * 0.7F);
                  var22 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var22, var25 > 0.0F ? -4928257 : -15184, Math.abs(var25) * var14 * 0.55F);
               } else if (var7 % 7 == 0) {
                  float var23 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (0.12F + var8 * 0.15F) + var7);
                  var22 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var22, com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.primary, var2.secondary, var23), 0.35F * var23);
               }

               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_b, 0.0F, 0.0F, var21, var21, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(var22, var20), false);
               if (var10 > 0.94F) {
                  float var26 = var21 * (2.2F + 1.4F * (1.0F - var19));
                  a(
                     com.duelsenjoyer.client.util.FxSpriteRenderer.f_x,
                     0.0F,
                     0.0F,
                     var26,
                     var26,
                     var0.f_b * 0.03F + var8 * 6.0F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(var22, var20 * 0.4F),
                     false
                  );
               }
            }
         }
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, float var2) {
      switch (var1) {
         case Halloween:
            a(150.0, 26.0);
            float var11 = d(var0.f_b);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
               0.0F,
               0.0F,
               30.0F,
               30.0F,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(-30150, 0.3F * var2 * (0.55F + 0.45F * var11)),
               false
            );
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_P, 0.0F, 0.0F, 17.0F, 17.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-20368, 0.16F * var2 * var11), false);
            break;
         case Christmas:
            a(205.0, 42.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 16.0F, 16.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-6306561, 0.3F * var2), false);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_P, 0.0F, 0.0F, 11.0F, 11.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-3153153, 0.12F * var2), false);
            if (var0.f_h) {
               a(40.0, 34.0);
               float var10 = 0.8F + 0.2F * (float)Math.sin(var0.f_b * 0.9F) + 0.06F * (float)Math.sin(var0.f_b * 5.3F);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 4.5F, 4.5F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-3376, 0.32F * var2 * var10), false);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_x, 0.0F, 0.0F, 2.6F * var10, 2.6F * var10, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1816, 0.9F * var2), false);
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_x,
                  0.0F,
                  0.0F,
                  1.6F,
                  1.6F,
                  0.785F + var0.f_b * 0.02F,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(-6992, 0.45F * var2 * var10),
                  false
               );
            }
            break;
         case Synthwave:
            a(0.0, 5.0);
            float var9 = 0.85F + 0.15F * (float)Math.sin(var0.f_b * 0.8F);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 48.0F, 30.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-42328, 0.42F * var2 * var9), false);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, -1.5F, 70.0F, 1.4F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-34096, 0.3F * var2 * var9), false);
            if (var0.f_h) {
               a(var0, var2 * 0.7F, 18, 0.7F, 820);
            }
            break;
         case CozyAutumn:
            if (var0.f_h) {
               a(var0, 90.0F, -3.0F, 13, 0.16F, -14192, 0.075F * var2, 11);
            }
            break;
         case Sakura:
            if (var0.f_h) {
               a(var0, 270.0F, -2.0F, 9, 0.18F, -10040, 0.055F * var2, 31);
            }
            break;
         case Summer:
            a(250.0, 6.0);
            float var8 = 1.0F - 0.5F * var0.f_d;
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 50.0F, 30.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-26032, 0.42F * var2 * var8), false);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 20.0F, 20.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-8032, 0.55F * var2 * var8), false);
            float var12 = 0.9F + 0.1F * (float)Math.sin(var0.f_b * 0.35F);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
               0.0F,
               0.0F,
               9.0F * var12,
               9.0F * var12,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(-2856, 0.4F * var2 * var8),
               false
            );
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 42.0F, 1.1F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-9824, 0.22F * var2 * var8), false);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_P, 0.0F, 0.0F, 14.0F, 14.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-6472, 0.07F * var2 * var8), false);
            if (var0.f_h) {
               a(var0, 250.0F, 0.0F, 15, 0.14F, -11110, 0.07F * var2 * var8, 3);
            }
            break;
         case Stardust:
            a(160.0, 21.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 22.0F, 22.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-7363360, 0.32F * var2), false);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 7.0F, 7.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-2234625, 0.22F * var2), false);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_P,
               0.0F,
               0.0F,
               10.5F,
               10.5F,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(-2563329, (0.08F + 0.04F * (float)Math.sin(var0.f_b * 0.05F)) * var2),
               false
            );
            a(var0, var2);
            break;
         case Media:
            a(0.0, 3.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 66.0F, 20.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-14198, 0.26F * var2), false);
            a(200.0, 44.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 12.0F, 12.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-10086, 0.34F * var2), false);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_P,
               0.0F,
               0.0F,
               9.5F,
               9.5F,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(-3633921, (0.14F + 0.05F * (float)Math.sin(var0.f_b * 0.08F)) * var2),
               false
            );
            if (var0.f_h) {
               a(var0, var2, 46, 1.0F, 700);
            }
            break;
         case Dreamscape:
            a(0.0, 3.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 64.0F, 22.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-10000, 0.22F * var2), false);
            a(200.0, 44.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 9.0F, 9.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-7946, 0.3F * var2), false);
            if (var0.f_h) {
               a(var0, var2, 46, 1.0F, 700);
            }
            break;
         case DeepSea:
            if (var0.f_h) {
               for (int var3 = 0; var3 < 9; var3++) {
                  float var4 = a(var3 * 31 + 5);
                  double var5 = var3 * 40.0 + var4 * 20.0 + Math.sin(var0.f_b * 0.13 + var3 * 1.7) * 4.0;
                  a(var5, 52.0 + var4 * 14.0);
                  float var7 = 0.6F + 0.4F * (float)Math.sin(var0.f_b * (0.35F + var4 * 0.3F) + var3 * 2.1F);
                  a(
                     com.duelsenjoyer.client.util.FxSpriteRenderer.f_t,
                     0.0F,
                     0.0F,
                     2.6F + var4 * 2.0F,
                     26.0F,
                     (float)Math.sin(var0.f_b * 0.2F + var3) * 0.05F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(-7342337, 0.16F * var2 * var7),
                     false
                  );
               }
            }
      }
   }

   private static void b(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, float var2) {
      switch (var1) {
         case Halloween:
            a(150.0, 26.0);
            float var3 = d(var0.f_b);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_r,
               0.0F,
               0.0F,
               8.5F,
               8.5F,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-4679040, -9048, var3), var2),
               false
            );
            if (var0.f_h) {
               for (int var4 = 0; var4 < 5; var4++) {
                  float var5 = a(var4 * 41 + 77);
                  float var6 = 44.0F;
                  float var7 = a((var0.f_b * (0.55F + var5 * 0.35F) + var4 * 9.7F) / var6) * var6 - var6 * 0.5F;
                  float var8 = (var5 - 0.5F) * 10.0F + (float)Math.sin(var0.f_b * 0.3F + var4) * 0.8F;
                  float var9 = var2 * 0.72F * a(var7 / var6 + 0.5F, 0.2F);
                  a(
                     com.duelsenjoyer.client.util.FxSpriteRenderer.f_O,
                     var7,
                     var8,
                     4.5F + var5 * 3.0F,
                     1.8F + var5 * 1.2F,
                     (var5 - 0.5F) * 0.3F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(-14806490, var9),
                     false
                  );
               }
            }
            break;
         case Christmas:
            a(205.0, 42.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_r, 0.0F, 0.0F, 4.2F, 4.2F, 0.4F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-854273, var2), false);
            break;
         case Synthwave:
            a(0.0, 6.5);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_s, 0.0F, 0.0F, 15.0F, 15.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var2), false);
         case CozyAutumn:
         case Sakura:
         default:
            break;
         case Summer:
            a(250.0, 6.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_J, 0.0F, 0.0F, 6.0F, 6.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-3118, var2), false);
            break;
         case Stardust:
            a(160.0, 21.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_r, 0.0F, 0.0F, 3.6F, 3.6F, 0.3F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1511681, var2), false);
            break;
         case Media:
            a(200.0, 44.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_r, 0.0F, 0.0F, 3.2F, 3.2F, -0.5F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-6466, 0.95F * var2), false);
            break;
         case Dreamscape:
            a(200.0, 44.0);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_r, 0.0F, 0.0F, 2.8F, 2.8F, -0.5F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-3846, 0.85F * var2), false);
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1, float var2, int var3, float var4, int var5, float var6, int var7) {
      if (!(var6 < 0.004F)) {
         a((double)var1, (double)var2);
         float var8 = (float)Math.sin(var0.f_b * 0.013F + var7) * (var3 * 0.5F) * var4;

         for (int var9 = 0; var9 < var3; var9++) {
            float var10 = a(var9 * 23 + var7);
            float var11 = a(var9 * 41 + var7 * 3);
            float var12 = (var9 - (var3 - 1) * 0.5F) * var4 + (var10 - 0.5F) * var4 * 0.5F + (float)Math.sin(var0.f_b * 0.05F + var9) * 0.02F;
            float var13 = 3.1415927F + var12;
            float var14 = 20.0F + var10 * 18.0F + 3.0F * (float)Math.sin(var0.f_b * (0.07F + var11 * 0.05F) + var9 * 2.3F);
            float var15 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (0.1F + var10 * 0.1F) + var9 * 1.9F);
            float var16 = (var12 - var8) / var4;
            var15 += 0.8F * (float)Math.exp(-var16 * var16 * 0.5F);
            float var17 = 1.4F + var11 * 2.6F;
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_t,
               var14 * (float)Math.sin(var13),
               -var14 * (float)Math.cos(var13),
               var17,
               var14,
               var13,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var5, var6 * var15),
               false
            );
         }
      }
   }

   private static float d(float var0) {
      float var1 = (float)(Math.sin(var0 * 1.7) * 0.5 + Math.sin(var0 * 4.3 + 1.1) * 0.3 + Math.sin(var0 * 9.7 + 2.3) * 0.2);
      float var2 = (float)Math.max(0.0, Math.sin(var0 * 0.21));
      return 1.0F - 0.5F * var2 * var2 * (0.5F + 0.5F * var1);
   }

   private static void b(SkyDomeRenderer.I_a var0, SkyColorMath.I_a var1, float var2) {
      float var3 = var2 * var1.f_av * var0.f_e * (0.35F + 0.65F * var0.f_d);
      if (!(var3 < 0.01F)) {
         if (f_D != var1) {
            a(var1);
         }

         for (int var4 = 0; var4 < 1100; var4++) {
            float var5 = f_z[var4];
            if (!(var5 < 3.0F)) {
               float var6 = 0.6F + 0.4F * (float)Math.sin(var0.f_b * (1.1F + var4 % 13 * 0.21F) + var4 * 1.7F);
               float var7 = var3 * f_B[var4] * var6 * Math.min(1.0F, (var5 - 3.0F) / 10.0F);
               if (!(var7 < 0.015F)) {
                  a((double)f_y[var4], (double)var5);
                  float var8 = f_A[var4];
                  a(
                     var8 > 0.3F ? com.duelsenjoyer.client.util.FxSpriteRenderer.f_b : com.duelsenjoyer.client.util.FxSpriteRenderer.f_m,
                     0.0F,
                     0.0F,
                     var8,
                     var8,
                     0.0F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(f_C[var4], var7),
                     false
                  );
               }
            }
         }
      }
   }

   private static void a(SkyColorMath.I_a var0) {
      if (f_y == null) {
         f_y = new float[1100];
         f_z = new float[1100];
         f_A = new float[1100];
         f_B = new float[1100];
         f_C = new int[1100];
      }

      for (int var1 = 0; var1 < 1100; var1++) {
         double var2 = a(var1 * 31 + 5000) * 3.141592653589793 * 2.0;
         float var4 = (a(var1 * 7 + 5001) + a(var1 * 11 + 5002) + a(var1 * 13 + 5003) - 1.5F) * 0.26F;
         float var5 = (float)Math.cos(var2);
         float var6 = (float)Math.sin(var2);
         float var7 = var5 * var0.f_aF + var6 * var0.f_aI + var4 * var0.f_aC;
         float var8 = var5 * var0.f_aG + var6 * var0.f_aJ + var4 * var0.f_aD;
         float var9 = var5 * var0.f_aH + var6 * var0.f_aK + var4 * var0.f_aE;
         float var10 = (float)Math.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
         var7 /= var10;
         var8 /= var10;
         var9 /= var10;
         f_z[var1] = (float)Math.toDegrees(Math.asin(var8));
         f_y[var1] = (float)Math.toDegrees(Math.atan2(-var7, var9));
         float var11 = a(var1 * 17 + 5004);
         f_A[var1] = 0.1F + 0.32F * (float)Math.pow(var11, 6.0);
         f_B[var1] = 0.3F + 0.7F * (float)Math.pow(var11, 3.0);
         float var12 = a(var1 * 3 + 5005);
         f_C[var1] = var12 < 0.4F ? -3614977 : (var12 > 0.88F ? -5936 : -854785);
      }

      f_D = var0;
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1) {
      float var2 = var1 * var0.f_e * (0.35F + 0.65F * var0.f_d);
      if (!(var2 < 0.01F)) {
         a(35.0, 52.0);
         a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 1.0F, 0.4F, 6.0F, 6.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-8413953, 0.16F * var2), false);

         for (int var3 = 0; var3 < f_E.length; var3++) {
            float var4 = 0.75F + 0.25F * (float)Math.sin(var0.f_b * (1.3F + var3 * 0.37F) + var3 * 2.0F);
            float var5 = (var3 == 0 ? 1.7F : 0.8F + a(var3 * 5 + 70) * 0.7F) * var4;
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_b, f_E[var3][0], f_E[var3][1], var5, var5, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-2234625, 0.95F * var2), false);
         }

         for (int var10 = 0; var10 < 14; var10++) {
            float var11 = a(var10 * 37 + 900);
            float var12 = a(var10 * 53 + 901);
            float var6 = a(var10 * 29 + 902);
            float var7 = 14.0F + var12 * 64.0F;
            float var8 = (float)Math.pow(0.5 + 0.5 * Math.sin(var0.f_b * (0.6F + var6 * 1.4F) + var10 * 3.1F), 3.0);
            a(var11 * 360.0, var7);
            int var9 = var6 < 0.3F ? -4666113 : (var6 > 0.8F ? -7488 : -1);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_b, 0.0F, 0.0F, 0.7F, 0.7F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(var9, 0.9F * var2), false);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_x,
               0.0F,
               0.0F,
               1.1F + 0.9F * var8,
               1.1F + 0.9F * var8,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var9, (0.25F + 0.6F * var8) * var2),
               false
            );
         }
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1, int var2, float var3, int var4) {
      for (int var5 = 0; var5 < var2; var5++) {
         float var6 = a(var5 * 43 + var4);
         float var7 = a(var5 * 19 + var4 + 1);
         float var8 = a(var5 * 7 + var4 + 2);
         float var9 = (float)Math.pow(Math.max(0.0, Math.sin(var0.f_b * (0.35F + var8 * 0.6F) + var5 * 2.1F)), 6.0);
         if (!(var9 < 0.03F)) {
            a(var6 * 360.0, 10.0 + var7 * 70.0);
            float var10 = (0.5F + var8 * 0.8F) * var3 * (0.6F + 0.4F * var9);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_x,
               0.0F,
               0.0F,
               var10,
               var10,
               var0.f_b * 0.2F * (var8 - 0.5F),
               com.duelsenjoyer.client.util.FxTextureRenderer.a(f_F[var5 % f_F.length], 0.85F * var9 * var1),
               false
            );
         }
      }
   }

   private static void c(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, float var2) {
      boolean var3 = var1 == com.duelsenjoyer.client.theme.ThemePreset.Media;
      boolean var4 = var1 == com.duelsenjoyer.client.theme.ThemePreset.Dreamscape || var3;
      var2 *= var4 ? 0.8F : 0.35F + 0.65F * var0.f_d;
      if (!(var2 < 0.01F)) {
         int var5 = var3 ? -18340 : (var4 ? -10553894 : (var1 == com.duelsenjoyer.client.theme.ThemePreset.Christmas ? -12914528 : -12782168));
         int var6 = var3 ? -6005505 : (var4 ? -1004548 : (var1 == com.duelsenjoyer.client.theme.ThemePreset.Christmas ? -42362 : -7705601));
         int var7 = var1 == com.duelsenjoyer.client.theme.ThemePreset.Christmas ? 2 : 3;
         byte var8 = 112;
         int var9 = var3 ? -36952 : (var4 ? -6301441 : (var1 == com.duelsenjoyer.client.theme.ThemePreset.Christmas ? -7539256 : -12789515));
         float var10 = 0.0F;
         if (var1 == com.duelsenjoyer.client.theme.ThemePreset.AuroraNight) {
            float var11 = a(var0.f_b / 95.0F) * 95.0F;
            var10 = var11 < 12.0F ? (float)Math.sin(3.141592653589793 * var11 / 12.0) : 0.0F;
            var10 *= var10;
         }

         for (int var61 = 0; var61 < var7 * 2; var61++) {
            int var12 = var61 >> 1;
            boolean var13 = (var61 & 1) == 1;
            double var14 = var4 ? 10.0 + var12 * 115.0 : 120.0 + var12 * 48.0;
            double var16 = 150.0 - var12 * 20.0;
            float var18 = var4 ? 28.0F + var12 * 7.0F : 20.0F + var12 * 6.0F;
            float var19 = (24.0F - var12 * 4.0F) * (var13 ? 1.15F : 1.0F);
            float var20 = (var12 == 0 ? 1.0F : 0.7F) * var2 * (1.0F + 0.7F * var10) * (var13 ? 0.45F : 1.0F);
            float var21 = var13 ? 2.6F : 1.0F;
            float var22 = var13 ? -0.03F - 0.05F * var10 : 0.012F * (var12 + 1);
            float var23 = 0.0F;
            float var24 = 0.0F;
            float var25 = 0.0F;
            float var26 = 0.0F;
            float var27 = 0.0F;
            float var28 = 0.0F;
            float var29 = 0.0F;
            int var30 = 0;
            int var31 = 0;

            for (int var32 = 0; var32 <= var8; var32++) {
               float var33 = (float)var32 / var8;
               double var34 = var14 + var33 * var16 + Math.sin(var0.f_b * 0.05 + var12) * 5.0;
               float var36 = var33 * 64.0F;
               double var37 = var18
                  + Math.sin(var36 * 0.19 + var0.f_b * 0.33 + var12) * 2.6
                  + Math.sin(var36 * 0.07 - var0.f_b * 0.2 + var12 * 2.0) * 4.5
                  + Math.sin(var36 * 0.62 - var0.f_b * 1.05 + var12 * 1.3) * 0.8 * (0.6 + 0.4 * Math.sin(var0.f_b * 0.13 + var12));
               double var39 = var19 * (0.75 + 0.25 * Math.sin(var36 * 0.11 + var0.f_b * 0.45 + var12));
               float var41 = (float)Math.pow(Math.sin(3.141592653589793 * var33), 0.8)
                  * (0.62F + 0.38F * (float)Math.sin(var36 * 0.29 + var0.f_b * 0.9 + var12 * 0.7));
               var41 *= 0.78F + 0.22F * (float)Math.sin(var33 * 9.0F - var0.f_b * (0.5F + var10));
               double var42 = Math.toRadians(var34);
               double var44 = Math.toRadians(var37);
               double var46 = Math.toRadians(var37 + var39);
               float var48 = (float)(-Math.sin(var42));
               float var49 = (float)Math.cos(var42);
               float var50 = var48 * (float)Math.cos(var44) * 100.0F;
               float var51 = (float)Math.sin(var44) * 100.0F;
               float var52 = var49 * (float)Math.cos(var44) * 100.0F;
               float var53 = var48 * (float)Math.cos(var46) * 100.0F;
               float var54 = (float)Math.sin(var46) * 100.0F;
               float var55 = var49 * (float)Math.cos(var46) * 100.0F;
               float var56 = var33 * (float)var16 / 38.0F * var21 + var0.f_b * var22;
               int var57 = com.duelsenjoyer.client.util.FxTextureRenderer.a(
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var5, var9, 0.45F * (0.5F + 0.5F * (float)Math.sin(var33 * 4.0F - var0.f_b * 0.07F + var12))), var20 * var41
               );
               int var58 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var6, var20 * var41 * 0.55F);
               if (var32 > 0) {
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(
                     var26,
                     var27,
                     var28,
                     var29,
                     0.0F,
                     var31,
                     var53,
                     var54,
                     var55,
                     var56,
                     0.0F,
                     var58,
                     var50,
                     var51,
                     var52,
                     var56,
                     1.0F,
                     var57,
                     var23,
                     var24,
                     var25,
                     var29,
                     1.0F,
                     var30
                  );
               }

               var23 = var50;
               var24 = var51;
               var25 = var52;
               var26 = var53;
               var27 = var54;
               var28 = var55;
               var29 = var56;
               var30 = var57;
               var31 = var58;
            }
         }
      }
   }

   static void b(SkyDomeRenderer.I_a var0) {
      SkyTextureGenerator.I_a var1 = SkyTextureGenerator.a(var0.f_a);
      if (var1 != null) {
         SkyTextureGenerator.I_a var2 = SkyTextureGenerator.a();
         float var3 = var2 == null ? 1.0F : SkyTextureGenerator.b();
         float var4 = var0.f_f * 0.08F;
         float var5 = -var0.f_f * 0.055F;
         float var6 = var0.f_c * (0.86F + 0.14F * (float)Math.sin(var0.f_b * 0.07F));
         if (var2 != null) {
            a(var2.f_d, var4, com.duelsenjoyer.client.util.FxTextureRenderer.a(16777215, var0.f_c * (1.0F - var3)), false);
            a(var2.f_e, var5, com.duelsenjoyer.client.util.FxTextureRenderer.a(16777215, var6 * (1.0F - var3)), false);
         }

         float var7 = 0.0F;
         if (var1.f_f != null) {
            float var8 = Math.min(1.0F, (float)(System.currentTimeMillis() - var1.f_g) / 6000.0F);
            var7 = var8 * (0.5F - 0.5F * (float)Math.cos(var0.f_b * 0.02617993877991494));
         }

         float var14 = Math.min(1.0F, 1.4F * (1.0F - var7));
         float var9 = Math.min(1.0F, 1.4F * var7);
         a(var1.f_d, var4, com.duelsenjoyer.client.util.FxTextureRenderer.a(16777215, var0.f_c * var3 * var14), false);
         if (var9 > 0.004F) {
            a(var1.f_f, var4 * 0.97F, com.duelsenjoyer.client.util.FxTextureRenderer.a(16777215, var0.f_c * var3 * var9), false);
         }

         a(var1.f_e, var5, com.duelsenjoyer.client.util.FxTextureRenderer.a(16777215, var6 * var3), false);
         Identifier var10 = com.duelsenjoyer.client.util.FxSpriteRenderer.a();
         if (var10 != null) {
            com.duelsenjoyer.client.theme.ThemePreset var11 = var1.f_a;
            SkyColorMath.I_a var12 = var1.f_b;
            float var13 = var0.f_c * var3;
            com.duelsenjoyer.client.util.FxTextureRenderer.a();
            c(var0, var12, var13);
            if (var0.f_h) {
               d(var0, var11, var13);
            }

            com.duelsenjoyer.client.util.FxTextureRenderer.a(var10, 0, false);
            if (var0.f_h) {
               com.duelsenjoyer.client.util.FxTextureRenderer.a();
               a(var0, var11, var12, var13);
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var10, 1, false);
            }
         }
      }
   }

   private static void c(SkyDomeRenderer.I_a var0, SkyColorMath.I_a var1, float var2) {
      float var3 = var2 * var1.f_aw * Math.min(1.0F, var1.f_K * 2.0F);
      if (!(var3 < 0.01F)) {
         for (int var4 = 0; var4 < 22; var4++) {
            float var5 = a(var4 * 37 + 700);
            float var6 = a(var4 * 11 + 701);
            float var7 = a(var4 * 53 + 702);
            float var8 = var0.f_g * 0.35F * (0.6F + 0.8F * var7) / 120.0F + var6;
            int var9 = (int)Math.floor(var8);
            float var10 = var8 - var9;
            double var11 = (var5 + a(var9 * 7 + var4)) * 360.0 + var10 * 120.0;
            float var13 = 3.5F + 9.0F * a(var9 * 13 + var4 * 3) * a(var9 * 13 + var4 * 3);
            float var14 = var3 * a(var10, 0.18F) * (0.32F + 0.18F * var6);
            if (!(var14 < 0.01F)) {
               float var15 = (4.0F + 5.0F * var7) * (0.6F + var13 / 20.0F);
               float var16 = var15 * (0.22F + 0.06F * var6);
               a(var11, var13);
               float var17 = (float)Math.sin(var0.f_b * 0.05F + var4) * 0.03F;
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_O, 0.0F, 0.0F, var15, var16, var17, com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.f_aM, var14), false);
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_O,
                  var15 * 0.08F,
                  var16 * 0.35F,
                  var15 * 0.72F,
                  var16 * 0.7F,
                  var17,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.f_aL, var14 * 0.85F),
                  false
               );
            }
         }
      }
   }

   private static void d(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, float var2) {
      switch (var1) {
         case Halloween:
            c(var0, var2);
            e(var0, var2);
            f(var0, var2);
            break;
         case Christmas:
            b(var0, var2);
            a(var0, var2, false);
            break;
         case Synthwave:
            a(var0, 34.0F, 26.0F, 34, 0.42F, -15070672, false, 7, var2);
            break;
         case CozyAutumn:
            a(var0, 46.0F, 26.0F, 9, 0.75F, -14018014, true, 3, var2);
            a(var0, 26, var2, false);
            d(var0, var2);
            break;
         case Sakura:
            a(var0, 38.0F, 22.0F, 6, 0.55F, -11916728, false, 5, var2);
            a(var0, 36, var2, true);
            m(var0, var2);
            break;
         case Summer:
            a(var0, 52.0F, 30.0F, 7, 0.6F, -14016966, true, 9, var2);
         case Stardust:
         case Media:
         case Dreamscape:
         default:
            break;
         case DeepSea:
            g(var0, var2);
            break;
         case RainyNight:
            n(var0, var2);
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, SkyColorMath.I_a var2, float var3) {
      if (var2.f_av >= 0.5F && var1 != com.duelsenjoyer.client.theme.ThemePreset.Stardust && var1 != com.duelsenjoyer.client.theme.ThemePreset.Dreamscape) {
         e(var0, var1, var3 * Math.max(0.3F, var0.f_d));
      }

      switch (var1) {
         case Halloween:
            a(var0, var3 * 0.8F, 9, f_M, 0.45F, 0.015F, 2.0F, 14.0F, 830);
            break;
         case Christmas:
            a(var0, var3, true);
            break;
         case Synthwave:
            a(var0, var3, 2, 11.0F, 0.5F, f_W, 0);
         case CozyAutumn:
         case Sakura:
         default:
            break;
         case Summer:
            j(var0, var3 * (1.0F - 0.6F * var0.f_d));
            k(var0, var3 * (1.0F - 0.7F * var0.f_d));
            a(var0, var3, 40, f_I, 0.22F, 0.025F, 1.5F, 16.0F, 840);
            a(var0, var3 * 0.7F, 1, 14.0F, 0.45F, null, -6456);
            break;
         case Stardust:
            float var4 = var3 * Math.max(0.4F, var0.f_d);
            a(var0, var4, 5, 6.0F, 0.55F, f_H, 0);
            l(var0, var4);
            a(var0, var4 * 0.8F, 20, 0.8F, 880);
            break;
         case Media:
            a(var0, var3, 2, 9.0F, 0.5F, f_K, 0);
            a(var0, var3 * 0.8F, 22, 0.7F, 760);
            a(var0, var3, 54, f_K, 0.24F, 0.03F, 2.0F, 50.0F, 860);
            break;
         case Dreamscape:
            a(var0, var3, 3, 8.0F, 0.5F, f_F, 0);
            a(var0, var3, 24, 0.7F, 760);
            a(var0, var3, 46, f_J, 0.32F, 0.035F, 3.0F, 50.0F, 850);
            break;
         case DeepSea:
            h(var0, var3);
            o(var0, var3);
            break;
         case RainyNight:
            i(var0, var3);
            break;
         case AuroraNight:
            a(var0, var3 * 0.7F, 30, f_N, 0.18F, 0.02F, 3.0F, 40.0F, 810);
            break;
         case NewYear:
            f(var0, var1, var3);
            a(var0, var3 * 0.8F, 34, f_L, 0.16F, 0.05F, 2.0F, 45.0F, 820);
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1, int var2, int[] var3, float var4, float var5, float var6, float var7, int var8) {
      if (!(var1 < 0.01F)) {
         for (int var9 = 0; var9 < var2; var9++) {
            float var10 = a(var9 * 43 + var8);
            float var11 = a(var9 * 19 + var8 + 1);
            float var12 = a(var9 * 7 + var8 + 2);
            float var13 = a(var11 + var0.f_b * var5 * (0.5F + var12) / Math.max(1.0F, var7 - var6) * 10.0F);
            double var14 = var10 * 360.0 + Math.sin(var0.f_b * (0.05 + var12 * 0.05) + var9) * 4.0;
            double var16 = var6 + (var7 - var6) * var13 + Math.sin(var0.f_b * (0.3F + var12 * 0.4F) + var9 * 1.7F) * 0.6;
            float var18 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (0.6F + var12 * 0.9F) + var9 * 2.3F);
            float var19 = var1 * a(var13, 0.2F) * (0.35F + 0.65F * var18);
            if (!(var19 < 0.01F)) {
               a(var14, var16);
               int var20 = var3[var9 % var3.length];
               float var21 = var4 * (0.7F + 0.6F * var12);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, var21 * 4.0F, var21 * 4.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(var20, 0.18F * var19), false);
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
                  0.0F,
                  0.0F,
                  var21,
                  var21,
                  0.0F,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var20, -1, 0.5F), 0.7F * var19),
                  false
               );
            }
         }
      }
   }

   private static void b(SkyDomeRenderer.I_a var0, float var1) {
      for (int var2 = 0; var2 < 70; var2++) {
         float var3 = a(var2 * 47 + 900);
         float var4 = a(var2 * 29 + 901);
         float var5 = a(var2 * 13 + 902);
         float var6 = a(var4 - var0.f_b * (0.006F + var5 * 0.006F));
         double var7 = var3 * 360.0 + Math.sin(var0.f_b * (0.3 + var5 * 0.3) + var2) * 1.6 + var0.f_b * 0.2;
         double var9 = 2.0 + var6 * 55.0;
         float var11 = var1 * Math.min(1.0F, var6 * 6.0F) * Math.min(1.0F, (1.0F - var6) * 5.0F) * (0.45F + 0.4F * var5);
         if (!(var11 < 0.02F)) {
            a(var7, var9);
            float var12 = 0.22F + var5 * 0.28F;
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_e,
               0.0F,
               0.0F,
               var12,
               var12,
               var0.f_b * (0.3F + var3 * 0.4F) + var2,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(-853761, var11),
               false
            );
         }
      }
   }

   private static void c(SkyDomeRenderer.I_a var0, float var1) {
      for (int var2 = 0; var2 < 12; var2++) {
         float var3 = a(var2 * 31 + 920);
         float var4 = a(var2 * 17 + 921);
         double var5 = var3 * 360.0 + var0.f_b * (0.25 + var4 * 0.3) * (var2 % 2 == 0 ? 1 : -1);
         float var7 = 2.0F + var4 * 7.0F + (float)Math.sin(var0.f_b * 0.2F + var2) * 0.8F;
         float var8 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (0.09F + var4 * 0.08F) + var2 * 2.0F);
         a(var5, var7);
         float var9 = 9.0F + var4 * 8.0F;
         a(
            com.duelsenjoyer.client.util.FxSpriteRenderer.f_O,
            0.0F,
            0.0F,
            var9,
            var9 * 0.18F,
            (float)Math.sin(var0.f_b * 0.07F + var2) * 0.05F,
            com.duelsenjoyer.client.util.FxTextureRenderer.a(f_O[var2 % 3], var1 * 0.45F * var8),
            false
         );
      }
   }

   private static void d(SkyDomeRenderer.I_a var0, float var1) {
      float var2 = 72.0F;
      float var3 = 12.0F;
      int var4 = (int)Math.floor(var0.f_b / var2);
      float var5 = var0.f_b - var4 * var2 - 30.0F;
      if (!(var5 < 0.0F) && !(var5 > var3)) {
         float var6 = var5 / var3;
         float var7 = a(var4 * 5 + 931) > 0.5F ? 1.0F : -1.0F;
         a(a(var4 * 3 + 930) * 360.0 + var7 * (var6 - 0.5F) * 80.0, 12.0 + Math.sin(var6 * 3.141592653589793) * 9.0);
         float var8 = var1 * a(var6, 0.15F) * 0.9F;
         float var9 = 0.6F + 0.4F * (float)Math.sin(var6 * 3.141592653589793);

         for (int var10 = 0; var10 < 26; var10++) {
            float var11 = a(var10 * 31 + 932);
            float var12 = a(var10 * 43 + 933);
            float var13 = var11 * 6.283F + var0.f_b * (1.1F + var12 * 0.7F) * var7;
            float var14 = (2.0F + var12 * 6.0F) * var9;
            float var15 = (float)Math.cos(var13) * var14 - var7 * var12 * 3.0F;
            float var16 = (float)Math.sin(var13) * var14 * 0.5F + (var11 - 0.5F) * 2.0F;
            float var17 = 0.3F + 0.7F * Math.abs((float)Math.cos(var0.f_b * (1.6F + var12) + var10));
            float var18 = 0.4F + var12 * 0.22F;
            a(
               var10 % 3 == 0 ? com.duelsenjoyer.client.util.FxSpriteRenderer.f_k : com.duelsenjoyer.client.util.FxSpriteRenderer.f_l,
               var15,
               var16,
               var18 * var17,
               var18,
               var0.f_b * (1.5F + var11 * 1.5F) + var10,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(f_Q[var10 & 3], var8),
               false
            );
         }
      }
   }

   private static void e(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, float var2) {
      a(var0, var2, 2, 9.0F, 0.6F, null, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var1.primary, 0.25F));
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1, int var2, float var3, float var4, int[] var5, int var6) {
      for (int var7 = 0; var7 < var2; var7++) {
         float var8 = var3 + var7 * 4.3F;
         float var9 = (var0.f_b + var7 * 3.1F) / var8;
         int var10 = (int)Math.floor(var9);
         float var11 = (var9 - var10) * var8 / 1.15F;
         if (!(var11 >= 1.0F) && !(a(var10 * 7 + var7) > var4)) {
            if (var5 != null) {
               var6 = var5[(int)(a(var10 * 23 + var7 * 13) * var5.length) % var5.length];
            }

            float var12 = a(var10 * 11 + var7 * 3);
            float var13 = a(var10 * 5 + var7 * 9);
            float var14 = a(var10 * 3 + var7);
            double var15 = var12 * 360.0;
            double var17 = 30.0 + var13 * 38.0;
            float var19 = (float)Math.toRadians(var14 > 0.5F ? 200.0 + (var14 - 0.5F) * 90.0 : 340.0 - var14 * 90.0);
            boolean var20 = a(var10 * 41 + var7 * 7) > 0.88F;
            float var21 = var20 ? 1.6F : 1.0F;
            float var22 = (16.0F + var13 * 8.0F) * (var20 ? 1.4F : 1.0F);
            float var23 = b(var11) * var22;
            float var24 = 7.0F * var21 * (1.0F - 0.5F * var11);
            float var25 = a(var11, 0.22F) * var1;
            a(var15, var17);
            float var26 = (float)Math.cos(var19);
            float var27 = (float)Math.sin(var19);
            float var28 = var26 * (var23 - var24 * 0.5F);
            float var29 = var27 * (var23 - var24 * 0.5F);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_o, var28, var29, var24 * 0.5F, 0.35F * var21, var19, com.duelsenjoyer.client.util.FxTextureRenderer.a(var6, 0.9F * var25), false);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
               var26 * var23,
               var27 * var23,
               0.9F * var21,
               0.9F * var21,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var20 ? -6464 : -1, 0.5F * var25),
               false
            );

            for (int var30 = 1; var30 <= (var20 ? 9 : 5); var30++) {
               float var31 = var30 * var24 * (var20 ? 0.12F : 0.17F);
               float var32 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * 23.0F + var30 * 2.9F + var7);
               float var33 = var25 * (1.0F - var30 / (var20 ? 10.0F : 6.0F)) * (0.35F + 0.65F * var32);
               float var34 = (0.16F + 0.1F * var32) * var21;
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_m,
                  var26 * (var23 - var31),
                  var27 * (var23 - var31) - var30 * 0.04F,
                  var34,
                  var34,
                  0.0F,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var6, 0.8F * var33),
                  false
               );
            }
         }
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1, float var2, int var3, float var4, int var5, boolean var6, int var7, float var8) {
      float var9 = var0.f_b / var1 + var7 * 0.37F;
      int var10 = (int)Math.floor(var9);
      float var11 = (var9 - var10) * var1 / var2;
      if (!(var11 >= 1.0F)) {
         float var12 = a(var10 * 13 + var7);
         float var13 = a(var10 * 7 + var7 * 3);
         float var14 = a(var10 * 19 + var7 * 5);
         boolean var15 = var14 > 0.5F;
         float var16 = var15 ? 1.0F : -1.0F;
         double var17 = var12 * 360.0 + var16 * (var11 - 0.5F) * 120.0;
         double var19 = 16.0 + var13 * 22.0 + Math.sin(var11 * 3.141592653589793) * 4.0;
         float var21 = var8 * a(var11, 0.1F) * 0.9F;
         if (!(var21 < 0.01F)) {
            int var22 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var5, var21);

            for (int var23 = 0; var23 < var3; var23++) {
               float var24 = a(var23 * 23 + var7 * 101);
               float var25 = a(var23 * 41 + var7 * 7);
               float var26;
               float var27;
               if (var6) {
                  int var28 = (var23 + 1) / 2;
                  float var29 = var23 % 2 == 0 ? 1.0F : -1.0F;
                  var26 = -var28 * 1.7F;
                  var27 = var29 * var28 * 0.75F;
               } else {
                  var26 = (var24 - 0.5F) * 14.0F;
                  var27 = (var25 - 0.5F) * 6.0F;
               }

               var27 += (float)Math.sin(var0.f_b * (1.1F + var24 * 0.6F) + var23) * 0.35F;
               var26 += (float)Math.sin(var0.f_b * (0.7F + var25 * 0.5F) + var23 * 2.0F) * 0.4F;
               int var32 = (int)Math.floor(var0.f_b * (3.2F + var24 * 1.6F) + var25 * 4.0F) & 3;
               a(var17, var19);
               float var33 = var4 * (0.8F + 0.4F * var25);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_p[var32], var26 * var16, var27, var33, var33, 0.0F, var22, !var15);
            }
         }
      }
   }

   private static void e(SkyDomeRenderer.I_a var0, float var1) {
      int var2 = com.duelsenjoyer.client.util.FxTextureRenderer.a(-15857644, 0.95F * var1);

      for (int var3 = 0; var3 < 8; var3++) {
         float var4 = a(var3 * 37 + 9);
         float var5 = a(var3 * 53 + 2);
         float var6 = 0.22F + var4 * 0.25F;
         float var7 = var5 * 6.28F;
         float var8 = 9.0F + var4 * 14.0F;
         double var9 = 150.0 + Math.sin(var0.f_b * var6 + var7) * var8;
         double var11 = 26.0 + Math.sin(var0.f_b * var6 * 1.7F + var7 * 1.3F) * var8 * 0.44999998807907104;
         boolean var13 = Math.cos(var0.f_b * var6 + var7) > 0.0;
         int var14 = f_S[(int)Math.floor(var0.f_b * (8.0F + var4 * 4.0F) + var3 * 1.7F) & 3];
         a(var9, var11);
         float var15 = 0.8F + var5 * 0.6F;
         a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_q[var14], 0.0F, 0.0F, var15, var15, (float)Math.sin(var0.f_b * 2.0F + var3) * 0.15F, var2, !var13);
      }
   }

   private static void f(SkyDomeRenderer.I_a var0, float var1) {
      float var2 = 40.0F;
      float var3 = 14.0F;
      float var4 = var0.f_b % var2 / var3;
      if (!(var4 >= 1.0F)) {
         double var5 = 114.0 + var4 * 72.0;
         double var7 = 25.0 + Math.sin(var4 * 3.141592653589793 * 2.0) * 3.0;
         a(var5, var7);
         float var9 = (float)Math.sin(var0.f_b * 2.4F) * 0.2F;
         a(
            com.duelsenjoyer.client.util.FxSpriteRenderer.f_v,
            0.0F,
            var9,
            5.0F,
            2.5F,
            -0.05F + (float)Math.cos(var4 * 3.141592653589793 * 2.0) * 0.12F,
            com.duelsenjoyer.client.util.FxTextureRenderer.a(-15857644, var1 * a(var4, 0.06F)),
            false
         );
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, float var1, boolean var2) {
      float var3 = 55.0F;
      float var4 = 22.0F;
      float var5 = var0.f_b % var3 / var4;
      if (!(var5 >= 1.0F)) {
         int var6 = (int)(var0.f_b / var3);
         boolean var7 = a(var6 * 3 + 1) > 0.35F;
         float var8 = var7 ? 1.0F : -1.0F;
         double var9 = 140.0 + a(var6 * 7 + 1) * 120.0;
         double var11 = var9 + var8 * (var5 - 0.5F) * 140.0;
         double var13 = 26.0 + Math.sin(var5 * 3.141592653589793) * 6.0 + Math.sin(var0.f_b * 1.3F) * 0.4000000059604645;
         float var15 = var1 * a(var5, 0.07F);
         if (!(var15 < 0.01F)) {
            float var16 = 7.0F;
            float var17 = 1.75F;
            a(var11, var13);
            float var18 = (float)Math.cos(var5 * 3.141592653589793) * 0.08F * var8;
            if (!var2) {
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_u, 0.0F, 0.0F, var16, var17, var18, com.duelsenjoyer.client.util.FxTextureRenderer.a(-15068640, var15), !var7);
            } else {
               float var19 = 0.9F * var16 * var8;
               float var20 = 0.53F * var17;
               float var21 = 0.75F + 0.25F * (float)Math.sin(var0.f_b * 5.0F);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, var19, var20, 0.9F, 0.9F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-53200, 0.8F * var15 * var21), false);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_m, var19, var20, 0.22F, 0.22F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-16192, var15), false);

               for (int var22 = 0; var22 < 28; var22++) {
                  float var23 = var16 * 0.9F + var22 * 0.9F;
                  float var24 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * 9.0F + var22 * 2.3F);
                  float var25 = var15 * (1.0F - var22 / 28.0F) * (0.35F + 0.65F * var24);
                  float var26 = -0.3F * var17 + (float)Math.sin(var0.f_b * 2.0F + var22 * 0.6F) * 0.35F - var22 * 0.05F;
                  a(
                     com.duelsenjoyer.client.util.FxSpriteRenderer.f_m,
                     -var23 * var8,
                     var26,
                     0.28F + 0.18F * var24,
                     0.28F + 0.18F * var24,
                     0.0F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(-9846, var25),
                     false
                  );
               }
            }
         }
      }
   }

   private static void a(SkyDomeRenderer.I_a var0, int var1, float var2, boolean var3) {
      for (int var4 = 0; var4 < var1; var4++) {
         float var5 = a(var4 * 41 + 3);
         float var6 = a(var4 * 23 + 19);
         float var7 = a(var4 * 67 + 5);
         float var8 = a(var6 - var0.f_b * (0.008F + var7 * 0.008F));
         double var9 = var5 * 360.0 + var0.f_b * (0.6 + var7 * 1.2) + Math.sin(var0.f_b * 0.7 + var4) * 1.5;
         double var11 = 3.0 + var8 * 58.0;
         float var13 = var2 * Math.min(1.0F, var8 * 6.0F) * Math.min(1.0F, (1.0F - var8) * 6.0F) * 0.92F;
         if (!(var13 < 0.02F)) {
            a(var9, var11);
            float var14 = var0.f_b * (0.6F + var7 * 1.2F) + var4;
            float var15 = 0.3F + 0.7F * Math.abs((float)Math.cos(var0.f_b * (1.1F + var5) + var4));
            float var16 = var3 ? 0.32F + var7 * 0.2F : 0.42F + var7 * 0.25F;
            int var17 = (var3 ? f_P : f_Q)[var4 % 4];
            float[] var18 = var3 ? com.duelsenjoyer.client.util.FxSpriteRenderer.f_j : (var4 % 3 == 0 ? com.duelsenjoyer.client.util.FxSpriteRenderer.f_k : com.duelsenjoyer.client.util.FxSpriteRenderer.f_l);
            a(var18, 0.0F, 0.0F, var16 * var15, var16, var14, com.duelsenjoyer.client.util.FxTextureRenderer.a(var17, var13), false);
         }
      }
   }

   private static void g(SkyDomeRenderer.I_a var0, float var1) {
      for (int var2 = 0; var2 < 40; var2++) {
         float var3 = a(var2 * 43 + 8);
         float var4 = a(var2 * 19 + 4);
         float var5 = a(var2 * 7 + 33);
         float var6 = a(var4 + var0.f_b * (0.01F + var5 * 0.014F));
         double var7 = var3 * 360.0 + Math.sin(var0.f_b * 1.1 + var2) * 0.8;
         double var9 = 3.0 + var6 * 60.0;
         float var11 = var1 * (1.0F - var6) * Math.min(1.0F, var6 * 8.0F) * 0.75F;
         if (!(var11 < 0.02F)) {
            a(var7, var9);
            float var12 = 0.25F + var5 * 0.4F;
            float var13 = 1.0F + 0.08F * (float)Math.sin(var0.f_b * 5.0F + var2);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_f, 0.0F, 0.0F, var12 * var13, var12 / var13, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-2557185, var11), false);
         }
      }
   }

   private static void h(SkyDomeRenderer.I_a var0, float var1) {
      for (int var2 = 0; var2 < 70; var2++) {
         float var3 = a(var2 * 61 + 2);
         float var4 = a(var2 * 17 + 9);
         float var5 = a(var2 * 5 + 77);
         double var6 = var3 * 360.0 + var0.f_b * (0.3 + var5 * 0.5) * (var5 > 0.5F ? 1 : -1);
         double var8 = 5.0 + var4 * 65.0 + Math.sin(var0.f_b * 0.4 + var2) * 1.2;
         float var10 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (0.8F + var5 * 1.6F) + var2 * 1.9F);
         float var11 = var1 * var10 * var10 * 0.6F;
         if (!(var11 < 0.02F)) {
            a(var6, var8);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
               0.0F,
               0.0F,
               0.35F + var5 * 0.3F,
               0.35F + var5 * 0.3F,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var5 > 0.7F ? -6320897 : -9441025, var11),
               false
            );
         }
      }
   }

   private static void i(SkyDomeRenderer.I_a var0, float var1) {
      float var2 = 6.5F;
      int var3 = (int)Math.floor(var0.f_b / var2);
      if (!(a(var3 * 19 + 5) > 0.6F)) {
         float var4 = var0.f_b - var3 * var2;
         float var5 = Math.max(0.0F, 1.0F - var4 / 0.12F)
            + 0.7F * Math.max(0.0F, 1.0F - Math.abs(var4 - 0.32F) / 0.1F)
            + 0.4F * Math.max(0.0F, 1.0F - Math.abs(var4 - 0.6F) / 0.15F);
         if (!(var5 <= 0.01F)) {
            a(a(var3 * 3 + 1) * 360.0, 16.0 + a(var3 * 9) * 18.0);
            float var6 = Math.min(1.0F, var5) * var1;
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 34.0F, 22.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-4665089, 0.42F * var6), false);
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 4.0F, 2.0F, 12.0F, 9.0F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1773825, 0.35F * var6), false);
         }
      }
   }

   private static void f(SkyDomeRenderer.I_a var0, com.duelsenjoyer.client.theme.ThemePreset var1, float var2) {
      int[] var3 = f_R;
      var3[0] = -11930;
      var3[1] = var1.primary;
      var3[2] = var1.secondary;
      var3[3] = -37990;
      var3[4] = -8658958;
      var3[5] = -1;
      var3[6] = -4745994;
      float var4 = a(var0.f_b / 120.0F) * 120.0F;
      boolean var5 = var4 > 100.0F && var4 < 112.0F;
      int var6 = var5 ? 14 : 5;

      for (int var7 = 0; var7 < var6; var7++) {
         float var8 = var5 ? 1.3F + var7 % 5 * 0.23F : 3.6F + var7 * 0.6F;
         float var9 = (var0.f_b + var7 * 1.31F) / var8;
         int var10 = (int)Math.floor(var9);
         float var11 = var9 - var10;
         if (var5 || !(a(var10 * 29 + var7) > 0.75F)) {
            float var12 = a(var10 * 13 + var7 * 5);
            float var13 = a(var10 * 7 + var7);
            float var14 = a(var10 * 17 + var7 * 3);
            int var15 = (int)(a(var10 * 37 + var7 * 11) * (var5 ? 4.0F : 3.0F));
            double var16 = var12 * 360.0;
            double var18 = 20.0 + var13 * 26.0;
            int var20 = var15 == 2 ? -14224 : var3[(int)(var14 * var3.length) % var3.length];
            if (var11 < 0.22F) {
               float var45 = b(var11 / 0.22F);
               a(var16, 2.0 + (var18 - 2.0) * var45);
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_m, 0.0F, 0.0F, 0.35F, 0.35F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-5968, var2), false);

               for (int var46 = 1; var46 <= 4; var46++) {
                  a(
                     com.duelsenjoyer.client.util.FxSpriteRenderer.f_m,
                     0.0F,
                     -var46 * 0.9F,
                     0.25F,
                     0.25F,
                     0.0F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(-14224, var2 * (1.0F - var46 / 5.0F) * 0.6F),
                     false
                  );
               }
            } else {
               float var21 = (var11 - 0.22F) / 0.78F;
               a(var16, var18);
               float var22 = b(var21) * (7.0F + var13 * 4.0F) * (var5 ? 1.2F : 1.0F);
               float var23 = (float)Math.pow(1.0F - var21, var15 == 2 ? 0.9 : 1.3) * var2;
               if (var21 < 0.15F) {
                  a(
                     com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
                     0.0F,
                     0.0F,
                     9.0F,
                     9.0F,
                     0.0F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(var20, 0.5F * var2 * (1.0F - var21 / 0.15F)),
                     false
                  );
               }

               int var24 = var15 == 1 ? 40 : 34;
               int var25 = var15 == 2 ? 5 : 3;
               int var26 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var20, -1, 0.3F);
               float var27 = (var12 - 0.5F) * 0.8F;
               float var28 = (float)Math.cos(var27);
               float var29 = (float)Math.sin(var27);

               for (int var30 = 0; var30 < var24; var30++) {
                  double var31 = var30 * 3.141592653589793 * 2.0 / var24 + var12 * 3.0;
                  float var33 = (float)Math.cos(var31);
                  float var34 = (float)Math.sin(var31);
                  float var35 = var15 == 1 ? var22 : var22 * (0.88F + 0.12F * a(var30 + var10 * 31));

                  for (int var36 = 0; var36 < var25; var36++) {
                     float var37 = Math.max(0.0F, var21 - var36 * 0.035F);
                     float var38 = var35 * b(var37) / Math.max(0.001F, b(var21));
                     float var39 = var37 * var37 * (var15 == 2 ? 9.0F : 4.0F);
                     float var40 = var15 != 3 && !(var21 > 0.6F)
                        ? 1.0F
                        : (a(var30 * 7 + (int)(var0.f_b * 14.0F)) > (var15 == 3 ? 0.55F : 0.45F) ? 1.0F : 0.15F);
                     float var41 = (0.34F - var36 * (var15 == 2 ? 0.05F : 0.08F)) * (var15 == 3 ? 0.8F : 1.0F);
                     float var42 = var33 * var38;
                     float var43 = var34 * var38;
                     if (var15 == 1) {
                        var43 *= 0.45F;
                        float var44 = var42 * var28 - var43 * var29;
                        var43 = var42 * var29 + var43 * var28;
                        var42 = var44;
                     }

                     a(
                        com.duelsenjoyer.client.util.FxSpriteRenderer.f_m,
                        var42,
                        var43 - var39,
                        var41,
                        var41,
                        0.0F,
                        com.duelsenjoyer.client.util.FxTextureRenderer.a(var36 == 0 ? var26 : var20, var23 * var40 * (1.0F - var36 * (var15 == 2 ? 0.15F : 0.3F))),
                        false
                     );
                  }
               }
            }
         }
      }
   }

   private static void j(SkyDomeRenderer.I_a var0, float var1) {
      a(250.0, 6.0);

      for (int var2 = 0; var2 < 12; var2++) {
         float var3 = a(var2 * 13 + 430);
         float var4 = a(var2 * 29 + 431);
         float var5 = a(var2 * 7 + 432);
         float var6 = (float)Math.pow(Math.max(0.0, Math.sin(var0.f_b * (0.8F + var5 * 1.2F) + var2 * 2.4F)), 4.0);
         if (!(var6 < 0.03F)) {
            double var7 = var3 * 3.141592653589793 * 2.0;
            float var9 = 3.0F + var4 * 10.0F;
            float var10 = (0.8F + var5 * 1.0F) * (0.6F + 0.4F * var6);
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_x,
               (float)Math.cos(var7) * var9,
               (float)Math.sin(var7) * var9 * 0.7F,
               var10,
               var10,
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(-3896, 0.8F * var6 * var1),
               false
            );
         }
      }

      float var11 = 0.8F + 0.2F * (float)Math.sin(var0.f_b * 0.5F);

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = f_T[var12];
         a(
            var12 % 2 == 0 ? com.duelsenjoyer.client.util.FxSpriteRenderer.f_g : com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
            -var13 * 0.8F,
            var13 * 0.6F,
            f_U[var12],
            f_U[var12],
            0.0F,
            com.duelsenjoyer.client.util.FxTextureRenderer.a(f_V[var12], 0.12F * var1 * var11),
            false
         );
      }
   }

   private static void k(SkyDomeRenderer.I_a var0, float var1) {
      if (!(var1 < 0.01F)) {
         a(250.0, -2.5);
         float var2 = 0.85F + 0.15F * (float)Math.sin(var0.f_b * 1.7F) * (float)Math.sin(var0.f_b * 0.6F);
         a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.0F, 2.8F, 3.2F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-14208, 0.16F * var1 * var2), false);

         for (int var3 = 0; var3 < 80; var3++) {
            float var4 = a(var3 * 61 + 590);
            float var5 = a(var3 * 23 + 591);
            float var6 = a(var3 * 11 + 592);
            float var7 = (float)Math.pow(Math.max(0.0, Math.sin(var0.f_b * (2.6F + var6 * 4.0F) + var3 * 2.3F)), 10.0);
            if (!(var7 < 0.04F)) {
               float var8 = var5 * var5;
               a((double)(250.0F + (var4 - 0.5F) * (2.5F + var8 * 20.0F)), (double)(-0.25F - var8 * 9.0F));
               float var9 = 0.1F + var8 * 0.3F + var6 * 0.08F;
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_m,
                  0.0F,
                  0.0F,
                  var9 * 1.8F,
                  var9 * 0.7F,
                  0.0F,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(-3384, 0.9F * var7 * var1 * (1.0F - 0.4F * var8)),
                  false
               );
            }
         }
      }
   }

   private static void l(SkyDomeRenderer.I_a var0, float var1) {
      float var2 = 150.0F;
      float var3 = 16.0F;
      int var4 = (int)Math.floor(var0.f_b / var2);
      float var5 = var0.f_b - var4 * var2 - 40.0F;
      if (!(var5 < 0.0F) && !(var5 > var3) && !(var1 < 0.01F)) {
         float var6 = (float)Math.sin(3.141592653589793 * var5 / var3);
         a(a(var4 * 3 + 520) * 360.0, 50.0 + a(var4 * 5 + 521) * 20.0);

         for (int var7 = 0; var7 < 14; var7++) {
            float var8 = 0.9F + a(var7 * 7 + 522) * 1.1F;
            float var9 = (var5 + a(var7 * 13 + 523) * var8) / var8;
            int var10 = (int)Math.floor(var9);
            float var11 = (var9 - var10) / 0.5F;
            if (!(var11 >= 1.0F) && !(a(var10 * 31 + var7 * 17 + var4) > var6)) {
               float var12 = a(var10 * 11 + var7 * 5 + var4 * 3) * 6.2831855F;
               float var13 = 3.0F + a(var10 * 19 + var7) * 14.0F;
               float var14 = var13 + b(var11) * (5.0F + a(var10 * 23 + var7) * 6.0F);
               float var15 = Math.min(var14 - var13 + 0.5F, 3.5F);
               float var16 = (float)Math.cos(var12);
               float var17 = (float)Math.sin(var12);
               float var18 = var1 * a(var11, 0.2F) * 0.9F;
               int var19 = f_H[var10 + var7 & 3];
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_o,
                  var16 * (var14 - var15 * 0.5F),
                  var17 * (var14 - var15 * 0.5F),
                  var15 * 0.5F,
                  0.22F,
                  var12,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var19, var18),
                  false
               );
               a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, var16 * var14, var17 * var14, 0.5F, 0.5F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, 0.45F * var18), false);
            }
         }
      }
   }

   private static void m(SkyDomeRenderer.I_a var0, float var1) {
      float var2 = 64.0F;
      float var3 = 11.0F;
      int var4 = (int)Math.floor(var0.f_b / var2);
      float var5 = var0.f_b - var4 * var2 - 20.0F;
      if (!(var5 < 0.0F) && !(var5 > var3)) {
         float var6 = var5 / var3;
         float var7 = a(var4 * 5 + 551) > 0.5F ? 1.0F : -1.0F;
         a(a(var4 * 3 + 550) * 360.0 + var7 * (var6 - 0.5F) * 90.0, 14.0 + Math.sin(var6 * 3.141592653589793) * 10.0);
         float var8 = var1 * a(var6, 0.15F) * 0.9F;
         float var9 = 0.6F + 0.4F * (float)Math.sin(var6 * 3.141592653589793);

         for (int var10 = 0; var10 < 36; var10++) {
            float var11 = a(var10 * 31 + 552);
            float var12 = a(var10 * 43 + 553);
            float var13 = var11 * 6.283F + var0.f_b * (1.4F + var12 * 0.8F) * var7;
            float var14 = (2.0F + var12 * 6.0F) * var9;
            float var15 = (float)Math.cos(var13) * var14 - var7 * var12 * 3.0F;
            float var16 = (float)Math.sin(var13) * var14 * 0.55F + (var11 - 0.5F) * 2.0F;
            float var17 = 0.3F + 0.7F * Math.abs((float)Math.cos(var0.f_b * (2.0F + var12) + var10));
            float var18 = 0.32F + var12 * 0.18F;
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_j,
               var15,
               var16,
               var18 * var17,
               var18,
               var0.f_b * (2.0F + var11 * 2.0F) + var10,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(f_P[var10 & 3], var8),
               false
            );
         }
      }
   }

   private static void n(SkyDomeRenderer.I_a var0, float var1) {
      for (int var2 = 0; var2 < 5; var2++) {
         float var3 = a(var2 * 37 + 560);
         float var4 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (0.03F + var3 * 0.02F) + var2 * 2.0F);
         float var5 = var1 * var4 * var4 * 0.11F;
         if (!(var5 < 0.005F)) {
            a(var3 * 360.0 + var2 * 72.0 + var0.f_b * (0.15 + var3 * 0.1), 9.0 + var3 * 5.0);
            float var6 = 0.12F + (float)Math.sin(var0.f_b * 0.2F + var2) * 0.04F;
            float var7 = (float)Math.sin(var6);
            float var8 = (float)Math.cos(var6);

            for (int var9 = 0; var9 < 9; var9++) {
               float var10 = a(var9 * 13 + var2 * 101 + 561);
               float var11 = (var9 - 4) * 0.9F + (var10 - 0.5F) * 0.6F;
               float var12 = 4.5F + var10 * 4.0F;
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_t,
                  var11 + var12 * var7,
                  -var12 * var8,
                  0.35F + var10 * 0.5F,
                  var12,
                  var6,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(-7693646, var5 * (0.6F + 0.4F * var10)),
                  false
               );
            }
         }
      }
   }

   private static void o(SkyDomeRenderer.I_a var0, float var1) {
      for (int var2 = 0; var2 < 5; var2++) {
         float var3 = a(var2 * 53 + 540);
         float var4 = a(var2 * 17 + 541);
         float var5 = a(var2 * 29 + 542);
         float var6 = a(var4 + var0.f_b * (0.003F + var5 * 0.002F));
         float var7 = var1 * a(var6, 0.15F) * 0.8F;
         if (!(var7 < 0.01F)) {
            a(var3 * 360.0 + Math.sin(var0.f_b * 0.05 + var2) * 6.0, 8.0 + var6 * 50.0);
            float var8 = 0.5F + 0.5F * (float)Math.sin(var0.f_b * (1.2F + var5 * 0.6F) + var2 * 2.0F);
            float var9 = 1.1F + var5 * 0.8F;
            int var10 = var5 > 0.5F ? -4875009 : -8588033;
            a(
               com.duelsenjoyer.client.util.FxSpriteRenderer.f_c,
               0.0F,
               0.0F,
               var9 * (1.0F + 0.15F * var8),
               var9 * (0.75F - 0.12F * var8),
               0.0F,
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var10, 0.35F * var7),
               false
            );
            a(com.duelsenjoyer.client.util.FxSpriteRenderer.f_c, 0.0F, 0.1F * var9, var9 * 0.5F, var9 * 0.35F, 0.0F, com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, 0.25F * var7), false);

            for (int var11 = 0; var11 < 5; var11++) {
               float var12 = (var11 - 2) * 0.28F * var9 * (1.0F + 0.1F * var8) + (float)Math.sin(var0.f_b * 1.3F + var11 + var2) * 0.12F * var9;
               float var13 = var9 * (1.4F + 0.4F * a(var11 + var2 * 7 + 543)) * (1.0F - 0.15F * var8);
               float var14 = (float)Math.sin(var0.f_b * 0.9F + var11 * 1.1F + var2) * 0.12F;
               a(
                  com.duelsenjoyer.client.util.FxSpriteRenderer.f_t,
                  var12 + var13 * (float)Math.sin(var14),
                  -0.2F * var9 - var13 * (float)Math.cos(var14),
                  0.18F * var9,
                  var13,
                  var14,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var10, 0.3F * var7),
                  false
               );
            }
         }
      }
   }

   static {
      for (int var0 = 0; var0 <= 40; var0++) {
         float var1 = var0 / 40.0F;
         double var2 = Math.toRadians(SkyTextureGenerator.a(var1));
         f_r[var0] = (float)Math.sin(var2);
         f_s[var0] = (float)Math.cos(var2);
         f_t[var0] = var1;
      }

      f_r[41] = -1.0F;
      f_s[41] = 0.0F;
      f_t[41] = 1.0F;
      f_w = new int[]{-5718273, -4140801, -2300161, -591873, -3100, -8784, -16246};
      f_E = new float[][]{{0.0F, 0.0F}, {1.3F, 0.5F}, {2.1F, -0.4F}, {0.7F, 1.5F}, {-0.9F, 0.9F}, {1.7F, 1.8F}, {-0.3F, -1.2F}, {2.8F, 0.9F}};
      f_F = new int[]{-20240, -6291472, -3623681, -10056, -1};
      f_H = new int[]{-1, -3615489, -1906448, -5917444};
      f_I = new int[]{-11654, -18325, -6488};
      f_J = new int[]{-8388634, -1004548, -4667137, -6922};
      f_K = new int[]{-11654, -5960, -25408, -3629825};
      f_L = new int[]{-11930, -5968, -14224};
      f_M = new int[]{-24512, -5213953, -7536720};
      f_N = new int[]{-6291488, -3610369, -1};
      f_O = new int[]{-12966832, -14017990, -11916736};
      f_P = new int[]{-15140, -10520, -415532, -6928};
      f_Q = new int[]{-1550068, -680192, -3593686, -18685};
      f_R = new int[7];
      f_S = new int[]{0, 1, 2, 1};
      f_T = new float[]{7.0F, 12.0F, 18.0F, 26.0F};
      f_U = new float[]{1.6F, 0.9F, 2.4F, 1.3F};
      f_V = new int[]{-6291472, -12150, -8395009, -20320};
      f_W = new int[]{-42296, -10817281, -4883457, -1};
   }

   static final class I_a {
      com.duelsenjoyer.client.theme.ThemePreset f_a;
      float f_b;
      float f_c;
      float f_d;
      float f_e;
      float f_f;
      float f_g;
      boolean f_h;
   }
}
