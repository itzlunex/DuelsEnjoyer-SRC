package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.f.C_e;
import com.duelsenjoyer.client.d.f.C_o;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.FogRenderer.FogMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
   @Shadow
   private static boolean fogEnabled;
   @Unique
   private static boolean duelsenjoyer$off;
   @Unique
   private static boolean duelsenjoyer$was = true;

   @Inject(method = "getBuffer", at = @At("HEAD"))
   private void ismet$noFog(FogMode var1, CallbackInfoReturnable<?> var2) {
      if (!C_o.a() && !C_e.a()) {
         if (duelsenjoyer$off) {
            duelsenjoyer$off = false;
            fogEnabled = duelsenjoyer$was;
         }
      } else {
         if (!duelsenjoyer$off) {
            duelsenjoyer$off = true;
            duelsenjoyer$was = fogEnabled;
         }

         fogEnabled = false;
      }
   }
}
