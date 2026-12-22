package com.duelsenjoyer.client.util.pathing;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class PathingH {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static final MutableBlockPos f_b = new MutableBlockPos();

   private PathingH() {
   }

   public static ClientLevel a() {
      return f_a.level;
   }

   public static boolean a(int var0, int var1, int var2) {
      ClientLevel var3 = f_a.level;
      return var3 != null && !var3.isOutsideBuildHeight(var1) && var3.getChunkSource().hasChunk(var0 >> 4, var2 >> 4);
   }

   public static boolean a(BlockPos var0) {
      return a(var0.getX(), var0.getY(), var0.getZ());
   }

   public static BlockState b(int var0, int var1, int var2) {
      return !a(var0, var1, var2) ? null : f_a.level.getBlockState(f_b.set(var0, var1, var2));
   }

   public static BlockState b(BlockPos var0) {
      return b(var0.getX(), var0.getY(), var0.getZ());
   }

   public static boolean a(BlockState var0) {
      return var0 != null && var0.getFluidState().is(FluidTags.LAVA);
   }

   public static boolean b(BlockState var0) {
      return var0 != null && !var0.getFluidState().isEmpty();
   }

   public static boolean c(BlockState var0) {
      if (var0 == null) {
         return true;
      }

      Block var1 = var0.getBlock();
      return var1 == Blocks.FIRE
         || var1 == Blocks.SOUL_FIRE
         || var1 == Blocks.MAGMA_BLOCK
         || var1 == Blocks.CAMPFIRE
         || var1 == Blocks.SOUL_CAMPFIRE
         || var1 == Blocks.CACTUS
         || var1 == Blocks.SWEET_BERRY_BUSH
         || var1 == Blocks.WITHER_ROSE
         || var1 == Blocks.POWDER_SNOW
         || var1 == Blocks.COBWEB
         || var1 == Blocks.POINTED_DRIPSTONE
         || var1 == Blocks.NETHER_PORTAL
         || var1 == Blocks.END_PORTAL
         || var1 == Blocks.END_GATEWAY
         || var1 == Blocks.LAVA
         || var1 == Blocks.LAVA_CAULDRON
         || var1 == Blocks.SCAFFOLDING
         || var1 == Blocks.HONEY_BLOCK
         || var1 == Blocks.SLIME_BLOCK
         || var1 == Blocks.SOUL_SAND;
   }

   public static boolean c(int var0, int var1, int var2) {
      BlockState var3 = b(var0, var1, var2);
      return var3 != null && !b(var3) && !c(var3) ? var3.isAir() || var3.getCollisionShape(f_a.level, f_b.set(var0, var1, var2)).isEmpty() : false;
   }

   public static boolean c(BlockPos var0) {
      return c(var0.getX(), var0.getY(), var0.getZ());
   }

   public static boolean d(int var0, int var1, int var2) {
      BlockState var3 = b(var0, var1, var2);
      return var3 != null && !var3.isAir() && !c(var3) && !b(var3) ? var3.isFaceSturdy(f_a.level, f_b.set(var0, var1, var2), Direction.UP) : false;
   }

   public static boolean e(int var0, int var1, int var2) {
      for (int var3 = 0; var3 <= 1; var3++) {
         if (a(b(var0, var1 + var3, var2))
            || a(b(var0 + 1, var1 + var3, var2))
            || a(b(var0 - 1, var1 + var3, var2))
            || a(b(var0, var1 + var3, var2 + 1))
            || a(b(var0, var1 + var3, var2 - 1))) {
            return true;
         }
      }

      return a(b(var0, var1 + 2, var2)) || a(b(var0, var1 - 1, var2));
   }

   public static boolean d(BlockPos var0) {
      return e(var0.getX(), var0.getY(), var0.getZ());
   }

   public static boolean f(int var0, int var1, int var2) {
      return c(var0, var1, var2) && c(var0, var1 + 1, var2) && d(var0, var1 - 1, var2) && !e(var0, var1, var2);
   }

   public static boolean e(BlockPos var0) {
      return f(var0.getX(), var0.getY(), var0.getZ());
   }

   public static boolean f(BlockPos var0) {
      BlockState var1 = b(var0);
      return var1 != null && !var1.isAir() && var1.getBlock() != Blocks.WATER && var1.getBlock() != Blocks.LAVA
         ? var1.getDestroySpeed(f_a.level, var0) >= 0.0F
         : false;
   }

   public static boolean g(BlockPos var0) {
      BlockState var1 = b(var0);
      if (var1 != null && !b(var1)) {
         int var2 = var0.getX();
         int var3 = var0.getY();
         int var4 = var0.getZ();
         BlockState var5 = b(var2, var3 + 1, var4);
         return var5 == null || b(var5) || g(var2 + 1, var3, var4) || g(var2 - 1, var3, var4) || g(var2, var3, var4 + 1) || g(var2, var3, var4 - 1);
      } else {
         return true;
      }
   }

   public static boolean h(BlockPos var0) {
      int var1 = var0.getX();
      int var2 = var0.getY();
      int var3 = var0.getZ();
      return b(var0) != null
         && b(var1 + 1, var2, var3) != null
         && b(var1 - 1, var2, var3) != null
         && b(var1, var2, var3 + 1) != null
         && b(var1, var2, var3 - 1) != null;
   }

   private static boolean g(int var0, int var1, int var2) {
      BlockState var3 = b(var0, var1, var2);
      return var3 == null || b(var3);
   }

   public static boolean i(BlockPos var0) {
      BlockState var1 = b(var0.getX(), var0.getY() + 1, var0.getZ());
      return var1 != null && var1.getBlock() instanceof FallingBlock;
   }

   public static int a(int var0, int var1, int var2, int var3) {
      for (int var4 = 0; var4 <= var3; var4++) {
         if (d(var0, var1 - var4 - 1, var2)) {
            return e(var0, var1 - var4, var2) ? -1 : var4;
         }

         if (!c(var0, var1 - var4 - 1, var2)) {
            return -1;
         }
      }

      return -1;
   }
}
