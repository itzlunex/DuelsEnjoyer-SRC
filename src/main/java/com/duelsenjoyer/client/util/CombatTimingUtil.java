package com.duelsenjoyer.client.util;

import net.minecraft.client.Minecraft;

public final class CombatTimingUtil {
   public static final int f_a = 20;
   public static final int f_b = 30;
   public static final int f_c = 35;
   public static final int f_d = 50;
   public static final int f_e = 70;
   public static final int f_f = 80;
   public static final int f_g = 90;
   public static final int f_h = 95;
   private static Object f_i;
   private static int f_j;
   private static long f_k;
   private static int f_l = -1;
   private static int f_m = -1;
   private static long f_n;

   private CombatTimingUtil() {
   }

   private static boolean a() {
      if (f_i != null && (InventoryUtil.b() > f_k || Minecraft.getInstance().player == null)) {
         f_i = null;
      }

      return f_i != null;
   }

   public static boolean a(Object var0, int var1) {
      return !a() || f_i == var0 || var1 > f_j;
   }

   public static boolean a(Object var0, int var1, int var2) {
      if (var0 != null && a(var0, var1)) {
         f_i = var0;
         f_j = var1;
         f_k = InventoryUtil.b() + Math.max(1, var2);
         f_n = Math.max(f_n, InventoryUtil.b() + 40L);
         return true;
      } else {
         return false;
      }
   }

   public static int a(int var0, int var1) {
      long var2 = InventoryUtil.b();
      int var4 = f_l >= 0 && f_m == var0 && var2 <= f_n ? f_l : var0;
      f_l = var4;
      f_m = var1;
      f_n = var2 + 40L;
      return var4;
   }

   public static void a(Object var0) {
      if (f_i == var0) {
         f_i = null;
      }
   }

   public static boolean b(Object var0) {
      return var0 != null && a() && f_i == var0;
   }
}
