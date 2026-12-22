package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

public final class MacrosPanel extends BaseGuiScreen {
   private static final float f_p = 620.0F;
   private static final float f_q = 376.0F;
   private static final float f_r = 16.0F;
   private static final float f_s = 196.0F;
   private static final int[] f_t = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256};
   private static final String[] f_u = new String[]{"Forward", "Back", "Left", "Right", "Jump", "Sneak", "Sprint", "Attack", "Use"};
   private final com.duelsenjoyer.client.module.social.Macro f_v;
   private final BaseGuiScreen.I_d f_w = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_c f_x = new BaseGuiScreen.I_c();
   private com.duelsenjoyer.client.util.macro.MacroA f_y;
   private com.duelsenjoyer.client.util.macro.MacroA f_z;
   private boolean f_A;
   private com.duelsenjoyer.client.util.macro.MacroA f_B;
   private int f_C = -1;
   private final List<List<int[]>> f_D = new ArrayList<>();
   private final List<int[]> f_E = new ArrayList<>();

   private MacrosPanel(Screen var1) {
      super("Macros", var1);
      this.f_v = com.duelsenjoyer.client.module.social.Macro.a();
      this.f_w.f_b = 40;
      this.f_w.f_f = this::o;
      this.f_w.f_g = this::o;
   }

   public static void l() {
      Minecraft var0 = Minecraft.getInstance();
      var0.gui.setScreen(new MacrosPanel(var0.gui.screen()));
   }

   @Override
   protected int b() {
      return 640;
   }

   @Override
   protected int c() {
      return 396;
   }

   private com.duelsenjoyer.client.util.macro.MacroA m() {
      return this.f_v.w();
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      float var7 = Math.round((this.f_d - 620.0F) / 2.0F);
      float var8 = Math.round((this.f_e - 376.0F) / 2.0F);
      this.b(var1, var7, var8, var7 + 620.0F, var8 + 376.0F);
      float var9 = var7 + 16.0F;
      float var10 = var7 + 620.0F - 16.0F;
      float var11 = this.b(var1, var9, var10, var8 + 16.0F);
      com.duelsenjoyer.client.util.macro.MacroA var12 = this.m();
      if (var12 != this.f_y && this.f_j != this.f_w) {
         this.f_y = var12;
         this.f_w.a(var12 == null ? "" : var12.f_j);
         this.f_z = null;
      }

      float var13 = var11 + 12.0F;
      float var14 = var8 + 376.0F - 16.0F - 14.0F;
      this.d(var1, var9, var13, var9 + 196.0F, var14);
      float var15 = var9 + 196.0F + 16.0F;
      Render2DUtil.a(var1, var15 - 8.5F, var13, var15 - 7.9F, var14, Render2DUtil.a(-1, 0.06F));
      if (var12 == null) {
         this.e(var1, var15, var13, var10, var14);
      } else {
         this.a(var1, var12, var15, var13, var10, var14);
      }

      String var16 = com.duelsenjoyer.client.Lang.a("Hotkeys: Record = %s · Play = %s (module settings)", this.f_v.x(), this.f_v.y());
      this.a(var1, this.a(var16, var10 - var9), (float)var9, var8 + 376.0F - 16.0F - 6.0F, h());
   }

   private float b(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = 30.0F;
      this.a(var1, "macro-loop", (float)var2, var4, (float)var5);
      this.b(var1, com.duelsenjoyer.client.Lang.a("Macros"), var2 + var5 + 10.0F, var4 + 5.0F, g());
      int var7 = h();
      String var6;
      if (this.f_v.c()) {
         var6 = com.duelsenjoyer.client.Lang.a("Recording… %.1fs", this.f_v.t() / 20.0);
         var7 = -42406;
      } else if (this.f_v.d() && this.f_v.e() != null) {
         var6 = com.duelsenjoyer.client.Lang.a("Playing '%s'", this.f_v.e().f_j);
         var7 = i();
      } else {
         var6 = com.duelsenjoyer.client.Lang.a("Press Record, do your actions, press Stop.");
      }

      this.a(var1, this.a(var6, var3 - var2 - var5 - 44.0F), (float)(var2 + var5 + 10.0F), var4 + 17.0F, var7);
      this.a(var1, var3 - 20.0F, var4 + 5.0F, 20.0F, this::onClose);
      float var8 = var4 + var5 + 8.0F;
      this.a(var1, var2, var3, var8);
      return var8;
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      List var6 = com.duelsenjoyer.client.util.macro.MacroB.b();
      this.a(var1, com.duelsenjoyer.client.Lang.a("Your macros"), var6.size(), var2, (float)var3);
      float var7 = 110.0F;
      float var8 = var3 + 16.0F;
      float var9 = var5 - var7 - 10.0F;
      float var10 = 34.0F;
      float var11 = 5.0F;
      float var12 = var6.size() * (var10 + var11);
      float var13 = this.f_x.a(var12 - (var9 - var8), this.f_h);
      if (var6.isEmpty()) {
         String var14 = com.duelsenjoyer.client.Lang.a("Nothing recorded yet");
         this.a(var1, this.a(var14, var4 - var2), (float)(var2 + 2.0F), var8 + 4.0F, h());
      }

      this.a(var1, var2 - 2.0F, var8, var4 + 2.0F, var9);
      com.duelsenjoyer.client.util.macro.MacroA var17 = this.m();

      for (int var15 = 0; var15 < var6.size(); var15++) {
         float var16 = var8 + var15 * (var10 + var11) - var13;
         if (!(var16 + var10 < var8) && !(var16 > var9)) {
            this.a(var1, (com.duelsenjoyer.client.util.macro.MacroA)var6.get(var15), var2, var16, var4 - 6.0F, var16 + var10, var6.get(var15) == var17);
         }
      }

      this.a(var1);
      this.a(var1, this.f_x, var4 - 2.0F, var8, var9, var12);
      float var18 = var9 + 10.0F;
      this.a(var1, "Options", var2, var18);
      var18 += 14.0F;
      var18 = this.a(var1, var2, var18, var4 - var2, this.f_v.z());
      var18 = this.a(var1, var2, var18, var4 - var2, this.f_v.A());
      var18 = this.a(var1, var2, var18, var4 - var2, this.f_v.B());
      var18 = this.a(var1, var2, var18, var4 - var2, this.f_v.C());
      var18 = this.a(var1, var2, var18, var4 - var2, this.f_v.D());
      this.a(var1, var2, var18, var4 - var2, this.f_v.E());
   }

   private float a(GuiGraphicsExtractor var1, float var2, float var3, float var4, com.duelsenjoyer.client.setting.Setting<Boolean> var5) {
      this.b(var1, var2, var3, var4, var5.title, (Boolean)var5.get(), () -> {
         var5.set(!(Boolean)var5.get());
         super.k();
      });
      if (this.a(var2, var3, var2 + var4, var3 + 14.0F) && var5.description != null) {
         this.d(com.duelsenjoyer.client.Lang.a(var5.description));
      }

      return var3 + 16.0F;
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.macro.MacroA var2, float var3, float var4, float var5, float var6, boolean var7) {
      boolean var8 = this.a(var3, var4, var5, var6);
      float var9 = this.a("mc" + System.identityHashCode(var2), var8);
      float var10 = this.a("ms" + System.identityHashCode(var2), var7);
      float var11 = com.duelsenjoyer.client.theme.ThemeManager.b(9.0F);
      Render2DUtil.a(var1, var3, var4, var5, var6, var11, Render2DUtil.a(Render2DUtil.a(-1, 0.04F + 0.04F * var9), Render2DUtil.a(e(), 0.18F + 0.04F * var9), var10));
      Render2DUtil.a(var1, var3, var4, var5, var6, var11, 0.6F, Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, e(), var9), e(), var10), 0.08F + 0.35F * var9 + 0.5F * var10));
      boolean var12 = this.f_v.e() == var2;
      float var13 = 22.0F;
      float var14 = var3 + 6.0F;
      float var15 = var4 + (var6 - var4 - var13) / 2.0F;
      Render2DUtil.a(
         var1,
         var14,
         var15,
         var14 + var13,
         var15 + var13,
         com.duelsenjoyer.client.theme.ThemeManager.b(7.0F),
         Render2DUtil.a(e(), 0.25F + 0.5F * Math.max(var10, var12 ? 1.0F : 0.0F))
      );
      this.a(var1, var12 ? "play" : (var2.f_s ? "refresh" : "macro-loop"), var14 + 5.0F, var15 + 5.0F, 12.0F, -1);
      float var16 = var14 + var13 + 7.0F;
      float var17 = var5 - var16 - 6.0F;
      this.b(var1, this.b(var2.f_j, var17), var16, var4 + 7.0F, g());
      String var18 = String.format(Locale.ROOT, "%.1fs", var2.b()) + " · " + (var2.f_s ? com.duelsenjoyer.client.Lang.a("Loop") : var2.f_t + "×");
      this.a(var1, this.a(var18, var17), (float)var16, var4 + 19.0F, Render2DUtil.a(h(), i(), var10));
      this.a(var3, var4, var5, var6, () -> {
         this.o();
         this.k();
         this.f_v.a(var2);
         super.k();
      }, null, null);
   }

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = (var2 + var4) / 2.0F;
      float var7 = (var3 + var5) / 2.0F - 20.0F;
      this.a(var1, "macro-loop", var6 - 20.0F, var7 - 50.0F, 40.0F, 0.0F);
      String var8 = com.duelsenjoyer.client.Lang.a("No macros yet");
      this.b(var1, var8, var6 - this.c(var8) / 2.0F, var7, g());
      String var9 = com.duelsenjoyer.client.Lang.a("Press Record, do your actions, press Stop.");
      this.a(var1, var9, (float)(var6 - this.b(var9) / 2.0F), var7 + 13.0F, h());
      String var10 = com.duelsenjoyer.client.Lang.a("The client then repeats them tick by tick.");
      this.a(var1, var10, (float)(var6 - this.b(var10) / 2.0F), var7 + 24.0F, h());
      float var11 = 140.0F;
      this.a(var1, var6 - var11 / 2.0F, var7 + 42.0F, var11, 30.0F, "record", com.duelsenjoyer.client.Lang.a("Record"), 2, !this.f_v.d(), this::n);
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.macro.MacroA var2, float var3, float var4, float var5, float var6) {
      float var7 = var5 - var3;
      this.b(var1, com.duelsenjoyer.client.Lang.a("Name"), var3, var4);
      float var8 = var4 + 11.0F;
      boolean var9 = this.f_z == var2;
      float var10 = var9 ? Math.max(64.0F, this.b(com.duelsenjoyer.client.Lang.a("Sure?")) + 30.0F) : 74.0F;
      this.a(var1, this.f_w, var3, var8, var7 - var10 - 6.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Macro name"), "tag");
      this.a(
         var1,
         var5 - var10,
         var8,
         var10,
         20.0F,
         "trash",
         var9 ? com.duelsenjoyer.client.Lang.a("Sure?") : com.duelsenjoyer.client.Lang.a("Delete"),
         var9 ? 2 : 0,
         true,
         () -> {
            if (this.f_z == var2) {
               if (this.f_v.e() == var2) {
                  this.f_v.a(com.duelsenjoyer.client.Lang.a("Deleted"));
               }

               com.duelsenjoyer.client.util.macro.MacroB.c(var2);
               this.f_z = null;
               this.f_v.a((com.duelsenjoyer.client.util.macro.MacroA)null);
               this.f_y = null;
               this.b(com.duelsenjoyer.client.Lang.a("Deleted '%s'.", var2.f_j), false);
            } else {
               this.f_z = var2;
            }
         }
      );
      float var11 = var8 + 30.0F;
      float var12 = 32.0F;
      float var13 = 8.0F;
      float var14 = (var7 - 2.0F * var13) / 3.0F;
      boolean var15 = this.f_v.c();
      boolean var16 = this.f_v.d();
      this.a(var1, var3, var11, var14, var12, "record", com.duelsenjoyer.client.Lang.a("Record"), 2, !var15 && !var16, this::n);
      this.a(
         var1,
         var3 + var14 + var13,
         var11,
         var14,
         var12,
         "play",
         com.duelsenjoyer.client.Lang.a("Play"),
         1,
         !var15 && !var16 && var2.a() > 0,
         () -> this.b(var2)
      );
      this.a(
         var1,
         var3 + 2.0F * (var14 + var13),
         var11,
         var14,
         var12,
         "stop",
         com.duelsenjoyer.client.Lang.a("Stop"),
         0,
         var15 || var16,
         () -> this.f_v.a(com.duelsenjoyer.client.Lang.a("Stopped"))
      );
      float var17 = var11 + var12 + 12.0F;
      String var18 = com.duelsenjoyer.client.Lang.a("%.1f s · %d ticks · %d commands", var2.b(), var2.a(), var2.f_m.size());
      this.a(var1, "Timeline", var3, var17);
      this.a(var1, var18, (float)(var5 - this.b(var18)), var17 + 1.0F, h());
      float var19 = var17 + 14.0F;
      float var20 = var19 + 10.0F * (f_t.length + 1) + 14.0F;
      this.b(var1, var2, var3, var19, var5, var20);
      float var21 = var20 + 12.0F;
      this.a(var1, "Playback", var3, var21);
      var21 += 15.0F;
      float var22 = (var7 - 14.0F) / 2.0F;
      this.b(var1, var3, var21 + 4.0F, var22, "Loop forever", var2.f_s, () -> {
         var2.f_s = !var2.f_s;
         com.duelsenjoyer.client.util.macro.MacroB.b(var2);
      });
      if (!var2.f_s) {
         this.a(var1, var3 + var22 + 14.0F, var21, var22, "Repeat", var2.f_t, 1.0, 50.0, 0, "×", var2x -> {
            var2.f_t = Math.max(1, (int)Math.round(var2x));
            this.f_A = true;
         }, 1.0);
      } else {
         String var23 = com.duelsenjoyer.client.Lang.a("Runs until you press Stop.");
         this.a(var1, this.a(var23, var22), (float)(var3 + var22 + 14.0F), var21 + 7.0F, h());
      }

      if (!this.f_v.isActive()) {
         String var25 = com.duelsenjoyer.client.Lang.a("The module is off: Record and Play turn it on.");
         this.a(var1, this.a(var25, var7), (float)var3, Math.min(var6 - 2.0F, var21 + 30.0F), Render2DUtil.a(h(), 0.8F));
      }
   }

   private void b(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.macro.MacroA var2, float var3, float var4, float var5, float var6) {
      this.c(var1, var3, var4, var5, var6);
      this.a(var2);
      float var7 = 44.0F;
      float var8 = var3 + 8.0F + var7;
      float var9 = var5 - 8.0F;
      float var10 = var9 - var8;
      int var11 = Math.max(1, var2.a());
      int var12 = e();
      int var13 = f();
      float var14 = var4 + 6.0F;

      for (int var15 = 0; var15 < f_t.length; var15++) {
         float var16 = var14 + var15 * 10.0F;
         this.a(var1, this.a(com.duelsenjoyer.client.Lang.a(f_u[var15]), var7 - 2.0F), (float)(var3 + 8.0F), var16, h());
         Render2DUtil.a(var1, var8, var16 + 2.0F, var9, var16 + 6.0F, 2.0F, Render2DUtil.a(-1, 0.05F));
         int var17 = Render2DUtil.a(var12, var13, (float)var15 / (f_t.length - 1));

         for (int[] var19 : this.f_D.get(var15)) {
            float var20 = var8 + var10 * var19[0] / var11;
            float var21 = Math.max(var20 + 1.0F, var8 + var10 * var19[1] / var11);
            Render2DUtil.a(var1, var20, var16 + 2.0F, var21, var16 + 6.0F, 2.0F, Render2DUtil.a(var17, 0.85F));
         }
      }

      float var22 = var14 + f_t.length * 10.0F;
      this.a(var1, this.a(com.duelsenjoyer.client.Lang.a("Clicks"), var7 - 2.0F), (float)(var3 + 8.0F), var22, h());
      Render2DUtil.a(var1, var8, var22 + 2.0F, var9, var22 + 6.0F, 2.0F, Render2DUtil.a(-1, 0.05F));

      for (int[] var25 : this.f_E) {
         float var27 = var8 + var10 * (var25[0] + 0.5F) / var11;
         int var29 = var25[1] == 0 ? var12 : (var25[1] == 1 ? var13 : (var25[1] == 2 ? -15795 : -11870592));
         Render2DUtil.a(var1, var27, var22 + 4.0F, 1.6F, var29);
      }

      float var24 = var6 - 10.0F;
      String var26 = "0s";
      String var28 = String.format(Locale.ROOT, "%.1fs", var2.b());
      this.a(var1, var26, (float)var8, var24, Render2DUtil.a(h(), 0.7F));
      this.a(var1, var28, (float)(var9 - this.b(var28)), var24, Render2DUtil.a(h(), 0.7F));
      if (this.f_v.e() == var2 && this.f_v.b() == com.duelsenjoyer.client.module.social.Macro.I_a.Playing) {
         float var30 = var8 + var10 * Math.min(1.0F, (float)this.f_v.u() / var11);
         Render2DUtil.b(var1, var30, (var14 + var22 + 6.0F) / 2.0F, 10.0F, Render2DUtil.a(var12, 0.3F));
         Render2DUtil.a(var1, var30 - 0.5F, var14, var30 + 0.5F, var22 + 7.0F, -1);
      }

      if (this.a(var8, var4, var9, var6)) {
         float var31 = (float)((this.f_f - var8) / var10);
         this.d(String.format(Locale.ROOT, "%.2fs", var31 * var2.b()));
      }
   }

   private void a(com.duelsenjoyer.client.util.macro.MacroA var1) {
      if (this.f_B != var1 || this.f_C != var1.a()) {
         this.f_B = var1;
         this.f_C = var1.a();
         this.f_D.clear();
         this.f_E.clear();

         for (int var5 : f_t) {
            ArrayList var6 = new ArrayList();
            int var7 = -1;

            for (int var8 = 0; var8 < var1.a(); var8++) {
               boolean var9 = var1.f_l.get(var8).a(var5);
               if (var9 && var7 < 0) {
                  var7 = var8;
               } else if (!var9 && var7 >= 0) {
                  var6.add(new int[]{var7, var8});
                  var7 = -1;
               }
            }

            if (var7 >= 0) {
               var6.add(new int[]{var7, var1.a()});
            }

            this.f_D.add(var6);
         }

         for (int var10 = 0; var10 < var1.a() && this.f_E.size() < 4000; var10++) {
            com.duelsenjoyer.client.util.macro.MacroA.I_b var12 = var1.f_l.get(var10);
            if (var12.f_e > 0) {
               this.f_E.add(new int[]{var10, 0});
            }

            if (var12.f_f > 0) {
               this.f_E.add(new int[]{var10, 1});
            }

            if (var12.f_g + var12.f_h > 0) {
               this.f_E.add(new int[]{var10, 2});
            }
         }

         for (com.duelsenjoyer.client.util.macro.MacroA.I_a var13 : var1.f_m) {
            this.f_E.add(new int[]{var13.f_a, 3});
         }
      }
   }

   private void n() {
      this.o();
      this.f_v.a(20);
      this.minecraft.gui.setScreen(null);
   }

   private void b(com.duelsenjoyer.client.util.macro.MacroA var1) {
      this.o();
      this.f_v.a(var1, 10);
      this.minecraft.gui.setScreen(null);
   }

   private void o() {
      com.duelsenjoyer.client.util.macro.MacroA var1 = this.f_y;
      if (var1 != null && com.duelsenjoyer.client.util.macro.MacroB.b().contains(var1)) {
         String var2 = this.f_w.a().trim();
         if (!var2.isEmpty() && !var2.equals(var1.f_j)) {
            if (com.duelsenjoyer.client.util.macro.MacroB.a(var1, var2)) {
               this.f_v.a(var1);
               super.k();
               this.b(com.duelsenjoyer.client.Lang.a("Renamed to '%s'.", var1.f_j), false);
            } else {
               this.b(com.duelsenjoyer.client.Lang.a("That name is already used."), true);
               this.f_w.a(var1.f_j);
            }
         } else {
            this.f_w.a(var1.f_j);
         }
      }
   }

   @Override
   protected void k() {
      super.k();
      if (this.f_A) {
         this.f_A = false;
         com.duelsenjoyer.client.util.macro.MacroA var1 = this.m();
         if (var1 != null) {
            com.duelsenjoyer.client.util.macro.MacroB.b(var1);
         }
      }
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      this.f_x.a((float)(-var5 * 26.0));
      return true;
   }

   @Override
   public void onClose() {
      this.o();
      super.onClose();
   }
}
