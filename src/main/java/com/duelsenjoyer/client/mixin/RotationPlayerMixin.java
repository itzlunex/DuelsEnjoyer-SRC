package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.a.C_o;
import com.duelsenjoyer.client.g.C_ag;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class RotationPlayerMixin {
   @Shadow
   public ClientInput input;

   @Unique
   private boolean duelsenjoyer$isLocal() {
      return (Object)this == Minecraft.getInstance().player;
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void duelsenjoyer$rotTickStart(CallbackInfo var1) {
      if (this.duelsenjoyer$isLocal()) {
         try {
            C_d.c(C_o.I_b.f_a);
            C_ag.j();
         } catch (Throwable var3) {
            C_ah.a("Rotations.onTickStart", var3);
         }
      }
   }

   @Inject(method = "tick", at = @At("RETURN"))
   private void duelsenjoyer$rotTickEnd(CallbackInfo var1) {
      if (this.duelsenjoyer$isLocal()) {
         try {
            C_ag.m();
         } catch (Throwable var3) {
            C_ah.a("Rotations.onTickEnd", var3);
         }
      }
   }

   @Inject(method = "sendPosition", at = @At("HEAD"))
   private void duelsenjoyer$rotPreMovement(CallbackInfo var1) {
      if (this.duelsenjoyer$isLocal()) {
         try {
            C_ag.k();
         } catch (Throwable var3) {
            C_ah.a("Rotations.onPreMovement", var3);
         }
      }
   }

   @Inject(method = "sendPosition", at = @At("RETURN"))
   private void duelsenjoyer$rotPostMovement(CallbackInfo var1) {
      if (this.duelsenjoyer$isLocal()) {
         try {
            C_ag.l();
         } catch (Throwable var3) {
            C_ah.a("Rotations.onPostMovement", var3);
         }
      }
   }

   @Inject(method = "sendChanges", at = @At("RETURN"))
   private void duelsenjoyer$rotChangesSent(CallbackInfo var1) {
      if (this.duelsenjoyer$isLocal()) {
         try {
            C_ag.n();
         } catch (Throwable var3) {
            C_ah.a("Rotations.onChangesSent", var3);
         }
      }
   }

   @ModifyArg(
      method = "sendChanges",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ServerboundMovePlayerPacket$Rot;<init>(FFZZ)V", ordinal = 0),
      index = 0
   )
   private float duelsenjoyer$vehicleYaw(float var1) {
      return this.duelsenjoyer$isLocal() ? C_ag.b(var1) : var1;
   }

   @ModifyArg(
      method = "sendChanges",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ServerboundMovePlayerPacket$Rot;<init>(FFZZ)V", ordinal = 0),
      index = 1
   )
   private float duelsenjoyer$vehiclePitch(float var1) {
      return this.duelsenjoyer$isLocal() ? C_ag.c(var1) : var1;
   }

   @Inject(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/ClientInput;tick()V", shift = Shift.AFTER))
   private void duelsenjoyer$moveFix(CallbackInfo var1) {
      if (this.duelsenjoyer$isLocal()) {
         try {
            C_ag.a(this.input);
         } catch (Throwable var3) {
            C_ah.a("Rotations.applyMoveFix", var3);
         }
      }
   }
}
