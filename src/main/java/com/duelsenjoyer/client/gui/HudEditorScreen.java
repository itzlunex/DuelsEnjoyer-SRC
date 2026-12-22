package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class HudEditorScreen extends Screen {
   private static final double f_a = 4.0;
   private static final List<HudEditorScreen.I_a> f_b = new ArrayList<>();
   private int f_c = -1;
   private double f_d;
   private double f_e;
   private boolean f_f;
   private boolean f_g;
   private static final int[] f_h = new int[4];

   public static void a(HudEditorScreen.I_a var0) {
      if (!f_b.contains(var0)) {
         f_b.add(var0);
      }
   }

   public HudEditorScreen() {
      super(Component.literal("DuelsEnjoyer HUD Editor"));
   }

   private static com.duelsenjoyer.client.module.render.HudModule a() {
      return com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.render.HudModule.class);
   }

   private static int b() {
      return 5 + f_b.size();
   }

   private static int[] a(int var0) {
      if (var0 < 5) {
         return com.duelsenjoyer.client.module.render.HudModule.b(var0);
      }

      HudEditorScreen.I_a var1 = f_b.get(var0 - 5);
      return var1.a() ? var1.c() : f_h;
   }

   private static String b(int var0) {
      return var0 < 5 ? com.duelsenjoyer.client.module.render.HudModule.f_s[var0] : f_b.get(var0 - 5).b();
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      var1.fill(0, 0, this.width, this.height, -1946157056);
      com.duelsenjoyer.client.module.render.HudModule var5 = a();
      if (var5 != null) {
         if (this.f_c >= 0) {
            this.a(var2, var3);
         }

         if (this.f_f) {
            Render2DUtil.a(var1, this.width / 2.0F - 0.5F, 0.0F, this.width / 2.0F + 0.5F, this.height, Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.k(), 0.55F));
         }

         if (this.f_g) {
            Render2DUtil.a(var1, 0.0F, this.height / 2.0F - 0.5F, this.width, this.height / 2.0F + 0.5F, Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.k(), 0.55F));
         }

         var5.a(var1, Minecraft.getInstance(), true);

         for (HudEditorScreen.I_a var7 : f_b) {
            if (var7.a()) {
               var7.a(var1);
            }
         }

         int var14 = b(var2, var3);

         for (int var15 = 0; var15 < b(); var15++) {
            int[] var8 = a(var15);
            if (var8[2] > var8[0] && var8[3] > var8[1]) {
               boolean var9 = var15 == this.f_c;
               boolean var10 = var9 || var15 == var14 && this.f_c < 0;
               int var11 = var9
                  ? com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000
                  : (var10 ? Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.l(), 0.9F) : Render2DUtil.a(-1, 0.22F));
               Render2DUtil.a(var1, var8[0] - 3.0F, var8[1] - 3.0F, var8[2] + 3.0F, var8[3] + 3.0F, com.duelsenjoyer.client.theme.ThemeManager.b(5.0F), var9 ? 1.0F : 0.75F, var11);
               if (var10) {
                  String var12 = com.duelsenjoyer.client.Lang.a(b(var15));
                  float var13 = var8[1] - 15.0F < 2.0F ? var8[3] + 10.0F : var8[1] - 9.0F;
                  Render2DUtil.a(
                     var1,
                     var12,
                     (var8[0] + var8[2]) / 2.0F,
                     var13,
                     0.8F,
                     com.duelsenjoyer.client.theme.ThemeManager.f_i | 0xFF000000,
                     com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000,
                     1.0F
                  );
               }
            }
         }

         var1.centeredText(
            this.font,
            Component.literal("DuelsEnjoyer §7" + com.duelsenjoyer.client.Lang.a("HUD Editor")),
            this.width / 2,
            12,
            com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000
         );
         var1.centeredText(
            this.font,
            Component.literal(com.duelsenjoyer.client.Lang.a("Drag the blocks  ·  R resets the layout  ·  Esc saves")),
            this.width / 2,
            26,
            com.duelsenjoyer.client.theme.ThemeManager.f_j | 0xFF000000
         );
      }
   }

   private void a(double var1, double var3) {
      int[] var5 = a(this.f_c);
      double var6 = var5[2] - var5[0];
      double var8 = var5[3] - var5[1];
      double var10 = var1 - this.f_d;
      double var12 = var3 - this.f_e;
      this.f_f = Math.abs(var10 + var6 / 2.0 - this.width / 2.0) < 4.0;
      this.f_g = Math.abs(var12 + var8 / 2.0 - this.height / 2.0) < 4.0;
      if (this.f_f) {
         var10 = this.width / 2.0 - var6 / 2.0;
      }

      if (this.f_g) {
         var12 = this.height / 2.0 - var8 / 2.0;
      }

      if (var10 < 4.0) {
         var10 = 2.0;
      } else if (var10 + var6 > this.width - 4.0) {
         var10 = this.width - var6 - 2.0;
      }

      if (var12 < 4.0) {
         var12 = 2.0;
      } else if (var12 + var8 > this.height - 4.0) {
         var12 = this.height - var8 - 2.0;
      }

      if (this.f_c < 5) {
         com.duelsenjoyer.client.module.render.HudModule.a(this.f_c, var10, var12, this.width, this.height);
      } else {
         f_b.get(this.f_c - 5).a(var10, var12, this.width, this.height);
      }
   }

   private static int b(double var0, double var2) {
      for (int var4 = b() - 1; var4 >= 0; var4--) {
         int[] var5 = a(var4);
         if (var5[2] > var5[0] && var0 >= var5[0] - 3 && var0 <= var5[2] + 3 && var2 >= var5[1] - 3 && var2 <= var5[3] + 3) {
            return var4;
         }
      }

      return -1;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      int var3 = b(var1.x(), var1.y());
      if (var3 >= 0) {
         int[] var4 = a(var3);
         this.f_c = var3;
         this.f_d = var1.x() - var4[0];
         this.f_e = var1.y() - var4[1];
         return true;
      } else {
         this.f_c = -1;
         return super.mouseClicked(var1, var2);
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.f_c = -1;
      this.f_f = false;
      this.f_g = false;
      return super.mouseReleased(var1);
   }

   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 21 && this.f_c < 0) {
         com.duelsenjoyer.client.module.render.HudModule.c();

         for (HudEditorScreen.I_a var3 : f_b) {
            var3.d();
         }

         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public void removed() {
      com.duelsenjoyer.client.module.render.HudModule var1 = a();
      if (var1 != null) {
         var1.b();
      }

      for (HudEditorScreen.I_a var3 : f_b) {
         var3.e();
      }

      super.removed();
   }

   public boolean isPauseScreen() {
      return false;
   }

   public interface I_a {
      boolean a();

      String b();

      void a(GuiGraphicsExtractor var1);

      int[] c();

      void a(double var1, double var3, int var5, int var6);

      void d();

      void e();
   }
}
