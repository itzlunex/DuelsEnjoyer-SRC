package com.duelsenjoyer.client.g;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class C_ap {
   private static final Minecraft f_b = Minecraft.getInstance();
   private static final C_ap f_c = new C_ap();
   private static final Object f_d = new Object();
   private static final C_ag.I_f f_e = C_ag.I_f.f_a.a(true);
   private long f_f;
   private Entity f_g;
   private double f_h;
   private long f_i;
   private long f_j;
   private boolean f_k;
   private Vec3 f_l;
   static double f_a;
   private boolean f_m;
   private double f_n;
   private double f_o;
   private double f_p;
   private boolean f_q;

   private C_ap() {
   }

   public static void a() {
   }

   public static C_ap.I_a a(double var0, double var2, boolean var4, boolean var5) {
      LocalPlayer var6 = f_b.player;
      if (var6 != null && f_b.level != null && !var6.isSpectator()) {
         var0 = Math.min(var0, var6.entityInteractionRange());
         Vec3 var7 = var6.getEyePosition();
         Vec3 var8 = C_ag.d(var6.getYRot(), var6.getXRot());
         Vec3 var9 = var7.add(var8.scale(var0));
         C_ap.I_a var10 = null;
         double var11 = 1.7976931348623157E308;

         for (Entity var14 : f_b.level.getEntities(var6, new AABB(var7, var7).inflate(var0 + 1.0))) {
            if (com.duelsenjoyer.client.d.a.C_ak.a(var14, C_o.I_a.TRIGGER, var4, var5, var5, true)) {
               AABB var15 = var14.getBoundingBox();
               if (!(var15.distanceToSqr(var7) > var0 * var0)) {
                  Vec3 var16 = var15.contains(var7) ? var7 : (Vec3)var15.clip(var7, var9).orElse(null);
                  double var17;
                  C_ap.I_a var19;
                  if (var16 != null) {
                     var17 = var16.distanceTo(var7);
                     var19 = new C_ap.I_a(var14, var16, true);
                  } else {
                     boolean var20 = com.duelsenjoyer.client.d.a.C_u.c(var14).clip(var7, var7.add(var8.scale(var0 + 1.0))).isPresent();
                     double var21 = b(var8, a(var15, var7, var8).subtract(var7));
                     if (!var20 && (var21 > var2 || a(var7, var15.getCenter())) || a(var15, var7, var0) == null) {
                        continue;
                     }

                     var17 = 100.0 + (var20 ? 0.0 : var21);
                     var19 = new C_ap.I_a(var14, b(var15, var7, var0), false);
                  }

                  if (var17 < var11) {
                     var11 = var17;
                     var10 = var19;
                  }
               }
            }
         }

         return var10;
      } else {
         return null;
      }
   }

   public static void a(Entity var0, double var1) {
      f_c.f_g = var0;
      f_c.f_h = var1;
      f_c.f_i = f_c.f_f;
      f_c.f_j = f_c.f_f + 3L;
      f_c.f_k = a(var0);
      C_ag.a(f_d, var3 -> {
         Vec3 var4 = a(var0.getBoundingBox(), var3, var1);
         return var4 == null ? null : C_ak.a(var3, var4);
      }, 70, f_e, 3);
   }

   public static boolean a(Entity var0) {
      LocalPlayer var1 = f_b.player;
      if (var1 != null && f_b.level != null && !(com.duelsenjoyer.client.d.a.C_ao.a() <= 0.0)) {
         Vec3 var2 = var1.getEyePosition();
         AABB var3 = var0.getBoundingBox();
         return !var3.contains(var2) && !a(var2, C_ag.a(var3, var2));
      } else {
         return false;
      }
   }

   public static boolean b(Entity var0, double var1) {
      Vec3 var3 = f_c.f_l != null ? f_c.f_l : f_b.player.getEyePosition();
      AABB var4 = var0.getBoundingBox();
      if (var4.contains(var3)) {
         return true;
      }

      Vec3 var5 = C_ag.d(C_ag.f_g, C_ag.f_h);
      Vec3 var6 = (Vec3)var4.deflate(0.02).clip(var3, var3.add(var5.scale(var1))).orElse(null);
      return var6 != null && var6.distanceToSqr(var3) <= (var1 - 0.03) * (var1 - 0.03);
   }

   @com.duelsenjoyer.client.a.C_e(a = 50)
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      this.f_f++;
      if (this.f_m) {
         c();
      }

      LocalPlayer var2 = f_b.player;
      if (var2 != null && f_b.gameMode != null && f_b.level != null) {
         Entity var3 = this.f_g;
         if (var3 != null) {
            if (this.f_f <= this.f_j && var3.isAlive() && !var3.isRemoved() && f_b.gui.screen() == null) {
               if (this.f_f > this.f_i && (!this.f_k || !C_ap.I_b.a()) && b(var3, this.f_h)) {
                  this.f_g = null;
                  this.f_k = false;
                  a(var2, var3);
                  C_ag.a(f_d);
               }
            } else {
               this.f_g = null;
               this.f_k = false;
               C_ag.a(f_d);
            }
         }
      } else {
         this.f_g = null;
      }
   }

   @com.duelsenjoyer.client.a.C_e(a = 50)
   private void a(com.duelsenjoyer.client.a.C_o.I_c var1) {
      LocalPlayer var2 = f_b.player;
      Entity var3 = this.f_g;
      if (var2 != null && var3 != null && f_b.gameMode != null && this.f_k && C_ap.I_b.a() && this.f_l != null) {
         if (this.f_f <= this.f_j && var3.isAlive() && !var3.isRemoved() && f_b.gui.screen() == null && b(var3, this.f_h)) {
            this.f_g = null;
            this.f_k = false;
            a(var2, var3);
            C_ag.a(f_d);
         }
      }
   }

   public static void b() {
      C_ap var0 = f_c;
      var0.f_l = null;
      f_a = 0.0;
      LocalPlayer var1 = f_b.player;
      Entity var2 = var0.f_g;
      if (var1 != null && f_b.level != null && var2 != null && var0.f_k && var0.f_f <= var0.f_j && !var1.isPassenger() && !var0.f_m) {
         double var3 = com.duelsenjoyer.client.d.a.C_ao.a();
         if (!(var3 <= 0.0)) {
            Vec3 var5 = var2.getBoundingBox().getCenter().subtract(var1.position());
            double var6 = Math.sqrt(var5.x * var5.x + var5.z * var5.z);
            if (!(var6 < 1.0E-4)) {
               Vec3 var8 = new Vec3(var5.x, 0.0, var5.z).scale(Math.min(var3, var6) / var6);
               if (!com.duelsenjoyer.client.d.a.C_ao.c()) {
                  for (int var9 = 0; var9 < 6 && !f_b.level.noCollision(var1, var1.getBoundingBox().move(var8)); var9++) {
                     var8 = var8.scale(0.5);
                  }

                  if (var8.lengthSqr() < 1.0E-4 || !f_b.level.noCollision(var1, var1.getBoundingBox().move(var8))) {
                     return;
                  }
               }

               var0.f_n = var1.getX();
               var0.f_o = var1.getY();
               var0.f_p = var1.getZ();
               var0.f_q = var1.onGround();
               var1.setPosRaw(var0.f_n + var8.x, var0.f_o, var0.f_p + var8.z);
               if (com.duelsenjoyer.client.d.a.C_ao.d()) {
                  var1.setOnGround(false);
               }

               var0.f_m = true;
               var0.f_l = var1.getEyePosition();
               f_a = var8.length();
            }
         }
      }
   }

   public static void c() {
      C_ap var0 = f_c;
      LocalPlayer var1 = f_b.player;
      if (var0.f_m) {
         var0.f_m = false;
         if (var1 != null) {
            var1.setPosRaw(var0.f_n, var0.f_o, var0.f_p);
            var1.setOnGround(var0.f_q);
         }
      }
   }

   private static void a(LocalPlayer var0, Entity var1) {
      C_ag.a(70);
      Runnable var2 = () -> {
         com.duelsenjoyer.client.d.a.C_ak.a(true);
         C_ao.f_a = true;

         try {
            com.duelsenjoyer.client.d.a.C_ak.b(var0, var1);
         } finally {
            C_ao.f_a = false;
            com.duelsenjoyer.client.d.a.C_ak.a(false);
         }
      };
      int var3 = a(var0);
      if (var3 < 0) {
         var2.run();
      } else {
         C_v.a(var3, var2);
      }
   }

   public static int a(LocalPlayer var0) {
      if (!C_ak.a(var0.getMainHandItem())) {
         return -1;
      }

      int var1 = C_ak.a(var0);
      int var2 = com.duelsenjoyer.client.d.a.C_ak.d();
      return var1 < 0 || var2 >= 0 && !C_ak.b(var0) ? var2 : var1;
   }

   static Vec3 a(AABB var0, Vec3 var1, double var2) {
      if (com.duelsenjoyer.client.d.a.C_ao.e()) {
         AABB var14 = var0.deflate(Math.min(0.02, var0.getXsize() * 0.1), Math.min(0.02, var0.getYsize() * 0.1), Math.min(0.02, var0.getZsize() * 0.1));
         if (var14.contains(var1)) {
            return var14.getCenter();
         }

         Vec3 var15 = C_ag.a(var14, var1);
         return var15.distanceToSqr(var1) <= (var2 - 0.03) * (var2 - 0.03) ? var15 : null;
      } else {
         AABB var4 = var0.deflate(Math.min(0.1, var0.getXsize() * 0.2), Math.min(0.1, var0.getYsize() * 0.2), Math.min(0.1, var0.getZsize() * 0.2));
         Vec3 var5 = var4.getCenter();
         if (var4.contains(var1)) {
            return var5;
         }

         double var6 = (var2 - 0.03) * (var2 - 0.03);
         Vec3 var8 = new Vec3(var5.x, Math.min(Math.max(var1.y, var4.minY), var4.maxY), var5.z);
         Vec3 var9 = C_ag.a(var4, var1);

         for (Vec3 var13 : new Vec3[]{var5, var8, var9.add(var8.subtract(var9).scale(0.5)), var9}) {
            if (var13.distanceToSqr(var1) <= var6) {
               return var13;
            }
         }

         return null;
      }
   }

   public static Vec3 b(AABB var0, Vec3 var1, double var2) {
      AABB var4 = var0.deflate(Math.min(0.1, var0.getXsize() * 0.2), Math.min(0.1, var0.getYsize() * 0.2), Math.min(0.1, var0.getZsize() * 0.2));
      Vec3 var5 = var4.contains(var1) ? var4.getCenter() : C_ag.a(var4, var1);
      if (a(var1, var5)) {
         return var5;
      }

      for (int var6 = 0; var6 < 12; var6++) {
         Vec3 var7 = new Vec3(
            (var6 & 1) == 0 ? var4.minX : var4.maxX,
            var6 < 4 ? var4.maxY : (var6 < 8 ? (var4.minY + var4.maxY) * 0.5 : var4.minY),
            (var6 & 2) == 0 ? var4.minZ : var4.maxZ
         );
         if (var7.distanceToSqr(var1) <= var2 * var2 && a(var1, var7)) {
            return var7;
         }
      }

      return var5;
   }

   public static boolean a(Vec3 var0, Vec3 var1) {
      return f_b.level.clip(new ClipContext(var0, var1, Block.OUTLINE, Fluid.NONE, f_b.player)).getType() == Type.MISS;
   }

   private static Vec3 a(AABB var0, Vec3 var1, Vec3 var2) {
      Vec3 var3 = var0.getCenter();

      for (int var4 = 0; var4 < 2; var4++) {
         var3 = C_ag.a(var0, var1.add(var2.scale(Math.max(0.0, var3.subtract(var1).dot(var2)))));
      }

      return var3;
   }

   private static double b(Vec3 var0, Vec3 var1) {
      double var2 = var1.length();
      return var2 < 1.0E-6 ? 0.0 : Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, var0.dot(var1) / var2))));
   }

   static {
      com.duelsenjoyer.client.a.C_d.a(f_c);
   }

   public record I_a(Entity a, Vec3 b, boolean c) {
      public EntityHitResult m_a() {
         return new EntityHitResult(this.a, this.b);
      }

      public Entity m_b() {
         return this.a;
      }

      public Vec3 m_c() {
         return this.b;
      }

      public boolean d() {
         return this.c;
      }
   }

   private static final class I_b {
      static boolean a() {
         return com.duelsenjoyer.client.d.a.C_ao.b();
      }
   }
}
