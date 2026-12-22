package com.duelsenjoyer.client.util.pet;

import java.util.Arrays;

public final class PetA {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;
   public static final int f_e = 4;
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
   public static final int f_w = 1;
   public static final int f_x = 2;
   public static final int f_y = 4;
   public static final int f_z = 8;
   public static final int f_A = 16;
   public static final int f_B = 32;
   public static final int f_C = 64;
   public static final int f_D = 128;
   public static final int f_E = 256;
   public static final int f_F = 0;
   public static final int f_G = 1;
   public static final int f_H = 2;
   public static final int f_I = 3;
   public static final int f_J = 4;
   public static final int f_K = 5;
   public static final int f_L = 6;
   public static final int f_M = 7;
   public static final int f_N = 8;
   public static final int f_O = 9;
   public static final int f_P = 10;
   public static final int f_Q = 0;
   public static final int f_R = 1;
   public static final int f_S = 2;
   public static final int f_T = 3;
   public static final int f_U = 4;
   public static final int f_V = 5;
   public static final int f_W = 6;
   public static final int f_X = 7;
   public static final int f_Y = 8;
   public static final int f_Z = 9;
   public static final int f_aa = 10;
   public static final int f_ab = 11;
   public static final int f_ac = 12;
   public static final int f_ad = 13;
   public static final int f_ae = 14;
   public static final int f_af = 15;
   public static final int f_ag = 16;
   public static final int f_ah = 17;
   public static final int f_ai = 18;
   public static final int[] f_aj = new int[]{-1, 0, 1, 2, 2, 1, 5, 1, 1, 1, 1, 1, 1, 2, 1, 2};
   public final String f_ak;
   public final String f_al;
   public final String f_am;
   public final String f_an;
   public int f_ao = 0;
   public int f_ap = 0;
   public int f_aq = 0;
   public float f_ar = 1.0F;
   public float f_as = 1.3F;
   public float f_at = 1.0F;
   public float f_au = 14.0F;
   public float f_av = 0.7F;
   public float f_aw = 1.0F;
   public float f_ax = 0.75F;
   public boolean f_ay = true;
   public boolean f_az;
   public float f_aA = 1.0F;
   public float f_aB = 0.0F;
   public float f_aC = 1.0F;
   public int f_aD;
   public float f_aE = 14.0F;
   public float f_aF = 4.0F;
   public float f_aG = 16.0F;
   public final float[] f_aH = new float[48];
   public final float[] f_aI = new float[48];
   public final int[] f_aJ = (int[])f_aj.clone();
   public float[] f_aK = new float[384];
   public int[] f_aL = new int[64];
   public int[] f_aM = new int[64];
   public int[] f_aN = new int[64];
   public int[] f_aO = new int[64];
   public int f_aP;
   private int f_aS;
   public int[] f_aQ;
   public int[] f_aR;

   public PetA(String var1, String var2, String var3, String var4) {
      this.f_ak = var1;
      this.f_al = var2;
      this.f_am = var3;
      this.f_an = var4;
   }

   public PetA a(int var1, float var2, float var3, float var4) {
      this.f_aH[var1 * 3] = var2;
      this.f_aH[var1 * 3 + 1] = var3;
      this.f_aH[var1 * 3 + 2] = var4;
      return this;
   }

   public PetA a(int var1, int var2, float var3, float var4, float var5) {
      this.a(var1, var3, var4, var5);
      return this.a(var2, -var3, var4, var5);
   }

   public PetA b(int var1, float var2, float var3, float var4) {
      this.f_aI[var1 * 3] = var2;
      this.f_aI[var1 * 3 + 1] = var3;
      this.f_aI[var1 * 3 + 2] = var4;
      return this;
   }

   public PetA a(int var1, int var2) {
      this.f_aJ[var1] = var2;
      return this;
   }

   private void c() {
      if (this.f_aP >= this.f_aL.length) {
         int var1 = this.f_aL.length * 2;
         this.f_aK = Arrays.copyOf(this.f_aK, var1 * 6);
         this.f_aL = Arrays.copyOf(this.f_aL, var1);
         this.f_aM = Arrays.copyOf(this.f_aM, var1);
         this.f_aN = Arrays.copyOf(this.f_aN, var1);
         this.f_aO = Arrays.copyOf(this.f_aO, var1);
      }
   }

   private void c(int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      this.c();
      int var9 = this.f_aP * 6;
      this.f_aK[var9] = Math.min(var2, var5);
      this.f_aK[var9 + 1] = Math.min(var3, var6);
      this.f_aK[var9 + 2] = Math.min(var4, var7);
      this.f_aK[var9 + 3] = Math.max(var2, var5);
      this.f_aK[var9 + 4] = Math.max(var3, var6);
      this.f_aK[var9 + 5] = Math.max(var4, var7);
      this.f_aL[this.f_aP] = var8;
      this.f_aM[this.f_aP] = var8;
      this.f_aN[this.f_aP] = var1;
      this.f_aO[this.f_aP] = 0;
      this.f_aP++;
   }

   public PetA a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      this.f_aS = this.f_aP;
      this.c(var1, var2, var3, var4, var5, var6, var7, var8);
      return this;
   }

   public PetA b(int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      this.f_aS = this.f_aP;
      this.c(var1, var2, var3, var4, var5, var6, var7, var8);
      this.c(var1, -var2, var3, var4, -var5, var6, var7, var8);
      return this;
   }

   public PetA a(int var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this.f_aS = this.f_aP;
      this.c(var1, var3, var4, var5, var6, var7, var8, var9);
      this.c(var2, -var3, var4, var5, -var6, var7, var8, var9);
      return this;
   }

   public PetA a(int var1) {
      for (int var2 = this.f_aS; var2 < this.f_aP; var2++) {
         this.f_aM[var2] = var1;
      }

      return this;
   }

   public PetA b(int var1) {
      for (int var2 = this.f_aS; var2 < this.f_aP; var2++) {
         this.f_aO[var2] = this.f_aO[var2] | var1;
      }

      return this;
   }

   public PetA a(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.b(2, var1, var2, var5 - 0.3F, var3, var4, var5 + 0.25F, var6).a(var7).b(2);
      float var8 = var3 - var1;
      float var9 = var4 - var2;
      this.b(2, var1 + var8 * 0.48F, var2 + var9 * 0.56F, var5 + 0.25F, var1 + var8 * 0.86F, var2 + var9 * 0.9F, var5 + 0.4F, -1).b(22);
      this.b(2, var1 + var8 * 0.14F, var2 + var9 * 0.16F, var5 + 0.25F, var1 + var8 * 0.34F, var2 + var9 * 0.34F, var5 + 0.38F, -1511169).b(22);
      return this;
   }

   public PetA a() {
      float var1 = 0.0F;
      float var2 = 0.0F;
      float var3 = 0.0F;
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < this.f_aP; var7++) {
         int var8 = var7 * 6;
         var1 = Math.min(var1, this.f_aK[var8]);
         var3 = Math.min(var3, this.f_aK[var8 + 1]);
         var5 = Math.min(var5, this.f_aK[var8 + 2]);
         var2 = Math.max(var2, this.f_aK[var8 + 3]);
         var4 = Math.max(var4, this.f_aK[var8 + 4]);
         var6 = Math.max(var6, this.f_aK[var8 + 5]);
      }

      this.f_aG = Math.max(var4 - var3, Math.max(var2 - var1, var6 - var5) * 0.78F);
      this.f_aQ = new int[this.f_aP];

      for (int var21 = 0; var21 < this.f_aP; var21++) {
         this.f_aQ[var21] = -1;
         if ((this.f_aO[var21] & 16) != 0) {
            int var23 = var21 * 6;
            float var9 = (this.f_aK[var23] + this.f_aK[var23 + 3]) * 0.5F;
            float var10 = (this.f_aK[var23 + 1] + this.f_aK[var23 + 4]) * 0.5F;
            float var11 = (this.f_aK[var23 + 2] + this.f_aK[var23 + 5]) * 0.5F;
            float var12 = 3.4028235E38F;

            for (int var13 = 0; var13 < this.f_aP; var13++) {
               if (var13 != var21 && this.f_aN[var13] == this.f_aN[var21] && (this.f_aO[var13] & 16) == 0) {
                  int var14 = var13 * 6;
                  float[] var15 = new float[]{var9, var10, var11};
                  int var16 = 0;
                  float var17 = 3.4028235E38F;

                  for (int var18 = 0; var18 < 3; var18++) {
                     float var19 = this.f_aK[var23 + 3 + var18] - this.f_aK[var23 + var18];
                     if (var19 < var17) {
                        var17 = var19;
                        var16 = var18;
                     }
                  }

                  boolean var33 = true;

                  for (int var34 = 0; var34 < 3 && var33; var34++) {
                     float var20 = var34 == var16 ? 0.7F : 0.06F;
                     var33 = var15[var34] >= this.f_aK[var14 + var34] - var20 && var15[var34] <= this.f_aK[var14 + 3 + var34] + var20;
                  }

                  if (var33) {
                     float var35 = (this.f_aK[var14 + 3] - this.f_aK[var14])
                        * (this.f_aK[var14 + 4] - this.f_aK[var14 + 1])
                        * (this.f_aK[var14 + 5] - this.f_aK[var14 + 2]);
                     if (var35 < var12) {
                        var12 = var35;
                        this.f_aQ[var21] = var13;
                     }
                  }
               }
            }
         }
      }

      this.f_aR = new int[this.f_aP];

      for (int var22 = 0; var22 < this.f_aP; var22++) {
         int var24 = this.f_aQ[var22];
         if (var24 >= 0) {
            int var25 = var22 * 6;
            int var26 = var24 * 6;
            int var27 = 0;
            float var28 = 3.4028235E38F;

            for (int var29 = 0; var29 < 3; var29++) {
               float var31 = this.f_aK[var25 + 3 + var29] - this.f_aK[var25 + var29];
               if (var31 < var28) {
                  var28 = var31;
                  var27 = var29;
               }
            }

            float var30 = (this.f_aK[var25 + var27] + this.f_aK[var25 + 3 + var27]) * 0.5F;
            float var32 = (this.f_aK[var26 + var27] + this.f_aK[var26 + 3 + var27]) * 0.5F;
            this.f_aR[var22] = 1 << (var30 >= var32 ? var27 * 2 + 1 : var27 * 2);
         }
      }

      return this;
   }

   public int b() {
      return this.f_aP;
   }
}
