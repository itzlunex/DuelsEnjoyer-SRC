package com.duelsenjoyer.client.d.f;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public final class C_aw extends com.duelsenjoyer.client.d.C_b {
   private final com.duelsenjoyer.client.e.C_o<C_aw.I_c> f_m;
   private final com.duelsenjoyer.client.e.C_o<C_aw.I_a> f_n;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_o;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_p;
   private final com.duelsenjoyer.client.e.C_o<Double> f_q;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_r;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_s;
   private final com.duelsenjoyer.client.e.C_o<C_aw.I_b> f_t;
   private final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.e.C_p> f_u;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_v;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_w;
   private final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.e.C_p> f_x;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_y;
   private final com.duelsenjoyer.client.e.C_o<com.duelsenjoyer.client.e.C_p> f_z;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_A;
   private final List<AbstractClientPlayer> f_B = new ArrayList<>();

   public C_aw() {
      super(com.duelsenjoyer.client.d.C_a.f_e, "threads", "Smooth, anti-aliased lines from your crosshair to every player, coloured by distance.");
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      com.duelsenjoyer.client.e.C_q var2 = this.f_f.a("Colors");
      this.f_m = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                     .b("render-mode"))
                  .d("Smooth = anti-aliased lines on the screen that fade in from the crosshair. World = classic 3D lines."))
               .a(C_aw.I_c.Screen))
            .a()
      );
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                     .b("anchor"))
                  .d("Which part of the player the thread points at."))
               .a(C_aw.I_a.Body))
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("range")
            .d("Players farther away than this get no thread.")
            .a(Integer.valueOf(256))
            .a(8, 1024)
            .b(16, 512)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.e.C_i.I_a().b("max-count").d("Only the closest players get a thread.").a(Integer.valueOf(12)).a(1, 100).b(1, 40).a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a().b("width").d("Thickness of the threads.").a(Double.valueOf(1.5)).a(0.5, 6.0).b(0.5, 4.0).a(1).c()
      );
      this.f_r = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("fade").d("Distant threads become more transparent.").a(true).a());
      this.f_s = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("end-marker").d("Draws a small ring under each targeted player.").a(true).a());
      this.f_t = var2.a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                     .b("color-mode"))
                  .d("Distance = close colour near you, theme accent far away. Theme = always the accent. Custom = the colour below."))
               .a(C_aw.I_b.Distance))
            .a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.e.C_d.I_a()
            .b("close-color")
            .d("Colour of threads to players right next to you.")
            .a(255, 64, 80, 255)
            .a(() -> this.f_t.get() == C_aw.I_b.Distance)
            .a()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("close-distance")
            .d("Up to this distance the thread has the full close colour.")
            .a(Integer.valueOf(6))
            .a(0, 64)
            .b(0, 32)
            .a(() -> this.f_t.get() == C_aw.I_b.Distance)
            .a()
      );
      this.f_w = var2.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("far-distance")
            .d("From this distance on the thread has the full theme colour.")
            .a(Integer.valueOf(48))
            .a(4, 512)
            .b(8, 160)
            .a(() -> this.f_t.get() == C_aw.I_b.Distance)
            .a()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.e.C_d.I_a()
            .b("custom-color")
            .d("Thread colour in Custom mode.")
            .a(255, 255, 255, 255)
            .a(() -> this.f_t.get() == C_aw.I_b.Custom)
            .a()
      );
      this.f_y = var2.a(new com.duelsenjoyer.client.e.C_c.I_a().b("friends-colored").d("Friends get their own colour.").a(true).a());
      this.f_z = var2.a(
         new com.duelsenjoyer.client.e.C_d.I_a().b("friend-color").d("Colour used for friends.").a(80, 255, 170, 255).a(() -> this.f_y.get()).a()
      );
      this.f_A = var2.a(new com.duelsenjoyer.client.e.C_c.I_a().b("hide-friends").d("No threads to friends at all.").a(false).a());
      this.f_j = false;
   }

   @Override
   public void h() {
      this.f_B.clear();
   }

   private boolean a() {
      double var1 = (double)this.f_o.get().intValue() * this.f_o.get().intValue();
      this.f_B.clear();

      for (AbstractClientPlayer var4 : this.f_a.level.players()) {
         if (var4 != this.f_a.player
            && !var4.isDeadOrDying()
            && !(this.f_a.player.distanceToSqr(var4) > var1)
            && (!this.f_A.get() || !com.duelsenjoyer.client.g.C_o.a().b(var4))) {
            this.f_B.add(var4);
         }
      }

      if (this.f_B.isEmpty()) {
         return false;
      }

      this.f_B.sort((var1x, var2) -> Double.compare(this.f_a.player.distanceToSqr(var1x), this.f_a.player.distanceToSqr(var2)));
      return true;
   }

   private Vec3 a(AbstractClientPlayer var1, float var2) {
      Vec3 var3 = com.duelsenjoyer.client.g.C_af.b(var1, var2);
      double var4 = var1.getBbHeight();

      return switch ((C_aw.I_a)this.f_n.get()) {
         case Head -> var3.add(0.0, var4 * 0.9, 0.0);
         case Body -> var3.add(0.0, var4 * 0.5, 0.0);
         case Feet -> var3;
      };
   }

   private float a(float var1) {
      return this.f_r.get() ? 1.0F - 0.65F * Math.min(1.0F, var1 / this.f_o.get().intValue()) : 1.0F;
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_n var1) {
      if (this.f_a.player != null && this.f_a.level != null && this.f_m.get() == C_aw.I_c.World && this.a()) {
         Camera var2 = this.f_a.gameRenderer.mainCamera();
         double var3 = Math.toRadians(var2.yRot());
         double var5 = Math.toRadians(var2.xRot());
         Vec3 var7 = var1.f_b.add(-Math.sin(var3) * Math.cos(var5), -Math.sin(var5), Math.cos(var3) * Math.cos(var5));
         float var8 = this.f_q.get().floatValue();
         int var9 = Math.min(this.f_p.get(), this.f_B.size());

         for (int var10 = 0; var10 < var9; var10++) {
            AbstractClientPlayer var11 = this.f_B.get(var10);
            Vec3 var12 = this.a(var11, var1.f_c);
            float var13 = this.f_a.player.distanceTo(var11);
            int var14 = this.b(var11, var13);
            float var15 = this.a(var13);
            com.duelsenjoyer.client.g.C_af.a(var7, var12, com.duelsenjoyer.client.g.C_ae.a(var14, var15), var8, true);
            if (this.f_s.get()) {
               com.duelsenjoyer.client.g.C_af.a(
                  com.duelsenjoyer.client.g.C_af.b(var11, var1.f_c).add(0.0, 0.05, 0.0),
                  var11.getBbWidth() * 0.75,
                  24,
                  com.duelsenjoyer.client.g.C_ae.a(var14, var15 * 0.8F),
                  var8,
                  true
               );
            }
         }
      }
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_m var1) {
      if (this.f_a.player != null && this.f_a.level != null && this.f_m.get() == C_aw.I_c.Screen && !this.f_a.gui.hud.isHidden() && this.a()) {
         GuiGraphicsExtractor var2 = var1.f_a;
         float var3 = var2.guiWidth();
         float var4 = var2.guiHeight();
         float var5 = var3 / 2.0F;
         float var6 = var4 / 2.0F;
         float var7 = this.f_q.get().floatValue() * 0.6F;
         int var8 = Math.min(this.f_p.get(), this.f_B.size());

         for (int var9 = 0; var9 < var8; var9++) {
            AbstractClientPlayer var10 = this.f_B.get(var9);
            Vec3 var11 = this.a(var10, var1.f_b);
            float var12 = this.f_a.player.distanceTo(var10);
            int var13 = this.b(var10, var12);
            float var14 = this.a(var12);
            double[] var15 = com.duelsenjoyer.client.g.C_ae.a(var11);
            boolean var18 = var15 != null;
            float var16;
            float var17;
            if (var18) {
               var16 = (float)var15[0];
               var17 = (float)var15[1];
            } else {
               double var19 = com.duelsenjoyer.client.g.C_ae.b(var11);
               float var21 = Math.max(var3, var4);
               var16 = var5 + (float)Math.cos(var19) * var21;
               var17 = var6 + (float)Math.sin(var19) * var21;
            }

            float var34 = var16 - var5;
            float var20 = var17 - var6;
            float var35 = (float)Math.hypot(var34, var20);
            if (!(var35 < 10.0F)) {
               float var22 = var34 / var35;
               float var23 = var20 / var35;
               float var24 = 7.0F;
               byte var25 = 5;
               float var26 = Math.min(var35 - var24, 46.0F);
               float var27 = var5 + var22 * var24;
               float var28 = var6 + var23 * var24;

               for (int var29 = 1; var29 <= var25; var29++) {
                  float var30 = var24 + var26 * var29 / var25;
                  float var31 = var5 + var22 * var30;
                  float var32 = var6 + var23 * var30;
                  float var33 = (var29 - 0.5F) / var25;
                  com.duelsenjoyer.client.g.C_ae.b(var2, var27, var28, var31, var32, var7, com.duelsenjoyer.client.g.C_ae.a(var13, var14 * var33 * var33));
                  var27 = var31;
                  var28 = var32;
               }

               com.duelsenjoyer.client.g.C_ae.b(var2, var27, var28, var16, var17, var7 * 2.6F, com.duelsenjoyer.client.g.C_ae.a(var13, var14 * 0.12F));
               com.duelsenjoyer.client.g.C_ae.b(var2, var27, var28, var16, var17, var7, com.duelsenjoyer.client.g.C_ae.a(var13, var14));
               if (this.f_s.get() && var18) {
                  com.duelsenjoyer.client.g.C_ae.b(var2, var16, var17, 7.0F, com.duelsenjoyer.client.g.C_ae.a(var13, 0.45F * var14));
                  com.duelsenjoyer.client.g.C_ae.b(var2, var16, var17, 3.2F, 1.0F, com.duelsenjoyer.client.g.C_ae.a(var13, var14));
                  com.duelsenjoyer.client.g.C_ae.a(var2, var16, var17, 1.2F, com.duelsenjoyer.client.g.C_ae.a(-1, var14));
               }
            }
         }
      }
   }

   private int b(AbstractClientPlayer var1, float var2) {
      if (this.f_y.get() && com.duelsenjoyer.client.g.C_o.a().b(var1)) {
         return com.duelsenjoyer.client.g.C_o.c() ? com.duelsenjoyer.client.g.C_o.b() | 0xFF000000 : this.f_z.get().b() | 0xFF000000;
      }

      return switch ((C_aw.I_b)this.f_t.get()) {
         case Distance -> {
            float var3 = this.f_v.get().intValue();
            float var4 = Math.max(var3 + 1.0F, this.f_w.get().intValue());
            yield com.duelsenjoyer.client.g.C_ae.a(
               this.f_u.get().b() | 0xFF000000, com.duelsenjoyer.client.f.C_a.k() | 0xFF000000, (var2 - var3) / (var4 - var3)
            );
         }
         case Theme -> com.duelsenjoyer.client.f.C_a.k() | 0xFF000000;
         case Custom -> this.f_x.get().b() | 0xFF000000;
      };
   }

   public enum I_a {
      Head,
      Body,
      Feet;
   }

   public enum I_b {
      Distance,
      Theme,
      Custom;
   }

   public enum I_c {
      Screen("Smooth (screen)"),
      World("World lines");

      private final String display;

      I_c(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
