package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.setting.StringListSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.duelsenjoyer.client.mixin.HandledScreenFocusAccessor;
import it.unimi.dsi.fastutil.ints.IntLinkedOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterExtract;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ItemLock extends com.duelsenjoyer.client.module.Module {
   private static ItemLock f_m;
   private final com.duelsenjoyer.client.setting.Setting<ItemLock.I_a> f_n;
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Keybind> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_s;
   private final IntLinkedOpenHashSet f_t = new IntLinkedOpenHashSet();
   private boolean f_u;

   public ItemLock() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "item-lock",
         "Item Lock",
         "Locks chosen slots or item types so they can't be dropped by accident or moved inside the inventory."
      );
      f_m = this;
      SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("lock-mode"))
                     .title("Lock mode"))
                  .description("Slots = the exact positions you mark. Items = every stack of the chosen item types. Both = both lists."))
               .defaultValue(ItemLock.I_a.Slots))
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("locked-items")
            .description("Item types that are protected everywhere in Items / Both mode.")
            .visible(() -> this.f_n.get() != ItemLock.I_a.Slots)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("lock-key")
            .title("Lock/unlock key")
            .description("While an inventory is open, press this over a slot to lock/unlock it (Slots/Both) or the hovered item type (Items).")
            .defaultValue(Keybind.a(15))
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("protect-drop-key")
            .title("Protect the drop key")
            .description("Also blocks the normal drop key (Q) while a locked item is selected in the hotbar.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-badge")
            .title("Show lock badge")
            .description("Draws a small padlock on every locked slot while an inventory is open.")
            .defaultValue(true)
            .build()
      );
      this.f_s = var1.add(new StringListSetting.Builder().name("locked-slots").description("Saved locked slot positions (set with the lock key).").onChanged(var1x -> this.c()).visible(() -> false).build());
      this.chatFeedback = false;
      this.c();
      ScreenEvents.AFTER_INIT.register((AfterInit)(var1x, var2, var3, var4) -> {
         if (this.isActive() && var2 instanceof AbstractContainerScreen var5 && !(var2 instanceof CreativeModeInventoryScreen)) {
            ScreenEvents.afterExtract(var2).register((AfterExtract)(var2x, var3x, var4x, var5x, var6) -> {
               if (this.isActive() && this.f_r.get()) {
                  try {
                     this.a(var5, var3x);
                  } catch (Throwable var8) {
                     ErrorLogUtil.a("ItemLock.badges", var8);
                  }
               }
            });
         }
      });
   }

   private void c() {
      if (!this.f_u) {
         this.f_t.clear();

         for (String var2 : this.f_s.get()) {
            try {
               int var3 = Integer.parseInt(var2.trim());
               if (var3 >= 0 && var3 <= 40) {
                  this.f_t.add(var3);
               }
            } catch (RuntimeException var4) {
            }
         }
      }
   }

   private void d() {
      ArrayList var1 = new ArrayList();
      IntListIterator var2 = this.f_t.iterator();

      while (var2.hasNext()) {
         int var3 = (Integer)var2.next();
         var1.add(Integer.toString(var3));
      }

      this.f_u = true;

      try {
         this.f_s.set(var1);
      } finally {
         this.f_u = false;
      }

      com.duelsenjoyer.client.ConfigManager.b();
   }

   private boolean a(int var1) {
      ItemLock.I_a var2 = this.f_n.get();
      return (var2 == ItemLock.I_a.Slots || var2 == ItemLock.I_a.Both) && this.f_t.contains(var1);
   }

   private boolean a(ItemStack var1) {
      ItemLock.I_a var2 = this.f_n.get();
      return (var2 == ItemLock.I_a.Items || var2 == ItemLock.I_a.Both) && var1 != null && !var1.isEmpty() && this.f_o.get().contains(var1.getItem());
   }

   private boolean b(int var1, ItemStack var2) {
      return this.a(var1) || this.a(var2);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      if (var1.f_d == 1 && this.mc.player != null) {
         Keybind var2 = this.f_p.get();
         if (var2.d() && var2.a(var1.f_a, var1.f_b)) {
            if (this.mc.gui.screen() instanceof AbstractContainerScreen var3
               && !(this.mc.gui.screen() instanceof CreativeModeInventoryScreen)
               && !com.duelsenjoyer.client.module.movement.MovementKeyHelper.a(var3)) {
               Slot var8 = ((HandledScreenFocusAccessor)var3).duelsenjoyer$getFocusedSlot();
               if (var8 != null && var8.container instanceof Inventory) {
                  ItemLock.I_a var5 = this.f_n.get();
                  if (var5 == ItemLock.I_a.Items) {
                     ItemStack var6 = var8.getItem();
                     if (var6.isEmpty()) {
                        return;
                     }

                     Item var7 = var6.getItem();
                     if (this.f_o.get().contains(var7)) {
                        ((com.duelsenjoyer.client.setting.ItemListSetting)this.f_o).c(var7);
                     } else {
                        ((com.duelsenjoyer.client.setting.CollectionSetting<Item, List<Item>>)this.f_o).b(var7);
                     }

                     com.duelsenjoyer.client.ConfigManager.b();
                  } else {
                     int var9 = var8.getContainerSlot();
                     if (!this.f_t.rem(var9)) {
                        this.f_t.add(var9);
                     }

                     this.d();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
   }

   public static boolean a(int var0, int var1, ContainerInput var2, Player var3) {
      ItemLock var4 = f_m;
      if (var4 == null || !var4.isActive() || var3 != Minecraft.getInstance().player) {
         return false;
      }

      if (var2 == ContainerInput.CLONE) {
         return false;
      }

      AbstractContainerMenu var5 = var3.containerMenu;
      if (var5 == null) {
         return false;
      }

      Slot var6 = var0 >= 0 && var0 < var5.slots.size() ? var5.getSlot(var0) : null;
      boolean var7 = var6 != null && var6.container instanceof Inventory && var4.b(var6.getContainerSlot(), var6.getItem());
      if (var2 == ContainerInput.SWAP) {
         int var11 = var1;
         boolean var12 = var4.a(var11) || var4.f_n.get() != ItemLock.I_a.Slots && var4.a(a(var5, var11));
         return var7 || var12;
      }

      if (var7) {
         return true;
      }

      if (var2 == ContainerInput.PICKUP_ALL) {
         ItemStack var8 = var5.getCarried();
         if (var8.isEmpty()) {
            return false;
         }

         if (var4.a(var8)) {
            return true;
         }

         for (Slot var10 : var5.slots) {
            if (var10.container instanceof Inventory && var4.a(var10.getContainerSlot()) && ItemStack.isSameItemSameComponents(var10.getItem(), var8)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean a(int var0, ItemStack var1) {
      ItemLock var2 = f_m;
      return var2 != null && var2.isActive() && var2.b(var0, var1);
   }

   private static ItemStack a(AbstractContainerMenu var0, int var1) {
      for (Slot var3 : var0.slots) {
         if (var3.container instanceof Inventory && var3.getContainerSlot() == var1) {
            return var3.getItem();
         }
      }

      return ItemStack.EMPTY;
   }

   public static boolean a() {
      ItemLock var0 = f_m;
      if (var0 != null && var0.isActive() && var0.f_q.get()) {
         LocalPlayer var1 = Minecraft.getInstance().player;
         if (var1 == null) {
            return false;
         }

         int var2 = var1.getInventory().getSelectedSlot();
         return var0.b(var2, var1.getInventory().getItem(var2));
      } else {
         return false;
      }
   }

   private void a(AbstractContainerScreen<?> var1, GuiGraphicsExtractor var2) {
      int var3 = ((HandledScreenFocusAccessor)var1).duelsenjoyer$getX();
      int var4 = ((HandledScreenFocusAccessor)var1).duelsenjoyer$getY();

      for (Slot var6 : var1.getMenu().slots) {
         if (var6.container instanceof Inventory && this.b(var6.getContainerSlot(), var6.getItem())) {
            a(var2, var3 + var6.x + 13.0F, var4 + var6.y + 3.0F);
         }
      }
   }

   static void a(GuiGraphicsExtractor var0, float var1, float var2) {
      int var3 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      Render2DUtil.a(var0, var1, var2, 4.6F, -586149862);
      Render2DUtil.a(var0, var1, var2, 4.0F, var3);
      Render2DUtil.b(var0, var1, var2 - 0.6F, 1.5F, 3.1415927F, 3.1415927F, 0.7F, -1);
      Render2DUtil.a(var0, var1 - 1.7F, var2 - 0.4F, var1 + 1.7F, var2 + 2.4F, 0.6F, -1);
   }

   public static ItemLock b() {
      return f_m;
   }

   public enum I_a {
      Slots,
      Items,
      Both;
   }
}
