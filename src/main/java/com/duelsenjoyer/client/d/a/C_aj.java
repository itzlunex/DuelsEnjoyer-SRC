package com.duelsenjoyer.client.d.a;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class C_aj extends com.duelsenjoyer.client.d.C_b {
   private final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.g.C_w> f_m;
   private final com.duelsenjoyer.client.e.C_o<C_aj.I_b> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private final com.duelsenjoyer.client.e.C_n f_p;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_q;
   private final com.duelsenjoyer.client.e.C_o<C_aj.I_a> f_r;
   private final com.duelsenjoyer.client.e.C_o<C_aj.I_c> f_s;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_t;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_u;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_v;
   private boolean f_w;
   private long f_x;
   private int f_y = -1;
   private int f_z = -1;
   private long f_A;
   private long f_B;
   private final Object f_C = new Object();

   public C_aj() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "spear-swap",
         "Spear Swap",
         "Press a key: instantly jabs (and lunges) with your spear using attribute swapping, no waiting for the spear to charge."
      );
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      com.duelsenjoyer.client.e.C_q var2 = this.f_f.a("Spear");
      this.f_m = var1.a(
         new com.duelsenjoyer.client.e.C_l.I_a()
            .b("lunge-key")
            .c("Lunge Key")
            .d("Press it to jab and lunge with your spear right away. Hold it to keep lunging when Chain Lunges is on.")
            .a()
      );
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("swap-mode"))
                     .c("Swap Mode"))
                  .d(
                     "Silent = the spear is only selected for the jab itself, your hand never changes. Visible = the spear really stays in your hand after the jab."
                  ))
               .a(C_aj.I_b.Silent))
            .a()
      );
      this.f_s = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("only-when"))
                     .c("Only When"))
                  .d("Anywhere = always. On Ground = only while you stand. In Air = only while you jump or fall."))
               .a(C_aj.I_c.Anywhere))
            .a()
      );
      this.f_r = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("lunge-direction"))
                     .c("Lunge Direction"))
                  .d(
                     "Camera = jab and lunge where you look (even if another module turns your head). Level = where you look, but held level: the strongest push forward. Server = wherever your head currently points (for example at the Silent Aim target)."
                  ))
               .a(C_aj.I_a.Camera))
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("chain-lunges")
            .c("Chain Lunges")
            .d("While you hold the key, it lunges again every time it is charged.")
            .a(true)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("swap-back")
            .c("Swap Back")
            .d("Visible: switches back to the item you held before after the lunge.")
            .a(true)
            .a(() -> this.f_n.get() == C_aj.I_b.Visible)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("return-delay")
            .c("Return Delay")
            .d("Visible: time between the jab and the swap back, random inside the span.")
            .a(60.0, 120.0)
            .b(0.0, 1500.0)
            .c(0.0, 600.0)
            .a("ms")
            .a(() -> this.f_n.get() == C_aj.I_b.Visible && this.f_o.get())
            .a()
      );
      this.f_v = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("hints")
            .c("Hints")
            .d("Short message above the hotbar when it cannot work (no spear, too hungry for Lunge, in water ...).")
            .a(true)
            .a()
      );
      this.f_t = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("prefer-lunge")
            .c("Prefer Lunge")
            .d("Picks the spear with the highest Lunge level when you have several.")
            .a(true)
            .a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("require-lunge").c("Only Lunge Spears").d("Ignores spears without the Lunge enchantment.").a(false).a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_w = false;
      this.f_x = 0L;
      this.f_y = -1;
      this.f_z = -1;
   }

   @Override
   public void h() {
      this.a();
      com.duelsenjoyer.client.g.C_ag.a(this.f_C);
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null && this.f_a.gameMode != null) {
         boolean var3 = this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen;
         boolean var4 = this.f_a.gui.screen() == null && this.f_m.get().g();
         boolean var5 = var4 && !this.f_w;
         this.f_w = var4;
         long var6 = System.currentTimeMillis();
         if (this.f_y >= 0 && var2.getInventory().getSelectedSlot() != this.f_y) {
            this.f_y = -1;
            this.f_z = -1;
         }

         if (var3 && !var2.isDeadOrDying()) {
            if (var5) {
               this.f_x = var6 + 1500L;
            } else if (var4 && this.f_q.get() && this.f_x == 0L) {
               this.f_x = var6 + 1500L;
            }

            if (this.f_x != 0L) {
               if (var6 > this.f_x) {
                  this.f_x = 0L;
               } else if (this.a(var2, var5)) {
                  this.f_x = 0L;
                  this.f_A = var6 + (long)this.f_p.d();
               }
            }

            if (this.f_y >= 0 && this.f_x == 0L && (!var4 || !this.f_q.get()) && var6 >= this.f_A) {
               this.a();
            }
         } else {
            this.f_x = 0L;
         }
      } else {
         this.f_w = false;
         this.f_x = 0L;
         this.f_y = -1;
      }
   }

   private boolean a(LocalPlayer var1, boolean var2) {
      if (var1.isSpectator() || !this.a(var1) || var1.isUsingItem()) {
         return false;
      }

      if (var1.isPassenger()) {
         if (var2) {
            this.a("Spear Swap: you cannot jab while riding");
         }

         this.f_x = 0L;
         return false;
      } else {
         int var3 = com.duelsenjoyer.client.g.C_ak.a(var1, this.f_t.get() ? 1 : 0, this.f_u.get());
         if (var3 < 0) {
            this.a(this.f_u.get() ? "Spear Swap: no Lunge spear in your hotbar" : "Spear Swap: no spear in your hotbar");
            this.f_x = 0L;
            return false;
         }

         ItemStack var4 = var1.getInventory().getItem(var3);
         if (!com.duelsenjoyer.client.g.C_ak.a(var1, var4)) {
            return false;
         }

         if (var2) {
            this.a(var1, var4);
         }

         boolean var5 = this.f_n.get() == C_aj.I_b.Silent;
         int var6 = var1.getInventory().getSelectedSlot();
         if (!var5 && var6 != var3 && this.f_y < 0) {
            this.f_z = var6;
         }

         Runnable var7 = () -> {
            LocalPlayer var3x = this.f_a.player;
            if (var3x != null && this.f_a.gameMode != null && com.duelsenjoyer.client.g.C_ak.a(var3x.getInventory().getItem(var3))) {
               if (var5) {
                  com.duelsenjoyer.client.g.C_ak.a(var3);
               } else {
                  if (var3x.getInventory().getSelectedSlot() != var3) {
                     com.duelsenjoyer.client.g.C_v.a(var3);
                  }

                  this.f_y = var3;
                  com.duelsenjoyer.client.g.C_ak.a();
               }
            }
         };
         switch ((C_aj.I_a)this.f_r.get()) {
            case Camera:
               com.duelsenjoyer.client.g.C_ag.a(this.f_C, var1.getYRot(), var1.getXRot(), 70, com.duelsenjoyer.client.g.C_ag.I_f.f_a, 0.5F, 2, var7);
               break;
            case Level:
               com.duelsenjoyer.client.g.C_ag.a(this.f_C, var1.getYRot(), 0.0F, 70, com.duelsenjoyer.client.g.C_ag.I_f.f_a, 0.5F, 2, var7);
               break;
            case Server:
               var7.run();
         }

         return true;
      }
   }

   private void a() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 != null && this.f_o.get() && this.f_z >= 0 && this.f_y >= 0 && var1.getInventory().getSelectedSlot() == this.f_y) {
         com.duelsenjoyer.client.g.C_v.a(this.f_z);
      }

      this.f_z = -1;
      this.f_y = -1;
   }

   private boolean a(LocalPlayer var1) {
      return switch ((C_aj.I_c)this.f_s.get()) {
         case Anywhere -> true;
         case OnGround -> var1.onGround();
         case InAir -> !var1.onGround();
      };
   }

   private void a(LocalPlayer var1, ItemStack var2) {
      if (com.duelsenjoyer.client.g.C_ak.b(var2) > 0) {
         if (var1.getFoodData().getFoodLevel() <= 6 && !var1.getAbilities().mayfly) {
            this.a("Spear Swap: too hungry to lunge (needs more than 3 food bars)");
         } else if (var1.isInWater()) {
            this.a("Spear Swap: no lunge in water");
         } else if (var1.isFallFlying()) {
            this.a("Spear Swap: no lunge while gliding");
         }
      }
   }

   private void a(String var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_v.get() && var2 - this.f_B >= 1500L && this.f_a.gui != null) {
         this.f_B = var2;
         this.f_a.gui.hud.setOverlayMessage(Component.literal(com.duelsenjoyer.client.C_e.a(var1)).withStyle(ChatFormatting.GOLD), false);
      }
   }

   public enum I_a {
      Camera,
      Level,
      Server;
   }

   public enum I_b {
      Silent,
      Visible;
   }

   public enum I_c {
      Anywhere,
      OnGround,
      InAir;
   }
}
