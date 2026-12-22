package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.NoOverlay;
import com.duelsenjoyer.client.module.render.Optimization;
import com.duelsenjoyer.client.module.render.ClearWater;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public abstract class InGameOverlayRendererMixin {
   @Inject(method = "submitFire", at = @At("HEAD"), cancellable = true)
   private static void ismet$fire(CallbackInfo var0) {
      if (NoOverlay.b() || Optimization.a(var0x -> var0x.f_m)) {
         var0.cancel();
      }
   }

   @Inject(method = "submitWater", at = @At("HEAD"), cancellable = true)
   private static void ismet$water(CallbackInfo var0) {
      if (NoOverlay.c() || ClearWater.b() || Optimization.a(var0x -> var0x.f_n)) {
         var0.cancel();
      }
   }

   @Inject(method = "submitBlockSprite", at = @At("HEAD"), cancellable = true)
   private static void ismet$inWall(CallbackInfo var0) {
      if (NoOverlay.a() || Optimization.a(var0x -> var0x.f_o)) {
         var0.cancel();
      }
   }
}
