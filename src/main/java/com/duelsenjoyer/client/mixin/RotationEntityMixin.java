package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.RotationUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class RotationEntityMixin {
   @Unique
   private float duelsenjoyer$fixSavedYaw = 0.0F / 0.0F;

   @Inject(method = "moveRelative", at = @At("HEAD"))
   private void duelsenjoyer$fixYawPre(float var1, Vec3 var2, CallbackInfo var3) {
      Entity var4 = (Entity)(Object)this;
      if (var4 == Minecraft.getInstance().player && RotationUtil.p()) {
         this.duelsenjoyer$fixSavedYaw = var4.getYRot();
         var4.setYRot(RotationUtil.t());
      }
   }

   @Inject(method = "moveRelative", at = @At("RETURN"))
   private void duelsenjoyer$fixYawPost(float var1, Vec3 var2, CallbackInfo var3) {
      if (!Float.isNaN(this.duelsenjoyer$fixSavedYaw)) {
         ((Entity)(Object)this).setYRot(this.duelsenjoyer$fixSavedYaw);
         this.duelsenjoyer$fixSavedYaw = 0.0F / 0.0F;
      }
   }
}
