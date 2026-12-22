package com.duelsenjoyer.client.module.render;

public final class BetterF5 extends com.duelsenjoyer.client.module.Module {
   private static final float f_m = 4.0F;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private float f_p = 1.0F;
   private long f_q;

   public BetterF5() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "better-f5",
         "Better F5",
         "Third person camera goes through blocks, e.g. to watch yourself while building or digging down."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Camera");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("distance")
            .description("Camera distance in blocks in third person. 4 = vanilla.")
            .defaultValue(Double.valueOf(4.0))
            .range(1.0, 20.0)
            .sliderRange(1.0, 20.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-with-freelook").description("Only works while FreeLook controls the camera.").defaultValue(false).build());
   }

   @Override
   public void onActivate() {
      this.f_p = (float)(this.f_n.get() / 4.0);
      this.f_q = System.nanoTime();
   }

   private boolean b() {
      return !this.f_o.get() || Freelook.b() != null;
   }

   private static BetterF5 c() {
      BetterF5 var0 = com.duelsenjoyer.client.module.ModuleManager.a().a(BetterF5.class);
      return var0 != null && var0.isActive() && var0.b() ? var0 : null;
   }

   public static boolean a() {
      return c() != null;
   }

   public static float a(float var0) {
      BetterF5 var1 = c();
      return var1 == null ? var0 : var0 * var1.d();
   }

   private float d() {
      float var1 = (float)(this.f_n.get() / 4.0);
      long var2 = System.nanoTime();
      float var4 = Math.min(0.1F, (float)(var2 - this.f_q) / 1.0E9F);
      this.f_q = var2;
      this.f_p = this.f_p + (var1 - this.f_p) * (1.0F - (float)Math.exp(-14.0F * var4));
      if (Math.abs(var1 - this.f_p) < 0.001F) {
         this.f_p = var1;
      }

      return this.f_p;
   }
}
