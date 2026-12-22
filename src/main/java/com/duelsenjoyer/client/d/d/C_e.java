package com.duelsenjoyer.client.d.d;

import com.duelsenjoyer.client.a.C_o;
import com.duelsenjoyer.client.e.C_n;
import com.duelsenjoyer.client.e.C_q;
import com.duelsenjoyer.client.mixin.LivingEntityAccessor;

public final class C_e extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final C_n f_n = this.f_m
      .a(
         new C_n.I_a()
            .b("delay")
            .d("Ticks between two jumps while you hold jump (20 ticks = 1 second), random inside the span. 0 = jump again the moment you land, 10 = vanilla.")
            .a(0.0, 0.0)
            .b(0.0, 10.0)
            .c(0.0, 10.0)
            .a("ticks")
            .a()
      );
   private int f_o;
   private int f_p;

   public C_e() {
      super(com.duelsenjoyer.client.d.C_a.f_d, "jump-delay", "Sets the cooldown between jumps while you hold the jump key (vanilla: 10 ticks).");
      this.f_j = false;
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(C_o.I_d var1) {
      if (this.f_a.player != null) {
         LivingEntityAccessor var2 = (LivingEntityAccessor)this.f_a.player;
         int var3 = var2.ismet$getJumpingCooldown();
         if (var3 > this.f_o) {
            this.f_p = this.f_n.e();
         }

         if (var3 > this.f_p) {
            var3 = this.f_p;
            var2.ismet$setJumpingCooldown(var3);
         }

         this.f_o = var3;
      }
   }
}
