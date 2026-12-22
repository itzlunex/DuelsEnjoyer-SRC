package com.duelsenjoyer.client.util;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.Arrays;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;

public final class QuadBatchRenderer implements GuiElementRenderState {
   private float[] f_a;
   private int[] f_b;
   private int f_c;
   private float f_d = 3.4028235E38F;
   private float f_e = 3.4028235E38F;
   private float f_f = -3.4028235E38F;
   private float f_g = -3.4028235E38F;
   private ScreenRectangle f_h;
   private ScreenRectangle f_i;

   private QuadBatchRenderer(int var1) {
      this.f_a = new float[Math.max(4, var1) * 8];
      this.f_b = new int[Math.max(4, var1) * 4];
   }

   public static QuadBatchRenderer a(GuiGraphicsExtractor var0) {
      return new QuadBatchRenderer(64);
   }

   public static QuadBatchRenderer a(GuiGraphicsExtractor var0, int var1) {
      return new QuadBatchRenderer(var1);
   }

   public QuadBatchRenderer a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      return this.a(var1, var2, var3, var4, var5, var6, var6);
   }

   public QuadBatchRenderer a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var2 > var4) {
         int var8 = var2;
         var2 = var4;
         var4 = var8;
      }

      if (var3 > var5) {
         int var10 = var3;
         var3 = var5;
         var5 = var10;
         var10 = var6;
         var6 = var7;
         var7 = var10;
      }

      if (var2 != var4 && var3 != var5 && (var6 | var7) >>> 24 != 0) {
         if ((this.f_c + 1) * 8 > this.f_a.length) {
            this.f_a = Arrays.copyOf(this.f_a, this.f_a.length * 2);
            this.f_b = Arrays.copyOf(this.f_b, this.f_b.length * 2);
         }

         Matrix3x2fStack var12 = var1.pose();
         int var9 = this.f_c * 8;
         this.a(var12, var9, var2, var3);
         this.a(var12, var9 + 2, var2, var5);
         this.a(var12, var9 + 4, var4, var5);
         this.a(var12, var9 + 6, var4, var3);
         this.f_b[this.f_c * 4] = var6;
         this.f_b[this.f_c * 4 + 1] = var7;
         this.f_b[this.f_c * 4 + 2] = var7;
         this.f_b[this.f_c * 4 + 3] = var6;
         this.f_c++;
         return this;
      } else {
         return this;
      }
   }

   private void a(Matrix3x2fc var1, int var2, float var3, float var4) {
      float var5 = var1.m00() * var3 + var1.m10() * var4 + var1.m20();
      float var6 = var1.m01() * var3 + var1.m11() * var4 + var1.m21();
      this.f_a[var2] = var5;
      this.f_a[var2 + 1] = var6;
      if (var5 < this.f_d) {
         this.f_d = var5;
      }

      if (var5 > this.f_f) {
         this.f_f = var5;
      }

      if (var6 < this.f_e) {
         this.f_e = var6;
      }

      if (var6 > this.f_g) {
         this.f_g = var6;
      }
   }

   public QuadBatchRenderer a(
      GuiGraphicsExtractor var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      int var12,
      int var13
   ) {
      if ((var10 | var11 | var12 | var13) >>> 24 == 0) {
         return this;
      }

      if ((this.f_c + 1) * 8 > this.f_a.length) {
         this.f_a = Arrays.copyOf(this.f_a, this.f_a.length * 2);
         this.f_b = Arrays.copyOf(this.f_b, this.f_b.length * 2);
      }

      Matrix3x2fStack var14 = var1.pose();
      int var15 = this.f_c * 8;
      this.a(var14, var15, var2, var3);
      this.a(var14, var15 + 2, var4, var5);
      this.a(var14, var15 + 4, var6, var7);
      this.a(var14, var15 + 6, var8, var9);
      int var16 = this.f_c * 4;
      float[] var17 = this.f_a;
      float var18 = 0.0F;

      for (int var19 = 0; var19 < 4; var19++) {
         int var20 = var19 + 1 & 3;
         var18 += var17[var15 + var19 * 2] * var17[var15 + var20 * 2 + 1] - var17[var15 + var20 * 2] * var17[var15 + var19 * 2 + 1];
      }

      if (var18 > 0.0F) {
         float var22 = var17[var15 + 2];
         float var23 = var17[var15 + 3];
         var17[var15 + 2] = var17[var15 + 6];
         var17[var15 + 3] = var17[var15 + 7];
         var17[var15 + 6] = var22;
         var17[var15 + 7] = var23;
         int var21 = var11;
         var11 = var13;
         var13 = var21;
      }

      this.f_b[var16] = var10;
      this.f_b[var16 + 1] = var11;
      this.f_b[var16 + 2] = var12;
      this.f_b[var16 + 3] = var13;
      this.f_c++;
      return this;
   }

   public int a() {
      return this.f_c;
   }

   private static java.lang.reflect.Field f_scissorStackField;
   private static java.lang.reflect.Method f_peekMethod;
   private static java.lang.reflect.Field f_guiRenderStateField;
   private static java.lang.reflect.Method f_addGuiElementMethod;

   public void b(GuiGraphicsExtractor var1) {
      if (this.f_c != 0) {
         int var2 = (int)Math.floor(this.f_d);
         int var3 = (int)Math.floor(this.f_e);
         ScreenRectangle var4 = new ScreenRectangle(var2, var3, Math.max(1, (int)Math.ceil(this.f_f) - var2), Math.max(1, (int)Math.ceil(this.f_g) - var3));
         try {
            if (f_scissorStackField == null) {
               f_scissorStackField = GuiGraphicsExtractor.class.getDeclaredField("scissorStack");
               f_scissorStackField.setAccessible(true);
            }
            Object stack = f_scissorStackField.get(var1);
            if (f_peekMethod == null) {
               f_peekMethod = stack.getClass().getDeclaredMethod("peek");
               f_peekMethod.setAccessible(true);
            }
            this.f_h = (ScreenRectangle)f_peekMethod.invoke(stack);
         } catch (ReflectiveOperationException var5) {
            this.f_h = null;
         }
         this.f_i = this.f_h != null ? this.f_h.intersection(var4) : var4;
         if (this.f_i != null) {
            try {
               if (f_guiRenderStateField == null) {
                  f_guiRenderStateField = GuiGraphicsExtractor.class.getDeclaredField("guiRenderState");
                  f_guiRenderStateField.setAccessible(true);
               }
               Object grs = f_guiRenderStateField.get(var1);
               if (f_addGuiElementMethod == null) {
                  f_addGuiElementMethod = grs.getClass().getMethod("addGuiElement", QuadBatchRenderer.class.getInterfaces()[0]);
               }
               f_addGuiElementMethod.invoke(grs, this);
            } catch (ReflectiveOperationException var5) {
               throw new RuntimeException(var5);
            }
         }
      }
   }

   public void buildVertices(VertexConsumer var1) {
      float[] var2 = this.f_a;
      int[] var3 = this.f_b;

      for (int var4 = 0; var4 < this.f_c; var4++) {
         int var5 = var4 * 8;
         int var6 = var4 * 4;
         var1.addVertex(var2[var5], var2[var5 + 1], 0.0F).setColor(var3[var6]);
         var1.addVertex(var2[var5 + 2], var2[var5 + 3], 0.0F).setColor(var3[var6 + 1]);
         var1.addVertex(var2[var5 + 4], var2[var5 + 5], 0.0F).setColor(var3[var6 + 2]);
         var1.addVertex(var2[var5 + 6], var2[var5 + 7], 0.0F).setColor(var3[var6 + 3]);
      }
   }

   public RenderPipeline pipeline() {
      return RenderPipelines.GUI;
   }

   public TextureSetup textureSetup() {
      return TextureSetup.noTexture();
   }

   public ScreenRectangle scissorArea() {
      return this.f_h;
   }

   public ScreenRectangle bounds() {
      return this.f_i;
   }
}
