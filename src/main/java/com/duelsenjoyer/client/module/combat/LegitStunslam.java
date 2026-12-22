package com.duelsenjoyer.client.module.combat;

import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public final class LegitStunslam extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<LegitStunslam.I_a> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<LegitStunslam.I_b> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.RangeSetting f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private LegitStunslam.I_c f_s = LegitStunslam.I_c.IDLE;
   private LivingEntity f_t;
   private int f_u = -1;
   private long f_v;
   private long f_w;
   private long f_x;
   private boolean f_y;
   private long f_z;

   public LegitStunslam() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "legit-stunslam",
         "Legit Stun Slam",
         "Stun slams like a real player: while you fall onto a shielding enemy it switches to the axe early, breaks the shield, switches to the mace and smashes right before you land. One step per tick, every switch visible."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description("Auto = the axe hits as soon as your crosshair is on him. On Click = the axe hit is your own click; the mace follows by itself."))
               .defaultValue(LegitStunslam.I_a.Auto))
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("switch-height")
            .title("Axe Switch Height")
            .description(
               "Switches to the axe once you are at most this many blocks above the shielding enemy while falling (earlier = calmer, like a player getting ready)."
            )
            .defaultValue(Double.valueOf(20.0))
            .range(2.0, 40.0)
            .sliderRange(2.0, 40.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("after-slam"))
                     .title("After Slam"))
                  .description("Switch Back = goes back to the item you held before (one tick later). Keep Mace = the mace stays in your hand."))
               .defaultValue(LegitStunslam.I_b.SwitchBack))
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-when-falling")
            .title("Only When Falling")
            .description("Only while you are in the air (the mace hit becomes a smash once you fell more than 1.5 blocks). Off = also on the ground.")
            .defaultValue(true)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("reaction-delay")
            .title("Reaction Delay")
            .description("Human reaction time before the axe hit once he is on your crosshair, random inside the span. Cut short when you would land first.")
            .defaultValue(40.0, 110.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 300.0)
            .unit("ms")
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("fallback-same-tick")
            .title("Same-Tick Fallback")
            .description(
               "If you would land before the steps can be done one tick apart, the rest goes out in the last tick (less legit, but the slam still lands). Off = the slam is skipped then."
            )
            .defaultValue(true)
            .build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.a();
   }

   @Override
   public void onDeactivate() {
      if (this.mc.player != null) {
         this.b(this.mc.player);
      }

      this.a();
   }

   private void a() {
      this.f_s = LegitStunslam.I_c.IDLE;
      this.f_t = null;
      this.f_u = -1;
      com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
      this.f_z = 0L;
   }

   @com.duelsenjoyer.client.event.EventHandler(priority = 200)
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      if (!this.f_y && !CrystalHelper.a() && this.f_m.get() == LegitStunslam.I_a.OnClick && this.f_s == LegitStunslam.I_c.AXE_READY) {
         LocalPlayer var2 = this.mc.player;
         if (var2 != null && var1.f_a == this.f_t) {
            if (CrystalHelper.a(var2.getMainHandItem()) > 0.0F) {
               this.b();
            } else {
               var1.cancel();
               this.f_z = com.duelsenjoyer.client.util.InventoryUtil.b() + 4L;
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 == null
         || this.mc.level == null
         || this.mc.gameMode == null
         || !var2.isAlive()
         || var2.isSpectator()
         || this.mc.gui.screen() != null && !(this.mc.gui.screen() instanceof ChatScreen)) {
         if (var2 != null && var2.isAlive() && this.f_s != LegitStunslam.I_c.IDLE) {
            this.f_s = LegitStunslam.I_c.BACK;
         } else {
            this.a();
         }
      } else {
         long var3 = com.duelsenjoyer.client.util.InventoryUtil.b();
         if (this.f_s != LegitStunslam.I_c.IDLE && !com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 35, 2)) {
            this.a();
         } else {
            switch (this.f_s) {
               case IDLE:
                  this.a(var2, var3);
                  break;
               case AXE_READY:
                  this.b(var2, var3);
                  break;
               case MACE_SELECT:
                  this.c(var2, var3);
                  break;
               case MACE_HIT:
                  this.d(var2, var3);
                  break;
               case BACK:
                  this.a(var2);
            }
         }
      }
   }

   private void a(LocalPlayer var1, long var2) {
      if (System.currentTimeMillis() >= this.f_x && !var1.isUsingItem()) {
         int var4 = h(var1);
         int var5 = i(var1);
         if (var4 >= 0 && var5 >= 0) {
            Player var6 = this.e(var1);
            if (var6 != null) {
               if (com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 35, 2)) {
                  this.f_t = var6;
                  int var7 = var1.getInventory().getSelectedSlot();
                  this.f_u = com.duelsenjoyer.client.util.CombatTimingUtil.a(var7, var4);
                  if (var7 != var4) {
                     com.duelsenjoyer.client.util.InventoryUtil.a(var4);
                  }

                  this.f_s = LegitStunslam.I_c.AXE_READY;
                  this.f_w = var2;
                  this.f_v = 0L;
               }
            }
         }
      }
   }

   private void b(LocalPlayer var1, long var2) {
      LivingEntity var4 = this.f_t;
      int var5 = h(var1);
      boolean var6 = g(var1);
      if (var4 != null && var4.isAlive() && var5 >= 0 && i(var1) >= 0 && (!this.f_p.get() || var6)) {
         if (!CrystalHelper.a(var4)) {
            if (!this.c(var1, var4) && !this.b(var1, var4)) {
               this.d(var1);
            } else {
               this.f_s = LegitStunslam.I_c.MACE_SELECT;
               this.c(var1, var2);
            }
         } else if (!this.b(var1, var4)) {
            this.d(var1);
         } else if (var1.getInventory().getSelectedSlot() != var5) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var5);
         } else if (this.c(var1, var4) && this.d(var1, var4)) {
            long var7 = System.currentTimeMillis();
            if (this.f_v == 0L) {
               this.f_v = var7 + Math.round(this.f_q.randomDouble());
            }

            int var9 = var6 ? a(var1, 80) : 80;
            boolean var10 = var6 && var9 <= 1 || !this.e(var1, var4);
            if (var7 >= this.f_v || var10) {
               if (this.f_m.get() != LegitStunslam.I_a.OnClick || var2 <= this.f_z || var10) {
                  if (!var6 || var9 != 0) {
                     this.a(var1, var4);
                     this.b();
                  } else if (!this.f_r.get()) {
                     this.d(var1);
                  } else {
                     this.a(var1, var4);
                     int var11 = i(var1);
                     com.duelsenjoyer.client.util.InventoryUtil.a(var11);
                     this.a(var1, var4);
                     this.c(var1);
                  }
               }
            }
         } else {
            this.f_v = 0L;
         }
      } else {
         this.d(var1);
      }
   }

   private void b() {
      this.f_s = LegitStunslam.I_c.MACE_SELECT;
      this.f_w = com.duelsenjoyer.client.util.InventoryUtil.b();
      this.f_z = 0L;
   }

   private void c(LocalPlayer var1, long var2) {
      LivingEntity var4 = this.f_t;
      int var5 = i(var1);
      if (var4 == null || !var4.isAlive() || var5 < 0) {
         this.d(var1);
      } else if (var2 != this.f_w) {
         com.duelsenjoyer.client.util.CombatTimingUtil.a(var1.getInventory().getSelectedSlot(), var5);
         com.duelsenjoyer.client.util.InventoryUtil.a(var5);
         this.f_s = LegitStunslam.I_c.MACE_HIT;
         this.f_w = var2;
         boolean var6 = g(var1);
         if (var6 && a(var1, 80) == 0 && this.f_r.get() && this.c(var1, var4)) {
            this.a(var1, var4);
            this.c(var1);
         }
      }
   }

   private void d(LocalPlayer var1, long var2) {
      LivingEntity var4 = this.f_t;
      int var5 = i(var1);
      if (var4 != null && var4.isAlive() && var5 >= 0) {
         if (var1.getInventory().getSelectedSlot() != var5) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var5);
            this.f_w = var2;
         } else if (var2 != this.f_w || g(var1) && a(var1, 80) == 0 && this.f_r.get()) {
            boolean var6 = g(var1);
            int var7 = var6 ? a(var1, 80) : 0;
            if (!this.c(var1, var4)) {
               if (!var6 || var1.onGround()) {
                  this.d(var1);
               }
            } else {
               boolean var8 = !this.e(var1, var4);
               boolean var9 = var1.fallDistance > 1.5199999809265137;
               if (!var6 || var7 <= 0 || var8 || !var9 && !this.f_p.get()) {
                  this.a(var1, var4);
                  this.c(var1);
               }
            }
         }
      } else {
         this.d(var1);
      }
   }

   private void a(LocalPlayer var1) {
      this.b(var1);
      this.a();
   }

   private void b(LocalPlayer var1) {
      int var2 = var1.getInventory().getSelectedSlot();
      if (this.f_s != LegitStunslam.I_c.IDLE
         && this.f_u >= 0
         && this.f_u <= 8
         && this.f_u != var2
         && this.f_o.get() == LegitStunslam.I_b.SwitchBack
         && (var2 == h(var1) || var2 == i(var1))) {
         com.duelsenjoyer.client.util.InventoryUtil.a(this.f_u);
      }
   }

   private void c(LocalPlayer var1) {
      this.f_x = System.currentTimeMillis() + 350L;
      boolean var2 = this.f_o.get() == LegitStunslam.I_b.SwitchBack && this.f_u >= 0 && this.f_u != i(var1);
      int var3 = this.f_u;
      this.a();
      if (var2) {
         this.f_u = var3;
         this.f_s = LegitStunslam.I_c.BACK;
      }
   }

   private void d(LocalPlayer var1) {
      this.b(var1);
      this.a();
   }

   private void a(LocalPlayer var1, LivingEntity var2) {
      this.f_y = true;

      try {
         CrystalHelper.a(() -> {
            this.mc.gameMode.attack(var1, var2);
            com.duelsenjoyer.client.util.EntityUtil.a(var1);
         });
      } finally {
         this.f_y = false;
      }
   }

   private Player e(LocalPlayer var1) {
      boolean var2 = g(var1);
      if (this.f_p.get() && !var2) {
         return null;
      }

      Player var3 = null;
      double var4 = 1.7976931348623157E308;

      for (Player var7 : this.mc.level.players()) {
         if (var7 != var1 && var7.isAlive() && CrystalHelper.a(var7, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, true, false, false, true) && CrystalHelper.a(var7)) {
            boolean var8;
            if (var2 && var1.getDeltaMovement().y < 0.0) {
               double var9 = var1.getY() - var7.getBoundingBox().maxY;
               double var11 = Math.hypot(var7.getX() - var1.getX(), var7.getZ() - var1.getZ());
               var8 = var9 <= this.f_n.get() && var9 > -1.5 && var11 <= 3.5 + Math.max(0.0, var9) * 0.25;
            } else {
               var8 = this.c(var1, var7) && this.d(var1, var7);
            }

            if (var8) {
               double var13 = this.f(var1, var7);
               if (var13 < var4) {
                  var4 = var13;
                  var3 = var7;
               }
            }
         }
      }

      return var3;
   }

   private boolean b(LocalPlayer var1, LivingEntity var2) {
      double var3 = var1.getY() - var2.getBoundingBox().maxY;
      double var5 = Math.hypot(var2.getX() - var1.getX(), var2.getZ() - var1.getZ());
      return this.c(var1, var2) || var3 <= this.f_n.get() + 2.0 && var3 > -2.0 && var5 <= 4.5 + Math.max(0.0, var3) * 0.25;
   }

   private boolean c(LocalPlayer var1, LivingEntity var2) {
      return this.f(var1, var2) <= this.f(var1);
   }

   private boolean d(LocalPlayer var1, LivingEntity var2) {
      if (this.mc.hitResult instanceof EntityHitResult var3 && var3.getEntity() == var2) {
         return true;
      } else {
         Vec3 var5 = var1.getEyePosition();
         AABB var6 = var2.getBoundingBox().inflate(0.25);
         return var6.contains(var5) || var6.clip(var5, var5.add(var1.getViewVector(1.0F).scale(this.f(var1) + 0.6))).isPresent();
      }
   }

   private boolean e(LocalPlayer var1, LivingEntity var2) {
      Vec3 var3 = var1.getEyePosition().add(var1.getDeltaMovement());
      Vec3 var4 = new Vec3(var2.getX() - var2.xo, var2.getY() - var2.yo, var2.getZ() - var2.zo);
      double var5 = Math.sqrt(var2.getBoundingBox().move(var4).distanceToSqr(var3));
      return var5 <= this.f(var1) - 0.05;
   }

   private double f(LocalPlayer var1) {
      return var1.entityInteractionRange();
   }

   private double f(LocalPlayer var1, LivingEntity var2) {
      return Math.sqrt(var2.getBoundingBox().distanceToSqr(var1.getEyePosition()));
   }

   private static boolean g(LocalPlayer var0) {
      return !var0.onGround() && !var0.isFallFlying() && !var0.isPassenger() && !var0.getAbilities().flying && !var0.isInWater() && !var0.onClimbable();
   }

   static int a(LocalPlayer var0, int var1) {
      if (var0.onGround()) {
         return 0;
      }

      Vec3 var2 = var0.getDeltaMovement();
      AABB var3 = var0.getBoundingBox();
      double var4 = var2.x;
      double var6 = var2.y;
      double var8 = var2.z;
      double var10 = var0.getGravity();

      for (int var12 = 0; var12 < var1; var12++) {
         Vec3 var13 = Entity.collideBoundingBox(var0, new Vec3(var4, var6, var8), var3, var0.level(), List.of());
         if (var6 < 0.0 && var13.y - var6 > 1.0E-5) {
            return var12;
         }

         var3 = var3.move(var13);
         var4 = var13.x;
         var8 = var13.z;
         var6 = (var13.y - var10) * 0.98;
         var4 *= 0.91;
         var8 *= 0.91;
      }

      return var1;
   }

   private static int h(LocalPlayer var0) {
      int var1 = var0.getInventory().getSelectedSlot();
      if (CrystalHelper.a(var0.getInventory().getItem(var1)) > 0.0F) {
         return var1;
      }

      for (int var2 = 0; var2 <= 8; var2++) {
         if (CrystalHelper.a(var0.getInventory().getItem(var2)) > 0.0F) {
            return var2;
         }
      }

      return -1;
   }

   private static int i(LocalPlayer var0) {
      for (int var1 = 0; var1 <= 8; var1++) {
         if (var0.getInventory().getItem(var1).is(Items.MACE)) {
            return var1;
         }
      }

      return -1;
   }

   public enum I_a {
      Auto,
      OnClick;
   }

   public enum I_b {
      SwitchBack,
      KeepMace;
   }

   private enum I_c {
      IDLE,
      AXE_READY,
      MACE_SELECT,
      MACE_HIT,
      BACK;
   }
}
