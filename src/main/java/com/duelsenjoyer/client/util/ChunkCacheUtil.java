package com.duelsenjoyer.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPunchPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class ChunkCacheUtil {
   private static final Minecraft f_a = Minecraft.getInstance();

   private ChunkCacheUtil() {
   }

   public static boolean a(BlockPos var0, SlotRef var1, boolean var2, int var3, boolean var4, boolean var5, boolean var6) {
      if (f_a.player == null || f_a.level == null || f_a.gameMode == null) {
         return false;
      }

      if (var1.a() && a(var0, var5)) {
         Direction var7 = a(var0);
         Vec3 var8 = Vec3.atCenterOf(var0);
         BlockPos var9;
         if (var7 == null) {
            var7 = Direction.UP;
            var9 = var0;
         } else {
            var9 = var0.relative(var7);
            var8 = var8.add(var7.getStepX() * 0.5, var7.getStepY() * 0.5, var7.getStepZ() * 0.5);
         }

         BlockHitResult var10 = new BlockHitResult(var8, var7.getOpposite(), var9, false);
         if (var2) {
            RotationUtil.a(RotationUtil.d(var8), RotationUtil.e(var8), var3, () -> a(var10, var1, var4, var6));
         } else {
            a(var10, var1, var4, var6);
         }

         return true;
      } else {
         return false;
      }
   }

   public static void a(BlockHitResult var0, SlotRef var1, boolean var2, boolean var3) {
      if (f_a.player != null && f_a.gameMode != null) {
         InteractionHand var4 = var1.d() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         if (var1.d() || InventoryUtil.a(var1.h(), var3)) {
            f_a.gameMode.useItemOn(f_a.player, var4, var0);
            if (var2) {
               EntityUtil.a(f_a.player, var4);
            } else {
               f_a.getConnection().send(ServerboundPunchPacket.INSTANCE);
            }

            if (var3) {
               InventoryUtil.d();
            }
         }
      }
   }

   public static boolean a(BlockPos var0, boolean var1) {
      BlockState var2 = f_a.level.getBlockState(var0);
      return !var2.canBeReplaced() ? false : !var1 || f_a.level.isUnobstructed(Blocks.OBSIDIAN.defaultBlockState(), var0, CollisionContext.empty());
   }

   public static Direction a(BlockPos var0) {
      for (Direction var4 : Direction.values()) {
         BlockState var5 = f_a.level.getBlockState(var0.relative(var4));
         if (!var5.isAir() && !a(var5.getBlock()) && var5.getFluidState().isEmpty() && !var5.canBeReplaced()) {
            return var4;
         }
      }

      return null;
   }

   public static boolean a(Block var0) {
      return var0 instanceof CraftingTableBlock
         || var0 instanceof AnvilBlock
         || var0 instanceof ButtonBlock
         || var0 instanceof BaseEntityBlock
         || var0 instanceof BedBlock
         || var0 instanceof FenceGateBlock
         || var0 instanceof DoorBlock
         || var0 instanceof NoteBlock
         || var0 instanceof TrapDoorBlock;
   }
}
