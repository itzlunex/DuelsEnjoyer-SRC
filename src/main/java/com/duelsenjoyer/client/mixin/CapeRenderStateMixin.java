package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.CapeDesigner;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class CapeRenderStateMixin {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
      at = @At("TAIL")
   )
   private void duelsenjoyer$cape(Avatar var1, AvatarRenderState var2, float var3, CallbackInfo var4) {
      try {
         CapeDesigner.a(var1, var2);
      } catch (Throwable var6) {
      }
   }
}
