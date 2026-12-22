package com.duelsenjoyer.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Minecraft.class)
public interface MinecraftClientSessionAccessor {
   @Mutable
   @Accessor("user")
   void duelsenjoyer$setSession(User var1);
}
