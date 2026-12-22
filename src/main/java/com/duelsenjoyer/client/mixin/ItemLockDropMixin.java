package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.e.C_l;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Minecraft.class)
public abstract class ItemLockDropMixin {
   @Redirect(
      method = "handleKeybinds",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;dropItem(Lnet/minecraft/client/player/LocalPlayer;Z)V")
   )
   private void duelsenjoyer$itemLockDrop(MultiPlayerGameMode var1, LocalPlayer var2, boolean var3) {
      try {
         if (C_l.a()) {
            return;
         }
      } catch (Throwable var5) {
         C_ah.a("ItemLock.drop", var5);
      }

      var1.dropItem(var2, var3);
   }
}
