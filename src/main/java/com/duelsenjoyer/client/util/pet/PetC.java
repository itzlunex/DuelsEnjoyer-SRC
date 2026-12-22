package com.duelsenjoyer.client.util.pet;

import java.util.Arrays;

public final class PetC {
   public static final int f_a = 160;
   private static final int[] f_k = new int[]{1, 3, 7, 5, 0, 4, 6, 2, 2, 6, 7, 3, 0, 1, 5, 4, 4, 5, 7, 6, 0, 2, 3, 1};
   private final float[] f_l = new float[48];
   private final float[] f_m = new float[48];
   private final float[] f_n = new float[48];
   private final float[] f_o = new float[192];
   private final float[] f_p = new float[12];
   public final float[] f_b = new float[7680];
   public final int[] f_c = new int[7680];
   public final int[] f_d = new int[320];
   public final int[] f_e = new int[320];
   public final int[] f_f = new int[320];
   public int f_g;
   public int f_h;
   private float f_q = -0.45F;
   private float f_r = 0.78F;
   private float f_s = 0.43F;
   private float f_t = 0.0F;
   private float f_u = 0.34F;
   private float f_v = 0.94F;
   public float f_i = 1.0F;
   public float f_j = 0.22F;
   private final int[] f_w = new int[160];
   private final float[] f_x = new float[7680];
   private final float[] f_y = new float[320];
   private final int[] f_z = new int[320];

   public void a(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = (float)Math.sqrt(var1 * var1 + var2 * var2 + var3 * var3);
      float var8 = (float)Math.sqrt(var4 * var4 + var5 * var5 + var6 * var6);
      this.f_q = var1 / var7;
      this.f_r = var2 / var7;
      this.f_s = var3 / var7;
      this.f_t = var4 / var8;
      this.f_u = var5 / var8;
      this.f_v = var6 / var8;
   }

   private static float a(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   private static float b(float var0) {
      var0 = a(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float c(float var0) {
      return (float)Math.sin(var0);
   }

   private void a(int var1, float var2, float var3, float var4) {
      this.f_n[var1 * 3] = this.f_n[var1 * 3] * var2;
      this.f_n[var1 * 3 + 1] = this.f_n[var1 * 3 + 1] * var3;
      this.f_n[var1 * 3 + 2] = this.f_n[var1 * 3 + 2] * var4;
   }

   private void a(PetA var1, PetD var2) {
      System.arraycopy(var1.f_aI, 0, this.f_l, 0, 48);
      Arrays.fill(this.f_m, 0.0F);
      Arrays.fill(this.f_n, 1.0F);
      float var3 = 3.1415927F;
      float var4 = var2.f_r;
      float var5 = var2.f_u;
      float var6 = var2.f_s;
      float var7 = c(var6);
      float var8 = var2.f_S;
      float var9 = 1.0F - var8;
      float var10 = var1.f_aH[22];
      boolean var11 = var1.f_ao == 2 || var1.f_ao == 3;
      float var12 = c(var4 * (var8 > 0.5F ? 1.4F : 2.3F)) * (1.0F + var8);
      this.a(1, 1.0F + 0.012F * var12, 1.0F + 0.026F * var12, 1.0F + 0.012F * var12);
      switch (var1.f_ao) {
         case 0:
         case 4:
            float var26 = var1.f_ax * var5;
            float var29 = var1.f_ao == 0 ? a((var2.f_i - 5.2F) / 2.0F, 0.0F, 1.0F) : 0.0F;
            float var32 = var7 * var26;
            float var16 = var7 * var26;
            float var17 = -var7 * var26;
            float var18 = -var7 * var26;
            float var19 = -c(var6 - 0.9F) * var26;
            int var20 = var1.f_az ? 2 : 0;
            this.f_l[21 + var20] = this.f_l[21 + var20] + var32;
            this.f_l[24 + var20] = this.f_l[24 + var20] + (var17 + (var32 - var17) * var29);
            this.f_l[27 + var20] = this.f_l[27 + var20] + (var18 + (var19 - var18) * var29);
            this.f_l[30 + var20] = this.f_l[30 + var20] + (var16 + (var19 - var16) * var29);
            this.f_m[1] = this.f_m[1] + Math.abs((float)Math.cos(var6)) * (var1.f_ao == 4 ? 0.35F : 0.6F) * var5;
            this.f_l[3] = this.f_l[3] + (0.035F * c(2.0F * var6) * var5 + 0.08F * var29 * c(var6));
            this.f_l[6] = this.f_l[6] - 0.04F * c(2.0F * var6) * var5;
            if (var1.f_az) {
               this.f_l[2] = this.f_l[2] + 0.05F * c(2.0F * var6) * var5;
            }

            if (var1.f_ao == 4) {
               this.f_l[2] = this.f_l[2] + (var7 * 0.15F * var5 + c(var4 * 1.4F) * 0.025F * var9);
               float var21 = Math.abs(var7) * 0.3F * var5 + 0.06F * (c(var4 * 2.0F) * 0.5F + 0.5F);
               this.f_l[35] = this.f_l[35] + var21;
               this.f_l[38] = this.f_l[38] - var21;
            }
            break;
         case 1:
            float var25 = var2.f_v;
            this.f_l[21] = this.f_l[21] - 0.75F * var25;
            this.f_l[24] = this.f_l[24] - 0.75F * var25;
            this.f_l[27] = this.f_l[27] + 0.95F * var25;
            this.f_l[30] = this.f_l[30] + 0.95F * var25;
            this.f_l[3] = this.f_l[3] + a(-var2.f_j * 0.05F, -0.3F, 0.3F) * var25;
            break;
         case 2:
            float var24 = c(var2.f_t);
            float var28 = var1.f_av * (1.0F - 0.6F * var8);
            this.f_l[35] = this.f_l[35] + var24 * var28;
            this.f_l[38] = this.f_l[38] - var24 * var28;
            this.f_m[1] = this.f_m[1] + (c(var4 * 2.3F) * 0.9F - var24 * 0.25F * (1.0F - var8));
            this.f_l[3] = this.f_l[3] + a(var2.f_i * 0.06F, 0.0F, 0.38F);
            float var15 = 0.3F + var2.f_O * 0.6F;
            this.f_l[21] = this.f_l[21] + var15;
            this.f_l[24] = this.f_l[24] + var15;
            this.f_l[27] = this.f_l[27] + var15;
            this.f_l[30] = this.f_l[30] + var15;
            break;
         case 3:
            if (var1.f_ap == 8) {
               float var13 = c(var4 * 2.6F);
               this.a(2, 1.0F + 0.05F * var13, 1.0F - 0.06F * var13, 1.0F + 0.05F * var13);
            }

            this.f_m[1] = this.f_m[1] + c(var4 * 1.5F) * 1.1F;

            for (int var22 = 0; var22 < 4; var22++) {
               int var14 = 7 + var22;
               this.f_l[var14 * 3] = this.f_l[var14 * 3] + (0.2F * c(var4 * 2.4F + var22 * 1.6F) + var2.f_O * 0.9F);
               this.f_l[var14 * 3 + 2] = this.f_l[var14 * 3 + 2] + 0.08F * c(var4 * 1.9F + var22);
            }

            float var23 = 0.25F * c(var4 * 1.9F) + 0.1F;
            this.f_l[35] = this.f_l[35] + var23;
            this.f_l[38] = this.f_l[38] - var23;
            this.f_l[15] = this.f_l[15] + 0.22F * c(var4 * 1.7F);
            this.f_l[18] = this.f_l[18] + 0.32F * c(var4 * 1.7F - 0.9F);
            this.f_l[3] = this.f_l[3] + a(var2.f_i * 0.05F, 0.0F, 0.28F);
      }

      float var27 = var2.f_w;
      this.a(0, 1.0F + var27 * 0.55F, 1.0F - var27, 1.0F + var27 * 0.55F);
      if (var1.f_ay && var2.f_R > 0.001F) {
         float var30 = var2.f_R;
         this.f_l[3] = this.f_l[3] - 0.42F * var30;
         this.f_m[1] = this.f_m[1] - 0.25F * var10 * var30;
         this.f_l[27] = this.f_l[27] - 1.2F * var30;
         this.f_l[30] = this.f_l[30] - 1.2F * var30;
         this.f_l[21] = this.f_l[21] + 0.42F * var30;
         this.f_l[24] = this.f_l[24] + 0.42F * var30;
         this.f_l[15] = this.f_l[15] - 0.45F * var30;
         this.f_l[6] = this.f_l[6] + 0.3F * var30;
      }

      if (var8 > 0.001F) {
         if (!var11) {
            this.f_l[21] = this.f_l[21] - 1.35F * var8;
            this.f_l[24] = this.f_l[24] - 1.35F * var8;
            this.f_l[27] = this.f_l[27] + 1.35F * var8;
            this.f_l[30] = this.f_l[30] + 1.35F * var8;
            this.f_m[1] = this.f_m[1] - var10 * 0.72F * var8;
         }

         this.f_l[6] = this.f_l[6] + 0.28F * var8;
         this.f_l[7] = this.f_l[7] + 0.22F * var8;
         this.f_l[8] = this.f_l[8] + 0.12F * var8;
         this.f_l[16] = this.f_l[16] + 0.8F * var8;
         this.f_l[35] = this.f_l[35] - 0.2F * var8;
         this.f_l[38] = this.f_l[38] + 0.2F * var8;
      }

      this.f_l[6] = this.f_l[6] - 0.42F * var2.f_T;
      this.f_l[45] = this.f_l[45] + 0.55F * var2.f_T;
      if (var2.f_U > 0.001F) {
         this.f_l[6] = this.f_l[6] + (0.45F * var2.f_U + c(var4 * 17.0F) * 0.06F * var2.f_U);
         this.f_l[7] = this.f_l[7] + c(var4 * 2.7F) * 0.35F * var2.f_U;
      }

      if (var2.f_V > 0.001F) {
         this.f_l[7] = this.f_l[7] + c(var2.f_ad * 2.1F) * 0.95F * var2.f_V;
         this.f_l[8] = this.f_l[8] + c(var2.f_ad * 2.1F) * 0.12F * var2.f_V;
      }

      if (var2.f_X > 0.001F) {
         this.f_m[1] = this.f_m[1] + Math.abs(c(var2.f_ad * 7.0F)) * 2.2F * var2.f_X;
         this.f_l[2] = this.f_l[2] + c(var2.f_ad * 14.0F) * 0.1F * var2.f_X;
         this.f_l[16] = this.f_l[16] + c(var2.f_ad * 20.0F) * 0.45F * var2.f_X;
      }

      if (var2.f_Y > 0.001F && !var11) {
         this.f_m[1] = this.f_m[1] + Math.abs(c(var4 * 6.5F)) * 0.7F * var2.f_Y * (1.0F - var5);
      }

      float var31 = var2.f_W;
      float var33 = var2.f_Z;
      if (var1.f_ap == 9) {
         float var34 = Math.max(0.001F, var31);
         this.a(13, var34, var34, var34);
      }

      if (var31 > 0.001F) {
         switch (var1.f_ap) {
            case 0:
               this.f_l[1] = this.f_l[1] + 6.2831855F * b(var33);
               this.f_m[1] = this.f_m[1] + c(3.1415927F * var33) * 1.6F;
               break;
            case 1:
               this.f_m[1] = this.f_m[1] + Math.abs(c(var33 * 2.0F * 3.1415927F)) * 3.0F * var31;
               break;
            case 2:
               this.f_l[40] = this.f_l[40] + 12.566371F * b(var33);
               break;
            case 3:
               float var38 = (c(var33 * 3.1415927F * 8.0F) * 0.7F + 0.45F) * var31;
               this.f_l[35] = this.f_l[35] + var38;
               this.f_l[38] = this.f_l[38] - var38;
               this.f_m[1] = this.f_m[1] + Math.abs(c(var33 * 3.1415927F * 4.0F)) * 1.2F * var31;
               break;
            case 4:
               this.f_l[3] = this.f_l[3] + 0.55F * var31;
               this.f_l[6] = this.f_l[6] + 0.85F * var31;
               this.a(0, 1.0F - 0.1F * var31, 1.0F - 0.16F * var31, 1.0F - 0.1F * var31);
               this.f_l[21] = this.f_l[21] - 1.1F * var31;
               this.f_l[24] = this.f_l[24] - 1.1F * var31;
               this.f_l[27] = this.f_l[27] + 1.1F * var31;
               this.f_l[30] = this.f_l[30] + 1.1F * var31;
               this.f_l[2] = this.f_l[2] + c(var33 * 3.1415927F * 6.0F) * 0.12F * var31;
               break;
            case 5:
               float var37 = (0.35F + 0.35F * c(var33 * 3.1415927F * 10.0F)) * var31;
               this.f_l[34] = this.f_l[34] + var37;
               this.f_l[37] = this.f_l[37] - var37;
               this.f_l[33] = this.f_l[33] - 0.5F * var31;
               this.f_l[36] = this.f_l[36] - 0.5F * var31;
               this.f_l[2] = this.f_l[2] + c(var33 * 3.1415927F * 4.0F) * 0.1F * var31;
               break;
            case 6:
               this.f_l[0] = this.f_l[0] - 6.2831855F * b(var33);
               this.f_m[1] = this.f_m[1] + c(3.1415927F * var33) * 4.0F;
               break;
            case 7:
               this.f_l[2] = this.f_l[2] + c(var33 * 3.1415927F * 8.0F) * 0.2F * var31;
               this.f_l[16] = this.f_l[16] + c(var33 * 3.1415927F * 12.0F) * 0.5F * var31;
               this.f_l[8] = this.f_l[8] - c(var33 * 3.1415927F * 8.0F) * 0.12F * var31;
               break;
            case 8:
               float var36 = c(var33 * 3.1415927F * 4.0F) * var31;
               this.a(0, 1.0F - 0.1F * var36, 1.0F + 0.18F * var36, 1.0F - 0.1F * var36);
               break;
            case 9:
               this.f_l[0] = this.f_l[0] - 0.25F * var31;
               break;
            case 10:
               float var35 = var10;
               this.f_l[3] = this.f_l[3] - 1.05F * var31;
               this.f_m[1] = this.f_m[1] + var35 * 0.55F * var31;
               this.f_l[27] = this.f_l[27] + 1.05F * var31;
               this.f_l[30] = this.f_l[30] + 1.05F * var31;
               this.f_l[21] = this.f_l[21] - (0.5F + 0.25F * c(var33 * 3.1415927F * 6.0F)) * var31;
               this.f_l[24] = this.f_l[24] - (0.5F - 0.25F * c(var33 * 3.1415927F * 6.0F)) * var31;
               this.f_l[6] = this.f_l[6] + 0.85F * var31;
               this.f_l[15] = this.f_l[15] - 0.6F * var31;
         }
      }

      this.f_l[7] = this.f_l[7] + var2.f_y;
      this.f_l[6] = this.f_l[6] + var2.f_z;
      float var39 = var1.f_aA;
      this.f_l[9] = this.f_l[9] + var2.f_A;
      this.f_l[12] = this.f_l[12] + var2.f_A;
      this.f_l[11] = this.f_l[11] + (-var2.f_C * var39 - 0.18F * var8 * var39);
      this.f_l[14] = this.f_l[14] + (var2.f_E * var39 + 0.18F * var8 * var39);
      this.f_l[16] = this.f_l[16] + var2.f_G;
      this.f_l[15] = this.f_l[15] + var2.f_I;
      this.f_l[19] = this.f_l[19] + var2.f_G * 0.8F;
      this.f_l[18] = this.f_l[18] + (var2.f_I * 0.6F + c(var4 * 1.8F) * 0.07F);
      this.f_l[39] = this.f_l[39] + var2.f_K * var1.f_aB;
      this.f_l[41] = this.f_l[41] + var2.f_M;
      this.f_l[42] = this.f_l[42] + var2.f_K * var1.f_aB * 0.6F;
      float var40 = var2.f_aa;
      var40 = var40 * var40 * (3.0F - 2.0F * var40);
      this.a(0, var40, var40, var40);
   }

   private static void a(
      float[] var0,
      int var1,
      float[] var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      float var13 = (float)Math.cos(var7);
      float var14 = (float)Math.sin(var7);
      float var15 = (float)Math.cos(var8);
      float var16 = (float)Math.sin(var8);
      float var17 = (float)Math.cos(var9);
      float var18 = (float)Math.sin(var9);
      float var19 = (var15 * var17 + var16 * var14 * var18) * var10;
      float var20 = (-var15 * var18 + var16 * var14 * var17) * var11;
      float var21 = var16 * var13 * var12;
      float var22 = var13 * var18 * var10;
      float var23 = var13 * var17 * var11;
      float var24 = -var14 * var12;
      float var25 = (-var16 * var17 + var15 * var14 * var18) * var10;
      float var26 = (var16 * var18 + var15 * var14 * var17) * var11;
      float var27 = var15 * var13 * var12;
      float var28 = var0[var1];
      float var29 = var0[var1 + 1];
      float var30 = var0[var1 + 2];
      float var31 = var0[var1 + 3];
      float var32 = var0[var1 + 4];
      float var33 = var0[var1 + 5];
      float var34 = var0[var1 + 6];
      float var35 = var0[var1 + 7];
      float var36 = var0[var1 + 8];
      var2[var3] = var28 * var19 + var29 * var22 + var30 * var25;
      var2[var3 + 1] = var28 * var20 + var29 * var23 + var30 * var26;
      var2[var3 + 2] = var28 * var21 + var29 * var24 + var30 * var27;
      var2[var3 + 3] = var31 * var19 + var32 * var22 + var33 * var25;
      var2[var3 + 4] = var31 * var20 + var32 * var23 + var33 * var26;
      var2[var3 + 5] = var31 * var21 + var32 * var24 + var33 * var27;
      var2[var3 + 6] = var34 * var19 + var35 * var22 + var36 * var25;
      var2[var3 + 7] = var34 * var20 + var35 * var23 + var36 * var26;
      var2[var3 + 8] = var34 * var21 + var35 * var24 + var36 * var27;
      var2[var3 + 9] = var28 * var4 + var29 * var5 + var30 * var6 + var0[var1 + 9];
      var2[var3 + 10] = var31 * var4 + var32 * var5 + var33 * var6 + var0[var1 + 10];
      var2[var3 + 11] = var34 * var4 + var35 * var5 + var36 * var6 + var0[var1 + 11];
   }

   public void a(PetA var1, PetD var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var1, var2);
      float var8 = var7 * var1.f_aw;
      float var9 = (float)Math.cos(-var6);
      float var10 = (float)Math.sin(-var6);
      float[] var11 = this.f_p;
      var11[0] = var9 * var8;
      var11[1] = 0.0F;
      var11[2] = var10 * var8;
      var11[3] = 0.0F;
      var11[4] = var8;
      var11[5] = 0.0F;
      var11[6] = -var10 * var8;
      var11[7] = 0.0F;
      var11[8] = var9 * var8;
      var11[9] = var3;
      var11[10] = var4;
      var11[11] = var5;
      float[] var12 = var1.f_aH;

      for (int var13 = 0; var13 < 16; var13++) {
         int var14 = var1.f_aJ[var13];
         if (var14 < 0) {
            float var15 = var12[0] + this.f_m[0];
            float var16 = var12[1] + this.f_m[1];
            float var17 = var12[2] + this.f_m[2];
            a(var11, 0, this.f_o, 0, var15, var16, var17, this.f_l[0], this.f_l[1], this.f_l[2], this.f_n[0], this.f_n[1], this.f_n[2]);
         } else {
            float var40 = var12[var13 * 3] - var12[var14 * 3] + this.f_m[var13 * 3];
            float var42 = var12[var13 * 3 + 1] - var12[var14 * 3 + 1] + this.f_m[var13 * 3 + 1];
            float var44 = var12[var13 * 3 + 2] - var12[var14 * 3 + 2] + this.f_m[var13 * 3 + 2];
            a(
               this.f_o,
               var14 * 12,
               this.f_o,
               var13 * 12,
               var40,
               var42,
               var44,
               this.f_l[var13 * 3],
               this.f_l[var13 * 3 + 1],
               this.f_l[var13 * 3 + 2],
               this.f_n[var13 * 3],
               this.f_n[var13 * 3 + 1],
               this.f_n[var13 * 3 + 2]
            );
         }
      }

      Arrays.fill(this.f_w, -1);
      int var38 = 0;
      float var39 = Math.max(0.1F, var2.f_Q);
      float var41 = 0.82F + 0.18F * c(var2.f_r * 3.1F);

      for (int var43 = 0; var43 < 2; var43++) {
         if (var43 == 1) {
            this.f_g = var38;
            if (this.f_j <= 0.0F) {
               break;
            }
         }

         int var45 = 0;

         for (int var18 = Math.min(var1.f_aP, 160); var45 < var18 && var38 < 320; var45++) {
            int var19 = var1.f_aO[var45];
            if ((var43 != 1 || (var19 & 1) != 0 && (var19 & 34) == 0)
               && ((var19 & 4) == 0 || !(var2.f_Q < 0.45F))
               && ((var19 & 128) == 0 || !(var2.f_S > 0.5F))
               && ((var19 & 256) == 0 || !(var2.f_T < 0.22F))) {
               int var20 = var45 * 6;
               float var21 = var1.f_aK[var20];
               float var22 = var1.f_aK[var20 + 1];
               float var23 = var1.f_aK[var20 + 2];
               float var24 = var1.f_aK[var20 + 3];
               float var25 = var1.f_aK[var20 + 4];
               float var26 = var1.f_aK[var20 + 5];
               if ((var19 & 2) != 0) {
                  float var27 = (var22 + var25) * 0.5F;
                  float var28 = (var25 - var22) * 0.5F * var39;
                  if ((var19 & 4) != 0) {
                     var28 = (var25 - var22) * 0.5F;
                  }

                  var22 = var27 - var28;
                  var25 = var27 + var28;
               }

               if (var43 == 1) {
                  float var46 = 0.55F;
                  var21 -= var46;
                  var22 -= var46;
                  var23 -= var46;
                  var24 += var46;
                  var25 += var46;
                  var26 += var46;
               }

               int var47 = var1.f_aN[var45];
               int var48 = var47 * 12;
               float[] var29 = this.f_o;
               float var30 = var12[var47 * 3];
               float var31 = var12[var47 * 3 + 1];
               float var32 = var12[var47 * 3 + 2];
               int var33 = var38 * 24;

               for (int var34 = 0; var34 < 8; var34++) {
                  float var35 = ((var34 & 1) != 0 ? var24 : var21) - var30;
                  float var36 = ((var34 & 2) != 0 ? var25 : var22) - var31;
                  float var37 = ((var34 & 4) != 0 ? var26 : var23) - var32;
                  this.f_b[var33 + var34 * 3] = var29[var48] * var35 + var29[var48 + 1] * var36 + var29[var48 + 2] * var37 + var29[var48 + 9];
                  this.f_b[var33 + var34 * 3 + 1] = var29[var48 + 3] * var35 + var29[var48 + 4] * var36 + var29[var48 + 5] * var37 + var29[var48 + 10];
                  this.f_b[var33 + var34 * 3 + 2] = var29[var48 + 6] * var35 + var29[var48 + 7] * var36 + var29[var48 + 8] * var37 + var29[var48 + 11];
               }

               this.f_d[var38] = -1;
               this.f_f[var38] = var43 == 1 ? this.f_w[var45] : -1;
               this.f_e[var38] = var43 == 0 && var1.f_aR != null && var45 < var1.f_aR.length ? var1.f_aR[var45] : 0;
               if (var43 == 0) {
                  this.f_w[var45] = var38;
                  int var49 = var1.f_aQ != null && var45 < var1.f_aQ.length ? var1.f_aQ[var45] : -1;
                  if (var49 >= 0 && var49 < var45 && this.f_w[var49] >= 0) {
                     this.f_d[var38] = this.f_w[var49];
                  }
               }

               this.a(var1, var45, var19, var38, var21, var22, var23, var24, var25, var26, var2.f_r, var41, var43 == 1);
               var38++;
            }
         }
      }

      this.f_h = var38;
      if (this.f_g > var38) {
         this.f_g = var38;
      }
   }

   private void a(
      PetA var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, boolean var13
   ) {
      int var14 = var1.f_aL[var2];
      int var15 = var1.f_aM[var2];
      int var16 = var4 * 24;
      float[] var17 = this.f_b;
      boolean var18 = (var3 & 1) != 0;
      boolean var19 = (var3 & 2) != 0;
      float var20 = var9 - var6;
      float var21 = this.f_i;

      for (int var22 = 0; var22 < 6; var22++) {
         int var23 = f_k[var22 * 4];
         int var24 = f_k[var22 * 4 + 1];
         int var25 = f_k[var22 * 4 + 3];
         float var26 = var17[var16 + var23 * 3];
         float var27 = var17[var16 + var23 * 3 + 1];
         float var28 = var17[var16 + var23 * 3 + 2];
         float var29 = var17[var16 + var24 * 3] - var26;
         float var30 = var17[var16 + var24 * 3 + 1] - var27;
         float var31 = var17[var16 + var24 * 3 + 2] - var28;
         float var32 = var17[var16 + var25 * 3] - var26;
         float var33 = var17[var16 + var25 * 3 + 1] - var27;
         float var34 = var17[var16 + var25 * 3 + 2] - var28;
         float var35 = var30 * var34 - var31 * var33;
         float var36 = var31 * var32 - var29 * var34;
         float var37 = var29 * var33 - var30 * var32;
         float var38 = (float)Math.sqrt(var35 * var35 + var36 * var36 + var37 * var37);
         if (var38 < 1.0E-9F) {
            var35 = 0.0F;
            var36 = 1.0F;
            var37 = 0.0F;
         } else {
            var35 /= var38;
            var36 /= var38;
            var37 /= var38;
         }

         float var39 = var35 * this.f_q + var36 * this.f_r + var37 * this.f_s;
         float var40 = Math.max(0.0F, (var39 + 0.35F) / 1.35F);
         float var59;
         if (var18) {
            var59 = (var3 & 64) != 0 ? var12 : 1.0F;
            var59 *= 0.9F + 0.1F * var40;
         } else if (var19) {
            var59 = (0.9F + 0.14F * var40) * (0.25F + 0.75F * var21);
         } else {
            var59 = 0.44F + 0.58F * var40 + 0.1F * Math.max(0.0F, var36) - 0.12F * Math.max(0.0F, -var36);
         }

         float var42 = var35 * this.f_t + var36 * this.f_u + var37 * this.f_v;
         float var43 = !var18 && !var19 ? (float)Math.pow(1.0F - Math.max(0.0F, Math.min(1.0F, var42)), 3.0) * 0.24F * (var36 > -0.3F ? 1.0F : 0.0F) : 0.0F;

         for (int var44 = 0; var44 < 4; var44++) {
            int var45 = f_k[var22 * 4 + var44];
            boolean var46 = (var45 & 2) != 0;
            int var47;
            if ((var3 & 8) != 0) {
               float var48 = (var45 & 1) != 0 ? var8 : var5;
               float var49 = var46 ? var9 : var6;
               float var50 = (var45 & 4) != 0 ? var10 : var7;
               float var51 = 0.5F + 0.5F * c(var11 * 2.1F + (var48 * 0.6F + var49 * 0.45F + var50 * 0.7F) * 0.55F);
               var47 = a(var14, var15, var51);
            } else {
               var47 = var46 ? var14 : var15;
            }

            float var60 = var59;
            if (!var18 && !var19) {
               if (var22 != 2 && var22 != 3 && !var46 && var20 > 1.2F) {
                  var60 *= 0.83F;
               } else if (var22 == 3) {
                  var60 *= 0.7F;
               }

               float var61 = var46 ? var9 : var6;
               if (var61 < 2.5F) {
                  var60 *= 0.8F + 0.08F * Math.max(0.0F, var61);
               }

               var60 *= var21;
            }

            int var62 = var47 >> 16 & 0xFF;
            int var63 = var47 >> 8 & 0xFF;
            int var64 = var47 & 0xFF;
            float var52 = var62 * var60;
            float var53 = var63 * var60;
            float var54 = var64 * var60;
            if (!var18 && var60 < 1.0F) {
               float var55 = (1.0F - Math.min(1.0F, var60)) * 0.16F;
               var52 -= var52 * var55 * 0.6F;
               var54 += (255.0F - var54) * var55 * 0.25F * var21;
            }

            if (var43 > 0.0F) {
               float var65 = var43 * var21;
               var52 += (var62 * 0.5F + 128.0F) * var65;
               var53 += (var63 * 0.5F + 128.0F) * var65;
               var54 += (var64 * 0.5F + 135.0F) * var65;
            }

            int var66 = var13 ? Math.round(this.f_j * 255.0F * ((var3 & 64) != 0 ? var12 : 1.0F)) : 255;
            this.f_c[var16 + var22 * 4 + var44] = var66 << 24 | d(var52) << 16 | d(var53) << 8 | d(var54);
         }
      }
   }

   private static int d(float var0) {
      return var0 <= 0.0F ? 0 : (var0 >= 255.0F ? 255 : (int)var0);
   }

   public static int a(int var0, int var1, float var2) {
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      return 0xFF000000
         | Math.round(var3 + (var6 - var3) * var2) << 16
         | Math.round(var4 + (var7 - var4) * var2) << 8
         | Math.round(var5 + (var8 - var5) * var2);
   }

   public static int a(int var0, int var1) {
      return f_k[var0 * 4 + var1];
   }

   public void a(PetC.I_a var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = (float)Math.cos(var5);
      float var11 = (float)Math.sin(var5);
      float var12 = 70.0F;
      if (var8 > 0.0F && var9 >>> 24 != 0) {
         byte var13 = 18;
         int var14 = var9;
         int var15 = var9 & 16777215;
         float var16 = 0.0F;
         float var17 = 0.0F;
         float var18 = 0.0F;
         float var19 = 0.0F;
         float var20 = 0.0F;
         float var21 = 0.0F;
         float var22 = var7 - var6;
         float var23 = var22 * var10;
         float var24 = var22 * var11;
         float var25 = var12 / (var12 - var24);
         var20 = var2;
         var21 = var3 - var23 * var4 * var25;

         for (int var62 = 0; var62 <= var13; var62++) {
            var23 = (float)(6.283185307179586 * var62 / var13);
            var24 = (float)Math.cos(var23) * var8 * 0.55F;
            var25 = (float)Math.sin(var23) * var8 * 0.55F;
            float var26 = (float)Math.cos(var23) * var8;
            float var27 = (float)Math.sin(var23) * var8;
            float var28 = var7 - var6;
            float var29 = var28 * var10 - var25 * var11;
            float var30 = var28 * var11 + var25 * var10;
            float var31 = var12 / (var12 - var30);
            float var32 = var2 + var24 * var4 * var31;
            float var33 = var3 - var29 * var4 * var31;
            float var34 = var28 * var10 - var27 * var11;
            float var35 = var28 * var11 + var27 * var10;
            float var36 = var12 / (var12 - var35);
            float var37 = var2 + var26 * var4 * var36;
            float var38 = var3 - var34 * var4 * var36;
            if (var62 > 0) {
               var1.a(var20, var21, var16, var17, var32, var33, var20, var21, var14, var14, var14, var14);
               var1.a(var16, var17, var18, var19, var37, var38, var32, var33, var14, var15, var15, var14);
            }

            var16 = var32;
            var17 = var33;
            var18 = var37;
            var19 = var38;
         }
      }

      int var41 = this.f_h;
      float[] var42 = this.f_b;

      for (int var43 = 0; var43 < var41; this.f_z[var43] = var43++) {
         int var46 = var43 * 24;
         float var49 = 0.0F;

         for (int var52 = 0; var52 < 8; var52++) {
            float var54 = var42[var46 + var52 * 3];
            float var57 = var42[var46 + var52 * 3 + 1] - var6;
            float var60 = var42[var46 + var52 * 3 + 2];
            float var63 = var57 * var10 - var60 * var11;
            float var66 = var57 * var11 + var60 * var10;
            this.f_x[var46 + var52 * 3] = var54;
            this.f_x[var46 + var52 * 3 + 1] = var63;
            this.f_x[var46 + var52 * 3 + 2] = var66;
            var49 += var66;
         }

         this.f_y[var43] = -var49 / 8.0F;
      }

      for (int var44 = 0; var44 < var41; var44++) {
         int var47 = this.f_d[var44];
         if (var47 >= 0 && var47 < var41) {
            this.f_y[var44] = this.f_y[var47] - 0.001F * (var44 - var47);
         }

         int var50 = this.f_f[var44];
         if (var50 >= 0 && var50 < var41) {
            this.f_y[var44] = this.f_y[var50] - 4.0E-4F;
         }
      }

      a(this.f_z, this.f_y, 0, var41);

      for (int var45 = 0; var45 < var41; var45++) {
         int var48 = this.f_z[var45];
         int var51 = var48 * 24;
         int var53 = this.f_e[var48];

         for (int var55 = 0; var55 < 6; var55++) {
            if ((var53 & 1 << var55) == 0) {
               int var58 = f_k[var55 * 4];
               int var61 = f_k[var55 * 4 + 1];
               int var64 = f_k[var55 * 4 + 2];
               int var67 = f_k[var55 * 4 + 3];
               float var69 = this.f_x[var51 + var58 * 3];
               float var71 = this.f_x[var51 + var58 * 3 + 1];
               float var72 = this.f_x[var51 + var58 * 3 + 2];
               float var73 = this.f_x[var51 + var61 * 3] - var69;
               float var74 = this.f_x[var51 + var61 * 3 + 1] - var71;
               float var75 = this.f_x[var51 + var61 * 3 + 2] - var72;
               float var76 = this.f_x[var51 + var67 * 3] - var69;
               float var77 = this.f_x[var51 + var67 * 3 + 1] - var71;
               float var78 = this.f_x[var51 + var67 * 3 + 2] - var72;
               float var79 = var74 * var78 - var75 * var77;
               float var80 = var75 * var76 - var73 * var78;
               float var81 = var73 * var77 - var74 * var76;
               if (!(var79 * -var69 + var80 * -var71 + var81 * (var12 - var72) <= 0.0F)) {
                  float var82 = var12 / (var12 - var72);
                  float var83 = var12 / (var12 - this.f_x[var51 + var61 * 3 + 2]);
                  float var84 = var12 / (var12 - this.f_x[var51 + var64 * 3 + 2]);
                  float var39 = var12 / (var12 - this.f_x[var51 + var67 * 3 + 2]);
                  int var40 = var51 + var55 * 4;
                  var1.a(
                     var2 + var69 * var4 * var82,
                     var3 - var71 * var4 * var82,
                     var2 + this.f_x[var51 + var61 * 3] * var4 * var83,
                     var3 - this.f_x[var51 + var61 * 3 + 1] * var4 * var83,
                     var2 + this.f_x[var51 + var64 * 3] * var4 * var84,
                     var3 - this.f_x[var51 + var64 * 3 + 1] * var4 * var84,
                     var2 + this.f_x[var51 + var67 * 3] * var4 * var39,
                     var3 - this.f_x[var51 + var67 * 3 + 1] * var4 * var39,
                     this.f_c[var40],
                     this.f_c[var40 + 1],
                     this.f_c[var40 + 2],
                     this.f_c[var40 + 3]
                  );
               }
            }
         }
      }
   }

   private static void a(int[] var0, float[] var1, int var2, int var3) {
      for (int var4 = var2 + 1; var4 < var3; var4++) {
         int var5 = var0[var4];
         float var6 = var1[var5];

         int var7;
         for (var7 = var4 - 1; var7 >= var2 && var1[var0[var7]] < var6; var7--) {
            var0[var7 + 1] = var0[var7];
         }

         var0[var7 + 1] = var5;
      }
   }

   public void a(PetC.I_a var1, PetA var2, PetD var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this.a(var8);
      this.a(var2, var3, 0.0F, 0.0F, 0.0F, var4, 1.0F);
      boolean var10 = var2.f_ao == 2 || var2.f_ao == 3;
      float var11 = var2.f_aE * var2.f_aw;
      float var12 = var7 / Math.max(17.0F, var2.f_aG * var2.f_aw + (var10 ? 6.5F : 5.0F));
      float var13 = var10 ? -4.0F : 0.0F;
      this.a(var1, var5, var6, var12, var8, (var11 + var13) * 0.5F, var13, var2.f_aF * 1.3F * var2.f_aw, var9);
   }

   public void a(float var1) {
      float var2 = (float)Math.cos(var1);
      float var3 = (float)Math.sin(var1);
      float var4 = -0.5F;
      float var5 = 0.72F;
      float var6 = 0.55F;
      this.a(var4, var5 * var2 + var6 * var3, -var5 * var3 + var6 * var2, 0.0F, var3, var2);
      this.f_i = 1.0F;
   }

   public interface I_a {
      void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12);
   }
}
