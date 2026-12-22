package com.duelsenjoyer.client.module.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class WebReplace extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Double> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private final com.duelsenjoyer.client.setting.RangeSetting f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private int f_u;
   private BlockPos f_v;
   private BlockPos f_w;
   private Direction f_x;
   private Vec3 f_y;
   private long f_z;
   private long f_A;
   private long f_B;
   private final Map<BlockPos, Long> f_C = new HashMap<>();
   private final Map<BlockPos, Long> f_D = new HashMap<>();
   private final Map<BlockPos, Long> f_E = new ConcurrentHashMap<>();
   private Object f_F;
   private static final double[] f_G = new double[]{0.5, 0.2, 0.8, 0.35, 0.65, 0.1, 0.9};

   public WebReplace() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "web-replace",
         "Web Replace",
         "Breaks an enemy's lever or button near you with water (picks the water up again) and puts a cobweb into that spot."
      );
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_m = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("range")
            .c("Range")
            .d("Levers and buttons this close to your eyes (blocks) are replaced. Also limited by your block reach.")
            .a(Double.valueOf(4.5))
            .a(1.0, 6.0)
            .b(1.0, 6.0)
            .a(1)
            .c()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("only-near-target").c("Only Near Target").d("Only levers and buttons close to an enemy player.").a(true).a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("target-range")
            .c("Target Range")
            .d("How close the lever / button must be to the enemy (blocks, to their hitbox).")
            .a(Double.valueOf(3.0))
            .a(0.5, 8.0)
            .b(0.5, 8.0)
            .a(1)
            .a(this.f_n::get)
            .c()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("delay")
            .c("Delay")
            .d("Ticks before the start and between water, pick-up and cobweb (random inside the span). Water starts flowing after 5 ticks.")
            .a(0.0, 1.0)
            .b(0.0, 10.0)
            .c(0.0, 6.0)
            .a("ticks")
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("place-web")
            .c("Place Cobweb")
            .d("Puts a cobweb into the spot after the lever is gone. Off = only washes the lever / button away.")
            .a(true)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("silent-switch")
            .c("Silent Switch")
            .d("Switches to the bucket / cobweb only for the click and straight back. Off = keeps the item in hand.")
            .a(true)
            .a()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("from-inventory")
            .c("From Inventory")
            .d("Also takes the bucket and cobwebs from your main inventory, not only the hotbar (always switched back).")
            .a(true)
            .a()
      );
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("ignore-own").c("Ignore Own Levers").d("Leaves levers and buttons you placed yourself alone.").a(true).a()
      );
   }

   @Override
   public void g() {
      this.f_u = 0;
      this.f_C.clear();
      this.f_B = 0L;
   }

   @Override
   public void h() {
      com.duelsenjoyer.client.util.RotationUtil.a(this);
      this.f_u = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemOnPacket var2) {
         BlockHitResult var4 = var2.hitResult();
         this.f_E.put(var4.getBlockPos().relative(var4.getDirection()).immutable(), System.currentTimeMillis());
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      ClientLevel var3 = this.f_a.level;
      if (var2 != null && var3 != null && this.f_a.gameMode != null && !var2.isSpectator()) {
         if (var3 != this.f_F) {
            this.f_F = var3;
            this.f_D.clear();
            this.f_E.clear();
            this.f_C.clear();
         }

         this.a(var3);
         if (this.f_u != 0) {
            this.a(var2);
         } else if ((this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen) && com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_B) {
            this.f_B = com.duelsenjoyer.client.util.InventoryUtil.b() + 2L;
            if (this.a(Items.WATER_BUCKET).a() && (!this.f_q.get() || this.a(Items.COBWEB).a())) {
               WebReplace.I_a var4 = this.a(var2, var3);
               if (var4 != null) {
                  this.f_v = var4.a;
                  this.f_w = var4.b;
                  this.f_x = var4.c;
                  this.f_y = var4.d;
                  this.f_u = 1;
                  this.f_z = com.duelsenjoyer.client.util.InventoryUtil.b() + this.f_p.e();
                  this.f_A = com.duelsenjoyer.client.util.InventoryUtil.b() + 40L;
                  this.f_C.put(var4.a, com.duelsenjoyer.client.util.InventoryUtil.b() + 40L);
                  if (com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_z) {
                     this.a(var2);
                  }
               }
            }
         }
      } else {
         this.f_u = 0;
      }
   }

   private void a(ClientLevel var1) {
      long var2 = System.currentTimeMillis();
      if (!this.f_E.isEmpty()) {
         this.f_E.entrySet().removeIf(var4 -> {
            if (a(var1.getBlockState(var4.getKey()))) {
               this.f_D.put(var4.getKey(), var2 + 600000L);
               return true;
            } else {
               return var2 - var4.getValue() > 1500L;
            }
         });
      }

      if ((com.duelsenjoyer.client.util.InventoryUtil.b() & 63L) == 0L) {
         this.f_D
            .entrySet()
            .removeIf(
               var3 -> var3.getValue() < var2 || var1.hasChunk(var3.getKey().getX() >> 4, var3.getKey().getZ() >> 4) && !a(var1.getBlockState(var3.getKey()))
            );
         this.f_C.values().removeIf(var0 -> var0 < com.duelsenjoyer.client.util.InventoryUtil.b());
      }
   }

   private static boolean a(BlockState var0) {
      Block var1 = var0.getBlock();
      return var1 instanceof LeverBlock || var1 instanceof ButtonBlock;
   }

   private WebReplace.I_a a(LocalPlayer var1, ClientLevel var2) {
      Vec3 var3 = var1.getEyePosition();
      double var4 = Math.min(this.f_m.get(), var1.blockInteractionRange());
      int var6 = (int)Math.ceil(var4);
      BlockPos var7 = BlockPos.containing(var3);
      WebReplace.I_a var8 = null;
      double var9 = 1.7976931348623157E308;

      for (int var11 = -var6; var11 <= var6; var11++) {
         for (int var12 = -var6; var12 <= var6; var12++) {
            for (int var13 = -var6; var13 <= var6; var13++) {
               BlockPos var14 = var7.offset(var11, var12, var13);
               double var15 = Vec3.atCenterOf(var14).distanceToSqr(var3);
               if (!(var15 > var4 * var4)) {
                  BlockState var17 = var2.getBlockState(var14);
                  if (a(var17) && !this.f_C.containsKey(var14) && (!this.f_t.get() || !this.f_D.containsKey(var14))) {
                     AABB var18 = new AABB(var14);
                     if (!var1.getBoundingBox().inflate(0.05).intersects(var18) && !this.a(var2, var18)) {
                        double var19 = this.a(var2, var14);
                        if (!this.f_n.get() || !(var19 > this.f_o.get())) {
                           double var21 = (var19 == 1.7976931348623157E308 ? 1000.0 : var19 * 10.0) + var15;
                           if (!(var21 >= var9)) {
                              WebReplace.I_a var23 = this.a(var1, var2, var14, var4);
                              if (var23 != null) {
                                 var8 = var23;
                                 var9 = var21;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var8;
   }

   private boolean a(ClientLevel var1, AABB var2) {
      for (Player var4 : var1.players()) {
         if (var4 != this.f_a.player
            && com.duelsenjoyer.client.util.FriendsManager.a(var4, com.duelsenjoyer.client.util.FriendsManager.I_a.BLOCKING)
            && var4.getBoundingBox().intersects(var2)) {
            return true;
         }
      }

      return false;
   }

   private double a(ClientLevel var1, BlockPos var2) {
      Vec3 var3 = Vec3.atCenterOf(var2);
      double var4 = 1.7976931348623157E308;

      for (Entity var7 : var1.players()) {
         if (CrystalHelper.a(var7, com.duelsenjoyer.client.util.FriendsManager.I_a.BLOCKING, true, false, false, true)) {
            double var8 = Math.sqrt(var7.getBoundingBox().distanceToSqr(var3));
            if (var8 < var4) {
               var4 = var8;
            }
         }
      }

      return var4;
   }

   private WebReplace.I_a a(LocalPlayer var1, ClientLevel var2, BlockPos var3, double var4) {
      Vec3 var6 = var1.getEyePosition();
      boolean var7 = var1.isShiftKeyDown();

      for (Direction var11 : Direction.values()) {
         BlockPos var12 = var3.relative(var11);
         BlockState var13 = var2.getBlockState(var12);
         Direction var14 = var11.getOpposite();
         if (!var13.isAir()
            && !var13.canBeReplaced()
            && !(var13.getBlock() instanceof LiquidBlockContainer)
            && (var7 || !b(var13))
            && !var13.getShape(var2, var12).isEmpty()) {
            Vec3 var15 = Vec3.atCenterOf(var12).add(var14.getStepX() * 0.5, var14.getStepY() * 0.5, var14.getStepZ() * 0.5);
            if (!(var6.subtract(var15).dot(new Vec3(var14.getStepX(), var14.getStepY(), var14.getStepZ())) <= 0.02)) {
               Axis var16 = var14.getAxis();

               for (double var20 : f_G) {
                  for (double var25 : f_G) {
                     Vec3 var27 = switch (var16) {
                        case X -> new Vec3(var15.x, var12.getY() + var20, var12.getZ() + var25);
                        case Y -> new Vec3(var12.getX() + var20, var15.y, var12.getZ() + var25);
                        case Z -> new Vec3(var12.getX() + var20, var12.getY() + var25, var15.z);
                        default -> throw new MatchException(null, null);
                     };
                     if (!(var27.distanceToSqr(var6) > var4 * var4) && this.a(var1, var2, var6, var27, var12, var14)) {
                        return new WebReplace.I_a(var3, var12, var14, var27);
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, Vec3 var3, Vec3 var4, BlockPos var5, Direction var6) {
      Vec3 var7 = var4.subtract(var3);
      Vec3 var8 = var4.add(var7.normalize().scale(0.05));
      BlockHitResult var9 = var2.clip(new ClipContext(var3, var8, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, var1));
      return var9.getType() == Type.BLOCK && var9.getBlockPos().equals(var5) && var9.getDirection() == var6;
   }

   private static boolean b(BlockState var0) {
      return com.duelsenjoyer.client.util.BlockUseUtil.a(var0);
   }

   private void a(LocalPlayer var1) {
      if (com.duelsenjoyer.client.util.InventoryUtil.b() <= this.f_A && this.f_v != null) {
         if (this.f_u >= 0 && com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_z) {
            int var2 = this.f_u;
            ClientLevel var3 = this.f_a.level;
            BlockState var4 = var3.getBlockState(this.f_v);
            FluidState var5 = var4.getFluidState();
            switch (var2) {
               case 1:
                  if (!a(var4)) {
                     this.a();
                     return;
                  }
                  break;
               case 2:
                  if (a(var4)) {
                     return;
                  }

                  if (!var5.is(FluidTags.WATER) || !var5.isSource() || !this.b(var1, var3)) {
                     var2 = 3;
                  }
            }

            if (var2 != 3 || this.f_q.get() && var4.canBeReplaced()) {
               if (this.f_a.level.getBlockState(this.f_w).canBeReplaced()) {
                  this.a();
               } else {
                  int var6 = var2;
                  this.f_u = -var6;
                  com.duelsenjoyer.client.util.RotationUtil.a(
                     this, com.duelsenjoyer.client.util.RotationUtil.a(this.f_y), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.5F, 3, () -> {
                        LocalPlayer var2x = this.f_a.player;
                        if (var2x != null && this.f_a.gameMode != null && this.f_u == -var6) {
                           boolean var3x = switch (var6) {
                              case 1 -> this.a(Items.WATER_BUCKET, var2xx -> this.f_a.gameMode.useItem(var2x, var2xx), var2x);
                              case 2 -> this.a(Items.BUCKET, var2xx -> this.f_a.gameMode.useItem(var2x, var2xx), var2x);
                              default -> {
                                 BlockHitResult var4x = new BlockHitResult(this.f_y, this.f_x, this.f_w, false);
                                 yield this.a(Items.COBWEB, var3xx -> this.f_a.gameMode.useItemOn(var2x, var3xx, var4x), var2x);
                              }
                           };
                           if (var3x && var6 < 3 && (var6 != 2 || this.f_q.get())) {
                              this.f_u = var6 + 1;
                              this.f_z = com.duelsenjoyer.client.util.InventoryUtil.b() + Math.max(var6 == 1 ? 1 : 0, this.f_p.e());
                           } else {
                              this.a();
                           }
                        } else {
                           this.a();
                        }
                     }
                  );
               }
            } else {
               this.a();
            }
         }
      } else {
         this.a();
      }
   }

   private boolean b(LocalPlayer var1, ClientLevel var2) {
      Vec3 var3 = var1.getEyePosition();
      Vec3 var4 = this.f_y.add(this.f_y.subtract(var3).normalize().scale(0.05));
      BlockHitResult var5 = var2.clip(new ClipContext(var3, var4, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.SOURCE_ONLY, var1));
      return var5.getType() == Type.BLOCK && var5.getBlockPos().equals(this.f_v);
   }

   private boolean a(Item var1, Consumer<InteractionHand> var2, LocalPlayer var3) {
      com.duelsenjoyer.client.util.SlotRef var4 = this.a(var1);
      if (!var4.a()) {
         return false;
      } else {
         Consumer<InteractionHand> var5 = var2x -> {
            var2.accept(var2x);
            com.duelsenjoyer.client.util.EntityUtil.a(var3, var2x);
         };
         if (!this.f_r.get() && var4.h() >= 0 && var4.h() <= 8) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var4.h());
            var5.accept(InteractionHand.MAIN_HAND);
            return true;
         } else {
            return com.duelsenjoyer.client.util.InventoryUtil.b(var4.h(), var5);
         }
      }
   }

   private com.duelsenjoyer.client.util.SlotRef a(Item var1) {
      if (this.f_a.player != null && this.f_a.player.getOffhandItem().is(var1)) {
         return new com.duelsenjoyer.client.util.SlotRef(40, this.f_a.player.getOffhandItem().getCount());
      }

      com.duelsenjoyer.client.util.SlotRef var2 = com.duelsenjoyer.client.util.InventoryUtil.a(var1);
      if (!var2.a() && this.f_s.get() && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         var2 = com.duelsenjoyer.client.util.InventoryUtil.a(var1x -> var1x.is(var1), 9, 35);
      }

      return var2;
   }

   private void a() {
      this.f_u = 0;
      this.f_v = null;
      this.f_B = com.duelsenjoyer.client.util.InventoryUtil.b() + Math.max(2, this.f_p.e());
   }

   private record I_a(BlockPos a, BlockPos b, Direction c, Vec3 d) {
   }
}
