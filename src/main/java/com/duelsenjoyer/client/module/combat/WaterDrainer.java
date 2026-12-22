package com.duelsenjoyer.client.module.combat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.Plane;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class WaterDrainer extends com.duelsenjoyer.client.module.Module {
   private boolean f_m;
   private static final byte f_n = 1;
   private static final byte f_o = 2;
   private static final Set<Item> f_p = Set.of(
      Items.COBBLESTONE,
      Items.COBBLED_DEEPSLATE,
      Items.NETHERRACK,
      Items.DIRT,
      Items.STONE,
      Items.DEEPSLATE,
      Items.BLACKSTONE,
      Items.END_STONE,
      Items.ANDESITE,
      Items.DIORITE,
      Items.GRANITE,
      Items.TUFF
   );
   private final com.duelsenjoyer.client.setting.Setting<WaterDrainer.I_a> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.RangeSetting f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private long f_C;
   private long f_D;
   private final Map<BlockPos, Long> f_E = new HashMap<>();
   private final Map<BlockPos, Long> f_F = new HashMap<>();
   private final ConcurrentLinkedQueue<BlockPos> f_G = new ConcurrentLinkedQueue<>();
   private final Map<BlockPos, Long> f_H = new HashMap<>();
   private final Map<BlockPos, Byte> f_I = new HashMap<>();
   private volatile long f_J;
   private Object f_K;
   private static final double[] f_L = new double[]{0.5, 0.25, 0.75, 0.1, 0.9};
   private static final double[] f_M = new double[]{0.45, 0.8, 0.2};

   public WaterDrainer() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "water-drainer",
         "Water Drainer",
         "Drains water sources near you (e.g. water placed against your mace): picks them up with a bucket, covers them with a lever or fills them with a block."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Methods");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Whose Water");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Inventory");
      this.f_q = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("aim-mode"))
                     .title("Aim Mode"))
                  .description(
                     "Silent Aim = turns your head to the water for the server by itself (camera stays). Manual = only drains while you aim at the water (or the block next to it) yourself."
                  ))
               .defaultValue(WaterDrainer.I_a.SilentAim))
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .title("Range")
            .description("Water sources this close to your feet (blocks) are drained. Also limited by your block reach.")
            .defaultValue(Double.valueOf(3.0))
            .range(1.0, 6.0)
            .sliderRange(1.0, 6.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Delay")
            .description("A new water source has to exist this long before it is drained, and two drains are at least this far apart (random inside the span).")
            .defaultValue(60.0, 160.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-near-enemies")
            .title("Only Near Enemies")
            .description("Only drains while an enemy player is close to you.")
            .defaultValue(false)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("enemy-range")
            .title("Enemy Range")
            .description("How close the enemy must be (blocks, to their hitbox).")
            .defaultValue(Double.valueOf(8.0))
            .range(1.0, 32.0)
            .sliderRange(1.0, 16.0)
            .decimalPlaces(1)
            .visible(this.f_t::get)
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("use-bucket").title("Bucket").description("Picks the water source up with an empty bucket (tried first).").defaultValue(true).build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("use-lever")
            .title("Lever")
            .description("Hangs a lever on a solid face next to the source: the lever replaces the water. Also works on the water you stand in.")
            .defaultValue(true)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("use-block")
            .title("Block")
            .description("Places a cheap block (cobblestone, netherrack, dirt, stone ...) into the source. Not where a player stands.")
            .defaultValue(false)
            .build()
      );
      this.f_y = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("drain-own-water")
            .title("Drain Own Water")
            .description("Also drains water you placed yourself. Off = your water is left alone.")
            .defaultValue(false)
            .build()
      );
      this.f_z = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("drain-friend-water")
            .title("Drain Friends' Water")
            .description("Also drains water your friends placed. Off = their water is left alone.")
            .defaultValue(false)
            .build()
      );
      this.f_A = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("switch-back")
            .title("Switch Back")
            .description("Switches to the bucket / lever / block only for the click and straight back to your slot. Off = keeps it in hand.")
            .defaultValue(true)
            .build()
      );
      this.f_B = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("from-inventory")
            .title("From Inventory")
            .description("Also takes buckets, levers and blocks from your main inventory, not only the hotbar (always switched back).")
            .defaultValue(true)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.f_C = 0L;
      this.f_D = 0L;
      this.f_E.clear();
      this.f_F.clear();
      this.f_G.clear();
      this.f_H.clear();
      this.f_I.clear();
   }

   @Override
   public void onDeactivate() {
      com.duelsenjoyer.client.util.RotationUtil.a(this);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemPacket var2 && this.mc.player != null) {
         ItemStack var4 = this.mc.player.getItemInHand(var2.hand());
         if (!this.f_m && (var4.is(Items.BUCKET) || var4.is(Items.WATER_BUCKET) && this.mc.player.hasInfiniteMaterials())) {
            this.f_J = System.currentTimeMillis();
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundBlockUpdatePacket var2) {
         if (a(var2.getBlockState())) {
            this.f_G.add(var2.getPos().immutable());
         }
      } else if (var1.f_a instanceof ClientboundSectionBlocksUpdatePacket var3) {
         var3.runUpdates((var1x, var2x) -> {
            if (a(var2x)) {
               this.f_G.add(var1x.immutable());
            }
         });
      }
   }

   private static boolean a(BlockState var0) {
      FluidState var1 = var0.getFluidState();
      return var1.is(FluidTags.WATER) && var1.isSource();
   }

   private void a(LocalPlayer var1, ClientLevel var2) {
      if (var2 != this.f_K) {
         this.f_K = var2;
         this.f_H.clear();
         this.f_I.clear();
         this.f_G.clear();
         this.f_E.clear();
         this.f_F.clear();
      }

      long var3 = System.currentTimeMillis();
      int var5 = 256;

      BlockPos var6;
      while (var5-- > 0 && (var6 = this.f_G.poll()) != null) {
         Byte var7 = this.f_I.get(var6);
         byte var8 = var7 != null ? var7 : this.a(var1, var2, var6, var3);
         if (var8 == 0) {
            var8 = this.a(var6);
         }

         if (var8 != 0) {
            this.f_I.put(var6, var8);
            this.f_H.put(var6, var3 + 600000L);
         }
      }

      if ((com.duelsenjoyer.client.util.InventoryUtil.b() & 63L) == 0L) {
         if (!this.f_H.isEmpty()) {
            this.f_H
               .entrySet()
               .removeIf(
                  var3x -> var3x.getValue() < var3
                     || var2.hasChunk(var3x.getKey().getX() >> 4, var3x.getKey().getZ() >> 4) && !a(var2.getBlockState(var3x.getKey()))
               );
            this.f_I.keySet().retainAll(this.f_H.keySet());
         }

         long var9 = com.duelsenjoyer.client.util.InventoryUtil.b();
         this.f_F.values().removeIf(var2x -> var2x < var9);
      }
   }

   private byte a(BlockPos var1) {
      for (Direction var3 : Plane.HORIZONTAL) {
         Byte var4 = this.f_I.get(var1.relative(var3));
         if (var4 != null) {
            return var4;
         }
      }

      return 0;
   }

   private byte a(LocalPlayer var1, ClientLevel var2, BlockPos var3, long var4) {
      Vec3 var6 = Vec3.atCenterOf(var3);
      double var7 = 42.25;
      double var9 = 1.7976931348623157E308;
      byte var11 = 0;
      if (var4 - this.f_J <= 1500L) {
         double var12 = var1.getEyePosition().distanceToSqr(var6);
         if (var12 <= 42.25) {
            var9 = var12;
            var11 = 1;
         }
      }

      for (Player var13 : var2.players()) {
         if (var13 != var1 && a(var13)) {
            double var14 = var13.getEyePosition().distanceToSqr(var6);
            if (var14 <= 42.25 && var14 < var9) {
               var9 = var14;
               var11 = (byte)(com.duelsenjoyer.client.util.FriendsManager.a(var13) ? 2 : 0);
            }
         }
      }

      return var11;
   }

   private static boolean a(Player var0) {
      return var0.getMainHandItem().is(Items.BUCKET)
         || var0.getMainHandItem().is(Items.WATER_BUCKET)
         || var0.getOffhandItem().is(Items.BUCKET)
         || var0.getOffhandItem().is(Items.WATER_BUCKET);
   }

   private boolean b(BlockPos var1) {
      Byte var2 = this.f_I.get(var1);
      if (var2 == null) {
         return false;
      } else {
         return var2 == 1 ? !this.f_y.get() : !this.f_z.get();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null && this.mc.gameMode != null && !var2.isSpectator()) {
         this.a(var2, var3);
         if ((this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen) && com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_D) {
            if (this.f_v.get() || this.f_w.get() || this.f_x.get()) {
               if (this.f_t.get() && !this.b(var2, var3)) {
                  this.f_E.clear();
               } else {
                  long var4 = System.currentTimeMillis();
                  double var6 = this.f_r.get();
                  int var8 = (int)Math.ceil(var6);
                  Vec3 var9 = var2.position();
                  BlockPos var10 = var2.blockPosition();
                  ArrayList<BlockPos> var11 = new ArrayList<>();
                  ArrayList<Double> var12 = new ArrayList<>();

                  for (int var13 = -var8; var13 <= var8; var13++) {
                     for (int var14 = -var8; var14 <= var8; var14++) {
                        for (int var15 = -var8; var15 <= var8; var15++) {
                           BlockPos var16 = var10.offset(var13, var14, var15);
                           double var17 = Vec3.atCenterOf(var16).distanceToSqr(var9);
                           if (!(var17 > var6 * var6)) {
                              BlockState var19 = var3.getBlockState(var16);
                              if (a(var19) && var19.canBeReplaced() && !this.b(var16)) {
                                 int var20 = 0;

                                 while (var20 < var12.size() && var12.get(var20) <= var17) {
                                    var20++;
                                 }

                                 var11.add(var20, var16.immutable());
                                 var12.add(var20, var17);
                              }
                           }
                        }
                     }
                  }

                  this.f_E.keySet().retainAll(var11);

                  for (BlockPos var23 : var11) {
                     this.f_E.computeIfAbsent(var23, var3x -> var4 + (long)this.f_s.randomDouble());
                  }

                  if (!var11.isEmpty() && var4 >= this.f_C) {
                     for (BlockPos var24 : var11) {
                        Long var25 = this.f_F.get(var24);
                        if (var4 >= this.f_E.get(var24) && (var25 == null || com.duelsenjoyer.client.util.InventoryUtil.b() > var25)) {
                           WaterDrainer.I_c var26 = this.a(var2, var3, var24);
                           if (var26 != null) {
                              this.f_F.put(var24, com.duelsenjoyer.client.util.InventoryUtil.b() + 10L);
                              this.f_C = var4 + Math.max(50L, (long)this.f_s.randomDouble());
                              this.a(var26);
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean b(LocalPlayer var1, ClientLevel var2) {
      double var3 = this.f_u.get();
      Vec3 var5 = var1.getEyePosition();

      for (Entity var7 : var2.players()) {
         if (CrystalHelper.a(var7, com.duelsenjoyer.client.util.FriendsManager.I_a.BLOCKING, true, false, false, true) && var7.getBoundingBox().distanceToSqr(var5) <= var3 * var3) {
            return true;
         }
      }

      return false;
   }

   private WaterDrainer.I_c a(LocalPlayer var1, ClientLevel var2, BlockPos var3) {
      boolean var4 = this.f_q.get() == WaterDrainer.I_a.Manual;
      double var5 = var1.blockInteractionRange();
      Vec3 var7 = var1.getEyePosition();
      BlockHitResult var8 = null;
      BlockHitResult var9 = null;
      if (var4) {
         Vec3 var10 = var7.add(var1.getViewVector(1.0F).scale(var5));
         var8 = var2.clip(new ClipContext(var7, var10, Block.OUTLINE, Fluid.SOURCE_ONLY, var1));
         var9 = var2.clip(new ClipContext(var7, var10, Block.OUTLINE, Fluid.NONE, var1));
      }

      boolean var15 = var8 != null && var8.getType() == Type.BLOCK && var8.getBlockPos().equals(var3);
      if (this.f_v.get() && this.a(Items.BUCKET).a()) {
         if (var4) {
            if (var15) {
               return new WaterDrainer.I_c(WaterDrainer.I_b.BUCKET, var3, null, null);
            }
         } else {
            Vec3 var11 = this.a(var1, var2, var7, var3, var5);
            if (var11 != null) {
               return new WaterDrainer.I_c(WaterDrainer.I_b.BUCKET, var3, var11, null);
            }
         }
      }

      if (this.f_w.get() && this.a(Items.LEVER).a()) {
         WaterDrainer.I_c var16 = this.a(WaterDrainer.I_b.LEVER, var1, var2, var3, var5, var4, var15, var9);
         if (var16 != null) {
            return var16;
         }
      }

      if (this.f_x.get()) {
         com.duelsenjoyer.client.util.SlotRef var17 = this.a();
         if (var17.a() && this.mc.player != null) {
            ItemStack var12 = var17.h() == 40 ? var1.getOffhandItem() : var1.getInventory().getItem(var17.h());
            if (var12.getItem() instanceof BlockItem var13 && var2.isUnobstructed(var13.getBlock().defaultBlockState(), var3, CollisionContext.empty())) {
               return this.a(WaterDrainer.I_b.BLOCK, var1, var2, var3, var5, var4, var15, var9);
            }
         }
      }

      return null;
   }

   private Vec3 a(LocalPlayer var1, ClientLevel var2, Vec3 var3, BlockPos var4, double var5) {
      for (double var10 : f_M) {
         for (double var15 : f_L) {
            for (double var20 : f_L) {
               Vec3 var22 = new Vec3(var4.getX() + var15, var4.getY() + var10, var4.getZ() + var20);
               Vec3 var23 = var22.subtract(var3);
               if (!(var23.lengthSqr() > (var5 - 0.1) * (var5 - 0.1))) {
                  Vec3 var24 = var3.add(var23.normalize().scale(var5));
                  BlockHitResult var25 = var2.clip(new ClipContext(var3, var24, Block.OUTLINE, Fluid.SOURCE_ONLY, var1));
                  if (var25.getType() == Type.BLOCK && var25.getBlockPos().equals(var4)) {
                     return var22;
                  }
               }
            }
         }
      }

      return null;
   }

   private WaterDrainer.I_c a(WaterDrainer.I_b var1, LocalPlayer var2, ClientLevel var3, BlockPos var4, double var5, boolean var7, boolean var8, BlockHitResult var9) {
      if (var7 && var9 != null && var9.getType() == Type.BLOCK) {
         BlockPos var10 = var9.getBlockPos();
         Direction var11 = var9.getDirection();
         if (var10.relative(var11).equals(var4) && this.a(var1, var2, var3, var10, var11)) {
            return new WaterDrainer.I_c(var1, var4, null, new BlockHitResult(var9.getLocation(), var11, var10, false));
         }
      }

      if (var7 && !var8) {
         return null;
      }

      Vec3 var34 = var2.getEyePosition();
      WaterDrainer.I_c var35 = null;
      double var12 = 1.7976931348623157E308;

      for (Direction var17 : Direction.values()) {
         BlockPos var18 = var4.relative(var17);
         Direction var19 = var17.getOpposite();
         if (this.a(var1, var2, var3, var18, var19)) {
            Vec3 var20 = Vec3.atCenterOf(var18).add(var19.getStepX() * 0.5, var19.getStepY() * 0.5, var19.getStepZ() * 0.5);
            if (!(new AABB(var18).distanceToSqr(var34) > var5 * var5)) {
               boolean var21 = var34.subtract(var20).dot(new Vec3(var19.getStepX(), var19.getStepY(), var19.getStepZ())) > 0.02;
               if (var21) {
                  Axis var22 = var19.getAxis();

                  for (double var26 : f_L) {
                     for (double var31 : f_L) {
                        Vec3 var33 = switch (var22) {
                           case X -> new Vec3(var20.x, var18.getY() + var26, var18.getZ() + var31);
                           case Y -> new Vec3(var18.getX() + var26, var20.y, var18.getZ() + var31);
                           case Z -> new Vec3(var18.getX() + var26, var18.getY() + var31, var20.z);
                           default -> throw new MatchException(null, null);
                        };
                        if (var33.distanceToSqr(var34) <= var5 * var5 && a(var2, var3, var34, var33, var18, var19)) {
                           return new WaterDrainer.I_c(var1, var4, var7 ? null : var33, new BlockHitResult(var33, var19, var18, false));
                        }
                     }
                  }
               }

               double var36 = var20.distanceToSqr(var34);
               if (var36 < var12) {
                  var12 = var36;
                  var35 = new WaterDrainer.I_c(var1, var4, var7 ? null : var20, new BlockHitResult(var20, var19, var18, false));
               }
            }
         }
      }

      return var35;
   }

   private boolean a(WaterDrainer.I_b var1, LocalPlayer var2, ClientLevel var3, BlockPos var4, Direction var5) {
      BlockState var6 = var3.getBlockState(var4);
      if (!var2.isShiftKeyDown() && b(var6)) {
         return false;
      } else {
         return var1 == WaterDrainer.I_b.LEVER ? var6.isFaceSturdy(var3, var4, var5) : !var6.isAir() && !var6.canBeReplaced() && !var6.getShape(var3, var4).isEmpty();
      }
   }

   private static boolean a(LocalPlayer var0, ClientLevel var1, Vec3 var2, Vec3 var3, BlockPos var4, Direction var5) {
      Vec3 var6 = var3.add(var3.subtract(var2).normalize().scale(0.05));
      BlockHitResult var7 = var1.clip(new ClipContext(var2, var6, Block.OUTLINE, Fluid.NONE, var0));
      return var7.getType() == Type.BLOCK && var7.getBlockPos().equals(var4) && var7.getDirection() == var5;
   }

   private static boolean b(BlockState var0) {
      return com.duelsenjoyer.client.util.BlockUseUtil.a(var0);
   }

   private void a(WaterDrainer.I_c var1) {
      if (var1.c == null) {
         this.b(var1);
      } else {
         this.f_D = com.duelsenjoyer.client.util.InventoryUtil.b() + 5L;
         com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var1.c), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.5F, 3, () -> {
            this.f_D = 0L;
            this.b(var1);
         });
      }
   }

   private void b(WaterDrainer.I_c var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null && this.mc.gameMode != null) {
         BlockState var4 = var3.getBlockState(var1.b);
         if (a(var4) && var4.canBeReplaced()) {
            switch (var1.a) {
               case BUCKET:
                  this.f_m = true;

                  try {
                     this.a(this.a(Items.BUCKET), var2x -> this.mc.gameMode.useItem(var2, var2x), var2);
                     break;
                  } finally {
                     this.f_m = false;
                  }
               case LEVER:
                  this.a(this.a(Items.LEVER), var3x -> this.mc.gameMode.useItemOn(var2, var3x, var1.d), var2);
                  break;
               case BLOCK:
                  this.a(this.a(), var3x -> this.mc.gameMode.useItemOn(var2, var3x, var1.d), var2);
            }
         }
      }
   }

   private boolean a(com.duelsenjoyer.client.util.SlotRef var1, Consumer<InteractionHand> var2, LocalPlayer var3) {
      if (!var1.a()) {
         return false;
      } else {
         Consumer<InteractionHand> var4 = var2x -> {
            var2.accept(var2x);
            com.duelsenjoyer.client.util.EntityUtil.a(var3, var2x);
         };
         if (!this.f_A.get() && var1.h() >= 0 && var1.h() <= 8) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var1.h());
            var4.accept(InteractionHand.MAIN_HAND);
            return true;
         } else {
            return com.duelsenjoyer.client.util.InventoryUtil.b(var1.h(), var4);
         }
      }
   }

   private com.duelsenjoyer.client.util.SlotRef a(Item var1) {
      return this.a(var1x -> var1x.is(var1));
   }

   private com.duelsenjoyer.client.util.SlotRef a() {
      return this.a(var0 -> f_p.contains(var0.getItem()));
   }

   private com.duelsenjoyer.client.util.SlotRef a(Predicate<ItemStack> var1) {
      if (this.mc.player != null && var1.test(this.mc.player.getOffhandItem())) {
         return new com.duelsenjoyer.client.util.SlotRef(40, this.mc.player.getOffhandItem().getCount());
      }

      com.duelsenjoyer.client.util.SlotRef var2 = com.duelsenjoyer.client.util.InventoryUtil.a(var1);
      if (!var2.a() && this.f_B.get() && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         var2 = com.duelsenjoyer.client.util.InventoryUtil.a(var1, 9, 35);
      }

      return var2;
   }

   public enum I_a {
      SilentAim,
      Manual;
   }

   private enum I_b {
      BUCKET,
      LEVER,
      BLOCK;
   }

   private record I_c(WaterDrainer.I_b a, BlockPos b, Vec3 c, BlockHitResult d) {
   }
}
