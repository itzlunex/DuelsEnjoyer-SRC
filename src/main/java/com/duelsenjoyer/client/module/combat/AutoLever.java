package com.duelsenjoyer.client.module.combat;

import com.duelsenjoyer.client.mixin.MinecraftClientAccessor;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoLever extends com.duelsenjoyer.client.module.Module {
   private static AutoLever f_m;
   private final com.duelsenjoyer.client.setting.Setting<AutoLever.I_b> f_n;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.RangeSetting f_r;
   private final com.duelsenjoyer.client.setting.RangeSetting f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.RangeSetting f_y;
   private boolean f_z;
   private final Map<Integer, Long> f_A = new HashMap<>();
   private final Map<Integer, Long> f_B = new HashMap<>();
   private final Map<Integer, Long> f_C = new HashMap<>();
   private long f_D;
   private int f_E;
   private BlockHitResult f_F;
   private BlockPos f_G;
   private int f_H = -1;
   private long f_I;
   private long f_J;

   public AutoLever() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-lever",
         "Auto Lever",
         "Places a lever into your opponent's head block (their crosshair then hits the lever instead of you) and re-places levers by washing the old one away with water."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Placing");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Re-place");
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("trigger"))
                     .title("Trigger"))
                  .description("Keybind = places when you press the key below. Auto = places by itself when an enemy is close (and looks at you). Both = either."))
               .defaultValue(AutoLever.I_b.Keybind))
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("place-key")
            .title("Place Key")
            .description("Press to put a lever into the head of the enemy closest to your crosshair.")
            .visible(() -> this.f_z = true)
            .visible(() -> this.f_n.get() != AutoLever.I_b.Auto)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("auto-distance")
            .title("Auto Distance")
            .description("Auto: places when an enemy is this close to you (blocks, eyes to hitbox). Placing also needs the block in your reach.")
            .defaultValue(Double.valueOf(3.5))
            .range(1.0, 6.0)
            .sliderRange(1.0, 6.0)
            .decimalPlaces(1)
            .visible(() -> this.f_n.get() != AutoLever.I_b.Keybind)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-when-looking")
            .title("Only When They Look At You")
            .description("Auto: only when the enemy's view points at you.")
            .defaultValue(true)
            .visible(() -> this.f_n.get() != AutoLever.I_b.Keybind)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("reaction-time")
            .title("Reaction Time")
            .description("Auto: waits this long after an enemy qualifies before placing (random inside the span), like a human reacting.")
            .defaultValue(60.0, 140.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .visible(() -> this.f_n.get() != AutoLever.I_b.Keybind)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("cooldown")
            .title("Cooldown")
            .description("Ticks between two levers on the same enemy (random inside the span).")
            .defaultValue(10.0, 14.0)
            .range(0.0, 60.0)
            .sliderRange(0.0, 40.0)
            .unit("ticks")
            .build()
      );
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-if-it-blocks")
            .title("Only If It Blocks Their View")
            .description("Only places when the lever would cover the enemy's eyes or the line from their eyes to you. Off = places on any free side.")
            .defaultValue(false)
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("silent-aim")
            .title("Silent Aim")
            .description("Turns your head to the placement for the server first (camera stays), so the placement looks legit.")
            .defaultValue(true)
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("from-inventory")
            .title("Levers From Inventory")
            .description("Also takes levers (and buckets) from your main inventory, not only the hotbar. Everything is switched back.")
            .defaultValue(true)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("lever-water-replace")
            .title("Place Into Water")
            .description("Also places when the enemy's head is in water: the lever simply replaces the water there.")
            .defaultValue(true)
            .build()
      );
      this.f_x = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("re-place")
            .title("Re-place Levers")
            .description(
               "Hold a lever and right-click a wall whose spot in front already has a lever: the old lever is washed away with your water bucket, the water is picked up again and your lever goes where you aimed. Needs a water bucket."
            )
            .defaultValue(true)
            .build()
      );
      this.f_y = var3.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("wash-delay")
            .title("Step Delay")
            .description("Ticks between water, pick-up and new lever (random inside the span). Keep it short: water starts flowing after 5 ticks.")
            .defaultValue(0.0, 1.0)
            .range(0.0, 4.0)
            .sliderRange(0.0, 4.0)
            .unit("ticks")
            .visible(this.f_x::get)
            .build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_z = false;
      this.f_A.clear();
      this.f_B.clear();
      this.f_C.clear();
      this.f_D = 0L;
      this.f_E = 0;
   }

   @Override
   public void onDeactivate() {
      com.duelsenjoyer.client.util.RotationUtil.a(this);
      this.f_E = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      boolean var3 = this.f_z;
      this.f_z = false;
      if (var2 == null || this.mc.level == null || this.mc.gameMode == null || var2.isSpectator()) {
         this.f_E = 0;
      } else if (this.f_E != 0) {
         this.a(var2);
      } else {
         if ((com.duelsenjoyer.client.util.InventoryUtil.b() & 127L) == 0L) {
            this.a();
         }

         if ((this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen) && com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_D) {
            AutoLever.I_b var4 = this.f_n.get();
            boolean var5 = var4 != AutoLever.I_b.Keybind;
            if (var3 && var4 != AutoLever.I_b.Auto || var5) {
               long var6 = System.currentTimeMillis();
               Player var8 = null;
               AutoLever.I_a var9 = null;
               double var10 = 1.7976931348623157E308;

               for (Entity var13 : this.mc.level.entitiesForRendering()) {
                  if (var13 instanceof Player var14 && CrystalHelper.a(var14, com.duelsenjoyer.client.util.FriendsManager.I_a.BLOCKING, true, false, false, true)) {
                     boolean var15 = var3 && var4 != AutoLever.I_b.Auto;
                     if (!var15) {
                        if (!this.a(var2, var14)) {
                           this.f_B.remove(var14.getId());
                           continue;
                        }

                        long var16 = this.f_B.computeIfAbsent(var14.getId(), var2x -> var6);
                        long var18 = this.f_C.computeIfAbsent(var14.getId(), var1x -> (long)this.f_r.randomDouble());
                        if (var6 - var16 < var18) {
                           continue;
                        }
                     }

                     Long var21 = this.f_A.get(var14.getId());
                     if (var21 == null || com.duelsenjoyer.client.util.InventoryUtil.b() >= var21) {
                        AutoLever.I_a var17 = this.b(var2, var14);
                        if (var17 != null) {
                           float[] var22 = com.duelsenjoyer.client.util.RotationUtil.b(var14.getEyePosition());
                           double var19 = var15 ? com.duelsenjoyer.client.util.RotationUtil.c(var22[0], var22[1]) : com.duelsenjoyer.client.util.RotationUtil.a(var14, 0.0);
                           var19 -= var17.e * 1000.0;
                           if (var19 < var10) {
                              var10 = var19;
                              var8 = var14;
                              var9 = var17;
                           }
                        }
                     }
                  }
               }

               if (var8 != null) {
                  this.f_A.put(var8.getId(), com.duelsenjoyer.client.util.InventoryUtil.b() + this.f_s.randomInt());
                  this.f_B.remove(var8.getId());
                  this.f_C.remove(var8.getId());
                  this.f_D = com.duelsenjoyer.client.util.InventoryUtil.b() + 2L;
                  this.a(var9);
               }
            }
         }
      }
   }

   private void a() {
      ClientLevel var1 = this.mc.level;
      Predicate<Integer> var2 = var1x -> var1 == null || var1.getEntity(var1x.intValue()) == null;
      this.f_A.keySet().removeIf(var2);
      this.f_B.keySet().removeIf(var2);
      this.f_C.keySet().removeIf(var2);
   }

   private boolean a(LocalPlayer var1, Player var2) {
      if (com.duelsenjoyer.client.util.RotationUtil.a(var2, 0.0) > this.f_p.get()) {
         return false;
      } else {
         return !this.f_q.get()
            ? true
            : com.duelsenjoyer.client.util.RotationUtil.a(var2.getEyePosition(), var2.getYHeadRot(), var2.getXRot(), var1.getBoundingBox().inflate(0.3), 6.0);
      }
   }

   private AutoLever.I_a b(LocalPlayer var1, Player var2) {
      Vec3 var3 = var2.getEyePosition();
      BlockPos var4 = BlockPos.containing(var3);
      if (var1.getBoundingBox().intersects(new AABB(var4))) {
         return null;
      }

      BlockState var5 = this.mc.level.getBlockState(var4);
      if (var5.getBlock() instanceof LeverBlock) {
         return null;
      }

      FluidState var6 = var5.getFluidState();
      if (var6.is(FluidTags.WATER)) {
         if (!this.f_w.get() || !var5.canBeReplaced()) {
            return null;
         }
      } else if (!var6.isEmpty() || !var5.canBeReplaced()) {
         return null;
      }

      return this.a(var1, var4, var3);
   }

   private AutoLever.I_a a(LocalPlayer var1, BlockPos var2, Vec3 var3) {
      Vec3 var4 = var1.getEyePosition();
      double var5 = var1.blockInteractionRange();
      AutoLever.I_a var7 = null;
      double var8 = 1.7976931348623157E308;

      for (Direction var13 : Direction.values()) {
         BlockPos var14 = var2.relative(var13);
         BlockState var15 = this.mc.level.getBlockState(var14);
         Direction var16 = var13.getOpposite();
         if (var15.isFaceSturdy(this.mc.level, var14, var16) && (var1.isShiftKeyDown() || !a(var15)) && !(new AABB(var14).distanceToSqr(var4) > var5 * var5)) {
            Vec3 var17 = Vec3.atCenterOf(var14).add(var16.getStepX() * 0.5, var16.getStepY() * 0.5, var16.getStepZ() * 0.5);
            byte var18 = 0;
            if (var3 != null) {
               AABB var19 = a(var2, var13);
               var18 = (byte)(var19.contains(var3) ? 2 : (var19.clip(var3, var4).isPresent() ? 1 : 0));
            }

            double var21 = var17.distanceToSqr(var4);
            if (var7 == null || var18 > var7.e || var18 == var7.e && var21 < var8) {
               var7 = new AutoLever.I_a(var2, var14, var16, var17, var18);
               var8 = var21;
            }
         }
      }

      return var7 != null && (var3 == null || !this.f_t.get() || var7.e != 0) ? var7 : null;
   }

   private static AABB a(BlockPos var0, Direction var1) {
      double var2 = var0.getX();
      double var4 = var0.getY();
      double var6 = var0.getZ();
      double var8 = 0.0625;

      return switch (var1) {
         case DOWN -> new AABB(var2 + 0.25, var4, var6 + 0.25, var2 + 0.75, var4 + 0.375, var6 + 0.75);
         case UP -> new AABB(var2 + 0.25, var4 + 0.625, var6 + 0.25, var2 + 0.75, var4 + 1.0, var6 + 0.75);
         case NORTH -> new AABB(var2 + 0.3125, var4 + 0.25, var6, var2 + 0.6875, var4 + 0.75, var6 + 0.375);
         case SOUTH -> new AABB(var2 + 0.3125, var4 + 0.25, var6 + 0.625, var2 + 0.6875, var4 + 0.75, var6 + 1.0);
         case WEST -> new AABB(var2, var4 + 0.25, var6 + 0.3125, var2 + 0.375, var4 + 0.75, var6 + 0.6875);
         case EAST -> new AABB(var2 + 0.625, var4 + 0.25, var6 + 0.3125, var2 + 1.0, var4 + 0.75, var6 + 0.6875);
         default -> throw new MatchException(null, null);
      };
   }

   private static boolean a(BlockState var0) {
      return com.duelsenjoyer.client.util.BlockUseUtil.a(var0);
   }

   private void a(AutoLever.I_a var1) {
      if (this.a(Items.LEVER).a()) {
         if (this.f_u.get()) {
            com.duelsenjoyer.client.util.RotationUtil.a(
               this, com.duelsenjoyer.client.util.RotationUtil.a(var1.d), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.5F, 3, () -> this.b(var1)
            );
         } else {
            this.b(var1);
         }
      }
   }

   private com.duelsenjoyer.client.util.SlotRef a(Item var1) {
      com.duelsenjoyer.client.util.SlotRef var2 = com.duelsenjoyer.client.util.InventoryUtil.a(var1);
      if (!var2.a() && this.f_v.get() && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         var2 = com.duelsenjoyer.client.util.InventoryUtil.a(var1x -> var1x.is(var1), 9, 35);
      }

      return var2;
   }

   private void b(AutoLever.I_a var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.gameMode != null && this.mc.level != null) {
         BlockState var3 = this.mc.level.getBlockState(var1.a);
         FluidState var4 = var3.getFluidState();
         if (var3.canBeReplaced()
            && !(var3.getBlock() instanceof LeverBlock)
            && (var4.isEmpty() || var4.is(FluidTags.WATER))
            && this.mc.level.getBlockState(var1.b).isFaceSturdy(this.mc.level, var1.b, var1.c)) {
            com.duelsenjoyer.client.util.SlotRef var5 = this.a(Items.LEVER);
            if (var5.a()) {
               BlockHitResult var6 = new BlockHitResult(var1.d, var1.c, var1.b, false);
               com.duelsenjoyer.client.util.InventoryUtil.a(var5.h(), var3x -> {
                  this.mc.gameMode.useItemOn(var2, var3x, var6);
                  com.duelsenjoyer.client.util.EntityUtil.a(var2, var3x);
               });
            }
         }
      }
   }

   public static boolean a(HitResult var0) {
      AutoLever var1 = f_m;
      if (var1 != null && var1.isActive() && var1.f_E != 0) {
         ((MinecraftClientAccessor)var1.mc).ismet$setItemUseCooldown(4);
         return true;
      }

      if (var1 != null && var1.isActive() && var1.f_x.get() && var1.f_E == 0 && var0 instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK) {
         LocalPlayer var3 = var1.mc.player;
         if (var3 != null && var1.mc.level != null && var1.mc.gameMode != null && var3.getMainHandItem().is(Items.LEVER)) {
            BlockPos var4 = var2.getBlockPos();
            Direction var5 = var2.getDirection();
            BlockPos var6 = var4.relative(var5);
            BlockState var7 = var1.mc.level.getBlockState(var4);
            BlockState var8 = var1.mc.level.getBlockState(var6);
            if (var8.getBlock() instanceof LeverBlock
               && !a(var8, var6).equals(var4)
               && !(var7.getBlock() instanceof LeverBlock)
               && var7.isFaceSturdy(var1.mc.level, var4, var5)
               && (var3.isShiftKeyDown() || !a(var7))) {
               com.duelsenjoyer.client.util.SlotRef var9 = var1.a(Items.WATER_BUCKET);
               if (!var9.a()) {
                  return false;
               }

               var1.f_F = var2;
               var1.f_G = var6;
               var1.f_H = var9.h();
               var1.f_E = 1;
               var1.f_I = com.duelsenjoyer.client.util.InventoryUtil.b();
               var1.f_J = com.duelsenjoyer.client.util.InventoryUtil.b() + 40L;
               var1.a(var3);
               ((MinecraftClientAccessor)var1.mc).ismet$setItemUseCooldown(4);
               return true;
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

   private static BlockPos a(BlockState var0, BlockPos var1) {
      return switch ((AttachFace)var0.getValue(FaceAttachedHorizontalDirectionalBlock.FACE)) {
         case FLOOR -> var1.below();
         case CEILING -> var1.above();
         case WALL -> var1.relative(((Direction)var0.getValue(BlockStateProperties.HORIZONTAL_FACING)).getOpposite());
         default -> throw new MatchException(null, null);
      };
   }

   private void a(LocalPlayer var1) {
      if (com.duelsenjoyer.client.util.InventoryUtil.b() <= this.f_J && this.f_F != null) {
         if (this.f_E >= 0 && com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_I) {
            Vec3 var2 = this.f_F.getLocation();
            int var3 = this.f_E;
            this.f_E = -var3;
            com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var2), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.5F, 3, () -> {
               LocalPlayer var2x = this.mc.player;
               if (var2x != null && this.mc.gameMode != null && this.f_E == -var3) {
                  boolean var3x = switch (var3) {
                     case 1 -> this.a(var2x, this.f_H, Items.WATER_BUCKET);
                     case 2 -> this.a(var2x, this.f_H, Items.BUCKET);
                     default -> {
                        BlockHitResult var4 = new BlockHitResult(this.f_F.getLocation(), this.f_F.getDirection(), this.f_F.getBlockPos(), false);
                        com.duelsenjoyer.client.util.SlotRef var5 = this.a(Items.LEVER);
                        yield var5.a() && com.duelsenjoyer.client.util.InventoryUtil.a(var5.h(), var3xx -> {
                           this.mc.gameMode.useItemOn(var2x, var3xx, var4);
                           com.duelsenjoyer.client.util.EntityUtil.a(var2x, var3xx);
                        });
                     }
                  };
                  if (var3x && var3 < 3) {
                     this.f_E = var3 + 1;
                     this.f_I = com.duelsenjoyer.client.util.InventoryUtil.b() + this.f_y.randomInt();
                  } else {
                     this.f_E = 0;
                  }
               } else {
                  this.f_E = 0;
               }
            });
         }
      } else {
         this.f_E = 0;
      }
   }

   private boolean a(LocalPlayer var1, int var2, Item var3) {
      return var2 >= 0 && var1.getInventory().getItem(var2).is(var3) ? com.duelsenjoyer.client.util.InventoryUtil.a(var2, var2x -> {
         this.mc.gameMode.useItem(var1, var2x);
         com.duelsenjoyer.client.util.EntityUtil.a(var1, var2x);
      }) : false;
   }

   private record I_a(BlockPos a, BlockPos b, Direction c, Vec3 d, int e) {
   }

   public enum I_b {
      Keybind,
      Auto,
      Both;
   }
}
