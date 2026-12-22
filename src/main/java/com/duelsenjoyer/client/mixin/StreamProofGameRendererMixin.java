package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.streamproof.StreamProofB;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class StreamProofGameRendererMixin {
   @Inject(method = "extract(Lnet/minecraft/client/DeltaTracker;Z)V", at = @At("HEAD"))
   private void duelsenjoyer$streamProofBegin(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      StreamProofB.a();
   }

   @WrapOperation(method = "render()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V"))
   private void duelsenjoyer$streamProofGui(GuiRenderer var1, Operation<Void> var2) {
      var2.call(new Object[]{var1});
      StreamProofB.a(var1, ((GameRenderer)(Object)this).gameRenderState().guiRenderState);
   }
}
