package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.event.TickEvent;
import com.duelsenjoyer.client.setting.RangeSetting;
import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.LivingEntityAccessor;

public final class JumpDelay extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final RangeSetting f_n = this.f_m
      .a(
         new RangeSetting.I_a()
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

   public JumpDelay() {
      super(com.duelsenjoyer.client.module.Category.f_d, "jump-delay", "Sets the cooldown between jumps while you hold the jump key (vanilla: 10 ticks).");
      this.f_j = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(TickEvent.I_d var1) {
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
