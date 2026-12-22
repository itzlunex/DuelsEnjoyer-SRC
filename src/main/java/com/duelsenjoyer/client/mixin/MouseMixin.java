package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.event.MouseButtonEvent;
import com.duelsenjoyer.client.event.MouseScrollEvent;
import com.duelsenjoyer.client.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseMixin {
   @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
   private void ismet$onMouseButton(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()) {
         MouseButtonEvent var6 = EventBus.post(new MouseButtonEvent(false, var3.button(), var3.modifiers(), var4));
         if (var6.isCancelled()) {
            var5.cancel();
         } else {
            ModuleManager.a().a(var6);
         }
      }
   }

   @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
   private void ismet$onScroll(long var1, double var3, double var5, CallbackInfo var7) {
      Minecraft var8 = Minecraft.getInstance();
      if (var1 == var8.getWindow().handle() && var8.gui.screen() == null && EventBus.post(new MouseScrollEvent(var5)).isCancelled()) {
         var7.cancel();
      }
   }
}
