package com.duelsenjoyer.client.util.pack;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public final class PackE {
   public static final int f_a = 320;
   public static final int f_b = 160;
   private static final int f_c = 10;

   private PackE() {
   }

   public static int[] a(PackD var0) {
      if (var0 == null) {
         return null;
      }

      ArrayList var1 = new ArrayList();

      for (PackD.I_a var3 : var0.f_e) {
         if (var3 != null && var3.f_f != null && var3.f_c > 0 && var3.f_d > 0 && var3.f_f.length >= var3.f_c * var3.f_d) {
            var1.add(var3);
            if (var1.size() >= 10) {
               break;
            }
         }
      }

      if (var1.isEmpty()) {
         return null;
      }

      int var17 = a(var1);
      int[] var18 = new int[51200];
      a(var18, var17);
      int var4 = var1.size();
      int var5 = var4 <= 5 ? 1 : 2;
      int var6 = (var4 + var5 - 1) / var5;

      int var7 = switch (var6) {
         case 1 -> 112;
         case 2 -> 96;
         case 3 -> 80;
         case 4 -> 62;
         default -> 50;
      };
      if (var5 == 2) {
         var7 = Math.min(var7, 58);
      }

      int var8 = var6 <= 3 ? 16 : 10;
      int var9 = var5 * var7 + (var5 - 1) * var8;
      int var10 = (160 - var9) / 2;
      int var11 = 0;

      for (int var12 = 0; var12 < var5; var12++) {
         int var13 = Math.min(var6, var4 - var11);
         int var14 = var13 * var7 + (var13 - 1) * var8;
         int var15 = (320 - var14) / 2;

         for (int var16 = 0; var16 < var13; var16++) {
            a(var18, (PackD.I_a)var1.get(var11++), var15 + var16 * (var7 + var8), var10 + var12 * (var7 + var8), var7);
         }
      }

      return var18;
   }

   public static String a(int[] var0) {
      return "data:image/png;base64," + Base64.getEncoder().encodeToString(PackH.a(var0, 320, 160));
   }

   public static byte[] b(int[] var0) {
      return PackH.a(var0, 320, 160);
   }

   private static int a(List<PackD.I_a> var0) {
      long var1 = 0L;
      long var3 = 0L;
      long var5 = 0L;
      long var7 = 0L;

      for (PackD.I_a var10 : var0) {
         int var11 = var10.f_c * var10.f_d;
         int var12 = Math.max(1, var11 / 256);

         for (int var13 = 0; var13 < var11; var13 += var12) {
            int var14 = var10.f_f[var13];
            if (var14 >>> 24 > 128) {
               var1 += var14 >> 16 & 0xFF;
               var3 += var14 >> 8 & 0xFF;
               var5 += var14 & 0xFF;
               var7++;
            }
         }
      }

      return var7 == 0L ? -9667585 : 0xFF000000 | (int)(var1 / var7) << 16 | (int)(var3 / var7) << 8 | (int)(var5 / var7);
   }

   private static void a(int[] var0, int var1) {
      int var2 = a(-15000022, var1, 0.34F);
      int var3 = a(-15921386, var1, 0.16F);
      float var4 = 160.0F;
      float var5 = 73.6F;

      for (int var6 = 0; var6 < 160; var6++) {
         int var7 = a(var2, var3, var6 / 159.0F);

         for (int var8 = 0; var8 < 320; var8++) {
            float var9 = (var8 - var4) / 176.0F;
            float var10 = (var6 - var5) / 99.2F;
            float var11 = Math.max(0.0F, 1.0F - (var9 * var9 + var10 * var10));
            int var12 = a(var7, a(var1, -1, 0.25F), 0.3F * var11 * var11);
            if (var8 % 8 == 0 || var6 % 8 == 0) {
               var12 = a(var12, -1, 0.025F);
            }

            var0[var6 * 320 + var8] = var12;
         }
      }
   }

   private static void a(int[] var0, PackD.I_a var1, int var2, int var3, int var4) {
      a(var0, var2, var3, var4, var4, 7, 385875967);
      a(var0, var2, var3, var4, 1, 0, 553648127);
      int var5 = Math.max(5, var4 / 8);
      int var6 = var4 - var5 * 2;
      int var7 = Math.max(var1.f_c, var1.f_d);
      int var8 = Math.max(1, var6 / var7);
      if (var8 * var7 > var6 && var8 > 1) {
         var8--;
      }

      int var9 = var1.f_c * var8;
      int var10 = var1.f_d * var8;
      if (var8 * var7 < var6 / 2) {
         float var11 = (float)var6 / var7;
         var9 = Math.round(var1.f_c * var11);
         var10 = Math.round(var1.f_d * var11);
      }

      int var14 = var2 + (var4 - var9) / 2;
      int var12 = var3 + (var4 - var10) / 2;
      int var13 = Math.max(2, var4 / 22);
      a(var0, var1, var14 + var13, var12 + var13 + 1, var9, var10, true);
      a(var0, var1, var14, var12, var9, var10, false);
   }

   private static void a(int[] var0, PackD.I_a var1, int var2, int var3, int var4, int var5, boolean var6) {
      for (int var7 = 0; var7 < var5; var7++) {
         int var8 = var3 + var7;
         if (var8 >= 0 && var8 < 160) {
            int var9 = Math.min(var1.f_d - 1, var7 * var1.f_d / var5);

            for (int var10 = 0; var10 < var4; var10++) {
               int var11 = var2 + var10;
               if (var11 >= 0 && var11 < 320) {
                  int var12 = Math.min(var1.f_c - 1, var10 * var1.f_c / var4);
                  int var13 = var1.f_f[var9 * var1.f_c + var12];
                  int var14 = var13 >>> 24;
                  if (var14 != 0) {
                     if (var6) {
                        var13 = (int)(var14 * 0.42F) << 24;
                     }

                     int var15 = var8 * 320 + var11;
                     var0[var15] = a(var0[var15], var13);
                  }
               }
            }
         }
      }
   }

   private static void a(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            float var9 = 1.0F;
            if (var5 > 0) {
               float var10 = var8 + 0.5F < var5 ? var5 - (var8 + 0.5F) : (var8 + 0.5F > var3 - var5 ? var8 + 0.5F - (var3 - var5) : 0.0F);
               float var11 = var7 + 0.5F < var5 ? var5 - (var7 + 0.5F) : (var7 + 0.5F > var4 - var5 ? var7 + 0.5F - (var4 - var5) : 0.0F);
               var9 = Math.max(0.0F, Math.min(1.0F, var5 - (float)Math.sqrt(var10 * var10 + var11 * var11) + 0.5F));
            }

            int var13 = var1 + var8;
            int var14 = var2 + var7;
            if (var9 > 0.0F && var13 >= 0 && var14 >= 0 && var13 < 320 && var14 < 160) {
               int var12 = Math.round((var6 >>> 24) * var9);
               var0[var14 * 320 + var13] = a(var0[var14 * 320 + var13], var12 << 24 | var6 & 16777215);
            }
         }
      }
   }

   private static int a(int var0, int var1) {
      int var2 = var1 >>> 24;
      if (var2 >= 255) {
         return 0xFF000000 | var1;
      }

      float var3 = var2 / 255.0F;
      int var4 = Math.round((var1 >> 16 & 0xFF) * var3 + (var0 >> 16 & 0xFF) * (1.0F - var3));
      int var5 = Math.round((var1 >> 8 & 0xFF) * var3 + (var0 >> 8 & 0xFF) * (1.0F - var3));
      int var6 = Math.round((var1 & 0xFF) * var3 + (var0 & 0xFF) * (1.0F - var3));
      return 0xFF000000 | var4 << 16 | var5 << 8 | var6;
   }

   private static int a(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }
}
