package com.duelsenjoyer.client.module.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ByteOpenHashMap;
import java.awt.Color;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix3x2fStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StorageEsp extends com.duelsenjoyer.client.module.Module implements com.duelsenjoyer.client.gui.HudEditorScreen.I_a {
   private static final int f_m = 13;
   private static final int f_n = 10;
   private static final int f_o = 11;
   private static final int f_p = 12;
   private static final Style f_q = Style.EMPTY.withBold(true);
   private static final Logger f_r = LoggerFactory.getLogger("duelsenjoyer/storage-esp");
   private static final int f_s = 9;
   private static final int f_t = 0;
   private static final int f_u = 1;
   private static final int f_v = 2;
   private static final int f_w = 3;
   private static final int f_x = 4;
   private static final int f_y = 5;
   private static final int f_z = 6;
   private static final int f_A = 7;
   private static final int f_B = 8;
   private static final int f_C = 9;
   private static final int f_D = 10;
   private static final int f_E = 11;
   private static final int f_F = 12;
   private static final int f_G = 13;
   private static final int f_H = 14;
   private static final int f_I = 15;
   private static final int f_J = 16;
   private static final int f_K = 17;
   private static final int f_L = 18;
   private static final int f_M = 19;
   private static final int f_N = 20;
   private static final int f_O = 21;
   private static final int f_P = 22;
   private static final int f_Q = 23;
   private static final int f_R = 24;
   private static Reference2ByteOpenHashMap<Block> f_S;
   private static final int f_T = 8;
   private static final double f_U = 8.0;
   private static final int f_V = 1500;
   private static final int f_W = 1024;
   private static final double f_X = 16.0;
   private static final double f_Y = 64.0;
   private static StorageEsp f_Z;
   private static final AtomicBoolean f_aa = new AtomicBoolean();
   private static final ExecutorService f_ab = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "duelsenjoyer-storage-esp");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final ExecutorService f_ac = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "duelsenjoyer-storage-cluster");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private static final int f_ad = 48;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ae;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_af;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ag;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ah;
   private final List<com.duelsenjoyer.client.setting.Setting<Boolean>> f_ai = new ArrayList<>();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aj;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ak;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_al;
   private final List<com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor>> f_am = new ArrayList<>();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_an;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ao;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ap;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_aq;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ar;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_as;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_at;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_au;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_av;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aw;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ax;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ay;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_az;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aA;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aB;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_aC;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_aD;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_aE;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_aF;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aG;
   private final com.duelsenjoyer.client.setting.Setting<StorageEsp.I_g> f_aH;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aI;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aJ;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_aK;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aL;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_aM;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_aN;
   private final int[] f_aO = new int[13];
   private final float[] f_aP = new float[13];
   private final float[] f_aQ = new float[13];
   private final float[] f_aR = new float[13];
   private final int[] f_aS = new int[4];
   private ItemStack[] f_aT;
   private float f_aU;
   private float f_aV;
   private long f_aW;
   private String f_aX;
   private LongArrayList f_aY = new LongArrayList();
   private IntArrayList f_aZ = new IntArrayList();
   private final Map<String, StorageEsp.I_i> f_ba = new HashMap<>();
   private boolean f_bb;
   private volatile Map<String, StorageEsp.I_i> f_bc;
   private boolean f_bd;
   private boolean f_be;
   private long f_bf;
   private String f_bg;
   private StorageEsp.I_i f_bh;
   private ClientLevel f_bi;
   private final LongOpenHashSet f_bj = new LongOpenHashSet();
   private boolean f_bk = true;
   private long f_bl;
   private long f_bm;
   private int f_bn = 48;
   private final AtomicBoolean f_bo = new AtomicBoolean();
   private final ConcurrentLinkedQueue<StorageEsp.I_c> f_bp = new ConcurrentLinkedQueue<>();
   private List<StorageEsp.I_a> f_bq = new ArrayList<>();
   private List<StorageEsp.I_f> f_br = new ArrayList<>();
   private List<StorageEsp.I_b> f_bs = new ArrayList<>();
   private final Long2LongOpenHashMap f_bt = new Long2LongOpenHashMap();
   private int f_bu;
   private int f_bv;
   private LongOpenHashSet f_bw = new LongOpenHashSet();
   private final LongArrayFIFOQueue f_bx = new LongArrayFIFOQueue();
   private final LongOpenHashSet f_by = new LongOpenHashSet();
   private static final float[] f_bz = new float[]{0.0F, 1.0F, 0.5F, 1.55F, -0.55F, 0.25F, 0.8F, 1.25F, -0.3F};
   private static final float[] f_bA = new float[]{1.0F, 1.0F, 0.9F, 0.95F, 0.85F, 0.55F, 0.45F, 0.4F, 0.95F};
   private static final float[] f_bB = new float[]{1.0F, 0.92F, 0.75F, 1.0F, 0.85F, 0.82F, 0.95F, 0.7F, 0.9F};
   private static final int[] f_bC = new int[]{12, 0, 3, 2, 5, 0, 0, 0, 0, 0, 1, 2, 0};
   private static final float f_bD = 7.0F;
   private static final float f_bE = 16.0F;
   private static final float f_bF = 22.0F;
   private static final float f_bG = 8.0F;
   private static final float f_bH = 2.0F;

   public StorageEsp() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "storage-esp",
         "WindSMP Bypass",
         "Base finder: remembers every chest, shulker, barrel and other storage block your game has seen, groups them into bases and shows those from far away, even after the chunks unloaded."
      );
      this.chatFeedback = false;
      f_Z = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Containers");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Chunks");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Bases");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.settings.createGroup("Ignore generated structures");
      com.duelsenjoyer.client.setting.SettingGroup var6 = this.settings.createGroup("Colors");
      this.f_ae = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("render-distance")
            .title("Show distance (chunks)")
            .description("How far away remembered bases, containers and chunk marks are still drawn. Works for chunks that are no longer loaded.")
            .defaultValue(Integer.valueOf(32))
            .range(4, 64)
            .sliderRange(4, 64)
            .build()
      );
      this.f_af = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-containers")
            .title("Containers needed for a base")
            .description(
               "This many storage blocks close together (16 blocks) count as a base. Lower = more bases found, but more false alarms. Furnaces and dispensers do not count."
            )
            .defaultValue(Integer.valueOf(10))
            .range(2, 64)
            .sliderRange(2, 40)
            .onChanged(var1x -> this.f_bk = true)
            .build()
      );
      this.f_ag = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("stash-shulkers")
            .title("Shulkers per stash")
            .description(
               "A group of mostly shulker boxes counts as a \"Stash\" from this many shulkers on. Shulker boxes never generate naturally, so this also works inside generated structures."
            )
            .defaultValue(Integer.valueOf(2))
            .range(1, 16)
            .sliderRange(1, 16)
            .onChanged(var1x -> this.f_bk = true)
            .build()
      );
      this.f_ah = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("deep-below-y")
            .title("Keep storage below Y")
            .description(
               "Storage below this height stays remembered even when it is later no longer shown to you. It is only forgotten when you stand next to it and see that it is gone. Above this height it is forgotten as soon as the block is gone."
            )
            .defaultValue(Integer.valueOf(0))
            .range(-64, 320)
            .sliderRange(-64, 128)
            .build()
      );
      this.f_an = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("announce")
            .title("Announce new bases")
            .description("Big \"BASE FOUND!\" message on screen (with sound) when a base you did not know is discovered.")
            .defaultValue(true)
            .build()
      );
      this.f_ao = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("clear-cache")
            .title("Clear cache")
            .description("Click to forget everything this module remembered on this server and dimension (storage, bases, marked chunks).")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.w();
                  this.t().set(false);
               }
            })
            .build()
      );
      this.f_ap = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-containers")
            .title("Show single containers")
            .description("Clean outline with a soft fill around every remembered container, also far away and in unloaded chunks.")
            .defaultValue(true)
            .build()
      );
      this.f_aq = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("container-range")
            .title("Container distance")
            .description("Max distance in blocks for single containers (never more than the render distance).")
            .defaultValue(Integer.valueOf(512))
            .range(16, 1024)
            .sliderRange(16, 1024)
            .visible(() -> this.f_ap.get())
            .build()
      );
      this.f_ar = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("container-fill")
            .title("Fill opacity")
            .description("Opacity of the soft fill inside each container box in percent (0 = outline only).")
            .defaultValue(Integer.valueOf(12))
            .range(0, 60)
            .sliderRange(0, 60)
            .visible(() -> this.f_ap.get())
            .build()
      );
      this.f_as = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("tracers")
            .title("Tracers to containers")
            .description("Draws a line from your crosshair to every shown container.")
            .defaultValue(false)
            .visible(() -> this.f_ap.get())
            .build()
      );
      this.f_at = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("mark-chunks")
            .title("Mark storage chunks")
            .description(
               "Fills every chunk that ever held remembered storage with a square at the chosen height. The mark stays even when the storage disappears later; only Clear cache removes it."
            )
            .defaultValue(true)
            .build()
      );
      this.f_ak = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("mark-shulker-chunks")
            .title("Highlight shulker chunks")
            .description(
               "Every chunk that ever held a shulker box (any colour) gets a brighter square in the shulker colour, even when it is no base. Shulker boxes never generate naturally: very likely a stash. Also works with Mark storage chunks off."
            )
            .defaultValue(true)
            .build()
      );
      this.f_au = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("chunk-y")
            .title("Mark height (Y)")
            .description("Height of the chunk squares.")
            .defaultValue(Integer.valueOf(64))
            .range(-64, 320)
            .sliderRange(-64, 320)
            .visible(() -> this.f_at.get() || this.f_ak.get())
            .build()
      );
      this.f_av = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("chunk-opacity")
            .title("Chunk opacity")
            .description("Opacity of the chunk fill in percent.")
            .defaultValue(Integer.valueOf(22))
            .range(2, 80)
            .sliderRange(2, 80)
            .visible(() -> this.f_at.get() || this.f_ak.get())
            .build()
      );
      this.f_aw = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("chunk-outline")
            .title("Chunk outline")
            .description("Thin outline around every marked chunk.")
            .defaultValue(true)
            .visible(() -> this.f_at.get() || this.f_ak.get())
            .build()
      );
      this.f_ax = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("chunk-pulse")
            .title("Pulse")
            .description("Lets the chunk squares breathe softly. Chunks whose storage is gone are dimmer and stay still.")
            .defaultValue(true)
            .visible(() -> this.f_at.get() || this.f_ak.get())
            .build()
      );
      this.f_ay = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("base-pillar")
            .title("Light pillar")
            .description("Beacon-like light pillar and ground rings above every base.")
            .defaultValue(true)
            .build()
      );
      this.f_az = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("base-tracers").title("Tracers to bases").description("Draws a line from your crosshair to every base.").defaultValue(true).build()
      );
      String[][] var7 = new String[][]{
         {"trial-chambers-bases", "Trial chambers count as bases", "Chests, barrels and dispensers between tuff bricks, copper, trial spawners and vaults."},
         {"ancient-cities-bases", "Ancient cities count as bases", "Chests between sculk, shriekers and deepslate bricks."},
         {"strongholds-bases", "Strongholds count as bases", "Chests between end portal frames, infested or mossy and cracked stone bricks."},
         {"villages-bases", "Villages count as bases", "Chests and barrels near bells, dirt paths and job site blocks."},
         {"shipwrecks-bases", "Shipwrecks count as bases", "Chests in wooden wrecks under water."},
         {"nether-structures-bases", "Bastions and fortresses count as bases", "Chests between gilded or cracked blackstone bricks or nether brick fences."},
         {"dungeons-bases", "Dungeons count as bases", "Chests next to a spawner in mossy cobblestone."},
         {"end-cities-bases", "End cities count as bases", "Chests between purpur and end stone bricks."}
      };

      for (String[] var11 : var7) {
         this.f_ai
            .add(
               var5.add(
                  new com.duelsenjoyer.client.setting.BoolSetting.Builder()
                     .name(var11[0])
                     .title(var11[1])
                     .description(
                        "Off = a group of containers inside this generated structure is no base: no announcement, no base box or pillar and no chunk marks. "
                           + var11[2]
                     )
                     .defaultValue(false)
                     .onChanged(var1x -> this.f_bk = true)
                     .build()
               )
            );
      }

      this.f_aj = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-structure-containers")
            .title("Show structure containers")
            .description("Still shows the single containers of ignored structures (dimmer) when Show single containers is on.")
            .defaultValue(true)
            .build()
      );
      this.f_aA = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("match-theme")
            .title("Match Theme")
            .description("Containers, bases, tracers and labels use your GUI theme colours; every storage type gets its own shade of the theme. Off = the colours below.")
            .defaultValue(true)
            .build()
      );
      this.f_aB = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("theme-chunks")
            .title("Theme colour for chunks")
            .description("Also colours the chunk squares in the theme instead of the chunk colour.")
            .defaultValue(false)
            .visible(() -> this.f_aA.get())
            .build()
      );
      Object[][] var14 = new Object[][]{
         {"chest-color", "Chest colour", new int[]{255, 170, 60}},
         {"trapped-chest-color", "Trapped chest colour", new int[]{255, 80, 60}},
         {"ender-chest-color", "Ender chest colour", new int[]{20, 150, 140}},
         {"shulker-color", "Shulker box colour", new int[]{205, 110, 255}},
         {"barrel-color", "Barrel colour", new int[]{190, 130, 75}},
         {"hopper-color", "Hopper colour", new int[]{130, 150, 180}},
         {"dispenser-color", "Dispenser / dropper colour", new int[]{175, 175, 175}},
         {"furnace-color", "Furnace colour", new int[]{120, 120, 135}},
         {"crafter-color", "Crafter colour", new int[]{225, 140, 80}}
      };

      for (Object[] var12 : var14) {
         int[] var13 = (int[])var12[2];
         this.f_am
            .add(
               var6.add(
                  new com.duelsenjoyer.client.setting.ColorSetting.Builder()
                     .name((String)var12[0])
                     .title((String)var12[1])
                     .description("Box and tracer colour of this storage type (shulker colour also for shulker chunks).")
                     .defaultValue(var13[0], var13[1], var13[2], 255)
                     .visible(() -> !this.f_aA.get())
                     .build()
               )
            );
      }

      this.f_aC = var6.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("base-color")
            .title("Base colour")
            .description("Colour of base box, light pillar, rings and label.")
            .defaultValue(139, 92, 246, 255)
            .visible(() -> !this.f_aA.get())
            .build()
      );
      this.f_aD = var6.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("tracer-color")
            .title("Tracer colour")
            .description("Colour of the tracer lines to bases (container tracers use the type colour).")
            .defaultValue(255, 255, 255, 255)
            .visible(() -> !this.f_aA.get())
            .build()
      );
      this.f_aE = var6.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tracer-opacity")
            .title("Tracer opacity")
            .description("Opacity of the tracer lines in percent.")
            .defaultValue(Integer.valueOf(55))
            .range(5, 100)
            .sliderRange(5, 100)
            .build()
      );
      this.f_aF = var6.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("chunk-color")
            .title("Chunk colour")
            .description("Fill and outline colour of the marked chunks.")
            .defaultValue(255, 40, 40, 255)
            .visible(() -> !this.f_aA.get() || !this.f_aB.get())
            .build()
      );
      com.duelsenjoyer.client.setting.SettingGroup var16 = this.settings.createGroup("Summary HUD");
      this.f_aG = var16.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("summary-hud")
            .title("Summary HUD")
            .description("Small glass panel with an icon and a count for every kind of storage around you. Move it in the HUD editor.")
            .defaultValue(true)
            .build()
      );
      this.f_aH = var16.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("scope"))
                        .title("Scope"))
                     .description("Nearby = all remembered storage within the render distance. Nearest Base = only the storage of the closest base."))
                  .defaultValue(StorageEsp.I_g.Nearby))
               .visible(() -> this.f_aG.get()))
            .build()
      );
      this.f_aI = var16.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-extras")
            .title("Show extras")
            .description("Also counts spawners, beds and brewing stands in the loaded chunks (live, not remembered).")
            .defaultValue(true)
            .visible(() -> this.f_aG.get())
            .build()
      );
      this.f_aJ = var16.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-base-line")
            .title("Nearest base line")
            .description("Small second line with distance and direction of the nearest base.")
            .defaultValue(true)
            .visible(() -> this.f_aG.get())
            .build()
      );
      this.f_al = var16.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("summary-type-colors")
            .title("Type colour accents")
            .description("Small line in the storage type colour under every icon.")
            .defaultValue(true)
            .visible(() -> this.f_aG.get())
            .build()
      );
      this.f_aK = var16.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("scale")
            .title("Scale")
            .description("Size of the summary panel in percent.")
            .defaultValue(Integer.valueOf(100))
            .range(50, 200)
            .sliderRange(50, 150)
            .visible(() -> this.f_aG.get())
            .build()
      );
      this.f_aL = var16.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-hud-editor")
            .title("Open HUD Editor")
            .description("Click to open the HUD editor and drag the panel anywhere.")
            .defaultValue(false)
            .visible(() -> this.f_aG.get())
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.u().set(false);
                     if (this.mc.player != null) {
                        this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.HudEditorScreen());
                     }
                  });
               }
            })
            .build()
      );
      this.f_aM = var16.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("position-x")
            .description("Horizontal anchor in percent of the screen (left third: grows right, middle: centred, right third: grows left).")
            .defaultValue(Double.valueOf(50.0))
            .range(0.0, 100.0)
            .sliderRange(0.0, 100.0)
            .decimalPlaces(1)
            .visible(() -> this.f_aG.get())
            .build()
      );
      this.f_aN = var16.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("position-y")
            .description("Vertical anchor in percent of the screen (top half: grows down, bottom half: grows up).")
            .defaultValue(Double.valueOf(7.5))
            .range(0.0, 100.0)
            .sliderRange(0.0, 100.0)
            .decimalPlaces(1)
            .visible(() -> this.f_aG.get())
            .build()
      );
      com.duelsenjoyer.client.gui.HudEditorScreen.a(this);
      if (f_aa.compareAndSet(false, true)) {
         ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1x) -> {
            StorageEsp var2x = f_Z;
            if (var2x != null && var2x.isActive()) {
               try {
                  var2x.a(var0, var1x);
               } catch (Throwable var4x) {
                  f_r.debug("chunk capture failed", var4x);
               }
            }
         });
      }
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> t() {
      return this.f_ao;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> u() {
      return this.f_aL;
   }

   @Override
   public void onActivate() {
      this.F();
      this.f_bu = 0;
      this.f_bv = 0;
      this.f_bk = true;
   }

   @Override
   public void onDeactivate() {
      this.b(true);
      this.x();
      this.f_bi = null;
      this.f_bg = null;
      this.f_bh = null;
      this.v();
   }

   private void v() {
      Arrays.fill(this.f_aO, 0);
      Arrays.fill(this.f_aP, 0.0F);
      Arrays.fill(this.f_aQ, 0.0F);
      Arrays.fill(this.f_aR, 0.0F);
      this.f_aU = 0.0F;
      this.f_aV = 0.0F;
      this.f_aX = null;
      this.f_aY = new LongArrayList();
      this.f_aZ = new IntArrayList();
   }

   private void w() {
      if (this.f_bh != null) {
         this.f_bh.f_a.clear();
         this.f_bh.f_b.clear();
         this.f_bh.f_c.clear();
         this.f_bh.f_d.clear();
         this.f_bh.f_e.clear();
         this.f_bj.clear();
         this.x();
         this.f_be = true;
         this.f_bk = true;
      }
   }

   private void x() {
      this.f_bq = new ArrayList<>();
      this.f_br = new ArrayList<>();
      this.f_bs = new ArrayList<>();
      this.f_bw = new LongOpenHashSet();
      this.f_bt.clear();
      this.f_bx.clear();
      this.f_by.clear();
   }

   private void a(ClientLevel var1, LevelChunk var2) {
      if (this.b(var1)) {
         this.a(var1, var2, true);
         long var3 = var2.getPos().pack();
         if (this.f_bn > 0 && this.f_by.contains(var3)) {
            Long2ByteOpenHashMap var5 = (Long2ByteOpenHashMap)this.f_bh.f_a.get(var3);
            if (var5 != null && !var5.isEmpty()) {
               this.f_by.remove(var3);
               this.f_bn = this.f_bn - this.a(var3, var2, var5);
            }
         }
      }
   }

   private void a(ClientLevel var1, LevelChunk var2, boolean var3) {
      long var4 = var2.getPos().pack();
      Long2ByteOpenHashMap var6 = (Long2ByteOpenHashMap)this.f_bh.f_a.get(var4);
      boolean var7 = false;

      for (BlockEntity var9 : var2.getBlockEntities().values()) {
         if (!var9.isRemoved()) {
            BlockPos var10 = var9.getBlockPos();
            StorageEsp.I_e var11 = b(var2.getBlockState(var10));
            if (var11 != null) {
               if (var6 == null) {
                  var6 = new Long2ByteOpenHashMap();
                  this.f_bh.f_a.put(var4, var6);
               }

               var7 |= this.a(var6, var10.asLong(), var11);
            }
         }
      }

      if (var3) {
         LevelChunkSection[] var18 = var2.getSections();
         int var19 = var2.getPos().getMinBlockX();
         int var20 = var2.getPos().getMinBlockZ();

         for (int var21 = 0; var21 < var18.length; var21++) {
            LevelChunkSection var12 = var18[var21];
            if (var12 != null && !var12.hasOnlyAir() && var12.maybeHas(StorageEsp::a)) {
               int var13 = var2.getSectionYFromSectionIndex(var21) << 4;

               for (int var14 = 0; var14 < 16; var14++) {
                  for (int var15 = 0; var15 < 16; var15++) {
                     for (int var16 = 0; var16 < 16; var16++) {
                        StorageEsp.I_e var17 = b(var12.getBlockState(var16, var14, var15));
                        if (var17 != null) {
                           if (var6 == null) {
                              var6 = new Long2ByteOpenHashMap();
                              this.f_bh.f_a.put(var4, var6);
                           }

                           var7 |= this.a(var6, BlockPos.asLong(var19 + var16, var13 + var14, var20 + var15), var17);
                        }
                     }
                  }
               }
            }
         }
      }

      if (var6 != null) {
         if (!var6.isEmpty() && this.f_bh.f_c.add(var4)) {
            this.f_be = true;
         }

         var7 |= this.a(var1, var2, var6);
         if (var6.isEmpty()) {
            this.f_bh.f_a.remove(var4);
         } else {
            if (var6.containsValue((byte)StorageEsp.I_e.SHULKER.ordinal()) && this.f_bh.f_d.add(var4)) {
               this.f_be = true;
            }

            if ((var3 || !this.f_bh.f_e.containsKey(var4)) && this.f_by.add(var4)) {
               this.f_bx.enqueue(var4);
            }
         }
      }

      if (var7) {
         this.f_be = true;
         this.f_bk = true;
      }
   }

   private boolean a(Long2ByteOpenHashMap var1, long var2, StorageEsp.I_e var4) {
      byte var5 = (byte)var4.ordinal();
      if (var1.containsKey(var2)) {
         if (var1.get(var2) == var5) {
            return false;
         }

         var1.put(var2, var5);
         return true;
      } else {
         var1.put(var2, var5);
         this.f_bj.add(var2);
         return true;
      }
   }

   private boolean a(ClientLevel var1, LevelChunk var2, Long2ByteOpenHashMap var3) {
      boolean var4 = false;
      int var5 = this.f_ah.get();
      Vec3 var6 = this.mc.player != null ? this.mc.player.getEyePosition() : null;
      MutableBlockPos var7 = new MutableBlockPos();
      ObjectIterator var8 = var3.long2ByteEntrySet().iterator();

      while (var8.hasNext()) {
         Entry var9 = (Entry)var8.next();
         long var10 = var9.getLongKey();
         var7.set(BlockPos.getX(var10), BlockPos.getY(var10), BlockPos.getZ(var10));
         BlockState var12 = var2.getBlockState(var7);
         StorageEsp.I_e var13 = b(var12);
         if (var13 != null) {
            if (var9.getByteValue() != (byte)var13.ordinal()) {
               var9.setValue((byte)var13.ordinal());
               var4 = true;
            }
         } else if (var7.getY() >= var5 || this.a(var1, var6, var7)) {
            var8.remove();
            this.f_bj.remove(var10);
            var4 = true;
         }
      }

      return var4;
   }

   private boolean a(ClientLevel var1, Vec3 var2, BlockPos var3) {
      if (var2 == null) {
         return false;
      }

      Vec3 var4 = Vec3.atCenterOf(var3);
      if (var2.distanceToSqr(var4) > 64.0) {
         return false;
      }

      BlockHitResult var5 = var1.clip(new ClipContext(var2, var4, net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, this.mc.player));
      return var5.getType() == Type.MISS || var5.getBlockPos().equals(var3);
   }

   private static boolean a(BlockState var0) {
      return b(var0) != null;
   }

   private static StorageEsp.I_e b(BlockState var0) {
      Block var1 = var0.getBlock();
      if (var1 == Blocks.TRAPPED_CHEST) {
         return StorageEsp.I_e.TRAPPED_CHEST;
      } else if (var1 instanceof ChestBlock) {
         return StorageEsp.I_e.CHEST;
      } else if (var1 == Blocks.ENDER_CHEST) {
         return StorageEsp.I_e.ENDER_CHEST;
      } else if (var1 instanceof ShulkerBoxBlock) {
         return StorageEsp.I_e.SHULKER;
      } else if (var1 == Blocks.BARREL) {
         return StorageEsp.I_e.BARREL;
      } else if (var1 == Blocks.HOPPER) {
         return StorageEsp.I_e.HOPPER;
      } else if (var1 == Blocks.DROPPER) {
         return StorageEsp.I_e.DROPPER;
      } else if (var1 == Blocks.DISPENSER) {
         return StorageEsp.I_e.DISPENSER;
      } else if (var1 instanceof AbstractFurnaceBlock) {
         return StorageEsp.I_e.FURNACE;
      } else {
         return var1 == Blocks.CRAFTER ? StorageEsp.I_e.CRAFTER : null;
      }
   }

   private static Reference2ByteOpenHashMap<Block> y() {
      if (f_S != null) {
         return f_S;
      }

      Reference2ByteOpenHashMap var0 = new Reference2ByteOpenHashMap();
      String[] var1 = new String[]{"oak_", "spruce_", "birch_", "jungle_", "acacia_", "dark_oak_", "mangrove_"};

      for (Block var3 : BuiltInRegistries.BLOCK) {
         Identifier var4 = BuiltInRegistries.BLOCK.getKey(var3);
         if ("minecraft".equals(var4.getNamespace())) {
            String var5 = var4.getPath();
            byte var6 = -1;
            if (var5.equals("trial_spawner") || var5.equals("vault")) {
               var6 = 0;
            } else if (!var5.contains("tuff_brick") && !var5.startsWith("chiseled_tuff") && !var5.startsWith("polished_tuff")) {
               if (!var5.contains("copper")
                  || var5.contains("chest")
                  || var5.contains("golem")
                  || !var5.startsWith("waxed_") && !var5.contains("copper_grate") && !var5.contains("copper_bulb")) {
                  if (var5.equals("decorated_pot")) {
                     var6 = 2;
                  } else if (var5.equals("sculk_shrieker") || var5.equals("reinforced_deepslate")) {
                     var6 = 3;
                  } else if (var5.startsWith("sculk")) {
                     var6 = 4;
                  } else if (var5.contains("deepslate_brick") || var5.contains("deepslate_tile") || var5.equals("chiseled_deepslate")) {
                     var6 = 5;
                  } else if (!var5.equals("end_portal_frame") && (!var5.startsWith("infested_") || !var5.contains("stone_bricks"))) {
                     if (var5.startsWith("mossy_stone_brick")) {
                        var6 = 8;
                     } else if (var5.equals("cracked_stone_bricks")) {
                        var6 = 9;
                     } else if (var5.startsWith("stone_brick")) {
                        var6 = 7;
                     } else if (var5.equals("bell")) {
                        var6 = 10;
                     } else if (var5.equals("dirt_path")) {
                        var6 = 11;
                     } else if (var5.equals("composter")
                        || var5.equals("smithing_table")
                        || var5.equals("cartography_table")
                        || var5.equals("fletching_table")
                        || var5.equals("stonecutter")
                        || var5.equals("loom")
                        || var5.equals("grindstone")
                        || var5.equals("lectern")
                        || var5.equals("hay_block")) {
                        var6 = 12;
                     } else if (var5.equals("water")) {
                        var6 = 13;
                     } else if (var5.equals("gilded_blackstone")) {
                        var6 = 15;
                     } else if (var5.equals("cracked_polished_blackstone_bricks")) {
                        var6 = 17;
                     } else if (var5.startsWith("polished_blackstone_brick")) {
                        var6 = 16;
                     } else if (var5.equals("nether_brick_fence")) {
                        var6 = 19;
                     } else if (var5.startsWith("nether_brick")) {
                        var6 = 18;
                     } else if (var5.equals("spawner")) {
                        var6 = 20;
                     } else if (var5.startsWith("mossy_cobblestone")) {
                        var6 = 21;
                     } else if (var5.startsWith("purpur_")) {
                        var6 = 22;
                     } else if (var5.startsWith("end_stone_brick")) {
                        var6 = 23;
                     } else {
                        for (String var10 : var1) {
                           if (var5.startsWith(var10)
                                 && (
                                    var5.endsWith("_planks")
                                       || var5.endsWith("_log")
                                       || var5.endsWith("_wood")
                                       || var5.endsWith("_stairs")
                                       || var5.endsWith("_slab")
                                       || var5.endsWith("_fence")
                                       || var5.endsWith("_trapdoor")
                                 )
                              || var5.startsWith("stripped_" + var10)) {
                              var6 = 14;
                              break;
                           }
                        }
                     }
                  } else {
                     var6 = 6;
                  }
               } else {
                  var6 = 2;
               }
            } else {
               var6 = 1;
            }

            if (var6 >= 0) {
               var0.put(var3, (byte)(var6 + 1));
            }
         }
      }

      f_S = var0;
      return var0;
   }

   private static boolean c(BlockState var0) {
      return f_S.getByte(var0.getBlock()) != 0;
   }

   private void a(ClientLevel var1) {
      int var2 = Math.min(96, 16 + this.f_bx.size() / 2);

      while (var2 > 0 && !this.f_bx.isEmpty()) {
         long var3 = this.f_bx.dequeueLong();
         if (this.f_by.remove(var3)) {
            Long2ByteOpenHashMap var5 = (Long2ByteOpenHashMap)this.f_bh.f_a.get(var3);
            LevelChunk var6 = var1.getChunkSource().getChunk(ChunkPos.getX(var3), ChunkPos.getZ(var3), ChunkStatus.FULL, false);
            if (var5 != null && !var5.isEmpty() && var6 != null) {
               var2 -= this.a(var3, var6, var5);
            }
         }
      }
   }

   private int a(long var1, LevelChunk var3, Long2ByteOpenHashMap var4) {
      y();
      LevelChunkSection[] var5 = var3.getSections();
      boolean[] var6 = new boolean[var5.length];
      LongIterator var7 = var4.keySet().iterator();

      while (var7.hasNext()) {
         long var8 = (Long)var7.next();
         int var10 = var3.getSectionIndex(BlockPos.getY(var8));

         for (int var11 = -1; var11 <= 1; var11++) {
            if (var10 + var11 >= 0 && var10 + var11 < var5.length) {
               var6[var10 + var11] = true;
            }
         }
      }

      int[] var15 = new int[24];
      int var16 = 0;

      for (int var9 = 0; var9 < var5.length; var9++) {
         LevelChunkSection var18 = var5[var9];
         if (var6[var9] && var18 != null && !var18.hasOnlyAir() && var18.maybeHas(StorageEsp::c)) {
            var16++;

            for (int var20 = 0; var20 < 16; var20++) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     byte var14 = f_S.getByte(var18.getBlockState(var13, var20, var12).getBlock());
                     if (var14 != 0) {
                        var15[var14 - 1]++;
                     }
                  }
               }
            }
         }
      }

      int var17 = a(var15);
      int var19 = this.f_bh.f_e.containsKey(var1) ? this.f_bh.f_e.get(var1) : -1;
      if (var19 != var17) {
         this.f_bh.f_e.put(var1, var17);
         this.f_be = true;
         this.f_bk = true;
      }

      return Math.max(1, var16);
   }

   private static int a(int[] var0) {
      int var1 = 0;
      if (var0[0] > 0 || var0[1] >= 24 && var0[2] >= 2 || var0[1] >= 128) {
         var1 |= 1 << StorageEsp.I_h.TRIAL.ordinal();
      }

      if (var0[3] > 0 || var0[4] >= 6 && var0[5] >= 24) {
         var1 |= 1 << StorageEsp.I_h.ANCIENT_CITY.ordinal();
      }

      if (var0[6] > 0 || var0[8] >= 4 && var0[9] >= 4 && var0[7] + var0[8] + var0[9] >= 48) {
         var1 |= 1 << StorageEsp.I_h.STRONGHOLD.ordinal();
      }

      if (var0[10] > 0 && var0[11] >= 2 || var0[11] >= 4 && var0[12] > 0) {
         var1 |= 1 << StorageEsp.I_h.VILLAGE.ordinal();
      }

      if (var0[13] >= 400 && var0[14] >= 24) {
         var1 |= 1 << StorageEsp.I_h.SHIPWRECK.ordinal();
      }

      if (var0[15] > 0 || var0[17] >= 3 && var0[16] >= 24 || var0[18] >= 48 && var0[19] >= 2) {
         var1 |= 1 << StorageEsp.I_h.NETHER.ordinal();
      }

      if (var0[20] > 0 && var0[21] >= 4) {
         var1 |= 1 << StorageEsp.I_h.DUNGEON.ordinal();
      }

      if (var0[22] >= 48 && var0[23] >= 8) {
         var1 |= 1 << StorageEsp.I_h.END_CITY.ordinal();
      }

      return var1;
   }

   private int z() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.f_ai.size(); var2++) {
         if (!this.f_ai.get(var2).get()) {
            var1 |= 1 << var2;
         }
      }

      return var1;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         this.G();
         if (this.b(var2)) {
            long var3 = System.currentTimeMillis();
            this.f_bn = 48;
            if (--this.f_bu <= 0) {
               this.f_bu = 10;
               int var5 = this.mc.player.getBlockX() >> 4;
               int var6 = this.mc.player.getBlockZ() >> 4;
               int var7 = this.mc.options.getEffectiveRenderDistance() + 1;
               boolean var8 = this.f_aG.get() && this.f_aI.get();
               LongArrayList var9 = var8 ? new LongArrayList() : null;
               IntArrayList var10 = var8 ? new IntArrayList() : null;

               for (int var11 = -var7; var11 <= var7; var11++) {
                  for (int var12 = -var7; var12 <= var7; var12++) {
                     LevelChunk var13 = var2.getChunkSource().getChunk(var5 + var11, var6 + var12, ChunkStatus.FULL, false);
                     if (var13 != null) {
                        this.a(var2, var13, false);
                        if (var8) {
                           a(var13, var9, var10);
                        }
                     }
                  }
               }

               this.f_aY = var8 ? var9 : new LongArrayList();
               this.f_aZ = var8 ? var10 : new IntArrayList();
            }

            this.a(var2);

            StorageEsp.I_c var14;
            while ((var14 = this.f_bp.poll()) != null) {
               if (var14.a.equals(this.f_bg)) {
                  this.a(var14, var3);
               }
            }

            if (this.f_bk && this.f_bm == 0L) {
               this.f_bm = var3;
            }

            if (this.f_bk && !this.f_bo.get() && var3 - this.f_bl > 200L && var3 - this.f_bm > 50L && (this.f_bx.isEmpty() || var3 - this.f_bm > 1500L)) {
               this.a(var3);
            }

            if (--this.f_bv <= 0) {
               this.f_bv = 10;
               this.C();
               this.c(var2);
            }

            if (this.f_be && var3 - this.f_bf > 15000L) {
               this.b(false);
            }
         }
      }
   }

   private boolean b(ClientLevel var1) {
      this.F();
      if (!this.f_bd) {
         this.G();
         if (!this.f_bd) {
            return false;
         }
      }

      if (var1 != this.f_bi || this.f_bh == null) {
         this.f_bi = var1;
         String var2 = com.duelsenjoyer.client.util.EntityUtil.e();
         this.f_bg = var2 + "|" + var1.dimension().identifier();
         com.duelsenjoyer.client.util.EntityUtil.a(this.f_ba, this.f_bg);
         this.f_bh = this.f_ba.computeIfAbsent(this.f_bg, var0 -> new StorageEsp.I_i());
         this.x();
         this.f_bj.clear();
         this.f_bk = true;
      }

      return true;
   }

   private double A() {
      return Math.min(this.f_aq.get().intValue(), this.f_ae.get().intValue() * 16.0);
   }

   private void B() {
      boolean var1 = this.f_at.get();
      boolean var2 = this.f_ak.get();
      if ((var1 || var2) && this.f_bh != null && (!this.f_bh.f_c.isEmpty() || !this.f_bh.f_d.isEmpty())) {
         int var3 = this.mc.player.getBlockX() >> 4;
         int var4 = this.mc.player.getBlockZ() >> 4;
         int var5 = this.f_ae.get();
         int var6 = this.z();
         byte var7 = (byte)StorageEsp.I_e.SHULKER.ordinal();
         ArrayList<StorageEsp.I_b> var8 = new ArrayList<>();
         if (var2) {
            LongIterator var9 = this.f_bh.f_d.iterator();

            while (var9.hasNext()) {
               long var10 = var9.nextLong();
               int var12 = ChunkPos.getX(var10);
               int var13 = ChunkPos.getZ(var10);
               if (Math.abs(var12 - var3) <= var5 && Math.abs(var13 - var4) <= var5) {
                  Long2ByteOpenHashMap var14 = (Long2ByteOpenHashMap)this.f_bh.f_a.get(var10);
                  var8.add(new StorageEsp.I_b(var12, var13, var14 == null || !var14.containsValue(var7), var10, true));
               }
            }
         }

         if (var1) {
            LongIterator var15 = this.f_bh.f_c.iterator();

            while (var15.hasNext()) {
               long var16 = var15.nextLong();
               int var17 = ChunkPos.getX(var16);
               int var18 = ChunkPos.getZ(var16);
               if (Math.abs(var17 - var3) <= var5
                  && Math.abs(var18 - var4) <= var5
                  && (!var2 || !this.f_bh.f_d.contains(var16))
                  && (this.f_bh.f_e.get(var16) & var6) == 0) {
                  var8.add(new StorageEsp.I_b(var17, var18, !this.f_bh.f_a.containsKey(var16), var16, false));
               }
            }
         }

         if (var8.size() > 1500) {
            var8.sort((var2x, var3x) -> Integer.compare(a(var2x.a - var3) + a(var2x.b - var4), a(var3x.a - var3) + a(var3x.b - var4)));
            var8 = new ArrayList(var8.subList(0, 1500));
         }

         this.f_bs = var8;
      } else {
         if (!this.f_bs.isEmpty()) {
            this.f_bs = new ArrayList<>();
         }
      }
   }

   private static int a(int var0) {
      return var0 * var0;
   }

   private void C() {
      this.B();
      if (this.f_ap.get() && this.f_bh != null) {
         Vec3 var1 = this.mc.player.getEyePosition();
         int var2 = this.mc.player.getBlockX() >> 4;
         int var3 = this.mc.player.getBlockZ() >> 4;
         double var4 = this.A();
         int var6 = (int)Math.ceil(var4 / 16.0);
         ArrayList<StorageEsp.I_f> var7 = new ArrayList<>();
         double var8 = var4 * var4;
         LongOpenHashSet var10 = this.f_bw;
         boolean var11 = this.f_aj.get();

         for (int var12 = -var6; var12 <= var6; var12++) {
            for (int var13 = -var6; var13 <= var6; var13++) {
               Long2ByteOpenHashMap var14 = (Long2ByteOpenHashMap)this.f_bh.f_a.get(ChunkPos.pack(var2 + var12, var3 + var13));
               if (var14 != null) {
                  ObjectIterator var15 = var14.long2ByteEntrySet().iterator();

                  while (var15.hasNext()) {
                     Entry var16 = (Entry)var15.next();
                     long var17 = var16.getLongKey();
                     int var19 = BlockPos.getX(var17);
                     int var20 = BlockPos.getY(var17);
                     int var21 = BlockPos.getZ(var17);
                     double var22 = a(var19 + 0.5 - var1.x) + a(var20 + 0.5 - var1.y) + a(var21 + 0.5 - var1.z);
                     if (var22 <= var8) {
                        boolean var24 = var10.contains(var17);
                        if (!var24 || var11) {
                           byte var25 = var16.getByteValue();
                           StorageEsp.I_e var26 = var25 >= 0 && var25 < StorageEsp.I_e.VALUES.length ? StorageEsp.I_e.VALUES[var25] : StorageEsp.I_e.CHEST;
                           double var27 = var26 != StorageEsp.I_e.CHEST && var26 != StorageEsp.I_e.TRAPPED_CHEST && var26 != StorageEsp.I_e.ENDER_CHEST ? 0.0 : 0.0625;
                           var7.add(
                              new StorageEsp.I_f(
                                 new AABB(var19 + var27, var20, var21 + var27, var19 + 1 - var27, var20 + 1 - var27 * 2.0, var21 + 1 - var27),
                                 new Vec3(var19 + 0.5, var20 + 0.5, var21 + 0.5),
                                 var26,
                                 var22,
                                 var24
                              )
                           );
                        }
                     }
                  }
               }
            }
         }

         var7.sort((var0, var1x) -> Double.compare(var0.d, var1x.d));
         this.f_br = var7.size() > 1024 ? new ArrayList<>(var7.subList(0, 1024)) : var7;
      } else {
         if (!this.f_br.isEmpty()) {
            this.f_br = new ArrayList<>();
         }
      }
   }

   private void a(long var1) {
      if (this.f_bh != null) {
         int var3 = 0;
         ObjectIterator var4 = this.f_bh.f_a.values().iterator();

         while (var4.hasNext()) {
            Long2ByteOpenHashMap var5 = (Long2ByteOpenHashMap)var4.next();
            var3 += var5.size();
         }

         long[] var21 = new long[var3];
         byte[] var22 = new byte[var3];
         boolean[] var6 = new boolean[var3];
         int[] var7 = new int[var3];
         int[] var8 = new int[var3];
         int var9 = 0;
         Long2IntOpenHashMap var10 = this.f_bh.f_e;
         ObjectIterator var11 = this.f_bh.f_a.long2ObjectEntrySet().iterator();

         while (var11.hasNext()) {
            it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var12 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var11.next();
            long var13 = var12.getLongKey();
            int var15 = ChunkPos.getX(var13);
            int var16 = ChunkPos.getZ(var13);
            int var17 = var10.get(var13);
            int var18 = 0;

            for (int var19 = -1; var19 <= 1; var19++) {
               for (int var20 = -1; var20 <= 1; var20++) {
                  if (var19 != 0 || var20 != 0) {
                     var18 |= var10.get(ChunkPos.pack(var15 + var19, var16 + var20));
                  }
               }
            }

            for (ObjectIterator var26 = ((Long2ByteOpenHashMap)var12.getValue()).long2ByteEntrySet().iterator(); var26.hasNext(); var9++) {
               Entry var27 = (Entry)var26.next();
               var21[var9] = var27.getLongKey();
               var22[var9] = var27.getByteValue();
               var6[var9] = this.f_bj.contains(var27.getLongKey());
               var7[var9] = var17;
               var8[var9] = var18;
            }
         }

         String var23 = this.f_bg;
         int var24 = this.f_af.get();
         int var25 = this.f_ag.get();
         int var14 = this.z();
         this.f_bk = false;
         this.f_bm = 0L;
         this.f_bl = var1;
         this.f_bo.set(true);
         f_ac.execute(() -> {
            try {
               LongOpenHashSet var10x = new LongOpenHashSet();
               List var11x = a(var21, var22, var6, var7, var8, var24, var25, var14, var10x);
               this.f_bp.add(new StorageEsp.I_c(var23, var11x, var10x));
            } catch (Throwable var15x) {
               f_r.warn("clustering failed", var15x);
            } finally {
               this.f_bo.set(false);
            }
         });
      }
   }

   private static List<StorageEsp.I_a> a(long[] var0, byte[] var1, boolean[] var2, int[] var3, int[] var4, int var5, int var6, int var7, LongOpenHashSet var8) {
      int var9 = var0.length;
      int[] var10 = new int[var9];
      Long2ObjectOpenHashMap var11 = new Long2ObjectOpenHashMap();

      for (int var12 = 0; var12 < var9; var12++) {
         var10[var12] = var12;
         long var13 = var0[var12];
         long var15 = a(BlockPos.getX(var13) >> 4, BlockPos.getY(var13) >> 4, BlockPos.getZ(var13) >> 4);
         ((LongArrayList)var11.computeIfAbsent(var15, var0x -> new LongArrayList())).add(var12);
      }

      double var36 = 256.0;

      for (int var14 = 0; var14 < var9; var14++) {
         long var38 = var0[var14];
         int var17 = BlockPos.getX(var38);
         int var18 = BlockPos.getY(var38);
         int var19 = BlockPos.getZ(var38);
         int var20 = var17 >> 4;
         int var21 = var18 >> 4;
         int var22 = var19 >> 4;

         for (int var23 = -1; var23 <= 1; var23++) {
            for (int var24 = -1; var24 <= 1; var24++) {
               for (int var25 = -1; var25 <= 1; var25++) {
                  LongArrayList var26 = (LongArrayList)var11.get(a(var20 + var23, var21 + var24, var22 + var25));
                  if (var26 != null) {
                     int var27 = 0;

                     for (int var28 = var26.size(); var27 < var28; var27++) {
                        int var29 = (int)var26.getLong(var27);
                        if (var29 > var14) {
                           long var30 = var0[var29];
                           double var32 = a((double)(BlockPos.getX(var30) - var17))
                              + a((double)(BlockPos.getY(var30) - var18))
                              + a((double)(BlockPos.getZ(var30) - var19));
                           if (var32 <= var36) {
                              int var34 = a(var10, var14);
                              int var35 = a(var10, var29);
                              if (var34 != var35) {
                                 var10[var34] = var35;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      int var37 = StorageEsp.I_h.VALUES.length;
      Long2IntOpenHashMap var39 = new Long2IntOpenHashMap();
      var39.defaultReturnValue(-1);
      int[] var16 = new int[var9];
      ArrayList var40 = new ArrayList();
      byte var41 = (byte)StorageEsp.I_e.SHULKER.ordinal();

      for (int var42 = 0; var42 < var9; var42++) {
         int var44 = a(var10, var42);
         int var46 = var39.get(var44);
         if (var46 < 0) {
            var46 = var40.size();
            var39.put(var44, var46);
            double[] var49 = new double[13 + var37];
            var49[5] = var49[6] = var49[7] = 1.0E9;
            var49[8] = var49[9] = var49[10] = -1.0E9;
            var40.add(var49);
         }

         var16[var42] = var46;
         double[] var50 = (double[])var40.get(var46);
         long var52 = var0[var42];
         int var55 = BlockPos.getX(var52);
         int var56 = BlockPos.getY(var52);
         int var59 = BlockPos.getZ(var52);
         var50[0] += var55 + 0.5;
         var50[1] += var56 + 0.5;
         var50[2] += var59 + 0.5;
         var50[3]++;
         byte var61 = var1[var42];
         if (var61 >= 0 && var61 < StorageEsp.I_e.VALUES.length && StorageEsp.I_e.VALUES[var61].strong) {
            var50[4]++;
         }

         var50[5] = Math.min(var50[5], var55);
         var50[6] = Math.min(var50[6], var56);
         var50[7] = Math.min(var50[7], var59);
         var50[8] = Math.max(var50[8], var55 + 1);
         var50[9] = Math.max(var50[9], var56 + 1);
         var50[10] = Math.max(var50[10], var59 + 1);
         if (var2[var42]) {
            var50[11] = 1.0;
         }

         if (var1[var42] == var41) {
            var50[12]++;
         }

         int var63 = var3[var42];
         int var64 = var4[var42];
         if ((var63 | var64) != 0) {
            for (int var31 = 0; var31 < var37; var31++) {
               int var65 = 1 << var31;
               var50[13 + var31] = var50[13 + var31] + ((var63 & var65) != 0 ? 1.0 : ((var64 & var65) != 0 ? 0.5 : 0.0));
            }
         }
      }

      ArrayList var43 = new ArrayList();
      boolean[] var45 = new boolean[var40.size()];

      for (int var47 = 0; var47 < var40.size(); var47++) {
         double[] var51 = (double[])var40.get(var47);
         int var53 = -1;
         double var54 = 0.0;

         for (int var57 = 0; var57 < var37; var57++) {
            if (var51[13 + var57] > var54) {
               var54 = var51[13 + var57];
               var53 = var57;
            }
         }

         if (var54 < var51[3] * 0.5) {
            var53 = -1;
         }

         boolean var58 = var51[12] >= var6 && var51[12] * 2.0 >= var51[3];
         boolean var60 = var51[4] >= var5;
         if (var53 >= 0 && (var7 & 1 << var53) != 0) {
            if (!(var51[12] >= var6)) {
               var45[var47] = true;
               continue;
            }

            var60 = false;
            var58 = true;
            var53 = -1;
         }

         if (var60 || var58) {
            Vec3 var62 = new Vec3(var51[0] / var51[3], var51[1] / var51[3], var51[2] / var51[3]);
            var43.add(new StorageEsp.I_a(var62, new AABB(var51[5], var51[6], var51[7], var51[8], var51[9], var51[10]), var51[11] > 0.0, !var60, var53));
         }
      }

      for (int var48 = 0; var48 < var9; var48++) {
         if (var45[var16[var48]]) {
            var8.add(var0[var48]);
         }
      }

      return var43;
   }

   private static long a(int var0, int var1, int var2) {
      return (long)(var0 & 4194303) << 42 | (long)(var1 & 1048575) << 22 | var2 & 4194303;
   }

   private static int a(int[] var0, int var1) {
      while (var0[var1] != var1) {
         var0[var1] = var0[var0[var1]];
         var1 = var0[var1];
      }

      return var1;
   }

   private void a(StorageEsp.I_c var1, long var2) {
      StorageEsp.I_i var4 = this.f_bh;

      for (StorageEsp.I_a var6 : var1.b) {
         long var7 = BlockPos.asLong((int)Math.floor(var6.f_a.x), 0, (int)Math.floor(var6.f_a.z));
         var6.f_f = var7;
         if (!this.f_bt.containsKey(var7)) {
            long var9 = var2;
            ObjectIterator var11 = this.f_bt.long2LongEntrySet().iterator();

            while (var11.hasNext()) {
               it.unimi.dsi.fastutil.longs.Long2LongMap.Entry var12 = (it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)var11.next();
               long var13 = var12.getLongKey();
               if (Math.abs(BlockPos.getX(var13) - var6.f_a.x) <= 24.0 && Math.abs(BlockPos.getZ(var13) - var6.f_a.z) <= 24.0) {
                  var9 = Math.min(var9, var12.getLongValue());
               }
            }

            this.f_bt.put(var7, var9);
         }

         if (var6.f_c && var4 != null && !this.a(var4, var6.f_a)) {
            var4.f_b.add(var7);
            this.f_be = true;
            if (this.f_an.get() && this.mc.player != null) {
               double var16 = var6.f_a.x - this.mc.player.getX();
               double var17 = var6.f_a.z - this.mc.player.getZ();
               int var18 = (int)Math.round(Math.sqrt(var16 * var16 + var17 * var17));
               String var14 = var18 + "m · " + com.duelsenjoyer.client.Lang.a(a(var16, var17));
               if (var6.f_d) {
                  com.duelsenjoyer.client.util.HudToast.a("STASH FOUND!", var14, new ItemStack(Items.SHULKER_BOX));
               } else {
                  String var15 = var6.f_e >= 0 ? com.duelsenjoyer.client.Lang.a(StorageEsp.I_h.VALUES[var6.f_e].label) + " · " + var14 : var14;
                  com.duelsenjoyer.client.util.HudToast.a("BASE FOUND!", var15, new ItemStack(Items.CHEST));
               }
            }
         }
      }

      this.f_bq = var1.b;
      this.f_bw = var1.c;
   }

   private boolean a(StorageEsp.I_i var1, Vec3 var2) {
      double var3 = 4096.0;

      for (int var5 = 0; var5 < var1.f_b.size(); var5++) {
         long var6 = var1.f_b.getLong(var5);
         if (a(BlockPos.getX(var6) - var2.x) + a(BlockPos.getZ(var6) - var2.z) <= var3) {
            return true;
         }
      }

      return false;
   }

   private static String a(double var0, double var2) {
      double var4 = Math.toDegrees(Math.atan2(var0, -var2));
      if (var4 < 0.0) {
         var4 += 360.0;
      }

      String[] var6 = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
      return var6[(int)Math.round(var4 / 45.0) % 8];
   }

   private int[] a(boolean var1) {
      int[] var2 = new int[9];
      if (!var1) {
         for (int var14 = 0; var14 < 9; var14++) {
            var2[var14] = this.f_am.get(var14).get().b() | 0xFF000000;
         }

         return var2;
      } else {
         int var3 = com.duelsenjoyer.client.theme.ThemeManager.k();
         int var4 = com.duelsenjoyer.client.theme.ThemeManager.l();
         float[] var5 = Color.RGBtoHSB(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, null);
         float[] var6 = Color.RGBtoHSB(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, null);
         float var7 = var6[0] - var5[0];
         if (var7 > 0.5F) {
            var7--;
         }

         if (var7 < -0.5F) {
            var7++;
         }

         if (Math.abs(var7) < 0.09F) {
            var7 = var7 < 0.0F ? -0.09F : 0.09F;
         }

         float var8 = Math.max(0.45F, (var5[1] + var6[1]) * 0.5F);
         float var9 = Math.max(0.8F, Math.max(var5[2], var6[2]));

         for (int var10 = 0; var10 < 9; var10++) {
            float var11 = var5[0] + var7 * f_bz[var10];
            var11 -= (float)Math.floor(var11);
            float var12 = Math.min(1.0F, var8 * f_bA[var10]);
            float var13 = Math.min(1.0F, var9 * f_bB[var10]);
            var2[var10] = 0xFF000000 | Color.HSBtoRGB(var11, var12, var13) & 16777215;
         }

         return var2;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.mc.player != null) {
         Vec3 var2 = var1.f_b;
         long var3 = System.currentTimeMillis();
         double var5 = var3 / 1000.0;
         boolean var7 = this.f_aA.get();
         int var8;
         int var9;
         if (var7) {
            var8 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
            var9 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         } else {
            var8 = this.f_aC.get().b() | 0xFF000000;
            var9 = com.duelsenjoyer.client.util.Render2DUtil.a(var8, -1, 0.35F);
         }

         double var10 = this.f_ae.get().intValue() * 16.0;
         float var12 = this.f_aE.get().intValue() / 100.0F;
         int var13 = this.f_aD.get().b() | 0xFF000000;
         Vec3 var14 = null;
         if (this.f_as.get() || this.f_az.get()) {
            Camera var15 = this.mc.gameRenderer.mainCamera();
            var14 = var2.add(Vec3.directionFromRotation(var15.xRot(), var15.yRot()));
         }

         List var52 = this.f_bs;
         int[] var16 = this.a(var7);
         if (!var52.isEmpty() && (this.f_at.get() || this.f_ak.get())) {
            int var17 = var7 && this.f_aB.get() ? var8 : this.f_aF.get().b() | 0xFF000000;
            int var18 = var16[StorageEsp.I_e.SHULKER.slot];
            float var19 = this.f_av.get().intValue() / 100.0F;
            boolean var20 = this.f_aw.get();
            boolean var21 = this.f_ax.get();
            double var22 = this.f_au.get().intValue() + 0.02;
            int var24 = 0;

            for (int var25 = var52.size(); var24 < var25; var24++) {
               StorageEsp.I_b var26 = (StorageEsp.I_b)var52.get(var24);
               double var27 = var26.a << 4;
               double var29 = var26.b << 4;
               double var31 = Math.sqrt(a(var27 + 8.0 - var2.x) + a(var29 + 8.0 - var2.z));
               if (!(var31 > var10 + 12.0) && var1.f_a.isVisible(new AABB(var27, var22 - 0.5, var29, var27 + 16.0, var22 + 0.5, var29 + 16.0))) {
                  float var33 = 1.0F - 0.55F * (float)a(var10 * 0.6, var10 + 12.0, var31);
                  float var34 = var21 && !var26.c
                     ? 0.82F + 0.18F * (float)Math.sin(var5 * (var26.e ? 2.4 : 1.6) + (var26.d * -7046029254386353131L >>> 54) * 0.05)
                     : 1.0F;
                  float var35 = var26.c ? 0.5F : 1.0F;
                  int var36 = var26.e ? var18 : var17;
                  float var37 = var26.e ? Math.min(0.85F, var19 * 1.35F + 0.05F) : var19;
                  int var38 = com.duelsenjoyer.client.util.Render2DUtil.a(var36, var37 * var34 * var35 * var33);
                  int var39 = !var20 && !var26.e
                     ? 0
                     : com.duelsenjoyer.client.util.Render2DUtil.a(
                        com.duelsenjoyer.client.util.Render2DUtil.a(var36, -1, var26.c ? 0.0F : (var26.e ? 0.3F : 0.15F)),
                        Math.min(1.0F, var37 * 2.4F + 0.25F) * var35 * var33
                     );
                  Vec3 var40 = new Vec3(var27, var22, var29);
                  Vec3 var41 = new Vec3(var27 + 16.0, var22, var29);
                  Vec3 var42 = new Vec3(var27 + 16.0, var22, var29 + 16.0);
                  Vec3 var43 = new Vec3(var27, var22, var29 + 16.0);
                  com.duelsenjoyer.client.util.Render3DUtil.a(var40, var41, var42, var43, var38, var39, var26.e ? 2.0F : 1.5F, true);
                  com.duelsenjoyer.client.util.Render3DUtil.a(var43, var42, var41, var40, var38, 0, 1.0F, true);
               }
            }
         }

         for (StorageEsp.I_a var55 : this.f_bq) {
            double var57 = Math.sqrt(a(var55.f_a.x - var2.x) + a(var55.f_a.z - var2.z));
            if (!(var57 > var10)) {
               int var59 = var55.f_d ? com.duelsenjoyer.client.util.Render2DUtil.a(var8, var16[StorageEsp.I_e.SHULKER.slot], 0.65F) : var8;
               int var61 = var55.f_d ? com.duelsenjoyer.client.util.Render2DUtil.a(var9, var16[StorageEsp.I_e.SHULKER.slot], 0.45F) : var9;
               long var23 = this.f_bt.getOrDefault(var55.f_f, var3);
               float var65 = (float)Math.min(1.0, (var3 - var23) / 900.0);
               float var67 = a(var65) * (1.0F - 0.45F * (float)a(var10 * 0.5, var10, var57));
               if (!(var67 <= 0.01F)) {
                  float var68 = 0.5F + 0.5F * (float)Math.sin(var5 * 1.8 + var55.f_f * 1.0E-4);
                  AABB var28 = var55.f_b.inflate(0.75);
                  double var71 = (var28.minX + var28.maxX) * 0.5;
                  double var73 = (var28.minZ + var28.maxZ) * 0.5;
                  if (var1.f_a.isVisible(var28.inflate(1.0))) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(var28.inflate(0.35), com.duelsenjoyer.client.util.Render2DUtil.a(var59, 0.025F * var67), 0, 1.0F, true);
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var28,
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var59, var61, 0.5F), (0.04F + 0.02F * var68) * var67),
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var59, -1, 0.25F), (0.45F + 0.2F * var68) * var67),
                        1.6F,
                        true
                     );
                  }

                  double var74 = var28.maxY;
                  if (this.f_ay.get()) {
                     double var75 = Math.max(var28.maxX - var28.minX, var28.maxZ - var28.minZ) * 0.5 + 1.5;
                     Vec3 var78 = new Vec3(var71, var28.minY + 0.05, var73);
                     int var80 = var57 < 96.0 ? 48 : 24;
                     com.duelsenjoyer.client.util.Render3DUtil.a(var78, var75, var80, com.duelsenjoyer.client.util.Render2DUtil.a(var61, 0.55F * var67), 1.8F, true);
                     double var82 = (var5 * 0.35 + (var55.f_f & 255L) / 255.0) % 1.0;
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var78, var75 * (1.0 + 0.8 * var82), var80, com.duelsenjoyer.client.util.Render2DUtil.a(var59, (float)(0.45 * (1.0 - var82)) * var67), 1.4F, true
                     );
                     double var84 = 56.0;
                     byte var87 = 7;

                     for (int var44 = 0; var44 < var87; var44++) {
                        double var45 = var74 + var84 * var44 / var87;
                        double var47 = var74 + var84 * (var44 + 1) / var87;
                        float var49 = 1.0F - (float)var44 / var87;
                        float var50 = 0.3F * var49 * var49 * var67 * (0.8F + 0.2F * var68);
                        float var51 = 0.07F * var49 * var67;
                        com.duelsenjoyer.client.util.Render3DUtil.a(
                           new AABB(var71 - 0.18, var45, var73 - 0.18, var71 + 0.18, var47, var73 + 0.18),
                           com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var59, -1, 0.35F), var50),
                           0,
                           1.0F,
                           true
                        );
                        com.duelsenjoyer.client.util.Render3DUtil.a(
                           new AABB(var71 - 0.7, var45, var73 - 0.7, var71 + 0.7, var47, var73 + 0.7),
                           com.duelsenjoyer.client.util.Render2DUtil.a(var61, var51),
                           0,
                           1.0F,
                           true
                        );
                     }
                  }

                  if (var14 != null && this.f_az.get()) {
                     int var76 = var7 ? com.duelsenjoyer.client.util.Render2DUtil.a(var59, -1, 0.2F) : var13;
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var14, new Vec3(var71, var55.f_a.y, var73), com.duelsenjoyer.client.util.Render2DUtil.a(var76, var12 * var67), 1.6F, true
                     );
                  }

                  double var77 = Math.sqrt(a(var55.f_a.x - this.mc.player.getX()) + a(var55.f_a.z - this.mc.player.getZ()));
                  Vec3 var79 = new Vec3(var71, var74 + 3.0, var73);
                  double var81 = Math.sqrt(var79.distanceToSqr(var2));
                  float var83 = 0.34F * (float)Math.max(1.0, var81 / 9.0);
                  String var85 = var55.f_d ? "Stash" : (var55.f_e >= 0 ? StorageEsp.I_h.VALUES[var55.f_e].label : "Base");
                  String var86 = com.duelsenjoyer.client.Lang.a(var85) + " · " + Math.round(var77) + "m";
                  com.duelsenjoyer.client.util.Render3DUtil.a(
                     var86,
                     var79,
                     com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var59, -1, 0.45F), (0.85F + 0.15F * var68) * var67),
                     var83,
                     true
                  );
               }
            }
         }

         List var54 = this.f_br;
         if (!var54.isEmpty() && this.f_ap.get()) {
            double var56 = this.A();
            float var58 = this.f_ar.get().intValue() / 100.0F;
            boolean var60 = var14 != null && this.f_as.get();
            int var62 = 0;

            for (int var63 = var54.size(); var62 < var63; var62++) {
               StorageEsp.I_f var64 = (StorageEsp.I_f)var54.get(var62);
               double var66 = Math.sqrt(var64.d);
               if (!(var66 > var56)) {
                  float var69 = (1.0F - 0.55F * (float)a(var56 * 0.5, var56, var66)) * (var64.e ? 0.4F : 1.0F);
                  int var70 = var16[var64.c.slot];
                  if (var60 && !var64.e) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(var14, var64.b, com.duelsenjoyer.client.util.Render2DUtil.a(var70, var12 * var69), 1.2F, true);
                  }

                  if (var1.f_a.isVisible(var64.a)) {
                     int var72 = var58 > 0.0F ? com.duelsenjoyer.client.util.Render2DUtil.a(var70, var58 * var69) : 0;
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var64.a,
                        var72,
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var70, -1, 0.15F), 0.85F * var69),
                        var66 > 96.0 ? 1.2F : 1.5F,
                        true
                     );
                  }
               }
            }
         }
      }
   }

   private static void a(LevelChunk var0, LongArrayList var1, IntArrayList var2) {
      for (BlockEntity var4 : var0.getBlockEntities().values()) {
         if (!var4.isRemoved()) {
            BlockState var5 = var0.getBlockState(var4.getBlockPos());
            Block var6 = var5.getBlock();
            byte var7;
            if (var6 == Blocks.SPAWNER) {
               var7 = 10;
            } else if (var6 instanceof BedBlock && var5.hasProperty(BedBlock.PART) && var5.getValue(BedBlock.PART) == BedPart.HEAD) {
               var7 = 11;
            } else {
               if (var6 != Blocks.BREWING_STAND) {
                  continue;
               }

               var7 = 12;
            }

            var1.add(var4.getBlockPos().asLong());
            var2.add(var7);
         }
      }
   }

   private void c(ClientLevel var1) {
      int[] var2 = new int[13];
      String var3 = null;
      if (this.f_aG.get() && this.f_bh != null && this.mc.player != null) {
         double var4 = this.mc.player.getX();
         double var6 = this.mc.player.getZ();
         StorageEsp.I_a var8 = null;
         double var9 = 1.7976931348623157E308;

         for (StorageEsp.I_a var12 : this.f_bq) {
            double var13 = a(var12.f_a.x - var4) + a(var12.f_a.z - var6);
            if (var13 < var9) {
               var9 = var13;
               var8 = var12;
            }
         }

         boolean var32 = this.f_aH.get() == StorageEsp.I_g.NearestBase;
         AABB var33 = var32 && var8 != null ? var8.f_b.inflate(1.0) : null;
         if (!var32 || var33 != null) {
            int var14;
            int var15;
            int var16;
            int var34;
            if (var33 != null) {
               var34 = (int)Math.floor(var33.minX) >> 4;
               var14 = (int)Math.floor(var33.maxX) >> 4;
               var15 = (int)Math.floor(var33.minZ) >> 4;
               var16 = (int)Math.floor(var33.maxZ) >> 4;
            } else {
               int var17 = this.mc.player.getBlockX() >> 4;
               int var18 = this.mc.player.getBlockZ() >> 4;
               int var19 = this.f_ae.get();
               var34 = var17 - var19;
               var14 = var17 + var19;
               var15 = var18 - var19;
               var16 = var18 + var19;
            }

            MutableBlockPos var37 = new MutableBlockPos();

            for (int var39 = var34; var39 <= var14; var39++) {
               for (int var41 = var15; var41 <= var16; var41++) {
                  Long2ByteOpenHashMap var20 = (Long2ByteOpenHashMap)this.f_bh.f_a.get(ChunkPos.pack(var39, var41));
                  if (var20 != null) {
                     LevelChunk var21 = var1.getChunkSource().getChunk(var39, var41, ChunkStatus.FULL, false);
                     ObjectIterator var22 = var20.long2ByteEntrySet().iterator();

                     while (var22.hasNext()) {
                        Entry var23 = (Entry)var22.next();
                        long var24 = var23.getLongKey();
                        int var26 = BlockPos.getX(var24);
                        int var27 = BlockPos.getY(var24);
                        int var28 = BlockPos.getZ(var24);
                        if (var33 == null || var33.contains(var26 + 0.5, var27 + 0.5, var28 + 0.5)) {
                           byte var29 = var23.getByteValue();
                           if (var29 >= 0 && var29 < StorageEsp.I_e.VALUES.length) {
                              if (var21 != null && (var29 == StorageEsp.I_e.CHEST.ordinal() || var29 == StorageEsp.I_e.TRAPPED_CHEST.ordinal())) {
                                 BlockState var30 = var21.getBlockState(var37.set(var26, var27, var28));
                                 if (var30.hasProperty(ChestBlock.TYPE) && var30.getValue(ChestBlock.TYPE) == ChestType.RIGHT) {
                                    continue;
                                 }
                              }

                              var2[var29]++;
                           }
                        }
                     }
                  }
               }
            }

            if (this.f_aI.get()) {
               LongArrayList var40 = this.f_aY;
               IntArrayList var42 = this.f_aZ;
               int var44 = 0;

               for (int var45 = Math.min(var40.size(), var42.size()); var44 < var45; var44++) {
                  long var46 = var40.getLong(var44);
                  if (var33 == null || var33.contains(BlockPos.getX(var46) + 0.5, BlockPos.getY(var46) + 0.5, BlockPos.getZ(var46) + 0.5)) {
                     var2[var42.getInt(var44)]++;
                  }
               }
            }
         }

         if (this.f_aJ.get() && var8 != null) {
            double var35 = var8.f_a.x - var4;
            double var36 = var8.f_a.z - var6;
            double var38 = Math.sqrt(var9);
            String var43 = var38 < 1000.0 ? Math.round(var38) + "m" : String.format(Locale.ROOT, "%.1fkm", var38 / 1000.0);
            var3 = com.duelsenjoyer.client.Lang.a("Nearest base") + " · " + var43 + " " + com.duelsenjoyer.client.Lang.a(a(var35, var36));
         }
      }

      for (int var31 = 0; var31 < 13; var31++) {
         if (var2[var31] != this.f_aO[var31]) {
            if (this.f_aU < 0.05F) {
               this.f_aP[var31] = var2[var31];
            } else if (this.f_aQ[var31] > 0.5F && var2[var31] > 0) {
               this.f_aR[var31] = 1.0F;
            }

            this.f_aO[var31] = var2[var31];
         }
      }

      this.f_aX = var3;
   }

   private ItemStack[] D() {
      if (this.f_aT == null) {
         this.f_aT = new ItemStack[]{
            new ItemStack(Items.CHEST),
            new ItemStack(Items.TRAPPED_CHEST),
            new ItemStack(Items.ENDER_CHEST),
            new ItemStack(Items.SHULKER_BOX),
            new ItemStack(Items.BARREL),
            new ItemStack(Items.HOPPER),
            new ItemStack(Items.DROPPER),
            new ItemStack(Items.DISPENSER),
            new ItemStack(Items.FURNACE),
            new ItemStack(Items.CRAFTER),
            new ItemStack(Items.SPAWNER),
            new ItemStack((ItemLike)Items.BED.red()),
            new ItemStack(Items.BREWING_STAND)
         };
      }

      return this.f_aT;
   }

   private static String b(int var0) {
      if (var0 < 1000) {
         return Integer.toString(var0);
      } else {
         return var0 < 10000 ? String.format(Locale.ROOT, "%.1fk", var0 / 1000.0) : var0 / 1000 + "k";
      }
   }

   private int a(String var1) {
      return this.mc.font.width(Component.literal(var1).setStyle(f_q));
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null && !this.mc.gui.hud.isHidden() && !(this.mc.gui.screen() instanceof com.duelsenjoyer.client.gui.HudEditorScreen)) {
         this.a(var1.f_a, false);
      }
   }

   private void a(GuiGraphicsExtractor var1, boolean var2) {
      long var3 = System.nanoTime();
      float var5 = this.f_aW == 0L ? 0.016F : Math.max(0.0F, Math.min(0.1F, (float)(var3 - this.f_aW) / 1.0E9F));
      this.f_aW = var3;
      if (!this.f_aG.get()) {
         this.f_aU = 0.0F;
         this.f_aS[0] = this.f_aS[1] = this.f_aS[2] = this.f_aS[3] = 0;
      } else {
         boolean var6 = false;

         for (int var7 = 0; var7 < 13; var7++) {
            var6 |= this.f_aO[var7] > 0;
         }

         if (var6) {
            boolean var50 = this.f_aU < 0.02F;

            for (int var8 = 0; var8 < 13; var8++) {
               float var9 = this.f_aO[var8] > 0 ? 1.0F : 0.0F;
               this.f_aQ[var8] = var50 ? var9 : com.duelsenjoyer.client.util.Render2DUtil.a(this.f_aQ[var8], var9, 10.0F, var5);
               float var10 = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_aP[var8], this.f_aO[var8], 7.0F, var5);
               this.f_aP[var8] = Math.abs(var10 - this.f_aO[var8]) < 0.02F ? this.f_aO[var8] : var10;
            }

            this.f_aV = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_aV, this.f_aX != null ? 1.0F : 0.0F, 8.0F, var5);
         }

         for (int var51 = 0; var51 < 13; var51++) {
            this.f_aR[var51] = Math.max(0.0F, this.f_aR[var51] - var5 * 1.3F);
         }

         this.f_aU = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_aU, var6 ? 1.0F : 0.0F, var6 ? 9.0F : 7.0F, var5);
         if (!var6 && this.f_aU < 0.01F) {
            this.f_aU = 0.0F;
            Arrays.fill(this.f_aQ, 0.0F);
            this.f_aV = 0.0F;
         }

         boolean var52 = var2 && this.f_aU < 0.01F;
         if (this.f_aU < 0.01F && !var52) {
            this.f_aS[0] = this.f_aS[1] = this.f_aS[2] = this.f_aS[3] = 0;
         } else {
            float var53 = var52 ? 1.0F : (var2 ? Math.max(0.6F, this.f_aU) : this.f_aU);
            ItemStack[] var54 = this.D();
            float[] var55 = new float[13];
            float[] var11 = new float[13];
            float var12 = 0.0F;

            for (int var13 = 0; var13 < 13; var13++) {
               int var14 = var52 ? f_bC[var13] : this.f_aO[var13];
               float var15 = var52 ? (f_bC[var13] > 0 ? 1.0F : 0.0F) : com.duelsenjoyer.client.util.Render2DUtil.a(this.f_aQ[var13]);
               if (!(var15 < 0.01F)) {
                  int var16 = var52 ? var14 : Math.max(var14, Math.round(this.f_aP[var13]));
                  var55[var13] = 18.0F + this.a(b(var16));
                  var11[var13] = var15;
                  var12 += (var55[var13] + 8.0F) * var15;
               }
            }

            var12 = Math.max(0.0F, var12 - 8.0F);
            String var57 = var52 ? com.duelsenjoyer.client.Lang.a("Nearest base") + " · 340m " + com.duelsenjoyer.client.Lang.a("NE") : this.f_aX;
            float var58 = var52 ? 1.0F : (var57 == null ? 0.0F : this.f_aV);
            if (var57 == null) {
               var58 = 0.0F;
            }

            float var59 = 0.75F;
            float var60 = var57 != null ? com.duelsenjoyer.client.util.Render2DUtil.a(var57) * var59 + 5.0F : 0.0F;
            float var17 = Math.max(28.0F, 14.0F + Math.max(var12, var60 * var58));
            float var18 = 22.0F + 10.5F * var58;
            float var19 = this.f_aK.get().intValue() / 100.0F;
            int var20 = this.mc.getWindow().getGuiScaledWidth();
            int var21 = this.mc.getWindow().getGuiScaledHeight();
            float var22 = var17 * var19;
            float var23 = var18 * var19;
            double var24 = this.f_aM.get() / 100.0;
            double var26 = this.f_aN.get() / 100.0;
            float var28 = (float)(var24 * var20);
            float var29 = (float)(var26 * var21);
            float var30 = var24 < 0.3333333333333333 ? var28 : (var24 > 0.6666666666666666 ? var28 - var22 : var28 - var22 / 2.0F);
            float var31 = var26 > 0.5 ? var29 - var23 : var29;
            var30 = Math.max(2.0F, Math.min(var20 - var22 - 2.0F, var30));
            var31 = Math.max(2.0F, Math.min(var21 - var23 - 2.0F, var31));
            this.f_aS[0] = Math.round(var30);
            this.f_aS[1] = Math.round(var31);
            this.f_aS[2] = Math.round(var30 + var22);
            this.f_aS[3] = Math.round(var31 + var23);
            float var32 = (1.0F - com.duelsenjoyer.client.util.Render2DUtil.b(var53)) * 5.0F * (var26 > 0.5 ? 1.0F : -1.0F);
            Matrix3x2fStack var33 = var1.pose();
            var33.pushMatrix();
            var33.translate(var30, var31 + var32);
            var33.scale(var19, var19);
            int var34 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
            int var35 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
            float var36 = Math.min(com.duelsenjoyer.client.theme.ThemeManager.b(7.0F), var18 / 2.0F);
            com.duelsenjoyer.client.util.Render2DUtil.a(var1, 0.0F, 0.0F, var17, var18, 5.0F, 0.3F * var53);
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1, 0.0F, 0.0F, var17, var18, var36, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.8F * var53)
            );
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1, 0.0F, 0.0F, var17, var18, var36, 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var34, -1, 0.3F), 0.16F * var53)
            );
            float var37 = var17 / 2.0F;
            float var38 = var36 * 0.9F;
            float var39 = var17 - var36 * 0.9F;
            com.duelsenjoyer.client.util.Render2DUtil.b(var1, var37, 1.0F, Math.min(var17 * 0.32F, 26.0F), com.duelsenjoyer.client.util.Render2DUtil.a(var34, 0.1F * var53));
            if (var39 - var38 > 4.0F) {
               com.duelsenjoyer.client.util.Render2DUtil.b(
                  var1, var38, 0.55F, var37, 1.25F, com.duelsenjoyer.client.util.Render2DUtil.a(var34, 0.0F), com.duelsenjoyer.client.util.Render2DUtil.a(var34, 0.7F * var53)
               );
               com.duelsenjoyer.client.util.Render2DUtil.b(
                  var1, var37, 0.55F, var39, 1.25F, com.duelsenjoyer.client.util.Render2DUtil.a(var35, 0.7F * var53), com.duelsenjoyer.client.util.Render2DUtil.a(var35, 0.0F)
               );
            }

            float var40 = Math.max(7.0F, (var17 - var12) / 2.0F);
            float var41 = 11.5F;
            int var42 = -723976;
            int var43 = com.duelsenjoyer.client.util.Render2DUtil.a(var34, -1, 0.35F);
            int[] var44 = this.f_al.get() ? this.a(this.f_aA.get().booleanValue()) : null;

            for (int var45 = 0; var45 < 13; var45++) {
               float var46 = var11[var45];
               if (!(var46 < 0.01F)) {
                  float var47 = var52 ? 0.0F : this.f_aR[var45];
                  int var48 = var52 ? f_bC[var45] : Math.round(this.f_aP[var45]);
                  var33.pushMatrix();
                  var33.translate(var40, var41);
                  var33.scale(var46, var46);
                  if (var47 > 0.01F) {
                     com.duelsenjoyer.client.util.Render2DUtil.b(var1, 8.0F, 0.0F, 12.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var34, 0.5F * var47 * var53));
                  }

                  if (var53 * var46 > 0.2F) {
                     float var49 = (1.0F + 0.16F * var47 * var47) * (0.85F + 0.15F * var53);
                     var33.pushMatrix();
                     var33.translate(8.0F, 0.0F);
                     var33.scale(var49, var49);
                     var1.item(var54[var45], -8, -8);
                     var33.popMatrix();
                  }

                  if (var44 != null && var45 < StorageEsp.I_e.VALUES.length) {
                     int var67 = var44[StorageEsp.I_e.VALUES[var45].slot];
                     com.duelsenjoyer.client.util.Render2DUtil.b(
                        var1, 2.5F, 8.6F, 8.0F, 9.4F, com.duelsenjoyer.client.util.Render2DUtil.a(var67, 0.0F), com.duelsenjoyer.client.util.Render2DUtil.a(var67, 0.85F * var53)
                     );
                     com.duelsenjoyer.client.util.Render2DUtil.b(
                        var1, 8.0F, 8.6F, 13.5F, 9.4F, com.duelsenjoyer.client.util.Render2DUtil.a(var67, 0.85F * var53), com.duelsenjoyer.client.util.Render2DUtil.a(var67, 0.0F)
                     );
                  }

                  int var68 = com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var42, var43, var47), var53 * Math.min(1.0F, var46 * 1.4F));
                  if (var68 >>> 24 >= 4) {
                     var33.pushMatrix();
                     var33.translate(18.0F, -3.5F);
                     var1.text(this.mc.font, Component.literal(b(var48)).setStyle(f_q), 0, 0, var68, false);
                     var33.popMatrix();
                  }

                  var33.popMatrix();
                  var40 += (var55[var45] + 8.0F) * var46;
               }
            }

            if (var58 > 0.01F && var57 != null) {
               float var63 = var53 * var58;
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, 7.0F, 21.75F, var17 - 7.0F, 22.25F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.06F * var63));
               float var64 = com.duelsenjoyer.client.util.Render2DUtil.a(var57) * var59;
               float var65 = (var17 - (var64 + 5.0F)) / 2.0F;
               float var66 = 24.0F;
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, var65 + 1.5F, var66 + 2.6F, 1.3F, com.duelsenjoyer.client.util.Render2DUtil.a(var34, var63));
               com.duelsenjoyer.client.util.Render2DUtil.b(var1, var57, var65 + 5.0F, var66, var59, com.duelsenjoyer.client.util.Render2DUtil.a(-6514261, var63));
            }

            var33.popMatrix();
         }
      }
   }

   @Override
   public boolean a() {
      return this.isActive() && this.f_aG.get();
   }

   @Override
   public String b() {
      return "Storage summary";
   }

   @Override
   public void a(GuiGraphicsExtractor var1) {
      this.a(var1, true);
   }

   @Override
   public int[] c() {
      return this.f_aS;
   }

   @Override
   public void a(double var1, double var3, int var5, int var6) {
      double var7 = this.f_aS[2] - this.f_aS[0];
      double var9 = this.f_aS[3] - this.f_aS[1];
      var1 = Math.max(0.0, Math.min(var5 - var7, var1));
      var3 = Math.max(0.0, Math.min(var6 - var9, var3));
      double var11 = var1 + var7 / 2.0;
      double var13 = var11 < var5 / 3.0 ? var1 : (var11 > var5 * 2.0 / 3.0 ? var1 + var7 : var11);
      double var15 = var3 + var9 / 2.0 > var6 / 2.0 ? var3 + var9 : var3;
      this.f_aM.set(Math.max(0.0, Math.min(100.0, var13 * 100.0 / Math.max(1, var5))));
      this.f_aN.set(Math.max(0.0, Math.min(100.0, var15 * 100.0 / Math.max(1, var6))));
   }

   @Override
   public void d() {
      this.f_aM.reset();
      this.f_aN.reset();
   }

   @Override
   public void e() {
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private static Path E() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("storage-cache.json");
   }

   private void F() {
      if (!this.f_bb) {
         this.f_bb = true;
         f_ab.execute(
            () -> {
               HashMap var1 = new HashMap();

               try {
                  Path var2 = E();
                  if (Files.exists(var2)) {
                     try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
                        JsonObject var4 = JsonParser.parseReader(var3).getAsJsonObject();
                        JsonObject var5 = var4.has("worlds") ? var4.getAsJsonObject("worlds") : new JsonObject();

                        for (java.util.Map.Entry var7 : var5.entrySet()) {
                           JsonObject var8 = ((JsonElement)var7.getValue()).getAsJsonObject();
                           StorageEsp.I_i var9 = new StorageEsp.I_i();
                           if (var8.has("pos")) {
                              JsonArray var10 = var8.getAsJsonArray("pos");

                              for (int var11 = 0; var11 + 3 < var10.size(); var11 += 4) {
                                 int var12 = var10.get(var11).getAsInt();
                                 int var13 = var10.get(var11 + 1).getAsInt();
                                 int var14 = var10.get(var11 + 2).getAsInt();
                                 int var15 = var10.get(var11 + 3).getAsInt();
                                 if (var15 >= 0 && var15 < StorageEsp.I_e.VALUES.length) {
                                    ((Long2ByteOpenHashMap)var9.f_a.computeIfAbsent(ChunkPos.pack(var12 >> 4, var14 >> 4), var0 -> new Long2ByteOpenHashMap()))
                                       .put(BlockPos.asLong(var12, var13, var14), (byte)var15);
                                 }
                              }
                           }

                           if (var8.has("bases")) {
                              JsonArray var19 = var8.getAsJsonArray("bases");

                              for (int var24 = 0; var24 + 1 < var19.size(); var24 += 2) {
                                 var9.f_b.add(BlockPos.asLong(var19.get(var24).getAsInt(), 0, var19.get(var24 + 1).getAsInt()));
                              }
                           }

                           if (var8.has("marked")) {
                              JsonArray var20 = var8.getAsJsonArray("marked");

                              for (int var25 = 0; var25 + 1 < var20.size(); var25 += 2) {
                                 var9.f_c.add(ChunkPos.pack(var20.get(var25).getAsInt(), var20.get(var25 + 1).getAsInt()));
                              }
                           }

                           if (var8.has("shulkerMarked")) {
                              JsonArray var21 = var8.getAsJsonArray("shulkerMarked");

                              for (int var26 = 0; var26 + 1 < var21.size(); var26 += 2) {
                                 var9.f_d.add(ChunkPos.pack(var21.get(var26).getAsInt(), var21.get(var26 + 1).getAsInt()));
                              }
                           }

                           if (var8.has("ctx")) {
                              JsonArray var22 = var8.getAsJsonArray("ctx");

                              for (int var27 = 0; var27 + 2 < var22.size(); var27 += 3) {
                                 var9.f_e.put(ChunkPos.pack(var22.get(var27).getAsInt(), var22.get(var27 + 1).getAsInt()), var22.get(var27 + 2).getAsInt());
                              }
                           }

                           var9.f_c.addAll(var9.f_a.keySet());
                           ObjectIterator var23 = var9.f_a.long2ObjectEntrySet().iterator();

                           while (var23.hasNext()) {
                              it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var28 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var23.next();
                              if (((Long2ByteOpenHashMap)var28.getValue()).containsValue((byte)StorageEsp.I_e.SHULKER.ordinal())) {
                                 var9.f_d.add(var28.getLongKey());
                              }
                           }

                           var1.put((String)var7.getKey(), var9);
                        }
                     }
                  }
               } catch (Throwable var18) {
                  f_r.warn("could not read storage cache", var18);
               }

               this.f_bc = var1;
            }
         );
      }
   }

   private void G() {
      if (!this.f_bd) {
         Map<String, StorageEsp.I_i> var1 = this.f_bc;
         if (var1 != null) {
            this.f_bc = null;

            for (java.util.Map.Entry<String, StorageEsp.I_i> var3 : var1.entrySet()) {
               StorageEsp.I_i var4 = this.f_ba.get(var3.getKey());
               if (var4 == null) {
                  this.f_ba.put((String)var3.getKey(), (StorageEsp.I_i)var3.getValue());
               } else {
                  ObjectIterator var5 = ((StorageEsp.I_i)var3.getValue()).f_a.long2ObjectEntrySet().iterator();

                  while (var5.hasNext()) {
                     it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var6 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var5.next();
                     Long2ByteOpenHashMap var7 = (Long2ByteOpenHashMap)var4.f_a.computeIfAbsent(var6.getLongKey(), var0 -> new Long2ByteOpenHashMap());
                     ObjectIterator var8 = ((Long2ByteOpenHashMap)var6.getValue()).long2ByteEntrySet().iterator();

                     while (var8.hasNext()) {
                        Entry var9 = (Entry)var8.next();
                        if (!var7.containsKey(var9.getLongKey())) {
                           var7.put(var9.getLongKey(), var9.getByteValue());
                        }
                     }
                  }

                  var4.f_b.addAll(((StorageEsp.I_i)var3.getValue()).f_b);
                  var4.f_c.addAll(((StorageEsp.I_i)var3.getValue()).f_c);
                  var4.f_d.addAll(((StorageEsp.I_i)var3.getValue()).f_d);
                  var5 = ((StorageEsp.I_i)var3.getValue()).f_e.long2IntEntrySet().iterator();

                  while (var5.hasNext()) {
                     it.unimi.dsi.fastutil.longs.Long2IntMap.Entry var11 = (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry)var5.next();
                     if (!var4.f_e.containsKey(var11.getLongKey())) {
                        var4.f_e.put(var11.getLongKey(), var11.getIntValue());
                     }
                  }
               }
            }

            this.f_bd = true;
            this.f_bk = true;
         }
      }
   }

   private void b(boolean var1) {
      if (this.f_bd && this.f_be) {
         this.f_be = false;
         this.f_bf = System.currentTimeMillis();
         StringBuilder var2 = new StringBuilder(65536);
         var2.append("{\"version\":1,\"worlds\":{");
         boolean var3 = true;

         for (java.util.Map.Entry var5 : this.f_ba.entrySet()) {
            StorageEsp.I_i var6 = (StorageEsp.I_i)var5.getValue();
            if (!var6.f_a.isEmpty() || !var6.f_b.isEmpty() || !var6.f_c.isEmpty()) {
               if (!var3) {
                  var2.append(',');
               }

               var3 = false;
               StorageEsp.I_d.a(var2, (String)var5.getKey());
               var2.append(":{\"pos\":[");
               boolean var7 = true;
               ObjectIterator var8 = var6.f_a.values().iterator();

               while (var8.hasNext()) {
                  Long2ByteOpenHashMap var9 = (Long2ByteOpenHashMap)var8.next();
                  ObjectIterator var10 = var9.long2ByteEntrySet().iterator();

                  while (var10.hasNext()) {
                     Entry var11 = (Entry)var10.next();
                     long var12 = var11.getLongKey();
                     if (!var7) {
                        var2.append(',');
                     }

                     var7 = false;
                     var2.append(BlockPos.getX(var12))
                        .append(',')
                        .append(BlockPos.getY(var12))
                        .append(',')
                        .append(BlockPos.getZ(var12))
                        .append(',')
                        .append(var11.getByteValue());
                  }
               }

               var2.append("],\"bases\":[");

               for (int var15 = 0; var15 < var6.f_b.size(); var15++) {
                  long var19 = var6.f_b.getLong(var15);
                  if (var15 > 0) {
                     var2.append(',');
                  }

                  var2.append(BlockPos.getX(var19)).append(',').append(BlockPos.getZ(var19));
               }

               var2.append("],\"marked\":[");
               boolean var16 = true;
               LongIterator var20 = var6.f_c.iterator();

               while (var20.hasNext()) {
                  long var22 = var20.nextLong();
                  if (!var16) {
                     var2.append(',');
                  }

                  var16 = false;
                  var2.append(ChunkPos.getX(var22)).append(',').append(ChunkPos.getZ(var22));
               }

               var2.append("],\"shulkerMarked\":[");
               boolean var17 = true;
               var20 = var6.f_d.iterator();

               while (var20.hasNext()) {
                  long var23 = var20.nextLong();
                  if (!var17) {
                     var2.append(',');
                  }

                  var17 = false;
                  var2.append(ChunkPos.getX(var23)).append(',').append(ChunkPos.getZ(var23));
               }

               var2.append("],\"ctx\":[");
               boolean var18 = true;
               ObjectIterator var24 = var6.f_e.long2IntEntrySet().iterator();

               while (var24.hasNext()) {
                  it.unimi.dsi.fastutil.longs.Long2IntMap.Entry var25 = (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry)var24.next();
                  long var26 = var25.getLongKey();
                  if (!var18) {
                     var2.append(',');
                  }

                  var18 = false;
                  var2.append(ChunkPos.getX(var26)).append(',').append(ChunkPos.getZ(var26)).append(',').append(var25.getIntValue());
               }

               var2.append("]}");
            }
         }

         var2.append("}}");
         String var14 = var2.toString();
         f_ab.execute(() -> {
            try {
               Path var1x = E();
               Files.createDirectories(var1x.getParent());
               Path var2x = var1x.resolveSibling("storage-cache.json.tmp");
               Files.writeString(var2x, var14, StandardCharsets.UTF_8);
               com.duelsenjoyer.client.util.ServerUtil.a(var2x, var1x);
            } catch (Throwable var3x) {
               f_r.warn("could not write storage cache", var3x);
            }
         });
      }
   }

   private static double a(double var0) {
      return var0 * var0;
   }

   private static float a(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static double a(double var0, double var2, double var4) {
      double var6 = Math.max(0.0, Math.min(1.0, (var4 - var0) / (var2 - var0)));
      return var6 * var6 * (3.0 - 2.0 * var6);
   }

   private static final class I_a {
      final Vec3 f_a;
      final AABB f_b;
      final boolean f_c;
      final boolean f_d;
      final int f_e;
      long f_f;

      I_a(Vec3 var1, AABB var2, boolean var3, boolean var4, int var5) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
         this.f_e = var5;
      }
   }

   private record I_b(int a, int b, boolean c, long d, boolean e) {
   }

   private record I_c(String a, List<StorageEsp.I_a> b, LongOpenHashSet c) {
   }

   private static final class I_d {
      static void a(StringBuilder var0, String var1) {
         var0.append('"');

         for (int var2 = 0; var2 < var1.length(); var2++) {
            char var3 = var1.charAt(var2);
            if (var3 == '"' || var3 == '\\') {
               var0.append('\\').append(var3);
            } else if (var3 < ' ') {
               var0.append(String.format("\\u%04x", Integer.valueOf(var3)));
            } else {
               var0.append(var3);
            }
         }

         var0.append('"');
      }
   }

   private enum I_e {
      CHEST(0, true),
      TRAPPED_CHEST(1, true),
      ENDER_CHEST(2, true),
      SHULKER(3, true),
      BARREL(4, true),
      HOPPER(5, true),
      DROPPER(6, true),
      DISPENSER(6, false),
      FURNACE(7, false),
      CRAFTER(8, true);

      static final StorageEsp.I_e[] VALUES = values();
      final int slot;
      final boolean strong;

      I_e(int var3, boolean var4) {
         this.slot = var3;
         this.strong = var4;
      }
   }

   private record I_f(AABB a, Vec3 b, StorageEsp.I_e c, double d, boolean e) {
   }

   public enum I_g {
      Nearby,
      NearestBase;
   }

   private enum I_h {
      TRIAL("Trial Chamber"),
      ANCIENT_CITY("Ancient City"),
      STRONGHOLD("Stronghold"),
      VILLAGE("Village"),
      SHIPWRECK("Shipwreck"),
      NETHER("Nether Structure"),
      DUNGEON("Dungeon"),
      END_CITY("End City");

      static final StorageEsp.I_h[] VALUES = values();
      final String label;

      I_h(String var3) {
         this.label = var3;
      }
   }

   private static final class I_i {
      final Long2ObjectOpenHashMap<Long2ByteOpenHashMap> f_a = new Long2ObjectOpenHashMap();
      final LongArrayList f_b = new LongArrayList();
      final LongOpenHashSet f_c = new LongOpenHashSet();
      final LongOpenHashSet f_d = new LongOpenHashSet();
      final Long2IntOpenHashMap f_e = new Long2IntOpenHashMap();
   }
}
