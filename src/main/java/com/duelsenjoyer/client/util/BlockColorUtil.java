package com.duelsenjoyer.client.util;

import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;

public final class BlockColorUtil {
   public static final int f_a = 1;
   public static final int f_b = 2;
   public static final int f_c = 4;
   public static final int f_d = 8;
   public static final int f_e = 16;
   public static final int f_f = 32;
   public static final int f_g = 64;
   public static final int f_h = 128;
   public static final int f_i = 256;
   public static final int f_j = 512;
   public static final int f_k = 1024;
   public static final int f_l = 1;
   public static final int f_m = 2;
   public static final int f_n = 4;
   public static final int f_o = 8;
   public static final int f_p = 16;
   public static final int f_q = 32;
   public static final int f_r = 64;
   public static final int f_s = 128;
   public static final int f_t = 256;
   public static final int f_u = 512;
   public static final int f_v = 1024;
   private static final Reference2IntOpenHashMap<Block> f_w = new Reference2IntOpenHashMap();
   private static final Reference2IntOpenHashMap<Block> f_x = new Reference2IntOpenHashMap();
   private static final List<BlockColorUtil.I_a> f_y = new ArrayList<>();
   private static boolean f_z;

   private BlockColorUtil() {
   }

   public static int a(Block var0) {
      if (!f_z) {
         a();
      }

      return f_w.getInt(var0);
   }

   public static int a(BlockState var0) {
      return a(var0.getBlock());
   }

   public static int b(Block var0) {
      if (!f_z) {
         a();
      }

      return f_x.getInt(var0);
   }

   public static int a(LevelChunkSection var0) {
      if (!f_z) {
         a();
      }

      if (var0 != null && !var0.hasOnlyAir()) {
         int var1 = 0;

         for (BlockColorUtil.I_a var3 : f_y) {
            if ((var1 & var3.a) == 0 && var0.maybeHas(var3.b) && (var3.c == null || var0.maybeHas(var3.c))) {
               var1 |= var3.a;
            }
         }

         return var1;
      } else {
         return 0;
      }
   }

   private static synchronized void a() {
      if (!f_z) {
         f_w.defaultReturnValue(0);
         f_x.defaultReturnValue(0);

         for (Block var1 : BuiltInRegistries.BLOCK) {
            String var2 = BuiltInRegistries.BLOCK.getKey(var1).getPath();
            f_w.put(var1, a(var1, var2));
            f_x.put(var1, b(var1, var2));
         }

         b();
         f_z = true;
      }
   }

   private static boolean a(String var0, String... var1) {
      for (String var5 : var1) {
         if (var0.endsWith(var5)) {
            return true;
         }
      }

      return false;
   }

   private static int a(Block var0, String var1) {
      short var2 = 0;
      if (var0 == Blocks.AIR
         || var0 == Blocks.CAVE_AIR
         || var0 == Blocks.VOID_AIR
         || var0 == Blocks.WATER
         || var0 == Blocks.BUBBLE_COLUMN
         || var0 == Blocks.LADDER
         || var0 == Blocks.VINE
         || var0 == Blocks.SCAFFOLDING
         || var0 == Blocks.TORCH
         || var0 == Blocks.WALL_TORCH
         || var0 == Blocks.SOUL_TORCH
         || var0 == Blocks.SOUL_WALL_TORCH
         || var0 == Blocks.REDSTONE_TORCH
         || var0 == Blocks.REDSTONE_WALL_TORCH
         || var0 == Blocks.COPPER_TORCH
         || var0 == Blocks.COPPER_WALL_TORCH
         || var0 == Blocks.TWISTING_VINES
         || var0 == Blocks.TWISTING_VINES_PLANT
         || var0 == Blocks.WEEPING_VINES
         || var0 == Blocks.WEEPING_VINES_PLANT
         || var0 == Blocks.CAVE_VINES
         || var0 == Blocks.CAVE_VINES_PLANT
         || var0 == Blocks.COBWEB
         || var0 == Blocks.RAIL
         || var0 == Blocks.POWERED_RAIL
         || var0 == Blocks.LIGHT) {
         var2 |= 128;
      }

      if (var0 == Blocks.NETHERRACK
         || var0 == Blocks.NETHER_QUARTZ_ORE
         || var0 == Blocks.NETHER_GOLD_ORE
         || var0 == Blocks.ANCIENT_DEBRIS
         || var0 == Blocks.SOUL_SAND
         || var0 == Blocks.SOUL_SOIL
         || var0 == Blocks.BASALT
         || var0 == Blocks.BLACKSTONE
         || var0 == Blocks.MAGMA_BLOCK
         || var0 == Blocks.GLOWSTONE
         || var0 == Blocks.GRAVEL
         || var0 == Blocks.LAVA
         || var0 == Blocks.FIRE
         || var0 == Blocks.SOUL_FIRE
         || var0 == Blocks.BEDROCK
         || var0 == Blocks.BONE_BLOCK
         || var0 == Blocks.CRIMSON_NYLIUM
         || var0 == Blocks.WARPED_NYLIUM
         || var0 == Blocks.CRIMSON_STEM
         || var0 == Blocks.WARPED_STEM
         || var0 == Blocks.NETHER_WART_BLOCK
         || var0 == Blocks.WARPED_WART_BLOCK
         || var0 == Blocks.SHROOMLIGHT
         || var0 == Blocks.CRIMSON_FUNGUS
         || var0 == Blocks.WARPED_FUNGUS
         || var0 == Blocks.CRIMSON_ROOTS
         || var0 == Blocks.WARPED_ROOTS
         || var0 == Blocks.NETHER_SPROUTS
         || var0 == Blocks.WEEPING_VINES
         || var0 == Blocks.WEEPING_VINES_PLANT
         || var0 == Blocks.TWISTING_VINES
         || var0 == Blocks.TWISTING_VINES_PLANT
         || var0 == Blocks.RED_MUSHROOM
         || var0 == Blocks.BROWN_MUSHROOM
         || var0 == Blocks.AIR
         || var0 == Blocks.CAVE_AIR
         || var0 == Blocks.VOID_AIR) {
         var2 |= 8;
      }

      if (var0 == Blocks.END_STONE
         || var0 == Blocks.BEDROCK
         || var0 == Blocks.OBSIDIAN
         || var0 == Blocks.IRON_BARS
         || var0 == Blocks.FIRE
         || var0 == Blocks.CHORUS_PLANT
         || var0 == Blocks.CHORUS_FLOWER
         || var0 == Blocks.END_GATEWAY
         || var0 == Blocks.END_PORTAL
         || var0 == Blocks.DRAGON_EGG
         || var0 == Blocks.AIR
         || var0 == Blocks.CAVE_AIR
         || var0 == Blocks.VOID_AIR) {
         var2 |= 16;
      }

      if (var0 == Blocks.CHEST || var0 == Blocks.ENDER_CHEST || var0 == Blocks.OBSIDIAN || var0 == Blocks.MOSSY_COBBLESTONE) {
         var2 |= 256;
      }

      boolean var3 = a(var1, "_concrete", "_concrete_powder", "shulker_box", "_sign", "_hanging_sign")
         || var0 == Blocks.ENDER_CHEST
         || var0 == Blocks.RESPAWN_ANCHOR
         || var0 == Blocks.BEACON
         || var0 == Blocks.CONDUIT
         || var0 == Blocks.NETHERITE_BLOCK
         || var0 == Blocks.DIAMOND_BLOCK
         || var0 == Blocks.EMERALD_BLOCK
         || var0 == Blocks.IRON_BLOCK
         || var0 == Blocks.LAPIS_BLOCK
         || var0 == Blocks.REDSTONE_BLOCK
         || var0 == Blocks.COAL_BLOCK
         || var0 == Blocks.SLIME_BLOCK
         || var0 == Blocks.HONEY_BLOCK
         || var0 == Blocks.HONEYCOMB_BLOCK
         || var0 == Blocks.OBSERVER
         || var0 == Blocks.COMPARATOR
         || var0 == Blocks.DROPPER
         || var0 == Blocks.DAYLIGHT_DETECTOR
         || var0 == Blocks.NOTE_BLOCK
         || var0 == Blocks.JUKEBOX
         || var0 == Blocks.TARGET
         || var0 == Blocks.ENCHANTING_TABLE
         || var0 == Blocks.LODESTONE
         || var0 == Blocks.BEEHIVE
         || var0 == Blocks.SCAFFOLDING
         || var0 == Blocks.CRAFTER
         || var0 == Blocks.POWERED_RAIL
         || var0 == Blocks.DETECTOR_RAIL
         || var0 == Blocks.ACTIVATOR_RAIL
         || var0 == Blocks.IRON_TRAPDOOR
         || var0 == Blocks.QUARTZ_BLOCK
         || var0 == Blocks.QUARTZ_BRICKS
         || var0 == Blocks.QUARTZ_PILLAR
         || var0 == Blocks.CHISELED_QUARTZ_BLOCK
         || var0 == Blocks.SMOOTH_QUARTZ
         || var1.startsWith("quartz_")
         || var1.startsWith("smooth_quartz_")
         || var0 == Blocks.DRIED_KELP_BLOCK
         || var0 == Blocks.TINTED_GLASS;
      if (var3) {
         var2 |= 1;
      }

      boolean var4 = a(
            var1,
            "_glazed_terracotta",
            "_planks",
            "_wool",
            "_carpet",
            "_bed",
            "_banner",
            "_wall_banner",
            "candle",
            "_candle",
            "stained_glass",
            "stained_glass_pane",
            "_fence",
            "_fence_gate",
            "_door",
            "_trapdoor",
            "_button",
            "_pressure_plate",
            "_stairs",
            "_slab",
            "_wall",
            "_shelf",
            "_lantern",
            "flower_pot"
         )
         || var1.startsWith("potted_")
         || var1.startsWith("stripped_")
         || var1.contains("stone_brick")
         || var1.contains("deepslate_brick")
         || var1.contains("deepslate_tile")
         || var1.startsWith("polished_")
         || var1.startsWith("cut_") && !var1.contains("copper")
         || var1.contains("tuff_brick")
         || var1.startsWith("chiseled_")
         || var1.startsWith("cracked_")
         || var1.startsWith("mossy_stone")
         || var1.contains("prismarine")
         || var1.equals("mud_bricks")
         || var0 == Blocks.BRICKS
         || var1.contains("copper") && !var1.contains("ore") && !var1.startsWith("raw_")
         || var0 == Blocks.GLASS
         || var0 == Blocks.GLASS_PANE
         || var0 == Blocks.TORCH
         || var0 == Blocks.WALL_TORCH
         || var0 == Blocks.SOUL_TORCH
         || var0 == Blocks.SOUL_WALL_TORCH
         || var0 == Blocks.REDSTONE_TORCH
         || var0 == Blocks.REDSTONE_WALL_TORCH
         || var0 == Blocks.LANTERN
         || var0 == Blocks.SOUL_LANTERN
         || var0 == Blocks.CHEST
         || var0 == Blocks.TRAPPED_CHEST
         || var0 == Blocks.BARREL
         || var0 == Blocks.CRAFTING_TABLE
         || var0 == Blocks.FURNACE
         || var0 == Blocks.BLAST_FURNACE
         || var0 == Blocks.SMOKER
         || var0 == Blocks.CARTOGRAPHY_TABLE
         || var0 == Blocks.FLETCHING_TABLE
         || var0 == Blocks.SMITHING_TABLE
         || var0 == Blocks.LOOM
         || var0 == Blocks.STONECUTTER
         || var0 == Blocks.GRINDSTONE
         || var0 == Blocks.LECTERN
         || var0 == Blocks.COMPOSTER
         || var0 == Blocks.CAULDRON
         || var0 == Blocks.WATER_CAULDRON
         || var0 == Blocks.LAVA_CAULDRON
         || var0 == Blocks.BREWING_STAND
         || var0 == Blocks.BELL
         || var0 == Blocks.ANVIL
         || var0 == Blocks.CHIPPED_ANVIL
         || var0 == Blocks.DAMAGED_ANVIL
         || var0 == Blocks.BOOKSHELF
         || var0 == Blocks.CHISELED_BOOKSHELF
         || var0 == Blocks.LADDER
         || var0 == Blocks.RAIL
         || var0 == Blocks.IRON_BARS
         || var0 == Blocks.IRON_DOOR
         || var0 == Blocks.HAY_BLOCK
         || var0 == Blocks.COBWEB
         || var0 == Blocks.DECORATED_POT
         || var0 == Blocks.TNT
         || var0 == Blocks.DISPENSER
         || var0 == Blocks.PISTON
         || var0 == Blocks.STICKY_PISTON
         || var0 == Blocks.PISTON_HEAD
         || var0 == Blocks.REDSTONE_WIRE
         || var0 == Blocks.REPEATER
         || var0 == Blocks.LEVER
         || var0 == Blocks.TRIPWIRE
         || var0 == Blocks.TRIPWIRE_HOOK
         || var0 == Blocks.HOPPER
         || var0 == Blocks.END_PORTAL_FRAME
         || var0 == Blocks.SPONGE
         || var0 == Blocks.WET_SPONGE
         || var0 == Blocks.SEA_LANTERN
         || var0 == Blocks.GOLD_BLOCK
         || var0 == Blocks.CRYING_OBSIDIAN
         || var0 == Blocks.OBSIDIAN
         || var0 == Blocks.COBBLESTONE
         || var0 == Blocks.MOSSY_COBBLESTONE
         || var0 == Blocks.COBBLED_DEEPSLATE
         || var0 == Blocks.SMOOTH_STONE
         || var0 == Blocks.STONE_BRICKS
         || var0 == Blocks.PACKED_MUD
         || var0 == Blocks.SMOOTH_SANDSTONE
         || var0 == Blocks.SMOOTH_RED_SANDSTONE
         || var0 == Blocks.POLISHED_BASALT
         || var0 == Blocks.PURPUR_BLOCK
         || var0 == Blocks.PURPUR_PILLAR
         || var0 == Blocks.END_STONE_BRICKS
         || var0 == Blocks.END_ROD
         || var0 == Blocks.SKELETON_SKULL
         || var0 == Blocks.SKELETON_WALL_SKULL
         || var0 == Blocks.DRAGON_HEAD
         || var0 == Blocks.DRAGON_WALL_HEAD
         || var0 == Blocks.IRON_CHAIN
         || var0 == Blocks.CAMPFIRE
         || var0 == Blocks.SOUL_CAMPFIRE
         || var0 == Blocks.NETHER_PORTAL
         || var0 == Blocks.VAULT
         || var0 == Blocks.TRIAL_SPAWNER
         || var0 == Blocks.HEAVY_CORE
         || var0 == Blocks.SPAWNER;
      if (var4 && (var2 & 1) == 0 && var0 != Blocks.MOSS_CARPET && var0 != Blocks.PALE_MOSS_CARPET) {
         var2 |= 2;
      }

      if (var0 == Blocks.NETHERRACK
         || var0 == Blocks.SOUL_SAND
         || var0 == Blocks.SOUL_SOIL
         || var0 == Blocks.BLACKSTONE
         || var0 == Blocks.GILDED_BLACKSTONE
         || var0 == Blocks.GLOWSTONE
         || var0 == Blocks.END_STONE
         || var0 == Blocks.NETHER_QUARTZ_ORE
         || var0 == Blocks.NETHER_GOLD_ORE
         || var0 == Blocks.ANCIENT_DEBRIS
         || var0 == Blocks.BASALT
         || var0 == Blocks.SHROOMLIGHT
         || var0 == Blocks.NETHER_WART_BLOCK
         || var0 == Blocks.WARPED_WART_BLOCK
         || var0 == Blocks.CRIMSON_NYLIUM
         || var0 == Blocks.WARPED_NYLIUM
         || var0 == Blocks.NETHER_BRICKS
         || var0 == Blocks.RED_NETHER_BRICKS
         || var1.contains("nether_brick")
         || var1.startsWith("crimson_")
         || var1.startsWith("warped_")
         || var1.contains("blackstone")
         || var1.contains("purpur")
         || var1.contains("end_stone_brick")
         || var0 == Blocks.CHORUS_PLANT
         || var0 == Blocks.CHORUS_FLOWER
         || var0 == Blocks.NETHER_WART) {
         var2 |= 4;
      }

      if (a(var1, "_log", "_wood")
         && !var1.startsWith("mangrove")
         && !var1.startsWith("stripped_")
         && !var1.startsWith("crimson")
         && !var1.startsWith("warped")) {
         var2 |= 512;
      }

      if (var0 == Blocks.OBSIDIAN || var0 == Blocks.COBBLESTONE) {
         var2 |= 1024;
      }

      if (var0 == Blocks.COBBLESTONE
         || var0 == Blocks.COBBLED_DEEPSLATE
         || var0 == Blocks.MOSSY_COBBLESTONE
         || var0 == Blocks.NETHERRACK
         || var0 == Blocks.OBSIDIAN
         || var0 == Blocks.CRYING_OBSIDIAN
         || var0 == Blocks.SOUL_SAND
         || var0 == Blocks.SOUL_SOIL
         || var0 == Blocks.BLACKSTONE
         || var0 == Blocks.BASALT
         || var0 == Blocks.END_STONE
         || var0 == Blocks.SMOOTH_STONE
         || var0 == Blocks.STONE_BRICKS
         || var0 == Blocks.BRICKS
         || var0 == Blocks.GLASS
         || var0 == Blocks.TINTED_GLASS
         || a(var1, "_planks", "_concrete", "_concrete_powder", "_wool", "_glazed_terracotta", "stained_glass")
         || var1.contains("deepslate_brick")
         || var1.contains("deepslate_tile")
         || var1.startsWith("polished_")
         || var0 == Blocks.DIRT_PATH
         || var0 == Blocks.FARMLAND
         || var0 == Blocks.HAY_BLOCK
         || var0 == Blocks.PACKED_MUD
         || var0 == Blocks.MUD_BRICKS
         || var0 == Blocks.SLIME_BLOCK
         || var0 == Blocks.HONEY_BLOCK) {
         var2 |= 32;
      }

      if (var0 == Blocks.DIRT
         || var0 == Blocks.COARSE_DIRT
         || var0 == Blocks.ROOTED_DIRT
         || var0 == Blocks.GRAVEL
         || var0 == Blocks.SAND
         || var0 == Blocks.RED_SAND
         || var0 == Blocks.GRASS_BLOCK
         || var0 == Blocks.SNOW_BLOCK) {
         var2 |= 64;
      }

      return var2;
   }

   private static int b(Block var0, String var1) {
      short var2 = 0;
      if (var0 == Blocks.OAK_PLANKS
         || var0 == Blocks.DARK_OAK_PLANKS
         || var0 == Blocks.OAK_FENCE
         || var0 == Blocks.DARK_OAK_FENCE
         || var0 == Blocks.OAK_LOG
         || var0 == Blocks.DARK_OAK_LOG
         || var0 == Blocks.RAIL
         || var0 == Blocks.COBWEB
         || var0 == Blocks.IRON_CHAIN
         || var0 == Blocks.TORCH
         || var0 == Blocks.WALL_TORCH
         || var0 == Blocks.SPAWNER) {
         var2 |= 1;
      }

      if (var0 == Blocks.COBBLESTONE || var0 == Blocks.MOSSY_COBBLESTONE || var0 == Blocks.CHEST || var0 == Blocks.SPAWNER) {
         var2 |= 2;
      }

      if (var1.contains("stone_brick")
         || var1.startsWith("cobblestone")
         || var1.startsWith("mossy_cobblestone")
         || var0 == Blocks.SMOOTH_STONE_SLAB
         || var0 == Blocks.STONE_SLAB
         || var0 == Blocks.STONE_STAIRS
         || var0 == Blocks.IRON_BARS
         || var0 == Blocks.IRON_DOOR
         || var0 == Blocks.OAK_DOOR
         || var0 == Blocks.OAK_PLANKS
         || var0 == Blocks.OAK_FENCE
         || var0 == Blocks.OAK_SLAB
         || var0 == Blocks.OAK_STAIRS
         || var0 == Blocks.BOOKSHELF
         || var0 == Blocks.LADDER
         || var0 == Blocks.TORCH
         || var0 == Blocks.WALL_TORCH
         || var0 == Blocks.COBWEB
         || var0 == Blocks.CHEST
         || var0 == Blocks.SPAWNER
         || var0 == Blocks.END_PORTAL_FRAME
         || var0 == Blocks.STONE_BUTTON
         || var0 == Blocks.STONE_PRESSURE_PLATE
         || var0 == Blocks.LEVER
         || var0 == Blocks.BREWING_STAND
         || var0 == Blocks.CAULDRON
         || var0 == Blocks.WATER_CAULDRON
         || var0 == Blocks.REDSTONE_TORCH
         || var0 == Blocks.REDSTONE_WALL_TORCH
         || var0 == Blocks.CRAFTING_TABLE
         || var0 == Blocks.FURNACE
         || var1.endsWith("_carpet")
         || var1.endsWith("_bed")) {
         var2 |= 4;
      }

      if (var1.contains("deepslate")
         || a(var1, "_wool", "_carpet")
         || var1.contains("candle")
         || var0 == Blocks.SOUL_LANTERN
         || var0 == Blocks.SOUL_FIRE
         || var0 == Blocks.SOUL_SAND
         || var0 == Blocks.SOUL_TORCH
         || var0 == Blocks.SOUL_WALL_TORCH
         || var1.startsWith("dark_oak")
         || var0 == Blocks.CHEST
         || var0 == Blocks.POLISHED_BASALT
         || var0 == Blocks.BASALT
         || var0 == Blocks.SMOOTH_BASALT
         || var0 == Blocks.PACKED_ICE
         || var0 == Blocks.BLUE_ICE
         || var0 == Blocks.LADDER
         || var0 == Blocks.SKELETON_SKULL
         || var0 == Blocks.SKELETON_WALL_SKULL
         || var0 == Blocks.REDSTONE_LAMP
         || var0 == Blocks.COMPARATOR
         || var0 == Blocks.LEVER
         || var0 == Blocks.REDSTONE_WIRE
         || var0 == Blocks.STONE_STAIRS
         || var0 == Blocks.REINFORCED_DEEPSLATE) {
         var2 |= 8;
      }

      if (var1.contains("tuff")
         || var1.contains("copper")
         || var0 == Blocks.CHEST
         || var0 == Blocks.BARREL
         || var0 == Blocks.DECORATED_POT
         || var0 == Blocks.DISPENSER
         || var0 == Blocks.HOPPER
         || var1.contains("candle")
         || var0 == Blocks.HEAVY_CORE
         || var0 == Blocks.VAULT
         || var0 == Blocks.TRIAL_SPAWNER
         || var0 == Blocks.COBWEB
         || var0 == Blocks.SCAFFOLDING
         || var0 == Blocks.CRAFTER
         || var0 == Blocks.LADDER
         || var0 == Blocks.OAK_PLANKS
         || var0 == Blocks.SPRUCE_PLANKS
         || var0 == Blocks.BIRCH_PLANKS
         || var1.endsWith("_wool")) {
         var2 |= 16;
      }

      if (var0 == Blocks.OBSIDIAN
         || var0 == Blocks.CRYING_OBSIDIAN
         || var0 == Blocks.NETHERRACK
         || var0 == Blocks.MAGMA_BLOCK
         || var0 == Blocks.GOLD_BLOCK
         || var1.contains("stone_brick")
         || var1.contains("blackstone")
         || var0 == Blocks.IRON_BARS
         || var0 == Blocks.CHEST
         || var0 == Blocks.LAVA
         || var0 == Blocks.FIRE
         || var1.startsWith("cobblestone")
         || var1.startsWith("mossy_cobblestone")
         || var0 == Blocks.STONE_STAIRS
         || var0 == Blocks.STONE_SLAB) {
         var2 |= 32;
      }

      if (var0 == Blocks.TNT
         || var0 == Blocks.DISPENSER
         || var0 == Blocks.PISTON
         || var0 == Blocks.STICKY_PISTON
         || var0 == Blocks.PISTON_HEAD
         || var0 == Blocks.REDSTONE_WIRE
         || var0 == Blocks.REPEATER
         || var0 == Blocks.LEVER
         || var0 == Blocks.TRIPWIRE
         || var0 == Blocks.TRIPWIRE_HOOK
         || var0 == Blocks.REDSTONE_LAMP) {
         var2 |= 64;
      }

      if (var1.contains("prismarine") || var0 == Blocks.SEA_LANTERN || var0 == Blocks.SPONGE || var0 == Blocks.WET_SPONGE || var0 == Blocks.GOLD_BLOCK) {
         var2 |= 128;
      }

      if (var1.contains("nether_brick")
         || var0 == Blocks.NETHER_WART
         || var0 == Blocks.CHEST
         || var0 == Blocks.SPAWNER
         || var0 == Blocks.SOUL_SAND
         || var0 == Blocks.LAVA) {
         var2 |= 256;
      }

      if (var1.contains("blackstone")
         || var0 == Blocks.GOLD_BLOCK
         || var0 == Blocks.IRON_CHAIN
         || var0 == Blocks.CHEST
         || var0 == Blocks.LANTERN
         || var0 == Blocks.SOUL_LANTERN
         || var0 == Blocks.MAGMA_BLOCK
         || var0 == Blocks.BASALT
         || var0 == Blocks.POLISHED_BASALT
         || var0 == Blocks.SPAWNER
         || var0 == Blocks.CRYING_OBSIDIAN
         || var0 == Blocks.OBSIDIAN
         || var0 == Blocks.SOUL_SAND
         || var0 == Blocks.SOUL_SOIL) {
         var2 |= 512;
      }

      if (var1.contains("purpur")
         || var1.contains("end_stone_brick")
         || var0 == Blocks.END_ROD
         || var0 == Blocks.STAINED_GLASS.magenta()
         || var0 == Blocks.STAINED_GLASS_PANE.magenta()
         || var0 == Blocks.CHEST
         || var0 == Blocks.BREWING_STAND
         || var0 == Blocks.LADDER
         || var0 == Blocks.DRAGON_HEAD
         || var0 == Blocks.DRAGON_WALL_HEAD
         || a(var1, "_banner", "_wall_banner")) {
         var2 |= 1024;
      }

      return var2;
   }

   private static void b() {
      a(1, a(Blocks.COBWEB, Blocks.OAK_FENCE, Blocks.DARK_OAK_FENCE), a(Blocks.OAK_PLANKS, Blocks.DARK_OAK_PLANKS));
      a(2, a(new Block[]{Blocks.SPAWNER}), a(new Block[]{Blocks.MOSSY_COBBLESTONE}));
      a(
         4,
         a(
            Blocks.END_PORTAL_FRAME,
            Blocks.INFESTED_STONE_BRICKS,
            Blocks.INFESTED_MOSSY_STONE_BRICKS,
            Blocks.INFESTED_CRACKED_STONE_BRICKS,
            Blocks.INFESTED_CHISELED_STONE_BRICKS
         ),
         null
      );
      a(4, a(Blocks.MOSSY_STONE_BRICKS, Blocks.CRACKED_STONE_BRICKS), a(new Block[]{Blocks.STONE_BRICKS}));
      a(8, a(Blocks.REINFORCED_DEEPSLATE, Blocks.SCULK_SHRIEKER), null);
      a(
         8,
         a(Blocks.SCULK, Blocks.SCULK_VEIN, Blocks.SCULK_SENSOR, Blocks.SCULK_CATALYST),
         a(Blocks.DEEPSLATE_BRICKS, Blocks.DEEPSLATE_TILES, Blocks.POLISHED_DEEPSLATE, Blocks.CRACKED_DEEPSLATE_BRICKS, Blocks.CRACKED_DEEPSLATE_TILES)
      );
      a(16, a(Blocks.TRIAL_SPAWNER, Blocks.VAULT, Blocks.TUFF_BRICKS, Blocks.CHISELED_TUFF, Blocks.CHISELED_TUFF_BRICKS, Blocks.POLISHED_TUFF), null);
      a(32, a(new Block[]{Blocks.CRYING_OBSIDIAN}), null);
      a(32, a(new Block[]{Blocks.OBSIDIAN}), a(Blocks.NETHERRACK, Blocks.MAGMA_BLOCK, Blocks.GOLD_BLOCK));
      a(64, a(Blocks.BELL, Blocks.DIRT_PATH, Blocks.SUSPICIOUS_GRAVEL, Blocks.SUSPICIOUS_SAND), null);
      a(64, a(new Block[]{Blocks.TRIPWIRE_HOOK}), a(new Block[]{Blocks.MOSSY_COBBLESTONE}));
      a(64, a(new Block[]{Blocks.CHISELED_SANDSTONE}), a(Blocks.TNT, (Block)Blocks.DYED_TERRACOTTA.orange(), (Block)Blocks.DYED_TERRACOTTA.blue()));
      a(64, a(new Block[]{Blocks.CAULDRON}), a(new Block[]{Blocks.SPRUCE_PLANKS}));
      a(64, a(new Block[]{Blocks.DARK_OAK_LOG}), a(new Block[]{Blocks.BIRCH_PLANKS}));
      a(64, a(new Block[]{Blocks.SNOW_BLOCK}), a((Block)Blocks.CARPET.white(), (Block)Blocks.CARPET.lightGray(), (Block)Blocks.BED.red(), Blocks.ICE));
      a(128, a(new Block[]{Blocks.PRISMARINE}), a(new Block[]{Blocks.DARK_PRISMARINE}));
      a(256, a(new Block[]{Blocks.NETHER_BRICKS}), a(Blocks.NETHER_BRICK_FENCE, Blocks.NETHER_BRICK_STAIRS, Blocks.NETHER_WART));
      a(512, a(Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, Blocks.GILDED_BLACKSTONE), null);
      a(
         1024,
         a(Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR, Blocks.END_STONE_BRICKS),
         a(Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR, Blocks.PURPUR_STAIRS, Blocks.PURPUR_SLAB, Blocks.END_ROD)
      );
   }

   private static Set<Block> a(Block... var0) {
      Set var1 = Collections.newSetFromMap(new IdentityHashMap());
      Collections.addAll(var1, var0);
      return var1;
   }

   private static void a(int var0, Set<Block> var1, Set<Block> var2) {
      f_y.add(new BlockColorUtil.I_a(var0, var1x -> var1.contains(var1x.getBlock()), var2 == null ? null : var1x -> var2.contains(var1x.getBlock())));
   }

   private record I_a(int a, Predicate<BlockState> b, Predicate<BlockState> c) {
   }
}
