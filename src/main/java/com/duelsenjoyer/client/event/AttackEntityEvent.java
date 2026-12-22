package com.duelsenjoyer.client.event;

import net.minecraft.world.entity.Entity;

public final class AttackEntityEvent extends CancellableEvent {
   public final Entity f_a;

   public AttackEntityEvent(Entity var1) {
      this.f_a = var1;
   }
}
