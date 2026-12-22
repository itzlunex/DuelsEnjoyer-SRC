package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.social.NoLoadingScreen;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelLoadTracker.class)
public abstract class NoLoadingScreenMixin {
   @Inject(method = "isLevelReady", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$noLoadingScreen(CallbackInfoReturnable<Boolean> var1) {
      try {
         if (var1.getReturnValueZ()) {
            if (NoLoadingScreen.a(this)) {
               var1.setReturnValue(false);
            }

            return;
         }

         if (NoLoadingScreen.a((LevelLoadTracker)(Object)this)) {
            var1.setReturnValue(true);
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("NoLoadingScreen.ready", var3);
      }
   }
}
