package com.duelsenjoyer.client.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LocalPlayer.class)
public interface ClientPlayerEntityAccessor {
   @Accessor("yRotLast")
   float duelsenjoyer$getLastYawClient();

   @Accessor("xRotLast")
   float duelsenjoyer$getLastPitchClient();

   @Accessor("yRotLast")
   void duelsenjoyer$setLastYawClient(float var1);

   @Accessor("xRotLast")
   void duelsenjoyer$setLastPitchClient(float var1);
}
