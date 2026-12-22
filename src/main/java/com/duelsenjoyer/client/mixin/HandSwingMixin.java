package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.f.C_q;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class HandSwingMixin {
   @Inject(method = "getModifiedSwingDuration", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$swingDuration(CallbackInfoReturnable<Integer> var1) {
      try {
         int var2 = var1.getReturnValueI();
         int var3 = C_q.a((LivingEntity)(Object)this, var2);
         if (var3 != var2) {
            var1.setReturnValue(var3);
         }
      } catch (Throwable var4) {
         C_ah.a("HandAnimations.swingDuration", var4);
      }
   }
}
