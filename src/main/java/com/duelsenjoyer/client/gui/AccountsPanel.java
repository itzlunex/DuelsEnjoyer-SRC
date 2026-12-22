package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

public final class AccountsPanel extends BaseGuiScreen {
   private static final float f_p = 520.0F;
   private static final float f_q = 340.0F;
   private static final float f_r = 18.0F;
   private com.duelsenjoyer.client.util.account.AccountC.I_a f_s;
   private boolean f_t;
   private String f_u = "";
   private boolean f_v;
   private long f_w;
   private int f_x;
   private UUID f_y;

   private AccountsPanel(Screen var1) {
      super("Accounts", var1);
   }

   public static void a() {
      Minecraft var0 = Minecraft.getInstance();
      var0.gui.setScreen(new AccountsPanel(var0.gui.screen()));
   }

   @Override
   protected int b() {
      return 540;
   }

   @Override
   protected int c() {
      return 360;
   }

   private void c(String var1, boolean var2) {
      this.f_u = var1 == null ? "" : var1;
      this.f_v = var2;
      this.f_w = System.currentTimeMillis() + 6000L;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      this.n();
      float var7 = Math.round((this.f_d - 520.0F) / 2.0F);
      float var8 = Math.round((this.f_e - 340.0F) / 2.0F);
      this.b(var1, var7, var8, var7 + 520.0F, var8 + 340.0F);
      float var9 = var7 + 18.0F;
      float var10 = var7 + 520.0F - 18.0F;
      float var11 = var8 + 18.0F;
      var11 = this.b(var1, var9, var10, var11);
      var11 += 12.0F;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Add an account"), -1, var9, var10, var11);
      var11 += 16.0F;
      var11 = this.c(var1, var9, var10, var11);
      var11 += 14.0F;
      List var12 = com.duelsenjoyer.client.util.account.AccountB.a().b();
      this.a(var1, com.duelsenjoyer.client.Lang.a("Your accounts"), var12.size(), var9, var10, var11);
      var11 += 16.0F;
      float var13 = var8 + 340.0F - 18.0F - 9.0F;
      this.a(var1, var12, var9, var10, var11, var13 - 10.0F);
      this.d(var1, var9, var10, var13);
   }

   private float b(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = 30.0F;
      this.a(var1, "id-card", (float)var2, var4, (float)var5);
      this.b(var1, com.duelsenjoyer.client.Lang.a("Accounts"), var2 + var5 + 10.0F, var4 + 5.0F, -723976);
      this.a(
         var1,
         this.a(com.duelsenjoyer.client.Lang.a("Stored only on this PC. Your login never leaves your computer."), var3 - var2 - var5 - 44.0F),
         (float)(var2 + var5 + 10.0F),
         var4 + 17.0F,
         -6514261
      );
      this.a(var1, var3 - 20.0F, var4 + 5.0F, 20.0F, this::onClose);
      float var6 = var4 + var5 + 10.0F;
      Render2DUtil.a(var1, var2, var6, var3, var6 + 0.6F, Render2DUtil.a(-1, 0.07F));
      return var6;
   }

   private void a(GuiGraphicsExtractor var1, String var2, int var3, float var4, float var5, float var6) {
      Render2DUtil.a(var1, var4 + 2.5F, var6 + 4.5F, 2.5F, e());
      this.b(var1, var2, var4 + 10.0F, var6, -723976);
      if (var3 >= 0) {
         String var7 = String.valueOf(var3);
         float var8 = var4 + 16.0F + this.c(var2);
         float var9 = Math.max(16.0F, this.b(var7) + 9.0F);
         Render2DUtil.a(var1, var8, var6 - 1.5F, var8 + var9, var6 + 10.5F, 6.0F, Render2DUtil.a(e(), 0.22F));
         this.a(var1, var7, (float)(var8 + (var9 - this.b(var7)) / 2.0F), var6 + 0.5F, Render2DUtil.a(e(), -1, 0.45F));
      }
   }

   private float c(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = 10.0F;
      float var6 = (var3 - var2 - 2.0F * var5) / 3.0F;
      float var7 = 96.0F;
      boolean var8 = this.f_s != null && !this.f_s.f_e;
      if (var8) {
         String var9 = this.f_s.f_a != null && !this.f_s.f_a.isEmpty() ? this.f_s.f_a : "…";
         this.a(
            var1,
            0,
            var2,
            var4,
            var6,
            var7,
            "refresh",
            var9,
            com.duelsenjoyer.client.Lang.a("Waiting for Microsoft…") + " " + com.duelsenjoyer.client.Lang.a("Click to cancel"),
            true,
            this::m
         );
      } else {
         this.a(
            var1,
            0,
            var2,
            var4,
            var6,
            var7,
            "monitor",
            com.duelsenjoyer.client.Lang.a("Browser login"),
            com.duelsenjoyer.client.Lang.a("Sign in on Microsoft's page. Your password stays there."),
            false,
            this::l
         );
      }

      this.a(
         var1,
         1,
         var2 + var6 + var5,
         var4,
         var6,
         var7,
         "clipboard",
         com.duelsenjoyer.client.Lang.a("Paste token"),
         com.duelsenjoyer.client.Lang.a("Use a Minecraft access token from the clipboard."),
         false,
         this::o
      );
      this.a(
         var1,
         2,
         var2 + 2.0F * (var6 + var5),
         var4,
         var6,
         var7,
         "gear",
         com.duelsenjoyer.client.Lang.a("Microsoft account"),
         com.duelsenjoyer.client.Lang.a("Manage your accounts on account.live.com."),
         false,
         () -> e("https://account.live.com/")
      );
      return var4 + var7;
   }

   private void a(
      GuiGraphicsExtractor var1, int var2, float var3, float var4, float var5, float var6, String var7, String var8, String var9, boolean var10, Runnable var11
   ) {
      boolean var12 = this.a(var3, var4, var3 + var5, var4 + var6);
      float var13 = this.a("tile" + var2, var12);
      float var14 = Math.max(var13, var10 ? 1.0F : 0.0F);
      float var15 = -2.0F * var13;
      float var16 = var4 + var15;
      Render2DUtil.a(
         var1,
         var3,
         var16,
         var3 + var5,
         var16 + var6,
         com.duelsenjoyer.client.theme.ThemeManager.b(10.0F),
         var14 > 0.0F ? Render2DUtil.a(Render2DUtil.a(-1, e(), 0.35F * var14), 0.05F + 0.06F * var14) : Render2DUtil.a(-1, 0.045F)
      );
      Render2DUtil.a(var1, var3, var16, var3 + var5, var16 + var6, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), 0.6F, Render2DUtil.a(Render2DUtil.a(-1, e(), var14), 0.08F + 0.45F * var14));
      float var17 = var3 + var5 / 2.0F;
      float var18 = 34.0F;
      float var19 = var16 + 12.0F;
      if (var14 > 0.01F) {
         Render2DUtil.b(var1, var17, var19 + var18 / 2.0F, 26.0F, Render2DUtil.a(e(), 0.25F * var14));
      }

      Render2DUtil.a(var1, var17 - var18 / 2.0F, var19, var17 + var18 / 2.0F, var19 + var18, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), Render2DUtil.a(e(), 0.16F + 0.3F * var14));
      this.a(var1, var7, var17 - 9.0F, var19 + 8.0F, 18.0F, Render2DUtil.a(Render2DUtil.a(e(), -1, 0.45F), -1, var14));
      String var20 = this.a(var8, var5 - 12.0F);
      this.b(var1, var20, var17 - this.c(var20) / 2.0F, var19 + var18 + 8.0F, -723976);
      List<String> var21 = this.a(var9, var5 - 14.0F, 2);
      float var22 = var19 + var18 + 20.0F;

      for (String var24 : var21) {
         this.a(var1, var24, (float)(var17 - this.b(var24) / 2.0F), var22, -6514261);
         var22 += 10.0F;
      }

      this.a(var3, var4, var3 + var5, var4 + var6, var11, null, null);
   }

   private void a(GuiGraphicsExtractor var1, List<com.duelsenjoyer.client.util.account.AccountA> var2, float var3, float var4, float var5, float var6) {
      if (var2.isEmpty()) {
         float var19 = (var3 + var4) / 2.0F;
         float var20 = (var5 + var6) / 2.0F;
         this.a(var1, "users", var19 - 11.0F, var20 - 26.0F, 22.0F, Render2DUtil.a(-6514261, 0.8F));
         String var21 = com.duelsenjoyer.client.Lang.a("No accounts yet");
         this.b(var1, var21, var19 - this.c(var21) / 2.0F, var20 + 2.0F, -723976);
         String var22 = com.duelsenjoyer.client.Lang.a("Add one with the buttons above.");
         this.a(var1, var22, (float)(var19 - this.b(var22) / 2.0F), var20 + 14.0F, -6514261);
      } else {
         UUID var7 = this.p();
         float var8 = 8.0F;
         float var9 = 42.0F;
         float var10 = (var4 - var3 - var8) / 2.0F;
         int var11 = (var2.size() + 1) / 2;
         int var12 = Math.max(1, (int)((var6 - var5 + var8) / (var9 + var8)));
         int var13 = Math.max(0, var11 - var12);
         this.f_x = Math.max(0, Math.min(this.f_x, var13));

         for (int var14 = 0; var14 < var12; var14++) {
            for (int var15 = 0; var15 < 2; var15++) {
               int var16 = (this.f_x + var14) * 2 + var15;
               if (var16 >= var2.size()) {
                  break;
               }

               float var17 = var3 + var15 * (var10 + var8);
               float var18 = var5 + var14 * (var9 + var8);
               this.a(
                  var1,
                  (com.duelsenjoyer.client.util.account.AccountA)var2.get(var16),
                  var17,
                  var18,
                  var17 + var10,
                  var18 + var9,
                  ((com.duelsenjoyer.client.util.account.AccountA)var2.get(var16)).f_c.equals(var7)
               );
            }
         }

         if (var13 > 0) {
            float var23 = var6 - var5;
            float var24 = Math.max(12.0F, var23 * var12 / var11);
            float var25 = (float)this.f_x / var13;
            float var26 = var5 + (var23 - var24) * var25;
            Render2DUtil.a(var1, var4 + 6.0F, var5, var4 + 8.0F, var6, 1.0F, Render2DUtil.a(-1, 0.06F));
            Render2DUtil.a(var1, var4 + 6.0F, var26, var4 + 8.0F, var26 + var24, 1.0F, Render2DUtil.a(e(), 0.7F));
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.account.AccountA var2, float var3, float var4, float var5, float var6, boolean var7) {
      boolean var8 = this.a(var3, var4, var5, var6);
      float var9 = this.a("card" + var2.f_c, var8);
      float var10 = var6 - var4;
      int var11 = var7 ? Render2DUtil.a(e(), 0.16F + 0.05F * var9) : Render2DUtil.a(-1, 0.045F + 0.05F * var9);
      Render2DUtil.a(var1, var3, var4, var5, var6, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), var11);
      Render2DUtil.a(
         var1,
         var3,
         var4,
         var5,
         var6,
         com.duelsenjoyer.client.theme.ThemeManager.b(9.0F),
         0.6F,
         var7 ? Render2DUtil.a(e(), 0.75F) : Render2DUtil.a(Render2DUtil.a(-1, e(), var9), 0.08F + 0.35F * var9)
      );
      float var12 = 28.0F;
      float var13 = var3 + 7.0F;
      float var14 = var4 + (var10 - var12) / 2.0F;
      Render2DUtil.a(var1, var13, var14, var13 + var12, var14 + var12, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(e(), var7 ? 0.95F : 0.55F + 0.3F * var9));
      String var15 = var2.f_b != null && !var2.f_b.isEmpty() ? var2.f_b.substring(0, 1).toUpperCase() : "?";
      this.b(var1, var15, var13 + (var12 - this.c(var15)) / 2.0F, var14 + (var12 - 8.0F) / 2.0F, -1);
      boolean var16 = var2.f_c.equals(this.f_y);
      String var17 = com.duelsenjoyer.client.Lang.a("Sure?");
      float var18 = var16 ? this.b(var17) + 14.0F : 20.0F;
      float var19 = 20.0F;
      float var20 = var5 - var18 - 8.0F;
      float var21 = var4 + (var10 - var19) / 2.0F;
      boolean var22 = this.a(var20, var21, var20 + var18, var21 + var19);
      float var23 = this.a("rm" + var2.f_c, var22 || var16);
      if (var8 || var16) {
         Render2DUtil.a(
            var1,
            var20,
            var21,
            var20 + var18,
            var21 + var19,
            com.duelsenjoyer.client.theme.ThemeManager.b(6.0F),
            Render2DUtil.a(var16 ? -42406 : -1, var16 ? 0.75F : 0.06F + 0.1F * var23)
         );
         if (var16) {
            this.a(var1, var17, (float)(var20 + 7.0F), var21 + 6.0F, -1);
         } else {
            this.a(var1, "trash", var20 + 5.0F, var21 + 5.0F, 10.0F, Render2DUtil.a(-6514261, -42406, var23));
         }

         com.duelsenjoyer.client.util.account.AccountA var24 = var2;
         this.a(var20, var21, var20 + var18, var21 + var19, () -> {
            if (var24.f_c.equals(this.f_y)) {
               com.duelsenjoyer.client.util.account.AccountB.a().b(var24);
               this.f_y = null;
               this.c(com.duelsenjoyer.client.Lang.a("Removed %s.", var24.f_b), false);
            } else {
               this.f_y = var24.f_c;
            }
         }, null, null);
      }

      float var27 = var13 + var12 + 9.0F;
      float var25 = var20 - var27 - 6.0F;
      this.b(var1, this.a(var2.f_b, var25), var27, var4 + var10 / 2.0F - 10.0F, -723976);
      if (var7) {
         Render2DUtil.a(var1, var27 + 2.5F, var4 + var10 / 2.0F + 6.0F, 2.5F, -11870592);
         this.a(
            var1,
            this.a(com.duelsenjoyer.client.Lang.a("Active") + " · " + var2.c(), var25 - 8.0F),
            (float)(var27 + 8.0F),
            var4 + var10 / 2.0F + 2.0F,
            Render2DUtil.a(e(), -1, 0.4F)
         );
      } else {
         String var26 = var2.c()
            + (var2.f_a == com.duelsenjoyer.client.util.account.AccountA.I_a.MICROSOFT && var2.a() ? " · " + com.duelsenjoyer.client.Lang.a("needs refresh") : "");
         this.a(var1, this.a(var26, var25), (float)var27, var4 + var10 / 2.0F + 2.0F, -6514261);
      }

      com.duelsenjoyer.client.util.account.AccountA var28 = var2;
      this.a(var3, var4, !var8 && !var16 ? var5 : var20 - 2.0F, var6, () -> {
         this.f_y = null;
         this.a(var28);
      }, null, null);
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      String var5;
      int var6;
      if (!this.f_u.isEmpty() && System.currentTimeMillis() < this.f_w) {
         var5 = this.f_u;
         var6 = this.f_v ? -42406 : Render2DUtil.a(e(), -1, 0.4F);
         Render2DUtil.a(var1, var2 + 2.5F, var4 + 4.0F, 2.5F, this.f_v ? -42406 : e());
      } else {
         var5 = com.duelsenjoyer.client.Lang.a("Switch accounts on the title screen, before you join a server.");
         var6 = -6514261;
      }

      float var7 = !this.f_u.isEmpty() && System.currentTimeMillis() < this.f_w ? var2 + 9.0F : var2;
      this.a(var1, this.a(var5, var3 - var7), (float)var7, var4, var6);
   }

   private void l() {
      this.f_s = com.duelsenjoyer.client.util.account.AccountC.a();
      this.f_t = false;
      this.c(com.duelsenjoyer.client.Lang.a("Starting Microsoft sign-in…"), false);
   }

   private void m() {
      if (this.f_s != null) {
         this.f_s.a();
         this.f_s = null;
      }

      this.c(com.duelsenjoyer.client.Lang.a("Sign-in cancelled."), false);
   }

   private void n() {
      com.duelsenjoyer.client.util.account.AccountC.I_a var1 = this.f_s;
      if (var1 != null) {
         if (!this.f_t && var1.f_a != null && !var1.f_a.isEmpty()) {
            this.f_t = true;

            try {
               this.minecraft.keyboardHandler.setClipboard(var1.f_a);
            } catch (Throwable var3) {
            }

            e(var1.f_b);
            this.c(com.duelsenjoyer.client.Lang.a("Code %s copied — paste it on Microsoft's page.", var1.f_a), false);
         }

         if (var1.f_e) {
            this.f_s = null;
            if (var1.f_f != null) {
               com.duelsenjoyer.client.util.account.AccountB.a().a(var1.f_f);
               this.c(com.duelsenjoyer.client.Lang.a("Added %s.", var1.f_f.f_b), false);
            } else {
               this.c(com.duelsenjoyer.client.Lang.a(var1.f_d == null ? "Sign-in failed." : var1.f_d), true);
            }
         }
      }
   }

   private void o() {
      String var1;
      try {
         var1 = this.minecraft.keyboardHandler.getClipboard();
      } catch (Throwable var3) {
         this.c(com.duelsenjoyer.client.Lang.a("Could not read the clipboard."), true);
         return;
      }

      this.c(com.duelsenjoyer.client.Lang.a("Checking token…"), false);
      com.duelsenjoyer.client.util.account.AccountC.a(var1).whenComplete((var1x, var2) -> this.minecraft.execute(() -> {
         if (var2 == null && var1x != null) {
            com.duelsenjoyer.client.util.account.AccountB.a().a(var1x);
            this.c(com.duelsenjoyer.client.Lang.a("Added %s.", var1x.f_b), false);
         } else {
            this.c(var2 == null ? com.duelsenjoyer.client.Lang.a("Invalid token.") : com.duelsenjoyer.client.Lang.a(a(var2)), true);
         }
      }));
   }

   private void a(com.duelsenjoyer.client.util.account.AccountA var1) {
      this.c(com.duelsenjoyer.client.Lang.a("Switching to %s…", var1.f_b), false);
      com.duelsenjoyer.client.util.account.AccountD.a(var1, var2 -> this.minecraft.execute(() -> {
         if (var2 == null) {
            this.c(com.duelsenjoyer.client.Lang.a("Now playing as %s.", var1.f_b), false);
         } else {
            this.c(com.duelsenjoyer.client.Lang.a(var2), true);
         }
      }));
   }

   private UUID p() {
      try {
         UUID var1 = this.minecraft.getUser().getProfileId();
         if (var1 != null) {
            return var1;
         }
      } catch (Throwable var2) {
      }

      return com.duelsenjoyer.client.util.account.AccountB.a().d();
   }

   private static void e(String var0) {
      try {
         com.duelsenjoyer.client.util.EntityUtil.a(var0);
      } catch (Throwable var2) {
      }
   }

   private static String a(Throwable var0) {
      while (var0.getCause() != null && var0.getCause() != var0) {
         var0 = var0.getCause();
      }

      return var0.getMessage() == null ? var0.getClass().getSimpleName() : var0.getMessage();
   }

   @Override
   public void onClose() {
      if (this.f_s != null && !this.f_s.f_e) {
         this.f_s.a();
      }

      this.f_s = null;
      super.onClose();
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      this.f_x = this.f_x - (int)Math.signum(var5);
      if (this.f_x < 0) {
         this.f_x = 0;
      }

      return true;
   }
}
