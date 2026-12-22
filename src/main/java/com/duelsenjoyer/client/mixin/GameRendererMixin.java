package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Optimization;
import com.duelsenjoyer.client.module.render.Freecam;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @Inject(method = "renderItemInHand", at = @At("HEAD"), cancellable = true)
   private void ismet$onRenderHand(CallbackInfo var1) {
      if (Freecam.a()) {
         var1.cancel();
      }
   }

   @Inject(
      method = "bobHurt(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$onHurtTilt(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_u)) {
         var3.cancel();
      }
   }
}
