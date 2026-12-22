package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.utility.AncientDebrisFarmer;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class DebrisMiningMixin {
   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$debrisMining(boolean var1, CallbackInfo var2) {
      try {
         if (AncientDebrisFarmer.a()) {
            var2.cancel();
         }
      } catch (Throwable var4) {
         ErrorLogUtil.a("AncientDebrisFarmer.handleMining", var4);
      }
   }
}
