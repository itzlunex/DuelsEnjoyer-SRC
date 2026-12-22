package com.duelsenjoyer.client.module.combat;

import java.util.ArrayDeque;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class BedRestock extends com.duelsenjoyer.client.module.Module {
   private static final long f_m = 3000L;
   private static final long f_n = 3000L;
   private static final int f_o = 10;
   private final com.duelsenjoyer.client.setting.Setting<BedRestock.I_b> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.RangeSetting f_u;
   private final com.duelsenjoyer.client.setting.RangeSetting f_v;
   private final com.duelsenjoyer.client.setting.RangeSetting f_w;
   private final Item[] f_x = new Item[41];
   private final int[] f_y = new int[41];
   private BedRestock.I_c f_z;
   private final ArrayDeque<BedRestock.I_a> f_A = new ArrayDeque<>();
   private InventoryScreen f_B;
   private long f_C;
   private long f_D = -1L;
   private long f_E = -1L;

   public BedRestock() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "bed-restock",
         "Bed Restock",
         "Bed PvP: after you place a bed, a new bed from your inventory goes into the slot it came from."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_p = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mode"))
                     .title("Mode"))
                  .description(
                     "Auto Open Inventory = opens your inventory, swaps a bed in and closes it. Blatant = swaps it in without opening the inventory. Middle Click = picks the placed bed (middle click) to get a new one into your hand."
                  ))
               .defaultValue(BedRestock.I_b.AutoOpenInventory))
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("prefer-same-color")
            .title("Prefer Same Color")
            .description("Takes a bed of the same colour as the one you placed first, otherwise any bed.")
            .defaultValue(true)
            .visible(() -> this.f_p.get() != BedRestock.I_b.MiddleClick)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-when-explodes")
            .title("Only Where Beds Explode")
            .description("Only restocks in dimensions where beds explode (Nether, End).")
            .defaultValue(false)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("wait-until-still")
            .title("Wait Until Still")
            .description("Auto Open Inventory: clicks only once you stopped moving and sprinting, like a real player with the inventory open.")
            .defaultValue(true)
            .visible(() -> this.f_p.get() == BedRestock.I_b.AutoOpenInventory)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-when-looking")
            .title("Only When Looking")
            .description("Middle Click: only picks the bed while your crosshair is on it.")
            .defaultValue(false)
            .visible(() -> this.f_p.get() == BedRestock.I_b.MiddleClick)
            .build()
      );
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Delays");
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("restock-delay")
            .title("Restock Delay")
            .description("Time after placing the bed before the restock starts (random inside the span).")
            .defaultValue(0.0, 50.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("click-delay")
            .title("Click Delay")
            .description("Auto Open Inventory: time the inventory is open before the bed is swapped in (random inside the span).")
            .defaultValue(50.0, 120.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .visible(() -> this.f_p.get() == BedRestock.I_b.AutoOpenInventory)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("close-delay")
            .title("Close Delay")
            .description("Auto Open Inventory: time after the swap before the inventory closes again (random inside the span).")
            .defaultValue(40.0, 100.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .visible(() -> this.f_p.get() == BedRestock.I_b.AutoOpenInventory)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.b();
      this.a();
   }

   private void a() {
      this.f_z = null;
      this.f_A.clear();
      this.f_B = null;
      this.f_D = -1L;
      this.f_E = -1L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemOnPacket var2 && this.mc.isSameThread() && this.mc.player != null) {
         int var7 = var2.hand() == InteractionHand.OFF_HAND ? 40 : this.mc.player.getInventory().getSelectedSlot();
         Item var4 = this.f_x[var7];
         if (com.duelsenjoyer.client.util.EntityUtil.a(var4)) {
            BlockHitResult var5 = var2.hitResult();
            BlockPos var6 = var5.getBlockPos();
            this.f_z = new BedRestock.I_c(
               var7, var4, this.f_y[var7], var6.immutable(), var6.relative(var5.getDirection()).immutable(), com.duelsenjoyer.client.util.InventoryUtil.b()
            );
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         this.b(var2);
         this.c(var2);
         this.a(var2);
      }
   }

   private void a(LocalPlayer var1) {
      for (int var2 = 0; var2 <= 8; var2++) {
         this.a(var1, var2);
      }

      this.a(var1, 40);
   }

   private void a(LocalPlayer var1, int var2) {
      ItemStack var3 = var1.getInventory().getItem(var2);
      this.f_x[var2] = var3.isEmpty() ? null : var3.getItem();
      this.f_y[var2] = var3.getCount();
   }

   private void b(LocalPlayer var1) {
      BedRestock.I_c var2 = this.f_z;
      if (var2 != null) {
         if (com.duelsenjoyer.client.util.InventoryUtil.b() - var2.f() > 10L) {
            this.f_z = null;
         } else {
            ItemStack var3 = var1.getInventory().getItem(var2.a());
            boolean var4 = var3.isEmpty() || !var3.is(var2.b()) || var3.getCount() < var2.c();
            if (var4) {
               BlockPos var5 = this.a(var2.e()) ? var2.e() : (this.a(var2.d()) ? var2.d() : null);
               if (var5 != null) {
                  this.f_z = null;
                  if (var3.isEmpty() && (!this.f_r.get() || this.b(var5))) {
                     this.f_A.removeIf(var1x -> var1x.f_a == var2.a());
                     this.f_A.add(new BedRestock.I_a(var2.a(), var2.b(), var5, System.currentTimeMillis() + (long)this.f_u.randomDouble()));
                  }
               }
            }
         }
      }
   }

   private boolean a(BlockPos var1) {
      return this.mc.level.getBlockState(var1).getBlock() instanceof BedBlock;
   }

   private boolean b(BlockPos var1) {
      try {
         BedRule var2 = (BedRule)this.mc.level.environmentAttributes().getValue(EnvironmentAttributes.BED_RULE, var1);
         if (var2 != null) {
            return var2.destroyOnUse();
         }
      } catch (RuntimeException var3) {
      }

      return this.mc.level.dimension() != Level.OVERWORLD;
   }

   private void c(LocalPlayer var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_B != null && this.mc.gui.screen() != this.f_B) {
         this.f_B = null;
         this.f_D = -1L;
      }

      while (!this.f_A.isEmpty()) {
         BedRestock.I_a var4 = this.f_A.peekFirst();
         boolean var5 = var2 - var4.f_d > 3000L || !var1.isAlive() || var1.isSpectator();
         boolean var6 = !var1.getInventory().getItem(var4.f_a).isEmpty();
         boolean var7 = this.f_p.get() == BedRestock.I_b.MiddleClick ? var4.f_a == 40 || !this.a(var4.f_c) : this.a(var1, var4.f_b) < 0;
         if (!var5 && !var6 && !var7) {
            break;
         }

         this.f_A.pollFirst();
      }

      switch ((BedRestock.I_b)this.f_p.get()) {
         case AutoOpenInventory:
            this.c(var1, var2);
            break;
         case Blatant:
            this.a(var1, var2);
            break;
         case MiddleClick:
            this.b(var1, var2);
      }

      if (this.f_p.get() != BedRestock.I_b.AutoOpenInventory) {
         this.b();
      }
   }

   private void a(LocalPlayer var1, long var2) {
      BedRestock.I_a var4 = this.f_A.peekFirst();
      if (var4 != null && var2 >= var4.f_d) {
         if ((this.mc.gui.screen() == null || MaceHelper.d() != null) && com.duelsenjoyer.client.util.InventoryUtil.i()) {
            if (this.a(var1, var4)) {
               this.f_A.pollFirst();
            }
         }
      }
   }

   private void b(LocalPlayer var1, long var2) {
      BedRestock.I_a var4 = this.f_A.peekFirst();
      if (var4 != null && var2 >= var4.f_d && this.mc.gui.screen() == null) {
         if (var1.getInventory().getSelectedSlot() == var4.f_a && var1.isWithinBlockInteractionRange(var4.f_c, 1.0)) {
            BlockState var5 = this.mc.level.getBlockState(var4.f_c);
            Item var6 = var5.getBlock().asItem();
            if (!com.duelsenjoyer.client.util.EntityUtil.a(var6) || !this.b(var1, var6)) {
               this.f_A.pollFirst();
            } else if (!this.f_t.get() || this.c(var4.f_c)) {
               this.mc.gameMode.handlePickItemFromBlock(var4.f_c, false);
               this.f_A.pollFirst();
            }
         }
      }
   }

   private void c(LocalPlayer var1, long var2) {
      BedRestock.I_a var4 = this.f_A.peekFirst();
      if (var4 != null && var2 >= var4.f_d) {
         if (MaceHelper.d() != null) {
            if (this.f_D < 0L) {
               this.f_D = var2 + (long)this.f_v.randomDouble();
            }

            boolean var5 = this.f_s.get() ? MaceHelper.e() : com.duelsenjoyer.client.util.InventoryUtil.i();
            if (var2 >= this.f_D && var5 && this.a(var1, var4)) {
               this.f_A.pollFirst();
               this.f_D = -1L;
               this.f_E = var2 + (long)this.f_w.randomDouble();
            }
         } else if (this.mc.gui.screen() == null && this.f_B == null) {
            InventoryScreen var7 = new InventoryScreen(var1);
            this.mc.gui.setScreen(var7);
            this.f_B = var7;
            this.f_C = var2;
            this.f_D = var2 + (long)this.f_v.randomDouble();
            this.f_E = -1L;
         }
      }

      if (this.f_B != null) {
         boolean var8 = var2 - this.f_C > 3000L;
         boolean var6 = !this.f_A.isEmpty() && this.f_A.peekFirst().f_d <= var2 + 100L;
         if (var8 || !var6 && this.f_E >= 0L && var2 >= this.f_E || this.f_A.isEmpty() && this.f_E < 0L) {
            this.b();
         }
      }
   }

   private boolean a(LocalPlayer var1, BedRestock.I_a var2) {
      int var3 = this.a(var1, var2.f_b);
      if (var3 >= 0 && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         return var2.f_a == 40 ? com.duelsenjoyer.client.util.InventoryUtil.d(var3) : com.duelsenjoyer.client.util.InventoryUtil.a(var3, var2.f_a);
      } else {
         return false;
      }
   }

   private int a(LocalPlayer var1, Item var2) {
      int var3 = -1;

      for (int var4 = 9; var4 <= 35; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (com.duelsenjoyer.client.util.EntityUtil.a(var5.getItem())) {
            if (!this.f_q.get() || var5.is(var2)) {
               return var4;
            }

            if (var3 < 0) {
               var3 = var4;
            }
         }
      }

      return var3;
   }

   private boolean b(LocalPlayer var1, Item var2) {
      ItemStack var3 = new ItemStack(var2);

      for (int var4 = 9; var4 <= 35; var4++) {
         if (ItemStack.isSameItemSameComponents(var3, var1.getInventory().getItem(var4))) {
            return true;
         }
      }

      return false;
   }

   private boolean c(BlockPos var1) {
      if (this.mc.hitResult instanceof BlockHitResult var2) {
         BlockPos var5 = var2.getBlockPos();
         if (var5.equals(var1)) {
            return true;
         }

         BlockState var4 = this.mc.level.getBlockState(var1);
         return var4.getBlock() instanceof BedBlock && var5.equals(var1.relative(BedBlock.getConnectedDirection(var4)));
      } else {
         return false;
      }
   }

   private void b() {
      LocalPlayer var1 = this.mc.player;
      if (this.f_B != null && var1 != null && this.mc.gui.screen() == this.f_B) {
         var1.closeContainer();
      }

      this.f_B = null;
      this.f_D = -1L;
      this.f_E = -1L;
   }

   private static final class I_a {
      final int f_a;
      final Item f_b;
      final BlockPos f_c;
      final long f_d;

      I_a(int var1, Item var2, BlockPos var3, long var4) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
      }
   }

   public enum I_b {
      AutoOpenInventory,
      Blatant,
      MiddleClick;
   }

   private record I_c(int a, Item b, int c, BlockPos d, BlockPos e, long f) {
   }
}
