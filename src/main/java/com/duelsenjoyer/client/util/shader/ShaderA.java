package com.duelsenjoyer.client.util.shader;

import com.duelsenjoyer.client.Lang;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.FxTextureRenderer;
import com.duelsenjoyer.client.util.FxSpriteRenderer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class ShaderA {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;
   public static final int f_e = 4;
   public static final int f_f = 5;
   public static final int f_g = 6;
   public static final int f_h = 7;
   public static final int f_i = 8;
   public static final int f_j = 9;
   public static final int f_k = 10;
   public static final int f_l = 10;
   private static final float[] f_p = new float[]{2.0F, 2.8F, 2.4F, 2.8F, 2.7F, 2.8F, 2.8F, 2.6F, 3.0F, 2.8F, 0.9F};
   private static final int f_q = 8;
   private static final int f_r = 48;
   private static final int f_s = 5;
   private static final int f_t = 12;
   private static final int f_u = 3000;
   private static final Minecraft f_v = Minecraft.getInstance();
   public static float f_m = 0.7F;
   public static int f_n = -7643914;
   public static int f_o = -5796870;
   private static final ShaderA.I_a[] f_w = new ShaderA.I_a[8];
   private static int f_x;
   private static final float[] f_y;
   private static final float[] f_z;
   private static final float[] f_A;
   private static final float[] f_B;
   private static final float[] f_C;
   private static final float[] f_D;
   private static final float[] f_E;
   private static final float[] f_F;
   private static final float[] f_G;
   private static final float[] f_H;
   private static final float[] f_I;
   private static final float[] f_J;
   private static final float[] f_K;
   private static final float[] f_L;
   private static final float[] f_M;
   private static final float[] f_N;
   private static final float[] f_O;
   private static final float[] f_P;
   private static final float[] f_Q;
   private static final float[] f_R;
   private static final int[] f_S;
   private static final int[] f_T;
   private static final int[] f_U;
   private static final int[] f_V;
   private static final byte[] f_W;
   private static final float[] f_X;
   private static int f_Y;
   private static final byte f_Z = 0;
   private static final byte f_aa = 1;
   private static final byte f_ab = 2;
   private static final byte f_ac = 3;
   private static final int f_ad = 1;
   private static final int f_ae = 2;
   private static final int f_af = 4;
   private static final int f_ag = 8;
   private static final int f_ah = 16;
   private static final int f_ai = 32;
   private static final int f_aj = 64;
   private static final int f_ak = 128;
   private static final int f_al = 256;
   private static final int f_am = 512;
   private static final int f_an = 1024;
   private static final int f_ao = 2048;
   private static final int f_ap = 4096;
   private static final int f_aq = 8192;
   private static final int f_ar = 16384;
   private static final int f_as = 32768;
   private static final int f_at = 65536;
   private static final int f_au = 0;
   private static final int f_av = 1;
   private static final int f_aw = 2;
   private static final int f_ax = 3;
   private static final int f_ay = 4;
   private static final int f_az = 5;
   private static final int f_aA = 6;
   private static final int f_aB = 7;
   private static final int f_aC = 8;
   private static final int f_aD = 9;
   private static final int f_aE = 10;
   private static final int f_aF = 11;
   private static final int f_aG = 12;
   private static final int f_aH = 13;
   private static final int f_aI = 14;
   private static final int f_aJ = 15;
   private static final int f_aK = 16;
   private static final int f_aL = 17;
   private static final int f_aM = 27;
   private static final int f_aN = 28;
   private static final int f_aO = 29;
   private static final float[][] f_aP;
   private static int f_aQ;
   private static long f_aR;
   private static float f_aS;
   private static float f_aT;
   private static float f_aU;
   private static float f_aV;
   private static float f_aW;
   private static float f_aX;
   private static float f_aY;
   private static float f_aZ;
   private static float f_ba;
   private static float f_bb;
   private static float f_bc;
   private static final int f_bd = -1;
   private static final int f_be = 0;
   private static final int f_bf = 1;
   private static final int f_bg = 2;
   private static final int f_bh = 3;
   private static final int f_bi = 4;
   private static final int f_bj = 5;
   private static final int f_bk = 6;
   private static final int f_bl = 7;
   private static final int f_bm = 8;
   private static final int f_bn = 9;
   private static final int f_bo = 10;
   private static final int f_bp = 11;
   private static final int f_bq = 12;
   private static final int f_br = 13;
   private static final float f_bs = 0.2F;
   private static float f_bt;
   private static final float[] f_bu;
   private static final float[] f_bv;
   private static final float[] f_bw;
   private static final float[] f_bx;
   private static float f_by;
   private static final float[] f_bz;
   private static final Style[] f_bA;
   private static final Style[] f_bB;
   private static String f_bC;
   private static Component f_bD;
   private static int f_bE;

   private ShaderA() {
   }

   public static boolean a() {
      return f_x > 0;
   }

   public static void b() {
      for (ShaderA.I_a var3 : f_w) {
         var3.f_a = false;
      }

      f_x = 0;
      f_Y = 0;
   }

   public static void a(int var0, double var1, double var3, double var5, float var7, float var8, String var9, float var10, float var11, int var12) {
      ShaderA.I_a var13 = null;

      for (ShaderA.I_a var17 : f_w) {
         if (!var17.f_a) {
            var13 = var17;
            break;
         }
      }

      if (var13 == null) {
         ShaderA.I_a var19 = f_w[0];

         for (ShaderA.I_a var18 : f_w) {
            if (var18.f_r < var19.f_r) {
               var19 = var18;
            }
         }

         var13 = var19;
         a(var13);
      }

      int var20 = b(var13);

      for (int var22 = f_Y - 1; var22 >= 0; var22--) {
         if (f_V[var22] == var20) {
            a(var22);
         }
      }

      var13.f_a = true;
      f_x++;
      var13.f_b = var0;
      var13.f_c = var1;
      var13.f_d = var3;
      var13.f_e = var5;
      var13.f_g = Math.max(0.3F, var10);
      var13.f_f = Math.max(0.5F, Math.min(3.2F, var7)) * var13.f_g;
      var13.f_h = Math.max(0.3F, var11);
      var13.f_i = var8;
      var13.f_j = 0.0F;
      var13.f_k = c();
      var13.f_l = var12;
      var13.f_m = var9 == null ? "" : var9;
      var13.f_n = null;
      var13.f_p = 0;
      var13.f_q = 0;
      var13.f_z = 0;
      var13.f_r = System.nanoTime();
      var13.f_s = false;
   }

   private static void a(ShaderA.I_a var0) {
      if (var0.f_a) {
         var0.f_a = false;
         f_x--;
      }
   }

   private static int b(ShaderA.I_a var0) {
      for (int var1 = 0; var1 < 8; var1++) {
         if (f_w[var1] == var0) {
            return var1;
         }
      }

      return 0;
   }

   public static void a(Vec3 var0) {
      long var1 = System.nanoTime();
      float var3 = f_aR != 0L && var1 - f_aR <= 500000000L ? (float)(var1 - f_aR) / 1.0E9F : 0.016F;
      var3 = Math.min(var3, 0.1F);
      f_aR = var1;
      f_by = Math.max(var3, 1.0E-4F);
      Camera var4 = f_v.gameRenderer.mainCamera();
      double var5 = Math.toRadians(var4.yRot());
      double var7 = Math.toRadians(var4.xRot());
      f_aS = (float)(-Math.cos(var5));
      f_aT = 0.0F;
      f_aU = (float)(-Math.sin(var5));
      float var9 = (float)(-Math.sin(var5) * Math.cos(var7));
      float var10 = (float)(-Math.sin(var7));
      float var11 = (float)(Math.cos(var5) * Math.cos(var7));
      f_aV = f_aT * var11 - f_aU * var10;
      f_aW = f_aU * var9 - f_aS * var11;
      f_aX = f_aS * var10 - f_aT * var9;
      f_aY = f_aS;
      f_aZ = f_aU;

      for (int var12 = 0; var12 < 8; var12++) {
         ShaderA.I_a var13 = f_w[var12];
         if (var13.f_a) {
            b(var13, var12, var3);
         }
      }

      g(var3);

      for (ShaderA.I_a var15 : f_w) {
         if (var15.f_a && var15.f_j >= f_p[var15.f_b] && var15.f_q <= 0 || var15.f_a && var15.f_j > f_p[var15.f_b] + 8.0F) {
            a(var15);
         }
      }

      if (f_x == 0) {
         f_Y = 0;
      } else {
         Identifier var18 = FxSpriteRenderer.a();
         if (var18 != null) {
            FxTextureRenderer.a();
            a(var0, false);
            FxTextureRenderer.a(var18, 0, true);
            FxTextureRenderer.a();
            a(var0, true);
            FxTextureRenderer.a(var18, 1, true);
         }
      }
   }

   private static void a(Vec3 var0, boolean var1) {
      for (int var2 = 0; var2 < 8; var2++) {
         ShaderA.I_a var3 = f_w[var2];
         if (var3.f_a) {
            f_ba = (float)(var3.f_c - var0.x);
            f_bb = (float)(var3.f_d - var0.y);
            f_bc = (float)(var3.f_e - var0.z);
            if (var3.f_j < f_p[var3.f_b]) {
               a(var3, var1);
            }
         }
      }

      b(var0, var1);
   }

   private static int c() {
      int var0 = f_aQ;
      var0 ^= var0 << 13;
      var0 ^= var0 >>> 17;
      var0 ^= var0 << 5;
      f_aQ = var0;
      return var0;
   }

   private static float d() {
      return (c() >>> 8) / 1.6777216E7F;
   }

   private static float a(float var0, float var1) {
      return var0 + (var1 - var0) * d();
   }

   private static float e() {
      return d() < 0.5F ? -1.0F : 1.0F;
   }

   private static float a(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static float a(float var0, float var1, float var2) {
      return a((var0 - var1) / var2);
   }

   private static float b(float var0) {
      var0 = a(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float c(float var0) {
      var0 = a(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float d(float var0) {
      var0 = a(var0);
      float var1 = var0 - 1.0F;
      return 1.0F + 2.70158F * var1 * var1 * var1 + 1.70158F * var1 * var1;
   }

   private static float e(float var0) {
      var0 = a(var0);
      return var0 < 0.5F ? 4.0F * var0 * var0 * var0 : 1.0F - (float)Math.pow(-2.0F * var0 + 2.0F, 3.0) / 2.0F;
   }

   private static int a(int var0, int var1, float var2) {
      return FxTextureRenderer.a(var0, var1, var2);
   }

   private static int a(int var0, float var1) {
      return FxTextureRenderer.a(var0, var1 * ((var0 >>> 24) / 255.0F));
   }

   private static boolean a(ShaderA.I_a var0, int var1, float var2) {
      if ((var0.f_p & 1 << var1) == 0 && var0.f_j >= var2) {
         var0.f_p |= 1 << var1;
         return true;
      } else {
         return false;
      }
   }

   private static void b(ShaderA.I_a var0, int var1, float var2) {
      if (!var0.f_s) {
         var0.f_s = true;
         var0.f_t = f_aY;
         var0.f_u = f_aZ;
         f_aQ = var0.f_k * -1640531535 ^ (int)System.nanoTime();
         if (f_aQ == 0) {
            f_aQ = -1640531527;
         }

         a(var0, var1);
      }

      var0.f_j = var0.f_j + var2 / var0.f_h;
      b(var0, var1);
   }

   private static void a(ShaderA.I_a var0, SoundEvent var1, float var2, float var3) {
      if (!(f_m <= 0.0F) && var1 != null && f_v.level != null) {
         try {
            f_v.level.playLocalSound(var0.f_c, var0.f_d + var0.f_f * 0.5, var0.f_e, var1, SoundSource.PLAYERS, var2 * f_m, var3, false);
         } catch (Throwable var5) {
         }
      }
   }

   private static int a(
      int var0, int var1, byte var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, int var12
   ) {
      if (f_Y >= 3000) {
         return -1;
      }

      int var13 = f_Y++;
      f_y[var13] = var4;
      f_z[var13] = var5;
      f_A[var13] = var6;
      f_B[var13] = var4;
      f_C[var13] = var5;
      f_D[var13] = var6;
      f_E[var13] = var7;
      f_F[var13] = var8;
      f_G[var13] = var9;
      f_H[var13] = 0.0F;
      f_I[var13] = Math.max(0.05F, var10);
      f_J[var13] = var11;
      f_K[var13] = d() * 6.2831855F;
      f_L[var13] = 0.0F;
      f_M[var13] = 0.0F;
      f_N[var13] = 0.0F;
      f_O[var13] = 0.0F;
      f_P[var13] = 0.0F;
      f_Q[var13] = 0.0F;
      f_R[var13] = 0.0F;
      f_S[var13] = var12;
      f_T[var13] = var1;
      f_U[var13] = var3;
      f_V[var13] = var0;
      f_W[var13] = var2;
      f_w[var0].f_q++;
      return var13;
   }

   private static void a(
      ShaderA.I_a var0,
      int var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      int var16,
      int var17
   ) {
      for (int var18 = 0; var18 < var2; var18++) {
         float var19 = 1.0F - 2.0F * (var18 + 0.5F) / var2;
         float var20 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var19 * var19));
         float var21 = var18 * 2.3999631F + d() * 0.5F;
         float var22 = var8 * a(0.75F, 1.1F);
         int var23 = a(
            var1,
            var3,
            (byte)0,
            var4,
            var5,
            var6,
            var7,
            (float)Math.cos(var21) * var20 * var22,
            var19 * var22 + var9 * a(0.6F, 1.2F),
            (float)Math.sin(var21) * var20 * var22,
            a(var12, var13),
            a(var14, var15) * var0.f_g,
            a(var16, var17, d())
         );
         if (var23 >= 0) {
            f_M[var23] = var10;
            f_N[var23] = var11;
            f_L[var23] = a(-6.0F, 6.0F);
         }
      }
   }

   private static void a(
      ShaderA.I_a var0,
      int var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15,
      int var16,
      float var17
   ) {
      for (int var18 = 0; var18 < var2; var18++) {
         float var19 = d() * 6.2831855F;
         float var20 = a(var5, var6) * var0.f_g;
         float var21 = d() * var0.f_f * 0.9F;
         int var22 = a(
            var1,
            var3,
            (byte)1,
            var4,
            (float)Math.cos(var19) * var20,
            var21,
            (float)Math.sin(var19) * var20,
            a(var7, var8),
            a(var9, var10) * var0.f_g,
            a(0.15F, 0.5F) * var0.f_g,
            a(var11, var12),
            a(var13, var14) * var0.f_g,
            a(var15, var16, d())
         );
         if (var22 >= 0) {
            f_P[var22] = var19;
            f_Q[var22] = var20;
            f_M[var22] = a(0.6F, 1.6F);
            f_N[var22] = 0.5F * var0.f_g;
            f_L[var22] = a(-7.0F, 7.0F);
            f_O[var22] = d() * var17;
         }
      }
   }

   private static void a(
      ShaderA.I_a var0,
      int var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12,
      int var13,
      float var14
   ) {
      for (int var15 = 0; var15 < var2; var15++) {
         float var16 = d() * 6.2831855F;
         float var17 = (float)Math.sqrt(d()) * var5 * var0.f_g;
         int var18 = a(
            var1,
            var3,
            (byte)3,
            var4,
            (float)Math.cos(var16) * var17,
            d() * var0.f_f,
            (float)Math.sin(var16) * var17,
            0.0F,
            a(var6, var7) * var0.f_g,
            0.0F,
            a(var8, var9),
            a(var10, var11) * var0.f_g,
            a(var12, var13, d())
         );
         if (var18 >= 0) {
            f_P[var18] = a(2.0F, 5.0F);
            f_Q[var18] = a(0.2F, 0.6F) * var0.f_g;
            f_O[var18] = d() * var14;
            f_L[var18] = a(-2.0F, 2.0F);
         }
      }
   }

   private static boolean a(int var0, int var1) {
      return var1 >= 4 && var1 < 10 ? true : var0 >= 2 && var0 <= 5;
   }

   private static void a(ShaderA.I_a var0, int var1) {
      float var2 = var0.f_g;
      float var3 = var0.f_f;
      int var4 = f_n;
      int var5 = f_o;
      switch (var0.f_b) {
         case 0:
            e(var0, var0.f_k);
            a(var0, var1, 70, 6.0F * var2, var4);
            a(var0, var1, 34, 5, 1409, 0.7F, 0.4F, 2.4F, 0.9F, 1.9F, 0.025F, 0.06F, var4, a(var5, -1, 0.4F), 0.35F);
            break;
         case 1:
            a(var0, var1, 30, 5, 385, 0.25F, 0.6F, 2.4F, 4.2F, 0.9F, 1.7F, 1.5F, 2.3F, 0.07F, 0.13F, a(var4, -1, 0.3F), var5, 0.7F);
            a(var0, var1, 14, 3, 257, 0.5F, 0.3F, 0.8F, 1.0F, 1.6F, 0.06F, 0.12F, -1, var4, 0.4F);
            break;
         case 2:
            f(var0, var1);

            for (int var19 = 0; var19 < 44; var19++) {
               float var24 = d() * 6.2831855F;
               float var29 = a(1.5F, 6.0F) * var2;
               int var34 = a(
                  var1,
                  1,
                  (byte)0,
                  35,
                  a(-0.2F, 0.2F) * var2,
                  var3 * a(0.35F, 0.8F),
                  a(-0.2F, 0.2F) * var2,
                  (float)Math.cos(var24) * var29,
                  a(-0.5F, 4.5F) * var2,
                  (float)Math.sin(var24) * var29,
                  a(0.45F, 0.95F),
                  a(0.018F, 0.034F) * var2,
                  a(var4, -1, a(0.35F, 0.9F))
               );
               if (var34 >= 0) {
                  f_O[var34] = 0.2F;
                  f_M[var34] = 8.0F * var2;
                  f_N[var34] = 2.2F;
                  f_P[var34] = 0.02F;
               }
            }

            for (int var20 = 0; var20 < 60; var20++) {
               float var25 = d() * 6.2831855F;
               float var30 = a(0.3F, 2.6F) * var2;
               int var35 = a(
                  var1,
                  3,
                  (byte)0,
                  257,
                  (float)Math.cos(var25) * 0.2F * var2,
                  var3 * a(0.1F, 1.0F),
                  (float)Math.sin(var25) * 0.2F * var2,
                  (float)Math.cos(var25) * var30,
                  a(-0.2F, 1.6F) * var2,
                  (float)Math.sin(var25) * var30,
                  a(1.0F, 1.9F),
                  a(0.025F, 0.06F) * var2,
                  a(-1, d() < 0.5F ? var4 : var5, a(0.1F, 0.6F))
               );
               if (var35 >= 0) {
                  f_O[var35] = 0.2F + d() * 0.06F;
                  f_M[var35] = 0.7F * var2;
                  f_N[var35] = 2.6F;
               }
            }
            break;
         case 3:
            for (int var18 = 0; var18 < 3; var18++) {
               float[] var23 = var0.f_x;
               int var28 = var18 * 8;
               var23[var28] = var18 * 0.17F;
               var23[var28 + 1] = var23[var28] + a(0.5F, 0.62F);
               float var33 = var18 * 2.094F + a(-0.4F, 0.4F);
               var23[var28 + 2] = (float)Math.cos(var33) * 0.25F * var2;
               var23[var28 + 3] = var3 * 0.6F;
               var23[var28 + 4] = (float)Math.sin(var33) * 0.25F * var2;
               var23[var28 + 5] = (float)Math.cos(var33) * a(1.0F, 1.9F) * var2;
               var23[var28 + 6] = var3 + a(2.6F, 3.8F) * var2;
               var23[var28 + 7] = (float)Math.sin(var33) * a(1.0F, 1.9F) * var2;
               var0.f_y[var18] = var18 == 0 ? var4 : (var18 == 1 ? var5 : a(var4, -1, 0.55F));
            }
            break;
         case 4:
            for (int var17 = 0; var17 < 22; var17++) {
               float var22 = d() * 6.2831855F;
               float var27 = a(0.8F, 2.4F) * var2;
               int var32 = a(
                  var1,
                  4,
                  (byte)2,
                  128,
                  0.0F,
                  0.0F,
                  0.0F,
                  a(0.6F, 1.2F) * e() * var2,
                  0.0F,
                  a(0.2F, 0.6F) * var2,
                  4.0F,
                  a(0.05F, 0.09F) * var2,
                  a(a(-15724520, var4, 0.15F), 0.9F)
               );
               if (var32 >= 0) {
                  f_P[var32] = var22;
                  f_Q[var32] = var27;
                  f_R[var32] = -var3 * 0.55F / var27;
                  f_M[var32] = 1.2F * var2;
                  f_N[var32] = 0.22F * var2;
                  f_O[var32] = d() * 0.9F;
               }
            }
            break;
         case 5:
            a(var0, var1, 84, 6, 132, 0.15F, 0.6F, 2.8F, 4.8F, 0.4F, 1.2F, 1.8F, 2.5F, 0.07F, 0.12F, var4, a(var4, var5, 0.7F), 0.45F);
            a(var0, var1, 22, 3, 257, 0.2F, 0.5F, 3.0F, 5.0F, 0.6F, 1.4F, 1.2F, 2.0F, 0.05F, 0.09F, a(var4, -1, 0.5F), var5, 0.6F);
            break;
         case 6:
            float var16 = var3 / 16.0F;

            for (int var21 = 0; var21 < 8; var21++) {
               for (int var26 = 0; var26 < 16; var26++) {
                  if (a(var21, var26)) {
                     float var31 = (var21 - 3.5F) * var16;
                     float var10 = var3 - (var26 + 0.5F) * var16;
                     float var11 = 0.15F + (var21 / 7.0F * 0.35F + var26 / 15.0F * 0.65F) * 1.15F + d() * 0.15F;
                     int var12 = a(a(var4, var5, var26 / 15.0F), -16777216, (var21 + var26 & 1) == 0 ? 0.0F : 0.14F);
                     float var13 = a(0.6F, 1.4F) * var2;
                     int var14 = a(
                        var1,
                        13,
                        (byte)0,
                        21504,
                        var0.f_t * var31,
                        var10,
                        var0.f_u * var31,
                        var0.f_t * var13 + a(-0.3F, 0.3F) * var2,
                        a(0.3F, 0.9F) * var2,
                        var0.f_u * var13 + a(-0.3F, 0.3F) * var2,
                        a(0.9F, 1.3F),
                        var16 * 0.5F,
                        var12
                     );
                     if (var14 >= 0) {
                        f_O[var14] = var11;
                        f_M[var14] = -1.7F * var2;
                        f_N[var14] = 0.4F;
                        f_L[var14] = a(1.5F, 4.5F) * e();
                        f_K[var14] = 0.0F;
                     }

                     if (d() < 0.5F) {
                        int var15 = a(
                           var1,
                           4,
                           (byte)0,
                           1,
                           var0.f_t * var31,
                           var10,
                           var0.f_u * var31,
                           var0.f_t * var13 * 1.6F,
                           a(0.6F, 1.4F) * var2,
                           var0.f_u * var13 * 1.6F,
                           a(0.8F, 1.4F),
                           a(0.025F, 0.05F) * var2,
                           a(var12, -1, 0.4F)
                        );
                        if (var15 >= 0) {
                           f_O[var15] = var11 + 0.05F;
                           f_M[var15] = -1.0F * var2;
                           f_N[var15] = 0.3F;
                        }
                     }
                  }
               }
            }
            break;
         case 7:
            for (int var6 = 0; var6 < 34; var6++) {
               float var7 = (float)(var6 * 3.141592653589793 * 2.0 / 34.0) + a(-0.08F, 0.08F);
               float var8 = a(5.0F, 8.0F) * var2;
               int var9 = a(
                  var1,
                  1,
                  (byte)0,
                  3,
                  0.0F,
                  0.15F * var2,
                  0.0F,
                  (float)Math.cos(var7) * var8,
                  a(0.5F, 2.0F) * var2,
                  (float)Math.sin(var7) * var8,
                  a(0.5F, 0.8F),
                  a(0.05F, 0.08F) * var2,
                  a(var4, -1, a(0.2F, 0.7F))
               );
               if (var9 >= 0) {
                  f_M[var9] = 3.0F * var2;
                  f_N[var9] = 3.0F;
               }
            }

            a(var0, var1, 22, 3, 33025, 0.7F, 0.7F, 1.6F, 1.0F, 1.8F, 0.06F, 0.12F, a(var4, -1, 0.3F), var5, 0.5F);
            break;
         case 8:
            a(var0, var1, 16, 3, 33025, 0.6F, 0.4F, 1.0F, 1.2F, 2.0F, 0.05F, 0.1F, a(var5, -1, 0.5F), var4, 1.2F);
            break;
         case 9:
            c(var0, var1);
            break;
         case 10:
            a(var0, var1, 18, 4.0F * var2, var5);
      }
   }

   private static int a(ShaderA.I_a var0, int var1, int var2, float var3, int var4) {
      for (int var5 = 0; var5 < var2; var5++) {
         float var6 = d() * 6.2831855F;
         float var7 = a(0.35F, 1.0F) * var3;
         int var8 = a(
            var1,
            1,
            (byte)0,
            35,
            0.0F,
            0.1F * var0.f_g,
            0.0F,
            (float)Math.cos(var6) * var7,
            a(2.0F, 6.5F) * var0.f_g,
            (float)Math.sin(var6) * var7,
            a(0.35F, 0.85F),
            a(0.02F, 0.038F) * var0.f_g,
            a(-1, var4, a(0.25F, 0.85F))
         );
         if (var8 >= 0) {
            f_M[var8] = 16.0F * var0.f_g;
            f_N[var8] = 0.9F;
            f_P[var8] = 0.02F;
         }
      }

      return var2;
   }

   private static void b(ShaderA.I_a var0, int var1) {
      float var2 = var0.f_g;
      float var3 = var0.f_f;
      float var4 = var0.f_j;
      int var5 = f_n;
      int var6 = f_o;
      switch (var0.f_b) {
         case 0:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.45F, a(1.25F, 1.45F));
               a(var0, SoundEvents.LIGHTNING_BOLT_IMPACT, 0.9F, 1.0F);
            }

            if (a(var0, 1, 0.42F)) {
               e(var0, var0.f_k * 31 + 7);
               a(var0, SoundEvents.LIGHTNING_BOLT_IMPACT, 0.45F, 1.4F);
            }
            break;
         case 1:
            if (a(var0, 0, 0.0F)) {
               a(var0, (SoundEvent)SoundEvents.SOUL_ESCAPE.value(), 1.0F, 0.8F);
               a(var0, SoundEvents.BEACON_DEACTIVATE, 0.35F, 1.6F);
            }

            if (a(var0, 1, 0.35F)) {
               a(var0, (SoundEvent)SoundEvents.SOUL_ESCAPE.value(), 1.0F, 1.1F);
            }

            if (a(var0, 2, 0.75F)) {
               a(var0, (SoundEvent)SoundEvents.SOUL_ESCAPE.value(), 0.8F, 1.35F);
            }
            break;
         case 2:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_HIT, 1.0F, 0.7F);
            }

            if (a(var0, 1, 0.2F)) {
               a(var0, SoundEvents.GLASS_BREAK, 1.0F, 0.75F);
               a(var0, SoundEvents.AMETHYST_BLOCK_BREAK, 0.8F, 1.2F);
            }

            if (a(var0, 2, 0.65F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.7F, 1.6F);
            }

            if (a(var0, 3, 0.95F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.5F, 1.9F);
            }
            break;
         case 3:
            int var18 = (int)(var4 * 90.0F);
            boolean var21 = var0.f_z < var18;
            var0.f_z = Math.max(var0.f_z, var18);

            for (int var24 = 0; var24 < 3; var24++) {
               int var27 = var24 * 8;
               float[] var28 = var0.f_x;
               if (a(var0, var24, var28[var27])) {
                  a(var0, SoundEvents.FIREWORK_ROCKET_LAUNCH, 0.8F, a(0.95F, 1.15F));
               }

               if (var21 && var4 > var28[var27] && var4 < var28[var27 + 1]) {
                  float var12 = c((var4 - var28[var27]) / (var28[var27 + 1] - var28[var27]));
                  float var13 = var28[var27 + 2] + (var28[var27 + 5] - var28[var27 + 2]) * var12;
                  float var14 = var28[var27 + 3] + (var28[var27 + 6] - var28[var27 + 3]) * var12;
                  float var15 = var28[var27 + 4] + (var28[var27 + 7] - var28[var27 + 4]) * var12;
                  int var16 = a(
                     var1,
                     1,
                     (byte)0,
                     1025,
                     var13,
                     var14,
                     var15,
                     a(-0.3F, 0.3F) * var2,
                     a(-0.6F, 0.0F) * var2,
                     a(-0.3F, 0.3F) * var2,
                     a(0.25F, 0.45F),
                     0.06F * var2,
                     a(var0.f_y[var24], -1, 0.5F)
                  );
                  if (var16 >= 0) {
                     f_M[var16] = 2.0F * var2;
                  }
               }

               if (a(var0, 3 + var24, var28[var27 + 1])) {
                  a(
                     var0,
                     var1,
                     64,
                     1,
                     259,
                     var28[var27 + 5],
                     var28[var27 + 6],
                     var28[var27 + 7],
                     5.6F * var2,
                     0.0F,
                     2.6F * var2,
                     2.4F,
                     1.1F,
                     1.6F,
                     0.05F,
                     0.08F,
                     var0.f_y[var24],
                     a(var0.f_y[var24], -1, 0.35F)
                  );
                  a(
                     var0,
                     var1,
                     18,
                     3,
                     257,
                     var28[var27 + 5],
                     var28[var27 + 6],
                     var28[var27 + 7],
                     3.2F * var2,
                     0.0F,
                     1.6F * var2,
                     2.0F,
                     1.2F,
                     1.8F,
                     0.05F,
                     0.09F,
                     -1,
                     var0.f_y[(var24 + 1) % 3]
                  );
                  a(var0, var24 == 1 ? SoundEvents.FIREWORK_ROCKET_LARGE_BLAST : SoundEvents.FIREWORK_ROCKET_BLAST, 0.9F, a(0.9F, 1.1F));
               }
            }

            if (a(var0, 7, 1.3F)) {
               a(var0, SoundEvents.FIREWORK_ROCKET_TWINKLE, 0.8F, 1.0F);
            }
            break;
         case 4:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.BEACON_DEACTIVATE, 0.9F, 0.5F);
               a(var0, SoundEvents.PORTAL_TRIGGER, 0.25F, 1.7F);
            }

            int var17 = (int)(Math.min(var4, 1.5F) * 60.0F);

            while (var0.f_z < var17) {
               var0.f_z++;
               float var19 = d() * 6.2831855F;
               float var22 = a(1.4F, 3.0F) * var2;
               int var25 = a(
                  var1,
                  16,
                  (byte)2,
                  131,
                  0.0F,
                  0.0F,
                  0.0F,
                  a(1.0F, 1.6F) * var2,
                  0.0F,
                  a(0.4F, 0.9F) * var2,
                  3.0F,
                  a(0.05F, 0.09F) * var2,
                  a(var6, -1, a(0.0F, 0.6F))
               );
               if (var25 >= 0) {
                  f_P[var25] = var19;
                  f_Q[var25] = var22;
                  f_R[var25] = a(-0.45F, 0.45F);
                  f_M[var25] = 1.6F * var2;
                  f_N[var25] = 0.2F * var2;
               }
            }

            if (a(var0, 1, 1.75F)) {
               a(var0, (SoundEvent)SoundEvents.GENERIC_EXPLODE.value(), 0.45F, 1.5F);
               a(var0, (SoundEvent)SoundEvents.BREEZE_WIND_CHARGE_BURST.value(), 0.9F, 0.7F);

               for (int var20 = 0; var20 < 40; var20++) {
                  float var23 = (float)(var20 * 3.141592653589793 * 2.0 / 40.0) + a(-0.1F, 0.1F);
                  float var26 = a(5.0F, 9.0F) * var2;
                  int var11 = a(
                     var1,
                     1,
                     (byte)0,
                     3,
                     0.0F,
                     var3 * 0.55F,
                     0.0F,
                     (float)Math.cos(var23) * var26,
                     a(-1.0F, 1.0F) * var2,
                     (float)Math.sin(var23) * var26,
                     a(0.45F, 0.8F),
                     a(0.05F, 0.08F) * var2,
                     a(var5, -1, a(0.2F, 0.7F))
                  );
                  if (var11 >= 0) {
                     f_N[var11] = 3.2F;
                  }
               }
            }
            break;
         case 5:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.CHERRY_LEAVES_BREAK, 1.0F, 0.8F);
               a(var0, SoundEvents.ALLAY_THROW, 0.6F, 0.7F);
            }

            if (a(var0, 1, 0.15F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.6F, 1.5F);
            }

            if (a(var0, 2, 0.35F)) {
               a(var0, SoundEvents.CHERRY_LEAVES_BREAK, 0.8F, 1.1F);
            }
            break;
         case 6:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.ILLUSIONER_MIRROR_MOVE, 0.7F, 1.2F);
               a(var0, SoundEvents.SAND_BREAK, 0.8F, 0.6F);
            }

            if (a(var0, 1, 0.55F)) {
               a(var0, SoundEvents.SUSPICIOUS_SAND_BREAK, 0.7F, 0.8F);
            }

            if (a(var0, 2, 1.0F)) {
               a(var0, SoundEvents.SUSPICIOUS_SAND_BREAK, 0.5F, 1.05F);
            }
            break;
         case 7:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.PLAYER_ATTACK_CRIT, 1.0F, 0.75F);
               a(var0, (SoundEvent)SoundEvents.GENERIC_EXPLODE.value(), 0.3F, 1.8F);
            }

            if (a(var0, 1, 0.08F)) {
               a(var0, SoundEvents.BEACON_POWER_SELECT, 0.7F, 1.3F);
            }
            break;
         case 8:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.BEACON_ACTIVATE, 0.6F, 1.5F);
            }

            if (a(var0, 1, 0.25F)) {
               a(var0, (SoundEvent)SoundEvents.ARMOR_EQUIP_ELYTRA.value(), 0.8F, 1.2F);
               a(var0, SoundEvents.AMETHYST_BLOCK_RESONATE, 0.7F, 1.2F);
            }

            if (a(var0, 2, 1.0F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.6F, 1.8F);
            }

            if (var4 > 0.55F && var4 < 1.5F && var0.f_z < Math.min(24, (int)((var4 - 0.55F) * 26.0F))) {
               var0.f_z++;
               float var7 = e();
               float var8 = var7 * a(0.3F, 1.1F) * var2;
               float var9 = var3 * 0.75F + f(var4) + a(-0.2F, 0.4F) * var2;
               int var10 = a(
                  var1,
                  14,
                  (byte)0,
                  644,
                  var0.f_t * var8,
                  var9,
                  var0.f_u * var8,
                  var0.f_t * var7 * 0.4F * var2,
                  a(0.2F, 0.8F) * var2,
                  var0.f_u * var7 * 0.4F * var2,
                  a(1.6F, 2.2F),
                  a(0.09F, 0.14F) * var2,
                  a(a(var6, -1, 0.75F), 0.95F)
               );
               if (var10 >= 0) {
                  f_M[var10] = 0.9F * var2;
                  f_N[var10] = 1.8F;
                  f_L[var10] = a(-2.0F, 2.0F);
                  f_P[var10] = a(2.0F, 3.5F);
                  f_Q[var10] = a(0.3F, 0.7F) * var2;
               }
            }
            break;
         case 9:
            d(var0, var1);
      }
   }

   private static void c(ShaderA.I_a var0, int var1) {
      float var2 = var0.f_g;
      float var3 = var0.f_f;
      int var4 = f_n;
      int var5 = f_o;
      switch (var0.f_l) {
         case 1:
            a(var0, var1, 26, 3, 33025, 1.2F, 0.4F, 1.1F, 1.4F, 2.2F, 0.05F, 0.1F, -1, var4, 1.0F);
            break;
         case 2:
            a(var0, var1, 40, 1, 3, 0.0F, var3 * 0.5F, 0.0F, 5.5F * var2, 1.0F * var2, 6.0F * var2, 1.6F, 0.6F, 1.1F, 0.05F, 0.08F, var4, var5);
            break;
         case 3:
            e(var0, var0.f_k);

            for (int var15 = 0; var15 < 60; var15++) {
               float var21 = a(-1.6F, 1.6F) * var2;
               float var26 = a(-1.6F, 1.6F) * var2;
               int var30 = a(
                  var1,
                  1,
                  (byte)0,
                  3,
                  var21,
                  var3 + a(1.0F, 4.0F) * var2,
                  var26,
                  0.4F * var2,
                  -a(9.0F, 12.0F) * var2,
                  0.0F,
                  a(0.8F, 1.4F),
                  0.04F * var2,
                  a(a(var4, -1, 0.5F), 0.8F)
               );
               if (var30 >= 0) {
                  f_O[var30] = d() * 1.2F;
                  f_P[var30] = 0.0F;
               }
            }

            for (int var16 = 0; var16 < 9; var16++) {
               float var22 = a(-1.2F, 1.2F) * var2;
               float var27 = a(-1.2F, 1.2F) * var2;
               int var31 = a(var1, 15, (byte)0, 2065, var22, 0.04F, var27, 0.0F, 0.0F, 0.0F, a(0.6F, 0.9F), a(0.15F, 0.25F) * var2, a(a(var4, -1, 0.4F), 0.8F));
               if (var31 >= 0) {
                  f_O[var31] = a(0.1F, 1.4F);
               }
            }
            break;
         case 4:
            a(var0, var1, 50, 8, 132, 0.2F, 0.7F, 2.4F, 4.0F, 0.4F, 1.0F, 1.8F, 2.5F, 0.09F, 0.15F, var4, var5, 0.4F);
            a(var0, var1, 26, 7, 132, 0.2F, 0.7F, 2.4F, 4.0F, 0.4F, 1.0F, 1.8F, 2.5F, 0.08F, 0.13F, a(var4, -8639214, 0.4F), var5, 0.4F);
            break;
         case 5:
            for (int var14 = 0; var14 < 46; var14++) {
               float var20 = d() * 6.2831855F;
               float var25 = a(1.5F, 4.0F) * var2;
               int var29 = a(
                  var1,
                  9,
                  (byte)0,
                  33281,
                  0.0F,
                  var3 * 0.6F,
                  0.0F,
                  (float)Math.cos(var20) * var25,
                  a(1.5F, 4.5F) * var2,
                  (float)Math.sin(var20) * var25,
                  a(1.8F, 2.5F),
                  a(0.07F, 0.14F) * var2,
                  a(-1, var4, a(0.0F, 0.45F))
               );
               if (var29 >= 0) {
                  f_M[var29] = 1.8F * var2;
                  f_N[var29] = 2.4F;
                  f_L[var29] = a(-3.0F, 3.0F);
                  f_P[var29] = a(1.5F, 3.0F);
                  f_Q[var29] = 0.4F * var2;
               }
            }
            break;
         case 6:
            for (int var12 = 0; var12 < 16; var12++) {
               float var18 = d() * 6.2831855F;
               float var23 = a(1.2F, 2.6F) * var2;
               int var28 = a(
                  var1,
                  17,
                  (byte)0,
                  32776,
                  0.0F,
                  var3 * a(0.4F, 0.9F),
                  0.0F,
                  (float)Math.cos(var18) * var23,
                  a(1.0F, 2.6F) * var2,
                  (float)Math.sin(var18) * var23,
                  a(1.6F, 2.3F),
                  a(0.16F, 0.26F) * var2,
                  a(-15594984, var4, 0.12F)
               );
               if (var28 >= 0) {
                  f_M[var28] = -0.8F * var2;
                  f_P[var28] = 3.0F;
                  f_Q[var28] = a(10.0F, 16.0F);
                  f_K[var28] = 0.0F;
               }
            }

            for (int var13 = 0; var13 < 10; var13++) {
               float var19 = d() * 6.2831855F;
               int var24 = a(
                  var1,
                  28,
                  (byte)3,
                  2176,
                  (float)Math.cos(var19) * 0.5F * var2,
                  a(0.0F, 0.5F) * var2,
                  (float)Math.sin(var19) * 0.5F * var2,
                  0.0F,
                  0.2F * var2,
                  0.0F,
                  a(1.8F, 2.4F),
                  a(0.35F, 0.55F) * var2,
                  a(a(var5, -15003600, 0.35F), 0.35F)
               );
               if (var24 >= 0) {
                  f_P[var24] = 1.0F;
                  f_Q[var24] = 0.3F * var2;
               }
            }

            a(var0, var1, 14, 5, 257, 0.6F, 0.4F, 1.0F, 1.2F, 1.8F, 0.06F, 0.1F, var4, var5, 0.6F);
            break;
         case 7:
            a(var0, var1, 80, 6, 132, 0.15F, 0.6F, 2.6F, 4.4F, 0.4F, 1.1F, 1.9F, 2.5F, 0.07F, 0.11F, var4, var5, 0.45F);
            a(var0, var1, 14, 3, 257, 0.6F, 0.3F, 0.8F, 1.0F, 1.8F, 0.04F, 0.08F, -1, var5, 0.8F);
            break;
         case 8:
            for (int var11 = 0; var11 < 80; var11++) {
               float var17 = d() * 6.2831855F;
               float var8 = a(0.5F, 3.0F) * var2;
               int var9 = a(
                  var1,
                  11,
                  (byte)0,
                  516,
                  0.0F,
                  var3 * 0.7F,
                  0.0F,
                  (float)Math.cos(var17) * var8,
                  a(4.0F, 8.0F) * var2,
                  (float)Math.sin(var17) * var8,
                  a(2.0F, 2.6F),
                  a(0.05F, 0.08F) * var2,
                  b(var4, var5)
               );
               if (var9 >= 0) {
                  f_M[var9] = 7.0F * var2;
                  f_N[var9] = 2.2F;
                  f_L[var9] = a(-9.0F, 9.0F);
                  f_P[var9] = a(2.0F, 4.0F);
                  f_Q[var9] = 0.4F * var2;
               }
            }

            a(var0, var1, 40, 1, 259, 0.0F, var3 + 1.5F * var2, 0.0F, 4.5F * var2, 0.0F, 2.0F * var2, 2.4F, 1.0F, 1.5F, 0.05F, 0.08F, var4, var5);
            break;
         case 9:
            a(var0, var1, 44, 10, 32768, 0.55F, 0.8F, 2.0F, 1.4F, 2.4F, 0.05F, 0.13F, a(a(var4, -1, 0.5F), 0.85F), a(var5, 0.85F), 0.9F);
            a(var0, var1, 16, 0, 257, 0.7F, 0.3F, 0.7F, 1.4F, 2.2F, 0.06F, 0.1F, var4, var5, 0.6F);
            break;
         case 10:
            a(var0, var1, 34, 0, 257, 0.9F, 0.25F, 0.8F, 1.8F, 2.6F, 0.05F, 0.09F, a(-11654, var4, 0.2F), -15253, 0.9F);
            a(var0, var1, 18, 3, 33025, 0.6F, 0.3F, 0.9F, 1.2F, 2.0F, 0.04F, 0.08F, -1, a(var4, -1, 0.4F), 0.6F);

            for (int var10 = 0; var10 < 3; var10++) {
               int var7 = a(var1, 15, (byte)0, 2065, 0.0F, 0.04F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2F, 0.25F * var2, a(a(var5, -1, 0.3F), 0.75F));
               if (var7 >= 0) {
                  f_O[var7] = 0.3F * var10;
               }
            }
            break;
         case 11:
         default:
            a(var0, var1, 8, 0, 129, 0.0F, var3 * 0.6F, 0.0F, 0.9F * var2, 0.2F * var2, 0.0F, 2.5F, 1.8F, 2.4F, 0.3F, 0.45F, a(var4, 0.3F), a(var5, 0.3F));
            a(var0, var1, 34, 2, 33025, 0.0F, var3 * 0.6F, 0.0F, 3.4F * var2, 1.0F * var2, 1.2F * var2, 2.0F, 1.4F, 2.0F, 0.07F, 0.13F, -1, var4);
            a(var0, var1, 20, 3, 257, 0.0F, var3 * 0.6F, 0.0F, 2.2F * var2, 1.5F * var2, 0.8F * var2, 1.6F, 1.6F, 2.2F, 0.05F, 0.1F, var5, -1);
            int var6 = a(
               var1, 16, (byte)0, 3, 0.0F, var3, 0.0F, var0.f_t * 6.0F * var2, 7.0F * var2, var0.f_u * 6.0F * var2, 0.9F, 0.14F * var2, a(var4, -1, 0.5F)
            );
            if (var6 >= 0) {
               f_M[var6] = 3.0F * var2;
            }
            break;
         case 12:
            a(var0, var1, 12, 0, 641, 1.0F, 0.15F, 0.45F, 2.0F, 2.8F, 0.14F, 0.24F, a(var4, -1, 0.25F), a(var5, -1, 0.25F), 0.8F);
            a(var0, var1, 24, 3, 33025, 0.9F, 0.3F, 0.9F, 1.2F, 2.2F, 0.05F, 0.1F, a(var4, -1, 0.4F), a(var5, -1, 0.4F), 1.0F);
            a(var0, var1, 10, 27, 640, 0.8F, 0.3F, 0.6F, 1.8F, 2.4F, 0.08F, 0.12F, -1, a(var5, -1, 0.6F), 0.6F);
            break;
         case 13:
            a(var0, var1, 44, 1, 3, 0.0F, var3 * 0.5F, 0.0F, 5.0F * var2, 1.4F * var2, 5.0F * var2, 1.6F, 0.6F, 1.2F, 0.05F, 0.08F, var4, var5);
            a(var0, var1, 34, 3, 33025, 1.0F, 0.3F, 1.0F, 1.4F, 2.6F, 0.05F, 0.11F, var5, a(var5, -1, 0.6F), 1.0F);
            a(var0, var1, 8, 0, 641, 1.0F, 0.15F, 0.45F, 2.0F, 2.8F, 0.16F, 0.26F, var4, a(var4, var5, 0.5F), 0.7F);
      }
   }

   private static int b(int var0, int var1) {
      float var2 = d();
      return var2 < 0.3F ? var0 : (var2 < 0.6F ? var1 : (var2 < 0.8F ? -1 : a(var0, var1, 0.5F)));
   }

   private static void d(ShaderA.I_a var0, int var1) {
      switch (var0.f_l) {
         case 1:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.BEACON_POWER_SELECT, 0.6F, 1.4F);
               a(var0, SoundEvents.AMETHYST_BLOCK_RESONATE, 0.8F, 0.9F);
            }
            break;
         case 2:
            if (a(var0, 0, 0.0F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_BIT.value(), 0.8F, 0.8F);
            }

            if (a(var0, 1, 0.12F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_BIT.value(), 0.8F, 1.0F);
            }

            if (a(var0, 2, 0.24F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_BIT.value(), 0.8F, 1.335F);
            }

            if (a(var0, 3, 0.36F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_BIT.value(), 0.8F, 1.6F);
            }
            break;
         case 3:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.25F, 1.7F);
            }
            break;
         case 4:
         case 7:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.CHERRY_LEAVES_BREAK, 1.0F, var0.f_l == 4 ? 0.7F : 1.0F);
               a(var0, SoundEvents.ALLAY_THROW, 0.5F, 0.8F);
            }
            break;
         case 5:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.POWDER_SNOW_BREAK, 1.0F, 0.8F);
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.7F, 1.7F);
            }
            break;
         case 6:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.BAT_TAKEOFF, 0.8F, 0.9F);
               a(var0, SoundEvents.WITCH_CELEBRATE, 0.4F, 1.2F);
            }

            if (a(var0, 1, 0.2F)) {
               a(var0, SoundEvents.BAT_TAKEOFF, 0.6F, 1.2F);
            }
            break;
         case 8:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.FIREWORK_ROCKET_BLAST, 0.9F, 1.0F);
            }

            if (a(var0, 1, 0.5F)) {
               a(var0, SoundEvents.FIREWORK_ROCKET_TWINKLE, 0.7F, 1.1F);
            }
            break;
         case 9:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, 1.0F, 1.0F);
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.5F, 0.8F);
            }
            break;
         case 10:
            if (a(var0, 0, 0.0F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 0.7F, 1.0F);
            }

            if (a(var0, 1, 0.14F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 0.6F, 1.26F);
            }

            if (a(var0, 2, 0.28F)) {
               a(var0, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 0.5F, 1.5F);
            }
            break;
         case 11:
         default:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.9F, 1.5F);
               a(var0, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.4F, 0.7F);
            }

            if (a(var0, 1, 0.3F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.7F, 1.9F);
            }
            break;
         case 12:
         case 13:
            if (a(var0, 0, 0.0F)) {
               a(var0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.8F, 1.4F);
               a(var0, SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM, 0.5F, 1.3F);
            }
      }
   }

   private static void e(ShaderA.I_a var0, int var1) {
      int var2 = f_aQ;
      f_aQ = var1 | 1;
      float var3 = var0.f_g;
      float var4 = var0.f_f + 16.0F * var3;
      float var5 = a(-2.2F, 2.2F);
      float var6 = a(-2.2F, 2.2F);
      int var7 = c();
      int var8 = c();
      float[] var9 = var0.f_v;

      for (int var10 = 0; var10 < 48; var10++) {
         float var11 = (float)Math.pow(1.0F - var10 / 47.0F, 1.7);
         float var12 = var4 * var11;
         float var13 = var12 / var3;
         float var14 = a(var13 / 1.6F);
         var9[var10 * 3] = (var5 * var11 + var14 * b(var7, var13)) * var3;
         var9[var10 * 3 + 1] = var12 + 0.02F;
         var9[var10 * 3 + 2] = (var6 * var11 + var14 * b(var8, var13)) * var3;
      }

      for (int var21 = 0; var21 < 5; var21++) {
         int var22 = 40 - var21 * 5 - (int)(d() * 3.0F);
         float var23 = var21 * 2.4F + d() * 1.6F;
         float var24 = a(0.9F, 2.3F) * var3 * (0.7F + 0.12F * var21);
         float var25 = var24 * a(0.5F, 1.1F);
         float var15 = (float)Math.cos(var23);
         float var16 = (float)Math.sin(var23);

         for (int var17 = 0; var17 < 12; var17++) {
            int var18 = (var21 * 12 + var17) * 3;
            float var19 = var17 / 11.0F;
            float var20 = var17 == 0 ? 0.0F : 0.11F * var3;
            var0.f_w[var18] = var9[var22 * 3] + var15 * var19 * var24 + a(-var20, var20);
            var0.f_w[var18 + 1] = Math.max(0.05F, var9[var22 * 3 + 1] - var19 * var25 + a(-var20, var20) * 0.6F);
            var0.f_w[var18 + 2] = var9[var22 * 3 + 2] + var16 * var19 * var24 + a(-var20, var20);
         }
      }

      f_aQ = var2;
   }

   private static float b(int var0, float var1) {
      return c(var0, var1 * 0.45F) * 0.85F + c(var0 + 91, var1 * 1.5F) * 0.3F + c(var0 + 173, var1 * 4.6F) * 0.11F;
   }

   private static float c(int var0, float var1) {
      int var2 = (int)Math.floor(var1);
      float var3 = var1 - var2;
      return (FxTextureRenderer.a(var0 * 31 + var2) * (1.0F - var3) + FxTextureRenderer.a(var0 * 31 + var2 + 1) * var3) * 2.0F - 1.0F;
   }

   private static void f(ShaderA.I_a var0, int var1) {
      float var2 = var0.f_g;
      float var3 = var0.f_f;
      float var4 = var3 / 16.0F;
      float var5 = var3 * 0.62F;
      float[] var6 = new float[153];
      float[] var7 = new float[153];

      for (int var8 = 0; var8 <= 16; var8++) {
         for (int var9 = 0; var9 <= 8; var9++) {
            boolean var10 = var9 > 0 && var9 < 8 && var8 > 0 && var8 < 16 && a(var9 - 1, var8 - 1) && a(var9, var8 - 1) && a(var9 - 1, var8) && a(var9, var8);
            var6[var8 * 9 + var9] = (var9 - 4 + (var10 ? a(-0.42F, 0.42F) : 0.0F)) * var4;
            var7[var8 * 9 + var9] = var3 - (var8 + (var10 ? a(-0.42F, 0.42F) : 0.0F)) * var4;
         }
      }

      for (int var14 = 0; var14 < 16; var14++) {
         for (int var15 = 0; var15 < 8; var15++) {
            if (a(var15, var14)) {
               int var16 = var14 * 9 + var15;
               int var11 = var16 + 1;
               int var12 = var16 + 9;
               int var13 = var16 + 10;
               if (d() < 0.5F) {
                  a(var0, var1, var6, var7, var16, var11, var13, var5);
                  a(var0, var1, var6, var7, var16, var13, var12, var5);
               } else {
                  a(var0, var1, var6, var7, var16, var11, var12, var5);
                  a(var0, var1, var6, var7, var11, var13, var12, var5);
               }
            }
         }
      }
   }

   private static void a(ShaderA.I_a var0, int var1, float[] var2, float[] var3, int var4, int var5, int var6, float var7) {
      float var8 = var0.f_g;
      float var9 = (var2[var4] + var2[var5] + var2[var6]) / 3.0F;
      float var10 = (var3[var4] + var3[var5] + var3[var6]) / 3.0F;
      float var11 = (float)Math.sqrt(var9 * var9 + (var10 - var7) * (var10 - var7)) + 0.05F * var8;
      float var12 = var11 / var0.f_f;
      float var13 = a(3.2F, 7.5F) * var8 / (0.55F + var12);
      float var14 = a(-3.4F, 3.4F) * var8;
      int var15 = a(
         var1,
         12,
         (byte)0,
         69664,
         var0.f_t * var9,
         var10,
         var0.f_u * var9,
         var0.f_t * (var9 / var11) * var13 - var0.f_u * var14,
         (var10 - var7) / var11 * var13 * 0.55F + a(0.8F, 3.4F) * var8,
         var0.f_u * (var9 / var11) * var13 + var0.f_t * var14,
         a(1.25F, 1.9F),
         1.0F,
         a(a(f_n, f_o, a(1.0F - var10 / var0.f_f + a(-0.15F, 0.15F))), -1, a(0.15F, 0.5F))
      );
      if (var15 >= 0) {
         int var16 = var15 * 6;
         f_X[var16] = var2[var4] - var9;
         f_X[var16 + 1] = var3[var4] - var10;
         f_X[var16 + 2] = var2[var5] - var9;
         f_X[var16 + 3] = var3[var5] - var10;
         f_X[var16 + 4] = var2[var6] - var9;
         f_X[var16 + 5] = var3[var6] - var10;
         f_K[var15] = 0.0F;
         f_O[var15] = 0.2F + var12 * 0.07F;
         f_M[var15] = a(5.0F, 8.0F) * var8;
         f_N[var15] = 3.4F;
         f_L[var15] = a(3.0F, 10.0F) * e();
         f_P[var15] = 0.015F;
         f_Q[var15] = d() * 6.2831855F;
         f_R[var15] = a(-0.7F, 0.7F);
      }
   }

   private static float f(float var0) {
      return e((var0 - 0.5F) / 2.4F) * 2.4F;
   }

   private static void a(int var0) {
      f_w[f_V[var0]].f_q--;
      int var1 = --f_Y;
      if (var0 != var1) {
         f_y[var0] = f_y[var1];
         f_z[var0] = f_z[var1];
         f_A[var0] = f_A[var1];
         f_B[var0] = f_B[var1];
         f_C[var0] = f_C[var1];
         f_D[var0] = f_D[var1];
         f_E[var0] = f_E[var1];
         f_F[var0] = f_F[var1];
         f_G[var0] = f_G[var1];
         f_H[var0] = f_H[var1];
         f_I[var0] = f_I[var1];
         f_J[var0] = f_J[var1];
         f_K[var0] = f_K[var1];
         f_L[var0] = f_L[var1];
         f_M[var0] = f_M[var1];
         f_N[var0] = f_N[var1];
         f_O[var0] = f_O[var1];
         f_P[var0] = f_P[var1];
         f_Q[var0] = f_Q[var1];
         f_R[var0] = f_R[var1];
         f_S[var0] = f_S[var1];
         f_T[var0] = f_T[var1];
         f_U[var0] = f_U[var1];
         f_V[var0] = f_V[var1];
         f_W[var0] = f_W[var1];
         System.arraycopy(f_X, var1 * 6, f_X, var0 * 6, 6);
      }
   }

   private static void g(float var0) {
      for (int var1 = f_Y - 1; var1 >= 0; var1--) {
         ShaderA.I_a var2 = f_w[f_V[var1]];
         if (!var2.f_a) {
            a(var1);
         } else {
            float var3 = var0 / var2.f_h;
            if (f_O[var1] > 0.0F) {
               f_O[var1] = f_O[var1] - var3;
               if (f_O[var1] > 0.0F) {
                  continue;
               }

               var3 = -f_O[var1];
               f_O[var1] = 0.0F;
            }

            f_H[var1] = f_H[var1] + var3;
            if (f_H[var1] >= f_I[var1]) {
               a(var1);
            } else {
               f_B[var1] = f_y[var1];
               f_C[var1] = f_z[var1];
               f_D[var1] = f_A[var1];
               switch (f_W[var1]) {
                  case 1:
                     f_P[var1] = f_P[var1] + f_E[var1] * var3;
                     f_E[var1] = f_E[var1] + f_M[var1] * var3 * Math.signum(f_E[var1]);
                     f_Q[var1] = Math.max(0.02F, f_Q[var1] + f_G[var1] * var3);
                     f_F[var1] = f_F[var1] + f_N[var1] * var3;
                     f_z[var1] = f_z[var1] + f_F[var1] * var3;
                     f_y[var1] = (float)Math.cos(f_P[var1]) * f_Q[var1];
                     f_A[var1] = (float)Math.sin(f_P[var1]) * f_Q[var1];
                     break;
                  case 2:
                     f_G[var1] = f_G[var1] + f_M[var1] * var3;
                     float var7 = f_Q[var1];
                     var7 -= f_G[var1] * var3 * (1.0F + 0.9F * var2.f_g / (var7 + 0.3F * var2.f_g));
                     f_P[var1] = f_P[var1] + f_E[var1] * var3 / (Math.max(var7, 0.05F) + 0.25F * var2.f_g);
                     f_Q[var1] = var7;
                     float var10 = var2.f_f * 0.55F;
                     if (var7 <= f_N[var1] || var2.f_j > 1.8F) {
                        a(var1);
                        continue;
                     }

                     f_y[var1] = (float)Math.cos(f_P[var1]) * var7;
                     f_A[var1] = (float)Math.sin(f_P[var1]) * var7;
                     f_z[var1] = var10 + f_R[var1] * var7;
                     break;
                  case 3:
                     float var6 = f_H[var1];
                     f_z[var1] = f_z[var1] + f_F[var1] * var3;
                     f_y[var1] = f_y[var1] + ((float)Math.sin(var6 * f_P[var1] + var1) * f_Q[var1] + f_E[var1]) * var3;
                     f_A[var1] = f_A[var1] + ((float)Math.cos(var6 * f_P[var1] * 0.83F + var1 * 1.3F) * f_Q[var1] + f_G[var1]) * var3;
                     break;
                  default:
                     f_F[var1] = f_F[var1] - f_M[var1] * var3;
                     float var4 = 1.0F / (1.0F + f_N[var1] * var3);
                     f_E[var1] = f_E[var1] * var4;
                     f_F[var1] = f_F[var1] * var4;
                     f_G[var1] = f_G[var1] * var4;
                     f_y[var1] = f_y[var1] + f_E[var1] * var3;
                     f_z[var1] = f_z[var1] + f_F[var1] * var3;
                     f_A[var1] = f_A[var1] + f_G[var1] * var3;
                     if ((f_U[var1] & 512) != 0) {
                        float var5 = f_H[var1];
                        f_y[var1] = f_y[var1] + (float)Math.sin(var5 * f_P[var1] + var1) * f_Q[var1] * var3 * -var2.f_u;
                        f_A[var1] = f_A[var1] + (float)Math.sin(var5 * f_P[var1] + var1) * f_Q[var1] * var3 * var2.f_t;
                     }

                     if ((f_U[var1] & 32) != 0) {
                        float var9 = f_P[var1];
                        if (f_z[var1] < var9 && f_F[var1] < 0.0F) {
                           f_z[var1] = var9;
                           f_F[var1] = -f_F[var1] * 0.38F;
                           f_E[var1] = f_E[var1] * 0.6F;
                           f_G[var1] = f_G[var1] * 0.6F;
                           f_L[var1] = f_L[var1] * 0.5F;
                        }
                     }
               }

               f_K[var1] = f_K[var1] + f_L[var1] * var3;
            }
         }
      }
   }

   private static float b(float var0, float var1) {
      return f_bt == -1.0F / 0.0F ? 1.0F : b((var0 - f_bt) / var1);
   }

   private static void a(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, boolean var11
   ) {
      float var12 = var3 * 0.78F;
      float var13 = Math.min(0.1F, 0.018F + var3 * 0.045F);
      float var14 = (FxSpriteRenderer.f_d[0] + FxSpriteRenderer.f_d[2]) * 0.5F;
      float var15 = (FxSpriteRenderer.f_d[1] + FxSpriteRenderer.f_d[3]) * 0.5F;
      int var16 = var3 > 1.0F ? 96 : 56;
      float var17 = (var10 >>> 24) / 255.0F;

      for (int var18 = 0; var18 < var16; var18++) {
         float var19 = var18 * 6.2831855F / var16;
         float var20 = (var18 + 1) * 6.2831855F / var16;
         float var21 = (float)Math.cos(var19);
         float var22 = (float)Math.sin(var19);
         float var23 = (float)Math.cos(var20);
         float var24 = (float)Math.sin(var20);
         float var25 = var4 * var21 + var7 * var22;
         float var26 = var5 * var21 + var8 * var22;
         float var27 = var6 * var21 + var9 * var22;
         float var28 = var4 * var23 + var7 * var24;
         float var29 = var5 * var23 + var8 * var24;
         float var30 = var6 * var23 + var9 * var24;

         for (int var31 = 0; var31 + 1 < f_bu.length; var31++) {
            float var32 = Math.max(0.0F, var12 + f_bu[var31] * var13);
            float var33 = Math.max(0.0F, var12 + f_bu[var31 + 1] * var13);
            float var34 = var11 ? b(var1 + var26 * var12, 0.5F) : 1.0F;
            float var35 = var11 ? b(var1 + var29 * var12, 0.5F) : 1.0F;
            FxTextureRenderer.a(
               var0 + var25 * var32,
               var1 + var26 * var32,
               var2 + var27 * var32,
               var14,
               var15,
               FxTextureRenderer.a(var10, var17 * f_bv[var31] * var34),
               var0 + var25 * var33,
               var1 + var26 * var33,
               var2 + var27 * var33,
               var14,
               var15,
               FxTextureRenderer.a(var10, var17 * f_bv[var31 + 1] * var34),
               var0 + var28 * var33,
               var1 + var29 * var33,
               var2 + var30 * var33,
               var14,
               var15,
               FxTextureRenderer.a(var10, var17 * f_bv[var31 + 1] * var35),
               var0 + var28 * var32,
               var1 + var29 * var32,
               var2 + var30 * var32,
               var14,
               var15,
               FxTextureRenderer.a(var10, var17 * f_bv[var31] * var35)
            );
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float[] var5, int var6) {
      if (var6 >>> 24 >= 2 && !(var3 <= 0.0F)) {
         if (var5 == FxSpriteRenderer.f_g) {
            a(var0, var1, var2, var3, f_aS, f_aT, f_aU, f_aV, f_aW, f_aX, var6, true);
         } else if (var5 == FxSpriteRenderer.f_c && var3 > 0.5F && f_bt != -1.0F / 0.0F && var1 - var3 < f_bt + 0.4F) {
            byte var18 = 14;

            for (int var19 = 0; var19 < var18; var19++) {
               float var20 = 1.0F - 2.0F * var19 / var18;
               float var21 = 1.0F - 2.0F * (var19 + 1) / var18;
               float var22 = var5[1] + (var5[3] - var5[1]) * var19 / var18;
               float var23 = var5[1] + (var5[3] - var5[1]) * (var19 + 1) / var18;
               float var24 = var3 * var20;
               float var25 = var3 * var21;
               float var15 = Math.min(1.6F, var3 * 0.6F);
               int var16 = a(var6, b(var1 + f_aW * var24, var15));
               int var17 = a(var6, b(var1 + f_aW * var25, var15));
               FxTextureRenderer.a(
                  var0 - f_aS * var3 + f_aV * var24,
                  var1 + f_aW * var24,
                  var2 - f_aU * var3 + f_aX * var24,
                  var5[0],
                  var22,
                  var16,
                  var0 - f_aS * var3 + f_aV * var25,
                  var1 + f_aW * var25,
                  var2 - f_aU * var3 + f_aX * var25,
                  var5[0],
                  var23,
                  var17,
                  var0 + f_aS * var3 + f_aV * var25,
                  var1 + f_aW * var25,
                  var2 + f_aU * var3 + f_aX * var25,
                  var5[2],
                  var23,
                  var17,
                  var0 + f_aS * var3 + f_aV * var24,
                  var1 + f_aW * var24,
                  var2 + f_aU * var3 + f_aX * var24,
                  var5[2],
                  var22,
                  var16
               );
            }
         } else {
            float var7 = (float)Math.cos(var4);
            float var8 = (float)Math.sin(var4);
            float var9 = f_aS * var7 + f_aV * var8;
            float var10 = f_aT * var7 + f_aW * var8;
            float var11 = f_aU * var7 + f_aX * var8;
            float var12 = -f_aS * var8 + f_aV * var7;
            float var13 = -f_aT * var8 + f_aW * var7;
            float var14 = -f_aU * var8 + f_aX * var7;
            FxTextureRenderer.a(var0, var1, var2, var9, var10, var11, var12, var13, var14, var3, var3, var5[0], var5[1], var5[2], var5[3], var6);
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5, float[] var6, int var7, boolean var8) {
      if (var7 >>> 24 >= 2 && !(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         float var9 = (float)Math.cos(var5);
         float var10 = (float)Math.sin(var5);
         float var11 = f_aY * var9;
         float var12 = var10;
         float var13 = f_aZ * var9;
         float var14 = -f_aY * var10;
         float var15 = var9;
         float var16 = -f_aZ * var10;
         FxTextureRenderer.a(
            var0, var1, var2, var11, var12, var13, var14, var15, var16, var3, var4, var8 ? var6[2] : var6[0], var6[1], var8 ? var6[0] : var6[2], var6[3], var7
         );
      }
   }

   private static void b(float var0, float var1, float var2, float var3, float var4, float[] var5, int var6) {
      if (var6 >>> 24 >= 2 && !(var3 <= 0.0F)) {
         if (var5 == FxSpriteRenderer.f_g) {
            a(var0, var1, var2, var3, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, var6, false);
         } else {
            float var7 = (float)Math.cos(var4);
            float var8 = (float)Math.sin(var4);
            FxTextureRenderer.a(var0, var1, var2, var7, 0.0F, var8, -var8, 0.0F, var7, var3, var3, var5[0], var5[1], var5[2], var5[3], var6);
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float[] var7, boolean var8, int var9, int var10) {
      if ((var9 | var10) >>> 24 >= 2 && !(var6 <= 0.0F)) {
         float var11 = var3 - var0;
         float var12 = var4 - var1;
         float var13 = var5 - var2;
         float var14 = (var0 + var3) * 0.5F;
         float var15 = (var1 + var4) * 0.5F;
         float var16 = (var2 + var5) * 0.5F;
         float var17 = -(var12 * var16 - var13 * var15);
         float var18 = -(var13 * var14 - var11 * var16);
         float var19 = -(var11 * var15 - var12 * var14);
         float var20 = (float)Math.sqrt(var17 * var17 + var18 * var18 + var19 * var19);
         if (!(var20 < 1.0E-6F)) {
            var17 = var17 / var20 * var6;
            var18 = var18 / var20 * var6;
            var19 = var19 / var20 * var6;
            float var21 = var7[0];
            float var22 = var7[2];
            if (var8) {
               var21 = var22 = (var7[0] + var7[2]) * 0.5F;
            }

            FxTextureRenderer.a(
               var0 + var17,
               var1 + var18,
               var2 + var19,
               var21,
               var7[1],
               var9,
               var0 - var17,
               var1 - var18,
               var2 - var19,
               var21,
               var7[3],
               var9,
               var3 - var17,
               var4 - var18,
               var5 - var19,
               var22,
               var7[3],
               var10,
               var3 + var17,
               var4 + var18,
               var5 + var19,
               var22,
               var7[1],
               var10
            );
         }
      }
   }

   private static void a(float[] var0, int var1, int var2, float var3, float var4, float[] var5, boolean var6, int var7, int var8) {
      float var9 = var6 ? (var5[0] + var5[2]) * 0.5F : var5[0] + (var5[2] - var5[0]) * 0.3F;
      float var10 = var6 ? var9 : var5[0] + (var5[2] - var5[0]) * 0.7F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      float var16 = 0.0F;
      int var17 = 0;

      for (int var18 = 0; var18 < var2; var18++) {
         int var19 = (var1 + var18) * 3;
         int var20 = (var1 + Math.max(0, var18 - 1)) * 3;
         int var21 = (var1 + Math.min(var2 - 1, var18 + 1)) * 3;
         float var22 = f_ba + var0[var19];
         float var23 = f_bb + var0[var19 + 1];
         float var24 = f_bc + var0[var19 + 2];
         if (var6) {
            var20 = var1 * 3;
            var21 = (var1 + var2 - 1) * 3;
         }

         float var25 = var0[var21] - var0[var20];
         float var26 = var0[var21 + 1] - var0[var20 + 1];
         float var27 = var0[var21 + 2] - var0[var20 + 2];
         float var28 = -(var26 * var24 - var27 * var23);
         float var29 = -(var27 * var22 - var25 * var24);
         float var30 = -(var25 * var23 - var26 * var22);
         float var31 = (float)Math.sqrt(var28 * var28 + var29 * var29 + var30 * var30);
         float var32 = var18 / (var2 - 1.0F);
         float var33 = (var3 + (var4 - var3) * var32) / Math.max(var31, 1.0E-6F);
         var28 *= var33;
         var29 *= var33;
         var30 *= var33;
         if (var18 > 1 && var28 * var14 + var29 * var15 + var30 * var16 < 0.0F) {
            var28 = -var28;
            var29 = -var29;
            var30 = -var30;
         }

         int var34 = a(
            a(var7 | 0xFF000000, var8 | 0xFF000000, var32),
            ((var7 >>> 24) + ((var8 >>> 24) - (var7 >>> 24)) * var32) / 255.0F * (var6 ? Math.min(1.0F, (1.0F - var32) * 10.0F) : 1.0F)
         );
         if (var18 > 0) {
            FxTextureRenderer.a(
               var11 + var14,
               var12 + var15,
               var13 + var16,
               var9,
               var5[1],
               var17,
               var11 - var14,
               var12 - var15,
               var13 - var16,
               var9,
               var5[3],
               var17,
               var22 - var28,
               var23 - var29,
               var24 - var30,
               var10,
               var5[3],
               var34,
               var22 + var28,
               var23 + var29,
               var24 + var30,
               var10,
               var5[1],
               var34
            );
         }

         var11 = var22;
         var12 = var23;
         var13 = var24;
         var14 = var28;
         var15 = var29;
         var16 = var30;
         var17 = var34;
      }
   }

   private static void a(ShaderA.I_a var0, float var1) {
      float var2 = var0.f_g;
      float var3 = (float)Math.exp(-var1 * 6.5F);
      float var4 = c(var1 / 0.22F);
      if (!(var3 < 0.03F)) {
         for (int var5 = 0; var5 < 7; var5++) {
            int var6 = var0.f_k * 13 + var5 * 57 + (int)(var1 * 22.0F) * 7;
            float var7 = var5 * 0.8976F + FxTextureRenderer.a(var0.f_k + var5) * 0.8F;
            float var8 = (0.8F + 1.5F * FxTextureRenderer.a(var0.f_k + var5 * 3 + 1)) * var2 * var4;
            float var9 = (float)Math.cos(var7);
            float var10 = (float)Math.sin(var7);

            for (int var11 = 0; var11 < 9; var11++) {
               float var12 = var11 / 8.0F;
               float var13 = var11 == 0 ? 0.0F : (FxTextureRenderer.a(var6 + var11) - 0.5F) * 0.34F * var2 * var4;
               f_bw[var11 * 3] = var9 * var12 * var8 - var10 * var13;
               f_bw[var11 * 3 + 1] = 0.05F;
               f_bw[var11 * 3 + 2] = var10 * var12 * var8 + var9 * var13;
            }

            a(f_bw, 0, 9, 0.1F * var2, 0.03F * var2, FxSpriteRenderer.f_c, true, a(f_n, 0.5F * var3), a(f_n, 0.0F));
            a(f_bw, 0, 9, 0.02F * var2, 0.006F * var2, FxSpriteRenderer.f_w, false, a(-1, var3), a(a(-1, f_n, 0.5F), 0.3F * var3));
         }
      }
   }

   private static void a(ShaderA.I_a var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = var0.f_f;
      a(f_ba + var1, f_bb + var2 + var8 * 0.5F * var5, f_bc + var3, var8 * 0.25F * var4, var8 * 0.5F * var5, var6, FxSpriteRenderer.f_V, var7, false);
   }

   private static void a(ShaderA.I_a var0, boolean var1) {
      float var2 = var0.f_j;
      float var3 = var0.f_g;
      float var4 = var0.f_f;
      int var5 = f_n;
      int var6 = f_o;
      f_bt = f_bb + 0.02F;
      switch (var0.f_b) {
         case 0:
            float var28;
            if (var2 < 0.05F) {
               var28 = 1.0F;
            } else if (var2 < 0.09F) {
               var28 = 0.15F;
            } else if (var2 < 0.4F) {
               var28 = (float)Math.exp(-(var2 - 0.09F) * 6.0F);
            } else if (var2 >= 0.42F && var2 < 0.7F) {
               var28 = 0.85F * (float)Math.exp(-(var2 - 0.42F) * 9.0F);
            } else {
               var28 = 0.0F;
            }

            if (var1) {
               if (var28 > 0.01F) {
                  float var35 = 0.45F + 0.55F * var28;
                  a(var0.f_v, 0, 48, 0.95F * var3, 0.6F * var3, FxSpriteRenderer.f_c, true, a(var5, 0.2F * var28), a(var5, 0.26F * var28));
                  a(
                     var0.f_v,
                     0,
                     48,
                     0.26F * var3 * var35,
                     0.17F * var3 * var35,
                     FxSpriteRenderer.f_c,
                     true,
                     a(a(var5, -1, 0.25F), 0.6F * var28),
                     a(a(var5, -1, 0.35F), 0.75F * var28)
                  );
                  a(var0.f_v, 0, 48, 0.075F * var3 * var35, 0.045F * var3 * var35, FxSpriteRenderer.f_w, false, a(-1, var28), a(-1, var28));

                  for (int var43 = 0; var43 < 5; var43++) {
                     a(
                        var0.f_w,
                        var43 * 12,
                        12,
                        0.15F * var3 * var35,
                        0.03F * var3,
                        FxSpriteRenderer.f_c,
                        true,
                        a(a(var5, var6, var43 * 0.25F), 0.5F * var28),
                        a(var6, 0.0F)
                     );
                     a(
                        var0.f_w,
                        var43 * 12,
                        12,
                        0.032F * var3 * var35,
                        0.006F * var3,
                        FxSpriteRenderer.f_w,
                        false,
                        a(-1, 0.95F * var28),
                        a(a(-1, var6, 0.5F), 0.15F * var28)
                     );
                  }
               }

               a(var0, var2);
               float var36 = (float)Math.exp(-var2 * 5.0F);
               a(f_ba, f_bb + var4 * 0.5F, f_bc, 3.6F * var3, 0.0F, FxSpriteRenderer.f_c, a(a(var5, -1, 0.4F), 0.55F * var36));
               float var44 = var2 / 0.75F;
               if (var44 < 1.0F) {
                  b(f_ba, f_bb + 0.04F, f_bc, (0.4F + 3.2F * c(var44)) * var3, var2, FxSpriteRenderer.f_g, a(a(var5, -1, 0.25F), 0.9F * (1.0F - var44) * (1.0F - var44)));
                  b(f_ba, f_bb + 0.05F, f_bc, (0.3F + 1.7F * c(var44)) * var3, -var2, FxSpriteRenderer.f_g, a(a(var5, -1, 0.6F), 0.5F * (1.0F - var44) * (1.0F - var44)));
               }

               b(f_ba, f_bb + 0.03F, f_bc, 1.7F * var3, 0.0F, FxSpriteRenderer.f_c, a(var6, 0.5F * (float)Math.exp(-var2 * 2.2F)));
            } else {
               float var37 = 1.0F - b((var2 - 1.2F) / 0.8F);
               b(f_ba, f_bb + 0.02F, f_bc, 1.1F * var3, 0.0F, FxSpriteRenderer.f_c, a(-16777216, 0.5F * var37 * b(var2 / 0.15F)));
            }
            break;
         case 1:
            float var27 = e((var2 - 0.15F) / 2.3F) * 3.2F * var3;
            float var34 = b(var2 / 0.35F);
            float var42 = 1.0F - b((var2 - 1.4F) / 1.3F);
            float var48 = var34 * var42;
            float var53 = var27 / (3.2F * var3);
            float var59 = (float)Math.sin(var2 * 3.2F) * 0.09F * var3;
            float var62 = f_aY * var59;
            float var65 = f_aZ * var59;
            if (var1) {
               for (int var68 = 3; var68 >= 1; var68--) {
                  a(var0, var62, var27 - var68 * 0.22F * var3 * var53, var65, 1.0F - 0.2F * var53, 1.0F + 0.2F * var53, 0.0F, a(var5, 0.12F * var48 / var68));
               }

               a(var0, var62, var27, var65, 1.0F - 0.22F * var53, 1.0F + 0.22F * var53, var59 * 0.6F, a(a(var5, -1, 0.4F), 0.6F * var48));
               a(f_ba + var62, f_bb + var27 + var4 * 0.5F, f_bc + var65, var4 * 0.55F, var4 * 0.75F, 0.0F, FxSpriteRenderer.f_c, a(var5, 0.22F * var48), false);
               a(f_ba, f_bb, f_bc, f_ba, f_bb + 4.5F * var3, f_bc, 0.45F * var3, FxSpriteRenderer.f_c, true, a(var5, 0.22F * var48), a(var5, 0.0F));
               float var69 = var2 / 1.3F;
               if (var69 < 1.0F) {
                  b(f_ba, f_bb + 0.04F, f_bc, (0.3F + 1.5F * c(var69)) * var3, var2, FxSpriteRenderer.f_g, a(var6, 0.75F * (1.0F - var69)));
               }

               b(f_ba, f_bb + 0.03F, f_bc, 1.1F * var3, 0.0F, FxSpriteRenderer.f_c, a(var5, 0.35F * var42));
            }
            break;
         case 2:
            if (var1) {
               if (var2 < 0.32F) {
                  float var25 = var2 < 0.2F ? b(var2 / 0.2F) : 1.0F - (var2 - 0.2F) / 0.12F;
                  a(f_ba, f_bb + var4 * 0.55F, f_bc, 1.5F * var3, 0.0F, FxSpriteRenderer.f_c, a(var5, 0.35F * var25));
               }

               float var26 = (var2 - 0.2F) / 0.55F;
               if (var26 > 0.0F && var26 < 1.0F) {
                  float var33 = (1.0F - var26) * (1.0F - var26);
                  a(f_ba, f_bb + var4 * 0.6F, f_bc, 2.4F * var3 * (0.7F + 0.3F * var26), 0.0F, FxSpriteRenderer.f_c, a(a(var5, -1, 0.35F), 0.6F * var33 * var33));
                  a(f_ba, f_bb + var4 * 0.6F, f_bc, (0.4F + 2.3F * c(var26)) * var3, 0.0F, FxSpriteRenderer.f_g, a(a(var5, -1, 0.5F), 0.75F * var33));
                  b(f_ba, f_bb + 0.04F, f_bc, (0.4F + 2.6F * c(var26)) * var3, 0.0F, FxSpriteRenderer.f_g, a(a(var6, -1, 0.3F), 0.5F * var33));
               }
            }
            break;
         case 3:
            if (var1) {
               float[] var24 = var0.f_x;

               for (int var32 = 0; var32 < 3; var32++) {
                  int var41 = var32 * 8;
                  int var47 = var0.f_y[var32];
                  if (var2 > var24[var41] && var2 < var24[var41 + 1]) {
                     float var51 = c((var2 - var24[var41]) / (var24[var41 + 1] - var24[var41]));
                     float var56 = c((var2 - var24[var41] - 0.12F) / (var24[var41 + 1] - var24[var41]));
                     float var60 = var24[var41 + 2] + (var24[var41 + 5] - var24[var41 + 2]) * var51;
                     float var63 = var24[var41 + 3] + (var24[var41 + 6] - var24[var41 + 3]) * var51;
                     float var66 = var24[var41 + 4] + (var24[var41 + 7] - var24[var41 + 4]) * var51;
                     float var70 = var24[var41 + 2] + (var24[var41 + 5] - var24[var41 + 2]) * var56;
                     float var71 = var24[var41 + 3] + (var24[var41 + 6] - var24[var41 + 3]) * var56;
                     float var18 = var24[var41 + 4] + (var24[var41 + 7] - var24[var41 + 4]) * var56;
                     a(
                        f_ba + var70,
                        f_bb + var71,
                        f_bc + var18,
                        f_ba + var60,
                        f_bb + var63,
                        f_bc + var66,
                        0.07F * var3,
                        FxSpriteRenderer.f_c,
                        true,
                        a(var47, 0.0F),
                        a(a(var47, -1, 0.4F), 0.9F)
                     );
                     a(f_ba + var60, f_bb + var63, f_bc + var66, 0.16F * var3, 0.0F, FxSpriteRenderer.f_m, -1);
                     a(f_ba + var60, f_bb + var63, f_bc + var66, 0.4F * var3, 0.0F, FxSpriteRenderer.f_c, a(var47, 0.6F));
                  }

                  float var52 = var2 - var24[var41 + 1];
                  if (var52 > 0.0F && var52 < 0.9F) {
                     float var57 = f_ba + var24[var41 + 5];
                     float var61 = f_bb + var24[var41 + 6];
                     float var64 = f_bc + var24[var41 + 7];
                     a(var57, var61, var64, 2.4F * var3, 0.0F, FxSpriteRenderer.f_c, a(a(var47, -1, 0.3F), 0.75F * (float)Math.exp(-var52 * 6.0F)));
                     float var67 = var52 / 0.9F;
                     a(var57, var61, var64, (0.3F + 2.6F * c(var67)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var47, 0.6F * (1.0F - var67)));
                  }

                  if (var2 > var24[var41] && var2 < var24[var41] + 0.6F) {
                     float var58 = (var2 - var24[var41]) / 0.6F;
                     b(
                        f_ba + var24[var41 + 2],
                        f_bb + 0.04F,
                        f_bc + var24[var41 + 4],
                        (0.2F + 0.8F * c(var58)) * var3,
                        0.0F,
                        FxSpriteRenderer.f_g,
                        a(var47, 0.7F * (1.0F - var58))
                     );
                  }
               }
            }
            break;
         case 4:
            float var23 = 1.75F;
            float var31;
            if (var2 < var23) {
               var31 = 0.55F * var3 * d(var2 / 0.45F) * (1.0F + 0.04F * (float)Math.sin(var2 * 22.0F));
            } else {
               var31 = 0.55F * var3 * Math.max(0.0F, 1.0F - (var2 - var23) / 0.12F);
            }

            float var40 = f_bb + var4 * 0.55F;
            if (!var1) {
               if (var31 > 0.01F) {
                  a(f_ba, var40, f_bc, var31 * 2.6F, 0.0F, FxSpriteRenderer.f_c, a(-16777216, 0.55F));
                  a(f_ba, var40, f_bc, var31 * 1.05F, 0.0F, FxSpriteRenderer.f_d, a(a(-16777216, var5, 0.06F), 0.97F));
               }
            } else {
               if (var31 > 0.01F) {
                  b(f_ba, var40, f_bc, var31 * 2.3F, var2 * 2.4F, FxSpriteRenderer.f_g, a(var6, 0.55F));
                  b(f_ba, var40, f_bc, var31 * 3.0F, -var2 * 1.7F, FxSpriteRenderer.f_c, a(var5, 0.3F));
                  a(f_ba, var40, f_bc, var31 * 1.3F, var2 * 3.0F, FxSpriteRenderer.f_g, a(var5, 0.95F));
                  a(f_ba, var40, f_bc, var31 * 1.12F, 0.0F, FxSpriteRenderer.f_g, a(-1, 0.55F));
               }

               float var46 = 1.0F - e(var2 / 1.15F);
               if (var46 > 0.01F) {
                  float var49 = var4 * (0.5F * var46 + 0.55F * (1.0F - var46));
                  float var54 = Math.max(0.02F, var46);
                  a(
                     f_ba,
                     f_bb + var49,
                     f_bc,
                     var4 * 0.25F * var54,
                     var4 * 0.5F * var54,
                     (1.0F - var46) * (1.0F - var46) * 9.0F,
                     FxSpriteRenderer.f_V,
                     a(var5, 0.55F * var46),
                     false
                  );
               }

               float var50 = var2 - var23;
               if (var50 > 0.0F && var50 < 1.0F) {
                  float var55 = var50 / 1.0F;
                  a(f_ba, var40, f_bc, 3.2F * var3, 0.0F, FxSpriteRenderer.f_c, a(a(var5, -1, 0.5F), 0.9F * (float)Math.exp(-var50 * 6.0F)));
                  b(f_ba, var40, f_bc, (0.4F + 5.0F * c(var55)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var5, 0.9F * (1.0F - var55)));
                  a(f_ba, var40, f_bc, (0.3F + 2.6F * c(var55)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var6, 0.7F * (1.0F - var55)));
               }
            }
            break;
         case 5:
            float var22 = d(var2 / 0.5F) * (1.0F - b((var2 - 2.2F) / 0.6F));
            if (!var1) {
               b(f_ba, f_bb + 0.06F, f_bc, 0.6F * var3 * var22, var2 * 0.4F, FxSpriteRenderer.f_T, a(a(var5, -16777216, 0.12F), 0.95F));
            } else {
               b(f_ba, f_bb + 0.04F, f_bc, 1.2F * var3 * var22, 0.0F, FxSpriteRenderer.f_c, a(var5, 0.4F));
               float var30 = 1.0F - var2 / 0.7F;
               if (var30 > 0.0F) {
                  a(var0, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, a(var5, 0.35F * var30));
               }

               float var39 = var2 / 1.0F;
               if (var39 < 1.0F) {
                  b(f_ba, f_bb + 0.05F, f_bc, (0.3F + 1.6F * c(var39)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var6, 0.6F * (1.0F - var39)));
               }
            }
            break;
         case 6:
            if (var1) {
               float var21 = var2 / 0.5F;
               if (var21 < 1.0F) {
                  b(f_ba, f_bb + 0.04F, f_bc, (0.3F + 1.3F * c(var21)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var5, 0.6F * (1.0F - var21)));
               }
            }
            break;
         case 7:
            if (var1) {
               float var20 = 1.0F - var2 / 0.8F;
               if (var20 > 0.0F) {
                  a(f_ba, f_bb, f_bc, f_ba, f_bb + 7.0F * var3, f_bc, 0.6F * var3 * var20, FxSpriteRenderer.f_c, true, a(var5, 0.7F * var20), a(var5, 0.0F));
                  a(f_ba, f_bb, f_bc, f_ba, f_bb + 6.0F * var3, f_bc, 0.12F * var3 * var20, FxSpriteRenderer.f_c, true, a(-1, 0.9F * var20), a(-1, 0.0F));
               }

               for (int var29 = 0; var29 < 3; var29++) {
                  float var38 = (var2 - var29 * 0.1F) / 0.85F;
                  if (var38 > 0.0F && var38 < 1.0F) {
                     float var45 = (1.0F - var38) * (1.0F - var38);
                     b(f_ba, f_bb + 0.04F + var29 * 0.01F, f_bc, (0.3F + 4.2F * c(var38)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var29 == 1 ? var6 : var5, 0.9F * var45));
                  }
               }

               b(f_ba, f_bb + 0.03F, f_bc, 2.0F * var3, 0.0F, FxSpriteRenderer.f_c, a(var5, 0.45F * (float)Math.exp(-var2 * 1.5F)));
            }
            break;
         case 8:
            float var19 = f(var2);
            float var8 = b(var2 / 0.3F);
            float var9 = 1.0F - b((var2 - 1.7F) / 1.3F);
            float var10 = var8 * var9;
            if (var10 <= 0.01F) {
               return;
            }

            float var11 = d((var2 - 0.25F) / 0.6F);
            float var12 = (float)Math.sin((var2 - 0.25F) * 7.5F) * 0.32F * a(var11);
            float var13 = var19 + var4 * 0.72F;
            float var14 = 1.25F * var3 * Math.max(0.0F, var11);
            float var15 = var14 * 0.25F;
            if (!var1) {
               if (var14 > 0.01F) {
                  a(var0, 1.0F, var13, var14, var15, 0.32F + var12, a(a(var6, -1, 0.72F), 0.92F * var10));
                  a(var0, -1.0F, var13, var14, var15, 0.32F + var12, a(a(var6, -1, 0.72F), 0.92F * var10));
               }
            } else {
               a(var0, 0.0F, var19, 0.0F, 1.0F, 1.0F, 0.0F, a(a(var6, -1, 0.55F), 0.65F * var10));
               a(f_ba, f_bb + var19 + var4 * 0.55F, f_bc, var4 * 0.9F, var4 * 0.8F, 0.0F, FxSpriteRenderer.f_c, a(var6, 0.25F * var10), false);
               if (var14 > 0.01F) {
                  a(var0, 1.0F, var13, var14, var15, 0.32F + var12, a(var6, 0.25F * var10));
                  a(var0, -1.0F, var13, var14, var15, 0.32F + var12, a(var6, 0.25F * var10));
               }

               float var16 = d((var2 - 0.1F) / 0.5F);
               float var17 = f_bb + var19 + var4 + 0.2F * var3 + (float)Math.sin(var2 * 3.0F) * 0.04F * var3;
               b(f_ba, var17, f_bc, 0.34F * var3 * var16, var2 * 0.5F, FxSpriteRenderer.f_P, a(a(var6, -3656, 0.45F), 0.95F * var10));
               b(f_ba, var17, f_bc, 0.3F * var3 * var16, -var2 * 0.7F, FxSpriteRenderer.f_g, a(-1, 0.6F * var10));
               a(f_ba, var17, f_bc, 0.5F * var3 * var16, 0.0F, FxSpriteRenderer.f_c, a(var6, 0.35F * var10));
               a(f_ba, f_bb + var19 + 7.0F * var3, f_bc, f_ba, f_bb + var19 + var4, f_bc, 0.8F * var3, FxSpriteRenderer.f_c, true, a(var6, 0.0F), a(var6, 0.25F * var10));
            }
            break;
         case 9:
            b(var0, var1);
            break;
         case 10:
            if (var1) {
               float var7 = var2 / 0.9F;
               b(f_ba, f_bb + 0.05F, f_bc, (0.3F + 1.6F * c(var7)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var6, 0.8F * (1.0F - var7)));
               a(f_ba, f_bb + var4 * 0.6F, f_bc, (0.3F + 1.2F * c(var7)) * var3, 0.0F, FxSpriteRenderer.f_g, a(a(var6, -1, 0.4F), 0.6F * (1.0F - var7)));
               a(f_ba, f_bb + var4 * 0.6F, f_bc, 1.4F * var3, 0.0F, FxSpriteRenderer.f_c, a(var6, 0.45F * (float)Math.exp(-var2 * 6.0F)));
            }
      }
   }

   private static void a(ShaderA.I_a var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = 0.12F * var0.f_g * var1;
      float var8 = f_ba + f_aY * var7;
      float var9 = f_bb + var2;
      float var10 = f_bc + f_aZ * var7;
      float var11 = (float)Math.cos(var5);
      float var12 = (float)Math.sin(var5);
      float var13 = f_aY * var1 * var11;
      float var14 = var12;
      float var15 = f_aZ * var1 * var11;
      float var16 = -f_aY * var1 * var12;
      float var17 = var11;
      float var18 = -f_aZ * var1 * var12;
      float[] var19 = FxSpriteRenderer.f_U;
      float var20 = var8 + var13 * var3;
      float var21 = var9 + var14 * var3;
      float var22 = var10 + var15 * var3;
      float var23 = var4 * 0.9F;
      float var24 = var4 * 1.1F;
      FxTextureRenderer.a(
         var8 + var16 * var23,
         var9 + var17 * var23,
         var10 + var18 * var23,
         var19[0],
         var19[1],
         var6,
         var8 - var16 * var24,
         var9 - var17 * var24,
         var10 - var18 * var24,
         var19[0],
         var19[3],
         var6,
         var20 - var16 * var24,
         var21 - var17 * var24,
         var22 - var18 * var24,
         var19[2],
         var19[3],
         var6,
         var20 + var16 * var23,
         var21 + var17 * var23,
         var22 + var18 * var23,
         var19[2],
         var19[1],
         var6
      );
   }

   private static void b(ShaderA.I_a var0, boolean var1) {
      float var2 = var0.f_j;
      float var3 = var0.f_g;
      float var4 = var0.f_f;
      int var5 = f_n;
      int var6 = f_o;
      if (var1) {
         a(f_ba, f_bb + var4 * 0.55F, f_bc, 2.0F * var3, 0.0F, FxSpriteRenderer.f_c, a(a(var5, -1, 0.3F), 0.55F * (float)Math.exp(-var2 * 5.0F)));
         float var7 = var2 / 1.1F;
         if (var7 < 1.0F) {
            b(f_ba, f_bb + 0.04F, f_bc, (0.3F + 2.4F * c(var7)) * var3, 0.0F, FxSpriteRenderer.f_g, a(var5, 0.75F * (1.0F - var7)));
         }

         b(f_ba, f_bb + 0.03F, f_bc, 1.3F * var3, 0.0F, FxSpriteRenderer.f_c, a(var6, 0.35F * (1.0F - b((var2 - 1.6F) / 1.0F))));
         float var8 = 1.0F - var2 / 0.5F;
         if (var8 > 0.0F) {
            a(var0, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, a(a(var5, -1, 0.3F), 0.35F * var8));
         }
      }

      float var15 = b(var2 / 0.3F) * (1.0F - b((var2 - 1.8F) / 1.0F));
      switch (var0.f_l) {
         case 1:
            if (var1 && var15 > 0.01F) {
               for (int var19 = 0; var19 < 9; var19++) {
                  float var21 = var19 * 0.698F + var2 * 0.6F;
                  float var24 = (0.9F + 0.15F * (float)Math.sin(var2 * 2.0F + var19)) * var3;
                  float var26 = f_ba + (float)Math.cos(var21) * var24;
                  float var28 = f_bc + (float)Math.sin(var21) * var24;
                  float var13 = f_bb + (2.2F + 0.6F * (float)Math.sin(var2 * 3.0F + var19 * 1.7F)) * var3 * c(var2 / 0.6F);
                  int var14 = (var19 & 1) == 0 ? var5 : var6;
                  a(var26, f_bb + 0.2F * var3, var28, var26, var13, var28, 0.28F * var3, FxSpriteRenderer.f_c, true, a(var14, 0.5F * var15), a(var14, 0.0F));
               }
            }
            break;
         case 2:
            if (var1 && var15 > 0.01F) {
               float var18 = c(var2 / 0.7F) * 2.2F * var3;
               float var20 = var18 / 3.0F;

               for (int var22 = -3; var22 <= 3; var22++) {
                  float var25 = var22 * var20;
                  int var27 = a(var22 == 0 ? -1 : (Math.abs(var22) % 2 == 0 ? var5 : var6), 0.7F * var15);
                  a(f_ba - var18, f_bb + 0.03F, f_bc + var25, f_ba + var18, f_bb + 0.03F, f_bc + var25, 0.025F * var3, FxSpriteRenderer.f_w, false, var27, var27);
                  a(f_ba + var25, f_bb + 0.03F, f_bc - var18, f_ba + var25, f_bb + 0.03F, f_bc + var18, 0.025F * var3, FxSpriteRenderer.f_w, false, var27, var27);
               }

               float var23 = c((var2 - 0.1F) / 0.8F);
               a(
                  f_ba - f_aY * 0.0F,
                  f_bb + var4 * 0.4F + var23 * 1.4F * var3,
                  f_bc,
                  0.9F * var3 * var23,
                  0.9F * var3 * var23,
                  0.0F,
                  FxSpriteRenderer.f_s,
                  a(-1, 0.85F * var15),
                  false
               );
            }
            break;
         case 3:
            if (var1) {
               float var17 = var2 < 0.06F ? 1.0F : (var2 < 0.4F ? (float)Math.exp(-(var2 - 0.06F) * 8.0F) : 0.0F);
               if (var17 > 0.01F) {
                  a(var0.f_v, 0, 48, 0.5F * var3, 0.35F * var3, FxSpriteRenderer.f_c, true, a(var5, 0.3F * var17), a(var5, 0.35F * var17));
                  a(var0.f_v, 0, 48, 0.06F * var3, 0.04F * var3, FxSpriteRenderer.f_w, false, a(-1, var17), a(-1, var17));
               }
            }
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         default:
            break;
         case 9:
            if (var1 && var15 > 0.01F) {
               for (int var16 = 0; var16 < 4; var16++) {
                  float var9 = (var16 - 1.5F) * 0.5F * var3;
                  float var10 = f_ba + f_aY * var9;
                  float var11 = f_bc + f_aZ * var9;
                  float var12 = (float)Math.sin(var2 * 1.5F + var16) * 0.4F * var3;
                  a(
                     var10 + f_aY * var12,
                     f_bb + 6.0F * var3,
                     var11 + f_aZ * var12,
                     var10,
                     f_bb,
                     var11,
                     0.3F * var3,
                     FxSpriteRenderer.f_c,
                     true,
                     a(var5, 0.0F),
                     a(a(var5, -1, 0.3F), 0.32F * var15)
                  );
               }
            }
      }
   }

   private static void a(ShaderA.I_a var0, int var1, float var2, float var3, float var4, float var5, boolean var6, boolean var7) {
      float var8 = (FxSpriteRenderer.f_d[0] + FxSpriteRenderer.f_d[2]) * 0.5F;
      float var9 = (FxSpriteRenderer.f_d[1] + FxSpriteRenderer.f_d[3]) * 0.5F;
      float var10 = (float)Math.sqrt(1.0F + f_R[var1] * f_R[var1]);
      float var11 = (float)Math.cos(f_Q[var1]) / var10;
      float var12 = (float)Math.sin(f_Q[var1]) / var10;
      float var13 = f_R[var1] / var10;
      float var14 = (float)Math.cos(f_K[var1]);
      float var15 = (float)Math.sin(f_K[var1]);

      for (int var16 = 0; var16 < 3; var16++) {
         float var17 = f_X[var1 * 6 + var16 * 2];
         float var18 = f_X[var1 * 6 + var16 * 2 + 1];
         float var19 = (var11 * var17 + var12 * var18) * (1.0F - var14);
         float var20 = var17 * var14 - var13 * var18 * var15 + var11 * var19;
         float var21 = var18 * var14 + var13 * var17 * var15 + var12 * var19;
         float var22 = (var11 * var18 - var12 * var17) * var15 + var13 * var19;
         f_bx[var16 * 3] = var2 + var0.f_t * var20 - var0.f_u * var22;
         f_bx[var16 * 3 + 1] = Math.max(var3 + var21, f_bt + 0.01F);
         f_bx[var16 * 3 + 2] = var4 + var0.f_u * var20 + var0.f_t * var22;
      }

      float var30 = var12 * var15 + var11 * var13 * (1.0F - var14);
      float var31 = -var11 * var15 + var12 * var13 * (1.0F - var14);
      float var32 = var14 + var13 * var13 * (1.0F - var14);
      float var33 = var0.f_t * var30 - var0.f_u * var32;
      float var34 = var0.f_u * var30 + var0.f_t * var32;
      float var35 = (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4) + 1.0E-4F;
      float var36 = Math.abs(var33 * var2 + var31 * var3 + var34 * var4) / var35;
      float var23 = Math.abs(var33 * 0.48F + var31 * 0.62F + var34 * 0.62F);
      if (!var7) {
         int var37 = a(a(f_S[var1], -1, 0.1F + 0.25F * var23), var5 * (var6 ? 0.42F : 0.3F + 0.4F * (1.0F - var36)));
         FxTextureRenderer.a(
            f_bx[0],
            f_bx[1],
            f_bx[2],
            var8,
            var9,
            var37,
            f_bx[3],
            f_bx[4],
            f_bx[5],
            var8,
            var9,
            var37,
            f_bx[6],
            f_bx[7],
            f_bx[8],
            var8,
            var9,
            a(var37, 0.55F),
            f_bx[6],
            f_bx[7],
            f_bx[8],
            var8,
            var9,
            a(var37, 0.55F)
         );
      } else {
         float var24;
         if (var6) {
            float var25 = var0.f_j / 0.2F * 1.15F;
            float var26 = (f_O[var1] + var0.f_j - 0.2F) / 0.07F;
            var24 = b((var25 - var26) / 0.25F) * (0.45F + 0.55F * b((var0.f_j - 0.120000005F) / 0.080000006F));
         } else {
            var24 = 0.35F + 0.65F * (float)Math.exp(-f_H[var1] * 5.0F);
            float var38 = (float)Math.pow(var23, 22.0);
            if (var38 > 0.02F) {
               int var40 = a(-1, 0.85F * var38 * var5);
               FxTextureRenderer.a(
                  f_bx[0],
                  f_bx[1],
                  f_bx[2],
                  var8,
                  var9,
                  var40,
                  f_bx[3],
                  f_bx[4],
                  f_bx[5],
                  var8,
                  var9,
                  var40,
                  f_bx[6],
                  f_bx[7],
                  f_bx[8],
                  var8,
                  var9,
                  var40,
                  f_bx[6],
                  f_bx[7],
                  f_bx[8],
                  var8,
                  var9,
                  var40
               );
            }
         }

         int var39 = a(a(f_S[var1], -1, 0.65F), var24 * var5 * 0.85F);
         float var41 = 0.0075F * var0.f_g;

         for (int var27 = 0; var27 < 3; var27++) {
            int var28 = var27 * 3;
            int var29 = (var27 + 1) % 3 * 3;
            a(f_bx[var28], f_bx[var28 + 1], f_bx[var28 + 2], f_bx[var29], f_bx[var29 + 1], f_bx[var29 + 2], var41, FxSpriteRenderer.f_c, true, var39, var39);
         }
      }
   }

   private static void b(Vec3 var0, boolean var1) {
      f_bt = -1.0F / 0.0F;

      for (int var2 = 0; var2 < f_Y; var2++) {
         int var3 = f_U[var2];
         boolean var4 = (var3 & 1) != 0;
         boolean var5 = var1 && (var3 & 24576) != 0;
         if (var4 == var1 || var5 || (var3 & 65536) != 0) {
            boolean var6 = f_O[var2] > 0.0F;
            if (!var6 || (var3 & 4096) != 0) {
               ShaderA.I_a var7 = f_w[f_V[var2]];
               float var8 = (float)(var7.f_c - var0.x);
               float var9 = (float)(var7.f_d - var0.y);
               float var10 = (float)(var7.f_e - var0.z);
               float var11 = var8 + f_y[var2];
               float var12 = var9 + f_z[var2];
               float var13 = var10 + f_A[var2];
               float var15 = f_J[var2];
               float var16 = f_H[var2] / f_I[var2];
               float var14;
               if (var6) {
                  var14 = 1.0F;
               } else {
                  var14 = (var3 & 128) != 0 ? a(f_H[var2] / 0.3F) : a(f_H[var2] / 0.05F);
                  if (var16 > 0.6F) {
                     var14 *= 1.0F - b((var16 - 0.6F) / 0.4F);
                  }

                  if ((var3 & 256) != 0 && var16 > 0.25F) {
                     var14 *= 0.55F + 0.45F * (float)Math.sin(f_H[var2] * 24.0F + var2 * 1.7F);
                  }

                  if ((var3 & 1024) != 0) {
                     var15 *= 1.0F - var16 * 0.8F;
                  }

                  if ((var3 & 2048) != 0) {
                     var15 *= 1.0F + var16 * 2.5F;
                  }

                  if ((var3 & 32768) != 0) {
                     var15 *= d(f_H[var2] / 0.2F);
                  }
               }

               if (!(var14 <= 0.01F) && !(var15 <= 0.001F)) {
                  if ((var3 & 65536) != 0) {
                     f_bt = var9;
                     a(var7, var2, var11, var12, var13, var14, var6, var1);
                     f_bt = -1.0F / 0.0F;
                  } else if (!var5 || var4 == var1) {
                     float[] var26 = f_aP[f_T[var2]];
                     int var18 = a(f_S[var2], var14);
                     if ((var3 & 2) != 0 && !var6) {
                        float var19 = f_y[var2] - f_B[var2];
                        float var20 = f_z[var2] - f_C[var2];
                        float var21 = f_A[var2] - f_D[var2];
                        float var22 = (float)Math.sqrt(var19 * var19 + var20 * var20 + var21 * var21);
                        float var23 = Math.max(var15 * 2.0F, Math.min(var22 * 0.05F / f_by, 1.2F * var7.f_g));
                        if (var22 > 1.0E-5F) {
                           var19 /= var22;
                           var20 /= var22;
                           var21 /= var22;
                           float[] var40 = f_T[var2] == 16 ? FxSpriteRenderer.f_o : FxSpriteRenderer.f_w;
                           a(
                              var11 - var19 * var23,
                              var12 - var20 * var23,
                              var13 - var21 * var23,
                              var11,
                              var12,
                              var13,
                              var15,
                              var40,
                              false,
                              a(f_S[var2], 0.0F),
                              var18
                           );
                           if (f_T[var2] != 16) {
                              a(var11, var12, var13, var15 * 1.1F, 0.0F, FxSpriteRenderer.f_m, var18);
                           }
                           continue;
                        }
                     }

                     if ((var3 & 8) != 0) {
                        int var27 = Math.max(1, (int)f_P[var2]);
                        int var30 = (int)(f_H[var2] * f_Q[var2]) % var27;
                        float[] var33 = f_aP[f_T[var2] + var30];
                        float var36 = var15 * (var33[2] - var33[0]) / (var33[3] - var33[1]);
                        if ((var3 & 64) != 0) {
                           float var38 = f_E[var2] * f_aY + f_G[var2] * f_aZ;
                           a(var11, var12, var13, var36, var15, 0.0F, var33, var18, var38 < 0.0F);
                        } else {
                           float var39 = 1.0F;
                           float var24 = 0.0F;
                           FxTextureRenderer.a(
                              var11,
                              var12,
                              var13,
                              f_aS * var39 + f_aV * var24,
                              f_aT * var39 + f_aW * var24,
                              f_aU * var39 + f_aX * var24,
                              -f_aS * var24 + f_aV * var39,
                              -f_aT * var24 + f_aW * var39,
                              -f_aU * var24 + f_aX * var39,
                              var36,
                              var15,
                              var33[0],
                              var33[1],
                              var33[2],
                              var33[3],
                              var18
                           );
                        }
                     } else if ((var3 & 16) != 0) {
                        b(var11, var12, var13, var15, f_K[var2], var26, var18);
                     } else if ((var3 & 4) != 0) {
                        float var28 = (float)Math.cos(f_H[var2] * 5.0F + var2);
                        float var31 = var15 * (0.25F + 0.75F * Math.abs(var28));
                        float var34 = (float)Math.cos(f_K[var2]);
                        float var37 = (float)Math.sin(f_K[var2]);
                        FxTextureRenderer.a(
                           var11,
                           var12,
                           var13,
                           f_aS * var34 + f_aV * var37,
                           f_aT * var34 + f_aW * var37,
                           f_aU * var34 + f_aX * var37,
                           -f_aS * var37 + f_aV * var34,
                           -f_aT * var37 + f_aW * var34,
                           -f_aU * var37 + f_aX * var34,
                           var31,
                           var15,
                           var26[0],
                           var26[1],
                           var26[2],
                           var26[3],
                           var28 < 0.0F ? a(var18, -16777216, 0.18F) & 16777215 | var18 & 0xFF000000 : var18
                        );
                     } else {
                        a(var11, var12, var13, var15, f_K[var2], var26, var18);
                     }
                  } else if ((var3 & 8192) != 0) {
                     float var17 = (float)Math.pow(Math.abs(Math.sin(f_K[var2] * 1.3F + var2)), 6.0);
                     if (var6) {
                        var17 = 0.25F;
                     }

                     a(var11, var12, var13, var15, f_K[var2], f_aP[f_T[var2]], a(-1, 0.85F * var17 * var14));
                  } else {
                     float var25 = var6 ? a(1.0F - f_O[var2] / 0.18F) : a(1.0F - f_H[var2] / 0.35F);
                     if (var25 > 0.01F) {
                        a(var11, var12, var13, var15 * 2.4F, 0.0F, FxSpriteRenderer.f_c, a(a(f_S[var2], -1, 0.5F), 0.6F * var25 * var14));
                     }
                  }
               }
            }
         }
      }
   }

   private static int h(float var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < f_bz.length; var2++) {
         if (f_bz[var2] <= var0 + 0.001F) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static String i(float var0) {
      int var1 = (int)var0;
      int var2 = Math.round((var0 - var1) * 1000.0F);
      if (var2 == 0) {
         return Integer.toString(var1);
      }

      while (var2 % 10 == 0) {
         var2 /= 10;
      }

      return var1 + "_" + var2;
   }

   private static Style a(boolean var0, int var1) {
      Style[] var2 = var0 ? f_bA : f_bB;
      Style var3 = var2[var1];
      if (var3 == null) {
         var3 = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", (var0 ? "title" : "bold") + i(f_bz[var1]))));
         var2[var1] = var3;
      }

      return var3;
   }

   public static void a(GuiGraphicsExtractor var0) {
      if (f_x != 0) {
         for (ShaderA.I_a var4 : f_w) {
            if (var4.f_a && var4.f_b == 7 && var4.f_s && !(var4.f_j >= f_p[7])) {
               double[] var5 = Render2DUtil.a(new Vec3(var4.f_c, var4.f_d + var4.f_f + 0.55 * var4.f_g, var4.f_e));
               if (var5 != null) {
                  float var6 = var4.f_j;
                  float var7 = f_p[7];
                  float var8 = (float)Math.max(1.0, var5[2]);
                  float var9 = Math.max(0.45F, Math.min(1.35F, (float)Math.sqrt(9.0 / var8))) * Math.min(1.4F, var4.f_g);
                  float var10 = a(var6 / 0.32F);
                  float var11 = var9 * (2.3F - 1.3F * d(var10));
                  float var12 = a(var6 / 0.1F) * (1.0F - b((var6 - (var7 - 0.55F)) / 0.55F));
                  if (!(var12 <= 0.01F)) {
                     float var13 = f_v.getWindow().getGuiScale();
                     int var14 = h(Math.max(1.0F, var13 * var9));
                     String var15 = Lang.a("ELIMINATED");
                     if (var14 != f_bE || !var15.equals(f_bC)) {
                        f_bE = var14;
                        f_bC = var15;
                        f_bD = Component.literal(var15).setStyle(a(true, var14));
                     }

                     Component var16 = f_bD;
                     float var17 = f_v.font.width(var16);
                     float var18 = (float)var5[0];
                     float var19 = (float)var5[1] - 10.0F * var9 * c(var6 / var7);
                     int var20 = f_n;
                     int var21 = f_o;
                     Render2DUtil.b(var0, var18, var19, (var17 * 0.5F + 10.0F) * var11, Render2DUtil.a(var20, 0.32F * var12));
                     float var22 = (1.0F - var10) * 7.0F + (var6 < 0.7F ? (float)Math.sin(var6 * 70.0F) * 1.4F * (0.7F - var6) / 0.7F : 0.0F);
                     Matrix3x2fStack var23 = var0.pose();
                     var23.pushMatrix();
                     var23.translate(var18, var19);
                     var23.scale(var11, var11);
                     float var24 = -var17 / 2.0F;
                     float var25 = -6.5F;
                     if (Math.abs(var22) > 0.05F) {
                        var0.text(f_v.font, var16, Math.round(var24 - var22), Math.round(var25), Render2DUtil.a(var20, 0.7F * var12), false);
                        var0.text(f_v.font, var16, Math.round(var24 + var22), Math.round(var25), Render2DUtil.a(var21, 0.7F * var12), false);
                     }

                     var0.text(f_v.font, var16, Math.round(var24 + 0.6F), Math.round(var25 + 0.8F), Render2DUtil.a(-16777216, 0.45F * var12), false);
                     var0.text(f_v.font, var16, Math.round(var24), Math.round(var25), Render2DUtil.a(-1, var12), false);
                     var23.popMatrix();
                     float var26 = var17 * var11 * 0.5F * c((var6 - 0.18F) / 0.4F);
                     if (var26 > 0.5F) {
                        float var27 = var19 + 8.0F * var11;
                        Render2DUtil.b(var0, var18 - var26, var27, var18, var27 + 1.5F, Render2DUtil.a(var20, 0.0F), Render2DUtil.a(var20, 0.95F * var12));
                        Render2DUtil.b(var0, var18, var27, var18 + var26, var27 + 1.5F, Render2DUtil.a(var21, 0.95F * var12), Render2DUtil.a(var21, 0.0F));
                     }

                     float var32 = var12 * a((var6 - 0.25F) / 0.3F);
                     if (!var4.f_m.isEmpty() && var32 > 0.01F) {
                        int var28 = h(Math.max(1.0F, var13 * var9 * 0.9F));
                        if (var4.f_n == null || var4.f_o != var28) {
                           var4.f_o = var28;
                           var4.f_n = Component.literal(var4.f_m).setStyle(a(false, var28));
                        }

                        Component var29 = var4.f_n;
                        float var30 = f_v.font.width(var29);
                        float var31 = var9 * 0.95F;
                        var23.pushMatrix();
                        var23.translate(var18, var19 + 11.0F * var11 + 3.0F * (1.0F - c((var6 - 0.25F) / 0.3F)));
                        var23.scale(var31, var31);
                        var0.text(f_v.font, var29, Math.round(-var30 / 2.0F), 0, Render2DUtil.a(a(var21, -1, 0.55F), var32), false);
                        var23.popMatrix();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 8; var0++) {
         f_w[var0] = new ShaderA.I_a();
      }

      f_y = new float[3000];
      f_z = new float[3000];
      f_A = new float[3000];
      f_B = new float[3000];
      f_C = new float[3000];
      f_D = new float[3000];
      f_E = new float[3000];
      f_F = new float[3000];
      f_G = new float[3000];
      f_H = new float[3000];
      f_I = new float[3000];
      f_J = new float[3000];
      f_K = new float[3000];
      f_L = new float[3000];
      f_M = new float[3000];
      f_N = new float[3000];
      f_O = new float[3000];
      f_P = new float[3000];
      f_Q = new float[3000];
      f_R = new float[3000];
      f_S = new int[3000];
      f_T = new int[3000];
      f_U = new int[3000];
      f_V = new int[3000];
      f_W = new byte[3000];
      f_X = new float[18000];
      f_aP = new float[][]{
         FxSpriteRenderer.f_c,
         FxSpriteRenderer.f_m,
         FxSpriteRenderer.f_b,
         FxSpriteRenderer.f_x,
         FxSpriteRenderer.f_d,
         FxSpriteRenderer.f_i,
         FxSpriteRenderer.f_j,
         FxSpriteRenderer.f_k,
         FxSpriteRenderer.f_l,
         FxSpriteRenderer.f_e,
         FxSpriteRenderer.f_f,
         FxSpriteRenderer.f_h,
         FxSpriteRenderer.f_Q,
         FxSpriteRenderer.f_R,
         FxSpriteRenderer.f_S,
         FxSpriteRenderer.f_g,
         FxSpriteRenderer.f_o,
         FxSpriteRenderer.f_q[0],
         FxSpriteRenderer.f_q[1],
         FxSpriteRenderer.f_q[2],
         FxSpriteRenderer.f_D[0],
         FxSpriteRenderer.f_D[1],
         FxSpriteRenderer.f_D[2],
         FxSpriteRenderer.f_D[3],
         FxSpriteRenderer.f_A[0],
         FxSpriteRenderer.f_A[1],
         FxSpriteRenderer.f_y,
         FxSpriteRenderer.f_B,
         FxSpriteRenderer.f_O,
         FxSpriteRenderer.f_n
      };
      f_aQ = -1640531527;
      f_bt = -1.0F / 0.0F;
      f_bu = new float[]{-5.0F, -2.2F, -0.7F, 0.0F, 0.5F, 1.4F};
      f_bv = new float[]{0.0F, 0.1F, 0.55F, 1.0F, 0.55F, 0.0F};
      f_bw = new float[27];
      f_bx = new float[9];
      f_by = 0.016F;
      f_bz = new float[]{
         1.0F,
         1.125F,
         1.25F,
         1.375F,
         1.5F,
         1.625F,
         1.75F,
         1.875F,
         2.0F,
         2.125F,
         2.25F,
         2.375F,
         2.5F,
         2.625F,
         2.75F,
         2.875F,
         3.0F,
         3.125F,
         3.25F,
         3.375F,
         3.5F,
         3.625F,
         3.75F,
         3.875F,
         4.0F,
         4.5F,
         5.0F,
         5.5F,
         6.0F
      };
      f_bA = new Style[f_bz.length];
      f_bB = new Style[f_bz.length];
      f_bE = -1;
   }

   private static final class I_a {
      boolean f_a;
      int f_b;
      double f_c;
      double f_d;
      double f_e;
      float f_f;
      float f_g;
      float f_h;
      float f_i;
      float f_j;
      int f_k;
      int f_l;
      String f_m = "";
      Component f_n;
      int f_o = -1;
      int f_p;
      int f_q;
      long f_r;
      boolean f_s;
      float f_t;
      float f_u;
      final float[] f_v = new float[144];
      final float[] f_w = new float[180];
      final float[] f_x = new float[24];
      final int[] f_y = new int[3];
      int f_z;
   }
}
