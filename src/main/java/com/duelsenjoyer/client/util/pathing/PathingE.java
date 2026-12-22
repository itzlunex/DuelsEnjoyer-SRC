package com.duelsenjoyer.client.util.pathing;

import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;

public final class PathingE {
   private static final int[][] f_b = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   public static int f_a;

   private PathingE() {
   }

   public static List<BlockPos> a(BlockPos var0, Predicate<BlockPos> var1, BlockPos var2, PathingE.I_b var3) {
      f_a = 0;
      if (var0 != null && var1 != null && PathingH.a() != null) {
         if (var1.test(var0)) {
            return new ArrayList<>();
         }

         Long2ObjectOpenHashMap var4 = new Long2ObjectOpenHashMap();
         Long2ByteOpenHashMap var5 = new Long2ByteOpenHashMap();
         PriorityQueue var6 = new PriorityQueue();
         PathingE.I_a var7 = new PathingE.I_a(var0.getX(), var0.getY(), var0.getZ());
         var7.f_e = a(var7.f_a, var7.f_b, var7.f_c, var2, var3);
         var4.put(var0.asLong(), var7);
         var6.add(var7);
         MutableBlockPos var8 = new MutableBlockPos();
         PathingE.I_a var9 = null;
         double var10 = var7.f_e - 1.0E-6;

         while (!var6.isEmpty()) {
            PathingE.I_a var12 = (PathingE.I_a)var6.poll();
            if (!var12.f_g) {
               var12.f_g = true;
               if (++f_a > var3.f_c) {
                  return var3.f_g && var9 != null ? a(var9) : null;
               }

               if (var3.f_g && var12 != var7 && var2 != null) {
                  double var13 = a(var12.f_a, var12.f_b, var12.f_c, var2, var3);
                  if (var13 < var10) {
                     var10 = var13;
                     var9 = var12;
                  }
               }

               if (var12 != var7 && var1.test(var8.set(var12.f_a, var12.f_b, var12.f_c))) {
                  return a(var12);
               }

               for (int var19 = 0; var19 < (var3.f_b ? 8 : 4); var19++) {
                  int var14 = f_b[var19][0];
                  int var15 = f_b[var19][1];
                  int var16 = var12.f_a + var14;
                  int var17 = var12.f_c + var15;
                  if (var19 >= 4) {
                     if (PathingH.c(var12.f_a + var14, var12.f_b, var12.f_c)
                        && PathingH.c(var12.f_a + var14, var12.f_b + 1, var12.f_c)
                        && PathingH.c(var12.f_a, var12.f_b, var12.f_c + var15)
                        && PathingH.c(var12.f_a, var12.f_b + 1, var12.f_c + var15)
                        && a(var5, var16, var12.f_b, var17)) {
                        a(var4, var6, var12, var16, var12.f_b, var17, 1.414, var2, var3, var8);
                     }
                  } else if (a(var5, var16, var12.f_b, var17)) {
                     a(var4, var6, var12, var16, var12.f_b, var17, 1.0, var2, var3, var8);
                  } else if (a(var5, var16, var12.f_b + 1, var17) && PathingH.c(var12.f_a, var12.f_b + 2, var12.f_c)) {
                     a(var4, var6, var12, var16, var12.f_b + 1, var17, 2.5, var2, var3, var8);
                  } else if (PathingH.c(var16, var12.f_b, var17) && PathingH.c(var16, var12.f_b + 1, var17)) {
                     int var18 = PathingH.a(var16, var12.f_b, var17, var3.f_a);
                     if (var18 > 0 && a(var5, var16, var12.f_b - var18, var17)) {
                        a(var4, var6, var12, var16, var12.f_b - var18, var17, 1.0 + 0.5 * var18, var2, var3, var8);
                     }
                  }
               }
            }
         }

         return var3.f_g && var9 != null ? a(var9) : null;
      } else {
         return null;
      }
   }

   private static boolean a(Long2ByteOpenHashMap var0, int var1, int var2, int var3) {
      long var4 = BlockPos.asLong(var1, var2, var3);
      byte var6 = var0.getOrDefault(var4, (byte)-1);
      if (var6 < 0) {
         var6 = (byte)(PathingH.f(var1, var2, var3) ? 1 : 0);
         var0.put(var4, var6);
      }

      return var6 == 1;
   }

   private static void a(
      Long2ObjectOpenHashMap<PathingE.I_a> var0,
      PriorityQueue<PathingE.I_a> var1,
      PathingE.I_a var2,
      int var3,
      int var4,
      int var5,
      double var6,
      BlockPos var8,
      PathingE.I_b var9,
      MutableBlockPos var10
   ) {
      var10.set(var3, var4, var5);
      if (var9.f_d == null || !var9.f_d.test(var10)) {
         if (var9.f_e != null) {
            var6 += var9.f_e.applyAsDouble(var10);
         }

         long var11 = BlockPos.asLong(var3, var4, var5);
         PathingE.I_a var13 = (PathingE.I_a)var0.get(var11);
         double var14 = var2.f_d + var6;
         if (var13 == null) {
            var13 = new PathingE.I_a(var3, var4, var5);
            var0.put(var11, var13);
         } else if (var13.f_g || var14 >= var13.f_d) {
            return;
         }

         var13.f_d = var14;
         var13.f_f = var2;
         var13.f_e = var14 + a(var3, var4, var5, var8, var9);
         var1.add(var13);
      }
   }

   private static double a(int var0, int var1, int var2, BlockPos var3, PathingE.I_b var4) {
      if (var3 == null) {
         return 0.0;
      }

      double var5 = Math.abs(var0 - var3.getX());
      double var7 = Math.abs(var1 - var3.getY());
      double var9 = Math.abs(var2 - var3.getZ());
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      return Math.max(0.0, var11 - var4.f_f);
   }

   private static List<BlockPos> a(PathingE.I_a var0) {
      ArrayList var1 = new ArrayList();

      for (PathingE.I_a var2 = var0; var2.f_f != null; var2 = var2.f_f) {
         var1.add(new BlockPos(var2.f_a, var2.f_b, var2.f_c));
      }

      Collections.reverse(var1);
      return var1;
   }

   private static final class I_a implements Comparable<PathingE.I_a> {
      final int f_a;
      final int f_b;
      final int f_c;
      double f_d;
      double f_e;
      PathingE.I_a f_f;
      boolean f_g;

      I_a(int var1, int var2, int var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }

      @Override
      public int compareTo(PathingE.I_a var1) {
         return Double.compare(this.f_e, var1.f_e);
      }
   }

   public static final class I_b {
      public int f_a = 3;
      public boolean f_b = true;
      public int f_c = 5000;
      public Predicate<BlockPos> f_d;
      public ToDoubleFunction<BlockPos> f_e;
      public double f_f = 4.5;
      public boolean f_g;
   }
}
