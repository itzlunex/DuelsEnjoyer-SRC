package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.SkinProtect;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerInfo.class)
public abstract class SkinProtectListMixin {
   @Shadow
   public abstract GameProfile getProfile();

   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$skinProtect(CallbackInfoReturnable<PlayerSkin> var1) {
      try {
         PlayerSkin var2 = (PlayerSkin)var1.getReturnValue();
         PlayerSkin var3 = SkinProtect.a(this.getProfile().id(), var2);
         if (var3 != var2) {
            var1.setReturnValue(var3);
         }
      } catch (Throwable var4) {
      }
   }
}
