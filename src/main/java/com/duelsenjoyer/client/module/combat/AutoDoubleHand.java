package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class AutoDoubleHand extends com.duelsenjoyer.client.module.Module implements MaceHelper.I_c {
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.RangeSetting f_y;
   private int f_z = 10;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private int f_C = -1;
   private int f_D = -1;
   private int f_E = -1;
   private Item f_F;
   private int f_G;
   private int f_H = -1;

   public AutoDoubleHand() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "auto-double-hand",
         "Auto Double Hand",
         "In danger, also holds a totem in your main hand, so a second pop right after the first one does not kill you."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Switching");
      this.f_m = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("on-pop").c("After a pop").d("Hold a totem right after one of your totems popped.").a(true).a()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("pop-seconds")
            .c("Seconds after pop")
            .d("How long after a pop the main-hand totem is kept.")
            .a(Integer.valueOf(3))
            .a(1, 15)
            .b(1, 10)
            .a(this.f_m::get)
            .a()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("on-low-health").c("Low health").d("Hold a totem while your health is low.").a(true).a());
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("health")
            .c("Health")
            .d("Health (with absorption) at or below which it counts as low. 20 = full health.")
            .a(Double.valueOf(8.0))
            .a(1.0, 36.0)
            .b(1.0, 20.0)
            .a(0)
            .a(this.f_o::get)
            .c()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("crystals").c("End crystals nearby").d("Hold a totem while an end crystal is close.").a(false).a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("crystal-range")
            .c("Crystal range")
            .d("How close (blocks) a crystal has to be.")
            .a(Double.valueOf(5.0))
            .a(2.0, 12.0)
            .b(2.0, 12.0)
            .a(0)
            .a(this.f_q::get)
            .c()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("mace")
            .c("Mace attack")
            .d("Hold a totem while an enemy with a mace falls down onto you. (Anti Mace has priority: it raises your shield right before the hit.)")
            .a(true)
            .a()
      );
      this.f_t = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("falling").c("Falling").d("Hold a totem while you fall far enough to get hurt.").a(false).a());
      this.f_u = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("fall-distance")
            .c("Fall distance")
            .d("Blocks fallen before it counts.")
            .a(Double.valueOf(8.0))
            .a(3.0, 40.0)
            .b(3.0, 30.0)
            .a(0)
            .a(this.f_t::get)
            .c()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("from-inventory")
            .c("Take from inventory")
            .d(
               "With your inventory or a container open: swap a totem from it into the slot you hold (like its number key over the totem). Without a screen only hotbar totems can be selected."
            )
            .a(true)
            .a()
      );
      this.f_w = var2.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("totem-slot")
            .c("Totem slot")
            .d("Hotbar slot (1-9) that is selected first when it holds a totem.")
            .a(Integer.valueOf(9))
            .a(1, 9)
            .b(1, 9)
            .a()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("switch-back").c("Switch back").d("Go back to the slot you had before once the danger is over.").a(true).a()
      );
      this.f_y = var2.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("switch-back-delay")
            .c("Switch back after")
            .d("Ticks without danger before your previous item comes back (random inside the span).")
            .a(8.0, 14.0)
            .b(0.0, 100.0)
            .c(0.0, 40.0)
            .a("ticks")
            .a(this.f_x::get)
            .a()
      );
      this.f_A = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("dont-interrupt")
            .c("Don't interrupt eating")
            .d("Waits while you eat, drink or block (switching would cancel it). Ignored at 4 health or less.")
            .a(true)
            .a()
      );
      this.f_B = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("in-screens")
            .c("Work in screens")
            .d("Also act while your inventory or a container is open (a totem is swapped into the slot you hold). Chat and other screens: nothing.")
            .a(true)
            .a()
      );
      this.f_j = false;
      MaceHelper.a(this);
   }

   @Override
   public void g() {
      this.c();
   }

   @Override
   public void h() {
      this.c();
   }

   private void c() {
      this.f_C = -1;
      this.f_D = -1;
      this.f_E = -1;
      this.f_F = null;
      this.f_H = -1;
      this.f_G = 0;
      com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
   }

   @Override
   public boolean a() {
      return this.i() && this.f_m.get();
   }

   @Override
   public void b() {
      this.f_G = 0;
      if (!CombatHelper.a() && !AntiMace.a()) {
         this.e();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null) {
         if (!CombatHelper.a() && !AntiMace.a()) {
            if (this.d()) {
               this.f_G = 0;
               this.f_z = this.f_y.e();
               this.e();
            } else if (this.f_D != -1 && ++this.f_G > this.f_z) {
               this.t();
            } else if (this.f_D != -1) {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80, 2);
            }
         }
      }
   }

   private boolean d() {
      if (this.f_m.get() && MaceHelper.a() < this.f_n.get().intValue() * 20L) {
         return true;
      } else if (this.f_o.get() && ClassP.d() <= this.f_p.get()) {
         return true;
      } else if (this.f_q.get() && ClassP.b() <= this.f_r.get()) {
         return true;
      } else {
         return this.f_s.get() && ClassP.c() < 32.0 ? true : this.f_t.get() && ClassP.a(this.f_u.get());
      }
   }

   private void e() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 != null && this.f_a.gameMode != null) {
         if (MaceHelper.a(var1.getMainHandItem())) {
            if (this.f_D != -1) {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80, 2);
            }
         } else if (!this.f_A.get() || !var1.isUsingItem() || !(ClassP.d() > 4.0F)) {
            if (com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80)) {
               int var2 = var1.getInventory().getSelectedSlot();
               if (this.f_a.gui.screen() == null) {
                  int var5 = MaceHelper.d(this.f_w.get() - 1);
                  if (var5 >= 0 && !MaceHelper.g()) {
                     com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80, 2);
                     this.a(com.duelsenjoyer.client.util.CombatTimingUtil.a(var2, var5));
                     com.duelsenjoyer.client.util.InventoryUtil.a(var5);
                     this.f_D = var5;
                  }
               } else if (this.f_B.get() && this.f_v.get() && MaceHelper.e() && (this.f_E == -1 || var1.getMainHandItem().isEmpty())) {
                  int var3 = MaceHelper.a(var2, true, 1);
                  if (var3 >= 0) {
                     ItemStack var4 = var1.getInventory().getItem(var2);
                     if (MaceHelper.c(var3, var2, false)) {
                        com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80, 2);
                        if (this.f_E == -1) {
                           this.f_E = var3;
                           this.f_H = var2;
                           this.f_F = var4.getItem();
                        }

                        this.f_D = var2;
                     }
                  }
               }
            }
         }
      }
   }

   private void a(int var1) {
      if (this.f_C == -1 && !MaceHelper.a(this.f_a.player.getInventory().getItem(var1))) {
         this.f_C = var1;
      }
   }

   private void t() {
      LocalPlayer var1 = this.f_a.player;
      int var2 = this.f_D;
      if (var1 == null || !this.f_x.get() || !com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80) || var1.getInventory().getSelectedSlot() != var2) {
         this.c();
      } else if (this.f_E >= 0 && this.f_H == var2) {
         int var5 = this.f_E;
         Item var4 = this.f_F;
         com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
         if (var4 != null && var1.getInventory().getItem(var5).getItem() == var4 && MaceHelper.a(var1.getInventory().getItem(var2))) {
            if (MaceHelper.e() && MaceHelper.c(var5, var2, false)) {
               this.c();
            }
         } else {
            this.c();
         }
      } else if (this.f_a.gui.screen() == null && !MaceHelper.g()) {
         int var3 = this.f_C;
         this.c();
         if (var3 >= 0 && var3 != var2) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var3);
         }
      }
   }
}
