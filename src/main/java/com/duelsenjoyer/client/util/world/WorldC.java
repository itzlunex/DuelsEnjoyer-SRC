package com.duelsenjoyer.client.util.world;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.ToDoubleFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class WorldC {
   private static final int[][] f_m = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private static final double f_n = 1.0 / 0.0;
   private static final double f_o = 4.7;
   private final WorldF f_p;
   private final MutableBlockPos f_q = new MutableBlockPos();
   private final Long2ObjectOpenHashMap<WorldC.I_d> f_r = new Long2ObjectOpenHashMap();
   private final PriorityQueue<WorldC.I_a> f_s = new PriorityQueue<>((var0, var1x) -> Double.compare(var0.b, var1x.b));
   private final Long2DoubleOpenHashMap f_t = new Long2DoubleOpenHashMap();
   private final Long2DoubleOpenHashMap f_u = new Long2DoubleOpenHashMap();
   private final Long2DoubleOpenHashMap f_v = new Long2DoubleOpenHashMap();
   public LongOpenHashSet f_a = new LongOpenHashSet();
   public int f_b = 15;
   public double f_c = 2.0;
   public int f_d = 6;
   public int f_e = 118;
   public int f_f = 6000;
   public double f_g = 2.2;
   public double f_h = 3.0;
   public boolean f_i;
   public ToDoubleFunction<BlockState> f_j = var0 -> 10.0;
   public int f_k;
   public double f_l = 1.0;
   private WorldC.I_b f_w;
   private WorldC.I_e f_x = WorldC.I_e.IDLE;
   private WorldC.I_d f_y;
   private WorldC.I_d f_z;
   private double f_A;
   private WorldC.I_d f_B;
   private int f_C;

   public static WorldC.I_b a(BlockPos var0, final int var1) {
      final int var2 = var0.getX();
      final int var3 = var0.getY();
      final int var4 = var0.getZ();
      return new WorldC.I_b() {
         @Override
         public boolean a(int var1x, int var2x, int var3x) {
            return Math.abs(var1x - var2) + Math.abs(var2x - var3) + Math.abs(var3x - var4) <= var1;
         }

         @Override
         public double b(int var1x, int var2x, int var3x) {
            return Math.abs(var1x - var2) + Math.abs(var3x - var4) + Math.abs(var2x - var3) * 1.2;
         }
      };
   }

   public static WorldC.I_b a(BlockPos var0) {
      final int var1 = var0.getX();
      final int var2 = var0.getY();
      final int var3 = var0.getZ();
      return new WorldC.I_b() {
         @Override
         public boolean a(int var1x, int var2x, int var3x) {
            int var4 = Math.abs(var1x - var1);
            int var5 = Math.abs(var3x - var3);
            return var4 + var5 == 1 ? var2 == var2x || var2 == var2x + 1 : var4 + var5 == 0 && var2 == var2x + 2;
         }

         @Override
         public double b(int var1x, int var2x, int var3x) {
            return Math.max(0, Math.abs(var1x - var1) + Math.abs(var3x - var3) - 1) + Math.abs(var2x - var2) * 1.2;
         }
      };
   }

   public WorldC(WorldF var1) {
      this.f_p = var1;
      this.f_t.defaultReturnValue(0.0 / 0.0);
      this.f_u.defaultReturnValue(0.0 / 0.0);
      this.f_v.defaultReturnValue(0.0 / 0.0);
   }

   public void a() {
      this.f_r.clear();
      this.f_s.clear();
      this.f_t.clear();
      this.f_u.clear();
      this.f_v.clear();
      this.f_x = WorldC.I_e.IDLE;
      this.f_B = null;
      this.f_z = null;
   }

   public void a(BlockPos var1, WorldC.I_b var2) {
      this.a();
      this.f_w = var2;
      this.f_C = 0;
      WorldC.I_d var3 = this.c(var1.getX(), var1.getY(), var1.getZ());
      var3.f_d = 0.0;
      this.f_y = var3;
      this.f_z = var3;
      this.f_A = var2.b(var3.f_a, var3.f_b, var3.f_c);
      this.f_s.add(new WorldC.I_a(var3, this.f_A * 4.7 * this.f_g));
      this.f_x = WorldC.I_e.RUNNING;
   }

   private WorldC.I_d c(int var1, int var2, int var3) {
      long var4 = BlockPos.asLong(var1, var2, var3);
      WorldC.I_d var6 = (WorldC.I_d)this.f_r.get(var4);
      if (var6 == null) {
         var6 = new WorldC.I_d(var1, var2, var3);
         this.f_r.put(var4, var6);
      }

      return var6;
   }

   public WorldC.I_e a(int var1) {
      if (this.f_x != WorldC.I_e.RUNNING) {
         return this.f_x;
      }

      while (var1-- > 0) {
         WorldC.I_a var2 = this.f_s.poll();
         if (var2 == null) {
            return this.d();
         }

         WorldC.I_d var3 = var2.a;
         if (!var3.f_g) {
            var3.f_g = true;
            this.f_C++;
            if (this.f_w.a(var3.f_a, var3.f_b, var3.f_c)) {
               this.f_B = var3;
               this.f_x = WorldC.I_e.FOUND;
               return this.f_x;
            }

            double var4 = this.f_w.b(var3.f_a, var3.f_b, var3.f_c);
            if (var4 < this.f_A) {
               this.f_A = var4;
               this.f_z = var3;
            }

            if (this.f_C >= this.f_f) {
               return this.d();
            }

            this.a(var3);
         }
      }

      return this.f_x;
   }

   private WorldC.I_e d() {
      if (this.f_i && this.f_z != null && this.f_z != this.f_y && this.f_A < this.f_w.b(this.f_y.f_a, this.f_y.f_b, this.f_y.f_c) - 2.0) {
         this.f_B = this.f_z;
         this.f_x = WorldC.I_e.FOUND;
      } else {
         this.f_x = WorldC.I_e.FAILED;
      }

      return this.f_x;
   }

   private void a(WorldC.I_d var1) {
      int var2 = var1.f_a;
      int var3 = var1.f_b;
      int var4 = var1.f_c;

      for (int[] var8 : f_m) {
         int var9 = var2 + var8[0];
         int var10 = var4 + var8[1];
         double var11 = this.a(var9, var3, var10);
         double var13 = this.a(var9, var3 + 1, var10);
         if (var11 < 1.0 / 0.0 && var13 < 1.0 / 0.0) {
            if (this.f(var9, var3, var10)) {
               this.a(var1, var9, var3, var10, WorldC.I_c.FLAT, 4.7 + var11 + var13);
            } else if (this.d(var9, var3 - 1, var10)) {
               for (int var15 = 1; var15 <= 3; var15++) {
                  int var16 = var3 - var15;
                  if (var16 < this.f_d || !this.d(var9, var16, var10)) {
                     break;
                  }

                  if (this.f(var9, var16, var10)) {
                     this.a(var1, var9, var16, var10, WorldC.I_c.FALL, 4.7 + var11 + var13 + var15 * 1.5);
                     break;
                  }
               }
            }

            if (var3 - 1 >= this.f_d && !this.d(var9, var3 - 1, var10)) {
               double var21 = this.a(var9, var3 - 1, var10);
               if (var21 < 1.0 / 0.0 && this.f(var9, var3 - 1, var10)) {
                  this.a(var1, var9, var3 - 1, var10, WorldC.I_c.DESCEND, 5.7 + var11 + var13 + var21);
               }
            }
         }

         if (var3 + 1 <= this.f_e && !this.d(var9, var3, var10) && this.f(var9, var3 + 1, var10)) {
            double var22 = this.e(var2, var3 + 2, var4);
            double var17 = this.a(var9, var3 + 1, var10);
            double var19 = this.a(var9, var3 + 2, var10);
            if (var22 < 1.0 / 0.0 && var17 < 1.0 / 0.0 && var19 < 1.0 / 0.0) {
               this.a(var1, var9, var3 + 1, var10, WorldC.I_c.ASCEND, 6.7 + var22 + var17 + var19);
            }
         }
      }
   }

   private void a(WorldC.I_d var1, int var2, int var3, int var4, WorldC.I_c var5, double var6) {
      if (var3 >= this.f_d && var3 <= this.f_e) {
         double var8 = this.g(var2, var3, var4);
         if (var8 != 1.0 / 0.0) {
            double var10 = var1.f_d + var6 + var8 + Math.abs(var3 - this.f_b) * this.f_c;
            WorldC.I_d var12 = this.c(var2, var3, var4);
            if (!var12.f_g && !(var10 >= var12.f_d)) {
               var12.f_d = var10;
               var12.f_e = var1;
               var12.f_f = var5;
               this.f_s.add(new WorldC.I_a(var12, var10 + this.f_w.b(var2, var3, var4) * 4.7 * this.f_g));
            }
         }
      }
   }

   private boolean d(int var1, int var2, int var3) {
      return this.a(var1, var2, var3) == 0.0;
   }

   public double a(int var1, int var2, int var3) {
      long var4 = BlockPos.asLong(var1, var2, var3);
      double var6 = this.f_t.get(var4);
      if (!Double.isNaN(var6)) {
         return var6;
      }

      var6 = this.a(var1, var2, var3, var4);
      this.f_t.put(var4, var6);
      return var6;
   }

   private double a(int var1, int var2, int var3, long var4) {
      if (this.f_a.contains(var4)) {
         return 1.0 / 0.0;
      }

      BlockState var6 = this.f_p.a(var1, var2, var3);
      if (var6 != null && var6.getFluidState().isEmpty() && !WorldF.c(var6)) {
         if (WorldF.a(var6, this.f_p.a(), this.f_q.set(var1, var2, var3))) {
            return 0.0;
         }

         if (this.f_p.a(var6, var1, var2, var3) && this.f_p.c(var1, var2, var3)) {
            double var7 = this.f_j.applyAsDouble(var6);
            if (!(var7 < 1.0 / 0.0)) {
               return 1.0 / 0.0;
            } else {
               return this.f_p.e(var1, var2, var3) ? 1.0 / 0.0 : var7 + this.f_h;
            }
         } else {
            return 1.0 / 0.0;
         }
      } else {
         return 1.0 / 0.0;
      }
   }

   private double e(int var1, int var2, int var3) {
      double var4 = this.a(var1, var2, var3);
      return var4 > 0.0 && var4 < 1.0 / 0.0 && this.f_p.e(var1, var2, var3) ? 1.0 / 0.0 : var4;
   }

   private boolean f(int var1, int var2, int var3) {
      long var4 = BlockPos.asLong(var1, var2, var3);
      double var6 = this.f_u.get(var4);
      if (Double.isNaN(var6)) {
         var6 = !this.f_a.contains(BlockPos.asLong(var1, var2 - 1, var3)) && this.f_p.f(var1, var2, var3) ? 1.0 : 0.0;
         this.f_u.put(var4, var6);
      }

      return var6 > 0.0;
   }

   private double g(int var1, int var2, int var3) {
      long var4 = BlockPos.asLong(var1, var2, var3);
      double var6 = this.f_v.get(var4);
      if (Double.isNaN(var6)) {
         int var8 = this.f_p.d(var1, var2, var3);
         int var9 = this.f_p.d(var1, var2 + 1, var3);
         var6 = var8 >= 0 && var9 >= 0 ? (var8 + var9) * 60.0 : 1.0 / 0.0;
         this.f_v.put(var4, var6);
      }

      return var6;
   }

   public List<WorldC.I_f> a(BlockPos var1, int var2, int var3, int var4) {
      this.a();
      ArrayList var5 = new ArrayList();
      int var6 = var1.getX();
      int var7 = var1.getY();
      int var8 = var1.getZ();
      if (var7 >= this.f_d && var7 <= this.f_e && Math.abs(var2) + Math.abs(var3) == 1) {
         for (int var9 = 0; var9 < var4; var9++) {
            int var10 = var6 + var2;
            int var11 = var8 + var3;
            if (!(this.a(var10, var7, var11) < 1.0 / 0.0)
               || !(this.a(var10, var7 + 1, var11) < 1.0 / 0.0)
               || !this.f(var10, var7, var11)
               || this.g(var10, var7, var11) != 0.0) {
               break;
            }

            var5.add(new WorldC.I_f(new BlockPos(var10, var7, var11), WorldC.I_c.FLAT, this.h(var10, var7, var11)));
            var6 = var10;
            var8 = var11;
         }

         return var5;
      } else {
         return var5;
      }
   }

   private BlockPos[] h(int var1, int var2, int var3) {
      int var4 = 2;

      for (int var5 = 2; var5 < 2 + Math.min(2, this.f_k); var5++) {
         if (this.d(var1, var2 + var5, var3)) {
            var4++;
         } else {
            BlockState var6 = this.f_p.a(var1, var2 + var5, var3);
            if (var6 == null || !(this.a(var1, var2 + var5, var3) < 1.0 / 0.0) || this.f_j.applyAsDouble(var6) > this.f_l) {
               break;
            }

            var4++;
         }
      }

      BlockPos[] var8 = new BlockPos[var4];
      boolean var9 = (var1 + var3 & 1) == 0;

      for (int var7 = 0; var7 < var4; var7++) {
         var8[var7] = new BlockPos(var1, var2 + (var9 ? var4 - 1 - var7 : var7), var3);
      }

      return var8;
   }

   public boolean b(int var1, int var2, int var3) {
      double var4 = this.a(var1, var2, var3);
      double var6 = this.a(var1, var2 + 1, var3);
      return var4 == 0.0 && var6 == 0.0 ? false : !(var4 < 1.0 / 0.0) || !(var6 < 1.0 / 0.0);
   }

   public void b() {
      if (this.f_x != WorldC.I_e.RUNNING) {
         this.f_t.clear();
         this.f_u.clear();
         this.f_v.clear();
      }
   }

   public List<WorldC.I_f> c() {
      ArrayList var1 = new ArrayList();
      if (this.f_B == null) {
         return var1;
      }

      for (WorldC.I_d var2 = this.f_B; var2 != null && var2.f_e != null; var2 = var2.f_e) {
         var1.add(new WorldC.I_f(new BlockPos(var2.f_a, var2.f_b, var2.f_c), var2.f_f, a(var2.f_e, var2)));
      }

      Collections.reverse(var1);
      return var1;
   }

   static BlockPos[] a(WorldC.I_d var0, WorldC.I_d var1) {
      return switch (var1.f_f) {
         case FLAT, FALL -> new BlockPos[]{new BlockPos(var1.f_a, var0.f_b + 1, var1.f_c), new BlockPos(var1.f_a, var0.f_b, var1.f_c)};
         case ASCEND -> new BlockPos[]{
            new BlockPos(var0.f_a, var0.f_b + 2, var0.f_c), new BlockPos(var1.f_a, var1.f_b + 1, var1.f_c), new BlockPos(var1.f_a, var1.f_b, var1.f_c)
         };
         case DESCEND -> new BlockPos[]{
            new BlockPos(var1.f_a, var0.f_b + 1, var1.f_c), new BlockPos(var1.f_a, var0.f_b, var1.f_c), new BlockPos(var1.f_a, var0.f_b - 1, var1.f_c)
         };
      };
   }

   private record I_a(WorldC.I_d a, double b) {
   }

   public interface I_b {
      boolean a(int var1, int var2, int var3);

      double b(int var1, int var2, int var3);
   }

   public enum I_c {
      FLAT,
      ASCEND,
      DESCEND,
      FALL;
   }

   private static final class I_d {
      final int f_a;
      final int f_b;
      final int f_c;
      double f_d = 1.7976931348623157E308;
      WorldC.I_d f_e;
      WorldC.I_c f_f;
      boolean f_g;

      I_d(int var1, int var2, int var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }
   }

   public enum I_e {
      IDLE,
      RUNNING,
      FOUND,
      FAILED;
   }

   public record I_f(BlockPos a, WorldC.I_c b, BlockPos[] c) {
   }
}
