package com.duelsenjoyer.client.util;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.LongConsumer;
import net.minecraft.world.level.ChunkPos;

public final class ChunkQueueUtil {
   private static final int f_a = 20;
   private final ConcurrentLinkedQueue<Long> f_b = new ConcurrentLinkedQueue<>();
   private final Long2IntOpenHashMap f_c = new Long2IntOpenHashMap();

   public void a(int var1, int var2) {
      this.f_b.add(ChunkPos.pack(var1 - 1, var2));
      this.f_b.add(ChunkPos.pack(var1 + 1, var2));
      this.f_b.add(ChunkPos.pack(var1, var2 - 1));
      this.f_b.add(ChunkPos.pack(var1, var2 + 1));
   }

   public void a(LongConsumer var1) {
      Long var2;
      while ((var2 = this.f_b.poll()) != null) {
         this.f_c.put(var2.longValue(), 20);
      }

      if (!this.f_c.isEmpty()) {
         ObjectIterator var3 = this.f_c.long2IntEntrySet().fastIterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            int var5 = var4.getIntValue() - 1;
            if (var5 <= 0) {
               long var6 = var4.getLongKey();
               var3.remove();
               var1.accept(var6);
            } else {
               var4.setValue(var5);
            }
         }
      }
   }

   public void a() {
      this.f_b.clear();
      this.f_c.clear();
   }
}
