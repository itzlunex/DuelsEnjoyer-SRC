package com.duelsenjoyer.client.d.a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;

public final class C_w extends com.duelsenjoyer.client.d.C_b {
   private final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.g.C_w> f_m;
   private final com.duelsenjoyer.client.e.C_o<C_w.I_b> f_n;
   private final com.duelsenjoyer.client.e.C_o<C_w.I_a> f_o;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p;
   private boolean f_q;
   private InteractionHand f_r;
   private int f_s = -1;
   private int f_t = -1;
   private long f_u = -1L;
   private int f_v = -1;
   private int f_w = -1;
   private long f_x;
   private boolean f_y;
   private static C_w f_z;

   public C_w() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "instant-shield",
         "Instant Shield",
         "Raises your shield the moment you press a key (grabs it from your hotbar if needed)."
      );
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_m = var1.a(new com.duelsenjoyer.client.e.C_l.I_a().b("key").c("Shield key").d("Key or mouse button that raises the shield. Set this first!").a());
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("mode"))
                     .c("Mode"))
                  .d("Hold = shield up while the key is held. Toggle = press once to raise, again to lower."))
               .a(C_w.I_b.Hold))
            .a()
      );
      this.f_o = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("grab"))
                     .c("No shield in hand"))
                  .d(
                     "Into offhand = swaps a hotbar shield into your offhand like number key + F (your offhand item comes back afterwards). Into main hand = switches to the hotbar shield. Don't grab = only a shield already in a hand. Shields in the inventory cannot be grabbed without opening it."
                  ))
               .a(C_w.I_a.Offhand))
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("swap-back")
            .c("Put back afterwards")
            .d("When the shield goes down, put it back where it came from and restore what you held before.")
            .a(true)
            .a(() -> this.f_o.get() != C_w.I_a.Off)
            .a()
      );
      this.f_j = false;
      f_z = this;
   }

   @Override
   public void g() {
      this.f_q = false;
      this.f_y = false;
   }

   @Override
   public void h() {
      this.d();
      if (this.f_v >= 0 || this.f_w >= 0) {
         com.duelsenjoyer.client.a.C_d.a(new Object() {
            @com.duelsenjoyer.client.a.C_e
            private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
               if (!C_w.this.i()) {
                  C_w.this.e();
               }

               if (C_w.this.i() || C_w.this.f_v < 0 && C_w.this.f_w < 0) {
                  com.duelsenjoyer.client.a.C_d.b(this);
               }
            }
         });
      }
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_g var1) {
      if (this.f_a.player != null && this.f_a.gui.screen() == null && var1.f_d != -1 && this.f_m.get().a(var1.f_a, var1.f_b)) {
         if (this.f_n.get() == C_w.I_b.Hold) {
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

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      if (this.f_a.player != null) {
         if (this.f_n.get() == C_w.I_b.Hold && this.f_q && this.f_a.gui.screen() == null && !this.f_m.get().g()) {
            this.f_q = false;
         }

         if (!this.f_q) {
            if (C_af.a(this) || this.f_r != null || this.f_s >= 0) {
               this.d();
            }

            this.e();
         } else {
            if (this.f_r == null || !C_af.a(this.f_r)) {
               this.b();
            }

            if (this.f_r == InteractionHand.MAIN_HAND) {
               com.duelsenjoyer.client.g.C_s.a(this, 90, 2);
            }
         }
      }
   }

   private void b() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 != null && this.f_a.gameMode != null && !C_b.a()) {
         if (this.f_r == null || !C_af.a(this.f_r)) {
            InteractionHand var2 = this.f_r != null && C_af.b(var1.getItemInHand(this.f_r)) ? this.f_r : this.b(var1);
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
               C_af.a(this, var2, false, 0.0F, 0.0F);
            } else if (!this.c()) {
               if (!this.f_y) {
                  this.f_y = true;
                  this.b(this.a(var1) ? "Your shield is disabled right now." : "No shield found.");
               }
            }
         }
      }
   }

   private boolean a(LocalPlayer var1) {
      if (C_af.a(var1.getOffhandItem())) {
         return true;
      }

      for (int var2 = 0; var2 < 36; var2++) {
         if (C_af.a(var1.getInventory().getItem(var2))) {
            return true;
         }
      }

      return false;
   }

   private InteractionHand b(LocalPlayer var1) {
      if (C_af.b(var1.getOffhandItem())) {
         return InteractionHand.OFF_HAND;
      }

      if (C_af.b(var1.getMainHandItem())) {
         return InteractionHand.MAIN_HAND;
      }

      C_w.I_a var2 = this.f_o.get();
      if (var2 != C_w.I_a.Off && this.f_a.gui.screen() == null && !this.c()) {
         Inventory var3 = var1.getInventory();
         int var4 = -1;

         for (int var5 = 0; var5 < 9; var5++) {
            if (C_af.b(var3.getItem(var5))) {
               var4 = var5;
               break;
            }
         }

         if (var4 < 0) {
            return null;
         }

         if (var2 == C_w.I_a.Offhand) {
            if (C_al.b(var4)) {
               this.f_s = var4;
               this.f_u = com.duelsenjoyer.client.g.C_v.b() + 40L;
            }

            return null;
         } else if (!C_al.g() && com.duelsenjoyer.client.g.C_s.a(this, 90, 2)) {
            int var6 = com.duelsenjoyer.client.g.C_s.a(var3.getSelectedSlot(), var4);
            if (this.f_t < 0) {
               this.f_t = var6;
            }

            com.duelsenjoyer.client.g.C_v.a(var4);
            return InteractionHand.MAIN_HAND;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean c() {
      return com.duelsenjoyer.client.g.C_v.b() < this.f_u;
   }

   public static boolean a() {
      return f_z != null && (f_z.f_v >= 0 || f_z.c());
   }

   private void d() {
      C_af.b(this);
      LocalPlayer var1 = this.f_a.player;
      int var2 = this.f_s;
      int var3 = this.f_t;
      this.f_r = null;
      this.f_s = -1;
      this.f_t = -1;
      this.f_u = -1L;
      boolean var4 = com.duelsenjoyer.client.g.C_s.a(this, 90);
      com.duelsenjoyer.client.g.C_s.a(this);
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

         this.f_x = com.duelsenjoyer.client.g.C_v.b() + 100L;
         this.e();
      }
   }

   private void e() {
      LocalPlayer var1 = this.f_a.player;
      if (this.f_v >= 0 || this.f_w >= 0) {
         if (var1 == null || com.duelsenjoyer.client.g.C_v.b() > this.f_x) {
            this.f_v = -1;
            this.f_w = -1;
         } else if (this.f_a.gui.screen() == null) {
            if (this.f_v >= 0) {
               if (!C_af.a(var1.getOffhandItem()) || !C_al.b(this.f_v)) {
                  return;
               }

               this.f_v = -1;
            }

            if (this.f_w >= 0 && !C_al.g()) {
               if (this.f_w != var1.getInventory().getSelectedSlot()) {
                  com.duelsenjoyer.client.g.C_v.a(this.f_w);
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
