package com.duelsenjoyer.client.util;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D.Float;
import java.awt.image.BufferedImage;

public final class BlockPlaceUtil {
   public static final int f_a = 256;
   public static final int f_b = 8;
   public static final int f_c = 4;
   public static final int f_d = 2048;
   public static final int f_e = 1024;
   public static final int f_f = 0;
   public static final int f_g = 1;
   public static final int f_h = 2;
   public static final int f_i = 3;
   public static final int f_j = 4;
   public static final int f_k = 5;
   public static final int f_l = 6;
   public static final int f_m = 7;
   public static final int f_n = 8;
   public static final int f_o = 9;
   public static final int f_p = 10;
   public static final int f_q = 11;
   public static final int f_r = 12;
   public static final int f_s = 13;
   public static final int f_t = 14;
   public static final int f_u = 15;
   public static final int f_v = 16;
   public static final int f_w = 17;
   public static final int f_x = 18;
   public static final int f_y = 19;
   public static final int f_z = 20;
   public static final int f_A = 21;
   public static final int f_B = 22;
   public static final int f_C = 23;
   public static final int f_D = 24;
   public static final int f_E = 27;
   public static final int f_F = 28;
   public static final int f_G = 29;
   public static final int f_H = 30;
   public static final int f_I = 31;
   public static final float[][] f_J = new float[31][];

   private BlockPlaceUtil() {
   }

   public static int[] a() {
      int[] var0 = new int[2097152];
      a(var0, 0, (var0x, var1, var2) -> a(var2, b(a(var0x, var1), 0.36F), 1.0F));
      a(var0, 1, (var0x, var1, var2) -> a(var2, 1.0F - a(0.45F, 1.0F, a(var0x, var1)), 1.0F));
      a(var0, 2, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1);
         a(var2, Math.min(1.0F, b(var3 / 0.3F, 0.4F) + b(var3, 0.3F) * 0.4F), 1.0F);
      });
      a(var0, 3, BlockPlaceUtil::a);
      a(var0, 4, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1);
         float var4 = 1.0F - a(0.84F, 0.97F, var3);
         float var5 = Math.max(0.0F, 1.0F - Math.abs(var3 - 0.86F) / 0.08F);
         float var6 = 0.5F + 0.12F * (float)Math.cos(var3 * 9.0F);
         a(var2, var4 * (var6 * 0.8F + var5 * 0.45F), 1.0F);
      });
      a(var0, 5, BlockPlaceUtil::b);
      a(var0, 6, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1);
         float var4 = b(var3, 0.84F, 0.07F) + b(var3, 0.58F, 0.06F) * 0.35F;
         a(var2, var4 * (1.0F - a(0.92F, 1.0F, var3)), 1.0F);
      });
      a(var0, 7, (var0x, var1, var2) -> {
         float var3 = (var1 + 1.0F) * 0.5F;
         float var4 = 0.12F + 0.14F * var3;
         float var5 = (float)Math.exp(-(var0x * var0x) / (var4 * var4)) * a(0.0F, 0.75F, var3) * (1.0F - a(0.93F, 1.0F, var3));
         a(var2, var5, 0.85F + 0.15F * var3);
      });
      a(var0, 8, (var0x, var1, var2) -> a(var0x, var1, var2, 0));
      a(var0, 9, (var0x, var1, var2) -> a(var0x, var1, var2, 1));
      a(var0, 10, (var0x, var1, var2) -> a(var0x, var1, var2, 2));
      a(var0, 11, BlockPlaceUtil::c);
      a(var0, 12, (var0x, var1, var2) -> a(var0x, var1, var2, false));
      a(var0, 13, (var0x, var1, var2) -> a(var0x, var1, var2, true));
      a(var0, 14, BlockPlaceUtil::d);
      a(var0, 15, (var0x, var1, var2) -> b(var0x, var1, var2, true));
      a(var0, 16, (var0x, var1, var2) -> b(var0x, var1, var2, false));
      a(var0, 17, BlockPlaceUtil::e);
      a(var0, 18, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1, 0.86F, 0.86F, 0.12F);
         float var4 = 1.0F - 0.18F * (float)Math.exp(-(var0x - 0.1F) * (var0x - 0.1F) / 0.004F);
         float var5 = 0.86F + 0.14F * (float)Math.cos((var0x + var1 * 0.6F) * 3.0F);
         a(var2, var3, var4 * var5);
      });
      a(var0, 19, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1);
         float var4 = 1.0F - a(0.8F, 0.9F, var3);
         float var5 = 0.78F + 0.22F * (1.0F - var3) + 0.25F * (float)Math.exp(-((var0x + 0.3F) * (var0x + 0.3F) + (var1 + 0.3F) * (var1 + 0.3F)) / 0.05F);
         a(var2, var4, Math.min(1.0F, var5 - 0.12F * b(var3, 0.7F, 0.05F)));
      });
      a(var0, 20, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1 * 0.85F);
         a(var2, Math.min(1.0F, b(var3 / 0.22F, 0.45F) + b(var3, 0.28F) * 0.55F), 1.0F);
      });
      a(var0, 21, (var0x, var1, var2) -> a(var0x, var1, var2, 3.1F));
      a(var0, 22, (var0x, var1, var2) -> a(var0x, var1, var2, 17.7F));
      a(var0, 23, BlockPlaceUtil::f);
      a(var0, 27, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1);
         if (var3 >= 1.0F) {
            a(var2, 0.0F, 1.0F);
         } else {
            float var4 = (1.0F - var3 * var3) * 0.32F;
            float var5 = a(0.55F, 0.9F, var3) * (1.0F - a(0.9F, 1.0F, var3)) * 0.75F;
            float var6 = (float)Math.exp(-((var0x + 0.32F) * (var0x + 0.32F) + (var1 + 0.36F) * (var1 + 0.36F)) / 0.025F) * 0.7F;
            float var7 = b(var3, 0.5F) * 0.25F;
            a(var2, Math.min(1.0F, var4 + var5 + var6 + var7), 1.0F);
         }
      });
      a(var0, 28, (var0x, var1, var2) -> a(var2, (float)Math.exp(-var0x * var0x / 0.09F) * (1.0F - a(0.8F, 1.0F, Math.abs(var0x))), 1.0F));
      a(var0, 29, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1);
         float var4 = 1.0F + 0.06F * (float)Math.sin(Math.atan2(var1, var0x) * 7.0);
         a(var2, Math.min(1.0F, 1.0F - a(0.35F * var4, 0.6F * var4, var3) + b(var3, 0.35F) * 0.35F), 0.85F + 0.15F * (1.0F - var3));
      });
      a(var0, 30, (var0x, var1, var2) -> {
         float var3 = a(var0x, var1, 0.11F, 0.9F, 0.06F);
         float var4 = 0.75F + 0.25F * a(0.04F, 0.1F, Math.abs(var0x));
         a(var2, Math.min(1.0F, var3 * var4 + b(a(var0x * 3.0F, var1), 0.4F) * 0.25F), 1.0F);
      });
      a(var0);
      return var0;
   }

   private static void a(float var0, float var1, float[] var2) {
      float var3 = a(var0, var1);
      float var4 = b(var3 / 0.25F, 0.4F);
      float var5 = (float)(
         Math.exp(-Math.abs(var0) * 9.0) * Math.exp(-var1 * var1 / 0.0025) + Math.exp(-Math.abs(var1) * 9.0) * Math.exp(-var0 * var0 / 0.0025)
      );
      float var6 = (var0 + var1) * 0.7071F;
      float var7 = (var0 - var1) * 0.7071F;
      float var8 = (float)(
            Math.exp(-Math.abs(var6) * 16.0) * Math.exp(-var7 * var7 / 0.0016) + Math.exp(-Math.abs(var7) * 16.0) * Math.exp(-var6 * var6 / 0.0016)
         )
         * 0.4F;
      float var9 = b(var3, 0.3F) * 0.3F;
      a(var2, Math.min(1.0F, var4 + (var5 + var8) * (1.0F - a(0.7F, 1.0F, var3)) + var9), 1.0F);
   }

   private static void b(float var0, float var1, float[] var2) {
      float var3 = a(var0, var1);
      float var4 = 1.0F - a(0.9F, 0.97F, var3);
      float var5 = a(0.62F, 0.9F, var3) * 0.85F;
      float var6 = 0.08F;
      float var7 = (float)Math.exp(-((var0 + 0.36F) * (var0 + 0.36F) + (var1 + 0.38F) * (var1 + 0.38F)) / 0.012F);
      float var8 = b(var3, 0.72F, 0.05F) * a(0.0F, 0.5F, var0 + var1) * 0.45F;
      a(var2, Math.min(1.0F, var4 * (var6 + var5 + var8) + var7), 1.0F);
   }

   private static void c(float var0, float var1, float[] var2) {
      float var3 = c(var0, var1);
      float var4 = 1.0F - a(0.68F, 0.72F, var3);
      float var5 = b(var3, 0.67F, 0.035F);
      float var6 = b(var3, 0.38F, 0.025F) * 0.6F;
      float var7 = (float)Math.atan2(var1, var0);
      float var8 = (float)Math.pow(Math.abs(Math.cos(var7 * 3.0)), 60.0) * 0.35F * (1.0F - a(0.3F, 0.7F, var3));
      float var9 = b(a(var0, var1), 0.35F) * 0.25F;
      a(var2, Math.min(1.0F, var4 * (0.22F + var5 * 0.8F + var6 + var8) + var9), 1.0F);
   }

   private static void a(float var0, float var1, float[] var2, int var3) {
      float var4 = a(var0, var1);
      float var5 = (float)Math.atan2(var1, var0);
      float var6 = 1.0471976F;
      float var7 = (float)(var5 - Math.floor(var5 / var6) * var6);
      float var8 = Math.min(var7, var6 - var7);
      float var9 = var4 * (float)Math.cos(var8);
      float var10 = var4 * (float)Math.sin(var8);
      float var12 = 0.5F;
      float var13 = 0.866F;
      float var19;
      if (var3 == 0) {
         var19 = a(var9, var10, 0.0F, 0.0F, 0.88F, 0.0F) - 0.032F;
         float[] var14 = new float[]{0.28F, 0.5F, 0.7F};
         float[] var15 = new float[]{0.3F, 0.22F, 0.12F};

         for (int var16 = 0; var16 < 3; var16++) {
            var19 = Math.min(var19, a(var9, var10, var14[var16], 0.0F, var14[var16] + var12 * var15[var16], var13 * var15[var16]) - 0.024F);
         }

         var19 = Math.min(var19, var4 - 0.11F);
      } else if (var3 == 1) {
         float var23 = 0.085F * (1.0F - var9 / 0.95F) + 0.018F;
         var19 = Math.max(Math.abs(var10) - var23, var9 - 0.82F);
         var19 = Math.min(var19, c(var0, var1) - 0.2F);
         var19 = Math.min(var19, Math.abs(var9 - 0.8F) * 0.8F + Math.abs(var10) - 0.09F);
      } else {
         var19 = a(var9, var10, 0.0F, 0.0F, 0.9F, 0.0F) - 0.026F;

         for (int var24 = 0; var24 < 9; var24++) {
            float var26 = 0.14F + var24 * 0.085F;
            float var28 = 0.2F * (1.0F - var26 / 0.95F) + 0.03F;
            var19 = Math.min(var19, a(var9, var10, var26, 0.0F, var26 + var12 * var28, var13 * var28) - 0.015F);
         }

         var19 = Math.min(var19, var4 - 0.08F);
      }

      float var25 = 0.012F;
      float var27 = 1.0F - a(-var25, var25, var19);
      float var29 = b(var4, 0.38F) * 0.22F;
      float var17 = var3 == 1 ? 0.82F + 0.18F * a(-0.04F, 0.0F, var19) : 0.92F + 0.08F * (1.0F - var4);
      float var18 = var3 == 1 ? b(c(var0, var1), 0.2F, 0.018F) * 0.4F : 0.0F;
      a(var2, Math.min(1.0F, var27 * (1.0F - var18 * 0.5F) + var29), var17);
   }

   private static void a(float var0, float var1, float[] var2, boolean var3) {
      float var4 = (0.86F - var1) / 1.72F;
      float var5 = var3 ? var0 + 0.08F * var4 * var4 : var0;
      float var6 = 0.56F * (float)Math.sqrt(Math.max(0.0, 1.0 - (var4 - 0.62F) / 0.62F * ((var4 - 0.62F) / 0.62F)));
      if (var3) {
         var6 *= 0.88F;
      }

      float var7 = var6 - Math.abs(var5);
      float var8 = var6 > 0.001F ? Math.abs(var5) / var6 : 1.0F;
      float var9 = 1.0F - 0.1F * var8 * var8 * var8 * var8 - var4;
      float var10 = var4 - (1.0F - 0.11F * Math.max(0.0F, 1.0F - Math.abs(var5) / 0.1F));
      float var11 = Math.min(var7, Math.min(var9 * 1.4F, -var10 * 1.4F));
      float var12 = a(-0.008F, 0.008F, var11) * (var4 > 0.0F ? 1.0F : 0.0F);
      float var13 = (float)Math.atan2(var5, var4 + 0.15F);
      float var14 = (float)Math.pow(Math.abs(Math.cos(var13 * 13.0)), 24.0) * 0.07F * a(0.05F, 0.4F, var4);
      float var15 = 0.7F + 0.3F * (float)Math.sqrt(Math.min(1.0F, var4 * 1.3F)) - var14;
      if (var3) {
         var15 -= 0.12F * a(-0.3F, 0.5F, var5);
      }

      var15 *= 0.94F + 0.06F * d(var0 * 6.0F, var1 * 6.0F, 4.0F);
      a(var2, var12, var15);
   }

   private static void d(float var0, float var1, float[] var2) {
      float var3 = 0.3F;
      float var4 = var0;
      float var5 = var3 - var1;
      float var6 = a(var4, var5);
      float var7 = (float)Math.atan2(var4, var5);
      float[] var8 = new float[]{0.0F, 0.95F, -0.95F, 1.95F, -1.95F};
      float[] var9 = new float[]{0.95F, 0.84F, 0.84F, 0.52F, 0.52F};
      float var10 = 0.26F;

      for (int var11 = 0; var11 < 5; var11++) {
         float var12 = Math.abs(d(var7, var8[var11]));
         float var13 = Math.max(0.0F, 1.0F - var12 / 0.82F);
         var10 = Math.max(var10, var9[var11] * (float)Math.pow(var13, 1.600000023841858) + 0.26F * (1.0F - var13));
      }

      var10 *= 1.0F - 0.055F * (float)Math.pow(Math.abs(Math.sin(var7 * 9.0F)), 0.699999988079071) * a(0.25F, 0.5F, var10);
      float var20 = var10 - var6;
      float var21 = a(-0.01F, 0.01F, var20);
      float var22 = 0.0F;

      for (int var14 = 0; var14 < 5; var14++) {
         float var15 = (float)Math.sin(var8[var14]) * var9[var14] * 0.9F;
         float var16 = (float)Math.cos(var8[var14]) * var9[var14] * 0.9F;
         float var17 = a(var4, var5, 0.0F, 0.0F, var15, var16);
         float var18 = Math.min(1.0F, var6 / (var9[var14] * 0.9F));
         var22 = Math.max(var22, 1.0F - a(0.004F, 0.014F * (1.0F - var18 * 0.6F), var17));
      }

      float var23 = 1.0F - a(0.012F, 0.022F, a(var0, var1, 0.0F, var3, 0.04F, 0.98F));
      a(var2, var0, var1, Math.max(var21, var23), var22, var20, var23);
   }

   private static void b(float var0, float var1, float[] var2, boolean var3) {
      float var4 = 0.62F;
      float var5 = -0.92F;
      float var6 = (var4 - var1) / (var4 - var5);
      float var7;
      if (var3) {
         float var8 = 0.44F
            * (float)Math.pow(Math.max(0.0, Math.sin(3.141592653589793 * Math.min(1.0F, Math.max(0.0F, var6)) * 0.95 + 0.05)), 0.8)
            * (1.0F - 0.1F * var6);
         float var9 = 0.58F + 0.42F * (float)Math.pow(Math.abs(Math.cos(3.141592653589793 * var6 * 3.6)), 0.55);
         var7 = var8 * var9;
      } else {
         var7 = 0.47F * (float)Math.pow(Math.max(0.0, Math.sin(3.141592653589793 * Math.min(1.0F, Math.max(0.0F, var6)))), 0.65) * (1.0F - 0.3F * var6);
         var7 *= 1.0F - 0.05F * (float)Math.abs(Math.sin(var6 * 70.0F));
      }

      float var20 = !(var6 < 0.0F) && !(var6 > 1.0F) ? var7 - Math.abs(var0) : -1.0F;
      float var21 = a(-0.01F, 0.01F, var20);
      float var10 = 1.0F - a(0.006F, 0.016F * (1.0F - 0.6F * var6), Math.abs(var0));
      float var11 = 0.0F;
      int var12 = var3 ? 4 : 8;

      for (int var13 = 1; var13 <= var12; var13++) {
         float var14 = var3 ? (var13 - 0.0F) / 3.6F : var13 / (var12 + 1.5F);
         if (var14 > 0.95F) {
            break;
         }

         float var15 = var4 - var14 * (var4 - var5);
         float var16 = var3 ? 0.36F : 0.32F * (1.0F - var14 * 0.5F);
         float var17 = Math.abs(var0);
         float var18 = a(var17, var1, 0.0F, var15, var16, var15 - var16 * (var3 ? 0.55F : 0.75F));
         var11 = Math.max(var11, 1.0F - a(0.003F, 0.009F, var18));
      }

      float var22 = 1.0F - a(0.012F, 0.02F, a(var0, var1, 0.0F, var4, 0.02F, 0.98F));
      a(var2, var0, var1, Math.max(var21, var22), Math.max(var10, var11 * 0.8F), var20, var22);
   }

   private static void e(float var0, float var1, float[] var2) {
      float var3 = 0.55F;
      float var4 = var0;
      float var5 = var3 - var1;
      float var6 = a(var4, var5);
      float var7 = (float)Math.atan2(var4, var5);
      float var8 = 0.92F * (1.0F - 0.3F * (float)Math.exp(-var7 * var7 / 0.008F)) * (1.0F + 0.025F * (float)Math.sin(var7 * 23.0F));
      float var9 = 1.05F - Math.abs(var7);
      float var10 = Math.min(var8 - var6, var9 * var6 * 0.9F);
      float var11 = a(-0.01F, 0.01F, var10) * (var5 > -0.02F ? 1.0F : 0.0F);
      float var12 = (float)Math.pow(Math.abs(Math.cos(var7 * 38.0F)), 18.0) * 0.6F * a(0.1F, 0.4F, var6);
      float var13 = 1.0F - a(0.011F, 0.02F, a(var0, var1, 0.0F, var3, -0.03F, 0.98F));
      a(var2, var0, var1, Math.max(var11, var13), var12, var10, var13);
   }

   private static void a(float[] var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 0.86F + 0.14F * a(0.0F, 0.08F, var5);
      float var8 = 0.86F + 0.14F * d(var1 * 5.0F + 3.0F, var2 * 5.0F, 7.0F);
      float var9 = Math.max(0.0F, 1.0F - 0.3F * var4) * var7 * var8;
      if (var6 > 0.5F && var5 < 0.0F) {
         var9 = 0.62F;
      }

      a(var0, var3, var9);
   }

   private static void a(float var0, float var1, float[] var2, float var3) {
      float var4 = a(var0, var1 * 1.15F);
      float var5 = (float)Math.pow(Math.max(0.0F, 1.0F - var4 * var4), 1.6);
      float var6 = d(var0 * 2.2F + var3, var1 * 3.0F - var3, var3);
      float var7 = a(0.25F, 0.85F, var6 * 0.7F + var5 * 0.55F) * var5;
      a(var2, var7 * 0.9F, 1.0F);
   }

   private static void f(float var0, float var1, float[] var2) {
      float var3 = -0.12F;
      float var4 = 1.0F - a(0.008F, 0.016F, a(var0, var1, 0.0F, var3, 0.0F, 0.78F));
      var4 = Math.max(var4, 1.0F - a(0.05F, 0.08F, a(var0 * 1.6F, var1 - 0.82F)));
      float var5 = var0;
      float var6 = var3 - var1;
      float var7 = a(var5, var6);
      float var8 = (float)Math.atan2(var5, var6);
      if (var6 > -0.05F && Math.abs(var8) < 1.35F && var7 < 0.82F) {
         float var9 = 26.0F;
         float var10 = (float)Math.abs(Math.sin(var8 * var9 * 0.5F));
         float var11 = (float)Math.pow(1.0F - var10, 24.0) * (1.0F - var7 / 0.82F * 0.4F);
         float var12 = (float)Math.exp(-(var7 - 0.72F) * (var7 - 0.72F) / 0.01F) * 0.35F;
         var4 = Math.max(var4, Math.min(1.0F, var11 + var12 * (1.0F - a(1.0F, 1.35F, Math.abs(var8)))));
      }

      var4 = Math.max(var4, b(a(var0, var1 + 0.35F), 0.4F) * 0.18F);
      a(var2, var4, 1.0F);
   }

   private static void a(int[] var0) {
      for (int var1 = 0; var1 < 3; var1++) {
         BufferedImage var2 = new BufferedImage(256, 256, 2);
         Graphics2D var3 = var2.createGraphics();
         var3.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var3.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         var3.translate(128.0, 128.0);
         var3.scale(128.0, 128.0);
         var3.setColor(Color.WHITE);
         float var4 = var1 == 0 ? -0.62F : (var1 == 1 ? -0.08F : 0.42F);
         float var5 = var1 == 0 ? -0.3F : (var1 == 1 ? -0.1F : 0.18F);

         for (int var6 = -1; var6 <= 1; var6 += 2) {
            Float var7 = new Float();
            var7.moveTo(0.06F * var6, -0.06F);
            var7.quadTo(0.45F * var6, var5 - 0.12F, 0.94F * var6, var4);
            float[] var8 = new float[]{0.78F, 0.56F, 0.34F, 0.1F};
            float var9 = 0.94F;
            float var10 = var4;

            for (int var11 = 0; var11 < var8.length; var11++) {
               float var12 = var8[var11];
               float var13 = var5 + 0.18F + (var12 - 0.1F) * (var4 - var5) * 0.6F + (var11 == var8.length - 1 ? 0.06F : 0.0F);
               float var14 = (var9 + var12) * 0.5F;
               float var15 = Math.max(var10, var13) - 0.1F;
               var7.quadTo(var14 * var6, var15, var12 * var6, var13);
               var9 = var12;
               var10 = var13;
            }

            var7.closePath();
            var3.fill(var7);
         }

         var3.fill(new java.awt.geom.Ellipse2D.Float(-0.1F, -0.14F, 0.2F, 0.34F));
         var3.fill(new java.awt.geom.Ellipse2D.Float(-0.075F, -0.24F, 0.15F, 0.13F));
         Float var16 = new Float();
         var16.moveTo(-0.07F, -0.2F);
         var16.lineTo(-0.055F, -0.32F);
         var16.lineTo(-0.02F, -0.22F);
         var16.lineTo(0.02F, -0.22F);
         var16.lineTo(0.055F, -0.32F);
         var16.lineTo(0.07F, -0.2F);
         var16.closePath();
         var3.fill(var16);
         var3.dispose();
         int var17 = 24 + var1;
         int var18 = var17 % 8 * 256;
         int var19 = var17 / 8 * 256;

         for (int var20 = 0; var20 < 256; var20++) {
            for (int var21 = 0; var21 < 256; var21++) {
               int var22 = var2.getRGB(var21, var20) >>> 24;
               var0[(var19 + var20) * 2048 + var18 + var21] = var22 << 24 | 16777215;
            }
         }
      }
   }

   private static void a(int[] var0, int var1, BlockPlaceUtil.I_a var2) {
      int var3 = var1 % 8 * 256;
      int var4 = var1 / 8 * 256;
      float[] var5 = new float[2];

      for (int var6 = 0; var6 < 256; var6++) {
         for (int var7 = 0; var7 < 256; var7++) {
            float var8 = 0.0F;
            float var9 = 0.0F;

            for (int var10 = 0; var10 < 4; var10++) {
               float var11 = (var7 + 0.25F + (var10 & 1) * 0.5F) / 256.0F * 2.0F - 1.0F;
               float var12 = (var6 + 0.25F + (var10 >> 1) * 0.5F) / 256.0F * 2.0F - 1.0F;
               var2.at(var11, var12, var5);
               var8 += var5[0];
               var9 += var5[1];
            }

            var8 *= 0.25F;
            var9 *= 0.25F;
            int var15 = Math.min(var7, 255 - var7);
            int var16 = Math.min(var6, 255 - var6);
            if (var15 < 2 || var16 < 2) {
               var8 = 0.0F;
            }

            int var17 = Math.round(a(var9) * 255.0F);
            var0[(var4 + var6) * 2048 + var3 + var7] = Math.round(a(var8) * 255.0F) << 24 | var17 << 16 | var17 << 8 | var17;
         }
      }
   }

   private static void a(float[] var0, float var1, float var2) {
      var0[0] = var1;
      var0[1] = var2;
   }

   private static float a(float var0, float var1) {
      return (float)Math.sqrt(var0 * var0 + var1 * var1);
   }

   private static float a(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   private static float a(float var0, float var1, float var2) {
      float var3 = a((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float b(float var0, float var1, float var2) {
      float var3 = a(1.0F - Math.abs(var0 - var1) / var2);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float b(float var0, float var1) {
      if (var0 >= 1.0F) {
         return 0.0F;
      }

      float var2 = (float)Math.exp(-var0 * var0 / (2.0F * var1 * var1));
      float var3 = (float)Math.exp(-1.0F / (2.0F * var1 * var1));
      return (var2 - var3) / (1.0F - var3);
   }

   private static float c(float var0, float var1) {
      float var2 = Math.abs(var0);
      float var3 = Math.abs(var1);
      return Math.max(var2 * 0.866F + var3 * 0.5F, var3);
   }

   private static float d(float var0, float var1) {
      float var2 = var0 - var1;

      while (var2 > 3.141592653589793) {
         var2 -= 6.2831855F;
      }

      while (var2 < -3.141592653589793) {
         var2 += 6.2831855F;
      }

      return var2;
   }

   private static float a(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      float var7 = var5 - var3;
      float var8 = a(((var0 - var2) * var6 + (var1 - var3) * var7) / (var6 * var6 + var7 * var7 + 1.0E-9F));
      float var9 = var0 - var2 - var6 * var8;
      float var10 = var1 - var3 - var7 * var8;
      return (float)Math.sqrt(var9 * var9 + var10 * var10);
   }

   private static float a(float var0, float var1, float var2, float var3, float var4) {
      float var5 = Math.abs(var0) - var2 + var4;
      float var6 = Math.abs(var1) - var3 + var4;
      float var7 = a(Math.max(var5, 0.0F), Math.max(var6, 0.0F)) + Math.min(Math.max(var5, var6), 0.0F) - var4;
      return 1.0F - a(-0.01F, 0.01F, var7);
   }

   private static float a(int var0, int var1, float var2) {
      int var3 = var0 * 374761393 + var1 * 668265263 + (int)(var2 * 1000.0F) * 1442695041;
      var3 = (var3 ^ var3 >>> 13) * 1274126177;
      return ((var3 ^ var3 >>> 16) & 2147483647) / 2.1474836E9F;
   }

   private static float c(float var0, float var1, float var2) {
      int var3 = (int)Math.floor(var0);
      int var4 = (int)Math.floor(var1);
      float var5 = var0 - var3;
      float var6 = var1 - var4;
      var5 = var5 * var5 * (3.0F - 2.0F * var5);
      var6 = var6 * var6 * (3.0F - 2.0F * var6);
      float var7 = a(var3, var4, var2);
      float var8 = a(var3 + 1, var4, var2);
      float var9 = a(var3, var4 + 1, var2);
      float var10 = a(var3 + 1, var4 + 1, var2);
      return var7 + (var8 - var7) * var5 + (var9 - var7) * var6 + (var7 - var8 - var9 + var10) * var5 * var6;
   }

   private static float d(float var0, float var1, float var2) {
      float var3 = 0.0F;
      float var4 = 0.5F;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         var3 += c(var0, var1, var2 + var6) * var4;
         var5 += var4;
         var0 *= 2.03F;
         var1 *= 2.03F;
         var4 *= 0.5F;
      }

      return var3 / var5;
   }

   static {
      for (int var0 = 0; var0 < 31; var0++) {
         int var1 = var0 % 8 * 256;
         int var2 = var0 / 8 * 256;
         f_J[var0] = new float[]{(var1 + 1.0F) / 2048.0F, (var2 + 1.0F) / 1024.0F, (var1 + 256 - 1.0F) / 2048.0F, (var2 + 256 - 1.0F) / 1024.0F};
      }
   }

   private interface I_a {
      void at(float var1, float var2, float[] var3);
   }
}
