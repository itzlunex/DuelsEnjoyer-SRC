package com.duelsenjoyer.client.module.combat;

import com.duelsenjoyer.client.mixin.HandledScreenFocusAccessor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public final class HoverTotem extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<HoverTotem.I_a> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.RangeSetting f_p;
   private long f_q;

   public HoverTotem() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "hover-totem",
         "Hover Totem",
         "With an inventory open, hovering a totem moves it into your offhand (or a hotbar slot if the offhand has one)."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("target"))
                     .title("Move to"))
                  .description("Offhand, then hotbar = the offhand first; if it already holds a totem, the hotbar. The other two only use that one place."))
               .defaultValue(HoverTotem.I_a.OffhandThenHotbar))
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("totem-slot")
            .title("Totem slot")
            .description("Hotbar slot (1-9) for hovered totems. 0 = the slot you are holding. When it already has a totem, the totem slots of Auto Totem come next.")
            .defaultValue(Integer.valueOf(0))
            .range(0, 9)
            .sliderRange(0, 9)
            .visible(() -> this.f_m.get() != HoverTotem.I_a.OffhandOnly)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("containers")
            .title("Also in chests")
            .description("Also grab totems you hover in chests, shulkers etc. (not only your own inventory).")
            .defaultValue(true)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Delay")
            .description("Pause between two moves (random inside the span), so sweeping over many totems does not move all of them at once.")
            .defaultValue(70.0, 110.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .build()
      );
      this.chatFeedback = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.gameMode != null
         && this.mc.gui.screen() instanceof AbstractContainerScreen var3
         && !(var3 instanceof CreativeModeInventoryScreen)
         && !var2.isSpectator()) {
         if (System.nanoTime() >= this.f_q && MaceHelper.e() && !AutoInventoryTotem.c() && !MaceHelper.h()) {
            AbstractContainerMenu var10 = var3.getMenu();
            if (var10 == var2.containerMenu) {
               Slot var5 = ((HandledScreenFocusAccessor)var3).duelsenjoyer$getFocusedSlot();
               if (var5 != null && var5.hasItem() && MaceHelper.a(var5.getItem()) && var5.mayPickup(var2)) {
                  Inventory var6 = var2.getInventory();
                  boolean var7 = var5.container == var6;
                  if (var7 || this.f_o.get()) {
                     int var8 = var7 ? var5.getContainerSlot() : -1;
                     if (!var7 || var8 != 40 && var8 < 36) {
                        int var9 = this.a(var6, var8);
                        if (var9 >= 0 && MaceHelper.d(var5.index, var9, false)) {
                           this.f_q = System.nanoTime() + (long)(this.f_p.randomDouble() * 1000000.0);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int a(Inventory var1, int var2) {
      HoverTotem.I_a var3 = this.f_m.get();
      if (var3 != HoverTotem.I_a.HotbarOnly && !MaceHelper.a(var1.getItem(40))) {
         return 40;
      }

      if (var3 == HoverTotem.I_a.OffhandOnly) {
         return -1;
      }

      if (var2 >= 0 && var2 <= 8 && MaceHelper.a(var2)) {
         return -1;
      }

      int var4 = this.f_n.get();
      int var5 = var4 >= 1 && var4 <= 9 ? var4 - 1 : var1.getSelectedSlot();
      if (var5 != var2 && !MaceHelper.a(var1.getItem(var5))) {
         return var5;
      }

      int var6 = MaceHelper.c();

      for (int var7 = 0; var7 < 9; var7++) {
         if ((var6 & 1 << var7) != 0 && var7 != var2 && !MaceHelper.a(var1.getItem(var7))) {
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
