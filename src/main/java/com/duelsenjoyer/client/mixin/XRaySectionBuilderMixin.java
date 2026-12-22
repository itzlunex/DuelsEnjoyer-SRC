package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.XRay;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.minecraft.client.renderer.SectionBufferBuilderPack;
import net.minecraft.client.renderer.chunk.RenderSectionRegion;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.client.renderer.chunk.SectionCompiler.Results;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SectionCompiler.class)
public abstract class XRaySectionBuilderMixin {
   @Inject(method = "compile", at = @At("HEAD"))
   private void duelsenjoyer$xrayBegin(
      SectionPos var1, RenderSectionRegion var2, VertexSorting var3, SectionBufferBuilderPack var4, CallbackInfoReturnable<Results> var5
   ) {
      XRay.a();
   }

   @Inject(method = "compile", at = @At("RETURN"))
   private void duelsenjoyer$xrayEnd(
      SectionPos var1, RenderSectionRegion var2, VertexSorting var3, SectionBufferBuilderPack var4, CallbackInfoReturnable<Results> var5
   ) {
      XRay.b();
   }
}
