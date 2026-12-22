package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.setting.StringListSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.duelsenjoyer.client.mixin.HandledScreenFocusAccessor;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterExtract;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseClick;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.ShapedCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import org.joml.Matrix3x2fStack;

public final class FastCraft extends com.duelsenjoyer.client.module.Module {
   private static FastCraft f_m;
   private static final int f_n = 8;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_p;
   private final com.duelsenjoyer.client.setting.Setting<FastCraft.I_c> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.RangeSetting f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final List<FastCraft.I_b> f_w = new ArrayList<>();
   private boolean f_x;
   private FastCraft.I_b f_y;
   private AbstractContainerMenu f_z;
   private final List<RecipeDisplayEntry> f_A = new ArrayList<>();
   private int f_B;
   private int f_C;
   private boolean f_D;
   private long f_E;
   private int f_F = -1;
   private FastCraft.I_b f_G;
   private String f_H;
   private int f_I;
   private int f_J;
   private float[] f_K = new float[0];
   private int f_L;
   private static final int f_M = 14;
   private int f_N;

   public FastCraft() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "fast-craft",
         "Fast Craft",
         "Preset crafts in an editor and run them with a key or a button next to the crafting table: crafts one, a stack or everything as fast as possible."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Speed");
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-editor")
            .title("Open Fast Craft Editor")
            .description("Click to open the editor: pick recipes from your recipe book, choose the amount and a key for each preset.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.t().set(false);
                     if (this.mc.player != null) {
                        this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.FastCraftEditorPanel(this.mc.gui.screen(), this));
                     } else {
                        this.warning("Join a world first (the recipes come from your recipe book).");
                     }
                  });
               }
            })
            .build()
      );
      this.f_p = var1.add(
         new StringListSetting.Builder()
            .name("presets")
            .description("Your saved crafts (edited in the Fast Craft editor).")
            .defaultValue("minecraft:oak_planks;All;-1;k-1", "minecraft:stick;All;-1;k-1")
            .onChanged(var1x -> this.u())
            .visible(() -> false)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("screen-buttons")
            .description("Shows a button for every preset above the crafting table and the inventory.")
            .defaultValue(true)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("keys-without-screen")
            .title("Keys work without a screen")
            .description("Preset keys also work while no screen is open: crafts 2x2 recipes in your inventory grid without opening the inventory.")
            .defaultValue(true)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("notify").description("Chat message with the number of crafted items when a craft is done.").defaultValue(true).build()
      );
      this.f_q = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("speed"))
                  .description("Instant = as fast as possible (several crafts per tick). Delay = waits a random time from the span between crafts."))
               .defaultValue(FastCraft.I_c.Instant))
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("crafts-per-tick")
            .description("How many crafts are sent per tick in Instant mode. Each craft moves up to a full grid (one stack per ingredient).")
            .defaultValue(Integer.valueOf(2))
            .range(1, 8)
            .sliderRange(1, 8)
            .visible(() -> this.f_q.get() == FastCraft.I_c.Instant)
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Wait between two crafts (random inside the span).")
            .defaultValue(60.0, 120.0)
            .range(0.0, 2000.0)
            .sliderRange(0.0, 600.0)
            .unit("ms")
            .visible(() -> this.f_q.get() == FastCraft.I_c.Delay)
            .build()
      );
      this.chatFeedback = false;
      this.u();
      ScreenEvents.AFTER_INIT.register((AfterInit)(var1x, var2x, var3, var4) -> {
         if (this.isActive() && (var2x instanceof InventoryScreen || var2x instanceof CraftingScreen)) {
            AbstractContainerScreen var5 = (AbstractContainerScreen)var2x;
            ScreenEvents.afterExtract(var2x).register((AfterExtract)(var2xx, var3x, var4x, var5x, var6) -> {
               if (this.isActive() && this.f_t.get()) {
                  try {
                     this.a(var5, var3x, var4x, var5x);
                  } catch (Throwable var8) {
                     ErrorLogUtil.a("FastCraft.render", var8);
                  }
               }
            });
            ScreenMouseEvents.allowMouseClick(var2x).register((AllowMouseClick)(var1xx, var2xx) -> {
               if (this.isActive() && this.f_t.get() && var2xx.button() == 1) {
                  int var3x = this.a(var2xx.x(), var2xx.y());
                  if (var3x < 0) {
                     return true;
                  }

                  if (var3x == this.f_w.size()) {
                     this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.FastCraftEditorPanel(var1xx, this));
                  } else {
                     this.a(this.f_w.get(var3x), false);
                  }

                  return false;
               } else {
                  return true;
               }
            });
         }
      });
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> t() {
      return this.f_o;
   }

   public static FastCraft a() {
      return f_m;
   }

   private void u() {
      if (!this.f_x) {
         this.f_w.clear();

         for (String var2 : this.f_p.get()) {
            FastCraft.I_b var3 = FastCraft.I_b.a(var2);
            if (var3 != null && this.f_w.size() < 8) {
               this.f_w.add(var3);
            }
         }
      }
   }

   public List<FastCraft.I_b> b() {
      return this.f_w;
   }

   public boolean c() {
      return this.f_w.size() < 8;
   }

   public void d() {
      ArrayList var1 = new ArrayList();

      for (FastCraft.I_b var3 : this.f_w) {
         if (var3.f_a != Items.AIR) {
            var1.add(var3.b());
         }
      }

      this.f_x = true;

      try {
         this.f_p.set(var1);
      } finally {
         this.f_x = false;
      }

      com.duelsenjoyer.client.ConfigManager.b();
   }

   public static boolean a(RecipeDisplay var0, int var1, int var2) {
      if (!(var0 instanceof ShapedCraftingRecipeDisplay var3)) {
         return var0 instanceof ShapelessCraftingRecipeDisplay var4 ? var4.ingredients().size() <= var1 * var2 : false;
      } else {
         return var3.width() <= var1 && var3.height() <= var2;
      }
   }

   public static boolean a(RecipeDisplay var0) {
      return var0 instanceof ShapedCraftingRecipeDisplay || var0 instanceof ShapelessCraftingRecipeDisplay;
   }

   public static List<RecipeDisplayEntry> a(LocalPlayer var0, Item var1, List<RecipeDisplayEntry> var2) {
      var2.clear();
      if (var0 != null && var0.level() != null) {
         ContextMap var3 = SlotDisplayContext.fromLevel(var0.level());

         for (RecipeCollection var5 : var0.getRecipeBook().getCollections()) {
            for (RecipeDisplayEntry var7 : var5.getRecipes()) {
               if (a(var7.display()) && var7.display().result().resolveForFirstStack(var3).getItem() == var1) {
                  var2.add(var7);
               }
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public static ItemStack a(LocalPlayer var0, RecipeDisplayEntry var1) {
      return var1.display().result().resolveForFirstStack(SlotDisplayContext.fromLevel(var0.level()));
   }

   public boolean e() {
      return this.f_y != null;
   }

   public void a(FastCraft.I_b var1, boolean var2) {
      LocalPlayer var3 = this.mc.player;
      if (var3 != null && this.mc.gameMode != null && var1.f_a != Items.AIR) {
         if (this.f_y != null) {
            this.a(com.duelsenjoyer.client.Lang.a("stopped"));
         } else {
            AbstractContainerMenu var4 = var3.containerMenu;
            boolean var5 = this.mc.gui.screen() == null;
            if (!var5 || var2 && var4 == var3.inventoryMenu) {
               if (var4 instanceof AbstractCraftingMenu) {
                  a(var3, var1.f_a, this.f_A);
                  if (var1.f_c >= 0 && var1.f_c < this.f_A.size()) {
                     RecipeDisplayEntry var6 = this.f_A.get(var1.f_c);
                     this.f_A.clear();
                     this.f_A.add(var6);
                  }

                  if (this.f_A.isEmpty()) {
                     this.warning(
                        com.duelsenjoyer.client.Lang.a("No recipe for %s in your recipe book (only unlocked recipes can be crafted)."),
                        Component.translatable(var1.f_a.getDescriptionId()).getString()
                     );
                  } else {
                     this.f_y = var1;
                     this.f_z = var4;
                     this.f_D = var5;
                     this.f_B = 0;
                     this.f_C = this.a(var1.f_a);
                     this.f_H = null;
                     this.f_E = 0L;
                     this.f_F = -1;
                     this.f_I = this.f_C;
                     this.f_J = 0;
                     this.v();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      this.f_y = null;
      this.f_z = null;
      this.f_A.clear();
      this.f_F = -1;
      this.f_L = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.f_N = Math.max(0, this.f_N - 1);
      if (this.f_y != null) {
         this.v();
      }

      if (this.f_F > 0 && --this.f_F == 0) {
         this.w();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      if (var1.f_d == 1 && this.mc.player != null) {
         boolean var2 = this.mc.gui.screen() == null || this.mc.gui.screen() instanceof InventoryScreen || this.mc.gui.screen() instanceof CraftingScreen;
         if (var2 && (this.mc.gui.screen() != null || this.f_u.get()) && !com.duelsenjoyer.client.module.movement.MovementKeyHelper.a(this.mc.gui.screen())) {
            for (FastCraft.I_b var4 : this.f_w) {
               if (var4.f_e >= 0 && var4.f_d == var1.f_a && var4.f_e == var1.f_b) {
                  this.a(var4, true);
                  if (this.mc.gui.screen() != null) {
                     var1.cancel();
                  }

                  return;
               }
            }
         }
      }
   }

   private void v() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.mc.gameMode != null) {
         AbstractContainerMenu var2 = var1.containerMenu;
         if (var2 == this.f_z && var2 instanceof AbstractCraftingMenu var3) {
            if (this.f_D && this.mc.gui.screen() != null) {
               this.a(com.duelsenjoyer.client.Lang.a("stopped"));
            } else if (!var2.getCarried().isEmpty()) {
               this.a(com.duelsenjoyer.client.Lang.a("item on the cursor"));
            } else {
               int var4 = this.a(this.f_y.f_a);
               if (var4 != this.f_I) {
                  this.f_I = var4;
                  this.f_J = 0;
               } else if (this.f_B > 0 && ++this.f_J > 40 + (int)(this.f_s.getMax() / 50.0)) {
                  this.a(com.duelsenjoyer.client.Lang.a("no response from the server"));
                  return;
               }

               long var5 = System.nanoTime();
               if (var5 >= this.f_E) {
                  int var7 = this.f_q.get() == FastCraft.I_c.Instant ? this.f_r.get() : 1;

                  for (int var8 = 0; var8 < var7 && this.f_N < 14; var8++) {
                     RecipeDisplayEntry var9 = this.a(var1, var3);
                     if (var9 == null) {
                        this.a(this.f_B == 0 ? com.duelsenjoyer.client.Lang.a("missing ingredients") : null);
                        return;
                     }

                     ItemStack var10 = a(var1, var9);
                     if (!this.a(var1, var10)) {
                        this.a(com.duelsenjoyer.client.Lang.a("inventory full"));
                        return;
                     }

                     if (!InventoryUtil.f_b.c()) {
                        break;
                     }

                     this.f_N++;
                     this.mc.gameMode.handlePlaceRecipe(var2.containerId, var9.id(), this.f_y.f_b != FastCraft.I_a.One);
                     this.mc.gameMode.handleContainerInput(var2.containerId, var3.getResultSlot().index, 0, ContainerInput.QUICK_MOVE, var1);
                     this.f_B++;
                     if (this.f_y.f_b != FastCraft.I_a.All) {
                        this.a((String)null);
                        return;
                     }
                  }

                  if (this.f_q.get() == FastCraft.I_c.Delay) {
                     this.f_E = var5 + (long)(this.f_s.randomDouble() * 1000000.0);
                  }

                  return;
               }
            }
         } else {
            this.a(com.duelsenjoyer.client.Lang.a("screen closed"));
         }
      } else {
         this.f_y = null;
      }
   }

   private RecipeDisplayEntry a(LocalPlayer var1, AbstractCraftingMenu var2) {
      StackedItemContents var3 = new StackedItemContents();
      var1.getInventory().fillStackedContents(var3);
      var2.fillCraftSlotsStackedContents(var3);

      for (RecipeDisplayEntry var5 : this.f_A) {
         if (a(var5.display(), var2.getGridWidth(), var2.getGridHeight()) && var5.canCraft(var3)) {
            return var5;
         }
      }

      return null;
   }

   private boolean a(LocalPlayer var1, ItemStack var2) {
      if (var2.isEmpty()) {
         return false;
      }

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4.isEmpty()) {
            return true;
         }

         if (ItemStack.isSameItemSameComponents(var4, var2) && var4.getCount() + var2.getCount() <= var4.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   private int a(Item var1) {
      LocalPlayer var2 = this.mc.player;
      int var3 = 0;
      if (var2 != null) {
         for (int var4 = 0; var4 < 36; var4++) {
            ItemStack var5 = var2.getInventory().getItem(var4);
            if (var5.is(var1)) {
               var3 += var5.getCount();
            }
         }

         ItemStack var6 = var2.getOffhandItem();
         if (var6.is(var1)) {
            var3 += var6.getCount();
         }
      }

      return var3;
   }

   private void a(String var1) {
      FastCraft.I_b var2 = this.f_y;
      LocalPlayer var3 = this.mc.player;
      if (this.f_D && var3 != null && this.mc.gameMode != null && var3.containerMenu == var3.inventoryMenu && this.f_z instanceof AbstractCraftingMenu var4) {
         for (Slot var6 : var4.getInputGridSlots()) {
            if (var6.hasItem()) {
               this.mc.gameMode.handleContainerInput(var3.containerMenu.containerId, var6.index, 0, ContainerInput.QUICK_MOVE, var3);
            }
         }
      }

      this.f_y = null;
      this.f_z = null;
      this.f_A.clear();
      this.f_H = var1;
      this.f_G = var2;
      this.f_F = var2 == null ? -1 : 12;
   }

   private void w() {
      FastCraft.I_b var1 = this.f_G;
      if (var1 != null && this.mc.player != null) {
         int var2 = this.a(var1.f_a) - this.f_C;
         String var3 = Component.translatable(var1.f_a.getDescriptionId()).getString();
         if (var2 > 0) {
            if (this.f_v.get()) {
               this.info(com.duelsenjoyer.client.Lang.a("Crafted %d × %s") + (this.f_H != null ? " (" + this.f_H + ")" : ""), var2, var3);
            }
         } else if (this.f_H != null) {
            this.warning(com.duelsenjoyer.client.Lang.a("Could not craft %s: %s"), var3, this.f_H);
         }

         this.f_G = null;
      }
   }

   private void a(AbstractContainerScreen<?> var1, GuiGraphicsExtractor var2, int var3, int var4) {
      int var5 = this.f_w.size() + 1;
      if (this.f_K.length < var5 * 4) {
         this.f_K = new float[var5 * 4];
      }

      int var6 = ((HandledScreenFocusAccessor)var1).duelsenjoyer$getX();
      int var7 = ((HandledScreenFocusAccessor)var1).duelsenjoyer$getY();
      float var8 = 18.0F;
      float var9 = 2.0F;
      float var10 = var7 - var8 - 4.0F;
      if (var10 < 2.0F) {
         this.f_L = 0;
      } else {
         int var11 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         float var12 = var6;
         Render2DUtil.a(
            var2,
            var12 - 2.0F,
            var10 - 2.0F,
            var12 + var5 * (var8 + var9) + 0.0F,
            var10 + var8 + 2.0F,
            com.duelsenjoyer.client.theme.ThemeManager.b(5.0F),
            Render2DUtil.a(Render2DUtil.b(), 0.85F)
         );
         Render2DUtil.a(
            var2,
            var12 - 2.0F,
            var10 - 2.0F,
            var12 + var5 * (var8 + var9) + 0.0F,
            var10 + var8 + 2.0F,
            com.duelsenjoyer.client.theme.ThemeManager.b(5.0F),
            0.5F,
            Render2DUtil.a(var11, 0.3F)
         );
         int var13 = -1;

         for (int var14 = 0; var14 < var5; var14++) {
            float var15 = var12 + var14 * (var8 + var9);
            float var16 = var15 + var8;
            this.f_K[var14 * 4] = var15;
            this.f_K[var14 * 4 + 1] = var10;
            this.f_K[var14 * 4 + 2] = var16;
            this.f_K[var14 * 4 + 3] = var10 + var8;
            boolean var17 = var3 >= var15 && var3 < var16 && var4 >= var10 && var4 < var10 + var8;
            boolean var18 = var14 < this.f_w.size() && this.f_y == this.f_w.get(var14);
            Render2DUtil.a(var2, var15, var10, var16, var10 + var8, 3.0F, var18 ? Render2DUtil.a(var11, 0.55F) : Render2DUtil.a(var17 ? var11 : -1, var17 ? 0.28F : 0.06F));
            if (var14 < this.f_w.size()) {
               FastCraft.I_b var19 = this.f_w.get(var14);
               var2.item(var19.a(), Math.round(var15 + 1.0F), Math.round(var10 + 1.0F));
               String var20 = var19.f_b == FastCraft.I_a.One ? "1" : (var19.f_b == FastCraft.I_a.Stack ? "S" : "∞");
               Matrix3x2fStack var21 = var2.pose();
               var21.pushMatrix();
               var21.translate(0.0F, 0.0F);
               Render2DUtil.b(var2, var20, var16 - Render2DUtil.a(var20) * 0.6F - 1.0F, var10 + var8 - 5.5F, 0.6F, -1);
               var21.popMatrix();
            } else {
               Render2DUtil.c(var2, "+", (var15 + var16) / 2.0F, var10 + var8 / 2.0F - 3.5F, 1.0F, var17 ? -1 : -6514261);
            }

            if (var17) {
               var13 = var14;
            }
         }

         this.f_L = var5;
         if (var13 >= 0) {
            MutableComponent var22;
            if (var13 < this.f_w.size()) {
               FastCraft.I_b var23 = this.f_w.get(var13);
               var22 = Component.literal(
                  com.duelsenjoyer.client.Lang.a("Craft")
                     + " "
                     + Component.translatable(var23.f_a.getDescriptionId()).getString()
                     + " · "
                     + com.duelsenjoyer.client.Lang.a(var23.f_b.name())
                     + (var23.f_e >= 0 ? "  [" + var23.c() + "]" : "")
               );
            } else {
               var22 = Component.literal(com.duelsenjoyer.client.Lang.a("Open Fast Craft Editor"));
            }

            var2.setTooltipForNextFrame(this.mc.font, var22, var3, var4);
         }
      }
   }

   private int a(double var1, double var3) {
      for (int var5 = 0; var5 < this.f_L; var5++) {
         if (var1 >= this.f_K[var5 * 4] && var1 < this.f_K[var5 * 4 + 2] && var3 >= this.f_K[var5 * 4 + 1] && var3 < this.f_K[var5 * 4 + 3]) {
            return var5;
         }
      }

      return -1;
   }

   public enum I_a {
      One,
      Stack,
      All;
   }

   public static final class I_b {
      public Item f_a = Items.AIR;
      public FastCraft.I_a f_b = FastCraft.I_a.All;
      public int f_c = -1;
      public boolean f_d = true;
      public int f_e = -1;
      private ItemStack f_f;

      public ItemStack a() {
         if (this.f_f == null || this.f_f.getItem() != this.f_a) {
            this.f_f = new ItemStack(this.f_a);
         }

         return this.f_f;
      }

      String b() {
         return BuiltInRegistries.ITEM.getKey(this.f_a)
            + ";"
            + this.f_b.name()
            + ";"
            + this.f_c
            + ";"
            + (this.f_d ? "k" : "m")
            + (this.f_e < 0 ? this.f_e : com.duelsenjoyer.client.util.EntityUtil.a(this.f_d, this.f_e));
      }

      static FastCraft.I_b a(String var0) {
         String[] var1 = var0.split(";");
         if (var1.length < 1) {
            return null;
         }

         Identifier var2 = Identifier.tryParse(var1[0].trim());
         if (var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
            FastCraft.I_b var3 = new FastCraft.I_b();
            var3.f_a = (Item)BuiltInRegistries.ITEM.getValue(var2);

            try {
               if (var1.length > 1) {
                  var3.f_b = FastCraft.I_a.valueOf(var1[1].trim());
               }

               if (var1.length > 2) {
                  var3.f_c = Integer.parseInt(var1[2].trim());
               }

               if (var1.length > 3 && var1[3].length() >= 2) {
                  var3.f_d = var1[3].charAt(0) != 'm';
                  var3.f_e = Integer.parseInt(var1[3].substring(1));
                  if (var3.f_e >= 0) {
                     var3.f_e = com.duelsenjoyer.client.util.EntityUtil.b(var3.f_d, var3.f_e);
                  }
               }
            } catch (RuntimeException var5) {
            }

            return var3;
         } else {
            return null;
         }
      }

      public String c() {
         if (this.f_e < 0) {
            return com.duelsenjoyer.client.Lang.a("None");
         }

         Keybind var1 = Keybind.a();
         var1.a(this.f_d, this.f_e, 0);
         return var1.toString();
      }
   }

   public enum I_c {
      Instant,
      Delay;
   }
}
