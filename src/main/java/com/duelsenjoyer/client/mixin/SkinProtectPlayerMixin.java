package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.SkinProtect;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public abstract class SkinProtectPlayerMixin {
   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$skinProtect(CallbackInfoReturnable<PlayerSkin> var1) {
      try {
         PlayerSkin var2 = (PlayerSkin)var1.getReturnValue();
         PlayerSkin var3 = SkinProtect.a(this, var2);
         if (var3 != var2) {
            var1.setReturnValue(var3);
         }
      } catch (Throwable var4) {
      }
   }
}
