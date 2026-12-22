package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.social.Proxy;
import net.minecraft.client.multiplayer.ServerStatusPinger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerStatusPinger.class)
public abstract class LegacyPingMixin {
   @Inject(method = "pingLegacyServer", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$noDirectPing(CallbackInfo var1) {
      if (Proxy.a() != null) {
         var1.cancel();
      }
   }
}
