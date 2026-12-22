package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.InventoryUtil;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class InventoryCleaner extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("junk")
            .title("Junk items")
            .description("Items that get thrown out.")
            .defaultValue(
               Items.ROTTEN_FLESH,
               Items.POISONOUS_POTATO,
               Items.SPIDER_EYE,
               Items.PUFFERFISH,
               Items.WHEAT_SEEDS,
               Items.BEETROOT_SEEDS,
               Items.PUMPKIN_SEEDS,
               Items.MELON_SEEDS
            )
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Ticks between two thrown stacks, random inside the span.")
            .defaultValue(4.0, 6.0)
            .range(0.0, 40.0)
            .sliderRange(0.0, 20.0)
            .unit("ticks")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hotbar").description("Also cleans the hotbar (never the item in your hand).").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-in-inventory").description("Only throws items while your inventory screen is open.").defaultValue(false).build());
   private int f_r;

   public InventoryCleaner() {
      super(com.duelsenjoyer.client.module.Category.PLAYER, "inventory-cleaner", "Automatically throws junk out of your inventory (configurable list).");
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.gameMode != null && !var2.isCreative() && !var2.isSpectator()) {
         if (this.f_r > 0) {
            this.f_r--;
         } else if (PlayerActionHelper.a() && (!this.f_q.get() || this.mc.gui.screen() != null) && InventoryUtil.i()) {
            List var3 = this.f_n.get();
            if (!var3.isEmpty()) {
               int var4 = var2.getInventory().getSelectedSlot();

               for (int var5 = this.f_p.get() ? 0 : 9; var5 <= 35; var5++) {
                  if (var5 != var4) {
                     ItemStack var6 = var2.getInventory().getItem(var5);
                     if (!var6.isEmpty() && var3.contains(var6.getItem()) && InventoryUtil.a(var5, 1, ContainerInput.THROW)) {
                        this.f_r = this.f_o.randomInt();
                        return;
                     }
                  }
               }
            }
         }
      }
   }
}
