package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ChestStealer extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.RangeSetting f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("delay")
            .d("Ticks between two items (20 = 1 second), random inside the span. 0 = several per tick.")
            .a(2.0, 3.0)
            .b(0.0, 20.0)
            .c(0.0, 10.0)
            .a("ticks")
            .a()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("start-delay")
            .d("Ticks to wait after the container opened (gives the server time to send its contents), random inside the span.")
            .a(3.0, 5.0)
            .b(0.0, 20.0)
            .c(0.0, 10.0)
            .a("ticks")
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("auto-close")
            .d("Closes the container when there is nothing left to take (or your inventory is full).")
            .a(true)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("skip-custom-titles")
            .c("Skip server menus")
            .d("Ignores containers with a custom title: server menus (kits, shops, warps) and renamed chests. Prevents clicking menu buttons by accident.")
            .a(true)
            .a()
      );
   private final SettingGroup f_r = this.f_f.a("Items");
   private final com.duelsenjoyer.client.setting.Setting<ChestStealer.I_a> f_s = this.f_r
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("filter"))
                  .d("All = take everything. Whitelist = only the listed items. Blacklist = everything except the listed items."))
               .a(ChestStealer.I_a.All))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_t = this.f_r
      .a(new com.duelsenjoyer.client.setting.ItemListSetting.I_a().b("items").d("Items for the whitelist / blacklist.").a(() -> this.f_s.get() != ChestStealer.I_a.All).a());
   private final SettingGroup f_u = this.f_f.a("Containers");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_u
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("chests").d("Chests, trapped chests, barrels, ender chests, minecarts with chests.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_u.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("shulker-boxes").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x = this.f_u.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("hoppers").a(false).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y = this.f_u
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("dispensers").c("Dispensers / droppers").a(false).a());
   private int f_z = -1;
   private int f_A;

   public ChestStealer() {
      super(
         com.duelsenjoyer.client.module.Category.f_c,
         "chest-stealer",
         "Takes everything (or only the items you choose) out of a container you open, with a configurable delay."
      );
   }

   @Override
   public void g() {
      this.f_z = -1;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.gameMode != null && this.f_a.gui.screen() instanceof AbstractContainerScreen var3) {
         AbstractContainerMenu var11 = var2.containerMenu;
         if (var11 != var2.inventoryMenu && this.a(var11) && (!this.f_q.get() || a(var3.getTitle()))) {
            if (var11.containerId != this.f_z) {
               this.f_z = var11.containerId;
               this.f_A = this.f_o.e();
            }

            if (this.f_A > 0) {
               this.f_A--;
            } else if (var11.getCarried().isEmpty()) {
               int var5 = this.f_n.c() < 0.5 ? 4 : 1;
               Inventory var6 = var2.getInventory();
               boolean var7 = false;

               for (Slot var9 : var11.slots) {
                  if (var9.container != var6) {
                     ItemStack var10 = var9.getItem();
                     if (!var10.isEmpty() && this.a(var10) && a(var6, var10)) {
                        var7 = true;
                        if (var5 <= 0) {
                           break;
                        }

                        this.f_a.gameMode.handleContainerInput(var11.containerId, var9.index, 0, ContainerInput.QUICK_MOVE, var2);
                        var5--;
                     }
                  }
               }

               if (!var7 && var5 > 0) {
                  if (this.f_p.get()) {
                     var2.closeContainer();
                  }

                  this.f_z = -1;
               } else {
                  this.f_A = this.f_n.e();
               }
            }
         } else {
            this.f_z = -1;
         }
      } else {
         this.f_z = -1;
      }
   }

   private boolean a(AbstractContainerMenu var1) {
      if (var1 instanceof ChestMenu) {
         return this.f_v.get();
      } else if (var1 instanceof ShulkerBoxMenu) {
         return this.f_w.get();
      } else if (var1 instanceof HopperMenu) {
         return this.f_x.get();
      } else {
         return var1 instanceof DispenserMenu ? this.f_y.get() : false;
      }
   }

   private boolean a(ItemStack var1) {
      return switch ((ChestStealer.I_a)this.f_s.get()) {
         case All -> true;
         case Whitelist -> this.f_t.get().contains(var1.getItem());
         case Blacklist -> !this.f_t.get().contains(var1.getItem());
      };
   }

   private static boolean a(Component var0) {
      return var0.getContents() instanceof TranslatableContents var1
         && (var1.getKey().startsWith("container.") || var1.getKey().startsWith("entity.minecraft."))
         && var0.getSiblings().isEmpty();
   }

   private static boolean a(Inventory var0, ItemStack var1) {
      for (int var2 = 0; var2 <= 35; var2++) {
         ItemStack var3 = var0.getItem(var2);
         if (var3.isEmpty()) {
            return true;
         }

         if (var3.getCount() < var3.getMaxStackSize() && ItemStack.isSameItemSameComponents(var3, var1)) {
            return true;
         }
      }

      return false;
   }

   public enum I_a {
      All,
      Whitelist,
      Blacklist;
   }
}
