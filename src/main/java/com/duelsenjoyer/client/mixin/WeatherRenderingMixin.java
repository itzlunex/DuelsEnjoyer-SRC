package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Ambience;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherRenderingMixin {
   @Inject(
      method = "render(Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void duelsenjoyer$hide(CallbackInfo var1) {
      if (Ambience.a()) {
         var1.cancel();
      }
   }

   @Inject(method = "renderOit", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$hideOit(CallbackInfo var1) {
      if (Ambience.a()) {
         var1.cancel();
      }
   }
}
