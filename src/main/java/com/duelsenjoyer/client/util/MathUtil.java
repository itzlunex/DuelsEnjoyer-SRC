package com.duelsenjoyer.client.util;

public final class MathUtil {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;
   public static final double f_e = 5.0E7;
   private static final double f_x = 10.0;
   public boolean f_f;
   public double f_g;
   public double f_h;
   public double f_i;
   public long f_j;
   public double f_k;
   public double f_l;
   public double f_m;
   public boolean f_n;
   public boolean f_o;
   public boolean f_p;
   public long f_q;
   public long f_r;
   public boolean f_s;
   public double f_t;
   public int f_u = 3;
   public double f_v = 0.08;
   public int f_w;

   public void a(
      long var1, double var3, double var5, double var7, boolean var9, int var10, double var11, double var13, double var15, double var17, double var19
   ) {
      int var21 = this.f_u;
      this.f_u = var10;
      this.f_v = var11;
      if (!this.f_f) {
         this.f_f = true;
         this.f_g = var3;
         this.f_h = var5;
         this.f_i = var7;
         this.f_j = var1;
         this.f_k = this.f_l = this.f_m = 0.0;
         this.f_o = var9;
         this.f_p = false;
         this.f_w++;
      } else {
         boolean var22 = var9 && !this.f_o;
         if (this.f_p && var1 - this.f_q > 2.0E9) {
            this.f_p = false;
         }

         this.f_o = var9;
         if (var9) {
            this.f_r = var1;
         }

         if (var22) {
            this.f_p = true;
            this.f_q = var1;
            this.f_t = var19;
         }

         double var23 = var3 - this.f_g;
         double var25 = var5 - this.f_h;
         double var27 = var7 - this.f_i;
         double var29 = var23 * var23 + var25 * var25 + var27 * var27;
         boolean var31 = var29 > 1.0E-8;
         if (!var31 && !var22) {
            if (var1 - this.f_j > (this.f_n ? 6.0 : 3.6) * 5.0E7) {
               this.f_n = false;
               if (this.f_k != 0.0 || this.f_l != 0.0 || this.f_m != 0.0) {
                  this.f_k = this.f_l = this.f_m = 0.0;
                  this.f_w++;
               }
            }
         } else {
            if (var31) {
               double var32 = (var1 - this.f_j) / 5.0E7;
               int var34 = var32 < 1.4 ? 1 : (var32 <= 2.8 ? 2 : (int)Math.min(20L, Math.round(var32)));
               double var35 = Math.sqrt(var29);
               if (var35 > 10.0 * var34) {
                  this.f_k = this.f_l = this.f_m = 0.0;
               } else if (var10 == 0) {
                  double var37 = 0.91;
                  double var39 = var34 == 1 ? 1.0 : Math.pow(var37, var34 - 1) * (1.0 - var37) / (1.0 - Math.pow(var37, var34));
                  this.f_k = var23 * var39;
                  this.f_m = var27 * var39;
                  if (var34 == 2) {
                     double var41 = (var25 + var11 * 0.98) / 1.98;
                     this.f_l = var25 - var41;
                  } else {
                     this.f_l = var25 / var34 - var11 * 0.98 * (var34 - 1) * 0.5;
                  }
               } else if (var10 == 1) {
                  double var48 = 0.8;
                  double var51 = var34 == 1 ? 1.0 : Math.pow(var48, var34 - 1) * (1.0 - var48) / (1.0 - Math.pow(var48, var34));
                  this.f_k = var23 * var51;
                  this.f_l = var25 * var51;
                  this.f_m = var27 * var51;
               } else {
                  this.f_k = var23 / var34;
                  this.f_l = var25 / var34;
                  this.f_m = var27 / var34;
               }

               this.f_g = var3;
               this.f_h = var5;
               this.f_i = var7;
               this.f_j = var1;
               this.f_n = false;
               this.f_w++;
               if (!var22 && var10 != 3 && (var9 || this.f_s)) {
                  double var49 = this.a();
                  double var52 = Math.sqrt(this.f_k * this.f_k + this.f_m * this.f_m);
                  double var54 = (var1 - this.f_q) / 5.0E7;
                  double var43 = this.f_p ? 1.15 * this.f_t * Math.pow(0.98, Math.max(0.0, var54 - 2.0)) + 0.5 : 0.0;
                  if (var49 > 1.3 && (var52 > 1.0 || this.f_l > 1.0) && (!this.f_p || !(var54 < 1.5)) && var49 > var43) {
                     this.f_p = true;
                     this.f_q = var1 - 75000000L;
                     this.f_r = var1;
                     this.f_t = Math.max(1.5, Math.min(4.0, var49));
                  }
               }
            }

            if (this.f_p && !(this.f_t <= 0.0)) {
               double var45 = (var1 - this.f_q) / 5.0E7;
               double var46 = Math.sqrt(this.f_k * this.f_k + this.f_l * this.f_l + this.f_m * this.f_m);
               if (var45 < 1.5 && var9) {
                  if (var46 < 0.6 * this.f_t) {
                     double var47 = Math.sqrt(var29);
                     double var50 = var21 == 2 && var25 > 0.6 ? var25 - 1.2 : var25;
                     double var53 = Math.sqrt(var23 * var23 + var50 * var50 + var27 * var27);
                     if (var31 && var53 > 0.75) {
                        double var55 = this.f_t / var53;
                        this.f_k = var23 * var55;
                        this.f_l = var50 * var55;
                        this.f_m = var27 * var55;
                        this.f_n = false;
                     } else {
                        this.f_k = var13 * this.f_t;
                        this.f_l = var15 * this.f_t;
                        this.f_m = var17 * this.f_t;
                        this.f_n = true;
                        this.f_j = var1;
                     }

                     this.f_w++;
                  }
               } else if (var31 && var46 > 1.0E-6 && var10 != 2) {
                  double var36 = var10 == 0 && var9 ? 0.7 * this.f_t * Math.pow(0.91, var45 + 1.0) : 0.0;
                  if (var46 < 0.5 * var36) {
                     var36 = 0.0;
                  }

                  double var38 = 1.15 * this.f_t * Math.pow(var10 == 1 ? 0.9 : 0.98, Math.max(0.0, var45 - 2.0)) + 0.5;
                  double var40 = Math.max(var36, Math.min(var38, var46));
                  if (var40 != var46) {
                     double var42 = var40 / var46;
                     this.f_k *= var42;
                     this.f_l *= var42;
                     this.f_m *= var42;
                  }
               }
            }
         }
      }
   }

   public double a() {
      return Math.sqrt(this.f_k * this.f_k + this.f_l * this.f_l + this.f_m * this.f_m);
   }

   public double a(long var1) {
      return Math.max(0.0, (var1 - this.f_j) / 5.0E7);
   }

   public void a(int var1, MathUtil.I_a var2, double[] var3, double[] var4, double[] var5) {
      double var6 = this.f_g;
      double var8 = this.f_h;
      double var10 = this.f_i;
      double var12 = this.f_k;
      double var14 = this.f_l;
      double var16 = this.f_m;
      int var18 = this.f_u;
      double[] var19 = new double[3];
      boolean var20 = this.f_p && (this.f_o || this.a() > 0.8);
      var3[0] = var6;
      var4[0] = var8;
      var5[0] = var10;

      for (int var21 = 1; var21 <= var1; var21++) {
         if (var21 == 1 && this.f_n) {
            if (var18 == 2) {
               var18 = 0;
               var19[0] = 0.0;
               var19[1] = 1.2;
               var19[2] = 0.0;
               if (var2 != null) {
                  var2.clip(var6, var8, var10, var19);
               }

               var8 += var19[1];
            }
         } else if (var18 == 0) {
            var12 *= 0.91;
            var14 = (var14 - this.f_v) * 0.98;
            var16 *= 0.91;
         } else if (var18 == 1) {
            var12 *= 0.8;
            var14 = (var14 - 0.005) * 0.8;
            var16 *= 0.8;
         } else if (var18 == 2) {
            var14 = 0.0;
            if (var20) {
               var12 *= 0.546;
               var16 *= 0.546;
            }
         }

         var19[0] = var12;
         var19[1] = var14;
         var19[2] = var16;
         if (var2 != null) {
            var2.clip(var6, var8, var10, var19);
            if (var19[1] != var14) {
               if (var14 < 0.0 && var18 == 0) {
                  var18 = 2;
               }

               var14 = 0.0;
            }

            if (var19[0] != var12) {
               var12 = 0.0;
            }

            if (var19[2] != var16) {
               var16 = 0.0;
            }
         }

         var6 += var19[0];
         var8 += var19[1];
         var10 += var19[2];
         var3[var21] = var6;
         var4[var21] = var8;
         var5[var21] = var10;
      }
   }

   public static double[] a(
      double[] var0, double[] var1, double[] var2, int var3, double var4, double var6, double var8, double var10, double var12, double var14, double var16
   ) {
      var4 = Math.max(0.0, Math.min(var4, var3));
      var6 = Math.max(var4, Math.min(var6, var3));
      double var18 = 1.7976931348623157E308;
      double var20 = var4;
      int var22 = Math.max(1, (int)Math.ceil((var6 - var4) / 0.125));

      for (int var23 = 0; var23 <= var22; var23++) {
         double var24 = var4 + (var6 - var4) * var23 / var22;
         int var26 = var3 == 0 ? 0 : Math.min(var3 - 1, (int)Math.floor(var24));
         double var27 = var3 == 0 ? 0.0 : var24 - var26;
         int var29 = Math.min(var3, var26 + 1);
         double var30 = var0[var26] + (var0[var29] - var0[var26]) * var27;
         double var32 = var1[var26] + (var1[var29] - var1[var26]) * var27;
         double var34 = var2[var26] + (var2[var29] - var2[var26]) * var27;
         double var36 = Math.max(0.0, Math.max(var30 - var14 - var8, var8 - (var30 + var14)));
         double var38 = Math.max(0.0, Math.max(var32 - var10, var10 - (var32 + var16)));
         double var40 = Math.max(0.0, Math.max(var34 - var14 - var12, var12 - (var34 + var14)));
         double var42 = Math.sqrt(var36 * var36 + var38 * var38 + var40 * var40);
         if (var42 < var18) {
            var18 = var42;
            var20 = var24;
         }
      }

      return new double[]{var18, var20};
   }

   public interface I_a {
      void clip(double var1, double var3, double var5, double[] var7);
   }
}
