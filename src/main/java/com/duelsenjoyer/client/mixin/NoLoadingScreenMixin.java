package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.c.C_n;
import com.duelsenjoyer.client.g.C_ah;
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
            if (C_n.a(this)) {
               var1.setReturnValue(false);
            }

            return;
         }

         if (C_n.a((LevelLoadTracker)(Object)this)) {
            var1.setReturnValue(true);
         }
      } catch (Throwable var3) {
         C_ah.a("NoLoadingScreen.ready", var3);
      }
   }
}
