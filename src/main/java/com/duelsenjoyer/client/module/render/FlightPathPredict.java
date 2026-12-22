package com.duelsenjoyer.client.module.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.WindChargeItem;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class FlightPathPredict extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 600;
   private static final double f_n = 0.3;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<FlightPathPredict.I_c> f_x;
   private final com.duelsenjoyer.client.setting.Setting<FlightPathPredict.I_a> f_y;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J;
   private final List<Entity> f_K = new ArrayList<>();
   private final List<AABB> f_L = new ArrayList<>();
   private final FlightPathPredict.I_b[] f_M = new FlightPathPredict.I_b[]{new FlightPathPredict.I_b(), new FlightPathPredict.I_b(), new FlightPathPredict.I_b()};
   private final FlightPathPredict.I_d f_N = new FlightPathPredict.I_d();
   private final MutableBlockPos f_O = new MutableBlockPos();
   private float f_P;
   private int f_Q;
   private Vec3 f_R = Vec3.ZERO;

   public FlightPathPredict() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "flight-path-predict",
         "Flight Path Predict",
         "Draws the exact flight path of bows, crossbows, tridents, pearls and other throwables, and marks where they land."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Impact");
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("bows").description("Path while drawing a bow.").defaultValue(true).build());
      this.f_p = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("crossbows").description("Path of a loaded crossbow, three paths with Multishot.").defaultValue(true).build());
      this.f_q = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tridents").description("Path while charging a trident.").defaultValue(true).build());
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("throwables").description("Ender pearls, snowballs, eggs and wind charges.").defaultValue(true).build());
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("potions").description("Splash and lingering potions and bottles o' enchanting.").defaultValue(true).build());
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("idle-preview")
            .description("Shows the full power path of bows and tridents while just holding them, not only while drawing.")
            .defaultValue(false)
            .build()
      );
      this.f_u = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hit-entities").description("The path stops at players and mobs it would hit.").defaultValue(true).build());
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-steps")
            .description("How many ticks of flight are simulated at most.")
            .defaultValue(Integer.valueOf(250))
            .range(20, 600)
            .sliderRange(50, 500)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("path-line")
            .description("Draws the flight path as a line. Off = only the landing marker (and the hit entity).")
            .defaultValue(true)
            .build()
      );
      this.f_x = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("render-mode"))
                  .description("Smooth = anti-aliased line drawn on the screen (no pixel steps, exact position). World = classic 3D lines in the world."))
               .defaultValue(FlightPathPredict.I_c.Screen))
            .build()
      );
      this.f_y = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("Theme = fades between your two accent colours. Custom = the two colours below. Rainbow = flowing rainbow."))
               .defaultValue(FlightPathPredict.I_a.Theme))
            .build()
      );
      this.f_z = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("start-color")
            .description("Colour at the start of the path (Custom).")
            .defaultValue(120, 220, 255, 255)
            .visible(() -> this.f_y.get() == FlightPathPredict.I_a.Custom)
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("end-color")
            .description("Colour at the end of the path (Custom).")
            .defaultValue(190, 110, 255, 255)
            .visible(() -> this.f_y.get() == FlightPathPredict.I_a.Custom)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("line-width").description("Thickness of the path line.").defaultValue(Double.valueOf(2.5)).range(0.5, 8.0).sliderRange(0.5, 6.0).decimalPlaces(1).build()
      );
      this.f_C = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("glow").description("A soft wide glow behind the line.").defaultValue(true).build());
      this.f_D = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("flow").description("Bright pulses run along the path.").defaultValue(true).build());
      this.f_E = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("from-hand").description("In first person the line starts at your hand instead of your eyes.").defaultValue(true).build()
      );
      this.f_F = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").description("The path stays visible behind blocks.").defaultValue(false).build());
      this.f_G = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("landing-marker").description("Rings on the spot where the projectile lands.").defaultValue(true).build());
      this.f_H = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("entity-box").description("Highlights the entity that would be hit.").defaultValue(true).build());
      this.f_I = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("hit-color").description("Colour of the highlighted entity.").defaultValue(255, 70, 95, 255).visible(() -> this.f_H.get()).build()
      );
      this.f_J = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("distance-label").description("Shows how far away the landing spot is.").defaultValue(true).build());
   }

   @Override
   public void onActivate() {
      this.f_K.clear();
   }

   @Override
   public void onDeactivate() {
      this.f_K.clear();

      for (FlightPathPredict.I_b var4 : this.f_M) {
         var4.a();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      this.f_K.clear();
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.f_u.get()) {
         for (Entity var4 : this.mc.level.entitiesForRendering()) {
            if (var4 != var2
               && var4.isAlive()
               && var4.isPickable()
               && !(var4.distanceToSqr(var2) > 40000.0)
               && !(var4 instanceof Player var5 && var5.isSpectator())
               && (var4 instanceof LivingEntity || var4 instanceof EndCrystal)) {
               this.f_K.add(var4);
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      this.f_Q = 0;
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null) {
         int var4;
         InteractionHand var5;
         if (var2.isUsingItem()) {
            var5 = var2.getUsedItemHand();
            var4 = this.a(var2, var2.getUseItem(), true);
         } else {
            var5 = InteractionHand.MAIN_HAND;
            var4 = this.a(var2, var2.getMainHandItem(), false);
            if (var4 == 0) {
               var5 = InteractionHand.OFF_HAND;
               var4 = this.a(var2, var2.getOffhandItem(), false);
            }
         }

         if (var4 == 0) {
            this.f_Q = 0;
         } else {
            float var6 = var1.f_c;
            this.f_P = var6;
            float var7 = var2.getViewYRot(var6);
            float var8 = var2.getViewXRot(var6);
            Vec3 var9 = com.duelsenjoyer.client.util.Render3DUtil.b(var2, var6);
            Vec3 var10 = var9.add(0.0, var2.getEyeY() - var2.getY() - this.f_N.f_h, 0.0);
            int var11 = Math.min(600, this.f_N.f_i > 0 ? Math.min(this.f_N.f_i, this.f_v.get()) : this.f_v.get());
            float[] var12 = new float[]{0.0F, -10.0F, 10.0F};
            this.f_L.clear();
            int var13 = 0;

            for (int var14 = this.f_K.size(); var13 < var14; var13++) {
               this.f_L.add(this.f_K.get(var13).getBoundingBox().inflate(0.3));
            }

            for (int var19 = 0; var19 < var4; var19++) {
               this.a(var3, var2, this.f_M[var19], var10, var7, var8, var12[var19], var11);
            }

            Vec3 var20 = Vec3.ZERO;
            if (this.f_E.get() && this.mc.options.getCameraType().isFirstPerson()) {
               HumanoidArm var21 = var2.getMainArm();
               boolean var15 = var5 == InteractionHand.MAIN_HAND == (var21 == HumanoidArm.RIGHT);
               double var16 = Math.toRadians(var7);
               Vec3 var18 = new Vec3(-Math.cos(var16), 0.0, -Math.sin(var16));
               var20 = var18.scale(var15 ? 0.28 : -0.28).add(0.0, -0.16, 0.0);
            }

            double var22 = System.currentTimeMillis() / 1000.0;
            this.f_Q = var4;
            this.f_R = var20;
            boolean var23 = this.f_x.get() == FlightPathPredict.I_c.Screen;

            for (int var17 = 0; var17 < var4; var17++) {
               if (var23) {
                  this.a(var3, var2, this.f_M[var17], var20, var1.f_b);
                  this.a(this.f_M[var17], var22);
               } else {
                  this.a(this.f_M[var17], var20, var22, var17 == 0);
               }
            }
         }
      }
   }

   private int a(LocalPlayer var1, ItemStack var2, boolean var3) {
      if (var2.isEmpty()) {
         return 0;
      }

      Item var4 = var2.getItem();
      FlightPathPredict.I_d var5 = this.f_N;
      var5.a();
      if (var4 instanceof BowItem) {
         if (!this.f_o.get()) {
            return 0;
         }

         float var7;
         if (var3) {
            var7 = BowItem.getPowerForTime(var1.getTicksUsingItem());
            if (var7 < 0.1F) {
               return 0;
            }
         } else {
            if (!this.f_t.get()) {
               return 0;
            }

            var7 = 1.0F;
         }

         var5.a(var7 * 3.0F);
         return 1;
      } else if (var4 instanceof CrossbowItem) {
         if (this.f_p.get() && CrossbowItem.isCharged(var2)) {
            ChargedProjectiles var6 = (ChargedProjectiles)var2.get(DataComponents.CHARGED_PROJECTILES);
            if (var6 != null && !var6.isEmpty()) {
               if (var6.contains(Items.FIREWORK_ROCKET)) {
                  var5.a(1.6);
                  var5.f_b = 0.0;
                  var5.f_c = 1.0;
                  var5.f_d = 1.0;
                  var5.f_h = 0.15000000596046448;
                  var5.f_j = 0.25;
                  var5.f_i = 40;
               } else {
                  var5.a(3.1500000953674316);
               }

               var5.f_g = false;
               return Math.min(3, var6.itemCopies().toList().size() >= 3 ? 3 : 1);
            } else {
               return 0;
            }
         } else {
            return 0;
         }
      } else if (!(var4 instanceof TridentItem)) {
         if (!(var4 instanceof EnderpearlItem) && !(var4 instanceof SnowballItem) && !(var4 instanceof EggItem)) {
            if (var4 instanceof WindChargeItem) {
               if (!this.f_r.get()) {
                  return 0;
               }

               var5.a(1.5);
               var5.f_b = 0.0;
               var5.f_c = 1.0;
               var5.f_d = 1.0;
               var5.f_h = 0.0;
               var5.f_j = 0.3125;
               var5.f_f = false;
               var5.f_i = 100;
               return 1;
            } else if (var4 instanceof ThrowablePotionItem) {
               if (!this.f_s.get()) {
                  return 0;
               }

               var5.a(0.5, 0.05, -20.0F);
               return 1;
            } else {
               if (!(var4 instanceof ExperienceBottleItem)) {
                  return 0;
               }

               if (!this.f_s.get()) {
                  return 0;
               }

               var5.a(0.699999988079071, 0.07, -20.0F);
               return 1;
            }
         } else {
            if (!this.f_r.get()) {
               return 0;
            }

            var5.a(1.5, 0.03, 0.0F);
            return 1;
         }
      } else if (this.f_q.get() && (var3 || this.f_t.get()) && com.duelsenjoyer.client.util.pathing.PathingG.a(var2, Enchantments.RIPTIDE) <= 0) {
         var5.a(2.5);
         var5.f_d = 0.9900000095367432;
         return 1;
      } else {
         return 0;
      }
   }

   private void a(ClientLevel var1, LocalPlayer var2, FlightPathPredict.I_b var3, Vec3 var4, float var5, float var6, float var7, int var8) {
      FlightPathPredict.I_d var9 = this.f_N;
      var3.a();
      double var10 = Math.toRadians(var5);
      double var12 = Math.toRadians(var6);
      double var14 = Math.toRadians(var6 + var9.f_e);
      double var16 = -Math.sin(var10) * Math.cos(var12);
      double var18 = -Math.sin(var14);
      double var20 = Math.cos(var10) * Math.cos(var12);
      if (var7 != 0.0F) {
         Vec3 var22 = LocalPlayer.calculateViewVector(var6 - 90.0F, var5);
         Vec3 var23 = a(new Vec3(var16, var18, var20), var22, Math.toRadians(var7));
         var16 = var23.x;
         var18 = var23.y;
         var20 = var23.z;
      }

      double var54 = Math.sqrt(var16 * var16 + var18 * var18 + var20 * var20);
      double var24 = var16 / var54 * var9.f_a;
      double var26 = var18 / var54 * var9.f_a;
      double var28 = var20 / var54 * var9.f_a;
      if (var9.f_g) {
         var24 += var2.getX() - var2.xo;
         var26 += var2.onGround() ? 0.0 : var2.getY() - var2.yo;
         var28 += var2.getZ() - var2.zo;
      }

      double var30 = var4.x;
      double var32 = var4.y;
      double var34 = var4.z;
      var3.a(var30, var32, var34);
      double var36 = var1.getMinY() - 32.0;

      for (int var38 = 0; var38 < var8; var38++) {
         boolean var39 = var9.f_d != var9.f_c && this.a(var1, var30, var32, var34, var9.f_j);
         if (!var9.f_f) {
            var26 -= var9.f_b;
            double var40 = var39 ? var9.f_d : var9.f_c;
            var24 *= var40;
            var26 *= var40;
            var28 *= var40;
         } else if (var39) {
            var24 *= var9.f_d;
            var26 *= var9.f_d;
            var28 *= var9.f_d;
         }

         Vec3 var56 = new Vec3(var30, var32, var34);
         Vec3 var41 = new Vec3(var30 + var24, var32 + var26, var34 + var28);
         BlockHitResult var42 = var1.clip(new ClipContext(var56, var41, Block.COLLIDER, Fluid.NONE, var2));
         Vec3 var43 = var41;
         if (var42.getType() != Type.MISS) {
            var43 = var42.getLocation();
         }

         Entity var44 = null;
         if (!this.f_K.isEmpty()) {
            double var45 = var56.distanceToSqr(var43);
            int var47 = 0;

            for (int var48 = this.f_K.size(); var47 < var48; var47++) {
               Entity var49 = this.f_K.get(var47);
               AABB var50 = this.f_L.get(var47);
               if (var50.intersects(var56, var43)) {
                  Optional var51 = var50.contains(var56) ? Optional.of(var56) : var50.clip(var56, var43);
                  if (var51.isPresent()) {
                     double var52 = var56.distanceToSqr((Vec3)var51.get());
                     if (var52 <= var45) {
                        var45 = var52;
                        var43 = (Vec3)var51.get();
                        var44 = var49;
                     }
                  }
               }
            }
         }

         var3.a(var43.x, var43.y, var43.z);
         if (var44 != null) {
            var3.f_l = var44;
            var3.f_i = var43;
            return;
         }

         if (var42.getType() != Type.MISS) {
            var3.f_i = var43;
            var3.f_j = var42.getDirection();
            var3.f_k = var42.getBlockPos().immutable();
            return;
         }

         var30 = var41.x;
         var32 = var41.y;
         var34 = var41.z;
         if (var9.f_f) {
            if (!var39) {
               var24 *= var9.f_c;
               var26 *= var9.f_c;
               var28 *= var9.f_c;
            }

            var26 -= var9.f_b;
         }

         if (var32 < var36) {
            return;
         }
      }
   }

   private boolean a(ClientLevel var1, double var2, double var4, double var6, double var8) {
      double var10 = var8 / 2.0 - 0.001;
      double var12 = var4 + 0.001;
      double var14 = var4 + var8 - 0.001;
      int var16 = (int)Math.floor(var2 - var10);
      int var17 = (int)Math.floor(var2 + var10);
      int var18 = (int)Math.floor(var12);
      int var19 = (int)Math.floor(var14);
      int var20 = (int)Math.floor(var6 - var10);
      int var21 = (int)Math.floor(var6 + var10);

      for (int var22 = var16; var22 <= var17; var22++) {
         for (int var23 = var18; var23 <= var19; var23++) {
            for (int var24 = var20; var24 <= var21; var24++) {
               FluidState var25 = var1.getFluidState(this.f_O.set(var22, var23, var24));
               if (var25.is(FluidTags.WATER) && var23 + var25.getHeight(var1, this.f_O) >= var12) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static Vec3 a(Vec3 var0, Vec3 var1, double var2) {
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      Vec3 var8 = var1.cross(var0);
      double var9 = var1.x * var0.x + var1.y * var0.y + var1.z * var0.z;
      return new Vec3(
         var0.x * var4 + var8.x * var6 + var1.x * var9 * (1.0 - var4),
         var0.y * var4 + var8.y * var6 + var1.y * var9 * (1.0 - var4),
         var0.z * var4 + var8.z * var6 + var1.z * var9 * (1.0 - var4)
      );
   }

   private void a(FlightPathPredict.I_b var1, Vec3 var2, double var3, boolean var5) {
      int var6 = var1.f_h;
      if (var6 >= 2) {
         boolean var7 = this.f_F.get();
         float var8 = this.f_B.get().floatValue();
         boolean var9 = this.f_C.get();
         boolean var10 = this.f_D.get();
         boolean var11 = var2 != Vec3.ZERO;
         double var12 = 0.0;
         double[] var14 = var1.f_a;

         for (int var15 = 1; var15 < var6; var15++) {
            var12 += a(var14, var15 - 1, var15);
         }

         if (!(var12 < 1.0E-4)) {
            double var30 = 0.0;
            Vec3 var17 = this.a(var14, 0, var2, 0.0, var12, var11);

            for (int var18 = 1; var18 < var6 && this.f_w.get(); var18++) {
               double var19 = a(var14, var18 - 1, var18);
               double var21 = var30 + var19 * 0.5;
               var30 += var19;
               Vec3 var23 = this.a(var14, var18, var2, var30, var12, var11);
               float var24 = (float)(var21 / var12);
               int var25 = this.a(var24, var3);
               float var26 = (float)Math.min(1.0, var21 / (var11 ? 0.8 : 1.6));
               var26 = var26 * var26 * (3.0F - 2.0F * var26);
               if (var10) {
                  double var27 = var21 / 3.0 - var3 * 1.4;
                  var27 -= Math.floor(var27);
                  if (var27 < 0.22) {
                     float var29 = (float)Math.sin(var27 / 0.22 * 3.141592653589793);
                     var25 = com.duelsenjoyer.client.util.Render2DUtil.a(var25, -1, 0.5F * var29);
                  }
               }

               if (var9) {
                  com.duelsenjoyer.client.util.Render3DUtil.a(var17, var23, com.duelsenjoyer.client.util.Render2DUtil.a(var25, 0.22F * var26), var8 * 3.2F, var7);
               }

               com.duelsenjoyer.client.util.Render3DUtil.a(var17, var23, com.duelsenjoyer.client.util.Render2DUtil.a(var25, var26), var8, var7);
               var17 = var23;
            }

            int var31 = this.a(1.0F, var3);
            this.a(var1, var3);
            if (this.f_G.get() && var1.f_i != null) {
               Direction var32 = var1.f_j != null ? var1.f_j : Direction.UP;
               this.a(var1, var32, var1.f_l != null ? this.f_I.get().b() | 0xFF000000 : var31, var3, var7);
            }

            if (var5 && this.f_J.get() && var1.f_i != null && this.mc.player != null) {
               double var33 = Math.sqrt(var1.f_i.distanceToSqr(this.mc.player.getEyePosition()));
               Vec3 var34 = var1.f_j != null ? Vec3.atLowerCornerOf(var1.f_j.getUnitVec3i()) : new Vec3(0.0, 1.0, 0.0);
               Vec3 var22 = var1.f_i.add(var34.scale(0.25)).add(0.0, 0.45, 0.0);
               float var35 = 0.32F * (float)Math.max(1.0, var33 / 10.0);
               com.duelsenjoyer.client.util.Render3DUtil.a(
                  String.format(Locale.ROOT, "%.1f m", var33), var22, com.duelsenjoyer.client.util.Render2DUtil.a(var31, -1, 0.6F), var35, true
               );
            }
         }
      }
   }

   private void a(FlightPathPredict.I_b var1, double var2) {
      if (var1.f_l != null && this.f_H.get()) {
         int var4 = this.f_I.get().b() | 0xFF000000;
         float var5 = 0.5F + 0.5F * (float)Math.sin(var2 * 6.0);
         AABB var6 = com.duelsenjoyer.client.util.Render3DUtil.a(var1.f_l, this.f_P).inflate(0.05);
         com.duelsenjoyer.client.util.Render3DUtil.a(
            var6, com.duelsenjoyer.client.util.Render2DUtil.a(var4, 0.12F + 0.1F * var5), com.duelsenjoyer.client.util.Render2DUtil.a(var4, 0.95F), 2.0F, true
         );
      }
   }

   private void a(ClientLevel var1, LocalPlayer var2, FlightPathPredict.I_b var3, Vec3 var4, Vec3 var5) {
      int var6 = var3.f_h;
      boolean var7 = var4 != Vec3.ZERO;
      double var8 = 0.0;
      double[] var10 = var3.f_a;

      for (int var11 = 0; var11 < var6; var11++) {
         if (var11 > 0) {
            var8 += a(var10, var11 - 1, var11);
         }

         var3.f_e[var11] = var8;
      }

      var3.f_g = var8;

      for (int var17 = 0; var17 < var6; var17++) {
         Vec3 var12 = this.a(var10, var17, var4, var3.f_e[var17], var8, var7);
         var3.f_b[var17] = var12.x;
         var3.f_c[var17] = var12.y;
         var3.f_d[var17] = var12.z;
      }

      boolean var18 = this.f_F.get();

      for (int var19 = 0; var19 < var6; var19++) {
         if (var18 || var19 % 2 == 1 && var19 != var6 - 1) {
            var3.f_f[var19] = var18 || var3.f_f[var19 - 1];
         } else {
            Vec3 var13 = new Vec3(var3.f_b[var19], var3.f_c[var19], var3.f_d[var19]);
            if (var13.distanceToSqr(var5) < 4.0) {
               var3.f_f[var19] = true;
            } else {
               Vec3 var14 = var13.subtract(var5);
               Vec3 var15 = var5.add(var14.scale(Math.max(0.0, 1.0 - 0.15 / Math.max(0.15, var14.length()))));
               BlockHitResult var16 = var1.clip(new ClipContext(var5, var15, Block.VISUAL, Fluid.NONE, var2));
               var3.f_f[var19] = var16.getType() == Type.MISS;
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_Q != 0 && this.f_x.get() == FlightPathPredict.I_c.Screen && this.mc.player != null) {
         double var2 = System.currentTimeMillis() / 1000.0;

         for (int var4 = 0; var4 < this.f_Q; var4++) {
            this.a(var1.f_a, this.f_M[var4], var2, var4 == 0);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, FlightPathPredict.I_b var2, double var3, boolean var5) {
      int var6 = var2.f_h;
      if (var6 >= 2 && !(var2.f_g < 1.0E-4)) {
         float var7 = this.f_B.get().floatValue() * 0.55F;
         boolean var8 = this.f_C.get();
         boolean var9 = this.f_D.get();
         boolean var10 = this.f_R != Vec3.ZERO;
         double[] var11 = null;

         for (int var12 = 0; var12 < var6 && this.f_w.get(); var12++) {
            double[] var13 = com.duelsenjoyer.client.util.Render2DUtil.a(new Vec3(var2.f_b[var12], var2.f_c[var12], var2.f_d[var12]));
            if (var13 != null && var11 == null && var12 > 0) {
               for (double var14 = 0.1; var14 < 0.95 && var11 == null; var14 += 0.1) {
                  var11 = com.duelsenjoyer.client.util.Render2DUtil.a(
                     new Vec3(
                        var2.f_b[var12 - 1] + (var2.f_b[var12] - var2.f_b[var12 - 1]) * var14,
                        var2.f_c[var12 - 1] + (var2.f_c[var12] - var2.f_c[var12 - 1]) * var14,
                        var2.f_d[var12 - 1] + (var2.f_d[var12] - var2.f_d[var12 - 1]) * var14
                     )
                  );
               }
            }

            if (var13 != null && var11 != null) {
               double var26 = (var2.f_e[var12 - 1] + var2.f_e[var12]) * 0.5;
               float var16 = (float)(var26 / var2.f_g);
               int var17 = this.a(var16, var3);
               float var18 = (float)Math.min(1.0, var26 / (var10 ? 0.8 : 1.6));
               var18 = var18 * var18 * (3.0F - 2.0F * var18);
               if (var9) {
                  double var19 = var26 / 3.0 - var3 * 1.4;
                  var19 -= Math.floor(var19);
                  if (var19 < 0.22) {
                     var17 = com.duelsenjoyer.client.util.Render2DUtil.a(var17, -1, 0.45F * (float)Math.sin(var19 / 0.22 * 3.141592653589793));
                  }
               }

               if (!var2.f_f[var12 - 1] || !var2.f_f[var12]) {
                  var18 *= 0.22F;
               }

               float var32 = (float)Math.max(0.7, Math.min(var7 * 2.2, var7 * 6.0 / Math.max(1.0, (var11[2] + var13[2]) * 0.5)));
               var32 = Math.max(var32, var7 * 0.6F);
               float var20 = (float)var11[0];
               float var21 = (float)var11[1];
               float var22 = (float)var13[0];
               float var23 = (float)var13[1];
               if (var8) {
                  com.duelsenjoyer.client.util.Render2DUtil.b(var1, var20, var21, var22, var23, var32 * 3.2F, com.duelsenjoyer.client.util.Render2DUtil.a(var17, 0.1F * var18));
                  com.duelsenjoyer.client.util.Render2DUtil.b(var1, var20, var21, var22, var23, var32 * 1.9F, com.duelsenjoyer.client.util.Render2DUtil.a(var17, 0.2F * var18));
               }

               com.duelsenjoyer.client.util.Render2DUtil.b(var1, var20, var21, var22, var23, var32, com.duelsenjoyer.client.util.Render2DUtil.a(var17, var18));
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, var22, var23, var32 * 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(var17, var18));
            }

            var11 = var13;
         }

         int var24 = this.a(1.0F, var3);
         if (var2.f_i != null) {
            boolean var25 = var2.f_f[var6 - 1] || this.f_F.get();
            float var27 = var25 ? 1.0F : 0.35F;
            int var15 = var2.f_l != null ? this.f_I.get().b() | 0xFF000000 : var24;
            if (this.f_G.get()) {
               this.a(var1, var2, var15, var3, var27);
            }

            if (var5 && this.f_J.get() && this.mc.player != null) {
               double var28 = Math.sqrt(var2.f_i.distanceToSqr(this.mc.player.getEyePosition()));
               Vec3 var30 = var2.f_j != null ? Vec3.atLowerCornerOf(var2.f_j.getUnitVec3i()) : new Vec3(0.0, 1.0, 0.0);
               double[] var34 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_i.add(var30.scale(0.02)));
               if (var34 != null) {
                  String var35 = String.format(Locale.ROOT, "%.1f m", var28);
                  float var36 = (float)var34[0];
                  float var37 = (float)var34[1];
                  com.duelsenjoyer.client.util.Render2DUtil.b(var1, var36, var37 - 4.0F, var36, var37 - 11.0F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var15, 0.8F * var27));
                  com.duelsenjoyer.client.util.Render2DUtil.a(var1, var35, var36, var37 - 18.0F, 0.85F, -723976, var15, var27);
               }
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, FlightPathPredict.I_b var2, int var3, double var4, float var6) {
      Direction var7 = var2.f_j != null ? var2.f_j : Direction.UP;
      Vec3 var8 = Vec3.atLowerCornerOf(var7.getUnitVec3i());
      Vec3 var9 = var7.getAxis() == Axis.Y ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
      Vec3 var10 = var7.getAxis() == Axis.Z ? new Vec3(1.0, 0.0, 0.0) : (var7.getAxis() == Axis.X ? new Vec3(0.0, 0.0, 1.0) : new Vec3(0.0, 0.0, 1.0));
      Vec3 var11 = var2.f_i.add(var8.scale(0.02));
      int var12 = com.duelsenjoyer.client.util.Render2DUtil.a(var3, -1, 0.35F);
      byte var13 = 28;
      float[] var14 = new float[var13 * 2];
      boolean var15 = true;

      for (int var16 = 0; var16 < var13; var16++) {
         double var17 = 6.283185307179586 * var16 / var13;
         double[] var19 = com.duelsenjoyer.client.util.Render2DUtil.a(var11.add(var9.scale(Math.cos(var17) * 0.32)).add(var10.scale(Math.sin(var17) * 0.32)));
         if (var19 == null) {
            var15 = false;
            break;
         }

         var14[var16 * 2] = (float)var19[0];
         var14[var16 * 2 + 1] = (float)var19[1];
      }

      if (var15) {
         for (int var26 = 0; var26 < var13; var26++) {
            int var28 = (var26 + 1) % var13;
            com.duelsenjoyer.client.util.Render2DUtil.b(
               var1,
               var14[var26 * 2],
               var14[var26 * 2 + 1],
               var14[var28 * 2],
               var14[var28 * 2 + 1],
               1.3F,
               com.duelsenjoyer.client.util.Render2DUtil.a(var12, 0.95F * var6)
            );
         }

         double[] var27 = com.duelsenjoyer.client.util.Render2DUtil.a(var11);
         if (var27 != null) {
            float var29 = (float)Math.hypot(var14[0] - var27[0], var14[1] - var27[1]);
            com.duelsenjoyer.client.util.Render2DUtil.b(
               var1, (float)var27[0], (float)var27[1], Math.max(4.0F, var29 * 1.25F), com.duelsenjoyer.client.util.Render2DUtil.a(var3, 0.3F * var6)
            );
            com.duelsenjoyer.client.util.Render2DUtil.b(var1, (float)var27[0], (float)var27[1], 6.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var3, 0.45F * var6));
            com.duelsenjoyer.client.util.Render2DUtil.a(var1, (float)var27[0], (float)var27[1], 1.6F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, var6));
            com.duelsenjoyer.client.util.Render2DUtil.b(var1, (float)var27[0], (float)var27[1], 4.0F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var12, 0.9F * var6));
         }

         float var30 = (float)(var4 * 0.9 % 1.0);
         double var18 = 0.32 + var30 * 0.55;
         float var20 = 0.7F * (1.0F - var30) * (1.0F - var30) * var6;
         double[] var21 = null;

         for (int var22 = 0; var22 <= var13; var22++) {
            double var23 = 6.283185307179586 * var22 / var13;
            double[] var25 = com.duelsenjoyer.client.util.Render2DUtil.a(var11.add(var9.scale(Math.cos(var23) * var18)).add(var10.scale(Math.sin(var23) * var18)));
            if (var25 != null && var21 != null) {
               com.duelsenjoyer.client.util.Render2DUtil.b(
                  var1, (float)var21[0], (float)var21[1], (float)var25[0], (float)var25[1], 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var3, var20)
               );
            }

            var21 = var25;
         }
      }
   }

   private void a(FlightPathPredict.I_b var1, Direction var2, int var3, double var4, boolean var6) {
      Vec3 var7 = Vec3.atLowerCornerOf(var2.getUnitVec3i());
      Vec3 var8;
      Vec3 var9;
      switch (var2.getAxis()) {
         case X:
            var8 = new Vec3(0.0, 1.0, 0.0);
            var9 = new Vec3(0.0, 0.0, 1.0);
            break;
         case Y:
            var8 = new Vec3(1.0, 0.0, 0.0);
            var9 = new Vec3(0.0, 0.0, 1.0);
            break;
         default:
            var8 = new Vec3(1.0, 0.0, 0.0);
            var9 = new Vec3(0.0, 1.0, 0.0);
      }

      Vec3 var10 = var1.f_i.add(var7.scale(0.02));
      int var11 = com.duelsenjoyer.client.util.Render2DUtil.a(var3, -1, 0.35F);
      a(var10, var8, var9, 0.3, 32, com.duelsenjoyer.client.util.Render2DUtil.a(var11, 0.95F), 2.5F, var6);
      a(var10, var8, var9, 0.06, 10, com.duelsenjoyer.client.util.Render2DUtil.a(var11, 0.95F), 3.0F, var6);
      float var12 = (float)(var4 * 1.1 % 1.0);
      a(var10, var8, var9, 0.3 + var12 * 0.6, 32, com.duelsenjoyer.client.util.Render2DUtil.a(var3, 0.75F * (1.0F - var12) * (1.0F - var12)), 2.0F, var6);
      if (var1.f_k != null && var1.f_l == null) {
         double var13 = var2.getAxis().choose(var1.f_i.x, var1.f_i.y, var1.f_i.z) + var2.getAxisDirection().getStep() * 0.004;
         BlockPos var15 = var1.f_k;
         Vec3[] var16 = a(var2, var15, var13);
         int var17 = com.duelsenjoyer.client.util.Render2DUtil.a(var3, 0.16F);
         com.duelsenjoyer.client.util.Render3DUtil.a(var16[0], var16[1], var16[2], var16[3], var17, com.duelsenjoyer.client.util.Render2DUtil.a(var3, 0.6F), 1.5F, var6);
         com.duelsenjoyer.client.util.Render3DUtil.a(var16[3], var16[2], var16[1], var16[0], var17, 0, 1.0F, var6);
      }
   }

   private static Vec3[] a(Direction var0, BlockPos var1, double var2) {
      double var4 = var1.getX();
      double var6 = var1.getY();
      double var8 = var1.getZ();

      return switch (var0.getAxis()) {
         case X -> new Vec3[]{
            new Vec3(var2, var6, var8), new Vec3(var2, var6 + 1.0, var8), new Vec3(var2, var6 + 1.0, var8 + 1.0), new Vec3(var2, var6, var8 + 1.0)
         };
         case Y -> new Vec3[]{
            new Vec3(var4, var2, var8), new Vec3(var4 + 1.0, var2, var8), new Vec3(var4 + 1.0, var2, var8 + 1.0), new Vec3(var4, var2, var8 + 1.0)
         };
         default -> new Vec3[]{
            new Vec3(var4, var6, var2), new Vec3(var4 + 1.0, var6, var2), new Vec3(var4 + 1.0, var6 + 1.0, var2), new Vec3(var4, var6 + 1.0, var2)
         };
      };
   }

   private static void a(Vec3 var0, Vec3 var1, Vec3 var2, double var3, int var5, int var6, float var7, boolean var8) {
      if (var6 >>> 24 != 0) {
         Vec3 var9 = var0.add(var1.scale(var3));

         for (int var10 = 1; var10 <= var5; var10++) {
            double var11 = 6.283185307179586 * var10 / var5;
            Vec3 var13 = var0.add(var1.scale(Math.cos(var11) * var3)).add(var2.scale(Math.sin(var11) * var3));
            com.duelsenjoyer.client.util.Render3DUtil.a(var9, var13, var6, var7, var8);
            var9 = var13;
         }
      }
   }

   private Vec3 a(double[] var1, int var2, Vec3 var3, double var4, double var6, boolean var8) {
      double var9 = var1[var2 * 3];
      double var11 = var1[var2 * 3 + 1];
      double var13 = var1[var2 * 3 + 2];
      if (var8) {
         double var15 = var6 > 1.0E-4 ? Math.max(0.0, 1.0 - var4 / var6) : 0.0;
         var9 += var3.x * var15;
         var11 += var3.y * var15;
         var13 += var3.z * var15;
      }

      return new Vec3(var9, var11, var13);
   }

   private static double a(double[] var0, int var1, int var2) {
      double var3 = var0[var2 * 3] - var0[var1 * 3];
      double var5 = var0[var2 * 3 + 1] - var0[var1 * 3 + 1];
      double var7 = var0[var2 * 3 + 2] - var0[var1 * 3 + 2];
      return Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
   }

   private int a(float var1, double var2) {
      return switch ((FlightPathPredict.I_a)this.f_y.get()) {
         case Theme -> com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000, com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000, var1);
         case Custom -> com.duelsenjoyer.client.util.Render2DUtil.a(this.f_z.get().b() | 0xFF000000, this.f_A.get().b() | 0xFF000000, var1);
         case Rainbow -> 0xFF000000 | Color.HSBtoRGB((float)((var1 * 0.6 + var2 * 0.25) % 1.0), 0.65F, 1.0F) & 16777215;
      };
   }

   public enum I_a {
      Theme("Theme"),
      Custom("Custom"),
      Rainbow("Rainbow");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_b {
      final double[] f_a = new double[1806];
      final double[] f_b = new double[602];
      final double[] f_c = new double[602];
      final double[] f_d = new double[602];
      final double[] f_e = new double[602];
      final boolean[] f_f = new boolean[602];
      double f_g;
      int f_h;
      Vec3 f_i;
      Direction f_j;
      BlockPos f_k;
      Entity f_l;

      void a() {
         this.f_h = 0;
         this.f_i = null;
         this.f_j = null;
         this.f_k = null;
         this.f_l = null;
      }

      void a(double var1, double var3, double var5) {
         if (this.f_h < 602) {
            this.f_a[this.f_h * 3] = var1;
            this.f_a[this.f_h * 3 + 1] = var3;
            this.f_a[this.f_h * 3 + 2] = var5;
            this.f_h++;
         }
      }
   }

   public enum I_c {
      Screen("Smooth (screen)"),
      World("World lines");

      private final String display;

      I_c(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_d {
      double f_a;
      double f_b;
      double f_c;
      double f_d;
      float f_e;
      boolean f_f;
      boolean f_g;
      double f_h;
      int f_i;
      double f_j;

      void a() {
         this.f_a = 0.0;
         this.f_b = 0.0;
         this.f_c = 0.99;
         this.f_d = 0.6;
         this.f_e = 0.0F;
         this.f_f = true;
         this.f_g = true;
         this.f_h = 0.10000000149011612;
         this.f_i = 0;
         this.f_j = 0.25;
      }

      void a(double var1) {
         this.f_a = var1;
         this.f_b = 0.05;
         this.f_c = 0.9900000095367432;
         this.f_d = 0.6000000238418579;
         this.f_j = 0.5;
         this.f_f = true;
      }

      void a(double var1, double var3, float var5) {
         this.f_a = var1;
         this.f_b = var3;
         this.f_c = 0.9900000095367432;
         this.f_d = 0.800000011920929;
         this.f_j = 0.25;
         this.f_e = var5;
         this.f_f = false;
      }
   }
}
