package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.utility.Tabout;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class TaboutMixin {
   @Inject(method = "pauseGame", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$taboutNoPause(boolean var1, CallbackInfo var2) {
      try {
         if (Tabout.a() && !((Minecraft)(Object)this).isWindowActive()) {
            var2.cancel();
         }
      } catch (Throwable var4) {
         ErrorLogUtil.a("Tabout.openGameMenu", var4);
      }
   }

   @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MouseHandler;isMouseGrabbed()Z"))
   private boolean duelsenjoyer$taboutKeepMining(MouseHandler var1, Operation<Boolean> var2) {
      if ((Boolean)var2.call(new Object[]{var1})) {
         return true;
      }

      try {
         return Tabout.c();
      } catch (Throwable var4) {
         ErrorLogUtil.a("Tabout.isCursorLocked", var4);
         return false;
      }
   }
}
