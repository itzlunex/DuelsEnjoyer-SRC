package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.combat.GuiDoubleHand;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class HandledScreenCloseMixin {
   @Inject(method = "onClose", at = @At("HEAD"))
   private void duelsenjoyer$beforeClose(CallbackInfo var1) {
      try {
         GuiDoubleHand.c();
      } catch (Throwable var3) {
         ErrorLogUtil.a("GuiDoubleHand.beforeClose", var3);
      }
   }
}
