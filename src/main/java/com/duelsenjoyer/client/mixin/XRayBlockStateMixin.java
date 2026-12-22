package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.XRay;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateBase.class)
public abstract class XRayBlockStateMixin {
   @Inject(method = "getRenderShape", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$xrayRenderType(CallbackInfoReturnable<RenderShape> var1) {
      if (var1.getReturnValue() != RenderShape.INVISIBLE && XRay.b((BlockState)(Object)this)) {
         var1.setReturnValue(RenderShape.INVISIBLE);
      }
   }

   @Inject(method = "getShadeBrightness", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$xrayAo(BlockGetter var1, BlockPos var2, CallbackInfoReturnable<Float> var3) {
      if (XRay.c()) {
         var3.setReturnValue(1.0F);
      }
   }
}
