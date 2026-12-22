package com.duelsenjoyer.client.d.e;

import com.duelsenjoyer.client.e.C_q;
import com.duelsenjoyer.client.g.C_v;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class C_d extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final com.duelsenjoyer.client.e.C_o<Integer> f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("threshold")
            .c("Refill below %")
            .d("Refills a stack once it has less than this % of its max size left (64 blocks at 25% = below 16).")
            .a(Integer.valueOf(25))
            .a(1, 99)
            .b(5, 95)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("refill-empty")
            .d("When the last item of a hotbar slot is used up (or a totem pops), puts the same item there again. Works for unstackable items too.")
            .a(true)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("offhand")
            .d("Also refills your offhand stack. Leave off if Auto Totem or other offhand modules manage your offhand.")
            .a(false)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_n f_q = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("delay")
            .d("Ticks between two refills, random inside the span.")
            .a(2.0, 3.0)
            .b(0.0, 20.0)
            .c(0.0, 10.0)
            .a("ticks")
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<List<Item>> f_r = this.f_m
      .a(new com.duelsenjoyer.client.e.C_j.I_a().b("blacklist").c("Ignore items").d("Items that are never refilled.").a());
   private final Item[] f_s = new Item[10];
   private int f_t;

   public C_d() {
      super(
         com.duelsenjoyer.client.d.C_a.f_c,
         "auto-replenish",
         "Refills your hotbar from the inventory: low stacks are topped up and used-up slots get the same item again."
      );
   }

   @Override
   public void g() {
      Arrays.fill(this.f_s, null);
      this.f_t = 0;
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.gameMode != null && !var2.isCreative()) {
         Inventory var3 = var2.getInventory();
         boolean var4 = this.f_t <= 0 && C_o.a() && C_v.i();
         if (this.f_t > 0) {
            this.f_t--;
         }

         for (int var5 = 0; var5 < 10 && (var5 != 9 || this.f_p.get()); var5++) {
            byte var6 = (byte)(var5 == 9 ? 40 : var5);
            ItemStack var7 = var3.getItem(var6);
            boolean var8 = C_l.a(var6, var7);
            Item var9 = this.f_s[var5];
            this.f_s[var5] = !var7.isEmpty() ? var7.getItem() : (this.f_a.gui.screen() == null ? var9 : null);
            if (var4 && !var8) {
               if (var7.isEmpty()) {
                  if (var9 != null && this.f_a.gui.screen() == null && this.f_o.get() && !this.f_r.get().contains(var9) && !var2.isUsingItem()) {
                     int var10 = this.a(var3, var9, null);
                     this.f_s[var5] = null;
                     if (var10 != -1 && C_v.a(var10, var6 == 40 ? 40 : var6, ContainerInput.SWAP)) {
                        this.f_t = this.f_q.e();
                        return;
                     }
                  }
               } else if (var7.isStackable()
                  && !this.f_r.get().contains(var7.getItem())
                  && var7.getCount() * 100 < var7.getMaxStackSize() * this.f_n.get()
                  && (!var2.isUsingItem() || var6 != var3.getSelectedSlot() && var6 != 40)) {
                  int var11 = this.a(var3, var7.getItem(), var7);
                  if (var11 != -1 && this.a(var11, var6)) {
                     this.f_t = this.f_q.e();
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean a(int var1, int var2) {
      if (C_v.f_b.a() >= 3 && C_v.b(var1) >= 0 && C_v.b(var2) >= 0) {
         C_v.a(var1, 0, ContainerInput.PICKUP);
         C_v.a(var2, 0, ContainerInput.PICKUP);
         if (!C_v.i()) {
            C_v.a(var1, 0, ContainerInput.PICKUP);
         }

         return true;
      } else {
         return false;
      }
   }

   private int a(Inventory var1, Item var2, ItemStack var3) {
      int var4 = -1;
      int var5 = 0;

      for (int var6 = 9; var6 <= 35; var6++) {
         ItemStack var7 = var1.getItem(var6);
         if (!var7.isEmpty()
            && var7.getItem() == var2
            && !C_l.a(var6, var7)
            && (var3 == null || ItemStack.isSameItemSameComponents(var7, var3))
            && var7.getCount() > var5) {
            var5 = var7.getCount();
            var4 = var6;
         }
      }

      return var4;
   }
}
