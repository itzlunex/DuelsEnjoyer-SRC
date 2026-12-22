package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.e.C_n;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ServerRotationMixin {
   @Inject(method = "handleMovePlayer", at = @At("HEAD"))
   private void duelsenjoyer$beforeTeleport(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread()) {
         C_n.a(false);
      }
   }

   @Inject(method = "handleMovePlayer", at = @At("RETURN"))
   private void duelsenjoyer$afterTeleport(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread()) {
         C_n.a();
      }
   }

   @Inject(method = "handleRotatePlayer", at = @At("HEAD"))
   private void duelsenjoyer$beforeRotation(ClientboundPlayerRotationPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread()) {
         C_n.a(true);
      }
   }

   @Inject(method = "handleRotatePlayer", at = @At("RETURN"))
   private void duelsenjoyer$afterRotation(ClientboundPlayerRotationPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread()) {
         C_n.a();
      }
   }
}
