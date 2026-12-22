package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.PlayerTags;
import com.duelsenjoyer.client.module.render.StreamerMode;
import com.duelsenjoyer.client.module.render.NickHider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EntityRenderer.class, LivingEntityRenderer.class, AvatarRenderer.class})
public abstract class EntityRendererMixin {
   @Inject(method = "shouldShowName(Lnet/minecraft/world/entity/Entity;D)Z", at = @At("HEAD"), cancellable = true)
   private void ismet$hasLabel(Entity var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      if (var1 == Minecraft.getInstance().player && StreamerMode.a()) {
         var4.setReturnValue(true);
      } else if (PlayerTags.a(var1) || NickHider.a(var1)) {
         var4.setReturnValue(false);
      }
   }
}
