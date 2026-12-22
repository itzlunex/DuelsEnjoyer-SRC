package com.duelsenjoyer.client.event;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.Vec3;

public final class RenderWorldEvent {
   public final Frustum f_a;
   public final Vec3 f_b;
   public final float f_c;

   public RenderWorldEvent(Frustum var1, Vec3 var2, float var3) {
      this.f_a = var1;
      this.f_b = var2;
      this.f_c = var3;
   }
}
