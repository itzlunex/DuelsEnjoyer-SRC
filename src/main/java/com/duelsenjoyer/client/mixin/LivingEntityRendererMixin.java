package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.EffectEsp;
import com.duelsenjoyer.client.util.TextureUtil;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void ismet$storeTint(LivingEntity var1, LivingEntityRenderState var2, float var3, CallbackInfo var4) {
      ((TextureUtil)var2).ismet$setTint(EffectEsp.a(var1));
      if (EffectEsp.b(var1)) {
         var2.isInvisibleToPlayer = false;
      }
   }

   @Inject(method = "getModelTint", at = @At("RETURN"), cancellable = true)
   private void ismet$tint(LivingEntityRenderState var1, CallbackInfoReturnable<Integer> var2) {
      int var3 = ((TextureUtil)var1).ismet$getTint();
      if (var3 != 0) {
         var2.setReturnValue(var3);
      }
   }
}
