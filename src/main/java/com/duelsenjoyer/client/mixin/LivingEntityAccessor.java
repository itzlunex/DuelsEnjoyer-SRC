package com.duelsenjoyer.client.mixin;

import java.util.List;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
   @Accessor("noJumpDelay")
   void ismet$setJumpingCooldown(int var1);

   @Accessor("noJumpDelay")
   int ismet$getJumpingCooldown();

   @Accessor("DATA_EFFECT_PARTICLES")
   static EntityDataAccessor<List<ParticleOptions>> ismet$getPotionSwirls() {
      throw new AssertionError();
   }
}
