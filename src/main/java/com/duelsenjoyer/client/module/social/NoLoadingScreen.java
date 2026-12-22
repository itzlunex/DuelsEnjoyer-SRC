package com.duelsenjoyer.client.module.social;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public final class NoLoadingScreen extends com.duelsenjoyer.client.module.Module {
   private static NoLoadingScreen f_m;
   private static Field f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.settings
      .getDefaultGroup()
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("skip-chunk-wait")
            .title("Skip Chunk Wait")
            .description(
               "Does not wait until the chunk you stand in is built: the screen closes as soon as the chunks around you have arrived. Off = only the extra close delay is skipped."
            )
            .defaultValue(true)
            .build()
      );
   private static Object f_p;
   private static long f_q;

   public NoLoadingScreen() {
      super(
         com.duelsenjoyer.client.module.Category.MISC,
         "no-loading-screen",
         "No Loading Screen",
         "Skips the loading screen on join, respawn and dimension change as far as possible, so you are in the world as fast as possible."
      );
      f_m = this;
   }

   public static boolean a(LevelLoadTracker var0) {
      NoLoadingScreen var1 = f_m;
      if (var1 != null && var1.isActive()) {
         Object var2;
         try {
            Field var3 = f_n;
            if (var3 == null) {
               var3 = LevelLoadTracker.class.getDeclaredField("clientState");
               var3.setAccessible(true);
               f_n = var3;
            }

            var2 = var3.get(var0);
         } catch (ReflectiveOperationException var4) {
            return false;
         }

         if (var2 == null) {
            return false;
         }

         String var5 = var2.getClass().getSimpleName();
         return var5.equals("ClientLevelReady") || var1.f_o.get() && var5.equals("WaitingForPlayerChunk") && a();
      } else {
         return false;
      }
   }

   public static boolean a(Object var0) {
      if (a()) {
         return false;
      }

      long var1 = System.nanoTime();
      if (f_p != var0) {
         f_p = var0;
         f_q = var1;
      }

      return var1 - f_q < 5000000000L;
   }

   private static boolean a() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.player != null && var0.level != null) {
         int var1 = var0.player.getBlockX() >> 4;
         int var2 = var0.player.getBlockZ() >> 4;

         for (int var3 = var1 - 1; var3 <= var1 + 1; var3++) {
            for (int var4 = var2 - 1; var4 <= var2 + 1; var4++) {
               if (var0.level.getChunkSource().getChunk(var3, var4, ChunkStatus.FULL, false) == null) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
