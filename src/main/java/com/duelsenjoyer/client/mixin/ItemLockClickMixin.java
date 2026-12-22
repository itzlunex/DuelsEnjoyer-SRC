package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.player.ItemLock;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public abstract class ItemLockClickMixin {
   @Inject(method = "handleContainerInput", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$itemLock(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      try {
         if (ItemLock.a(var2, var3, var4, var5)) {
            var6.cancel();
         }
      } catch (Throwable var8) {
         ErrorLogUtil.a("ItemLock.clickSlot", var8);
      }
   }
}
