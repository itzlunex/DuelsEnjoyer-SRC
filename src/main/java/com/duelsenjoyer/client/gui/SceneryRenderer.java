package com.duelsenjoyer.client.gui;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;

final class SceneryRenderer {
   private static final float f_a = 3.0F;
   private static final int f_b = 20;
   private static final List<SceneryRenderer.I_a> f_c = new ArrayList<>();
   private static SceneryRenderer.I_a f_d;
   private static long f_e;
   private static ExecutorService f_f;
   private static SceneryRenderer.I_a f_g;
   private static float f_h;
   private static float f_i;
   private static float f_j;
   private static float f_k;
   private static int f_l;
   private static long f_m;

   private SceneryRenderer() {
   }

   static SceneryRenderer.I_a a(
      GuiGraphicsExtractor var0,
      com.duelsenjoyer.client.theme.ThemeManager.I_e var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      if (var1 != null && var1 != com.duelsenjoyer.client.theme.ThemeManager.I_e.None && !(var9 <= 0.004F)) {
         f_e++;
         float var11 = var6 - var4;
         float var12 = var7 - var5;
         int var13 = Math.round(var11);
         int var14 = Math.round(var12);
         float var15 = Math.min(var10, 1000.0F / Math.max(1.0F, var11));
         int var16 = Math.max(16, Math.round(var11 * var15));
         int var17 = Math.max(16, Math.round(var12 * var15));
         int var18 = Math.round(var8 * 2.0F);
         var2 &= 16777215;
         var3 &= 16777215;
         String var19 = var1.name();
         SceneryRenderer.I_a var20 = f_d;
         if (var20 != null && (var20.f_o != null || var20.f_p)) {
            f_d = null;
            if (var20.f_o != null) {
               a(var20);
            }
         }

         SceneryRenderer.I_a var21 = null;
         SceneryRenderer.I_a var22 = null;

         for (int var23 = 0; var23 < f_c.size(); var23++) {
            SceneryRenderer.I_a var24 = f_c.get(var23);
            if (var24.a(var19, var16, var17)) {
               if (var24.f_g == var2 && var24.f_h == var3 && var24.f_f == var18) {
                  var21 = var24;
                  break;
               }

               if (var22 == null || var24.f_k > var22.f_k) {
                  var22 = var24;
               }
            }
         }

         if (var21 == null && f_d == null) {
            SceneryRenderer.I_a var29 = new SceneryRenderer.I_a();
            var29.f_a = var19;
            var29.f_b = var16;
            var29.f_c = var17;
            var29.f_d = var13;
            var29.f_e = var14;
            var29.f_f = var18;
            var29.f_g = var2;
            var29.f_h = var3;
            var29.f_m = var22 == null;
            f_d = var29;
            float var31 = var8;
            a().execute(() -> {
               try {
                  var29.f_o = GuiBackgroundEffects.a(var29.f_a, var29.f_b, var29.f_c, var29.f_d, var29.f_e, var31, var29.f_g, var29.f_h);
               } catch (Throwable var3x) {
                  var29.f_p = true;
               }
            });
         }

         SceneryRenderer.I_a var30 = var21 != null ? var21 : var22;
         if (var30 != null && var30.f_i != null) {
            var30.f_l = f_e;
            float var32 = var30.f_m ? Math.min(1.0F, (float)(System.nanoTime() - var30.f_k) / 4.5E8F) : 1.0F;
            int var25 = Math.round(Math.max(0.0F, Math.min(1.0F, var9 * var32 * 0.42F)) * 255.0F);
            if (var10 >= 1.0F) {
               f_g = var30;
               f_h = var4;
               f_i = var5;
               f_j = var11;
               f_k = var12;
               f_l = var25;
               f_m = f_e;
            }

            if (var25 > 0) {
               Matrix3x2fStack var26 = var0.pose();
               var26.pushMatrix();
               var26.translate(var4, var5);
               var26.scale(var11 / var30.f_b, var12 / var30.f_c);
               var0.blit(
                  RenderPipelines.GUI_TEXTURED,
                  var30.f_i,
                  0,
                  0,
                  0.0F,
                  0.0F,
                  var30.f_b,
                  var30.f_c,
                  var30.f_b,
                  var30.f_c,
                  var30.f_b,
                  var30.f_c,
                  var25 << 24 | 16777215
               );
               var26.popMatrix();
            }

            return var30;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5) {
      SceneryRenderer.I_a var6 = f_g;
      if (var6 != null && var6.f_i != null && f_m == f_e && f_l > 0 && !(var5 <= 0.004F)) {
         float var7 = var6.f_b / f_j;
         float var8 = var6.f_c / f_k;
         int var9 = Math.max(0, Math.round((var1 - f_h) * var7));
         int var10 = Math.min(var6.f_b, Math.round((var3 - f_h) * var7));
         int var11 = Math.max(0, Math.round((var2 - f_i) * var8));
         int var12 = Math.min(var6.f_c, Math.round((var4 - f_i) * var8));
         int var13 = Math.round(f_l * Math.min(1.0F, var5));
         if (var10 > var9 && var12 > var11 && var13 > 0) {
            Matrix3x2fStack var14 = var0.pose();
            var14.pushMatrix();
            var14.translate(f_h, f_i);
            var14.scale(1.0F / var7, 1.0F / var8);
            var0.blit(
               RenderPipelines.GUI_TEXTURED,
               var6.f_i,
               var9,
               var11,
               var9,
               var11,
               var10 - var9,
               var12 - var11,
               var10 - var9,
               var12 - var11,
               var6.f_b,
               var6.f_c,
               var13 << 24 | 16777215
            );
            var14.popMatrix();
         }
      }
   }

   private static void a(SceneryRenderer.I_a var0) {
      GuiBackgroundEffects.I_b var1 = var0.f_o;
      var0.f_o = null;
      SceneryRenderer.I_a var2 = null;

      for (int var3 = 0; var3 < f_c.size(); var3++) {
         SceneryRenderer.I_a var4 = f_c.get(var3);
         if (var4.a(var0.f_a, var0.f_b, var0.f_c) && var4.f_f == var0.f_f && (var4.f_g != var0.f_g || var4.f_h != var0.f_h)) {
            var2 = var4;
            break;
         }
      }

      if (var2 == null && f_c.size() >= 20) {
         for (int var8 = 0; var8 < f_c.size(); var8++) {
            if (var2 == null || f_c.get(var8).f_l < var2.f_l) {
               var2 = f_c.get(var8);
            }
         }
      }

      if (var2 != null) {
         f_c.remove(var2);
         var0.f_j = var2.f_j;
      } else {
         boolean[] var9 = new boolean[21];

         for (int var11 = 0; var11 < f_c.size(); var11++) {
            var9[f_c.get(var11).f_j] = true;
         }

         int var12 = 0;

         while (var12 < 20 && var9[var12]) {
            var12++;
         }

         var0.f_j = var12;
      }

      NativeImage var10 = new NativeImage(var1.f_b, var1.f_c, false);

      for (int var13 = 0; var13 < var1.f_c; var13++) {
         for (int var5 = 0; var5 < var1.f_b; var5++) {
            int var6 = var1.f_a[var13 * var1.f_b + var5];
            int var7 = Math.min(255, Math.round((var6 >>> 24) * 3.0F));
            var10.setPixel(var5, var13, var7 << 24 | var6 & 16777215);
         }
      }

      var1.f_a = null;
      var0.f_n = var1;
      var0.f_i = ClickGuiScreen.a("scenery_" + var0.f_j, var10);
      var0.f_k = System.nanoTime();
      f_c.add(var0);
   }

   private static ExecutorService a() {
      if (f_f == null) {
         f_f = Executors.newSingleThreadExecutor(var0 -> {
            Thread var1 = new Thread(var0, "DuelsEnjoyer scenery");
            var1.setDaemon(true);
            var1.setPriority(1);
            return var1;
         });
      }

      return f_f;
   }

   static final class I_a {
      String f_a;
      int f_b;
      int f_c;
      int f_d;
      int f_e;
      int f_f;
      int f_g;
      int f_h;
      Identifier f_i;
      int f_j;
      long f_k;
      long f_l;
      boolean f_m;
      GuiBackgroundEffects.I_b f_n;
      volatile GuiBackgroundEffects.I_b f_o;
      volatile boolean f_p;

      boolean a(String var1, int var2, int var3) {
         return this.f_a.equals(var1) && this.f_b == var2 && this.f_c == var3;
      }
   }
}
