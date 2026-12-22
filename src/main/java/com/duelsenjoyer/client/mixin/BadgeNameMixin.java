package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.NickHider;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.BadgeManager;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class BadgeNameMixin {
   @Inject(method = "getNameTag", at = @At("RETURN"), cancellable = true)
   private void duelsenjoyer$badge(Entity var1, CallbackInfoReturnable<Component> var2) {
      if (var1 instanceof Player var3) {
         try {
            Component var4 = (Component)var2.getReturnValue();
            Component var5 = BadgeManager.a(NickHider.a(var4, var3.getGameProfile().name(), true), var3.getGameProfile().name());
            if (var5 != var4) {
               var2.setReturnValue(var5);
            }
         } catch (Throwable var6) {
            ErrorLogUtil.a("BadgeName", var6);
         }
      }
   }
}
