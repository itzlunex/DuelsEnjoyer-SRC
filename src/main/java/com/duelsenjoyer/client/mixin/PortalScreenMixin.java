package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.e.C_p;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LocalPlayer.class)
public abstract class PortalScreenMixin {
   @Redirect(method = "handlePortalTransitionEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;isAllowedInPortal()Z"))
   private boolean duelsenjoyer$keepOpen(Screen var1) {
      return C_p.a() || var1.isAllowedInPortal();
   }
}
