package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix3x2fStack;

public final class InventoryPresetEditorPanel extends BaseGuiScreen {
   private static final float f_p = 620.0F;
   private static final float f_q = 384.0F;
   private static final float f_r = 20.0F;
   private static final int[] f_s = new int[]{39, 38, 37, 36};
   private static final int f_t = 40;
   private final com.duelsenjoyer.client.module.player.InventoryPreset f_u;
   private final List<InventoryPresetEditorPanel.I_a> f_v = new ArrayList<>();
   private final List<InventoryPresetEditorPanel.I_a> f_w = new ArrayList<>();
   private int f_x;
   private int f_y = -1;
   private final BaseGuiScreen.I_d f_z = new BaseGuiScreen.I_d();
   private final BaseGuiScreen.I_d f_A = new BaseGuiScreen.I_d();
   private com.duelsenjoyer.client.module.player.InventoryPreset.I_a f_B;
   private float f_C;
   private String f_D;

   public InventoryPresetEditorPanel(Screen var1) {
      super("Inventory Preset Editor", var1);
      this.f_u = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.player.InventoryPreset.class);
      this.f_x = this.f_u.b().isEmpty() ? -1 : 0;
      this.f_z.f_b = 40;
      this.f_z.f_e = () -> this.f_C = 0.0F;
      this.f_A.f_b = 24;
      this.f_A.f_c = var0 -> var0 < 128 && String.valueOf((char)var0).matches("[A-Za-z0-9 _-]");
      this.f_A.f_e = () -> {
         if (this.f_B != null) {
            this.f_B.f_a = this.f_A.a();
         }
      };
      this.f_A.f_g = () -> {
         if (this.f_B != null) {
            this.f_B.f_a = com.duelsenjoyer.client.module.player.InventoryPreset.a(this.f_B.f_a);
            this.f_A.a(this.f_B.f_a);
            this.f_u.e();
         }
      };
   }

   @Override
   protected BaseGuiScreen.I_d a_() {
      return this.f_z;
   }

   public static void l() {
      Minecraft var0 = Minecraft.getInstance();
      var0.gui.setScreen(new InventoryPresetEditorPanel(var0.gui.screen()));
   }

   @Override
   protected int b() {
      return 640;
   }

   @Override
   protected int c() {
      return 404;
   }

   protected void init() {
      super.init();
      if (this.f_v.isEmpty()) {
         for (Item var2 : BuiltInRegistries.ITEM) {
            if (var2 != Items.AIR) {
               InventoryPresetEditorPanel.I_a var3 = new InventoryPresetEditorPanel.I_a();
               var3.f_a = var2;
               var3.f_b = new ItemStack(var2);
               var3.f_c = Component.translatable(var2.getDescriptionId()).getString();
               var3.f_d = var3.f_c.toLowerCase(Locale.ROOT);
               this.f_v.add(var3);
            }
         }
      }

      this.f_D = null;
   }

   private com.duelsenjoyer.client.module.player.InventoryPreset.I_a m() {
      List var1 = this.f_u.b();
      return this.f_x >= 0 && this.f_x < var1.size() ? (com.duelsenjoyer.client.module.player.InventoryPreset.I_a)var1.get(this.f_x) : null;
   }

   private void n() {
      String var1 = this.f_z.a();
      if (!var1.equals(this.f_D)) {
         this.f_D = var1;
         this.f_w.clear();
         String var2 = this.f_z.a().toLowerCase(Locale.ROOT).trim();

         for (InventoryPresetEditorPanel.I_a var4 : this.f_v) {
            if (var2.isEmpty() || var4.f_d.contains(var2)) {
               this.f_w.add(var4);
            }
         }
      }
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      this.n();
      var1.fill(0, 0, this.f_d, this.f_e, 1711276032);
      float var7 = (this.f_d - 620.0F) / 2.0F;
      float var8 = Math.max(6.0F, (this.f_e - 384.0F) / 2.0F);
      float var9 = var7 + 620.0F;
      float var10 = var8 + 384.0F;
      this.b(var1, var7, var8, var9, var10);
      this.b(var1, com.duelsenjoyer.client.Lang.a("Inventory Preset"), var7 + 14.0F, var8 + 11.0F, e());
      String var11 = com.duelsenjoyer.client.Lang.a("Build a layout, then load it to see the ghost overlay in your inventory.");
      this.a(
         var1,
         this.a(var11, 470.0F - this.c(com.duelsenjoyer.client.Lang.a("Inventory Preset"))),
         var7 + 20.0F + this.c(com.duelsenjoyer.client.Lang.a("Inventory Preset")),
         var8 + 11.0F,
         -6514261
      );
      this.a(var1, var9 - 74.0F, var8 + 8.0F, 62.0F, 15.0F, com.duelsenjoyer.client.Lang.a("Done"), true, this::onClose);
      float var12 = var8 + 32.0F;
      float var13 = var10 - 12.0F;
      this.d(var1, var7 + 12.0F, var12, 168.0F, var13);
      Render2DUtil.a(var1, var7 + 190.0F, var12, var7 + 190.5F, var13, Render2DUtil.a(-1, 0.07F));
      this.e(var1, var7 + 202.0F, var12, 212.0F, var13);
      Render2DUtil.a(var1, var7 + 424.0F, var12, var7 + 424.5F, var13, Render2DUtil.a(-1, 0.07F));
      this.f(var1, var7 + 436.0F, var12, var9 - 12.0F, var13);
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.a(var1, "Presets", var2, var3);
      String var6 = this.f_u.b().size() + "/16";
      this.a(var1, var6, var2 + var4 - this.b(var6), var3, -6514261);
      var3 += 14.0F;
      List var7 = this.f_u.b();
      if (this.f_x >= var7.size()) {
         this.f_x = var7.size() - 1;
      }

      float var8 = Math.min(21.0F, (var5 - 2.0F - var3) / (var7.size() + (this.f_u.d() ? 1 : 0)));
      float var9 = var8 >= 20.0F ? 3.0F : 2.0F;
      float var10 = var8 - var9;
      float var11 = (var10 - 8.0F) / 2.0F;

      for (int var12 = 0; var12 < var7.size(); var12++) {
         com.duelsenjoyer.client.module.player.InventoryPreset.I_a var13 = (com.duelsenjoyer.client.module.player.InventoryPreset.I_a)var7.get(var12);
         float var14 = var3 + var12 * var8;
         boolean var15 = var12 == this.f_x;
         boolean var16 = this.f_u.c() == var13;
         boolean var17 = this.a(var2, var14, var2 + var4, var14 + var10);
         Render2DUtil.a(var1, var2, var14, var2 + var4, var14 + var10, 4.0F, var15 ? Render2DUtil.a(e(), 0.2F) : Render2DUtil.a(-1, var17 ? 0.07F : 0.035F));
         if (var15) {
            Render2DUtil.a(var1, var2, var14, var2 + var4, var14 + var10, 4.0F, 0.6F, Render2DUtil.a(e(), 0.7F));
         }

         int var18 = var12;
         this.a(var2, var14, var2 + var4, var14 + var10, () -> {
            this.f_x = var18;
            this.f_y = -1;
         }, null, null);
         if (var16) {
            Render2DUtil.a(var1, var2 + 3.0F, var14 + var11, var2 + 5.0F, var14 + var11 + 8.0F, 1.0F, e());
         }

         this.a(var1, this.a(var13.f_a, var4 - 46.0F), var2 + 9.0F, var14 + var11, var15 ? -723976 : Render2DUtil.a(-723976, -6514261, 0.3F));
         String var19 = var13.f_b.size() + "";
         this.a(var1, var19, var2 + var4 - 16.0F - this.b(var19), var14 + var11, -6514261);
         this.a(var1, var2 + var4 - 14.0F, var14 + (var10 - 10.0F) / 2.0F, 11.0F, 10.0F, "×", false, () -> {
            var7.remove(var18);
            if (this.f_u.c() == var13) {
               this.f_u.a((com.duelsenjoyer.client.module.player.InventoryPreset.I_a)null);
            }

            this.f_u.e();
            if (var18 < this.f_x) {
               this.f_x--;
            } else if (var18 == this.f_x) {
               this.f_y = -1;
            }

            if (this.f_x >= var7.size()) {
               this.f_x = var7.size() - 1;
            }
         });
      }

      float var21 = var3 + var7.size() * var8;
      if (this.f_u.d()) {
         this.a(var1, var2, var21, var4, Math.min(15.0F, var10), "+ " + com.duelsenjoyer.client.Lang.a("New preset"), false, () -> {
            var7.add(new com.duelsenjoyer.client.module.player.InventoryPreset.I_a(this.o()));
            this.f_x = var7.size() - 1;
            this.f_y = -1;
            this.f_u.e();
         });
      }
   }

   private String o() {
      String var1 = "Preset";

      for (int var2 = 1; var2 < 100; var2++) {
         String var3 = var2 == 1 ? var1 : var1 + " " + var2;
         boolean var4 = false;

         for (com.duelsenjoyer.client.module.player.InventoryPreset.I_a var6 : this.f_u.b()) {
            if (var6.f_a.equalsIgnoreCase(var3)) {
               var4 = true;
               break;
            }
         }

         if (!var4) {
            return var3;
         }
      }

      return var1;
   }

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.a(var1, "Layout", var2, var3);
      com.duelsenjoyer.client.module.player.InventoryPreset.I_a var6 = this.m();
      var3 += 16.0F;
      if (var6 == null) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("Create a preset on the left to start."), var2, var3 + 6.0F, -6514261);
      } else {
         if (this.f_j != this.f_A || this.f_B != var6) {
            if (this.f_j == this.f_A) {
               this.a((BaseGuiScreen.I_d)null);
            }

            this.f_B = var6;
            this.f_A.a(var6.f_a);
         }

         this.a(var1, this.f_A, var2, var3, var4, 15.0F, com.duelsenjoyer.client.Lang.a("Preset name"), null);
         var3 += 21.0F;
         float var7 = (var4 - 8.0F) / 3.0F;
         boolean var8 = this.f_u.c() == var6;
         this.a(
            var1,
            var2,
            var3,
            var7,
            15.0F,
            var8 ? com.duelsenjoyer.client.Lang.a("Loaded") : com.duelsenjoyer.client.Lang.a("Load"),
            var8,
            () -> this.f_u.a(var8 ? null : var6)
         );
         this.a(var1, var2 + var7 + 4.0F, var3, var7, 15.0F, com.duelsenjoyer.client.Lang.a("Capture"), false, () -> {
            if (this.minecraft.player != null) {
               this.f_u.b(var6);
            }
         });
         this.a(var1, var2 + 2.0F * (var7 + 4.0F), var3, var7, 15.0F, com.duelsenjoyer.client.Lang.a("Clear"), false, () -> {
            var6.f_b.clear();
            this.f_u.e();
         });
         var3 += 22.0F;
         float var9 = 180.0F;
         float var10 = var2 + (var4 - var9) / 2.0F;
         float var11 = var3;

         for (int var12 = 0; var12 < 9; var12++) {
            this.a(var1, var6, var12, var10 + var12 * 20.0F, var11);
         }

         var11 += 23.0F;

         for (int var20 = 0; var20 < 3; var20++) {
            for (int var13 = 0; var13 < 9; var13++) {
               this.a(var1, var6, 9 + var20 * 9 + var13, var10 + var13 * 20.0F, var11 + var20 * 20.0F);
            }
         }

         var11 += 66.0F;

         for (int var21 = 0; var21 < f_s.length; var21++) {
            this.a(var1, var6, f_s[var21], var10 + var21 * 20.0F, var11);
         }

         this.a(var1, var6, 40, var10 + 160.0F, var11);
         var11 += 26.0F;
         String var22 = this.f_y >= 0
            ? com.duelsenjoyer.client.Lang.a("Pick an item on the right  ·  right-click a cell to clear")
            : com.duelsenjoyer.client.Lang.a("Click a slot to select it, or use Capture");
         this.b(var1, var22, var2, var11, var4, -6514261);
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.player.InventoryPreset.I_a var2, int var3, float var4, float var5) {
      boolean var6 = this.f_y == var3;
      boolean var7 = this.a(var4, var5, var4 + 20.0F, var5 + 20.0F);
      Render2DUtil.a(var1, var4 + 1.0F, var5 + 1.0F, var4 + 20.0F - 1.0F, var5 + 20.0F - 1.0F, 3.0F, var6 ? Render2DUtil.a(e(), 0.28F) : Render2DUtil.a(-1, var7 ? 0.1F : 0.05F));
      if (var6) {
         Render2DUtil.a(var1, var4 + 1.0F, var5 + 1.0F, var4 + 20.0F - 1.0F, var5 + 20.0F - 1.0F, 3.0F, 0.6F, Render2DUtil.a(e(), 0.8F));
      }

      Item var8 = var2.f_b.get(var3);
      if (var8 != null && var8 != Items.AIR) {
         this.a(var1, new ItemStack(var8), var4 + 2.0F, var5 + 2.0F, 1.0F);
      }

      this.a(var4, var5, var4 + 20.0F, var5 + 20.0F, () -> this.f_y = var3, null, () -> {
         var2.f_b.remove(var3);
         this.f_u.e();
      });
   }

   private void f(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      this.a(var1, "Items", var2, var3);
      String var7 = this.f_w.size() + "";
      this.a(var1, var7, var4 - this.b(var7), var3, -6514261);
      var3 += 14.0F;
      this.a(var1, this.f_z, var2, var3, var6, 15.0F, com.duelsenjoyer.client.Lang.a("Type to search…"), "search");
      var3 += 21.0F;
      float var8 = var3;
      float var9 = var5;
      int var10 = Math.max(1, (int)(var6 / 20.0F));
      int var11 = (this.f_w.size() + var10 - 1) / var10;
      float var12 = var11 * 20.0F;
      float var13 = var9 - var8;
      float var14 = Math.max(0.0F, var12 - var13);
      this.f_C = Math.max(0.0F, Math.min(var14, this.f_C));
      Render2DUtil.a(var1, var2 - 2.0F, var8 - 2.0F, var4 + 2.0F, var9 + 1.0F, 5.0F, Render2DUtil.a(-16777216, 0.18F));
      var1.enableScissor((int)Math.floor(var2 - 2.0F), (int)Math.floor(var8), (int)Math.ceil(var4 + 2.0F), (int)Math.ceil(var9));
      InventoryPresetEditorPanel.I_a var15 = null;
      com.duelsenjoyer.client.module.player.InventoryPreset.I_a var16 = this.m();

      for (int var17 = 0; var17 < this.f_w.size(); var17++) {
         float var18 = var2 + var17 % var10 * 20.0F;
         float var19 = var8 + var17 / var10 * 20.0F - this.f_C;
         if (!(var19 + 20.0F < var8) && !(var19 > var9)) {
            InventoryPresetEditorPanel.I_a var20 = this.f_w.get(var17);
            boolean var21 = var19 >= var8 - 10.0F && var19 + 20.0F <= var9 + 10.0F;
            boolean var22 = var21 && this.a(var18, Math.max(var19, var8), var18 + 20.0F, Math.min(var19 + 20.0F, var9));
            if (var22) {
               Render2DUtil.a(var1, var18 + 0.5F, var19 + 0.5F, var18 + 20.0F - 0.5F, var19 + 20.0F - 0.5F, 3.0F, Render2DUtil.a(e(), 0.18F));
            }

            this.a(var1, var20.f_b, var18 + 2.0F, var19 + 2.0F, 1.0F);
            if (var22) {
               var15 = var20;
               InventoryPresetEditorPanel.I_a var23 = var20;
               this.a(var18, Math.max(var19, var8), var18 + 20.0F, Math.min(var19 + 20.0F, var9), () -> this.a(var23.f_a), null, null);
            }
         }
      }

      var1.disableScissor();
      if (this.f_w.isEmpty()) {
         String var26 = com.duelsenjoyer.client.Lang.a("Nothing found");
         this.a(var1, var26, var2 + (var6 - this.b(var26)) / 2.0F, var8 + var13 / 2.0F - 4.0F, -6514261);
      }

      if (var14 > 0.0F) {
         float var27 = Math.max(12.0F, var13 * var13 / var12);
         float var29 = var8 + (var13 - var27) * (this.f_C / var14);
         Render2DUtil.a(var1, var4 + 3.0F, var29, var4 + 4.5F, var29 + var27, 0.75F, Render2DUtil.a(e(), 0.7F));
      }

      if (var15 != null) {
         String var28 = var15.f_c + (var16 != null && this.f_y >= 0 ? "" : "  §7· " + com.duelsenjoyer.client.Lang.a("select a slot first"));
         var1.setTooltipForNextFrame(this.font, Component.literal(var28), (int)(this.f_f * this.f_c), (int)(this.f_g * this.f_c));
      }
   }

   private void a(Item var1) {
      com.duelsenjoyer.client.module.player.InventoryPreset.I_a var2 = this.m();
      if (var2 != null && this.f_y >= 0) {
         var2.f_b.put(this.f_y, var1);
         this.f_u.e();
      }
   }

   private void b(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, int var6) {
      String[] var7 = var2.split(" ");
      StringBuilder var8 = new StringBuilder();

      for (String var12 : var7) {
         String var13 = var8.length() == 0 ? var12 : var8 + " " + var12;
         if (this.b(var13) > var5 && var8.length() > 0) {
            this.a(var1, var8.toString(), var3, var4, var6);
            var4 += 10.0F;
            var8 = new StringBuilder(var12);
         } else {
            var8 = new StringBuilder(var13);
         }
      }

      if (var8.length() > 0) {
         this.a(var1, var8.toString(), var3, var4, var6);
      }
   }

   private void a(GuiGraphicsExtractor var1, ItemStack var2, float var3, float var4, float var5) {
      Matrix3x2fStack var6 = var1.pose();
      var6.pushMatrix();
      var6.translate(var3, var4);
      var6.scale(var5, var5);
      var1.item(var2, 0, 0);
      var6.popMatrix();
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      this.f_C -= (float)var5 * 20.0F * 1.5F;
      return true;
   }

   @Override
   public void onClose() {
      com.duelsenjoyer.client.module.player.InventoryPreset.I_a var1 = this.m();
      if (var1 != null) {
         var1.f_a = com.duelsenjoyer.client.module.player.InventoryPreset.a(var1.f_a);
      }

      this.f_u.e();
      super.onClose();
   }

   private static final class I_a {
      Item f_a;
      ItemStack f_b;
      String f_c;
      String f_d;
   }
}
