package com.duelsenjoyer.client.module.render;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class GhostTrail extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<GhostTrail.I_b> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_w;
   private final com.duelsenjoyer.client.setting.Setting<GhostTrail.I_a> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z;
   private final Map<UUID, GhostTrail.I_c> f_A = new HashMap<>();
   private long f_B;
   private ClientLevel f_C;

   public GhostTrail() {
      super(com.duelsenjoyer.client.module.Category.f_e, "ghost-trail", "Leaves a smooth fading trail behind you and other players.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Look");
      this.f_m = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("self").d("Draws a trail behind yourself.").a(true).a());
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("first-person")
            .d("Also shows your own trail in first person (otherwise only in third person).")
            .a(false)
            .a(() -> this.f_m.get())
            .a()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("others").d("Draws trails behind other players.").a(true).a());
      this.f_p = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("friends-only").d("Only friends leave a trail.").a(false).a(() -> this.f_o.get()).a());
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("length")
            .d("How long the trail stays visible, in seconds.")
            .a(Double.valueOf(1.5))
            .a(0.2, 10.0)
            .b(0.2, 5.0)
            .a(1)
            .c()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("only-moving").d("No new points while standing still, so the trail shrinks away.").a(true).a()
      );
      this.f_s = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("through-walls").d("Draws trails on top of blocks.").a(false).a());
      this.f_t = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("style"))
                  .d("Line = one glowing line. Ribbon = a translucent band with a bright edge."))
               .a(GhostTrail.I_b.Line))
            .a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("width").d("Thickness of the trail line.").a(Double.valueOf(4.0)).a(0.5, 10.0).b(1.0, 8.0).a(1).c()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("height")
            .d("Height above the feet where the trail is drawn, in blocks.")
            .a(Double.valueOf(0.1))
            .a(0.0, 2.0)
            .b(0.0, 2.0)
            .a(2)
            .c()
      );
      this.f_w = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("ribbon-height")
            .d("Height of the ribbon band, in blocks.")
            .a(Double.valueOf(0.6))
            .a(0.05, 2.0)
            .b(0.1, 2.0)
            .a(2)
            .a(() -> this.f_t.get() == GhostTrail.I_b.Ribbon)
            .c()
      );
      this.f_x = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("color-mode"))
                  .d("Theme = gradient of your accent colours. Rainbow = flowing rainbow. Custom = the colour below."))
               .a(GhostTrail.I_a.Theme))
            .a()
      );
      this.f_y = var2.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("custom-color")
            .d("Trail colour in Custom mode.")
            .a(120, 200, 255, 255)
            .a(() -> this.f_x.get() == GhostTrail.I_a.Custom)
            .a()
      );
      this.f_z = var2.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("opacity")
            .d("Strength of the trail at its newest point, in percent.")
            .a(Integer.valueOf(85))
            .a(10, 100)
            .b(10, 100)
            .a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_A.clear();
      this.f_B = 0L;
      this.f_C = null;
   }

   @Override
   public void h() {
      this.f_A.clear();
   }

   private int a() {
      return Math.max(2, (int)Math.ceil(this.f_q.get() * 20.0) + 1);
   }

   private boolean a(AbstractClientPlayer var1) {
      return var1 == this.f_a.player ? this.f_m.get() : this.f_o.get() && (!this.f_p.get() || com.duelsenjoyer.client.util.FriendsManager.a().b(var1));
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      if (this.f_a.player != null && this.f_a.level != null) {
         if (this.f_a.level != this.f_C) {
            this.f_C = this.f_a.level;
            this.f_A.clear();
         }

         this.f_B++;
         int var2 = this.a();
         long var3 = var2 - 1;

         for (AbstractClientPlayer var6 : this.f_a.level.players()) {
            if (this.a(var6) && !var6.isDeadOrDying()) {
               GhostTrail.I_c var7 = this.f_A.computeIfAbsent(var6.getUUID(), var0 -> new GhostTrail.I_c());
               var7.a(var2);
               double var8 = var6.getX();
               double var10 = var6.getY();
               double var12 = var6.getZ();
               if (var7.f_f > 0) {
                  int var14 = var7.b(var7.f_f - 1);
                  double var15 = var8 - var7.f_a[var14];
                  double var17 = var10 - var7.f_b[var14];
                  double var19 = var12 - var7.f_c[var14];
                  double var21 = var15 * var15 + var17 * var17 + var19 * var19;
                  if (var21 > 64.0) {
                     var7.f_f = 0;
                  } else if (this.f_r.get() && var21 < 4.0E-4) {
                     continue;
                  }
               }

               var7.a(var8, var10, var12, this.f_B);
            }
         }

         Iterator var23 = this.f_A.values().iterator();

         while (var23.hasNext()) {
            GhostTrail.I_c var24 = (GhostTrail.I_c)var23.next();

            while (var24.f_f > 0 && this.f_B - var24.f_d[var24.b(0)] > var3) {
               var24.a();
            }

            if (var24.f_f == 0) {
               var23.remove();
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_a.player != null && this.f_a.level != null && !this.f_A.isEmpty()) {
         boolean var2 = this.f_s.get();
         float var3 = this.f_u.get().floatValue();
         double var4 = this.f_v.get();
         double var6 = this.f_w.get();
         boolean var8 = this.f_t.get() == GhostTrail.I_b.Ribbon;
         float var9 = (float)(this.f_q.get() * 20.0);
         float var10 = this.f_z.get().intValue() / 100.0F;
         float var11 = (float)(System.currentTimeMillis() % 100000L) / 1000.0F;

         for (Entry var13 : this.f_A.entrySet()) {
            GhostTrail.I_c var14 = (GhostTrail.I_c)var13.getValue();
            if (var14.f_f != 0) {
               Player var15 = this.f_a.level.getPlayerByUUID((UUID)var13.getKey());
               if (var15 != this.f_a.player || this.f_n.get() || !this.f_a.options.getCameraType().isFirstPerson()) {
                  Vec3 var16 = var15 != null && !var15.isRemoved() ? com.duelsenjoyer.client.util.Render3DUtil.b(var15, var1.f_c) : null;
                  double var17 = 1.7976931348623157E308;
                  double var19 = 1.7976931348623157E308;
                  double var21 = 1.7976931348623157E308;
                  double var23 = -1.7976931348623157E308;
                  double var25 = -1.7976931348623157E308;
                  double var27 = -1.7976931348623157E308;

                  for (int var29 = 0; var29 < var14.f_f; var29++) {
                     int var30 = var14.b(var29);
                     var17 = Math.min(var17, var14.f_a[var30]);
                     var19 = Math.min(var19, var14.f_b[var30]);
                     var21 = Math.min(var21, var14.f_c[var30]);
                     var23 = Math.max(var23, var14.f_a[var30]);
                     var25 = Math.max(var25, var14.f_b[var30]);
                     var27 = Math.max(var27, var14.f_c[var30]);
                  }

                  if (var16 != null) {
                     var17 = Math.min(var17, var16.x);
                     var19 = Math.min(var19, var16.y);
                     var21 = Math.min(var21, var16.z);
                     var23 = Math.max(var23, var16.x);
                     var25 = Math.max(var25, var16.y);
                     var27 = Math.max(var27, var16.z);
                  }

                  double var58 = var4 + (var8 ? Math.max(0.0, var6) : 0.0);
                  double var31 = var4 + (var8 ? Math.min(0.0, var6) : 0.0);
                  if (var1.f_a.isVisible(new AABB(var17 - 0.5, var19 + var31 - 0.5, var21 - 0.5, var23 + 0.5, var25 + var58 + 0.5, var27 + 0.5))) {
                     double var33 = 0.0;
                     double var35 = 0.0;
                     double var37 = 0.0;
                     float var39 = 0.0F;
                     int var40 = 0;
                     int var41 = var14.f_f + (var16 != null ? 1 : 0);

                     for (int var42 = 0; var42 < var41; var42++) {
                        double var43;
                        double var45;
                        double var47;
                        float var49;
                        if (var42 < var14.f_f) {
                           int var50 = var14.b(var42);
                           var43 = var14.f_a[var50];
                           var45 = var14.f_b[var50];
                           var47 = var14.f_c[var50];
                           var49 = (float)(this.f_B - var14.f_d[var50]) + var1.f_c;
                        } else {
                           var43 = var16.x;
                           var45 = var16.y;
                           var47 = var16.z;
                           var49 = 0.0F;
                        }

                        float var59 = Math.max(0.0F, 1.0F - var49 / var9);
                        float var51 = var10 * (float)Math.pow(var59, 1.6);
                        int var52 = this.a(var59, var11);
                        if (var42 > 0 && (var51 > 0.004F || var39 > 0.004F)) {
                           Vec3 var53 = new Vec3(var33, var35 + var4, var37);
                           Vec3 var54 = new Vec3(var43, var45 + var4, var47);
                           int var55 = com.duelsenjoyer.client.util.Render2DUtil.a(
                              com.duelsenjoyer.client.util.Render2DUtil.a(var40, var39), com.duelsenjoyer.client.util.Render2DUtil.a(var52, var51), 0.5F
                           );
                           if (var8) {
                              Vec3 var56 = var54.add(0.0, var6, 0.0);
                              Vec3 var57 = var53.add(0.0, var6, 0.0);
                              com.duelsenjoyer.client.util.Render3DUtil.a(var53, var54, var56, var57, com.duelsenjoyer.client.util.Render2DUtil.b(var55, 0.35F), 0, var3, var2);
                              com.duelsenjoyer.client.util.Render3DUtil.a(var57, var56, var55, var3, var2);
                           } else {
                              com.duelsenjoyer.client.util.Render3DUtil.a(var53, var54, com.duelsenjoyer.client.util.Render2DUtil.b(var55, 0.28F), var3 * 2.2F, var2);
                              com.duelsenjoyer.client.util.Render3DUtil.a(var53, var54, var55, var3 * 1.25F, var2);
                           }
                        }

                        var33 = var43;
                        var35 = var45;
                        var37 = var47;
                        var39 = var51;
                        var40 = var52;
                     }
                  }
               }
            }
         }
      }
   }

   private int a(float var1, float var2) {
      return switch ((GhostTrail.I_a)this.f_x.get()) {
         case Theme -> com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000, com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000, var1);
         case Rainbow -> {
            float var3 = (var2 * 0.15F + (1.0F - var1) * 0.45F) % 1.0F;
            yield 0xFF000000 | Color.HSBtoRGB(var3, 0.7F, 1.0F) & 16777215;
         }
         case Custom -> this.f_y.get().b() | 0xFF000000;
      };
   }

   public enum I_a {
      Theme,
      Rainbow,
      Custom;
   }

   public enum I_b {
      Line,
      Ribbon;
   }

   private static final class I_c {
      double[] f_a = new double[0];
      double[] f_b = new double[0];
      double[] f_c = new double[0];
      long[] f_d = new long[0];
      int f_e;
      int f_f;

      void a(int var1) {
         if (this.f_a.length != var1) {
            double[] var2 = new double[var1];
            double[] var3 = new double[var1];
            double[] var4 = new double[var1];
            long[] var5 = new long[var1];
            int var6 = Math.min(this.f_f, var1);

            for (int var7 = 0; var7 < var6; var7++) {
               int var8 = this.b(this.f_f - var6 + var7);
               var2[var7] = this.f_a[var8];
               var3[var7] = this.f_b[var8];
               var4[var7] = this.f_c[var8];
               var5[var7] = this.f_d[var8];
            }

            this.f_a = var2;
            this.f_b = var3;
            this.f_c = var4;
            this.f_d = var5;
            this.f_e = 0;
            this.f_f = var6;
         }
      }

      int b(int var1) {
         return (this.f_e + var1) % this.f_a.length;
      }

      void a(double var1, double var3, double var5, long var7) {
         if (this.f_f == this.f_a.length) {
            this.a();
         }

         int var9 = this.b(this.f_f);
         this.f_a[var9] = var1;
         this.f_b[var9] = var3;
         this.f_c[var9] = var5;
         this.f_d[var9] = var7;
         this.f_f++;
      }

      void a() {
         this.f_e = (this.f_e + 1) % this.f_a.length;
         this.f_f--;
      }
   }
}
