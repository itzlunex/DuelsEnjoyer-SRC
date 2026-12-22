package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.RangeSetting;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;

public final class AutoJump extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final RangeSetting f_n = this.f_m
      .add(
         new RangeSetting.Builder()
            .name("delay")
            .title("Pause Between Jumps")
            .description("Ticks between landing and the next jump (20 ticks = 1 second), random inside the span. 0 = jump again right when you land.")
            .defaultValue(0.0, 4.0)
            .range(0.0, 200.0)
            .sliderRange(0.0, 100.0)
            .unit("ticks")
            .build()
      );
   private final Setting<Boolean> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-on-ground")
            .title("Only On Ground")
            .description("Only jumps while you stand on the ground. Off = also presses jump in water, lava and on ladders (swims / climbs up).")
            .defaultValue(true)
            .build()
      );
   private final Setting<Boolean> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("sprint-jump")
            .title("Sprint Jump")
            .description("Starts sprinting right before each jump while you walk forward (faster, like sprint-jumping by hand).")
            .defaultValue(false)
            .build()
      );
   private final Setting<Boolean> f_q = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pause-in-menus").title("Pause In Menus").description("No jumping while a menu or inventory is open.").defaultValue(false).build());
   private final Setting<Boolean> f_r = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-while-typing")
            .title("Pause While Typing")
            .description("No jumping while you type in chat, on a sign, in a book or any text field.")
            .defaultValue(true)
            .build()
      );
   private boolean f_s;
   private int f_t;
   private int f_u;

   public AutoJump() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "auto-jump", "Auto Jump", "Jumps for you again and again (AFK), with a random pause between jumps.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_s = false;
      this.f_t = 0;
      this.f_u = this.f_n.randomInt();
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      this.a();
      if (var2 != null && !var2.isSpectator() && !var2.getAbilities().flying && !var2.isPassenger()) {
         if (this.mc.gui.screen() == null || !this.f_q.get() && (!this.f_r.get() || !MovementKeyHelper.a(this.mc.gui.screen()))) {
            boolean var3 = var2.onGround() || !this.f_o.get() && (var2.isInWater() || var2.isInLava() || var2.onClimbable());
            if (var3) {
               if (this.f_t++ >= this.f_u) {
                  if (this.f_p.get() && var2.input.hasForwardImpulse() && !var2.isShiftKeyDown() && var2.getFoodData().getFoodLevel() > 6) {
                     var2.setSprinting(true);
                  }

                  this.mc.options.keyJump.setDown(true);
                  this.f_s = true;
                  this.f_t = 0;
                  this.f_u = this.f_n.randomInt();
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
         MovementKeyHelper.b(this.mc.options.keyJump);
      }
   }
}
