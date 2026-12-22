package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class CapeDesignerPanel extends BaseGuiScreen {
   private static final float f_p = 640.0F;
   private static final float f_q = 400.0F;
   private static final float f_r = 150.0F;
   private static final float f_s = 186.0F;
   private static final int f_t = 0;
   private static final int f_u = 1;
   private static final int f_v = 2;
   private static final int f_w = 0;
   private static final int f_x = 1;
   private static final int f_y = 2;
   private static final int f_z = 3;
   private static final int[] f_A = new int[]{
      -1,
      -3750202,
      -7631989,
      -11908534,
      -15461356,
      -8762838,
      -4617638,
      -861786,
      -13738450,
      -14796178,
      -1754827,
      -291840,
      -141259,
      -8604862,
      -12345273,
      -16732991,
      -12409355,
      -13022805,
      -7461718,
      -1294214
   };
   private final com.duelsenjoyer.client.module.render.CapeDesigner f_B;
   private int f_C = 0;
   private int f_D = 0;
   private boolean f_E;
   private boolean f_F = true;
   private int f_G = -1;
   private float f_H;
   private float f_I;
   private float f_J = 1.0F;
   private final Deque<int[]> f_K = new ArrayDeque<>();
   private final Deque<int[]> f_L = new ArrayDeque<>();
   private final BaseGuiScreen.I_c f_M = new BaseGuiScreen.I_c();
   private float f_N = -1.0F;
   private float f_O = -1.0F;
   private float f_P;
   private float f_Q;
   private float f_R;
   private float f_S;
   private float f_T;
   private com.duelsenjoyer.client.util.cape.CapeA.I_a f_U = com.duelsenjoyer.client.util.cape.CapeA.f_c;
   private boolean f_V;
   private int f_W = -2147483648;
   private int f_X;
   private int f_Y = -1;
   private int f_Z = -1;
   private float f_aa = 180.0F;
   private float f_ab = 180.0F;
   private float f_ac = 8.0F;
   private boolean f_ad;
   private double f_ae = 0.0 / 0.0;
   private double f_af;
   private int f_ag;
   private String f_ah;
   private long f_ai;
   private final Map<String, int[]> f_aj = new HashMap<>();
   private int f_ak;
   private float f_al;

   public CapeDesignerPanel(Screen var1, com.duelsenjoyer.client.module.render.CapeDesigner var2) {
      super("Cape Designer", var1);
      this.f_B = var2;
      com.duelsenjoyer.client.util.cape.CapeB.c();
      this.a(com.duelsenjoyer.client.theme.ThemeManager.f_b | 0xFF000000);
   }

   @Override
   protected int b() {
      return 660;
   }

   @Override
   protected int c() {
      return 420;
   }

   private com.duelsenjoyer.client.util.cape.CapeA.I_a l() {
      return switch (this.f_C) {
         case 1 -> com.duelsenjoyer.client.util.cape.CapeA.f_d;
         case 2 -> com.duelsenjoyer.client.util.cape.CapeA.f_i;
         case 3 -> com.duelsenjoyer.client.util.cape.CapeA.f_p;
         default -> com.duelsenjoyer.client.util.cape.CapeA.f_c;
      };
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      com.duelsenjoyer.client.module.render.CapeDesigner.w();
      float var7 = Math.round((this.f_d - 640.0F) / 2.0F);
      float var8 = Math.round((this.f_e - 400.0F) / 2.0F);
      float var9 = var7 + 640.0F;
      float var10 = var8 + 400.0F;
      this.a(var1, var7, var8, var9, var10, 0.0F);
      float var11 = var7 + 14.0F;
      float var12 = var8 + 12.0F;
      this.a(var1, "cape", var11, var12, 26.0F, 0.0F);
      this.c(var1, com.duelsenjoyer.client.Lang.a("Cape Designer"), var11 + 34.0F, var12 + 1.0F, g());
      this.a(
         var1,
         com.duelsenjoyer.client.Lang.a("Only you see your cape: it is drawn on your client, other players don't see it."),
         (float)(var11 + 34.0F),
         var12 + 16.0F,
         h()
      );
      this.a(var1, var9 - 32.0F, var12 + 4.0F, 18.0F, this::onClose);
      if (!this.f_B.isActive()) {
         this.a(var1, var9 - 172.0F, var12 + 3.0F, 134.0F, 20.0F, "power", com.duelsenjoyer.client.Lang.a("Enable Cape Designer"), 1, true, this.f_B::toggle);
      }

      float var13 = var8 + 50.0F;
      float var14 = var10 - 14.0F;
      float var15 = var7 + 14.0F;
      float var16 = var15 + 150.0F;
      float var17 = var9 - 14.0F;
      float var18 = var17 - 186.0F;
      float var19 = var16 + 16.0F;
      float var20 = var18 - 18.0F;
      this.d(var1, var15, var13, var16, var14);
      this.f(var1, var19, var13, var20, var14);
      this.g(var1, var18, var13, var17, var14);
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = 196.0F;
      this.c(var1, var2, var3, var4, var3 + var6);
      this.e(var1, var2 + 2.0F, var3 + 2.0F, var4 - 2.0F, var3 + var6 - 2.0F);
      float var7 = var3 + var6 + 6.0F;
      int var8 = Math.abs(CapeDesignerPanel.I_a.a(this.f_ab - 180.0F)) < 1.0F
         ? 0
         : (Math.abs(CapeDesignerPanel.I_a.a(this.f_ab - 90.0F)) < 1.0F ? 1 : (Math.abs(CapeDesignerPanel.I_a.a(this.f_ab)) < 1.0F ? 2 : -1));
      this.a(
         var1,
         "pv",
         var2,
         var7,
         var4 - var2,
         18.0F,
         new String[]{com.duelsenjoyer.client.Lang.a("Back"), com.duelsenjoyer.client.Lang.a("Side"), com.duelsenjoyer.client.Lang.a("Front")},
         var8,
         var1x -> {
            this.f_ad = false;
            float var2x = var1x == 0 ? 180.0F : (var1x == 1 ? 90.0F : 0.0F);
            this.f_ab = this.f_aa + CapeDesignerPanel.I_a.a(var2x - this.f_aa);
         }
      );
      var7 += 22.0F;
      this.b(var1, var2, var7, var4 - var2, "Spin", this.f_ad, () -> this.f_ad = !this.f_ad);
      var7 += 20.0F;
      List var9 = com.duelsenjoyer.client.util.cape.CapeB.b();
      this.a(var1, com.duelsenjoyer.client.Lang.a("My capes"), var9.size(), var2, (float)var7);
      var7 += 14.0F;
      float var10 = 22.0F;
      float var11 = 35.0F;
      float var12 = (var4 - var2 - 5.0F * var10) / 4.0F;
      int var13 = Math.max(1, (var9.size() + 4) / 5);
      this.f_ag = Math.max(0, Math.min(this.f_ag, var13 - 1));
      if (var9.isEmpty()) {
         this.a(var1, this.a(com.duelsenjoyer.client.Lang.a("Nothing saved yet."), var4 - var2), (float)var2, var7 + 12.0F, h());
      }

      for (int var14 = 0; var14 < 5; var14++) {
         int var15 = this.f_ag * 5 + var14;
         if (var15 >= var9.size()) {
            break;
         }

         com.duelsenjoyer.client.util.cape.CapeB.I_a var16 = (com.duelsenjoyer.client.util.cape.CapeB.I_a)var9.get(var15);
         float var17 = var2 + var14 * (var10 + var12);
         this.a(var1, var16, var17, var7, var10, var11);
      }

      if (var13 > 1) {
         String var22 = this.f_ag + 1 + "/" + var13;
         this.a(var1, var22, (float)(var4 - this.b(var22)), var7 + var11 + 3.0F, h());
      }

      var7 += var11 + 14.0F;
      this.a(
         var1,
         var2,
         Math.min(var7, var5 - 20.0F),
         var4 - var2,
         20.0F,
         "download",
         com.duelsenjoyer.client.Lang.a("Save copy"),
         0,
         true,
         () -> com.duelsenjoyer.client.util.cape.CapeB.a(com.duelsenjoyer.client.module.render.CapeDesigner.t(), () -> this.b(com.duelsenjoyer.client.Lang.a("Saved to My capes."), false))
      );
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, boolean var7) {
      int var8 = com.duelsenjoyer.client.theme.ThemeManager.f_b * 31 + com.duelsenjoyer.client.theme.ThemeManager.f_c;
      if (var8 != this.f_ak) {
         this.f_aj.clear();
         this.f_ak = var8;
      }

      int[] var9 = this.f_aj.computeIfAbsent(var2, com.duelsenjoyer.client.module.render.CapeDesigner::a);
      boolean var10 = this.a(var3, var4, var3 + var5, var4 + var6 + 12.0F);
      float var11 = this.a("pt" + var2, var10);
      float var12 = 1.5F * var11;
      float var13 = var4 - var12;
      Render2DUtil.a(var1, var3, var13, var3 + var5, var13 + var6, 4.0F, 0.25F + 0.2F * var11);
      if (var7) {
         Render2DUtil.b(var1, var3 + var5 / 2.0F, var13 + var6 / 2.0F, var5 * 0.9F, Render2DUtil.a(e(), 0.25F));
      }

      float var14 = var5 / 10.0F;
      float var15 = var6 / 16.0F;

      for (int var16 = 0; var16 < 16; var16++) {
         for (int var17 = 0; var17 < 10; var17++) {
            float var18 = var3 + var17 * var14;
            float var19 = var13 + var16 * var15;
            Render2DUtil.a(
               var1,
               var18,
               var19,
               var18 + var14 + 0.05F,
               var19 + var15 + 0.05F,
               com.duelsenjoyer.client.util.cape.CapeA.a(var9, com.duelsenjoyer.client.util.cape.CapeA.f_c.b() + var17, com.duelsenjoyer.client.util.cape.CapeA.f_c.c() + var16)
            );
         }
      }

      Render2DUtil.a(var1, var3, var13, var3 + var5, var13 + var6 * 0.35F, Render2DUtil.a(-1, 0.06F * var11));
      Render2DUtil.a(
         var1,
         var3 - 1.0F,
         var13 - 1.0F,
         var3 + var5 + 1.0F,
         var13 + var6 + 1.0F,
         2.0F,
         0.8F,
         Render2DUtil.a(var7 ? e() : Render2DUtil.a(-1, e(), var11), var7 ? 0.9F : 0.12F + 0.6F * var11)
      );
      String var20 = com.duelsenjoyer.client.Lang.a(var2);
      float var21 = var5 + 4.0F;

      while (var20.length() > 3 && this.b(var20) > var21) {
         var20 = var20.substring(0, var20.length() - 2) + "…";
      }

      this.a(var1, var20, (float)(var3 + (var5 - this.b(var20)) / 2.0F), var13 + var6 + 3.0F, var7 ? g() : Render2DUtil.a(h(), g(), var11));
      if (var10) {
         this.d(com.duelsenjoyer.client.Lang.a(var2) + (var7 ? " · " + com.duelsenjoyer.client.Lang.a("your theme") : ""));
      }

      boolean var22 = var2.equals(com.duelsenjoyer.client.theme.ThemePreset.Media.display) && com.duelsenjoyer.client.theme.ThemePreset.Media.locked();
      if (var22) {
         Render2DUtil.a(var1, var3, var13, var3 + var5, var13 + var6, -1610612736);
         this.a(var1, "Media", (float)(var3 + (var5 - this.b("Media")) / 2.0F), var13 + var6 / 2.0F - 4.0F, -16051);
      }

      this.a(var3, var4, var3 + var5, var4 + var6 + 12.0F, () -> {
         if (var22) {
            this.b(com.duelsenjoyer.client.Lang.a("Only for Medias of our Discord"), true);
         } else {
            this.m();
            com.duelsenjoyer.client.module.render.CapeDesigner.a(com.duelsenjoyer.client.module.render.CapeDesigner.a(var2));
            this.b(com.duelsenjoyer.client.Lang.a("Wearing %s.", com.duelsenjoyer.client.Lang.a(var2)), false);
         }
      }, null, null);
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.cape.CapeB.I_a var2, float var3, float var4, float var5, float var6) {
      boolean var7 = this.a(var3, var4, var3 + var5, var4 + var6);
      float var8 = this.a("th" + var2.a(), var7);
      float var9 = 1.5F * var8;
      Render2DUtil.a(var1, var3 - var9, var4 - var9, var3 + var5 + var9, var4 + var6 + var9, 4.0F, 0.3F);
      float var10 = (var5 + 2.0F * var9) / 10.0F;
      float var11 = (var6 + 2.0F * var9) / 16.0F;

      for (int var12 = 0; var12 < 16; var12++) {
         for (int var13 = 0; var13 < 10; var13++) {
            float var14 = var3 - var9 + var13 * var10;
            float var15 = var4 - var9 + var12 * var11;
            Render2DUtil.a(
               var1,
               var14,
               var15,
               var14 + var10 + 0.05F,
               var15 + var11 + 0.05F,
               com.duelsenjoyer.client.util.cape.CapeA.a(var2.b(), com.duelsenjoyer.client.util.cape.CapeA.f_c.b() + var13, com.duelsenjoyer.client.util.cape.CapeA.f_c.c() + var12)
            );
         }
      }

      Render2DUtil.a(
         var1,
         var3 - var9 - 1.0F,
         var4 - var9 - 1.0F,
         var3 + var5 + var9 + 1.0F,
         var4 + var6 + var9 + 1.0F,
         2.0F,
         0.8F,
         Render2DUtil.a(Render2DUtil.a(-1, e(), var8), 0.15F + 0.6F * var8)
      );
      if (var7) {
         this.d(
            this.e("del" + var2.a())
               ? com.duelsenjoyer.client.Lang.a("Right click again to delete")
               : var2.a() + " · " + com.duelsenjoyer.client.Lang.a("click = wear · right click = delete")
         );
      }

      this.a(var3, var4, var3 + var5, var4 + var6, () -> {
         this.m();
         com.duelsenjoyer.client.module.render.CapeDesigner.a(var2.b());
         this.b(com.duelsenjoyer.client.Lang.a("Wearing %s.", var2.a()), false);
      }, null, () -> {
         if (this.e("del" + var2.a())) {
            this.f_ah = null;
            com.duelsenjoyer.client.util.cape.CapeB.a(var2.a(), com.duelsenjoyer.client.util.cape.CapeB::c);
         } else {
            this.f("del" + var2.a());
         }
      });
   }

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = this.f_h;
      if (this.f_ad && !this.b(var2, var3, var4, var5)) {
         this.f_ab += 40.0F * var6;
      }

      this.f_aa = this.f_aa + (this.f_ab - this.f_aa) * (1.0F - (float)Math.exp(-var6 * 10.0F));
      if (!this.b(var2, var3, var4, var5)) {
         this.f_ae = 0.0 / 0.0;
      }

      this.a(var2, var3, var4, var5, null, (var1x, var3x) -> {
         if (!Double.isNaN(this.f_ae)) {
            this.f_ab = this.f_ab - (float)(var1x - this.f_ae) * 2.2F;
            this.f_aa = this.f_ab;
            this.f_ac = Math.max(-25.0F, Math.min(30.0F, this.f_ac + (float)(var3x - this.f_af) * 0.8F));
            this.f_ad = false;
         }

         this.f_ae = var1x;
         this.f_af = var3x;
      }, null);
      LocalPlayer var7 = this.minecraft.player;
      boolean var8 = false;
      if (var7 != null) {
         try {
            var8 = this.a(var1, var7, var2, var3, var4, var5);
         } catch (Throwable var14) {
         }
      }

      if (!var8) {
         float var9 = var5 - var3 - 30.0F;
         float var10 = var9 * 10.0F / 16.0F;
         float var11 = (var2 + var4 - var10) / 2.0F;
         float var12 = var3 + 12.0F;
         this.a(var1, com.duelsenjoyer.client.util.cape.CapeA.f_c, var11, var12, var10, var9);
         String var13 = com.duelsenjoyer.client.Lang.a("Join a world for the 3D preview");
         this.a(var1, this.a(var13, var4 - var2 - 8.0F), (float)((var2 + var4 - Math.min(this.b(var13), var4 - var2 - 8.0F)) / 2.0F), var5 - 13.0F, h());
      } else {
         String var15 = com.duelsenjoyer.client.Lang.a("Drag to turn");
         this.a(var1, var15, (float)((var2 + var4 - this.b(var15)) / 2.0F), var5 - 11.0F, Render2DUtil.a(h(), 0.7F));
      }
   }

   private boolean a(GuiGraphicsExtractor var1, LocalPlayer var2, float var3, float var4, float var5, float var6) {
      EntityRenderDispatcher var7 = Minecraft.getInstance().getEntityRenderDispatcher();
      EntityRenderer var8 = var7.getRenderer(var2);
      EntityRenderState var9 = var8.createRenderState(var2, 1.0F);
      if (var9 instanceof LivingEntityRenderState var10) {
         var10.bodyRot = 180.0F + this.f_aa;
         var10.yRot = 0.0F;
         var10.xRot = var10.pose == Pose.FALL_FLYING ? 0.0F : -this.f_ac * 0.5F;
         var10.boundingBoxWidth = var10.boundingBoxWidth / var10.scale;
         var10.boundingBoxHeight = var10.boundingBoxHeight / var10.scale;
         var10.scale = 1.0F;
         var10.nameTag = null;
         Quaternionf var11 = new Quaternionf().rotateX(this.f_ac * 0.017453292F);
         Quaternionf var12 = new Quaternionf().rotateZ(3.1415927F).mul(var11);
         int var13 = Math.round(var3 * this.f_c);
         int var14 = Math.round(var4 * this.f_c);
         int var15 = Math.round(var5 * this.f_c);
         int var16 = Math.round((var6 - 12.0F) * this.f_c);
         float var17 = (var16 - var14) * 0.42F;
         var1.entity(var9, var17, new Vector3f(0.0F, var9.boundingBoxHeight / 2.0F + 0.0625F, 0.0F), var12, var11, var13, var14, var15, var16);
         return true;
      } else {
         return false;
      }
   }

   private void f(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.a(
         var1,
         "view",
         var2,
         var3,
         var4 - var2,
         18.0F,
         new String[]{
            com.duelsenjoyer.client.Lang.a("Outside"),
            com.duelsenjoyer.client.Lang.a("Inside"),
            com.duelsenjoyer.client.Lang.a("Elytra"),
            com.duelsenjoyer.client.Lang.a("Texture")
         },
         this.f_C,
         var1x -> this.f_C = var1x
      );
      com.duelsenjoyer.client.util.cape.CapeA.I_a var6 = this.l();
      float var7 = var3 + 26.0F;
      float var8 = var5 - 40.0F;
      float var9 = (float)Math.max(1.0, Math.floor(Math.min((var4 - var2 - 16.0F) / var6.d(), (var8 - var7 - 12.0F) / var6.e())));
      float var10 = var9 * var6.d();
      float var11 = var9 * var6.e();
      float var12 = Math.round(var2 + (var4 - var2 - var10) / 2.0F);
      float var13 = Math.round(var7 + (var8 - var7 - var11) / 2.0F);
      this.f_R = var12;
      this.f_S = var13;
      this.f_T = var9;
      this.f_U = var6;
      boolean var14 = this.a(var12, var13, var12 + var10, var13 + var11);
      float var15 = this.a("canvas", var14 || this.f_V);
      Render2DUtil.a(var1, var12 - 7.0F, var13 - 7.0F, var12 + var10 + 7.0F, var13 + var11 + 7.0F, 8.0F, 0.35F);
      Render2DUtil.a(var1, var12 - 7.0F, var13 - 7.0F, var12 + var10 + 7.0F, var13 + var11 + 7.0F, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), Render2DUtil.a(-16777216, 0.28F));
      Render2DUtil.a(
         var1,
         var12 - 7.0F,
         var13 - 7.0F,
         var12 + var10 + 7.0F,
         var13 + var11 + 7.0F,
         com.duelsenjoyer.client.theme.ThemeManager.b(9.0F),
         0.6F,
         Render2DUtil.a(Render2DUtil.a(-1, e(), var15), 0.08F + 0.45F * var15)
      );
      this.b(var1, var12, var13, var12 + var10, var13 + var11, Math.max(var9, var10 / 16.0F));
      this.a(var1, var6, var12, var13, var10, var11);
      if (this.f_F && var9 >= 5.0F) {
         int var16 = Render2DUtil.a(-1, var9 >= 10.0F ? 0.1F : 0.06F);

         for (int var17 = 1; var17 < var6.d(); var17++) {
            Render2DUtil.a(var1, var12 + var17 * var9, var13, var12 + var17 * var9 + 0.5F, var13 + var11, var16);
         }

         for (int var26 = 1; var26 < var6.e(); var26++) {
            Render2DUtil.a(var1, var12, var13 + var26 * var9, var12 + var10, var13 + var26 * var9 + 0.5F, var16);
         }
      }

      if (this.f_C == 3 || this.f_C == 2) {
         com.duelsenjoyer.client.util.cape.CapeA.I_a[] var23 = this.f_C == 3
            ? new com.duelsenjoyer.client.util.cape.CapeA.I_a[]{
               com.duelsenjoyer.client.util.cape.CapeA.f_c,
               com.duelsenjoyer.client.util.cape.CapeA.f_d,
               com.duelsenjoyer.client.util.cape.CapeA.f_j,
               com.duelsenjoyer.client.util.cape.CapeA.f_k
            }
            : new com.duelsenjoyer.client.util.cape.CapeA.I_a[]{com.duelsenjoyer.client.util.cape.CapeA.f_j, com.duelsenjoyer.client.util.cape.CapeA.f_k};

         for (com.duelsenjoyer.client.util.cape.CapeA.I_a var20 : var23) {
            float var21 = var12 + (var20.b() - var6.b()) * var9;
            float var22 = var13 + (var20.c() - var6.c()) * var9;
            Render2DUtil.a(var1, var21, var22, var21 + var20.d() * var9, var22 + var20.e() * var9, 1.0F, 0.6F, Render2DUtil.a(e(), 0.55F));
         }
      }

      this.f_Y = -1;
      if (var14) {
         int var24 = var6.b() + (int)Math.floor((this.f_f - var12) / var9);
         int var28 = var6.c() + (int)Math.floor((this.f_g - var13) / var9);
         if (var6.a(var24, var28)) {
            this.f_Y = var24;
            this.f_Z = var28;
            this.a(var1, var6, var24, var28, var12, var13, var9, 0.95F);
            if (this.f_E) {
               int var30 = com.duelsenjoyer.client.util.cape.CapeA.b(var24, var28);
               if (var30 != var24 && var6.a(var30, var28)) {
                  this.a(var1, var6, var30, var28, var12, var13, var9, 0.45F);
               }
            }
         }
      }

      this.a(var12, var13, var12 + var10, var13 + var11, null, (var1x, var3x) -> this.a(var1x, var3x), () -> this.b(this.f_f, this.f_g));
      float var25 = var5 - 34.0F;
      float var29 = (var4 - var2 - 8.0F) / 2.0F;
      com.duelsenjoyer.client.setting.Setting<Boolean> var31 = this.f_B.d();
      com.duelsenjoyer.client.setting.Setting<Boolean> var32 = this.f_B.e();
      this.b(var1, var2, var25, var29, "Edges follow", (Boolean)var31.get(), () -> {
         var31.set(!(Boolean)var31.get());
         this.k();
         com.duelsenjoyer.client.module.render.CapeDesigner.u();
      });
      this.b(var1, var2 + var29 + 8.0F, var25, var29, "Elytra follows", (Boolean)var32.get(), () -> {
         var32.set(!(Boolean)var32.get());
         this.k();
         com.duelsenjoyer.client.module.render.CapeDesigner.u();
      });
      String var33 = this.f_C == 2 && var32.get()
         ? com.duelsenjoyer.client.Lang.a("Painting here switches \"Elytra follows\" off.")
         : com.duelsenjoyer.client.Lang.a("Left paint · right click picks the colour · Ctrl+Z / Ctrl+Y");
      String var34 = this.f_Y >= 0 ? this.f_Y + ", " + this.f_Z : "";
      this.a(var1, this.a(var33, var4 - var2 - this.b(var34) - 10.0F), (float)var2, var5 - 10.0F, Render2DUtil.a(h(), 0.85F));
      this.a(var1, var34, (float)(var4 - this.b(var34)), var5 - 10.0F, i());
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.cape.CapeA.I_a var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      float var9 = var5 + (var3 - var2.b()) * var7;
      float var10 = var6 + (var4 - var2.c()) * var7;
      if (this.f_D == 0) {
         Render2DUtil.a(var1, var9, var10, var9 + var7, var10 + var7, Render2DUtil.a(this.f_G, 0.55F * var8));
      }

      Render2DUtil.a(var1, var9 - 0.5F, var10 - 0.5F, var9 + var7 + 0.5F, var10 + var7 + 0.5F, Math.min(2.0F, var7 / 3.0F), 0.8F, Render2DUtil.a(-1, var8));
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.cape.CapeA.I_a var2, float var3, float var4, float var5, float var6) {
      if (com.duelsenjoyer.client.module.render.CapeDesigner.x()) {
         Matrix3x2fStack var7 = var1.pose();
         var7.pushMatrix();
         var7.translate(var3, var4);
         var7.scale(var5 / var2.d(), var6 / var2.e());
         var1.blit(
            RenderPipelines.GUI_TEXTURED, com.duelsenjoyer.client.module.render.CapeDesigner.f_m, 0, 0, var2.b(), var2.c(), var2.d(), var2.e(), var2.d(), var2.e(), 64, 32, -1
         );
         var7.popMatrix();
      }
   }

   private int c(double var1) {
      return this.f_U.b() + (int)Math.floor((var1 - this.f_R) / this.f_T);
   }

   private int d(double var1) {
      return this.f_U.c() + (int)Math.floor((var1 - this.f_S) / this.f_T);
   }

   private void a(double var1, double var3) {
      int var5 = this.c(var1);
      int var6 = this.d(var3);
      if (this.f_D == 2) {
         this.b(var1, var3);
      } else {
         if (!this.f_V) {
            this.f_V = true;
            this.f_W = -2147483648;
            if (!this.f_U.a(var5, var6)) {
               return;
            }

            this.m();
            this.b(var5, var6);
            if (this.f_D == 1) {
               int[] var14 = com.duelsenjoyer.client.module.render.CapeDesigner.t();
               boolean var15 = com.duelsenjoyer.client.util.cape.CapeA.b(var14, var5, var6, this.f_G);
               if (this.f_E) {
                  int var16 = com.duelsenjoyer.client.util.cape.CapeA.b(var5, var6);
                  var15 |= com.duelsenjoyer.client.util.cape.CapeA.b(var14, var16, var6, this.f_G);
               }

               if (var15) {
                  com.duelsenjoyer.client.module.render.CapeDesigner.u();
               }

               return;
            }
         }

         if (this.f_D == 0) {
            int var7 = this.f_W == -2147483648 ? var5 : this.f_W;
            int var8 = this.f_W == -2147483648 ? var6 : this.f_X;
            int var9 = Math.max(Math.abs(var5 - var7), Math.abs(var6 - var8));
            boolean var10 = false;

            for (int var11 = 0; var11 <= var9; var11++) {
               int var12 = var9 == 0 ? var5 : Math.round(var7 + (var5 - var7) * ((float)var11 / var9));
               int var13 = var9 == 0 ? var6 : Math.round(var8 + (var6 - var8) * ((float)var11 / var9));
               var10 |= this.a(var12, var13);
            }

            this.f_W = var5;
            this.f_X = var6;
            if (var10) {
               com.duelsenjoyer.client.module.render.CapeDesigner.u();
            }
         }
      }
   }

   private boolean a(int var1, int var2) {
      if (!this.f_U.a(var1, var2)) {
         return false;
      }

      int[] var3 = com.duelsenjoyer.client.module.render.CapeDesigner.t();
      boolean var4 = false;
      if (com.duelsenjoyer.client.util.cape.CapeA.a(var3, var1, var2) != this.f_G) {
         com.duelsenjoyer.client.util.cape.CapeA.a(var3, var1, var2, this.f_G);
         var4 = true;
      }

      if (this.f_E) {
         int var5 = com.duelsenjoyer.client.util.cape.CapeA.b(var1, var2);
         if (com.duelsenjoyer.client.util.cape.CapeA.a(var3, var5, var2) != this.f_G) {
            com.duelsenjoyer.client.util.cape.CapeA.a(var3, var5, var2, this.f_G);
            var4 = true;
         }
      }

      return var4;
   }

   private void b(int var1, int var2) {
      com.duelsenjoyer.client.util.cape.CapeA.I_a var3 = com.duelsenjoyer.client.util.cape.CapeA.a(var1, var2);
      if (var3 != null) {
         com.duelsenjoyer.client.setting.Setting var4 = this.f_B.e();
         com.duelsenjoyer.client.setting.Setting var5 = this.f_B.d();
         if (var3.a().equals("Elytra") && (Boolean)var4.get()) {
            var4.set(false);
            this.k();
            this.b(com.duelsenjoyer.client.Lang.a("Elytra is painted by hand now."), false);
         } else if ((
               var3 == com.duelsenjoyer.client.util.cape.CapeA.f_e
                  || var3 == com.duelsenjoyer.client.util.cape.CapeA.f_f
                  || var3 == com.duelsenjoyer.client.util.cape.CapeA.f_g
                  || var3 == com.duelsenjoyer.client.util.cape.CapeA.f_h
            )
            && (Boolean)var5.get()) {
            var5.set(false);
            this.k();
            this.b(com.duelsenjoyer.client.Lang.a("Edges are painted by hand now."), false);
         }
      }
   }

   private void b(double var1, double var3) {
      int var5 = this.c(var1);
      int var6 = this.d(var3);
      if (this.f_U.a(var5, var6)) {
         this.a(com.duelsenjoyer.client.util.cape.CapeA.a(com.duelsenjoyer.client.module.render.CapeDesigner.t(), var5, var6) | 0xFF000000);
      }
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      this.f_V = false;
      this.f_W = -2147483648;
      return super.mouseReleased(var1);
   }

   private void g(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      float var7 = Math.max(410.0F, this.f_al);
      float var8 = this.f_M.a(var7 - (var5 - var3), this.f_h);
      this.f_N = var2;
      this.f_O = var4;
      this.f_P = var3;
      this.f_Q = var5;
      Render2DUtil.a(var1, var2 - 10.0F, var3, var2 - 9.4F, var5, Render2DUtil.a(-1, 0.05F));
      this.a(var1, var2 - 3.0F, var3 - 2.0F, var4 + 3.0F, var5);
      float var9 = var3 - var8;
      this.a(var1, "Tools", var2, var9);
      var9 += 14.0F;
      float var10 = (var6 - 10.0F) / 3.0F;
      String[] var11 = new String[]{
         com.duelsenjoyer.client.Lang.a("Pen") + " (B)", com.duelsenjoyer.client.Lang.a("Fill") + " (G)", com.duelsenjoyer.client.Lang.a("Picker") + " (I)"
      };

      for (int var12 = 0; var12 < 3; var12++) {
         this.a(var1, var12, var2 + var12 * (var10 + 5.0F), var9, var10, 26.0F, var11[var12]);
      }

      var9 += 32.0F;
      float var49 = (var6 - 5.0F) / 2.0F;
      this.a(var1, var2, var9, var49, 16.0F, com.duelsenjoyer.client.Lang.a("Mirror") + " (M)", this.f_E, () -> this.f_E = !this.f_E);
      this.a(var1, var2 + var49 + 5.0F, var9, var49, 16.0F, com.duelsenjoyer.client.Lang.a("Grid"), this.f_F, () -> this.f_F = !this.f_F);
      var9 += 24.0F;
      this.a(var1, "Colour", var2, var9);
      var9 += 14.0F;
      float var13 = 56.0F;
      int var14 = com.duelsenjoyer.client.util.cape.CapeA.a(this.f_H, 1.0F, 1.0F);
      Render2DUtil.a(var1, var2 - 0.5F, var9 - 0.5F, var4 + 0.5F, var9 + var13 + 0.5F, 4.0F, Render2DUtil.a(-1, 0.1F));
      Render2DUtil.b(var1, var2, var9, var4, var9 + var13, -1, var14);
      Render2DUtil.a(var1, var2, var9, var4, var9 + var13, 0, -16777216);
      float var15 = var2 + this.f_I * var6;
      float var16 = var9 + (1.0F - this.f_J) * var13;
      Render2DUtil.b(var1, var15, var16, 4.0F, 1.2F, -1);
      Render2DUtil.b(var1, var15, var16, 5.0F, 0.8F, -2147483648);
      float var17 = var9;
      this.a(var2, var9, var4, var9 + var13, null, (var5x, var7x) -> {
         this.f_I = (float)Math.max(0.0, Math.min(1.0, (var5x - var2) / var6));
         this.f_J = (float)Math.max(0.0, Math.min(1.0, 1.0 - (var7x - var17) / var13));
         this.f_G = com.duelsenjoyer.client.util.cape.CapeA.a(this.f_H, this.f_I, this.f_J);
      }, null);
      var9 += var13 + 7.0F;
      float var18 = 8.0F;

      for (int var19 = 0; var19 < 6; var19++) {
         float var20 = var2 + var6 * var19 / 6.0F;
         float var21 = var2 + var6 * (var19 + 1) / 6.0F;
         Render2DUtil.b(
            var1,
            var20,
            var9,
            var21 + (var19 < 5 ? 0.4F : 0.0F),
            var9 + var18,
            com.duelsenjoyer.client.util.cape.CapeA.a(var19 / 6.0F, 1.0F, 1.0F),
            com.duelsenjoyer.client.util.cape.CapeA.a((var19 + 1) / 6.0F, 1.0F, 1.0F)
         );
      }

      float var50 = var2 + this.f_H * var6;
      Render2DUtil.a(var1, var50 - 1.5F, var9 - 1.5F, var50 + 1.5F, var9 + var18 + 1.5F, 1.5F, -1);
      this.a(var2, var9 - 2.0F, var4, var9 + var18 + 2.0F, null, (var3x, var5x) -> {
         this.f_H = (float)Math.max(0.0, Math.min(0.9999, (var3x - var2) / var6));
         if (this.f_I < 0.05F) {
            this.f_I = 1.0F;
         }

         if (this.f_J < 0.05F) {
            this.f_J = 1.0F;
         }

         this.f_G = com.duelsenjoyer.client.util.cape.CapeA.a(this.f_H, this.f_I, this.f_J);
      }, null);
      var9 += var18 + 7.0F;
      Render2DUtil.a(var1, var2, var9, var2 + 20.0F, var9 + 20.0F, 3.0F, this.f_G);
      Render2DUtil.a(var1, var2 - 0.5F, var9 - 0.5F, var2 + 20.5F, var9 + 20.5F, 3.0F, 0.6F, Render2DUtil.a(-1, 0.3F));
      String var51 = String.format(Locale.ROOT, "#%06X", this.f_G & 16777215);
      this.b(var1, var51, var2 + 27.0F, var9 + 6.0F, g());
      var9 += 27.0F;
      float var52 = (var6 - 18.0F) / 10.0F;

      for (int var22 = 0; var22 < f_A.length; var22++) {
         this.a(var1, var2 + var22 % 10 * (var52 + 2.0F), var9 + var22 / 10 * (var52 + 2.0F), var52, f_A[var22]);
      }

      var9 += 2.0F * (var52 + 2.0F) + 2.0F;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Theme"), (float)var2, var9 + (var52 - 8.0F) / 2.0F, h());
      int var53 = com.duelsenjoyer.client.theme.ThemeManager.f_b | 0xFF000000;
      int var23 = com.duelsenjoyer.client.theme.ThemeManager.f_c | 0xFF000000;
      int[] var24 = new int[]{
         var53,
         com.duelsenjoyer.client.util.cape.CapeA.a(var53, var23, 0.5F),
         var23,
         com.duelsenjoyer.client.util.cape.CapeA.a(var53, 0.5F),
         com.duelsenjoyer.client.util.cape.CapeA.a(var23, 1.4F)
      };
      float var25 = var4 - var24.length * (var52 + 2.0F) + 2.0F;

      for (int var26 = 0; var26 < var24.length; var26++) {
         this.a(var1, var25 + var26 * (var52 + 2.0F), var9, var52, var24[var26]);
      }

      var9 += var52 + 10.0F;
      this.a(var1, "Presets", var2, var9);
      var9 += 14.0F;
      byte var54 = 4;
      float var27 = 5.0F;
      float var28 = (var6 - (var54 - 1) * var27) / var54;
      float var29 = var28 * 1.6F;
      float var30 = var29 + 15.0F;
      String var31 = com.duelsenjoyer.client.theme.ThemePreset.get(com.duelsenjoyer.client.theme.ThemeManager.f_o).display;

      for (int var32 = 0; var32 < com.duelsenjoyer.client.util.cape.CapeA.f_q.length; var32++) {
         String var33 = com.duelsenjoyer.client.util.cape.CapeA.f_q[var32];
         float var34 = var2 + var32 % var54 * (var28 + var27);
         float var35 = var9 + var32 / var54 * var30;
         this.a(var1, var33, var34, var35, var28, var29, var33.equals(var31));
      }

      var9 += (com.duelsenjoyer.client.util.cape.CapeA.f_q.length + var54 - 1) / var54 * var30 + 6.0F;
      this.a(var1, "History", var2, var9);
      var9 += 14.0F;
      float var55 = (var6 - 10.0F) / 3.0F;
      this.a(var1, var2, var9, var55, 20.0F, "back", com.duelsenjoyer.client.Lang.a("Undo"), 0, !this.f_K.isEmpty(), this::n);
      this.a(var1, var2 + var55 + 5.0F, var9, var55, 20.0F, "refresh", com.duelsenjoyer.client.Lang.a("Redo"), 0, !this.f_L.isEmpty(), this::o);
      boolean var56 = this.e("clear");
      this.a(
         var1,
         var2 + 2.0F * (var55 + 5.0F),
         var9,
         var55,
         20.0F,
         "trash",
         var56 ? com.duelsenjoyer.client.Lang.a("Sure?") : com.duelsenjoyer.client.Lang.a("Clear"),
         var56 ? 2 : 0,
         true,
         () -> {
            if (this.e("clear")) {
               this.f_ah = null;
               this.p();
            } else {
               this.f("clear");
            }
         }
      );
      var9 += 28.0F;
      this.f_al = var9 + var8 - var3;
      this.a(var1);
      this.a(var1, this.f_M, var4 + 5.0F, var3, var5, var7);
   }

   private void a(GuiGraphicsExtractor var1, int var2, float var3, float var4, float var5, float var6, String var7) {
      boolean var8 = this.f_D == var2;
      boolean var9 = this.a(var3, var4, var3 + var5, var4 + var6);
      float var10 = this.a("tool" + var2, var9);
      float var11 = this.a("tools" + var2, var8);
      if (var11 > 0.01F) {
         Render2DUtil.b(var1, var3 + var5 / 2.0F, var4 + var6 / 2.0F, var5 * 0.8F, Render2DUtil.a(e(), 0.22F * var11));
      }

      Render2DUtil.a(
         var1,
         var3,
         var4,
         var3 + var5,
         var4 + var6,
         com.duelsenjoyer.client.theme.ThemeManager.b(7.0F),
         Render2DUtil.a(Render2DUtil.a(-1, 0.05F + 0.07F * var10), Render2DUtil.a(e(), 0.88F), var11)
      );
      Render2DUtil.a(
         var1,
         var3,
         var4,
         var3 + var5,
         var4 + var6,
         com.duelsenjoyer.client.theme.ThemeManager.b(7.0F),
         0.6F,
         Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, e(), var10), -1, var11), 0.08F + 0.4F * var10 + 0.2F * var11)
      );
      int var12 = Render2DUtil.a(Render2DUtil.a(h(), g(), var10), -1, var11);
      float var13 = var3 + var5 / 2.0F;
      float var14 = var4 + var6 / 2.0F;
      float var15 = 7.0F;
      switch (var2) {
         case 0:
            Render2DUtil.b(var1, var13 - var15 * 0.55F, var14 + var15 * 0.55F, var13 + var15 * 0.7F, var14 - var15 * 0.7F, 2.2F, var12);
            Render2DUtil.c(
               var1,
               var13 - var15 * 0.95F,
               var14 + var15 * 0.95F,
               var13 - var15 * 0.75F,
               var14 + var15 * 0.25F,
               var13 - var15 * 0.25F,
               var14 + var15 * 0.75F,
               var12
            );
            break;
         case 1:
            float var16 = var15 * 0.62F;
            Render2DUtil.b(var1, var13 - var16 - 1.0F, var14, var13 - 1.0F, var14 - var16, 1.4F, var12);
            Render2DUtil.b(var1, var13 - 1.0F, var14 - var16, var13 + var16 - 1.0F, var14, 1.4F, var12);
            Render2DUtil.b(var1, var13 + var16 - 1.0F, var14, var13 - 1.0F, var14 + var16, 1.4F, var12);
            Render2DUtil.b(var1, var13 - 1.0F, var14 + var16, var13 - var16 - 1.0F, var14, 1.4F, var12);
            Render2DUtil.a(var1, var13 + var15 * 0.8F, var14 + var15 * 0.55F, 1.7F, var12);
            break;
         default:
            Render2DUtil.b(var1, var13 - var15 * 0.75F, var14 + var15 * 0.75F, var13 + var15 * 0.25F, var14 - var15 * 0.25F, 1.6F, var12);
            Render2DUtil.a(var1, var13 + var15 * 0.45F, var14 - var15 * 0.45F, var15 * 0.38F, var12);
      }

      this.a(var3, var4, var3 + var5, var4 + var6, () -> this.f_D = var2, null, null);
      if (var9) {
         this.d(var7);
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5) {
      boolean var6 = this.a(var2, var3, var2 + var4, var3 + var4);
      boolean var7 = (var5 | 0xFF000000) == (this.f_G | 0xFF000000);
      float var8 = this.a("sw" + Math.round(var2) + ":" + Math.round(var3), var6);
      float var9 = 1.2F * var8;
      Render2DUtil.a(var1, var2 - var9, var3 - var9, var2 + var4 + var9, var3 + var4 + var9, 3.0F, var5);
      if (var7 || var8 > 0.01F) {
         Render2DUtil.a(
            var1,
            var2 - var9 - 1.2F,
            var3 - var9 - 1.2F,
            var2 + var4 + var9 + 1.2F,
            var3 + var4 + var9 + 1.2F,
            4.0F,
            1.0F,
            Render2DUtil.a(var7 ? -1 : e(), var7 ? 0.95F : 0.7F * var8)
         );
      }

      this.a(var2, var3, var2 + var4, var3 + var4, () -> this.a(var5), null, null);
   }

   private void a(int var1) {
      this.f_G = var1 | 0xFF000000;
      float var2 = (var1 >> 16 & 0xFF) / 255.0F;
      float var3 = (var1 >> 8 & 0xFF) / 255.0F;
      float var4 = (var1 & 0xFF) / 255.0F;
      float var5 = Math.max(var2, Math.max(var3, var4));
      float var6 = Math.min(var2, Math.min(var3, var4));
      float var7 = var5 - var6;
      this.f_J = var5;
      this.f_I = var5 > 0.0F ? var7 / var5 : 0.0F;
      if (var7 > 1.0E-4F) {
         float var8;
         if (var5 == var2) {
            var8 = (var3 - var4) / var7 % 6.0F;
         } else if (var5 == var3) {
            var8 = (var4 - var2) / var7 + 2.0F;
         } else {
            var8 = (var2 - var3) / var7 + 4.0F;
         }

         this.f_H = (var8 / 6.0F % 1.0F + 1.0F) % 1.0F;
      }
   }

   private void m() {
      this.f_K.push((int[])com.duelsenjoyer.client.module.render.CapeDesigner.t().clone());

      while (this.f_K.size() > 64) {
         this.f_K.removeLast();
      }

      this.f_L.clear();
   }

   private void n() {
      if (!this.f_K.isEmpty()) {
         this.f_L.push((int[])com.duelsenjoyer.client.module.render.CapeDesigner.t().clone());
         com.duelsenjoyer.client.module.render.CapeDesigner.a(this.f_K.pop());
      }
   }

   private void o() {
      if (!this.f_L.isEmpty()) {
         this.f_K.push((int[])com.duelsenjoyer.client.module.render.CapeDesigner.t().clone());
         com.duelsenjoyer.client.module.render.CapeDesigner.a(this.f_L.pop());
      }
   }

   private void p() {
      this.m();
      int[] var1 = com.duelsenjoyer.client.module.render.CapeDesigner.t();

      com.duelsenjoyer.client.util.cape.CapeA.I_a[] var2 = switch (this.f_C) {
         case 1 -> new com.duelsenjoyer.client.util.cape.CapeA.I_a[]{com.duelsenjoyer.client.util.cape.CapeA.f_d};
         case 2 -> new com.duelsenjoyer.client.util.cape.CapeA.I_a[]{
            com.duelsenjoyer.client.util.cape.CapeA.f_j,
            com.duelsenjoyer.client.util.cape.CapeA.f_k,
            com.duelsenjoyer.client.util.cape.CapeA.f_l,
            com.duelsenjoyer.client.util.cape.CapeA.f_m,
            com.duelsenjoyer.client.util.cape.CapeA.f_n,
            com.duelsenjoyer.client.util.cape.CapeA.f_o
         };
         case 3 -> new com.duelsenjoyer.client.util.cape.CapeA.I_a[]{com.duelsenjoyer.client.util.cape.CapeA.f_p};
         default -> new com.duelsenjoyer.client.util.cape.CapeA.I_a[]{com.duelsenjoyer.client.util.cape.CapeA.f_c};
      };

      for (com.duelsenjoyer.client.util.cape.CapeA.I_a var6 : var2) {
         for (int var7 = var6.c(); var7 < var6.c() + var6.e(); var7++) {
            for (int var8 = var6.b(); var8 < var6.b() + var6.d(); var8++) {
               com.duelsenjoyer.client.util.cape.CapeA.a(var1, var8, var7, this.f_G);
            }
         }
      }

      com.duelsenjoyer.client.module.render.CapeDesigner.u();
   }

   private boolean e(String var1) {
      return var1.equals(this.f_ah) && System.currentTimeMillis() - this.f_ai < 3000L;
   }

   private void f(String var1) {
      this.f_ah = var1;
      this.f_ai = System.currentTimeMillis();
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      if (var1 >= this.f_N - 4.0F && var1 <= this.f_O + 8.0F && var3 >= this.f_P && var3 <= this.f_Q) {
         this.f_M.a((float)(-var5 * 24.0));
         return true;
      } else if (var1 < this.f_R - 20.0F) {
         int var7 = Math.max(1, (com.duelsenjoyer.client.util.cape.CapeB.b().size() + 4) / 5);
         this.f_ag = Math.max(0, Math.min(var7 - 1, this.f_ag + (var5 < 0.0 ? 1 : -1)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (this.f_j == null) {
         int var2 = var1.key();
         if (var1.hasControlDownWithQuirk()) {
            int var3 = var1.shortcutKey();
            if (var3 == 122 && !var1.hasShiftDown()) {
               this.n();
               return true;
            }

            if (var3 == 121 || var3 == 122) {
               this.o();
               return true;
            }
         } else {
            switch (var2) {
               case 5:
                  this.f_D = 0;
                  return true;
               case 10:
                  this.f_D = 1;
                  return true;
               case 12:
                  this.f_D = 2;
                  return true;
               case 16:
                  this.f_E = !this.f_E;
                  return true;
            }
         }
      }

      return super.keyPressed(var1);
   }

   @Override
   public void onClose() {
      com.duelsenjoyer.client.module.render.CapeDesigner.v();
      super.onClose();
   }

   private static final class I_a {
      static float a(float var0) {
         var0 %= 360.0F;
         if (var0 >= 180.0F) {
            var0 -= 360.0F;
         }

         if (var0 < -180.0F) {
            var0 += 360.0F;
         }

         return var0;
      }
   }
}
