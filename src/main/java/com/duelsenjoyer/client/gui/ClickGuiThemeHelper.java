package com.duelsenjoyer.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

public final class ClickGuiThemeHelper {
   private static com.duelsenjoyer.client.util.QuadBatchRenderer f_a;
   private static GuiGraphicsExtractor f_b;
   private static float f_c = 0.5F;
   private static float f_d = 1.0F;
   private static boolean f_e;
   private static float f_f;
   private static float f_g;
   private static float f_h;
   private static float f_i;
   private static float f_j;
   private static float f_k = 3.0F;
   private static final GuiWidgetHelper.I_a f_l = new GuiWidgetHelper.I_a();
   private static float f_m = 0.0F / 0.0F;
   private static float f_n;
   private static float f_o;
   private static float f_p;
   private static float f_q;
   private static float f_r;
   private static final int f_s = 18;
   private static final float[] f_t = new float[19];
   private static final float[] f_u = new float[19];
   private static final float[] f_v = new float[]{0.0F, 0.3F, 0.62F, 1.0F};
   private static final float[] f_w = new float[]{1.0F, 0.6F, 0.2F, 0.0F};
   private static float f_x;
   private static float f_y;
   private static long f_z;
   private static boolean f_A;
   private static float f_B;
   private static float f_C;
   private static float f_D;
   private static long f_E;
   private static long f_F;
   private static int f_G;
   private static float f_H;
   private static float f_I;
   private static float f_J;
   private static float f_K;
   private static float f_L;
   private static boolean f_M;
   private static int f_N;
   private static int f_O;
   private static final float f_P = 420.0F;
   private static final float[] f_Q;
   private static final float[] f_R;
   private static final int[] f_S;
   private static final float[] f_T;
   private static float f_U;
   private static float f_V;
   private static float f_W;
   private static float f_X;
   private static final float[] f_Y;
   private static final float[] f_Z;

   private ClickGuiThemeHelper() {
   }

   public static com.duelsenjoyer.client.theme.ThemeManager.I_e a() {
      return com.duelsenjoyer.client.theme.ThemeManager.i();
   }

   private static double a(long var0) {
      com.duelsenjoyer.client.theme.ThemeManager.I_d var2 = com.duelsenjoyer.client.theme.ThemeManager.b();
      return var2 == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced ? 37.0 : var0 / 1000.0 * (var2 == com.duelsenjoyer.client.theme.ThemeManager.I_d.Calm ? 0.7 : 1.0);
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, long var8, float var10) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var10, true);
   }

   public static void a(
      GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, long var8, float var10, boolean var11
   ) {
      if (!(var10 <= 0.01F) && !(var3 - var1 < 60.0F) && !(var4 - var2 < 60.0F)) {
         if (!var11) {
            f_b = var0;
            f_c = Math.max(0.05F, var7);
            f_d = var10;
            f_e = false;

            try {
               if (com.duelsenjoyer.client.theme.ThemeManager.e() > 0.0F) {
                  f_a = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 160);
                  b(a(), var1, var2, var3, var4, var5, a(var8));
                  f_a.b(var0);
               }
            } finally {
               f_a = null;
               f_b = null;
            }
         } else {
            double var12 = a(var8);
            com.duelsenjoyer.client.theme.ThemeManager.I_e var14 = a();
            a(var1, var2, var3, var4);
            f_b = var0;
            f_c = Math.max(0.05F, var7);
            f_d = var10;

            try {
               float var15 = com.duelsenjoyer.client.theme.ThemeManager.d();
               SceneryRenderer.I_a var16 = var15 > 0.0F
                  ? SceneryRenderer.a(var0, var14, com.duelsenjoyer.client.theme.ThemeManager.f_b, com.duelsenjoyer.client.theme.ThemeManager.f_c, var1, var2, var3, var4, var5, var10 * var15, 1.5F)
                  : null;
               f_e = true;
               f_f = var1;
               f_g = var2;
               f_h = var3;
               f_i = var4;
               f_j = var5;
               f_a = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 512);
               var0.enableScissor((int)Math.floor(var1), (int)Math.floor(var2), (int)Math.ceil(var3), (int)Math.ceil(var4));

               try {
                  a(var16, var1, var2, var12, var15);
                  a(var14, var1, var2, var3, var4, var6, var12);
                  f_a.b(var0);
               } finally {
                  var0.disableScissor();
               }

               f_e = false;
               if (com.duelsenjoyer.client.theme.ThemeManager.e() > 0.0F) {
                  f_a = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 160);
                  b(var14, var1, var2, var3, var4, var5, var12);
                  f_a.b(var0);
               }
            } finally {
               f_a = null;
               f_b = null;
               f_e = false;
            }
         }
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, long var7, float var9, int var10) {
      if (!(var9 <= 0.01F) && !(var3 - var1 < 6.0F) && com.duelsenjoyer.client.theme.ThemeManager.b() != com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced) {
         double var11 = a(var7);
         double var13 = 6.5;
         float var15 = (float)a(var11 / var13 + var10 * 0.137);
         float var16 = var15 / 0.42F;
         if (!(var16 >= 1.0F)) {
            var16 = var16 * var16 * (3.0F - 2.0F * var16);
            float var17 = (float)Math.sin(3.141592653589793 * var16);
            f_b = var0;
            f_c = Math.max(0.05F, var6);
            f_d = var9;
            f_e = true;
            f_f = var1;
            f_g = var2;
            f_h = var3;
            f_i = var4;
            f_j = var5;

            try {
               f_a = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 8);
               float var18 = var4 - var2;
               float var19 = var1 - 24.0F + (var3 - var1 + 48.0F) * var16;
               float var20 = var18 * 0.6F;
               float var21 = 9.0F;
               int var22 = a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, d(), 0.25F), 0.13F * var17);
               int var23 = var22 & 16777215;
               a(var19 - var21 + var20, var2, var19 - var21, var4, var19, var4, var19 + var20, var2, var23, var23, var22, var22);
               a(var19 + var20, var2, var19, var4, var19 + var21, var4, var19 + var21 + var20, var2, var22, var22, var23, var23);
               f_a.b(var0);
            } finally {
               f_a = null;
               f_b = null;
               f_e = false;
            }
         }
      }
   }

   public static void a(float var0, float var1) {
      f_x = var0;
      f_y = var1;
      f_z = System.nanoTime();
   }

   public static void b() {
      f_F = System.nanoTime();
      f_G++;
   }

   public static float c() {
      return (float)Math.min(1000.0, Math.max(0.0, (System.nanoTime() - f_F) / 1.0E9));
   }

   private static void a(float var0, float var1, float var2, float var3) {
      long var4 = System.nanoTime();
      float var6 = Math.max(0.0F, Math.min(0.1F, (float)(var4 - f_E) / 1.0E9F));
      f_E = var4;
      boolean var7 = com.duelsenjoyer.client.theme.ThemeManager.b() == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced;
      boolean var8 = var4 - f_z < 250000000L && f_x >= var0 && f_x <= var2 && f_y >= var1 && f_y <= var3;
      if (!f_A || f_D < 0.01F) {
         f_A = true;
         f_B = f_x;
         f_C = f_y;
      }

      float var9 = 1.0F - (float)Math.exp(-var6 * 9.0F);
      f_B = f_B + (f_x - f_B) * var9;
      f_C = f_C + (f_y - f_C) * var9;
      float var10 = var8 && !var7 ? 1.0F : 0.0F;
      f_D = f_D + (var10 - f_D) * (1.0F - (float)Math.exp(-var6 * 4.0F));
      f_H = f_D < 0.005F ? 0.0F : f_D;
      float var11 = (float)((var4 - f_F) / 1.0E9);
      f_J = !var7 && !(var11 < 0.0F) ? b(var11 / 1.6F) : 1.0F;
      float var12 = b(f_J / 0.08F);
      f_I = f_J >= 1.0F ? 0.0F : var12 * (1.0F - f_J) * (1.0F - f_J);
   }

   private static float a(float var0, float var1, float var2) {
      if (f_H <= 0.0F) {
         return 0.0F;
      }

      float var3 = var0 - f_B;
      float var4 = var1 - f_C;
      float var5 = (var3 * var3 + var4 * var4) / (var2 * var2);
      return var5 >= 1.0F ? 0.0F : f_H * (1.0F - var5) * (1.0F - var5);
   }

   private static void b(float var0, float var1, float var2, float var3) {
      f_K = 0.0F;
      f_L = 0.0F;
      if (!(f_H <= 0.0F)) {
         float var4 = var0 - f_B;
         float var5 = var1 - f_C;
         float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
         if (var6 < var2 && var6 > 0.001F) {
            float var7 = 1.0F - var6 / var2;
            float var8 = var7 * var7 * var3 * f_H;
            f_K = var4 / var6 * var8;
            f_L = var5 / var6 * var8;
         }
      }
   }

   public static void a(
      GuiGraphicsExtractor var0,
      com.duelsenjoyer.client.theme.ThemeManager.I_e var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      long var10,
      float var12
   ) {
      float var13 = var6 - var4;
      float var14 = var7 - var5;
      if (!(var12 <= 0.01F) && !(var13 < 12.0F) && !(var14 < 12.0F) && var1 != null && var1 != com.duelsenjoyer.client.theme.ThemeManager.I_e.None) {
         float var15 = var13 / 420.0F;
         float var16 = 420.0F;
         float var17 = var14 / var15;
         float var18 = f_H;
         float var19 = f_I;
         float var20 = f_J;
         Matrix3x2fStack var21 = var0.pose();
         var21.pushMatrix();
         var21.translate(var4, var5);
         var21.scale(var15, var15);
         f_b = var0;
         f_c = Math.max(0.05F, var9 / var15);
         f_d = var12;
         f_M = true;
         f_N = var2 | 0xFF000000;
         f_O = var3 | 0xFF000000;
         f_H = 0.0F;
         f_I = 0.0F;
         f_J = 1.0F;
         double var22 = a(var10);

         try {
            float var24 = com.duelsenjoyer.client.theme.ThemeManager.d();
            SceneryRenderer.I_a var25 = var24 > 0.0F ? SceneryRenderer.a(var0, var1, f_N, f_O, 0.0F, 0.0F, var16, var17, var8 / var15, var12 * Math.max(var24, 1.0F), 0.5F) : null;
            f_e = true;
            f_f = 0.0F;
            f_g = 0.0F;
            f_h = var16;
            f_i = var17;
            f_j = var8 / var15;
            f_k = 3.0F;
            f_a = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 256);
            var0.enableScissor(0, 0, (int)Math.ceil(var16), (int)Math.ceil(var17));

            try {
               a(var25, 0.0F, 0.0F, var22, Math.max(var24, 1.0F));
               a(var1, 0.0F, 0.0F, var16, var17, 40.0F, var22);
               f_a.b(var0);
            } finally {
               var0.disableScissor();
            }

            f_e = false;
            if (com.duelsenjoyer.client.theme.ThemeManager.e() > 0.0F) {
               f_a = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 96);
               b(var1, 0.0F, 0.0F, var16, var17, var8 / var15, var22);
               f_a.b(var0);
            }
         } finally {
            f_a = null;
            f_b = null;
            f_e = false;
            f_M = false;
            f_H = var18;
            f_I = var19;
            f_J = var20;
            var21.popMatrix();
         }
      }
   }

   private static void a(SceneryRenderer.I_a var0, float var1, float var2, double var3, float var5) {
      if (var0 != null && var0.f_n != null && !(var5 <= 0.0F)) {
         GuiBackgroundEffects.I_b var6 = var0.f_n;
         float var7 = var0.f_m ? Math.min(1.0F, (float)(System.nanoTime() - var0.f_k) / 4.5E8F) : 1.0F;
         float var8 = Math.min(1.6F, var5) * var7;

         for (int var9 = 0; var9 < var6.f_d; var9++) {
            float var10 = var1 + var6.f_e[var9];
            float var11 = var2 + var6.f_f[var9];
            float var12 = (float)(0.5 + 0.5 * Math.sin(var3 * (0.7 + 1.3 * b(var9, 301)) + var9 * 2.1));
            var12 = var12 * var12 * (3.0F - 2.0F * var12);
            float var13 = a(var10, var11, 90.0F);
            float var14 = var6.f_g[var9] * (0.85F + 0.4F * var12 + 0.5F * var13);
            a(var10, var11, var14, var14, a(var6.f_h[var9], var8 * (0.05F + 0.17F * var12 + 0.22F * var13)));
         }
      }
   }

   private static void a(com.duelsenjoyer.client.theme.ThemeManager.I_e var0, float var1, float var2, float var3, float var4, float var5, double var6) {
      float var8 = Math.min(1.5F, com.duelsenjoyer.client.theme.ThemeManager.e());
      int var9 = d();
      int var10 = e();
      switch (var0) {
         case Aurora:
            a(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Synthwave:
            a(var1, var2, var3, var4, var6, var8, var9, var10);
            break;
         case Rain:
            b(var1, var2, var3, var4, var6, var8, var9, var10);
            break;
         case Autumn:
            b(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case DeepSea:
            c(var1, var2, var3, var4, var6, var8, var9, var10);
            break;
         case Sakura:
            c(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Snowfall:
            d(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Haunted:
            e(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Fireworks:
            f(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Summer:
            d(var1, var2, var3, var4, var6, var8, var9, var10);
            break;
         case Stardust:
            g(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Media:
            h(var1, var2, var3, var4, var5, var6, var8, var9, var10);
            break;
         case Dreamscape:
            i(var1, var2, var3, var4, var5, var6, var8, var9, var10);
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = Math.max(30.0F, var4);
      float var12 = 1.0F + 0.9F * f_I;
      a(var0, var2, var1 + var11 * 0.55F, 5.0F, var11 * 0.5F, var5, var8, var9, 0.11F * var7 * var12, 0.0);
      a(var0, var2, var1 + var11 * 0.38F, 3.5F, var11 * 0.36F, var5 * 0.8, var9, var8, 0.05F * var7 * var12, 40.0);
      a(var0 + var10 * 0.5F, var3 + 10.0F, var10 * 0.42F, 36.0F, a(var8, 0.035F * var7));

      for (int var13 = 0; var13 < 9; var13++) {
         float var14 = var0 + 20.0F + (var10 - 40.0F) * (float)b(var13, 11);
         float var15 = var1 + 5.0F + var11 * 0.45F * (float)b(var13, 12);
         float var16 = (float)(0.5 + 0.5 * Math.sin(var5 * (0.6 + 1.1 * b(var13, 13)) + var13 * 2.3));
         var16 *= var16;
         float var17 = a(var14, var15, 80.0F);
         a(var14, var15, 1.6F + 1.4F * var17, 1.6F + 1.4F * var17, a(-1, 0.1F + 0.32F * var16 + 0.45F * var17));
      }
   }

   private static void a(float var0, float var1, float var2, float var3, double var4, float var6, int var7, int var8) {
      float var9 = var2 - var0;
      float var10 = var3 - var1;
      float var11 = var3 - var10 * 0.22F;
      float var12 = (var0 + var2) / 2.0F;
      float var13 = var12 + (f_B - var12) * 0.07F * f_H;
      float var14 = 1.0F + 1.6F * f_I;
      a(var13, var11, var9 * 0.42F, 16.0F, a(var7, 0.07F * var6 * var14));
      a(var13, var11 - 8.0F, 60.0F, 26.0F, a(com.duelsenjoyer.client.theme.ThemeManager.a(var7, -137590, 0.35F), 0.045F * var6));
      int var15 = a(com.duelsenjoyer.client.theme.ThemeManager.a(var7, -1, 0.25F), Math.min(0.6F, 0.2F * var6 * var14));
      a(var13, var11, var0 + 6.0F, var11, 0.8F, 0.8F, var15, var15 & 16777215);
      a(var13, var11, var2 - 6.0F, var11, 0.8F, 0.8F, var15, var15 & 16777215);

      for (int var16 = -9; var16 <= 9; var16++) {
         float var17 = var13 + var16 * var9 * 0.025F;
         float var18 = var12 + var16 * var9 * 0.14F;
         a(var17, var11, var18, var3 + 2.0F, 0.6F, 1.0F, a(var8, 0.0F), a(var8, 0.08F * var6));
      }

      float var21 = 0.5F * a(f_J);

      for (int var22 = 0; var22 < 6; var22++) {
         float var24 = (float)a(var22 / 6.0 + var4 * 0.09 + var21);
         float var19 = var11 + (var3 - var11) * var24 * var24;
         int var20 = a(var7, 0.075F * var24 * var6 * (1.0F + f_I));
         a(var0, var19, var2, var19, 0.5F + 0.6F * var24, 0.5F + 0.6F * var24, var20, var20);
      }

      float var23 = (float)a(var4 / 11.0);
      float var25 = var1 - 40.0F + (var10 + 80.0F) * var23;
      int var26 = a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var7, 0.5F), 0.022F);
      int var27 = var26 & 16777215;
      a(var0, var25 - 26.0F, var0, var25, var2, var25, var2, var25 - 26.0F, var27, var26, var26, var27);
      a(var0, var25, var0, var25 + 26.0F, var2, var25 + 26.0F, var2, var25, var26, var27, var27, var26);
   }

   private static void b(float var0, float var1, float var2, float var3, double var4, float var6, int var7, int var8) {
      float var9 = var2 - var0;
      float var10 = var3 - var1;
      a(var2 - var9 * 0.07F, var1 + 8.0F, 110.0F, 70.0F, a(var8, 0.06F * var6));
      int var11 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, var7, 0.35F);

      for (int var12 = 0; var12 < 12; var12++) {
         float var13 = var0 + 8.0F + (var9 - 16.0F) * (float)b(var12, 21);
         float var14 = var1 + 8.0F + (var10 - 16.0F) * (float)b(var12, 22);
         float var15 = 0.6F + 0.5F * (float)b(var12, 23);
         float var16 = a(var13, var14, 90.0F);
         a(var13, var14, var15 * 1.8F, var15 * 1.9F, a(var11, 0.1F + 0.22F * var16));
         if (var16 > 0.02F) {
            a(var13 - var15 * 0.35F, var14 - var15 * 0.4F, var15 * 0.7F, var15 * 0.7F, a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var8, 0.3F), 0.55F * var16));
         }
      }

      int var24 = Math.max(8, Math.min(16, Math.round(var9 * var10 / 16000.0F)));

      for (int var25 = 0; var25 < var24; var25++) {
         double var27 = 8.0 + 7.0 * b(var25, 24);
         float var30 = (float)a(var4 / var27 + b(var25, 25));
         float var17 = var30 + 0.033F * (float)Math.sin(var30 * 3.141592653589793 * 8.0);
         float var18 = b(var30 / 0.08F) * b((1.0F - var30) / 0.1F);
         float var19 = 1.0F + 0.9F * (float)b(var25, 26);
         float var20 = var0 + 10.0F + (var9 - 20.0F) * (float)b(var25, 27) + (float)Math.sin(var17 * 9.0 + var25) * 2.0F;
         float var21 = var1 - 6.0F + (var10 + 12.0F) * var17;
         float var22 = 12.0F + 22.0F * (float)b(var25, 28);
         int var23 = a(var11, 0.08F * var18);
         a(var20, var21 - var19 * 0.4F, var20 - (float)Math.sin(var17 * 9.0 + var25) * 2.0F, var21 - var22, var19 * 0.9F, 0.2F, var23, var23 & 16777215);
         a(var20, var21, var19, var19 * 1.15F, 0.0F, 1.0F, 0, a(var11, 0.18F * var18), a(var11, 0.1F * var18));
         a(var20 - var19 * 0.3F, var21 - var19 * 0.35F, var19 * 0.65F, var19 * 0.65F, a(-1, (0.3F + 0.4F * a(var20, var21, 70.0F)) * var18));
      }

      if (f_I > 0.001F) {
         for (int var26 = 0; var26 < 4; var26++) {
            float var28 = b((f_J - 0.07F * var26) / 0.7F);
            if (!(var28 <= 0.0F) && !(var28 >= 1.0F)) {
               float var29 = var0 + 30.0F + (var9 - 60.0F) * (float)b(f_G * 7 + var26, 29);
               float var31 = var1 + 30.0F + (var10 - 60.0F) * (float)b(f_G * 7 + var26, 30);
               float var32 = 3.0F + 16.0F * a(var28);
               a(var29, var31, var32, var32 * 0.8F, 0.7F, a(var11, 0.22F * (1.0F - var28)));
               a(var29, var31, 2.0F, 2.2F, a(-1, 0.35F * (1.0F - var28)));
            }
         }
      }
   }

   private static void b(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = Math.max(30.0F, var4);
      float var12 = (float)(0.9 + 0.1 * Math.sin(var5 * 2.3) * Math.sin(var5 * 1.7 + 1.0));
      a(var2 - 30.0F, var1 + 10.0F, 120.0F, 80.0F, a(var9, 0.07F * var7 * var12));
      a(var0 + var10 * 0.3F, var3 + 10.0F, var10 * 0.35F, 40.0F, a(var8, 0.04F * var7));

      for (int var13 = 0; var13 < 3; var13++) {
         double var14 = 30.0 + 10.0 * b(var13, 31);
         float var16 = (float)a(var5 / var14 + b(var13, 32));
         float var17 = b(var16 / 0.06F) * b((1.0F - var16) / 0.06F);
         float var18 = var0 - 12.0F + (var10 + 24.0F) * var16;
         float var19 = var1 + var11 * (0.25F + 0.5F * (float)b(var13, 33)) + (float)Math.sin(var5 * 0.6 + var13 * 2.0) * 6.0F + var16 * 16.0F;
         b(var18, var19, 70.0F, 18.0F);
         float var20 = (float)(var5 * (0.35 + 0.3 * b(var13, 34)) * (var13 % 2 == 0 ? 1.0 : -1.0)) + var13 + f_K * 0.05F;
         float var21 = 0.35F + 0.65F * Math.abs((float)Math.cos(var5 * 0.8 + var13 * 1.7));
         a(var18 + f_K, var19 + f_L, 4.5F + 2.0F * (float)b(var13, 35), var20, var21, com.duelsenjoyer.client.theme.ThemeManager.a(var8, var9, (float)b(var13, 36)), var17);
      }

      if (f_I > 0.001F) {
         for (int var22 = 0; var22 < 4; var22++) {
            float var23 = b((f_J - 0.06F * var22) / 0.8F);
            if (!(var23 <= 0.0F) && !(var23 >= 1.0F)) {
               float var15 = a(var23);
               float var24 = var0 - 14.0F + (var10 + 28.0F) * var15;
               float var25 = var1 + var11 * (0.2F + 0.6F * (float)b(f_G * 5 + var22, 37)) + (float)Math.sin(var23 * 6.0F + var22) * 8.0F + var15 * 10.0F;
               float var26 = var23 * 7.0F * (var22 % 2 == 0 ? 1.0F : -1.0F) + var22;
               float var27 = 0.35F + 0.65F * Math.abs((float)Math.cos(var23 * 9.0F + var22));
               a(
                  var24,
                  var25,
                  4.0F + 1.5F * (float)b(f_G * 5 + var22, 38),
                  var26,
                  var27,
                  com.duelsenjoyer.client.theme.ThemeManager.a(var8, var9, (float)b(var22, 39)),
                  (float)Math.sin(3.141592653589793 * var23)
               );
            }
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, int var5, float var6) {
      a(var0, var1, var2, var2 * 0.52F, var3, var4, 1, a(com.duelsenjoyer.client.theme.ThemeManager.a(var5, -1, 0.15F), 0.5F * var6), a(var5, 0.42F * var6));
      float var7 = (float)Math.cos(var3);
      float var8 = (float)Math.sin(var3) * var4;
      int var9 = a(com.duelsenjoyer.client.theme.ThemeManager.a(var5, -14019576, 0.45F), 0.35F * var6);
      a(var0 - var7 * var2 * 0.85F, var1 - var8 * var2 * 0.85F, var0 + var7 * var2 * 1.25F, var1 + var8 * var2 * 1.25F, 0.5F, 0.3F, var9, var9);
   }

   private static void c(float var0, float var1, float var2, float var3, double var4, float var6, int var7, int var8) {
      float var9 = var2 - var0;
      float var10 = var3 - var1;
      int var11 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, -1, 0.4F);

      for (int var12 = 0; var12 < 3; var12++) {
         float var13 = var0 + var9 * (0.22F + 0.28F * var12) + 16.0F * (float)Math.sin(var4 * 0.13 + var12 * 1.7);
         float var14 = var1 + var10 * 0.8F;
         float var15 = var10 * 0.22F;
         int var16 = a(var11, 0.04F * var6 * (float)(0.7 + 0.3 * Math.sin(var4 * 0.3 + var12 * 2.0)));
         int var17 = var16 & 16777215;
         a(var13 - 10.0F, var1, var13 - 10.0F - var15 - 18.0F, var14, var13 - var15, var14, var13, var1, var17, var17, var17, var16);
         a(var13, var1, var13 - var15, var14, var13 + 10.0F - var15 + 18.0F, var14, var13 + 10.0F, var1, var16, var17, var17, var17);
      }

      if (f_H > 0.01F) {
         a(f_B, f_C, 85.0F, 85.0F, a(var11, 0.035F * f_H * var6));
      }

      int var26 = Math.max(24, Math.min(64, Math.round(var9 / 11.0F)));

      for (int var27 = 0; var27 < 5; var27++) {
         float var30 = var1 + 12.0F + var27 * var10 * 0.065F;
         float var33 = 1.0F - var27 / 5.5F;
         float var35 = 0.0F;
         float var38 = 0.0F;
         int var18 = 0;

         for (int var19 = 0; var19 <= var26; var19++) {
            double var20 = (double)var19 / var26;
            float var22 = var0 + var9 * (float)var20;
            float var23 = var30 + 5.0F * (float)Math.sin(var20 * 7.0 + var4 * 0.45 + var27 * 1.3) + 2.5F * (float)Math.sin(var20 * 17.0 - var4 * 0.7 + var27);
            float var24 = (float)(0.5 + 0.5 * Math.sin(var20 * 11.0 + var4 * 0.6 + var27 * 2.1) * Math.sin(var20 * 4.7 - var4 * 0.35 + var27));
            int var25 = a(var11, 0.1F * var6 * var24 * var24 * var24 * var33 * (1.0F + 2.0F * a(var22, var23, 110.0F)));
            if (var19 > 0) {
               a(var35, var38, var22, var23, 1.1F, 1.1F, var18, var25);
            }

            var35 = var22;
            var38 = var23;
            var18 = var25;
         }
      }

      for (int var28 = 0; var28 < 8; var28++) {
         double var31 = 10.0 + 6.0 * b(var28, 41);
         float var36 = (float)a(var4 / var31 + b(var28, 42));
         boolean var39 = var28 % 2 == 0;
         float var41 = var39 ? var0 + 10.0F + 26.0F * (float)b(var28, 43) : var2 - 10.0F - 26.0F * (float)b(var28, 43);
         float var42 = var41 + (float)Math.sin(var4 * 1.6 + var28 * 2.0) * 2.0F;
         float var43 = var3 - 6.0F - var10 * 0.7F * var36;
         float var21 = b(var36 / 0.1F) * (1.0F - var36);
         a(var42, var43, 0.9F + 0.9F * (float)b(var28, 44), var8, var21);
      }

      if (f_I > 0.001F) {
         for (int var29 = 0; var29 < 10; var29++) {
            float var32 = b((f_J - 0.04F * var29) / 0.85F);
            if (!(var32 <= 0.0F) && !(var32 >= 1.0F)) {
               float var34 = 1.0F - (1.0F - var32) * (1.0F - var32);
               float var37 = var0 + var9 * (0.08F + 0.84F * (float)b(f_G * 11 + var29, 45)) + (float)Math.sin(var32 * 10.0F + var29) * 3.0F;
               float var40 = var3 - 4.0F - var10 * 0.75F * var34;
               a(var37, var40, 0.9F + 1.3F * (float)b(var29, 46), var8, (1.0F - var32) * b(var32 * 8.0F));
            }
         }
      }
   }

   private static void a(float var0, float var1, float var2, int var3, float var4) {
      a(var0, var1, var2 * 2.2F, var2 * 2.2F, a(var3, 0.1F * var4));
      a(var0 - var2 * 0.3F, var1 - var2 * 0.3F, var2 * 0.7F, var2 * 0.7F, a(-1, 0.35F * var4));
   }

   private static void c(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = var3 - var1;
      float var12 = Math.max(30.0F, var4);
      a(var0 + 40.0F, var1 + 8.0F, 130.0F, 80.0F, a(var8, 0.06F * var7));
      a(var2 - 30.0F, var3 - 10.0F, 110.0F, 60.0F, a(var9, 0.04F * var7));

      for (int var13 = 0; var13 < 7; var13++) {
         double var14 = 32.0 + 14.0 * b(var13, 51);
         float var16 = (float)a(var5 / var14 + b(var13, 52));
         float var17 = b(var16 / 0.07F) * b((1.0F - var16) / 0.07F);
         float var18 = var10 + 40.0F;
         float var19 = (float)((var18 * b(var13, 53) + var16 * var10 * 0.75F) % var18);
         float var20 = var0 - 20.0F + var19 + (float)Math.sin(var5 * 0.7 + var13) * 10.0F;
         float var21 = var1 - 10.0F + (var11 + 20.0F) * var16;
         b(var20, var21, 70.0F, 16.0F);
         float var22 = (float)(var5 * (0.6 + 0.5 * b(var13, 54)) * (var13 % 2 == 0 ? 1.0 : -1.0)) + var13 * 1.3F + f_K * 0.08F;
         float var23 = 0.3F + 0.7F * Math.abs((float)Math.cos(var5 * 1.05 + var13 * 1.3));
         a(var20 + f_K, var21 + f_L, 3.0F + 1.6F * (float)b(var13, 55), var22, var23, var8, var9, (float)b(var13, 56), var17);
      }

      if (f_I > 0.001F) {
         for (int var24 = 0; var24 < 6; var24++) {
            float var25 = b((f_J - 0.05F * var24) / 0.85F);
            if (!(var25 <= 0.0F) && !(var25 >= 1.0F)) {
               float var15 = a(var25);
               float var26 = var0 - 12.0F + (var10 + 24.0F) * var15;
               float var27 = var1 + var12 * (0.15F + 0.8F * (float)b(f_G * 3 + var24, 57)) + (float)Math.sin(var25 * 7.0F + var24) * 7.0F + var15 * 14.0F;
               float var28 = var25 * 8.0F * (var24 % 2 == 0 ? 1.0F : -1.0F) + var24;
               float var29 = 0.3F + 0.7F * Math.abs((float)Math.cos(var25 * 11.0F + var24));
               a(var26, var27, 2.8F + 1.4F * (float)b(var24, 58), var28, var29, var8, var9, (float)b(var24, 59), (float)Math.sin(3.141592653589793 * var25));
            }
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      int var9 = com.duelsenjoyer.client.theme.ThemeManager.a(var5, -1, 0.55F + 0.25F * var7);
      a(var0, var1, var2, var2 * 0.7F, var3, var4, 2, a(var9, 0.4F * var8), a(com.duelsenjoyer.client.theme.ThemeManager.a(var5, var6, 0.3F), 0.32F * var8));
   }

   private static void d(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = Math.max(36.0F, var4 + 8.0F);
      int var12 = -2034946;

      for (int var13 = 0; var13 < 4; var13++) {
         float var14 = var13 % 2 == 0 ? var0 : var2;
         float var15 = var13 < 2 ? var1 : var3;
         float var16 = var13 % 2 == 0 ? 1.0F : -1.0F;
         float var17 = var13 < 2 ? 1.0F : -1.0F;
         float var18 = (0.8F + 0.2F * (float)Math.sin(var5 * 0.7 + var13 * 1.9)) * (1.0F + 1.2F * a(var14 + var16 * 20.0F, var15 + var17 * 20.0F, 150.0F));
         a(var14 + var16 * 6.0F, var15 + var17 * 6.0F, 70.0F, 70.0F, a(var12, 0.075F * var18));

         for (int var19 = 0; var19 < 3; var19++) {
            float var20 = 0.7853982F + (var19 - 1.0F) * 0.42F + ((float)b(var13, 60 + var19) - 0.5F) * 0.15F;
            float var21 = (float)Math.cos(var20) * var16;
            float var22 = (float)Math.sin(var20) * var17;
            float var23 = (var19 == 1 ? 30.0F : 20.0F) + 6.0F * (float)b(var13, 63 + var19);
            float var24 = var14 + var16 * 3.0F;
            float var25 = var15 + var17 * 3.0F;
            int var26 = a(-1, 0.2F * var18);
            int var27 = a(var12, 0.02F);
            a(var24, var25, var24 + var21 * var23, var25 + var22 * var23, 0.9F, 0.25F, var26, var27);

            for (int var28 = 1; var28 <= 3; var28++) {
               float var29 = var28 / 4.0F;
               float var30 = var24 + var21 * var23 * var29;
               float var31 = var25 + var22 * var23 * var29;
               float var32 = var23 * 0.28F * (1.0F - var29 * 0.6F);
               int var33 = a(-1, 0.15F * var18 * (1.0F - var29 * 0.5F));

               for (int var34 = -1; var34 <= 1; var34 += 2) {
                  float var35 = (float)Math.cos(var34 * 0.75);
                  float var36 = (float)Math.sin(var34 * 0.75);
                  float var37 = var21 * var35 - var22 * var36;
                  float var38 = var21 * var36 + var22 * var35;
                  a(var30, var31, var30 + var37 * var32, var31 + var38 * var32, 0.6F, 0.15F, var33, var33 & 16777215);
               }
            }
         }
      }

      for (int var39 = 0; var39 < 16; var39++) {
         double var41 = 9.0 + 6.0 * b(var39, 71);
         float var44 = (float)a(var5 / var41 + b(var39, 72));
         float var46 = (float)Math.sin(3.141592653589793 * var44);
         float var48 = var0 + 14.0F + (var10 - 28.0F) * (float)b(var39, 73) + (float)Math.sin(var5 * 0.6 + var39) * 6.0F;
         float var49 = var1 + 2.0F + var11 * var44;
         b(var48, var49, 50.0F, 10.0F);
         float var50 = 0.7F + 0.8F * (float)b(var39, 74);
         a(var48 + f_K, var49 + f_L, var50 * 2.3F, var50 * 2.3F, a(-1, 0.42F * var46));
      }

      if (f_I > 0.001F) {
         for (int var40 = 0; var40 < 12; var40++) {
            float var42 = b((f_J - 0.03F * var40) / 0.8F);
            if (!(var42 <= 0.0F) && !(var42 >= 1.0F)) {
               float var43 = var0 + 14.0F + (var10 - 28.0F) * (float)b(f_G * 13 + var40, 75) + (float)Math.sin(var42 * 5.0F + var40) * 8.0F;
               float var45 = var1 + 2.0F + (var11 + 30.0F) * a(var42);
               float var47 = 0.7F + 0.7F * (float)b(var40, 76);
               a(var43, var45, var47 * 2.3F, var47 * 2.3F, a(-1, 0.5F * (float)Math.sin(3.141592653589793 * var42)));
            }
         }
      }
   }

   private static void e(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = Math.max(30.0F, var4);

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = var10 + 260.0F;
         float var14 = var0 - 130.0F + (float)((b(var12, 81) * var13 + var5 * (5.0 + 3.0 * var12)) % var13);
         a(var14, var3 - 6.0F - 12.0F * (float)b(var12, 82), 140.0F, 26.0F, a(var9, 0.07F * var7));
      }

      float var30 = (float)(0.82 + 0.18 * Math.sin(var5 * 6.7) * Math.sin(var5 * 3.9 + 1.0));
      a(var0 + 24.0F, var1 + 16.0F, 90.0F, 60.0F, a(var8, 0.065F * var30 * var7));
      float var31 = var2 - 3.0F;
      float var32 = var1 + 3.0F;
      float var15 = (float)Math.sin(var5 * 0.5) * 0.03F + (float)Math.sin(var5 * 3.0) * 0.04F * a(var31 - 20.0F, var32 + 20.0F, 80.0F);
      int var16 = a(-1, 0.08F);
      float[] var17 = f_Y;
      float[] var18 = f_Z;

      for (int var19 = 0; var19 < 5; var19++) {
         float var20 = (float)(1.5707963267948966 + 1.5707963267948966 * var19 / 4.0) + var15;
         var17[var19] = (float)Math.cos(var20);
         var18[var19] = (float)Math.sin(var20);
         a(var31, var32, var31 + var17[var19] * 40.0F, var32 + var18[var19] * 40.0F, 0.5F, 0.4F, var16, var16 & 16777215);
      }

      for (int var33 = 1; var33 <= 3; var33++) {
         float var35 = 11.0F * var33;

         for (int var21 = 0; var21 < 4; var21++) {
            float var22 = var31 + var17[var21] * var35;
            float var23 = var32 + var18[var21] * var35;
            float var24 = var31 + var17[var21 + 1] * var35;
            float var25 = var32 + var18[var21 + 1] * var35;
            float var26 = (var22 + var24) / 2.0F;
            float var27 = (var23 + var25) / 2.0F;
            var26 += (var31 - var26) * 0.12F;
            var27 += (var32 - var27) * 0.12F;
            int var28 = a(-1, 0.07F * (1.0F - var33 * 0.15F));
            a(var22, var23, var26, var27, 0.45F, 0.45F, var28, var28);
            a(var26, var27, var24, var25, 0.45F, 0.45F, var28, var28);
         }
      }

      float var34 = (float)a(var5 / 17.0 + 0.3);
      float var36 = b((var34 - 0.05F) / 0.08F) * b((0.62F - var34) / 0.08F);
      if (var36 > 0.01F) {
         float var37 = var0 + var10 * 0.46F;
         float var39 = var3 - 6.5F;
         float var41;
         float var43;
         if (f_H > 0.01F) {
            float var45 = f_B - var37;
            float var49 = f_C - var39;
            float var52 = Math.max(1.0F, (float)Math.sqrt(var45 * var45 + var49 * var49));
            var41 = var45 / var52 * 1.1F * f_H + (float)Math.sin(var5 * 0.7) * 0.9F * (1.0F - f_H);
            var43 = var49 / var52 * 0.7F * f_H;
         } else {
            var41 = (float)Math.sin(var5 * 0.7) * 0.9F;
            var43 = 0.0F;
         }

         float var46 = (float)a(var5 / 4.3);
         float var50 = 1.0F - 0.85F * (float)Math.sin(3.141592653589793 * b(var46 / 0.06F));
         int var53 = com.duelsenjoyer.client.theme.ThemeManager.a(var8, -137590, 0.35F);

         for (int var54 = -1; var54 <= 1; var54 += 2) {
            float var29 = var37 + var54 * 5.5F;
            a(var29, var39, 9.0F, 5.0F, a(var8, 0.1F * var36 * var7));
            a(var29, var39, 3.0F, 1.7F * var50, 0.0F, 1.0F, 1, a(com.duelsenjoyer.client.theme.ThemeManager.a(var53, -1, 0.3F), 0.6F * var36), a(var53, 0.38F * var36));
            a(var29 + var41, var39 + var43 * var50, 0.9F, 0.9F * var50, a(-15594984, 0.85F * var36));
         }
      }

      if (f_I > 0.001F) {
         float var38 = f_J;
         float var40 = var0 - 10.0F + (var10 + 20.0F) * a(var38);
         float var42 = var1 + var11 * 0.5F + (float)Math.sin(var38 * 9.0F) * 6.0F - (float)Math.sin(3.141592653589793 * var38) * 6.0F;
         float var44 = (float)Math.sin(var38 * 70.0F) * 2.4F;
         int var47 = a(com.duelsenjoyer.client.theme.ThemeManager.a(-15069148, var9, 0.3F), 0.75F * (float)Math.sin(3.141592653589793 * var38));
         a(var40, var42, var40 - 6.0F, var42 - 1.5F - var44, var40 - 2.5F, var42 + 1.6F, var40 - 2.5F, var42 + 1.6F, var47, var47, var47, var47);
         a(var40, var42, var40 + 6.0F, var42 - 1.5F - var44, var40 + 2.5F, var42 + 1.6F, var40 + 2.5F, var42 + 1.6F, var47, var47, var47, var47);
         a(var40, var42, 1.7F, 1.7F, var47);
      }
   }

   private static void f(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = var3 - var1;
      float var12 = Math.max(30.0F, var4);
      int var13 = com.duelsenjoyer.client.theme.ThemeManager.a(var8, -1, 0.2F);

      for (int var14 = 0; var14 < 12; var14++) {
         double var15 = 9.0 + 6.0 * b(var14, 91);
         float var17 = (float)a(var5 / var15 + b(var14, 92));
         float var18 = (1.0F - var17) * b(var17 * 6.0F);
         float var19 = var0 + 12.0F + (var10 - 24.0F) * (float)b(var14, 93) + (float)Math.sin(var5 * 2.0 + var14) * 2.5F;
         float var20 = var3 - 4.0F - var11 * 0.45F * var17;
         float var21 = 0.7F + 0.8F * (float)b(var14, 94);
         float var22 = a(var19, var20, 80.0F);
         a(var19, var20, var21 * (2.4F + 1.2F * var22), var21 * (2.4F + 1.2F * var22), a(var13, (0.14F + 0.2F * var22) * var18));
         a(var19, var20, var21 * 0.9F, var21 * 0.9F, a(-1, (0.3F + 0.4F * var22) * var18));
      }

      for (int var23 = 0; var23 < 6; var23++) {
         float var25 = var0 + 24.0F + (var10 - 48.0F) * (float)b(var23, 95);
         float var16 = var1 + 6.0F + (var12 - 10.0F) * (float)b(var23, 96);
         float var27 = (float)Math.max(0.0, Math.sin(var5 * (0.7 + 0.6 * b(var23, 97)) + var23 * 2.0));
         var27 *= var27;
         a(var25, var16, 1.4F + 1.4F * var27, a(var23 % 2 == 0 ? var13 : var9, 0.45F * var27));
      }

      double var24 = Math.floor((var5 + 3.0) / 11.0);
      float var26 = (float)((var5 + 3.0) % 11.0 / 2.4);
      if (var26 < 1.0F) {
         b(var0 + var10 * (0.3F + 0.5F * (float)b((int)var24, 98)), var1 + var12 * 0.45F, var26, var13, 0.16F * var7);
      }

      if (f_I > 0.001F) {
         float var29 = f_J / 0.7F;
         if (var29 < 1.0F) {
            b(var0 + var10 * (0.2F + 0.6F * (float)b(f_G, 99)), var1 + var12 * 0.5F, var29, com.duelsenjoyer.client.theme.ThemeManager.a(var13, var9, 0.3F), 0.22F * var7);
         }
      }
   }

   private static void b(float var0, float var1, float var2, int var3, float var4) {
      float var5 = 1.0F - (1.0F - var2) * (1.0F - var2);
      int var6 = a(var3, var4 * (1.0F - var2));

      for (int var7 = 0; var7 < 12; var7++) {
         float var8 = (float)(6.283185307179586 * var7 / 12.0);
         float var9 = (float)Math.cos(var8);
         float var10 = (float)Math.sin(var8);
         float var11 = 4.0F + 18.0F * var5;
         float var12 = 7.0F + 26.0F * var5;
         a(var0 + var9 * var11, var1 + var10 * var11, var0 + var9 * var12, var1 + var10 * var12, 0.4F, 0.9F, var6 & 16777215, var6);
      }
   }

   private static void d(float var0, float var1, float var2, float var3, double var4, float var6, int var7, int var8) {
      float var9 = var2 - var0;
      float var10 = var3 - var1;
      float var11 = (float)(0.5 + 0.5 * Math.sin(var4 * 0.4));
      float var12 = var2 - var9 * 0.2F;
      float var13 = var3 - Math.max(26.0F, var10 * 0.17F);
      int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, -10592, 0.35F);
      a(var12, var13 + 4.0F, var9 * 0.42F, var10 * 0.36F, a(var7, (0.07F + 0.02F * var11) * var6));
      a(var12, var13, var9 * 0.15F, 22.0F, a(var14, (0.075F + 0.02F * var11) * var6));
      int var15 = a(com.duelsenjoyer.client.theme.ThemeManager.a(var14, -1, 0.3F), 0.16F * var6);
      a(var12, var13, var0 + 10.0F, var13, 0.6F, 0.6F, var15, var15 & 16777215);
      a(var12, var13, var2 - 6.0F, var13, 0.6F, 0.6F, var15, var15 & 16777215);
      int var16 = Math.max(24, Math.min(70, Math.round(var9 / 10.0F)));
      float var17 = var3 - var13 - 6.0F;
      float var18 = var9 * 0.2F;
      float var19 = (-0.15F + 1.3F * f_J) * var9;

      for (int var20 = 0; var20 < 3; var20++) {
         float var21 = var13 + 5.0F + var20 * var17 / 3.0F;
         float var22 = 0.0F;
         float var23 = 0.0F;
         int var24 = 0;

         for (int var25 = 0; var25 <= var16; var25++) {
            double var26 = (double)var25 / var16;
            float var28 = var0 + var9 * (float)var26;
            float var29 = var21 + (1.0F + 0.5F * var20) * (float)Math.sin(var26 * 9.0 + var4 * 0.7 + var20 * 1.6);
            float var30 = (float)(0.5 + 0.5 * Math.sin(var26 * 5.0 - var4 * 0.45 + var20 * 2.0));
            float var31 = (var28 - var12) / var18;
            float var32 = (float)Math.exp(-var31 * var31);
            float var33 = 0.0F;
            if (f_I > 0.001F) {
               float var34 = (var28 - var0 - var19) / (var9 * 0.07F);
               var33 = f_I * (float)Math.exp(-var34 * var34);
            }

            int var48 = com.duelsenjoyer.client.theme.ThemeManager.a(var8, com.duelsenjoyer.client.theme.ThemeManager.a(var14, -1, 0.3F), Math.min(1.0F, var32 + var33));
            int var35 = a(var48, (0.035F + 0.05F * var30 + 0.1F * var32 * var30 + 0.3F * var33) * (1.0F - 0.22F * var20) * var6);
            if (var25 > 0) {
               a(var22, var23, var28, var29, 0.9F, 0.9F, var24, var35);
            }

            var22 = var28;
            var23 = var29;
            var24 = var35;
         }
      }

      int var36 = com.duelsenjoyer.client.theme.ThemeManager.a(-11654, var7, 0.2F);

      for (int var37 = 0; var37 < 8; var37++) {
         float var38 = var0 + var9 * (float)(0.5 + 0.44 * Math.sin(var4 * (0.04 + 0.035 * b(var37, 101)) + b(var37, 102) * 6.28));
         float var40 = var1 + var10 * (float)(0.48 + 0.28 * Math.sin(var4 * (0.06 + 0.04 * b(var37, 103)) + b(var37, 104) * 6.28));
         var38 += (float)Math.sin(var4 * 1.3 + var37 * 2.1) * 5.0F;
         var40 += (float)Math.cos(var4 * 1.1 + var37 * 1.3) * 3.5F;
         if (f_H > 0.0F) {
            float var42 = f_B - var38;
            float var45 = f_C - var40;
            float var46 = (float)Math.sqrt(var42 * var42 + var45 * var45);
            float var27 = f_H * b(1.0F - var46 / 230.0F) * 0.35F;
            float var47 = Math.max(0.0F, 1.0F - 26.0F / Math.max(26.0F, var46));
            var38 += var42 * var27 * var47;
            var40 += var45 * var27 * var47;
         }

         float var43 = (float)Math.max(0.0, Math.sin(var4 * (1.1 + b(var37, 105)) + var37 * 2.7));
         var43 = 0.2F + 0.8F * var43 * var43;
         a(var38, var40, 7.0F * (0.6F + 0.4F * var43), 7.0F * (0.6F + 0.4F * var43), a(var36, 0.15F * var43 * var6));
         a(var38, var40, 1.2F, 1.2F, a(com.duelsenjoyer.client.theme.ThemeManager.a(var36, -1, 0.55F), 0.25F + 0.5F * var43));
      }
   }

   private static void g(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = var3 - var1;
      float var12 = 1.0F + 0.6F * f_I;
      a(var0 + var10 * (0.26F + 0.04F * (float)Math.sin(var5 * 0.05)), var1 + var11 * 0.32F, var10 * 0.36F, var11 * 0.4F, a(var8, 0.05F * var7 * var12));
      a(var2 - var10 * (0.22F + 0.04F * (float)Math.cos(var5 * 0.04)), var3 - var11 * 0.26F, var10 * 0.32F, var11 * 0.36F, a(var9, 0.038F * var7 * var12));
      a(var0 + var10 * 0.55F, var1 + var11 * 0.55F, var10 * 0.25F, var11 * 0.1F, a(com.duelsenjoyer.client.theme.ThemeManager.a(var8, -1, 0.4F), 0.025F * var7));
      int var13 = f_Q.length;

      for (int var14 = 0; var14 < var13; var14++) {
         float var15 = var0 + 8.0F + (var10 - 16.0F) * (float)b(var14, 111);
         float var16 = var1 + 6.0F + (var11 - 12.0F) * (float)b(var14, 112);
         f_Q[var14] = var15;
         f_R[var14] = var16;
         float var17 = (float)(0.5 + 0.5 * Math.sin(var5 * (0.5 + 1.3 * b(var14, 113)) + var14 * 1.7));
         var17 *= var17;
         float var18 = a(var15, var16, 100.0F);
         int var19 = var14 % 3 == 0 ? var9 : -1;
         if (var14 % 6 == 0) {
            a(var15, var16, 1.3F + 1.2F * var17 + 1.2F * var18, a(var19, 0.32F * var17 + 0.4F * var18));
         } else {
            float var20 = 0.5F + 0.6F * (float)b(var14, 114) + 0.5F * var18;
            a(var15, var16, var20 * 2.2F, var20 * 2.2F, a(var19, 0.08F + 0.3F * var17 + 0.35F * var18));
         }
      }

      if (f_H > 0.01F) {
         a(var13, com.duelsenjoyer.client.theme.ThemeManager.a(var8, -1, 0.45F));
      }

      float var21 = Math.max(30.0F, var4);
      if (f_I > 0.001F && f_J < 0.6F) {
         a(var0, var1, var10, var21, f_J / 0.6F, f_G * 3 + 1, var8);
      } else {
         double var22 = Math.floor((var5 + 4.0) / 13.0);
         float var24 = (float)((var5 + 4.0) % 13.0 / 1.8);
         if (var24 < 1.0F) {
            a(var0, var1, var10, var21, var24, (int)var22, var8);
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      float var7 = var0 + var2 * (0.2F + 0.15F * (float)b(var5, 115) + 0.55F * var4);
      float var8 = var1 + var3 * 0.2F + var3 * 0.45F * var4;
      float var9 = (float)Math.sin(3.141592653589793 * var4);
      int var10 = a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var6, 0.2F), 0.55F * var9);
      a(var7, var8, var7 - 46.0F, var8 - 17.0F, 1.2F, 0.0F, var10, var10 & 16777215);
      a(var7, var8, 3.5F, 3.5F, a(-1, 0.5F * var9));
   }

   private static void a(int var0, int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var0; var3++) {
         float var4 = f_Q[var3] - f_B;
         float var5 = f_R[var3] - f_C;
         float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
         if (!(var6 > 120.0F)) {
            int var7;
            if (var2 < 4) {
               var7 = var2++;
            } else {
               if (!(var6 < f_T[3])) {
                  continue;
               }

               var7 = 3;
            }

            while (var7 > 0 && f_T[var7 - 1] > var6) {
               f_T[var7] = f_T[var7 - 1];
               f_S[var7] = f_S[var7 - 1];
               var7--;
            }

            f_T[var7] = var6;
            f_S[var7] = var3;
         }
      }

      for (int var8 = 1; var8 < var2; var8++) {
         int var9 = f_S[var8 - 1];
         int var10 = f_S[var8];
         float var11 = f_H * b(1.0F - f_T[var8] / 120.0F);
         int var12 = a(var1, 0.16F * var11);
         a(f_Q[var9], f_R[var9], f_Q[var10], f_R[var10], 0.5F, 0.5F, var12, var12);
      }
   }

   private static void h(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = var3 - var1;
      float var12 = Math.max(36.0F, var4 + 8.0F);
      int var13 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(var8, var9, 0.5F), -36952, 0.65F);
      int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(var9, -3636, 0.35F);
      a(var0, var2, var1 + var12 * 0.6F, 5.0F, var12 * 0.55F, var5 * 0.8, var8, var13, 0.085F * var7 * (1.0F + 0.7F * f_I), 7.0);
      a(var0, var2, var1 + var12 * 0.42F, 3.5F, var12 * 0.36F, var5 * 0.65, var13, var9, 0.06F * var7 * (1.0F + 0.5F * f_I), 29.0);
      a(var0 + var10 * 0.25F, var3 + 8.0F, var10 * 0.36F, 34.0F, a(var8, 0.055F * var7));
      a(var2 - var10 * 0.22F, var3 + 8.0F, var10 * 0.32F, 30.0F, a(var9, 0.05F * var7));

      for (int var15 = 0; var15 < 4; var15++) {
         float var16 = var15 % 2 == 0 ? var0 : var2;
         float var17 = var15 < 2 ? var1 : var3;
         float var18 = var15 % 2 == 0 ? 1.0F : -1.0F;
         float var19 = var15 < 2 ? 1.0F : -1.0F;
         float var20 = (0.8F + 0.2F * (float)Math.sin(var5 * 0.7 + var15 * 1.9))
            * (1.0F + 1.3F * a(var16 + var18 * 20.0F, var17 + var19 * 20.0F, 150.0F) + 0.6F * f_I);
         float var21 = Math.min(1.8F, var20);
         a(var16 + var18 * 6.0F, var17 + var19 * 6.0F, 66.0F, 66.0F, a(var9, 0.07F * var20));

         for (int var22 = 0; var22 <= 6; var22++) {
            double var23 = 1.5707963267948966 * (var22 + 0.5) / 7.0;
            float var25 = (float)Math.cos(var23) * var18;
            float var26 = (float)Math.sin(var23) * var19;
            float var27 = var22 % 2 == 1 ? 33.0F : 25.0F;
            float var28 = (float)Math.max(0.0, Math.sin(var5 * 0.9 - var22 * 0.55 + var15 * 1.6));
            var28 *= var28;
            a(
               var16 + var25 * 11.0F,
               var17 + var26 * 11.0F,
               var16 + var25 * var27,
               var17 + var26 * var27,
               0.8F,
               0.5F,
               a(var14, (0.2F + 0.2F * var28) * var21),
               a(var14, 0.04F)
            );
            if (var22 % 2 == 1) {
               a(var16 + var25 * (var27 + 2.5F), var17 + var26 * (var27 + 2.5F), 1.7F, 1.7F, a(var14, Math.min(1.0F, (0.32F + 0.4F * var28) * var21)));
            }
         }

         for (int var45 = 0; var45 < 2; var45++) {
            float var48 = var45 == 0 ? 25.0F : 39.5F;
            int var24 = a(var14, (var45 == 0 ? 0.17F : 0.1F) * var21);

            for (int var53 = 0; var53 < 9; var53++) {
               double var56 = 1.5707963267948966 * var53 / 9.0;
               double var60 = 1.5707963267948966 * (var53 + 1) / 9.0;
               a(
                  var16 + var18 * var48 * (float)Math.cos(var56),
                  var17 + var19 * var48 * (float)Math.sin(var56),
                  var16 + var18 * var48 * (float)Math.cos(var60),
                  var17 + var19 * var48 * (float)Math.sin(var60),
                  0.6F,
                  0.6F,
                  var24,
                  var24
               );
            }
         }
      }

      int var30 = Math.max(12, Math.min(72, Math.round(var10 / 9.0F)));
      float var31 = var10 / var30;

      for (int var32 = 0; var32 < var30; var32++) {
         double var35 = (double)var32 / (var30 - 1);
         float var39 = (float)(0.5 + 0.28 * Math.sin(var5 * 1.5 + var32 * 0.55) + 0.22 * Math.sin(var5 * 2.5 - var32 * 0.91));
         float var42 = var0 + var31 * (var32 + 0.5F);
         float var46 = f_H > 0.0F ? f_H * (float)Math.exp(-(var42 - f_B) * (var42 - f_B) / 2600.0F) * b(1.0F - (var3 - f_C) / 130.0F) : 0.0F;
         float var49 = Math.min(
            var11 * 0.16F, 3.0F + 11.0F * var39 * (0.45F + 0.55F * (float)Math.sin(3.141592653589793 * var35)) * (1.0F + 1.1F * var46 + 0.9F * f_I)
         );
         int var51 = var35 < 0.5
            ? com.duelsenjoyer.client.theme.ThemeManager.a(var8, var13, (float)var35 * 2.0F)
            : com.duelsenjoyer.client.theme.ThemeManager.a(var13, var9, (float)var35 * 2.0F - 1.0F);
         int var54 = a(var51, (0.2F + 0.2F * var46) * var7);
         int var57 = a(var51, 0.04F * var7);
         int var58 = a(com.duelsenjoyer.client.theme.ThemeManager.a(var51, -1, 0.5F), (0.3F + 0.3F * var46) * var7);
         float var61 = var31 * 0.3F;
         a(var42 - var61, var3 - var49, var42 - var61, var3, var42 + var61, var3, var42 + var61, var3 - var49, var54, var57, var57, var54);
         a(
            var42 - var61,
            var3 - var49 - 2.0F,
            var42 - var61,
            var3 - var49 - 1.2F,
            var42 + var61,
            var3 - var49 - 1.2F,
            var42 + var61,
            var3 - var49 - 2.0F,
            var58,
            var58,
            var58,
            var58
         );
      }

      for (int var33 = 0; var33 < 18; var33++) {
         double var36 = 9.0 + 6.0 * b(var33, 171);
         float var40 = (float)a(var5 / var36 + b(var33, 172));
         float var43 = (float)Math.sin(3.141592653589793 * var40);
         float var47 = var0 + 14.0F + (var10 - 28.0F) * (float)b(var33, 173) + (float)Math.sin(var5 * 0.6 + var33) * 6.0F;
         float var50 = var1 + 4.0F + var12 * var40;
         b(var47, var50, 50.0F, 10.0F);
         float var52 = (float)Math.abs(Math.sin(var5 * (1.1 + b(var33, 174)) + var33 * 2.4));
         int var55 = var33 % 4 == 0 ? var8 : (var33 % 4 == 1 ? var13 : var9);
         a(var47 + f_K, var50 + f_L, 3.4F, 3.4F, a(var55, 0.14F * var43 * var7));
         a(var47 + f_K, var50 + f_L, 1.0F + 1.5F * (float)b(var33, 175), a(com.duelsenjoyer.client.theme.ThemeManager.a(var55, -1, 0.4F), (0.2F + 0.55F * var52) * var43));
      }

      if (f_I > 0.001F) {
         for (int var34 = 0; var34 < 14; var34++) {
            float var37 = b((f_J - 0.03F * var34) / 0.8F);
            if (!(var37 <= 0.0F) && !(var37 >= 1.0F)) {
               float var38 = var0 + 14.0F + (var10 - 28.0F) * (float)b(f_G * 13 + var34, 176) + (float)Math.sin(var37 * 5.0F + var34) * 8.0F;
               float var41 = var1 + 4.0F + (var12 + 34.0F) * a(var37);
               int var44 = var34 % 3 == 0 ? var8 : (var34 % 3 == 1 ? var13 : var9);
               a(
                  var38,
                  var41,
                  1.6F + 1.4F * (float)b(var34, 177),
                  a(com.duelsenjoyer.client.theme.ThemeManager.a(var44, -1, 0.45F), 0.8F * (float)Math.sin(3.141592653589793 * var37))
               );
            }
         }
      }
   }

   private static void i(float var0, float var1, float var2, float var3, float var4, double var5, float var7, int var8, int var9) {
      float var10 = var2 - var0;
      float var11 = var3 - var1;
      float var12 = Math.max(30.0F, var4);
      a(var0, var2, var1 + var12 * 0.55F, 5.0F, var12 * 0.5F, var5 * 0.85, var8, var9, 0.085F * var7 * (1.0F + 0.6F * f_I), 13.0);
      a(var0, var2, var1 + var12 * 0.35F, 3.0F, var12 * 0.32F, var5 * 0.7, var9, -1, 0.045F * var7, 61.0);
      a(
         var0 + var10 * (0.3F + 0.05F * (float)Math.sin(var5 * 0.03)),
         var3 + 6.0F,
         var10 * 0.36F,
         38.0F,
         a(com.duelsenjoyer.client.theme.ThemeManager.a(var9, -1, 0.3F), 0.045F * var7)
      );
      a(
         var2 - var10 * (0.24F + 0.05F * (float)Math.cos(var5 * 0.025)),
         var3 + 2.0F,
         var10 * 0.3F,
         32.0F,
         a(com.duelsenjoyer.client.theme.ThemeManager.a(var8, -3885571, 0.5F), 0.04F * var7)
      );
      float var13 = 1.0F + 0.55F * f_I;

      for (int var14 = 0; var14 < 9; var14++) {
         double var15 = 24.0 + 12.0 * b(var14, 131);
         float var17 = (float)a(var5 / var15 + b(var14, 132));
         float var18 = (float)Math.sin(3.141592653589793 * var17);
         float var19 = var0 + 20.0F + (var10 - 40.0F) * (float)b(var14, 133) + (float)Math.sin(var5 * 0.3 + var14) * 14.0F;
         float var20 = var3 + 20.0F - (var11 + 40.0F) * var17;
         b(var19, var20, 90.0F, 22.0F);
         var19 += f_K;
         var20 += f_L;
         float var21 = (5.0F + 9.0F * (float)b(var14, 134)) * var13;
         int var22 = var14 % 3 == 0 ? var8 : (var14 % 3 == 1 ? var9 : -3885571);
         a(var19, var20, var21 * 1.9F, var21 * 1.9F, a(var22, 0.05F * var18 * var7 * var13));
         a(var19, var20, var21, var21, 0.6F, a(com.duelsenjoyer.client.theme.ThemeManager.a(var22, -1, 0.5F), 0.09F * var18));
         a(var19 - var21 * 0.35F, var20 - var21 * 0.35F, var21 * 0.35F, var21 * 0.35F, a(-1, 0.1F * var18));
      }

      for (int var24 = 0; var24 < 6; var24++) {
         double var25 = 4.0 + 3.0 * b(var24, 121);
         double var26 = var5 + b(var24, 122) * var25;
         int var28 = (int)Math.floor(var26 / var25);
         float var30 = (float)(var26 % var25 / var25);
         float var31 = (float)Math.sin(3.141592653589793 * var30);
         var31 *= var31;
         float var33 = var0 + 16.0F + (var10 - 32.0F) * (float)b(var28, var24 + 123);
         float var23 = var1 + 8.0F + (var11 - 16.0F) * (float)b(var28, var24 + 124);
         a(var33, var23, 1.2F + 1.6F * var31, a(var24 % 2 == 0 ? var8 : var9, 0.4F * var31));
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, double var5, int var7, int var8, float var9, double var10) {
      if (!(var9 <= 0.002F)) {
         float var12 = f_H > 0.0F ? f_H * b(1.0F - Math.abs(f_C - var2) / 110.0F) : 0.0F;
         int var13 = Math.max(24, Math.min(110, Math.round((var1 - var0) / 7.0F)));
         float var14 = 0.0F;
         float var15 = 0.0F;
         float var16 = 0.0F;
         int var17 = 0;
         int var18 = 0;

         for (int var19 = 0; var19 <= var13; var19++) {
            double var20 = (double)var19 / var13;
            float var22 = var0 + (var1 - var0) * (float)var20;
            float var23 = var2
               + var3 * (float)Math.sin(var20 * 4.4 + var5 * 0.21 + var10)
               + var3 * 0.4F * (float)Math.sin(var20 * 10.5 - var5 * 0.37 + var10 * 0.7);
            float var24 = (float)(0.5 + 0.5 * Math.sin(var20 * 3.1 + var5 * 0.17 + var10 * 1.3));
            float var25 = (float)(0.65 + 0.35 * Math.sin(var20 * 41.0 + var5 * 0.55 + var10) * Math.sin(var20 * 13.0 - var5 * 0.31));
            float var26 = (float)Math.sqrt(Math.sin(3.141592653589793 * var20));
            float var27 = var9 * (0.5F + 0.5F * var24) * var25 * var26;
            if (var12 > 0.0F) {
               float var28 = (var22 - f_B) / 80.0F;
               var27 *= 1.0F + 1.2F * var12 * (float)Math.exp(-var28 * var28);
            }

            float var32 = var4 * (0.7F + 0.5F * var24);
            int var29 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var8, var24);
            int var30 = a(var29, var27);
            int var31 = a(com.duelsenjoyer.client.theme.ThemeManager.a(var29, -1, 0.5F), var27 * 0.9F);
            if (var19 > 0) {
               a(var14, var15 - var16, var14, var15, var22, var23, var22, var23 - var32, var17 & 16777215, var17, var30, var30 & 16777215);
               a(var14, var15, var14, var15 + 3.0F, var22, var23 + 3.0F, var22, var23, var18, var18 & 16777215, var31 & 16777215, var31);
            }

            var14 = var22;
            var15 = var23;
            var16 = var32;
            var17 = var30;
            var18 = var31;
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, int var5) {
      if (var5 >>> 24 != 0 && !(var2 <= 0.2F)) {
         for (int var6 = 0; var6 < 18; var6++) {
            a(var0 + f_t[var6] * var2, var1 + f_u[var6] * var3, var0 + f_t[var6 + 1] * var2, var1 + f_u[var6 + 1] * var3, var4, var4, var5, var5);
         }
      }
   }

   private static float a(float var0) {
      var0 = b(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static void b(com.duelsenjoyer.client.theme.ThemeManager.I_e var0, float var1, float var2, float var3, float var4, float var5, double var6) {
      if (com.duelsenjoyer.client.theme.ThemeManager.b() != com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced) {
         float var8 = f_c * 0.5F;
         float var9 = var1 + var8;
         float var10 = var2 + var8;
         float var11 = var3 - var8;
         float var12 = var4 - var8;
         float var13 = Math.max(
            Math.min(2.5F, Math.min(var11 - var9, var12 - var10) / 2.0F), Math.min(var5 - var8, Math.min(var11 - var9, var12 - var10) / 2.0F)
         );
         float var14 = var11 - var9 - var13 * 2.0F;
         float var15 = var12 - var10 - var13 * 2.0F;
         float var16 = 1.5707964F * var13;
         float var17 = var14 * 2.0F + var15 * 2.0F + var16 * 4.0F;
         if (!(var17 < 40.0F)) {
            double var18 = switch (var0) {
               case Synthwave -> 10.0;
               case DeepSea, Fireworks -> 14.0;
               default -> 18.0;
            };
            float var20 = Math.min(1.5F, com.duelsenjoyer.client.theme.ThemeManager.e());
            float var21 = (float)a(var6 / var18) * var17;
            float var22 = Math.min(var17 * 0.17F, 160.0F);
            int var23 = d();
            int var24 = e();
            a(var9, var10, var11, var12, var13, var14, var15, var16, var17, var21, var22, com.duelsenjoyer.client.theme.ThemeManager.a(var23, -1, 0.35F), var24, var20);
            a(
               var9,
               var10,
               var11,
               var12,
               var13,
               var14,
               var15,
               var16,
               var17,
               var21 + var17 * 0.5F,
               var22 * 0.8F,
               com.duelsenjoyer.client.theme.ThemeManager.a(var24, -1, 0.3F),
               var23,
               var20 * 0.65F
            );
         }
      }
   }

   private static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13
   ) {
      float var14 = Math.max(0.6F, Math.min(3.0F, var4 * 0.18F));
      float var15 = var9 - var10;
      int var16 = (int)Math.floor(var15 / var14) + 1;
      int var17 = (int)Math.ceil(var9 / var14) - 1;
      float var18 = 2.25F + f_c * 0.6F;
      float var19 = 0.45F + f_c * 0.6F;
      float var20 = 0.0F;
      float var21 = 0.0F;
      float var22 = 0.0F;
      float var23 = 0.0F;
      int var24 = 0;
      int var25 = 0;
      boolean var26 = true;

      for (int var27 = var16 - 1; var27 <= var17 + 1; var27++) {
         float var28 = var27 < var16 ? var15 : (var27 > var17 ? var9 : var27 * var14);
         a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var28);
         float var29 = b((var9 - var28) / var10);
         float var30 = (float)Math.pow(1.0F - var29, 1.4) * Math.min(1.0F, var29 * 10.0F + 0.3F);
         int var31 = com.duelsenjoyer.client.theme.ThemeManager.a(var11, var12, var29);
         int var32 = a(var31, 0.5F * var30 * var13);
         int var33 = a(var31, 0.09F * var30 * var13);
         if (!var26) {
            a(var20, var21, var22, var23, f_U, f_V, f_W, f_X, var18, var25, var33);
            a(var20, var21, var22, var23, f_U, f_V, f_W, f_X, var19, var24, var32);
         }

         var26 = false;
         var20 = f_U;
         var21 = f_V;
         var22 = f_W;
         var23 = f_X;
         var24 = var32;
         var25 = var33;
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      if ((var9 | var10) >>> 24 != 0) {
         int var11 = var9 & 16777215;
         int var12 = var10 & 16777215;
         a(var0 + var2 * var8, var1 + var3 * var8, var0, var1, var4, var5, var4 + var6 * var8, var5 + var7 * var8, var11, var9, var10, var12);
         a(var0, var1, var0 - var2 * var8, var1 - var3 * var8, var4 - var6 * var8, var5 - var7 * var8, var4, var5, var9, var11, var12, var10);
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var9 = (float)((var9 % var8 + var8) % var8);
      if (var9 < var5) {
         f_U = var0 + var4 + var9;
         f_V = var1;
         f_W = 0.0F;
         f_X = -1.0F;
      } else {
         var9 -= var5;
         if (var9 < var7) {
            c(var2 - var4, var1 + var4, var4, -1.5707964F + var9 / Math.max(1.0E-4F, var4));
         } else {
            var9 -= var7;
            if (var9 < var6) {
               f_U = var2;
               f_V = var1 + var4 + var9;
               f_W = 1.0F;
               f_X = 0.0F;
            } else {
               var9 -= var6;
               if (var9 < var7) {
                  c(var2 - var4, var3 - var4, var4, var9 / Math.max(1.0E-4F, var4));
               } else {
                  var9 -= var7;
                  if (var9 < var5) {
                     f_U = var2 - var4 - var9;
                     f_V = var3;
                     f_W = 0.0F;
                     f_X = 1.0F;
                  } else {
                     var9 -= var5;
                     if (var9 < var7) {
                        c(var0 + var4, var3 - var4, var4, 1.5707964F + var9 / Math.max(1.0E-4F, var4));
                     } else {
                        var9 -= var7;
                        if (var9 < var6) {
                           f_U = var0;
                           f_V = var3 - var4 - var9;
                           f_W = -1.0F;
                           f_X = 0.0F;
                        } else {
                           var9 -= var6;
                           c(var0 + var4, var1 + var4, var4, 3.1415927F + Math.min(var9, var7) / Math.max(1.0E-4F, var4));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void c(float var0, float var1, float var2, float var3) {
      f_W = (float)Math.cos(var3);
      f_X = (float)Math.sin(var3);
      f_U = var0 + f_W * var2;
      f_V = var1 + f_X * var2;
   }

   private static int d() {
      return f_M ? f_N : com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
   }

   private static int e() {
      return f_M ? f_O : com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
   }

   private static int a(int var0, float var1) {
      int var2 = Math.round(b(var1 * f_d) * 255.0F);
      return var2 << 24 | var0 & 16777215;
   }

   private static int b(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * b(var1));
      return var2 << 24 | var0 & 16777215;
   }

   private static void c(int var0, float var1) {
      float var2 = Math.max(0.0F, f_j);
      float var3 = var0 % 2 == 0 ? f_f + var2 : f_h - var2;
      float var4 = var0 < 2 ? f_g + var2 : f_i - var2;
      float var5 = Math.max(0.0F, var2 - var1) * 0.70710677F;
      f_U = var3 + (var0 % 2 == 0 ? -var5 : var5) + (var2 <= var1 ? (var0 % 2 == 0 ? var1 : -var1) : 0.0F);
      f_V = var4 + (var0 < 2 ? -var5 : var5) + (var2 <= var1 ? (var0 < 2 ? var1 : -var1) : 0.0F);
   }

   private static void a(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11
   ) {
      if ((var8 | var9 | var10 | var11) >>> 24 != 0) {
         if (f_e) {
            if (f_f != f_m || f_g != f_n || f_h != f_o || f_i != f_p || f_j != f_q || f_c != f_r) {
               f_m = f_f;
               f_n = f_g;
               f_o = f_h;
               f_p = f_i;
               f_q = f_j;
               f_r = f_c;
               f_l.a(f_f, f_g, f_h, f_i, f_j, f_c);
            }

            f_l.a(f_a, f_b, var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         } else {
            f_a.a(f_b, var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      float var8 = var2 - var0;
      float var9 = var3 - var1;
      float var10 = (float)Math.sqrt(var8 * var8 + var9 * var9);
      if (!(var10 < 1.0E-4F) && (var6 | var7) >>> 24 != 0) {
         float var11 = -var9 / var10;
         float var12 = var8 / var10;
         float var13 = var4 * 0.5F + f_c * 0.6F;
         float var14 = var5 * 0.5F + f_c * 0.6F;
         int var15 = var4 < f_c ? b(var6, Math.max(0.15F, var4 / f_c)) : var6;
         int var16 = var5 < f_c ? b(var7, Math.max(0.15F, var5 / f_c)) : var7;
         int var17 = var15 & 16777215;
         int var18 = var16 & 16777215;
         a(var0 + var11 * var13, var1 + var12 * var13, var0, var1, var2, var3, var2 + var11 * var14, var3 + var12 * var14, var17, var15, var16, var18);
         a(var0, var1, var0 - var11 * var13, var1 - var12 * var13, var2 - var11 * var14, var3 - var12 * var14, var2, var3, var15, var17, var18, var16);
      }
   }

   private static void a(float var0, float var1, float var2, float var3, int var4) {
      if (var4 >>> 24 != 0 && !(var2 <= 0.0F) && !(var3 <= 0.0F)) {
         int var5 = var2 < 4.0F && var3 < 4.0F ? 2 : 1;

         for (int var6 = 0; var6 < 3; var6++) {
            float var7 = var2 * f_v[var6];
            float var8 = var3 * f_v[var6];
            float var9 = var2 * f_v[var6 + 1];
            float var10 = var3 * f_v[var6 + 1];
            int var11 = b(var4, f_w[var6]);
            int var12 = b(var4, f_w[var6 + 1]);

            for (int var13 = 0; var13 < 18; var13 += var5) {
               int var14 = var13 + var5;
               a(
                  var0 + f_t[var13] * var7,
                  var1 + f_u[var13] * var8,
                  var0 + f_t[var13] * var9,
                  var1 + f_u[var13] * var10,
                  var0 + f_t[var14] * var9,
                  var1 + f_u[var14] * var10,
                  var0 + f_t[var14] * var7,
                  var1 + f_u[var14] * var8,
                  var11,
                  var12,
                  var12,
                  var11
               );
            }
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      if ((var7 | var8) >>> 24 != 0) {
         float var9 = (float)Math.cos(var4);
         float var10 = (float)Math.sin(var4);
         float var11 = 1.0F + f_c * 1.4F / Math.max(0.5F, Math.min(var2, var3 * var5));
         int var12 = var8 & 16777215;
         float var13 = 0.0F;
         float var14 = 0.0F;
         float var15 = 0.0F;
         float var16 = 0.0F;

         for (int var17 = 0; var17 <= 18; var17++) {
            float var18 = var2 * f_t[var17];
            float var19 = var3 * f_u[var17];
            if (var6 == 1) {
               var19 *= 0.35F + 0.65F * Math.abs(f_u[var17]);
            } else if (var6 == 2) {
               var19 *= 0.72F + 0.28F * f_t[var17];
            }

            var19 *= var5;
            float var20 = var0 + var18 * var9 - var19 * var10;
            float var21 = var1 + var18 * var10 + var19 * var9;
            float var22 = var0 + (var18 * var9 - var19 * var10) * var11;
            float var23 = var1 + (var18 * var10 + var19 * var9) * var11;
            if (var17 > 0) {
               a(var0, var1, var13, var14, var20, var21, var0, var1, var7, var8, var8, var7);
               a(var13, var14, var15, var16, var22, var23, var20, var21, var8, var12, var12, var8);
            }

            var13 = var20;
            var14 = var21;
            var15 = var22;
            var16 = var23;
         }
      }
   }

   private static void a(float var0, float var1, float var2, int var3) {
      if (var3 >>> 24 != 0 && !(var2 < 0.2F)) {
         a(var0, var1, var2 * 1.6F, var2 * 1.6F, b(var3, 0.35F));
         float var4 = Math.max(f_c * 1.2F, var2 * 0.24F);
         int var5 = var3 & 16777215;
         a(var0, var1, var0 + var2, var1, var4, 0.0F, var3, var5);
         a(var0, var1, var0 - var2, var1, var4, 0.0F, var3, var5);
         a(var0, var1, var0, var1 + var2, var4, 0.0F, var3, var5);
         a(var0, var1, var0, var1 - var2, var4, 0.0F, var3, var5);
      }
   }

   private static double b(int var0, int var1) {
      double var2 = Math.sin(var0 * 127.1 + var1 * 311.7) * 43758.5453;
      return var2 - Math.floor(var2);
   }

   private static double a(double var0) {
      return var0 - Math.floor(var0);
   }

   private static float b(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   static {
      for (int var0 = 0; var0 <= 18; var0++) {
         double var1 = 6.283185307179586 * var0 / 18.0;
         f_t[var0] = (float)Math.cos(var1);
         f_u[var0] = (float)Math.sin(var1);
      }

      f_z = -2305843009213693952L;
      f_F = -2305843009213693952L;
      f_J = 1.0F;
      f_Q = new float[24];
      f_R = new float[24];
      f_S = new int[4];
      f_T = new float[4];
      f_Y = new float[5];
      f_Z = new float[5];
   }
}
