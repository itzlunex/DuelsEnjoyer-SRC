package com.duelsenjoyer.client.util.world;

import com.duelsenjoyer.client.DuelsenjoyerClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.feature.AbstractOreFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class WorldE {
   private static volatile WorldE.I_a[] f_a;
   private static volatile boolean f_b;
   private static volatile String f_c;

   private WorldE() {
   }

   public static void a() {
      if (!f_b) {
         f_b = true;
         Thread var0 = new Thread(() -> {
            try {
               f_a = d();
            } catch (Throwable var1) {
               f_c = var1.toString();
               DuelsenjoyerClient.LOG.warn("DebrisSeed: feature indexes not available", var1);
            }
         }, "DuelsEnjoyer-DebrisSeed");
         var0.setDaemon(true);
         var0.setPriority(1);
         var0.start();
      }
   }

   public static boolean b() {
      return f_a != null;
   }

   public static String c() {
      return f_c;
   }

   private static WorldE.I_a[] d() {
      Provider var0 = VanillaRegistries.createWorldLookup();
      RegistryLookup var1 = var0.lookupOrThrow(Registries.PLACED_FEATURE);
      MultiNoiseBiomeSource var2 = MultiNoiseBiomeSource.createFromPreset(
         var0.lookupOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST).getOrThrow(MultiNoiseBiomeSourceParameterLists.NETHER)
      );
      List<net.minecraft.core.Holder<Biome>> var3 = List.copyOf(var2.possibleBiomes());
      List<StepFeatureData> var4 = FeatureSorter.buildFeaturesPerStep(var3, var0x -> ((Biome)var0x.value()).getGenerationSettings().features(), true);
      ArrayList<WorldE.I_a> var5 = new ArrayList<>(2);

      for (ResourceKey var7 : List.of(OrePlacements.ORE_ANCIENT_DEBRIS_LARGE, OrePlacements.ORE_ANCIENT_DEBRIS_SMALL)) {
         PlacedFeature var8 = (PlacedFeature)var1.getOrThrow(var7).value();
         int var9 = ((AbstractOreFeature)var8.feature().value()).size();

         for (int var10 = 0; var10 < var4.size(); var10++) {
            int var11 = ((StepFeatureData)var4.get(var10)).features().indexOf(var8);
            if (var11 >= 0) {
               var5.add(new WorldE.I_a(var10, var11, var9, var7 == OrePlacements.ORE_ANCIENT_DEBRIS_LARGE));
               break;
            }
         }
      }

      if (var5.size() != 2) {
         throw new IllegalStateException("debris features not found in the nether feature list");
      }

      var5.sort((var0x, var1x) -> var0x.a != var1x.a ? Integer.compare(var0x.a, var1x.a) : Integer.compare(var0x.b, var1x.b));
      return var5.toArray(new WorldE.I_a[0]);
   }

   public static Long a(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();

         try {
            return Long.parseLong(var1);
         } catch (NumberFormatException var3) {
            return (long)var1.hashCode();
         }
      } else {
         return null;
      }
   }

   public static long[] a(long var0, int var2, int var3) {
      WorldE.I_a[] var4 = f_a;
      if (var4 == null) {
         return new long[0];
      }

      WorldgenRandom var5 = new WorldgenRandom(new XoroshiroRandomSource(0L));
      int var6 = var2 << 4;
      int var7 = var3 << 4;
      long var8 = var5.setDecorationSeed(var0, var6, var7);
      long[] var10 = new long[32];
      int var11 = 0;

      for (WorldE.I_a var15 : var4) {
         var5.setFeatureSeed(var8, var15.b, var15.a);
         int var16 = var5.nextInt(16) + var6;
         int var17 = var5.nextInt(16) + var7;
         int var18 = var15.d ? 8 + var5.nextInt(9) + var5.nextInt(9) : 8 + var5.nextInt(112);
         int var19 = var5.nextInt(var15.c + 1);

         for (int var20 = 0; var20 < var19; var20++) {
            int var21 = Math.min(var20, 7);
            int var22 = Math.round((var5.nextFloat() - var5.nextFloat()) * var21);
            int var23 = Math.round((var5.nextFloat() - var5.nextFloat()) * var21);
            int var24 = Math.round((var5.nextFloat() - var5.nextFloat()) * var21);
            if (var11 == var10.length) {
               var10 = Arrays.copyOf(var10, var11 * 2);
            }

            var10[var11++] = BlockPos.asLong(var16 + var22, var18 + var23, var17 + var24);
         }
      }

      return Arrays.copyOf(var10, var11);
   }

   private record I_a(int a, int b, int c, boolean d) {
   }
}
