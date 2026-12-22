package com.duelsenjoyer.client.util.parkour;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ParkourA {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;
   public static final int f_e = 4;
   public static final int f_f = 3;
   private static final int f_g = 7;
   private static final int[][] f_h = new int[][]{{0, -1, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}};

   private ParkourA() {
   }

   public static long a(int var0, int var1, int var2) {
      return (long)(var0 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var1 & 4095;
   }

   public static List<int[]> a(double var0, double var2, double var4, double var6) {
      double var8 = 1.0E-4;
      ArrayList var10 = new ArrayList(4);

      for (int var11 = (int)Math.floor(var0 + 1.0E-4); var11 <= (int)Math.floor(var4 - 1.0E-4); var11++) {
         for (int var12 = (int)Math.floor(var2 + 1.0E-4); var12 <= (int)Math.floor(var6 - 1.0E-4); var12++) {
            var10.add(new int[]{var11, var12});
         }
      }

      return var10;
   }

   public static ParkourA.I_d a(List<int[]> var0, int var1, int var2, double var3, double var5, double var7, double var9, ParkourA.I_c var11, ParkourA.I_e var12) {
      ArrayList var13 = new ArrayList();
      HashSet var14 = new HashSet();

      for (int[] var16 : var0) {
         for (int var17 = var1; var17 <= var2; var17++) {
            var13.add(new int[]{var16[0], var17, var16[1]});
            var14.add(a(var16[0], var17, var16[1]));
         }
      }

      boolean var41 = var11.j() || !var11.e() && var0.size() < 4;
      double var42 = Math.sqrt(var7 * var7 + var9 * var9);
      boolean var18 = var11.d() > 0.0 && var42 > 0.02;
      ArrayList<ParkourA.I_a> var19 = new ArrayList<>();
      HashSet var20 = new HashSet();
      int var21 = 0;

      for (int var22 = 0; var22 < var13.size(); var22++) {
         int[] var23 = (int[])var13.get(var22);

         for (int[] var27 : f_h) {
            if ((var27[1] <= 0 || var11.a()) && (var27[1] >= 0 || var11.c())) {
               int var28 = var23[0] + var27[0];
               int var29 = var23[1] + var27[1];
               int var30 = var23[2] + var27[2];
               long var31 = a(var28, var29, var30);
               if (!var14.contains(var31) && !var20.contains(var31)) {
                  if (!var12.a(var28, var29, var30)) {
                     if (var21 < var11.g() && var12.b(var28, var29, var30)) {
                        var21++;
                        var14.add(var31);
                        var13.add(new int[]{var28, var29, var30});
                     }
                  } else {
                     var20.add(var31);
                     if (var27[1] > 0) {
                        double var33 = var11.f() ? Math.min(4.0, Math.hypot(var28 + 0.5 - var11.h(), var30 + 0.5 - var11.i()) * 0.6) : 0.0;
                        var19.add(new ParkourA.I_a(var28, var29, var30, 2, (var11.b() ? -10.0 : 30.0) - var33));
                     } else if (var27[1] < 0) {
                        var19.add(new ParkourA.I_a(var28, var29, var30, 3, 25.0));
                     } else {
                        double var57 = var29 <= var1 ? 0.0 : 10.0 + Math.min(3, var29 - var1 - 1);
                        if (var41 && var29 <= var1 + 1) {
                           var57 = 10.0 - var57;
                           if (var0.size() > 1
                              && !var14.contains(a(var23[0] + var27[2], var29, var23[2] + var27[0]))
                              && !var14.contains(a(var23[0] - var27[2], var29, var23[2] - var27[0]))) {
                              var57 += 4.5;
                           }
                        }

                        if (var11.e()) {
                           var57 -= Math.min(4.0, Math.hypot(var28 + 0.5 - var11.h(), var30 + 0.5 - var11.i()) * 0.6);
                        }

                        double var35 = var28 + 0.5 - var3;
                        double var37 = var30 + 0.5 - var5;
                        double var39 = Math.sqrt(var35 * var35 + var37 * var37);
                        if (var18 && var39 > 1.0E-6) {
                           var57 -= (var35 * var7 + var37 * var9) / (var39 * var42) * var11.d();
                        }

                        var19.add(new ParkourA.I_a(var28, var29, var30, var29 <= var1 ? 0 : 1, var57));
                     }
                  }
               }
            }
         }
      }

      var19.sort(Comparator.comparingDouble(ParkourA.I_a::f));
      HashMap<Long, ParkourA.I_a> var43 = new HashMap<>();

      for (ParkourA.I_a var46 : var19) {
         var43.put(var46.m_a(), var46);
      }

      ArrayList var45 = new ArrayList(var19.size() + 4);
      HashSet var47 = new HashSet();
      ArrayList var48 = new ArrayList();

      for (ParkourA.I_a var51 : var19) {
         if (!var47.contains(var51.m_a())) {
            List<ParkourA.I_a> var53 = var12.e(var51.a, var51.b, var51.c) ? null : a(var51, var14, var43, var47, var12);
            if (var53 == null) {
               var48.add(var51);
            } else {
               for (ParkourA.I_a var56 : var53) {
                  var45.add(var56);
                  var47.add(var56.m_a());
               }
            }
         }
      }

      boolean var50 = true;

      while (var50) {
         var50 = false;

         for (int var52 = 0; var52 < var48.size(); var52++) {
            ParkourA.I_a var54 = (ParkourA.I_a)var48.get(var52);
            if (var47.contains(var54.m_a()) || !var12.e(var54.a, var54.b, var54.c) && a(var54.a, var54.b, var54.c, var47, var12)) {
               if (var47.add(var54.m_a())) {
                  var45.add(var54);
               }

               var48.remove(var52--);
               var50 = true;
            }
         }
      }

      return new ParkourA.I_d(var45, var48);
   }

   private static boolean a(int var0, int var1, int var2, Set<Long> var3, ParkourA.I_e var4) {
      if (var4.d(var0, var1, var2)) {
         return true;
      }

      for (int[] var8 : f_h) {
         int var9 = var0 + var8[0];
         int var10 = var1 + var8[1];
         int var11 = var2 + var8[2];
         if ((var3.contains(a(var9, var10, var11)) || var4.c(var9, var10, var11)) && var4.a(var9, var10, var11, var0, var1, var2)) {
            return true;
         }
      }

      return false;
   }

   private static List<ParkourA.I_a> a(ParkourA.I_a var0, Set<Long> var1, Map<Long, ParkourA.I_a> var2, Set<Long> var3, ParkourA.I_e var4) {
      ArrayDeque var5 = new ArrayDeque();
      HashSet var6 = new HashSet();
      var5.add(new ParkourA.I_b(var0, null, 0, 1));

      while (!var5.isEmpty()) {
         ParkourA.I_b var7 = (ParkourA.I_b)var5.poll();
         ParkourA.I_a var8 = var7.a;
         if (var6.add(var8.m_a())) {
            if (a(var8.a, var8.b, var8.c, var3, var4)) {
               ArrayList var19 = new ArrayList(var7.d);

               for (ParkourA.I_b var20 = var7; var20 != null; var20 = var20.b) {
                  var19.add(var20.a);
               }

               return var19;
            }

            if (var7.d < 7) {
               for (int[] var12 : f_h) {
                  int var13 = var8.a + var12[0];
                  int var14 = var8.b + var12[1];
                  int var15 = var8.c + var12[2];
                  long var16 = a(var13, var14, var15);
                  if (!var6.contains(var16)
                     && !var1.contains(var16)
                     && var4.a(var13, var14, var15)
                     && var4.a(var13, var14, var15, var8.a, var8.b, var8.c)
                     && !var4.e(var13, var14, var15)) {
                     ParkourA.I_a var18 = (ParkourA.I_a)var2.get(var16);
                     if (var18 != null) {
                        var5.addFirst(new ParkourA.I_b(var18, var7, var7.c, var7.d + 1));
                     } else if (var7.c < 3) {
                        var5.addLast(new ParkourA.I_b(new ParkourA.I_a(var13, var14, var15, 4, var0.e), var7, var7.c + 1, var7.d + 1));
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   public record I_a(int a, int b, int c, int d, double e) {
      public long m_a() {
         return ParkourA.a(this.a, this.b, this.c);
      }

      public int b() {
         return this.a;
      }

      public int c() {
         return this.b;
      }

      public int d() {
         return this.c;
      }

      public int m_e() {
         return this.d;
      }

      public double f() {
         return this.e;
      }
   }

   private record I_b(ParkourA.I_a a, ParkourA.I_b b, int c, int d) {
   }

   public record I_c(boolean a, boolean b, boolean c, double d, boolean e, boolean f, int g, double h, double i, boolean j) {
   }

   public record I_d(List<ParkourA.I_a> b, List<ParkourA.I_a> c) {
      public static final ParkourA.I_d a = new ParkourA.I_d(List.of(), List.of());

      public boolean a() {
         return this.b.isEmpty() && this.c.isEmpty();
      }
   }

   public interface I_e {
      boolean a(int var1, int var2, int var3);

      boolean b(int var1, int var2, int var3);

      boolean c(int var1, int var2, int var3);

      boolean e(int var1, int var2, int var3);

      default boolean d(int var1, int var2, int var3) {
         return false;
      }

      boolean a(int var1, int var2, int var3, int var4, int var5, int var6);
   }
}
