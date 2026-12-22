package com.duelsenjoyer.client.util.sound;

import com.duelsenjoyer.client.module.render.ShaderHands;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice.MappedView;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MappableRingBuffer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import org.joml.Vector4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SoundA {
   private static final Logger f_b = LoggerFactory.getLogger("DuelsEnjoyer");
   private static RenderPipeline f_c;
   private static RenderPipeline f_d;
   private static TextureTarget f_e;
   private static TextureTarget f_f;
   private static TextureTarget f_g;
   private static MappableRingBuffer f_h;
   private static MappableRingBuffer f_i;
   private static MappableRingBuffer f_j;
   private static boolean f_k;
   private static boolean f_l;
   private static SubmitNodeStorage f_m;
   private static boolean f_n;
   public static InteractionHand f_a = InteractionHand.MAIN_HAND;
   private static final int f_o = 112;
   private static final int f_p = 16;

   private SoundA() {
   }

   private static void d() {
      if (f_d == null) {
         f_c = RenderPipeline.builder(new Snippet[0])
            .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/shader_hands_blur"))
            .withVertexShader("core/screenquad")
            .withFragmentShader(Identifier.fromNamespaceAndPath("duelsenjoyer", "core/shader_hands_blur"))
            .withBindGroupLayout(
               BindGroupLayout.builder()
                  .withUniform("InSampler", UniformType.COMBINED_IMAGE_SAMPLER)
                  .withUniform("ShaderHandsBlur", UniformType.UNIFORM_BUFFER)
                  .build()
            )
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(Optional.empty())
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            .build();
         f_d = RenderPipeline.builder(new Snippet[0])
            .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/shader_hands_composite"))
            .withVertexShader("core/screenquad")
            .withFragmentShader(Identifier.fromNamespaceAndPath("duelsenjoyer", "core/shader_hands_composite"))
            .withBindGroupLayout(
               BindGroupLayout.builder()
                  .withUniform("HandSampler", UniformType.COMBINED_IMAGE_SAMPLER)
                  .withUniform("GlowSampler", UniformType.COMBINED_IMAGE_SAMPLER)
                  .withUniform("ShaderHandsConfig", UniformType.UNIFORM_BUFFER)
                  .build()
            )
            .withColorTargetState(
               new ColorTargetState(
                  Optional.of(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ZERO, BlendFactor.ONE)), GpuFormat.RGBA8_UNORM, 7
               )
            )
            .withDepthStencilState(Optional.empty())
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            .build();
      }
   }

   public static void a() {
      f_k = false;
      f_n = false;
      ShaderHands var0 = ShaderHands.a();
      if (var0 != null && !f_l && var0.isActive() && var0.b()) {
         try {
            d();
            if (RenderSystem.getCompiledPipelineNullable(f_c) == null || RenderSystem.getCompiledPipelineNullable(f_d) == null) {
               f_l = true;
               f_b.error("Shader Hands: shaders failed to compile, effect disabled for this session");
               return;
            }

            RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            int var2 = var1.width;
            int var3 = var1.height;
            if (var2 <= 0 || var3 <= 0) {
               return;
            }

            int var4 = Math.max(1, (var2 + 1) / 2);
            int var5 = Math.max(1, (var3 + 1) / 2);
            if (f_e == null) {
               f_e = new TextureTarget("duelsenjoyer shader hands", var2, var3, var1.getColorTexture().getFormat(), var1.getDepthTexture().getFormat());
               f_f = new TextureTarget("duelsenjoyer shader hands blur a", var4, var5, GpuFormat.RGBA8_UNORM, null);
               f_g = new TextureTarget("duelsenjoyer shader hands blur b", var4, var5, GpuFormat.RGBA8_UNORM, null);
               short var6 = 130;
               f_h = new MappableRingBuffer(() -> "duelsenjoyer shader hands blur h", var6, 16);
               f_i = new MappableRingBuffer(() -> "duelsenjoyer shader hands blur v", var6, 16);
               f_j = new MappableRingBuffer(() -> "duelsenjoyer shader hands config", var6, 112);
            } else if (f_e.width != var2 || f_e.height != var3) {
               f_e.resize(var2, var3);
               f_f.resize(var4, var5);
               f_g.resize(var4, var5);
            }

            if (f_m == null) {
               f_m = new SubmitNodeStorage();
            }

            f_k = true;
         } catch (Throwable var7) {
            f_l = true;
            ErrorLogUtil.a("ShaderHands.begin", var7);
         }
      }
   }

   public static SubmitNodeCollector a(InteractionHand var0, SubmitNodeCollector var1) {
      f_a = var0;
      ShaderHands var2 = ShaderHands.a();
      if (f_k && var2 != null && var2.a(var0)) {
         f_n = true;
         return f_m;
      } else {
         return var1;
      }
   }

   public static void b() {
      if (f_k) {
         f_k = false;
         if (f_n) {
            RenderTarget var0 = Minecraft.getInstance().gameRenderer.mainRenderTarget();

            try {
               ShaderHands var1 = ShaderHands.a();
               ShaderHands.I_c var2 = var1.c();
               CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
               PreparedFrame var4 = Minecraft.getInstance().gameRenderer.featureRenderDispatcher().prepareFrame(f_m);

               try {
                  RenderPass var5 = var3.createRenderPass(
                     () -> "duelsenjoyer shader hands",
                     f_e.getColorTextureView(),
                     Optional.of(new Vector4f(0.0F)),
                     f_e.getDepthTextureView(),
                     OptionalDouble.of(0.0)
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var5);
                     FeatureRenderDispatcher.renderAllFeatures(var5, var4);
                  } catch (Throwable var22) {
                     if (var5 != null) {
                        try {
                           var5.close();
                        } catch (Throwable var17) {
                           var22.addSuppressed(var17);
                        }
                     }

                     throw var22;
                  }

                  if (var5 != null) {
                     var5.close();
                  }
               } catch (Throwable var23) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var16) {
                        var23.addSuppressed(var16);
                     }
                  }

                  throw var23;
               }

               if (var4 != null) {
                  var4.close();
               }

               GpuSampler var25 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
               float var26 = Math.max(var2.f_h, var2.f_j * 2.0F + 4.0F);
               float var6 = Math.max(1.0F, Math.min(40.0F, var26 / 2.0F));
               float var7 = Math.max(0.8F, var6 / 2.2F);
               a(var3, f_h, 1.0F / f_f.width, 0.0F, var6, var7);
               RenderPass var8 = var3.createRenderPass(() -> "duelsenjoyer shader hands blur h", f_f.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

               try {
                  var8.setPipeline(RenderSystem.getCompiledPipeline(f_c));
                  RenderSystem.bindDefaultUniforms(var8);
                  var8.setUniform("ShaderHandsBlur", f_h.currentBuffer());
                  var8.setUniform("InSampler", f_e.getColorTextureView(), var25);
                  var8.draw(3, 1, 0, 0);
               } catch (Throwable var21) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var15) {
                        var21.addSuppressed(var15);
                     }
                  }

                  throw var21;
               }

               if (var8 != null) {
                  var8.close();
               }

               f_h.rotate();
               a(var3, f_i, 0.0F, 1.0F / f_g.height, var6, var7);
               var8 = var3.createRenderPass(() -> "duelsenjoyer shader hands blur v", f_g.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

               try {
                  var8.setPipeline(RenderSystem.getCompiledPipeline(f_c));
                  RenderSystem.bindDefaultUniforms(var8);
                  var8.setUniform("ShaderHandsBlur", f_i.currentBuffer());
                  var8.setUniform("InSampler", f_f.getColorTextureView(), var25);
                  var8.draw(3, 1, 0, 0);
               } catch (Throwable var20) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var14) {
                        var20.addSuppressed(var14);
                     }
                  }

                  throw var20;
               }

               if (var8 != null) {
                  var8.close();
               }

               f_i.rotate();
               MappedView var28 = f_j.currentBuffer().map(false, true);

               try {
                  Std140Builder var9 = Std140Builder.intoBuffer(var28.data());
                  var9.putVec4(a(var2.f_a), b(var2.f_a), c(var2.f_a), var2.f_f);
                  var9.putVec4(a(var2.f_b), b(var2.f_b), c(var2.f_b), var2.f_g);
                  var9.putVec4(a(var2.f_c), b(var2.f_c), c(var2.f_c), var2.f_i);
                  var9.putVec4(a(var2.f_d), b(var2.f_d), c(var2.f_d), var2.f_k);
                  var9.putVec4(a(var2.f_e), b(var2.f_e), c(var2.f_e), var2.f_l);
                  var9.putVec4(var2.f_j, var2.f_o, var2.f_m, var2.f_n);
                  var9.putVec4(1.0F / f_e.width, 1.0F / f_e.height, var2.f_p, var2.f_q);
               } catch (Throwable var19) {
                  if (var28 != null) {
                     try {
                        var28.close();
                     } catch (Throwable var13) {
                        var19.addSuppressed(var13);
                     }
                  }

                  throw var19;
               }

               if (var28 != null) {
                  var28.close();
               }

               var8 = var3.createRenderPass(
                  () -> "duelsenjoyer shader hands composite", var0.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty()
               );

               try {
                  var8.setPipeline(RenderSystem.getCompiledPipeline(f_d));
                  RenderSystem.bindDefaultUniforms(var8);
                  var8.setUniform("ShaderHandsConfig", f_j.currentBuffer());
                  var8.setUniform("HandSampler", f_e.getColorTextureView(), var25);
                  var8.setUniform("GlowSampler", f_g.getColorTextureView(), var25);
                  var8.draw(3, 1, 0, 0);
               } catch (Throwable var18) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var12) {
                        var18.addSuppressed(var12);
                     }
                  }

                  throw var18;
               }

               if (var8 != null) {
                  var8.close();
               }

               f_j.rotate();
            } catch (Throwable var24) {
               f_l = true;
               ErrorLogUtil.a("ShaderHands.composite", var24);

               try {
                  f_e.blitAndBlendToTexture(var0.getColorTextureView(), var0.getDepthTextureView());
               } catch (Throwable var11) {
               }
            }
         }
      }
   }

   private static void a(CommandEncoder var0, MappableRingBuffer var1, float var2, float var3, float var4, float var5) {
      MappedView var6 = var1.currentBuffer().map(false, true);

      try {
         Std140Builder.intoBuffer(var6.data()).putVec4(var2, var3, var4, var5);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   public static void c() {
      f_k = false;

      try {
         if (f_e != null) {
            f_e.destroyBuffers();
            f_f.destroyBuffers();
            f_g.destroyBuffers();
            f_h.close();
            f_i.close();
            f_j.close();
         }
      } catch (Throwable var1) {
         ErrorLogUtil.a("ShaderHands.release", var1);
      }

      f_e = null;
      f_f = null;
      f_g = null;
      f_h = null;
      f_i = null;
      f_j = null;
      f_m = null;
   }

   private static float a(int var0) {
      return (var0 >> 16 & 0xFF) / 255.0F;
   }

   private static float b(int var0) {
      return (var0 >> 8 & 0xFF) / 255.0F;
   }

   private static float c(int var0) {
      return (var0 & 0xFF) / 255.0F;
   }
}
