package com.duelsenjoyer.client.util.world;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public final class WorldD {
   private static final Predicate<BlockState> f_a = var0 -> var0.is(Blocks.ANCIENT_DEBRIS);
   private final Long2ObjectOpenHashMap<LongArrayList> f_b = new Long2ObjectOpenHashMap();
   private final Long2LongOpenHashMap f_c = new Long2LongOpenHashMap();
   private int[] f_d = new int[0];
   private int f_e = -1;
   private int f_f;
   private int f_g;
   private Long f_h;
   private final LongOpenHashSet f_i = new LongOpenHashSet();
   private final LongOpenHashSet f_j = new LongOpenHashSet();

   public void a(Long var1) {
      if (!Objects.equals(var1, this.f_h)) {
         this.f_h = var1;
         if (var1 != null) {
            WorldE.a();
         }

         this.c();
      }
   }

   public int a() {
      return this.f_i.size();
   }

   public int b() {
      return this.f_j.size();
   }

   public boolean a(long var1) {
      return this.f_j.contains(var1);
   }

   public boolean b(long var1) {
      return this.f_i.contains(var1);
   }

   public static boolean a(ClientLevel var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      if (var2.is(Blocks.ANCIENT_DEBRIS)) {
         return true;
      }

      if (!var2.is(BlockTags.BASE_STONE_NETHER)) {
         return false;
      }

      MutableBlockPos var3 = new MutableBlockPos();

      for (Direction var7 : Direction.values()) {
         if (var0.getBlockState(var3.setWithOffset(var1, var7)).isAir()) {
            return false;
         }
      }

      return true;
   }

   public void c() {
      this.f_b.clear();
      this.f_c.clear();
      this.f_i.clear();
      this.f_j.clear();
      this.f_f = 0;
      this.f_g = 0;
   }

   public int d() {
      return this.f_g;
   }

   public Long2ObjectOpenHashMap<LongArrayList> e() {
      return this.f_b;
   }

   private void a(int var1) {
      if (var1 != this.f_e) {
         this.f_e = var1;
         int var2 = (2 * var1 + 1) * (2 * var1 + 1);
         int[][] var3 = new int[var2][];
         int var4 = 0;

         for (int var5 = -var1; var5 <= var1; var5++) {
            for (int var6 = -var1; var6 <= var1; var6++) {
               var3[var4++] = new int[]{var5, var6};
            }
         }

         Arrays.sort(var3, (var0, var1x) -> Integer.compare(var0[0] * var0[0] + var0[1] * var0[1], var1x[0] * var1x[0] + var1x[1] * var1x[1]));
         this.f_d = new int[var2 * 2];

         for (int var7 = 0; var7 < var2; var7++) {
            this.f_d[var7 * 2] = var3[var7][0];
            this.f_d[var7 * 2 + 1] = var3[var7][1];
         }

         this.f_f = 0;
      }
   }

   public void a(ClientLevel var1, BlockPos var2, long var3, int var5, int var6, int var7, int var8, int var9, int var10) {
      this.a(var5);
      int var11 = var2.getX() >> 4;
      int var12 = var2.getZ() >> 4;
      int var13 = this.f_d.length / 2;
      int var14 = 0;
      int var15 = 0;

      for (int var16 = 0; var16 < Math.min(9, var13) && var15 < var8; var16++) {
         var15 += this.a(var1, var11 + this.f_d[var16 * 2], var12 + this.f_d[var16 * 2 + 1], var3, var9, var6, var7);
      }

      while (var14 < var13 && var14 < 160 && var15 < var8) {
         int var22 = this.f_f;
         this.f_f = (this.f_f + 1) % var13;
         var14++;
         var15 += this.a(var1, var11 + this.f_d[var22 * 2], var12 + this.f_d[var22 * 2 + 1], var3, var10, var6, var7);
      }

      if ((var3 & 255L) == 0L && this.f_b.size() > 0) {
         ObjectIterator var23 = this.f_b.long2ObjectEntrySet().fastIterator();

         while (var23.hasNext()) {
            Entry var17 = (Entry)var23.next();
            long var18 = var17.getLongKey();
            int var20 = ChunkPos.getX(var18);
            int var21 = ChunkPos.getZ(var18);
            if (Math.abs(var20 - var11) > var5 + 2 || Math.abs(var21 - var12) > var5 + 2) {
               this.f_g = this.f_g - ((LongArrayList)var17.getValue()).size();
               var23.remove();
            }
         }
      }

      if ((var3 & 255L) == 0L) {
         this.f_c.keySet().removeIf(var3x -> Math.abs(ChunkPos.getX(var3x) - var11) > var5 + 2 || Math.abs(ChunkPos.getZ(var3x) - var12) > var5 + 2);
      }
   }

   private int a(ClientLevel var1, int var2, int var3, long var4, int var6, int var7, int var8) {
      long var9 = ChunkPos.pack(var2, var3);
      long var11 = this.f_c.getOrDefault(var9, -9223372036854775808L);
      if (var11 != -9223372036854775808L && var4 - var11 < var6) {
         return 0;
      }

      if (var1.getChunkSource().getChunk(var2, var3, ChunkStatus.FULL, false) == null) {
         return 0;
      }

      this.f_c.put(var9, var4);
      this.a(var1, var2, var3, var9, var7, var8);
      return 1;
   }

   private void a(ClientLevel var1, int var2, int var3, long var4, int var6, int var7) {
      LongArrayList var8 = (LongArrayList)this.f_b.remove(var4);
      if (var8 != null) {
         this.f_g = this.f_g - var8.size();
      }

      LevelChunk var9 = var1.getChunkSource().getChunk(var2, var3, ChunkStatus.FULL, false);
      if (var9 != null) {
         LongArrayList var10 = null;
         LevelChunkSection[] var11 = var9.getSections();
         int var12 = var1.getMinSectionY();

         for (int var13 = 0; var13 < var11.length; var13++) {
            LevelChunkSection var14 = var11[var13];
            int var15 = var12 + var13 << 4;
            if (var14 != null && !var14.hasOnlyAir() && var15 + 15 >= var6 && var15 <= var7 && var14.maybeHas(f_a)) {
               int var16 = Math.max(0, var6 - var15);
               int var17 = Math.min(15, var7 - var15);

               for (int var18 = var16; var18 <= var17; var18++) {
                  for (int var19 = 0; var19 < 16; var19++) {
                     for (int var20 = 0; var20 < 16; var20++) {
                        if (var14.getBlockState(var20, var18, var19).is(Blocks.ANCIENT_DEBRIS)) {
                           if (var10 == null) {
                              var10 = new LongArrayList(4);
                           }

                           var10.add(BlockPos.asLong((var2 << 4) + var20, var15 + var18, (var3 << 4) + var19));
                        }
                     }
                  }
               }
            }
         }

         if (this.f_h != null && WorldE.b()) {
            MutableBlockPos var21 = new MutableBlockPos();

            for (int var22 = -1; var22 <= 1; var22++) {
               for (int var23 = -1; var23 <= 1; var23++) {
                  for (long var27 : WorldE.a(this.f_h, var2 + var22, var3 + var23)) {
                     var21.set(BlockPos.getX(var27), BlockPos.getY(var27), BlockPos.getZ(var27));
                     if (var21.getX() >> 4 == var2 && var21.getZ() >> 4 == var3 && var21.getY() >= var6 && var21.getY() <= var7 && a(var1, var21)) {
                        if (var10 == null) {
                           var10 = new LongArrayList(4);
                        }

                        this.f_j.add(var27);
                        if (!var10.contains(var27)) {
                           var10.add(var27);
                           if (!var1.getBlockState(var21).is(Blocks.ANCIENT_DEBRIS)) {
                              this.f_i.add(var27);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var10 != null) {
            this.f_b.put(var4, var10);
            this.f_g = this.f_g + var10.size();
         }
      }
   }

   public void a(BlockPos var1) {
      long var2 = ChunkPos.pack(var1.getX() >> 4, var1.getZ() >> 4);
      LongArrayList var4 = (LongArrayList)this.f_b.get(var2);
      if (var4 == null) {
         var4 = new LongArrayList(4);
         this.f_b.put(var2, var4);
      }

      long var5 = var1.asLong();
      if (!var4.contains(var5)) {
         var4.add(var5);
         this.f_g++;
      }
   }

   public void b(BlockPos var1) {
      LongArrayList var2 = (LongArrayList)this.f_b.get(ChunkPos.pack(var1.getX() >> 4, var1.getZ() >> 4));
      if (var2 != null && var2.rem(var1.asLong())) {
         this.f_g--;
      }

      this.f_i.remove(var1.asLong());
      this.f_j.remove(var1.asLong());
   }
}
