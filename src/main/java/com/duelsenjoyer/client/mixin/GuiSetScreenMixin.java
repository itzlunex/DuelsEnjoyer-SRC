package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.a.C_j;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiSetScreenMixin {
   @Inject(method = "setScreen(Lnet/minecraft/client/gui/screens/Screen;)V", at = @At("HEAD"), cancellable = true)
   private void ismet$onSetScreen(Screen var1, CallbackInfo var2) {
      if (C_d.c(new C_j(var1)).b()) {
         var2.cancel();
      }
   }
}
