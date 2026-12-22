package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import com.mojang.blaze3d.platform.Window;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;

public abstract class BaseGuiScreen extends Screen {
   protected final Screen f_a;
   protected float f_b = 2.0F;
   private static float f_p = 2.5F;
   protected float f_c = 1.0F;
   protected int f_d = 480;
   protected int f_e = 270;
   private int f_q = 2;
   private int f_r = -1;
   private Style f_s = Style.EMPTY;
   private Style f_t = Style.EMPTY;
   private Style f_u = Style.EMPTY;
   private final Map<String, Component> f_v = new HashMap<>();
   private final Map<String, Component> f_w = new HashMap<>();
   private final Map<String, Component> f_x = new HashMap<>();
   private final List<BaseGuiScreen.I_b> f_y = new ArrayList<>();
   private int f_z;
   private BaseGuiScreen.I_a f_A;
   protected double f_f;
   protected double f_g;
   private boolean f_B;
   private double f_C = -10000.0;
   private double f_D = -10000.0;
   protected float f_h = 0.016F;
   protected long f_i;
   private long f_E;
   private final Map<String, float[]> f_F = new HashMap<>();
   protected BaseGuiScreen.I_d f_j;
   private String f_G;
   private String f_H = "";
   private boolean f_I;
   private long f_J;
   private float f_K = 0.0F / 0.0F;
   private float f_L = 0.0F / 0.0F;
   private double f_M = 0.0 / 0.0;
   private double f_N = 0.0 / 0.0;
   protected static final int f_k = -42406;
   protected static final int f_l = -11870592;
   private boolean f_O;
   private float f_P;
   private float f_Q;
   private float f_R;
   private float f_S;
   protected static final int f_m = 0;
   protected static final int f_n = 1;
   protected static final int f_o = 2;
   private boolean f_T;

   protected BaseGuiScreen(String var1, Screen var2) {
      super(Component.literal(var1));
      this.f_a = var2;
   }

   protected abstract int b();

   protected abstract int c();

   protected abstract void a(GuiGraphicsExtractor var1, double var2, double var4, float var6);

   private void l() {
      Window var1 = this.minecraft.getWindow();
      this.f_q = Math.max(1, var1.getGuiScale());
      int var2 = Math.max(1, var1.getWidth());
      int var3 = Math.max(1, var1.getHeight());
      float var4 = Math.min(var2 * 0.94F / this.b(), var3 * 0.94F / this.c());
      float[] var5 = ClickGuiScreen.f_c;
      int var6 = 0;

      for (int var7 = 0; var7 < var5.length; var7++) {
         if (var5[var7] <= var4 + 0.001F) {
            var6 = var7;
         }
      }

      while (var6 > 0 && var5[var6] > f_p) {
         var6--;
      }

      this.f_b = var5[var6];
      this.f_c = this.f_b / this.f_q;
      this.f_d = (int)Math.ceil(var2 / this.f_b);
      this.f_e = (int)Math.ceil(var3 / this.f_b);
      if (var6 != this.f_r) {
         this.f_r = var6;
         String var8 = ClickGuiScreen.a(var5[var6]);
         this.f_s = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "ui" + var8)));
         this.f_t = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "bold" + var8)));
         this.f_u = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "title" + var8)));
         this.f_v.clear();
         this.f_w.clear();
         this.f_x.clear();
      }
   }

   protected double a(double var1) {
      return var1 / this.f_c;
   }

   protected double b(double var1) {
      return var1 / this.f_c;
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long var5 = System.nanoTime();
      this.f_h = this.f_E == 0L ? 0.016F : Math.max(0.0F, Math.min(0.1F, (float)(var5 - this.f_E) / 1.0E9F));
      this.f_E = var5;
      this.f_i = System.currentTimeMillis();
      com.duelsenjoyer.client.util.EntityUtil.a(this, true);
      this.l();
      this.f_z = 0;
      this.f_O = false;
      this.f_G = null;
      this.f_f = this.a(var2);
      this.f_g = this.b(var3);
      if (this.f_A != null) {
         boolean var7 = com.duelsenjoyer.client.util.EntityUtil.b(1);
         if (this.f_T && !var7) {
            this.f_A = null;
            this.f_B = false;
            this.k();
         } else {
            this.f_A.to(this.f_f, this.f_g);
         }

         this.f_T = var7 && this.f_A != null;
      } else {
         this.f_T = false;
      }

      Matrix3x2fStack var8 = var1.pose();
      var8.pushMatrix();
      var8.scale(this.f_c, this.f_c);
      this.a(var1, this.f_f, this.f_g, var4);
      this.b(var1);
      if (this.f_G != null && this.f_A == null) {
         this.a(var1, this.f_G);
      }

      var8.popMatrix();
      this.m();
   }

   private void m() {
      BaseGuiScreen.I_b var1 = this.a(this.f_f, this.f_g);
      if (var1 != null && var1.f_e != null && var1.f_f == null) {
         boolean var2 = this.f_f != this.f_M || this.f_g != this.f_N;
         this.f_M = this.f_f;
         this.f_N = this.f_g;
         if (var1.f_a != this.f_K || var1.f_b != this.f_L) {
            if (var2) {
               ClickGuiScreen.a("hover");
            }

            this.f_K = var1.f_a;
            this.f_L = var1.f_b;
         }
      } else {
         this.f_K = 0.0F / 0.0F;
      }
   }

   private BaseGuiScreen.I_b a(double var1, double var3) {
      for (int var5 = this.f_z - 1; var5 >= 0; var5--) {
         BaseGuiScreen.I_b var6 = this.f_y.get(var5);
         if (var1 >= var6.f_a && var1 < var6.f_c && var3 >= var6.f_b && var3 < var6.f_d) {
            return var6;
         }
      }

      return null;
   }

   private static Component a(Map<String, Component> var0, String var1, Style var2) {
      Component var3 = var0.get(var1);
      if (var3 == null) {
         if (var0.size() > 2000) {
            var0.clear();
         }

         var3 = Component.literal(var1).setStyle(var2);
         var0.put(var1, var3);
      }

      return var3;
   }

   protected void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5) {
      this.a(var1, a(this.f_w, var2, this.f_s), var3, var4, var5);
   }

   protected void b(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5) {
      this.a(var1, a(this.f_x, var2, this.f_t), var3, var4, var5);
   }

   protected void c(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5) {
      this.a(var1, a(this.f_v, var2, this.f_u), var3, var4, var5);
   }

   protected int a(String var1) {
      return this.font.width(a(this.f_v, var1, this.f_u));
   }

   protected int b(String var1) {
      return this.font.width(a(this.f_w, var1, this.f_s));
   }

   protected int c(String var1) {
      return this.font.width(a(this.f_x, var1, this.f_t));
   }

   protected String a(String var1, float var2) {
      if (this.b(var1) <= var2) {
         return var1;
      }

      String var3 = var1;

      while (var3.length() > 1 && this.b(var3 + "…") > var2) {
         var3 = e(var3);
      }

      return var3.stripTrailing() + "…";
   }

   private static String e(String var0) {
      int var1 = var0.length() - 1;
      if (var1 > 0 && Character.isLowSurrogate(var0.charAt(var1)) && Character.isHighSurrogate(var0.charAt(var1 - 1))) {
         var1--;
      }

      return var0.substring(0, var1);
   }

   protected String b(String var1, float var2) {
      if (this.c(var1) <= var2) {
         return var1;
      }

      String var3 = var1;

      while (var3.length() > 1 && this.c(var3 + "…") > var2) {
         var3 = e(var3);
      }

      return var3.stripTrailing() + "…";
   }

   protected List<String> a(String var1, float var2, int var3) {
      ArrayList var4 = new ArrayList();
      StringBuilder var5 = new StringBuilder();
      String[] var6 = var1.split(" ");

      for (int var7 = 0; var7 < var6.length; var7++) {
         String var8 = var5.length() == 0 ? var6[var7] : var5 + " " + var6[var7];
         if (!(this.b(var8) <= var2) && var5.length() != 0) {
            if (var4.size() == var3 - 1) {
               StringBuilder var9 = new StringBuilder(var5);

               for (int var10 = var7; var10 < var6.length; var10++) {
                  var9.append(' ').append(var6[var10]);
               }

               var4.add(this.a(var9.toString(), var2));
               return var4;
            }

            var4.add(var5.toString());
            var5.setLength(0);
            var5.append(var6[var7]);
         } else {
            var5.setLength(0);
            var5.append(var8);
         }
      }

      if (var5.length() > 0) {
         var4.add(this.a(var5.toString(), var2));
      }

      return var4;
   }

   private void a(GuiGraphicsExtractor var1, Component var2, float var3, float var4, int var5) {
      if (var5 >>> 24 != 0) {
         Matrix3x2fStack var6 = var1.pose();
         float var7 = var6.m00();
         float var8 = var6.m11();
         if (var6.m01() == 0.0F && var6.m10() == 0.0F && var7 > 0.0F && var8 > 0.0F) {
            float var9 = this.f_q;
            float var10 = (var7 * var3 + var6.m20()) * var9;
            float var11 = (var8 * var4 + var6.m21()) * var9;
            var3 += (Math.round(var10) - var10) / (var7 * var9);
            var4 += (Math.round(var11) - var11) / (var8 * var9);
         }

         var6.pushMatrix();
         var6.translate(var3, var4);
         var1.text(this.font, var2, 0, 0, var5, false);
         var6.popMatrix();
      }
   }

   protected static int e() {
      return com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
   }

   protected static int f() {
      return com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
   }

   protected static int g() {
      return com.duelsenjoyer.client.theme.ThemeManager.f_i | 0xFF000000;
   }

   protected static int h() {
      return Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_j | 0xFF000000, com.duelsenjoyer.client.theme.ThemeManager.f_k | 0xFF000000, 0.55F);
   }

   protected static int i() {
      return Render2DUtil.a(e(), -1, 0.4F);
   }

   protected static int j() {
      return Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.f_d | 0xFF000000, e(), 0.06F), 0.965F);
   }

   protected float a(String var1, boolean var2) {
      return this.a(var1, var2 ? 1.0F : 0.0F, 14.0F);
   }

   protected float a(String var1, float var2, float var3) {
      float[] var4 = this.f_F.get(var1);
      if (var4 == null) {
         if (this.f_F.size() > 12000) {
            this.f_F.clear();
         }

         var4 = new float[]{var2 == 1.0F ? 0.0F : var2};
         this.f_F.put(var1, var4);
      }

      var4[0] += (var2 - var4[0]) * (1.0F - (float)Math.exp(-this.f_h * var3));
      if (Math.abs(var2 - var4[0]) < 5.0E-4F) {
         var4[0] = var2;
      }

      return var4[0];
   }

   protected void c(String var1, float var2) {
      this.f_F.computeIfAbsent(var1, var0 -> new float[1])[0] = var2;
   }

   protected boolean a(float var1, float var2, float var3, float var4) {
      return !this.f_O || !(this.f_f < this.f_P) && !(this.f_f >= this.f_R) && !(this.f_g < this.f_Q) && !(this.f_g >= this.f_S)
         ? this.f_f >= var1 && this.f_f < var3 && this.f_g >= var2 && this.f_g < var4
         : false;
   }

   protected void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      var1.enableScissor((int)Math.floor(var2), (int)Math.floor(var3), (int)Math.ceil(var4), (int)Math.ceil(var5));
      this.f_O = true;
      this.f_P = var2;
      this.f_Q = var3;
      this.f_R = var4;
      this.f_S = var5;
   }

   protected void a(GuiGraphicsExtractor var1) {
      var1.disableScissor();
      this.f_O = false;
   }

   protected boolean b(float var1, float var2, float var3, float var4) {
      return this.f_B && this.f_C >= var1 && this.f_C < var3 && this.f_D >= var2 && this.f_D < var4;
   }

   private static String b(String var0, float var1, float var2) {
      return var0 + Math.round(var1 * 2.0F) + ":" + Math.round(var2 * 2.0F);
   }

   protected void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, int var6) {
      ClickGuiScreen.a(var1, var2, var3, var4, var5, this.f_b, var6);
   }

   protected void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.a(var1, var2, var3, var4, var5, 0.0F);
   }

   protected void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = com.duelsenjoyer.client.theme.ThemeManager.b(14.0F);
      float var8 = com.duelsenjoyer.client.theme.ThemeManager.e();
      Render2DUtil.a(var1, var2, var3, var4, var5, 16.0F, 0.5F);
      if (var8 > 0.0F) {
         float var9 = 0.75F + 0.25F * (float)Math.sin(this.f_i / 1900.0);
         int var10 = com.duelsenjoyer.client.theme.ThemeManager.a(e(), f(), 0.35F);
         Render2DUtil.a(var1, var2 - 3.0F, var3 - 3.0F, var4 + 3.0F, var5 + 3.0F, var7 + 3.0F, 1.5F, Render2DUtil.a(var10, 0.05F * var8 * var9));
         Render2DUtil.a(var1, var2 - 1.5F, var3 - 1.5F, var4 + 1.5F, var5 + 1.5F, var7 + 1.5F, 1.5F, Render2DUtil.a(var10, 0.1F * var8 * var9));
      }

      Render2DUtil.a(var1, var2, var3, var4, var5, var7, j());
      if (var8 > 0.0F) {
         float var12 = var5 - var3;
         float var15 = var4 - var2;
         float var11 = 1.0F / Math.max(0.25F, this.f_b);
         GuiWidgetHelper.a(
            var1,
            var2,
            var3,
            var4,
            var5,
            var7,
            var2 + var15 * 0.32F,
            var3 + var12 * 0.05F,
            Math.min(var15, var12) * 0.55F,
            Render2DUtil.a(e(), Math.min(1.0F, 0.07F * var8)),
            var11
         );
         GuiWidgetHelper.a(
            var1,
            var2,
            var3,
            var4,
            var5,
            var7,
            var4 - var15 * 0.12F,
            var5 - var12 * 0.1F,
            Math.min(var15, var12) * 0.5F,
            Render2DUtil.a(f(), Math.min(1.0F, 0.05F * var8)),
            var11
         );
      }

      if (var6 > 0.0F) {
         int var13 = Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_e | 0xFF000000, 0.55F);
         var1.enableScissor((int)Math.floor(var2), (int)Math.floor(var3), Math.round(var2 + var6), (int)Math.ceil(var5));
         Render2DUtil.a(var1, var2, var3, var2 + var6 + var7 * 2.0F, var5, var7, var13);
         var1.disableScissor();
         Render2DUtil.a(var1, var2 + var6, var3 + 1.0F, var2 + var6 + 0.6F, var5 - 1.0F, Render2DUtil.a(-1, 0.09F), Render2DUtil.a(-1, 0.02F));
      }

      Render2DUtil.a(var1, var2, var3, var4, var5, var7, 0.6F, Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, e(), 0.3F), 0.16F));
      float var14 = (var2 + var4) / 2.0F;
      int var16 = Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, e(), 0.25F), 0.3F);
      Render2DUtil.b(var1, var2 + 18.0F, var3, var14, var3 + 0.6F, 0, var16);
      Render2DUtil.b(var1, var14, var3, var4 - 18.0F, var3 + 0.6F, var16, 0);
      if (var4 - var2 >= 240.0F && var5 - var3 >= 160.0F) {
         ClickGuiThemeHelper.a((float)this.f_f, (float)this.f_g);
         ClickGuiThemeHelper.a(var1, var2, var3, var4, var5, var7, 44.0F, 1.0F / this.f_b, this.f_i, 1.0F);
      }
   }

   protected void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5) {
      Render2DUtil.b(var1, var3 + var5 / 2.0F, var4 + var5 / 2.0F, var5 * 0.9F, Render2DUtil.a(e(), 0.22F * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e())));
      Render2DUtil.a(
         var1,
         var3,
         var4,
         var3 + var5,
         var4 + var5,
         com.duelsenjoyer.client.theme.ThemeManager.b(var5 * 0.3F),
         Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(e(), -1, 0.06F), 0.92F)
      );
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var5, com.duelsenjoyer.client.theme.ThemeManager.b(var5 * 0.3F), 0.6F, Render2DUtil.a(-1, 0.18F));
      float var6 = var5 * 0.6F;
      this.a(var1, var2, var3 + (var5 - var6) / 2.0F, var4 + (var5 - var6) / 2.0F, var6, -1);
   }

   protected void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6) {
      int var7 = Render2DUtil.a(e(), -1, 0.35F);
      Render2DUtil.b(var1, var3 + var5 / 2.0F, var4 + var5 / 2.0F, var5, Render2DUtil.a(e(), 0.28F * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e())));
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var5, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(e(), f(), 0.3F), 0.24F));
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var5, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), 0.6F, Render2DUtil.a(var7, 0.42F));
      float var8 = var5 * 0.5F * (1.0F + 0.22F * var6);
      this.a(var1, var2, var3 + (var5 - var8) / 2.0F, var4 + (var5 - var8) / 2.0F, var8, var7);
   }

   protected void a(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      Render2DUtil.b(var1, var2, var4, var3, var4 + 0.6F, Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, e(), 0.3F), 0.1F), 0);
   }

   protected void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, Runnable var5) {
      boolean var6 = this.a(var2, var3, var2 + var4, var3 + var4);
      float var7 = this.a(b("close", var2, var3), var6);
      Render2DUtil.a(var1, var2, var3, var2 + var4, var3 + var4, com.duelsenjoyer.client.theme.ThemeManager.b(6.0F), Render2DUtil.a(Render2DUtil.a(-1, -42406, var7 * 0.6F), 0.05F + 0.12F * var7));
      float var8 = var4 * 0.5F;
      this.a(var1, "close", var2 + (var4 - var8) / 2.0F, var3 + (var4 - var8) / 2.0F, var8, Render2DUtil.a(h(), g(), var7));
      this.a(var2, var3, var2 + var4, var3 + var4, var5, null, null);
   }

   protected void a(GuiGraphicsExtractor var1, String var2, float var3, float var4) {
      Render2DUtil.a(var1, var3 + 2.5F, var4 + 4.5F, 2.5F, e());
      this.b(var1, com.duelsenjoyer.client.Lang.a(var2), var3 + 9.0F, var4, g());
   }

   protected void a(GuiGraphicsExtractor var1, String var2, int var3, float var4, float var5) {
      Render2DUtil.a(var1, var4 + 2.5F, var5 + 4.5F, 2.5F, e());
      this.b(var1, var2, var4 + 9.0F, var5, g());
      if (var3 >= 0) {
         String var6 = String.valueOf(var3);
         float var7 = var4 + 15.0F + this.c(var2);
         float var8 = Math.max(16.0F, this.b(var6) + 9.0F);
         Render2DUtil.a(var1, var7, var5 - 1.5F, var7 + var8, var5 + 10.5F, 6.0F, Render2DUtil.a(e(), 0.22F));
         this.a(var1, var6, var7 + (var8 - this.b(var6)) / 2.0F, var5 + 0.5F, i());
      }
   }

   protected void c(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      Render2DUtil.a(var1, var2, var3, var4, var5, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(-1, 0.035F));
      Render2DUtil.a(var1, var2, var3, var4, var5, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), 0.6F, Render2DUtil.a(-1, 0.07F));
   }

   protected void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = Math.max(1, Math.min(24, Math.round((var4 - var2) / var6)));
      int var8 = Math.max(1, Math.min(24, Math.round((var5 - var3) / var6)));
      float var9 = (var4 - var2) / var7;
      float var10 = (var5 - var3) / var8;
      Render2DUtil.a(var1, var2, var3, var4, var5, -14014413);

      for (int var11 = 0; var11 < var8; var11++) {
         for (int var12 = var11 & 1; var12 < var7; var12 += 2) {
            Render2DUtil.a(var1, var2 + var12 * var9, var3 + var11 * var10, var2 + (var12 + 1) * var9, var3 + (var11 + 1) * var10, -14672345);
         }
      }
   }

   protected boolean a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, String var6, boolean var7, Runnable var8) {
      boolean var9 = this.a(var2, var3, var2 + var4, var3 + var5);
      boolean var10 = var9 && this.b(var2, var3, var2 + var4, var3 + var5);
      String var11 = b("btn", var2, var3);
      float var12 = this.a(var11, var9);
      float var13 = this.a(var11 + "s", var7);
      float var14 = this.a(var11 + "p", var10 ? 1.0F : 0.0F, 30.0F);
      float var15 = 0.8F * var14;
      float var16 = var2 + var15;
      float var17 = var3 + var15 * 0.6F;
      float var18 = var2 + var4 - var15;
      float var19 = var3 + var5 - var15 * 0.6F;
      float var20 = com.duelsenjoyer.client.theme.ThemeManager.b(Math.min(var5 / 2.0F, 6.0F));
      int var21 = e();
      if (var13 > 0.01F) {
         Render2DUtil.b(var1, (var16 + var18) / 2.0F, (var17 + var19) / 2.0F, Math.max(var4, var5) * 0.6F, Render2DUtil.a(var21, 0.14F * var13 * (0.6F + 0.4F * var12)));
      }

      int var22 = Render2DUtil.a(-1, 0.06F + 0.07F * var12);
      int var23 = Render2DUtil.a(Render2DUtil.a(var21, -1, 0.08F * var12), 0.8F + 0.15F * var12);
      Render2DUtil.a(var1, var16, var17, var18, var19, var20, Render2DUtil.a(var22, var23, var13));
      Render2DUtil.a(
         var1,
         var16,
         var17,
         var18,
         var19,
         var20,
         0.5F,
         Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, var21, var12), -1, var13), 0.1F + 0.45F * var12 * (1.0F - var13) + 0.18F * var13)
      );
      String var24 = this.a(var6, var4 - 6.0F);
      int var25 = Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(g(), h(), 0.3F), g(), var12), -1, var13);
      this.a(var1, var24, var2 + (var4 - this.b(var24)) / 2.0F, var3 + (var5 - 8.0F) / 2.0F, var25);
      if (var8 != null) {
         this.a(var2, var3, var2 + var4, var3 + var5, var8, null, null);
      }

      return var9;
   }

   protected boolean a(
      GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, String var6, String var7, int var8, boolean var9, Runnable var10
   ) {
      boolean var11 = var9 && this.a(var2, var3, var2 + var4, var3 + var5);
      boolean var12 = var11 && this.b(var2, var3, var2 + var4, var3 + var5);
      String var13 = b("act", var2, var3);
      float var14 = this.a(var13, var11);
      float var15 = this.a(var13 + "p", var12 ? 1.0F : 0.0F, 30.0F);
      float var16 = 1.0F - 0.035F * var15;
      float var17 = var2 + var4 / 2.0F;
      float var18 = var3 + var5 / 2.0F - 0.6F * var14 * (1.0F - var15);
      float var19 = var4 / 2.0F * var16;
      float var20 = var5 / 2.0F * var16;
      float var21 = var17 - var19;
      float var22 = var18 - var20;
      float var23 = var17 + var19;
      float var24 = var18 + var20;
      float var25 = com.duelsenjoyer.client.theme.ThemeManager.b(Math.min(var5 / 2.0F, 7.0F));
      int var26 = var8 == 2 ? -42406 : e();
      float var27 = var9 ? 1.0F : 0.45F;
      if (var8 != 0) {
         if (var9) {
            Render2DUtil.b(
               var1,
               var17,
               var18 + 2.0F,
               Math.max(var4, var5) * 0.62F,
               Render2DUtil.a(var26, (0.12F + 0.2F * var14) * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e()))
            );
         }

         int var28 = Render2DUtil.a(Render2DUtil.a(var26, -1, 0.1F + 0.1F * var14), (0.85F + 0.12F * var14) * var27);
         Render2DUtil.a(var1, var21, var22, var23, var24, var25, var28);
         Render2DUtil.a(var1, var21, var22, var23, var24, var25, 0.6F, Render2DUtil.a(-1, (0.18F + 0.15F * var14) * var27));
      } else {
         Render2DUtil.a(var1, var21, var22, var23, var24, var25, Render2DUtil.a(Render2DUtil.a(-1, e(), 0.25F * var14), (0.06F + 0.07F * var14) * var27));
         Render2DUtil.a(var1, var21, var22, var23, var24, var25, 0.6F, Render2DUtil.a(Render2DUtil.a(-1, e(), var14), (0.1F + 0.45F * var14) * var27));
      }

      int var34 = var8 != 0 ? -1 : Render2DUtil.a(Render2DUtil.a(g(), h(), 0.2F), g(), var14);
      var34 = Render2DUtil.b(var34, var27);
      float var29 = Math.min(12.0F, var5 - 6.0F);
      float var30 = var7 != null && !var7.isEmpty() ? Math.min(this.b(var7), var4 - 10.0F - (var6 != null ? var29 + 5.0F : 0.0F)) : 0.0F;
      float var31 = var30 + (var6 != null ? var29 + (var30 > 0.0F ? 5.0F : 0.0F) : 0.0F);
      float var32 = var17 - var31 / 2.0F;
      if (var6 != null) {
         this.a(var1, var6, var32, var18 - var29 / 2.0F, var29, var34);
         var32 += var29 + 5.0F;
      }

      if (var30 > 0.0F) {
         String var33 = this.a(var7, var30 + 0.5F);
         this.a(var1, var33, var32, var18 - 4.0F, var34);
      }

      if (var9 && var10 != null) {
         this.a(var2, var3, var2 + var4, var3 + var5, var10, null, null);
      }

      return var11;
   }

   protected boolean a(GuiGraphicsExtractor var1, float var2, float var3, float var4, String var5, boolean var6, Runnable var7) {
      boolean var8 = this.a(var2, var3, var2 + var4, var3 + var4);
      String var9 = b("ib", var2, var3);
      float var10 = this.a(var9, var8);
      float var11 = this.a(var9 + "a", var6);
      float var12 = this.a(var9 + "p", var8 && this.b(var2, var3, var2 + var4, var3 + var4) ? 1.0F : 0.0F, 30.0F);
      float var13 = 0.8F * var12;
      float var14 = com.duelsenjoyer.client.theme.ThemeManager.b(Math.min(6.0F, var4 * 0.3F));
      if (var11 > 0.01F) {
         Render2DUtil.b(var1, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.9F, Render2DUtil.a(e(), 0.2F * var11));
      }

      Render2DUtil.a(
         var1,
         var2 + var13,
         var3 + var13,
         var2 + var4 - var13,
         var3 + var4 - var13,
         var14,
         Render2DUtil.a(Render2DUtil.a(-1, 0.05F + 0.09F * var10), Render2DUtil.a(e(), 0.85F), var11)
      );
      Render2DUtil.a(
         var1,
         var2 + var13,
         var3 + var13,
         var2 + var4 - var13,
         var3 + var4 - var13,
         var14,
         0.5F,
         Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, e(), var10), -1, var11), 0.08F + 0.35F * var10 + 0.15F * var11)
      );
      float var15 = var4 * 0.55F;
      this.a(var1, var5, var2 + (var4 - var15) / 2.0F, var3 + (var4 - var15) / 2.0F, var15, Render2DUtil.a(Render2DUtil.a(h(), g(), var10), -1, var11));
      if (var7 != null) {
         this.a(var2, var3, var2 + var4, var3 + var4, var7, null, null);
      }

      return var8;
   }

   protected void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, String[] var7, int var8, IntConsumer var9) {
      int var10 = var7.length;
      float var11 = com.duelsenjoyer.client.theme.ThemeManager.b(Math.min(var6 / 2.0F, 7.0F));
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var6, var11, Render2DUtil.a(-16777216, 0.22F));
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var6, var11, 0.5F, Render2DUtil.a(-1, 0.08F));
      float var12 = (var5 - 4.0F) / var10;
      float var13 = this.a("seg" + var2, Math.max(0, var8), 16.0F);
      float var14 = var3 + 2.0F + var12 * var13;
      Render2DUtil.b(var1, var14 + var12 / 2.0F, var4 + var6 / 2.0F, var12 * 0.6F, Render2DUtil.a(e(), 0.16F));
      Render2DUtil.a(var1, var14, var4 + 2.0F, var14 + var12, var4 + var6 - 2.0F, Math.max(1.0F, var11 - 2.0F), Render2DUtil.a(e(), 0.88F));

      for (int var15 = 0; var15 < var10; var15++) {
         float var16 = var3 + 2.0F + var12 * var15;
         boolean var17 = this.a(var16, var4, var16 + var12, var4 + var6);
         float var18 = Math.max(0.0F, 1.0F - Math.abs(var13 - var15));
         String var19 = this.a(var7[var15], var12 - 4.0F);
         int var20 = Render2DUtil.a(var17 ? g() : h(), -1, var18);
         this.a(var1, var19, var16 + (var12 - this.b(var19)) / 2.0F, var4 + (var6 - 8.0F) / 2.0F, var20);
         int var21 = var15;
         this.a(var16, var4, var16 + var12, var4 + var6, () -> var9.accept(var21), null, null);
      }
   }

   protected void a(
      GuiGraphicsExtractor var1,
      float var2,
      float var3,
      float var4,
      String var5,
      double var6,
      double var8,
      double var10,
      int var12,
      String var13,
      DoubleConsumer var14,
      double var15
   ) {
      boolean var17 = this.a(var2, var3, var2 + var4, var3 + 22.0F);
      boolean var18 = this.b(var2 - 3.0F, var3, var2 + var4 + 3.0F, var3 + 22.0F);
      String var19 = b("sl", var2, var3);
      float var20 = this.a(var19, var17 || var18);
      float var21 = this.a(var19 + "d", var18);
      this.a(var1, com.duelsenjoyer.client.Lang.a(var5), var2, var3 + 1.0F, Render2DUtil.a(Render2DUtil.a(g(), h(), 0.25F), g(), var20));
      String var22 = String.format(Locale.ROOT, "%." + var12 + "f", var6) + var13;
      this.a(var1, var22, var2 + var4 - this.b(var22), var3 + 1.0F, i());
      float var23 = var3 + 14.0F;
      float var24 = (float)Math.max(0.0, Math.min(1.0, (var6 - var8) / (var10 - var8)));
      Render2DUtil.a(var1, var2, var23, var2 + var4, var23 + 3.0F, 1.5F, Render2DUtil.a(-1, 0.1F + 0.04F * var20));
      float var25 = (float)Math.max(0.0, Math.min(1.0, (var15 - var8) / (var10 - var8)));
      Render2DUtil.a(var1, var2 + var4 * var25 - 0.5F, var23 - 1.0F, var2 + var4 * var25 + 0.5F, var23 + 4.0F, Render2DUtil.a(-1, 0.25F));
      Render2DUtil.b(var1, var2, var23, var2 + Math.max(1.5F, var4 * var24), var23 + 3.0F, f(), e());
      float var26 = var2 + var4 * var24;
      Render2DUtil.b(var1, var26, var23 + 1.5F, 5.0F + 3.0F * var20 + 3.0F * var21, Render2DUtil.a(e(), 0.35F + 0.2F * var21));
      Render2DUtil.a(var1, var26, var23 + 1.5F, 3.0F + 0.6F * var20 + 0.6F * var21, -1);
      if (var21 > 0.01F) {
         Render2DUtil.b(var1, var26, var23 + 1.5F, 5.0F + 1.0F * var21, 0.8F, Render2DUtil.a(e(), 0.6F * var21));
      }

      double var27 = Math.pow(10.0, -var12);
      BaseGuiScreen.I_a var29 = (var9, var11) -> {
         double var13x = Math.max(0.0, Math.min(1.0, (var9 - var2) / var4));
         double var15x = var8 + (var10 - var8) * var13x;
         var14.accept(Math.round(var15x / var27) * var27);
      };
      this.a(var2 - 3.0F, var3, var2 + var4 + 3.0F, var3 + 22.0F, null, var29, () -> var14.accept(var15));
   }

   protected void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, String var5, boolean var6, Runnable var7) {
      boolean var8 = this.a(var2, var3, var2 + var4, var3 + 14.0F);
      String var9 = b("tg", var2, var3);
      float var10 = this.a(var9, var8);
      float var11 = this.a(var9 + "o", var6 ? 1.0F : 0.0F, 16.0F);
      this.a(var1, com.duelsenjoyer.client.Lang.a(var5), var2, var3 + 3.0F, Render2DUtil.a(Render2DUtil.a(g(), h(), 0.25F), g(), var10));
      float var12 = 20.0F;
      float var13 = 10.0F;
      float var14 = var2 + var4 - var12;
      float var15 = var3 + 2.0F;
      if (var11 > 0.01F) {
         Render2DUtil.b(var1, var14 + var12 / 2.0F, var15 + var13 / 2.0F, 14.0F, Render2DUtil.a(e(), 0.16F * var11));
      }

      Render2DUtil.a(var1, var14, var15, var14 + var12, var15 + var13, var13 / 2.0F, Render2DUtil.a(Render2DUtil.a(-1, 0.12F + 0.06F * var10), Render2DUtil.a(e(), 0.9F), var11));
      float var16 = var14 + var13 / 2.0F + (var12 - var13) * var11;
      Render2DUtil.a(var1, var16, var15 + var13 / 2.0F, 3.6F + 0.3F * var10, -1);
      this.a(var2, var3, var2 + var4, var3 + 14.0F, var7, null, null);
   }

   protected void a(GuiGraphicsExtractor var1, BaseGuiScreen.I_c var2, float var3, float var4, float var5, float var6) {
      float var7 = var5 - var4;
      if (!(var2.f_c <= 0.5F) && !(var6 <= var7)) {
         float var8 = Math.max(14.0F, var7 * var7 / var6);
         float var9 = var4 + (var7 - var8) * (var2.f_b / var2.f_c);
         boolean var10 = this.a(var3 - 3.0F, var4, var3 + 5.0F, var5);
         boolean var11 = this.b(var3 - 3.0F, var4, var3 + 5.0F, var5);
         float var12 = this.a(b("sb", var3, var4), var10 || var11);
         Render2DUtil.a(var1, var3, var4, var3 + 2.0F, var5, 1.0F, Render2DUtil.a(-1, 0.04F + 0.04F * var12));
         Render2DUtil.a(var1, var3 - 0.5F * var12, var9, var3 + 2.0F + 0.5F * var12, var9 + var8, 1.25F, Render2DUtil.a(e(), 0.55F + 0.35F * var12));
         float var13 = var8;
         this.a(var3 - 3.0F, var4, var3 + 5.0F, var5, null, (var4x, var6x) -> {
            float var8x = (float)((var6x - var4 - var13 / 2.0F) / Math.max(1.0F, var7 - var13));
            var2.f_a = Math.max(0.0F, Math.min(1.0F, var8x)) * var2.f_c;
            var2.f_b = var2.f_a;
         }, null);
      }
   }

   protected void d(String var1) {
      this.f_G = var1;
   }

   private void a(GuiGraphicsExtractor var1, String var2) {
      float var3 = Math.min(260.0F, this.b(var2) + 12.0F);
      String var4 = this.a(var2, var3 - 12.0F);
      float var5 = (float)this.f_f + 10.0F;
      float var6 = (float)this.f_g + 12.0F;
      if (var5 + var3 > this.f_d - 4.0F) {
         var5 = (float)this.f_f - var3 - 6.0F;
      }

      if (var6 + 16.0F > this.f_e - 4.0F) {
         var6 = (float)this.f_g - 20.0F;
      }

      Render2DUtil.a(var1, var5, var6, var5 + var3, var6 + 16.0F, 6.0F, 0.4F);
      Render2DUtil.a(var1, var5, var6, var5 + var3, var6 + 16.0F, com.duelsenjoyer.client.theme.ThemeManager.b(6.0F), Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_e | 0xFF000000, 0.97F));
      Render2DUtil.a(var1, var5, var6, var5 + var3, var6 + 16.0F, com.duelsenjoyer.client.theme.ThemeManager.b(6.0F), 0.6F, Render2DUtil.a(e(), 0.45F));
      this.a(var1, var4, var5 + 6.0F, var6 + 4.0F, g());
   }

   protected void b(String var1, boolean var2) {
      this.f_H = var1 == null ? "" : var1;
      this.f_I = var2;
      this.f_J = System.currentTimeMillis();
      if (var2) {
         ClickGuiScreen.a("off");
      }
   }

   protected float d() {
      return this.f_e - 22.0F;
   }

   private void b(GuiGraphicsExtractor var1) {
      if (!this.f_H.isEmpty()) {
         long var2 = this.f_i - this.f_J;
         if (var2 <= 4400L) {
            float var4 = Render2DUtil.c(Math.min(1.0F, (float)var2 / 260.0F));
            float var5 = var2 > 3900L ? 1.0F - (float)(var2 - 3900L) / 500.0F : 1.0F;
            float var6 = Math.max(0.0F, Math.min(1.0F, Math.min((float)var2 / 160.0F, var5)));
            int var7 = this.f_I ? -42406 : e();
            String var8 = this.a(this.f_H, Math.min(420.0F, this.f_d - 60.0F));
            float var9 = this.b(var8) + 30.0F;
            float var10 = 20.0F;
            float var11 = this.f_d / 2.0F;
            float var12 = this.d() + (1.0F - var4) * 10.0F;
            float var13 = var11 - var9 / 2.0F;
            float var14 = var12 - var10 / 2.0F;
            Render2DUtil.a(var1, var13, var14, var13 + var9, var14 + var10, 8.0F, 0.45F * var6);
            Render2DUtil.a(var1, var13, var14, var13 + var9, var14 + var10, var10 / 2.0F, Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_e | 0xFF000000, 0.96F * var6));
            Render2DUtil.a(var1, var13, var14, var13 + var9, var14 + var10, var10 / 2.0F, 0.6F, Render2DUtil.a(var7, 0.55F * var6));
            Render2DUtil.b(var1, var13 + 11.0F, var12, 9.0F, Render2DUtil.a(var7, 0.45F * var6));
            Render2DUtil.a(var1, var13 + 11.0F, var12, 2.6F, Render2DUtil.a(Render2DUtil.a(var7, -1, 0.15F), var6));
            this.a(var1, var8, var13 + 19.0F, var12 - 4.0F, Render2DUtil.a(g(), var6));
         }
      }
   }

   protected void a(BaseGuiScreen.I_d var1) {
      if (this.f_j != var1) {
         BaseGuiScreen.I_d var2 = this.f_j;
         this.f_j = var1;
         if (var2 != null) {
            var2.f_h = false;
            if (var2.f_g != null) {
               var2.f_g.run();
            }
         }

         if (var1 != null) {
            var1.f_i = System.currentTimeMillis();
         }
      }
   }

   protected BaseGuiScreen.I_d a_() {
      return null;
   }

   protected void a(GuiGraphicsExtractor var1, BaseGuiScreen.I_d var2, float var3, float var4, float var5, float var6, String var7, String var8) {
      boolean var9 = this.f_j == var2;
      boolean var10 = this.a(var3, var4, var3 + var5, var4 + var6);
      String var11 = "tf" + System.identityHashCode(var2);
      float var12 = this.a(var11, var9);
      float var13 = this.a(var11 + "h", var10);
      float var14 = com.duelsenjoyer.client.theme.ThemeManager.b(Math.min(var6 / 2.0F, 7.0F));
      int var15 = e();
      if (var12 > 0.01F) {
         Render2DUtil.b(
            var1,
            var3 + var5 / 2.0F,
            var4 + var6 / 2.0F,
            Math.max(var5 * 0.55F, var6),
            Render2DUtil.a(var15, 0.08F * var12 * Math.max(0.4F, com.duelsenjoyer.client.theme.ThemeManager.e()))
         );
         Render2DUtil.a(var1, var3 - 2.5F, var4 - 2.5F, var3 + var5 + 2.5F, var4 + var6 + 2.5F, var14 + 2.5F, 1.2F, Render2DUtil.a(var15, 0.16F * var12));
      }

      int var16 = Render2DUtil.a(Render2DUtil.a(-16777216, Render2DUtil.a(-1, var15, 0.25F), 0.1F * var12 + 0.05F * var13), 0.26F + 0.1F * var12);
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var6, var14, var16);
      Render2DUtil.a(
         var1,
         var3,
         var4,
         var3 + var5,
         var4 + var6,
         var14,
         0.6F + 0.3F * var12,
         Render2DUtil.a(Render2DUtil.a(-1, var15, Math.max(var12, var13 * 0.6F)), 0.1F + 0.1F * var13 + 0.65F * var12)
      );
      float var17 = var3 + 7.0F;
      if (var8 != null) {
         float var18 = Math.min(11.0F, var6 - 8.0F);
         this.a(var1, var8, var3 + 6.0F, var4 + (var6 - var18) / 2.0F, var18, Render2DUtil.a(Render2DUtil.a(h(), g(), var13 * 0.5F), i(), var12));
         var17 = var3 + 9.0F + var18;
      }

      boolean var27 = !var2.b();
      float var19 = var27 ? 14.0F : 0.0F;
      float var20 = var3 + var5 - 6.0F - var19 - var17;
      float var21 = var4 + (var6 - 8.0F) / 2.0F;
      if (!var27) {
         String var22 = this.a(var7 == null ? "" : var7, var20 - 3.0F);
         this.a(var1, var22, var17 + 2.5F * var12, var21, Render2DUtil.a(h(), 1.0F - 0.55F * var12));
      } else {
         String var28 = var2.f_d ? "•".repeat(var2.f_a.length()) : var2.a();
         if (this.b(var28) > var20 - 2.0F) {
            int var23 = 0;

            while (var23 < var28.length() - 1 && this.b("…" + var28.substring(var23)) > var20 - 2.0F) {
               var23++;
            }

            var28 = "…" + var28.substring(var23);
         }

         if (var9 && var2.f_h) {
            Render2DUtil.a(var1, var17 - 1.0F, var21 - 1.5F, var17 + this.b(var28) + 1.0F, var21 + 9.0F, 2.0F, Render2DUtil.a(var15, 0.45F));
         }

         this.a(var1, var28, var17, var21, g());
         var17 += this.b(var28);
      }

      if (var12 > 0.01F) {
         long var29 = this.f_i - var2.f_i;
         float var24 = var29 < 500L ? 1.0F : 0.5F + 0.5F * (float)Math.cos((var29 - 500L) / 530.0 * 3.141592653589793);
         float var25 = var12 * Math.max(0.0F, Math.min(1.0F, var24 * 1.4F - 0.2F));
         float var26 = var27 ? var17 + 1.0F : var17 + 2.5F * var12;
         Render2DUtil.a(var1, var26, var21 - 1.0F, var26 + 0.9F, var21 + 9.0F, 0.45F, Render2DUtil.a(i(), var25));
      }

      this.a(var3, var4, var3 + var5, var4 + var6, () -> {
         if (this.f_j == var2) {
            var2.f_h = false;
            var2.f_i = System.currentTimeMillis();
         }

         this.a(var2);
      }, null, null).f_h = var2;
      if (var27) {
         float var30 = var3 + var5 - 6.0F - 11.0F;
         float var31 = var4 + (var6 - 11.0F) / 2.0F;
         boolean var32 = this.a(var30 - 1.0F, var31 - 1.0F, var30 + 12.0F, var31 + 12.0F);
         float var33 = this.a(var11 + "x", var32);
         if (var9 || var10 || var33 > 0.01F) {
            Render2DUtil.a(var1, var30, var31, var30 + 11.0F, var31 + 11.0F, 5.5F, Render2DUtil.a(-1, 0.06F + 0.12F * var33));
            this.a(var1, "close", var30 + 2.5F, var31 + 2.5F, 6.0F, Render2DUtil.a(h(), g(), var33));
            this.a(var30 - 1.0F, var31 - 1.0F, var30 + 12.0F, var31 + 12.0F, () -> {
               var2.f_a.setLength(0);
               var2.f_h = false;
               this.a(var2);
               var2.c();
            }, null, null).f_h = var2;
         }
      }
   }

   protected void b(GuiGraphicsExtractor var1, String var2, float var3, float var4) {
      this.a(var1, var2, var3 + 1.0F, var4, h());
   }

   private boolean a(KeyEvent var1) {
      BaseGuiScreen.I_d var2 = this.f_j;
      int var3 = var1.key();
      if (var1.isEscape()) {
         this.a((BaseGuiScreen.I_d)null);
         return true;
      }

      if (var1.isConfirmation()) {
         Runnable var11 = var2.f_f;
         this.a((BaseGuiScreen.I_d)null);
         if (var11 != null) {
            var11.run();
         }

         return true;
      } else {
         if (var1.isCycleFocus()) {
            this.a((BaseGuiScreen.I_d)null);
            return true;
         }

         if (var1.isSelectAll()) {
            var2.f_h = var2.f_a.length() > 0;
            var2.f_i = System.currentTimeMillis();
            return true;
         }

         if (!var1.isCopy() && !var1.isCut()) {
            if (var1.isPaste()) {
               String var9 = null;

               try {
                  var9 = this.minecraft.keyboardHandler.getClipboard();
               } catch (Throwable var6) {
               }

               if (var9 != null) {
                  var9 = var9.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ');
                  if (var2.b(var9)) {
                     var2.c();
                  }
               }

               return true;
            } else {
               if (var3 != 42 && var3 != 76) {
                  return true;
               }

               if (var2.f_a.length() > 0) {
                  if (var2.f_h) {
                     var2.f_a.setLength(0);
                  } else if (!var1.hasControlDownWithQuirk()) {
                     int var8 = var2.f_a.codePointBefore(var2.f_a.length());
                     var2.f_a.setLength(var2.f_a.length() - Character.charCount(var8));
                  } else {
                     int var4 = var2.f_a.length();

                     while (var4 > 0 && var2.f_a.charAt(var4 - 1) == ' ') {
                        var4--;
                     }

                     while (var4 > 0 && var2.f_a.charAt(var4 - 1) != ' ') {
                        var4--;
                     }

                     var2.f_a.setLength(var4);
                  }

                  var2.f_h = false;
                  var2.c();
               }

               return true;
            }
         } else {
            if (!var2.f_d && var2.f_a.length() > 0) {
               try {
                  this.minecraft.keyboardHandler.setClipboard(var2.a());
               } catch (Throwable var7) {
               }
            }

            if (var1.isCut() && !var2.f_d) {
               var2.f_a.setLength(0);
               var2.f_h = false;
               var2.c();
            }

            return true;
         }
      }
   }

   public boolean charTyped(CharacterEvent var1) {
      if (this.f_j == null) {
         BaseGuiScreen.I_d var2 = this.a_();
         if (var2 != null && var1.isAllowedChatCharacter() && var2.f_c.test(var1.codepoint())) {
            this.a(var2);
         }
      }

      if (this.f_j != null) {
         if (var1.isAllowedChatCharacter() && this.f_j.b(var1.codepointAsString())) {
            this.f_j.c();
         }

         return true;
      } else {
         return super.charTyped(var1);
      }
   }

   protected BaseGuiScreen.I_b a(float var1, float var2, float var3, float var4, Runnable var5, BaseGuiScreen.I_a var6, Runnable var7) {
      if (this.f_O) {
         var1 = Math.max(var1, this.f_P);
         var2 = Math.max(var2, this.f_Q);
         var3 = Math.min(var3, this.f_R);
         var4 = Math.min(var4, this.f_S);
         if (var3 <= var1 || var4 <= var2) {
            return new BaseGuiScreen.I_b();
         }
      }

      BaseGuiScreen.I_b var8;
      if (this.f_z < this.f_y.size()) {
         var8 = this.f_y.get(this.f_z);
      } else {
         var8 = new BaseGuiScreen.I_b();
         this.f_y.add(var8);
      }

      this.f_z++;
      var8.f_a = var1;
      var8.f_b = var2;
      var8.f_c = var3;
      var8.f_d = var4;
      var8.f_e = var5;
      var8.f_f = var6;
      var8.f_g = var7;
      var8.f_h = null;
      return var8;
   }

   protected void a(BaseGuiScreen.I_a var1) {
      this.f_A = var1;
   }

   protected void k() {
      com.duelsenjoyer.client.ConfigManager.b();
   }

   protected boolean a(double var1, double var3, int var5) {
      return false;
   }

   protected boolean a(double var1, double var3, double var5) {
      return false;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var3 = this.a(var1.x());
      double var5 = this.b(var1.y());
      if (var1.button() == 1) {
         this.f_B = true;
         this.f_C = var3;
         this.f_D = var5;
      }

      BaseGuiScreen.I_b var7 = this.a(var3, var5);
      if (this.f_j != null && (var7 == null || var7.f_h != this.f_j)) {
         this.a((BaseGuiScreen.I_d)null);
      }

      if (var7 != null) {
         if (var1.button() == 1) {
            if (var7.f_f != null) {
               this.f_A = var7.f_f;
               var7.f_f.to(var3, var5);
               ClickGuiScreen.a("tick");
               return true;
            }

            if (var7.f_e != null) {
               var7.f_e.run();
               ClickGuiScreen.a("click");
               return true;
            }
         } else if (var1.button() == 3 && var7.f_g != null) {
            var7.f_g.run();
            ClickGuiScreen.a("off");
            return true;
         }
      }

      return this.a(var3, var5, var1.button()) ? true : super.mouseClicked(var1, var2);
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.f_A != null) {
         this.f_A.to(this.a(var1.x()), this.b(var1.y()));
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      if (var1.button() == 1) {
         this.f_B = false;
      }

      if (this.f_A != null) {
         if (this.f_T && com.duelsenjoyer.client.util.EntityUtil.b(1)) {
            return true;
         }

         this.f_A = null;
         this.k();
         return true;
      } else {
         return super.mouseReleased(var1);
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.a(this.a(var1), this.b(var3), var7) ? true : super.mouseScrolled(var1, var3, var5, var7);
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.f_j != null) {
         return this.a(var1);
      }

      if (var1.key() == 42) {
         BaseGuiScreen.I_d var2 = this.a_();
         if (var2 != null && !var2.b()) {
            this.a(var2);
            return this.a(var1);
         }
      }

      return super.keyPressed(var1);
   }

   public void onClose() {
      this.a((BaseGuiScreen.I_d)null);
      this.k();
      this.minecraft.gui.setScreen(this.f_a);
   }

   public void removed() {
      com.duelsenjoyer.client.util.EntityUtil.a(this, false);
      super.removed();
   }

   public boolean isPauseScreen() {
      return false;
   }

   @FunctionalInterface
   protected interface I_a {
      void to(double var1, double var3);
   }

   protected static final class I_b {
      float f_a;
      float f_b;
      float f_c;
      float f_d;
      Runnable f_e;
      BaseGuiScreen.I_a f_f;
      Runnable f_g;
      BaseGuiScreen.I_d f_h;
   }

   protected static final class I_c {
      public float f_a;
      public float f_b;
      public float f_c;

      public void a(float var1) {
         this.f_a = Math.max(0.0F, Math.min(this.f_c, this.f_a + var1));
      }

      public void a() {
         this.f_a = 0.0F;
         this.f_b = 0.0F;
      }

      public float a(float var1, float var2) {
         this.f_c = Math.max(0.0F, var1);
         this.f_a = Math.max(0.0F, Math.min(this.f_c, this.f_a));
         this.f_b = this.f_b + (this.f_a - this.f_b) * (1.0F - (float)Math.exp(-var2 * 18.0F));
         if (Math.abs(this.f_a - this.f_b) < 0.05F) {
            this.f_b = this.f_a;
         }

         return this.f_b;
      }
   }

   protected static final class I_d {
      final StringBuilder f_a = new StringBuilder();
      public int f_b = 80;
      public IntPredicate f_c = var0 -> var0 >= 32 && var0 != 127;
      public boolean f_d;
      public Runnable f_e;
      public Runnable f_f;
      public Runnable f_g;
      boolean f_h;
      long f_i;

      public String a() {
         return this.f_a.toString();
      }

      public void a(String var1) {
         this.f_a.setLength(0);
         if (var1 != null) {
            this.f_a.append(var1.length() > this.f_b ? var1.substring(0, this.f_b) : var1);
         }

         this.f_h = false;
      }

      public boolean b() {
         return this.f_a.length() == 0;
      }

      void c() {
         this.f_i = System.currentTimeMillis();
         if (this.f_e != null) {
            this.f_e.run();
         }
      }

      boolean b(String var1) {
         if (this.f_h) {
            this.f_a.setLength(0);
            this.f_h = false;
         }

         boolean var2 = false;
         int var3 = 0;

         while (var3 < var1.length() && this.f_a.length() < this.f_b) {
            int var4 = var1.codePointAt(var3);
            var3 += Character.charCount(var4);
            if (this.f_c.test(var4)) {
               this.f_a.appendCodePoint(var4);
               var2 = true;
            }
         }

         return var2;
      }
   }
}
