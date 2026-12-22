package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.combat.OffhandUse;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class OffhandUseMixin {
   @Shadow
   @Nullable
   public LocalPlayer player;
   @Shadow
   @Final
   public Options options;
   @Shadow
   @Nullable
   public HitResult hitResult;

   @Shadow
   protected abstract boolean startAttack();

   @Inject(method = "handleKeybinds", at = @At("HEAD"))
   private void duelsenjoyer$offhandUseAttack(CallbackInfo var1) {
      try {
         if (this.player == null || !OffhandUse.a(this.player)) {
            return;
         }

         while (OffhandUse.a(this.hitResult) && this.options.keyAttack.consumeClick()) {
            this.startAttack();
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("OffhandUse.attack", var3);
      }
   }
}
