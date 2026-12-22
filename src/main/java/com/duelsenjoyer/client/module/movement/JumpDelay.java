package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.event.TickEvent;
import com.duelsenjoyer.client.setting.RangeSetting;
import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.LivingEntityAccessor;

public final class JumpDelay extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final RangeSetting f_n = this.f_m
      .add(
         new RangeSetting.Builder()
            .name("delay")
            .description("Ticks between two jumps while you hold jump (20 ticks = 1 second), random inside the span. 0 = jump again the moment you land, 10 = vanilla.")
            .defaultValue(0.0, 0.0)
            .range(0.0, 10.0)
            .sliderRange(0.0, 10.0)
            .unit("ticks")
            .build()
      );
   private int f_o;
   private int f_p;

   public JumpDelay() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "jump-delay", "Sets the cooldown between jumps while you hold the jump key (vanilla: 10 ticks).");
      this.chatFeedback = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(TickEvent.PreInventory var1) {
      if (this.mc.player != null) {
         LivingEntityAccessor var2 = (LivingEntityAccessor)this.mc.player;
         int var3 = var2.ismet$getJumpingCooldown();
         if (var3 > this.f_o) {
            this.f_p = this.f_n.randomInt();
         }

         if (var3 > this.f_p) {
            var3 = this.f_p;
            var2.ismet$setJumpingCooldown(var3);
         }

         this.f_o = var3;
      }
   }
}
