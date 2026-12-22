package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.RangeSetting;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;

public final class Sprint extends com.duelsenjoyer.client.module.Module {
   private static Sprint f_m;
   private final SettingGroup f_n = this.f_f.a();
   private final Setting<Sprint.I_a> f_o = this.f_n
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("mode"))
                  .d("Legit: only while walking forward, with every vanilla rule. Omni: in every direction the client allows."))
               .a(Sprint.I_a.Legit))
            .a()
      );
   private final Setting<Boolean> f_p = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("keep-sprint-after-hits")
            .d("Sprints again on the very next tick after you hit something. Off: waits a moment first, like a W-tap.")
            .a(true)
            .a()
      );
   private final RangeSetting f_q = this.f_n
      .a(
         new RangeSetting.I_a()
            .b("hit-pause")
            .d("Ticks to wait before sprinting again after a hit (20 ticks = 1 second), random inside the span.")
            .a(3.0, 5.0)
            .b(1.0, 20.0)
            .c(1.0, 10.0)
            .a("ticks")
            .a(() -> !this.f_p.get())
            .a()
      );
   private final Setting<Boolean> f_r = this.f_n
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("pause-while-sneaking").d("Does not start sprinting while you sneak.").a(true).a());
   private int f_s;

   public Sprint() {
      super(com.duelsenjoyer.client.module.Category.f_d, "sprint", "Sprints automatically. Respects hunger, blindness, items in use and walls.");
      this.f_j = false;
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.i() && f_m.f_o.get() == Sprint.I_a.Omni;
   }

   @Override
   public void g() {
      this.f_s = 0;
   }

   @Override
   public void h() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 != null && var1.isSprinting() && !this.f_a.options.keySprint.isDown()) {
         var1.setSprinting(false);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      if (!this.f_p.get()) {
         this.f_s = this.f_q.e();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && var2.input != null) {
         if (this.f_s > 0) {
            this.f_s--;
         } else if (!var2.isSprinting() && this.a(var2)) {
            var2.setSprinting(true);
         }
      }
   }

   private boolean a(LocalPlayer var1) {
      boolean var2 = this.f_o.get() == Sprint.I_a.Omni ? var1.input.getMoveVector().lengthSquared() > 1.0E-5F : var1.input.hasForwardImpulse();
      if (!var2) {
         return false;
      }

      if (var1.isPassenger() || var1.isFallFlying() || var1.horizontalCollision) {
         return false;
      }

      if (!var1.hasEffect(MobEffects.BLINDNESS) && !var1.isUsingItem()) {
         if (var1.getFoodData().getFoodLevel() <= 6 && !var1.getAbilities().mayfly) {
            return false;
         } else {
            return this.f_r.get() && var1.isShiftKeyDown() && !var1.isUnderWater() ? false : !var1.isInWater() || var1.isUnderWater();
         }
      } else {
         return false;
      }
   }

   public enum I_a {
      Legit,
      Omni;
   }
}
