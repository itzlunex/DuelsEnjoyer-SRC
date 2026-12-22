package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.event.MouseButtonEvent;
import com.duelsenjoyer.client.module.ModuleManager;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardMixin {
   @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
   private void ismet$onKey(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle() && var4.key() != -1) {
         MouseButtonEvent var6 = EventBus.post(new MouseButtonEvent(true, var4.key(), var4.modifiers(), var3));
         if (var6.isCancelled()) {
            var5.cancel();
         } else {
            ModuleManager.a().a(var6);
         }
      }
   }
}
