package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.streamproof.StreamProofB;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.CubeMap;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CubeMap.class)
public abstract class StreamProofCubeMapMixin {
   @WrapOperation(
      method = "render(FF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;")
   )
   private RenderTarget duelsenjoyer$streamProofPanorama(GameRenderer var1, Operation<RenderTarget> var2) {
      return StreamProofB.a((RenderTarget)var2.call(new Object[]{var1}));
   }
}
