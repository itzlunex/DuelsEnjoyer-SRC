package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.streamproof.StreamProofB;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public abstract class StreamProofGuiMixin {
   @WrapOperation(
      method = "extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractRenderStateWithTooltipAndSubtitles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )
   )
   private void duelsenjoyer$streamProofScreen(Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      if (!StreamProofB.a(var1, var3, var4, var5)) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @WrapOperation(
      method = "extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;applyCursor(Lcom/mojang/blaze3d/platform/Window;)V")
   )
   private void duelsenjoyer$streamProofCursor(GuiGraphicsExtractor var1, Window var2, Operation<Void> var3) {
      var3.call(new Object[]{StreamProofB.a(var1), var2});
   }
}
