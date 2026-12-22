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
      super(com.duelsenjoyer.client.module.Category.f_e, "freelook", "Look around freely without turning your player. Glides back to your view when you let go.");
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a("Camera");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Motion");
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("sensitivity")
            .d("How fast the camera turns compared to your normal mouse speed.")
            .a(Double.valueOf(1.0))
            .a(0.1, 5.0)
            .b(0.1, 3.0)
            .a(2)
            .c()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("pitch-limit")
            .d("How far (in degrees) you can look up and down.")
            .a(Integer.valueOf(90))
            .a(10, 90)
            .b(10, 90)
            .a()
      );
      this.f_s = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("invert-pitch").d("Moving the mouse up looks down.").a(false).a());
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("auto-third-person").d("Switches to third person while active and back afterwards.").a(true).a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("glide-back").d("The camera smoothly swings back to your view instead of snapping.").a(true).a()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("glide-speed")
            .d("How fast the camera glides back.")
            .a(Double.valueOf(9.0))
            .a(1.0, 30.0)
            .b(2.0, 20.0)
            .a(1)
            .a(() -> this.f_u.get())
            .c()
      );
   }

   @Override
   public void g() {
      if (this.f_a.player != null) {
         if (!this.f_w) {
            this.f_m = this.f_a.player.getYRot();
            this.f_n = this.f_a.player.getXRot();
         }

         this.f_w = false;
         if (this.f_t.get() && this.f_y == null) {
            CameraType var1 = this.f_a.options.getCameraType();
            if (var1.isFirstPerson()) {
               this.f_y = var1;
               this.f_a.options.setCameraType(CameraType.THIRD_PERSON_BACK);
            }
         }
      }
   }

   @Override
   public void h() {
      if (this.f_u.get() && this.f_a.player != null) {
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
      if (this.i()) {
         return true;
      } else if (!this.f_w) {
         return false;
      } else if (this.f_a.player == null) {
         this.c();
         return false;
      } else {
         long var1 = System.nanoTime();
         float var3 = Math.min(0.1F, (float)(var1 - this.f_x) / 1.0E9F);
         this.f_x = var1;
         float var4 = this.f_a.player.getYRot();
         float var5 = this.f_a.player.getXRot();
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
         if (this.f_a.options != null) {
            this.f_a.options.setCameraType(this.f_y);
         }

         this.f_y = null;
      }
   }

   public static Freelook b() {
      Freelook var0 = com.duelsenjoyer.client.module.ModuleManager.a().a(Freelook.class);
      return var0 != null && var0.a() ? var0 : null;
   }
}
