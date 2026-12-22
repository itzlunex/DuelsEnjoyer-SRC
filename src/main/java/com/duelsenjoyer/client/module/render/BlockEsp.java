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
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockEsp extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 24;
   private static final int f_n = 20;
   private final com.duelsenjoyer.client.setting.Setting<List<Block>> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<BlockEsp.I_d> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<BlockEsp.I_a> f_u;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_E;
   private final Long2ObjectOpenHashMap<List<BlockEsp.I_b>> f_F = new Long2ObjectOpenHashMap();
   private final LongArrayFIFOQueue f_G = new LongArrayFIFOQueue();
   private final LongOpenHashSet f_H = new LongOpenHashSet();
   private final ConcurrentLinkedQueue<Long> f_I = new ConcurrentLinkedQueue<>();
   private final com.duelsenjoyer.client.util.ChunkQueueUtil f_J = new com.duelsenjoyer.client.util.ChunkQueueUtil();
   private final LongArrayList f_K = new LongArrayList();
   private final Long2LongOpenHashMap f_L = new Long2LongOpenHashMap();
   private final List<BlockEsp.I_b> f_M = new ArrayList<>();
   private final List<BlockEsp.I_c> f_N = new ArrayList<>();
   private boolean f_O;
   private final Set<Block> f_P = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Predicate<BlockState> f_Q = var1x -> this.f_P.contains(var1x.getBlock());
   private List<Block> f_R = new ArrayList<>();
   private boolean f_S;
   private ClientLevel f_T;
   private int f_U;
   private int f_V;
   private final LongOpenHashSet f_W = new LongOpenHashSet();
   private int f_X;
   private final LongOpenHashSet f_Y = new LongOpenHashSet();
   private static final AABB f_Z = new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

   public BlockEsp() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "block-esp",
         "Highlights any blocks you pick through walls: box, outline, fill or glow, with optional tracers and labels."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Tracers");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Labels");
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BlockListSetting.Builder()
            .name("blocks")
            .description("Every block in this list is highlighted. Pick any block of the game.")
            .defaultValue(Blocks.RESPAWN_ANCHOR, Blocks.ANVIL, Blocks.CHIPPED_ANVIL, Blocks.DAMAGED_ANVIL, Blocks.END_PORTAL_FRAME, Blocks.CRAFTING_TABLE)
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
                     .name("style"))
                  .description("Box = fill and outline. Outline = edges only. Fill = filling only. Glow = soft layered halo. Corners = only the corners."))
               .defaultValue(BlockEsp.I_d.Box))
            .build()
      );
      this.f_t = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").description("Boxes stay visible behind blocks.").defaultValue(true).build());
      this.f_u = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("Per Block = a fitting colour for every block. Theme = your GUI accent colour. Custom = the colour below."))
               .defaultValue(BlockEsp.I_a.PerBlock))
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("custom-color")
            .description("Colour used in Custom mode.")
            .defaultValue(255, 140, 60, 255)
            .visible(() -> this.f_u.get() == BlockEsp.I_a.Custom)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder().name("fill-opacity").description("Strength of the box filling in percent.").defaultValue(Integer.valueOf(22)).range(0, 100).sliderRange(0, 80).build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("line-width").description("Thickness of the box outline.").defaultValue(Double.valueOf(2.0)).range(0.5, 6.0).sliderRange(0.5, 4.0).decimalPlaces(1).build()
      );
      this.f_y = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pulse").description("Boxes gently breathe.").defaultValue(true).build());
      this.f_z = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("distance-fade").description("Far away blocks get softer.").defaultValue(true).build());
      this.f_A = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").description("Draws a line from your crosshair to every block.").defaultValue(false).build());
      this.f_B = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("tracer-width")
            .description("Thickness of the tracer lines.")
            .defaultValue(Double.valueOf(1.5))
            .range(0.5, 5.0)
            .sliderRange(0.5, 4.0)
            .decimalPlaces(1)
            .visible(() -> this.f_A.get())
            .build()
      );
      this.f_C = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tracer-opacity")
            .description("Strength of the tracer lines in percent.")
            .defaultValue(Integer.valueOf(60))
            .range(5, 100)
            .sliderRange(5, 100)
            .visible(() -> this.f_A.get())
            .build()
      );
      this.f_D = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("labels").description("Shows the block name and count above every group of blocks.").defaultValue(false).build());
      this.f_E = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("label-scale")
            .description("Size of the labels.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.4, 3.0)
            .sliderRange(0.5, 2.0)
            .decimalPlaces(1)
            .visible(() -> this.f_D.get())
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
      this.f_I.clear();
      this.f_T = null;
   }

   private void a() {
      this.f_Y.clear();
      this.f_F.clear();
      this.f_G.clear();
      this.f_H.clear();
      this.f_K.clear();
      this.f_W.clear();
      this.f_L.clear();
      this.f_M.clear();
      this.f_N.clear();
      this.f_V = 0;
      this.f_U = 0;
      this.f_O = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundLevelChunkWithLightPacket var2) {
         this.f_I.add(ChunkPos.pack(var2.x(), var2.z()));
         this.f_J.a(var2.x(), var2.z());
      } else if (var1.f_a instanceof ClientboundBlockUpdatePacket var3) {
         this.f_I.add(ChunkPos.pack(var3.getPos()));
      } else if (var1.f_a instanceof ClientboundSectionBlocksUpdatePacket var4) {
         long[] var8 = new long[]{-9223372036854775808L};
         var4.runUpdates((var1x, var2x) -> {
            if (var8[0] == -9223372036854775808L) {
               var8[0] = ChunkPos.pack(var1x);
            }
         });
         if (var8[0] != -9223372036854775808L) {
            this.f_I.add(var8[0]);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.BlockUpdateEvent var1) {
      if (!this.f_P.isEmpty() && this.mc.level == this.f_T) {
         int var2 = var1.f_a.getX();
         int var3 = var1.f_a.getY();
         int var4 = var1.f_a.getZ();
         long var5 = ChunkPos.pack(var2 >> 4, var4 >> 4);
         boolean var7 = this.f_P.contains(var1.f_b.getBlock());
         boolean var8 = false;
         List var9 = (List)this.f_F.get(var5);
         if (var9 != null && !var9.isEmpty()) {
            for (int var10 = var9.size() - 1; var10 >= 0; var10--) {
               BlockEsp.I_b var11 = (BlockEsp.I_b)var9.get(var10);
               if (var11.f_a == var2 && var11.f_b == var3 && var11.f_c == var4) {
                  var8 = true;
                  if (var11.f_d != var1.f_b.getBlock()) {
                     var9.remove(var10);
                     this.f_V--;
                     this.f_M.remove(var11);
                     this.f_O = true;
                  }
                  break;
               }
            }
         }

         if (var7 || var8 || this.f_q.get()) {
            this.f_W.add(var5);
         }

         if (this.f_q.get()) {
            int var12 = var2 & 15;
            int var13 = var4 & 15;
            if (var12 == 0) {
               this.f_W.add(ChunkPos.pack((var2 >> 4) - 1, var4 >> 4));
            }

            if (var12 == 15) {
               this.f_W.add(ChunkPos.pack((var2 >> 4) + 1, var4 >> 4));
            }

            if (var13 == 0) {
               this.f_W.add(ChunkPos.pack(var2 >> 4, (var4 >> 4) - 1));
            }

            if (var13 == 15) {
               this.f_W.add(ChunkPos.pack(var2 >> 4, (var4 >> 4) + 1));
            }
         }
      }
   }

   private void a(ClientLevel var1) {
      MutableBlockPos var2 = new MutableBlockPos();
      int var3 = 0;

      for (int var4 = this.f_M.size(); var3 < var4; var3++) {
         BlockEsp.I_b var5 = this.f_M.get(var3);
         if (var1.getChunkSource().hasChunk(var5.f_a >> 4, var5.f_c >> 4) && !var1.getBlockState(var2.set(var5.f_a, var5.f_b, var5.f_c)).is(var5.f_d)) {
            this.f_W.add(ChunkPos.pack(var5.f_a >> 4, var5.f_c >> 4));
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (var2 != this.f_T) {
            this.f_T = var2;
            this.a();
            this.f_I.clear();
         }

         List var3 = this.f_o.get();
         boolean var4 = this.f_q.get();
         if (!var3.equals(this.f_R) || var4 != this.f_S) {
            this.f_R = new ArrayList<>(var3);
            this.f_S = var4;
            this.f_P.clear();
            this.f_P.addAll(var3);
            this.a();
         }

         if (this.f_P.isEmpty()) {
            this.f_J.a();
            this.f_I.clear();
         } else {
            if (++this.f_X >= 10) {
               this.f_X = 0;
               this.a(var2);
            }

            LongIterator var5 = this.f_W.iterator();

            while (var5.hasNext()) {
               long var6 = (Long)var5.next();
               this.f_K.add(var6);
            }

            this.f_W.clear();

            for (int var11 = 0; var11 < this.f_K.size(); var11++) {
               long var13 = this.f_K.getLong(var11);
               List<BlockEsp.I_b> var8 = (List<BlockEsp.I_b>)this.f_F.remove(var13);
               if (var8 != null) {
                  this.f_V = this.f_V - var8.size();
                  this.f_O = true;

                  for (BlockEsp.I_b var10 : var8) {
                     this.f_L.put(BlockPos.asLong(var10.f_a, var10.f_b, var10.f_c), var10.f_e);
                  }
               }

               this.a(var13);
            }

            this.f_K.clear();
            this.f_J.a(var1x -> {
               if (this.f_q.get() && this.f_F.containsKey(var1x)) {
                  this.f_K.add(var1x);
               }
            });

            Long var12;
            while ((var12 = this.f_I.poll()) != null) {
               this.f_K.add(var12);
            }

            if (--this.f_U <= 0) {
               this.f_U = 20;
               this.b(var2);
            }

            int var14 = 24;

            while (var14 > 0 && !this.f_G.isEmpty()) {
               long var7 = this.f_G.dequeueLong();
               this.f_H.remove(var7);
               var14 -= this.a(var2, var7);
            }

            if (this.f_G.isEmpty()) {
               this.f_L.clear();
            }

            if (this.f_O) {
               this.f_O = false;
               this.b();
            }
         }
      }
   }

   private void a(long var1) {
      if (this.f_H.add(var1)) {
         this.f_G.enqueue(var1);
      }
   }

   private void b(ClientLevel var1) {
      int var2 = this.mc.player.getBlockX() >> 4;
      int var3 = this.mc.player.getBlockZ() >> 4;
      int var4 = this.f_p.get() + 15 >> 4;
      ObjectIterator var5 = this.f_F.long2ObjectEntrySet().fastIterator();

      while (var5.hasNext()) {
         Entry var6 = (Entry)var5.next();
         long var7 = var6.getLongKey();
         int var9 = ChunkPos.getX(var7);
         int var10 = ChunkPos.getZ(var7);
         if (Math.abs(var9 - var2) > var4 + 1 || Math.abs(var10 - var3) > var4 + 1 || !var1.getChunkSource().hasChunk(var9, var10)) {
            if (!((List)var6.getValue()).isEmpty()) {
               this.f_V = this.f_V - ((List)var6.getValue()).size();
               this.f_O = true;
            }

            var5.remove();
         }
      }

      if (!this.f_Y.isEmpty() && this.f_V < this.f_r.get()) {
         LongIterator var13 = this.f_Y.iterator();

         while (var13.hasNext()) {
            long var15 = (Long)var13.next();
            if (this.f_F.containsKey(var15)) {
               this.f_K.add(var15);
            }
         }

         this.f_Y.clear();
      }

      for (int var14 = 0; var14 <= var4; var14++) {
         for (int var16 = -var14; var16 <= var14; var16++) {
            for (int var8 = -var14; var8 <= var14; var8++) {
               if (Math.max(Math.abs(var16), Math.abs(var8)) == var14) {
                  int var17 = var2 + var16;
                  int var18 = var3 + var8;
                  long var11 = ChunkPos.pack(var17, var18);
                  if (!this.f_F.containsKey(var11) && var1.getChunkSource().hasChunk(var17, var18)) {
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

         label87:
         for (int var19 = 0; var19 < var11.length; var19++) {
            LevelChunkSection var20 = var11[var19];
            if (var20 != null && !var20.hasOnlyAir() && var20.maybeHas(this.f_Q)) {
               var12++;
               int var21 = var1.getSectionYFromSectionIndex(var19) << 4;

               for (int var22 = 0; var22 < 16; var22++) {
                  for (int var23 = 0; var23 < 16; var23++) {
                     for (int var24 = 0; var24 < 16; var24++) {
                        BlockState var25 = var20.getBlockState(var24, var22, var23);
                        if (this.f_P.contains(var25.getBlock())) {
                           var16.set((var4 << 4) + var24, var21 + var22, (var5 << 4) + var23);
                           if (!var14 || a(var1, var16)) {
                              if (this.f_V + var10.size() >= var15) {
                                 var13 = true;
                                 break label87;
                              }

                              long var26 = this.f_L.isEmpty() ? var17 : this.f_L.getOrDefault(var16.asLong(), var17);
                              VoxelShape var28 = var25.getShape(var1, var16);
                              AABB var29 = var28.isEmpty() ? f_Z : var28.bounds();
                              var10.add(new BlockEsp.I_b(var16.getX(), var16.getY(), var16.getZ(), var25.getBlock(), var26, var29));
                           }
                        }
                     }
                  }
               }
            }
         }

         this.f_F.put(var2, var10);
         if (var13) {
            this.f_Y.add(var2);
         } else {
            this.f_Y.remove(var2);
         }

         if (!var10.isEmpty()) {
            this.f_V = this.f_V + var10.size();
            this.f_O = true;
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
      this.f_M.clear();
      this.f_N.clear();
      HashMap<Block, double[]> var1 = new HashMap<>();
      ObjectIterator var2 = this.f_F.values().iterator();

      while (var2.hasNext()) {
         List<BlockEsp.I_b> var3 = (List<BlockEsp.I_b>)var2.next();
         if (!var3.isEmpty()) {
            this.f_M.addAll(var3);
            var1.clear();

            for (BlockEsp.I_b var5 : var3) {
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
               this.f_N.add(new BlockEsp.I_c(new Vec3(var12[0] / var7, var12[1] + 0.6, var12[2] / var7), var9, (Block)var11.getKey()));
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_M.isEmpty() && this.mc.player != null) {
         long var2 = System.currentTimeMillis();
         double var4 = var2 / 1000.0;
         Vec3 var6 = var1.f_b;
         double var7 = this.f_p.get().intValue();
         float var9 = this.f_w.get().intValue() / 100.0F;
         float var10 = this.f_x.get().floatValue();
         boolean var11 = this.f_y.get();
         boolean var12 = this.f_z.get();
         BlockEsp.I_d var13 = this.f_s.get();
         boolean var14 = this.f_t.get();
         Vec3 var15 = null;
         if (this.f_A.get()) {
            Camera var16 = this.mc.gameRenderer.mainCamera();
            var15 = var6.add(Vec3.directionFromRotation(var16.xRot(), var16.yRot()));
         }

         float var56 = this.f_C.get().intValue() / 100.0F;
         float var17 = this.f_B.get().floatValue();
         int var18 = 0;

         for (int var19 = this.f_M.size(); var18 < var19; var18++) {
            BlockEsp.I_b var20 = this.f_M.get(var18);
            double var21 = var20.f_a + 0.5;
            double var23 = var20.f_b + 0.5;
            double var25 = var20.f_c + 0.5;
            double var27 = var21 - var6.x;
            double var29 = var23 - var6.y;
            double var31 = var25 - var6.z;
            double var33 = Math.sqrt(var27 * var27 + var29 * var29 + var31 * var31);
            if (!(var33 > var7 * 1.15)) {
               float var35 = Math.min(1.0F, (float)(var2 - var20.f_e) / 420.0F);
               float var36 = a(var35);
               if (!(var36 <= 0.02F)) {
                  AABB var37 = var20.f_f;
                  double var38 = var20.f_a + (var37.minX + var37.maxX) * 0.5;
                  double var40 = var20.f_b + (var37.minY + var37.maxY) * 0.5;
                  double var42 = var20.f_c + (var37.minZ + var37.maxZ) * 0.5;
                  double var44 = (var37.maxX - var37.minX) * 0.5 * var36 + 0.002;
                  double var46 = (var37.maxY - var37.minY) * 0.5 * var36 + 0.002;
                  double var48 = (var37.maxZ - var37.minZ) * 0.5 * var36 + 0.002;
                  AABB var50 = new AABB(var38 - var44, var40 - var46, var42 - var48, var38 + var44, var40 + var46, var42 + var48);
                  int var51 = this.a(var20.f_d);
                  float var52 = 1.0F;
                  if (var12) {
                     float var53 = (float)a(var7 * 0.35, var7, var33);
                     var52 = 1.0F - 0.6F * var53;
                  }

                  var52 *= Math.min(1.0F, var35 * 2.0F);
                  float var64 = var11 ? (float)(0.5 + 0.5 * Math.sin(var4 * 2.4 + (var20.f_a * 0.37 + var20.f_c * 0.61 + var20.f_b * 0.23))) : 0.5F;
                  float var54 = var11 ? 0.7F + 0.6F * var64 : 1.0F;
                  if (var1.f_a.isVisible(var50.inflate(0.3))) {
                     int var55 = com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var51, -1, 0.25F * var64), var52 * (0.75F + 0.25F * var64));
                     switch (var13) {
                        case Box:
                           com.duelsenjoyer.client.util.Render3DUtil.a(var50, a(var51, var9 * var52 * var54), var55, var10, var14);
                           break;
                        case Outline:
                           com.duelsenjoyer.client.util.Render3DUtil.a(var50, 0, var55, var10, var14);
                           break;
                        case Fill:
                           com.duelsenjoyer.client.util.Render3DUtil.a(var50, a(var51, Math.max(0.08F, var9) * var52 * var54), 0, 1.0F, var14);
                           break;
                        case Glow:
                           com.duelsenjoyer.client.util.Render3DUtil.a(var50.inflate(0.16 + 0.04 * var64), a(var51, 0.04F * var52), 0, 1.0F, var14);
                           com.duelsenjoyer.client.util.Render3DUtil.a(var50.inflate(0.07 + 0.02 * var64), a(var51, 0.09F * var52), 0, 1.0F, var14);
                           com.duelsenjoyer.client.util.Render3DUtil.a(
                              var50,
                              a(var51, Math.max(0.1F, var9) * var52 * var54),
                              com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var51, -1, 0.3F), 0.9F * var52),
                              var10,
                              var14
                           );
                           break;
                        case Corners:
                           a(var50, var55, var10, var14);
                     }
                  }

                  if (var15 != null) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(var15, new Vec3(var21, var23, var25), com.duelsenjoyer.client.util.Render2DUtil.a(var51, var56 * var52), var17, true);
                  }
               }
            }
         }

         if (this.f_D.get()) {
            float var57 = this.f_E.get().floatValue() * 0.32F;

            for (BlockEsp.I_c var59 : this.f_N) {
               double var60 = Math.sqrt(var59.a.distanceToSqr(var6));
               if (!(var60 > var7 * 1.15)) {
                  float var61 = var57 * (float)Math.max(1.0, var60 / 9.0);
                  float var24 = var12 ? 1.0F - 0.5F * (float)a(var7 * 0.5, var7, var60) : 1.0F;
                  int var62 = com.duelsenjoyer.client.util.Render2DUtil.a(this.a(var59.c), -1, 0.35F);
                  com.duelsenjoyer.client.util.Render3DUtil.a(var59.b, var59.a, com.duelsenjoyer.client.util.Render2DUtil.a(var62, var24), var61, true);
               }
            }
         }
      }
   }

   private int a(Block var1) {
      return switch ((BlockEsp.I_a)this.f_u.get()) {
         case PerBlock -> b(var1);
         case Theme -> com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         case Custom -> this.f_v.get().b() | 0xFF000000;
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

   private static int a(int var0, float var1) {
      return var1 < 0.004F ? 0 : com.duelsenjoyer.client.util.Render2DUtil.a(var0, var1);
   }

   private static void a(AABB var0, int var1, float var2, boolean var3) {
      double var4 = (var0.maxX - var0.minX) * 0.28;
      double var6 = (var0.maxY - var0.minY) * 0.28;
      double var8 = (var0.maxZ - var0.minZ) * 0.28;

      for (int var10 = 0; var10 < 8; var10++) {
         double var11 = (var10 & 1) == 0 ? var0.minX : var0.maxX;
         double var13 = (var10 & 2) == 0 ? var0.minY : var0.maxY;
         double var15 = (var10 & 4) == 0 ? var0.minZ : var0.maxZ;
         double var17 = (var10 & 1) == 0 ? var4 : -var4;
         double var19 = (var10 & 2) == 0 ? var6 : -var6;
         double var21 = (var10 & 4) == 0 ? var8 : -var8;
         Vec3 var23 = new Vec3(var11, var13, var15);
         com.duelsenjoyer.client.util.Render3DUtil.a(var23, new Vec3(var11 + var17, var13, var15), var1, var2, var3);
         com.duelsenjoyer.client.util.Render3DUtil.a(var23, new Vec3(var11, var13 + var19, var15), var1, var2, var3);
         com.duelsenjoyer.client.util.Render3DUtil.a(var23, new Vec3(var11, var13, var15 + var21), var1, var2, var3);
      }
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
      final AABB f_f;

      I_b(int var1, int var2, int var3, Block var4, long var5, AABB var7) {
         this.f_f = var7;
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
         this.f_e = var5;
      }
   }

   private record I_c(Vec3 a, String b, Block c) {
   }

   public enum I_d {
      Box,
      Outline,
      Fill,
      Glow,
      Corners;
   }
}
