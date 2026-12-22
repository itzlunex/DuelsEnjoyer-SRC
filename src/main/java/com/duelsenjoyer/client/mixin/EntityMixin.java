package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.C_c;
import com.duelsenjoyer.client.d.a.C_u;
import com.duelsenjoyer.client.d.d.C_g;
import com.duelsenjoyer.client.d.f.C_ad;
import com.duelsenjoyer.client.d.f.C_m;
import com.duelsenjoyer.client.d.f.C_n;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
   private void ismet$onChangeLook(double var1, double var3, CallbackInfo var5) {
      if ((Object)this == Minecraft.getInstance().player) {
         C_n var6 = C_n.b();
         if (var6 != null) {
            var6.a(var1, var3);
            var5.cancel();
         } else {
            C_m var7 = C_c.a().a(C_m.class);
            if (var7 != null && var7.i()) {
               var7.a(var1, var3);
               var5.cancel();
            }
         }
      }
   }

   @Inject(method = "push(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void ismet$onPushAwayFrom(Entity var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (((Object)this == var3.player || var1 == var3.player) && C_g.a(C_g.I_a.Entities)) {
         var2.cancel();
      }
   }

   @Inject(method = "moveTowardsClosestSpace(DDD)V", at = @At("HEAD"), cancellable = true)
   private void ismet$onPushOutOfBlocks(double var1, double var3, double var5, CallbackInfo var7) {
      if ((Object)this == Minecraft.getInstance().player && C_g.a(C_g.I_a.Blocks)) {
         var7.cancel();
      }
   }

   @Inject(method = "isPushedByFluid", at = @At("RETURN"), cancellable = true)
   private void ismet$onPushedByFluids(CallbackInfoReturnable<Boolean> var1) {
      if ((Object)this == Minecraft.getInstance().player && C_g.a(C_g.I_a.Liquids)) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "getPickRadius", at = @At("RETURN"), cancellable = true)
   private void ismet$onTargetingMargin(CallbackInfoReturnable<Float> var1) {
      float var2 = C_u.b((Entity)(Object)this);
      if (var2 != 0.0F) {
         var1.setReturnValue(var1.getReturnValueF() + var2);
      }
   }

   @Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true)
   private void ismet$espColor(CallbackInfoReturnable<Integer> var1) {
      int var2 = C_ad.a((Entity)(Object)this);
      if (var2 != -1) {
         var1.setReturnValue(var2);
      }
   }
}
