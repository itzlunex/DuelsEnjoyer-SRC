package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.e.C_m;
import com.duelsenjoyer.client.g.C_ah;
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
         C_m.a(var1);
      } catch (Throwable var4) {
         C_ah.a("crosshair hooks", var4);
      }
   }
}
