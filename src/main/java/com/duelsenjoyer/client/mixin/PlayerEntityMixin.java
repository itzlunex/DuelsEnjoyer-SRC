package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.d.C_g;
import com.duelsenjoyer.client.d.d.C_j;
import com.duelsenjoyer.client.d.f.C_av;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {
   @Inject(method = "isStayingOnGroundSurface", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$packetSneakClip(CallbackInfoReturnable<Boolean> var1) {
      if (C_j.a() && (Object)this == Minecraft.getInstance().player) {
         var1.setReturnValue(true);
      }
   }

   @Inject(method = "isPushedByFluid", at = @At("RETURN"), cancellable = true)
   private void ismet$onPushedByFluids(CallbackInfoReturnable<Boolean> var1) {
      if ((Object)this == Minecraft.getInstance().player && C_g.a(C_g.I_a.Liquids)) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
   private void ismet$fakeName(CallbackInfoReturnable<Component> var1) {
      if (C_av.a(this)) {
         var1.setReturnValue(C_av.b());
      }
   }
}
