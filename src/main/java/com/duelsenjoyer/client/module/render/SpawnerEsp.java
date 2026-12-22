package com.duelsenjoyer.client.module.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SpawnerEsp extends com.duelsenjoyer.client.module.Module {
   private static final Logger f_m = LoggerFactory.getLogger("duelsenjoyer/spawner-esp");
   private static final AtomicBoolean f_n = new AtomicBoolean();
   private static final ExecutorService f_o = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "duelsenjoyer-spawner-esp");
      var1.setDaemon(true);
      return var1;
   });
   private static SpawnerEsp f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final List<com.duelsenjoyer.client.setting.Setting<Boolean>> f_x = new ArrayList<>();
   private final List<com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor>> f_y = new ArrayList<>();
   private final Map<String, Long2ByteOpenHashMap> f_z = new HashMap<>();
   private volatile Map<String, Long2ByteOpenHashMap> f_A;
   private boolean f_B;
   private boolean f_C;
   private ClientLevel f_D;
   private String f_E;
   private Long2ByteOpenHashMap f_F;
   private boolean f_G;
   private long f_H;
   private int f_I;
   private final LongOpenHashSet f_J = new LongOpenHashSet();

   public SpawnerEsp() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "spawner-esp",
         "Spawner ESP",
         "Shows every monster spawner like the WindSMP bypass shows storage: found the moment its chunk loads, sorted by mob (zombie, skeleton, silverfish, ...), each type on / off with its own or the theme colour, and still shown after the chunk unloads."
      );
      f_p = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Spawner types");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Colors");
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("render-distance")
            .title("Render distance")
            .description("Cached spawners are drawn up to this many chunks away, also when the chunk is not loaded any more.")
            .defaultValue(Integer.valueOf(32))
            .range(4, 64)
            .sliderRange(4, 64)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fill-opacity")
            .title("Fill opacity")
            .description("Opacity of the box fill in percent (0 = outline only).")
            .defaultValue(Double.valueOf(18.0))
            .range(0.0, 80.0)
            .sliderRange(0.0, 80.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").title("Tracers").description("Lines from your crosshair to each shown spawner.").defaultValue(false).build());
      this.f_t = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tags").title("Tags").description("Name of the mob and distance above each spawner.").defaultValue(true).build());
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("announce")
            .title("Announce")
            .description("Small message at the top of the screen when a new spawner of a shown type is found.")
            .defaultValue(true)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("clear-cache")
            .title("Clear cache")
            .description("Forgets every saved spawner of this server and dimension.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.b();
                  this.a().set(false);
               }
            })
            .build()
      );

      for (SpawnerEsp.I_a var7 : SpawnerEsp.I_a.VALUES) {
         this.f_x
            .add(
               var2.add(
                  new com.duelsenjoyer.client.setting.BoolSetting.Builder()
                     .name("show-" + var7.key)
                     .title(var7.label)
                     .description("Shows " + var7.label.toLowerCase(Locale.ROOT) + " spawners.")
                     .defaultValue(true)
                     .build()
               )
            );
      }

      this.f_w = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("match-theme")
            .title("Match Theme")
            .description("Colours every type in shades of the theme (primary to secondary). Off = your own colour per type below.")
            .defaultValue(true)
            .build()
      );

      for (SpawnerEsp.I_a var12 : SpawnerEsp.I_a.VALUES) {
         int var8 = var12.rgb;
         this.f_y
            .add(
               var3.add(
                  new com.duelsenjoyer.client.setting.ColorSetting.Builder()
                     .name(var12.key + "-color")
                     .title(var12.label + " colour")
                     .description("Colour of " + var12.label.toLowerCase(Locale.ROOT) + " spawners.")
                     .defaultValue(var8 >> 16 & 0xFF, var8 >> 8 & 0xFF, var8 & 0xFF, 255)
                     .visible(() -> !this.f_w.get())
                     .build()
               )
            );
      }

      if (f_n.compareAndSet(false, true)) {
         ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1x) -> {
            SpawnerEsp var2x = f_p;
            if (var2x != null && var2x.isActive()) {
               try {
                  var2x.a(var0, var1x);
               } catch (Throwable var4) {
                  f_m.debug("chunk capture failed", var4);
               }
            }
         });
      }
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> a() {
      return this.f_v;
   }

   @Override
   public void onActivate() {
      this.d();
      this.f_I = 0;
   }

   @Override
   public void onDeactivate() {
      this.t();
   }

   private static SpawnerEsp.I_a a(ClientLevel var0, SpawnerBlockEntity var1) {
      Entity var2;
      try {
         var2 = var1.getSpawner().getOrCreateDisplayEntity(var0, var1.getBlockPos());
      } catch (Throwable var4) {
         var2 = null;
      }

      if (var2 == null) {
         return SpawnerEsp.I_a.EMPTY;
      } else {
         EntityType var3 = var2.getType();
         if (var3 == EntityTypes.ZOMBIE) {
            return SpawnerEsp.I_a.ZOMBIE;
         } else if (var3 == EntityTypes.SKELETON) {
            return SpawnerEsp.I_a.SKELETON;
         } else if (var3 == EntityTypes.SPIDER) {
            return SpawnerEsp.I_a.SPIDER;
         } else if (var3 == EntityTypes.CAVE_SPIDER) {
            return SpawnerEsp.I_a.CAVE_SPIDER;
         } else if (var3 == EntityTypes.SILVERFISH) {
            return SpawnerEsp.I_a.SILVERFISH;
         } else if (var3 == EntityTypes.BLAZE) {
            return SpawnerEsp.I_a.BLAZE;
         } else {
            return var3 == EntityTypes.MAGMA_CUBE ? SpawnerEsp.I_a.MAGMA_CUBE : SpawnerEsp.I_a.OTHER;
         }
      }
   }

   private void a(ClientLevel var1, LevelChunk var2) {
      if (this.b(var1)) {
         Long2ByteOpenHashMap var3 = new Long2ByteOpenHashMap();

         for (BlockEntity var5 : var2.getBlockEntities().values()) {
            if (var5 instanceof SpawnerBlockEntity var6 && var2.getBlockState(var6.getBlockPos()).is(Blocks.SPAWNER)) {
               var3.put(var6.getBlockPos().asLong(), (byte)a(var1, var6).ordinal());
            }
         }

         ObjectIterator var11 = var3.long2ByteEntrySet().iterator();

         while (var11.hasNext()) {
            Entry var12 = (Entry)var11.next();
            long var13 = var12.getLongKey();
            byte var8 = var12.getByteValue();
            boolean var9 = this.f_F.containsKey(var13);
            byte var10 = var9 ? this.f_F.get(var13) : -1;
            if (!var9 || var10 != var8 && var8 != SpawnerEsp.I_a.EMPTY.ordinal()) {
               this.f_F.put(var13, var8);
               this.f_G = true;
               if (!var9) {
                  this.a(var13, SpawnerEsp.I_a.VALUES[var8]);
               }
            }
         }
      }
   }

   private void a(ClientLevel var1) {
      MutableBlockPos var2 = new MutableBlockPos();
      ObjectIterator var3 = this.f_F.long2ByteEntrySet().iterator();

      while (var3.hasNext()) {
         var2.set(((Entry)var3.next()).getLongKey());
         LevelChunk var4 = var1.getChunkSource().getChunk(var2.getX() >> 4, var2.getZ() >> 4, ChunkStatus.FULL, false);
         if (var4 != null && !var4.getBlockState(var2).is(Blocks.SPAWNER)) {
            var3.remove();
            this.f_G = true;
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.BlockUpdateEvent var1) {
      if (this.f_F != null && this.mc.level == this.f_D && !var1.f_b.is(Blocks.SPAWNER)) {
         long var2 = var1.f_a.asLong();
         if (this.f_F.containsKey(var2)) {
            this.f_F.remove(var2);
            this.f_G = true;
         }
      }
   }

   private void a(long var1, SpawnerEsp.I_a var3) {
      if (this.f_u.get() && this.f_x.get(var3.ordinal()).get() && this.mc.player != null && this.f_J.add(var1)) {
         BlockPos var4 = BlockPos.of(var1);
         double var5 = Math.sqrt(a(var4.getX() + 0.5 - this.mc.player.getX()) + a(var4.getZ() + 0.5 - this.mc.player.getZ()));
         com.duelsenjoyer.client.util.HudToast.a(
            com.duelsenjoyer.client.Lang.a(var3.label) + " " + com.duelsenjoyer.client.Lang.a("Spawner") + " · " + Math.round(var5) + "m",
            new ItemStack(Items.SPAWNER)
         );
      }
   }

   private boolean b(ClientLevel var1) {
      if (!this.f_C) {
         this.e();
         if (!this.f_C) {
            return false;
         }
      }

      if (var1 != this.f_D || this.f_F == null) {
         this.f_D = var1;
         String var2 = com.duelsenjoyer.client.util.EntityUtil.e();
         this.f_E = var2 + "|" + var1.dimension().identifier();
         com.duelsenjoyer.client.util.EntityUtil.a(this.f_z, this.f_E);
         this.f_F = this.f_z.computeIfAbsent(this.f_E, var0 -> new Long2ByteOpenHashMap());
         this.f_J.clear();
      }

      return true;
   }

   private void b() {
      if (this.f_F != null) {
         this.f_F.clear();
         this.f_J.clear();
         this.f_G = true;
         this.t();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         this.e();
         if (this.b(var2)) {
            if (--this.f_I <= 0) {
               this.f_I = 10;
               int var3 = this.mc.player.getBlockX() >> 4;
               int var4 = this.mc.player.getBlockZ() >> 4;
               int var5 = this.mc.options.getEffectiveRenderDistance() + 1;

               for (int var6 = -var5; var6 <= var5; var6++) {
                  for (int var7 = -var5; var7 <= var5; var7++) {
                     LevelChunk var8 = var2.getChunkSource().getChunk(var3 + var6, var4 + var7, ChunkStatus.FULL, false);
                     if (var8 != null) {
                        this.a(var2, var8);
                     }
                  }
               }

               this.a(var2);
            }

            long var9 = System.currentTimeMillis();
            if (this.f_G && var9 - this.f_H > 15000L) {
               this.t();
            }
         }
      }
   }

   private int a(SpawnerEsp.I_a var1) {
      if (!this.f_w.get()) {
         return this.f_y.get(var1.ordinal()).get().b() | 0xFF000000;
      }

      int var2 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      int var3 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
      float var4 = (float)var1.ordinal() / (SpawnerEsp.I_a.VALUES.length - 1);
      int var5 = com.duelsenjoyer.client.util.Render2DUtil.a(var2, var3, var4);
      return var1.ordinal() % 2 == 0 ? var5 : com.duelsenjoyer.client.util.Render2DUtil.a(var5, -1, 0.25F);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.mc.player != null && this.f_F != null && !this.f_F.isEmpty()) {
         Vec3 var2 = var1.f_b;
         double var3 = this.f_q.get().intValue() * 16.0;
         float var5 = (float)(this.f_r.get() / 100.0);
         Vec3 var6 = null;
         if (this.f_s.get()) {
            Camera var7 = this.mc.gameRenderer.mainCamera();
            var6 = var2.add(Vec3.directionFromRotation(var7.xRot(), var7.yRot()));
         }

         int[] var34 = new int[SpawnerEsp.I_a.VALUES.length];
         boolean[] var8 = new boolean[SpawnerEsp.I_a.VALUES.length];

         for (SpawnerEsp.I_a var12 : SpawnerEsp.I_a.VALUES) {
            var34[var12.ordinal()] = this.a(var12);
            var8[var12.ordinal()] = this.f_x.get(var12.ordinal()).get();
         }

         ObjectIterator var35 = this.f_F.long2ByteEntrySet().iterator();

         while (var35.hasNext()) {
            Entry var36 = (Entry)var35.next();
            byte var37 = var36.getByteValue();
            if (var37 >= 0 && var37 < var8.length && var8[var37]) {
               long var38 = var36.getLongKey();
               double var14 = BlockPos.getX(var38);
               double var16 = BlockPos.getY(var38);
               double var18 = BlockPos.getZ(var38);
               double var20 = Math.sqrt(a(var14 + 0.5 - var2.x) + a(var18 + 0.5 - var2.z));
               if (!(var20 > var3)) {
                  int var22 = var34[var37];
                  float var23 = 1.0F - 0.5F * (float)Math.max(0.0, Math.min(1.0, (var20 - var3 * 0.6) / (var3 * 0.4)));
                  AABB var24 = new AABB(var14, var16, var18, var14 + 1.0, var16 + 1.0, var18 + 1.0);
                  Vec3 var25 = var24.getCenter();
                  if (var6 != null) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(var6, var25, com.duelsenjoyer.client.util.Render2DUtil.a(var22, 0.7F * var23), 1.2F, true);
                  }

                  if (var1.f_a.isVisible(var24)) {
                     int var26 = var5 > 0.0F ? com.duelsenjoyer.client.util.Render2DUtil.a(var22, var5 * var23) : 0;
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var24,
                        var26,
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var22, -1, 0.15F), 0.9F * var23),
                        var20 > 64.0 ? 1.2F : 1.6F,
                        true
                     );
                     if (this.f_t.get()) {
                        Vec3 var27 = new Vec3(var14 + 0.5, var16 + 1.6, var18 + 0.5);
                        double var28 = Math.sqrt(var27.distanceToSqr(var2));
                        float var30 = 0.3F * (float)Math.max(1.0, var28 / 9.0);
                        double var31 = Math.sqrt(a(var14 + 0.5 - this.mc.player.getX()) + a(var18 + 0.5 - this.mc.player.getZ()));
                        String var33 = com.duelsenjoyer.client.Lang.a(SpawnerEsp.I_a.VALUES[var37].label) + " · " + Math.round(var31) + "m";
                        com.duelsenjoyer.client.util.Render3DUtil.a(
                           var33, var27, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var22, -1, 0.45F), 0.95F * var23), var30, true
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static double a(double var0) {
      return var0 * var0;
   }

   private static Path c() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("spawner-cache.json");
   }

   private void d() {
      if (!this.f_B) {
         this.f_B = true;
         f_o.execute(
            () -> {
               HashMap var1 = new HashMap();

               try {
                  Path var2 = c();
                  if (Files.exists(var2)) {
                     try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
                        JsonObject var4 = JsonParser.parseReader(var3).getAsJsonObject();
                        JsonObject var5 = var4.has("worlds") ? var4.getAsJsonObject("worlds") : new JsonObject();

                        for (java.util.Map.Entry var7 : var5.entrySet()) {
                           JsonArray var8 = ((JsonElement)var7.getValue()).getAsJsonArray();
                           Long2ByteOpenHashMap var9 = new Long2ByteOpenHashMap();

                           for (int var10 = 0; var10 + 3 < var8.size(); var10 += 4) {
                              int var11 = var8.get(var10 + 3).getAsInt();
                              if (var11 >= 0 && var11 < SpawnerEsp.I_a.VALUES.length) {
                                 var9.put(
                                    BlockPos.asLong(var8.get(var10).getAsInt(), var8.get(var10 + 1).getAsInt(), var8.get(var10 + 2).getAsInt()), (byte)var11
                                 );
                              }
                           }

                           var1.put((String)var7.getKey(), var9);
                        }
                     }
                  }
               } catch (Throwable var14) {
                  f_m.warn("could not read spawner cache", var14);
               }

               this.f_A = var1;
            }
         );
      }
   }

   private void e() {
      if (!this.f_C) {
         this.d();
         Map<String, Long2ByteOpenHashMap> var1 = this.f_A;
         if (var1 != null) {
            for (java.util.Map.Entry<String, Long2ByteOpenHashMap> var3 : var1.entrySet()) {
               Long2ByteOpenHashMap var4 = this.f_z.get(var3.getKey());
               if (var4 != null) {
                  ((Long2ByteOpenHashMap)var3.getValue()).putAll(var4);
               }
            }

            this.f_z.putAll(var1);
            this.f_C = true;
            this.f_F = null;
         }
      }
   }

   private void t() {
      if (this.f_C) {
         this.f_G = false;
         this.f_H = System.currentTimeMillis();
         StringBuilder var1 = new StringBuilder(4096).append("{\"version\":1,\"worlds\":{");
         boolean var2 = true;

         for (java.util.Map.Entry var4 : this.f_z.entrySet()) {
            if (!var2) {
               var1.append(',');
            }

            var2 = false;
            var1.append(new JsonPrimitive((String)var4.getKey()).toString());
            var1.append(":[");
            boolean var5 = true;
            ObjectIterator var6 = ((Long2ByteOpenHashMap)var4.getValue()).long2ByteEntrySet().iterator();

            while (var6.hasNext()) {
               Entry var7 = (Entry)var6.next();
               if (!var5) {
                  var1.append(',');
               }

               var5 = false;
               long var8 = var7.getLongKey();
               var1.append(BlockPos.getX(var8))
                  .append(',')
                  .append(BlockPos.getY(var8))
                  .append(',')
                  .append(BlockPos.getZ(var8))
                  .append(',')
                  .append(var7.getByteValue());
            }

            var1.append(']');
         }

         var1.append("}}");
         String var10 = var1.toString();
         f_o.execute(() -> {
            try {
               Path var1x = c();
               Files.createDirectories(var1x.getParent());
               Path var2x = var1x.resolveSibling("spawner-cache.json.tmp");
               Files.writeString(var2x, var10, StandardCharsets.UTF_8);
               com.duelsenjoyer.client.util.ServerUtil.a(var2x, var1x);
            } catch (Throwable var3) {
               f_m.warn("could not write spawner cache", var3);
            }
         });
      }
   }

   public enum I_a {
      ZOMBIE("zombie", "Zombie", 5025616),
      SKELETON("skeleton", "Skeleton", 14737632),
      SPIDER("spider", "Spider", 12000284),
      CAVE_SPIDER("cave-spider", "Cave Spider", 44225),
      SILVERFISH("silverfish", "Silverfish", 9479342),
      BLAZE("blaze", "Blaze", 16757504),
      MAGMA_CUBE("magma-cube", "Magma Cube", 16733986),
      OTHER("other", "Other mobs", 11225020),
      EMPTY("empty", "Empty / unknown", 7697781);

      static final SpawnerEsp.I_a[] VALUES = values();
      final String key;
      final String label;
      final int rgb;

      I_a(String var3, String var4, int var5) {
         this.key = var3;
         this.label = var4;
         this.rgb = var5;
      }
   }
}
