package com.duelsenjoyer.client.module.render;

import com.duelsenjoyer.client.mixin.SimpleOptionAccessor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class Fullbright extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Fullbright.I_a> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private Double f_r;
   private double f_s = 0.0 / 0.0;
   private long f_t;
   private MobEffectInstance f_u;

   public Fullbright() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "fullbright",
         "Fullbright+",
         "See everything clearly: full brightness in caves and at night, optionally without fog."
      );
      this.chatFeedback = false;
      this.runInMainMenu = true;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Light");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Fog");
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mode"))
                     .description("Gamma = brightens the whole picture. Night Vision = vivid colours like the potion effect."))
                  .defaultValue(Fullbright.I_a.Gamma))
               .onChanged(var1x -> this.f_t = System.currentTimeMillis()))
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("brightness")
            .description("Gamma in percent (vanilla maximum is 100).")
            .defaultValue(Integer.valueOf(1500))
            .range(100, 2000)
            .sliderRange(100, 2000)
            .visible(() -> this.f_m.get() == Fullbright.I_a.Gamma)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("fade-in")
            .description("How long the brightness takes to fade in, in milliseconds.")
            .defaultValue(Integer.valueOf(450))
            .range(0, 3000)
            .sliderRange(0, 1500)
            .visible(() -> this.f_m.get() == Fullbright.I_a.Gamma)
            .build()
      );
      this.f_p = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("no-fog")
            .description("Removes all fog, so you can see to the end of your render distance (also under water and in the Nether).")
            .defaultValue(true)
            .build()
      );
      this.f_q = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("no-effect-fog")
            .description("Removes the thick fog of Blindness and Darkness, even when No Fog is off.")
            .defaultValue(true)
            .visible(() -> !this.f_p.get())
            .build()
      );
   }

   public static boolean a() {
      Fullbright var0 = com.duelsenjoyer.client.module.ModuleManager.a().a(Fullbright.class);
      if (var0 == null || !var0.isActive()) {
         return false;
      }

      if (var0.f_p.get()) {
         return true;
      }

      LocalPlayer var1 = var0.mc.player;
      return var0.f_q.get() && var1 != null && (var1.hasEffect(MobEffects.BLINDNESS) || var1.hasEffect(MobEffects.DARKNESS));
   }

   @Override
   public void onActivate() {
      if (this.f_r == null && this.mc.options != null) {
         this.f_r = (Double)this.mc.options.gamma().get();
      }

      this.f_t = System.currentTimeMillis();
      this.d();
   }

   @Override
   public void onDeactivate() {
      this.u();
      this.v();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      this.d();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderPassEvent var1) {
      this.e();
   }

   private void d() {
      this.e();
      LocalPlayer var1 = this.mc.player;
      if (this.f_m.get() != Fullbright.I_a.NightVision) {
         this.v();
      } else if (var1 != null && !var1.hasEffect(MobEffects.NIGHT_VISION)) {
         MobEffectInstance var2 = new MobEffectInstance(MobEffects.NIGHT_VISION, -1, 0, false, false, false);
         var1.addEffect(var2);
         this.f_u = var1.getEffect(MobEffects.NIGHT_VISION);
      }
   }

   private void e() {
      if (this.f_r != null && this.mc.options != null) {
         this.t();
         double var1 = this.f_r;
         double var3 = this.f_m.get() == Fullbright.I_a.Gamma ? this.f_n.get().intValue() / 100.0 : var1;
         int var5 = this.f_o.get();
         double var6 = var5 <= 0 ? 1.0 : Math.min(1.0, (double)(System.currentTimeMillis() - this.f_t) / var5);
         double var8 = 1.0 - Math.pow(1.0 - var6, 5.0);
         double var10 = var1 + (var3 - var1) * var8;
         this.a(var10);
      }
   }

   private void t() {
      double var1 = (Double)this.mc.options.gamma().get();
      if (!Double.isNaN(this.f_s) && var1 != this.f_s && var1 >= 0.0 && var1 <= 1.0) {
         this.f_r = var1;
      }
   }

   public static void b() {
      com.duelsenjoyer.client.module.ModuleManager var0 = com.duelsenjoyer.client.module.ModuleManager.a();
      Fullbright var1 = var0 == null ? null : var0.a(Fullbright.class);
      if (var1 != null && var1.f_r != null && var1.mc.options != null) {
         var1.t();
         var1.a(var1.f_r);
      }
   }

   public static void c() {
      com.duelsenjoyer.client.module.ModuleManager var0 = com.duelsenjoyer.client.module.ModuleManager.a();
      Fullbright var1 = var0 == null ? null : var0.a(Fullbright.class);
      if (var1 != null && var1.f_r != null) {
         var1.e();
      }
   }

   private void a(double var1) {
      ((SimpleOptionAccessor)(Object)this.mc.options.gamma()).ismet$setValueRaw(var1);
      this.f_s = var1;
   }

   private void u() {
      if (this.f_r != null && this.mc.options != null) {
         this.t();
         this.a(this.f_r);
      }

      this.f_r = null;
      this.f_s = 0.0 / 0.0;
   }

   private void v() {
      LocalPlayer var1 = this.mc.player;
      if (this.f_u != null && var1 != null && var1.getEffect(MobEffects.NIGHT_VISION) == this.f_u) {
         var1.removeEffect(MobEffects.NIGHT_VISION);
      }

      this.f_u = null;
   }

   public enum I_a {
      Gamma("Gamma"),
      NightVision("Night Vision");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
