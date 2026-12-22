package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.NickHider;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.BadgeManager;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerTabOverlay.class)
public abstract class BadgeTabMixin {
   @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$badge(PlayerInfo var1, CallbackInfoReturnable<Component> var2) {
      try {
         Component var3 = (Component)var2.getReturnValue();
         Component var4 = BadgeManager.a(NickHider.a(var3, var1.getProfile().name(), false), var1.getProfile().name());
         if (var4 != var3) {
            var2.setReturnValue(var4);
         }
      } catch (Throwable var5) {
         ErrorLogUtil.a("BadgeTab", var5);
      }
   }
}
