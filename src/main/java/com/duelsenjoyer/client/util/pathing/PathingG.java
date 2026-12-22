package com.duelsenjoyer.client.util.pathing;

import com.duelsenjoyer.client.module.player.ItemLock;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;

public final class PathingG {
   private static final Minecraft f_a = Minecraft.getInstance();

   private PathingG() {
   }

   public static PathingG.I_a a(BlockState var0, BlockPos var1, int var2, boolean var3, PathingG.I_a var4) {
      if (var4 == null) {
         var4 = new PathingG.I_a();
      }

      LocalPlayer var5 = f_a.player;
      var4.f_c = false;
      var4.f_b = false;
      var4.f_d = 2147483647;
      if (var5 == null) {
         var4.f_a = -1;
         return var4;
      }

      Inventory var6 = var5.getInventory();
      int var7 = var6.getSelectedSlot();
      int var8 = var7;
      double var9 = a(var6.getItem(var7), var0, var2);
      double var11 = a(var6.getItem(var7), var0, -1);
      int var13 = var3 ? 36 : 9;

      for (int var14 = 0; var14 < var13; var14++) {
         ItemStack var15 = var6.getItem(var14);
         if (var14 < 9 || !ItemLock.a(var14, var15)) {
            double var16 = a(var15, var0, var2);
            var11 = Math.max(var11, a(var15, var0, -1));
            double var18 = var14 < 9 ? 0.0 : -0.5;
            if (var14 != var7 && var16 + var18 > var9 + 0.001) {
               var9 = var16 + var18;
               var8 = var14;
            }
         }
      }

      var4.f_a = var8;
      ItemStack var20 = var6.getItem(var8);
      var4.f_b = !var0.requiresCorrectToolForDrops() || var20.isCorrectToolForDrops(var0);
      var4.f_c = var11 >= 1000.0 && var9 < 1000.0;
      double var21 = a(var20, var0);
      float var17 = var0.getDestroySpeed(f_a.level, var1);
      if (var17 == 0.0F) {
         var4.f_d = 1;
      } else if (var17 > 0.0F) {
         double var22 = var21 / var17 / (var4.f_b ? 30.0 : 100.0);
         var4.f_d = var22 >= 1.0 ? 1 : (int)Math.ceil(1.0 / var22);
      }

      return var4;
   }

   public static double a(ItemStack var0, BlockState var1, int var2) {
      if (var0.isEmpty()) {
         return 1.0 + (var1.requiresCorrectToolForDrops() ? 0.0 : 1000.0);
      }

      if (var2 >= 0 && var0.isDamageableItem() && var0.getMaxDamage() - var0.getDamageValue() <= var2) {
         return -1.0;
      }

      double var3 = a(var0, var1);
      boolean var5 = !var1.requiresCorrectToolForDrops() || var0.isCorrectToolForDrops(var1);
      return var3 + (var5 ? 1000.0 : 0.0) - (var3 <= 1.0 && var0.isDamageableItem() ? 0.5 : 0.0);
   }

   public static double a(ItemStack var0, BlockState var1) {
      if (var0.isEmpty()) {
         return 1.0;
      }

      double var2 = var0.getDestroySpeed(var1);
      if (var2 > 1.0) {
         int var4 = a(var0, Enchantments.EFFICIENCY);
         if (var4 > 0) {
            var2 += var4 * var4 + 1;
         }
      }

      return var2;
   }

   public static int a(ItemStack var0, ResourceKey<Enchantment> var1) {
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

   public static int a() {
      LocalPlayer var0 = f_a.player;
      if (var0 == null) {
         return 2147483647;
      }

      ItemStack var1 = var0.getMainHandItem();
      return var1.isDamageableItem() ? var1.getMaxDamage() - var1.getDamageValue() : 2147483647;
   }

   public static boolean b() {
      LocalPlayer var0 = f_a.player;
      return var0 != null && var0.getInventory().getFreeSlot() == -1;
   }

   public static final class I_a {
      public int f_a;
      public boolean f_b;
      public boolean f_c;
      public int f_d;
   }
}
