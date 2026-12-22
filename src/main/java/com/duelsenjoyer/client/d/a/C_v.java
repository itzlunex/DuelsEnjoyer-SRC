package com.duelsenjoyer.client.d.a;

import com.duelsenjoyer.client.mixin.HandledScreenFocusAccessor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public final class C_v extends com.duelsenjoyer.client.d.C_b {
   private final com.duelsenjoyer.client.e.C_o<C_v.I_a> f_m;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private final com.duelsenjoyer.client.e.C_n f_p;
   private long f_q;

   public C_v() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "hover-totem",
         "Hover Totem",
         "With an inventory open, hovering a totem moves it into your offhand (or a hotbar slot if the offhand has one)."
      );
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_m = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("target"))
                     .c("Move to"))
                  .d("Offhand, then hotbar = the offhand first; if it already holds a totem, the hotbar. The other two only use that one place."))
               .a(C_v.I_a.OffhandThenHotbar))
            .a()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("totem-slot")
            .c("Totem slot")
            .d("Hotbar slot (1-9) for hovered totems. 0 = the slot you are holding. When it already has a totem, the totem slots of Auto Totem come next.")
            .a(Integer.valueOf(0))
            .a(0, 9)
            .b(0, 9)
            .a(() -> this.f_m.get() != C_v.I_a.OffhandOnly)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("containers")
            .c("Also in chests")
            .d("Also grab totems you hover in chests, shulkers etc. (not only your own inventory).")
            .a(true)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("delay")
            .c("Delay")
            .d("Pause between two moves (random inside the span), so sweeping over many totems does not move all of them at once.")
            .a(70.0, 110.0)
            .b(0.0, 1000.0)
            .c(0.0, 500.0)
            .a("ms")
            .a()
      );
      this.f_j = false;
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null
         && this.f_a.gameMode != null
         && this.f_a.gui.screen() instanceof AbstractContainerScreen var3
         && !(var3 instanceof CreativeModeInventoryScreen)
         && !var2.isSpectator()) {
         if (System.nanoTime() >= this.f_q && C_al.e() && !C_g.c() && !C_al.h()) {
            AbstractContainerMenu var10 = var3.getMenu();
            if (var10 == var2.containerMenu) {
               Slot var5 = ((HandledScreenFocusAccessor)var3).duelsenjoyer$getFocusedSlot();
               if (var5 != null && var5.hasItem() && C_al.a(var5.getItem()) && var5.mayPickup(var2)) {
                  Inventory var6 = var2.getInventory();
                  boolean var7 = var5.container == var6;
                  if (var7 || this.f_o.get()) {
                     int var8 = var7 ? var5.getContainerSlot() : -1;
                     if (!var7 || var8 != 40 && var8 < 36) {
                        int var9 = this.a(var6, var8);
                        if (var9 >= 0 && C_al.d(var5.index, var9, false)) {
                           this.f_q = System.nanoTime() + (long)(this.f_p.d() * 1000000.0);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int a(Inventory var1, int var2) {
      C_v.I_a var3 = this.f_m.get();
      if (var3 != C_v.I_a.HotbarOnly && !C_al.a(var1.getItem(40))) {
         return 40;
      }

      if (var3 == C_v.I_a.OffhandOnly) {
         return -1;
      }

      if (var2 >= 0 && var2 <= 8 && C_al.a(var2)) {
         return -1;
      }

      int var4 = this.f_n.get();
      int var5 = var4 >= 1 && var4 <= 9 ? var4 - 1 : var1.getSelectedSlot();
      if (var5 != var2 && !C_al.a(var1.getItem(var5))) {
         return var5;
      }

      int var6 = C_al.c();

      for (int var7 = 0; var7 < 9; var7++) {
         if ((var6 & 1 << var7) != 0 && var7 != var2 && !C_al.a(var1.getItem(var7))) {
            return var7;
         }
      }

      return -1;
   }

   public enum I_a {
      OffhandThenHotbar("Offhand, then hotbar"),
      OffhandOnly("Offhand only"),
      HotbarOnly("Hotbar only");

      private final String label;

      I_a(String var3) {
         this.label = var3;
      }

      @Override
      public String toString() {
         return this.label;
      }
   }
}
