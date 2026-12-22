package com.duelsenjoyer.client.d.a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class C_am extends com.duelsenjoyer.client.d.C_b {
   private final com.duelsenjoyer.client.e.C_o<Double> f_m;
   private final com.duelsenjoyer.client.e.C_n f_n;
   private final com.duelsenjoyer.client.e.C_o<Double> f_o;
   private boolean f_p;
   private int f_q = -1;

   public C_am() {
      super(com.duelsenjoyer.client.d.C_a.f_b, "trident-windcharge", "After you riptide upwards, throws a wind charge upwards to boost you higher.");
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_m = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("min-look-up")
            .d("Only when you look at least this many degrees upwards while launching.")
            .a(Double.valueOf(45.0))
            .a(0.0, 90.0)
            .b(0.0, 90.0)
            .a(0)
            .c()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("throw-delay")
            .d("Ticks after the riptide launch until the wind charge is thrown, random inside the span (0 = the next tick).")
            .a(0.0, 0.0)
            .b(0.0, 20.0)
            .c(0.0, 10.0)
            .a("ticks")
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("throw-pitch")
            .d("Throw direction: -90 = straight up, 0 = straight ahead, 90 = straight down. Your camera does not move.")
            .a(Double.valueOf(-90.0))
            .a(-90.0, 90.0)
            .b(-90.0, 90.0)
            .a(0)
            .c()
      );
   }

   @Override
   public void h() {
      this.f_q = -1;
      this.f_p = false;
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null && this.f_a.gameMode != null) {
         boolean var3 = var2.isAutoSpinAttack();
         if (var3 && !this.f_p && -var2.getXRot() >= this.f_m.get() && var2.getDeltaMovement().y > 0.0) {
            this.f_q = this.f_n.e();
         }

         this.f_p = var3;
         if (this.f_q >= 0) {
            if (this.f_q > 0) {
               this.f_q--;
            } else {
               if (this.f_a.gui.screen() == null && this.a(var2)) {
                  this.f_q = -1;
               } else if (!var3) {
                  this.f_q = -1;
               }
            }
         }
      } else {
         this.f_q = -1;
         this.f_p = false;
      }
   }

   private boolean a(LocalPlayer var1) {
      if (var1.isUsingItem()) {
         return false;
      }

      if (this.a(var1.getOffhandItem())) {
         this.a(var1, InteractionHand.OFF_HAND);
         return true;
      }

      if (this.a(var1.getMainHandItem())) {
         this.a(var1, InteractionHand.MAIN_HAND);
         return true;
      }

      for (int var2 = 0; var2 < 36; var2++) {
         if (this.a(var1.getInventory().getItem(var2))) {
            return com.duelsenjoyer.client.g.C_v.b(var2, var2x -> this.a(var1, var2x));
         }
      }

      return false;
   }

   private void a(LocalPlayer var1, InteractionHand var2) {
      float var3 = var1.getYRot();
      float var4 = var1.getXRot();
      var1.setXRot(this.f_o.get().floatValue());
      this.f_a.gameMode.useItem(var1, var2);
      var1.setYRot(var3);
      var1.setXRot(var4);
   }

   private boolean a(ItemStack var1) {
      return var1.is(Items.WIND_CHARGE) && !this.f_a.player.getCooldowns().isOnCooldown(var1);
   }
}
