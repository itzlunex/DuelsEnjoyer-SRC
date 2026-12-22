package com.duelsenjoyer.client.util;

import com.duelsenjoyer.client.mixin.ClientPlayerEntityAccessor;
import com.duelsenjoyer.client.mixin.InputAccessor;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.slf4j.LoggerFactory;

public final class RotationUtil {
   private static final Minecraft f_i = Minecraft.getInstance();
   public static final int f_a = 0;
   public static final int f_b = 10;
   public static final int f_c = 50;
   public static final int f_d = 70;
   public static final int f_e = 90;
   public static final int f_f = 100;
   public static float f_g;
   public static float f_h;
   private static final Map<Object, RotationUtil.I_e> f_j = new IdentityHashMap<>();
   private static final Object f_k = new Object();
   private static long f_l;
   private static long f_m;
   private static LocalPlayer f_n;
   private static boolean f_o;
   private static boolean f_p;
   private static float f_q;
   private static float f_r;
   private static RotationUtil.I_f f_s = RotationUtil.I_f.f_a;
   private static Object f_t;
   private static RotationUtil.I_e f_u;
   private static boolean f_v;
   private static float f_w;
   private static float f_x;
   private static boolean f_y;
   private static float f_z;
   private static float f_A;
   private static boolean f_B;
   private static boolean f_C;
   private static final List<RotationUtil.I_e> f_D = new ArrayList<>();
   private static final Object f_E = new Object();
   private static boolean f_F;
   private static float f_G;
   private static float f_H;
   private static boolean f_I;
   private static boolean f_J;
   private static float f_K;
   private static float f_L;
   private static float f_M;
   private static float f_N;
   private static float f_O;
   private static float f_P;
   private static boolean f_Q;
   private static double f_R;
   private static double f_S;
   private static final RotationUtil.I_d f_T = new RotationUtil.I_d();
   private static double f_U;
   private static double f_V;
   private static double f_W;
   private static Vec3 f_X = Vec3.ZERO;
   private static boolean f_Y;
   private static Vec3 f_Z = Vec3.ZERO;
   private static double f_aa;
   private static double f_ab;
   private static boolean f_ac;
   private static double f_ad = 0.0 / 0.0;
   private static double f_ae;
   private static double f_af;
   private static double f_ag;
   private static double f_ah;
   private static double f_ai;
   private static float f_aj;
   private static Vec3 f_ak = Vec3.ZERO;
   private static final List<RotationUtil.I_e> f_al = new ArrayList<>();
   private static final Object f_am = new Object();
   private static boolean f_an;
   private static Object f_ao;
   private static double f_ap;
   private static double f_aq;
   private static double f_ar;
   private static double f_as;
   private static double f_at;
   private static double f_au;
   private static double f_av;
   private static double f_aw;
   private static double f_ax;
   private static double f_ay;
   private static double f_az;
   private static double f_aA;
   private static double f_aB = 1.0;
   private static int f_aC;
   private static final Map<Object, Long> f_aD = new IdentityHashMap<>();
   private static final Map<Object, Long> f_aE = new IdentityHashMap<>();
   private static boolean f_aF;
   private static boolean f_aG;
   private static float f_aH;
   private static float f_aI;
   private static float f_aJ;
   private static float f_aK;
   private static float f_aL;
   private static float f_aM;
   private static boolean f_aN;

   private RotationUtil() {
   }

   public static void a() {
   }

   public static RotationUtil.I_a a(Vec3 var0) {
      return var1 -> a(var1, var0);
   }

   public static RotationUtil.I_a a(Entity var0, RotationUtil.I_b var1, float var2, double var3) {
      AABB var5 = b(var0, var2, var3);
      return var5x -> a(var5x, a(var5, var0, var1, var5x, var3));
   }

   private static float[] a(RotationUtil.I_a var0, Vec3 var1) {
      float[] var2;
      try {
         var2 = var0.angles(var1);
      } catch (Throwable var4) {
         return null;
      }

      return var2 != null && var2.length >= 2 && Float.isFinite(var2[0]) && Float.isFinite(var2[1]) ? var2 : null;
   }

   public static Vec3 b() {
      LocalPlayer var0 = f_i.player;
      if (var0 == null) {
         return Vec3.ZERO;
      }

      Vec3 var1 = var0.getDeltaMovement();
      if (var0.getX() == f_ad && var0.getY() == f_ae && var0.getZ() == f_af && var1.x == f_ag && var1.y == f_ah && var1.z == f_ai && a(var0) == f_aj) {
         return f_ak;
      }

      Vec3 var2;
      if (var0.isPassenger()) {
         Entity var3 = var0.getVehicle();
         var2 = var3 == null ? Vec3.ZERO : var3.getDeltaMovement();
      } else {
         double var14 = var1.x;
         double var5 = var1.y;
         double var7 = var1.z;
         ClientInput var9 = var0.input;
         boolean var10 = var9 != null && var9.getMoveVector().lengthSquared() > 1.0E-4F;
         if (var10 && f_aa > 1.0E-4 && !var0.isFallFlying()) {
            double var11 = Math.toRadians(a(var0) + f_ab);
            var14 += Math.cos(var11) * f_aa;
            var7 += Math.sin(var11) * f_aa;
         }

         if (var0.onGround()) {
            boolean var15 = var9 != null && var9.keyPresses.jump() && !var0.isInWater() && !var0.isInLava();
            var5 = var15 ? 0.42 + var0.getJumpBoostPower() : 0.0;
         }

         var2 = new Vec3(var14, var5, var7);

         try {
            var2 = Entity.collideBoundingBox(var0, var2, var0.getBoundingBox(), var0.level(), List.of());
         } catch (Throwable var13) {
         }
      }

      f_ad = var0.getX();
      f_ae = var0.getY();
      f_af = var0.getZ();
      f_ag = var1.x;
      f_ah = var1.y;
      f_ai = var1.z;
      f_aj = a(var0);
      f_ak = var2;
      return var2;
   }

   private static float a(LocalPlayer var0) {
      return f_aG ? f_aH : var0.getYRot();
   }

   public static Vec3 c() {
      LocalPlayer var0 = f_i.player;
      if (var0 == null) {
         return Vec3.ZERO;
      } else {
         return f_ac ? var0.getEyePosition() : var0.getEyePosition().add(b());
      }
   }

   public static Vec3 d() {
      return f_ac ? f_Z : b();
   }

   private static void b(LocalPlayer var0) {
      f_U = var0.getX();
      f_V = var0.getY();
      f_W = var0.getZ();
      f_X = var0.getDeltaMovement();
      f_Y = true;
   }

   private static void c(LocalPlayer var0) {
      if (!f_Y) {
         f_Z = Vec3.ZERO;
      } else {
         f_Y = false;
         f_Z = new Vec3(var0.getX() - f_U, var0.getY() - f_V, var0.getZ() - f_W);
         if (!var0.isPassenger() && !var0.isFallFlying() && !(f_Z.lengthSqr() > 16.0)) {
            ClientInput var1 = var0.input;
            if (var1 == null || var1.getMoveVector().lengthSquared() < 1.0E-4F) {
               f_aa = 0.0;
            } else if (!var0.horizontalCollision) {
               double var2 = f_Z.x - f_X.x;
               double var4 = f_Z.z - f_X.z;
               double var6 = Math.sqrt(var2 * var2 + var4 * var4);
               if (!(var6 > 0.35)) {
                  f_aa = var6;
                  f_ab = Math.toDegrees(Math.atan2(var4, var2)) - f_w;
               }
            }
         } else {
            f_aa = 0.0;
         }
      }
   }

   public static void a(Object var0, float var1, float var2, int var3, RotationUtil.I_f var4) {
      a(var0, var1, var2, var3, var4, 1);
   }

   public static void a(Object var0, float var1, float var2, int var3, RotationUtil.I_f var4, int var5) {
      if (var0 != null && Float.isFinite(var1) && Float.isFinite(var2)) {
         f_j.put(var0, new RotationUtil.I_e(var0, var1, var2, var3, var4, f_l + Math.max(1, var5)));
      }
   }

   public static void a(Object var0, Vec3 var1, int var2, RotationUtil.I_f var3) {
      a(var0, a(var1), var2, var3, 1);
   }

   public static void a(Object var0, RotationUtil.I_a var1, int var2, RotationUtil.I_f var3) {
      a(var0, var1, var2, var3, 1);
   }

   public static void a(Object var0, RotationUtil.I_a var1, int var2, RotationUtil.I_f var3, int var4) {
      if (var0 != null && var1 != null && f_i.player != null) {
         float[] var5 = a(var1, c());
         if (var5 != null) {
            RotationUtil.I_e var6 = new RotationUtil.I_e(var0, var5[0], var5[1], var2, var3, f_l + Math.max(1, var4));
            var6.f_h = var1;
            f_j.put(var0, var6);
         }
      }
   }

   public static void a(Object var0) {
      f_j.remove(var0);
   }

   public static boolean b(Object var0) {
      return f_o && !f_p && f_t == var0 && var0 != null;
   }

   public static boolean e() {
      return f_o;
   }

   public static boolean f() {
      return f_o || !f_j.isEmpty();
   }

   public static float g() {
      return f_o ? f_q : (f_i.player != null ? f_i.player.getYRot() : f_g);
   }

   public static float h() {
      return f_o ? f_r : (f_i.player != null ? f_i.player.getXRot() : f_h);
   }

   public static boolean a(float var0, float var1, float var2) {
      return Math.abs(Mth.wrapDegrees(f_g - var0)) <= var2 && Math.abs(f_h - var1) <= var2;
   }

   public static void a(float var0, float var1, int var2, Runnable var3) {
      a(new Object(), var0, var1, var2, RotationUtil.I_f.f_a, 0.5F, 3, var3);
   }

   public static void a(Object var0, float var1, float var2, int var3, RotationUtil.I_f var4, float var5, int var6, Runnable var7) {
      if (f_i.player != null && var7 != null) {
         var2 = Mth.clamp(var2, -90.0F, 90.0F);
         if (a(var1, var2, Math.min(var5, 0.5F)) && !f_j.containsKey(var0)) {
            a(var0, null, var1, var2, var3, var4, var7);
         } else {
            RotationUtil.I_e var8 = new RotationUtil.I_e(var0, var1, var2, var3, var4, f_l + Math.max(1, var6));
            var8.f_i = var7;
            var8.f_j = Math.max(0.01F, var5);
            var8.f_k = true;
            f_j.put(var0, var8);
         }
      }
   }

   public static void a(Vec3 var0, int var1, Runnable var2) {
      a(new Object(), a(var0), var1, RotationUtil.I_f.f_a, 0.5F, 3, var2);
   }

   public static void a(RotationUtil.I_a var0, int var1, Runnable var2) {
      a(new Object(), var0, var1, RotationUtil.I_f.f_a, 0.5F, 3, var2);
   }

   public static void a(Object var0, RotationUtil.I_a var1, int var2, RotationUtil.I_f var3, float var4, int var5, Runnable var6) {
      LocalPlayer var7 = f_i.player;
      if (var7 != null && var6 != null && var1 != null) {
         if (!f_j.containsKey(var0)) {
            float[] var8 = a(var1, var7.getEyePosition());
            if (var8 != null) {
               float var9 = Mth.clamp(var8[1], -90.0F, 90.0F);
               if (a(var8[0], var9, Math.min(var4, 0.5F))) {
                  a(var0, var1, var8[0], var9, var2, var3, var6);
                  return;
               }
            }
         }

         float[] var10 = a(var1, c());
         if (var10 != null) {
            RotationUtil.I_e var11 = new RotationUtil.I_e(var0, var10[0], var10[1], var2, var3, f_l + Math.max(1, var5));
            var11.f_h = var1;
            var11.f_i = var6;
            var11.f_j = Math.max(0.01F, var4);
            var11.f_k = true;
            f_j.put(var0, var11);
         }
      }
   }

   public static void a(float var0, float var1, Runnable var2) {
      if (f_i.player != null && var2 != null) {
         a(new Object(), null, var0, Mth.clamp(var1, -90.0F, 90.0F), 100, RotationUtil.I_f.f_a, var2);
      }
   }

   private static void a(Object var0, RotationUtil.I_a var1, float var2, float var3, int var4, RotationUtil.I_f var5, Runnable var6) {
      RotationUtil.I_e var7 = new RotationUtil.I_e(var0, var2, var3, var4, var5, f_l + 1L);
      var7.f_h = var1;
      var7.f_i = var6;
      if (f_C) {
         a(var7);
      } else {
         f_D.add(var7);
      }
   }

   public static void a(int var0) {
      if (f_C && f_i.player != null && !a(f_i.player.getYRot(), f_i.player.getXRot(), 0.01F)) {
         f_j.put(f_E, new RotationUtil.I_e(f_E, f_g, f_h, var0, RotationUtil.I_f.f_a, f_l + 1L));
      }
   }

   private static void a(RotationUtil.I_e var0) {
      Runnable var1 = var0.f_i;
      var0.f_i = null;
      if (var1 != null && f_i.player != null) {
         RotationUtil.I_e var2 = new RotationUtil.I_e(f_E, var0.f_b, var0.f_c, var0.f_d, var0.f_e, f_l + 1L);
         f_j.put(f_E, var2);
         b(var0.f_b, var0.f_c, () -> a(var1));
      }
   }

   public static float a(float var0) {
      float var1 = f_i.player == null ? var0 : f_i.player.getYRot();
      return var1 + Mth.wrapDegrees(var0 - var1);
   }

   public static void i() {
      f_C = true;
      if (f_i.player == null) {
         f_D.clear();
      } else if (!f_D.isEmpty() || !f_al.isEmpty()) {
         ArrayList<RotationUtil.I_e> var0 = new ArrayList<>(f_D);
         f_D.clear();

         for (RotationUtil.I_e var2 : f_al) {
            var2.a(f_i.player.getEyePosition());
            var0.add(var2);
         }

         f_al.clear();

         for (RotationUtil.I_e var4 : var0) {
            a(var4);
         }
      }
   }

   public static void b(float var0, float var1, Runnable var2) {
      LocalPlayer var3 = f_i.player;
      if (var3 != null) {
         float var4 = var3.getYRot();
         float var5 = var3.getXRot();
         var3.setYRot(a(var0));
         var3.setXRot(Mth.clamp(var1, -90.0F, 90.0F));

         try {
            var2.run();
         } finally {
            var3.setYRot(var4);
            var3.setXRot(var5);
         }
      }
   }

   public static void a(float var0, float var1) {
      LocalPlayer var2 = f_i.player;
      if (var2 != null && f_i.getConnection() != null) {
         var1 = Mth.clamp(var1, -90.0F, 90.0F);
         f_i.getConnection().send(new Rot(var0, var1, var2.onGround(), var2.horizontalCollision));
      }
   }

   public static void a(double var0, double var2, int var4, Runnable var5) {
      RotationUtil.I_e var6 = f_j.get(f_k);
      if (var6 == null || var6.f_f < f_l + 1L || var6.f_d <= var4) {
         RotationUtil.I_e var7 = new RotationUtil.I_e(f_k, (float)var0, (float)var2, var4, RotationUtil.I_f.f_a, f_l + 1L);
         var7.f_i = var5;
         var7.f_j = 360.0F;
         var7.f_k = false;
         f_j.put(f_k, var7);
      }
   }

   public static void a(double var0, double var2, Runnable var4) {
      a(var0, var2, 0, var4);
   }

   public static void a(double var0, double var2, int var4) {
      a(var0, var2, var4, null);
   }

   public static void a(double var0, double var2) {
      a(var0, var2, 0, null);
   }

   public static void j() {
      LocalPlayer var0 = f_i.player;
      if (var0 != null) {
         if (var0 != f_n) {
            f(var0);
         }

         if (f_aG) {
            h(var0);
            var0.yRotO = var0.getYRot();
            var0.xRotO = var0.getXRot();
         }

         f_l++;
         f_B = false;
         f_w = var0.getYRot();
         f_x = var0.getXRot();
         f_ac = false;
         b(var0);
         RotationUtil.I_e var1 = null;
         Iterator var2 = f_j.values().iterator();

         while (var2.hasNext()) {
            RotationUtil.I_e var3 = (RotationUtil.I_e)var2.next();
            if (var3.f_f < f_l) {
               if (var3.f_k && var3.f_i != null) {
                  f_al.add(var3);
               }

               var2.remove();
            } else if (var1 == null || var3.f_d > var1.f_d || var3.f_d == var1.f_d && var3.f_g > var1.f_g) {
               var1 = var3;
            }
         }

         float var5 = e(f_o ? f_q : f_w);
         float var6 = f_h;
         if (var1 != null) {
            var1.a(c());
            float[] var4 = var1.f_e.f_h ? a(var5, var6, var1.f_b, var1.f_c, var1.f_e, false, var1.f_a) : a(var5, var6, var1.f_b, var1.f_c, var1.f_e, false);
            if (!var1.f_e.f_h) {
               f_an = false;
            }

            f_q = var4[0];
            f_r = var4[1];
            f_s = var1.f_e;
            f_t = var1.f_a;
            f_u = var1;
            f_p = false;
            f_o = true;
         } else if (f_o && f_s.f_g && f_s.b()) {
            float[] var7 = f_s.f_h ? a(var5, var6, f_w, f_x, f_s, true, f_am) : a(var5, var6, f_w, f_x, f_s.d(0.0F), true);
            f_q = var7[0];
            f_r = var7[1];
            f_t = null;
            f_u = null;
            f_p = true;
            if (Math.abs(Mth.wrapDegrees(f_q - f_w)) < 0.001F && Math.abs(f_r - f_x) < 0.001F) {
               f_o = false;
            }
         } else {
            f_o = false;
         }

         if (!f_o) {
            f_an = false;
            f_p = false;
            f_t = null;
            f_u = null;
            f_q = f_w;
            f_r = f_x;
         }

         if (f_F) {
            f_F = false;
            f_q = f_G;
            f_r = f_H;
            f_s = RotationUtil.I_f.f_a;
            f_t = null;
            f_u = null;
            f_p = false;
            f_an = false;
            f_o = Math.abs(f_q - f_w) > 1.0E-4F || Math.abs(f_r - f_x) > 1.0E-4F;
            if (!f_o) {
               f_q = f_w;
               f_r = f_x;
            }
         }

         f_v = f_o && f_s.f_f && !var0.isFallFlying() && !var0.isPassenger() && Math.abs(Mth.wrapDegrees(f_q - f_w)) > 0.01F;
         boolean var8 = f_o && !var0.isFallFlying() && !var0.isPassenger() && (q() || f_aF && f_p);
         f_aF = var8;
         if (var8) {
            f_v = f_v || Math.abs(Mth.wrapDegrees(f_q - f_w)) > 0.01F;
            g(var0);
         }
      }
   }

   public static void k() {
      LocalPlayer var0 = f_i.player;
      if (var0 != null && !f_y) {
         c(var0);
         TimerUtil.b();
         f_C = false;
         f_ac = true;
         if (f_o && !f_p) {
            e(var0);
         }

         if (f_o) {
            f_z = var0.getYRot();
            f_A = var0.getXRot();
            var0.setYRot(f_q);
            var0.setXRot(f_r);
            f_y = true;
         }

         d(var0);
      }
   }

   private static void d(LocalPlayer var0) {
      ClientPlayerEntityAccessor var1 = (ClientPlayerEntityAccessor)var0;
      float var2 = var0.getYRot();
      float var3 = var0.getXRot();
      if (var2 == var1.duelsenjoyer$getLastYawClient() && var3 == var1.duelsenjoyer$getLastPitchClient() && (var2 != f_g || var3 != f_h)) {
         var1.duelsenjoyer$setLastYawClient(f_g);
         var1.duelsenjoyer$setLastPitchClient(f_h);
      }
   }

   public static void l() {
      LocalPlayer var0 = f_i.player;
      if (var0 == null) {
         f_y = false;
      } else {
         TimerUtil.c();
         f_B = true;
         f_ac = true;

         try {
            w();
         } finally {
            f_ac = false;
            if (f_y) {
               var0.setYRot(f_z);
               var0.setXRot(f_A);
               f_y = false;
            }

            i(var0);
         }
      }
   }

   private static void e(LocalPlayer var0) {
      RotationUtil.I_e var1 = f_u;
      if (var1 != null && var1.f_h != null && f_j.get(var1.f_a) == var1) {
         float var2 = var1.f_b;
         float var3 = var1.f_c;
         if (var1.a(var0.getEyePosition())) {
            boolean var4 = f_s.f_f && var0.input != null && var0.input.getMoveVector().lengthSquared() > 1.0E-6F;
            if (var4) {
               var1.f_b = var2;
            }

            float var5 = Mth.wrapDegrees(var1.f_b - var2);
            float var6 = var1.f_c - var3;
            if (!f_s.b() && f_s.f_d <= 0.0F) {
               float var10 = var4 ? 0.0F : Mth.wrapDegrees(var1.f_b - f_q);
               float var8 = var1.f_c - f_r;
               if (f_s.f_e) {
                  float var9 = o();
                  var10 = Math.round(var10 / var9) * var9;
                  var8 = Math.round(var8 / var9) * var9;
               }

               f_q += var10;
               f_r = Mth.clamp(f_r + var8, -90.0F, 90.0F);
            } else if (!(Math.abs(var5) > 10.0F) && !(Math.abs(var6) > 10.0F)) {
               if (f_s.f_e) {
                  float var7 = o();
                  var5 = Math.round(var5 / var7) * var7;
                  var6 = Math.round(var6 / var7) * var7;
               }

               f_q += var5;
               f_r = Mth.clamp(f_r + var6, -90.0F, 90.0F);
               if (f_s.f_h && f_an && f_ao == var1.f_a) {
                  f_ap += var5;
                  f_aq = Mth.clamp(f_aq + var6, -90.0, 90.0);
               }
            }
         }
      }
   }

   public static void m() {
      LocalPlayer var0 = f_i.player;
      if (var0 != null && f_aG) {
         h(var0);
      }
   }

   public static void n() {
      LocalPlayer var0 = f_i.player;
      f_C = false;
      if (var0 != null && !f_B && var0.isPassenger()) {
         f_B = true;
         c(var0);
         f_ac = true;

         try {
            if (f_o) {
               b(f_q, f_r, RotationUtil::w);
            } else {
               w();
            }
         } finally {
            f_ac = false;
         }

         i(var0);
      }
   }

   public static float b(float var0) {
      return f_o ? f_q : var0;
   }

   public static float c(float var0) {
      return f_o ? f_r : var0;
   }

   private static void w() {
      RotationUtil.I_e var0 = f_u;
      if (var0 != null && var0.f_i != null && f_j.get(var0.f_a) == var0 && !f_p && a(var0.f_b, var0.f_c, var0.f_j)) {
         f_j.remove(var0.f_a);
         var0.f_b = f_g;
         var0.f_c = f_h;
         f_D.add(var0);
      }
   }

   private static void a(Runnable var0) {
      try {
         var0.run();
      } catch (Throwable var2) {
         LoggerFactory.getLogger("DuelsEnjoyer").error("Rotation action failed", var2);
      }
   }

   private static void f(LocalPlayer var0) {
      f_n = var0;
      f_aG = false;
      f_aF = false;
      f_j.clear();
      f_al.clear();
      f_D.clear();
      f_F = false;
      f_o = false;
      f_p = false;
      f_y = false;
      f_t = null;
      f_u = null;
      f_g = var0.getYRot();
      f_h = var0.getXRot();
      f_Y = false;
      f_aa = 0.0;
      f_ac = false;
      f_ad = 0.0 / 0.0;
      f_J = false;
      f_I = false;
      f_Q = false;
   }

   private static float e(float var0) {
      return var0 + Mth.wrapDegrees(f_g - var0);
   }

   private static float[] a(float var0, float var1, float var2, float var3, RotationUtil.I_f var4, boolean var5) {
      ThreadLocalRandom var6 = ThreadLocalRandom.current();
      if (var4.f_d > 0.0F && !var5) {
         var2 += (float)var6.nextGaussian() * var4.f_d * 0.5F;
         var3 += (float)var6.nextGaussian() * var4.f_d * 0.35F;
      }

      var3 = Mth.clamp(var3, -90.0F, 90.0F);
      float var7 = Mth.wrapDegrees(var2 - var0);
      float var8 = var3 - var1;
      float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
      if (var9 < 1.0E-4F) {
         return new float[]{var0 + var7, var3};
      }

      float var10 = var7;
      float var11 = var8;
      boolean var12 = true;
      if (var4.b()) {
         float var13 = var9 * var4.f_c;
         if (var4.f_c < 1.0F) {
            float var14 = var4.f_b > 0.0F ? var4.f_b * 0.2F : 1.5F;
            var13 = Math.max(var13, Math.min(var9, var14));
         }

         if (var4.f_b > 0.0F) {
            float var17 = var4.f_b * (var4.f_d > 0.0F ? 1.0F + (var6.nextFloat() - 0.5F) * 0.2F : 1.0F);
            var13 = Math.min(var13, var17);
         }

         if (var13 < var9) {
            var10 = var7 / var9 * var13;
            var11 = var8 / var9 * var13;
            var12 = false;
         }
      }

      if (var5 && var12) {
         return new float[]{var0 + var7, var3};
      }

      if (var4.f_e) {
         float var16 = o();
         var10 = Math.round(var10 / var16) * var16;
         var11 = Math.round(var11 / var16) * var16;
      }

      return new float[]{var0 + var10, Mth.clamp(var1 + var11, -90.0F, 90.0F)};
   }

   private static float[] a(float var0, float var1, float var2, float var3, RotationUtil.I_f var4, boolean var5, Object var6) {
      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      float var8 = var4.f_e ? o() : 0.0F;
      double var9 = Math.max(0.6, var8 * 1.5);
      if (f_an && !(Math.abs(Mth.wrapDegrees((float)(f_ap - var0))) > var9) && !(Math.abs(f_aq - var1) > var9)) {
         f_ap = var0 + Mth.wrapDegrees((float)(f_ap - var0));
      } else {
         f_ap = var0;
         f_aq = var1;
         f_au = 0.0;
         f_at = 0.0;
         f_as = 0.0;
         f_ar = 0.0;
         f_an = false;
      }

      double var11 = f_ap + Mth.wrapDegrees((float)(var2 - f_ap));
      double var13 = Mth.clamp(var3, -90.0F, 90.0F);
      boolean var15 = !f_an || var6 != f_ao;
      if (!var15) {
         double var16 = var11 - f_av - 360.0 * Math.round((var11 - f_av) / 360.0);
         double var18 = var13 - f_aw;
         if (var16 * var16 + var18 * var18 > 64.0) {
            var15 = true;
         } else {
            f_ax = f_ax + (var16 - f_ax) * 0.5;
            f_ay = f_ay + (var18 - f_ay) * 0.5;
         }
      }

      if (var15) {
         f_ay = 0.0;
         f_ax = 0.0;
         f_aB = 0.85 + var7.nextDouble() * 0.3;
         f_aC = 0;
      }

      f_av = var11;
      f_aw = var13;
      f_ao = var6;
      f_an = true;
      if (var4.f_d > 0.0F && !var5) {
         f_az = f_az * 0.82 + var7.nextGaussian() * var4.f_d * 0.22;
         f_aA = f_aA * 0.82 + var7.nextGaussian() * var4.f_d * 0.15;
         var11 += f_az;
         var13 = Mth.clamp(var13 + f_aA, -90.0, 90.0);
      } else {
         f_aA = 0.0;
         f_az = 0.0;
      }

      double var36 = var11 - f_ap;
      double var37 = var13 - f_aq;
      double var20 = Math.sqrt(var36 * var36 + var37 * var37);
      double var22 = Math.sqrt(f_ax * f_ax + f_ay * f_ay);
      double var24;
      double var26;
      if ((!(var20 < Math.max(0.03, var8 * 0.5)) || var5) && (!var5 || !(var20 < 0.15))) {
         if (var20 < 1.2 && var22 < 1.0 && f_aC > 0 && !var5) {
            f_aC--;
            var24 = f_ap + f_ax;
            var26 = f_aq + f_ay;
            f_ar = f_ax;
            f_as = f_ay;
            f_au = 0.0;
            f_at = 0.0;
         } else {
            double var28 = (1.3 + 1.15 * (Math.log(1.0 + var20 / 2.5) / Math.log(2.0))) * f_aB * (0.4 + 0.6 * var4.f_c);
            if (var4.f_b > 0.0F) {
               var28 = Math.max(var28, 1.875 * var20 / var4.f_b);
            }

            var28 = Mth.clamp(var28, 1.0, 12.0);
            if (var28 <= 1.05) {
               var24 = var11;
               var26 = var13;
               f_ar = f_ax;
               f_as = f_ay;
               f_au = 0.0;
               f_at = 0.0;
            } else {
               double[] var30 = a(f_ar, f_at, var36 + f_ax * (var28 - 1.0), f_ax, var28);
               double[] var31 = a(f_as, f_au, var37 + f_ay * (var28 - 1.0), f_ay, var28);
               var24 = f_ap + var30[0];
               var26 = f_aq + var31[0];
               f_ar = var30[1];
               f_as = var31[1];
               f_at = var30[2];
               f_au = var31[2];
               if (Math.signum(var11 - var24) != Math.signum(var36) && Math.abs(f_ax) < 0.3) {
                  var24 = var11;
                  f_ar = f_ax;
                  f_at = 0.0;
               }

               if (Math.signum(var13 - var26) != Math.signum(var37) && Math.abs(f_ay) < 0.3) {
                  var26 = var13;
                  f_as = f_ay;
                  f_au = 0.0;
               }

               if (var20 < 1.2 && !var5 && var7.nextFloat() < 0.45F) {
                  f_aC = 1 + var7.nextInt(2);
               }
            }
         }
      } else {
         var24 = var11;
         var26 = var13;
         f_ar = f_ax;
         f_as = f_ay;
         f_au = 0.0;
         f_at = 0.0;
      }

      double var39 = var24 - f_ap;
      double var40 = var26 - f_aq;
      if (var4.f_b > 0.0F) {
         double var32 = Math.sqrt(var39 * var39 + var40 * var40);
         double var34 = var4.f_b * 1.05;
         if (var32 > var34) {
            var39 *= var34 / var32;
            var40 *= var34 / var32;
            f_ar = var39;
            f_as = var40;
         }
      }

      f_ap += var39;
      f_aq = Mth.clamp(f_aq + var40, -90.0, 90.0);
      if (var5 && Math.abs(Mth.wrapDegrees((float)(f_ap - var2))) < 0.15 && Math.abs(f_aq - var3) < 0.15) {
         f_an = false;
         return new float[]{var0 + Mth.wrapDegrees(var2 - var0), var3};
      }

      double var41 = f_ap - var0;
      double var42 = f_aq - var1;
      if (var8 > 0.0F) {
         var41 = (float)Math.round(var41 / var8) * var8;
         var42 = (float)Math.round(var42 / var8) * var8;
      }

      return new float[]{var0 + (float)var41, Mth.clamp(var1 + (float)var42, -90.0F, 90.0F)};
   }

   private static double[] a(double var0, double var2, double var4, double var6, double var8) {
      double var10 = var8 * var8;
      double var12 = var10 * var8;
      double var14 = var12 * var8;
      double var16 = var14 * var8;
      double var18 = var0;
      double var20 = var2 * 0.5;
      double var22 = (20.0 * var4 - (8.0 * var6 + 12.0 * var0) * var8 - 3.0 * var2 * var10) / (2.0 * var12);
      double var24 = (-30.0 * var4 + (14.0 * var6 + 16.0 * var0) * var8 + 3.0 * var2 * var10) / (2.0 * var14);
      double var26 = (12.0 * var4 - (6.0 * var6 + 6.0 * var0) * var8 - var2 * var10) / (2.0 * var16);
      double var28 = var18 + var20 + var22 + var24 + var26;
      double var30 = var18 + 2.0 * var20 + 3.0 * var22 + 4.0 * var24 + 5.0 * var26;
      double var32 = 2.0 * var20 + 6.0 * var22 + 12.0 * var24 + 20.0 * var26;
      return new double[]{var28, var30, var32};
   }

   public static float o() {
      double var0 = f_i.options == null ? 0.5 : (Double)f_i.options.sensitivity().get();
      double var2 = var0 * 0.6 + 0.2;
      return (float)Math.max(1.0E-4, var2 * var2 * var2 * 8.0 * 0.15);
   }

   public static boolean p() {
      return f_v && f_i.player != null;
   }

   public static void c(Object var0) {
      if (var0 != null) {
         f_aD.put(var0, f_l + 1L);
      }
   }

   public static void d(Object var0) {
      f_aD.remove(var0);
   }

   public static boolean q() {
      if (f_aD.isEmpty()) {
         return false;
      }

      f_aD.values().removeIf(var0 -> var0 < f_l);
      return !f_aD.isEmpty();
   }

   public static boolean r() {
      return f_aF;
   }

   public static void a(Object var0, int var1) {
      if (var0 != null && var1 > 0) {
         f_aE.put(var0, f_l + var1);
      }
   }

   public static void e(Object var0) {
      f_aE.remove(var0);
   }

   public static boolean s() {
      if (f_aE.isEmpty()) {
         return false;
      }

      f_aE.values().removeIf(var0 -> var0 < f_l);
      return !f_aE.isEmpty();
   }

   private static void g(LocalPlayer var0) {
      f_aH = var0.getYRot();
      f_aI = var0.getXRot();
      f_aN = f_i.getCameraEntity() == var0;
      f_aJ = var0.yBob;
      f_aK = var0.xBob;
      f_aL = var0.yRotO;
      f_aM = var0.xRotO;
      var0.setYRot(f_q);
      var0.setXRot(f_r);
      f_aG = true;
   }

   private static void h(LocalPlayer var0) {
      f_aG = false;
      var0.setYRot(f_aH);
      var0.setXRot(f_aI);
      var0.yRotO = f_aL;
      var0.xRotO = f_aM;
      if (f_aN) {
         var0.yBobO = f_aJ;
         var0.xBobO = f_aK;
         var0.yBob = f_aJ + (f_aH - f_aJ) * 0.5F;
         var0.xBob = f_aK + (f_aI - f_aK) * 0.5F;
      }
   }

   public static float t() {
      return f_q;
   }

   public static void a(ClientInput var0) {
      if (var0 != null) {
         if (s()) {
            Input var16 = var0.keyPresses;
            var0.keyPresses = new Input(false, false, false, false, false, var16.shift(), var16.sprint());
            ((InputAccessor)var0).duelsenjoyer$setMovementVector(Vec2.ZERO);
         } else if (p()) {
            Vec2 var1 = var0.getMoveVector();
            if (!(var1.lengthSquared() < 1.0E-6F)) {
               double var2 = Math.toRadians(f_w) + Math.atan2(-var1.x, var1.y);
               double var4 = Math.toRadians(f_q);
               int var6 = 0;
               int var7 = 0;
               double var8 = 1.7976931348623157E308;

               for (int var10 = -1; var10 <= 1; var10++) {
                  for (int var11 = -1; var11 <= 1; var11++) {
                     if (var10 != 0 || var11 != 0) {
                        double var12 = var4 + Math.atan2(-var11, var10);
                        double var14 = Math.abs(Mth.wrapDegrees(Math.toDegrees(var12 - var2)));
                        if (var14 < var8) {
                           var8 = var14;
                           var6 = var10;
                           var7 = var11;
                        }
                     }
                  }
               }

               Input var17 = var0.keyPresses;
               var0.keyPresses = new Input(var6 > 0, var6 < 0, var7 > 0, var7 < 0, var17.jump(), var17.shift(), var17.sprint());
               ((InputAccessor)var0).duelsenjoyer$setMovementVector(new Vec2(var7, var6).normalized());
            }
         }
      }
   }

   private static void i(LocalPlayer var0) {
      float var1 = f_o ? f_q : var0.getYRot();
      float var2 = f_o ? f_r : var0.getXRot();
      if (!f_Q) {
         f_O = var0.yBodyRot;
         f_K = var1;
         f_M = var2;
         f_R = var0.getX();
         f_S = var0.getZ();
         f_Q = true;
      }

      if (!f_I && f_o) {
         f_O = var0.yBodyRot;
         f_K = var0.getYRot();
         f_M = var0.getXRot();
      }

      f_J = f_I;
      f_I = f_o;
      f_L = f_K;
      f_N = f_M;
      f_P = f_O;
      f_K = f_L + Mth.wrapDegrees(var1 - f_L);
      f_M = var2;
      double var3 = var0.getX() - f_R;
      double var5 = var0.getZ() - f_S;
      f_R = var0.getX();
      f_S = var0.getZ();
      float var7 = f_O;
      if (var3 * var3 + var5 * var5 > 0.002500000176951289) {
         var7 = (float)(Mth.atan2(var5, var3) * 57.2957763671875) - 90.0F;
         float var8 = Math.abs(Mth.wrapDegrees(f_K) - var7);
         if (95.0F < var8 && var8 < 265.0F) {
            var7 -= 180.0F;
         }
      }

      if (var0.getSwingAnimation(1.0F) > 0.0F) {
         var7 = f_K;
      }

      float var11 = f_O + Mth.wrapDegrees(var7 - f_O) * 0.3F;
      float var9 = Mth.wrapDegrees(f_K - var11);
      float var10 = var0.isBlocking() ? 15.0F : 50.0F;
      if (Math.abs(var9) > var10) {
         var11 += var9 - Math.signum(var9) * var10;
      }

      f_O = f_P + Mth.wrapDegrees(var11 - f_P);
   }

   public static boolean u() {
      return f_I || f_J;
   }

   public static float[] d(float var0) {
      float var1 = f_L + Mth.wrapDegrees(f_K - f_L) * var0;
      float var2 = Mth.lerp(var0, f_N, f_M);
      float var3 = f_P + Mth.wrapDegrees(f_O - f_P) * var0;
      return new float[]{var1, var2, var3};
   }

   public static float[] a(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      float var12 = f_i.player != null ? f_i.player.getYRot() : 0.0F;
      return new float[]{var12 + Mth.wrapDegrees(var10 - var12), Mth.clamp(var11, -90.0F, 90.0F)};
   }

   public static float[] b(Vec3 var0) {
      return a(f_i.player.getEyePosition(), var0);
   }

   public static float b(float var0, float var1) {
      return Mth.wrapDegrees(var1 - var0);
   }

   public static float a(float var0, float var1, float var2, float var3) {
      float var4 = Mth.wrapDegrees(var2 - var0);
      float var5 = var3 - var1;
      return (float)Math.sqrt(var4 * var4 + var5 * var5);
   }

   public static float c(float var0, float var1) {
      return a(f_i.player.getYRot(), f_i.player.getXRot(), var0, var1);
   }

   public static Vec3 d(float var0, float var1) {
      float var2 = var0 * 0.017453292F;
      float var3 = var1 * 0.017453292F;
      float var4 = Mth.cos(var3);
      return new Vec3(-Mth.sin(var2) * var4, -Mth.sin(var3), Mth.cos(var2) * var4);
   }

   public static float v() {
      if (f_i.player != null && f_i.getConnection() != null) {
         PlayerInfo var0 = f_i.getConnection().getPlayerInfo(f_i.player.getUUID());
         return var0 == null ? 0.0F : var0.getLatency() / 50.0F;
      } else {
         return 0.0F;
      }
   }

   public static Vec3 a(Entity var0) {
      return new Vec3(var0.getX() - var0.xo, var0.getY() - var0.yo, var0.getZ() - var0.zo);
   }

   public static AABB a(Entity var0, float var1, double var2) {
      AABB var4 = var0.getBoundingBox().inflate(var2);
      if (var1 <= 0.0F) {
         return var4;
      }

      Vec3 var5 = a(var0);
      double var6 = var0.onGround() ? Math.max(0.0, var5.y) * 0.5 : var5.y;
      return var4.move(var5.x * var1, var6 * var1, var5.z * var1);
   }

   public static Vec3 a(AABB var0, Vec3 var1) {
      double var2 = Math.min(0.05, var0.getXsize() * 0.25);
      double var4 = Math.min(0.05, var0.getYsize() * 0.25);
      double var6 = Math.min(0.05, var0.getZsize() * 0.25);
      return new Vec3(
         Mth.clamp(var1.x, var0.minX + var2, var0.maxX - var2),
         Mth.clamp(var1.y, var0.minY + var4, var0.maxY - var4),
         Mth.clamp(var1.z, var0.minZ + var6, var0.maxZ - var6)
      );
   }

   public static Vec3 b(Entity var0, RotationUtil.I_b var1, float var2, double var3) {
      return a(b(var0, var2, var3), var0, var1, f_i.player.getEyePosition(), var3);
   }

   private static AABB b(Entity var0, float var1, double var2) {
      return !(var1 <= 0.0F) && var0 != f_i.player ? TargetUtil.a(var0, var1, var2) : var0.getBoundingBox().inflate(var2);
   }

   private static Vec3 a(AABB var0, Entity var1, RotationUtil.I_b var2, Vec3 var3, double var4) {
      return switch (var2) {
         case Closest -> {
            Vec3 var6 = var3.add(d(f_i.player.getYRot(), f_i.player.getXRot()).scale(Math.sqrt(var0.distanceToSqr(var3)) + 0.5));
            yield a(var0, a(var3, var6, var0.getCenter()));
         }
         case Eyes -> new Vec3((var0.minX + var0.maxX) / 2.0, Math.min(var0.maxY - 0.05, var0.minY + var4 + var1.getEyeHeight()), (var0.minZ + var0.maxZ) / 2.0);
         case Chest -> new Vec3((var0.minX + var0.maxX) / 2.0, var0.minY + (var0.maxY - var0.minY) * 0.6, (var0.minZ + var0.maxZ) / 2.0);
         case Feet -> new Vec3((var0.minX + var0.maxX) / 2.0, var0.minY + (var0.maxY - var0.minY) * 0.15, (var0.minZ + var0.maxZ) / 2.0);
      };
   }

   public static float[] c(Entity var0, RotationUtil.I_b var1, float var2, double var3) {
      return a(f_i.player.getEyePosition(), b(var0, var1, var2, var3));
   }

   private static Vec3 a(Vec3 var0, Vec3 var1, Vec3 var2) {
      Vec3 var3 = var1.subtract(var0);
      double var4 = var3.lengthSqr();
      if (var4 < 1.0E-9) {
         return var0;
      }

      double var6 = Mth.clamp(var2.subtract(var0).dot(var3) / var4, 0.0, 1.0);
      return var0.add(var3.scale(var6));
   }

   public static boolean a(Vec3 var0, float var1, float var2, AABB var3, double var4) {
      return var3.contains(var0) ? true : var3.clip(var0, var0.add(d(var1, var2).scale(var4))).isPresent();
   }

   public static boolean a(Entity var0, float var1, float var2, double var3, double var5) {
      return f_i.player != null && a(f_i.player.getEyePosition(), var1, var2, var0.getBoundingBox().inflate(var5), var3);
   }

   public static boolean a(Entity var0, double var1, double var3) {
      return a(var0, f_g, f_h, var1, var3);
   }

   public static double a(Entity var0, double var1) {
      return Math.sqrt(var0.getBoundingBox().inflate(var1).distanceToSqr(f_i.player.getEyePosition()));
   }

   public static boolean c(Vec3 var0) {
      if (f_i.player != null && f_i.level != null) {
         Vec3 var1 = f_i.player.getEyePosition();
         return f_i.level.clip(new ClipContext(var1, var0, Block.COLLIDER, Fluid.NONE, f_i.player)).getType() == Type.MISS;
      } else {
         return false;
      }
   }

   public static boolean b(Entity var0) {
      AABB var1 = var0.getBoundingBox();
      Vec3 var2 = var1.getCenter();
      return c(var2)
         || c(new Vec3(var2.x, var1.minY + var0.getEyeHeight(), var2.z))
         || c(new Vec3(var2.x, var1.minY + 0.2, var2.z))
         || c(a(var1, f_i.player.getEyePosition()));
   }

   public static double c(Entity var0) {
      return d(new Vec3(var0.getX(), var0.getY(), var0.getZ()));
   }

   public static double d(Vec3 var0) {
      float var1 = f_i.player.getYRot();
      return var1 + Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var0.z - f_i.player.getZ(), var0.x - f_i.player.getX())) - 90.0F - var1);
   }

   public static double e(Vec3 var0) {
      double var1 = var0.x - f_i.player.getX();
      double var3 = var0.y - f_i.player.getEyeY();
      double var5 = var0.z - f_i.player.getZ();
      double var7 = Math.sqrt(var1 * var1 + var5 * var5);
      float var9 = f_i.player.getXRot();
      return var9 + Mth.wrapDegrees((float)(-Math.toDegrees(Math.atan2(var3, var7))) - var9);
   }

   public static double a(Entity var0, StringUtil var1) {
      double var2 = switch (var1) {
         case Head -> var0.getEyeY();
         case Body -> var0.getY() + var0.getBbHeight() / 2.0;
         case Feet -> var0.getY();
      };
      return e(new Vec3(var0.getX(), var2, var0.getZ()));
   }

   public static double d(Entity var0) {
      return a(var0, StringUtil.Body);
   }

   public static boolean e(Entity var0) {
      return var0 instanceof LivingEntity var1 && var1.isAlive() && !var1.isRemoved() && var1.getHealth() > 0.0F;
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_T);
   }

   @FunctionalInterface
   public interface I_a {
      float[] angles(Vec3 var1);
   }

   public enum I_b {
      Closest,
      Eyes,
      Chest,
      Feet;
   }

   public static final class I_c {
      private Entity f_a;
      private double f_b;
      private double f_c;
      private double f_d;
      private long f_e = -9223372036854775808L;

      public void a() {
         this.f_a = null;
      }

      public Vec3 a(Entity var1, RotationUtil.I_b var2, double var3, double var5) {
         AABB var7 = TargetUtil.a(var1, var3, var5);
         double var8 = Math.max(0.001, var7.getXsize());
         double var10 = Math.max(0.001, var7.getYsize());
         double var12 = Math.max(0.001, var7.getZsize());
         double var14;
         double var16;
         double var18;
         switch (var2) {
            case Closest:
               Vec3 var20 = RotationUtil.c();
               AABB var21 = new AABB(
                  var7.minX + var8 * 0.3,
                  var7.minY + var10 * 0.35,
                  var7.minZ + var12 * 0.3,
                  var7.maxX - var8 * 0.3,
                  var7.maxY - var10 * 0.15,
                  var7.maxZ - var12 * 0.3
               );
               Vec3 var22 = RotationUtil.d(RotationUtil.f_g, RotationUtil.f_h);
               double var23 = Math.sqrt(var7.distanceToSqr(var20)) + Math.max(var8, var12) + 0.5;
               Vec3 var25 = RotationUtil.a(var20, var20.add(var22.scale(var23)), var21.getCenter());
               Vec3 var26 = new Vec3(
                  Mth.clamp(var25.x, var21.minX, var21.maxX), Mth.clamp(var25.y, var21.minY, var21.maxY), Mth.clamp(var25.z, var21.minZ, var21.maxZ)
               );
               var14 = (var26.x - var7.minX) / var8;
               var16 = (var26.y - var7.minY) / var10;
               var18 = (var26.z - var7.minZ) / var12;
               break;
            case Eyes:
               var14 = 0.5;
               var16 = Mth.clamp((var1.getEyeHeight() + var5) / var10, 0.1, 0.92);
               var18 = 0.5;
               break;
            case Chest:
               var14 = 0.5;
               var16 = 0.62;
               var18 = 0.5;
               break;
            default:
               var14 = 0.5;
               var16 = 0.18;
               var18 = 0.5;
         }

         long var27 = InventoryUtil.b();
         if (var1 != this.f_a) {
            this.f_a = var1;
            this.f_b = var14;
            this.f_c = var16;
            this.f_d = var18;
         } else if (var27 != this.f_e) {
            this.f_b = this.f_b + (var14 - this.f_b) * 0.25;
            this.f_c = this.f_c + (var16 - this.f_c) * 0.25;
            this.f_d = this.f_d + (var18 - this.f_d) * 0.25;
         }

         this.f_e = var27;
         return new Vec3(var7.minX + this.f_b * var8, var7.minY + this.f_c * var10, var7.minZ + this.f_d * var12);
      }

      public float[] b(Entity var1, RotationUtil.I_b var2, double var3, double var5) {
         return RotationUtil.a(RotationUtil.c(), this.a(var1, var2, var3, var5));
      }

      public RotationUtil.I_a c(Entity var1, RotationUtil.I_b var2, double var3, double var5) {
         Vec3 var7 = this.a(var1, var2, var3, var5);
         return var1x -> RotationUtil.a(var1x, var7);
      }
   }

   private static final class I_d {
      @com.duelsenjoyer.client.event.EventHandler(priority = -100000)
      private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
         if (var1.f_a instanceof ServerboundMovePlayerPacket var2) {
            if (var2.hasRotation()) {
               RotationUtil.f_g = var2.getYRot(RotationUtil.f_g);
               RotationUtil.f_h = var2.getXRot(RotationUtil.f_h);
            }
         } else if (var1.f_a instanceof ServerboundUseItemPacket var3) {
            RotationUtil.f_g = var3.yRot();
            RotationUtil.f_h = var3.xRot();
            if (RotationUtil.f_C && RotationUtil.f_i.isSameThread()) {
               RotationUtil.f_F = true;
               RotationUtil.f_G = var3.yRot();
               RotationUtil.f_H = var3.xRot();
            }
         } else if (var1.f_a instanceof ServerboundAcceptTeleportationPacket var4) {
            RotationUtil.f_g = var4.yRot();
            RotationUtil.f_h = var4.xRot();
         }
      }
   }

   private static final class I_e {
      final Object f_a;
      float f_b;
      float f_c;
      final int f_d;
      final RotationUtil.I_f f_e;
      final long f_f;
      final long f_g;
      RotationUtil.I_a f_h;
      Runnable f_i;
      float f_j;
      boolean f_k;

      I_e(Object var1, float var2, float var3, int var4, RotationUtil.I_f var5, long var6) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = Mth.clamp(var3, -90.0F, 90.0F);
         this.f_d = var4;
         this.f_e = var5 == null ? RotationUtil.I_f.f_a : var5;
         this.f_f = var6;
         this.f_g = ++RotationUtil.f_m;
      }

      boolean a(Vec3 var1) {
         if (this.f_h != null && var1 != null) {
            float[] var2 = RotationUtil.a(this.f_h, var1);
            if (var2 == null) {
               return false;
            }

            this.f_b = var2[0];
            this.f_c = Mth.clamp(var2[1], -90.0F, 90.0F);
            return true;
         } else {
            return false;
         }
      }
   }

   public static final class I_f {
      public static final RotationUtil.I_f f_a = new RotationUtil.I_f(0.0F, 1.0F, 0.0F, false, true, false);
      public final float f_b;
      public final float f_c;
      public final float f_d;
      public final boolean f_e;
      public final boolean f_f;
      public final boolean f_g;
      public final boolean f_h;

      public I_f(float var1, float var2, float var3, boolean var4, boolean var5, boolean var6) {
         this(var1, var2, var3, var4, var5, var6, false);
      }

      public I_f(float var1, float var2, float var3, boolean var4, boolean var5, boolean var6, boolean var7) {
         this.f_b = var1;
         this.f_c = Mth.clamp(var2, 0.01F, 1.0F);
         this.f_d = Math.max(0.0F, var3);
         this.f_e = var4;
         this.f_f = var5;
         this.f_g = var6;
         this.f_h = var7;
      }

      public static RotationUtil.I_f a() {
         return f_a;
      }

      public static RotationUtil.I_f a(float var0) {
         return a(var0, 0.0F);
      }

      public static RotationUtil.I_f a(float var0, float var1) {
         return new RotationUtil.I_f(var0, 1.0F, var1, true, false, true, true);
      }

      public RotationUtil.I_f b(float var1) {
         return new RotationUtil.I_f(var1, this.f_c, this.f_d, this.f_e, this.f_f, this.f_g, this.f_h);
      }

      public RotationUtil.I_f c(float var1) {
         return new RotationUtil.I_f(this.f_b, var1, this.f_d, this.f_e, this.f_f, this.f_g, this.f_h);
      }

      public RotationUtil.I_f d(float var1) {
         return new RotationUtil.I_f(this.f_b, this.f_c, var1, this.f_e, this.f_f, this.f_g, this.f_h);
      }

      public RotationUtil.I_f a(boolean var1) {
         return new RotationUtil.I_f(this.f_b, this.f_c, this.f_d, var1, this.f_f, this.f_g, this.f_h);
      }

      public RotationUtil.I_f b(boolean var1) {
         return new RotationUtil.I_f(this.f_b, this.f_c, this.f_d, this.f_e, var1, this.f_g, this.f_h);
      }

      public RotationUtil.I_f c(boolean var1) {
         return new RotationUtil.I_f(this.f_b, this.f_c, this.f_d, this.f_e, this.f_f, var1, this.f_h);
      }

      public RotationUtil.I_f d(boolean var1) {
         return new RotationUtil.I_f(this.f_b, this.f_c, this.f_d, this.f_e, this.f_f, this.f_g, var1);
      }

      boolean b() {
         return this.f_h || this.f_b > 0.0F || this.f_c < 1.0F;
      }
   }
}
