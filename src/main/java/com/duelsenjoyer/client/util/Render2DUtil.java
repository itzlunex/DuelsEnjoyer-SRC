package com.duelsenjoyer.client.util;

import com.duelsenjoyer.client.mixin.CameraAccessor;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class Render2DUtil {
   private static final Minecraft f_d = Minecraft.getInstance();
   private static final float f_e = 8.0F;
   private static float f_f = 0.0F / 0.0F;
   private static float f_g = 0.0F / 0.0F;
   private static double f_h;
   private static double f_i;
   private static double f_j = 1.0;
   private static double f_k;
   private static double f_l = 1.0;
   private static double f_m;
   private static final Map<Integer, Identifier> f_n = new HashMap<>();
   private static final Map<Integer, Identifier> f_o = new HashMap<>();
   private static final Map<Integer, Identifier> f_p = new HashMap<>();
   private static Identifier f_q;
   private static final int f_r = 128;
   public static final int f_a = -15922156;
   public static final int f_b = -723976;
   public static final int f_c = -6514261;
   private static int f_s = 1;
   private static int f_t = 1;
   private static int f_u = -15922156;

   private Render2DUtil() {
   }

   public static double[] a(Vec3 var0) {
      Camera var1 = f_d.gameRenderer.mainCamera();
      Vec3 var2 = ((CameraAccessor)var1).ismet$getPos();
      double var3 = Math.toRadians(var1.yRot());
      double var5 = Math.toRadians(var1.xRot());
      double var7 = var0.x - var2.x;
      double var9 = var0.y - var2.y;
      double var11 = var0.z - var2.z;
      double var13 = -Math.sin(var3) * Math.cos(var5);
      double var15 = -Math.sin(var5);
      double var17 = Math.cos(var3) * Math.cos(var5);
      double var19 = -Math.cos(var3);
      double var21 = -Math.sin(var3);
      double var23 = -var21 * var15;
      double var25 = var21 * var13 - var19 * var17;
      double var27 = var19 * var15;
      double var29 = var7 * var13 + var9 * var15 + var11 * var17;
      double var31 = var7 * var19 + var11 * var21;
      double var33 = var7 * var23 + var9 * var25 + var11 * var27;
      if (c()) {
         double var35 = -var29;
         double var37 = var33 * f_j - var35 * f_k;
         double var39 = var33 * f_k + var35 * f_j;
         double var41 = var31 * f_l - var37 * f_m;
         double var43 = var31 * f_m + var37 * f_l;
         var31 = var41 + f_h;
         var33 = var43 + f_i;
         var29 = -var39;
      }

      if (var29 <= 0.05) {
         return null;
      }

      int var45 = f_d.getWindow().getGuiScaledWidth();
      int var36 = f_d.getWindow().getGuiScaledHeight();
      double var46 = var36 / 2.0 / Math.tan(Math.toRadians(RaytraceUtil.f_a) / 2.0);
      return new double[]{var45 / 2.0 + var31 / var29 * var46, var36 / 2.0 - var33 / var29 * var46, var29};
   }

   private static boolean c() {
      if ((Boolean)f_d.options.bobView().get() && f_d.getCameraEntity() instanceof AbstractClientPlayer var0) {
         float var10 = f_d.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         ClientAvatarState var2 = var0.avatarState();
         float var3 = var2.getBackwardsInterpolatedWalkDistance(var10);
         float var4 = var2.getInterpolatedBob(var10);
         if (var4 == 0.0F) {
            return false;
         }

         if (var3 != f_f || var4 != f_g) {
            f_f = var3;
            f_g = var4;
            float var5 = 3.1415927F;
            f_h = Mth.sin(var3 * var5) * var4 * 0.5F;
            f_i = -Math.abs(Mth.cos(var3 * var5) * var4);
            double var6 = Math.toRadians(Mth.sin(var3 * var5) * var4 * 3.0F);
            double var8 = Math.toRadians(Math.abs(Mth.cos(var3 * var5 - 0.2F) * var4) * 5.0F);
            f_l = Math.cos(var6);
            f_m = Math.sin(var6);
            f_j = Math.cos(var8);
            f_k = Math.sin(var8);
         }

         return true;
      } else {
         return false;
      }
   }

   public static double b(Vec3 var0) {
      Camera var1 = f_d.gameRenderer.mainCamera();
      Vec3 var2 = ((CameraAccessor)var1).ismet$getPos();
      double var3 = Math.toRadians(var1.yRot());
      double var5 = Math.toRadians(var1.xRot());
      double var7 = var0.x - var2.x;
      double var9 = var0.y - var2.y;
      double var11 = var0.z - var2.z;
      double var13 = -Math.sin(var3) * Math.cos(var5);
      double var15 = -Math.sin(var5);
      double var17 = Math.cos(var3) * Math.cos(var5);
      double var19 = -Math.cos(var3);
      double var21 = -Math.sin(var3);
      double var23 = -var21 * var15;
      double var25 = var21 * var13 - var19 * var17;
      double var27 = var19 * var15;
      double var29 = var7 * var19 + var11 * var21;
      double var31 = var7 * var23 + var9 * var25 + var11 * var27;
      return Math.atan2(-var31, var29);
   }

   public static int a() {
      return Math.max(1, f_d.getWindow().getGuiScale());
   }

   private static Identifier a(String var0, NativeImage var1) {
      Identifier var2 = Identifier.fromNamespaceAndPath("duelsenjoyer", "r2d/" + var0);
      Render2DUtil.I_a var3 = new Render2DUtil.I_a(var0, var1);
      var3.upload();
      f_d.getTextureManager().register(var2, var3);
      return var2;
   }

   private static float a(float var0, float var1) {
      return Math.max(0.0F, Math.min(1.0F, var0 - var1 + 0.5F));
   }

   private static Identifier a(int var0) {
      return f_n.computeIfAbsent(
         var0,
         var0x -> {
            int var1 = var0x * 2;
            NativeImage var2 = new NativeImage(var1, var1, false);

            for (int var3 = 0; var3 < var1; var3++) {
               for (int var4 = 0; var4 < var1; var4++) {
                  float var5 = var4 + 0.5F - var0x.intValue();
                  float var6 = var3 + 0.5F - var0x.intValue();
                  var2.setPixel(
                     var4, var3, Math.round(a((float)var0x.intValue(), (float)((float)Math.sqrt(var5 * var5 + var6 * var6))) * 255.0F) << 24 | 16777215
                  );
               }
            }

            return a("disc_" + var0x, var2);
         }
      );
   }

   private static Identifier a(int var0, int var1) {
      return b(var0, var1 * 4);
   }

   private static Identifier b(int var0, int var1) {
      return f_o.computeIfAbsent(var0 << 12 | Math.min(4095, var1), var2 -> {
         float var3 = var1 / 4.0F;
         int var4 = var0 * 2;
         NativeImage var5 = new NativeImage(var4, var4, false);

         for (int var6 = 0; var6 < var4; var6++) {
            for (int var7 = 0; var7 < var4; var7++) {
               float var8 = var7 + 0.5F - var0;
               float var9 = var6 + 0.5F - var0;
               float var10 = (float)Math.sqrt(var8 * var8 + var9 * var9);
               float var11 = a((float)var0, (float)var10) * (1.0F - a(var0 - var3, var10));
               var5.setPixel(var7, var6, Math.round(var11 * 255.0F) << 24 | 16777215);
            }
         }

         return a("ring_" + var0 + "_" + var1, var5);
      });
   }

   private static Identifier b(int var0) {
      return f_p.computeIfAbsent(var0, var0x -> {
         float var1 = var0x.intValue() / 4.0F;
         int var2 = (int)Math.ceil(var1) + 2;
         NativeImage var3 = new NativeImage(1, var2, false);
         float var4 = var2 / 2.0F;

         for (int var5 = 0; var5 < var2; var5++) {
            float var6 = Math.abs(var5 + 0.5F - var4);
            var3.setPixel(0, var5, Math.round(a(var1 / 2.0F, var6) * 255.0F) << 24 | 16777215);
         }

         return a("band_" + var0x, var3);
      });
   }

   private static Identifier d() {
      if (f_q == null) {
         NativeImage var0 = new NativeImage(128, 128, false);

         for (int var1 = 0; var1 < 128; var1++) {
            for (int var2 = 0; var2 < 128; var2++) {
               double var3 = (var2 + 0.5) / 128.0 * 2.0 - 1.0;
               double var5 = (var1 + 0.5) / 128.0 * 2.0 - 1.0;
               double var7 = Math.max(0.0, 1.0 - Math.sqrt(var3 * var3 + var5 * var5));
               double var9 = var7 * var7 * (3.0 - 2.0 * var7);
               var0.setPixel(var2, var1, (int)Math.round(var9 * var9 * 255.0) << 24 | 16777215);
            }
         }

         f_q = a("soft", var0);
      }

      return f_q;
   }

   private static void a(
      GuiGraphicsExtractor var0,
      Identifier var1,
      int var2,
      int var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      if (var4 > 0 && var5 > 0) {
         var0.blit(RenderPipelines.GUI_TEXTURED, var1, var2, var3, var6, var7, var4, var5, var8, var9, var10, var11, var12);
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5) {
      if (var5 >>> 24 != 0 && !(var3 <= var1) && !(var4 <= var2)) {
         Matrix3x2fStack var6 = var0.pose();
         var6.pushMatrix();
         var6.scale(0.125F, 0.125F);
         var0.fill(Math.round(var1 * 8.0F), Math.round(var2 * 8.0F), Math.round(var3 * 8.0F), Math.round(var4 * 8.0F), var5);
         var6.popMatrix();
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      Matrix3x2fStack var7 = var0.pose();
      var7.pushMatrix();
      var7.scale(0.125F, 0.125F);
      var0.fillGradient(Math.round(var1 * 8.0F), Math.round(var2 * 8.0F), Math.round(var3 * 8.0F), Math.round(var4 * 8.0F), var5, var6);
      var7.popMatrix();
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!(var3 <= var1) && !(var4 <= var2)) {
         Matrix3x2fStack var7 = var0.pose();
         var7.pushMatrix();
         var7.translate(var1, var4);
         var7.rotate(-1.5707964F);
         var7.scale(0.125F, 0.125F);
         var0.fillGradient(0, 0, Math.round((var4 - var2) * 8.0F), Math.round((var3 - var1) * 8.0F), var5, var6);
         var7.popMatrix();
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> 24 != 0 && !(var3 <= var1) && !(var4 <= var2)) {
         int var7 = a();
         int var8 = Math.round(var1 * var7);
         int var9 = Math.round(var2 * var7);
         int var10 = Math.round(var3 * var7);
         int var11 = Math.round(var4 * var7);
         int var12 = Math.round(Math.min(var5 * var7, Math.min(var10 - var8, var11 - var9) / 2.0F));
         Matrix3x2fStack var13 = var0.pose();
         var13.pushMatrix();
         var13.scale(1.0F / var7, 1.0F / var7);
         if (var12 < 1) {
            var0.fill(var8, var9, var10, var11, var6);
         } else {
            Identifier var14 = a(var12);
            int var15 = var12 * 2;
            a(var0, var14, var8, var9, var12, var12, 0.0F, 0.0F, var12, var12, var15, var15, var6);
            a(var0, var14, var10 - var12, var9, var12, var12, var12, 0.0F, var12, var12, var15, var15, var6);
            a(var0, var14, var8, var11 - var12, var12, var12, 0.0F, var12, var12, var12, var15, var15, var6);
            a(var0, var14, var10 - var12, var11 - var12, var12, var12, var12, var12, var12, var12, var15, var15, var6);
            if (var10 - var12 > var8 + var12) {
               var0.fill(var8 + var12, var9, var10 - var12, var11, var6);
            }

            if (var11 - var12 > var9 + var12) {
               var0.fill(var8, var9 + var12, var8 + var12, var11 - var12, var6);
               var0.fill(var10 - var12, var9 + var12, var10, var11 - var12, var6);
            }
         }

         var13.popMatrix();
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (var7 >>> 24 != 0 && !(var3 <= var1) && !(var4 <= var2)) {
         int var8 = a();
         int var9 = Math.round(var1 * var8);
         int var10 = Math.round(var2 * var8);
         int var11 = Math.round(var3 * var8);
         int var12 = Math.round(var4 * var8);
         int var13 = Math.max(1, Math.round(var6 * var8));
         int var14 = Math.round(Math.min(var5 * var8, Math.min(var11 - var9, var12 - var10) / 2.0F));
         Matrix3x2fStack var15 = var0.pose();
         var15.pushMatrix();
         var15.scale(1.0F / var8, 1.0F / var8);
         if (var14 < var13 + 1) {
            var0.fill(var9, var10, var11, var10 + var13, var7);
            var0.fill(var9, var12 - var13, var11, var12, var7);
            var0.fill(var9, var10 + var13, var9 + var13, var12 - var13, var7);
            var0.fill(var11 - var13, var10 + var13, var11, var12 - var13, var7);
         } else {
            Identifier var16 = a(var14, var13);
            int var17 = var14 * 2;
            a(var0, var16, var9, var10, var14, var14, 0.0F, 0.0F, var14, var14, var17, var17, var7);
            a(var0, var16, var11 - var14, var10, var14, var14, var14, 0.0F, var14, var14, var17, var17, var7);
            a(var0, var16, var9, var12 - var14, var14, var14, 0.0F, var14, var14, var14, var17, var17, var7);
            a(var0, var16, var11 - var14, var12 - var14, var14, var14, var14, var14, var14, var14, var17, var17, var7);
            if (var11 - var14 > var9 + var14) {
               var0.fill(var9 + var14, var10, var11 - var14, var10 + var13, var7);
               var0.fill(var9 + var14, var12 - var13, var11 - var14, var12, var7);
            }

            if (var12 - var14 > var10 + var14) {
               var0.fill(var9, var10 + var14, var9 + var13, var12 - var14, var7);
               var0.fill(var11 - var13, var10 + var14, var11, var12 - var14, var7);
            }
         }

         var15.popMatrix();
      }
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = (float)Math.hypot(var3 - var1, var4 - var2);
      if (!(var7 < 0.01F) && var6 >>> 24 != 0) {
         int var8 = a();
         float var9 = Math.max(0.75F, var5 * var8);
         int var10 = Math.max(3, Math.min(160, Math.round(var9 * 4.0F)));
         int var11 = (int)Math.ceil(var10 / 4.0F) + 2;
         Matrix3x2fStack var12 = var0.pose();
         var12.pushMatrix();
         var12.translate(var1, var2);
         var12.rotate((float)Math.atan2(var4 - var2, var3 - var1));
         var12.scale(1.0F / var8, 1.0F / var8);
         int var13 = Math.max(1, Math.round(var7 * var8));
         a(var0, b(var10), 0, -var11 / 2, var13, var11, 0.0F, 0.0F, 1, var11, 1, var11, var6);
         var12.popMatrix();
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      if (var7 > 0.0F) {
         b(var0, var1, var2, var3, var4, var5 * 3.4F, b(var6, 0.12F * var7));
         b(var0, var1, var2, var3, var4, var5 * 2.0F, b(var6, 0.22F * var7));
      }

      b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4) {
      if (var4 >>> 24 != 0 && !(var3 <= 0.0F)) {
         int var5 = a();
         int var6 = Math.round((var1 - var3) * var5);
         int var7 = Math.round((var2 - var3) * var5);
         int var8 = Math.round((var1 + var3) * var5);
         int var9 = Math.round((var2 + var3) * var5);
         int var10 = var8 - var6;
         int var11 = var9 - var7;
         if (var10 > 0 && var11 > 0) {
            int var12 = Math.max(1, Math.round(Math.min(var10, var11) / 2.0F));
            Matrix3x2fStack var13 = var0.pose();
            var13.pushMatrix();
            var13.scale(1.0F / var5, 1.0F / var5);
            if (var12 < 2) {
               var0.fill(var6, var7, var8, var9, var4);
            } else {
               a(var0, a(var12), var6, var7, var10, var11, 0.0F, 0.0F, var12 * 2, var12 * 2, var12 * 2, var12 * 2, var4);
            }

            var13.popMatrix();
         }
      }
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5) {
      if (var5 >>> 24 != 0 && !(var3 <= 0.0F)) {
         int var6 = a();
         int var7 = Math.max(2, Math.round(var3 * var6));
         int var8 = Math.max(1, Math.min(var7, Math.round(var4 * var6)));
         int var9 = Math.round(var1 * var6) - var7;
         int var10 = Math.round(var2 * var6) - var7;
         Matrix3x2fStack var11 = var0.pose();
         var11.pushMatrix();
         var11.scale(1.0F / var6, 1.0F / var6);
         int var12 = var7;
         if (var7 >= 32) {
            var12 = 32;

            while (var12 < var7) {
               var12 = var12 * 9 / 8;
            }
         }

         Identifier var13 = var12 == var7 ? a(var7, var8) : b(var12, Math.max(4, Math.round(var8 * 4.0F * var12 / var7)));
         a(var0, var13, var9, var10, var7 * 2, var7 * 2, 0.0F, 0.0F, var12 * 2, var12 * 2, var12 * 2, var12 * 2, var5);
         var11.popMatrix();
      }
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = Math.max(6, Math.min(96, (int)(Math.abs(var5) * var3 * 0.6F)));
      float var9 = var1 + (float)Math.cos(var4) * var3;
      float var10 = var2 + (float)Math.sin(var4) * var3;

      for (int var11 = 1; var11 <= var8; var11++) {
         float var12 = var4 + var5 * var11 / var8;
         float var13 = var1 + (float)Math.cos(var12) * var3;
         float var14 = var2 + (float)Math.sin(var12) * var3;
         b(var0, var9, var10, var13, var14, var6, var7);
         var9 = var13;
         var10 = var14;
      }
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4) {
      if (var4 >>> 24 != 0 && !(var3 <= 0.0F)) {
         int var5 = a();
         int var6 = Math.max(2, Math.round(var3 * 2.0F * var5));
         Matrix3x2fStack var7 = var0.pose();
         var7.pushMatrix();
         var7.scale(1.0F / var5, 1.0F / var5);
         a(var0, d(), Math.round(var1 * var5) - var6 / 2, Math.round(var2 * var5) - var6 / 2, var6, var6, 0.0F, 0.0F, 128, 128, 128, 128, var4);
         var7.popMatrix();
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (!(var6 <= 0.01F)) {
         int var7 = a();
         int var8 = Math.max(2, Math.round(var5 * var7));
         float var9 = var5 * 0.3F;
         int var10 = Math.round(var1 * var7) - var8;
         int var11 = Math.round((var2 + var9) * var7) - var8;
         int var12 = Math.round(var3 * var7) + var8;
         int var13 = Math.round((var4 + var9) * var7) + var8;
         int var14 = a(-16777216, var6);
         byte var15 = 64;
         int var16 = Math.max(1, Math.min(var8 * 2, Math.min((var12 - var10) / 2, (var13 - var11) / 2)));
         Matrix3x2fStack var17 = var0.pose();
         var17.pushMatrix();
         var17.scale(1.0F / var7, 1.0F / var7);
         Identifier var18 = d();
         a(var0, var18, var10, var11, var16, var16, 0.0F, 0.0F, var15, var15, 128, 128, var14);
         a(var0, var18, var12 - var16, var11, var16, var16, var15, 0.0F, var15, var15, 128, 128, var14);
         a(var0, var18, var10, var13 - var16, var16, var16, 0.0F, var15, var15, var15, 128, 128, var14);
         a(var0, var18, var12 - var16, var13 - var16, var16, var16, var15, var15, var15, var15, 128, 128, var14);
         a(var0, var18, var10 + var16, var11, var12 - var10 - 2 * var16, var16, var15 - 1, 0.0F, 2, var15, 128, 128, var14);
         a(var0, var18, var10 + var16, var13 - var16, var12 - var10 - 2 * var16, var16, var15 - 1, var15, 2, var15, 128, 128, var14);
         a(var0, var18, var10, var11 + var16, var16, var13 - var11 - 2 * var16, 0.0F, var15 - 1, var15, 2, 128, 128, var14);
         a(var0, var18, var12 - var16, var11 + var16, var16, var13 - var11 - 2 * var16, var15, var15 - 1, var15, 2, 128, 128, var14);
         a(var0, var18, var10 + var16, var11 + var16, var12 - var10 - 2 * var16, var13 - var11 - 2 * var16, var15 - 1, var15 - 1, 2, 2, 128, 128, var14);
         var17.popMatrix();
      }
   }

   public static void c(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (var7 >>> 24 != 0) {
         int var8 = a();
         float[] var9 = new float[]{var1 * var8, var3 * var8, var5 * var8};
         float[] var10 = new float[]{var2 * var8, var4 * var8, var6 * var8};
         float var11 = Math.min(var10[0], Math.min(var10[1], var10[2]));
         float var12 = Math.max(var10[0], Math.max(var10[1], var10[2]));
         if (!(var12 - var11 < 0.01F)) {
            int var13 = var7 >>> 24;
            int var14 = var7 & 16777215;
            Matrix3x2fStack var15 = var0.pose();
            var15.pushMatrix();
            var15.scale(1.0F / var8, 1.0F / var8);
            QuadBatchRenderer var16 = QuadBatchRenderer.a(var0, 256);

            for (int var17 = (int)Math.floor(var11); var17 < var12; var17++) {
               float var18 = Math.max(var11, var17);
               float var19 = Math.min(var12, var17 + 1.0F);
               if (!(var19 <= var18)) {
                  float var20 = 3.4028235E38F;
                  float var21 = -3.4028235E38F;
                  float var22 = 3.4028235E38F;
                  float var23 = -3.4028235E38F;

                  for (int var24 = 0; var24 < 3; var24++) {
                     int var25 = (var24 + 1) % 3;
                     float var26 = var10[var24];
                     float var27 = var10[var25];
                     if (!(Math.abs(var27 - var26) < 1.0E-4F)) {
                        float var28 = Math.min(var26, var27);
                        float var29 = Math.max(var26, var27);
                        if (var18 >= var28 - 0.001F && var18 <= var29 + 0.001F) {
                           float var30 = var9[var24] + (Math.max(var28, Math.min(var29, var18)) - var26) / (var27 - var26) * (var9[var25] - var9[var24]);
                           var20 = Math.min(var20, var30);
                           var21 = Math.max(var21, var30);
                        }

                        if (var19 >= var28 - 0.001F && var19 <= var29 + 0.001F) {
                           float var40 = var9[var24] + (Math.max(var28, Math.min(var29, var19)) - var26) / (var27 - var26) * (var9[var25] - var9[var24]);
                           var22 = Math.min(var22, var40);
                           var23 = Math.max(var23, var40);
                        }
                     }
                  }

                  if (var20 > var21) {
                     var20 = var22;
                     var21 = var23;
                  }

                  if (var22 > var23) {
                     var22 = var20;
                     var23 = var21;
                  }

                  if (!(var20 > var21)) {
                     float var34 = Math.max(var20, var22);
                     float var35 = Math.min(var20, var22);
                     float var36 = Math.min(var21, var23);
                     float var37 = Math.max(var21, var23);
                     int var38 = Math.round(var13 * (var19 - var18));
                     if (var38 > 0) {
                        int var39 = (int)Math.ceil(var34);
                        int var41 = (int)Math.floor(var36);
                        if (var41 > var39) {
                           var16.a(var0, var39, var17, var41, var17 + 1, var38 << 24 | var14);
                        }

                        int var31 = Math.min(var39, (int)Math.ceil(var37));

                        for (int var32 = (int)Math.floor(var35); var32 < var31; var32++) {
                           float var33 = Math.min(a(var32, var35, var34, true), a(var32, var36, var37, false));
                           if (var33 > 0.01F) {
                              var16.a(var0, var32, var17, var32 + 1, var17 + 1, Math.round(var38 * var33) << 24 | var14);
                           }
                        }

                        for (int var42 = Math.max(var41, var31); var42 < (int)Math.ceil(var37); var42++) {
                           float var43 = Math.min(a(var42, var36, var37, false), a(var42, var35, var34, true));
                           if (var43 > 0.01F) {
                              var16.a(var0, var42, var17, var42 + 1, var17 + 1, Math.round(var38 * var43) << 24 | var14);
                           }
                        }
                     }
                  }
               }
            }

            var16.b(var0);
            var15.popMatrix();
         }
      }
   }

   private static float a(int var0, float var1, float var2, boolean var3) {
      float var4 = var2 - var1;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         float var7 = var0 + (var6 + 0.5F) / 4.0F;
         float var8 = var4 < 0.01F ? (var7 >= var1 ? 1.0F : 0.0F) : Math.max(0.0F, Math.min(1.0F, (var7 - var1) / var4));
         var5 += var3 ? var8 : 1.0F - var8;
      }

      return var5 / 4.0F;
   }

   public static void a(GuiGraphicsExtractor var0, int var1, float... var2) {
      for (int var3 = 2; var3 + 3 < var2.length; var3 += 2) {
         c(var0, var2[0], var2[1], var2[var3], var2[var3 + 1], var2[var3 + 2], var2[var3 + 3], var1);
      }
   }

   public static int a(String var0) {
      return f_d.font.width(var0);
   }

   public static void a(GuiGraphicsExtractor var0, String var1, float var2, float var3, int var4) {
      var0.text(f_d.font, var1, Math.round(var2), Math.round(var3), var4, true);
   }

   public static void a(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, int var5) {
      Matrix3x2fStack var6 = var0.pose();
      var6.pushMatrix();
      var6.translate(var2, var3);
      var6.scale(var4, var4);
      var0.text(f_d.font, var1, 0, 0, var5, true);
      var6.popMatrix();
   }

   public static void b(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, int var5) {
      if (var5 >>> 24 >= 4) {
         Matrix3x2fStack var6 = var0.pose();
         var6.pushMatrix();
         var6.translate(var2, var3);
         var6.scale(var4, var4);
         var0.text(f_d.font, var1, 0, 0, var5, false);
         var6.popMatrix();
      }
   }

   public static void c(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, int var5) {
      a(var0, var1, var2 - a(var1) * var4 / 2.0F, var3, var4, var5);
   }

   public static int b() {
      int var0 = com.duelsenjoyer.client.theme.ThemeManager.f_d;
      int var1 = com.duelsenjoyer.client.theme.ThemeManager.f_b;
      if (var0 != f_s || var1 != f_t) {
         f_s = var0;
         f_t = var1;
         int var2 = a(var0 | 0xFF000000, -16777216, 0.18F);
         f_u = a(var2, var1 | 0xFF000000, 0.035F) | 0xFF000000;
      }

      return f_u;
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      if (!(var7 <= 0.01F)) {
         a(var0, var1, var2, var3, var4, 6.0F, 0.32F * var7);
         a(var0, var1, var2, var3, var4, var5, a(b(), 0.8F * var7));
         a(var0, var1, var2, var3, var4, var5, 1.0F / a(), a(var6 == 0 ? -1 : a(var6, -1, 0.2F), (var6 == 0 ? 0.07F : 0.26F) * var7));
      }
   }

   public static float[] a(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, int var5, int var6, float var7) {
      float var8 = 2.0F * var4;
      float var9 = 5.0F * var4;
      float var10 = a(var1) * var4 + var9 * 2.0F + var8 * 2.0F + 3.5F * var4;
      float var11 = 12.0F * var4;
      float var12 = var2 - var10 / 2.0F;
      float var13 = var3 - var11 / 2.0F;
      float var14 = var2 + var10 / 2.0F;
      float var15 = var3 + var11 / 2.0F;
      b(var0, var12, var13, var14, var15, var11 / 2.0F, var6, var7);
      float var16 = var12 + var9 + var8;
      float var17 = var3;
      b(var0, var16, var17, var8 * 3.2F, a(var6, 0.45F * var7));
      a(var0, var16, var17, var8, a(a(var6, -1, 0.15F), var7));
      b(var0, var1, var16 + var8 + 3.5F * var4, var3 - 3.5F * var4, var4, a(var5, var7));
      return new float[]{var12, var13, var14, var15};
   }

   public static float a(String var0, float var1) {
      return a(var0) * var1 + 10.0F * var1 + 4.0F * var1 + 3.5F * var1;
   }

   public static void c(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      float var8 = var4 - var2;
      a(var0, var1, var2, var3, var4, var8 / 2.0F, a(-1, 0.08F * var7));
      var5 = Math.max(0.0F, Math.min(1.0F, var5));
      if (var5 > 0.001F) {
         float var9 = var1 + Math.max(var8, (var3 - var1) * var5);
         a(var0, var1, var2, var9, var4, var8 / 2.0F, a(var6, var7));
         b(var0, var9 - var8 / 2.0F, (var2 + var4) / 2.0F, var8 * 2.4F, a(var6, 0.35F * var7));
      }
   }

   public static float a(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static float b(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   public static float c(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   public static int a(int var0, float var1) {
      int var2 = Math.round(Math.max(0.0F, Math.min(1.0F, var1)) * 255.0F);
      return var2 << 24 | var0 & 16777215;
   }

   public static int b(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   public static int a(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = var0 >>> 24;
      int var4 = var0 >> 16 & 0xFF;
      int var5 = var0 >> 8 & 0xFF;
      int var6 = var0 & 0xFF;
      int var7 = var1 >>> 24;
      int var8 = var1 >> 16 & 0xFF;
      int var9 = var1 >> 8 & 0xFF;
      int var10 = var1 & 0xFF;
      return Math.round(var3 + (var7 - var3) * var2) << 24
         | Math.round(var4 + (var8 - var4) * var2) << 16
         | Math.round(var5 + (var9 - var5) * var2) << 8
         | Math.round(var6 + (var10 - var6) * var2);
   }

   public static int d(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 < 0.5F ? a(-45730, -11699, var0 * 2.0F) : a(-11699, -11665528, (var0 - 0.5F) * 2.0F);
   }

   public static float a(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 * var3));
   }

   private static final class I_a extends DynamicTexture {
      I_a(String var1, NativeImage var2) {
         super(() -> "duelsenjoyer r2d " + var1, var2);

         try {
            this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
         } catch (Throwable var4) {
         }
      }
   }
}
