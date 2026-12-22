package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.Optimization;
import com.duelsenjoyer.client.module.render.StreamerMode;
import com.duelsenjoyer.client.module.render.Crosshair;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public abstract class InGameHudMixin {
   @Inject(
      method = "extractTextureOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;F)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$overlay(GuiGraphicsExtractor var1, Identifier var2, float var3, CallbackInfo var4) {
      if (Optimization.a(var0 -> var0.f_p)) {
         var4.cancel();
      }
   }

   @Inject(
      method = "extractVignette(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/Entity;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$vignette(GuiGraphicsExtractor var1, Entity var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_t)) {
         var3.cancel();
      }
   }

   @Inject(method = "extractPortalOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V", at = @At("HEAD"), cancellable = true)
   private void ismet$portal(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_q)) {
         var3.cancel();
      }
   }

   @Inject(method = "extractConfusionOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V", at = @At("HEAD"), cancellable = true)
   private void ismet$nausea(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_r)) {
         var3.cancel();
      }
   }

   @Inject(method = "extractSpyglassOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V", at = @At("HEAD"), cancellable = true)
   private void ismet$spyglass(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_s)) {
         var3.cancel();
      }
   }

   @Inject(
      method = "extractBossOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$bossBar(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_w)) {
         var3.cancel();
      }
   }

   @Inject(
      method = "extractScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$scoreboard(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (Optimization.a(var0 -> var0.f_x) || StreamerMode.c()) {
         var3.cancel();
      }
   }

   @Inject(
      method = "extractCrosshair(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void ismet$crosshair(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (Crosshair.a()) {
         var3.cancel();
      }
   }
}
