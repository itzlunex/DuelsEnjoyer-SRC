package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.d.C_h;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class RubberBandMixin {
   @Inject(method = "handleMovePlayer", at = @At("HEAD"))
   private void duelsenjoyer$rbBefore(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread()) {
         try {
            C_h.a();
         } catch (Throwable var4) {
            C_ah.a("RubberBand.beforeTeleport", var4);
         }
      }
   }

   @Inject(method = "handleMovePlayer", at = @At("RETURN"))
   private void duelsenjoyer$rbAfter(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread()) {
         try {
            C_h.b();
         } catch (Throwable var4) {
            C_ah.a("RubberBand.afterTeleport", var4);
         }
      }
   }
}
