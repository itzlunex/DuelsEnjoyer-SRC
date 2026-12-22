package com.duelsenjoyer.client.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractContainerScreen.class)
public interface HandledScreenFocusAccessor {
   @Accessor("hoveredSlot")
   Slot duelsenjoyer$getFocusedSlot();

   @Accessor("leftPos")
   int duelsenjoyer$getX();

   @Accessor("topPos")
   int duelsenjoyer$getY();
}
