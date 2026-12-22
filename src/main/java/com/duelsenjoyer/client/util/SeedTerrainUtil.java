package com.duelsenjoyer.client.util;

import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

public final class SeedTerrainUtil {
   public static final int f_a = -64;
   public static final int f_b = 384;
   private static final ExecutorService f_d = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "duelsenjoyer-seed-terrain");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   public final long f_c;
   private volatile NoiseBasedChunkGenerator f_e;
   private volatile RandomState f_f;
   private volatile String f_g;
   private volatile boolean f_h;
   private final LevelHeightAccessor f_i = LevelHeightAccessor.create(-64, 384);

   public SeedTerrainUtil(long var1) {
      this.f_c = var1;
      f_d.execute(this::d);
   }

   private void d() {
      if (!this.f_h) {
         try {
            Provider var1 = VanillaRegistries.createWorldLookup();
            Reference var2 = var1.lookupOrThrow(Registries.NOISE_SETTINGS).getOrThrow(NoiseGeneratorSettings.OVERWORLD);
            Reference var3 = var1.lookupOrThrow(Registries.BIOME).getOrThrow(Biomes.PLAINS);
            this.f_f = RandomState.create(var1.lookupOrThrow(Registries.NOISE), this.f_c, (NoiseGeneratorSettings)var2.value());
            this.f_e = new NoiseBasedChunkGenerator(new FixedBiomeSource(var3), var2);
            if (this.f_h) {
               this.a();
            }
         } catch (Throwable var4) {
            this.f_g = var4.getClass().getSimpleName() + (var4.getMessage() == null ? "" : ": " + var4.getMessage());
         }
      }
   }

   public void a() {
      this.f_h = true;
      this.f_e = null;
      this.f_f = null;
   }

   public boolean b() {
      return this.f_e != null;
   }

   public String c() {
      return this.f_g;
   }

   public CompletableFuture<boolean[]> a(int var1, int var2) {
      return CompletableFuture.supplyAsync(() -> {
         NoiseBasedChunkGenerator var3 = this.f_e;
         RandomState var4 = this.f_f;
         if (var3 != null && var4 != null && !this.f_h) {
            NoiseColumn var5 = var3.getBaseColumn(var1, var2, this.f_i, var4);
            boolean[] var6 = new boolean[384];

            for (int var7 = 0; var7 < 384; var7++) {
               BlockState var8 = var5.getBlock(-64 + var7);
               var6[var7] = !var8.isAir() && var8.getFluidState().isEmpty();
            }

            return var6;
         } else {
            return null;
         }
      }, f_d);
   }

   public static OptionalLong a(String var0) {
      if (var0 == null) {
         return OptionalLong.empty();
      }

      String var1 = var0.trim();
      if (var1.isEmpty()) {
         return OptionalLong.empty();
      }

      try {
         return OptionalLong.of(Long.parseLong(var1));
      } catch (NumberFormatException var3) {
         return OptionalLong.of(var1.hashCode());
      }
   }
}
