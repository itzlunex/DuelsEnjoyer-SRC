package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.g.C_ah;
import com.duelsenjoyer.client.g.m.C_a;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class ShaderHandsMixin {
   @Inject(method = "submitHandsWithItems", at = @At("HEAD"))
   private void duelsenjoyer$shaderHandsBegin(CallbackInfo var1) {
      try {
         C_a.a();
      } catch (Throwable var3) {
         C_ah.a("ShaderHands.begin", var3);
      }
   }

   @Inject(method = "submitHandsWithItems", at = @At("RETURN"))
   private void duelsenjoyer$shaderHandsEnd(CallbackInfo var1) {
      try {
         C_a.b();
      } catch (Throwable var3) {
         C_ah.a("ShaderHands.end", var3);
      }
   }

   @WrapOperation(
      method = "submitHandsWithItems",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;submitArmWithItem(Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )
   )
   private void duelsenjoyer$shaderHandsHand(
      FirstPersonHandsAndItemsRenderer var1,
      PlayerRenderState var2,
      FirstPersonHandsAndItemsRenderState var3,
      float var4,
      float var5,
      InteractionHand var6,
      float var7,
      ItemStack var8,
      float var9,
      PoseStack var10,
      SubmitNodeCollector var11,
      int var12,
      Operation<Void> var13
   ) {
      SubmitNodeCollector var14 = var11;

      try {
         var14 = C_a.a(var6, var11);
      } catch (Throwable var16) {
         C_ah.a("ShaderHands.beginHand", var16);
      }

      var13.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var14, var12});
   }
}
