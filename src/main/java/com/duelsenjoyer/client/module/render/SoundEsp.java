package com.duelsenjoyer.client.module.render;

import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundEventListener;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.CrafterBlock;
import net.minecraft.world.level.block.DaylightDetectorBlock;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.EndGatewayBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.ObserverBlock;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.RedstoneTorchBlock;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.SculkSensorBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.TargetBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.TripWireBlock;
import net.minecraft.world.level.block.TripWireHookBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.piston.MovingPistonBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class SoundEsp extends com.duelsenjoyer.client.module.Module {
   private static final SoundEsp.I_d[] f_m = SoundEsp.I_d.values();
   private static final int f_n = 400;
   private static final int f_o = 6000;
   private static final double f_p = 180000.0;
   private static final long f_q = 4000L;
   private static final long f_r = 10000L;
   private static final int f_s = 48;
   private static final float f_t = 232.0F;
   private static final float f_u = 62.0F;
   private static final float f_v = 0.72F;
   private static final float f_w = 0.85F;
   private static final long f_x = 20000L;
   private static final float f_y = 6.0F;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_G;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean>[] f_I;
   private final com.duelsenjoyer.client.setting.Setting<SoundEsp.I_e> f_J;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_K;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L;
   private final com.duelsenjoyer.client.setting.Setting<SoundEsp.I_b> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_O;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_P;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_Q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_R;
   private final com.duelsenjoyer.client.setting.Setting<SoundEsp.I_j> f_S;
   private final com.duelsenjoyer.client.setting.Setting<SoundEsp.I_i> f_T;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_U;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_V;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_W;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_X;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Z;
   private final com.duelsenjoyer.client.setting.Setting<SoundEsp.I_h> f_aa;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_ab;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_ac;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ad;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ae;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_af;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ag;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ah;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ai;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_aj;
   private final ConcurrentLinkedQueue<SoundEsp.I_f> f_ak = new ConcurrentLinkedQueue<>();
   private final AtomicInteger f_al = new AtomicInteger();
   private final ConcurrentHashMap<Long, Long> f_am = new ConcurrentHashMap<>();
   private final Long2ObjectOpenHashMap<SoundEsp.I_g[]> f_an = new Long2ObjectOpenHashMap();
   private final List<SoundEsp.I_g> f_ao = new ArrayList<>();
   private final List<SoundEsp.I_g> f_ap = new ArrayList<>();
   private static final Comparator<SoundEsp.I_g> f_aq = (var0, var1) -> Double.compare(var0.f_C, var1.f_C);
   private final Long2ObjectOpenHashMap<long[]> f_ar = new Long2ObjectOpenHashMap();
   private final Int2ObjectOpenHashMap<double[]> f_as = new Int2ObjectOpenHashMap();
   private final IntOpenHashSet f_at = new IntOpenHashSet();
   private final Long2ObjectOpenHashMap<double[]> f_au = new Long2ObjectOpenHashMap();
   private final Long2LongOpenHashMap f_av = new Long2LongOpenHashMap();
   private final List<SoundEsp.I_c> f_aw = new ArrayList<>();
   private long f_ax;
   private long f_ay;
   private String f_az;
   private boolean f_aA;
   private final SoundEventListener f_aB = (var1x, var2x, var3x) -> {
      try {
         this.a(var1x);
      } catch (Throwable var5x) {
      }
   };

   public SoundEsp() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "sound-esp",
         "Hears everything the server sends you: pistons, minecarts, redstone, doors, chests and more, marks the chunk and tells you when a base or farm is likely."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Categories");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Amplify");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Detection");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.settings.createGroup("Popups");
      com.duelsenjoyer.client.setting.SettingGroup var6 = this.settings.createGroup("Markers");
      this.f_z = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("range-chunks")
            .title("Range (chunks)")
            .description(
               "Detections further away than this many chunks (horizontal) are ignored. 32 = everything. This is only a filter: the server sends positional sounds only within about 16 blocks × volume (1 chunk for most sounds), block events (pistons, chests, note blocks) within 64 blocks (4 chunks) and block changes inside its view distance."
            )
            .defaultValue(Integer.valueOf(32))
            .range(1, 32)
            .sliderRange(1, 32)
            .build()
      );
      this.f_A = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ignore-own")
            .description("Ignores sounds and block changes right next to you, they are almost always your own.")
            .defaultValue(true)
            .build()
      );
      this.f_B = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("own-radius")
            .description("Radius around you that is ignored.")
            .defaultValue(Double.valueOf(5.0))
            .range(1.0, 16.0)
            .sliderRange(1.0, 12.0)
            .decimalPlaces(1)
            .visible(() -> this.f_A.get())
            .build()
      );
      this.f_H = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("clear-markers").description("Click to delete all markers and popups.").defaultValue(false).onChanged(var1x -> {
         if (var1x) {
            this.b();
            this.f_H.set(false);
         }
      }).build());
      this.f_J = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("category-colors"))
                     .title("Colours"))
                  .description(
                     "Per category = every category keeps its own colour (shown as the dot in popups). Theme = your GUI accent colours. One colour = the colour below for everything."
                  ))
               .defaultValue(SoundEsp.I_e.PerCategory))
            .build()
      );
      this.f_K = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("marker-color")
            .title("Colour")
            .description("Colour of all markers in One colour mode.")
            .defaultValue(120, 200, 255, 255)
            .visible(() -> this.f_J.get() == SoundEsp.I_e.Single)
            .build()
      );
      this.f_I = new com.duelsenjoyer.client.setting.Setting[f_m.length];

      for (SoundEsp.I_d var10 : f_m) {
         int var11 = var10.ordinal();
         this.f_I[var11] = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name(var10.setting).title(var10.label).description(var10.description).defaultValue(var10.f_on).build());
      }

      this.f_L = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("amplify")
            .description(
               "Replays detected sounds loud and close to you, from the direction they came from. Only you hear it. It can only replay what the server sent: about 16 blocks × volume for sounds, 64 blocks for block events."
            )
            .defaultValue(true)
            .build()
      );
      this.f_M = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("amplify-categories"))
                     .description(
                        "Important = base and farm signs (minecarts, pistons, redstone, doors, storage, dispensers, note blocks, portals, workstations, global events). All = every category that is on."
                     ))
                  .defaultValue(SoundEsp.I_b.Important))
               .visible(() -> this.f_L.get()))
            .build()
      );
      this.f_N = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("amplify-volume")
            .description(
               "Volume of the replayed sounds in ×. Above 1× the sound is layered (played up to 4 times at once), which really is louder than the game's 100 % limit."
            )
            .defaultValue(Double.valueOf(2.0))
            .range(0.05, 4.0)
            .sliderRange(0.05, 4.0)
            .decimalPlaces(2)
            .visible(() -> this.f_L.get())
            .build()
      );
      this.f_O = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("amplify-distance")
            .description("How many blocks from you the replayed sound plays. Smaller = louder, but less clear direction.")
            .defaultValue(Double.valueOf(2.5))
            .range(0.5, 12.0)
            .sliderRange(0.5, 10.0)
            .decimalPlaces(1)
            .visible(() -> this.f_L.get())
            .build()
      );
      this.f_P = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("amplify-min-distance")
            .description("Only sounds further away than this (blocks) are replayed, close ones are loud enough. 0 = replay everything.")
            .defaultValue(Integer.valueOf(12))
            .range(0, 256)
            .sliderRange(0, 96)
            .visible(() -> this.f_L.get())
            .build()
      );
      this.f_Q = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("amplify-cooldown")
            .description("Seconds between two replays from the same marker.")
            .defaultValue(Double.valueOf(2.0))
            .range(0.2, 60.0)
            .sliderRange(0.2, 15.0)
            .decimalPlaces(1)
            .visible(() -> this.f_L.get())
            .build()
      );
      this.f_C = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("build-threshold")
            .description("Foreign block changes a chunk needs within 10 seconds to count as building.")
            .defaultValue(Integer.valueOf(4))
            .range(1, 64)
            .sliderRange(1, 24)
            .build()
      );
      this.f_D = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("mob-crowd")
            .description("Mobs inside one chunk that count as a mob farm.")
            .defaultValue(Integer.valueOf(24))
            .range(4, 300)
            .sliderRange(8, 120)
            .build()
      );
      this.f_E = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("item-pile")
            .description("Dropped items and XP orbs inside one chunk that count as farm output.")
            .defaultValue(Integer.valueOf(60))
            .range(8, 600)
            .sliderRange(16, 300)
            .build()
      );
      this.f_F = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-markers")
            .description("Most markers kept at once. When full, the oldest and least important one is removed.")
            .defaultValue(Integer.valueOf(200))
            .range(20, 1000)
            .sliderRange(20, 500)
            .build()
      );
      this.f_G = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-age")
            .description("Minutes a marker stays after its last sound. 0 = forever.")
            .defaultValue(Integer.valueOf(0))
            .range(0, 600)
            .sliderRange(0, 240)
            .build()
      );
      this.f_R = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("popups")
            .description("Animated cards on screen with the chunk, coordinates, distance, direction and a mini map.")
            .defaultValue(true)
            .build()
      );
      this.f_S = var5.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("popup-position"))
                     .description("Where the cards appear."))
                  .defaultValue(SoundEsp.I_j.TopRight))
               .visible(() -> this.f_R.get()))
            .build()
      );
      this.f_T = var5.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("popup-level"))
                     .description("Every sound = a card for every detection. Activity / Base likely = only once a spot keeps making noise."))
                  .defaultValue(SoundEsp.I_i.Sound))
               .visible(() -> this.f_R.get()))
            .build()
      );
      this.f_U = var5.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("popup-duration")
            .description("Seconds a card stays after its last sound.")
            .defaultValue(Double.valueOf(3.5))
            .range(1.5, 30.0)
            .sliderRange(1.5, 15.0)
            .decimalPlaces(1)
            .visible(() -> this.f_R.get())
            .build()
      );
      this.f_V = var5.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("popup-scale")
            .description("Size of the cards.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.5, 2.0)
            .sliderRange(0.6, 1.6)
            .decimalPlaces(2)
            .visible(() -> this.f_R.get())
            .build()
      );
      this.f_W = var5.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-cards")
            .description("Most cards shown at once.")
            .defaultValue(Integer.valueOf(3))
            .range(1, 10)
            .sliderRange(1, 8)
            .visible(() -> this.f_R.get())
            .build()
      );
      this.f_X = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("mini-map")
            .description("Small 7×7 chunk map on every card, the detected chunk pulses.")
            .defaultValue(true)
            .visible(() -> this.f_R.get())
            .build()
      );
      this.f_Y = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("chat-log")
            .description("Writes a chat line for every new spot and every time a spot gets more important.")
            .defaultValue(false)
            .build()
      );
      this.f_Z = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("markers").description("Marks detected chunks in the world. Markers stay after the sound is over.").defaultValue(true).build()
      );
      this.f_aa = var6.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("marker-style"))
                     .description(
                        "Pulse = rings from the source. Scan = a plane sweeping the chunk. Pillars = rising corner lights. Beacon = a beam at the source. Grid = a rippling chunk grid."
                     ))
                  .defaultValue(SoundEsp.I_h.Pulse))
               .visible(() -> this.f_Z.get()))
            .build()
      );
      this.f_ab = var6.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("animation-speed")
            .description("Speed of the marker animation.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.1, 4.0)
            .sliderRange(0.25, 3.0)
            .decimalPlaces(2)
            .visible(() -> this.f_Z.get())
            .build()
      );
      this.f_ac = var6.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("line-width")
            .description("Thickness of the marker lines.")
            .defaultValue(Double.valueOf(2.0))
            .range(0.5, 6.0)
            .sliderRange(0.5, 4.0)
            .decimalPlaces(1)
            .visible(() -> this.f_Z.get())
            .build()
      );
      this.f_ad = var6.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("opacity")
            .description("Strength of the markers in percent.")
            .defaultValue(Integer.valueOf(85))
            .range(5, 100)
            .sliderRange(10, 100)
            .visible(() -> this.f_Z.get())
            .build()
      );
      this.f_af = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("fixed-height")
            .title("Fixed marker height")
            .description("Chunk squares, grid and pillars at one Y level instead of the height of the sound.")
            .defaultValue(false)
            .visible(() -> this.f_Z.get())
            .build()
      );
      this.f_ag = var6.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("marker-y")
            .title("Marker height (Y)")
            .description("Y level of the chunk markers when Fixed marker height is on.")
            .defaultValue(Integer.valueOf(64))
            .range(-64, 320)
            .sliderRange(-64, 320)
            .visible(() -> this.f_Z.get() && this.f_af.get())
            .build()
      );
      this.f_ae = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").description("Markers stay visible behind blocks.").defaultValue(true).visible(() -> this.f_Z.get()).build()
      );
      this.f_ah = var6.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("distance-fade").description("Far away markers get softer.").defaultValue(true).visible(() -> this.f_Z.get()).build());
      this.f_ai = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-label").description("Text above the source like \"Pistons ×14 · 2m ago\".").defaultValue(true).visible(() -> this.f_Z.get()).build()
      );
      this.f_aj = var6.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("label-scale")
            .description("Size of the labels.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.4, 3.0)
            .sliderRange(0.5, 2.0)
            .decimalPlaces(1)
            .visible(() -> this.f_Z.get() && this.f_ai.get())
            .build()
      );
   }

   private double a(SoundEsp.I_g var1) {
      return this.f_af.get() ? this.f_ag.get().intValue() : Math.floor(var1.f_s);
   }

   private double a() {
      return this.f_z.get().intValue() * 16.0;
   }

   @Override
   public void fromJson(JsonObject var1, boolean var2) {
      try {
         JsonObject var3 = var1.has("settings") && var1.get("settings").isJsonObject() ? var1.getAsJsonObject("settings") : null;
         if (var3 != null) {
            if (var3.has("range") && !var3.has("range-chunks")) {
               var3.addProperty("range-chunks", Math.max(1, Math.min(32, (int)Math.round(var3.get("range").getAsDouble() / 16.0))));
            }

            if (var3.has("theme-colors") && !var3.has("category-colors") && var3.get("theme-colors").getAsBoolean()) {
               var3.addProperty("category-colors", SoundEsp.I_e.Theme.name());
            }
         }
      } catch (RuntimeException var4) {
      }

      super.fromJson(var1, var2);
   }

   @Override
   public void onActivate() {
      this.f_ak.clear();
      this.f_al.set(0);
      this.f_am.clear();
      this.f_aw.clear();
      this.f_as.clear();
      this.f_ar.clear();
      this.f_av.clear();
      this.f_ax = 0L;

      try {
         this.mc.getSoundManager().addListener(this.f_aB);
         this.f_aA = true;
      } catch (Throwable var2) {
         this.f_aA = false;
      }
   }

   @Override
   public void onDeactivate() {
      if (this.f_aA) {
         try {
            this.mc.getSoundManager().removeListener(this.f_aB);
         } catch (Throwable var2) {
         }

         this.f_aA = false;
      }

      this.f_ak.clear();
      this.f_al.set(0);
      this.f_am.clear();
      this.f_aw.clear();
      this.f_as.clear();
      this.f_ar.clear();
   }

   private void b() {
      this.f_an.clear();
      this.f_ao.clear();
      this.f_ap.clear();
      this.f_aw.clear();
      this.f_ar.clear();
      this.f_av.clear();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      Packet var2 = var1.f_a;

      try {
         if (var2 instanceof ClientboundSoundPacket var3) {
            SoundEvent var9 = (SoundEvent)var3.getSound().value();
            String var10 = var9.location().getPath();
            SoundEsp.I_d var11 = a(var10);
            if (var11 != null) {
               String var12 = var11 == SoundEsp.I_d.GLOBAL ? (var10.contains("thunder") ? "Lightning strike" : "Global event") : null;
               this.a(new SoundEsp.I_f(var11, var3.getX(), var3.getY(), var3.getZ(), -1, var9, var3.getPitch(), "Sound", var10, 0, true, false, var12, false));
            }
         } else if (var2 instanceof ClientboundSoundEntityPacket var4) {
            SoundEvent var14 = (SoundEvent)var4.getSound().value();
            String var16 = var14.location().getPath();
            SoundEsp.I_d var18 = a(var16);
            if (var18 != null) {
               this.a(new SoundEsp.I_f(var18, 0.0, 0.0, 0.0, var4.getId(), var14, var4.getPitch(), "Sound", var16, 0, true, false, null, false));
            }
         } else if (var2 instanceof ClientboundBlockEventPacket var5) {
            this.a(var5);
         } else if (var2 instanceof ClientboundLevelEventPacket var6) {
            this.a(var6);
         } else if (var2 instanceof ClientboundBlockUpdatePacket var7) {
            BlockState var15 = var7.getBlockState();
            SoundEsp.I_d var17 = a(var15);
            if (var17 != null) {
               BlockPos var19 = var7.getPos();
               this.a(
                  new SoundEsp.I_f(
                     var17,
                     var19.getX() + 0.5,
                     var19.getY() + 0.5,
                     var19.getZ() + 0.5,
                     -1,
                     null,
                     1.0F,
                     "Block change",
                     b(var15),
                     1,
                     true,
                     false,
                     null,
                     var17 == SoundEsp.I_d.BUILD
                  )
               );
            }
         } else if (var2 instanceof ClientboundSectionBlocksUpdatePacket var8) {
            this.a(var8);
         }
      } catch (Throwable var13) {
      }
   }

   private void a(ClientboundBlockEventPacket var1) {
      Block var2 = var1.getBlock();
      BlockPos var3 = var1.getPos();
      SoundEvent var5 = null;
      String var6 = "Block event";
      SoundEsp.I_d var4;
      if (var2 instanceof PistonBaseBlock) {
         var4 = SoundEsp.I_d.PISTONS;
         var5 = var1.getB0() == 0 ? SoundEvents.PISTON_EXTEND : SoundEvents.PISTON_CONTRACT;
         var6 = var1.getB0() == 0 ? "Piston extended" : "Piston retracted";
      } else if (var2 instanceof NoteBlock) {
         var4 = SoundEsp.I_d.NOTE;
         var5 = (SoundEvent)SoundEvents.NOTE_BLOCK_HARP.value();
         var6 = "Note block played";
      } else if (var2 instanceof BellBlock) {
         var4 = SoundEsp.I_d.NOTE;
         var5 = SoundEvents.BELL_BLOCK;
         var6 = "Bell rung";
      } else if (var2 instanceof ChestBlock || var2 instanceof EnderChestBlock || var2 instanceof ShulkerBoxBlock) {
         if (var1.getB0() != 1 || var1.getB1() <= 0) {
            return;
         }

         var4 = SoundEsp.I_d.STORAGE;
         var5 = var2 instanceof EnderChestBlock
            ? SoundEvents.ENDER_CHEST_OPEN
            : (var2 instanceof ShulkerBoxBlock ? SoundEvents.SHULKER_BOX_OPEN : SoundEvents.CHEST_OPEN);
         var6 = "Container opened";
      } else if (var2 instanceof SpawnerBlock) {
         var4 = SoundEsp.I_d.MOB_FARMS;
         var6 = "Spawner active";
      } else if (var2 instanceof EndGatewayBlock) {
         var4 = SoundEsp.I_d.PORTALS;
         var6 = "End gateway used";
      } else {
         var4 = SoundEsp.I_d.OTHER;
      }

      this.a(
         new SoundEsp.I_f(
            var4,
            var3.getX() + 0.5,
            var3.getY() + 0.5,
            var3.getZ() + 0.5,
            -1,
            var5,
            1.0F,
            var6,
            var6.equals("Block event") ? a(var2) : null,
            0,
            true,
            false,
            null,
            false
         )
      );
   }

   private void a(ClientboundLevelEventPacket var1) {
      int var2 = var1.getType();
      BlockPos var3 = var1.getPos();
      SoundEvent var6 = null;
      boolean var7 = var1.isGlobalEvent();
      SoundEsp.I_d var4;
      String var5;
      if (var7) {
         var4 = SoundEsp.I_d.GLOBAL;

         var5 = switch (var2) {
            case 1023 -> "Wither spawned";
            case 1028 -> "Ender dragon defeated";
            case 1038 -> "End portal opened";
            default -> "Global event";
         };
         var6 = var2 == 1023 ? SoundEvents.WITHER_SPAWN : (var2 == 1028 ? SoundEvents.ENDER_DRAGON_DEATH : SoundEvents.END_PORTAL_SPAWN);
      } else {
         switch (var2) {
            case 1000:
            case 1001:
            case 1002:
            case 1004:
            case 2000:
               var4 = SoundEsp.I_d.DISPENSERS;
               var5 = "Dispenser fired";
               var6 = SoundEvents.DISPENSER_DISPENSE;
               break;
            case 1010:
               var4 = SoundEsp.I_d.NOTE;
               var5 = "Jukebox started";
               break;
            case 1022:
               var4 = SoundEsp.I_d.EXPLOSIONS;
               var5 = "Wither breaking blocks";
               break;
            case 1029:
            case 1030:
            case 1031:
               var4 = SoundEsp.I_d.WORKSTATIONS;
               var5 = "Anvil used";
               var6 = SoundEvents.ANVIL_USE;
               break;
            case 1032:
            case 1503:
            case 3000:
               var4 = SoundEsp.I_d.PORTALS;
               var5 = "Portal activity";
               break;
            case 1035:
            case 1042:
            case 1043:
            case 1044:
               var4 = SoundEsp.I_d.WORKSTATIONS;
               var5 = "Workstation used";
               break;
            case 1049:
            case 1050:
            case 2010:
               var4 = SoundEsp.I_d.DISPENSERS;
               var5 = "Crafter crafted";
               break;
            case 1500:
            case 1505:
            case 2004:
               var4 = SoundEsp.I_d.MOB_FARMS;
               var5 = var2 == 2004 ? "Spawner spawned a mob" : "Farm activity";
               break;
            case 1502:
               var4 = SoundEsp.I_d.REDSTONE;
               var5 = "Redstone torch burnt out";
               break;
            case 2002:
            case 2007:
               var4 = SoundEsp.I_d.PLAYERS;
               var5 = "Potion splashed";
               break;
            case 2014:
               var4 = SoundEsp.I_d.BUILD;
               var5 = "Block broken";
               var6 = SoundEvents.STONE_BREAK;
               break;
            default:
               var4 = SoundEsp.I_d.OTHER;
               var5 = "World event";
         }
      }

      this.a(new SoundEsp.I_f(var4, var3.getX() + 0.5, var3.getY() + 0.5, var3.getZ() + 0.5, -1, var6, 1.0F, var5, null, 0, true, var7, var7 ? var5 : null, false));
   }

   private void a(ClientboundSectionBlocksUpdatePacket var1) {
      int[] var2 = new int[f_m.length];
      BlockPos[] var3 = new BlockPos[f_m.length];
      BlockState[] var4 = new BlockState[f_m.length];
      var1.runUpdates((var3x, var4x) -> {
         SoundEsp.I_d var5x = a(var4x);
         if (var5x != null) {
            int var6x = var5x.ordinal();
            if (var2[var6x]++ == 0) {
               var3[var6x] = var3x.immutable();
               var4[var6x] = var4x;
            }
         }
      });

      for (int var5 = 0; var5 < f_m.length; var5++) {
         if (var2[var5] != 0) {
            BlockPos var6 = var3[var5];
            SoundEsp.I_d var7 = f_m[var5];
            this.a(
               new SoundEsp.I_f(
                  var7,
                  var6.getX() + 0.5,
                  var6.getY() + 0.5,
                  var6.getZ() + 0.5,
                  -1,
                  null,
                  1.0F,
                  "Block change",
                  (var2[var5] > 1 ? var2[var5] + "× " : "") + b(var4[var5]),
                  var2[var5],
                  true,
                  false,
                  null,
                  var7 == SoundEsp.I_d.BUILD
               )
            );
         }
      }
   }

   private void a(SoundInstance var1) {
      if (!(var1 instanceof SoundEsp.I_a) && !(var1 instanceof TickableSoundInstance)) {
         if (!var1.isRelative() && var1.getAttenuation() != Attenuation.NONE) {
            SoundSource var2 = var1.getSource();
            if (var2 != SoundSource.MUSIC && var2 != SoundSource.UI && var2 != SoundSource.MASTER) {
               Identifier var3 = var1.getIdentifier();
               String var4 = var3.getPath();
               SoundEsp.I_d var5 = a(var4);
               if (var5 != null && this.f_I[var5.ordinal()].get()) {
                  double var6 = var1.getX();
                  double var8 = var1.getY();
                  double var10 = var1.getZ();
                  Long var12 = this.f_am.get(a(ChunkPos.pack((int)Math.floor(var6) >> 4, (int)Math.floor(var10) >> 4), var5));
                  if (var12 == null || System.currentTimeMillis() - var12 >= 4000L) {
                     this.a(
                        new SoundEsp.I_f(
                           var5,
                           var6,
                           var8,
                           var10,
                           -1,
                           SoundEvent.createVariableRangeEvent(var3),
                           var1.getPitch(),
                           "Client sound",
                           var4,
                           0,
                           false,
                           false,
                           null,
                           false
                        )
                     );
                  }
               }
            }
         }
      }
   }

   private void a(SoundEsp.I_f var1) {
      if (this.f_I[var1.f_a.ordinal()].get() && this.f_al.get() < 6000) {
         if (var1.f_k && var1.f_e < 0) {
            long var2 = ChunkPos.pack((int)Math.floor(var1.f_b) >> 4, (int)Math.floor(var1.f_d) >> 4);
            this.f_am.put(a(var2, var1.f_a), System.currentTimeMillis());
         }

         this.f_al.incrementAndGet();
         this.f_ak.add(var1);
      }
   }

   private static long a(long var0, SoundEsp.I_d var2) {
      return var0 * 31L + var2.ordinal();
   }

   private static SoundEsp.I_d a(String var0) {
      if (var0.startsWith("music_disc") || var0.contains("jukebox")) {
         return SoundEsp.I_d.NOTE;
      }

      if (var0.startsWith("music")
         || var0.startsWith("ambient.")
         || var0.startsWith("weather.")
         || var0.startsWith("ui.toast")
         || var0.startsWith("ui.button")
         || var0.startsWith("ui.hud")) {
         return null;
      }

      if (var0.contains("minecart")) {
         return SoundEsp.I_d.MINECARTS;
      }

      if (var0.contains("piston")) {
         return SoundEsp.I_d.PISTONS;
      }

      if (var0.contains("raid.horn")) {
         return SoundEsp.I_d.MOB_FARMS;
      }

      if (var0.contains("lightning_bolt.thunder") || var0.contains("wither.spawn") || var0.contains("ender_dragon.death") || var0.contains("end_portal.spawn")) {
         return SoundEsp.I_d.GLOBAL;
      }

      if (var0.contains("door") || var0.contains("fence_gate")) {
         return SoundEsp.I_d.DOORS;
      }

      if (var0.contains("shulker_box") || var0.contains("chest") || var0.contains("barrel") || var0.contains("chiseled_bookshelf")) {
         return SoundEsp.I_d.STORAGE;
      }

      if (var0.contains("dispenser") || var0.contains("dropper") || var0.contains("crafter")) {
         return SoundEsp.I_d.DISPENSERS;
      }

      if (var0.contains("note_block") || var0.contains("bell")) {
         return SoundEsp.I_d.NOTE;
      }

      if (var0.contains("portal") || var0.contains("end_gateway")) {
         return SoundEsp.I_d.PORTALS;
      }

      if (var0.contains("explode")
         || var0.contains("tnt")
         || var0.contains("creeper.primed")
         || var0.contains("respawn_anchor")
         || var0.contains("wither.break_block")) {
         return SoundEsp.I_d.EXPLOSIONS;
      }

      if (var0.contains("anvil")
         || var0.contains("enchantment_table")
         || var0.contains("smithing_table")
         || var0.contains("grindstone")
         || var0.contains("brewing_stand")
         || var0.contains("furnace")
         || var0.contains("smoker")
         || var0.contains("campfire")
         || var0.contains("loom")
         || var0.contains("stonecutter")
         || var0.contains("cartography_table")
         || var0.contains("beacon")
         || var0.contains("conduit")
         || var0.contains("lectern")
         || var0.contains("book.page_turn")) {
         return SoundEsp.I_d.WORKSTATIONS;
      }

      if (var0.contains("comparator")
         || var0.contains("lever")
         || var0.contains("button")
         || var0.contains("pressure_plate")
         || var0.contains("tripwire")
         || var0.contains("redstone_torch")
         || var0.contains("sculk_sensor")
         || var0.contains("copper_bulb")) {
         return SoundEsp.I_d.REDSTONE;
      }

      if (var0.contains("composter")
         || var0.contains("experience_orb")
         || var0.contains("villager")
         || var0.contains("iron_golem")
         || var0.contains("chicken.egg")
         || var0.contains("spawner")) {
         return SoundEsp.I_d.MOB_FARMS;
      }

      if (var0.startsWith("entity.")) {
         if (var0.startsWith("entity.player")
            || var0.contains("generic.eat")
            || var0.contains("generic.drink")
            || var0.contains("firework_rocket")
            || var0.contains("ender_pearl")
            || var0.contains("item.pickup")
            || var0.contains("splash_potion")) {
            return SoundEsp.I_d.PLAYERS;
         } else {
            return !var0.endsWith(".hurt") && !var0.endsWith(".death") && !var0.contains(".hurt_") && !var0.contains(".death_")
               ? SoundEsp.I_d.OTHER
               : SoundEsp.I_d.MOB_FARMS;
         }
      } else if (var0.startsWith("block.")) {
         if (var0.endsWith(".step") || var0.endsWith(".fall")) {
            return SoundEsp.I_d.PLAYERS;
         } else {
            return !var0.endsWith(".break") && !var0.endsWith(".place") && !var0.endsWith(".hit") ? SoundEsp.I_d.OTHER : SoundEsp.I_d.BUILD;
         }
      } else {
         return var0.startsWith("item.") ? SoundEsp.I_d.PLAYERS : SoundEsp.I_d.OTHER;
      }
   }

   private static SoundEsp.I_d a(BlockState var0) {
      Block var1 = var0.getBlock();
      if (var1 instanceof PistonBaseBlock || var1 instanceof PistonHeadBlock || var1 instanceof MovingPistonBlock) {
         return SoundEsp.I_d.PISTONS;
      } else if (var1 instanceof DoorBlock || var1 instanceof TrapDoorBlock || var1 instanceof FenceGateBlock) {
         return SoundEsp.I_d.DOORS;
      } else if (var1 instanceof BarrelBlock) {
         return SoundEsp.I_d.STORAGE;
      } else if (var1 instanceof BaseRailBlock) {
         return SoundEsp.I_d.MINECARTS;
      } else if (var1 instanceof DispenserBlock || var1 instanceof CrafterBlock) {
         return SoundEsp.I_d.DISPENSERS;
      } else if (var1 instanceof NoteBlock || var1 instanceof BellBlock || var1 instanceof JukeboxBlock) {
         return SoundEsp.I_d.NOTE;
      } else if (var1 instanceof NetherPortalBlock) {
         return SoundEsp.I_d.PORTALS;
      } else if (var1 instanceof RedstoneWireBlock
         || var1 instanceof DiodeBlock
         || var1 instanceof ObserverBlock
         || var1 instanceof RedstoneLampBlock
         || var1 instanceof RedstoneTorchBlock
         || var1 instanceof LeverBlock
         || var1 instanceof ButtonBlock
         || var1 instanceof BasePressurePlateBlock
         || var1 instanceof HopperBlock
         || var1 instanceof DaylightDetectorBlock
         || var1 instanceof TargetBlock
         || var1 instanceof SculkSensorBlock
         || var1 instanceof TripWireBlock
         || var1 instanceof TripWireHookBlock) {
         return SoundEsp.I_d.REDSTONE;
      } else if (var1 instanceof AbstractFurnaceBlock || var1 instanceof LecternBlock || var1 instanceof BrewingStandBlock) {
         return SoundEsp.I_d.WORKSTATIONS;
      } else if (var1 instanceof ComposterBlock) {
         return SoundEsp.I_d.MOB_FARMS;
      } else {
         return var0.getFluidState().isEmpty()
               && !var0.isRandomlyTicking()
               && !(var1 instanceof BaseFireBlock)
               && !(var1 instanceof LeavesBlock)
               && !(var1 instanceof VegetationBlock)
               && !(var1 instanceof LiquidBlock)
               && !(var1 instanceof BubbleColumnBlock)
               && !(var1 instanceof BeehiveBlock)
            ? SoundEsp.I_d.BUILD
            : null;
      }
   }

   private static String b(BlockState var0) {
      return a(var0.getBlock());
   }

   private static String a(Block var0) {
      try {
         return BuiltInRegistries.BLOCK.getKey(var0).getPath();
      } catch (Throwable var2) {
         return "?";
      }
   }

   private static SoundEvent a(SoundEsp.I_d var0) {
      return switch (var0) {
         case MINECARTS -> SoundEvents.MINECART_RIDING;
         case PISTONS -> SoundEvents.PISTON_EXTEND;
         case REDSTONE -> SoundEvents.COMPARATOR_CLICK;
         case DOORS -> SoundEvents.WOODEN_DOOR_OPEN;
         case STORAGE -> SoundEvents.CHEST_OPEN;
         case DISPENSERS -> SoundEvents.DISPENSER_DISPENSE;
         case NOTE -> (SoundEvent)SoundEvents.NOTE_BLOCK_HARP.value();
         case PORTALS -> SoundEvents.END_PORTAL_FRAME_FILL;
         case MOB_FARMS -> SoundEvents.ZOMBIE_HURT;
         case EXPLOSIONS -> (SoundEvent)SoundEvents.GENERIC_EXPLODE.value();
         case WORKSTATIONS -> SoundEvents.ANVIL_USE;
         case BUILD -> SoundEvents.STONE_PLACE;
         case PLAYERS -> SoundEvents.STONE_STEP;
         case GLOBAL -> SoundEvents.BELL_BLOCK;
         case OTHER -> SoundEvents.AMETHYST_BLOCK_CHIME;
      };
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         this.f_ay++;
         long var3 = System.currentTimeMillis();
         String var5 = com.duelsenjoyer.client.util.EntityUtil.e();
         if (!var5.equals(this.f_az)) {
            this.f_az = var5;
            this.b();
         }

         String var6 = var2.dimension().identifier().toString();
         int var8 = 400;

         SoundEsp.I_f var7;
         while (var8-- > 0 && (var7 = this.f_ak.poll()) != null) {
            this.f_al.decrementAndGet();
            this.a(var2, var7, var3, var6);
         }

         this.a(var2, var3, var6);
         if (this.f_ay % 20L == 0L) {
            this.b(var3);
         }

         if (this.f_ay % 100L == 0L) {
            this.f_am.values().removeIf(var2x -> var3 - var2x > 8000L);
            ObjectIterator var9 = this.f_ar.long2ObjectEntrySet().fastIterator();

            while (var9.hasNext()) {
               if (var3 - ((long[])((Entry)var9.next()).getValue())[0] > 10000L) {
                  var9.remove();
               }
            }

            this.f_av.values().removeIf(var2x -> var3 - var2x > 60000L);
         }
      }
   }

   private void a(ClientLevel var1, SoundEsp.I_f var2, long var3, String var5) {
      if (this.f_I[var2.f_a.ordinal()].get()) {
         double var6 = var2.f_b;
         double var8 = var2.f_c;
         double var10 = var2.f_d;
         if (var2.f_e >= 0) {
            Entity var12 = var1.getEntity(var2.f_e);
            if (var12 == null || var12 == this.mc.player) {
               return;
            }

            var6 = var12.getX();
            var8 = var12.getY();
            var10 = var12.getZ();
         }

         double var24 = var6 - this.mc.player.getX();
         double var14 = var8 - this.mc.player.getY();
         double var16 = var10 - this.mc.player.getZ();
         double var18 = var24 * var24 + var16 * var16;
         if (!var2.f_l) {
            double var20 = this.a();
            if (var18 > var20 * var20) {
               return;
            }

            if (this.f_A.get()) {
               double var22 = this.f_B.get();
               if (var18 + var14 * var14 < var22 * var22) {
                  return;
               }
            }
         }

         if (var2.f_n) {
            long var25 = ChunkPos.pack((int)Math.floor(var6) >> 4, (int)Math.floor(var10) >> 4);
            long[] var27 = (long[])this.f_ar.get(var25);
            if (var27 == null) {
               var27 = new long[]{var3, 0L};
               this.f_ar.put(var25, var27);
            }

            if (var3 - var27[0] > 10000L) {
               var27[0] = var3;
               var27[1] = 0L;
            }

            var27[1] += Math.max(1, var2.f_j);
            if (var27[1] < this.f_C.get().intValue()) {
               return;
            }

            var27[1] = 0L;
         }

         boolean var26 = false;
         if (var2.f_l) {
            int var21 = this.mc.options.getEffectiveRenderDistance();
            var26 = Math.sqrt(var18) >= (var21 - 1) * 16.0;
         }

         this.a(var2, var6, var8, var10, var3, var5, var26);
      }
   }

   private void a(SoundEsp.I_f var1, double var2, double var4, double var6, long var8, String var10, boolean var11) {
      SoundEsp.I_d var12 = var1.f_a;
      int var13 = (int)Math.floor(var2) >> 4;
      int var14 = (int)Math.floor(var6) >> 4;
      long var15 = ChunkPos.pack(var13, var14) ^ var10.hashCode() * -7046029254386353131L;
      SoundEsp.I_g[] var17 = (SoundEsp.I_g[])this.f_an.get(var15);
      if (var17 == null) {
         var17 = new SoundEsp.I_g[f_m.length];
         this.f_an.put(var15, var17);
      }

      SoundEsp.I_g var18 = var17[var12.ordinal()];
      boolean var19 = var18 == null;
      if (var19) {
         this.a(var8);
         this.f_an.put(var15, var17);
         var18 = new SoundEsp.I_g(var15, var12, var10, var13, var14, var8, (int)Math.floor(var4));
         var17[var12.ordinal()] = var18;
         this.f_ao.add(var18);
      }

      int var20 = var18.f_q;
      if (var18.f_j != this.f_ay) {
         var18.f_j = this.f_ay;
         var18.f_n++;
         var18.f_o = var18.a(var8) + var12.weight;
         var18.f_p = var8;
         var18.f_q = Math.max(var18.f_q, a(var18.f_o));
      }

      var18.f_g = var8;
      var18.f_h = var8;
      var18.f_r = var2;
      var18.f_s = var4;
      var18.f_t = var6;
      var18.f_u = Math.min(var18.f_u, (int)Math.floor(var4));
      var18.f_v = Math.max(var18.f_v, (int)Math.floor(var4));
      var18.f_w = var1.f_h;
      var18.f_x = var1.f_i;
      var18.f_z = var1.f_j;
      var18.f_A = var11;
      if (var1.f_m != null) {
         var18.f_y = var1.f_m;
      }

      if (this.f_R.get() && var18.f_q >= this.f_T.get().ordinal() + 1) {
         this.a(var18, var8);
      }

      if (this.f_Y.get() && (var19 || var18.f_q > var20)) {
         double var21 = Math.sqrt(this.mc.player.distanceToSqr(var2, var4, var6));
         this.info(
            "%s",
            com.duelsenjoyer.client.Lang.a(
               "%s at chunk %d, %d (%d, %d, %d, %d m)",
               c(var18),
               var13,
               var14,
               (int)Math.floor(var2),
               (int)Math.floor(var4),
               (int)Math.floor(var6),
               Math.round(var21)
            )
         );
      }

      this.a(var18, var1, var2, var4, var6, var8);
   }

   private static int a(double var0) {
      return var0 >= 20.0 ? 3 : (var0 >= 5.0 ? 2 : 1);
   }

   private void a(long var1) {
      int var3 = this.f_F.get();

      while (this.f_ao.size() >= var3 && !this.f_ao.isEmpty()) {
         SoundEsp.I_g var4 = null;

         for (SoundEsp.I_g var6 : this.f_ao) {
            if (var4 == null || var6.f_q < var4.f_q || var6.f_q == var4.f_q && var6.f_g < var4.f_g) {
               var4 = var6;
            }
         }

         this.b(var4);
      }
   }

   private void b(SoundEsp.I_g var1) {
      var1.f_B = true;
      this.f_ao.remove(var1);
      SoundEsp.I_g[] var2 = (SoundEsp.I_g[])this.f_an.get(var1.f_a);
      if (var2 != null) {
         var2[var1.f_b.ordinal()] = null;
         boolean var3 = true;

         for (SoundEsp.I_g var7 : var2) {
            if (var7 != null) {
               var3 = false;
               break;
            }
         }

         if (var3) {
            this.f_an.remove(var1.f_a);
         }
      }
   }

   private void b(long var1) {
      int var3 = this.f_G.get();
      int var4 = this.f_F.get();

      for (int var5 = this.f_ao.size() - 1; var5 >= 0; var5--) {
         SoundEsp.I_g var6 = this.f_ao.get(var5);
         if (var3 > 0 && var1 - var6.f_g > var3 * 60000L || !this.f_I[var6.f_b.ordinal()].get()) {
            this.b(var6);
         }
      }

      while (this.f_ao.size() > var4) {
         this.a(var1);
         if (this.f_ao.size() > var4) {
            this.b(this.f_ao.get(0));
         }
      }
   }

   private void a(ClientLevel var1, long var2, String var4) {
      boolean var5 = this.f_I[SoundEsp.I_d.MINECARTS.ordinal()].get();
      boolean var6 = this.f_I[SoundEsp.I_d.MOB_FARMS.ordinal()].get() && this.f_ay % 40L == 0L;
      if (!var5 && !var6) {
         this.f_as.clear();
      } else {
         double var7 = this.mc.player.getX();
         double var9 = this.mc.player.getZ();
         double var11 = this.a();
         double var13 = var11 * var11;
         Entity var15 = this.mc.player.getVehicle();
         this.f_at.clear();
         if (var6) {
            this.f_au.clear();
         }

         for (Entity var17 : var1.entitiesForRendering()) {
            double var18 = var17.getX();
            double var20 = var17.getY();
            double var22 = var17.getZ();
            double var24 = var18 - var7;
            double var26 = var22 - var9;
            if (!(var24 * var24 + var26 * var26 > var13)) {
               if (var17 instanceof AbstractMinecart) {
                  if (var5 && var17 != var15) {
                     int var41 = var17.getId();
                     this.f_at.add(var41);
                     double[] var42 = (double[])this.f_as.get(var41);
                     if (var42 == null) {
                        this.f_as.put(var41, new double[]{var18, var20, var22, 0.0});
                     } else {
                        double var30 = var18 - var42[0];
                        double var32 = var20 - var42[1];
                        double var34 = var22 - var42[2];
                        var42[0] = var18;
                        var42[1] = var20;
                        var42[2] = var22;
                        if (var30 * var30 + var32 * var32 + var34 * var34 > 0.0016 && var2 - (long)var42[3] > 1000L) {
                           var42[3] = var2;
                           this.a(
                              var1,
                              new SoundEsp.I_f(
                                 SoundEsp.I_d.MINECARTS,
                                 var18,
                                 var20,
                                 var22,
                                 -1,
                                 SoundEvents.MINECART_RIDING,
                                 1.0F,
                                 "Moving minecart",
                                 null,
                                 0,
                                 false,
                                 false,
                                 null,
                                 false
                              ),
                              var2,
                              var4
                           );
                        }
                     }
                  }
               } else if (var6) {
                  int var28 = var17 instanceof Mob ? 0 : (!(var17 instanceof ItemEntity) && !(var17 instanceof ExperienceOrb) ? -1 : 1);
                  if (var28 >= 0) {
                     long var29 = ChunkPos.pack(var17.getBlockX() >> 4, var17.getBlockZ() >> 4);
                     double[] var31 = (double[])this.f_au.get(var29);
                     if (var31 == null) {
                        var31 = new double[7];
                        this.f_au.put(var29, var31);
                     }

                     var31[var28]++;
                     if (var17 instanceof Villager) {
                        var31[2]++;
                     }

                     var31[3] += var18;
                     var31[4] += var20;
                     var31[5] += var22;
                     var31[6]++;
                  }
               }
            }
         }

         if (var5) {
            this.f_as.keySet().removeIf(var1x -> !this.f_at.contains(var1x));
         }

         if (var6) {
            int var36 = this.f_D.get();
            int var37 = this.f_E.get();
            ObjectIterator var38 = this.f_au.long2ObjectEntrySet().fastIterator();

            while (var38.hasNext()) {
               Entry var19 = (Entry)var38.next();
               double[] var39 = (double[])var19.getValue();
               String var21;
               int var40;
               if (var39[0] >= var36) {
                  var21 = "%d mobs packed together";
                  var40 = (int)var39[0];
               } else if (var39[1] >= var37) {
                  var21 = "%d items on the ground";
                  var40 = (int)var39[1];
               } else {
                  if (!(var39[2] >= 10.0)) {
                     continue;
                  }

                  var21 = "%d villagers";
                  var40 = (int)var39[2];
               }

               long var23 = var19.getLongKey();
               if (var2 - this.f_av.getOrDefault(var23, 0L) >= 10000L) {
                  this.f_av.put(var23, var2);
                  this.a(
                     var1,
                     new SoundEsp.I_f(
                        SoundEsp.I_d.MOB_FARMS,
                        var39[3] / var39[6],
                        var39[4] / var39[6],
                        var39[5] / var39[6],
                        -1,
                        null,
                        1.0F,
                        var21,
                        null,
                        var40,
                        false,
                        false,
                        null,
                        false
                     ),
                     var2,
                     var4
                  );
               }
            }
         }
      }
   }

   private void a(SoundEsp.I_g var1, SoundEsp.I_f var2, double var3, double var5, double var7, long var9) {
      if (this.f_L.get() && (this.f_M.get() != SoundEsp.I_b.Important || var1.f_b.amp) && this.mc.player != null) {
         Vec3 var11 = this.mc.player.getEyePosition();
         double var12 = var3 - var11.x;
         double var14 = var5 - var11.y;
         double var16 = var7 - var11.z;
         double var18 = Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
         if (!(var18 < this.f_P.get().intValue()) && !(var18 < 0.001)) {
            if (var9 - var1.f_i >= (long)(this.f_Q.get() * 1000.0)) {
               var1.f_i = var9;
               SoundEvent var20 = var2.f_f != null ? var2.f_f : a(var1.f_b);
               double var21 = this.f_O.get() / var18;
               float var23 = Math.max(0.5F, Math.min(2.0F, var2.f_g));
               float var24 = this.f_N.get().floatValue();
               int var25 = Math.max(1, Math.min(4, (int)Math.ceil(var24 - 0.001F)));
               float var26 = Math.min(1.0F, var24 / var25);

               try {
                  for (int var27 = 0; var27 < var25; var27++) {
                     this.mc
                        .getSoundManager()
                        .play(new SoundEsp.I_a(var20, var26, var23, var11.x + var12 * var21, var11.y + var14 * var21, var11.z + var16 * var21));
                  }
               } catch (Throwable var28) {
               }
            }
         }
      }
   }

   private static String c(SoundEsp.I_g var0) {
      if (var0.f_b == SoundEsp.I_d.GLOBAL) {
         return com.duelsenjoyer.client.Lang.a(var0.f_y != null ? var0.f_y : "Global event");
      }

      return switch (var0.f_q) {
         case 2 -> com.duelsenjoyer.client.Lang.a("%s activity", com.duelsenjoyer.client.Lang.a(var0.f_b.noun));
         case 3 -> com.duelsenjoyer.client.Lang.a(var0.f_b.conclusion);
         default -> com.duelsenjoyer.client.Lang.a("%s sound", com.duelsenjoyer.client.Lang.a(var0.f_b.noun));
      };
   }

   private static String d(SoundEsp.I_g var0) {
      String var1 = var0.f_w == null
         ? ""
         : (var0.f_w.contains("%d") ? com.duelsenjoyer.client.Lang.a(var0.f_w, var0.f_z) : com.duelsenjoyer.client.Lang.a(var0.f_w));
      return var0.f_x == null ? var1 : var1 + " · " + var0.f_x;
   }

   private static String c(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      if (var2 < 5L) {
         return com.duelsenjoyer.client.Lang.a("now");
      } else if (var2 < 60L) {
         return com.duelsenjoyer.client.Lang.a("%ds ago", var2);
      } else {
         return var2 < 3600L ? com.duelsenjoyer.client.Lang.a("%dm ago", var2 / 60L) : com.duelsenjoyer.client.Lang.a("%dh ago", var2 / 3600L);
      }
   }

   private int e(SoundEsp.I_g var1) {
      return switch ((SoundEsp.I_e)this.f_J.get()) {
         case PerCategory -> 0xFF000000 | var1.f_b.f_r << 16 | var1.f_b.f_g << 8 | var1.f_b.f_b;
         case Theme -> (var1.f_q >= 3 ? com.duelsenjoyer.client.theme.ThemeManager.k() : com.duelsenjoyer.client.theme.ThemeManager.l()) | 0xFF000000;
         case Single -> this.f_K.get().b() | 0xFF000000;
      };
   }

   private void a(SoundEsp.I_g var1, long var2) {
      for (SoundEsp.I_c var5 : this.f_aw) {
         if (var5.f_a == var1 && !var5.f_d) {
            var5.f_c = var2;
            if (var2 - var1.f_l > 1500L) {
               var1.f_l = var2;
               var5.f_f = 1.0F;
            }

            return;
         }
      }

      if (var2 - var1.f_k >= 20000L || var1.f_q > var1.f_m) {
         var1.f_k = var2;
         var1.f_m = var1.f_q;
         var1.f_l = var2;
         SoundEsp.I_c var8 = new SoundEsp.I_c(var1, var2);
         this.f_aw.add(0, var8);
         int var9 = 0;

         for (SoundEsp.I_c var7 : this.f_aw) {
            if (!var7.f_d) {
               if (++var9 > this.f_W.get()) {
                  var7.a(var2);
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_ax == 0L ? 0.016F : Math.min(0.05F, (float)(var2 - this.f_ax) / 1.0E9F);
      this.f_ax = var2;
      if (!this.f_aw.isEmpty() && this.mc.player != null) {
         if (!this.f_R.get()) {
            this.f_aw.clear();
         } else {
            long var5 = System.currentTimeMillis();
            GuiGraphicsExtractor var7 = var1.f_a;
            float var8 = this.f_V.get().floatValue() * 0.72F;
            long var9 = (long)(this.f_U.get() * 1000.0);
            boolean var11 = this.f_S.get() == SoundEsp.I_j.TopCenter;
            int var12 = this.mc.getWindow().getGuiScaledWidth();
            float var13 = 0.0F;

            for (int var14 = 0; var14 < this.f_aw.size(); var14++) {
               SoundEsp.I_c var15 = this.f_aw.get(var14);
               if (!var15.f_d && (var5 - var15.f_c > var9 || var5 - var15.f_b > var9 * 2L || var15.f_a.f_B)) {
                  var15.a(var5);
               }

               var15.f_h.f_c = var15.f_d ? 0.0F : 1.0F;
               var15.f_h.a(var4, 260.0F, 26.0F);
               var15.f_i.f_c = var13;
               var15.f_i.a(var4, 230.0F, 21.0F);
               var15.f_g.f_c = var15.f_d ? 1.0F : 0.0F;
               var15.f_g.a(var4, var15.f_d ? 140.0F : 190.0F, 17.0F);
               var15.f_f = com.duelsenjoyer.client.util.Render2DUtil.a(var15.f_f, 0.0F, 7.0F, var4);
               var13 += 68.0F * Math.max(0.0F, var15.f_h.f_a);
            }

            this.f_aw.removeIf(var2x -> var2x.f_d && var5 - var2x.f_e > 600L && var2x.f_h.f_a < 0.02F);
            float var24 = var11 ? (var12 - 232.0F * var8) / 2.0F : var12 - 232.0F * var8 - 8.0F;
            float var25 = 8.0F;

            for (SoundEsp.I_c var17 : this.f_aw) {
               float var18 = var17.f_g.f_a;
               float var19 = 0.85F * Math.max(0.0F, Math.min(1.0F, 1.0F - var18 * 1.1F)) * Math.min(1.0F, (float)(var5 - var17.f_b) / 120.0F + 0.25F);
               if (!(var19 <= 0.01F)) {
                  float var20 = var24;
                  float var21 = var25 + var17.f_i.f_a * var8;
                  if (var11) {
                     var21 -= var18 * 74.0F * var8;
                  } else {
                     var20 += var18 * 248.0F * var8;
                  }

                  float var22 = 1.0F + 0.02F * var17.f_f;
                  Matrix3x2fStack var23 = var7.pose();
                  var23.pushMatrix();
                  var23.translate(var20 + 232.0F * var8 / 2.0F, var21 + 62.0F * var8 / 2.0F);
                  var23.scale(var8 * var22, var8 * var22);
                  var23.translate(-116.0F, -31.0F);
                  this.a(var7, var17, var19, var5, var9, var1.f_b);
                  var23.popMatrix();
               }
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, SoundEsp.I_c var2, float var3, long var4, long var6, float var8) {
      SoundEsp.I_g var9 = var2.f_a;
      int var10 = this.e(var9);
      float var11 = (float)(var4 % 100000L) / 1000.0F;
      float var12 = 232.0F;
      float var13 = 62.0F;
      float var14 = 1.0F - Math.min(1.0F, (float)(var4 - var9.f_h) / 700.0F);
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, 0.0F, 0.0F, var12, var13, 6.0F, 0.24F * var3);
      float var15 = 0.85F + 0.15F * (float)Math.sin(var11 * 2.0F) + 0.35F * var14;
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, 18.0F, 20.0F, 24.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, Math.min(1.0F, 0.16F * var15 * com.duelsenjoyer.client.theme.ThemeManager.e()) * var3)
      );
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, 0.0F, 0.0F, var12, var13, 7.0F, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.88F * var3));
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, 4.0F, 1.0F, var12 - 4.0F, 24.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, (0.13F + 0.12F * var14) * var3), 0);
      com.duelsenjoyer.client.util.Render2DUtil.a(
         var1,
         0.0F,
         0.0F,
         var12,
         var13,
         7.0F,
         1.0F,
         com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var10, -1, 0.5F * var14), (0.3F + 0.4F * var14) * var3)
      );
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, 3.0F, 12.0F, 5.0F, var13 - 12.0F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, var3));
      float var16 = 18.0F;
      float var17 = 19.0F;
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, var16, var17, 11.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.18F * var3));
      float var18 = var11 * 0.9F % 1.0F;
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, var16, var17, 11.0F + var18 * 5.0F, 0.8F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, (1.0F - var18) * (1.0F - var18) * 0.5F * var3)
      );
      a(var1, var9.f_b, var16, var17, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var10, -1, 0.25F), var3));

      for (int var19 = 0; var19 < 3; var19++) {
         boolean var20 = var19 < var9.f_q;
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var16 - 6.0F + var19 * 6.0F, var17 + 17.0F, 1.6F, com.duelsenjoyer.client.util.Render2DUtil.a(var20 ? var10 : -1, (var20 ? 0.95F : 0.15F) * var3)
         );
      }

      float var42 = 36.0F;
      float var43 = this.f_X.get() ? var12 - 56.0F : var12 - 10.0F;
      String var21 = "×" + var9.f_n;
      float var22 = com.duelsenjoyer.client.util.Render2DUtil.a(var21) * 0.8F;
      com.duelsenjoyer.client.util.Render2DUtil.b(var1, var21, var43 - var22, 7.5F, 0.8F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, var3));
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, a(c(var9), var43 - var22 - 6.0F - var42, 0.85F), var42, 7.0F, 0.85F, com.duelsenjoyer.client.util.Render2DUtil.a(-724230, var3)
      );
      String var23 = com.duelsenjoyer.client.Lang.a("Chunk %d, %d", var9.f_d, var9.f_e);
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1,
         a(var23, var43 - var42, 1.3F),
         var42,
         17.5F,
         1.3F,
         com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var10, -1, 0.35F + 0.4F * var14), var3)
      );
      Vec3 var24 = this.mc.player.getPosition(var8);
      double var25 = var9.f_r - var24.x;
      double var27 = var9.f_t - var24.z;
      double var29 = Math.sqrt(var25 * var25 + (var9.f_s - var24.y) * (var9.f_s - var24.y) + var27 * var27);
      float var31 = this.mc.gameRenderer.mainCamera().yRot();
      double var32 = Math.toDegrees(Math.atan2(-var25, var27));
      float var34 = (float)Math.toRadians(var32 - var31);
      float var35 = var34 - 1.5707964F;
      float var36 = var42 + 4.0F;
      float var37 = 38.0F;
      a(var1, var36, var37, 4.2F, var35, com.duelsenjoyer.client.util.Render2DUtil.a(var10, var3));
      String var38 = String.format("%d, %d, %d · %d m", (int)Math.floor(var9.f_r), (int)Math.floor(var9.f_s), (int)Math.floor(var9.f_t), Math.round(var29));
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, a(var38, var43 - var42 - 12.0F, 0.75F), var42 + 11.0F, 35.0F, 0.75F, com.duelsenjoyer.client.util.Render2DUtil.a(-3553578, var3)
      );
      String var39 = var9.f_A ? com.duelsenjoyer.client.Lang.a("Direction only — far away") : d(var9) + " · " + c(var4 - var9.f_g);
      com.duelsenjoyer.client.util.Render2DUtil.b(var1, a(var39, var43 - var42, 0.65F), var42, 45.5F, 0.65F, com.duelsenjoyer.client.util.Render2DUtil.a(-7567204, var3));
      float var40 = var2.f_d ? 0.0F : 1.0F - Math.min(1.0F, (float)(var4 - var2.f_c) / (float)var6);
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, 10.0F, var13 - 5.0F, var12 - 10.0F, var13 - 3.0F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.07F * var3));
      if (var40 > 0.0F) {
         float var41 = 10.0F + (var12 - 20.0F) * var40;
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, 10.0F, var13 - 5.0F, var41, var13 - 3.0F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.9F * var3));
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var41, var13 - 4.0F, 2.2F, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var10, -1, 0.6F), 0.7F * var3)
         );
      }

      if (this.f_X.get()) {
         this.a(var1, var9, var12 - 50.0F, 8.0F, 42.0F, var10, var3, var11, var24, var31);
      }
   }

   private void a(GuiGraphicsExtractor var1, SoundEsp.I_g var2, float var3, float var4, float var5, int var6, float var7, float var8, Vec3 var9, float var10) {
      byte var11 = 7;
      byte var12 = 3;
      float var13 = var5 / var11;
      com.duelsenjoyer.client.util.Render2DUtil.a(
         var1, var3 - 2.0F, var4 - 2.0F, var3 + var5 + 2.0F, var4 + var5 + 2.0F, 4.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.35F * var7)
      );

      for (int var14 = 0; var14 < var11; var14++) {
         for (int var15 = 0; var15 < var11; var15++) {
            float var16 = var3 + var14 * var13;
            float var17 = var4 + var15 * var13;
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1, var16 + 0.4F, var17 + 0.4F, var16 + var13 - 0.4F, var17 + var13 - 0.4F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.05F * var7)
            );
         }
      }

      int var32 = (int)Math.floor(var9.x) >> 4;
      int var33 = (int)Math.floor(var9.z) >> 4;
      int var34 = var2.f_d - var32;
      int var35 = var2.f_e - var33;
      boolean var18 = Math.abs(var34) > var12 || Math.abs(var35) > var12;
      int var19 = Math.max(-var12, Math.min(var12, var34)) + var12;
      int var20 = Math.max(-var12, Math.min(var12, var35)) + var12;
      float var21 = var3 + var19 * var13;
      float var22 = var4 + var20 * var13;
      float var23 = 0.55F + 0.45F * (float)Math.sin(var8 * 5.0F);
      com.duelsenjoyer.client.util.Render2DUtil.a(
         var1, var21 + 0.4F, var22 + 0.4F, var21 + var13 - 0.4F, var22 + var13 - 0.4F, com.duelsenjoyer.client.util.Render2DUtil.a(var6, (0.45F + 0.45F * var23) * var7)
      );
      float var24 = var8 * 1.2F % 1.0F;
      float var25 = var24 * var13 * 1.2F;
      com.duelsenjoyer.client.util.Render2DUtil.a(
         var1,
         var21 - var25,
         var22 - var25,
         var21 + var13 + var25,
         var22 + var13 + var25,
         1.0F,
         0.7F,
         com.duelsenjoyer.client.util.Render2DUtil.a(var6, (1.0F - var24) * 0.8F * var7)
      );
      if (var18) {
         float var26 = var21 + var13 / 2.0F;
         float var27 = var22 + var13 / 2.0F;
         float var28 = (float)Math.atan2(var35, var34);
         a(
            var1,
            var26 + (float)Math.cos(var28) * var13 * 0.9F,
            var27 + (float)Math.sin(var28) * var13 * 0.9F,
            2.6F,
            var28,
            com.duelsenjoyer.client.util.Render2DUtil.a(var6, var7)
         );
      }

      float var36 = var3 + var12 * var13;
      float var37 = var4 + var12 * var13;
      int var38 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      com.duelsenjoyer.client.util.Render2DUtil.a(var1, var36, var37, var36 + var13, var37 + var13, 1.0F, 0.8F, com.duelsenjoyer.client.util.Render2DUtil.a(var38, var7));
      double var29 = Math.toRadians(var10);
      float var31 = (float)Math.atan2(Math.cos(var29), -Math.sin(var29));
      a(var1, var36 + var13 / 2.0F, var37 + var13 / 2.0F, 2.4F, var31, com.duelsenjoyer.client.util.Render2DUtil.a(-1, var7));
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = var1 + (float)Math.cos(var4) * var3;
      float var7 = var2 + (float)Math.sin(var4) * var3;
      float var8 = var4 + 2.5F;
      float var9 = var4 - 2.5F;
      com.duelsenjoyer.client.util.Render2DUtil.c(
         var0,
         var6,
         var7,
         var1 + (float)Math.cos(var8) * var3,
         var2 + (float)Math.sin(var8) * var3,
         var1 + (float)Math.cos(var9) * var3,
         var2 + (float)Math.sin(var9) * var3,
         var5
      );
   }

   private static void a(GuiGraphicsExtractor var0, SoundEsp.I_d var1, float var2, float var3, int var4) {
      switch (var1) {
         case MINECARTS:
            com.duelsenjoyer.client.util.Render2DUtil.c(var0, var2 - 6.0F, var3 - 3.0F, var2 + 6.0F, var3 - 3.0F, var2 + 4.0F, var3 + 2.0F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.c(var0, var2 - 6.0F, var3 - 3.0F, var2 + 4.0F, var3 + 2.0F, var2 - 4.0F, var3 + 2.0F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 3.0F, var3 + 4.0F, 1.6F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 + 3.0F, var3 + 4.0F, 1.6F, var4);
            break;
         case PISTONS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 5.5F, var3 - 5.5F, var2 + 5.5F, var3 - 3.0F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 1.0F, var3 - 3.0F, var2 + 1.0F, var3 + 1.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 4.5F, var3 + 1.5F, var2 + 4.5F, var3 + 5.5F, var4);
            break;
         case REDSTONE:
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 + 2.5F, var3 - 6.0F, var2 - 2.0F, var3 + 0.5F, 1.8F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 - 2.0F, var3 + 0.5F, var2 + 2.0F, var3 + 0.5F, 1.8F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 + 2.0F, var3 + 0.5F, var2 - 2.5F, var3 + 6.0F, 1.8F, var4);
            break;
         case DOORS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 4.0F, var3 - 6.0F, var2 + 4.0F, var3 + 6.0F, 1.0F, 1.4F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 + 1.8F, var3 + 0.5F, 1.0F, var4);
            break;
         case STORAGE:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 6.0F, var3 - 4.5F, var2 + 6.0F, var3 + 5.0F, 1.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 6.0F, var3 - 1.0F, var2 + 6.0F, var3, -15922412);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 1.0F, var3 - 2.0F, var2 + 1.0F, var3 + 1.5F, -15922412);
            break;
         case DISPENSERS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 5.5F, var3 - 5.5F, var2 + 5.5F, var3 + 5.5F, 1.5F, 1.4F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2, var3, 2.2F, var4);
            break;
         case NOTE:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 2.0F, var3 + 3.5F, 2.4F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 0.2F, var3 - 5.5F, var2 + 1.2F, var3 + 3.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 + 0.5F, var3 - 5.0F, var2 + 4.5F, var3 - 2.0F, 1.6F, var4);
            break;
         case PORTALS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 4.0F, var3 - 6.5F, var2 + 4.0F, var3 + 6.5F, 4.0F, 1.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2, var3, 1.5F, var4);
            break;
         case MOB_FARMS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2, var3 - 0.5F, 5.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 3.0F, var3 - 2.0F, var2 - 1.0F, var3, -15922412);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 + 1.0F, var3 - 2.0F, var2 + 3.0F, var3, -15922412);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 2.0F, var3 + 2.0F, var2 + 2.0F, var3 + 3.0F, -15922412);
            break;
         case EXPLOSIONS:
            for (int var5 = 0; var5 < 8; var5++) {
               double var6 = 3.141592653589793 * var5 / 4.0;
               float var8 = var5 % 2 == 0 ? 6.5F : 4.0F;
               com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2, var3, var2 + (float)Math.cos(var6) * var8, var3 + (float)Math.sin(var6) * var8, 1.5F, var4);
            }

            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2, var3, 2.2F, var4);
            break;
         case WORKSTATIONS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 6.0F, var3 - 4.0F, var2 + 6.0F, var3 - 1.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 1.5F, var3 - 1.5F, var2 + 1.5F, var3 + 2.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 4.5F, var3 + 2.5F, var2 + 4.5F, var3 + 5.0F, var4);
            break;
         case BUILD:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 5.5F, var3 + 0.5F, var2 - 0.5F, var3 + 5.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 + 0.5F, var3 + 0.5F, var2 + 5.5F, var3 + 5.5F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 2.5F, var3 - 5.0F, var2 + 2.5F, var3 - 0.0F, var4);
            break;
         case PLAYERS:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2, var3 - 3.0F, 2.6F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 4.5F, var3 + 0.5F, var2 + 4.5F, var3 + 6.0F, 2.5F, var4);
            break;
         case GLOBAL:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 6.0F, var3 - 6.0F, var2 + 6.0F, var3 + 6.0F, 6.0F, 1.3F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 2.5F, var3 - 6.0F, var2 + 2.5F, var3 + 6.0F, 2.5F, 1.1F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 6.0F, var3 - 0.5F, var2 + 6.0F, var3 + 0.5F, var4);
            break;
         case OTHER:
            com.duelsenjoyer.client.util.Render2DUtil.a(var0, var2 - 3.0F, var3, 1.8F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2, var3 - 3.0F, var2 + 1.5F, var3, 1.3F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 + 1.5F, var3, var2, var3 + 3.0F, 1.3F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 + 2.5F, var3 - 5.5F, var2 + 5.0F, var3, 1.3F, var4);
            com.duelsenjoyer.client.util.Render2DUtil.b(var0, var2 + 5.0F, var3, var2 + 2.5F, var3 + 5.5F, 1.3F, var4);
      }
   }

   private static String a(String var0, float var1, float var2) {
      if (com.duelsenjoyer.client.util.Render2DUtil.a(var0) * var2 <= var1) {
         return var0;
      }

      String var3 = "…";
      int var4 = var0.length();

      while (var4 > 0 && com.duelsenjoyer.client.util.Render2DUtil.a(var0.substring(0, var4) + var3) * var2 > var1) {
         var4--;
      }

      return var0.substring(0, var4) + var3;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_Z.get() && !this.f_ao.isEmpty() && this.mc.level != null) {
         String var2 = this.mc.level.dimension().identifier().toString();
         Vec3 var3 = var1.f_b;
         double var4 = this.a() * 1.25 + 32.0;
         this.f_ap.clear();

         for (SoundEsp.I_g var7 : this.f_ao) {
            if (var7.f_c.equals(var2)) {
               double var8 = var7.f_r - var3.x;
               double var10 = var7.f_s - var3.y;
               double var12 = var7.f_t - var3.z;
               var7.f_C = Math.sqrt(var8 * var8 + var10 * var10 + var12 * var12);
               if (var7.f_C <= var4) {
                  this.f_ap.add(var7);
               }
            }
         }

         if (!this.f_ap.isEmpty()) {
            this.f_ap.sort(f_aq);
            long var44 = System.currentTimeMillis();
            double var45 = var44 % 1000000L / 1000.0 * this.f_ab.get();
            boolean var46 = this.f_ae.get();
            float var11 = this.f_ac.get().floatValue();
            float var47 = this.f_ad.get().intValue() / 100.0F;
            boolean var13 = this.f_ah.get();
            SoundEsp.I_h var14 = this.f_aa.get();
            boolean var15 = this.f_ai.get();
            float var16 = this.f_aj.get().floatValue() * 0.32F;
            double var17 = this.a();

            for (int var19 = 0; var19 < this.f_ap.size(); var19++) {
               SoundEsp.I_g var20 = this.f_ap.get(var19);
               int var21 = this.e(var20);
               float var22 = var47;
               if (var13) {
                  var22 *= 1.0F - 0.6F * (float)a(var17 * 0.3, var17 * 1.1, var20.f_C);
               }

               float var23 = Math.min(1.0F, (float)(var44 - var20.f_f) / 700.0F);
               float var24 = a(var23);
               float var25 = 1.0F - Math.min(1.0F, (float)(var44 - var20.f_h) / 900.0F);
               float var26 = (float)Math.min(1.0, (var44 - var20.f_g) / 600000.0);
               var22 *= 1.0F - 0.35F * var26;
               var22 *= Math.min(1.0F, var23 * 2.0F);
               boolean var27 = var19 < 48;
               double var28 = var20.f_d * 0.37 + var20.f_e * 0.61;
               double var30 = var20.f_d << 4;
               double var32 = var20.f_e << 4;
               double var34 = Math.floor(var20.f_s);
               double var36 = this.a(var20);
               if (var1.f_a
                  .isVisible(
                     new AABB(
                        var30 - 9.0,
                        Math.min(Math.min(var20.f_u - 3.0, var34), var36) - 1.0,
                        var32 - 9.0,
                        var30 + 25.0,
                        Math.max(Math.max(var20.f_v + 4.0, var34 + 74.0), var36 + 24.0),
                        var32 + 25.0
                     )
                  )) {
                  this.a(var20, var21, var22, var25, var24, var11, var46);
                  if (var27) {
                     switch (var14) {
                        case Pulse:
                           this.a(var20, var21, var22, var45 + var28, var11, var46);
                           break;
                        case Scan:
                           this.b(var20, var21, var22, var45 + var28, var11, var46);
                           break;
                        case Pillars:
                           this.c(var20, var21, var22, var45 + var28, var11, var46);
                           break;
                        case Beacon:
                           this.d(var20, var21, var22, var45 + var28, var11, var46);
                           break;
                        case Grid:
                           this.e(var20, var21, var22, var45 + var28, var11, var46);
                     }

                     if (var15) {
                        long var38 = Math.max(0L, (var44 - var20.f_g) / 1000L);
                        if (var20.f_D == null || var20.f_E != var20.f_n || var20.f_F != var38 || var20.f_G != com.duelsenjoyer.client.Lang.a()) {
                           var20.f_D = com.duelsenjoyer.client.Lang.a(var20.f_b.label) + " ×" + var20.f_n + " · " + c(var44 - var20.f_g);
                           var20.f_E = var20.f_n;
                           var20.f_F = var38;
                           var20.f_G = com.duelsenjoyer.client.Lang.a();
                        }

                        String var40 = var20.f_D;
                        Vec3 var41 = new Vec3(var20.f_r, Math.floor(var20.f_s) + 1.8, var20.f_t);
                        float var42 = var16 * (float)Math.max(1.0, var20.f_C / 9.0);
                        int var43 = com.duelsenjoyer.client.util.Render2DUtil.a(var21, -1, 0.4F + 0.5F * var25);
                        com.duelsenjoyer.client.util.Render3DUtil.a(var40, var41, com.duelsenjoyer.client.util.Render2DUtil.a(var43, Math.min(1.0F, var22 + 0.15F)), var42, var46);
                     }
                  }
               }
            }
         }
      }
   }

   private void a(SoundEsp.I_g var1, int var2, float var3, float var4, float var5, float var6, boolean var7) {
      double var8 = this.a(var1) + 0.05;
      double var10 = var1.f_d << 4;
      double var12 = var1.f_e << 4;
      double var14 = var10 + 16.0;
      double var16 = var12 + 16.0;
      if (var5 < 0.999F) {
         var10 = var1.f_r + (var10 - var1.f_r) * var5;
         var14 = var1.f_r + (var14 - var1.f_r) * var5;
         var12 = var1.f_t + (var12 - var1.f_t) * var5;
         var16 = var1.f_t + (var16 - var1.f_t) * var5;
      }

      Vec3 var18 = new Vec3(var10, var8, var12);
      Vec3 var19 = new Vec3(var14, var8, var12);
      Vec3 var20 = new Vec3(var14, var8, var16);
      Vec3 var21 = new Vec3(var10, var8, var16);
      int var22 = com.duelsenjoyer.client.util.Render2DUtil.a(var2, (0.16F + 0.3F * var4) * var3);
      int var23 = com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var2, -1, 0.6F * var4), Math.min(1.0F, var3 * (0.85F + 0.4F * var4)));
      float var24 = var6 * (3.0F + 2.0F * var4);
      com.duelsenjoyer.client.util.Render3DUtil.a(var18, var19, var22, var24, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var19, var20, var22, var24, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var20, var21, var22, var24, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var21, var18, var22, var24, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var18, var19, var23, var6, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var19, var20, var23, var6, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var20, var21, var23, var6, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(var21, var18, var23, var6, var7);
      if (var4 > 0.0F) {
         com.duelsenjoyer.client.util.Render3DUtil.a(var18, var19, var20, var21, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.18F * var4 * var3), 0, 1.0F, var7);
      }
   }

   private void a(SoundEsp.I_g var1, int var2, float var3, double var4, float var6, boolean var7) {
      double var8 = Math.floor(var1.f_r);
      double var10 = Math.floor(var1.f_s);
      double var12 = Math.floor(var1.f_t);
      Vec3 var14 = new Vec3(var8 + 0.5, var10 + 0.08, var12 + 0.5);

      for (int var15 = 0; var15 < 3; var15++) {
         double var16 = b(var4 * 0.55 + var15 / 3.0);
         float var18 = (float)Math.pow(1.0 - var16, 1.6) * var3;
         com.duelsenjoyer.client.util.Render3DUtil.a(var14, 0.4 + var16 * 7.5, 28, com.duelsenjoyer.client.util.Render2DUtil.a(var2, var18), var6, var7);
      }

      float var19 = 0.5F + 0.5F * (float)Math.sin(var4 * 3.0);
      com.duelsenjoyer.client.util.Render3DUtil.a(
         new AABB(var8, var10, var12, var8 + 1.0, var10 + 1.0, var12 + 1.0),
         com.duelsenjoyer.client.util.Render2DUtil.a(var2, (0.12F + 0.1F * var19) * var3),
         com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var2, -1, 0.3F * var19), var3),
         var6,
         var7
      );
   }

   private void b(SoundEsp.I_g var1, int var2, float var3, double var4, float var6, boolean var7) {
      double var8 = var1.f_d << 4;
      double var10 = var1.f_e << 4;
      double var12 = var8 + 16.0;
      double var14 = var10 + 16.0;
      double var16 = var1.f_u - 3.0;
      double var18 = var1.f_v + 4.0;

      for (int var20 = 0; var20 < 2; var20++) {
         double var21 = 0.5 - 0.5 * Math.cos((var4 - var20 * 0.18) * 1.3);
         double var23 = var16 + (var18 - var16) * var21;
         float var25 = var3 * (var20 == 0 ? 1.0F : 0.4F);
         Vec3 var26 = new Vec3(var8, var23, var10);
         Vec3 var27 = new Vec3(var12, var23, var10);
         Vec3 var28 = new Vec3(var12, var23, var14);
         Vec3 var29 = new Vec3(var8, var23, var14);
         com.duelsenjoyer.client.util.Render3DUtil.a(
            var26, var27, var28, var29, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.1F * var25), com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.8F * var25), var6, var7
         );
      }

      int var30 = com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.18F * var3);
      com.duelsenjoyer.client.util.Render3DUtil.a(new Vec3(var8, var16, var10), new Vec3(var8, var18, var10), var30, var6, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(new Vec3(var12, var16, var10), new Vec3(var12, var18, var10), var30, var6, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(new Vec3(var12, var16, var14), new Vec3(var12, var18, var14), var30, var6, var7);
      com.duelsenjoyer.client.util.Render3DUtil.a(new Vec3(var8, var16, var14), new Vec3(var8, var18, var14), var30, var6, var7);
   }

   private void c(SoundEsp.I_g var1, int var2, float var3, double var4, float var6, boolean var7) {
      double var8 = this.a(var1);
      double var10 = 22.0;
      double[][] var12 = new double[][]{
         {var1.f_d << 4, var1.f_e << 4},
         {(var1.f_d << 4) + 16, var1.f_e << 4},
         {(var1.f_d << 4) + 16, (var1.f_e << 4) + 16},
         {var1.f_d << 4, (var1.f_e << 4) + 16}
      };
      byte var13 = 6;

      for (int var14 = 0; var14 < 4; var14++) {
         double var15 = var12[var14][0];
         double var17 = var12[var14][1];
         double var19 = var10 * (0.75 + 0.25 * Math.sin(var4 * 1.4 + var14));

         for (int var21 = 0; var21 < var13; var21++) {
            float var22 = (float)var21 / var13;
            float var23 = (1.0F - var22) * (1.0F - var22) * var3;
            Vec3 var24 = new Vec3(var15, var8 + var19 * var22, var17);
            Vec3 var25 = new Vec3(var15, var8 + var19 * (var21 + 1) / var13, var17);
            com.duelsenjoyer.client.util.Render3DUtil.a(var24, var25, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.2F * var23), var6 * 4.0F, var7);
            com.duelsenjoyer.client.util.Render3DUtil.a(
               var24, var25, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var2, -1, 0.4F), 0.9F * var23), var6, var7
            );
         }

         double var26 = b(var4 * 0.6 + var14 * 0.25);
         double var27 = var8 + var19 * var26;
         com.duelsenjoyer.client.util.Render3DUtil.a(
            new Vec3(var15, var27, var17),
            new Vec3(var15, var27 + 1.6, var17),
            com.duelsenjoyer.client.util.Render2DUtil.a(-1, (float)(1.0 - var26) * var3),
            var6 * 2.0F,
            var7
         );
      }
   }

   private void d(SoundEsp.I_g var1, int var2, float var3, double var4, float var6, boolean var7) {
      double var8 = Math.floor(var1.f_r) + 0.5;
      double var10 = Math.floor(var1.f_t) + 0.5;
      double var12 = Math.floor(var1.f_s);
      double var14 = 72.0;
      byte var16 = 9;

      for (int var17 = 0; var17 < var16; var17++) {
         float var18 = (float)var17 / var16;
         float var19 = (1.0F - var18) * var3;
         Vec3 var20 = new Vec3(var8, var12 + var14 * var18, var10);
         Vec3 var21 = new Vec3(var8, var12 + var14 * (var17 + 1) / var16, var10);
         com.duelsenjoyer.client.util.Render3DUtil.a(var20, var21, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.16F * var19), var6 * 6.0F, var7);
         com.duelsenjoyer.client.util.Render3DUtil.a(
            var20, var21, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var2, -1, 0.55F), 0.95F * var19), var6 * 1.4F, var7
         );
      }

      double var22 = b(var4 * 0.35);
      com.duelsenjoyer.client.util.Render3DUtil.a(
         new Vec3(var8, var12 + var14 * var22 * 0.6, var10),
         0.6 + 0.4 * (1.0 - var22),
         16,
         com.duelsenjoyer.client.util.Render2DUtil.a(var2, (float)(1.0 - var22) * var3),
         var6,
         var7
      );
      float var23 = 0.5F + 0.5F * (float)Math.sin(var4 * 2.6);
      com.duelsenjoyer.client.util.Render3DUtil.a(
         new Vec3(var8, var12 + 0.06, var10), 0.8 + 0.25 * var23, 24, com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.85F * var3), var6, var7
      );
   }

   private void e(SoundEsp.I_g var1, int var2, float var3, double var4, float var6, boolean var7) {
      double var8 = this.a(var1) + 0.04;
      double var10 = var1.f_d << 4;
      double var12 = var1.f_e << 4;
      double var14 = var1.f_r - var10;
      double var16 = var1.f_t - var12;
      float var18 = Math.max(0.5F, var6 * 0.6F);

      for (int var19 = 1; var19 < 16; var19++) {
         float var20 = (float)(0.5 + 0.5 * Math.sin(var4 * 2.4 - Math.abs(var19 - var14) * 0.5));
         float var21 = (float)(0.5 + 0.5 * Math.sin(var4 * 2.4 - Math.abs(var19 - var16) * 0.5));
         com.duelsenjoyer.client.util.Render3DUtil.a(
            new Vec3(var10 + var19, var8, var12),
            new Vec3(var10 + var19, var8, var12 + 16.0),
            com.duelsenjoyer.client.util.Render2DUtil.a(var2, (0.12F + 0.55F * var20) * var3),
            var18,
            var7
         );
         com.duelsenjoyer.client.util.Render3DUtil.a(
            new Vec3(var10, var8, var12 + var19),
            new Vec3(var10 + 16.0, var8, var12 + var19),
            com.duelsenjoyer.client.util.Render2DUtil.a(var2, (0.12F + 0.55F * var21) * var3),
            var18,
            var7
         );
      }

      com.duelsenjoyer.client.util.Render3DUtil.a(
         new AABB(
            Math.floor(var1.f_r),
            Math.floor(var1.f_s),
            Math.floor(var1.f_t),
            Math.floor(var1.f_r) + 1.0,
            Math.floor(var1.f_s) + 1.0,
            Math.floor(var1.f_t) + 1.0
         ),
         com.duelsenjoyer.client.util.Render2DUtil.a(var2, 0.15F * var3),
         com.duelsenjoyer.client.util.Render2DUtil.a(var2, var3),
         var6,
         var7
      );
   }

   private static double b(double var0) {
      return var0 - Math.floor(var0);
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

   private static final class I_a extends SimpleSoundInstance {
      I_a(SoundEvent var1, float var2, float var3, double var4, double var6, double var8) {
         super(var1, SoundSource.MASTER, var2, var3, SoundInstance.createUnseededRandom(), var4, var6, var8);
      }
   }

   public enum I_b {
      Important("Important"),
      All("All");

      private final String display;

      I_b(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_c {
      final SoundEsp.I_g f_a;
      final long f_b;
      long f_c;
      boolean f_d;
      long f_e;
      float f_f;
      final SoundEsp.I_k f_g = new SoundEsp.I_k(1.0F);
      final SoundEsp.I_k f_h = new SoundEsp.I_k(0.0F);
      final SoundEsp.I_k f_i = new SoundEsp.I_k(0.0F);

      I_c(SoundEsp.I_g var1, long var2) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var2;
      }

      void a(long var1) {
         if (!this.f_d) {
            this.f_d = true;
            this.f_e = var1;
         }
      }
   }

   private enum I_d {
      MINECARTS(
         "minecarts",
         "Minecarts",
         "Minecart",
         "Minecart line — base likely",
         255,
         179,
         71,
         true,
         true,
         4.0,
         "Moving minecarts (entity scan), switching rails and minecart sounds. Minecart lines almost always mean a base."
      ),
      PISTONS(
         "pistons",
         "Pistons",
         "Piston",
         "Piston machine — farm likely",
         120,
         200,
         255,
         true,
         true,
         2.0,
         "Pistons moving: piston block events (64 blocks), piston sounds and piston block changes (whole view distance)."
      ),
      REDSTONE(
         "redstone-activity",
         "Redstone",
         "Redstone",
         "Redstone clock — farm likely",
         255,
         70,
         80,
         true,
         true,
         1.2,
         "Redstone parts switching: wire, repeaters, comparators, observers, lamps, hoppers, levers, buttons, plates, torches."
      ),
      DOORS(
         "doors-and-trapdoors",
         "Doors",
         "Door",
         "Doors in use — base likely",
         205,
         150,
         100,
         true,
         true,
         1.5,
         "Doors, trapdoors and fence gates opening or closing."
      ),
      STORAGE(
         "storage",
         "Storage",
         "Storage",
         "Storage in use — stash likely",
         255,
         215,
         90,
         true,
         true,
         3.0,
         "Chests, barrels, shulker boxes and ender chests being opened."
      ),
      DISPENSERS(
         "dispensers-and-droppers",
         "Dispensers",
         "Dispenser",
         "Dispenser machine — farm likely",
         175,
         175,
         195,
         true,
         true,
         2.0,
         "Dispensers, droppers and crafters firing."
      ),
      NOTE(
         "note-blocks-and-bells",
         "Note blocks",
         "Note block",
         "Note blocks & bells — base likely",
         210,
         120,
         255,
         true,
         true,
         1.5,
         "Note blocks, bells and jukeboxes."
      ),
      PORTALS(
         "portals",
         "Portals",
         "Portal",
         "Busy portal — base likely",
         160,
         80,
         255,
         true,
         true,
         2.5,
         "Nether portals being lit or used, end portal frames and end gateways."
      ),
      MOB_FARMS(
         "mob-farms",
         "Mob farm",
         "Mob",
         "Mob farm likely",
         110,
         230,
         120,
         true,
         false,
         1.0,
         "Many hurt or death sounds, spawners, XP orbs, raid horns, composters, crowded mobs, item piles and villagers."
      ),
      EXPLOSIONS(
         "explosions-and-tnt",
         "Explosions",
         "Explosion",
         "Heavy explosions — fight or TNT",
         255,
         120,
         40,
         true,
         false,
         1.5,
         "Explosions, primed TNT, respawn anchors and withers breaking blocks."
      ),
      WORKSTATIONS(
         "workstations",
         "Workstations",
         "Workstation",
         "Workshop — base likely",
         90,
         230,
         220,
         true,
         true,
         3.0,
         "Anvils, enchanting, smithing, grindstones, brewing, furnaces, lecterns, beacons and conduits."
      ),
      BUILD(
         "block-break-place",
         "Building",
         "Building",
         "Construction — base likely",
         235,
         235,
         240,
         true,
         false,
         2.0,
         "Other players breaking or placing blocks: their sounds, break events and repeated block changes in one chunk."
      ),
      PLAYERS(
         "players",
         "Players",
         "Player",
         "Player activity — someone is here",
         255,
         140,
         200,
         false,
         false,
         0.5,
         "Footsteps, eating, armour, fireworks, pearls and other player sounds. Off by default, very chatty."
      ),
      GLOBAL(
         "global-events",
         "Global",
         "Global",
         "Global event",
         255,
         80,
         160,
         true,
         true,
         20.0,
         "Server-wide events (wither spawn, dragon death, end portal opening) and lightning. Far away these only give a direction."
      ),
      OTHER(
         "other", "Other", "Unknown", "Busy spot", 150, 150, 165, false, false, 0.4, "Every other sound (mob noises, water, fire, boats, ...). Off by default."
      );

      final String setting;
      final String label;
      final String noun;
      final String conclusion;
      final int f_r;
      final int f_g;
      final int f_b;
      final boolean f_on;
      final boolean amp;
      final double weight;
      final String description;

      I_d(String var3, String var4, String var5, String var6, int var7, int var8, int var9, boolean var10, boolean var11, double var12, String var14) {
         this.setting = var3;
         this.label = var4;
         this.noun = var5;
         this.conclusion = var6;
         this.f_r = var7;
         this.f_g = var8;
         this.f_b = var9;
         this.f_on = var10;
         this.amp = var11;
         this.weight = var12;
         this.description = var14;
      }
   }

   public enum I_e {
      PerCategory("Per category"),
      Theme("Theme"),
      Single("One colour");

      private final String display;

      I_e(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_f {
      final SoundEsp.I_d f_a;
      final double f_b;
      final double f_c;
      final double f_d;
      final int f_e;
      final SoundEvent f_f;
      final float f_g;
      final String f_h;
      final String f_i;
      final int f_j;
      final boolean f_k;
      final boolean f_l;
      final String f_m;
      final boolean f_n;

      I_f(
         SoundEsp.I_d var1,
         double var2,
         double var4,
         double var6,
         int var8,
         SoundEvent var9,
         float var10,
         String var11,
         String var12,
         int var13,
         boolean var14,
         boolean var15,
         String var16,
         boolean var17
      ) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var4;
         this.f_d = var6;
         this.f_e = var8;
         this.f_f = var9;
         this.f_g = var10;
         this.f_h = var11;
         this.f_i = var12;
         this.f_j = var13;
         this.f_k = var14;
         this.f_l = var15;
         this.f_m = var16;
         this.f_n = var17;
      }
   }

   private static final class I_g {
      final long f_a;
      final SoundEsp.I_d f_b;
      final String f_c;
      final int f_d;
      final int f_e;
      final long f_f;
      long f_g;
      long f_h;
      long f_i;
      long f_j = -1L;
      long f_k = -4611686018427387904L;
      long f_l;
      int f_m;
      int f_n;
      double f_o;
      long f_p;
      int f_q = 1;
      double f_r;
      double f_s;
      double f_t;
      int f_u;
      int f_v;
      String f_w;
      String f_x;
      String f_y;
      int f_z;
      boolean f_A;
      boolean f_B;
      double f_C;
      String f_D;
      int f_E = -1;
      long f_F = -1L;
      com.duelsenjoyer.client.Lang.I_a f_G;

      I_g(long var1, SoundEsp.I_d var3, String var4, int var5, int var6, long var7, int var9) {
         this.f_a = var1;
         this.f_b = var3;
         this.f_c = var4;
         this.f_d = var5;
         this.f_e = var6;
         this.f_f = var7;
         this.f_g = var7;
         this.f_p = var7;
         this.f_u = var9;
         this.f_v = var9;
      }

      double a(long var1) {
         return this.f_o * Math.exp(-(var1 - this.f_p) / 180000.0);
      }
   }

   public enum I_h {
      Pulse,
      Scan,
      Pillars,
      Beacon,
      Grid;
   }

   public enum I_i {
      Sound("Every sound"),
      Activity("Activity"),
      Likely("Base likely");

      private final String display;

      I_i(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_j {
      TopRight("Top right"),
      TopCenter("Top centre");

      private final String display;

      I_j(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_k {
      float f_a;
      float f_b;
      float f_c;

      I_k(float var1) {
         this.f_a = var1;
         this.f_c = var1;
      }

      void a(float var1, float var2, float var3) {
         float var4 = var1 / 2.0F;

         for (int var5 = 0; var5 < 2; var5++) {
            this.f_b = this.f_b + ((this.f_c - this.f_a) * var2 - this.f_b * var3) * var4;
            this.f_a = this.f_a + this.f_b * var4;
         }
      }
   }
}
