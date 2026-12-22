package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.setting.StringSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class OrderFiller extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.f_f.a("Menu");
   private final com.duelsenjoyer.client.setting.Setting<Item> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.ItemSetting.I_a()
            .c("Item To Deliver")
            .b("item")
            .d("The item you deliver to orders. It has to be in your inventory.")
            .a(Items.AIR)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .c("Stop When Out Of Items")
            .b("stop-when-empty")
            .d("Turns the module off once none of the item is left in your inventory.")
            .a(true)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("Max Deliveries")
            .b("max-runs")
            .d("Turns off after this many deliveries. 0 = no limit.")
            .a(Integer.valueOf(0))
            .a(0)
            .b(0, 100)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("Menu Settle Time (ticks)")
            .b("click-delay")
            .d("How long a menu has to stay unchanged before it gets clicked (20 ticks = 1 second). Raise it if the server lags.")
            .a(Integer.valueOf(2))
            .a(1)
            .b(1, 20)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("Pause After Delivery (ticks)")
            .b("loop-delay")
            .d("Wait after a finished delivery before the next /order (20 ticks = 1 second).")
            .a(Integer.valueOf(5))
            .a(0)
            .b(0, 60)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("Time Between Commands (ticks)")
            .b("command-delay")
            .d("Minimum time between two /order commands (20 ticks = 1 second). Too low and the server kicks you for spam.")
            .a(Integer.valueOf(25))
            .a(20)
            .b(20, 100)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<String> f_u = this.f_n
      .a(
         new StringSetting.I_a()
            .c("Order Command")
            .b("command")
            .d("Command that opens the order list, without /. {item} = item name with spaces (diamond sword), {id} = item id (diamond_sword).")
            .a("order {item}")
            .c()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_v = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("Order Slot")
            .b("order-slot")
            .d("Which slot of the order list gets clicked. 0 = top left, counted left to right.")
            .a(Integer.valueOf(0))
            .a(0)
            .b(0, 53)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Item> f_w = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.ItemSetting.I_a()
            .c("Button Item")
            .b("button-item")
            .d("Item the order menu uses as buttons (paper on most servers).")
            .a(Items.PAPER)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("First Button #")
            .b("first-paper")
            .d("Which button to click first in the order menu, counted left to right, top to bottom.")
            .a(Integer.valueOf(3))
            .a(1)
            .b(1, 9)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_y = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .c("Confirm Button #")
            .b("second-paper")
            .d("Confirm button clicked next. A button that just appeared is preferred; otherwise this position is used.")
            .a(Integer.valueOf(4))
            .a(1)
            .b(1, 9)
            .a()
      );
   private OrderFiller.I_a f_z = OrderFiller.I_a.Command;
   private int f_A;
   private int f_B;
   private int f_C;
   private int f_D;
   private int f_E = -1;
   private int f_F;
   private List<Integer> f_G = new ArrayList<>();
   private int f_H;

   public OrderFiller() {
      super(
         com.duelsenjoyer.client.module.Category.f_a,
         "order-filler",
         "Fills /order requests for you: opens /order for your item, picks the order, clicks through the confirm buttons and repeats until you run out or reach the limit."
      );
   }

   @Override
   public void g() {
      if (this.f_o.get() == Items.AIR) {
         this.c("Select an item first.");
         this.j();
      } else if (this.f_p.get() && this.b() == 0) {
         this.c("You have no %s in your inventory.", this.c());
         this.j();
      } else {
         this.f_H = 0;
         this.f_B = 0;
         this.a(OrderFiller.I_a.Command);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      if (this.f_a.player != null && this.f_a.getConnection() != null && this.f_a.gameMode != null) {
         if (this.f_B > 0) {
            this.f_B--;
         }

         this.f_A++;
         AbstractContainerMenu var2 = this.a();
         int var3 = var2 == null ? 0 : this.d(var2);
         this.f_D = var3 == this.f_C ? this.f_D + 1 : 0;
         this.f_C = var3;
         boolean var4 = var2 != null && this.f_D >= this.f_r.get();
         switch (this.f_z) {
            case Command:
               if (this.f_B > 0) {
                  return;
               }

               if (this.f_H > 0 && this.f_p.get() && this.b() == 0) {
                  this.d();
                  this.a("No %s left after %d deliveries.", this.c(), this.f_H);
                  this.j();
                  return;
               }

               this.d();
               String var5 = BuiltInRegistries.ITEM.getKey(this.f_o.get()).getPath();
               String var6 = this.f_u.get().replace("{item}", var5.replace('_', ' ')).replace("{id}", var5).trim();
               if (var6.startsWith("/")) {
                  var6 = var6.substring(1);
               }

               this.f_a.getConnection().sendCommand(var6);
               this.f_B = this.f_t.get();
               this.a(OrderFiller.I_a.WaitOrders);
               break;
            case WaitOrders:
               int var7 = this.f_v.get();
               if (var4 && var7 < this.c(var2) && !var2.getSlot(var7).getItem().isEmpty()) {
                  this.c(var2, var7);
                  this.a(var2, this.d(var2));
                  this.a(OrderFiller.I_a.WaitDetails);
               } else if (this.f_A >= 60) {
                  this.b("The order menu did not open (or the order slot is empty). Trying again.");
                  this.a(OrderFiller.I_a.Command);
               }
               break;
            case WaitDetails:
               if (var4 && this.b(var2, var3)) {
                  List var10 = this.b(var2);
                  int var9 = this.f_x.get() - 1;
                  if (var9 < var10.size()) {
                     this.f_G = var10;
                     this.c(var2, (Integer)var10.get(var9));
                     this.a(var2, this.d(var2));
                     this.a(OrderFiller.I_a.WaitConfirm);
                     return;
                  }
               }

               if (this.f_A >= 60) {
                  this.b("Could not find paper #%d in the order menu. Trying again.", this.f_x.get());
                  this.a(OrderFiller.I_a.Command);
               }
               break;
            case WaitConfirm:
               if (var4 && this.b(var2, var3)) {
                  int var8 = this.a(var2);
                  if (var8 >= 0) {
                     this.c(var2, var8);
                     this.f_H++;
                     this.a("Delivered to order #%d.", this.f_H);
                     this.a(OrderFiller.I_a.AfterDelivery);
                     return;
                  }
               }

               if (this.f_A >= 60) {
                  this.b("Paper #%d did not appear. Trying again.", this.f_y.get());
                  this.a(OrderFiller.I_a.Command);
               }
               break;
            case AfterDelivery:
               if (this.f_A < Math.max(1, this.f_s.get())) {
                  return;
               }

               if (this.f_q.get() > 0 && this.f_H >= this.f_q.get()) {
                  this.d();
                  this.a("Done: %d deliveries.", this.f_H);
                  this.j();
                  return;
               }

               if (this.f_p.get() && this.b() == 0) {
                  this.d();
                  this.a("No %s left after %d deliveries.", this.c(), this.f_H);
                  this.j();
                  return;
               }

               this.a(OrderFiller.I_a.Command);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.ActionEvent var1) {
      String var2 = var1.c().getString().toLowerCase(Locale.ROOT);
      if (var2.contains("no matching items") && !a(var2)) {
         this.d();
         this.a("No %s left after %d deliveries.", this.c(), this.f_H);
         this.j();
      }
   }

   static boolean a(String var0) {
      ClientPacketListener var1 = Minecraft.getInstance().getConnection();
      if (var1 == null) {
         return false;
      }

      for (PlayerInfo var3 : var1.getOnlinePlayers()) {
         String var4 = var3.getProfile().name();
         if (var4 != null && var4.length() > 2 && var0.contains(var4.toLowerCase(Locale.ROOT))) {
            return true;
         }
      }

      return false;
   }

   private int a(AbstractContainerMenu var1) {
      List<Integer> var2 = this.b(var1);
      if (var1.containerId == this.f_E) {
         for (int var4 : var2) {
            if (!this.f_G.contains(var4)) {
               return var4;
            }
         }
      }

      int var5 = this.f_y.get() - 1;
      return var5 < var2.size() ? (Integer)var2.get(var5) : -1;
   }

   private void a(AbstractContainerMenu var1, int var2) {
      this.f_E = var1.containerId;
      this.f_F = var2;
   }

   private boolean b(AbstractContainerMenu var1, int var2) {
      return var1.containerId != this.f_E || var2 != this.f_F;
   }

   private List<Integer> b(AbstractContainerMenu var1) {
      ArrayList var2 = new ArrayList();
      int var3 = this.c(var1);

      for (int var4 = 0; var4 < var3; var4++) {
         if (var1.getSlot(var4).getItem().is(this.f_w.get())) {
            var2.add(var4);
         }
      }

      return var2;
   }

   private void c(AbstractContainerMenu var1, int var2) {
      this.f_a.gameMode.handleContainerInput(var1.containerId, var2, 0, ContainerInput.PICKUP, this.f_a.player);
   }

   private AbstractContainerMenu a() {
      AbstractContainerMenu var1 = this.f_a.player.containerMenu;
      return var1 == this.f_a.player.inventoryMenu ? null : var1;
   }

   private int c(AbstractContainerMenu var1) {
      int var2;
      if (var1 instanceof ChestMenu var3) {
         var2 = Math.min(var3.getRowCount() * 9, var1.slots.size());
      } else {
         var2 = Math.max(0, var1.slots.size() - 36);
      }

      return var2;
   }

   private int d(AbstractContainerMenu var1) {
      int var2 = var1.containerId;
      int var3 = this.c(var1);

      for (int var4 = 0; var4 < var3; var4++) {
         var2 = 31 * var2 + System.identityHashCode(var1.getSlot(var4).getItem());
      }

      return var2;
   }

   private int b() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.f_a.player.getInventory().getContainerSize(); var2++) {
         ItemStack var3 = this.f_a.player.getInventory().getItem(var2);
         if (var3.is(this.f_o.get())) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   private String c() {
      return BuiltInRegistries.ITEM.getKey(this.f_o.get()).getPath().replace('_', ' ');
   }

   private void d() {
      if (this.f_a.gui.screen() instanceof AbstractContainerScreen) {
         this.f_a.gui.screen().onClose();
      } else if (this.f_a.player.containerMenu != this.f_a.player.inventoryMenu) {
         this.f_a.player.closeContainer();
      }
   }

   private void a(OrderFiller.I_a var1) {
      this.f_z = var1;
      this.f_A = 0;
   }

   private enum I_a {
      Command,
      WaitOrders,
      WaitDetails,
      WaitConfirm,
      AfterDelivery;

      private static OrderFiller.I_a[] $values() {
         return new OrderFiller.I_a[]{Command, WaitOrders, WaitDetails, WaitConfirm, AfterDelivery};
      }
   }
}
