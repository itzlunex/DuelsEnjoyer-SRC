package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterExtract;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseScroll;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import org.joml.Matrix3x2fStack;

public final class InventorySummary extends com.duelsenjoyer.client.module.Module implements com.duelsenjoyer.client.gui.HudEditorScreen.I_a {
   private static final long f_m = 160000000L;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<InventorySummary.I_b> f_q;
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final Reference2IntOpenHashMap<Item> f_x = new Reference2IntOpenHashMap();
   private final Reference2ObjectOpenHashMap<Item, String> f_y = new Reference2ObjectOpenHashMap();
   private final Reference2ObjectOpenHashMap<Item, ItemStack> f_z = new Reference2ObjectOpenHashMap();
   private final List<InventorySummary.I_a> f_A = new ArrayList<>();
   private final List<InventorySummary.I_a> f_B = new ArrayList<>();
   private int f_C;
   private boolean f_D;
   private long f_E;
   private AbstractContainerMenu f_F;
   private float f_G;
   private float f_H;
   private final int[] f_I = new int[4];
   private float f_J;
   private float f_K;
   private float f_L;
   private float f_M;

   public InventorySummary() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "inventory-summary",
         "Inventory Summary",
         "Shows a compact, movable list of every item inside the open chest or inventory, filtered to the items you choose."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Filter");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Position");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("include-inventory")
            .title("Count your inventory too")
            .description("Adds the items in your own inventory to the list while a chest is open.")
            .defaultValue(false)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("shulker-contents")
            .title("Count shulker contents")
            .description("Adds the items stored inside shulker boxes (and other filled containers) to the totals.")
            .defaultValue(true)
            .build()
      );
      this.f_q = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("item-filter"))
                     .title("Item filter"))
                  .description("Off = every item. Whitelist = only the items in the list. Blacklist = everything except the list."))
               .defaultValue(InventorySummary.I_b.Off))
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder().name("filter-items").description("The items the whitelist / blacklist uses.").visible(() -> this.f_q.get() != InventorySummary.I_b.Off).build()
      );
      this.f_p = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("item-names")
            .description("Shows the item names next to the icons. Off = a narrow list with icons and counts only.")
            .defaultValue(true)
            .build()
      );
      this.f_s = var3.add(new com.duelsenjoyer.client.setting.IntSetting.Builder().name("scale").description("Size of the list in percent.").defaultValue(Integer.valueOf(100)).range(50, 150).sliderRange(60, 140).build());
      this.f_t = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("background-opacity")
            .description("Opacity of the glass panel in percent.")
            .defaultValue(Integer.valueOf(80))
            .range(0, 100)
            .sliderRange(0, 100)
            .build()
      );
      this.f_w = var4.add(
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
      this.f_u = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("position-x")
            .description("Horizontal anchor in percent of the screen (left half: grows right, right half: grows left).")
            .defaultValue(Double.valueOf(80.0))
            .range(0.0, 100.0)
            .sliderRange(0.0, 100.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_v = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("position-y")
            .description("Vertical anchor in percent of the screen (top half: grows down, bottom half: grows up).")
            .defaultValue(Double.valueOf(20.0))
            .range(0.0, 100.0)
            .sliderRange(0.0, 100.0)
            .decimalPlaces(1)
            .build()
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.gui.HudEditorScreen.a(this);
      ScreenEvents.AFTER_INIT.register((AfterInit)(var1x, var2x, var3x, var4x) -> {
         if (this.isActive() && var2x instanceof AbstractContainerScreen var5 && !(var2x instanceof CreativeModeInventoryScreen)) {
            this.f_G = 0.0F;
            this.f_H = 0.0F;
            this.f_F = null;
            ScreenEvents.afterExtract(var2x).register((AfterExtract)(var2xx, var3xx, var4xx, var5x, var6) -> {
               if (this.isActive()) {
                  try {
                     this.a(var5, var3xx, var4xx, var5x);
                  } catch (Throwable var8) {
                     com.duelsenjoyer.client.util.ErrorLogUtil.a("InventorySummary.render", var8);
                  }
               }
            });
            ScreenMouseEvents.allowMouseScroll(var2x).register((AllowMouseScroll)(var1xx, var2xx, var4xx, var6, var8) -> {
               if (this.isActive() && var2xx >= this.f_J && var2xx < this.f_L && var4xx >= this.f_K && var4xx < this.f_M) {
                  this.f_G -= (float)var8 * 3.0F;
                  return false;
               } else {
                  return true;
               }
            });
         }
      });
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> t() {
      return this.f_w;
   }

   @Override
   public void onDeactivate() {
      this.f_A.clear();
      this.f_x.clear();
      this.f_F = null;
      this.f_J = this.f_K = this.f_L = this.f_M = 0.0F;
      this.f_I[0] = this.f_I[1] = this.f_I[2] = this.f_I[3] = 0;
   }

   private boolean a(Item var1) {
      InventorySummary.I_b var2 = this.f_q.get();
      if (var2 == InventorySummary.I_b.Off) {
         return true;
      }

      boolean var3 = this.f_r.get().contains(var1);
      return var2 == InventorySummary.I_b.Whitelist ? var3 : !var3;
   }

   private void a(AbstractContainerMenu var1) {
      this.f_x.clear();
      boolean var2 = false;

      for (Slot var4 : var1.slots) {
         if (a(var4)) {
            var2 = true;
            break;
         }
      }

      this.f_D = !var2;
      boolean var8 = !var2 || this.f_n.get();
      boolean var9 = this.f_o.get();

      for (Slot var6 : var1.slots) {
         boolean var7 = var6.container instanceof Inventory;
         if (var7 ? var8 && var6.getContainerSlot() < 36 : a(var6)) {
            this.a(var6.getItem(), var9);
         }
      }

      this.v();
   }

   private void u() {
      this.f_x.clear();
      this.f_D = true;
      boolean var1 = this.f_o.get();
      if (this.mc.player != null) {
         Inventory var2 = this.mc.player.getInventory();

         for (int var3 = 0; var3 < 36; var3++) {
            this.a(var2.getItem(var3), var1);
         }
      }

      this.v();
   }

   private void a(ItemStack var1, boolean var2) {
      if (!var1.isEmpty()) {
         this.f_x.addTo(var1.getItem(), var1.getCount());
         if (var2) {
            ItemContainerContents var3 = (ItemContainerContents)var1.get(DataComponents.CONTAINER);
            if (var3 != null) {
               for (ItemStack var5 : (Iterable<ItemStack>)var3.nonEmptyItemCopyStream()::iterator) {
                  this.f_x.addTo(var5.getItem(), var5.getCount());
               }
            }
         }
      }
   }

   private void v() {
      this.f_B.addAll(this.f_A);
      this.f_A.clear();
      this.f_C = 0;
      ObjectIterator var1 = this.f_x.reference2IntEntrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         if (this.a((Item)var2.getKey())) {
            InventorySummary.I_a var3 = this.f_B.isEmpty() ? new InventorySummary.I_a() : this.f_B.remove(this.f_B.size() - 1);
            var3.f_a = (Item)var2.getKey();
            var3.f_b = var2.getIntValue();
            var3.f_c = a(var3.f_b);
            var3.f_d = (String)this.f_y.computeIfAbsent(var3.f_a, var0 -> Component.translatable(((Item)var0).getDescriptionId()).getString());
            var3.f_e = (ItemStack)this.f_z.computeIfAbsent(var3.f_a, var0 -> new ItemStack((Item)var0));
            this.f_C = this.f_C + var3.f_b;
            this.f_A.add(var3);
         }
      }

      this.f_A.sort((var0, var1x) -> var0.f_b != var1x.f_b ? Integer.compare(var1x.f_b, var0.f_b) : var0.f_d.compareTo(var1x.f_d));
   }

   private static boolean a(Slot var0) {
      return !(var0.container instanceof Inventory) && !(var0.container instanceof ResultContainer) && !(var0.container instanceof CraftingContainer);
   }

   static String a(int var0) {
      if (var0 < 1000) {
         return Integer.toString(var0);
      } else if (var0 < 10000) {
         return a(String.format(Locale.ROOT, "%.1f", var0 / 1000.0)) + "k";
      } else {
         return var0 < 1000000 ? var0 / 1000 + "k" : a(String.format(Locale.ROOT, "%.1f", var0 / 1000000.0)) + "M";
      }
   }

   private static String a(String var0) {
      return var0.endsWith(".0") ? var0.substring(0, var0.length() - 2) : var0;
   }

   private void a(AbstractContainerScreen<?> var1, GuiGraphicsExtractor var2, int var3, int var4) {
      long var5 = System.nanoTime();
      if (this.f_F != var1.getMenu() || var5 - this.f_E > 160000000L) {
         this.f_F = var1.getMenu();
         this.f_E = var5;
         this.a(var1.getMenu());
      }

      this.a(var2, var3, var4, true);
   }

   @Override
   public void a(GuiGraphicsExtractor var1) {
      this.u();
      this.a(var1, -1, -1, false);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, boolean var4) {
      int var5 = this.f_A.size();
      float var6 = this.f_s.get().intValue() / 100.0F;
      boolean var7 = this.f_p.get();
      float var8 = 13.0F;
      float var9 = 5.0F;
      float var10 = 14.0F;
      float var11 = var7 ? 128.0F : 58.0F;
      float var12 = Math.max(1, var5) * var8;
      int var13 = this.mc.getWindow().getGuiScaledWidth();
      int var14 = this.mc.getWindow().getGuiScaledHeight();
      float var15 = (var14 - 8.0F) / var6;
      float var16 = Math.min(var10 + var9 + var12 + var9 - 2.0F, var15);
      float var17 = var11 * var6;
      float var18 = var16 * var6;
      double var19 = this.f_u.get() / 100.0;
      double var21 = this.f_v.get() / 100.0;
      float var23 = (float)(var19 * var13);
      float var24 = (float)(var21 * var14);
      float var25 = var19 > 0.5 ? var23 - var17 : var23;
      float var26 = var21 > 0.5 ? var24 - var18 : var24;
      var25 = Math.max(2.0F, Math.min(var13 - var17 - 2.0F, var25));
      var26 = Math.max(2.0F, Math.min(var14 - var18 - 2.0F, var26));
      this.f_J = var25;
      this.f_K = var26;
      this.f_L = var25 + var17;
      this.f_M = var26 + var18;
      this.f_I[0] = Math.round(var25);
      this.f_I[1] = Math.round(var26);
      this.f_I[2] = Math.round(var25 + var17);
      this.f_I[3] = Math.round(var26 + var18);
      float var27 = var16 - var10 - var9;
      float var28 = Math.max(0.0F, var12 - var27 + 2.0F);
      this.f_G = Math.max(0.0F, Math.min(var28, this.f_G));
      this.f_H = this.f_H + (this.f_G - this.f_H) * 0.35F;
      if (Math.abs(this.f_H - this.f_G) < 0.05F) {
         this.f_H = this.f_G;
      }

      Matrix3x2fStack var29 = var1.pose();
      var29.pushMatrix();
      var29.translate(var25, var26);
      var29.scale(var6, var6);
      float var30 = this.f_t.get().intValue() / 100.0F;
      int var31 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      float var32 = com.duelsenjoyer.client.theme.ThemeManager.b(6.0F);
      if (var30 > 0.0F) {
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, 0.0F, 0.0F, var11, var16, 5.0F, 0.35F * var30);
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, 0.0F, 0.0F, var11, var16, var32, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.88F * var30)
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, 0.0F, 0.0F, var11, var16, var32, 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var31, -1, 0.3F), 0.2F * var30)
         );
      }

      com.duelsenjoyer.client.util.Render2DUtil.a(var1, var9, 4.5F, var9 + 2.0F, 10.5F, 1.0F, var31);
      String var33 = var7 ? com.duelsenjoyer.client.Lang.a(this.f_D ? "Inventory" : "Container") : "Σ";
      if (var7 && this.f_q.get() != InventorySummary.I_b.Off) {
         var33 = com.duelsenjoyer.client.Lang.a("Filtered");
      }

      com.duelsenjoyer.client.util.Render2DUtil.b(var1, var33, var9 + 5.0F, 4.0F, 1.0F, -723976);
      String var34 = a(this.f_C);
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, var34, var11 - var9 - com.duelsenjoyer.client.util.Render2DUtil.a(var34), 4.0F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var31, -1, 0.35F)
      );
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, var9, var10 - 1.0F, var11 - var9, var10 - 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.07F));
      float var35 = var10 + 1.0F;
      var1.enableScissor(0, (int)Math.floor(var35), (int)Math.ceil(var11), (int)Math.floor(var35 + var27 - 1.0F));
      InventorySummary.I_a var36 = null;
      double var37 = var4 ? (var2 - var25) / var6 : -1.0;
      double var39 = var4 ? (var3 - var26) / var6 : -1.0;
      if (var5 == 0) {
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1, com.duelsenjoyer.client.Lang.a(this.f_q.get() == InventorySummary.I_b.Off ? "Empty" : "No matching items"), var9, var35 + 2.0F, 1.0F, -6514261
         );
      }

      for (int var41 = 0; var41 < var5; var41++) {
         float var42 = var35 + var41 * var8 - this.f_H;
         if (!(var42 + var8 < var35) && !(var42 > var35 + var27)) {
            InventorySummary.I_a var43 = this.f_A.get(var41);
            boolean var44 = var37 >= 0.0 && var37 < var11 && var39 >= Math.max(var42, var35) && var39 < Math.min(var42 + var8, var35 + var27);
            if (var44) {
               var36 = var43;
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, 2.0F, var42, var11 - 2.0F, var42 + var8, 3.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var31, 0.16F));
            }

            var29.pushMatrix();
            var29.translate(var9, var42 + 0.5F);
            var29.scale(0.75F, 0.75F);
            var1.item(var43.f_e, 0, 0);
            var29.popMatrix();
            float var45 = var9 + 15.0F;
            float var46 = com.duelsenjoyer.client.util.Render2DUtil.a(var43.f_c);
            if (var7) {
               String var47 = var43.f_d;
               float var48 = var11 - var9 - var46 - 5.0F - var45;
               if (com.duelsenjoyer.client.util.Render2DUtil.a(var47) > var48) {
                  var47 = this.a(var43, var48);
               }

               com.duelsenjoyer.client.util.Render2DUtil.b(
                  var1, var47, var45, var42 + 2.5F, 1.0F, var44 ? -723976 : com.duelsenjoyer.client.util.Render2DUtil.a(-723976, -6514261, 0.35F)
               );
            }

            com.duelsenjoyer.client.util.Render2DUtil.b(var1, var43.f_c, var11 - var9 - var46, var42 + 2.5F, 1.0F, -723976);
         }
      }

      var1.disableScissor();
      if (var28 > 0.0F) {
         float var51 = var27 - 4.0F;
         float var53 = Math.max(10.0F, var51 * var27 / var12);
         float var55 = var35 + 1.0F + (var51 - var53) * (this.f_H / var28);
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var11 - 2.5F, var55, var11 - 1.0F, var55 + var53, 0.75F, com.duelsenjoyer.client.util.Render2DUtil.a(var31, 0.7F));
      }

      var29.popMatrix();
      if (var36 != null && var4) {
         int var52 = var36.f_b / Math.max(1, var36.f_a.getDefaultMaxStackSize());
         int var54 = var36.f_b % Math.max(1, var36.f_a.getDefaultMaxStackSize());
         String var56 = String.format(Locale.ROOT, "%,d", var36.f_b)
            + (
               var36.f_a.getDefaultMaxStackSize() > 1 && var52 > 0
                  ? "  (" + var52 + " × " + var36.f_a.getDefaultMaxStackSize() + (var54 > 0 ? " + " + var54 : "") + ")"
                  : ""
            );
         var1.setComponentTooltipForNextFrame(this.mc.font, List.of(Component.literal(var36.f_d), Component.literal("§7" + var56)), var2, var3);
      }
   }

   private String a(InventorySummary.I_a var1, float var2) {
      if (var1.f_h == var2 && var1.f_g != null && var1.f_f == var1.f_d) {
         return var1.f_g;
      }

      String var3 = var1.f_d;

      while (var3.length() > 1 && com.duelsenjoyer.client.util.Render2DUtil.a(var3 + "…") > var2) {
         var3 = var3.substring(0, var3.length() - 1);
      }

      var1.f_f = var1.f_d;
      var1.f_h = var2;
      var1.f_g = var3 + "…";
      return var1.f_g;
   }

   @Override
   public boolean a() {
      return this.isActive();
   }

   @Override
   public String b() {
      return "Inventory Summary";
   }

   @Override
   public int[] c() {
      return this.f_I;
   }

   @Override
   public void a(double var1, double var3, int var5, int var6) {
      double var7 = this.f_I[2] - this.f_I[0];
      double var9 = this.f_I[3] - this.f_I[1];
      var1 = Math.max(0.0, Math.min(var5 - var7, var1));
      var3 = Math.max(0.0, Math.min(var6 - var9, var3));
      double var11 = var1 + var7 / 2.0 > var5 / 2.0 ? var1 + var7 : var1;
      double var13 = var3 + var9 / 2.0 > var6 / 2.0 ? var3 + var9 : var3;
      this.f_u.set(Math.max(0.0, Math.min(100.0, var11 * 100.0 / Math.max(1, var5))));
      this.f_v.set(Math.max(0.0, Math.min(100.0, var13 * 100.0 / Math.max(1, var6))));
   }

   @Override
   public void d() {
      this.f_u.reset();
      this.f_v.reset();
   }

   @Override
   public void e() {
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private static final class I_a {
      Item f_a;
      int f_b;
      String f_c;
      String f_d;
      ItemStack f_e;
      String f_f;
      String f_g;
      float f_h = -1.0F;
   }

   public enum I_b {
      Off,
      Whitelist,
      Blacklist;
   }
}
