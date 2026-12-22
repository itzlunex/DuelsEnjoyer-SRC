package com.duelsenjoyer.client.d.e;

import com.duelsenjoyer.client.e.C_q;
import com.duelsenjoyer.client.g.C_v;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class C_j extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final com.duelsenjoyer.client.e.C_o<List<Item>> f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_j.I_a()
            .b("junk")
            .c("Junk items")
            .d("Items that get thrown out.")
            .a(
               Items.ROTTEN_FLESH,
               Items.POISONOUS_POTATO,
               Items.SPIDER_EYE,
               Items.PUFFERFISH,
               Items.WHEAT_SEEDS,
               Items.BEETROOT_SEEDS,
               Items.PUMPKIN_SEEDS,
               Items.MELON_SEEDS
            )
            .a()
      );
   private final com.duelsenjoyer.client.e.C_n f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("delay")
            .d("Ticks between two thrown stacks, random inside the span.")
            .a(4.0, 6.0)
            .b(0.0, 40.0)
            .c(0.0, 20.0)
            .a("ticks")
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p = this.f_m
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("hotbar").d("Also cleans the hotbar (never the item in your hand).").a(false).a());
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_q = this.f_m
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("only-in-inventory").d("Only throws items while your inventory screen is open.").a(false).a());
   private int f_r;

   public C_j() {
      super(com.duelsenjoyer.client.d.C_a.f_c, "inventory-cleaner", "Automatically throws junk out of your inventory (configurable list).");
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.gameMode != null && !var2.isCreative() && !var2.isSpectator()) {
         if (this.f_r > 0) {
            this.f_r--;
         } else if (C_o.a() && (!this.f_q.get() || this.f_a.gui.screen() != null) && C_v.i()) {
            List var3 = this.f_n.get();
            if (!var3.isEmpty()) {
               int var4 = var2.getInventory().getSelectedSlot();

               for (int var5 = this.f_p.get() ? 0 : 9; var5 <= 35; var5++) {
                  if (var5 != var4) {
                     ItemStack var6 = var2.getInventory().getItem(var5);
                     if (!var6.isEmpty() && var3.contains(var6.getItem()) && C_v.a(var5, 1, ContainerInput.THROW)) {
                        this.f_r = this.f_o.e();
                        return;
                     }
                  }
               }
            }
         }
      }
   }
}
