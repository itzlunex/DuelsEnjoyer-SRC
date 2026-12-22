package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.player.ItemLock;
import com.duelsenjoyer.client.util.ErrorLogUtil;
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
         if (ItemLock.a()) {
            return;
         }
      } catch (Throwable var5) {
         ErrorLogUtil.a("ItemLock.drop", var5);
      }

      var1.dropItem(var2, var3);
   }
}
