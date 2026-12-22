package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.player.NoEntityInteract;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftPickMixin {
   @Inject(method = "pick(F)V", at = @At("RETURN"))
   private void ismet$onCrosshair(float var1, CallbackInfo var2) {
      try {
         NoEntityInteract.a(var1);
      } catch (Throwable var4) {
         ErrorLogUtil.a("crosshair hooks", var4);
      }
   }
}
