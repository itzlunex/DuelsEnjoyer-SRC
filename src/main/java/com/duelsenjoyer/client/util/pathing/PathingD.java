package com.duelsenjoyer.client.util.pathing;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class PathingD {
   private static final Minecraft f_i = Minecraft.getInstance();
   public final PathingE.I_b f_a = new PathingE.I_b();
   public boolean f_b;
   public boolean f_c;
   public float f_d = 540.0F;
   public double f_e = 0.14;
   public int f_f = 50;
   public final PathingB f_g = new PathingB();
   private List<BlockPos> f_j;
   private int f_k;
   private double f_l;
   private int f_m;
   private int f_n;
   private int f_o;
   private float f_p = 20.0F;
   private int f_q;
   private float f_r;
   private boolean f_s;
   public String f_h = "";

   public boolean a(Predicate<BlockPos> var1, BlockPos var2) {
      LocalPlayer var3 = f_i.player;
      if (var3 == null) {
         return false;
      } else {
         List var4 = PathingE.a(a(var3), var1, var2, this.f_a);
         if (var4 == null) {
            this.f_h = "no path";
            return false;
         } else {
            this.a(var4);
            return true;
         }
      }
   }

   public void a(List<BlockPos> var1) {
      this.f_j = var1;
      this.f_k = 0;
      this.f_l = 1.7976931348623157E308;
      this.f_m = 0;
      this.f_o = 0;
      this.f_s = false;
   }

   public boolean a() {
      return this.f_j != null;
   }

   public BlockPos b() {
      return this.f_j != null && !this.f_j.isEmpty() ? this.f_j.get(this.f_j.size() - 1) : null;
   }

   public List<BlockPos> c() {
      return this.f_j;
   }

   public int d() {
      return this.f_k;
   }

   public void e() {
      this.f_j = null;
      this.f_g.a();
      PathingA.a();
   }

   public void f() {
      this.f_g.d();
   }

   public static BlockPos a(LocalPlayer var0) {
      return BlockPos.containing(var0.getX(), var0.getY() + 0.2, var0.getZ());
   }

   public PathingD.I_a g() {
      LocalPlayer var1 = f_i.player;
      this.f_g.e();
      if (var1 == null) {
         return PathingD.I_a.FAILED;
      }

      if (this.f_j == null) {
         return PathingD.I_a.IDLE;
      }

      if (var1.fallDistance > this.f_a.f_a + 1.0) {
         this.f_h = "falling";
         this.e();
         return PathingD.I_a.FAILED;
      }

      if (this.f_j.isEmpty()) {
         return this.a(var1, a(var1));
      }

      BlockPos var2 = a(var1);

      for (int var3 = Math.min(this.f_j.size() - 1, this.f_k + 3); var3 > this.f_k; var3--) {
         if (this.f_j.get(var3).equals(var2) && var1.onGround()) {
            this.f_k = var3;
            this.f_l = 1.7976931348623157E308;
            break;
         }
      }

      BlockPos var19 = this.f_j.get(this.f_k);
      boolean var4 = this.f_k == this.f_j.size() - 1;
      if (!PathingH.e(var19)) {
         this.f_h = "path blocked";
         this.h();
         return PathingD.I_a.STUCK;
      }

      double var5 = var19.getX() + 0.5 - var1.getX();
      double var7 = var19.getZ() + 0.5 - var1.getZ();
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      boolean var11 = Math.abs(var1.getY() - var19.getY()) < 0.6;
      if (!var4 && var11 && var9 < 0.45) {
         this.f_k++;
         this.f_l = 1.7976931348623157E308;
         this.f_s = false;
         return PathingD.I_a.MOVING;
      }

      if (var4 && var11 && var1.onGround() && var9 < 0.9) {
         return this.a(var1, var19);
      }

      if (var9 < this.f_l - 0.05) {
         this.f_l = var9;
         this.f_m = 0;
      } else if (++this.f_m > this.f_f) {
         this.f_h = "no progress";
         this.h();
         return PathingD.I_a.STUCK;
      }

      if (this.f_b) {
         if (this.f_n > 0) {
            this.f_n--;
            PathingA.a(false);
            return PathingD.I_a.MOVING;
         }

         if (var1.onGround() && ThreadLocalRandom.current().nextFloat() < 0.006F) {
            this.f_n = 4 + ThreadLocalRandom.current().nextInt(10);
         }
      }

      float var12 = (float)(Mth.atan2(var7, var5) * 57.29577951308232) - 90.0F;
      if (this.f_b) {
         this.f_r = this.f_r + (0.07F + ThreadLocalRandom.current().nextFloat() * 0.05F);
         var12 += Mth.sin(this.f_r) * 3.0F;
         if (--this.f_q <= 0) {
            this.f_q = 30 + ThreadLocalRandom.current().nextInt(60);
            this.f_p = 8.0F + ThreadLocalRandom.current().nextFloat() * 22.0F;
         }
      } else {
         this.f_p = 15.0F;
      }

      float var13 = this.f_b ? this.f_d * (0.45F + ThreadLocalRandom.current().nextFloat() * 0.25F) : this.f_d;
      this.f_g.a(var12, this.f_p, var13, this.f_b);
      float var14 = Math.abs(Mth.wrapDegrees(var12 - var1.getYRot()));
      boolean var15 = var14 < (var9 < 1.2 ? 25.0F : 45.0F);
      boolean var16 = var19.getY() > var2.getY() || var19.getY() >= var1.getY() + 0.5;
      boolean var17 = var1.onGround() && var15 && (var16 && var9 < 1.5 || var1.horizontalCollision && this.f_m > 6 && !this.f_s);
      if (var17 && !var16) {
         this.f_s = true;
      }

      boolean var18 = this.f_c && var15 && var9 > 2.5 && !var4 && !var1.isShiftKeyDown();
      PathingA.a(var15, false, false, false, var17, false, var18);
      return PathingD.I_a.MOVING;
   }

   private PathingD.I_a a(LocalPlayer var1, BlockPos var2) {
      this.f_g.a();
      double var3 = var2.getX() + 0.5 - var1.getX();
      double var5 = var2.getZ() + 0.5 - var1.getZ();
      double var7 = Math.sqrt(var3 * var3 + var5 * var5);
      Vec3 var9 = var1.getDeltaMovement();
      double var10 = Math.sqrt(var9.x * var9.x + var9.z * var9.z);
      if (var7 <= this.f_e && var1.onGround()) {
         PathingA.a(true);
         if (!(var10 < 0.01) && ++this.f_o <= 6) {
            return PathingD.I_a.MOVING;
         }

         this.f_j = null;
         return PathingD.I_a.ARRIVED;
      } else {
         this.f_o = 0;
         if (++this.f_m > this.f_f * 2) {
            this.f_h = "could not centre";
            this.h();
            return PathingD.I_a.STUCK;
         }

         double var12 = Math.toRadians(var1.getYRot());
         double var14 = -Math.sin(var12);
         double var16 = Math.cos(var12);
         double var18 = var3 * var14 + var5 * var16;
         double var20 = var3 * var16 - var5 * var14;
         double var22 = var10 * 2.0;
         double var24 = Math.max(0.04, this.f_e * 0.5);
         boolean var26 = var18 > var24 + var22;
         boolean var27 = var18 < -var24 - var22;
         boolean var28 = var20 > var24 + var22;
         boolean var29 = var20 < -var24 - var22;
         if (this.f_b && ThreadLocalRandom.current().nextFloat() < 0.1F) {
            var29 = false;
            var27 = false;
            var28 = false;
            var26 = false;
         }

         PathingA.a(var26, var27, var28, var29, false, true, false);
         return PathingD.I_a.MOVING;
      }
   }

   private void h() {
      PathingA.a(false);
      this.f_j = null;
      this.f_g.a();
   }

   public enum I_a {
      IDLE,
      MOVING,
      ARRIVED,
      STUCK,
      FAILED;
   }
}
