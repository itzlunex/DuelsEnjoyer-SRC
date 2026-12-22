package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.RotationUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class RotationLivingEntityMixin {
   @Unique
   private float duelsenjoyer$jumpSavedYaw = 0.0F / 0.0F;

   @Inject(method = "jumpFromGround", at = @At("HEAD"))
   private void duelsenjoyer$jumpYawPre(CallbackInfo var1) {
      LivingEntity var2 = (LivingEntity)(Object)this;
      if (var2 == Minecraft.getInstance().player && RotationUtil.p()) {
         this.duelsenjoyer$jumpSavedYaw = var2.getYRot();
         var2.setYRot(RotationUtil.t());
      }
   }

   @Inject(method = "jumpFromGround", at = @At("RETURN"))
   private void duelsenjoyer$jumpYawPost(CallbackInfo var1) {
      if (!Float.isNaN(this.duelsenjoyer$jumpSavedYaw)) {
         ((LivingEntity)(Object)this).setYRot(this.duelsenjoyer$jumpSavedYaw);
         this.duelsenjoyer$jumpSavedYaw = 0.0F / 0.0F;
      }
   }
}
