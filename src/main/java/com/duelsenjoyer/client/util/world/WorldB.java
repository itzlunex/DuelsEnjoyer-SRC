package com.duelsenjoyer.client.util.world;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public final class WorldB {
   public static final int[] f_a = new int[]{0, 1, 0, -1};
   public static final int[] f_b = new int[]{-1, 0, 1, 0};
   public static final int f_c = 0;
   public static final int f_d = 1;
   public static final int f_e = 2;
   private final Random f_o;
   public int f_f = 10;
   public int f_g = 26;
   public int f_h = 35;
   public int f_i = 4;
   public int f_j = 9;
   public int f_k = 30;
   public WorldB.I_a f_l;
   public WorldB.I_a f_m;
   private final HashMap<Long, Boolean> f_p = new HashMap<>();
   private final HashMap<Long, Boolean> f_q = new HashMap<>();
   private int f_r;
   private final HashSet<Long> f_s = new HashSet<>();
   private final ArrayDeque<int[]> f_t = new ArrayDeque<>();
   private int f_u;
   private int f_v;
   private int f_w;
   private int f_x;
   private int f_y;
   public int f_n;
   private boolean f_z;
   private int f_A;
   private int f_B;
   private int f_C = -1;
   private int f_D;
   private int f_E;
   private boolean f_F;
   private int f_G;
   private int f_H;

   public WorldB(long var1) {
      this.f_o = new Random(var1);
   }

   private static long g(int var0, int var1) {
      return (long)var0 << 32 ^ var1 & 4294967295L;
   }

   public void a() {
      this.f_s.clear();
      this.f_F = false;
      this.f_C = -1;
      this.f_z = false;
      this.f_q.clear();
      this.f_r = 0;
      this.f_t.clear();
      this.f_x = 0;
      this.f_y = 0;
   }

   public void a(int var1, int var2, int var3) {
      this.f_t.clear();
      this.f_q.clear();
      this.f_p.clear();
      this.f_v = var1;
      this.f_w = var2;
      this.f_u = Math.floorMod(var3, 4);
      this.a(var1, var2);
      this.k();
   }

   public boolean b() {
      return !this.f_t.isEmpty();
   }

   public int[] c() {
      return this.f_t.peekFirst();
   }

   public int d() {
      return this.f_u;
   }

   public int e() {
      return this.f_x;
   }

   public int f() {
      return this.f_y;
   }

   public void a(int var1, int var2) {
      if (this.f_F && Math.abs(var1 - this.f_D) + Math.abs(var2 - this.f_E) == 1) {
         this.f_C = b(this.f_D, this.f_E, var1, var2);
      }

      this.f_F = true;
      this.f_D = var1;
      this.f_E = var2;

      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            this.f_s.add(g(var1 + var3, var2 + var4));
         }
      }
   }

   public boolean b(int var1, int var2) {
      return this.f_s.contains(g(var1, var2));
   }

   public boolean c(int var1, int var2) {
      if (this.f_s.contains(g(var1, var2))) {
         return true;
      } else {
         return this.f_l == null
            ? false
            : this.h(var1, var2) || this.h(var1 + 1, var2) || this.h(var1 - 1, var2) || this.h(var1, var2 + 1) || this.h(var1, var2 - 1);
      }
   }

   private boolean h(int var1, int var2) {
      long var3 = g(var1, var2);
      Boolean var5 = this.f_q.get(var3);
      if (var5 == null) {
         if (this.f_q.size() > 60000) {
            this.f_q.clear();
         }

         var5 = this.f_l.mined(var1, var2);
         this.f_q.put(var3, var5);
         if (var5) {
            this.f_r++;
         }
      }

      return var5;
   }

   public boolean d(int var1, int var2) {
      if (this.f_m == null) {
         return false;
      }

      long var3 = g(var1, var2);
      Boolean var5 = this.f_p.get(var3);
      if (var5 == null) {
         if (this.f_p.size() > 20000) {
            this.f_p.clear();
         }

         var5 = this.f_m.mined(var1, var2);
         this.f_p.put(var3, var5);
      }

      return var5;
   }

   public int a(int var1, int var2, int var3, int var4) {
      int var5 = 0;

      while (var5 < var4 && !this.d(var1 + f_a[var3] * (var5 + 1), var2 + f_b[var3] * (var5 + 1))) {
         var5++;
      }

      return var5;
   }

   public int g() {
      return this.f_r;
   }

   public int h() {
      return this.f_t.size();
   }

   public void i() {
      this.f_n = 0;
      int[] var1 = this.f_t.pollFirst();
      if (var1 != null) {
         this.f_v = var1[0];
         this.f_w = var1[1];
      }

      if (this.f_t.isEmpty()) {
         this.f_u = this.c(this.f_v, this.f_w, -1);
         this.k();
      }
   }

   public void e(int var1, int var2) {
      this.f_n++;
      int[] var3 = this.f_t.peekFirst();
      int var4 = this.f_u;
      if (var3 != null && (var3[0] != var1 || var3[1] != var2)) {
         var4 = b(var1, var2, var3[0], var3[1]);
      }

      if (this.f_z && Math.abs(var1 - this.f_A) + Math.abs(var2 - this.f_B) <= 1) {
         this.f_G |= 1 << var4;
      } else {
         this.f_z = true;
         this.f_A = var1;
         this.f_B = var2;
         this.f_G = 1 << var4;
         this.f_H = this.f_C >= 0 ? this.f_C : var4;
      }

      this.f_t.clear();
      this.f_p.clear();
      this.f_v = var1;
      this.f_w = var2;
      this.f_u = this.f_H;
      int var5 = this.f_H + 2 & 3;
      int var6 = this.f_G;
      if ((var6 | 1 << var5) == 15) {
         this.f_u = var5;
         this.f_G = 0;
         this.f_z = false;
         this.j();
      } else {
         this.f_u = this.c(var1, var2, var6 | 1 << var5);
         this.k();
      }
   }

   public void f(int var1, int var2) {
      this.e(var1, var2);
   }

   public static int b(int var0, int var1, int var2, int var3) {
      int var4 = var2 - var0;
      int var5 = var3 - var1;
      if (Math.abs(var4) >= Math.abs(var5)) {
         return var4 > 0 ? 1 : 3;
      } else {
         return var5 > 0 ? 2 : 0;
      }
   }

   private void j() {
      int var1 = this.i(3, 6);
      this.f_t.addLast(new int[]{this.f_v + f_a[this.f_u] * var1, this.f_w + f_b[this.f_u] * var1, 2});
   }

   public double b(int var1, int var2, int var3) {
      int var4 = f_a[var3 + 1 & 3];
      int var5 = f_b[var3 + 1 & 3];
      int var6 = 0;
      int var7 = 0;

      for (int var8 = 2; var8 <= 16; var8++) {
         for (int var9 = -1; var9 <= 1; var9++) {
            var7++;
            if (!this.c(var1 + f_a[var3] * var8 + var4 * var9, var2 + f_b[var3] * var8 + var5 * var9)) {
               var6++;
            }
         }
      }

      return (double)var6 / var7;
   }

   private int c(int var1, int var2, int var3, int var4) {
      int var5 = f_a[var3 + 1 & 3];
      int var6 = f_b[var3 + 1 & 3];
      int var7 = var1 + f_a[var3] * var4;
      int var8 = var2 + f_b[var3] * var4;
      int var9 = 0;

      for (int var10 = -1; var10 <= 1; var10++) {
         if (this.c(var7 + var5 * var10, var8 + var6 * var10)) {
            var9++;
         }
      }

      return var9;
   }

   private int d(int var1, int var2, int var3, int var4) {
      for (int var5 = 2; var5 <= var4; var5++) {
         if (this.c(var1, var2, var3, var5) >= 2) {
            int var6 = 0;

            for (int var7 = var5 + 1; var7 <= var5 + 6; var7++) {
               if (this.c(var1, var2, var3, var7) == 0) {
                  var6++;
               }
            }

            if (var6 < 3) {
               return Math.max(3, var5 - 1);
            }
         }
      }

      return var4;
   }

   private int c(int var1, int var2, int var3) {
      return this.d(var1, var2, var3 < 0 ? 0 : 1 << var3);
   }

   private int d(int var1, int var2, int var3) {
      int var4 = this.f_u;
      int[] var5 = new int[]{var4, var4 + 3 & 3, var4 + 1 & 3, var4 + 2 & 3};
      double[] var6 = new double[]{1.0, 0.9, 0.9, 0.0};
      double[] var7 = new double[4];
      double var8 = 0.0;

      for (int var10 = 0; var10 < 3; var10++) {
         var8 = Math.max(var8, this.b(var1, var2, var5[var10]));
      }

      if (var8 < 0.25) {
         var6[3] = 0.6;
      }

      double var15 = 0.0;

      for (int var12 = 0; var12 < 4; var12++) {
         if ((var3 & 1 << var5[var12]) == 0) {
            double var13 = this.b(var1, var2, var5[var12]);
            var7[var12] = var6[var12] * (var13 * var13 + 0.02);
            if (this.f_m != null && this.a(var1, var2, var5[var12], 3) < 2) {
               var7[var12] *= 0.03;
            }

            var15 += var7[var12];
         }
      }

      if (var15 <= 0.0) {
         int var17 = 0;
         int var18 = this.f_o.nextInt(4);

         while (var17 < 4) {
            int var19 = var18 + var17 & 3;
            if ((var3 & 1 << var19) == 0) {
               return var19;
            }

            var17++;
         }

         return var4 + 2 & 3;
      } else {
         double var16 = this.f_o.nextDouble() * var15;

         for (int var14 = 0; var14 < 4; var14++) {
            var16 -= var7[var14];
            if (var16 <= 0.0 && var7[var14] > 0.0) {
               return var5[var14];
            }
         }

         return var5[0];
      }
   }

   private int i(int var1, int var2) {
      return var2 <= var1 ? var1 : var1 + this.f_o.nextInt(var2 - var1 + 1);
   }

   private void k() {
      this.f_x++;
      int var1 = this.f_o.nextInt(100) < 15 ? this.i(3, 5) : this.i(Math.max(3, this.f_f), Math.max(this.f_f, this.f_g));
      int var2 = this.f_u;
      var1 = this.d(this.f_v, this.f_w, var2, var1);
      if (this.f_m != null) {
         int var3 = this.a(this.f_v, this.f_w, var2, var1);
         if (var3 < var1) {
            var1 = Math.max(1, var3);
         }
      }

      int var17 = this.f_v + f_a[var2] * var1;
      int var4 = this.f_w + f_b[var2] * var1;
      if (var1 >= 8 && this.f_o.nextInt(100) < this.f_h) {
         int var5 = this.i(3, var1 - 3);
         int var6 = this.f_v + f_a[var2] * var5;
         int var7 = this.f_w + f_b[var2] * var5;
         int var8 = var2 + 3 & 3;
         int var9 = var2 + 1 & 3;
         double var10 = this.b(var6, var7, var8);
         double var12 = this.b(var6, var7, var9);
         int var14 = this.f_o.nextDouble() * (var10 + var12 + 1.0E-4) < var10 ? var8 : var9;
         int var15 = this.i(Math.max(2, this.f_i), Math.max(this.f_i, this.f_j));
         this.f_y++;
         this.f_t.addLast(new int[]{var6, var7, 0});
         this.f_t.addLast(new int[]{var6 + f_a[var14] * var15, var7 + f_b[var14] * var15, 1});
         if (this.f_o.nextInt(100) < this.f_k) {
            this.f_t.addLast(new int[]{var6, var7, 2});
            this.f_t.addLast(new int[]{var17, var4, 0});
         } else {
            this.f_u = var14;
         }
      } else {
         this.f_t.addLast(new int[]{var17, var4, 0});
      }
   }

   public interface I_a {
      boolean mined(int var1, int var2);
   }
}
