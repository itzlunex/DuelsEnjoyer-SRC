package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import com.mojang.blaze3d.platform.NativeImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import org.joml.Matrix3x2fStack;

public final class PackCreatorPanel extends BaseGuiScreen {
   private static final float f_p = 700.0F;
   private static final float f_q = 420.0F;
   private static final float f_r = 150.0F;
   private static final int[] f_s = new int[]{16, 32, 64};
   private static final int f_t = 0;
   private static final int f_u = 1;
   private static final int f_v = 2;
   private static final int f_w = 3;
   private static final int[] f_x = new int[]{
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
   private PackCreatorPanel.I_b f_y = PackCreatorPanel.I_b.PACKS;
   private long f_z;
   private com.duelsenjoyer.client.util.pack.PackD f_A;
   private com.duelsenjoyer.client.util.pack.PackD.I_a f_B;
   private int f_C;
   private int f_D = 0;
   private int f_E = -1;
   private float f_F;
   private float f_G;
   private float f_H = 1.0F;
   private final Deque<Integer> f_I = new ArrayDeque<>();
   private boolean f_J = true;
   private boolean f_K = true;
   private final Map<com.duelsenjoyer.client.util.pack.PackD.I_a, PackCreatorPanel.I_d> f_L = new IdentityHashMap<>();
   private final PackCreatorPanel.I_d f_M = new PackCreatorPanel.I_d();
   private int[] f_N;
   private int f_O;
   private int f_P;
   private int f_Q;
   private final Deque<PackCreatorPanel.I_c> f_R = new ArrayDeque<>();
   private final Deque<PackCreatorPanel.I_c> f_S = new ArrayDeque<>();
   private boolean f_T;
   private boolean f_U;
   private int f_V;
   private int f_W;
   private float f_X;
   private float f_Y;
   private float f_Z;
   private int f_aa = -1;
   private int f_ab = -1;
   private final BaseGuiScreen.I_d f_ac = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_ad = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_ae = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_af = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_ag = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_ah = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_ai = new BaseGuiScreen.I_d();
   private List<com.duelsenjoyer.client.util.pack.PackF.I_a> f_aj;
   private final Set<String> f_ak = new HashSet<>();
   private long f_al;
   private final BaseGuiScreen.I_c f_am = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_an = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_ao = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_ap = new BaseGuiScreen.I_c();
   private final BaseGuiScreen.I_c f_aq = new BaseGuiScreen.I_c();
   private final List<float[]> f_ar = new ArrayList<>();
   private final List<BaseGuiScreen.I_c> f_as = new ArrayList<>();
   private List<PackCreatorPanel.I_a> f_at;
   private final List<PackCreatorPanel.I_a> f_au = new ArrayList<>();
   private int f_av;
   private String f_aw;
   private final Map<String, String> f_ax = new HashMap<>();
   private String f_ay;
   private long f_az;
   private String f_aA = "";
   private boolean f_aB = true;
   private boolean f_aC;
   private String f_aD;
   private boolean f_aE = true;
   private String f_aF;
   private String f_aG;
   private boolean f_aH;
   private String f_aI;
   private String f_aJ;
   private int[] f_aK;
   private long f_aL = -9223372036854775808L;
   private long f_aM;
   private static int f_aN;
   private long f_aO;
   private long f_aP;
   private long f_aQ;
   private boolean f_aR = true;
   private long f_aS = System.currentTimeMillis();
   private int f_aT;
   private static int f_aU;

   public PackCreatorPanel(Screen var1) {
      super("Pack Creator", var1);
      this.f_ac.f_b = 40;
      this.f_ac.f_f = this::v;
      this.f_ad.f_b = 40;
      this.f_ad.f_e = () -> {
         this.f_aw = null;
         this.f_ao.a();
      };
      this.f_ae.f_b = 40;
      this.f_ae.f_e = () -> {
         String var1x = this.f_ae.a().trim();
         if (this.f_A != null && !var1x.isEmpty()) {
            this.f_A.f_c = var1x;
         }
      };
      this.f_ae.f_g = () -> {
         if (this.f_A != null) {
            this.f_ae.a(this.f_A.f_c);
            this.a(false);
         }
      };
      this.f_af.f_b = 120;
      this.f_af.f_e = () -> {
         if (this.f_A != null) {
            this.f_A.f_d = this.f_af.a();
         }
      };
      this.f_af.f_g = () -> this.a(false);
      this.f_ag.f_b = 40;
      this.f_ah.f_b = 120;
      this.f_ai.f_b = 64;
      this.f_ai.f_d = true;
   }

   public static void l() {
      Minecraft var0 = Minecraft.getInstance();
      var0.gui.setScreen(new PackCreatorPanel(var0.gui.screen()));
   }

   @Override
   protected int b() {
      return 720;
   }

   @Override
   protected int c() {
      return 440;
   }

   @Override
   protected void k() {
   }

   @Override
   protected BaseGuiScreen.I_d a_() {
      return this.f_y == PackCreatorPanel.I_b.BROWSE ? this.f_ad : null;
   }

   private boolean e(String var1) {
      return var1.equals(this.f_ay) && this.f_i - this.f_az < 3000L;
   }

   private void f(String var1) {
      this.f_ay = var1;
      this.f_az = System.currentTimeMillis();
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      if (this.f_aj == null) {
         this.t();
      } else if (this.f_i - this.f_al > 5000L) {
         this.u();
      }

      if (this.f_B != null && (this.f_A == null || !this.f_A.f_e.contains(this.f_B))) {
         this.f_B = null;
      }

      if (!this.a(this.f_y)) {
         this.f_y = this.f_A == null ? PackCreatorPanel.I_b.PACKS : PackCreatorPanel.I_b.BROWSE;
      }

      this.f_ar.clear();
      this.f_as.clear();
      this.f_aa = -1;
      float var7 = Math.round((this.f_d - 700.0F) / 2.0F);
      float var8 = Math.round((this.f_e - 420.0F) / 2.0F);
      float var9 = var7 + 700.0F;
      float var10 = var8 + 420.0F;
      this.a(var1, var7, var8, var9, var10, 150.0F);
      this.d(var1, var7, var8, var7 + 150.0F, var10);
      float var11 = var7 + 150.0F + 18.0F;
      float var12 = var9 - 18.0F;
      float var13 = Math.min(1.0F, (float)(this.f_i - this.f_z) / com.duelsenjoyer.client.theme.ThemeManager.a(260.0F));
      float var14 = Render2DUtil.b(var13);
      this.e(var1, var11, var8 + 15.0F, var12, var13);
      float var15 = (1.0F - var14) * 10.0F;
      float var16 = var8 + 64.0F + var15;
      float var17 = var10 - 16.0F + var15;
      switch (this.f_y) {
         case PACKS:
            this.f(var1, var11, var16, var12, var17);
            break;
         case BROWSE:
            this.g(var1, var11, var16, var12, var17);
            break;
         case PAINT:
            this.h(var1, var11, var16, var12, var17);
            break;
         case ANIMATION:
            this.j(var1, var11, var16, var12, var17);
            break;
         case MODEL:
            this.k(var1, var11, var16, var12, var17);
            break;
         case EXPORT:
            this.l(var1, var11, var16, var12, var17);
            break;
         case PUBLISH:
            this.m(var1, var11, var16, var12, var17);
      }

      if (var14 < 0.999F) {
         Render2DUtil.a(var1, var11 - 6.0F, var8 + 58.0F, var12 + 6.0F, var10 - 8.0F, Render2DUtil.a(j(), (1.0F - var14) * 0.9F));
      }
   }

   @Override
   protected float d() {
      return Math.round((this.f_e + 420.0F) / 2.0F) + 14.0F > this.f_e - 12.0F ? this.f_e - 22.0F : Math.round((this.f_e + 420.0F) / 2.0F) + 14.0F;
   }

   private void a(float var1, float var2, float var3, float var4, BaseGuiScreen.I_c var5) {
      this.f_ar.add(new float[]{var1, var2, var3, var4});
      this.f_as.add(var5);
   }

   private boolean a(PackCreatorPanel.I_b var1) {
      return switch (var1) {
         case PACKS -> true;
         case BROWSE, EXPORT, PUBLISH -> this.f_A != null;
         case PAINT, ANIMATION, MODEL -> this.f_A != null && this.f_B != null;
      };
   }

   private String b(PackCreatorPanel.I_b var1) {
      return this.f_A == null ? com.duelsenjoyer.client.Lang.a("Open or create a pack first.") : com.duelsenjoyer.client.Lang.a("Pick a texture first.");
   }

   private void c(PackCreatorPanel.I_b var1) {
      if (!this.a(var1)) {
         this.b(this.b(var1), true);
      } else if (var1 != this.f_y) {
         if (this.f_y == PackCreatorPanel.I_b.PAINT || this.f_y == PackCreatorPanel.I_b.ANIMATION || this.f_y == PackCreatorPanel.I_b.MODEL) {
            this.a(false);
         }

         this.f_y = var1;
         this.f_z = System.currentTimeMillis();
         ClickGuiScreen.a("tab");
         if (var1 == PackCreatorPanel.I_b.BROWSE) {
            this.L();
            this.a(this.f_ad);
         } else if (var1 == PackCreatorPanel.I_b.PUBLISH && this.f_ag.b() && this.f_A != null) {
            this.f_ag.a(this.f_A.f_c);
         }
      }
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = 26.0F;
      this.a(var1, "palette", var2 + 14.0F, var3 + 16.0F, var6);
      this.b(var1, this.b(com.duelsenjoyer.client.Lang.a("Pack Creator"), var4 - var2 - 54.0F), var2 + 48.0F, var3 + 19.0F, g());
      this.a(var1, this.a(com.duelsenjoyer.client.Lang.a("Resource packs"), var4 - var2 - 54.0F), var2 + 48.0F, var3 + 30.0F, h());
      PackCreatorPanel.I_b[] var7 = PackCreatorPanel.I_b.values();
      float var8 = 22.0F;
      float var9 = 3.0F;
      float[] var10 = new float[var7.length];
      float var11 = var3 + 60.0F;

      for (int var12 = 0; var12 < var7.length; var12++) {
         if (var7[var12] == PackCreatorPanel.I_b.EXPORT) {
            Render2DUtil.a(var1, var2 + 16.0F, var11 + 3.0F, var4 - 16.0F, var11 + 3.6F, Render2DUtil.a(-1, 0.06F));
            var11 += 9.0F;
         }

         var10[var12] = var11;
         var11 += var8 + var9;
      }

      int var32 = this.f_y.ordinal();
      float var13 = this.a("navTop", var10[var32], (float)22.0F);
      float var14 = this.a("navBot", var10[var32] + var8, (float)14.0F);
      float var15 = Math.min(var13, var14 - 6.0F);
      float var16 = Math.max(var14, var15 + 6.0F);
      float var17 = var2 + 9.0F;
      float var18 = var4 - 9.0F;
      Render2DUtil.b(var1, var17 + 18.0F, (var15 + var16) / 2.0F, 30.0F, Render2DUtil.a(e(), 0.18F * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e())));
      Render2DUtil.a(var1, var17, var15, var18, var16, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(e(), 0.24F));
      Render2DUtil.b(var1, var17 + 6.0F, var15 + 1.0F, var18 - 6.0F, var16 - 1.0F, Render2DUtil.a(e(), 0.1F), Render2DUtil.a(f(), 0.0F));
      Render2DUtil.a(var1, var17, var15, var18, var16, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), 0.6F, Render2DUtil.a(Render2DUtil.a(e(), -1, 0.35F), 0.34F));
      Render2DUtil.b(var1, var17 + 1.0F, (var15 + var16) / 2.0F, 8.0F, Render2DUtil.a(e(), 0.55F));
      Render2DUtil.a(var1, var17, var15 + 5.0F, var17 + 2.0F, var16 - 5.0F, 1.0F, Render2DUtil.a(e(), -1, 0.3F));

      for (int var19 = 0; var19 < var7.length; var19++) {
         PackCreatorPanel.I_b var20 = var7[var19];
         boolean var21 = this.a(var20);
         boolean var22 = var20 == this.f_y;
         float var23 = var10[var19];
         boolean var24 = this.a(var17, var23, var18, var23 + var8);
         float var25 = this.a("nav" + var19, var24 && !var22);
         if (var25 > 0.01F) {
            Render2DUtil.a(var1, var17, var23, var18, var23 + var8, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(-1, 0.05F * var25));
         }

         float var26 = this.a("nava" + var19, var22);
         int var27 = var22 ? -1 : Render2DUtil.a(h(), g(), var25);
         if (!var21) {
            var27 = Render2DUtil.a(h(), 0.45F);
         }

         float var28 = 2.0F * var25 + 1.0F * var26;
         this.a(var1, var20.icon, var17 + 10.0F + var28, var23 + (var8 - 12.0F) / 2.0F, 12.0F, var22 ? Render2DUtil.a(e(), -1, 0.45F) : var27);
         this.a(var1, this.a(com.duelsenjoyer.client.Lang.a(var20.label), var18 - var17 - 40.0F), var17 + 30.0F + var28, var23 + (var8 - 8.0F) / 2.0F, var27);
         if (var20 == PackCreatorPanel.I_b.PACKS && this.f_aj != null && !this.f_aj.isEmpty()) {
            this.a(var1, String.valueOf(this.f_aj.size()), var18 - 8.0F, var23 + var8 / 2.0F, var22);
         } else if (var20 == PackCreatorPanel.I_b.ANIMATION && this.f_B != null && this.f_B.f_e > 1) {
            this.a(var1, String.valueOf(this.f_B.f_e), var18 - 8.0F, var23 + var8 / 2.0F, var22);
         }

         PackCreatorPanel.I_b var29 = var20;
         this.a(var17, var23, var18, var23 + var8, () -> this.c(var29), null, null);
         if (var24 && !var21) {
            this.d(this.b(var20));
         }
      }

      if (this.f_A != null) {
         float var33 = var5 - 12.0F;
         float var34 = var33 - 44.0F;
         float var35 = var2 + 10.0F;
         float var36 = var4 - 10.0F;
         boolean var37 = this.a(var35, var34, var36, var33);
         float var38 = this.a("packcard", var37);
         Render2DUtil.a(var1, var35, var34, var36, var33, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(Render2DUtil.a(-1, e(), 0.3F * var38), 0.045F + 0.04F * var38));
         Render2DUtil.a(var1, var35, var34, var36, var33, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), 0.6F, Render2DUtil.a(Render2DUtil.a(-1, e(), var38), 0.08F + 0.3F * var38));
         float var39 = 28.0F;
         float var40 = var35 + 8.0F;
         float var41 = var34 + 8.0F;
         if (this.f_B != null) {
            this.a(var1, this.f_B, var40, var41, var39, 0, true);
         } else {
            this.a(var1, this.f_A.f_c, var40, var41, var39, true);
         }

         float var42 = var40 + var39 + 8.0F;
         float var43 = var36 - var42 - 6.0F;
         this.b(var1, this.b(this.f_A.f_c, var43), var42, var34 + 11.0F, g());
         boolean var30 = this.f_ak.contains(this.f_A.f_b);
         if (var30) {
            Render2DUtil.a(var1, var42 + 2.5F, var34 + 27.0F, 2.3F, -11870592);
         }

         String var31 = var30 ? com.duelsenjoyer.client.Lang.a("Applied") : com.duelsenjoyer.client.Lang.a("%d textures", this.f_A.f_e.size());
         this.a(var1, this.a(var31, var43 - (var30 ? 8.0F : 0.0F)), var42 + (var30 ? 8.0F : 0.0F), var34 + 23.0F, var30 ? Render2DUtil.a(-11870592, -1, 0.3F) : h());
         this.a(var35, var34, var36, var33, () -> this.c(PackCreatorPanel.I_b.PACKS), null, null);
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, boolean var5) {
      float var6 = Math.max(14.0F, this.b(var2) + 8.0F);
      Render2DUtil.a(var1, var3 - var6, var4 - 5.5F, var3, var4 + 5.5F, 5.5F, Render2DUtil.a(var5 ? -1 : e(), var5 ? 0.22F : 0.2F));
      this.a(var1, var2, var3 - var6 + (var6 - this.b(var2)) / 2.0F, var4 - 4.0F, var5 ? -1 : i());
   }

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = var5 < 1.0F ? (float)Math.sin(3.141592653589793 * var5) * (1.0F - var5) : 0.0F;
      this.a(var1, this.f_y.icon, var2, var3, 28.0F, (float)var6);
      String var7 = com.duelsenjoyer.client.Lang.a(this.f_y.label);
      float var8 = var4 - 28.0F;
      if (this.f_y == PackCreatorPanel.I_b.BROWSE) {
         var8 = var4 - 28.0F - 190.0F;
         this.a(var1, this.f_ad, var4 - 28.0F - 182.0F, var3 + 4.0F, 182.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Search blocks & items…"), "search");
      }

      this.c(var1, this.d(var7, var8 - var2 - 40.0F), var2 + 38.0F, var3 + 1.0F, g());
      this.a(var1, this.a(this.m(), var8 - var2 - 42.0F), var2 + 38.0F, var3 + 18.0F, h());
      this.a(var1, var4 - 20.0F, var3 + 4.0F, 20.0F, this::onClose);
      this.a(var1, var2, var4, var3 + 37.0F);
   }

   private String d(String var1, float var2) {
      if (this.a(var1) <= var2) {
         return var1;
      }

      String var3 = var1;

      while (var3.length() > 1 && this.a(var3 + "…") > var2) {
         var3 = var3.substring(0, var3.length() - 1);
      }

      return var3 + "…";
   }

   private String m() {
      return switch (this.f_y) {
         case PACKS -> this.f_A == null
            ? com.duelsenjoyer.client.Lang.a("Create a pack or open one of yours.")
            : this.f_A.f_c + " · " + com.duelsenjoyer.client.Lang.a("%d textures", this.f_A.f_e.size());
         case BROWSE -> com.duelsenjoyer.client.Lang.a("Pick any block or item to repaint it.");
         case PAINT -> this.f_B == null
            ? ""
            : this.b(this.f_B.f_a, this.f_B.f_b)
               + " · "
               + this.f_B.f_c
               + "×"
               + this.f_B.f_d
               + (this.f_B.f_e > 1 ? " · " + com.duelsenjoyer.client.Lang.a("%d frames", this.f_B.f_e) : "");
         case ANIMATION -> com.duelsenjoyer.client.Lang.a("Frames, speed and a live preview.");
         case MODEL -> com.duelsenjoyer.client.Lang.a("How big the item looks in inventories.");
         case EXPORT -> com.duelsenjoyer.client.Lang.a("Use the pack in game or save it as a file.");
         case PUBLISH -> com.duelsenjoyer.client.Lang.a("Share the pack in the Packs tab.");
      };
   }

   private void f(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = 182.0F;
      this.b(var1, com.duelsenjoyer.client.Lang.a("New pack"), var2, var3);
      this.a(var1, this.f_ac, var2, var3 + 11.0F, var6 - 26.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Pack name…"), "plus");
      this.a(var1, var2 + var6 - 20.0F, var3 + 11.0F, 20.0F, "check", !this.f_ac.b(), this::v);
      this.a(var1, com.duelsenjoyer.client.Lang.a("Your packs"), this.f_aj.size(), var2, var3 + 44.0F);
      float var7 = var3 + 60.0F;
      float var8 = var5;
      float var9 = 36.0F;
      float var10 = 5.0F;
      float var11 = this.f_aj.size() * (var9 + var10);
      float var12 = this.f_am.a(var11 - (var8 - var7), this.f_h);
      this.a(var2, var7, var2 + var6, var8, this.f_am);
      if (this.f_aj.isEmpty()) {
         this.a(
            var1,
            "archive",
            com.duelsenjoyer.client.Lang.a("No packs yet"),
            com.duelsenjoyer.client.Lang.a("Type a name above and press Enter."),
            var2,
            var7,
            var2 + var6,
            Math.min(var8, var7 + 120.0F)
         );
      }

      this.a(var1, var2 - 4.0F, var7 - 2.0F, var2 + var6 + 4.0F, var8);

      for (int var13 = 0; var13 < this.f_aj.size(); var13++) {
         float var14 = var7 + var13 * (var9 + var10) - var12;
         if (!(var14 > var8) && !(var14 + var9 < var7)) {
            com.duelsenjoyer.client.util.pack.PackF.I_a var15 = this.f_aj.get(var13);
            boolean var16 = this.f_A != null && var15.f_a.equals(this.f_A.f_b);
            boolean var17 = this.a(var2, var14, var2 + var6, var14 + var9);
            float var18 = this.a("pk" + var15.f_a, var17);
            float var19 = this.a("pks" + var15.f_a, var16);
            int var20 = Render2DUtil.a(Render2DUtil.a(-1, 0.04F + 0.05F * var18), Render2DUtil.a(e(), 0.17F + 0.05F * var18), var19);
            Render2DUtil.a(var1, var2, var14, var2 + var6, var14 + var9, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), var20);
            Render2DUtil.a(
               var1,
               var2,
               var14,
               var2 + var6,
               var14 + var9,
               com.duelsenjoyer.client.theme.ThemeManager.b(9.0F),
               0.6F,
               Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, e(), var18), 0.08F + 0.35F * var18), Render2DUtil.a(e(), 0.75F), var19)
            );
            String var21 = var16 ? this.f_A.f_c : var15.f_b;
            this.a(var1, var21, var2 + 6.0F, var14 + 5.0F, 26.0F, var16);
            float var22 = var2 + 39.0F;
            float var23 = var6 - 45.0F;
            this.b(var1, this.b(var21, var23), var22 + 1.5F * var18, var14 + 8.0F, g());
            boolean var24 = this.f_ak.contains(var15.f_a);
            int var25 = var16 ? this.f_A.f_e.size() : var15.f_c;
            if (var24) {
               Render2DUtil.a(var1, var22 + 2.5F, var14 + 24.0F, 2.3F, -11870592);
            }

            String var26 = com.duelsenjoyer.client.Lang.a("%d textures", var25) + (var24 ? " · " + com.duelsenjoyer.client.Lang.a("Applied") : "");
            this.a(var1, this.a(var26, var23 - (var24 ? 8.0F : 0.0F)), var22 + (var24 ? 8.0F : 0.0F) + 1.5F * var18, var14 + 20.0F, h());
            String var27 = var15.f_a;
            this.a(var2, var14, var2 + var6, var14 + var9, () -> this.g(var27), null, null);
         }
      }

      this.a(var1);
      this.a(var1, this.f_am, var2 + var6 + 5.0F, var7, var8, (float)var11);
      float var47 = var2 + var6 + 16.0F;
      float var48 = var4 - var47;
      Render2DUtil.a(var1, var47 - 8.0F, var3, var47 - 7.4F, var5, Render2DUtil.a(-1, 0.05F));
      if (this.f_A == null) {
         this.a(
            var1,
            "palette",
            com.duelsenjoyer.client.Lang.a("No pack open"),
            com.duelsenjoyer.client.Lang.a("Create a new pack or pick one on the left."),
            var47,
            var3,
            var4,
            var5
         );
      } else {
         float var49 = var3;
         this.b(var1, com.duelsenjoyer.client.Lang.a("Name"), var47, var49);
         boolean var54 = this.e("delpack");
         float var55 = 92.0F;
         this.a(var1, this.f_ae, var47, var49 + 11.0F, var48 - var55 - 6.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Pack name…"), null);
         this.a(
            var1,
            var4 - var55,
            var49 + 11.0F,
            var55,
            20.0F,
            "trash",
            var54 ? com.duelsenjoyer.client.Lang.a("Sure?") : com.duelsenjoyer.client.Lang.a("Delete"),
            var54 ? 2 : 0,
            true,
            () -> {
               if (this.e("delpack")) {
                  this.w();
               } else {
                  this.f("delpack");
               }
            }
         );
         var49 += 38.0F;
         this.b(var1, com.duelsenjoyer.client.Lang.a("Description"), var47, var49);
         this.a(var1, this.f_af, var47, var49 + 11.0F, var48, 20.0F, com.duelsenjoyer.client.Lang.a("Shown in the resource pack list…"), null);
         var49 += 40.0F;
         float var56 = var47;
         var56 = this.a(var1, var56, var49, com.duelsenjoyer.client.Lang.a("%d textures", this.f_A.f_e.size()), 0);
         var56 = this.a(var1, var56, var49, a(this.f_A) + "×", 0);
         boolean var59 = this.f_ak.contains(this.f_A.f_b);
         this.a(var1, var56, var49, var59 ? com.duelsenjoyer.client.Lang.a("Applied") : com.duelsenjoyer.client.Lang.a("Not applied"), var59 ? -11870592 : 0);
         var49 += 24.0F;
         this.a(var1, com.duelsenjoyer.client.Lang.a("Textures"), this.f_A.f_e.size(), var47, var49 + 4.0F);
         this.a(var1, var4 - 104.0F, var49, 104.0F, 18.0F, "plus", com.duelsenjoyer.client.Lang.a("Add texture"), 1, true, () -> this.c(PackCreatorPanel.I_b.BROWSE));
         var49 += 26.0F;
         float var60 = 50.0F;
         float var61 = 60.0F;
         float var62 = 7.0F;
         int var64 = Math.max(1, (int)((var48 + var62) / (var60 + var62)));
         var62 = var64 > 1 ? (var48 - var64 * var60) / (var64 - 1) : var62;
         int var65 = (this.f_A.f_e.size() + var64 - 1) / var64;
         float var66 = var65 * (var61 + 7.0F);
         float var67 = this.f_an.a(var66 - (var5 - var49), this.f_h);
         this.a(var47, var49, var4, var5, this.f_an);
         if (this.f_A.f_e.isEmpty()) {
            this.a(
               var1,
               "brick-wall",
               com.duelsenjoyer.client.Lang.a("No textures yet"),
               com.duelsenjoyer.client.Lang.a("Use \"Add texture\" to pick a block or item."),
               var47,
               var49,
               var4,
               var5
            );
         } else {
            this.a(var1, var47 - 3.0F, var49 - 3.0F, var4 + 3.0F, var5);
            int var68 = 0;

            for (com.duelsenjoyer.client.util.pack.PackD.I_a var29 : this.f_A.f_e) {
               float var30 = var47 + var68 % var64 * (var60 + var62);
               float var31 = var49 + var68 / var64 * (var61 + 7.0F) - var67;
               var68++;
               if (!(var31 > var5) && !(var31 + var61 < var49)) {
                  boolean var32 = this.a(var30, var31, var30 + var60, var31 + var61);
                  String var33 = "tx" + System.identityHashCode(var29);
                  float var34 = this.a(var33, var32);
                  boolean var35 = var29 == this.f_B;
                  float var36 = -1.5F * var34;
                  float var37 = var31 + var36;
                  if (var34 > 0.01F) {
                     Render2DUtil.b(var1, var30 + var60 / 2.0F, var37 + var61 / 2.0F, var60 * 0.75F, Render2DUtil.a(e(), 0.1F * var34));
                  }

                  Render2DUtil.a(
                     var1,
                     var30,
                     var37,
                     var30 + var60,
                     var37 + var61,
                     com.duelsenjoyer.client.theme.ThemeManager.b(9.0F),
                     var35 ? Render2DUtil.a(e(), 0.16F + 0.05F * var34) : Render2DUtil.a(-1, 0.04F + 0.04F * var34)
                  );
                  Render2DUtil.a(
                     var1,
                     var30,
                     var37,
                     var30 + var60,
                     var37 + var61,
                     com.duelsenjoyer.client.theme.ThemeManager.b(9.0F),
                     0.6F,
                     var35 ? Render2DUtil.a(e(), 0.8F) : Render2DUtil.a(Render2DUtil.a(-1, e(), var34), 0.08F + 0.4F * var34)
                  );
                  this.a(var1, var29, var30 + (var60 - 34.0F) / 2.0F, var37 + 6.0F, 34.0F, 0, false);
                  if (var29.f_g && var29.f_e > 1) {
                     Render2DUtil.a(var1, var30 + 4.0F, var37 + 4.0F, var30 + 14.0F, var37 + 14.0F, 3.0F, Render2DUtil.a(e(), 0.9F));
                     this.a(var1, "play", var30 + 5.5F, var37 + 5.5F, 7.0F, -1);
                  }

                  String var38 = this.a(this.b(var29.f_a, var29.f_b), var60 - 6.0F);
                  this.a(var1, var38, var30 + (var60 - this.b(var38)) / 2.0F, var37 + 45.0F, var32 ? g() : h());
                  com.duelsenjoyer.client.util.pack.PackD.I_a var39 = var29;
                  this.a(var30, var31, var30 + var60, var31 + var61, () -> this.a(var39, PackCreatorPanel.I_b.PAINT), null, null);
                  String var40 = "rm" + System.identityHashCode(var29);
                  boolean var41 = this.e(var40);
                  if (var32 || var41) {
                     float var42 = 13.0F;
                     float var43 = var30 + var60 - var42 - 3.0F;
                     float var44 = var37 + 3.0F;
                     boolean var45 = this.a(var43, var44, var43 + var42, var44 + var42);
                     float var46 = this.a(var40, var45 || var41);
                     Render2DUtil.a(
                        var1,
                        var43,
                        var44,
                        var43 + var42,
                        var44 + var42,
                        com.duelsenjoyer.client.theme.ThemeManager.b(4.0F),
                        var41 ? Render2DUtil.a(-42406, 0.85F) : Render2DUtil.a(-16777216, 0.35F + 0.2F * var46)
                     );
                     this.a(var1, "trash", var43 + 2.5F, var44 + 2.5F, 8.0F, var41 ? -1 : Render2DUtil.a(h(), -42406, var46));
                     this.a(var43, var44, var43 + var42, var44 + var42, () -> {
                        if (this.e(var40)) {
                           this.a(var39);
                        } else {
                           this.f(var40);
                        }
                     }, null, null);
                     if (var45) {
                        this.d(var41 ? com.duelsenjoyer.client.Lang.a("Click again to remove") : com.duelsenjoyer.client.Lang.a("Remove texture"));
                     } else if (var32) {
                        this.d(this.b(var29.f_a, var29.f_b));
                     }
                  }
               }
            }

            this.a(var1);
            this.a(var1, this.f_an, var4 + 5.0F, var49, var5, (float)var66);
         }
      }
   }

   private static int a(com.duelsenjoyer.client.util.pack.PackD var0) {
      int var1 = 16;

      for (com.duelsenjoyer.client.util.pack.PackD.I_a var3 : var0.f_e) {
         var1 = Math.max(var1, var3.f_c);
      }

      return var1;
   }

   private float a(GuiGraphicsExtractor var1, float var2, float var3, String var4, int var5) {
      float var6 = this.b(var4) + 14.0F + (var5 != 0 ? 8.0F : 0.0F);
      Render2DUtil.a(var1, var2, var3, var2 + var6, var3 + 16.0F, 8.0F, Render2DUtil.a(-1, 0.05F));
      Render2DUtil.a(var1, var2, var3, var2 + var6, var3 + 16.0F, 8.0F, 0.5F, Render2DUtil.a(-1, 0.08F));
      float var7 = var2 + 7.0F;
      if (var5 != 0) {
         Render2DUtil.b(var1, var7 + 2.5F, var3 + 8.0F, 6.0F, Render2DUtil.a(var5, 0.4F));
         Render2DUtil.a(var1, var7 + 2.5F, var3 + 8.0F, 2.3F, var5);
         var7 += 8.0F;
      }

      this.a(var1, var4, var7, var3 + 4.0F, Render2DUtil.a(g(), h(), 0.25F));
      return var2 + var6 + 5.0F;
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, boolean var6) {
      Render2DUtil.a(var1, var3, var4, var3 + var5, var4 + var5, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(e(), var6 ? 0.92F : 0.35F));
      String var7 = var2 != null && !var2.isEmpty() ? var2.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
      this.b(var1, var7, var3 + (var5 - this.c(var7)) / 2.0F, var4 + (var5 - 8.0F) / 2.0F, -1);
   }

   private void a(GuiGraphicsExtractor var1, String var2, String var3, String var4, float var5, float var6, float var7, float var8) {
      float var9 = (var5 + var7) / 2.0F;
      float var10 = (var6 + var8) / 2.0F;
      float var11 = (float)Math.sin(this.f_i / 700.0) * 1.5F;
      Render2DUtil.b(var1, var9, var10 - 20.0F + var11, 28.0F, Render2DUtil.a(e(), 0.12F));
      Render2DUtil.a(var1, var9 - 16.0F, var10 - 36.0F + var11, var9 + 16.0F, var10 - 4.0F + var11, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(e(), 0.14F));
      this.a(var1, var2, var9 - 9.0F, var10 - 29.0F + var11, 18.0F, i());
      String var12 = this.b(var3, var7 - var5 - 10.0F);
      this.b(var1, var12, var9 - this.c(var12) / 2.0F, var10 + 4.0F, g());
      List<String> var13 = this.a(var4, Math.min(260.0F, var7 - var5 - 16.0F), 2);
      float var14 = var10 + 16.0F;

      for (String var16 : var13) {
         this.a(var1, var16, var9 - this.b(var16) / 2.0F, var14, h());
         var14 += 10.0F;
      }
   }

   private void g(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.L();
      this.M();
      this.a(
         var1,
         "cat",
         var2,
         var3,
         210.0F,
         20.0F,
         new String[]{com.duelsenjoyer.client.Lang.a("All"), com.duelsenjoyer.client.Lang.a("Blocks"), com.duelsenjoyer.client.Lang.a("Items")},
         this.f_av,
         var1x -> {
            if (this.f_av != var1x) {
               this.f_av = var1x;
               this.f_aw = null;
               this.f_ao.a();
            }
         }
      );
      String var6 = com.duelsenjoyer.client.Lang.a("%d results", this.f_au.size());
      this.a(var1, var6, var4 - this.b(var6), var3 + 6.0F, h());
      float var7 = var3 + 30.0F;
      float var8 = var5;
      float var9 = 40.0F;
      float var10 = 5.0F;
      int var11 = Math.max(1, (int)((var4 - var2 + var10) / (var9 + var10)));
      var10 = var11 > 1 ? (var4 - var2 - var11 * var9) / (var11 - 1) : var10;
      int var12 = (this.f_au.size() + var11 - 1) / var11;
      float var13 = var12 * (var9 + 5.0F);
      float var14 = this.f_ao.a(var13 - (var8 - var7), this.f_h);
      this.a(var2, var7, var4, var8, this.f_ao);
      if (this.f_au.isEmpty()) {
         this.a(
            var1,
            "search",
            com.duelsenjoyer.client.Lang.a("Nothing found"),
            com.duelsenjoyer.client.Lang.a("Try another name, or switch between blocks and items."),
            var2,
            var7,
            var4,
            var8
         );
      } else {
         this.a(var1, var2 - 3.0F, var7 - 3.0F, var4 + 3.0F, var8);
         int var15 = Math.max(0, (int)(var14 / (var9 + 5.0F)) * var11 - var11);

         for (int var16 = var15; var16 < this.f_au.size(); var16++) {
            float var17 = var2 + var16 % var11 * (var9 + var10);
            float var18 = var7 + var16 / var11 * (var9 + 5.0F) - var14;
            if (var18 > var8) {
               break;
            }

            if (!(var18 + var9 < var7)) {
               PackCreatorPanel.I_a var19 = this.f_au.get(var16);
               boolean var20 = this.a(var17, var18, var17 + var9, var18 + var9);
               float var21 = this.a("be" + var19.f_f, var20);
               boolean var22 = this.f_A != null && this.f_A.a(var19.f_a, var19.f_b) != null;
               float var23 = -1.5F * var21;
               float var24 = var18 + var23;
               if (var21 > 0.01F) {
                  Render2DUtil.b(var1, var17 + var9 / 2.0F, var24 + var9 / 2.0F, var9 * 0.8F, Render2DUtil.a(e(), 0.14F * var21));
               }

               Render2DUtil.a(
                  var1,
                  var17,
                  var24,
                  var17 + var9,
                  var24 + var9,
                  com.duelsenjoyer.client.theme.ThemeManager.b(8.0F),
                  var22 ? Render2DUtil.a(e(), 0.14F + 0.06F * var21) : Render2DUtil.a(-1, 0.04F + 0.05F * var21)
               );
               Render2DUtil.a(
                  var1,
                  var17,
                  var24,
                  var17 + var9,
                  var24 + var9,
                  com.duelsenjoyer.client.theme.ThemeManager.b(8.0F),
                  0.6F + 0.3F * var21,
                  Render2DUtil.a(Render2DUtil.a(var22 ? e() : -1, e(), var21), (var22 ? 0.5F : 0.07F) + 0.5F * var21)
               );
               float var25 = 20.0F + 2.0F * var21;
               if (var19.f_c != null) {
                  this.a(var1, var19.f_c, var17 + (var9 - var25) / 2.0F, var24 + (var9 - var25) / 2.0F, var25);
               } else {
                  String var26 = var19.f_b.substring(0, Math.min(2, var19.f_b.length())).toUpperCase(Locale.ROOT);
                  this.b(var1, var26, var17 + (var9 - this.c(var26)) / 2.0F, var24 + (var9 - 8.0F) / 2.0F, h());
               }

               if (var22) {
                  Render2DUtil.a(var1, var17 + var9 - 6.0F, var24 + 6.0F, 4.0F, e());
                  this.a(var1, "check", var17 + var9 - 9.0F, var24 + 3.0F, 6.0F, -1);
               }

               PackCreatorPanel.I_a var28 = var19;
               this.a(var17, var18, var17 + var9, var18 + var9, () -> this.a(var28), null, null);
               if (var20) {
                  this.d(
                     var19.f_d
                        + "  ·  "
                        + com.duelsenjoyer.client.Lang.a(var19.f_a.equals("block") ? "Block" : "Item")
                        + (var22 ? "  ·  " + com.duelsenjoyer.client.Lang.a("in pack") : "")
                  );
               }
            }
         }

         this.a(var1);
         this.a(var1, this.f_ao, var4 + 5.0F, var7, var8, (float)var13);
      }
   }

   private void h(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var6 = this.f_B;
      this.f_C = Math.max(0, Math.min(this.f_C, var6.f_e - 1));
      float var7 = 196.0F;
      float var8 = var2;
      float var9 = var4 - var7 - 16.0F;
      if (var6.f_e > 1) {
         String var10 = com.duelsenjoyer.client.Lang.a("Frame %d / %d", this.f_C + 1, var6.f_e);
         float var11 = this.b(var10);
         float var12 = var8;
         this.a(var1, var12, var3, 18.0F, "back", false, () -> this.c(-1));
         this.a(var1, var10, var12 + 24.0F, var3 + 5.0F, g());
         this.a(var1, var12 + 30.0F + var11, var3, 18.0F, "chevron-right", false, () -> this.c(1));
      } else {
         this.a(var1, this.a(com.duelsenjoyer.client.Lang.a("Static texture · make it move in Animation"), var9 - var8), var8, var3 + 5.0F, h());
      }

      boolean var28 = this.f_N != null;
      float var29 = var9;
      var29 -= 62.0F;
      this.a(var1, var29, var3, 62.0F, 18.0F, com.duelsenjoyer.client.Lang.a("Grid"), this.f_J, () -> this.f_J = !this.f_J);
      if (var28) {
         var29 -= 70.0F;
         this.a(var1, var29, var3, 66.0F, 18.0F, com.duelsenjoyer.client.Lang.a("Original"), this.f_K, () -> this.f_K = !this.f_K);
      }

      float var32 = var3 + 26.0F;
      float var13 = var5 - 16.0F;
      float var14 = var9 - var8 - 20.0F;
      float var15 = var13 - var32 - 20.0F;
      float var16 = (float)Math.max(1.0, Math.floor(Math.min(var14 / var6.f_c, var15 / var6.f_d)));
      float var17 = var16 * var6.f_c;
      float var18 = var16 * var6.f_d;
      float var19 = Math.round(var8 + (var9 - var8 - var17) / 2.0F);
      float var20 = Math.round(var32 + (var13 - var32 - var18) / 2.0F);
      this.f_X = var19;
      this.f_Y = var20;
      this.f_Z = var16;
      boolean var21 = this.a(var19, var20, var19 + var17, var20 + var18);
      float var22 = this.a("canvas", var21 || this.f_T);
      Render2DUtil.a(var1, var19 - 8.0F, var20 - 8.0F, var19 + var17 + 8.0F, var20 + var18 + 8.0F, 8.0F, 0.35F);
      Render2DUtil.a(var1, var19 - 8.0F, var20 - 8.0F, var19 + var17 + 8.0F, var20 + var18 + 8.0F, com.duelsenjoyer.client.theme.ThemeManager.b(10.0F), Render2DUtil.a(-16777216, 0.28F));
      Render2DUtil.a(
         var1,
         var19 - 8.0F,
         var20 - 8.0F,
         var19 + var17 + 8.0F,
         var20 + var18 + 8.0F,
         com.duelsenjoyer.client.theme.ThemeManager.b(10.0F),
         0.6F,
         Render2DUtil.a(Render2DUtil.a(-1, e(), var22), 0.08F + 0.45F * var22)
      );
      this.b(var1, var19, var20, var19 + var17, var20 + var18, Math.max(var16, var17 / 16.0F));
      if (var28 && this.f_K) {
         int var23 = Math.min(this.f_C, Math.max(0, this.f_P / Math.max(1, this.f_Q) - 1));
         this.f_M.a(var1, var19, var20, var17, var18, var23 * this.f_Q, this.f_Q, 1358954495);
      }

      this.b(var6).a(var1, var19, var20, var17, var18, this.f_C * var6.f_d, var6.f_d, -1);
      if (this.f_J && var16 >= 5.0F) {
         int var33 = Render2DUtil.a(-1, var16 >= 10.0F ? 0.1F : 0.06F);

         for (int var24 = 1; var24 < var6.f_c; var24++) {
            Render2DUtil.a(var1, var19 + var24 * var16, var20, var19 + var24 * var16 + 0.5F, var20 + var18, var33);
         }

         for (int var36 = 1; var36 < var6.f_d; var36++) {
            Render2DUtil.a(var1, var19, var20 + var36 * var16, var19 + var17, var20 + var36 * var16 + 0.5F, var33);
         }
      }

      if (var21) {
         int var34 = (int)Math.floor((this.f_f - var19) / var16);
         int var37 = (int)Math.floor((this.f_g - var20) / var16);
         if (var34 >= 0 && var37 >= 0 && var34 < var6.f_c && var37 < var6.f_d) {
            this.f_aa = var34;
            this.f_ab = var37;
            float var25 = var19 + var34 * var16;
            float var26 = var20 + var37 * var16;
            int var27 = this.f_D == 1 ? -42406 : (this.f_D == 0 ? this.f_E | 0xFF000000 : -1);
            if (this.f_D == 0 && this.f_E >>> 24 > 0) {
               Render2DUtil.a(var1, var25, var26, var25 + var16, var26 + var16, Render2DUtil.a(this.f_E, 0.55F * ((this.f_E >>> 24) / 255.0F)));
            }

            Render2DUtil.a(var1, var25 - 0.5F, var26 - 0.5F, var25 + var16 + 0.5F, var26 + var16 + 0.5F, Math.min(2.0F, var16 / 3.0F), 0.8F, Render2DUtil.a(var27, 0.95F));
         }
      }

      this.a(var19, var20, var19 + var17, var20 + var18, null, (var1x, var3x) -> this.a(var1x, var3x, false), () -> {
         this.a(this.f_f, this.f_g, true);
         this.a((var1x, var3x) -> this.a(var1x, var3x, true));
      });
      String var35 = com.duelsenjoyer.client.Lang.a("Right click erases · B E G I = tools · Ctrl+Z / Ctrl+Y");
      String var38 = this.f_aa >= 0 ? this.f_aa + ", " + this.f_ab : "";
      this.a(var1, this.a(var35, var9 - var8 - this.b(var38) - 12.0F), var8, var5 - 8.0F, Render2DUtil.a(h(), 0.85F));
      this.a(var1, var38, var9 - this.b(var38), var5 - 8.0F, i());
      this.i(var1, var4 - var7, var3, var4, var5);
   }

   private void i(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      float var7 = 392.0F;
      float var8 = this.f_ap.a(var7 - (var5 - var3), this.f_h);
      this.a(var2, var3, var4, var5, this.f_ap);
      Render2DUtil.a(var1, var2 - 9.0F, var3, var2 - 8.4F, var5, Render2DUtil.a(-1, 0.05F));
      this.a(var1, var2 - 3.0F, var3 - 2.0F, var4 + 3.0F, var5);
      float var9 = var3 - var8;
      this.a(var1, "Tools", var2, var9);
      var9 += 14.0F;
      float var10 = (var6 - 15.0F) / 4.0F;
      String[] var11 = new String[]{
         com.duelsenjoyer.client.Lang.a("Pen") + " (B)",
         com.duelsenjoyer.client.Lang.a("Eraser") + " (E)",
         com.duelsenjoyer.client.Lang.a("Fill") + " (G)",
         com.duelsenjoyer.client.Lang.a("Picker") + " (I)"
      };

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = var2 + var12 * (var10 + 5.0F);
         this.a(var1, var12, var13, var9, var10, 30.0F, var11[var12]);
      }

      var9 += 40.0F;
      this.a(var1, "Colour", var2, var9);
      var9 += 14.0F;
      float var40 = 64.0F;
      int var41 = a(this.f_F, 1.0F, 1.0F) | 0xFF000000;
      Render2DUtil.a(var1, var2 - 0.5F, var9 - 0.5F, var4 + 0.5F, var9 + var40 + 0.5F, 4.0F, Render2DUtil.a(-1, 0.1F));
      Render2DUtil.b(var1, var2, var9, var4, var9 + var40, -1, var41);
      Render2DUtil.a(var1, var2, var9, var4, var9 + var40, 0, -16777216);
      float var14 = var2 + this.f_G * var6;
      float var15 = var9 + (1.0F - this.f_H) * var40;
      Render2DUtil.b(var1, var14, var15, 4.0F, 1.2F, -1);
      Render2DUtil.b(var1, var14, var15, 5.0F, 0.8F, -2147483648);
      float var16 = var9;
      this.a(var2, var9, var4, var9 + var40, null, (var5x, var7x) -> {
         this.f_G = (float)Math.max(0.0, Math.min(1.0, (var5x - var2) / var6));
         this.f_H = (float)Math.max(0.0, Math.min(1.0, 1.0 - (var7x - var16) / var40));
         this.C();
      }, null);
      var9 += var40 + 7.0F;
      float var17 = 8.0F;

      for (int var18 = 0; var18 < 6; var18++) {
         float var19 = var2 + var6 * var18 / 6.0F;
         float var20 = var2 + var6 * (var18 + 1) / 6.0F;
         Render2DUtil.b(
            var1,
            var19,
            var9,
            var20 + (var18 < 5 ? 0.4F : 0.0F),
            var9 + var17,
            a(var18 / 6.0F, 1.0F, 1.0F) | 0xFF000000,
            a((var18 + 1) / 6.0F, 1.0F, 1.0F) | 0xFF000000
         );
      }

      float var42 = var2 + this.f_F * var6;
      Render2DUtil.a(var1, var42 - 1.5F, var9 - 1.5F, var42 + 1.5F, var9 + var17 + 1.5F, 1.5F, -1);
      this.a(var2, var9 - 2.0F, var4, var9 + var17 + 2.0F, null, (var3x, var5x) -> {
         this.f_F = (float)Math.max(0.0, Math.min(0.9999, (var3x - var2) / var6));
         if (this.f_G < 0.05F) {
            this.f_G = 1.0F;
         }

         if (this.f_H < 0.05F) {
            this.f_H = 1.0F;
         }

         this.C();
      }, null);
      var9 += var17 + 6.0F;
      this.b(var1, var2, var9, var4, var9 + var17, 4.0F);
      Render2DUtil.b(var1, var2, var9, var4, var9 + var17, this.f_E & 16777215, this.f_E | 0xFF000000);
      float var43 = var2 + (this.f_E >>> 24) / 255.0F * var6;
      Render2DUtil.a(var1, var43 - 1.5F, var9 - 1.5F, var43 + 1.5F, var9 + var17 + 1.5F, 1.5F, -1);
      this.a(var2, var9 - 2.0F, var4, var9 + var17 + 2.0F, null, (var3x, var5x) -> {
         int var7x = (int)Math.round(Math.max(0.0, Math.min(1.0, (var3x - var2) / var6)) * 255.0);
         this.f_E = this.f_E & 16777215 | var7x << 24;
      }, null);
      var9 += var17 + 7.0F;
      this.b(var1, var2, var9, var2 + 20.0F, var9 + 20.0F, 5.0F);
      Render2DUtil.a(var1, var2, var9, var2 + 20.0F, var9 + 20.0F, this.f_E);
      Render2DUtil.a(var1, var2 - 0.5F, var9 - 0.5F, var2 + 20.5F, var9 + 20.5F, 3.0F, 0.6F, Render2DUtil.a(-1, 0.3F));
      String var44 = String.format(Locale.ROOT, "#%06X", this.f_E & 16777215);
      this.b(var1, var44, var2 + 27.0F, var9 + 2.0F, g());
      this.a(var1, Math.round((this.f_E >>> 24) / 2.55F) + "% " + com.duelsenjoyer.client.Lang.a("opacity"), var2 + 27.0F, var9 + 12.0F, h());
      this.a(var1, var4 - 44.0F, var9 + 2.0F, 44.0F, 16.0F, com.duelsenjoyer.client.Lang.a("Copy"), false, () -> {
         try {
            this.minecraft.keyboardHandler.setClipboard(var44);
            this.b(com.duelsenjoyer.client.Lang.a("Copied %s.", var44), false);
         } catch (Throwable var3x) {
         }
      });
      var9 += 28.0F;
      float var21 = (var6 - 18.0F) / 10.0F;

      for (int var22 = 0; var22 < f_x.length; var22++) {
         this.a(var1, var2 + var22 % 10 * (var21 + 2.0F), var9 + var22 / 10 * (var21 + 2.0F), var21, f_x[var22]);
      }

      var9 += 2.0F * (var21 + 2.0F) + 3.0F;
      if (!this.f_I.isEmpty()) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("Recent"), var2, var9, h());
         var9 += 10.0F;
         int var45 = 0;

         for (int var24 : this.f_I) {
            this.a(var1, var2 + var45 * (var21 + 2.0F), var9, var21, var24);
            var45++;
         }

         var9 += var21 + 6.0F;
      } else {
         var9 += 4.0F;
      }

      this.a(var1, "Resolution", var2, var9);
      var9 += 14.0F;
      int var46 = -1;

      for (int var47 = 0; var47 < f_s.length; var47++) {
         if (f_s[var47] == this.f_B.f_c) {
            var46 = var47;
         }
      }

      this.a(var1, "res", var2, var9, var6, 20.0F, new String[]{"16×", "32×", "64×"}, var46, var1x -> this.e(f_s[var1x]));
      var9 += 28.0F;
      this.a(var1, "History", var2, var9);
      var9 += 14.0F;
      float var48 = (var6 - 5.0F) / 2.0F;
      this.a(var1, var2, var9, var48, 20.0F, "back", com.duelsenjoyer.client.Lang.a("Undo"), 0, !this.f_R.isEmpty(), this::H);
      this.a(var1, var2 + var48 + 5.0F, var9, var48, 20.0F, "refresh", com.duelsenjoyer.client.Lang.a("Redo"), 0, !this.f_S.isEmpty(), this::I);
      var9 += 25.0F;
      boolean var49 = this.e("clear");
      this.a(
         var1,
         var2,
         var9,
         var48,
         20.0F,
         "trash",
         var49 ? com.duelsenjoyer.client.Lang.a("Sure?") : com.duelsenjoyer.client.Lang.a("Clear"),
         var49 ? 2 : 0,
         true,
         () -> {
            if (this.e("clear")) {
               this.f_ay = null;
               this.J();
            } else {
               this.f("clear");
            }
         }
      );
      this.a(var1, var2 + var48 + 5.0F, var9, var48, 20.0F, "eye", com.duelsenjoyer.client.Lang.a("Original"), 0, this.f_N != null, this::K);
      var9 += 25.0F;
      this.a(var1);
      this.a(var1, this.f_ap, var4 + 5.0F, var3, var5, (float)var7);
   }

   private void a(GuiGraphicsExtractor var1, int var2, float var3, float var4, float var5, float var6, String var7) {
      boolean var8 = this.f_D == var2;
      boolean var9 = this.a(var3, var4, var3 + var5, var4 + var6);
      float var10 = this.a("tool" + var2, var9);
      float var11 = this.a("tools" + var2, var8);
      float var12 = this.a("toolp" + var2, var9 && this.b(var3, var4, var3 + var5, var4 + var6) ? 1.0F : 0.0F, (float)30.0F);
      float var13 = 1.0F * var12;
      if (var11 > 0.01F) {
         Render2DUtil.b(var1, var3 + var5 / 2.0F, var4 + var6 / 2.0F, var5 * 0.8F, Render2DUtil.a(e(), 0.22F * var11));
      }

      Render2DUtil.a(
         var1,
         var3 + var13,
         var4 + var13,
         var3 + var5 - var13,
         var4 + var6 - var13,
         com.duelsenjoyer.client.theme.ThemeManager.b(7.0F),
         Render2DUtil.a(Render2DUtil.a(-1, 0.05F + 0.07F * var10), Render2DUtil.a(e(), 0.88F), var11)
      );
      Render2DUtil.a(
         var1,
         var3 + var13,
         var4 + var13,
         var3 + var5 - var13,
         var4 + var6 - var13,
         com.duelsenjoyer.client.theme.ThemeManager.b(7.0F),
         0.6F,
         Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, e(), var10), -1, var11), 0.08F + 0.4F * var10 + 0.2F * var11)
      );
      int var14 = Render2DUtil.a(Render2DUtil.a(h(), g(), var10), -1, var11);
      this.a(var1, var2, var3 + var5 / 2.0F, var4 + var6 / 2.0F, 7.0F, var14);
      this.a(var3, var4, var3 + var5, var4 + var6, () -> this.f_D = var2, null, null);
      if (var9) {
         this.d(var7);
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, float var3, float var4, float var5, int var6) {
      switch (var2) {
         case 0:
            Render2DUtil.b(var1, var3 - var5 * 0.55F, var4 + var5 * 0.55F, var3 + var5 * 0.7F, var4 - var5 * 0.7F, 2.2F, var6);
            Render2DUtil.c(var1, var3 - var5 * 0.95F, var4 + var5 * 0.95F, var3 - var5 * 0.75F, var4 + var5 * 0.25F, var3 - var5 * 0.25F, var4 + var5 * 0.75F, var6);
            break;
         case 1:
            Render2DUtil.b(var1, var3 - var5 * 0.35F, var4 + var5 * 0.35F, var3 + var5 * 0.45F, var4 - var5 * 0.45F, 5.0F, var6);
            Render2DUtil.b(var1, var3 - var5 * 0.75F, var4 + var5 * 0.95F, var3 + var5 * 0.9F, var4 + var5 * 0.95F, 1.2F, var6);
            break;
         case 2:
            float var7 = var5 * 0.62F;
            Render2DUtil.b(var1, var3 - var7 - 1.0F, var4, var3 - 1.0F, var4 - var7, 1.4F, var6);
            Render2DUtil.b(var1, var3 - 1.0F, var4 - var7, var3 + var7 - 1.0F, var4, 1.4F, var6);
            Render2DUtil.b(var1, var3 + var7 - 1.0F, var4, var3 - 1.0F, var4 + var7, 1.4F, var6);
            Render2DUtil.b(var1, var3 - 1.0F, var4 + var7, var3 - var7 - 1.0F, var4, 1.4F, var6);
            Render2DUtil.a(var1, var3 + var5 * 0.8F, var4 + var5 * 0.55F, 1.7F, var6);
            break;
         default:
            Render2DUtil.b(var1, var3 - var5 * 0.75F, var4 + var5 * 0.75F, var3 + var5 * 0.25F, var4 - var5 * 0.25F, 1.6F, var6);
            Render2DUtil.a(var1, var3 + var5 * 0.45F, var4 - var5 * 0.45F, var5 * 0.38F, var6);
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5) {
      boolean var6 = this.a(var2, var3, var2 + var4, var3 + var4);
      boolean var7 = var5 == this.f_E;
      String var8 = "sw" + Math.round(var2) + ":" + Math.round(var3);
      float var9 = this.a(var8, var6);
      float var10 = 1.2F * var9;
      if (var5 >>> 24 < 255) {
         this.b(var1, var2 - var10, var3 - var10, var2 + var4 + var10, var3 + var4 + var10, 3.0F);
      }

      Render2DUtil.a(var1, var2 - var10, var3 - var10, var2 + var4 + var10, var3 + var4 + var10, 3.0F, var5);
      if (var7 || var9 > 0.01F) {
         Render2DUtil.a(
            var1,
            var2 - var10 - 1.2F,
            var3 - var10 - 1.2F,
            var2 + var4 + var10 + 1.2F,
            var3 + var4 + var10 + 1.2F,
            4.0F,
            1.0F,
            Render2DUtil.a(var7 ? -1 : e(), var7 ? 0.95F : 0.7F * var9)
         );
      }

      this.a(var2, var3, var2 + var4, var3 + var4, () -> this.b(var5), null, null);
   }

   private void j(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var6 = this.f_B;
      boolean var7 = var6.f_g && var6.f_e > 1;
      float var8 = 196.0F;
      this.c(var1, var2, var3, var2 + var8, var5);
      float var9 = 148.0F;
      float var10 = var2 + (var8 - var9) / 2.0F;
      float var11 = var3 + 14.0F;
      this.b(var1, var10, var11, var10 + var9, var11 + var9, var9 / 12.0F);
      int var12 = this.f_C;
      float var13 = 0.0F;
      if (var7 && this.f_aR) {
         float var14 = Math.max(1, var6.f_h) * 50.0F;
         float var15 = (float)(this.f_i - this.f_aS) / var14 % var6.f_e;
         var12 = (int)var15;
         var13 = var6.f_i ? var15 - var12 : 0.0F;
      }

      PackCreatorPanel.I_d var41 = this.b(var6);
      float var42 = var9;
      float var16 = var9 * var6.f_d / Math.max(1.0F, var6.f_c);
      if (var16 > var9) {
         var42 = var9 * var6.f_c / var6.f_d;
         var16 = var9;
      }

      float var17 = var10 + (var9 - var42) / 2.0F;
      float var18 = var11 + (var9 - var16) / 2.0F;
      var41.a(var1, var17, var18, var42, var16, var12 * var6.f_d, var6.f_d, -1);
      if (var13 > 0.0F) {
         var41.a(var1, var17, var18, var42, var16, (var12 + 1) % var6.f_e * var6.f_d, var6.f_d, Render2DUtil.a(-1, var13));
      }

      Render2DUtil.a(var1, var10 - 0.5F, var11 - 0.5F, var10 + var9 + 0.5F, var11 + var9 + 0.5F, 3.0F, 0.6F, Render2DUtil.a(-1, 0.12F));
      float var19 = var11 + var9 + 10.0F;
      if (var7) {
         this.a(var1, var2 + 14.0F, var19, 22.0F, this.f_aR ? "pause" : "play", this.f_aR, () -> {
            this.f_aR = !this.f_aR;
            this.f_aS = System.currentTimeMillis();
         });
         String var20 = com.duelsenjoyer.client.Lang.a("Frame %d / %d", var12 + 1, var6.f_e);
         this.b(var1, var20, var2 + 44.0F, var19 + 3.0F, g());
         float var21 = 20.0F / Math.max(1, var6.f_h);
         this.a(var1, String.format(Locale.ROOT, "%.1f fps", var21), var2 + 44.0F, var19 + 13.0F, h());
      } else {
         List<String> var43 = this.a(com.duelsenjoyer.client.Lang.a("This texture is static. Turn on Animated to add frames."), var8 - 24.0F, 3);
         float var45 = var19;

         for (String var23 : var43) {
            this.a(var1, var23, var2 + 12.0F, var45, h());
            var45 += 10.0F;
         }
      }

      float var44 = var2 + var8 + 16.0F;
      float var46 = var4 - var44;
      float var47 = var3;
      this.b(var1, var44, var47, var46, "Animated", var7, () -> {
         this.G();
         if (var6.f_g && var6.f_e > 1) {
            var6.f_g = false;
         } else {
            var6.f_g = true;
            if (var6.f_e < 2) {
               var6.a(2);
            }
         }

         var6.b();
         this.f_aS = System.currentTimeMillis();
      });
      var47 += 20.0F;
      if (!var7) {
         this.a(var1, var44, var47 + 6.0F, 150.0F, 24.0F, "play", com.duelsenjoyer.client.Lang.a("Make animated"), 1, true, () -> {
            this.G();
            var6.f_g = true;
            if (var6.f_e < 2) {
               var6.a(2);
            }

            var6.b();
         });
         if (var6.f_e > 1) {
            this.a(var1, this.a(com.duelsenjoyer.client.Lang.a("%d frames are kept while it is off.", var6.f_e), var46), var44, var47 + 38.0F, h());
         }
      } else {
         this.a(var1, var44, var47, var46, "Frame time", var6.f_h, 1.0, 40.0, 0, " " + com.duelsenjoyer.client.Lang.a("ticks"), var1x -> {
            var6.f_h = (int)Math.round(var1x);
            var6.f_k = true;
         }, 4.0);
         var47 += 26.0F;
         this.b(var1, var44, var47, var46, "Smooth blending", var6.f_i, () -> {
            var6.f_i = !var6.f_i;
            var6.f_k = true;
         });
         var47 += 22.0F;
         this.a(var1, com.duelsenjoyer.client.Lang.a("Frames"), var6.f_e, var44, var47 + 4.0F);
         float var52 = var4;
         var52 -= 22.0F;
         this.a(var1, var52, var47, 20.0F, "chevron-right", false, () -> this.d(1));
         var52 -= 24.0F;
         this.a(var1, var52, var47, 20.0F, "back", false, () -> this.d(-1));
         var52 -= 24.0F;
         this.a(var1, var52, var47, 20.0F, "trash", false, this::E);
         var52 -= 24.0F;
         this.a(var1, var52, var47, 20.0F, "copy", false, this::D);
         if (this.a(var52, var47, var4, var47 + 20.0F)) {
            float var24 = (float)(this.f_f - var52);
            this.d(
               var24 < 24.0F
                  ? com.duelsenjoyer.client.Lang.a("Duplicate frame")
                  : (
                     var24 < 48.0F
                        ? com.duelsenjoyer.client.Lang.a("Delete frame")
                        : (var24 < 72.0F ? com.duelsenjoyer.client.Lang.a("Move left") : com.duelsenjoyer.client.Lang.a("Move right"))
                  )
            );
         }

         var47 += 28.0F;
         float var57 = 46.0F;
         float var25 = 6.0F;
         float var26 = var5 - 30.0F;
         int var27 = Math.max(1, (int)((var46 + var25) / (var57 + var25)));
         int var28 = (var6.f_e + var27 - 1) / var27;
         float var29 = var28 * (var57 + 16.0F);
         float var30 = this.f_aq.a(var29 - (var26 - var47), this.f_h);
         this.a(var44, var47, var4, var26, this.f_aq);
         this.a(var1, var44 - 3.0F, var47 - 3.0F, var4 + 3.0F, var26);

         for (int var31 = 0; var31 < var6.f_e; var31++) {
            float var32 = var44 + var31 % var27 * (var57 + var25);
            float var33 = var47 + var31 / var27 * (var57 + 16.0F) - var30;
            if (!(var33 > var26) && !(var33 + var57 + 12.0F < var47)) {
               boolean var34 = var31 == this.f_C;
               boolean var35 = this.f_aR && var31 == var12;
               boolean var36 = this.a(var32, var33, var32 + var57, var33 + var57 + 12.0F);
               float var37 = this.a("fr" + var31, var36);
               float var38 = this.a("frs" + var31, var34);
               Render2DUtil.a(var1, var32, var33, var32 + var57, var33 + var57, com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), Render2DUtil.a(-1, 0.04F + 0.04F * var37));
               this.a(var1, var6, var32 + 5.0F, var33 + 5.0F, var57 - 10.0F, var31, false);
               Render2DUtil.a(
                  var1,
                  var32,
                  var33,
                  var32 + var57,
                  var33 + var57,
                  com.duelsenjoyer.client.theme.ThemeManager.b(7.0F),
                  0.6F + 0.5F * var38,
                  Render2DUtil.a(Render2DUtil.a(Render2DUtil.a(-1, e(), var37), e(), var38), 0.08F + 0.4F * var37 + 0.5F * var38)
               );
               if (var35) {
                  Render2DUtil.a(var1, var32 + var57 - 5.0F, var33 + 5.0F, 2.2F, -11870592);
               }

               String var39 = String.valueOf(var31 + 1);
               this.a(var1, var39, var32 + (var57 - this.b(var39)) / 2.0F, var33 + var57 + 3.0F, var34 ? i() : h());
               int var40 = var31;
               this.a(var32, var33, var32 + var57, var33 + var57 + 12.0F, () -> this.f_C = var40, null, null);
            }
         }

         this.a(var1);
         this.a(var1, this.f_aq, var4 + 5.0F, var47, var26, (float)var29);
         this.a(
            var1,
            var44,
            var5 - 22.0F,
            160.0F,
            22.0F,
            "palette",
            com.duelsenjoyer.client.Lang.a("Paint frame %d", this.f_C + 1),
            1,
            true,
            () -> this.c(PackCreatorPanel.I_b.PAINT)
         );
      }
   }

   private void k(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var6 = this.f_B;
      boolean var7 = "item".equals(var6.f_a);
      boolean var8 = var7 && com.duelsenjoyer.client.util.pack.PackI.a(var6.f_b);
      if (!var8) {
         String var30 = var7
            ? com.duelsenjoyer.client.Lang.a("This item uses a special model")
            : com.duelsenjoyer.client.Lang.a("Blocks keep their vanilla model");
         String var31 = var7
            ? com.duelsenjoyer.client.Lang.a("Bows, compasses, potions and similar items have extra model states, so their size can't be changed safely.")
            : com.duelsenjoyer.client.Lang.a("Only items can change their inventory size. Block textures are used as they are.");
         this.a(var1, "cube", var30, var31, var2, var3, var4, var5 - 40.0F);
         if (Math.abs(var6.f_j - 1.0) > 1.0E-4) {
            this.a(var1, (var2 + var4) / 2.0F - 70.0F, var5 - 46.0F, 140.0F, 22.0F, "refresh", com.duelsenjoyer.client.Lang.a("Reset size"), 0, true, () -> {
               var6.f_j = 1.0;
               var6.f_k = true;
            });
         }
      } else {
         float var9 = 236.0F;
         this.c(var1, var2, var3, var2 + var9, var5);
         float var10 = 54.0F;
         float var11 = 30.0F;
         float var12 = var2 + (var9 - 2.0F * var10 - var11) / 2.0F;
         float var13 = var3 + 46.0F;
         this.b(var1, var12, var13, var10);
         this.b(var1, var12 + var10 + var11, var13, var10);
         ItemStack var14 = this.a(var6.f_a, var6.f_b);
         float var15 = var10 * 16.0F / 18.0F;
         if (var14 != null) {
            this.a(var1, var14, var12 + (var10 - var15) / 2.0F, var13 + (var10 - var15) / 2.0F, var15);
         }

         float var16 = var15 * (float)var6.f_j;
         float var17 = var12 + var10 + var11 + (var10 - var16) / 2.0F;
         float var18 = var13 + (var10 - var16) / 2.0F;
         this.b(var6).a(var1, var17, var18, var16, var16, 0, var6.f_d, -1);
         String var19 = com.duelsenjoyer.client.Lang.a("Vanilla");
         String var20 = com.duelsenjoyer.client.Lang.a("Yours");
         this.a(var1, var19, var12 + (var10 - this.b(var19)) / 2.0F, var13 + var10 + 10.0F, h());
         this.a(var1, var20, var12 + var10 + var11 + (var10 - this.b(var20)) / 2.0F, var13 + var10 + 10.0F, i());
         String var21 = String.format(Locale.ROOT, "%.2f×", var6.f_j);
         this.c(var1, var21, var2 + (var9 - this.a(var21)) / 2.0F, var13 + var10 + 34.0F, g());
         float var22 = var2 + var9 + 16.0F;
         float var23 = var4 - var22;
         float var24 = var3;
         this.a(var1, "Inventory size", var22, var24);
         var24 += 16.0F;
         this.a(var1, var22, var24, var23, "Scale", var6.f_j, 0.25, 2.0, 2, "×", var1x -> {
            var6.f_j = var1x;
            var6.f_k = true;
         }, 1.0);
         var24 += 30.0F;
         double[] var25 = new double[]{0.5, 0.75, 1.0, 1.25, 1.5};
         int var26 = -1;
         String[] var27 = new String[var25.length];

         for (int var28 = 0; var28 < var25.length; var28++) {
            var27[var28] = (var25[var28] == Math.rint(var25[var28]) ? String.valueOf((int)var25[var28]) : String.valueOf(var25[var28])) + "×";
            if (Math.abs(var6.f_j - var25[var28]) < 0.001) {
               var26 = var28;
            }
         }

         this.a(var1, "gs", var22, var24, var23, 20.0F, var27, var26, var2x -> {
            var6.f_j = var25[var2x];
            var6.f_k = true;
         });
         var24 += 32.0F;

         for (String var29 : this.a(
            com.duelsenjoyer.client.Lang.a(
               "Changes only how big the item is drawn in inventories and the hotbar. In your hand and on the ground it stays the same."
            ),
            var23,
            4
         )) {
            this.a(var1, var29, var22, var24, h());
            var24 += 10.0F;
         }

         var24 += 8.0F;
         this.a(var1, var22, var24, 120.0F, 20.0F, "refresh", com.duelsenjoyer.client.Lang.a("Reset size"), 0, Math.abs(var6.f_j - 1.0) > 1.0E-4, () -> {
            var6.f_j = 1.0;
            var6.f_k = true;
         });
      }
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      Render2DUtil.a(var1, var2, var3, var2 + var4, var3 + var4, com.duelsenjoyer.client.theme.ThemeManager.b(6.0F), Render2DUtil.a(-16777216, 0.35F));
      Render2DUtil.a(var1, var2, var3, var2 + var4, var3 + var4, com.duelsenjoyer.client.theme.ThemeManager.b(6.0F), 0.6F, Render2DUtil.a(-1, 0.12F));
   }

   private void l(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      boolean var6 = this.f_ak.contains(this.f_A.f_b);
      float var7 = 10.0F;
      float var8 = (var4 - var2 - 2.0F * var7) / 3.0F;
      float var9 = 118.0F;
      this.a(
         var1,
         0,
         var2,
         var3,
         var8,
         var9,
         "power",
         var6 ? com.duelsenjoyer.client.Lang.a("Disable") : com.duelsenjoyer.client.Lang.a("Apply in game"),
         var6
            ? com.duelsenjoyer.client.Lang.a("The pack is active. Click to turn it off again.")
            : com.duelsenjoyer.client.Lang.a("Loads the pack through the client and reloads the game's resources."),
         var6,
         this::z
      );
      this.a(
         var1,
         1,
         var2 + var8 + var7,
         var3,
         var8,
         var9,
         "download",
         com.duelsenjoyer.client.Lang.a("Export .zip"),
         com.duelsenjoyer.client.Lang.a("A normal resource pack in resourcepacks/ that works anywhere."),
         false,
         this::x
      );
      this.a(
         var1,
         2,
         var2 + 2.0F * (var8 + var7),
         var3,
         var8,
         var9,
         "lock",
         com.duelsenjoyer.client.Lang.a("Export .dep"),
         com.duelsenjoyer.client.Lang.a("Client-only container. Only DuelsEnjoyer can load it."),
         false,
         this::y
      );
      float var10 = var3 + var9 + 18.0F;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Files"), -1, var2, var10);
      var10 += 16.0F;
      this.c(var1, var2, var10, var4, var10 + 74.0F);
      float var11 = var10 + 10.0F;
      this.a(
         var1,
         var2 + 12.0F,
         var11,
         var4 - 12.0F,
         "resourcepacks/" + this.f_A.f_b + ".zip",
         com.duelsenjoyer.client.Lang.a("Open folder"),
         () -> this.a(com.duelsenjoyer.client.util.pack.PackA.a())
      );
      var11 += 28.0F;
      this.a(
         var1,
         var2 + 12.0F,
         var11,
         var4 - 12.0F,
         "duelsenjoyer/packs/" + this.f_A.f_b + ".dep",
         com.duelsenjoyer.client.Lang.a("Open folder"),
         () -> this.a(com.duelsenjoyer.client.util.pack.PackF.a())
      );
      var10 += 86.0F;
      if (!this.f_aA.isEmpty()) {
         Render2DUtil.a(var1, var2 + 3.0F, var10 + 4.0F, 2.5F, -11870592);
         this.a(
            var1,
            this.a(com.duelsenjoyer.client.Lang.a("Last export:") + " " + this.f_aA, var4 - var2 - 10.0F),
            var2 + 10.0F,
            var10,
            Render2DUtil.a(-11870592, -1, 0.3F)
         );
         var10 += 14.0F;
      }

      for (String var13 : this.a(
         com.duelsenjoyer.client.Lang.a("Applying reloads the game's resources, which can take a few seconds. The pack is saved automatically."), var4 - var2, 2
      )) {
         this.a(var1, var13, var2, var10, h());
         var10 += 10.0F;
      }

      this.a(var1, var4 - 110.0F, var5 - 22.0F, 110.0F, 22.0F, "check", com.duelsenjoyer.client.Lang.a("Save now"), 0, true, () -> this.a(true));
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, String var5, String var6, Runnable var7) {
      this.a(var1, "archive", var2, var3 + 3.0F, 12.0F, i());
      this.a(var1, this.a(var5, var4 - var2 - 120.0F), var2 + 20.0F, var3 + 5.0F, g());
      this.a(var1, var4 - 96.0F, var3, 96.0F, 18.0F, var6, false, var7);
   }

   private void a(
      GuiGraphicsExtractor var1, int var2, float var3, float var4, float var5, float var6, String var7, String var8, String var9, boolean var10, Runnable var11
   ) {
      boolean var12 = this.a(var3, var4, var3 + var5, var4 + var6);
      float var13 = this.a("etile" + var2, var12);
      float var14 = this.a("etileh" + var2, var10);
      float var15 = Math.max(var13, var14);
      float var16 = this.a("etilep" + var2, var12 && this.b(var3, var4, var3 + var5, var4 + var6) ? 1.0F : 0.0F, (float)30.0F);
      float var17 = var4 - 2.0F * var13 + 1.0F * var16;
      Render2DUtil.a(
         var1,
         var3,
         var17,
         var3 + var5,
         var17 + var6,
         com.duelsenjoyer.client.theme.ThemeManager.b(10.0F),
         Render2DUtil.a(Render2DUtil.a(-1, var10 ? -11870592 : e(), 0.35F * var15), 0.045F + 0.06F * var15)
      );
      Render2DUtil.a(
         var1,
         var3,
         var17,
         var3 + var5,
         var17 + var6,
         com.duelsenjoyer.client.theme.ThemeManager.b(10.0F),
         0.6F,
         Render2DUtil.a(Render2DUtil.a(-1, var10 ? -11870592 : e(), var15), 0.08F + 0.45F * var15)
      );
      float var18 = var3 + var5 / 2.0F;
      float var19 = 34.0F;
      float var20 = var17 + 14.0F;
      int var21 = var10 ? -11870592 : e();
      if (var15 > 0.01F) {
         Render2DUtil.b(var1, var18, var20 + var19 / 2.0F, 28.0F, Render2DUtil.a(var21, 0.25F * var15));
      }

      Render2DUtil.a(var1, var18 - var19 / 2.0F, var20, var18 + var19 / 2.0F, var20 + var19, com.duelsenjoyer.client.theme.ThemeManager.b(9.0F), Render2DUtil.a(var21, 0.16F + 0.3F * var15));
      this.a(var1, var7, var18 - 9.0F, var20 + 8.0F, 18.0F, Render2DUtil.a(Render2DUtil.a(var21, -1, 0.45F), -1, var15));
      String var22 = this.b(var8, var5 - 12.0F);
      this.b(var1, var22, var18 - this.c(var22) / 2.0F, var20 + var19 + 9.0F, g());
      float var23 = var20 + var19 + 22.0F;

      for (String var25 : this.a(var9, var5 - 16.0F, 3)) {
         this.a(var1, var25, var18 - this.b(var25) / 2.0F, var23, h());
         var23 += 10.0F;
      }

      this.a(var3, var4, var3 + var5, var4 + var6, var11, null, null);
   }

   private void m(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.p();
      float var6 = 250.0F;
      float var7 = var3;
      String var8 = this.f_ag.a().trim();
      this.a(var1, com.duelsenjoyer.client.Lang.a("Title"), (var8.isEmpty() ? this.f_A.f_c : var8).length(), 40, var2, var7, var6);
      this.a(var1, this.f_ag, var2, var7 + 11.0F, var6, 20.0F, this.f_A.f_c, null);
      var7 += 36.0F;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Description"), this.f_af.a().trim().length(), 120, var2, var7, var6);
      this.a(var1, this.f_af, var2, var7 + 11.0F, var6, 20.0F, com.duelsenjoyer.client.Lang.a("What did you change?"), null);
      var7 += 36.0F;
      int var9 = com.duelsenjoyer.client.util.hub.HubE.e(this.f_ah.a()).size();
      this.a(var1, com.duelsenjoyer.client.Lang.a("Tags (comma separated)"), var9, 8, var2, var7, var6);
      this.a(var1, this.f_ah, var2, var7 + 11.0F, var6, 20.0F, com.duelsenjoyer.client.Lang.a("pvp, 16x, clean…"), "tag");
      var7 += 36.0F;
      this.b(var1, com.duelsenjoyer.client.Lang.a("Password (optional)"), var2, var7);
      this.a(var1, this.f_ai, var2, var7 + 11.0F, var6, 20.0F, com.duelsenjoyer.client.Lang.a("Only people with it can download"), "lock");
      var7 += 38.0F;
      float var10 = (var6 - 8.0F) / 2.0F;
      this.b(var1, com.duelsenjoyer.client.Lang.a("Visibility"), var2, var7);
      this.a(
         var1,
         "vis",
         var2,
         var7 + 11.0F,
         var10,
         20.0F,
         new String[]{com.duelsenjoyer.client.Lang.a("Public"), com.duelsenjoyer.client.Lang.a("Private")},
         this.f_aB ? 0 : 1,
         var1x -> this.f_aB = var1x == 0
      );
      this.b(var1, com.duelsenjoyer.client.Lang.a("Author"), var2 + var10 + 8.0F, var7);
      this.a(
         var1,
         "anon",
         var2 + var10 + 8.0F,
         var7 + 11.0F,
         var10,
         20.0F,
         new String[]{com.duelsenjoyer.client.Lang.a("Anonymous"), this.a(this.n(), var10 / 2.0F - 6.0F)},
         this.f_aE ? 0 : 1,
         var1x -> this.f_aE = var1x == 0
      );
      var7 += 38.0F;
      this.b(var1, com.duelsenjoyer.client.Lang.a("Card picture"), var2, var7);
      this.a(
         var1,
         "pic",
         var2,
         var7 + 11.0F,
         var10,
         20.0F,
         new String[]{com.duelsenjoyer.client.Lang.a("Showcase"), com.duelsenjoyer.client.Lang.a("Custom")},
         this.f_aF == null ? 0 : 1,
         var1x -> {
            if (var1x == 0) {
               this.s();
            } else if (this.f_aF == null) {
               this.r();
            }
         }
      );
      this.a(
         var1,
         var2 + var10 + 8.0F,
         var7 + 11.0F,
         var10,
         20.0F,
         "palette",
         this.f_aH
            ? com.duelsenjoyer.client.Lang.a("Opening…")
            : (this.f_aF != null ? com.duelsenjoyer.client.Lang.a("Change…") : com.duelsenjoyer.client.Lang.a("Choose…")),
         0,
         !this.f_aH,
         this::r
      );
      var7 += 38.0F;

      for (String var12 : this.a(
         com.duelsenjoyer.client.Lang.a(
            "Showcase = your own textures, rendered automatically. Others find the pack in the Packs tab of the menu. It only works with this client."
         ),
         var6,
         4
      )) {
         this.a(var1, var12, var2 + 1.0F, var7, h());
         var7 += 10.0F;
      }

      float var26 = var2 + var6 + 20.0F;
      float var27 = var3;
      this.a(var1, com.duelsenjoyer.client.Lang.a("Live preview"), var26, var27);
      var27 += 13.0F;
      float var13 = var4 - var26;
      float var14 = (var13 - 10.0F) / 2.0F;
      float var15 = var14 + 64.0F;
      this.n(var1, var26, var27, var4, var27 + var15);
      var27 += var15 + 10.0F;
      List var16 = this.o();
      float var17 = var5 - 32.0F;
      if (this.f_aD != null && !this.f_aC) {
         this.o(var1, var26, var27, var4, var17 - 8.0F);
      } else if (var16.isEmpty()) {
         Render2DUtil.a(var1, var26 + 5.0F, var27 + 4.0F, 4.5F, Render2DUtil.a(-11870592, 0.9F));
         this.a(var1, "check", var26 + 1.5F, var27 + 0.5F, 7.0F, -16045547);
         this.a(var1, com.duelsenjoyer.client.Lang.a("Ready to publish"), var26 + 14.0F, var27, g());
      } else {
         float var18 = var27;

         for (int var19 = 0; var19 < var16.size() && var18 < var17 - 18.0F; var19++) {
            Render2DUtil.a(var1, var26 + 5.0F, var18 + 4.0F, 4.5F, Render2DUtil.a(-42406, 0.85F));
            this.a(var1, "close", var26 + 2.0F, var18 + 1.0F, 6.0F, -14021877);
            this.a(var1, this.a((String)var16.get(var19), var13 - 16.0F), var26 + 14.0F, var18, Render2DUtil.a(g(), -42406, 0.45F));
            var18 += 12.0F;
         }
      }

      String var30 = this.f_aC
         ? com.duelsenjoyer.client.Lang.a("Uploading…")
         : (this.f_i - this.f_aO < 1600L ? com.duelsenjoyer.client.Lang.a("Published!") : com.duelsenjoyer.client.Lang.a("Publish pack"));
      this.a(var1, var26, var17, var13, 30.0F, "send", var30, var16.isEmpty(), this.f_aC, this.f_aO, this.f_aP, this::A);
   }

   private void a(GuiGraphicsExtractor var1, String var2, int var3, int var4, float var5, float var6, float var7) {
      this.b(var1, var2, var5, var6);
      String var8 = var3 + "/" + var4;
      this.a(var1, var8, var5 + var7 - this.b(var8) - 1.0F, var6, var3 > var4 ? -42406 : Render2DUtil.a(h(), 0.7F));
   }

   private String n() {
      try {
         return this.minecraft.getUser().getName();
      } catch (RuntimeException var2) {
         return "?";
      }
   }

   private List<String> o() {
      String var1 = this.f_ag.a().trim();
      List var2 = com.duelsenjoyer.client.util.hub.HubE.a(var1.isEmpty() ? this.f_A.f_c : var1, this.f_af.a(), this.f_ah.a(), false, "", false);
      if (this.f_A.f_e.isEmpty()) {
         var2.add(0, com.duelsenjoyer.client.Lang.a("Add at least one texture first."));
      }

      return var2;
   }

   private void p() {
      if (this.f_aJ != null && com.duelsenjoyer.client.util.hub.HubD.a(this.f_aJ) != null) {
         if (this.f_aI != null) {
            com.duelsenjoyer.client.util.hub.HubD.c(this.f_aI);
         }

         this.f_aI = this.f_aJ;
         this.f_aJ = null;
      }

      long var1 = this.f_A.f_e.size();

      for (com.duelsenjoyer.client.util.pack.PackD.I_a var4 : this.f_A.f_e) {
         var1 = var1 * 31L + var4.f_m + 7L * var4.c().hashCode() + var4.f_c * 131L + var4.f_e;
      }

      if (var1 != this.f_aL && this.f_aJ == null && this.f_i - this.f_aM >= 350L) {
         this.f_aL = var1;
         this.f_aM = this.f_i;
         int[] var5 = com.duelsenjoyer.client.util.pack.PackE.a(this.f_A);
         this.f_aK = var5;
         if (var5 == null) {
            if (this.f_aI != null) {
               com.duelsenjoyer.client.util.hub.HubD.c(this.f_aI);
               this.f_aI = null;
            }
         } else {
            String var6 = "local:pp" + ++f_aN;
            this.f_aJ = var6;
            CompletableFuture.runAsync(() -> {
               if (!com.duelsenjoyer.client.util.hub.HubD.a(var6, com.duelsenjoyer.client.util.pack.PackE.b(var5))) {
                  this.minecraft.execute(() -> {
                     if (var6.equals(this.f_aJ)) {
                        this.f_aJ = null;
                     }
                  });
               }
            });
         }
      }
   }

   private void q() {
      for (String var4 : new String[]{this.f_aI, this.f_aJ, this.f_aF}) {
         if (var4 != null) {
            com.duelsenjoyer.client.util.hub.HubD.c(var4);
         }
      }

      this.f_aI = null;
      this.f_aJ = null;
      this.f_aF = null;
      this.f_aG = null;
      this.f_aL = -9223372036854775808L;
   }

   private void r() {
      if (!this.f_aH) {
         this.f_aH = true;
         com.duelsenjoyer.client.util.hub.HubE.a("local:pc", (var1, var2, var3) -> {
            this.f_aH = false;
            if (var3 != null) {
               this.b(var3, true);
            } else if (var1 != null) {
               if (this.f_aF != null) {
                  com.duelsenjoyer.client.util.hub.HubD.c(this.f_aF);
               }

               this.f_aF = var1;
               this.f_aG = var2;
               ClickGuiScreen.a("on", 1.1F, 0.8F);
            }
         });
      }
   }

   private void s() {
      if (this.f_aF != null) {
         com.duelsenjoyer.client.util.hub.HubD.c(this.f_aF);
         ClickGuiScreen.a("off", 0.9F, 0.8F);
      }

      this.f_aF = null;
      this.f_aG = null;
   }

   private boolean a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, int var7) {
      Identifier var8 = var2 == null ? null : com.duelsenjoyer.client.util.hub.HubD.a(var2);
      if (var8 == null) {
         return false;
      }

      Matrix3x2fStack var9 = var1.pose();
      var9.pushMatrix();
      var9.translate(var3, var4);
      var9.scale((var5 - var3) / 320.0F, (var6 - var4) / 160.0F);
      var1.blit(RenderPipelines.GUI_TEXTURED, var8, 0, 0, 0.0F, 0.0F, 320, 160, 320, 160, 320, 160, var7);
      var9.popMatrix();
      return true;
   }

   private void n(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = this.a("pvcard", this.a(var2, var3, var4, var5));
      float var7 = 2.0F * var6;
      var3 -= var7;
      var5 -= var7;
      float var8 = com.duelsenjoyer.client.theme.ThemeManager.b(10.0F);
      Render2DUtil.a(var1, var2, var3 + 2.0F, var4, var5 + 2.0F, 8.0F + 6.0F * var6, 0.22F + 0.12F * var6);
      Render2DUtil.b(var1, (var2 + var4) / 2.0F, var3 + (var5 - var3) * 0.35F, (var4 - var2) * 0.5F, Render2DUtil.a(e(), 0.06F + 0.08F * var6));
      Render2DUtil.a(var1, var2, var3, var4, var5, var8, Render2DUtil.a(-1, 0.05F + 0.025F * var6));
      Render2DUtil.a(var1, var2, var3, var4, var5, var8, 0.6F, Render2DUtil.a(Render2DUtil.a(-1, e(), var6), 0.09F + 0.25F * var6));
      float var9 = var2 + 5.0F;
      float var10 = var3 + 5.0F;
      float var11 = var4 - 5.0F;
      float var12 = var10 + (var11 - var9) / 2.0F;
      String var13 = this.f_aF != null ? this.f_aF : this.f_aI;
      float var14 = 0.035F * var6;
      float var15 = (float)((this.f_f - (var9 + var11) / 2.0F) / Math.max(1.0F, var11 - var9)) * 3.0F * var6;
      float var16 = (float)((this.f_g - (var10 + var12) / 2.0F) / Math.max(1.0F, var12 - var10)) * 2.0F * var6;
      float var17 = (var11 - var9) * var14 / 2.0F;
      float var18 = (var12 - var10) * var14 / 2.0F;
      if (!this.a(var1, var13, var9 - var17 + var15, var10 - var18 + var16, var11 + var17 + var15, var12 + var18 + var16, -1)) {
         Render2DUtil.a(var1, var9, var10, var11, var12, com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), Render2DUtil.a(e(), 0.14F));
         float var19 = 0.5F + 0.5F * (float)Math.sin(this.f_i / 260.0);
         String var20 = this.f_A.f_e.isEmpty()
            ? com.duelsenjoyer.client.Lang.a("Paint a texture to see it here")
            : com.duelsenjoyer.client.Lang.a("Building preview…");
         this.a(var1, var20, (var9 + var11 - this.b(var20)) / 2.0F, (var10 + var12) / 2.0F - 4.0F, Render2DUtil.a(g(), 0.45F + 0.3F * var19));
      } else if (var6 > 0.02F) {
         this.c(var1, var9, var10, var11, var12, var6);
      }

      String var33 = a(this.f_A) + "×";
      float var34 = this.b(var33) + 10.0F;
      Render2DUtil.a(var1, var9 + 5.0F, var12 - 17.0F, var9 + 5.0F + var34, var12 - 5.0F, 6.0F, Render2DUtil.a(-16777216, 0.55F));
      this.a(var1, var33, var9 + 10.0F, var12 - 15.0F, -1);
      if (!this.f_ai.a().isEmpty()) {
         Render2DUtil.a(var1, var11 - 11.0F, var10 + 11.0F, 7.5F, Render2DUtil.a(-16777216, 0.55F));
         this.a(var1, "lock", var11 - 15.0F, var10 + 7.0F, 8.0F, -1);
      }

      if (!this.f_aB) {
         String var21 = com.duelsenjoyer.client.Lang.a("Private");
         float var22 = this.b(var21) + 10.0F;
         Render2DUtil.a(var1, var11 - 5.0F - var22, var12 - 17.0F, var11 - 5.0F, var12 - 5.0F, 6.0F, Render2DUtil.a(-278748, 0.75F));
         this.a(var1, var21, var11 - var22, var12 - 15.0F, -14016763);
      }

      float var35 = var12 + 7.0F;
      String var36 = this.f_ag.a().trim();
      this.b(var1, this.b(var36.isEmpty() ? this.f_A.f_c : var36, var4 - var2 - 14.0F), var2 + 7.0F, var35, g());
      String var23 = this.f_aE ? com.duelsenjoyer.client.Lang.a("Anonymous") : this.n();
      this.a(var1, this.f_aE ? "ghost" : "user", var2 + 7.0F, var35 + 12.0F, 8.0F, h());
      this.a(var1, this.a(var23, var4 - var2 - 50.0F), var2 + 18.0F, var35 + 13.0F, h());
      String var24 = com.duelsenjoyer.client.Lang.a("now");
      this.a(var1, var24, var4 - 7.0F - this.b(var24), var35 + 13.0F, Render2DUtil.a(h(), 0.8F));
      float var25 = var2 + 7.0F;
      float var26 = var35 + 27.0F;

      for (String var28 : com.duelsenjoyer.client.util.hub.HubE.e(this.f_ah.a())) {
         String var29 = "#" + var28;
         float var30 = this.b(var29) + 8.0F;
         if (var25 + var30 > var4 - 7.0F) {
            break;
         }

         Render2DUtil.a(var1, var25, var26 - 2.0F, var25 + var30, var26 + 10.0F, 6.0F, Render2DUtil.a(e(), 0.18F));
         this.a(var1, var29, var25 + 4.0F, var26, Render2DUtil.a(h(), i(), 0.6F));
         var25 += var30 + 4.0F;
      }

      if (var25 == var2 + 7.0F) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("%d textures", this.f_A.f_e.size()), var25, var26, Render2DUtil.a(h(), 0.7F));
      }
   }

   private void c(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = com.duelsenjoyer.client.theme.ThemeManager.b(7.0F) + 1.0F;
      float var8 = (var5 - var3) * 0.45F;
      float var9 = 16.0F;
      float var10 = var4 - var2 - 2.0F * var7 - var8 - var9;
      if (!(var10 <= 4.0F)) {
         float var11 = (float)(this.f_i % 2600L) / 1100.0F;
         if (!(var11 >= 1.0F)) {
            float var12 = var11 * var11 * (3.0F - 2.0F * var11);
            float var13 = var2 + var7 + var10 * var12;
            float var14 = Math.min(1.0F, Math.min(var12, 1.0F - var12) * 6.0F);
            int var15 = Render2DUtil.a(-1, 0.16F * var6 * var14);
            int var16 = Render2DUtil.a(-1, 0.12F * var6 * var14);
            Render2DUtil.a(var1, var15, var13 + var8, var3 + 1.0F, var13 + var8 + var9, var3 + 1.0F, var13 + var9, var5 - 1.0F, var13, var5 - 1.0F);
            Render2DUtil.a(
               var1,
               var16,
               var13 + var8 + var9 + 3.0F,
               var3 + 1.0F,
               var13 + var8 + var9 + 7.0F,
               var3 + 1.0F,
               var13 + var9 + 7.0F,
               var5 - 1.0F,
               var13 + var9 + 3.0F,
               var5 - 1.0F
            );
         }
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      float var2,
      float var3,
      float var4,
      float var5,
      String var6,
      String var7,
      boolean var8,
      boolean var9,
      long var10,
      long var12,
      Runnable var14
   ) {
      boolean var15 = this.a(var2, var3, var2 + var4, var3 + var5);
      boolean var16 = var15 && !var9 && this.b(var2, var3, var2 + var4, var3 + var5);
      float var17 = this.a("hero", var15 && !var9);
      float var18 = this.a("herop", var16 ? 1.0F : 0.0F, (float)34.0F);
      float var19 = var10 == 0L ? 1.0F : (float)(this.f_i - var10) / 1600.0F;
      float var20 = var19 >= 1.0F || var19 < 0.0F ? 0.0F : (var19 < 0.12F ? var19 / 0.12F : (var19 > 0.8F ? (1.0F - var19) / 0.2F : 1.0F));
      float var21 = var12 == 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(this.f_i - var12) / 480.0F);
      float var22 = (float)Math.sin((this.f_i - var12) / 24.0) * 4.0F * var21 * var21;
      float var23 = 3.0F;
      float var24 = 1.2F * var17 * (1.0F - var18);
      float var25 = var23 * 0.8F * var18;
      float var26 = var2 + var22;
      float var27 = var2 + var4 + var22;
      float var28 = var3 - var24 + var25;
      float var29 = com.duelsenjoyer.client.theme.ThemeManager.b(Math.min(var5 / 2.0F, 9.0F));
      int var30 = Render2DUtil.a(e(), -11870592, var20);
      if (!var8 && !var9 && var20 <= 0.0F) {
         var30 = Render2DUtil.a(var30, -8749172, 0.55F);
      }

      Render2DUtil.b(
         var1,
         (var26 + var27) / 2.0F,
         var3 + var5 / 2.0F + 4.0F,
         var4 * 0.55F,
         Render2DUtil.a(var30, (0.14F + 0.22F * var17 + 0.35F * var20) * Math.max(0.3F, com.duelsenjoyer.client.theme.ThemeManager.e()))
      );
      Render2DUtil.a(var1, var26, var3 + var23, var27, var3 + var5 + var23, var29, Render2DUtil.a(var30, -16777216, 0.5F));
      Render2DUtil.a(var1, var26, var28, var27, var28 + var5, var29, Render2DUtil.a(var30, -1, 0.06F * var17));
      Render2DUtil.a(var1, var26 + 1.5F, var28 + 1.0F, var27 - 1.5F, var28 + var5 * 0.5F, Math.max(1.0F, var29 - 1.5F), Render2DUtil.a(-1, 0.1F + 0.06F * var17));
      Render2DUtil.a(var1, var26, var28, var27, var28 + var5, var29, 0.6F, Render2DUtil.a(-1, 0.22F + 0.2F * var17));
      if (var17 > 0.02F && !var9 && var20 <= 0.0F) {
         this.c(var1, var26, var28, var27, var28 + var5, var17 * 1.4F);
      }

      float var31 = var28 + var5 / 2.0F;
      if (var9) {
         float var32 = (float)(this.f_i / 140.0 % 6.283185307179586);
         String var33 = var7;
         float var34 = 14.0F + this.b(var33);
         float var35 = (var26 + var27) / 2.0F - var34 / 2.0F;
         Render2DUtil.b(var1, var35 + 5.0F, var31, 5.0F, var32, 4.0840707F, 1.5F, -1);
         this.a(var1, var33, var35 + 14.0F, var31 - 4.0F, -1);
         float var36 = (var27 - var26 - 2.0F * var29) * 0.3F;
         float var37 = (float)((this.f_i - this.f_aQ) % 1300L) / 1300.0F;
         float var38 = var26 + var29 + (var27 - var26 - 2.0F * var29 - var36) * (0.5F - 0.5F * (float)Math.cos(var37 * 3.141592653589793 * 2.0));
         Render2DUtil.a(var1, var26 + var29, var28 + var5 - 4.0F, var27 - var29, var28 + var5 - 2.5F, 0.75F, Render2DUtil.a(-1, 0.18F));
         Render2DUtil.a(var1, var38, var28 + var5 - 4.0F, var38 + var36, var28 + var5 - 2.5F, 0.75F, Render2DUtil.a(-1, 0.85F));
      } else if (var20 > 0.0F) {
         float var39 = var19 < 0.25F ? Render2DUtil.c(var19 / 0.25F) : 1.0F;
         if (var19 < 0.6F) {
            float var41 = var19 / 0.6F;
            Render2DUtil.b(
               var1, (var26 + var27) / 2.0F, var31, var5 * 0.5F + 26.0F * Render2DUtil.b(var41), 1.4F * (1.0F - var41) + 0.3F, Render2DUtil.a(-11870592, 0.7F * (1.0F - var41))
            );
         }

         float var42 = 11.0F * var39;
         float var44 = var42 + 5.0F + this.b(var7);
         float var46 = (var26 + var27) / 2.0F - var44 / 2.0F;
         this.a(var1, "check", var46, var31 - var42 / 2.0F, var42, Render2DUtil.a(-16045547, var20));
         this.a(var1, var7, var46 + var42 + 5.0F, var31 - 4.0F, Render2DUtil.a(-16045547, var20));
      } else {
         float var40 = 11.0F;
         float var43 = var40 + 6.0F + this.c(var7);
         float var45 = (var26 + var27) / 2.0F - var43 / 2.0F + 1.5F * var17;
         this.a(var1, var6, var45, var31 - var40 / 2.0F, var40, -1);
         this.b(var1, var7, var45 + var40 + 6.0F, var31 - 4.0F, -1);
      }

      if (!var9 && var14 != null) {
         this.a(var2, var3, var2 + var4, var3 + var5 + var23, var14, null, null);
      }
   }

   private void o(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = Math.min(1.0F, (float)(this.f_i - this.f_aO) / 420.0F);
      float var7 = Render2DUtil.c(var6);
      float var8 = Math.min(48.0F, var5 - var3);
      float var9 = var3 + (1.0F - var7) * 8.0F;
      Render2DUtil.a(var1, var2, var9, var4, var9 + var8, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), Render2DUtil.a(-11870592, 0.1F * var6));
      Render2DUtil.a(var1, var2, var9, var4, var9 + var8, com.duelsenjoyer.client.theme.ThemeManager.b(8.0F), 0.6F, Render2DUtil.a(-11870592, 0.45F * var6));
      Render2DUtil.a(var1, var2 + 14.0F, var9 + 14.0F, 7.0F * var7, -11870592);
      this.a(var1, "check", var2 + 9.5F, var9 + 9.5F, 9.0F, -16045547);
      this.b(var1, com.duelsenjoyer.client.Lang.a("Published!"), var2 + 28.0F, var9 + 5.0F, g());
      this.a(var1, this.a("ID " + this.f_aD, var4 - var2 - 90.0F), var2 + 28.0F, var9 + 17.0F, h());
      this.a(var1, var4 - 52.0F, var9 + 6.0F, 44.0F, 16.0F, com.duelsenjoyer.client.Lang.a("Copy"), false, () -> {
         try {
            this.minecraft.keyboardHandler.setClipboard(this.f_aD);
            this.b(com.duelsenjoyer.client.Lang.a("ID copied."), false);
         } catch (Throwable var2x) {
         }
      });
      if (var8 >= 46.0F) {
         this.a(var1, var2 + 8.0F, var9 + var8 - 18.0F, var4 - var2 - 16.0F, 14.0F, "grid", com.duelsenjoyer.client.Lang.a("Open in Packs"), 0, true, () -> {
            this.a(false);
            ClickGuiScreen.a(true);
         });
      }
   }

   private void t() {
      ArrayList var1 = new ArrayList();

      for (String var3 : com.duelsenjoyer.client.util.pack.PackF.c()) {
         var1.add(com.duelsenjoyer.client.util.pack.PackF.b(var3));
      }

      this.a(var1);
   }

   private void a(List<com.duelsenjoyer.client.util.pack.PackF.I_a> var1) {
      this.f_ak.clear();

      for (com.duelsenjoyer.client.util.pack.PackF.I_a var3 : var1) {
         if (com.duelsenjoyer.client.util.pack.PackA.a(var3.f_a)) {
            this.f_ak.add(var3.f_a);
         }
      }

      this.f_aj = var1;
      this.f_al = System.currentTimeMillis();
      this.f_aT++;
   }

   private void u() {
      this.f_al = System.currentTimeMillis();
      int var1 = this.f_aT;
      Util.ioPool().execute(() -> {
         ArrayList var2 = new ArrayList();

         for (String var4 : com.duelsenjoyer.client.util.pack.PackF.c()) {
            var2.add(com.duelsenjoyer.client.util.pack.PackF.b(var4));
         }

         this.minecraft.execute(() -> {
            if (var1 == this.f_aT) {
               this.a(var2);
            }
         });
      });
   }

   private void v() {
      String var1 = this.f_ac.a().trim();
      if (var1.isEmpty()) {
         this.b(com.duelsenjoyer.client.Lang.a("Enter a pack name first."), true);
         this.a(this.f_ac);
      } else {
         String var2 = com.duelsenjoyer.client.util.pack.PackD.a(var1);
         String var3 = var2;
         int var4 = 1;

         while (com.duelsenjoyer.client.util.pack.PackF.a(var2)) {
            var2 = var3 + "_" + ++var4;
         }

         com.duelsenjoyer.client.util.pack.PackD var5 = new com.duelsenjoyer.client.util.pack.PackD(var2, var1);
         if (com.duelsenjoyer.client.util.pack.PackF.a(var5)) {
            this.f_ac.a("");
            this.b(var5);
            this.t();
            this.b(com.duelsenjoyer.client.Lang.a("Created %s.", var1), false);
         } else {
            this.b(com.duelsenjoyer.client.Lang.a("Could not create the pack."), true);
         }
      }
   }

   private void g(String var1) {
      if (this.f_A == null || !var1.equals(this.f_A.f_b)) {
         com.duelsenjoyer.client.util.pack.PackD var2 = com.duelsenjoyer.client.util.pack.PackF.c(var1);
         if (var2 != null) {
            this.b(var2);
         } else {
            this.b(com.duelsenjoyer.client.Lang.a("Could not open the pack."), true);
         }
      }
   }

   private void b(com.duelsenjoyer.client.util.pack.PackD var1) {
      if (this.f_A != null && this.f_A != var1) {
         this.a(false);
      }

      this.N();
      this.f_A = var1;
      this.f_B = null;
      this.f_R.clear();
      this.f_S.clear();
      this.f_ae.a(var1.f_c);
      this.f_af.a(var1.f_d == null ? "" : var1.f_d);
      this.f_ag.a(var1.f_c);
      this.f_ah.a("");
      this.f_ai.a("");
      this.f_aD = null;
      this.f_aO = 0L;
      this.q();
      this.f_aA = "";
      this.f_an.a();
   }

   private void a(boolean var1) {
      if (this.f_A != null) {
         if (this.f_A.f_c == null || this.f_A.f_c.isBlank()) {
            this.f_A.f_c = this.f_A.f_b;
         }

         boolean var2 = com.duelsenjoyer.client.util.pack.PackF.a(this.f_A);
         if (var1 || !var2) {
            this.b(var2 ? com.duelsenjoyer.client.Lang.a("Saved.") : com.duelsenjoyer.client.Lang.a("Save failed."), !var2);
         }

         if (var2 && this.f_aj != null) {
            for (int var3 = 0; var3 < this.f_aj.size(); var3++) {
               if (this.f_aj.get(var3).f_a.equals(this.f_A.f_b)) {
                  this.f_aj.set(var3, com.duelsenjoyer.client.util.pack.PackF.b(this.f_A.f_b));
               }
            }
         }
      }
   }

   private void w() {
      if (this.f_A != null) {
         String var1 = this.f_A.f_b;
         String var2 = this.f_A.f_c;
         if (this.f_ak.contains(var1)) {
            com.duelsenjoyer.client.util.pack.PackA.f(this.f_A);
         }

         com.duelsenjoyer.client.util.pack.PackF.d(var1);
         this.N();
         this.f_A = null;
         this.f_B = null;
         this.f_ay = null;
         this.t();
         this.b(com.duelsenjoyer.client.Lang.a("Deleted %s.", var2), false);
      }
   }

   private void x() {
      this.a(false);
      Path var1 = com.duelsenjoyer.client.util.pack.PackA.c(this.f_A);
      if (var1 != null) {
         this.f_aA = "resourcepacks/" + var1.getFileName();
         this.b(com.duelsenjoyer.client.Lang.a("Exported to resourcepacks/") + var1.getFileName(), false);
         ClickGuiScreen.a("on");
      } else {
         this.b(com.duelsenjoyer.client.Lang.a("Export failed."), true);
      }
   }

   private void y() {
      this.a(false);
      Path var1 = com.duelsenjoyer.client.util.pack.PackA.d(this.f_A);
      if (var1 != null) {
         this.f_aA = "duelsenjoyer/packs/" + var1.getFileName();
         this.b(com.duelsenjoyer.client.Lang.a("Exported %s.", var1.getFileName().toString()), false);
         ClickGuiScreen.a("on");
      } else {
         this.b(com.duelsenjoyer.client.Lang.a("Export failed."), true);
      }
   }

   private void a(Path var1) {
      try {
         Files.createDirectories(var1);
         com.duelsenjoyer.client.util.EntityUtil.a(var1);
      } catch (Throwable var3) {
         this.b(com.duelsenjoyer.client.Lang.a("Could not open the folder."), true);
      }
   }

   private void z() {
      this.a(false);
      if (this.f_ak.contains(this.f_A.f_b)) {
         com.duelsenjoyer.client.util.pack.PackA.f(this.f_A);
         this.b(com.duelsenjoyer.client.Lang.a("Pack disabled."), false);
         ClickGuiScreen.a("off");
      } else {
         boolean var1 = com.duelsenjoyer.client.util.pack.PackA.e(this.f_A);
         if (var1) {
            this.b(com.duelsenjoyer.client.Lang.a("Pack applied (client-only)."), false);
            ClickGuiScreen.a("on");
         } else {
            this.b(com.duelsenjoyer.client.Lang.a("Could not apply the pack."), true);
         }
      }

      this.t();
   }

   private void A() {
      if (this.f_A != null && !this.f_aC) {
         List var1 = this.o();
         if (!var1.isEmpty()) {
            this.f_aP = this.f_i;
            this.b((String)var1.get(0), true);
         } else {
            this.a(false);
            String var2 = this.f_ag.a().trim();
            if (var2.isEmpty()) {
               var2 = this.f_A.f_c;
            }

            if (var2.length() > 40) {
               var2 = var2.substring(0, 40);
            }

            String var3 = this.f_af.a().trim();
            List var4 = com.duelsenjoyer.client.util.hub.HubE.e(this.f_ah.a());
            String var5 = this.f_ai.a();
            String var6 = this.f_aE ? null : this.n();
            this.f_aC = true;
            this.f_aQ = this.f_i;
            this.f_aD = null;
            this.f_aO = 0L;
            ClickGuiScreen.a("click");
            com.duelsenjoyer.client.util.pack.PackC.a(
                  this.f_A, var2, var3, var4, this.f_aB, var5.isEmpty() ? null : var5, this.f_aE, var6, this.f_aG, this.f_aG == null ? this.f_aK : null
               )
               .whenComplete((var1x, var2x) -> this.minecraft.execute(() -> {
                  this.f_aC = false;
                  if (var2x != null) {
                     this.f_aP = System.currentTimeMillis();
                     String var4x = a((Throwable)var2x) instanceof com.duelsenjoyer.client.util.hub.HubA.I_c var5x ? com.duelsenjoyer.client.util.hub.HubE.a(var5x) : b((Throwable)var2x);
                     this.b(com.duelsenjoyer.client.Lang.a("Publish failed: ") + var4x, true);
                  } else {
                     this.f_aD = String.valueOf(var1x);
                     this.f_aO = System.currentTimeMillis();
                     com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.h();
                     ClickGuiScreen.a("on", 1.1F, 1.0F);
                  }
               }));
         }
      }
   }

   private static Throwable a(Throwable var0) {
      while (var0.getCause() != null && var0.getCause() != var0) {
         var0 = var0.getCause();
      }

      return var0;
   }

   private static String b(Throwable var0) {
      while (var0.getCause() != null && var0.getCause() != var0) {
         var0 = var0.getCause();
      }

      String var1 = var0.getMessage();
      return var1 == null ? var0.getClass().getSimpleName() : var1;
   }

   private void a(PackCreatorPanel.I_a var1) {
      if (this.f_A == null) {
         this.b(com.duelsenjoyer.client.Lang.a("Open or create a pack first."), true);
      } else {
         com.duelsenjoyer.client.util.pack.PackD.I_a var2 = this.f_A.a(var1.f_a, var1.f_b);
         if (var2 != null) {
            this.a(var2, PackCreatorPanel.I_b.PAINT);
         } else {
            com.duelsenjoyer.client.util.pack.PackD.I_a var3 = new com.duelsenjoyer.client.util.pack.PackD.I_a();
            var3.f_a = var1.f_a;
            var3.f_b = var1.f_b;
            com.duelsenjoyer.client.util.pack.PackI.I_a var4 = com.duelsenjoyer.client.util.pack.PackI.a(var1.f_a, var1.f_b);
            if (var4 != null) {
               var3.f_c = var4.f_b;
               if (var4.f_c > var4.f_b && var4.f_c % var4.f_b == 0) {
                  int var5 = Math.min(64, var4.f_c / var4.f_b);
                  var3.f_d = var4.f_b;
                  var3.f_e = var5;
                  var3.f_f = Arrays.copyOf(var4.f_a, var4.f_b * var4.f_b * var5);
                  var3.f_g = var5 > 1;
                  var3.f_h = com.duelsenjoyer.client.util.pack.PackI.a(var1.f_a, var1.f_b, 4);
               } else {
                  var3.f_d = var4.f_c;
                  var3.f_f = (int[])var4.f_a.clone();
               }
            } else {
               var3.f_c = 16;
               var3.f_d = 16;
               var3.f_f = new int[256];
            }

            var3.b();
            this.f_A.f_e.add(var3);
            this.a(var3, PackCreatorPanel.I_b.PAINT);
            this.b(com.duelsenjoyer.client.Lang.a("Added %s.", var1.f_d), false);
         }
      }
   }

   private void a(com.duelsenjoyer.client.util.pack.PackD.I_a var1, PackCreatorPanel.I_b var2) {
      this.f_B = var1;
      this.f_C = 0;
      this.f_R.clear();
      this.f_S.clear();
      this.f_ap.a();
      this.f_aq.a();
      com.duelsenjoyer.client.util.pack.PackI.I_a var3 = com.duelsenjoyer.client.util.pack.PackI.a(var1.f_a, var1.f_b);
      if (var3 != null) {
         this.f_N = var3.f_a;
         this.f_O = var3.f_b;
         this.f_P = var3.f_c;
         this.f_Q = var3.f_c > var3.f_b && var3.f_c % var3.f_b == 0 ? var3.f_b : var3.f_c;
         this.f_M.a(this.f_N, this.f_O, this.f_P);
      } else {
         this.f_N = null;
         this.f_M.b();
      }

      this.c(var2);
   }

   private void a(com.duelsenjoyer.client.util.pack.PackD.I_a var1) {
      if (this.f_A != null) {
         this.f_A.a(var1);
         PackCreatorPanel.I_d var2 = this.f_L.remove(var1);
         if (var2 != null) {
            var2.b();
         }

         if (this.f_B == var1) {
            this.f_B = null;
         }

         this.f_ay = null;
         this.a(false);
         this.b(com.duelsenjoyer.client.Lang.a("Removed %s.", this.b(var1.f_a, var1.f_b)), false);
      }
   }

   private void a(double var1, double var3, boolean var5) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var6 = this.f_B;
      if (var6 != null && !(this.f_Z <= 0.0F) && this.f_y == PackCreatorPanel.I_b.PAINT) {
         int var7 = (int)Math.floor((var1 - this.f_X) / this.f_Z);
         int var8 = (int)Math.floor((var3 - this.f_Y) / this.f_Z);
         int var9 = var5 ? 1 : this.f_D;
         if (!this.f_T) {
            if (var7 >= 0 && var8 >= 0 && var7 < var6.f_c && var8 < var6.f_d) {
               this.f_T = true;
               this.f_U = var5;
               if (var9 != 3) {
                  this.G();
               }

               this.f_V = var7;
               this.f_W = var8;
               if (var9 == 2) {
                  this.a(var7, var8);
               } else {
                  this.a(var7, var8, var9);
               }
            }
         } else if (this.f_U == var5 && var9 != 2) {
            int var10 = this.f_V;
            int var11 = this.f_W;
            int var12 = Math.abs(var7 - var10);
            int var13 = -Math.abs(var8 - var11);
            int var14 = var10 < var7 ? 1 : -1;
            int var15 = var11 < var8 ? 1 : -1;
            int var16 = var12 + var13;
            int var17 = 0;

            while (var17++ < 512) {
               this.a(var10, var11, var9);
               if (var10 == var7 && var11 == var8) {
                  break;
               }

               int var18 = 2 * var16;
               if (var18 >= var13) {
                  var16 += var13;
                  var10 += var14;
               }

               if (var18 <= var12) {
                  var16 += var12;
                  var11 += var15;
               }
            }

            this.f_V = var7;
            this.f_W = var8;
         }
      }
   }

   private void a(int var1, int var2, int var3) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var4 = this.f_B;
      if (var1 >= 0 && var2 >= 0 && var1 < var4.f_c && var2 < var4.f_d) {
         int var5 = this.f_C * var4.f_d + var2;
         switch (var3) {
            case 0:
               this.b(var1, var5, this.f_E);
               break;
            case 1:
               this.b(var1, var5, 0);
            case 2:
            default:
               break;
            case 3:
               this.b(var4.a(var1, var5));
         }
      }
   }

   private void B() {
      if (this.f_T) {
         this.f_T = false;
         if (!this.f_U && (this.f_D == 0 || this.f_D == 2)) {
            this.a(this.f_E);
         }
      }
   }

   private void b(int var1, int var2, int var3) {
      if (this.f_B.a(var1, var2) != var3) {
         this.f_B.a(var1, var2, var3);
         this.f_B.b();
      }
   }

   private void a(int var1, int var2) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var3 = this.f_B;
      int var4 = var3.f_c;
      int var5 = var3.f_d;
      int var6 = this.f_C * var5;
      int var7 = var3.a(var1, var6 + var2);
      if (var7 != this.f_E) {
         boolean[] var8 = new boolean[var4 * var5];
         ArrayDeque var9 = new ArrayDeque();
         var9.push(new int[]{var1, var2});

         while (!var9.isEmpty()) {
            int[] var10 = (int[])var9.pop();
            int var11 = var10[0];
            int var12 = var10[1];
            if (var11 >= 0 && var12 >= 0 && var11 < var4 && var12 < var5 && !var8[var12 * var4 + var11]) {
               var8[var12 * var4 + var11] = true;
               if (var3.a(var11, var6 + var12) == var7) {
                  var3.a(var11, var6 + var12, this.f_E);
                  var9.push(new int[]{var11 + 1, var12});
                  var9.push(new int[]{var11 - 1, var12});
                  var9.push(new int[]{var11, var12 + 1});
                  var9.push(new int[]{var11, var12 - 1});
               }
            }
         }

         var3.b();
      }
   }

   private void a(int var1) {
      this.f_I.remove(var1);
      this.f_I.addFirst(var1);

      while (this.f_I.size() > 10) {
         this.f_I.removeLast();
      }
   }

   private void b(int var1) {
      this.f_E = var1;
      float var2 = (var1 >> 16 & 0xFF) / 255.0F;
      float var3 = (var1 >> 8 & 0xFF) / 255.0F;
      float var4 = (var1 & 0xFF) / 255.0F;
      float var5 = Math.max(var2, Math.max(var3, var4));
      float var6 = Math.min(var2, Math.min(var3, var4));
      float var7 = var5 - var6;
      this.f_H = var5;
      if (var5 > 0.0F) {
         this.f_G = var7 / var5;
      }

      if (var7 > 1.0E-4F) {
         float var8;
         if (var5 == var2) {
            var8 = (var3 - var4) / var7 % 6.0F;
         } else if (var5 == var3) {
            var8 = (var4 - var2) / var7 + 2.0F;
         } else {
            var8 = (var2 - var3) / var7 + 4.0F;
         }

         var8 /= 6.0F;
         this.f_F = var8 < 0.0F ? var8 + 1.0F : var8;
      }
   }

   private void C() {
      this.f_E = this.f_E & 0xFF000000 | a(this.f_F, this.f_G, this.f_H) & 16777215;
      if (this.f_E >>> 24 == 0) {
         this.f_E |= -16777216;
      }
   }

   private static int a(float var0, float var1, float var2) {
      var0 = (var0 % 1.0F + 1.0F) % 1.0F * 6.0F;
      int var3 = (int)Math.floor(var0);
      float var4 = var0 - var3;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var1 * var4);
      float var7 = var2 * (1.0F - var1 * (1.0F - var4));
      float var8;
      float var9;
      float var10;
      switch (var3 % 6) {
         case 0:
            var8 = var2;
            var9 = var7;
            var10 = var5;
            break;
         case 1:
            var8 = var6;
            var9 = var2;
            var10 = var5;
            break;
         case 2:
            var8 = var5;
            var9 = var2;
            var10 = var7;
            break;
         case 3:
            var8 = var5;
            var9 = var6;
            var10 = var2;
            break;
         case 4:
            var8 = var7;
            var9 = var5;
            var10 = var2;
            break;
         default:
            var8 = var2;
            var9 = var5;
            var10 = var6;
      }

      return Math.round(var8 * 255.0F) << 16 | Math.round(var9 * 255.0F) << 8 | Math.round(var10 * 255.0F);
   }

   private void c(int var1) {
      if (this.f_B != null && this.f_B.f_e > 1) {
         this.f_C = Math.floorMod(this.f_C + var1, this.f_B.f_e);
      }
   }

   private void D() {
      if (this.f_B.f_e >= 64) {
         this.b(com.duelsenjoyer.client.Lang.a("At most %d frames.", 64), true);
      } else {
         this.G();
         int var1 = this.f_B.b(this.f_C);
         if (var1 >= 0) {
            this.f_C = var1;
         }
      }
   }

   private void E() {
      if (this.f_B.f_e > 1) {
         this.G();
         this.f_B.c(this.f_C);
         this.f_C = Math.min(this.f_C, this.f_B.f_e - 1);
      }
   }

   private void d(int var1) {
      int var2 = this.f_C + var1;
      if (var2 >= 0 && var2 < this.f_B.f_e) {
         this.G();
         this.f_B.c(this.f_C, var2);
         this.f_C = var2;
      }
   }

   private PackCreatorPanel.I_c F() {
      com.duelsenjoyer.client.util.pack.PackD.I_a var1 = this.f_B;
      return new PackCreatorPanel.I_c(var1.f_c, var1.f_d, var1.f_e, var1.f_g, var1.f_f == null ? new int[0] : (int[])var1.f_f.clone());
   }

   private void a(PackCreatorPanel.I_c var1) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var2 = this.f_B;
      var2.f_c = var1.a;
      var2.f_d = var1.b;
      var2.f_e = var1.c;
      var2.f_g = var1.d;
      var2.f_f = var1.e;
      var2.b();
      this.f_C = Math.min(this.f_C, var2.f_e - 1);
   }

   private void G() {
      if (this.f_B != null && this.f_B.f_f != null) {
         this.f_R.push(this.F());

         while (this.f_R.size() > 48) {
            this.f_R.removeLast();
         }

         this.f_S.clear();
      }
   }

   private void H() {
      if (this.f_B != null && !this.f_R.isEmpty()) {
         this.f_S.push(this.F());
         this.a(this.f_R.pop());
      }
   }

   private void I() {
      if (this.f_B != null && !this.f_S.isEmpty()) {
         this.f_R.push(this.F());
         this.a(this.f_S.pop());
      }
   }

   private void J() {
      com.duelsenjoyer.client.util.pack.PackD.I_a var1 = this.f_B;
      this.G();
      int var2 = this.f_C * var1.f_d * var1.f_c;
      Arrays.fill(var1.f_f, var2, Math.min(var1.f_f.length, var2 + var1.f_c * var1.f_d), 0);
      var1.b();
   }

   private void K() {
      com.duelsenjoyer.client.util.pack.PackD.I_a var1 = this.f_B;
      if (var1 != null && this.f_N != null) {
         this.G();
         int var2 = Math.max(1, this.f_P / Math.max(1, this.f_Q));
         int var3 = Math.min(this.f_C, var2 - 1);
         int var4 = var1.f_c;
         int var5 = var1.f_d;
         int var6 = this.f_C * var4 * var5;

         for (int var7 = 0; var7 < var5; var7++) {
            for (int var8 = 0; var8 < var4; var8++) {
               int var9 = var8 * this.f_O / var4;
               int var10 = var3 * this.f_Q + var7 * this.f_Q / var5;
               var1.f_f[var6 + var7 * var4 + var8] = this.f_N[var10 * this.f_O + var9];
            }
         }

         var1.b();
         this.b(com.duelsenjoyer.client.Lang.a("Frame reset to the original."), false);
      }
   }

   private void e(int var1) {
      com.duelsenjoyer.client.util.pack.PackD.I_a var2 = this.f_B;
      if (var2 != null && var2.f_c != var1) {
         this.G();
         int var3 = var2.f_d == var2.f_c ? var1 : Math.max(1, Math.round((float)var1 * var2.f_d / var2.f_c));
         var2.b(var1, var3);
      }
   }

   private void L() {
      if (this.f_at == null) {
         this.f_at = new ArrayList<>();

         for (Identifier var2 : BuiltInRegistries.BLOCK.keySet()) {
            if ("minecraft".equals(var2.getNamespace()) && com.duelsenjoyer.client.util.pack.PackI.b("block", var2.getPath())) {
               ItemStack var3 = new ItemStack(((Block)BuiltInRegistries.BLOCK.getValue(var2)).asItem());
               this.f_at.add(new PackCreatorPanel.I_a("block", var2.getPath(), var3.isEmpty() ? null : var3));
            }
         }

         for (Identifier var5 : BuiltInRegistries.ITEM.keySet()) {
            if ("minecraft".equals(var5.getNamespace()) && !var5.getPath().equals("air") && com.duelsenjoyer.client.util.pack.PackI.b("item", var5.getPath())) {
               this.f_at.add(new PackCreatorPanel.I_a("item", var5.getPath(), new ItemStack((ItemLike)BuiltInRegistries.ITEM.getValue(var5))));
            }
         }
      }
   }

   private void M() {
      String var1 = this.f_ad.a().trim().toLowerCase(Locale.ROOT);
      String var2 = this.f_av + "|" + var1;
      if (!var2.equals(this.f_aw) && this.f_at != null) {
         this.f_aw = var2;
         this.f_au.clear();

         for (PackCreatorPanel.I_a var4 : this.f_at) {
            if ((this.f_av != 1 || var4.f_a.equals("block")) && (this.f_av != 2 || var4.f_a.equals("item")) && (var1.isEmpty() || var4.f_e.contains(var1))) {
               this.f_au.add(var4);
            }
         }
      }
   }

   private ItemStack a(String var1, String var2) {
      Identifier var3 = Identifier.fromNamespaceAndPath("minecraft", var2);
      if ("block".equals(var1) && BuiltInRegistries.BLOCK.containsKey(var3)) {
         ItemStack var4 = new ItemStack(((Block)BuiltInRegistries.BLOCK.getValue(var3)).asItem());
         return var4.isEmpty() ? null : var4;
      } else {
         return BuiltInRegistries.ITEM.containsKey(var3) ? new ItemStack((ItemLike)BuiltInRegistries.ITEM.getValue(var3)) : null;
      }
   }

   private String b(String var1, String var2) {
      return this.f_ax.computeIfAbsent(var1 + "/" + var2, var3 -> {
         ItemStack var4 = this.a(var1, var2);
         if (var4 != null && !var4.isEmpty()) {
            return var4.getHoverName().getString();
         }

         StringBuilder var5 = new StringBuilder();

         for (String var9 : var2.split("_")) {
            if (!var9.isEmpty()) {
               if (var5.length() > 0) {
                  var5.append(' ');
               }

               var5.append(Character.toUpperCase(var9.charAt(0))).append(var9.substring(1));
            }
         }

         return var5.toString();
      });
   }

   private void a(GuiGraphicsExtractor var1, ItemStack var2, float var3, float var4, float var5) {
      Matrix3x2fStack var6 = var1.pose();
      var6.pushMatrix();
      var6.translate(var3, var4);
      var6.scale(var5 / 16.0F, var5 / 16.0F);
      var1.item(var2, 0, 0);
      var6.popMatrix();
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.pack.PackD.I_a var2, float var3, float var4, float var5, int var6, boolean var7) {
      float var8 = var5;
      float var9 = var5 * var2.f_d / Math.max(1.0F, var2.f_c);
      if (var9 > var5) {
         var8 = var5 * var2.f_c / Math.max(1, var2.f_d);
         var9 = var5;
      }

      float var10 = var3 + (var5 - var8) / 2.0F;
      float var11 = var4 + (var5 - var9) / 2.0F;
      this.b(var1, var10, var11, var10 + var8, var11 + var9, Math.max(2.0F, var8 / 4.0F));
      this.b(var2).a(var1, var10, var11, var8, var9, Math.min(var6, var2.f_e - 1) * var2.f_d, var2.f_d, -1);
      if (var7) {
         Render2DUtil.a(var1, var10 - 0.5F, var11 - 0.5F, var10 + var8 + 0.5F, var11 + var9 + 0.5F, 2.0F, 0.6F, Render2DUtil.a(-1, 0.2F));
      }
   }

   private PackCreatorPanel.I_d b(com.duelsenjoyer.client.util.pack.PackD.I_a var1) {
      PackCreatorPanel.I_d var2 = this.f_L.get(var1);
      if (var2 == null) {
         var2 = new PackCreatorPanel.I_d();
         this.f_L.put(var1, var2);
      }

      if (var2.f_a != var1.f_m || !var2.a() || var2.f_e != var1.f_c || var2.f_f != var1.a()) {
         var2.a(var1.f_f, var1.f_c, var1.a());
         var2.f_a = var1.f_m;
      }

      return var2;
   }

   private void N() {
      for (PackCreatorPanel.I_d var2 : this.f_L.values()) {
         var2.b();
      }

      this.f_L.clear();
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (this.f_j == null && (this.f_y == PackCreatorPanel.I_b.PAINT || this.f_y == PackCreatorPanel.I_b.ANIMATION) && this.f_B != null) {
         int var2 = var1.key();
         if (var1.hasControlDownWithQuirk()) {
            int var3 = var1.shortcutKey();
            if (var3 == 122 && !var1.hasShiftDown()) {
               this.H();
               return true;
            }

            if (var3 == 121 || var3 == 122) {
               this.I();
               return true;
            }
         } else {
            if (var1.isLeft()) {
               this.c(-1);
               return true;
            }

            if (var1.isRight()) {
               this.c(1);
               return true;
            }

            if (this.f_y == PackCreatorPanel.I_b.PAINT) {
               byte var4 = switch (var2) {
                  case 5, 19 -> 0;
                  default -> -1;
                  case 8 -> 1;
                  case 9, 10 -> 2;
                  case 12 -> 3;
               };
               if (var4 >= 0) {
                  this.f_D = var4;
                  ClickGuiScreen.a("tick");
                  return true;
               }
            } else if (var2 == 44) {
               this.f_aR = !this.f_aR;
               this.f_aS = System.currentTimeMillis();
               return true;
            }
         }
      }

      return super.keyPressed(var1);
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      for (int var7 = this.f_ar.size() - 1; var7 >= 0; var7--) {
         float[] var8 = this.f_ar.get(var7);
         if (var1 >= var8[0] && var1 < var8[2] && var3 >= var8[1] && var3 < var8[3]) {
            this.f_as.get(var7).a((float)(-var5) * 36.0F);
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      this.B();
      return super.mouseReleased(var1);
   }

   @Override
   public void removed() {
      if (this.f_A != null) {
         this.a(false);
      }

      this.N();
      this.f_M.b();
      this.q();
      super.removed();
   }

   private final class I_a {
      final String f_a;
      final String f_b;
      final ItemStack f_c;
      final String f_d;
      final String f_e;
      final String f_f;

      I_a(String var2, String var3, ItemStack var4) {
         this.f_a = var2;
         this.f_b = var3;
         this.f_c = var4;
         this.f_d = PackCreatorPanel.this.b(var2, var3);
         this.f_e = (this.f_d + " " + var3 + " " + var3.replace('_', ' ')).toLowerCase(Locale.ROOT);
         this.f_f = var2 + "/" + var3;
      }
   }

   private enum I_b {
      PACKS("Packs", "archive"),
      BROWSE("Browse", "search"),
      PAINT("Paint", "palette"),
      ANIMATION("Animation", "play"),
      MODEL("Model", "cube"),
      EXPORT("Export", "download"),
      PUBLISH("Publish", "send");

      final String label;
      final String icon;

      I_b(String var3, String var4) {
         this.label = var3;
         this.icon = var4;
      }
   }

   private record I_c(int a, int b, int c, boolean d, int[] e) {
   }

   private static final class I_d {
      private final Identifier f_b = Identifier.fromNamespaceAndPath("duelsenjoyer", "respack/tex_" + ++PackCreatorPanel.f_aU);
      private DynamicTexture f_c;
      private NativeImage f_d;
      private int f_e;
      private int f_f;
      int f_a = -2147483648;

      boolean a() {
         return this.f_c != null;
      }

      void a(int[] var1, int var2, int var3) {
         if (var1 != null && var2 > 0 && var3 > 0 && var1.length >= var2 * var3) {
            if (this.f_c == null || this.f_e != var2 || this.f_f != var3) {
               this.b();
               this.f_d = new NativeImage(var2, var3, false);
               this.f_c = new DynamicTexture(() -> "duelsenjoyer pack editor", this.f_d);
               Minecraft.getInstance().getTextureManager().register(this.f_b, this.f_c);
               this.f_e = var2;
               this.f_f = var3;
            }

            for (int var4 = 0; var4 < var3; var4++) {
               for (int var5 = 0; var5 < var2; var5++) {
                  this.f_d.setPixel(var5, var4, var1[var4 * var2 + var5]);
               }
            }

            this.f_c.upload();
         }
      }

      void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
         if (this.f_c != null && var7 > 0 && !(var4 <= 0.0F) && !(var5 <= 0.0F)) {
            Matrix3x2fStack var9 = var1.pose();
            var9.pushMatrix();
            var9.translate(var2, var3);
            var9.scale(var4 / this.f_e, var5 / var7);
            var1.blit(RenderPipelines.GUI_TEXTURED, this.f_b, 0, 0, 0.0F, var6, this.f_e, var7, this.f_e, var7, this.f_e, this.f_f, var8);
            var9.popMatrix();
         }
      }

      void b() {
         if (this.f_c != null) {
            try {
               Minecraft.getInstance().getTextureManager().release(this.f_b);
            } catch (Throwable var2) {
            }

            this.f_c = null;
            this.f_d = null;
         }
      }
   }
}
