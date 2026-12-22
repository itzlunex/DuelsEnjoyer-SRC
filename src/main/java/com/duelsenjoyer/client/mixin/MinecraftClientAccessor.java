package com.duelsenjoyer.client.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface MinecraftClientAccessor {
   @Accessor("rightClickDelay")
   int ismet$getItemUseCooldown();

   @Accessor("rightClickDelay")
   void ismet$setItemUseCooldown(int var1);

   @Accessor("missTime")
   int ismet$getAttackCooldown();

   @Accessor("missTime")
   void ismet$setAttackCooldown(int var1);

   @Invoker("startAttack")
   boolean ismet$doAttack();

   @Invoker("startUseItem")
   void ismet$doItemUse();
}
