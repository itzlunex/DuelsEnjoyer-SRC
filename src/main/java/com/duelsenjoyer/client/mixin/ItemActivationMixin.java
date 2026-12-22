package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Optimization;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class ItemActivationMixin {
   @Inject(method = "displayItemActivation", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$floatingItem(CallbackInfo var1) {
      if (Optimization.a(var0 -> var0.f_v)) {
         var1.cancel();
      }
   }
}
