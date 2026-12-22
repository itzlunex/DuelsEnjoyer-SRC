package com.duelsenjoyer.client.mixin;

import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OptionInstance.class)
public interface SimpleOptionAccessor {
   @Accessor("value")
   void ismet$setValueRaw(Object var1);
}
