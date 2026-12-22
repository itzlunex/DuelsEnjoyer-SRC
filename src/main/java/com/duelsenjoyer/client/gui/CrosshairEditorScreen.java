package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix3x2fStack;

public final class CrosshairEditorScreen extends Screen {
   private static final int[] f_a = new int[]{9, 11, 15, 21, 27};
   private static final int f_b = 6;
   private final Screen f_c;
   private final com.duelsenjoyer.client.module.render.Crosshair f_d;
   private com.duelsenjoyer.client.module.render.Crosshair.I_a f_e;
   private boolean f_f = true;
   private boolean f_g = true;
   private boolean f_h;
   private int f_i;
   private int f_j = -1;
   private boolean f_k;
   private boolean f_l;
   private int f_m;
   private int f_n;
   private boolean f_o;
   private boolean f_p;
   private final List<Button> f_q = new ArrayList<>();
   private final List<Button> f_r = new ArrayList<>();
   private Button f_s;
   private Button f_t;
   private Button f_u;
   private Button f_v;
   private Button f_w;
   private Button f_x;
   private Button f_y;
   private int f_z;
   private int f_A;
   private int f_B;
   private int f_C;
   private int f_D;
   private int f_E;
   private int f_F;
   private com.duelsenjoyer.client.module.render.Crosshair.I_a f_G;

   public CrosshairEditorScreen(Screen var1, com.duelsenjoyer.client.module.render.Crosshair var2) {
      super(Component.literal("Crosshair Editor"));
      this.f_c = var1;
      this.f_d = var2;
      this.f_e = var2.b().c();
   }

   private void a(int var1) {
      int var2 = com.duelsenjoyer.client.module.render.Crosshair.I_a.f_a.length;
      this.f_i = Math.floorMod(this.f_i + var1, var2);
      this.f_G = null;
      this.f_e = com.duelsenjoyer.client.module.render.Crosshair.I_a.a(com.duelsenjoyer.client.module.render.Crosshair.I_a.f_a[this.f_i], this.f_e.f_b);
      this.c();
      this.b();
   }

   private void b(int var1) {
      int var2 = 0;

      while (var2 < f_a.length && f_a[var2] != this.f_e.f_b) {
         var2++;
      }

      if (this.f_G == null) {
         this.f_G = this.f_e;
      }

      this.f_e = this.f_G.a(f_a[Math.floorMod(var2 + var1, f_a.length)]);
      this.c();
      this.clearWidgets();
      this.init();
   }

   private void c(int var1) {
      this.f_d.a(Math.floorMod(this.f_d.c() - 1 + var1, 6) + 1);
      this.b();
   }

   private void a(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5, int var6) {
      int var7 = this.font.width(var2);
      float var8 = var7 > var5 ? Math.max(0.5F, (float)var5 / var7) : 1.0F;
      var1.pose().pushMatrix();
      var1.pose().translate(var3, var4 + 4.0F * (1.0F - var8));
      var1.pose().scale(var8, var8);
      var1.text(this.font, Component.literal(var2), 0, 0, var6);
      var1.pose().popMatrix();
   }

   protected void init() {
      this.f_q.clear();
      this.f_r.clear();
      int var1 = this.f_e.f_b;
      short var2 = 128;
      byte var3 = 18;
      byte var4 = 3;
      byte var5 = 8;
      int var6 = var5 * var3 + (var5 - 1) * var4;
      int var7 = this.height - 44 - 24;
      int var8 = Math.max(60, this.width / 2 - 28 - var2 - 26);
      this.f_B = Math.max(3, Math.min(var8, var7) / var1);
      int var9 = this.f_B * var1;
      int var10 = Math.max(var9, var6);
      int var11 = var10 + 16 + 28;
      this.f_C = 10;
      this.f_D = Math.max(4, (this.height - var11) / 2);
      this.f_E = this.f_C + 8 + var9 + 14 + var2 + 8;
      this.f_F = this.f_D + var11;
      int var12 = this.f_D + 16 + 20;
      this.f_z = this.f_C + 8;
      this.f_A = var12 + (var10 - var9) / 2;
      int var13 = this.f_z + var9 + 14;
      int var14 = var12 + (var10 - var6) / 2;
      int var15 = var2 / 2 - 2;
      this.f_s = this.a(Button.builder(Component.empty(), var1x -> {
         this.f_h = false;
         this.b();
      }).bounds(var13, var14, var15, var3).build());
      this.f_t = this.a(Button.builder(Component.empty(), var1x -> {
         this.f_h = true;
         this.b();
      }).bounds(var13 + var15 + 4, var14, var15, var3).build());
      var14 += var3 + var4;
      this.f_u = this.a(Button.builder(Component.empty(), var1x -> {
         this.f_f = !this.f_f;
         this.b();
      }).bounds(var13, var14, var15, var3).build());
      this.f_v = this.a(Button.builder(Component.empty(), var1x -> {
         this.f_g = !this.f_g;
         this.b();
      }).bounds(var13 + var15 + 4, var14, var15, var3).build());
      var14 += var3 + var4;
      this.f_w = this.a(Button.builder(Component.empty(), var1x -> this.a(1)).bounds(var13, var14, var2, var3).build());
      var14 += var3 + var4;
      this.f_x = this.a(Button.builder(Component.empty(), var1x -> this.b(1)).bounds(var13, var14, var15, var3).build());
      this.f_y = this.a(Button.builder(Component.empty(), var1x -> this.c(1)).bounds(var13 + var15 + 4, var14, var15, var3).build());
      var14 += var3 + var4;
      this.a(Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Clear")), var1x -> {
         this.f_G = null;
         this.f_e.a();
         this.c();
      }).bounds(var13, var14, var15, var3).build());
      this.a(Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Invert")), var1x -> {
         this.f_G = null;
         this.f_e.b();
         this.c();
      }).bounds(var13 + var15 + 4, var14, var15, var3).build());
      var14 += var3 + var4;
      this.a(Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Move on screen")), var1x -> this.a(true)).bounds(var13, var14, var2, var3).build());
      var14 += var3 + var4;
      this.a(
         Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Reset position")), var1x -> this.f_d.a(0, 0)).bounds(var13, var14, var2, var3).build()
      );
      var14 += var3 + var4;
      this.a(Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Done")), var1x -> this.onClose()).bounds(var13, var14, var2, var3).build());
      byte var16 = 90;
      this.f_r
         .add(
            (Button)this.addRenderableWidget(
               Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Centre")), var1x -> this.f_d.a(0, 0))
                  .bounds(this.width / 2 - var16 - 3, this.height - 30, var16, 20)
                  .build()
            )
         );
      this.f_r
         .add(
            (Button)this.addRenderableWidget(
               Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Back")), var1x -> this.a(false))
                  .bounds(this.width / 2 + 3, this.height - 30, var16, 20)
                  .build()
            )
         );
      this.b();
      this.a();
   }

   private Button a(Button var1) {
      this.f_q.add((Button)this.addRenderableWidget(var1));
      return var1;
   }

   private void a(boolean var1) {
      this.f_k = var1;
      this.f_l = false;
      this.f_j = -1;
      this.a();
   }

   private void a() {
      for (Button var2 : this.f_q) {
         var2.visible = !this.f_k;
      }

      for (Button var4 : this.f_r) {
         var4.visible = this.f_k;
      }
   }

   private void b() {
      this.f_s.setMessage(Component.literal((this.f_h ? "" : "● ") + "✏ " + com.duelsenjoyer.client.Lang.a("Paint")));
      this.f_t.setMessage(Component.literal((this.f_h ? "● " : "") + "⌫ " + com.duelsenjoyer.client.Lang.a("Erase")));
      this.f_s.active = this.f_h;
      this.f_t.active = !this.f_h;
      this.f_u.setMessage(Component.literal(com.duelsenjoyer.client.Lang.a("Mirror L/R") + ": " + com.duelsenjoyer.client.Lang.a(this.f_f ? "On" : "Off")));
      this.f_v.setMessage(Component.literal(com.duelsenjoyer.client.Lang.a("Mirror U/D") + ": " + com.duelsenjoyer.client.Lang.a(this.f_g ? "On" : "Off")));
      this.f_w
         .setMessage(
            Component.literal(
               com.duelsenjoyer.client.Lang.a("Shape")
                  + " "
                  + (this.f_i + 1)
                  + "/"
                  + com.duelsenjoyer.client.module.render.Crosshair.I_a.f_a.length
                  + ": "
                  + com.duelsenjoyer.client.Lang.a(com.duelsenjoyer.client.module.render.Crosshair.I_a.f_a[this.f_i])
                  + "  ›"
            )
         );
      this.f_x.setMessage(Component.literal(com.duelsenjoyer.client.Lang.a("Grid") + ": " + this.f_e.f_b + "×" + this.f_e.f_b));
      this.f_y.setMessage(Component.literal(com.duelsenjoyer.client.Lang.a("Pixel") + ": " + this.f_d.c() + " px"));
   }

   private void c() {
      this.f_d.a(this.f_e);
   }

   private int d() {
      return Math.max(1, this.minecraft.getWindow().getGuiScale());
   }

   private int e() {
      return this.minecraft.getWindow().getWidth();
   }

   private int f() {
      return this.minecraft.getWindow().getHeight();
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      var1.fill(0, 0, this.width, this.height, this.f_k ? 671088640 : 1342177280);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.f_k) {
         this.a(var1);
      }

      int var5 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      if (!this.f_k) {
         this.a(var1, var2, var3, var5);
      }

      this.b(var1, var2, var3, var5);
      if (this.f_k) {
         String var6 = com.duelsenjoyer.client.Lang.a(
            "Drag the crosshair anywhere  ·  snaps to the centre (Shift = no snap)  ·  arrow keys = 1 pixel  ·  R = centre  ·  Esc = back"
         );
         Render2DUtil.a(var1, var6, this.width / 2.0F, 14.0F, 0.8F, -723976, var5, 1.0F);
         int var7 = this.f_d.d();
         int var8 = this.f_d.e();
         String var9 = var7 == 0 && var8 == 0 ? com.duelsenjoyer.client.Lang.a("Centred") : String.format(Locale.ROOT, "x %+d  ·  y %+d px", var7, var8);
         Render2DUtil.a(var1, var9, this.width / 2.0F, this.height - 42.0F, 0.8F, -723976, var5, 1.0F);
      }

      super.extractRenderState(var1, var2, var3, var4);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      Render2DUtil.a(var1, this.f_C, this.f_D, this.f_E, this.f_F, com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), Render2DUtil.a(Render2DUtil.b(), 0.93F));
      Render2DUtil.a(var1, this.f_C, this.f_D, this.f_E, this.f_F, com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), 1.0F, Render2DUtil.a(var4, 0.35F));
      ClickGuiThemeHelper.a(
         var1, this.f_C, this.f_D, this.f_E, this.f_F, com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), 30.0F, 1.0F / Render2DUtil.a(), System.currentTimeMillis(), 1.0F, false
      );
      var1.text(this.font, Component.literal(com.duelsenjoyer.client.Lang.a("Crosshair Editor")), this.f_C + 8, this.f_D + 7, var4);
      int var5 = this.f_E - this.f_C - 16;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Click a cell to paint  ·  right-click erases  ·  drag to draw"), this.f_C + 8, this.f_D + 20, var5, -4737852);
      this.a(var1, com.duelsenjoyer.client.Lang.a("The glowing cell is where your crosshair sits"), this.f_C + 8, this.f_F - 13, var5, -7435108);
      int var6 = this.f_e.f_b;
      int var7 = this.f_B;
      int var8 = this.f_z;
      int var9 = this.f_A;
      int var10 = var7 * var6;
      int var11 = var6 / 2;
      int var12 = this.f_d.u() ? -1 : this.f_d.t() | 0xFF000000;

      for (int var13 = 0; var13 < var6; var13++) {
         for (int var14 = 0; var14 < var6; var14++) {
            int var15 = var8 + var14 * var7;
            int var16 = var9 + var13 * var7;
            int var17 = (var14 + var13) % 2 == 0 ? -15067100 : -14738389;
            if (var14 == var11 || var13 == var11) {
               var17 = Render2DUtil.a(var17, var4, 0.1F);
            }

            var1.fill(var15, var16, var15 + var7, var16 + var7, this.f_e.a(var14, var13) ? var12 : var17);
         }
      }

      int var32 = this.d();
      Matrix3x2fStack var33 = var1.pose();
      var33.pushMatrix();
      var33.scale(1.0F / var32, 1.0F / var32);
      int var34 = 1090519039;
      int var35 = -2130706433;

      for (int var36 = 0; var36 <= var6; var36++) {
         int var18 = var36 != 0 && var36 != var6 ? var34 : var35;
         int var19 = (var8 + var36 * var7) * var32;
         int var20 = (var9 + var36 * var7) * var32;
         var1.fill(var19, var9 * var32, var19 + 1, (var9 + var10) * var32 + 1, var18);
         var1.fill(var8 * var32, var20, (var8 + var10) * var32 + 1, var20 + 1, var18);
      }

      int var37 = (var8 + var11 * var7) * var32;
      int var38 = (var9 + var11 * var7) * var32;
      int var39 = var7 * var32;
      int var40 = var4;
      var1.fill(var37 - 1, var38 - 1, var37 + var39 + 2, var38, var40);
      var1.fill(var37 - 1, var38 + var39 + 1, var37 + var39 + 2, var38 + var39 + 2, var40);
      var1.fill(var37 - 1, var38, var37, var38 + var39 + 1, var40);
      var1.fill(var37 + var39 + 1, var38, var37 + var39 + 2, var38 + var39 + 1, var40);
      int var21 = Math.max(1, var39 / 5);
      int var22 = var37 + (var39 - var21 + 1) / 2;
      int var23 = var38 + (var39 - var21 + 1) / 2;
      var1.fill(var22, var23, var22 + var21, var23 + var21, Render2DUtil.a(this.f_e.a(var11, var11) ? -16777216 : var4, 0.9F));
      var33.popMatrix();
      int var24 = this.a((double)var2, this.f_z);
      int var25 = this.a((double)var3, this.f_A);
      if (var24 >= 0 && var25 >= 0 && var24 < var6 && var25 < var6) {
         for (int[] var29 : this.a(var24, var25)) {
            int var30 = var8 + var29[0] * var7;
            int var31 = var9 + var29[1] * var7;
            Render2DUtil.a(var1, var30, var31, var30 + var7, var31 + var7, 1.0F, 1.0F, Render2DUtil.a(this.f_h ? -38037 : -1, 0.8F));
         }
      }
   }

   private void a(GuiGraphicsExtractor var1) {
      int var2 = this.d();
      int var3 = this.e();
      int var4 = this.f();
      int var5 = var3 / 2;
      int var6 = var4 / 2;
      int var7 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      int var8 = 10 * var2;
      Matrix3x2fStack var9 = var1.pose();
      var9.pushMatrix();
      var9.scale(1.0F / var2, 1.0F / var2);

      for (int var10 = -(var5 / var8); var5 + var10 * var8 < var3; var10++) {
         int var11 = var5 + var10 * var8;
         if (var10 != 0) {
            var1.fill(var11, 0, var11 + 1, var4, var10 % 5 == 0 ? 754974719 : 352321535);
         }
      }

      for (int var19 = -(var6 / var8); var6 + var19 * var8 < var4; var19++) {
         int var21 = var6 + var19 * var8;
         if (var19 != 0) {
            var1.fill(0, var21, var3, var21 + 1, var19 % 5 == 0 ? 754974719 : 352321535);
         }
      }

      boolean var20 = this.f_d.d() == 0;
      boolean var22 = this.f_d.e() == 0;
      var1.fill(var5, 0, var5 + 1, var4, Render2DUtil.a(var7, (!this.f_l || !this.f_o) && !var20 ? 0.4F : 0.85F));
      var1.fill(0, var6, var3, var6 + 1, Render2DUtil.a(var7, (!this.f_l || !this.f_p) && !var22 ? 0.4F : 0.85F));
      int var12 = 3 * var2;
      var1.fill(var5 - var12, var6 - var12, var5 + var12 + 1, var6 + var12 + 1, -1879048192);
      var1.fill(var5 - var12 + 1, var6 - var12 + 1, var5 + var12, var6 + var12, -1);
      int var13 = 9 * var2;
      int var14 = 4 * var2;

      for (int var15 = -1; var15 <= 1; var15 += 2) {
         for (int var16 = -1; var16 <= 1; var16 += 2) {
            int var17 = var5 + var15 * var13;
            int var18 = var6 + var16 * var13;
            var1.fill(Math.min(var17, var17 - var15 * var14), var18, Math.max(var17, var17 - var15 * var14) + 1, var18 + 1, -1);
            var1.fill(var17, Math.min(var18, var18 - var16 * var14), var17 + 1, Math.max(var18, var18 - var16 * var14) + 1, -1);
         }
      }

      var9.popMatrix();
      Render2DUtil.a(var1, com.duelsenjoyer.client.Lang.a("Original centre"), this.width / 2.0F, this.height / 2.0F + 18.0F, 0.7F, -723976, var7, 0.9F);
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      int var5 = this.d();
      int[] var6 = this.f_d.b(this.e(), this.f());
      com.duelsenjoyer.client.module.render.Crosshair.a(var1, this.f_e, var6[0], var6[1], var5, this.f_d.c(), this.f_d.t(), this.f_d.v(), this.f_d.u());
      if (this.f_k) {
         int var7 = this.g();
         boolean var8 = this.f_l || this.a((double)var2, (double)var3);
         if (var6[0] != this.e() / 2 || var6[1] != this.f() / 2) {
            Render2DUtil.b(var1, (float)(this.e() / 2) / var5, (float)(this.f() / 2) / var5, (float)var6[0] / var5, (float)var6[1] / var5, 0.6F, Render2DUtil.a(var4, 0.6F));
         }

         float var9 = (float)(var6[0] - var7) / var5 - 2.0F;
         float var10 = (float)(var6[1] - var7) / var5 - 2.0F;
         float var11 = (float)(var6[0] + var7) / var5 + 2.0F;
         float var12 = (float)(var6[1] + var7) / var5 + 2.0F;
         Render2DUtil.a(var1, var9, var10, var11, var12, 3.0F, 1.0F, Render2DUtil.a(var4, var8 ? 0.95F : 0.5F));
      }
   }

   private int g() {
      return Math.max(4, this.f_e.f_b * this.f_d.c() / 2 + 1);
   }

   private boolean a(double var1, double var3) {
      int var5 = this.d();
      int[] var6 = this.f_d.b(this.e(), this.f());
      double var7 = this.g() + 4.0 * var5;
      return Math.abs(var1 * var5 - var6[0]) <= var7 && Math.abs(var3 * var5 - var6[1]) <= var7;
   }

   private int a(double var1, int var3) {
      double var4 = (var1 - var3) / this.f_B;
      return var4 < 0.0 ? -1 : (int)var4;
   }

   private int[][] a(int var1, int var2) {
      int var3 = this.f_e.f_b;
      int var4 = var3 - 1 - var1;
      int var5 = var3 - 1 - var2;
      if (this.f_f && this.f_g) {
         return new int[][]{{var1, var2}, {var4, var2}, {var1, var5}, {var4, var5}};
      } else if (this.f_f) {
         return new int[][]{{var1, var2}, {var4, var2}};
      } else {
         return this.f_g ? new int[][]{{var1, var2}, {var1, var5}} : new int[][]{{var1, var2}};
      }
   }

   private void b(double var1, double var3) {
      int var5 = this.a(var1, this.f_z);
      int var6 = this.a(var3, this.f_A);
      int var7 = this.f_e.f_b;
      if (var5 >= 0 && var6 >= 0 && var5 < var7 && var6 < var7) {
         boolean var8 = this.f_j == 1;
         boolean var9 = false;

         for (int[] var13 : this.a(var5, var6)) {
            if (this.f_e.a(var13[0], var13[1]) != var8) {
               this.f_G = null;
               this.f_e.a(var13[0], var13[1], var8);
               var9 = true;
            }
         }

         if (var9) {
            this.c();
         }
      }
   }

   private void a(double var1, double var3, boolean var5) {
      int var6 = this.d();
      int var7 = (int)Math.round(var1 * var6) - this.f_m;
      int var8 = (int)Math.round(var3 * var6) - this.f_n;
      int var9 = var7 - this.e() / 2;
      int var10 = var8 - this.f() / 2;
      this.f_o = !var5 && Math.abs(var9) <= 6 * var6;
      this.f_p = !var5 && Math.abs(var10) <= 6 * var6;
      if (this.f_o) {
         var9 = 0;
      }

      if (this.f_p) {
         var10 = 0;
      }

      int var11 = this.e() / 2;
      int var12 = this.f() / 2;
      this.f_d.a(Math.max(-var11, Math.min(var11 - 1, var9)), Math.max(-var12, Math.min(var12 - 1, var10)));
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (super.mouseClicked(var1, var2)) {
         return true;
      }

      if (this.f_k) {
         if (var1.button() == 3) {
            this.a(false);
            return true;
         }

         if (var1.button() == 1) {
            int var5 = this.d();
            int[] var6 = this.f_d.b(this.e(), this.f());
            if (this.a(var1.x(), var1.y())) {
               this.f_m = (int)Math.round(var1.x() * var5) - var6[0];
               this.f_n = (int)Math.round(var1.y() * var5) - var6[1];
            } else {
               this.f_m = 0;
               this.f_n = 0;
            }

            this.f_l = true;
            this.a(var1.x(), var1.y(), var1.hasShiftDown());
            return true;
         } else {
            return false;
         }
      } else {
         if (var1.button() == 3) {
            if (this.f_w.isMouseOver(var1.x(), var1.y())) {
               this.a(-1);
               return true;
            }

            if (this.f_x.isMouseOver(var1.x(), var1.y())) {
               this.b(-1);
               return true;
            }

            if (this.f_y.isMouseOver(var1.x(), var1.y())) {
               this.c(-1);
               return true;
            }
         }

         int var3 = this.a(var1.x(), this.f_z);
         int var4 = this.a(var1.y(), this.f_A);
         if (var3 >= 0 && var4 >= 0 && var3 < this.f_e.f_b && var4 < this.f_e.f_b && (var1.button() == 1 || var1.button() == 3)) {
            this.f_j = var1.button() == 1 && !this.f_h ? 1 : 0;
            this.b(var1.x(), var1.y());
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.f_k && this.f_l) {
         this.a(var1.x(), var1.y(), var1.hasShiftDown());
         return true;
      } else if (!this.f_k && this.f_j >= 0) {
         this.b(var1.x(), var1.y());
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.f_j = -1;
      this.f_l = false;
      return super.mouseReleased(var1);
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.f_k) {
         if (var1.isEscape() || var1.isConfirmation()) {
            this.a(false);
            return true;
         }

         if (var1.key() == 21) {
            this.f_d.a(0, 0);
            return true;
         }

         int var2 = var1.hasShiftDown() ? 10 : 1;
         int var3 = var1.isLeft() ? -var2 : (var1.isRight() ? var2 : 0);
         int var4 = var1.isUp() ? -var2 : (var1.isDown() ? var2 : 0);
         if (var3 != 0 || var4 != 0) {
            int var5 = this.e() / 2;
            int var6 = this.f() / 2;
            this.f_d.a(Math.max(-var5, Math.min(var5 - 1, this.f_d.d() + var3)), Math.max(-var6, Math.min(var6 - 1, this.f_d.e() + var4)));
            return true;
         }
      }

      return super.keyPressed(var1);
   }

   public void onClose() {
      this.c();
      com.duelsenjoyer.client.ConfigManager.b();
      this.minecraft.gui.setScreen(this.f_c);
   }

   public boolean isPauseScreen() {
      return false;
   }
}
