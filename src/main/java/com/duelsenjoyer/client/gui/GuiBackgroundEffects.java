package com.duelsenjoyer.client.gui;

import java.util.Arrays;

public final class GuiBackgroundEffects {
   public static final int f_a = 22;
   private final int f_b;
   private final int f_c;
   private final float f_d;
   private final float f_e;
   private final float f_f;
   private final float f_g;
   private final float[] f_h;
   private final float[] f_i;
   private final float[] f_j;
   private final float[] f_k;
   private final float[] f_l;
   private final float[] f_m;
   private final float[] f_n;
   private final float[] f_o;
   private final float[] f_p;
   private float[] f_q = new float[64];
   private boolean f_r;
   private final int f_s;
   private final int f_t;
   private final GuiBackgroundEffects.I_b f_u = new GuiBackgroundEffects.I_b();
   private float[] f_v = new float[0];
   private float[] f_w = new float[0];
   private float[] f_x = new float[0];
   private int f_y;
   private float[] f_z = new float[64];
   private float[] f_A = new float[64];
   private int f_B;

   private GuiBackgroundEffects(int var1, int var2, float var3, float var4, int var5, int var6) {
      this.f_b = var1;
      this.f_c = var2;
      this.f_e = var3;
      this.f_f = var4;
      this.f_d = var1 / var3;
      this.f_g = var4 / 400.0F;
      int var7 = var1 * var2;
      this.f_h = new float[var7];
      this.f_i = new float[var7];
      this.f_j = new float[var7];
      this.f_k = new float[var7];
      this.f_l = new float[var7];
      this.f_m = new float[var7];
      this.f_n = new float[var7];
      this.f_o = new float[var7];
      this.f_p = new float[var7];
      this.f_s = var5 & 16777215;
      this.f_t = var6 & 16777215;
   }

   public static GuiBackgroundEffects.I_b a(String var0, int var1, int var2, float var3, float var4, float var5, int var6, int var7) {
      GuiBackgroundEffects var8 = new GuiBackgroundEffects(Math.max(8, var1), Math.max(8, var2), var3, var4, var6, var7);
      switch (var0) {
         case "Snowfall":
            var8.a();
            break;
         case "Aurora":
            var8.b();
            break;
         case "Synthwave":
            var8.c();
            break;
         case "Rain":
            var8.d();
            break;
         case "Autumn":
            var8.e();
            break;
         case "Haunted":
            var8.f();
            break;
         case "DeepSea":
            var8.g();
            break;
         case "Sakura":
            var8.h();
            break;
         case "Fireworks":
            var8.i();
            break;
         case "Summer":
            var8.j();
            break;
         case "Stardust":
            var8.k();
            break;
         case "Dreamscape":
            var8.l();
            break;
         case "Media":
            var8.m();
      }

      var8.a(0.0F);
      return var8.b(var5);
   }

   private void a() {
      int var1 = b(this.f_s, 16777215, 0.72F);
      int var2 = b(b(this.f_s, 4177786, 0.45F), 16777215, 0.25F);
      this.f_r = true;
      this.b(this.f_e * 0.17F, this.f_f * 0.24F, 70.0F * this.f_g, 16777215, 0.1F);
      this.f_r = false;
      this.a(
         var1x -> this.f_f * 0.74F + c(var1x * 0.011F / this.f_g + 1.0F) * 14.0F * this.f_g + c(var1x * 0.029F / this.f_g) * 5.0F * this.f_g,
         var1,
         0.085F,
         130.0F * this.f_g,
         0.25F
      );

      for (int var3 = 0; var3 < 12; var3++) {
         float var4 = this.f_e * (0.03F + 0.085F * var3 + 0.03F * a(var3, 1));
         if (!(Math.abs(var4 - this.f_e * 0.6F) < 80.0F * this.f_g)) {
            float var5 = (34.0F + 30.0F * a(var3, 2)) * this.f_g;
            this.a(var4, this.f_f * 0.76F + c(var4 * 0.011F / this.f_g + 1.0F) * 14.0F * this.f_g, var5, var5 * 0.26F, var2, 0.075F);
         }
      }

      this.a(2.6F * this.f_g);
      float var23 = this.f_e * 0.6F;
      float var24 = this.f_f * 0.915F;
      float var25 = this.f_f * 0.215F;
      this.a(var23 - 6.0F * this.f_g, var24 - 16.0F * this.f_g, var23 + 6.0F * this.f_g, var24 + 4.0F * this.f_g, b(this.f_s, 12618330, 0.5F), 0.13F, 0.13F);
      byte var6 = 6;
      float var7 = var24 - 14.0F * this.f_g - var25;

      for (int var8 = var6 - 1; var8 >= 0; var8--) {
         float var9 = var25 + var7 * var8 / var6 * 0.86F;
         float var10 = var25 + var7 * (var8 + 1.75F) / (var6 + 0.75F);
         float var11 = (20.0F + 15.5F * var8) * this.f_g;
         this.a(var23, var9, var10, var11, 4 + var8, var2, 0.17F, 0.115F);
      }

      float var26 = this.f_e * 0.3F;
      float var27 = this.f_f * 0.9F;
      this.b(var26, var27 - 13.0F * this.f_g, 15.0F * this.f_g, 14.0F * this.f_g, var1, 0.12F, 0.1F);
      this.b(var26, var27 - 33.0F * this.f_g, 10.5F * this.f_g, 10.0F * this.f_g, var1, 0.12F, 0.11F);
      this.b(var26, var27 - 48.5F * this.f_g, 7.5F * this.f_g, 7.5F * this.f_g, var1, 0.13F, 0.12F);
      this.a(var26 - 9.0F * this.f_g, var27 - 57.0F * this.f_g, var26 + 9.0F * this.f_g, var27 - 55.0F * this.f_g, this.f_t, 0.16F, 0.16F);
      this.a(var26 - 5.5F * this.f_g, var27 - 68.0F * this.f_g, var26 + 5.5F * this.f_g, var27 - 56.0F * this.f_g, this.f_t, 0.16F, 0.16F);
      this.a(
         var26 + 9.0F * this.f_g, var27 - 36.0F * this.f_g, var26 + 24.0F * this.f_g, var27 - 46.0F * this.f_g, 1.4F * this.f_g, 0.9F * this.f_g, var1, 0.12F
      );
      this.a(
         var26 - 9.0F * this.f_g, var27 - 36.0F * this.f_g, var26 - 23.0F * this.f_g, var27 - 43.0F * this.f_g, 1.4F * this.f_g, 0.9F * this.f_g, var1, 0.12F
      );
      float[] var28 = new float[]{-62.0F, -40.0F, 46.0F, 70.0F};
      float[] var29 = new float[]{15.0F, 11.0F, 13.0F, 10.0F};

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = var23 + var28[var12] * this.f_g;
         float var14 = var29[var12] * this.f_g;
         int var15 = var12 % 2 == 0 ? this.f_t : b(this.f_s, 16777215, 0.3F);
         this.a(var13 - var14, var24 - var14 * 1.5F, var13 + var14, var24 + 3.0F * this.f_g, var15, 0.15F, 0.12F);
         this.a(var13 - var14 * 0.16F, var24 - var14 * 1.5F, var13 + var14 * 0.16F, var24 + 3.0F * this.f_g, 16777215, 0.2F, 0.16F);
         this.b(var13 - var14 * 0.35F, var24 - var14 * 1.65F, var14 * 0.36F, var14 * 0.26F, 16777215, 0.2F, 0.2F);
         this.b(var13 + var14 * 0.35F, var24 - var14 * 1.65F, var14 * 0.36F, var14 * 0.26F, 16777215, 0.2F, 0.2F);
      }

      this.a(var1x -> this.f_f * 0.925F + c(var1x * 0.017F / this.f_g + 2.0F) * 5.0F * this.f_g, var1, 0.12F, 60.0F * this.f_g, 0.5F);
      this.a(1.25F * this.f_g);
      int[] var30 = new int[]{this.f_t, 16777215, b(this.f_t, 16765562, 0.6F), b(this.f_s, 16777215, 0.55F)};
      int var31 = 0;

      for (int var32 = 0; var32 < var6; var32++) {
         float var34 = var25 + var7 * (var32 + 1.75F) / (var6 + 0.75F) - 9.0F * this.f_g;
         float var16 = (20.0F + 15.5F * var32) * this.f_g * 0.8F;
         this.b(
            var23 - var16,
            var34 - 7.0F * this.f_g,
            var23,
            var34 + 9.0F * this.f_g,
            var23 + var16,
            var34 - 3.0F * this.f_g,
            1.1F * this.f_g,
            1.1F * this.f_g,
            b(this.f_t, 16769704, 0.5F),
            0.2F
         );
         int var17 = 2 + var32;

         for (int var18 = 0; var18 < var17; var18++) {
            float var19 = (var18 + 0.5F + 0.3F * (a(var32 * 9 + var18, 5) - 0.5F)) / var17;
            float var20 = var23 - var16 + 2.0F * var16 * var19;
            float var21 = var34
               - 7.0F * this.f_g * (1.0F - var19) * (1.0F - var19)
               - 3.0F * this.f_g * var19 * var19
               + 16.0F * this.f_g * var19 * (1.0F - var19)
               + 3.0F * this.f_g;
            int var22 = var30[(var32 + var18 * 3 + var31) % var30.length];
            this.b(var20, var21, 2.9F * this.f_g, 2.9F * this.f_g, var22, 0.34F, 0.28F);
            if ((var32 + var18) % 2 == 0) {
               this.a(var20, var21, 5.5F * this.f_g, var22);
            }
         }

         var31++;
      }

      int var33 = b(this.f_t, 16771494, 0.65F);
      this.a(var23, var25 - 3.0F * this.f_g, 11.0F * this.f_g, 4.6F * this.f_g, 5, -1.5708F, var33, 0.42F);
      this.a(var23, var25 - 3.0F * this.f_g, 13.0F * this.f_g, var33);
      this.a(0.8F * this.f_g);
      this.f_r = true;
      this.b(var23, var25 - 3.0F * this.f_g, 34.0F * this.f_g, var33, 0.16F);
      this.b(var23, this.f_f * 0.62F, 120.0F * this.f_g, var2, 0.05F);
   }

   private void b() {
      int var1 = b(this.f_s, 16777215, 0.55F);
      int var2 = b(this.f_t, 16777215, 0.35F);
      this.a(var1x -> this.f_f * 0.5F + a(var1x / this.f_g, 0.012F, 3.1F) * 60.0F * this.f_g, var2, 0.075F, 190.0F * this.f_g, 0.2F);
      this.a(3.2F * this.f_g);
      GuiBackgroundEffects.I_a var3 = var1x -> this.f_f * 0.63F + a(var1x / this.f_g + 300.0F, 0.0085F, 1.2F) * 85.0F * this.f_g;
      this.a(var3, var1, 0.115F, 150.0F * this.f_g, 0.25F);
      this.a(var3, 16777215, 0.1F, 14.0F * this.f_g, 0.0F);
      this.a(1.7F * this.f_g);
      int var4 = b(this.f_s, 16777215, 0.3F);

      for (int var5 = 0; var5 < 46; var5++) {
         float var6 = this.f_e * (var5 + a(var5, 7)) / 46.0F;
         float var7 = (22.0F + 26.0F * a(var5, 8)) * this.f_g * (0.8F + 0.4F * c(var6 * 0.01F));
         this.a(var6, this.f_f * 0.955F + 4.0F * this.f_g * a(var5, 9), var7, var7 * 0.24F, var4, 0.13F);
      }

      float var11 = this.f_e * 0.64F;
      float var12 = this.f_f * 0.925F;
      this.a(var11 - 17.0F * this.f_g, var12 - 15.0F * this.f_g, var11 + 17.0F * this.f_g, var12, var4, 0.17F, 0.17F);
      this.a(
         var4,
         0.18F,
         0.18F,
         var11 - 22.0F * this.f_g,
         var12 - 14.0F * this.f_g,
         var11,
         var12 - 31.0F * this.f_g,
         var11 + 22.0F * this.f_g,
         var12 - 14.0F * this.f_g
      );
      this.a(var11 + 8.0F * this.f_g, var12 - 33.0F * this.f_g, var11 + 13.0F * this.f_g, var12 - 20.0F * this.f_g, var4, 0.17F, 0.17F);
      this.a(var1x -> this.f_f * 0.95F + c(var1x * 0.02F / this.f_g) * 2.5F * this.f_g, var4, 0.13F, 40.0F * this.f_g, 0.6F);
      this.a(1.1F * this.f_g);
      int var13 = 16765066;
      this.a(var11 - 9.0F * this.f_g, var12 - 11.0F * this.f_g, var11 - 2.0F * this.f_g, var12 - 4.0F * this.f_g, var13, 0.42F, 0.42F);
      this.a(var11 - 5.5F * this.f_g, var12 - 7.5F * this.f_g, 7.0F * this.f_g, var13);

      for (int var8 = 0; var8 < 9; var8++) {
         float var9 = this.f_e * (0.08F + 0.84F * a(var8, 11));
         float var10 = this.f_f * (0.1F + 0.26F * a(var8, 12));
         this.b(var9, var10, 1.1F * this.f_g, 1.1F * this.f_g, 16777215, 0.3F, 0.3F);
         if (var8 < 6) {
            this.a(var9, var10, 3.6F * this.f_g, b(this.f_s, 16777215, 0.7F));
         }
      }

      this.a(0.7F * this.f_g);
      this.f_r = true;
      this.b(var11 - 5.5F * this.f_g, var12 - 7.5F * this.f_g, 22.0F * this.f_g, var13, 0.13F);
   }

   private void c() {
      float var1 = this.f_e * 0.6F;
      float var2 = this.f_f * 0.6F;
      float var3 = 104.0F * this.f_g;
      this.f_r = true;
      this.b(var1, var2, var3 * 2.1F, this.f_t, 0.07F);
      this.f_r = false;
      int var4 = Math.max(0, (int)((var1 - var3) * this.f_d));
      int var5 = Math.min(this.f_b - 1, (int)((var1 + var3) * this.f_d) + 1);
      int var6 = Math.max(0, (int)((var2 - var3) * this.f_d));
      int var7 = Math.min(this.f_c - 1, (int)((var2 + var3) * this.f_d) + 1);

      for (int var8 = var6; var8 <= var7; var8++) {
         float var9 = (var8 + 0.5F) / this.f_d;
         float var10 = (var9 - (var2 - var3)) / (2.0F * var3);
         if (var10 > 0.45F) {
            float var11 = (var10 - 0.45F) / 0.55F;
            float var12 = var11 * 6.0F;
            if (var12 - (float)Math.floor(var12) < 0.22F + 0.38F * var11) {
               continue;
            }
         }

         for (int var19 = var4; var19 <= var5; var19++) {
            float var23 = (var19 + 0.5F) / this.f_d;
            float var13 = (float)Math.sqrt((var23 - var1) * (var23 - var1) + (var9 - var2) * (var9 - var2));
            float var14 = d((var3 - var13) * this.f_d + 0.5F);
            if (var14 > 0.0F) {
               this.a(var8 * this.f_b + var19, b(b(this.f_t, 16769162, 0.55F), this.f_s, d(var10 * 1.15F)), (0.2F - 0.07F * var10) * var14);
            }
         }
      }

      this.a(1.5F * this.f_g);
      int var15 = b(this.f_s, 16777215, 0.25F);
      this.a(
         var2x -> this.f_f * 0.8F
            - Math.max(0.0F, Math.abs(var2x - var1) / this.f_g - 150.0F) * 0.42F * this.f_g * (0.55F + 0.45F * a(var2x / this.f_g, 0.02F, 5.0F)),
         var15,
         0.12F,
         110.0F * this.f_g,
         0.3F
      );
      this.a(2.0F * this.f_g);
      int var16 = b(this.f_t, 16777215, 0.2F);

      for (int var17 = 0; var17 < 26; var17++) {
         float var20 = (9.0F + 12.0F * a(var17, 21)) * this.f_g;
         float var24 = var1 - 190.0F * this.f_g + 380.0F * this.f_g * var17 / 26.0F;
         float var26 = (16.0F + 46.0F * a(var17, 22) * (1.0F - Math.abs(var17 - 13.0F) / 17.0F)) * this.f_g;
         this.a(var24, this.f_f * 0.8F - var26, var24 + var20, this.f_f * 0.8F, var16, 0.15F, 0.13F);
         if (var17 % 5 == 2) {
            this.a(
               var24 + var20 * 0.5F,
               this.f_f * 0.8F - var26 - 12.0F * this.f_g,
               var24 + var20 * 0.5F,
               this.f_f * 0.8F - var26,
               0.9F * this.f_g,
               0.9F * this.f_g,
               var16,
               0.15F
            );
            this.a(var24 + var20 * 0.5F, this.f_f * 0.8F - var26 - 12.0F * this.f_g, 3.4F * this.f_g, this.f_t);
         }
      }

      this.b(this.f_e * 0.13F, this.f_f * 1.01F, 150.0F * this.f_g, 0.32F, var15, 0.15F);
      this.b(this.f_e * 0.22F, this.f_f * 1.02F, 105.0F * this.f_g, 0.2F, var15, 0.12F);
      this.b(this.f_e * 0.93F, this.f_f * 1.01F, 135.0F * this.f_g, -0.3F, var15, 0.15F);
      int var18 = b(this.f_s, 16777215, 0.35F);
      this.a(0.0F, this.f_f * 0.8F - 0.6F * this.f_g, this.f_e, this.f_f * 0.8F + 0.6F * this.f_g, var18, 0.22F, 0.22F);

      for (int var21 = 1; var21 < 8; var21++) {
         float var25 = var21 / 8.0F;
         float var27 = this.f_f * 0.8F + this.f_f * 0.2F * var25 * var25;
         this.a(0.0F, var27 - 0.45F * this.f_g, this.f_e, var27 + 0.45F * this.f_g, var18, 0.15F * (0.5F + var25), 0.15F * (0.5F + var25));
      }

      for (int var22 = -14; var22 <= 14; var22++) {
         this.a(
            var1 + var22 * 13.0F * this.f_g, this.f_f * 0.8F, var1 + var22 * 78.0F * this.f_g, this.f_f * 1.02F, 0.7F * this.f_g, 1.1F * this.f_g, var18, 0.13F
         );
      }

      this.a(1.0F * this.f_g);
   }

   private void d() {
      int var1 = b(this.f_s, 16777215, 0.2F);
      int var2 = b(this.f_t, 16777215, 0.3F);
      int var3 = 16767392;
      this.a(this.f_f * 0.96F, 150.0F * this.f_g, 31, var1, 0.075F, 0);
      this.a(3.0F * this.f_g);
      this.a(this.f_f * 1.0F, 118.0F * this.f_g, 57, var2, 0.125F, 1);
      float var4 = this.f_e * 0.345F;
      this.a(var4, this.f_f, var4, this.f_f * 0.62F, 2.2F * this.f_g, 1.6F * this.f_g, var2, 0.18F);
      this.b(
         var4,
         this.f_f * 0.62F,
         var4 + 2.0F * this.f_g,
         this.f_f * 0.585F,
         var4 + 16.0F * this.f_g,
         this.f_f * 0.59F,
         1.6F * this.f_g,
         1.4F * this.f_g,
         var2,
         0.18F
      );
      this.a(var4 + 12.0F * this.f_g, this.f_f * 0.59F, var4 + 22.0F * this.f_g, this.f_f * 0.602F, var2, 0.2F, 0.2F);
      this.a(1.2F * this.f_g);
      this.a(var3, 0.36F);
      this.b(var4 + 17.0F * this.f_g, this.f_f * 0.61F, 3.4F * this.f_g, 2.4F * this.f_g, var3, 0.5F, 0.5F);
      this.a(var4 + 17.0F * this.f_g, this.f_f * 0.61F, 9.0F * this.f_g, var3);
      this.a(0.75F * this.f_g);
      this.f_r = true;
      this.b(var4 + 17.0F * this.f_g, this.f_f * 0.64F, 46.0F * this.f_g, var3, 0.13F);
      this.a(
         var3,
         0.07F,
         0.0F,
         var4 + 13.0F * this.f_g,
         this.f_f * 0.61F,
         var4 + 21.0F * this.f_g,
         this.f_f * 0.61F,
         var4 + 62.0F * this.f_g,
         this.f_f,
         var4 - 28.0F * this.f_g,
         this.f_f
      );
      this.a(4.0F * this.f_g);
   }

   private void a(float var1, float var2, int var3, int var4, float var5, int var6) {
      float var7 = -6.0F * this.f_g;
      int var8 = 0;
      if (var6 == 1) {
         this.f_v = new float[96];
         this.f_w = new float[96];
         this.f_x = new float[96];
         this.f_y = 0;
      }

      while (var7 < this.f_e + 6.0F * this.f_g) {
         float var9 = (20.0F + 30.0F * a(var8, var3)) * this.f_g;
         float var10 = var2 * (0.3F + 0.7F * a(var8, var3 + 1) * (0.55F + 0.45F * c(var7 * 0.006F / this.f_g + var3)));
         float var11 = var1 - var10;
         this.a(var7, var11, var7 + var9 - 1.5F * this.f_g, var1, var4, var5, var5 * 0.8F);
         float var12 = a(var8, var3 + 2);
         if (var12 < 0.22F) {
            this.a(var7 + var9 * 0.5F, var11 - 16.0F * this.f_g, var7 + var9 * 0.5F, var11, 0.9F * this.f_g, 0.9F * this.f_g, var4, var5);
         } else if (var12 < 0.42F) {
            this.a(var7 + var9 * 0.2F, var11 - 7.0F * this.f_g, var7 + var9 * 0.7F, var11, var4, var5, var5);
         } else if (var12 < 0.55F) {
            this.a(var4, var5, var5, var7, var11, var7 + var9 * 0.5F - 0.75F * this.f_g, var11 - 13.0F * this.f_g, var7 + var9 - 1.5F * this.f_g, var11);
         }

         if (var6 == 1 && this.f_y < 96) {
            this.f_v[this.f_y] = var7;
            this.f_w[this.f_y] = var11;
            this.f_x[this.f_y] = var9 - 1.5F * this.f_g;
            this.f_y++;
         }

         var7 += var9;
         var8++;
      }
   }

   private void a(int var1, float var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < this.f_y; var4++) {
         int var5 = Math.max(1, (int)(this.f_x[var4] / (7.0F * this.f_g)));
         float var6 = this.f_x[var4] / var5;

         for (int var7 = 0; var7 < var5; var7++) {
            for (int var8 = 0; var8 < 12; var8++) {
               float var9 = this.f_w[var4] + 6.0F * this.f_g + var8 * 9.0F * this.f_g;
               if (var9 > this.f_f - 8.0F * this.f_g) {
                  break;
               }

               float var10 = a(var4 * 131 + var7 * 17 + var8, 77);
               if (!(var10 > 0.24F)) {
                  float var11 = this.f_v[var4] + var6 * (var7 + 0.5F);
                  int var12 = var10 < 0.07F ? b(var1, this.f_t, 0.6F) : var1;
                  this.a(var11 - 1.7F * this.f_g, var9, var11 + 1.7F * this.f_g, var9 + 4.2F * this.f_g, var12, var2, var2);
                  if (var10 < 0.05F && var3 < 12) {
                     var3++;
                     this.a(var11, var9 + 2.0F * this.f_g, 5.0F * this.f_g, var12);
                  }
               }
            }
         }
      }
   }

   private void e() {
      int var1 = b(this.f_s, 16777215, 0.3F);
      int var2 = b(this.f_t, 16777215, 0.3F);
      this.f_r = true;
      this.b(this.f_e * 0.8F, this.f_f * 0.3F, 80.0F * this.f_g, b(this.f_t, 16769184, 0.5F), 0.07F);
      this.f_r = false;
      this.a(
         var1x -> this.f_f * 0.7F + c(var1x * 0.008F / this.f_g + 0.6F) * 22.0F * this.f_g + c(var1x * 0.021F / this.f_g) * 6.0F * this.f_g,
         var2,
         0.075F,
         150.0F * this.f_g,
         0.25F
      );

      for (int var3 = 0; var3 < 9; var3++) {
         float var4 = this.f_e * (0.04F + 0.115F * var3 + 0.04F * a(var3, 3));
         if (!(Math.abs(var4 - this.f_e * 0.6F) < 95.0F * this.f_g)) {
            float var5 = this.f_f * 0.72F + c(var4 * 0.008F / this.f_g + 0.6F) * 22.0F * this.f_g;
            float var6 = (15.0F + 12.0F * a(var3, 4)) * this.f_g;
            this.a(var4, var5, var4, var5 - var6 * 1.5F, 2.0F * this.f_g, 1.4F * this.f_g, var2, 0.08F);
            this.b(var4, var5 - var6 * 2.0F, var6, var6 * 1.1F, var3 % 2 == 0 ? var2 : var1, 0.085F, 0.07F);
         }
      }

      this.a(2.8F * this.f_g);
      GuiBackgroundEffects.I_a var14 = var1x -> this.f_f * 0.9F + c(var1x * 0.012F / this.f_g + 2.2F) * 7.0F * this.f_g;
      float var15 = this.f_e * 0.6F;
      float var16 = var14.y(var15) + 3.0F * this.f_g;
      int var17 = b(this.f_s, 13214334, 0.45F);
      this.a(
         var17,
         0.16F,
         0.16F,
         var15 - 13.0F * this.f_g,
         var16,
         var15 - 6.5F * this.f_g,
         var16 - 70.0F * this.f_g,
         var15 + 6.5F * this.f_g,
         var16 - 70.0F * this.f_g,
         var15 + 14.0F * this.f_g,
         var16
      );
      this.a(var15 - 2.0F * this.f_g, var16 - 66.0F * this.f_g, -2.05F, 62.0F * this.f_g, 6.5F * this.f_g, 4, 11, var17, 0.15F);
      this.a(var15 + 2.0F * this.f_g, var16 - 66.0F * this.f_g, -1.05F, 58.0F * this.f_g, 6.0F * this.f_g, 4, 23, var17, 0.15F);
      this.a(var15, var16 - 68.0F * this.f_g, -1.57F, 54.0F * this.f_g, 5.5F * this.f_g, 4, 37, var17, 0.15F);
      int[] var7 = new int[]{this.f_s, this.f_t, b(this.f_s, 16761707, 0.5F), b(this.f_t, 16777215, 0.25F)};

      for (int var8 = 0; var8 < 64; var8++) {
         float var9 = 6.2832F * a(var8, 41);
         float var10 = (float)Math.sqrt(a(var8, 42));
         float var11 = var15 + (float)Math.cos(var9) * var10 * 98.0F * this.f_g;
         float var12 = var16 - 150.0F * this.f_g + (float)Math.sin(var9) * var10 * 68.0F * this.f_g;
         float var13 = (11.0F + 12.0F * a(var8, 43)) * this.f_g;
         this.b(var11, var12, var13, var13 * 0.85F, var7[var8 % 4], 0.105F + 0.04F * a(var8, 44), 0.085F);
      }

      float var18 = this.f_e * 0.27F;
      float var19 = var14.y(var18) + 2.0F * this.f_g;
      this.a(var18 - 21.0F * this.f_g, var19 - 20.0F * this.f_g, var18 + 21.0F * this.f_g, var19, var1, 0.15F, 0.15F);
      this.a(
         var1,
         0.17F,
         0.17F,
         var18 - 27.0F * this.f_g,
         var19 - 19.0F * this.f_g,
         var18,
         var19 - 41.0F * this.f_g,
         var18 + 27.0F * this.f_g,
         var19 - 19.0F * this.f_g
      );
      this.a(var18 + 9.0F * this.f_g, var19 - 44.0F * this.f_g, var18 + 15.0F * this.f_g, var19 - 26.0F * this.f_g, var1, 0.16F, 0.16F);

      for (int var20 = 0; var20 < 17; var20++) {
         float var22 = this.f_e * 0.74F + var20 * 9.5F * this.f_g;
         float var25 = var14.y(var22);
         this.a(var22 - 1.0F * this.f_g, var25 - 11.0F * this.f_g, var22 + 1.0F * this.f_g, var25 + 2.0F * this.f_g, var1, 0.13F, 0.13F);
         if (var20 < 16) {
            this.a(
               var22,
               var25 - 7.0F * this.f_g,
               var22 + 9.5F * this.f_g,
               var14.y(var22 + 9.5F * this.f_g) - 7.0F * this.f_g,
               1.1F * this.f_g,
               1.1F * this.f_g,
               var1,
               0.12F
            );
         }
      }

      this.a(var14, var1, 0.125F, 70.0F * this.f_g, 0.45F);
      this.a(1.3F * this.f_g);
      int var21 = 16763770;
      this.a(var18 - 13.0F * this.f_g, var19 - 14.0F * this.f_g, var18 - 5.0F * this.f_g, var19 - 6.0F * this.f_g, var21, 0.42F, 0.42F);
      this.a(var18 - 9.0F * this.f_g, var19 - 10.0F * this.f_g, 7.0F * this.f_g, var21);

      for (int var23 = 0; var23 < 14; var23++) {
         float var26 = var15 + (a(var23, 51) - 0.5F) * 230.0F * this.f_g;
         float var27 = var16 - (14.0F + 120.0F * a(var23, 52)) * this.f_g;
         this.c(var26, var27, 4.2F * this.f_g, 6.2832F * a(var23, 53), var7[var23 % 4], 0.26F);
      }

      this.a(0.8F * this.f_g);
      this.f_r = true;

      for (int var24 = 0; var24 < 5; var24++) {
         this.b(
            var18 + 12.0F * this.f_g + var24 * 4.5F * this.f_g,
            var19 - 52.0F * this.f_g - var24 * 11.0F * this.f_g,
            (6.0F + 3.0F * var24) * this.f_g,
            16777215,
            0.06F
         );
      }

      this.b(var18 - 9.0F * this.f_g, var19 - 10.0F * this.f_g, 20.0F * this.f_g, var21, 0.12F);
      this.a(1.5F * this.f_g);
   }

   private void f() {
      int var1 = b(this.f_s, 16777215, 0.3F);
      int var2 = b(this.f_t, 16777215, 0.25F);
      int var3 = b(this.f_t, 16773577, 0.7F);
      float var4 = this.f_e * 0.8F;
      float var5 = this.f_f * 0.27F;
      this.f_r = true;
      this.b(var4, var5, 105.0F * this.f_g, var3, 0.09F);
      this.f_r = false;
      this.b(var4, var5, 40.0F * this.f_g, 40.0F * this.f_g, var3, 0.15F, 0.12F);
      this.a(var1x -> this.f_f * 0.8F + c(var1x * 0.009F / this.f_g + 1.0F) * 14.0F * this.f_g, var2, 0.07F, 120.0F * this.f_g, 0.3F);
      this.a(2.4F * this.f_g);
      float var6 = this.f_e * 0.56F;
      GuiBackgroundEffects.I_a var7 = var2x -> this.f_f * 0.93F
         - 46.0F * this.f_g * (float)Math.exp(-(var2x - var6) * (var2x - var6) / (300.0F * this.f_g * 150.0F * this.f_g))
         + c(var2x * 0.03F / this.f_g) * 2.0F * this.f_g;
      float var8 = var7.y(var6) + 3.0F * this.f_g;
      this.a(var6 - 34.0F * this.f_g, var8 - 52.0F * this.f_g, var6 + 30.0F * this.f_g, var8, var1, 0.165F, 0.15F);
      this.a(
         var1,
         0.18F,
         0.17F,
         var6 - 41.0F * this.f_g,
         var8 - 50.0F * this.f_g,
         var6 - 4.0F * this.f_g,
         var8 - 84.0F * this.f_g,
         var6 + 37.0F * this.f_g,
         var8 - 50.0F * this.f_g
      );
      this.a(var6 + 20.0F * this.f_g, var8 - 96.0F * this.f_g, var6 + 44.0F * this.f_g, var8, var1, 0.17F, 0.15F);
      this.a(
         var1,
         0.19F,
         0.18F,
         var6 + 14.0F * this.f_g,
         var8 - 94.0F * this.f_g,
         var6 + 33.0F * this.f_g,
         var8 - 142.0F * this.f_g,
         var6 + 50.0F * this.f_g,
         var8 - 94.0F * this.f_g
      );
      this.a(
         var6 + 33.0F * this.f_g, var8 - 142.0F * this.f_g, var6 + 33.0F * this.f_g, var8 - 154.0F * this.f_g, 0.9F * this.f_g, 0.9F * this.f_g, var1, 0.18F
      );
      this.a(
         var1,
         0.17F,
         0.17F,
         var6 - 27.0F * this.f_g,
         var8 - 66.0F * this.f_g,
         var6 - 25.0F * this.f_g,
         var8 - 92.0F * this.f_g,
         var6 - 17.0F * this.f_g,
         var8 - 91.0F * this.f_g,
         var6 - 18.0F * this.f_g,
         var8 - 66.0F * this.f_g
      );
      this.a(var6 - 58.0F * this.f_g, var8 - 30.0F * this.f_g, var6 - 32.0F * this.f_g, var8, var1, 0.16F, 0.15F);
      this.a(
         var1,
         0.17F,
         0.17F,
         var6 - 62.0F * this.f_g,
         var8 - 29.0F * this.f_g,
         var6 - 45.0F * this.f_g,
         var8 - 46.0F * this.f_g,
         var6 - 30.0F * this.f_g,
         var8 - 29.0F * this.f_g
      );
      this.a(this.f_e * 0.24F, var7.y(this.f_e * 0.24F) + 2.0F * this.f_g, -1.45F, 50.0F * this.f_g, 6.5F * this.f_g, 5, 71, var1, 0.15F);

      for (int var9 = 0; var9 < 9; var9++) {
         float var10 = this.f_e * (0.7F + 0.032F * var9) + 4.0F * this.f_g * a(var9, 81);
         float var11 = var7.y(var10) + 1.5F * this.f_g;
         float var12 = (10.0F + 7.0F * a(var9, 82)) * this.f_g;
         if (var9 % 3 == 1) {
            this.a(var10 - 1.2F * this.f_g, var11 - var12 * 1.3F, var10 + 1.2F * this.f_g, var11, var1, 0.15F, 0.15F);
            this.a(var10 - 4.5F * this.f_g, var11 - var12 * 1.0F, var10 + 4.5F * this.f_g, var11 - var12 * 0.8F, var1, 0.15F, 0.15F);
         } else {
            this.a(var10 - 4.0F * this.f_g, var11 - var12 + 3.0F * this.f_g, var10 + 4.0F * this.f_g, var11, var1, 0.15F, 0.14F);
            this.b(var10, var11 - var12 + 3.0F * this.f_g, 4.0F * this.f_g, 4.0F * this.f_g, var1, 0.15F, 0.15F);
         }
      }

      for (int var15 = 0; var15 < 15; var15++) {
         float var17 = this.f_e * 0.03F + var15 * 8.0F * this.f_g;
         float var19 = var7.y(var17);
         this.a(
            var1,
            0.13F,
            0.13F,
            var17 - 1.0F * this.f_g,
            var19 + 2.0F * this.f_g,
            var17 - 1.0F * this.f_g,
            var19 - 11.0F * this.f_g,
            var17,
            var19 - 14.0F * this.f_g,
            var17 + 1.0F * this.f_g,
            var19 - 11.0F * this.f_g,
            var17 + 1.0F * this.f_g,
            var19 + 2.0F * this.f_g
         );
      }

      this.a(
         this.f_e * 0.03F,
         var7.y(this.f_e * 0.03F) - 8.0F * this.f_g,
         this.f_e * 0.03F + 112.0F * this.f_g,
         var7.y(this.f_e * 0.03F + 112.0F * this.f_g) - 8.0F * this.f_g,
         1.0F * this.f_g,
         1.0F * this.f_g,
         var1,
         0.12F
      );
      this.a(var7, var1, 0.13F, 80.0F * this.f_g, 0.45F);
      this.a(1.2F * this.f_g);
      int var16 = b(this.f_t, 16757850, 0.6F);
      float[][] var18 = new float[][]{{-22.0F, -38.0F}, {-6.0F, -38.0F}, {10.0F, -38.0F}, {-22.0F, -18.0F}, {32.0F, -78.0F}, {32.0F, -52.0F}, {-45.0F, -18.0F}};

      for (int var20 = 0; var20 < var18.length; var20++) {
         if (var20 != 2 && var20 != 5) {
            float var23 = var6 + var18[var20][0] * this.f_g;
            float var13 = var8 + var18[var20][1] * this.f_g;
            this.a(var23 - 3.0F * this.f_g, var13 - 5.0F * this.f_g, var23 + 3.0F * this.f_g, var13 + 4.0F * this.f_g, var16, 0.44F, 0.4F);
            this.b(var23, var13 - 5.0F * this.f_g, 3.0F * this.f_g, 3.0F * this.f_g, var16, 0.44F, 0.44F);
            this.a(var23, var13 - 1.0F * this.f_g, 7.0F * this.f_g, var16);
         }
      }

      this.a(var6 - 5.0F * this.f_g, var8 - 14.0F * this.f_g, var6 + 3.0F * this.f_g, var8, var16, 0.2F, 0.14F);

      for (int var21 = 0; var21 < 4; var21++) {
         float var24 = var4 - 52.0F * this.f_g + var21 * 27.0F * this.f_g + 9.0F * this.f_g * a(var21, 91);
         float var25 = var5 - 16.0F * this.f_g + 34.0F * this.f_g * a(var21, 92);
         float var14 = (4.5F + 3.0F * a(var21, 93)) * this.f_g;
         this.b(var24, var25, var24 - var14, var25 - var14 * 0.9F, var24 - var14 * 2.0F, var25 + var14 * 0.2F, 1.6F * this.f_g, 0.5F * this.f_g, var1, 0.26F);
         this.b(var24, var25, var24 + var14, var25 - var14 * 0.9F, var24 + var14 * 2.0F, var25 + var14 * 0.2F, 1.6F * this.f_g, 0.5F * this.f_g, var1, 0.26F);
      }

      this.a(0.75F * this.f_g);
      this.f_r = true;

      for (int var22 = 0; var22 < 6; var22++) {
         this.b(this.f_e * (0.08F + 0.17F * var22), this.f_f * 0.95F, 70.0F * this.f_g, b(this.f_s, 16777215, 0.4F), 0.045F);
      }

      this.a(3.0F * this.f_g);
   }

   private void g() {
      int var1 = b(this.f_s, 16777215, 0.3F);
      int var2 = b(this.f_t, 16777215, 0.5F);
      this.f_r = true;

      for (int var3 = 0; var3 < 5; var3++) {
         float var4 = this.f_e * (0.16F + 0.17F * var3);
         float var5 = (16.0F + 16.0F * a(var3, 3)) * this.f_g;
         this.a(
            var2,
            0.065F,
            0.0F,
            var4 - var5 * 0.4F,
            0.0F,
            var4 + var5 * 0.4F,
            0.0F,
            var4 + var5 * 2.2F - 70.0F * this.f_g,
            this.f_f * 0.9F,
            var4 - var5 * 2.2F - 70.0F * this.f_g,
            this.f_f * 0.9F
         );
      }

      this.a(5.0F * this.f_g);
      this.f_r = false;
      float var24 = this.f_e * 0.6F;
      float var25 = this.f_f * 0.3F;
      float var26 = 1.15F * this.f_g;
      this.b(var24, var25, 60.0F * var26, 17.0F * var26, var1, 0.1F, 0.075F);
      this.a(
         var1,
         0.09F,
         0.09F,
         var24 + 44.0F * var26,
         var25 - 6.0F * var26,
         var24 + 88.0F * var26,
         var25 - 3.0F * var26,
         var24 + 106.0F * var26,
         var25 - 17.0F * var26,
         var24 + 99.0F * var26,
         var25 + 1.0F * var26,
         var24 + 108.0F * var26,
         var25 + 14.0F * var26,
         var24 + 86.0F * var26,
         var25 + 5.0F * var26,
         var24 + 46.0F * var26,
         var25 + 10.0F * var26
      );
      this.a(
         var1,
         0.09F,
         0.09F,
         var24 - 14.0F * var26,
         var25 + 10.0F * var26,
         var24 - 2.0F * var26,
         var25 + 36.0F * var26,
         var24 + 10.0F * var26,
         var25 + 12.0F * var26
      );
      this.a(
         var1x -> this.f_f * 0.8F + c(var1x * 0.01F / this.f_g + 1.0F) * 16.0F * this.f_g + a(var1x / this.f_g, 0.03F, 2.0F) * 12.0F * this.f_g,
         var1,
         0.07F,
         110.0F * this.f_g,
         0.3F
      );
      this.a(3.0F * this.f_g);
      GuiBackgroundEffects.I_a var6 = var1x -> this.f_f * 0.92F + c(var1x * 0.014F / this.f_g + 3.0F) * 6.0F * this.f_g;
      int var7 = b(this.f_s, 16777215, 0.42F);
      float var8 = this.f_e * 0.8F;
      float var9 = var6.y(var8) + 4.0F * this.f_g;
      this.b(var8, var9 + 6.0F * this.f_g, 52.0F * this.f_g, 46.0F * this.f_g, var7, 0.13F, 0.11F);
      this.b(var8 + 34.0F * this.f_g, var9 + 8.0F * this.f_g, 34.0F * this.f_g, 30.0F * this.f_g, var7, 0.125F, 0.11F);
      this.b(var8 - 30.0F * this.f_g, var9 + 10.0F * this.f_g, 30.0F * this.f_g, 24.0F * this.f_g, var7, 0.125F, 0.11F);
      this.a(var6, var7, 0.125F, 60.0F * this.f_g, 0.5F);
      this.a(var7, 0.13F, 0.12F, var8 - 96.0F * this.f_g, var9, var8 - 84.0F * this.f_g, var9 - 70.0F * this.f_g, var8 - 70.0F * this.f_g, var9);
      this.a(var7, 0.13F, 0.12F, var8 + 58.0F * this.f_g, var9, var8 + 72.0F * this.f_g, var9 - 50.0F * this.f_g, var8 + 86.0F * this.f_g, var9);
      int var10 = b(this.f_t, 16777215, 0.25F);
      int var11 = b(this.f_s, 16777215, 0.5F);

      for (int var12 = 0; var12 < 9; var12++) {
         float var13 = this.f_e * (0.05F + 0.105F * var12) + 14.0F * this.f_g * a(var12, 13);
         if (!(Math.abs(var13 - var8) < 70.0F * this.f_g)) {
            float var14 = var6.y(var13) + 3.0F * this.f_g;
            if (var12 % 3 == 0) {
               this.a(
                  var13, var14, -1.57F + 0.2F * (a(var12, 14) - 0.5F), (22.0F + 12.0F * a(var12, 15)) * this.f_g, 4.4F * this.f_g, 4, 100 + var12, var10, 0.17F
               );
            } else if (var12 % 3 != 1) {
               for (int var30 = 0; var30 < 5; var30++) {
                  float var32 = -1.57F + (var30 - 2.0F) * 0.42F;
                  float var33 = (14.0F + 9.0F * a(var12 * 5 + var30, 17)) * this.f_g;
                  this.a(
                     var13,
                     var14,
                     var13 + (float)Math.cos(var32) * var33,
                     var14 + (float)Math.sin(var32) * var33,
                     3.2F * this.f_g,
                     2.4F * this.f_g,
                     var10,
                     0.16F
                  );
                  this.b(var13 + (float)Math.cos(var32) * var33, var14 + (float)Math.sin(var32) * var33, 2.6F * this.f_g, 2.6F * this.f_g, var10, 0.18F, 0.18F);
               }
            } else {
               for (int var15 = 0; var15 < 4; var15++) {
                  float var16 = var13 + (var15 - 1.5F) * 8.0F * this.f_g;
                  float var17 = (70.0F + 80.0F * a(var12 * 7 + var15, 16)) * this.f_g;
                  float var18 = var16;
                  float var19 = var14;

                  for (int var20 = 1; var20 <= 12; var20++) {
                     float var21 = var20 / 12.0F;
                     float var22 = var16 + c(var21 * 6.0F + (var12 + var15)) * 7.0F * this.f_g * var21;
                     float var23 = var14 - var17 * var21;
                     this.a(
                        var18, var19, var22, var23, 3.6F * this.f_g * (1.0F - var21 * 0.7F), 3.6F * this.f_g * (1.0F - (var21 + 0.08F) * 0.7F), var11, 0.14F
                     );
                     if (var20 % 2 == 0) {
                        this.c(var22 + (var20 % 4 == 0 ? 5.0F : -5.0F) * this.f_g, var23, 5.0F * this.f_g, var20 % 4 == 0 ? 0.5F : 2.6F, var11, 0.13F);
                     }

                     var18 = var22;
                     var19 = var23;
                  }
               }
            }
         }
      }

      this.a(1.3F * this.f_g);

      for (int var27 = 0; var27 < 16; var27++) {
         float var28 = this.f_e * (0.08F + 0.86F * a(var27, 21));
         float var29 = this.f_f * (0.22F + 0.62F * a(var27, 22));
         float var31 = (1.6F + 2.6F * a(var27, 23)) * this.f_g;
         this.d(var28, var29, var31, 0.7F * this.f_g, 16777215, 0.24F);
         if (var27 < 10) {
            this.a(var28, var29, var31 * 2.2F, var2);
         }
      }

      this.a(0.6F * this.f_g);
   }

   private void h() {
      int var1 = b(this.f_t, 16777215, 0.4F);
      int var2 = b(this.f_s, 16777215, 0.3F);
      int var3 = b(this.f_s, 16777215, 0.5F);
      float var4 = this.f_e * 0.3F;
      this.b(this.f_e * 0.74F, this.f_f * 0.26F, 44.0F * this.f_g, 44.0F * this.f_g, b(this.f_s, 16767433, 0.5F), 0.085F, 0.07F);
      GuiBackgroundEffects.I_a var5 = var2x -> {
         float var3x = Math.abs(var2x - var4) / this.f_g;
         return this.f_f * 0.36F
            + (
               var3x < 18.0F
                  ? 3.0F * this.f_g * c(var2x * 0.5F / this.f_g)
                  : (var3x - 18.0F) * 0.62F * this.f_g + (var3x - 18.0F) * (var3x - 18.0F) * -6.0E-4F * this.f_g
            );
      };
      this.a(var2x -> Math.min(var5.y(var2x), this.f_f * 0.86F), var1, 0.08F, 240.0F * this.f_g, 0.2F);
      this.a(var3x -> Math.abs(var3x - var4) / this.f_g < 62.0F ? var5.y(var3x) : this.f_f * 2.0F, 16777215, 0.1F, 26.0F * this.f_g, 0.0F);
      this.a(2.6F * this.f_g);
      this.a(var1x -> this.f_f * 0.84F + c(var1x * 0.01F / this.f_g + 0.5F) * 9.0F * this.f_g, var1, 0.085F, 80.0F * this.f_g, 0.4F);
      float var6 = this.f_e * 0.62F;
      float var7 = this.f_f * 0.905F;
      float var8 = var7;

      for (int var9 = 0; var9 < 5; var9++) {
         float var10 = (25.0F - 3.6F * var9) * this.f_g;
         float var11 = (20.0F - 1.5F * var9) * this.f_g;
         float var12 = var10 + (17.0F - 1.5F * var9) * this.f_g;
         this.a(var6 - var10, var8 - var11, var6 + var10, var8, var2, 0.15F, 0.14F);
         var8 -= var11;
         this.a(
            var2,
            0.19F,
            0.17F,
            var6 - var12 - 7.0F * this.f_g,
            var8 - 5.5F * this.f_g,
            var6 - var12,
            var8 + 1.5F * this.f_g,
            var6 + var12,
            var8 + 1.5F * this.f_g,
            var6 + var12 + 7.0F * this.f_g,
            var8 - 5.5F * this.f_g,
            var6 + var12 - 3.0F * this.f_g,
            var8 - 4.0F * this.f_g,
            var6 + var10 * 0.72F,
            var8 - 11.0F * this.f_g,
            var6 - var10 * 0.72F,
            var8 - 11.0F * this.f_g,
            var6 - var12 + 3.0F * this.f_g,
            var8 - 4.0F * this.f_g
         );
         var8 -= 10.0F * this.f_g;
      }

      this.a(var6, var8, var6, var8 - 30.0F * this.f_g, 1.8F * this.f_g, 0.8F * this.f_g, var2, 0.18F);

      for (int var17 = 0; var17 < 3; var17++) {
         this.b(var6, var8 - 6.0F * this.f_g - var17 * 6.0F * this.f_g, (3.6F - var17 * 0.8F) * this.f_g, 1.3F * this.f_g, var2, 0.18F, 0.18F);
      }

      float var18 = this.f_e * 0.26F;
      float var19 = this.f_f * 0.93F;
      int var20 = b(this.f_s, 16743034, 0.35F);
      this.a(
         var20,
         0.16F,
         0.15F,
         var18 - 27.0F * this.f_g,
         var19,
         var18 - 24.0F * this.f_g,
         var19 - 66.0F * this.f_g,
         var18 - 18.5F * this.f_g,
         var19 - 66.0F * this.f_g,
         var18 - 20.0F * this.f_g,
         var19
      );
      this.a(
         var20,
         0.16F,
         0.15F,
         var18 + 27.0F * this.f_g,
         var19,
         var18 + 24.0F * this.f_g,
         var19 - 66.0F * this.f_g,
         var18 + 18.5F * this.f_g,
         var19 - 66.0F * this.f_g,
         var18 + 20.0F * this.f_g,
         var19
      );
      this.a(
         var20,
         0.18F,
         0.17F,
         var18 - 44.0F * this.f_g,
         var19 - 80.0F * this.f_g,
         var18 - 38.0F * this.f_g,
         var19 - 71.0F * this.f_g,
         var18 + 38.0F * this.f_g,
         var19 - 71.0F * this.f_g,
         var18 + 44.0F * this.f_g,
         var19 - 80.0F * this.f_g,
         var18 + 30.0F * this.f_g,
         var19 - 77.0F * this.f_g,
         var18 - 30.0F * this.f_g,
         var19 - 77.0F * this.f_g
      );
      this.a(var18 - 31.0F * this.f_g, var19 - 60.0F * this.f_g, var18 + 31.0F * this.f_g, var19 - 55.0F * this.f_g, var20, 0.16F, 0.16F);
      this.a(var18 - 2.4F * this.f_g, var19 - 71.0F * this.f_g, var18 + 2.4F * this.f_g, var19 - 60.0F * this.f_g, var20, 0.16F, 0.16F);
      this.a(var1x -> this.f_f * 0.925F + c(var1x * 0.016F / this.f_g + 1.0F) * 3.0F * this.f_g, var2, 0.12F, 50.0F * this.f_g, 0.5F);
      this.f_B = 0;
      this.a(this.f_e * 1.01F, this.f_f * 0.1F, 2.75F, 92.0F * this.f_g, 6.0F * this.f_g, 4, 201, var2, 0.15F);
      this.a(1.2F * this.f_g);

      for (int var21 = 0; var21 < this.f_B; var21++) {
         for (int var13 = 0; var13 < 3; var13++) {
            float var14 = this.f_z[var21] + (a(var21 * 3 + var13, 31) - 0.5F) * 22.0F * this.f_g;
            float var15 = this.f_A[var21] + (a(var21 * 3 + var13, 32) - 0.5F) * 16.0F * this.f_g;
            this.a(var14, var15, (4.0F + 2.4F * a(var21 * 3 + var13, 33)) * this.f_g, var13 == 0 ? 16777215 : var3, 0.25F);
         }

         if (var21 % 3 == 0) {
            this.a(this.f_z[var21], this.f_A[var21], 6.0F * this.f_g, var3);
         }
      }

      for (int var22 = 0; var22 < 12; var22++) {
         this.c(this.f_e * (0.3F + 0.66F * a(var22, 35)), this.f_f * (0.2F + 0.6F * a(var22, 36)), 3.0F * this.f_g, 6.2832F * a(var22, 37), var3, 0.22F);
      }

      int var23 = b(this.f_t, 16761738, 0.6F);

      for (int var24 = 0; var24 < 2; var24++) {
         float var25 = var6 + (var24 == 0 ? -32.0F : 32.0F) * this.f_g;
         this.b(var25, var7 - 13.0F * this.f_g, 3.6F * this.f_g, 4.6F * this.f_g, var23, 0.4F, 0.36F);
         this.a(var25, var7 - 13.0F * this.f_g, 8.0F * this.f_g, var23);
      }

      this.a(0.75F * this.f_g);
   }

   private void i() {
      int var1 = b(this.f_s, 16777215, 0.2F);
      int var2 = b(this.f_t, 16777215, 0.3F);
      int var3 = b(this.f_t, 16769696, 0.6F);
      float[][] var4 = new float[][]{{0.22F, 0.3F, 52.0F}, {0.46F, 0.2F, 38.0F}, {0.83F, 0.27F, 60.0F}, {0.67F, 0.4F, 30.0F}};

      for (int var5 = 0; var5 < var4.length; var5++) {
         float var6 = this.f_e * var4[var5][0];
         float var7 = this.f_f * var4[var5][1];
         float var8 = var4[var5][2] * this.f_g;
         int var9 = var5 % 2 == 0 ? b(this.f_s, 16777215, 0.35F) : var3;

         for (int var10 = 0; var10 < 18; var10++) {
            float var11 = 6.2832F * var10 / 18.0F + 0.3F * var5;
            float var12 = var8 * (0.72F + 0.28F * a(var5 * 31 + var10, 5));
            float var13 = var6 + (float)Math.cos(var11) * var12;
            float var14 = var7 + (float)Math.sin(var11) * var12 + var12 * var12 / (var8 * 5.0F);
            this.b(
               var6 + (float)Math.cos(var11) * var8 * 0.18F,
               var7 + (float)Math.sin(var11) * var8 * 0.18F,
               var6 + (float)Math.cos(var11) * var12 * 0.7F,
               var7 + (float)Math.sin(var11) * var12 * 0.7F,
               var13,
               var14,
               0.6F * this.f_g,
               1.5F * this.f_g,
               var9,
               0.15F
            );
            this.b(var13, var14, 1.5F * this.f_g, 1.5F * this.f_g, 16777215, 0.22F, 0.22F);
         }

         this.a(var6, var7, var8 * 0.34F, var9);
      }

      this.a(1.5F * this.f_g);
      this.a(this.f_f * 0.97F, 110.0F * this.f_g, 131, var1, 0.075F, 0);
      this.a(2.8F * this.f_g);
      this.a(this.f_f * 1.0F, 80.0F * this.f_g, 157, var2, 0.12F, 1);
      float var15 = this.f_e * 0.6F;
      float var16 = this.f_f;
      this.a(var15 - 15.0F * this.f_g, var16 - 150.0F * this.f_g, var15 + 15.0F * this.f_g, var16, var2, 0.16F, 0.13F);
      this.a(var15 - 18.5F * this.f_g, var16 - 156.0F * this.f_g, var15 + 18.5F * this.f_g, var16 - 148.0F * this.f_g, var2, 0.17F, 0.17F);
      this.a(
         var2,
         0.18F,
         0.17F,
         var15 - 15.0F * this.f_g,
         var16 - 156.0F * this.f_g,
         var15 - 7.0F * this.f_g,
         var16 - 180.0F * this.f_g,
         var15,
         var16 - 214.0F * this.f_g,
         var15 + 7.0F * this.f_g,
         var16 - 180.0F * this.f_g,
         var15 + 15.0F * this.f_g,
         var16 - 156.0F * this.f_g
      );

      for (int var17 = -1; var17 <= 1; var17 += 2) {
         this.a(
            var2,
            0.17F,
            0.17F,
            var15 + var17 * 18.0F * this.f_g,
            var16 - 156.0F * this.f_g,
            var15 + var17 * 15.0F * this.f_g,
            var16 - 172.0F * this.f_g,
            var15 + var17 * 12.0F * this.f_g,
            var16 - 156.0F * this.f_g
         );
      }

      this.a(1.2F * this.f_g);
      this.a(var3, 0.3F);
      this.b(var15, var16 - 128.0F * this.f_g, 11.0F * this.f_g, 11.0F * this.f_g, var3, 0.36F, 0.32F);
      this.a(0.7F * this.f_g);
      int var18 = b(this.f_s, 1052696, 0.75F);
      this.a(var15, var16 - 128.0F * this.f_g, var15 - 0.8F * this.f_g, var16 - 137.0F * this.f_g, 1.3F * this.f_g, 1.0F * this.f_g, var18, 0.5F);
      this.a(var15, var16 - 128.0F * this.f_g, var15 - 3.4F * this.f_g, var16 - 135.0F * this.f_g, 1.5F * this.f_g, 1.2F * this.f_g, var18, 0.5F);
      this.a(var15, var16 - 128.0F * this.f_g, 15.0F * this.f_g, var3);
      this.a(0.5F * this.f_g);
      this.f_r = true;
      this.b(var15, var16 - 128.0F * this.f_g, 34.0F * this.f_g, var3, 0.12F);
   }

   private void j() {
      int var1 = b(this.f_t, 16767392, 0.55F);
      int var2 = b(this.f_s, 16777215, 0.35F);
      int var3 = b(this.f_s, 16777215, 0.25F);
      float var4 = this.f_f * 0.74F;
      float var5 = this.f_e * 0.6F;
      float var6 = 66.0F * this.f_g;
      this.f_r = true;
      this.b(var5, var4, var6 * 2.6F, var1, 0.08F);
      this.f_r = false;
      int var7 = Math.max(0, (int)((var5 - var6) * this.f_d));
      int var8 = Math.min(this.f_b - 1, (int)((var5 + var6) * this.f_d) + 1);
      int var9 = Math.max(0, (int)((var4 - var6) * this.f_d));
      int var10 = Math.min(this.f_c - 1, (int)(var4 * this.f_d));

      for (int var11 = var9; var11 <= var10; var11++) {
         for (int var12 = var7; var12 <= var8; var12++) {
            float var13 = (var12 + 0.5F) / this.f_d - var5;
            float var14 = (var11 + 0.5F) / this.f_d - var4;
            float var15 = d((var6 - (float)Math.sqrt(var13 * var13 + var14 * var14)) * this.f_d + 0.5F);
            if (var15 > 0.0F) {
               this.a(var11 * this.f_b + var12, var1, (0.13F + 0.07F * (-var14 / var6)) * var15);
            }
         }
      }

      this.a(var2x -> {
         float var3x = (var2x - this.f_e * 0.2F) / (95.0F * this.f_g);
         return var4 - 20.0F * this.f_g * (float)Math.exp(-var3x * var3x) * (0.8F + 0.2F * c(var2x * 0.09F / this.f_g));
      }, var3, 0.085F, 22.0F * this.f_g, 0.0F);

      for (int var16 = 0; var16 < 4; var16++) {
         float var19 = this.f_e * (0.12F + 0.25F * var16);
         float var22 = this.f_f * (0.3F + 0.1F * a(var16, 3));

         for (int var25 = 0; var25 < 5; var25++) {
            this.b(
               var19 + (var25 - 2.0F) * 15.0F * this.f_g,
               var22 + 3.0F * this.f_g * a(var16 * 5 + var25, 4),
               (12.0F + 8.0F * a(var16 * 5 + var25, 5)) * this.f_g,
               5.0F * this.f_g,
               16777215,
               0.05F,
               0.035F
            );
         }
      }

      this.a(2.6F * this.f_g);

      for (int var17 = 0; var17 < 15; var17++) {
         float var20 = (var17 + 0.5F) / 15.0F;
         float var23 = var4 + 3.0F * this.f_g + (this.f_f - var4) * var20 * var20;
         float var26 = var6 * (0.9F - 0.5F * var20) * (0.55F + 0.45F * a(var17, 7));
         this.a(
            var5 - var26 + (a(var17, 8) - 0.5F) * 18.0F * this.f_g,
            var23,
            var5 + var26 + (a(var17, 9) - 0.5F) * 18.0F * this.f_g,
            var23 + (0.9F + 1.6F * var20) * this.f_g,
            var1,
            0.17F * (1.0F - 0.5F * var20),
            0.17F * (1.0F - 0.5F * var20)
         );
      }

      this.a(0.0F, var4 - 0.5F * this.f_g, this.f_e, var4 + 0.5F * this.f_g, var2, 0.14F, 0.14F);
      this.a(1.2F * this.f_g);
      GuiBackgroundEffects.I_a var18 = var1x -> this.f_f * 0.97F
         - 28.0F * this.f_g * (float)Math.exp(-(var1x - this.f_e * 0.04F) * (var1x - this.f_e * 0.04F) / (300.0F * this.f_g * 150.0F * this.f_g))
         - 22.0F * this.f_g * (float)Math.exp(-(var1x - this.f_e * 0.97F) * (var1x - this.f_e * 0.97F) / (220.0F * this.f_g * 110.0F * this.f_g));
      this.a(var18, var3, 0.13F, 60.0F * this.f_g, 0.5F);
      this.b(this.f_e * 0.1F, var18.y(this.f_e * 0.1F) + 3.0F * this.f_g, 190.0F * this.f_g, 0.36F, var3, 0.155F);
      this.b(this.f_e * 0.19F, var18.y(this.f_e * 0.19F) + 3.0F * this.f_g, 128.0F * this.f_g, 0.18F, var3, 0.13F);
      this.b(this.f_e * 0.95F, var18.y(this.f_e * 0.95F) + 3.0F * this.f_g, 165.0F * this.f_g, -0.34F, var3, 0.155F);
      float var21 = this.f_e * 0.4F;
      this.a(
         var3,
         0.14F,
         0.14F,
         var21 - 12.0F * this.f_g,
         var4 - 2.0F * this.f_g,
         var21 + 12.0F * this.f_g,
         var4 - 2.0F * this.f_g,
         var21 + 8.0F * this.f_g,
         var4 + 2.0F * this.f_g,
         var21 - 8.0F * this.f_g,
         var4 + 2.0F * this.f_g
      );
      this.a(var3, 0.14F, 0.12F, var21, var4 - 26.0F * this.f_g, var21 + 11.0F * this.f_g, var4 - 4.0F * this.f_g, var21, var4 - 4.0F * this.f_g);
      this.a(
         var3,
         0.12F,
         0.11F,
         var21 - 1.5F * this.f_g,
         var4 - 21.0F * this.f_g,
         var21 - 1.5F * this.f_g,
         var4 - 4.0F * this.f_g,
         var21 - 8.0F * this.f_g,
         var4 - 4.0F * this.f_g
      );
      this.a(1.3F * this.f_g);

      for (int var24 = 0; var24 < 8; var24++) {
         float var27 = this.f_e * (0.08F + 0.84F * a(var24, 11));
         float var28 = this.f_f * (0.5F + 0.36F * a(var24, 12));
         this.b(var27, var28, 1.2F * this.f_g, 1.2F * this.f_g, var1, 0.34F, 0.34F);
         this.a(var27, var28, 4.5F * this.f_g, b(var1, 14221210, 0.4F));
      }

      this.a(0.7F * this.f_g);
   }

   private void k() {
      int var1 = b(this.f_s, 16777215, 0.3F);
      int var2 = b(this.f_t, 16777215, 0.3F);
      float var3 = this.f_e * 0.76F;
      float var4 = this.f_f * 0.3F;
      float var5 = 50.0F * this.f_g;
      this.f_r = true;
      this.b(var3, var4, var5 * 2.3F, var2, 0.07F);
      this.f_r = false;
      this.a(var3, var4, var5 * 2.05F, var5 * 0.5F, -0.38F, 3.1416F, 6.2832F, 7.0F * this.f_g, b(var2, 16777215, 0.3F), 0.1F);
      this.b(var3, var4, var5, var5, var2, 0.15F, 0.085F);

      for (int var6 = 0; var6 < 4; var6++) {
         float var7 = var4 - var5 * 0.62F + var5 * 0.36F * var6;
         float var8 = (float)Math.sqrt(Math.max(0.0F, var5 * var5 - (var7 - var4) * (var7 - var4))) * 0.96F;
         this.a(var3 - var8, var7, var3 + var8, var7 + var5 * 0.11F, b(var2, this.f_s, 0.6F), 0.17F, 0.15F);
      }

      this.a(var3, var4, var5 * 2.05F, var5 * 0.5F, -0.38F, 0.0F, 3.1416F, 7.0F * this.f_g, b(var2, 16777215, 0.3F), 0.15F);
      this.a(var3, var4, var5 * 1.62F, var5 * 0.39F, -0.38F, 0.0F, 3.1416F, 2.4F * this.f_g, 16777215, 0.13F);
      this.b(this.f_e * 0.2F, this.f_f * 0.26F, 13.0F * this.f_g, 13.0F * this.f_g, var1, 0.11F, 0.07F);
      this.b(this.f_e * 0.185F, this.f_f * 0.25F, 3.0F * this.f_g, 3.0F * this.f_g, var1, 0.14F, 0.14F);
      this.a(1.5F * this.f_g);
      this.a(var1x -> this.f_f * 0.8F + a(var1x / this.f_g, 0.016F, 9.0F) * 26.0F * this.f_g, var2, 0.075F, 110.0F * this.f_g, 0.3F);
      this.a(2.6F * this.f_g);
      GuiBackgroundEffects.I_a var18 = var1x -> this.f_f * 0.9F
         - 26.0F * this.f_g * (float)Math.exp(-(var1x - this.f_e * 0.5F) * (var1x - this.f_e * 0.5F) / (340.0F * this.f_g * 170.0F * this.f_g))
         + a(var1x / this.f_g + 50.0F, 0.035F, 4.0F) * 5.0F * this.f_g;
      float var19 = this.f_e * 0.5F;
      float var20 = var18.y(var19) + 4.0F * this.f_g;
      this.a(var19 - 26.0F * this.f_g, var20 - 26.0F * this.f_g, var19 + 26.0F * this.f_g, var20, var1, 0.16F, 0.15F);
      this.b(var19, var20 - 26.0F * this.f_g, 26.0F * this.f_g, 26.0F * this.f_g, var1, 0.17F, 0.16F);
      this.a(var19 - 31.0F * this.f_g, var20 - 28.0F * this.f_g, var19 + 31.0F * this.f_g, var20 - 24.5F * this.f_g, var1, 0.18F, 0.18F);
      this.a(
         var19 + 4.0F * this.f_g, var20 - 36.0F * this.f_g, var19 + 34.0F * this.f_g, var20 - 66.0F * this.f_g, 8.0F * this.f_g, 6.0F * this.f_g, var1, 0.17F
      );
      float var9 = this.f_e * 0.27F;
      float var10 = var18.y(var9) + 2.0F * this.f_g;
      this.a(var9, var10, var9, var10 - 24.0F * this.f_g, 2.0F * this.f_g, 1.6F * this.f_g, var1, 0.15F);
      this.a(var9, var10 - 34.0F * this.f_g, 15.0F * this.f_g, 15.0F * this.f_g, 0.0F, 0.2F, 2.6F, 3.0F * this.f_g, var1, 0.16F);
      this.a(var9 - 4.0F * this.f_g, var10 - 24.0F * this.f_g, var9 - 12.0F * this.f_g, var10 - 40.0F * this.f_g, 1.0F * this.f_g, 0.8F * this.f_g, var1, 0.15F);
      float var11 = this.f_e * 0.86F;
      float var12 = var18.y(var11) + 2.0F * this.f_g;
      this.a(var11, var12, var11, var12 - 44.0F * this.f_g, 1.5F * this.f_g, 0.8F * this.f_g, var1, 0.15F);
      this.a(var11 - 7.0F * this.f_g, var12, var11, var12 - 26.0F * this.f_g, 0.9F * this.f_g, 0.9F * this.f_g, var1, 0.13F);
      this.a(var11 + 7.0F * this.f_g, var12, var11, var12 - 26.0F * this.f_g, 0.9F * this.f_g, 0.9F * this.f_g, var1, 0.13F);
      this.a(var18, var1, 0.13F, 70.0F * this.f_g, 0.45F);
      this.a(1.2F * this.f_g);
      int var13 = b(this.f_t, 16769192, 0.5F);
      this.a(var19 - 3.0F * this.f_g, var20 - 15.0F * this.f_g, var19 + 3.0F * this.f_g, var20 - 6.0F * this.f_g, var13, 0.4F, 0.4F);
      this.a(var19, var20 - 10.0F * this.f_g, 6.5F * this.f_g, var13);
      this.b(var11, var12 - 45.0F * this.f_g, 1.5F * this.f_g, 1.5F * this.f_g, 16747146, 0.45F, 0.45F);
      this.a(var11, var12 - 45.0F * this.f_g, 5.0F * this.f_g, 16747146);

      for (int var14 = 0; var14 < 26; var14++) {
         float var15 = this.f_e * (0.04F + 0.92F * a(var14, 21));
         float var16 = this.f_f * (0.1F + 0.54F * a(var14, 22));
         float var17 = (0.7F + 1.0F * a(var14, 23)) * this.f_g;
         this.b(var15, var16, var17, var17, 16777215, 0.3F, 0.3F);
         if (var14 < 12) {
            this.a(var15, var16, 3.6F * this.f_g, b(this.f_s, 16777215, 0.7F));
         }
      }

      this.a(0.65F * this.f_g);
   }

   private void l() {
      int var1 = b(this.f_s, 16777215, 0.6F);
      int var2 = b(this.f_t, 16777215, 0.45F);
      int var3 = b(this.f_t, 16774360, 0.65F);
      float var4 = this.f_e * 0.78F;
      float var5 = this.f_f * 0.28F;
      float var6 = 46.0F * this.f_g;
      this.f_r = true;
      this.b(var4, var5, var6 * 2.4F, var3, 0.08F);
      this.f_r = false;
      int var7 = Math.max(0, (int)((var4 - var6) * this.f_d));
      int var8 = Math.min(this.f_b - 1, (int)((var4 + var6) * this.f_d) + 1);
      int var9 = Math.max(0, (int)((var5 - var6) * this.f_d));
      int var10 = Math.min(this.f_c - 1, (int)((var5 + var6) * this.f_d) + 1);

      for (int var11 = var9; var11 <= var10; var11++) {
         for (int var12 = var7; var12 <= var8; var12++) {
            float var13 = (var12 + 0.5F) / this.f_d;
            float var14 = (var11 + 0.5F) / this.f_d;
            float var15 = (float)Math.sqrt((var13 - var4) * (var13 - var4) + (var14 - var5) * (var14 - var5));
            float var16 = (float)Math.sqrt(
               (var13 - var4 + var6 * 0.4F) * (var13 - var4 + var6 * 0.4F) + (var14 - var5 + var6 * 0.16F) * (var14 - var5 + var6 * 0.16F)
            );
            float var17 = Math.min(d((var6 - var15) * this.f_d + 0.5F), d((var16 - var6 * 0.86F) * this.f_d + 0.5F));
            if (var17 > 0.0F) {
               this.a(var11 * this.f_b + var12, var3, 0.2F * var17);
            }
         }
      }

      this.a(this.f_f * 0.74F, 30.0F * this.f_g, 11, var2, 0.07F);
      this.a(3.0F * this.f_g);
      float var20 = this.f_e * 0.56F;
      float var21 = this.f_f * 0.56F;
      float var22 = this.f_g * 1.1F;
      int var23 = b(this.f_s, 16777215, 0.35F);
      this.a(
         var23,
         0.17F,
         0.1F,
         var20 - 62.0F * var22,
         var21,
         var20 - 50.0F * var22,
         var21 - 7.0F * var22,
         var20 - 20.0F * var22,
         var21 - 11.0F * var22,
         var20 + 24.0F * var22,
         var21 - 9.0F * var22,
         var20 + 56.0F * var22,
         var21 - 5.0F * var22,
         var20 + 64.0F * var22,
         var21,
         var20 + 44.0F * var22,
         var21 + 22.0F * var22,
         var20 + 30.0F * var22,
         var21 + 30.0F * var22,
         var20 + 22.0F * var22,
         var21 + 54.0F * var22,
         var20 + 8.0F * var22,
         var21 + 48.0F * var22,
         var20 - 2.0F * var22,
         var21 + 82.0F * var22,
         var20 - 14.0F * var22,
         var21 + 50.0F * var22,
         var20 - 30.0F * var22,
         var21 + 40.0F * var22,
         var20 - 40.0F * var22,
         var21 + 18.0F * var22
      );
      this.a(var20 - 16.0F * var22, var21 - 10.0F * var22, var20 - 14.0F * var22, var21 - 36.0F * var22, 4.2F * var22, 2.8F * var22, var23, 0.17F);

      for (int var24 = 0; var24 < 9; var24++) {
         float var26 = 6.2832F * a(var24, 3);
         float var28 = (float)Math.sqrt(a(var24, 4)) * 20.0F * var22;
         this.b(
            var20 - 14.0F * var22 + (float)Math.cos(var26) * var28,
            var21 - 50.0F * var22 + (float)Math.sin(var26) * var28 * 0.75F,
            (9.0F + 5.0F * a(var24, 5)) * var22,
            (8.0F + 4.0F * a(var24, 5)) * var22,
            var24 % 2 == 0 ? var2 : var23,
            0.17F,
            0.13F
         );
      }

      this.a(var20 + 26.0F * var22, var21 - 26.0F * var22, var20 + 44.0F * var22, var21 - 7.0F * var22, var23, 0.16F, 0.16F);
      this.a(
         var23,
         0.17F,
         0.17F,
         var20 + 22.0F * var22,
         var21 - 25.0F * var22,
         var20 + 35.0F * var22,
         var21 - 39.0F * var22,
         var20 + 48.0F * var22,
         var21 - 25.0F * var22
      );
      float var25 = this.f_e * 0.25F;
      float var27 = this.f_f * 0.36F;
      this.b(var25, var27, 21.0F * this.f_g, 24.0F * this.f_g, var2, 0.15F, 0.1F);
      this.a(
         var2,
         0.12F,
         0.12F,
         var25 - 14.0F * this.f_g,
         var27 + 17.0F * this.f_g,
         var25 + 14.0F * this.f_g,
         var27 + 17.0F * this.f_g,
         var25 + 4.5F * this.f_g,
         var27 + 34.0F * this.f_g,
         var25 - 4.5F * this.f_g,
         var27 + 34.0F * this.f_g
      );
      this.a(var25 - 4.5F * this.f_g, var27 + 37.0F * this.f_g, var25 + 4.5F * this.f_g, var27 + 44.0F * this.f_g, var23, 0.17F, 0.17F);

      for (int var29 = -1; var29 <= 1; var29++) {
         this.a(
            var25,
            var27,
            21.0F * this.f_g * Math.abs((float)var29) * 0.55F + (var29 == 0 ? 0.3F * this.f_g : 0.0F),
            24.0F * this.f_g,
            0.0F,
            var29 < 0 ? 1.5708F : -1.5708F,
            var29 < 0 ? 4.7124F : 1.5708F,
            0.9F * this.f_g,
            16777215,
            0.13F
         );
      }

      this.a(1.3F * this.f_g);
      this.f_r = true;
      this.a(
         16777215,
         0.16F,
         0.0F,
         var20 + 50.0F * var22,
         var21 - 2.0F * var22,
         var20 + 56.0F * var22,
         var21 - 2.0F * var22,
         var20 + 60.0F * var22,
         var21 + 110.0F * var22,
         var20 + 46.0F * var22,
         var21 + 110.0F * var22
      );
      this.f_r = false;
      this.a(var20 + 32.0F * var22, var21 - 20.0F * var22, var20 + 38.0F * var22, var21 - 13.0F * var22, var3, 0.42F, 0.42F);
      this.a(var20 + 35.0F * var22, var21 - 16.5F * var22, 6.5F * this.f_g, var3);
      this.a(1.0F * this.f_g);
      this.a(this.f_f * 0.9F, 40.0F * this.f_g, 57, var1, 0.105F);
      this.a(2.0F * this.f_g);

      for (int var30 = 0; var30 < 16; var30++) {
         float var18 = this.f_e * (0.05F + 0.9F * a(var30, 21));
         float var19 = this.f_f * (0.1F + 0.5F * a(var30, 22));
         if (var30 % 4 == 0) {
            this.a(var18, var19, 4.4F * this.f_g, 1.3F * this.f_g, 4, 0.0F, 16777215, 0.3F);
         } else {
            this.b(var18, var19, 1.2F * this.f_g, 1.2F * this.f_g, 16777215, 0.3F, 0.3F);
         }

         if (var30 < 11) {
            this.a(var18, var19, 4.2F * this.f_g, var30 % 2 == 0 ? var2 : var1);
         }
      }

      this.a(0.6F * this.f_g);
   }

   private void a(float var1, float var2, int var3, int var4, float var5) {
      int var6 = Math.max(6, (int)(this.f_e / (var2 * 0.9F)));

      for (int var7 = 0; var7 <= var6; var7++) {
         float var8 = this.f_e * var7 / var6 + (a(var7, var3) - 0.5F) * var2 * 0.6F;
         float var9 = var2 * (0.75F + 0.75F * a(var7, var3 + 1));
         this.b(var8, var1 + var2 * 0.2F - var9 * 0.5F, var9, var9 * 0.8F, var4, var5, var5 * 0.55F);
         this.b(var8 + var9 * 0.6F, var1 + var2 * 0.3F, var9 * 0.7F, var9 * 0.55F, var4, var5, var5 * 0.6F);
      }

      this.a(var2x -> var1 + var2 * 0.3F, var4, var5 * 0.75F, var2 * 2.4F, 0.2F);
   }

   private void m() {
      int var1 = b(this.f_t, 16765562, 0.6F);
      int var2 = b(this.f_s, 16777215, 0.35F);
      this.f_r = true;
      float[][] var3 = new float[][]{{0.16F, 0.56F}, {0.48F, 0.3F}, {0.84F, 0.58F}};

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = this.f_e * var3[var4][0];
         float var6 = this.f_e * var3[var4][1];
         this.a(
            var4 == 1 ? var1 : var2,
            0.085F,
            0.0F,
            var5 - 4.0F * this.f_g,
            -4.0F * this.f_g,
            var5 + 4.0F * this.f_g,
            -4.0F * this.f_g,
            var6 + 62.0F * this.f_g,
            this.f_f * 0.96F,
            var6 - 62.0F * this.f_g,
            this.f_f * 0.96F
         );
      }

      this.a(4.5F * this.f_g);
      this.f_r = false;

      for (int var17 = 0; var17 < 2; var17++) {
         float var19 = var17 == 0 ? 1.0F : -1.0F;
         float var21 = var17 == 0 ? 0.0F : this.f_e;

         for (int var7 = 0; var7 < 6; var7++) {
            float var8 = var21 + var19 * var7 * 15.0F * this.f_g;
            float var9 = var8 + var19 * 15.0F * this.f_g;
            float var10 = this.f_f * (0.98F - 0.035F * var7 * var7);
            this.a(
               var2,
               var7 % 2 == 0 ? 0.105F : 0.07F,
               var7 % 2 == 0 ? 0.06F : 0.04F,
               var8,
               0.0F,
               var9,
               0.0F,
               var9 - var19 * 4.0F * this.f_g,
               var10,
               var8 - var19 * 2.0F * this.f_g,
               Math.min(this.f_f, var10 + 16.0F * this.f_g)
            );
         }
      }

      this.a(2.2F * this.f_g);
      float var18 = this.f_e * 0.6F;
      float var20 = this.f_f * 0.58F;
      float var22 = this.f_g * 1.15F;
      this.a(var18, var20 + 20.0F * var22, var18 - 44.0F * var22, this.f_f * 0.985F, 3.4F * var22, 2.4F * var22, var2, 0.16F);
      this.a(var18, var20 + 20.0F * var22, var18 + 44.0F * var22, this.f_f * 0.985F, 3.4F * var22, 2.4F * var22, var2, 0.16F);
      this.a(var18, var20 + 20.0F * var22, var18 + 3.0F * var22, this.f_f * 0.985F, 3.4F * var22, 2.4F * var22, var2, 0.15F);
      this.a(var18 - 8.0F * var22, var20 + 14.0F * var22, var18 + 8.0F * var22, var20 + 24.0F * var22, var2, 0.17F, 0.17F);
      this.a(var18 - 34.0F * var22, var20 - 18.0F * var22, var18 + 30.0F * var22, var20 + 16.0F * var22, var2, 0.18F, 0.15F);
      this.b(var18 - 20.0F * var22, var20 - 36.0F * var22, 21.0F * var22, 21.0F * var22, var2, 0.17F, 0.15F);
      this.b(var18 + 17.0F * var22, var20 - 31.0F * var22, 16.0F * var22, 16.0F * var22, var2, 0.17F, 0.15F);
      this.a(
         var2,
         0.18F,
         0.16F,
         var18 + 30.0F * var22,
         var20 - 9.0F * var22,
         var18 + 46.0F * var22,
         var20 - 9.0F * var22,
         var18 + 62.0F * var22,
         var20 - 19.0F * var22,
         var18 + 62.0F * var22,
         var20 + 17.0F * var22,
         var18 + 46.0F * var22,
         var20 + 7.0F * var22,
         var18 + 30.0F * var22,
         var20 + 7.0F * var22
      );
      this.a(var18 - 46.0F * var22, var20 - 8.0F * var22, var18 - 34.0F * var22, var20 + 4.0F * var22, var2, 0.17F, 0.17F);
      float var23 = this.f_e * 0.27F;
      float var24 = this.f_f * 0.975F;
      this.a(var23 - 16.0F * this.f_g, var24, var23 + 16.0F * this.f_g, var24 - 34.0F * this.f_g, 2.2F * this.f_g, 2.2F * this.f_g, var2, 0.14F);
      this.a(var23 + 16.0F * this.f_g, var24, var23 - 16.0F * this.f_g, var24 - 34.0F * this.f_g, 2.2F * this.f_g, 2.2F * this.f_g, var2, 0.14F);
      this.a(var23 - 19.0F * this.f_g, var24 - 38.0F * this.f_g, var23 + 19.0F * this.f_g, var24 - 33.0F * this.f_g, var2, 0.16F, 0.16F);
      this.a(
         var23 - 17.0F * this.f_g, var24 - 34.0F * this.f_g, var23 - 17.0F * this.f_g, var24 - 70.0F * this.f_g, 2.0F * this.f_g, 2.0F * this.f_g, var2, 0.14F
      );
      this.a(
         var23 + 17.0F * this.f_g, var24 - 34.0F * this.f_g, var23 + 17.0F * this.f_g, var24 - 70.0F * this.f_g, 2.0F * this.f_g, 2.0F * this.f_g, var2, 0.14F
      );
      this.a(var23 - 18.0F * this.f_g, var24 - 68.0F * this.f_g, var23 + 18.0F * this.f_g, var24 - 56.0F * this.f_g, var1, 0.16F, 0.14F);
      float var25 = this.f_e * 0.86F;
      float var26 = this.f_f * 0.93F;
      this.a(var25 - 22.0F * this.f_g, var26 - 24.0F * this.f_g, var25 + 22.0F * this.f_g, var26 + 4.0F * this.f_g, var2, 0.15F, 0.13F);
      this.a(
         var2,
         0.18F,
         0.18F,
         var25 - 22.0F * this.f_g,
         var26 - 26.0F * this.f_g,
         var25 - 20.0F * this.f_g,
         var26 - 35.0F * this.f_g,
         var25 + 24.0F * this.f_g,
         var26 - 43.0F * this.f_g,
         var25 + 23.0F * this.f_g,
         var26 - 33.0F * this.f_g
      );
      this.a(1.2F * this.f_g);

      for (int var11 = 0; var11 < 2; var11++) {
         float var12 = var11 == 0 ? var18 - 20.0F * var22 : var18 + 17.0F * var22;
         float var13 = var11 == 0 ? var20 - 36.0F * var22 : var20 - 31.0F * var22;
         float var14 = var11 == 0 ? 21.0F * var22 : 16.0F * var22;
         this.d(var12, var13, var14 * 0.82F, 1.1F * var22, var1, 0.24F);

         for (int var15 = 0; var15 < 3; var15++) {
            float var16 = 2.0944F * var15 + 0.5F * var11;
            this.b(
               var12 + (float)Math.cos(var16) * var14 * 0.46F, var13 + (float)Math.sin(var16) * var14 * 0.46F, var14 * 0.2F, var14 * 0.2F, var1, 0.22F, 0.22F
            );
         }

         this.b(var12, var13, var14 * 0.12F, var14 * 0.12F, var1, 0.3F, 0.3F);
      }

      this.b(var18 + 58.0F * var22, var20 - 1.0F * var22, 5.0F * var22, 12.0F * var22, var1, 0.26F, 0.2F);
      this.a(var18 + 58.0F * var22, var20 - 4.0F * var22, 9.0F * this.f_g, var1);
      this.b(var18 - 40.0F * var22, var20 - 2.0F * var22, 2.0F * var22, 2.0F * var22, 16743050, 0.5F, 0.5F);
      this.a(var18 - 40.0F * var22, var20 - 2.0F * var22, 5.0F * this.f_g, 16743050);

      for (int var27 = 0; var27 < 4; var27++) {
         float var29 = (var27 + 0.2F) / 4.0F;
         this.a(
            var1,
            0.26F,
            0.26F,
            var25 - 21.0F * this.f_g + 44.0F * this.f_g * var29,
            var26 - 26.0F * this.f_g - 8.0F * this.f_g * var29 - 8.0F * this.f_g,
            var25 - 21.0F * this.f_g + 44.0F * this.f_g * (var29 + 0.12F),
            var26 - 26.0F * this.f_g - 8.0F * this.f_g * (var29 + 0.12F) - 8.0F * this.f_g,
            var25 - 21.0F * this.f_g + 44.0F * this.f_g * (var29 + 0.12F) - 3.0F * this.f_g,
            var26 - 26.0F * this.f_g - 8.0F * this.f_g * (var29 + 0.12F) + 1.0F * this.f_g,
            var25 - 21.0F * this.f_g + 44.0F * this.f_g * var29 - 3.0F * this.f_g,
            var26 - 26.0F * this.f_g - 8.0F * this.f_g * var29 + 1.0F * this.f_g
         );
      }

      for (int var28 = 0; var28 < 9; var28++) {
         float var30 = this.f_e * (0.1F + 0.8F * a(var28, 21));
         float var31 = this.f_f * (0.14F + 0.5F * a(var28, 22));
         this.a(var30, var31, (3.6F + 3.0F * a(var28, 23)) * this.f_g, 1.2F * this.f_g, 4, 0.0F, var1, 0.28F);
         if (var28 < 7) {
            this.a(var30, var31, 5.0F * this.f_g, var1);
         }
      }

      this.a(0.7F * this.f_g);
   }

   private void a(float var1, float var2, float var3, float var4, int var5, float var6) {
      this.a(var1 - var4 * 0.1F, var2 - var3 * 0.14F, var1 + var4 * 0.1F, var2, var5, var6, var6);

      for (int var7 = 0; var7 < 4; var7++) {
         float var8 = var2 - var3 + var3 * 0.72F * var7 / 4.0F;
         float var9 = var2 - var3 + var3 * 0.88F * Math.min(1.0F, (var7 + 1.5F) / 4.0F);
         float var10 = var4 * (0.34F + 0.66F * (var7 + 1.0F) / 4.0F);
         this.a(var5, var6, var6 * 0.85F, var1, var8, var1 + var10, var9, var1 - var10, var9);
      }
   }

   private void a(float var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      int var9 = 2 * var5 + 1;
      float[] var10 = new float[(var9 + 1) * 2];
      var10[0] = var1;
      var10[1] = var2;
      float var11 = (var3 - var2) * 0.2F;

      for (int var12 = 0; var12 < var9; var12++) {
         float var13 = (float)var12 / (var9 - 1);
         float var14 = 1.0F - Math.abs(var13 - 0.5F) * 2.0F;
         var10[(var12 + 1) * 2] = var1 + var4 - 2.0F * var4 * var13;
         var10[(var12 + 1) * 2 + 1] = (var12 % 2 == 0 ? var3 : var3 - var11) + var14 * var11 * 0.55F;
      }

      this.a(var6, var7, var8, var10);
   }

   private void b(float var1, float var2, float var3, float var4, int var5, float var6) {
      float var7 = var1 + var3 * var4;
      float var8 = var2 - var3;
      this.b(var1, var2, var1 + var3 * var4 * 0.15F, var2 - var3 * 0.6F, var7, var8, var3 * 0.06F, var3 * 0.032F, var5, var6);

      for (int var9 = 0; var9 < 9; var9++) {
         float var10 = -3.0F + 2.86F * var9 / 8.0F + 0.12F * (a(var9, (int)(var1 * 3.0F)) - 0.5F);
         float var11 = var3 * (0.36F + 0.1F * a(var9, 7 + (int)var1));
         float var12 = (float)Math.cos(var10);
         float var13 = (float)Math.sin(var10);
         float var14 = var7 + var12 * var11;
         float var15 = var8 + var13 * var11 * 0.6F + var11 * 0.5F;
         float var16 = var7 + var12 * var11 * 0.55F;
         float var17 = var8 + var13 * var11 * 0.75F - var11 * 0.1F;
         float[] var18 = new float[52];

         for (int var19 = 0; var19 <= 12; var19++) {
            float var20 = var19 / 12.0F;
            float var21 = 1.0F - var20;
            var18[var19 * 2] = var21 * var21 * var7 + 2.0F * var21 * var20 * var16 + var20 * var20 * var14;
            var18[var19 * 2 + 1] = var21 * var21 * var8 + 2.0F * var21 * var20 * var17 + var20 * var20 * var15;
            float var22 = var11 * 0.17F * (float)Math.sin(3.141592653589793 * Math.min(1.0F, var20 * 1.1F));
            var18[(25 - var19) * 2] = var18[var19 * 2] - var12 * var22 * 0.2F;
            var18[(25 - var19) * 2 + 1] = var18[var19 * 2 + 1] + var22;
         }

         this.a(var5, var6, var6 * 0.8F, var18);
      }

      this.b(var7, var8 + var3 * 0.02F, var3 * 0.035F, var3 * 0.035F, var5, var6, var6);
   }

   private void a(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, float var9) {
      this.b(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private void b(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, float var9) {
      float var10 = (a(var7, 61) - 0.5F) * 0.5F;
      float var11 = var1 + (float)Math.cos(var3 + var10) * var4 * 0.5F;
      float var12 = var2 + (float)Math.sin(var3 + var10) * var4 * 0.5F;
      float var13 = var1 + (float)Math.cos(var3) * var4;
      float var14 = var2 + (float)Math.sin(var3) * var4;
      this.b(var1, var2, var11, var12, var13, var14, var5, var5 * 0.62F, var8, var9);
      if (var6 <= 0) {
         if (this.f_B < this.f_z.length) {
            this.f_z[this.f_B] = var13;
            this.f_A[this.f_B] = var14;
            this.f_B++;
         }
      } else {
         int var15 = var6 >= 3 ? 2 : (a(var7, 62) > 0.5F ? 3 : 2);

         for (int var16 = 0; var16 < var15; var16++) {
            float var17 = (var16 - (var15 - 1.0F) / 2.0F) * (0.62F + 0.25F * a(var7 * 3 + var16, 63));
            this.b(
               var13,
               var14,
               var3 + var17 + (a(var7 * 5 + var16, 64) - 0.5F) * 0.3F,
               var4 * (0.62F + 0.16F * a(var7 * 7 + var16, 65)),
               var5 * 0.62F,
               var6 - 1,
               var7 * 3 + var16 + 1,
               var8,
               var9
            );
         }
      }
   }

   private void a(float var1, float var2, float var3, int var4, float var5) {
      for (int var6 = 0; var6 < 5; var6++) {
         float var7 = 1.2566F * var6 - 1.5708F;
         this.b(var1 + (float)Math.cos(var7) * var3 * 0.55F, var2 + (float)Math.sin(var7) * var3 * 0.55F, var3 * 0.5F, var3 * 0.5F, var4, var5, var5);
      }
   }

   private void c(float var1, float var2, float var3, float var4, int var5, float var6) {
      float var7 = (float)Math.cos(var4);
      float var8 = (float)Math.sin(var4);
      float[] var9 = new float[16];

      for (int var10 = 0; var10 < 8; var10++) {
         double var11 = 6.283185307179586 * var10 / 8.0;
         float var13 = (float)Math.cos(var11) * var3;
         float var14 = (float)Math.sin(var11) * var3 * 0.42F * (0.4F + 0.6F * Math.abs((float)Math.sin(var11)));
         var9[var10 * 2] = var1 + var13 * var7 - var14 * var8;
         var9[var10 * 2 + 1] = var2 + var13 * var8 + var14 * var7;
      }

      this.a(var5, var6, var6, var9);
   }

   private void a(float var1, float var2, float var3, float var4, int var5, float var6, int var7, float var8) {
      float[] var9 = new float[var5 * 4];

      for (int var10 = 0; var10 < var5 * 2; var10++) {
         double var11 = var6 + 3.141592653589793 * var10 / var5;
         float var13 = var10 % 2 == 0 ? var3 : var4;
         var9[var10 * 2] = var1 + (float)Math.cos(var11) * var13;
         var9[var10 * 2 + 1] = var2 + (float)Math.sin(var11) * var13;
      }

      this.a(var7, var8, var8, var9);
   }

   private void d(float var1, float var2, float var3, float var4, int var5, float var6) {
      this.a(var1, var2, var3, var3, 0.0F, 0.0F, 6.2832F, var4, var5, var6);
   }

   private void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      int var11 = Math.max(8, (int)(Math.max(var3, var4) * this.f_d * 0.5F));
      float var12 = (float)Math.cos(var5);
      float var13 = (float)Math.sin(var5);
      float var14 = 0.0F;
      float var15 = 0.0F;

      for (int var16 = 0; var16 <= var11; var16++) {
         double var17 = var6 + (double)(var7 - var6) * var16 / var11;
         float var19 = (float)Math.cos(var17) * var3;
         float var20 = (float)Math.sin(var17) * var4;
         float var21 = var1 + var19 * var12 - var20 * var13;
         float var22 = var2 + var19 * var13 + var20 * var12;
         if (var16 > 0) {
            this.a(var14, var15, var21, var22, var8, var8, var9, var10);
         }

         var14 = var21;
         var15 = var22;
      }
   }

   private void b(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      float var11 = var1;
      float var12 = var2;

      for (int var13 = 1; var13 <= 10; var13++) {
         float var14 = var13 / 10.0F;
         float var15 = 1.0F - var14;
         float var16 = var15 * var15 * var1 + 2.0F * var15 * var14 * var3 + var14 * var14 * var5;
         float var17 = var15 * var15 * var2 + 2.0F * var15 * var14 * var4 + var14 * var14 * var6;
         this.a(var11, var12, var16, var17, var7 + (var8 - var7) * (var14 - 0.1F), var7 + (var8 - var7) * var14, var9, var10);
         var11 = var16;
         var12 = var17;
      }
   }

   private void a(float var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8) {
      float var9 = var3 - var1;
      float var10 = var4 - var2;
      float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
      if (!(var11 < 1.0E-4F)) {
         float var12 = 1.0F / this.f_d;
         var5 = Math.max(var12, var5);
         var6 = Math.max(var12, var6);
         float var13 = -var10 / var11 * 0.5F;
         float var14 = var9 / var11 * 0.5F;
         this.a(
            var7,
            var8,
            var8,
            var1 + var13 * var5,
            var2 + var14 * var5,
            var3 + var13 * var6,
            var4 + var14 * var6,
            var3 - var13 * var6,
            var4 - var14 * var6,
            var1 - var13 * var5,
            var2 - var14 * var5
         );
         if (var6 * this.f_d > 2.5F) {
            this.b(var3, var4, var6 * 0.5F, var6 * 0.5F, var7, var8, var8);
         }
      }
   }

   private void a(float var1, float var2, float var3, float var4, int var5, float var6, float var7) {
      this.a(var5, var6, var7, var1, var2, var3, var2, var3, var4, var1, var4);
   }

   private void a(int var1, float var2, float var3, float... var4) {
      int var5 = var4.length / 2;
      float var6 = 3.4028235E38F;
      float var7 = -3.4028235E38F;

      for (int var8 = 0; var8 < var5; var8++) {
         var6 = Math.min(var6, var4[var8 * 2 + 1]);
         var7 = Math.max(var7, var4[var8 * 2 + 1]);
      }

      if (this.f_q.length < var5) {
         this.f_q = new float[var5 * 2];
      }

      int var23 = Math.max(0, (int)Math.floor(var6 * this.f_d));
      int var9 = Math.min(this.f_c - 1, (int)Math.ceil(var7 * this.f_d));
      boolean var10 = (var7 - var6) * this.f_d < 1.0F;

      for (int var11 = var23; var11 <= var9; var11++) {
         float var12 = var10 ? (var6 + var7) * 0.5F : (var11 + 0.5F) / this.f_d;
         if (!var10 || var11 == (int)(var12 * this.f_d)) {
            int var13 = 0;
            int var14 = 0;

            for (int var15 = var5 - 1; var14 < var5; var15 = var14++) {
               float var16 = var4[var14 * 2 + 1];
               float var17 = var4[var15 * 2 + 1];
               if (var16 > var12 != var17 > var12) {
                  this.f_q[var13++] = var4[var14 * 2] + (var12 - var16) / (var17 - var16) * (var4[var15 * 2] - var4[var14 * 2]);
               }
            }

            if (var13 >= 2) {
               Arrays.sort(this.f_q, 0, var13);
               float var24 = var7 - var6 < 1.0E-4F ? 0.0F : d((var12 - var6) / (var7 - var6));
               float var25 = var2 + (var3 - var2) * var24;

               for (int var26 = 0; var26 + 1 < var13; var26 += 2) {
                  float var27 = this.f_q[var26] * this.f_d;
                  float var18 = this.f_q[var26 + 1] * this.f_d;
                  int var19 = Math.max(0, (int)Math.floor(var27));
                  int var20 = Math.min(this.f_b - 1, (int)Math.floor(var18));

                  for (int var21 = var19; var21 <= var20; var21++) {
                     float var22 = Math.min(var21 + 1.0F, var18) - Math.max(var21, var27);
                     if (var22 > 0.0F) {
                        this.a(var11 * this.f_b + var21, var1, var25 * Math.min(1.0F, var22));
                     }
                  }
               }
            }
         }
      }
   }

   private void b(float var1, float var2, float var3, float var4, int var5, float var6, float var7) {
      var3 = Math.max(var3, 0.5F / this.f_d);
      var4 = Math.max(var4, 0.5F / this.f_d);
      int var8 = Math.max(0, (int)Math.floor((var1 - var3) * this.f_d) - 1);
      int var9 = Math.min(this.f_b - 1, (int)Math.ceil((var1 + var3) * this.f_d) + 1);
      int var10 = Math.max(0, (int)Math.floor((var2 - var4) * this.f_d) - 1);
      int var11 = Math.min(this.f_c - 1, (int)Math.ceil((var2 + var4) * this.f_d) + 1);
      float var12 = Math.min(var3, var4) * this.f_d;

      for (int var13 = var10; var13 <= var11; var13++) {
         float var14 = ((var13 + 0.5F) / this.f_d - var2) / var4;
         float var15 = var6 + (var7 - var6) * d(var14 * 0.5F + 0.5F);

         for (int var16 = var8; var16 <= var9; var16++) {
            float var17 = ((var16 + 0.5F) / this.f_d - var1) / var3;
            float var18 = (float)Math.sqrt(var17 * var17 + var14 * var14);
            float var19 = d((1.0F - var18) * var12 + 0.5F);
            if (var19 > 0.0F) {
               this.a(var13 * this.f_b + var16, var5, var15 * var19);
            }
         }
      }
   }

   private void b(float var1, float var2, float var3, int var4, float var5) {
      boolean var6 = this.f_r;
      this.f_r = true;
      int var7 = Math.max(0, (int)((var1 - var3) * this.f_d));
      int var8 = Math.min(this.f_b - 1, (int)((var1 + var3) * this.f_d) + 1);
      int var9 = Math.max(0, (int)((var2 - var3) * this.f_d));
      int var10 = Math.min(this.f_c - 1, (int)((var2 + var3) * this.f_d) + 1);

      for (int var11 = var9; var11 <= var10; var11++) {
         for (int var12 = var7; var12 <= var8; var12++) {
            float var13 = ((var12 + 0.5F) / this.f_d - var1) / var3;
            float var14 = ((var11 + 0.5F) / this.f_d - var2) / var3;
            float var15 = var13 * var13 + var14 * var14;
            if (var15 < 1.0F) {
               this.a(var11 * this.f_b + var12, var4, var5 * (1.0F - var15) * (1.0F - var15));
            }
         }
      }

      this.f_r = var6;
   }

   private void a(GuiBackgroundEffects.I_a var1, int var2, float var3, float var4, float var5) {
      for (int var6 = 0; var6 < this.f_b; var6++) {
         float var7 = var1.y((var6 + 0.5F) / this.f_d) * this.f_d;
         int var8 = Math.max(0, (int)Math.floor(var7));

         for (int var9 = var8; var9 < this.f_c; var9++) {
            float var10 = (var9 + 0.5F - var7) / (var4 * this.f_d);
            float var11 = var3 * (var5 + (1.0F - var5) * Math.max(0.0F, 1.0F - var10));
            if (var11 <= 0.003F) {
               if (var5 <= 0.0F) {
                  break;
               }
            } else {
               this.a(var9 * this.f_b + var6, var2, var11 * (var9 == var8 ? d(var9 + 1.0F - var7) : 1.0F));
            }
         }
      }
   }

   private void a(float var1, float var2, float var3, int var4) {
      if (this.f_u.f_d < 22 && var1 > 6.0F && var2 > 6.0F && var1 < this.f_e - 6.0F && var2 < this.f_f - 6.0F) {
         this.f_u.f_e[this.f_u.f_d] = var1;
         this.f_u.f_f[this.f_u.f_d] = var2;
         this.f_u.f_g[this.f_u.f_d] = var3;
         this.f_u.f_h[this.f_u.f_d] = var4 | 0xFF000000;
         this.f_u.f_d++;
      }
   }

   private void a(int var1, int var2, float var3) {
      if (!(var3 <= 0.003F)) {
         float var4 = (var2 >> 16 & 0xFF) / 255.0F;
         float var5 = (var2 >> 8 & 0xFF) / 255.0F;
         float var6 = (var2 & 0xFF) / 255.0F;
         float var7 = this.f_k[var1];
         if (this.f_r) {
            float var8 = var3 + var7 * (1.0F - var3);
            float var9 = var7 * (1.0F - var3) / var8;
            float var10 = var3 / var8;
            this.f_h[var1] = this.f_h[var1] * var9 + var4 * var10;
            this.f_i[var1] = this.f_i[var1] * var9 + var5 * var10;
            this.f_j[var1] = this.f_j[var1] * var9 + var6 * var10;
            this.f_k[var1] = var8;
         } else {
            float var11 = var7 <= 0.0F ? 1.0F : Math.min(1.0F, var3 / Math.max(var7, 0.02F));
            this.f_h[var1] = this.f_h[var1] + (var4 - this.f_h[var1]) * var11;
            this.f_i[var1] = this.f_i[var1] + (var5 - this.f_i[var1]) * var11;
            this.f_j[var1] = this.f_j[var1] + (var6 - this.f_j[var1]) * var11;
            this.f_k[var1] = Math.max(var7, var3);
         }
      }
   }

   private void a(float var1) {
      int var2 = this.f_b * this.f_c;

      for (int var3 = 0; var3 < var2; var3++) {
         this.f_h[var3] = this.f_h[var3] * this.f_k[var3];
         this.f_i[var3] = this.f_i[var3] * this.f_k[var3];
         this.f_j[var3] = this.f_j[var3] * this.f_k[var3];
      }

      int var6 = Math.round(var1 * this.f_d * 0.62F);
      if (var6 >= 1) {
         for (int var4 = 0; var4 < 3; var4++) {
            this.a(this.f_h, var6);
            this.a(this.f_i, var6);
            this.a(this.f_j, var6);
            this.a(this.f_k, var6);
         }
      }

      for (int var7 = 0; var7 < var2; var7++) {
         float var5 = 1.0F - this.f_k[var7];
         this.f_l[var7] = this.f_h[var7] + this.f_l[var7] * var5;
         this.f_m[var7] = this.f_i[var7] + this.f_m[var7] * var5;
         this.f_n[var7] = this.f_j[var7] + this.f_n[var7] * var5;
         this.f_o[var7] = this.f_k[var7] + this.f_o[var7] * var5;
      }

      Arrays.fill(this.f_h, 0.0F);
      Arrays.fill(this.f_i, 0.0F);
      Arrays.fill(this.f_j, 0.0F);
      Arrays.fill(this.f_k, 0.0F);
      this.f_r = false;
   }

   private void a(float[] var1, int var2) {
      float var3 = 1.0F / (2 * var2 + 1);

      for (int var4 = 0; var4 < this.f_c; var4++) {
         int var5 = var4 * this.f_b;
         float var6 = 0.0F;

         for (int var7 = -var2; var7 <= var2; var7++) {
            var6 += var1[var5 + Math.max(0, Math.min(this.f_b - 1, var7))];
         }

         for (int var12 = 0; var12 < this.f_b; var12++) {
            this.f_p[var5 + var12] = var6 * var3;
            var6 += var1[var5 + Math.min(this.f_b - 1, var12 + var2 + 1)] - var1[var5 + Math.max(0, var12 - var2)];
         }
      }

      for (int var8 = 0; var8 < this.f_b; var8++) {
         float var9 = 0.0F;

         for (int var10 = -var2; var10 <= var2; var10++) {
            var9 += this.f_p[Math.max(0, Math.min(this.f_c - 1, var10)) * this.f_b + var8];
         }

         for (int var11 = 0; var11 < this.f_c; var11++) {
            var1[var11 * this.f_b + var8] = var9 * var3;
            var9 += this.f_p[Math.min(this.f_c - 1, var11 + var2 + 1) * this.f_b + var8] - this.f_p[Math.max(0, var11 - var2) * this.f_b + var8];
         }
      }
   }

   private GuiBackgroundEffects.I_b b(float var1) {
      int[] var2 = new int[this.f_b * this.f_c];
      float var3 = 0.75F;
      float var4 = Math.max(0.0F, var1 - var3);

      for (int var5 = 0; var5 < this.f_c; var5++) {
         float var6 = (var5 + 0.5F) / this.f_d;

         for (int var7 = 0; var7 < this.f_b; var7++) {
            int var8 = var5 * this.f_b + var7;
            float var9 = this.f_o[var8];
            if (!(var9 <= 0.002F)) {
               float var10 = (var7 + 0.5F) / this.f_d;
               float var11 = Math.max(Math.max(var3 + var4 - var10, var10 - (this.f_e - var3 - var4)), 0.0F);
               float var12 = Math.max(Math.max(var3 + var4 - var6, var6 - (this.f_f - var3 - var4)), 0.0F);
               float var13 = !(var11 > 0.0F) && !(var12 > 0.0F) ? -1.0F : (float)Math.sqrt(var11 * var11 + var12 * var12) - var4;
               float var14 = d(0.5F - var13 * this.f_d);
               if (!(var14 <= 0.0F)) {
                  int var15 = Math.round(d(this.f_l[var8] / var9) * 255.0F);
                  int var16 = Math.round(d(this.f_m[var8] / var9) * 255.0F);
                  int var17 = Math.round(d(this.f_n[var8] / var9) * 255.0F);
                  var2[var8] = Math.round(d(var9 * var14) * 255.0F) << 24 | var15 << 16 | var16 << 8 | var17;
               }
            }
         }
      }

      this.f_u.f_a = var2;
      this.f_u.f_b = this.f_b;
      this.f_u.f_c = this.f_c;
      return this.f_u;
   }

   private static float a(float var0, float var1, float var2) {
      float var3 = 0.0F;
      float var4 = 0.55F;
      float var5 = var1;

      for (int var6 = 0; var6 < 4; var6++) {
         float var7 = var0 * var5 + var2 * (var6 + 1) * 1.37F;
         var7 -= (float)Math.floor(var7);
         var3 += var4 * Math.abs(var7 * 2.0F - 1.0F);
         var4 *= 0.5F;
         var5 *= 2.13F;
      }

      return var3;
   }

   private static float c(float var0) {
      return (float)Math.sin(var0);
   }

   private static float a(int var0, int var1) {
      double var2 = Math.sin(var0 * 127.1 + var1 * 311.7) * 43758.5453;
      return (float)(var2 - Math.floor(var2));
   }

   private static float d(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static int b(int var0, int var1, float var2) {
      var2 = d(var2);
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      return Math.round(var3 + (var6 - var3) * var2) << 16 | Math.round(var4 + (var7 - var4) * var2) << 8 | Math.round(var5 + (var8 - var5) * var2);
   }

   private interface I_a {
      float y(float var1);
   }

   public static final class I_b {
      public int[] f_a;
      public int f_b;
      public int f_c;
      public int f_d;
      public float[] f_e = new float[22];
      public float[] f_f = new float[22];
      public float[] f_g = new float[22];
      public int[] f_h = new int[22];
   }
}
