package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.network.chat.TextColor;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class LootEsp extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 256;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_r;
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<LootEsp.I_b> f_v;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_w;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_J;
   private final List<LootEsp.I_c> f_K = new ArrayList<>();
   private final List<LootEsp.I_a> f_L = new ArrayList<>();
   private final Int2LongOpenHashMap f_M = new Int2LongOpenHashMap();
   private final IntOpenHashSet f_N = new IntOpenHashSet();
   private final Int2IntOpenHashMap f_O = new Int2IntOpenHashMap();
   private static LootEsp f_P;
   private static final Comparator<LootEsp.I_a> f_Q = (var0, var1) -> Double.compare(var1.f_i, var0.f_i);

   public LootEsp() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "loot-esp",
         "Dropped items by value: glowing outline through walls, boxes, tracers and clean name tags like \"Totem of Undying ×3\"."
      );
      f_P = this;
      this.f_O.defaultReturnValue(-1);
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Tiers");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Tracers");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.settings.createGroup("Labels");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-distance")
            .description("Items further away than this are ignored.")
            .defaultValue(Integer.valueOf(64))
            .range(8, 256)
            .sliderRange(8, 160)
            .build()
      );
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-valuable").description("Hides common items, only Mythic and Rare drops glow.").defaultValue(true).build());
      this.f_p = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("merge-nearby").description("Drops of the same item lying close together share one label.").defaultValue(true).build());
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("merge-radius")
            .description("How close drops must be to share a label.")
            .defaultValue(Double.valueOf(2.0))
            .range(0.5, 8.0)
            .sliderRange(0.5, 5.0)
            .decimalPlaces(1)
            .visible(() -> this.f_p.get())
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("mythic-items")
            .description("Items in the highest tier.")
            .defaultValue(
               Items.TOTEM_OF_UNDYING,
               Items.ELYTRA,
               Items.ENCHANTED_GOLDEN_APPLE,
               Items.NETHERITE_HELMET,
               Items.NETHERITE_CHESTPLATE,
               Items.NETHERITE_LEGGINGS,
               Items.NETHERITE_BOOTS,
               Items.NETHERITE_SWORD,
               Items.NETHERITE_AXE,
               Items.NETHERITE_PICKAXE,
               Items.NETHERITE_SHOVEL,
               Items.NETHERITE_HOE,
               Items.NETHERITE_SPEAR,
               Items.NETHERITE_INGOT,
               Items.NETHERITE_BLOCK,
               Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE,
               Items.MACE,
               Items.HEAVY_CORE,
               Items.NETHER_STAR,
               Items.BEACON,
               Items.DRAGON_EGG
            )
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("rare-items")
            .description("Items in the middle tier.")
            .defaultValue(
               Items.DIAMOND_HELMET,
               Items.DIAMOND_CHESTPLATE,
               Items.DIAMOND_LEGGINGS,
               Items.DIAMOND_BOOTS,
               Items.DIAMOND_SWORD,
               Items.DIAMOND_AXE,
               Items.DIAMOND_PICKAXE,
               Items.DIAMOND_SHOVEL,
               Items.DIAMOND_SPEAR,
               Items.DIAMOND,
               Items.DIAMOND_BLOCK,
               Items.END_CRYSTAL,
               Items.OBSIDIAN,
               Items.CRYING_OBSIDIAN,
               Items.ENDER_PEARL,
               Items.GOLDEN_APPLE,
               Items.RESPAWN_ANCHOR,
               Items.GLOWSTONE,
               Items.EXPERIENCE_BOTTLE,
               Items.TRIDENT,
               Items.ENCHANTED_BOOK,
               Items.ANCIENT_DEBRIS,
               Items.NETHERITE_SCRAP,
               Items.ENDER_CHEST,
               Items.WIND_CHARGE
            )
            .build()
      );
      this.f_t = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("shulkers-are-mythic").description("Every shulker box counts as Mythic.").defaultValue(true).build());
      this.f_u = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("enchanted-are-rare").description("Any enchanted item is at least Rare.").defaultValue(true).build());
      this.f_v = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description(
                     "Theme = Mythic in your accent colour, Rare in your second accent. Tiers = the colours below. Item Rarity = the vanilla rarity colour of the item (white, yellow, aqua, purple)."
                  ))
               .defaultValue(LootEsp.I_b.Theme))
            .build()
      );
      this.f_w = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("mythic-color")
            .description("Colour of Mythic drops.")
            .defaultValue(255, 190, 60, 255)
            .visible(() -> this.f_v.get() == LootEsp.I_b.Tiers)
            .build()
      );
      this.f_x = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("rare-color").description("Colour of Rare drops.").defaultValue(80, 200, 255, 255).visible(() -> this.f_v.get() == LootEsp.I_b.Tiers).build()
      );
      this.f_y = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("common-color").description("Colour of common drops.").defaultValue(205, 205, 215, 255).visible(() -> !this.f_o.get()).build()
      );
      this.f_A = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("glow-outline").description("The item itself glows with an outline in its colour, visible through walls.").defaultValue(true).build()
      );
      this.f_B = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("box").description("Draws a box around every drop.").defaultValue(true).build());
      this.f_z = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").description("Glow stays visible behind blocks.").defaultValue(true).build());
      this.f_C = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("glow").description("Soft halo layers around every box.").defaultValue(true).visible(() -> this.f_B.get()).build());
      this.f_G = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("mythic-beam")
            .description("Mythic drops send a fading light beam into the sky and get a ring on the ground.")
            .defaultValue(true)
            .build()
      );
      this.f_H = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("beam-height")
            .description("Height of the Mythic beam in blocks.")
            .defaultValue(Double.valueOf(4.0))
            .range(1.0, 32.0)
            .sliderRange(1.0, 16.0)
            .decimalPlaces(1)
            .visible(() -> this.f_G.get())
            .build()
      );
      this.f_D = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").description("Draws a line from your crosshair to every drop.").defaultValue(false).build());
      this.f_E = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("tracer-width")
            .description("Thickness of the tracer lines.")
            .defaultValue(Double.valueOf(1.5))
            .range(0.5, 5.0)
            .sliderRange(0.5, 4.0)
            .decimalPlaces(1)
            .visible(() -> this.f_D.get())
            .build()
      );
      this.f_F = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tracer-opacity")
            .description("Strength of the tracer lines in percent.")
            .defaultValue(Integer.valueOf(60))
            .range(5, 100)
            .sliderRange(5, 100)
            .visible(() -> this.f_D.get())
            .build()
      );
      this.f_I = var5.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("labels").description("Shows a name tag with the item name and amount.").defaultValue(true).build());
      this.f_J = var5.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("label-scale")
            .description("Size of the name tags.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.5, 2.5)
            .sliderRange(0.5, 2.0)
            .decimalPlaces(1)
            .visible(() -> this.f_I.get())
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   private void a() {
      this.f_K.clear();
      this.f_L.clear();
      this.f_M.clear();
      this.f_N.clear();
      this.f_O.clear();
   }

   public static int a(Entity var0) {
      LootEsp var1 = f_P;
      return var1 != null && var1.isActive() && var1.f_A.get() && var0 instanceof ItemEntity ? var1.f_O.get(var0.getId()) : -1;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      this.f_K.clear();
      this.f_L.clear();
      this.f_O.clear();
      if (this.mc.level != null && this.mc.player != null) {
         double var2 = (double)this.f_n.get().intValue() * this.f_n.get().intValue();
         boolean var4 = this.f_o.get();
         long var5 = System.currentTimeMillis();
         this.f_N.clear();

         for (Entity var8 : this.mc.level.entitiesForRendering()) {
            if (var8 instanceof ItemEntity var9 && var8.isAlive() && this.f_K.size() < 256 && !(var8.distanceToSqr(this.mc.player) > var2)) {
               ItemStack var10 = var9.getItem();
               if (!var10.isEmpty()) {
                  LootEsp.I_d var11 = this.a(var10);
                  if (var11 != LootEsp.I_d.Common || !var4) {
                     this.f_N.add(var8.getId());
                     if (!this.f_M.containsKey(var8.getId())) {
                        this.f_M.put(var8.getId(), var5);
                     }

                     Integer var12 = TextColor.fromLegacyFormat(var10.getRarity().color()) == null
                        ? null
                        : TextColor.fromLegacyFormat(var10.getRarity().color()).getValue();
                     LootEsp.I_c var13 = new LootEsp.I_c(
                        var9, var11, var10.getItem(), var10.getCount(), var10.getHoverName().getString(), var12 == null ? -1 : var12 | 0xFF000000
                     );
                     this.f_K.add(var13);
                     this.f_O.put(var8.getId(), this.a(var13) & 16777215);
                  }
               }
            }
         }

         this.f_M.keySet().removeIf(var1x -> !this.f_N.contains(var1x));
         this.b();
      }
   }

   private LootEsp.I_d a(ItemStack var1) {
      Item var2 = var1.getItem();
      if (!this.f_r.get().contains(var2) && (!this.f_t.get() || !var1.is(ItemTags.SHULKER_BOXES))) {
         return !this.f_s.get().contains(var2) && (!this.f_u.get() || !var1.hasFoil()) ? LootEsp.I_d.Common : LootEsp.I_d.Rare;
      } else {
         return LootEsp.I_d.Mythic;
      }
   }

   private void b() {
      boolean var1 = this.f_p.get();
      double var2 = this.f_q.get() * this.f_q.get();

      for (LootEsp.I_c var5 : this.f_K) {
         LootEsp.I_a var6 = null;
         if (var1) {
            for (LootEsp.I_a var8 : this.f_L) {
               if (var8.f_b == var5.c && var8.f_c.equals(var5.e) && var8.f_a.a.distanceToSqr(var5.a) <= var2) {
                  var6 = var8;
                  break;
               }
            }
         }

         if (var6 == null) {
            var6 = new LootEsp.I_a(var5);
            this.f_L.add(var6);
         } else {
            var6.f_e.add(var5);
            var6.f_f = var6.f_f + var5.d;
         }
      }

      for (LootEsp.I_a var10 : this.f_L) {
         var10.f_g = var10.f_f > 1 ? var10.f_c + " ×" + var10.f_f : var10.f_c;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_K.isEmpty()) {
         long var2 = System.currentTimeMillis();
         double var4 = var2 / 1000.0;
         boolean var6 = this.f_z.get();
         boolean var7 = this.f_C.get();
         boolean var8 = this.f_G.get();
         double var9 = this.f_H.get();
         boolean var11 = this.f_B.get();
         Vec3 var12 = null;
         if (this.f_D.get()) {
            Camera var13 = this.mc.gameRenderer.mainCamera();
            var12 = var1.f_b.add(Vec3.directionFromRotation(var13.xRot(), var13.yRot()));
         }

         float var23 = this.f_F.get().intValue() / 100.0F;
         float var14 = this.f_E.get().floatValue();

         for (LootEsp.I_c var16 : this.f_K) {
            if (!var16.a.isRemoved()) {
               AABB var17 = com.duelsenjoyer.client.util.Render3DUtil.a(var16.a, var1.f_c).inflate(0.05);
               float var18 = this.a(var16.a.getId(), var2);
               int var19 = this.a(var16);
               float var20 = (float)(var4 * (var16.b == LootEsp.I_d.Mythic ? 3.2 : 2.0) + var16.a.getId() * 0.7);
               float var21 = 0.5F + 0.5F * (float)Math.sin(var20);
               if (var12 != null) {
                  com.duelsenjoyer.client.util.Render3DUtil.a(var12, var17.getCenter(), com.duelsenjoyer.client.util.Render2DUtil.a(var19, var23 * var18), var14, true);
               }

               if (var11 && var1.f_a.isVisible(var17.inflate(0.3))) {
                  if (var7) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(var17.inflate(0.07 + 0.03 * var21), com.duelsenjoyer.client.util.Render2DUtil.a(var19, 0.1F * var18), 0, 1.0F, var6);
                     com.duelsenjoyer.client.util.Render3DUtil.a(var17.inflate(0.15 + 0.05 * var21), com.duelsenjoyer.client.util.Render2DUtil.a(var19, 0.05F * var18), 0, 1.0F, var6);
                  }

                  int var22 = com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var19, -1, 0.3F * var21), 0.95F * var18);
                  com.duelsenjoyer.client.util.Render3DUtil.a(var17, com.duelsenjoyer.client.util.Render2DUtil.a(var19, (0.18F + 0.1F * var21) * var18), var22, 2.0F, var6);
               }

               if (var8
                  && var16.b == LootEsp.I_d.Mythic
                  && var1.f_a.isVisible(new AABB(var17.minX - 1.4, var17.minY, var17.minZ - 1.4, var17.maxX + 1.4, var17.maxY + var9 + 0.5, var17.maxZ + 1.4))) {
                  this.a(var17, var19, var18, var21, var9, var4, var6);
               }
            }
         }
      }
   }

   private void a(AABB var1, int var2, float var3, float var4, double var5, double var7, boolean var9) {
      double var10 = (var1.minX + var1.maxX) * 0.5;
      double var12 = (var1.minZ + var1.maxZ) * 0.5;
      double var14 = var1.maxY;
      byte var16 = 8;

      for (int var17 = 0; var17 < var16; var17++) {
         float var18 = (float)var17 / var16;
         double var19 = var14 + var5 * var18;
         double var21 = var14 + var5 * (var17 + 1) / var16;
         float var23 = (1.0F - var18) * (1.0F - var18) * var3;
         Vec3 var24 = new Vec3(var10, var19, var12);
         Vec3 var25 = new Vec3(var10, var21, var12);
         com.duelsenjoyer.client.util.Render3DUtil.a(var24, var25, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.18F * var23), 7.0F, var9);
         com.duelsenjoyer.client.util.Render3DUtil.a(
            var24, var25, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var2, -1, 0.5F), 0.85F * var23), 2.0F, var9
         );
      }

      Vec3 var26 = new Vec3(var10, var1.minY + 0.03, var12);
      com.duelsenjoyer.client.util.Render3DUtil.a(var26, 0.42 + 0.04 * var4, 28, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.8F * var3), 2.0F, var9);
      float var27 = (float)(var7 * 0.8 % 1.0);
      com.duelsenjoyer.client.util.Render3DUtil.a(var26, 0.4 + var27 * 0.9, 28, com.duelsenjoyer.client.util.Render2DUtil.a(var2, (1.0F - var27) * 0.6F * var3), 1.5F, var9);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_I.get() && !this.f_L.isEmpty() && this.mc.player != null) {
         long var2 = System.currentTimeMillis();
         float var4 = this.f_J.get().floatValue();
         double var5 = this.f_n.get().intValue();

         for (LootEsp.I_a var8 : this.f_L) {
            double var9 = 0.0;
            double var11 = -1.0E9;
            double var13 = 0.0;
            int var15 = 0;

            for (LootEsp.I_c var17 : var8.f_e) {
               if (!var17.a.isRemoved()) {
                  Vec3 var18 = com.duelsenjoyer.client.util.Render3DUtil.b(var17.a, var1.f_b);
                  var9 += var18.x;
                  var13 += var18.z;
                  var11 = Math.max(var11, var18.y);
                  var15++;
               }
            }

            var8.f_h = var15 == 0 ? null : com.duelsenjoyer.client.util.Render2DUtil.a(new Vec3(var9 / var15, var11 + 0.75, var13 / var15));
            var8.f_i = var8.f_h == null ? 0.0 : var8.f_h[2];
         }

         this.f_L.sort(f_Q);

         for (LootEsp.I_a var20 : this.f_L) {
            if (var20.f_h != null) {
               float var21 = (float)var20.f_h[2];
               float var10 = var4 * Math.max(0.6F, 1.0F - var21 / (float)(var5 * 1.5));
               float var22 = this.a(var20.f_a.a.getId(), var2) * (1.0F - 0.45F * Math.min(1.0F, var21 / (float)var5));
               int var12 = this.a(var20.f_a);
               com.duelsenjoyer.client.util.Render2DUtil.a(var1.f_a, var20.f_g, (float)var20.f_h[0], (float)var20.f_h[1], var10, -1, var12, var22);
            }
         }
      }
   }

   private float a(int var1, long var2) {
      long var4 = this.f_M.getOrDefault(var1, var2 - 1000L);
      float var6 = Math.min(1.0F, (float)(var2 - var4) / 300.0F);
      return var6 * var6 * (3.0F - 2.0F * var6);
   }

   private int a(LootEsp.I_c var1) {
      LootEsp.I_d var2 = var1.b;
      if (this.f_v.get() == LootEsp.I_b.Rarity) {
         return var1.f;
      }

      boolean var3 = this.f_v.get() == LootEsp.I_b.Theme;

      return switch (var2) {
         case Mythic -> (var3 ? com.duelsenjoyer.client.theme.ThemeManager.k() : this.f_w.get().b()) | 0xFF000000;
         case Rare -> (var3 ? com.duelsenjoyer.client.theme.ThemeManager.l() : this.f_x.get().b()) | 0xFF000000;
         case Common -> this.f_y.get().b() | 0xFF000000;
      };
   }

   private static final class I_a {
      final LootEsp.I_c f_a;
      final Item f_b;
      final String f_c;
      final LootEsp.I_d f_d;
      final List<LootEsp.I_c> f_e = new ArrayList<>(2);
      int f_f;
      String f_g;
      double[] f_h;
      double f_i;

      I_a(LootEsp.I_c var1) {
         this.f_a = var1;
         this.f_b = var1.c;
         this.f_c = var1.e;
         this.f_d = var1.b;
         this.f_f = var1.d;
         this.f_e.add(var1);
      }
   }

   public enum I_b {
      Theme("Theme"),
      Tiers("Tiers"),
      Rarity("Item Rarity");

      private final String display;

      I_b(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private record I_c(ItemEntity a, LootEsp.I_d b, Item c, int d, String e, int f) {
   }

   public enum I_d {
      Mythic,
      Rare,
      Common;
   }
}
