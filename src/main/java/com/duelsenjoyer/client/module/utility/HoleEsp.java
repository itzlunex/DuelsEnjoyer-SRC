package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.Render3DUtil;
import com.duelsenjoyer.client.util.SeedTerrainUtil;
import com.duelsenjoyer.client.util.BlockColorUtil;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalLong;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class HoleEsp extends com.duelsenjoyer.client.module.Module {
   static final int f_m = 0;
   static final int f_n = 1;
   static final int f_o = 2;
   static final int f_p = 3;
   private static final int f_q = 12;
   private static final int f_r = 640;
   private static final long f_s = 1500000L;
   private static final int f_t = 20;
   private static final ExecutorService f_u = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "duelsenjoyer-hole-esp");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static volatile HoleEsp f_v;
   private static volatile long f_w;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_K;
   private final com.duelsenjoyer.client.setting.Setting<String> f_L;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_P;
   private final com.duelsenjoyer.client.util.KeyNameUtil f_Q = new com.duelsenjoyer.client.util.KeyNameUtil();
   private final com.duelsenjoyer.client.util.ChunkQueueUtil f_R = new com.duelsenjoyer.client.util.ChunkQueueUtil();
   private final Long2ObjectOpenHashMap<List<HoleEsp.I_a>> f_S = new Long2ObjectOpenHashMap();
   private final Long2IntOpenHashMap f_T = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap f_U = new Long2IntOpenHashMap();
   private final LongOpenHashSet f_V = new LongOpenHashSet();
   private final ConcurrentLinkedQueue<HoleEsp.I_c> f_W = new ConcurrentLinkedQueue<>();
   private final Map<Long, HoleEsp.I_e> f_X = new LinkedHashMap<Long, HoleEsp.I_e>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, HoleEsp.I_e> var1) {
         return this.size() > 640;
      }
   };
   private final HoleEsp.I_d f_Y = new HoleEsp.I_d();
   private final List<HoleEsp.I_a> f_Z = new ArrayList<>();
   private volatile int f_aa;
   private int f_ab;
   private boolean f_ac;
   private ClientLevel f_ad;
   private int f_ae;
   private int f_af;
   private int f_ag;
   private boolean f_ah;
   private boolean f_ai;
   private boolean f_aj;
   private SeedTerrainUtil f_ak;
   private final ConcurrentLinkedQueue<Runnable> f_al = new ConcurrentLinkedQueue<>();
   private int f_am;
   private int f_an;
   private int f_ao;
   private int f_ap;

   public HoleEsp() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "hole-esp",
         "HoleESP Bypass+",
         "Finds holes players dug: 1x1 and wide shafts, 1x2 tunnels and shafts that were filled or covered again. Every type has its own colour, caves and other natural holes are left out. Optional seed check."
      );
      this.chatFeedback = false;
      f_v = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Hole types");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Seed (optional)");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Look");
      this.f_x = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("range")
            .title("Range (chunks)")
            .description("How far around you chunks are searched. 32 = everything loaded. The server only sends chunks inside its view distance (often 6-12 chunks).")
            .defaultValue(Integer.valueOf(32))
            .range(1, 32)
            .sliderRange(1, 32)
            .build()
      );
      this.f_y = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-depth")
            .title("Min shaft depth")
            .description("Shortest shaft in blocks that counts as a hole. Lower finds more, but also more natural cracks.")
            .defaultValue(Integer.valueOf(6))
            .range(3, 64)
            .sliderRange(3, 32)
            .build()
      );
      this.f_z = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-tunnel-length")
            .title("Min tunnel length")
            .description("Shortest straight 1x2 tunnel in blocks that counts. Lower finds more, but also more natural gaps.")
            .defaultValue(Integer.valueOf(10))
            .range(5, 64)
            .sliderRange(5, 32)
            .build()
      );
      this.f_A = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-down-to-y1")
            .title("Only down to Y 1")
            .description("Only shows shafts whose bottom is at Y 1 or deeper. Tunnels are not affected.")
            .defaultValue(false)
            .build()
      );
      this.f_B = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-results")
            .description("Most holes shown at once (the nearest ones).")
            .defaultValue(Integer.valueOf(400))
            .range(10, 3000)
            .sliderRange(20, 1500)
            .build()
      );
      this.f_C = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-shafts").title("1x1 shafts").description("Open shafts one block wide, dug straight down.").defaultValue(true).build()
      );
      this.f_D = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("open-color")
            .title("1x1 shaft colour")
            .description("Colour of open 1x1 shafts.")
            .defaultValue(70, 220, 255, 255)
            .visible(() -> this.f_C.get())
            .build()
      );
      this.f_E = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-wide-shafts").title("Wide shafts").description("Open shafts two blocks wide (2x1 and 2x2).").defaultValue(true).build()
      );
      this.f_F = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("wide-color")
            .title("Wide shaft colour")
            .description("Colour of open 2x1 and 2x2 shafts.")
            .defaultValue(170, 120, 255, 255)
            .visible(() -> this.f_E.get())
            .build()
      );
      this.f_G = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-tunnels")
            .title("Tunnels")
            .description("Straight tunnels one block wide and two blocks tall, like branch mining or travel tunnels.")
            .defaultValue(true)
            .build()
      );
      this.f_H = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("tunnel-color")
            .title("Tunnel colour")
            .description("Colour of 1x2 tunnels.")
            .defaultValue(90, 255, 140, 255)
            .visible(() -> this.f_G.get())
            .build()
      );
      this.f_I = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("filled-shafts")
            .title("Filled & covered shafts")
            .description(
               "Shafts that were filled or covered with cobblestone, dirt, gravel, sand, netherrack, planks or other blocks that do not grow in a one-wide column."
            )
            .defaultValue(true)
            .build()
      );
      this.f_J = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("filled-color")
            .title("Filled shaft colour")
            .description("Colour of filled and covered shafts.")
            .defaultValue(255, 150, 60, 255)
            .visible(() -> this.f_I.get())
            .build()
      );
      this.f_K = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("use-seed")
            .description(
               "Optional, everything works without it. With the world seed the vanilla terrain is generated for every found hole: holes that are natural caves in the seed are hidden. Only the overworld, only servers with vanilla 1.18+ generation."
            )
            .defaultValue(false)
            .build()
      );
      this.f_L = var3.add(
         new StringSetting.Builder()
            .name("seed")
            .description("World seed (number or text, like on the world creation screen). The count pill shows how well it fits the caves around you.")
            .defaultValue("")
            .visible(() -> this.f_K.get())
            .build()
      );
      this.f_M = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("fill-opacity")
            .description("Strength of the light filling in percent. 0 = outline only.")
            .defaultValue(Integer.valueOf(15))
            .range(0, 100)
            .sliderRange(0, 60)
            .build()
      );
      this.f_N = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("line-width").description("Thickness of the lines.").defaultValue(Double.valueOf(2.0)).range(0.5, 6.0).sliderRange(0.5, 4.0).decimalPlaces(1).build()
      );
      this.f_O = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").description("Holes stay visible behind blocks.").defaultValue(true).build());
      this.f_P = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").description("Draws a line from your crosshair to the top of every hole.").defaultValue(false).build());
   }

   public static boolean a(long var0) {
      HoleEsp var2 = f_v;
      return var2 != null && var2.isActive() && f_w != 0L && f_w >= var0;
   }

   @Override
   public void onActivate() {
      BlockColorUtil.a(Blocks.STONE);
      f_w = 0L;
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.a();
      this.f_Q.f();
      this.f_R.a();
      this.f_V.clear();
      this.f_ad = null;
      if (this.f_ak != null) {
         this.f_ak.a();
      }

      this.f_ak = null;
      this.f_al.clear();
      f_w = 0L;
   }

   private void a() {
      this.f_aa++;
      this.f_ab = 0;
      this.f_U.clear();
      this.f_W.clear();
      this.f_S.clear();
      this.f_T.clear();
      this.f_X.clear();
      this.f_Q.e();
      this.f_Z.clear();
      this.f_ae = 0;
      this.f_ac = true;
      this.f_am = 0;
      this.f_an = 0;
      this.f_ao = 0;
      this.f_ap = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      this.f_Q.a(var1.f_a);
      if (var1.f_a instanceof ClientboundLevelChunkWithLightPacket var2) {
         this.f_R.a(var2.x(), var2.z());
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.BlockUpdateEvent var1) {
      this.f_Q.a(var1.f_a);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (var2 != this.f_ad) {
            this.f_ad = var2;
            this.f_ah = var2.dimension() == Level.OVERWORLD;
            this.f_ai = var2.dimension() == Level.NETHER;
            this.f_aj = var2.dimension() == Level.END;
            this.a();
            this.f_V.clear();
            this.f_Q.f();
            this.f_R.a();
            this.f_al.clear();
         }

         SeedTerrainUtil var3 = this.c();
         if (var3 != this.f_ak) {
            if (this.f_ak != null) {
               this.f_ak.a();
            }

            this.f_ak = var3;
            this.a();
         }

         int var4 = this.f_y.get() * 128 + this.f_z.get();
         if (var4 != this.f_af) {
            this.f_af = var4;
            this.a();
         }

         int var5 = (this.f_C.get() ? 1 : 0)
            | (this.f_E.get() ? 2 : 0)
            | (this.f_G.get() ? 4 : 0)
            | (this.f_I.get() ? 8 : 0)
            | (this.f_A.get() ? 16 : 0)
            | this.f_B.get() << 5;
         if (var5 != this.f_ag) {
            this.f_ag = var5;
            this.f_ac = true;
         }

         Runnable var6;
         while ((var6 = this.f_al.poll()) != null) {
            var6.run();
         }

         HoleEsp.I_c var7;
         while ((var7 = this.f_W.poll()) != null) {
            if (var7.b == this.f_aa) {
               this.f_ab--;
               if (this.f_U.addTo(var7.a, -1) <= 1) {
                  this.f_U.remove(var7.a);
               }

               if (this.f_T.get(var7.a) == var7.c && this.b(var7.a)) {
                  this.f_S.put(var7.a, var7.d);
                  this.f_ac = true;

                  for (HoleEsp.I_a var9 : var7.d) {
                     if (this.f_ak != null && this.f_ah) {
                        this.b(var9);
                     } else {
                        this.a(var9);
                     }
                  }
               }
            }
         }

         this.f_R.a(var1x -> {
            if (this.f_S.containsKey(var1x) || this.f_U.containsKey(var1x)) {
               this.f_T.addTo(var1x, 1);
               this.f_Q.a(var1x);
            }
         });
         LongArrayList var13 = this.f_Q.a();

         for (int var14 = 0; var14 < var13.size(); var14++) {
            long var10 = var13.getLong(var14);
            this.f_T.addTo(var10, 1);
            this.f_X.remove(var10);
            if (this.b(var10)) {
               this.f_Q.a(var10);
            }
         }

         if (--this.f_ae <= 0) {
            this.f_ae = 20;
            this.a(var2);
            this.f_Q
               .a(
                  var2,
                  this.mc.player.getBlockX() >> 4,
                  this.mc.player.getBlockZ() >> 4,
                  this.f_x.get(),
                  var1x -> this.f_S.containsKey(var1x) || this.f_U.containsKey(var1x)
               );
            this.f_ac = true;
         }

         long var15 = System.nanoTime();

         while (this.f_ab < 12 && !this.f_Q.b() && System.nanoTime() - var15 < 1500000L) {
            long var11 = this.f_Q.c();
            if (this.b(var11)) {
               this.a(var2, var11);
            }
         }

         if (this.f_ak != null && this.f_ak.b() && this.f_ah && --this.f_ap <= 0) {
            this.f_ap = 40;
            this.b(var2);
         }

         if (this.f_ac) {
            this.f_ac = false;
            this.b();
         }
      }
   }

   private void b() {
      this.f_Z.clear();
      boolean var1 = this.f_A.get();
      ObjectIterator var2 = this.f_S.values().iterator();

      while (var2.hasNext()) {
         List<HoleEsp.I_a> var3 = (List<HoleEsp.I_a>)var2.next();

         for (HoleEsp.I_a var5 : var3) {
            if (var5.f_k != 0 && this.a(var5.f_g) && (!var1 || var5.f_g == 2 || var5.f_f <= 1)) {
               this.f_Z.add(var5);
            }
         }
      }

      int var7 = this.f_B.get();
      if (this.f_Z.size() > var7 && this.mc.player != null) {
         double var8 = this.mc.player.getX();
         double var9 = this.mc.player.getZ();
         this.f_Z.sort((var4, var5x) -> Double.compare(var4.a(var8, var9), var5x.a(var8, var9)));
         this.f_Z.subList(var7, this.f_Z.size()).clear();
      }
   }

   private boolean a(int var1) {
      return switch (var1) {
         case 0 -> this.f_C.get();
         case 1 -> this.f_E.get();
         case 2 -> this.f_G.get();
         default -> this.f_I.get();
      };
   }

   private void a(HoleEsp.I_a var1) {
      if (this.f_V.size() > 200000) {
         this.f_V.clear();
      }

      if (this.f_V.add(var1.f_h) && this.a(var1.f_g)) {
         f_w = System.currentTimeMillis();
      }
   }

   private SeedTerrainUtil c() {
      if (!this.f_K.get()) {
         return null;
      } else {
         OptionalLong var1 = SeedTerrainUtil.a(this.f_L.get());
         if (var1.isEmpty()) {
            return null;
         } else {
            return this.f_ak != null && this.f_ak.f_c == var1.getAsLong() ? this.f_ak : new SeedTerrainUtil(var1.getAsLong());
         }
      }
   }

   private boolean b(long var1) {
      int var3 = this.f_x.get();
      return Math.abs(ChunkPos.getX(var1) - (this.mc.player.getBlockX() >> 4)) <= var3
         && Math.abs(ChunkPos.getZ(var1) - (this.mc.player.getBlockZ() >> 4)) <= var3;
   }

   private void a(ClientLevel var1) {
      ObjectIterator var2 = this.f_S.long2ObjectEntrySet().fastIterator();

      while (var2.hasNext()) {
         long var3 = ((it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var2.next()).getLongKey();
         if (!this.b(var3) || !var1.getChunkSource().hasChunk(ChunkPos.getX(var3), ChunkPos.getZ(var3))) {
            var2.remove();
            this.f_ac = true;
         }
      }

      this.f_X
         .keySet()
         .removeIf(
            var1x -> !this.b(var1x)
               && !this.b(ChunkPos.pack(ChunkPos.getX(var1x) + 1, ChunkPos.getZ(var1x)))
               && !this.b(ChunkPos.pack(ChunkPos.getX(var1x) - 1, ChunkPos.getZ(var1x)))
               && !this.b(ChunkPos.pack(ChunkPos.getX(var1x), ChunkPos.getZ(var1x) + 1))
               && !this.b(ChunkPos.pack(ChunkPos.getX(var1x), ChunkPos.getZ(var1x) - 1))
         );
   }

   private void a(ClientLevel var1, long var2) {
      int var4 = ChunkPos.getX(var2);
      int var5 = ChunkPos.getZ(var2);
      HoleEsp.I_e var6 = this.a(var1, var4, var5);
      if (var6 != null) {
         HoleEsp.I_b var7 = new HoleEsp.I_b();
         var7.f_a = var2;
         var7.f_b = var4;
         var7.f_c = var5;
         var7.f_d = this.f_aa;
         var7.f_e = this.f_T.get(var2);
         var7.f_f = var1.getMinY();
         var7.f_g = var1.getSectionsCount();
         var7.f_j = this.f_ah;
         var7.f_k = this.f_ai;
         var7.f_l = this.f_aj;
         var7.f_h = this.f_y.get();
         var7.f_i = this.f_z.get();

         for (int var8 = 0; var8 < 3; var8++) {
            for (int var9 = 0; var9 < 3; var9++) {
               var7.f_m[var8 * 3 + var9] = var8 == 1 && var9 == 1 ? var6 : this.a(var1, var4 + var8 - 1, var5 + var9 - 1);
            }
         }

         this.f_ab++;
         this.f_U.addTo(var2, 1);
         f_u.execute(() -> {
            if (var7.f_d == this.f_aa) {
               List var2x;
               try {
                  var2x = this.f_Y.a(var7);
               } catch (Throwable var4x) {
                  var2x = new ArrayList(0);
               }

               this.f_W.add(new HoleEsp.I_c(var7.f_a, var7.f_d, var7.f_e, var2x));
            }
         });
      }
   }

   private HoleEsp.I_e a(ClientLevel var1, int var2, int var3) {
      long var4 = ChunkPos.pack(var2, var3);
      HoleEsp.I_e var6 = this.f_X.get(var4);
      if (var6 != null) {
         return var6;
      }

      LevelChunk var7 = var1.getChunkSource().getChunk(var2, var3, ChunkStatus.FULL, false);
      if (var7 == null) {
         return null;
      }

      LevelChunkSection[] var8 = var7.getSections();
      PalettedContainer[] var9 = new PalettedContainer[var8.length];

      for (int var10 = 0; var10 < var8.length; var10++) {
         LevelChunkSection var11 = var8[var10];
         if (var11 != null && !var11.hasOnlyAir()) {
            var9[var10] = var11.getStates().copy();
         }
      }

      Types var14 = var7.hasPrimedHeightmap(Types.WORLD_SURFACE)
         ? Types.WORLD_SURFACE
         : (var7.hasPrimedHeightmap(Types.MOTION_BLOCKING) ? Types.MOTION_BLOCKING : null);
      int[] var15 = new int[256];

      for (int var12 = 0; var12 < 256; var12++) {
         var15[var12] = var14 == null ? -2147483648 : var7.getHeight(var14, var12 & 15, var12 >> 4);
      }

      var6 = new HoleEsp.I_e(var9, var15);
      this.f_X.put(var4, var6);
      return var6;
   }

   private void b(HoleEsp.I_a var1) {
      SeedTerrainUtil var2 = this.f_ak;
      if (var2 == null) {
         this.a(var1);
      } else {
         var1.f_k = 2;
         var2.a(var1.a(), var1.b()).whenComplete((var3, var4) -> this.f_al.add(() -> {
            if (var2 == this.f_ak) {
               if (var3 == null) {
                  var1.f_k = 1;
                  this.a(var1);
               } else {
                  int var4x = 0;
                  int var5 = 0;

                  for (int var6 = var1.f_f; var6 <= var1.f_e; var6++) {
                     int var7 = var6 - -64;
                     if (var7 >= 0 && var7 < var3.length) {
                        var5++;
                        if (var3[var7]) {
                           var4x++;
                        }
                     }
                  }

                  float var8 = var5 == 0 ? 1.0F : (float)var4x / var5;
                  if (var1.f_g != 3 && var8 < 0.25F) {
                     var1.f_k = 0;
                  } else {
                     var1.f_k = !(var8 >= 0.6F) && var1.f_g != 3 ? 1 : 3;
                     this.a(var1);
                  }

                  this.f_ac = true;
               }
            }
         }));
      }
   }

   private void b(ClientLevel var1) {
      if (this.f_ao < 4000) {
         SeedTerrainUtil var2 = this.f_ak;
         RandomSource var3 = RandomSource.create();
         int var4 = this.mc.player.getBlockX() + var3.nextInt(96) - 48;
         int var5 = this.mc.player.getBlockZ() + var3.nextInt(96) - 48;
         LevelChunk var6 = var1.getChunkSource().getChunk(var4 >> 4, var5 >> 4, ChunkStatus.FULL, false);
         if (var6 != null) {
            int var7 = var6.hasPrimedHeightmap(Types.WORLD_SURFACE) ? var6.getHeight(Types.WORLD_SURFACE, var4 & 15, var5 & 15) : 60;
            boolean[] var8 = new boolean[384];
            MutableBlockPos var9 = new MutableBlockPos();

            for (int var10 = -56; var10 < var7 - 8; var10++) {
               var9.set(var4, var10, var5);
               var8[var10 - -64] = var6.getBlockState(var9).isAir();
            }

            int var11 = var7 - 8;
            var2.a(var4, var5).whenComplete((var4x, var5x) -> this.f_al.add(() -> {
               if (var4x != null && var2 == this.f_ak) {
                  for (int var5xx = -56; var5xx < var11; var5xx++) {
                     int var6x = var5xx - -64;
                     if (var8[var6x]) {
                        this.f_am++;
                        if (!var4x[var6x]) {
                           this.f_an++;
                        }
                     }
                  }

                  this.f_ao++;
               }
            }));
         }
      }
   }

   private int b(int var1) {
      com.duelsenjoyer.client.setting.SettingColor var2 = switch (var1) {
         case 0 -> (com.duelsenjoyer.client.setting.SettingColor)this.f_D.get();
         case 1 -> (com.duelsenjoyer.client.setting.SettingColor)this.f_F.get();
         case 2 -> (com.duelsenjoyer.client.setting.SettingColor)this.f_H.get();
         default -> (com.duelsenjoyer.client.setting.SettingColor)this.f_J.get();
      };
      return var2.b() | 0xFF000000;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_Z.isEmpty() && this.mc.player != null) {
         boolean var2 = this.f_O.get();
         float var3 = this.f_N.get().floatValue();
         float var4 = this.f_M.get().intValue() / 100.0F;
         Vec3 var5 = null;
         if (this.f_P.get()) {
            Camera var6 = this.mc.gameRenderer.mainCamera();
            var5 = var1.f_b.add(Vec3.directionFromRotation(var6.xRot(), var6.yRot()));
         }

         int[] var11 = new int[]{this.b(0), this.b(1), this.b(2), this.b(3)};
         int var7 = 0;

         for (int var8 = this.f_Z.size(); var7 < var8; var7++) {
            HoleEsp.I_a var9 = this.f_Z.get(var7);
            int var10 = var11[var9.f_g];
            if (var1.f_a.isVisible(var9.f_i)) {
               Render3DUtil.a(var9.f_i, var4 > 0.004F ? Render2DUtil.a(var10, var4) : 0, Render2DUtil.a(var10, 0.9F), var3, var2);
            }

            if (var5 != null) {
               Render3DUtil.a(var5, var9.f_j, Render2DUtil.a(var10, 0.5F), 1.2F, true);
            }
         }
      }
   }

   static final class I_a {
      final int f_a;
      final int f_b;
      final int f_c;
      final int f_d;
      final int f_e;
      final int f_f;
      final int f_g;
      final long f_h;
      final AABB f_i;
      final Vec3 f_j;
      volatile int f_k = 1;

      I_a(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
         this.f_e = var5;
         this.f_f = var6;
         this.f_g = var7;
         long var8 = var7;
         var8 = var8 * -7046029254386353131L + var1;
         var8 = var8 * -7046029254386353131L + var2;
         var8 = var8 * -7046029254386353131L + (var7 == 2 ? var6 * 4096L + var3 * 64L + var4 : var5);
         this.f_h = var8;
         this.f_i = new AABB(var1 + 0.02, var6 + 0.02, var2 + 0.02, var1 + var3 - 0.02, var5 + 0.98, var2 + var4 - 0.02);
         this.f_j = new Vec3(var1 + var3 * 0.5, var7 == 2 ? var6 + 1.0 : var5 + 1.0, var2 + var4 * 0.5);
      }

      int a() {
         return this.f_a + (this.f_c - 1) / 2;
      }

      int b() {
         return this.f_b + (this.f_d - 1) / 2;
      }

      double a(double var1, double var3) {
         double var5 = this.f_a + this.f_c * 0.5 - var1;
         double var7 = this.f_b + this.f_d * 0.5 - var3;
         return var5 * var5 + var7 * var7;
      }
   }

   private static final class I_b {
      long f_a;
      int f_b;
      int f_c;
      int f_d;
      int f_e;
      int f_f;
      int f_g;
      int f_h;
      int f_i;
      boolean f_j;
      boolean f_k;
      boolean f_l;
      final HoleEsp.I_e[] f_m = new HoleEsp.I_e[9];
   }

   private record I_c(long a, int b, int c, List<HoleEsp.I_a> d) {
   }

   private static final class I_d {
      static final int f_a = 0;
      static final int f_b = 1;
      static final int f_c = 2;
      static final int f_d = 3;
      static final int f_e = 4;
      static final int f_f = 5;
      static final int f_g = 8;
      static final int f_h = 20;
      static final BlockState f_i = Blocks.AIR.defaultBlockState();
      static final BlockState f_j = Blocks.BEDROCK.defaultBlockState();
      private HoleEsp.I_b f_k;
      private int f_l;
      private int f_m;
      private int f_n;
      private int f_o;
      private byte[] f_p = new byte[0];
      private boolean[] f_q = new boolean[0];
      private final int[] f_r = new int[10];
      private final int[] f_s = new int[32];
      private final int[] f_t = new int[32];
      private boolean f_u;
      private int f_v;
      private int f_w;
      private int f_x;
      private int f_y;
      private int f_z;
      private int f_A;

      List<HoleEsp.I_a> a(HoleEsp.I_b var1) {
         this.f_k = var1;
         this.f_l = (var1.f_b << 4) - 2;
         this.f_m = (var1.f_c << 4) - 2;
         this.f_n = var1.f_f;
         this.f_o = var1.f_g * 16;
         int var2 = 400 * this.f_o;
         if (this.f_p.length < var2) {
            this.f_p = new byte[var2];
         } else {
            Arrays.fill(this.f_p, 0, var2, (byte)0);
         }

         PalettedContainer[] var3 = var1.f_m[4].f_a;
         if (this.f_q.length != var3.length) {
            this.f_q = new boolean[var3.length];
         }

         for (int var4 = 0; var4 < var3.length; var4++) {
            PalettedContainer var5 = var3[var4];
            if (var5 == null) {
               this.f_q[var4] = false;
            } else {
               int var6 = this.f_n + (var4 << 4);
               boolean var7 = var1.f_j;
               boolean var8 = var7 && var6 + 15 < -4;
               boolean var9 = var7 && var6 > 12;
               boolean var10 = var7 && var6 + 15 < 0;
               this.f_q[var4] = var5.maybeHas(
                  (java.util.function.Predicate<net.minecraft.world.level.block.state.BlockState>)var3x -> var3x.isAir()
                     || (BlockColorUtil.a(var3x) & 231) != 0
                     || !var3x.getFluidState().isEmpty()
                     || var8 && var3x.getBlock() == Blocks.STONE
                     || var9 && var3x.getBlock() == Blocks.DEEPSLATE
                     || var10 && var3x.getBlock() == Blocks.DIRT
               );
            }
         }

         ArrayList var11 = new ArrayList(0);
         this.a(var11);
         this.a(var11, true);
         this.a(var11, false);
         this.f_k = null;
         return var11;
      }

      private BlockState a(int var1, int var2, int var3) {
         int var4 = (var1 >> 4) - this.f_k.f_b + 1;
         int var5 = (var3 >> 4) - this.f_k.f_c + 1;
         if (var4 >= 0 && var4 <= 2 && var5 >= 0 && var5 <= 2) {
            HoleEsp.I_e var6 = this.f_k.f_m[var4 * 3 + var5];
            if (var6 == null) {
               return null;
            }

            if (var2 < this.f_n) {
               return f_j;
            }

            int var7 = var2 - this.f_n >> 4;
            if (var7 >= var6.f_a.length) {
               return f_i;
            }

            PalettedContainer var8 = var6.f_a[var7];
            return var8 == null ? f_i : (BlockState)var8.get(var1 & 15, var2 & 15, var3 & 15);
         } else {
            return null;
         }
      }

      private int b(int var1, int var2, int var3) {
         int var4 = var1 - this.f_l;
         int var5 = var3 - this.f_m;
         int var6 = var2 - this.f_n;
         if (var4 >= 0 && var4 < 20 && var5 >= 0 && var5 < 20 && var6 >= 0 && var6 < this.f_o) {
            int var7 = (var6 * 20 + var5) * 20 + var4;
            byte var8 = this.f_p[var7];
            if (var8 != 0) {
               return var8 - 1;
            }

            int var9 = this.a(this.a(var1, var2, var3), var2);
            this.f_p[var7] = (byte)(var9 + 1);
            return var9;
         } else {
            return this.a(this.a(var1, var2, var3), var2);
         }
      }

      private int a(BlockState var1, int var2) {
         if (var1 == null) {
            return 5;
         }

         if (var1.isAir()) {
            return 1;
         }

         if (!var1.getFluidState().isEmpty()) {
            return 2;
         }

         int var3 = BlockColorUtil.a(var1);
         if ((var3 & 128) != 0) {
            return 1;
         }

         if ((!this.f_k.f_k || (var3 & 8) == 0) && (!this.f_k.f_l || (var3 & 16) == 0 || var1.getBlock() == Blocks.OBSIDIAN)) {
            if ((var3 & 32) != 0) {
               return 4;
            }

            if (this.f_k.f_j) {
               Block var4 = var1.getBlock();
               if (var4 == Blocks.STONE && var2 < -4
                  || var4 == Blocks.DEEPSLATE && var2 > 12
                  || (var4 == Blocks.DIRT || var4 == Blocks.COARSE_DIRT) && var2 < 0) {
                  return 4;
               }
            }

            if ((var3 & 64) != 0) {
               return 3;
            } else if ((var3 & 7) != 0) {
               return var1.isSolidRender() ? 4 : 1;
            } else {
               return 0;
            }
         } else {
            return var1.isSolidRender() ? 0 : 1;
         }
      }

      private static boolean a(int var0) {
         return var0 == 1 || var0 == 2 || var0 == 3 || var0 == 4;
      }

      private static boolean b(int var0) {
         return var0 == 1 || var0 == 2;
      }

      private static boolean c(int var0) {
         return var0 == 0 || var0 == 3 || var0 == 4;
      }

      private int a(int var1, int var2, int var3, int var4) {
         boolean var5 = var4 == 3;
         int var6 = 0;
         this.f_r[var6++] = a(0, 0);

         for (int var7 = 0; var7 < var6; var7++) {
            int var8 = d(this.f_r[var7]);
            int var9 = e(this.f_r[var7]);

            for (int var10 = 0; var10 < 4; var10++) {
               int var11 = var8 + (var10 == 0 ? 1 : (var10 == 1 ? -1 : 0));
               int var12 = var9 + (var10 == 2 ? 1 : (var10 == 3 ? -1 : 0));
               int var13 = a(var11, var12);
               boolean var14 = false;

               for (int var15 = 0; var15 < var6; var15++) {
                  if (this.f_r[var15] == var13) {
                     var14 = true;
                     break;
                  }
               }

               if (!var14) {
                  int var26 = this.b(var1 + var11, var2, var3 + var12);
                  if (var26 == 5) {
                     return 0;
                  }

                  boolean var16 = var5 ? var26 == 3 : var26 == 1 || var26 == 2 || var26 == 4;
                  if (var16) {
                     if (var11 < 0 || var11 == 0 && var12 < 0 || var6 >= 4 || var11 > 1 || Math.abs(var12) > 1) {
                        return 0;
                     }

                     this.f_r[var6++] = var13;
                  } else if (var5 && var26 != 0) {
                     return 0;
                  }
               }
            }
         }

         int var18 = 0;
         int var19 = 0;
         int var20 = 0;

         for (int var21 = 0; var21 < var6; var21++) {
            int var23 = d(this.f_r[var21]);
            int var25 = e(this.f_r[var21]);
            if (var23 == 0 && var25 < 0) {
               return 0;
            }

            var18 = Math.max(var18, var23);
            var19 = Math.min(var19, var25);
            var20 = Math.max(var20, var25);
         }

         int var22 = var18 + 1;
         int var24 = var20 - var19 + 1;
         return var22 <= 2 && var24 <= 2 ? var22 * 4 + var24 + (var19 < 0 ? 16 : 0) : 0;
      }

      private static int a(int var0, int var1) {
         return (var0 + 8) * 16 + var1 + 8;
      }

      private static int d(int var0) {
         return var0 / 16 - 8;
      }

      private static int e(int var0) {
         return var0 % 16 - 8;
      }

      private static int a(int[] var0) {
         int var1 = 0;

         for (int var2 = 1; var2 < var0.length; var2++) {
            if (var0[var2] > var0[var1]) {
               var1 = var2;
            }
         }

         return var1;
      }

      private int b(int var1, int var2) {
         int var3 = 2147483647;

         for (int var4 = 0; var4 < 4; var4++) {
            int var5 = var1 + (var4 == 0 ? 1 : (var4 == 1 ? -1 : 0));
            int var6 = var2 + (var4 == 2 ? 1 : (var4 == 3 ? -1 : 0));
            HoleEsp.I_e var7 = this.f_k.f_m[((var5 >> 4) - this.f_k.f_b + 1) * 3 + (var6 >> 4) - this.f_k.f_c + 1];
            if (var7 != null) {
               int var8 = var7.f_b[(var6 & 15) * 16 + (var5 & 15)];
               if (var8 != -2147483648) {
                  var3 = Math.min(var3, var8);
               }
            }
         }

         return Math.min(var3, this.f_n + this.f_o - 1);
      }

      private void a(List<HoleEsp.I_a> var1) {
         int var2 = this.f_n;

         for (int var3 = 0; var3 < 16; var3++) {
            for (int var4 = 0; var4 < 16; var4++) {
               int var5 = (this.f_k.f_b << 4) + var3;
               int var6 = (this.f_k.f_c << 4) + var4;
               int var7 = this.b(var5, var6);
               this.f_u = false;
               int var8 = -2147483648;
               int var9 = 0;
               int var10 = 0;
               int var11 = 0;
               int var12 = 0;
               int var13 = 0;
               int var14 = 0;

               for (int var15 = var7; var15 >= var2; var15--) {
                  int var16 = var15 - var2 >> 4;
                  boolean var17 = false;
                  int var18 = 0;
                  int var19 = 0;
                  if (var16 < this.f_q.length && this.f_q[var16]) {
                     var18 = this.b(var5, var15, var6);
                     if (a(var18)) {
                        var19 = this.a(var5, var15, var6, var18);
                        var17 = var19 != 0;
                     }
                  } else if (var8 == -2147483648) {
                     var15 = var2 + (var16 << 4);
                     continue;
                  }

                  if (var17) {
                     if (var8 == -2147483648) {
                        var8 = var15;
                        var13 = 0;
                        var12 = 0;
                        var11 = 0;
                        var10 = 0;
                        Arrays.fill(this.f_s, 0);
                     }

                     var9 = var15;
                     var14 = 0;
                     if (var18 == 1) {
                        var10++;
                     } else if (var18 == 2) {
                        var10++;
                        var13++;
                     } else {
                        var11++;
                        if (var18 == 4) {
                           var12++;
                        }
                     }

                     this.f_s[var19]++;
                  } else if (var8 != -2147483648) {
                     if (++var14 > 1) {
                        this.a(var1, var5, var6, var8, var9, var10, var11, var12, var13);
                        var8 = -2147483648;
                        var14 = 0;
                     }
                  }
               }

               if (var8 != -2147483648) {
                  this.a(var1, var5, var6, var8, var9, var10, var11, var12, var13);
               }

               this.a(var1, var5, var6);
            }
         }
      }

      private void a(List<HoleEsp.I_a> var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         if (var4 - var5 + 1 >= 3) {
            if (this.f_u && this.f_w - var4 <= 8 && a(this.f_t) == a(this.f_s)) {
               this.f_w = var5;
               this.f_x += var6;
               this.f_y += var7;
               this.f_z += var8;
               this.f_A += var9;

               for (int var10 = 0; var10 < 32; var10++) {
                  this.f_t[var10] = this.f_t[var10] + this.f_s[var10];
               }
            } else {
               this.a(var1, var2, var3);
               this.f_u = true;
               this.f_v = var4;
               this.f_w = var5;
               this.f_x = var6;
               this.f_y = var7;
               this.f_z = var8;
               this.f_A = var9;
               System.arraycopy(this.f_s, 0, this.f_t, 0, 32);
            }
         }
      }

      private void a(List<HoleEsp.I_a> var1, int var2, int var3) {
         if (this.f_u) {
            this.f_u = false;
            int var4 = this.f_v;
            int var5 = this.f_w;
            int var6 = var4 - var5 + 1;
            int var7 = this.f_x + this.f_y;
            int var8 = this.f_k.f_h;
            if (var6 >= var8 && var7 >= var8 && var4 >= 1) {
               int var9 = a(this.f_t);
               if ((var7 - this.f_t[var9]) * 4 <= var7) {
                  boolean var10 = this.f_y == 0;
                  if ((var10 || this.f_z != 0) && (!var10 || this.f_A * 2 <= this.f_x) || var6 >= var8 + 3) {
                     if (!var10
                        || var6 >= 24
                        || var4 + 3 >= this.b(var2, var3)
                        || !b(this.b(var2, var4 + 1, var3))
                        || !b(this.b(var2, var4 + 2, var3))
                        || !b(this.b(var2, var5 - 1, var3))
                        || !b(this.b(var2, var5 - 2, var3))) {
                        int var11 = Math.max(1, (var9 & 15) / 4);
                        int var12 = Math.max(1, var9 & 3);
                        int var13 = !var10 ? 3 : (var11 * var12 == 1 ? 0 : 1);
                        var1.add(new HoleEsp.I_a(var2, (var9 & 16) != 0 ? var3 - 1 : var3, var11, var12, var4, var5, var13));
                     }
                  }
               }
            }
         }
      }

      private boolean c(int var1, int var2, int var3) {
         return this.b(var1, var2, var3) == 1 && this.b(var1, var2 + 1, var3) == 1 && c(this.b(var1, var2 - 1, var3)) && c(this.b(var1, var2 + 2, var3));
      }

      private boolean a(int var1, int var2, int var3, boolean var4) {
         int var5 = var4 ? 0 : 1;
         int var6 = var4 ? 1 : 0;
         return c(this.b(var1 + var5, var2, var3 + var6))
            && c(this.b(var1 + var5, var2 + 1, var3 + var6))
            && c(this.b(var1 - var5, var2, var3 - var6))
            && c(this.b(var1 - var5, var2 + 1, var3 - var6));
      }

      private void a(List<HoleEsp.I_a> var1, boolean var2) {
         int var3 = this.f_k.f_b << 4;
         int var4 = this.f_k.f_c << 4;

         for (int var5 = this.f_n + 1; var5 < this.f_n + this.f_o - 2; var5++) {
            int var6 = var5 - this.f_n >> 4;
            if (!this.f_q[var6]) {
               var5 = this.f_n + (var6 << 4) + 15;
            } else {
               for (int var7 = 0; var7 < 16; var7++) {
                  int var8 = 0;

                  while (var8 < 16) {
                     if (!this.a(var3, var4, var7, var8, var5, var2)) {
                        var8++;
                     } else {
                        int var9 = var8;

                        while (var9 < 15 && this.a(var3, var4, var7, var9 + 1, var5, var2)) {
                           var9++;
                        }

                        int var10 = var8;
                        int var11 = var9;
                        if (var8 == 0) {
                           while (var10 > -16 && this.a(var3, var4, var7, var10 - 1, var5, var2)) {
                              var10--;
                           }
                        }

                        if (var9 == 15) {
                           while (var11 < 31 && this.a(var3, var4, var7, var11 + 1, var5, var2)) {
                              var11++;
                           }
                        }

                        int var12 = var11 - var10 + 1;
                        if (var12 >= this.f_k.f_i) {
                           int var13 = 0;

                           for (int var14 = var10; var14 <= var11; var14++) {
                              int var15 = var2 ? var3 + var14 : var3 + var7;
                              int var16 = var2 ? var4 + var7 : var4 + var14;
                              if (this.a(var15, var5, var16, var2)) {
                                 var13++;
                              }
                           }

                           if (var13 * 10 >= var12 * 6) {
                              int var17 = var2 ? var3 + var8 : var3 + var7;
                              int var18 = var2 ? var4 + var7 : var4 + var8;
                              int var19 = var9 - var8 + 1;
                              var1.add(new HoleEsp.I_a(var17, var18, var2 ? var19 : 1, var2 ? 1 : var19, var5 + 1, var5, 2));
                           }
                        }

                        var8 = var9 + 1;
                     }
                  }
               }
            }
         }
      }

      private boolean a(int var1, int var2, int var3, int var4, int var5, boolean var6) {
         return var6 ? this.c(var1 + var4, var5, var2 + var3) : this.c(var1 + var3, var5, var2 + var4);
      }
   }

   private static final class I_e {
      final PalettedContainer<BlockState>[] f_a;
      final int[] f_b;

      I_e(PalettedContainer<BlockState>[] var1, int[] var2) {
         this.f_a = var1;
         this.f_b = var2;
      }
   }
}
