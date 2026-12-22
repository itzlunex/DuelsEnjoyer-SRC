package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.a.C_n;
import com.duelsenjoyer.client.d.a.C_u;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugRenderer.class)
public abstract class DebugRendererMixin {
   @Inject(method = "emitGizmos", at = @At("TAIL"))
   private void ismet$drawHitboxes(Frustum var1, double var2, double var4, double var6, float var8, CallbackInfo var9) {
      try {
         C_u.a(var1, var8);
      } catch (Throwable var11) {
         C_ah.a("Hitboxes.render", var11);
      }

      C_d.c(new C_n(var1, new Vec3(var2, var4, var6), var8));
   }
}
