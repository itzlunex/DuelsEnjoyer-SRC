package com.duelsenjoyer.client.util.skin;

public final class SkinA {
   public static final int f_a = 64;
   public static final int f_b = 64;
   private static final int f_c = -7643914;
   private static final int f_d = -4809473;
   private static final int f_e = -10799927;
   private static final int f_f = -14494738;
   private static final int f_g = -7671553;
   private static final int f_h = -15822934;
   private static final int f_i = -15001805;
   private static final int f_j = -14015408;
   private static final int f_k = -15593692;
   private static final int f_l = -16119530;
   private static final int f_m = -13882310;
   private static final int f_n = -14803414;
   private static final int f_o = -1448193;

   private SkinA() {
   }

   public static int[] a(boolean var0) {
      int[] var1 = new int[4096];
      int var2 = var0 ? 3 : 4;
      a(var1, 0, 0, 8, 8, 8, -15001805, -14015408, -15593692);
      b(var1, 8, 0, 8, 8, -10799927);
      b(var1, 8, 0, 8, 2, -7643914);
      b(var1, 11, 2, 2, 6, -7643914);
      b(var1, 12, 0, 1, 8, -14494738);

      for (int var6 : new int[]{0, 16, 24}) {
         b(var1, var6, 8, 8, 1, -7643914);
         b(var1, var6, 9, 8, 1, -10799927);
      }

      b(var1, 2, 11, 3, 3, -13882310);
      b(var1, 3, 12, 1, 1, -14494738);
      b(var1, 19, 11, 3, 3, -13882310);
      b(var1, 20, 12, 1, 1, -14494738);
      b(var1, 27, 12, 2, 1, -4809473);
      b(var1, 27, 13, 2, 1, -14494738);
      b(var1, 8, 8, 8, 1, -7643914);
      b(var1, 8, 9, 8, 7, -16119530);
      b(var1, 8, 15, 8, 1, -14015408);
      String[] var7 = new String[]{"XX.", "X.X", "X.X", "X.X", "XX."};
      String[] var8 = new String[]{"XXX", "X..", "XX.", "X..", "XXX"};
      a(var1, 8, 10, var7, -4809473, -4809473);
      a(var1, 13, 10, var8, -14494738, -14494738);
      b(var1, 16, 0, 8, 8, -15593692);
      a(var1, 16, 16, 8, 12, 4, -15001805, -14015408, -15593692);
      b(var1, 20, 20, 8, 1, -14015408);
      b(var1, 22, 20, 4, 1, -7643914);
      b(var1, 23, 21, 2, 9, -15593692);

      for (int var9 = 0; var9 < 8; var9++) {
         int var11 = a(-7643914, -14494738, var9 / 7.0F);
         b(var1, 20 + var9, 24, var11);
         b(var1, 20 + var9, 25, a(var11, 0.62F));
      }

      b(var1, 20, 30, 8, 1, -14803414);
      b(var1, 23, 30, -14494738);
      b(var1, 24, 30, -14494738);
      b(var1, 20, 31, 8, 1, -13882310);

      for (int var10 = 0; var10 < 8; var10++) {
         int var12 = a(-14494738, -7643914, var10 / 7.0F);
         b(var1, 32 + var10, 24, var12);
         b(var1, 32 + var10, 25, a(var12, 0.62F));
      }

      b(var1, 32, 30, 8, 2, -14803414);
      b(var1, 16, 24, 4, 2, -10799927);
      b(var1, 28, 24, 4, 2, -15822934);
      a(var1, 40, 16, var2, -7643914, -10799927);
      a(var1, 32, 48, var2, -14494738, -15822934);
      a(var1, 0, 16, -7643914);
      a(var1, 16, 48, -14494738);
      b(var1, 40, 8, 8, 1, b(-4809473, 0.55F));
      b(var1, 32, 8, 8, 1, b(-4809473, 0.55F));
      b(var1, 48, 8, 8, 1, b(-4809473, 0.55F));
      b(var1, 56, 8, 8, 1, b(-4809473, 0.55F));
      return var1;
   }

   public static int[] a(int[] var0) {
      int[] var1 = new int[4096];
      System.arraycopy(var0, 0, var1, 0, 2048);
      a(var1, 4, 16, 16, 32, 4, 4);
      a(var1, 8, 16, 16, 32, 4, 4);
      a(var1, 0, 20, 24, 32, 4, 12);
      a(var1, 4, 20, 16, 32, 4, 12);
      a(var1, 8, 20, 8, 32, 4, 12);
      a(var1, 12, 20, 16, 32, 4, 12);
      a(var1, 44, 16, -8, 32, 4, 4);
      a(var1, 48, 16, -8, 32, 4, 4);
      a(var1, 40, 20, 0, 32, 4, 12);
      a(var1, 44, 20, -8, 32, 4, 12);
      a(var1, 48, 20, -16, 32, 4, 12);
      a(var1, 52, 20, -8, 32, 4, 12);
      boolean var2 = true;

      for (int var3 = 0; var3 < 16 && var2; var3++) {
         for (int var4 = 32; var4 < 64; var4++) {
            if (var1[var3 * 64 + var4] >>> 24 < 128) {
               var2 = false;
               break;
            }
         }
      }

      if (var2) {
         for (int var5 = 0; var5 < 16; var5++) {
            for (int var6 = 32; var6 < 64; var6++) {
               var1[var5 * 64 + var6] = 0;
            }
         }
      }

      return var1;
   }

   public static void b(int[] var0) {
      a(var0, 0, 0, 32, 16);
      a(var0, 0, 16, 64, 32);
      a(var0, 16, 48, 48, 64);
   }

   private static void a(int[] var0, int var1, int var2, int var3, int var4) {
      for (int var5 = var2; var5 < var4; var5++) {
         for (int var6 = var1; var6 < var3; var6++) {
            var0[var5 * 64 + var6] = var0[var5 * 64 + var6] | 0xFF000000;
         }
      }
   }

   private static void a(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      for (int var7 = 0; var7 < var6; var7++) {
         for (int var8 = 0; var8 < var5; var8++) {
            var0[(var2 + var4 + var7) * 64 + var1 + var3 + (var5 - 1 - var8)] = var0[(var2 + var7) * 64 + var1 + var8];
         }
      }
   }

   private static void a(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      b(var0, var1 + var5, var2, var3, var5, var7);
      b(var0, var1 + var5 + var3, var2, var3, var5, var8);
      b(var0, var1, var2 + var5, var5 + var3 + var5 + var3, var4, var6);
   }

   private static void a(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      a(var0, var1, var2, var3, 12, 4, -15001805, -14015408, -14803414);
      int var6 = 4 + var3 + 4 + var3;
      b(var0, var1, var2 + 4 + 2, var6, 1, var4);
      b(var0, var1, var2 + 4 + 8, var6, 1, var5);
      b(var0, var1, var2 + 4 + 9, var6, 3, -13882310);
      b(var0, var1 + 4 + var3, var2, var3, 4, -13882310);
   }

   private static void a(int[] var0, int var1, int var2, int var3) {
      a(var0, var1, var2, 4, 12, 4, -13882310, -13882310, -1448193);
      b(var0, var1, var2 + 4 + 5, 16, 1, -14803414);
      b(var0, var1, var2 + 4 + 9, 16, 2, -1448193);
      b(var0, var1, var2 + 4 + 11, 16, 1, var3);
   }

   private static void a(int[] var0, int var1, int var2, String[] var3, int var4, int var5) {
      for (int var6 = 0; var6 < var3.length; var6++) {
         for (int var7 = 0; var7 < var3[var6].length(); var7++) {
            if (var3[var6].charAt(var7) == 'X') {
               b(var0, var1 + var7, var2 + var6, var6 == 0 ? var4 : var5);
            }
         }
      }
   }

   private static void b(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = var2; var6 < var2 + var4; var6++) {
         for (int var7 = var1; var7 < var1 + var3; var7++) {
            b(var0, var7, var6, var5);
         }
      }
   }

   private static void b(int[] var0, int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var1 < 64 && var2 < 64) {
         var0[var2 * 64 + var1] = var3;
      }
   }

   private static int a(int var0, int var1, float var2) {
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static int a(int var0, float var1) {
      return 0xFF000000 | Math.round((var0 >> 16 & 0xFF) * var1) << 16 | Math.round((var0 >> 8 & 0xFF) * var1) << 8 | Math.round((var0 & 0xFF) * var1);
   }

   private static int b(int var0, float var1) {
      return Math.round(var1 * 255.0F) << 24 | var0 & 16777215;
   }
}
