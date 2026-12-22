package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Ambience;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class AmbienceRainMixin {
   @Inject(method = "tickWeatherEffects", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$ambienceSplashes(CallbackInfo var1) {
      if (Ambience.a()) {
         var1.cancel();
      }
   }
}
