package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.lang.Character.UnicodeScript;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

final class SkyLabelRenderer {
   private static final float f_i = 100.0F;
   private static final float f_j = 96.0F;
   private static final int f_k = 26;
   private static final int f_l = 10;
   private static final int f_m = 22;
   private static final int f_n = 28;
   private static final ExecutorService f_o = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer-SkyLyrics");
      var1.setDaemon(true);
      var1.setPriority(5);
      return var1;
   });
   private static final Map<String, SkyLabelRenderer.I_b> f_p = new HashMap<>();
   private static int f_q;
   private static final Font[] f_r = new Font[2];
   private static final boolean[] f_s = new boolean[2];
   private static volatile int f_t;
   static final int f_a = 0;
   static final int f_b = 1;
   static final int f_c = 2;
   static final int f_d = 3;
   static final int f_e = 4;
   static final int f_f = 5;
   static final int f_g = 6;
   static final int f_h = 7;
   private static final SkyLabelRenderer.I_d f_u = new SkyLabelRenderer.I_d();
   private static final long f_v = 280L;
   private static final int f_w = 3;
   private static final float f_x = 80.0F;
   private static final float f_y = 0.0032F;
   private static final int f_z = -1;
   private static final int f_A = -16777216;
   private static int f_B = -1;
   private static int f_C = -1;
   private static int f_D = -16777216;
   private static int f_E;
   private static int f_F = -1;
   private static int f_G = -1;
   private static long f_H;
   private static int f_I;
   private static int f_J;
   private static int f_K;
   private static int f_L;
   private static int f_M;
   private static int f_N;
   private static int f_O;
   private static int f_P;
   private static int f_Q;
   private static float f_R;
   private static float f_S;
   private static float f_T;
   private static float f_U;
   private static float f_V = 1.0F;
   private static float f_W;
   private static float f_X;
   private static float f_Y;
   private static float f_Z;
   private static float f_aa;
   private static float f_ab;
   private static float f_ac;
   private static float f_ad;
   private static final float f_ae = 1700.0F;
   private static final SkyLabelRenderer.I_a f_af = new SkyLabelRenderer.I_a();

   private SkyLabelRenderer() {
   }

   static void a() {
      f_u.a();
   }

   static void a(SkyLabelRenderer.I_c var0) {
      if (var0.f_a != null && !var0.f_a.isEmpty() && !(var0.f_f < 0.01F)) {
         f_t = var0.f_o == 1 ? 1 : 0;
         long var1 = System.currentTimeMillis();
         SkyLabelRenderer.I_d var3 = f_u;
         var3.a(var0.f_a, var0.f_b, var1);
         int var4 = var3.f_b;
         String var5 = a(var0.f_a, var4);
         String var6 = var3.b(var1) ? a(var0.f_a, var3.f_c) : "";
         String var7 = var0.f_m ? a(var0.f_a, var4 + 1) : "";
         SkyLabelRenderer.I_b var8 = var5.isEmpty() ? null : b(var5);
         SkyLabelRenderer.I_b var9 = var6.isEmpty() ? null : b(var6);
         SkyLabelRenderer.I_b var10 = var7.isEmpty() ? null : b(var7);

         for (int var11 = 1; var11 <= 3; var11++) {
            String var12 = a(var0.f_a, var4 + var11);
            if (!var12.isEmpty()) {
               b(var12);
            }
         }

         long var24 = var4 >= 0 ? var0.f_a.get(var4).a() : 0L;
         long var13 = var4 + 1 < var0.f_a.size() ? var0.f_a.get(var4 + 1).a() : var24 + 5000L;
         float var15 = var3.a(var0.f_b);
         float var16 = var3.c(var1);
         f_H = var1;
         b(var0);
         long[] var17 = var8 != null && var8.f_a != null && var4 >= 0 ? a(var0.f_a.get(var4), var8, var24, var13) : null;
         SkyLabelRenderer.I_a var18 = f_af;
         var18.a(var0.f_c, var0.f_d);

         for (int var19 = 0; var19 < 3; var19++) {
            for (int var20 = 0; var20 < 3; var20++) {
               SkyLabelRenderer.I_b var21 = var20 == 0 ? var9 : (var20 == 1 ? var8 : var10);
               if (var21 != null && var21.f_a != null) {
                  com.duelsenjoyer.client.util.FxTextureRenderer.a();
                  if (var20 == 0) {
                     a(var18, var0, var21, var19, null, var16, true, 0L);
                  } else if (var20 == 1) {
                     a(var18, var0, var21, var19, var17, var15, false, var13);
                  } else {
                     float var22 = a(var21, var0.f_e) * var0.f_e * 0.6F;
                     float var23 = -(a(var8, var0) + var22 * 0.5F + var0.f_e * 0.55F);
                     a(var18, var0, var21, var19, var23, 0.6F, var15 * 0.3F);
                  }

                  com.duelsenjoyer.client.util.FxTextureRenderer.a(var21.f_a, var19 == 1 ? 1 : 0, false);
               }
            }
         }
      }
   }

   private static String a(List<com.duelsenjoyer.client.util.LyricsUtil.I_b> var0, int var1) {
      if (var1 >= 0 && var1 < var0.size()) {
         String var2 = ((com.duelsenjoyer.client.util.LyricsUtil.I_b)var0.get(var1)).b().trim();
         return var2.isEmpty() ? "♪" : var2;
      } else {
         return "";
      }
   }

   private static int a(SkyLabelRenderer.I_b var0, float var1) {
      if (var0 != null && var0.f_a != null) {
         float var2 = (var0.f_e[var0.f_e.length - 1] - var0.f_d[0]) * var1 / 96.0F;
         return var2 > 80.0F ? 2 : 1;
      } else {
         return 1;
      }
   }

   private static float b(SkyLabelRenderer.I_b var0, float var1) {
      return a(var0, var1) * var1 * 1.25F;
   }

   private static void a(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, float var4, float var5, float var6) {
      float var7 = var6 * var1.f_f;
      if (!(var7 < 0.01F) && (var3 != 1 || var1.f_k)) {
         int var8 = var2.f_d.length;
         float var9 = var1.f_e * var5;
         float var10 = var9 / 96.0F;
         int var11 = a(var2, var9);
         int var12 = b(var2, var11);
         float var13 = var9 * 1.25F;
         float var14 = var2.f_c * var10;

         for (int var15 = 0; var15 < var8; var15++) {
            boolean var16 = var15 >= var12;
            int var17 = !var16 ? 0 : var12;
            int var18 = !var16 ? var12 - 1 : var8 - 1;
            float var19 = (var2.f_e[var18] - var2.f_d[var17] - 52.0F) * var10;
            float var20 = (var2.f_d[var15] - var2.f_d[var17]) * var10 - var19 * 0.5F - 26.0F * var10;
            float var21 = (var2.f_e[var15] - var2.f_d[var15]) * var10;
            float var22 = var4 + (var11 == 2 ? (!var16 ? var13 * 0.5F : -var13 * 0.5F) : 0.0F);
            float var23 = var2.f_d[var15] / var2.f_b;
            float var24 = var2.f_e[var15] / var2.f_b;
            switch (var3) {
               case 0:
                  a(
                     var0,
                     var20 + var9 * 0.05F,
                     var22 - var9 * 0.09F,
                     var21,
                     var14,
                     var23,
                     var24,
                     0.5F,
                     1.0F,
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(0, 0.5F * var7),
                     com.duelsenjoyer.client.util.FxTextureRenderer.a(0, 0.5F * var7)
                  );
                  if (!var1.f_l) {
                     break;
                  }

                  int var29 = com.duelsenjoyer.client.util.FxTextureRenderer.a(f_B, f_D, 0.6F);

                  for (int var30 = 3; var30 >= 1; var30--) {
                     int var27 = com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var29, -16777216, var30 * 0.08F), var7);
                     a(var0, var20 + var30 * var9 * 0.011F, var22 - var30 * var9 * 0.02F, var21, var14, var23, var24, 0.0F, 0.5F, var27, var27);
                  }
                  break;
               case 1:
                  int var28 = com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(f_B, f_C, 0.3F), 0.42F * var7);
                  a(var0, var20, var22, var21, var14, var23, var24, 0.5F, 1.0F, var28, var28);
                  break;
               default:
                  int var25 = com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, f_B, 0.06F), var7);
                  int var26 = com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, f_C, 0.34F), var7);
                  a(var0, var20, var22, var21, var14, var23, var24, 0.0F, 0.5F, var25, var26);
            }
         }
      }
   }

   private static void a(SkyLabelRenderer.I_a var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      int var11 = Math.max(2, (int)Math.ceil(var3 / 1.2F));
      float var12 = var4 * 0.5F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      float var16 = 0.0F;
      float var17 = 0.0F;
      float var18 = 0.0F;
      float var19 = 0.0F;

      for (int var20 = 0; var20 <= var11; var20++) {
         float var21 = (float)var20 / var11;
         float var22 = var1 + var3 * var21;
         float var23 = var2 - 0.0032F * var22 * var22;
         float var24 = -0.0064F * var22;
         float var25 = (float)Math.sqrt(1.0F + var24 * var24);
         float var26 = -var24 / var25;
         float var27 = 1.0F / var25;
         var0.b(var22 + var26 * var12, var23 + var27 * var12);
         float var28 = var0.f_i;
         float var29 = var0.f_j;
         float var30 = var0.f_k;
         var0.b(var22 - var26 * var12, var23 - var27 * var12);
         float var31 = var0.f_i;
         float var32 = var0.f_j;
         float var33 = var0.f_k;
         float var34 = var5 + (var6 - var5) * var21;
         if (var20 > 0) {
            com.duelsenjoyer.client.util.FxTextureRenderer.a(
               var13,
               var14,
               var15,
               var19,
               var7,
               var9,
               var28,
               var29,
               var30,
               var34,
               var7,
               var9,
               var31,
               var32,
               var33,
               var34,
               var8,
               var10,
               var16,
               var17,
               var18,
               var19,
               var8,
               var10
            );
         }

         var13 = var28;
         var14 = var29;
         var15 = var30;
         var16 = var31;
         var17 = var32;
         var18 = var33;
         var19 = var34;
      }
   }

   private static void b(SkyLabelRenderer.I_c var0) {
      int var1 = var0.f_g | 0xFF000000;
      if (var1 != f_E || var0.f_h != f_F || var0.f_i != f_G) {
         f_E = var1;
         f_F = var0.f_h;
         f_G = var0.f_i;
         f_B = var1;
         f_C = var0.f_h != 0 ? var0.f_h | 0xFF000000 : Spotify.a(var1);
         f_D = var0.f_i != 0 ? com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_i | 0xFF000000, f_B, 0.3F) : com.duelsenjoyer.client.util.FxTextureRenderer.a(f_B, -16777216, 0.8F);
      }
   }

   private static int a(float var0) {
      return com.duelsenjoyer.client.util.FxTextureRenderer.a(f_B, f_C, var0);
   }

   private static int a(int var0, float var1) {
      return com.duelsenjoyer.client.util.FxTextureRenderer.a(var0, var1);
   }

   private static float b(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static float c(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float d(float var0) {
      float var1 = var0 - 1.0F;
      return 1.0F + 2.70158F * var1 * var1 * var1 + 1.70158F * var1 * var1;
   }

   private static int a(SkyLabelRenderer.I_b var0, int var1) {
      return var0.f_o[var1 + 1] - var0.f_o[var1] - 1;
   }

   private static long a(long[] var0, int var1, long var2) {
      return var1 + 1 < var0.length
         ? Math.max(var0[var1] + 1L, var0[var1 + 1])
         : var0[var1] + Math.max(250L, Math.min(1400L, (long)((float)(var2 - var0[var1]) * 0.85F)));
   }

   private static float a(long var0, long[] var2, int var3, long var4) {
      if (var2 != null && var0 >= var2[var3]) {
         long var6 = a(var2, var3, var4);
         return b((float)(var0 - var2[var3]) / 90.0F) * b((float)(var6 - var0) / 180.0F);
      } else {
         return 0.0F;
      }
   }

   private static int b(SkyLabelRenderer.I_b var0, int var1) {
      int var2 = var0.f_d.length;
      int var3 = var2;
      if (var1 == 2) {
         float var4 = var0.f_e[var2 - 1] - var0.f_d[0];
         float var5 = 3.4028235E38F;

         for (int var6 = 1; var6 < var2; var6++) {
            float var7 = Math.abs(var0.f_d[var6] - var0.f_d[0] - var4 * 0.5F);
            if (var7 < var5) {
               var5 = var7;
               var3 = var6;
            }
         }
      }

      return var3;
   }

   private static void a(int var0, int var1) {
      f_K = var0;
      f_I = var0;
      f_L = var1;
      f_J = var1;
   }

   private static void a(SkyLabelRenderer.I_c var0, int var1, float var2, float var3, float var4, int var5) {
      float var6 = var0.f_j ? 0.14F : 0.0F;
      int var7 = var0.f_j ? com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, f_C, 0.45F) : var1;
      a(
         a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var1, 0.06F + var6 + 0.22F * var3), var2),
         a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var7, 0.38F + var6 + 0.3F * var3), var2)
      );
      f_Q = var5;
      f_R = 0.014F * var4;
      f_S = -0.024F * var4;
      f_O = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, -16777216, 0.42F), var2);
      f_P = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, -16777216, 0.82F), f_D, 0.55F), var2);
      f_N = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-16777216, f_D, 0.35F), 0.34F * var2);
      f_T = f_R * (var5 + 2) + 0.02F * var4;
      f_U = f_S * (var5 + 2) - 0.03F * var4;
      f_M = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, f_C, 0.3F), ((var0.f_k ? 0.3F : 0.0F) + 0.4F * var3) * var2);
      f_V = 1.0F;
   }

   private static void a(SkyLabelRenderer.I_a var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      switch (var1) {
         case 0:
            if (f_N >>> 24 != 0) {
               a(var0, var2 + f_T, var3 + f_U, var4, var5, var6, var7, var8, var9, 0.5F, 1.0F, f_N, f_N, f_N, f_N);
            }

            for (int var10 = f_Q; var10 >= 1; var10--) {
               int var11 = f_Q == 1 ? f_O : com.duelsenjoyer.client.util.FxTextureRenderer.a(f_O, f_P, (float)(var10 - 1) / (f_Q - 1));
               a(var0, var2 + var10 * f_R, var3 + var10 * f_S, var4, var5, var6, var7, var8, var9, 0.0F, 0.5F, var11, var11, var11, var11);
            }
            break;
         case 1:
            if (f_M >>> 24 != 0) {
               a(var0, var2, var3, var4 * f_V, var5 * f_V, var6, var7, var8, var9, 0.5F, 1.0F, f_M, f_M, f_M, f_M);
            }
            break;
         default:
            a(var0, var2, var3, var4, var5, var6, var7, var8, var9, 0.0F, 0.5F, f_I, f_J, f_K, f_L);
      }
   }

   private static void a(
      SkyLabelRenderer.I_a var0,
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
      int var11,
      int var12,
      int var13,
      int var14
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         int var15 = Math.max(1, (int)Math.ceil(var3 / 1.2F));
         float var16 = (float)Math.cos(var5);
         float var17 = (float)Math.sin(var5);
         float var18 = var4 * 0.5F;
         float var19 = var6 * 0.0032F;
         boolean var20 = var11 != var13 || var12 != var14;
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 0.0F;
         float var24 = 0.0F;
         float var25 = 0.0F;
         float var26 = 0.0F;
         float var27 = 0.0F;
         int var28 = var11;
         int var29 = var12;

         for (int var30 = 0; var30 <= var15; var30++) {
            float var31 = (float)var30 / var15;
            float var32 = (var31 - 0.5F) * var3;
            float var33 = var1 + var16 * var32;
            float var34 = var2 + var17 * var32 - var19 * var33 * var33;
            float var35 = var16;
            float var36 = var17 - 2.0F * var19 * var33 * var16;
            float var37 = (float)Math.sqrt(var35 * var35 + var36 * var36);
            float var38 = -var36 / var37;
            float var39 = var35 / var37;
            var0.b(var33 + var38 * var18, var34 + var39 * var18);
            float var40 = var0.f_i;
            float var41 = var0.f_j;
            float var42 = var0.f_k;
            var0.b(var33 - var38 * var18, var34 - var39 * var18);
            float var43 = var0.f_i;
            float var44 = var0.f_j;
            float var45 = var0.f_k;
            float var46 = var7 + (var8 - var7) * var31;
            int var47 = var20 ? com.duelsenjoyer.client.util.FxTextureRenderer.a(var11, var13, var31) : var11;
            int var48 = var20 ? com.duelsenjoyer.client.util.FxTextureRenderer.a(var12, var14, var31) : var12;
            if (var30 > 0) {
               com.duelsenjoyer.client.util.FxTextureRenderer.a(
                  var21,
                  var22,
                  var23,
                  var27,
                  var9,
                  var28,
                  var40,
                  var41,
                  var42,
                  var46,
                  var9,
                  var47,
                  var43,
                  var44,
                  var45,
                  var46,
                  var10,
                  var48,
                  var24,
                  var25,
                  var26,
                  var27,
                  var10,
                  var29
               );
            }

            var21 = var40;
            var22 = var41;
            var23 = var42;
            var24 = var43;
            var25 = var44;
            var26 = var45;
            var27 = var46;
            var28 = var47;
            var29 = var48;
         }
      }
   }

   private static float a(SkyLabelRenderer.I_b var0, SkyLabelRenderer.I_c var1) {
      if (var0 != null && var0.f_a != null && var0.f_p != null) {
         a(var0);
         return var0.f_v * a(var1.f_n) * var1.f_e + var1.f_e * (var1.f_n == 6 ? 0.9F : 0.35F);
      } else {
         return b(var0, var1.f_e) * 0.5F;
      }
   }

   private static void a(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      if (var2.f_p != null) {
         if (var4 != null && var4.length != var2.f_d.length) {
            var4 = null;
         }

         a(var2);
         switch (var1.f_n) {
            case 1:
               c(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            case 2:
               d(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            case 3:
               e(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            case 4:
               f(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            case 5:
               g(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            case 6:
               h(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            case 7:
               i(var0, var1, var2, var3, var4, var5, var6, var7);
               break;
            default:
               b(var0, var1, var2, var3, var4, var5, var6, var7);
         }
      }
   }

   private static void a(SkyLabelRenderer.I_b var0, int var1, int var2) {
      float var3 = var0.f_q[var1];
      float var4 = var0.f_r[var1];
      float var5 = var0.f_s[var1];
      float var6 = var0.f_t[var1];
      switch (var2) {
         case 1:
            var3 *= 1.3F;
            var4 = var4 * 1.55F + (com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var1 * 71) - 0.5F) * 0.35F;
            var5 *= 0.6F;
         case 2:
         case 5:
         default:
            break;
         case 3:
            var6 *= 0.86F + 0.28F * c(var0, var1);
            break;
         case 4:
            var3 *= 0.86F;
            var4 *= 0.8F;
            var5 = Math.max(-0.34F, Math.min(0.34F, var5 * 2.0F + (var5 < 0.0F ? -0.05F : 0.05F)));
            break;
         case 6:
            var6 *= 1.0F - 0.12F * var4 / Math.max(0.5F, var0.f_v);
            var4 *= 0.72F;
            var5 *= 0.4F;
      }

      f_W = var3;
      f_X = var4;
      f_Y = var5;
      f_Z = var6;
   }

   private static float a(int var0) {
      return switch (var0) {
         case 1 -> 1.75F;
         case 4 -> 0.8F;
         case 6 -> 0.72F;
         default -> 1.0F;
      };
   }

   private static float c(SkyLabelRenderer.I_b var0, int var1) {
      return com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var1 * 211);
   }

   private static float d(SkyLabelRenderer.I_b var0, int var1) {
      return Math.max(0.2F, (var0.f_e[var1] - var0.f_d[var1] - 52.0F) / 96.0F);
   }

   private static void a(SkyLabelRenderer.I_a var0, int var1, SkyLabelRenderer.I_b var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = var4 / 96.0F;
      a(
         var0,
         var1,
         var5 * var4,
         var6 * var4,
         (var2.f_e[var3] - var2.f_d[var3]) * var10 * var7,
         var2.f_c * var10 * var8,
         var9,
         0.0F,
         var2.f_d[var3] / var2.f_b,
         var2.f_e[var3] / var2.f_b
      );
   }

   private static void a(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_b var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (var7 >>> 24 != 0 && !(var4 <= 0.0F) && !(var5 <= 0.0F)) {
         float var8 = (float)Math.cos(var6);
         float var9 = (float)Math.sin(var6);
         float var10 = var1.f_w - var1.f_y;
         float var11 = var1.f_w + var1.f_y;
         float var12 = var1.f_x - var1.f_z;
         float var13 = var1.f_x + var1.f_z;
         var0.b(var2 - var8 * var4 - var9 * var5, var3 - var9 * var4 + var8 * var5);
         float var14 = var0.f_i;
         float var15 = var0.f_j;
         float var16 = var0.f_k;
         var0.b(var2 + var8 * var4 - var9 * var5, var3 + var9 * var4 + var8 * var5);
         float var17 = var0.f_i;
         float var18 = var0.f_j;
         float var19 = var0.f_k;
         var0.b(var2 + var8 * var4 + var9 * var5, var3 + var9 * var4 - var8 * var5);
         float var20 = var0.f_i;
         float var21 = var0.f_j;
         float var22 = var0.f_k;
         var0.b(var2 - var8 * var4 + var9 * var5, var3 - var9 * var4 - var8 * var5);
         com.duelsenjoyer.client.util.FxTextureRenderer.a(
            var14,
            var15,
            var16,
            var10,
            var12,
            var7,
            var17,
            var18,
            var19,
            var11,
            var12,
            var7,
            var20,
            var21,
            var22,
            var11,
            var13,
            var7,
            var0.f_i,
            var0.f_j,
            var0.f_k,
            var10,
            var13,
            var7
         );
      }
   }

   private static void a(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_b var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = var4 - var2;
      float var10 = var5 - var3;
      float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
      if (!(var11 < 1.0E-4F) && (var7 | var8) >>> 24 != 0) {
         float var12 = -var10 / var11 * var6 * 0.5F;
         float var13 = var9 / var11 * var6 * 0.5F;
         float var14 = var1.f_w;
         float var15 = var1.f_x;
         var0.b(var2 + var12, var3 + var13);
         float var16 = var0.f_i;
         float var17 = var0.f_j;
         float var18 = var0.f_k;
         var0.b(var4 + var12, var5 + var13);
         float var19 = var0.f_i;
         float var20 = var0.f_j;
         float var21 = var0.f_k;
         var0.b(var4 - var12, var5 - var13);
         float var22 = var0.f_i;
         float var23 = var0.f_j;
         float var24 = var0.f_k;
         var0.b(var2 - var12, var3 - var13);
         com.duelsenjoyer.client.util.FxTextureRenderer.a(
            var16,
            var17,
            var18,
            var14,
            var15,
            var7,
            var19,
            var20,
            var21,
            var14,
            var15,
            var8,
            var22,
            var23,
            var24,
            var14,
            var15,
            var8,
            var0.f_i,
            var0.f_j,
            var0.f_k,
            var14,
            var15,
            var7
         );
      }
   }

   private static float a(SkyLabelRenderer.I_c var0, int var1) {
      return (float)Math.sin(var0.f_b * 0.0018 + var1 * 1.9) * 0.07F;
   }

   private static float b(SkyLabelRenderer.I_c var0, int var1) {
      return (float)Math.sin(var0.f_b * 0.0011 + var1 * 2.3) * 0.03F;
   }

   private static void a(SkyLabelRenderer.I_b var0) {
      if (var0.f_q == null) {
         int var1 = var0.f_d.length;
         float[] var2 = new float[var1];
         float[] var3 = new float[var1];
         float[] var4 = new float[var1];
         float[] var5 = new float[var1];
         float[] var6 = new float[var1];
         int var7 = 0;

         for (int var8 = 0; var8 < var1; var8++) {
            var6[var8] = Math.max(0.2F, (var0.f_e[var8] - var0.f_d[var8] - 52.0F) / 96.0F);
            if (var6[var8] > var6[var7]) {
               var7 = var8;
            }
         }

         float var26 = 0.0F;
         float var9 = 0.0F;

         for (int var10 = 0; var10 < var1; var10++) {
            int var11 = a(var0, var10);
            var5[var10] = var1 > 1 && var10 == var7 ? 1.4F : (var11 <= 2 ? 0.8F : 0.9F + 0.35F * com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var10 * 7));
            var26 += var6[var10] * var5[var10] + 0.5F * var5[var10];
            var9 = Math.max(var9, var6[var10] * var5[var10]);
         }

         float var27 = Math.min(16.0F, Math.max(var9, (float)Math.sqrt(var26 * 1.3F * 2.6F)));
         int[] var28 = new int[var1 + 1];
         int var12 = 1;
         float var13 = 0.0F;

         for (int var14 = 0; var14 < var1; var14++) {
            float var15 = var6[var14] * var5[var14];
            if (var14 > var28[var12 - 1] && var13 + var15 > var27) {
               var28[var12++] = var14;
               var13 = 0.0F;
            }

            var13 += var15 + 0.5F * var5[var14];
         }

         var28[var12] = var1;
         float[] var29 = new float[var12];
         float var30 = 0.0F;

         for (int var16 = 0; var16 < var12; var16++) {
            float var17 = 0.0F;

            for (int var18 = var28[var16]; var18 < var28[var16 + 1]; var18++) {
               var17 = Math.max(var17, var5[var18]);
            }

            var29[var16] = var17 * 1.1F + 0.3F;
            var30 += var29[var16];
         }

         float var31 = var30 * 0.5F;
         float var33 = 3.4028235E38F;
         float var34 = -3.4028235E38F;

         for (int var19 = 0; var19 < var12; var19++) {
            var31 -= var29[var19] * 0.5F;
            float var20 = 0.0F;

            for (int var21 = var28[var19]; var21 < var28[var19 + 1]; var21++) {
               var20 += var6[var21] * var5[var21] + (var21 > var28[var19] ? a(var0, var21, var5[var21]) : 0.0F);
            }

            float var37 = -var20 * 0.5F
               + (var12 > 1 ? ((var19 & 1) == 0 ? -0.4F : 0.4F) : 0.0F)
               + (com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var19 * 997) - 0.5F) * 0.6F;

            for (int var22 = var28[var19]; var22 < var28[var19 + 1]; var22++) {
               float var23 = var6[var22] * var5[var22];
               if (var22 > var28[var19]) {
                  var37 += a(var0, var22, var5[var22]);
               }

               float var24 = Math.min(0.24F, 0.6F / Math.max(0.5F, var23));
               float var25 = (var22 + var19 & 1) == 0 ? 1.0F : -1.0F;
               var4[var22] = var25 * var24 * (0.35F + 0.65F * com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var22 * 31));
               var2[var22] = var37 + var23 * 0.5F;
               var3[var22] = var31 + (com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var22 * 53) - 0.5F) * 0.3F * var5[var22];
               var33 = Math.min(var33, var37);
               var34 = Math.max(var34, var37 + var23);
               var37 += var23;
            }

            var31 -= var29[var19] * 0.5F;
         }

         float var35 = (var33 + var34) * 0.5F;

         for (int var36 = 0; var36 < var1; var36++) {
            var2[var36] -= var35;
         }

         var0.f_u = var34 - var33;
         var0.f_v = var30 * 0.5F;
         var0.f_r = var3;
         var0.f_s = var4;
         var0.f_t = var5;
         var0.f_q = var2;
      }
   }

   private static float a(SkyLabelRenderer.I_b var0, int var1, float var2) {
      return (0.42F + 0.3F * com.duelsenjoyer.client.util.FxTextureRenderer.a(var0.f_n + var1 * 17)) * var2;
   }

   private static void b(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      a(var2);
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = var10 / 96.0F;
      float var12 = var2.f_c * var11;
      float var13 = Math.max(1.0F, var2.f_u);

      for (int var14 = 0; var14 < var9; var14++) {
         float var15 = var2.f_q[var14];
         float var16 = var2.f_r[var14];
         float var17 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var14 * 131);
         float var18 = (float)Math.sqrt(var15 * var15 + var16 * var16);
         float var19 = var18 < 0.05F ? 0.0F : var15 / var18;
         float var20 = var18 < 0.05F ? 1.0F : var16 / var18;
         float var21 = (var17 < 0.5F ? -1.0F : 1.0F) * (1.3F + var17 * 1.4F);
         float var22 = var15;
         float var23 = var16;
         float var24 = var2.f_s[var14];
         float var25 = var2.f_t[var14];
         float var27 = 0.0F;
         float var26;
         if (var6) {
            float var28 = b(var5 * 1.35F - var14 * 0.045F);
            float var29 = var28 * var28;
            var22 += var19 * 2.4F * var29;
            var23 += var20 * 2.4F * var29 + var29;
            var24 += var21 * 0.45F * var29;
            var25 *= 1.0F - 0.45F * var29;
            var26 = (1.0F - var28) * (1.0F - var28);
         } else if (var4 != null) {
            float var35 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var14]);
            if (var35 <= 0.0F) {
               continue;
            }

            float var36 = 1.0F - c(var35);
            float var30 = (var17 - 0.5F) * 2.8F;
            var22 += (var19 * 3.4F - var20 * var30) * var36;
            var23 += (var20 * 3.4F + var19 * var30) * var36;
            var24 += var21 * var36;
            var25 *= 0.2F + 0.8F * d(var35);
            var26 = b(var35 * 2.6F);
            var27 = a(var1.f_b, var4, var14, var7);
            var25 *= 1.0F + 0.1F * var27;
         } else {
            var26 = var5;
         }

         var23 += (float)Math.sin(var1.f_b * 0.0018 + var14 * 1.9) * 0.07F;
         var24 += (float)Math.sin(var1.f_b * 0.0011 + var14 * 2.3) * 0.03F;
         var26 *= var1.f_f;
         if (!(var26 < 0.01F)) {
            a(var1, a(b(0.5F + var15 / var13)), var26, var27, var10 * var25, var1.f_l ? 7 : 2);
            a(
               var0,
               var3,
               var22 * var10,
               var23 * var10,
               (var2.f_e[var14] - var2.f_d[var14]) * var11 * var25,
               var12 * var25,
               var24,
               0.0F,
               var2.f_d[var14] / var2.f_b,
               var2.f_e[var14] / var2.f_b
            );
         }
      }
   }

   private static void c(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = Math.max(1.0F, var2.f_u * 1.3F);
      float var12 = var6 ? 1.0F - b(var5 * 2.5F) : 1.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;

      for (int var16 = 0; var16 < var9; var16++) {
         a(var2, var16, 1);
         float var17 = d(var2, var16) * f_Z;
         float var18 = -var17 * 0.5F - 0.12F * f_Z;
         float var19 = 0.66F * f_Z;
         float var20 = (float)Math.cos(f_Y);
         float var21 = (float)Math.sin(f_Y);
         float var22 = f_W + var18 * var20 - var19 * var21;
         float var23 = f_X + var18 * var21 + var19 * var20;
         float var24 = f_W;
         float var25 = f_X + a(var1, var16);
         float var26 = f_Y + b(var1, var16);
         float var27 = f_Z;
         float var29 = 0.0F;
         float var32 = 0.0F;
         float var28;
         float var30;
         float var31;
         if (var6) {
            float var33 = b(var5 * 1.35F - var16 * 0.04F);
            float var34 = var33 * var33;
            var24 += (var22 - var24) * var34;
            var25 += (var23 - var25) * var34;
            var27 *= 1.0F - 0.85F * var34;
            var28 = (1.0F - var33) * (1.0F - var33);
            var30 = 1.0F - b((var5 - 0.35F) / 0.65F);
            var31 = var12;
         } else if (var4 != null) {
            float var39 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var16]);
            if (var39 <= 0.0F) {
               var13 = var22;
               var14 = var23;
               var15 = 0.0F;
               continue;
            }

            var30 = b(var39 * 2.2F);
            var31 = b(var39 * 1.8F);
            float var41 = b((var39 - 0.3F) / 0.7F);
            float var35 = c(var41);
            var24 = var22 + (var24 - var22) * var35;
            var25 = var23 + (var25 - var23) * var35;
            var27 *= 0.25F + 0.75F * d(var41);
            var28 = b(var41 * 2.5F);
            var29 = a(var1.f_b, var4, var16, var7);
            var27 *= 1.0F + 0.08F * var29;
            var32 = var1.f_b >= var4[var16] ? (float)Math.exp(-(var1.f_b - var4[var16]) / 160.0) : 0.0F;
         } else {
            var28 = var5;
            var30 = var5;
            var31 = var5;
         }

         var28 *= var1.f_f;
         float var40 = var30 * var1.f_f;
         int var42 = a(b(0.5F + f_W / var11));
         if (var3 == 1 && var40 > 0.01F) {
            if (var16 > 0 && var15 > 0.0F && var31 * var12 > 0.0F) {
               float var44 = Math.min(1.0F, var31);
               int var36 = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var42, -1, 0.35F), 0.32F * var12 * var40);
               a(
                  var0,
                  var2,
                  var13 * var10,
                  var14 * var10,
                  (var13 + (var22 - var13) * var44) * var10,
                  (var14 + (var23 - var14) * var44) * var10,
                  0.035F * var10,
                  var36,
                  var36
               );
            }

            float var45 = 0.8F + 0.2F * (float)Math.sin(f_H * 0.006 + var16 * 2.1);
            float var46 = 0.14F * var10 * var45 * (1.0F + 1.4F * var32);
            a(var0, var2, var22 * var10, var23 * var10, var46 * 3.2F, var46 * 3.2F, 0.0F, a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var42, f_C, 0.4F), 0.28F * var40));
            a(var0, var2, var22 * var10, var23 * var10, var46, var46, 0.0F, a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var42, -1, 0.55F), 0.95F * var40));
            if (var32 > 0.02F) {
               a(var0, var2, var22 * var10, var23 * var10, var46 * 4.0F, var46 * 0.25F, 0.0F, a(-1, 0.7F * var32 * var40));
               a(var0, var2, var22 * var10, var23 * var10, var46 * 0.25F, var46 * 4.0F, 0.0F, a(-1, 0.7F * var32 * var40));
            }
         } else if (var3 == 2 && var40 > 0.01F) {
            float var43 = 0.05F * var10;
            a(var0, var2, var22 * var10, var23 * var10, var43, var43, 0.0F, a(-1, 0.9F * var40));
         }

         var13 = var22;
         var14 = var23;
         var15 = var30;
         if (!(var28 < 0.01F)) {
            a(var1, var42, var28, var29, var10 * var27, var1.f_l ? 5 : 2);
            f_M = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var42, f_C, 0.3F), ((var1.f_k ? 0.3F : 0.0F) + 0.4F * var29 + 0.5F * var32) * var28);
            a(var0, var3, var2, var16, var10, var24, var25, var27, var27, var26);
         }
      }
   }

   private static void a(float var0, float var1) {
      float var2 = (float)Math.sqrt(f_W * f_W + f_X * f_X);
      float var3 = (float)Math.atan2(f_X, f_W);
      float var4 = 1.0F - c(var0);
      float var5 = var3 + var4 * (3.2F + var1);
      float var6 = var2 + var4 * (3.6F + 1.4F * var1);
      float var7 = 1.0F - 0.62F * var4;
      float var8 = (float)Math.sin(var5) * var6;
      f_aa = (float)Math.cos(var5) * var6;
      f_ab = var8 * var7;
      f_ac = (0.35F + 0.65F * (1.0F - var4)) * Math.max(0.55F, 1.0F - 0.07F * var8 * var4);
      f_ad = 1.0F - 0.4F * var4 * b(0.5F + 0.5F * var8 / Math.max(0.5F, var6));
   }

   private static void d(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = Math.max(1.0F, var2.f_u);
      float var12 = 0.0F;

      for (int var13 = 0; var13 < var9; var13++) {
         a(var2, var13, 2);
         float var14 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var13 * 131);
         float var15 = var14 < 0.5F ? -1.0F : 1.0F;
         float var16 = f_W;
         float var17 = f_X + a(var1, var13);
         float var18 = f_Y + b(var1, var13);
         float var19 = f_Z;
         float var21 = 0.0F;
         float var22 = 1.0F;
         float var20;
         if (var6) {
            float var23 = b(var5 * 1.3F - var13 * 0.04F);
            float var24 = var23 * var23;
            float var25 = (float)Math.sqrt(f_W * f_W + f_X * f_X);
            float var26 = (float)Math.atan2(f_X, f_W) + var24 * 2.6F;
            float var27 = var25 * (1.0F - var24);
            var16 = (float)Math.cos(var26) * var27;
            var17 = (float)Math.sin(var26) * var27 * (1.0F - 0.5F * var24);
            var18 += var15 * var24 * 2.0F;
            var19 *= 1.0F - 0.75F * var24;
            var20 = (1.0F - var23) * (1.0F - var23);
            var12 = Math.max(var12, (1.0F - var23) * Math.min(1.0F, var23 * 4.0F));
         } else if (var4 != null) {
            var22 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var13]);
            if (var22 <= 0.0F) {
               continue;
            }

            a(var22, var14);
            var16 = f_aa;
            var17 = f_ab + a(var1, var13) * var22;
            var18 += var15 * (1.0F - var22) * 1.6F;
            var19 *= f_ac;
            var20 = b(var22 * 2.4F) * f_ad;
            var21 = a(var1.f_b, var4, var13, var7);
            var19 *= 1.0F + 0.1F * var21;
            if (var22 < 1.0F) {
               var12 = Math.max(var12, Math.min(1.0F, var22 * 3.0F));
            }
         } else {
            var20 = var5;
         }

         var20 *= var1.f_f;
         if (!(var20 < 0.01F)) {
            int var31 = a(b(0.5F + f_W / var11));
            a(var1, var31, var20, var21, var10 * var19, var1.f_l ? 6 : 2);
            a(var0, var3, var2, var13, var10, var16, var17, var19, var19, var18);
            if (var3 == 1 && !var6 && var22 < 1.0F) {
               for (int var32 = 1; var32 <= 4; var32++) {
                  float var33 = var22 - var32 * 0.06F;
                  if (var33 <= 0.0F) {
                     break;
                  }

                  a(var33, var14);
                  float var34 = 0.12F * var10 * (1.0F - var32 * 0.18F);
                  a(
                     var0,
                     var2,
                     f_aa * var10,
                     f_ab * var10,
                     var34,
                     var34,
                     0.0F,
                     a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var31, -1, 0.4F), 0.5F * (1.0F - var32 * 0.2F) * var20 * Math.min(1.0F, (1.0F - var22) * 3.0F))
                  );
               }
            }
         }
      }

      if (var3 == 1 && var12 > 0.01F) {
         float var28 = 1.2F * var10;
         a(var0, var2, 0.0F, 0.0F, var28 * 1.6F, var28 * 0.55F, 0.0F, a(com.duelsenjoyer.client.util.FxTextureRenderer.a(f_B, f_C, 0.5F), 0.22F * var12 * var1.f_f));
         a(var0, var2, 0.0F, 0.0F, var28 * 0.35F, var28 * 0.35F, 0.0F, a(com.duelsenjoyer.client.util.FxTextureRenderer.a(f_C, -1, 0.5F), 0.35F * var12 * var1.f_f));
      }
   }

   private static void e(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = Math.max(1.0F, var2.f_u);

      for (int var12 = 0; var12 < var9; var12++) {
         a(var2, var12, 3);
         float var13 = c(var2, var12);
         float var14 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var12 * 97);
         float var15 = f_W;
         float var16 = f_X + a(var1, var12) * 0.6F;
         float var17 = f_Y + b(var1, var12);
         float var18 = f_Z;
         float var20 = 0.0F;
         float var21 = 1.0F;
         float var22 = 1.0F;
         float var19;
         if (var6) {
            float var23 = b(var5 * 1.3F - var12 * 0.05F);
            float var24 = var23 * var23;
            var16 -= var24 * (3.5F + 2.0F * var13);
            var22 = 0.15F + 0.85F * Math.abs((float)Math.cos(var24 * 3.141592653589793 * (1.2F + var13)));
            var17 += (var14 - 0.5F) * 1.4F * var24;
            var19 = (1.0F - var23) * (1.0F - var23);
         } else if (var4 != null) {
            float var30 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var12]);
            if (var30 <= 0.0F) {
               continue;
            }

            var16 += (2.8F + 1.4F * var13) * (1.0F - var30 * var30);
            float var32 = (1.0F - var30) * 3.1415927F * (1.5F + var13);
            var22 = 0.15F + 0.85F * Math.abs((float)Math.cos(var32));
            var17 += (1.0F - var30) * (var14 - 0.5F) * 1.4F;
            var19 = b(var30 * 3.0F);
            long var25 = var1.f_b - var4[var12];
            if (var25 >= 0L) {
               float var27 = (float)var25 / 480.0F;
               if (var27 < 1.0F) {
                  var16 += 0.22F * f_Z * Math.abs((float)Math.sin(var27 * 3.141592653589793 * 2.0)) * (1.0F - var27) * (1.0F - var27);
               }

               float var28 = (float)Math.exp(-var25 / 60.0);
               var22 *= 1.0F - 0.22F * var28;
               var21 = 1.0F + 0.14F * var28;
               var16 -= 0.1F * var28 * f_Z;
            }

            var20 = a(var1.f_b, var4, var12, var7);
            var18 *= 1.0F + 0.08F * var20;
         } else {
            var19 = var5;
         }

         var19 *= var1.f_f;
         if (!(var19 < 0.01F)) {
            int var31 = com.duelsenjoyer.client.util.FxTextureRenderer.a(a(b(0.5F + f_W / var11)), f_D, (1.0F - var13) * 0.3F);
            a(var1, var31, var19, var20, var10 * var18, var1.f_l ? 3 + Math.round(var13 * 6.0F) : 1);
            a(var0, var3, var2, var12, var10, var15, var16, var18 * var21, var18 * var22, var17);
         }
      }
   }

   private static void f(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = var10 / 96.0F;
      float var12 = var2.f_c * var11;
      float var13 = Math.max(1.0F, var2.f_u);

      for (int var14 = 0; var14 < var9; var14++) {
         a(var2, var14, 4);
         float var15 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var14 * 43);
         float var16 = f_W;
         float var17 = f_X;
         float var18 = f_Y;
         float var19 = f_Z;
         float var21 = 0.0F;
         float var22 = 1.0F;
         float var23 = 0.0F;
         float var24 = 0.0F;
         float var20;
         if (var6) {
            float var25 = b(var5 * 1.35F - var14 * 0.05F);
            float var26 = var25 * var25;
            var22 = Math.max(0.02F, (float)Math.cos(var26 * 3.141592653589793 * 0.5));
            var17 += var26 * 1.6F;
            var18 += (var15 - 0.5F) * var26;
            var23 = var26;
            var20 = 1.0F - var25;
         } else if (var4 != null) {
            float var33 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var14]);
            if (var33 <= 0.0F) {
               continue;
            }

            float var35 = 1.0F - var33;
            var19 *= 1.0F + 0.9F * var35 * var35;
            var18 += (var15 - 0.5F) * 0.9F * var35;
            var23 = var35;
            var20 = b(var33 * 3.0F);
            long var27 = var1.f_b - var4[var14];
            if (var27 >= 0L) {
               float var29 = (float)Math.exp(-var27 / 70.0) * (float)Math.cos(var27 * 0.05);
               var19 *= 1.0F - 0.07F * var29;
               var24 = (float)Math.exp(-var27 / 140.0);
            }

            var21 = a(var1.f_b, var4, var14, var7);
         } else {
            var20 = var5;
         }

         var20 *= var1.f_f;
         if (!(var20 < 0.01F)) {
            int var34 = var14 % 3 == 1 ? f_C : a(b(0.5F + f_W / var13));
            float var36 = var10 * var19;
            a(a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var34, 0.55F + 0.15F * var21), var20), a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var34, -16777216, 0.12F), var20));
            f_Q = 0;
            f_N = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-16777216, f_D, 0.4F), (0.4F - 0.15F * var23) * var20);
            f_T = (0.05F + 0.3F * var23) * var36;
            f_U = -(0.09F + 0.45F * var23) * var36;
            f_M = a(var34, ((var1.f_k ? 0.18F : 0.0F) + 0.6F * var24 + 0.25F * var21) * var20);
            f_V = 1.0F + 0.12F * var24;
            float var37 = (var2.f_e[var14] - var2.f_d[var14]) * var11 * var19;
            float var28 = var12 * var19 * var22;
            float var38 = var2.f_d[var14] / var2.f_b;
            float var30 = var2.f_e[var14] / var2.f_b;
            a(var0, var3, var16 * var10, var17 * var10, var37, var28, var18, 0.0F, var38, var30);
            if (var3 == 0) {
               int var31 = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var34, 0.1F), 0.96F * var20);
               a(var0, var16 * var10, var17 * var10, var37 * 1.06F, var28 * 1.12F, var18, 0.0F, var38, var30, 0.5F, 1.0F, var31, var31, var31, var31);
            }
         }
      }
   }

   private static void g(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = Math.max(1.0F, var2.f_u);

      for (int var12 = 0; var12 < var9; var12++) {
         a(var2, var12, 5);
         float var13 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var12 * 151);
         float var14 = 1.0F;
         float var15 = 1.0F;
         float var17 = 0.0F;
         float var18 = 0.0F;
         float var16;
         if (var6) {
            float var19 = b(var5 * 1.25F - var12 * 0.04F);
            var14 = 1.0F + 3.0F * var19 * var19;
            var16 = (1.0F - var19) * (1.0F - var19);
         } else if (var4 != null) {
            var15 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var12]);
            if (var15 <= 0.0F) {
               continue;
            }

            var14 = 0.14F + 0.86F * c(var15);
            var16 = b(var15 * 2.2F);
            var17 = a(var1.f_b, var4, var12, var7);
            var18 = var1.f_b >= var4[var12] ? (float)Math.exp(-(var1.f_b - var4[var12]) / 150.0) : 0.0F;
         } else {
            var16 = var5;
         }

         float var29 = f_W / var14;
         float var20 = (f_X + a(var1, var12)) / var14;
         float var21 = f_Z / var14 * (1.0F + 0.08F * var17);
         float var22 = f_Y + b(var1, var12) + (var13 - 0.5F) * 0.6F * (1.0F - Math.min(1.0F, var14));
         var16 *= var1.f_f;
         if (!(var16 < 0.01F)) {
            int var23 = a(b(0.5F + f_W / var11));
            a(var1, var23, var16, var17, var10 * Math.min(var21, f_Z * 1.5F), var1.f_l ? 7 : 2);
            f_M = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var23, f_C, 0.3F), ((var1.f_k ? 0.3F : 0.0F) + 0.4F * var17 + 0.7F * var18) * var16);
            f_V = 1.0F + 0.25F * var18;
            a(var0, var3, var2, var12, var10, var29, var20, var21, var21, var22);
            if (var3 == 1 && !var6 && var15 < 1.0F) {
               float var24 = var16 * Math.min(1.0F, (1.0F - var15) * 2.5F);

               for (int var25 = 1; var25 <= 3; var25++) {
                  float var26 = Math.max(0.0F, var15 - var25 * 0.07F);
                  float var27 = 0.14F + 0.86F * c(var26);
                  f_M = a(var23, 0.22F * (1.0F - var25 * 0.25F) * var24);
                  f_V = 1.0F;
                  a(var0, 1, var2, var12, var10, f_W / var27, f_X / var27, f_Z / var27, f_Z / var27, var22);
               }

               int var30 = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var23, -1, 0.5F), 0.4F * var24);
               a(var0, var2, var29 * var10, var20 * var10, var29 * var10 * 1.7F, var20 * var10 * 1.7F, 0.05F * var10, var30, var30 & 16777215);
            }
         }
      }
   }

   private static void h(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = Math.max(1.0F, var2.f_u);
      if (var3 == 1 && var4 != null && !var6) {
         for (int var12 = 0; var12 < var9; var12++) {
            float var13 = (float)(var1.f_b - var4[var12]) / 1700.0F;
            if (!(var13 < 0.0F) && !(var13 >= 1.0F)) {
               a(var2, var12, 6);
               float var14 = (0.4F + var13 * 6.0F) * var10;
               float var15 = 0.3F;
               float var16 = f_W * var10;
               float var17 = (f_X - 0.42F * f_Z) * var10;
               int var18 = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(a(b(0.5F + f_W / var11)), -1, 0.35F), 0.32F * (1.0F - var13) * (1.0F - var13) * var1.f_f);
               float var19 = var16 + var14;
               float var20 = var17;

               for (int var21 = 1; var21 <= 28; var21++) {
                  double var22 = var21 / 28.0 * 3.141592653589793 * 2.0;
                  float var24 = var16 + (float)Math.cos(var22) * var14;
                  float var25 = var17 + (float)Math.sin(var22) * var14 * var15;
                  a(var0, var2, var19, var20, var24, var25, 0.035F * var10, var18, var18);
                  var19 = var24;
                  var20 = var25;
               }
            }
         }
      }

      for (int var27 = 0; var27 < var9; var27++) {
         a(var2, var27, 6);
         float var28 = f_W;
         float var29 = f_X;
         float var32 = f_Y + b(var1, var27);
         float var33 = f_Z;
         float var36 = 0.0F;
         float var37 = 1.0F;
         float var34;
         if (var6) {
            float var38 = b(var5 * 1.3F - var27 * 0.04F);
            float var41 = var38 * var38;
            var37 = Math.max(0.02F, 1.0F - var41);
            var29 -= var41 * 0.5F * f_Z;
            var34 = 1.0F - var38;
         } else if (var4 != null) {
            float var39 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var27]);
            if (var39 <= 0.0F) {
               continue;
            }

            var37 = Math.max(0.02F, d(var39));
            var29 -= (1.0F - var39) * 0.4F * f_Z;
            var34 = b(var39 * 2.5F);
            var36 = a(var1.f_b, var4, var27, var7);
            float var42 = 0.0F;

            for (int var44 = 0; var44 < var9; var44++) {
               float var23 = (float)(var1.f_b - var4[var44]) / 1700.0F;
               if (!(var23 < 0.0F) && !(var23 >= 1.0F) && var44 != var27) {
                  float var47 = var2.f_q[var27] - var2.f_q[var44];
                  float var49 = (var2.f_r[var27] - var2.f_r[var44]) * 0.72F / 0.3F;
                  float var26 = (float)Math.sqrt(var47 * var47 + var49 * var49) - (0.4F + var23 * 6.0F);
                  var42 += (float)Math.exp(-var26 * var26 / 0.5F) * (1.0F - var23) * (1.0F - var23);
               }
            }

            var29 += 0.22F * Math.min(1.5F, var42);
            var33 *= 1.0F + 0.05F * Math.min(1.5F, var42) + 0.08F * var36;
         } else {
            var34 = var5;
         }

         var29 += (float)Math.sin(var1.f_b * 0.0016 + f_W * 0.8F) * 0.05F;
         var34 *= var1.f_f;
         if (!(var34 < 0.01F)) {
            int var40 = a(b(0.5F + f_W / var11));
            a(var1, var40, var34, var36, var10 * var33, var1.f_l ? 4 : 1);
            if (var3 == 2) {
               float var43 = var10 / 96.0F;
               float var45 = var2.f_c * var43 * var33 * var37;
               float var46 = (float)Math.sin(f_H * 0.004 + var27 * 1.7) * 0.03F * var10;
               int var48 = a(com.duelsenjoyer.client.util.FxTextureRenderer.a(-1, var40, 0.5F), 0.2F * var34);
               int var50 = a(var40, 0.0F);
               a(
                  var0,
                  var28 * var10 + var46,
                  var29 * var10 - var45 * 0.92F,
                  (var2.f_e[var27] - var2.f_d[var27]) * var43 * var33,
                  var45 * 0.85F,
                  -var32,
                  0.0F,
                  var2.f_d[var27] / var2.f_b,
                  var2.f_e[var27] / var2.f_b,
                  0.5F,
                  0.0F,
                  var48,
                  var50,
                  var48,
                  var50
               );
            }

            a(var0, var3, var2, var27, var10, var28, var29 - (1.0F - var37) * 0.5F * f_Z, var33, var33 * var37, var32);
         }
      }
   }

   private static void i(SkyLabelRenderer.I_a var0, SkyLabelRenderer.I_c var1, SkyLabelRenderer.I_b var2, int var3, long[] var4, float var5, boolean var6, long var7) {
      int var9 = var2.f_d.length;
      float var10 = var1.f_e;
      float var11 = Math.max(1.0F, var2.f_u);
      if (var3 == 2 && !var6) {
         for (int var12 = 0; var12 < 7; var12++) {
            float var13 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var12 * 313);
            float var14 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var12 * 571);
            float var15 = (float)((f_H + (long)(var13 * 6000.0F)) % 6000L) / 6000.0F;
            float var16 = (var13 - 0.5F) * (var2.f_u + 3.0F) + (float)Math.sin(var15 * 3.141592653589793 * 3.0 + var12) * 0.6F;
            float var17 = var2.f_v + 1.2F - var15 * (2.0F * var2.f_v + 2.4F);
            float var18 = 0.45F + 0.55F * Math.abs((float)Math.sin(var15 * 3.141592653589793 * 4.0 + var12));
            int var19 = a(
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var12 % 2 == 0 ? f_C : f_B, -1, 0.45F), 0.55F * (float)Math.sin(var15 * 3.141592653589793) * var5 * var1.f_f
            );
            a(var0, var2, var16 * var10, var17 * var10, 0.16F * var10, 0.09F * var10 * var18, (float)(var15 * 7.0 + var14 * 6.0), var19);
         }
      }

      for (int var26 = 0; var26 < var9; var26++) {
         a(var2, var26, 7);
         float var27 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2.f_n + var26 * 61);
         float var28 = var27 * 6.283F;
         float var29 = f_W + (float)Math.sin(var1.f_b * 9.0E-4 + var26) * 0.04F;
         float var30 = f_X + (float)Math.sin(var1.f_b * 0.0016 + var26 * 1.7) * 0.06F;
         float var31 = f_Y + (float)Math.sin(var1.f_b * 0.0013 + var26 * 2.1) * 0.045F;
         float var32 = f_Z;
         float var20 = 0.0F;
         float var21 = 1.0F;
         float var34;
         if (var6) {
            float var22 = b(var5 * 1.3F - var26 * 0.05F);
            float var23 = var22 * var22;
            var29 += var23 * (3.5F + 2.0F * var27);
            var30 += var23 * (0.8F + (float)Math.sin(var23 * 5.0F + var28) * 0.4F);
            var31 += var23 * (1.5F + var27);
            var21 = 0.4F + 0.6F * Math.abs((float)Math.cos(var23 * 3.141592653589793 * 2.0 + var28));
            var34 = (1.0F - var22) * (1.0F - var22);
         } else if (var4 != null) {
            float var36 = SkyLabelRenderer.I_d.a(var1.f_b, var4[var26]);
            if (var36 <= 0.0F) {
               continue;
            }

            float var38 = 1.0F - (1.0F - var36) * (1.0F - var36);
            float var24 = 1.0F - var38;
            float var25 = (float)Math.sin(var38 * 3.141592653589793 * 2.6 + var28);
            var29 += (var27 - 0.5F) * 2.6F * var24 + var25 * 0.7F * var24;
            var30 += (2.6F + var27) * var24;
            var31 += var25 * 0.55F * var24;
            var21 = 1.0F - 0.55F * var24 * Math.abs((float)Math.sin(var38 * 3.141592653589793 * 3.0 + var28));
            var32 *= 0.75F + 0.25F * var38;
            var34 = b(var36 * 2.2F);
            var20 = a(var1.f_b, var4, var26, var7);
            var32 *= 1.0F + 0.08F * var20;
         } else {
            var34 = var5;
         }

         var34 *= var1.f_f;
         if (!(var34 < 0.01F)) {
            int var37 = a(b(0.5F + f_W / var11));
            a(var1, com.duelsenjoyer.client.util.FxTextureRenderer.a(var37, f_C, 0.25F), var34, var20, var10 * var32, var1.f_l ? 4 : 1);
            a(var0, var3, var2, var26, var10, var29, var30, var32, var32 * var21, var31);
         }
      }
   }

   private static SkyLabelRenderer.I_b b(String var0) {
      long var1 = System.currentTimeMillis();
      int var3 = f_t;
      String var4 = (char)(48 + var3) + var0;
      SkyLabelRenderer.I_b var5 = f_p.get(var4);
      if (var5 != null && var5.f_i != 0L && var1 - var5.f_i > 3000L) {
         f_p.remove(var4);
         var5 = null;
      }

      if (var5 == null) {
         if (f_p.size() >= 10) {
            d();
         }

         var5 = new SkyLabelRenderer.I_b();
         var5.f_n = var0.hashCode();
         f_p.put(var4, var5);
         SkyLabelRenderer.I_b var6 = var5;
         f_o.execute(() -> a(var0, var6, var3));
      }

      var5.f_k = var1;
      if (var5.f_a == null) {
         NativeImage var11;
         synchronized (var5) {
            var11 = var5.f_g;
            var5.f_g = null;
         }

         if (var11 != null) {
            var5.f_j = c();

            try {
               var5.f_a = com.duelsenjoyer.client.util.FxTextureRenderer.a("lyrics/line" + var5.f_j, var11, false);
            } catch (Throwable var9) {
               var11.close();
               var5.f_j = -1;
               var5.f_i = var1;
               com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyLyrics.upload", var9);
            }
         }
      }

      return var5;
   }

   private static int c() {
      for (int var0 = 0; var0 < 10; var0++) {
         int var1 = (f_q + var0) % 10;
         boolean var2 = false;

         for (SkyLabelRenderer.I_b var4 : f_p.values()) {
            if (var4.f_j == var1) {
               var2 = true;
               break;
            }
         }

         if (!var2) {
            f_q = (var1 + 1) % 10;
            return var1;
         }
      }

      d();
      return c();
   }

   private static void d() {
      String var0 = null;
      long var1 = 9223372036854775807L;

      for (Entry var4 : f_p.entrySet()) {
         if (((SkyLabelRenderer.I_b)var4.getValue()).f_k < var1) {
            var1 = ((SkyLabelRenderer.I_b)var4.getValue()).f_k;
            var0 = (String)var4.getKey();
         }
      }

      if (var0 != null) {
         b(f_p.remove(var0));
      }
   }

   private static void b(SkyLabelRenderer.I_b var0) {
      NativeImage var1;
      synchronized (var0) {
         var0.f_h = true;
         var1 = var0.f_g;
         var0.f_g = null;
      }

      if (var1 != null) {
         var1.close();
      }

      if (var0.f_a != null) {
         Minecraft.getInstance().getTextureManager().release(var0.f_a);
         var0.f_a = null;
      }

      var0.f_j = -1;
   }

   static void b() {
      if (!f_p.isEmpty()) {
         for (SkyLabelRenderer.I_b var1 : f_p.values()) {
            b(var1);
         }

         f_p.clear();
         a();
      }
   }

   private static long[] a(com.duelsenjoyer.client.util.LyricsUtil.I_b var0, SkyLabelRenderer.I_b var1, long var2, long var4) {
      int var6 = var1.f_d.length;
      if (var0.c() != null && var0.c().length == var6) {
         return var0.c();
      }

      if (var1.f_l == var0) {
         return var1.f_m;
      }

      float var7 = 0.0F;

      for (int var8 = 0; var8 < var6; var8++) {
         var7 += var1.f_f[var8];
      }

      float var15 = var7 - 0.35F * var6;
      float var9 = Math.max(250.0F, (float)(var4 - var2) * 0.9F);
      float var10 = 180.0F + var15 * 200.0F;
      float var11 = Math.min(var9, Math.max(var10, Math.min(var9, 600.0F)));
      long[] var12 = new long[var6];
      float var13 = 0.0F;

      for (int var14 = 0; var14 < var6; var14++) {
         var12[var14] = var2 + Math.round(var11 * var13 / Math.max(0.001F, var7));
         var13 += var1.f_f[var14];
      }

      var1.f_l = var0;
      var1.f_m = var12;
      return var12;
   }

   static float a(String var0) {
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;
      boolean var4 = false;

      for (int var5 = 0; var5 < var0.length(); var5++) {
         char var6 = Character.toLowerCase(var0.charAt(var5));
         if (Character.isLetter(var6)) {
            var2++;
         }

         UnicodeScript var7 = UnicodeScript.of(var6);
         if (var7 != UnicodeScript.HAN && var7 != UnicodeScript.HIRAGANA && var7 != UnicodeScript.KATAKANA && var7 != UnicodeScript.HANGUL) {
            boolean var8 = "aeiouyäöüàáâãèéêëìíîïòóôõùúûœæåøı".indexOf(var6) >= 0;
            if (var8 && !var4) {
               var1++;
            }

            var4 = var8;
         } else {
            var3++;
            var4 = false;
         }
      }

      if (var1 > 1
         && var0.length() > 2
         && Character.toLowerCase(var0.charAt(var0.length() - 1)) == 'e'
         && "aeiouy".indexOf(Character.toLowerCase(var0.charAt(var0.length() - 2))) < 0) {
         var1--;
      }

      int var9 = var3 > 0 ? var3 + var1 : (var1 > 0 ? var1 : Math.max(1, var2 / 3));
      return Math.max(1, var9) + 0.35F;
   }

   private static Font a(String var0, int var1) {
      if (f_r[var1] == null && !f_s[var1]) {
         String var2 = var1 == 1 ? "uibold.ttf" : "ui.ttf";

         try (InputStream var3 = SkyLabelRenderer.class.getResourceAsStream("/assets/duelsenjoyer/font/" + var2)) {
            f_r[var1] = Font.createFont(0, var3).deriveFont(96.0F);
         } catch (Throwable var8) {
            f_s[var1] = true;
            com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyLyrics.font", var8);
         }
      }

      Font var9 = f_r[var1];
      return var9 != null && var9.canDisplayUpTo(var0) == -1 ? var9 : new Font("SansSerif", 1, Math.round(96.0F));
   }

   private static void a(String var0, SkyLabelRenderer.I_b var1, int var2) {
      try {
         String[] var3 = var0.split("\\s+");
         Font var4 = a(var0, var2);
         BufferedImage var5 = new BufferedImage(1, 1, 2);
         Graphics2D var6 = var5.createGraphics();
         var6.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var6.setFont(var4);
         FontMetrics var7 = var6.getFontMetrics();
         float var8 = 0.0F;
         float[] var9 = new float[var3.length];

         for (int var10 = 0; var10 < var3.length; var10++) {
            var9[var10] = (float)var7.getStringBounds(var3[var10], var6).getWidth();
            var8 += var9[var10] + 52.0F;
         }

         float var41 = var8 > 4000.0F ? 4000.0F / var8 : 1.0F;
         if (var41 < 1.0F) {
            var4 = var4.deriveFont(96.0F * var41);
            var6.setFont(var4);
            var7 = var6.getFontMetrics();
            var8 = 0.0F;

            for (int var11 = 0; var11 < var3.length; var11++) {
               var9[var11] = (float)var7.getStringBounds(var3[var11], var6).getWidth();
               var8 += var9[var11] + 52.0F;
            }
         }

         var6.dispose();
         int var42 = (int)Math.ceil(var8) + 28;
         int var12 = var42 + 44 + 4;
         int var13 = var7.getAscent() + var7.getDescent() + 52;
         int var14 = var13 * 2;
         BufferedImage var15 = new BufferedImage(var12, var14, 2);
         Graphics2D var16 = var15.createGraphics();
         var16.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var16.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var16.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var16.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         var16.setFont(var4);
         var16.setColor(Color.WHITE);
         float[] var17 = new float[var3.length];
         float[] var18 = new float[var3.length];
         float[] var19 = new float[var3.length];
         float var20 = 0.0F;
         int var21 = 26 + var7.getAscent();
         int var22 = 0;

         for (String var26 : var3) {
            var22 += var26.length() + 1;
         }

         float[] var43 = new float[var22];
         int[] var44 = new int[var3.length + 1];
         int var45 = 0;

         for (int var46 = 0; var46 < var3.length; var46++) {
            var17[var46] = var20;
            var16.drawString(var3[var46], var20 + 26.0F, var21);
            var44[var46] = var45;
            int var27 = var3[var46].length();

            for (int var28 = 0; var28 <= var27; var28++) {
               var43[var45++] = var28 == 0
                  ? var20
                  : (var28 == var27 ? var20 + var9[var46] + 52.0F : var20 + 26.0F + (float)var7.getStringBounds(var3[var46], 0, var28, var16).getWidth());
            }

            var20 += var9[var46] + 52.0F;
            var18[var46] = var20;
            var19[var46] = a(var3[var46]);
         }

         var16.dispose();
         int[] var47 = new int[var12 * var14];
         var15.getRGB(0, 0, var12, var14, var47, 0, var12);
         float[] var48 = new float[var12 * var13];

         for (int var49 = 0; var49 < var12 * var13; var49++) {
            var48[var49] = (var47[var49] >>> 24) / 255.0F;
         }

         float[] var50 = new float[var48.length];

         for (int var29 = 0; var29 < 3; var29++) {
            a(var48, var50, var12, var13, 7);
            b(var50, var48, var12, var13, 7);
         }

         for (int var51 = 0; var51 < var12 * var13; var51++) {
            var47[var51] = var47[var51] & 0xFF000000 | 16777215;
            float var30 = Math.min(1.0F, var48[var51] * 1.6F);
            var47[var13 * var12 + var51] = Math.round(var30 * 255.0F) << 24 | 16777215;
         }

         float var52 = var42 + 22 + 2.0F;
         float var53 = var13 * 0.5F;

         for (int var31 = 0; var31 < var13; var31++) {
            for (int var32 = var42; var32 < var12; var32++) {
               float var33 = var32 + 0.5F - var52;
               float var34 = var31 + 0.5F - var53;
               float var35 = (float)Math.sqrt(var33 * var33 + var34 * var34);
               float var36 = var35 <= 3.0F ? 1.0F : b((22.0F - var35) / 19.0F);
               int var37 = Math.round(var36 * var36 * 255.0F) << 24 | 16777215;
               var47[var31 * var12 + var32] = var37;
               var47[(var13 + var31) * var12 + var32] = var37;
            }
         }

         var1.f_w = var52 / var12;
         var1.f_x = var53 / var14;
         var1.f_y = 22.0F / var12;
         var1.f_z = 22.0F / var14;
         var1.f_b = var12;
         var1.f_c = var13;
         var1.f_d = var17;
         var1.f_e = var18;
         var1.f_f = var19;
         var44[var3.length] = var45;
         var1.f_o = var44;
         var1.f_p = var43;
         NativeImage var54 = new NativeImage(var12, var14, false);

         for (int var55 = 0; var55 < var14; var55++) {
            for (int var56 = 0; var56 < var12; var56++) {
               var54.setPixel(var56, var55, var47[var55 * var12 + var56]);
            }
         }

         synchronized (var1) {
            if (!var1.f_h) {
               var1.f_g = var54;
               var54 = null;
            }
         }

         if (var54 != null) {
            var54.close();
         }
      } catch (Throwable var40) {
         var1.f_i = System.currentTimeMillis();
         com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyLyrics.build", var40);
      }
   }

   private static void a(float[] var0, float[] var1, int var2, int var3, int var4) {
      float var5 = 1.0F / (2 * var4 + 1);

      for (int var6 = 0; var6 < var3; var6++) {
         int var7 = var6 * var2;
         float var8 = 0.0F;

         for (int var9 = -var4; var9 <= var4; var9++) {
            var8 += var0[var7 + Math.max(0, Math.min(var2 - 1, var9))];
         }

         for (int var10 = 0; var10 < var2; var10++) {
            var1[var7 + var10] = var8 * var5;
            var8 += var0[var7 + Math.min(var2 - 1, var10 + var4 + 1)] - var0[var7 + Math.max(0, var10 - var4)];
         }
      }
   }

   private static void b(float[] var0, float[] var1, int var2, int var3, int var4) {
      float var5 = 1.0F / (2 * var4 + 1);

      for (int var6 = 0; var6 < var2; var6++) {
         float var7 = 0.0F;

         for (int var8 = -var4; var8 <= var4; var8++) {
            var7 += var0[Math.max(0, Math.min(var3 - 1, var8)) * var2 + var6];
         }

         for (int var9 = 0; var9 < var3; var9++) {
            var1[var9 * var2 + var6] = var7 * var5;
            var7 += var0[Math.min(var3 - 1, var9 + var4 + 1) * var2 + var6] - var0[Math.max(0, var9 - var4) * var2 + var6];
         }
      }
   }

   private static final class I_a {
      float f_a;
      float f_b;
      float f_c;
      float f_d;
      float f_e;
      float f_f;
      float f_g;
      float f_h;
      float f_i;
      float f_j;
      float f_k;

      void a(float var1, float var2) {
         double var3 = Math.toRadians(var1);
         double var5 = Math.toRadians(var2);
         float var7 = (float)Math.cos(var5);
         float var8 = (float)Math.sin(var5);
         this.f_a = (float)(-Math.sin(var3)) * var7;
         this.f_b = var8;
         this.f_c = (float)Math.cos(var3) * var7;
         float var9 = -this.f_c;
         float var10 = this.f_a;
         float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
         if (var11 < 1.0E-5F) {
            var9 = 1.0F;
            var10 = 0.0F;
            var11 = 1.0F;
         }

         this.f_d = var9 / var11;
         this.f_e = var10 / var11;
         this.f_f = -this.f_e * this.f_b;
         this.f_g = this.f_e * this.f_a - this.f_d * this.f_c;
         this.f_h = this.f_d * this.f_b;
      }

      void b(float var1, float var2) {
         double var3 = Math.toRadians(var1);
         double var5 = Math.toRadians(var2);
         float var7 = (float)Math.cos(var5);
         float var8 = (float)Math.sin(var5);
         float var9 = (float)Math.cos(var3);
         float var10 = (float)Math.sin(var3);
         float var11 = var7 * var9;
         float var12 = var7 * var10;
         this.f_i = (this.f_a * var11 + this.f_d * var12 + this.f_f * var8) * 100.0F;
         this.f_j = (this.f_b * var11 + this.f_g * var8) * 100.0F;
         this.f_k = (this.f_c * var11 + this.f_e * var12 + this.f_h * var8) * 100.0F;
      }
   }

   private static final class I_b {
      Identifier f_a;
      int f_b;
      int f_c;
      float[] f_d;
      float[] f_e;
      float[] f_f;
      NativeImage f_g;
      boolean f_h;
      volatile long f_i;
      int f_j = -1;
      long f_k;
      com.duelsenjoyer.client.util.LyricsUtil.I_b f_l;
      long[] f_m;
      int f_n;
      int[] f_o;
      float[] f_p;
      float[] f_q;
      float[] f_r;
      float[] f_s;
      float[] f_t;
      float f_u;
      float f_v;
      float f_w;
      float f_x;
      float f_y;
      float f_z;
   }

   static final class I_c {
      List<com.duelsenjoyer.client.util.LyricsUtil.I_b> f_a;
      long f_b;
      float f_c;
      float f_d;
      float f_e;
      float f_f;
      int f_g;
      int f_h;
      int f_i;
      boolean f_j;
      boolean f_k;
      boolean f_l;
      boolean f_m;
      int f_n;
      int f_o;
   }

   static final class I_d {
      List<com.duelsenjoyer.client.util.LyricsUtil.I_b> f_a;
      int f_b = -2;
      int f_c = -2;
      long f_d;

      void a() {
         this.f_a = null;
         this.f_b = -2;
         this.f_c = -2;
         this.f_d = 0L;
      }

      void a(List<com.duelsenjoyer.client.util.LyricsUtil.I_b> var1, long var2, long var4) {
         int var6 = com.duelsenjoyer.client.util.LyricsUtil.a(var1, var2 + 280L);
         if (var1 != this.f_a) {
            this.f_a = var1;
            this.f_b = var6;
            this.f_c = -2;
            this.f_d = 0L;
         } else if (var6 != this.f_b) {
            boolean var7 = var6 < this.f_b || var6 > this.f_b + 2;
            this.f_c = var7 ? -2 : this.f_b;
            this.f_b = var6;
            this.f_d = var7 ? 0L : var4;
         }
      }

      float a(long var1) {
         if (this.f_d != 0L && this.f_b >= 0) {
            long var3 = this.f_a.get(this.f_b).a();
            return Math.max(0.0F, Math.min(1.0F, (float)(var1 - (var3 - 280L)) / 280.0F));
         } else {
            return 1.0F;
         }
      }

      boolean b(long var1) {
         return this.f_d != 0L && var1 - this.f_d < 650L;
      }

      float c(long var1) {
         return this.f_d == 0L ? 1.0F : Math.min(1.0F, (float)(var1 - this.f_d) / 550.0F);
      }

      static float a(long var0, long var2) {
         return Math.max(0.0F, Math.min(1.0F, (float)(var0 - (var2 - 280L)) / 280.0F));
      }
   }
}
