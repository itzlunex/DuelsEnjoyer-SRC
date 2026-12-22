package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.EntityEspColorHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftClientMixin {
   @Inject(method = "shouldEntityAppearGlowing(Lnet/minecraft/world/entity/Entity;)Z", at = @At("RETURN"), cancellable = true)
   private void ismet$espOutline(Entity var1, CallbackInfoReturnable<Boolean> var2) {
      if (!var2.getReturnValueZ() && EntityEspColorHelper.a(var1) != -1) {
         var2.setReturnValue(true);
      }
   }
}
