package com.duelsenjoyer.client.module.render;

import net.minecraft.client.CameraType;
import net.minecraft.util.Mth;

public final class Freelook extends com.duelsenjoyer.client.module.Module {
   private static final double f_o = 0.15;
   private static final float f_p = 0.35F;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   public float f_m;
   public float f_n;
   private boolean f_w;
   private long f_x;
   private CameraType f_y;

   public Freelook() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "freelook", "Look around freely without turning your player. Glides back to your view when you let go.");
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Camera");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Motion");
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("sensitivity")
            .description("How fast the camera turns compared to your normal mouse speed.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.1, 5.0)
            .sliderRange(0.1, 3.0)
            .decimalPlaces(2)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("pitch-limit")
            .description("How far (in degrees) you can look up and down.")
            .defaultValue(Integer.valueOf(90))
            .range(10, 90)
            .sliderRange(10, 90)
            .build()
      );
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("invert-pitch").description("Moving the mouse up looks down.").defaultValue(false).build());
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("auto-third-person").description("Switches to third person while active and back afterwards.").defaultValue(true).build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("glide-back").description("The camera smoothly swings back to your view instead of snapping.").defaultValue(true).build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("glide-speed")
            .description("How fast the camera glides back.")
            .defaultValue(Double.valueOf(9.0))
            .range(1.0, 30.0)
            .sliderRange(2.0, 20.0)
            .decimalPlaces(1)
            .visible(() -> this.f_u.get())
            .build()
      );
   }

   @Override
   public void onActivate() {
      if (this.mc.player != null) {
         if (!this.f_w) {
            this.f_m = this.mc.player.getYRot();
            this.f_n = this.mc.player.getXRot();
         }

         this.f_w = false;
         if (this.f_t.get() && this.f_y == null) {
            CameraType var1 = this.mc.options.getCameraType();
            if (var1.isFirstPerson()) {
               this.f_y = var1;
               this.mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      if (this.f_u.get() && this.mc.player != null) {
         this.f_w = true;
         this.f_x = System.nanoTime();
      } else {
         this.c();
      }
   }

   public void a(double var1, double var3) {
      double var5 = this.f_q.get();
      double var7 = this.f_s.get() ? -1.0 : 1.0;
      float var9 = this.f_r.get().floatValue();
      this.f_m += (float)(var1 * 0.15 * var5);
      this.f_n = Mth.clamp(this.f_n + (float)(var3 * 0.15 * var5 * var7), -var9, var9);
   }

   public boolean a() {
      if (this.isActive()) {
         return true;
      } else if (!this.f_w) {
         return false;
      } else if (this.mc.player == null) {
         this.c();
         return false;
      } else {
         long var1 = System.nanoTime();
         float var3 = Math.min(0.1F, (float)(var1 - this.f_x) / 1.0E9F);
         this.f_x = var1;
         float var4 = this.mc.player.getYRot();
         float var5 = this.mc.player.getXRot();
         float var6 = Mth.wrapDegrees(var4 - this.f_m);
         float var7 = var5 - this.f_n;
         if (Math.abs(var6) < 0.35F && Math.abs(var7) < 0.35F) {
            this.f_m = var4;
            this.f_n = var5;
            this.c();
            return true;
         } else {
            float var8 = 1.0F - (float)Math.exp(-this.f_v.get() * var3);
            this.f_m += var6 * var8;
            this.f_n += var7 * var8;
            return true;
         }
      }
   }

   private void c() {
      this.f_w = false;
      if (this.f_y != null) {
         if (this.mc.options != null) {
            this.mc.options.setCameraType(this.f_y);
         }

         this.f_y = null;
      }
   }

   public static Freelook b() {
      Freelook var0 = com.duelsenjoyer.client.module.ModuleManager.a().a(Freelook.class);
      return var0 != null && var0.a() ? var0 : null;
   }
}
