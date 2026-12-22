package com.duelsenjoyer.client.mixin;

import net.minecraft.client.player.ClientInput;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientInput.class)
public interface InputAccessor {
   @Accessor("moveVector")
   void duelsenjoyer$setMovementVector(Vec2 var1);
}
