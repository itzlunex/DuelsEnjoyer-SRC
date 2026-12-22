package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.streamproof.StreamProofB;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GuiRenderer.class)
public abstract class StreamProofGuiRendererMixin {
   @WrapOperation(
      method = "draw()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;")
   )
   private RenderTarget duelsenjoyer$streamProofTarget(GameRenderer var1, Operation<RenderTarget> var2) {
      return StreamProofB.a((RenderTarget)var2.call(new Object[]{var1}));
   }

   @WrapOperation(method = "draw()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;processBlurEffect()V"))
   private void duelsenjoyer$streamProofBlur(GameRenderer var1, Operation<Void> var2) {
      if (!StreamProofB.c()) {
         var2.call(new Object[]{var1});
      }
   }
}
