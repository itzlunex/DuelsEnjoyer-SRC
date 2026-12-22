package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.RotationUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class RotationRenderMixin {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void duelsenjoyer$serverRotation(LivingEntity var1, LivingEntityRenderState var2, float var3, CallbackInfo var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var1 == var5.player && RotationUtil.u() && !var2.isUpsideDown && !var1.isSleeping()) {
         if (var5.gui.screen() == null || var3 != 1.0F) {
            float[] var6 = RotationUtil.d(var3);
            var2.bodyRot = var6[2];
            var2.yRot = Mth.wrapDegrees(var6[0] - var6[2]);
            var2.xRot = var6[1];
         }
      }
   }
}
