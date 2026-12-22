package com.duelsenjoyer.client.module.render;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix3x2fStack;

public final class InventoryHud extends com.duelsenjoyer.client.module.Module implements com.duelsenjoyer.client.gui.HudEditorScreen.I_a {
   private static final float f_m = 18.0F;
   private static final float f_n = 5.0F;
   private static final EquipmentSlot[] f_o = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final int[] f_z = new int[4];

   public InventoryHud() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "inventory-hud",
         "Inventory HUD",
         "Shows your inventory on the screen as a clean glass panel with icons and counts. Move it in the HUD editor."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Position");
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-hotbar").description("Adds your hotbar as an extra row below the inventory.").defaultValue(false).build());
      this.f_t = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-armor").description("Adds a row with your armor and offhand.").defaultValue(false).build());
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-title").description("Small header with the number of used slots.").defaultValue(true).build());
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("slot-backgrounds").description("Faint squares behind the slots, so empty slots are visible.").defaultValue(true).build()
      );
      this.f_p = var1.add(new com.duelsenjoyer.client.setting.IntSetting.Builder().name("scale").description("Size of the panel in percent.").defaultValue(Integer.valueOf(100)).range(50, 200).sliderRange(50, 150).build());
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("background-opacity")
            .description("Opacity of the glass panel in percent (0 = items only).")
            .defaultValue(Integer.valueOf(70))
            .range(0, 100)
            .sliderRange(0, 100)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-in-inventories")
            .description("Hides the panel while an inventory or chest is open (you see the real slots there).")
            .defaultValue(true)
            .build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-hud-editor")
            .title("Open HUD Editor")
            .description("Click to open the HUD editor and drag the panel anywhere.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.t().set(false);
                     if (this.mc.player != null) {
                        this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.HudEditorScreen());
                     }
                  });
               }
            })
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("position-x")
            .description("Horizontal anchor in percent of the screen (left half: grows right, right half: grows left).")
            .defaultValue(Double.valueOf(0.6))
            .range(0.0, 100.0)
            .sliderRange(0.0, 100.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("position-y")
            .description("Vertical anchor in percent of the screen (top half: grows down, bottom half: grows up).")
            .defaultValue(Double.valueOf(40.0))
            .range(0.0, 100.0)
            .sliderRange(0.0, 100.0)
            .decimalPlaces(1)
            .build()
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.gui.HudEditorScreen.a(this);
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> t() {
      return this.f_y;
   }

   @Override
   public void onDeactivate() {
      this.f_z[0] = this.f_z[1] = this.f_z[2] = this.f_z[3] = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null && !this.mc.gui.hud.isHidden() && !(this.mc.gui.screen() instanceof com.duelsenjoyer.client.gui.HudEditorScreen)) {
         if (!this.f_v.get() || !(this.mc.gui.screen() instanceof AbstractContainerScreen)) {
            this.a(var1.f_a, this.mc.player);
         }
      }
   }

   @Override
   public boolean a() {
      return this.isActive();
   }

   @Override
   public String b() {
      return "Inventory HUD";
   }

   @Override
   public void a(GuiGraphicsExtractor var1) {
      if (this.mc.player != null) {
         this.a(var1, this.mc.player);
      }
   }

   @Override
   public int[] c() {
      return this.f_z;
   }

   @Override
   public void a(double var1, double var3, int var5, int var6) {
      double var7 = this.f_z[2] - this.f_z[0];
      double var9 = this.f_z[3] - this.f_z[1];
      var1 = Math.max(0.0, Math.min(var5 - var7, var1));
      var3 = Math.max(0.0, Math.min(var6 - var9, var3));
      double var11 = var1 + var7 / 2.0 > var5 / 2.0 ? var1 + var7 : var1;
      double var13 = var3 + var9 / 2.0 > var6 / 2.0 ? var3 + var9 : var3;
      this.f_w.set(Math.max(0.0, Math.min(100.0, var11 * 100.0 / Math.max(1, var5))));
      this.f_x.set(Math.max(0.0, Math.min(100.0, var13 * 100.0 / Math.max(1, var6))));
   }

   @Override
   public void d() {
      this.f_w.reset();
      this.f_x.reset();
   }

   @Override
   public void e() {
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private void a(GuiGraphicsExtractor var1, LocalPlayer var2) {
      Inventory var3 = var2.getInventory();
      boolean var4 = this.f_r.get();
      boolean var5 = this.f_s.get();
      boolean var6 = this.f_t.get();
      float var7 = this.f_p.get().intValue() / 100.0F;
      float var8 = var4 ? 12.0F : 0.0F;
      float var9 = 172.0F;
      float var10 = 5.0F + var8 + 54.0F + (var5 ? 22.0F : 0.0F) + (var6 ? 22.0F : 0.0F) + 5.0F;
      int var11 = this.mc.getWindow().getGuiScaledWidth();
      int var12 = this.mc.getWindow().getGuiScaledHeight();
      float var13 = var9 * var7;
      float var14 = var10 * var7;
      double var15 = this.f_w.get() / 100.0;
      double var17 = this.f_x.get() / 100.0;
      float var19 = (float)(var15 * var11);
      float var20 = (float)(var17 * var12);
      float var21 = var15 > 0.5 ? var19 - var13 : var19;
      float var22 = var17 > 0.5 ? var20 - var14 : var20;
      var21 = Math.max(2.0F, Math.min(var11 - var13 - 2.0F, var21));
      var22 = Math.max(2.0F, Math.min(var12 - var14 - 2.0F, var22));
      this.f_z[0] = Math.round(var21);
      this.f_z[1] = Math.round(var22);
      this.f_z[2] = Math.round(var21 + var13);
      this.f_z[3] = Math.round(var22 + var14);
      Matrix3x2fStack var23 = var1.pose();
      var23.pushMatrix();
      var23.translate(var21, var22);
      var23.scale(var7, var7);
      float var24 = this.f_q.get().intValue() / 100.0F;
      int var25 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      float var26 = com.duelsenjoyer.client.theme.ThemeManager.b(6.0F);
      if (var24 > 0.0F) {
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, 0.0F, 0.0F, var9, var10, 5.0F, 0.3F * var24);
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, 0.0F, 0.0F, var9, var10, var26, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.82F * var24)
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, 0.0F, 0.0F, var9, var10, var26, 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var25, -1, 0.3F), 0.16F * var24)
         );
      }

      float var27 = 5.0F;
      if (var4) {
         int var28 = 0;

         for (int var29 = 9; var29 < 36; var29++) {
            if (!var3.getItem(var29).isEmpty()) {
               var28++;
            }
         }

         com.duelsenjoyer.client.util.Render2DUtil.a(var1, 6.0F, var27 + 1.5F, 8.0F, var27 + 7.5F, 1.0F, var25);
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, com.duelsenjoyer.client.Lang.a("Inventory"), 11.0F, var27 + 1.0F, 1.0F, -723976);
         String var38 = var28 + "/27";
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1, var38, var9 - 5.0F - com.duelsenjoyer.client.util.Render2DUtil.a(var38), var27 + 1.0F, 1.0F, var28 >= 27 ? -42390 : -6514261
         );
         var27 += var8;
      }

      for (int var35 = 0; var35 < 3; var35++) {
         for (int var39 = 0; var39 < 9; var39++) {
            this.a(var1, var3.getItem(9 + var35 * 9 + var39), 5.0F + var39 * 18.0F, var27 + var35 * 18.0F, false);
         }
      }

      var27 += 54.0F;
      if (var5) {
         var27 += 4.0F;
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, 7.0F, var27 - 2.5F, var9 - 5.0F - 2.0F, var27 - 2.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.07F));
         int var36 = var3.getSelectedSlot();

         for (int var40 = 0; var40 < 9; var40++) {
            this.a(var1, var3.getItem(var40), 5.0F + var40 * 18.0F, var27, var40 == var36);
         }

         var27 += 18.0F;
      }

      if (var6) {
         var27 += 4.0F;
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, 7.0F, var27 - 2.5F, var9 - 5.0F - 2.0F, var27 - 2.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.07F));

         for (int var37 = 0; var37 < f_o.length; var37++) {
            this.a(var1, var2.getItemBySlot(f_o[var37]), 5.0F + var37 * 18.0F, var27, false);
         }

         this.a(var1, var2.getOffhandItem(), 149.0F, var27, false);
      }

      var23.popMatrix();
   }

   private void a(GuiGraphicsExtractor var1, ItemStack var2, float var3, float var4, boolean var5) {
      if (this.f_u.get()) {
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var3 + 0.5F, var4 + 0.5F, var3 + 18.0F - 0.5F, var4 + 18.0F - 0.5F, 2.5F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.075F)
         );
      }

      if (var5) {
         int var6 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var3 + 0.5F, var4 + 0.5F, var3 + 18.0F - 0.5F, var4 + 18.0F - 0.5F, 2.5F, com.duelsenjoyer.client.util.Render2DUtil.a(var6, 0.16F)
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var3 + 0.5F, var4 + 0.5F, var3 + 18.0F - 0.5F, var4 + 18.0F - 0.5F, 2.5F, 0.75F, com.duelsenjoyer.client.util.Render2DUtil.a(var6, 0.85F)
         );
      }

      if (!var2.isEmpty()) {
         int var8 = Math.round(var3 + 1.0F);
         int var7 = Math.round(var4 + 1.0F);
         var1.item(var2, var8, var7);
         var1.itemDecorations(this.mc.font, var2, var8, var7);
      }
   }
}
