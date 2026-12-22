package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.ShapedCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import org.joml.Matrix3x2fStack;

public final class FastCraftEditorPanel extends BaseGuiScreen {
   private static final float f_p = 600.0F;
   private static final float f_q = 360.0F;
   private static final float f_r = 20.0F;
   private final com.duelsenjoyer.client.module.utility.FastCraft f_s;
   private final List<FastCraftEditorPanel.I_a> f_t = new ArrayList<>();
   private final List<FastCraftEditorPanel.I_a> f_u = new ArrayList<>();
   private ContextMap f_v;
   private final BaseGuiScreen.I_d f_w = new BaseGuiScreen.I_d();
   private boolean f_x;
   private boolean f_y;
   private int f_z;
   private com.duelsenjoyer.client.module.utility.FastCraft.I_b f_A;
   private float f_B;
   private long f_C;
   private String f_D = null;
   private long f_E;

   public FastCraftEditorPanel(Screen var1, com.duelsenjoyer.client.module.utility.FastCraft var2) {
      super("Fast Craft Editor", var1);
      this.f_s = var2;
      this.f_z = var2.b().isEmpty() ? -1 : 0;
      this.f_w.f_b = 40;
      this.f_w.f_e = () -> this.f_B = 0.0F;
   }

   @Override
   protected int b() {
      return 620;
   }

   @Override
   protected int c() {
      return 380;
   }

   protected void init() {
      super.init();
      this.l();
   }

   private void l() {
      this.f_t.clear();
      LocalPlayer var1 = this.minecraft.player;
      if (var1 != null) {
         this.f_v = SlotDisplayContext.fromLevel(var1.level());
         LinkedHashMap var2 = new LinkedHashMap();

         for (RecipeCollection var4 : var1.getRecipeBook().getCollections()) {
            for (RecipeDisplayEntry var6 : var4.getRecipes()) {
               RecipeDisplay var7 = var6.display();
               if (com.duelsenjoyer.client.module.utility.FastCraft.a(var7)) {
                  ItemStack var8 = var7.result().resolveForFirstStack(this.f_v);
                  if (!var8.isEmpty()) {
                     FastCraftEditorPanel.I_a var9 = (FastCraftEditorPanel.I_a)var2.get(var8.getItem());
                     if (var9 == null) {
                        var9 = new FastCraftEditorPanel.I_a();
                        var9.f_a = var8.getItem();
                        var9.f_b = new ItemStack(var8.getItem());
                        var9.f_c = Component.translatable(var8.getItem().getDescriptionId()).getString();
                        var9.f_d = var9.f_c.toLowerCase(Locale.ROOT);
                        var2.put(var9.f_a, var9);
                     }

                     var9.f_e.add(var6);
                     var9.f_f = var9.f_f | com.duelsenjoyer.client.module.utility.FastCraft.a(var7, 2, 2);
                  }
               }
            }
         }

         this.f_t.addAll(var2.values());
         this.m();
         this.f_D = null;
      }
   }

   private void m() {
      LocalPlayer var1 = this.minecraft.player;
      if (var1 != null) {
         StackedItemContents var2 = new StackedItemContents();
         var1.getInventory().fillStackedContents(var2);
         var1.containerMenu.slots.forEach(var1x -> {
            if (!(var1x.container instanceof Inventory) && var1x.hasItem()) {
               var2.accountStack(var1x.getItem());
            }
         });

         for (FastCraftEditorPanel.I_a var4 : this.f_t) {
            var4.f_g = false;

            for (RecipeDisplayEntry var6 : var4.f_e) {
               if (var6.canCraft(var2)) {
                  var4.f_g = true;
                  break;
               }
            }
         }

         this.f_C = System.currentTimeMillis();
         this.f_D = null;
      }
   }

   private void n() {
      String var1 = this.f_w.a() + "|" + this.f_x + "|" + this.f_y;
      if (!var1.equals(this.f_D)) {
         this.f_D = var1;
         this.f_u.clear();
         String var2 = this.f_w.a().toLowerCase(Locale.ROOT).trim();

         for (FastCraftEditorPanel.I_a var4 : this.f_t) {
            if ((var2.isEmpty() || var4.f_d.contains(var2)) && (!this.f_x || var4.f_g) && (!this.f_y || var4.f_f)) {
               this.f_u.add(var4);
            }
         }
      }
   }

   private FastCraftEditorPanel.I_a a(Item var1) {
      for (FastCraftEditorPanel.I_a var3 : this.f_t) {
         if (var3.f_a == var1) {
            return var3;
         }
      }

      return null;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      if (this.minecraft.player == null) {
         this.onClose();
      } else {
         if (System.currentTimeMillis() - this.f_C > 1000L) {
            this.m();
         }

         this.n();
         var1.fill(0, 0, this.f_d, this.f_e, 1711276032);
         float var7 = (this.f_d - 600.0F) / 2.0F;
         float var8 = Math.max(6.0F, (this.f_e - 360.0F) / 2.0F);
         float var9 = var7 + 600.0F;
         float var10 = var8 + 360.0F;
         this.b(var1, var7, var8, var9, var10);
         this.b(var1, com.duelsenjoyer.client.Lang.a("Fast Craft"), var7 + 14.0F, var8 + 11.0F, e());
         String var11 = com.duelsenjoyer.client.Lang.a("Pick a recipe on the right for the selected preset · only recipes in your recipe book");
         this.a(
            var1,
            this.a(var11, 480.0F - this.c(com.duelsenjoyer.client.Lang.a("Fast Craft"))),
            var7 + 20.0F + this.c(com.duelsenjoyer.client.Lang.a("Fast Craft")),
            var8 + 11.0F,
            -6514261
         );
         this.a(var1, var9 - 74.0F, var8 + 8.0F, 62.0F, 15.0F, com.duelsenjoyer.client.Lang.a("Done"), true, this::onClose);
         float var12 = var8 + 32.0F;
         this.d(var1, var7 + 12.0F, var12, 214.0F, var10 - 12.0F);
         Render2DUtil.a(var1, var7 + 236.0F, var12, var7 + 236.5F, var10 - 12.0F, Render2DUtil.a(-1, 0.07F));
         this.e(var1, var7 + 248.0F, var12, var9 - 12.0F, var10 - 12.0F);
      }
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      this.a(var1, "Presets", var2, var3);
      var3 += 14.0F;
      List var6 = this.f_s.b();
      if (this.f_z >= var6.size()) {
         this.f_z = var6.size() - 1;
      }

      float var7 = 34.0F;

      for (int var8 = 0; var8 < var6.size(); var8++) {
         com.duelsenjoyer.client.module.utility.FastCraft.I_b var9 = (com.duelsenjoyer.client.module.utility.FastCraft.I_b)var6.get(var8);
         float var10 = var3 + var8 * (var7 + 3.0F);
         boolean var11 = var8 == this.f_z;
         boolean var12 = this.a(var2, var10, var2 + var4, var10 + var7);
         Render2DUtil.a(var1, var2, var10, var2 + var4, var10 + var7, 5.0F, var11 ? Render2DUtil.a(e(), 0.2F) : Render2DUtil.a(-1, var12 ? 0.07F : 0.035F));
         if (var11) {
            Render2DUtil.a(var1, var2, var10, var2 + var4, var10 + var7, 5.0F, 0.6F, Render2DUtil.a(e(), 0.7F));
         }

         int var13 = var8;
         this.a(var2, var10, var2 + var4, var10 + var7, () -> this.f_z = var13, null, null);
         this.a(var1, var9.f_a == Items.AIR ? Items.BARRIER.getDefaultInstance() : var9.f_a.getDefaultInstance(), var2 + 5.0F, var10 + 3.0F, 1.0F);
         String var14 = var9.f_a == Items.AIR
            ? com.duelsenjoyer.client.Lang.a("Pick a recipe")
            : Component.translatable(var9.f_a.getDescriptionId()).getString();
         this.a(var1, this.a(var14, var4 - 44.0F), var2 + 25.0F, var10 + 4.0F, -723976);
         if (var9.f_c >= 0) {
            String var15 = "#" + (var9.f_c + 1);
            this.a(var1, var15, var2 + var4 - 22.0F - this.b(var15), var10 + 4.0F, -6514261);
         }

         this.a(var1, var2 + var4 - 16.0F, var10 + 3.0F, 12.0F, 11.0F, "×", false, () -> {
            var6.remove(var13);
            if (this.f_A == var9) {
               this.f_A = null;
            }

            if (var13 < this.f_z) {
               this.f_z--;
            }

            if (this.f_z >= var6.size()) {
               this.f_z = var6.size() - 1;
            }

            this.f_s.d();
         });
         float var25 = var10 + 18.0F;
         float var16 = var2 + 25.0F;

         for (com.duelsenjoyer.client.module.utility.FastCraft.I_a var20 : com.duelsenjoyer.client.module.utility.FastCraft.I_a.values()) {
            this.a(var1, var16, var25, 34.0F, 12.0F, com.duelsenjoyer.client.Lang.a(var20.name()), var9.f_b == var20, () -> {
               var9.f_b = var20;
               this.f_z = var13;
               this.f_s.d();
            });
            var16 += 36.0F;
         }

         String var26 = this.f_A == var9 ? com.duelsenjoyer.client.Lang.a("Press a key…") : com.duelsenjoyer.client.Lang.a("Key") + ": " + var9.c();
         this.a(var1, var16 + 2.0F, var25, var2 + var4 - var16 - 6.0F, 12.0F, var26, this.f_A == var9, () -> {
            this.f_A = this.f_A == var9 ? null : var9;
            this.f_z = var13;
         });
      }

      float var22 = var3 + var6.size() * (var7 + 3.0F);
      if (this.f_s.c()) {
         this.a(var1, var2, var22, var4, 16.0F, "+ " + com.duelsenjoyer.client.Lang.a("New preset"), false, () -> {
            var6.add(new com.duelsenjoyer.client.module.utility.FastCraft.I_b());
            this.f_z = var6.size() - 1;
         });
         var22 += 22.0F;
      }

      String var23 = com.duelsenjoyer.client.Lang.a("One = one craft · Stack = one full grid · All = until the ingredients run out");
      float var24 = var5 - 22.0F;
      if (var24 > var22) {
         this.b(var1, var23, var2, var24, var4, -6514261);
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

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      this.a(var1, "Recipes", var2, var3);
      String var7 = this.f_u.size() + " / " + this.f_t.size();
      this.a(var1, var7, var4 - this.b(var7), var3, -6514261);
      var3 += 14.0F;
      float var8 = var6 - 150.0F;
      this.a(var1, this.f_w, var2, var3, var8, 15.0F, com.duelsenjoyer.client.Lang.a("Type to search…"), "search");
      this.a(var1, var2 + var8 + 4.0F, var3, 72.0F, 15.0F, com.duelsenjoyer.client.Lang.a("Craftable"), this.f_x, () -> this.f_x = !this.f_x);
      this.a(var1, var2 + var8 + 80.0F, var3, 70.0F, 15.0F, com.duelsenjoyer.client.Lang.a("Fits 2x2"), this.f_y, () -> this.f_y = !this.f_y);
      var3 += 21.0F;
      List var9 = this.f_s.b();
      com.duelsenjoyer.client.module.utility.FastCraft.I_b var10 = this.f_z >= 0 && this.f_z < var9.size() ? (com.duelsenjoyer.client.module.utility.FastCraft.I_b)var9.get(this.f_z) : null;
      FastCraftEditorPanel.I_a var11 = var10 == null ? null : this.a(var10.f_a);
      float var12 = var11 != null && var11.f_e.size() > 1 ? 30.0F : 0.0F;
      float var13 = var3;
      float var14 = var5 - var12;
      int var15 = Math.max(1, (int)(var6 / 20.0F));
      int var16 = (this.f_u.size() + var15 - 1) / var15;
      float var17 = var16 * 20.0F;
      float var18 = var14 - var13;
      float var19 = Math.max(0.0F, var17 - var18);
      this.f_B = Math.max(0.0F, Math.min(var19, this.f_B));
      Render2DUtil.a(var1, var2 - 2.0F, var13 - 2.0F, var4 + 2.0F, var14 + 1.0F, 5.0F, Render2DUtil.a(-16777216, 0.18F));
      var1.enableScissor((int)Math.floor(var2 - 2.0F), (int)Math.floor(var13), (int)Math.ceil(var4 + 2.0F), (int)Math.ceil(var14));
      FastCraftEditorPanel.I_a var20 = null;

      for (int var21 = 0; var21 < this.f_u.size(); var21++) {
         float var22 = var2 + var21 % var15 * 20.0F;
         float var23 = var13 + var21 / var15 * 20.0F - this.f_B;
         if (!(var23 + 20.0F < var13) && !(var23 > var14)) {
            FastCraftEditorPanel.I_a var24 = this.f_u.get(var21);
            boolean var25 = var23 >= var13 - 10.0F && var23 + 20.0F <= var14 + 10.0F;
            boolean var26 = var25 && this.a(var22, Math.max(var23, var13), var22 + 20.0F, Math.min(var23 + 20.0F, var14));
            boolean var27 = var10 != null && var10.f_a == var24.f_a;
            if (var27 || var26) {
               Render2DUtil.a(var1, var22 + 0.5F, var23 + 0.5F, var22 + 20.0F - 0.5F, var23 + 20.0F - 0.5F, 3.0F, Render2DUtil.a(e(), var27 ? 0.35F : 0.18F));
            }

            this.a(var1, var24.f_b, var22 + 2.0F, var23 + 2.0F, 1.0F);
            if (!var24.f_g) {
               Render2DUtil.a(var1, var22 + 1.0F, var23 + 1.0F, var22 + 20.0F - 1.0F, var23 + 20.0F - 1.0F, 3.0F, -1945301996);
            }

            if (var24.f_e.size() > 1) {
               Render2DUtil.a(var1, var22 + 20.0F - 3.0F, var23 + 3.0F, 1.4F, e());
            }

            if (var26) {
               var20 = var24;
               this.a(var22, Math.max(var23, var13), var22 + 20.0F, Math.min(var23 + 20.0F, var14), () -> this.a(var24), null, null);
            }
         }
      }

      var1.disableScissor();
      if (this.f_u.isEmpty()) {
         String var30 = this.f_t.isEmpty() ? com.duelsenjoyer.client.Lang.a("Your recipe book is empty") : com.duelsenjoyer.client.Lang.a("Nothing found");
         this.a(var1, var30, var2 + (var6 - this.b(var30)) / 2.0F, var13 + var18 / 2.0F - 4.0F, -6514261);
      }

      if (var19 > 0.0F) {
         float var31 = Math.max(12.0F, var18 * var18 / var17);
         float var33 = var13 + (var18 - var31) * (this.f_B / var19);
         Render2DUtil.a(var1, var4 + 3.0F, var33, var4 + 4.5F, var33 + var31, 0.75F, Render2DUtil.a(e(), 0.7F));
      }

      if (var12 > 0.0F) {
         this.a(var1, var2, var14 + 6.0F, var6, var10, var11);
      }

      if (var20 != null) {
         String var32 = var20.f_c
            + (var20.f_e.size() > 1 ? "  (" + var20.f_e.size() + " " + com.duelsenjoyer.client.Lang.a("recipes") + ")" : "")
            + (var20.f_g ? "" : "  · " + com.duelsenjoyer.client.Lang.a("missing ingredients"));
         var1.setTooltipForNextFrame(this.font, Component.literal(var32), (int)(this.f_f * this.f_c), (int)(this.f_g * this.f_c));
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, com.duelsenjoyer.client.module.utility.FastCraft.I_b var5, FastCraftEditorPanel.I_a var6) {
      this.a(var1, com.duelsenjoyer.client.Lang.a("Recipe"), var2, var3 + 6.0F, -6514261);
      float var7 = var2 + this.b(com.duelsenjoyer.client.Lang.a("Recipe")) + 8.0F;
      this.a(var1, var7, var3, 34.0F, 20.0F, com.duelsenjoyer.client.Lang.a("Any"), var5.f_c < 0, () -> {
         var5.f_c = -1;
         this.f_s.d();
      });
      var7 += 38.0F;

      for (int var8 = 0; var8 < var6.f_e.size() && var7 < var2 + var4 - 20.0F; var8++) {
         List var9 = a(var6.f_e.get(var8).display());
         int var10 = Math.min(4, var9.size());
         float var11 = 8.0F + var10 * 11.0F;
         int var12 = var8;
         this.a(var1, var7, var3, var11, 20.0F, "", var5.f_c == var8, () -> {
            var5.f_c = var12;
            this.f_s.d();
         });
         float var13 = var7 + 4.0F;
         Item var14 = null;
         int var15 = 0;

         for (int var16 = 0; var15 < var9.size() && var16 < var10; var15++) {
            ItemStack var17 = ((SlotDisplay)var9.get(var15)).resolveForFirstStack(this.f_v);
            if (!var17.isEmpty() && var17.getItem() != var14) {
               var14 = var17.getItem();
               this.a(var1, var17, var13, var3 + 4.5F, 0.68F);
               var13 += 11.0F;
               var16++;
            }
         }

         var7 += var11 + 4.0F;
      }
   }

   private static List<SlotDisplay> a(RecipeDisplay var0) {
      if (var0 instanceof ShapedCraftingRecipeDisplay var2) {
         return var2.ingredients();
      } else {
         return var0 instanceof ShapelessCraftingRecipeDisplay var1 ? var1.ingredients() : List.of();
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

   private void a(FastCraftEditorPanel.I_a var1) {
      List var2 = this.f_s.b();
      com.duelsenjoyer.client.module.utility.FastCraft.I_b var3;
      if (this.f_z >= 0 && this.f_z < var2.size()) {
         var3 = (com.duelsenjoyer.client.module.utility.FastCraft.I_b)var2.get(this.f_z);
      } else {
         if (!this.f_s.c()) {
            return;
         }

         var3 = new com.duelsenjoyer.client.module.utility.FastCraft.I_b();
         var2.add(var3);
         this.f_z = var2.size() - 1;
      }

      var3.f_a = var1.f_a;
      var3.f_c = -1;
      this.f_s.d();
   }

   @Override
   protected boolean a(double var1, double var3, double var5) {
      this.f_B -= (float)var5 * 20.0F * 1.5F;
      return true;
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (this.f_A == null) {
         this.f_E = 0L;
         return super.keyPressed(var1);
      }

      int var2 = var1.key();
      if (var2 != 41 && var2 != 42 && var2 != 76) {
         this.f_A.f_d = true;
         this.f_A.f_e = var2;
      } else {
         this.f_A.f_e = -1;
      }

      this.f_A = null;
      this.f_E = System.currentTimeMillis() + 60L;
      this.f_s.d();
      return true;
   }

   @Override
   protected BaseGuiScreen.I_d a_() {
      return this.f_A == null ? this.f_w : null;
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      return this.f_A == null && System.currentTimeMillis() >= this.f_E ? super.charTyped(var1) : true;
   }

   @Override
   protected boolean a(double var1, double var3, int var5) {
      if (this.f_A == null || var5 != 2 && var5 < 4) {
         return false;
      }

      this.f_A.f_d = false;
      this.f_A.f_e = var5;
      this.f_A = null;
      this.f_s.d();
      return true;
   }

   @Override
   public void onClose() {
      this.f_s.d();
      super.onClose();
   }

   private static final class I_a {
      Item f_a;
      ItemStack f_b;
      String f_c;
      String f_d;
      final List<RecipeDisplayEntry> f_e = new ArrayList<>();
      boolean f_f;
      boolean f_g;
   }
}
