package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.movement.NoPush;
import com.duelsenjoyer.client.module.movement.Sprint;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class ClientPlayerEntityMixin {
   @Inject(method = "moveTowardsClosestSpace(DD)V", at = @At("HEAD"), cancellable = true)
   private void ismet$onPushOutOfBlocks(double var1, double var3, CallbackInfo var5) {
      if (NoPush.a(NoPush.I_a.Blocks)) {
         var5.cancel();
      }
   }

   @Redirect(
      method = {"shouldStopRunSprinting", "canStartSprinting"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/ClientInput;hasForwardImpulse()Z")
   )
   private boolean ismet$omniSprint(ClientInput var1) {
      return Sprint.a() ? var1.getMoveVector().lengthSquared() > 1.0E-5F : var1.hasForwardImpulse();
   }
}
