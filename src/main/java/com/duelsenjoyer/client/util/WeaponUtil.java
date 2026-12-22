package com.duelsenjoyer.client.util;

import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class WeaponUtil {
   private static final Minecraft f_b = Minecraft.getInstance();
   public static final int f_a = 4;

   private WeaponUtil() {
   }

   public static boolean a(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.has(DataComponents.PIERCING_WEAPON);
   }

   public static int b(ItemStack var0) {
      return com.duelsenjoyer.client.util.pathing.PathingG.a(var0, Enchantments.LUNGE);
   }

   public static int a(LocalPlayer var0, int var1, boolean var2) {
      int var3 = -1;
      int var4 = -2147483648;
      int var5 = var0.getInventory().getSelectedSlot();

      for (int var6 = 0; var6 < 9; var6++) {
         ItemStack var7 = var0.getInventory().getItem(var6);
         if (a(var7)) {
            int var8 = b(var7);
            if (!var2 || var8 > 0) {
               int var9 = Integer.signum(var1) * var8 * 100 + (var6 == var5 ? 10 : 0) - var6;
               if (var9 > var4) {
                  var4 = var9;
                  var3 = var6;
               }
            }
         }
      }

      return var3;
   }

   public static int a(LocalPlayer var0) {
      int var1 = var0.getInventory().getSelectedSlot();
      if (var0.getInventory().getItem(var1).is(Items.MACE)) {
         return var1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (var0.getInventory().getItem(var2).is(Items.MACE)) {
            return var2;
         }
      }

      return -1;
   }

   public static boolean a(LocalPlayer var0, ItemStack var1) {
      return !var0.cannotAttackWithItem(var1, 4);
   }

   public static int b(LocalPlayer var0, ItemStack var1) {
      for (int var2 = 0; var2 < 200; var2++) {
         if (!var0.cannotAttackWithItem(var1, 4 + var2)) {
            return var2;
         }
      }

      return 200;
   }

   public static AttackRange c(LocalPlayer var0, ItemStack var1) {
      return var0.getAttackRangeWith(var1);
   }

   public static Vec3 a(float var0, float var1) {
      return Vec3.directionFromRotation(var1, var0);
   }

   public static float[] a(Vec3 var0, Vec3 var1) {
      Vec3 var2 = var1.subtract(var0);
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      float var5 = (float)(Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0);
      float var6 = (float)(-Math.toDegrees(Math.atan2(var2.y, var3)));
      return new float[]{var5, var6};
   }

   public static boolean a(LocalPlayer var0, Vec3 var1, Vec3 var2, AABB var3, AttackRange var4, double var5) {
      double var7 = var4.effectiveMinRange(var0);
      double var9 = var4.effectiveMaxRange(var0) + Math.max(0.0, var5);
      Vec3 var11 = var1.add(var2.scale(var7));
      Vec3 var12 = var1.add(var2.scale(var9));
      BlockHitResult var13 = var0.level().clipIncludingBorder(new ClipContext(var1, var12, Block.COLLIDER, Fluid.NONE, var0));
      if (var13.getType() != Type.MISS) {
         var12 = var13.getLocation();
         if (var1.distanceToSqr(var12) < var1.distanceToSqr(var11)) {
            return false;
         }
      }

      AABB var14 = var3.inflate(var4.hitboxMargin());
      if (var14.contains(var11)) {
         return true;
      }

      Optional var15 = var14.clip(var11, var12);
      return var15.isPresent();
   }

   public static boolean a(LocalPlayer var0, Entity var1, ItemStack var2, Vec3 var3) {
      AABB var4 = var1.getBoundingBox().move(var3);
      Vec3 var5 = var0.getEyePosition();
      Vec3 var6 = var4.getCenter();
      Vec3 var7 = var6.subtract(var5).normalize();
      return a(var0, var5, var7, var4, c(var0, var2), 0.0);
   }

   public static double a(LocalPlayer var0, AABB var1) {
      return Math.sqrt(var1.distanceToSqr(var0.getEyePosition()));
   }

   public static boolean a(int var0) {
      LocalPlayer var1 = f_b.player;
      return var1 != null && f_b.gameMode != null && var0 >= 0 && var0 <= 8 && a(var1.getInventory().getItem(var0)) ? InventoryUtil.a(var0, (Runnable)WeaponUtil::a) : false;
   }

   public static void a() {
      LocalPlayer var0 = f_b.player;
      if (var0 != null && f_b.gameMode != null) {
         PiercingWeapon var1 = (PiercingWeapon)var0.getMainHandItem().get(DataComponents.PIERCING_WEAPON);
         if (var1 != null && !f_b.gameMode.isSpectator()) {
            f_b.gameMode.piercingAttack(var0.getMainHandItem().getAttackAnimation(), var1);
         }
      }
   }

   public static boolean a(int var0, Entity var1) {
      LocalPlayer var2 = f_b.player;
      return var2 != null && f_b.gameMode != null && var1 != null && var0 >= 0 && var0 <= 8 ? InventoryUtil.a(var0, () -> com.duelsenjoyer.client.module.combat.CrystalHelper.a(() -> {
         f_b.gameMode.attack(var2, var1);
         EntityUtil.a(var2);
      })) : false;
   }

   public static KineticWeapon c(ItemStack var0) {
      return var0 == null ? null : (KineticWeapon)var0.get(DataComponents.KINETIC_WEAPON);
   }

   public static int d(ItemStack var0) {
      KineticWeapon var1 = c(var0);
      return var1 == null ? 0 : var1.delayTicks();
   }

   public static float a(ItemStack var0, Vec3 var1, Vec3 var2, Vec3 var3) {
      KineticWeapon var4 = c(var0);
      if (var4 == null) {
         return 0.0F;
      }

      double var5 = Math.max(0.0, var1.dot(var2.scale(20.0)) - var1.dot(var3.scale(20.0)));
      double var7 = var4.damageConditions().map(var0x -> (double)var0x.minRelativeSpeed()).orElse(1.7976931348623157E308);
      return var5 < var7 ? 0.0F : 1.0F + (float)Math.floor(var5 * var4.damageMultiplier());
   }

   public static Vec3 a(Entity var0) {
      return new Vec3(var0.getX() - var0.xo, var0.getY() - var0.yo, var0.getZ() - var0.zo);
   }

   public static boolean b(LocalPlayer var0) {
      return var0.fallDistance > 1.52 && !var0.onGround() && !var0.isFallFlying() && !var0.getAbilities().flying && !var0.isInWater();
   }
}
