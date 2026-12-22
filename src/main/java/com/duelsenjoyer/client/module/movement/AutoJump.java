package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.RangeSetting;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;

public final class AutoJump extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final RangeSetting f_n = this.f_m
      .a(
         new RangeSetting.I_a()
            .b("delay")
            .c("Pause Between Jumps")
            .d("Ticks between landing and the next jump (20 ticks = 1 second), random inside the span. 0 = jump again right when you land.")
            .a(0.0, 4.0)
            .b(0.0, 200.0)
            .c(0.0, 100.0)
            .a("ticks")
            .a()
      );
   private final Setting<Boolean> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("only-on-ground")
            .c("Only On Ground")
            .d("Only jumps while you stand on the ground. Off = also presses jump in water, lava and on ladders (swims / climbs up).")
            .a(true)
            .a()
      );
   private final Setting<Boolean> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("sprint-jump")
            .c("Sprint Jump")
            .d("Starts sprinting right before each jump while you walk forward (faster, like sprint-jumping by hand).")
            .a(false)
            .a()
      );
   private final Setting<Boolean> f_q = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("pause-in-menus").c("Pause In Menus").d("No jumping while a menu or inventory is open.").a(false).a());
   private final Setting<Boolean> f_r = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("pause-while-typing")
            .c("Pause While Typing")
            .d("No jumping while you type in chat, on a sign, in a book or any text field.")
            .a(true)
            .a()
      );
   private boolean f_s;
   private int f_t;
   private int f_u;

   public AutoJump() {
      super(com.duelsenjoyer.client.module.Category.f_d, "auto-jump", "Auto Jump", "Jumps for you again and again (AFK), with a random pause between jumps.");
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_s = false;
      this.f_t = 0;
      this.f_u = this.f_n.e();
   }

   @Override
   public void h() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      this.a();
      if (var2 != null && !var2.isSpectator() && !var2.getAbilities().flying && !var2.isPassenger()) {
         if (this.f_a.gui.screen() == null || !this.f_q.get() && (!this.f_r.get() || !ClassF.a(this.f_a.gui.screen()))) {
            boolean var3 = var2.onGround() || !this.f_o.get() && (var2.isInWater() || var2.isInLava() || var2.onClimbable());
            if (var3) {
               if (this.f_t++ >= this.f_u) {
                  if (this.f_p.get() && var2.input.hasForwardImpulse() && !var2.isShiftKeyDown() && var2.getFoodData().getFoodLevel() > 6) {
                     var2.setSprinting(true);
                  }

                  this.f_a.options.keyJump.setDown(true);
                  this.f_s = true;
                  this.f_t = 0;
                  this.f_u = this.f_n.e();
               }
            }
         } else {
            this.f_t = 0;
         }
      } else {
         this.f_t = 0;
      }
   }

   private void a() {
      if (this.f_s) {
         this.f_s = false;
         ClassF.b(this.f_a.options.keyJump);
      }
   }
}
