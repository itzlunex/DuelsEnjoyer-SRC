package com.duelsenjoyer.client.module.combat;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoSlowfall extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 3.15;
   private static final double f_n = 0.99;
   private static final double f_o = 0.05;
   private static final int f_p = 100;
   private static final float f_q = 0.45F;
   private static final double[][] f_r = new double[][]{{1.0, 1.0, 2.0}, {1.0, 0.0, 1.0}, {0.6, 0.0, 1.0}};
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.RangeSetting f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_B;
   private final com.duelsenjoyer.client.setting.Setting<AutoSlowfall.I_a> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_F;
   private final com.duelsenjoyer.client.setting.RangeSetting f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.RangeSetting f_I;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_K;
   private final com.duelsenjoyer.client.setting.RangeSetting f_L;
   private final Random f_M = new Random();
   private LivingEntity f_N;
   private float f_O;
   private float f_P;
   private boolean f_Q;
   private boolean f_R;
   private double f_S;
   private double f_T;
   private double f_U;
   private double f_V;
   private double f_W;
   private double f_X;
   private long f_Y;
   private long f_Z;
   private long f_aa;
   private long f_ab;
   private int f_ac = 1;
   private double f_ad = 1.0;
   private double f_ae;
   private double f_af;
   private double f_ag;
   private double f_ah;
   private double f_ai;
   private boolean f_aj;
   private boolean f_ak;
   private long f_al;
   private Vec3 f_am = Vec3.ZERO;
   private float f_an;
   private float f_ao;
   private boolean f_ap;
   private double f_aq;
   private double f_ar;
   private long f_as;
   private double f_at;
   private double f_au;
   private double f_av;

   public AutoSlowfall() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-slowfall",
         "Auto Slowfall",
         "Aims your loaded crossbow with slow falling arrows at enemies: predicts where they will be (also moving and jumping players) and only shoots when the arrow is sure to hit. Only while the crossbow is loaded with slow falling arrows."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Aim");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Human Movement");
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .title("Range")
            .description("Max distance to targets (blocks).")
            .defaultValue(Double.valueOf(50.0))
            .range(5.0, 120.0)
            .sliderRange(10.0, 90.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fov")
            .title("FOV")
            .description("Only targets within this many degrees of your crosshair (180 = all around you).")
            .defaultValue(Double.valueOf(70.0))
            .range(5.0, 180.0)
            .sliderRange(10.0, 180.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-players")
            .title("Only Players")
            .description("Only target players (no mobs). Protected friends are never targeted.")
            .defaultValue(true)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("auto-shoot")
            .title("Auto Shoot")
            .description("Fires by itself once the shot is sure to hit (see Hit Confidence).")
            .defaultValue(true)
            .build()
      );
      this.f_w = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("hit-confidence")
            .title("Hit Confidence %")
            .description(
               "Fires only when at least this share of simulated shots hits: the target's possible movements (keeps going, strafes, slows down) and the crossbow's random spread are all tried. Higher = fewer but surer shots."
            )
            .defaultValue(Integer.valueOf(80))
            .range(30, 100)
            .sliderRange(50, 100)
            .visible(this.f_v::get)
            .build()
      );
      this.f_x = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("wall-check")
            .title("Wall Check")
            .description("Only shoots when the arrow's whole flight path is free of blocks.")
            .defaultValue(true)
            .build()
      );
      this.f_y = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ping-compensation")
            .title("Ping Compensation")
            .description("Leads the target by your real ping (where it really is when the server spawns your arrow).")
            .defaultValue(true)
            .build()
      );
      this.f_z = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("prediction")
            .title("Extra Prediction")
            .description("Extra ticks of lead on top of flight time and ping (random inside the span per target). 0 = only the physics.")
            .defaultValue(0.0, 0.0)
            .range(0.0, 5.0)
            .sliderRange(0.0, 3.0)
            .decimalPlaces(1)
            .unit("ticks")
            .build()
      );
      this.f_A = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-prediction")
            .title("Show Prediction")
            .description("Marks the predicted hit point on the target (full marker = ready to fire).")
            .defaultValue(true)
            .build()
      );
      this.f_B = var1.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("prediction-color")
            .title("Prediction Color")
            .description("Color of the prediction marker.")
            .defaultValue(120, 220, 255, 255)
            .visible(() -> this.f_A.get())
            .build()
      );
      this.f_C = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("aim-mode"))
                     .title("Aim Mode"))
                  .description("Aim Assist = your camera turns to the target (visible). Silent Aim = only your head turns for the server, your camera stays."))
               .defaultValue(AutoSlowfall.I_a.Visible))
            .build()
      );
      this.f_D = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("speed")
            .title("Turn Speed (deg/s)")
            .description("Max camera turning speed in degrees per second (Aim Assist).")
            .defaultValue(Double.valueOf(420.0))
            .range(30.0, 2000.0)
            .sliderRange(60.0, 1200.0)
            .decimalPlaces(0)
            .visible(() -> this.f_C.get() == AutoSlowfall.I_a.Visible)
            .build()
      );
      this.f_E = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("smoothness")
            .title("Smoothness")
            .description("How softly the aim slows down near the target (higher = softer, 0 = constant speed). Aim Assist.")
            .defaultValue(Double.valueOf(4.0))
            .range(0.0, 10.0)
            .sliderRange(0.0, 10.0)
            .decimalPlaces(1)
            .visible(() -> this.f_C.get() == AutoSlowfall.I_a.Visible)
            .build()
      );
      this.f_F = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("silent-speed")
            .title("Head Turn Speed (deg/tick)")
            .description("Fastest server head turn per tick (Silent Aim); turns still ease in and out like a hand. 180 = instant.")
            .defaultValue(Double.valueOf(40.0))
            .range(5.0, 180.0)
            .sliderRange(5.0, 180.0)
            .decimalPlaces(0)
            .visible(() -> this.f_C.get() == AutoSlowfall.I_a.Silent)
            .build()
      );
      this.f_G = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("shoot-delay")
            .title("Shoot Delay")
            .description("How long the aim must sit on the target before firing (random inside the span).")
            .defaultValue(50.0, 110.0)
            .range(0.0, 400.0)
            .sliderRange(0.0, 250.0)
            .unit("ms")
            .build()
      );
      this.f_H = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("human-movement")
            .title("Human Movement")
            .description("Aim Assist moves like a human hand: reaction time, curved paths, small overshoot, varying speed, slight shaking, mouse-step rounding.")
            .defaultValue(true)
            .visible(() -> this.f_C.get() == AutoSlowfall.I_a.Visible)
            .build()
      );
      this.f_I = var3.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("reaction-time")
            .title("Reaction Time")
            .description("Delay before the aim starts moving to a new target (random inside the span).")
            .defaultValue(90.0, 160.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 350.0)
            .unit("ms")
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::a)
            .build()
      );
      this.f_J = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("curve")
            .title("Curve")
            .description("How curved the aim path is instead of a straight line.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.0, 3.0)
            .sliderRange(0.0, 3.0)
            .decimalPlaces(1)
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::a)
            .build()
      );
      this.f_K = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("overshoot")
            .title("Overshoot")
            .description("How far big flicks go a bit past the target before correcting.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.0, 3.0)
            .sliderRange(0.0, 3.0)
            .decimalPlaces(1)
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::a)
            .build()
      );
      this.f_L = var3.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("shake")
            .title("Shake")
            .description("Slight hand shaking in degrees (random inside the span per target).")
            .defaultValue(0.08, 0.16)
            .range(0.0, 1.0)
            .sliderRange(0.0, 0.6)
            .decimalPlaces(2)
            .unit("°")
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::a)
            .build()
      );
   }

   private boolean a() {
      return this.f_C.get() == AutoSlowfall.I_a.Visible && this.f_H.get();
   }

   @Override
   public void onActivate() {
      this.b();
   }

   @Override
   public void onDeactivate() {
      this.b();
      com.duelsenjoyer.client.util.RotationUtil.a(this);
   }

   private void b() {
      this.f_N = null;
      this.f_ap = false;
      this.f_Q = false;
      this.f_aj = false;
      this.f_aa = 0L;
      this.f_ak = false;
      this.f_X = 0.0;
   }

   private InteractionHand a(LocalPlayer var1) {
      if (var1.getMainHandItem().is(Items.CROSSBOW)) {
         return InteractionHand.MAIN_HAND;
      } else {
         return var1.getOffhandItem().is(Items.CROSSBOW) ? InteractionHand.OFF_HAND : null;
      }
   }

   private static boolean a(ItemStack var0) {
      if (var0 != null && var0.is(Items.TIPPED_ARROW)) {
         PotionContents var1 = (PotionContents)var0.get(DataComponents.POTION_CONTENTS);
         if (var1 == null) {
            return false;
         }

         for (MobEffectInstance var3 : var1.getAllEffects()) {
            if (var3.getEffect().equals(MobEffects.SLOW_FALLING)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean b(ItemStack var0) {
      if (!CrossbowItem.isCharged(var0)) {
         return false;
      }

      ChargedProjectiles var1 = (ChargedProjectiles)var0.get(DataComponents.CHARGED_PROJECTILES);
      if (var1 != null && !var1.isEmpty()) {
         for (ItemStack var3 : var1.itemCopies().toList()) {
            if (!a(var3)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         InteractionHand var3 = this.a(var2);
         if (var3 != null && b(var2.getItemInHand(var3)) && this.mc.gui.screen() == null) {
            LivingEntity var4 = this.b(var2);
            if (var4 != this.f_N) {
               this.f_N = var4;
               this.f_Z = System.nanoTime() + (this.a() ? (long)(this.f_I.randomDouble() * 1000000.0) : 0L);
               this.f_ac = this.f_M.nextBoolean() ? 1 : -1;
               this.f_ae = this.f_L.randomDouble();
               this.f_W = this.f_z.randomDouble();
               this.f_aa = 0L;
               this.f_aj = false;
            }

            if (var4 == null) {
               this.f_Q = false;
            } else {
               boolean var5 = this.f_C.get() == AutoSlowfall.I_a.Silent;
               Vec3 var6 = var5 ? com.duelsenjoyer.client.util.RotationUtil.c() : var2.getEyePosition();
               this.a(var2, var4, var6.add(0.0, -0.1, 0.0));
               if (!this.f_Q) {
                  this.f_X = 0.0;
                  this.f_ap = false;
               } else {
                  this.e();
                  if (var5) {
                     this.a(var2, var3);
                  } else {
                     this.f_X = this.f_R ? this.a(var4, this.f_am, var2.getYRot(), var2.getXRot()) : 0.0;
                     if (this.f_aj && this.f_v.get()) {
                        this.f_aj = false;
                        if (this.c()) {
                           this.mc.gameMode.useItem(var2, var3);
                           com.duelsenjoyer.client.util.EntityUtil.a(var2, var3);
                           this.f_aa = 0L;
                        }
                     }
                  }
               }
            }
         } else {
            this.b();
         }
      }
   }

   private boolean c() {
      return this.f_R && this.f_X * 100.0 >= this.f_w.get().intValue();
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_a a(LivingEntity var1) {
      return var2 -> {
         AutoSlowfall.I_b var3 = this.b(this.mc.player, var1, var2.add(0.0, -0.1, 0.0));
         return var3 == null ? null : new float[]{var3.a, var3.b};
      };
   }

   private void a(LocalPlayer var1, InteractionHand var2) {
      float var3 = this.f_F.get().floatValue();
      com.duelsenjoyer.client.util.RotationUtil.I_f var4 = var3 >= 180.0F
         ? com.duelsenjoyer.client.util.RotationUtil.I_f.f_a
         : com.duelsenjoyer.client.util.RotationUtil.I_f.a(var3, 0.0F).b(true);
      LivingEntity var5 = this.f_N;
      com.duelsenjoyer.client.util.RotationUtil.a(this, this.a(var5), 70, var4);
      if (this.f_ak && com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_al > 5L) {
         this.f_ak = false;
      }

      this.f_X = this.f_R ? this.a(this.f_N, this.f_am, this.f_O, this.f_P) : 0.0;
      if (this.f_v.get() && !this.f_ak && this.c()) {
         float var6 = com.duelsenjoyer.client.util.RotationUtil.a(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h, this.f_O, this.f_P);
         long var7 = System.nanoTime();
         if (var6 > 2.0F) {
            this.f_aa = 0L;
         } else {
            if (this.f_aa == 0L) {
               this.f_aa = var7;
               this.f_ab = (long)(this.f_G.randomDouble() * 1000000.0);
            }

            if (var7 - this.f_aa >= this.f_ab) {
               this.f_ak = true;
               this.f_al = com.duelsenjoyer.client.util.InventoryUtil.b();
               com.duelsenjoyer.client.util.RotationUtil.a(new Object(), this.a(var5), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.1F, 3, () -> {
                  this.f_ak = false;
                  this.f_aa = 0L;
                  LocalPlayer var2x = this.mc.player;
                  if (var2x != null && this.mc.gameMode != null && this.isActive()) {
                     ItemStack var3x = var2x.getItemInHand(var2);
                     if (var3x.is(Items.CROSSBOW) && b(var3x)) {
                        this.mc.gameMode.useItem(var2x, var2);
                        com.duelsenjoyer.client.util.EntityUtil.a(var2x, var2);
                     }
                  }
               });
            }
         }
      } else {
         this.f_aa = 0L;
      }
   }

   private LivingEntity b(LocalPlayer var1) {
      LivingEntity var2 = null;
      double var3 = 1.7976931348623157E308;
      double var5 = this.f_s.get();

      for (Entity var8 : this.mc.level.entitiesForRendering()) {
         if (var8 instanceof LivingEntity var9
            && CrystalHelper.a(var9, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES, true, !this.f_u.get(), !this.f_u.get(), var9 instanceof Player)) {
            double var10 = var1.distanceTo(var9);
            if (!(var10 > var5)) {
               float[] var12 = com.duelsenjoyer.client.util.RotationUtil.b(var9.getBoundingBox().getCenter());
               double var13 = com.duelsenjoyer.client.util.RotationUtil.c(var12[0], var12[1]);
               if (!(var13 > this.f_t.get())) {
                  double var15 = var13 + var10 * 0.5 - (var9 == this.f_N ? 25.0 : 0.0);
                  if (var15 < var3) {
                     var3 = var15;
                     var2 = var9;
                  }
               }
            }
         }
      }

      return var2;
   }

   private double d() {
      double var1 = this.f_y.get() ? com.duelsenjoyer.client.util.PacketQueueUtil.c() / 50.0 : 0.0;
      return 1.0 + var1 + this.f_W;
   }

   private static Vec3 a(Vec3[] var0, double var1) {
      if (var1 <= 0.0) {
         return var0[0];
      }

      int var3 = (int)Math.floor(var1);
      return var3 >= var0.length - 1 ? var0[var0.length - 1] : var0[var3].lerp(var0[var3 + 1], var1 - var3);
   }

   private void a(LocalPlayer var1, LivingEntity var2, Vec3 var3) {
      AutoSlowfall.I_b var4 = this.b(var1, var2, var3);
      this.f_Q = var4 != null;
      if (var4 != null) {
         this.f_am = var3;
         this.f_V = var4.f;
         this.f_S = var4.c;
         this.f_T = var4.d;
         this.f_U = var4.e;
         this.f_O = var4.a;
         this.f_P = var4.b;
         this.f_R = !this.f_x.get() || this.a(var3.x, var3.y, var3.z, this.f_O, this.f_P, var4.f);
      }
   }

   private AutoSlowfall.I_b b(LocalPlayer var1, LivingEntity var2, Vec3 var3) {
      if (var1 != null && var2 != null) {
         double var4 = var3.x;
         double var6 = var3.y;
         double var8 = var3.z;
         double var10 = this.d();
         double var12 = Math.sqrt(var2.distanceToSqr(var4, var6, var8));
         Vec3[] var14 = com.duelsenjoyer.client.util.TargetUtil.a(var2, Math.min(100, (int)Math.ceil(var10 + var12 / 1.5) + 10), 1.0, 1.0);
         double var15 = var12 / 3.15;
         double var17 = var2.getBbHeight() * 0.5;
         double var19 = 0.0;
         boolean var21 = false;
         Vec3 var22 = Vec3.ZERO;

         for (int var23 = 0; var23 < 6; var23++) {
            var22 = a(var14, var10 + var15).add(var2.getX(), var2.getY(), var2.getZ());
            double var24 = var22.x - var4;
            double var26 = var22.z - var8;
            double var28 = this.a(Math.sqrt(var24 * var24 + var26 * var26), var22.y + var17 - var6);
            if (Double.isNaN(var28)) {
               var21 = false;
               break;
            }

            var21 = true;
            var19 = var28;
            var15 = this.f_at;
         }

         if (!var21) {
            return null;
         }

         double var30 = var22.x - var4;
         double var25 = var22.z - var8;
         float var27 = (float)(Math.toDegrees(Math.atan2(var25, var30)) - 90.0);
         float var31 = var1.getYRot() + Mth.wrapDegrees(var27 - var1.getYRot());
         return new AutoSlowfall.I_b(var31, (float)(-var19), var22.x, var22.y + var17, var22.z, var15);
      } else {
         return null;
      }
   }

   private void e() {
      if (this.f_ap) {
         double var1 = Mth.wrapDegrees(this.f_O - this.f_an);
         double var3 = this.f_P - this.f_ao;
         if (!(Math.abs(var1) > 8.0) && !(Math.abs(var3) > 8.0)) {
            this.f_aq = this.f_aq + (var1 - this.f_aq) * 0.5;
            this.f_ar = this.f_ar + (var3 - this.f_ar) * 0.5;
         } else {
            this.f_aq = this.f_ar = 0.0;
         }
      } else {
         this.f_aq = this.f_ar = 0.0;
      }

      this.f_an = this.f_O;
      this.f_ao = this.f_P;
      this.f_ap = true;
      this.f_as = System.nanoTime();
   }

   private double a(double var1, double var3) {
      double var5 = -89.0;
      double var7 = 42.0;
      if (this.b(var7, var1) && !(this.f_au < var3)) {
         for (int var9 = 0; var9 < 40; var9++) {
            double var10 = (var5 + var7) * 0.5;
            if (this.b(var10, var1) && !(this.f_au < var3)) {
               var7 = var10;
            } else {
               var5 = var10;
            }
         }

         if (!this.b(var7, var1)) {
            return 0.0 / 0.0;
         }

         this.f_at = this.f_av;
         return var7;
      } else {
         return 0.0 / 0.0;
      }
   }

   private boolean b(double var1, double var3) {
      double var5 = Math.toRadians(var1);
      double var7 = Math.cos(var5) * 3.15;
      double var9 = Math.sin(var5) * 3.15;
      double var11 = 0.0;
      double var13 = 0.0;
      if (var3 < 0.001) {
         this.f_au = 0.0;
         this.f_av = 0.0;
         return true;
      }

      for (int var15 = 0; var15 < 100; var15++) {
         double var16 = var11 + var7;
         double var18 = var13 + var9;
         if (var16 >= var3) {
            double var20 = (var3 - var11) / var7;
            this.f_au = var13 + (var18 - var13) * var20;
            this.f_av = var15 + var20;
            return true;
         }

         var11 = var16;
         var13 = var18;
         var7 *= 0.99;
         var9 = var9 * 0.99 - 0.05;
         if (var13 < -128.0) {
            return false;
         }
      }

      return false;
   }

   private double a(LivingEntity var1, Vec3 var2, float var3, float var4) {
      double var5 = this.d();
      int var7 = (int)Math.ceil(var5 + this.f_V) + 6;
      AABB var8 = var1.getBoundingBox().inflate(0.3);
      float[][] var9 = new float[][]{{0.0F, 0.0F}, {0.45F, 0.0F}, {-0.45F, 0.0F}, {0.0F, 0.45F}, {0.0F, -0.45F}};
      double var10 = 0.0;
      double var12 = 0.0;

      for (double[] var17 : f_r) {
         Vec3[] var18 = com.duelsenjoyer.client.util.TargetUtil.a(var1, var7, var17[0], var17[1]);

         for (int var19 = 0; var19 < var9.length; var19++) {
            double var20 = var17[2] * (var19 == 0 ? 2.0 : 1.0);
            var12 += var20;
            if (this.a(var2, var3 + var9[var19][0], var4 + var9[var19][1], var8, var18, var5, var7)) {
               var10 += var20;
            }
         }
      }

      return var12 <= 0.0 ? 0.0 : var10 / var12;
   }

   private boolean a(Vec3 var1, float var2, float var3, AABB var4, Vec3[] var5, double var6, int var8) {
      Vec3 var9 = com.duelsenjoyer.client.util.RotationUtil.d(var2, var3);
      double var10 = var9.x * 3.15;
      double var12 = var9.y * 3.15;
      double var14 = var9.z * 3.15;
      Vec3 var16 = var1;

      for (int var17 = 0; var17 < 100; var17++) {
         Vec3 var18 = new Vec3(var16.x + var10, var16.y + var12, var16.z + var14);
         double var19 = var6 + var17 + 1.0;
         if (var19 > var8) {
            return false;
         }

         AABB var21 = var4.move(a(var5, var19));
         if (var21.contains(var16) || var21.clip(var16, var18).isPresent()) {
            return true;
         }

         if (var18.y < var21.minY - 64.0) {
            return false;
         }

         var16 = var18;
         var10 *= 0.99;
         var12 = var12 * 0.99 - 0.05;
         var14 *= 0.99;
      }

      return false;
   }

   private boolean a(double var1, double var3, double var5, float var7, float var8, double var9) {
      Vec3 var11 = com.duelsenjoyer.client.util.RotationUtil.d(var7, var8);
      double var12 = var11.x * 3.15;
      double var14 = var11.y * 3.15;
      double var16 = var11.z * 3.15;
      int var18 = (int)Math.ceil(var9);
      Vec3 var19 = new Vec3(var1, var3, var5);

      for (int var20 = 0; var20 < var18; var20++) {
         double var21 = var20 == var18 - 1 ? var9 - var20 : 1.0;
         Vec3 var23 = new Vec3(var19.x + var12 * var21, var19.y + var14 * var21, var19.z + var16 * var21);
         BlockHitResult var24 = this.mc.level.clip(new ClipContext(var19, var23, Block.COLLIDER, Fluid.NONE, this.mc.player));
         if (var24.getType() != Type.MISS) {
            return false;
         }

         var19 = var23;
         var12 *= 0.99;
         var14 = var14 * 0.99 - 0.05;
         var16 *= 0.99;
      }

      return true;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null && this.f_N != null && this.f_Q && this.mc.gui.screen() == null && this.f_A.get()) {
         this.a(var1.f_a);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderPassEvent var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_Y == 0L ? 0.0F : Math.min(0.05F, (float)(var2 - this.f_Y) / 1.0E9F);
      this.f_Y = var2;
      LocalPlayer var5 = this.mc.player;
      if (var5 != null && this.f_N != null && this.f_Q && this.mc.gui.screen() == null) {
         if (this.f_C.get() == AutoSlowfall.I_a.Visible && var2 >= this.f_Z && !(var4 <= 0.0F)) {
            double var6 = Mth.clamp((var2 - this.f_as) / 5.0E7, 0.0, 1.5);
            double var8 = Mth.wrapDegrees((float)(this.f_O + this.f_aq * var6) - var5.getYRot());
            double var10 = this.f_P + this.f_ar * var6 - var5.getXRot();
            double var12 = Math.hypot(var8, var10);
            boolean var14 = this.f_H.get();
            double var15 = var8;
            double var17 = var10;
            if (var14 && var12 > 0.01) {
               double var19 = var8 / var12;
               double var21 = var10 / var12;
               double var23 = var12 > 4.0 ? Math.min(2.5, var12 * 0.06) * this.f_K.get() : 0.0;
               double var25 = var12 * 0.12 * this.f_J.get() * this.f_ac;
               var15 += var19 * var23 - var21 * var25;
               var17 += var21 * var23 + var19 * var25;
               this.f_ad = this.f_ad + (0.85 + 0.3 * this.f_M.nextDouble() - this.f_ad) * Math.min(1.0, var4 * 4.0);
            } else {
               this.f_ad = 1.0;
            }

            double var33 = 0.0;
            double var34 = 0.0;
            double var35 = Math.hypot(var15, var17);
            if (var35 > 1.0E-4) {
               double var36 = this.f_D.get() * this.f_ad * var4;
               double var27 = this.f_E.get();
               double var29 = var27 <= 0.0 ? var36 : Math.min(var36, var35 * (1.0 - Math.exp(-var4 * (30.0 / var27))));
               var29 = Math.min(var29, var35);
               if (var29 < var35 && var29 < 0.02) {
                  var29 = Math.min(var35, 0.02);
               }

               var33 = var15 / var35 * var29;
               var34 = var17 / var35 * var29;
            }

            if (var12 < 6.0) {
               double var37 = var4 * 20.0;
               var33 += this.f_aq * var37;
               var34 += this.f_ar * var37;
            }

            if (var14 && this.f_ae > 0.0) {
               double var38 = var2 / 1.0E9;
               double var40 = this.f_ae;
               double var42 = var40 * (Math.sin(var38 * 7.3) * 0.6 + Math.sin(var38 * 13.7 + 1.3) * 0.4);
               double var31 = var40 * (Math.sin(var38 * 6.1 + 2.1) * 0.6 + Math.sin(var38 * 11.9 + 0.4) * 0.4);
               var33 += var42 - this.f_af;
               var34 += var31 - this.f_ag;
               this.f_af = var42;
               this.f_ag = var31;
            }

            if (var14) {
               double var39 = com.duelsenjoyer.client.util.RotationUtil.o();
               this.f_ah += var33;
               this.f_ai += var34;
               var33 = Math.round(this.f_ah / var39) * var39;
               var34 = Math.round(this.f_ai / var39) * var39;
               this.f_ah -= var33;
               this.f_ai -= var34;
            }

            var5.turn(var33 / 0.15, var34 / 0.15);
            if (this.f_v.get() && this.c()) {
               if (this.f_aa == 0L) {
                  this.f_aa = var2;
                  this.f_ab = (long)(this.f_G.randomDouble() * 1000000.0);
               }

               if (var2 - this.f_aa >= this.f_ab) {
                  this.f_aj = true;
               }
            } else {
               this.f_aa = 0L;
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1) {
      double[] var2 = com.duelsenjoyer.client.util.RaytraceUtil.a(new Vec3(this.f_S, this.f_T, this.f_U));
      if (var2 != null) {
         int var3 = this.f_B.get().b();
         int var4 = (int)Math.round(var2[0]);
         int var5 = (int)Math.round(var2[1]);
         boolean var6 = this.c();
         int var7 = var6 ? 3 : 5;
         int var8 = var6 ? var3 : var3 & 16777215 | -1610612736;
         var1.fill(var4 - var7 - 3, var5, var4 - var7, var5 + 1, var8);
         var1.fill(var4 + var7 + 1, var5, var4 + var7 + 4, var5 + 1, var8);
         var1.fill(var4, var5 - var7 - 3, var4 + 1, var5 - var7, var8);
         var1.fill(var4, var5 + var7 + 1, var4 + 1, var5 + var7 + 4, var8);
         var1.fill(var4, var5, var4 + 1, var5 + 1, -1);
         if (!this.f_R) {
            var1.fill(var4 - 2, var5 - 2, var4 + 3, var5 - 1, -44976);
         }
      }
   }

   public enum I_a {
      Visible("Aim Assist"),
      Silent("Silent Aim");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private record I_b(float a, float b, double c, double d, double e, double f) {
   }
}
