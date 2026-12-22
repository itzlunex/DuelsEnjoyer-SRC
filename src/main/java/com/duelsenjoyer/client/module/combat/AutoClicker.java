package com.duelsenjoyer.client.module.combat;

import com.duelsenjoyer.client.mixin.KeyPressCountAccessor;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoClicker extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.createGroup("Left Click");
   private final com.duelsenjoyer.client.setting.Setting<AutoClicker.I_a> f_o = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("button"))
                     .title("Button"))
                  .description("Which mouse button is clicked."))
               .defaultValue(AutoClicker.I_a.Left))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoClicker.I_b> f_p = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mode"))
                     .title("Mode"))
                  .description("While Held = clicks while you hold the button. Always = clicks the whole time the module is on."))
               .defaultValue(AutoClicker.I_b.WhileHeld))
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_q = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("cps")
            .title("Clicks Per Second")
            .description("Click rate, a new random value inside the span for every click.")
            .defaultValue(9.0, 13.0)
            .range(1.0, 40.0)
            .sliderRange(1.0, 25.0)
            .decimalPlaces(1)
            .unit("CPS")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-with-items")
            .title("Only With Chosen Items")
            .description("Only clicks while your main hand holds one of the items in the list.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_s = this.f_m
      .add(new com.duelsenjoyer.client.setting.ItemListSetting.Builder().name("items").title("Items").description("Auto Clicker only clicks while you hold one of these.").visible(() -> this.f_r.get()).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("jitter")
            .title("Jitter")
            .description("Shakes your aim a tiny bit with every click, like jitter clicking by hand (moves your camera).")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("jitter-strength")
            .title("Jitter Strength")
            .description("How far (degrees) a click may shake your aim.")
            .defaultValue(Double.valueOf(0.6))
            .range(0.05, 5.0)
            .sliderRange(0.1, 3.0)
            .decimalPlaces(2)
            .visible(() -> this.f_t.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("respect-cooldown")
            .title("Respect Attack Cooldown")
            .description("1.9+ combat: left clicks wait until your attack is charged (full damage) instead of spamming weak hits.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-charge")
            .title("Min Charge %")
            .description("Attack charge (percent) a left click waits for.")
            .defaultValue(Integer.valueOf(92))
            .range(10, 100)
            .sliderRange(50, 100)
            .visible(() -> this.f_v.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("skip-air")
            .title("Don't Click Air")
            .description("No left clicks into air: in survival a miss blocks attacks for half a second (vanilla miss cooldown).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("skip-blocks")
            .title("Don't Click Blocks")
            .description("No extra left clicks while you aim at a block, so mining is not interrupted.")
            .defaultValue(true)
            .build()
      );
   private long f_z;
   private long f_A;

   public AutoClicker() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-clicker",
         "Auto Clicker",
         "Clicks for you at a random CPS while you hold the mouse button (or always). Optional jitter, cooldown and item filter."
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_z = 0L;
      this.f_A = 0L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.level != null
         && this.mc.gameMode != null
         && !var2.isSpectator()
         && this.mc.gui.screen() == null
         && (!this.f_r.get() || this.f_s.get().contains(var2.getMainHandItem().getItem()))) {
         long var3 = System.currentTimeMillis();
         AutoClicker.I_a var5 = this.f_o.get();
         if (var5 != AutoClicker.I_a.Right) {
            this.f_z = this.a(this.mc.options.keyAttack, this.f_z, var3, this.a(var2));
         } else {
            this.f_z = 0L;
         }

         if (var5 != AutoClicker.I_a.Left) {
            this.f_A = this.a(this.mc.options.keyUse, this.f_A, var3, true);
         } else {
            this.f_A = 0L;
         }
      } else {
         this.f_z = 0L;
         this.f_A = 0L;
      }
   }

   private boolean a(LocalPlayer var1) {
      if (this.f_v.get() && CrystalHelper.c(var1) < this.f_w.get().intValue()) {
         return false;
      }

      HitResult var2 = WebHit.b(this.mc.hitResult);
      Type var3 = var2 == null ? Type.MISS : var2.getType();
      return var3 == Type.MISS && this.f_x.get() ? false : var3 != Type.BLOCK || !this.f_y.get();
   }

   private long a(KeyMapping var1, long var2, long var4, boolean var6) {
      boolean var7 = this.f_p.get() == AutoClicker.I_b.Always || var1.isDown();
      if (!var7) {
         return 0L;
      }

      if (var2 == 0L) {
         return var4 + this.a();
      }

      if (var4 < var2) {
         return var2;
      }

      if (!var6) {
         return var4;
      }

      int var8;
      for (var8 = 0; var2 <= var4 && var8 < 3; var2 += this.a()) {
         var8++;
      }

      if (var2 <= var4) {
         var2 = var4 + this.a();
      }

      KeyPressCountAccessor var9 = (KeyPressCountAccessor)var1;
      var9.duelsenjoyer$setTimesPressed(var9.duelsenjoyer$getTimesPressed() + var8);
      LocalPlayer var10 = this.mc.player;
      if (this.f_t.get() && var10 != null) {
         ThreadLocalRandom var11 = ThreadLocalRandom.current();
         double var12 = this.f_u.get();
         var10.setYRot(var10.getYRot() + (float)(var11.nextGaussian() * var12 * 0.5));
         var10.setXRot(Mth.clamp(var10.getXRot() + (float)(var11.nextGaussian() * var12 * 0.5), -90.0F, 90.0F));
      }

      return var2;
   }

   private long a() {
      double var1 = Math.max(0.5, this.f_q.randomDouble());
      return Math.max(1L, Math.round(1000.0 / var1));
   }

   public enum I_a {
      Left,
      Right,
      Both;
   }

   public enum I_b {
      WhileHeld,
      Always;
   }
}
