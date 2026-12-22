package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.event.ActionEvent;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public abstract class ChatHudMixin {
   @Inject(
      method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$onAddMessage(Component var1, MessageSignature var2, GuiMessageSource var3, GuiMessageTag var4, CallbackInfo var5) {
      if (EventBus.post(new ActionEvent(var1)).isCancelled()) {
         var5.cancel();
      }
   }
}
