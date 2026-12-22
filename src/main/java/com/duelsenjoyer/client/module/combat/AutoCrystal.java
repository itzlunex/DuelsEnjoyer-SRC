package com.duelsenjoyer.client.module.combat;

import com.duelsenjoyer.client.mixin.MinecraftClientAccessor;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoCrystal extends com.duelsenjoyer.client.module.Module {
   private static AutoCrystal f_m;
   private static final com.duelsenjoyer.client.util.RotationUtil.I_f f_n = com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.a(true).b(true);
   private final com.duelsenjoyer.client.setting.SettingGroup f_o = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.SettingGroup f_p = this.settings.createGroup("Target");
   private final com.duelsenjoyer.client.setting.SettingGroup f_q = this.settings.createGroup("Safety");
   private final com.duelsenjoyer.client.setting.Setting<AutoCrystal.I_a> f_r = this.f_o
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description("Click Or Hold = one right click places a crystal and blows it up, holding keeps going. Always = whenever you hold crystals."))
               .defaultValue(AutoCrystal.I_a.ClickOrHold))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoCrystal.I_b> f_s = this.f_o
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("speed"))
                     .title("Speed"))
                  .description("Fast = hits a crystal the moment it appears and places the next one in the same tick. Custom = your own delays."))
               .defaultValue(AutoCrystal.I_b.Fast))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("silent-aim")
            .title("Silent Aim")
            .description(
               "Turns your head on the server when your crosshair would miss the crystal (for example when you look at the side of the obsidian). Your camera does not move."
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoCrystal.I_c> f_u = this.f_o
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("place-spot"))
                     .title("Place Spot"))
                  .description(
                     "Crosshair = the obsidian/bedrock you aim at. Best Near Target = the spot that hurts the closest enemy most (your server-side head turns there first)."
                  ))
               .defaultValue(AutoCrystal.I_c.Crosshair))
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_v = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("place-delay")
            .title("Place Delay")
            .description("Ticks after hitting a crystal before the next one is placed (random inside the span, 20 ticks = 1 second). 0 = the next tick.")
            .defaultValue(0.0, 1.0)
            .range(0.0, 20.0)
            .sliderRange(0.0, 10.0)
            .unit("ticks")
            .visible(() -> this.f_s.get() == AutoCrystal.I_b.Custom)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_w = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("break-delay")
            .title("Break Delay")
            .description("Ticks between a crystal appearing and hitting it (random inside the span, 20 ticks = 1 second). 0 = the first tick it is there.")
            .defaultValue(1.0, 2.0)
            .range(0.0, 20.0)
            .sliderRange(0.0, 10.0)
            .unit("ticks")
            .visible(() -> this.f_s.get() == AutoCrystal.I_b.Custom)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("anti-weakness")
            .title("Anti Weakness")
            .description(
               "With Weakness your hand does no damage to crystals: switches to your best weapon, hits a tick later and switches back to crystals to place. (Crystal Optimizer's anti weakness is used instead when it is on.)"
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_y = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("target-range")
            .title("Target Range")
            .description("Best Near Target: how far away (blocks) the enemy may be.")
            .defaultValue(Double.valueOf(10.0))
            .range(3.0, 16.0)
            .sliderRange(3.0, 16.0)
            .decimalPlaces(0)
            .visible(() -> this.f_u.get() == AutoCrystal.I_c.BestNearTarget)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("min-damage")
            .title("Min Damage To Target")
            .description("Best Near Target: a spot must deal at least this much damage (health points, 2 = one heart) to the enemy.")
            .defaultValue(Double.valueOf(4.0))
            .range(0.0, 36.0)
            .sliderRange(0.0, 20.0)
            .decimalPlaces(1)
            .visible(() -> this.f_u.get() == AutoCrystal.I_c.BestNearTarget)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hostiles")
            .title("Also Mobs")
            .description("Best Near Target: hostile mobs count as targets too (players always do, never friends).")
            .defaultValue(false)
            .visible(() -> this.f_u.get() == AutoCrystal.I_c.BestNearTarget)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("self-damage-safety")
            .title("Self-Damage Safety")
            .description(
               "Never places or hits a crystal whose blast would hurt you more than the limits below (vanilla damage formula incl. armor, Blast Protection, Resistance and blocks in between)."
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_C = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("max-self-damage")
            .title("Max Self Damage")
            .description("Most damage (health points, 2 = one heart) one crystal may do to you.")
            .defaultValue(Double.valueOf(10.0))
            .range(0.0, 40.0)
            .sliderRange(0.0, 20.0)
            .decimalPlaces(1)
            .visible(() -> this.f_B.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_D = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("keep-health")
            .title("Keep Health Above")
            .description("Health (incl. absorption) you must have left after the blast. A totem pop counts as a loss.")
            .defaultValue(Double.valueOf(4.0))
            .range(0.0, 36.0)
            .sliderRange(0.0, 20.0)
            .decimalPlaces(1)
            .visible(() -> this.f_B.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ignore-with-totem")
            .title("Ignore With Totem")
            .description("With a totem in one of your hands the limits above do not stop a crystal (you may pop).")
            .defaultValue(true)
            .visible(() -> this.f_B.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("protect-friends")
            .title("Protect Friends")
            .description("No crystals within 6 blocks of a friend (needs the friends option 'No projectiles at friends').")
            .defaultValue(true)
            .build()
      );
   private int f_G;
   private BlockPos f_H;
   private long f_I;
   private final Int2LongOpenHashMap f_J = new Int2LongOpenHashMap();
   private final Int2IntOpenHashMap f_K = new Int2IntOpenHashMap();
   private final Map<BlockPos, Long> f_L = new HashMap<>();
   private BlockPos f_M;
   private long f_N = -1L;
   private BlockPos f_O;
   private long f_P = -1L;
   private long f_Q = -1L;
   private long f_R = -1000L;
   private boolean f_S;
   private int f_T = -1;
   private int f_U = -1;
   private long f_V;
   private Vec3 f_W;
   private static final double[][] f_X = new double[][]{
      {0.5, 1.0, 0.5},
      {0.2, 1.0, 0.5},
      {0.8, 1.0, 0.5},
      {0.5, 1.0, 0.2},
      {0.5, 1.0, 0.8},
      {0.0, 0.5, 0.5},
      {1.0, 0.5, 0.5},
      {0.5, 0.5, 0.0},
      {0.5, 0.5, 1.0},
      {0.5, 0.0, 0.5}
   };
   private final List<BlockPos> f_Y = new ArrayList<>();

   public AutoCrystal() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-crystal",
         "Auto Crystal",
         "One right click on obsidian or bedrock places a crystal and blows it up by itself. Hold right click to keep going. With self-damage safety."
      );
      f_m = this;
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.a();
      this.c();
      com.duelsenjoyer.client.util.RotationUtil.a(this);
   }

   private void a() {
      this.f_G = 0;
      this.f_H = null;
      this.f_J.clear();
      this.f_K.clear();
      this.f_L.clear();
      this.f_M = null;
      this.f_N = -1L;
      this.f_O = null;
      this.f_P = -1L;
   }

   public static boolean a(HitResult var0) {
      AutoCrystal var1 = f_m;
      if (var1 != null && var1.isActive() && !var1.f_S) {
         LocalPlayer var2 = var1.mc.player;
         if (var2 != null && var1.mc.level != null && var1.mc.gameMode != null && var1.a(var2) && var1.b(var2)) {
            BlockPos var3 = var1.f_u.get() == AutoCrystal.I_c.BestNearTarget ? var1.m(var2) : null;
            if (var3 == null) {
               var3 = var1.b(var0);
            }

            if (var3 == null) {
               return false;
            }

            var1.a(var3);
            if (var1.f_Q != com.duelsenjoyer.client.util.InventoryUtil.b()) {
               var1.c(var2);
            }

            return true;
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
      if (this.f_G > 0) {
         this.f_G--;
      }

      long var3 = com.duelsenjoyer.client.util.InventoryUtil.b();
      if (!this.f_J.isEmpty()) {
         this.f_J.int2LongEntrySet().removeIf(var2x -> var3 - var2x.getLongValue() > 40L);
      }

      if (this.f_K.size() > 256) {
         this.f_K.clear();
      }

      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         long var5 = (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 30L;
         this.f_L.values().removeIf(var4 -> var3 - var4 > var5);
         if (this.f_T >= 0 && var2.getInventory().getSelectedSlot() != this.f_U) {
            this.f_T = -1;
         }

         if (!this.a(var2)) {
            this.f_M = null;
            this.c();
         } else {
            if ((this.f_r.get() == AutoCrystal.I_a.Always || this.mc.options.keyUse.isDown()) && this.b(var2)) {
               BlockPos var7 = this.f_u.get() == AutoCrystal.I_c.BestNearTarget ? this.m(var2) : this.b(this.j(var2));
               if (var7 != null) {
                  this.a(var7);
               } else if (this.f_u.get() == AutoCrystal.I_c.BestNearTarget) {
                  this.f_M = null;
               }
            }

            if (this.f_M != null && var3 > this.f_N) {
               this.f_M = null;
            }

            if (this.f_M == null && this.f_L.isEmpty()) {
               this.c();
            } else {
               this.c(var2);
            }
         }
      } else {
         this.a();
         this.f_T = -1;
      }
   }

   private void a(BlockPos var1) {
      this.f_M = var1.immutable();
      this.f_N = com.duelsenjoyer.client.util.InventoryUtil.b() + (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 4L;
   }

   private boolean a(LocalPlayer var1) {
      return var1.isAlive() && !var1.isSpectator() && !var1.isUsingItem() && this.mc.gui.screen() == null;
   }

   private boolean b(LocalPlayer var1) {
      return var1.getMainHandItem().is(Items.END_CRYSTAL)
         || var1.getOffhandItem().is(Items.END_CRYSTAL) && !com.duelsenjoyer.client.util.BlockUseUtil.a(var1.getMainHandItem())
         || this.f_T >= 0 && com.duelsenjoyer.client.util.InventoryUtil.a(Items.END_CRYSTAL).a();
   }

   private void c(LocalPlayer var1) {
      this.f_Q = com.duelsenjoyer.client.util.InventoryUtil.b();
      if (!CrystalOptimizer.b() && !this.mc.gameMode.isDestroying()) {
         EndCrystal var2 = this.d(var1);
         if (var2 != null) {
            int var3 = this.f_s.get() == AutoCrystal.I_b.Fast ? 0 : this.f_K.computeIfAbsent(var2.getId(), var1x -> this.f_w.randomInt());
            if (!this.c(var1, var2)) {
               this.h(var1);
               return;
            }

            if (!this.a(var1, var2)) {
               this.a(this.a(var1, var2.blockPosition().below(), var2.getBoundingBox()));
               return;
            }

            this.b();
            if (var2.tickCount < var3 || !this.b(var1, var2) || CrystalOptimizer.b()) {
               return;
            }
         }

         if (this.f_M == null) {
            this.g(var1);
         } else if (this.f_G > 0 || !this.c(var1, this.f_M)) {
            this.g(var1);
         } else if (!this.b(var1, this.f_M)) {
            this.h(var1);
            this.f_M = null;
         } else {
            BlockHitResult var4 = this.a(var1, this.e(var1), this.f(var1));
            if (var4 != null && var4.getBlockPos().equals(this.f_M)) {
               this.b();
               this.a(var1, var4);
            } else {
               this.a(this.a(var1, this.f_M));
            }
         }
      }
   }

   private EndCrystal d(LocalPlayer var1) {
      EndCrystal var2 = null;
      double var3 = 1.7976931348623157E308;
      Vec3 var5 = var1.getEyePosition();
      double var6 = var1.entityInteractionRange();

      for (EndCrystal var9 : this.mc.level.getEntitiesOfClass(EndCrystal.class, var1.getBoundingBox().inflate(var6 + 1.0), Entity::isAlive)) {
         double var10 = var9.getBoundingBox().distanceToSqr(var5);
         if (!var9.isRemoved() && !this.b(var9) && !(var10 > var6 * var6) && (this.a(var9) || this.f_M != null && this.a(var9, this.f_M)) && var10 < var3) {
            var3 = var10;
            var2 = var9;
         }
      }

      return var2 == null && this.f_M != null && this.f_u.get() == AutoCrystal.I_c.BestNearTarget ? this.l(var1) : var2;
   }

   private boolean a(EndCrystal var1) {
      return this.f_L.containsKey(var1.blockPosition().below());
   }

   private boolean a(EndCrystal var1, BlockPos var2) {
      return var1.getBoundingBox().intersects(b(var2));
   }

   private static AABB b(BlockPos var0) {
      return new AABB(var0.getX(), var0.getY() + 1, var0.getZ(), var0.getX() + 1, var0.getY() + 3, var0.getZ() + 1);
   }

   private float e(LocalPlayer var1) {
      return com.duelsenjoyer.client.util.RotationUtil.e() ? com.duelsenjoyer.client.util.RotationUtil.f_g : var1.getYRot();
   }

   private float f(LocalPlayer var1) {
      return com.duelsenjoyer.client.util.RotationUtil.e() ? com.duelsenjoyer.client.util.RotationUtil.f_h : var1.getXRot();
   }

   private boolean a(LocalPlayer var1, EndCrystal var2) {
      return CrystalOptimizer.a(var1, this.e(var1), this.f(var1), var2);
   }

   private void a(Vec3 var1) {
      if (var1 != null && this.f_t.get()) {
         this.f_W = var1;
         com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var1), 70, f_n);
      }
   }

   private void b() {
      if (com.duelsenjoyer.client.util.RotationUtil.b(this) && this.f_W != null) {
         this.a(this.f_W);
      }
   }

   private void g(LocalPlayer var1) {
      Iterator var2 = this.f_L.keySet().iterator();
      if (var2.hasNext()) {
         BlockPos var3 = (BlockPos)var2.next();
         AABB var4 = c(var3);
         Vec3 var5 = var1.getEyePosition();
         Vec3 var6 = com.duelsenjoyer.client.util.RotationUtil.d(this.e(var1), this.f(var1)).scale(var1.entityInteractionRange());
         if (!var4.contains(var5) && !var4.clip(var5, var5.add(var6)).isPresent()) {
            this.a(this.a(var1, var3, var4));
         } else {
            this.b();
         }
      }
   }

   private static AABB c(BlockPos var0) {
      double var1 = var0.getX() + 0.5;
      double var3 = var0.getZ() + 0.5;
      return new AABB(var1 - 1.0, var0.getY() + 1.0, var3 - 1.0, var1 + 1.0, var0.getY() + 3.0, var3 + 1.0);
   }

   private Vec3 a(LocalPlayer var1, BlockPos var2, AABB var3) {
      Vec3 var4 = var1.getEyePosition();
      double var5 = var1.entityInteractionRange();
      Vec3 var7 = this.a(var1, var2);
      if (var7 != null) {
         Vec3 var8 = var3.contains(var4) ? var4 : (Vec3)var3.clip(var4, var7).orElse(null);
         if (var8 != null && var8.distanceToSqr(var4) < (var5 - 0.05) * (var5 - 0.05)) {
            return var7;
         }
      }

      Vec3[] var14 = new Vec3[]{com.duelsenjoyer.client.util.RotationUtil.a(var3, var4), var3.getCenter(), var3.getCenter().add(0.0, 0.8, 0.0)};

      for (Vec3 var12 : var14) {
         Vec3 var13 = var3.contains(var4) ? var4 : (Vec3)var3.clip(var4, var4.add(var12.subtract(var4).normalize().scale(var5))).orElse(null);
         if (var13 != null && com.duelsenjoyer.client.util.RotationUtil.c(var13)) {
            return var12;
         }
      }

      return null;
   }

   private Vec3 a(LocalPlayer var1, BlockPos var2) {
      Vec3 var3 = var1.getEyePosition();

      for (int var4 = 0; var4 < f_X.length; var4++) {
         Vec3 var5 = new Vec3(var2.getX() + f_X[var4][0], var2.getY() + f_X[var4][1], var2.getZ() + f_X[var4][2]);
         if (!(var5.distanceToSqr(var3) > var1.blockInteractionRange() * var1.blockInteractionRange())) {
            BlockHitResult var6 = this.mc
               .level
               .clip(new ClipContext(var3, var5.add(var5.subtract(var3).normalize().scale(0.02)), Block.OUTLINE, Fluid.NONE, var1));
            if (var6.getType() == Type.BLOCK && var6.getBlockPos().equals(var2)) {
               return var5;
            }
         }
      }

      return null;
   }

   private boolean b(LocalPlayer var1, EndCrystal var2) {
      if (this.i(var1)) {
         if (!this.f_x.get()) {
            return false;
         }

         if (!CrystalHelper.b(var1.getMainHandItem())) {
            int var4 = CrystalHelper.d();
            if (var4 >= 0) {
               this.a(var1, var4);
               this.f_V = com.duelsenjoyer.client.util.InventoryUtil.b();
            }

            return false;
         }

         if (com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_V < 1L) {
            return false;
         }
      }

      BlockPos var3 = var2.blockPosition().below();
      if (var3.equals(this.f_H)) {
         this.f_H = null;
      }

      CrystalHelper.b(var1, var2);
      this.f_L.remove(var3);
      this.f_J.put(var2.getId(), com.duelsenjoyer.client.util.InventoryUtil.b());
      this.f_G = this.f_s.get() == AutoCrystal.I_b.Fast ? 0 : 1 + this.f_v.randomInt();
      return true;
   }

   private void a(LocalPlayer var1, BlockHitResult var2) {
      boolean var3 = var1.getMainHandItem().is(Items.END_CRYSTAL);
      boolean var4 = var1.getOffhandItem().is(Items.END_CRYSTAL);
      if (!var3 && !var4) {
         com.duelsenjoyer.client.util.SlotRef var5 = com.duelsenjoyer.client.util.InventoryUtil.a(Items.END_CRYSTAL);
         if (!var5.a() || var5.h() < 0 || var5.h() > 8) {
            return;
         }

         this.a(var1, var5.h());
      }

      if (!var1.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance())) {
         HitResult var10 = this.mc.hitResult;
         Entity var6 = this.mc.crosshairPickEntity;
         this.mc.hitResult = var2;
         this.mc.crosshairPickEntity = null;
         this.f_S = true;

         try {
            ((MinecraftClientAccessor)this.mc).ismet$doItemUse();
         } finally {
            this.f_S = false;
            this.mc.hitResult = var10;
            this.mc.crosshairPickEntity = var6;
         }

         BlockPos var7 = var2.getBlockPos().immutable();
         this.f_H = var7;
         this.f_I = com.duelsenjoyer.client.util.InventoryUtil.b();
         this.f_L.put(var7, this.f_I);
         this.f_M = null;
      }
   }

   private void h(LocalPlayer var1) {
      long var2 = com.duelsenjoyer.client.util.InventoryUtil.b();
      if (var2 - this.f_R > 60L) {
         this.f_R = var2;
         com.duelsenjoyer.client.module.social.NotificationToastRenderer.a(
            com.duelsenjoyer.client.Lang.a("Auto Crystal"), com.duelsenjoyer.client.Lang.a("Too dangerous here (Safety settings)"), -495247
         );
      }
   }

   private void a(LocalPlayer var1, int var2) {
      int var3 = var1.getInventory().getSelectedSlot();
      if (var3 != var2) {
         if (this.f_T < 0) {
            this.f_T = var3;
         }

         this.f_U = var2;
         com.duelsenjoyer.client.util.InventoryUtil.a(var2);
      }
   }

   private void c() {
      if (this.f_T >= 0) {
         int var1 = this.f_T;
         this.f_T = -1;
         if (this.mc.player != null && this.mc.player.getInventory().getSelectedSlot() == this.f_U && this.f_U != var1) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var1);
         }
      }
   }

   private boolean i(LocalPlayer var1) {
      return var1.hasEffect(MobEffects.WEAKNESS) && var1.getAttributeValue(Attributes.ATTACK_DAMAGE) <= 0.0 && !CrystalOptimizer.a();
   }

   private HitResult j(LocalPlayer var1) {
      for (EndCrystal var3 : this.mc
         .level
         .getEntitiesOfClass(EndCrystal.class, var1.getBoundingBox().inflate(var1.entityInteractionRange() + 1.0), Entity::isAlive)) {
         if (!this.b(var3) && CrystalOptimizer.a(var1, var1.getYRot(), var1.getXRot(), var3)) {
            BlockHitResult var4 = this.a(var1, var1.getYRot(), var1.getXRot());
            return (HitResult)(var4 != null && this.d(var4.getBlockPos()) ? var4 : new EntityHitResult(var3));
         }
      }

      return this.a(var1, var1.getYRot(), var1.getXRot());
   }

   private BlockHitResult a(LocalPlayer var1, float var2, float var3) {
      Vec3 var4 = var1.getEyePosition();
      Vec3 var5 = var4.add(com.duelsenjoyer.client.util.RotationUtil.d(var2, var3).scale(var1.blockInteractionRange()));
      BlockHitResult var6 = this.mc.level.clip(new ClipContext(var4, var5, Block.OUTLINE, Fluid.NONE, var1));
      return var6.getType() == Type.BLOCK ? var6 : null;
   }

   private boolean b(EndCrystal var1) {
      return this.f_J.containsKey(var1.getId())
         && com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_J.get(var1.getId()) <= (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 3L;
   }

   private BlockPos b(HitResult var1) {
      if (this.mc.level == null) {
         return null;
      } else if (var1 instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK && this.d(var2.getBlockPos())) {
         return var2.getBlockPos();
      } else if (var1 instanceof EntityHitResult var5 && var5.getEntity() instanceof EndCrystal var3) {
         BlockPos var6 = var3.blockPosition().below();
         return this.d(var6) ? var6 : null;
      } else {
         return null;
      }
   }

   private boolean d(BlockPos var1) {
      BlockState var2 = this.mc.level.getBlockState(var1);
      return var2.is(Blocks.OBSIDIAN) || var2.is(Blocks.BEDROCK);
   }

   private static Vec3 e(BlockPos var0) {
      return new Vec3(var0.getX() + 0.5, var0.getY() + 1.0, var0.getZ() + 0.5);
   }

   private boolean b(LocalPlayer var1, BlockPos var2) {
      Vec3 var3 = e(var2);
      return this.f_F.get() && CrystalHelper.a(var3, 6.0, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES) ? false : this.a(var1, var3);
   }

   private boolean a(LocalPlayer var1, Vec3 var2) {
      return this.f_B.get() && (!this.f_E.get() || !var1.getMainHandItem().is(Items.TOTEM_OF_UNDYING) && !var1.getOffhandItem().is(Items.TOTEM_OF_UNDYING))
         ? ExplosionDamageUtil.a(ExplosionDamageUtil.a(var1, var2, 6.0F, null), this.f_C.get(), this.f_D.get())
         : true;
   }

   private boolean c(LocalPlayer var1, BlockPos var2) {
      if (this.d(var2) && this.mc.level.getBlockState(var2.above()).isAir()) {
         if (var2.equals(this.f_H) && com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_I <= (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 3L) {
            return false;
         }

         if (!var1.getMainHandItem().is(Items.END_CRYSTAL)
            && !var1.getOffhandItem().is(Items.END_CRYSTAL)
            && !com.duelsenjoyer.client.util.InventoryUtil.a(Items.END_CRYSTAL).a()) {
            return false;
         }

         BlockPos var3 = var2.above();
         AABB var4 = new AABB(var3.getX(), var3.getY(), var3.getZ(), var3.getX() + 1, var3.getY() + 2, var3.getZ() + 1);

         for (Entity var6 : this.mc.level.getEntities(null, var4)) {
            if (!(var6 instanceof EndCrystal var7) || !this.f_J.containsKey(var7.getId())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean c(LocalPlayer var1, EndCrystal var2) {
      if (var2.isAlive() && !var2.isRemoved() && !this.b(var2)) {
         Vec3 var3 = var2.position();
         return this.f_F.get() && CrystalHelper.a(var3, 6.0, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES) ? false : this.a(var1, var3);
      } else {
         return false;
      }
   }

   private LivingEntity k(LocalPlayer var1) {
      LivingEntity var2 = null;
      double var3 = this.f_y.get() * this.f_y.get();

      for (Entity var6 : this.mc.level.entitiesForRendering()) {
         if (var6 instanceof LivingEntity var7
            && var6 != var1
            && CrystalHelper.a(var6, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES, true, this.f_A.get(), false, true)) {
            double var8 = var7.distanceToSqr(var1);
            if (var8 < var3) {
               var3 = var8;
               var2 = var7;
            }
         }
      }

      return var2;
   }

   private EndCrystal l(LocalPlayer var1) {
      LivingEntity var2 = this.k(var1);
      if (var2 == null) {
         return null;
      }

      double var3 = var1.entityInteractionRange();
      Vec3 var5 = var1.getEyePosition();
      AABB var6 = var1.getBoundingBox().inflate(var3 + 1.0);

      for (EndCrystal var8 : this.mc.level.getEntitiesOfClass(EndCrystal.class, var6, Entity::isAlive)) {
         if (var8.getBoundingBox().distanceToSqr(var5) <= var3 * var3 && this.c(var1, var8) && ExplosionDamageUtil.a(var2, var8.position(), 6.0F, null) >= this.f_z.get()) {
            return var8;
         }
      }

      return null;
   }

   private BlockPos m(LocalPlayer var1) {
      long var2 = com.duelsenjoyer.client.util.InventoryUtil.b();
      if (var2 - this.f_P >= 2L || this.f_O != null && !this.d(this.f_O)) {
         this.f_P = var2;
         this.f_O = this.n(var1);
      }

      return this.f_O;
   }

   private BlockPos n(LocalPlayer var1) {
      LivingEntity var2 = this.k(var1);
      if (var2 == null) {
         return null;
      }

      Vec3 var3 = var1.getEyePosition();
      double var4 = var1.blockInteractionRange();
      int var6 = (int)Math.ceil(var4);
      BlockPos var7 = BlockPos.containing(var3);
      this.f_Y.clear();
      MutableBlockPos var8 = new MutableBlockPos();

      for (int var9 = -var6; var9 <= var6; var9++) {
         for (int var10 = -var6; var10 <= var6; var10++) {
            for (int var11 = -var6; var11 <= var6; var11++) {
               var8.set(var7.getX() + var9, var7.getY() + var10, var7.getZ() + var11);
               if (this.d(var8)
                  && this.mc.level.getBlockState(var8.above()).isAir()
                  && !(var3.distanceToSqr(var8.getX() + 0.5, var8.getY() + 1.0, var8.getZ() + 0.5) > var4 * var4)
                  && !(var2.distanceToSqr(var8.getX() + 0.5, var8.getY() + 1.0, var8.getZ() + 0.5) > 64.0)) {
                  this.f_Y.add(var8.immutable());
               }
            }
         }
      }

      Vec3 var21 = var2.position();
      this.f_Y
         .sort(
            (var1x, var2x) -> Double.compare(
               var21.distanceToSqr(var1x.getX() + 0.5, var1x.getY() + 1.0, var1x.getZ() + 0.5),
               var21.distanceToSqr(var2x.getX() + 0.5, var2x.getY() + 1.0, var2x.getZ() + 0.5)
            )
         );
      BlockPos var22 = null;
      float var23 = this.f_z.get().floatValue();
      int var12 = Math.min(24, this.f_Y.size());

      for (int var13 = 0; var13 < var12; var13++) {
         BlockPos var14 = this.f_Y.get(var13);
         BlockPos var15 = var14.above();
         AABB var16 = new AABB(var15.getX(), var15.getY(), var15.getZ(), var15.getX() + 1, var15.getY() + 2, var15.getZ() + 1);
         boolean var17 = false;

         for (Entity var19 : this.mc.level.getEntities(null, var16)) {
            if (!(var19 instanceof EndCrystal)) {
               var17 = true;
               break;
            }
         }

         if (!var17) {
            Vec3 var24 = e(var14);
            BlockHitResult var25 = this.mc.level.clip(new ClipContext(var3, var24.add(0.0, -0.01, 0.0), Block.OUTLINE, Fluid.NONE, var1));
            if (var25.getType() != Type.BLOCK || var25.getBlockPos().equals(var14)) {
               float var20 = ExplosionDamageUtil.a(var2, var24, 6.0F, null);
               if (!(var20 < var23) && this.b(var1, var14)) {
                  var23 = var20;
                  var22 = var14;
               }
            }
         }
      }

      return var22;
   }

   public enum I_a {
      ClickOrHold,
      Always;
   }

   public enum I_b {
      Fast,
      Custom;
   }

   public enum I_c {
      Crosshair,
      BestNearTarget;
   }
}
