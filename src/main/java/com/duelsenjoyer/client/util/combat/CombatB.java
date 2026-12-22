package com.duelsenjoyer.client.util.combat;

import java.util.Arrays;

public final class CombatB {
   public static final int f_a = 16000;
   public static final byte f_b = 0;
   public static final byte f_c = 1;
   public static final byte f_d = 2;
   public final float[] f_e = new float[192000];
   public final int[] f_f = new int[64000];
   public final byte[] f_g = new byte[16000];
   public int f_h;
   public float f_i;
   private final float[] f_n = new float[16000];
   private final float[] f_o = new float[12];
   private final float[] f_p = new float[288];
   private int f_q;
   private final float[] f_r = new float[3];
   private float f_s = 0.3F;
   private float f_t = 0.9F;
   private float f_u = 0.3F;
   public float f_j = 1.0F;
   private float f_v = 1.0F;
   private float f_w = 0.0F;
   private float f_x = 0.0F;
   private float f_y = 0.0F;
   private float f_z = 1.0F;
   private float f_A = 0.0F;
   private float f_B;
   private float f_C;
   private float f_D;
   private static final int f_E = 1617;
   private final float[] f_F = new float[4851];
   private final int[] f_G = new int[1617];
   private final float[] f_H = new float[3];
   private final float[] f_I = new float[3];
   private final long[] f_J = new long[16000];
   public static final float f_k = 0.5F;
   public float f_l = 0.5F;
   public boolean f_m;
   private boolean f_K;
   private float f_L;
   private float f_M;
   private float f_N;
   private float f_O = 1.0F;
   private float f_P;
   private float f_Q = 1.0F;
   private static final int f_R = -1641729;
   private static final int f_S = -6926;
   private final int[] f_T = new int[16000];

   public void a() {
      this.f_h = 0;
      this.f_q = 0;
      this.f_K = false;
      this.f_m = false;
      this.c();
   }

   public void a(float var1) {
      float[] var2 = this.f_o;
      this.f_L = var2[3];
      this.f_M = var2[7];
      this.f_N = var2[11];
      this.f_O = Math.max(1.0E-6F, this.f());
      this.f_P = var1;
      this.f_Q = 0.95F + 0.05F * (float)Math.sin(var1 * 1.15F);
      this.f_K = true;
   }

   public void b() {
      this.f_K = false;
   }

   private float e(float var1, float var2, float var3) {
      float var4 = this.f_O;
      float var5 = (var1 - this.f_L) / var4;
      float var6 = (var2 - this.f_M) / var4;
      float var7 = (var3 - this.f_N) / var4;
      float var8 = var5 * 0.36F + var6 * 0.9F + var7 * 0.24F - this.f_P * 5.0F;
      float var9 = var8 - 46.0F * (float)Math.floor(var8 / 46.0F) - 23.0F;
      float var10 = var9 - 4.2F;
      return (float)Math.exp(-var9 * var9 / 7.0F) + 0.5F * (float)Math.exp(-var10 * var10 / 1.1F);
   }

   private int a(int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = this.e(var5, var6, var7);
      int var9 = a(var1, -1641729, 0.42F * var3);
      var9 = a(var9, -6926, 0.12F * (1.0F - var3) * var8);
      var9 = a(var9, -1, Math.min(1.0F, 0.55F * var8 + 0.7F * var4));
      float var10 = var2 * this.f_Q + (0.16F * var8 + 0.4F * var4) * Math.min(1.0F, var2 * 4.0F + 0.25F);
      return c(var9, Math.min(1.0F, var10));
   }

   private void a(int var1, boolean var2) {
      int var3 = var1 * 12;
      float var4 = this.f_e[var3 + 6] - this.f_e[var3];
      float var5 = this.f_e[var3 + 7] - this.f_e[var3 + 1];
      float var6 = this.f_e[var3 + 8] - this.f_e[var3 + 2];
      float var7 = this.f_e[var3 + 9] - this.f_e[var3 + 3];
      float var8 = this.f_e[var3 + 10] - this.f_e[var3 + 4];
      float var9 = this.f_e[var3 + 11] - this.f_e[var3 + 5];
      float var10 = var5 * var9 - var6 * var8;
      float var11 = var6 * var7 - var4 * var9;
      float var12 = var4 * var8 - var5 * var7;
      float var13 = (float)Math.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
      float var14 = (this.f_e[var3] + this.f_e[var3 + 3] + this.f_e[var3 + 6] + this.f_e[var3 + 9]) * 0.25F;
      float var15 = (this.f_e[var3 + 1] + this.f_e[var3 + 4] + this.f_e[var3 + 7] + this.f_e[var3 + 10]) * 0.25F;
      float var16 = (this.f_e[var3 + 2] + this.f_e[var3 + 5] + this.f_e[var3 + 8] + this.f_e[var3 + 11]) * 0.25F;
      float var17 = this.f_B - var14;
      float var18 = this.f_C - var15;
      float var19 = this.f_D - var16;
      float var20 = (float)Math.sqrt(var17 * var17 + var18 * var18 + var19 * var19);
      float var21 = 0.0F;
      float var22 = 0.0F;
      if (var13 > 1.0E-9F && var20 > 1.0E-9F) {
         var10 /= var13;
         var11 /= var13;
         var12 /= var13;
         var17 /= var20;
         var18 /= var20;
         var19 /= var20;
         float var23 = Math.abs(var10 * var17 + var11 * var18 + var12 * var19);
         float var24 = 1.0F - Math.min(1.0F, var23);
         var21 = var24 * var24 * var24;
         var22 = this.a(var10, var11, var12, var17, var18, var19, 30.0F) * 0.45F;
      }

      float var34 = this.f_m ? 1.0F : this.f_l;
      int var35 = var1 * 4;

      for (int var25 = 0; var25 < 4; var25++) {
         int var26 = this.f_f[var35 + var25];
         float var27 = (var26 >>> 24) / 255.0F * var34 * (1.0F + 1.9F * var21);
         this.f_f[var35 + var25] = this.a(
            var26, var27, var21, var22, this.f_e[var3 + var25 * 3], this.f_e[var3 + var25 * 3 + 1], this.f_e[var3 + var25 * 3 + 2]
         );
      }
   }

   private float a(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = this.f_s + var4;
      float var9 = this.f_t + var5;
      float var10 = this.f_u + var6;
      float var11 = (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
      if (var11 < 1.0E-6F) {
         return 0.0F;
      }

      float var12 = Math.abs(var1 * var8 + var2 * var9 + var3 * var10) / var11;
      return (float)Math.pow(var12, var7);
   }

   public void a(float var1, float var2, float var3) {
      float var4 = (float)Math.sqrt(var1 * var1 + var2 * var2 + var3 * var3);
      this.f_s = var1 / var4;
      this.f_t = var2 / var4;
      this.f_u = var3 / var4;
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.f_v = var1;
      this.f_w = var2;
      this.f_x = var3;
      this.f_y = var4;
      this.f_z = var5;
      this.f_A = var6;
   }

   public void b(float var1, float var2, float var3) {
      this.f_B = var1;
      this.f_C = var2;
      this.f_D = var3;
   }

   public void c() {
      Arrays.fill(this.f_o, 0.0F);
      this.f_o[0] = this.f_o[5] = this.f_o[10] = 1.0F;
   }

   public void d() {
      if (this.f_q < 24) {
         System.arraycopy(this.f_o, 0, this.f_p, this.f_q * 12, 12);
      }

      this.f_q++;
   }

   public void e() {
      this.f_q--;
      if (this.f_q >= 0 && this.f_q < 24) {
         System.arraycopy(this.f_p, this.f_q * 12, this.f_o, 0, 12);
      }

      if (this.f_q < 0) {
         this.f_q = 0;
      }
   }

   public void c(float var1, float var2, float var3) {
      float[] var4 = this.f_o;
      var4[3] += var4[0] * var1 + var4[1] * var2 + var4[2] * var3;
      var4[7] += var4[4] * var1 + var4[5] * var2 + var4[6] * var3;
      var4[11] += var4[8] * var1 + var4[9] * var2 + var4[10] * var3;
   }

   public void b(float var1) {
      this.d(var1, var1, var1);
   }

   public void d(float var1, float var2, float var3) {
      float[] var4 = this.f_o;
      var4[0] *= var1;
      var4[4] *= var1;
      var4[8] *= var1;
      var4[1] *= var2;
      var4[5] *= var2;
      var4[9] *= var2;
      var4[2] *= var3;
      var4[6] *= var3;
      var4[10] *= var3;
   }

   public void c(float var1) {
      float var2 = (float)Math.cos(var1);
      float var3 = (float)Math.sin(var1);
      float[] var4 = this.f_o;

      for (int var5 = 0; var5 < 3; var5++) {
         float var6 = var4[var5 * 4];
         float var7 = var4[var5 * 4 + 2];
         var4[var5 * 4] = var6 * var2 - var7 * var3;
         var4[var5 * 4 + 2] = var6 * var3 + var7 * var2;
      }
   }

   public void d(float var1) {
      float var2 = (float)Math.cos(var1);
      float var3 = (float)Math.sin(var1);
      float[] var4 = this.f_o;

      for (int var5 = 0; var5 < 3; var5++) {
         float var6 = var4[var5 * 4 + 1];
         float var7 = var4[var5 * 4 + 2];
         var4[var5 * 4 + 1] = var6 * var2 + var7 * var3;
         var4[var5 * 4 + 2] = -var6 * var3 + var7 * var2;
      }
   }

   public void e(float var1) {
      float var2 = (float)Math.cos(var1);
      float var3 = (float)Math.sin(var1);
      float[] var4 = this.f_o;

      for (int var5 = 0; var5 < 3; var5++) {
         float var6 = var4[var5 * 4];
         float var7 = var4[var5 * 4 + 1];
         var4[var5 * 4] = var6 * var2 + var7 * var3;
         var4[var5 * 4 + 1] = -var6 * var3 + var7 * var2;
      }
   }

   private void f(float var1, float var2, float var3) {
      float[] var4 = this.f_o;
      this.f_r[0] = var4[0] * var1 + var4[1] * var2 + var4[2] * var3 + var4[3];
      this.f_r[1] = var4[4] * var1 + var4[5] * var2 + var4[6] * var3 + var4[7];
      this.f_r[2] = var4[8] * var1 + var4[9] * var2 + var4[10] * var3 + var4[11];
   }

   public float f() {
      float[] var1 = this.f_o;
      return (float)Math.sqrt(var1[0] * var1[0] + var1[4] * var1[4] + var1[8] * var1[8]);
   }

   public void a(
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
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      int var16,
      byte var17
   ) {
      if (this.f_h < 16000) {
         int var18 = this.f_h * 12;
         this.f(var1, var2, var3);
         this.f_e[var18] = this.f_r[0];
         this.f_e[var18 + 1] = this.f_r[1];
         this.f_e[var18 + 2] = this.f_r[2];
         this.f(var4, var5, var6);
         this.f_e[var18 + 3] = this.f_r[0];
         this.f_e[var18 + 4] = this.f_r[1];
         this.f_e[var18 + 5] = this.f_r[2];
         this.f(var7, var8, var9);
         this.f_e[var18 + 6] = this.f_r[0];
         this.f_e[var18 + 7] = this.f_r[1];
         this.f_e[var18 + 8] = this.f_r[2];
         this.f(var10, var11, var12);
         this.f_e[var18 + 9] = this.f_r[0];
         this.f_e[var18 + 10] = this.f_r[1];
         this.f_e[var18 + 11] = this.f_r[2];
         if (var17 == 0) {
            float var19 = this.a(var18);
            var13 = a(var13, var19);
            var14 = a(var14, var19);
            var15 = a(var15, var19);
            var16 = a(var16, var19);
         }

         if (this.f_K && var17 == 1) {
            this.a(var13, var14, var15, var16, (byte)1);
            this.a(this.f_h - 1, var17 == 0);
         } else {
            this.a(var13, var14, var15, var16, var17);
         }
      }
   }

   public void a(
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
      float var11,
      float var12,
      int var13,
      byte var14
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var13, var13, var13, var14);
   }

   public void a(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11, int var12, byte var13
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var7, var8, var9, var10, var11, var12, var12, var13);
   }

   private void a(int var1, int var2, int var3, int var4, byte var5) {
      int var6 = this.f_h * 4;
      this.f_f[var6] = var1;
      this.f_f[var6 + 1] = var2;
      this.f_f[var6 + 2] = var3;
      this.f_f[var6 + 3] = var4;
      this.f_g[this.f_h] = var5;
      this.f_n[this.f_h] = this.f_i;
      this.f_h++;
   }

   private float a(int var1) {
      float var2 = this.f_e[var1 + 3] - this.f_e[var1];
      float var3 = this.f_e[var1 + 4] - this.f_e[var1 + 1];
      float var4 = this.f_e[var1 + 5] - this.f_e[var1 + 2];
      float var5 = this.f_e[var1 + 9] - this.f_e[var1];
      float var6 = this.f_e[var1 + 10] - this.f_e[var1 + 1];
      float var7 = this.f_e[var1 + 11] - this.f_e[var1 + 2];
      if (var5 * var5 + var6 * var6 + var7 * var7 < 1.0E-12F) {
         var5 = this.f_e[var1 + 6] - this.f_e[var1];
         var6 = this.f_e[var1 + 7] - this.f_e[var1 + 1];
         var7 = this.f_e[var1 + 8] - this.f_e[var1 + 2];
      }

      float var8 = var3 * var7 - var4 * var6;
      float var9 = var4 * var5 - var2 * var7;
      float var10 = var2 * var6 - var3 * var5;
      float var11 = (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
      if (var11 < 1.0E-9F) {
         return 0.8F * this.f_j;
      }

      float var12 = Math.abs((var8 * this.f_s + var9 * this.f_t + var10 * this.f_u) / var11);
      return (0.55F + 0.5F * var12) * this.f_j;
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      if (var9 <= 1) {
         this.a(var1, var2, var3, var4, var5, var6, var7, var8);
      } else {
         for (int var10 = 0; var10 < var9; var10++) {
            for (int var11 = 0; var11 < var9; var11++) {
               float var12 = (float)var10 / var9;
               float var13 = (float)(var10 + 1) / var9;
               float var14 = (float)var11 / var9;
               float var15 = (float)(var11 + 1) / var9;
               int var16 = a(var7, var8, var14);
               int var17 = a(var7, var8, var15);
               float var18 = var1 + (var4 - var1) * var12;
               float var19 = var1 + (var4 - var1) * var13;
               float var20 = var3 + (var6 - var3) * var12;
               float var21 = var3 + (var6 - var3) * var13;
               float var22 = var2 + (var5 - var2) * var14;
               float var23 = var2 + (var5 - var2) * var15;
               float var24 = var3 + (var6 - var3) * var14;
               float var25 = var3 + (var6 - var3) * var15;
               this.a(var4, var22, var20, var4, var23, var20, var4, var23, var21, var4, var22, var21, var16, var17, var17, var16, (byte)0);
               this.a(var1, var22, var21, var1, var23, var21, var1, var23, var20, var1, var22, var20, var16, var17, var17, var16, (byte)0);
               this.a(var18, var22, var6, var19, var22, var6, var19, var23, var6, var18, var23, var6, var16, var16, var17, var17, (byte)0);
               this.a(var19, var22, var3, var18, var22, var3, var18, var23, var3, var19, var23, var3, var16, var16, var17, var17, (byte)0);
               this.a(var18, var5, var24, var18, var5, var25, var19, var5, var25, var19, var5, var24, var8, var8, var8, var8, (byte)0);
               this.a(var18, var2, var24, var19, var2, var24, var19, var2, var25, var18, var2, var25, var7, var7, var7, var7, (byte)0);
            }
         }
      }
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      this.a(var4, var2, var3, var4, var5, var3, var4, var5, var6, var4, var2, var6, var7, var8, var8, var7, (byte)0);
      this.a(var1, var2, var6, var1, var5, var6, var1, var5, var3, var1, var2, var3, var7, var8, var8, var7, (byte)0);
      this.a(var1, var5, var3, var1, var5, var6, var4, var5, var6, var4, var5, var3, var8, var8, var8, var8, (byte)0);
      this.a(var1, var2, var3, var4, var2, var3, var4, var2, var6, var1, var2, var6, var7, var7, var7, var7, (byte)0);
      this.a(var1, var2, var6, var4, var2, var6, var4, var5, var6, var1, var5, var6, var7, var7, var8, var8, (byte)0);
      this.a(var4, var2, var3, var1, var2, var3, var1, var5, var3, var4, var5, var3, var7, var7, var8, var8, (byte)0);
   }

   public void a(CombatB.I_b var1, int var2, int var3, int var4, float var5, int var6, float var7, float var8, byte var9) {
      this.a(var1, var2, var3, var4, var4, var5, var5, var6, var6, var7, var7, var8, var9);
   }

   public void a(
      CombatB.I_b var1, int var2, int var3, int var4, int var5, float var6, float var7, int var8, int var9, float var10, float var11, float var12, byte var13
   ) {
      var2 = Math.min(48, Math.max(1, var2));
      var3 = Math.min(32, Math.max(1, var3));
      float[] var14 = this.f_o;
      boolean var15 = this.f_K && var13 == 1;
      if (var15) {
         float var16 = this.f_m ? 1.0F : this.f_l;
         var6 *= var16;
         var7 *= var16;
         float var17 = this.f_m ? 1.0F : 0.6F + 0.4F * this.f_l;
         var10 *= var17;
         var11 *= var17;
         var12 *= 1.35F;
      } else if (this.f_K && var13 == 2) {
         var6 *= 0.75F;
         var7 *= 0.75F;
         var10 *= 0.75F;
         var11 *= 0.75F;
      }

      for (int var42 = 0; var42 <= var3; var42++) {
         float var44 = (float)var42 / var3;
         int var18 = var4 == var5 ? var4 : a(var4, var5, var44);
         int var19 = var8 == var9 ? var8 : a(var8, var9, var44);
         float var20 = var6 + (var7 - var6) * var44;
         float var21 = var10 + (var11 - var10) * var44;

         for (int var22 = 0; var22 <= var2; var22++) {
            var1.at((float)var22 / var2, var44, this.f_H, this.f_I);
            this.f(this.f_H[0], this.f_H[1], this.f_H[2]);
            int var23 = var42 * (var2 + 1) + var22;
            float var24 = this.f_r[0];
            float var25 = this.f_r[1];
            float var26 = this.f_r[2];
            this.f_F[var23 * 3] = var24;
            this.f_F[var23 * 3 + 1] = var25;
            this.f_F[var23 * 3 + 2] = var26;
            float var27 = var14[0] * this.f_I[0] + var14[1] * this.f_I[1] + var14[2] * this.f_I[2];
            float var28 = var14[4] * this.f_I[0] + var14[5] * this.f_I[1] + var14[6] * this.f_I[2];
            float var29 = var14[8] * this.f_I[0] + var14[9] * this.f_I[1] + var14[10] * this.f_I[2];
            float var30 = (float)Math.sqrt(var27 * var27 + var28 * var28 + var29 * var29);
            float var31 = this.f_B - var24;
            float var32 = this.f_C - var25;
            float var33 = this.f_D - var26;
            float var34 = (float)Math.sqrt(var31 * var31 + var32 * var32 + var33 * var33);
            float var35 = !(var30 < 1.0E-9F) && !(var34 < 1.0E-9F) ? Math.abs((var27 * var31 + var28 * var32 + var29 * var33) / (var30 * var34)) : 0.0F;
            float var36 = (float)Math.pow(1.0F - Math.min(1.0F, var35), var12);
            if (var15) {
               float var37 = !(var30 < 1.0E-9F) && !(var34 < 1.0E-9F)
                  ? this.a(var27 / var30, var28 / var30, var29 / var30, var31 / var34, var32 / var34, var33 / var34, 48.0F)
                  : 0.0F;
               int var38 = b(a(var18, var19, var36), 1.0F);
               float var39 = var20 + (var21 - var20) * var36;
               this.f_G[var23] = this.a(var38, var39, var36 * 0.3F, var37, var24, var25, var26);
            } else {
               this.f_G[var23] = b(a(var18, var19, var36), var20 + (var21 - var20) * var36);
            }
         }
      }

      for (int var43 = 0; var43 < var3; var43++) {
         for (int var45 = 0; var45 < var2; var45++) {
            if (this.f_h >= 16000) {
               return;
            }

            int var46 = var43 * (var2 + 1) + var45;
            int var47 = var46 + 1;
            int var48 = var46 + var2 + 2;
            int var49 = var46 + var2 + 1;
            int var50 = this.f_h * 12;
            System.arraycopy(this.f_F, var46 * 3, this.f_e, var50, 3);
            System.arraycopy(this.f_F, var47 * 3, this.f_e, var50 + 3, 3);
            System.arraycopy(this.f_F, var48 * 3, this.f_e, var50 + 6, 3);
            System.arraycopy(this.f_F, var49 * 3, this.f_e, var50 + 9, 3);
            this.a(this.f_G[var46], this.f_G[var47], this.f_G[var48], this.f_G[var49], var13);
         }
      }
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      if (this.f_h + 2 <= 16000) {
         this.f(var1, var2, var3);
         float var10 = this.f_r[0];
         float var11 = this.f_r[1];
         float var12 = this.f_r[2];
         this.f(var4, var5, var6);
         float var13 = this.f_r[0];
         float var14 = this.f_r[1];
         float var15 = this.f_r[2];
         float var16 = var13 - var10;
         float var17 = var14 - var11;
         float var18 = var15 - var12;
         float var19 = this.f_B - (var10 + var13) * 0.5F;
         float var20 = this.f_C - (var11 + var14) * 0.5F;
         float var21 = this.f_D - (var12 + var15) * 0.5F;
         float var22 = var17 * var21 - var18 * var20;
         float var23 = var18 * var19 - var16 * var21;
         float var24 = var16 * var20 - var17 * var19;
         float var25 = (float)Math.sqrt(var22 * var22 + var23 * var23 + var24 * var24);
         if (!(var25 < 1.0E-9F)) {
            float var26 = var7 * this.f() * 0.5F / var25;
            var22 *= var26;
            var23 *= var26;
            var24 *= var26;
            int var27 = var8 & 16777215;
            int var28 = var9 & 16777215;
            this.b(
               var10 - var22,
               var11 - var23,
               var12 - var24,
               var10,
               var11,
               var12,
               var13,
               var14,
               var15,
               var13 - var22,
               var14 - var23,
               var15 - var24,
               var27,
               var8,
               var9,
               var28,
               (byte)2
            );
            this.b(
               var10,
               var11,
               var12,
               var10 + var22,
               var11 + var23,
               var12 + var24,
               var13 + var22,
               var14 + var23,
               var15 + var24,
               var13,
               var14,
               var15,
               var8,
               var27,
               var28,
               var9,
               (byte)2
            );
         }
      }
   }

   public void b(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      this.a(var1, var2, var3, var4, var5, var6, var7 * 4.0F, var9, var9);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var8);
   }

   public void a(float var1, float var2, float var3, float var4, int var5) {
      if (this.f_h + 12 <= 16000 && var5 >>> 24 != 0 && !(var4 <= 0.0F)) {
         this.f(var1, var2, var3);
         float var6 = this.f_r[0];
         float var7 = this.f_r[1];
         float var8 = this.f_r[2];
         float var9 = var4 * this.f();
         int var10 = b(var5, 0.32F);
         this.a(var6, var7, var8, var9, var10, var10 & 16777215, 8);
         int var11 = a(var5, -1, 0.45F);
         this.a(var6, var7, var8, var9 * 0.38F, var11, var5 & 16777215 | (var5 >>> 24) / 3 << 24, 8);
      }
   }

   private void a(float var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      float var8 = 0.0F;
      float var9 = 0.0F;
      float var10 = 0.0F;

      for (int var11 = 0; var11 <= var7; var11++) {
         double var12 = 6.283185307179586 * var11 / var7;
         float var14 = (float)Math.cos(var12) * var4;
         float var15 = (float)Math.sin(var12) * var4;
         float var16 = var1 + this.f_v * var14 + this.f_y * var15;
         float var17 = var2 + this.f_w * var14 + this.f_z * var15;
         float var18 = var3 + this.f_x * var14 + this.f_A * var15;
         if (var11 > 0) {
            this.b(var1, var2, var3, var8, var9, var10, var16, var17, var18, var16, var17, var18, var5, var6, var6, var6, (byte)2);
         }

         var8 = var16;
         var9 = var17;
         var10 = var18;
      }
   }

   public void b(float var1, float var2, float var3, float var4, int var5) {
      if (this.f_h + 16 <= 16000 && var5 >>> 24 != 0 && !(var4 <= 0.0F)) {
         this.f(var1, var2, var3);
         float var6 = this.f_r[0];
         float var7 = this.f_r[1];
         float var8 = this.f_r[2];
         float var9 = var4 * this.f();
         float var10 = var9 * 0.12F;
         int var11 = var5 & 16777215;
         int var12 = a(var5, -1, 0.6F);

         for (int var13 = 0; var13 < 2; var13++) {
            float var14 = var13 == 0 ? this.f_v : this.f_y;
            float var15 = var13 == 0 ? this.f_w : this.f_z;
            float var16 = var13 == 0 ? this.f_x : this.f_A;
            float var17 = var13 == 0 ? this.f_y : this.f_v;
            float var18 = var13 == 0 ? this.f_z : this.f_w;
            float var19 = var13 == 0 ? this.f_A : this.f_x;
            this.b(
               var6 - var14 * var9,
               var7 - var15 * var9,
               var8 - var16 * var9,
               var6 + var17 * var10,
               var7 + var18 * var10,
               var8 + var19 * var10,
               var6 + var14 * var9,
               var7 + var15 * var9,
               var8 + var16 * var9,
               var6 - var17 * var10,
               var7 - var18 * var10,
               var8 - var19 * var10,
               var11,
               var12,
               var11,
               var12,
               (byte)2
            );
         }

         this.a(var6, var7, var8, var9 * 0.45F, b(var5, 0.5F), var11, 8);
      }
   }

   public void c(float var1, float var2, float var3, float var4, int var5) {
      if (this.f_h + 40 <= 16000 && var5 >>> 24 != 0 && !(var4 <= 0.0F)) {
         this.f(var1, var2, var3);
         float var6 = this.f_r[0];
         float var7 = this.f_r[1];
         float var8 = this.f_r[2];
         float var9 = var4 * this.f();
         int var10 = var5 >>> 24;
         int var11 = b(var5, 0.3F);
         int var12 = b(var5, 0.1F);
         this.a(var6, var7, var8, var9 * 0.42F, var9, var12, var12 & 16777215, 12);
         this.a(var6, var7, var8, var9 * 0.16F, var9 * 0.42F, var11, var12, 12);
         this.a(var6, var7, var8, var9 * 0.16F, a(var5, -1, 0.7F) & 16777215 | var10 << 24, var11, 12);
      }
   }

   private void a(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      float var9 = 0.0F;
      float var10 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;

      for (int var15 = 0; var15 <= var8; var15++) {
         double var16 = 6.283185307179586 * var15 / var8;
         float var18 = (float)Math.cos(var16);
         float var19 = (float)Math.sin(var16);
         float var20 = this.f_v * var18 + this.f_y * var19;
         float var21 = this.f_w * var18 + this.f_z * var19;
         float var22 = this.f_x * var18 + this.f_A * var19;
         float var23 = var1 + var20 * var4;
         float var24 = var2 + var21 * var4;
         float var25 = var3 + var22 * var4;
         float var26 = var1 + var20 * var5;
         float var27 = var2 + var21 * var5;
         float var28 = var3 + var22 * var5;
         if (var15 > 0) {
            this.b(var9, var10, var11, var12, var13, var14, var26, var27, var28, var23, var24, var25, var6, var7, var7, var6, (byte)2);
         }

         var9 = var23;
         var10 = var24;
         var11 = var25;
         var12 = var26;
         var13 = var27;
         var14 = var28;
      }
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6) {
      if (this.f_h + 34 <= 16000 && var6 >>> 24 != 0 && !(var4 <= 0.0F)) {
         this.f(var1, var2, var3);
         float var7 = this.f_r[0];
         float var8 = this.f_r[1];
         float var9 = this.f_r[2];
         float var10 = var4 * this.f();
         int var11 = var6 >>> 24;
         int var12 = b(var6, 0.16F);
         this.a(var7, var8, var9, var10 * 1.7F, var12, var12 & 16777215, 10);
         int var13 = a(var6, -1, 0.75F) & 16777215 | var11 << 24;
         int var14 = b(var6, 0.85F);
         float var15 = 0.0F;
         float var16 = 0.0F;
         float var17 = 0.0F;

         for (int var18 = 0; var18 <= 10; var18++) {
            double var19 = var5 + 1.5707963267948966 + 6.283185307179586 * var18 / 10.0;
            float var21 = (var18 & 1) == 0 ? var10 : var10 * 0.42F;
            float var22 = (float)Math.cos(var19) * var21;
            float var23 = (float)Math.sin(var19) * var21;
            float var24 = var7 + this.f_v * var22 + this.f_y * var23;
            float var25 = var8 + this.f_w * var22 + this.f_z * var23;
            float var26 = var9 + this.f_x * var22 + this.f_A * var23;
            if (var18 > 0) {
               int var27 = (var18 & 1) == 0 ? var14 : b(var6, 0.95F);
               int var28 = (var18 & 1) == 0 ? b(var6, 0.95F) : var14;
               this.b(var7, var8, var9, var15, var16, var17, var24, var25, var26, var24, var25, var26, var13, var28, var27, var27, (byte)2);
            }

            var15 = var24;
            var16 = var25;
            var17 = var26;
         }
      }
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, byte var9) {
      for (int var10 = 0; var10 < var8; var10++) {
         float var11 = (float)(6.283185307179586 * var10 / var8);
         float var12 = (float)(6.283185307179586 * (var10 + 1) / var8);
         this.a(
            var1,
            var2,
            var3,
            var1 + (float)Math.cos(var11) * var4,
            var2,
            var3 + (float)Math.sin(var11) * var5,
            var1 + (float)Math.cos(var12) * var4,
            var2,
            var3 + (float)Math.sin(var12) * var5,
            var6,
            var7,
            var7,
            var9
         );
      }
   }

   public void b(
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
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      int var16,
      byte var17
   ) {
      if (this.f_h < 16000) {
         int var18 = this.f_h * 12;
         this.f_e[var18] = var1;
         this.f_e[var18 + 1] = var2;
         this.f_e[var18 + 2] = var3;
         this.f_e[var18 + 3] = var4;
         this.f_e[var18 + 4] = var5;
         this.f_e[var18 + 5] = var6;
         this.f_e[var18 + 6] = var7;
         this.f_e[var18 + 7] = var8;
         this.f_e[var18 + 8] = var9;
         this.f_e[var18 + 9] = var10;
         this.f_e[var18 + 10] = var11;
         this.f_e[var18 + 11] = var12;
         this.a(var13, var14, var15, var16, var17);
      }
   }

   public static int a(int var0, float var1) {
      int var2 = Math.min(255, Math.round((var0 >> 16 & 0xFF) * var1));
      int var3 = Math.min(255, Math.round((var0 >> 8 & 0xFF) * var1));
      int var4 = Math.min(255, Math.round((var0 & 0xFF) * var1));
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public static int b(int var0, float var1) {
      int var2 = Math.max(0, Math.min(255, Math.round((var0 >>> 24) * var1)));
      return var2 << 24 | var0 & 16777215;
   }

   public static int c(int var0, float var1) {
      return Math.max(0, Math.min(255, Math.round(255.0F * var1))) << 24 | var0 & 16777215;
   }

   public static int a(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = var0 >>> 24;
      int var4 = var0 >> 16 & 0xFF;
      int var5 = var0 >> 8 & 0xFF;
      int var6 = var0 & 0xFF;
      int var7 = var1 >>> 24;
      int var8 = var1 >> 16 & 0xFF;
      int var9 = var1 >> 8 & 0xFF;
      int var10 = var1 & 0xFF;
      return Math.round(var3 + (var7 - var3) * var2) << 24
         | Math.round(var4 + (var8 - var4) * var2) << 16
         | Math.round(var5 + (var9 - var5) * var2) << 8
         | Math.round(var6 + (var10 - var6) * var2);
   }

   public void a(int[] var1) {
      for (int var2 = 0; var2 < this.f_h; var2++) {
         int var3 = var2 * 12;
         float var4 = (this.f_e[var3] + this.f_e[var3 + 3] + this.f_e[var3 + 6] + this.f_e[var3 + 9]) * 0.25F - this.f_B;
         float var5 = (this.f_e[var3 + 1] + this.f_e[var3 + 4] + this.f_e[var3 + 7] + this.f_e[var3 + 10]) * 0.25F - this.f_C;
         float var6 = (this.f_e[var3 + 2] + this.f_e[var3 + 5] + this.f_e[var3 + 8] + this.f_e[var3 + 11]) * 0.25F - this.f_D;
         float var7 = -((float)Math.sqrt(var4 * var4 + var5 * var5 + var6 * var6));
         if (this.f_D > 1.0F) {
            var7 += this.f_n[var2];
         }

         int var8 = Float.floatToIntBits(var7);
         var8 = var8 >= 0 ? var8 : var8 ^ 2147483647;
         this.f_J[var2] = (long)var8 << 32 | var2 & 4294967295L;
      }

      Arrays.sort(this.f_J, 0, this.f_h);

      for (int var9 = 0; var9 < this.f_h; var9++) {
         var1[var9] = (int)this.f_J[var9];
      }
   }

   public void a(CombatB.I_a var1, float var2, float var3, float var4) {
      float var5 = this.f_D > 1.0F ? this.f_D : 90.0F;
      this.a(this.f_T);

      for (int var6 = 0; var6 < this.f_h; var6++) {
         int var7 = this.f_T[var6];
         int var8 = var7 * 12;
         float var9 = var5 / Math.max(1.0F, var5 - this.f_e[var8 + 2]);
         float var10 = var5 / Math.max(1.0F, var5 - this.f_e[var8 + 5]);
         float var11 = var5 / Math.max(1.0F, var5 - this.f_e[var8 + 8]);
         float var12 = var5 / Math.max(1.0F, var5 - this.f_e[var8 + 11]);
         int var13 = var7 * 4;
         var1.a(
            var2 + this.f_e[var8] * var4 * var9,
            var3 - this.f_e[var8 + 1] * var4 * var9,
            var2 + this.f_e[var8 + 3] * var4 * var10,
            var3 - this.f_e[var8 + 4] * var4 * var10,
            var2 + this.f_e[var8 + 6] * var4 * var11,
            var3 - this.f_e[var8 + 7] * var4 * var11,
            var2 + this.f_e[var8 + 9] * var4 * var12,
            var3 - this.f_e[var8 + 10] * var4 * var12,
            this.f_f[var13],
            this.f_f[var13 + 1],
            this.f_f[var13 + 2],
            this.f_f[var13 + 3]
         );
      }
   }

   public interface I_a {
      void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12);
   }

   public interface I_b {
      void at(float var1, float var2, float[] var3, float[] var4);
   }
}
