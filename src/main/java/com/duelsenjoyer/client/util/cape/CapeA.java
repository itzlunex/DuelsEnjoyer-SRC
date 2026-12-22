package com.duelsenjoyer.client.util.cape;

public final class CapeA {
   public static final int f_a = 64;
   public static final int f_b = 32;
   public static final CapeA.I_a f_c = new CapeA.I_a("Outside", 1, 1, 10, 16);
   public static final CapeA.I_a f_d = new CapeA.I_a("Inside", 12, 1, 10, 16);
   public static final CapeA.I_a f_e = new CapeA.I_a("Top", 1, 0, 10, 1);
   public static final CapeA.I_a f_f = new CapeA.I_a("Bottom", 11, 0, 10, 1);
   public static final CapeA.I_a f_g = new CapeA.I_a("Side", 0, 1, 1, 16);
   public static final CapeA.I_a f_h = new CapeA.I_a("Side", 11, 1, 1, 16);
   public static final CapeA.I_a f_i = new CapeA.I_a("Elytra", 22, 0, 24, 22);
   public static final CapeA.I_a f_j = new CapeA.I_a("Elytra", 24, 2, 10, 20);
   public static final CapeA.I_a f_k = new CapeA.I_a("Elytra", 36, 2, 10, 20);
   public static final CapeA.I_a f_l = new CapeA.I_a("Elytra", 22, 2, 2, 20);
   public static final CapeA.I_a f_m = new CapeA.I_a("Elytra", 34, 2, 2, 20);
   public static final CapeA.I_a f_n = new CapeA.I_a("Elytra", 24, 0, 10, 2);
   public static final CapeA.I_a f_o = new CapeA.I_a("Elytra", 34, 0, 10, 2);
   public static final CapeA.I_a f_p = new CapeA.I_a("Texture", 0, 0, 64, 32);
   private static final CapeA.I_a[] f_r = new CapeA.I_a[]{f_c, f_d, f_e, f_f, f_g, f_h, f_j, f_k, f_l, f_m, f_n, f_o};
   public static final String[] f_q = new String[]{
      "Aurora Night",
      "Synthwave",
      "Rainy Night",
      "Cozy Autumn",
      "Deep Sea",
      "Sakura",
      "Christmas",
      "Halloween",
      "New Year",
      "Summer",
      "Stardust",
      "Dreamscape",
      "Media Theme",
      "Theme Gradient",
      "Theme Stripes",
      "Theme Emblem",
      "Theme Stars",
      "Midnight",
      "Ocean",
      "Forest",
      "Lava",
      "Royal",
      "Crimson",
      "Checker",
      "Rainbow"
   };

   private CapeA() {
   }

   public static CapeA.I_a a(int var0, int var1) {
      for (CapeA.I_a var5 : f_r) {
         if (var5.a(var0, var1)) {
            return var5;
         }
      }

      return null;
   }

   public static int b(int var0, int var1) {
      CapeA.I_a var2 = a(var0, var1);
      return var2 == null ? var0 : var2.b + var2.d - 1 - (var0 - var2.b);
   }

   public static int a(int[] var0, int var1, int var2) {
      return var1 >= 0 && var2 >= 0 && var1 < 64 && var2 < 32 ? var0[var2 * 64 + var1] : 0;
   }

   public static void a(int[] var0, int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var1 < 64 && var2 < 32) {
         var0[var2 * 64 + var1] = var3;
      }
   }

   public static boolean b(int[] var0, int var1, int var2, int var3) {
      CapeA.I_a var4 = a(var1, var2);
      if (var4 == null) {
         var4 = f_p;
      }

      int var5 = a(var0, var1, var2);
      if (var5 == var3) {
         return false;
      }

      int[] var6 = new int[8192];
      int var7 = 0;
      var6[var7++] = var2 * 64 + var1;
      boolean var8 = false;

      while (var7 > 0) {
         int var9 = var6[--var7];
         int var10 = var9 % 64;
         int var11 = var9 / 64;
         if (var4.a(var10, var11) && var0[var9] == var5) {
            var0[var9] = var3;
            var8 = true;
            if (var7 + 4 <= var6.length) {
               var6[var7++] = var9 + 1;
               var6[var7++] = var9 - 1;
               var6[var7++] = var9 + 64;
               var6[var7++] = var9 - 64;
            }
         }
      }

      return var8;
   }

   public static void a(int[] var0) {
      for (int var1 = 0; var1 < 10; var1++) {
         a(var0, f_e.b + var1, 0, a(var0, f_c.b + var1, f_c.c));
         a(var0, f_f.b + var1, 0, a(var0, f_c.b + var1, f_c.c + f_c.e - 1));
      }

      for (int var2 = 0; var2 < 16; var2++) {
         a(var0, f_g.b, f_g.c + var2, a(var0, f_c.b, f_c.c + var2));
         a(var0, f_h.b, f_h.c + var2, a(var0, f_c.b + f_c.d - 1, f_c.c + var2));
      }
   }

   public static void b(int[] var0) {
      for (int var1 = 0; var1 < 20; var1++) {
         int var2 = f_c.c + Math.min(15, var1 * 16 / 20);

         for (int var3 = 0; var3 < 10; var3++) {
            int var4 = a(var0, f_c.b + var3, var2);
            a(var0, f_j.b + var3, f_j.c + var1, var4);
            a(var0, f_k.b + var3, f_k.c + var1, var4);
         }

         int var7 = a(var0, f_c.b, var2);
         int var9 = a(var0, f_c.b + 9, var2);
         a(var0, f_l.b, f_l.c + var1, var7);
         a(var0, f_l.b + 1, f_l.c + var1, var7);
         a(var0, f_m.b, f_m.c + var1, var9);
         a(var0, f_m.b + 1, f_m.c + var1, var9);
      }

      for (int var5 = 0; var5 < 10; var5++) {
         int var6 = a(var0, f_c.b + var5, f_c.c);
         int var8 = a(var0, f_c.b + var5, f_c.c + 15);

         for (int var10 = 0; var10 < 2; var10++) {
            a(var0, f_n.b + var5, f_n.c + var10, var6);
            a(var0, f_o.b + var5, f_o.c + var10, var8);
         }
      }
   }

   public static void c(int[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] |= -16777216;
      }
   }

   public static int a(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   public static int a(int var0, float var1) {
      return var1 < 1.0F ? a(-16777216, var0, var1) : a(var0, -1, var1 - 1.0F);
   }

   public static int a(float var0, float var1, float var2) {
      var0 = (var0 % 1.0F + 1.0F) % 1.0F * 6.0F;
      int var3 = (int)Math.floor(var0);
      float var4 = var0 - var3;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var1 * var4);
      float var7 = var2 * (1.0F - var1 * (1.0F - var4));
      float var8;
      float var9;
      float var10;
      switch (var3 % 6) {
         case 0:
            var8 = var2;
            var9 = var7;
            var10 = var5;
            break;
         case 1:
            var8 = var6;
            var9 = var2;
            var10 = var5;
            break;
         case 2:
            var8 = var5;
            var9 = var2;
            var10 = var7;
            break;
         case 3:
            var8 = var5;
            var9 = var6;
            var10 = var2;
            break;
         case 4:
            var8 = var7;
            var9 = var5;
            var10 = var2;
            break;
         default:
            var8 = var2;
            var9 = var5;
            var10 = var6;
      }

      return 0xFF000000 | Math.round(var8 * 255.0F) << 16 | Math.round(var9 * 255.0F) << 8 | Math.round(var10 * 255.0F);
   }

   public static int[] a(String var0, int var1, int var2) {
      int[] var3 = new int[2048];
      var1 |= -16777216;
      var2 |= -16777216;
      int var4 = a(a(var1, var2, 0.5F), 0.35F);
      boolean var5 = CapeC.a(var0);

      for (int var6 = 0; var6 < 16; var6++) {
         for (int var7 = 0; var7 < 10; var7++) {
            a(var3, f_c.b + var7, f_c.c + var6, var5 ? CapeC.a(var0, var7, var6) : a(var0, var7, var6, var1, var2));
            a(var3, f_d.b + var7, f_d.c + var6, var5 ? CapeC.a(var0, var6) : (var6 != 0 && var6 != 15 ? var4 : a(var4, 0.8F)));
         }
      }

      a(var3);
      b(var3);
      c(var3);
      return var3;
   }

   private static long a(int var0, int var1, int var2) {
      long var3 = var0 * 374761393L + var1 * 668265263L + var2 * 2147483647L;
      var3 = (var3 ^ var3 >>> 13) * 1274126177L;
      return var3 ^ var3 >>> 16;
   }

   private static float b(int var0, int var1, int var2) {
      return (float)(a(var0, var1, var2) & 65535L) / 65535.0F;
   }

   private static int a(String var0, int var1, int var2, int var3, int var4) {
      float var5 = var2 / 15.0F;
      boolean var6 = var1 == 0 || var1 == 9 || var2 == 0 || var2 == 15;

      return switch (var0) {
         case "Theme Stripes" -> {
            int var23 = (var2 + var1 / 5) / 3 % 2;
            int var29 = var23 == 0 ? var3 : var4;
            yield var6 ? a(var29, 0.6F) : a(var29, 0.9F + 0.15F * (1.0F - var5));
         }
         case "Theme Emblem" -> {
            int var22 = a(a(var3, 0.45F), a(var4, 0.3F), var5);
            float var28 = Math.abs(var1 - 4.5F);
            float var31 = Math.abs(var2 - 6.5F);
            yield var28 + var31 <= 3.0F
               ? (var28 + var31 <= 1.5F ? a(var4, 1.35F) : a(var3, 1.1F))
               : (var6 ? a(var4, 1.1F) : (var2 != 12 && var2 != 13 ? var22 : a(var3, 0.75F)));
         }
         case "Theme Stars" -> {
            int var21 = a(-16053734, a(var3, 0.35F), var5 * 0.8F);
            float var27 = b(var1, var2, 7);
            yield var27 > 0.9F ? (var27 > 0.96F ? -1 : a(var4, 1.3F)) : (var6 ? a(var3, 0.7F) : var21);
         }
         case "Midnight" -> {
            int var20 = a(-15986128, -14865828, var5);
            float var26 = var1 - 6.0F;
            float var30 = var2 - 4.0F;
            float var12 = var1 - 7.0F;
            float var13 = var2 - 3.2F;
            boolean var14 = var26 * var26 + var30 * var30 <= 5.5F && var12 * var12 + var13 * var13 > 4.0F;
            yield var14 ? -792139 : (b(var1, var2, 3) > 0.93F ? -2234625 : var20);
         }
         case "Ocean" -> {
            int var19 = a(-12597784, -16040594, var5);
            float var25 = (float)Math.sin(var1 * 0.9F + var2 * 0.6F);
            yield var2 % 4 == 1 && var25 > 0.2F ? a(var19, -1, 0.35F) : var19;
         }
         case "Forest" -> {
            int var18 = a(-13669585, -15255014, var5);
            float var24 = b(var1, var2, 11);
            yield var6 ? -10732770 : (var24 > 0.8F ? -11756996 : (var24 < 0.12F ? -15783406 : var18));
         }
         case "Lava" -> {
            float var17 = b(var1, var2, 5);
            float var10 = (float)Math.sin(var1 * 1.3F + var2 * 0.7F) * 0.5F + 0.5F;
            int var11 = a(-12973563, -7726584, var5);
            yield var10 + var17 * 0.4F > 1.05F ? a(-34278, -11702, var17) : var11;
         }
         case "Royal" -> {
            int var16 = a(-11919494, -14020790, var5);
            yield !var6 && var2 != 12
               ? ((var1 == 4 || var1 == 5) && var2 >= 2 && var2 <= 9 ? -1525702 : (var1 >= 3 && var1 <= 6 && var2 == 4 ? -1525702 : var16))
               : -1525702;
         }
         case "Crimson" -> {
            int var15 = a(-5038038, -10613742, var5);
            yield var6 ? -14023416 : var15;
         }
         case "Checker" -> (var1 / 2 + var2 / 2 & 1) == 0 ? a(var3, 1.05F) : -15461352;
         case "Rainbow" -> a(var2 / 16.0F, 0.75F, 0.95F);
         default -> {
            int var9 = a(var3, var4, var5);
            yield var6 ? a(var9, 0.7F) : (b(var1, var2, 1) > 0.92F ? a(var9, 1.15F) : var9);
         }
      };
   }

   public record I_a(String a, int b, int c, int d, int e) {
      public boolean a(int var1, int var2) {
         return var1 >= this.b && var2 >= this.c && var1 < this.b + this.d && var2 < this.c + this.e;
      }
   }
}
