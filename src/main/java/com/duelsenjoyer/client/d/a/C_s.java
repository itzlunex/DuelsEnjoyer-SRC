package com.duelsenjoyer.client.d.a;

import java.util.Optional;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class C_s extends com.duelsenjoyer.client.d.C_b {
   private static final double f_m = 5.9;
   private static C_s f_n;
   private final com.duelsenjoyer.client.e.C_o<C_s.I_b> f_o;
   private final com.duelsenjoyer.client.e.C_o<C_s.I_a> f_p;
   private final com.duelsenjoyer.client.e.C_o<Double> f_q;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_r;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_s;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_t;
   private long f_u;
   private final Object f_v = new Object();

   public C_s() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "extended-reach",
         "Extended Reach",
         "Hits with your mace at spear reach: you hold the spear, the mace is swapped in only for the hit and the spear comes right back. Works together with Auto Mace (its range can then go up to 4)."
      );
      f_n = this;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_o = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("hold"))
                     .c("Hold"))
                  .d(
                     "Which item you hold while aiming. Spear = you hold the spear (its crosshair already reaches 4.5 blocks) and the mace only comes out for the hit. Mace = you hold the mace and it reaches further."
                  ))
               .a(C_s.I_b.SpearOrMace))
            .a()
      );
      this.f_p = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("activation"))
                     .c("Activation"))
                  .d("On Click = when you click a player. Auto = by itself the moment your mace smash is ready and a player is on your crosshair in reach."))
               .a(C_s.I_a.Both))
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("range")
            .c("Range")
            .d(
               "How far the mace hit reaches, from your eyes to the hitbox. Up to 5.9 without an anticheat. With an anticheat like Grim: hold the spear and stay at 4.6 or less, every hit beyond that is reported; with the mace in your hand only 3.0 works there."
            )
            .a(Double.valueOf(4.0))
            .a(3.0, 5.9)
            .b(3.0, 5.9)
            .a(2)
            .c()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("only-smash")
            .c("Only Smashes")
            .d("Clicks: only reaches further while your hit is a mace smash (you fell more than 1.5 blocks). Auto always waits for a smash.")
            .a(false)
            .a()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("face-target")
            .c("Face Target")
            .d("Turns your head (server side only) to the target for the hit, like a real click would.")
            .a(true)
            .a()
      );
      this.f_t = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("through-walls").c("Through Walls").d("Also hits when a block is between you and the target.").a(false).a()
      );
   }

   private static C_s c() {
      C_s var0 = f_n;
      return var0 != null ? var0 : com.duelsenjoyer.client.d.C_c.a().a(C_s.class);
   }

   @Override
   public void h() {
      com.duelsenjoyer.client.g.C_ag.a(this.f_v);
   }

   public static boolean a(HitResult var0) {
      C_s var1 = c();
      if (var1 != null && var1.i() && var1.f_p.get() != C_s.I_a.Auto) {
         LocalPlayer var2 = var1.f_a.player;
         if (var2 != null && var1.f_a.gameMode != null && !var2.isSpectator()) {
            ItemStack var3 = var2.getMainHandItem();
            boolean var4 = com.duelsenjoyer.client.g.C_ak.a(var3);
            boolean var5 = var3.is(Items.MACE);
            if (var1.a(var4, var5) && (!var1.f_r.get() || com.duelsenjoyer.client.g.C_ak.b(var2))) {
               if (var5 && var0 instanceof EntityHitResult) {
                  return false;
               }

               Player var6 = var1.c(var2);
               return var6 != null && var1.a(var2, var6);
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean b(HitResult var0) {
      C_s var1 = c();
      if (var1 != null && var1.i() && var1.f_p.get() != C_s.I_a.Auto && var0 != null && var0.getType() == Type.BLOCK) {
         LocalPlayer var2 = var1.f_a.player;
         if (var2 != null && var1.f_a.level != null && !var2.isSpectator()) {
            ItemStack var3 = var2.getMainHandItem();
            return var1.a(com.duelsenjoyer.client.g.C_ak.a(var3), var3.is(Items.MACE)) && (!var1.f_r.get() || com.duelsenjoyer.client.g.C_ak.b(var2))
               ? var1.c(var2) != null
               : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null
         && this.f_a.level != null
         && this.f_a.gameMode != null
         && this.f_p.get() != C_s.I_a.OnClick
         && (this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen)
         && var2.isAlive()) {
         if (System.currentTimeMillis() >= this.f_u && com.duelsenjoyer.client.g.C_ak.b(var2)) {
            ItemStack var3 = var2.getMainHandItem();
            if (this.a(com.duelsenjoyer.client.g.C_ak.a(var3), var3.is(Items.MACE))) {
               int var4 = C_aa.a(var2, 40);
               Player var5 = this.c(var2);
               if (var5 != null) {
                  double var6 = com.duelsenjoyer.client.g.C_ak.a(var2, var5.getBoundingBox());
                  com.duelsenjoyer.client.d.b.C_e var8 = com.duelsenjoyer.client.d.C_c.a().a(com.duelsenjoyer.client.d.b.C_e.class);
                  if (var8 == null || !var8.i()) {
                     Vec3 var9 = com.duelsenjoyer.client.g.C_ak.a(var5);
                     boolean var10 = com.duelsenjoyer.client.g.C_ak.a(var2, var5.getBoundingBox().move(var9).move(var2.getDeltaMovement().reverse()))
                        > this.f_q.get();
                     if (var4 <= 0 || var10 || !(var2.getDeltaMovement().y < -0.1) || !(var6 > 0.5)) {
                        this.a(var2, var5);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean a(boolean var1, boolean var2) {
      return switch ((C_s.I_b)this.f_o.get()) {
         case SpearOrMace -> var1 || var2;
         case Spear -> var1;
         case Mace -> var2;
      };
   }

   private boolean a(LocalPlayer var1, Player var2) {
      int var3 = com.duelsenjoyer.client.g.C_ak.a(var1);
      if (var3 < 0) {
         return false;
      }

      this.f_u = System.currentTimeMillis() + 300L;
      Runnable var4 = () -> {
         if (var2.isAlive() && com.duelsenjoyer.client.g.C_ak.a(var1, var2.getBoundingBox()) <= Math.min(this.f_q.get() + 0.3, b(var1))) {
            com.duelsenjoyer.client.g.C_ak.a(var3, var2);
         }
      };
      if (this.f_s.get()) {
         Vec3 var5 = var1.getEyePosition();
         AABB var6 = var2.getBoundingBox();
         Vec3 var7 = new Vec3(
            Math.max(var6.minX, Math.min(var5.x, var6.maxX)),
            Math.max(var6.minY + 0.2, Math.min(var5.y, var6.maxY - 0.2)),
            Math.max(var6.minZ, Math.min(var5.z, var6.maxZ))
         );
         com.duelsenjoyer.client.g.C_ag.a(this.f_v, com.duelsenjoyer.client.g.C_ag.a(var7), 70, com.duelsenjoyer.client.g.C_ag.I_f.f_a, 2.0F, 1, var4);
      } else {
         var4.run();
      }

      return true;
   }

   private static double b(LocalPlayer var0) {
      return var0.entityInteractionRange() + 3.0 - 0.05;
   }

   private Player c(LocalPlayer var1) {
      Vec3 var2 = var1.getEyePosition();
      Vec3 var3 = var1.getViewVector(1.0F);
      double var4 = this.f_q.get();
      Vec3 var6 = var2.add(var3.scale(var4));
      double var7 = 1.7976931348623157E308;
      if (!this.f_t.get()) {
         BlockHitResult var9 = var1.level().clip(new ClipContext(var2, var6, Block.COLLIDER, Fluid.NONE, var1));
         if (var9.getType() != Type.MISS) {
            var7 = var2.distanceTo(var9.getLocation());
         }
      }

      Player var18 = null;
      double var10 = 1.7976931348623157E308;

      for (Player var13 : this.f_a.level.players()) {
         if (var13 != var1 && C_ak.a(var13, com.duelsenjoyer.client.g.C_o.I_a.TRIGGER, true, false, false, true)) {
            AABB var14 = C_u.c(var13).inflate(0.125);
            double var15;
            if (var14.contains(var2)) {
               var15 = 0.0;
            } else {
               Optional var17 = var14.clip(var2, var6);
               if (var17.isEmpty()) {
                  continue;
               }

               var15 = var2.distanceTo((Vec3)var17.get());
            }

            if (var15 <= var4 && var15 < var7 && var15 < var10 && com.duelsenjoyer.client.g.C_ak.a(var1, var13.getBoundingBox()) <= b(var1)) {
               var10 = var15;
               var18 = var13;
            }
         }
      }

      return var18;
   }

   public static boolean a() {
      C_s var0 = c();
      return var0 != null && var0.i();
   }

   public static boolean a(LocalPlayer var0) {
      C_s var1 = c();
      return var1 != null && var1.i() && var0 != null && com.duelsenjoyer.client.g.C_ak.a(var0.getMainHandItem()) && var1.f_o.get() != C_s.I_b.Mace;
   }

   public double b() {
      return this.f_q.get();
   }

   public static boolean a(Entity var0) {
      C_s var1 = c();
      return var1 != null && var1.i() && var1.f_a.player != null && com.duelsenjoyer.client.g.C_ak.a(var1.f_a.player, var0.getBoundingBox()) <= var1.f_q.get();
   }

   public enum I_a {
      OnClick,
      Auto,
      Both;
   }

   public enum I_b {
      SpearOrMace,
      Spear,
      Mace;
   }
}
