package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.HandAnimations;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class HandBobMixin {
   @WrapOperation(
      method = "renderItemInHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;bobView(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"
      )
   )
   private void duelsenjoyer$noHandBob(GameRenderer var1, CameraRenderState var2, PoseStack var3, Operation<Void> var4) {
      boolean var5 = false;

      try {
         var5 = HandAnimations.v();
      } catch (Throwable var7) {
         ErrorLogUtil.a("HandAnimations.noBob", var7);
      }

      if (!var5) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }
}
