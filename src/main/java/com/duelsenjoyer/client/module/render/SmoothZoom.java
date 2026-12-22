package com.duelsenjoyer.client.module.render;

import com.duelsenjoyer.client.mixin.SimpleOptionAccessor;
import net.minecraft.client.OptionInstance;
import net.minecraft.util.Mth;

public final class SmoothZoom extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 1.2;
   private static final double f_n = 1.1;
   private static final double f_o = 80.0;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private double f_x = 4.0;
   private double f_y;
   private double f_z;
   private long f_A;
   private boolean f_B;
   private boolean f_C;
   private Double f_D;

   public SmoothZoom() {
      super(com.duelsenjoyer.client.module.Category.f_e, "smooth-zoom", "Hold the key to zoom in with a smooth spring animation. Scroll to zoom further.");
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a("Zoom");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Animation");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Feel");
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("zoom-level")
            .d("How many times closer things appear when you zoom.")
            .a(Double.valueOf(4.0))
            .a(1.1, 80.0)
            .b(1.5, 20.0)
            .a(1)
            .c()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("scroll-zoom")
            .d("Scroll while zoomed to zoom further in or out (the hotbar does not change then).")
            .a(true)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("remember-scroll")
            .d("Keeps the scrolled zoom for the next time instead of going back to the zoom level.")
            .a(false)
            .a(() -> this.f_q.get())
            .a()
      );
      this.f_s = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("animate").d("Animates zooming in and out. Off = instant.").a(true).a());
      this.f_t = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("duration")
            .d("Roughly how long the zoom animation takes, in seconds.")
            .a(Double.valueOf(0.28))
            .a(0.05, 1.5)
            .b(0.05, 1.0)
            .a(2)
            .a(() -> this.f_s.get())
            .c()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("bounce")
            .d("Springy overshoot at the end of the animation. 0 = none.")
            .a(Double.valueOf(0.15))
            .a(0.0, 0.8)
            .b(0.0, 0.8)
            .a(2)
            .a(() -> this.f_s.get())
            .c()
      );
      this.f_v = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("smooth-camera").d("Uses the cinematic camera while zoomed, for buttery smooth aiming.").a(false).a()
      );
      this.f_w = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("scale-sensitivity")
            .d("Lowers the mouse speed while zoomed so aiming feels the same at every zoom.")
            .a(true)
            .a()
      );
      this.f_A = System.nanoTime();
   }

   @Override
   public void g() {
      this.f_x = this.f_p.get();
      if (this.f_v.get() && this.f_a.options != null) {
         this.f_B = this.f_a.options.smoothCamera;
         this.f_C = true;
         this.f_a.options.smoothCamera = true;
      }

      if (this.f_w.get() && this.f_a.options != null && this.f_D == null) {
         this.f_D = (Double)this.f_a.options.sensitivity().get();
      }
   }

   @Override
   public void h() {
      if (this.f_C) {
         this.f_a.options.smoothCamera = this.f_B;
         this.f_C = false;
      }

      this.b();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseScrollEvent var1) {
      if (this.f_q.get() && var1.f_a != 0.0) {
         this.f_x = Mth.clamp(this.f_x * Math.pow(1.2, Math.signum(var1.f_a)), 1.1, 80.0);
         if (this.f_r.get()) {
            this.f_p.e(Math.round(this.f_x * 10.0) / 10.0);
         }

         var1.a();
      }
   }

   public float a(float var1, float var2) {
      boolean var3 = this.i();
      double var4 = var3 ? Math.log(this.f_x) : 0.0;
      long var6 = System.nanoTime();
      double var8 = Math.min(0.1, (var6 - this.f_A) / 1.0E9);
      this.f_A = var6;
      if (!this.f_s.get()) {
         this.f_y = var4;
         this.f_z = 0.0;
      } else if (this.f_y != var4 || this.f_z != 0.0) {
         this.a(var4, var8);
      }

      if (var3 && this.f_D != null) {
         this.a(Math.exp(this.f_y));
      }

      return this.f_y == 0.0 ? var1 : (float)(var1 / Math.exp(this.f_y));
   }

   private void a(double var1, double var3) {
      double var5 = 4.75 / Math.max(0.05, this.f_t.get());
      double var7 = 1.0 - this.f_u.get();
      double var9 = var3;

      while (var9 > 0.0) {
         double var11 = Math.min(var9, 0.004166666666666667);
         double var13 = var5 * var5 * (var1 - this.f_y) - 2.0 * var7 * var5 * this.f_z;
         this.f_z += var13 * var11;
         this.f_y = this.f_y + this.f_z * var11;
         var9 -= var11;
      }

      if (Math.abs(var1 - this.f_y) < 1.0E-4 && Math.abs(this.f_z) < 0.001) {
         this.f_y = var1;
         this.f_z = 0.0;
      }
   }

   private void a(double var1) {
      double var3 = this.f_D * 0.6 + 0.2;
      double var5 = (var3 / Math.cbrt(Math.max(1.0, var1)) - 0.2) / 0.6;
      OptionInstance var7 = this.f_a.options.sensitivity();
      ((SimpleOptionAccessor)(Object)var7).ismet$setValueRaw(Mth.clamp(var5, 0.0, 1.0));
   }

   public void a() {
      if (this.f_D != null && this.f_a.options != null) {
         ((SimpleOptionAccessor)(Object)this.f_a.options.sensitivity()).ismet$setValueRaw(this.f_D);
      }
   }

   private void b() {
      if (this.f_D != null && this.f_a.options != null) {
         ((SimpleOptionAccessor)(Object)this.f_a.options.sensitivity()).ismet$setValueRaw(this.f_D);
      }

      this.f_D = null;
   }
}
