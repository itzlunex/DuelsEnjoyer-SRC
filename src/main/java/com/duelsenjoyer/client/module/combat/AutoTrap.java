package com.duelsenjoyer.client.module.combat;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.Plane;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class AutoTrap extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<AutoTrap.I_f> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<AutoTrap.I_a> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<AutoTrap.I_h> f_x;
   private final com.duelsenjoyer.client.setting.Setting<AutoTrap.I_g> f_y;
   private final com.duelsenjoyer.client.setting.Setting<AutoTrap.I_c> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.setting.RangeSetting f_G;
   private final com.duelsenjoyer.client.setting.Setting<AutoTrap.I_e> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_K;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O;
   private Player f_P;
   private long f_Q;
   private boolean f_R;
   private int f_S;
   private boolean f_T;
   private long f_U;
   private long f_V;
   private volatile long f_W;
   private final Map<Long, Long> f_X = new HashMap<>();
   private static final int f_Y = 9;
   private static final long f_Z = 330L;
   private static final int f_aa = 3;
   private static final long f_ab = 1800000L;
   private final ArrayDeque<Long> f_ac = new ArrayDeque<>();
   private final Map<Long, AutoTrap.I_b> f_ad = new HashMap<>();
   private int f_ae;
   private int f_af;
   private long f_ag;
   private String f_ah = "";
   private final Map<Long, Boolean> f_ai = new ConcurrentHashMap<>();
   private int f_aj = -1;
   private ItemStack f_ak = ItemStack.EMPTY;
   private ItemStack f_al = ItemStack.EMPTY;
   private long f_am;
   private int f_an;
   private int f_ao;
   private long f_ap;
   private volatile int f_aq;
   private final Set<Long> f_ar = ConcurrentHashMap.newKeySet();
   private final Map<Long, Integer> f_as = new HashMap<>();
   private static final int f_at = 3;
   private boolean f_au;
   private int f_av;
   private List<int[]> f_aw = List.of();
   private boolean f_ax;
   private int f_ay;
   private static final int f_az = 60;
   private Vec3 f_aA;
   private ClientLevel f_aB;
   private long f_aC;
   private boolean f_aD;
   private boolean f_aE;
   private long f_aF = -1000L;
   private static final int f_aG = 20;
   private final Map<Integer, ArrayDeque<double[]>> f_aH = new HashMap<>();
   private long f_aI;
   private int f_aJ;
   private boolean f_aK;
   private static final int f_aL = 30;
   private int f_aM;
   private boolean f_aN;
   private BlockPos f_aO;
   private long f_aP;
   private boolean f_aQ;
   private static final int f_aR = 16;
   private static final int f_aS = 4;
   private static final long f_aT = 60L;
   private final Map<Long, Long> f_aU = new ConcurrentHashMap<>();
   private final Map<Long, Boolean> f_aV = new ConcurrentHashMap<>();
   private long f_aW;
   private BlockPos f_aX;
   private long f_aY = -1L;
   private long f_aZ = -1L;
   private long f_ba;
   private int f_bb;
   private int f_bc;
   private int f_bd;
   private volatile List<BlockPos> f_be = List.of();
   private volatile BlockPos f_bf;
   private static final double[] f_bg = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};
   private static final double[] f_bh = new double[]{1.0, 0.9, 0.5};

   public AutoTrap() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-trap",
         "Auto Trap",
         "Boxes an enemy in with obsidian: walls at feet and head height, roof and floor. Runs by itself: every enemy in range is boxed automatically, the server head flicks to each block (also through players)."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Box");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Cobwebs");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Placement");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.settings.createGroup("Blocks");
      com.duelsenjoyer.client.setting.SettingGroup var6 = this.settings.createGroup("Render");
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("target"))
                     .title("Target"))
                  .description("Which enemy is boxed: the nearest, the one with the lowest health or the one closest to your crosshair."))
               .defaultValue(AutoTrap.I_f.Nearest))
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("trap-range")
            .title("Target Range")
            .description("Enemies this close to your eyes (blocks, to their hitbox) are trapped. Up to 3 the whole box is in reach.")
            .defaultValue(Double.valueOf(3.0))
            .range(1.0, 5.0)
            .sliderRange(1.0, 5.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description("Always = traps while the module is on. Holding Block = only while you hold obsidian (or another trap block) in your main hand."))
               .defaultValue(AutoTrap.I_a.Always))
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("disable-when-done")
            .title("Auto Disable")
            .description(
               "Turns itself off when the box is complete or there is no target (one press = one trap). Off = stays on and traps every enemy that comes into range by itself, re-placing broken blocks."
            )
            .defaultValue(false)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-while-using")
            .title("Pause While Using")
            .description("Does not place while you eat, drink, block or draw a bow.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("roof").title("Roof").description("Also covers the block above the head (stops jumping / pearling up).").defaultValue(true).build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("roof-first")
            .title("Roof First")
            .description("Places the roof before the walls. Off = walls first, roof last.")
            .defaultValue(false)
            .visible(this.f_r::get)
            .build()
      );
      this.f_t = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("floor").title("Floor").description("Also fills the block under the feet if it is open.").defaultValue(true).build());
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("prefer-escape-cells")
            .title("Prefer Escape Cells")
            .description("Closes the side the target is walking towards first.")
            .defaultValue(true)
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("rtpqueue-trap")
            .title("RTPQueue Trap")
            .description(
               "For the RTP queue, where you both spawn on the same block: builds the box around both of you, so the enemy is locked in with you. Holds you still and jumps for the roof by itself while it builds."
            )
            .defaultValue(false)
            .build()
      );
      this.f_w = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("cobweb-first")
            .title("Cobwebs")
            .description(
               "Also places cobwebs into the enemy (needs cobwebs in your hotbar; without any only the box is built). When they go in: Cobweb Order below. Place Mode Flick is recommended: Legit often cannot see every wall around a moving enemy."
            )
            .defaultValue(false)
            .build()
      );
      this.f_x = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("cobweb-order"))
                        .title("Cobweb Order"))
                     .description(
                        "First = cobwebs into the enemy first, the box once they are stuck. After Box = the box first, then cobwebs into the enemy inside it. RTPQueue Trap always builds the box first and then places two cobwebs (feet and head)."
                     ))
                  .defaultValue(AutoTrap.I_h.First))
               .visible(this.f_w::get))
            .build()
      );
      this.f_y = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("cobweb-height"))
                        .title("Cobweb Height"))
                     .description("Feet = one cobweb at the feet (fastest). Body = feet and head."))
                  .defaultValue(AutoTrap.I_g.Body))
               .visible(this.f_w::get))
            .build()
      );
      this.f_z = var4.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("place-mode"))
                     .title("Place Mode"))
                  .description(
                     "Flick = flicks the server head to any support face in reach and places, also through players and behind blocks. Legit = only faces that point at you and are visible."
                  ))
               .defaultValue(AutoTrap.I_c.Flick))
            .build()
      );
      this.f_A = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("click-range")
            .title("Place Range")
            .description("Max distance from your eyes to the clicked block. 4.5 is vanilla reach. Flick goes a bit further only when a wall cannot be closed otherwise.")
            .defaultValue(Double.valueOf(4.5))
            .range(2.0, 4.5)
            .sliderRange(2.0, 4.5)
            .decimalPlaces(2)
            .build()
      );
      this.f_B = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("burst")
            .title("Blocks Per Tick")
            .description("How many blocks Flick places in a single tick. 9 = walls of a normal box at once.")
            .defaultValue(Integer.valueOf(9))
            .range(1, 20)
            .sliderRange(1, 20)
            .visible(() -> this.f_z.get() == AutoTrap.I_c.Flick)
            .build()
      );
      this.f_C = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("packet-limit")
            .title("Packet Limit")
            .description("Never more than 9 blocks in 0.3 seconds: Paper servers ignore everything above that. Off = faster on servers without this limit.")
            .defaultValue(true)
            .build()
      );
      this.f_D = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("strict-fallback")
            .title("Strict Fallback")
            .description("If the server undoes most of the blocks, places one block per tick with an exact rotation for 30 minutes.")
            .defaultValue(true)
            .visible(() -> this.f_z.get() == AutoTrap.I_c.Flick)
            .build()
      );
      this.f_E = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("jump-for-roof")
            .title("Jump For Roof")
            .description("Jumps by itself when the roof cannot be placed from the ground. If a jump is not enough, it puts one block under you.")
            .defaultValue(true)
            .visible(this.f_r::get)
            .build()
      );
      this.f_F = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("step-aside")
            .title("Step Aside")
            .description(
               "Takes a short step by itself when you stand where a wall has to go or a webbed enemy is just out of reach. Only while you press no movement key and never off an edge."
            )
            .defaultValue(true)
            .build()
      );
      this.f_G = var4.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Place Delay")
            .description("Pause between two placements (random inside the span).")
            .defaultValue(0.0, 0.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 250.0)
            .unit("ms")
            .build()
      );
      this.f_H = var4.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("rotation"))
                     .title("Rotation"))
                  .description("Snap = turns the server head in one tick (fastest). Smooth = human-like turn with the speed below. The camera never moves."))
               .defaultValue(AutoTrap.I_e.Snap))
            .build()
      );
      this.f_I = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("turn-speed")
            .title("Turn Speed")
            .description("Max degrees per tick for the smooth rotation.")
            .defaultValue(Double.valueOf(90.0))
            .range(20.0, 180.0)
            .sliderRange(20.0, 180.0)
            .decimalPlaces(0)
            .visible(() -> this.f_H.get() == AutoTrap.I_e.Smooth)
            .build()
      );
      this.f_J = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("setback-pause")
            .title("Setback Pause")
            .description("After the server teleports you back (rubberband), waits this long (ms) before placing again.")
            .defaultValue(Integer.valueOf(600))
            .range(0, 3000)
            .sliderRange(0, 2000)
            .build()
      );
      this.f_K = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("crying-obsidian")
            .title("Crying Obsidian")
            .description("Also uses crying obsidian when you have no obsidian.")
            .defaultValue(true)
            .build()
      );
      this.f_L = var5.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ender-chest").title("Ender Chest").description("Uses ender chests as a last resort.").defaultValue(false).build());
      this.f_M = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("switch-back")
            .title("Switch Back")
            .description("Switches to the block only for the click and straight back to your slot. Off = keeps it in hand.")
            .defaultValue(true)
            .build()
      );
      this.f_N = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("from-inventory")
            .title("From Inventory")
            .description("Also takes blocks from your main inventory, not only the hotbar (inventory clicks, always switched back).")
            .defaultValue(false)
            .build()
      );
      this.f_O = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("render")
            .title("Render")
            .description("Shows the planned cells in your theme colours; the next one is highlighted.")
            .defaultValue(true)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.f_P = null;
      this.f_Q = com.duelsenjoyer.client.util.InventoryUtil.b();
      this.f_R = false;
      this.f_S = 0;
      this.f_T = false;
      this.f_V = 0L;
      this.f_X.clear();
      this.f_ad.clear();
      this.f_ar.clear();
      this.f_ai.clear();
      this.f_as.clear();
      this.f_au = false;
      this.f_ay = 0;
      this.f_aA = null;
      this.f_ae = 0;
      this.f_af = 0;
      this.f_aD = false;
      this.f_aJ = 0;
      this.f_aM = 0;
      this.f_aO = null;
      this.f_aQ = false;
      this.f_aF = -1000L;
      this.f_aH.clear();
      this.u();
      this.f_be = List.of();
      this.f_bf = null;
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, long var3) {
      BlockPos var5 = this.f_aO;
      if (var3 <= this.f_aP && b(var2, var5, var2.getBlockState(var5))) {
         if (var1.getY() + Math.min(0.0, var1.getDeltaMovement().y) < var5.getY() + 1.0) {
            return true;
         }

         AutoTrap.I_d var6 = this.a(var1, var2, var5, true);
         if (var6 != null) {
            this.f_T = true;
            this.f_U = var3;
            com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var6.d), 70, this.v(), 1.0F, 3, () -> {
               this.f_T = false;
               LocalPlayer var3x = this.mc.player;
               com.duelsenjoyer.client.util.SlotRef var4 = this.w();
               if (var3x != null && this.mc.level != null && this.isActive() && var4.a() && !var3x.getBoundingBox().intersects(new AABB(var5))) {
                  Vec3 var5x = this.a(var3x, this.mc.level, var6, this.c(var3x));
                  if (var5x != null) {
                     this.a(var4, var5xx -> this.a(var3x, var5xx, var5, new BlockHitResult(var5x, var6.c, var6.b, false), false));
                  }
               }
            });
         }

         return true;
      } else {
         this.f_aO = null;
         return false;
      }
   }

   private KeyMapping[] a() {
      return new KeyMapping[]{this.mc.options.keyUp, this.mc.options.keyDown, this.mc.options.keyLeft, this.mc.options.keyRight};
   }

   private void b() {
      if (this.f_aK) {
         this.f_aK = false;
         com.duelsenjoyer.client.module.movement.MovementKeyHelper.b(this.mc.options.keyJump);
      }

      if (this.f_aN) {
         this.f_aN = false;

         for (KeyMapping var4 : this.a()) {
            com.duelsenjoyer.client.module.movement.MovementKeyHelper.b(var4);
         }
      }
   }

   @Override
   public void onDeactivate() {
      this.b();
      com.duelsenjoyer.client.util.RotationUtil.a(this);
      this.f_T = false;
      this.f_aD = false;
      this.f_P = null;
      this.f_be = List.of();
      this.f_bf = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundPlayerPositionPacket) {
         this.f_W = System.currentTimeMillis();
      } else if (var1.f_a instanceof ClientboundBlockChangedAckPacket var2) {
         this.f_aq = var2.sequence();
      } else if (var1.f_a instanceof ClientboundLoginPacket || var1.f_a instanceof ClientboundRespawnPacket) {
         this.f_aq = -1;
      } else if (!this.f_aU.isEmpty() || !this.f_ar.isEmpty()) {
         if (var1.f_a instanceof ClientboundBlockUpdatePacket var6) {
            this.a(var6.getPos(), var6.getBlockState());
         } else if (var1.f_a instanceof ClientboundSectionBlocksUpdatePacket var4) {
            var4.runUpdates(this::a);
         }
      }
   }

   private void a(BlockPos var1, BlockState var2) {
      long var3 = var1.asLong();
      if (this.f_ar.contains(var3)) {
         this.f_ai.put(var3, var2.canBeReplaced());
      }

      if (this.f_aU.containsKey(var3)) {
         this.f_aV.put(var3, var2.is(Blocks.COBWEB));
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemOnPacket var2) {
         this.f_an = var2.sequence();
      }

      if (var1.f_a instanceof ServerboundUseItemOnPacket || var1.f_a instanceof ServerboundUseItemPacket) {
         synchronized (this.f_ac) {
            this.f_ac.addLast(System.nanoTime() / 1000000L);
            if (this.f_ac.size() > 64) {
               this.f_ac.removeFirst();
            }
         }
      }
   }

   private int c() {
      if (!this.f_C.get()) {
         return 2147483647;
      }

      long var1 = System.nanoTime() / 1000000L - 330L;
      synchronized (this.f_ac) {
         while (!this.f_ac.isEmpty() && this.f_ac.peekFirst() < var1) {
            this.f_ac.removeFirst();
         }

         return Math.max(0, 9 - this.f_ac.size());
      }
   }

   private boolean d() {
      return this.f_D.get() && System.currentTimeMillis() < this.f_ag && this.f_ah.equals(this.e());
   }

   private String e() {
      ServerData var1 = this.mc.getCurrentServer();
      return var1 == null ? "" : var1.ip;
   }

   private void b(LocalPlayer var1, ClientLevel var2, long var3) {
      Vec3 var5 = var1.position();
      if (this.f_aA != null && (var2 != this.f_aB || var5.distanceToSqr(this.f_aA) > 64.0)) {
         this.f_aC = var3;
      }

      if (var2 != this.f_aB) {
         this.f_ad.clear();
         this.f_ai.clear();
         this.f_ar.clear();
         this.f_X.clear();
         this.f_ao = -1;
      }

      this.f_aA = var5;
      this.f_aB = var2;
      if (var3 - this.f_aC < 1500L) {
         this.f_W = 0L;
      }
   }

   private boolean t() {
      return this.f_z.get() == AutoTrap.I_c.Legit || this.f_H.get() == AutoTrap.I_e.Smooth || this.d();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.f_aD = false;
      this.b();
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null && this.mc.gameMode != null && !var2.isSpectator()) {
         long var4 = com.duelsenjoyer.client.util.InventoryUtil.b();
         long var6 = System.currentTimeMillis();
         if (this.f_T && var4 - this.f_U > 14L) {
            this.f_T = false;
         }

         if ((var4 & 31L) == 0L) {
            this.f_X.values().removeIf(var2x -> var2x < var4);
            if (this.f_as.size() > 256) {
               this.f_as.clear();
            }
         }

         this.b(var2, var3, var6);
         this.a(var3, var4, var6);
         this.a(var2, var4);
         this.d(var2, var3);
         Player var8 = this.f_P;
         this.f_P = this.c(var2, var3);
         if (this.f_P != var8) {
            this.f_aF = -1000L;
            this.f_aJ = 0;
            this.f_aM = 0;
            this.f_aO = null;
            this.f_aQ = false;
            this.f_ay = 0;
            this.u();
            if (this.f_T) {
               com.duelsenjoyer.client.util.RotationUtil.a(this);
               this.f_T = false;
            }
         }

         if (this.f_P == null) {
            this.f_be = List.of();
            this.f_bf = null;
            if (this.f_p.get() && (this.f_R || var4 - this.f_Q > 20L)) {
               this.toggle();
            }
         } else {
            this.f_R = true;
            boolean var9 = this.t();
            com.duelsenjoyer.client.util.parkour.ParkourA.I_d var10 = this.a(var2, this.f_P, var3, var9);
            ArrayList var11 = new ArrayList(var10.b().size() + var10.c().size());

            for (com.duelsenjoyer.client.util.parkour.ParkourA.I_a var13 : var10.b()) {
               var11.add(new BlockPos(var13.b(), var13.c(), var13.d()));
            }

            for (com.duelsenjoyer.client.util.parkour.ParkourA.I_a var22 : var10.c()) {
               var11.add(new BlockPos(var22.b(), var22.c(), var22.d()));
            }

            this.f_be = var11;
            this.f_bf = null;
            if (var10.a()) {
               if (this.f_w.get() && (this.f_au || this.f_x.get() == AutoTrap.I_h.AfterBox) && this.a(var2, var3, var4, var6)) {
                  this.f_S = 0;
               } else {
                  this.f_aJ = 0;
                  this.f_aM = 0;
                  this.f_ay = 0;
                  if (this.f_p.get() && ++this.f_S > Math.max(3, (int)com.duelsenjoyer.client.util.RotationUtil.v() + 2)) {
                     this.toggle();
                  }
               }
            } else {
               this.f_S = 0;
               if (!this.f_T && var6 >= this.f_V && var6 - this.f_W >= this.f_J.get().intValue() && this.c() > 0) {
                  if (this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen) {
                     if (!this.f_q.get() || !var2.isUsingItem()) {
                        if (this.f_o.get() != AutoTrap.I_a.HoldingBlock
                           || this.a(var2.getMainHandItem())
                           || this.f_w.get() && var2.getMainHandItem().is(Items.COBWEB)) {
                           if (this.w().a()) {
                              if (this.f_au) {
                                 this.a(var2);
                                 this.a(var2, var3, var10, var4, var9);
                                 if (var9 && this.c(var2, var3, var4)) {
                                    return;
                                 }
                              } else if (this.f_w.get() && this.f_x.get() == AutoTrap.I_h.First) {
                                 if (this.a(var2, this.f_P, var3, var4, var9)) {
                                    return;
                                 }

                                 boolean var20 = !var9;
                                 var9 |= this.f_aX != null;
                                 var10 = this.a(var2, this.f_P, var3, var9);
                                 if (var20 && var9 && var10.b().isEmpty() && !var10.a() && this.f_aJ >= (this.f_aQ ? 6 : 4)) {
                                    var9 = false;
                                    var10 = this.a(var2, this.f_P, var3, false);
                                 }
                              }

                              boolean var21 = this.f_aE;
                              if (this.f_aO == null || !this.a(var2, var3, var4)) {
                                 boolean var23 = var10.b().isEmpty() && this.a(var2, this.f_P, var3, var10);
                                 boolean var14 = this.f_z.get() == AutoTrap.I_c.Legit;

                                 for (com.duelsenjoyer.client.util.parkour.ParkourA.I_a var16 : var10.b()) {
                                    BlockPos var17 = new BlockPos(var16.b(), var16.c(), var16.d());
                                    if (this.a(var17, var4)) {
                                       var14 = false;
                                    } else if (var9 && this.a(var3, var17, var3.getBlockState(var17))) {
                                       if (this.a(var2, var3, var17, var4)) {
                                          return;
                                       }
                                    } else {
                                       AutoTrap.I_d var18 = this.a(var2, var3, var17, var9);
                                       if (var18 != null) {
                                          this.f_bf = var17;
                                          if (!var9) {
                                             this.f_aD = true;
                                             com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var18.d), 70, this.v());
                                             return;
                                          }

                                          this.a(var18, var4, var21);
                                          return;
                                       }

                                       if (var14 && this.f_E.get() && var16.c() > this.f_P.getBbHeight() + this.f_P.getY() && this.f_aJ < 5) {
                                          break;
                                       }
                                    }
                                 }

                                 if (!var23) {
                                    this.b(var2, var3, var10, var4, var14);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void a(AutoTrap.I_d var1, long var2, boolean var4) {
      this.f_T = true;
      this.f_U = var2;
      if (!var4) {
         this.f_X.put(var1.a.asLong(), var2 + 4L);
      }

      int var5 = this.f_H.get() == AutoTrap.I_e.Snap ? 3 : 12;
      com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var1.d), 70, this.v(), 1.0F, var5, () -> {
         this.f_T = false;
         this.a(var1, var4);
      });
   }

   private boolean a(LocalPlayer var1, Player var2, AABB var3) {
      if (this.f_v.get() && !var1.isPassenger() && !var2.isPassenger()) {
         Vec3 var4 = var1.position();
         Vec3 var5 = var3.getBottomCenter();
         double var6 = this.f_au ? 1.7 : 1.3;
         return Math.hypot(var4.x - var5.x, var4.z - var5.z) < var6 && Math.abs(var4.y - var5.y) < 1.6;
      } else {
         return false;
      }
   }

   private static double a(Player var0, AABB var1, ClientLevel var2) {
      double var3 = Entity.collideBoundingBox(var0, new Vec3(0.0, -3.0, 0.0), var1, var2, List.of()).y;
      return var3 > -2.99 ? var1.minY + var3 : var1.minY;
   }

   private void a(LocalPlayer var1) {
      if (++this.f_ay <= 60) {
         for (KeyMapping var5 : this.a()) {
            var5.setDown(false);
         }

         this.f_aN = true;
         this.mc.options.keyJump.setDown(false);
         this.f_aK = true;
      }
   }

   private void a(LocalPlayer var1, ClientLevel var2, com.duelsenjoyer.client.util.parkour.ParkourA.I_d var3, long var4, boolean var6) {
      if (var6
         && this.f_r.get()
         && this.f_E.get()
         && this.f_aJ < 4
         && var4 >= this.f_aI
         && var1.onGround()
         && !var1.isInWater()
         && this.b(var1, var2)
         && var2.noCollision(var1, var1.getBoundingBox().expandTowards(0.0, 1.2, 0.0))) {
         this.f_aJ++;
         this.f_aI = var4 + 13L;
         this.mc.options.keyJump.setDown(true);
         this.f_aK = true;
      }
   }

   private List<BlockPos> a(LocalPlayer var1, ClientLevel var2) {
      ArrayList<BlockPos> var3 = new ArrayList<>();

      for (int[] var5 : this.f_aw) {
         BlockPos var6 = new BlockPos(var5[0], this.f_av + 1, var5[1]);
         if (b(var2, var6, var2.getBlockState(var6))) {
            var3.add(var6);
         }
      }

      var3.sort(Comparator.comparingDouble(var1x -> -(Math.abs(var1x.getX() + 0.5 - var1.getX()) + Math.abs(var1x.getZ() + 0.5 - var1.getZ()))));
      return var3;
   }

   private boolean b(LocalPlayer var1, ClientLevel var2) {
      List var3 = this.a(var1, var2);
      if (var3.isEmpty()) {
         return false;
      }

      BlockPos var4 = (BlockPos)var3.getFirst();

      for (Direction var8 : Direction.values()) {
         BlockPos var9 = var4.relative(var8);
         if (var8 != Direction.DOWN && a(var2, var9, var2.getBlockState(var9), var1.isShiftKeyDown()) && (var8 == Direction.UP || this.a(var1, var4, var8))) {
            return false;
         }
      }

      return true;
   }

   private boolean a(LocalPlayer var1, BlockPos var2, Direction var3) {
      double var4 = (var3.getAxis() == Axis.X ? var2.getX() : var2.getZ()) + 0.5 + var3.getAxisDirection().getStep() * 0.5;
      double var6 = var3.getAxis() == Axis.X ? var1.getX() : var1.getZ();
      return (var4 - var6) * var3.getAxisDirection().getStep() > 0.05;
   }

   private boolean c(LocalPlayer var1, ClientLevel var2, long var3) {
      if (this.f_r.get() && !var1.onGround() && !(var1.getEyeY() < this.f_av + 1.05) && this.b(var1, var2)) {
         boolean var5 = var1.getDeltaMovement().y < 0.0 && var1.getEyeY() + var1.getDeltaMovement().y * 2.2 < this.f_av + 1.1;
         if (!var5 && !this.f_ax) {
            return false;
         }

         BlockPos var6 = this.a(var1, var2).getFirst();
         AutoTrap.I_d var7 = null;
         double var8 = 1.7976931348623157E308;

         for (Direction var11 : Plane.HORIZONTAL) {
            BlockPos var12 = var6.relative(var11);
            if (this.a(var1, var6, var11)
               && b(var2, var12, var2.getBlockState(var12))
               && !this.a(var12, var3)
               && !this.f_aw.stream().anyMatch(var1x -> var1x[0] == var12.getX() && var1x[1] == var12.getZ())) {
               AutoTrap.I_d var13 = this.a(var1, var2, var12, true);
               if (var13 != null) {
                  float[] var14 = com.duelsenjoyer.client.util.RotationUtil.a(var1.getEyePosition(), var13.d);
                  double var15 = com.duelsenjoyer.client.util.RotationUtil.a(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h, var14[0], var14[1]);
                  if (var15 < var8) {
                     var8 = var15;
                     var7 = var13;
                  }
               }
            }
         }

         if (var7 == null) {
            return false;
         }

         this.f_bf = var7.a;
         this.a(var7, var3, false);
         return true;
      } else {
         return false;
      }
   }

   private boolean a(ClientLevel var1, BlockPos var2, BlockState var3) {
      return !var3.isAir()
         && !var3.is(Blocks.COBWEB)
         && var3.getFluidState().isEmpty()
         && var3.getDestroySpeed(var1, var2) == 0.0F
         && var3.getCollisionShape(var1, var2).isEmpty()
         && !b(var1, var2, var3)
         && this.f_as.getOrDefault(var2.asLong(), 0) < 3;
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, BlockPos var3, long var4) {
      AutoTrap.I_d var6 = this.a(var1, var2, var1.getEyePosition(), var3, this.c(var1));
      if (var6 == null) {
         this.f_as.put(var3.asLong(), 3);
         return false;
      } else {
         this.f_bf = var3;
         this.f_T = true;
         this.f_U = var4;
         com.duelsenjoyer.client.util.RotationUtil.a(
            this,
            com.duelsenjoyer.client.util.RotationUtil.a(var6.d),
            70,
            this.v(),
            1.0F,
            this.f_H.get() == AutoTrap.I_e.Snap ? 3 : 12,
            () -> {
               this.f_T = false;
               LocalPlayer var3x = this.mc.player;
               if (var3x != null
                  && this.mc.level != null
                  && this.mc.gameMode != null
                  && this.isActive()
                  && this.a(this.mc.level, var3, this.mc.level.getBlockState(var3))
                  && this.a(var3x, this.mc.level, var6, this.c(var3x)) != null) {
                  this.b(var3x, var3, var6.c);
               }
            }
         );
         return true;
      }
   }

   private void b(LocalPlayer var1, BlockPos var2, Direction var3) {
      this.f_as.merge(var2.asLong(), 1, Integer::sum);
      this.mc.gameMode.startDestroyBlock(var2, var3);
      com.duelsenjoyer.client.util.EntityUtil.a(var1);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Pre var1) {
      if (this.f_aD) {
         this.f_aD = false;
         LocalPlayer var2 = this.mc.player;
         ClientLevel var3 = this.mc.level;
         if (var2 != null && var3 != null && this.mc.gameMode != null && this.f_P != null && !this.f_P.isRemoved()) {
            if ((this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen) && (!this.f_q.get() || !var2.isUsingItem())) {
               long var4 = com.duelsenjoyer.client.util.InventoryUtil.b();
               int[] var6 = new int[]{Math.min(this.f_B.get(), this.c())};
               boolean var7 = false;

               for (int var8 = 0; var8 < 3 && var6[0] > 0; var8++) {
                  com.duelsenjoyer.client.util.SlotRef var9 = this.w();
                  if (!var9.a()) {
                     break;
                  }

                  com.duelsenjoyer.client.util.parkour.ParkourA.I_d var10 = this.a(var2, this.f_P, var3, false);
                  boolean var11 = this.f_aE;
                  if (var11) {
                     var6[0] = !var7 && this.c() > (this.f_au ? 0 : 3) ? 1 : 0;
                  }

                  int var12 = var6[0];
                  boolean var13 = (this.f_au || c(this.f_P)) && !var11;
                  this.a(var9, var9x -> {
                     for (com.duelsenjoyer.client.util.parkour.ParkourA.I_a var11x : var10.b()) {
                        if (var6[0] <= 0 || !this.a(var2.getItemInHand(var9x))) {
                           return;
                        }

                        BlockPos var12x = new BlockPos(var11x.b(), var11x.c(), var11x.d());
                        if (!this.a(var12x, var4)) {
                           if (this.a(var3, var12x, var3.getBlockState(var12x))) {
                              this.b(var2, var12x, Direction.UP);
                           }

                           AutoTrap.I_d var13x = this.a(var2, var3, var12x, false);
                           if (var13x != null) {
                              this.a(var2, var9x, var12x, new BlockHitResult(var13x.d, var13x.c, var13x.b, false), var13);
                              var6[0]--;
                              if (var11) {
                                 this.f_X.remove(var12x.asLong());
                              }
                           }
                        }
                     }
                  });
                  if (var6[0] == var12) {
                     break;
                  }

                  var7 = true;
               }

               if (var7) {
                  this.f_V = System.currentTimeMillis() + (long)this.f_G.randomDouble();
               }
            }
         }
      }
   }

   private void u() {
      this.f_aU.clear();
      this.f_aV.clear();
      this.f_aX = null;
      this.f_aY = -1L;
      this.f_aZ = -1L;
      this.f_ba = 0L;
      this.f_bb = 0;
      this.f_bc = 0;
      this.f_bd = 0;
   }

   private boolean a(LocalPlayer var1, Player var2, ClientLevel var3, long var4, boolean var6) {
      long var7 = (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 8L;

      for (Entry var10 : this.f_aU.entrySet()) {
         Boolean var11 = this.f_aV.remove(var10.getKey());
         if (var11 != null || var4 - (Long)var10.getValue() > var7) {
            this.f_aU.remove(var10.getKey());
            if (var11 != null) {
               this.f_aW = Math.max(0L, Math.min(6L, var4 - (Long)var10.getValue() - 1L));
            }

            if (var11 == null || !var11) {
               this.f_bc++;
            }
         }
      }

      AABB var29 = var2.getBoundingBox();
      if (this.f_aX != null) {
         if (var29.intersects(new AABB(this.f_aX).inflate(0.8, 1.0, 0.8))) {
            BlockPos var31 = this.f_bb < 16 && this.a(Items.COBWEB).a() ? this.a(var1, var3, a(var2, var3), this.f_aX.getY()) : null;
            return var31 != null && this.a(var1, var3, var31, var4, var6);
         }

         this.u();
      }

      if (var4 < this.f_ba) {
         return false;
      }

      if (this.f_aY < 0L) {
         this.f_aY = var4;
      }

      if (var4 - this.f_aY <= 60L && this.f_bc < 4 && this.f_bb < 16) {
         com.duelsenjoyer.client.util.SlotRef var30 = this.a(Items.COBWEB);
         BlockPos var32 = this.a(var3, var29);
         Vec3 var12 = com.duelsenjoyer.client.util.TargetUtil.a(var2);
         double var13 = Math.hypot(var12.x, var12.z);
         if (var32 != null && var13 > 0.16) {
            var32 = null;
         }

         if (var32 != null) {
            if (this.f_aZ < 0L) {
               this.f_aZ = var4;
            }

            BlockPos var33 = var30.a() ? this.a(var1, var3, a(var2, var3), var32.getY()) : null;
            if (var33 != null && this.a(var1, var3, var33, var4, var6)) {
               return true;
            }

            BlockPos var16 = var32.above();
            if (this.f_aU.containsKey(var16.asLong())) {
               return true;
            }

            if (var30.a() && this.a(var1, var3, var29, var16) && this.a(var1, var3, var16, var4, var6)) {
               return true;
            }

            if (b(var2).getCenter().distanceToSqr(var29.getCenter()) > 0.0144 && var4 - this.f_aZ < 4L) {
               return true;
            }

            this.f_aX = var32;
            return false;
         } else {
            this.f_aZ = -1L;
            double var15 = Math.min(12.0, Math.max(com.duelsenjoyer.client.util.RotationUtil.v(), (float)this.f_aW) + a(var2) + 2.0);
            AABB var17 = c(var2) ? var29 : var29.move(Entity.collideBoundingBox(var2, com.duelsenjoyer.client.util.TargetUtil.b(var2, var15), var29, var3, List.of()));
            double var18 = Entity.collideBoundingBox(var2, new Vec3(0.0, -3.0, 0.0), var17, var3, List.of()).y;
            boolean var20 = var18 < -0.1 && var18 > -2.99;
            AABB var21 = var20 ? var17.move(0.0, var18, 0.0) : var17;
            int var22 = Mth.floor(var21.minY + 0.001);
            int var23 = var20 ? var22 : Math.max(var22, Mth.floor(var21.maxY - 0.001));
            List<int[]> var24 = com.duelsenjoyer.client.util.parkour.ParkourA.a(var21.minX, var21.minZ, var21.maxX, var21.maxZ);
            var24.sort(
               Comparator.comparingDouble(
                  var2x -> -(
                     (Math.min(var21.maxX, var2x[0] + 1.0) - Math.max(var21.minX, var2x[0]))
                           * (Math.min(var21.maxZ, var2x[1] + 1.0) - Math.max(var21.minZ, var2x[1]))
                        + (var2x[0] + 0.5 - var21.getCenter().x) * var12.x * 4.0
                        + (var2x[1] + 0.5 - var21.getCenter().z) * var12.z * 4.0
                  )
               )
            );

            for (int[] var26 : var24) {
               for (int var27 = var22; var27 <= var23; var27++) {
                  BlockPos var28 = new BlockPos(var26[0], var27, var26[1]);
                  if (var3.getBlockState(var28).is(Blocks.COBWEB)) {
                     if (var30.a() && c(var2) && !this.f_aU.containsKey(var28.above().asLong()) && this.a(var1, var3, var29, var28.above())) {
                        this.a(var1, var3, var28.above(), var4, var6);
                     }

                     return true;
                  }
               }
            }

            if (!var30.a()) {
               return false;
            }

            for (int var34 = var22; var34 <= var23; var34++) {
               for (int[] var36 : var24) {
                  BlockPos var37 = new BlockPos(var36[0], var34, var36[1]);
                  if (this.a(var1, var3, var37) && this.a(var1, var3, var37, var4, var6)) {
                     return true;
                  }
               }
            }

            return !this.f_aU.isEmpty();
         }
      } else {
         this.u();
         this.f_ba = var4 + 100L;
         return false;
      }
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, long var3, long var5) {
      long var7 = (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 8L;

      for (Entry var10 : this.f_aU.entrySet()) {
         if (var3 - (Long)var10.getValue() > var7) {
            this.f_aU.remove(var10.getKey());
            this.f_bc = var2.getBlockState(BlockPos.of((Long)var10.getKey())).is(Blocks.COBWEB) ? 0 : this.f_bc + 1;
         }
      }

      if (this.f_bc >= 4) {
         return false;
      }

      if (var5 - this.f_W < this.f_J.get().intValue()) {
         return true;
      }

      if (!this.f_T
         && var5 >= this.f_V
         && this.c() > 0
         && this.f_P != null
         && (this.f_o.get() != AutoTrap.I_a.HoldingBlock || this.a(var1.getMainHandItem()) || var1.getMainHandItem().is(Items.COBWEB))
         && (this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen)
         && (!this.f_q.get() || !var1.isUsingItem())
         && this.a(Items.COBWEB).a()) {
         AABB var18 = this.f_P.getBoundingBox();
         int var19 = Mth.floor(var18.minY + 0.001);
         int var11 = !this.f_au && this.f_y.get() != AutoTrap.I_g.Body ? var19 : var19 + 1;
         List<int[]> var12 = com.duelsenjoyer.client.util.parkour.ParkourA.a(var18.minX, var18.minZ, var18.maxX, var18.maxZ);
         AABB var13 = var18.deflate(0.001);

         for (int var14 = var19; var14 <= var11; var14++) {
            for (int[] var16 : var12) {
               BlockPos var17 = new BlockPos(var16[0], var14, var16[1]);
               if (var13.intersects(new AABB(var17))
                  && !var2.getBlockState(var17).is(Blocks.COBWEB)
                  && !this.f_aU.containsKey(var17.asLong())
                  && !this.a(var17, var3)
                  && (this.f_au ? this.b(var2, var17) : this.a(var1, var2, var17))
                  && this.a(var1, var2, var17, var3, true)) {
                  this.f_X.put(var17.asLong(), var3 + var7);
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private BlockPos a(ClientLevel var1, AABB var2) {
      AABB var3 = var2.deflate(0.001);

      for (BlockPos var5 : BlockPos.betweenClosed(BlockPos.containing(var3.minX, var3.minY, var3.minZ), BlockPos.containing(var3.maxX, var3.maxY, var3.maxZ))) {
         if (var1.getBlockState(var5).is(Blocks.COBWEB) && !this.f_aU.containsKey(var5.asLong())) {
            return this.a(var1, var5.immutable());
         }
      }

      return null;
   }

   private BlockPos a(LocalPlayer var1, ClientLevel var2, AABB var3, int var4) {
      if (var3.minY >= var4 + 1.0) {
         return null;
      }

      for (int[] var6 : com.duelsenjoyer.client.util.parkour.ParkourA.a(var3.minX, var3.minZ, var3.maxX, var3.maxZ)) {
         BlockPos var7 = new BlockPos(var6[0], var4, var6[1]);
         if (!this.f_aU.containsKey(var7.asLong()) && this.a(var1, var2, var7)) {
            return var7;
         }
      }

      return null;
   }

   private BlockPos a(ClientLevel var1, BlockPos var2) {
      BlockPos var3 = var2.below();
      return var1.getBlockState(var3).is(Blocks.COBWEB) && !this.f_aU.containsKey(var3.asLong()) ? var3 : var2;
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, AABB var3, BlockPos var4) {
      return this.f_y.get() == AutoTrap.I_g.Body && this.f_bd < 2 && var3.deflate(0.001).intersects(new AABB(var4)) && this.a(var1, var2, var4);
   }

   private boolean b(ClientLevel var1, BlockPos var2) {
      BlockState var3 = var1.getBlockState(var2);
      return b(var1, var2, var3) && var3.getFluidState().isEmpty() && !var1.isOutsideBuildHeight(var2);
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, BlockPos var3) {
      BlockState var4 = var2.getBlockState(var3);
      return b(var2, var3, var4) && var4.getFluidState().isEmpty() && !var2.isOutsideBuildHeight(var3) && !b(var1).intersects(new AABB(var3));
   }

   private static AABB b(LocalPlayer var0) {
      return var0.onGround() ? var0.getBoundingBox() : var0.getBoundingBox().expandTowards(0.0, -1.3, 0.0);
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, BlockPos var3, long var4, boolean var6) {
      AutoTrap.I_d var7 = this.a(var1, var2, var3, true);
      if (var7 == null && !var6) {
         var7 = this.a(var1, var2, var3, false);
      }

      if (var7 == null) {
         return false;
      }

      AutoTrap.I_d var8 = var7;
      this.f_bf = var3;
      this.f_T = true;
      this.f_U = var4;
      com.duelsenjoyer.client.util.RotationUtil.a(this, com.duelsenjoyer.client.util.RotationUtil.a(var8.d), 70, this.v(), 1.0F, this.f_H.get() == AutoTrap.I_e.Snap ? 3 : 12, () -> {
         this.f_T = false;
         this.a(var8);
      });
      return true;
   }

   private void a(AutoTrap.I_d var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null
         && var3 != null
         && this.mc.gameMode != null
         && this.f_P != null
         && this.isActive()
         && this.c() > 0
         && (!this.f_q.get() || !var2.isUsingItem())
         && (this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen)) {
         com.duelsenjoyer.client.util.SlotRef var4 = this.a(Items.COBWEB);
         if (var4.a()
            && (this.f_au ? this.b(var3, var1.a) : this.a(var2, var3, var1.a))
            && (var1.m_a() || a(var3, var1.b, var3.getBlockState(var1.b), var2.isShiftKeyDown()))) {
            Vec3 var5 = this.a(var2, var3, var1, this.f_z.get() == AutoTrap.I_c.Legit ? this.c(var2) : this.d(var2));
            if (var5 != null) {
               long var6 = com.duelsenjoyer.client.util.InventoryUtil.b();
               this.a(var4, var7 -> {
                  long var8 = var1.a.asLong();
                  this.f_aV.remove(var8);
                  this.f_aU.put(var8, var6);
                  this.f_bb++;
                  if (var3.getBlockState(var1.a.below()).is(Blocks.COBWEB)) {
                     this.f_bd++;
                  }

                  this.f_aF = var6;
                  this.mc.gameMode.useItemOn(var2, var7, new BlockHitResult(var5, var1.c, var1.b, false));
                  com.duelsenjoyer.client.util.EntityUtil.a(var2, var7);
               });
               this.f_V = System.currentTimeMillis() + (long)this.f_G.randomDouble();
            }
         }
      }
   }

   private static AABB a(Player var0, ClientLevel var1) {
      AABB var2 = b(var0);
      Vec3 var3 = com.duelsenjoyer.client.util.TargetUtil.a(var0);
      double var4 = Math.min(1.0, 0.1 / Math.max(1.0E-6, Math.hypot(var3.x, var3.z))) * Math.min(6.0, com.duelsenjoyer.client.util.RotationUtil.v() + 1.0);
      return Math.hypot(var3.x, var3.z) < 0.01
         ? var2
         : var2.move(Entity.collideBoundingBox(var0, new Vec3(var3.x * var4, 0.0, var3.z * var4), var2, var1, List.of()));
   }

   private static double a(Player var0) {
      ClientPacketListener var1 = Minecraft.getInstance().getConnection();
      PlayerInfo var2 = var1 == null ? null : var1.getPlayerInfo(var0.getUUID());
      return var2 == null ? 0.0 : Mth.clamp(var2.getLatency() / 50.0, 0.0, 6.0);
   }

   private static AABB b(Player var0) {
      AABB var1 = var0.getBoundingBox();
      return var0.getInterpolation() != null && var0.getInterpolation().hasActiveInterpolation()
         ? var1.move(com.duelsenjoyer.client.util.EntityUtil.a((Entity)var0).subtract(var0.position()))
         : var1;
   }

   private void a(ClientLevel var1, long var2, long var4) {
      if (!this.f_ad.isEmpty()) {
         long var6 = (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 5L;
         int[] var8 = new int[]{-1};
         this.f_ad.forEach((var2x, var3) -> {
            if (this.f_ai.containsKey(var2x)) {
               var8[0] = Math.max(var8[0], var3.c);
            }
         });
         int[] var9 = new int[]{-1};
         int var10 = this.f_af;
         this.f_ad.entrySet().removeIf(var7 -> {
            AutoTrap.I_b var8x = var7.getValue();
            Boolean var9x = this.f_ai.remove(var7.getKey());
            boolean var10x = var2 > var8x.a && this.f_aq >= var8x.c;
            boolean var11 = var9x == null && !var10x && (this.f_ao >= var8x.c && var2 > this.f_ap || var2 - var8x.a >= var6);
            if (var9x == null && !var10x && !var11) {
               return false;
            }

            if (var11) {
               var9[0] = Math.max(var9[0], var8x.c);
               this.f_X.remove(var7.getKey());
            }

            this.f_ar.remove(var7.getKey());
            if (var8x.b) {
               BlockPos var12 = BlockPos.of(var7.getKey());
               if (!var11 && (var9x != null ? !var9x : !b(var1, var12, var1.getBlockState(var12)))) {
                  this.f_ae++;
               } else {
                  this.f_af++;
                  this.f_X.remove(var7.getKey());
               }
            }

            return true;
         });
         if (var8[0] > this.f_ao || this.f_ad.isEmpty()) {
            this.f_ao = var8[0];
            this.f_ap = var2;
         }

         if (var9[0] >= 0) {
            var1.handleBlockChangedAck(var9[0]);
         }

         if (this.f_au && this.f_af >= 3 && this.f_af > var10 && this.f_D.get()) {
            this.f_ag = var4 + 1800000L;
            this.f_ah = this.e();
         }

         if (this.f_af + this.f_ae >= 6) {
            if (this.f_af > this.f_ae && this.f_D.get()) {
               this.f_ag = var4 + 1800000L;
               this.f_ah = this.e();
            }

            this.f_af = 0;
            this.f_ae = 0;
         }
      }
   }

   private static boolean c(Player var0) {
      return com.duelsenjoyer.client.util.TargetUtil.a(var0).lengthSqr() < 0.0025;
   }

   private boolean a(BlockPos var1, long var2) {
      Long var4 = this.f_X.get(var1.asLong());
      return var4 != null && var4 >= var2;
   }

   private void b(LocalPlayer var1, ClientLevel var2, com.duelsenjoyer.client.util.parkour.ParkourA.I_d var3, long var4, boolean var6) {
      if (this.f_E.get()
         && (var3.b().isEmpty() || var6)
         && this.f_aJ < (this.f_aQ ? 6 : 4)
         && var4 >= this.f_aI
         && var1.onGround()
         && !var1.isPassenger()
         && !var1.isInWater()
         && var2.noCollision(var1, var1.getBoundingBox().expandTowards(0.0, 1.2, 0.0))) {
         ArrayList<com.duelsenjoyer.client.util.parkour.ParkourA.I_a> var7 = new ArrayList<>(var3.c());
         var7.addAll(var3.b());
         if (!var7.stream().noneMatch(var0 -> var0.m_e() == 2)) {
            int var8 = var7.stream().mapToInt(com.duelsenjoyer.client.util.parkour.ParkourA.I_a::c).min().orElse(0);
            if (!this.f_au
               && !this.f_aQ
               && (this.f_aJ >= 2 || var8 - var1.getY() > 2.9)
               && b(var2, var1.blockPosition(), var2.getBlockState(var1.blockPosition()))) {
               this.f_aQ = true;
               this.f_aO = var1.blockPosition();
               this.f_aP = var4 + 14L;
            }

            this.f_aJ++;
            this.f_aI = var4 + 16L;
            this.mc.options.keyJump.setDown(true);
            this.f_aK = true;
         }
      }
   }

   private boolean a(LocalPlayer var1, Player var2, ClientLevel var3, com.duelsenjoyer.client.util.parkour.ParkourA.I_d var4) {
      if (!this.f_au
         && this.f_F.get()
         && this.f_aM < 30
         && var1.onGround()
         && !var1.isPassenger()
         && this.mc.gui.screen() == null
         && (this.f_aX != null || c(var2))) {
         AABB var5 = var1.getBoundingBox();
         ArrayList<AABB> var6 = new ArrayList<>();

         for (com.duelsenjoyer.client.util.parkour.ParkourA.I_a var8 : var4.c()) {
            AABB var9 = new AABB(var8.b(), var8.c(), var8.d(), var8.b() + 1.0, var8.c() + 1.0, var8.d() + 1.0);
            if (var5.intersects(var9)) {
               var6.add(var9);
            }
         }

         boolean var17 = var6.isEmpty()
            && this.f_aX != null
            && var4.b().isEmpty()
            && (var4.c().stream().anyMatch(var0 -> var0.m_e() != 2) || this.f_aJ >= 1 && var2.position().subtract(var1.position()).horizontalDistance() > 2.4);
         if (var6.isEmpty() && !var17) {
            return false;
         }

         for (KeyMapping var11 : this.a()) {
            if (var11.isDown()) {
               return false;
            }
         }

         if (var17) {
            Vec3 var20 = var2.position().subtract(var1.position()).multiply(1.0, 0.0, 1.0).normalize().scale(0.45);
            AABB var23 = var5.move(var20);
            boolean var24 = var3.noCollision(var1, var23)
               && !var3.noCollision(var1, var23.move(0.0, -0.6, 0.0))
               && this.a(var3, var23) == null
               && var4.c().stream().noneMatch(var1x -> var23.intersects(var1x.b(), var1x.c(), var1x.d(), var1x.b() + 1.0, var1x.c() + 1.0, var1x.d() + 1.0));
            if (var24) {
               this.f_aM++;
               this.a(var1, (float)Math.toDegrees(Math.atan2(-var20.x, var20.z)));
            }

            return var24;
         } else {
            Direction var19 = null;
            double var22 = 1.4;

            for (Direction var12 : Plane.HORIZONTAL) {
               double var13 = 0.0;

               for (AABB var16 : var6) {
                  var13 = Math.max(var13, switch (var12) {
                     case EAST -> var16.maxX - var5.minX;
                     case WEST -> var5.maxX - var16.minX;
                     case SOUTH -> var16.maxZ - var5.minZ;
                     default -> var5.maxZ - var16.minZ;
                  });
               }

               var13 += 0.02;
               AABB var27 = var5.move(var12.getStepX() * var13, 0.0, var12.getStepZ() * var13);
               AABB var28 = var5.move(var12.getStepX() * (var13 + 0.35), 0.0, var12.getStepZ() * (var13 + 0.35));
               if (var13 < var22
                  && !var27.intersects(var2.getBoundingBox().inflate(0.1))
                  && var3.noCollision(var1, var5.minmax(var27))
                  && !var3.noCollision(var1, var27.move(0.0, -0.6, 0.0))
                  && !var3.noCollision(var1, var28.move(0.0, -0.6, 0.0))
                  && var3.getFluidState(BlockPos.containing(var27.getCenter().x, var5.minY, var27.getCenter().z)).isEmpty()) {
                  var22 = var13;
                  var19 = var12;
               }
            }

            if (var19 == null) {
               return false;
            }

            this.f_aM++;
            this.a(var1, var19.toYRot());
            return true;
         }
      } else {
         return false;
      }
   }

   private void a(LocalPlayer var1, float var2) {
      double var3 = Math.toRadians(Mth.wrapDegrees(var2 - var1.getYRot()));
      double var5 = Math.cos(var3);
      double var7 = Math.sin(var3);
      this.mc.options.keyUp.setDown(var5 > 0.38);
      this.mc.options.keyDown.setDown(var5 < -0.38);
      this.mc.options.keyRight.setDown(var7 > 0.38);
      this.mc.options.keyLeft.setDown(var7 < -0.38);
      this.f_aN = true;
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_f v() {
      return this.f_H.get() == AutoTrap.I_e.Smooth
         ? com.duelsenjoyer.client.util.RotationUtil.I_f.a(this.f_I.get().floatValue(), 0.0F).b(true)
         : new com.duelsenjoyer.client.util.RotationUtil.I_f(0.0F, 1.0F, 0.0F, true, true, false);
   }

   private Player c(LocalPlayer var1, ClientLevel var2) {
      double var3 = this.f_n.get();
      Vec3 var5 = var1.getEyePosition();
      AutoTrap.I_f var6 = this.f_m.get();
      if (this.f_P != null
         && var6 != AutoTrap.I_f.Crosshair
         && this.a(
            this.f_P,
            var5,
            this.f_aX != null ? Math.max(var3 + 0.5, 5.5) : (com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_aF < 20L ? Math.max(var3 + 0.5, 4.8) : var3 + 0.5)
         )) {
         return this.f_P;
      }

      Player var7 = null;
      double var8 = 1.7976931348623157E308;

      for (Player var11 : var2.players()) {
         if (this.a(var11, var5, var3)) {
            double var12 = switch (var6) {
               case Nearest -> var11.getBoundingBox().distanceToSqr(var5);
               case LowestHealth -> var11.getHealth() + var11.getAbsorptionAmount();
               case Crosshair -> {
                  float[] var14 = com.duelsenjoyer.client.util.RotationUtil.a(var5, var11.getBoundingBox().getCenter());
                  yield com.duelsenjoyer.client.util.RotationUtil.c(var14[0], var14[1]);
               }
            };
            if (var12 < var8) {
               var8 = var12;
               var7 = var11;
            }
         }
      }

      return var7;
   }

   private boolean a(Player var1, Vec3 var2, double var3) {
      return var1 != null
         && CrystalHelper.a(var1, com.duelsenjoyer.client.util.FriendsManager.I_a.BLOCKING, true, false, false, true)
         && var1.getBoundingBox().distanceToSqr(var2) <= var3 * var3;
   }

   private static AABB b(Player var0, ClientLevel var1) {
      AABB var2 = var0.getBoundingBox();
      if (c(var0)) {
         return var2;
      }

      Vec3 var3 = com.duelsenjoyer.client.util.TargetUtil.b(var0, Math.min(8.0, com.duelsenjoyer.client.util.RotationUtil.v() + 2.0));
      return var2.move(Entity.collideBoundingBox(var0, var3, var2, var1, List.of()));
   }

   private void d(LocalPlayer var1, ClientLevel var2) {
      this.f_aH.keySet().removeIf(var1x -> var2.getEntity(var1x) == null);

      for (Player var4 : var2.players()) {
         if (var4 != var1 && !(var4.distanceToSqr(var1) > 100.0)) {
            ArrayDeque var5 = this.f_aH.computeIfAbsent(var4.getId(), var0 -> new ArrayDeque<>());
            var5.addLast(new double[]{var4.getX(), var4.getZ()});
            if (var5.size() > 20) {
               var5.removeFirst();
            }
         } else {
            this.f_aH.remove(var4.getId());
         }
      }
   }

   private double[] d(Player var1) {
      ArrayDeque<double[]> var2 = this.f_aH.get(var1.getId());
      if (var2 != null && var2.size() >= 20) {
         double[] var3 = new double[]{1.0E9, 1.0E9, -1.0E9, -1.0E9};
         double var4 = 0.0;
         double[] var6 = null;

         for (double[] var8 : var2) {
            var3[0] = Math.min(var3[0], var8[0]);
            var3[1] = Math.min(var3[1], var8[1]);
            var3[2] = Math.max(var3[2], var8[0]);
            var3[3] = Math.max(var3[3], var8[1]);
            if (var6 != null) {
               var4 += Math.hypot(var8[0] - var6[0], var8[1] - var6[1]);
            }

            var6 = var8;
         }

         double var13 = var3[2] - var3[0];
         double var9 = var3[3] - var3[1];
         if (!(var4 < 1.2) && !(var13 > 1.4) && !(var9 > 1.4) && !(var4 < 1.6 * Math.hypot(var13, var9))) {
            double var11 = var1.getBbWidth() * 0.5;
            return new double[]{var3[0] - var11, var3[1] - var11, var3[2] + var11, var3[3] + var11};
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private com.duelsenjoyer.client.util.parkour.ParkourA.I_d a(LocalPlayer var1, Player var2, ClientLevel var3, boolean var4) {
      AABB var5 = this.f_w.get() && this.f_aX != null ? a(var2, var3) : null;
      boolean var6 = var5 != null && this.a(var3, var5) != null;
      AABB var7 = var6 ? var5 : b(var2, var3);
      com.duelsenjoyer.client.util.parkour.ParkourA.I_d var8 = this.a(var1, var2, var7) ? this.a(var1, var2, var3, var7, var4) : null;
      this.f_au = var8 != null;
      if (var8 != null) {
         return var8;
      }

      double var9 = var6 ? 0.0 : Entity.collideBoundingBox(var2, new Vec3(0.0, -3.0, 0.0), var7, var3, List.of()).y;
      AABB var11 = var9 > -2.99 ? var7.move(0.0, var9, 0.0) : var7;
      double[] var12 = var6 ? null : this.d(var2);
      if (var12 != null) {
         AABB var13 = var1.getBoundingBox();

         for (int[] var15 : com.duelsenjoyer.client.util.parkour.ParkourA.a(var12[0], var12[1], var12[2], var12[3])) {
            if (var13.maxX > var15[0] && var13.minX < var15[0] + 1.0 && var13.maxZ > var15[1] - 1.0 && var13.minZ < var15[1] + 2.0
               || var13.maxZ > var15[1] && var13.minZ < var15[1] + 1.0 && var13.maxX > var15[0] - 1.0 && var13.minX < var15[0] + 2.0) {
               var12 = null;
               break;
            }
         }
      }

      double[] var24 = var12;
      List<int[]> var25 = var24 == null
         ? com.duelsenjoyer.client.util.parkour.ParkourA.a(var11.minX, var11.minZ, var11.maxX, var11.maxZ)
         : com.duelsenjoyer.client.util.parkour.ParkourA.a(var24[0], var24[1], var24[2], var24[3]);
      var25.removeIf(
         var3x -> var24 != null
            && !var3.getBlockState(BlockPos.containing(var3x[0], var11.minY + 0.01, var3x[1]))
               .getCollisionShape(var3, BlockPos.containing(var3x[0], var11.minY + 0.01, var3x[1]))
               .isEmpty()
            && !var11.intersects(var3x[0], var11.minY, var3x[1], var3x[0] + 1.0, var11.maxY, var3x[1] + 1.0)
      );
      int var26 = Mth.floor(var11.minY + 0.001);
      int var16 = Math.max(var26, Mth.floor(var11.maxY - 0.001));
      Vec3 var17 = com.duelsenjoyer.client.util.TargetUtil.a(var2);
      Vec3 var18 = var1.getEyePosition();
      com.duelsenjoyer.client.util.parkour.ParkourA.I_c var19 = new com.duelsenjoyer.client.util.parkour.ParkourA.I_c(
         this.f_r.get(),
         this.f_s.get(),
         this.f_t.get(),
         this.f_u.get() ? (!var6 ? 2.0 : (this.f_z.get() == AutoTrap.I_c.Legit ? 0.0 : 8.0)) : 0.0,
         var4,
         this.f_z.get() == AutoTrap.I_c.Legit,
         this.f_w.get() ? 16 : 6,
         var18.x,
         var18.z,
         false
      );
      double var20 = this.c(var1);
      com.duelsenjoyer.client.util.parkour.ParkourA.I_d var22 = com.duelsenjoyer.client.util.parkour.ParkourA.a(
         var25, var26, var16, var11.getCenter().x, var11.getCenter().z, var17.x, var17.z, var19, this.a(var1, var2, var3, var7, var20, var4)
      );
      if (!var4 && !var22.c().isEmpty()) {
         com.duelsenjoyer.client.util.parkour.ParkourA.I_d var23 = com.duelsenjoyer.client.util.parkour.ParkourA.a(
            var25, var26, var16, var11.getCenter().x, var11.getCenter().z, var17.x, var17.z, var19, this.a(var1, var2, var3, var7, this.d(var1), false)
         );
         if (var23.c().size() < var22.c().size()) {
            var22 = var23;
         }
      }

      this.f_aE = false;
      if ((!var4 || !this.f_w.get()) && var22.b().isEmpty() && !var22.c().isEmpty() && var22.c().stream().allMatch(var0 -> var0.m_e() == 2)) {
         com.duelsenjoyer.client.util.parkour.ParkourA.I_d var27 = com.duelsenjoyer.client.util.parkour.ParkourA.a(
            var25,
            var26,
            var16,
            var11.getCenter().x,
            var11.getCenter().z,
            var17.x,
            var17.z,
            var19,
            this.a(var1, var2, var3, null, var4 ? var20 : this.d(var1), var4)
         );
         if (!var27.b().isEmpty()) {
            this.f_aE = true;
            return var27;
         }
      }

      return var22;
   }

   private com.duelsenjoyer.client.util.parkour.ParkourA.I_d a(LocalPlayer var1, Player var2, ClientLevel var3, AABB var4, boolean var5) {
      AABB var6 = var1.getBoundingBox();
      double var7 = a(var2, var4, var3);
      double var9 = a(var1, var6, var3);
      List var11 = com.duelsenjoyer.client.util.parkour.ParkourA.a(
         Math.min(var6.minX, var4.minX), Math.min(var6.minZ, var4.minZ), Math.max(var6.maxX, var4.maxX), Math.max(var6.maxZ, var4.maxZ)
      );
      if (!(Math.abs(var7 - var9) > 1.01)
         && var11.size() <= 4
         && ((int[])var11.getLast())[0] - ((int[])var11.getFirst())[0] <= 1
         && ((int[])var11.getLast())[1] - ((int[])var11.getFirst())[1] <= 1) {
         int var12 = Mth.floor(Math.min(var7, var9) + 0.001);
         int var13 = Math.max(var12, Mth.floor(Math.max(var7 + var4.getYsize(), var9 + var6.getYsize()) - 0.001));
         this.f_aw = var11;
         this.f_av = var13;
         Vec3 var14 = com.duelsenjoyer.client.util.TargetUtil.a(var2);
         if (Math.hypot(var14.x, var14.z) < 0.03) {
            Vec3 var15 = Vec3.directionFromRotation(0.0F, var2.getYHeadRot());
            var14 = new Vec3(var15.x * 0.1, 0.0, var15.z * 0.1);
         }

         Vec3 var25 = var1.getEyePosition();
         com.duelsenjoyer.client.util.parkour.ParkourA.I_c var16 = new com.duelsenjoyer.client.util.parkour.ParkourA.I_c(
            this.f_r.get(), false, this.f_t.get(), 3.0, var5, false, 6, var25.x, var25.z, var5
         );
         double var17 = this.c(var1);
         double var19 = var4.getCenter().x;
         double var21 = var4.getCenter().z;
         com.duelsenjoyer.client.util.parkour.ParkourA.I_d var23 = com.duelsenjoyer.client.util.parkour.ParkourA.a(
            var11, var12, var13, var19, var21, var14.x, var14.z, var16, this.a(var1, var2, var3, var4, var17, var5)
         );
         this.f_aE = false;
         this.f_ax = var23.b().isEmpty() && var23.c().stream().allMatch(var0 -> var0.m_e() == 2);
         if (this.f_ax && !var23.c().isEmpty()) {
            com.duelsenjoyer.client.util.parkour.ParkourA.I_d var24 = com.duelsenjoyer.client.util.parkour.ParkourA.a(
               var11, var12, var13, var19, var21, var14.x, var14.z, var16, this.a(var1, var2, var3, null, var17, var5)
            );
            if (!var24.b().isEmpty()) {
               this.f_aE = true;
               return var24;
            }
         }

         return var23;
      } else {
         return null;
      }
   }

   private double c(LocalPlayer var1) {
      return Math.min(this.f_A.get(), var1.blockInteractionRange());
   }

   private double d(LocalPlayer var1) {
      return var1.blockInteractionRange() + 0.9;
   }

   private com.duelsenjoyer.client.util.parkour.ParkourA.I_e a(
      final LocalPlayer var1, final Player var2, final ClientLevel var3, AABB var4, final double var5, final boolean var7
   ) {
      final MutableBlockPos var8 = new MutableBlockPos();
      final Vec3 var9 = var1.getEyePosition();
      final boolean var10 = var1.isShiftKeyDown();
      final AABB var11 = this.f_F.get() ? b(var1) : var1.getBoundingBox();
      final AABB var12 = var4 == null ? null : var4.deflate(0.001);
      return new com.duelsenjoyer.client.util.parkour.ParkourA.I_e() {
         private final Map<Long, Boolean> f_l = new HashMap<>();

         @Override
         public boolean a(int var1x, int var2x, int var3x) {
            BlockState var4x = var3.getBlockState(var8.set(var1x, var2x, var3x));
            return (AutoTrap.b(var3, var8, var4x) || AutoTrap.this.a(var3, var8, var4x)) && !var3.isOutsideBuildHeight(var8);
         }

         @Override
         public boolean b(int var1x, int var2x, int var3x) {
            BlockState var4x = var3.getBlockState(var8.set(var1x, var2x, var3x));
            return !AutoTrap.b(var3, var8, var4x) && !AutoTrap.this.a(var3, var8, var4x) && var4x.getCollisionShape(var3, var8).isEmpty();
         }

         @Override
         public boolean c(int var1x, int var2x, int var3x) {
            var8.set(var1x, var2x, var3x);
            BlockState var4x = var3.getBlockState(var8);
            return AutoTrap.a(var3, var8, var4x, var10) && !AutoTrap.this.a(var3, var8, var4x);
         }

         @Override
         public boolean d(int var1x, int var2x, int var3x) {
            return !AutoTrap.d(var3, var8.set(var1x, var2x, var3x))
               ? false
               : this.f_l
                  .computeIfAbsent(
                     com.duelsenjoyer.client.util.parkour.ParkourA.a(var1x, var2x, var3x),
                     var9xx -> AutoTrap.this.a(var1, var3, var9, new BlockPos(var1x, var2x, var3x), var5) != null
                  );
         }

         @Override
         public boolean e(int var1x, int var2x, int var3x) {
            AABB var4x = new AABB(var1x, var2x, var3x, var1x + 1.0, var2x + 1.0, var3x + 1.0);
            return var11.intersects(var4x)
               || var12 != null && var12.intersects(var4x)
               || !var3.getEntities(var1, var4x, var1xxx -> var1xxx != var2 && var1xxx.blocksBuilding && var1xxx.isAlive() && !var1xxx.isSpectator()).isEmpty();
         }

         @Override
         public boolean a(int var1x, int var2x, int var3x, int var4x, int var5x, int var6) {
            return new AABB(var1x, var2x, var3x, var1x + 1.0, var2x + 1.0, var3x + 1.0).distanceToSqr(var9) > var5 * var5
               ? false
               : !var7
                  || (var9.x - (var1x + var4x + 1) * 0.5) * (var4x - var1x)
                        + (var9.y - (var2x + var5x + 1) * 0.5) * (var5x - var2x)
                        + (var9.z - (var3x + var6 + 1) * 0.5) * (var6 - var3x)
                     > 0.03;
         }
      };
   }

   private AutoTrap.I_d a(LocalPlayer var1, ClientLevel var2, BlockPos var3, boolean var4) {
      Vec3 var5 = var1.getEyePosition();
      double var6 = this.c(var1);
      double var8 = var4 ? var6 : this.d(var1);
      boolean var10 = this.f_z.get() == AutoTrap.I_c.Legit;
      boolean var11 = var1.isShiftKeyDown();
      AutoTrap.I_d var12 = null;
      double var13 = 1.7976931348623157E308;
      if (d(var2, var3)) {
         AutoTrap.I_d var15 = this.a(var1, var2, var5, var3, var8);
         if (var15 != null && var4) {
            return var15;
         }

         if (var15 != null) {
            var12 = var15;
            var13 = 50.0;
         }
      }

      for (Direction var18 : Direction.values()) {
         BlockPos var19 = var3.relative(var18);
         Direction var20 = var18.getOpposite();
         double var21 = Math.sqrt(new AABB(var19).distanceToSqr(var5));
         if (!(var21 > var8) && a(var2, var19, var2.getBlockState(var19), var11) && !this.a(var2, var19, var2.getBlockState(var19))) {
            AABB var23 = c(var2, var19);
            Vec3 var24 = var23.getCenter()
               .add(var20.getStepX() * var23.getXsize() * 0.5, var20.getStepY() * var23.getYsize() * 0.5, var20.getStepZ() * var23.getZsize() * 0.5);
            boolean var25 = a(var5, var24, var20);
            if (!var4 || var25) {
               Vec3 var26 = var10 ? this.a(var1, var2, var5, var19, var23, var20, var24, var6) : a(var5, var23, var20, var24);
               if (var26 != null) {
                  double var27;
                  if (var4) {
                     float[] var29 = com.duelsenjoyer.client.util.RotationUtil.a(var5, var26);
                     var27 = com.duelsenjoyer.client.util.RotationUtil.a(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h, var29[0], var29[1]);
                  } else {
                     var27 = var21 + (var21 > var6 ? 100.0 : 0.0) + (var25 ? 0.0 : 10.0);
                  }

                  if (var27 < var13) {
                     var13 = var27;
                     var12 = new AutoTrap.I_d(var3, var19, var20, var26);
                  }
               }
            }
         }
      }

      return var12;
   }

   private AutoTrap.I_d a(LocalPlayer var1, ClientLevel var2, Vec3 var3, BlockPos var4, double var5) {
      AABB var7 = c(var2, var4);

      for (double var11 : f_bh) {
         for (double var16 : f_bg) {
            for (double var21 : f_bg) {
               Vec3 var23 = new Vec3(Mth.lerp(var21, var7.minX, var7.maxX), Mth.lerp(var11, var7.minY, var7.maxY), Mth.lerp(var16, var7.minZ, var7.maxZ));
               if (!(var23.distanceToSqr(var3) > var5 * var5)) {
                  BlockHitResult var24 = this.a(var1, var2, var3, var23.add(var23.subtract(var3).normalize().scale(0.05)));
                  if (var24.getType() == Type.BLOCK && var24.getBlockPos().equals(var4) && !var24.isInside()) {
                     return new AutoTrap.I_d(var4, var4, var24.getDirection(), var24.getLocation());
                  }
               }
            }
         }
      }

      return null;
   }

   private static AABB c(ClientLevel var0, BlockPos var1) {
      VoxelShape var2 = var0.getBlockState(var1).getShape(var0, var1);
      return var2.isEmpty() ? new AABB(var1) : var2.bounds().move(var1);
   }

   private static Vec3 a(Vec3 var0, AABB var1, Direction var2, Vec3 var3) {
      return switch (var2.getAxis()) {
         case X -> new Vec3(var3.x, a(var0.y, var1.minY, var1.maxY), a(var0.z, var1.minZ, var1.maxZ));
         case Y -> new Vec3(a(var0.x, var1.minX, var1.maxX), var3.y, a(var0.z, var1.minZ, var1.maxZ));
         case Z -> new Vec3(a(var0.x, var1.minX, var1.maxX), a(var0.y, var1.minY, var1.maxY), var3.z);
         default -> throw new MatchException(null, null);
      };
   }

   private static double a(double var0, double var2, double var4) {
      double var6 = (var4 - var2) * 0.1;
      return Mth.clamp(var0, var2 + var6, var4 - var6);
   }

   private Vec3 a(LocalPlayer var1, ClientLevel var2, Vec3 var3, BlockPos var4, AABB var5, Direction var6, Vec3 var7, double var8) {
      for (double var13 : f_bg) {
         for (double var18 : f_bg) {
            Vec3 var20 = switch (var6.getAxis()) {
               case X -> new Vec3(var7.x, Mth.lerp(var13, var5.minY, var5.maxY), Mth.lerp(var18, var5.minZ, var5.maxZ));
               case Y -> new Vec3(Mth.lerp(var13, var5.minX, var5.maxX), var7.y, Mth.lerp(var18, var5.minZ, var5.maxZ));
               case Z -> new Vec3(Mth.lerp(var13, var5.minX, var5.maxX), Mth.lerp(var18, var5.minY, var5.maxY), var7.z);
               default -> throw new MatchException(null, null);
            };
            if (var20.distanceToSqr(var3) <= var8 * var8 && this.a(var1, var2, var3, var20, var4, var6)) {
               return var20;
            }
         }
      }

      return null;
   }

   private static boolean a(Vec3 var0, Vec3 var1, Direction var2) {
      return var0.subtract(var1).dot(new Vec3(var2.getStepX(), var2.getStepY(), var2.getStepZ())) > 0.03;
   }

   private BlockHitResult a(LocalPlayer var1, ClientLevel var2, Vec3 var3, Vec3 var4) {
      final boolean var5 = this.f_w.get();
      return var2.clip(new ClipContext(var3, var4, Block.OUTLINE, Fluid.NONE, var1) {
         public VoxelShape getBlockShape(BlockState var1, BlockGetter var2x, BlockPos var3x) {
            return var5 && var1.is(Blocks.COBWEB) ? Shapes.empty() : super.getBlockShape(var1, var2x, var3x);
         }
      });
   }

   private boolean a(LocalPlayer var1, ClientLevel var2, Vec3 var3, Vec3 var4, BlockPos var5, Direction var6) {
      Vec3 var7 = var4.add(var4.subtract(var3).normalize().scale(0.05));
      BlockHitResult var8 = this.a(var1, var2, var3, var7);
      return var8.getType() == Type.BLOCK && var8.getBlockPos().equals(var5) && var8.getDirection() == var6;
   }

   private void a(AutoTrap.I_d var1, boolean var2) {
      LocalPlayer var3 = this.mc.player;
      ClientLevel var4 = this.mc.level;
      Player var5 = this.f_P;
      if (var3 != null && var4 != null && this.mc.gameMode != null && var5 != null && this.isActive() && this.c() > 0) {
         com.duelsenjoyer.client.util.SlotRef var6 = this.w();
         double var7 = this.c(var3);
         com.duelsenjoyer.client.util.parkour.ParkourA.I_e var9 = this.a(var3, var5, var4, var2 ? null : b(var5, var4), var7, true);
         BlockPos var10 = var1.a;
         BlockPos var11 = var1.b;
         if (var6.a()
            && var9.a(var10.getX(), var10.getY(), var10.getZ())
            && !var9.e(var10.getX(), var10.getY(), var10.getZ())
            && (
               var1.m_a()
                  ? var9.d(var10.getX(), var10.getY(), var10.getZ())
                  : var9.c(var11.getX(), var11.getY(), var11.getZ())
                     && var9.a(var11.getX(), var11.getY(), var11.getZ(), var10.getX(), var10.getY(), var10.getZ())
            )) {
            Vec3 var12 = this.a(var3, var4, var1, var7);
            if (var12 != null) {
               BlockHitResult var13 = new BlockHitResult(var12, var1.c, var11, false);
               this.a(var6, var4x -> this.a(var3, var4x, var10, var13, false));
               if (var2) {
                  this.f_X.remove(var10.asLong());
               }

               this.f_V = System.currentTimeMillis() + (long)this.f_G.randomDouble();
            }
         }
      }
   }

   private Vec3 a(LocalPlayer var1, ClientLevel var2, AutoTrap.I_d var3, double var4) {
      Vec3 var6 = var1.getEyePosition();
      Vec3 var7 = var6.add(com.duelsenjoyer.client.util.RotationUtil.d(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h).scale(var4 + 1.0));
      if (this.f_z.get() != AutoTrap.I_c.Legit) {
         return new AABB(var3.b).clip(var6, var7).isEmpty() ? null : var3.d;
      }

      BlockHitResult var8 = this.a(var1, var2, var6, var7);
      return var8.getType() != Type.BLOCK || !var8.getBlockPos().equals(var3.b) || !var3.m_a() && var8.getDirection() != var3.c ? null : var8.getLocation();
   }

   private void a(LocalPlayer var1, InteractionHand var2, BlockPos var3, BlockHitResult var4, boolean var5) {
      long var6 = com.duelsenjoyer.client.util.InventoryUtil.b();
      this.f_X.put(var3.asLong(), var6 + (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 1L);
      this.f_ai.remove(var3.asLong());
      this.f_ar.add(var3.asLong());
      this.f_aF = var6;
      this.mc.gameMode.useItemOn(var1, var2, var4);
      this.f_ad.put(var3.asLong(), new AutoTrap.I_b(var6, var5, this.f_an));
      com.duelsenjoyer.client.util.EntityUtil.a(var1, var2);
   }

   private void a(LocalPlayer var1, long var2) {
      if (this.f_aj >= 0) {
         if (var2 - this.f_am > 40L) {
            this.f_aj = -1;
         } else {
            ItemStack var4 = var1.getInventory().getItem(this.f_aj);
            if (this.f_aj != var1.getInventory().getSelectedSlot()
               && !this.f_al.isEmpty()
               && this.f_ak.getCount() > 1
               && !ItemStack.isSameItem(this.f_ak, var4)
               && ItemStack.isSameItemSameComponents(this.f_al, var4)
               && var1.containerMenu == var1.inventoryMenu
               && var1.containerMenu.getCarried().isEmpty()) {
               var1.getInventory().setItem(this.f_aj, this.f_ak.copy());
            }
         }
      }
   }

   private void a(com.duelsenjoyer.client.util.SlotRef var1, Consumer<InteractionHand> var2) {
      LocalPlayer var3 = this.mc.player;
      if (var3 != null && var1.h() >= 0 && var1.h() <= 8) {
         this.f_aj = var1.h();
         this.f_ak = var3.getInventory().getItem(var1.h()).copy();
         this.f_al = var3.getMainHandItem().copy();
         this.f_am = com.duelsenjoyer.client.util.InventoryUtil.b();
      }

      if (!this.f_M.get() && var1.h() >= 0 && var1.h() <= 8) {
         com.duelsenjoyer.client.util.InventoryUtil.a(var1.h());
         var2.accept(InteractionHand.MAIN_HAND);
      } else {
         com.duelsenjoyer.client.util.InventoryUtil.a(var1.h(), var2);
      }
   }

   private static boolean b(ClientLevel var0, BlockPos var1, BlockState var2) {
      if (!var2.canBeReplaced()) {
         return false;
      } else {
         LocalPlayer var3 = Minecraft.getInstance().player;
         if (!var2.isAir() && !var2.is(Blocks.WATER) && !var2.is(Blocks.LAVA) && var3 != null) {
            BlockPos var4 = var1.immutable();
            return new BlockPlaceContext(
                  var3, InteractionHand.MAIN_HAND, new ItemStack(Items.OBSIDIAN), new BlockHitResult(Vec3.atCenterOf(var4), Direction.UP, var4, false)
               )
               .replacingClickedOnBlock();
         } else {
            return true;
         }
      }
   }

   private static boolean d(ClientLevel var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      return !var2.isAir() && var2.canBeReplaced() && !var2.getShape(var0, var1).isEmpty() && b(var0, var1, var2);
   }

   private static boolean a(ClientLevel var0, BlockPos var1, BlockState var2, boolean var3) {
      return !var2.isAir() && !b(var0, var1, var2) && !var2.getShape(var0, var1).isEmpty() ? var3 || !a(var2) : false;
   }

   private static boolean a(BlockState var0) {
      return com.duelsenjoyer.client.util.BlockUseUtil.a(var0);
   }

   private boolean a(ItemStack var1) {
      return var1.is(Items.OBSIDIAN) || this.f_K.get() && var1.is(Items.CRYING_OBSIDIAN) || this.f_L.get() && var1.is(Items.ENDER_CHEST);
   }

   private com.duelsenjoyer.client.util.SlotRef w() {
      com.duelsenjoyer.client.util.SlotRef var1 = this.a(Items.OBSIDIAN);
      if (!var1.a() && this.f_K.get()) {
         var1 = this.a(Items.CRYING_OBSIDIAN);
      }

      if (!var1.a() && this.f_L.get()) {
         var1 = this.a(Items.ENDER_CHEST);
      }

      return var1;
   }

   private com.duelsenjoyer.client.util.SlotRef a(Item var1) {
      LocalPlayer var2 = this.mc.player;
      Predicate<ItemStack> var3 = var1x -> var1x.is(var1);
      if (var2 != null && var3.test(var2.getMainHandItem())) {
         return new com.duelsenjoyer.client.util.SlotRef(var2.getInventory().getSelectedSlot(), var2.getMainHandItem().getCount());
      }

      if (var2 != null && var3.test(var2.getOffhandItem())) {
         return new com.duelsenjoyer.client.util.SlotRef(40, var2.getOffhandItem().getCount());
      }

      com.duelsenjoyer.client.util.SlotRef var4 = com.duelsenjoyer.client.util.InventoryUtil.a(var3);
      if (!var4.a() && this.f_N.get() && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         var4 = com.duelsenjoyer.client.util.InventoryUtil.a(var3, 9, 35);
      }

      return var4;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_O.get()) {
         List<BlockPos> var2 = this.f_be;
         if (!var2.isEmpty()) {
            BlockPos var3 = this.f_bf;
            int var4 = com.duelsenjoyer.client.theme.ThemeManager.k() & 16777215;
            int var5 = com.duelsenjoyer.client.theme.ThemeManager.l() & 16777215;

            for (BlockPos var7 : var2) {
               boolean var8 = var7.equals(var3);
               int var9 = var8 ? var5 : var4;
               AABB var10 = new AABB(var7).deflate(0.02);
               com.duelsenjoyer.client.util.Render3DUtil.a(var10, var9 | (var8 ? 64 : 28) << 24, var9 | (var8 ? 208 : 112) << 24, var8 ? 2.0F : 1.2F, false);
            }
         }
      }
   }

   public enum I_a {
      Always,
      HoldingBlock;
   }

   private record I_b(long a, boolean b, int c) {
   }

   public enum I_c {
      Flick,
      Legit;
   }

   private record I_d(BlockPos a, BlockPos b, Direction c, Vec3 d) {
      boolean m_a() {
         return this.a.equals(this.b);
      }

      public BlockPos b() {
         return this.a;
      }

      public BlockPos m_c() {
         return this.b;
      }

      public Direction m_d() {
         return this.c;
      }

      public Vec3 e() {
         return this.d;
      }
   }

   public enum I_e {
      Snap,
      Smooth;
   }

   public enum I_f {
      Nearest,
      LowestHealth,
      Crosshair;
   }

   public enum I_g {
      Feet,
      Body;
   }

   public enum I_h {
      First,
      AfterBox;
   }
}
