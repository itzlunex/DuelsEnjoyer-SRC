package com.duelsenjoyer.client.util;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D.Float;
import java.awt.image.BufferedImage;
import net.minecraft.resources.Identifier;

public final class FxSpriteRenderer {
   public static final int f_a = 2048;
   private static final int f_W = 1024;
   private static final float f_X = 2.0F;
   public static final float[] f_b = a(0, 0, 128, 128);
   public static final float[] f_c = a(128, 0, 128, 128);
   public static final float[] f_d = a(256, 0, 128, 128);
   public static final float[] f_e = a(384, 0, 128, 128);
   public static final float[] f_f = a(512, 0, 128, 128);
   public static final float[] f_g = a(640, 0, 128, 128);
   public static final float[] f_h = a(768, 0, 128, 128);
   public static final float[] f_i = a(896, 0, 128, 128);
   public static final float[] f_j = a(0, 128, 128, 128);
   public static final float[] f_k = a(128, 128, 128, 128);
   public static final float[] f_l = a(256, 128, 128, 128);
   public static final float[] f_m = a(384, 128, 128, 128);
   public static final float[] f_n = a(512, 128, 64, 256);
   public static final float[] f_o = a(576, 128, 256, 64);
   public static final float[][] f_p = new float[][]{a(576, 192, 64, 64), a(640, 192, 64, 64), a(704, 192, 64, 64), a(768, 192, 64, 64)};
   public static final float[][] f_q = new float[][]{a(832, 128, 64, 64), a(896, 128, 64, 64), a(960, 128, 64, 64)};
   public static final float[] f_r = a(0, 256, 256, 256);
   public static final float[] f_s = a(256, 256, 256, 256);
   public static final float[] f_t = a(896, 192, 128, 256);
   public static final float[] f_u = a(0, 512, 512, 128);
   public static final float[] f_v = a(512, 512, 256, 128);
   public static final float[] f_w = a(576, 256, 256, 64);
   public static final float[] f_x = a(576, 320, 128, 128);
   public static final float[] f_y = a(704, 320, 128, 128);
   public static final float[] f_z = a(512, 384, 64, 128);
   public static final float[][] f_A = new float[][]{a(832, 192, 64, 64), a(832, 256, 64, 64)};
   public static final float[] f_B = a(896, 448, 64, 64);
   public static final float[] f_C = a(768, 512, 256, 128);
   public static final float[][] f_D = new float[][]{a(0, 640, 128, 64), a(128, 640, 128, 64), a(256, 640, 128, 64), a(384, 640, 128, 64)};
   public static final float[][] f_E = new float[][]{a(512, 640, 128, 64), a(640, 640, 128, 64)};
   public static final float[] f_F = a(768, 640, 256, 64);
   public static final float[] f_G = a(0, 704, 128, 192);
   public static final float[] f_H = a(128, 704, 512, 192);
   public static final float[] f_I = a(640, 704, 384, 64);
   public static final float[] f_J = a(640, 768, 128, 128);
   public static final float[] f_K = a(768, 768, 128, 128);
   public static final float[][] f_L = new float[][]{a(0, 896, 128, 64), a(128, 896, 128, 64)};
   public static final float[] f_M = a(256, 896, 256, 64);
   public static final float[] f_N = a(512, 896, 128, 64);
   public static final float[] f_O = a(640, 896, 128, 128);
   public static final float[] f_P = a(896, 768, 128, 128);
   public static final float[] f_Q = a(0, 960, 64, 64);
   public static final float[] f_R = a(64, 960, 64, 64);
   public static final float[] f_S = a(128, 960, 64, 64);
   public static final float[] f_T = a(192, 960, 64, 64);
   public static final float[] f_U = a(256, 960, 128, 64);
   public static final float[] f_V = a(768, 896, 64, 128);
   private static volatile NativeImage[] f_Y;
   private static volatile NativeImage[] f_Z;
   private static Identifier f_aa;
   private static Identifier f_ab;
   private static boolean f_ac;

   private FxSpriteRenderer() {
   }

   private static float[] a(int var0, int var1, int var2, int var3) {
      return new float[]{var0 / 1024.0F, var1 / 1024.0F, (var0 + var2) / 1024.0F, (var1 + var3) / 1024.0F};
   }

   public static Identifier a() {
      c();
      return f_aa;
   }

   public static Identifier b() {
      c();
      return f_ab;
   }

   private static void c() {
      if (!f_ac) {
         f_ac = true;
         Thread var0 = new Thread(FxSpriteRenderer::d, "DuelsEnjoyer-FxSprites");
         var0.setDaemon(true);
         var0.setPriority(1);
         var0.start();
      }

      NativeImage[] var2 = f_Y;
      if (var2 != null) {
         f_Y = null;
         f_aa = FxTextureRenderer.a("fx/atlas", var2, false);
      }

      NativeImage[] var1 = f_Z;
      if (var1 != null) {
         f_Z = null;
         f_ab = FxTextureRenderer.a("fx/curtain", var1, true);
      }
   }

   private static void d() {
      try {
         BufferedImage var0 = new BufferedImage(2048, 2048, 2);
         int[] var1 = new int[4194304];
         a(var1);
         var0.setRGB(0, 0, 2048, 2048, var1, 0, 2048);
         a(var0);
         var0.getRGB(0, 0, 2048, 2048, var1, 0, 2048);
         Object var3 = null;
         a(var1, 2048, 2048);
         f_Y = FxTextureRenderer.a(var1, 2048, 2048, 7);
         f_Z = e();
      } catch (Throwable var2) {
         ErrorLogUtil.a("FxSprites.build", var2);
      }
   }

   private static void a(int[] var0, float[] var1, FxSpriteRenderer.I_a var2) {
      int var3 = Math.round(var1[0] * 2048.0F);
      int var4 = Math.round(var1[1] * 2048.0F);
      int var5 = Math.round(var1[2] * 2048.0F);
      int var6 = Math.round(var1[3] * 2048.0F);
      int var7 = var5 - var3;
      int var8 = var6 - var4;

      for (int var9 = var4; var9 < var6; var9++) {
         float var10 = (var9 - var4 + 0.5F) / var8 * 2.0F - 1.0F;

         for (int var11 = var3; var11 < var5; var11++) {
            float var12 = (var11 - var3 + 0.5F) / var7 * 2.0F - 1.0F;
            var0[var9 * 2048 + var11] = var2.at(var12, var10);
         }
      }
   }

   private static int a(float var0) {
      int var1 = Math.round(Math.max(0.0F, Math.min(1.0F, var0)) * 255.0F);
      return var1 << 24 | 16777215;
   }

   private static int a(float var0, float var1, float var2, float var3) {
      return Math.round(b(var0) * 255.0F) << 24 | Math.round(b(var1) * 255.0F) << 16 | Math.round(b(var2) * 255.0F) << 8 | Math.round(b(var3) * 255.0F);
   }

   private static float b(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   private static float a(float var0, float var1, float var2) {
      float var3 = b((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float a(float var0, float var1) {
      if (var0 >= 1.0F) {
         return 0.0F;
      }

      float var2 = (float)Math.exp(-var0 * var0 / (2.0F * var1 * var1));
      float var3 = (float)Math.exp(-1.0F / (2.0F * var1 * var1));
      return (var2 - var3) / (1.0F - var3);
   }

   private static void a(int[] var0) {
      a(var0, f_c, (var0x, var1) -> a(a((float)Math.sqrt(var0x * var0x + var1 * var1), 0.36F)));
      a(var0, f_b, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         float var3 = a(var2 / 0.22F, 0.38F);
         float var4 = a(var2, 0.22F) * 0.42F;
         float var5 = (float)Math.exp(-Math.abs(var1) / 0.018F) * Math.max(0.0F, 1.0F - Math.abs(var0x)) * 0.55F;
         float var6 = (float)Math.exp(-Math.abs(var0x) / 0.018F) * Math.max(0.0F, 1.0F - Math.abs(var1)) * 0.55F;
         float var7 = a(1.0F, 0.85F, Math.max(Math.abs(var0x), Math.abs(var1)));
         return a((var3 + var4 + (var5 + var6) * (1.0F - var3)) * var7);
      });
      a(var0, f_d, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         return a(a(0.92F, 0.35F, var2) * 0.85F + a(var2, 0.45F) * 0.15F);
      });
      a(var0, f_f, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         float var3 = (float)Math.exp(-Math.pow((var2 - 0.82F) / 0.06F, 2.0)) * 0.9F;
         float var4 = var2 < 0.82F ? 0.1F + 0.12F * var2 : 0.0F;
         float var5 = var0x + 0.34F;
         float var6 = var1 + 0.36F;
         float var7 = (float)Math.exp(-(var5 * var5 + var6 * var6 * 1.6F) / 0.012F) * 0.95F;
         float var8 = Math.min(1.0F, var3 + var4 + var7) * a(1.0F, 0.9F, var2);
         return a(var8, 0.92F + 0.08F * var7, 0.97F + 0.03F * var7, 1.0F);
      });
      a(var0, f_g, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         return a((float)Math.exp(-Math.pow((var2 - 0.78F) / 0.07F, 2.0)) * a(1.0F, 0.92F, var2));
      });
      a(var0, f_i, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         float var3 = a(var2 / 0.3F, 0.4F);
         float var4 = a(var2, 0.3F) * 0.55F;
         float var5 = Math.min(1.0F, var3 + var4);
         return a(var5, 1.0F, 0.78F + 0.22F * var3, 0.55F + 0.45F * var3);
      });
      a(var0, f_m, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         return a(Math.min(1.0F, a(var2 / 0.25F, 0.4F) + a(var2, 0.18F) * 0.35F));
      });
      a(var0, f_n, (var0x, var1) -> {
         float var2 = (float)Math.exp(-var0x * var0x / 0.0512F);
         float var3 = a(-1.0F, 0.7F, var1) * a(1.0F, 0.86F, var1);
         return a(var2 * var3 * a(1.0F, 0.8F, Math.abs(var0x)));
      });
      a(var0, f_o, (var0x, var1) -> {
         float var2 = (var0x + 1.0F) * 0.5F;
         float var3 = 0.12F + 0.5F * var2 * var2;
         float var4 = (float)Math.exp(-var1 * var1 / (2.0F * var3 * var3 * 0.25F));
         float var5 = (float)Math.pow(var2, 2.4) * a(1.0F, 0.9F, var0x);
         float var6 = a((float)Math.sqrt((var0x - 0.86F) * (var0x - 0.86F) * 9.0F + var1 * var1), 0.3F);
         return a(Math.min(1.0F, var4 * var5 + var6 * 0.8F));
      });
      a(var0, f_t, (var0x, var1) -> {
         float var2 = (var1 + 1.0F) * 0.5F;
         float var3 = (float)Math.exp(-var0x * var0x / (2.0F * (0.22F + 0.2F * var2) * (0.22F + 0.2F * var2)));
         float var4 = (float)Math.pow(1.0F - var2, 1.3) * a(0.0F, 0.08F, var2);
         return a(var3 * var4 * a(1.0F, 0.8F, Math.abs(var0x)));
      });
      a(var0, f_w, (var0x, var1) -> a((float)Math.exp(-var1 * var1 / 0.0288F) * 0.9F + (float)Math.exp(-var1 * var1 / 0.32000002F) * 0.25F));
      a(var0, f_r, FxSpriteRenderer::b);
      a(var0, f_s, FxSpriteRenderer::c);
      a(var0, f_x, (var0x, var1) -> {
         float var2 = Math.abs(var0x);
         float var3 = Math.abs(var1);
         float var4 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         float var5 = (float)Math.exp(-var2 / (0.04F * (1.0F - var3) + 0.004F)) * (float)Math.pow(Math.max(0.0F, 1.0F - var3), 1.6);
         float var6 = (float)Math.exp(-var3 / (0.04F * (1.0F - var2) + 0.004F)) * (float)Math.pow(Math.max(0.0F, 1.0F - var2), 1.6);
         float var7 = Math.abs((var0x + var1) * 0.7071F);
         float var8 = Math.abs((var0x - var1) * 0.7071F);
         float var9 = (float)Math.exp(-var7 / 0.022F) * (float)Math.pow(Math.max(0.0F, 1.0F - var8 * 2.0F), 2.0) * 0.4F;
         float var10 = (float)Math.exp(-var8 / 0.022F) * (float)Math.pow(Math.max(0.0F, 1.0F - var7 * 2.0F), 2.0) * 0.4F;
         float var11 = a(var4 / 0.28F, 0.36F) + a(var4, 0.2F) * 0.3F;
         return a(Math.min(1.0F, var11 + var5 + var6 + var9 + var10) * a(1.0F, 0.9F, Math.max(var2, var3)));
      });
      a(var0, f_J, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         float var3 = a(0.6F, 0.55F, var2);
         float var4 = a(var2, 0.42F) * 0.5F;
         return a(Math.min(1.0F, var3 + var4 * (1.0F - var3)));
      });
      a(
         var0,
         f_O,
         (var0x, var1) -> {
            float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
            float var3 = Math.max(
               Math.max(a(var0x, var1, -0.3F, 0.08F, 0.42F), a(var0x, var1, 0.28F, 0.12F, 0.4F)),
               Math.max(a(var0x, var1, 0.0F, -0.15F, 0.5F), a(var0x, var1, 0.05F, 0.3F, 0.34F))
            );
            float var4 = MusicPlayerUtil.a(var0x * 3.2F + 7.0F, var1 * 3.2F + 3.0F, 5, 91);
            float var5 = a(0.22F, 0.62F, var3 + var4 * 0.22F) * a(1.0F, 0.82F, var2);
            float var6 = 0.84F + 0.16F * b(0.5F - var1 * 0.6F + var4 * 0.4F);
            return a(var5, var6, var6, var6 * 1.01F);
         }
      );
      a(var0, f_P, (var0x, var1) -> {
         float var2 = (float)Math.sqrt(var0x * var0x + var1 * var1);
         float var3 = (float)Math.exp(-Math.pow((var2 - 0.78F) / 0.075F, 2.0));
         float var4 = (float)Math.exp(-Math.pow((var2 - 0.72F) / 0.04F, 2.0)) * 0.35F;
         float var5 = a(var2 / 0.8F, 0.5F) * 0.12F;
         float var6 = Math.min(1.0F, var3 * 0.8F + var4 + var5) * a(1.0F, 0.94F, var2);
         return a(var6, 1.0F, 0.92F + 0.08F * var3, 0.86F + 0.14F * var3);
      });
   }

   private static int b(float var0, float var1) {
      float var2 = (float)Math.sqrt(var0 * var0 + var1 * var1);
      float var3 = 0.9F;
      if (var2 > var3 + 0.02F) {
         return 16183004;
      }

      float var4 = a(var3 + 0.015F, var3 - 0.015F, var2);
      float var5 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var2 / var3 * (var2 / var3)));
      float var6 = 0.0F;
      var6 += a(var0, var1, -0.25F, -0.2F, 0.32F) * 0.55F;
      var6 += a(var0, var1, 0.18F, 0.05F, 0.26F) * 0.45F;
      var6 += a(var0, var1, 0.05F, -0.42F, 0.2F) * 0.4F;
      var6 += a(var0, var1, -0.4F, 0.28F, 0.18F) * 0.35F;
      var6 += a(var0, var1, 0.32F, 0.4F, 0.14F) * 0.3F;
      float var7 = MusicPlayerUtil.a(var0 * 9.0F + 3.0F, var1 * 9.0F + 7.0F, 4, 17) * 0.08F;
      float var8 = (0.62F + 0.38F * (float)Math.pow(var5, 0.45)) * (1.0F - Math.min(0.5F, var6) + var7);
      return a(var4, 0.97F * var8, 0.94F * var8, 0.86F * var8);
   }

   private static float a(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var0 - var2;
      float var6 = var1 - var3;
      return (float)Math.exp(-(var5 * var5 + var6 * var6) / (var4 * var4));
   }

   private static int c(float var0, float var1) {
      float var2 = (float)Math.sqrt(var0 * var0 + var1 * var1);
      float var3 = 0.92F;
      float var4 = a(var3 + 0.012F, var3 - 0.012F, var2);
      float var5 = (var1 + var3) / (2.0F * var3);
      if (var5 > 0.48F) {
         float var6 = (var5 - 0.48F) / 0.52F;
         float var7 = 0.085F;
         float var8 = (var5 - 0.48F) % var7 / var7;
         float var9 = 0.12F + 0.55F * var6;
         var4 *= a(var9 - 0.06F, var9 + 0.06F, var8);
      }

      float var13 = 1.0F;
      float var14 = 0.9F;
      float var15 = 0.45F;
      float var16 = 1.0F;
      float var10 = 0.32F;
      float var11 = 0.62F;
      float var12 = a(0.0F, 1.0F, var5);
      return a(var4, var13 + (var16 - var13) * var12, var14 + (var10 - var14) * var12, var15 + (var11 - var15) * var12);
   }

   private static Graphics2D a(BufferedImage var0, float[] var1) {
      int var2 = Math.round(var1[0] * 2048.0F);
      int var3 = Math.round(var1[1] * 2048.0F);
      int var4 = Math.round(var1[2] * 2048.0F);
      int var5 = Math.round(var1[3] * 2048.0F);
      Graphics2D var6 = var0.createGraphics();
      var6.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      var6.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
      var6.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      var6.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
      var6.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
      var6.clipRect(var2, var3, var4 - var2, var5 - var3);
      var6.translate(var2, var3);
      var6.scale(2.0, 2.0);
      return var6;
   }

   private static void a(BufferedImage var0) {
      Graphics2D var1 = a(var0, f_e);
      var1.setColor(Color.WHITE);
      var1.translate(64, 64);
      var1.setStroke(new BasicStroke(5.5F, 1, 1));

      for (int var2 = 0; var2 < 6; var2++) {
         var1.drawLine(0, 0, 0, -50);
         var1.drawLine(0, -24, -13, -36);
         var1.drawLine(0, -24, 13, -36);
         var1.drawLine(0, -38, -8, -46);
         var1.drawLine(0, -38, 8, -46);
         var1.rotate(1.0471975511965976);
      }

      var1.fill(new Float(-9.0F, -9.0F, 18.0F, 18.0F));
      var1.dispose();
      var1 = a(var0, f_h);
      var1.setColor(Color.WHITE);
      var1.fill(new java.awt.geom.RoundRectangle2D.Float(14.0F, 38.0F, 100.0F, 52.0F, 14.0F, 14.0F));
      var1.dispose();
      var1 = a(var0, f_j);
      java.awt.geom.Path2D.Float var16 = new java.awt.geom.Path2D.Float();
      var16.moveTo(64.0F, 118.0F);
      var16.curveTo(18.0F, 96.0F, 12.0F, 38.0F, 40.0F, 14.0F);
      var16.curveTo(50.0F, 8.0F, 58.0F, 14.0F, 64.0F, 26.0F);
      var16.curveTo(70.0F, 14.0F, 78.0F, 8.0F, 88.0F, 14.0F);
      var16.curveTo(116.0F, 38.0F, 110.0F, 96.0F, 64.0F, 118.0F);
      var16.closePath();
      var1.setPaint(new GradientPaint(64.0F, 118.0F, new Color(225, 225, 225), 64.0F, 20.0F, Color.WHITE));
      var1.fill(var16);
      var1.setColor(new Color(255, 255, 255, 120));
      var1.setStroke(new BasicStroke(2.0F));
      var1.drawLine(64, 110, 64, 40);
      var1.dispose();
      var1 = a(var0, f_k);
      var16 = new java.awt.geom.Path2D.Float();
      var16.moveTo(64.0F, 6.0F);
      var16.curveTo(104.0F, 30.0F, 104.0F, 92.0F, 64.0F, 118.0F);
      var16.curveTo(24.0F, 92.0F, 24.0F, 30.0F, 64.0F, 6.0F);
      var16.closePath();
      var1.setPaint(new GradientPaint(30.0F, 30.0F, Color.WHITE, 100.0F, 110.0F, new Color(205, 205, 205)));
      var1.fill(var16);
      var1.setColor(new Color(150, 150, 150));
      var1.setStroke(new BasicStroke(3.0F, 1, 1));
      var1.drawLine(64, 14, 64, 122);
      var1.setStroke(new BasicStroke(1.8F, 1, 1));

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = 38 + var3 * 18;
         var1.drawLine(64, var4 + 8, 46, var4 - 6);
         var1.drawLine(64, var4 + 8, 82, var4 - 6);
      }

      var1.dispose();
      var1 = a(var0, f_l);
      var16 = new java.awt.geom.Path2D.Float();
      float[][] var19 = new float[][]{
         {64.0F, 6.0F},
         {74.0F, 30.0F},
         {92.0F, 22.0F},
         {88.0F, 46.0F},
         {118.0F, 44.0F},
         {104.0F, 62.0F},
         {114.0F, 72.0F},
         {84.0F, 80.0F},
         {88.0F, 96.0F},
         {68.0F, 88.0F},
         {66.0F, 120.0F},
         {62.0F, 120.0F},
         {60.0F, 88.0F},
         {40.0F, 96.0F},
         {44.0F, 80.0F},
         {14.0F, 72.0F},
         {24.0F, 62.0F},
         {10.0F, 44.0F},
         {40.0F, 46.0F},
         {36.0F, 22.0F},
         {54.0F, 30.0F}
      };
      var16.moveTo(var19[0][0], var19[0][1]);

      for (int var20 = 1; var20 < var19.length; var20++) {
         var16.lineTo(var19[var20][0], var19[var20][1]);
      }

      var16.closePath();
      var1.setPaint(new GradientPaint(30.0F, 20.0F, Color.WHITE, 100.0F, 110.0F, new Color(200, 200, 200)));
      var1.fill(var16);
      var1.setColor(new Color(150, 150, 150));
      var1.setStroke(new BasicStroke(2.0F, 1, 1));
      var1.drawLine(64, 118, 64, 20);
      var1.drawLine(64, 84, 100, 50);
      var1.drawLine(64, 84, 28, 50);
      var1.dispose();
      float[] var21 = new float[]{0.9F, 0.2F, -0.55F, 0.2F};

      for (int var5 = 0; var5 < 4; var5++) {
         var1 = a(var0, f_p[var5]);
         var1.setColor(Color.WHITE);
         var1.translate(32, 34);
         float var6 = var21[var5];

         for (int var7 = -1; var7 <= 1; var7 += 2) {
            java.awt.geom.Path2D.Float var8 = new java.awt.geom.Path2D.Float();
            var8.moveTo(0.0F, 0.0F);
            var8.curveTo(var7 * 8, -10.0F * var6 - 3.0F, var7 * 18, -16.0F * var6 - 2.0F, var7 * 28, -14.0F * var6 + 2.0F);
            var8.curveTo(var7 * 18, -9.0F * var6 + 3.0F, var7 * 9, -3.0F * var6 + 4.0F, 0.0F, 4.0F);
            var8.closePath();
            var1.fill(var8);
         }

         var1.fill(new Float(-3.5F, -2.5F, 7.0F, 7.0F));
         var1.dispose();
      }

      float[] var22 = new float[]{0.8F, 0.0F, -0.7F};

      for (int var23 = 0; var23 < 3; var23++) {
         var1 = a(var0, f_q[var23]);
         var1.setColor(Color.WHITE);
         var1.translate(32, 30);
         float var25 = var22[var23];

         for (int var27 = -1; var27 <= 1; var27 += 2) {
            java.awt.geom.Path2D.Float var9 = new java.awt.geom.Path2D.Float();
            var9.moveTo(var27 * 3, -2.0F);
            var9.lineTo(var27 * 14, -10.0F * var25 - 6.0F);
            var9.lineTo(var27 * 28, -12.0F * var25 - 2.0F);
            var9.quadTo(var27 * 24, -4.0F * var25 + 4.0F, var27 * 22, -3.0F * var25 + 8.0F);
            var9.quadTo(var27 * 18, -2.0F * var25 + 4.0F, var27 * 14, -1.0F * var25 + 9.0F);
            var9.quadTo(var27 * 10, 4.0F, var27 * 6, 8.0F);
            var9.lineTo(var27 * 3, 5.0F);
            var9.closePath();
            var1.fill(var9);
         }

         var1.fill(new Float(-4.5F, -5.0F, 9.0F, 14.0F));
         java.awt.geom.Path2D.Float var28 = new java.awt.geom.Path2D.Float();
         var28.moveTo(-4.0F, -3.0F);
         var28.lineTo(-3.0F, -10.0F);
         var28.lineTo(-1.0F, -4.0F);
         var28.lineTo(1.0F, -4.0F);
         var28.lineTo(3.0F, -10.0F);
         var28.lineTo(4.0F, -3.0F);
         var28.closePath();
         var1.fill(var28);
         var1.dispose();
      }

      l(a(var0, f_u));
      m(a(var0, f_v));
      float[] var24 = new float[]{0.9F, 0.3F, -0.5F, 0.3F};

      for (int var26 = 0; var26 < 4; var26++) {
         b(a(var0, f_D[var26]), var24[var26]);
      }

      c(a(var0, f_E[0]), 1.0F);
      c(a(var0, f_E[1]), -0.55F);
      d(a(var0, f_A[0]), 1.0F);
      d(a(var0, f_A[1]), 0.22F);
      c(a(var0, f_B));
      d(a(var0, f_y));
      e(a(var0, f_z));
      f(a(var0, f_C));
      g(a(var0, f_F));
      h(a(var0, f_I));
      i(a(var0, f_G));
      j(a(var0, f_H));
      k(a(var0, f_K));
      a(a(var0, f_L[0]), 1.0F);
      a(a(var0, f_L[1]), -0.7F);
      a(a(var0, f_M));
      b(a(var0, f_N));
      b(var0);
   }

   private static void b(BufferedImage var0) {
      Graphics2D var1 = a(var0, f_Q);
      java.awt.geom.Path2D.Float var2 = new java.awt.geom.Path2D.Float();
      var2.moveTo(9.0F, 55.0F);
      var2.lineTo(27.0F, 5.0F);
      var2.lineTo(57.0F, 36.0F);
      var2.lineTo(40.0F, 59.0F);
      var2.closePath();
      var1.setPaint(new GradientPaint(14.0F, 10.0F, new Color(255, 255, 255, 215), 50.0F, 58.0F, new Color(255, 255, 255, 110)));
      var1.fill(var2);
      var1.setColor(Color.WHITE);
      var1.setStroke(new BasicStroke(2.6F, 1, 1));
      var1.draw(var2);
      var1.setColor(new Color(255, 255, 255, 200));
      var1.setStroke(new BasicStroke(1.6F, 1, 1));
      var1.drawLine(24, 18, 43, 42);
      var1.dispose();
      var1 = a(var0, f_R);
      var1.setColor(new Color(200, 200, 200));
      var1.fillRect(5, 5, 54, 54);
      var1.setColor(Color.WHITE);
      var1.fillPolygon(new int[]{5, 59, 50, 14}, new int[]{5, 5, 14, 14}, 4);
      var1.setColor(new Color(232, 232, 232));
      var1.fillPolygon(new int[]{5, 14, 14, 5}, new int[]{5, 14, 50, 59}, 4);
      var1.setColor(new Color(150, 150, 150));
      var1.fillPolygon(new int[]{5, 14, 50, 59}, new int[]{59, 50, 50, 59}, 4);
      var1.setColor(new Color(172, 172, 172));
      var1.fillPolygon(new int[]{59, 59, 50, 50}, new int[]{5, 59, 50, 14}, 4);
      var1.setColor(new Color(214, 214, 214));
      var1.fillRect(14, 14, 36, 36);
      var1.dispose();
      var1 = a(var0, f_S);
      var1.translate(32, 32);
      var1.rotate(-0.7853981633974483);
      java.awt.geom.Path2D.Float var3 = new java.awt.geom.Path2D.Float();
      var3.moveTo(0.0F, -28.0F);
      var3.curveTo(11.0F, -20.0F, 12.0F, 6.0F, 3.0F, 22.0F);
      var3.lineTo(0.0F, 24.0F);
      var3.lineTo(-3.0F, 22.0F);
      var3.curveTo(-10.0F, 8.0F, -11.0F, -18.0F, 0.0F, -28.0F);
      var3.closePath();
      var1.setPaint(new GradientPaint(0.0F, -28.0F, Color.WHITE, 0.0F, 24.0F, new Color(222, 222, 222)));
      var1.fill(var3);
      var1.setColor(new Color(170, 170, 170, 200));
      var1.setStroke(new BasicStroke(1.0F));

      for (int var4 = 0; var4 < 5; var4++) {
         int var5 = -16 + var4 * 7;
         var1.drawLine(0, var5, 7, var5 - 5);
         var1.drawLine(0, var5 + 3, -7, var5 - 2);
      }

      var1.setColor(new Color(190, 190, 190));
      var1.setStroke(new BasicStroke(1.4F, 1, 1));
      var1.drawLine(0, -24, 0, 30);
      var1.dispose();
      var1 = a(var0, f_T);
      var1.translate(32, 32);

      for (int var16 = 0; var16 < 3; var16++) {
         int var18 = 5 + var16;
         float var6 = 24.0F - var16 * 7.5F;
         int var7 = 205 + var16 * 18;

         for (int var8 = 0; var8 < var18; var8++) {
            AffineTransform var9 = var1.getTransform();
            var1.rotate(6.283185307179586 * var8 / var18 + var16 * 0.6);
            Float var10 = new Float(-var6 * 0.42F, -var6, var6 * 0.84F, var6 * 1.05F);
            var1.setColor(new Color(var7, var7, var7));
            var1.fill(var10);
            var1.setColor(new Color(120, 120, 120, 120));
            var1.setStroke(new BasicStroke(1.1F));
            var1.draw(var10);
            var1.setTransform(var9);
         }
      }

      var1.setColor(new Color(150, 150, 150, 220));
      var1.setStroke(new BasicStroke(1.3F, 1, 1));
      java.awt.geom.Path2D.Float var17 = new java.awt.geom.Path2D.Float();
      var17.moveTo(0.0F, 0.0F);

      for (int var19 = 1; var19 < 40; var19++) {
         double var22 = var19 * 0.42;
         double var31 = var19 * 0.17;
         var17.lineTo((float)(Math.cos(var22) * var31), (float)(Math.sin(var22) * var31));
      }

      var1.draw(var17);
      var1.dispose();
      var1 = a(var0, f_U);

      for (int var20 = 0; var20 < 9; var20++) {
         float var23 = var20 / 8.0F;
         float var27 = Math.min(50.0F + 60.0F * (1.0F - Math.abs(var23 - 0.25F)), 116.0F - var23 * 22.0F);
         AffineTransform var32 = var1.getTransform();
         var1.translate(10.0F + var23 * 6.0F, 24.0F + var23 * 6.0F);
         var1.rotate(-0.3 + var23 * 0.95);
         int var36 = 255 - (int)(var23 * 34.0F);
         java.awt.geom.RoundRectangle2D.Float var40 = new java.awt.geom.RoundRectangle2D.Float(0.0F, -5.5F, var27, 11.0F, 11.0F, 11.0F);
         var1.setColor(new Color(var36, var36, var36));
         var1.fill(var40);
         var1.setColor(new Color(150, 150, 150, 110));
         var1.setStroke(new BasicStroke(0.9F));
         var1.draw(var40);
         var1.setTransform(var32);
      }

      var1.setPaint(new GradientPaint(4.0F, 10.0F, Color.WHITE, 60.0F, 40.0F, new Color(226, 226, 226)));
      var1.fill(new Float(2.0F, 10.0F, 60.0F, 26.0F));
      var1.dispose();
      var1 = a(var0, f_V);
      java.awt.geom.RoundRectangle2D.Float[] var21 = new java.awt.geom.RoundRectangle2D.Float[]{
         new java.awt.geom.RoundRectangle2D.Float(17.0F, 3.0F, 30.0F, 29.0F, 7.0F, 7.0F),
         new java.awt.geom.RoundRectangle2D.Float(17.0F, 33.0F, 30.0F, 47.0F, 5.0F, 5.0F),
         new java.awt.geom.RoundRectangle2D.Float(3.0F, 34.0F, 13.0F, 44.0F, 6.0F, 6.0F),
         new java.awt.geom.RoundRectangle2D.Float(48.0F, 34.0F, 13.0F, 44.0F, 6.0F, 6.0F),
         new java.awt.geom.RoundRectangle2D.Float(17.0F, 80.0F, 14.0F, 45.0F, 5.0F, 5.0F),
         new java.awt.geom.RoundRectangle2D.Float(33.0F, 80.0F, 14.0F, 45.0F, 5.0F, 5.0F)
      };

      for (int var24 = 3; var24 >= 1; var24--) {
         var1.setColor(new Color(255, 255, 255, 26 * (4 - var24)));
         var1.setStroke(new BasicStroke(var24 * 2.2F, 1, 1));

         for (java.awt.geom.RoundRectangle2D.Float var41 : var21) {
            var1.draw(var41);
         }
      }

      var1.setPaint(new GradientPaint(32.0F, 0.0F, new Color(255, 255, 255, 230), 32.0F, 128.0F, new Color(255, 255, 255, 150)));

      for (java.awt.geom.RoundRectangle2D.Float var38 : var21) {
         var1.fill(var38);
      }

      var1.setColor(Color.WHITE);
      var1.setStroke(new BasicStroke(1.4F));

      for (java.awt.geom.RoundRectangle2D.Float var39 : var21) {
         var1.draw(var39);
      }

      var1.dispose();
   }

   private static void a(Graphics2D var0, float var1) {
      var0.setColor(new Color(236, 226, 230));
      var0.setStroke(new BasicStroke(1.8F, 1, 1));
      a(var0, 50.0F, 36.0F, 6.0F, 38.0F);
      a(var0, 50.0F, 37.0F, 8.0F, 41.0F);
      java.awt.geom.Path2D.Float var2 = new java.awt.geom.Path2D.Float();
      var2.moveTo(60.0F, 32.0F);
      var2.curveTo(58.0F, 32.0F - 14.0F * var1, 50.0F, 32.0F - 24.0F * var1, 40.0F, 32.0F - 28.0F * var1);
      var2.curveTo(52.0F, 32.0F - 18.0F * var1, 64.0F, 32.0F - 8.0F * var1, 72.0F, 33.0F);
      var2.closePath();
      var0.setColor(new Color(200, 186, 194));
      var0.fill(var2);
      var0.setPaint(new GradientPaint(0.0F, 26.0F, Color.WHITE, 0.0F, 42.0F, new Color(214, 204, 210)));
      var0.fill(new Float(44.0F, 28.0F, 38.0F, 12.0F));
      java.awt.geom.Path2D.Float var3 = new java.awt.geom.Path2D.Float();
      var3.moveTo(78.0F, 31.0F);
      var3.curveTo(92.0F, 29.0F, 104.0F, 28.0F, 114.0F, 30.0F);
      var3.lineTo(114.0F, 33.0F);
      var3.curveTo(104.0F, 32.0F, 92.0F, 34.0F, 78.0F, 37.0F);
      var3.closePath();
      var0.setColor(Color.WHITE);
      var0.fill(var3);
      var0.fill(new Float(110.0F, 27.0F, 9.0F, 8.0F));
      java.awt.geom.Path2D.Float var4 = new java.awt.geom.Path2D.Float();
      var4.moveTo(118.0F, 29.0F);
      var4.lineTo(125.0F, 32.0F);
      var4.lineTo(121.0F, 37.0F);
      var4.lineTo(117.0F, 34.0F);
      var4.closePath();
      var0.setColor(new Color(244, 236, 230));
      var0.fill(var4);
      var0.setColor(new Color(24, 20, 24));
      Shape var5 = var0.getClip();
      var0.clip(new Rectangle(121, 20, 10, 24));
      var0.fill(var4);
      var0.setClip(var5);
      java.awt.geom.Path2D.Float var6 = new java.awt.geom.Path2D.Float();
      var6.moveTo(56.0F, 33.0F);
      var6.curveTo(56.0F, 33.0F - 16.0F * var1, 66.0F, 33.0F - 26.0F * var1, 76.0F, 33.0F - 31.0F * var1);
      var6.curveTo(74.0F, 33.0F - 20.0F * var1, 72.0F, 33.0F - 8.0F * var1, 70.0F, 34.0F);
      var6.closePath();
      var0.setColor(Color.WHITE);
      var0.fill(var6);
      var0.clip(new Float(60.0F, 33.0F - 40.0F * var1 - 6.0F, 30.0F, 16.0F + Math.abs(var1) * 6.0F));
      var0.setColor(new Color(22, 18, 22));
      var0.fill(var6);
      var0.setClip(var5);
      var0.dispose();
   }

   private static void a(Graphics2D var0) {
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(236.0F, 32.0F);
      var1.curveTo(232.0F, 18.0F, 200.0F, 14.0F, 160.0F, 16.0F);
      var1.curveTo(120.0F, 18.0F, 84.0F, 24.0F, 56.0F, 30.0F);
      var1.lineTo(56.0F, 34.0F);
      var1.curveTo(84.0F, 40.0F, 120.0F, 46.0F, 160.0F, 48.0F);
      var1.curveTo(200.0F, 50.0F, 232.0F, 46.0F, 236.0F, 32.0F);
      var1.closePath();
      java.awt.geom.Path2D.Float var2 = new java.awt.geom.Path2D.Float();
      var2.moveTo(60.0F, 32.0F);
      var2.curveTo(40.0F, 22.0F, 22.0F, 8.0F, 6.0F, 4.0F);
      var2.curveTo(18.0F, 18.0F, 22.0F, 28.0F, 16.0F, 32.0F);
      var2.curveTo(22.0F, 36.0F, 18.0F, 46.0F, 6.0F, 60.0F);
      var2.curveTo(22.0F, 56.0F, 40.0F, 42.0F, 60.0F, 32.0F);
      var2.closePath();
      var0.setColor(new Color(255, 240, 232, 190));
      var0.fill(var2);
      var0.setColor(new Color(255, 236, 226, 200));
      var0.fill(new Float(176.0F, 4.0F, 22.0F, 16.0F));
      var0.fill(new Float(176.0F, 44.0F, 22.0F, 16.0F));
      var0.setPaint(new GradientPaint(0.0F, 16.0F, Color.WHITE, 0.0F, 48.0F, new Color(236, 232, 240)));
      var0.fill(var1);
      Shape var3 = var0.getClip();
      var0.clip(var1);
      var0.setColor(new Color(255, 104, 52));
      var0.fill(new Float(186.0F, 14.0F, 44.0F, 22.0F));
      var0.fill(new Float(136.0F, 20.0F, 40.0F, 26.0F));
      var0.fill(new Float(90.0F, 26.0F, 28.0F, 12.0F));
      var0.setColor(new Color(255, 150, 70));
      var0.fill(new Float(150.0F, 26.0F, 16.0F, 10.0F));
      var0.setColor(new Color(255, 255, 255, 110));
      var0.fill(new Float(150.0F, 28.0F, 70.0F, 5.0F));
      var0.setClip(var3);
      var0.setColor(new Color(30, 30, 40));
      var0.fill(new Float(222.0F, 23.0F, 4.0F, 4.0F));
      var0.fill(new Float(222.0F, 37.0F, 4.0F, 4.0F));
      var0.dispose();
   }

   private static void b(Graphics2D var0) {
      var0.setPaint(new GradientPaint(0.0F, 14.0F, new Color(190, 255, 240), 0.0F, 34.0F, new Color(60, 140, 170)));
      var0.fill(new Float(46.0F, 12.0F, 36.0F, 28.0F));
      var0.setColor(new Color(255, 255, 255, 140));
      var0.fill(new Float(54.0F, 16.0F, 10.0F, 7.0F));
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(8.0F, 36.0F);
      var1.curveTo(24.0F, 26.0F, 104.0F, 26.0F, 120.0F, 36.0F);
      var1.curveTo(104.0F, 46.0F, 24.0F, 46.0F, 8.0F, 36.0F);
      var1.closePath();
      var0.setPaint(new GradientPaint(0.0F, 28.0F, new Color(222, 226, 236), 0.0F, 46.0F, new Color(96, 100, 118)));
      var0.fill(var1);
      var0.setColor(new Color(70, 72, 88));
      var0.fill(new Float(44.0F, 40.0F, 40.0F, 9.0F));
      Color[] var2 = new Color[]{new Color(255, 220, 120), new Color(140, 255, 200), new Color(255, 140, 200)};

      for (int var3 = 0; var3 < 7; var3++) {
         var0.setColor(var2[var3 % 3]);
         var0.fill(new Float(20 + var3 * 13, 35.0F, 5.0F, 4.0F));
      }

      var0.dispose();
   }

   private static void b(Graphics2D var0, float var1) {
      var0.translate(64, 34);

      for (int var2 = -1; var2 <= 1; var2 += 2) {
         java.awt.geom.Path2D.Float var3 = new java.awt.geom.Path2D.Float();
         var3.moveTo(var2 * 4, -2.0F);
         var3.curveTo(var2 * 12, -10.0F * var1 - 4.0F, var2 * 18, -16.0F * var1 - 3.0F, var2 * 25, -16.0F * var1 - 1.0F);
         var3.curveTo(var2 * 36, -12.0F * var1 + 2.0F, var2 * 48, -6.0F * var1 + 6.0F, var2 * 60, -4.0F * var1 + 10.0F);
         var3.curveTo(var2 * 46, -6.0F * var1 + 10.0F, var2 * 34, -10.0F * var1 + 9.0F, var2 * 26, -12.0F * var1 + 7.0F);
         var3.curveTo(var2 * 18, -8.0F * var1 + 7.0F, var2 * 10, -2.0F * var1 + 6.0F, var2 * 3, 5.0F);
         var3.closePath();
         var0.setColor(new Color(236, 240, 244));
         var0.fill(var3);
         Shape var4 = var0.getClip();
         var0.clip(new Rectangle(var2 > 0 ? 44 : -70, -40, 26, 80));
         var0.setColor(new Color(40, 44, 52));
         var0.fill(var3);
         var0.setClip(var4);
         var0.setColor(new Color(180, 188, 198, 150));
         var0.setStroke(new BasicStroke(2.0F, 1, 1));
         java.awt.geom.Path2D.Float var5 = new java.awt.geom.Path2D.Float();
         var5.moveTo(var2 * 44, -6.0F * var1 + 9.0F);
         var5.curveTo(var2 * 34, -10.0F * var1 + 9.0F, var2 * 18, -8.0F * var1 + 7.0F, var2 * 4, 5.0F);
         var0.draw(var5);
      }

      var0.setColor(Color.WHITE);
      var0.fill(new Float(-5.0F, -7.0F, 10.0F, 18.0F));
      var0.fill(new Float(-4.0F, -11.0F, 8.0F, 8.0F));
      var0.setColor(new Color(255, 196, 60));
      var0.fill(new Float(-1.5F, -15.0F, 3.0F, 5.0F));
      var0.dispose();
   }

   private static void c(Graphics2D var0, float var1) {
      Color var2 = Color.WHITE;
      Color var3 = new Color(222, 222, 234);
      Color var4 = new Color(196, 196, 214);
      a(var0, var3, 56.0F, 36.0F, 74.0F, 34.0F, 58.0F + 4.0F * var1, 36.0F - 30.0F * var1);
      a(var0, var4, 40.0F, 40.0F, 6.0F, 22.0F, 50.0F, 36.0F);
      a(var0, var3, 82.0F, 36.0F, 114.0F, 10.0F, 90.0F, 40.0F);
      a(var0, var2, 114.0F, 10.0F, 124.0F, 16.0F, 112.0F, 16.0F);
      a(var0, var2, 30.0F, 40.0F, 64.0F, 30.0F, 98.0F, 38.0F, 64.0F, 48.0F);
      a(var0, var4, 30.0F, 40.0F, 64.0F, 48.0F, 98.0F, 38.0F, 64.0F, 42.0F);
      a(var0, var2, 50.0F, 38.0F, 78.0F, 36.0F, 66.0F - 6.0F * var1, 38.0F - 34.0F * var1);
      a(var0, var3, 64.0F, 37.0F, 78.0F, 36.0F, 66.0F - 6.0F * var1, 38.0F - 34.0F * var1);
      var0.dispose();
   }

   private static void a(Graphics2D var0, Color var1, float... var2) {
      java.awt.geom.Path2D.Float var3 = new java.awt.geom.Path2D.Float();
      var3.moveTo(var2[0], var2[1]);

      for (int var4 = 2; var4 < var2.length; var4 += 2) {
         var3.lineTo(var2[var4], var2[var4 + 1]);
      }

      var3.closePath();
      var0.setColor(var1);
      var0.fill(var3);
   }

   private static void d(Graphics2D var0, float var1) {
      var0.translate(32, 32);
      AffineTransform var2 = var0.getTransform();
      var0.scale(var1, 1.0);

      for (int var3 = -1; var3 <= 1; var3 += 2) {
         java.awt.geom.Path2D.Float var4 = new java.awt.geom.Path2D.Float();
         var4.moveTo(var3 * 2, -2.0F);
         var4.curveTo(var3 * 10, -26.0F, var3 * 30, -26.0F, var3 * 28, -10.0F);
         var4.curveTo(var3 * 26, -2.0F, var3 * 12, 0.0F, var3 * 2, 0.0F);
         var4.closePath();
         java.awt.geom.Path2D.Float var5 = new java.awt.geom.Path2D.Float();
         var5.moveTo(var3 * 2, 0.0F);
         var5.curveTo(var3 * 22, 2.0F, var3 * 24, 18.0F, var3 * 14, 22.0F);
         var5.curveTo(var3 * 8, 24.0F, var3 * 4, 12.0F, var3 * 2, 4.0F);
         var5.closePath();
         var0.setColor(Color.WHITE);
         var0.fill(var4);
         var0.fill(var5);
         var0.setColor(new Color(150, 150, 150, 190));
         var0.setStroke(new BasicStroke(2.2F, 1, 1));
         var0.draw(var4);
         var0.draw(var5);
         var0.setColor(new Color(110, 110, 110, 200));
         var0.fill(new Float(var3 * 19 - 3, -16.0F, 6.0F, 6.0F));
         var0.fill(new Float(var3 * 13 - 2, 12.0F, 4.0F, 4.0F));
      }

      var0.setTransform(var2);
      var0.setColor(new Color(70, 70, 70));
      var0.fill(new Float(-2.0F, -12.0F, 4.0F, 26.0F));
      var0.setStroke(new BasicStroke(1.2F));
      a(var0, -1.0F, -12.0F, -6.0F, -20.0F);
      a(var0, 1.0F, -12.0F, 6.0F, -20.0F);
      var0.dispose();
   }

   private static void c(Graphics2D var0) {
      var0.setColor(new Color(255, 255, 255, 230));
      var0.setStroke(new BasicStroke(1.4F, 1, 1));
      a(var0, 32.0F, 58.0F, 32.0F, 30.0F);
      var0.fill(new Float(30.0F, 54.0F, 4.0F, 8.0F));

      for (int var1 = 0; var1 < 15; var1++) {
         double var2 = 3.141592653589793 * (0.06 + 0.88 * var1 / 14.0);
         float var4 = 32.0F - (float)Math.cos(var2) * 24.0F;
         float var5 = 30.0F - (float)Math.sin(var2) * 22.0F;
         var0.setColor(new Color(255, 255, 255, 170));
         a(var0, 32.0F, 30.0F, var4, var5);
         var0.setColor(new Color(255, 255, 255, 220));
         var0.fill(new Float(var4 - 1.6F, var5 - 1.6F, 3.2F, 3.2F));
      }

      var0.dispose();
   }

   private static void d(Graphics2D var0) {
      float var1 = 64.0F;
      float var2 = 64.0F;
      float var3 = 58.0F;
      Float var4 = new Float(var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F);
      var0.clip(var4);
      Color[] var5 = new Color[]{new Color(230, 57, 70), Color.WHITE, new Color(255, 201, 60), Color.WHITE, new Color(45, 156, 219), Color.WHITE};
      float var6 = 50.0F;
      float var7 = 42.0F;

      for (int var8 = 0; var8 < 6; var8++) {
         double var9 = Math.toRadians(var8 * 60.0 + 10.0);
         double var11 = Math.toRadians((var8 + 1) * 60.0 + 10.0);
         java.awt.geom.Path2D.Float var13 = new java.awt.geom.Path2D.Float();
         var13.moveTo(var6, var7);

         for (int var14 = 0; var14 <= 12; var14++) {
            double var15 = var9 + (var11 - var9) * var14 / 12.0;
            var13.lineTo(var1 + Math.cos(var15) * (var3 + 4.0F), var2 + Math.sin(var15) * (var3 + 4.0F));
         }

         var13.closePath();
         var0.setColor(var5[var8]);
         var0.fill(var13);
      }

      var0.setColor(Color.WHITE);
      var0.fill(new Float(var6 - 9.0F, var7 - 7.0F, 18.0F, 14.0F));
      var0.setPaint(
         new RadialGradientPaint(
            new java.awt.geom.Point2D.Float(48.0F, 40.0F),
            86.0F,
            new float[]{0.0F, 0.55F, 1.0F},
            new Color[]{new Color(0, 0, 0, 0), new Color(0, 0, 0, 40), new Color(0, 0, 0, 150)}
         )
      );
      var0.fill(var4);
      var0.setColor(new Color(255, 255, 255, 150));
      var0.fill(new Float(28.0F, 22.0F, 26.0F, 15.0F));
      var0.dispose();
   }

   private static void e(Graphics2D var0) {
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(10.0F, 24.0F);
      var1.quadTo(32.0F, 2.0F, 54.0F, 24.0F);
      var1.lineTo(45.0F, 106.0F);
      var1.quadTo(32.0F, 112.0F, 19.0F, 106.0F);
      var1.closePath();
      var0.setPaint(new GradientPaint(32.0F, 108.0F, new Color(255, 246, 200), 32.0F, 8.0F, new Color(255, 116, 48)));
      var0.fill(var1);
      var0.setColor(new Color(214, 92, 30, 120));
      var0.setStroke(new BasicStroke(1.6F));
      a(var0, 32.0F, 10.0F, 32.0F, 108.0F);
      a(var0, 22.0F, 16.0F, 25.0F, 107.0F);
      a(var0, 42.0F, 16.0F, 39.0F, 107.0F);
      var0.setColor(new Color(255, 255, 230));
      var0.fill(new Float(27.0F, 100.0F, 10.0F, 14.0F));
      var0.dispose();
   }

   private static void f(Graphics2D var0) {
      float var1 = 128.0F;
      float var2 = 64.0F;
      float var3 = 34.0F;
      Area var4 = new Area(new Float(var1 - 116.0F, var2 - 22.0F, 232.0F, 44.0F));
      var4.subtract(new Area(new Float(var1 - 70.0F, var2 - 12.0F, 140.0F, 24.0F)));
      Area var5 = new Area(new Float(var1 - 96.0F, var2 - 17.5F, 192.0F, 35.0F));
      var5.subtract(new Area(new Float(var1 - 92.0F, var2 - 16.5F, 184.0F, 33.0F)));
      var4.subtract(var5);
      Shape var6 = var0.getClip();
      Color var7 = new Color(224, 214, 246, 210);
      var0.clip(new Rectangle(0, 0, 256, (int)var2));
      var0.setColor(var7);
      var0.fill(var4);
      var0.setClip(var6);
      Float var8 = new Float(var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F);
      var0.setPaint(
         new RadialGradientPaint(
            new java.awt.geom.Point2D.Float(var1 - 12.0F, var2 - 14.0F),
            var3 * 1.5F,
            new float[]{0.0F, 0.6F, 1.0F},
            new Color[]{new Color(238, 230, 255), new Color(168, 150, 222), new Color(70, 58, 120)}
         )
      );
      var0.fill(var8);
      var0.clip(var8);

      for (int var9 = 0; var9 < 6; var9++) {
         var0.setColor(new Color(255, 255, 255, var9 % 2 == 0 ? 34 : 18));
         var0.fill(new java.awt.geom.Rectangle2D.Float(var1 - var3, var2 - var3 + 8.0F + var9 * 11, var3 * 2.0F, 4 + var9 % 3 * 2));
      }

      var0.setClip(var6);
      var0.clip(new Rectangle(0, (int)var2, 256, 64));
      var0.setColor(var7);
      var0.fill(var4);
      var0.dispose();
   }

   private static void g(Graphics2D var0) {
      var0.setStroke(new BasicStroke(1.4F));
      var0.setColor(new Color(90, 90, 90, 200));
      a(var0, 0.0F, 36.0F, 70.0F, 34.0F);
      a(var0, new Color(240, 90, 90), 70.0F, 30.0F, 84.0F, 6.0F, 100.0F, 8.0F, 98.0F, 30.0F);
      a(var0, new Color(225, 225, 232), 66.0F, 34.0F, 106.0F, 30.0F, 106.0F, 38.0F, 70.0F, 38.0F);
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(70.0F, 32.0F);
      var1.curveTo(110.0F, 22.0F, 190.0F, 20.0F, 222.0F, 26.0F);
      var1.curveTo(236.0F, 30.0F, 236.0F, 40.0F, 222.0F, 42.0F);
      var1.curveTo(190.0F, 46.0F, 110.0F, 44.0F, 70.0F, 36.0F);
      var1.closePath();
      var0.setPaint(new GradientPaint(0.0F, 22.0F, Color.WHITE, 0.0F, 46.0F, new Color(200, 204, 214)));
      var0.fill(var1);
      var0.setColor(new Color(240, 90, 90));
      var0.fill(new java.awt.geom.Rectangle2D.Float(90.0F, 33.0F, 128.0F, 4.0F));
      var0.setColor(new Color(90, 170, 220));
      var0.fill(new Float(180.0F, 20.0F, 26.0F, 10.0F));
      var0.setColor(new Color(210, 214, 224));
      var0.fill(new Float(130.0F, 34.0F, 60.0F, 10.0F));
      var0.setColor(new Color(255, 255, 255, 120));
      var0.fill(new Float(232.0F, 10.0F, 6.0F, 44.0F));
      var0.dispose();
   }

   private static void h(Graphics2D var0) {
      var0.setColor(new Color(255, 244, 220));
      var0.fill(new java.awt.geom.Rectangle2D.Float(4.0F, 8.0F, 376.0F, 48.0F));
      var0.setColor(new Color(255, 122, 92));
      var0.setStroke(new BasicStroke(4.0F));
      var0.draw(new java.awt.geom.Rectangle2D.Float(6.0F, 10.0F, 372.0F, 44.0F));
      var0.setColor(new Color(255, 184, 60));
      var0.fill(new Float(18.0F, 20.0F, 24.0F, 24.0F));

      try {
         var0.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var0.setFont(new Font("SansSerif", 1, 30));
         var0.setColor(new Color(20, 150, 140));
         String var1 = "HELLO SUMMER";
         int var4 = var0.getFontMetrics().stringWidth(var1);
         var0.drawString(var1, 52 + (320 - var4) / 2, 43);
      } catch (Throwable var3) {
         var0.setColor(new Color(20, 150, 140));

         for (int var2 = 0; var2 < 3; var2++) {
            var0.fill(new java.awt.geom.Rectangle2D.Float(56.0F, 20 + var2 * 9, 312.0F, 4.0F));
         }
      }

      var0.dispose();
   }

   private static void i(Graphics2D var0) {
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(64.0F, 6.0F);
      var1.curveTo(132.0F, 6.0F, 128.0F, 94.0F, 84.0F, 136.0F);
      var1.lineTo(44.0F, 136.0F);
      var1.curveTo(0.0F, 94.0F, -4.0F, 6.0F, 64.0F, 6.0F);
      var1.closePath();
      Shape var2 = var0.getClip();
      var0.clip(var1);
      Color[] var3 = new Color[]{new Color(255, 107, 107), new Color(255, 209, 102), new Color(46, 196, 182), Color.WHITE};
      int var4 = 0;

      for (float var5 = 136.0F; var5 > 4.0F; var4++) {
         var0.setColor(var3[var4 % var3.length]);
         var0.fill(new Float(64.0F - var5 / 2.0F, -40.0F, var5, 180.0F));
         var5 -= 22.0F;
      }

      var0.setPaint(
         new RadialGradientPaint(
            new java.awt.geom.Point2D.Float(46.0F, 44.0F),
            100.0F,
            new float[]{0.0F, 0.6F, 1.0F},
            new Color[]{new Color(255, 255, 255, 70), new Color(0, 0, 0, 0), new Color(0, 0, 0, 110)}
         )
      );
      var0.fill(var1);
      var0.setClip(var2);
      var0.setColor(new Color(120, 84, 52));
      var0.setStroke(new BasicStroke(1.6F));
      a(var0, 46.0F, 136.0F, 54.0F, 164.0F);
      a(var0, 82.0F, 136.0F, 74.0F, 164.0F);
      a(var0, 58.0F, 136.0F, 60.0F, 164.0F);
      a(var0, 70.0F, 136.0F, 68.0F, 164.0F);
      var0.setColor(new Color(150, 96, 52));
      var0.fill(new java.awt.geom.RoundRectangle2D.Float(50.0F, 162.0F, 28.0F, 22.0F, 4.0F, 4.0F));
      var0.setColor(new Color(110, 70, 36));
      a(var0, 50.0F, 170.0F, 78.0F, 170.0F);
      var0.dispose();
   }

   private static void j(Graphics2D var0) {
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(484.0F, 104.0F);
      var1.curveTo(474.0F, 62.0F, 384.0F, 48.0F, 302.0F, 56.0F);
      var1.curveTo(222.0F, 62.0F, 160.0F, 80.0F, 120.0F, 94.0F);
      var1.curveTo(100.0F, 98.0F, 80.0F, 96.0F, 66.0F, 80.0F);
      var1.curveTo(50.0F, 62.0F, 32.0F, 52.0F, 12.0F, 48.0F);
      var1.curveTo(30.0F, 74.0F, 52.0F, 96.0F, 72.0F, 104.0F);
      var1.curveTo(52.0F, 112.0F, 32.0F, 134.0F, 14.0F, 160.0F);
      var1.curveTo(36.0F, 152.0F, 60.0F, 134.0F, 82.0F, 116.0F);
      var1.curveTo(112.0F, 118.0F, 152.0F, 132.0F, 222.0F, 140.0F);
      var1.curveTo(322.0F, 152.0F, 432.0F, 142.0F, 484.0F, 104.0F);
      var1.closePath();
      var0.setPaint(new GradientPaint(0.0F, 56.0F, new Color(200, 202, 222), 0.0F, 146.0F, Color.WHITE));
      var0.fill(var1);
      Shape var2 = var0.getClip();
      var0.clip(var1);
      var0.setColor(new Color(176, 178, 204, 160));
      var0.setStroke(new BasicStroke(2.0F, 1, 1));

      for (int var3 = 0; var3 < 6; var3++) {
         java.awt.geom.Path2D.Float var4 = new java.awt.geom.Path2D.Float();
         var4.moveTo(460 - var3 * 4, 118 + var3 * 4);
         var4.curveTo(400.0F, 130 + var3 * 4, 330.0F, 138 + var3 * 3, 260.0F, 136 + var3 * 2);
         var0.draw(var4);
      }

      var0.setColor(new Color(255, 255, 255, 90));

      for (int var5 = 0; var5 < 7; var5++) {
         var0.fill(new Float(190 + var5 * 34, 66 + var5 % 3 * 6, 10 + var5 % 2 * 6, 7.0F));
      }

      var0.setClip(var2);
      java.awt.geom.Path2D.Float var6 = new java.awt.geom.Path2D.Float();
      var6.moveTo(360.0F, 126.0F);
      var6.curveTo(340.0F, 150.0F, 310.0F, 172.0F, 286.0F, 180.0F);
      var6.curveTo(316.0F, 172.0F, 350.0F, 156.0F, 384.0F, 132.0F);
      var6.closePath();
      var0.setColor(new Color(214, 216, 236));
      var0.fill(var6);
      var0.setColor(new Color(60, 60, 90));
      var0.fill(new Float(420.0F, 98.0F, 7.0F, 6.0F));
      var0.dispose();
   }

   private static void k(Graphics2D var0) {
      float var1 = 64.0F;
      float var2 = 44.0F;
      a(var0, new Color(255, 107, 107), 64.0F, 4.0F, 64.0F, 44.0F, 18.0F, 44.0F);
      a(var0, new Color(255, 209, 102), 64.0F, 4.0F, 110.0F, 44.0F, 64.0F, 44.0F);
      a(var0, new Color(46, 196, 182), 110.0F, 44.0F, 64.0F, 124.0F, 64.0F, 44.0F);
      a(var0, Color.WHITE, 18.0F, 44.0F, 64.0F, 44.0F, 64.0F, 124.0F);
      var0.setColor(new Color(90, 60, 40, 200));
      var0.setStroke(new BasicStroke(2.0F));
      a(var0, 64.0F, 4.0F, 64.0F, 124.0F);
      a(var0, 18.0F, 44.0F, 110.0F, 44.0F);
      var0.dispose();
   }

   private static void l(Graphics2D var0) {
      var0.setColor(Color.WHITE);
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(30.0F, 62.0F);
      var1.curveTo(30.0F, 52.0F, 40.0F, 48.0F, 52.0F, 50.0F);
      var1.lineTo(96.0F, 56.0F);
      var1.curveTo(112.0F, 58.0F, 118.0F, 48.0F, 124.0F, 40.0F);
      var1.curveTo(128.0F, 36.0F, 134.0F, 38.0F, 132.0F, 46.0F);
      var1.curveTo(128.0F, 70.0F, 112.0F, 84.0F, 88.0F, 86.0F);
      var1.lineTo(46.0F, 86.0F);
      var1.curveTo(36.0F, 86.0F, 30.0F, 76.0F, 30.0F, 62.0F);
      var1.closePath();
      var0.fill(var1);
      var0.setStroke(new BasicStroke(4.0F, 1, 1));
      java.awt.geom.Path2D.Float var2 = new java.awt.geom.Path2D.Float();
      var2.moveTo(22.0F, 98.0F);
      var2.lineTo(118.0F, 98.0F);
      var2.curveTo(134.0F, 98.0F, 140.0F, 90.0F, 138.0F, 80.0F);
      var0.draw(var2);
      var0.drawLine(48, 86, 44, 98);
      var0.drawLine(96, 86, 100, 98);
      var0.fill(new Float(30.0F, 22.0F, 34.0F, 36.0F));
      var0.fill(new Float(64.0F, 30.0F, 26.0F, 28.0F));
      var0.fill(new Float(70.0F, 18.0F, 16.0F, 16.0F));
      java.awt.geom.Path2D.Float var3 = new java.awt.geom.Path2D.Float();
      var3.moveTo(70.0F, 24.0F);
      var3.curveTo(72.0F, 10.0F, 82.0F, 6.0F, 90.0F, 12.0F);
      var3.lineTo(86.0F, 24.0F);
      var3.closePath();
      var0.fill(var3);
      var0.fill(new Float(88.0F, 9.0F, 6.0F, 6.0F));
      var0.setStroke(new BasicStroke(1.6F));
      var0.drawLine(86, 44, 180, 58);

      for (int var4 = 0; var4 < 4; var4++) {
         float var5 = 186 + var4 * 78;
         float var6 = 52 + (var4 % 2 == 0 ? 0 : -6);
         a(var0, var5, var6, var4);
         if (var4 > 0) {
            var0.setStroke(new BasicStroke(1.4F));
            var0.drawLine(Math.round(var5 - 52.0F), Math.round(var6 + 2.0F + (var4 % 2 == 0 ? 6 : -6) * 0), Math.round(var5 + 2.0F), Math.round(var6 + 4.0F));
         }
      }
   }

   private static void a(Graphics2D var0, float var1, float var2, int var3) {
      var0.fill(new Float(var1, var2, 44.0F, 20.0F));
      java.awt.geom.Path2D.Float var4 = new java.awt.geom.Path2D.Float();
      var4.moveTo(var1 + 34.0F, var2 + 6.0F);
      var4.curveTo(var1 + 42.0F, var2 - 4.0F, var1 + 46.0F, var2 - 12.0F, var1 + 50.0F, var2 - 18.0F);
      var4.lineTo(var1 + 58.0F, var2 - 14.0F);
      var4.curveTo(var1 + 52.0F, var2 - 4.0F, var1 + 48.0F, var2 + 6.0F, var1 + 42.0F, var2 + 14.0F);
      var4.closePath();
      var0.fill(var4);
      var0.fill(new Float(var1 + 48.0F, var2 - 22.0F, 16.0F, 10.0F));
      var0.fill(new Float(var1 + 58.0F, var2 - 19.0F, 10.0F, 6.0F));
      var0.setStroke(new BasicStroke(2.2F, 1, 1));
      java.awt.geom.Path2D.Float var5 = new java.awt.geom.Path2D.Float();
      var5.moveTo(var1 + 52.0F, var2 - 21.0F);
      var5.curveTo(var1 + 48.0F, var2 - 30.0F, var1 + 44.0F, var2 - 34.0F, var1 + 40.0F, var2 - 38.0F);
      var5.moveTo(var1 + 47.0F, var2 - 30.0F);
      var5.lineTo(var1 + 52.0F, var2 - 38.0F);
      var5.moveTo(var1 + 44.0F, var2 - 34.0F);
      var5.lineTo(var1 + 38.0F, var2 - 32.0F);
      var5.moveTo(var1 + 55.0F, var2 - 21.0F);
      var5.curveTo(var1 + 56.0F, var2 - 30.0F, var1 + 58.0F, var2 - 34.0F, var1 + 62.0F, var2 - 38.0F);
      var5.moveTo(var1 + 57.0F, var2 - 30.0F);
      var5.lineTo(var1 + 64.0F, var2 - 30.0F);
      var0.draw(var5);
      var0.setStroke(new BasicStroke(3.4F, 1, 1));
      float var6 = var3 % 2 == 0 ? 1.0F : 0.6F;
      a(var0, var1 + 36.0F, var2 + 14.0F, var1 + 50.0F * var6 + 6.0F, var2 + 28.0F);
      a(var0, var1 + 50.0F * var6 + 6.0F, var2 + 28.0F, var1 + 56.0F * var6 + 4.0F, var2 + 24.0F);
      a(var0, var1 + 32.0F, var2 + 15.0F, var1 + 42.0F, var2 + 32.0F);
      a(var0, var1 + 8.0F, var2 + 14.0F, var1 - 10.0F * var6, var2 + 26.0F);
      a(var0, var1 - 10.0F * var6, var2 + 26.0F, var1 - 18.0F * var6, var2 + 24.0F);
      a(var0, var1 + 12.0F, var2 + 15.0F, var1 + 2.0F, var2 + 32.0F);
      var0.fill(new Float(var1 - 4.0F, var2 + 2.0F, 8.0F, 6.0F));
   }

   private static void a(Graphics2D var0, float var1, float var2, float var3, float var4) {
      var0.draw(new java.awt.geom.Line2D.Float(var1, var2, var3, var4));
   }

   private static void m(Graphics2D var0) {
      var0.setColor(Color.WHITE);
      var0.setStroke(new BasicStroke(5.0F, 1, 1));
      a(var0, 60.0F, 84.0F, 230.0F, 70.0F);
      java.awt.geom.Path2D.Float var1 = new java.awt.geom.Path2D.Float();
      var1.moveTo(64.0F, 82.0F);
      var1.curveTo(44.0F, 70.0F, 22.0F, 64.0F, 10.0F, 62.0F);
      var1.curveTo(18.0F, 74.0F, 16.0F, 88.0F, 8.0F, 102.0F);
      var1.curveTo(28.0F, 100.0F, 46.0F, 96.0F, 66.0F, 88.0F);
      var1.closePath();
      var0.fill(var1);
      java.awt.geom.Path2D.Float var2 = new java.awt.geom.Path2D.Float();
      var2.moveTo(120.0F, 80.0F);
      var2.curveTo(112.0F, 60.0F, 118.0F, 44.0F, 134.0F, 38.0F);
      var2.lineTo(150.0F, 40.0F);
      var2.curveTo(160.0F, 52.0F, 160.0F, 66.0F, 156.0F, 78.0F);
      var2.closePath();
      var0.fill(var2);
      java.awt.geom.Path2D.Float var3 = new java.awt.geom.Path2D.Float();
      var3.moveTo(132.0F, 42.0F);
      var3.curveTo(110.0F, 40.0F, 92.0F, 50.0F, 74.0F, 46.0F);
      var3.curveTo(90.0F, 58.0F, 104.0F, 66.0F, 122.0F, 74.0F);
      var3.closePath();
      var0.fill(var3);
      var0.fill(new Float(138.0F, 22.0F, 18.0F, 18.0F));
      java.awt.geom.Path2D.Float var4 = new java.awt.geom.Path2D.Float();
      var4.moveTo(126.0F, 28.0F);
      var4.lineTo(170.0F, 22.0F);
      var4.lineTo(152.0F, 18.0F);
      var4.curveTo(150.0F, 8.0F, 144.0F, 2.0F, 132.0F, 0.0F);
      var4.curveTo(140.0F, 8.0F, 142.0F, 14.0F, 140.0F, 22.0F);
      var4.closePath();
      var0.fill(var4);
      java.awt.geom.Path2D.Float var5 = new java.awt.geom.Path2D.Float();
      var5.moveTo(154.0F, 30.0F);
      var5.lineTo(164.0F, 34.0F);
      var5.lineTo(154.0F, 35.0F);
      var5.closePath();
      var0.fill(var5);
      var0.setStroke(new BasicStroke(4.0F, 1, 1));
      a(var0, 146.0F, 50.0F, 172.0F, 74.0F);
      a(var0, 140.0F, 76.0F, 158.0F, 92.0F);
      a(var0, 158.0F, 92.0F, 166.0F, 90.0F);
   }

   static void a(int[] var0, int var1, int var2) {
      int[] var3 = (int[])var0.clone();

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            for (int var6 = 0; var6 < var1; var6++) {
               int var7 = var5 * var1 + var6;
               if (var0[var7] >>> 24 == 0) {
                  int var8 = 0;
                  int var9 = 0;
                  int var10 = 0;
                  int var11 = 0;

                  for (int var12 = -1; var12 <= 1; var12++) {
                     int var13 = var5 + var12;
                     if (var13 >= 0 && var13 < var2) {
                        for (int var14 = -1; var14 <= 1; var14++) {
                           int var15 = var6 + var14;
                           if (var15 >= 0 && var15 < var1 && (var14 | var12) != 0) {
                              int var16 = var0[var13 * var1 + var15];
                              if (var16 >>> 24 != 0 || (var16 & 16777215) != 0) {
                                 var8 += var16 >> 16 & 0xFF;
                                 var9 += var16 >> 8 & 0xFF;
                                 var10 += var16 & 0xFF;
                                 var11++;
                              }
                           }
                        }
                     }
                  }

                  if (var11 > 0) {
                     var3[var7] = var8 / var11 << 16 | var9 / var11 << 8 | var10 / var11;
                  }
               }
            }
         }

         System.arraycopy(var3, 0, var0, 0, var0.length);
      }

      for (int var17 = 0; var17 < var0.length; var17++) {
         if (var0[var17] == 0) {
            var0[var17] = 16777215;
         }
      }
   }

   private static NativeImage[] e() {
      short var0 = 1024;
      short var1 = 512;
      int[] var2 = new int[var0 * var1];
      float[] var3 = new float[var0];
      float[] var4 = new float[var0];

      for (int var5 = 0; var5 < var0; var5++) {
         float var6 = (float)var5 / var0;
         float var7 = 0.0F;
         int[] var8 = new int[]{89, 131, 197, 263, 337};
         float[] var9 = new float[]{2.1F, 0.4F, 3.3F, 1.2F, 4.4F};

         for (int var10 = 0; var10 < var8.length; var10++) {
            var7 += (float)Math.sin(var6 * 3.141592653589793 * 2.0 * var8[var10] + var9[var10] + 1.5 * Math.sin(var6 * 3.141592653589793 * 2.0 * (var10 + 2)));
         }

         var4[var5] = (float)Math.pow(b(0.5F + var7 / (2.0F * var8.length) * 1.6F), 3.0);
      }

      for (int var14 = 0; var14 < var0; var14++) {
         float var16 = (float)var14 / var0;
         float var18 = 0.0F;
         int[] var21 = new int[]{3, 7, 13, 23, 41, 67};
         float[] var23 = new float[]{0.5F, 0.35F, 0.3F, 0.22F, 0.16F, 0.1F};
         float[] var25 = new float[]{0.3F, 1.7F, 4.1F, 2.2F, 5.3F, 0.9F};

         for (int var11 = 0; var11 < var21.length; var11++) {
            var18 += var23[var11] * (float)Math.sin(var16 * 3.141592653589793 * 2.0 * var21[var11] + var25[var11]);
         }

         var18 = 0.5F + 0.5F * var18 / 1.2F;
         var3[var14] = (float)Math.pow(b(var18), 1.8);
      }

      for (int var15 = 0; var15 < var1; var15++) {
         float var17 = (float)var15 / (var1 - 1);

         for (int var20 = 0; var20 < var0; var20++) {
            float var22 = 0.88F;
            float var24;
            if (var17 > var22) {
               var24 = a(1.0F, var22, var17);
            } else {
               float var26 = (var22 - var17) / var22;
               var24 = (float)Math.exp(-var26 * 2.6F) * (0.75F + 0.25F * var3[(var20 + 37) % var0]);
            }

            float var27 = (float)Math.exp(-Math.pow((var17 - var22 + 0.03F) / 0.035F, 2.0)) * 0.45F;
            float var28 = var17 < var22 ? (var22 - var17) / var22 : 0.0F;
            float var12 = var4[var20] * (float)Math.exp(-var28 * (1.2F + 2.2F * (1.0F - var4[var20]))) * (var17 < var22 ? 1.0F : a(1.0F, var22, var17));
            float var13 = b(var24 * (0.35F + 0.65F * var3[var20]) + var27 * var3[var20] + var12 * 0.38F);
            var2[var15 * var0 + var20] = Math.round(var13 * 255.0F) << 24 | 16777215;
         }
      }

      return FxTextureRenderer.a(var2, var0, var1, 5);
   }

   private interface I_a {
      int at(float var1, float var2);
   }
}
