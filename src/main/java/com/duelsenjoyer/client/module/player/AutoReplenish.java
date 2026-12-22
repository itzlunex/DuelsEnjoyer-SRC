package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.InventoryUtil;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class AutoReplenish extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("threshold")
            .title("Refill below %")
            .description("Refills a stack once it has less than this % of its max size left (64 blocks at 25% = below 16).")
            .defaultValue(Integer.valueOf(25))
            .range(1, 99)
            .sliderRange(5, 95)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("refill-empty")
            .description("When the last item of a hotbar slot is used up (or a totem pops), puts the same item there again. Works for unstackable items too.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("offhand")
            .description("Also refills your offhand stack. Leave off if Auto Totem or other offhand modules manage your offhand.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_q = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Ticks between two refills, random inside the span.")
            .defaultValue(2.0, 3.0)
            .range(0.0, 20.0)
            .sliderRange(0.0, 10.0)
            .unit("ticks")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_r = this.f_m
      .add(new com.duelsenjoyer.client.setting.ItemListSetting.Builder().name("blacklist").title("Ignore items").description("Items that are never refilled.").build());
   private final Item[] f_s = new Item[10];
   private int f_t;

   public AutoReplenish() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "auto-replenish",
         "Refills your hotbar from the inventory: low stacks are topped up and used-up slots get the same item again."
      );
   }

   @Override
   public void onActivate() {
      Arrays.fill(this.f_s, null);
      this.f_t = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.gameMode != null && !var2.isCreative()) {
         Inventory var3 = var2.getInventory();
         boolean var4 = this.f_t <= 0 && PlayerActionHelper.a() && InventoryUtil.i();
         if (this.f_t > 0) {
            this.f_t--;
         }

         for (int var5 = 0; var5 < 10 && (var5 != 9 || this.f_p.get()); var5++) {
            byte var6 = (byte)(var5 == 9 ? 40 : var5);
            ItemStack var7 = var3.getItem(var6);
            boolean var8 = ItemLock.a(var6, var7);
            Item var9 = this.f_s[var5];
            this.f_s[var5] = !var7.isEmpty() ? var7.getItem() : (this.mc.gui.screen() == null ? var9 : null);
            if (var4 && !var8) {
               if (var7.isEmpty()) {
                  if (var9 != null && this.mc.gui.screen() == null && this.f_o.get() && !this.f_r.get().contains(var9) && !var2.isUsingItem()) {
                     int var10 = this.a(var3, var9, null);
                     this.f_s[var5] = null;
                     if (var10 != -1 && InventoryUtil.a(var10, var6 == 40 ? 40 : var6, ContainerInput.SWAP)) {
                        this.f_t = this.f_q.randomInt();
                        return;
                     }
                  }
               } else if (var7.isStackable()
                  && !this.f_r.get().contains(var7.getItem())
                  && var7.getCount() * 100 < var7.getMaxStackSize() * this.f_n.get()
                  && (!var2.isUsingItem() || var6 != var3.getSelectedSlot() && var6 != 40)) {
                  int var11 = this.a(var3, var7.getItem(), var7);
                  if (var11 != -1 && this.a(var11, var6)) {
                     this.f_t = this.f_q.randomInt();
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean a(int var1, int var2) {
      if (InventoryUtil.f_b.a() >= 3 && InventoryUtil.b(var1) >= 0 && InventoryUtil.b(var2) >= 0) {
         InventoryUtil.a(var1, 0, ContainerInput.PICKUP);
         InventoryUtil.a(var2, 0, ContainerInput.PICKUP);
         if (!InventoryUtil.i()) {
            InventoryUtil.a(var1, 0, ContainerInput.PICKUP);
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
            && !ItemLock.a(var6, var7)
            && (var3 == null || ItemStack.isSameItemSameComponents(var7, var3))
            && var7.getCount() > var5) {
            var5 = var7.getCount();
            var4 = var6;
         }
      }

      return var4;
   }
}
