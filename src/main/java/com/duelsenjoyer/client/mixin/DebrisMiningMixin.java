package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.b.C_b;
import com.duelsenjoyer.client.g.C_ah;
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
         if (C_b.a()) {
            var2.cancel();
         }
      } catch (Throwable var4) {
         C_ah.a("AncientDebrisFarmer.handleMining", var4);
      }
   }
}
