package com.duelsenjoyer.client.util;

import java.util.ArrayList;
import java.util.List;

public final class PlaceHelper {
   public static final double f_a = 0.03;
   public static final double f_b = 0.99;
   public static final double f_c = 1.5;
   public static final double f_d = 0.125;
   public static final double f_e = 0.25;
   public static final double f_f = 0.1;
   public static final double f_g = 0.15625;
   public static final double f_h = 0.15;
   public static final double f_i = 0.0172275;

   private PlaceHelper() {
   }

   public static PlaceHelper.I_f a(PlaceHelper.I_a var0, PlaceHelper.I_d var1, PlaceHelper.I_i var2, PlaceHelper.I_c var3) {
      long var4 = System.nanoTime();
      PlaceHelper.I_g var6 = new PlaceHelper.I_g(var0, var2, var3);
      PlaceHelper.I_f var7 = var6.a(List.of(new PlaceHelper.I_b(var1, false, 0.0F, 0.0F)));
      var7.f_f = System.nanoTime() - var4;
      return var7;
   }

   public static PlaceHelper.I_f a(PlaceHelper.I_a var0, float var1, float var2, PlaceHelper.I_i var3, PlaceHelper.I_c var4) {
      long var5 = System.nanoTime();
      PlaceHelper.I_g var7 = new PlaceHelper.I_g(var0, var3, var4);
      PlaceHelper.I_f var8 = var7.a(List.of(new PlaceHelper.I_b(var7.a(var1, var2), true, var1, var2)));
      var8.f_f = System.nanoTime() - var5;
      return var8;
   }

   public static double[] a(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      return new double[]{-Math.sin(var2) * Math.cos(var4), -Math.sin(var4), Math.cos(var2) * Math.cos(var4)};
   }

   public static float[] a(double var0, double var2, double var4) {
      double var6 = Math.sqrt(var0 * var0 + var4 * var4);
      float var8 = (float)Math.toDegrees(Math.atan2(-var0, var4));
      float var9 = (float)Math.toDegrees(-Math.atan2(var2, var6));
      return new float[]{var8, var9};
   }

   public static double a(int var0) {
      return Math.max(0.0, Math.min(0.3, (var0 - 2) / 20.0));
   }

   public static boolean a(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22
   ) {
      double var24 = var6 - var0;
      double var26 = var8 - var2;
      double var28 = var10 - var4;
      double var30 = 1.0;
      boolean var32 = false;
      if (var24 > 1.0E-7) {
         double var33 = (var12 - var0) / var24;
         if (var33 > -1.0E-7 && var33 < var30 && a(var2 + var26 * var33, var4 + var28 * var33, var14, var16, var20, var22)) {
            var30 = var33;
            var32 = true;
         }
      } else if (var24 < -1.0E-7) {
         double var35 = (var18 - var0) / var24;
         if (var35 > -1.0E-7 && var35 < var30 && a(var2 + var26 * var35, var4 + var28 * var35, var14, var16, var20, var22)) {
            var30 = var35;
            var32 = true;
         }
      }

      if (var26 > 1.0E-7) {
         double var36 = (var14 - var2) / var26;
         if (var36 > -1.0E-7 && var36 < var30 && a(var0 + var24 * var36, var4 + var28 * var36, var12, var16, var18, var22)) {
            var30 = var36;
            var32 = true;
         }
      } else if (var26 < -1.0E-7) {
         double var37 = (var20 - var2) / var26;
         if (var37 > -1.0E-7 && var37 < var30 && a(var0 + var24 * var37, var4 + var28 * var37, var12, var16, var18, var22)) {
            var30 = var37;
            var32 = true;
         }
      }

      if (var28 > 1.0E-7) {
         double var38 = (var16 - var4) / var28;
         if (var38 > -1.0E-7 && var38 < var30 && a(var0 + var24 * var38, var2 + var26 * var38, var12, var14, var18, var20)) {
            var32 = true;
         }
      } else if (var28 < -1.0E-7) {
         double var39 = (var22 - var4) / var28;
         if (var39 > -1.0E-7 && var39 < var30 && a(var0 + var24 * var39, var2 + var26 * var39, var12, var14, var18, var20)) {
            var32 = true;
         }
      }

      return var32;
   }

   private static boolean a(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 > var4 - 1.0E-7 && var0 < var8 + 1.0E-7 && var2 > var6 - 1.0E-7 && var2 < var10 + 1.0E-7;
   }

   public static List<PlaceHelper.I_e> b(PlaceHelper.I_a var0, PlaceHelper.I_d var1, PlaceHelper.I_i var2, PlaceHelper.I_c var3) {
      ArrayList var4 = new ArrayList();

      for (int var5 = var3.f_b; var5 <= var3.f_c; var5++) {
         PlaceHelper.I_c var6 = new PlaceHelper.I_c();
         var6.f_a = var3.f_a;
         var6.f_b = var5;
         var6.f_c = var5;
         var6.f_d = var3.f_d;
         var6.f_e = var3.f_e;
         var6.f_f = var3.f_f;
         var6.f_g = var3.f_g;
         var6.f_h = var3.f_h;
         var6.f_i = var3.f_i;
         var6.f_j = var3.f_j;
         PlaceHelper.I_f var7 = a(var0, var1, var2, var6);
         if (var7.f_a != null) {
            var4.add(var7.f_a);
         }
      }

      return var4;
   }

   public static final class I_a {
      public double f_a;
      public double f_b;
      public double f_c;
      public double f_d;
      public double f_e;
      public double f_f;
      public boolean f_g;
      public double f_h = 0.6;
      public double f_i = 1.8;
      public double f_j = 1.62;
      public double f_k = 0.08;
      public boolean f_l;
      public double f_m;
      public double f_n;
      public double f_o;
      public double f_p;
   }

   private record I_b(PlaceHelper.I_d a, boolean b, float c, float d) {
   }

   public static final class I_c {
      public int f_a = 120;
      public int f_b = 1;
      public int f_c = 4;
      public int f_d = 24;
      public double f_e = 0.1;
      public PlaceHelper.I_h f_f = PlaceHelper.I_h.HIGHEST;
      public double f_g = 8.0;
      public boolean f_h;
      public int f_i = 4;
      public double f_j = 4.0;
   }

   public static final class I_d {
      public double f_a;
      public double f_b;
      public double f_c;
      public double f_d;
      public double f_e;
      public double f_f;
      public int f_g;

      public PlaceHelper.I_d a() {
         PlaceHelper.I_d var1 = new PlaceHelper.I_d();
         var1.f_a = this.f_a;
         var1.f_b = this.f_b;
         var1.f_c = this.f_c;
         var1.f_d = this.f_d;
         var1.f_e = this.f_e;
         var1.f_f = this.f_f;
         var1.f_g = this.f_g;
         return var1;
      }
   }

   public static final class I_e {
      public int f_a;
      public float f_b;
      public float f_c;
      public float f_d;
      public float f_e;
      public boolean f_f;
      public int f_g = -1;
      public double f_h;
      public double f_i;
      public double f_j;
      public double f_k;
      public double f_l;
      public double f_m;
      public double f_n;
      public double f_o;
      public double f_p;
      public double f_q;
      public double f_r;
      public double[] f_s = new double[0];
      public int f_t;
      double f_u;
   }

   public static final class I_f {
      public PlaceHelper.I_e f_a;
      public int f_b = -1;
      public double[] f_c = new double[0];
      public int f_d;
      public int f_e;
      public long f_f;
   }

   private static final class I_g {
      final PlaceHelper.I_a f_a;
      final PlaceHelper.I_i f_b;
      final PlaceHelper.I_c f_c;
      final int f_d;
      final double[] f_e;
      final double[] f_f;
      final double[] f_g;
      final double[] f_h;
      final double[] f_i;
      final double[] f_j;
      final boolean[] f_k;
      int f_l;
      private static final double[][] f_m = a();

      I_g(PlaceHelper.I_a var1, PlaceHelper.I_i var2, PlaceHelper.I_c var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = Math.max(8, var3.f_c + 2);
         this.f_e = new double[this.f_d];
         this.f_f = new double[this.f_d];
         this.f_g = new double[this.f_d];
         this.f_h = new double[this.f_d];
         this.f_i = new double[this.f_d];
         this.f_j = new double[this.f_d];
         this.f_k = new boolean[this.f_d];
         this.f_e[0] = var1.f_a;
         this.f_f[0] = var1.f_b;
         this.f_g[0] = var1.f_c;
         this.f_h[0] = var1.f_d;
         this.f_i[0] = var1.f_e;
         this.f_j[0] = var1.f_f;
         this.f_k[0] = var1.f_g;

         for (int var4 = 1; var4 < this.f_d; var4++) {
            this.a(var4);
         }
      }

      PlaceHelper.I_d a(float var1, float var2) {
         double[] var3 = PlaceHelper.a(var1, var2);
         PlaceHelper.I_d var4 = new PlaceHelper.I_d();
         var4.f_a = this.f_e[1];
         var4.f_b = this.f_f[1] + this.f_a.f_j - 0.1;
         var4.f_c = this.f_g[1];
         var4.f_d = var3[0] * 1.5 + (this.f_e[1] - this.f_e[0]);
         var4.f_e = var3[1] * 1.5 + (this.f_k[1] ? 0.0 : this.f_f[1] - this.f_f[0]);
         var4.f_f = var3[2] * 1.5 + (this.f_g[1] - this.f_g[0]);
         var4.f_g = 0;
         return var4;
      }

      void a(int var1) {
         double var2 = this.f_e[var1 - 1];
         double var4 = this.f_f[var1 - 1];
         double var6 = this.f_g[var1 - 1];
         double var8 = this.f_h[var1 - 1];
         double var10 = this.f_i[var1 - 1];
         double var12 = this.f_j[var1 - 1];
         boolean var14 = this.f_k[var1 - 1];
         if (Math.abs(var8) < 0.003) {
            var8 = 0.0;
         }

         if (Math.abs(var10) < 0.003) {
            var10 = 0.0;
         }

         if (Math.abs(var12) < 0.003) {
            var12 = 0.0;
         }

         var8 += var14 ? this.f_a.f_o : this.f_a.f_m;
         var12 += var14 ? this.f_a.f_p : this.f_a.f_n;
         double var15 = this.f_a.f_h * 0.5;
         double[] var17 = this.f_b.a(var2 - var15, var4, var6 - var15, var2 + var15, var4 + this.f_a.f_i, var6 + var15, var8, var10, var12);
         boolean var18 = Math.abs(var17[1] - var10) > 1.0E-9;
         boolean var19 = var18 && var10 < 0.0;
         var2 += var17[0];
         var4 += var17[1];
         var6 += var17[2];
         if (Math.abs(var17[0] - var8) > 1.0E-9) {
            var8 = 0.0;
         }

         if (Math.abs(var17[2] - var12) > 1.0E-9) {
            var12 = 0.0;
         }

         if (var18) {
            var10 = 0.0;
         }

         double var20 = var10 <= 0.0 && this.f_a.f_l ? Math.min(this.f_a.f_k, 0.01) : this.f_a.f_k;
         var10 = (var10 - var20) * 0.98;
         double var22 = var14 ? 0.546 : 0.91;
         this.f_e[var1] = var2;
         this.f_f[var1] = var4;
         this.f_g[var1] = var6;
         this.f_h[var1] = var8 * var22;
         this.f_i[var1] = var10;
         this.f_j[var1] = var12 * var22;
         this.f_k[var1] = var19;
      }

      PlaceHelper.I_f a(List<PlaceHelper.I_b> var1) {
         PlaceHelper.I_f var2 = new PlaceHelper.I_f();
         PlaceHelper.I_e var3 = null;
         boolean var4 = true;

         for (PlaceHelper.I_b var6 : var1) {
            int var7 = this.f_c.f_a;
            double[] var8 = new double[var7 + 1];
            double[] var9 = new double[var7 + 1];
            double[] var10 = new double[var7 + 1];
            PlaceHelper.I_d var11 = var6.a;
            var8[0] = var11.f_a;
            var9[0] = var11.f_b;
            var10[0] = var11.f_c;
            double var12 = var11.f_d;
            double var14 = var11.f_e;
            double var16 = var11.f_f;
            int var18 = var7;
            int var19 = -1;

            for (int var20 = 1; var20 <= var7; var20++) {
               var14 = (var14 - 0.03) * 0.99;
               var12 *= 0.99;
               var16 *= 0.99;
               double var21 = var8[var20 - 1] + var12;
               double var23 = var9[var20 - 1] + var14;
               double var25 = var10[var20 - 1] + var16;
               double[] var27 = this.f_b.a(var8[var20 - 1], var9[var20 - 1], var10[var20 - 1], var21, var23, var25);
               if (var27 != null) {
                  var8[var20] = var27[0];
                  var9[var20] = var27[1];
                  var10[var20] = var27[2];
                  var18 = var20;
                  var19 = var20;
                  break;
               }

               var8[var20] = var21;
               var9[var20] = var23;
               var10[var20] = var25;
            }

            if (var4) {
               var4 = false;
               var2.f_b = var19;
               var2.f_d = var18 + 1;
               var2.f_c = new double[var2.f_d * 3];

               for (int var28 = 0; var28 <= var18; var28++) {
                  var2.f_c[var28 * 3] = var8[var28];
                  var2.f_c[var28 * 3 + 1] = var9[var28];
                  var2.f_c[var28 * 3 + 2] = var10[var28];
               }
            }

            PlaceHelper.I_e var29 = this.a(var6, var8, var9, var10, var18, var19);
            if (var29 != null && (var3 == null || var29.f_u > var3.f_u)) {
               var3 = var29;
            }
         }

         var2.f_a = var3;
         var2.f_e = this.f_l;
         return var2;
      }

      private PlaceHelper.I_e a(PlaceHelper.I_b var1, double[] var2, double[] var3, double[] var4, int var5, int var6) {
         PlaceHelper.I_e var7 = null;
         int var8 = var1.a.f_g;

         for (int var9 = Math.max(1, this.f_c.f_b); var9 <= this.f_c.f_c && var9 < this.f_d; var9++) {
            double var10 = this.f_e[var9];
            double var12 = this.f_f[var9] + this.f_a.f_j;
            double var14 = this.f_g[var9];
            double var16 = this.f_e[var9] - this.f_e[var9 - 1];
            double var18 = this.f_k[var9] ? 0.0 : this.f_f[var9] - this.f_f[var9 - 1];
            double var20 = this.f_g[var9] - this.f_g[var9 - 1];

            for (int var22 = 1; var22 <= this.f_c.f_d && var9 + var22 <= var5; var22++) {
               double var23 = var10 + var22 * var16;
               double var25 = var12 + var22 * var18 - 0.15 + 0.15625;
               double var27 = var14 + var22 * var20;
               double var29 = 1.5 * var22;
               int var31 = Math.max(1, var9 + var22 - 3);
               int var32 = Math.min(var5, var9 + var22 + 3);

               for (int var33 = var31; var33 <= var32; var33++) {
                  double var34 = var2[var33 - 1] - var23;
                  double var36 = var3[var33 - 1] - var25;
                  double var38 = var4[var33 - 1] - var27;
                  double var40 = var2[var33] - var2[var33 - 1];
                  double var42 = var3[var33] - var3[var33 - 1];
                  double var44 = var4[var33] - var4[var33 - 1];
                  double var46 = var40 * var40 + var42 * var42 + var44 * var44;
                  if (!(var46 < 1.0E-9)) {
                     double var48 = 2.0 * (var34 * var40 + var36 * var42 + var38 * var44);
                     double var50 = var34 * var34 + var36 * var36 + var38 * var38 - var29 * var29;
                     double var52 = var48 * var48 - 4.0 * var46 * var50;
                     if (!(var52 < 0.0)) {
                        double var54 = Math.sqrt(var52);

                        for (int var56 = -1; var56 <= 1; var56 += 2) {
                           double var57 = (-var48 + var56 * var54) / (2.0 * var46);
                           if (!(var57 < 0.0) && !(var57 > 1.0)) {
                              float[] var59 = PlaceHelper.a(var34 + var40 * var57, var36 + var42 * var57, var38 + var44 * var57);
                              PlaceHelper.I_e var60 = this.a(var1, var2, var3, var4, var5, var9, var59[0], var59[1], var10, var12, var14, var16, var18, var20, var8);
                              this.f_l++;
                              if (var60 != null && (var7 == null || var60.f_u > var7.f_u)) {
                                 var7 = var60;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var7;
      }

      private static double[][] a() {
         double[][] var0 = new double[15][];
         var0[0] = new double[]{0.0, 0.0, 0.0};
         int var1 = 1;

         for (int var2 = 0; var2 < 3; var2++) {
            for (int var3 = -1; var3 <= 1; var3 += 2) {
               double[] var4 = new double[3];
               var4[var2] = var3;
               var0[var1++] = var4;
            }
         }

         double var7 = 1.0 / Math.sqrt(3.0);

         for (int var8 = -1; var8 <= 1; var8 += 2) {
            for (int var5 = -1; var5 <= 1; var5 += 2) {
               for (int var6 = -1; var6 <= 1; var6 += 2) {
                  var0[var1++] = new double[]{var8 * var7, var5 * var7, var6 * var7};
               }
            }
         }

         return var0;
      }

      private boolean a(
         double[] var1,
         double[] var2,
         double[] var3,
         int var4,
         int var5,
         double var6,
         double var8,
         double var10,
         double var12,
         double var14,
         double var16,
         int var18,
         double var19,
         double var21,
         double var23
      ) {
         double var25 = var6 + var12 * var18 + var19;
         double var27 = var8 + var14 * var18 - 0.15 + 0.15625 + var21;
         double var29 = var10 + var16 * var18 + var23;
         double var31 = 0.15625 + PlaceHelper.a(var5 + var4 - 1);
         return PlaceHelper.a(
            var1[var4 - 1],
            var2[var4 - 1],
            var3[var4 - 1],
            var1[var4],
            var2[var4],
            var3[var4],
            var25 - var31,
            var27 - var31,
            var29 - var31,
            var25 + var31,
            var27 + var31,
            var29 + var31
         );
      }

      private PlaceHelper.I_e a(
         PlaceHelper.I_b var1,
         double[] var2,
         double[] var3,
         double[] var4,
         int var5,
         int var6,
         float var7,
         float var8,
         double var9,
         double var11,
         double var13,
         double var15,
         double var17,
         double var19,
         int var21
      ) {
         double[] var22 = PlaceHelper.a(var7, var8);
         double var23 = var22[0] * 1.5 + var15;
         double var25 = var22[1] * 1.5 + var17;
         double var27 = var22[2] * 1.5 + var19;
         int var29 = -1;

         for (int var30 = Math.max(1, var6); var30 <= var5 && var30 - var6 <= this.f_c.f_d + 1; var30++) {
            if (this.a(var2, var3, var4, var30, var21, var9, var11, var13, var23, var25, var27, var30 - var6, 0.0, 0.0, 0.0)) {
               var29 = var30;
               break;
            }
         }

         if (var29 >= 0 && var29 != var6) {
            int var54 = var29 - var6;
            double var31 = var9 + var23 * var54;
            double var33 = var11 + var25 * var54;
            double var35 = var13 + var27 * var54;
            if (this.f_b.a(var9, var11, var13, var31, var33, var35) != null) {
               return null;
            }

            double var37 = var2[var29 - 1] - this.f_a.f_a;
            double var39 = var3[var29 - 1] - this.f_a.f_b;
            double var41 = var4[var29 - 1] - this.f_a.f_c;
            if (var37 * var37 + var39 * var39 + var41 * var41 < this.f_c.f_j * this.f_c.f_j) {
               return null;
            }

            int var43 = var6 < this.f_c.f_i ? var21 + var29 : 0;
            double var44 = 0.01055 * Math.sqrt((double)var54 * var54 + (double)var43 * var43) * (1.0 + 4.0 * this.f_c.f_e);
            int var46 = 0;

            for (double[] var50 : f_m) {
               if (this.a(
                  var2, var3, var4, var5, var21, var6, var29, var9, var11, var13, var23, var25, var27, 0, var50[0] * var44, var50[1] * var44, var50[2] * var44
               )) {
                  var46++;
               }
            }

            double var55 = (double)var46 / f_m.length;
            if (var55 < 0.7) {
               return null;
            }

            boolean var56 = var1.b && var6 == 1 && this.f_c.f_h;
            double var57 = 1.0;
            if (!var56) {
               int var52 = 0;

               for (int var53 = -1; var53 <= 1; var53 += 2) {
                  if (this.a(var2, var3, var4, var5, var21, var6, var29, var9, var11, var13, var23, var25, var27, var53, 0.0, 0.0, 0.0)) {
                     var52++;
                  }
               }

               var57 = var52 / 2.0;
            }

            PlaceHelper.I_e var58 = new PlaceHelper.I_e();
            var58.f_a = var6;
            var58.f_b = var7;
            var58.f_c = var8;
            var58.f_f = var1.b;
            var58.f_d = var1.c;
            var58.f_e = var1.d;
            var58.f_g = var29;
            var58.f_h = var55;
            var58.f_i = var57;
            var58.f_j = var9;
            var58.f_k = var11;
            var58.f_l = var13;
            var58.f_m = var31;
            var58.f_n = var33;
            var58.f_o = var35;
            var58.f_p = var2[var29 - 1];
            var58.f_q = var3[var29 - 1];
            var58.f_r = var4[var29 - 1];
            var58.f_t = var29 + 1;
            var58.f_s = new double[var58.f_t * 3];

            for (int var59 = 0; var59 <= var29; var59++) {
               var58.f_s[var59 * 3] = var2[var59];
               var58.f_s[var59 * 3 + 1] = var3[var59];
               var58.f_s[var59 * 3 + 2] = var4[var59];
            }

            var58.f_u = this.a(var58, var54);
            return var58;
         } else {
            return null;
         }
      }

      private boolean a(
         double[] var1,
         double[] var2,
         double[] var3,
         int var4,
         int var5,
         int var6,
         int var7,
         double var8,
         double var10,
         double var12,
         double var14,
         double var16,
         double var18,
         int var20,
         double var21,
         double var23,
         double var25
      ) {
         for (int var27 = Math.max(var6 + 1, var7 - 3); var27 <= Math.min(var4, var7 + 3); var27++) {
            int var28 = var27 - var6 + var20;
            if (var28 >= 1 && this.a(var1, var2, var3, var27, var5, var8, var10, var12, var14, var16, var18, var28, var21, var23, var25)) {
               return true;
            }
         }

         return false;
      }

      private double a(PlaceHelper.I_e var1, int var2) {
         double var3 = switch (this.f_c.f_f) {
            case HIGHEST -> var1.f_q;
            case SOONEST -> -var1.f_g * 0.5;
            case DISTANCE -> {
               double var5 = var1.f_p - this.f_a.f_a;
               double var7 = var1.f_r - this.f_a.f_c;
               yield -Math.abs(Math.sqrt(var5 * var5 + var7 * var7) - this.f_c.f_g);
            }
         };
         return var3 + 6.0 * var1.f_h + 4.0 * var1.f_i - 0.02 * var2;
      }
   }

   public enum I_h {
      HIGHEST,
      SOONEST,
      DISTANCE;
   }

   public interface I_i {
      double[] a(double var1, double var3, double var5, double var7, double var9, double var11);

      double[] a(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17);
   }
}
