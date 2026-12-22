package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class OreRadar extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 24;
   private static final int f_n = 20;
   private final com.duelsenjoyer.client.setting.Setting<List<Block>> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<OreRadar.I_a> f_s;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_C;
   private final Long2ObjectOpenHashMap<List<OreRadar.I_b>> f_D = new Long2ObjectOpenHashMap();
   private final LongArrayFIFOQueue f_E = new LongArrayFIFOQueue();
   private final LongOpenHashSet f_F = new LongOpenHashSet();
   private final ConcurrentLinkedQueue<Long> f_G = new ConcurrentLinkedQueue<>();
   private final com.duelsenjoyer.client.util.ChunkQueueUtil f_H = new com.duelsenjoyer.client.util.ChunkQueueUtil();
   private final LongArrayList f_I = new LongArrayList();
   private final Long2LongOpenHashMap f_J = new Long2LongOpenHashMap();
   private final List<OreRadar.I_b> f_K = new ArrayList<>();
   private final List<OreRadar.I_c> f_L = new ArrayList<>();
   private boolean f_M;
   private final Set<Block> f_N = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Predicate<BlockState> f_O = var1x -> this.f_N.contains(var1x.getBlock());
   private List<Block> f_P = new ArrayList<>();
   private boolean f_Q;
   private ClientLevel f_R;
   private int f_S;
   private int f_T;
   private final LongOpenHashSet f_U = new LongOpenHashSet();
   private int f_V;
   private final LongOpenHashSet f_W = new LongOpenHashSet();

   public OreRadar() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "ore-radar", "Finds valuable blocks around you and shows them through walls with smooth glowing boxes.");
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Tracers");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Labels");
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BlockListSetting.Builder()
            .name("blocks")
            .description("Blocks the radar looks for.")
            .defaultValue(Blocks.ANCIENT_DEBRIS, Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.SPAWNER)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("range")
            .description("How far around you blocks are searched and shown.")
            .defaultValue(Integer.valueOf(96))
            .range(16, 512)
            .sliderRange(16, 256)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("exposed-only")
            .description("Only show blocks that touch air or a liquid. Use this on anti-xray servers, which hide or fake buried ores.")
            .defaultValue(false)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-results")
            .description("Most blocks shown at once, keeps the frame rate stable.")
            .defaultValue(Integer.valueOf(600))
            .range(16, 5000)
            .sliderRange(50, 2000)
            .build()
      );
      this.f_s = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("Per Block = a fitting colour for every block. Theme = your GUI accent colour. Custom = the colour below."))
               .defaultValue(OreRadar.I_a.PerBlock))
            .build()
      );
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("custom-color")
            .description("Colour used in Custom mode.")
            .defaultValue(255, 140, 60, 255)
            .visible(() -> this.f_s.get() == OreRadar.I_a.Custom)
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder().name("fill-opacity").description("Strength of the box filling in percent.").defaultValue(Integer.valueOf(22)).range(0, 100).sliderRange(0, 80).build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("line-width").description("Thickness of the box outline.").defaultValue(Double.valueOf(2.0)).range(0.5, 6.0).sliderRange(0.5, 4.0).decimalPlaces(1).build()
      );
      this.f_w = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pulse").description("Boxes gently breathe.").defaultValue(true).build());
      this.f_x = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("distance-fade").description("Far away blocks get softer.").defaultValue(true).build());
      this.f_y = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").description("Draws a line from your crosshair to every block.").defaultValue(false).build());
      this.f_z = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("tracer-width")
            .description("Thickness of the tracer lines.")
            .defaultValue(Double.valueOf(1.5))
            .range(0.5, 5.0)
            .sliderRange(0.5, 4.0)
            .decimalPlaces(1)
            .visible(() -> this.f_y.get())
            .build()
      );
      this.f_A = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tracer-opacity")
            .description("Strength of the tracer lines in percent.")
            .defaultValue(Integer.valueOf(60))
            .range(5, 100)
            .sliderRange(5, 100)
            .visible(() -> this.f_y.get())
            .build()
      );
      this.f_B = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("labels").description("Shows the block name and count above every group of blocks.").defaultValue(true).build());
      this.f_C = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("label-scale")
            .description("Size of the labels.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.4, 3.0)
            .sliderRange(0.5, 2.0)
            .decimalPlaces(1)
            .visible(() -> this.f_B.get())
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
      this.f_G.clear();
      this.f_R = null;
   }

   private void a() {
      this.f_W.clear();
      this.f_D.clear();
      this.f_E.clear();
      this.f_F.clear();
      this.f_I.clear();
      this.f_U.clear();
      this.f_J.clear();
      this.f_K.clear();
      this.f_L.clear();
      this.f_T = 0;
      this.f_S = 0;
      this.f_M = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundLevelChunkWithLightPacket var2) {
         this.f_G.add(ChunkPos.pack(var2.x(), var2.z()));
         this.f_H.a(var2.x(), var2.z());
      } else if (var1.f_a instanceof ClientboundBlockUpdatePacket var3) {
         this.f_G.add(ChunkPos.pack(var3.getPos()));
      } else if (var1.f_a instanceof ClientboundSectionBlocksUpdatePacket var4) {
         long[] var8 = new long[]{-9223372036854775808L};
         var4.runUpdates((var1x, var2x) -> {
            if (var8[0] == -9223372036854775808L) {
               var8[0] = ChunkPos.pack(var1x);
            }
         });
         if (var8[0] != -9223372036854775808L) {
            this.f_G.add(var8[0]);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.BlockUpdateEvent var1) {
      if (!this.f_N.isEmpty() && this.mc.level == this.f_R) {
         int var2 = var1.f_a.getX();
         int var3 = var1.f_a.getY();
         int var4 = var1.f_a.getZ();
         long var5 = ChunkPos.pack(var2 >> 4, var4 >> 4);
         boolean var7 = this.f_N.contains(var1.f_b.getBlock());
         boolean var8 = false;
         List var9 = (List)this.f_D.get(var5);
         if (var9 != null && !var9.isEmpty()) {
            for (int var10 = var9.size() - 1; var10 >= 0; var10--) {
               OreRadar.I_b var11 = (OreRadar.I_b)var9.get(var10);
               if (var11.f_a == var2 && var11.f_b == var3 && var11.f_c == var4) {
                  var8 = true;
                  if (var11.f_d != var1.f_b.getBlock()) {
                     var9.remove(var10);
                     this.f_T--;
                     this.f_K.remove(var11);
                     this.f_M = true;
                  }
                  break;
               }
            }
         }

         if (var7 || var8 || this.f_q.get()) {
            this.f_U.add(var5);
         }

         if (this.f_q.get()) {
            int var12 = var2 & 15;
            int var13 = var4 & 15;
            if (var12 == 0) {
               this.f_U.add(ChunkPos.pack((var2 >> 4) - 1, var4 >> 4));
            }

            if (var12 == 15) {
               this.f_U.add(ChunkPos.pack((var2 >> 4) + 1, var4 >> 4));
            }

            if (var13 == 0) {
               this.f_U.add(ChunkPos.pack(var2 >> 4, (var4 >> 4) - 1));
            }

            if (var13 == 15) {
               this.f_U.add(ChunkPos.pack(var2 >> 4, (var4 >> 4) + 1));
            }
         }
      }
   }

   private void a(ClientLevel var1) {
      MutableBlockPos var2 = new MutableBlockPos();
      int var3 = 0;

      for (int var4 = this.f_K.size(); var3 < var4; var3++) {
         OreRadar.I_b var5 = this.f_K.get(var3);
         if (var1.getChunkSource().hasChunk(var5.f_a >> 4, var5.f_c >> 4) && !var1.getBlockState(var2.set(var5.f_a, var5.f_b, var5.f_c)).is(var5.f_d)) {
            this.f_U.add(ChunkPos.pack(var5.f_a >> 4, var5.f_c >> 4));
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (var2 != this.f_R) {
            this.f_R = var2;
            this.a();
            this.f_G.clear();
         }

         List var3 = this.f_o.get();
         boolean var4 = this.f_q.get();
         if (!var3.equals(this.f_P) || var4 != this.f_Q) {
            this.f_P = new ArrayList<>(var3);
            this.f_Q = var4;
            this.f_N.clear();
            this.f_N.addAll(var3);
            this.a();
         }

         if (this.f_N.isEmpty()) {
            this.f_H.a();
            this.f_G.clear();
         } else {
            if (++this.f_V >= 10) {
               this.f_V = 0;
               this.a(var2);
            }

            LongIterator var5 = this.f_U.iterator();

            while (var5.hasNext()) {
               long var6 = (Long)var5.next();
               this.f_I.add(var6);
            }

            this.f_U.clear();

            for (int var11 = 0; var11 < this.f_I.size(); var11++) {
               long var13 = this.f_I.getLong(var11);
               List<OreRadar.I_b> var8 = (List<OreRadar.I_b>)this.f_D.remove(var13);
               if (var8 != null) {
                  this.f_T = this.f_T - var8.size();
                  this.f_M = true;

                  for (OreRadar.I_b var10 : var8) {
                     this.f_J.put(BlockPos.asLong(var10.f_a, var10.f_b, var10.f_c), var10.f_e);
                  }
               }

               this.a(var13);
            }

            this.f_I.clear();
            this.f_H.a(var1x -> {
               if (this.f_q.get() && this.f_D.containsKey(var1x)) {
                  this.f_I.add(var1x);
               }
            });

            Long var12;
            while ((var12 = this.f_G.poll()) != null) {
               this.f_I.add(var12);
            }

            if (--this.f_S <= 0) {
               this.f_S = 20;
               this.b(var2);
            }

            int var14 = 24;

            while (var14 > 0 && !this.f_E.isEmpty()) {
               long var7 = this.f_E.dequeueLong();
               this.f_F.remove(var7);
               var14 -= this.a(var2, var7);
            }

            if (this.f_E.isEmpty()) {
               this.f_J.clear();
            }

            if (this.f_M) {
               this.f_M = false;
               this.b();
            }
         }
      }
   }

   private void a(long var1) {
      if (this.f_F.add(var1)) {
         this.f_E.enqueue(var1);
      }
   }

   private void b(ClientLevel var1) {
      int var2 = this.mc.player.getBlockX() >> 4;
      int var3 = this.mc.player.getBlockZ() >> 4;
      int var4 = this.f_p.get() + 15 >> 4;
      ObjectIterator var5 = this.f_D.long2ObjectEntrySet().fastIterator();

      while (var5.hasNext()) {
         Entry var6 = (Entry)var5.next();
         long var7 = var6.getLongKey();
         int var9 = ChunkPos.getX(var7);
         int var10 = ChunkPos.getZ(var7);
         if (Math.abs(var9 - var2) > var4 + 1 || Math.abs(var10 - var3) > var4 + 1 || !var1.getChunkSource().hasChunk(var9, var10)) {
            if (!((List)var6.getValue()).isEmpty()) {
               this.f_T = this.f_T - ((List)var6.getValue()).size();
               this.f_M = true;
            }

            var5.remove();
         }
      }

      if (!this.f_W.isEmpty() && this.f_T < this.f_r.get()) {
         LongIterator var13 = this.f_W.iterator();

         while (var13.hasNext()) {
            long var15 = (Long)var13.next();
            if (this.f_D.containsKey(var15)) {
               this.f_I.add(var15);
            }
         }

         this.f_W.clear();
      }

      for (int var14 = 0; var14 <= var4; var14++) {
         for (int var16 = -var14; var16 <= var14; var16++) {
            for (int var8 = -var14; var8 <= var14; var8++) {
               if (Math.max(Math.abs(var16), Math.abs(var8)) == var14) {
                  int var17 = var2 + var16;
                  int var18 = var3 + var8;
                  long var11 = ChunkPos.pack(var17, var18);
                  if (!this.f_D.containsKey(var11) && var1.getChunkSource().hasChunk(var17, var18)) {
                     this.a(var11);
                  }
               }
            }
         }
      }
   }

   private int a(ClientLevel var1, long var2) {
      int var4 = ChunkPos.getX(var2);
      int var5 = ChunkPos.getZ(var2);
      LevelChunk var6 = var1.getChunkSource().getChunk(var4, var5, ChunkStatus.FULL, false);
      if (var6 == null) {
         return 0;
      }

      int var7 = this.mc.player.getBlockX() >> 4;
      int var8 = this.mc.player.getBlockZ() >> 4;
      int var9 = this.f_p.get() + 15 >> 4;
      if (Math.abs(var4 - var7) <= var9 + 1 && Math.abs(var5 - var8) <= var9 + 1) {
         ArrayList var10 = new ArrayList(0);
         LevelChunkSection[] var11 = var6.getSections();
         int var12 = 1;
         boolean var13 = false;
         boolean var14 = this.f_q.get();
         int var15 = this.f_r.get();
         MutableBlockPos var16 = new MutableBlockPos();
         long var17 = System.currentTimeMillis();

         label82:
         for (int var19 = 0; var19 < var11.length; var19++) {
            LevelChunkSection var20 = var11[var19];
            if (var20 != null && !var20.hasOnlyAir() && var20.maybeHas(this.f_O)) {
               var12++;
               int var21 = var1.getSectionYFromSectionIndex(var19) << 4;

               for (int var22 = 0; var22 < 16; var22++) {
                  for (int var23 = 0; var23 < 16; var23++) {
                     for (int var24 = 0; var24 < 16; var24++) {
                        BlockState var25 = var20.getBlockState(var24, var22, var23);
                        if (this.f_N.contains(var25.getBlock())) {
                           var16.set((var4 << 4) + var24, var21 + var22, (var5 << 4) + var23);
                           if (!var14 || a(var1, var16)) {
                              if (this.f_T + var10.size() >= var15) {
                                 var13 = true;
                                 break label82;
                              }

                              long var26 = this.f_J.isEmpty() ? var17 : this.f_J.getOrDefault(var16.asLong(), var17);
                              var10.add(new OreRadar.I_b(var16.getX(), var16.getY(), var16.getZ(), var25.getBlock(), var26));
                           }
                        }
                     }
                  }
               }
            }
         }

         this.f_D.put(var2, var10);
         if (var13) {
            this.f_W.add(var2);
         } else {
            this.f_W.remove(var2);
         }

         if (!var10.isEmpty()) {
            this.f_T = this.f_T + var10.size();
            this.f_M = true;
         }

         return var12;
      } else {
         return 0;
      }
   }

   private static boolean a(ClientLevel var0, MutableBlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      MutableBlockPos var5 = new MutableBlockPos();

      for (Direction var9 : Direction.values()) {
         var5.set(var2 + var9.getStepX(), var3 + var9.getStepY(), var4 + var9.getStepZ());
         if (var5.getX() >> 4 == var2 >> 4 && var5.getZ() >> 4 == var4 >> 4 || var0.getChunkSource().hasChunk(var5.getX() >> 4, var5.getZ() >> 4)) {
            BlockState var10 = var0.getBlockState(var5);
            if (var10.isAir() || !var10.getFluidState().isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   private void b() {
      this.f_K.clear();
      this.f_L.clear();
      HashMap<Block, double[]> var1 = new HashMap<>();
      ObjectIterator var2 = this.f_D.values().iterator();

      while (var2.hasNext()) {
         List<OreRadar.I_b> var3 = (List<OreRadar.I_b>)var2.next();
         if (!var3.isEmpty()) {
            this.f_K.addAll(var3);
            var1.clear();

            for (OreRadar.I_b var5 : var3) {
               double[] var6 = var1.computeIfAbsent(var5.f_d, var0 -> new double[]{0.0, -1.0E9, 0.0, 0.0});
               var6[0] += var5.f_a + 0.5;
               var6[1] = Math.max(var6[1], var5.f_b + 1.0);
               var6[2] += var5.f_c + 0.5;
               var6[3]++;
            }

            for (java.util.Map.Entry<Block, double[]> var11 : var1.entrySet()) {
               double[] var12 = (double[])var11.getValue();
               int var7 = (int)var12[3];
               String var8 = ((Block)var11.getKey()).getName().getString();
               String var9 = var7 > 1 ? var8 + " ×" + var7 : var8;
               this.f_L.add(new OreRadar.I_c(new Vec3(var12[0] / var7, var12[1] + 0.6, var12[2] / var7), var9, (Block)var11.getKey()));
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_K.isEmpty() && this.mc.player != null) {
         long var2 = System.currentTimeMillis();
         double var4 = var2 / 1000.0;
         Vec3 var6 = var1.f_b;
         double var7 = this.f_p.get().intValue();
         float var9 = this.f_u.get().intValue() / 100.0F;
         float var10 = this.f_v.get().floatValue();
         boolean var11 = this.f_w.get();
         boolean var12 = this.f_x.get();
         Vec3 var13 = null;
         if (this.f_y.get()) {
            Camera var14 = this.mc.gameRenderer.mainCamera();
            var13 = var6.add(Vec3.directionFromRotation(var14.xRot(), var14.yRot()));
         }

         float var43 = this.f_A.get().intValue() / 100.0F;
         float var15 = this.f_z.get().floatValue();
         int var16 = 0;

         for (int var17 = this.f_K.size(); var16 < var17; var16++) {
            OreRadar.I_b var18 = this.f_K.get(var16);
            double var19 = var18.f_a + 0.5;
            double var21 = var18.f_b + 0.5;
            double var23 = var18.f_c + 0.5;
            double var25 = var19 - var6.x;
            double var27 = var21 - var6.y;
            double var29 = var23 - var6.z;
            double var31 = Math.sqrt(var25 * var25 + var27 * var27 + var29 * var29);
            if (!(var31 > var7 * 1.15)) {
               float var33 = Math.min(1.0F, (float)(var2 - var18.f_e) / 420.0F);
               float var34 = a(var33);
               double var35 = 0.5 * var34 - 0.002;
               if (!(var35 <= 0.01)) {
                  AABB var37 = new AABB(var19 - var35, var21 - var35, var23 - var35, var19 + var35, var21 + var35, var23 + var35);
                  int var38 = this.a(var18.f_d);
                  float var39 = 1.0F;
                  if (var12) {
                     float var40 = (float)a(var7 * 0.35, var7, var31);
                     var39 = 1.0F - 0.6F * var40;
                  }

                  var39 *= Math.min(1.0F, var33 * 2.0F);
                  float var51 = var11 ? (float)(0.5 + 0.5 * Math.sin(var4 * 2.4 + (var18.f_a * 0.37 + var18.f_c * 0.61 + var18.f_b * 0.23))) : 0.5F;
                  if (var1.f_a.isVisible(var37)) {
                     int var41 = com.duelsenjoyer.client.util.Render2DUtil.a(var38, var9 * var39 * (0.7F + 0.6F * var51));
                     int var42 = com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var38, -1, 0.25F * var51), var39 * (0.75F + 0.25F * var51));
                     com.duelsenjoyer.client.util.Render3DUtil.a(var37, var9 > 0.0F ? var41 : 0, var42, var10, true);
                  }

                  if (var13 != null) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(var13, new Vec3(var19, var21, var23), com.duelsenjoyer.client.util.Render2DUtil.a(var38, var43 * var39), var15, true);
                  }
               }
            }
         }

         if (this.f_B.get()) {
            float var44 = this.f_C.get().floatValue() * 0.32F;

            for (OreRadar.I_c var46 : this.f_L) {
               double var47 = Math.sqrt(var46.a.distanceToSqr(var6));
               if (!(var47 > var7 * 1.15)) {
                  float var48 = var44 * (float)Math.max(1.0, var47 / 9.0);
                  float var22 = var12 ? 1.0F - 0.5F * (float)a(var7 * 0.5, var7, var47) : 1.0F;
                  int var49 = com.duelsenjoyer.client.util.Render2DUtil.a(this.a(var46.c), -1, 0.35F);
                  com.duelsenjoyer.client.util.Render3DUtil.a(var46.b, var46.a, com.duelsenjoyer.client.util.Render2DUtil.a(var49, var22), var48, true);
               }
            }
         }
      }
   }

   private int a(Block var1) {
      return switch ((OreRadar.I_a)this.f_s.get()) {
         case PerBlock -> b(var1);
         case Theme -> com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         case Custom -> this.f_t.get().b() | 0xFF000000;
      };
   }

   private static int b(Block var0) {
      if (var0 == Blocks.ANCIENT_DEBRIS) {
         return -34243;
      }

      if (var0 == Blocks.DIAMOND_ORE || var0 == Blocks.DEEPSLATE_DIAMOND_ORE) {
         return -11669249;
      }

      if (var0 == Blocks.EMERALD_ORE || var0 == Blocks.DEEPSLATE_EMERALD_ORE) {
         return -12714118;
      }

      if (var0 == Blocks.GOLD_ORE || var0 == Blocks.DEEPSLATE_GOLD_ORE || var0 == Blocks.NETHER_GOLD_ORE) {
         return -11203;
      }

      if (var0 == Blocks.IRON_ORE || var0 == Blocks.DEEPSLATE_IRON_ORE) {
         return -1522520;
      }

      if (var0 == Blocks.REDSTONE_ORE || var0 == Blocks.DEEPSLATE_REDSTONE_ORE) {
         return -49843;
      }

      if (var0 == Blocks.LAPIS_ORE || var0 == Blocks.DEEPSLATE_LAPIS_ORE) {
         return -12751873;
      }

      if (var0 == Blocks.COAL_ORE || var0 == Blocks.DEEPSLATE_COAL_ORE) {
         return -7697766;
      }

      if (var0 == Blocks.COPPER_ORE || var0 == Blocks.DEEPSLATE_COPPER_ORE) {
         return -24725;
      }

      if (var0 == Blocks.NETHER_QUARTZ_ORE) {
         return -856346;
      }

      if (var0 == Blocks.SPAWNER || var0 == Blocks.TRIAL_SPAWNER) {
         return -45614;
      }

      if (var0 == Blocks.VAULT) {
         return -4616961;
      }

      int var1 = var0.defaultMapColor().col;
      return var1 == 0 ? -1 : 0xFF000000 | var1;
   }

   private static float a(float var0) {
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   private static double a(double var0, double var2, double var4) {
      double var6 = Math.max(0.0, Math.min(1.0, (var4 - var0) / (var2 - var0)));
      return var6 * var6 * (3.0 - 2.0 * var6);
   }

   public enum I_a {
      PerBlock("Per Block"),
      Theme("Theme"),
      Custom("Custom");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_b {
      final int f_a;
      final int f_b;
      final int f_c;
      final Block f_d;
      final long f_e;

      I_b(int var1, int var2, int var3, Block var4, long var5) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
         this.f_e = var5;
      }
   }

   private record I_c(Vec3 a, String b, Block c) {
   }
}
