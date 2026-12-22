package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.a.C_t;
import com.duelsenjoyer.client.g.C_ah;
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
         C_t.c();
      } catch (Throwable var3) {
         C_ah.a("GuiDoubleHand.beforeClose", var3);
      }
   }
}
