package com.duelsenjoyer.client.mixin;

import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyMapping.class)
public interface KeyPressCountAccessor {
   @Accessor("clickCount")
   int duelsenjoyer$getTimesPressed();

   @Accessor("clickCount")
   void duelsenjoyer$setTimesPressed(int var1);
}
