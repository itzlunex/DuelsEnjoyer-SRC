package com.duelsenjoyer.client.module.render;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public final class CompassArrows extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = -1000;
   private static final Vec3 f_n = new Vec3(105.5, 0.0, -80.5);
   private final com.duelsenjoyer.client.setting.Setting<CompassArrows.I_d> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<CompassArrows.I_c> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<CompassArrows.I_b> f_A;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_B;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_C;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_D;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_E;
   private final Map<Integer, CompassArrows.I_a> f_F = new HashMap<>();
   private ClientLevel f_G;
   private long f_H;
   private long f_I;

   public CompassArrows() {
      super(
         com.duelsenjoyer.client.module.Category.f_e,
         "compass-arrows",
         "Smooth, glowing arrows around your crosshair that point at players outside your view, with distance labels."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Colors");
      this.f_o = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("show"))
                  .d("Off-screen = only for players you can't see on screen. Always = for every player in range."))
               .a(CompassArrows.I_d.OffScreen))
            .a()
      );
      this.f_p = var1.a(new com.duelsenjoyer.client.setting.IntSetting.I_a().b("range").d("Maximum distance in blocks.").a(Integer.valueOf(96)).a(8, 1024).b(16, 256).a());
      this.f_q = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("friends").d("Also point at your friends.").a(true).a());
      this.f_r = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("mitte-duels").d("Extra arrow to the Mitte Duels centre (105.5 0 -80.5).").a(false).a());
      this.f_s = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("shape"))
                  .d("Look of the arrows."))
               .a(CompassArrows.I_c.Triangle))
            .a()
      );
      this.f_t = var2.a(new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("size").d("Size of the arrows.").a(Double.valueOf(6.0)).a(2.0, 16.0).b(3.0, 12.0).a(1).c());
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("radius")
            .d("Distance of the arrows from the crosshair.")
            .a(Double.valueOf(42.0))
            .a(10.0, 200.0)
            .b(16.0, 120.0)
            .a(0)
            .c()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a().b("opacity").d("Overall opacity of the arrows.").a(Integer.valueOf(90)).a(10, 100).b(10, 100).a()
      );
      this.f_w = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("glow").d("Soft glow behind each arrow.").a(true).a());
      this.f_x = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("distance-text").d("Small distance label next to each arrow.").a(true).a());
      this.f_y = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("pulse-close").d("Arrows of players closer than 8 blocks pulse.").a(true).a());
      this.f_z = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("track-arc").d("A faint arc on the compass circle under every arrow.").a(true).a());
      this.f_A = var3.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("color-mode"))
                  .d("Distance = near colour up close, far colour far away. Theme = your GUI accent. Custom = one colour."))
               .a(CompassArrows.I_b.Distance))
            .a()
      );
      this.f_B = var3.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("near-color")
            .d("Colour of close players (Distance).")
            .a(255, 77, 94, 255)
            .a(() -> this.f_A.get() == CompassArrows.I_b.Distance)
            .a()
      );
      this.f_C = var3.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("far-color")
            .d("Colour of far players (Distance).")
            .a(255, 209, 102, 255)
            .a(() -> this.f_A.get() == CompassArrows.I_b.Distance)
            .a()
      );
      this.f_D = var3.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("color")
            .d("Colour of all arrows (Custom).")
            .a(255, 255, 255, 255)
            .a(() -> this.f_A.get() == CompassArrows.I_b.Custom)
            .a()
      );
      this.f_E = var3.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a().b("mitte-color").d("Colour of the Mitte Duels arrow.").a(167, 139, 250, 255).a(() -> this.f_r.get()).a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_F.clear();
      this.f_H = 0L;
      this.f_G = null;
   }

   @Override
   public void h() {
      this.f_F.clear();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_a.level != null && this.f_a.player != null) {
         if (this.f_a.level != this.f_G) {
            this.f_F.clear();
            this.f_G = this.f_a.level;
         }

         long var2 = System.nanoTime();
         float var4 = this.f_H == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_H) / 1.0E9F);
         this.f_H = var2;
         this.f_I++;
         float var5 = (float)(var2 % 100000000000L) / 1.0E9F;
         GuiGraphicsExtractor var6 = var1.f_a;
         float var7 = var6.guiWidth();
         float var8 = var6.guiHeight();
         float var9 = var7 / 2.0F;
         float var10 = var8 / 2.0F;
         double var11 = (double)this.f_p.get().intValue() * this.f_p.get().intValue();
         Vec3 var13 = this.f_a.player.getPosition(var1.f_b);

         for (AbstractClientPlayer var15 : this.f_a.level.players()) {
            if (var15 != this.f_a.player && !var15.isSpectator() && var15.isAlive() && !(this.f_a.player.distanceToSqr(var15) > var11)) {
               boolean var16 = com.duelsenjoyer.client.util.FriendsManager.a().b(var15);
               if (!var16 || this.f_q.get()) {
                  Vec3 var17 = var15.getPosition(var1.f_b);
                  Vec3 var18 = new Vec3(var17.x, var17.y + var15.getBbHeight() * 0.6, var17.z);
                  float var19 = (float)Math.sqrt(var18.distanceToSqr(var13));
                  int var20 = var16 ? com.duelsenjoyer.client.util.FriendsManager.a(this.a(var19)) : this.a(var19);
                  this.a(var15.getId(), var18, var19, var20, var7, var8, var4);
               }
            }
         }

         if (this.f_r.get()) {
            Vec3 var21 = new Vec3(f_n.x, Math.max(f_n.y, var13.y), f_n.z);
            float var23 = (float)Math.hypot(f_n.x - var13.x, f_n.z - var13.z);
            this.a(-1000, var21, var23, this.f_E.get().b() | 0xFF000000, var7, var8, var4);
         }

         float var22 = this.f_v.get().intValue() / 100.0F;
         Iterator var24 = this.f_F.values().iterator();

         while (var24.hasNext()) {
            CompassArrows.I_a var25 = (CompassArrows.I_a)var24.next();
            if (var25.f_h != this.f_I) {
               var25.f_b = com.duelsenjoyer.client.util.Render2DUtil.a(var25.f_b, 0.0F, 10.0F, var4);
               if (var25.f_b < 0.01F) {
                  var24.remove();
                  continue;
               }
            }

            if (var25.f_b > 0.01F) {
               this.a(var6, var25, var9, var10, var22, var5);
            }
         }
      }
   }

   private void a(int var1, Vec3 var2, float var3, int var4, float var5, float var6, float var7) {
      double[] var8 = com.duelsenjoyer.client.util.Render2DUtil.a(var2);
      boolean var9 = var8 != null && var8[0] > 0.0 && var8[0] < var5 && var8[1] > 0.0 && var8[1] < var6;
      boolean var10 = this.f_o.get() == CompassArrows.I_d.Always || !var9;
      float var11 = (float)com.duelsenjoyer.client.util.Render2DUtil.b(var2);
      CompassArrows.I_a var12 = this.f_F.get(var1);
      if (var12 == null) {
         var12 = new CompassArrows.I_a();
         var12.f_a = var11;
         this.f_F.put(var1, var12);
      }

      float var13 = (float)Math.atan2(Math.sin(var11 - var12.f_a), Math.cos(var11 - var12.f_a));
      var12.f_a = var12.f_a + var13 * (1.0F - (float)Math.exp(-18.0F * var7));
      var12.f_b = com.duelsenjoyer.client.util.Render2DUtil.a(var12.f_b, var10 ? 1.0F : 0.0F, var10 ? 8.0F : 12.0F, var7);
      var12.f_c = var4;
      var12.f_d = var1 != -1000 && var3 < 8.0F;
      var12.f_f = var12.f_f < 0.0F ? var3 : com.duelsenjoyer.client.util.Render2DUtil.a(var12.f_f, var3, 6.0F, var7);
      if (var12.f_e != Math.round(var12.f_f)) {
         var12.f_e = Math.round(var12.f_f);
         var12.f_g = var12.f_e + "m";
      }

      var12.f_h = this.f_I;
   }

   private int a(float var1) {
      switch ((CompassArrows.I_b)this.f_A.get()) {
         case Theme:
            return com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         case Custom:
            return this.f_D.get().b() | 0xFF000000;
         default:
            float var2 = Math.min(1.0F, Math.max(0.0F, (var1 - 6.0F) / 60.0F));
            return com.duelsenjoyer.client.util.Render2DUtil.a(this.f_B.get().b() | 0xFF000000, this.f_C.get().b() | 0xFF000000, var2);
      }
   }

   private void a(GuiGraphicsExtractor var1, CompassArrows.I_a var2, float var3, float var4, float var5, float var6) {
      float var7 = var2.f_b * var5;
      float var8 = com.duelsenjoyer.client.util.Render2DUtil.c(Math.min(1.0F, var2.f_b * 1.15F));
      float var9 = this.f_t.get().floatValue() * Math.max(0.2F, var8);
      if (this.f_y.get() && var2.f_d) {
         float var10 = 0.5F + 0.5F * (float)Math.sin(var6 * 9.0F);
         var9 *= 1.0F + 0.16F * var10;
      }

      float var29 = this.f_u.get().floatValue() + (1.0F - var2.f_b) * 8.0F + 1.2F * (float)Math.sin(var6 * 2.2F + var2.f_a);
      float var11 = (float)Math.cos(var2.f_a);
      float var12 = (float)Math.sin(var2.f_a);
      float var13 = -var12;
      float var14 = var11;
      float var15 = var3 + var11 * var29;
      float var16 = var4 + var12 * var29;
      float var17 = var15 + var11 * var9 * 1.45F;
      float var18 = var16 + var12 * var9 * 1.45F;
      float var19 = var9 * 0.82F;
      int var20 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_c, -1, 0.28F);
      int var21 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_c, -16777216, 0.22F);
      if (this.f_z.get()) {
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var3, var4, var29 - 2.0F, var2.f_a - 0.2F, 0.4F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_c, 0.22F * var7));
      }

      if (this.f_w.get()) {
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1,
            var15 + var11 * var9 * 0.6F,
            var16 + var12 * var9 * 0.6F,
            var9 * 2.4F,
            com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_c, 0.42F * var7 * com.duelsenjoyer.client.theme.ThemeManager.e())
         );
      }

      if (this.f_s.get() == CompassArrows.I_c.Triangle) {
         float var22 = var15 + var11 * var9 * 0.42F;
         float var23 = var16 + var12 * var9 * 0.42F;
         float var24 = var15 + var13 * var19;
         float var25 = var16 + var14 * var19;
         float var26 = var15 - var13 * var19;
         float var27 = var16 - var14 * var19;
         float var28 = 0.9F;
         com.duelsenjoyer.client.util.Render2DUtil.c(
            var1,
            var17 + var11 * var28,
            var18 + var12 * var28,
            var24 + var13 * var28 - var11 * var28,
            var25 + var14 * var28 - var12 * var28,
            var22 - var11 * var28,
            var23 - var12 * var28,
            com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.35F * var7)
         );
         com.duelsenjoyer.client.util.Render2DUtil.c(
            var1,
            var17 + var11 * var28,
            var18 + var12 * var28,
            var22 - var11 * var28,
            var23 - var12 * var28,
            var26 - var13 * var28 - var11 * var28,
            var27 - var14 * var28 - var12 * var28,
            com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.35F * var7)
         );
         com.duelsenjoyer.client.util.Render2DUtil.c(var1, var17, var18, var24, var25, var22, var23, com.duelsenjoyer.client.util.Render2DUtil.a(var20, var7));
         com.duelsenjoyer.client.util.Render2DUtil.c(var1, var17, var18, var22, var23, var26, var27, com.duelsenjoyer.client.util.Render2DUtil.a(var21, var7));
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var22, var23, var17, var18, Math.max(0.5F, var9 * 0.09F), com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.45F * var7));
      } else {
         float var30 = Math.max(1.2F, var9 * 0.3F);
         float var32 = var15 + var13 * var19;
         float var34 = var16 + var14 * var19;
         float var36 = var15 - var13 * var19;
         float var38 = var16 - var14 * var19;
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var32, var34, var17, var18, var30 + 1.4F, com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.32F * var7));
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var36, var38, var17, var18, var30 + 1.4F, com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.32F * var7));
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var32, var34, var17, var18, var30, com.duelsenjoyer.client.util.Render2DUtil.a(var20, var7));
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var36, var38, var17, var18, var30, com.duelsenjoyer.client.util.Render2DUtil.a(var20, var7));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var17, var18, var30 * 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(var20, var7));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var32, var34, var30 * 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(var20, var7));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var36, var38, var30 * 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(var20, var7));
      }

      if (this.f_x.get() && var2.f_g != null) {
         float var31 = 0.62F;
         float var33 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_g) * var31 + 7.0F;
         float var35 = 8.5F;
         float var37 = var29 - 4.0F - Math.abs(var11) * var33 * 0.5F - Math.abs(var12) * var35 * 0.5F;
         float var39 = var3 + var11 * var37;
         float var40 = var4 + var12 * var37;
         float var41 = 0.9F * var7;
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1,
            var39 - var33 / 2.0F,
            var40 - var35 / 2.0F,
            var39 + var33 / 2.0F,
            var40 + var35 / 2.0F,
            var35 / 2.0F,
            com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.72F * var41)
         );
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1,
            var2.f_g,
            var39 - com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_g) * var31 / 2.0F,
            var40 - 3.6F * var31 * 1.3F + 0.4F,
            var31,
            com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(-723976, var2.f_c, 0.25F), var41)
         );
      }
   }

   private static final class I_a {
      float f_a;
      float f_b;
      int f_c;
      boolean f_d;
      int f_e = -1;
      float f_f = -1.0F;
      String f_g;
      long f_h;
   }

   public enum I_b {
      Distance,
      Theme,
      Custom;
   }

   public enum I_c {
      Triangle,
      Chevron;
   }

   public enum I_d {
      OffScreen,
      Always;

      @Override
      public String toString() {
         return this == OffScreen ? "Off-screen" : "Always";
      }
   }
}
