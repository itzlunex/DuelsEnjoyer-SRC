package com.duelsenjoyer.client.module.render;

final class SkyColorMath {
   static final float f_a = -20.0F;
   private static final float f_b = 110.0F;
   private static final float f_c = 1.5F;

   private SkyColorMath() {
   }

   static float a(float var0) {
      float var1 = 1.0F - var0;
      return -20.0F + 110.0F * (float)Math.pow(Math.max(0.0F, var1), 1.5);
   }

   static float b(float var0) {
      float var1 = (float)Math.pow(Math.max(0.0F, (var0 - -20.0F) / 110.0F), 0.6666666865348816);
      return 1.0F - Math.min(1.0F, var1);
   }

   static void a(SkyColorMath.I_a var0, float var1, float var2, float[] var3) {
      a(var0, var2, var3);
      a(var0.f_d, var0.f_f, var0.f_g, var0.f_h, var0.f_i, var1, var2, var3);
      a(var0.f_e, var0.f_j, var0.f_k, var0.f_l, var0.f_m, var1, var2, var3);
      if (var0.f_y > 0.0F) {
         float var4 = e(var1 - var0.f_ad) * (float)Math.cos(Math.toRadians((var2 + var0.f_x) * 0.5F));
         float var5 = var2 - var0.f_x;
         float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
         float var7 = 0.5F * (float)Math.exp(-var6 / 3.0F) + 0.32F * (float)Math.exp(-var6 / 11.0F) + 0.22F * (float)Math.exp(-var6 / 34.0F);
         var7 *= 0.75F + 0.25F * (float)Math.exp(-Math.max(0.0F, var2) / 12.0F);
         a(var3, var0.f_z, var7 * var0.f_y);
      }

      if (var0.f_t > 0.0F) {
         float var8 = e(var1 - var0.f_ad);
         float var10 = 1.0F + 0.6F * (float)Math.exp(-(var8 * var8) / 4900.0F);
         float var11 = var0.f_t * var10 * (var2 >= 0.0F ? (float)Math.exp(-var2 / 7.5F) : (float)Math.exp(var2 / 3.0F));
         if (var11 > 0.002F) {
            var11 = Math.min(0.85F, var11);
            var3[0] += (Math.max(var3[0], var0.f_u) - var3[0]) * var11;
            var3[1] += (Math.max(var3[1], var0.f_v) - var3[1]) * var11;
            var3[2] += (Math.max(var3[2], var0.f_w) - var3[2]) * var11;
         }
      }

      if (var0.f_A > 0.0F && var2 > -3.0F) {
         float var9 = (var2 - 8.0F) / 5.5F;
         a(var3, var0.f_B, var0.f_A * (float)Math.exp(-var9 * var9));
      }
   }

   private static void a(int var0, float var1, float var2, float var3, float var4, float var5, float var6, float[] var7) {
      if (!(var4 <= 0.0F)) {
         float var8 = e(var5 - var1);
         float var9 = var2 >= 360.0F ? 1.0F : (float)Math.exp(-(var8 * var8) / (var2 * var2));
         var9 *= var6 >= 0.0F ? (float)Math.exp(-var6 / var3) : (float)Math.exp(var6 / (var3 * 0.35F));
         var9 *= var4;
         if (!(var9 <= 5.0E-4F)) {
            float var10 = a(var0, 16) * var9;
            float var11 = a(var0, 8) * var9;
            float var12 = a(var0, 0) * var9;
            var7[0] = 1.0F - (1.0F - var7[0]) * (1.0F - Math.min(1.0F, var10));
            var7[1] = 1.0F - (1.0F - var7[1]) * (1.0F - Math.min(1.0F, var11));
            var7[2] = 1.0F - (1.0F - var7[2]) * (1.0F - Math.min(1.0F, var12));
         }
      }
   }

   private static void a(SkyColorMath.I_a var0, float var1, float[] var2) {
      float[] var3 = var0.f_a;
      int[] var4 = var0.f_b;
      if (var1 <= var3[0]) {
         float var7 = d(Math.min(1.0F, (var3[0] - var1) / 14.0F));
         a(var4[0], var0.f_c, var7, var2);
      } else {
         for (int var5 = 0; var5 < var3.length - 1; var5++) {
            if (var1 <= var3[var5 + 1]) {
               float var6 = d((var1 - var3[var5]) / (var3[var5 + 1] - var3[var5]));
               a(var4[var5], var4[var5 + 1], var6, var2);
               return;
            }
         }

         a(var4[var4.length - 1], var4[var4.length - 1], 0.0F, var2);
      }
   }

   static void a(SkyColorMath.I_a var0, float[] var1) {
      if (var0.f_E > 0.0F) {
         float var2 = 0.299F * var1[0] + 0.587F * var1[1] + 0.114F * var1[2];
         float var3 = (1.0F - var2) * (1.0F - var2) * var0.f_E;
         float var4 = var2 * var2 * var0.f_E;

         for (int var5 = 0; var5 < 3; var5++) {
            int var6 = 16 - var5 * 8;
            float var7 = 2.0F * a(var0.f_C, var6);
            var1[var5] *= 1.0F + (var7 - 1.0F) * var3;
            var1[var5] = 1.0F - (1.0F - var1[var5]) * (1.0F - a(var0.f_D, var6) * var4 * 0.35F);
         }
      }

      if (var0.f_F != 1.0F) {
         float var8 = 0.299F * var1[0] + 0.587F * var1[1] + 0.114F * var1[2];
         var1[0] = var8 + (var1[0] - var8) * var0.f_F;
         var1[1] = var8 + (var1[1] - var8) * var0.f_F;
         var1[2] = var8 + (var1[2] - var8) * var0.f_F;
      }

      var1[0] = c(var1[0]);
      var1[1] = c(var1[1]);
      var1[2] = c(var1[2]);
   }

   static void a(SkyColorMath.I_a var0, int[] var1, int var2, int var3, int var4) {
      float var5 = (var4 + 0.5F) / var3;
      float var6 = a(var5);
      float[] var7 = new float[3];
      double var8 = Math.toRadians(var6);
      float var10 = (float)Math.cos(var8);
      float var11 = (float)Math.sin(var8);

      for (int var12 = 0; var12 < var2; var12++) {
         float var13 = (var12 + 0.5F) / var2 * 360.0F;
         a(var0, var13, var6, var7);
         double var14 = Math.toRadians(var13);
         float var16 = (float)(-Math.sin(var14)) * var10;
         float var17 = (float)Math.cos(var14) * var10;
         float var18 = 1.0F / (1.0F + Math.max(0.0F, var11));
         float var19 = var16 * var18;
         float var20 = var17 * var18;
         if (var0.f_p > 0.0F && var6 > -5.0F) {
            a(var0, var19, var20, var6, var7);
         }

         float var21 = 0.0F;
         if (var0.f_am > 0.0F && var6 > -4.0F) {
            var21 = b(var0, var16, var17, var11, var7);
         }

         if (var0.f_ar > 0.0F && var6 > 2.0F) {
            b(var0, var13, var6, var7);
         }

         if (var0.f_av >= 0.3F && var6 > 0.5F) {
            a(var0, var12, var4, var21, var6, var7);
         }

         a(var0, var7);
         var1[var4 * var2 + var12] = 0xFF000000 | a(var7, var12, var4);
      }
   }

   private static void a(SkyColorMath.I_a var0, float var1, float var2, float var3, float[] var4) {
      float var5 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 * 1.3F + 2.0F, var2 * 1.3F + 8.0F, 3, var0.f_ax + 3);
      float var6 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 * 1.3F + 9.0F, var2 * 1.3F + 1.0F, 3, var0.f_ax + 5);
      float var7 = var1 * 2.6F + var5 * 0.9F + 11.0F;
      float var8 = var2 * 2.6F + var6 * 0.9F + 5.0F;
      float var9 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var7, var8, 6, var0.f_ax + 7);
      float var10 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 * 1.7F + 3.0F - var6 * 0.4F, var2 * 1.7F + 19.0F + var5 * 0.4F, 4, var0.f_ax + 13);
      float var11 = d(c((var3 + 5.0F) / 25.0F));
      float var12 = d(c((var9 + 0.12F) / 0.65F)) * var0.f_p * var11;
      int var13 = a(var0.f_n, var0.f_o, c(0.5F + var10 * 1.3F));
      var4[0] += (a(var13, 16) - var4[0]) * var12 * 0.7F;
      var4[1] += (a(var13, 8) - var4[1]) * var12 * 0.7F;
      var4[2] += (a(var13, 0) - var4[2]) * var12 * 0.7F;
      a(var4, var13, var12 * 0.35F);
      if (var0.f_q > 0.0F) {
         float var14 = 1.0F - Math.abs(com.duelsenjoyer.client.util.MusicPlayerUtil.a(var7 * 1.9F + 4.0F, var8 * 1.9F + 7.0F, 5, var0.f_ax + 17));
         float var15 = (float)Math.pow(c(var14), 7.0) * d(c((var9 + 0.3F) / 0.6F));
         a(var4, var0.f_r, var15 * var0.f_q * var11);
      }

      float var16 = d(c((-var9 - 0.18F) / 0.3F)) * var0.f_p * 0.35F * var11;
      var4[0] *= 1.0F - var16;
      var4[1] *= 1.0F - var16;
      var4[2] *= 1.0F - var16 * 0.7F;
   }

   private static void a(SkyColorMath.I_a var0, int var1, int var2, float var3, float var4, float[] var5) {
      float var6 = Math.min(1.0F, var0.f_av) * d(c((var4 - 0.5F) / 14.0F));
      float var7 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 * 3 + 1, var2 * 7 + var0.f_ax);
      if (var7 < 0.005F + var3 * 0.1F) {
         float var8 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 + 17, var2 * 5 + var0.f_ax * 3);
         float var9 = (0.08F + 0.42F * var8 * var8 * var8) * var6;
         a(var5, var8 > 0.86F ? -6456 : (var8 < 0.3F ? -3745537 : -723201), var9);
      }

      int var13 = var1 >> 1;
      int var14 = var2 >> 1;
      float var10 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var13 * 11 + 5, var14 * 13 + var0.f_ax + 91);
      if (var10 < 6.0E-4F + var3 * 0.008F) {
         float var11 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var13 + 3, var14 * 3 + var0.f_ax);
         float var12 = (0.1F + 0.28F * var11) * var6 * ((var1 & 1) == 0 && (var2 & 1) == 0 ? 1.0F : 0.55F);
         a(var5, var11 > 0.8F ? -8784 : (var11 < 0.35F ? -4666113 : -1), var12);
      }
   }

   private static float b(SkyColorMath.I_a var0, float var1, float var2, float var3, float[] var4) {
      float var5 = var1 * var0.f_aC + var3 * var0.f_aD + var2 * var0.f_aE;
      float var6 = (float)Math.toDegrees(Math.asin(Math.max(-1.0F, Math.min(1.0F, var5))));
      float var7 = var1 * var0.f_aF + var3 * var0.f_aG + var2 * var0.f_aH;
      float var8 = var1 * var0.f_aI + var3 * var0.f_aJ + var2 * var0.f_aK;
      float var9 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var7 * 2.2F + 4.0F, var8 * 2.2F + 9.0F, 3, var0.f_ax + 41) * 5.0F;
      float var10 = 10.0F + 4.0F * com.duelsenjoyer.client.util.MusicPlayerUtil.a(var7 * 1.3F + 1.0F, var8 * 1.3F + 2.0F, 2, var0.f_ax + 43);
      float var11 = (var6 - var9) / var10;
      float var12 = (float)Math.exp(-var11 * var11);
      if (var12 < 0.004F) {
         return 0.0F;
      }

      float var13 = 1.0F / (1.0F + Math.max(0.0F, var3));
      float var14 = var1 * var13 * 7.0F;
      float var15 = var2 * var13 * 7.0F;
      float var16 = c(0.5F + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var14 + 3.0F, var15 + 8.0F, 6, var0.f_ax + 45) * 1.1F);
      float var17 = c(0.5F + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var14 * 3.1F + 1.0F, var15 * 3.1F + 5.0F, 4, var0.f_ax + 47) * 1.4F);
      float var18 = (float)Math.pow(c(0.5F + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var14 * 7.5F + 9.0F, var15 * 7.5F + 4.0F, 3, var0.f_ax + 53) * 1.5F), 3.0);
      float var19 = (float)Math.exp(-var11 * var11 * 4.0F);
      float var20 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var14 * 0.9F + 5.0F, var15 * 0.9F + 1.0F, 3, var0.f_ax + 55) * 0.6F;
      float var21 = d(c((com.duelsenjoyer.client.util.MusicPlayerUtil.a(var14 * 1.6F + 7.0F + var20, var15 * 1.6F + 2.0F - var20, 5, var0.f_ax + 49) + 0.05F) / 0.35F))
         * var19;
      float var22 = var12 * (0.35F + 0.65F * var16) * (0.72F + 0.28F * var17) * (1.0F - 0.75F * var21) * var0.f_am;
      var22 += var12 * var19 * var18 * 0.35F * var0.f_am * (1.0F - var21);
      var22 *= d(c((var3 * 57.3F + 4.0F) / 22.0F));
      int var23 = a(var0.f_ap, var0.f_aq, c(0.5F + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var14 * 0.6F + 2.0F, var15 * 0.6F + 6.0F, 2, var0.f_ax + 51) * 1.2F));
      a(var4, var23, var22);
      float var24 = var19 * var16 * var16 * var0.f_am * 0.25F;
      a(var4, -7484, var24);
      float var25 = var21 * var12 * 0.35F * var0.f_am;
      var4[0] *= 1.0F - var25;
      var4[1] *= 1.0F - var25;
      var4[2] *= 1.0F - var25 * 0.8F;
      return var12 * (1.0F - 0.6F * var21);
   }

   private static void b(SkyColorMath.I_a var0, float var1, float var2, float[] var3) {
      double var4 = Math.toRadians(var1);
      float var6 = (float)Math.cos(var4);
      float var7 = (float)Math.sin(var4);

      for (int var8 = 0; var8 < 3; var8++) {
         float var9 = 26.0F + var8 * 15.0F;
         float var10 = var9
            + 9.0F * (float)Math.sin(var4 * (2 + var8) + var8 * 1.9F)
            + 4.0F * (float)Math.sin(var4 * (5 + var8 * 2) + var8 * 0.7F)
            + 3.0F * com.duelsenjoyer.client.util.MusicPlayerUtil.a(var6 * 2.0F + var8 * 5.0F, var7 * 2.0F, 3, var0.f_ax + 61 + var8);
         float var11 = 5.5F + 2.5F * (float)Math.sin(var4 * 3.0 + var8 * 2.3F);
         float var12 = var2 - var10;
         float var13 = (float)Math.pow(0.5 + 0.5 * Math.sin(var4 * (70 + var8 * 23) + 3.0 * Math.sin(var4 * 7.0 + var8)), 2.0);
         float var14 = (float)Math.pow(0.5 + 0.5 * Math.sin(var4 * (151 + var8 * 37) + 2.0 * Math.sin(var4 * 13.0 + var8 * 2.0) + var8), 4.0);
         float var15 = 2.2F * (1.0F + 2.6F * var13 * var14 + 0.8F * var13);
         float var16 = var12 < 0.0F ? (float)Math.exp(-(var12 * var12) / (var11 * var11 * 0.12F)) : (float)Math.exp(-(var12 * var12) / (var11 * var11 * var15));
         if (!(var16 < 0.004F)) {
            float var17 = d(c(0.35F + 0.65F * (float)Math.sin(var4 * (var8 == 1 ? 1 : 2) + var8 * 2.6F)));
            float var18 = 0.55F + 0.3F * var13 + 0.25F * var14;
            float var19 = var16 * var17 * var18 * var0.f_ar * (var8 == 0 ? 1.0F : 0.75F);
            float var20 = c(var12 / (var11 * 1.6F));
            int var21 = a(a(var0.f_as, var0.f_at, c(1.0F - Math.abs(var12) / (var11 * 0.5F)) * 0.7F), var0.f_au, var20);
            a(var3, var21, var19);
         }
      }
   }

   static void a(float[] var0, int var1, float var2) {
      var2 = c(var2);
      var0[0] = 1.0F - (1.0F - var0[0]) * (1.0F - a(var1, 16) * var2);
      var0[1] = 1.0F - (1.0F - var0[1]) * (1.0F - a(var1, 8) * var2);
      var0[2] = 1.0F - (1.0F - var0[2]) * (1.0F - a(var1, 0) * var2);
   }

   private static float a(SkyColorMath.I_a var0, float var1, float var2, float var3, float var4, float var5, float[] var6) {
      float var7 = var0.f_ay;
      float var8 = var0.f_az;
      float var9 = var1 * var7 - var2 * var8;
      float var10 = var1 * var8 + var2 * var7;
      var9 /= var0.f_N;
      float var11 = Math.min(3.0F, var3);
      float var12 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var9 * 0.45F + 5.2F + var5 * 0.31F, var10 * 0.45F + 1.3F - var5 * 0.17F, var11, var0.f_ax + 101);
      float var13 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var9 * 0.45F + 8.3F - var5 * 0.23F, var10 * 0.45F + 2.8F + var5 * 0.29F, var11, var0.f_ax + 202);
      var9 += var0.f_P * var12 + var5 * 0.09F;
      var10 += var0.f_P * var13 - var5 * 0.05F;
      float var14 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var9, var10, var3, var0.f_ax);
      float var15 = c(0.5F + var14 * 0.85F);
      if (var0.f_M > 0.0F && var3 > 1.5F) {
         float var16 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var9 * 2.3F + var5 * 0.4F, var10 * 2.3F, var0.f_ax + 55, null);
         float var17 = 1.0F - Math.min(1.0F, var16);
         float var18 = var0.f_M * Math.min(1.0F, (var3 - 1.5F) / 1.5F);
         var15 = var15 * (1.0F - var18) + var15 * (0.55F + 0.75F * var17) * var18;
      }

      float var24 = 1.0F - var4 - var0.f_L;
      float var25 = 1.0F - var4 + var0.f_L;
      float var26 = d(c((var15 - var24) / (var25 - var24)));
      var6[0] = Math.max(0.0F, (var15 - var24) / Math.max(0.05F, 1.0F - var24) * 1.3F);
      if (var0.f_X > 0.0F && var3 > 3.0F && var26 > 0.0F && var26 < 0.98F) {
         float var19 = c(0.5F + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var9 * 5.7F + 3.3F + var5 * 0.5F, var10 * 5.7F + 7.1F, var3 - 2.5F, var0.f_ax + 66) * 1.1F);
         float var20 = var0.f_X * Math.min(1.0F, (var3 - 3.0F) / 1.5F);
         var26 = c(var26 - var20 * var19 * (1.0F - var26) * 0.9F);
         var26 = var26 * var26 * (3.0F - 2.0F * var26) * 0.35F + var26 * 0.65F;
      }

      return var26;
   }

   static void a(SkyColorMath.I_a var0, int[] var1, int var2, int var3, int var4, float var5) {
      float var6 = (var4 + 0.5F) / var3;
      float var7 = a(var6);
      float[] var8 = new float[3];
      int var9 = var4 * var2;
      if (!(var0.f_K <= 0.0F) && !(var7 < 0.25F)) {
         double var51 = Math.toRadians(var7);
         float var12 = (float)Math.tan(var51);
         float var13 = (float)Math.sin(var51);
         float var14 = var0.f_R / var12;
         float var15 = (float)Math.toRadians(Math.abs(a(var6 + 1.0F / var3) - var7));
         float var16 = var0.f_R / (var13 * var13) * var15;
         float var17 = var14 * (float)(6.283185307179586 / var2);
         float var18 = Math.max(var16, var17) * var0.f_Q;
         float var19 = f((float)(Math.log(1.0 / (2.5 * var18)) / Math.log(2.0)) + 1.0F);
         float var20 = Math.max(1.0F, var19 - 1.5F);
         float var21 = Math.max(1.0F, var19 - 3.0F);
         float var22 = d(c((var7 - 0.4F) / 5.0F));
         float var23 = (float)Math.pow(1.0F - d(c(var7 / 20.0F)), 2.0) * 0.7F;
         float var24 = var0.f_aA * 0.13F;
         float var25 = var0.f_aB * 0.13F;
         float[] var26 = new float[1];
         int var27 = a(var0.f_ab, var0.a(), 0.16F);
         float var28 = Math.min(0.95F, var0.f_K + var0.f_al * (1.0F - d(c((var7 - 2.0F) / 16.0F))));

         for (int var29 = 0; var29 < var2; var29++) {
            float var30 = (var29 + 0.5F) / var2 * 360.0F;
            double var31 = Math.toRadians(var30);
            float var33 = (float)(-Math.sin(var31));
            float var34 = (float)Math.cos(var31);
            float var35 = var33 * var14 * var0.f_Q;
            float var36 = var34 * var14 * var0.f_Q;
            float var37 = a(var0, var35, var36, var19, var28, var5, var26);
            float var38 = var26[0];
            a(var0, var30, var7, var8);
            if (var37 <= 0.002F) {
               a(var0, var8);
               var1[var9 + var29] = a(var8, var29, var4);
            } else {
               a(var0, var35 + var24 * var0.f_Q, var36 + var25 * var0.f_Q, var20, var28, var5, var26);
               float var39 = var26[0];
               a(var0, var35 + var24 * 2.8F * var0.f_Q, var36 + var25 * 2.8F * var0.f_Q, var21, var28, var5, var26);
               float var40 = var26[0];
               float var41 = c(0.58F + (var38 - var39 * 0.7F - var40 * 0.3F) * var0.f_W * 0.8F - (var39 + var40) * 0.12F);
               var41 = a(var41, Math.max(var41, 0.78F), (1.0F - var37) * (1.0F - var37));
               if (var0.f_U > 0.0F) {
                  float var42 = var0.f_U * (1.0F - d(c(var7 / 45.0F))) * (0.55F + 0.45F * (1.0F - var37));
                  var41 = Math.max(var41, var42);
               }

               var41 = (float)Math.pow(var41, 1.15);
               int var54 = var0.f_Z;
               if (var0.f_Y > 0.0F) {
                  float var43 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var35 * 0.21F + 3.0F, var36 * 0.21F + 9.0F, 2, var0.f_ax + 88);
                  var54 = a(var0.f_Z, var0.f_aa, c(0.5F + var43 * 1.6F) * var0.f_Y);
               }

               float var55 = a(a(var27, 16), a(var54, 16), var41);
               float var44 = a(a(var27, 8), a(var54, 8), var41);
               float var45 = a(a(var27, 0), a(var54, 0), var41);
               float var46 = 1.0F - (var0.f_T + 0.07F) * Math.min(1.0F, var38) * var37 * (0.6F + 0.4F * (1.0F - var41));
               var55 *= var46;
               var44 *= var46;
               var45 *= var46;
               float var47 = e(var30 - var0.f_ad);
               float var48 = (float)Math.exp(-(var47 * var47) / 3025.0F) * (1.0F - d(c(var7 / 70.0F)));
               float var49 = c((1.0F - var37) * (1.0F - var37) * (0.25F + 0.95F * var48) * var0.f_V + var48 * 0.18F * var0.f_V * var37);
               var55 = a(var55, a(var0.f_ac, 16), var49);
               var44 = a(var44, a(var0.f_ac, 8), var49);
               var45 = a(var45, a(var0.f_ac, 0), var49);
               var55 = a(var55, var8[0], var23);
               var44 = a(var44, var8[1], var23);
               var45 = a(var45, var8[2], var23);
               float var50 = c((float)Math.pow(var37, 0.85) * var0.f_S * var22 * a(var0, var30, var7));
               var8[0] = var55;
               var8[1] = var44;
               var8[2] = var45;
               a(var0, var8);
               var1[var9 + var29] = a(var50, var29, var4) << 24 | a(var8, var29, var4);
            }
         }
      } else {
         for (int var10 = 0; var10 < var2; var10++) {
            a(var0, (var10 + 0.5F) / var2 * 360.0F, Math.max(0.0F, var7), var8);
            a(var0, var8);
            var1[var9 + var10] = a(var8, var10, var4);
         }
      }
   }

   private static float a(SkyColorMath.I_a var0, float var1, float var2) {
      if (var0.f_J <= 0.0F) {
         return 1.0F;
      }

      float var3 = e(var1 - var0.f_G) * (float)Math.cos(Math.toRadians(var2));
      float var4 = var2 - var0.f_H;
      return 1.0F - var0.f_J * (float)Math.exp(-(var3 * var3 + var4 * var4) / (var0.f_I * var0.f_I));
   }

   static void b(SkyColorMath.I_a var0, int[] var1, int var2, int var3, int var4) {
      float var5 = (var4 + 0.5F) / var3;
      float var6 = a(var5);
      float[] var7 = new float[3];
      float[] var8 = new float[1];
      int var9 = var4 * var2;
      if (!(var0.f_ag <= 0.0F) && !(var6 < 0.5F)) {
         double var39 = Math.toRadians(var6);
         float var12 = (float)Math.tan(var39);
         float var13 = (float)Math.sin(var39);
         float var14 = 2.2F;
         float var15 = var14 / var12;
         float var16 = (float)Math.toRadians(Math.abs(a(var5 + 1.0F / var3) - var6));
         float var17 = Math.max(var14 / (var13 * var13) * var16, var15 * (float)(6.283185307179586 / var2)) * var0.f_ah;
         float var18 = f((float)(Math.log(1.0 / (2.5 * var17)) / Math.log(2.0)) + 1.0F);
         float var19 = d(c((var6 - 1.0F) / 8.0F));

         for (int var20 = 0; var20 < var2; var20++) {
            float var21 = (var20 + 0.5F) / var2 * 360.0F;
            double var22 = Math.toRadians(var21);
            float var24 = (float)(-Math.sin(var22)) * var15 * var0.f_ah;
            float var25 = (float)Math.cos(var22) * var15 * var0.f_ah;
            float var26;
            float var27;
            if (var0.f_ak) {
               float var28 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var24 * 0.9F + 4.0F, var25 * 0.9F + 2.0F, Math.min(3.0F, var18), var0.f_ax + 79) * 0.45F;
               float var29 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var24 * 0.9F + 8.0F, var25 * 0.9F + 6.0F, Math.min(3.0F, var18), var0.f_ax + 80) * 0.45F;
               float var30 = com.duelsenjoyer.client.util.MusicPlayerUtil.a((var24 + var28) * 1.8F + 3.0F, (var25 + var29) * 1.8F + 1.0F, var0.f_ax + 77, var8);
               float var31 = var8[0] - var30;
               float var32 = (float)Math.pow(1.0F - d(c(var31 / 0.22F)), 2.0);
               float var33 = com.duelsenjoyer.client.util.MusicPlayerUtil.a((var24 - var29) * 3.3F + 9.0F, (var25 + var28) * 3.3F + 4.0F, var0.f_ax + 78, var8);
               float var34 = (float)Math.pow(1.0F - d(c((var8[0] - var33) / 0.2F)), 2.0);
               float var35 = 0.45F + 0.55F * c(0.5F + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var24 * 0.5F, var25 * 0.5F, 3.0F, var0.f_ax + 81));
               var32 *= var35;
               var34 *= var35;
               float var36 = d(c((var6 - 18.0F) / 40.0F));
               var26 = c((var32 * 0.8F + var34 * 0.35F) * var36 * var0.f_ag * Math.min(1.0F, var18 / 2.0F));
               var27 = 0.6F + 0.4F * var32;
            } else {
               float var41 = var0.f_ay;
               float var43 = var0.f_az;
               float var45 = (var24 * var41 - var25 * var43) / var0.f_af;
               float var46 = var24 * var43 + var25 * var41;
               float var48 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var45 * 0.6F + 2.0F, var46 * 0.6F + 7.0F, Math.min(3.0F, var18), var0.f_ax + 303);
               float var49 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var45 + var48 * 0.8F, var46, var18, var0.f_ax + 404);
               float var51 = var18 > 3.0F
                  ? com.duelsenjoyer.client.util.MusicPlayerUtil.a(var45 * 3.0F + var48 * 2.0F, var46 * 9.0F, var18 - 2.0F, var0.f_ax + 405) * 0.22F
                  : 0.0F;
               float var52 = c(0.5F + (var49 + var51) * 0.9F);
               float var53 = 1.0F - var0.f_ae - 0.14F;
               float var37 = 1.0F - var0.f_ae + 0.22F;
               float var38 = d(c((var52 - var53) / (var37 - var53)));
               var26 = c(var38 * var0.f_ag * var19 * a(var0, var21, var6));
               var27 = c(0.35F + 0.65F * var52);
            }

            float var42 = e(var21 - var0.f_ad);
            float var44 = (float)Math.exp(-(var42 * var42) / 3600.0F) * (1.0F - d(c(var6 / 60.0F)));
            var27 = c(var27 + var44 * 0.35F);
            var7[0] = a(a(var0.f_aj, 16), a(var0.f_ai, 16), var27);
            var7[1] = a(a(var0.f_aj, 8), a(var0.f_ai, 8), var27);
            var7[2] = a(a(var0.f_aj, 0), a(var0.f_ai, 0), var27);
            a(var0, var7);
            var1[var9 + var20] = a(var26, var20, var4) << 24 | a(var7, var20, var4);
         }
      } else {
         for (int var10 = 0; var10 < var2; var10++) {
            a(var0, (var10 + 0.5F) / var2 * 360.0F, Math.max(0.0F, var6), var7);
            a(var0, var7);
            var1[var9 + var10] = a(var7, var10, var4);
         }
      }
   }

   private static float f(float var0) {
      return Math.max(1.0F, Math.min(7.0F, var0));
   }

   static float c(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   static float d(float var0) {
      var0 = c(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float a(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static float a(int var0, int var1) {
      return (var0 >> var1 & 0xFF) / 255.0F;
   }

   static float e(float var0) {
      var0 %= 360.0F;
      if (var0 > 180.0F) {
         var0 -= 360.0F;
      } else if (var0 < -180.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   private static void a(int var0, int var1, float var2, float[] var3) {
      var3[0] = a(a(var0, 16), a(var1, 16), var2);
      var3[1] = a(a(var0, 8), a(var1, 8), var2);
      var3[2] = a(a(var0, 0), a(var1, 0), var2);
   }

   static int a(int var0, int var1, float var2) {
      var2 = c(var2);
      int var3 = Math.round(a((float)(var0 >> 16 & 0xFF), (float)(var1 >> 16 & 0xFF), (float)var2));
      int var4 = Math.round(a((float)(var0 >> 8 & 0xFF), (float)(var1 >> 8 & 0xFF), (float)var2));
      int var5 = Math.round(a((float)(var0 & 0xFF), (float)(var1 & 0xFF), (float)var2));
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static int a(float[] var0, int var1, int var2) {
      float var3 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1, var2) + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 + 7919, var2 + 104729) - 1.0F;
      int var4 = Math.max(0, Math.min(255, (int)Math.floor(var0[0] * 255.0F + 0.5F + var3)));
      int var5 = Math.max(0, Math.min(255, (int)Math.floor(var0[1] * 255.0F + 0.5F + var3)));
      int var6 = Math.max(0, Math.min(255, (int)Math.floor(var0[2] * 255.0F + 0.5F + var3)));
      return var4 << 16 | var5 << 8 | var6;
   }

   private static int a(float var0, int var1, int var2) {
      if (var0 <= 0.0F) {
         return 0;
      }

      float var3 = com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1 + 31337, var2) + com.duelsenjoyer.client.util.MusicPlayerUtil.a(var1, var2 + 271828) - 1.0F;
      return Math.max(0, Math.min(255, (int)Math.floor(var0 * 255.0F + 0.5F + var3)));
   }

   static final class I_a {
      float[] f_a;
      int[] f_b;
      int f_c;
      int f_d;
      int f_e;
      float f_f;
      float f_g = 60.0F;
      float f_h = 12.0F;
      float f_i;
      float f_j;
      float f_k = 60.0F;
      float f_l = 12.0F;
      float f_m;
      int f_n;
      int f_o;
      float f_p;
      float f_q;
      int f_r;
      int f_s;
      float f_t = 0.16F;
      float f_u;
      float f_v;
      float f_w;
      float f_x = 10.0F;
      float f_y;
      int f_z = -1;
      float f_A;
      int f_B;
      int f_C = -8355712;
      int f_D = -1;
      float f_E;
      float f_F = 1.0F;
      float f_G;
      float f_H;
      float f_I = 20.0F;
      float f_J;
      float f_K;
      float f_L = 0.17F;
      float f_M;
      float f_N = 1.0F;
      float f_O;
      float f_P = 0.7F;
      float f_Q = 1.5F;
      float f_R = 1.0F;
      float f_S = 0.9F;
      float f_T;
      float f_U;
      float f_V = 1.0F;
      float f_W = 3.2F;
      float f_X = 0.6F;
      float f_Y;
      int f_Z;
      int f_aa;
      int f_ab;
      int f_ac;
      float f_ad;
      float f_ae = 0.4F;
      float f_af = 5.0F;
      float f_ag;
      float f_ah = 0.7F;
      int f_ai;
      int f_aj;
      boolean f_ak;
      float f_al;
      float f_am;
      float f_an;
      float f_ao;
      int f_ap;
      int f_aq;
      float f_ar;
      int f_as;
      int f_at;
      int f_au;
      float f_av;
      float f_aw = 1.0F;
      int f_ax;
      float f_ay;
      float f_az;
      float f_aA;
      float f_aB;
      float f_aC;
      float f_aD;
      float f_aE;
      float f_aF;
      float f_aG;
      float f_aH;
      float f_aI;
      float f_aJ;
      float f_aK;
      int f_aL;
      int f_aM;

      private SkyColorMath.I_a a(float[] var1, int... var2) {
         this.f_a = var1;
         this.f_b = var2;
         return this;
      }

      private SkyColorMath.I_a b() {
         int var1 = SkyColorMath.a(this.f_s, -1, 0.22F);
         this.f_u = SkyColorMath.a(var1, 16);
         this.f_v = SkyColorMath.a(var1, 8);
         this.f_w = SkyColorMath.a(var1, 0);
         if (this.f_aa == 0) {
            this.f_aa = this.f_Z;
         }

         double var2 = Math.toRadians(this.f_O);
         this.f_ay = (float)Math.cos(var2);
         this.f_az = (float)Math.sin(var2);
         double var4 = Math.toRadians(this.f_ad);
         this.f_aA = (float)(-Math.sin(var4));
         this.f_aB = (float)Math.cos(var4);
         double var6 = Math.toRadians(this.f_an);
         double var8 = Math.toRadians(this.f_ao);
         this.f_aC = (float)(-Math.sin(var6) * Math.cos(var8));
         this.f_aD = (float)Math.sin(var8);
         this.f_aE = (float)(Math.cos(var6) * Math.cos(var8));
         float var10 = -this.f_aE;
         float var11 = this.f_aC;
         float var12 = (float)Math.sqrt(var10 * var10 + var11 * var11);
         if (var12 < 1.0E-4F) {
            var10 = 1.0F;
            var11 = 0.0F;
            var12 = 1.0F;
         }

         this.f_aF = var10 / var12;
         this.f_aG = 0.0F;
         this.f_aH = var11 / var12;
         this.f_aI = this.f_aD * this.f_aH - this.f_aE * this.f_aG;
         this.f_aJ = this.f_aE * this.f_aF - this.f_aC * this.f_aH;
         this.f_aK = this.f_aC * this.f_aG - this.f_aD * this.f_aF;
         float[] var13 = new float[3];
         int var14 = SkyColorMath.a(this.f_ab, this.a(), 0.16F);
         this.f_aM = this.a(var14, var13);
         this.f_aL = this.a(SkyColorMath.a(var14, this.f_Z, 0.62F), var13);
         return this;
      }

      private int a(int var1, float[] var2) {
         var2[0] = SkyColorMath.a(var1, 16);
         var2[1] = SkyColorMath.a(var1, 8);
         var2[2] = SkyColorMath.a(var1, 0);
         SkyColorMath.a(this, var2);
         return 0xFF000000 | Math.round(SkyColorMath.c(var2[0]) * 255.0F) << 16 | Math.round(SkyColorMath.c(var2[1]) * 255.0F) << 8 | Math.round(SkyColorMath.c(var2[2]) * 255.0F);
      }

      static SkyColorMath.I_a a(com.duelsenjoyer.client.theme.ThemePreset var0) {
         SkyColorMath.I_a var1 = new SkyColorMath.I_a();
         var1.f_ax = var0.ordinal() * 7919 + 13;
         switch (var0) {
            case AuroraNight:
               var1.a(new float[]{0.0F, 8.0F, 22.0F, 50.0F, 90.0F}, -14924462, -15453368, -15982536, -16313304, -16512486);
               var1.f_c = -16446702;
               var1.f_d = -14774406;
               var1.f_f = 200.0F;
               var1.f_g = 80.0F;
               var1.f_h = 16.0F;
               var1.f_i = 0.32F;
               var1.f_e = -12899730;
               var1.f_j = 20.0F;
               var1.f_k = 90.0F;
               var1.f_l = 22.0F;
               var1.f_m = 0.25F;
               var1.f_n = -15582646;
               var1.f_o = -14016686;
               var1.f_p = 0.24F;
               var1.f_q = 0.12F;
               var1.f_r = -12592976;
               var1.f_A = 0.07F;
               var1.f_B = -13647990;
               var1.f_C = -9532768;
               var1.f_D = -5177370;
               var1.f_E = 0.35F;
               var1.f_F = 1.08F;
               var1.f_s = -15388609;
               var1.f_K = 0.34F;
               var1.f_M = 0.25F;
               var1.f_N = 2.2F;
               var1.f_O = 30.0F;
               var1.f_S = 0.78F;
               var1.f_Z = -13281158;
               var1.f_aa = -12686728;
               var1.f_Y = 0.6F;
               var1.f_ab = -16116440;
               var1.f_ac = -8396600;
               var1.f_ad = 200.0F;
               var1.f_V = 0.8F;
               var1.f_ae = 0.32F;
               var1.f_ag = 0.35F;
               var1.f_ai = -9465928;
               var1.f_aj = -15062456;
               var1.f_av = 1.0F;
               var1.f_aw = 0.6F;
               break;
            case Synthwave:
               var1.a(new float[]{0.0F, 5.0F, 14.0F, 32.0F, 60.0F, 90.0F}, -36946, -2078566, -7459682, -11919738, -14544292, -15594950);
               var1.f_c = -15464918;
               var1.f_d = -23972;
               var1.f_f = 0.0F;
               var1.f_g = 55.0F;
               var1.f_h = 10.0F;
               var1.f_i = 0.75F;
               var1.f_e = -13511440;
               var1.f_j = 180.0F;
               var1.f_k = 70.0F;
               var1.f_l = 14.0F;
               var1.f_m = 0.28F;
               var1.f_n = -10867792;
               var1.f_o = -13931562;
               var1.f_p = 0.26F;
               var1.f_q = 0.18F;
               var1.f_r = -34080;
               var1.f_x = 6.5F;
               var1.f_y = 0.45F;
               var1.f_z = -30016;
               var1.f_C = -8757064;
               var1.f_D = -12048;
               var1.f_E = 0.3F;
               var1.f_F = 1.06F;
               var1.f_s = -9819508;
               var1.f_t = 0.1F;
               var1.f_K = 0.5F;
               var1.f_M = 0.15F;
               var1.f_N = 3.8F;
               var1.f_O = 75.0F;
               var1.f_P = 1.0F;
               var1.f_S = 0.92F;
               var1.f_X = 0.35F;
               var1.f_Z = -29742;
               var1.f_aa = -4158209;
               var1.f_Y = 0.7F;
               var1.f_ab = -14016917;
               var1.f_ac = -6410;
               var1.f_ad = 0.0F;
               var1.f_W = 3.6F;
               var1.f_G = 0.0F;
               var1.f_H = 6.0F;
               var1.f_I = 20.0F;
               var1.f_J = 0.92F;
               var1.f_ae = 0.45F;
               var1.f_af = 7.0F;
               var1.f_ag = 0.6F;
               var1.f_ai = -10295041;
               var1.f_aj = -12964710;
               var1.f_av = 0.6F;
               var1.f_aw = 0.5F;
               break;
            case RainyNight:
               var1.a(new float[]{0.0F, 10.0F, 30.0F, 90.0F}, -13287346, -14406085, -15327703, -16052200);
               var1.f_c = -16118252;
               var1.f_d = -7706056;
               var1.f_f = 270.0F;
               var1.f_g = 70.0F;
               var1.f_h = 7.0F;
               var1.f_i = 0.38F;
               var1.f_e = -12952950;
               var1.f_j = 90.0F;
               var1.f_k = 80.0F;
               var1.f_l = 9.0F;
               var1.f_m = 0.22F;
               var1.f_C = -9402208;
               var1.f_D = -10080;
               var1.f_E = 0.3F;
               var1.f_F = 0.95F;
               var1.f_s = -14208707;
               var1.f_t = 0.22F;
               var1.f_K = 0.86F;
               var1.f_L = 0.2F;
               var1.f_M = 0.35F;
               var1.f_N = 1.4F;
               var1.f_O = 20.0F;
               var1.f_S = 0.96F;
               var1.f_T = 0.35F;
               var1.f_Z = -11905688;
               var1.f_aa = -10857392;
               var1.f_Y = 0.5F;
               var1.f_ab = -15722977;
               var1.f_ac = -8746850;
               var1.f_ad = 270.0F;
               var1.f_V = 0.45F;
               var1.f_U = 0.35F;
               var1.f_ae = 0.5F;
               var1.f_af = 3.0F;
               var1.f_ag = 0.5F;
               var1.f_ai = -12958378;
               var1.f_aj = -15854564;
               var1.f_av = 0.12F;
               var1.f_aw = 1.4F;
               break;
            case CozyAutumn:
               var1.a(new float[]{0.0F, 4.0F, 12.0F, 28.0F, 55.0F, 90.0F}, -19094, -1013150, -4169606, -8762754, -12241814, -14015664);
               var1.f_c = -14018024;
               var1.f_d = -30147;
               var1.f_f = 90.0F;
               var1.f_g = 45.0F;
               var1.f_h = 9.0F;
               var1.f_i = 0.9F;
               var1.f_e = -5222278;
               var1.f_j = 270.0F;
               var1.f_k = 90.0F;
               var1.f_l = 14.0F;
               var1.f_m = 0.25F;
               var1.f_n = -7714182;
               var1.f_o = -5218198;
               var1.f_p = 0.15F;
               var1.f_x = 1.5F;
               var1.f_y = 0.5F;
               var1.f_z = -20384;
               var1.f_C = -7705958;
               var1.f_D = -10080;
               var1.f_E = 0.35F;
               var1.f_F = 1.05F;
               var1.f_s = -4163480;
               var1.f_K = 0.55F;
               var1.f_M = 0.6F;
               var1.f_N = 1.6F;
               var1.f_O = 60.0F;
               var1.f_S = 0.93F;
               var1.f_Z = -22662;
               var1.f_aa = -16246;
               var1.f_Y = 0.7F;
               var1.f_ab = -10862749;
               var1.f_ac = -8800;
               var1.f_ad = 90.0F;
               var1.f_W = 3.8F;
               var1.f_ae = 0.38F;
               var1.f_af = 5.5F;
               var1.f_ag = 0.55F;
               var1.f_ai = -18272;
               var1.f_aj = -7710072;
               var1.f_av = 0.3F;
               break;
            case Summer:
               var1.a(
                  new float[]{-2.0F, 2.0F, 6.0F, 13.0F, 24.0F, 42.0F, 64.0F, 90.0F},
                  -14192,
                  -10598,
                  -20361,
                  -1538694,
                  -5741926,
                  -10861168,
                  -13749132,
                  -15064232
               );
               var1.f_c = -14011040;
               var1.f_d = -30134;
               var1.f_f = 250.0F;
               var1.f_g = 55.0F;
               var1.f_h = 8.0F;
               var1.f_i = 0.6F;
               var1.f_e = -34144;
               var1.f_j = 70.0F;
               var1.f_k = 110.0F;
               var1.f_l = 10.0F;
               var1.f_m = 0.22F;
               var1.f_n = -9810790;
               var1.f_o = -25974;
               var1.f_p = 0.1F;
               var1.f_x = 5.0F;
               var1.f_y = 0.55F;
               var1.f_z = -18330;
               var1.f_A = 0.0F;
               var1.f_C = -9412432;
               var1.f_D = -8024;
               var1.f_E = 0.38F;
               var1.f_F = 1.06F;
               var1.f_s = -2584454;
               var1.f_t = 0.12F;
               var1.f_K = 0.38F;
               var1.f_L = 0.15F;
               var1.f_M = 0.9F;
               var1.f_N = 1.6F;
               var1.f_O = 20.0F;
               var1.f_P = 0.6F;
               var1.f_Q = 1.35F;
               var1.f_S = 0.96F;
               var1.f_T = 0.12F;
               var1.f_al = 0.1F;
               var1.f_Z = -19318;
               var1.f_aa = -11110;
               var1.f_Y = 0.7F;
               var1.f_ab = -10071398;
               var1.f_ac = -6480;
               var1.f_ad = 250.0F;
               var1.f_W = 3.9F;
               var1.f_V = 1.2F;
               var1.f_G = 250.0F;
               var1.f_H = 5.0F;
               var1.f_I = 10.0F;
               var1.f_J = 0.85F;
               var1.f_ae = 0.32F;
               var1.f_af = 6.5F;
               var1.f_ag = 0.5F;
               var1.f_ai = -14168;
               var1.f_aj = -7709544;
               var1.f_av = 0.45F;
               break;
            case Stardust:
               var1.a(new float[]{0.0F, 5.0F, 15.0F, 35.0F, 65.0F, 90.0F}, -14077364, -15196106, -15920347, -16249831, -16447729, -16513781);
               var1.f_c = -16118246;
               var1.f_d = -9798480;
               var1.f_f = 160.0F;
               var1.f_g = 45.0F;
               var1.f_h = 20.0F;
               var1.f_i = 0.3F;
               var1.f_e = -14208420;
               var1.f_j = 0.0F;
               var1.f_k = 400.0F;
               var1.f_l = 7.0F;
               var1.f_m = 0.35F;
               var1.f_n = -15063992;
               var1.f_o = -13883310;
               var1.f_p = 0.14F;
               var1.f_q = 0.08F;
               var1.f_r = -7364376;
               var1.f_x = 21.0F;
               var1.f_y = 0.3F;
               var1.f_z = -6640408;
               var1.f_A = 0.05F;
               var1.f_B = -12948872;
               var1.f_am = 0.55F;
               var1.f_an = 125.0F;
               var1.f_ao = 24.0F;
               var1.f_ap = -4010768;
               var1.f_aq = -6648632;
               var1.f_C = -9799512;
               var1.f_D = -1643265;
               var1.f_E = 0.3F;
               var1.f_s = -14933192;
               var1.f_t = 0.12F;
               var1.f_K = 0.3F;
               var1.f_al = 0.48F;
               var1.f_L = 0.16F;
               var1.f_M = 0.95F;
               var1.f_N = 1.3F;
               var1.f_O = 50.0F;
               var1.f_P = 0.8F;
               var1.f_Q = 2.3F;
               var1.f_S = 0.97F;
               var1.f_T = 0.45F;
               var1.f_Z = -7562820;
               var1.f_aa = -6646588;
               var1.f_Y = 0.5F;
               var1.f_ab = -15986656;
               var1.f_ac = -2300673;
               var1.f_ad = 160.0F;
               var1.f_W = 4.4F;
               var1.f_V = 0.95F;
               var1.f_G = 160.0F;
               var1.f_H = 21.0F;
               var1.f_I = 7.0F;
               var1.f_J = 0.65F;
               var1.f_ae = 0.22F;
               var1.f_af = 5.0F;
               var1.f_ag = 0.22F;
               var1.f_ai = -10852206;
               var1.f_aj = -15722966;
               var1.f_av = 1.25F;
               var1.f_aw = 0.5F;
               break;
            case Media:
               var1.a(
                  new float[]{-1.0F, 2.0F, 6.0F, 13.0F, 26.0F, 46.0F, 70.0F, 90.0F},
                  -15750,
                  -1013114,
                  -4696434,
                  -9422706,
                  -12704656,
                  -14543284,
                  -15463374,
                  -15988958
               );
               var1.f_c = -15069392;
               var1.f_d = -12150;
               var1.f_f = 0.0F;
               var1.f_g = 75.0F;
               var1.f_h = 6.0F;
               var1.f_i = 0.5F;
               var1.f_e = -5214977;
               var1.f_j = 180.0F;
               var1.f_k = 110.0F;
               var1.f_l = 24.0F;
               var1.f_m = 0.2F;
               var1.f_n = -8766256;
               var1.f_o = -3124082;
               var1.f_p = 0.24F;
               var1.f_q = 0.18F;
               var1.f_r = -13942;
               var1.f_x = 44.0F;
               var1.f_y = 0.25F;
               var1.f_z = -10576;
               var1.f_ar = 0.85F;
               var1.f_as = -5214977;
               var1.f_at = -7488;
               var1.f_au = -36952;
               var1.f_am = 0.45F;
               var1.f_an = 125.0F;
               var1.f_ao = 24.0F;
               var1.f_ap = -9048;
               var1.f_aq = -4158224;
               var1.f_C = -9814880;
               var1.f_D = -5940;
               var1.f_E = 0.3F;
               var1.f_F = 1.08F;
               var1.f_s = -9814920;
               var1.f_t = 0.1F;
               var1.f_K = 0.36F;
               var1.f_L = 0.2F;
               var1.f_M = 0.5F;
               var1.f_N = 2.8F;
               var1.f_O = 70.0F;
               var1.f_P = 1.1F;
               var1.f_S = 0.88F;
               var1.f_T = 0.2F;
               var1.f_al = 0.14F;
               var1.f_Z = -1005408;
               var1.f_aa = -3633936;
               var1.f_Y = 0.8F;
               var1.f_ab = -13755816;
               var1.f_ac = -7504;
               var1.f_ad = 0.0F;
               var1.f_W = 3.6F;
               var1.f_ae = 0.34F;
               var1.f_af = 7.0F;
               var1.f_ag = 0.45F;
               var1.f_ai = -14176;
               var1.f_aj = -11916672;
               var1.f_av = 1.15F;
               var1.f_aw = 0.6F;
               break;
            case Dreamscape:
               var1.a(
                  new float[]{-1.0F, 2.0F, 7.0F, 15.0F, 28.0F, 48.0F, 70.0F, 90.0F},
                  -1001248,
                  -1533234,
                  -4159276,
                  -7571252,
                  -11378512,
                  -13747062,
                  -14932890,
                  -15459764
               );
               var1.f_c = -12962696;
               var1.f_d = -12052;
               var1.f_f = 0.0F;
               var1.f_g = 70.0F;
               var1.f_h = 6.0F;
               var1.f_i = 0.45F;
               var1.f_e = -8388634;
               var1.f_j = 180.0F;
               var1.f_k = 90.0F;
               var1.f_l = 26.0F;
               var1.f_m = 0.12F;
               var1.f_n = -12928824;
               var1.f_o = -6652688;
               var1.f_p = 0.2F;
               var1.f_q = 0.16F;
               var1.f_r = -18192;
               var1.f_x = 44.0F;
               var1.f_y = 0.25F;
               var1.f_z = -12044;
               var1.f_A = 0.05F;
               var1.f_B = -8388634;
               var1.f_ar = 0.8F;
               var1.f_as = -11603758;
               var1.f_at = -3604490;
               var1.f_au = -1004548;
               var1.f_C = -8752952;
               var1.f_D = -6922;
               var1.f_E = 0.3F;
               var1.f_F = 1.05F;
               var1.f_s = -5733172;
               var1.f_t = 0.1F;
               var1.f_K = 0.42F;
               var1.f_L = 0.2F;
               var1.f_M = 0.5F;
               var1.f_N = 2.6F;
               var1.f_O = 70.0F;
               var1.f_P = 1.1F;
               var1.f_S = 0.9F;
               var1.f_T = 0.1F;
               var1.f_al = 0.16F;
               var1.f_Z = -1001240;
               var1.f_aa = -4667137;
               var1.f_Y = 0.8F;
               var1.f_ab = -11909992;
               var1.f_ac = -3848;
               var1.f_ad = 0.0F;
               var1.f_W = 3.4F;
               var1.f_ae = 0.38F;
               var1.f_af = 7.0F;
               var1.f_ag = 0.5F;
               var1.f_ai = -5701648;
               var1.f_aj = -10853696;
               var1.f_av = 0.9F;
               var1.f_aw = 0.7F;
               break;
            case DeepSea:
               var1.a(new float[]{0.0F, 15.0F, 40.0F, 65.0F, 90.0F}, -16377298, -16109232, -15769722, -15036496, -12598056);
               var1.f_c = -16577514;
               var1.f_d = -14494738;
               var1.f_f = 0.0F;
               var1.f_g = 400.0F;
               var1.f_h = 4.0F;
               var1.f_i = 0.08F;
               var1.f_n = -15971734;
               var1.f_o = -15046006;
               var1.f_p = 0.28F;
               var1.f_q = 0.1F;
               var1.f_r = -9441025;
               var1.f_x = 90.0F;
               var1.f_y = 0.35F;
               var1.f_z = -6294273;
               var1.f_C = -11503464;
               var1.f_D = -3604481;
               var1.f_E = 0.3F;
               var1.f_s = -16240566;
               var1.f_t = 0.0F;
               var1.f_K = 0.42F;
               var1.f_L = 0.2F;
               var1.f_M = 0.3F;
               var1.f_N = 1.3F;
               var1.f_S = 0.55F;
               var1.f_X = 0.3F;
               var1.f_Z = -13987920;
               var1.f_ab = -16508886;
               var1.f_ac = -7343873;
               var1.f_ad = 0.0F;
               var1.f_V = 0.5F;
               var1.f_ak = true;
               var1.f_ag = 0.42F;
               var1.f_ah = 1.1F;
               var1.f_ai = -4654081;
               var1.f_aj = -11544336;
               var1.f_av = 0.0F;
               var1.f_aw = 0.0F;
               break;
            case Sakura:
               var1.a(new float[]{0.0F, 5.0F, 14.0F, 30.0F, 60.0F, 90.0F}, -10040, -18232, -1531708, -5601598, -9805146, -12699014);
               var1.f_c = -12965312;
               var1.f_d = -15718;
               var1.f_f = 270.0F;
               var1.f_g = 50.0F;
               var1.f_h = 10.0F;
               var1.f_i = 0.75F;
               var1.f_e = -25912;
               var1.f_j = 90.0F;
               var1.f_k = 80.0F;
               var1.f_l = 14.0F;
               var1.f_m = 0.25F;
               var1.f_n = -3634496;
               var1.f_o = -6649136;
               var1.f_p = 0.14F;
               var1.f_x = 3.0F;
               var1.f_y = 0.45F;
               var1.f_z = -12112;
               var1.f_C = -7704408;
               var1.f_D = -5920;
               var1.f_E = 0.3F;
               var1.f_s = -1526584;
               var1.f_K = 0.5F;
               var1.f_M = 0.75F;
               var1.f_N = 1.3F;
               var1.f_O = 40.0F;
               var1.f_S = 0.95F;
               var1.f_Z = -6416;
               var1.f_aa = -7984;
               var1.f_Y = 0.6F;
               var1.f_ab = -5210968;
               var1.f_ac = -2332;
               var1.f_ad = 270.0F;
               var1.f_W = 3.6F;
               var1.f_ae = 0.35F;
               var1.f_af = 5.0F;
               var1.f_ag = 0.5F;
               var1.f_ai = -12060;
               var1.f_aj = -5207872;
               var1.f_av = 0.15F;
               break;
            case Christmas:
               var1.a(new float[]{0.0F, 8.0F, 24.0F, 55.0F, 90.0F}, -13742494, -15059632, -15851464, -16247768, -16512230);
               var1.f_c = -16117224;
               var1.f_d = -14783910;
               var1.f_f = 180.0F;
               var1.f_g = 80.0F;
               var1.f_h = 15.0F;
               var1.f_i = 0.3F;
               var1.f_e = -7706054;
               var1.f_j = 0.0F;
               var1.f_k = 60.0F;
               var1.f_l = 6.0F;
               var1.f_m = 0.24F;
               var1.f_n = -15716278;
               var1.f_o = -15062448;
               var1.f_p = 0.18F;
               var1.f_x = 42.0F;
               var1.f_y = 0.25F;
               var1.f_z = -4664065;
               var1.f_A = 0.05F;
               var1.f_B = -12930934;
               var1.f_C = -9795416;
               var1.f_D = -3880;
               var1.f_E = 0.3F;
               var1.f_s = -14534582;
               var1.f_K = 0.42F;
               var1.f_M = 0.6F;
               var1.f_N = 1.5F;
               var1.f_O = 20.0F;
               var1.f_S = 0.86F;
               var1.f_Z = -5718316;
               var1.f_aa = -4142888;
               var1.f_Y = 0.5F;
               var1.f_ab = -15063496;
               var1.f_ac = -1378561;
               var1.f_ad = 200.0F;
               var1.f_W = 3.4F;
               var1.f_G = 205.0F;
               var1.f_H = 42.0F;
               var1.f_I = 9.0F;
               var1.f_J = 0.75F;
               var1.f_ae = 0.3F;
               var1.f_ag = 0.3F;
               var1.f_ai = -7690556;
               var1.f_aj = -15062464;
               var1.f_av = 1.0F;
               var1.f_aw = 0.6F;
               break;
            case Halloween:
               var1.a(new float[]{0.0F, 5.0F, 16.0F, 40.0F, 90.0F}, -6667224, -10869696, -13363128, -14938576, -15988970);
               var1.f_c = -15595504;
               var1.f_d = -34262;
               var1.f_f = 150.0F;
               var1.f_g = 60.0F;
               var1.f_h = 9.0F;
               var1.f_i = 0.55F;
               var1.f_e = -9819494;
               var1.f_j = 330.0F;
               var1.f_k = 90.0F;
               var1.f_l = 18.0F;
               var1.f_m = 0.3F;
               var1.f_n = -12969382;
               var1.f_o = -10872262;
               var1.f_p = 0.22F;
               var1.f_q = 0.1F;
               var1.f_r = -5218049;
               var1.f_x = 26.0F;
               var1.f_y = 0.35F;
               var1.f_z = -26032;
               var1.f_C = -7710040;
               var1.f_D = -14192;
               var1.f_E = 0.35F;
               var1.f_F = 1.05F;
               var1.f_s = -12969414;
               var1.f_t = 0.12F;
               var1.f_K = 0.45F;
               var1.f_M = 0.35F;
               var1.f_N = 2.4F;
               var1.f_O = 160.0F;
               var1.f_S = 0.85F;
               var1.f_Z = -7574608;
               var1.f_aa = -6262646;
               var1.f_Y = 0.5F;
               var1.f_ab = -15463905;
               var1.f_ac = -20377;
               var1.f_ad = 150.0F;
               var1.f_V = 1.2F;
               var1.f_G = 150.0F;
               var1.f_H = 26.0F;
               var1.f_I = 14.0F;
               var1.f_J = 0.8F;
               var1.f_ae = 0.35F;
               var1.f_af = 6.0F;
               var1.f_ag = 0.4F;
               var1.f_ai = -8758624;
               var1.f_aj = -15069656;
               var1.f_av = 0.65F;
               var1.f_aw = 1.0F;
               break;
            case NewYear:
               var1.a(new float[]{0.0F, 6.0F, 18.0F, 45.0F, 90.0F}, -11911064, -14275494, -15459520, -16052176, -16447718);
               var1.f_c = -16119274;
               var1.f_d = -3630518;
               var1.f_f = 0.0F;
               var1.f_g = 400.0F;
               var1.f_h = 5.0F;
               var1.f_i = 0.4F;
               var1.f_e = -11654;
               var1.f_j = 200.0F;
               var1.f_k = 40.0F;
               var1.f_l = 7.0F;
               var1.f_m = 0.35F;
               var1.f_n = -15065008;
               var1.f_o = -14017968;
               var1.f_p = 0.2F;
               var1.f_q = 0.08F;
               var1.f_r = -10096;
               var1.f_C = -9801560;
               var1.f_D = -6480;
               var1.f_E = 0.3F;
               var1.f_s = -14276022;
               var1.f_K = 0.3F;
               var1.f_M = 0.3F;
               var1.f_N = 2.0F;
               var1.f_O = 80.0F;
               var1.f_S = 0.8F;
               var1.f_Z = -6649160;
               var1.f_aa = -5201792;
               var1.f_Y = 0.4F;
               var1.f_ab = -15855056;
               var1.f_ac = -7520;
               var1.f_ad = 200.0F;
               var1.f_U = 0.5F;
               var1.f_ae = 0.3F;
               var1.f_ag = 0.3F;
               var1.f_ai = -9803104;
               var1.f_aj = -15460296;
               var1.f_av = 1.0F;
               var1.f_aw = 0.6F;
         }

         return var1.b();
      }

      int a() {
         return this.f_b[this.f_b.length - 1];
      }
   }
}
