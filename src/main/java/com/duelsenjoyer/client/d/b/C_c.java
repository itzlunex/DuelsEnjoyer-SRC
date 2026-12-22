package com.duelsenjoyer.client.d.b;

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

public final class C_c extends com.duelsenjoyer.client.d.C_b {
   private static C_c f_m;
   private final com.duelsenjoyer.client.e.C_q f_n = this.f_f.a();
   private final com.duelsenjoyer.client.e.C_o<List<Item>> f_o = this.f_n
      .a(new com.duelsenjoyer.client.e.C_j.I_a().b("items").c("Protected Items").d("These items are never put onto an armor stand.").a(Items.ELYTRA).a());
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p = this.f_n
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("all-armor")
            .c("All Armor Pieces")
            .d("Also protects every helmet, chestplate, leggings and boots (and anything else you can wear).")
            .a(false)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_q = this.f_n
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("heads").c("Heads And Pumpkins").d("Also protects mob/player heads and carved pumpkins.").a(false).a());
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_r = this.f_n
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("totems")
            .c("Totems")
            .d("Also protects totems of undying (an armor stand takes them into its hand).")
            .a(true)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_s = this.f_n
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("allow-while-sneaking")
            .c("Allow While Sneaking")
            .d("While you sneak you can put items on armor stands as usual.")
            .a(false)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_t = this.f_n
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("show-message")
            .c("Show Message")
            .d("Shows a short note above the hotbar when a click was blocked.")
            .a(true)
            .a()
      );
   private long f_u;

   public C_c() {
      super(
         com.duelsenjoyer.client.d.C_a.f_a,
         "anti-armorstand",
         "Anti Armor Stand",
         "Never puts your elytra (or other chosen items) onto an armor stand by accident."
      );
      this.f_j = false;
      f_m = this;
   }

   private static C_c a() {
      C_c var0 = f_m;
      return var0 != null && var0.i() ? var0 : null;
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
      C_c var1 = a();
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
      C_c var3 = a();
      Minecraft var4 = Minecraft.getInstance();
      return var3 != null && var0 != null && var0 == var4.player && var1 instanceof ArmorStand && !var3.a(var0) ? var3.a(var0.getItemInHand(var2)) : false;
   }

   private void b(ItemStack var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_t.get() && this.f_a.gui != null && var2 - this.f_u >= 800L) {
         this.f_u = var2;
         this.f_a
            .gui
            .hud
            .setOverlayMessage(
               Component.literal(com.duelsenjoyer.client.C_e.a("Anti Armor Stand: kept your %s", var1.getHoverName().getString()))
                  .withStyle(ChatFormatting.GOLD),
               false
            );
      }
   }
}
