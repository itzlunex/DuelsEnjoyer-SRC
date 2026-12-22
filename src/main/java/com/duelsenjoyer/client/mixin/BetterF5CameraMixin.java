package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.f.C_b;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class BetterF5CameraMixin {
   @ModifyArg(method = "alignWithEntity(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"), index = 0)
   private float duelsenjoyer$f5Distance(float var1) {
      return C_b.a(var1);
   }

   @Inject(method = "getMaxZoom(F)F", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$f5NoClip(float var1, CallbackInfoReturnable<Float> var2) {
      if (C_b.a()) {
         var2.setReturnValue(var1);
      }
   }
}
