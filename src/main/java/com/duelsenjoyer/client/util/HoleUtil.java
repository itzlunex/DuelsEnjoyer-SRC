package com.duelsenjoyer.client.util;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class HoleUtil {
   private static final int[][] f_a = new int[][]{{0, 0}, {1, 0}, {0, 1}, {1, 1}};
   private static final Direction[] f_b = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};

   private HoleUtil() {
   }

   public static List<HoleUtil.I_a> a(BlockGetter var0, BlockPos var1, int var2, int var3, boolean var4, boolean var5, boolean var6, int var7) {
      ArrayList var8 = new ArrayList();

      for (int var9 = -var2; var9 <= var2; var9++) {
         for (int var10 = -var2; var10 <= var2; var10++) {
            for (int var11 = -var3; var11 <= var3; var11++) {
               if (var8.size() >= var7) {
                  return var8;
               }

               BlockPos var12 = var1.offset(var9, var11, var10);
               if (f(var0, var12) && f(var0, var12.above())) {
                  if (var4 && a(var0, var12)) {
                     boolean var14 = b(var0, var12);
                     if (!var6 || var14) {
                        var8.add(new HoleUtil.I_a(var12.immutable(), false, var14));
                     }
                  } else if (var5 && c(var0, var12) && d(var0, var12)) {
                     boolean var13 = e(var0, var12);
                     if (!var6 || var13) {
                        var8.add(new HoleUtil.I_a(var12.immutable(), true, var13));
                     }
                  }
               }
            }
         }
      }

      return var8;
   }

   private static boolean a(BlockGetter var0, BlockPos var1) {
      if (!g(var0, var1.below())) {
         return false;
      }

      for (Direction var5 : f_b) {
         if (!g(var0, var1.relative(var5))) {
            return false;
         }
      }

      return true;
   }

   private static boolean b(BlockGetter var0, BlockPos var1) {
      if (!h(var0, var1.below())) {
         return false;
      }

      for (Direction var5 : f_b) {
         if (!h(var0, var1.relative(var5))) {
            return false;
         }
      }

      return true;
   }

   private static boolean c(BlockGetter var0, BlockPos var1) {
      return !f(var0, var1.west()) && !f(var0, var1.north());
   }

   private static boolean d(BlockGetter var0, BlockPos var1) {
      for (int[] var5 : f_a) {
         BlockPos var6 = var1.offset(var5[0], 0, var5[1]);
         if (!f(var0, var6) || !f(var0, var6.above()) || !g(var0, var6.below())) {
            return false;
         }
      }

      for (BlockPos var8 : a(var1)) {
         if (!g(var0, var8)) {
            return false;
         }
      }

      return true;
   }

   private static boolean e(BlockGetter var0, BlockPos var1) {
      for (int[] var5 : f_a) {
         if (!h(var0, var1.offset(var5[0], -1, var5[1]))) {
            return false;
         }
      }

      for (BlockPos var7 : a(var1)) {
         if (!h(var0, var7)) {
            return false;
         }
      }

      return true;
   }

   private static Set<BlockPos> a(BlockPos var0) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (int[] var5 : f_a) {
         BlockPos var6 = var0.offset(var5[0], 0, var5[1]);
         var1.add(var6.north());
         var1.add(var6.south());
         var1.add(var6.east());
         var1.add(var6.west());
      }

      for (int[] var10 : f_a) {
         var1.remove(var0.offset(var10[0], 0, var10[1]));
      }

      return var1;
   }

   private static boolean f(BlockGetter var0, BlockPos var1) {
      return var0.getBlockState(var1).isAir();
   }

   private static boolean g(BlockGetter var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      return !var2.getCollisionShape(var0, var1).isEmpty();
   }

   private static boolean h(BlockGetter var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      return var2.is(Blocks.OBSIDIAN)
         || var2.is(Blocks.CRYING_OBSIDIAN)
         || var2.is(Blocks.BEDROCK)
         || var2.is(Blocks.ANCIENT_DEBRIS)
         || var2.is(Blocks.NETHERITE_BLOCK)
         || var2.is(Blocks.RESPAWN_ANCHOR);
   }

   public record I_a(BlockPos a, boolean b, boolean c) {
   }
}
