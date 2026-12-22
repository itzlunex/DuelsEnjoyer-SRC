package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.setting.StringListSetting;
import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.duelsenjoyer.client.mixin.HandledScreenFocusAccessor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterExtract;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix3x2fStack;

public final class InventoryPreset extends com.duelsenjoyer.client.module.Module {
   public static final int f_m = 16;
   private static InventoryPreset f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Keybind> f_s;
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_t;
   private final com.duelsenjoyer.client.setting.Setting<String> f_u;
   private final List<InventoryPreset.I_a> f_v = new ArrayList<>();
   private InventoryPreset.I_a f_w;
   private boolean f_x;
   private int f_y = -1;
   private int f_z = -1;
   private int f_A;

   public InventoryPreset() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "inventory-preset",
         "Inventory Preset",
         "Save named inventory layouts and show a ghost overlay of where every item should go."
      );
      f_n = this;
      SettingGroup var1 = this.settings.getDefaultGroup();
      SettingGroup var2 = this.settings.createGroup("Auto-sort");
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-editor")
            .title("Open Preset Editor")
            .description("Click to open the editor and build or load your named presets.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.t().set(false);
                     com.duelsenjoyer.client.gui.InventoryPresetEditorPanel.l();
                  });
               }
            })
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ghost-overlay")
            .title("Ghost overlay")
            .description("Shows the target item of the loaded preset inside every inventory slot.")
            .defaultValue(true)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("mark-slots")
            .title("Mark right / wrong")
            .description("Green tick on slots that already match, faint red ghost where an item is missing or misplaced.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("auto-sort")
            .title("Enable auto-sort")
            .description("Optional: while the key is held in your inventory, move main-inventory items into their preset slots.")
            .defaultValue(false)
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("auto-sort-key")
            .title("Auto-sort key")
            .description("Hold this inside your inventory to sort the main inventory (hotbar + the 27 slots) into the loaded preset.")
            .defaultValue(Keybind.a())
            .visible(() -> this.f_r.get())
            .build()
      );
      this.f_t = var1.add(new StringListSetting.Builder().name("presets").description("Your saved layouts (edited in the Inventory Preset editor).").onChanged(var1x -> this.u()).visible(() -> false).build());
      this.f_u = var1.add(new StringSetting.Builder().name("active-preset").description("Name of the loaded preset.").onChanged(var1x -> this.v()).visible(() -> false).build());
      this.chatFeedback = false;
      this.u();
      ScreenEvents.AFTER_INIT.register((AfterInit)(var1x, var2x, var3, var4) -> {
         if (this.isActive() && var2x instanceof AbstractContainerScreen var5 && !(var2x instanceof CreativeModeInventoryScreen)) {
            ScreenEvents.afterExtract(var2x).register((AfterExtract)(var2xx, var3x, var4x, var5x, var6) -> {
               if (this.isActive() && this.f_p.get() && this.f_w != null) {
                  try {
                     this.a(var5, var3x);
                  } catch (Throwable var8) {
                     ErrorLogUtil.a("InventoryPreset.ghost", var8);
                  }
               }
            });
         }
      });
   }

   public static InventoryPreset a() {
      return f_n;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> t() {
      return this.f_o;
   }

   public static String a(String var0) {
      String var1 = var0 == null ? "" : var0.replaceAll("[^A-Za-z0-9 _-]", "").trim();
      if (var1.isEmpty()) {
         var1 = "Preset";
      }

      return var1.length() > 24 ? var1.substring(0, 24) : var1;
   }

   private void u() {
      if (!this.f_x) {
         this.f_v.clear();

         for (String var2 : this.f_t.get()) {
            InventoryPreset.I_a var3 = InventoryPreset.I_a.a(var2);
            if (var3 != null && this.f_v.size() < 16) {
               this.f_v.add(var3);
            }
         }

         this.v();
      }
   }

   private void v() {
      this.f_w = null;
      String var1 = this.f_u.get();
      if (var1 != null && !var1.isEmpty()) {
         for (InventoryPreset.I_a var3 : this.f_v) {
            if (var3.f_a.equalsIgnoreCase(var1)) {
               this.f_w = var3;
               return;
            }
         }
      }
   }

   public List<InventoryPreset.I_a> b() {
      return this.f_v;
   }

   public InventoryPreset.I_a c() {
      return this.f_w;
   }

   public boolean d() {
      return this.f_v.size() < 16;
   }

   public void a(InventoryPreset.I_a var1) {
      this.f_w = var1;
      this.f_x = true;

      try {
         this.f_u.set(var1 == null ? "" : var1.f_a);
      } finally {
         this.f_x = false;
      }

      this.f_y = this.f_z = -1;
      this.f_A = 0;
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void b(InventoryPreset.I_a var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null) {
         var1.f_b.clear();
         Inventory var3 = var2.getInventory();

         for (int var4 = 0; var4 <= 40; var4++) {
            ItemStack var5 = var3.getItem(var4);
            if (!var5.isEmpty()) {
               var1.f_b.put(var4, var5.getItem());
            }
         }

         this.e();
      }
   }

   public void e() {
      ArrayList var1 = new ArrayList();

      for (InventoryPreset.I_a var3 : this.f_v) {
         var1.add(var3.a());
      }

      this.f_x = true;

      try {
         this.f_t.set(var1);
         this.f_u.set(this.f_w == null ? "" : this.f_w.f_a);
      } finally {
         this.f_x = false;
      }

      com.duelsenjoyer.client.ConfigManager.b();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      if (this.f_r.get() && this.f_w != null && this.f_s.get().g()) {
         LocalPlayer var2 = this.mc.player;
         if (var2 != null && this.mc.gui.screen() instanceof InventoryScreen) {
            try {
               this.a(var2.getInventory());
            } catch (Throwable var4) {
               ErrorLogUtil.a("InventoryPreset.sort", var4);
            }
         } else {
            this.f_y = this.f_z = -1;
            this.f_A = 0;
         }
      } else {
         this.f_y = this.f_z = -1;
         this.f_A = 0;
      }
   }

   private void a(Inventory var1) {
      if (InventoryUtil.i() && this.f_A++ % 3 == 0 && InventoryUtil.f_b.a() >= 3 && this.b(var1)) {
         if (InventoryUtil.b(this.f_y) >= 0 && InventoryUtil.b(this.f_z) >= 0 && InventoryUtil.a(this.f_y, 0, ContainerInput.PICKUP)) {
            InventoryUtil.a(this.f_z, 0, ContainerInput.PICKUP);
            InventoryUtil.a(this.f_y, 0, ContainerInput.PICKUP);
         }
      }
   }

   private static boolean a(ItemStack var0) {
      return var0.has(DataComponents.BUNDLE_CONTENTS);
   }

   private boolean b(Inventory var1) {
      for (Entry var3 : this.f_w.f_b.entrySet()) {
         int var4 = (Integer)var3.getKey();
         if (var4 >= 0 && var4 <= 35 && !ItemLock.a(var4, var1.getItem(var4))) {
            Item var5 = (Item)var3.getValue();
            if (var1.getItem(var4).getItem() != var5) {
               int var6 = this.a(var1, var5, var4);
               if ((var6 < 0 || !a(var1.getItem(var4)) && !a(var1.getItem(var6))) && var6 >= 0) {
                  this.f_y = var4;
                  this.f_z = var6;
                  return true;
               }
            }
         }
      }

      return false;
   }

   private int a(Inventory var1, Item var2, int var3) {
      for (int var4 = 0; var4 <= 35; var4++) {
         if (var4 != var3 && var1.getItem(var4).getItem() == var2 && !ItemLock.a(var4, var1.getItem(var4))) {
            Item var5 = this.f_w.f_b.get(var4);
            if (var5 != var2) {
               return var4;
            }
         }
      }

      return -1;
   }

   private void a(AbstractContainerScreen<?> var1, GuiGraphicsExtractor var2) {
      int var3 = ((HandledScreenFocusAccessor)var1).duelsenjoyer$getX();
      int var4 = ((HandledScreenFocusAccessor)var1).duelsenjoyer$getY();
      int var5 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      boolean var6 = this.f_q.get();
      Matrix3x2fStack var7 = var2.pose();

      for (Slot var9 : var1.getMenu().slots) {
         if (var9.container instanceof Inventory) {
            Item var10 = this.f_w.f_b.get(var9.getContainerSlot());
            if (var10 != null) {
               float var11 = var3 + var9.x;
               float var12 = var4 + var9.y;
               boolean var13 = var9.getItem().getItem() == var10;
               if (var13) {
                  if (var6) {
                     Render2DUtil.a(var2, var11 - 0.5F, var12 - 0.5F, var11 + 16.5F, var12 + 16.5F, 3.0F, Render2DUtil.a(var5, 0.12F));
                     Render2DUtil.a(var2, var11 - 0.5F, var12 - 0.5F, var11 + 16.5F, var12 + 16.5F, 3.0F, 0.8F, Render2DUtil.a(var5, 0.75F));
                  }
               } else {
                  if (var9.getItem().isEmpty()) {
                     var7.pushMatrix();
                     var7.translate(var11, var12);
                     var2.item(new ItemStack(var10), 0, 0);
                     Render2DUtil.a(var2, 0.0F, 0.0F, 16.0F, 16.0F, 3.0F, 1712328728);
                     var7.popMatrix();
                  }

                  if (var6) {
                     int var14 = -1747606;
                     Render2DUtil.a(var2, var11 - 0.5F, var12 - 0.5F, var11 + 16.5F, var12 + 16.5F, 3.0F, 0.8F, Render2DUtil.a(var14, 0.7F));
                  }
               }
            }
         }
      }

      String var15 = com.duelsenjoyer.client.Lang.a("Preset") + ": " + this.f_w.f_a;
      Render2DUtil.b(var2, var15, var3, var4 - 10.0F, 1.0F, Render2DUtil.a(var5, 1.0F));
   }

   public static final class I_a {
      public String f_a;
      public final Map<Integer, Item> f_b = new LinkedHashMap<>();

      public I_a(String var1) {
         this.f_a = var1;
      }

      String a() {
         StringBuilder var1 = new StringBuilder(InventoryPreset.a(this.f_a)).append('~');
         boolean var2 = true;

         for (Entry var4 : this.f_b.entrySet()) {
            if (var4.getValue() != null && var4.getValue() != Items.AIR) {
               if (!var2) {
                  var1.append(',');
               }

               var2 = false;
               var1.append(var4.getKey()).append('=').append(BuiltInRegistries.ITEM.getKey((Item)var4.getValue()));
            }
         }

         return var1.toString();
      }

      static InventoryPreset.I_a a(String var0) {
         int var1 = var0.indexOf(126);
         if (var1 < 0) {
            return null;
         }

         InventoryPreset.I_a var2 = new InventoryPreset.I_a(InventoryPreset.a(var0.substring(0, var1)));
         String var3 = var0.substring(var1 + 1);
         if (!var3.isEmpty()) {
            for (String var7 : var3.split(",")) {
               int var8 = var7.indexOf(61);
               if (var8 > 0) {
                  try {
                     int var9 = Integer.parseInt(var7.substring(0, var8).trim());
                     Identifier var10 = Identifier.tryParse(var7.substring(var8 + 1).trim());
                     if (var9 >= 0 && var9 <= 40 && var10 != null && BuiltInRegistries.ITEM.containsKey(var10)) {
                        Item var11 = (Item)BuiltInRegistries.ITEM.getValue(var10);
                        if (var11 != Items.AIR) {
                           var2.f_b.put(var9, var11);
                        }
                     }
                  } catch (RuntimeException var12) {
                  }
               }
            }
         }

         return var2;
      }
   }
}
