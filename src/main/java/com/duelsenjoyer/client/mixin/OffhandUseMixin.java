package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.a.C_ac;
import com.duelsenjoyer.client.g.C_ah;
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
         if (this.player == null || !C_ac.a(this.player)) {
            return;
         }

         while (C_ac.a(this.hitResult) && this.options.keyAttack.consumeClick()) {
            this.startAttack();
         }
      } catch (Throwable var3) {
         C_ah.a("OffhandUse.attack", var3);
      }
   }
}
