package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.a.C_a;
import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.d.a.C_af;
import com.duelsenjoyer.client.d.a.C_o;
import com.duelsenjoyer.client.d.b.C_c;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class ClientPlayerInteractionManagerMixin {
   @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$antiArmorStand(
      Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5
   ) {
      try {
         if (C_c.a(var1, var2, var4)) {
            var5.setReturnValue(InteractionResult.FAIL);
         }
      } catch (Throwable var7) {
         C_ah.a("AntiArmorStand.interact", var7);
      }
   }

   @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
   private void ismet$onAttack(Player var1, Entity var2, CallbackInfo var3) {
      if (C_d.c(new C_a(var2)).b()) {
         var3.cancel();
      } else {
         try {
            if (C_o.a(var1, var2)) {
               var3.cancel();
            }
         } catch (Throwable var5) {
            C_ah.a("CrystalOptimizer.beforeAttack", var5);
         }
      }
   }

   @Inject(method = "attack", at = @At("TAIL"))
   private void ismet$afterAttack(Player var1, Entity var2, CallbackInfo var3) {
      try {
         C_o.b(var1, var2);
      } catch (Throwable var5) {
         C_ah.a("CrystalOptimizer.onAttacked", var5);
      }
   }

   @Inject(method = "releaseUsingItem", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$keepShield(Player var1, CallbackInfo var2) {
      try {
         if (C_af.b()) {
            var2.cancel();
         }
      } catch (Throwable var4) {
         C_ah.a("ShieldControl.suppressStop", var4);
      }
   }
}
