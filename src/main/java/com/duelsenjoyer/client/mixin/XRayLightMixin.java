package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.XRay;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.LightCoordsUtil.BrightnessGetter;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightCoordsUtil.class)
public abstract class XRayLightMixin {
   @Inject(
      method = "getLightCoords(Lnet/minecraft/util/LightCoordsUtil$BrightnessGetter;Lnet/minecraft/world/level/BlockAndLightGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I",
      at = @At("RETURN"),
      cancellable = true
   )
   private static void duelsenjoyer$xrayLight(
      BrightnessGetter var0, BlockAndLightGetter var1, BlockState var2, BlockPos var3, CallbackInfoReturnable<Integer> var4
   ) {
      if (XRay.c()) {
         var4.setReturnValue(15728880);
      }
   }
}
