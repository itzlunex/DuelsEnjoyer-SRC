package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.f.C_ax;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VisGraph.class)
public abstract class XRayOcclusionMixin {
   @Inject(method = "setOpaque", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$xrayOpen(BlockPos var1, CallbackInfo var2) {
      if (C_ax.d()) {
         var2.cancel();
      }
   }
}
