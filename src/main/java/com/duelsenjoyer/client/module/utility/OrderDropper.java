package com.duelsenjoyer.client.module.utility;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;

public class OrderDropper extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<OrderDropper.I_a> f_n = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .title("What To Click"))
                     .name("target"))
                  .description(
                     "Menu: clicks the dropper item in any open menu. Block: right-clicks the dropper block in your crosshair (only while no menu is open). Both: whichever is there."
                  ))
               .defaultValue(OrderDropper.I_a.Menu))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .title("Wait Between Clicks (ms)")
            .name("delay-ms")
            .description("Pause between two clicks in milliseconds (1000 ms = 1 second). 0 = every tick.")
            .defaultValue(Integer.valueOf(100))
            .min(0)
            .sliderRange(0, 1000)
            .build()
      );
   private long f_p;

   public OrderDropper() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "order-dropper",
         "Keeps clicking a dropper for you: the dropper item in an open menu, the dropper block you are looking at, or both. Waits the set time between clicks."
      );
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      if (this.mc.player != null && this.mc.gameMode != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.f_p >= this.f_o.get().intValue()) {
            OrderDropper.I_a var4 = this.f_n.get();
            AbstractContainerMenu var5 = this.mc.player.containerMenu;
            if (var4 != OrderDropper.I_a.Block && var5 != this.mc.player.inventoryMenu) {
               int var6 = this.a(var5);
               if (var6 >= 0) {
                  this.mc.gameMode.handleContainerInput(var5.containerId, var6, 0, ContainerInput.PICKUP, this.mc.player);
                  this.f_p = var2;
                  return;
               }
            }

            if (var4 != OrderDropper.I_a.Menu
               && this.mc.gui.screen() == null
               && this.mc.hitResult instanceof BlockHitResult var7
               && this.mc.level.getBlockState(var7.getBlockPos()).getBlock().toString().contains("dropper")) {
               this.mc.gameMode.useItemOn(this.mc.player, InteractionHand.MAIN_HAND, var7);
               com.duelsenjoyer.client.util.EntityUtil.a(this.mc.player, InteractionHand.MAIN_HAND);
               this.f_p = var2;
            }
         }
      }
   }

   private int a(AbstractContainerMenu var1) {
      int var2;
      if (var1 instanceof ChestMenu var3) {
         var2 = Math.min(var3.getRowCount() * 9, var1.slots.size());
      } else {
         var2 = Math.max(0, var1.slots.size() - 36);
      }

      int var5 = var2;

      for (int var4 = 0; var4 < var5; var4++) {
         if (var1.getSlot(var4).getItem().getItem().toString().contains("dropper")) {
            return var4;
         }
      }

      return -1;
   }

   public enum I_a {
      Menu,
      Block,
      Both;

      private static OrderDropper.I_a[] $values() {
         return new OrderDropper.I_a[]{Menu, Block, Both};
      }
   }
}
