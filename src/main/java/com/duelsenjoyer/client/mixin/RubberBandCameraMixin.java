package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.movement.RubberBand;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class RubberBandCameraMixin {
   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @Shadow
   public abstract Vec3 position();

   @Inject(method = "alignWithEntity(F)V", at = @At("TAIL"))
   private void duelsenjoyer$rbSmooth(float var1, CallbackInfo var2) {
      Vec3 var3 = RubberBand.c();
      if (var3 != null) {
         this.setPosition(this.position().add(var3));
      }
   }
}
