package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;

public final class AutoTotem extends com.duelsenjoyer.client.module.Module implements MaceHelper.I_c {
   private final com.duelsenjoyer.client.setting.Setting<AutoTotem.I_a> f_m;
   private final com.duelsenjoyer.client.setting.Setting<AutoTotem.I_b> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.RangeSetting f_y;
   private final com.duelsenjoyer.client.setting.RangeSetting f_z;
   private final MaceHelper.I_a f_A;
   private final MaceHelper.I_b f_B = new MaceHelper.I_b();
   private final MaceHelper.I_b f_C = new MaceHelper.I_b();
   private long f_D = -1L;
   private boolean f_E;
   private long f_F;

   public AutoTotem() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "auto-totem",
         "Auto Totem",
         "Keeps a totem in your offhand: with your inventory open from anywhere in it, without a screen from your hotbar (number key + F), or in Blatant from anywhere without opening the inventory. Can also keep totems in chosen hotbar slots."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Smart mode");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Refill");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.f_f.a("Hotbar totems");
      this.f_m = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("mode"))
                     .c("Mode"))
                  .d(
                     "Always = there is always a totem in your offhand. Smart = only when you are in danger (conditions below), so your offhand stays free otherwise."
                  ))
               .a(AutoTotem.I_a.Always))
            .a()
      );
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("source"))
                     .c("Source"))
                  .d(
                     "Legit = from the inventory only while it is open, otherwise from the hotbar (number key + F). Blatant = takes totems from anywhere in your inventory even when it is closed (a click without opening the inventory; anticheats may notice)."
                  ))
               .a(AutoTotem.I_b.Legit))
            .a()
      );
      this.f_o = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("health")
            .c("Health")
            .d("Smart: refill when your health (with absorption) is at or below this. 20 = full health.")
            .a(Double.valueOf(14.0))
            .a(1.0, 36.0)
            .b(1.0, 20.0)
            .a(0)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart)
            .c()
      );
      this.f_p = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("crystals")
            .c("End crystals nearby")
            .d("Smart: also refill when an end crystal is close to you.")
            .a(true)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart)
            .a()
      );
      this.f_q = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("crystal-range")
            .c("Crystal range")
            .d("Smart: how close (blocks) a crystal has to be.")
            .a(Double.valueOf(8.0))
            .a(2.0, 16.0)
            .b(2.0, 16.0)
            .a(0)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart && this.f_p.get())
            .c()
      );
      this.f_r = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("mace")
            .c("Mace attack")
            .d("Smart: also refill when an enemy with a mace is falling down onto you.")
            .a(true)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart)
            .a()
      );
      this.f_s = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("falling")
            .c("Falling")
            .d("Smart: also refill while you fall far enough to get hurt.")
            .a(true)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart)
            .a()
      );
      this.f_t = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("fall-distance")
            .c("Fall distance")
            .d("Smart: blocks fallen before it counts as danger.")
            .a(Double.valueOf(4.0))
            .a(2.0, 30.0)
            .b(2.0, 20.0)
            .a(0)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart && this.f_s.get())
            .c()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("elytra")
            .c("Elytra flight")
            .d("Smart: also refill while you fly with an elytra (crash damage).")
            .a(true)
            .a(() -> this.f_m.get() == AutoTotem.I_a.Smart)
            .a()
      );
      this.f_y = var3.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("delay")
            .c("Delay after pop")
            .d(
               "Waits this long after a pop before the offhand gets the next totem (random inside the span, looks more human). 0 = instant: refilled before the next tick."
            )
            .a(0.0, 0.0)
            .b(0.0, 1000.0)
            .c(0.0, 500.0)
            .a("ms")
            .a()
      );
      this.f_z = var3.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("reaction-delay")
            .c("Reaction time")
            .d("Pause before a refill that does not follow a pop (you opened your inventory, danger started), random inside the span.")
            .a(80.0, 160.0)
            .b(0.0, 1000.0)
            .c(0.0, 500.0)
            .a("ms")
            .a()
      );
      this.f_v = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("in-screens")
            .c("Work in inventory")
            .d(
               "Refill while your inventory or a container is open, from anywhere in it (like pressing F over a totem). Chat, pause menu and other screens never move items."
            )
            .a(true)
            .a()
      );
      this.f_w = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hotbar-swap")
            .c("Swap from hotbar (F)")
            .d(
               "Without a screen open, a hotbar totem goes into the offhand like pressing its number key and F; your slot comes back right after. Off = refills wait until you open your inventory."
            )
            .a(true)
            .a()
      );
      this.f_x = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("keep-main-hand")
            .c("Keep main-hand totem")
            .d("Never moves the totem you hold in your main hand (double hand) to the offhand.")
            .a(true)
            .a()
      );
      this.f_A = new MaceHelper.I_a(this, var4, 0, 180.0, 450.0);
      this.f_j = false;
      MaceHelper.a(this);
   }

   @Override
   public void g() {
      this.f_D = -1L;
      this.f_E = false;
      this.f_B.a();
      this.f_C.a();
   }

   @Override
   public boolean a() {
      return this.i();
   }

   @Override
   public void b() {
      long var1 = (long)this.f_y.d();
      if (var1 > 0L) {
         this.f_D = System.nanoTime() + var1 * 1000000L;
      } else {
         this.f_D = -1L;
         if (this.a(true)) {
            this.f_F = com.duelsenjoyer.client.util.InventoryUtil.b() + (long)com.duelsenjoyer.client.util.RotationUtil.v() + 3L;
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      if (this.f_a.player != null) {
         boolean var2 = false;
         if (this.f_D != -1L) {
            if (System.nanoTime() < this.f_D) {
               return;
            }

            this.f_D = -1L;
            var2 = true;
         }

         if (var2 || com.duelsenjoyer.client.util.InventoryUtil.b() >= this.f_F) {
            boolean var3 = var2 || this.f_m.get() == AutoTotem.I_a.Always || MaceHelper.a() < 60L || this.c();
            if (var3 && !MaceHelper.a(this.f_a.player.getOffhandItem()) && !MaceHelper.c(40)) {
               this.a(var2);
               this.f_B.a();
            } else {
               this.f_C.a();
               this.e();
            }
         }
      }
   }

   private boolean c() {
      if (ClassP.d() <= this.f_o.get()) {
         return true;
      } else if (this.f_p.get() && ClassP.b() <= this.f_q.get()) {
         return true;
      } else if (this.f_r.get() && ClassP.c() < 32.0) {
         return true;
      } else {
         return this.f_s.get() && ClassP.a(this.f_t.get()) ? true : this.f_u.get() && ClassP.e();
      }
   }

   private int d() {
      if (MaceHelper.d() != null) {
         return this.f_v.get() && MaceHelper.e() ? 1 : 0;
      } else if (this.f_n.get() != AutoTotem.I_b.Blatant || this.f_a.gui.screen() != null && !(this.f_a.gui.screen() instanceof ChatScreen)) {
         return this.f_a.gui.screen() == null && this.f_w.get() ? 2 : 0;
      } else {
         return 3;
      }
   }

   private boolean a(boolean var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && !MaceHelper.a(var2.getOffhandItem())) {
         if ((!CombatHelper.a() || !CombatHelper.a(InteractionHand.OFF_HAND)) && !InstantShield.a()) {
            int var3 = this.d();
            if (var3 == 0) {
               this.f_C.a();
               return false;
            }

            if (var3 == 2 && CombatHelper.a()) {
               return false;
            }

            if (!var1 && !this.f_C.a(true, this.f_z)) {
               return false;
            }

            if (var3 == 3) {
               if (MaceHelper.c(40)) {
                  return false;
               }

               int var4 = MaceHelper.a(40, this.f_x.get(), 3);
               if (var4 >= 0 && MaceHelper.a(var4, 40)) {
                  this.f_E = false;
                  this.f_C.a();
                  return true;
               }
            } else if (MaceHelper.a(this.f_x.get(), var3 == 2)) {
               this.f_E = false;
               this.f_C.a();
               return true;
            }

            if (!this.f_E && MaceHelper.a(40, false, 3) < 0 && MaceHelper.a(false) < 0) {
               this.f_E = true;
               this.b("No totems left.");
            }

            return false;
         } else {
            return false;
         }
      } else {
         this.f_E = false;
         this.f_C.a();
         return false;
      }
   }

   private void e() {
      LocalPlayer var1 = this.f_a.player;
      if (this.f_A.b() != 0 && this.f_v.get() && MaceHelper.e() && !AutoInventoryTotem.c() && !CombatHelper.a()) {
         int var2 = var1.isUsingItem() && var1.getUsedItemHand() == InteractionHand.MAIN_HAND ? var1.getInventory().getSelectedSlot() : -1;
         int var3 = this.f_A.a(this.f_x.get(), var2);
         if (this.f_B.a(var3 >= 0, this.f_A.f_e)) {
            if (MaceHelper.c(var3 >> 8, var3 & 0xFF, false)) {
               this.f_B.a(this.f_A.f_e);
            }
         }
      } else {
         this.f_B.a();
      }
   }

   public enum I_a {
      Always,
      Smart;
   }

   public enum I_b {
      Legit,
      Blatant;
   }
}
