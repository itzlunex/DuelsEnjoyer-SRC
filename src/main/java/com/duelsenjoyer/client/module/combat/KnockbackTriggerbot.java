package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

public final class KnockbackTriggerbot extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<KnockbackTriggerbot.I_b> f_m;
   private final com.duelsenjoyer.client.setting.Setting<KnockbackTriggerbot.I_a> f_n;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.RangeSetting f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private long f_v;
   private LivingEntity f_w;

   public KnockbackTriggerbot() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "knockback-triggerbot",
         "Knockback Triggerbot",
         "Clicks the enemy in your crosshair so every knockback lands the moment its damage immunity ends (ping compensated), with optional human spam clicks in between."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Targets");
      this.f_m = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("mode"))
                     .c("Mode"))
                  .d(
                     "Fastest = a hit the instant the immunity ends (most knockbacks per second). Strongest = also waits for 90 % attack charge, so a sprint hit adds extra knockback."
                  ))
               .a(KnockbackTriggerbot.I_b.Fastest))
            .a()
      );
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("activation"))
                     .c("Activation"))
                  .d("Always = clicks on its own. Hold Left Click / Hold Key = only while you hold that button."))
               .a(KnockbackTriggerbot.I_a.Always))
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.KeybindSetting.I_a()
            .b("hold-key")
            .c("Hold Key")
            .d("Knockback Triggerbot only clicks while this key or mouse button is held.")
            .a(com.duelsenjoyer.client.util.Keybind.a())
            .a(() -> this.f_n.get() == KnockbackTriggerbot.I_a.HoldKey)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("spam-clicks")
            .c("Spam Clicks")
            .d("Keeps clicking at a human click rate while the target is immune (Fastest mode only, Strongest needs the charge).")
            .a(true)
            .a(() -> this.f_m.get() == KnockbackTriggerbot.I_b.Fastest)
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("cps")
            .c("Clicks Per Second")
            .d("Click rate of the spam clicks, random inside the span for every click.")
            .a(9.0, 13.0)
            .b(1.0, 20.0)
            .c(1.0, 20.0)
            .a(() -> this.f_m.get() == KnockbackTriggerbot.I_b.Fastest && this.f_p.get())
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("pause-while-using")
            .c("Pause While Using Items")
            .d("No clicks while you eat, drink, block or draw a bow.")
            .a(true)
            .a()
      );
      this.f_s = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("players").c("Players").d("Hit players (never friends).").a(true).a());
      this.f_t = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("hostiles").c("Hostile Mobs").d("Hit hostile mobs.").a(false).a());
      this.f_u = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("animals").c("Animals").d("Hit animals and other passive mobs.").a(false).a());
   }

   @Override
   public void g() {
      this.f_v = 0L;
      this.f_w = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null
         && this.f_a.level != null
         && this.f_a.gameMode != null
         && !var2.isSpectator()
         && var2.isAlive()
         && (this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen)
         && (!this.f_r.get() || !OffhandUse.b(var2))
         && this.b()) {
         if (!(
            WebHit.b(this.f_a.hitResult) instanceof EntityHitResult var3
               && var3.getEntity() instanceof LivingEntity var4
               && CrystalHelper.a(var4, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, this.f_s.get(), this.f_t.get(), this.f_u.get(), true)
         )) {
            this.f_w = null;
         } else if (!CrystalHelper.a(var4)) {
            long var12 = System.currentTimeMillis();
            if (var4 != this.f_w) {
               this.f_w = var4;
               this.f_v = var12 + this.a();
            }

            double var7 = com.duelsenjoyer.client.util.RotationUtil.v();
            boolean var9 = var4.hurtTime <= 0 || var4.hurtTime <= var7 + 1.0;
            boolean var10 = this.f_m.get() == KnockbackTriggerbot.I_b.Strongest;
            if (!var9 || var10 && !(CrystalHelper.c(var2) >= 92.0F)) {
               if (!var10 && this.f_p.get() && var12 >= this.f_v) {
                  this.a(var2, var4);
                  this.f_v = var12 + this.a();
               }
            } else {
               this.a(var2, var4);
               this.f_v = var12 + this.a();
            }
         }
      }
   }

   private long a() {
      double var1 = Math.max(1.0, this.f_q.d());
      return Math.round(1000.0 / var1);
   }

   private void a(LocalPlayer var1, LivingEntity var2) {
      CrystalHelper.a(var1, var2);
   }

   private boolean b() {
      return switch ((KnockbackTriggerbot.I_a)this.f_n.get()) {
         case Always -> true;
         case HoldLeftClick -> this.f_a.options.keyAttack.isDown();
         case HoldKey -> this.f_o.get().g();
      };
   }

   public enum I_a {
      Always,
      HoldLeftClick,
      HoldKey;
   }

   public enum I_b {
      Fastest,
      Strongest;
   }
}
