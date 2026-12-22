package com.duelsenjoyer.client.util.pathing;

import com.duelsenjoyer.client.util.RotationUtil;
import com.duelsenjoyer.client.util.EntityUtil;
import com.duelsenjoyer.client.util.CombatTimingUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class PathingC {
   private static final Minecraft f_o = Minecraft.getInstance();
   public RotationUtil.I_f f_a = new RotationUtil.I_f(70.0F, 1.0F, 0.0F, true, false, true);
   public int f_b = 40;
   public boolean f_c;
   public boolean f_d = true;
   public boolean f_e;
   public int f_f = 10;
   public boolean f_g;
   public int f_h = 600;
   public int f_i = 60;
   public Direction f_j;
   public BlockPos f_k;
   public String f_l = "";
   public boolean f_m;
   public final PathingG.I_a f_n = new PathingG.I_a();
   private final Object f_p;
   private PathingC.I_a f_q;
   private int f_r;
   private int f_s;
   private int f_t;
   private float f_u;
   private float f_v;
   private boolean f_w;

   public PathingC(Object var1) {
      this.f_p = var1;
   }

   public static double a() {
      LocalPlayer var0 = f_o.player;
      return var0 == null ? 4.5 : var0.blockInteractionRange();
   }

   public int b() {
      return this.f_s;
   }

   public PathingC.I_b a(BlockPos var1) {
      LocalPlayer var2 = f_o.player;
      MultiPlayerGameMode var3 = f_o.gameMode;
      if (var2 != null && var3 != null && f_o.level != null && var1 != null) {
         if (!var1.equals(this.f_k)) {
            this.f();
            this.f_k = var1.immutable();
            this.f_q = null;
            this.f_r = 0;
            this.f_s = 0;
            this.f_t = 0;
            this.f_l = "";
            this.f_m = false;
            this.a(var2);
         }

         BlockState var4 = f_o.level.getBlockState(var1);
         if (!var4.isAir() && (var4.getFluidState().isEmpty() || !var4.getCollisionShape(f_o.level, var1).isEmpty())) {
            if (var4.getDestroySpeed(f_o.level, var1) < 0.0F) {
               return this.a("unbreakable");
            }

            Vec3 var5 = var2.getEyePosition();
            if (!this.f_c && (this.f_q == null || --this.f_t <= 0)) {
               this.f_t = 10;
               double var6 = a();
               PathingC.I_a var8 = this.f_q != null && var5.distanceToSqr(this.f_q.a()) <= var6 * var6 && a(var5, this.f_q.a(), var1) != null
                  ? this.f_q
                  : a(var5, var1, var6, this.f_g, this.f_j);
               if (var8 == null) {
                  return this.a("out of reach or hidden");
               }

               this.f_q = var8;
            }

            if (this.f_d) {
               PathingG.a(var4, var1, this.f_f, this.f_e, this.f_n);
               if (this.f_n.f_c) {
                  this.f_m = true;
                  return this.a("tool about to break");
               }

               int var14 = var2.getInventory().getSelectedSlot();
               if (this.f_n.f_a >= 0 && this.f_n.f_a != var14) {
                  if (CombatTimingUtil.a(this.f_p, 20, 3)) {
                     this.f();
                     if (this.f_n.f_a < 9) {
                        InventoryUtil.a(this.f_n.f_a);
                     } else if (!InventoryUtil.a(this.f_n.f_a, var14)) {
                        return this.d();
                     }

                     return PathingC.I_b.AIMING;
                  }

                  return this.d();
               }

               CombatTimingUtil.a(this.f_p, 20, 3);
            }

            Direction var15;
            if (this.f_c) {
               if (!(f_o.hitResult instanceof BlockHitResult var16) || var16.getType() != Type.BLOCK || !var16.getBlockPos().equals(var1)) {
                  return this.d();
               }

               var15 = var16.getDirection();
            } else {
               Vec3 var7 = this.f_q.a();
               float[] var17 = RotationUtil.a(var5, var7);
               float var9 = var17[0] + this.f_u;
               float var10 = Mth.clamp(var17[1] + this.f_v, -90.0F, 90.0F);
               if ((this.f_u != 0.0F || this.f_v != 0.0F) && RotationUtil.a(RotationUtil.f_g, RotationUtil.f_h, var9, var10) < 1.0F) {
                  this.f_u = 0.0F;
                  this.f_v = 0.0F;
               }

               float var11 = this.f_u;
               float var12 = this.f_v;
               RotationUtil.a(this.f_p, var3x -> {
                  float[] var4x = RotationUtil.a(var3x, var7);
                  return new float[]{var4x[0] + var11, Mth.clamp(var4x[1] + var12, -90.0F, 90.0F)};
               }, this.f_b, this.f_a);
               BlockHitResult var13 = a(var5, RotationUtil.f_g, RotationUtil.f_h, a());
               if (var13 == null || !var13.getBlockPos().equals(var1) || this.f_j != null && var13.getDirection() != this.f_j) {
                  return this.d();
               }

               var15 = var13.getDirection();
            }

            PathingA.b();
            if (var3.continueDestroyBlock(var1, var15)) {
               EntityUtil.a(var2);
            }

            this.f_w = true;
            return ++this.f_s > this.f_h ? this.a("took too long") : PathingC.I_b.MINING;
         } else {
            this.e();
            return PathingC.I_b.DONE;
         }
      } else {
         return this.a("no world");
      }
   }

   private PathingC.I_b d() {
      if (this.f_w) {
         this.f();
      }

      return ++this.f_r > this.f_i ? this.a("could not aim at the block") : PathingC.I_b.AIMING;
   }

   private PathingC.I_b a(String var1) {
      this.f_l = var1;
      this.f();
      RotationUtil.a(this.f_p);
      return PathingC.I_b.FAILED;
   }

   private void e() {
      this.f_w = false;
      this.f_s = 0;
      this.f_k = null;
   }

   public void c() {
      this.f();
      RotationUtil.a(this.f_p);
      CombatTimingUtil.a(this.f_p);
      this.f_k = null;
      this.f_q = null;
   }

   private void f() {
      if (this.f_w && f_o.gameMode != null && f_o.gameMode.isDestroying()) {
         f_o.gameMode.stopDestroyBlock();
      }

      this.f_w = false;
   }

   private void a(LocalPlayer var1) {
      this.f_u = 0.0F;
      this.f_v = 0.0F;
      if (this.f_g && this.f_k != null) {
         ThreadLocalRandom var2 = ThreadLocalRandom.current();
         float[] var3 = RotationUtil.a(var1.getEyePosition(), Vec3.atCenterOf(this.f_k));
         float var4 = Mth.wrapDegrees(var3[0] - RotationUtil.f_g);
         if (Math.abs(var4) > 12.0F && var2.nextFloat() < 0.4F) {
            this.f_u = Math.signum(var4) * (1.0F + var2.nextFloat() * 2.5F);
            this.f_v = (var2.nextFloat() - 0.5F) * 1.6F;
         }
      }
   }

   public static BlockHitResult a(Vec3 var0, float var1, float var2, double var3) {
      LocalPlayer var5 = f_o.player;
      if (var5 != null && f_o.level != null) {
         Vec3 var6 = var0.add(RotationUtil.d(var1, var2).scale(var3));
         BlockHitResult var7 = f_o.level.clip(new ClipContext(var0, var6, Block.OUTLINE, Fluid.NONE, var5));
         return var7 != null && var7.getType() == Type.BLOCK ? var7 : null;
      } else {
         return null;
      }
   }

   public static BlockHitResult a(Vec3 var0, Vec3 var1, BlockPos var2) {
      LocalPlayer var3 = f_o.player;
      if (var3 != null && f_o.level != null) {
         Vec3 var4 = var1.subtract(var0);
         double var5 = var4.length();
         if (var5 < 1.0E-4) {
            return null;
         }

         Vec3 var7 = var0.add(var4.scale((var5 + 0.3) / var5));
         BlockHitResult var8 = f_o.level.clip(new ClipContext(var0, var7, Block.OUTLINE, Fluid.NONE, var3));
         return var8 != null && var8.getType() == Type.BLOCK && var8.getBlockPos().equals(var2) ? var8 : null;
      } else {
         return null;
      }
   }

   public static PathingC.I_a a(Vec3 var0, BlockPos var1, double var2, boolean var4) {
      return a(var0, var1, var2, var4, null);
   }

   public static PathingC.I_a a(Vec3 var0, BlockPos var1, double var2, boolean var4, Direction var5) {
      Vec3 var6 = Vec3.atCenterOf(var1);
      if (var0.distanceToSqr(var6) > (var2 + 0.9) * (var2 + 0.9)) {
         return null;
      }

      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      Direction var8 = null;
      PathingC.I_a var9 = null;
      double var10 = -2.0;

      for (Direction var15 : Direction.values()) {
         if (var5 == null || var15 == var5) {
            Vec3 var16 = Vec3.atLowerCornerOf(var15.getUnitVec3i());
            Vec3 var17 = var6.add(var16.scale(0.5));
            double var18 = var0.subtract(var17).normalize().dot(var16);
            if (!(var18 <= 0.0)) {
               Vec3 var20 = var6.add(var16.scale(0.45));
               if (var4) {
                  double var21 = (var7.nextDouble() - 0.5) * 0.6;
                  double var23 = (var7.nextDouble() - 0.5) * 0.6;

                  var20 = switch (var15.getAxis()) {
                     case X -> var20.add(0.0, var21, var23);
                     case Y -> var20.add(var21, 0.0, var23);
                     case Z -> var20.add(var21, var23, 0.0);
                     default -> throw new MatchException(null, null);
                  };
               }

               if (!(var0.distanceToSqr(var20) > var2 * var2)) {
                  BlockHitResult var25 = a(var0, var20, var1);
                  if (var25 != null && (var5 == null || var25.getDirection() == var5) && var18 > var10) {
                     var10 = var18;
                     var8 = var15;
                     var9 = new PathingC.I_a(var20, var25.getDirection());
                  }
               }
            }
         }
      }

      return var8 == null ? null : var9;
   }

   public record I_a(Vec3 a, Direction b) {
   }

   public enum I_b {
      IDLE,
      AIMING,
      MINING,
      DONE,
      FAILED;
   }
}
