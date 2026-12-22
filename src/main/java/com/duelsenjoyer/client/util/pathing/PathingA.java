package com.duelsenjoyer.client.util.pathing;

import com.duelsenjoyer.client.mixin.InputAccessor;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public final class PathingA {
   private static boolean f_a;
   private static boolean f_b;
   private static boolean f_c;
   private static boolean f_d;
   private static boolean f_e;
   private static boolean f_f;
   private static boolean f_g;
   private static boolean f_h;
   private static boolean f_i;

   private PathingA() {
   }

   public static void a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      f_b = var0;
      f_c = var1;
      f_d = var2;
      f_e = var3;
      f_f = var4;
      f_g = var5;
      f_h = var6;
      f_a = true;
   }

   public static void a(boolean var0) {
      a(false, false, false, false, false, var0, false);
   }

   public static void a() {
      f_a = false;
   }

   public static void b() {
      f_i = true;
   }

   public static boolean a(ClientInput var0) {
      if (!f_a) {
         return false;
      }

      f_a = false;
      var0.keyPresses = new Input(f_b, f_c, f_d, f_e, f_f, f_g, f_h);
      float var1 = f_b == f_c ? 0.0F : (f_b ? 1.0F : -1.0F);
      float var2 = f_d == f_e ? 0.0F : (f_d ? 1.0F : -1.0F);
      ((InputAccessor)var0).duelsenjoyer$setMovementVector(new Vec2(var2, var1).normalized());
      return true;
   }

   public static boolean c() {
      boolean var0 = f_i;
      f_i = false;
      return var0;
   }
}
