package com.duelsenjoyer.client.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiPlayerGameMode.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Invoker("ensureHasSentCarriedItem")
   void ismet$syncSelectedSlot();

   @Accessor("destroyDelay")
   int ismet$getBlockBreakingCooldown();

   @Accessor("destroyDelay")
   void ismet$setBlockBreakingCooldown(int var1);
}
