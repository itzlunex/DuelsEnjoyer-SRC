package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.InventoryUtil;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.equipment.Equippable;

public final class AutoArmor extends com.duelsenjoyer.client.module.Module {
   private static final EquipmentSlot[] f_m = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<AutoArmor.I_a> f_o = this.f_n
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("prefer"))
                  .description("Which enchantment counts more when two pieces are otherwise similar. Blast Protection is better against crystals and anchors."))
               .defaultValue(AutoArmor.I_a.Protection))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("keep-elytra").description("Never replaces an elytra you are wearing with a chestplate.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("skip-binding")
            .title("Skip Curse of Binding")
            .description("Never puts on pieces with Curse of Binding (you could not take them off again).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_r = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Ticks between two armour changes, random inside the span.")
            .defaultValue(2.0, 3.0)
            .range(0.0, 20.0)
            .sliderRange(0.0, 10.0)
            .unit("ticks")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-in-inventory")
            .description("Only changes armour while your inventory screen is open (looks more legit).")
            .defaultValue(false)
            .build()
      );
   private int f_t;

   public AutoArmor() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "auto-armor",
         "Automatically wears the best armour from your inventory (armour value, toughness and protection enchantments)."
      );
   }

   @Override
   public void onActivate() {
      this.f_t = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.gameMode != null && !var2.isCreative() && !var2.isSpectator()) {
         if (this.f_t > 0) {
            this.f_t--;
         } else if (PlayerActionHelper.a() && (!this.f_s.get() || this.mc.gui.screen() != null) && InventoryUtil.i()) {
            for (EquipmentSlot var6 : f_m) {
               ItemStack var7 = var2.getItemBySlot(var6);
               if ((var7.isEmpty() || PlayerActionHelper.a(var7, Enchantments.BINDING_CURSE) <= 0)
                  && !ItemLock.a(36 + var6.getIndex(), var7)
                  && (var6 != EquipmentSlot.CHEST || !this.f_p.get() || !var7.has(DataComponents.GLIDER))) {
                  double var8 = var7.isEmpty() ? 0.0 : Math.max(0.0, this.a(var7, var6));
                  int var10 = -1;
                  double var11 = var8;

                  for (int var13 = 0; var13 <= 35; var13++) {
                     ItemStack var14 = var2.getInventory().getItem(var13);
                     if (!var14.isEmpty() && !ItemLock.a(var13, var14)) {
                        double var15 = this.a(var14, var6);
                        if (var15 > var11 + 0.001) {
                           var11 = var15;
                           var10 = var13;
                        }
                     }
                  }

                  if (var10 != -1 && this.a(var10, 36 + var6.getIndex(), var7.isEmpty())) {
                     this.f_t = this.f_r.randomInt();
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean a(int var1, int var2, boolean var3) {
      if (InventoryUtil.f_b.a() >= (var3 ? 2 : 3) && InventoryUtil.b(var1) >= 0 && InventoryUtil.b(var2) >= 0) {
         InventoryUtil.a(var1, 0, ContainerInput.PICKUP);
         InventoryUtil.a(var2, 0, ContainerInput.PICKUP);
         if (!var3) {
            InventoryUtil.a(var1, 0, ContainerInput.PICKUP);
         }

         return true;
      } else {
         return false;
      }
   }

   private double a(ItemStack var1, EquipmentSlot var2) {
      Equippable var3 = (Equippable)var1.get(DataComponents.EQUIPPABLE);
      if (var3 == null || var3.slot() != var2) {
         return -1.0;
      }

      if (this.f_q.get() && PlayerActionHelper.a(var1, Enchantments.BINDING_CURSE) > 0) {
         return -1.0;
      }

      if (var1.has(DataComponents.GLIDER)) {
         return var1.nextDamageWillBreak() ? -1.0 : 0.5;
      }

      ItemAttributeModifiers var4 = (ItemAttributeModifiers)var1.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
      double var5 = var4.compute(Attributes.ARMOR, 0.0, var2);
      double var7 = var4.compute(Attributes.ARMOR_TOUGHNESS, 0.0, var2);
      if (var5 <= 0.0) {
         return -1.0;
      }

      int var9 = PlayerActionHelper.a(var1, Enchantments.PROTECTION);
      int var10 = PlayerActionHelper.a(var1, Enchantments.BLAST_PROTECTION);
      boolean var11 = this.f_o.get() == AutoArmor.I_a.BlastProtection;
      double var12 = var5 * 10.0
         + var7 * 5.0
         + var9 * (var11 ? 2.0 : 4.0)
         + var10 * (var11 ? 5.0 : 1.5)
         + PlayerActionHelper.a(var1, Enchantments.UNBREAKING) * 0.1
         + PlayerActionHelper.a(var1, Enchantments.MENDING) * 0.2;
      if (var1.isDamageableItem()) {
         var12 += 0.5 * (1.0 - (double)var1.getDamageValue() / Math.max(1, var1.getMaxDamage()));
      }

      return var12;
   }

   public enum I_a {
      Protection,
      BlastProtection;
   }
}
