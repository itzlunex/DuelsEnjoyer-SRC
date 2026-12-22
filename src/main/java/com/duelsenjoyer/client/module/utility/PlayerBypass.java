package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.module.social.NotificationToastRenderer;
import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.Render3DUtil;
import com.duelsenjoyer.client.util.ServerUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundForgetLevelChunkPacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractCandleBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.BambooSaplingBlock;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.block.ChorusPlantBlock;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.DaylightDetectorBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FrogspawnBlock;
import net.minecraft.world.level.block.GrowingPlantBlock;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.InfestedBlock;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.ScaffoldingBlock;
import net.minecraft.world.level.block.SculkBlock;
import net.minecraft.world.level.block.SculkVeinBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SnifferEggBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.TurtleEggBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.piston.MovingPistonBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PlayerBypass extends com.duelsenjoyer.client.module.Module {
   private static final PlayerBypass.I_d[] f_m = PlayerBypass.I_d.values();
   private static final long f_n = 300000L;
   private static final long f_o = 3000L;
   private static final long f_p = 1500L;
   private static final long f_q = 4000000000L;
   private static final long f_r = 1000000000L;
   private static final int f_s = 24;
   private static final double f_t = 5.0;
   private static final double f_u = 8.0;
   private static final long f_v = 60000L;
   private static final int f_w = 48;
   private static final int f_x = 80;
   private static final double f_y = 64.0;
   private static final int f_z = 4096;
   private static final int f_A = 128;
   private static final long f_B = 2097152L;
   private static final int f_C = 4000;
   private static final int f_D = 64;
   private static final double f_E = 768.0;
   private static final long f_F = 30000L;
   private static final double f_G = 4.0;
   private static final double f_H = 10.0;
   private static final long f_I = 3000L;
   private static final long f_J = 2000L;
   private static final long f_K = 3000L;
   private static final double f_L = 8.0;
   private static PlayerBypass f_M;
   private static volatile long f_N;
   private static volatile String f_O = "";
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_P;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_Q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_R;
   private final com.duelsenjoyer.client.setting.Setting<String> f_S;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_T;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_U;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_V;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_W;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_X;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.module.social.MentionSound> f_aa;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ab;
   private final ConcurrentLinkedQueue<PlayerBypass.I_b> f_ac = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<double[]> f_ad = new ConcurrentLinkedQueue<>();
   private final AtomicInteger f_ae = new AtomicInteger();
   private final ConcurrentHashMap<Long, Long> f_af = new ConcurrentHashMap<>();
   private final List<PlayerBypass.I_b> f_ag = new ArrayList<>();
   private final List<double[]> f_ah = new ArrayList<>();
   private final Map<UUID, PlayerBypass.I_g> f_ai = new HashMap<>();
   private final Long2ObjectOpenHashMap<PlayerBypass.I_a> f_aj = new Long2ObjectOpenHashMap();
   private final Int2ObjectOpenHashMap<PlayerBypass.I_c> f_ak = new Int2ObjectOpenHashMap();
   private final Map<Long, Long> f_al = new HashMap<>();
   private final Map<Long, Long> f_am = new HashMap<>();
   private final Map<String, Long> f_an = new HashMap<>();
   private final List<PlayerBypass.I_a> f_ao = new ArrayList<>();
   private final List<PlayerBypass.I_h> f_ap = new ArrayList<>();
   private final PlayerBypass.I_g f_aq = new PlayerBypass.I_g(null, "you");
   private final ConcurrentLinkedQueue<Long> f_ar = new ConcurrentLinkedQueue<>();
   private final List<Long> f_as = new ArrayList<>();
   private ClientLevel f_at;
   private int f_au;
   private boolean f_av;
   private PlayerBypass.I_a f_aw;
   private long f_ax;
   private String f_ay;
   private String[] f_az = new String[0];
   private final Map<String, Long2ObjectOpenHashMap<PlayerBypass.I_e>> f_aA = new HashMap<>();
   private final List<PlayerBypass.I_e> f_aB = new ArrayList<>();
   private final List<String> f_aC = new ArrayList<>();
   private volatile Map<String, List<PlayerBypass.I_e>> f_aD;
   private boolean f_aE;
   private boolean f_aF;
   private boolean f_aG;
   private long f_aH;
   private String f_aI;
   private Long2ObjectOpenHashMap<PlayerBypass.I_e> f_aJ;
   private int f_aK;
   private static final UUID f_aL = UUID.fromString("f84c6a79-0a4e-45e0-879b-cd49ebd4c4e2");
   private static final ExecutorService f_aM = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer PlayerBypass log");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final AtomicInteger f_aN = new AtomicInteger();
   private static final DateTimeFormatter f_aO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

   public PlayerBypass() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "player-bypass",
         "Player Bypass",
         "Marks chunks where another player was in the last 5 minutes and shows a big message when it finds one. Uses everything the server sends: players, their sounds, mining, elytra rockets, rides and dropped items. Block changes only count with a player right next to them. Fake blocks from anti-xray and your own actions are ignored."
      );
      f_M = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Show");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Alerts");
      this.f_P = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-range")
            .title("Range (chunks)")
            .description("How many chunks around you are checked. 32 = everything the server sends.")
            .defaultValue(Integer.valueOf(32))
            .range(1, 32)
            .sliderRange(1, 32)
            .build()
      );
      this.f_Q = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("player-radius")
            .title("Player distance")
            .description("Block changes only count when a player stood at most this many blocks away when it happened.")
            .defaultValue(Integer.valueOf(8))
            .range(2, 16)
            .sliderRange(2, 16)
            .build()
      );
      this.f_R = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ignore-friends").title("Ignore friends").description("What your friends do is not marked.").defaultValue(true).build());
      this.f_S = var1.add(
         new StringSetting.Builder()
            .name("ignored-players")
            .title("Ignored players")
            .description(
               "Names that never count, separated by commas (server NPCs like Herobrine on 6b6t). Players missing from the tab list and NPC UUIDs are always ignored."
            )
            .defaultValue("Herobrine")
            .build()
      );
      this.f_T = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-chunks")
            .title("Mark chunks")
            .description("Colored square on every chunk with player activity, with the player name and when.")
            .defaultValue(true)
            .build()
      );
      this.f_U = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("marker-y")
            .title("Marker height (Y)")
            .description("Y level of the chunk squares (fresh and kept marks).")
            .defaultValue(Integer.valueOf(64))
            .range(-64, 320)
            .sliderRange(-64, 320)
            .visible(() -> this.f_T.get())
            .build()
      );
      this.f_V = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("keep-marks")
            .title("Keep marks")
            .description(
               "Chunks that were marked once stay marked (dimmer) after the activity is older than 5 minutes or the chunk unloads. Saved per server and dimension."
            )
            .defaultValue(true)
            .visible(() -> this.f_T.get())
            .build()
      );
      this.f_W = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("clear-marks").title("Clear marks").description("Click to delete all kept marks of this server.").defaultValue(false).onChanged(var1x -> {
            if (var1x) {
               this.u();
               this.f_W.set(false);
            }
         }).build()
      );
      this.f_X = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-items").title("Item name tags").description("Name tag above dropped items that count as player traces.").defaultValue(true).build()
      );
      this.f_Y = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hud-line")
            .title("HUD line")
            .description("One short line at the top of the screen: how many chunks have activity.")
            .defaultValue(true)
            .build()
      );
      this.f_Z = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("notify")
            .title("Notify")
            .description("Big message and a sound when a player is found; a small note at the top for item traces.")
            .defaultValue(true)
            .build()
      );
      this.f_aa = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("sound"))
                     .description("Sound of the message. Client uses the menu sound pack."))
                  .defaultValue(com.duelsenjoyer.client.module.social.MentionSound.Client))
               .visible(() -> this.f_Z.get()))
            .build()
      );
      this.f_ab = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("debug-log")
            .title("Debug log (for support)")
            .description("Writes every mark to duelsenjoyer/logs/playerbypass.log (time, server, position, what, player, distance).")
            .defaultValue(true)
            .build()
      );
   }

   public static boolean a(long var0) {
      PlayerBypass var2 = f_M;
      long var3 = f_N;
      return var2 != null && var2.isActive() && var3 != 0L && var3 >= var0;
   }

   public static String a() {
      return f_O;
   }

   public static boolean b() {
      PlayerBypass var0 = f_M;
      return var0 != null && var0.isActive() && var0.f_Y.get();
   }

   public static boolean a(Player var0) {
      if (b(var0)) {
         return true;
      } else if (var0 != null && var0 != Minecraft.getInstance().player) {
         ClientPacketListener var1 = Minecraft.getInstance().getConnection();
         return var1 != null && var1.getPlayerInfo(var0.getUUID()) == null;
      } else {
         return false;
      }
   }

   public static boolean b(Player var0) {
      if (var0 == null) {
         return false;
      }

      Minecraft var1 = Minecraft.getInstance();
      if (var0 == var1.player) {
         return false;
      }

      String var2 = null;

      try {
         GameProfile var3 = var0.getGameProfile();
         var2 = var3 != null ? var3.name() : null;
      } catch (Throwable var7) {
      }

      String var8 = a(var2);
      String var4 = a(var0.getName().getString());
      if (!"herobrine".equals(var8) && !"herobrine".equals(var4)) {
         PlayerBypass var5 = f_M;
         if (var5 == null || !var5.b(var8) && !var5.b(var4)) {
            UUID var6 = var0.getUUID();
            return var6 == null || var6.version() == 2 || var6.equals(f_aL);
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static String a(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = ChatFormatting.stripFormatting(var0);
      return (var1 == null ? var0 : var1).trim().toLowerCase(Locale.ROOT);
   }

   private boolean b(String var1) {
      String var2 = this.f_S.get();
      if (var2 != null && var1 != null && !var1.isEmpty()) {
         if (!var2.equals(this.f_ay)) {
            this.f_ay = var2;
            ArrayList<String> var3 = new ArrayList<>();

            for (String var7 : var2.split("[,;\\s]+")) {
               if (!var7.isBlank()) {
                  var3.add(var7.trim().toLowerCase(Locale.ROOT));
               }
            }

            this.f_az = var3.toArray(new String[0]);
         }

         for (String var11 : this.f_az) {
            if (var11.equalsIgnoreCase(var1)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean a(ClientLevel var0, double var1, double var3, double var5) {
      for (Player var8 : var0.players()) {
         if (var8.distanceToSqr(var1, var3, var5) <= 16.0 && a(var8)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onActivate() {
      this.c();
      this.f_av = false;
      if (this.mc.level != null && this.mc.player != null) {
         long var1 = System.nanoTime() - 4000000000L;
         int var3 = this.mc.player.chunkPosition().x();
         int var4 = this.mc.player.chunkPosition().z();

         for (int var5 = var3 - 34; var5 <= var3 + 34; var5++) {
            for (int var6 = var4 - 34; var6 <= var4 + 34; var6++) {
               if (this.mc.level.getChunkSource().hasChunk(var5, var6)) {
                  this.f_af.put(ChunkPos.pack(var5, var6), var1);
               }
            }
         }
      }

      this.v();
   }

   @Override
   public void onDeactivate() {
      this.c();
      this.f_at = null;
      f_N = 0L;
      f_O = "";
      if (this.f_aG) {
         this.x();
      }

      this.f_aB.clear();
   }

   private void c() {
      this.f_ac.clear();
      this.f_ad.clear();
      this.f_ae.set(0);
      this.f_ag.clear();
      this.f_ah.clear();
      this.f_ai.clear();
      this.f_aj.clear();
      this.f_ak.clear();
      this.f_al.clear();
      this.f_am.clear();
      this.f_an.clear();
      this.f_ao.clear();
      this.f_ap.clear();
      this.f_aq.a();
      this.f_ar.clear();
      this.f_as.clear();
      this.f_au = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      this.a(var1.f_a);
   }

   private void a(Packet<?> var1) {
      try {
         if (var1 instanceof ClientboundBundlePacket var2) {
            for (Packet var16 : var2.subPackets()) {
               this.a(var16);
            }
         } else if (var1 instanceof ClientboundAddEntityPacket var3) {
            this.a(var3);
         } else if (var1 instanceof ClientboundBlockUpdatePacket var4) {
            this.a(var4.getPos(), var4.getBlockState());
         } else if (var1 instanceof ClientboundSectionBlocksUpdatePacket var5) {
            int[] var19 = new int[]{0};
            var5.runUpdates((var1x, var2x) -> var19[0]++);
            if (var19[0] <= 24) {
               var5.runUpdates((var1x, var2x) -> this.a(var1x.immutable(), var2x));
            }
         } else if (var1 instanceof ClientboundLevelEventPacket var6) {
            BlockPos var20 = var6.getPos();
            if (var6.getType() == 2001) {
               BlockState var27 = Block.stateById(var6.getData());
               if (!var27.isAir() && !a(var27.getBlock())) {
                  this.a(PlayerBypass.I_b.a(PlayerBypass.I_d.BROKEN, var20, var27, Blocks.AIR.defaultBlockState(), true));
               }
            } else if (var6.getType() == 1030) {
               this.a(PlayerBypass.I_b.a(PlayerBypass.I_d.USED, var20.getX() + 0.5, var20.getY() + 0.5, var20.getZ() + 0.5, "anvil"));
            } else if (var6.isGlobalEvent()) {
               String var28 = switch (var6.getType()) {
                  case 1023 -> "Wither spawned";
                  case 1028 -> "Ender dragon killed";
                  case 1038 -> "End portal opened";
                  default -> null;
               };
               if (var28 != null) {
                  PlayerBypass.I_b var17 = PlayerBypass.I_b.a(PlayerBypass.I_d.EVENT, var20.getX() + 0.5, var20.getY() + 0.5, var20.getZ() + 0.5, var28);
                  var17.f_m = true;
                  var17.f_n = true;
                  this.a(var17);
               }
            }
         } else if (var1 instanceof ClientboundBlockDestructionPacket var7) {
            BlockPos var21 = var7.getPos();
            PlayerBypass.I_b var29 = PlayerBypass.I_b.a(PlayerBypass.I_d.MINING, var21.getX() + 0.5, var21.getY() + 0.5, var21.getZ() + 0.5, "mining");
            var29.f_p = var7.getId();
            var29.f_s = var21.immutable();
            this.a(var29);
         } else if (var1 instanceof ClientboundSoundEntityPacket var8) {
            LocalPlayer var22 = this.mc.player;
            if (var22 != null && var8.getId() == var22.getId()) {
               return;
            }

            String var30 = ((SoundEvent)var8.getSound().value()).location().getPath();
            if (var8.getSource() == SoundSource.PLAYERS || var30.startsWith("entity.player.") || d(var30) != null) {
               PlayerBypass.I_b var34 = PlayerBypass.I_b.a(PlayerBypass.I_d.HEARD, 0.0, 0.0, 0.0, "sound " + var30);
               var34.f_p = var8.getId();
               var34.f_q = true;
               this.a(var34);
            }
         } else if (var1 instanceof ClientboundSetPassengersPacket var9) {
            int[] var23 = var9.getPassengers();
            if (var23 != null && var23.length > 0) {
               PlayerBypass.I_b var31 = PlayerBypass.I_b.a(PlayerBypass.I_d.RIDING, 0.0, 0.0, 0.0, "riding");
               var31.f_p = var9.getVehicle();
               var31.f_r = (int[])var23.clone();
               this.a(var31);
            }
         } else if (var1 instanceof ClientboundBlockEventPacket var10) {
            Block var24 = var10.getBlock();
            if (var10.getB0() == 1 && (var24 instanceof ChestBlock || var24 instanceof EnderChestBlock || var24 instanceof ShulkerBoxBlock)) {
               BlockPos var32 = var10.getPos();
               this.a(PlayerBypass.I_b.a(PlayerBypass.I_d.USED, var32.getX() + 0.5, var32.getY() + 0.5, var32.getZ() + 0.5, BuiltInRegistries.BLOCK.getKey(var24).getPath()));
            }
         } else if (var1 instanceof ClientboundSoundPacket var11) {
            String var25 = ((SoundEvent)var11.getSound().value()).location().getPath();
            PlayerBypass.I_d var33 = d(var25);
            if (var33 != null) {
               this.a(PlayerBypass.I_b.a(var33, var11.getX(), var11.getY(), var11.getZ(), "sound " + var25));
            } else if (!c(var25) && (var11.getSource() == SoundSource.PLAYERS || var25.startsWith("entity.player."))) {
               PlayerBypass.I_b var35 = PlayerBypass.I_b.a(PlayerBypass.I_d.HEARD, var11.getX(), var11.getY(), var11.getZ(), "sound " + var25);
               var35.f_m = true;
               this.a(var35);
            }
         } else if (var1 instanceof ClientboundExplodePacket var12) {
            Vec3 var26 = var12.center();
            this.f_ad.add(new double[]{var26.x, var26.y, var26.z, System.currentTimeMillis()});
         } else if (var1 instanceof ClientboundLevelChunkWithLightPacket var13) {
            this.f_af.put(ChunkPos.pack(var13.x(), var13.z()), System.nanoTime());
            if (this.f_af.size() > 40000) {
               this.f_af.clear();
            }
         } else if (var1 instanceof ClientboundForgetLevelChunkPacket var14) {
            this.f_af.remove(var14.pos().pack());
         } else if (var1 instanceof ClientboundLoginPacket || var1 instanceof ClientboundRespawnPacket) {
            this.f_af.clear();
            this.f_ar.add(System.currentTimeMillis());
         } else if (var1 instanceof ClientboundPlayerPositionPacket) {
            this.f_ar.add(System.currentTimeMillis());
         }
      } catch (Throwable var18) {
      }
   }

   private static boolean c(String var0) {
      return var0.equals("entity.player.teleport")
         || var0.equals("entity.player.burp")
         || var0.equals("entity.player.levelup")
         || var0.equals("entity.generic.eat")
         || var0.equals("entity.generic.drink")
         || var0.equals("entity.item.pickup")
         || var0.equals("entity.experience_orb.pickup")
         || var0.equals("item.chorus_fruit.teleport")
         || var0.startsWith("item.armor.equip_")
         || var0.equals("item.totem.use");
   }

   private void a(PlayerBypass.I_b var1) {
      if (this.f_ae.incrementAndGet() > 4096) {
         this.f_ae.decrementAndGet();
      } else {
         this.f_ac.add(var1);
      }
   }

   private boolean a(int var1, int var2) {
      Long var3 = this.f_af.get(ChunkPos.pack(var1, var2));
      return var3 == null || System.nanoTime() - var3 < 1000000000L;
   }

   private void a(ClientboundAddEntityPacket var1) {
      EntityType var2 = var1.getType();
      int var3 = a(var2);
      if (var3 != 0) {
         long var4 = ChunkPos.pack(Mth.floor(var1.getX()) >> 4, Mth.floor(var1.getZ()) >> 4);
         Long var6 = this.f_af.get(var4);
         boolean var7 = var6 != null && System.nanoTime() - var6 >= 4000000000L;
         double var8 = 1.7976931348623157E308;
         LocalPlayer var10 = this.mc.player;
         if (var10 != null) {
            var8 = Math.sqrt(var10.distanceToSqr(var1.getX(), var1.getY(), var1.getZ()));
         }

         String var11 = BuiltInRegistries.ENTITY_TYPE.getKey(var2).getPath();
         if (var3 == 1) {
            if (var8 <= 5.0) {
               return;
            }

            Vec3 var12 = var1.getMovement();
            boolean var13 = var12 != null && (var12.y > 0.04 || var12.horizontalDistanceSqr() > 0.0016);
            boolean var14 = var7 && (var8 <= 20.0 || var13);
            if (var2 == EntityTypes.ITEM) {
               PlayerBypass.I_b var15 = PlayerBypass.I_b.a(PlayerBypass.I_d.ITEMS, var1.getX(), var1.getY(), var1.getZ(), var11);
               var15.f_k = var1.getId();
               var15.f_o = var14;
               this.a(var15);
            } else if (var14) {
               this.a(PlayerBypass.I_b.a(PlayerBypass.I_d.DROPPED, var1.getX(), var1.getY(), var1.getZ(), var11));
            }
         } else if (var3 == 4) {
            if (var7 && var8 <= 24.0) {
               this.a(PlayerBypass.I_b.a(PlayerBypass.I_d.ENTITY, var1.getX(), var1.getY(), var1.getZ(), var11));
            }
         } else {
            PlayerBypass.I_b var16 = PlayerBypass.I_b.a(var2 == EntityTypes.FIREWORK_ROCKET ? PlayerBypass.I_d.FLYING : PlayerBypass.I_d.THREW, var1.getX(), var1.getY(), var1.getZ(), var11);
            var16.f_l = var1.getData();
            var16.f_m = var2 == EntityTypes.ENDER_PEARL
               || var2 == EntityTypes.WIND_CHARGE
               || var2 == EntityTypes.FIREWORK_ROCKET
               || var2 == EntityTypes.EXPERIENCE_BOTTLE
               || var2 == EntityTypes.FISHING_BOBBER
               || var2 == EntityTypes.EGG;
            this.a(var16);
         }
      }
   }

   private static boolean a(ClientLevel var0, int var1) {
      return var1 < 0 && var0.dimension() == Level.OVERWORLD;
   }

   private static boolean a(ItemStack var0) {
      if (!var0.isEmpty() && !var0.is(ItemTags.SAPLINGS) && !var0.is(BlockItemTags.FLOWERS.item()) && !var0.is(BlockItemTags.SMALL_FLOWERS.item())) {
         Item var1 = var0.getItem();
         return var1 == Items.ROTTEN_FLESH
            || var1 == Items.BONE
            || var1 == Items.ARROW
            || var1 == Items.STRING
            || var1 == Items.SPIDER_EYE
            || var1 == Items.GUNPOWDER
            || var1 == Items.SLIME_BALL
            || var1 == Items.INK_SAC
            || var1 == Items.GLOW_INK_SAC
            || var1 == Items.PHANTOM_MEMBRANE
            || var1 == Items.LEATHER
            || var1 == Items.FEATHER
            || var1 == Items.EGG
            || var1 == Items.BROWN_EGG
            || var1 == Items.BLUE_EGG
            || var1 == Items.CHICKEN
            || var1 == Items.BEEF
            || var1 == Items.PORKCHOP
            || var1 == Items.MUTTON
            || var1 == Items.RABBIT
            || var1 == Items.RABBIT_HIDE
            || var1 == Items.RABBIT_FOOT
            || var1 == Items.COD
            || var1 == Items.SALMON
            || var1 == Items.TROPICAL_FISH
            || var1 == Items.PUFFERFISH
            || var1 == Items.WOOL.white()
            || var1 == Items.ENDER_PEARL
            || var1 == Items.BLAZE_ROD
            || var1 == Items.MAGMA_CREAM
            || var1 == Items.GHAST_TEAR
            || var1 == Items.PRISMARINE_SHARD
            || var1 == Items.PRISMARINE_CRYSTALS
            || var1 == Items.TURTLE_SCUTE
            || var1 == Items.ARMADILLO_SCUTE
            || var1 == Items.STICK
            || var1 == Items.APPLE
            || var1 == Items.CACTUS
            || var1 == Items.BAMBOO
            || var1 == Items.SUGAR_CANE
            || var1 == Items.KELP
            || var1 == Items.SWEET_BERRIES
            || var1 == Items.GLOW_BERRIES
            || var1 == Items.COCOA_BEANS
            || var1 == Items.WHEAT_SEEDS
            || var1 == Items.SNOWBALL
            || var1 == Items.POINTED_DRIPSTONE
            || var1 == Items.GOLD_NUGGET
            || var1 == Items.GOLDEN_SWORD
            || var1 == Items.BOW
            || var1 == Items.TRIDENT
            || var1 == Items.NAUTILUS_SHELL
            || var1 == Items.COPPER_INGOT
            || var1 == Items.IRON_INGOT && var0.getCount() <= 2
            || var1 == Items.POPPY
            || var1 == Items.CARROT
            || var1 == Items.POTATO
            || var1 == Items.BREEZE_ROD
            || var1 == Items.HONEYCOMB;
      } else {
         return true;
      }
   }

   private static int a(EntityType<?> var0) {
      if (var0 == EntityTypes.ITEM || var0 == EntityTypes.EXPERIENCE_ORB) {
         return 1;
      } else if (var0 == EntityTypes.ENDER_PEARL
         || var0 == EntityTypes.WIND_CHARGE
         || var0 == EntityTypes.FIREWORK_ROCKET
         || var0 == EntityTypes.EGG
         || var0 == EntityTypes.EXPERIENCE_BOTTLE
         || var0 == EntityTypes.FISHING_BOBBER
         || var0 == EntityTypes.ARROW
         || var0 == EntityTypes.SPECTRAL_ARROW
         || var0 == EntityTypes.TRIDENT
         || var0 == EntityTypes.SPLASH_POTION
         || var0 == EntityTypes.LINGERING_POTION
         || var0 == EntityTypes.SNOWBALL) {
         return 2;
      } else if (var0 != EntityTypes.END_CRYSTAL
         && var0 != EntityTypes.ARMOR_STAND
         && var0 != EntityTypes.ITEM_FRAME
         && var0 != EntityTypes.GLOW_ITEM_FRAME
         && var0 != EntityTypes.PAINTING
         && var0 != EntityTypes.LEASH_KNOT
         && var0 != EntityTypes.TNT) {
         Class var1 = var0.getBaseClass();
         return !AbstractBoat.class.isAssignableFrom(var1) && !AbstractMinecart.class.isAssignableFrom(var1) ? 0 : 4;
      } else {
         return 4;
      }
   }

   private void a(BlockPos var1, BlockState var2) {
      ClientLevel var3 = this.mc.level;
      LocalPlayer var4 = this.mc.player;
      if (var3 != null && var4 != null && this.f_ae.get() <= 4096) {
         if (!a(var3, var1.getY())) {
            int var5 = var1.getX() >> 4;
            int var6 = var1.getZ() >> 4;
            int var7 = this.f_P.get();
            if (Math.abs(var5 - (var4.getBlockX() >> 4)) <= var7 && Math.abs(var6 - (var4.getBlockZ() >> 4)) <= var7) {
               if (var3.getChunkSource().hasChunk(var5, var6) && !this.a(var5, var6)) {
                  BlockState var8;
                  try {
                     var8 = var3.getBlockState(var1);
                  } catch (Throwable var10) {
                     return;
                  }

                  if (var8 != var2) {
                     this.a(PlayerBypass.I_b.a(null, var1, var8, var2, false));
                  }
               }
            }
         }
      }
   }

   private static PlayerBypass.I_d d(String var0) {
      if (var0.startsWith("block.") && var0.endsWith(".place")) {
         return PlayerBypass.I_d.PLACED;
      } else if (var0.contains("chest.open")
         || var0.contains("barrel.open")
         || var0.contains("shulker_box.open")
         || var0.equals("block.lever.click")
         || var0.equals("block.anvil.use")
         || var0.equals("block.smithing_table.use")
         || var0.equals("block.grindstone.use")
         || var0.equals("block.respawn_anchor.charge")
         || var0.equals("block.end_portal_frame.fill")
         || var0.equals("item.hoe.till")
         || var0.startsWith("item.axe.")
         || var0.equals("item.honeycomb.wax_on")
         || var0.equals("item.shovel.flatten")
         || var0.equals("item.flintandsteel.use")
         || var0.startsWith("item.bucket.")
         || var0.equals("item.bone_meal.use")) {
         return PlayerBypass.I_d.USED;
      } else {
         return !var0.equals("entity.ender_pearl.throw")
               && !var0.equals("entity.firework_rocket.launch")
               && !var0.equals("entity.fishing_bobber.throw")
               && !var0.equals("item.crossbow.shoot")
               && !var0.equals("entity.splash_potion.throw")
               && !var0.equals("entity.lingering_potion.throw")
               && !var0.equals("entity.egg.throw")
               && !var0.equals("entity.experience_bottle.throw")
               && !var0.equals("entity.wind_charge.throw")
               && !var0.equals("item.trident.throw")
            ? null
            : PlayerBypass.I_d.THREW;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (var2 != this.f_at) {
            this.f_at = var2;
            this.c();
            this.f_av = false;
            this.f_aI = this.d() + "|" + var2.dimension().identifier();
            this.f_aJ = this.f_aA.computeIfAbsent(this.f_aI, var0 -> new Long2ObjectOpenHashMap());
            this.f_aB.clear();
            this.f_aK = 0;
            this.f_as.add(System.currentTimeMillis());
         }

         long var3 = System.currentTimeMillis();
         this.b(var3);
         this.f_aw = null;
         this.w();

         double[] var5;
         while ((var5 = this.f_ad.poll()) != null) {
            this.f_ah.add(var5);
         }

         this.f_ah.removeIf(var2x -> var3 - (long)var2x[3] > 3000L);
         this.a(var2, var3);

         PlayerBypass.I_b var6;
         while ((var6 = this.f_ac.poll()) != null) {
            this.f_ae.decrementAndGet();
            this.f_ag.add(var6);
         }

         if (!this.f_ag.isEmpty()) {
            this.b(var2, var3);
         }

         if (--this.f_au <= 0) {
            this.f_au = 5;
            this.a(var2);
            this.c(var3);
         }

         this.c(var2, var3);
         if (--this.f_aK <= 0) {
            this.f_aK = 10;
            this.t();
         }

         if (this.f_aG && this.f_aF && var3 - this.f_aH > 30000L) {
            this.x();
         }

         this.d(var3);
         this.f_av = true;
      }
   }

   private void b(long var1) {
      Long var3;
      while ((var3 = this.f_ar.poll()) != null) {
         this.f_as.add(var3);
      }

      LocalPlayer var4 = this.mc.player;
      if (this.f_aq.f_f > 0) {
         int var5 = Math.floorMod(this.f_aq.f_e - 1, 128) * 3;
         double var6 = var4.getX() - this.f_aq.f_d[var5];
         double var8 = var4.getY() - this.f_aq.f_d[var5 + 1];
         double var10 = var4.getZ() - this.f_aq.f_d[var5 + 2];
         if (var6 * var6 + var8 * var8 + var10 * var10 > 64.0) {
            this.f_as.add(var1);
         }
      }

      this.f_aq.a(var1, var4.getX(), var4.getY(), var4.getZ());
      this.f_as.removeIf(var2 -> var1 - var2 > 15000L);
   }

   private boolean a(double var1, double var3, double var5, long var7) {
      for (long var10 : this.f_as) {
         if (var7 >= var10 - 1000L && var7 <= var10 + 3000L) {
            return true;
         }
      }

      return this.b(var1, var3, var5, var7);
   }

   private boolean b(double var1, double var3, double var5, long var7) {
      return this.f_aq.a(var1, var3, var5, var7 - 3000L, var7 + 2000L) <= 100.0;
   }

   private boolean c(Player var1) {
      return var1 == this.mc.player || a(var1) || this.f_R.get() && com.duelsenjoyer.client.util.FriendsManager.a().b(var1);
   }

   private void a(ClientLevel var1, long var2) {
      for (Player var5 : var1.players()) {
         if (var5 != this.mc.player && !var5.isRemoved() && !var5.isSpectator() && !a(var5)) {
            UUID var6 = var5.getUUID();
            PlayerBypass.I_g var7 = this.f_ai.get(var6);
            if (var7 == null) {
               if (this.f_ai.size() >= 256) {
                  continue;
               }

               var7 = new PlayerBypass.I_g(var6, var5.getName().getString());
               this.f_ai.put(var6, var7);
            }

            var7.f_g = this.f_R.get() && com.duelsenjoyer.client.util.FriendsManager.a().b(var5);
            var7.a(var2, var5.getX(), var5.getY(), var5.getZ());
            if (!var7.f_g) {
               long var8 = ChunkPos.pack(var5.getBlockX() >> 4, var5.getBlockZ() >> 4);
               if (this.a(var8, 0)) {
                  boolean var10 = var7.f_h != var8 || var2 - var7.f_i > 60000L;
                  if (var10) {
                     var7.f_h = var8;
                     var7.f_i = var2;
                  }

                  this.a(PlayerBypass.I_d.SEEN, var5.getX(), var5.getY(), var5.getZ(), var2, var7.f_b, var7.f_a, 0.0, "player", var10);
                  if (var5.isFallFlying()) {
                     this.a(PlayerBypass.I_d.FLYING, var5.getX(), var5.getY(), var5.getZ(), var2, var7.f_b, var7.f_a, 0.0, "gliding", false);
                  }

                  if (var5.isPassenger()) {
                     this.a(PlayerBypass.I_d.RIDING, var5.getX(), var5.getY(), var5.getZ(), var2, var7.f_b, var7.f_a, 0.0, "riding", false);
                  }
               }
            }
         }
      }
   }

   private boolean a(PlayerBypass.I_d var1, double var2, double var4, long var6) {
      long var8 = ChunkPos.pack(Mth.floor(var2) >> 4, Mth.floor(var4) >> 4) * 31L + var1.ordinal();
      Long var10 = this.f_am.get(var8);
      if (var10 != null && var6 - var10 < 30000L) {
         return false;
      }

      if (this.f_am.size() > 4096) {
         this.f_am.clear();
      }

      this.f_am.put(var8, var6);
      return true;
   }

   private void a(ClientLevel var1, PlayerBypass.I_b var2) {
      LocalPlayer var3 = this.mc.player;
      Entity var4 = var2.f_p == 0 && var2.f_a != PlayerBypass.I_d.MINING ? null : var1.getEntity(var2.f_p);
      if (var2.f_a == PlayerBypass.I_d.MINING) {
         if (var4 == var3 || var4 != null && !(var4 instanceof Player)) {
            return;
         }

         if (var4 == null && (var1.getBlockState(var2.f_s).getBlock() instanceof DoorBlock || this.a(var2.f_b, var2.f_c, var2.f_d, var2.f_e))) {
            return;
         }

         this.a(PlayerBypass.I_d.MINING, var4, var2.f_b, var2.f_c, var2.f_d, var2.f_e, var2.f_f);
      } else if (var2.f_a == PlayerBypass.I_d.HEARD) {
         if (var4 instanceof Player var5 && var5 != var3 && !var5.getUUID().equals(var3.getUUID())) {
            this.a(PlayerBypass.I_d.HEARD, var5, var5.getX(), var5.getY(), var5.getZ(), var2.f_e, var2.f_f);
         }
      } else if (var2.f_a == PlayerBypass.I_d.RIDING) {
         if (var4 == null) {
            return;
         }

         boolean var12 = var4 instanceof AbstractHorse && !(var4 instanceof SkeletonHorse) && !(var4 instanceof ZombieHorse);

         for (int var9 : var2.f_r) {
            Entity var10 = var1.getEntity(var9);
            if (var10 == var3) {
               return;
            }

            if (var10 instanceof Player var11) {
               this.a(
                  PlayerBypass.I_d.RIDING,
                  var11,
                  var4.getX(),
                  var4.getY(),
                  var4.getZ(),
                  var2.f_e,
                  "riding " + BuiltInRegistries.ENTITY_TYPE.getKey(var4.getType()).getPath()
               );
               return;
            }

            if (var10 == null && var12 && !this.a(var4.getX(), var4.getY(), var4.getZ(), var2.f_e)) {
               this.a(
                  PlayerBypass.I_d.RIDING,
                  null,
                  var4.getX(),
                  var4.getY(),
                  var4.getZ(),
                  var2.f_e,
                  "riding " + BuiltInRegistries.ENTITY_TYPE.getKey(var4.getType()).getPath()
               );
               return;
            }
         }
      }
   }

   private void a(PlayerBypass.I_d var1, Entity var2, double var3, double var5, double var7, long var9, String var11) {
      String var12 = null;
      UUID var13 = null;
      double var14 = 0.0;
      if (var2 instanceof Player var16) {
         if (this.c(var16) || var16.getUUID().equals(this.mc.player.getUUID())) {
            return;
         }

         var12 = var16.getName().getString();
         var13 = var16.getUUID();
         var14 = Math.sqrt(var16.distanceToSqr(var3, var5, var7));
      }

      this.a(var1, var3, var5, var7, var9, var12, var13, var14, var11, this.a(var1, var3, var7, var9));
   }

   private void b(ClientLevel var1, long var2) {
      int var4 = 0;

      for (int var5 = 0; var5 < this.f_ag.size(); var5++) {
         PlayerBypass.I_b var6 = this.f_ag.get(var5);
         if (var2 - var6.f_e >= Math.max(1500L, 2000L)) {
            this.f_ag.set(var5, null);
            var4++;

            try {
               this.b(var1, var6);
            } catch (Throwable var8) {
            }
         }
      }

      if (var4 > 0) {
         this.f_ag.removeIf(var0 -> var0 == null);
      }

      if (this.f_ag.size() > 4096) {
         this.f_ag.clear();
      }
   }

   private void b(ClientLevel var1, PlayerBypass.I_b var2) {
      PlayerBypass.I_d var3 = var2.f_a;
      String var4 = var2.f_f;
      if (var3 == PlayerBypass.I_d.MINING || var3 == PlayerBypass.I_d.RIDING || var2.f_q) {
         this.a(var1, var2);
      } else if (var2.f_n) {
         this.b(var2);
      } else {
         if (var2.f_g != null) {
            if (!var2.f_j) {
               var3 = this.a(var1, var2.f_g, var2.f_h, var2.f_i);
            } else if (this.a(var1, var2.f_g) || this.a(var2.f_g) || this.a(var1, var2.f_g, var2.f_h)) {
               var3 = null;
            }

            if (var3 == null) {
               return;
            }

            long var5 = var2.f_g.asLong();
            if (var3 == PlayerBypass.I_d.BROKEN) {
               Long var7 = this.f_al.get(var5);
               this.f_al.put(var5, var2.f_e);
               if (var7 != null && Math.abs(var7 - var2.f_e) < 2000L) {
                  return;
               }
            }

            BlockState var19 = var3 == PlayerBypass.I_d.BROKEN ? var2.f_h : var2.f_i;
            var4 = BuiltInRegistries.BLOCK.getKey(var19.getBlock()).getPath() + (var2.f_j ? " (break event)" : "");
         }

         double var18 = var2.f_b;
         double var20 = var2.f_c;
         double var9 = var2.f_d;
         LocalPlayer var11 = this.mc.player;
         if ((var3 == PlayerBypass.I_d.THREW || var3 == PlayerBypass.I_d.FLYING) && var2.f_l != 0) {
            Entity var12 = var1.getEntity(var2.f_l);
            if (var12 == var11 || var12 != null && var12.getUUID().equals(var11.getUUID())) {
               return;
            }

            if (var12 instanceof Player var13) {
               if (this.c(var13)) {
                  return;
               }

               double var22 = Math.sqrt(var13.distanceToSqr(var18, var20, var9));
               this.a(
                  var3,
                  var18,
                  var20,
                  var9,
                  var2.f_e,
                  var13.getName().getString(),
                  var13.getUUID(),
                  var22,
                  var4 + " (owner)",
                  this.a(var3, var18, var9, var2.f_e)
               );
               return;
            }

            if (var12 != null) {
               return;
            }

            if (var2.f_m) {
               if (this.a(var18, var20, var9, var2.f_e)) {
                  return;
               }

               this.a(var3, var18, var20, var9, var2.f_e, null, null, 0.0, var4 + " (owner not tracked)", this.a(var3, var18, var9, var2.f_e));
               return;
            }
         } else if (var3 == PlayerBypass.I_d.FLYING) {
            return;
         }

         double var21 = Math.sqrt(var11.distanceToSqr(var18, var20, var9));
         boolean var14 = false;
         ItemStack var15 = ItemStack.EMPTY;
         if (var3 == PlayerBypass.I_d.ITEMS) {
            if (!(var1.getEntity(var2.f_k) instanceof ItemEntity var16) || var16.isRemoved()) {
               return;
            }

            var15 = var16.getItem();
            var14 = a(var15);
            var4 = BuiltInRegistries.ITEM.getKey(var15.getItem()).getPath() + " x" + var15.getCount() + (var2.f_o ? "" : " (already there)");
         }

         PlayerBypass.I_f var24 = this.d(var18, var20, var9, var2.f_e);
         if (var24 == null) {
            if (!a(var1, var18, var20, var9)) {
               if (!this.c(var18, var20, var9, var2.f_e)) {
                  if (var3 != PlayerBypass.I_d.HEARD || !this.a(var18, var20, var9, var2.f_e)) {
                     if (var3 != PlayerBypass.I_d.ITEMS || (var2.f_o ? !this.a(var18, var20, var9, var2.f_e) : !this.b(var18, var20, var9, var2.f_e))) {
                        if (var3 == PlayerBypass.I_d.ITEMS && !var14 && var21 > 5.0) {
                           this.a(var2, var18, var20, var9, null, null, var21, var4);
                        } else if (var3 == PlayerBypass.I_d.HEARD && var2.f_m && var21 > 8.0) {
                           this.a(var3, var18, var20, var9, var2.f_e, null, null, var21, var4, this.a(var3, var18, var9, var2.f_e));
                        }
                     }
                  }
               }
            }
         } else if (!(var21 <= 5.0) || !(var21 <= var24.b)) {
            if (var3 == PlayerBypass.I_d.ITEMS) {
               this.a(var2, var18, var20, var9, var24.a.f_b, var24.a.f_a, var24.b, var4);
            } else {
               boolean var25 = var3 == PlayerBypass.I_d.HEARD ? this.a(var3, var18, var9, var2.f_e) : true;
               this.a(var3, var18, var20, var9, var2.f_e, var24.a.f_b, var24.a.f_a, var24.b, var4, var25);
            }
         }
      }
   }

   private void a(PlayerBypass.I_b var1, double var2, double var4, double var6, String var8, UUID var9, double var10, String var12) {
      PlayerBypass.I_d var13 = var8 != null ? PlayerBypass.I_d.DROPPED : PlayerBypass.I_d.ITEMS;
      long var14 = ChunkPos.pack(Mth.floor(var2) >> 4, Mth.floor(var6) >> 4);
      this.a(var13, var2, var4, var6, var1.f_e, var8, var9, var10, var12, this.a(PlayerBypass.I_d.ITEMS, var2, var6, var1.f_e));
      PlayerBypass.I_a var16 = (PlayerBypass.I_a)this.f_aj.get(var14);
      if (var16 != null) {
         if (var1.f_o) {
            var16.f_o = true;
         }

         this.f_ak.put(var1.f_k, new PlayerBypass.I_c(var1.f_e, var8, var1.f_o));
      }
   }

   private void b(PlayerBypass.I_b var1) {
      LocalPlayer var2 = this.mc.player;
      double var3 = Math.hypot(var1.f_b - var2.getX(), var1.f_d - var2.getZ());
      int var5 = this.mc.options.getEffectiveRenderDistance() * 16;
      if (var3 < var5 - 24) {
         this.a(PlayerBypass.I_d.EVENT, var1.f_b, var1.f_c, var1.f_d, var1.f_e, null, null, 0.0, var1.f_f, true);
      } else {
         if (this.f_ab.get()) {
            this.a(PlayerBypass.I_d.EVENT, var1.f_b, var1.f_c, var1.f_d, var1.f_e, null, null, var3, var1.f_f + " (far, direction only)");
         }

         if (this.f_Z.get()) {
            NotificationToastRenderer.a(
               com.duelsenjoyer.client.Lang.a("Player activity"),
               com.duelsenjoyer.client.Lang.a(var1.f_f)
                  + " · "
                  + a(var1.f_b - var2.getX(), var1.f_d - var2.getZ())
                  + " "
                  + com.duelsenjoyer.client.Lang.a("(far)"),
               com.duelsenjoyer.client.theme.ThemeManager.k()
            );
         }
      }
   }

   private boolean c(double var1, double var3, double var5, long var7) {
      double var9 = this.f_Q.get().intValue();

      for (PlayerBypass.I_g var12 : this.f_ai.values()) {
         if (var12.f_g && var12.a(var1, var3, var5, var7 - 3000L, var7 + 1500L) <= var9 * var9) {
            return true;
         }
      }

      return false;
   }

   private PlayerBypass.I_f d(double var1, double var3, double var5, long var7) {
      double var9 = this.f_Q.get().intValue();
      double var11 = var9 * var9;
      PlayerBypass.I_g var13 = null;

      for (PlayerBypass.I_g var15 : this.f_ai.values()) {
         if (!var15.f_g) {
            double var16 = var15.a(var1, var3, var5, var7 - 3000L, var7 + 1500L);
            if (var16 <= var11) {
               var11 = var16;
               var13 = var15;
            }
         }
      }

      return var13 == null ? null : new PlayerBypass.I_f(var13, Math.sqrt(var11));
   }

   private static boolean a(BlockState var0) {
      return var0.isAir() || var0.canBeReplaced() || var0.getBlock() instanceof LiquidBlock;
   }

   private PlayerBypass.I_d a(ClientLevel var1, BlockPos var2, BlockState var3, BlockState var4) {
      Block var5 = var3.getBlock();
      Block var6 = var4.getBlock();
      if (var5 == var6) {
         return a(var3, var4) ? PlayerBypass.I_d.USED : null;
      }

      if ((b(var3) || b(var4)) && !a(var3) && !a(var4)) {
         return null;
      }

      if (this.a(var1, var2)) {
         return null;
      }

      boolean var7 = var4.isAir() || var6 instanceof LiquidBlock && !var3.getFluidState().isEmpty();
      if (var7) {
         return !a(var3) && !a(var5) && !this.a(var2) && !this.a(var1, var2, var3) ? PlayerBypass.I_d.BROKEN : null;
      }

      if (!a(var3)) {
         return a(var5, var6);
      }

      if (!(var6 instanceof LiquidBlock) && !a(var6) && var6 != Blocks.MELON && var6 != Blocks.PUMPKIN) {
         if (var6 != Blocks.COBBLESTONE && var6 != Blocks.STONE && var6 != Blocks.OBSIDIAN && var6 != Blocks.BASALT
            || var3.getFluidState().isEmpty() && !b(var1, var2)) {
            return this.a(var1, var2, var4) ? null : PlayerBypass.I_d.PLACED;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean b(BlockState var0) {
      Block var1 = var0.getBlock();
      return var0.is(BlockTags.BASE_STONE_OVERWORLD)
         || var0.is(BlockTags.BASE_STONE_NETHER)
         || var0.is(BlockItemTags.COAL_ORES.block())
         || var0.is(BlockItemTags.IRON_ORES.block())
         || var0.is(BlockItemTags.GOLD_ORES.block())
         || var0.is(BlockItemTags.COPPER_ORES.block())
         || var0.is(BlockItemTags.DIAMOND_ORES.block())
         || var0.is(BlockItemTags.EMERALD_ORES.block())
         || var0.is(BlockItemTags.LAPIS_ORES.block())
         || var0.is(BlockItemTags.REDSTONE_ORES.block())
         || var1 == Blocks.NETHER_QUARTZ_ORE
         || var1 == Blocks.ANCIENT_DEBRIS
         || var1 == Blocks.NETHER_GOLD_ORE
         || var1 == Blocks.GILDED_BLACKSTONE
         || var1 == Blocks.END_STONE
         || var1 == Blocks.OBSIDIAN
         || var1 == Blocks.MOSSY_COBBLESTONE
         || var1 == Blocks.CLAY
         || var1 == Blocks.CHEST
         || var1 == Blocks.TRAPPED_CHEST
         || var1 == Blocks.ENDER_CHEST
         || var1 == Blocks.SPAWNER
         || var1 == Blocks.OAK_PLANKS
         || var1 == Blocks.RAW_IRON_BLOCK
         || var1 == Blocks.RAW_COPPER_BLOCK
         || var1 == Blocks.RAW_GOLD_BLOCK
         || var1 == Blocks.BEDROCK
         || var1 == Blocks.GRAVEL
         || var1 == Blocks.DIRT
         || var1 == Blocks.SOUL_SAND
         || var1 == Blocks.SOUL_SOIL
         || var1 == Blocks.MAGMA_BLOCK
         || var1 == Blocks.COBBLED_DEEPSLATE
         || var1 == Blocks.AMETHYST_BLOCK
         || var1 == Blocks.BUDDING_AMETHYST;
   }

   private boolean a(ClientLevel var1, BlockPos var2) {
      for (Direction var6 : Direction.values()) {
         if (!var1.getBlockState(var2.relative(var6)).isSolidRender()) {
            return false;
         }
      }

      return true;
   }

   private static boolean a(Block var0) {
      return var0 instanceof VegetationBlock
         || var0 instanceof LeavesBlock
         || var0 instanceof FallingBlock
         || var0 instanceof BaseFireBlock
         || var0 instanceof SnowLayerBlock
         || var0 instanceof IceBlock
         || var0 instanceof VineBlock
         || var0 instanceof MultifaceBlock
         || var0 instanceof SugarCaneBlock
         || var0 instanceof CactusBlock
         || var0 instanceof BambooStalkBlock
         || var0 instanceof BambooSaplingBlock
         || var0 instanceof ChorusPlantBlock
         || var0 instanceof ChorusFlowerBlock
         || var0 instanceof ScaffoldingBlock
         || var0 instanceof PointedDripstoneBlock
         || var0 instanceof TurtleEggBlock
         || var0 instanceof FrogspawnBlock
         || var0 instanceof SnifferEggBlock
         || var0 instanceof MovingPistonBlock
         || var0 instanceof PistonHeadBlock
         || var0 instanceof InfestedBlock
         || var0 instanceof GrowingPlantBlock
         || var0 instanceof BubbleColumnBlock
         || var0 instanceof LightBlock
         || var0 instanceof CocoaBlock
         || var0 instanceof LiquidBlock
         || var0 instanceof SculkBlock
         || var0 instanceof SculkVeinBlock
         || var0 instanceof AmethystClusterBlock
         || var0 instanceof HugeMushroomBlock
         || var0 == Blocks.SCULK_CATALYST
         || var0 == Blocks.SCULK_SENSOR
         || var0 == Blocks.SCULK_SHRIEKER
         || var0 == Blocks.FROSTED_ICE;
   }

   private static boolean a(BlockState var0, BlockState var1) {
      Block var2 = var0.getBlock();
      if (var2 instanceof LeverBlock) {
         return a(var0, var1, BlockStateProperties.POWERED);
      }

      if (!(var2 instanceof TrapDoorBlock) && !(var2 instanceof FenceGateBlock)) {
         if (var2 instanceof BarrelBlock) {
            return a(var0, var1, BlockStateProperties.OPEN);
         } else if (var2 instanceof RepeaterBlock) {
            return a(var0, var1, BlockStateProperties.DELAY);
         } else if (var2 instanceof ComparatorBlock) {
            return a(var0, var1, BlockStateProperties.MODE_COMPARATOR);
         } else if (var2 instanceof NoteBlock) {
            return a(var0, var1, BlockStateProperties.NOTE);
         } else if (var2 instanceof CakeBlock) {
            return a(var0, var1, BlockStateProperties.BITES);
         } else if (var2 instanceof RespawnAnchorBlock) {
            return var0.hasProperty(BlockStateProperties.RESPAWN_ANCHOR_CHARGES)
               && (Integer)var1.getValue(BlockStateProperties.RESPAWN_ANCHOR_CHARGES) > (Integer)var0.getValue(BlockStateProperties.RESPAWN_ANCHOR_CHARGES);
         } else if (var2 instanceof JukeboxBlock) {
            return a(var0, var1, BlockStateProperties.HAS_RECORD);
         } else if (var2 instanceof LecternBlock) {
            return a(var0, var1, BlockStateProperties.HAS_BOOK);
         } else if (var2 instanceof DaylightDetectorBlock) {
            return a(var0, var1, BlockStateProperties.INVERTED);
         } else if (var2 instanceof EndPortalFrameBlock) {
            return a(var0, var1, BlockStateProperties.EYE);
         } else {
            return (var2 instanceof AbstractCandleBlock || var2 instanceof CampfireBlock) && var0.hasProperty(BlockStateProperties.LIT)
               ? !(Boolean)var0.getValue(BlockStateProperties.LIT) && (Boolean)var1.getValue(BlockStateProperties.LIT)
               : false;
         }
      } else {
         return a(var0, var1, BlockStateProperties.OPEN)
            && var0.hasProperty(BlockStateProperties.POWERED)
            && !(Boolean)var0.getValue(BlockStateProperties.POWERED)
            && !(Boolean)var1.getValue(BlockStateProperties.POWERED);
      }
   }

   private static boolean a(BlockState var0, BlockState var1, Property<?> var2) {
      return var0.hasProperty(var2) && var1.hasProperty(var2) && !var0.getValue(var2).equals(var1.getValue(var2));
   }

   private static PlayerBypass.I_d a(Block var0, Block var1) {
      if (var1 != Blocks.FARMLAND && var1 != Blocks.DIRT_PATH) {
         String var2 = BuiltInRegistries.BLOCK.getKey(var0).getPath();
         String var3 = BuiltInRegistries.BLOCK.getKey(var1).getPath();
         if (var3.startsWith("stripped_") && !var2.startsWith("stripped_")) {
            return PlayerBypass.I_d.USED;
         } else if ((var0 != Blocks.PUMPKIN || var1 != Blocks.CARVED_PUMPKIN) && (var0 != Blocks.CAKE || !var3.endsWith("candle_cake"))) {
            return var2.contains("copper") && var3.contains("copper") && var2.startsWith("waxed_") != var3.startsWith("waxed_") ? PlayerBypass.I_d.USED : null;
         } else {
            return PlayerBypass.I_d.USED;
         }
      } else {
         return PlayerBypass.I_d.USED;
      }
   }

   private boolean a(BlockPos var1) {
      int var2 = 0;

      for (int var3 = this.f_ah.size(); var2 < var3; var2++) {
         double[] var4 = this.f_ah.get(var2);
         double var5 = var1.getX() + 0.5 - var4[0];
         double var7 = var1.getY() + 0.5 - var4[1];
         double var9 = var1.getZ() + 0.5 - var4[2];
         if (var5 * var5 + var7 * var7 + var9 * var9 < 100.0) {
            return true;
         }
      }

      return false;
   }

   private boolean a(ClientLevel var1, BlockPos var2, BlockState var3) {
      return !var3.is(BlockTags.ENDERMAN_HOLDABLE) ? false : !var1.getEntitiesOfClass(Enderman.class, new AABB(var2).inflate(4.0), var0 -> true).isEmpty();
   }

   private static boolean b(ClientLevel var0, BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         if (!var0.getFluidState(var1.relative(var5)).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private boolean a(long var1, int var3) {
      int var4 = this.f_P.get() + var3;
      return Math.abs(ChunkPos.getX(var1) - (this.mc.player.getBlockX() >> 4)) <= var4
         && Math.abs(ChunkPos.getZ(var1) - (this.mc.player.getBlockZ() >> 4)) <= var4;
   }

   private void a(PlayerBypass.I_d var1, double var2, double var4, double var6, long var8, String var10, UUID var11, double var12, String var14, boolean var15) {
      long var16 = ChunkPos.pack(Mth.floor(var2) >> 4, Mth.floor(var6) >> 4);
      if (this.a(var16, 0)) {
         PlayerBypass.I_a var18 = (PlayerBypass.I_a)this.f_aj.get(var16);
         if (var18 == null) {
            var18 = new PlayerBypass.I_a(var16);
            this.f_aj.put(var16, var18);
         }

         var18.f_b[var1.ordinal()] = Math.max(var18.f_b[var1.ordinal()], var8);
         if (var10 != null && var8 >= var18.f_f) {
            var18.f_f = var8;
            var18.f_d = var10;
            var18.f_e = var11;
         }

         this.a(var16, var1, var8, var10);
         f_N = System.currentTimeMillis();
         if (var15 && this.f_ab.get()) {
            this.a(var1, var2, var4, var6, var8, var10, var11, var12, var14);
         }
      }
   }

   private void a(ClientLevel var1) {
      this.f_ap.clear();
      ObjectIterator var2 = this.f_ak.int2ObjectEntrySet().fastIterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (var1.getEntity(var3.getIntKey()) instanceof ItemEntity var5 && !var5.isRemoved()) {
            this.f_ap.add(new PlayerBypass.I_h(var5, (PlayerBypass.I_c)var3.getValue()));
         } else {
            var2.remove();
         }
      }
   }

   private void c(long var1) {
      this.f_ai.values().removeIf(var2 -> var1 - var2.b() > 10000L);
      this.f_al.values().removeIf(var2 -> var1 - var2 > 5000L);
   }

   private void c(ClientLevel var1, long var2) {
      this.f_ao.clear();
      double var4 = this.mc.player.getX();
      double var6 = this.mc.player.getZ();
      ObjectIterator var8 = this.f_aj.long2ObjectEntrySet().fastIterator();

      while (var8.hasNext()) {
         PlayerBypass.I_a var9 = (PlayerBypass.I_a)((it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var8.next()).getValue();
         long var10 = var9.f_a;
         boolean var12 = var1.getChunkSource().hasChunk(ChunkPos.getX(var10), ChunkPos.getZ(var10));
         var9.f_c = -1L;
         var9.f_g = null;
         var9.f_h = 0;

         for (PlayerBypass.I_d var16 : f_m) {
            long var17 = var9.f_b[var16.ordinal()];
            if (var17 > 0L && var2 - var17 <= 300000L) {
               if (var9.f_g == null) {
                  var9.f_g = var16;
               }

               var9.f_h++;
               var9.f_c = Math.max(var9.f_c, var17);
            }
         }

         if (var9.f_g != null && var12 && this.a(var10, 1)) {
            boolean var19 = !var9.f_m;
            if (var19) {
               var9.f_m = true;
               var9.f_l = System.nanoTime();
            }

            var9.f_i = (ChunkPos.getX(var10) << 4) + 8.0;
            var9.f_j = (ChunkPos.getZ(var10) << 4) + 8.0;
            var9.f_k = Math.hypot(var9.f_i - var4, var9.f_j - var6);
            this.f_ao.add(var9);
            if (!this.f_av) {
               var9.f_n = true;
            }

            if (this.f_av && this.a(var9, var19, var2) && (this.f_aw == null || var9.f_k < this.f_aw.f_k)) {
               this.f_aw = var9;
            }
         } else {
            var8.remove();
         }
      }

      this.f_ao.sort((var0, var1x) -> Double.compare(var0.f_k, var1x.f_k));
   }

   private boolean a(PlayerBypass.I_a var1, boolean var2, long var3) {
      if (var1.f_d != null) {
         if (var3 - var1.f_f > 10000L) {
            return false;
         }

         Long var10 = this.f_an.get(var1.f_d);
         return var10 == null || var3 - var10 > 60000L;
      } else {
         if (!var2) {
            return !var1.f_n && System.nanoTime() - var1.f_l < 10000000000L;
         }

         var1.f_n = false;
         int var5 = ChunkPos.getX(var1.f_a);
         int var6 = ChunkPos.getZ(var1.f_a);

         for (int var7 = -1; var7 <= 1; var7++) {
            for (int var8 = -1; var8 <= 1; var8++) {
               if (var7 != 0 || var8 != 0) {
                  PlayerBypass.I_a var9 = (PlayerBypass.I_a)this.f_aj.get(ChunkPos.pack(var5 + var7, var6 + var8));
                  if (var9 != null && var9.f_m && var9.f_g != null) {
                     var1.f_n = true;
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private void d(long var1) {
      PlayerBypass.I_a var3 = this.f_aw;
      if (var3 != null && var1 - this.f_ax >= 3000L) {
         this.f_ax = var1;
         var3.f_n = true;
         if (var3.f_d != null) {
            this.f_an.put(var3.f_d, var1);
            if (this.f_an.size() > 512) {
               this.f_an.clear();
            }
         }

         double var4 = this.mc.player.getX();
         double var6 = this.mc.player.getZ();
         String var8 = Math.round(var3.f_k) + "m " + a(var3.f_i - var4, var3.f_j - var6);
         String var9 = (var3.f_d != null ? var3.f_d : com.duelsenjoyer.client.Lang.a(var3.f_g == PlayerBypass.I_d.ITEMS ? "Items" : var3.f_g.label)) + " · " + var8;
         f_O = var9;
         if (this.f_Z.get()) {
            if (a(var3, var1)) {
               com.duelsenjoyer.client.util.HudToast.a("PLAYER FOUND!", var9, this.a(var3), false, var3.f_i, var3.f_j);
               this.f_aa.get().play("on", 1.25F, 0.8F);
            } else {
               com.duelsenjoyer.client.util.HudToast.a(var9, this.b(var3));
            }
         }
      }
   }

   private static boolean a(PlayerBypass.I_a var0, long var1) {
      if (var0.f_d != null) {
         return true;
      }

      for (PlayerBypass.I_d var6 : f_m) {
         long var7 = var0.f_b[var6.ordinal()];
         if (var7 > 0L && var1 - var7 <= 300000L && var6 != PlayerBypass.I_d.ITEMS && var6 != PlayerBypass.I_d.DROPPED && var6 != PlayerBypass.I_d.ENTITY && var6 != PlayerBypass.I_d.EVENT) {
            return true;
         }
      }

      return false;
   }

   private ItemStack a(PlayerBypass.I_a var1) {
      ItemStack var2 = new ItemStack(Items.PLAYER_HEAD);

      try {
         ClientPacketListener var3 = this.mc.getConnection();
         if (var3 != null && var1.f_d != null) {
            PlayerInfo var4 = var1.f_e != null ? var3.getPlayerInfo(var1.f_e) : null;
            if (var4 == null) {
               var4 = var3.getPlayerInfo(var1.f_d);
            }

            if (var4 != null && var4.getProfile() != null) {
               var2.set(DataComponents.PROFILE, ResolvableProfile.createResolved(var4.getProfile()));
            }
         }
      } catch (Throwable var5) {
      }

      return var2;
   }

   private ItemStack b(PlayerBypass.I_a var1) {
      try {
         for (PlayerBypass.I_h var3 : this.f_ap) {
            ItemEntity var4 = var3.a;
            if (!var4.isRemoved() && !var4.getItem().isEmpty() && ChunkPos.pack(var4.getBlockX() >> 4, var4.getBlockZ() >> 4) == var1.f_a) {
               return var4.getItem();
            }
         }

         return new ItemStack(var1.f_g == PlayerBypass.I_d.ENTITY ? Items.ARMOR_STAND : (var1.f_g == PlayerBypass.I_d.EVENT ? Items.BELL : Items.BUNDLE));
      } catch (Throwable var5) {
         return null;
      }
   }

   private String d() {
      return com.duelsenjoyer.client.util.EntityUtil.e();
   }

   private static Path e() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("playerbypass-marks.json");
   }

   private void a(long var1, PlayerBypass.I_d var3, long var4, String var6) {
      Long2ObjectOpenHashMap var7 = this.f_aJ;
      if (var7 != null && this.f_V.get()) {
         PlayerBypass.I_e var8 = (PlayerBypass.I_e)var7.get(var1);
         if (var8 == null) {
            if (var7.size() >= 4000) {
               a(var7);
            }

            var8 = new PlayerBypass.I_e(var1);
            var7.put(var1, var8);
         }

         boolean var9 = false;
         if (var4 > var8.f_b) {
            var8.f_b = var4;
            var9 = true;
         }

         if (var8.f_e == null || var3.ordinal() < var8.f_e.ordinal()) {
            var8.f_e = var3;
            var9 = true;
         }

         if (var6 != null && !var6.equals(var8.f_c) && var4 >= var8.f_d) {
            var8.f_c = var6;
            var9 = true;
         }

         if (var6 != null) {
            var8.f_d = Math.max(var8.f_d, var4);
         }

         if (var9) {
            this.f_aG = true;
         }
      }
   }

   private static void a(Long2ObjectOpenHashMap<PlayerBypass.I_e> var0) {
      PlayerBypass.I_e var1 = null;
      ObjectIterator var2 = var0.values().iterator();

      while (var2.hasNext()) {
         PlayerBypass.I_e var3 = (PlayerBypass.I_e)var2.next();
         if (var1 == null || var3.f_b < var1.f_b) {
            var1 = var3;
         }
      }

      if (var1 != null) {
         var0.remove(var1.f_a);
      }
   }

   private void t() {
      this.f_aB.clear();
      Long2ObjectOpenHashMap var1 = this.f_aJ;
      if (var1 != null && !var1.isEmpty() && this.f_V.get() && this.f_T.get()) {
         double var2 = this.mc.player.getX();
         double var4 = this.mc.player.getZ();
         double var6 = 589824.0;
         ObjectIterator var8 = var1.values().iterator();

         while (var8.hasNext()) {
            PlayerBypass.I_e var9 = (PlayerBypass.I_e)var8.next();
            if (var9.f_e != null) {
               double var10 = var9.a() - var2;
               double var12 = var9.b() - var4;
               double var14 = var10 * var10 + var12 * var12;
               if (!(var14 > var6)) {
                  var9.f_f = Math.sqrt(var14);
                  this.f_aB.add(var9);
               }
            }
         }

         this.f_aB.sort((var0, var1x) -> Double.compare(var0.f_f, var1x.f_f));
         if (this.f_aB.size() > 64) {
            this.f_aB.subList(64, this.f_aB.size()).clear();
         }
      }
   }

   private void u() {
      String var1 = this.mc.level != null ? this.d() + "|" : "";
      this.f_aA.entrySet().removeIf(var2 -> {
         if (!var2.getKey().startsWith(var1)) {
            return false;
         }

         var2.getValue().clear();
         return var2.getValue() != this.f_aJ;
      });
      this.f_aB.clear();
      this.f_aG = true;
      if (this.f_aF) {
         this.x();
      } else {
         this.f_aC.add(var1);
         this.v();
      }
   }

   private void v() {
      if (!this.f_aE) {
         this.f_aE = true;
         f_aM.execute(() -> {
            HashMap var1 = new HashMap();

            try {
               Path var2 = e();
               if (Files.exists(var2)) {
                  JsonObject var3 = JsonParser.parseString(Files.readString(var2, StandardCharsets.UTF_8)).getAsJsonObject();
                  JsonObject var4 = var3.getAsJsonObject("scopes");
                  if (var4 != null) {
                     for (java.util.Map.Entry var6 : var4.entrySet()) {
                        ArrayList var7 = new ArrayList();

                        for (JsonElement var9 : ((JsonElement)var6.getValue()).getAsJsonArray()) {
                           try {
                              JsonArray var10 = var9.getAsJsonArray();
                              PlayerBypass.I_e var11 = new PlayerBypass.I_e(ChunkPos.pack(var10.get(0).getAsInt(), var10.get(1).getAsInt()));
                              var11.f_b = var10.get(2).getAsLong();
                              var11.f_c = var10.get(3).isJsonNull() ? null : var10.get(3).getAsString();
                              var11.f_d = var11.f_c != null ? var11.f_b : 0L;
                              var11.f_e = PlayerBypass.I_d.SEEN;
                              String var12 = var10.get(4).getAsString();

                              for (PlayerBypass.I_d var16 : f_m) {
                                 if (var16.name().equals(var12)) {
                                    var11.f_e = var16;
                                 }
                              }

                              var7.add(var11);
                           } catch (Throwable var17) {
                           }
                        }

                        var1.put((String)var6.getKey(), var7);
                     }
                  }
               }
            } catch (Throwable var18) {
            }

            this.f_aD = var1;
         });
      }
   }

   private void w() {
      Map<String, List<PlayerBypass.I_e>> var1 = this.f_aD;
      if (var1 != null) {
         this.f_aD = null;

         for (java.util.Map.Entry<String, List<PlayerBypass.I_e>> var3 : var1.entrySet()) {
            boolean var4 = false;

            for (String var6 : this.f_aC) {
               if (var3.getKey().startsWith(var6)) {
                  var4 = true;
                  break;
               }
            }

            if (!var4) {
               Long2ObjectOpenHashMap<PlayerBypass.I_e> var10 = this.f_aA.computeIfAbsent(var3.getKey(), var0 -> new Long2ObjectOpenHashMap<>());

               for (PlayerBypass.I_e var7 : var3.getValue()) {
                  PlayerBypass.I_e var8 = (PlayerBypass.I_e)var10.get(var7.f_a);
                  if (var8 == null) {
                     if (var10.size() < 4000) {
                        var10.put(var7.f_a, var7);
                     }
                  } else if (var8.f_c == null && var7.f_c != null) {
                     var8.f_c = var7.f_c;
                  }
               }
            }
         }

         boolean var9 = !this.f_aC.isEmpty();
         this.f_aC.clear();
         this.f_aF = true;
         this.f_aK = 0;
         if (var9) {
            this.x();
         }
      }
   }

   private void x() {
      if (this.f_aF) {
         this.f_aG = false;
         this.f_aH = System.currentTimeMillis();
         HashMap<String, long[][]> var1 = new HashMap<>();
         HashMap<String, String[][]> var2 = new HashMap<>();

         for (java.util.Map.Entry var4 : this.f_aA.entrySet()) {
            if (!((Long2ObjectOpenHashMap)var4.getValue()).isEmpty()) {
               int var5 = ((Long2ObjectOpenHashMap)var4.getValue()).size();
               int var6 = 0;
               long[][] var7 = new long[var5][];
               String[][] var8 = new String[var5][];

               for (ObjectIterator var9 = ((Long2ObjectOpenHashMap)var4.getValue()).values().iterator(); var9.hasNext(); var6++) {
                  PlayerBypass.I_e var10 = (PlayerBypass.I_e)var9.next();
                  var7[var6] = new long[]{ChunkPos.getX(var10.f_a), ChunkPos.getZ(var10.f_a), var10.f_b};
                  var8[var6] = new String[]{var10.f_c, var10.f_e == null ? PlayerBypass.I_d.SEEN.name() : var10.f_e.name()};
               }

               var1.put((String)var4.getKey(), var7);
               var2.put((String)var4.getKey(), var8);
            }
         }

         f_aM.execute(() -> {
            try {
               JsonObject var2x = new JsonObject();

               for (java.util.Map.Entry<String, long[][]> var4x : var1.entrySet()) {
                  long[][] var5x = (long[][])var4x.getValue();
                  String[][] var6x = (String[][])var2.get(var4x.getKey());
                  JsonArray var7x = new JsonArray();

                  for (int var8x = 0; var8x < var5x.length; var8x++) {
                     JsonArray var9x = new JsonArray();
                     var9x.add((int)var5x[var8x][0]);
                     var9x.add((int)var5x[var8x][1]);
                     var9x.add(var5x[var8x][2]);
                     if (var6x[var8x][0] == null) {
                        var9x.add(JsonNull.INSTANCE);
                     } else {
                        var9x.add(var6x[var8x][0]);
                     }

                     var9x.add(var6x[var8x][1]);
                     var7x.add(var9x);
                  }

                  var2x.add((String)var4x.getKey(), var7x);
               }

               JsonObject var11 = new JsonObject();
               var11.addProperty("version", 1);
               var11.add("scopes", var2x);
               Path var12 = e();
               Files.createDirectories(var12.getParent());
               Path var13 = var12.resolveSibling(var12.getFileName() + ".tmp");
               Files.writeString(var13, var11.toString(), StandardCharsets.UTF_8);
               ServerUtil.a(var13, var12);
            } catch (Throwable var10x) {
            }
         });
      }
   }

   private void a(PlayerBypass.I_d var1, double var2, double var4, double var6, long var8, String var10, UUID var11, double var12, String var14) {
      if (f_aN.get() <= 2000) {
         String var15 = this.d();
         String var16 = this.mc.level != null ? this.mc.level.dimension().identifier().getPath() : "?";
         String var17 = LocalDateTime.ofInstant(Instant.ofEpochMilli(var8), ZoneId.systemDefault()).format(f_aO);
         double var18 = this.mc.player != null ? Math.sqrt(this.mc.player.distanceToSqr(var2, var4, var6)) : -1.0;
         String var20 = String.format(
            Locale.ROOT,
            "%s | %s | %s | %d %d %d | %s | %s | %s %s | %.1fm | you %.1fm%n",
            var17,
            var15,
            var16,
            Mth.floor(var2),
            Mth.floor(var4),
            Mth.floor(var6),
            var1.name(),
            var14,
            var10 == null ? "?" : var10,
            var11 == null ? "-" : var11,
            var12,
            var18
         );
         f_aN.incrementAndGet();
         f_aM.execute(() -> {
            try {
               Path var1x = FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("logs");
               Files.createDirectories(var1x);
               Path var2x = var1x.resolve("playerbypass.log");
               if (Files.exists(var2x) && Files.size(var2x) > 2097152L) {
                  Files.move(var2x, var1x.resolve("playerbypass.old.log"), StandardCopyOption.REPLACE_EXISTING);
               }

               Files.writeString(var2x, var20, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (Throwable var6x) {
            } finally {
               f_aN.decrementAndGet();
            }
         });
      }
   }

   private static String a(long var0, long var2) {
      long var4 = Math.max(0L, (var2 - var0) / 1000L);
      if (var4 < 45L) {
         return com.duelsenjoyer.client.Lang.a("just now");
      }

      long var6 = Math.max(1L, (var4 + 15L) / 60L);
      if (var6 < 90L) {
         return com.duelsenjoyer.client.Lang.a("%d min ago", var6);
      }

      long var8 = (var6 + 30L) / 60L;
      return var8 < 48L ? com.duelsenjoyer.client.Lang.a("%d h ago", var8) : com.duelsenjoyer.client.Lang.a("%d d ago", (var8 + 12L) / 24L);
   }

   private static String a(double var0, double var2) {
      double var4 = Math.toDegrees(Math.atan2(var0, -var2));
      String[] var6 = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
      return com.duelsenjoyer.client.Lang.a(var6[Math.floorMod((int)Math.round(var4 / 45.0), 8)]);
   }

   private static float b(long var0, long var2) {
      return 1.0F - 0.65F * Mth.clamp((float)(var2 - var0) / 300000.0F, 0.0F, 1.0F);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.mc.player != null && this.mc.level != null) {
         long var2 = System.currentTimeMillis();
         int var4 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         int var5 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         if (this.f_T.get()) {
            double var6 = System.nanoTime() % 3600000000000L / 1.0E9;
            int var8 = 0;

            for (int var9 = Math.min(this.f_ao.size(), 48); var8 < var9; var8++) {
               PlayerBypass.I_a var10 = this.f_ao.get(var8);
               float var11 = b(var10.f_c, var2);
               float var12 = Render2DUtil.c(Mth.clamp((float)(System.nanoTime() - var10.f_l) / 7.0E8F, 0.0F, 1.0F));
               float var13 = var2 - var10.f_c < 30000L ? 0.8F + 0.2F * (float)Math.sin(var6 * 4.0) : 1.0F;
               int var14 = Render2DUtil.a(var5, var4, var11);
               double var15 = ChunkPos.getX(var10.f_a) << 4;
               double var17 = ChunkPos.getZ(var10.f_a) << 4;
               double var19 = 8.0 * (1.0 - Math.min(1.0F, var12));
               double var21 = this.f_U.get().intValue();
               Render3DUtil.a(
                  new Vec3(var15 + var19, var21, var17 + var19),
                  new Vec3(var15 + 16.0 - var19, var21, var17 + var19),
                  new Vec3(var15 + 16.0 - var19, var21, var17 + 16.0 - var19),
                  new Vec3(var15 + var19, var21, var17 + 16.0 - var19),
                  Render2DUtil.a(var14, 0.22F * var11 * var13),
                  Render2DUtil.a(var14, 0.9F * var11 * var13),
                  2.0F,
                  true
               );
               double var23 = Math.sqrt(var1.f_b.distanceToSqr(var10.f_i, var21, var10.f_j));
               float var25 = (float)Mth.clamp(var23 * 0.012, 0.32, 2.4);
               String var26 = var10.f_g == PlayerBypass.I_d.ITEMS && var10.f_h == 1 && !var10.f_o ? com.duelsenjoyer.client.Lang.a("≤5 min") : a(var10.f_c, var2);
               String var27 = com.duelsenjoyer.client.Lang.a(var10.f_g.label)
                  + (var10.f_h > 1 ? " +" + (var10.f_h - 1) : "")
                  + (var10.f_d != null ? " · " + var10.f_d : "")
                  + " · "
                  + var26;
               Render3DUtil.a(var27, new Vec3(var10.f_i, var21 + 1.0 + var23 * 0.015, var10.f_j), Render2DUtil.a(Render2DUtil.a(var14, -1, 0.55F), 0.95F), var25, true);
            }

            if (this.f_V.get()) {
               var8 = Render2DUtil.a(var5, -6514261, 0.35F);
               int var31 = 0;

               for (int var33 = this.f_aB.size(); var31 < var33; var31++) {
                  PlayerBypass.I_e var35 = this.f_aB.get(var31);
                  if (var35.f_e != null && !this.f_aj.containsKey(var35.f_a)) {
                     double var37 = ChunkPos.getX(var35.f_a) << 4;
                     double var40 = ChunkPos.getZ(var35.f_a) << 4;
                     double var16 = this.f_U.get().intValue();
                     double var18 = var37 + 8.0;
                     double var20 = var40 + 8.0;
                     Render3DUtil.a(
                        new Vec3(var37 + 1.0, var16, var40 + 1.0),
                        new Vec3(var37 + 15.0, var16, var40 + 1.0),
                        new Vec3(var37 + 15.0, var16, var40 + 15.0),
                        new Vec3(var37 + 1.0, var16, var40 + 15.0),
                        Render2DUtil.a(var8, 0.08F),
                        Render2DUtil.a(var8, 0.45F),
                        1.5F,
                        true
                     );
                     double var22 = Math.sqrt(var1.f_b.distanceToSqr(var18, var16, var20));
                     float var24 = (float)Mth.clamp(var22 * 0.011, 0.3, 2.0);
                     String var45 = (
                           var35.f_c != null ? com.duelsenjoyer.client.Lang.a("Player") + " · " + var35.f_c : com.duelsenjoyer.client.Lang.a(var35.f_e.label)
                        )
                        + " · "
                        + a(var35.f_b, var2);
                     Render3DUtil.a(var45, new Vec3(var18, var16 + 1.0 + var22 * 0.015, var20), Render2DUtil.a(Render2DUtil.a(var8, -1, 0.4F), 0.6F), var24, true);
                  }
               }
            }
         }

         if (this.f_X.get() && !this.f_ap.isEmpty()) {
            double var28 = 4096.0;
            int var30 = 0;
            int var32 = 0;

            for (int var34 = this.f_ap.size(); var32 < var34 && var30 < 80; var32++) {
               PlayerBypass.I_h var36 = this.f_ap.get(var32);
               ItemEntity var38 = var36.a;
               if (!var38.isRemoved()) {
                  Vec3 var39 = var38.getPosition(var1.f_c);
                  double var41 = var1.f_b.distanceToSqr(var39);
                  if (!(var41 > var28)) {
                     var30++;
                     int var42 = Render2DUtil.a(-723976, var4, 0.35F * b(var36.b.a, var2));
                     float var43 = (float)Mth.clamp(Math.sqrt(var41) * 0.012, 0.25, 0.9);
                     String var44 = var38.getItem().getHoverName().getString()
                        + " x"
                        + var38.getItem().getCount()
                        + " · "
                        + (var36.b.b != null ? var36.b.b : com.duelsenjoyer.client.Lang.a("Items"))
                        + " · "
                        + (var36.b.c ? a(var36.b.a, var2) : com.duelsenjoyer.client.Lang.a("≤5 min"));
                     Render3DUtil.a(var44, var39.add(0.0, 0.75, 0.0), var42, var43, true);
                  }
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_Y.get() && this.mc.player != null && !this.mc.gui.hud.isHidden()) {
         GuiGraphicsExtractor var2 = var1.f_a;
         int var3 = this.f_ao.size();
         String var4 = var3 == 0
            ? com.duelsenjoyer.client.Lang.a("Player activity: none")
            : (var3 == 1 ? com.duelsenjoyer.client.Lang.a("Player activity: 1 chunk") : com.duelsenjoyer.client.Lang.a("Player activity: %d chunks", var3));
         if (var3 > 0) {
            PlayerBypass.I_a var5 = this.f_ao.get(0);
            var4 = var4
               + " · "
               + (var5.f_d != null ? var5.f_d : com.duelsenjoyer.client.Lang.a(var5.f_g.label))
               + " "
               + Math.round(var5.f_k)
               + "m "
               + a(var5.f_i - this.mc.player.getX(), var5.f_j - this.mc.player.getZ());
         }

         float var7 = this.mc.getWindow().getGuiScaledWidth();
         int var6 = var3 > 0 ? com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000 : -6514261;
         Render2DUtil.a(var2, var4, var7 / 2.0F, 8.0F, 0.85F, var3 > 0 ? -723976 : -6514261, var6, 1.0F);
      }
   }

   private static final class I_a {
      final long f_a;
      final long[] f_b = new long[PlayerBypass.f_m.length];
      long f_c = -1L;
      String f_d;
      UUID f_e;
      long f_f;
      PlayerBypass.I_d f_g;
      int f_h;
      double f_i;
      double f_j;
      double f_k;
      long f_l;
      boolean f_m;
      boolean f_n;
      boolean f_o;

      I_a(long var1) {
         this.f_a = var1;
      }
   }

   private static final class I_b {
      PlayerBypass.I_d f_a;
      double f_b;
      double f_c;
      double f_d;
      final long f_e = System.currentTimeMillis();
      String f_f;
      BlockPos f_g;
      BlockState f_h;
      BlockState f_i;
      boolean f_j;
      int f_k = -1;
      int f_l;
      boolean f_m;
      boolean f_n;
      boolean f_o;
      int f_p;
      boolean f_q;
      int[] f_r;
      BlockPos f_s;

      static PlayerBypass.I_b a(PlayerBypass.I_d var0, double var1, double var3, double var5, String var7) {
         PlayerBypass.I_b var8 = new PlayerBypass.I_b();
         var8.f_a = var0;
         var8.f_b = var1;
         var8.f_c = var3;
         var8.f_d = var5;
         var8.f_f = var7;
         return var8;
      }

      static PlayerBypass.I_b a(PlayerBypass.I_d var0, BlockPos var1, BlockState var2, BlockState var3, boolean var4) {
         PlayerBypass.I_b var5 = a(var0, var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5, null);
         var5.f_g = var1;
         var5.f_h = var2;
         var5.f_i = var3;
         var5.f_j = var4;
         return var5;
      }
   }

   private record I_c(long a, String b, boolean c) {
   }

   private enum I_d {
      SEEN("Player"),
      MINING("Mining"),
      BROKEN("Broke blocks"),
      PLACED("Placed blocks"),
      USED("Used blocks"),
      FLYING("Flying (elytra)"),
      RIDING("Riding"),
      EVENT("World event"),
      THREW("Threw / shot"),
      DROPPED("Dropped items"),
      ENTITY("Placed entity"),
      HEARD("Heard a player"),
      ITEMS("Items");

      final String label;

      I_d(String var3) {
         this.label = var3;
      }
   }

   private static final class I_e {
      final long f_a;
      long f_b;
      String f_c;
      long f_d;
      PlayerBypass.I_d f_e;
      double f_f;

      I_e(long var1) {
         this.f_a = var1;
      }

      double a() {
         return (ChunkPos.getX(this.f_a) << 4) + 8.0;
      }

      double b() {
         return (ChunkPos.getZ(this.f_a) << 4) + 8.0;
      }
   }

   private record I_f(PlayerBypass.I_g a, double b) {
   }

   private static final class I_g {
      final UUID f_a;
      final String f_b;
      final long[] f_c = new long[128];
      final double[] f_d = new double[384];
      int f_e;
      int f_f;
      boolean f_g;
      long f_h = -9223372036854775808L;
      long f_i;

      I_g(UUID var1, String var2) {
         this.f_a = var1;
         this.f_b = var2;
      }

      void a(long var1, double var3, double var5, double var7) {
         this.f_c[this.f_e] = var1;
         this.f_d[this.f_e * 3] = var3;
         this.f_d[this.f_e * 3 + 1] = var5;
         this.f_d[this.f_e * 3 + 2] = var7;
         this.f_e = (this.f_e + 1) % 128;
         this.f_f = Math.min(128, this.f_f + 1);
      }

      void a() {
         this.f_e = 0;
         this.f_f = 0;
      }

      long b() {
         return this.f_f == 0 ? 0L : this.f_c[Math.floorMod(this.f_e - 1, 128)];
      }

      double a(double var1, double var3, double var5, long var7, long var9) {
         double var11 = 1.7976931348623157E308;

         for (int var13 = 0; var13 < this.f_f; var13++) {
            long var14 = this.f_c[var13];
            if (var14 >= var7 && var14 <= var9) {
               double var16 = this.f_d[var13 * 3] - var1;
               double var18 = this.f_d[var13 * 3 + 2] - var5;
               double var20 = this.f_d[var13 * 3 + 1] + 1.0 - var3;
               double var22 = var16 * var16 + var20 * var20 + var18 * var18;
               if (var22 < var11) {
                  var11 = var22;
               }
            }
         }

         return var11;
      }
   }

   private record I_h(ItemEntity a, PlayerBypass.I_c b) {
   }
}
