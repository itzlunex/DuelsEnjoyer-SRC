package com.duelsenjoyer.client.d.a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class C_ac extends com.duelsenjoyer.client.d.C_b {
   private static C_ac f_m;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p;

   public C_ac() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "offhand-use",
         "Offhand Use",
         "Hit while you use your offhand: shield held up, eating a gapple or drinking from the offhand no longer blocks your attacks (vanilla throws those clicks away)."
      );
      f_m = this;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("while-blocking").c("While Blocking").d("Attack while a shield in your offhand is up.").a(true).a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("while-eating")
            .c("While Eating / Drinking")
            .d("Attack while you eat or drink something from your offhand (gapple, potion).")
            .a(true)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("other-items")
            .c("Other Offhand Items")
            .d("Attack while using any other offhand item (bow, crossbow, trident, spyglass...).")
            .a(false)
            .a()
      );
      this.f_j = false;
   }

   private static C_ac a() {
      C_ac var0 = f_m;
      return var0 != null ? var0 : com.duelsenjoyer.client.d.C_c.a().a(C_ac.class);
   }

   public static boolean a(LocalPlayer var0) {
      C_ac var1 = a();
      if (var1 != null && var1.i() && var0 != null && var0.isUsingItem() && var0.getUsedItemHand() == InteractionHand.OFF_HAND) {
         ItemStack var2 = var0.getUseItem();
         if (var2.isEmpty()) {
            return false;
         } else if (var2.has(DataComponents.BLOCKS_ATTACKS)) {
            return var1.f_n.get();
         } else {
            return var2.has(DataComponents.CONSUMABLE) ? var1.f_o.get() : var1.f_p.get();
         }
      } else {
         return false;
      }
   }

   public static boolean b(LocalPlayer var0) {
      return var0 != null && var0.isUsingItem() && !a(var0);
   }

   public static boolean a(HitResult var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0.getType() != Type.BLOCK ? true : C_aq.a(var0) != null || C_ao.b(var0) != null || com.duelsenjoyer.client.d.b.C_e.a(var0) != null;
      }
   }
}
