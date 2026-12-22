package com.duelsenjoyer.client.module.combat;

import com.duelsenjoyer.client.mixin.HandledScreenFocusAccessor;
import com.duelsenjoyer.client.mixin.MouseCursorAccessor;
import com.mojang.blaze3d.platform.Window;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.BeforeExtract;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public final class AutoInventoryTotem extends com.duelsenjoyer.client.module.Module implements MaceHelper.I_c {
   private static final long f_m = 1000000L;
   private static final double f_n = 3.0;
   private static final long f_o = 4000000000L;
   private static AutoInventoryTotem f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.RangeSetting f_r;
   private final com.duelsenjoyer.client.setting.RangeSetting f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final MaceHelper.I_a f_u;
   private Screen f_v;
   private boolean f_w;
   private boolean f_x;
   private boolean f_y;
   private AbstractContainerScreen<?> f_z;
   private long f_A;
   private long f_B;
   private int f_C = -1;
   private int f_D = -1;
   private boolean f_E;
   private long f_F;
   private long f_G;
   private double f_H;
   private double f_I;
   private double f_J;
   private double f_K;
   private double f_L;
   private double f_M;
   private double f_N;
   private double f_O = 0.0 / 0.0;
   private double f_P = 0.0 / 0.0;
   private final double[] f_Q = new double[1];
   private final double[] f_R = new double[1];

   public AutoInventoryTotem() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-inventory-totem",
         "Auto Inventory Totem",
         "When you open your inventory, totems are swapped into your offhand and your totem slots, like pressing F and the number keys yourself. Your mouse cursor can glide along."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Hotbar totems");
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("move-cursor")
            .title("Move cursor")
            .description(
               "Your real mouse cursor visibly glides to each totem before it is swapped. Move the mouse yourself and it stops gliding; the swaps still finish."
            )
            .defaultValue(true)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("speed")
            .title("Glide time")
            .description("How long one cursor glide to a totem takes (random inside the span, a bit shorter for short distances). Lower = faster.")
            .defaultValue(70.0, 110.0)
            .range(20.0, 600.0)
            .sliderRange(20.0, 300.0)
            .unit("ms")
            .visible(this.f_q::get)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Reaction time")
            .description("Pause after opening the inventory and between two swaps (random inside the span). 0 = instant.")
            .defaultValue(40.0, 90.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 400.0)
            .unit("ms")
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("containers")
            .title("Also in chests")
            .description("Also works when you open a chest, shulker, furnace ... (your inventory part of it).")
            .defaultValue(false)
            .build()
      );
      this.f_u = new MaceHelper.I_a(this, var2, 9);
      this.chatFeedback = false;
      f_p = this;
      MaceHelper.a(this);
      ScreenEvents.AFTER_INIT.register((AfterInit)(var1x, var2x, var3, var4) -> {
         if (this.isActive() && var2x instanceof AbstractContainerScreen) {
            ScreenEvents.beforeExtract(var2x).register((BeforeExtract)(var1xx, var2xx, var3x, var4x, var5) -> {
               if (this.isActive() && (this.f_x || this.f_w || var1xx != this.f_v)) {
                  this.a(System.nanoTime());
               }
            });
         }
      });
   }

   public static boolean c() {
      return f_p != null && f_p.f_x && f_p.isActive();
   }

   @Override
   public void onActivate() {
      this.f_v = this.mc.gui.screen();
      this.f_w = false;
      this.t();
   }

   @Override
   public void onDeactivate() {
      this.f_w = false;
      this.t();
   }

   @Override
   public boolean a() {
      return this.isActive() && this.mc.gui.screen() != null;
   }

   @Override
   public void b() {
      if (this.mc.gui.screen() == this.f_v && this.f_v != null && !this.f_x) {
         this.f_w = true;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.d();
      if (this.f_x || this.f_w) {
         this.a(System.nanoTime());
      }
   }

   private void d() {
      Screen var1 = this.mc.gui.screen();
      if (var1 != this.f_v) {
         this.f_v = var1;
         this.t();
         this.f_w = var1 != null && this.a(var1);
      }
   }

   private boolean a(Screen var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 == null
         || this.mc.gameMode == null
         || !var2.isAlive()
         || var2.isSpectator()
         || !(!var2.isCreative() && var1 instanceof AbstractContainerScreen var3)
         || var1 instanceof CreativeModeInventoryScreen) {
         return false;
      } else {
         return var3.getMenu() != var2.containerMenu ? false : var1 instanceof InventoryScreen || this.f_t.get();
      }
   }

   private boolean e() {
      AutoTotem var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(AutoTotem.class);
      return var1 != null && var1.isActive();
   }

   private int a(Inventory var1) {
      if (MaceHelper.a(var1.getItem(40)) || this.e() || MaceHelper.c(40) || CombatHelper.a() && CombatHelper.a(InteractionHand.OFF_HAND)) {
         int[] var2 = this.f_u.c();

         for (int var3 = 0; var3 < var2.length; var3++) {
            int var4 = var2[var3];
            if (var4 >= 0 && !MaceHelper.a(var1.getItem(var4)) && !MaceHelper.c(var4)) {
               return var4 | MaceHelper.I_a.a(var3) << 8;
            }
         }

         return -1;
      } else {
         return 808;
      }
   }

   private int a(AbstractContainerMenu var1, int var2, int var3) {
      Inventory var4 = this.mc.player.getInventory();
      int var5 = -1;
      double var6 = 1.7976931348623157E308;
      double var8 = this.v();
      double var10 = this.w();

      for (Slot var13 : var1.slots) {
         if (var13.container == var4) {
            int var14 = MaceHelper.b(var13.getContainerSlot(), var2, false);
            if (var14 >= 0 && var14 <= var3 && !com.duelsenjoyer.client.module.player.ItemLock.a(var13.getContainerSlot(), var13.getItem())) {
               double var15 = var8 + var13.x + 8.0 - this.f_M;
               double var17 = var10 + var13.y + 8.0 - this.f_N;
               double var19 = var15 * var15 + var17 * var17 + var14 * 1.0E7;
               if (var19 < var6) {
                  var6 = var19;
                  var5 = var13.index;
               }
            }
         }
      }

      return var5;
   }

   private Slot a(AbstractContainerMenu var1, int var2) {
      if (var2 >= 0 && var2 < var1.slots.size()) {
         Slot var3 = var1.getSlot(var2);
         return var3.container == this.mc.player.getInventory() && var3.getContainerSlot() <= 35 && MaceHelper.a(var3.getItem()) ? var3 : null;
      } else {
         return null;
      }
   }

   private void t() {
      this.f_x = false;
      this.f_y = false;
      this.f_z = null;
      this.f_C = -1;
      this.f_D = -1;
      this.f_E = false;
      this.f_O = 0.0 / 0.0;
   }

   private long u() {
      return (long)(this.f_s.randomDouble() * 1000000.0);
   }

   private void a(long var1) {
      this.d();
      LocalPlayer var3 = this.mc.player;
      Screen var4 = this.mc.gui.screen();
      if (var3 != null && var4 != null && (this.f_x || this.f_w) && this.a(var4)) {
         AbstractContainerScreen var5 = (AbstractContainerScreen)var4;
         AbstractContainerMenu var6 = var5.getMenu();
         if (!this.f_x) {
            if (this.a(var3.getInventory()) < 0) {
               this.f_w = false;
               return;
            }

            this.f_w = false;
            this.f_x = true;
            this.f_z = var5;
            this.f_A = var1;
            this.f_B = var1 + this.u();
            this.f_y = !this.f_q.get() || !this.mc.isWindowActive();
            this.a(!this.f_y);
         }

         if (var1 - this.f_A > 4000000000L) {
            this.t();
         } else {
            if (!this.f_y && !this.x()) {
               this.f_y = true;
               this.f_E = false;
               this.f_O = 0.0 / 0.0;
            }

            if (var6.getCarried().isEmpty()) {
               if (var1 >= this.f_B) {
                  for (int var7 = 0; this.f_x && var7 < 4; var7++) {
                     if (this.f_C < 0) {
                        int var8 = this.a(var3.getInventory());
                        if (this.f_y) {
                           this.a(false);
                        }

                        int var9 = var8 < 0 ? -1 : this.a(var6, var8 & 0xFF, var8 >> 8);
                        if (var9 < 0) {
                           this.t();
                           return;
                        }

                        this.f_D = var8 & 0xFF;
                        this.f_C = var9;
                        if (!this.f_y) {
                           this.a(var1, var6.getSlot(var9));
                        }
                     }

                     Slot var11 = this.a(var6, this.f_C);
                     if (var11 == null) {
                        this.f_C = -1;
                        this.f_E = false;
                     } else {
                        if (this.f_E) {
                           if (!this.f_y) {
                              if (!this.b(var1, var11)) {
                                 return;
                              }

                              this.f_E = false;
                              this.f_B = var1 + a(18, 40) * 1000000L;
                              return;
                           }

                           this.f_E = false;
                        }

                        if (MaceHelper.c(this.f_D)) {
                           this.f_C = -1;
                           this.f_D = -1;
                        } else {
                           if (!MaceHelper.d(var11.index, this.f_D, false)) {
                              return;
                           }

                           this.f_C = -1;
                           this.f_D = -1;
                           long var12 = this.u();
                           if (var12 > 0L) {
                              this.f_B = var1 + var12;
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.f_w = false;
         this.t();
      }
   }

   private int v() {
      return ((HandledScreenFocusAccessor)this.f_z).duelsenjoyer$getX();
   }

   private int w() {
      return ((HandledScreenFocusAccessor)this.f_z).duelsenjoyer$getY();
   }

   private void a(boolean var1) {
      Window var2 = this.mc.getWindow();
      double[] var3 = com.duelsenjoyer.client.util.EntityUtil.c();
      this.f_Q[0] = var3[0];
      this.f_R[0] = var3[1];
      this.f_M = this.f_Q[0] * var2.getGuiScaledWidth() / Math.max(1, var2.getScreenWidth());
      this.f_N = this.f_R[0] * var2.getGuiScaledHeight() / Math.max(1, var2.getScreenHeight());
      this.f_O = var1 ? this.f_Q[0] : 0.0 / 0.0;
      this.f_P = var1 ? this.f_R[0] : 0.0 / 0.0;
   }

   private boolean x() {
      if (!this.mc.isWindowActive()) {
         return false;
      }

      if (Double.isNaN(this.f_O)) {
         return true;
      }

      double[] var1 = com.duelsenjoyer.client.util.EntityUtil.c();
      this.f_Q[0] = var1[0];
      this.f_R[0] = var1[1];
      return Math.abs(this.f_Q[0] - this.f_O) <= 3.0 && Math.abs(this.f_R[0] - this.f_P) <= 3.0;
   }

   private void a(long var1, Slot var3) {
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      this.f_E = true;
      this.f_F = var1;
      this.f_H = this.f_M;
      this.f_I = this.f_N;
      this.f_J = var4.nextDouble(-3.0, 3.0);
      this.f_K = var4.nextDouble(-3.0, 3.0);
      double var5 = Math.hypot(this.v() + var3.x + 8 + this.f_J - this.f_H, this.w() + var3.y + 8 + this.f_K - this.f_I);
      double var7 = Math.max(0.55, Math.min(1.2, 0.55 + var5 / 160.0));
      this.f_G = (long)(Math.max(15.0, this.f_r.randomDouble() * var7) * 1000000.0);
      this.f_L = var5 * var4.nextDouble(0.04, 0.12) * (var4.nextBoolean() ? 1.0 : -1.0);
   }

   private boolean b(long var1, Slot var3) {
      double var4 = this.v() + var3.x + 8 + this.f_J;
      double var6 = this.w() + var3.y + 8 + this.f_K;
      double var8 = (double)(var1 - this.f_F) / this.f_G;
      if (var8 >= 1.0) {
         this.a(var4, var6);
         return true;
      } else {
         double var10 = a(var8);
         double var12 = var4 - this.f_H;
         double var14 = var6 - this.f_I;
         double var16 = Math.max(1.0E-6, Math.hypot(var12, var14));
         double var18 = this.f_L * 4.0 * var10 * (1.0 - var10);
         this.a(this.f_H + var12 * var10 - var14 / var16 * var18, this.f_I + var14 * var10 + var12 / var16 * var18);
         return false;
      }
   }

   private void a(double var1, double var3) {
      Window var5 = this.mc.getWindow();
      var1 = Math.max(0.0, Math.min(var5.getGuiScaledWidth() - 0.5, var1));
      var3 = Math.max(0.0, Math.min(var5.getGuiScaledHeight() - 0.5, var3));
      this.f_M = var1;
      this.f_N = var3;
      if (this.mc.isWindowActive() && com.duelsenjoyer.client.util.EntityUtil.d()) {
         double var6 = var1 * var5.getScreenWidth() / Math.max(1, var5.getGuiScaledWidth());
         double var8 = var3 * var5.getScreenHeight() / Math.max(1, var5.getGuiScaledHeight());
         com.duelsenjoyer.client.util.EntityUtil.a(var6, var8);
         this.f_O = var6;
         this.f_P = var8;
         MouseCursorAccessor var10 = (MouseCursorAccessor)this.mc.mouseHandler;
         var10.duelsenjoyer$setX(this.f_O);
         var10.duelsenjoyer$setY(this.f_P);
      }
   }

   private static double a(double var0) {
      var0 = Math.max(0.0, Math.min(1.0, var0));
      return var0 * var0 * var0 * (10.0 + var0 * (-15.0 + 6.0 * var0));
   }

   private static long a(int var0, int var1) {
      return ThreadLocalRandom.current().nextLong(var0, var1 + 1L);
   }
}
