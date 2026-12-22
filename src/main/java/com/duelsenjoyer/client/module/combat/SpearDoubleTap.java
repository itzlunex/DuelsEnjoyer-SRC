package com.duelsenjoyer.client.module.combat;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SpearDoubleTap extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 4.0;
   private static final com.duelsenjoyer.client.util.RotationUtil.I_f f_n = com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.b(true);
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private LivingEntity f_s;
   private double f_t;
   private double f_u;
   private long f_v;
   private long f_w;
   private volatile int f_x = -1;

   public SpearDoubleTap() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "spear-double-tap",
         "Spear Double Tap",
         "Hold right click with the spear: it aims at the enemy, the spear hits, and right after it the mace from your hotbar hits too. Only when you fall 4 blocks or more. Needs Auto Mace with its option Double Tap turned on."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("silent-aim")
            .c("Silent Aim")
            .d("While you charge the spear (hold right click), your server head is kept on the nearest enemy, so the spear hits him. The camera does not move.")
            .a(true)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("aim-range")
            .c("Aim Range")
            .d("Silent aim picks enemies this close (blocks, to his hitbox). The spear itself hits at 2 to 4.5 blocks.")
            .a(Double.valueOf(6.5))
            .a(3.0, 10.0)
            .b(3.0, 10.0)
            .a(1)
            .a(this.f_o::get)
            .c()
      );
      this.f_q = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("mobs").c("Mobs").d("Also works on mobs.").a(false).a());
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hints")
            .c("Hints")
            .d("Short message above the hotbar when something is missing (Auto Mace, mace).")
            .a(true)
            .a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_s = null;
      this.f_x = -1;
   }

   @Override
   public void h() {
      com.duelsenjoyer.client.util.RotationUtil.a(this);
      this.f_s = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundDamageEventPacket var2
         && this.f_a.player != null
         && var2.sourceCauseId() == this.f_a.player.getId()
         && var2.sourceType().is(DamageTypes.SPEAR)) {
         this.f_x = var2.entityId();
      }
   }

   private boolean a(LocalPlayer var1) {
      return var1 != null
         && this.f_a.level != null
         && this.f_a.gameMode != null
         && var1.isAlive()
         && (this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen);
   }

   private static boolean b(LocalPlayer var0) {
      return var0.isUsingItem() && var0.getUsedItemHand() == InteractionHand.MAIN_HAND && com.duelsenjoyer.client.util.WeaponUtil.c(var0.getUseItem()) != null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (!this.a(var2)) {
         this.f_s = null;
      } else {
         boolean var3 = b(var2);
         com.duelsenjoyer.client.module.utility.AutoMace var4 = com.duelsenjoyer.client.module.utility.AutoMace.a();
         if (var4 == null) {
            this.f_s = null;
            if (var3) {
               this.a("Spear Double Tap: turn on Auto Mace and its option Double Tap");
            }
         } else {
            if (this.f_s != null && (!this.f_s.isAlive() || this.f_s.isRemoved() || !var3 || !a(var2, this.f_s))) {
               this.f_s = null;
            }

            if (var3) {
               if (com.duelsenjoyer.client.util.WeaponUtil.a(var2) < 0) {
                  this.a("Spear Double Tap: no mace in your hotbar");
               }

               KineticWeapon var5 = com.duelsenjoyer.client.util.WeaponUtil.c(var2.getUseItem());
               if (var2.getTicksUsingItem() > var5.computeDamageUseDuration()) {
                  this.f_a.gameMode.releaseUsingItem(var2);
               }
            }

            LivingEntity var7 = this.f_s != null ? this.f_s : (var3 && this.f_o.get() ? this.c(var2) : null);
            if (var7 != null && a(var2, var7)) {
               Vec3 var6 = var7.getBoundingBox().move(com.duelsenjoyer.client.util.WeaponUtil.a(var7)).getCenter();
               com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var6), 90, f_n, 2);
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_a var1) {
      LocalPlayer var2 = this.f_a.player;
      int var3 = this.f_x;
      this.f_x = -1;
      com.duelsenjoyer.client.module.utility.AutoMace var4 = com.duelsenjoyer.client.module.utility.AutoMace.a();
      if (var4 != null && this.a(var2) && b(var2)) {
         if (var3 != -1 && this.f_a.level.getEntity(var3) instanceof LivingEntity var5 && this.a(var5)) {
            this.f_s = var5;
            this.f_u = this.f_t;
         }

         LivingEntity var11 = this.f_s != null ? this.f_s : this.c(var2);
         if (var11 != null && a(var2, var11)) {
            this.f_t = com.duelsenjoyer.client.util.WeaponUtil.a(
               var2.getUseItem(),
               com.duelsenjoyer.client.util.WeaponUtil.a(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h),
               com.duelsenjoyer.client.util.WeaponUtil.a((Entity)var2),
               com.duelsenjoyer.client.util.WeaponUtil.a(var11)
            );
            long var12 = com.duelsenjoyer.client.util.InventoryUtil.b();
            double var8 = this.d(var2);
            if (var12 >= this.f_v && var4.b() && a(var2, var11.getBoundingBox(), var8)) {
               int var10 = var4.a(var11);
               if (var10 >= 0) {
                  if (this.f_s != null && var4.a(var10) > this.f_u + 4.0 || var4.a(var11, var8)) {
                     this.f_a.gameMode.releaseUsingItem(var2);
                     com.duelsenjoyer.client.util.WeaponUtil.a(var10, var11);
                     com.duelsenjoyer.client.util.RotationUtil.a(this);
                     this.f_s = null;
                     this.f_v = var12 + 6L;
                  }
               }
            }
         }
      }
   }

   private static boolean a(LocalPlayer var0, LivingEntity var1) {
      return !var0.onGround() && !var0.isFallFlying() && var0.fallDistance > 0.0 && var0.fallDistance + Math.max(0.0, var0.getY() - var1.getY()) >= 4.0;
   }

   private static boolean a(LocalPlayer var0, AABB var1, double var2) {
      Vec3 var4 = var0.getEyePosition();
      return var1.contains(var4)
         || var1.clip(var4, var4.add(com.duelsenjoyer.client.util.RotationUtil.d(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h).scale(var2)))
            .isPresent();
   }

   private boolean a(Entity var1) {
      return CrystalHelper.a(var1, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, true, this.f_q.get(), this.f_q.get(), true);
   }

   private LivingEntity c(LocalPlayer var1) {
      Vec3 var2 = var1.getEyePosition();
      double var3 = this.f_p.get() + 3.0 * com.duelsenjoyer.client.util.WeaponUtil.a((Entity)var1).length();
      LivingEntity var5 = null;
      double var6 = var3 * var3;

      for (Entity var9 : this.f_a.level.getEntities(var1, new AABB(var2, var2).inflate(var3))) {
         if (var9 instanceof LivingEntity var10 && this.a(var10)) {
            double var11 = var10.getBoundingBox().distanceToSqr(var2);
            if (var11 <= var6) {
               var6 = var11;
               var5 = var10;
            }
         }
      }

      return var5;
   }

   private double d(LocalPlayer var1) {
      ExtendedReach var2 = com.duelsenjoyer.client.module.ModuleManager.a().a(ExtendedReach.class);
      double var3 = var1.entityInteractionRange() - 0.02;
      return var2 != null && var2.i() ? Math.max(var3, var2.b()) : var3;
   }

   private void a(String var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_r.get() && var2 - this.f_w >= 2000L && this.f_a.gui != null) {
         this.f_w = var2;
         this.f_a.gui.hud.setOverlayMessage(Component.literal(com.duelsenjoyer.client.Lang.a(var1)).withStyle(ChatFormatting.GOLD), false);
      }
   }
}
