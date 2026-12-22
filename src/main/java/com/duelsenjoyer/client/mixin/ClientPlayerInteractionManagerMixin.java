package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.event.AttackEntityEvent;
import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.module.combat.CombatHelper;
import com.duelsenjoyer.client.module.combat.CrystalOptimizer;
import com.duelsenjoyer.client.module.utility.AntiArmorstand;
import com.duelsenjoyer.client.util.ErrorLogUtil;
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
         if (AntiArmorstand.a(var1, var2, var4)) {
            var5.setReturnValue(InteractionResult.FAIL);
         }
      } catch (Throwable var7) {
         ErrorLogUtil.a("AntiArmorStand.interact", var7);
      }
   }

   @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
   private void ismet$onAttack(Player var1, Entity var2, CallbackInfo var3) {
      if (EventBus.post(new AttackEntityEvent(var2)).isCancelled()) {
         var3.cancel();
      } else {
         try {
            if (CrystalOptimizer.a(var1, var2)) {
               var3.cancel();
            }
         } catch (Throwable var5) {
            ErrorLogUtil.a("CrystalOptimizer.beforeAttack", var5);
         }
      }
   }

   @Inject(method = "attack", at = @At("TAIL"))
   private void ismet$afterAttack(Player var1, Entity var2, CallbackInfo var3) {
      try {
         CrystalOptimizer.b(var1, var2);
      } catch (Throwable var5) {
         ErrorLogUtil.a("CrystalOptimizer.onAttacked", var5);
      }
   }

   @Inject(method = "releaseUsingItem", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$keepShield(Player var1, CallbackInfo var2) {
      try {
         if (CombatHelper.b()) {
            var2.cancel();
         }
      } catch (Throwable var4) {
         ErrorLogUtil.a("ShieldControl.suppressStop", var4);
      }
   }
}
