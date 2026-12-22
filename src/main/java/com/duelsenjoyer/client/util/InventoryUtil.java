package com.duelsenjoyer.client.util;

import com.duelsenjoyer.client.mixin.ClientPlayerInteractionManagerAccessor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class InventoryUtil {
   private static final Minecraft f_c = Minecraft.getInstance();
   public static final int f_a = 40;
   private static int f_d = -1;
   private static long f_e;
   private static long f_f = -1000L;
   public static final InventoryUtil.I_a f_b = new InventoryUtil.I_a(12, 0);
   private static final Object f_g = new Object() {
      @com.duelsenjoyer.client.event.EventHandler(priority = 100000)
      private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
         InventoryUtil.f_e++;
      }
   };
   private static int f_h = -1;
   private static int f_i = -1;
   private static long f_j;

   private InventoryUtil() {
   }

   public static void a() {
   }

   public static long b() {
      return f_e;
   }

   public static long c() {
      return f_f;
   }

   public static SlotRef a(Item... var0) {
      return a(var1 -> a(var1, var0));
   }

   public static SlotRef a(Predicate<ItemStack> var0) {
      if (f_c.player == null) {
         return new SlotRef(-1, 0);
      }

      Inventory var1 = f_c.player.getInventory();
      if (a(var0, var1.getItem(40))) {
         return new SlotRef(40, var1.getItem(40).getCount());
      }

      int var2 = var1.getSelectedSlot();
      return a(var0, var1.getItem(var2)) ? new SlotRef(var2, var1.getItem(var2).getCount()) : a(var0, 0, 8);
   }

   public static SlotRef b(Item... var0) {
      return a(var1 -> a(var1, var0), 0, 35);
   }

   public static SlotRef b(Predicate<ItemStack> var0) {
      return a(var0, 0, 35);
   }

   public static SlotRef a(Predicate<ItemStack> var0, int var1, int var2) {
      if (f_c.player == null) {
         return new SlotRef(-1, 0);
      }

      Inventory var3 = f_c.player.getInventory();
      int var4 = -1;
      int var5 = 0;

      for (int var6 = var1; var6 <= var2; var6++) {
         ItemStack var7 = var3.getItem(var6);
         if (a(var0, var7)) {
            if (var4 == -1) {
               var4 = var6;
            }

            var5 += var7.getCount();
         }
      }

      return new SlotRef(var4, var5);
   }

   public static SlotRef c(Predicate<ItemStack> var0) {
      SlotRef var1 = a(var0);
      return var1.a() ? var1 : a(var0, 9, 35);
   }

   public static SlotRef d(Predicate<ItemStack> var0) {
      if (f_c.player == null) {
         return new SlotRef(-1, 0);
      } else {
         Inventory var1 = f_c.player.getInventory();
         int var2 = var1.getSelectedSlot();
         if (a(var0, var1.getItem(var2))) {
            return new SlotRef(var2, var1.getItem(var2).getCount());
         } else {
            return a(var0, var1.getItem(40)) ? new SlotRef(40, var1.getItem(40).getCount()) : new SlotRef(-1, 0);
         }
      }
   }

   public static SlotRef a(Predicate<ItemStack> var0, ToDoubleFunction<ItemStack> var1, int var2, int var3) {
      if (f_c.player == null) {
         return new SlotRef(-1, 0);
      }

      Inventory var4 = f_c.player.getInventory();
      int var5 = -1;
      double var6 = -1.7976931348623157E308;

      for (int var8 = var2; var8 <= var3; var8++) {
         ItemStack var9 = var4.getItem(var8);
         if (a(var0, var9)) {
            double var10 = var1.applyAsDouble(var9);
            if (var10 > var6) {
               var6 = var10;
               var5 = var8;
            }
         }
      }

      return var5 < 0 ? new SlotRef(-1, 0) : new SlotRef(var5, var4.getItem(var5).getCount());
   }

   private static boolean a(Predicate<ItemStack> var0, ItemStack var1) {
      return !var1.isEmpty() && var0.test(var1);
   }

   private static boolean a(ItemStack var0, Item[] var1) {
      if (var0.isEmpty()) {
         return false;
      }

      for (Item var5 : var1) {
         if (var0.is(var5)) {
            return true;
         }
      }

      return false;
   }

   public static boolean a(int var0, boolean var1) {
      if (var0 == 40) {
         return true;
      }

      if (var0 >= 0 && var0 <= 8 && f_c.player != null && f_c.gameMode != null) {
         if (var1 && f_d == -1) {
            f_d = f_c.player.getInventory().getSelectedSlot();
         } else if (!var1) {
            f_d = -1;
         }

         a(var0);
         return true;
      } else {
         return false;
      }
   }

   public static boolean d() {
      if (f_d == -1) {
         return false;
      }

      boolean var0 = a(f_d, false);
      f_d = -1;
      return var0;
   }

   public static void a(int var0) {
      if (var0 >= 0 && var0 <= 8 && f_c.player != null && f_c.gameMode != null) {
         f_c.player.getInventory().setSelectedSlot(var0);
         ((ClientPlayerInteractionManagerAccessor)f_c.gameMode).ismet$syncSelectedSlot();
      }
   }

   public static boolean a(int var0, Runnable var1) {
      if (var0 >= 0 && var0 <= 8 && f_c.player != null && f_c.gameMode != null) {
         int var2 = f_c.player.getInventory().getSelectedSlot();
         if (var2 == var0) {
            var1.run();
            return true;
         }

         if (f_c.player.isUsingItem() && f_c.player.getUsedItemHand() == InteractionHand.MAIN_HAND) {
            f_c.player.stopUsingItem();
         }

         a(var0);

         try {
            var1.run();
         } finally {
            a(var2);
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean a(int var0, Consumer<InteractionHand> var1) {
      LocalPlayer var2 = f_c.player;
      if (var2 != null && f_c.gameMode != null && var0 >= 0) {
         int var3 = var2.getInventory().getSelectedSlot();
         if (var0 == 40) {
            var1.accept(InteractionHand.OFF_HAND);
            return true;
         }

         if (var0 == var3) {
            var1.accept(InteractionHand.MAIN_HAND);
            return true;
         }

         if (var0 <= 8) {
            return a(var0, () -> var1.accept(InteractionHand.MAIN_HAND));
         }

         if (var0 <= 35 && f_b.a() >= 2 && a(var0, var3)) {
            try {
               var1.accept(InteractionHand.MAIN_HAND);
            } finally {
               a(var0, var3);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean b(int var0, Consumer<InteractionHand> var1) {
      LocalPlayer var2 = f_c.player;
      if (var2 != null && f_c.gameMode != null) {
         int var3 = var2.getInventory().getSelectedSlot();
         if (var0 >= 0 && var0 <= 8 && var0 != var3) {
            int var4 = e();
            if (var2.isUsingItem() && var2.getUsedItemHand() == InteractionHand.MAIN_HAND) {
               var2.stopUsingItem();
            }

            CombatTimingUtil.a(var3, var0);
            a(var0);
            f_h = var0;
            f_i = var4;
            f_j = f_e;
            var1.accept(InteractionHand.MAIN_HAND);
            return true;
         } else {
            return a(var0, var1);
         }
      } else {
         return false;
      }
   }

   public static int e() {
      int var0 = f_c.player == null ? -1 : f_c.player.getInventory().getSelectedSlot();
      return f_i >= 0 && var0 == f_h ? f_i : var0;
   }

   public static void f() {
      int var0 = f_h;
      int var1 = f_i;
      f_i = -1;
      f_h = -1;
      if (var1 >= 0 && f_c.player != null && f_c.player.getInventory().getSelectedSlot() == var0) {
         a(var1);
      }
   }

   public static void g() {
      if (f_i >= 0 && f_e > f_j) {
         f();
      }
   }

   public static int h() {
      return f_c.player == null ? -1 : f_c.player.containerMenu.containerId;
   }

   public static int b(int var0) {
      LocalPlayer var1 = f_c.player;
      if (var1 == null) {
         return -1;
      }

      AbstractContainerMenu var2 = var1.containerMenu;
      if (var2 != var1.inventoryMenu && var2.containerId == var1.inventoryMenu.containerId) {
         return -1;
      }

      Inventory var3 = var1.getInventory();

      for (Slot var5 : var2.slots) {
         if (var5.container == var3 && var5.getContainerSlot() == var0) {
            return var5.index;
         }
      }

      return var2 == var1.inventoryMenu ? c(var0) : -1;
   }

   public static int c(int var0) {
      if (var0 >= 0 && var0 <= 8) {
         return 36 + var0;
      } else if (var0 == 40) {
         return 45;
      } else {
         return var0 >= 36 && var0 <= 39 ? 8 - (var0 - 36) : var0;
      }
   }

   public static boolean a(int var0, int var1, ContainerInput var2) {
      LocalPlayer var3 = f_c.player;
      if (var3 != null && f_c.gameMode != null) {
         int var4 = b(var0);
         if (var4 >= 0 && !com.duelsenjoyer.client.module.player.ItemLock.a(var4, var1, var2, var3) && f_b.c()) {
            f_f = f_e;
            f_c.gameMode.handleContainerInput(var3.containerMenu.containerId, var4, var1, var2, var3);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean a(int var0, int var1) {
      if (var1 < 0 || var1 > 8) {
         return false;
      } else {
         return var0 == var1 ? true : a(var0, var1, ContainerInput.SWAP);
      }
   }

   public static boolean d(int var0) {
      return var0 == 40 ? true : a(var0, 40, ContainerInput.SWAP);
   }

   public static InteractionHand b(int var0, boolean var1) {
      LocalPlayer var2 = f_c.player;
      if (var2 != null && var0 >= 0) {
         int var3 = var2.getInventory().getSelectedSlot();
         if (var0 == 40) {
            return InteractionHand.OFF_HAND;
         } else if (var0 == var3) {
            return InteractionHand.MAIN_HAND;
         } else if (var1 && d(var0)) {
            return InteractionHand.OFF_HAND;
         } else if (var0 <= 8) {
            a(var0);
            return InteractionHand.MAIN_HAND;
         } else {
            return a(var0, var3) ? InteractionHand.MAIN_HAND : null;
         }
      } else {
         return null;
      }
   }

   public static boolean e(Predicate<ItemStack> var0) {
      if (f_c.player == null) {
         return false;
      }

      if (a(var0, f_c.player.getOffhandItem())) {
         return true;
      }

      SlotRef var1 = a(var0, 0, 35);
      return var1.a() && d(var1.h());
   }

   public static boolean i() {
      return f_c.player != null && f_c.player.containerMenu.getCarried().isEmpty();
   }

   public static InventoryUtil.I_b j() {
      return new InventoryUtil.I_b();
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_g);
   }

   public static final class I_a {
      private final int f_a;
      private final int f_b;
      private long f_c = -1L;
      private int f_d;
      private long f_e;

      public I_a(int var1, int var2) {
         this.f_a = Math.max(1, var1);
         this.f_b = Math.max(0, var2);
      }

      private void e() {
         if (this.f_c != InventoryUtil.f_e) {
            if (this.f_d > 0) {
               this.f_e = this.f_c + 1L + this.f_b;
            }

            this.f_c = InventoryUtil.f_e;
            this.f_d = 0;
         }
      }

      public int a() {
         this.e();
         return InventoryUtil.f_e < this.f_e ? 0 : this.f_a - this.f_d;
      }

      public boolean b() {
         return this.a() > 0;
      }

      public boolean c() {
         if (this.a() <= 0) {
            return false;
         }

         this.f_d++;
         return true;
      }

      public void d() {
         this.f_d = 0;
         this.f_e = 0L;
         this.f_c = InventoryUtil.f_e;
      }
   }

   public static final class I_b {
      private int f_a = -1;

      public InventoryUtil.I_b a(int var1) {
         this.f_a = var1;
         return this;
      }

      public void b(int var1) {
         if (this.f_a >= 0) {
            InventoryUtil.a(this.f_a, var1);
         }
      }
   }
}
