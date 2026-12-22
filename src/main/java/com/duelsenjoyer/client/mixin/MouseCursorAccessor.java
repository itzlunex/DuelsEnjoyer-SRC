package com.duelsenjoyer.client.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MouseHandler.class)
public interface MouseCursorAccessor {
   @Accessor("xpos")
   void duelsenjoyer$setX(double var1);

   @Accessor("ypos")
   void duelsenjoyer$setY(double var1);
}
