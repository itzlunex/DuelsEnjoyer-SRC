package com.duelsenjoyer.client.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PlayerMotionUtil {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static final Map<Integer, PlayerMotionUtil.I_a> f_b = new HashMap<>();
   private static final int f_c = 48;
   private static final long f_d = 10L;
   private static final double f_e = 8.0;
   private static long f_f;
   private static int f_g;
   private static long f_h = -1000L;
   private static final Object f_i = new Object() {
      @com.duelsenjoyer.client.event.EventHandler(priority = 100000)
      private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
         PlayerMotionUtil.f_f++;
         PlayerMotionUtil.d();
      }

      @com.duelsenjoyer.client.event.EventHandler(priority = 100000)
      private void a(com.duelsenjoyer.client.event.RenderPassEvent var1) {
         PlayerMotionUtil.d();
      }
   };
   private static final MathUtil f_j = new MathUtil();
   private static final double[] f_k = new double[9];
   private static final double[] f_l = new double[9];
   private static final double[] f_m = new double[9];

   private PlayerMotionUtil() {
   }

   public static void a() {
      f_h = f_f;
   }

   private static void d() {
      if (f_a.level != null && f_a.player != null && f_f - f_h <= 100L) {
         long var0 = System.nanoTime();

         for (Player var3 : f_a.level.players()) {
            if (var3 != f_a.player && !var3.isRemoved() && !(var3.distanceToSqr(f_a.player) > 9216.0)) {
               PlayerMotionUtil.I_a var4 = f_b.get(var3.getId());
               if (var4 == null || var4.f_a != var3) {
                  var4 = new PlayerMotionUtil.I_a();
                  var4.f_a = var3;
                  f_b.put(var3.getId(), var4);
               }

               var4.f_c = f_f;
               InterpolationHandler var5 = var3.getInterpolation();
               Vec3 var6 = EntityUtil.a((Entity)var3);
               boolean var7 = var3.isAutoSpinAttack();
               byte var8;
               if (var3.isFallFlying() || var3.isPassenger() || var3.onClimbable() || var3.hasEffect(MobEffects.LEVITATION)) {
                  var8 = 3;
               } else if (var3.isInWater()) {
                  var8 = 1;
               } else if (var3.onGround()) {
                  var8 = 2;
               } else {
                  var8 = 0;
               }

               double var9 = !var4.f_n && !var3.hasEffect(MobEffects.SLOW_FALLING) ? 0.08 : 0.01;
               boolean var11 = var5 != null && var5.hasActiveInterpolation();
               double var12 = Math.toRadians(var11 ? EntityUtil.b(var3) : var3.getYRot());
               double var14 = Math.toRadians(var11 ? EntityUtil.c(var3) : var3.getXRot());
               double var16 = -Math.sin(var12) * Math.cos(var14);
               double var18 = -Math.sin(var14);
               double var20 = Math.cos(var12) * Math.cos(var14);
               double var22 = var7 && !var4.f_b.f_o ? a(var3) : var4.f_b.f_t;
               MathUtil var24 = var4.f_b;
               if (a(var3.getMainHandItem()) > 0 || a(var3.getOffhandItem()) > 0) {
                  var4.f_p = f_f;
               }

               var24.f_s = f_f - var4.f_p <= 10L;
               boolean var25 = var24.f_f;
               double var26 = var24.f_g;
               double var28 = var24.f_h;
               double var30 = var24.f_i;
               double var32 = var24.f_k;
               double var34 = var24.f_l;
               double var36 = var24.f_m;
               long var38 = var24.f_j;
               int var40 = var24.f_w;
               var24.a(var0, var6.x, var6.y, var6.z, var7, var8, var9, var16, var18, var20, var22);
               if (var24.f_w != var40 && (var7 || var24.f_p)) {
                  f_g++;
               }

               if (var25 && var24.f_j != var38 && var24.f_j == var0 && (var6.x != var26 || var6.y != var28 || var6.z != var30)) {
                  a(var4, var0, var6, var8, var26, var28, var30, var32, var34, var36, var38, var9);
               }
            }
         }

         if (!f_b.isEmpty()) {
            f_b.values().removeIf(var0x -> f_f - var0x.f_c > 40L || var0x.f_a.isRemoved());
         }
      } else {
         if (!f_b.isEmpty()) {
            f_b.clear();
         }
      }
   }

   private static void a(
      PlayerMotionUtil.I_a var0, long var1, Vec3 var3, int var4, double var5, double var7, double var9, double var11, double var13, double var15, long var17, double var19
   ) {
      double var21 = (var1 - var17) / 5.0E7;
      int var23 = var21 < 1.4 ? 1 : (var21 <= 2.8 ? 2 : (int)Math.min(20L, Math.round(var21)));
      double var24 = var5;
      double var26 = var7;
      double var28 = var9;
      double var30 = var11;
      double var32 = var13;
      double var34 = var15;

      for (int var36 = 0; var36 < var23; var36++) {
         if (var4 == 0) {
            var30 *= 0.91;
            var32 = (var32 - var19) * 0.98;
            var34 *= 0.91;
         }

         var24 += var30;
         var26 += var32;
         var28 += var34;
      }

      double var52 = Math.sqrt((var24 - var3.x) * (var24 - var3.x) + (var26 - var3.y) * (var26 - var3.y) + (var28 - var3.z) * (var28 - var3.z));
      var0.f_o = var52 < 0.3 + 0.05 * var23 ? Math.min(var0.f_o + 1, 100) : 0;
      if (var4 != 0) {
         var0.f_l = 0;
      } else {
         double var38 = var1 / 5.0E7;
         if (var0.f_l == 3) {
            var0.f_j[0] = var0.f_j[1];
            var0.f_k[0] = var0.f_k[1];
            var0.f_j[1] = var0.f_j[2];
            var0.f_k[1] = var0.f_k[2];
            var0.f_l = 2;
         }

         var0.f_j[var0.f_l] = var38;
         var0.f_k[var0.f_l] = var3.y;
         var0.f_l++;
         if (var0.f_l >= 3) {
            double var40 = Math.max(1.0, Math.round(var0.f_j[1] - var0.f_j[0]));
            double var42 = Math.max(1.0, Math.round(var0.f_j[2] - var0.f_j[1]));
            double var44 = (var0.f_k[1] - var0.f_k[0]) / var40;
            double var46 = (var0.f_k[2] - var0.f_k[1]) / var42;
            double var48 = (var46 - var44) / (0.5 * (var40 + var42));
            if (Math.abs(var48) > 0.25) {
               var0.f_j[0] = var0.f_j[2];
               var0.f_k[0] = var0.f_k[2];
               var0.f_l = 1;
            } else {
               double var50 = -(var48 + 0.01 * (var44 + var46)) / 0.98;
               if (var50 < 0.035) {
                  var0.f_n = true;
               } else if (var50 > 0.06) {
                  var0.f_n = false;
               }
            }
         }
      }
   }

   public static boolean a(Entity var0) {
      if (var0 instanceof LivingEntity var1 && var1.hasEffect(MobEffects.SLOW_FALLING)) {
         return true;
      } else {
         PlayerMotionUtil.I_a var2 = f(var0);
         return var2 != null && var2.f_n;
      }
   }

   public static int b(Entity var0) {
      PlayerMotionUtil.I_a var1 = f(var0);
      return var1 == null ? 0 : var1.f_o;
   }

   public static double a(LivingEntity var0, int var1, double[] var2, double[] var3, double[] var4) {
      PlayerMotionUtil.I_a var5 = f(var0);
      if (var5 != null && f_a.level != null) {
         var1 = Math.min(var1, Math.min(var2.length, Math.min(var3.length, var4.length)) - 1);
         EntityDimensions var6 = var0.getDimensions(var0.getPose());
         MathUtil.I_a var7 = (var2x, var4x, var6x, var8) -> {
            Vec3 var9x = Entity.collideBoundingBox(var0, new Vec3(var8[0], var8[1], var8[2]), var6.makeBoundingBox(var2x, var4x, var6x), f_a.level, List.of());
            var8[0] = var9x.x;
            var8[1] = var9x.y;
            var8[2] = var9x.z;
         };

         try {
            var5.f_b.a(var1, var7, var2, var3, var4);
         } catch (Throwable var9) {
            var5.f_b.a(var1, null, var2, var3, var4);
         }

         return var5.f_b.a(System.nanoTime());
      } else {
         return -1.0;
      }
   }

   public static double b() {
      return e();
   }

   private static double a(Player var0) {
      int var1 = Math.max(a(var0.getMainHandItem()), a(var0.getOffhandItem()));
      return var1 <= 0 ? 3.0 : 1.5 + 0.75 * (Math.min(var1, 5) - 1);
   }

   private static int a(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.is(Items.TRIDENT)) {
         ItemEnchantments var1 = (ItemEnchantments)var0.get(DataComponents.ENCHANTMENTS);
         if (var1 != null && !var1.isEmpty()) {
            for (Holder<net.minecraft.world.item.enchantment.Enchantment> var3 : var1.keySet()) {
               String var4 = var3.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("");
               if (var4.equals("riptide")) {
                  return var1.getLevel(var3);
               }
            }

            return 0;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private static PlayerMotionUtil.I_a f(Entity var0) {
      PlayerMotionUtil.I_a var1 = f_b.get(var0.getId());
      return var1 != null && var1.f_a == var0 && var1.f_b.f_f ? var1 : null;
   }

   public static boolean c(Entity var0) {
      if (var0 instanceof LivingEntity var1 && var1.isAutoSpinAttack()) {
         return true;
      } else {
         PlayerMotionUtil.I_a var2 = f(var0);
         return var2 != null && var2.f_b.f_p ? var2.f_b.a() > 0.8 || System.nanoTime() - var2.f_b.f_r < 4.0E8 : false;
      }
   }

   public static boolean d(Entity var0) {
      if (var0 instanceof LivingEntity var1 && var1.isAutoSpinAttack()) {
         return true;
      } else {
         PlayerMotionUtil.I_a var2 = f(var0);
         return var2 != null && var2.f_b.f_p && var2.f_b.a() > 0.8;
      }
   }

   public static int c() {
      return f_g;
   }

   public static double a(Player var0, Vec3 var1, int var2) {
      if (var0.isUsingItem() && !var0.isAutoSpinAttack() && f_a.level != null) {
         ItemStack var3 = var0.getUseItem();
         int var4 = a(var3.isEmpty() ? var0.getItemInHand(var0.getUsedItemHand()) : var3);
         PlayerMotionUtil.I_a var5 = f(var0);
         if (var4 > 0 && var5 != null) {
            MathUtil var6 = var5.f_b;
            InterpolationHandler var7 = var0.getInterpolation();
            boolean var8 = var7 != null && var7.hasActiveInterpolation();
            double var9 = Math.toRadians(var8 ? EntityUtil.b(var0) : var0.getYRot());
            double var11 = Math.toRadians(var8 ? EntityUtil.c(var0) : var0.getXRot());
            double var13 = 1.5 + 0.75 * (Math.min(var4, 5) - 1);
            MathUtil var15 = f_j;
            var15.f_f = true;
            var15.f_g = var6.f_g;
            var15.f_h = var6.f_h;
            var15.f_i = var6.f_i;
            var15.f_k = -Math.sin(var9) * Math.cos(var11) * var13;
            var15.f_l = -Math.sin(var11) * var13;
            var15.f_m = Math.cos(var9) * Math.cos(var11) * var13;
            var15.f_n = true;
            var15.f_o = true;
            var15.f_p = true;
            var15.f_t = var13;
            var15.f_u = var6.f_u;
            var15.f_v = var6.f_v;
            int var16 = Math.max(1, Math.min(8, var2));
            EntityDimensions var17 = var0.getDimensions(Pose.SPIN_ATTACK);
            MathUtil.I_a var18 = (var2x, var4x, var6x, var8x) -> {
               Vec3 var9x = Entity.collideBoundingBox(
                  var0, new Vec3(var8x[0], var8x[1], var8x[2]), var17.makeBoundingBox(var2x, var4x, var6x), f_a.level, List.of()
               );
               var8x[0] = var9x.x;
               var8x[1] = var9x.y;
               var8x[2] = var9x.z;
            };

            try {
               var15.a(var16, var18, f_k, f_l, f_m);
            } catch (Throwable var20) {
               var15.a(var16, null, f_k, f_l, f_m);
            }

            return MathUtil.a(f_k, f_l, f_m, var16, 1.0, var16, var1.x, var1.y, var1.z, var17.width() * 0.5, var17.height())[0];
         } else {
            return -1.0;
         }
      } else {
         return -1.0;
      }
   }

   public static double e(Entity var0) {
      PlayerMotionUtil.I_a var1 = f(var0);
      return var1 == null ? 0.0 : var1.f_b.a();
   }

   private static double e() {
      if (f_a.getConnection() != null && f_a.player != null) {
         PlayerInfo var0 = f_a.getConnection().getPlayerInfo(f_a.player.getUUID());
         return var0 == null ? 0.0 : Math.max(0, var0.getLatency());
      } else {
         return 0.0;
      }
   }

   public static PlayerMotionUtil.I_b a(LivingEntity var0, Vec3 var1, double var2, double var4) {
      PlayerMotionUtil.I_a var6 = f(var0);
      if (var6 != null && f_a.level != null) {
         MathUtil var7 = var6.f_b;
         double var8 = var7.a(System.nanoTime()) + (e() + Math.max(0.0, var2)) / 50.0 + 0.5;
         int var10 = Math.min(48, (int)Math.ceil(var8 + var4) + 1);
         EntityDimensions var11 = var0.getDimensions(Pose.SPIN_ATTACK);
         if (var6.f_g != var7.f_w || var6.f_h != f_f || var6.f_i < var10) {
            MathUtil.I_a var12 = (var2x, var4x, var6x, var8x) -> {
               Vec3 var9 = Entity.collideBoundingBox(
                  var0, new Vec3(var8x[0], var8x[1], var8x[2]), var11.makeBoundingBox(var2x, var4x, var6x), f_a.level, List.of()
               );
               var8x[0] = var9.x;
               var8x[1] = var9.y;
               var8x[2] = var9.z;
            };

            try {
               var7.a(var10, var12, var6.f_d, var6.f_e, var6.f_f);
            } catch (Throwable var30) {
               var7.a(var10, null, var6.f_d, var6.f_e, var6.f_f);
            }

            var6.f_g = var7.f_w;
            var6.f_h = f_f;
            var6.f_i = var10;
         }

         double var31 = var11.width() * 0.5;
         double var14 = var11.height();
         double var16 = var7.f_o ? var8 - var4 : 0.0;
         double[] var18 = MathUtil.a(var6.f_d, var6.f_e, var6.f_f, var10, var16, var8 + var4, var1.x, var1.y, var1.z, var31, var14);
         double var19 = var18[1];
         int var21 = Math.min(var10 - 1, (int)Math.floor(var19));
         double var22 = var19 - var21;
         double var24 = var6.f_d[var21] + (var6.f_d[var21 + 1] - var6.f_d[var21]) * var22;
         double var26 = var6.f_e[var21] + (var6.f_e[var21 + 1] - var6.f_e[var21]) * var22;
         double var28 = var6.f_f[var21] + (var6.f_f[var21 + 1] - var6.f_f[var21]) * var22;
         return new PlayerMotionUtil.I_b(var11.makeBoundingBox(var24, var26, var28), var18[0], var8);
      } else {
         return null;
      }
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_i);
   }

   private static final class I_a {
      Player f_a;
      final MathUtil f_b = new MathUtil();
      long f_c;
      final double[] f_d = new double[49];
      final double[] f_e = new double[49];
      final double[] f_f = new double[49];
      int f_g = -1;
      long f_h = -1L;
      int f_i;
      final double[] f_j = new double[3];
      final double[] f_k = new double[3];
      int f_l;
      long f_m = -9223372036854775808L;
      boolean f_n;
      int f_o;
      long f_p = -1000L;
   }

   public static final class I_b {
      public final AABB f_a;
      public final double f_b;
      public final double f_c;

      I_b(AABB var1, double var2, double var4) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var4;
      }
   }
}
