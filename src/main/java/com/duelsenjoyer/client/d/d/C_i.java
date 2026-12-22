package com.duelsenjoyer.client.d.d;

import com.duelsenjoyer.client.e.C_o;
import com.duelsenjoyer.client.e.C_q;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class C_i extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final C_o<Integer> f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("min-drop")
            .d("Only guards edges with a drop of at least this many blocks. 1 = every edge; 3+ lets you walk down stairs and small steps.")
            .a(Integer.valueOf(1))
            .a(1, 64)
            .b(1, 10)
            .a()
      );
   private boolean f_o;

   public C_i() {
      super(com.duelsenjoyer.client.d.C_a.f_d, "safe-walk", "Sneaks for you right before an edge so you do not walk off (optionally only above deeper drops).");
      this.f_j = false;
   }

   @Override
   public void h() {
      this.a();
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null) {
         boolean var3 = false;
         if (var2.onGround() && !var2.getAbilities().flying) {
            Vec3 var4 = var2.getDeltaMovement();
            double var5 = var4.x * 2.0;
            double var7 = var4.z * 2.0;
            var3 = (Math.abs(var5) > 0.001 || Math.abs(var7) > 0.001) && a(var2, var5, var7, this.f_n.get());
            if (!var3) {
               Options var9 = this.f_a.options;
               double var10 = (var9.keyUp.isDown() ? 1 : 0) - (var9.keyDown.isDown() ? 1 : 0);
               double var12 = (var9.keyLeft.isDown() ? 1 : 0) - (var9.keyRight.isDown() ? 1 : 0);
               double var14 = Math.sqrt(var10 * var10 + var12 * var12);
               if (var14 > 0.0) {
                  double var16 = Math.toRadians(var2.getYRot());
                  double var18 = Math.sin(var16);
                  double var20 = Math.cos(var16);
                  var3 = a(var2, var4.x + (var12 * var20 - var10 * var18) / var14 * 0.2, var4.z + (var10 * var20 + var12 * var18) / var14 * 0.2, this.f_n.get());
               }
            }
         }

         if (var3) {
            if (!this.f_a.options.keyShift.isDown()) {
               com.duelsenjoyer.client.g.C_j.a(this.f_a.options.keyShift, true);
               this.f_o = true;
            }
         } else {
            this.a();
         }
      }
   }

   private void a() {
      if (this.f_o) {
         this.f_o = false;
         C_f.b(this.f_a.options.keyShift);
      }
   }

   static boolean a(Player var0, double var1, double var3, int var5) {
      AABB var6 = var0.getBoundingBox().move(var1, 0.0, var3);

      for (int var7 = 1; var7 <= var5; var7++) {
         double var8 = var7 == 1 ? var6.minY : var6.minY - (var7 - 1);
         double var10 = var7 == 1 ? var6.minY - 0.6 : var6.minY - var7;
         AABB var12 = new AABB(var6.minX, var10, var6.minZ, var6.maxX, var8, var6.maxZ);
         if (!var0.level().noCollision(var0, var12)) {
            return false;
         }
      }

      return true;
   }
}
