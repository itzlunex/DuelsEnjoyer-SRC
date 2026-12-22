package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.a.C_ag;
import com.duelsenjoyer.client.d.a.C_ak;
import com.duelsenjoyer.client.g.C_ah;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftClientCombatMixin {
   @Shadow
   public HitResult hitResult;
   @Shadow
   public Entity crosshairPickEntity;
   @Unique
   private HitResult duelsenjoyer$savedTarget;
   @Unique
   private Entity duelsenjoyer$savedEntity;
   @Unique
   private boolean duelsenjoyer$swapped;

   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$redirectAttack(CallbackInfoReturnable<Boolean> var1) {
      this.duelsenjoyer$swapped = false;

      C_ag.I_d var2;
      try {
         var2 = C_ag.a(this.hitResult);
      } catch (Throwable var4) {
         C_ah.a("SilentAim.redirect", var4);
         return;
      }

      if (var2 != null) {
         if (var2.b()) {
            C_ak.a(false);
            var1.setReturnValue(false);
         } else if (var2.a() != null) {
            this.duelsenjoyer$savedTarget = this.hitResult;
            this.duelsenjoyer$savedEntity = this.crosshairPickEntity;
            this.duelsenjoyer$swapped = true;
            this.hitResult = var2.a();
            this.crosshairPickEntity = var2.a().getEntity();
         }
      }
   }

   @Inject(method = "startAttack", at = @At("RETURN"))
   private void duelsenjoyer$restoreAttack(CallbackInfoReturnable<Boolean> var1) {
      if (this.duelsenjoyer$swapped) {
         this.duelsenjoyer$swapped = false;
         this.hitResult = this.duelsenjoyer$savedTarget;
         this.crosshairPickEntity = this.duelsenjoyer$savedEntity;
         this.duelsenjoyer$savedTarget = null;
         this.duelsenjoyer$savedEntity = null;
      }
   }
}
