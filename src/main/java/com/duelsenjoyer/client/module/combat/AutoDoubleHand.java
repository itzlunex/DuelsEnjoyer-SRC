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
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-double-hand",
         "Auto Double Hand",
         "In danger, also holds a totem in your main hand, so a second pop right after the first one does not kill you."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Switching");
      this.f_m = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("on-pop").title("After a pop").description("Hold a totem right after one of your totems popped.").defaultValue(true).build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("pop-seconds")
            .title("Seconds after pop")
            .description("How long after a pop the main-hand totem is kept.")
            .defaultValue(Integer.valueOf(3))
            .range(1, 15)
            .sliderRange(1, 10)
            .visible(this.f_m::get)
            .build()
      );
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("on-low-health").title("Low health").description("Hold a totem while your health is low.").defaultValue(true).build());
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("health")
            .title("Health")
            .description("Health (with absorption) at or below which it counts as low. 20 = full health.")
            .defaultValue(Double.valueOf(8.0))
            .range(1.0, 36.0)
            .sliderRange(1.0, 20.0)
            .decimalPlaces(0)
            .visible(this.f_o::get)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("crystals").title("End crystals nearby").description("Hold a totem while an end crystal is close.").defaultValue(false).build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("crystal-range")
            .title("Crystal range")
            .description("How close (blocks) a crystal has to be.")
            .defaultValue(Double.valueOf(5.0))
            .range(2.0, 12.0)
            .sliderRange(2.0, 12.0)
            .decimalPlaces(0)
            .visible(this.f_q::get)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("mace")
            .title("Mace attack")
            .description("Hold a totem while an enemy with a mace falls down onto you. (Anti Mace has priority: it raises your shield right before the hit.)")
            .defaultValue(true)
            .build()
      );
      this.f_t = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("falling").title("Falling").description("Hold a totem while you fall far enough to get hurt.").defaultValue(false).build());
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fall-distance")
            .title("Fall distance")
            .description("Blocks fallen before it counts.")
            .defaultValue(Double.valueOf(8.0))
            .range(3.0, 40.0)
            .sliderRange(3.0, 30.0)
            .decimalPlaces(0)
            .visible(this.f_t::get)
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("from-inventory")
            .title("Take from inventory")
            .description(
               "With your inventory or a container open: swap a totem from it into the slot you hold (like its number key over the totem). Without a screen only hotbar totems can be selected."
            )
            .defaultValue(true)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("totem-slot")
            .title("Totem slot")
            .description("Hotbar slot (1-9) that is selected first when it holds a totem.")
            .defaultValue(Integer.valueOf(9))
            .range(1, 9)
            .sliderRange(1, 9)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("switch-back").title("Switch back").description("Go back to the slot you had before once the danger is over.").defaultValue(true).build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("switch-back-delay")
            .title("Switch back after")
            .description("Ticks without danger before your previous item comes back (random inside the span).")
            .defaultValue(8.0, 14.0)
            .range(0.0, 100.0)
            .sliderRange(0.0, 40.0)
            .unit("ticks")
            .visible(this.f_x::get)
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("dont-interrupt")
            .title("Don't interrupt eating")
            .description("Waits while you eat, drink or block (switching would cancel it). Ignored at 4 health or less.")
            .defaultValue(true)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("in-screens")
            .title("Work in screens")
            .description("Also act while your inventory or a container is open (a totem is swapped into the slot you hold). Chat and other screens: nothing.")
            .defaultValue(true)
            .build()
      );
      this.chatFeedback = false;
      MaceHelper.a(this);
   }

   @Override
   public void onActivate() {
      this.c();
   }

   @Override
   public void onDeactivate() {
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
      return this.isActive() && this.f_m.get();
   }

   @Override
   public void b() {
      this.f_G = 0;
      if (!CombatHelper.a() && !AntiMace.a()) {
         this.e();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null) {
         if (!CombatHelper.a() && !AntiMace.a()) {
            if (this.d()) {
               this.f_G = 0;
               this.f_z = this.f_y.randomInt();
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
      } else if (this.f_o.get() && CrystalDamageTracker.d() <= this.f_p.get()) {
         return true;
      } else if (this.f_q.get() && CrystalDamageTracker.b() <= this.f_r.get()) {
         return true;
      } else {
         return this.f_s.get() && CrystalDamageTracker.c() < 32.0 ? true : this.f_t.get() && CrystalDamageTracker.a(this.f_u.get());
      }
   }

   private void e() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.mc.gameMode != null) {
         if (MaceHelper.a(var1.getMainHandItem())) {
            if (this.f_D != -1) {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80, 2);
            }
         } else if (!this.f_A.get() || !var1.isUsingItem() || !(CrystalDamageTracker.d() > 4.0F)) {
            if (com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 80)) {
               int var2 = var1.getInventory().getSelectedSlot();
               if (this.mc.gui.screen() == null) {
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
      if (this.f_C == -1 && !MaceHelper.a(this.mc.player.getInventory().getItem(var1))) {
         this.f_C = var1;
      }
   }

   private void t() {
      LocalPlayer var1 = this.mc.player;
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
      } else if (this.mc.gui.screen() == null && !MaceHelper.g()) {
         int var3 = this.f_C;
         this.c();
         if (var3 >= 0 && var3 != var2) {
            com.duelsenjoyer.client.util.InventoryUtil.a(var3);
         }
      }
   }
}
