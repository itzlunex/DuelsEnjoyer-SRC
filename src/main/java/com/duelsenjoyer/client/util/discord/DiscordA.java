package com.duelsenjoyer.client.util.discord;

public final class DiscordA {
   public static final String[] f_a = new String[]{"sword", "world", "menu"};

   private DiscordA() {
   }

   public static int[] a(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      float[] var6 = new float[var3 * var3];
      float[] var7 = new float[var3 * var3];
      float[] var8 = new float[var3 * var3];
      float[] var9 = a(var4, 0.8F);
      float[] var10 = a(var5, 0.86F);
      float[] var11 = a(var4);
      float[] var12 = a(var5);

      for (int var13 = 0; var13 < var3; var13++) {
         float var14 = (var13 + 0.5F) / var3;

         for (int var15 = 0; var15 < var3; var15++) {
            float var16 = (var15 + 0.5F) / var3;
            int var17 = var13 * var3 + var15;
            float var18 = a((var16 + var14) * 0.5F);
            float var19 = b(var9[0], var10[0], var18);
            float var20 = b(var9[1], var10[1], var18);
            float var21 = b(var9[2], var10[2], var18);
            var19 = b(var19, 0.035F, 0.35F);
            var20 = b(var20, 0.032F, 0.35F);
            var21 = b(var21, 0.06F, 0.35F);
            float var22 = b(var16, var14, 0.5F, 0.52F, 0.62F) * 0.62F;
            float var23 = b(var16, var14, 0.16F, 0.1F, 0.55F) * 0.38F;
            float var24 = b(var16, var14, 0.88F, 0.92F, 0.5F) * 0.3F;
            var19 += var11[0] * var22 + var12[0] * var23 + var11[0] * var24;
            var20 += var11[1] * var22 + var12[1] * var23 + var11[1] * var24;
            var21 += var11[2] * var22 + var12[2] * var23 + var11[2] * var24;
            float var25 = (float)Math.exp(-b((var16 - var14 * 0.55F - 0.3F) * 5.0F)) * 0.07F;
            var19 += var25;
            var20 += var25;
            var21 += var25;
            float var26 = (float)Math.sqrt(b(var16 - 0.5F) + b(var14 - 0.5F));
            float var27 = 1.0F - 0.42F * a(0.38F, 0.8F, var26);
            var6[var17] = var19 * var27;
            var7[var17] = var20 * var27;
            var8[var17] = var21 * var27;
         }
      }

      float var39 = var3 * 0.72F;
      float var40 = var39 * var2 / var1;
      if (var40 > var3 * 0.5F) {
         var40 = var3 * 0.5F;
         var39 = var40 * var1 / var2;
      }

      float var41 = (var3 - var39) / 2.0F;
      float var42 = (var3 - var40) / 2.0F;
      float[] var43 = new float[var3 * var3];

      for (int var44 = 0; var44 < var3; var44++) {
         float var49 = (var44 + 0.5F - var42) / var40 * var2 - 0.5F;
         if (!(var49 < -1.0F) && !(var49 > var2)) {
            for (int var54 = 0; var54 < var3; var54++) {
               float var59 = (var54 + 0.5F - var41) / var39 * var1 - 0.5F;
               if (!(var59 < -1.0F) && !(var59 > var1)) {
                  var43[var44 * var3 + var54] = a(var0, var1, var2, var59, var49);
               }
            }
         }
      }

      byte var45 = 4;
      int var50 = var3 / var45;
      float[] var55 = a(var43, var3, var45);
      float[] var60 = b(var55, var50, Math.max(1, Math.round(var3 * 0.03F / var45)));
      float[] var61 = b(var55, var50, Math.max(1, Math.round(var3 * 0.085F / var45)));
      float[] var62 = a(a(var4, 16777215, 0.35F));
      int var63 = Math.round(var3 * 0.014F);

      for (int var64 = 0; var64 < var3; var64++) {
         for (int var65 = 0; var65 < var3; var65++) {
            int var66 = var64 * var3 + var65;
            float var28 = (var65 + 0.5F) / var45 - 0.5F;
            float var29 = (var64 + 0.5F) / var45 - 0.5F;
            float var30 = a(var61, var50, var28, var29);
            float var31 = a(var60, var50, var28, var29);
            float var32 = a(var60, var50, var28, var29 - (float)var63 / var45);
            float var33 = 1.0F - 0.55F * a(var32 * 1.6F);
            var6[var66] = var6[var66] * var33 + var11[0] * var30 * 0.7F + var62[0] * var31 * 0.45F;
            var7[var66] = var7[var66] * var33 + var11[1] * var30 * 0.7F + var62[1] * var31 * 0.45F;
            var8[var66] = var8[var66] * var33 + var11[2] * var30 * 0.7F + var62[2] * var31 * 0.45F;
            float var34 = var43[var66];
            if (var34 > 0.0F) {
               float var35 = a((var64 + 0.5F - var42) / var40);
               float var36 = b(1.0F, b(1.0F, var11[0], 0.3F), var35);
               float var37 = b(1.0F, b(1.0F, var11[1], 0.3F), var35);
               float var38 = b(1.0F, b(1.0F, var11[2], 0.3F), var35);
               var6[var66] = b(var6[var66], var36, var34);
               var7[var66] = b(var7[var66], var37, var34);
               var8[var66] = b(var8[var66], var38, var34);
            }
         }
      }

      return a(var6, var7, var8, var3);
   }

   public static int[] a(String var0, int var1, int var2, int var3) {
      float[] var4 = a(var2);
      float[] var5 = a(var3);
      float[] var6 = new float[var1 * var1];
      float[] var7 = new float[var1 * var1];
      float[] var8 = new float[var1 * var1];
      float var9 = 1.0F / var1;

      for (int var10 = 0; var10 < var1; var10++) {
         float var11 = (var10 + 0.5F) / var1;

         for (int var12 = 0; var12 < var1; var12++) {
            float var13 = (var12 + 0.5F) / var1;
            int var14 = var10 * var1 + var12;
            float var15 = a((var13 * 0.6F + var11 * 0.8F) / 1.4F);
            float var16 = b(var4[0], var5[0], var15);
            float var17 = b(var4[1], var5[1], var15);
            float var18 = b(var4[2], var5[2], var15);
            float var19 = 0.62F + 0.3F * b(var13, var11, 0.35F, 0.15F, 0.9F);
            var16 *= var19;
            var17 *= var19;
            var18 *= var19;
            float var20 = a(var0, var13, var11);
            float var21 = a(var0, var13, var11 - 0.018F);
            float var22 = a(0.5F - (var21 - 0.01F) / (var9 * 6.0F)) * 0.35F;
            var16 *= 1.0F - var22;
            var17 *= 1.0F - var22;
            var18 *= 1.0F - var22;
            float var23 = a(0.5F - var20 / var9);
            var6[var14] = b(var16, 1.0F, var23);
            var7[var14] = b(var17, 1.0F, var23);
            var8[var14] = b(var18, 1.0F, var23);
         }
      }

      return a(var6, var7, var8, var1);
   }

   static float a(String var0, float var1, float var2) {
      switch (var0) {
         case "sword":
            float var15 = a(var1, var2, 0.33F, 0.67F, 0.73F, 0.27F, 0.052F);
            var15 = Math.min(var15, a(var1, var2, 0.25F, 0.57F, 0.43F, 0.75F, 0.042F));
            var15 = Math.min(var15, a(var1, var2, 0.32F, 0.68F, 0.23F, 0.77F, 0.036F));
            return Math.min(var15, a(var1, var2, 0.21F, 0.79F, 0.055F));
         case "menu":
            float var10 = a(var1, var2, 0.23F, 0.5F, 0.5F, 0.26F, 0.042F);
            var10 = Math.min(var10, a(var1, var2, 0.5F, 0.26F, 0.77F, 0.5F, 0.042F));
            var10 = Math.min(var10, a(var1, var2, 0.32F, 0.46F, 0.32F, 0.75F, 0.042F));
            var10 = Math.min(var10, a(var1, var2, 0.68F, 0.46F, 0.68F, 0.75F, 0.042F));
            var10 = Math.min(var10, a(var1, var2, 0.32F, 0.75F, 0.68F, 0.75F, 0.042F));
            return Math.min(var10, a(var1, var2, 0.5F, 0.64F, 0.5F, 0.71F, 0.05F));
         default:
            float var5 = Math.abs(a(var1, var2, 0.5F, 0.5F, 0.26F)) - 0.036F;
            var5 = Math.min(var5, Math.abs(a(var1 - 0.5F, var2 - 0.5F, 0.11F, 0.26F)) - 0.03F);
            var5 = Math.min(var5, a(var1, var2, 0.25F, 0.5F, 0.75F, 0.5F, 0.03F));
            float var6 = Math.max(a(var1, var2, 0.29F, 0.37F, 0.71F, 0.37F, 0.024F), a(var1, var2, 0.5F, 0.5F, 0.25F));
            float var7 = Math.max(a(var1, var2, 0.29F, 0.63F, 0.71F, 0.63F, 0.024F), a(var1, var2, 0.5F, 0.5F, 0.25F));
            return Math.min(var5, Math.min(var6, var7));
      }
   }

   static float a(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var0 - var2;
      float var8 = var1 - var3;
      float var9 = var4 - var2;
      float var10 = var5 - var3;
      float var11 = a((var7 * var9 + var8 * var10) / (var9 * var9 + var10 * var10));
      return (float)Math.sqrt(b(var7 - var9 * var11) + b(var8 - var10 * var11)) - var6;
   }

   static float a(float var0, float var1, float var2, float var3, float var4) {
      return (float)Math.sqrt(b(var0 - var2) + b(var1 - var3)) - var4;
   }

   static float a(float var0, float var1, float var2, float var3) {
      float var4 = (float)Math.sqrt(b(var0 / var2) + b(var1 / var3));
      float var5 = (float)Math.sqrt(b(var0 / (var2 * var2)) + b(var1 / (var3 * var3)));
      return var5 < 1.0E-6F ? -Math.min(var2, var3) : var4 * (var4 - 1.0F) / var5;
   }

   private static float a(int[] var0, int var1, int var2, float var3, float var4) {
      int var5 = (int)Math.floor(var3);
      int var6 = (int)Math.floor(var4);
      float var7 = var3 - var5;
      float var8 = var4 - var6;
      float var9 = a(var0, var1, var2, var5, var6);
      float var10 = a(var0, var1, var2, var5 + 1, var6);
      float var11 = a(var0, var1, var2, var5, var6 + 1);
      float var12 = a(var0, var1, var2, var5 + 1, var6 + 1);
      return b(b(var9, var10, var7), b(var11, var12, var7), var8);
   }

   private static float a(int[] var0, int var1, int var2, int var3, int var4) {
      if (var3 >= 0 && var4 >= 0 && var3 < var1 && var4 < var2) {
         int var5 = var0[var4 * var1 + var3];
         float var6 = (var5 >>> 24) / 255.0F;
         float var7 = ((var5 >> 16 & 0xFF) + (var5 >> 8 & 0xFF) + (var5 & 0xFF)) / 765.0F;
         return var6 * Math.max(var7, 0.0F);
      } else {
         return 0.0F;
      }
   }

   private static float a(float[] var0, int var1, float var2, float var3) {
      int var4 = (int)Math.floor(var2);
      int var5 = (int)Math.floor(var3);
      float var6 = var2 - var4;
      float var7 = var3 - var5;
      return b(
         b(a(var0, var1, var4, var5), a(var0, var1, var4 + 1, var5), var6), b(a(var0, var1, var4, var5 + 1), a(var0, var1, var4 + 1, var5 + 1), var6), var7
      );
   }

   private static float a(float[] var0, int var1, int var2, int var3) {
      return var2 >= 0 && var3 >= 0 && var2 < var1 && var3 < var1 ? var0[var3 * var1 + var2] : 0.0F;
   }

   private static float[] a(float[] var0, int var1, int var2) {
      int var3 = var1 / var2;
      float[] var4 = new float[var3 * var3];
      float var5 = 1.0F / (var2 * var2);

      for (int var6 = 0; var6 < var3; var6++) {
         for (int var7 = 0; var7 < var3; var7++) {
            float var8 = 0.0F;

            for (int var9 = 0; var9 < var2; var9++) {
               int var10 = (var6 * var2 + var9) * var1 + var7 * var2;

               for (int var11 = 0; var11 < var2; var11++) {
                  var8 += var0[var10 + var11];
               }
            }

            var4[var6 * var3 + var7] = var8 * var5;
         }
      }

      return var4;
   }

   private static float[] b(float[] var0, int var1, int var2) {
      float[] var3 = (float[])var0.clone();
      float[] var4 = new float[var1 * var1];

      for (int var5 = 0; var5 < 3; var5++) {
         a(var3, var4, var1, var2, true);
         a(var4, var3, var1, var2, false);
      }

      return var3;
   }

   private static void a(float[] var0, float[] var1, int var2, int var3, boolean var4) {
      float var5 = 1.0F / (2 * var3 + 1);

      for (int var6 = 0; var6 < var2; var6++) {
         float var7 = 0.0F;

         for (int var8 = -var3; var8 <= var3; var8++) {
            var7 += a(var0, var2, var6, var8, var4);
         }

         for (int var10 = 0; var10 < var2; var10++) {
            int var9 = var4 ? var6 * var2 + var10 : var10 * var2 + var6;
            var1[var9] = var7 * var5;
            var7 += a(var0, var2, var6, var10 + var3 + 1, var4) - a(var0, var2, var6, var10 - var3, var4);
         }
      }
   }

   private static float a(float[] var0, int var1, int var2, int var3, boolean var4) {
      if (var3 >= 0 && var3 < var1) {
         return var4 ? var0[var2 * var1 + var3] : var0[var3 * var1 + var2];
      } else {
         return 0.0F;
      }
   }

   private static int[] a(float[] var0, float[] var1, float[] var2, int var3) {
      int[] var4 = new int[var3 * var3];

      for (int var5 = 0; var5 < var4.length; var5++) {
         int var6 = var5 % var3;
         int var7 = var5 / var3;
         float var8 = (a(var6, var7) - 0.5F) / 255.0F * 1.5F;
         int var9 = (int)(a(var0[var5] + var8) * 255.0F + 0.5F);
         int var10 = (int)(a(var1[var5] + var8) * 255.0F + 0.5F);
         int var11 = (int)(a(var2[var5] + var8) * 255.0F + 0.5F);
         var4[var5] = 0xFF000000 | var9 << 16 | var10 << 8 | var11;
      }

      return var4;
   }

   private static float a(int var0, int var1) {
      int var2 = var0 * 374761393 + var1 * 668265263;
      var2 = (var2 ^ var2 >>> 13) * 1274126177;
      return ((var2 ^ var2 >>> 16) & 65535) / 65535.0F;
   }

   private static float b(float var0, float var1, float var2, float var3, float var4) {
      float var5 = (float)Math.sqrt(b(var0 - var2) + b(var1 - var3)) / var4;
      return var5 >= 1.0F ? 0.0F : b(1.0F - var5) * (1.0F - var5 * 0.3F);
   }

   private static float[] a(int var0) {
      return new float[]{(var0 >> 16 & 0xFF) / 255.0F, (var0 >> 8 & 0xFF) / 255.0F, (var0 & 0xFF) / 255.0F};
   }

   private static float[] a(int var0, float var1) {
      float[] var2 = a(var0);
      return new float[]{var2[0] * (1.0F - var1), var2[1] * (1.0F - var1), var2[2] * (1.0F - var1)};
   }

   private static int a(int var0, int var1, float var2) {
      int var3 = Math.round(b(var0 >> 16 & 0xFF, var1 >> 16 & 0xFF, var2));
      int var4 = Math.round(b(var0 >> 8 & 0xFF, var1 >> 8 & 0xFF, var2));
      int var5 = Math.round(b(var0 & 0xFF, var1 & 0xFF, var2));
      return var3 << 16 | var4 << 8 | var5;
   }

   private static float a(float var0, float var1, float var2) {
      float var3 = a((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float a(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static float b(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float b(float var0) {
      return var0 * var0;
   }
}
