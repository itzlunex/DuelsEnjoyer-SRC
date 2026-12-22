package com.duelsenjoyer.client.util;

public final class MusicPlayerUtil {
   private MusicPlayerUtil() {
   }

   private static int a(int var0, int var1, int var2) {
      int var3 = var0 * 668265261 ^ var1 * 374761393 ^ var2 * 1540483477;
      var3 ^= var3 >>> 15;
      var3 *= 739982445;
      var3 ^= var3 >>> 12;
      var3 *= 695872825;
      return var3 ^ var3 >>> 15;
   }

   private static float a(int var0, float var1, float var2) {
      switch (var0 & 7) {
         case 0:
            return var1 + var2;
         case 1:
            return var1 - var2;
         case 2:
            return -var1 + var2;
         case 3:
            return -var1 - var2;
         case 4:
            return var1 * 1.4142F;
         case 5:
            return -var1 * 1.4142F;
         case 6:
            return var2 * 1.4142F;
         default:
            return -var2 * 1.4142F;
      }
   }

   private static float a(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   public static float a(float var0, float var1, int var2) {
      int var3 = (int)Math.floor(var0);
      int var4 = (int)Math.floor(var1);
      float var5 = var0 - var3;
      float var6 = var1 - var4;
      float var7 = a(var5);
      float var8 = a(var6);
      float var9 = a(a(var3, var4, var2), var5, var6);
      float var10 = a(a(var3 + 1, var4, var2), var5 - 1.0F, var6);
      float var11 = a(a(var3, var4 + 1, var2), var5, var6 - 1.0F);
      float var12 = a(a(var3 + 1, var4 + 1, var2), var5 - 1.0F, var6 - 1.0F);
      float var13 = var9 + (var10 - var9) * var7;
      float var14 = var11 + (var12 - var11) * var7;
      return (var13 + (var14 - var13) * var8) * 0.7F;
   }

   public static float a(float var0, float var1, int var2, int var3) {
      float var4 = 0.0F;
      float var5 = 0.5F;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < var2; var7++) {
         var4 += a(var0, var1, var3 + var7 * 131) * var5;
         var6 += var5;
         var5 *= 0.5F;
         float var8 = var0 * 1.6F - var1 * 1.2F + 7.3F;
         var1 = var0 * 1.2F + var1 * 1.6F + 3.1F;
         var0 = var8;
      }

      return var4 / var6;
   }

   public static float a(float var0, float var1, float var2, int var3) {
      float var4 = 0.0F;
      float var5 = 0.5F;
      float var6 = 0.0F;
      int var7 = (int)Math.ceil(var2);

      for (int var8 = 0; var8 < var7; var8++) {
         float var9 = Math.min(1.0F, var2 - var8);
         var4 += a(var0, var1, var3 + var8 * 131) * var5 * var9;
         var6 += var5;
         var5 *= 0.5F;
         float var10 = var0 * 1.6F - var1 * 1.2F + 7.3F;
         var1 = var0 * 1.2F + var1 * 1.6F + 3.1F;
         var0 = var10;
      }

      return var6 == 0.0F ? 0.0F : var4 / var6;
   }

   public static float a(float var0, float var1, int var2, float[] var3) {
      int var4 = (int)Math.floor(var0);
      int var5 = (int)Math.floor(var1);
      float var6 = 9.0F;
      float var7 = 9.0F;

      for (int var8 = -1; var8 <= 1; var8++) {
         for (int var9 = -1; var9 <= 1; var9++) {
            int var10 = var4 + var9;
            int var11 = var5 + var8;
            int var12 = a(var10, var11, var2);
            float var13 = var10 + (var12 & 65535) / 65535.0F;
            float var14 = var11 + (var12 >>> 16 & 65535) / 65535.0F;
            float var15 = var13 - var0;
            float var16 = var14 - var1;
            float var17 = var15 * var15 + var16 * var16;
            if (var17 < var6) {
               var7 = var6;
               var6 = var17;
            } else if (var17 < var7) {
               var7 = var17;
            }
         }
      }

      if (var3 != null) {
         var3[0] = (float)Math.sqrt(var7);
      }

      return (float)Math.sqrt(var6);
   }

   public static float a(int var0, int var1) {
      return (a(var0, var1, 977) & 16777215) / 1.6777215E7F;
   }
}
