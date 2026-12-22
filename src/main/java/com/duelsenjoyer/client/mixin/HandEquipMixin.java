package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.HandAnimations;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItems.class)
public abstract class HandEquipMixin {
   @Shadow
   private ItemStack mainHandItem;
   @Shadow
   private ItemStack offHandItem;
   @Shadow
   private float mainHandHeight;
   @Shadow
   private float oMainHandHeight;
   @Shadow
   private float offHandHeight;
   @Shadow
   private float oOffHandHeight;

   @Inject(method = "tick", at = @At("TAIL"))
   private void duelsenjoyer$noEquip(LocalPlayer var1, CallbackInfo var2) {
      try {
         if (!HandAnimations.u() || var1 == null) {
            return;
         }

         this.mainHandItem = var1.getMainHandItem();
         this.offHandItem = var1.getOffhandItem();
         this.mainHandHeight = 1.0F;
         this.oMainHandHeight = 1.0F;
         this.offHandHeight = 1.0F;
         this.oOffHandHeight = 1.0F;
      } catch (Throwable var4) {
         ErrorLogUtil.a("HandAnimations.noEquip", var4);
      }
   }
}
