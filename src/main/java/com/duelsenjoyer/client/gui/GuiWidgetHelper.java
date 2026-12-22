package com.duelsenjoyer.client.gui;

import java.util.Arrays;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class GuiWidgetHelper {
   private static float f_a;
   private static float f_b;
   private static float f_c;
   private static float f_d;
   private static float f_e;
   private static float[] f_f = new float[96];
   private static float[] f_g = new float[64];
   private static float[] f_h = new float[64];
   private static int[] f_i = new int[64];
   private static int[] f_j = new int[64];

   private GuiWidgetHelper() {
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, float var5) {
      f_a = var0 + var5;
      f_b = var1 + var5;
      f_c = var2 - var5;
      f_d = var3 - var5;
      f_e = Math.max(0.0F, Math.min(var4 - var5, Math.min(f_c - f_a, f_d - f_b) / 2.0F));
   }

   private static float a(float var0) {
      if (f_e <= 0.0F) {
         return 0.0F;
      }

      float var1 = var0 < f_b + f_e ? f_b + f_e : (var0 > f_d - f_e ? f_d - f_e : var0);
      float var2 = var0 - var1;
      return f_e - (float)Math.sqrt(Math.max(0.0F, f_e * f_e - var2 * var2));
   }

   static int a(float var0, float var1) {
      return var0 <= 0.0F ? 0 : Math.max(3, Math.min(20, (int)Math.ceil(1.4 * Math.sqrt(var0 / Math.max(0.02F, var1)))));
   }

   public static void a(
      GuiGraphicsExtractor var0,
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
      GuiWidgetHelper.I_b var12
   ) {
      float var13 = Math.max(0.02F, var10);
      a(var1, var2, var3, var4, var5, var13 * 0.5F);
      if (!(f_c - f_a < var13) && !(f_d - f_b < var13)) {
         float var14 = Math.max(var7, f_b);
         float var15 = Math.min(var9, f_d);
         float var16 = Math.max(var6, f_a);
         float var17 = Math.min(var8, f_c);
         if (!(var15 - var14 <= 0.001F) && !(var17 - var16 <= 0.001F)) {
            var11 = Math.max(var13 * 2.0F, var11);
            int var18 = 0;
            int var19 = a(f_e, var13);
            var18 = a(var18, var14, var14, var15);

            for (int var20 = 0; var20 <= var19; var20++) {
               var18 = a(var18, f_b + f_e - f_e * (float)Math.cos(1.5707963267948966 * var20 / var19), var14, var15);
            }

            float var45 = f_d - f_b - 2.0F * f_e;
            int var21 = Math.max(1, (int)Math.ceil(var45 / var11));

            for (int var22 = 0; var22 <= var21; var22++) {
               var18 = a(var18, f_b + f_e + var45 * var22 / var21, var14, var15);
            }

            for (int var46 = 0; var46 <= var19; var46++) {
               var18 = a(var18, f_d - f_e + f_e * (float)Math.sin(1.5707963267948966 * var46 / var19), var14, var15);
            }

            var18 = a(var18, var15, var14, var15);
            if (var18 >= 2) {
               int var47 = Math.max(1, Math.min(60, (int)Math.ceil((var17 - var16) / var11)));
               if (f_g.length < var47 + 1) {
                  f_g = new float[var47 + 1];
                  f_h = new float[var47 + 1];
                  f_i = new int[var47 + 1];
                  f_j = new int[var47 + 1];
               }

               com.duelsenjoyer.client.util.QuadBatchRenderer var23 = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, var18 * (var47 + 2) + var47 * 2);
               float var24 = 0.0F;
               float var25 = 0.0F;
               float var26 = 0.0F;
               boolean var27 = false;
               boolean var28 = false;

               for (int var29 = 0; var29 < var18; var29++) {
                  float var30 = f_f[var29];
                  float var31 = a(var30);
                  float var32 = f_a + var31;
                  float var33 = f_c - var31;
                  float var34 = Math.max(var32, var6);
                  float var35 = Math.min(var33, var8);
                  if (var35 < var34) {
                     float var36 = (var34 + var35) / 2.0F;
                     var34 = var36;
                     var35 = var36;
                  }

                  for (int var48 = 0; var48 <= var47; var48++) {
                     float var37 = var34 + (var35 - var34) * var48 / var47;
                     f_h[var48] = var37;
                     f_j[var48] = var12.at(var37, var30);
                  }

                  float var49 = -1.0F;
                  float var50 = 0.0F;
                  if (f_e > 0.0F && (var30 < f_b + f_e || var30 > f_d - f_e)) {
                     float var38 = var30 < f_b + f_e ? f_b + f_e : f_d - f_e;
                     var49 = (var32 - (f_a + f_e)) / f_e;
                     var50 = (var30 - var38) / f_e;
                  }

                  boolean var51 = var32 >= var6 - 0.001F;
                  boolean var39 = var33 <= var8 + 0.001F;
                  if (var29 > 0) {
                     for (int var40 = 0; var40 < var47; var40++) {
                        var23.a(
                           var0,
                           f_g[var40],
                           var24,
                           f_h[var40],
                           var30,
                           f_h[var40 + 1],
                           var30,
                           f_g[var40 + 1],
                           var24,
                           f_i[var40],
                           f_j[var40],
                           f_j[var40 + 1],
                           f_i[var40 + 1]
                        );
                     }

                     if (var51 && var27) {
                        var23.a(
                           var0,
                           f_g[0],
                           var24,
                           f_h[0],
                           var30,
                           f_h[0] + var49 * var13,
                           var30 + var50 * var13,
                           f_g[0] + var25 * var13,
                           var24 + var26 * var13,
                           f_i[0],
                           f_j[0],
                           f_j[0] & 16777215,
                           f_i[0] & 16777215
                        );
                     }

                     if (var39 && var28) {
                        var23.a(
                           var0,
                           f_g[var47],
                           var24,
                           f_g[var47] - var25 * var13,
                           var24 + var26 * var13,
                           f_h[var47] - var49 * var13,
                           var30 + var50 * var13,
                           f_h[var47],
                           var30,
                           f_i[var47],
                           f_i[var47] & 16777215,
                           f_j[var47] & 16777215,
                           f_j[var47]
                        );
                     }
                  }

                  if (var29 == 0 && var30 <= f_b + 0.001F || var29 == var18 - 1 && var30 >= f_d - 0.001F) {
                     float var52 = var29 == 0 ? -var13 : var13;

                     for (int var41 = 0; var41 < var47; var41++) {
                        var23.a(
                           var0,
                           f_h[var41],
                           var30,
                           f_h[var41],
                           var30 + var52,
                           f_h[var41 + 1],
                           var30 + var52,
                           f_h[var41 + 1],
                           var30,
                           f_j[var41],
                           f_j[var41] & 16777215,
                           f_j[var41 + 1] & 16777215,
                           f_j[var41 + 1]
                        );
                     }
                  }

                  float[] var53 = f_g;
                  f_g = f_h;
                  f_h = var53;
                  int[] var54 = f_i;
                  f_i = f_j;
                  f_j = var54;
                  var24 = var30;
                  var25 = var49;
                  var26 = var50;
                  var27 = var51;
                  var28 = var39;
               }

               var23.b(var0);
            }
         }
      }
   }

   private static int a(int var0, float var1, float var2, float var3) {
      if (!(var1 < var2 - 1.0E-4F) && !(var1 > var3 + 1.0E-4F)) {
         var1 = Math.max(var2, Math.min(var3, var1));
         if (var0 > 0 && var1 <= f_f[var0 - 1] + 0.001F) {
            return var0;
         }

         if (var0 >= f_f.length) {
            f_f = Arrays.copyOf(f_f, f_f.length * 2);
         }

         f_f[var0] = var1;
         return var0 + 1;
      } else {
         return var0;
      }
   }

   public static void a(
      GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10
   ) {
      if (var9 >>> 24 != 0 && !(var8 <= 0.5F)) {
         float var11 = var9 >>> 24;
         int var12 = var9 & 16777215;
         float var13 = 1.0F / var8;
         a(
            var0,
            var1,
            var2,
            var3,
            var4,
            var5,
            var6 - var8,
            var7 - var8,
            var6 + var8,
            var7 + var8,
            var10,
            Math.max(1.5F, Math.min(12.0F, var8 / 6.0F)),
            (var5x, var6x) -> {
               float var7x = var5x - var6;
               float var8x = var6x - var7;
               float var9x = 1.0F - (float)Math.sqrt(var7x * var7x + var8x * var8x) * var13;
               if (var9x <= 0.0F) {
                  return var12;
               }

               float var10x = var9x * var9x * (3.0F - 2.0F * var9x);
               return Math.round(var11 * var10x * var10x) << 24 | var12;
            }
         );
      }
   }

   public static final class I_a {
      private float[] f_a = new float[96];
      private float[] f_b = new float[96];
      private int f_c;
      private float f_d;
      private float f_e;
      private float f_f;
      private float f_g;
      private float f_h;
      private float[] f_i = new float[768];
      private float[] f_j = new float[768];

      public void a(float var1, float var2, float var3, float var4, float var5, float var6) {
         float var7 = Math.max(0.0F, var6) * 0.5F;
         this.f_d = var1 + var7;
         this.f_e = var2 + var7;
         this.f_f = var3 - var7;
         this.f_g = var4 - var7;
         this.f_h = Math.max(0.0F, Math.min(var5 - var7, Math.min(this.f_f - this.f_d, this.f_g - this.f_e) / 2.0F));
         int var8 = GuiWidgetHelper.a(this.f_h, Math.max(0.02F, var6));
         int var9 = Math.max(4, 4 * (var8 + 1));
         if (this.f_a.length < var9 + 1) {
            this.f_a = new float[var9 + 1];
            this.f_b = new float[var9 + 1];
         }

         int var10 = 0;
         if (this.f_h <= 0.0F) {
            this.f_a[0] = this.f_d;
            this.f_b[0] = this.f_e;
            this.f_a[1] = this.f_f;
            this.f_b[1] = this.f_e;
            this.f_a[2] = this.f_f;
            this.f_b[2] = this.f_g;
            this.f_a[3] = this.f_d;
            this.f_b[3] = this.f_g;
            var10 = 4;
         } else {
            float[][] var11 = new float[][]{
               {this.f_f - this.f_h, this.f_e + this.f_h},
               {this.f_f - this.f_h, this.f_g - this.f_h},
               {this.f_d + this.f_h, this.f_g - this.f_h},
               {this.f_d + this.f_h, this.f_e + this.f_h}
            };

            for (int var12 = 0; var12 < 4; var12++) {
               double var13 = -1.5707963267948966 + 1.5707963267948966 * var12;

               for (int var15 = 0; var15 <= var8; var15++) {
                  double var16 = var13 + 1.5707963267948966 * var15 / var8;
                  this.f_a[var10] = var11[var12][0] + (float)Math.cos(var16) * this.f_h;
                  this.f_b[var10] = var11[var12][1] + (float)Math.sin(var16) * this.f_h;
                  var10++;
               }
            }
         }

         this.f_c = var10;
      }

      private boolean a(float var1, float var2) {
         if (!(var1 < this.f_d) && !(var1 > this.f_f) && !(var2 < this.f_e) && !(var2 > this.f_g)) {
            float var3 = Math.max(Math.max(this.f_d + this.f_h - var1, var1 - (this.f_f - this.f_h)), 0.0F);
            float var4 = Math.max(Math.max(this.f_e + this.f_h - var2, var2 - (this.f_g - this.f_h)), 0.0F);
            return var3 * var3 + var4 * var4 <= this.f_h * this.f_h;
         } else {
            return false;
         }
      }

      public void a(
         com.duelsenjoyer.client.util.QuadBatchRenderer var1,
         GuiGraphicsExtractor var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         int var11,
         int var12,
         int var13,
         int var14
      ) {
         if ((var11 | var12 | var13 | var14) >>> 24 != 0) {
            if (this.a(var3, var4) && this.a(var5, var6) && this.a(var7, var8) && this.a(var9, var10)) {
               var1.a(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
            } else if ((!(var3 < this.f_d) || !(var5 < this.f_d) || !(var7 < this.f_d) || !(var9 < this.f_d))
               && (!(var3 > this.f_f) || !(var5 > this.f_f) || !(var7 > this.f_f) || !(var9 > this.f_f))
               && (!(var4 < this.f_e) || !(var6 < this.f_e) || !(var8 < this.f_e) || !(var10 < this.f_e))
               && (!(var4 > this.f_g) || !(var6 > this.f_g) || !(var8 > this.f_g) || !(var10 > this.f_g))) {
               this.a(var1, var2, var3, var4, var11, var5, var6, var12, var7, var8, var13);
               this.a(var1, var2, var3, var4, var11, var7, var8, var13, var9, var10, var14);
            }
         }
      }

      private void a(
         com.duelsenjoyer.client.util.QuadBatchRenderer var1,
         GuiGraphicsExtractor var2,
         float var3,
         float var4,
         int var5,
         float var6,
         float var7,
         int var8,
         float var9,
         float var10,
         int var11
      ) {
         if ((var5 | var8 | var11) >>> 24 != 0) {
            float[] var12 = this.f_i;
            int var13 = 0;
            var13 = this.a(var12, var13, var3, var4, var5);
            var13 = this.a(var12, var13, var6, var7, var8);
            var13 = this.a(var12, var13, var9, var10, var11);
            float[] var14 = this.f_j;

            for (int var15 = 0; var15 < this.f_c && var13 > 0; var15++) {
               float var16 = this.f_a[var15];
               float var17 = this.f_b[var15];
               float var18 = this.f_a[(var15 + 1) % this.f_c];
               float var19 = this.f_b[(var15 + 1) % this.f_c];
               float var20 = var18 - var16;
               float var21 = var19 - var17;
               boolean var22 = true;

               for (int var23 = 0; var23 < var13; var23++) {
                  if (var20 * (var12[var23 * 6 + 1] - var17) - var21 * (var12[var23 * 6] - var16) < 0.0F) {
                     var22 = false;
                     break;
                  }
               }

               if (!var22) {
                  int var34 = 0;

                  for (int var24 = 0; var24 < var13; var24++) {
                     int var25 = (var24 + 1) % var13;
                     float var26 = var20 * (var12[var24 * 6 + 1] - var17) - var21 * (var12[var24 * 6] - var16);
                     float var27 = var20 * (var12[var25 * 6 + 1] - var17) - var21 * (var12[var25 * 6] - var16);
                     if (var26 >= 0.0F) {
                        var34 = this.a(var12, var24, var14, var34);
                     }

                     if (var26 >= 0.0F != var27 >= 0.0F) {
                        float var28 = var26 / (var26 - var27);
                        var34 = this.a(var12, var24, var25, var28, var14, var34);
                     }
                  }

                  float[] var35 = var12;
                  var12 = var14;
                  var14 = var35;
                  var13 = var34;
               }
            }

            if (var13 >= 3) {
               for (int var32 = 1; var32 + 1 < var13; var32 += 2) {
                  int var33 = Math.min(var32 + 2, var13 - 1);
                  var1.a(
                     var2,
                     var12[0],
                     var12[1],
                     var12[var32 * 6],
                     var12[var32 * 6 + 1],
                     var12[(var32 + 1) * 6],
                     var12[(var32 + 1) * 6 + 1],
                     var12[var33 * 6],
                     var12[var33 * 6 + 1],
                     a(var12, 0),
                     a(var12, var32),
                     a(var12, var32 + 1),
                     a(var12, var33)
                  );
               }
            }
         }
      }

      private int a(float[] var1, int var2, float var3, float var4, int var5) {
         int var6 = var2 * 6;
         var1[var6] = var3;
         var1[var6 + 1] = var4;
         var1[var6 + 2] = var5 >>> 24;
         var1[var6 + 3] = var5 >> 16 & 0xFF;
         var1[var6 + 4] = var5 >> 8 & 0xFF;
         var1[var6 + 5] = var5 & 0xFF;
         return var2 + 1;
      }

      private int a(float[] var1, int var2, float[] var3, int var4) {
         if ((var4 + 1) * 6 > var3.length) {
            return var4;
         }

         System.arraycopy(var1, var2 * 6, var3, var4 * 6, 6);
         return var4 + 1;
      }

      private int a(float[] var1, int var2, int var3, float var4, float[] var5, int var6) {
         if ((var6 + 1) * 6 > var5.length) {
            return var6;
         }

         int var7 = var6 * 6;

         for (int var8 = 0; var8 < 6; var8++) {
            float var9 = var1[var2 * 6 + var8];
            var5[var7 + var8] = var9 + (var1[var3 * 6 + var8] - var9) * var4;
         }

         return var6 + 1;
      }

      private static int a(float[] var0, int var1) {
         int var2 = var1 * 6;
         int var3 = Math.max(0, Math.min(255, Math.round(var0[var2 + 2])));
         int var4 = Math.max(0, Math.min(255, Math.round(var0[var2 + 3])));
         int var5 = Math.max(0, Math.min(255, Math.round(var0[var2 + 4])));
         int var6 = Math.max(0, Math.min(255, Math.round(var0[var2 + 5])));
         return var3 << 24 | var4 << 16 | var5 << 8 | var6;
      }
   }

   public interface I_b {
      int at(float var1, float var2);
   }
}
