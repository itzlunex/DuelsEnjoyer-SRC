package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.C_a;
import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.a.C_h;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "handleContainerContent", at = @At("TAIL"))
   private void ismet$onInventory(ClientboundContainerSetContentPacket var1, CallbackInfo var2) {
      C_d.c(new C_h(var1));
   }

   @Inject(method = "sendChat", at = @At("HEAD"), cancellable = true)
   private void ismet$onChat(String var1, CallbackInfo var2) {
      if (C_a.a(var1)) {
         var2.cancel();
      }
   }
}
