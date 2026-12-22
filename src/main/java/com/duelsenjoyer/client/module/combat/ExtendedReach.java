package com.duelsenjoyer.client.module.combat;

import java.util.Optional;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class ExtendedReach extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 5.9;
   private static ExtendedReach f_n;
   private final com.duelsenjoyer.client.setting.Setting<ExtendedReach.I_b> f_o;
   private final com.duelsenjoyer.client.setting.Setting<ExtendedReach.I_a> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private long f_u;
   private final Object f_v = new Object();

   public ExtendedReach() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "extended-reach",
         "Extended Reach",
         "Hits with your mace at spear reach: you hold the spear, the mace is swapped in only for the hit and the spear comes right back. Works together with Auto Mace (its range can then go up to 4)."
      );
      f_n = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("hold"))
                     .title("Hold"))
                  .description(
                     "Which item you hold while aiming. Spear = you hold the spear (its crosshair already reaches 4.5 blocks) and the mace only comes out for the hit. Mace = you hold the mace and it reaches further."
                  ))
               .defaultValue(ExtendedReach.I_b.SpearOrMace))
            .build()
      );
      this.f_p = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description("On Click = when you click a player. Auto = by itself the moment your mace smash is ready and a player is on your crosshair in reach."))
               .defaultValue(ExtendedReach.I_a.Both))
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .title("Range")
            .description(
               "How far the mace hit reaches, from your eyes to the hitbox. Up to 5.9 without an anticheat. With an anticheat like Grim: hold the spear and stay at 4.6 or less, every hit beyond that is reported; with the mace in your hand only 3.0 works there."
            )
            .defaultValue(Double.valueOf(4.0))
            .range(3.0, 5.9)
            .sliderRange(3.0, 5.9)
            .decimalPlaces(2)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-smash")
            .title("Only Smashes")
            .description("Clicks: only reaches further while your hit is a mace smash (you fell more than 1.5 blocks). Auto always waits for a smash.")
            .defaultValue(false)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("face-target")
            .title("Face Target")
            .description("Turns your head (server side only) to the target for the hit, like a real click would.")
            .defaultValue(true)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").title("Through Walls").description("Also hits when a block is between you and the target.").defaultValue(false).build()
      );
   }

   private static ExtendedReach c() {
      ExtendedReach var0 = f_n;
      return var0 != null ? var0 : com.duelsenjoyer.client.module.ModuleManager.a().a(ExtendedReach.class);
   }

   @Override
   public void onDeactivate() {
      com.duelsenjoyer.client.util.RotationUtil.a(this.f_v);
   }

   public static boolean a(HitResult var0) {
      ExtendedReach var1 = c();
      if (var1 != null && var1.isActive() && var1.f_p.get() != ExtendedReach.I_a.Auto) {
         LocalPlayer var2 = var1.mc.player;
         if (var2 != null && var1.mc.gameMode != null && !var2.isSpectator()) {
            ItemStack var3 = var2.getMainHandItem();
            boolean var4 = com.duelsenjoyer.client.util.WeaponUtil.a(var3);
            boolean var5 = var3.is(Items.MACE);
            if (var1.a(var4, var5) && (!var1.f_r.get() || com.duelsenjoyer.client.util.WeaponUtil.b(var2))) {
               if (var5 && var0 instanceof EntityHitResult) {
                  return false;
               }

               Player var6 = var1.c(var2);
               return var6 != null && var1.a(var2, var6);
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean b(HitResult var0) {
      ExtendedReach var1 = c();
      if (var1 != null && var1.isActive() && var1.f_p.get() != ExtendedReach.I_a.Auto && var0 != null && var0.getType() == Type.BLOCK) {
         LocalPlayer var2 = var1.mc.player;
         if (var2 != null && var1.mc.level != null && !var2.isSpectator()) {
            ItemStack var3 = var2.getMainHandItem();
            return var1.a(com.duelsenjoyer.client.util.WeaponUtil.a(var3), var3.is(Items.MACE)) && (!var1.f_r.get() || com.duelsenjoyer.client.util.WeaponUtil.b(var2))
               ? var1.c(var2) != null
               : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.level != null
         && this.mc.gameMode != null
         && this.f_p.get() != ExtendedReach.I_a.OnClick
         && (this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen)
         && var2.isAlive()) {
         if (System.currentTimeMillis() >= this.f_u && com.duelsenjoyer.client.util.WeaponUtil.b(var2)) {
            ItemStack var3 = var2.getMainHandItem();
            if (this.a(com.duelsenjoyer.client.util.WeaponUtil.a(var3), var3.is(Items.MACE))) {
               int var4 = LegitStunslam.a(var2, 40);
               Player var5 = this.c(var2);
               if (var5 != null) {
                  double var6 = com.duelsenjoyer.client.util.WeaponUtil.a(var2, var5.getBoundingBox());
                  com.duelsenjoyer.client.module.utility.AutoMace var8 = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.utility.AutoMace.class);
                  if (var8 == null || !var8.isActive()) {
                     Vec3 var9 = com.duelsenjoyer.client.util.WeaponUtil.a(var5);
                     boolean var10 = com.duelsenjoyer.client.util.WeaponUtil.a(var2, var5.getBoundingBox().move(var9).move(var2.getDeltaMovement().reverse()))
                        > this.f_q.get();
                     if (var4 <= 0 || var10 || !(var2.getDeltaMovement().y < -0.1) || !(var6 > 0.5)) {
                        this.a(var2, var5);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean a(boolean var1, boolean var2) {
      return switch ((ExtendedReach.I_b)this.f_o.get()) {
         case SpearOrMace -> var1 || var2;
         case Spear -> var1;
         case Mace -> var2;
      };
   }

   private boolean a(LocalPlayer var1, Player var2) {
      int var3 = com.duelsenjoyer.client.util.WeaponUtil.a(var1);
      if (var3 < 0) {
         return false;
      }

      this.f_u = System.currentTimeMillis() + 300L;
      Runnable var4 = () -> {
         if (var2.isAlive() && com.duelsenjoyer.client.util.WeaponUtil.a(var1, var2.getBoundingBox()) <= Math.min(this.f_q.get() + 0.3, b(var1))) {
            com.duelsenjoyer.client.util.WeaponUtil.a(var3, var2);
         }
      };
      if (this.f_s.get()) {
         Vec3 var5 = var1.getEyePosition();
         AABB var6 = var2.getBoundingBox();
         Vec3 var7 = new Vec3(
            Math.max(var6.minX, Math.min(var5.x, var6.maxX)),
            Math.max(var6.minY + 0.2, Math.min(var5.y, var6.maxY - 0.2)),
            Math.max(var6.minZ, Math.min(var5.z, var6.maxZ))
         );
         com.duelsenjoyer.client.util.RotationUtil.a(this.f_v, com.duelsenjoyer.client.util.RotationUtil.a(var7), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 2.0F, 1, var4);
      } else {
         var4.run();
      }

      return true;
   }

   private static double b(LocalPlayer var0) {
      return var0.entityInteractionRange() + 3.0 - 0.05;
   }

   private Player c(LocalPlayer var1) {
      Vec3 var2 = var1.getEyePosition();
      Vec3 var3 = var1.getViewVector(1.0F);
      double var4 = this.f_q.get();
      Vec3 var6 = var2.add(var3.scale(var4));
      double var7 = 1.7976931348623157E308;
      if (!this.f_t.get()) {
         BlockHitResult var9 = var1.level().clip(new ClipContext(var2, var6, Block.COLLIDER, Fluid.NONE, var1));
         if (var9.getType() != Type.MISS) {
            var7 = var2.distanceTo(var9.getLocation());
         }
      }

      Player var18 = null;
      double var10 = 1.7976931348623157E308;

      for (Player var13 : this.mc.level.players()) {
         if (var13 != var1 && CrystalHelper.a(var13, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, true, false, false, true)) {
            AABB var14 = Hitboxes.c(var13).inflate(0.125);
            double var15;
            if (var14.contains(var2)) {
               var15 = 0.0;
            } else {
               Optional var17 = var14.clip(var2, var6);
               if (var17.isEmpty()) {
                  continue;
               }

               var15 = var2.distanceTo((Vec3)var17.get());
            }

            if (var15 <= var4 && var15 < var7 && var15 < var10 && com.duelsenjoyer.client.util.WeaponUtil.a(var1, var13.getBoundingBox()) <= b(var1)) {
               var10 = var15;
               var18 = var13;
            }
         }
      }

      return var18;
   }

   public static boolean a() {
      ExtendedReach var0 = c();
      return var0 != null && var0.isActive();
   }

   public static boolean a(LocalPlayer var0) {
      ExtendedReach var1 = c();
      return var1 != null && var1.isActive() && var0 != null && com.duelsenjoyer.client.util.WeaponUtil.a(var0.getMainHandItem()) && var1.f_o.get() != ExtendedReach.I_b.Mace;
   }

   public double b() {
      return this.f_q.get();
   }

   public static boolean a(Entity var0) {
      ExtendedReach var1 = c();
      return var1 != null && var1.isActive() && var1.mc.player != null && com.duelsenjoyer.client.util.WeaponUtil.a(var1.mc.player, var0.getBoundingBox()) <= var1.f_q.get();
   }

   public enum I_a {
      OnClick,
      Auto,
      Both;
   }

   public enum I_b {
      SpearOrMace,
      Spear,
      Mace;
   }
}
