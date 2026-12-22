package com.duelsenjoyer.client.mixin;

import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
   private static final Identifier CLIENT$ELYTRA_PACK = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/equipment/humanoid/iron_elytra.png");

   @Inject(method = "addAttributeTooltips", at = @At("HEAD"), cancellable = true)
   private void ismet$hideChestStats(Consumer<?> var1, TooltipDisplay var2, Player var3, CallbackInfo var4) {
      if (((ItemStack)(Object)this).is(Items.IRON_CHESTPLATE)) {
         Minecraft var5 = Minecraft.getInstance();
         if (var5 != null && var5.getResourceManager() != null && var5.getResourceManager().getResource(CLIENT$ELYTRA_PACK).isPresent()) {
            var4.cancel();
         }
      }
   }
}
