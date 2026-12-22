package com.duelsenjoyer.client.util.discord;

import com.duelsenjoyer.client.util.Render2DUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class DiscordI {
   private DiscordI() {
   }

   private static float a(float var0) {
      return Math.max(0.6F, var0 * 0.085F);
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4, float var5, int var6) {
      float var7 = a(var3);
      float var8 = var3 * 0.15F;
      Render2DUtil.a(var0, var1 - var8, var2 - var3 * 0.42F, var1 + var8, var2 + var3 * 0.1F, var8, var7, var4);
      Render2DUtil.b(var0, var1, var2 - var3 * 0.06F, var3 * 0.29F, 0.0F, 3.1415927F, var7, var4);
      Render2DUtil.b(var0, var1, var2 + var3 * 0.23F, var1, var2 + var3 * 0.4F, var7, var4);
      Render2DUtil.b(var0, var1 - var3 * 0.15F, var2 + var3 * 0.4F, var1 + var3 * 0.15F, var2 + var3 * 0.4F, var7, var4);
      a(var0, var1, var2, var3, var5, var6);
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4, float var5, int var6) {
      float var7 = a(var3);
      Render2DUtil.b(var0, var1, var2 + var3 * 0.06F, var3 * 0.35F, 3.1415927F, 3.1415927F, var7, var4);
      Render2DUtil.b(var0, var1 - var3 * 0.35F, var2 + var3 * 0.06F, var1 - var3 * 0.35F, var2 + var3 * 0.18F, var7, var4);
      Render2DUtil.b(var0, var1 + var3 * 0.35F, var2 + var3 * 0.06F, var1 + var3 * 0.35F, var2 + var3 * 0.18F, var7, var4);
      float var8 = var3 * 0.07F;
      Render2DUtil.a(var0, var1 - var3 * 0.44F, var2 + var3 * 0.05F, var1 - var3 * 0.22F, var2 + var3 * 0.4F, var8, var4);
      Render2DUtil.a(var0, var1 + var3 * 0.22F, var2 + var3 * 0.05F, var1 + var3 * 0.44F, var2 + var3 * 0.4F, var8, var4);
      a(var0, var1, var2, var3, var5, var6);
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4) {
      float var5 = a(var3);
      Render2DUtil.b(var0, var1, var2 + var3 * 0.02F, var3 * 0.34F, 3.1415927F, 3.1415927F, var5, var4);
      float var6 = var3 * 0.07F;
      Render2DUtil.a(var0, var1 - var3 * 0.44F, var2 + var3 * 0.0F, var1 - var3 * 0.22F, var2 + var3 * 0.33F, var6, var4);
      Render2DUtil.a(var0, var1 + var3 * 0.22F, var2 + var3 * 0.0F, var1 + var3 * 0.44F, var2 + var3 * 0.33F, var6, var4);
      Render2DUtil.b(var0, var1 + var3 * 0.05F, var2 + var3 * 0.22F, var3 * 0.25F, 0.15F, 1.2F, var5, var4);
      Render2DUtil.a(var0, var1 - var3 * 0.06F, var2 + var3 * 0.46F, var3 * 0.07F, var4);
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4, float var5) {
      float var6 = a(var3);
      float var7 = var1 - var3 * 0.38F;
      Render2DUtil.a(var0, var7, var2 - var3 * 0.12F, var7 + var3 * 0.16F, var2 + var3 * 0.12F, var3 * 0.03F, var4);
      Render2DUtil.a(
         var0,
         var4,
         var7 + var3 * 0.14F,
         var2 - var3 * 0.12F,
         var7 + var3 * 0.38F,
         var2 - var3 * 0.32F,
         var7 + var3 * 0.38F,
         var2 + var3 * 0.32F,
         var7 + var3 * 0.14F,
         var2 + var3 * 0.12F
      );
      if (var5 > 0.05F) {
         Render2DUtil.b(var0, var1 + var3 * 0.02F, var2, var3 * 0.16F, -0.9F, 1.8F, var6, Render2DUtil.b(var4, Math.min(1.0F, var5 * 2.0F)));
      }

      if (var5 > 0.5F) {
         Render2DUtil.b(var0, var1 + var3 * 0.02F, var2, var3 * 0.32F, -0.9F, 1.8F, var6, Render2DUtil.b(var4, Math.min(1.0F, (var5 - 0.5F) * 2.0F)));
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4, int var5, int var6) {
      float var7 = var3 * 0.22F;
      float var8 = var3 * 0.12F;

      for (int var9 = 0; var9 < 4; var9++) {
         float var10 = var3 * (0.35F + 0.65F * var9 / 3.0F);
         float var11 = var1 + var9 * (var7 + var8);
         Render2DUtil.a(var0, var11, var2 + var3 - var10, var11 + var7, var2 + var3, var7 * 0.4F, var9 < var4 ? var5 : var6);
      }
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5) {
      if (!(var4 <= 0.01F)) {
         float var6 = var1 - var3 * 0.4F;
         float var7 = var2 - var3 * 0.4F;
         float var8 = var6 + var3 * 0.8F * var4;
         float var9 = var7 + var3 * 0.8F * var4;
         Render2DUtil.b(var0, var6, var7, var8, var9, a(var3) * 1.25F, var5);
      }
   }
}
