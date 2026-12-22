package com.duelsenjoyer.client.util.world;

public final class WorldA {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;

   private WorldA() {
   }

   public static boolean a(WorldA.I_b var0, int var1, int var2, int var3) {
      if (var0.kind(var1, var2, var3) == 1 && var0.kind(var1, var2 + 1, var3) == 1 && var0.kind(var1, var2 - 1, var3) == 0) {
         int var4 = var0.kind(var1, var2 + 2, var3);
         return var4 == 0 || var4 == 1 && var0.kind(var1, var2 + 3, var3) == 0;
      } else {
         return false;
      }
   }

   public static boolean a(WorldA.I_b var0, int var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 <= var4; var5++) {
         if (a(var0, var1, var2 + var5, var3) || var5 > 0 && a(var0, var1, var2 - var5, var3)) {
            return true;
         }
      }

      return false;
   }

   public static WorldA.I_c a(WorldA.I_b var0, int var1, int var2, int var3, int var4, int var5, WorldA.I_a var6) {
      WorldA.I_c var7 = new WorldA.I_c();
      var5 = Math.max(1, var5);

      for (int var8 = -var4; var8 <= var4; var8 += var5) {
         for (int var9 = -var4; var9 <= var4; var9 += var5) {
            int var10 = var1 + var8;
            int var11 = var3 + var9;
            if (var6 == null || !var6.excluded(var10, var11)) {
               int var12 = var0.kind(var10, var2, var11);
               if (var12 == 3) {
                  var7.f_d++;
               } else {
                  var7.f_a++;
                  if (var12 == 2 || var0.kind(var10, var2 + 1, var11) == 2) {
                     var7.f_c++;
                  } else if (a(var0, var10, var2, var11, 1)) {
                     var7.f_b++;
                  }
               }
            }
         }
      }

      return var7;
   }

   public interface I_a {
      boolean excluded(int var1, int var2);
   }

   public interface I_b {
      int kind(int var1, int var2, int var3);
   }

   public static final class I_c {
      public int f_a;
      public int f_b;
      public int f_c;
      public int f_d;

      public double a() {
         return this.f_a == 0 ? 0.0 : (double)this.f_b / this.f_a;
      }

      public double b() {
         return this.f_a == 0 ? 0.0 : (double)this.f_c / this.f_a;
      }
   }
}
