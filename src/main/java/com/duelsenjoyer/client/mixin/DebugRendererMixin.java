package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.event.RenderWorldEvent;
import com.duelsenjoyer.client.module.combat.Hitboxes;
import com.duelsenjoyer.client.util.ErrorLogUtil;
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
         Hitboxes.a(var1, var8);
      } catch (Throwable var11) {
         ErrorLogUtil.a("Hitboxes.render", var11);
      }

      EventBus.post(new RenderWorldEvent(var1, new Vec3(var2, var4, var6), var8));
   }
}
