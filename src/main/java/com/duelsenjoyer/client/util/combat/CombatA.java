package com.duelsenjoyer.client.util.combat;

public final class CombatA {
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
   public static final int f_l = 11;
   public static final int f_m = 12;
   public static final int f_n = 13;
   public static final int f_o = 14;
   public static final int f_p = 15;
   public static final int f_q = 16;
   public static final int f_r = 17;
   public static final int f_s = 18;
   public static final int f_t = 1;
   public static final int f_u = 2;
   public static final int f_v = 3;
   public static final int f_w = 4;
   public static final int f_x = 5;
   public static final int f_y = 6;
   public static final int f_z = 7;
   public static final int f_A = 8;
   public static final int f_B = 1;
   public static final int f_C = 2;
   public static final int f_D = 3;
   public static final int f_E = 4;
   public static final int f_F = 5;
   public static final int f_G = 6;
   public static final int f_H = 7;
   public static final int f_I = 8;
   public static final int f_J = 9;
   public static final int f_K = 10;
   public static final int f_L = 1;
   public static final int f_M = 2;
   public static final int f_N = 3;
   public static final int f_O = 4;
   public static final int f_P = 5;
   public static final int f_Q = 6;
   public static final int f_R = 7;
   public static final int f_S = 0;
   public static final int f_T = 1;
   public static final int f_U = 2;
   public static final int f_V = 3;
   public static final int f_W = 4;
   public static final int f_X = 5;
   public static final int f_Y = 6;
   public static final int f_Z = 7;
   private static final int f_ab = -1;
   private static final float f_ac = 6.2831855F;
   private static final float f_ad = 3.1415927F;
   private static float f_ae;
   private static float f_af;
   private static float f_ag;
   private static float f_ah;
   private static float f_ai;
   private static float f_aj;
   private static float f_ak;
   private static float f_al;
   private static final CombatB.I_b f_am = (var0, var1, var2, var3) -> {
      float var4 = var0 * 6.2831855F;
      float var5 = 3.1415927F * (f_ak + (f_al - f_ak) * var1);
      float var6 = b(var5);
      float var7 = c(var5);
      float var8 = c(var4);
      float var9 = b(var4);
      var2[0] = f_ae + var6 * var8 * f_ah;
      var2[1] = f_af + var7 * f_ai;
      var2[2] = f_ag + var6 * var9 * f_aj;
      var3[0] = var6 * var8 / f_ah;
      var3[1] = var7 / f_ai;
      var3[2] = var6 * var9 / f_aj;
   };
   private static float f_an;
   private static float f_ao;
   private static float f_ap;
   private static float f_aq;
   private static final CombatB.I_b f_ar = (var0, var1, var2, var3) -> {
      float var4 = f_ap + (f_aq - f_ap) * var1;
      float var5 = var0 * 6.2831855F;
      float var6 = c(var5);
      float var7 = b(var5);
      float var8 = c(var4);
      float var9 = b(var4);
      float var10 = f_an + f_ao * var6;
      var2[0] = var8 * var10;
      var2[1] = f_ao * var7;
      var2[2] = var9 * var10;
      var3[0] = var6 * var8;
      var3[1] = var7;
      var3[2] = var6 * var9;
   };
   private static final float[] f_as = new float[24];
   private static final float[] f_at = new float[24];
   private static int f_au;
   private static final CombatB.I_b f_av = (var0, var1, var2, var3) -> {
      float var4 = var1 * (f_au - 1);
      int var5 = Math.min(f_au - 2, (int)var4);
      float var6 = var4 - var5;
      float var7 = f_as[var5] + (f_as[var5 + 1] - f_as[var5]) * var6;
      float var8 = f_at[var5] + (f_at[var5 + 1] - f_at[var5]) * var6;
      int var9 = Math.max(0, var5 - 1);
      int var10 = Math.min(f_au - 1, var5 + 2);
      float var11 = (f_as[var5 + 1] - f_as[var9]) * (1.0F - var6) + (f_as[var10] - f_as[var5]) * var6;
      float var12 = (f_at[var5 + 1] - f_at[var9]) * (1.0F - var6) + (f_at[var10] - f_at[var5]) * var6;
      float var13 = var0 * 6.2831855F;
      float var14 = c(var13);
      float var15 = b(var13);
      var2[0] = var14 * var7;
      var2[1] = var8;
      var2[2] = var15 * var7;
      var3[0] = var14 * var12;
      var3[1] = -var11;
      var3[2] = var15 * var12;
   };
   private static final int f_aw = 64;
   private static final float[] f_ax = new float[64];
   private static final float[] f_ay = new float[64];
   private static final float[] f_az = new float[64];
   private static final float[] f_aA = new float[64];
   private static final float[] f_aB = new float[64];
   private static final float[] f_aC = new float[64];
   private static final float[] f_aD = new float[64];
   private static final float[] f_aE = new float[64];
   private static final float[] f_aF = new float[64];
   private static final float[] f_aG = new float[64];
   private static int f_aH;
   private static final CombatB.I_b f_aI = (var0, var1, var2, var3) -> {
      float var4 = var1 * (f_aH - 1);
      int var5 = Math.min(f_aH - 2, (int)var4);
      float var6 = var4 - var5;
      float var7 = var0 * 6.2831855F;
      float var8 = c(var7);
      float var9 = b(var7);
      float var10 = f_aA[var5] + (f_aA[var5 + 1] - f_aA[var5]) * var6;
      float var11 = (f_aB[var5] + (f_aB[var5 + 1] - f_aB[var5]) * var6) * var8 + (f_aE[var5] + (f_aE[var5 + 1] - f_aE[var5]) * var6) * var9;
      float var12 = (f_aC[var5] + (f_aC[var5 + 1] - f_aC[var5]) * var6) * var8 + (f_aF[var5] + (f_aF[var5 + 1] - f_aF[var5]) * var6) * var9;
      float var13 = (f_aD[var5] + (f_aD[var5 + 1] - f_aD[var5]) * var6) * var8 + (f_aG[var5] + (f_aG[var5 + 1] - f_aG[var5]) * var6) * var9;
      var2[0] = f_ax[var5] + (f_ax[var5 + 1] - f_ax[var5]) * var6 + var11 * var10;
      var2[1] = f_ay[var5] + (f_ay[var5 + 1] - f_ay[var5]) * var6 + var12 * var10;
      var2[2] = f_az[var5] + (f_az[var5 + 1] - f_az[var5]) * var6 + var13 * var10;
      var3[0] = var11;
      var3[1] = var12;
      var3[2] = var13;
   };
   private static final float[] f_aJ = d(5, 0.45F);
   private static final float[] f_aK = d(4, 0.3F);
   private static float f_aL;
   private static float f_aM;
   private static float f_aN;
   private static float f_aO;
   private static float f_aP;
   private static final int f_aQ = 12;
   private static final CombatB.I_b f_aR = (var0, var1, var2, var3) -> {
      float var4 = var0 * 6.2831855F;
      float var5 = var1 * 3.1415927F * 0.56F;
      float var6 = b(var5);
      float var7 = c(var5);
      float var8 = 0.5F + 0.5F * c(12.0F * var4);
      float var9 = var1 * var1 * var1 * var1;
      float var10 = f_aL * (1.0F - 0.12F * f_aN * var1 * var1) * (float)Math.pow(var6, 0.8) * (1.0F + 0.05F * var9 * var8) * f_aO;
      float var11 = (f_aM * var7 - 0.65F * var9 * var8) * f_aO + f_aP;
      var2[0] = c(var4) * var10;
      var2[1] = var11;
      var2[2] = b(var4) * var10;
      var3[0] = c(var4) * var6 / f_aL;
      var3[1] = var7 / f_aM;
      var3[2] = b(var4) * var6 / f_aL;
   };
   private static final float[] f_aS = new float[3];
   private static final float[] f_aT = new float[3];
   private static final float[] f_aU = new float[3];
   private static final float[] f_aV = new float[]{-1.95F, 0.0F, 1.95F, 0.0F, 1.8F, 1.6F, 0.9F, 3.3F, 0.0F, 4.3F, -0.9F, 3.3F, -1.8F, 1.6F};
   private static final float[] f_aW = new float[]{-1.05F, 0.35F, 1.05F, 0.35F, 0.95F, 1.5F, 0.0F, 3.2F, -0.95F, 1.5F};
   private static float f_aX;
   private static final CombatB.I_b f_aY = (var0, var1, var2, var3) -> {
      float var4 = var0 * 6.2831855F;
      float var5 = (4.2F * (float)Math.pow(1.0F - var1, 1.15) + 0.05F) * (1.0F + 0.08F * b(var1 * 15.0F) * (1.0F - var1));
      float var6 = 0.8F + 12.6F * var1 - 2.2F * var1 * var1 * var1;
      float var7 = 3.4F * var1 * var1 * var1 * var1 + 0.3F * b(f_aX * 1.3F) * var1 * var1;
      float var8 = -2.6F * var1 * var1 * var1;
      var2[0] = var7 + c(var4) * var5;
      var2[1] = var6;
      var2[2] = var8 + b(var4) * var5;
      var3[0] = c(var4);
      var3[1] = 0.45F;
      var3[2] = b(var4);
   };
   private static final float[] f_aZ = new float[]{0.0F, 0.0F, 0.52F, 0.38F, 0.72F, 0.9F, 0.5F, 1.3F, 0.0F, 1.42F, -0.5F, 1.3F, -0.72F, 0.9F, -0.52F, 0.38F};
   private static final float[] f_ba = new float[]{0.0F, 0.0F, 0.42F, 0.4F, 0.5F, 1.0F, 0.28F, 1.7F, 0.0F, 2.3F, -0.28F, 1.7F, -0.5F, 1.0F, -0.42F, 0.4F};
   private static final float[][] f_bb = new float[][]{{1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, -1.0F}};
   private static final float[][] f_bc = new float[][]{
      {-2.7F, 0.1F, 0.1F, 1.9F},
      {-0.7F, 0.9F, 0.2F, 2.5F},
      {1.7F, 0.55F, -0.2F, 2.15F},
      {3.3F, -0.1F, 0.2F, 1.5F},
      {0.7F, -0.1F, 1.3F, 1.8F},
      {-1.3F, -0.1F, -1.2F, 1.7F},
      {1.6F, 0.0F, -1.3F, 1.5F}
   };
   private static final float[] f_bd = new float[24];
   private static final float[] f_be = new float[]{0.0F, 0.16F, 0.5F, 0.84F, 1.0F, 0.84F, 0.5F, 0.16F};
   private static final float[] f_bf = new float[]{0.0F, 0.36F, 0.5F, 0.36F, 0.0F, -0.36F, -0.5F, -0.36F};
   private static final float[][] f_bg = new float[][]{{0.3F, 1.5F}, {4.6F, 6.4F}, {9.6F, 8.8F}, {13.2F, 8.0F}};
   private static final float[] f_bh = new float[]{0.0F, 0.6F, 2.6F, 5.6F, 6.2F, 9.6F, 9.6F, 10.6F, 11.6F, 8.8F, 11.2F, 5.2F, 8.2F, 1.8F, 3.6F, -0.2F};
   private static final float[] f_bi = new float[]{0.0F, 0.0F, 3.8F, -0.6F, 7.6F, -2.0F, 8.8F, -4.8F, 7.2F, -7.6F, 5.0F, -8.4F, 2.4F, -5.6F};
   private static final float[][] f_bj = new float[][]{{13.6F, 9.0F}, {14.2F, 1.2F}, {10.0F, -4.6F}, {4.6F, -6.4F}};
   private static final float[] f_bk = new float[12];
   private static final int[][] f_bl = new int[][]{
      {0, 6}, {2, 8}, {0, 2}, {6, 8}, {0, 8}, {2, 6}, {3, 5}, {1, 7}, {0, 4}, {4, 2}, {6, 4}, {4, 8}, {1, 3}, {1, 5}, {3, 7}, {5, 7}
   };
   private static final float[] f_bm = new float[]{0.0F, 0.45F, 1.5F, 1.25F, 3.5F, 0.85F, 2.9F, 0.1F, 2.2F, 0.35F, 1.5F, -0.3F, 0.8F, 0.1F, 0.0F, -0.45F};
   private static final float[] f_bn = new float[40];
   private static final float[] f_bo = new float[40];
   private static final float[] f_bp = new float[40];
   public static int f_aa = 5;
   private static final float[] f_bq = new float[3];
   private static final float[] f_br = new float[3];
   private static final float[] f_bs = new float[]{
      0.0F, 2.75F, 0.85F, 2.4F, 1.2F, 1.4F, 1.05F, 0.2F, 0.7F, -0.7F, -0.7F, -0.7F, -1.05F, 0.2F, -1.2F, 1.4F, -0.85F, 2.4F
   };
   private static final float[] f_bt = new float[]{0.0F, -1.1F, 0.8F, -1.3F, 0.95F, -2.1F, 0.6F, -2.8F, -0.6F, -2.8F, -0.95F, -2.1F, -0.8F, -1.3F};

   private CombatA() {
   }

   private static int a(CombatA.I_a var0, int var1, float var2) {
      return CombatB.c(var1, Math.min(1.0F, var2 * var0.f_c));
   }

   private static int a(int var0, float var1) {
      return CombatB.c(var0, Math.max(0.0F, Math.min(1.0F, var1)));
   }

   private static int b(int var0, float var1) {
      return CombatB.a(var0, -1, var1) | 0xFF000000;
   }

   private static int c(int var0, float var1) {
      return CombatB.a(var0, -16777216, var1) | 0xFF000000;
   }

   private static int a(int var0, int var1, float var2) {
      return CombatB.a(var0, var1, var2) | 0xFF000000;
   }

   private static float a(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   private static float a(int var0) {
      int var1 = var0 * 668265261;
      var1 ^= var1 >>> 15;
      var1 *= 374761393;
      var1 ^= var1 >>> 13;
      return (var1 & 16777215) / 1.6777216E7F;
   }

   private static float b(float var0) {
      return (float)Math.sin(var0);
   }

   private static float c(float var0) {
      return (float)Math.cos(var0);
   }

   private static float d(float var0) {
      return (float)Math.sqrt(var0);
   }

   private static float e(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static float f(float var0) {
      return e(Math.min(var0 * 6.0F, (1.0F - var0) * 2.5F));
   }

   public static void a(CombatB var0, CombatA.I_a var1, float var2) {
      var0.f_l = var1.f_d;
      var0.f_m = false;
      var0.a(var2);
   }

   public static float[] a(String var0) {
      return switch (var0) {
         case "hat" -> new float[]{32.5F, 30.0F, 0.28F};
         case "wings" -> new float[]{17.0F, 38.0F, 3.741593F};
         case "aura" -> new float[]{15.0F, 46.0F, 0.35F};
         default -> new float[]{13.0F, 40.0F, 1.25F};
      };
   }

   public static void a(CombatB var0, CombatA.I_b var1) {
      var0.c(0.0F, 24.0F - 6.2F * var1.f_c, 0.0F);
      var0.c(var1.f_a);
      var0.d(var1.f_b);
   }

   public static void b(CombatB var0, CombatA.I_b var1) {
      var0.c(0.0F, 24.0F - 5.2F * var1.f_c, 0.0F);
      var0.d(0.5F * var1.f_c);
   }

   private static void a(CombatB var0, float var1) {
      var0.c(1.5707964F - var1);
   }

   private static void a(CombatB var0, CombatB.I_b var1, int var2, int var3, int var4, int var5, float var6, float var7, byte var8) {
      var0.a(var1, var2, var3, var4, var5, var6, var6, b(var4, 0.7F), b(var5, 0.7F), var7, var7, 2.0F, var8);
   }

   private static void a(
      CombatB var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12,
      float var13,
      float var14,
      byte var15
   ) {
      f_ae = var1;
      f_af = var2;
      f_ag = var3;
      f_ah = var4;
      f_ai = var5;
      f_aj = var6;
      f_ak = var7;
      f_al = var8;
      a(var0, f_am, var9, var10, var11, var12, var13, var14, var15);
   }

   private static void a(CombatB var0, float var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      int var9 = var4 > 1.6F ? 20 : (var4 > 0.7F ? 12 : 8);
      a(var0, var1, var2, var3, var4, var4, var4, 0.0F, 1.0F, var9, var9 / 2 + 1, var5, var6, var7, var8, (byte)1);
   }

   private static void a(CombatB var0, CombatA.I_a var1, float var2, float var3, float var4, float var5, int var6) {
      var0.f_m = true;
      a(var0, var2, var3, var4, var5, var5, var5, 0.0F, 1.0F, 8, 5, b(var6, 0.75F), var6, 0.8F, 1.0F, (byte)1);
      var0.f_m = false;
      var0.a(var2, var3, var4, var5 * 3.0F, a(var1, var6, 0.35F));
   }

   private static void a(CombatB var0, float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10, byte var11) {
      f_an = var1;
      f_ao = var2;
      f_ap = var3;
      f_aq = var4;
      a(var0, f_ar, var6, var5, var7, var8, var9, var10, var11);
   }

   private static void a(CombatB var0, float var1, float var2, int var3, int var4, int var5, float var6, float var7) {
      int var8 = var1 > 7.0F ? 28 : (var1 > 3.0F ? 20 : 12);
      a(var0, var1, var2, 0.0F, 3.1415927F, var8, var3, var4, var5, var6, var7, (byte)1);
      a(var0, var1, var2, 3.1415927F, 6.2831855F, var8, var3, var5, var4, var6, var7, (byte)1);
   }

   private static void a(CombatB var0, float var1, float var2, int var3, float var4) {
      var0.f_m = true;
      int var5 = var1 > 7.0F ? 32 : (var1 > 3.0F ? 24 : 14);
      a(var0, var1, var2, 0.0F, 6.2831855F, var5, 5, var3, var3, var4 * 0.75F, var4, (byte)1);
      var0.f_m = false;
   }

   private static void a(int var0, float var1, float var2) {
      f_as[var0] = var1;
      f_at[var0] = var2;
   }

   private static void a(CombatB var0, int var1, int var2, int var3, int var4, float var5, float var6, byte var7) {
      f_au = var1;
      a(var0, f_av, var2, Math.min(32, (var1 - 1) * 2), var3, var4, var5, var6, var7);
   }

   private static void a(int var0, float var1, float var2, float var3, float var4) {
      f_ax[var0] = var1;
      f_ay[var0] = var2;
      f_az[var0] = var3;
      f_aA[var0] = var4;
   }

   private static void b(int var0) {
      f_aH = var0;
      float var1 = 0.0F;
      float var2 = 0.0F;
      float var3 = 0.0F;

      for (int var4 = 0; var4 < var0; var4++) {
         int var5 = Math.max(0, var4 - 1);
         int var6 = Math.min(var0 - 1, var4 + 1);
         float var7 = f_ax[var6] - f_ax[var5];
         float var8 = f_ay[var6] - f_ay[var5];
         float var9 = f_az[var6] - f_az[var5];
         float var10 = d(var7 * var7 + var8 * var8 + var9 * var9);
         if (var10 < 1.0E-6F) {
            var7 = 0.0F;
            var8 = 1.0F;
            var9 = 0.0F;
         } else {
            var7 /= var10;
            var8 /= var10;
            var9 /= var10;
         }

         if (var4 > 0) {
            float var11 = var1 * var7 + var2 * var8 + var3 * var9;
            var1 -= var7 * var11;
            var2 -= var8 * var11;
            var3 -= var9 * var11;
         }

         float var17 = d(var1 * var1 + var2 * var2 + var3 * var3);
         if (var4 == 0 || var17 < 1.0E-4F) {
            float var12 = Math.abs(var8) < 0.9F ? 0.0F : 1.0F;
            float var13 = Math.abs(var8) < 0.9F ? 1.0F : 0.0F;
            var1 = -var9 * var13;
            var2 = var9 * var12;
            var3 = var7 * var13 - var8 * var12;
            var17 = d(var1 * var1 + var2 * var2 + var3 * var3);
         }

         var1 /= var17;
         var2 /= var17;
         var3 /= var17;
         f_aB[var4] = var1;
         f_aC[var4] = var2;
         f_aD[var4] = var3;
         f_aE[var4] = var8 * var3 - var9 * var2;
         f_aF[var4] = var9 * var1 - var7 * var3;
         f_aG[var4] = var7 * var2 - var8 * var1;
      }
   }

   private static void b(CombatB var0, int var1, int var2, int var3, int var4, float var5, float var6, byte var7) {
      b(var1);
      a(var0, f_aI, var2, Math.min(32, var1 - 1), var3, var4, var5, var6, var7);
   }

   private static CombatB.I_b c(int var0) {
      b(var0);
      return f_aI;
   }

   private static void a(
      CombatB var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, float var11, float var12
   ) {
      a(0, var1, var2, var3, var7);
      a(1, (var1 + var4) * 0.5F, (var2 + var5) * 0.5F, (var3 + var6) * 0.5F, (var7 + var8) * 0.5F);
      a(2, var4, var5, var6, var8);
      b(var0, 3, 5, var9, var10, var11, var12, (byte)1);
   }

   private static void a(CombatB var0, int var1, float[] var2, int var3, float var4, int var5, int var6, int var7, float var8) {
      float var9 = 0.0F;
      float var10 = 0.0F;

      for (int var11 = 0; var11 < var3; var11++) {
         var9 += var2[var11 * 2] / var3;
         var10 += var2[var11 * 2 + 1] / var3;
      }

      for (int var23 = 0; var23 < var3; var23++) {
         int var12 = (var23 + 1) % var3;
         float var13 = var2[var23 * 2];
         float var14 = var2[var23 * 2 + 1];
         float var15 = var2[var12 * 2];
         float var16 = var2[var12 * 2 + 1];
         float var17 = 1.0F;
         float var18 = 1.0F;
         if (var8 > 0.0F) {
            var17 = 1.0F - Math.min(0.45F, var8 / Math.max(1.0E-4F, d((var13 - var9) * (var13 - var9) + (var14 - var10) * (var14 - var10))));
            var18 = 1.0F - Math.min(0.45F, var8 / Math.max(1.0E-4F, d((var15 - var9) * (var15 - var9) + (var16 - var10) * (var16 - var10))));
         }

         float var19 = var9 + (var13 - var9) * var17;
         float var20 = var10 + (var14 - var10) * var17;
         float var21 = var9 + (var15 - var9) * var18;
         float var22 = var10 + (var16 - var10) * var18;
         var0.a(var1 * var9, var10, var4, var1 * var19, var20, var4, var1 * var21, var22, var4, var5, var6, var6, (byte)1);
         if (var8 > 0.0F) {
            var0.f_m = true;
            var0.a(var1 * var19, var20, var4, var1 * var13, var14, var4, var1 * var15, var16, var4, var1 * var21, var22, var4, var7, (byte)1);
            var0.f_m = false;
         }
      }
   }

   private static void a(CombatB var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      float var11 = var4 - var2;
      float var12 = var5 - var3;
      float var13 = d(var11 * var11 + var12 * var12);
      if (!(var13 < 1.0E-5F)) {
         float var14 = -var12 / var13 * 0.5F;
         float var15 = var11 / var13 * 0.5F;
         var0.f_m = true;
         var0.a(
            var1 * (var2 + var14 * var7),
            var3 + var15 * var7,
            var6,
            var1 * (var2 - var14 * var7),
            var3 - var15 * var7,
            var6,
            var1 * (var4 - var14 * var8),
            var5 - var15 * var8,
            var6,
            var1 * (var4 + var14 * var8),
            var5 + var15 * var8,
            var6,
            var9,
            var9,
            var10,
            var10,
            (byte)1
         );
         var0.f_m = false;
      }
   }

   private static void a(CombatB var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = var3 - var1;
      float var10 = var4 - var2;
      float var11 = d(var9 * var9 + var10 * var10);
      if (!(var11 < 1.0E-5F)) {
         float var12 = -var10 / var11 * var6 * 0.5F;
         float var13 = var9 / var11 * var6 * 0.5F;
         var0.f_m = true;
         var0.a(
            var1 + var12,
            var5,
            var2 + var13,
            var1 - var12,
            var5,
            var2 - var13,
            var3 - var12,
            var5,
            var4 - var13,
            var3 + var12,
            var5,
            var4 + var13,
            var7,
            var7,
            var8,
            var8,
            (byte)1
         );
         var0.f_m = false;
      }
   }

   private static void a(CombatB var0, int var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      var0.f_m = true;

      for (int var8 = 0; var8 < 8; var8++) {
         float var9 = 6.2831855F * var8 / 8.0F;
         float var10 = 6.2831855F * (var8 + 1) / 8.0F;
         var0.a(
            var1 * var2,
            var3,
            var4,
            var1 * (var2 + c(var9) * var5),
            var3 + b(var9) * var5,
            var4,
            var1 * (var2 + c(var10) * var5),
            var3 + b(var10) * var5,
            var4,
            var6,
            var7,
            var7,
            (byte)1
         );
      }

      var0.f_m = false;
   }

   private static void a(CombatB var0, float var1, float var2, float var3, int var4, int var5, int var6) {
      for (int var7 = 0; var7 < var4; var7++) {
         float var8 = 6.2831855F * var7 / var4;
         float var9 = 6.2831855F * (var7 + 1) / var4;
         var0.a(
            c(var8) * var2,
            var1,
            b(var8) * var2,
            c(var9) * var2,
            var1,
            b(var9) * var2,
            c(var9) * var3,
            var1,
            b(var9) * var3,
            c(var8) * var3,
            var1,
            b(var8) * var3,
            var5,
            var5,
            var6,
            var6,
            (byte)1
         );
      }
   }

   private static void a(
      CombatB var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      float var10,
      int var11,
      int var12,
      byte var13
   ) {
      float var14 = d(var4 * var4 + var5 * var5 + var6 * var6);
      if (!(var14 < 1.0E-5F) && !(var7 <= 0.01F)) {
         var4 /= var14;
         var5 /= var14;
         var6 /= var14;
         float var15 = Math.abs(var5) < 0.9F ? 0.0F : 1.0F;
         float var16 = Math.abs(var5) < 0.9F ? 1.0F : 0.0F;
         float var17 = -var6 * var16;
         float var18 = var6 * var15;
         float var19 = var4 * var16 - var5 * var15;
         float var20 = d(var17 * var17 + var18 * var18 + var19 * var19);
         var17 /= var20;
         var18 /= var20;
         var19 /= var20;
         float var21 = var5 * var19 - var6 * var18;
         float var22 = var6 * var17 - var4 * var19;
         float var23 = var4 * var18 - var5 * var17;
         float var24 = var1 + var4 * var7 * var10;
         float var25 = var2 + var5 * var7 * var10;
         float var26 = var3 + var6 * var7 * var10;
         float var27 = var1 + var4 * var7;
         float var28 = var2 + var5 * var7;
         float var29 = var3 + var6 * var7;

         for (int var30 = 0; var30 < var9; var30++) {
            float var31 = 6.2831855F * var30 / var9;
            float var32 = 6.2831855F * (var30 + 1) / var9;
            float var33 = c(var31) * var8;
            float var34 = b(var31) * var8;
            float var35 = c(var32) * var8;
            float var36 = b(var32) * var8;
            float var37 = var24 + var17 * var33 + var21 * var34;
            float var38 = var25 + var18 * var33 + var22 * var34;
            float var39 = var26 + var19 * var33 + var23 * var34;
            float var40 = var24 + var17 * var35 + var21 * var36;
            float var41 = var25 + var18 * var35 + var22 * var36;
            float var42 = var26 + var19 * var35 + var23 * var36;
            int var43 = (var30 & 1) == 0 ? var11 : CombatB.a(var11, var12, 0.35F);
            var0.a(var37, var38, var39, var40, var41, var42, var27, var28, var29, var43, var43, var12, var13);
            var0.a(var40, var41, var42, var37, var38, var39, var1, var2, var3, var43, var43, var11, var13);
         }
      }
   }

   private static void a(
      CombatB var0, CombatA.I_a var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float var11, int var12
   ) {
      a(var0, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, a(var12, 0.75F), a(b(var12, 0.75F), 0.9F), (byte)1);
      float var13 = d(var5 * var5 + var6 * var6 + var7 * var7);
      float var14 = var8 * 0.12F / Math.max(1.0E-5F, var13);
      a(
         var0,
         var2 + var5 * var14,
         var3 + var6 * var14,
         var4 + var7 * var14,
         var5,
         var6,
         var7,
         var8 * 0.76F,
         var9 * 0.36F,
         4,
         var11,
         a(var1, b(var12, 0.5F), 0.5F),
         a(var1, -1, 0.75F),
         (byte)2
      );
   }

   private static void b(CombatB var0, CombatA.I_a var1, float var2, float var3, float var4, float var5, int var6) {
      a(var0, var2, var3 - var5, var4, 0.0F, 1.0F, 0.0F, var5 * 2.0F, var5 * 0.82F, 4, 0.5F, a(var6, 0.8F), a(b(var6, 0.6F), 0.95F), (byte)1);
      float var7 = var5 * 0.34F;
      var0.a(var2 - var7, var3 - var7, var4 - var7, var2 + var7, var3 + var7, var4 + var7, var6, b(var6, 0.7F));
      var0.a(var2, var3, var4, var5 * 2.4F, a(var1, var6, 0.32F));
   }

   private static float[] d(int var0, float var1) {
      float[] var2 = new float[var0 * 4];

      for (int var3 = 0; var3 < var0 * 2; var3++) {
         double var4 = 1.5707963267948966 + 3.141592653589793 * var3 / var0;
         double var6 = (var3 & 1) == 0 ? 1.0 : var1;
         var2[var3 * 2] = (float)(Math.cos(var4) * var6);
         var2[var3 * 2 + 1] = (float)(Math.sin(var4) * var6);
      }

      return var2;
   }

   private static void a(CombatB var0, CombatA.I_a var1, float[] var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      if (!(var6 <= 0.03F)) {
         var0.d();
         var0.c(var3, var4, var5);
         var0.c(var7);
         var0.b(var6);
         int var9 = var2.length / 2;
         int var10 = a(b(var8, 0.85F), 0.95F);
         int var11 = a(var8, 0.8F);
         var0.f_m = true;

         for (int var12 = 0; var12 < var9; var12++) {
            int var13 = (var12 + 1) % var9;

            for (int var14 = -1; var14 <= 1; var14 += 2) {
               var0.a(
                  0.0F,
                  0.0F,
                  var14 * 0.3F,
                  var2[var12 * 2],
                  var2[var12 * 2 + 1],
                  0.0F,
                  var2[var13 * 2],
                  var2[var13 * 2 + 1],
                  0.0F,
                  var10,
                  var11,
                  var11,
                  (byte)1
               );
            }
         }

         var0.f_m = false;
         var0.e();
         var0.a(var3, var4, var5, var6 * 1.9F, a(var1, var8, 0.3F));
      }
   }

   private static void b(CombatB var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      var0.a(var4, var2, var3, var4, var5, var3, var4, var5, var6, var4, var2, var6, var7, var8, var8, var7, (byte)1);
      var0.a(var1, var2, var6, var1, var5, var6, var1, var5, var3, var1, var2, var3, var7, var8, var8, var7, (byte)1);
      var0.a(var1, var2, var6, var4, var2, var6, var4, var5, var6, var1, var5, var6, var7, var7, var8, var8, (byte)1);
      var0.a(var4, var2, var3, var1, var2, var3, var1, var5, var3, var4, var5, var3, var7, var7, var8, var8, (byte)1);
      var0.a(var1, var5, var3, var1, var5, var6, var4, var5, var6, var4, var5, var3, var8, (byte)1);
   }

   public static void a(CombatB var0, CombatA.I_b var1, CombatA.I_a var2) {
      int var3 = CombatB.a(-12959406, var2.f_a, 0.06F) | 0xFF000000;
      int var4 = b(var3, 0.14F);
      int var5 = c(var3, 0.22F);

      for (int var6 = 0; var6 < 20; var6++) {
         float var7 = 6.2831855F * var6 / 20.0F;
         float var8 = 6.2831855F * (var6 + 1) / 20.0F;
         var0.a(0.0F, 0.02F, 0.0F, c(var7) * 7.0F, 0.02F, b(var7) * 4.5F, c(var8) * 7.0F, 0.02F, b(var8) * 4.5F, 1879048192, 0, 0, (byte)1);
      }

      float var9 = b(var1.f_d) * 0.6F * var1.f_e;

      for (int var10 = -1; var10 <= 1; var10 += 2) {
         var0.d();
         var0.c(0.0F, 12.0F, 0.0F);
         var0.d(var10 * var9);
         float var13 = var10 > 0 ? 0.0F : -4.0F;
         var0.a(var13, -12.0F, -2.0F, var13 + 4.0F, 0.0F, 2.0F, var5, var3, 4);
         var0.e();
      }

      var0.d();
      b(var0, var1);
      var0.a(-4.0F, -12.0F, -2.0F, 4.0F, 0.0F, 2.0F, var3, var4, 6);

      for (int var11 = -1; var11 <= 1; var11 += 2) {
         var0.d();
         var0.c(var11 * 6.0F, -2.0F, 0.0F);
         var0.d(-var11 * var9 * 0.8F);
         var0.a(-2.0F, -10.0F, -2.0F, 2.0F, 2.0F, 2.0F, var5, var3, 4);
         var0.e();
      }

      var0.e();
      var0.d();
      a(var0, var1);
      var0.a(-4.0F, 0.0F, -4.0F, 4.0F, 8.0F, 4.0F, var3, var4, 8);
      float var12 = a(var1.f_f * 0.23F) < 0.03F ? 0.15F : 1.0F;

      for (int var14 = -1; var14 <= 1; var14 += 2) {
         var0.a(var14 * 2.0F - 1.0F, 3.5F - 0.5F * var12, 4.0F, var14 * 2.0F + 1.0F, 3.5F + 0.5F * var12, 4.12F, -1512203, -1512203);
         var0.a(var14 * 1.5F - 0.5F, 3.5F - 0.5F * var12, 4.12F, var14 * 1.5F + 0.5F, 3.5F + 0.5F * var12, 4.2F, -14670801, -14670801);
      }

      var0.e();
   }

   public static void a(CombatB var0, int var1, CombatA.I_b var2, CombatA.I_a var3, float var4) {
      if (var1 != 0) {
         var0.d();
         a(var0, var2);
         var0.c(0.0F, 8.0F, 0.0F);
         var0.b(var4);
         var0.f_i = 1.2F;
         float var5 = var2.f_f;
         a(var0, var3, var5);
         switch (var1) {
            case 1:
               b(var0, var3, var5);
               break;
            case 2:
               c(var0, var3, var5);
               break;
            case 3:
               d(var0, var3, var5);
               break;
            case 4:
               e(var0, var3, var5);
               break;
            case 5:
               f(var0, var3, var5);
               break;
            case 6:
               g(var0, var3, var5);
               break;
            case 7:
               h(var0, var3, var5);
               break;
            case 8:
               i(var0, var3, var5);
               break;
            case 9:
               j(var0, var3, var5);
               break;
            case 10:
               k(var0, var3, var5);
               break;
            case 11:
               l(var0, var3, var5);
               break;
            case 12:
               m(var0, var3, var5);
               break;
            case 13:
               n(var0, var3, var5);
               break;
            case 14:
               o(var0, var3, var5);
               break;
            case 15:
               p(var0, var3, var5);
               break;
            case 16:
               q(var0, var3, var5);
               break;
            case 17:
               r(var0, var3, var5);
               break;
            case 18:
               s(var0, var3, var5);
         }

         var0.b();
         var0.f_m = false;
         var0.f_i = 0.0F;
         var0.e();
      }
   }

   private static void b(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 3.7F + 0.35F * b(var2 * 1.6F), 0.0F);
      var0.d(-0.14F);
      int var3 = b(var1.f_a, 0.4F);
      int var4 = b(var1.f_b, 0.4F);
      a(var0, 4.4F, 0.66F, 8, var3, var4, 0.6F, 1.0F);

      for (int var5 = 0; var5 < 40; var5++) {
         float var6 = 6.2831855F * var5 / 40.0F;
         float var7 = 6.2831855F * (var5 + 1) / 40.0F;
         float var8 = 0.5F + 0.5F * c(var6 - var2 * 1.4F);
         var0.a(
            c(var6) * 4.4F,
            0.0F,
            b(var6) * 4.4F,
            c(var7) * 4.4F,
            0.0F,
            b(var7) * 4.4F,
            0.34F,
            a(var1, -1, 0.45F + 0.5F * var8),
            a(var1, -1, 0.45F + 0.5F * var8)
         );
      }

      var0.d();
      var0.c(0.0F, 0.95F, 0.0F);
      a(var0, 3.3F, 0.11F, b(var1.f_b, 0.6F), 0.8F);
      var0.e();

      for (int var9 = 0; var9 < 6; var9++) {
         float var11 = var2 * 0.7F + 6.2831855F * var9 / 6.0F;
         float var13 = 0.35F * b(var2 * 2.0F + var9 * 1.7F);
         int var15 = var9 % 2 == 0 ? var1.f_a : var1.f_b;
         a(var0, var1, c(var11) * 6.0F, var13 - 0.7F, b(var11) * 6.0F, 0.0F, 1.0F, 0.0F, 1.4F, 0.36F, 4, 0.5F, b(var15, 0.3F));
      }

      for (int var10 = 0; var10 < 3; var10++) {
         float var12 = a(var2 * 0.6F + var10 / 3.0F);
         float var14 = a((int)Math.floor(var2 * 0.6F + var10 / 3.0F) * 7 + var10) * 6.2831855F;
         var0.b(c(var14) * 4.4F, 0.7F, b(var14) * 4.4F, 1.5F * b(var12 * 3.1415927F), a(var1, -1, 0.9F));
      }

      var0.c(0.0F, 0.0F, 0.0F, 7.0F, a(var1, var1.f_a, 0.1F));
   }

   private static void c(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 0.15F, 0.0F);
      int var3 = b(var1.f_a, 0.25F);
      int var4 = b(var1.f_a, 0.6F);
      a(0, 4.75F, 0.0F);
      a(1, 4.55F, 0.7F);
      a(2, 4.55F, 1.5F);
      a(3, 4.85F, 2.2F);
      a(var0, 4, 32, var3, var4, 0.55F, 0.95F, (byte)1);
      a(var0, 4.75F, 0.27F, var4, 0.95F);
      var0.d();
      var0.c(0.0F, 2.2F, 0.0F);
      a(var0, 4.85F, 0.22F, var4, 0.95F);
      var0.e();

      for (int var5 = 0; var5 < 8; var5++) {
         float var6 = 6.2831855F * var5 / 8.0F;
         boolean var7 = (var5 & 1) == 0;
         float var8 = c(var6);
         float var9 = b(var6);
         float var10 = var7 ? 4.4F : 2.5F;
         a(var0, var1, var8 * 4.8F, 2.1F, var9 * 4.8F, var8 * 0.2F, 1.0F, var9 * 0.2F, var10, var7 ? 0.95F : 0.72F, 4, 0.3F, var7 ? var3 : b(var1.f_b, 0.3F));
         if (var7) {
            float var11 = var10 / d(1.04F);
            a(var0, var1, var8 * (4.8F + 0.2F * var11), 2.1F + var11 + 0.3F, var9 * (4.8F + 0.2F * var11), 0.36F, b(var1.f_b, 0.5F));
            var0.f_i++;
            b(var0, var1, var8 * 4.95F, 1.1F, var9 * 4.95F, 0.62F + 0.05F * b(var2 * 2.0F + var5), var1.f_b);
            var0.f_i--;
         } else {
            a(var0, var1, var8 * 4.72F, 1.1F, var9 * 4.72F, 0.26F, var4);
         }
      }

      int var12 = (int)Math.floor(var2 * 1.3F);
      float var13 = a(var2 * 1.3F);
      float var14 = 6.2831855F * (int)(a(var12) * 4.0F) / 4.0F;
      var0.b(c(var14) * 5.6F, 6.6F, b(var14) * 5.6F, 2.0F * b(var13 * 3.1415927F), a(var1, -1, 0.9F));
   }

   private static void d(CombatB var0, CombatA.I_a var1, float var2) {
      float var3 = b(var2 * 2.2F);
      f_aN = var3 > 0.0F ? var3 * var3 : 0.0F;
      f_aL = 5.5F - 0.45F * f_aN;
      f_aM = 4.3F + 0.45F * f_aN;
      var0.c(0.0F, 2.6F + 0.45F * b(var2 * 2.2F - 0.9F), 0.2F);
      var0.d(0.06F * b(var2 * 0.43F));
      var0.e(0.05F * b(var2 * 0.37F + 1.0F));
      int var4 = b(var1.f_a, 0.3F);
      int var5 = b(var1.f_b, 0.3F);
      int var6 = b(var1.f_a, 0.8F);
      f_aO = 1.0F;
      f_aP = 0.0F;
      var0.a(f_aR, 48, 14, b(var1.f_a, 0.55F), var4, 0.5F, 0.62F, -1, b(var1.f_a, 0.7F), 1.0F, 1.0F, 2.1F, (byte)1);
      f_aO = 0.8F;
      f_aP = -0.3F;
      var0.a(
         f_aR,
         32,
         8,
         var5,
         var4,
         0.05F,
         0.14F,
         b(var1.f_b, 0.5F),
         b(var1.f_a, 0.5F),
         Math.min(1.0F, 0.3F * var1.f_c),
         Math.min(1.0F, 0.42F * var1.f_c),
         1.5F,
         (byte)2
      );
      f_aO = 1.006F;
      f_aP = 0.0F;
      var0.f_m = true;

      for (int var7 = 0; var7 < 12; var7++) {
         float var8 = (var7 + 0.5F) / 12.0F;

         for (int var9 = 0; var9 < 9; var9++) {
            float var10 = 0.06F + 0.94F * var9 / 9.0F;
            float var11 = 0.06F + 0.94F * (var9 + 1) / 9.0F;
            float var12 = 0.011F / Math.max(0.16F, b(var10 * 3.1415927F * 0.56F));
            float var13 = 0.011F / Math.max(0.16F, b(var11 * 3.1415927F * 0.56F));
            f_aR.at(var8 - var12, var10, f_aS, f_aT);
            float var14 = f_aS[0];
            float var15 = f_aS[1];
            float var16 = f_aS[2];
            f_aR.at(var8 + var12, var10, f_aS, f_aT);
            float var17 = f_aS[0];
            float var18 = f_aS[1];
            float var19 = f_aS[2];
            f_aR.at(var8 + var13, var11, f_aS, f_aT);
            f_aR.at(var8 - var13, var11, f_aU, f_aT);
            int var20 = a(var6, 0.12F + 0.55F * var10);
            int var21 = a(var6, 0.12F + 0.55F * var11);
            var0.a(var14, var15, var16, var17, var18, var19, f_aS[0], f_aS[1], f_aS[2], f_aU[0], f_aU[1], f_aU[2], var20, var20, var21, var21, (byte)1);
         }
      }

      var0.f_m = false;

      for (int var24 = 0; var24 <= 60; var24++) {
         f_aR.at(var24 / 60.0F, 1.0F, f_aS, f_aT);
         a(var24, f_aS[0], f_aS[1], f_aS[2], 0.2F);
      }

      var0.f_m = true;
      var0.a(c(61), 5, 32, -1, -1, 0.6F, 0.6F, -1, -1, 1.0F, 1.0F, 1.6F, (byte)1);
      var0.f_m = false;

      for (int var25 = 0; var25 < 12; var25++) {
         f_aR.at(var25 / 12.0F, 1.0F, f_aS, f_aT);
         float var30 = c(6.2831855F * var25 / 12.0F - var2 * 1.6F);
         var30 = var30 > 0.0F ? var30 * var30 * var30 : 0.0F;
         var0.a(f_aS[0], f_aS[1] - 0.1F, f_aS[2], 0.8F + 0.7F * var30, a(var1, CombatB.a(b(var1.f_b, 0.5F), -1, 0.5F * var30), 0.4F + 0.5F * var30));
      }

      f_aO = 0.74F;
      f_aP = -0.25F;

      for (int var26 = 0; var26 < 4; var26++) {
         float var32 = var26 * 6.2831855F / 4.0F + 0.7853982F;

         for (int var36 = 0; var36 <= 10; var36++) {
            float var40 = 0.9F + 4.483186F * var36 / 10.0F;
            f_aR.at((var32 + 0.36F * c(var40)) / 6.2831855F, 0.36F + 0.15F * b(var40), f_aS, f_aT);
            a(var36, f_aS[0], f_aS[1], f_aS[2], 0.2F);
         }

         var0.f_m = true;
         b(var0, 11, 5, b(var1.f_b, 0.55F), b(var1.f_b, 0.55F), 0.75F, 1.0F, (byte)1);
         var0.f_m = false;
         f_aR.at(var32 / 6.2831855F, 0.36F, f_aS, f_aT);
         var0.a(f_aS[0], f_aS[1], f_aS[2], 1.5F, a(var1, var1.f_b, 0.3F + 0.25F * f_aN));
      }

      var0.c(0.0F, f_aM * 0.42F, 0.0F, 3.6F, a(var1, b(var1.f_b, 0.3F), 0.26F + 0.22F * f_aN));

      for (int var27 = 0; var27 < 4; var27++) {
         float var33 = var27 * 6.2831855F / 4.0F;
         float var37 = -b(var33);
         float var41 = c(var33);
         float var45 = 0.0F;
         float var48 = 0.0F;
         float var51 = 0.0F;
         float var52 = 0.0F;
         int var53 = 0;

         for (int var54 = 0; var54 <= 12; var54++) {
            float var55 = var54 / 12.0F;
            float var56 = 0.9F + 0.5F * var55 + 0.5F * var55 * b(var2 * 2.2F - var55 * 4.0F + var27 * 1.3F);
            float var57 = c(var33) * var56;
            float var58 = f_aM * 0.12F - 7.2F * var55;
            float var59 = b(var33) * var56;
            float var22 = (0.95F - 0.75F * var55) * (1.0F + 0.3F * b(var55 * 21.0F + var2 * 3.0F));
            int var23 = a(CombatB.a(b(var1.f_b, 0.55F), b(var1.f_a, 0.4F), var55), 0.85F * (1.0F - var55 * var55));
            if (var54 > 0) {
               var0.a(
                  var45 - var37 * var52,
                  var48,
                  var51 - var41 * var52,
                  var45 + var37 * var52,
                  var48,
                  var51 + var41 * var52,
                  var57 + var37 * var22,
                  var58,
                  var59 + var41 * var22,
                  var57 - var37 * var22,
                  var58,
                  var59 - var41 * var22,
                  var53,
                  var53,
                  var23,
                  var23,
                  (byte)1
               );
            }

            var45 = var57;
            var48 = var58;
            var51 = var59;
            var52 = var22;
            var53 = var23;
         }
      }

      f_aO = 1.0F;
      f_aP = 0.0F;

      for (int var28 = 0; var28 < 12; var28++) {
         float var34 = 6.2831855F * var28 / 12.0F;
         f_aR.at(var28 / 12.0F, 1.0F, f_aS, f_aT);
         float var38 = 5.6F + 2.6F * a(var28 + 3);

         for (int var42 = 0; var42 < 8; var42++) {
            float var46 = var42 / 7.0F;
            float var49 = 0.55F * var46 * var46 * b(var2 * 2.2F - var46 * 3.4F + var28 * 0.9F) - 0.5F * var46 * (1.0F - f_aN * 0.6F);
            a(var42, f_aS[0] + c(var34) * var49, f_aS[1] - var38 * var46, f_aS[2] + b(var34) * var49, 0.19F - 0.13F * var46);
         }

         var0.f_m = true;
         b(var0, 8, 4, b(var1.f_b, 0.6F), b(var1.f_a, 0.55F), 0.55F, 0.95F, (byte)1);
         var0.f_m = false;
         float var43 = a(var2 * 0.3F + a(var28 + 11));
         int var47 = Math.min(6, (int)(var43 * 7.0F));
         float var50 = var43 * 7.0F - var47;
         var0.a(
            f_ax[var47] + (f_ax[var47 + 1] - f_ax[var47]) * var50,
            f_ay[var47] + (f_ay[var47 + 1] - f_ay[var47]) * var50,
            f_az[var47] + (f_az[var47 + 1] - f_az[var47]) * var50,
            0.75F,
            a(var1, b(var28 % 2 == 0 ? var1.f_a : var1.f_b, 0.5F), 0.85F * b(var43 * 3.1415927F))
         );
      }

      for (int var29 = 0; var29 < 12; var29++) {
         float var35 = a(var2 * 0.13F + a(var29 + 20));
         float var39 = a(var29 + 31) * 6.2831855F + var2 * 0.25F;
         float var44 = 6.4F + 2.6F * a(var29 + 47);
         var0.a(
            c(var39) * var44,
            -4.0F + 9.0F * var35 + 0.4F * b(var2 + var29),
            b(var39) * var44,
            0.5F + 0.4F * a(var29 + 5),
            a(var1, var29 % 3 == 0 ? b(var1.f_b, 0.3F) : b(var1.f_a, 0.3F), 0.75F * f(var35))
         );
      }
   }

   private static void e(CombatB var0, CombatA.I_a var1, float var2) {
      for (int var3 = -1; var3 <= 1; var3 += 2) {
         float var4 = a(var2 * 0.21F + (var3 > 0 ? 0.0F : 0.43F)) * 14.0F;
         float var5 = var4 < 1.0F ? b(var4 * 6.2831855F * 1.5F) * (1.0F - var4) * 0.28F : 0.0F;
         var0.d();
         var0.c(var3 * 2.5F, -0.2F, 0.0F);
         var0.e(-var3 * (0.2F + var5));
         var0.c(var3 * 0.3F);
         var0.b(1.2F);
         int var6 = b(var1.f_a, 0.2F);
         int var7 = b(var1.f_a, 0.75F);
         a(var0, 1, f_aV, 7, 0.7F, a(var6, 0.55F), a(var6, 0.75F), a(var7, 0.9F), 0.2F);
         a(var0, 1, f_aV, 7, -0.7F, a(var6, 0.55F), a(var6, 0.75F), a(var7, 0.85F), 0.2F);

         for (int var8 = 1; var8 < 6; var8++) {
            int var9 = var8 + 1;
            var0.a(
               f_aV[var8 * 2],
               f_aV[var8 * 2 + 1],
               -0.7F,
               f_aV[var9 * 2],
               f_aV[var9 * 2 + 1],
               -0.7F,
               f_aV[var9 * 2],
               f_aV[var9 * 2 + 1],
               0.7F,
               f_aV[var8 * 2],
               f_aV[var8 * 2 + 1],
               0.7F,
               a(var7, 0.7F),
               (byte)1
            );
         }

         var0.f_i += 0.6F;
         a(var0, 1, f_aW, 5, 0.76F, a(b(var1.f_b, 0.6F), 0.95F), a(var1.f_b, 0.8F), a(b(var1.f_b, 0.7F), 0.9F), 0.14F);

         for (int var10 = 0; var10 < 3; var10++) {
            float var11 = -0.55F + 0.55F * var10;
            a(var0, 1, var11, 0.45F, var11 * 1.5F, 1.5F + 0.25F * (var10 == 1 ? 1 : 0), 0.8F, 0.26F, 0.03F, a(-1, 0.85F), a(-1, 0.25F));
         }

         var0.f_i -= 0.6F;
         var0.a(0.0F, 1.6F, 0.2F, 2.4F, a(var1, var1.f_b, 0.3F));
         var0.b(0.0F, 4.3F, 0.0F, 0.9F + 0.3F * b(var2 * 3.0F + var3), a(var1, -1, 0.7F));
         var0.e();
      }
   }

   private static void f(CombatB var0, CombatA.I_a var1, float var2) {
      int var3 = c(var1.f_a, 0.35F);
      int var4 = b(var1.f_a, 0.5F);

      for (int var5 = -1; var5 <= 1; var5 += 2) {
         byte var6 = 10;

         for (int var7 = 0; var7 < var6; var7++) {
            float var8 = (float)var7 / (var6 - 1);
            float var9 = var8 * 2.05F;
            a(var7, var5 * (2.7F + 4.0F * b(var9)), -0.9F + 4.6F * (1.0F - c(var9)) + 1.0F * var8, 1.4F - 1.6F * var8 * var8, 1.12F * (1.0F - 0.88F * var8));
         }

         b(var0, var6, 8, var3, var4, 0.8F, 1.0F, (byte)1);
         var0.f_m = true;

         for (int var24 = 1; var24 < var6 - 1; var24++) {
            float var26 = f_aA[var24] * 1.16F;
            float var29 = 0.14F;
            float var10 = f_ax[var24 + 1] - f_ax[var24 - 1];
            float var11 = f_ay[var24 + 1] - f_ay[var24 - 1];
            float var12 = f_az[var24 + 1] - f_az[var24 - 1];
            float var13 = d(var10 * var10 + var11 * var11 + var12 * var12);
            var10 *= var29 / var13;
            var11 *= var29 / var13;
            var12 *= var29 / var13;
            int var14 = a(CombatB.a(b(var1.f_a, 0.3F), -1, (float)var24 / var6), 0.75F);

            for (int var15 = 0; var15 < 10; var15++) {
               float var16 = 6.2831855F * var15 / 10.0F;
               float var17 = 6.2831855F * (var15 + 1) / 10.0F;
               float var18 = f_ax[var24] + (f_aB[var24] * c(var16) + f_aE[var24] * b(var16)) * var26;
               float var19 = f_ay[var24] + (f_aC[var24] * c(var16) + f_aF[var24] * b(var16)) * var26;
               float var20 = f_az[var24] + (f_aD[var24] * c(var16) + f_aG[var24] * b(var16)) * var26;
               float var21 = f_ax[var24] + (f_aB[var24] * c(var17) + f_aE[var24] * b(var17)) * var26;
               float var22 = f_ay[var24] + (f_aC[var24] * c(var17) + f_aF[var24] * b(var17)) * var26;
               float var23 = f_az[var24] + (f_aD[var24] * c(var17) + f_aG[var24] * b(var17)) * var26;
               var0.a(
                  var18 - var10,
                  var19 - var11,
                  var20 - var12,
                  var21 - var10,
                  var22 - var11,
                  var23 - var12,
                  var21 + var10,
                  var22 + var11,
                  var23 + var12,
                  var18 + var10,
                  var19 + var11,
                  var20 + var12,
                  var14,
                  (byte)1
               );
            }
         }

         var0.f_m = false;
         float var25 = 0.6F + 0.4F * b(var2 * 2.6F + var5);

         for (int var27 = 0; var27 < var6 - 1; var27++) {
            float var30 = (float)var27 / (var6 - 1);
            float var33 = (float)(var27 + 1) / (var6 - 1);
            var0.a(
               f_ax[var27],
               f_ay[var27],
               f_az[var27],
               f_ax[var27 + 1],
               f_ay[var27 + 1],
               f_az[var27 + 1],
               0.5F * (1.0F - 0.6F * var30),
               a(var1, CombatB.a(var1.f_b, -1, 0.3F + 0.4F * var30), (0.35F + 0.6F * var30) * var25),
               a(var1, CombatB.a(var1.f_b, -1, 0.3F + 0.4F * var33), (0.35F + 0.6F * var33) * var25)
            );
         }

         var0.c(f_ax[var6 - 1], f_ay[var6 - 1], f_az[var6 - 1], 2.2F, a(var1, var1.f_b, 0.55F * var25));

         for (int var28 = 0; var28 < 3; var28++) {
            float var31 = a(var2 * 0.6F + var28 / 3.0F + (var5 > 0 ? 0.0F : 0.4F));
            var0.a(
               f_ax[var6 - 1] + 0.5F * b(var28 * 2.0F + var2),
               f_ay[var6 - 1] + 2.6F * var31,
               f_az[var6 - 1] + 0.4F * c(var28 * 3.0F + var2),
               0.45F * (1.0F - var31),
               a(var1, b(var1.f_b, 0.4F), 0.9F * (1.0F - var31))
            );
         }
      }
   }

   private static void g(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 1.6F, 0.0F);
      var0.d(-0.18F);
      a(var0, 6.4F, 0.07F, b(var1.f_a, 0.6F), 0.55F);

      for (int var3 = 0; var3 < 5; var3++) {
         float var4 = 6.2831855F * var3 / 5.0F + var2 * 0.8F;
         int var5 = var3 % 2 == 0 ? b(var1.f_a, 0.25F) : b(var1.f_b, 0.25F);
         float var6 = 0.5F * b(var2 * 2.0F + var3 * 1.9F);
         a(var0, var1, f_aJ, c(var4) * 6.4F, var6, b(var4) * 6.4F, 1.55F + 0.15F * b(var2 * 3.0F + var3), var2 * 1.4F + var3, var5);

         for (int var7 = 1; var7 <= 5; var7++) {
            float var8 = var4 - var7 * 0.11F;
            var0.a(c(var8) * 6.4F, var6 * (1.0F - var7 * 0.16F), b(var8) * 6.4F, 0.55F - 0.07F * var7, a(var1, var5, 0.7F - 0.12F * var7));
         }
      }

      var0.c(0.0F, 0.0F, 0.0F, 4.0F, a(var1, var1.f_a, 0.06F));
   }

   private static void h(CombatB var0, CombatA.I_a var1, float var2) {
      int var3 = b(var1.f_a, 0.55F);
      int var4 = b(var1.f_b, 0.55F);
      var0.d();
      var0.c(0.0F, 6.2F + 0.3F * b(var2 * 1.3F), 0.0F);
      var0.c(0.5F * b(var2 * 0.5F));
      var0.e(var2 * 0.25F);

      for (int var5 = 0; var5 < 6; var5++) {
         float var6 = 6.2831855F * var5 / 6.0F;
         float var7 = c(var6);
         float var8 = b(var6);
         a(var0, var1, var7 * 0.7F, var8 * 0.7F, 0.0F, var7, var8, 0.0F, 4.6F, 0.42F, 6, 0.82F, var3);

         for (int var9 = 0; var9 < 2; var9++) {
            float var10 = var9 == 0 ? 2.3F : 3.5F;
            float var11 = var9 == 0 ? 1.8F : 1.2F;

            for (int var12 = -1; var12 <= 1; var12 += 2) {
               float var13 = var6 + var12 * 1.05F;
               a(var0, var7 * var10, var8 * var10, 0.0F, c(var13), b(var13), 0.0F, var11, 0.26F, 4, 0.75F, a(var4, 0.75F), a(-1, 0.9F), (byte)1);
            }
         }

         float var18 = var6 + 0.5235988F;
         a(var0, c(var18) * 1.0F, b(var18) * 1.0F, 0.0F, c(var18), b(var18), 0.0F, 1.5F, 0.3F, 4, 0.4F, a(var4, 0.7F), a(-1, 0.9F), (byte)1);
         var0.b(var7 * 5.3F, var8 * 5.3F, 0.0F, 0.7F + 0.5F * (0.5F + 0.5F * b(var2 * 2.4F + var5 * 2.0F)), a(var1, -1, 0.8F));
      }

      a(var0, 0.0F, 0.0F, -0.8F, 0.0F, 0.0F, 1.0F, 1.6F, 1.15F, 6, 0.5F, a(var3, 0.8F), a(-1, 0.95F), (byte)1);
      var0.c(0.0F, 0.0F, 0.0F, 3.4F, a(var1, b(var1.f_a, 0.4F), 0.3F));
      var0.e();

      for (int var14 = 0; var14 < 7; var14++) {
         float var15 = a(var2 * 0.22F + a(var14 + 3));
         float var16 = a(var14 + 9) * 6.2831855F + 0.6F * b(var2 * 0.7F + var14);
         float var17 = 3.0F + 4.0F * a(var14 + 17);
         var0.b(c(var16) * var17, 5.5F - 9.0F * var15, b(var16) * var17, (0.6F + 0.4F * a(var14)) * f(var15), a(var1, b(var1.f_a, 0.7F), 0.85F));
      }
   }

   private static void i(CombatB var0, CombatA.I_a var1, float var2) {
      f_aX = var2;
      int var3 = c(var1.f_a, 0.3F);
      int var4 = b(var1.f_a, 0.45F);
      var0.e(0.05F);
      a(0, 4.2F, 0.8F);
      a(1, 5.2F, 0.35F);
      a(2, 6.4F, 0.25F);
      a(3, 7.3F, 0.55F);
      a(4, 7.6F, 1.05F);
      a(var0, 5, 36, var3, var4, 0.75F, 1.0F, (byte)1);
      var0.d();
      var0.c(0.0F, 1.05F, 0.0F);
      a(var0, 7.6F, 0.17F, b(var1.f_a, 0.7F), 0.95F);
      var0.e();
      var0.a(f_aY, 28, 16, var3, a(var1.f_a, var1.f_b, 0.5F), 0.8F, 0.7F, var4, b(var1.f_b, 0.6F), 1.0F, 1.0F, 1.8F, (byte)1);
      var0.d();
      var0.c(0.0F, 1.5F, 0.0F);
      var0.f_m = true;
      a(var0, 4.0F, 0.5F, 0.0F, 6.2831855F, 28, 6, b(var1.f_b, 0.15F), b(var1.f_b, 0.15F), 0.7F, 1.0F, (byte)1);
      var0.f_m = false;
      var0.e();
      var0.f_i += 1.5F;
      float var5 = 4.55F;
      a(var0, 1, -0.95F, 0.85F, 0.95F, 0.85F, var5, 0.3F, 0.3F, a(-1, 0.9F), a(-1, 0.9F));
      a(var0, 1, -0.95F, 2.15F, 0.95F, 2.15F, var5, 0.3F, 0.3F, a(-1, 0.9F), a(-1, 0.9F));
      a(var0, 1, -0.95F, 0.7F, -0.95F, 2.3F, var5, 0.3F, 0.3F, a(-1, 0.9F), a(-1, 0.9F));
      a(var0, 1, 0.95F, 0.7F, 0.95F, 2.3F, var5, 0.3F, 0.3F, a(-1, 0.9F), a(-1, 0.9F));
      b(var0, var1, 0.0F, 1.5F, var5, 0.5F, var1.f_b);
      var0.f_i -= 1.5F;

      for (int var6 = 0; var6 < 9; var6++) {
         float var7 = 0.1F + 0.75F * a(var6 + 2);
         f_aY.at(a(var6 + 8) + var2 * 0.05F, var7, f_aS, f_aT);
         float var8 = 0.5F + 0.5F * b(var2 * (1.5F + a(var6)) + var6 * 2.3F);
         float var9 = 3.4F * var7 * var7 * var7 * var7;
         float var10 = -2.6F * var7 * var7 * var7;
         var0.b(
            var9 + (f_aS[0] - var9) * 0.6F,
            f_aS[1],
            var10 + (f_aS[2] - var10) * 0.6F,
            0.5F + 0.6F * var8,
            a(var1, var6 % 2 == 0 ? -1 : b(var1.f_b, 0.5F), 0.4F + 0.5F * var8)
         );
      }

      f_aY.at(0.0F, 1.0F, f_aS, f_aT);
      var0.c(f_aS[0], f_aS[1], f_aS[2], 1.6F, a(var1, var1.f_b, 0.6F));
      var0.b(f_aS[0], f_aS[1], f_aS[2], 1.2F + 0.3F * b(var2 * 3.0F), a(var1, -1, 0.9F));
   }

   private static void a(CombatB var0, CombatA.I_a var1, float var2, int var3, int var4) {
      var0.d();
      var0.b(var2);

      for (int var5 = 0; var5 < 5; var5++) {
         var0.d();
         var0.e(var5 * 6.2831855F / 5.0F);
         var0.d(0.3F);
         a(var0, 1, f_aZ, 8, 0.0F, a(var4, 0.9F), a(var3, 0.85F), a(b(var3, 0.7F), 0.9F), 0.08F);
         a(var0, 1, 0.0F, 0.1F, 0.0F, 1.05F, 0.02F, 0.12F, 0.02F, a(-1, 0.8F), a(-1, 0.0F));
         var0.e();
      }

      var0.f_m = true;
      a(var0, 0.0F, 0.0F, 0.12F, 0.24F, 0.24F, 0.16F, 0.0F, 1.0F, 8, 5, b(var4, 0.6F), var4, 0.9F, 1.0F, (byte)1);
      var0.f_m = false;

      for (int var7 = 0; var7 < 5; var7++) {
         float var6 = var7 * 6.2831855F / 5.0F + 0.6F;
         var0.a(c(var6) * 0.42F, b(var6) * 0.42F, 0.3F, 0.16F, a(var1, b(var4, 0.7F), 0.9F));
      }

      var0.e();
   }

   private static void a(CombatB var0, float var1, int var2, int var3) {
      var0.d();
      var0.b(var1);
      a(var0, 1, f_ba, 8, 0.0F, a(b(var2, 0.45F), 0.8F), a(var2, 0.8F), a(b(var2, 0.75F), 0.9F), 0.1F);
      a(var0, 1, 0.0F, 0.05F, 0.0F, 2.1F, 0.02F, 0.14F, 0.03F, a(var3, 0.85F), a(var3, 0.3F));

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = 0.5F + 0.45F * var4;

         for (int var6 = -1; var6 <= 1; var6 += 2) {
            a(var0, var6, 0.0F, var5, 0.36F - 0.06F * var4, var5 + 0.35F, 0.02F, 0.07F, 0.02F, a(var3, 0.6F), a(var3, 0.1F));
         }
      }

      var0.e();
   }

   private static void j(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 0.75F, 0.0F);
      var0.d(-0.07F);
      int var3 = c(a(var1.f_a, var1.f_b, 0.5F), 0.45F);
      var0.f_m = true;
      a(var0, 4.7F, 0.3F, 0.0F, 6.2831855F, 32, 6, var3, var3, 0.85F, 1.0F, (byte)1);
      var0.f_m = false;

      for (int var4 = 0; var4 < 9; var4++) {
         float var5 = 6.2831855F * var4 / 9.0F + 0.2F;
         boolean var6 = var4 % 3 != 2;
         var0.d();
         var0.c(c(var5) * 5.0F, 0.25F + 0.35F * a(var4), b(var5) * 5.0F);
         a(var0, var5);
         var0.d(-0.3F - 0.3F * a(var4 + 4));
         var0.e(var4 * 1.3F + 0.15F * b(var2 * 1.2F + var4));
         a(var0, var1, var6 ? 1.7F : 1.2F, var4 % 2 == 0 ? b(var1.f_a, 0.6F) : b(var1.f_b, 0.6F), var4 % 2 == 0 ? b(var1.f_b, 0.15F) : b(var1.f_a, 0.15F));
         var0.e();
         float var7 = var5 + 0.34906587F;
         var0.d();
         var0.c(c(var7) * 4.8F, 0.1F, b(var7) * 4.8F);
         a(var0, var7);
         var0.e((var4 % 2 == 0 ? 1.0F : -1.0F) * (0.9F + 0.2F * b(var2 + var4)));
         var0.d(-0.9F);
         a(var0, 0.8F, a(var1.f_a, -9513846, 0.6F), b(var1.f_a, 0.8F));
         var0.e();
      }

      for (int var8 = 0; var8 < 6; var8++) {
         float var9 = a(var2 * 0.2F + a(var8 + 2));
         float var10 = a(var8 + 7) * 6.2831855F + 0.8F * b(var2 * 0.6F + var8);
         float var11 = 5.4F + 2.0F * a(var8 + 12);
         var0.d();
         var0.c(c(var10) * var11, 0.5F - 9.0F * var9, b(var10) * var11);
         var0.c(var2 * 1.3F + var8);
         var0.d(1.0F + 0.8F * b(var2 * 1.7F + var8 * 2.0F));
         var0.b(0.8F * f(var9) + 0.001F);
         a(var0, 1, f_aZ, 8, 0.0F, a(b(var1.f_a, 0.8F), 0.9F), a(b(var1.f_a, 0.5F), 0.85F), a(-1, 0.8F), 0.09F);
         var0.e();
      }
   }

   private static void a(CombatB var0, float var1, float var2, int var3, int var4, float var5) {
      for (int var6 = 0; var6 < 4; var6++) {
         float[] var7 = f_bb[var6];
         float[] var8 = f_bb[(var6 + 1) % 4];

         for (int var9 = -1; var9 <= 1; var9 += 2) {
            var0.a(
               var7[0] * var1,
               0.0F,
               var7[2] * var1,
               var8[0] * var1,
               0.0F,
               var8[2] * var1,
               0.0F,
               var9 * var2,
               0.0F,
               a(var3, var5),
               a(var3, var5),
               a(b(var3, 0.5F), var5),
               (byte)1
            );
            a(var0, var7[0] * var1, 0.0F, var7[2] * var1, 0.0F, var9 * var2, 0.0F, 0.09F, 0.09F, var4, var4, 0.8F, 1.0F);
         }

         a(var0, var7[0] * var1, 0.0F, var7[2] * var1, var8[0] * var1, 0.0F, var8[2] * var1, 0.09F, 0.09F, var4, var4, 0.8F, 1.0F);
      }
   }

   private static void k(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 5.6F + 0.4F * b(var2 * 1.5F), 0.0F);

      for (int var3 = 0; var3 < 5; var3++) {
         float var4 = a(var2 * 0.5F + var3 / 5.0F);
         float var5 = -1.6F - 3.4F * var4;
         float var6 = 0.6F + 3.0F * var4;
         var0.d();
         var0.c(0.0F, var5, 0.0F);
         a(var0, var6, 0.06F, var3 % 2 == 0 ? var1.f_a : var1.f_b, 0.6F * (1.0F - var4));
         var0.e();
      }

      var0.d();
      var0.c(var2 * 0.7F);
      var0.f_m = true;
      a(var0, 2.5F, 3.3F, var1.f_a, b(var1.f_a, 0.75F), 0.3F);
      var0.f_m = false;
      var0.e();
      var0.d();
      var0.c(-var2 * 1.6F);
      var0.d(var2 * 0.9F);
      var0.f_m = true;
      a(var0, 0.0F, -1.3F, 0.0F, 0.0F, 1.0F, 0.0F, 2.6F, 1.0F, 4, 0.5F, a(var1.f_b, 0.85F), a(b(var1.f_b, 0.7F), 0.95F), (byte)1);
      var0.f_m = false;
      var0.e();
      var0.c(0.0F, 0.0F, 0.0F, 3.0F, a(var1, var1.f_b, 0.4F));

      for (int var7 = 0; var7 < 2; var7++) {
         var0.d();
         var0.c(var2 * (var7 == 0 ? 0.9F : -0.7F));
         var0.e(var7 == 0 ? 0.55F : -0.55F);
         a(var0, 4.1F, 0.1F, var7 == 0 ? b(var1.f_a, 0.4F) : b(var1.f_b, 0.4F), 0.9F);
         a(var0, var1, 4.1F, 0.0F, 0.0F, 0.3F, var7 == 0 ? b(var1.f_b, 0.3F) : b(var1.f_a, 0.3F));
         a(var0, var1, -4.1F, 0.0F, 0.0F, 0.2F, -1);
         var0.e();
      }
   }

   private static void l(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 6.6F + 0.3F * b(var2 * 1.1F), 0.0F);
      float var3 = a(var2 * 0.27F);
      float var4 = var3 < 0.06F ? 1.0F : (var3 > 0.1F && var3 < 0.14F ? 0.7F : 0.0F);
      int var5 = b(var1.f_a, 0.8F);
      int var6 = a(c(var1.f_a, 0.25F), var1.f_b, 0.25F);

      for (int var7 = 0; var7 < f_bc.length; var7++) {
         float[] var8 = f_bc[var7];
         float var9 = var8[3] * (1.0F + 0.04F * b(var2 * 1.3F + var7 * 2.0F));
         a(var0, var8[0], var8[1], var8[2], var9, var9 * 0.86F, var9, 0.0F, 1.0F, 18, 9, var5, var6, 0.62F, 1.0F, (byte)1);
      }

      var0.c(0.0F, 0.3F, 0.0F, 4.6F, a(var1, -1, 0.08F + 0.5F * var4));

      for (int var14 = 0; var14 < 14; var14++) {
         float var16 = a(var2 * (0.9F + 0.3F * a(var14)) + a(var14 + 5));
         float var18 = -3.4F + 6.8F * a(var14 + 11);
         float var10 = -1.6F + 3.2F * a(var14 + 23);
         float var11 = -1.5F - 4.6F * var16;
         a(var0, var18, var11 - 0.5F, var10, 0.0F, 1.0F, 0.0F, 1.25F, 0.2F, 4, 0.2F, a(b(var1.f_a, 0.6F), 0.85F), a(-1, 0.3F), (byte)1);
         if (var16 > 0.9F) {
            float var12 = (var16 - 0.9F) / 0.1F;
            var0.d();
            var0.c(var18, -6.45F, var10);
            a(var0, 0.3F + 0.8F * var12, 0.05F, -1, 0.8F * (1.0F - var12));
            var0.e();
         }
      }

      if (var4 > 0.0F) {
         int var15 = (int)Math.floor(var2 * 0.27F);
         float var17 = -1.5F + 3.0F * a(var15);
         float var19 = -1.2F;
         float var20 = 0.6F;

         for (int var21 = 0; var21 < 4; var21++) {
            float var22 = var17 + (a(var15 * 5 + var21) - 0.5F) * 2.4F;
            float var13 = var19 - 1.15F;
            var0.b(var17, var19, var20, var22, var13, var20, 0.26F, a(var1, -1, var4), a(var1, b(var1.f_b, 0.3F), 0.4F * var4));
            var17 = var22;
            var19 = var13;
         }
      }
   }

   private static void a(
      CombatB var0, CombatA.I_a var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11
   ) {
      for (int var12 = 0; var12 < 5; var12++) {
         float var13 = var12 / 4.0F;
         a(
            var12,
            var2 + (var5 - var2) * var13,
            var3 + (var6 - var3) * var13 + var8 * b(var13 * 3.1415927F),
            var4 + (var7 - var4) * var13,
            var9 * (1.0F - 0.85F * var13)
         );
      }

      b(var0, 5, 6, var10, var11, 0.8F, 1.0F, (byte)1);
      var0.a(var5, var6, var7, 0.75F, a(var1, var11, 0.75F));
   }

   private static void m(CombatB var0, CombatA.I_a var1, float var2) {
      int var3 = a(c(var1.f_a, 0.3F), -7710165, 0.25F);
      int var4 = b(var1.f_a, 0.6F);
      int var5 = a(var3, var4, 0.5F);

      for (int var6 = -1; var6 <= 1; var6 += 2) {
         float[] var7 = new float[8];
         float[] var8 = new float[8];
         float[] var9 = new float[8];

         for (int var10 = 0; var10 < 8; var10++) {
            float var11 = var10 / 7.0F;
            var7[var10] = var6 * (2.3F + 4.6F * b(var11 * 1.35F));
            var8[var10] = -0.6F + 8.6F * var11 - 1.2F * var11 * var11;
            var9[var10] = 0.6F - 2.4F * var11 * var11 + 1.2F * var11 * var11 * var11;
            a(var10, var7[var10], var8[var10], var9[var10], 0.95F * (1.0F - 0.78F * var11));
         }

         b(var0, 8, 7, var3, var4, 0.8F, 1.0F, (byte)1);
         var0.a(var7[7], var8[7], var9[7], 0.8F, a(var1, var4, 0.8F));

         for (int var15 = 0; var15 < 7; var15++) {
            var0.a(
               var7[var15],
               var8[var15],
               var9[var15],
               var7[var15 + 1],
               var8[var15 + 1],
               var9[var15 + 1],
               0.26F,
               a(var1, b(var1.f_b, 0.4F), 0.2F + 0.08F * var15),
               a(var1, b(var1.f_b, 0.4F), 0.28F + 0.08F * var15)
            );
         }

         a(var0, var1, var7[1], var8[1], var9[1], var7[1] + var6 * 0.6F, var8[1] + 2.4F, var9[1] + 2.6F, 0.5F, 0.6F, var5, var4);
         a(var0, var1, var7[3], var8[3], var9[3], var7[3] + var6 * 2.6F, var8[3] + 2.9F, var9[3] + 1.4F, 0.6F, 0.56F, var5, var4);
         a(var0, var1, var7[4], var8[4], var9[4], var7[4] - var6 * 1.3F, var8[4] + 3.3F, var9[4] + 0.6F, 0.3F, 0.5F, var5, var4);
         a(var0, var1, var7[5], var8[5], var9[5], var7[5] + var6 * 2.3F, var8[5] + 1.9F, var9[5] - 1.2F, 0.5F, 0.44F, var5, var4);
         var0.d();
         var0.c(var7[3] + var6 * 1.5F, var8[3] + 1.6F, var9[3] + 0.9F);
         var0.e(3.1415927F + 0.35F * b(var2 * 1.6F + var6));
         var0.c(0.6F * b(var2 * 1.1F + var6 * 2.0F));
         a(var0, 1.0F, var6 > 0 ? -1538518 : -2535126, -7512);
         var0.e();
      }

      for (int var12 = 0; var12 < 5; var12++) {
         float var13 = a(var2 * 0.25F + a(var12 + 3));
         float var14 = a(var12 + 6) * 6.2831855F;
         var0.a(c(var14) * 6.0F, 1.0F + 8.0F * var13, b(var14) * 3.0F - 1.0F, 0.4F, a(var1, b(var1.f_b, 0.5F), 0.8F * f(var13)));
      }
   }

   private static void n(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 0.6F, -4.4F);
      var0.d(0.12F);
      var0.b(0.9F);
      var0.d();
      var0.d(1.5707964F);
      a(var0, 6.1F, 0.36F, 6, b(var1.f_a, 0.4F), b(var1.f_b, 0.4F), 0.7F, 1.0F);
      a(var0, 5.3F, 0.09F, b(var1.f_b, 0.6F), 0.7F);
      a(var0, 0.0F, 0.0F, 5.3F, 32, a(b(var1.f_b, 0.5F), 0.02F), a(b(var1.f_a, 0.3F), 0.3F));
      var0.e();

      for (int var3 = 0; var3 < 16; var3++) {
         float var4 = 6.2831855F * var3 / 16.0F + var2 * 0.12F;
         boolean var5 = (var3 & 1) == 0;
         float var6 = 0.5F + 0.5F * b(var2 * 2.0F + var3 * 0.8F);
         float var7 = var5 ? 3.6F + 0.7F * var6 : 1.9F + 0.4F * var6;
         a(
            var0,
            var1,
            c(var4) * 6.7F,
            b(var4) * 6.7F,
            0.0F,
            c(var4),
            b(var4),
            0.0F,
            var7,
            var5 ? 0.62F : 0.42F,
            4,
            0.22F,
            var5 ? b(var1.f_a, 0.35F) : b(var1.f_b, 0.35F)
         );
         if (var5) {
            var0.a(c(var4) * (6.7F + var7), b(var4) * (6.7F + var7), 0.0F, 0.6F + 0.5F * var6, a(var1, -1, 0.7F));
         }
      }

      for (int var8 = 0; var8 < 12; var8++) {
         float var9 = 6.2831855F * var8 / 12.0F - var2 * 0.3F;
         a(var0, var1, c(var9) * 5.3F, b(var9) * 5.3F, 0.0F, 0.17F, b(var1.f_b, 0.6F));
      }
   }

   private static void o(CombatB var0, CombatA.I_a var1, float var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         float var4 = var2 / 2.4F + var3 / 3.0F;
         int var5 = (int)Math.floor(var4) * 13 + var3 * 101;
         float var6 = a(var4);
         float var7 = (a(var5) - 0.5F) * 8.0F;
         float var8 = 6.0F + 3.4F * a(var5 + 1);
         float var9 = (a(var5 + 2) - 0.5F) * 5.0F;
         int var10 = a(var5 + 3) < 0.5F ? var1.f_a : var1.f_b;
         int var11 = var10 == var1.f_a ? var1.f_b : var1.f_a;
         if (var6 < 0.22F) {
            float var29 = var6 / 0.22F;
            float var30 = 1.0F - (1.0F - var29) * (1.0F - var29);
            float var31 = var7 * var30 * 1.0F;
            float var32 = 0.4F + (var8 - 0.4F) * var30;
            float var33 = var9 * var30;
            float var34 = var7 * Math.max(0.0F, var30 - 0.3F);
            float var35 = 0.4F + (var8 - 0.4F) * Math.max(0.0F, var30 - 0.3F);
            float var36 = var9 * Math.max(0.0F, var30 - 0.3F);
            var0.b(var34, var35, var36, var31, var32, var33, 0.2F, a(var1, -1, 0.9F), a(var1, b(var10, 0.3F), 0.3F));
            var0.a(var31, var32, var33, 0.6F, a(var1, -1, 0.9F));
         } else {
            float var12 = (var6 - 0.22F) / 0.78F;
            float var13 = 1.0F - (1.0F - var12) * (1.0F - var12) * (1.0F - var12);
            float var14 = 1.0F - var12 * var12;
            if (var12 < 0.2F) {
               var0.c(var7, var8, var9, 4.0F * (1.0F - var12 * 5.0F) + 1.0F, a(var1, -1, 0.7F * (1.0F - var12 * 5.0F)));
            }

            for (int var15 = 0; var15 < 18; var15++) {
               float var16 = a(var5 + 10 + var15) * 6.2831855F;
               float var17 = (float)Math.acos(1.0F - 2.0F * a(var5 + 40 + var15));
               float var18 = b(var17) * c(var16);
               float var19 = c(var17);
               float var20 = b(var17) * b(var16);
               float var21 = 4.8F * var13 * (0.75F + 0.25F * a(var5 + 70 + var15));
               float var22 = 1.6F * var12 * var12;
               float var23 = var7 + var18 * var21;
               float var24 = var8 + var19 * var21 - var22;
               float var25 = var9 + var20 * var21;
               int var26 = var15 % 3 == 0 ? var11 : var10;
               float var27 = var21 * 0.55F;
               var0.a(
                  var7 + var18 * var27,
                  var8 + var19 * var27 - var22 * 0.5F,
                  var9 + var20 * var27,
                  var23,
                  var24,
                  var25,
                  0.22F,
                  a(var1, var26, 0.0F),
                  a(var1, b(var26, 0.3F), 0.75F * var14)
               );
               var0.f_m = true;
               a(
                  var0,
                  var23 - var18 * 0.45F,
                  var24 - var19 * 0.45F,
                  var25 - var20 * 0.45F,
                  var18,
                  var19 - 0.3F * var12,
                  var20,
                  1.2F * var14 + 0.15F,
                  0.26F,
                  4,
                  0.6F,
                  a(b(var26, 0.3F), 0.9F * var14),
                  a(-1, var14),
                  (byte)1
               );
               var0.f_m = false;
               if (var15 % 2 == 0) {
                  float var28 = 0.5F + 0.5F * b(var2 * 14.0F + var15 * 2.1F);
                  var0.b(var23, var24, var25, (0.5F + 0.6F * var28) * var14, a(var1, -1, 0.9F * var14));
               }
            }
         }
      }
   }

   private static void p(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 6.0F + 0.35F * b(var2 * 1.2F), 0.0F);
      var0.e(0.4F);
      var0.d(0.22F);
      float var3 = 2.75F;
      var0.d();
      var0.c(var2 * 0.5F);
      a(var0, 0.0F, 0.0F, 0.0F, var3, var3 * 0.94F, var3, 0.0F, 1.0F, 24, 12, b(var1.f_a, 0.35F), b(var1.f_b, 0.15F), 0.65F, 1.0F, (byte)1);
      float[] var4 = new float[]{0.62F, 0.3F, -0.05F, -0.4F, -0.7F};

      for (int var5 = 0; var5 < var4.length; var5++) {
         var0.d();
         var0.c(0.0F, var3 * 0.94F * b(var4[var5]), 0.0F);
         a(var0, var3 * c(var4[var5]) * 1.005F, var5 == 2 ? 0.16F : 0.09F, var5 % 2 == 0 ? b(var1.f_b, 0.55F) : b(var1.f_a, 0.7F), 0.75F);
         var0.e();
      }

      var0.a(c(1.0F) * var3 * 0.8F, -0.6F, b(1.0F) * var3 * 0.8F, 0.9F, a(var1, b(var1.f_b, 0.3F), 0.5F));
      var0.e();
      var0.c(0.0F, 0.0F, 0.0F, 2.6F, a(var1, b(var1.f_a, 0.3F), 0.3F));
      var0.d();
      var0.c(var2 * 0.25F);
      a(var0, 0.0F, 3.5F, 4.3F, 40, a(b(var1.f_b, 0.5F), 0.5F), a(b(var1.f_b, 0.3F), 0.85F));
      a(var0, 0.0F, 4.3F, 4.5F, 40, a(b(var1.f_b, 0.3F), 0.85F), a(-1, 0.2F));
      a(var0, 0.0F, 4.75F, 5.7F, 40, a(b(var1.f_a, 0.4F), 0.75F), a(b(var1.f_a, 0.6F), 0.35F));
      a(var0, 5.95F, 0.07F, -1, 0.8F);
      a(var0, 3.45F, 0.06F, -1, 0.6F);

      for (int var9 = 0; var9 < 9; var9++) {
         float var6 = a(var9 + 4) * 6.2831855F;
         float var7 = 3.6F + 2.2F * a(var9 + 9);
         float var8 = 0.5F + 0.5F * b(var2 * 2.6F + var9 * 1.9F);
         var0.a(c(var6) * var7, 0.05F, b(var6) * var7, 0.25F + 0.3F * var8, a(var1, -1, 0.5F + 0.4F * var8));
      }

      var0.e();
      var0.d();
      var0.e(-0.6F);
      float var10 = var2 * 1.1F;
      a(var0, c(var10) * 7.2F, 0.0F, b(var10) * 7.2F, 0.55F, -1, b(var1.f_b, 0.4F), 0.85F, 1.0F);

      for (int var11 = 1; var11 <= 6; var11++) {
         float var12 = var10 - var11 * 0.09F;
         var0.a(c(var12) * 7.2F, 0.0F, b(var12) * 7.2F, 0.4F - 0.05F * var11, a(var1, b(var1.f_b, 0.5F), 0.6F - 0.09F * var11));
      }

      var0.e();
   }

   private static void q(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 7.8F + 0.35F * b(var2 * 1.1F), 0.0F);
      var0.c(0.35F * b(var2 * 0.6F));
      var0.e(-0.3F);
      float var3 = 3.7F;
      float var4 = 0.6F;
      byte var5 = 24;
      int var6 = b(var1.f_a, 0.55F);
      int var7 = b(var1.f_b, 0.25F);
      float var8 = 0.0F;
      float var9 = 0.0F;
      float var10 = 0.0F;
      float var11 = 0.0F;

      for (int var12 = 0; var12 <= var5; var12++) {
         float var13 = (float)var12 / var5;
         float var14 = (62.0F + 236.0F * var13) * 3.1415927F / 180.0F;
         float var15 = c(var14) * var3;
         float var16 = b(var14) * var3;
         float var17 = 2.5F * (float)Math.pow(Math.max(0.0F, b(3.1415927F * var13)), 0.75);
         float var18 = var15 * (1.0F - var17 / var3) + 0.25F * var17;
         float var19 = var16 * (1.0F - var17 / var3);
         if (var12 > 0) {
            int var20 = a(var6, 0.8F);
            int var21 = a(var7, 0.7F);
            var0.a(var8, var9, var4, var15, var16, var4, var18, var19, var4, var10, var11, var4, var20, var20, var21, var21, (byte)1);
            var0.a(var8, var9, -var4, var15, var16, -var4, var18, var19, -var4, var10, var11, -var4, var20, var20, var21, var21, (byte)1);
            var0.a(var8, var9, -var4, var15, var16, -var4, var15, var16, var4, var8, var9, var4, a(-1, 0.6F), (byte)1);
            var0.a(var10, var11, -var4, var18, var19, -var4, var18, var19, var4, var10, var11, var4, a(var7, 0.6F), (byte)1);
         }

         a(var12, var15, var16, var4, 0.17F);
         var8 = var15;
         var9 = var16;
         var10 = var18;
         var11 = var19;
      }

      var0.f_m = true;
      b(var0, var5 + 1, 5, -1, -1, 0.75F, 1.0F, (byte)1);
      var0.f_m = false;
      var0.f_i++;
      float[][] var22 = new float[][]{{-2.55F, 0.9F, 0.5F}, {-2.75F, -0.75F, 0.34F}, {-1.75F, -2.1F, 0.42F}, {-1.9F, 2.15F, 0.3F}};

      for (float[] var29 : var22) {
         for (int var30 = -1; var30 <= 1; var30 += 2) {
            for (int var31 = 0; var31 < 10; var31++) {
               float var32 = 6.2831855F * var31 / 10.0F;
               float var33 = 6.2831855F * (var31 + 1) / 10.0F;
               a(
                  var0,
                  1,
                  var29[0] + c(var32) * var29[2],
                  var29[1] + b(var32) * var29[2],
                  var29[0] + c(var33) * var29[2],
                  var29[1] + b(var33) * var29[2],
                  var30 * (var4 + 0.03F),
                  0.12F,
                  0.12F,
                  a(-1, 0.7F),
                  a(-1, 0.7F)
               );
            }
         }
      }

      var0.f_i--;
      var0.c(-1.6F, 0.0F, 0.0F, 5.0F, a(var1, b(var1.f_a, 0.3F), 0.14F));
      float[][] var24 = new float[][]{{-2.9F, -2.3F, 1.3F}, {-1.2F, -3.45F, 2.1F}, {0.8F, -3.0F, 1.2F}};

      for (int var26 = 0; var26 < 3; var26++) {
         float[] var28 = var24[var26];
         var0.d();
         var0.c(var28[0], var28[1], 0.0F);
         var0.e(0.3F + 0.22F * b(var2 * 1.7F + var26 * 2.0F));
         a(var0, 1, 0.0F, 0.0F, 0.0F, -var28[2], 0.0F, 0.07F, 0.07F, a(-1, 0.7F), a(-1, 0.7F));
         a(var0, var1, f_aJ, 0.0F, -var28[2] - 0.7F, 0.0F, 0.85F, var2 * 1.2F + var26 * 2.0F, var26 == 1 ? b(var1.f_b, 0.3F) : b(var1.f_a, 0.3F));
         var0.e();
      }
   }

   private static void r(CombatB var0, CombatA.I_a var1, float var2) {
      int var3 = b(var1.f_a, 0.2F);
      int var4 = c(var1.f_a, 0.25F);

      for (int var5 = -1; var5 <= 1; var5 += 2) {
         float var6 = -1.5707964F;
         float var7 = var5 * 2.62F;

         for (int var8 = 0; var8 <= 14; var8++) {
            float var9 = var8 / 14.0F;
            float var10 = var6 + var7 * var9;
            a(var8, c(var10) * 4.85F, 0.7F + 1.5F * var9 * var9, b(var10) * 4.85F, 0.24F - 0.12F * var9);
         }

         var0.f_m = true;
         b(var0, 15, 5, var4, b(var1.f_a, 0.4F), 0.8F, 1.0F, (byte)1);
         var0.f_m = false;

         for (int var12 = 0; var12 < 10; var12++) {
            float var13 = (var12 + 0.6F) / 10.4F;
            float var14 = var6 + var7 * var13;
            boolean var11 = (var12 & 1) == 0;
            var0.d();
            var0.c(c(var14) * 4.9F, 0.7F + 1.5F * var13 * var13, b(var14) * 4.9F);
            a(var0, var14);
            var0.e(var5 * (1.5707964F - (var11 ? 0.8F : 0.25F)));
            var0.c(var5 * (var11 ? -0.7F : 0.5F));
            var0.d(0.05F * b(var2 * 1.4F + var12));
            a(var0, (var11 ? 1.35F : 1.1F) * (1.0F - 0.25F * var13), var12 % 3 == 2 ? b(var1.f_b, 0.3F) : var3, -1);
            var0.e();
            if (var12 % 3 == 1) {
               a(var0, var1, c(var14) * 5.25F, 0.55F + 1.5F * var13 * var13, b(var14) * 5.25F, 0.26F, b(var1.f_b, 0.4F));
            }
         }
      }

      var0.f_i++;
      b(var0, var1, 0.0F, 2.9F + 0.12F * b(var2 * 2.0F), 4.9F, 0.72F, var1.f_b);
      var0.f_i--;
      var0.b(0.0F, 2.9F, 5.3F, 1.5F + 0.5F * b(var2 * 2.6F), a(var1, -1, 0.7F));
   }

   private static void s(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 0.9F, 0.0F);
      byte var3 = 56;
      var0.f_m = true;

      for (int var4 = 0; var4 < 2; var4++) {
         float var5 = 0.0F;
         float var6 = 0.0F;
         float var7 = 0.0F;
         int var8 = 0;
         float var9 = 0.0F;

         for (int var10 = 0; var10 <= var3; var10++) {
            float var11 = 6.2831855F * var10 / var3;
            float var12 = var4 * 2.1F;
            float var13 = (var4 == 0 ? 5.1F : 4.2F) + 0.45F * b(3.0F * var11 + var2 * 0.8F + var12);
            float var14 = (var4 == 0 ? 3.6F : 2.6F) + 1.5F * b(5.0F * var11 + var2 * 1.3F + var12) + 0.8F * b(9.0F * var11 - var2 * 2.1F);
            float var15 = 0.55F + 0.45F * b(23.0F * var11 + var2 * 3.0F + b(7.0F * var11) * 2.0F);
            float var16 = (var4 == 0 ? 0.8F : 0.5F) * (0.55F + 0.45F * var15);
            int var17 = CombatB.a(var1.f_a, var1.f_b, 0.5F + 0.5F * b(2.0F * var11 + var2 * 0.5F + var12)) | 0xFF000000;
            float var18 = c(var11) * var13;
            float var19 = b(var11) * var13;
            if (var10 > 0) {
               float var20 = var7 * 0.35F;
               float var21 = var14 * 0.35F;
               var0.a(
                  var5,
                  0.0F,
                  var6,
                  var18,
                  0.0F,
                  var19,
                  var18,
                  var21,
                  var19,
                  var5,
                  var20,
                  var6,
                  a(b(var8, 0.45F), var9),
                  a(b(var17, 0.45F), var16),
                  a(var17, var16 * 0.55F),
                  a(var8, var9 * 0.55F),
                  (byte)1
               );
               var0.a(
                  var5,
                  var20,
                  var6,
                  var18,
                  var21,
                  var19,
                  var18,
                  var14,
                  var19,
                  var5,
                  var7,
                  var6,
                  a(var8, var9 * 0.55F),
                  a(var17, var16 * 0.55F),
                  a(var17, 0.0F),
                  a(var8, 0.0F),
                  (byte)1
               );
            }

            var5 = var18;
            var6 = var19;
            var7 = var14;
            var8 = var17;
            var9 = var16;
         }
      }

      var0.f_m = false;

      for (int var22 = 0; var22 <= 48; var22++) {
         float var24 = 6.2831855F * var22 / 48.0F;
         float var26 = 5.1F + 0.45F * b(3.0F * var24 + var2 * 0.8F);
         a(var22, c(var24) * var26, 0.0F, b(var24) * var26, 0.1F);
      }

      var0.f_m = true;
      b(var0, 49, 4, -1, -1, 0.7F, 1.0F, (byte)1);
      var0.f_m = false;

      for (int var23 = 0; var23 < 8; var23++) {
         float var25 = 0.5F + 0.5F * b(var2 * (1.6F + a(var23)) + var23 * 2.7F);
         float var27 = a(var23 + 3) * 6.2831855F;
         float var28 = 2.0F + 4.5F * a(var23 + 8);
         var0.b(c(var27) * var28, 3.0F + 3.5F * a(var23 + 14), b(var27) * var28, 0.4F + 0.7F * var25, a(var1, -1, 0.3F + 0.6F * var25));
      }
   }

   public static void b(CombatB var0, int var1, CombatA.I_b var2, CombatA.I_a var3, float var4) {
      if (var1 != 0) {
         var0.d();
         b(var0, var2);
         var0.c(0.0F, -4.0F, -2.5F);
         var0.b(var4);
         var0.f_i = 2.0F;
         float var5 = var2.f_f;
         a(var0, var3, var5);
         float var6 = Math.max(0.0F, Math.min(0.1F, var5 - var2.f_k));
         var2.f_k = var5;
         var2.f_i = var2.f_i + (var2.f_g - var2.f_i) * (1.0F - (float)Math.exp(-7.0F * var6));
         float var7 = var2.f_h ? var2.f_i : var2.f_g;
         float var8;
         float var9;
         switch (var1) {
            case 2:
               var8 = 4.0F;
               var9 = 0.35F;
               break;
            case 3:
            case 8:
               var8 = 1.6F;
               var9 = 0.05F + 0.06F * var7;
               break;
            case 4:
            case 5:
            case 7:
            default:
               var8 = 1.9F + 3.0F * var7;
               var9 = 0.13F + 0.22F * var7;
               break;
            case 6:
               var8 = 13.0F + 5.0F * var7;
               var9 = 0.2F;
         }

         var2.f_j = (var2.f_j + var6 * var8) % 6.2831855F;
         float var10 = b(var2.f_h ? var2.f_j : var5 * var8) * var9;

         for (int var11 = -1; var11 <= 1; var11 += 2) {
            var0.d();
            var0.c(var11 * 0.9F, 0.0F, 0.0F);
            var0.c(var11 * (0.5F + var10));
            switch (var1) {
               case 1:
                  a(var0, var11, var3, var5);
                  break;
               case 2:
                  b(var0, var11, var3, var5);
                  break;
               case 3:
                  c(var0, var11, var3, var5);
                  break;
               case 4:
                  d(var0, var11, var3, var5);
                  break;
               case 5:
                  e(var0, var11, var3, var5);
                  break;
               case 6:
                  f(var0, var11, var3, var5);
                  break;
               case 7:
                  g(var0, var11, var3, var5);
                  break;
               case 8:
                  h(var0, var11, var3, var5);
            }

            var0.e();
         }

         var0.b();
         var0.f_m = false;
         var0.f_i = 0.0F;
         var0.e();
      }
   }

   private static void a(CombatB var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11) {
      float var12 = c(var4);
      float var13 = b(var4);
      float var14 = -var13;
      float var15 = var12;
      float[] var16 = f_bd;

      for (int var17 = 0; var17 < 8; var17++) {
         var16[var17 * 2] = var2 + var12 * var5 * f_be[var17] + var14 * var6 * f_bf[var17];
         var16[var17 * 2 + 1] = var3 + var13 * var5 * f_be[var17] + var15 * var6 * f_bf[var17];
      }

      a(var0, var1, var16, 8, var7, var8, var9, var10, 0.17F);
      a(var0, var1, var2, var3, var2 + var12 * var5 * 0.93F, var3 + var13 * var5 * 0.93F, var7 - 0.03F, 0.26F, 0.05F, var11, a(var11, 0.35F));
      a(var0, var1, var2, var3, var2 + var12 * var5 * 0.93F, var3 + var13 * var5 * 0.93F, var7 + 0.03F, 0.26F, 0.05F, var11, a(var11, 0.35F));
   }

   private static float g(float var0) {
      float var1 = e(var0) * 3.0F;
      int var2 = Math.min(2, (int)var1);
      return f_bg[var2][0] + (f_bg[var2 + 1][0] - f_bg[var2][0]) * (var1 - var2);
   }

   private static float h(float var0) {
      float var1 = e(var0) * 3.0F;
      int var2 = Math.min(2, (int)var1);
      return f_bg[var2][1] + (f_bg[var2 + 1][1] - f_bg[var2][1]) * (var1 - var2);
   }

   private static void a(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      var0.b(0.84F);
      int var4 = b(var2.f_a, 0.88F);
      int var5 = b(var2.f_a, 0.45F);
      int var6 = a(-1, 0.9F);

      for (int var7 = 0; var7 < 3; var7++) {
         int var8 = var7 == 0 ? 12 : (var7 == 1 ? 10 : 8);
         float var9 = var7 == 0 ? 1.0F : (var7 == 1 ? 0.56F : 0.3F);

         for (int var10 = 0; var10 < var8; var10++) {
            float var11 = (var10 + 0.3F) / var8;
            float var12 = -1.52F + 1.34F * (float)Math.pow(var11, 1.25) + 0.07F * var7 + 0.03F * b(var3 * 1.5F + var10 * 0.7F + var7);
            float var13 = (6.6F + 7.6F * var11) * var9;
            float var14 = var7 == 0 ? 2.5F : (var7 == 1 ? 2.3F : 1.9F);
            int var15 = a(var7 == 0 ? b(var2.f_a, 0.7F) : var4, 0.7F);
            int var16 = a(var7 == 0 ? var5 : b(var2.f_a, 0.7F), 0.8F);
            a(var0, var1, g(var11), h(var11) - 0.2F, var12, var13, var14, -0.42F * var7 - 0.02F * var10, var15, var16, a(-1, 0.85F), var6);
         }
      }

      for (int var17 = 0; var17 < 7; var17++) {
         float var19 = var17 / 6.0F;
         a(var17, var1 * g(var19), h(var19) + 0.25F * b(var19 * 3.1415927F), -1.1F, 0.62F - 0.4F * var19);
      }

      b(var0, 7, 7, b(var2.f_a, 0.6F), var4, 0.45F, 1.0F, (byte)1);

      for (int var18 = 0; var18 < 4; var18++) {
         float var20 = 0.5F + 0.5F * b(var3 * 2.2F + var18 * 1.9F);
         float var21 = 0.3F + 0.22F * var18;
         var0.b(var1 * (g(var21) + 1.5F), h(var21) - 5.0F - 2.0F * var18, 0.3F, 0.5F + 0.8F * var20, a(var2, -1, 0.3F + 0.5F * var20));
      }
   }

   private static void b(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      int var4 = c(var2.f_a, 0.6F);
      int var5 = a(c(var2.f_a, 0.45F), 0.9F);
      a(var0, var1, f_bh, 8, 0.0F, a(b(var2.f_a, 0.6F), 0.5F), a(var2.f_a, 0.75F), a(var4, 0.9F), 1.15F);
      a(var0, var1, f_bi, 7, 0.1F, a(b(var2.f_b, 0.6F), 0.5F), a(var2.f_b, 0.75F), a(var4, 0.9F), 0.95F);
      var0.f_i++;

      for (int var6 = 1; var6 < 8; var6++) {
         float var7 = f_bh[var6 * 2];
         float var8 = f_bh[var6 * 2 + 1];
         a(var0, var1, 0.2F, 0.6F, var7 * 0.93F, var8 * 0.93F + 0.04F, 0.03F, 0.24F, 0.08F, var5, var5);
         float var9 = 6.6F + (var7 - 6.6F) * 0.87F;
         float var10 = 5.3F + (var8 - 5.3F) * 0.87F;
         a(var0, var1, var9, var10, 0.05F, 0.3F, a(-1, 0.95F), a(-1, 0.7F));
         if (var6 < 7) {
            float var11 = f_bh[var6 * 2 + 2];
            float var12 = f_bh[var6 * 2 + 3];
            a(var0, var1, var7 * 0.6F, var8 * 0.6F + 0.2F, var11 * 0.6F, var12 * 0.6F + 0.2F, 0.03F, 0.12F, 0.12F, var5, var5);
            a(var0, var1, 6.6F + ((var7 + var11) * 0.5F - 6.6F) * 0.9F, 5.3F + ((var8 + var12) * 0.5F - 5.3F) * 0.9F, 0.05F, 0.19F, a(-1, 0.9F), a(-1, 0.6F));
         }
      }

      for (int var13 = 1; var13 < 7; var13++) {
         float var15 = f_bi[var13 * 2];
         float var17 = f_bi[var13 * 2 + 1];
         a(var0, var1, 0.2F, 0.0F, var15 * 0.93F, var17 * 0.93F, 0.13F, 0.22F, 0.08F, var5, var5);
         a(var0, var1, 5.0F + (var15 - 5.0F) * 0.86F, -4.1F + (var17 + 4.1F) * 0.86F, 0.15F, 0.26F, a(-1, 0.95F), a(-1, 0.7F));
      }

      a(var0, var1, 8.0F, 6.9F, 0.06F, 1.5F, a(c(var2.f_a, 0.5F), 0.9F), a(c(var2.f_a, 0.5F), 0.9F));
      a(var0, var1, 8.0F, 6.9F, 0.08F, 1.05F, a(b(var2.f_b, 0.5F), 0.95F), a(var2.f_b, 0.95F));
      a(var0, var1, 8.3F, 7.2F, 0.1F, 0.4F, a(-1, 1.0F), a(-1, 0.9F));
      a(var0, var1, 5.6F, -4.6F, 0.16F, 1.1F, a(c(var2.f_b, 0.5F), 0.9F), a(c(var2.f_b, 0.5F), 0.9F));
      a(var0, var1, 5.6F, -4.6F, 0.18F, 0.7F, a(b(var2.f_a, 0.6F), 0.95F), a(var2.f_a, 0.95F));
      var0.f_i--;
      var0.a(var1 * 8.0F, 6.9F, 0.2F, 2.6F, a(var2, var2.f_b, 0.25F));

      for (int var14 = 0; var14 < 4; var14++) {
         float var16 = a(var3 * 0.35F + a(var14 + 3 + var1));
         var0.a(
            var1 * (3.0F + 7.0F * a(var14 + 6)),
            6.0F * a(var14 + 10) - 9.0F * var16,
            0.3F,
            0.4F,
            a(var2, b(var14 % 2 == 0 ? var2.f_a : var2.f_b, 0.5F), 0.8F * f(var16))
         );
      }
   }

   private static void c(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      for (int var4 = 0; var4 < 6; var4++) {
         float var5 = var4 / 5.0F;
         float var6 = 1.2F - 2.0F * var5;
         float var7 = 2.3F + 0.5F * b(var3 * 1.5F + var4 * 0.9F);
         float var8 = 13.0F - 7.0F * Math.abs(var5 - 0.25F) * 1.05F;
         int var9 = a(var2.f_a, var2.f_b, var5);
         float var10 = var1 * c(var6);
         float var11 = b(var6);
         a(var0, var2, var10 * var7, 1.0F + var11 * var7, 0.0F, var10, var11, -0.12F, var8, 1.55F - 0.4F * var5, 6, 0.24F, b(var9, 0.2F));
         var0.a(var10 * (var7 + var8), 1.0F + var11 * (var7 + var8), -0.12F * var8, 0.9F, a(var2, -1, 0.6F + 0.3F * b(var3 * 2.5F + var4)));
         if (var4 < 5) {
            float var12 = var6 - 0.2F;
            a(
               var0,
               var1 * c(var12) * 1.6F,
               1.0F + b(var12) * 1.6F,
               0.5F,
               var1 * c(var12),
               b(var12),
               0.2F,
               3.6F,
               0.6F,
               4,
               0.3F,
               a(b(var9, 0.4F), 0.7F),
               a(-1, 0.9F),
               (byte)1
            );
         }
      }

      for (int var13 = 0; var13 < 5; var13++) {
         float var14 = var3 * 0.8F + var13 * 1.3F;
         float var15 = 6.0F + 3.0F * a(var13 + 2);
         a(
            var0,
            var1 * (var15 + 0.8F * c(var14)),
            2.0F + 5.0F * b(var14 * 0.7F + var13),
            0.8F * b(var14),
            b(var14),
            c(var14),
            0.3F,
            0.9F,
            0.22F,
            4,
            0.5F,
            a(b(var2.f_b, 0.5F), 0.85F),
            a(-1, 0.95F),
            (byte)1
         );
      }

      var0.c(var1 * 1.0F, 1.0F, 0.0F, 3.0F, a(var2, var2.f_a, 0.25F));
   }

   private static void d(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      var0.f_m = true;

      for (int var4 = 0; var4 < 5; var4++) {
         float var5 = var4 / 4.0F;
         float var6 = 1.0F - 1.7F * var5;
         float var7 = 15.5F - 4.5F * var5;
         int var8 = a(var2.f_a, var2.f_b, var5);
         float var9 = 0.0F;
         float var10 = 0.0F;
         float var11 = 0.0F;
         float var12 = 0.0F;
         float var13 = 0.0F;

         for (int var14 = 0; var14 <= 14; var14++) {
            float var15 = var14 / 14.0F;
            float var16 = var6 - 0.45F * var15 + 0.16F * var15 * b(var3 * 1.8F - var15 * 3.0F + var4);
            float var17 = var1 * c(var16) * var7 * var15;
            float var18 = 0.8F + b(var16) * var7 * var15;
            float var19 = -0.3F * var4 + 1.2F * var15 * b(var3 * 1.5F - var15 * 4.0F + var4 * 0.8F);
            float var20 = 2.5F * d(b(3.1415927F * Math.min(1.0F, 0.1F + 0.9F * var15)) + 0.02F);
            float var21 = 0.6F + 0.4F * b(var15 * 26.0F - var3 * 2.5F + var4 * 2.0F);
            float var22 = 0.85F * (1.0F - var15 * var15 * var15) * var21;
            if (var14 > 0) {
               var0.a(
                  var9,
                  var10 - var12,
                  var11,
                  var17,
                  var18 - var20,
                  var19,
                  var17,
                  var18 - var20 * 0.45F,
                  var19,
                  var9,
                  var10 - var12 * 0.45F,
                  var11,
                  a(b(var8, 0.75F), var13),
                  a(b(var8, 0.75F), var22),
                  a(b(var8, 0.3F), var22 * 0.75F),
                  a(b(var8, 0.3F), var13 * 0.75F),
                  (byte)1
               );
               var0.a(
                  var9,
                  var10 - var12 * 0.45F,
                  var11,
                  var17,
                  var18 - var20 * 0.45F,
                  var19,
                  var17,
                  var18 + var20,
                  var19,
                  var9,
                  var10 + var12,
                  var11,
                  a(b(var8, 0.3F), var13 * 0.75F),
                  a(b(var8, 0.3F), var22 * 0.75F),
                  a(var8, 0.0F),
                  a(var8, 0.0F),
                  (byte)1
               );
            }

            var9 = var17;
            var10 = var18;
            var11 = var19;
            var12 = var20;
            var13 = var22;
         }
      }

      var0.f_m = false;

      for (int var23 = 0; var23 < 7; var23++) {
         float var24 = 0.5F + 0.5F * b(var3 * (1.8F + a(var23)) + var23 * 2.3F);
         var0.b(var1 * (3.0F + 10.0F * a(var23 + 4)), -3.0F + 12.0F * a(var23 + 9), 0.6F, 0.4F + 0.8F * var24, a(var2, -1, 0.25F + 0.6F * var24));
      }
   }

   private static void e(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      float var4 = 6.4F;
      float var5 = 8.0F;
      int var6 = c(var2.f_a, 0.5F);
      int var7 = c(var2.f_a, 0.2F);
      int var8 = b(var2.f_a, 0.3F);
      float var9 = 0.6F + 0.4F * b(var3 * 2.4F);

      for (int var10 = 1; var10 <= f_bj.length; var10++) {
         float var11 = f_bj[var10 - 1][0];
         float var12 = f_bj[var10 - 1][1];
         float var13 = var10 == f_bj.length ? 0.4F : f_bj[var10][0];
         float var14 = var10 == f_bj.length ? -1.4F : f_bj[var10][1];
         float var15 = (var11 + var13) * 0.5F;
         float var16 = (var12 + var14) * 0.5F;
         var15 += (var4 - var15) * 0.26F;
         var16 += (var5 - var16) * 0.26F;
         var0.a(
            var1 * var4,
            var5,
            0.0F,
            var1 * var11,
            var12,
            0.0F,
            var1 * var15,
            var16,
            0.0F,
            var1 * var13,
            var14,
            0.0F,
            a(var6, 0.85F),
            a(var7, 0.7F),
            a(var7, 0.8F),
            a(var7, 0.7F),
            (byte)1
         );
         var0.f_i += 0.6F;
         a(var0, var1, var11, var12, var15, var16, 0.03F, 0.3F, 0.3F, a(b(var2.f_a, 0.5F), 0.9F), a(b(var2.f_a, 0.5F), 0.9F));
         a(var0, var1, var15, var16, var13, var14, 0.03F, 0.3F, 0.3F, a(b(var2.f_a, 0.5F), 0.9F), a(b(var2.f_a, 0.5F), 0.9F));
         int var17 = a(var2, b(var2.f_b, 0.3F), 0.75F * var9);
         int var18 = a(var2, var2.f_b, 0.0F);
         a(var0, var1, var4, var5, var15, var16, 0.04F, 0.2F, 0.06F, var17, var18);
         a(
            var0,
            var1,
            var4 + (var15 - var4) * 0.5F,
            var5 + (var16 - var5) * 0.5F,
            var11 + (var15 - var11) * 0.45F,
            var12 + (var16 - var12) * 0.45F,
            0.04F,
            0.13F,
            0.04F,
            var17,
            var18
         );
         a(
            var0,
            var1,
            var4 + (var15 - var4) * 0.6F,
            var5 + (var16 - var5) * 0.6F,
            var13 + (var15 - var13) * 0.45F,
            var14 + (var16 - var14) * 0.45F,
            0.04F,
            0.13F,
            0.04F,
            var17,
            var18
         );
         var0.f_i -= 0.6F;
      }

      var0.a(var1 * var4, var5, 0.0F, var1 * 0.4F, -1.4F, 0.0F, var1 * 0.2F, 1.6F, 0.0F, a(var6, 0.85F), a(var7, 0.7F), a(var6, 0.85F), (byte)1);
      var0.f_i++;
      a(0, var1 * 0.2F, 1.2F, 0.0F, 0.72F);
      a(1, var1 * 3.4F, 5.2F, 0.0F, 0.62F);
      a(2, var1 * var4, var5, 0.0F, 0.55F);
      b(var0, 3, 6, var8, b(var2.f_a, 0.6F), 0.85F, 1.0F, (byte)1);

      for (float[] var24 : f_bj) {
         float var25 = 0.9F;

         for (int var27 = 0; var27 < 5; var27++) {
            float var29 = var27 / 4.0F;
            a(var27, var1 * (var4 + (var24[0] - var4) * var29), var5 + (var24[1] - var5) * var29 + var25 * b(var29 * 3.1415927F), 0.0F, 0.42F - 0.3F * var29);
         }

         b(var0, 5, 5, var8, b(var2.f_a, 0.7F), 0.85F, 1.0F, (byte)1);
         a(var0, var2, var1 * var24[0], var24[1], 0.0F, var1 * (var24[0] - var4), var24[1] - var5 - 3.0F, 0.0F, 1.5F, 0.26F, 4, 0.25F, b(var2.f_b, 0.4F));
      }

      a(var0, var2, var1 * var4, var5, 0.0F, -var1 * 0.25F, 1.0F, 0.0F, 3.2F, 0.5F, 4, 0.25F, b(var2.f_b, 0.3F));
      var0.f_i--;

      for (int var20 = 0; var20 < 5; var20++) {
         float var22 = a(var3 * 0.4F + a(var20 + 7 + var1));
         var0.a(
            var1 * (4.0F + 9.0F * a(var20 + 2)),
            -5.0F + 6.0F * a(var20 + 5) - 6.0F * var22,
            0.4F,
            0.45F * (1.0F - var22),
            a(var2, b(var2.f_b, 0.4F), 0.9F * (1.0F - var22))
         );
      }
   }

   private static void a(CombatB var0, int var1, CombatA.I_a var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = c(var3);
      float var10 = b(var3);
      float var11 = -var10;
      float var12 = var9;
      float[] var13 = f_bd;
      byte var14 = 12;

      for (int var15 = 0; var15 < var14; var15++) {
         float var16 = 6.2831855F * var15 / var14;
         float var17 = 0.5F - 0.5F * c(var16);
         float var18 = 0.5F * b(var16) * (0.45F + 0.55F * var17) * (b(var16) > 0.0F ? 0.7F : 1.15F);
         var13[var15 * 2] = var9 * var4 * var17 + var11 * var5 * var18;
         var13[var15 * 2 + 1] = var10 * var4 * var17 + var12 * var5 * var18;
      }

      a(var0, var1, var13, var14, var6, a(b(var7, 0.5F), 0.55F), a(var8, 0.8F), a(b(var8, 0.75F), 0.9F), 0.2F);
      var0.f_i += 0.5F;
      int var21 = a(b(var7, 0.85F), 0.75F);
      a(
         var0,
         var1,
         0.0F,
         0.0F,
         var9 * var4 * 0.97F + var11 * var5 * 0.2F,
         var10 * var4 * 0.97F + var12 * var5 * 0.2F,
         var6 + 0.02F,
         0.3F,
         0.1F,
         a(-1, 0.95F),
         a(-1, 0.7F)
      );
      a(
         var0,
         var1,
         0.0F,
         0.0F,
         var9 * var4 * 0.95F - var11 * var5 * 0.08F,
         var10 * var4 * 0.95F - var12 * var5 * 0.08F,
         var6 + 0.02F,
         0.12F,
         0.05F,
         var21,
         var21
      );
      a(
         var0,
         var1,
         0.0F,
         0.0F,
         var9 * var4 * 0.85F - var11 * var5 * 0.36F,
         var10 * var4 * 0.85F - var12 * var5 * 0.36F,
         var6 + 0.02F,
         0.12F,
         0.05F,
         var21,
         var21
      );

      for (int var22 = 1; var22 < 7; var22++) {
         float var23 = var22 / 7.4F;
         float var24 = (float)Math.acos(1.0F - 2.0F * var23);
         float var19 = 0.5F * b(var24) * (0.45F + 0.55F * var23);
         float var20 = (var22 & 1) == 0 ? 0.03F : -0.03F;
         a(
            var0,
            var1,
            var9 * var4 * var23 + var11 * var5 * var19 * 0.7F,
            var10 * var4 * var23 + var12 * var5 * var19 * 0.7F,
            var9 * var4 * (var23 + var20) - var11 * var5 * var19 * 1.15F,
            var10 * var4 * (var23 + var20) - var12 * var5 * var19 * 1.15F,
            var6 + 0.02F,
            0.13F,
            0.13F,
            var21,
            var21
         );
      }

      a(
         var0,
         var1,
         var9 * var4 * 0.8F + var11 * var5 * 0.24F,
         var10 * var4 * 0.8F + var12 * var5 * 0.24F,
         var9 * var4 * 0.9F + var11 * var5 * 0.2F,
         var10 * var4 * 0.9F + var12 * var5 * 0.2F,
         var6 + 0.04F,
         0.5F,
         0.4F,
         a(c(var8, 0.3F), 0.9F),
         a(c(var8, 0.3F), 0.9F)
      );
      var0.f_i -= 0.5F;
   }

   private static void f(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      float var4 = 0.05F * b(var3 * 13.0F);
      a(var0, var1, var2, 0.5F + var4, 15.5F, 7.0F, 0.0F, var2.f_a, a(var2.f_a, var2.f_b, 0.6F));
      a(var0, var1, var2, -0.42F - var4, 11.5F, 6.0F, 0.2F, var2.f_b, a(var2.f_b, var2.f_a, 0.6F));
      var0.c(var1 * 0.6F, 0.2F, 0.0F, 2.0F, a(var2, b(var2.f_a, 0.4F), 0.4F));

      for (int var5 = 0; var5 < 6; var5++) {
         float var6 = a(var3 * 0.45F + a(var5 + 4 + var1));
         float var7 = a(var5 + 8);
         var0.a(
            var1 * (4.0F + 10.0F * var7),
            (var5 % 2 == 0 ? 0.5F : -0.42F) * (4.0F + 10.0F * var7) - 5.0F * var6,
            0.3F,
            0.5F * (1.0F - var6 * 0.5F),
            a(var2, b(var5 % 2 == 0 ? var2.f_a : var2.f_b, 0.6F), 0.85F * f(var6))
         );
      }
   }

   private static void a(
      CombatB var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, CombatA.I_a var10, float var11
   ) {
      float var12 = c(var4);
      float var13 = b(var4);
      float var14 = -var13;
      float var15 = var12;
      float var16 = 0.0F;
      float var17 = 0.0F;
      float var18 = 0.0F;
      int var19 = 0;
      int var20 = 0;
      byte var21 = 12;

      for (int var22 = 0; var22 <= var21; var22++) {
         float var23 = (float)var22 / var21;
         float var24 = var8 * var5 * var23 * var23 + 0.05F * var5 * var23 * b(var11 * 4.0F - var23 * 5.0F + var9);
         float var25 = var2 + var12 * var5 * var23 + var14 * var24;
         float var26 = var3 + var13 * var5 * var23 + var15 * var24;
         float var27 = var6 * (var23 < 0.18F ? d(var23 / 0.18F) * 0.9F + 0.1F : (float)Math.pow(1.0F - (var23 - 0.18F) / 0.82F, 0.75));
         int var28 = CombatB.a(-1, b(var10.f_b, 0.3F), e(var23 * 2.2F));
         int var29 = CombatB.a(var10.f_b, var10.f_a, var23);
         float var30 = 0.9F * (1.0F - var23 * var23 * var23);
         int var31 = a(var28, var30);
         int var32 = a(var29, var30 * 0.75F);
         if (var22 > 0) {
            var0.a(
               var1 * var16,
               var17,
               var7,
               var1 * var25,
               var26,
               var7,
               var1 * (var25 + var14 * var27),
               var26 + var15 * var27,
               var7,
               var1 * (var16 + var14 * var18),
               var17 + var15 * var18,
               var7,
               var19,
               var31,
               var32,
               var20,
               (byte)1
            );
            var0.a(
               var1 * var16,
               var17,
               var7,
               var1 * var25,
               var26,
               var7,
               var1 * (var25 - var14 * var27),
               var26 - var15 * var27,
               var7,
               var1 * (var16 - var14 * var18),
               var17 - var15 * var18,
               var7,
               var19,
               var31,
               var32,
               var20,
               (byte)1
            );
         }

         var16 = var25;
         var17 = var26;
         var18 = var27;
         var19 = var31;
         var20 = var32;
      }

      var0.a(var1 * var16, var17, var7, 0.6F, a(var10, b(var10.f_a, 0.4F), 0.7F));
      var0.a(
         var1 * var2,
         var3,
         var7,
         var1 * (var2 + var12 * var5 * 0.55F + var14 * var8 * var5 * 0.3F),
         var3 + var13 * var5 * 0.55F + var15 * var8 * var5 * 0.3F,
         var7,
         var6 * 0.5F,
         a(var10, -1, 0.75F),
         a(var10, b(var10.f_b, 0.5F), 0.0F)
      );
   }

   private static void g(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      var0.b(0.86F);
      var0.f_m = true;

      for (int var4 = 0; var4 < 2; var4++) {
         int var5 = var4 == 0 ? 8 : 6;

         for (int var6 = 0; var6 < var5; var6++) {
            float var7 = (var6 + 0.4F) / var5;
            float var8 = -1.25F + 1.75F * (float)Math.pow(var7, 1.1) + 0.05F * b(var3 * 2.0F + var6 + var4);
            float var9 = (var4 == 0 ? 8.0F + 8.5F * var7 : 5.0F + 4.0F * var7) * (0.9F + 0.14F * b(var3 * 5.0F + var6 * 2.3F + var4));
            a(
               var0,
               var1,
               g(var7 * 0.95F),
               h(var7 * 0.95F),
               var8,
               var9,
               var4 == 0 ? 1.7F : 1.4F,
               -0.4F * var4 - 0.02F * var6,
               -0.1F + 0.2F * var7,
               var6 * 1.7F + var4 * 3.0F,
               var2,
               var3
            );
         }
      }

      var0.f_m = false;

      for (int var10 = 0; var10 < 7; var10++) {
         float var13 = var10 / 6.0F;
         a(var10, var1 * g(var13), h(var13) + 0.25F * b(var13 * 3.1415927F), -1.0F, 0.55F - 0.38F * var13);
      }

      b(var0, 7, 6, b(var2.f_b, 0.6F), var2.f_b, 0.6F, 1.0F, (byte)1);

      for (int var11 = 0; var11 < 6; var11++) {
         var0.a(f_ax[var11], f_ay[var11], f_az[var11], f_ax[var11 + 1], f_ay[var11 + 1], f_az[var11 + 1], 0.5F, a(var2, -1, 0.8F), a(var2, -1, 0.8F));
      }

      for (int var12 = 0; var12 < 9; var12++) {
         float var14 = a(var3 * 0.55F + a(var12 + 5 + var1));
         float var15 = a(var12 + 12);
         var0.a(
            var1 * (g(var15) + 4.0F * var15 + 0.8F * b(var3 * 2.0F + var12)),
            h(var15) - 6.0F + 12.0F * var15 + 6.0F * var14,
            0.3F,
            0.5F * (1.0F - var14),
            a(var2, CombatB.a(-1, var2.f_b, var14), 0.95F * (1.0F - var14))
         );
      }

      var0.c(var1 * 2.0F, 3.0F, 0.0F, 5.0F, a(var2, var2.f_b, 0.14F));
   }

   private static void h(CombatB var0, int var1, CombatA.I_a var2, float var3) {
      for (int var4 = 0; var4 < 5; var4++) {
         float var5 = 1.0F - 0.5F * var4;
         float var6 = 13.0F - 1.3F * var4 - 0.15F * var4 * var4;
         int var7 = a(var2.f_a, var2.f_b, var4 / 4.0F);
         var0.d();
         var0.c(0.0F, 1.0F, -0.15F * var4);
         var0.e(-var1 * 0.0F);
         float var8 = c(var5);
         float var9 = b(var5);
         float var10 = -var9;
         float var11 = var8;
         float[] var12 = new float[]{0.0F, 0.46F, 0.49F, 0.78F, 0.81F, 1.12F};

         for (int var13 = 0; var13 < 3; var13++) {
            float var14 = 0.25F * b(var3 * 3.0F - var13 * 1.1F + var4 * 0.6F) + 0.3F * var13;
            float var15 = 2.4F + var6 * var12[var13 * 2] + var14;
            float var16 = 2.4F + var6 * var12[var13 * 2 + 1] + var14;
            float var17 = (1.45F - 0.22F * var13) * (1.0F - 0.07F * var4);
            float var18 = var17 * 0.7F;
            float var19 = Math.min((var16 - var15) * 0.62F, var17 * (var13 == 2 ? 2.4F : 0.7F));
            float[] var20 = f_bk;
            var20[0] = var8 * var15;
            var20[1] = var9 * var15;
            var20[2] = var8 * (var15 + var18) + var10 * var17;
            var20[3] = var9 * (var15 + var18) + var11 * var17;
            var20[4] = var8 * (var16 - var19) + var10 * var17;
            var20[5] = var9 * (var16 - var19) + var11 * var17;
            var20[6] = var8 * var16;
            var20[7] = var9 * var16;
            var20[8] = var8 * (var16 - var19) - var10 * var17;
            var20[9] = var9 * (var16 - var19) - var11 * var17;
            var20[10] = var8 * (var15 + var18) - var10 * var17;
            var20[11] = var9 * (var15 + var18) - var11 * var17;
            a(var0, var1, var20, 6, 0.0F, a(b(var7, 0.5F), 0.55F), a(var7, 0.7F), a(b(var7, 0.75F), 0.95F), 0.26F);
            var0.a(
               var1 * var8 * (var15 + 0.3F),
               var9 * (var15 + 0.3F),
               0.0F,
               var1 * var8 * (var16 - 0.3F),
               var9 * (var16 - 0.3F),
               0.0F,
               0.34F,
               a(var2, -1, 0.8F),
               a(var2, -1, 0.8F)
            );
         }

         var0.a(var1 * var8 * (var6 + 3.2F), var9 * (var6 + 3.2F), 0.0F, 0.8F, a(var2, b(var7, 0.5F), 0.6F + 0.3F * b(var3 * 3.0F + var4)));
         a(var0, var2, var1 * var8 * 1.9F, var9 * 1.9F, 0.0F, 0.26F, b(var7, 0.5F));
         var0.e();
      }

      var0.d();
      var0.c(0.0F, 1.0F, 0.0F);

      for (int var21 = 0; var21 <= 10; var21++) {
         float var22 = 1.15F - 2.3F * var21 / 10.0F;
         a(var21, var1 * c(var22) * 1.9F, b(var22) * 1.9F, 0.0F, 0.16F);
      }

      var0.f_m = true;
      b(var0, 11, 5, b(var2.f_a, 0.6F), b(var2.f_b, 0.6F), 0.8F, 1.0F, (byte)1);
      var0.f_m = false;
      var0.e();
      b(var0, var2, var1 * 0.3F, 1.0F, 0.0F, 0.7F, var2.f_b);
   }

   public static void a(CombatB var0, int var1, int var2, CombatA.I_b var3, CombatA.I_a var4, float var5) {
      if (var1 != 0) {
         var0.d();
         var0.b(var5);
         float var6 = var3.f_f;
         a(var0, var4, var6);
         switch (var1) {
            case 1:
               t(var0, var4, var6);
               break;
            case 2:
               u(var0, var4, var6);
               break;
            case 3:
               v(var0, var4, var6);
               break;
            case 4:
               w(var0, var4, var6);
               break;
            case 5:
               x(var0, var4, var6);
               break;
            case 6:
               a(var0, var2, var6, var4);
               break;
            case 7:
               y(var0, var4, var6);
               break;
            case 8:
               z(var0, var4, var6);
               break;
            case 9:
               A(var0, var4, var6);
               break;
            case 10:
               B(var0, var4, var6);
         }

         var0.b();
         var0.f_m = false;
         var0.e();
      }
   }

   private static void t(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 0.3F, 0.0F);
      var0.f_m = true;
      a(var0, 0.0F, 0.0F, 6.0F, 32, a(b(var1.f_a, 0.6F), 0.42F), a(var1.f_a, 0.26F));
      a(var0, 0.0F, 6.0F, 10.5F, 32, a(var1.f_a, 0.26F), a(var1.f_a, 0.0F));

      for (int var3 = 0; var3 < 7; var3++) {
         float var4 = 6.2831855F * var3 / 7.0F + var2 * 0.35F;
         float var5 = 0.0F;
         float var6 = 0.0F;

         for (int var7 = 0; var7 <= 8; var7++) {
            float var8 = var7 / 8.0F;
            float var9 = var4 + var8 * 1.5F + 0.2F * b(var2 * 1.3F + var3);
            float var10 = 1.6F + 5.8F * var8;
            float var11 = c(var9) * var10;
            float var12 = b(var9) * var10;
            if (var7 > 0) {
               float var13 = 0.55F * b(var8 * 3.1415927F);
               a(var0, var5, var6, var11, var12, 0.03F, 0.42F * b(var8 * 3.1415927F) + 0.08F, a(b(var1.f_b, 0.7F), var13), a(b(var1.f_b, 0.7F), var13));
            }

            var5 = var11;
            var6 = var12;
         }
      }

      var0.f_m = false;

      for (int var14 = 0; var14 < 3; var14++) {
         float var16 = a(var2 * 0.35F + var14 / 3.0F);
         a(var0, var1, var16, 1.9F);
      }

      var0.d();
      var0.c(0.0F, 0.05F, 0.0F);
      a(var0, 8.4F, 0.13F, b(var1.f_a, 0.7F), 0.75F);
      var0.e();

      for (int var15 = 0; var15 < 8; var15++) {
         float var17 = var2 * 0.5F + a(var15 + 3);
         int var18 = (int)Math.floor(var17) * 17 + var15;
         float var19 = a(var17);
         float var20 = a(var18) * 6.2831855F;
         float var21 = 3.0F + 5.5F * a(var18 + 5);
         float var22 = 5.5F * (1.0F + a(var18 + 9)) * 4.0F * var19 * (1.0F - var19) * 0.5F;
         a(var0, c(var20) * var21, var22, b(var20) * var21, 0.34F + 0.2F * a(var18 + 2), -1, b(var1.f_a, 0.4F), 0.6F, 1.0F);
         var0.a(c(var20) * var21, var22, b(var20) * var21, 0.9F, a(var1, b(var1.f_b, 0.4F), 0.4F));
      }
   }

   private static void u(CombatB var0, CombatA.I_a var1, float var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         int var4 = var3 == 0 ? var1.f_a : (var3 == 1 ? var1.f_b : a(var1.f_a, var1.f_b, 0.5F));
         float var5 = var2 * 1.2F + 6.2831855F * var3 / 3.0F;
         float var6 = c(var5) * 9.6F;
         float var7 = 13.0F + 5.0F * b(var5 + var3 * 2.1F);
         float var8 = b(var5) * 9.6F;
         a(var0, var6, var7, var8, 1.9F, b(var4, 0.6F), var4, 0.5F, 1.0F);
         var0.f_m = true;
         a(var0, var6, var7 - 0.8F, var8, 0.0F, 1.0F, 0.0F, 1.6F, 0.6F, 4, 0.5F, a(b(var4, 0.6F), 0.9F), a(-1, 1.0F), (byte)1);
         var0.f_m = false;
         var0.c(var6, var7, var8, 2.6F, a(var1, var4, 0.42F));
         float var9 = var6;
         float var10 = var7;
         float var11 = var8;

         for (int var12 = 1; var12 <= 12; var12++) {
            float var13 = var5 - var12 * 0.09F;
            float var14 = c(var13) * 9.6F;
            float var15 = 13.0F + 5.0F * b(var13 + var3 * 2.1F);
            float var16 = b(var13) * 9.6F;
            float var17 = 0.75F * (1.0F - var12 / 12.0F);
            var0.a(var9, var10, var11, var14, var15, var16, 1.1F * (1.0F - var12 / 13.0F), a(var1, b(var4, 0.3F), var17 + 0.06F), a(var1, b(var4, 0.3F), var17));
            var9 = var14;
            var10 = var15;
            var11 = var16;
         }

         float var18 = var2 * 3.4F + var3 * 2.0F;
         a(var0, var1, var6 + c(var18) * 3.0F, var7 + 0.9F * b(var18 * 1.3F), var8 + b(var18) * 3.0F, 0.24F, -1);
      }
   }

   private static void v(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 14.0F, 0.0F);

      for (int var3 = 0; var3 < 2; var3++) {
         var0.d();
         var0.c(var2 * (var3 == 0 ? 0.7F : -0.55F));
         var0.e(var3 == 0 ? 0.42F : -0.42F);
         int var4 = var3 == 0 ? b(var1.f_a, 0.45F) : var1.f_b;
         int var5 = var3 == 0 ? var1.f_a : b(var1.f_b, 0.45F);
         a(var0, 10.6F, 0.38F, 6, var4, var5, 0.7F, 1.0F);
         a(var0, 9.7F, 0.08F, b(var5, 0.6F), 0.7F);

         for (int var6 = 0; var6 < 6; var6++) {
            float var7 = 6.2831855F * var6 / 6.0F + var2 * (var3 == 0 ? -0.9F : 0.9F);
            if (var6 % 2 == 0) {
               b(var0, var1, c(var7) * 10.6F, 0.0F, b(var7) * 10.6F, 0.75F, var3 == 0 ? var1.f_b : var1.f_a);
            } else {
               a(var0, var1, c(var7) * 10.6F, 0.0F, b(var7) * 10.6F, 0.36F, -1);
            }
         }

         var0.e();
      }

      var0.c(0.0F, 0.0F, 0.0F, 9.0F, a(var1, var1.f_a, 0.05F));
   }

   private static void w(CombatB var0, CombatA.I_a var1, float var2) {
      for (int var3 = 0; var3 < 11; var3++) {
         float var4 = var2 * 0.42F + var3 / 11.0F;
         int var5 = (int)Math.floor(var4) * 31 + var3;
         float var6 = a(var4);
         float var7 = a(var5) * 6.2831855F;
         float var8 = 8.0F + 2.8F * a(var5 + 7);
         float var9 = c(var7) * var8;
         float var10 = 4.0F + 25.0F * a(var5 + 13) + 2.0F * var6;
         float var11 = b(var7) * var8;
         float var12 = b(var6 * 3.1415927F);
         a(var0, var1, f_aK, var9, var10, var11, 1.9F * var12, var2 * 1.6F + var3, var3 % 2 == 0 ? b(var1.f_a, 0.4F) : b(var1.f_b, 0.4F));
         var0.b(var9, var10, var11, 2.6F * var12 * var12, a(var1, -1, 0.75F * var12));
      }

      for (int var13 = 0; var13 < 18; var13++) {
         float var14 = a(var2 * 0.16F + a(var13 + 40));
         float var15 = a(var13 + 50) * 6.2831855F + var2 * 0.2F;
         float var16 = 6.5F + 5.0F * a(var13 + 60);
         var0.a(
            c(var15) * var16,
            1.0F + 30.0F * var14,
            b(var15) * var16,
            0.36F + 0.3F * a(var13),
            a(var1, b(var13 % 2 == 0 ? var1.f_a : var1.f_b, 0.5F), 0.8F * f(var14))
         );
      }
   }

   private static void x(CombatB var0, CombatA.I_a var1, float var2) {
      var0.f_m = true;
      a(var0, 0.25F, 5.4F, 7.6F, 28, a(var1.f_b, 0.0F), a(b(var1.f_b, 0.4F), 0.5F));
      a(var0, 0.25F, 7.6F, 9.6F, 28, a(b(var1.f_b, 0.4F), 0.5F), a(var1.f_a, 0.0F));
      var0.f_m = false;

      for (int var3 = 0; var3 < 14; var3++) {
         float var4 = 6.2831855F * var3 / 14.0F + 0.2F * b(var3 * 3.0F);
         float var5 = 0.5F + 0.5F * b(var2 * (3.0F + 2.0F * a(var3)) + var3 * 2.1F);
         float var6 = (5.0F + 4.5F * a(var3 + 4)) * (0.7F + 0.3F * var5);
         float var7 = 7.6F + 0.6F * b(var3 * 1.7F);
         float var8 = 1.25F + 0.5F * a(var3 + 9);

         for (int var9 = 0; var9 < 2; var9++) {
            for (int var10 = 0; var10 < 8; var10++) {
               float var11 = var10 / 7.0F;
               float var12 = var11 * var11 * (0.9F * b(var2 * 3.4F + var3 * 1.3F - var11 * 2.0F) + 0.4F * b(var2 * 5.3F + var3));
               float var13 = var8
                  * (float)Math.pow(Math.max(0.0F, b(3.1415927F * Math.min(1.0F, 0.12F + 0.88F * var11))), 0.8)
                  * (1.0F - 0.35F * var11)
                  * (var9 == 0 ? 1.0F : 0.45F);
               a(
                  var10,
                  c(var4) * (var7 - 0.9F * var11) - b(var4) * var12,
                  0.3F + var6 * var11 * (var9 == 0 ? 1.0F : 0.7F),
                  b(var4) * (var7 - 0.9F * var11) + c(var4) * var12,
                  Math.max(0.03F, var13)
               );
            }

            if (var9 == 0) {
               b(var0, 8, 7, b(var1.f_b, 0.35F), var1.f_a, 0.7F, 1.0F, (byte)1);
            } else {
               b(var0, 8, 5, a(var1, -1, 0.6F), a(var1, b(var1.f_b, 0.3F), 0.2F), 0.5F, 0.5F, (byte)2);
            }
         }
      }

      for (int var14 = 0; var14 < 12; var14++) {
         float var15 = a(var2 * 0.5F + a(var14 + 30));
         float var16 = a(var14 + 33) * 6.2831855F;
         float var17 = 7.0F + 1.5F * a(var14 + 35);
         var0.a(
            c(var16) * var17 + 0.6F * b(var2 * 2.0F + var14),
            3.0F + 13.0F * var15,
            b(var16) * var17 + 0.6F * c(var2 * 1.7F + var14),
            0.45F * (1.0F - var15 * 0.7F),
            a(var1, CombatB.a(-1, var1.f_b, var15), 0.95F * (1.0F - var15))
         );
      }
   }

   public static void a(CombatB var0, int var1, CombatA.I_a var2, float var3, int var4, float var5) {
      if (!(var5 <= 0.02F)) {
         switch (var1) {
            case 0:
               var0.d();
               var0.c(var3 * 0.6F + var4);
               var0.d(0.5F + var3 * 0.3F + var4);

               for (int var10 = 0; var10 < 6; var10++) {
                  float var7 = 6.2831855F * var10 / 6.0F;
                  a(var0, 0.0F, 0.0F, 0.0F, c(var7), b(var7), 0.0F, 1.5F * var5, 0.2F * var5, 4, 0.7F, a(b(var2.f_a, 0.8F), 0.9F), a(-1, 1.0F), (byte)1);
               }

               var0.e();
               var0.a(0.0F, 0.0F, 0.0F, 1.5F * var5, a(var2, -1, 0.35F));
               break;
            case 1:
            case 2:
               var0.d();
               var0.c(var3 * 0.9F + var4);
               var0.d(0.9F + 0.7F * b(var3 * 1.3F + var4 * 2.0F));
               if (var1 == 1) {
                  var0.b(1.2F * var5);
                  int var9 = var4 % 2 == 0 ? -415532 : -274456;
                  a(var0, 1, f_aZ, 8, 0.0F, a(b(var9, 0.6F), 0.9F), a(var9, 0.85F), a(-1, 0.85F), 0.1F);
               } else {
                  var0.c(0.0F, -1.1F * var5, 0.0F);
                  a(var0, 0.95F * var5, var4 % 3 == 0 ? -2336226 : (var4 % 3 == 1 ? -1006292 : -4703717), -5968);
               }

               var0.e();
               break;
            case 3:
               float var8 = (0.8F + 0.7F * a(var4 + 8)) * var5;
               a(var0, 0.0F, 0.0F, 0.0F, var8, -1, b(var2.f_a, 0.5F), 0.16F, 1.0F);
               var0.a(-var8 * 0.4F, var8 * 0.45F, var8 * 0.5F, var8 * 0.45F, a(var2, -1, 0.8F));
               break;
            case 4:
               float var6 = 0.5F + 0.5F * b(var3 * 3.0F + var4 * 1.7F);
               var0.a(0.0F, 0.0F, 0.0F, (0.7F + 1.7F * var6) * var5, a(var2, -8090, 0.3F + 0.6F * var6));
               var0.a(0.0F, 0.0F, 0.0F, 0.4F * var5, a(var2, -1072, 0.9F));
               break;
            case 5:
            default:
               a(var0, var2, f_aK, 0.0F, 0.0F, 0.0F, 1.5F * var5, var3 * 1.2F + var4, var4 % 2 == 0 ? b(var2.f_a, 0.4F) : b(var2.f_b, 0.4F));
               break;
            case 6:
               var0.f_m = true;
               a(
                  var0,
                  0.0F,
                  -0.6F * var5,
                  0.0F,
                  0.3F * b(var3 * 2.0F + var4),
                  1.0F,
                  0.3F * c(var3 * 2.0F + var4),
                  1.3F * var5,
                  0.32F * var5,
                  4,
                  0.4F,
                  a(-26051, 0.9F),
                  a(-5712, 1.0F),
                  (byte)1
               );
               var0.f_m = false;
               var0.a(0.0F, 0.0F, 0.0F, 1.4F * var5, a(var2, -34262, 0.5F));
               break;
            case 7:
               a(var0, 0.0F, -1.4F * var5, 0.0F, 0.0F, 1.0F, 0.0F, 3.0F * var5, 0.2F * var5, 4, 0.15F, a(b(var2.f_a, 0.6F), 0.9F), a(-1, 0.2F), (byte)1);
         }
      }
   }

   private static void a(CombatB var0, int var1, float var2, CombatA.I_a var3) {
      boolean var4 = var1 == 3 || var1 == 6 || var1 == 4;

      for (int var5 = 0; var5 < 16; var5++) {
         float var6 = var2 * (var1 == 7 ? 0.9F : 0.16F + 0.06F * a(var5)) + a(var5 + 3);
         int var7 = (int)Math.floor(var6) * 37 + var5;
         float var8 = a(var6);
         float var9 = 6.2831855F * (var5 / 16.0F + 0.1F * a(var7)) + (var1 == 7 ? 0.0F : 0.5F * b(var2 * 0.5F + var5));
         float var10 = 7.5F + 4.2F * a(var7 + 5);
         float var11 = c(var9) * var10;
         float var12 = b(var9) * var10;
         float var13 = var4 ? 1.0F + 30.0F * var8 : 32.0F - 31.0F * var8;
         float var14 = Math.min(1.0F, 6.0F * Math.min(var8, 1.0F - var8));
         var0.d();
         var0.c(var11, var13, var12);
         a(var0, var1, var3, var2, var5, var14);
         var0.e();
         if (var1 == 7 && var8 > 0.9F) {
            float var15 = (var8 - 0.9F) / 0.1F;
            var0.d();
            var0.c(var11, 0.3F, var12);
            a(var0, 0.4F + 1.6F * var15, 0.07F, -1, 0.8F * (1.0F - var15));
            var0.e();
         }
      }

      var0.f_m = true;
      a(var0, 0.25F, 7.0F, 9.5F, 28, a(var3.f_a, 0.0F), a(b(var3.f_a, 0.5F), 0.2F));
      a(var0, 0.25F, 9.5F, 12.0F, 28, a(b(var3.f_a, 0.5F), 0.2F), a(var3.f_a, 0.0F));
      var0.f_m = false;
   }

   private static void y(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 13.5F, 0.0F);
      var0.c(var2 * 0.25F);
      var0.d(0.42F);
      var0.c(var2 * 0.2F);
      var0.f_m = true;

      for (int var3 = 0; var3 < 2; var3++) {
         float var4 = 0.0F;
         float var5 = 0.0F;
         float var6 = 0.0F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 <= 26; var8++) {
            float var9 = var8 / 26.0F;
            float var10 = var3 * 3.1415927F + var9 * 4.4F;
            float var11 = 6.4F + 6.2F * var9;
            float var12 = c(var10) * var11;
            float var13 = b(var10) * var11;
            float var14 = 1.9F * (1.0F - 0.6F * var9);
            float var15 = 0.75F * (1.0F - var9);
            if (var8 > 0) {
               float var16 = c(var10);
               float var17 = b(var10);
               int var18 = a(CombatB.a(var1.f_a, var1.f_b, var9), var7);
               int var19 = a(CombatB.a(var1.f_a, var1.f_b, var9), var15);
               var0.a(
                  var4 - var16 * var6,
                  0.0F,
                  var5 - var17 * var6,
                  var4,
                  0.0F,
                  var5,
                  var12,
                  0.0F,
                  var13,
                  var12 - var16 * var14,
                  0.0F,
                  var13 - var17 * var14,
                  var18 & 16777215,
                  var18,
                  var19,
                  var19 & 16777215,
                  (byte)1
               );
               var0.a(
                  var4,
                  0.0F,
                  var5,
                  var4 + var16 * var6,
                  0.0F,
                  var5 + var17 * var6,
                  var12 + var16 * var14,
                  0.0F,
                  var13 + var17 * var14,
                  var12,
                  0.0F,
                  var13,
                  var18,
                  var18 & 16777215,
                  var19 & 16777215,
                  var19,
                  (byte)1
               );
            }

            var4 = var12;
            var5 = var13;
            var6 = var14;
            var7 = var15;
         }
      }

      var0.f_m = false;

      for (int var20 = 0; var20 < 2; var20++) {
         for (int var21 = 0; var21 < 22; var21++) {
            float var22 = (var21 + a(var21 + var20 * 50)) / 22.0F;
            float var23 = var20 * 3.1415927F + var22 * 4.4F + (a(var21 * 3 + var20) - 0.5F) * 0.3F;
            float var24 = 6.4F + 6.2F * var22 + (a(var21 * 7 + var20) - 0.5F) * 1.4F;
            float var25 = 0.5F + 0.5F * b(var2 * (2.0F + a(var21)) + var21 * 2.1F);
            int var26 = var21 % 4 == 0 ? -1 : b(CombatB.a(var1.f_a, var1.f_b, var22), 0.4F);
            float var27 = (a(var21 * 11 + var20) - 0.5F) * 0.9F;
            if (var21 % 5 == 0) {
               var0.b(c(var23) * var24, var27, b(var23) * var24, 0.8F + 0.9F * var25, a(var1, var26, 0.9F));
            } else {
               var0.a(
                  c(var23) * var24, var27, b(var23) * var24, (0.3F + 0.4F * a(var21 + 9)) * (0.7F + 0.3F * var25), a(var1, var26, 0.9F * (1.0F - 0.5F * var22))
               );
            }
         }
      }

      a(var0, 6.2F, 0.12F, b(var1.f_a, 0.7F), 0.8F);
      a(var0, 5.6F, 0.05F, b(var1.f_b, 0.7F), 0.5F);
   }

   private static void a(CombatB var0, int var1, float var2, int var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         int[] var5 = f_bl[(int)(a(var1 * 13 + var4 * 7) * f_bl.length) % f_bl.length];
         float var6 = (var5[0] % 3 - 1) * 0.42F * var2;
         float var7 = (var5[0] / 3 - 1) * 0.5F * var2;
         float var8 = (var5[1] % 3 - 1) * 0.42F * var2;
         float var9 = (var5[1] / 3 - 1) * 0.5F * var2;
         a(var0, var6, var7, var8, var9, 0.0F, 0.13F * var2, var3, var3);
      }
   }

   private static void z(CombatB var0, CombatA.I_a var1, float var2) {
      var0.c(0.0F, 0.3F, 0.0F);
      int var3 = b(var1.f_a, 0.5F);
      int var4 = b(var1.f_b, 0.5F);
      float var5 = 0.75F + 0.25F * b(var2 * 2.0F);
      var0.f_m = true;
      a(var0, 0.0F, 0.0F, 11.2F, 36, a(var1.f_a, 0.14F), a(var1.f_a, 0.05F));
      a(var0, 0.02F, 10.8F, 11.25F, 48, a(var3, 0.9F), a(var3, 0.9F));
      a(var0, 0.02F, 8.75F, 8.95F, 48, a(var4, 0.85F), a(var4, 0.85F));
      a(var0, 0.02F, 4.3F, 4.5F, 32, a(var3, 0.85F), a(var3, 0.85F));
      a(var0, 0.02F, 11.6F, 11.7F, 48, a(var4, 0.6F), a(var4, 0.6F));
      var0.f_m = false;
      var0.d();
      var0.c(-var2 * 0.3F);

      for (int var6 = 0; var6 < 14; var6++) {
         float var7 = 6.2831855F * var6 / 14.0F;
         var0.d();
         var0.c(c(var7) * 9.88F, 0.03F, b(var7) * 9.88F);
         a(var0, var7);
         a(var0, var6 + 1, 1.25F, a(-1, 0.6F + 0.35F * b(var2 * 1.5F + var6)));
         var0.e();
      }

      var0.e();
      var0.d();
      var0.c(var2 * 0.2F);

      for (int var13 = 0; var13 < 6; var13++) {
         float var16 = 6.2831855F * var13 / 6.0F;
         float var8 = 6.2831855F * (var13 + 2) / 6.0F;
         a(var0, c(var16) * 8.6F, b(var16) * 8.6F, c(var8) * 8.6F, b(var8) * 8.6F, 0.04F, 0.24F, a(var3, 0.9F), a(var4, 0.9F));
         float var9 = var16 + 0.5235988F;
         var0.d();
         var0.c(c(var9) * 6.4F, 0.03F, b(var9) * 6.4F);
         a(var0, var9);
         a(var0, var13 + 40, 1.0F, a(var4, 0.85F));
         var0.e();
         float var10 = c(var16) * 8.6F;
         float var11 = b(var16) * 8.6F;
         float var12 = 6.0F + 3.0F * b(var2 * 1.7F + var13 * 1.1F);
         var0.a(var10, 0.0F, var11, var10, var12, var11, 0.9F, a(var1, var13 % 2 == 0 ? var3 : var4, 0.6F * var5), a(var1, var1.f_a, 0.0F));
         var0.a(var10, 0.2F, var11, 1.1F, a(var1, -1, 0.55F * var5));
      }

      var0.e();
      var0.d();
      var0.c(-var2 * 0.5F);

      for (int var14 = 0; var14 < 3; var14++) {
         float var17 = 6.2831855F * var14 / 3.0F;
         float var19 = 6.2831855F * (var14 + 1) / 3.0F;
         a(var0, c(var17) * 4.3F, b(var17) * 4.3F, c(var19) * 4.3F, b(var19) * 4.3F, 0.04F, 0.18F, a(-1, 0.8F), a(-1, 0.8F));
      }

      var0.e();

      for (int var15 = 0; var15 < 5; var15++) {
         float var18 = var2 * 0.22F + var15 / 5.0F;
         int var20 = (int)Math.floor(var18) * 7 + var15;
         float var21 = a(var18);
         float var22 = a(var20) * 6.2831855F;
         float var23 = 5.0F + 5.0F * a(var20 + 3);
         var0.d();
         var0.c(c(var22) * var23, 1.0F + 20.0F * var21, b(var22) * var23);
         a(var0, var22);
         var0.d(-1.5707964F);
         a(var0, var20, 1.5F, a(var15 % 2 == 0 ? var3 : var4, 0.9F * f(var21)));
         var0.e();
      }

      var0.c(0.0F, 0.5F, 0.0F, 6.0F, a(var1, var1.f_a, 0.1F * var5));
   }

   private static float e(int var0, float var1) {
      float var2 = (float)Math.pow(0.5F + 0.5F * b(var1 * 7.3F), 3.0);
      float var3 = 0.5F + 0.5F * b(var1 * (3.1F + 2.7F * a(var0)) + var0 * 1.7F);
      float var4 = 0.5F + 0.5F * b(var1 * 1.3F + var0 * 0.55F);
      return e(0.12F + 0.55F * var3 * var4 + 0.4F * var2 * a(var0 + 9));
   }

   private static void A(CombatB var0, CombatA.I_a var1, float var2) {
      byte var3 = 20;
      var0.f_m = true;
      a(var0, 0.25F, 7.3F, 7.45F, 40, a(b(var1.f_a, 0.6F), 0.8F), a(b(var1.f_a, 0.6F), 0.8F));
      a(var0, 0.25F, 9.75F, 9.9F, 40, a(b(var1.f_b, 0.6F), 0.8F), a(b(var1.f_b, 0.6F), 0.8F));
      var0.f_m = false;

      for (int var4 = 0; var4 < var3; var4++) {
         float var5 = 6.2831855F * var4 / var3;
         float var6 = e(var4, var2);
         float var7 = 1.0F + 11.0F * var6;
         float var8 = 1.0F + 11.0F * Math.max(var6, Math.max(e(var4, var2 - 0.12F), e(var4, var2 - 0.24F))) + 0.45F;
         int var9 = a(var1.f_a, var1.f_b, 0.5F + 0.5F * b(var5 + var2 * 0.6F));
         var0.d();
         var0.c(c(var5) * 8.6F, 0.3F, b(var5) * 8.6F);
         a(var0, var5);
         int var10 = Math.max(1, (int)Math.ceil(var7 / 1.15F));

         for (int var11 = 0; var11 < var10; var11++) {
            float var12 = var11 * 1.15F;
            float var13 = Math.min(var7, var12 + 0.95F);
            float var14 = var11 / 10.0F;
            int var15 = a(var9, -1, 0.15F + 0.6F * var14);
            b(var0, -0.85F, var12, -0.5F, 0.85F, var13, 0.5F, a(var15, 0.7F), a(b(var15, 0.4F), 0.85F));
         }

         var0.f_m = true;
         b(var0, -0.85F, var8, -0.5F, 0.85F, var8 + 0.14F, 0.5F, a(b(var9, 0.7F), 0.75F), a(b(var9, 0.7F), 0.8F));
         var0.f_m = false;
         var0.e();
         if (var6 > 0.7F) {
            var0.a(c(var5) * 8.6F, 0.3F + var7, b(var5) * 8.6F, 1.6F * (var6 - 0.5F), a(var1, b(var9, 0.5F), 0.7F));
         }
      }

      for (int var16 = 0; var16 < 4; var16++) {
         float var17 = var2 * 0.28F + var16 / 4.0F;
         int var18 = (int)Math.floor(var17) * 5 + var16;
         float var19 = a(var17);
         float var20 = a(var18) * 6.2831855F;
         float var21 = 6.0F + 5.0F * a(var18 + 2);
         int var22 = var16 % 2 == 0 ? b(var1.f_a, 0.4F) : b(var1.f_b, 0.4F);
         var0.d();
         var0.c(c(var20) * var21 + 0.8F * b(var2 * 2.0F + var16), 9.0F + 20.0F * var19, b(var20) * var21);
         var0.c(var2 * 0.8F + var16);
         var0.e(0.2F * b(var2 * 2.4F + var16));
         var0.b(f(var19) + 0.001F);
         var0.f_m = true;
         a(var0, 0.0F, 0.0F, 0.0F, 0.75F, 0.55F, 0.5F, 0.0F, 1.0F, 10, 6, b(var22, 0.5F), var22, 0.85F, 1.0F, (byte)1);
         var0.f_m = false;
         a(var0, 1, 0.62F, 0.1F, 0.62F, 3.0F, 0.0F, 0.2F, 0.2F, a(var22, 0.95F), a(b(var22, 0.5F), 0.95F));
         a(var0, 1, 0.62F, 3.0F, 1.7F, 2.2F, 0.0F, 0.5F, 0.12F, a(b(var22, 0.5F), 0.95F), a(var22, 0.8F));
         var0.e();
         var0.a(c(var20) * var21 + 0.8F * b(var2 * 2.0F + var16), 9.0F + 20.0F * var19, b(var20) * var21, 1.8F * f(var19), a(var1, var22, 0.3F));
      }
   }

   private static void B(CombatB var0, CombatA.I_a var1, float var2) {
      for (int var3 = 0; var3 < 6; var3++) {
         float var4 = var3 % 2 == 0 ? 1.0F : -1.0F;
         float var5 = var4 * var2 * (0.9F + 0.2F * a(var3)) + 6.2831855F * var3 / 6.0F;
         float var6 = 8.5F + 2.6F * a(var3 + 3) + 0.8F * b(var2 * 1.3F + var3);
         float var7 = 9.0F + 4.2F * var3 + 1.6F * b(var2 * 2.1F + var3 * 1.9F);
         float var8 = b(var2 * 13.0F + var3 * 2.0F);
         int var9 = c(var1.f_a, 0.35F);
         var0.d();
         var0.c(c(var5) * var6, var7, b(var5) * var6);
         var0.c(-var5 + (var4 > 0.0F ? 0.0F : 3.1415927F));
         var0.d(0.25F * b(var2 * 2.1F + var3 * 1.9F + 1.5F));
         var0.b(1.15F + 0.25F * a(var3 + 8));
         var0.f_m = true;
         a(var0, 0.0F, 0.0F, -0.9F, 0.0F, 0.0F, 1.0F, 2.0F, 0.5F, 5, 0.6F, a(var9, 0.9F), a(b(var1.f_a, 0.3F), 0.95F), (byte)1);
         a(var0, -0.3F, 0.3F, 0.7F, -0.25F, 1.0F, 0.2F, 0.7F, 0.16F, 3, 0.3F, a(var9, 0.9F), a(b(var1.f_a, 0.5F), 0.9F), (byte)1);
         a(var0, 0.3F, 0.3F, 0.7F, 0.25F, 1.0F, 0.2F, 0.7F, 0.16F, 3, 0.3F, a(var9, 0.9F), a(b(var1.f_a, 0.5F), 0.9F), (byte)1);
         var0.f_m = false;

         for (int var10 = -1; var10 <= 1; var10 += 2) {
            var0.d();
            var0.e(-var10 * (0.15F + 0.75F * var8));
            var0.d(1.5707964F);
            a(var0, var10, f_bm, 8, 0.0F, a(c(var1.f_a, 0.2F), 0.8F), a(var1.f_a, 0.75F), a(b(var1.f_a, 0.6F), 0.9F), 0.16F);
            a(var0, var10, 0.0F, 0.0F, 3.4F, 0.8F, 0.02F, 0.2F, 0.06F, a(b(var1.f_a, 0.7F), 0.9F), a(b(var1.f_a, 0.7F), 0.6F));
            a(var0, var10, 0.2F, 0.0F, 2.2F, 0.3F, 0.02F, 0.12F, 0.04F, a(b(var1.f_a, 0.7F), 0.8F), a(b(var1.f_a, 0.7F), 0.5F));
            a(var0, var10, 0.2F, 0.0F, 1.5F, -0.25F, 0.02F, 0.12F, 0.04F, a(b(var1.f_a, 0.7F), 0.8F), a(b(var1.f_a, 0.7F), 0.5F));
            var0.e();
         }

         var0.a(-0.2F, 0.12F, 1.0F, 0.3F, a(var1, b(var1.f_b, 0.2F), 1.0F));
         var0.a(0.2F, 0.12F, 1.0F, 0.3F, a(var1, b(var1.f_b, 0.2F), 1.0F));
         var0.e();
      }

      var0.f_m = true;
      a(var0, 0.25F, 5.5F, 8.5F, 28, a(var1.f_a, 0.0F), a(b(var1.f_a, 0.3F), 0.24F));
      a(var0, 0.25F, 8.5F, 12.0F, 28, a(b(var1.f_a, 0.3F), 0.24F), a(var1.f_a, 0.0F));
      var0.f_m = false;
   }

   public static void a(CombatB var0, int var1, CombatA.I_b var2, CombatA.I_a var3) {
      float var4 = var2.f_f;
      a(var0, var3, var4);
      switch (var1) {
         case 1:
            for (int var13 = 0; var13 < 16; var13++) {
               float var17 = a(var4 * 0.8F + var13 / 16.0F);
               a(
                  var0,
                  (a(var13) - 0.5F) * 6.0F,
                  1.5F + a(var13 + 5) * 7.0F + var17 * 4.0F,
                  -2.0F - var17 * 20.0F,
                  1.5F,
                  var17,
                  var13,
                  var4,
                  var3,
                  var13 % 2 == 0 ? b(var3.f_a, 0.3F) : b(var3.f_b, 0.3F)
               );
            }
            break;
         case 2:
            byte var12 = 22;

            for (int var16 = 0; var16 <= var12; var16++) {
               float var19 = (float)var16 / var12;
               f_bn[var16] = b(var19 * 5.0F - var4 * 4.0F) * 2.0F * var19;
               f_bo[var16] = 13.0F + b(var19 * 4.0F - var4 * 3.0F) * 1.5F * var19;
               f_bp[var16] = -2.5F - var19 * 22.0F;
            }

            a(var0, f_bn, f_bo, f_bp, var12 + 1, 2.6F, var4, var3, false);
            break;
         case 3:
         case 4:
            float var11 = a(var4 * 0.45F) * 9.0F;

            for (int var15 = 0; var15 < 6; var15++) {
               float var18 = var15 * 4.5F + var11;
               float var20 = Math.max(0.0F, 1.0F - var18 / 24.0F);
               float var9 = var15 % 2 == 0 ? 2.0F : -2.0F;
               if (var1 == 3) {
                  a(var0, var9, 0.15F, -1.0F - var18, var3, var20, var15 % 2 == 0);
               } else {
                  var0.d();
                  var0.c(var9 * 0.7F, 0.15F, -1.0F - var18);
                  a(var0, var3, 1.0F - var20, 1.0F);
                  var0.e();
               }
            }
            break;
         case 5:
            for (int var10 = 0; var10 < 12; var10++) {
               float var14 = a(var4 * 0.5F + var10 / 12.0F);
               var0.d();
               var0.c((a(var10) - 0.5F) * 7.0F, 3.0F + a(var10 + 5) * 12.0F - var14 * 6.0F * a(var10 + 9), -2.0F - var14 * 22.0F);
               b(var0, f_aa, var3, var14, var10, var4);
               var0.e();
            }
            break;
         case 6:
         case 7:
            float var5 = a(var4 * 0.45F) * 4.0F;

            for (int var6 = 0; var6 < 7; var6++) {
               float var7 = var6 * 4.0F + var5;
               float var8 = e(var7 / 26.0F);
               var0.d();
               var0.c((a(var6 + (int)Math.floor(var4 * 0.45F) * 0) - 0.5F) * 3.0F * (var6 % 2 == 0 ? 1.0F : -1.0F), 0.15F, -1.0F - var7);
               if (var1 == 6) {
                  a(var0, var3, var8, var6, var4);
               } else {
                  a(var0, var3, var8, var6);
               }

               var0.e();
            }
      }

      var0.b();
      var0.f_m = false;
   }

   public static void a(CombatB var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7, CombatA.I_a var8, int var9) {
      float var10 = var4 * (1.0F - var5) * ((var6 & 1) == 0 ? 1.15F : 0.75F);
      a(var0, var8, f_aK, var1, var2, var3, var10, var7 * 2.0F + var6, var9);
      if ((var6 & 3) == 0) {
         var0.b(var1, var2, var3, var10 * 1.6F * (0.5F + 0.5F * b(var7 * 6.0F + var6)), a(var8, -1, 0.8F * (1.0F - var5)));
      }
   }

   public static void a(CombatB var0, float[] var1, float[] var2, float[] var3, int var4, float var5, float var6, CombatA.I_a var7, boolean var8) {
      a(var1, var2, var3, 0, var4, var8);
      boolean var9 = var0.f_m;
      var0.f_m = true;

      for (int var10 = 1; var10 < var4; var10++) {
         System.arraycopy(f_bq, 0, f_br, 0, 3);
         a(var1, var2, var3, var10, var4, var8);
         float var11 = (float)(var10 - 1) / (var4 - 1);
         float var12 = (float)var10 / (var4 - 1);
         float var13 = var5 * (1.0F - var11 * 0.75F);
         float var14 = var5 * (1.0F - var12 * 0.75F);
         float var15 = 0.62F * (1.0F - var11 * var11);
         float var16 = 0.62F * (1.0F - var12 * var12);
         int var17 = a(b(var7.f_a, 0.25F), var15);
         int var18 = a(b(var7.f_a, 0.25F), var16);
         int var19 = a(b(var7.f_b, 0.25F), var15);
         int var20 = a(b(var7.f_b, 0.25F), var16);
         int var21 = a(-1, var15 * 1.5F);
         int var22 = a(-1, var16 * 1.5F);
         float var23 = var1[var10 - 1];
         float var24 = var2[var10 - 1];
         float var25 = var3[var10 - 1];
         float var26 = var1[var10];
         float var27 = var2[var10];
         float var28 = var3[var10];
         float var29 = f_br[0] * var13;
         float var30 = f_br[1] * var13;
         float var31 = f_br[2] * var13;
         float var32 = f_bq[0] * var14;
         float var33 = f_bq[1] * var14;
         float var34 = f_bq[2] * var14;
         var0.a(
            var23,
            var24,
            var25,
            var23 + var29,
            var24 + var30,
            var25 + var31,
            var26 + var32,
            var27 + var33,
            var28 + var34,
            var26,
            var27,
            var28,
            var17,
            var17,
            var18,
            var18,
            (byte)1
         );
         var0.a(
            var23 - var29,
            var24 - var30,
            var25 - var31,
            var23,
            var24,
            var25,
            var26,
            var27,
            var28,
            var26 - var32,
            var27 - var33,
            var28 - var34,
            var19,
            var19,
            var20,
            var20,
            (byte)1
         );

         for (int var35 = -1; var35 <= 1; var35++) {
            float var36 = var35 * 0.93F;
            float var37 = var35 * 0.93F;
            float var38 = var35 == 0 ? 0.05F : 0.07F;
            var0.a(
               var23 + var29 * (var36 - var38),
               var24 + var30 * (var36 - var38),
               var25 + var31 * (var36 - var38),
               var23 + var29 * (var36 + var38),
               var24 + var30 * (var36 + var38),
               var25 + var31 * (var36 + var38),
               var26 + var32 * (var37 + var38),
               var27 + var33 * (var37 + var38),
               var28 + var34 * (var37 + var38),
               var26 + var32 * (var37 - var38),
               var27 + var33 * (var37 - var38),
               var28 + var34 * (var37 - var38),
               var21,
               var21,
               var22,
               var22,
               (byte)1
            );
         }

         if (var10 % 3 == 0) {
            float var39 = 0.5F + 0.5F * b(var6 * 5.0F + var10);
            var0.a(
               var26 + var32 * (var10 % 2 == 0 ? 0.6F : -0.6F),
               var27 + var33 * (var10 % 2 == 0 ? 0.6F : -0.6F),
               var28 + var34 * (var10 % 2 == 0 ? 0.6F : -0.6F),
               var5 * 0.2F * var39,
               a(var7, -1, 0.8F * (1.0F - var12))
            );
         }
      }

      var0.f_m = var9;
   }

   private static void a(float[] var0, float[] var1, float[] var2, int var3, int var4, boolean var5) {
      if (!var5) {
         f_bq[0] = 0.0F;
         f_bq[1] = 1.0F;
         f_bq[2] = 0.0F;
      } else {
         int var6 = Math.max(0, var3 - 1);
         int var7 = Math.min(var4 - 1, var3 + 1);
         float var8 = var0[var7] - var0[var6];
         float var9 = var1[var7] - var1[var6];
         float var10 = var2[var7] - var2[var6];
         float var11 = var9 * var2[var3] - var10 * var1[var3];
         float var12 = var10 * var0[var3] - var8 * var2[var3];
         float var13 = var8 * var1[var3] - var9 * var0[var3];
         float var14 = d(var11 * var11 + var12 * var12 + var13 * var13);
         if (var14 > 1.0E-4F) {
            float var15 = var3 > 0 && var11 * f_bq[0] + var12 * f_bq[1] + var13 * f_bq[2] < 0.0F ? -1.0F / var14 : 1.0F / var14;
            f_bq[0] = var11 * var15;
            f_bq[1] = var12 * var15;
            f_bq[2] = var13 * var15;
         }
      }
   }

   public static void a(CombatB var0, CombatA.I_a var1, float var2, float var3) {
      float var4 = 1.0F - (1.0F - var2) * (1.0F - var2);
      float var5 = (1.0F + 5.0F * var4) * var3;
      float var6 = (1.3F - 0.6F * var2) * Math.min(1.4F, var3);
      float var7 = 1.0F - var2;
      int var8 = CombatB.a(b(var1.f_b, 0.45F), var1.f_a, var2);
      boolean var9 = var0.f_m;
      var0.f_m = true;
      a(var0, 0.0F, Math.max(0.0F, var5 - var6), var5 - var6 * 0.2F, 28, a(var8, 0.0F), a(var8, 0.5F * var7));
      a(var0, 0.0F, var5 - var6 * 0.2F, var5, 28, a(-1, 0.9F * var7), a(b(var8, 0.5F), 0.7F * var7));
      a(var0, 0.0F, var5, var5 + var6 * 0.25F, 28, a(b(var8, 0.5F), 0.7F * var7), a(var8, 0.0F));
      var0.f_m = var9;
   }

   public static void a(CombatB var0, float var1, float var2, float var3, CombatA.I_a var4, float var5, boolean var6) {
      var5 = e(var5);
      int var7 = var6 ? b(var4.f_a, 0.3F) : b(var4.f_b, 0.3F);
      var0.d();
      var0.c(var1, var2, var3);
      var0.d(1.5707964F);
      boolean var8 = var0.f_m;
      var0.f_m = true;
      a(var0, 1, f_bs, 9, 0.0F, a(b(var7, 0.5F), 0.8F * var5), a(var7, 0.6F * var5), a(b(var7, 0.75F), 0.9F * var5), 0.16F);
      a(var0, 1, f_bt, 7, 0.0F, a(b(var7, 0.5F), 0.8F * var5), a(var7, 0.6F * var5), a(b(var7, 0.75F), 0.9F * var5), 0.14F);
      var0.f_m = var8;
      var0.e();
      var0.a(var1, var2 + 0.2F, var3, 2.2F, a(var4, var7, 0.22F * var5));
   }

   public static void b(CombatB var0, int var1, CombatA.I_a var2, float var3, int var4, float var5) {
      a(var0, var1, var2, var5, var4, 1.25F * f(var3));
   }

   public static void a(CombatB var0, CombatA.I_a var1, float var2, int var3, float var4) {
      float var5 = e(var2 * 8.0F) * (1.0F - var2 * var2);
      if (!(var5 <= 0.02F)) {
         float var6 = (3.2F + 2.2F * a(var3)) * var5;
         float var7 = (0.85F + 0.4F * a(var3 + 3)) * (0.5F + 0.5F * var5);

         for (int var8 = 0; var8 < 6; var8++) {
            float var9 = var8 / 5.0F;
            float var10 = var9 * var9 * 0.55F * b(var4 * 4.0F + var3 * 1.7F - var9 * 2.0F);
            a(
               var8,
               var10,
               var6 * var9,
               0.4F * var10,
               Math.max(0.03F, var7 * (float)Math.pow(Math.max(0.0F, b(3.1415927F * Math.min(1.0F, 0.14F + 0.86F * var9))), 0.8) * (1.0F - 0.3F * var9))
            );
         }

         b(var0, 6, 6, b(var1.f_b, 0.5F), var1.f_a, 0.75F, 1.0F, (byte)1);
         var0.a(0.0F, var6 * 0.35F, 0.0F, 1.6F * var5, a(var1, var1.f_b, 0.45F));
         boolean var11 = var0.f_m;
         var0.f_m = true;
         a(var0, 0.0F, 0.0F, 1.7F, 12, a(b(var1.f_b, 0.4F), 0.5F * (1.0F - var2)), a(var1.f_b, 0.0F));
         var0.f_m = var11;
         float var12 = a(var4 * 0.9F + a(var3 + 5));
         var0.a(0.4F * b((float)var3), var6 + 3.0F * var12, 0.4F * c((float)var3), 0.3F * (1.0F - var12), a(var1, -1, 0.9F * (1.0F - var12) * var5));
      }
   }

   public static void a(CombatB var0, CombatA.I_a var1, float var2, int var3) {
      float var4 = e(var2 * 10.0F);
      var4 = 1.0F - (1.0F - var4) * (1.0F - var4);
      var4 *= var2 > 0.7F ? 1.0F - (var2 - 0.7F) / 0.3F : 1.0F;
      if (!(var4 <= 0.02F)) {
         for (int var5 = 0; var5 < 4; var5++) {
            float var6 = a(var3 * 5 + var5) * 6.2831855F;
            float var7 = var5 == 0 ? 0.08F : 0.4F + 0.3F * a(var3 + var5 * 3);
            float var8 = (var5 == 0 ? 3.6F : 1.6F + 1.4F * a(var3 + var5 * 7)) * var4;
            int var9 = var5 % 2 == 0 ? var1.f_a : var1.f_b;
            a(
               var0,
               var1,
               c(var6) * 0.4F * (var5 == 0 ? 0 : 1),
               0.0F,
               b(var6) * 0.4F * (var5 == 0 ? 0 : 1),
               c(var6) * var7,
               1.0F,
               b(var6) * var7,
               var8,
               (var5 == 0 ? 0.62F : 0.4F) * (0.5F + 0.5F * var4),
               5,
               0.22F,
               b(var9, 0.3F)
            );
         }

         var0.a(0.0F, 0.6F, 0.0F, 2.2F * var4, a(var1, var1.f_a, 0.25F));
      }
   }

   public static final class I_a {
      public int f_a = -7643914;
      public int f_b = -5796870;
      public float f_c = 1.0F;
      public float f_d = 0.5F;
   }

   public static final class I_b {
      public float f_a;
      public float f_b;
      public float f_c;
      public float f_d;
      public float f_e;
      public float f_f;
      public float f_g;
      public boolean f_h;
      float f_i;
      float f_j;
      float f_k;
   }
}
