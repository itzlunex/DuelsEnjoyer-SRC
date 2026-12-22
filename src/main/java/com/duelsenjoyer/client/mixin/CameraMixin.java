package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.ModuleManager;
import com.duelsenjoyer.client.module.render.SmoothZoom;
import com.duelsenjoyer.client.module.render.StaticFov;
import com.duelsenjoyer.client.module.render.Freelook;
import com.duelsenjoyer.client.module.render.Freecam;
import com.duelsenjoyer.client.util.RaytraceUtil;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   private boolean detached;

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @ModifyArg(method = "alignWithEntity(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V", ordinal = 0), index = 0)
   private float ismet$yaw0(float var1) {
      Freelook var2 = freeLook();
      return var2 != null ? var2.f_m : var1;
   }

   @ModifyArg(method = "alignWithEntity(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V", ordinal = 0), index = 1)
   private float ismet$pitch0(float var1) {
      Freelook var2 = freeLook();
      return var2 != null ? var2.f_n : var1;
   }

   @ModifyArg(method = "alignWithEntity(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V", ordinal = 1), index = 0)
   private float ismet$yaw1(float var1) {
      Freelook var2 = freeLook();
      return var2 != null ? var2.f_m : var1;
   }

   @ModifyArg(method = "alignWithEntity(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V", ordinal = 1), index = 1)
   private float ismet$pitch1(float var1) {
      Freelook var2 = freeLook();
      return var2 != null ? var2.f_n : var1;
   }

   @Inject(method = "alignWithEntity(F)V", at = @At("TAIL"))
   private void ismet$freecamPosition(float var1, CallbackInfo var2) {
      Freecam var3 = Freecam.b();
      if (var3 != null) {
         this.detached = true;
         this.setRotation(var3.f_m, var3.f_n);
         this.setPosition(var3.a(var1));
      }
   }

   @Inject(method = "calculateFov(F)F", at = @At("RETURN"), cancellable = true)
   private void ismet$onWorldFov(float var1, CallbackInfoReturnable<Float> var2) {
      var2.setReturnValue(StaticFov.a(var2.getReturnValueF()));
      SmoothZoom var3 = ModuleManager.a().a(SmoothZoom.class);
      if (var3 != null) {
         var2.setReturnValue(var3.a(var2.getReturnValueF(), var1));
      }

      RaytraceUtil.f_a = var2.getReturnValueF();
   }

   @Inject(method = "calculateHudFov(F)F", at = @At("RETURN"), cancellable = true)
   private void ismet$onHudFov(float var1, CallbackInfoReturnable<Float> var2) {
      SmoothZoom var3 = ModuleManager.a().a(SmoothZoom.class);
      if (var3 != null) {
         var2.setReturnValue(var3.a(var2.getReturnValueF(), var1));
      }
   }

   private static Freelook freeLook() {
      return Freelook.b();
   }
}
