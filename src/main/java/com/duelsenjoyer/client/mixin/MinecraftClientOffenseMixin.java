package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.combat.AnchorMacro;
import com.duelsenjoyer.client.module.combat.NoHitDelay;
import com.duelsenjoyer.client.module.combat.CrystalHelper;
import com.duelsenjoyer.client.module.combat.WallHits;
import com.duelsenjoyer.client.module.combat.WebHit;
import com.duelsenjoyer.client.module.combat.AutoLever;
import com.duelsenjoyer.client.module.combat.ExtendedReach;
import com.duelsenjoyer.client.module.utility.AntiArmorstand;
import com.duelsenjoyer.client.module.utility.AutoMace;
import com.duelsenjoyer.client.module.player.NoEntityInteract;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.TimerUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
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
      InventoryUtil.f();

      try {
         boolean var2 = WebHit.a(this.hitResult) != null && TimerUtil.a(Minecraft.getInstance().player) < 0;
         if (!var2 && WallHits.a(this.hitResult) || this.missTime <= 0 && ExtendedReach.a(this.hitResult)) {
            var1.setReturnValue(true);
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("SpearClick", var3);
      }
   }

   @Inject(method = "startAttack", at = @At("HEAD"))
   private void duelsenjoyer$offenseAttackHead(CallbackInfoReturnable<Boolean> var1) {
      this.duelsenjoyer$wallSwapped = false;
      CrystalHelper.a(true);

      try {
         if (NoHitDelay.a()) {
            this.missTime = 0;
         }

         EntityHitResult var2 = WebHit.a(this.hitResult);
         if (var2 == null) {
            var2 = WallHits.b(this.hitResult);
         }

         if (var2 == null) {
            var2 = AutoMace.a(this.hitResult);
         }

         if (var2 != null) {
            this.duelsenjoyer$wallSavedTarget = this.hitResult;
            this.duelsenjoyer$wallSavedEntity = this.crosshairPickEntity;
            this.duelsenjoyer$wallSwapped = true;
            this.hitResult = var2;
            this.crosshairPickEntity = var2.getEntity();
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("WallHits.redirect", var3);
      }
   }

   @Inject(method = "startAttack", at = @At("RETURN"))
   private void duelsenjoyer$offenseAttackReturn(CallbackInfoReturnable<Boolean> var1) {
      CrystalHelper.a(false);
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
      this.duelsenjoyer$keepCharge = NoHitDelay.b();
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
         InventoryUtil.f();
         AutoMace.c();
      } catch (Throwable var5) {
         ErrorLogUtil.a("giveBack", var5);
      }

      try {
         BlockHitResult var2 = NoEntityInteract.a(this.hitResult);
         if (var2 != null) {
            this.duelsenjoyer$useSavedTarget = this.hitResult;
            this.duelsenjoyer$useSavedEntity = this.crosshairPickEntity;
            this.duelsenjoyer$useSwapped = true;
            this.hitResult = var2;
            this.crosshairPickEntity = null;
         }
      } catch (Throwable var4) {
         ErrorLogUtil.a("NoEntityInteract.useRedirect", var4);
      }

      try {
         if (AntiArmorstand.a(this.hitResult) || AnchorMacro.a(this.hitResult) || com.duelsenjoyer.client.module.combat.AutoCrystal.a(this.hitResult)) {
            this.duelsenjoyer$restoreUseTarget();
            var1.cancel();
            return;
         }
      } catch (Throwable var6) {
         ErrorLogUtil.a("doItemUse takeover", var6);
      }

      try {
         if (AutoLever.a(this.hitResult)) {
            this.duelsenjoyer$restoreUseTarget();
            var1.cancel();
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("AutoLever.onItemUse", var3);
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
         if (com.duelsenjoyer.client.util.pathing.PathingA.c()) {
            var2.cancel();
            return;
         }
      } catch (Throwable var5) {
         ErrorLogUtil.a("BotInput.consumeBreaking", var5);
      }

      if (NoHitDelay.a() && this.missTime > 0) {
         this.missTime = 0;
      }

      boolean var3;
      try {
         var3 = var1 && (WallHits.c(this.hitResult) || WebHit.c(this.hitResult) || AutoMace.d(this.hitResult) || ExtendedReach.b(this.hitResult));
      } catch (Throwable var6) {
         ErrorLogUtil.a("WallHits.blocksMining", var6);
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
