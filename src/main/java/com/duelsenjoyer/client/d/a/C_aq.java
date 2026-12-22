package com.duelsenjoyer.client.d.a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class C_aq extends com.duelsenjoyer.client.d.C_b {
   private static final Minecraft f_m = Minecraft.getInstance();
   private static C_aq f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_q;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_r;

   public C_aq() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "web-hit",
         "Web Hit",
         "Hit enemies through cobwebs, tall grass, flowers and other blocks you can walk through, as if they were not there. A plain vanilla click: aim at the enemy, no head turn, no extra packets. Solid blocks still stop the hit."
      );
      f_n = this;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("only-with-weapon")
            .c("Only With Weapon")
            .d("Only while you hold a sword, axe, mace, spear or trident, so you can still mine with tools.")
            .a(false)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("stop-mining")
            .c("Don't Mine When Enemy Behind")
            .d("While you hold attack, the block in front is not mined when an enemy stands behind it.")
            .a(true)
            .a()
      );
      this.f_q = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("players").c("Players").d("Hit players through webs and grass (never friends).").a(true).a());
      this.f_r = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("mobs").c("Mobs").d("Also hit mobs through webs and grass.").a(true).a());
      this.f_j = false;
   }

   private static C_aq a() {
      C_aq var0 = f_n;
      return var0 != null ? var0 : com.duelsenjoyer.client.d.C_c.a().a(C_aq.class);
   }

   public static EntityHitResult a(HitResult var0) {
      if (var0 != null && var0.getType() == Type.BLOCK) {
         EntityHitResult var1 = d(var0);
         return var1 != null ? var1 : com.duelsenjoyer.client.d.b.C_e.b(var0);
      } else {
         return null;
      }
   }

   public static HitResult b(HitResult var0) {
      EntityHitResult var1 = d(var0);
      return (HitResult)(var1 != null ? var1 : var0);
   }

   public static boolean c(HitResult var0) {
      C_aq var1 = a();
      return var1 != null && var1.f_p.get() && d(var0) != null || com.duelsenjoyer.client.d.b.C_e.b(var0) != null;
   }

   private static EntityHitResult d(HitResult var0) {
      C_aq var1 = a();
      return var1 != null && var1.i() && f_m.player != null && (!var1.f_o.get() || C_ak.b(f_m.player.getMainHandItem()))
         ? a(var0, var1.f_q.get(), var1.f_r.get())
         : null;
   }

   public static EntityHitResult a(HitResult var0, boolean var1, boolean var2) {
      LocalPlayer var3 = f_m.player;
      if (var3 != null && f_m.level != null && !var3.isSpectator() && var0 != null && var0.getType() == Type.BLOCK) {
         double var4 = var3.entityInteractionRange();
         Vec3 var6 = var3.getEyePosition();
         Vec3 var7 = var6.add(var3.getViewVector(1.0F).scale(var4));
         Entity var8 = null;
         Vec3 var9 = null;
         double var10 = 1.7976931348623157E308;

         for (Entity var13 : f_m.level.getEntities(var3, new AABB(var6, var7).inflate(1.0), var0x -> !var0x.isSpectator() && var0x.isPickable())) {
            if (var13.getRootVehicle() != var3.getRootVehicle()) {
               AABB var14 = C_u.c(var13).inflate(var13.getPickRadius());
               Vec3 var15 = var14.contains(var6) ? var6 : (Vec3)var14.clip(var6, var7).orElse(null);
               if (var15 != null && var15.distanceToSqr(var6) < var10) {
                  var10 = var15.distanceToSqr(var6);
                  var8 = var13;
                  var9 = var15;
               }
            }
         }

         return var8 != null && C_ak.a(var8, com.duelsenjoyer.client.g.C_o.I_a.TRIGGER, var1, var2, var2, true) && a(var6, var9)
            ? new EntityHitResult(var8, var9)
            : null;
      } else {
         return null;
      }
   }

   private static boolean a(Vec3 var0, Vec3 var1) {
      return f_m.level.clip(new ClipContext(var0, var1, Block.OUTLINE, Fluid.NONE, f_m.player) {
         public VoxelShape getBlockShape(BlockState var1, BlockGetter var2, BlockPos var3) {
            return C_aq.a(var1, var2, var3) ? Shapes.empty() : super.getBlockShape(var1, var2, var3);
         }
      }).getType() == Type.MISS;
   }

   public static boolean a(BlockState var0, BlockGetter var1, BlockPos var2) {
      return var0.getCollisionShape(var1, var2).isEmpty();
   }
}
