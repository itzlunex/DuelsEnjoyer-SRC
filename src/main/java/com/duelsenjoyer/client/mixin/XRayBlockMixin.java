package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.XRay;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public abstract class XRayBlockMixin {
   @Inject(method = "shouldRenderFace", at = @At("HEAD"), cancellable = true)
   private static void duelsenjoyer$xrayDrawSide(BlockState var0, BlockState var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      Boolean var4 = XRay.c(var0);
      if (var4 != null) {
         var3.setReturnValue(var4);
      }
   }
}
