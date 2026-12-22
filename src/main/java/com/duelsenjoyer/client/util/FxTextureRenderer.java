package com.duelsenjoyer.client.util;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class FxTextureRenderer {
   public static final int f_a = 0;
   public static final int f_b = 1;
   private static final Map<String, RenderType> f_c = new HashMap<>();
   private static final RenderPipeline[] f_d = new RenderPipeline[4];
   private static int f_e;
   private static boolean f_f;
   private static int f_g;
   private static float[] f_h = new float[20480];
   private static int[] f_i = new int[4096];

   private FxTextureRenderer() {
   }

   private static RenderPipeline a(int var0, boolean var1) {
      int var2 = var0 + (var1 ? 2 : 0);
      if (f_d[var2] == null) {
         try {
            java.lang.reflect.Field fSnippet = RenderPipelines.class.getDeclaredField("GUI_TEXTURED_SNIPPET");
            fSnippet.setAccessible(true);
            Snippet snippet = (Snippet)fSnippet.get(null);
            Builder var3 = RenderPipeline.builder(new Snippet[]{snippet})
               .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/fx_tex_" + (var0 == 1 ? "add" : "blend") + (var1 ? "_depth" : "")))
               .withColorTargetState(new ColorTargetState(var0 == 1 ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT))
               .withCull(false);
            var3 = var1 ? var3.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)) : var3.withDepthStencilState(Optional.empty());
            f_d[var2] = var3.build();
         } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
         }
      }

      return f_d[var2];
   }

   private static RenderType b(Identifier var0, int var1, boolean var2) {
      String var3 = var0 + "|" + var1 + "|" + var2;
      RenderType var4 = f_c.get(var3);
      if (var4 == null) {
         try {
            java.lang.reflect.Method mCreate = RenderType.class.getDeclaredMethod("create", String.class, RenderSetup.class);
            mCreate.setAccessible(true);
            var4 = (RenderType)mCreate.invoke(
               null,
               "duelsenjoyer_fx_tex_" + f_c.size(),
               RenderSetup.builder(a(var1, var2)).withTexture("Sampler0", var0).sortOnUpload().createRenderSetup()
            );
            f_c.put(var3, var4);
         } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
         }
      }

      return var4;
   }

   public static void a() {
      f_f = true;
      f_e = 0;
      f_g = 0;
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, int var5) {
      if (f_g == f_i.length) {
         f_i = Arrays.copyOf(f_i, f_g * 2);
         f_h = Arrays.copyOf(f_h, f_g * 10);
      }

      int var6 = f_g * 5;
      f_h[var6] = var0;
      f_h[var6 + 1] = var1;
      f_h[var6 + 2] = var2;
      f_h[var6 + 3] = var3;
      f_h[var6 + 4] = var4;
      f_i[f_g++] = var5;
   }

   public static void a(Identifier var0, int var1, boolean var2) {
      if (f_f) {
         f_f = false;
         if (f_e != 0 && var0 != null && f_g != 0) {
            VertexConsumer var3 = ImmediateRenderUtil.a(b(var0, var1, var2));

            for (int var4 = 0; var4 < f_g; var4++) {
               int var5 = var4 * 5;
               var3.addVertex(f_h[var5], f_h[var5 + 1], f_h[var5 + 2]).setUv(f_h[var5 + 3], f_h[var5 + 4]).setColor(f_i[var4]);
            }

            f_g = 0;
            ImmediateRenderUtil.a();
         }
      }
   }

   public static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      int var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      int var17,
      float var18,
      float var19,
      float var20,
      float var21,
      float var22,
      int var23
   ) {
      if (f_f) {
         a(var0, var1, var2, var3, var4, var5);
         a(var6, var7, var8, var9, var10, var11);
         a(var12, var13, var14, var15, var16, var17);
         a(var18, var19, var20, var21, var22, var23);
         f_e++;
      }
   }

   public static void a(
      float var0,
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
      float var12,
      float var13,
      float var14,
      int var15
   ) {
      if (f_f) {
         float var16 = var3 * var9;
         float var17 = var4 * var9;
         float var18 = var5 * var9;
         float var19 = var6 * var10;
         float var20 = var7 * var10;
         float var21 = var8 * var10;
         a(var0 - var16 + var19, var1 - var17 + var20, var2 - var18 + var21, var11, var12, var15);
         a(var0 - var16 - var19, var1 - var17 - var20, var2 - var18 - var21, var11, var14, var15);
         a(var0 + var16 - var19, var1 + var17 - var20, var2 + var18 - var21, var13, var14, var15);
         a(var0 + var16 + var19, var1 + var17 + var20, var2 + var18 + var21, var13, var12, var15);
         f_e++;
      }
   }

   public static Identifier a(String var0, NativeImage var1, boolean var2) {
      Identifier var3 = Identifier.fromNamespaceAndPath("duelsenjoyer", var0);
      Minecraft.getInstance().getTextureManager().register(var3, new FxTextureRenderer.I_b(var0, var1, var2));
      return var3;
   }

   public static Identifier a(String var0, NativeImage[] var1, boolean var2) {
      Identifier var3 = Identifier.fromNamespaceAndPath("duelsenjoyer", var0);

      Object var4;
      try {
         var4 = new FxTextureRenderer.I_a(var0, var1, var2);
      } catch (Throwable var7) {
         ErrorLogUtil.a("FxDraw.uploadMips", var7);

         for (int var6 = 1; var6 < var1.length; var6++) {
            var1[var6].close();
         }

         var4 = new FxTextureRenderer.I_b(var0, var1[0], var2);
      }

      Minecraft.getInstance().getTextureManager().register(var3, (AbstractTexture)var4);
      return var3;
   }

   public static void a(NativeImage[] var0) {
      if (var0 != null) {
         for (NativeImage var4 : var0) {
            if (var4 != null) {
               var4.close();
            }
         }
      }
   }

   public static NativeImage a(int[] var0, int var1, int var2) {
      NativeImage var3 = new NativeImage(var1, var2, false);

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = var4 * var1;

         for (int var6 = 0; var6 < var1; var6++) {
            var3.setPixel(var6, var4, var0[var5 + var6]);
         }
      }

      return var3;
   }

   public static NativeImage[] a(int[] var0, int var1, int var2, int var3) {
      int var4 = 1;
      int var5 = var1;

      for (int var6 = var2; var4 < var3 && var5 % 2 == 0 && var6 % 2 == 0; var6 /= 2) {
         var4++;
         var5 /= 2;
      }

      NativeImage[] var30 = new NativeImage[var4];
      var30[0] = a(var0, var1, var2);
      int[] var31 = var0;
      int var7 = var1;
      int var8 = var2;

      for (int var9 = 1; var9 < var4; var9++) {
         int var10 = var7 / 2;
         int var11 = var8 / 2;
         int[] var12 = new int[var10 * var11];

         for (int var13 = 0; var13 < var11; var13++) {
            int var14 = var13 * 2 * var7;
            int var15 = var14 + var7;

            for (int var16 = 0; var16 < var10; var16++) {
               int var17 = var31[var14 + var16 * 2];
               int var18 = var31[var14 + var16 * 2 + 1];
               int var19 = var31[var15 + var16 * 2];
               int var20 = var31[var15 + var16 * 2 + 1];
               int var21 = var17 >>> 24;
               int var22 = var18 >>> 24;
               int var23 = var19 >>> 24;
               int var24 = var20 >>> 24;
               int var25 = var21 + var22 + var23 + var24;
               int var26;
               int var27;
               int var28;
               if (var25 == 0) {
                  var26 = (var17 >> 16 & 0xFF) + (var18 >> 16 & 0xFF) + (var19 >> 16 & 0xFF) + (var20 >> 16 & 0xFF) + 2 >> 2;
                  var27 = (var17 >> 8 & 0xFF) + (var18 >> 8 & 0xFF) + (var19 >> 8 & 0xFF) + (var20 >> 8 & 0xFF) + 2 >> 2;
                  var28 = (var17 & 0xFF) + (var18 & 0xFF) + (var19 & 0xFF) + (var20 & 0xFF) + 2 >> 2;
               } else {
                  int var29 = var25 >> 1;
                  var26 = ((var17 >> 16 & 0xFF) * var21 + (var18 >> 16 & 0xFF) * var22 + (var19 >> 16 & 0xFF) * var23 + (var20 >> 16 & 0xFF) * var24 + var29)
                     / var25;
                  var27 = ((var17 >> 8 & 0xFF) * var21 + (var18 >> 8 & 0xFF) * var22 + (var19 >> 8 & 0xFF) * var23 + (var20 >> 8 & 0xFF) * var24 + var29)
                     / var25;
                  var28 = ((var17 & 0xFF) * var21 + (var18 & 0xFF) * var22 + (var19 & 0xFF) * var23 + (var20 & 0xFF) * var24 + var29) / var25;
               }

               var12[var13 * var10 + var16] = var25 + 2 >> 2 << 24 | var26 << 16 | var27 << 8 | var28;
            }
         }

         var30[var9] = a(var12, var10, var11);
         var31 = var12;
         var7 = var10;
         var8 = var11;
      }

      return var30;
   }

   public static int a(int var0, float var1) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, var1)) * 255.0F) << 24 | var0 & 16777215;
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

   public static float a(int var0) {
      var0 = var0 << 13 ^ var0;
      var0 = var0 * (var0 * var0 * 15731 + 789221) + 1376312589;
      return (var0 & 2147483647) / 2.1474836E9F;
   }

   private static final class I_a extends AbstractTexture {
      I_a(String var1, NativeImage[] var2, boolean var3) {
         GpuDevice var4 = RenderSystem.getDevice();
         NativeImage var5 = var2[0];
         this.texture = var4.createTexture(() -> "duelsenjoyer " + var1, 5, GpuFormat.RGBA8_UNORM, var5.getWidth(), var5.getHeight(), 1, var2.length);
         this.textureView = var4.createTextureView(this.texture);
         this.sampler = RenderSystem.getSamplerCache()
            .getSampler(var3 ? AddressMode.REPEAT : AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, true);
         CommandEncoder var6 = var4.createCommandEncoder();

         for (int var7 = 0; var7 < var2.length; var7++) {
            NativeImage var8 = var2[var7];
            var6.writeToTexture(this.texture, var8, var7, 0, 0, 0);
         }

         FxTextureRenderer.a(var2);
      }
   }

   private static final class I_b extends DynamicTexture {
      I_b(String var1, NativeImage var2, boolean var3) {
         super(() -> "duelsenjoyer " + var1, var2);

         try {
            this.sampler = RenderSystem.getSamplerCache()
               .getSampler(var3 ? AddressMode.REPEAT : AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
         } catch (Throwable var5) {
         }
      }
   }
}
