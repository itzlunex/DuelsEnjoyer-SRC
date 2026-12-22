package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.utility.Tabout;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FramerateLimitTracker.class)
public abstract class TaboutFpsMixin {
   @Inject(method = "getFramerateLimit", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$taboutFps(CallbackInfoReturnable<Integer> var1) {
      try {
         int var2 = Tabout.b();
         if (var2 > 0 && !Minecraft.getInstance().isWindowActive() && var1.getReturnValueI() > var2) {
            var1.setReturnValue(var2);
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("Tabout.fps", var3);
      }
   }
}
