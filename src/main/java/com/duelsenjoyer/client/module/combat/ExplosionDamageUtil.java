package com.duelsenjoyer.client.module.combat;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ExplosionDamageUtil {
   public static final float f_a = 6.0F;
   public static final float f_b = 5.0F;
   private static final Minecraft f_c = Minecraft.getInstance();
   private static final EquipmentSlot[] f_d = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

   private ExplosionDamageUtil() {
   }

   public static float a(LivingEntity var0, Vec3 var1, float var2, BlockPos var3) {
      return a(var0, var0.getBoundingBox(), var1, var2, var3);
   }

   public static float a(LivingEntity var0, AABB var1, Vec3 var2, float var3, BlockPos var4) {
      Level var5 = var0.level();
      if (var5 == null) {
         return 0.0F;
      }

      double var6 = var3 * 2.0;
      double var8 = (var1.minX + var1.maxX) * 0.5 - var2.x;
      double var10 = var1.minY - var2.y;
      double var12 = (var1.minZ + var1.maxZ) * 0.5 - var2.z;
      double var14 = Math.sqrt(var8 * var8 + var10 * var10 + var12 * var12) / var6;
      if (var14 > 1.0) {
         return 0.0F;
      }

      double var16 = (1.0 - var14) * a(var5, var2, var1, var4);
      float var18 = (float)((var16 * var16 + var16) / 2.0 * 7.0 * var6 + 1.0);
      return a(var0, var18);
   }

   public static float a(Level var0, Vec3 var1, AABB var2, BlockPos var3) {
      double var4 = 1.0 / ((var2.maxX - var2.minX) * 2.0 + 1.0);
      double var6 = 1.0 / ((var2.maxY - var2.minY) * 2.0 + 1.0);
      double var8 = 1.0 / ((var2.maxZ - var2.minZ) * 2.0 + 1.0);
      double var10 = (1.0 - Math.floor(1.0 / var4) * var4) / 2.0;
      double var12 = (1.0 - Math.floor(1.0 / var8) * var8) / 2.0;
      if (!(var4 < 0.0) && !(var6 < 0.0) && !(var8 < 0.0)) {
         int var14 = 0;
         int var15 = 0;

         for (double var16 = 0.0; var16 <= 1.0; var16 += var4) {
            for (double var18 = 0.0; var18 <= 1.0; var18 += var6) {
               for (double var20 = 0.0; var20 <= 1.0; var20 += var8) {
                  Vec3 var22 = new Vec3(
                     Mth.lerp(var16, var2.minX, var2.maxX) + var10, Mth.lerp(var18, var2.minY, var2.maxY), Mth.lerp(var20, var2.minZ, var2.maxZ) + var12
                  );
                  if (!a(var0, var22, var1, var3)) {
                     var14++;
                  }

                  var15++;
               }
            }
         }

         return var15 == 0 ? 0.0F : (float)var14 / var15;
      } else {
         return 0.0F;
      }
   }

   private static boolean a(Level var0, Vec3 var1, Vec3 var2, BlockPos var3) {
      Boolean var4 = (Boolean)BlockGetter.traverseBlocks(var1, var2, var0, (var3x, var4x) -> {
         if (var3 != null && var4x.equals(var3)) {
            return null;
         }

         BlockState var5 = var3x.getBlockState(var4x);
         if (var5.isAir()) {
            return null;
         }

         VoxelShape var6 = var5.getCollisionShape(var3x, var4x);
         if (var6.isEmpty()) {
            return null;
         }

         BlockHitResult var7 = var6.clip(var1, var2, var4x);
         return var7 != null ? Boolean.TRUE : null;
      }, var0x -> Boolean.FALSE);
      return var4 != null && var4;
   }

   public static float a(LivingEntity var0, float var1) {
      if (var0 instanceof Player) {
         Difficulty var2 = var0.level().getDifficulty();

         var1 = switch (var2) {
            case PEACEFUL -> 0.0F;
            case EASY -> Math.min(var1 / 2.0F + 1.0F, var1);
            case NORMAL -> var1;
            case HARD -> var1 * 1.5F;
            default -> throw new MatchException(null, null);
         };
      }

      if (var1 <= 0.0F) {
         return 0.0F;
      }

      float var14 = var0.getArmorValue();
      float var3 = (float)var0.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
      float var4 = 2.0F + var3 / 4.0F;
      float var5 = Mth.clamp(var14 - var1 / var4, var14 * 0.2F, 20.0F);
      var1 *= 1.0F - var5 / 25.0F;
      MobEffectInstance var6 = var0.getEffect(MobEffects.RESISTANCE);
      if (var6 != null) {
         int var7 = (var6.getAmplifier() + 1) * 5;
         var1 = Math.max(var1 * (25 - var7) / 25.0F, 0.0F);
      }

      int var15 = 0;

      for (EquipmentSlot var11 : f_d) {
         ItemStack var12 = var0.getItemBySlot(var11);
         var15 += a(var12, Enchantments.PROTECTION) + 2 * a(var12, Enchantments.BLAST_PROTECTION);
      }

      if (var15 > 0) {
         var1 *= 1.0F - Mth.clamp(var15, 0.0F, 20.0F) / 25.0F;
      }

      return Math.max(0.0F, var1);
   }

   private static int a(ItemStack var0, ResourceKey<Enchantment> var1) {
      if (!var0.isEmpty() && var0.isEnchanted()) {
         for (Entry var3 : var0.getEnchantments().entrySet()) {
            if (((Holder)var3.getKey()).is(var1)) {
               return var3.getIntValue();
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   public static float a(LivingEntity var0) {
      return var0.getHealth() + var0.getAbsorptionAmount();
   }

   public static boolean a(float var0, double var1, double var3) {
      if (f_c.player == null) {
         return false;
      } else {
         return !f_c.player.isCreative() && !f_c.player.isSpectator() ? var0 <= var1 && a(f_c.player) - var0 > var3 : true;
      }
   }
}
