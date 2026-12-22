package com.duelsenjoyer.client.module.combat;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlocksAttacks;

public final class CombatHelper {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static Object f_b;
   private static boolean f_c;

   private CombatHelper() {
   }

   private static boolean c() {
      Key var0 = KeyMappingHelper.getBoundKeyOf(f_a.options.keyUse);
      if (var0 == null || var0.getValue() == InputConstants.UNKNOWN.getValue()) {
         return false;
      } else {
         return var0.getType() == Type.MOUSE
            ? com.duelsenjoyer.client.util.EntityUtil.b(var0.getValue())
            : var0.getType() == Type.KEYBOARD && com.duelsenjoyer.client.util.EntityUtil.a(var0.getValue());
      }
   }

   public static boolean a(ItemStack var0) {
      return !var0.isEmpty() && var0.has(DataComponents.BLOCKS_ATTACKS);
   }

   public static boolean b(ItemStack var0) {
      return a(var0) && f_a.player != null && !f_a.player.getCooldowns().isOnCooldown(var0);
   }

   public static int c(ItemStack var0) {
      BlocksAttacks var1 = var0.isEmpty() ? null : (BlocksAttacks)var0.get(DataComponents.BLOCKS_ATTACKS);
      return var1 == null ? 5 : var1.blockDelayTicks();
   }

   public static boolean a() {
      return f_b != null;
   }

   public static boolean a(Object var0) {
      return f_b == var0 && var0 != null;
   }

   public static boolean b() {
      if (f_b != null && !f_c) {
         LocalPlayer var0 = f_a.player;
         return var0 != null && var0.isUsingItem() && a(var0.getUseItem());
      } else {
         return false;
      }
   }

   public static boolean a(InteractionHand var0) {
      LocalPlayer var1 = f_a.player;
      return var1 != null && var1.isUsingItem() && var1.getUsedItemHand() == var0 && a(var1.getUseItem());
   }

   public static boolean a(Object var0, InteractionHand var1, boolean var2, float var3, float var4) {
      LocalPlayer var5 = f_a.player;
      if (var5 == null || f_a.gameMode == null || var0 == null) {
         return false;
      }

      if (a(var1)) {
         if (f_b == null) {
            f_b = var0;
         }

         return true;
      } else {
         ItemStack var6 = var5.getItemInHand(var1);
         if (!b(var6)) {
            return false;
         }

         if (var5.isUsingItem()) {
            f_c = true;

            try {
               f_a.gameMode.releaseUsingItem(var5);
            } finally {
               f_c = false;
            }
         }

         f_b = var0;
         Runnable var7 = () -> f_a.gameMode.useItem(var5, var1);
         if (var2) {
            com.duelsenjoyer.client.util.RotationUtil.b(var3, var4, var7);
         } else {
            var7.run();
         }

         if (!a(var1)) {
            f_b = null;
            return false;
         } else {
            return true;
         }
      }
   }

   public static void b(Object var0) {
      if (f_b == var0 && var0 != null) {
         f_b = null;
         LocalPlayer var1 = f_a.player;
         if (var1 != null && f_a.gameMode != null && var1.isUsingItem() && a(var1.getUseItem())) {
            if (f_a.gui.screen() != null || !c()) {
               f_c = true;

               try {
                  f_a.gameMode.releaseUsingItem(var1);
               } finally {
                  f_c = false;
               }
            }
         }
      }
   }
}
