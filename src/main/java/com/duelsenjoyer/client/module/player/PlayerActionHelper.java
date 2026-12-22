package com.duelsenjoyer.client.module.player;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

final class PlayerActionHelper {
   private PlayerActionHelper() {
   }

   static boolean a(KeyMapping var0) {
      Minecraft var1 = Minecraft.getInstance();
      Key var2 = KeyMappingHelper.getBoundKeyOf(var0);
      if (var2 != null && var2.getValue() != InputConstants.UNKNOWN.getValue()) {
         long var3 = var1.getWindow().handle();
         if (var2.getType() == Type.MOUSE) {
            return com.duelsenjoyer.client.util.EntityUtil.b(var2.getValue());
         } else {
            return var2.getType() == Type.KEYBOARD ? com.duelsenjoyer.client.util.EntityUtil.a(var2.getValue()) : false;
         }
      } else {
         return false;
      }
   }

   static int a(ItemStack var0, ResourceKey<Enchantment> var1) {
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

   static boolean a() {
      Screen var0 = Minecraft.getInstance().gui.screen();
      return var0 == null || var0 instanceof InventoryScreen;
   }

   static int a(ItemStack var0) {
      return var0.isDamageableItem() ? var0.getMaxDamage() - var0.getDamageValue() : 2147483647;
   }
}
