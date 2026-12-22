package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.a.C_a;
import com.duelsenjoyer.client.d.a.C_ab;
import com.duelsenjoyer.client.d.a.C_ak;
import com.duelsenjoyer.client.d.a.C_ao;
import com.duelsenjoyer.client.d.a.C_aq;
import com.duelsenjoyer.client.d.a.C_h;
import com.duelsenjoyer.client.d.a.C_s;
import com.duelsenjoyer.client.d.b.C_c;
import com.duelsenjoyer.client.d.b.C_e;
import com.duelsenjoyer.client.d.e.C_m;
import com.duelsenjoyer.client.g.C_ah;
import com.duelsenjoyer.client.g.C_ap;
import com.duelsenjoyer.client.g.C_v;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftClientOffenseMixin {
   @Shadow
   @Nullable
   public HitResult hitResult;
   @Shadow
   @Nullable
   public Entity crosshairPickEntity;
   @Shadow
   private int missTime;
   @Shadow
   @Nullable
   public MultiPlayerGameMode gameMode;
   @Unique
   private HitResult duelsenjoyer$wallSavedTarget;
   @Unique
   private Entity duelsenjoyer$wallSavedEntity;
   @Unique
   private boolean duelsenjoyer$wallSwapped;
   @Unique
   private boolean duelsenjoyer$keepCharge;
   @Unique
   private HitResult duelsenjoyer$useSavedTarget;
   @Unique
   private Entity duelsenjoyer$useSavedEntity;
   @Unique
   private boolean duelsenjoyer$useSwapped;

   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$spearClick(CallbackInfoReturnable<Boolean> var1) {
      C_v.f();

      try {
         boolean var2 = C_aq.a(this.hitResult) != null && C_ap.a(Minecraft.getInstance().player) < 0;
         if (!var2 && C_ao.a(this.hitResult) || this.missTime <= 0 && C_s.a(this.hitResult)) {
            var1.setReturnValue(true);
         }
      } catch (Throwable var3) {
         C_ah.a("SpearClick", var3);
      }
   }

   @Inject(method = "startAttack", at = @At("HEAD"))
   private void duelsenjoyer$offenseAttackHead(CallbackInfoReturnable<Boolean> var1) {
      this.duelsenjoyer$wallSwapped = false;
      C_ak.a(true);

      try {
         if (C_ab.a()) {
            this.missTime = 0;
         }

         EntityHitResult var2 = C_aq.a(this.hitResult);
         if (var2 == null) {
            var2 = C_ao.b(this.hitResult);
         }

         if (var2 == null) {
            var2 = C_e.a(this.hitResult);
         }

         if (var2 != null) {
            this.duelsenjoyer$wallSavedTarget = this.hitResult;
            this.duelsenjoyer$wallSavedEntity = this.crosshairPickEntity;
            this.duelsenjoyer$wallSwapped = true;
            this.hitResult = var2;
            this.crosshairPickEntity = var2.getEntity();
         }
      } catch (Throwable var3) {
         C_ah.a("WallHits.redirect", var3);
      }
   }

   @Inject(method = "startAttack", at = @At("RETURN"))
   private void duelsenjoyer$offenseAttackReturn(CallbackInfoReturnable<Boolean> var1) {
      C_ak.a(false);
      if (this.duelsenjoyer$wallSwapped) {
         this.duelsenjoyer$wallSwapped = false;
         this.hitResult = this.duelsenjoyer$wallSavedTarget;
         this.crosshairPickEntity = this.duelsenjoyer$wallSavedEntity;
         this.duelsenjoyer$wallSavedTarget = null;
         this.duelsenjoyer$wallSavedEntity = null;
      }
   }

   @Redirect(method = "startAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;resetAttackStrengthTicker()V"))
   private void duelsenjoyer$missChargeReset(LocalPlayer var1) {
      this.duelsenjoyer$keepCharge = C_ab.b();
      if (!this.duelsenjoyer$keepCharge) {
         var1.resetAttackStrengthTicker();
      }
   }

   @Redirect(
      method = "startAttack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V")
   )
   private void duelsenjoyer$missPunch(ClientPacketListener var1, Packet<?> var2) {
      boolean var3 = this.duelsenjoyer$keepCharge;
      this.duelsenjoyer$keepCharge = false;
      if (!var3) {
         var1.send(var2);
      }
   }

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$leverReplace(CallbackInfo var1) {
      this.duelsenjoyer$useSwapped = false;

      try {
         C_v.f();
         C_e.c();
      } catch (Throwable var5) {
         C_ah.a("giveBack", var5);
      }

      try {
         BlockHitResult var2 = C_m.a(this.hitResult);
         if (var2 != null) {
            this.duelsenjoyer$useSavedTarget = this.hitResult;
            this.duelsenjoyer$useSavedEntity = this.crosshairPickEntity;
            this.duelsenjoyer$useSwapped = true;
            this.hitResult = var2;
            this.crosshairPickEntity = null;
         }
      } catch (Throwable var4) {
         C_ah.a("NoEntityInteract.useRedirect", var4);
      }

      try {
         if (C_c.a(this.hitResult) || C_a.a(this.hitResult) || com.duelsenjoyer.client.d.a.C_e.a(this.hitResult)) {
            this.duelsenjoyer$restoreUseTarget();
            var1.cancel();
            return;
         }
      } catch (Throwable var6) {
         C_ah.a("doItemUse takeover", var6);
      }

      try {
         if (C_h.a(this.hitResult)) {
            this.duelsenjoyer$restoreUseTarget();
            var1.cancel();
         }
      } catch (Throwable var3) {
         C_ah.a("AutoLever.onItemUse", var3);
      }
   }

   @Unique
   private void duelsenjoyer$restoreUseTarget() {
      if (this.duelsenjoyer$useSwapped) {
         this.duelsenjoyer$useSwapped = false;
         this.hitResult = this.duelsenjoyer$useSavedTarget;
         this.crosshairPickEntity = this.duelsenjoyer$useSavedEntity;
         this.duelsenjoyer$useSavedTarget = null;
         this.duelsenjoyer$useSavedEntity = null;
      }
   }

   @Inject(method = "startUseItem", at = @At("RETURN"))
   private void duelsenjoyer$itemUseReturn(CallbackInfo var1) {
      this.duelsenjoyer$restoreUseTarget();
   }

   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   private void duelsenjoyer$wallHitsNoMining(boolean var1, CallbackInfo var2) {
      try {
         if (com.duelsenjoyer.client.g.b.C_a.c()) {
            var2.cancel();
            return;
         }
      } catch (Throwable var5) {
         C_ah.a("BotInput.consumeBreaking", var5);
      }

      if (C_ab.a() && this.missTime > 0) {
         this.missTime = 0;
      }

      boolean var3;
      try {
         var3 = var1 && (C_ao.c(this.hitResult) || C_aq.c(this.hitResult) || C_e.d(this.hitResult) || C_s.b(this.hitResult));
      } catch (Throwable var6) {
         C_ah.a("WallHits.blocksMining", var6);
         return;
      }

      if (var3) {
         if (this.gameMode != null) {
            this.gameMode.stopDestroyBlock();
         }

         var2.cancel();
      }
   }
}
