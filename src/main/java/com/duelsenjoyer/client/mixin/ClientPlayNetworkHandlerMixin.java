package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.CommandManager;
import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.event.ContainerContentEvent;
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
      EventBus.post(new ContainerContentEvent(var1));
   }

   @Inject(method = "sendChat", at = @At("HEAD"), cancellable = true)
   private void ismet$onChat(String var1, CallbackInfo var2) {
      if (CommandManager.a(var1)) {
         var2.cancel();
      }
   }
}
