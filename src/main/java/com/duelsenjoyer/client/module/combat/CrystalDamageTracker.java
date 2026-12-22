package com.duelsenjoyer.client.module.combat;

import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

public final class CrystalDamageTracker {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static long f_b = -1L;
   private static final Int2DoubleOpenHashMap f_c = new Int2DoubleOpenHashMap();
   private static final IntOpenHashSet f_d = new IntOpenHashSet();
   private static double f_e = 1.7976931348623157E308;
   private static double f_f = 1.7976931348623157E308;

   private CrystalDamageTracker() {
   }

   public static void a() {
      LocalPlayer var0 = f_a.player;
      if (var0 != null && f_a.level != null) {
         long var1 = com.duelsenjoyer.client.util.InventoryUtil.b();
         if (var1 != f_b) {
            if (var1 - f_b > 2L) {
               f_c.clear();
            }

            f_b = var1;
            f_e = 1.7976931348623157E308;
            f_f = 1.7976931348623157E308;
            f_d.clear();

            for (Entity var4 : f_a.level.entitiesForRendering()) {
               if (var4 instanceof EndCrystal) {
                  if (var4.isAlive()) {
                     f_e = Math.min(f_e, var0.distanceToSqr(var4));
                  }
               } else if (var4 instanceof Player var5 && var5 != var0) {
                  int var6 = var5.getId();
                  f_d.add(var6);
                  double var7 = var5.getY();
                  double var9 = var7 - var5.yo;
                  if (!var5.onGround() && !(var9 > -0.01) && !var5.isFallFlying() && !var5.isInWater() && !var5.onClimbable() && !var5.getAbilities().flying) {
                     if (!f_c.containsKey(var6) || f_c.get(var6) < var7) {
                        f_c.put(var6, var7);
                     }
                  } else {
                     f_c.put(var6, var7);
                  }

                  if (var5.isAlive()
                     && !var5.isSpectator()
                     && !com.duelsenjoyer.client.util.FriendsManager.a().b(var5)
                     && var5.getMainHandItem().is(Items.MACE)
                     && !var5.isFallFlying()
                     && var9 < -0.05
                     && var7 > var0.getY() + 1.0) {
                     double var11 = var5.getX() - var0.getX();
                     double var13 = var5.getZ() - var0.getZ();
                     if (var11 * var11 + var13 * var13 < 36.0) {
                        f_f = Math.min(f_f, var0.distanceToSqr(var5));
                     }
                  }
               }
            }

            if (f_c.size() > f_d.size()) {
               f_c.keySet().retainAll(f_d);
            }

            f_e = Math.sqrt(f_e);
            f_f = Math.sqrt(f_f);
         }
      } else {
         f_c.clear();
         f_b = -1L;
      }
   }

   public static double a(Player var0) {
      if (var0 == f_a.player) {
         return var0.fallDistance;
      }

      a();
      double var1 = f_c.getOrDefault(var0.getId(), var0.getY());
      return Math.max(0.0, var1 - var0.getY());
   }

   public static double b(Player var0) {
      a();
      return Math.max(f_c.getOrDefault(var0.getId(), var0.getY()), var0.getY());
   }

   public static double b() {
      a();
      return f_e;
   }

   public static double c() {
      a();
      return f_f;
   }

   public static float d() {
      return f_a.player == null ? 20.0F : f_a.player.getHealth() + f_a.player.getAbsorptionAmount();
   }

   public static boolean a(double var0) {
      LocalPlayer var2 = f_a.player;
      return var2 != null && !var2.isFallFlying() && !var2.isInWater() && !var2.getAbilities().flying && var2.fallDistance >= var0;
   }

   public static boolean e() {
      return f_a.player != null && f_a.player.isFallFlying();
   }
}
