package com.duelsenjoyer.client.module.combat;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class SpearAntiMace extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Double> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private Player f_r;
   private int f_s;
   private boolean f_t;
   private boolean f_u;
   private int f_v = -1;
   private int f_w = -1;
   private long f_x;
   private final Object f_y = new Object();

   public SpearAntiMace() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "spear-anti-mace",
         "Spear Anti Mace",
         "Points your spear at a mace player who is in the air above you and keeps it on him: he falls into it with his own speed."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_m = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("detect-range")
            .c("Detect Range")
            .d("How far away (sideways) a player in the air above you may be.")
            .a(Double.valueOf(8.0))
            .a(3.0, 16.0)
            .b(3.0, 16.0)
            .a(1)
            .c()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("min-height")
            .c("Min Height")
            .d("How many blocks above your feet he has to be.")
            .a(Double.valueOf(2.0))
            .a(0.5, 10.0)
            .b(0.5, 10.0)
            .a(1)
            .c()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("only-mace").c("Only Mace Holders").d("Only players holding a mace.").a(true).a());
      this.f_p = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("swap-back").c("Swap Back").d("Switches back to your item afterwards.").a(true).a());
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hints")
            .c("Hints")
            .d("Short message above the hotbar when it cannot work (no spear, shield or food in use).")
            .a(true)
            .a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_r = null;
      this.f_t = false;
   }

   @Override
   public void h() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null && this.f_a.gameMode != null && var2.isAlive()) {
         boolean var3 = this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen;
         Player var4 = var3 && (var2.onGround() || this.f_t) && !var2.isPassenger() ? this.a(var2) : null;
         if (var4 != null) {
            this.f_r = var4;
            this.f_s = 0;
         } else if (this.f_r != null && ++this.f_s > 4) {
            this.f_r = null;
         }

         if (this.f_r == null) {
            this.a();
         } else {
            this.a(var2, this.f_r);
         }
      } else {
         this.a();
      }
   }

   private Player a(LocalPlayer var1) {
      Player var2 = null;
      double var3 = 1.7976931348623157E308;
      double var5 = this.f_m.get();

      for (Player var8 : this.f_a.level.players()) {
         if (var8 != var1
            && !var8.onGround()
            && !var8.isInWater()
            && !var8.isPassenger()
            && CrystalHelper.a(var8, com.duelsenjoyer.client.util.FriendsManager.I_a.AURA, true, false, false, true)
            && (!this.f_o.get() || var8.getMainHandItem().is(Items.MACE))) {
            double var9 = var8.getY() - var1.getY();
            double var11 = var8.getX() - var1.getX();
            double var13 = var8.getZ() - var1.getZ();
            double var15 = Math.sqrt(var11 * var11 + var13 * var13);
            if (!(var9 < (var8 == this.f_r ? 0.0 : this.f_n.get())) && !(var15 > var5)) {
               double var17 = var15 + var9;
               if (var17 < var3) {
                  var3 = var17;
                  var2 = var8;
               }
            }
         }
      }

      return var2;
   }

   private void a(LocalPlayer var1, Player var2) {
      int var3 = com.duelsenjoyer.client.util.WeaponUtil.a(var1, 0, false);
      if (var3 < 0) {
         this.a("Spear Anti Mace: no spear in your hotbar");
         this.a();
      } else {
         ItemStack var4 = var1.getInventory().getItem(var3);
         Vec3 var5 = com.duelsenjoyer.client.util.WeaponUtil.a(var2);
         Vec3 var6 = var2.getBoundingBox().move(var5).getCenter();
         if (var1.isUsingItem() && com.duelsenjoyer.client.util.WeaponUtil.a(var1.getUseItem())) {
            com.duelsenjoyer.client.util.RotationUtil.a(this.f_y, com.duelsenjoyer.client.util.RotationUtil.a(var6), 90, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.b(true), 3);
         }

         if (this.f_t) {
            if (var1.isUsingItem() && var1.getInventory().getSelectedSlot() == this.f_v && com.duelsenjoyer.client.util.WeaponUtil.a(var1.getMainHandItem())) {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 30, 5);
               int var8 = com.duelsenjoyer.client.util.WeaponUtil.c(var4) == null
                  ? 0
                  : com.duelsenjoyer.client.util.WeaponUtil.d(var4)
                     + com.duelsenjoyer.client.util.WeaponUtil.c(var4).damageConditions().map(var0 -> var0.maxDurationTicks()).orElse(0);
               if (var8 > 0 && var1.getTicksUsingItem() >= var8 - 1) {
                  this.b(var1);
               }
            } else {
               this.a();
            }
         } else if (var1.isUsingItem()) {
            if (!com.duelsenjoyer.client.util.WeaponUtil.a(var1.getUseItem())) {
               this.a("Spear Anti Mace: you are using something else (shield / food)");
            }
         } else if (com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 30, 5)) {
            int var7 = var1.getInventory().getSelectedSlot();
            if (var7 != var3) {
               this.f_w = var7;
               com.duelsenjoyer.client.util.InventoryUtil.a(var3);
            }

            this.f_v = var3;
            this.f_a.gameMode.useItem(var1, InteractionHand.MAIN_HAND);
            if (var1.isUsingItem()) {
               this.f_t = true;
               if (!this.f_u) {
                  com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyUse, true);
                  this.f_u = true;
               }
            }
         }
      }
   }

   private void b(LocalPlayer var1) {
      if (this.f_u) {
         this.f_u = false;
         com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyUse, AutoShoot.a());
      }

      if (var1.isUsingItem() && this.f_a.gameMode != null) {
         this.f_a.gameMode.releaseUsingItem(var1);
      }

      this.f_t = false;
   }

   private void a() {
      LocalPlayer var1 = this.f_a.player;
      if (this.f_t || this.f_u) {
         if (var1 != null) {
            this.b(var1);
         } else {
            this.f_t = false;
            this.f_u = false;
         }
      }

      if (var1 != null && this.f_p.get() && this.f_w >= 0 && this.f_v >= 0 && var1.getInventory().getSelectedSlot() == this.f_v) {
         com.duelsenjoyer.client.util.InventoryUtil.a(this.f_w);
      }

      if (this.f_v >= 0 || this.f_w >= 0) {
         com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
      }

      this.f_w = -1;
      this.f_v = -1;
      this.f_r = null;
      com.duelsenjoyer.client.util.RotationUtil.a(this.f_y);
   }

   private void a(String var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_q.get() && var2 - this.f_x >= 2000L && this.f_a.gui != null) {
         this.f_x = var2;
         this.f_a.gui.hud.setOverlayMessage(Component.literal(com.duelsenjoyer.client.Lang.a(var1)).withStyle(ChatFormatting.GOLD), false);
      }
   }
}
