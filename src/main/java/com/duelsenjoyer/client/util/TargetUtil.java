package com.duelsenjoyer.client.util;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class TargetUtil {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static final Map<Integer, TargetUtil.I_a> f_b = new HashMap<>();
   private static final Object f_c = new Object() {
      @com.duelsenjoyer.client.event.EventHandler(priority = 100000)
      private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
         TargetUtil.a();
      }
   };
   private static long f_d;

   private TargetUtil() {
   }

   private static void a() {
      if (f_a.level == null) {
         f_b.clear();
      } else {
         long var0 = ++f_d;
         Iterator var2 = f_b.values().iterator();

         while (var2.hasNext()) {
            TargetUtil.I_a var3 = (TargetUtil.I_a)var2.next();
            if (var0 - var3.f_m <= 60L && !var3.f_a.isRemoved() && var3.f_a.level() == f_a.level) {
               a(var3, var0);
            } else {
               var2.remove();
            }
         }
      }
   }

   private static void a(TargetUtil.I_a var0, long var1) {
      if (var0.f_n != var1) {
         Entity var3 = var0.f_a;
         double var4 = var3.getX();
         double var6 = var3.getY();
         double var8 = var3.getZ();
         if (var0.f_l != 0 && var1 - var0.f_n <= 2L) {
            double var20 = var4 - var0.f_b;
            double var12 = var6 - var0.f_c;
            double var14 = var8 - var0.f_d;
            if (var20 * var20 + var12 * var12 + var14 * var14 > 25.0) {
               var0.f_e = var0.f_f = var0.f_g = var0.f_h = var0.f_i = var0.f_j = var0.f_k = 0.0;
               var0.f_l = 1;
            } else {
               double var16 = var20 - var0.f_h;
               double var18 = var14 - var0.f_i;
               var0.f_h = var20;
               var0.f_i = var14;
               var0.f_e = var0.f_e + (var20 - var0.f_e) * 0.6;
               var0.f_g = var0.f_g + (var14 - var0.f_g) * 0.6;
               var0.f_f = var0.f_f + (var12 - var0.f_f) * 0.8;
               var0.f_j = var0.f_j + (Mth.clamp(var16, -0.15, 0.15) - var0.f_j) * 0.35;
               var0.f_k = var0.f_k + (Mth.clamp(var18, -0.15, 0.15) - var0.f_k) * 0.35;
               var0.f_l++;
            }
         } else {
            Vec3 var10 = RotationUtil.a(var3);
            if (var10.lengthSqr() > 25.0) {
               var10 = Vec3.ZERO;
            }

            var0.f_e = var0.f_h = var10.x;
            var0.f_f = var10.y;
            var0.f_g = var0.f_i = var10.z;
            var0.f_j = var0.f_k = 0.0;
            var0.f_l = 1;
         }

         var0.f_b = var4;
         var0.f_c = var6;
         var0.f_d = var8;
         var0.f_n = var1;
      }
   }

   private static TargetUtil.I_a d(Entity var0) {
      TargetUtil.I_a var1 = f_b.get(var0.getId());
      if (var1 == null || var1.f_a != var0) {
         var1 = new TargetUtil.I_a();
         var1.f_a = var0;
         f_b.put(var0.getId(), var1);
      }

      var1.f_m = f_d;
      a(var1, var1.f_m);
      return var1;
   }

   public static Vec3 a(Entity var0) {
      if (var0 == f_a.player) {
         return var0.getDeltaMovement();
      }

      TargetUtil.I_a var1 = d(var0);
      return new Vec3(var1.f_e, var1.f_f, var1.f_g);
   }

   public static Vec3 b(Entity var0) {
      TargetUtil.I_a var1 = d(var0);
      return new Vec3(var1.f_j, 0.0, var1.f_k);
   }

   public static int c(Entity var0) {
      return d(var0).f_l;
   }

   public static Vec3 a(Entity var0, double var1) {
      return b(var0, var1).add(var0.getX(), var0.getY(), var0.getZ());
   }

   public static AABB a(Entity var0, double var1, double var3) {
      Vec3 var5 = b(var0, var1);
      return var0.getBoundingBox().move(var5).inflate(var3);
   }

   public static Vec3 b(Entity var0, double var1) {
      if (!(var1 <= 0.0) && f_a.level != null) {
         var1 = Math.min(var1, 60.0);
         int var3 = (int)Math.ceil(var1);
         Vec3[] var4 = a(var0, var3, 1.0, 1.0);
         int var5 = (int)Math.floor(var1);
         double var6 = var1 - var5;
         return var5 < var3 && !(var6 < 1.0E-6) ? var4[var5].lerp(var4[var5 + 1], var6) : var4[Math.min(var5, var3)];
      } else {
         return Vec3.ZERO;
      }
   }

   public static Vec3[] a(Entity var0, int var1, double var2, double var4) {
      var1 = Math.max(0, Math.min(var1, 120));
      Vec3[] var6 = new Vec3[var1 + 1];
      var6[0] = Vec3.ZERO;
      if (f_a.level == null) {
         Arrays.fill(var6, Vec3.ZERO);
         return var6;
      }

      TargetUtil.I_a var7 = d(var0);
      double var8 = var7.f_e * var2;
      double var10 = var7.f_f;
      double var12 = var7.f_g * var2;
      double var14 = var7.f_j * var4;
      double var16 = var7.f_k * var4;
      double var18 = Math.max(0.42, Math.sqrt(var8 * var8 + var12 * var12) * 1.1);
      boolean var20 = !var0.isNoGravity()
         && !var0.isInWater()
         && !var0.isInLava()
         && !(var0 instanceof LivingEntity var21 && (var21.onClimbable() || var21.isFallFlying()));
      double var37 = var20 ? var0.getGravity() : 0.0;
      boolean var23 = var0.onGround() && Math.abs(var10) < 0.05;
      if (var23) {
         var10 = 0.0;
      }

      AABB var24 = var0.getBoundingBox();
      double var25 = 0.0;
      double var27 = 0.0;
      double var29 = 0.0;

      for (int var31 = 1; var31 <= var1; var31++) {
         var8 += var14;
         var12 += var16;
         var14 *= 0.7;
         var16 *= 0.7;
         double var32 = Math.sqrt(var8 * var8 + var12 * var12);
         if (var32 > var18) {
            var8 *= var18 / var32;
            var12 *= var18 / var32;
         }

         double var34 = 0.0;
         if (!var20) {
            var34 = var10;
         } else if (!var23) {
            var34 = var10;
            var10 = (var10 - var37) * 0.98;
         }

         if (var34 < 0.0) {
            if (!f_a.level.noCollision(var0, var24.move(var25 + var8, var27 + var34, var29 + var12))) {
               var34 = 0.0;
               var10 = 0.0;
               var23 = true;
            }
         } else if (var23 && var37 > 0.0 && f_a.level.noCollision(var0, var24.move(var25 + var8, var27 - 0.05, var29 + var12))) {
            var23 = false;
         }

         var25 += var8;
         var27 += var34;
         var29 += var12;
         var6[var31] = new Vec3(var25, var27, var29);
      }

      return var6;
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_c);
   }

   private static final class I_a {
      Entity f_a;
      double f_b;
      double f_c;
      double f_d;
      double f_e;
      double f_f;
      double f_g;
      double f_h;
      double f_i;
      double f_j;
      double f_k;
      int f_l;
      long f_m;
      long f_n = -1L;
   }
}
