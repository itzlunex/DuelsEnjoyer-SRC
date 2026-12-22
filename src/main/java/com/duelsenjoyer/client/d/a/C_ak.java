package com.duelsenjoyer.client.d.a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.phys.Vec3;

public final class C_ak {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static int f_b;
   private static int f_c;

   private C_ak() {
   }

   public static void a(Runnable var0) {
      f_b++;

      try {
         var0.run();
      } finally {
         f_b--;
      }
   }

   public static boolean a() {
      return f_b > 0;
   }

   public static void a(boolean var0) {
      f_c = var0 ? f_c + 1 : Math.max(0, f_c - 1);
   }

   public static boolean b() {
      return f_c > 0;
   }

   public static void c() {
      f_c = 0;
   }

   public static boolean a(Entity var0, com.duelsenjoyer.client.g.C_o.I_a var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (var0 instanceof LivingEntity var6
         && var0 != f_a.player
         && var6.isAlive()
         && !var6.isRemoved()
         && !(var6.getHealth() <= 0.0F)
         && !(var0 instanceof ArmorStand)) {
         if (var6 instanceof Player var7) {
            if (!var2 || var7.isSpectator() || var7.isCreative() || com.duelsenjoyer.client.g.C_o.a(var7, var1)) {
               return false;
            }
         } else if (var6 instanceof Enemy) {
            if (!var3) {
               return false;
            }
         } else if (!var4) {
            return false;
         }

         return var5 || !var6.isInvisible();
      } else {
         return false;
      }
   }

   public static boolean a(Vec3 var0, double var1, com.duelsenjoyer.client.g.C_o.I_a var3) {
      if (f_a.level != null && com.duelsenjoyer.client.g.C_o.a(var3)) {
         double var4 = var1 * var1;

         for (Player var7 : f_a.level.players()) {
            if (var7 != f_a.player && var7.distanceToSqr(var0) <= var4 && com.duelsenjoyer.client.g.C_o.a(var7, var3)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean a(LocalPlayer var0) {
      return var0.fallDistance > 0.0
         && !var0.onGround()
         && !var0.onClimbable()
         && !var0.isInWater()
         && !var0.isMobilityRestricted()
         && !var0.isPassenger()
         && !var0.getAbilities().flying
         && !var0.isFallFlying();
   }

   public static boolean b(LocalPlayer var0) {
      return !var0.onGround()
         && !var0.onClimbable()
         && !var0.isInWater()
         && !var0.isInLava()
         && !var0.isMobilityRestricted()
         && !var0.isPassenger()
         && !var0.getAbilities().flying
         && !var0.isFallFlying()
         && !var0.isNoGravity();
   }

   public static boolean a(LivingEntity var0) {
      if (var0 != null && var0.isBlocking() && f_a.player != null) {
         double var1 = f_a.player.getX() - var0.getX();
         double var3 = f_a.player.getZ() - var0.getZ();
         double var5 = Math.sqrt(var1 * var1 + var3 * var3);
         if (var5 < 1.0E-4) {
            return true;
         }

         float var7 = var0.getYHeadRot() * 0.017453292F;
         double var8 = -Mth.sin(var7);
         double var10 = Mth.cos(var7);
         return (var8 * var1 + var10 * var3) / var5 >= -0.001;
      } else {
         return false;
      }
   }

   public static float a(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Weapon var1 = (Weapon)var0.get(DataComponents.WEAPON);
         return var1 == null ? 0.0F : var1.disableBlockingForSeconds();
      } else {
         return 0.0F;
      }
   }

   public static boolean a(LocalPlayer var0, Entity var1) {
      ItemStack var2 = var0.getMainHandItem();
      if (!com.duelsenjoyer.client.g.C_ak.a(var2)) {
         f_a.gameMode.attack(var0, var1);
         com.duelsenjoyer.client.g.C_j.a(var0);
         return true;
      } else if (!a() && a(var1)) {
         com.duelsenjoyer.client.g.C_j.a(var0);
         return true;
      } else if (com.duelsenjoyer.client.g.C_ak.a(var0, var2)
         && com.duelsenjoyer.client.g.C_ak.a(
            var0,
            var0.getEyePosition(),
            com.duelsenjoyer.client.g.C_ag.d(com.duelsenjoyer.client.g.C_ag.f_g, com.duelsenjoyer.client.g.C_ag.f_h),
            var1.getBoundingBox(),
            com.duelsenjoyer.client.g.C_ak.c(var0, var2),
            0.0
         )) {
         com.duelsenjoyer.client.g.C_ak.a();
         return true;
      } else {
         return false;
      }
   }

   private static boolean a(Entity var0) {
      com.duelsenjoyer.client.a.C_a var1 = new com.duelsenjoyer.client.a.C_a(var0);
      com.duelsenjoyer.client.d.b.C_e var2 = com.duelsenjoyer.client.d.C_c.a().a(com.duelsenjoyer.client.d.b.C_e.class);
      if (var2 != null && var2.i()) {
         var2.a(var1);
      }

      C_ae var3 = com.duelsenjoyer.client.d.C_c.a().a(C_ae.class);
      if (!var1.b() && var3 != null && var3.i()) {
         var3.a(var1);
      }

      return var1.b();
   }

   public static void b(LocalPlayer var0, Entity var1) {
      Runnable var2 = () -> {
         f_a.gameMode.attack(var0, var1);
         com.duelsenjoyer.client.g.C_j.a(var0);
      };
      if (com.duelsenjoyer.client.g.C_ak.a(var0.getMainHandItem())) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (!com.duelsenjoyer.client.g.C_ak.a(var0.getInventory().getItem(var3))) {
               com.duelsenjoyer.client.g.C_v.a(var3, var2);
               return;
            }
         }
      }

      var2.run();
   }

   public static boolean b(ItemStack var0) {
      return !var0.isEmpty()
         && (var0.is(ItemTags.SWORDS) || var0.is(ItemTags.AXES) || var0.is(ItemTags.SPEARS) || var0.is(Items.MACE) || var0.is(Items.TRIDENT));
   }

   public static double c(ItemStack var0) {
      ItemAttributeModifiers var1 = (ItemAttributeModifiers)var0.get(DataComponents.ATTRIBUTE_MODIFIERS);
      if (var1 == null) {
         return 0.0;
      }

      double var2 = 0.0;

      for (Entry var5 : var1.modifiers()) {
         if (var5.attribute().equals(Attributes.ATTACK_DAMAGE) && var5.modifier().operation() == Operation.ADD_VALUE) {
            var2 += var5.modifier().amount();
         }
      }

      return var2;
   }

   public static int d() {
      if (f_a.player == null) {
         return -1;
      }

      int var0 = -1;
      double var1 = 0.0;

      for (int var3 = 0; var3 <= 8; var3++) {
         ItemStack var4 = f_a.player.getInventory().getItem(var3);
         if (!var4.isEmpty() && (var4.is(ItemTags.SWORDS) || var4.is(ItemTags.AXES))) {
            double var5 = c(var4) + (var4.is(ItemTags.SWORDS) ? 0.5 : 0.0);
            if (var0 == -1 || var5 > var1) {
               var0 = var3;
               var1 = var5;
            }
         }
      }

      return var0;
   }

   public static float c(LocalPlayer var0) {
      return var0.getAttackStrengthScale(0.5F) * 100.0F;
   }
}
