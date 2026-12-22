package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.b.C_r;
import com.duelsenjoyer.client.g.C_ah;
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
         if (C_r.a() && !((Minecraft)(Object)this).isWindowActive()) {
            var2.cancel();
         }
      } catch (Throwable var4) {
         C_ah.a("Tabout.openGameMenu", var4);
      }
   }

   @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MouseHandler;isMouseGrabbed()Z"))
   private boolean duelsenjoyer$taboutKeepMining(MouseHandler var1, Operation<Boolean> var2) {
      if ((Boolean)var2.call(new Object[]{var1})) {
         return true;
      }

      try {
         return C_r.c();
      } catch (Throwable var4) {
         C_ah.a("Tabout.isCursorLocked", var4);
         return false;
      }
   }
}
