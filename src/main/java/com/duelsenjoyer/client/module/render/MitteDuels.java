package com.duelsenjoyer.client.module.render;

import com.duelsenjoyer.client.mixin.CameraAccessor;
import java.awt.Color;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class MitteDuels extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 56;
   private static final float f_n = 8.0F;
   private static final double f_o = 0.1;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<MitteDuels.I_a> f_y;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_A;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private long f_J;
   private ClientLevel f_K;

   public MitteDuels() {
      super(com.duelsenjoyer.client.module.Category.f_e, "mitte-duels", "Shows a light beam at the duels centre (105.5 0 -80.5), visible from far away.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Colors");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Animations");
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("x").d("X coordinate of the beam.").a(Double.valueOf(105.5)).a(-3.0E7, 3.0E7).b(-500.0, 500.0).a(1).c()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("y")
            .d("Y coordinate where the beam starts.")
            .a(Double.valueOf(0.0))
            .a(-64.0, 320.0)
            .b(-64.0, 320.0)
            .a(1)
            .c()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("z").d("Z coordinate of the beam.").a(Double.valueOf(-80.5)).a(-3.0E7, 3.0E7).b(-500.0, 500.0).a(1).c()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a().b("height").d("How many blocks the beam goes up.").a(Integer.valueOf(356)).a(8, 640).b(16, 400).a()
      );
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("width").d("Thickness of the beam in blocks.").a(Double.valueOf(0.6)).a(0.1, 4.0).b(0.1, 2.5).a(2).c()
      );
      this.f_u = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("glow")
            .d("How far the soft glow reaches around the beam (x beam width).")
            .a(Double.valueOf(2.2))
            .a(1.0, 8.0)
            .b(1.0, 6.0)
            .a(1)
            .c()
      );
      this.f_v = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a().b("opacity").d("Overall strength of the beam.").a(Integer.valueOf(85)).a(10, 100).b(10, 100).a()
      );
      this.f_w = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("fade-top").d("The beam fades out towards its top.").a(true).a());
      this.f_x = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("label").d("Shows \"Mitte Duels\" and the distance next to the beam.").a(false).a());
      this.f_y = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("color-mode"))
                  .d("Theme = colours of your GUI theme. Custom = the two colours below. Rainbow = flowing rainbow."))
               .a(MitteDuels.I_a.Theme))
            .a()
      );
      this.f_z = var2.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("bottom-color")
            .d("Beam colour at the bottom (Custom).")
            .a(139, 92, 246, 255)
            .a(() -> this.f_y.get() == MitteDuels.I_a.Custom)
            .a()
      );
      this.f_A = var2.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("top-color")
            .d("Beam colour at the top (Custom).")
            .a(56, 189, 248, 255)
            .a(() -> this.f_y.get() == MitteDuels.I_a.Custom)
            .a()
      );
      this.f_B = var2.a(new com.duelsenjoyer.client.setting.ColorSetting.I_a().b("core-color").d("Colour of the bright line in the middle.").a(255, 255, 255, 255).a());
      this.f_C = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("speed").d("Speed of all beam animations.").a(Double.valueOf(1.0)).a(0.1, 4.0).b(0.1, 3.0).a(2).c()
      );
      this.f_D = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("grow-in").d("The beam shoots up from the ground when it appears.").a(true).a());
      this.f_E = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("pulse").d("The beam softly breathes (width and brightness).").a(false).a());
      this.f_F = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("flow").d("Soft light waves slowly run up the beam.").a(true).a());
      this.f_G = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("spiral").d("A few glowing particles drift up around the beam.").a(false).a());
      this.f_H = var3.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("particles")
            .d("Number of spiral particles.")
            .a(Integer.valueOf(16))
            .a(4, 48)
            .b(4, 40)
            .a(() -> this.f_G.get())
            .a()
      );
      this.f_I = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("rings").d("A calm ring expands on the ground around the beam.").a(true).a());
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_J = System.nanoTime();
      this.f_K = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_a.player != null && this.f_a.level != null) {
         if (this.f_a.level != this.f_K) {
            this.f_K = this.f_a.level;
            this.f_J = System.nanoTime();
         }

         double var2 = (System.nanoTime() - this.f_J) / 1.0E9;
         double var4 = this.f_C.get();
         double var6 = this.f_D.get() ? a(Math.min(1.0, var2 / 1.4)) : 1.0;
         double var8 = var2 * var4;
         Camera var10 = this.f_a.gameRenderer.mainCamera();
         Vec3 var11 = ((CameraAccessor)var10).ismet$getPos();
         double var12 = Math.toRadians(var10.yRot());
         double var14 = Math.toRadians(var10.xRot());
         MitteDuels.I_b var16 = new MitteDuels.I_b(var11, var12, var14, this.f_a.getWindow().getGuiScaledWidth(), this.f_a.getWindow().getGuiScaledHeight());
         double var17 = this.f_p.get();
         double var19 = this.f_r.get();
         double var21 = this.f_q.get();
         double var23 = this.f_s.get().intValue() * var6;
         double var25 = var21 + var23;
         double var27 = Math.hypot(var11.x - var17, var11.z - var19);
         double var29 = this.f_t.get() * 0.5 * (this.f_E.get() ? 1.0 + 0.12 * Math.sin(var8 * 2.4) : 1.0);
         double var31 = a((var27 - var29 * 1.5) / 4.0, 0.0, 1.0);
         double var33 = this.f_v.get().intValue() / 100.0 * var31 * Math.min(1.0, var2 * 3.0);
         if (this.f_E.get()) {
            var33 *= 0.88 + 0.12 * Math.sin(var8 * 2.4);
         }

         GuiGraphicsExtractor var35 = var1.f_a;
         if (this.f_I.get() && var33 > 0.0) {
            this.a(var35, var16, var17, var21, var19, var8, var33);
         }

         if (var33 > 0.0 && var23 > 0.01) {
            this.a(var35, var16, var17, var21, var25, var19, var29, var8, var33);
         }

         if (this.f_G.get() && var23 > 0.01) {
            this.b(var35, var16, var17, var21, var19, var23, var29, var8, Math.min(1.0, var2 * 2.0) * this.f_v.get().intValue() / 100.0);
         }

         if (this.f_x.get()) {
            this.a(var35, var16, var17, var21, var25, var19, var29, var27, var11);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, MitteDuels.I_b var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      double[] var17 = var2.a(var3, var5, var9);
      double[] var18 = var2.a(var3, var7, var9);
      double var19 = var5;
      double var21 = var7;
      if (!(var17[2] < 0.1) || !(var18[2] < 0.1)) {
         if (var17[2] < 0.1) {
            var19 = var5 + (var7 - var5) * (0.1 - var17[2]) / (var18[2] - var17[2]);
         } else if (var18[2] < 0.1) {
            var21 = var5 + (var7 - var5) * (0.1 - var17[2]) / (var18[2] - var17[2]);
         }

         double[] var23 = var2.a(var2.a(var3, var19, var9));
         double[] var24 = var2.a(var2.a(var3, var21, var9));
         double var25 = var24[0] - var23[0];
         double var27 = var24[1] - var23[1];
         double var29 = Math.hypot(var25, var27);
         if (!(var29 < 0.5)) {
            double var31 = var2.f_j * 0.4;
            double[] var33 = new double[57];
            double[] var34 = new double[57];
            double[] var35 = new double[57];

            for (int var36 = 0; var36 <= 56; var36++) {
               double var37 = var19 + (var21 - var19) * var36 / 56.0;
               double[] var39 = var2.a(var3, var37, var9);
               double[] var40 = var2.a(var39);
               var35[var36] = var37;
               var33[var36] = ((var40[0] - var23[0]) * var25 + (var40[1] - var23[1]) * var27) / var29;
               var34[var36] = Math.min(var31, Math.max(0.75, var11 * var2.f_l / var39[2]));
            }

            float var52 = this.f_u.get().floatValue();
            double var53 = var7 - var5;
            Matrix3x2fStack var54 = var1.pose();
            var54.pushMatrix();
            var54.translate((float)var23[0], (float)var23[1]);
            var54.rotate((float)(Math.atan2(var27, var25) - 1.5707963267948966));
            var54.scale(0.125F, 0.125F);
            float[] var55 = new float[]{var52, 1.0F, 0.0F, 0.28F};
            float[] var41 = new float[]{0.11F, 0.45F, 0.0F, 0.85F};

            for (int var42 = 0; var42 < 4; var42++) {
               if (!(var41[var42] <= 0.0F)) {
                  for (int var43 = 0; var43 < 56; var43++) {
                     double var44 = (var34[var43] + var34[var43 + 1]) * 0.5 * var55[var42];
                     int var46 = Math.round((float)(-var44 * 8.0));
                     int var47 = Math.round((float)(var44 * 8.0));
                     if (var47 - var46 < 1) {
                        var47 = var46 + 1;
                     }

                     int var48 = Math.round((float)(var33[var43] * 8.0));
                     int var49 = Math.round((float)(var33[var43 + 1] * 8.0));
                     if (var48 != var49) {
                        int var50 = this.a(var42, (var35[var43] - var5) / var53, var35[var43], var13, var41[var42] * var15);
                        int var51 = this.a(var42, (var35[var43 + 1] - var5) / var53, var35[var43 + 1], var13, var41[var42] * var15);
                        if (var48 < var49) {
                           var1.fillGradient(var46, var48, var47, var49, var50, var51);
                        } else {
                           var1.fillGradient(var46, var49, var47, var48, var51, var50);
                        }
                     }
                  }
               }
            }

            var54.popMatrix();
         }
      }
   }

   private int a(int var1, double var2, double var4, double var6, double var8) {
      double var10 = var8;
      if (this.f_w.get()) {
         var10 *= Math.pow(1.0 - a(var2, 0.0, 1.0), 0.9);
      }

      var10 *= a(var2 * 40.0 + 0.35, 0.0, 1.0);
      if (this.f_F.get()) {
         double var12 = Math.pow(0.5 + 0.5 * Math.sin(var4 * 0.05 - var6 * 1.6), 6.0);
         var10 *= 1.0 + (var1 >= 2 ? 0.35 : 0.2) * var12;
      }

      int var15 = var1 == 3 ? this.f_B.get().b() : this.a(var2, var6);
      if (var1 == 2) {
         var15 = a(var15, this.f_B.get().b(), 0.15F);
      }

      return a(var15, (float)a(var10, 0.0, 1.0));
   }

   private int a(double var1, double var3) {
      return switch ((MitteDuels.I_a)this.f_y.get()) {
         case Theme -> a(com.duelsenjoyer.client.theme.ThemeManager.f_b, com.duelsenjoyer.client.theme.ThemeManager.f_c, (float)a(var1 * 1.6, 0.0, 1.0));
         case Custom -> a(this.f_z.get().b(), this.f_A.get().b(), (float)a(var1, 0.0, 1.0));
         case Rainbow -> 0xFF000000 | Color.HSBtoRGB((float)(var3 * 0.08 - var1 * 0.6), 0.6F, 1.0F) & 16777215;
      };
   }

   private void b(GuiGraphicsExtractor var1, MitteDuels.I_b var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      int var17 = this.f_H.get();
      double var18 = var9;
      double var20 = Math.max(0.6, var11 * 2.6);

      for (int var22 = 0; var22 < var17; var22++) {
         double var23 = ((double)var22 / var17 + var13 * 18.0 / Math.max(24.0, var18)) % 1.0;
         double var25 = var13 * 1.6 + var22 * 2.39996;
         double var27 = var3 + Math.cos(var25) * var20 * (1.0 - 0.35 * var23);
         double var29 = var7 + Math.sin(var25) * var20 * (1.0 - 0.35 * var23);
         double var31 = var5 + var23 * var18;
         double[] var33 = var2.a(var27, var31, var29);
         if (!(var33[2] < 0.1)) {
            double[] var34 = var2.a(var33);
            if (!(var34[0] < -20.0) && !(var34[1] < -20.0) && !(var34[0] > var2.f_j + 20.0) && !(var34[1] > var2.f_k + 20.0)) {
               double var35 = a(0.09 * var2.f_l / var33[2], 0.6, 5.0);
               double var37 = Math.sin(3.141592653589793 * var23);
               int var39 = this.a(var23 * var18 / Math.max(1.0, this.f_s.get().intValue()), var13);
               a(var1, var34[0], var34[1], var35 * 3.0, a(var39, (float)(0.18 * var37 * var15)));
               a(var1, var34[0], var34[1], var35, a(a(var39, -1, 0.5F), (float)(0.95 * var37 * var15)));
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, MitteDuels.I_b var2, double var3, double var5, double var7, double var9, double var11) {
      for (int var13 = 0; var13 < 1; var13++) {
         double var14 = var9 * 0.25 % 1.0;
         double var16 = 0.5 + var14 * 3.5;
         float var18 = (float)(var11 * Math.pow(1.0 - var14, 2.0) * 0.55);
         if (!(var18 <= 0.01F)) {
            int var19 = a(this.a(0.0, var9), var18);
            byte var20 = 48;
            double[] var21 = null;

            for (int var22 = 0; var22 <= var20; var22++) {
               double var23 = 6.283185307179586 * var22 / var20;
               double[] var25 = var2.a(var3 + Math.cos(var23) * var16, var5 + 0.02, var7 + Math.sin(var23) * var16);
               double[] var26 = var25[2] < 0.1 ? null : var2.a(var25);
               if (var26 != null && var21 != null) {
                  a(var1, var21[0], var21[1], var26[0], var26[1], a(0.08 * var2.f_l / var25[2], 0.5, 3.0), var19);
               }

               var21 = var26;
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, MitteDuels.I_b var2, double var3, double var5, double var7, double var9, double var11, double var13, Vec3 var15) {
      double var16 = a(var15.y, var5 + 1.0, Math.max(var5 + 1.0, var7 - 1.0));
      double[] var18 = var2.a(var3, var16, var9);
      if (!(var18[2] < 0.1)) {
         double[] var19 = var2.a(var18);
         int var20 = (int)Math.min(40.0, Math.max(0.75, var11 * var2.f_l / var18[2]) * this.f_u.get() * 0.5) + 6;
         String var21 = "Mitte Duels";
         String var22 = (int)Math.round(Math.hypot(var13, var15.y - var16)) + "m";
         String var23 = var21 + "  ·  " + var22;
         float var24 = com.duelsenjoyer.client.util.Render2DUtil.a(var23, 1.0F);
         float var25 = (float)var19[0] + var20 + var24 / 2.0F;
         float var26 = (float)var19[1];
         if (!(var25 - var24 / 2.0F > var2.f_j - 10.0) && !(var25 < -100.0F) && !(var26 < -20.0F) && !(var26 > var2.f_k + 10.0)) {
            com.duelsenjoyer.client.util.Render2DUtil.a(var1, var23, var25, var26, 1.0F, -723976, this.a(0.0, 0.0) | 0xFF000000, 0.95F);
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, double var1, double var3, double var5, int var7) {
      if (var7 >>> 24 != 0) {
         Matrix3x2fStack var8 = var0.pose();
         var8.pushMatrix();
         var8.translate((float)var1, (float)var3);
         var8.scale(0.125F, 0.125F);
         int var9 = Math.max(1, Math.round((float)(var5 * 8.0)));
         var0.fill(-var9, -var9, var9, var9, var7);
         var8.popMatrix();
      }
   }

   private static void a(GuiGraphicsExtractor var0, double var1, double var3, double var5, double var7, double var9, int var11) {
      double var12 = Math.hypot(var5 - var1, var7 - var3);
      if (!(var12 < 0.01)) {
         Matrix3x2fStack var14 = var0.pose();
         var14.pushMatrix();
         var14.translate((float)var1, (float)var3);
         var14.rotate((float)Math.atan2(var7 - var3, var5 - var1));
         var14.scale(0.125F, 0.125F);
         int var15 = Math.max(1, Math.round((float)(var9 * 0.5 * 8.0)));
         var0.fill(0, -var15, Math.round((float)(var12 * 8.0)), var15, var11);
         var14.popMatrix();
      }
   }

   private static int a(int var0, float var1) {
      int var2 = Math.round(a(var1, 0.0F, 1.0F) * 255.0F);
      return var2 << 24 | var0 & 16777215;
   }

   private static int a(int var0, int var1, float var2) {
      int var3 = (int)((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = (int)((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = (int)((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static double a(double var0) {
      double var2 = 1.0 - var0;
      return 1.0 - var2 * var2 * var2;
   }

   private static double a(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : Math.min(var0, var4);
   }

   private static float a(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : Math.min(var0, var2);
   }

   public enum I_a {
      Theme,
      Custom,
      Rainbow;
   }

   private static final class I_b {
      final Vec3 f_a;
      final double f_b;
      final double f_c;
      final double f_d;
      final double f_e;
      final double f_f;
      final double f_g;
      final double f_h;
      final double f_i;
      final double f_j;
      final double f_k;
      final double f_l;

      I_b(Vec3 var1, double var2, double var4, int var6, int var7) {
         this.f_a = var1;
         this.f_b = -Math.sin(var2) * Math.cos(var4);
         this.f_c = -Math.sin(var4);
         this.f_d = Math.cos(var2) * Math.cos(var4);
         this.f_e = -Math.cos(var2);
         this.f_f = -Math.sin(var2);
         this.f_g = -this.f_f * this.f_c;
         this.f_h = this.f_f * this.f_b - this.f_e * this.f_d;
         this.f_i = this.f_e * this.f_c;
         this.f_j = var6;
         this.f_k = var7;
         this.f_l = var7 / 2.0 / Math.tan(Math.toRadians(com.duelsenjoyer.client.util.RaytraceUtil.f_a) / 2.0);
      }

      double[] a(double var1, double var3, double var5) {
         double var7 = var1 - this.f_a.x;
         double var9 = var3 - this.f_a.y;
         double var11 = var5 - this.f_a.z;
         return new double[]{
            var7 * this.f_e + var11 * this.f_f, var7 * this.f_g + var9 * this.f_h + var11 * this.f_i, var7 * this.f_b + var9 * this.f_c + var11 * this.f_d
         };
      }

      double[] a(double[] var1) {
         return new double[]{this.f_j / 2.0 + var1[0] / var1[2] * this.f_l, this.f_k / 2.0 - var1[1] / var1[2] * this.f_l};
      }
   }
}
