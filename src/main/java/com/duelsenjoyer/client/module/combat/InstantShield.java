package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;

public final class InstantShield extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_m;
   private final com.duelsenjoyer.client.setting.Setting<InstantShield.I_b> f_n;
   private final com.duelsenjoyer.client.setting.Setting<InstantShield.I_a> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private boolean f_q;
   private InteractionHand f_r;
   private int f_s = -1;
   private int f_t = -1;
   private long f_u = -1L;
   private int f_v = -1;
   private int f_w = -1;
   private long f_x;
   private boolean f_y;
   private static InstantShield f_z;

   public InstantShield() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "instant-shield",
         "Instant Shield",
         "Raises your shield the moment you press a key (grabs it from your hotbar if needed)."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_m = var1.add(new com.duelsenjoyer.client.setting.KeybindSetting.Builder().name("key").title("Shield key").description("Key or mouse button that raises the shield. Set this first!").build());
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mode"))
                     .title("Mode"))
                  .description("Hold = shield up while the key is held. Toggle = press once to raise, again to lower."))
               .defaultValue(InstantShield.I_b.Hold))
            .build()
      );
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("grab"))
                     .title("No shield in hand"))
                  .description(
                     "Into offhand = swaps a hotbar shield into your offhand like number key + F (your offhand item comes back afterwards). Into main hand = switches to the hotbar shield. Don't grab = only a shield already in a hand. Shields in the inventory cannot be grabbed without opening it."
                  ))
               .defaultValue(InstantShield.I_a.Offhand))
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("swap-back")
            .title("Put back afterwards")
            .description("When the shield goes down, put it back where it came from and restore what you held before.")
            .defaultValue(true)
            .visible(() -> this.f_o.get() != InstantShield.I_a.Off)
            .build()
      );
      this.chatFeedback = false;
      f_z = this;
   }

   @Override
   public void onActivate() {
      this.f_q = false;
      this.f_y = false;
   }

   @Override
   public void onDeactivate() {
      this.d();
      if (this.f_v >= 0 || this.f_w >= 0) {
         com.duelsenjoyer.client.event.EventBus.subscribe(new Object() {
            @com.duelsenjoyer.client.event.EventHandler
            private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
               if (!InstantShield.this.isActive()) {
                  InstantShield.this.e();
               }

               if (InstantShield.this.isActive() || InstantShield.this.f_v < 0 && InstantShield.this.f_w < 0) {
                  com.duelsenjoyer.client.event.EventBus.unsubscribe(this);
               }
            }
         });
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      if (this.mc.player != null && this.mc.gui.screen() == null && var1.f_d != -1 && this.f_m.get().a(var1.f_a, var1.f_b)) {
         if (this.f_n.get() == InstantShield.I_b.Hold) {
            if (var1.f_d == 1) {
               this.f_q = true;
               this.b();
            } else {
               this.f_q = false;
               this.d();
            }
         } else if (var1.f_d == 1) {
            this.f_q = !this.f_q;
            if (this.f_q) {
               this.b();
            } else {
               this.d();
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      if (this.mc.player != null) {
         if (this.f_n.get() == InstantShield.I_b.Hold && this.f_q && this.mc.gui.screen() == null && !this.f_m.get().g()) {
            this.f_q = false;
         }

         if (!this.f_q) {
            if (CombatHelper.a(this) || this.f_r != null || this.f_s >= 0) {
               this.d();
            }

            this.e();
         } else {
            if (this.f_r == null || !CombatHelper.a(this.f_r)) {
               this.b();
            }

            if (this.f_r == InteractionHand.MAIN_HAND) {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 90, 2);
            }
         }
      }
   }

   private void b() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.mc.gameMode != null && !AntiMace.a()) {
         if (this.f_r == null || !CombatHelper.a(this.f_r)) {
            InteractionHand var2 = this.f_r != null && CombatHelper.b(var1.getItemInHand(this.f_r)) ? this.f_r : this.b(var1);
            if (var2 != null) {
               this.f_y = false;
               this.f_r = var2;
               this.f_u = -1L;
               if (var2 == InteractionHand.OFF_HAND && this.f_v >= 0 && this.f_s < 0) {
                  this.f_s = this.f_v;
               }

               if (this.f_w >= 0 && this.f_t < 0) {
                  this.f_t = this.f_w;
               }

               this.f_v = -1;
               this.f_w = -1;
               CombatHelper.a(this, var2, false, 0.0F, 0.0F);
            } else if (!this.c()) {
               if (!this.f_y) {
                  this.f_y = true;
                  this.warning(this.a(var1) ? "Your shield is disabled right now." : "No shield found.");
               }
            }
         }
      }
   }

   private boolean a(LocalPlayer var1) {
      if (CombatHelper.a(var1.getOffhandItem())) {
         return true;
      }

      for (int var2 = 0; var2 < 36; var2++) {
         if (CombatHelper.a(var1.getInventory().getItem(var2))) {
            return true;
         }
      }

      return false;
   }

   private InteractionHand b(LocalPlayer var1) {
      if (CombatHelper.b(var1.getOffhandItem())) {
         return InteractionHand.OFF_HAND;
      }

      if (CombatHelper.b(var1.getMainHandItem())) {
         return InteractionHand.MAIN_HAND;
      }

      InstantShield.I_a var2 = this.f_o.get();
      if (var2 != InstantShield.I_a.Off && this.mc.gui.screen() == null && !this.c()) {
         Inventory var3 = var1.getInventory();
         int var4 = -1;

         for (int var5 = 0; var5 < 9; var5++) {
            if (CombatHelper.b(var3.getItem(var5))) {
               var4 = var5;
               break;
            }
         }

         if (var4 < 0) {
            return null;
         }

         if (var2 == InstantShield.I_a.Offhand) {
            if (MaceHelper.b(var4)) {
               this.f_s = var4;
               this.f_u = com.duelsenjoyer.client.util.InventoryUtil.b() + 40L;
            }

            return null;
         } else if (!MaceHelper.g() && com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 90, 2)) {
            int var6 = com.duelsenjoyer.client.util.CombatTimingUtil.a(var3.getSelectedSlot(), var4);
            if (this.f_t < 0) {
               this.f_t = var6;
            }

            com.duelsenjoyer.client.util.InventoryUtil.a(var4);
            return InteractionHand.MAIN_HAND;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean c() {
      return com.duelsenjoyer.client.util.InventoryUtil.b() < this.f_u;
   }

   public static boolean a() {
      return f_z != null && (f_z.f_v >= 0 || f_z.c());
   }

   private void d() {
      CombatHelper.b(this);
      LocalPlayer var1 = this.mc.player;
      int var2 = this.f_s;
      int var3 = this.f_t;
      this.f_r = null;
      this.f_s = -1;
      this.f_t = -1;
      this.f_u = -1L;
      boolean var4 = com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 90);
      com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
      if (var1 != null && this.f_p.get()) {
         if (!var4) {
            var3 = -1;
         }

         if (var2 >= 0) {
            this.f_v = var2;
         }

         if (var3 >= 0) {
            this.f_w = var3;
         }

         this.f_x = com.duelsenjoyer.client.util.InventoryUtil.b() + 100L;
         this.e();
      }
   }

   private void e() {
      LocalPlayer var1 = this.mc.player;
      if (this.f_v >= 0 || this.f_w >= 0) {
         if (var1 == null || com.duelsenjoyer.client.util.InventoryUtil.b() > this.f_x) {
            this.f_v = -1;
            this.f_w = -1;
         } else if (this.mc.gui.screen() == null) {
            if (this.f_v >= 0) {
               if (!CombatHelper.a(var1.getOffhandItem()) || !MaceHelper.b(this.f_v)) {
                  return;
               }

               this.f_v = -1;
            }

            if (this.f_w >= 0 && !MaceHelper.g()) {
               if (this.f_w != var1.getInventory().getSelectedSlot()) {
                  com.duelsenjoyer.client.util.InventoryUtil.a(this.f_w);
               }

               this.f_w = -1;
            }
         }
      }
   }

   public enum I_a {
      Offhand("Into offhand"),
      MainHand("Into main hand"),
      Off("Don't grab");

      private final String label;

      I_a(String var3) {
         this.label = var3;
      }

      @Override
      public String toString() {
         return this.label;
      }
   }

   public enum I_b {
      Hold,
      Toggle;
   }
}
