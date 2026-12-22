package com.duelsenjoyer.client.module.utility;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public final class AntiArmorstand extends com.duelsenjoyer.client.module.Module {
   private static AntiArmorstand f_m;
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_o = this.f_n
      .add(new com.duelsenjoyer.client.setting.ItemListSetting.Builder().name("items").title("Protected Items").description("These items are never put onto an armor stand.").defaultValue(Items.ELYTRA).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("all-armor")
            .title("All Armor Pieces")
            .description("Also protects every helmet, chestplate, leggings and boots (and anything else you can wear).")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("heads").title("Heads And Pumpkins").description("Also protects mob/player heads and carved pumpkins.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("totems")
            .title("Totems")
            .description("Also protects totems of undying (an armor stand takes them into its hand).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("allow-while-sneaking")
            .title("Allow While Sneaking")
            .description("While you sneak you can put items on armor stands as usual.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-message")
            .title("Show Message")
            .description("Shows a short note above the hotbar when a click was blocked.")
            .defaultValue(true)
            .build()
      );
   private long f_u;

   public AntiArmorstand() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "anti-armorstand",
         "Anti Armor Stand",
         "Never puts your elytra (or other chosen items) onto an armor stand by accident."
      );
      this.chatFeedback = false;
      f_m = this;
   }

   private static AntiArmorstand a() {
      AntiArmorstand var0 = f_m;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   private boolean a(ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      }

      if (this.f_o.get().contains(var1.getItem())) {
         return true;
      }

      if (this.f_r.get() && var1.is(Items.TOTEM_OF_UNDYING)) {
         return true;
      }

      boolean var2 = var1.is(Items.CARVED_PUMPKIN) || var1.getItem() instanceof BlockItem var3 && var3.getBlock() instanceof AbstractSkullBlock;
      if (var2) {
         return this.f_q.get();
      }

      if (!this.f_p.get()) {
         return false;
      }

      Equippable var5 = (Equippable)var1.get(DataComponents.EQUIPPABLE);
      return var5 != null && var5.slot().isArmor();
   }

   private boolean a(Player var1) {
      return this.f_s.get() && var1.isShiftKeyDown();
   }

   public static boolean a(HitResult var0) {
      AntiArmorstand var1 = a();
      Minecraft var2 = Minecraft.getInstance();
      LocalPlayer var3 = var2.player;
      if (var1 != null && var3 != null && var0 instanceof EntityHitResult var4 && var4.getEntity() instanceof ArmorStand && !var1.a(var3)) {
         ItemStack var5 = var1.a(var3.getMainHandItem()) ? var3.getMainHandItem() : (var1.a(var3.getOffhandItem()) ? var3.getOffhandItem() : null);
         if (var5 == null) {
            return false;
         }

         var1.b(var5);
         return true;
      } else {
         return false;
      }
   }

   public static boolean a(Player var0, Entity var1, InteractionHand var2) {
      AntiArmorstand var3 = a();
      Minecraft var4 = Minecraft.getInstance();
      return var3 != null && var0 != null && var0 == var4.player && var1 instanceof ArmorStand && !var3.a(var0) ? var3.a(var0.getItemInHand(var2)) : false;
   }

   private void b(ItemStack var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_t.get() && this.mc.gui != null && var2 - this.f_u >= 800L) {
         this.f_u = var2;
         this.mc
            .gui
            .hud
            .setOverlayMessage(
               Component.literal(com.duelsenjoyer.client.Lang.a("Anti Armor Stand: kept your %s", var1.getHoverName().getString()))
                  .withStyle(ChatFormatting.GOLD),
               false
            );
      }
   }
}
