package com.duelsenjoyer.client.module.combat;

import java.util.Optional;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class WindchargeTriggerbot extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 1.5;
   private static final double f_n = 0.0172275;
   private static final double f_o = 0.3;
   private static final double f_p = 0.75;
   private static final int f_q = 40;
   private static final int f_r = 63;
   private final com.duelsenjoyer.client.setting.Setting<WindchargeTriggerbot.I_a> f_s;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final double[] f_A = new double[64];
   private final double[] f_B = new double[64];
   private final double[] f_C = new double[64];
   private long f_D = -100L;
   private long f_E;

   public WindchargeTriggerbot() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "windcharge-triggerbot",
         "WindCharge Triggerbot",
         "Throws wind charges into an enemy floating with slow falling, timed and aimed so every charge hits and knocks him as far away as possible."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Targets");
      this.f_s = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description("Always = throws on its own. Hold Right Click / Hold Key = only while you hold that button."))
               .defaultValue(WindchargeTriggerbot.I_a.Always))
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("hold-key")
            .title("Hold Key")
            .description("Only throws while this key or mouse button is held.")
            .defaultValue(com.duelsenjoyer.client.util.Keybind.a())
            .visible(() -> this.f_s.get() == WindchargeTriggerbot.I_a.HoldKey)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .title("Range")
            .description("Farthest target. Every throw is still checked to hit for sure, so a larger range only adds throws that are proven to land.")
            .defaultValue(Double.valueOf(20.0))
            .range(4.0, 40.0)
            .sliderRange(4.0, 40.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("min-distance")
            .title("Min Distance")
            .description("No throw at targets closer than this: the burst would push you too.")
            .defaultValue(Double.valueOf(2.5))
            .range(0.0, 6.0)
            .sliderRange(0.0, 6.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_y = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fov")
            .title("FOV")
            .description("Only targets within this angle around your crosshair (360 = all around you).")
            .defaultValue(Double.valueOf(360.0))
            .range(10.0, 360.0)
            .sliderRange(10.0, 360.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_z = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-while-using")
            .title("Pause While Using Items")
            .description("No throws while you eat, drink, block or draw a bow.")
            .defaultValue(true)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-slow-falling")
            .title("Only Slow Falling")
            .description("Only targets that float with slow falling (recognised from how they fall). Off = any target.")
            .defaultValue(true)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-airborne")
            .title("Only In The Air")
            .description("Only targets in the air (a target on the ground gets much less push).")
            .defaultValue(true)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.f_D = -100L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.f_E++;
      com.duelsenjoyer.client.util.PlayerMotionUtil.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Pre var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.level != null
         && this.mc.gameMode != null
         && var2.isAlive()
         && !var2.isSpectator()
         && (this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen)
         && (!this.f_z.get() || !var2.isUsingItem())
         && this.a()
         && this.f_E - this.f_D >= 3L) {
         int var3 = this.a(var2);
         if (var3 >= 0) {
            ItemStack var4 = var3 == 40 ? var2.getOffhandItem() : var2.getInventory().getItem(var3);
            if (!var2.getCooldowns().isOnCooldown(var4)) {
               Vec3 var5 = new Vec3(var2.getX(), var2.getEyeY(), var2.getZ());
               Vec3 var6 = com.duelsenjoyer.client.util.RotationUtil.d();
               Vec3 var7 = new Vec3(var6.x, var2.onGround() ? 0.0 : var6.y, var6.z);
               double var8 = com.duelsenjoyer.client.util.PlayerMotionUtil.b() / 50.0 + 0.5;
               float[] var10 = null;
               double var11 = 1.7976931348623157E308;

               for (Player var14 : this.mc.level.players()) {
                  if (var14 != var2 && CrystalHelper.a(var14, com.duelsenjoyer.client.util.FriendsManager.I_a.AURA, true, false, false, true)) {
                     double var15 = Math.sqrt(var14.getBoundingBox().distanceToSqr(var5));
                     if (!(var15 > this.f_u.get()) && !(var15 < this.f_v.get())) {
                        boolean var17 = !var14.onGround() && !var14.isInWater() && !var14.isPassenger() && !var14.isFallFlying() && !var14.onClimbable();
                        if ((!this.f_x.get() || var17)
                           && (!this.f_w.get() || com.duelsenjoyer.client.util.PlayerMotionUtil.a(var14))
                           && com.duelsenjoyer.client.util.PlayerMotionUtil.b(var14) >= 1
                           && this.a(var2, var14)) {
                           float[] var18 = this.a(var14, var5, var7, var8);
                           if (var18 != null && var15 < var11) {
                              var11 = var15;
                              var10 = var18;
                           }
                        }
                     }
                  }
               }

               if (var10 != null && this.a(var2, var3, var10[0], var10[1])) {
                  this.f_D = this.f_E;
               }
            }
         }
      }
   }

   private float[] a(Player var1, Vec3 var2, Vec3 var3, double var4) {
      double var6 = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var1, 63, this.f_A, this.f_B, this.f_C);
      if (var6 < 0.0) {
         return null;
      }

      double var8 = var6 + var4;
      EntityDimensions var10 = var1.getDimensions(var1.getPose());
      double var11 = var10.height();
      double var13 = -1.0;
      Vec3 var15 = null;
      Vec3 var16 = null;

      for (int var17 = 1; var17 <= 40; var17++) {
         double var18 = var8 + var17;
         if (var18 > 63.0) {
            return null;
         }

         Vec3 var20 = this.a(var18).add(0.0, var11 * 0.5, 0.0);
         Vec3 var21 = var20.subtract(var2).scale(1.0 / var17).subtract(var3);
         double var22 = var21.length();
         if (var22 <= 1.5) {
            if (var15 == null) {
               var16 = var21;
            } else {
               double var24 = (var13 - 1.5) / Math.max(1.0E-6, var13 - var22);
               var16 = var15.add(var21.subtract(var15).scale(var24));
            }
            break;
         }

         var13 = var22;
         var15 = var21;
      }

      if (var16 != null && !(var16.lengthSqr() < 1.0E-8)) {
         Vec3 var35 = var16.normalize();
         float var36 = (float)Math.toDegrees(Math.atan2(-var35.x, var35.z));
         float var19 = (float)Math.toDegrees(-Math.asin(Mth.clamp(var35.y, -1.0, 1.0)));
         float var37 = var36 * 0.017453292F;
         float var38 = var19 * 0.017453292F;
         Vec3 var39 = new Vec3(-Mth.sin(var37) * Mth.cos(var38), -Mth.sin(var38), Mth.cos(var37) * Mth.cos(var38)).normalize();
         Vec3 var23 = null;

         for (int var40 = 0; var40 < 8; var40++) {
            double var25 = (var40 & 1) != 0 ? 0.0172275 : -0.0172275;
            double var27 = (var40 & 2) != 0 ? 0.0172275 : -0.0172275;
            double var29 = (var40 & 4) != 0 ? 0.0172275 : -0.0172275;
            Vec3 var31 = var39.add(var25, var27, var29).scale(1.5).add(var3);

            for (int var32 = -1; var32 <= 1; var32++) {
               for (int var33 = 0; var33 <= 1; var33++) {
                  Vec3 var34 = this.a(var2, var31, var8 + var32 * 0.75 - var33, var10);
                  if (var34 == null) {
                     return null;
                  }

                  if (var23 == null) {
                     var23 = var34;
                  }
               }
            }
         }

         return var23 != null && this.mc.level.clip(new ClipContext(var2, var23, Block.COLLIDER, Fluid.NONE, this.mc.player)).getType() != Type.MISS
            ? null
            : new float[]{var36, var19};
      } else {
         return null;
      }
   }

   private Vec3 a(Vec3 var1, Vec3 var2, double var3, EntityDimensions var5) {
      for (int var6 = 1; var6 <= 40; var6++) {
         double var7 = var3 + var6;
         if (var7 > 63.0 || var7 < 0.0) {
            return null;
         }

         Vec3 var9 = var1.add(var2.scale(var6 - 1));
         Vec3 var10 = var1.add(var2.scale(var6));
         AABB var11 = var5.makeBoundingBox(this.a(var7)).inflate(0.3);
         if (var11.contains(var9)) {
            return var9;
         }

         Optional var12 = var11.clip(var9, var10);
         if (var12.isPresent()) {
            return (Vec3)var12.get();
         }
      }

      return null;
   }

   private Vec3 a(double var1) {
      var1 = Mth.clamp(var1, 0.0, 63.0);
      int var3 = Math.min(62, (int)Math.floor(var1));
      double var4 = var1 - var3;
      return new Vec3(
         this.f_A[var3] + (this.f_A[var3 + 1] - this.f_A[var3]) * var4,
         this.f_B[var3] + (this.f_B[var3 + 1] - this.f_B[var3]) * var4,
         this.f_C[var3] + (this.f_C[var3 + 1] - this.f_C[var3]) * var4
      );
   }

   private boolean a(LocalPlayer var1, Player var2) {
      if (this.f_y.get() >= 360.0) {
         return true;
      }

      Vec3 var3 = var2.getBoundingBox().getCenter().subtract(var1.getEyePosition()).normalize();
      double var4 = var3.dot(var1.getViewVector(1.0F));
      return Math.toDegrees(Math.acos(Mth.clamp(var4, -1.0, 1.0))) <= this.f_y.get() / 2.0;
   }

   private int a(LocalPlayer var1) {
      if (var1.getOffhandItem().is(Items.WIND_CHARGE)) {
         return 40;
      }

      int var2 = var1.getInventory().getSelectedSlot();
      if (var1.getInventory().getItem(var2).is(Items.WIND_CHARGE)) {
         return var2;
      }

      for (int var3 = 0; var3 <= 8; var3++) {
         if (var1.getInventory().getItem(var3).is(Items.WIND_CHARGE)) {
            return var3;
         }
      }

      return -1;
   }

   private boolean a(LocalPlayer var1, int var2, float var3, float var4) {
      float var5 = var1.getYRot();
      float var6 = var1.getXRot();
      boolean[] var7 = new boolean[]{false};

      try {
         var1.setYRot(com.duelsenjoyer.client.util.RotationUtil.a(var3));
         var1.setXRot(var4);
         com.duelsenjoyer.client.util.InventoryUtil.b(var2, var3x -> {
            this.mc.gameMode.useItem(var1, var3x);
            com.duelsenjoyer.client.util.EntityUtil.a(var1, var3x);
            var7[0] = true;
         });
      } finally {
         var1.setYRot(var5);
         var1.setXRot(var6);
      }

      return var7[0];
   }

   private boolean a() {
      return switch ((WindchargeTriggerbot.I_a)this.f_s.get()) {
         case Always -> true;
         case HoldRightClick -> this.mc.options.keyUse.isDown();
         case HoldKey -> this.f_t.get().g();
      };
   }

   public enum I_a {
      Always,
      HoldRightClick,
      HoldKey;
   }
}
