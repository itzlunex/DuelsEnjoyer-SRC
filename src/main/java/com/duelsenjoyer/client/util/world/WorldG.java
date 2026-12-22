package com.duelsenjoyer.client.util.world;

public final class WorldG {
   public static final int f_a = 3;
   public static final int f_b = 3;

   private WorldG() {
   }

   public static double a(int var0, int var1, int var2, int var3, int var4, int var5) {
      double var6 = var3 - var0;
      double var8 = var5 - var2;
      double var10 = var4 - var1;
      double var12 = var4 - (var1 + 1);
      return Math.sqrt(var6 * var6 + var8 * var8 + Math.min(var10 * var10, var12 * var12));
   }

   public static boolean a(WorldG.I_a var0, int var1, int var2, int var3) {
      return var0.b(var1 + 1, var2, var3)
         || var0.b(var1 - 1, var2, var3)
         || var0.b(var1, var2 + 1, var3)
         || var0.b(var1, var2 - 1, var3)
         || var0.b(var1, var2, var3 + 1)
         || var0.b(var1, var2, var3 - 1);
   }

   public static int a(WorldG.I_a var0, double var1, double var3, double var5, int var7, int var8, int var9) {
      double var10 = var7 + 0.5;
      double var12 = var8 + 0.5;
      double var14 = var9 + 0.5;
      double var16 = var10 - var1;
      double var18 = var12 - var3;
      double var20 = var14 - var5;
      int var22 = (int)Math.floor(var1);
      int var23 = (int)Math.floor(var3);
      int var24 = (int)Math.floor(var5);
      int var25 = var16 > 0.0 ? 1 : (var16 < 0.0 ? -1 : 0);
      int var26 = var18 > 0.0 ? 1 : (var18 < 0.0 ? -1 : 0);
      int var27 = var20 > 0.0 ? 1 : (var20 < 0.0 ? -1 : 0);
      double var28 = var25 == 0 ? 1.0 / 0.0 : Math.abs(1.0 / var16);
      double var30 = var26 == 0 ? 1.0 / 0.0 : Math.abs(1.0 / var18);
      double var32 = var27 == 0 ? 1.0 / 0.0 : Math.abs(1.0 / var20);
      double var34 = var25 == 0 ? 1.0 / 0.0 : (var25 > 0 ? var22 + 1 - var1 : var1 - var22) * var28;
      double var36 = var26 == 0 ? 1.0 / 0.0 : (var26 > 0 ? var23 + 1 - var3 : var3 - var23) * var30;
      double var38 = var27 == 0 ? 1.0 / 0.0 : (var27 > 0 ? var24 + 1 - var5 : var5 - var24) * var32;
      int var40 = 0;

      for (int var41 = 0; var41 < 64; var41++) {
         if (var22 == var7 && var23 == var8 && var24 == var9) {
            return var40;
         }

         if (var34 <= var36 && var34 <= var38) {
            var22 += var25;
            var34 += var28;
         } else if (var36 <= var38) {
            var23 += var26;
            var36 += var30;
         } else {
            var24 += var27;
            var38 += var32;
         }

         if (var22 == var7 && var23 == var8 && var24 == var9) {
            return var40;
         }

         if (var0.a(var22, var23, var24)) {
            var40++;
         }
      }

      return 2147483647;
   }

   public static boolean a(
      WorldG.I_a var0, double var1, double var3, double var5, int var7, int var8, int var9, int var10, int var11, int var12, int var13, int var14
   ) {
      var13 = Math.min(var13, 3);
      var14 = Math.min(var14, 3);
      if (a(var7, var8, var9, var10, var11, var12) > var13 + 1.0E-6) {
         return false;
      } else {
         return !a(var0, var10, var11, var12) ? false : a(var0, var1, var3, var5, var10, var11, var12) <= var14;
      }
   }

   public interface I_a {
      boolean a(int var1, int var2, int var3);

      boolean b(int var1, int var2, int var3);
   }
}
