package com.duelsenjoyer.client.d.a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class C_t extends com.duelsenjoyer.client.d.C_b implements C_al.I_c {
   private static C_t f_m;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_q;
   private boolean f_r;
   private int f_s = -1;
   private int f_t = -1;
   private Item f_u;

   public C_t() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "gui-double-hand",
         "Doublehand on GUI",
         "While your inventory or a container is open, keeps a totem in your offhand AND your main hand."
      );
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("offhand")
            .c("Offhand totem")
            .d("Keep a totem in the offhand while your inventory or a container is open.")
            .a(true)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("main-hand")
            .c("Main-hand totem")
            .d("Keep a totem in the main hand while your inventory or a container is open.")
            .a(true)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("from-inventory")
            .c("Take from inventory")
            .d("Swap a totem from your inventory or hotbar into the slot you are holding.")
            .a(true)
            .a(this.f_o::get)
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("switch-back")
            .c("Switch back on close")
            .d("When you close the screen, your previous item is swapped back into your hand first.")
            .a(true)
            .a()
      );
      this.f_j = false;
      f_m = this;
      C_al.a(this);
   }

   public static void c() {
      if (f_m != null && f_m.i() && f_m.f_s != -1) {
         f_m.u();
      }
   }

   @Override
   public void g() {
      this.f_r = false;
      this.d();
   }

   @Override
   public void h() {
      if (this.f_r) {
         this.u();
      }

      this.f_r = false;
      this.d();
      com.duelsenjoyer.client.g.C_s.a(this);
   }

   private void d() {
      this.f_s = -1;
      this.f_t = -1;
      this.f_u = null;
   }

   private boolean e() {
      return C_al.d() != null;
   }

   @Override
   public boolean a() {
      return this.i() && this.e();
   }

   @Override
   public void b() {
      this.t();
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      if (this.f_a.player != null) {
         boolean var2 = this.e();
         if (var2) {
            this.t();
         } else if (this.f_r) {
            this.d();
            com.duelsenjoyer.client.g.C_s.a(this);
         }

         this.f_r = var2;
      }
   }

   private void t() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 != null && C_al.e() && !C_af.a()) {
         int var2 = var1.getInventory().getSelectedSlot();
         if (this.f_n.get() && !C_al.a(var1.getOffhandItem()) && !C_g.c()) {
            C_al.a(this.f_o.get(), false);
         }

         if (this.f_o.get()) {
            if (C_al.a(var1.getMainHandItem())) {
               if (this.f_s != -1) {
                  com.duelsenjoyer.client.g.C_s.a(this, 70, 2);
               }
            } else if (this.f_p.get() && com.duelsenjoyer.client.g.C_s.a(this, 70) && !C_al.c(var2)) {
               int var3 = C_al.a(var2, true, 2);
               if (var3 >= 0) {
                  ItemStack var4 = var1.getInventory().getItem(var2);
                  if (C_al.c(var3, var2, false)) {
                     com.duelsenjoyer.client.g.C_s.a(this, 70, 2);
                     if (this.f_t == -1) {
                        this.f_t = var3;
                        this.f_u = var4.getItem();
                     }

                     this.f_s = var2;
                  }
               }
            }
         }
      }
   }

   private void u() {
      LocalPlayer var1 = this.f_a.player;
      int var2 = this.f_s;
      int var3 = this.f_t;
      Item var4 = this.f_u;
      boolean var5 = com.duelsenjoyer.client.g.C_s.a(this, 70);
      this.d();
      com.duelsenjoyer.client.g.C_s.a(this);
      if (var1 != null && this.f_q.get() && var2 >= 0 && var3 >= 0 && var5 && var1.getInventory().getSelectedSlot() == var2) {
         if (var4 != null && var1.getInventory().getItem(var3).getItem() == var4 && C_al.a(var1.getInventory().getItem(var2))) {
            C_al.c(var3, var2, true);
         }
      }
   }
}
