package com.duelsenjoyer.client.module.combat;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class MaceHelper {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static final List<MaceHelper.I_c> f_b = new ArrayList<>();
   private static long f_c = -1000L;
   private static final Object f_d = new Object() {
      @com.duelsenjoyer.client.event.EventHandler(priority = 1000)
      private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
         if (var1.f_a instanceof ClientboundEntityEventPacket var2 && var2.getEventId() == 35) {
            LocalPlayer var5 = MaceHelper.f_a.player;
            int var4 = var5 == null ? -1 : var5.inventoryMenu.getStateId();
            MaceHelper.f_a.execute(() -> MaceHelper.a(var2, var4));
         }
      }

      @com.duelsenjoyer.client.event.EventHandler(priority = 50000)
      private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
         MaceHelper.i();
         MaceHelper.m();
         MaceHelper.l();
      }
   };
   private static ItemStack f_e;
   private static int f_f = -1;
   private static ItemStack f_g = ItemStack.EMPTY;
   private static final List<MaceHelper.I_a> f_h = new ArrayList<>();
   private static final com.duelsenjoyer.client.util.InventoryUtil.I_a f_i = new com.duelsenjoyer.client.util.InventoryUtil.I_a(1, 0);
   private static long f_j = -1000L;
   private static long f_k = -1000L;
   private static long f_l = -1000L;
   private static int f_m = -1;
   private static int f_n = -1;
   private static long f_o;
   private static long f_p;
   private static LocalPlayer f_q;
   private static int f_r;
   private static int f_s;
   private static Screen f_t;

   private MaceHelper() {
   }

   public static void a(MaceHelper.I_c var0) {
      if (!f_b.contains(var0)) {
         f_b.add(var0);
         f_b.sort((var0x, var1) -> Integer.compare(b(var0x), b(var1)));
      }
   }

   private static int b(MaceHelper.I_c var0) {
      return var0 instanceof AutoTotem ? 0 : (var0 instanceof GuiDoubleHand ? 1 : 2);
   }

   private static void i() {
      if (f_f >= 0) {
         LocalPlayer var0 = f_a.player;
         if (var0 != null && var0.getOffhandItem() == f_e) {
            if (var0.getInventory().getItem(f_f).isEmpty()) {
               var0.getInventory().setItem(40, f_g);
               f_f = -1;
               f_e = null;
            }
         } else {
            f_f = -1;
            f_e = null;
         }
      }
   }

   private static void a(ClientboundEntityEventPacket var0, int var1) {
      LocalPlayer var2 = f_a.player;
      if (var2 != null && f_a.level != null && var0.getEntity(f_a.level) == var2) {
         f_c = com.duelsenjoyer.client.util.InventoryUtil.b();
         boolean var3 = false;

         for (MaceHelper.I_c var5 : f_b) {
            var3 |= var5.a();
         }

         if (var3) {
            for (InteractionHand var7 : var1 != var2.inventoryMenu.getStateId() ? new InteractionHand[0] : InteractionHand.values()) {
               ItemStack var8 = var2.getItemInHand(var7);
               if (!var8.isEmpty() && var8.has(DataComponents.DEATH_PROTECTION)) {
                  var8.shrink(1);
                  f_e = var7 == InteractionHand.OFF_HAND && var8.isEmpty() ? var8 : null;
                  f_f = -1;
                  break;
               }
            }

            for (MaceHelper.I_c var12 : f_b) {
               if (var12.a()) {
                  var12.b();
               }
            }
         }
      }
   }

   public static long a() {
      return com.duelsenjoyer.client.util.InventoryUtil.b() - f_c;
   }

   public static boolean a(ItemStack var0) {
      return !var0.isEmpty() && var0.is(Items.TOTEM_OF_UNDYING);
   }

   public static int a(int var0, int var1, boolean var2) {
      if (f_a.player == null) {
         return -1;
      }

      Inventory var3 = f_a.player.getInventory();
      int var4 = var3.getSelectedSlot();
      int var5;
      if (var2) {
         var5 = a(var3, 0, 8, var0, var1, var4);
         if (var5 < 0) {
            var5 = a(var3, 9, 35, var0, var1, -1);
         }
      } else {
         var5 = a(var3, 9, 35, var0, var1, -1);
         if (var5 < 0) {
            var5 = a(var3, 0, 8, var0, var1, var4);
         }
      }

      if (var5 < 0 && var4 != var0 && var4 != var1 && a(var3.getItem(var4))) {
         var5 = var4;
      }

      return var5;
   }

   private static int a(Inventory var0, int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = var1; var6 <= var2; var6++) {
         if (var6 != var3 && var6 != var4 && var6 != var5 && a(var0.getItem(var6))) {
            return var6;
         }
      }

      return -1;
   }

   public static int b() {
      if (f_a.player == null) {
         return 0;
      }

      Inventory var0 = f_a.player.getInventory();
      int var1 = 0;

      for (int var2 = 0; var2 <= 35; var2++) {
         if (a(var0.getItem(var2))) {
            var1 += var0.getItem(var2).getCount();
         }
      }

      if (a(var0.getItem(40))) {
         var1++;
      }

      return var1;
   }

   public static int c() {
      int var0 = 0;

      for (MaceHelper.I_a var2 : f_h) {
         if (var2.f_f.isActive()) {
            var0 |= var2.b();
         }
      }

      return var0;
   }

   public static boolean a(int var0) {
      return var0 >= 0 && var0 <= 8 && (c() & 1 << var0) != 0;
   }

   public static int b(int var0, int var1, boolean var2) {
      if (f_a.player != null && var0 >= 0 && var0 <= 35 && var0 != var1) {
         Inventory var3 = f_a.player.getInventory();
         if (!a(var3.getItem(var0))) {
            return -1;
         } else if (var0 >= 9) {
            return 0;
         } else if (var0 == var3.getSelectedSlot()) {
            return var2 ? -1 : 3;
         } else {
            return a(var0) ? 2 : 1;
         }
      } else {
         return -1;
      }
   }

   public static int a(int var0, boolean var1, int var2) {
      if (f_a.player == null) {
         return -1;
      }

      int var3 = -1;
      int var4 = 2147483647;
      int var5 = 0;
      ThreadLocalRandom var6 = ThreadLocalRandom.current();

      for (int var7 = 0; var7 <= 35; var7++) {
         if (!com.duelsenjoyer.client.module.player.ItemLock.a(var7, f_a.player.getInventory().getItem(var7))) {
            int var8 = b(var7, var0, var1);
            if (var8 >= 0 && var8 <= var2 && var8 <= var4) {
               if (var8 < var4) {
                  var4 = var8;
                  var3 = var7;
                  var5 = 1;
               } else if (var6.nextInt(++var5) == 0) {
                  var3 = var7;
               }
            }
         }
      }

      return var3;
   }

   public static boolean a(boolean var0, boolean var1) {
      LocalPlayer var2 = f_a.player;
      if (var2 == null) {
         return false;
      } else if (a(var2.getOffhandItem())) {
         return true;
      } else if (c(40)) {
         return false;
      } else if (d() != null) {
         int var4 = a(40, var0, 3);
         return var4 >= 0 && c(var4, 40, false);
      } else if (var1 && f_a.gui.screen() == null) {
         int var3 = a(var0);
         return var3 >= 0 && b(var3);
      } else {
         return false;
      }
   }

   public static int a(boolean var0) {
      int var1 = -1;
      int var2 = 2147483647;

      for (int var3 = 0; var3 < 9; var3++) {
         int var4 = b(var3, 40, var0);
         if (var4 >= 0 && var4 < var2) {
            var2 = var4;
            var1 = var3;
         }
      }

      return var1;
   }

   private static long j() {
      return (long)com.duelsenjoyer.client.util.RotationUtil.v() + 5L;
   }

   public static AbstractContainerScreen<?> d() {
      LocalPlayer var0 = f_a.player;
      if (var0 != null && f_a.gameMode != null && f_a.gui.screen() instanceof AbstractContainerScreen var1 && !(var1 instanceof CreativeModeInventoryScreen)) {
         return var1.getMenu() == var0.containerMenu ? var1 : null;
      } else {
         return null;
      }
   }

   public static boolean e() {
      LocalPlayer var0 = f_a.player;
      if (d() == null || !var0.isAlive() || var0.isSpectator() || !var0.containerMenu.getCarried().isEmpty()) {
         return false;
      }

      if (var0.isSprinting()) {
         return false;
      }

      ClientInput var1 = var0.input;
      return var1 == null || var1.getMoveVector().lengthSquared() < 1.0E-4F && !var1.keyPresses.jump();
   }

   public static boolean c(int var0, int var1, boolean var2) {
      if (var0 == var1) {
         return true;
      }

      int var3 = com.duelsenjoyer.client.util.InventoryUtil.b(var0);
      return var3 >= 0 && d(var3, var1, var2);
   }

   public static boolean d(int var0, int var1, boolean var2) {
      LocalPlayer var3 = f_a.player;
      if (!e() || var0 < 0 || var0 >= var3.containerMenu.slots.size()) {
         return false;
      }

      if (com.duelsenjoyer.client.module.player.ItemLock.a(var0, var1, ContainerInput.SWAP, var3)) {
         return false;
      }

      if ((var2 || f_i.b()) && com.duelsenjoyer.client.util.InventoryUtil.f_b.b()) {
         if (!var2) {
            f_i.c();
         }

         com.duelsenjoyer.client.util.InventoryUtil.f_b.c();
         k();
         f_a.gameMode.handleContainerInput(var3.containerMenu.containerId, var0, var1, ContainerInput.SWAP, var3);
         return true;
      } else {
         return false;
      }
   }

   public static boolean a(int var0, int var1) {
      LocalPlayer var2 = f_a.player;
      if (var2 == null
         || f_a.gameMode == null
         || !var2.isAlive()
         || var2.isSpectator()
         || var2.containerMenu != var2.inventoryMenu
         || !var2.inventoryMenu.getCarried().isEmpty()
         || var0 == var1) {
         return false;
      }

      if (f_i.b() && com.duelsenjoyer.client.util.InventoryUtil.f_b.b()) {
         int var3 = com.duelsenjoyer.client.util.InventoryUtil.b(var0);
         if (var3 >= 0 && !com.duelsenjoyer.client.module.player.ItemLock.a(var3, var1, ContainerInput.SWAP, var2)) {
            f_i.c();
            com.duelsenjoyer.client.util.InventoryUtil.f_b.c();
            k();
            f_a.gameMode.handleContainerInput(var2.inventoryMenu.containerId, var3, var1, ContainerInput.SWAP, var2);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean f() {
      return f_i.b() && com.duelsenjoyer.client.util.InventoryUtil.f_b.b();
   }

   private static void k() {
      f_j = com.duelsenjoyer.client.util.InventoryUtil.b() + j();
   }

   public static boolean b(int var0) {
      LocalPlayer var1 = f_a.player;
      if (var1 != null && f_a.gui.screen() == null && f_a.getConnection() != null && var1.isAlive() && !var1.isSpectator() && var0 >= 0 && var0 <= 8) {
         long var2 = com.duelsenjoyer.client.util.InventoryUtil.b();
         if (var2 >= f_k && f_l != var2) {
            int var4 = var1.getInventory().getSelectedSlot();
            if (var0 != var4) {
               int var5 = com.duelsenjoyer.client.util.CombatTimingUtil.a(var4, var0);
               if (f_m < 0) {
                  f_m = var5;
               }

               f_n = var0;
               f_o = var2 + ThreadLocalRandom.current().nextInt(2, 5);
               f_p = var2 + 100L;
               com.duelsenjoyer.client.util.InventoryUtil.a(var0);
            }

            if (f_e != null && f_f < 0 && var1.getOffhandItem() == f_e) {
               f_f = var0;
               f_g = var1.getInventory().getItem(var0).copy();
            }

            f_a.getConnection().send(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            f_l = var2;
            f_k = var2 + j();
            k();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean g() {
      return f_l == com.duelsenjoyer.client.util.InventoryUtil.b();
   }

   private static void l() {
      LocalPlayer var0 = f_a.player;
      if (f_m >= 0) {
         long var1 = com.duelsenjoyer.client.util.InventoryUtil.b();
         if (var0 == null || var1 > f_p || var0.getInventory().getSelectedSlot() != f_n) {
            f_m = -1;
         } else if (var1 >= f_o && f_a.gui.screen() == null && f_l != var1) {
            com.duelsenjoyer.client.util.InventoryUtil.a(f_m);
            f_m = -1;
         }
      }
   }

   private static int e(int var0) {
      if (var0 == 40) {
         return 512;
      } else {
         return var0 >= 0 && var0 <= 8 ? 1 << var0 : 0;
      }
   }

   private static int a(LocalPlayer var0) {
      Inventory var1 = var0.getInventory();
      int var2 = a(var1.getItem(40)) ? 512 : 0;

      for (int var3 = 0; var3 < 9; var3++) {
         if (a(var1.getItem(var3))) {
            var2 |= 1 << var3;
         }
      }

      return var2;
   }

   private static void m() {
      LocalPlayer var0 = f_a.player;
      if (var0 == null) {
         f_q = null;
         f_t = null;
         f_s = 0;
      } else {
         Screen var1 = f_a.gui.screen() instanceof AbstractContainerScreen && !(f_a.gui.screen() instanceof CreativeModeInventoryScreen)
            ? f_a.gui.screen()
            : null;
         if (var1 != f_t) {
            f_t = var1;
            if (var1 != null) {
               f_s = 0;
            }
         }

         int var2 = a(var0);
         if (var0 == f_q && var0.isAlive()) {
            int var3 = f_r & ~var2;
            int var4 = var2 & ~f_r;
            f_s &= ~var4;
            if ((var4 & 512) != 0) {
               f_k = -1000L;
            }

            long var5 = com.duelsenjoyer.client.util.InventoryUtil.b();
            long var7 = j();
            if (var3 != 0 && var5 > f_j && var5 > com.duelsenjoyer.client.util.InventoryUtil.c() + var7 && a() > var7 + 5L) {
               f_s |= var3;
            }

            f_r = var2;
         } else {
            f_q = var0;
            f_r = var2;
            f_s = 0;
         }
      }
   }

   public static boolean c(int var0) {
      m();
      return (f_s & e(var0)) != 0;
   }

   public static boolean h() {
      m();
      return f_s != 0;
   }

   public static int d(int var0) {
      if (f_a.player == null) {
         return -1;
      }

      Inventory var1 = f_a.player.getInventory();
      if (var0 >= 0 && var0 <= 8 && a(var1.getItem(var0))) {
         return var0;
      }

      int var2 = -1;

      for (int var3 = 0; var3 < 9; var3++) {
         if (a(var1.getItem(var3))) {
            if (a(var3)) {
               return var3;
            }

            if (var2 < 0) {
               var2 = var3;
            }
         }
      }

      return var2;
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_d);
   }

   public static final class I_a {
      private final com.duelsenjoyer.client.module.Module f_f;
      public final com.duelsenjoyer.client.setting.Setting<Integer> f_a;
      public final com.duelsenjoyer.client.setting.Setting<Boolean> f_b;
      public final com.duelsenjoyer.client.setting.Setting<Integer> f_c;
      public final com.duelsenjoyer.client.setting.Setting<Integer> f_d;
      public final com.duelsenjoyer.client.setting.RangeSetting f_e;
      private boolean f_g;

      public I_a(com.duelsenjoyer.client.module.Module var1, com.duelsenjoyer.client.setting.SettingGroup var2, int var3) {
         this(var1, var2, var3, -1.0, -1.0);
      }

      public I_a(com.duelsenjoyer.client.module.Module var1, com.duelsenjoyer.client.setting.SettingGroup var2, int var3, double var4, double var6) {
         this.f_f = var1;
         this.f_a = var2.add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .name("totem-slot")
               .title("Totem slot")
               .description("Hotbar slot (1-9) that gets a totem back whenever your inventory is open. 0 = off.")
               .defaultValue(Integer.valueOf(var3))
               .range(0, 9)
               .sliderRange(0, 9)
               .build()
         );
         this.f_b = var2.add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("spread")
               .title("Spread spare totems")
               .description("Spare totems from your inventory also go into the extra slots below, one after another in a random order, like sorting by hand.")
               .defaultValue(false)
               .build()
         );
         this.f_c = var2.add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .name("extra-slot-1")
               .title("Extra slot 1")
               .description("Another hotbar slot (1-9) for a spare totem. 0 = off.")
               .defaultValue(Integer.valueOf(8))
               .range(0, 9)
               .sliderRange(0, 9)
               .visible(this.f_b::get)
               .build()
         );
         this.f_d = var2.add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .name("extra-slot-2")
               .title("Extra slot 2")
               .description("Another hotbar slot (1-9) for a spare totem. 0 = off.")
               .defaultValue(Integer.valueOf(0))
               .range(0, 9)
               .sliderRange(0, 9)
               .visible(this.f_b::get)
               .build()
         );
         this.f_e = var4 < 0.0
            ? null
            : var2.add(
               new com.duelsenjoyer.client.setting.RangeSetting.Builder()
                  .name("spread-delay")
                  .title("Hotbar delay")
                  .description("Pause before and between moves into the hotbar slots (random inside the span, looks natural).")
                  .defaultValue(var4, var6)
                  .range(0.0, 2000.0)
                  .sliderRange(0.0, 1000.0)
                  .unit("ms")
                  .build()
            );
         MaceHelper.f_h.add(this);
      }

      public int a() {
         int var1 = this.f_a.get();
         return var1 >= 1 && var1 <= 9 ? var1 - 1 : -1;
      }

      private int a(com.duelsenjoyer.client.setting.Setting<Integer> var1) {
         int var2 = this.f_b.get() ? (Integer)var1.get() : 0;
         return var2 >= 1 && var2 <= 9 && var2 - 1 != this.a() ? var2 - 1 : -1;
      }

      public int b() {
         int var1 = 0;

         for (int var5 : new int[]{this.a(), this.a(this.f_c), this.a(this.f_d)}) {
            if (var5 >= 0) {
               var1 |= 1 << var5;
            }
         }

         return var1;
      }

      public int[] c() {
         int var1 = this.a(this.f_c);
         int var2 = this.a(this.f_d);
         return this.f_g ? new int[]{this.a(), var2, var1} : new int[]{this.a(), var1, var2};
      }

      public static int a(int var0) {
         return var0 == 0 ? 1 : 0;
      }

      public int a(boolean var1, int var2) {
         LocalPlayer var3 = MaceHelper.f_a.player;
         if (var3 == null) {
            return -1;
         }

         Inventory var4 = var3.getInventory();
         int[] var5 = this.c();

         for (int var6 = 0; var6 < var5.length; var6++) {
            int var7 = var5[var6];
            if (var7 >= 0 && var7 != var2 && !MaceHelper.a(var4.getItem(var7)) && !MaceHelper.c(var7)) {
               int var8 = MaceHelper.a(var7, var1, a(var6));
               if (var8 >= 0) {
                  return var7 | var8 << 8;
               }
            }
         }

         this.f_g = ThreadLocalRandom.current().nextBoolean();
         return -1;
      }
   }

   public static final class I_b {
      private boolean f_a;
      private long f_b;

      public boolean a(boolean var1, com.duelsenjoyer.client.setting.RangeSetting var2) {
         if (!var1) {
            this.f_a = false;
            return false;
         }

         long var3 = System.nanoTime();
         if (!this.f_a) {
            this.f_a = true;
            this.f_b = var3 + (long)(var2.randomDouble() * 1000000.0);
         }

         return var3 >= this.f_b;
      }

      public void a(com.duelsenjoyer.client.setting.RangeSetting var1) {
         this.f_b = System.nanoTime() + (long)(var1.randomDouble() * 1000000.0);
      }

      public void a() {
         this.f_a = false;
      }
   }

   public interface I_c {
      boolean a();

      void b();
   }
}
