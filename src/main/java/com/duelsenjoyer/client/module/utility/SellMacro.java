package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.setting.StringSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class SellMacro extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.createGroup("Menu");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .title("Sell Hotbar Too")
            .name("include-hotbar")
            .description("Also sells items from your hotbar. Off by default so your weapons and tools stay.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .title("Never Sell")
            .name("keep-items")
            .description("These items always stay in your inventory.")
            .defaultValue(Items.TOTEM_OF_UNDYING, Items.ENDER_PEARL, Items.ENCHANTED_GOLDEN_APPLE, Items.GOLDEN_APPLE)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .title("Repeat Automatically")
            .name("loop")
            .description("On: sells again every time your inventory fills up. Off: sells once and turns off.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u;
   private final com.duelsenjoyer.client.setting.Setting<String> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Item> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x;
   private SellMacro.I_a f_y;
   private int f_z;
   private int f_A;
   private int f_B;
   private int f_C;
   private int f_D;
   private int f_E;
   private int f_F;
   private int f_G;
   private int f_H;

   public SellMacro() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "sell-macro",
         "Sells your inventory for you: runs /sell, shift-clicks your items into the sell menu and presses the sell button. Can repeat every time your inventory fills up."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_m;
      com.duelsenjoyer.client.setting.IntSetting.Builder var2 = new com.duelsenjoyer.client.setting.IntSetting.Builder()
         .title("Sell At (stacks)")
         .name("min-stacks")
         .description("With Repeat Automatically on: sells again once at least this many sellable stacks are in your inventory.")
         .defaultValue(Integer.valueOf(18))
         .min(1)
         .sliderRange(1, 36);
      com.duelsenjoyer.client.setting.Setting var3 = this.f_q;
      this.f_r = var1.add(var2.visible(() -> this.f_q.get()).build());
      this.f_s = this.f_m
         .add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .title("Stacks Per Tick")
               .name("moves-per-tick")
               .description("Stacks shift-clicked per tick. Lower it if the server kicks you or items get stuck.")
               .defaultValue(Integer.valueOf(9))
               .min(1)
               .sliderRange(1, 36)
               .build()
         );
      this.f_t = this.f_m
         .add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .title("Menu Settle Time (ticks)")
               .name("click-delay")
               .description("How long the menu has to stay unchanged before it gets clicked (20 ticks = 1 second).")
               .defaultValue(Integer.valueOf(2))
               .min(1)
               .sliderRange(1, 20)
               .build()
         );
      this.f_u = this.f_m
         .add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .title("Time Between Commands (ticks)")
               .name("command-delay")
               .description("Minimum time between two /sell commands (20 ticks = 1 second). Too low and the server kicks you for spam.")
               .defaultValue(Integer.valueOf(40))
               .min(20)
               .sliderRange(20, 200)
               .build()
         );
      this.f_v = this.f_n.add(new StringSetting.Builder().title("Sell Command").name("command").description("Command that opens the sell menu, without /.").defaultValue("sell").build());
      this.f_w = this.f_n
         .add(
            new com.duelsenjoyer.client.setting.ItemSetting.Builder()
               .title("Button Item")
               .name("button-item")
               .description("Item the sell menu uses as the sell button (paper on most servers).")
               .defaultValue(Items.PAPER)
               .build()
         );
      this.f_x = this.f_n
         .add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .title("Sell Button #")
               .name("button-number")
               .description("Which paper is the sell button, counted left to right, top to bottom.")
               .defaultValue(Integer.valueOf(1))
               .min(1)
               .sliderRange(1, 9)
               .build()
         );
      this.f_y = SellMacro.I_a.Idle;
   }

   @Override
   public void onActivate() {
      this.f_D = 0;
      this.f_A = 0;
      this.f_H = -1;
      this.a(SellMacro.I_a.Command);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      if (this.mc.player != null && this.mc.getConnection() != null && this.mc.gameMode != null) {
         if (this.f_A > 0) {
            this.f_A--;
         }

         this.f_z++;
         AbstractContainerMenu var2 = this.a();
         int var3 = var2 == null ? 0 : this.d(var2);
         this.f_C = var3 == this.f_B ? this.f_C + 1 : 0;
         this.f_B = var3;
         boolean var4 = var2 != null && this.f_C >= this.f_t.get();
         switch (this.f_y) {
            case Idle:
               int var5 = this.a((AbstractContainerMenu)null).size();
               this.f_H = Math.min(this.f_H, var5);
               if (var5 >= this.f_r.get() && var5 > this.f_H) {
                  this.a(SellMacro.I_a.Command);
               }
               break;
            case Command:
               if (this.f_A > 0) {
                  return;
               }

               if (this.a((AbstractContainerMenu)null).isEmpty()) {
                  this.a("Nothing to sell.");
                  return;
               }

               this.b();
               String var6 = this.f_v.get().trim();
               this.mc.getConnection().sendCommand(var6.startsWith("/") ? var6.substring(1) : var6);
               this.f_A = this.f_u.get();
               this.a(SellMacro.I_a.WaitMenu);
               break;
            case WaitMenu:
               if (var4) {
                  this.a(SellMacro.I_a.MoveItems);
               } else if (this.f_z >= 60) {
                  this.warning("The sell menu did not open. Trying again.");
                  this.a(SellMacro.I_a.Command);
               }
               break;
            case MoveItems:
               if (var2 == null) {
                  this.a(SellMacro.I_a.Command);
                  return;
               }

               List var7 = this.a(var2);
               if (this.f_z == 1) {
                  this.f_E = var7.size();
               }

               this.f_F = Math.max(0, this.f_E - var7.size());
               int var8 = Math.min(this.f_s.get(), var7.size());

               for (int var12 = 0; var12 < var8; var12++) {
                  this.mc.gameMode.handleContainerInput(var2.containerId, (Integer)var7.get(var12), 0, ContainerInput.QUICK_MOVE, this.mc.player);
               }

               if (var7.isEmpty() || this.f_z > 40) {
                  this.a(SellMacro.I_a.ClickSell);
               }
               break;
            case ClickSell:
               if (!var4) {
                  if (this.f_z >= 60) {
                     this.a(SellMacro.I_a.Command);
                  }

                  return;
               }

               this.f_G = this.a((AbstractContainerMenu)null).size() + this.f_F;
               this.f_F = 0;
               List var9 = this.b(var2);
               int var10 = this.f_x.get() - 1;
               if (var10 >= var9.size()) {
                  this.warning("Could not find paper #%d in the sell menu.", this.f_x.get());
                  this.b();
                  this.toggle();
                  return;
               }

               this.mc.gameMode.handleContainerInput(var2.containerId, (Integer)var9.get(var10), 0, ContainerInput.PICKUP, this.mc.player);
               this.f_D++;
               this.a(SellMacro.I_a.AfterSell);
               break;
            case AfterSell:
               if (this.f_z < 10) {
                  return;
               }

               int var11 = this.a((AbstractContainerMenu)null).size();
               if (var11 == 0) {
                  this.a("Sold everything.");
               } else if (var11 >= this.f_G) {
                  this.a(var11 + " stacks could not be sold (add them to keep-items).");
               } else {
                  this.a(this.a() != null ? SellMacro.I_a.MoveItems : SellMacro.I_a.Command);
               }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.ActionEvent var1) {
      String var2 = var1.c().getString().toLowerCase(Locale.ROOT);
      if ((this.f_y == SellMacro.I_a.ClickSell || this.f_y == SellMacro.I_a.AfterSell || this.f_y == SellMacro.I_a.MoveItems)
         && (var2.contains("nothing to sell") || var2.contains("cannot be sold") || var2.contains("no items"))
         && !OrderFiller.a(var2)) {
         this.a("Server: " + var1.c().getString());
      }
   }

   private void a(String var1) {
      this.b();
      this.f_H = this.a((AbstractContainerMenu)null).size();
      this.a(SellMacro.I_a.Idle);
      if (this.f_q.get()) {
         this.info("%s Waiting for %d stacks to sell again.", var1, this.f_r.get());
      } else {
         this.info("%s (%d sells)", var1, this.f_D);
         this.toggle();
      }
   }

   private List<Integer> a(AbstractContainerMenu var1) {
      ArrayList var2 = new ArrayList();
      int var3 = var1 == null ? 0 : this.c(var1);
      int var4 = this.f_o.get() ? 36 : 27;

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = var5 < 27 ? var5 + 9 : var5 - 27;
         ItemStack var7 = this.mc.player.getInventory().getItem(var6);
         if (!var7.isEmpty() && !this.f_p.get().contains(var7.getItem())) {
            var2.add(var1 == null ? var6 : var3 + var5);
         }
      }

      return var2;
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

   private AbstractContainerMenu a() {
      AbstractContainerMenu var1 = this.mc.player.containerMenu;
      return var1 == this.mc.player.inventoryMenu ? null : var1;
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

      for (int var3 = 0; var3 < var1.slots.size(); var3++) {
         var2 = 31 * var2 + System.identityHashCode(var1.getSlot(var3).getItem());
      }

      return var2;
   }

   private void b() {
      if (this.mc.gui.screen() instanceof AbstractContainerScreen) {
         this.mc.gui.screen().onClose();
      } else if (this.mc.player != null && this.mc.player.containerMenu != this.mc.player.inventoryMenu) {
         this.mc.player.closeContainer();
      }
   }

   private void a(SellMacro.I_a var1) {
      this.f_y = var1;
      this.f_z = 0;
   }

   private enum I_a {
      Idle,
      Command,
      WaitMenu,
      MoveItems,
      ClickSell,
      AfterSell;

      private static SellMacro.I_a[] $values() {
         return new SellMacro.I_a[]{Idle, Command, WaitMenu, MoveItems, ClickSell, AfterSell};
      }
   }
}
