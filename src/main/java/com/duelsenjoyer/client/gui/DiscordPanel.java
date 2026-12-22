package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;

public final class DiscordPanel extends BaseGuiScreen {
   private static final float f_p = 640.0F;
   private static final float f_q = 400.0F;
   private static final float f_r = 178.0F;
   private static final int f_s = -1228219;
   private static final int f_t = -14441126;
   private static final int f_u = -1002958;
   private static final String f_v = "https://discord.com/developers/applications";
   private DiscordPanel.I_b f_w;
   private long f_x = System.currentTimeMillis();
   private final BaseGuiScreen.I_d f_y = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_z = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_c f_A = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_B = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_C = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_D = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_E = new BaseGuiScreen.I_c();
   private final float[][] f_F = new float[4][];
   private final BaseGuiScreen.I_c[] f_G = new BaseGuiScreen.I_c[4];
   private int f_H;
   private String f_I;
   private String f_J;
   private long f_K;
   private boolean f_L;
   private long f_M;
   private boolean f_N;
   private boolean f_O = true;
   private float f_P = 400.0F;

   private DiscordPanel(Screen var1) {
      super("Discord", var1);
      this.f_y.f_b = 24;
      this.f_y.f_c = var0 -> var0 >= 48 && var0 <= 57;
      this.f_z.f_b = 64;
      this.f_z.f_d = true;
      com.duelsenjoyer.client.module.social.Discord var2 = com.duelsenjoyer.client.module.social.Discord.w();
      this.f_y.a(var2 == null ? "" : var2.t());
      this.f_z.a(com.duelsenjoyer.client.util.discord.DiscordE.a().g());
      this.f_K = com.duelsenjoyer.client.util.discord.DiscordD.a().l().a();
      com.duelsenjoyer.client.util.discord.DiscordD var3 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      this.f_w = var3.c() != com.duelsenjoyer.client.util.discord.DiscordD.I_c.NO_APP_ID && var3.c() != com.duelsenjoyer.client.util.discord.DiscordD.I_c.BAD_APP_ID
         ? DiscordPanel.I_b.CALL
         : DiscordPanel.I_b.SETUP;
   }

   public static void a() {
      Minecraft var0 = Minecraft.getInstance();
      if (!(var0.gui.screen() instanceof DiscordPanel)) {
         var0.gui.setScreen(new DiscordPanel(var0.gui.screen()));
      }
   }

   @Override
   protected int b() {
      return 660;
   }

   @Override
   protected int c() {
      return 420;
   }

   private static com.duelsenjoyer.client.util.discord.DiscordD l() {
      return com.duelsenjoyer.client.util.discord.DiscordD.a();
   }

   private static int m() {
      return com.duelsenjoyer.client.module.social.Discord.y();
   }

   private static int n() {
      return Render2DUtil.a(m(), -1, 0.42F);
   }

   private void a(DiscordPanel.I_b var1) {
      if (var1 != this.f_w) {
         this.f_w = var1;
         this.f_x = System.currentTimeMillis();
         ClickGuiScreen.a("tab");
         if (var1 == DiscordPanel.I_b.CHANNELS) {
            l().C();
         }
      }
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      if (this.f_O) {
         com.duelsenjoyer.client.module.social.Discord var7 = com.duelsenjoyer.client.module.social.Discord.w();
         com.duelsenjoyer.client.setting.Setting var8 = var7 == null ? null : var7.settings.get("overlay-key");
         this.f_O = var8 != null && var8.get() instanceof Keybind var9 && var9.g();
      }

      com.duelsenjoyer.client.util.discord.DiscordD var20 = l();
      var20.m();
      com.duelsenjoyer.client.util.discord.DiscordD.I_b var21 = var20.l();
      if (var21.a() != this.f_K) {
         this.f_K = var21.a();
         if (!var21.b().isEmpty()) {
            this.b(com.duelsenjoyer.client.Lang.a(var21.b()), var21.c());
         }
      }

      if (this.f_L && this.f_i - this.f_M > 3000L) {
         this.f_L = false;
      }

      this.f_H = 0;
      float var22 = Math.round((this.f_d - 640.0F) / 2.0F);
      float var23 = Math.round((this.f_e - 400.0F) / 2.0F);
      float var11 = var22 + 640.0F;
      float var12 = var23 + 400.0F;
      this.a(var1, var22, var23, var11, var12, 178.0F);
      this.d(var1, var22, var23, var22 + 178.0F, var12);
      float var13 = var22 + 178.0F + 18.0F;
      float var14 = var11 - 18.0F;
      float var15 = Math.min(1.0F, (float)(this.f_i - this.f_x) / com.duelsenjoyer.client.theme.ThemeManager.a(260.0F));
      float var16 = Render2DUtil.b(var15);
      this.f(var1, var13, var23 + 15.0F, var14, var15);
      float var17 = (1.0F - var16) * 10.0F;
      float var18 = var23 + 64.0F + var17;
      float var19 = var12 - 16.0F + var17;
      switch (this.f_w) {
         case CALL:
            this.i(var1, var13, var18, var14, var19);
            break;
         case CHANNELS:
            this.l(var1, var13, var18, var14, var19);
            break;
         case SETTINGS:
            this.m(var1, var13, var18, var14, var19);
            break;
         case SETUP:
            this.o(var1, var13, var18, var14, var19);
      }

      if (var16 < 0.999F) {
         Render2DUtil.a(var1, var13 - 6.0F, var23 + 58.0F, var14 + 6.0F, var12 - 8.0F, Render2DUtil.a(j(), (1.0F - var16) * 0.9F));
      }
   }

   @Override
   protected float d() {
      float var1 = Math.round((this.f_e + 400.0F) / 2.0F) + 14.0F;
      return var1 > this.f_e - 12.0F ? this.f_e - 22.0F : var1;
   }

   private void a(float var1, float var2, float var3, float var4, BaseGuiScreen.I_c var5) {
      if (this.f_H < this.f_F.length) {
         this.f_F[this.f_H] = new float[]{var1, var2, var3, var4};
         this.f_G[this.f_H] = var5;
         this.f_H++;
      }
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      for (int var7 = 0; var7 < this.f_H; var7++) {
         float[] var8 = this.f_F[var7];
         if (var1 >= var8[0] && var1 < var8[2] && var3 >= var8[1] && var3 < var8[3]) {
            this.f_G[var7].a((float)(-var5 * 28.0));
            return true;
         }
      }

      return false;
   }

   public boolean keyReleased(KeyEvent var1) {
      this.f_O = false;
      return super.keyReleased(var1);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (this.f_j == null) {
         com.duelsenjoyer.client.module.social.Discord var2 = com.duelsenjoyer.client.module.social.Discord.w();
         if (var2 != null) {
            com.duelsenjoyer.client.setting.Setting var3 = var2.settings.get("overlay-key");
            if (var3 != null && var3.get() instanceof Keybind var4 && var4.a(true, var1.key())) {
               if (this.f_O) {
                  return true;
               }

               this.onClose();
               return true;
            }
         }
      }

      return super.keyPressed(var1);
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      float var7 = 28.0F;
      float var8 = var2 + 14.0F;
      float var9 = var3 + 15.0F;
      Render2DUtil.b(var1, var8 + var7 / 2.0F, var9 + var7 / 2.0F, var7, Render2DUtil.a(m(), 0.3F * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e())));
      Render2DUtil.a(var1, var8, var9, var8 + var7, var9 + var7, com.duelsenjoyer.client.theme.ThemeManager.b(8.5F), Render2DUtil.a(m(), 0.95F));
      Render2DUtil.a(var1, var8 + 2.0F, var9 + 1.0F, var8 + var7 - 2.0F, var9 + var7 * 0.5F, Render2DUtil.a(-1, 0.14F), 0);
      Render2DUtil.a(var1, var8, var9, var8 + var7, var9 + var7, com.duelsenjoyer.client.theme.ThemeManager.b(8.5F), 0.6F, Render2DUtil.a(-1, 0.22F));
      com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var8 + var7 / 2.0F, var9 + var7 / 2.0F - 1.5F, var7 * 0.58F, -1);
      this.b(var1, "Discord", var2 + 50.0F, var3 + 18.0F, g());
      com.duelsenjoyer.client.util.discord.DiscordD.I_c var10 = var6.c();
      int var11;
      String var12;
      switch (var10) {
         case CONNECTED:
            var11 = var6.i() ? -14441126 : m();
            var12 = var6.i() ? com.duelsenjoyer.client.Lang.a("Voice linked") : com.duelsenjoyer.client.Lang.a("Connected");
            break;
         case SEARCHING:
         case CONNECTING:
            var11 = -1002958;
            var12 = com.duelsenjoyer.client.Lang.a("Looking for Discord…");
            break;
         case OFF:
            var11 = Render2DUtil.a(h(), 0.8F);
            var12 = com.duelsenjoyer.client.Lang.a("Module off");
            break;
         default:
            var11 = -1228219;
            var12 = com.duelsenjoyer.client.Lang.a("Setup needed");
      }

      float var13 = 0.5F + 0.5F * (float)Math.sin(this.f_i / 380.0);
      Render2DUtil.b(var1, var2 + 52.5F, var3 + 34.0F, 5.0F + 2.0F * var13, Render2DUtil.a(var11, 0.35F + 0.25F * var13));
      Render2DUtil.a(var1, var2 + 52.5F, var3 + 34.0F, 2.4F, var11);
      this.a(var1, this.a(var12, var4 - var2 - 64.0F), var2 + 58.0F, var3 + 30.0F, h());
      DiscordPanel.I_b[] var14 = DiscordPanel.I_b.values();
      float var15 = 22.0F;
      float var16 = 3.0F;
      float[] var17 = new float[var14.length];
      float var18 = var3 + 60.0F;

      for (int var19 = 0; var19 < var14.length; var19++) {
         if (var14[var19] == DiscordPanel.I_b.SETUP) {
            Render2DUtil.a(var1, var2 + 16.0F, var18 + 3.0F, var4 - 16.0F, var18 + 3.6F, Render2DUtil.a(-1, 0.06F));
            var18 += 9.0F;
         }

         var17[var19] = var18;
         var18 += var15 + var16;
      }

      int var37 = this.f_w.ordinal();
      float var20 = this.a("navTop", var17[var37], 22.0F);
      float var21 = this.a("navBot", var17[var37] + var15, 14.0F);
      float var22 = Math.min(var20, var21 - 6.0F);
      float var23 = Math.max(var21, var22 + 6.0F);
      float var24 = var2 + 9.0F;
      float var25 = var4 - 9.0F;
      int var26 = m();
      Render2DUtil.b(var1, var24 + 18.0F, (var22 + var23) / 2.0F, 30.0F, Render2DUtil.a(var26, 0.18F * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e())));
      Render2DUtil.a(var1, var24, var22, var25, var23, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(var26, 0.24F));
      Render2DUtil.b(var1, var24 + 6.0F, var22 + 1.0F, var25 - 6.0F, var23 - 1.0F, Render2DUtil.a(var26, 0.1F), Render2DUtil.a(f(), 0.0F));
      Render2DUtil.a(var1, var24, var22, var25, var23, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), 0.6F, Render2DUtil.a(n(), 0.34F));
      Render2DUtil.b(var1, var24 + 1.0F, (var22 + var23) / 2.0F, 8.0F, Render2DUtil.a(var26, 0.55F));
      Render2DUtil.a(var1, var24, var22 + 5.0F, var24 + 2.0F, var23 - 5.0F, 1.0F, n());

      for (int var27 = 0; var27 < var14.length; var27++) {
         DiscordPanel.I_b var28 = var14[var27];
         boolean var29 = var28 == this.f_w;
         float var30 = var17[var27];
         boolean var31 = this.a(var24, var30, var25, var30 + var15);
         float var32 = this.a("nav" + var27, var31 && !var29);
         if (var32 > 0.01F) {
            Render2DUtil.a(var1, var24, var30, var25, var30 + var15, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(-1, 0.05F * var32));
         }

         float var33 = this.a("nava" + var27, var29);
         int var34 = var29 ? -1 : Render2DUtil.a(h(), g(), var32);
         float var35 = 2.0F * var32 + 1.0F * var33;
         this.a(var1, var28.icon, var24 + 10.0F + var35, var30 + (var15 - 12.0F) / 2.0F, 12.0F, var29 ? n() : var34);
         this.a(var1, this.a(com.duelsenjoyer.client.Lang.a(var28.label), var25 - var24 - 46.0F), var24 + 30.0F + var35, var30 + (var15 - 8.0F) / 2.0F, var34);
         if (var28 == DiscordPanel.I_b.CALL && var6.r() != null) {
            int var36 = var6.v().size();
            this.a(var1, String.valueOf(var36), var25 - 8.0F, var30 + var15 / 2.0F, var29);
         } else if (var28 == DiscordPanel.I_b.SETUP
            && (var10 == com.duelsenjoyer.client.util.discord.DiscordD.I_c.NO_APP_ID || var10 == com.duelsenjoyer.client.util.discord.DiscordD.I_c.BAD_APP_ID)) {
            Render2DUtil.b(var1, var25 - 12.0F, var30 + var15 / 2.0F, 6.0F, Render2DUtil.a(-1228219, 0.5F * var13));
            Render2DUtil.a(var1, var25 - 12.0F, var30 + var15 / 2.0F, 2.6F, -1228219);
         }

         DiscordPanel.I_b var38 = var28;
         this.a(var24, var30, var25, var30 + var15, () -> this.a(var38), null, null);
      }

      this.e(var1, var2 + 10.0F, var5 - 12.0F - 112.0F, var4 - 10.0F, var5 - 12.0F);
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, boolean var5) {
      float var6 = Math.max(14.0F, this.b(var2) + 8.0F);
      Render2DUtil.a(var1, var3 - var6, var4 - 5.5F, var3, var4 + 5.5F, 5.5F, Render2DUtil.a(var5 ? -1 : m(), var5 ? 0.22F : 0.2F));
      this.a(var1, var2, var3 - var6 + (var6 - this.b(var2)) / 2.0F, var4 - 4.0F, var5 ? -1 : n());
   }

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      Render2DUtil.a(var1, var2, var3, var4, var5, com.duelsenjoyer.client.theme.ThemeManager.b(11.0F), Render2DUtil.a(-16777216, 0.2F));
      Render2DUtil.a(var1, var2, var3, var4, var5, com.duelsenjoyer.client.theme.ThemeManager.b(11.0F), 0.6F, Render2DUtil.a(-1, 0.07F));
      com.duelsenjoyer.client.util.discord.DiscordF.I_e var7 = var6.g();
      boolean var8 = var6.e();
      float var9 = 12.0F;
      float var10 = var2 + 10.0F + var9;
      float var11 = var3 + 10.0F + var9;
      if (var8) {
         float var12 = (float)(this.f_i % 1800L) / 1800.0F;
         Render2DUtil.b(var1, var10, var11, var9 + 1.5F + 6.0F * var12, 0.9F, Render2DUtil.a(var6.i() ? -14441126 : m(), 0.55F * (1.0F - var12)));
      }

      String var26 = var7 == null ? "?" : var7.b();
      String var13 = var7 != null
         ? var7.a()
         : (com.duelsenjoyer.client.util.discord.DiscordE.a().f().isEmpty() ? com.duelsenjoyer.client.Lang.a("Not connected") : com.duelsenjoyer.client.util.discord.DiscordE.a().f());
      boolean var14 = var7 != null && var6.e(var7.b());
      this.a(var1, var26, var13, var10, var11, var9, this.a("dockTalk", var14), var8);
      int var15 = !var8 ? Render2DUtil.a(h(), 0.9F) : (!var6.q().e() && !var6.q().d() ? -14441126 : -1228219);
      Render2DUtil.a(var1, var10 + var9 * 0.72F, var11 + var9 * 0.72F, 4.2F, Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_e | 0xFF000000, 1.0F));
      Render2DUtil.a(var1, var10 + var9 * 0.72F, var11 + var9 * 0.72F, 2.8F, var15);
      float var16 = var10 + var9 + 8.0F;
      float var17 = var4 - var16 - 8.0F;
      this.b(var1, this.b(var13, var17), var16, var11 - 9.0F, g());
      int var19 = h();
      String var18;
      if (!var8) {
         var18 = com.duelsenjoyer.client.Lang.a("Discord offline");
      } else if (!var6.i()) {
         var18 = com.duelsenjoyer.client.Lang.a("Presence only");
      } else if (var6.r() != null) {
         var18 = var6.r().m_d();
         var19 = Render2DUtil.a(-14441126, -1, 0.25F);
      } else {
         var18 = com.duelsenjoyer.client.Lang.a("Not in a call");
      }

      this.a(var1, this.a(var18, var17), var16, var11 + 3.0F, var19);
      boolean var20 = var6.p();
      com.duelsenjoyer.client.util.discord.DiscordF.I_d var21 = var6.q();
      float var22 = var3 + 64.0F;
      float var23 = 19.0F;
      float var24 = var2 + (var4 - var2) * 0.28F;
      float var25 = var2 + (var4 - var2) * 0.72F;
      this.a(
         var1,
         "mute",
         var24,
         var22,
         var23,
         var21.d() || var21.e(),
         var20,
         false,
         var21.d() ? com.duelsenjoyer.client.Lang.a("Unmute") : com.duelsenjoyer.client.Lang.a("Mute"),
         () -> {
            boolean var2x = var6.w();
            this.a(var2x);
            this.c("mutepop", 1.0F);
         }
      );
      this.a(
         var1,
         "deaf",
         var25,
         var22,
         var23,
         var21.e(),
         var20,
         true,
         var21.e() ? com.duelsenjoyer.client.Lang.a("Undeafen") : com.duelsenjoyer.client.Lang.a("Deafen"),
         () -> {
            boolean var2x = var6.x();
            this.a(var2x);
            this.c("deafpop", 1.0F);
         }
      );
   }

   private void a(boolean var1) {
      com.duelsenjoyer.client.module.social.Discord var2 = com.duelsenjoyer.client.module.social.Discord.w();
      if (var2 == null || var2.v()) {
         ClickGuiScreen.a(var1 ? "off" : "on", var1 ? 0.9F : 1.1F, 1.0F);
      }
   }

   private void a(
      GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, boolean var6, boolean var7, boolean var8, String var9, Runnable var10
   ) {
      boolean var11 = this.a(var3 - var5, var4 - var5, var3 + var5, var4 + var5 + 16.0F);
      float var12 = this.a(var2 + "h", var11 && var7);
      float var13 = this.a(var2 + "o", var6 ? 1.0F : 0.0F, 11.0F);
      float var14 = this.a(var2 + "p", var11 && this.b(var3 - var5, var4 - var5, var3 + var5, var4 + var5 + 16.0F) ? 1.0F : 0.0F, 30.0F);
      float var15 = this.a(var2 + "pop", 0.0F, 6.0F);
      float var16 = var7 ? 1.0F : 0.42F;
      float var17 = 1.0F - 0.07F * var14 + 0.1F * (float)Math.sin(Math.min(1.0F, var15) * 3.141592653589793) + 0.03F * var12;
      float var18 = var5 * var17;
      float var19 = -1.2F * var12 * (1.0F - var14);
      float var20 = var4 + var19;
      int var21 = m();
      if (var13 > 0.01F) {
         float var22 = 0.82F + 0.18F * (float)Math.sin(this.f_i / 300.0);
         Render2DUtil.b(var1, var3, var20, var18 * 2.1F, Render2DUtil.a(-1228219, 0.32F * var13 * var22 * var16));
         float var23 = (float)(this.f_i % 1500L) / 1500.0F;
         Render2DUtil.b(var1, var3, var20, var18 + 2.0F + 7.0F * var23, 1.0F, Render2DUtil.a(-1228219, 0.45F * (1.0F - var23) * var13 * var16));
      }

      if (var12 > 0.01F && var13 < 0.99F) {
         Render2DUtil.b(var1, var3, var20, var18 * 1.9F, Render2DUtil.a(var21, 0.22F * var12 * (1.0F - var13)));
      }

      int var32 = Render2DUtil.a(Render2DUtil.a(-1, var21, 0.35F * var12), 0.07F + 0.08F * var12);
      int var33 = Render2DUtil.a(Render2DUtil.a(-1228219, -1, 0.06F * var12), 0.92F);
      int var24 = Render2DUtil.a(var32, var33, var13);
      Render2DUtil.a(var1, var3, var20, var18, Render2DUtil.b(var24, var16));
      Render2DUtil.b(var1, var3 - var18 * 0.25F, var20 - var18 * 0.45F, var18 * 0.9F, Render2DUtil.a(-1, (0.06F + 0.05F * var12) * var16));
      Render2DUtil.b(var1, var3, var20, var18, 0.7F, Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, var21, var12), -1, var13), (0.12F + 0.35F * var12 + 0.2F * var13) * var16));
      int var25 = Render2DUtil.b(Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(g(), h(), 0.2F), g(), var12), -1, var13), var16);
      float var26 = var18 * 0.98F;
      if (var8) {
         com.duelsenjoyer.client.util.discord.DiscordI.b(var1, var3, var20, var26, var25, 0.0F, var25);
      } else {
         com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var3, var20, var26, var25, 0.0F, var25);
      }

      if (var13 > 0.01F) {
         float var27 = var3 - var26 * 0.4F;
         float var28 = var20 - var26 * 0.4F;
         float var29 = var27 + var26 * 0.8F * var13;
         float var30 = var28 + var26 * 0.8F * var13;
         float var31 = Math.max(0.8F, var26 * 0.085F);
         Render2DUtil.b(var1, var27 + 1.0F, var28 - 0.6F, var29 + 1.0F, var30 - 0.6F, var31 * 1.9F, Render2DUtil.b(Render2DUtil.a(var32 | 0xFF000000, -1228219, var13), var16));
         Render2DUtil.b(var1, var27, var28, var29, var30, var31 * 1.25F, Render2DUtil.b(-1, var16));
      }

      int var34 = Render2DUtil.b(Render2DUtil.a(Render2DUtil.a(h(), g(), var12), Render2DUtil.a(-1228219, -1, 0.35F), var13), var16);
      String var35 = this.a(var9, var5 * 2.0F + 22.0F);
      this.a(var1, var35, var3 - this.b(var35) / 2.0F, var4 + var5 + 5.0F, var34);
      this.a(var3 - var5 - 4.0F, var4 - var5, var3 + var5 + 4.0F, var4 + var5 + 16.0F, var7 ? var10 : () -> this.o(), null, null);
   }

   private void o() {
      com.duelsenjoyer.client.util.discord.DiscordD var1 = l();
      if (!var1.e()) {
         this.b(com.duelsenjoyer.client.Lang.a("Discord is not connected."), true);
      } else if (!var1.i()) {
         this.b(com.duelsenjoyer.client.Lang.a("Link Discord first (Call page)."), true);
         this.a(DiscordPanel.I_b.CALL);
      } else {
         this.b(com.duelsenjoyer.client.Lang.a("Loading your voice settings…"), false);
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, String var3, float var4, float var5, float var6, float var7, boolean var8) {
      int var9 = com.duelsenjoyer.client.module.social.Discord.c(var2);
      if (!var8) {
         var9 = Render2DUtil.a(var9, -12961212, 0.6F);
      }

      if (var7 > 0.01F) {
         Render2DUtil.b(var1, var4, var5, var6 * 2.3F, Render2DUtil.a(-14441126, 0.45F * var7));
      }

      Render2DUtil.a(var1, var4, var5, var6, var9);
      Render2DUtil.b(var1, var4 - var6 * 0.3F, var5 - var6 * 0.45F, var6 * 0.95F, Render2DUtil.a(-1, 0.13F));
      String var10 = com.duelsenjoyer.client.module.social.Discord.b(var3);
      this.b(var1, var10, var4 - this.c(var10) / 2.0F, var5 - 4.0F, -1);
      if (var7 > 0.01F) {
         float var11 = 0.6F * (float)Math.sin(this.f_i / 110.0) * var7;
         Render2DUtil.b(var1, var4, var5, var6 + 2.2F + var11, 1.5F, Render2DUtil.a(-14441126, var7));
      }
   }

   private void f(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = var5 < 1.0F ? (float)Math.sin(3.141592653589793 * var5) * (1.0F - var5) : 0.0F;
      this.a(var1, this.f_w.icon, var2, var3, 28.0F, (float)var6);
      float var7 = var4 - 28.0F;
      String var8 = com.duelsenjoyer.client.Lang.a(this.f_w.label);
      this.c(var1, var8, var2 + 38.0F, var3 + 1.0F, g());
      this.a(var1, this.a(this.p(), var7 - var2 - 42.0F), var2 + 38.0F, var3 + 18.0F, h());
      this.a(var1, var4 - 20.0F, var3 + 4.0F, 20.0F, this::onClose);
      this.a(var1, var2, var4, var3 + 37.0F);
   }

   private String p() {
      com.duelsenjoyer.client.util.discord.DiscordD var1 = l();

      return switch (this.f_w) {
         case CALL -> var1.r() != null
            ? com.duelsenjoyer.client.Lang.a("Your voice call, live")
            : com.duelsenjoyer.client.Lang.a("Mute, deafen and see who is talking");
         case CHANNELS -> com.duelsenjoyer.client.Lang.a("Join a voice channel without leaving the game");
         case SETTINGS -> com.duelsenjoyer.client.Lang.a("Voice processing and your profile status");
         case SETUP -> com.duelsenjoyer.client.Lang.a("One-time setup in the Discord Developer Portal");
      };
   }

   private boolean g(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      com.duelsenjoyer.client.util.discord.DiscordD.I_c var7 = var6.c();
      com.duelsenjoyer.client.module.social.Discord var8 = com.duelsenjoyer.client.module.social.Discord.w();
      float var9 = (var2 + var4) / 2.0F;
      float var10 = (var3 + var5) / 2.0F - 20.0F;
      switch (var7) {
         case SEARCHING:
         case CONNECTING:
            this.a(var1, var9, var10 - 18.0F);
            String var16 = var6.d();
            this.a(
               var1,
               com.duelsenjoyer.client.Lang.a("Looking for Discord…"),
               com.duelsenjoyer.client.Lang.a("Start the Discord desktop app on this PC (the browser version cannot connect). The client keeps trying."),
               var9,
               var10 + 22.0F,
               var4 - var2 - 60.0F
            );
            if (!var16.isEmpty()) {
               String var12 = this.a(com.duelsenjoyer.client.Lang.a(var16), var4 - var2 - 60.0F);
               this.a(var1, var12, var9 - this.b(var12) / 2.0F, var10 + 62.0F, Render2DUtil.a(h(), 0.8F));
            }

            return true;
         case OFF:
            this.a(var1, var9, var10 - 18.0F, 0);
            this.a(
               var1,
               com.duelsenjoyer.client.Lang.a("The Discord module is off"),
               com.duelsenjoyer.client.Lang.a("Turn it on to connect to the Discord app on this PC."),
               var9,
               var10 + 22.0F,
               var4 - var2 - 60.0F
            );
            float var15 = 120.0F;
            this.a(var1, var9 - var15 / 2.0F, var10 + 54.0F, var15, 22.0F, "power", com.duelsenjoyer.client.Lang.a("Turn on"), 1, var8 != null, () -> {
               if (var8 != null) {
                  var8.enable();
               }
            });
            return true;
         case NO_APP_ID:
         case BAD_APP_ID:
            this.a(var1, var9, var10 - 18.0F, 0);
            this.a(
               var1,
               com.duelsenjoyer.client.Lang.a("Set up Discord first"),
               var7 == com.duelsenjoyer.client.util.discord.DiscordD.I_c.BAD_APP_ID
                  ? com.duelsenjoyer.client.Lang.a("The App ID must be the long number from the Developer Portal.")
                  : com.duelsenjoyer.client.Lang.a("Discord needs an Application ID. It takes two minutes."),
               var9,
               var10 + 22.0F,
               var4 - var2 - 60.0F
            );
            float var14 = 120.0F;
            this.a(
               var1,
               var9 - var14 / 2.0F,
               var10 + 54.0F,
               var14,
               22.0F,
               "wrench",
               com.duelsenjoyer.client.Lang.a("Open setup"),
               1,
               true,
               () -> this.a(DiscordPanel.I_b.SETUP)
            );
            return true;
         case REJECTED:
            this.a(var1, var9, var10 - 18.0F, 2);
            this.a(var1, com.duelsenjoyer.client.Lang.a("Discord rejected the connection"), var6.d(), var9, var10 + 22.0F, var4 - var2 - 60.0F);
            float var13 = 130.0F;
            this.a(
               var1,
               var9 - var13 / 2.0F,
               var10 + 58.0F,
               var13,
               22.0F,
               "wrench",
               com.duelsenjoyer.client.Lang.a("Check the App ID"),
               1,
               true,
               () -> this.a(DiscordPanel.I_b.SETUP)
            );
            return true;
         default:
            if (!var6.i()) {
               this.h(var1, var2, var3, var4, var5);
               return true;
            } else if (!var6.p()) {
               this.b(var1, var9, var10, 10.0F);
               String var11 = com.duelsenjoyer.client.Lang.a("Loading your voice settings…");
               this.a(var1, var11, var9 - this.b(var11) / 2.0F, var10 + 18.0F, h());
               return true;
            } else {
               return false;
            }
      }
   }

   private void h(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      float var7 = (var2 + var4) / 2.0F;
      float var8 = var3 + 58.0F;
      com.duelsenjoyer.client.util.discord.DiscordD.I_a var9 = var6.h();
      boolean var10 = var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.WAITING_USER
         || var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.EXCHANGING
         || var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.AUTHENTICATING;
      if (var10) {
         this.b(var1, var7, var8, 22.0F);
         com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var7, var8 - 1.5F, 20.0F, n());
      } else {
         this.a(var1, var7, var8, var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.FAILED ? 2 : 1);
      }

      String var11;
      String var12;
      if (var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.WAITING_USER) {
         var11 = com.duelsenjoyer.client.Lang.a("Check Discord");
         var12 = com.duelsenjoyer.client.Lang.a("Discord opened a window: click Authorize there. This screen continues by itself.");
      } else if (var10) {
         var11 = com.duelsenjoyer.client.Lang.a("Linking…");
         var12 = com.duelsenjoyer.client.Lang.a("Exchanging the code with Discord.");
      } else if (var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.FAILED) {
         var11 = com.duelsenjoyer.client.Lang.a("Linking did not work");
         var12 = var6.j();
      } else {
         var11 = com.duelsenjoyer.client.Lang.a("Link your Discord");
         var12 = com.duelsenjoyer.client.Lang.a("Mute, deafen, change volumes and see who is talking without alt-tabbing. Discord asks you once to allow it.");
      }

      float var13 = this.a(var1, var11, var12, var7, var8 + 40.0F, Math.min(360.0F, var4 - var2 - 40.0F));
      float var14 = 150.0F;
      this.a(
         var1,
         var7 - var14 / 2.0F,
         var13 + 10.0F,
         var14,
         24.0F,
         "key",
         var9 == com.duelsenjoyer.client.util.discord.DiscordD.I_a.FAILED ? com.duelsenjoyer.client.Lang.a("Try again") : com.duelsenjoyer.client.Lang.a("Link Discord"),
         1,
         !var10 && var6.e(),
         var6::n
      );
      float var15 = var13 + 46.0F;

      for (String var18 : this.a(
         com.duelsenjoyer.client.Lang.a(
            "Discord only lets the app's owner and up to 50 App Testers (Developer Portal) use voice control. Rich Presence works for everyone."
         ),
         Math.min(380.0F, var4 - var2 - 40.0F),
         3
      )) {
         this.a(var1, var18, var7 - this.b(var18) / 2.0F, var15, Render2DUtil.a(h(), 0.85F));
         var15 += 10.0F;
      }

      String var19 = com.duelsenjoyer.client.Lang.a("Setup steps");
      float var20 = this.b(var19) + 16.0F;
      this.a(var1, var7 - var20 / 2.0F, var15 + 6.0F, var20, 16.0F, var19, false, () -> this.a(DiscordPanel.I_b.SETUP));
   }

   private float a(GuiGraphicsExtractor var1, String var2, String var3, float var4, float var5, float var6) {
      String var7 = this.b(var2, var6);
      this.b(var1, var7, var4 - this.c(var7) / 2.0F, var5, g());
      float var8 = var5 + 14.0F;

      for (String var10 : this.a(var3 == null ? "" : var3, var6, 4)) {
         this.a(var1, var10, var4 - this.b(var10) / 2.0F, var8, h());
         var8 += 10.0F;
      }

      return var8;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, int var4) {
      float var5 = 20.0F;
      float var6 = 0.85F + 0.15F * (float)Math.sin(this.f_i / 700.0);
      int var7 = var4 == 2 ? -1228219 : m();
      Render2DUtil.b(var1, var2, var3, var5 * 2.6F, Render2DUtil.a(var7, 0.26F * var6 * Math.max(0.4F, com.duelsenjoyer.client.theme.ThemeManager.e())));
      Render2DUtil.a(var1, var2, var3, var5, Render2DUtil.a(var7, 0.92F));
      Render2DUtil.b(var1, var2 - var5 * 0.3F, var3 - var5 * 0.5F, var5, Render2DUtil.a(-1, 0.12F));
      Render2DUtil.b(var1, var2, var3, var5, 0.7F, Render2DUtil.a(-1, 0.25F));
      if (var4 == 2) {
         this.a(var1, "alert", var2 - 10.0F, var3 - 10.0F, 20.0F, -1);
      } else {
         com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var2, var3 - 1.5F, var5 * 1.05F, -1);
      }

      if (var4 == 1) {
         float var8 = (float)(this.f_i / 900.0 % 6.283185307179586);

         for (int var9 = 0; var9 < 3; var9++) {
            float var10 = var8 + var9 * 2.094F;
            float var11 = var2 + (float)Math.cos(var10) * (var5 + 9.0F);
            float var12 = var3 + (float)Math.sin(var10) * (var5 + 9.0F);
            Render2DUtil.a(var1, var11, var12, 1.6F, Render2DUtil.a(n(), 0.7F));
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3) {
      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = (float)((this.f_i + var4 * 600L) % 1800L) / 1800.0F;
         Render2DUtil.b(var1, var2, var3, 10.0F + 22.0F * var5, 1.0F, Render2DUtil.a(-1002958, 0.55F * (1.0F - var5)));
      }

      Render2DUtil.b(var1, var2, var3, 26.0F, Render2DUtil.a(-1002958, 0.18F));
      Render2DUtil.a(var1, var2, var3, 12.0F, Render2DUtil.a(-1002958, 0.9F));
      com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var2, var3 - 1.0F, 13.0F, -1);
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = (float)(this.f_i % 100000L) / 160.0F;
      Render2DUtil.b(var1, var2, var3, var4, 1.6F, Render2DUtil.a(-1, 0.08F));
      Render2DUtil.b(var1, var2, var3, var4, var5, 1.9F + 0.7F * (float)Math.sin(this.f_i / 400.0), 1.8F, n());
   }

   private void i(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      if (!this.g(var1, var2, var3, var4, var5)) {
         com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
         com.duelsenjoyer.client.util.discord.DiscordF.I_a var7 = var6.r();
         float var8 = 158.0F;
         float var9 = var4 - var8 - 12.0F;
         if (var7 == null) {
            float var10 = (var2 + var9) / 2.0F;
            float var11 = (var3 + var5) / 2.0F - 26.0F;
            Render2DUtil.b(var1, var10, var11, 40.0F, Render2DUtil.a(m(), 0.14F));
            com.duelsenjoyer.client.util.discord.DiscordI.b(var1, var10, var11, 34.0F, Render2DUtil.a(n(), 0.85F), 0.0F, 0);
            float var12 = this.a(
               var1,
               com.duelsenjoyer.client.Lang.a("You are not in a voice channel"),
               com.duelsenjoyer.client.Lang.a("Pick a server and a channel to join."),
               var10,
               var11 + 28.0F,
               var9 - var2 - 30.0F
            );
            float var13 = 130.0F;
            this.a(
               var1,
               var10 - var13 / 2.0F,
               var12 + 8.0F,
               var13,
               22.0F,
               "list",
               com.duelsenjoyer.client.Lang.a("Browse channels"),
               1,
               true,
               () -> this.a(DiscordPanel.I_b.CHANNELS)
            );
         } else {
            float var14 = this.a(var1, var7, var2, var3, var9);
            this.j(var1, var2, var14 + 10.0F, var9, var5);
         }

         this.k(var1, var4 - var8, var3, var4, var5);
      }
   }

   private float a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.discord.DiscordF.I_a var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      float var7 = 46.0F;
      float var8 = var4 + var7;
      Render2DUtil.a(var1, var3, var4, var5, var8, com.duelsenjoyer.client.theme.ThemeManager.b(11.0F), Render2DUtil.a(m(), 0.12F));
      Render2DUtil.b(var1, var3 + 1.0F, var4 + 1.0F, var5 - 1.0F, var8 - 1.0F, Render2DUtil.a(m(), 0.1F), 0);
      Render2DUtil.a(var1, var3, var4, var5, var8, com.duelsenjoyer.client.theme.ThemeManager.b(11.0F), 0.6F, Render2DUtil.a(n(), 0.28F));
      float var9 = 30.0F;
      float var10 = var3 + 8.0F;
      float var11 = var4 + 8.0F;
      Render2DUtil.a(var1, var10, var11, var10 + var9, var11 + var9, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(m(), 0.85F));
      int var12 = 0;

      for (com.duelsenjoyer.client.util.discord.DiscordF.I_c var14 : var6.v()) {
         if (var6.e(var14.m_c())) {
            var12++;
         }
      }

      float var27 = this.a("chanLvl", Math.min(1.0F, var12 / 2.0F), 8.0F);
      com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var10 + var9 / 2.0F + 1.0F, var11 + var9 / 2.0F, var9 * 0.62F, -1, 0.25F + 0.75F * var27);
      float var28 = 62.0F;
      float var15 = var10 + var9 + 9.0F;
      float var16 = var5 - var15 - var28 - 60.0F;
      this.b(var1, this.b(var2.m_d(), var16), var15, var4 + 11.0F, g());
      String var17 = var6.t();
      String var18 = !var17.isEmpty() && !var17.equals("VOICE_CONNECTED") ? e(var17) : com.duelsenjoyer.client.Lang.a("Voice connected");
      String var19 = var6.s();
      String var20 = var19.isEmpty() ? var18 : var19 + "  ·  " + var18;
      boolean var21 = var17.isEmpty() || var17.equals("VOICE_CONNECTED");
      Render2DUtil.a(var1, var15 + 2.5F, var4 + 28.5F, 2.4F, var21 ? -14441126 : -1002958);
      this.a(var1, this.a(var20, var16 - 8.0F), var15 + 8.0F, var4 + 25.0F, var21 ? Render2DUtil.a(-14441126, -1, 0.35F) : -1002958);
      int var22 = var6.u();
      int var23 = var22 < 0 ? 0 : (var22 < 60 ? 4 : (var22 < 120 ? 3 : (var22 < 250 ? 2 : 1)));
      int var24 = var23 >= 3 ? -14441126 : (var23 == 2 ? -1002958 : -1228219);
      float var25 = var5 - var28 - 52.0F;
      com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var25, var4 + 14.0F, 11.0F, var23, var24, Render2DUtil.a(-1, 0.15F));
      String var26 = var22 < 0 ? "–" : var22 + " ms";
      this.a(var1, var26, var25 + 17.0F, var4 + 15.5F, h());
      if (this.a(var25, var4 + 10.0F, var25 + 48.0F, var4 + 30.0F)) {
         this.d(com.duelsenjoyer.client.Lang.a("Average ping to the Discord voice server"));
      }

      this.a(var1, var5 - var28 - 8.0F, var4 + 12.0F, var28, 22.0F, "window-exit", com.duelsenjoyer.client.Lang.a("Leave"), 2, true, () -> {
         var6.y();
         ClickGuiScreen.a("close");
      });
      return var8;
   }

   private static String e(String var0) {
      String var1 = var0.replace('_', ' ').toLowerCase();
      return var1.isEmpty() ? "" : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   private void j(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      List<com.duelsenjoyer.client.util.discord.DiscordF.I_c> var7 = var6.v();
      this.a(var1, com.duelsenjoyer.client.Lang.a("In the channel"), var7.size(), var2, var3);
      float var8 = var3 + 16.0F;
      float var9 = 32.0F;
      float var10 = 34.0F;
      float var11 = 0.0F;

      for (com.duelsenjoyer.client.util.discord.DiscordF.I_c var13 : var7) {
         var11 += var9 + var10 * this.a("exp" + var13.m_c(), var13.m_c().equals(this.f_I)) + 3.0F;
      }

      float var18 = this.f_A.a(var11 - (var5 - var8), this.f_h);
      this.a(var2, var8, var4, var5, this.f_A);
      this.a(var1, var2 - 2.0F, var8, var4 + 2.0F, var5);
      float var19 = var8 - var18;

      for (com.duelsenjoyer.client.util.discord.DiscordF.I_c var15 : var7) {
         float var16 = this.a("exp" + var15.m_c(), var15.m_c().equals(this.f_I));
         float var17 = var9 + var10 * var16;
         if (var19 + var17 > var8 - 2.0F && var19 < var5 + 2.0F) {
            this.a(var1, var15, var2, var19, var4 - 6.0F, var9, var17, var16);
         }

         var19 += var17 + 3.0F;
      }

      this.a(var1);
      this.a(var1, this.f_A, var4 - 2.0F, var8, var5, (float)var11);
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.discord.DiscordF.I_c var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      com.duelsenjoyer.client.util.discord.DiscordD var9 = l();
      boolean var10 = var9.f(var2.m_c());
      boolean var11 = var9.e(var2.m_c());
      float var12 = this.a("talk" + var2.m_c(), var11 ? 1.0F : 0.0F, var11 ? 20.0F : 5.0F);
      boolean var13 = this.a(var3, var4, var5, var4 + var6);
      float var14 = this.a("row" + var2.m_c(), var13 || var8 > 0.5F);
      int var15 = Render2DUtil.a(Render2DUtil.a(-1, -14441126, 0.5F * var12), 0.035F + 0.04F * var14 + 0.04F * var12);
      Render2DUtil.a(var1, var3, var4, var5, var4 + var7, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), var15);
      Render2DUtil.a(
         var1,
         var3,
         var4,
         var5,
         var4 + var7,
         com.duelsenjoyer.client.theme.ThemeManager.b(9.0F),
         0.6F,
         Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, m(), var14), -14441126, var12), 0.06F + 0.25F * var14 + 0.35F * var12)
      );
      float var16 = 10.0F;
      float var17 = var3 + 8.0F + var16;
      float var18 = var4 + var6 / 2.0F;
      this.a(var1, var2.m_c(), var2.m_d(), var17, var18, var16, var12, true);
      float var19 = var17 + var16 + 9.0F;
      float var20 = var5 - 10.0F;
      int var21 = -1228219;
      if (var2.m_b()) {
         com.duelsenjoyer.client.util.discord.DiscordI.b(var1, var20 - 5.0F, var18, 10.0F, var21, 1.0F, var21);
         var20 -= 15.0F;
      }

      if (var2.m_a()) {
         com.duelsenjoyer.client.util.discord.DiscordI.a(
            var1, var20 - 5.0F, var18, 10.0F, var2.k() && !var2.f() ? -1002958 : var21, 1.0F, var2.k() && !var2.f() ? -1002958 : var21
         );
         var20 -= 15.0F;
      }

      if (!var10 && var2.l() != 100) {
         String var22 = var2.l() + "%";
         this.a(var1, var22, var20 - this.b(var22) - 2.0F, var18 - 4.0F, h());
         var20 -= this.b(var22) + 8.0F;
      }

      this.b(var1, this.b(var2.m_d(), var20 - var19 - 4.0F), var19, var18 - 9.0F, Render2DUtil.a(g(), -1, var12));
      int var23 = h();
      String var26;
      if (var11) {
         var26 = com.duelsenjoyer.client.Lang.a("Speaking");
         var23 = Render2DUtil.a(-14441126, -1, 0.3F);
      } else if (var10) {
         var26 = com.duelsenjoyer.client.Lang.a("You");
      } else if (var2.k()) {
         var26 = com.duelsenjoyer.client.Lang.a("Muted for you");
         var23 = -1002958;
      } else if (var2.m_b()) {
         var26 = com.duelsenjoyer.client.Lang.a("Deafened");
      } else if (var2.m_a()) {
         var26 = com.duelsenjoyer.client.Lang.a("Muted");
      } else {
         var26 = var2.e() ? com.duelsenjoyer.client.Lang.a("Bot") : com.duelsenjoyer.client.Lang.a("Listening");
      }

      this.a(var1, this.a(var26, var20 - var19 - 4.0F), var19, var18 + 2.0F, var23);
      if (!var10) {
         this.a(var3, var4, var5, var4 + var6, () -> this.f_I = var2.m_c().equals(this.f_I) ? null : var2.m_c(), null, null);
         if (var13 && var8 < 0.5F) {
            this.d(com.duelsenjoyer.client.Lang.a("Click for volume and mute"));
         }
      }

      if (var8 > 0.55F) {
         float var24 = var4 + var6;
         Render2DUtil.a(var1, var3 + 10.0F, var24, var5 - 10.0F, var24 + 0.6F, Render2DUtil.a(-1, 0.06F));
         float var25 = 90.0F;
         this.a(
            var1,
            var3 + 12.0F,
            var24 + 6.0F,
            var5 - var3 - 36.0F - var25,
            "Volume",
            var2.l(),
            0.0,
            200.0,
            0,
            "%",
            var2x -> var9.a(var2.m_c(), (int)Math.round(var2x)),
            100.0
         );
         this.a(
            var1,
            var5 - 12.0F - var25,
            var24 + 9.0F,
            var25,
            16.0F,
            var2.k() ? com.duelsenjoyer.client.Lang.a("Unmute for me") : com.duelsenjoyer.client.Lang.a("Mute for me"),
            var2.k(),
            () -> var9.b(var2.m_c(), !var2.k())
         );
      }
   }

   private void k(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      com.duelsenjoyer.client.util.discord.DiscordF.I_d var7 = var6.q();
      this.c(var1, var2, var3, var4, var5);
      float var8 = var2 + 10.0F;
      float var9 = var4 - 10.0F;
      float var10 = var9 - var8;
      float var11 = var3 + 10.0F;
      this.a(var1, "Your audio", var8, var11);
      var11 += 18.0F;
      com.duelsenjoyer.client.util.discord.DiscordF.I_e var12 = var6.g();
      float var13 = this.a("meLvl", var12 != null && var6.e(var12.b()) && !var7.d() ? 1.0F : 0.0F, 10.0F);
      com.duelsenjoyer.client.util.discord.DiscordI.a(
         var1, var8 + 5.0F, var11 + 4.0F, 10.0F, var7.d() ? -1228219 : Render2DUtil.a(h(), -14441126, var13), var7.d() ? 1.0F : 0.0F, -1228219
      );
      float var14 = var8 + 14.0F;
      byte var15 = 12;
      float var16 = (var9 - var14) / var15;

      for (int var17 = 0; var17 < var15; var17++) {
         float var18 = (var17 + 1.0F) / var15;
         float var19 = 0.75F + 0.25F * (float)Math.sin(this.f_i / 90.0 + var17 * 0.9);
         boolean var20 = var13 * var19 >= var18 * 0.9F;
         int var21 = var20 ? (var18 > 0.8F ? -1002958 : -14441126) : Render2DUtil.a(-1, 0.08F);
         Render2DUtil.a(var1, var14 + var17 * var16 + 0.6F, var11 + 1.0F, var14 + (var17 + 1) * var16 - 0.6F, var11 + 7.0F, 1.2F, var21);
      }

      var11 += 16.0F;
      this.a(var1, var8, var11, var10, "Input volume", var7.b(), 0.0, 100.0, 0, "%", var1x -> var6.a((int)Math.round(var1x)), 100.0);
      var11 += 28.0F;
      this.a(var1, var8, var11, var10, "Output volume", var7.c(), 0.0, 200.0, 0, "%", var1x -> var6.b((int)Math.round(var1x)), 100.0);
      var11 += 32.0F;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Input mode"), var8, var11, Render2DUtil.a(g(), h(), 0.25F));
      var11 += 12.0F;
      this.a(
         var1,
         "mode",
         var8,
         var11,
         var10,
         18.0F,
         new String[]{com.duelsenjoyer.client.Lang.a("Voice"), com.duelsenjoyer.client.Lang.a("Push to talk")},
         var7.a() ? 1 : 0,
         var1x -> var6.d(var1x == 1)
      );
      var11 += 26.0F;
      String var28 = var7.a()
         ? com.duelsenjoyer.client.Lang.a("Your push-to-talk key is set in Discord.")
         : com.duelsenjoyer.client.Lang.a("Discord sends your voice when you talk.");

      for (String var31 : this.a(var28, var10, 2)) {
         this.a(var1, var31, var8, var11, Render2DUtil.a(h(), 0.85F));
         var11 += 10.0F;
      }

      float var30 = var5 - 30.0F;
      if (var30 > var11 + 4.0F) {
         String var32 = this.f_L ? com.duelsenjoyer.client.Lang.a("Click again to unlink") : com.duelsenjoyer.client.Lang.a("Unlink Discord");
         this.a(var1, var8, var30, var10, 20.0F, "trash", var32, this.f_L ? 2 : 0, true, () -> {
            if (this.f_L) {
               this.f_L = false;
               var6.o();
            } else {
               this.f_L = true;
               this.f_M = System.currentTimeMillis();
            }
         });
      }
   }

   private void l(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      if (!this.g(var1, var2, var3, var4, var5)) {
         com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
         List<com.duelsenjoyer.client.util.discord.DiscordF.I_b> var7 = var6.z();
         if (var7.isEmpty() && !var6.A() && var6.B()) {
            var6.C();
         }

         float var8 = 168.0F;
         float var9 = var2 + var8;
         this.a(var1, com.duelsenjoyer.client.Lang.a("Servers"), var7.size(), var2, var3);
         float var10 = var3 + 16.0F;
         float var11 = 24.0F;
         float var12 = var7.size() * (var11 + 2.0F);
         float var13 = this.f_B.a(var12 - (var5 - var10), this.f_h);
         this.a(var2, var10, var9, var5, this.f_B);
         if (var7.isEmpty()) {
            if (var6.A()) {
               this.b(var1, (var2 + var9) / 2.0F, var10 + 40.0F, 9.0F);
            } else {
               this.a(var1, com.duelsenjoyer.client.Lang.a("No servers"), var2 + 4.0F, var10 + 6.0F, h());
            }
         }

         this.a(var1, var2 - 2.0F, var10, var9 + 2.0F, var5);
         float var14 = var10 - var13;
         String var15 = var6.r() == null ? "" : var6.r().e();

         for (com.duelsenjoyer.client.util.discord.DiscordF.I_b var17 : var7) {
            if (var14 + var11 > var10 && var14 < var5) {
               boolean var18 = var17.a().equals(this.f_J);
               boolean var19 = this.a(var2, var14, var9 - 6.0F, var14 + var11);
               float var20 = this.a("g" + var17.a(), var19);
               float var21 = this.a("gs" + var17.a(), var18);
               Render2DUtil.a(
                  var1,
                  var2,
                  var14,
                  var9 - 6.0F,
                  var14 + var11,
                  com.duelsenjoyer.client.theme.ThemeManager.b(8.0F),
                  Render2DUtil.a(Render2DUtil.a(-1, 0.03F + 0.04F * var20), Render2DUtil.a(m(), 0.26F), var21)
               );
               if (var21 > 0.01F) {
                  Render2DUtil.a(var1, var2, var14, var9 - 6.0F, var14 + var11, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), 0.6F, Render2DUtil.a(n(), 0.4F * var21));
               }

               float var22 = 16.0F;
               float var23 = var2 + 5.0F;
               float var24 = var14 + 4.0F;
               Render2DUtil.a(var1, var23, var24, var23 + var22, var24 + var22, com.duelsenjoyer.client.theme.ThemeManager.b(5.0F), com.duelsenjoyer.client.module.social.Discord.c(var17.a()));
               String var25 = com.duelsenjoyer.client.module.social.Discord.b(var17.b());
               this.b(var1, var25, var23 + (var22 - this.c(var25)) / 2.0F, var24 + 4.0F, -1);
               if (var17.a().equals(var15)) {
                  Render2DUtil.a(var1, var9 - 16.0F, var14 + var11 / 2.0F, 2.6F, -14441126);
               }

               this.a(var1, this.a(var17.b(), var9 - var23 - var22 - 30.0F), var23 + var22 + 7.0F, var14 + 8.0F, var18 ? -1 : Render2DUtil.a(h(), g(), var20));
               this.a(var2, var14, var9 - 6.0F, var14 + var11, () -> {
                  this.f_J = var17.a();
                  this.f_C.a();
                  var6.i(var17.a());
               }, null, null);
            }

            var14 += var11 + 2.0F;
         }

         this.a(var1);
         this.a(var1, this.f_B, var9 - 3.0F, var10, var5, (float)var12);
         float var37 = var9 + 10.0F;
         Render2DUtil.a(var1, var9 + 4.0F, var3, var9 + 4.6F, var5, Render2DUtil.a(-1, 0.05F));
         if (this.f_J == null) {
            float var39 = (var37 + var4) / 2.0F;
            float var42 = (var3 + var5) / 2.0F - 16.0F;
            this.a(var1, "chevron", var39 - 9.0F, var42 - 24.0F, 18.0F, Render2DUtil.a(h(), 0.7F));
            this.a(
               var1,
               com.duelsenjoyer.client.Lang.a("Pick a server"),
               com.duelsenjoyer.client.Lang.a("Its voice channels show up here."),
               var39,
               var42,
               var4 - var37 - 20.0F
            );
         } else {
            String var38 = "";

            for (com.duelsenjoyer.client.util.discord.DiscordF.I_b var43 : var7) {
               if (var43.a().equals(this.f_J)) {
                  var38 = var43.b();
               }
            }

            List<com.duelsenjoyer.client.util.discord.DiscordF.I_a> var41 = var6.h(this.f_J);
            this.a(var1, this.b(var38, var4 - var37 - 40.0F), var41 == null ? -1 : var41.size(), var37, var3);
            if (var41 == null) {
               this.b(var1, (var37 + var4) / 2.0F, var3 + 60.0F, 10.0F);
            } else if (var41.isEmpty()) {
               this.a(var1, com.duelsenjoyer.client.Lang.a("No voice channels you can see."), var37 + 2.0F, var3 + 22.0F, h());
            } else {
               float var44 = var3 + 16.0F;
               float var45 = 28.0F;
               float var46 = var41.size() * (var45 + 3.0F);
               float var47 = this.f_C.a(var46 - (var5 - var44), this.f_h);
               this.a(var37, var44, var4, var5, this.f_C);
               this.a(var1, var37 - 2.0F, var44, var4 + 2.0F, var5);
               float var48 = var44 - var47;
               String var49 = var6.r() == null ? "" : var6.r().c();

               for (com.duelsenjoyer.client.util.discord.DiscordF.I_a var26 : var41) {
                  if (var48 + var45 > var44 && var48 < var5) {
                     boolean var27 = var26.c().equals(var49);
                     boolean var28 = this.a(var37, var48, var4 - 6.0F, var48 + var45);
                     float var29 = this.a("c" + var26.c(), var28);
                     Render2DUtil.a(
                        var1,
                        var37,
                        var48,
                        var4 - 6.0F,
                        var48 + var45,
                        com.duelsenjoyer.client.theme.ThemeManager.b(8.0F),
                        var27 ? Render2DUtil.a(-14441126, 0.12F) : Render2DUtil.a(-1, 0.03F + 0.04F * var29)
                     );
                     Render2DUtil.a(
                        var1,
                        var37,
                        var48,
                        var4 - 6.0F,
                        var48 + var45,
                        com.duelsenjoyer.client.theme.ThemeManager.b(8.0F),
                        0.6F,
                        var27 ? Render2DUtil.a(-14441126, 0.5F) : Render2DUtil.a(Render2DUtil.a(-1, m(), var29), 0.06F + 0.3F * var29)
                     );
                     com.duelsenjoyer.client.util.discord.DiscordI.a(
                        var1, var37 + 13.0F, var48 + var45 / 2.0F, 11.0F, var27 ? -14441126 : Render2DUtil.a(h(), g(), var29), var27 ? 1.0F : 0.4F * var29
                     );
                     float var30 = 54.0F;
                     float var31 = var37 + 26.0F;
                     float var32 = var4 - 6.0F - var30 - 14.0F - var31;
                     String var33 = this.a(var26.m_d(), var32 - (var26.f() == 13 ? 36.0F : 0.0F));
                     this.a(var1, var33, var31, var48 + (var45 - 8.0F) / 2.0F, var27 ? -1 : Render2DUtil.a(Render2DUtil.a(g(), h(), 0.2F), g(), var29));
                     if (var26.f() == 13) {
                        String var34 = com.duelsenjoyer.client.Lang.a("Stage");
                        float var35 = var31 + this.b(var33) + 6.0F;
                        float var36 = this.b(var34) + 8.0F;
                        Render2DUtil.a(var1, var35, var48 + 8.0F, var35 + var36, var48 + 20.0F, 6.0F, Render2DUtil.a(m(), 0.25F));
                        this.a(var1, var34, var35 + 4.0F, var48 + 10.0F, n());
                     }

                     float var51 = var4 - 6.0F - var30 - 6.0F;
                     float var52 = var48 + (var45 - 18.0F) / 2.0F;
                     if (var27) {
                        String var53 = com.duelsenjoyer.client.Lang.a("Joined");
                        Render2DUtil.a(var1, var51, var52, var51 + var30, var52 + 18.0F, 9.0F, Render2DUtil.a(-14441126, 0.22F));
                        this.a(var1, var53, var51 + (var30 - this.b(var53)) / 2.0F, var52 + 5.0F, Render2DUtil.a(-14441126, -1, 0.4F));
                     } else {
                        this.a(var1, var51, var52, var30, 18.0F, com.duelsenjoyer.client.Lang.a("Join"), var28, () -> {
                           var6.g(var26.c());
                           ClickGuiScreen.a("open");
                        });
                     }
                  }

                  var48 += var45 + 3.0F;
               }

               this.a(var1);
               this.a(var1, this.f_C, var4 - 3.0F, var44, var5, (float)var46);
            }
         }
      }
   }

   private void m(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      com.duelsenjoyer.client.module.social.Discord var7 = com.duelsenjoyer.client.module.social.Discord.w();
      float var8 = 200.0F;
      float var9 = var4 - var8 - 14.0F;
      float var10 = var9 - var2;
      float var11 = 290.0F;
      float var12 = this.f_E.a(var11 - (var5 - var3), this.f_h);
      this.a(var2, var3, var9 + 6.0F, var5, this.f_E);
      this.a(var1, var2 - 2.0F, var3, var9 + 6.0F, var5);
      float var13 = var3 - var12;
      this.a(var1, "Voice processing", var2, var13);
      var13 += 18.0F;
      com.duelsenjoyer.client.util.discord.DiscordF.I_d var14 = var6.q();
      boolean var15 = var6.p();
      if (var15) {
         this.b(var1, var2, var13, var10, "Noise suppression", var14.g(), () -> var6.a("noise_suppression", !var14.g()));
         var13 += 18.0F;
         this.b(var1, var2, var13, var10, "Echo cancellation", var14.h(), () -> var6.a("echo_cancellation", !var14.h()));
         var13 += 18.0F;
         this.b(var1, var2, var13, var10, "Automatic gain control", var14.i(), () -> var6.a("automatic_gain_control", !var14.i()));
         var13 += 24.0F;
      } else {
         for (String var17 : this.a(com.duelsenjoyer.client.Lang.a("Link Discord on the Call page to change these here."), var10, 2)) {
            this.a(var1, var17, var2, var13, h());
            var13 += 10.0F;
         }

         var13 += 10.0F;
      }

      this.a(var1, "Rich Presence", var2, var13);
      var13 += 18.0F;
      if (var7 != null) {
         var13 = this.a(var1, var7, "rich-presence", "Show on my profile", var2, var13, var10);
         var13 = this.a(var1, var7, "show-server", "Show the server", var2, var13, var10);
         var13 = this.a(var1, var7, "hide-address", "Hide the server address", var2, var13, var10);
         var13 = this.a(var1, var7, "show-dimension", "Show the dimension", var2, var13, var10);
         var13 = this.a(var1, var7, "show-modules", "Show the module count", var2, var13, var10);
         var13 = this.a(var1, var7, "show-elapsed", "Show the elapsed time", var2, var13, var10);
      }

      this.a(var1);
      this.a(var1, this.f_E, var9 + 3.0F, var3, var5, (float)var11);
      this.a(var1, var7, var9 + 14.0F, var3, var4);
   }

   private float a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.social.Discord var2, String var3, String var4, float var5, float var6, float var7) {
      com.duelsenjoyer.client.setting.Setting var8 = var2.settings.get(var3);
      if (var8 != null && var8.get() instanceof Boolean) {
         com.duelsenjoyer.client.setting.Setting var9 = var8;
         this.b(var1, var5, var6, var7, var4, (Boolean)var9.get(), () -> {
            var9.set(!(Boolean)var9.get());
            this.k();
         });
         return var6 + 18.0F;
      } else {
         return var6;
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.social.Discord var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      float var7 = 128.0F;
      float var8 = var4 + var7;
      this.a(var1, "Profile preview", var3, var4);
      float var9 = var4 + 18.0F;
      float var10 = var9 + var7 - 18.0F;
      Render2DUtil.a(var1, var3, var9, var5, var10, 8.0F, 0.35F);
      Render2DUtil.a(var1, var3, var9, var5, var10, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(-15658476, 0.92F));
      Render2DUtil.a(var1, var3, var9, var5, var10, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), 0.6F, Render2DUtil.a(-1, 0.08F));
      Render2DUtil.a(var1, var3, var9, var5, var9 + 14.0F, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(m(), 0.85F));
      Render2DUtil.a(var1, var3, var9 + 8.0F, var5, var9 + 14.0F, Render2DUtil.a(-15658476, 0.92F));
      boolean var11 = var2 != null && var2.isActive() && Boolean.TRUE.equals(var2.settings.get("rich-presence") == null ? null : var2.settings.get("rich-presence").get());
      JsonObject var12 = var11 && var2 != null ? var2.x() : null;
      String var13 = com.duelsenjoyer.client.Lang.a("PLAYING A GAME");
      this.a(var1, var13, var3 + 10.0F, var9 + 20.0F, Render2DUtil.a(h(), 0.9F));
      float var14 = 42.0F;
      float var15 = var3 + 10.0F;
      float var16 = var9 + 34.0F;
      this.n(var1, var15, var16, var14, var12 == null ? 0.35F : 1.0F);
      if (var12 != null) {
         JsonObject var17 = var12.has("assets") ? var12.getAsJsonObject("assets") : null;
         String var18 = var17 != null && var17.has("small_image") ? var17.get("small_image").getAsString() : "";
         float var19 = var15 + var14 - 3.0F;
         float var20 = var16 + var14 - 3.0F;
         Render2DUtil.a(var1, var19, var20, 8.0F, -15658476);
         Render2DUtil.a(var1, var19, var20, 6.5F, f());
         String var21 = var18.equals("sword") ? "sword" : (var18.equals("world") ? "compass" : "home");
         this.a(var1, var21, var19 - 4.0F, var20 - 4.0F, 8.0F, -1);
      }

      float var27 = var15 + var14 + 9.0F;
      float var28 = var5 - var27 - 8.0F;
      this.b(var1, this.b("DuelsEnjoyer Client", var28), var27, var16 + 1.0F, g());
      if (var12 == null) {
         this.a(
            var1,
            this.a(var2 != null && !var2.isActive() ? com.duelsenjoyer.client.Lang.a("Module is off") : com.duelsenjoyer.client.Lang.a("Rich Presence is off"), var28),
            var27,
            var16 + 14.0F,
            h()
         );
      } else {
         float var29 = var16 + 13.0F;
         String var31 = var12.has("details") ? var12.get("details").getAsString() : "";
         if (!var31.isEmpty()) {
            this.a(var1, this.a(var31, var28), var27, var29, Render2DUtil.a(g(), h(), 0.25F));
            var29 += 10.0F;
         }

         String var33 = var12.has("state") ? var12.get("state").getAsString() : "";
         if (!var33.isEmpty()) {
            this.a(var1, this.a(var33, var28), var27, var29, h());
            var29 += 10.0F;
         }

         if (var12.has("timestamps")) {
            long var22 = var12.getAsJsonObject("timestamps").get("start").getAsLong();
            long var24 = Math.max(0L, (System.currentTimeMillis() - var22) / 1000L);
            String var26 = var24 >= 3600L
               ? String.format("%d:%02d:%02d", var24 / 3600L, var24 / 60L % 60L, var24 % 60L)
               : String.format("%02d:%02d", var24 / 60L, var24 % 60L);
            this.a(var1, com.duelsenjoyer.client.Lang.a("%s elapsed", var26), var27, var29, h());
         }
      }

      String var30 = var6.e()
         ? com.duelsenjoyer.client.Lang.a("Visible to your Discord friends")
         : com.duelsenjoyer.client.Lang.a("Shown once Discord is connected");
      this.a(var1, this.a(var30, var5 - var3 - 20.0F), var3 + 10.0F, var10 - 13.0F, Render2DUtil.a(h(), 0.75F));
      float var32 = var8 + 8.0F;

      for (String var35 : this.a(com.duelsenjoyer.client.Lang.a("The real profile uses the art uploaded in the Developer Portal (Setup page)."), var5 - var3, 3)) {
         this.a(var1, var35, var3, var32, Render2DUtil.a(h(), 0.7F));
         var32 += 10.0F;
      }
   }

   private void n(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = com.duelsenjoyer.client.theme.ThemeManager.b(9.0F);
      Render2DUtil.b(var1, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.9F, Render2DUtil.a(e(), 0.22F * var5));
      Render2DUtil.a(var1, var2, var3, var2 + var4, var3 + var4, var6, Render2DUtil.b(Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.a(e(), -16777216, 0.75F), -16316916, 0.3F), var5));
      Render2DUtil.b(var1, var2 + var4 / 2.0F, var3 + var4 * 0.52F, var4 * 0.55F, Render2DUtil.a(e(), 0.55F * var5));
      Render2DUtil.b(var1, var2 + var4 * 0.18F, var3 + var4 * 0.12F, var4 * 0.45F, Render2DUtil.a(f(), 0.35F * var5));
      Render2DUtil.a(var1, var2, var3, var2 + var4, var3 + var4, var6, 0.6F, Render2DUtil.a(-1, 0.12F * var5));
      float var7 = this.f_b;
      int var8 = Math.max(8, Math.round(var4 * 0.72F * var7));
      int var9 = Math.max(4, Math.round(var8 * 0.47F));
      int var10 = ClickGuiScreen.d(var9);
      Identifier var11 = ClickGuiScreen.e(var9);
      if (var11 != null) {
         int var12 = Math.round((var2 + var4 / 2.0F) * var7) - var10 / 2;
         int var13 = Math.round((var3 + var4 / 2.0F) * var7) - var9 / 2;
         Matrix3x2fStack var14 = var1.pose();
         var14.pushMatrix();
         var14.scale(1.0F / var7, 1.0F / var7);
         var1.blit(RenderPipelines.GUI_TEXTURED, var11, var12, var13, 0.0F, 0.0F, var10, var9, var10, var9, var10, var9, Render2DUtil.b(-1, var5));
         var14.popMatrix();
      }
   }

   private void o(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.discord.DiscordD var6 = l();
      com.duelsenjoyer.client.module.social.Discord var7 = com.duelsenjoyer.client.module.social.Discord.w();
      float var8 = var4 - var2 - 8.0F;
      float var9 = this.f_D.a(this.f_P - (var5 - var3), this.f_h);
      this.a(var2, var3, var4, var5, this.f_D);
      this.a(var1, var2 - 2.0F, var3, var4 + 2.0F, var5);
      float var10 = var3 - var9;
      float var11 = var10;
      boolean var12 = com.duelsenjoyer.client.util.discord.DiscordD.d(var7 == null ? "" : var7.t());
      var10 = this.a(
         var1,
         1,
         var12,
         "Create a Discord app",
         com.duelsenjoyer.client.Lang.a(
            "Create an application in the Discord Developer Portal. Discord shows its name after \"Playing\", so call it DuelsEnjoyer Client."
         ),
         var2,
         var10,
         var2 + var8,
         26.0F,
         (var2x, var3x, var4x) -> this.a(
            var1,
            var2x,
            var3x,
            170.0F,
            20.0F,
            "send",
            com.duelsenjoyer.client.Lang.a("Open Developer Portal"),
            0,
            true,
            () -> f("https://discord.com/developers/applications")
         )
      );
      var10 = this.a(
         var1,
         2,
         var12,
         "Enter the Application ID",
         com.duelsenjoyer.client.Lang.a("General Information → Application ID. Copy the number and paste it here."),
         var2,
         var10,
         var2 + var8,
         28.0F,
         (var3x, var4x, var5x) -> {
            float var6x = 70.0F;
            this.a(var1, this.f_y, var3x, var4x, var5x - var6x - 8.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Application ID"), "key");
            this.a(var1, var3x + var5x - var6x, var4x, var6x, 20.0F, "check", com.duelsenjoyer.client.Lang.a("Save"), 1, true, this::q);
            if (var7 != null && var7.t().equals("") && !"".isEmpty()) {
               this.a(var1, com.duelsenjoyer.client.Lang.a("Using the client's built-in ID."), var3x, var4x + 23.0F, h());
            }
         }
      );
      boolean var13 = Files.exists(com.duelsenjoyer.client.util.discord.DiscordD.D().resolve("logo.png"));
      var10 = this.a(
         var1,
         3,
         var13,
         "Upload the art",
         com.duelsenjoyer.client.Lang.a(
            "Rich Presence → Art Assets: upload logo.png named \"logo\", and sword.png, world.png and menu.png with their file names. New art can take a few minutes to appear."
         ),
         var2,
         var10,
         var2 + var8,
         26.0F,
         (var2x, var3x, var4x) -> {
            this.a(
               var1,
               var2x,
               var3x,
               150.0F,
               20.0F,
               this.f_N ? "refresh" : "sparkles",
               this.f_N ? com.duelsenjoyer.client.Lang.a("Creating…") : com.duelsenjoyer.client.Lang.a("Create art in theme colours"),
               1,
               !this.f_N,
               this::r
            );
            this.a(var1, var2x + 158.0F, var3x, 100.0F, 20.0F, "archive", com.duelsenjoyer.client.Lang.a("Open folder"), 0, true, () -> {
               try {
                  Files.createDirectories(com.duelsenjoyer.client.util.discord.DiscordD.D());
                  com.duelsenjoyer.client.util.EntityUtil.a(com.duelsenjoyer.client.util.discord.DiscordD.D());
               } catch (Exception var2xx) {
                  this.b(var2xx.getMessage(), true);
               }
            });
         }
      );
      String var14 = var7 == null ? "" : var7.u();
      var10 = this.a(
         var1,
         4,
         var6.i(),
         "Voice control (optional)",
         com.duelsenjoyer.client.Lang.a(
            "OAuth2 → Redirects: add the redirect URI below. App Testers: add every account that should use voice control. Discord only allows the rpc scope for the app owner and up to 50 testers, so linking fails for everyone else. Then turn on \"Public Client\" (OAuth2) or paste the client secret here - it stays on this PC."
         ),
         var2,
         var10,
         var2 + var8,
         52.0F,
         (var3x, var4x, var5x) -> {
            float var6x = 70.0F;
            Render2DUtil.a(var1, var3x, var4x, var3x + var5x - var6x - 8.0F, var4x + 20.0F, com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), Render2DUtil.a(-16777216, 0.26F));
            this.a(var1, this.a(var14.isEmpty() ? com.duelsenjoyer.client.Lang.a("(none)") : var14, var5x - var6x - 22.0F), var3x + 7.0F, var4x + 6.0F, g());
            this.a(var1, var3x + var5x - var6x, var4x, var6x, 20.0F, "copy", com.duelsenjoyer.client.Lang.a("Copy"), 0, !var14.isEmpty(), () -> {
               this.minecraft.keyboardHandler.setClipboard(var14);
               this.b(com.duelsenjoyer.client.Lang.a("Redirect URI copied."), false);
            });
            this.a(var1, this.f_z, var3x, var4x + 26.0F, var5x - var6x - 8.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Client secret (optional)"), "lock");
            this.a(
               var1,
               var3x + var5x - var6x,
               var4x + 26.0F,
               var6x,
               20.0F,
               "check",
               com.duelsenjoyer.client.Lang.a("Save"),
               0,
               true,
               () -> {
                  com.duelsenjoyer.client.util.discord.DiscordE.a().b(this.f_z.a());
                  this.b(
                     this.f_z.b()
                        ? com.duelsenjoyer.client.Lang.a("Secret removed. Linking uses PKCE (Public Client).")
                        : com.duelsenjoyer.client.Lang.a("Secret saved on this PC only."),
                     false
                  );
               }
            );
         }
      );
      var10 += 4.0F;
      if (!var6.i()) {
         boolean var15 = var6.e();
         float var16 = 150.0F;
         this.a(var1, var2 + (var8 - var16) / 2.0F, var10, var16, 24.0F, "key", com.duelsenjoyer.client.Lang.a("Link Discord"), 1, var15, () -> {
            var6.n();
            this.a(DiscordPanel.I_b.CALL);
         });
         if (!var15 && this.a(var2 + (var8 - var16) / 2.0F, var10, var2 + (var8 + var16) / 2.0F, var10 + 24.0F)) {
            this.d(com.duelsenjoyer.client.Lang.a("Discord is not connected yet."));
         }

         var10 += 32.0F;
      }

      String var23 = com.duelsenjoyer.client.Lang.a(
         "Privacy: Discord data only goes to the Discord app on this PC and to discord.com when linking. Tokens are stored masked in duelsenjoyer/discord.json."
      );

      for (String var17 : this.a(var23, var8, 3)) {
         this.a(var1, var17, var2, var10, Render2DUtil.a(h(), 0.75F));
         var10 += 10.0F;
      }

      this.a(var1);
      this.f_P = var10 + var9 - var11 + 6.0F;
      this.a(var1, this.f_D, var4 - 2.0F, var3, var5, (float)this.f_P);
   }

   private float a(GuiGraphicsExtractor var1, int var2, boolean var3, String var4, String var5, float var6, float var7, float var8, float var9, DiscordPanel.I_a var10) {
      float var11 = var6 + 34.0F;
      float var12 = var8 - var11 - 12.0F;
      List<String> var13 = this.a(var5, var12, 6);
      float var14 = 25.0F + var13.size() * 10.0F + 6.0F + var9 + 8.0F;
      float var15 = this.a("step" + var2, var3);
      Render2DUtil.a(var1, var6, var7, var8, var7 + var14, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(Render2DUtil.a(-1, -14441126, 0.4F * var15), 0.035F + 0.015F * var15));
      Render2DUtil.a(var1, var6, var7, var8, var7 + var14, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), 0.6F, Render2DUtil.a(Render2DUtil.a(-1, -14441126, var15), 0.07F + 0.18F * var15));
      float var16 = var6 + 17.0F;
      float var17 = var7 + 17.0F;
      int var18 = Render2DUtil.a(m(), -14441126, var15);
      Render2DUtil.b(var1, var16, var17, 13.0F, Render2DUtil.a(var18, 0.25F));
      Render2DUtil.a(var1, var16, var17, 8.5F, Render2DUtil.a(var18, 0.92F));
      if (var15 > 0.5F) {
         this.a(var1, "check", var16 - 5.0F, var17 - 5.0F, 10.0F, -1);
      } else {
         String var19 = String.valueOf(var2);
         this.b(var1, var19, var16 - this.c(var19) / 2.0F, var17 - 4.0F, -1);
      }

      this.b(var1, this.b(com.duelsenjoyer.client.Lang.a(var4), var12), var11, var7 + 12.0F, g());
      float var22 = var7 + 26.0F;

      for (String var21 : var13) {
         this.a(var1, var21, var11, var22, h());
         var22 += 10.0F;
      }

      var10.draw(var11, var22 + 6.0F, var12);
      return var7 + var14 + 8.0F;
   }

   private void q() {
      com.duelsenjoyer.client.module.social.Discord var1 = com.duelsenjoyer.client.module.social.Discord.w();
      if (var1 != null) {
         String var2 = this.f_y.a().trim();
         if (!var2.isEmpty() && !com.duelsenjoyer.client.util.discord.DiscordD.d(var2)) {
            this.b(com.duelsenjoyer.client.Lang.a("That does not look like an Application ID (15-22 digits)."), true);
         } else {
            var1.a(var2);
            this.b(var2.isEmpty() ? com.duelsenjoyer.client.Lang.a("App ID cleared.") : com.duelsenjoyer.client.Lang.a("App ID saved. Connecting…"), false);
            if (!var1.isActive() && !var2.isEmpty()) {
               var1.enable();
            }
         }
      }
   }

   private void r() {
      if (!this.f_N) {
         this.f_N = true;
         com.duelsenjoyer.client.util.discord.DiscordD.a(com.duelsenjoyer.client.theme.ThemeManager.k(), com.duelsenjoyer.client.theme.ThemeManager.l())
            .whenComplete((var1, var2) -> this.minecraft.execute(() -> {
               this.f_N = false;
               if (var2 != null) {
                  this.b(com.duelsenjoyer.client.Lang.a("Could not create the art: ") + com.duelsenjoyer.client.util.discord.DiscordD.b(var2), true);
               } else {
                  this.b(com.duelsenjoyer.client.Lang.a("Art saved to duelsenjoyer/discord/ - upload it in the Developer Portal."), false);

                  try {
                     com.duelsenjoyer.client.util.EntityUtil.a(var1);
                  } catch (Throwable var4) {
                  }
               }
            }));
      }
   }

   private static void f(String var0) {
      try {
         com.duelsenjoyer.client.util.EntityUtil.a(var0);
      } catch (Throwable var2) {
      }
   }

   @FunctionalInterface
   private interface I_a {
      void draw(float var1, float var2, float var3);
   }

   private enum I_b {
      CALL("Call", "volume"),
      CHANNELS("Channels", "list"),
      SETTINGS("Settings", "sliders"),
      SETUP("Setup", "wrench");

      final String label;
      final String icon;

      I_b(String var3, String var4) {
         this.label = var3;
         this.icon = var4;
      }
   }
}
