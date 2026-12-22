package com.duelsenjoyer.client.util;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.LongPredicate;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.ChunkPos;

public final class KeyNameUtil {
   private final LongArrayFIFOQueue f_a = new LongArrayFIFOQueue();
   private final LongOpenHashSet f_b = new LongOpenHashSet();
   private final ConcurrentLinkedQueue<Long> f_c = new ConcurrentLinkedQueue<>();
   private final LongArrayList f_d = new LongArrayList();
   private final LongArrayList f_e = new LongArrayList();

   public void a(Packet<?> var1) {
      if (var1 instanceof ClientboundLevelChunkWithLightPacket var2) {
         this.f_c.add(ChunkPos.pack(var2.x(), var2.z()));
      } else if (var1 instanceof ClientboundBlockUpdatePacket var3) {
         this.b(var3.getPos());
      } else if (var1 instanceof ClientboundSectionBlocksUpdatePacket var4) {
         long[] var5 = new long[]{-9223372036854775808L};
         var4.runUpdates((var2x, var3x) -> {
            int var4x = var2x.getX() & 15;
            int var5x = var2x.getZ() & 15;
            if (var4x != 0 && var4x != 15 && var5x != 0 && var5x != 15) {
               long var6 = ChunkPos.pack(var2x.getX() >> 4, var2x.getZ() >> 4);
               if (var6 != var5[0]) {
                  var5[0] = var6;
                  this.f_c.add(var6);
               }
            } else {
               this.b(var2x);
            }
         });
      }
   }

   public void a(BlockPos var1) {
      this.b(var1);
   }

   private void b(BlockPos var1) {
      int var2 = var1.getX() >> 4;
      int var3 = var1.getZ() >> 4;
      int var4 = var1.getX() & 15;
      int var5 = var1.getZ() & 15;
      this.f_c.add(ChunkPos.pack(var2, var3));
      if (var4 == 0) {
         this.f_c.add(ChunkPos.pack(var2 - 1, var3));
      }

      if (var4 == 15) {
         this.f_c.add(ChunkPos.pack(var2 + 1, var3));
      }

      if (var5 == 0) {
         this.f_c.add(ChunkPos.pack(var2, var3 - 1));
      }

      if (var5 == 15) {
         this.f_c.add(ChunkPos.pack(var2, var3 + 1));
      }
   }

   public LongArrayList a() {
      this.f_e.clear();
      this.f_e.addAll(this.f_d);
      this.f_d.clear();

      Long var1;
      while ((var1 = this.f_c.poll()) != null) {
         this.f_d.add(var1);
      }

      return this.f_e;
   }

   public void a(long var1) {
      if (this.f_b.add(var1)) {
         this.f_a.enqueue(var1);
      }
   }

   public boolean b() {
      return this.f_a.isEmpty();
   }

   public long c() {
      long var1 = this.f_a.dequeueLong();
      this.f_b.remove(var1);
      return var1;
   }

   public int d() {
      return this.f_a.size();
   }

   public void e() {
      this.f_a.clear();
      this.f_b.clear();
      this.f_d.clear();
      this.f_e.clear();
   }

   public void f() {
      this.e();
      this.f_c.clear();
   }

   public void a(ClientLevel var1, int var2, int var3, int var4, LongPredicate var5) {
      for (int var6 = 0; var6 <= var4; var6++) {
         for (int var7 = -var6; var7 <= var6; var7++) {
            boolean var8 = Math.abs(var7) == var6;

            for (int var9 = -var6; var9 <= var6; var9 += var8 ? 1 : 2 * var6) {
               int var10 = var2 + var7;
               int var11 = var3 + var9;
               long var12 = ChunkPos.pack(var10, var11);
               if (!var5.test(var12) && var1.getChunkSource().hasChunk(var10, var11)) {
                  this.a(var12);
               }

               if (var6 == 0) {
                  break;
               }
            }
         }
      }
   }
}
