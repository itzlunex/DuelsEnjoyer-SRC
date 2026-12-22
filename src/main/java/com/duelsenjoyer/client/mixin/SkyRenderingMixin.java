package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.SkyPainter;
import com.duelsenjoyer.client.module.render.Spotify;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.world.level.MoonPhase;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import org.joml.Vector3fc;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRenderer.class)
public abstract class SkyRenderingMixin {
   @Shadow
   @Final
   private RenderTarget renderTarget;

   @Shadow
   private void renderSkyDisc(RenderPass var1, Vector3fc var2) {
   }

   @Shadow
   private void renderSunriseAndSunset(RenderPass var1, PoseStack var2, float var3, Vector4fc var4) {
   }

   @Shadow
   private void renderSunMoonAndStars(RenderPass var1, PoseStack var2, float var3, float var4, float var5, MoonPhase var6, float var7, float var8) {
   }

   @Shadow
   private void renderDarkDisc(RenderPass var1) {
   }

   @Inject(method = "renderSun", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$sun(CallbackInfo var1) {
      if (SkyPainter.a()) {
         var1.cancel();
      }
   }

   @Inject(method = "renderMoon", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$moon(CallbackInfo var1) {
      if (SkyPainter.b()) {
         var1.cancel();
      }
   }

   @Inject(method = "renderStars", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$stars(CallbackInfo var1) {
      if (SkyPainter.c()) {
         var1.cancel();
      }
   }

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$render(GpuBufferSlice var1, SkyRenderState var2, CallbackInfo var3) {
      if (var2.skybox != Skybox.END) {
         var3.cancel();
         RenderSystem.setShaderFog(var1);
         PoseStack var4 = new PoseStack();
         RenderPass var5 = this.duelsenjoyer$pass("Sky");

         try {
            RenderSystem.bindDefaultUniforms(var5);
            this.renderSkyDisc(var5, var2.skyColor);
            this.renderSunriseAndSunset(var5, var4, var2.sunAngle, var2.sunriseAndSunsetColor);
         } catch (Throwable var16) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var10) {
                  var16.addSuppressed(var10);
               }
            }

            throw var16;
         }

         if (var5 != null) {
            var5.close();
         }

         try {
            SkyPainter.a(var2.rainBrightness, var2.starBrightness);
         } catch (Throwable var13) {
            ErrorLogUtil.a("SkyPainter.renderSkyBack", var13);
         }

         RenderSystem.setShaderFog(var1);
         var5 = this.duelsenjoyer$pass("Sky celestials");

         try {
            RenderSystem.bindDefaultUniforms(var5);
            this.renderSunMoonAndStars(var5, var4, var2.sunAngle, var2.moonAngle, var2.starAngle, var2.moonPhase, var2.rainBrightness, var2.starBrightness);
         } catch (Throwable var15) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var9) {
                  var15.addSuppressed(var9);
               }
            }

            throw var15;
         }

         if (var5 != null) {
            var5.close();
         }

         try {
            SkyPainter.d();
         } catch (Throwable var12) {
            ErrorLogUtil.a("SkyPainter.renderSkyFront", var12);
         }

         try {
            Spotify.a();
         } catch (Throwable var11) {
            ErrorLogUtil.a("Spotify.renderSky", var11);
         }

         if (var2.shouldRenderDarkDisc) {
            RenderSystem.setShaderFog(var1);
            var5 = this.duelsenjoyer$pass("Sky dark disc");

            try {
               RenderSystem.bindDefaultUniforms(var5);
               this.renderDarkDisc(var5);
            } catch (Throwable var14) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var8) {
                     var14.addSuppressed(var8);
                  }
               }

               throw var14;
            }

            if (var5 != null) {
               var5.close();
            }
         }
      }
   }

   private RenderPass duelsenjoyer$pass(String var1) {
      return RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(
            () -> var1, this.renderTarget.getColorTextureView(), Optional.empty(), this.renderTarget.getDepthTextureView(), OptionalDouble.empty()
         );
   }
}
