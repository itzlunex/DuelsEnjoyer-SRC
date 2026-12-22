package com.duelsenjoyer.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class PearlCatchEngine {
   private static final int f_h = 220;
   private static final int f_i = 70;
   private final Minecraft f_j = Minecraft.getInstance();
   public boolean f_a = true;
   public boolean f_b = true;
   public boolean f_c = true;
   public double f_d = 0.1;
   public PlaceHelper.I_h f_e = PlaceHelper.I_h.HIGHEST;
   public double f_f = 8.0;
   public boolean f_g = true;
   private long f_k;
   private double f_l;
   private double f_m;
   private double f_n;
   private double f_o;
   private double f_p;
   private double f_q;
   private final ArrayDeque<PearlCatchEngine.I_b> f_r = new ArrayDeque<>();
   private final ConcurrentLinkedQueue<double[]> f_s = new ConcurrentLinkedQueue<>();
   private final List<Runnable> f_t = new ArrayList<>();
   private long f_u = -1L;
   private PearlCatchEngine.I_a f_v = PearlCatchEngine.I_a.Idle;
   private int f_w = -1;
   private boolean f_x;
   private long f_y;
   private PearlCatchEngine.I_b f_z;
   private PlaceHelper.I_d f_A;
   private boolean f_B;
   private double f_C;
   private double f_D;
   private double f_E;
   private long f_F;
   private PlaceHelper.I_e f_G;
   private PlaceHelper.I_e f_H;
   private boolean f_I;
   private double[] f_J = new double[0];
   private int f_K;
   private long f_L;
   private final PearlCatchEngine.I_c f_M = new PearlCatchEngine.I_c();
   private static PearlCatchEngine f_N;
   private static PearlCatchEngine f_O;

   public PearlCatchEngine.I_a a() {
      return this.f_v;
   }

   public boolean b() {
      return this.f_v != PearlCatchEngine.I_a.Idle || !this.f_t.isEmpty();
   }

   public void c() {
      this.f_u = this.f_k + 6L;
      f_N = this;
   }

   public void d() {
      if (this.f_z != null) {
         this.f_r.remove(this.f_z);
      }

      this.f_u = -1L;
      if (f_N == this) {
         f_N = null;
      }

      if (f_O == this) {
         f_O = null;
      }

      this.f_t.clear();
      this.f_v = PearlCatchEngine.I_a.Idle;
      this.f_w = -1;
      this.f_x = false;
      this.f_z = null;
      this.f_A = null;
      this.f_G = null;
      this.f_H = null;
      this.f_I = false;
      this.f_K = 0;
      this.f_B = false;
   }

   public void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemPacket var2) {
         LocalPlayer var22 = this.f_j.player;
         if (var22 != null) {
            ItemStack var4 = var22.getItemInHand(var2.hand());
            if ((var4.isEmpty() || var4.is(Items.ENDER_PEARL))
               && !(var22.getCooldowns().getCooldownPercent(var4.is(Items.ENDER_PEARL) ? var4 : Items.ENDER_PEARL.getDefaultInstance(), 0.0F) < 0.999F)) {
               double var5 = var22.getX();
               double var7 = var22.getY();
               double var9 = var22.getZ();
               double var11;
               double var13;
               double var15;
               if (var5 == this.f_l && var7 == this.f_m && var9 == this.f_n) {
                  var11 = this.f_l - this.f_o;
                  var13 = this.f_m - this.f_p;
                  var15 = this.f_n - this.f_q;
               } else {
                  var11 = var5 - this.f_l;
                  var13 = var7 - this.f_m;
                  var15 = var9 - this.f_n;
               }

               double[] var17 = PlaceHelper.a(var2.yRot(), var2.xRot());
               boolean var18 = this.f_k <= this.f_u;
               PearlCatchEngine var19 = f_N;
               boolean var20 = var19 != null && var19 != this && var19.f_u >= var19.f_k;
               boolean var21 = var18 || this.f_g && !var20;
               this.f_r
                  .addLast(
                     new PearlCatchEngine.I_b(
                        this.f_k,
                        var5,
                        var22.getEyeY() - 0.1,
                        var9,
                        var17[0] * 1.5 + var11,
                        var17[1] * 1.5 + (var22.onGround() ? 0.0 : var13),
                        var17[2] * 1.5 + var15,
                        var21
                     )
                  );

               while (this.f_r.size() > 8) {
                  this.f_r.removeFirst();
               }
            }
         }
      }
   }

   public void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundAddEntityPacket var2) {
         this.a(var2);
      } else if (var1.f_a instanceof ClientboundBundlePacket var3) {
         for (Packet var5 : var3.subPackets()) {
            if (var5 instanceof ClientboundAddEntityPacket var6) {
               this.a(var6);
            }
         }
      }
   }

   private void a(ClientboundAddEntityPacket var1) {
      if (var1.getType() == EntityTypes.ENDER_PEARL) {
         Vec3 var2 = var1.getMovement();
         this.f_s.add(new double[]{var1.getId(), var1.getData(), var1.getX(), var1.getY(), var1.getZ(), var2.x, var2.y, var2.z});
      }
   }

   public void e() {
      LocalPlayer var1 = this.f_j.player;
      ClientLevel var2 = this.f_j.level;
      if (var1 != null && var2 != null && this.f_j.gameMode != null) {
         this.f_k++;
         this.f_o = this.f_l;
         this.f_p = this.f_m;
         this.f_q = this.f_n;
         this.f_l = var1.getX();
         this.f_m = var1.getY();
         this.f_n = var1.getZ();
         this.f_M.f_a = var2;
         this.f_M.f_b = var1;
         this.a(var1);
         this.f_r.removeIf(var1x -> this.f_k - var1x.a > 40L);
         if (this.f_v == PearlCatchEngine.I_a.Idle && this.f_t.isEmpty()) {
            for (PearlCatchEngine.I_b var4 : this.f_r) {
               if (var4.h && this.f_k - var4.a <= 2L && this.a(var4, null)) {
                  break;
               }
            }
         }

         switch (this.f_v) {
            case Idle:
            default:
               break;
            case Armed:
               this.b(var1);
               break;
            case Launched:
               this.c(var1);
         }
      } else {
         if (this.f_v != PearlCatchEngine.I_a.Idle || !this.f_t.isEmpty()) {
            this.d();
         }

         this.f_r.clear();
         this.f_s.clear();
      }
   }

   public void f() {
      if (!this.f_t.isEmpty()) {
         ArrayList<Runnable> var1 = new ArrayList<>(this.f_t);
         this.f_t.clear();

         for (Runnable var3 : var1) {
            try {
               var3.run();
            } catch (Throwable var5) {
               ErrorLogUtil.a("PearlCatchEngine.post", var5);
               this.d();
               return;
            }
         }
      }
   }

   private void a(LocalPlayer var1) {
      double[] var2;
      while ((var2 = this.f_s.poll()) != null) {
         if ((int)var2[1] == var1.getId()) {
            PearlCatchEngine.I_b var3 = null;

            for (PearlCatchEngine.I_b var5 : this.f_r) {
               double var6 = Math.abs(var5.b - var2[2]) + Math.abs(var5.c - var2[3]) + Math.abs(var5.d - var2[4]);
               if (var6 < 2.5) {
                  var3 = var5;
                  break;
               }
            }

            if (var3 == null && this.f_z != null && !this.f_x) {
               double var8 = Math.abs(this.f_z.b - var2[2]) + Math.abs(this.f_z.c - var2[3]) + Math.abs(this.f_z.d - var2[4]);
               if (var8 < 2.5) {
                  var3 = this.f_z;
               }
            }

            if (var3 != null) {
               this.f_r.remove(var3);
               if (this.f_z == var3 && this.f_v != PearlCatchEngine.I_a.Idle) {
                  this.f_w = (int)var2[0];
                  this.f_x = true;
                  this.f_A = a(var2[2], var2[3], var2[4], var2[5], var2[6], var2[7]);
               } else if (this.f_v == PearlCatchEngine.I_a.Idle && var3.h) {
                  this.a(var3, var2);
               }
            }
         }
      }
   }

   private boolean a(PearlCatchEngine.I_b var1, double[] var2) {
      PearlCatchEngine var3 = f_O;
      if (var3 != null && var3 != this && var3.b()) {
         return false;
      }

      f_O = this;
      this.f_u = -1L;
      if (f_N == this) {
         f_N = null;
      }

      this.f_z = var1;
      this.f_y = var1.a;
      this.f_B = false;
      this.f_I = false;
      if (var2 != null) {
         this.f_w = (int)var2[0];
         this.f_x = true;
         this.f_A = a(var2[2], var2[3], var2[4], var2[5], var2[6], var2[7]);
      } else {
         this.f_w = -1;
         this.f_x = false;
         this.f_A = a(var1.b, var1.c, var1.d, var1.e, var1.f, var1.g);
      }

      this.f_H = null;
      this.f_v = PearlCatchEngine.I_a.Armed;
      return true;
   }

   private static PlaceHelper.I_d a(double var0, double var2, double var4, double var6, double var8, double var10) {
      PlaceHelper.I_d var12 = new PlaceHelper.I_d();
      var12.f_a = var0;
      var12.f_b = var2;
      var12.f_c = var4;
      var12.f_d = var6;
      var12.f_e = var8;
      var12.f_f = var10;
      return var12;
   }

   private boolean g() {
      if (this.f_x && this.f_j.level != null) {
         Entity var1 = this.f_j.level.getEntity(this.f_w);
         if (var1 != null && !var1.isRemoved()) {
            this.f_B = true;
            this.f_C = var1.getX();
            this.f_D = var1.getY();
            this.f_E = var1.getZ();
            return false;
         } else {
            return this.f_B;
         }
      } else {
         return false;
      }
   }

   private PlaceHelper.I_d h() {
      PlaceHelper.I_d var1 = this.f_A.a();
      long var2 = this.f_k - this.f_y;

      for (long var4 = 1L; var4 <= var2; var4++) {
         var1.f_e -= 0.03;
         var1.f_d *= 0.99;
         var1.f_e *= 0.99;
         var1.f_f *= 0.99;
         if (this.f_M.a(var1.f_a, var1.f_b, var1.f_c, var1.f_a + var1.f_d, var1.f_b + var1.f_e, var1.f_c + var1.f_f) != null) {
            return null;
         }

         var1.f_a = var1.f_a + var1.f_d;
         var1.f_b = var1.f_b + var1.f_e;
         var1.f_c = var1.f_c + var1.f_f;
         var1.f_g++;
      }

      return var1;
   }

   private void b(LocalPlayer var1) {
      if (!this.g() && this.f_k - this.f_y <= 220L) {
         if (!this.f_x && this.f_k - this.f_y > 4L + Math.round(RotationUtil.v()) * 2L) {
            this.d();
         } else {
            PlaceHelper.I_d var2 = this.h();
            if (var2 == null) {
               if (!this.f_I) {
                  this.a("Pearl Catch: no catch possible for this pearl");
               }

               this.d();
            } else {
               int var3 = this.j();
               if (var3 < 0) {
                  this.a("Pearl Catch: no wind charges");
                  this.d();
               } else {
                  int var4 = this.a(var1.getInventory().getItem(var3));
                  PlaceHelper.I_c var5 = this.i();
                  var5.f_b = Math.max(1, var4 + 1);
                  var5.f_c = var5.f_b + 70;
                  var5.f_i = this.f_x ? 0 : (int)Math.max(1L, Math.round(RotationUtil.v()) + 2L - (this.f_k - this.f_y));

                  PlaceHelper.I_f var6;
                  try {
                     var6 = PlaceHelper.a(this.d(var1), var2, this.f_M, var5);
                  } catch (Throwable var8) {
                     ErrorLogUtil.a("PearlCatchSolver.solve", var8);
                     this.d();
                     return;
                  }

                  if (var6.f_a != null) {
                     this.f_I = true;
                  }

                  this.f_H = var6.f_a;
                  this.f_J = var6.f_c;
                  this.f_K = var6.f_d;
                  if (var6.f_a != null && var6.f_a.f_a == 1 && var4 == 0 && this.f_j.gui.screen() == null) {
                     PlaceHelper.I_e var7 = var6.f_a;
                     this.f_t.add(() -> this.a(var7));
                  }
               }
            }
         }
      } else {
         this.d();
      }
   }

   private void a(PlaceHelper.I_e var1) {
      LocalPlayer var2 = this.f_j.player;
      if (var2 != null && this.f_j.gameMode != null && this.f_v == PearlCatchEngine.I_a.Armed) {
         int var3 = this.j();
         if (var3 >= 0 && !var2.getCooldowns().isOnCooldown(var2.getInventory().getItem(var3))) {
            if (this.a(var3, var1.f_b, var1.f_c)) {
               this.f_G = var1;
               this.f_F = this.f_k;
               this.f_v = PearlCatchEngine.I_a.Launched;
            }
         }
      }
   }

   private void c(LocalPlayer var1) {
      long var2 = this.f_k - this.f_F;
      if (this.g()) {
         PlaceHelper.I_e var4 = this.f_G;
         double var5 = this.f_C - var4.f_p;
         double var7 = this.f_D - var4.f_q;
         double var9 = this.f_E - var4.f_r;
         boolean var11 = Math.abs(var2 - (var4.f_g - var4.f_a + 1)) <= 3 + Math.round(RotationUtil.v());
         if (!(var5 * var5 + var7 * var7 + var9 * var9 < 9.0) && !var11) {
            this.a("Pearl Catch: missed");
         } else {
            this.a(com.duelsenjoyer.client.Lang.a("Pearl caught!"), ChatFormatting.GREEN);
         }

         this.d();
      } else {
         if (var2 > this.f_G.f_g - this.f_G.f_a + 12 + Math.round(RotationUtil.v()) * 2L) {
            this.a("Pearl Catch: missed");
            this.d();
         }
      }
   }

   public boolean a(float var1, float var2, boolean var3) {
      LocalPlayer var4 = this.f_j.player;
      ClientLevel var5 = this.f_j.level;
      if (var4 != null && var5 != null && this.f_j.gameMode != null && !this.b()) {
         this.f_M.f_a = var5;
         this.f_M.f_b = var4;
         int var6 = this.k();
         if (var6 < 0) {
            this.a("Pearl Catch: no ender pearls");
            return false;
         }

         if (var4.getCooldowns().isOnCooldown(var4.getInventory().getItem(var6))) {
            return false;
         }

         int var7 = this.j();
         if (var7 < 0) {
            this.a("Pearl Catch: no wind charges");
            return false;
         }

         PlaceHelper.I_c var8 = this.i();
         var8.f_b = Math.max(2, this.a(var4.getInventory().getItem(var7)) + 1);
         var8.f_c = var8.f_b + 70;
         var8.f_i = Math.round(RotationUtil.v()) + 2;
         PlaceHelper.I_f var9 = null;

         try {
            var9 = PlaceHelper.a(this.d(var4), var1, var2, this.f_M, var8);
         } catch (Throwable var11) {
            ErrorLogUtil.a("PearlCatchSolver.plan", var11);
         }

         PlaceHelper.I_e var10 = var9 == null ? null : var9.f_a;
         if (var10 == null && var3) {
            this.a("Pearl Catch: no catch possible in this direction");
            return false;
         }

         this.f_H = var10;
         if (var9 != null) {
            this.f_J = var9.f_c;
            this.f_K = var9.f_d;
         }

         this.f_t.add(() -> {
            LocalPlayer var4x = this.f_j.player;
            if (var4x != null && this.f_j.gameMode != null) {
               int var5x = this.k();
               if (var5x >= 0 && !var4x.getCooldowns().isOnCooldown(var4x.getInventory().getItem(var5x))) {
                  this.c();
                  if (this.a(var5x, var1, var2)) {
                     PearlCatchEngine.I_b var6x = this.f_r.peekLast();
                     if (var6x != null && var6x.a == this.f_k && this.a(var6x, null)) {
                        if (var10 != null) {
                           this.f_H = var10;
                           this.f_I = true;
                        }
                     }
                  }
               }
            }
         });
         return true;
      } else {
         return false;
      }
   }

   private boolean a(int var1, float var2, float var3) {
      LocalPlayer var4 = this.f_j.player;
      if (var4 != null && this.f_j.gameMode != null) {
         float var5 = var4.getYRot();
         float var6 = var4.getXRot();
         boolean[] var7 = new boolean[]{false};

         try {
            var4.setYRot(RotationUtil.a(var2));
            var4.setXRot(var3);
            InventoryUtil.b(var1, var3x -> {
               this.f_j.gameMode.useItem(var4, var3x);
               EntityUtil.a(var4, var3x);
               var7[0] = true;
            });
         } finally {
            var4.setYRot(var5);
            var4.setXRot(var6);
         }

         return var7[0];
      } else {
         return false;
      }
   }

   private PlaceHelper.I_c i() {
      PlaceHelper.I_c var1 = new PlaceHelper.I_c();
      var1.f_e = this.f_d;
      var1.f_f = this.f_e;
      var1.f_g = this.f_f;
      var1.f_a = 130;
      var1.f_d = 24;
      return var1;
   }

   private PlaceHelper.I_a d(LocalPlayer var1) {
      PlaceHelper.I_a var2 = new PlaceHelper.I_a();
      Vec3 var3 = var1.getDeltaMovement();
      var2.f_a = var1.getX();
      var2.f_b = var1.getY();
      var2.f_c = var1.getZ();
      var2.f_d = var3.x;
      var2.f_e = var3.y;
      var2.f_f = var3.z;
      var2.f_g = var1.onGround();
      var2.f_h = var1.getBbWidth();
      var2.f_i = var1.getBbHeight();
      var2.f_j = var1.getEyeHeight();
      var2.f_k = var1.getAttributeValue(Attributes.GRAVITY);
      var2.f_l = var1.hasEffect(MobEffects.SLOW_FALLING);
      if (var1.input != null) {
         Vec2 var4 = var1.input.getMoveVector();
         double var5 = var4.x * 0.98;
         double var7 = var4.y * 0.98;
         double var9 = Math.sqrt(var5 * var5 + var7 * var7);
         if (var9 > 1.0E-4) {
            if (var9 > 1.0) {
               var5 /= var9;
               var7 /= var9;
            }

            double var11 = Math.sin(Math.toRadians(var1.getYRot()));
            double var13 = Math.cos(Math.toRadians(var1.getYRot()));
            double var15 = var5 * var13 - var7 * var11;
            double var17 = var7 * var13 + var5 * var11;
            double var19 = var1.isSprinting() ? 0.026 : 0.02;
            double var21 = var1.getSpeed();
            var2.f_m = var15 * var19;
            var2.f_n = var17 * var19;
            var2.f_o = var15 * var21;
            var2.f_p = var17 * var21;
         }
      }

      return var2;
   }

   private int a(ItemStack var1) {
      LocalPlayer var2 = this.f_j.player;
      return var2 != null && var2.getCooldowns().isOnCooldown(var1)
         ? Math.max(1, (int)Math.ceil(var2.getCooldowns().getCooldownPercent(var1, 0.0F) * 10.0F))
         : 0;
   }

   private int j() {
      return this.b(Items.WIND_CHARGE.getDefaultInstance());
   }

   private int k() {
      return this.b(Items.ENDER_PEARL.getDefaultInstance());
   }

   private int b(ItemStack var1) {
      SlotRef var2 = InventoryUtil.d(var1x -> var1x.is(var1.getItem()));
      if (!var2.a()) {
         var2 = InventoryUtil.a(var1x -> var1x.is(var1.getItem()));
      }

      if (!var2.a() && this.f_a && InventoryUtil.i()) {
         var2 = InventoryUtil.a(var1x -> var1x.is(var1.getItem()), 9, 35);
      }

      return var2.a() ? var2.h() : -1;
   }

   private void a(String var1) {
      if (this.f_c) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.f_L >= 1500L) {
            this.f_L = var2;
            this.a(com.duelsenjoyer.client.Lang.a(var1), ChatFormatting.GOLD);
         }
      }
   }

   private void a(String var1, ChatFormatting var2) {
      if (this.f_j.gui != null) {
         this.f_j.gui.hud.setOverlayMessage(Component.literal(var1).withStyle(var2), false);
      }
   }

   public void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_b && this.f_v != PearlCatchEngine.I_a.Idle) {
         PlaceHelper.I_e var2 = this.f_v == PearlCatchEngine.I_a.Launched ? this.f_G : this.f_H;
         int var3 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         int var4 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         double var5 = 0.125;
         if (var2 != null && var2.f_t >= 2) {
            for (int var12 = 1; var12 < var2.f_t; var12++) {
               Vec3 var14 = new Vec3(var2.f_s[var12 * 3 - 3], var2.f_s[var12 * 3 - 2] + var5, var2.f_s[var12 * 3 - 1]);
               Vec3 var9 = new Vec3(var2.f_s[var12 * 3], var2.f_s[var12 * 3 + 1] + var5, var2.f_s[var12 * 3 + 2]);
               Render3DUtil.a(var14, var9, Render2DUtil.a(var3, 0.85F), 2.0F, true);
            }

            Vec3 var13 = new Vec3(var2.f_m, var2.f_n, var2.f_o);
            Render3DUtil.a(new Vec3(var2.f_j, var2.f_k, var2.f_l), var13, Render2DUtil.a(var4, 0.75F), 1.5F, true);
            Render3DUtil.a(var13, 0.3, 16, Render2DUtil.a(var4, 0.95F), 2.0F, true);
            double var15 = this.f_j.player != null ? this.f_j.player.getBbWidth() * 0.5 : 0.3;
            double var10 = this.f_j.player != null ? this.f_j.player.getBbHeight() : 1.8;
            Render3DUtil.a(
               new AABB(var2.f_p - var15, var2.f_q, var2.f_r - var15, var2.f_p + var15, var2.f_q + var10, var2.f_r + var15),
               Render2DUtil.a(var4, 0.12F),
               Render2DUtil.a(var4, 0.9F),
               1.5F,
               true
            );
         } else {
            int var7 = Render2DUtil.a(var3, 0.45F);

            for (int var8 = 1; var8 < this.f_K; var8++) {
               Render3DUtil.a(
                  new Vec3(this.f_J[var8 * 3 - 3], this.f_J[var8 * 3 - 2] + var5, this.f_J[var8 * 3 - 1]),
                  new Vec3(this.f_J[var8 * 3], this.f_J[var8 * 3 + 1] + var5, this.f_J[var8 * 3 + 2]),
                  var7,
                  1.5F,
                  true
               );
            }
         }
      }
   }

   public enum I_a {
      Idle,
      Armed,
      Launched;
   }

   private record I_b(long a, double b, double c, double d, double e, double f, double g, boolean h) {
   }

   private static final class I_c implements PlaceHelper.I_i {
      ClientLevel f_a;
      LocalPlayer f_b;

      @Override
      public double[] a(double var1, double var3, double var5, double var7, double var9, double var11) {
         BlockHitResult var13 = this.f_a.clip(new ClipContext(new Vec3(var1, var3, var5), new Vec3(var7, var9, var11), Block.COLLIDER, Fluid.NONE, this.f_b));
         if (var13.getType() == Type.MISS) {
            return null;
         }

         Vec3 var14 = var13.getLocation();
         Vec3i var15 = var13.getDirection().getUnitVec3i();
         return new double[]{var14.x, var14.y, var14.z, var15.getX(), var15.getY(), var15.getZ()};
      }

      @Override
      public double[] a(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17) {
         Vec3 var19 = Entity.collideBoundingBox(this.f_b, new Vec3(var13, var15, var17), new AABB(var1, var3, var5, var7, var9, var11), this.f_a, List.of());
         return new double[]{var19.x, var19.y, var19.z};
      }
   }
}
