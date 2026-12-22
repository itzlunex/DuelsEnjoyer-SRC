package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Ambience;
import com.duelsenjoyer.client.module.render.SkyPainter;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnvironmentAttributeProbe.class)
public abstract class EnvironmentAttributeInterpolatorMixin {
   @Inject(method = "getValue", at = @At("RETURN"), cancellable = true)
   private void ismet$onGet(EnvironmentAttribute var1, float var2, CallbackInfoReturnable<Object> var3) {
      Object var4 = var3.getReturnValue();
      Object var5 = Ambience.a(var1, SkyPainter.a(var1, var4));
      if (var5 != var4) {
         var3.setReturnValue(var5);
      }
   }
}
