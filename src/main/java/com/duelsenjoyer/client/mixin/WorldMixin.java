package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Optimization;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Level.class)
public abstract class WorldMixin {
   @Inject(method = "getRainLevel", at = @At("HEAD"), cancellable = true)
   private void ismet$rain(float var1, CallbackInfoReturnable<Float> var2) {
      if (((Object)this) instanceof ClientLevel && Optimization.a(var0 -> var0.f_y)) {
         var2.setReturnValue(0.0F);
      }
   }

   @Inject(method = "getThunderLevel", at = @At("HEAD"), cancellable = true)
   private void ismet$thunder(float var1, CallbackInfoReturnable<Float> var2) {
      if (((Object)this) instanceof ClientLevel && Optimization.a(var0 -> var0.f_y)) {
         var2.setReturnValue(0.0F);
      }
   }
}
