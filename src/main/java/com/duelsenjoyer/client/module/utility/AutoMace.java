package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.module.combat.OffhandUse;
import com.duelsenjoyer.client.module.combat.WallHits;
import com.duelsenjoyer.client.module.combat.WebHit;
import com.duelsenjoyer.client.util.RotationUtil;
import com.duelsenjoyer.client.util.WeaponUtil;
import com.duelsenjoyer.client.util.TimerUtil;
import com.duelsenjoyer.client.util.CombatTimingUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.duelsenjoyer.client.mixin.ClientPlayerInteractionManagerAccessor;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class AutoMace extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 1.5;
   private static final double f_n = 0.02;
   private static final int f_o = 95;
   private static final double f_p = 1.5;
   private static final double f_q = 2.9;
   private static final double f_r = 3.0;
   private static final double f_s = 4.0;
   private static final RotationUtil.I_f f_t = RotationUtil.I_f.f_a.b(true);
   private static AutoMace f_u;
   private final com.duelsenjoyer.client.setting.SettingGroup f_v;
   private final com.duelsenjoyer.client.setting.SettingGroup f_w;
   private final com.duelsenjoyer.client.setting.SettingGroup f_x;
   private final com.duelsenjoyer.client.setting.SettingGroup f_y;
   private final com.duelsenjoyer.client.setting.SettingGroup f_z;
   private final com.duelsenjoyer.client.setting.SettingGroup f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_J;
   private final com.duelsenjoyer.client.setting.Setting<AutoMace.I_b> f_K;
   private final com.duelsenjoyer.client.setting.Setting<AutoMace.I_g> f_L;
   private final com.duelsenjoyer.client.setting.Setting<AutoMace.I_c> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_P;
   private final com.duelsenjoyer.client.setting.RangeSetting f_Q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_R;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_S;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_T;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_U;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_V;
   private final com.duelsenjoyer.client.setting.SettingGroup f_W;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_X;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_Y;
   private final com.duelsenjoyer.client.setting.Setting<AutoMace.I_d> f_Z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aa;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ab;
   private final com.duelsenjoyer.client.setting.Setting<Keybind> f_ac;
   private final com.duelsenjoyer.client.setting.Setting<AutoMace.I_i> f_ad;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ae;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_af;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_ag;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ah;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ai;
   private final com.duelsenjoyer.client.setting.RangeSetting f_aj;
   private double f_ak;
   private long f_al;
   private ClientLevel f_am;
   private int f_an = -1;
   private boolean f_ao;
   private long f_ap;
   private int f_aq = -1;
   private long f_ar = -1000L;
   private int f_as = -1;
   private int f_at = -1;
   private boolean f_au;
   private double f_av;
   private double f_aw = -1.0;
   private long f_ax = -1000L;
   private long f_ay = -1000L;
   private boolean f_az;
   private int f_aA;
   private LivingEntity f_aB;
   private volatile boolean f_aC;
   private volatile boolean f_aD;
   private double f_aE = 4.0;
   private volatile long f_aF = -1L;
   private volatile long f_aG;
   private volatile double f_aH = 20.0;
   private final Map<Integer, AutoMace.I_h> f_aI = new HashMap<>();
   private final Map<Integer, Long> f_aJ = new HashMap<>();
   private LivingEntity f_aK;
   private final Map<Integer, Long> f_aL = new HashMap<>();
   private double f_aM = 0.5;
   private double f_aN = -1.0;
   private long f_aO = -1000L;
   private int f_aP = -1;
   private boolean f_aQ;
   private volatile Vec3 f_aR;
   private int f_aS = -1;
   private long f_aT = -1000L;
   private int f_aU = -1;
   private int f_aV = -1;
   private long f_aW;
   private long f_aX;
   private boolean f_aY;
   private static final int f_aZ = 10;
   private volatile int f_ba = -1;
   private volatile long f_bb;
   private static final long f_bc = 500000000L;
   private int f_bd;
   private final Map<Integer, Long> f_be = new HashMap<>();
   private final long[] f_bf = new long[30];
   private int f_bg;
   private static final int f_bh = 20;
   private static final int f_bi = 30;
   private static final long f_bj = 100L;
   private static final int f_bk = 5;

   public AutoMace() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-mace",
         "Auto Mace",
         "Lands mace smashes for you: hit timing from the real server rules, ping compensation, stun slam, wall and trident modes."
      );
      Arrays.fill(this.f_bf, -1000L);
      f_u = this;
      this.f_v = this.settings.getDefaultGroup();
      this.f_w = this.settings.createGroup("Silent Aim");
      this.f_x = this.settings.createGroup("Stun Slam");
      this.f_W = this.settings.createGroup("Shield Drain");
      this.f_y = this.settings.createGroup("Wall Hit");
      this.f_z = this.settings.createGroup("Trident Mace");
      this.f_A = this.settings.createGroup("Ping Compensation");
      this.f_B = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("auto-attack")
               .description("Hits the best target automatically as soon as a smash is guaranteed to count.")
               .defaultValue(true)
               .build()
         );
      this.f_C = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
               .name("range")
               .description(
                  "Max distance from your eyes to the target's hitbox. Hits are only sent inside it (with a safety margin for movement). Above 3.0 (up to 4.0) needs Extended Reach turned on, otherwise 3.0 is used."
               )
               .defaultValue(Double.valueOf(2.9))
               .range(1.0, 4.0)
               .sliderRange(2.0, 4.0)
               .decimalPlaces(2)
               .build()
         );
      this.f_D = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("extended-reach")
               .title("Extended Reach")
               .description(
                  "Auto Mace hits from further away, up to the distance below, without needing the Extended Reach module. Replaces Range for normal targets (riptiding players keep their own reach)."
               )
               .defaultValue(false)
               .build()
         );
      this.f_E = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
               .name("extended-range")
               .title("Extended Range")
               .description(
                  "Max distance from your eyes to the target's hitbox while Extended Reach is on. Up to 5.9 without an anticheat. With an anticheat like Grim: hold the spear and stay at 4.6 or less (the mace only comes out for the hit); with any other item in your hand only 3.0 works there."
               )
               .defaultValue(Double.valueOf(4.5))
               .range(3.0, 5.9)
               .sliderRange(3.0, 5.9)
               .decimalPlaces(2)
               .visible(() -> this.f_D.get())
               .build()
         );
      this.f_F = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("double-tap")
               .title("Double Tap")
               .description(
                  "Hold right click with the spear: the spear hits first, the mace from your hotbar right after it. Needs the module Spear Double Tap turned on."
               )
               .defaultValue(true)
               .build()
         );
      this.f_G = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
               .name("min-fall")
               .description("Fall distance to wait for (more fall = more damage). 1.5 = earliest smash. If you would land first, it hits anyway.")
               .defaultValue(Double.valueOf(1.5))
               .range(1.5, 50.0)
               .sliderRange(1.5, 20.0)
               .decimalPlaces(1)
               .build()
         );
      this.f_H = this.f_v.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-players").description("Only target players (no mobs).").defaultValue(true).build());
      this.f_I = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("wait-for-iframes")
               .description("If the target was just hit, wait until its damage immunity is over (unless this is your last chance), so the smash deals full damage.")
               .defaultValue(true)
               .build()
         );
      this.f_J = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .name("max-retries")
               .description("If the server did not confirm a hit within your round trip, it is tried again, at most this often per fall.")
               .defaultValue(Integer.valueOf(20))
               .range(1, 60)
               .sliderRange(1, 40)
               .build()
         );
      this.f_K = this.f_v
         .add(
            ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("hit-timing"))
                     .description(
                        "Max Damage = hits on the last tick before you land (or before the target leaves your reach): the most fall distance, and the server stops your fall right at the ground instead of in mid-air (no hover / rubberband). Earliest = hits as soon as a smash counts."
                     ))
                  .defaultValue(AutoMace.I_b.MaxDamage))
               .build()
         );
      this.f_L = this.f_v
         .add(
            ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("switch-mode"))
                     .description(
                        "Silent = mace only for the hit, back next tick. Normal = keep the mace in hand. Inventory = also take it from your inventory (put back next tick)."
                     ))
                  .defaultValue(AutoMace.I_g.Silent))
               .build()
         );
      this.f_M = this.f_v
         .add(
            ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mace-choice"))
                     .description("With several maces: Auto = calculates the real damage (fall, armour, toughness, Density, Breach) and takes the strongest."))
                  .defaultValue(AutoMace.I_c.Auto))
               .build()
         );
      this.f_N = this.f_v.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("swing").description("Swing your hand on hits.").defaultValue(true).build());
      this.f_O = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("check-hit")
               .title("Check Hit")
               .description(
                  "Only hits when there is nothing but air between your eyes and the point of the target you aim at: no hits through cobwebs, blocks, grass or water. Overrides Wall Hit (it is then off, also for your own clicks on walls)."
               )
               .defaultValue(false)
               .build()
         );
      this.f_P = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("switch-back")
               .title("Switch Back")
               .description(
                  "After a hit with the mace (or axe), go back to the hotbar slot you had before. Off = the mace stays in your hand (the axe always goes back)."
               )
               .defaultValue(true)
               .visible(() -> this.f_L.get() != AutoMace.I_g.Normal)
               .build()
         );
      this.f_Q = this.f_v
         .add(
            new com.duelsenjoyer.client.setting.RangeSetting.Builder()
               .name("switch-back-delay")
               .title("Switch Back Delay")
               .description(
                  "Ticks after the last hit before your previous slot comes back, random inside the span. 0 = in the same tick right after the hit. Hits in between keep the weapon in hand."
               )
               .defaultValue(0.0, 1.0)
               .range(0.0, 20.0)
               .sliderRange(0.0, 10.0)
               .unit("ticks")
               .visible(() -> this.f_L.get() != AutoMace.I_g.Normal && this.f_P.get())
               .build()
         );
      this.f_R = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("silent-aim")
               .description(
                  "While you fall onto a target your head really faces it on the server every tick (others see your skin aim at it), your camera stays. Hits only when that aim is in the hitbox. Off = only the target in your crosshair."
               )
               .defaultValue(true)
               .build()
         );
      this.f_S = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
               .name("max-yaw")
               .description("Only targets within this many degrees left/right of where you look (180 = all around you).")
               .defaultValue(Double.valueOf(180.0))
               .range(0.0, 180.0)
               .sliderRange(0.0, 180.0)
               .decimalPlaces(0)
               .visible(() -> this.f_R.get())
               .build()
         );
      this.f_T = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("move-fix")
               .description(
                  "While your head faces the target for the server, your keys are turned with it, so the server (and anti-cheats that simulate your movement with your head direction) agree with where you drift. Prevents setbacks while you steer in the air."
               )
               .defaultValue(true)
               .visible(() -> this.f_R.get())
               .build()
         );
      this.f_U = this.f_x
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("stun-slam")
               .description(
                  "Target blocks with a shield that would really stop your hit: axe (disables the shield) + mace smash in the same tick. From behind it smashes directly. Needs an axe in the hotbar."
               )
               .defaultValue(true)
               .build()
         );
      this.f_V = this.f_x
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("show-axe")
               .title("Show Axe")
               .description(
                  "Really switches to the axe while you fall onto a raised shield, so other players see it in your hand before the stun slam. Afterwards your old slot comes back. Off = the axe is only used for the hit itself."
               )
               .defaultValue(false)
               .visible(() -> this.f_U.get())
               .build()
         );
      this.f_X = this.f_W
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("shield-drain")
               .title("Shield Drain")
               .description(
                  "Target holds up a shield facing you: while a smash counts (you fall onto it) the mace spam-clicks the shield at Drain CPS. Every blocked smash hit costs the shield 8 or more durability (more with more fall), does not reset your fall and is not slowed by damage immunity, so a shield breaks within a few ticks; the smash itself waits until it is gone (or hits with Stun Slam on the last tick before landing). Blatant."
               )
               .defaultValue(false)
               .build()
         );
      this.f_Y = this.f_W
         .add(
            new com.duelsenjoyer.client.setting.IntSetting.Builder()
               .name("drain-cps")
               .title("Drain CPS")
               .description("Mace hits per second on the shield (several per tick). 80 = 4 per tick: about 6 ticks to break a shield from 3 blocks of fall.")
               .defaultValue(Integer.valueOf(200))
               .range(25, 200)
               .sliderRange(25, 200)
               .visible(() -> this.f_X.get())
               .build()
         );
      this.f_Z = this.f_W
         .add(
            ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                              .name("drain-no-fall"))
                           .title("Without Fall"))
                        .description(
                           "When no smash counts (on the ground, jumping) spam hits cost the shield nothing (server rule: under 3 damage). Axe = one axe hit disables the shield for 5 s (needs an axe in the hotbar). Charged = a fully charged mace hit (mace in hand) whenever it is ready, 7 durability each. Off = nothing."
                        ))
                     .defaultValue(AutoMace.I_d.Axe))
                  .visible(() -> this.f_X.get()))
               .build()
         );
      this.f_aa = this.f_y
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("wall-hit")
               .description("Hits through walls and cobwebs (the server checks distance, not sight). Off = only with a free line of sight.")
               .defaultValue(false)
               .build()
         );
      this.f_ab = this.f_y
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("web-hit")
               .title("Web Hit")
               .description(
                  "Hits through cobwebs, tall grass, flowers and other blocks you can walk through, as if they were not there, also with your own mace clicks. Works without Wall Hit and together with Check Hit; solid blocks still stop it."
               )
               .defaultValue(false)
               .build()
         );
      this.f_ad = this.f_y
         .add(
            ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("wall-hit-key-mode"))
                        .title("Wall Hit Key Mode"))
                     .description("Toggle = the key below switches Wall Hit on and off. Hold = Wall Hit only while the key is held."))
                  .defaultValue(AutoMace.I_i.Toggle))
               .build()
         );
      this.f_ac = this.f_y
         .add(
            new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
               .name("wall-hit-key")
               .title("Wall Hit Key")
               .description("Own key for Wall Hit (works while Auto Mace is on). Also lets your own click on a wall hit the enemy right behind it.")
               .defaultValue(Keybind.a())
               .onPress((Runnable)this::d)
               .build()
         );
      this.f_ae = this.f_z
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("trident-mace")
               .description(
                  "Catches players riptiding at you: their flight is predicted from the launch on (launch speed of their trident, drag, gravity, your ping), aimed at the small riptide hitbox, and a hit is sent on every tick the flight passes you."
               )
               .defaultValue(true)
               .build()
         );
      this.f_af = this.f_z
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("trident-only-smash")
               .description("Only hit riptiding players when you are falling (smash). Off = also a normal mace hit when you are not falling.")
               .defaultValue(false)
               .visible(() -> this.f_ae.get())
               .build()
         );
      this.f_ag = this.f_z
         .add(
            new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
               .name("riptide-reach")
               .description(
                  "Reach against riptiding players: they are hit while their predicted flight passes inside this distance from your eyes. The server only accepts legit reach (3.0), 2.9 keeps a margin."
               )
               .defaultValue(Double.valueOf(2.9))
               .range(2.0, 3.0)
               .sliderRange(2.0, 3.0)
               .decimalPlaces(2)
               .visible(() -> this.f_ae.get())
               .build()
         );
      this.f_ah = this.f_z
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("riptide-prefire")
               .description(
                  "Starts hitting while a player further away is still drawing a Riptide trident in your direction: hits already on their way when he launches land in ticks no reaction can reach. The server ignores the ones that arrive before he is in reach. One hit per tick for about a second per draw, so it sends a lot of packets."
               )
               .defaultValue(false)
               .visible(() -> this.f_ae.get())
               .build()
         );
      this.f_ai = this.f_A
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("ping-compensation")
               .description(
                  "Calculates every hit with your ping, the server tick rate and its position updates: where the target really is when your hit arrives, when its immunity and shield really start or end."
               )
               .defaultValue(true)
               .build()
         );
      this.f_aj = this.f_A
         .add(
            new com.duelsenjoyer.client.setting.RangeSetting.Builder()
               .name("extra-delay")
               .description(
                  "Extra milliseconds on top of the measured ping (for unstable connections), random inside the span (rolled every tick). 0 = measured value only."
               )
               .defaultValue(0.0, 0.0)
               .range(0.0, 300.0)
               .sliderRange(0.0, 150.0)
               .unit("ms")
               .visible(() -> this.f_ai.get())
               .build()
         );
   }

   @Override
   public void onActivate() {
      this.f_au = false;
      this.f_aB = null;
      this.f_aC = false;
      this.z();
      this.f_aI.clear();
      this.f_aJ.clear();
      this.f_aL.clear();
      this.f_aM = 0.5;
      this.f_aK = null;
      this.f_am = this.mc.level;
   }

   @Override
   public void onDeactivate() {
      RotationUtil.a(this);
      this.f_aB = null;
      this.f_aK = null;
      this.f_aJ.clear();
      this.f_aL.clear();
      this.a(true);
      if (this.f_aU >= 0 && this.mc.player != null && this.mc.player.getInventory().getSelectedSlot() == this.f_aV) {
         this.b(this.f_aU);
      }

      this.f_aU = -1;
      this.f_aI.clear();
   }

   private void d() {
      if (this.f_ad.get() == AutoMace.I_i.Toggle && this.mc.gui.screen() == null) {
         boolean var1 = !this.f_aa.get();
         this.f_aa.set(var1);

         try {
            this.mc.getSoundManager().play(SimpleSoundInstance.forUI((SoundEvent)SoundEvents.NOTE_BLOCK_PLING.value(), var1 ? 1.6F : 1.05F, 0.55F));
         } catch (RuntimeException var3) {
         }
      }
   }

   private boolean e() {
      return this.f_O.get()
         ? false
         : this.f_aa.get() || this.f_ad.get() == AutoMace.I_i.Hold && this.f_ac.get().d() && this.mc.gui.screen() == null && this.f_ac.get().g();
   }

   public static EntityHitResult a(HitResult var0) {
      AutoMace var1 = f_u;
      if (var1 != null && var1.isActive() && var0 != null && var0.getType() == Type.BLOCK && var1.mc.player != null && var1.e()) {
         TimerUtil.I_a var2 = c(var0);
         return var2 != null && var2.d() ? var2.m_a() : null;
      } else {
         return null;
      }
   }

   public static EntityHitResult b(HitResult var0) {
      AutoMace var1 = f_u;
      return var1 != null && var1.isActive() && var1.f_ab.get() && var1.mc.player != null && (var1.mc.player.getMainHandItem().is(Items.MACE) || var1.D())
         ? WebHit.a(var0, true, !var1.f_H.get())
         : null;
   }

   public static TimerUtil.I_a c(HitResult var0) {
      AutoMace var1 = f_u;
      return var1 != null
            && var1.isActive()
            && var0 != null
            && var0.getType() == Type.BLOCK
            && var1.mc.player != null
            && var1.e()
            && (var1.mc.player.getMainHandItem().is(Items.MACE) || var1.D())
         ? TimerUtil.a(3.0, WallHits.t(), true, !var1.f_H.get())
         : null;
   }

   public static AutoMace a() {
      AutoMace var0 = f_u;
      return var0 != null && var0.isActive() && var0.f_F.get() ? var0 : null;
   }

   public int a(LivingEntity var1) {
      int var2 = this.x(var1);
      return var2 >= 0 && var2 <= 8 ? var2 : WeaponUtil.a(this.mc.player);
   }

   public boolean b() {
      return this.D();
   }

   public double a(int var1) {
      double var2 = this.B();
      return 6.0 + a(var2) + 0.5 * a(this.mc.player.getInventory().getItem(var1), "density") * var2;
   }

   public boolean a(LivingEntity var1, double var2) {
      return this.R() || this.Q() || this.s(var1) > var2;
   }

   private float[] a(LivingEntity var1, Vec3 var2) {
      AABB var3 = var1.getBoundingBox();
      return this.b(var2, var3.contains(var2) ? var3.getCenter() : this.b(var3.deflate(0.15), var2));
   }

   public static boolean d(HitResult var0) {
      return c(var0) != null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      Packet var2 = var1.f_a;
      LocalPlayer var3 = this.mc.player;
      if (var2 instanceof ClientboundDamageEventPacket var4) {
         if (var3 != null && var4.sourceCauseId() == var3.getId()) {
            this.f_aD = true;
            this.f_ba = var4.entityId();
            this.f_bb = System.nanoTime();
            if (var4.sourceType().is(DamageTypes.MACE_SMASH)) {
               this.f_aC = true;
            }
         }
      } else if (var2 instanceof ClientboundSetEntityMotionPacket var5) {
         if (var3 != null && var5.id() == var3.getId() && Math.abs(var5.movement().y - 0.01) < 0.002) {
            this.f_aC = true;
         }
      } else if (var2 instanceof ClientboundSetTimePacket var6) {
         this.a(var6.gameTime());
      } else if (var2 instanceof ClientboundSoundPacket var7 && var7.getSound().value() == SoundEvents.SHIELD_BLOCK.value()) {
         this.f_aR = new Vec3(var7.getX(), var7.getY(), var7.getZ());
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.f_ak = this.f_aj.randomDouble();
      this.f_aB = null;
      this.f_aK = null;
      if (this.mc.player != null && this.mc.level != null && this.mc.gameMode != null) {
         if (this.mc.level != this.f_am) {
            this.f_am = this.mc.level;
            this.f_aI.clear();
            this.f_aJ.clear();
            this.f_aL.clear();
            this.f_aU = -1;
            this.f_as = -1;
            this.f_at = -1;
            this.f_an = -1;
            this.f_ao = false;
            this.f_aq = -1;
            this.z();
            this.f_aH = 20.0;
            this.f_aF = -1L;
         }

         this.f_al++;
         com.duelsenjoyer.client.module.combat.CrystalHelper.c();
         if (this.f_ae.get()) {
            com.duelsenjoyer.client.util.PlayerMotionUtil.a();
         }

         this.a(false);
         this.y();
         this.M();
         this.t();
         this.E();
      }
   }

   private void t() {
      LocalPlayer var1 = this.mc.player;
      int var2 = var1.getInventory().getSelectedSlot();
      if (this.f_aU >= 0 && var2 != this.f_aV && this.f_an < 0) {
         this.f_aU = -1;
      }

      if (this.f_V.get() && this.v()) {
         this.f_aX = this.f_al;
         this.u();
      } else if (this.f_aU >= 0 && this.f_an < 0 && this.f_al - this.f_aX > 2L) {
         this.b(this.f_aU);
         this.f_aU = -1;
      }
   }

   private void u() {
      LocalPlayer var1 = this.mc.player;
      int var2 = this.S();
      int var3 = var1.getInventory().getSelectedSlot();
      if (var2 >= 0 && this.f_aU < 0 && this.f_an < 0 && this.f_as < 0 && CombatTimingUtil.a(this, 35)) {
         this.f_aU = var3;
         this.f_aV = var2;
         this.f_aW = this.f_al;
         this.b(var2);
      }
   }

   private boolean v() {
      LocalPlayer var1 = this.mc.player;
      double var2 = -var1.getDeltaMovement().y;
      if (this.f_U.get()
         && !this.f_X.get()
         && this.f_B.get()
         && !(var2 <= 0.0)
         && this.C()
         && this.mc.gui.screen() == null
         && !OffhandUse.b(var1)
         && !WeaponUtil.a(var1.getMainHandItem())
         && this.S() >= 0) {
         for (Entity var5 : this.mc.level.entitiesForRendering()) {
            if (var5 instanceof LivingEntity var6 && !(var6.distanceToSqr(var1) > 2500.0) && this.l(var6) && !this.m(var6) && this.w(var6) != AutoMace.I_f.NONE) {
               double var7 = var1.getY() - var6.getY();
               double var9 = (Math.sqrt(var2 * var2 + 0.16 * Math.max(0.0, var7 - 2.0)) - var2) / 0.08;
               Vec3 var11 = var1.getDeltaMovement();
               double var12 = var6.getX() - var1.getX() - var11.x * var9;
               double var14 = var6.getZ() - var1.getZ() - var11.z * var9;
               if (var7 > -1.0
                  && var9 <= 15.0
                  && var12 * var12 + var14 * var14 < 20.0
                  && this.B() + Math.max(0.0, var7 - 1.0) > this.c(false)
                  && this.x(var6) >= 0) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Pre var1) {
      this.f_aY = true;

      try {
         this.w();
      } finally {
         this.f_aY = false;
      }
   }

   private void w() {
      LivingEntity var1 = this.f_aB;
      LivingEntity var2 = this.f_aK;
      this.f_aB = null;
      this.f_aK = null;
      boolean var3 = this.mc.player != null && this.mc.level != null && this.mc.gameMode != null;
      if (var3) {
         LocalPlayer var4 = this.mc.player;
         if (var4.getY() > var4.yo + 1.0E-4 && var4.fallDistance > this.f_av && this.C()) {
            this.f_av = var4.fallDistance;
         }
      }

      boolean var5 = false;
      if (var2 != null && var3) {
         var5 = this.d(var2);
      }

      if (!var5) {
         this.f_aM = 0.5;
      }

      if (var1 != null && var3) {
         this.k(var1);
      }

      if (var3) {
         this.x();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler(priority = 100)
   public void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      if (!this.f_au && this.mc.player != null && this.mc.gameMode != null) {
         if (var1.f_a instanceof Player var2 && com.duelsenjoyer.client.util.FriendsManager.a(var2, com.duelsenjoyer.client.util.FriendsManager.I_a.AURA)) {
            var1.cancel();
         } else {
            if (var1.f_a instanceof LivingEntity var5 && !com.duelsenjoyer.client.module.combat.CrystalHelper.a() && !this.f_az && this.D()) {
               boolean var7 = com.duelsenjoyer.client.module.combat.CrystalHelper.b() || !this.f_B.get() || this.m(var5);
               AutoMace.I_e var4 = this.a(var5, var7);
               if (var4 != null && var4.f_a != AutoMace.I_a.WAIT) {
                  var1.cancel();
                  this.a(var5, var4, var7);
                  if (!var7) {
                     if (!var4.f_d && this.f_N.get()) {
                        com.duelsenjoyer.client.util.EntityUtil.b();
                     }

                     this.x();
                  }

                  return;
               }

               if (!var7 && var4 != null) {
                  var1.cancel();
                  return;
               }
            }

            if (var1.f_a instanceof LivingEntity && this.mc.player.getMainHandItem().is(Items.MACE) && this.C() && this.B() > 1.4) {
               this.f_aP = var1.f_a.getId();
               this.f_aQ = true;
               this.b(false);
            }
         }
      }
   }

   private void b(int var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2.getInventory().getSelectedSlot() != var1) {
         var2.getInventory().setSelectedSlot(var1);
         ((ClientPlayerInteractionManagerAccessor)this.mc.gameMode).ismet$syncSelectedSlot();
      }
   }

   private void c(int var1) {
      if (this.f_an < 0) {
         this.f_an = InventoryUtil.e();
      }

      this.b(var1);
      this.f_aq = var1;
      this.f_ao = true;
      this.f_ar = this.f_al;
   }

   private void x() {
      if (this.f_ar == this.f_al && (this.f_an >= 0 || this.f_as >= 0)) {
         LocalPlayer var1 = this.mc.player;
         if (this.f_an < 0 || this.f_as >= 0 || !WeaponUtil.a(var1.getInventory().getItem(this.f_an)) || !this.f_D.get() && !com.duelsenjoyer.client.module.combat.ExtendedReach.a()) {
            boolean var2 = this.f_L.get() != AutoMace.I_g.Normal && this.f_P.get()
               || this.f_an >= 0
                  && !var1.getInventory().getItem(this.f_an).isEmpty()
                  && !com.duelsenjoyer.client.module.combat.CrystalHelper.b(var1.getInventory().getItem(this.f_an));
            if (!var2 && var1.getMainHandItem().is(Items.MACE)) {
               this.f_an = -1;
               this.f_ao = false;
               this.f_aq = -1;
               this.f_as = -1;
               this.f_at = -1;
            } else {
               int var3 = var2 ? Math.max(1, this.f_Q.randomInt()) : 1;
               this.f_ap = this.f_al + var3 + (this.f_aY ? 1 : 0);
            }
         } else {
            this.f_ap = this.f_al;
            this.a(true);
         }
      }
   }

   public static void c() {
      AutoMace var0 = f_u;
      if (var0 != null
         && var0.isActive()
         && var0.mc.player != null
         && var0.f_ao
         && var0.f_an >= 0
         && !com.duelsenjoyer.client.module.combat.CrystalHelper.b(var0.mc.player.getInventory().getItem(var0.f_an))) {
         var0.a(true);
      }
   }

   private void a(boolean var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 == null || this.mc.gameMode == null) {
         this.f_as = -1;
         this.f_an = -1;
         this.f_ao = false;
         this.f_aq = -1;
      } else if (var1 || this.f_al >= this.f_ap) {
         if (this.f_as >= 0) {
            AbstractContainerMenu var3 = var2.containerMenu;
            OptionalInt var4 = var3.findSlot(var2.getInventory(), this.f_as);
            if (var4.isPresent()) {
               this.mc.gameMode.handleContainerInput(var3.containerId, var4.getAsInt(), this.f_at, ContainerInput.SWAP, var2);
            }

            this.f_as = -1;
            this.f_at = -1;
         }

         if ((this.f_ao || var1) && this.f_an >= 0 && (this.f_aq < 0 || var2.getInventory().getSelectedSlot() == this.f_aq)) {
            this.b(this.f_an);
         }

         this.f_an = -1;
         this.f_ao = false;
         this.f_aq = -1;
      }
   }

   private void y() {
      LocalPlayer var1 = this.mc.player;
      double var2 = var1.fallDistance;
      if (var1.onGround() || var2 <= 0.0 || var2 < this.f_av - 0.001) {
         this.z();
      }

      if (this.f_aD) {
         this.f_aD = false;
         if (this.f_az) {
            this.f_aE = this.f_aE * 0.7 + (this.f_al - this.f_ax) * 0.3;
         }

         this.f_az = false;
      }

      if (this.f_aC) {
         this.f_aC = false;
         double var4 = this.f_aw;
         long var6 = this.f_ax;
         if (this.f_aO > var6 && this.f_aN >= 0.0) {
            var4 = this.f_aN;
            var6 = this.f_aO;
         }

         if (var4 >= 0.0 && this.f_al - var6 < 60L) {
            this.f_av = Math.max(this.f_av, var4);
            this.f_aA = 0;
            this.f_ay = this.f_al;
         }

         this.f_az = false;
      }

      Vec3 var8 = this.f_aR;
      if (var8 != null) {
         this.f_aR = null;
         if (this.f_az
            && this.f_aQ
            && !this.f_aL.containsKey(this.f_aP)
            && this.mc.level.getEntity(this.f_aP) instanceof LivingEntity var5
            && var5.distanceToSqr(var8) < 16.0) {
            this.f_az = false;
            this.f_aS = this.f_aP;
            this.f_aT = this.f_al;
         }
      }

      if (this.f_az && this.f_al - this.f_ax > this.A()) {
         this.f_az = false;
      }
   }

   private void z() {
      this.f_av = 0.0;
      this.f_aw = -1.0;
      this.f_aA = 0;
      this.f_az = false;
   }

   private long A() {
      return (long)Math.ceil(Math.max(this.N() / 50.0, this.f_aE)) + 2L;
   }

   private double B() {
      double var1 = this.f_av;
      if (this.f_az && this.f_aw >= 0.0) {
         var1 = Math.max(var1, this.f_aw);
      }

      return Math.max(0.0, this.mc.player.fallDistance - var1);
   }

   private void b(boolean var1) {
      this.f_aw = this.mc.player.fallDistance;
      this.f_ax = this.f_al;
      this.f_az = true;
      if (!var1) {
         this.f_aA++;
      }
   }

   private double c(boolean var1) {
      return (var1 ? 1.5 : Math.max(1.5, this.f_G.get())) + 0.02;
   }

   private boolean C() {
      LocalPlayer var1 = this.mc.player;
      return !var1.onGround() && !var1.isFallFlying() && !var1.isPassenger() && !var1.getAbilities().flying && !var1.isInWater();
   }

   private boolean D() {
      return this.C() && this.B() > 1.52;
   }

   private boolean d(int var1) {
      return this.f_az && this.f_al - this.f_ax >= Math.rint(Math.min(this.f_aE, this.N() / 50.0 + 2.0)) && this.e(var1) <= var1;
   }

   private void E() {
      LocalPlayer var1 = this.mc.player;
      if (!this.f_aL.isEmpty()) {
         this.f_aL.values().removeIf(var1x -> this.f_al - var1x > 40L);
      }

      if (this.f_B.get() && this.mc.gui.screen() == null && !OffhandUse.b(var1)) {
         boolean var2 = this.C();
         Vec3 var3 = RotationUtil.c();
         if (!var2 && !this.f_ae.get()) {
            this.a(var3);
         } else {
            boolean var4 = var2 && var1.getDeltaMovement().y < 0.0;
            LivingEntity var5 = this.a(var3, var4);
            if (var5 == null) {
               this.a(var3);
            } else {
               if (this.f_R.get()) {
                  boolean var6 = this.m(var5);
                  RotationUtil.I_a var7 = var6 ? var2x -> this.b(var2x, this.d(var5, var2x).getCenter()) : var2x -> this.a(var5, var2x);
                  RotationUtil.a(this, var7, 95, this.f_T.get() ? f_t : RotationUtil.I_f.f_a.b(false));
               }

               if (this.f_X.get() && this.b(var5, var3)) {
                  this.f_aK = var5;
               }

               if ((!this.f_az || this.m(var5) || this.d(2)) && this.c(var5, var3)) {
                  this.f_aB = var5;
               }
            }
         }
      }
   }

   private boolean F() {
      return this.C() && this.B() + Math.max(0.0, -this.mc.player.getDeltaMovement().y) > 1.52;
   }

   private boolean b(LivingEntity var1, Vec3 var2) {
      if (!this.m(var1) && this.c(var1) && !this.h(var1)) {
         if (this.F()) {
            if (this.x(var1) < 0) {
               return false;
            }
         } else {
            AutoMace.I_d var3 = this.f_Z.get();
            if (var3 == AutoMace.I_d.Off || var3 == AutoMace.I_d.Axe && this.S() < 0 || var3 == AutoMace.I_d.Charged && !this.mc.player.getMainHandItem().is(Items.MACE)) {
               return false;
            }
         }

         return Math.sqrt(this.b(var1, this.r(var1)).distanceToSqr(var2)) <= this.o(var1) + 0.5;
      } else {
         return false;
      }
   }

   private boolean c(LivingEntity var1) {
      if (!var1.isUsingItem()) {
         return false;
      }

      BlocksAttacks var2 = (BlocksAttacks)var1.getUseItem().get(DataComponents.BLOCKS_ATTACKS);
      if (var2 == null) {
         return false;
      }

      double var3 = (var1.getTicksUsingItem() * 50.0 + this.P()) / this.O();
      return var3 >= var2.blockDelayTicks() + 1.0 && this.f(var1, this.mc.player.position()) <= 112.0;
   }

   private void a(Vec3 var1) {
      LocalPlayer var2 = this.mc.player;
      if (this.f_X.get() && var2.getMainHandItem().is(Items.MACE)) {
         LivingEntity var3 = null;
         double var4 = 1.7976931348623157E308;

         for (Entity var7 : this.mc.level.entitiesForRendering()) {
            if (var7 instanceof LivingEntity var8
               && this.l(var8)
               && !(var8.distanceToSqr(var2) > 64.0)
               && (this.f_R.get() || this.c(var8, false))
               && this.b(var8, var1)) {
               double var9 = Math.sqrt(this.b(var8, this.r(var8)).distanceToSqr(var1));
               if (var9 < var4) {
                  var4 = var9;
                  var3 = var8;
               }
            }
         }

         if (var3 != null) {
            if (this.f_R.get()) {
               LivingEntity var11 = var3;
               RotationUtil.I_a var12 = var2x -> this.a(var11, var2x);
               RotationUtil.a(this, var12, 95, this.f_T.get() ? f_t : RotationUtil.I_f.f_a.b(false));
            }

            this.f_aK = var3;
         }
      }
   }

   private boolean d(LivingEntity var1) {
      LocalPlayer var2 = this.mc.player;
      if (!this.isActive() || !this.l(var1) || this.mc.gui.screen() != null || OffhandUse.b(var2)) {
         return false;
      }

      if (this.c(var1) && !this.h(var1)) {
         Vec3 var3 = var2.getEyePosition();
         AABB var4 = this.b(var1, this.r(var1));
         double var5 = this.o(var1);
         if (Math.sqrt(var4.distanceToSqr(var3)) > var5) {
            return false;
         }

         RotationUtil.a(100);
         if (!this.a(var1, var4, var3, false)) {
            return false;
         }

         if (!this.f_R.get() && !this.c(var1, true)) {
            return false;
         }

         if (this.D()) {
            return this.e(var1);
         }

         if (this.f_R.get() && !this.a(var1.getBoundingBox(), var3, var5)) {
            return false;
         }

         AutoMace.I_d var7 = this.f_Z.get();
         if (var7 == AutoMace.I_d.Axe) {
            this.f(var1);
         } else if (var7 == AutoMace.I_d.Charged) {
            this.g(var1);
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean e(LivingEntity var1) {
      int var2 = this.x(var1);
      if (var2 < 0) {
         return false;
      }

      this.f_aM = this.f_aM + this.f_Y.get().intValue() / 20.0;
      int var3 = Math.min(10, (int)this.f_aM);
      this.f_aM = this.f_aM - (int)this.f_aM;
      if (var3 <= 0) {
         return true;
      }

      boolean var4 = this.f_L.get() != AutoMace.I_g.Normal;
      int[] var5 = new int[1];
      this.f_au = true;

      try {
         com.duelsenjoyer.client.module.combat.CrystalHelper.a(() -> {
            if (this.a(var2, var4)) {
               for (int var6 = 0; var6 < var3; var6++) {
                  this.b(var1, true);
                  var5[0]++;
               }
            }
         });
      } finally {
         this.f_au = false;
      }

      if (var5[0] > 0) {
         this.f_aL.put(var1.getId(), this.f_al);
         this.f_aN = this.mc.player.fallDistance;
         this.f_aO = this.f_al;
      }

      return true;
   }

   private void f(LivingEntity var1) {
      int var2 = this.S();
      if (var2 >= 0) {
         this.f_au = true;

         try {
            com.duelsenjoyer.client.module.combat.CrystalHelper.a(() -> {
               this.c(var2);
               this.b(var1, true);
            });
         } finally {
            this.f_au = false;
         }

         this.f_aJ.put(var1.getId(), this.f_al);
      }
   }

   private void g(LivingEntity var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2.getMainHandItem().is(Items.MACE) && !(var2.getAttackStrengthScale(0.5F) < 0.95F)) {
         this.f_au = true;

         try {
            com.duelsenjoyer.client.module.combat.CrystalHelper.a(() -> this.b(var1, true));
         } finally {
            this.f_au = false;
         }
      }
   }

   private boolean h(LivingEntity var1) {
      Long var2 = this.f_aJ.get(var1.getId());
      if (var2 == null) {
         return false;
      }

      long var3 = this.f_al - var2;
      if (var3 <= 90L && (var3 <= this.A() + 2L || !this.c(var1))) {
         return true;
      }

      this.f_aJ.remove(var1.getId());
      return false;
   }

   private boolean i(LivingEntity var1) {
      Long var2 = this.f_aL.get(var1.getId());
      return var2 != null && this.f_al - var2 <= 1L && this.f_X.get();
   }

   private AutoMace.I_f j(LivingEntity var1) {
      if (this.f_aJ.isEmpty() && this.f_aK == null) {
         return this.w(var1);
      }

      boolean var2 = var1 == this.f_aK && !this.F() && this.f_Z.get() == AutoMace.I_d.Axe;
      return !var2 && !this.h(var1) ? this.w(var1) : AutoMace.I_f.NONE;
   }

   private boolean a(LivingEntity var1, AABB var2, Vec3 var3, boolean var4) {
      if (this.f_O.get()) {
         return this.a(var3, this.b(var1, var2, var3, var4));
      } else if (this.e()) {
         return true;
      } else {
         return this.m(var1) ? this.a(var3, this.b(var2, var3), null) : this.a(var2, var3);
      }
   }

   private boolean a(AABB var1, Vec3 var2) {
      if (this.a(var2, this.b(var1, var2), var1)) {
         return true;
      }

      AABB var3 = var1.deflate(Math.min(0.1, var1.getXsize() * 0.25), Math.min(0.1, var1.getYsize() * 0.25), Math.min(0.1, var1.getZsize() * 0.25));
      double var4 = Mth.clamp(var2.x, var3.minX, var3.maxX);
      double var6 = Mth.clamp(var2.z, var3.minZ, var3.maxZ);
      double var8 = (var3.minY + var3.maxY) * 0.5;
      if (this.a(var2, new Vec3(var4, var3.maxY, var6), var1)
         || this.a(var2, new Vec3(var4, var8, var6), var1)
         || this.a(var2, new Vec3(var4, var3.minY, var6), var1)) {
         return true;
      }

      if (this.a(var2, var3.getCenter(), var1)) {
         return true;
      }

      double var10 = Mth.clamp(var2.y, var3.minY, var3.maxY);
      return this.a(var2, new Vec3(var3.minX, var10, var3.minZ), var1)
         || this.a(var2, new Vec3(var3.maxX, var10, var3.minZ), var1)
         || this.a(var2, new Vec3(var3.minX, var10, var3.maxZ), var1)
         || this.a(var2, new Vec3(var3.maxX, var10, var3.maxZ), var1);
   }

   private Vec3 b(LivingEntity var1, AABB var2, Vec3 var3, boolean var4) {
      if ((var4 || !this.f_R.get()) && this.mc.hitResult instanceof EntityHitResult var5 && var5.getEntity() == var1) {
         return var5.getLocation();
      } else {
         return this.m(var1) ? var2.getCenter() : this.b(var2.deflate(0.15), var3);
      }
   }

   private boolean a(Vec3 var1, Vec3 var2) {
      ClientLevel var3 = this.mc.level;
      Boolean var4 = (Boolean)BlockGetter.traverseBlocks(var1, var2, var3, (var3x, var4x) -> {
         BlockState var5 = var3x.getBlockState(var4x);
         if (!var5.getFluidState().isEmpty()) {
            return Boolean.TRUE;
         }

         if (!var5.isAir() && (!this.f_ab.get() || !WebHit.a(var5, var3x, var4x))) {
            VoxelShape var6 = var5.getShape(var3x, var4x);
            if (!var6.isEmpty() && var6.clip(var1, var2, var4x) != null) {
               return Boolean.TRUE;
            }

            VoxelShape var7 = var5.getCollisionShape(var3x, var4x);
            return !var7.isEmpty() && var7.clip(var1, var2, var4x) != null ? Boolean.TRUE : null;
         } else {
            return null;
         }
      }, var0 -> Boolean.FALSE);
      return !Boolean.TRUE.equals(var4);
   }

   private boolean c(LivingEntity var1, Vec3 var2) {
      LocalPlayer var3 = this.mc.player;
      boolean var4 = this.f_ae.get() && this.m(var1);
      boolean var5 = this.e(2) <= 2;
      double var6 = (!var4 && (!this.f_az || !this.d(2)) ? this.B() : this.I()) + Math.max(0.0, -var3.getDeltaMovement().y);
      boolean var8 = this.C() && var6 > this.c(var5);
      if (var4 ? var8 || !this.f_af.get() : var8 && this.f_aA < this.f_J.get()) {
         double var9 = var5 && !var4 ? this.p(var1) + 0.75 : this.o(var1) + 0.5;
         if (Math.sqrt(this.d(var1, var2).distanceToSqr(var2)) > var9) {
            return false;
         } else {
            return !var4 && !var5 && this.f_I.get() && this.v(var1) && this.u(var1)
               ? false
               : var5 || this.j(var1) != AutoMace.I_f.SURE || this.f_U.get() && this.S() >= 0;
         }
      } else {
         return false;
      }
   }

   private void k(LivingEntity var1) {
      if (this.isActive() && this.f_ax != this.f_al && (!this.f_az || this.m(var1) || this.d(1))) {
         if (var1.isAlive() && !var1.isRemoved() && this.mc.gui.screen() == null && !OffhandUse.b(this.mc.player)) {
            AutoMace.I_e var2 = this.a(var1, false);
            if (var2 != null && var2.f_a != AutoMace.I_a.WAIT) {
               if (var2.f_d || this.f_aA < this.f_J.get()) {
                  this.a(var1, var2, false);
               }
            }
         }
      }
   }

   private AutoMace.I_e a(LivingEntity var1, boolean var2) {
      if (!this.l(var1)) {
         return null;
      }

      LocalPlayer var3 = this.mc.player;
      boolean var4 = this.f_ae.get() && this.m(var1);
      boolean var5 = var2 || this.e(1) <= 1;
      if (!var2 && !var4 && this.f_al - this.f_ay < 12L && this.v(var1)) {
         return null;
      }

      boolean var6 = !var2 && !var4 && this.f_az && this.d(1);
      boolean var7 = this.C() && (!var4 && !var6 ? this.B() : this.I()) > this.c(var5);
      if (var7 || var4 && !this.f_af.get()) {
         if (!var2) {
            Vec3 var8 = var3.getEyePosition();
            AABB var9 = this.d(var1, var8);
            double var10 = Math.sqrt(var9.distanceToSqr(var8));
            boolean var12 = var5 && !var4;
            double var13 = var12 ? this.p(var1) : this.o(var1);
            if (var12) {
               var10 = this.a(var1, var8, var10, var13);
            }

            if (var10 > var13) {
               return null;
            }

            if (var4 && !var7 && this.f_ba == var1.getId() && System.nanoTime() - this.f_bb < 500000000L) {
               return null;
            }

            if (!var4 && !var12 && this.f_ai.get() && this.n(var1) < 0.6 && Math.sqrt(var1.getBoundingBox().distanceToSqr(var8)) > var13) {
               return null;
            }

            if (var4 ? !this.a(var1, var9, var8) : !this.a(var1, var9, var8, false)) {
               return null;
            }

            if (!this.f_R.get() && (var4 ? this.H() != var1 : !this.c(var1, true))) {
               return null;
            }

            if (!var5) {
               if (!var4 && this.f_R.get() && !this.a(var1.getBoundingBox(), var8, var13)) {
                  return new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, var10);
               }

               double var15 = var4 ? var10 : this.s(var1);
               if (!var4 && !this.R() && var10 > var13 - 0.5 && var15 < var10 - 0.05 && var15 <= var13 - 0.1) {
                  return new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, var10);
               }

               if (this.f_I.get() && !var4 && this.v(var1) && this.u(var1)) {
                  return new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, var10);
               }

               if (this.f_K.get() == AutoMace.I_b.MaxDamage && this.t(var1)) {
                  return new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, var10);
               }
            }
         } else if (this.f_O.get()) {
            Vec3 var17 = var3.getEyePosition();
            if (!this.a(var17, this.b(var1, var1.getBoundingBox(), var17, true))) {
               return null;
            }
         }

         int var18 = this.x(var1);
         if (var18 < 0) {
            return null;
         }

         AutoMace.I_f var19 = this.j(var1);
         if (var19 != AutoMace.I_f.NONE && this.f_X.get() && !var4) {
            if (var2) {
               return new AutoMace.I_e(AutoMace.I_a.SMASH, var18, -1, false, 0.0);
            }

            if (this.i(var1) && !var5) {
               return new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, 0.0);
            }
         }

         if (var19 != AutoMace.I_f.NONE && this.f_U.get()) {
            int var20 = this.S();
            if (var20 >= 0) {
               if (!this.f_V.get()
                  || var2
                  || var4
                  || var5
                  || WeaponUtil.a(var3.getMainHandItem())
                  || var20 == var3.getInventory().getSelectedSlot() && (this.f_aU < 0 || this.f_al - this.f_aW >= 2L)) {
                  return new AutoMace.I_e(AutoMace.I_a.STUN_SLAM, var18, var20, var4, 0.0);
               }

               this.f_aX = this.f_al;
               this.u();
               return new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, 0.0);
            }
         }

         return var19 == AutoMace.I_f.SURE && !var5 ? new AutoMace.I_e(AutoMace.I_a.WAIT, -1, -1, false, 0.0) : new AutoMace.I_e(AutoMace.I_a.SMASH, var18, -1, var4, 0.0);
      } else {
         return null;
      }
   }

   private boolean a(AABB var1, Vec3 var2, double var3) {
      if (var1.contains(var2)) {
         return true;
      }

      double var5 = Math.toRadians(RotationUtil.f_g);
      double var7 = Math.toRadians(RotationUtil.f_h);
      Vec3 var9 = new Vec3(-Math.sin(var5) * Math.cos(var7), -Math.sin(var7), Math.cos(var5) * Math.cos(var7));
      return var1.inflate(0.1).clip(var2, var2.add(var9.scale(var3 + 1.0))).isPresent();
   }

   private void a(LivingEntity var1, AutoMace.I_e var2, boolean var3) {
      if (!var3) {
         RotationUtil.a(100);
      }

      boolean var4 = this.f_L.get() != AutoMace.I_g.Normal;
      this.f_au = true;
      boolean[] var5 = new boolean[1];

      try {
         com.duelsenjoyer.client.module.combat.CrystalHelper.a(() -> {
            if (var2.f_a == AutoMace.I_a.STUN_SLAM && var2.f_c >= 0) {
               this.c(var2.f_c);
               this.b(var1, true);
            }

            if (this.a(var2.f_b, var4)) {
               var5[0] = true;
               this.b(var1, !var3 && !var2.f_d);
               if (var3 && !var2.f_d) {
                  com.duelsenjoyer.client.util.EntityUtil.a();
               }

               if (var2.f_d && !var3) {
                  this.J();
               }
            }
         });
      } finally {
         this.f_au = false;
      }

      if (var3) {
         this.x();
      }

      if (var5[0]) {
         this.f_aP = var1.getId();
         this.f_aQ = var2.f_a == AutoMace.I_a.SMASH && !var2.f_d;
         this.b(var2.f_d);
      }
   }

   private void b(LivingEntity var1, boolean var2) {
      if (this.f_an >= 0 || this.f_as >= 0) {
         this.f_ar = this.f_al;
      }

      this.mc.gameMode.attack(this.mc.player, var1);
      if (var2 && this.f_N.get()) {
         com.duelsenjoyer.client.util.EntityUtil.a(this.mc.player);
      }
   }

   private boolean a(int var1, boolean var2) {
      LocalPlayer var3 = this.mc.player;
      var2 |= com.duelsenjoyer.client.module.combat.ExtendedReach.a(var3) || this.f_D.get() && WeaponUtil.a(var3.getMainHandItem());
      int var4 = var3.getInventory().getSelectedSlot();
      if (var1 == var4) {
         return true;
      }

      if (var1 >= 0 && var1 <= 8) {
         if (var2) {
            this.c(var1);
         } else {
            this.b(var1);
         }

         return true;
      } else if (var1 >= 9 && var1 <= 35 && this.G()) {
         this.mc.gameMode.handleContainerInput(var3.inventoryMenu.containerId, InventoryUtil.c(var1), var4, ContainerInput.SWAP, var3);
         this.f_as = var1;
         this.f_at = var4;
         this.f_ar = this.f_al;
         return true;
      } else {
         return false;
      }
   }

   private boolean G() {
      LocalPlayer var1 = this.mc.player;
      return this.f_L.get() == AutoMace.I_g.Inventory && this.f_as < 0 && var1.containerMenu == var1.inventoryMenu;
   }

   private boolean l(LivingEntity var1) {
      if (var1 != this.mc.player && var1.isAlive() && !var1.isRemoved() && !var1.isDeadOrDying()) {
         if (var1 instanceof Player var2) {
            if (var2.isSpectator() || var2.isCreative() || com.duelsenjoyer.client.util.FriendsManager.a(var2, com.duelsenjoyer.client.util.FriendsManager.I_a.AURA)) {
               return false;
            }
         } else if (this.f_H.get()) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   private LivingEntity a(Vec3 var1, boolean var2) {
      boolean var3 = this.f_ae.get();
      boolean var4 = this.f_R.get();
      LocalPlayer var5 = this.mc.player;
      LivingEntity var6 = null;
      double var7 = 1.7976931348623157E308;

      for (Entity var10 : this.mc.level.entitiesForRendering()) {
         if (var10 instanceof LivingEntity var11
            && this.l(var11)
            && !(var11.distanceToSqr(var5) > (this.m(var11) ? 2304.0 : 400.0))
            && (var4 || (this.m(var11) ? this.H() == var11 : this.c(var11, false)))) {
            boolean var12 = var3 && this.m(var11);
            if ((var12 || var2) && (!var12 || var2 || !this.f_af.get())) {
               double var13 = Math.sqrt(this.d(var11, var1).distanceToSqr(var1));
               if (!(var13 > this.o(var11) + 4.0) && (!var4 || !(Math.abs(Mth.wrapDegrees(RotationUtil.d(this.e(var11, var1)) - var5.getYRot())) > this.f_S.get()))) {
                  double var15 = var13 - (var12 ? 100.0 : 0.0);
                  if (var15 < var7) {
                     var7 = var15;
                     var6 = var11;
                  }
               }
            }
         }
      }

      return var6;
   }

   private LivingEntity H() {
      return this.mc.hitResult instanceof EntityHitResult var3 && var3.getEntity() instanceof LivingEntity var2 ? var2 : null;
   }

   private boolean c(LivingEntity var1, boolean var2) {
      if (this.H() == var1) {
         return true;
      }

      LocalPlayer var3 = this.mc.player;
      Vec3 var4 = var2 ? new Vec3(var3.xo, var3.yo + var3.getEyeHeight(), var3.zo) : var3.getEyePosition();
      AABB var5 = var2 ? var1.getBoundingBox().move(var1.xo - var1.getX(), var1.yo - var1.getY(), var1.zo - var1.getZ()) : var1.getBoundingBox();
      if (var5.contains(var4)) {
         return true;
      }

      double var6 = Math.toRadians(var3.getYRot());
      double var8 = Math.toRadians(var3.getXRot());
      Vec3 var10 = new Vec3(-Math.sin(var6) * Math.cos(var8), -Math.sin(var8), Math.cos(var6) * Math.cos(var8));
      return var5.clip(var4, var4.add(var10.scale(this.L() + 6.0))).isPresent();
   }

   private boolean m(LivingEntity var1) {
      return var1.isAutoSpinAttack() || this.f_ae.get() && com.duelsenjoyer.client.util.PlayerMotionUtil.c(var1);
   }

   private AABB d(LivingEntity var1, Vec3 var2) {
      if (this.m(var1)) {
         com.duelsenjoyer.client.util.PlayerMotionUtil.I_b var3 = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var1, var2, this.f_ak, 1.5);
         if (var3 != null) {
            return var3.f_a;
         }
      }

      return this.b(var1, this.r(var1));
   }

   private double I() {
      return Math.max(0.0, this.mc.player.fallDistance - this.f_av);
   }

   private void J() {
      LocalPlayer var1 = this.mc.player;
      if (this.f_N.get()) {
         com.duelsenjoyer.client.util.EntityUtil.b(var1, InteractionHand.MAIN_HAND);
      }

      if (this.f_an >= 0 && this.f_as < 0 && this.f_L.get() != AutoMace.I_g.Normal && this.f_P.get()) {
         this.a(true);
      }
   }

   private boolean a(LivingEntity var1, AABB var2, Vec3 var3) {
      Vec3 var4 = var1.getBoundingBox().getCenter();
      return this.f_O.get() ? this.a(var3, var2.getCenter()) || this.a(var3, var4) : this.e() || this.b(this.b(var2, var3)) || this.b(var4);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderPassEvent var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         int var3 = com.duelsenjoyer.client.util.PlayerMotionUtil.c();
         if (var3 != this.f_bd) {
            this.f_bd = var3;
            if (this.f_ae.get() && this.f_B.get() && this.f_ax != this.f_al && this.mc.gui.screen() == null && !var2.isUsingItem()) {
               LivingEntity var4 = this.a(var2.getEyePosition(), this.C() && var2.getDeltaMovement().y < 0.0);
               if (var4 != null && this.m(var4)) {
                  AutoMace.I_e var5 = this.a(var4, false);
                  if (var5 != null && var5.f_a != AutoMace.I_a.WAIT) {
                     this.a(var4, var5, false);
                     this.x();
                  }
               }
            }
         }
      }
   }

   public static boolean b(LivingEntity var0) {
      AutoMace var1 = f_u;
      return var1 != null
         && var1.isActive()
         && var1.mc.player != null
         && var1.f_ae.get()
         && var1.f_B.get()
         && var1.f_R.get()
         && (!var1.f_af.get() || var1.C())
         && var1.l(var0)
         && var1.x(var0) >= 0;
   }

   @com.duelsenjoyer.client.event.EventHandler(priority = -10)
   private void b(com.duelsenjoyer.client.event.TickEvent.Pre var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null && this.f_ah.get() && this.f_ae.get() && this.f_B.get()) {
         Vec3 var3 = var2.getEyePosition();
         double var4 = var2.entityInteractionRange() + 3.0;
         double var6 = Math.min(this.f_ag.get(), var4 - 0.05);
         long var8 = Math.max(0L, 10L - (long)Math.ceil(this.N() / 50.0) - 1L);
         Player var10 = null;
         double var11 = 1.7976931348623157E308;

         for (Player var14 : this.mc.level.players()) {
            if (var14 != var2) {
               double var15 = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var14, var3, 5);
               if (var15 < 0.0) {
                  this.f_be.remove(var14.getId());
               } else {
                  Long var17 = this.f_be.putIfAbsent(var14.getId(), this.f_al);
                  long var18 = var17 == null ? 0L : this.f_al - var17;
                  if (var18 >= var8
                     && var18 <= var8 + 20L
                     && !(var15 > var6)
                     && this.l(var14)
                     && !(Math.sqrt(var14.getBoundingBox().distanceToSqr(var3)) <= var4 + 0.5)
                     && var15 < var11) {
                     var11 = var15;
                     var10 = var14;
                  }
               }
            }
         }

         if (this.f_be.size() > 64) {
            this.f_be.clear();
         }

         if (var10 != null && this.f_ax != this.f_al && this.mc.gui.screen() == null && !var2.isUsingItem()) {
            boolean var23 = this.C() && this.I() > 1.52;
            int var24 = this.x(var10);
            if (var24 >= 0 && (var23 || !this.f_af.get()) && this.f_al - this.f_bf[this.f_bg] >= 100L) {
               this.f_bf[this.f_bg] = this.f_al;
               this.f_bg = (this.f_bg + 1) % 30;
               boolean var25 = this.f_L.get() != AutoMace.I_g.Normal;
               Player var16 = var10;
               boolean[] var26 = new boolean[1];
               this.f_au = true;

               try {
                  com.duelsenjoyer.client.module.combat.CrystalHelper.a(() -> {
                     if (this.a(var24, var25)) {
                        this.b(var16, false);
                        this.J();
                        var26[0] = true;
                     }
                  });
               } finally {
                  this.f_au = false;
               }

               this.x();
               if (var26[0] && var23) {
                  this.b(true);
               }
            }
         }
      } else {
         if (!this.f_be.isEmpty()) {
            this.f_be.clear();
         }
      }
   }

   @Override
   public void fromJson(JsonObject var1, boolean var2) {
      try {
         JsonObject var3 = var1.has("settings") && var1.get("settings").isJsonObject() ? var1.getAsJsonObject("settings") : null;
         if (var3 != null && var3.has("riptide-reach") && var3.get("riptide-reach").getAsDouble() > 3.0) {
            var3.addProperty("riptide-reach", 2.9);
         }

         if (var3 != null && var3.has("range") && var3.get("range").getAsDouble() > 4.0) {
            var3.addProperty("range", 2.9);
         }

         if (var3 != null && var3.has("drain-cps") && var3.get("drain-cps").getAsInt() <= 20) {
            var3.addProperty("drain-cps", 200);
         }

         if (var3 != null && var3.has("trident-range") && !var3.has("riptide-reach")) {
            double var4 = var3.get("trident-range").getAsDouble();
            if (Math.abs(var4 - 3.0) > 1.0E-6) {
               var3.addProperty("riptide-reach", Math.max(2.0, Math.min(2.9, var4)));
            }
         }
      } catch (RuntimeException var6) {
      }

      super.fromJson(var1, var2);
   }

   private double n(LivingEntity var1) {
      AutoMace.I_h var2 = this.f_aI.get(var1.getId());
      return var2 == null ? 0.0 : var2.f_b.length();
   }

   private double o(LivingEntity var1) {
      double var2 = Math.min(3.05, this.mc.player.entityInteractionRange() + 3.0);
      if (this.m(var1)) {
         double var6 = Math.min(this.f_ag.get(), var2 - 0.05);
         return com.duelsenjoyer.client.util.PlayerMotionUtil.d(var1) ? var6 : Math.min(var6, this.f_C.get());
      }

      double var4 = 0.05;
      if (this.f_ai.get()) {
         var4 += this.m(var1) ? 0.2 : Math.min(0.3, 0.05 + 0.25 * this.n(var1));
      }

      return Math.min(this.L(), this.mc.player.entityInteractionRange() + 3.0 - 0.05) - var4;
   }

   private boolean K() {
      return com.duelsenjoyer.client.module.combat.ExtendedReach.a() && WeaponUtil.a(this.mc.player.getInventory().getItem(InventoryUtil.e()));
   }

   private double L() {
      return this.f_D.get() ? this.f_E.get() : Math.min(this.f_C.get(), this.K() ? 4.0 : 3.0);
   }

   private double p(LivingEntity var1) {
      double var2 = this.mc.player.entityInteractionRange() + 3.0;
      double var4 = this.f_D.get() ? var2 : (this.K() ? 4.0 : 3.0);
      return Math.min(this.L(), Math.min(var4, var2) - 0.05);
   }

   private double a(LivingEntity var1, Vec3 var2, double var3, double var5) {
      if (var3 <= var5) {
         return var3;
      } else if (!this.f_ai.get()) {
         InterpolationHandler var11 = var1.getInterpolation();
         return var11 == null
            ? var3
            : Math.min(var3, Math.sqrt(var1.getDimensions(var1.getPose()).makeBoundingBox(com.duelsenjoyer.client.util.EntityUtil.a((Entity)var1)).distanceToSqr(var2)));
      } else {
         double var7 = this.r(var1);
         double var9 = Math.min(var3, Math.sqrt(this.b(var1, Math.max(0.0, var7 - 0.5)).distanceToSqr(var2)));
         return var9 <= var5 ? var9 : Math.min(var9, Math.sqrt(this.b(var1, var7 + 0.5).distanceToSqr(var2)));
      }
   }

   private float[] b(Vec3 var1, Vec3 var2) {
      double var3 = var2.x - var1.x;
      double var5 = var2.y - var1.y;
      double var7 = var2.z - var1.z;
      float var9 = this.mc.player.getYRot();
      float var10 = var9 + Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F - var9);
      float var11 = Mth.clamp((float)(-Math.toDegrees(Math.atan2(var5, Math.sqrt(var3 * var3 + var7 * var7)))), -90.0F, 90.0F);
      return new float[]{var10, var11};
   }

   private Vec3 q(LivingEntity var1) {
      if (this.f_ai.get()) {
         InterpolationHandler var2 = var1.getInterpolation();
         if (var2 != null) {
            return com.duelsenjoyer.client.util.EntityUtil.a((Entity)var1);
         }
      }

      return var1.position();
   }

   private void M() {
      for (Entity var2 : this.mc.level.entitiesForRendering()) {
         if (var2 instanceof LivingEntity var3 && var2 != this.mc.player && var2.distanceToSqr(this.mc.player) < 4096.0) {
            Vec3 var4 = this.q(var3);
            AutoMace.I_h var5 = this.f_aI.get(var2.getId());
            if (var5 == null) {
               this.f_aI.put(var2.getId(), new AutoMace.I_h(var4, this.f_al));
            } else {
               var5.f_d = this.f_al;
               if (var4.distanceToSqr(var5.f_a) > 1.0E-8) {
                  long var6 = Math.max(1L, this.f_al - var5.f_c);
                  Vec3 var8 = var4.subtract(var5.f_a);
                  if (!this.m(var3)) {
                     var6 = this.a(var3, var5, var8, var6);
                  }

                  var5.f_b = var8.lengthSqr() > 100.0 ? Vec3.ZERO : var8.scale(1.0 / var6);
                  var5.f_a = var4;
                  var5.f_c = this.f_al;
               } else if (this.f_al - var5.f_c > 3L) {
                  var5.f_b = Vec3.ZERO;
               }
            }
         }
      }

      this.f_aI.values().removeIf(var1 -> this.f_al - var1.f_d > 40L);
   }

   private long a(LivingEntity var1, AutoMace.I_h var2, Vec3 var3, long var4) {
      long var6 = Math.max(1, var1.getType().updateInterval());
      if (var4 < var6 && !(var2.f_b.lengthSqr() < 1.0E-6)) {
         double var8 = var3.scale(1.0 / var4).subtract(var2.f_b).horizontalDistanceSqr();
         double var10 = var3.scale(1.0 / (var4 + 1L)).subtract(var2.f_b).horizontalDistanceSqr();
         return var10 < var8 ? var4 + 1L : var4;
      } else {
         return Math.min(var4, var6);
      }
   }

   private void a(long var1) {
      long var3 = System.nanoTime();
      if (this.f_aF >= 0L) {
         long var5 = var1 - this.f_aF;
         double var7 = (var3 - this.f_aG) / 1.0E9;
         if (var5 > 0L && var7 > 0.25 && var7 < 10.0) {
            double var9 = Math.min(20.0, var5 / var7);
            this.f_aH = this.f_aH * 0.7 + var9 * 0.3;
         }
      }

      this.f_aF = var1;
      this.f_aG = var3;
   }

   private double N() {
      if (this.mc.getConnection() != null && this.mc.player != null) {
         PlayerInfo var1 = this.mc.getConnection().getPlayerInfo(this.mc.player.getUUID());
         int var2 = var1 == null ? 0 : Math.max(0, var1.getLatency());
         return var2 + this.f_ak;
      } else {
         return 0.0;
      }
   }

   private double O() {
      return 1000.0 / Math.max(1.0, Math.min(20.0, this.f_aH));
   }

   private double P() {
      return this.f_ai.get() ? this.N() : 0.0;
   }

   private double r(LivingEntity var1) {
      if (!this.f_ai.get()) {
         return 0.0;
      }

      AutoMace.I_h var2 = this.f_aI.get(var1.getId());
      double var3 = var2 == null ? 0.0 : Math.min(4L, this.f_al - var2.f_c);
      return var3 + this.N() / 50.0 + 0.5 * this.O() / 50.0;
   }

   private AABB b(LivingEntity var1, double var2) {
      Vec3 var4 = this.q(var1);
      AutoMace.I_h var5 = this.f_aI.get(var1.getId());
      Vec3 var6 = var5 == null ? Vec3.ZERO : var5.f_b;
      EntityDimensions var7 = this.m(var1) ? var1.getDimensions(Pose.SPIN_ATTACK) : var1.getDimensions(var1.getPose());
      if (!(var2 <= 0.0) && (var5 == null || this.f_al - var5.f_c <= 3L || !(var6.lengthSqr() < 1.0E-10))) {
         boolean var8 = !var1.onGround()
            && !var1.isFallFlying()
            && !var1.isInWater()
            && !var1.isPassenger()
            && !var1.onClimbable()
            && !var1.hasEffect(MobEffects.LEVITATION);
         boolean var9 = var1.onGround();
         double var10 = var1.hasEffect(MobEffects.SLOW_FALLING) ? 0.01 : 0.08;
         int var12 = (int)Math.floor(var2);
         double var13 = var2 - var12;
         Vec3 var15 = var4;
         Vec3 var16 = var6;

         for (int var17 = 0; var17 <= var12; var17++) {
            double var18 = var17 == var12 ? var13 : 1.0;
            if (var18 <= 0.0) {
               break;
            }

            if (var8) {
               var16 = new Vec3(var16.x * 0.91, (var16.y - var10) * 0.98, var16.z * 0.91);
            } else if (var9) {
               var16 = new Vec3(var16.x, 0.0, var16.z);
            }

            Vec3 var20 = var16.scale(var18);
            Vec3 var21 = Entity.collideBoundingBox(var1, var20, var7.makeBoundingBox(var15), this.mc.level, List.of());
            if (var21.y != var20.y) {
               var16 = new Vec3(var16.x, 0.0, var16.z);
               var8 = false;
               var9 = true;
            }

            if (var21.x != var20.x) {
               var16 = new Vec3(0.0, var16.y, var16.z);
            }

            if (var21.z != var20.z) {
               var16 = new Vec3(var16.x, var16.y, 0.0);
            }

            var15 = var15.add(var21);
         }

         return var7.makeBoundingBox(var15);
      } else {
         return var7.makeBoundingBox(var4);
      }
   }

   private Vec3 b(AABB var1, Vec3 var2) {
      return new Vec3(Mth.clamp(var2.x, var1.minX, var1.maxX), Mth.clamp(var2.y, var1.minY, var1.maxY), Mth.clamp(var2.z, var1.minZ, var1.maxZ));
   }

   private Vec3 e(LivingEntity var1, Vec3 var2) {
      AABB var3 = this.d(var1, var2);
      return this.m(var1) ? var3.getCenter() : this.b(var3.deflate(0.15), var2);
   }

   private double s(LivingEntity var1) {
      Vec3 var2 = this.mc.player.getEyePosition().add(RotationUtil.b());
      return Math.sqrt(this.b(var1, this.r(var1) + 1.0).distanceToSqr(var2));
   }

   private boolean t(LivingEntity var1) {
      if (this.m(var1) || this.n(var1) > 0.35 || this.R() || this.Q()) {
         return false;
      } else {
         return var1.isUsingItem() && var1.getUseItem().has(DataComponents.BLOCKS_ATTACKS) && !this.h(var1) ? false : this.s(var1) <= this.o(var1) - 0.3;
      }
   }

   private boolean Q() {
      LocalPlayer var1 = this.mc.player;
      Vec3 var2 = var1.getDeltaMovement();
      return this.a(var1.getBoundingBox().move(var2).inflate(0.06, 0.0, 0.06));
   }

   private boolean u(LivingEntity var1) {
      return this.e(1) <= 1 ? false : this.s(var1) <= this.o(var1) - 0.1;
   }

   private boolean b(Vec3 var1) {
      return this.a(this.mc.player.getEyePosition(), var1, null);
   }

   private boolean a(Vec3 var1, Vec3 var2, AABB var3) {
      if (this.mc.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, this.mc.player)).getType() != Type.MISS) {
         return false;
      }

      if (this.f_ab.get()) {
         return true;
      }

      double var4 = var1.distanceTo(var2);
      int var6 = Math.max(1, (int)Math.ceil(var4 / 0.25));
      MutableBlockPos var7 = new MutableBlockPos();

      for (int var8 = 1; var8 < var6; var8++) {
         Vec3 var9 = var1.lerp(var2, (double)var8 / var6);
         var7.set(var9.x, var9.y, var9.z);
         if (this.mc.level.getBlockState(var7).is(Blocks.COBWEB)
            && (var3 == null || !var3.intersects(var7.getX(), var7.getY(), var7.getZ(), var7.getX() + 1.0, var7.getY() + 1.0, var7.getZ() + 1.0))) {
            return false;
         }
      }

      return true;
   }

   private boolean R() {
      return this.e(2) <= 2;
   }

   private int e(int var1) {
      LocalPlayer var2 = this.mc.player;
      AABB var3 = var2.getBoundingBox();
      Vec3 var4 = var2.getDeltaMovement();
      double var5 = var2.hasEffect(MobEffects.SLOW_FALLING) ? 0.01 : 0.08;

      for (int var7 = 1; var7 <= var1; var7++) {
         if (!this.mc.level.noCollision(var2, var3.move(0.0, var4.y, 0.0))) {
            return var7;
         }

         AABB var8 = var3.move(var4);
         if (this.a(var8)) {
            return var7;
         }

         var3 = var8;
         var4 = new Vec3(var4.x * 0.91, (var4.y - var5) * 0.98, var4.z * 0.91);
      }

      return var1 + 1;
   }

   private boolean a(AABB var1) {
      int var2 = Mth.floor(var1.minX);
      int var3 = Mth.floor(var1.minY);
      int var4 = Mth.floor(var1.minZ);
      int var5 = Mth.floor(var1.maxX);
      int var6 = Mth.floor(var1.maxY);
      int var7 = Mth.floor(var1.maxZ);
      MutableBlockPos var8 = new MutableBlockPos();

      for (int var9 = var2; var9 <= var5; var9++) {
         for (int var10 = var3; var10 <= var6; var10++) {
            int var11 = var4;

            while (var11 <= var7) {
               var8.set(var9, var10, var11);
               BlockState var12 = this.mc.level.getBlockState(var8);
               if (!var12.is(Blocks.COBWEB) && !var12.is(Blocks.POWDER_SNOW) && !var12.is(Blocks.SWEET_BERRY_BUSH) && !var12.is(BlockTags.CLIMBABLE)) {
                  if (!var12.getFluidState().is(FluidTags.WATER) && !var12.getFluidState().is(FluidTags.LAVA)) {
                     var11++;
                     continue;
                  }

                  return true;
               }

               return true;
            }
         }
      }

      return false;
   }

   private boolean v(LivingEntity var1) {
      int var2 = var1.hurtTime;
      if (var2 <= 0) {
         return false;
      }

      double var3 = this.P() + (10 - var2) * 50.0;
      return var3 < 10.0 * this.O();
   }

   private AutoMace.I_f w(LivingEntity var1) {
      if (!var1.isUsingItem()) {
         return AutoMace.I_f.NONE;
      } else {
         BlocksAttacks var2 = (BlocksAttacks)var1.getUseItem().get(DataComponents.BLOCKS_ATTACKS);
         if (var2 == null) {
            return AutoMace.I_f.NONE;
         } else {
            double var3 = (var1.getTicksUsingItem() * 50.0 + this.P()) / this.O();
            double var5 = var2.blockDelayTicks();
            if (var3 + 1.0 < var5) {
               return AutoMace.I_f.NONE;
            } else {
               double var7 = this.f(var1, this.mc.player.position());
               if (var7 > 112.0) {
                  return AutoMace.I_f.NONE;
               } else if (var1.getId() == this.f_aS && this.f_al - this.f_aT <= 10L) {
                  return AutoMace.I_f.SURE;
               } else {
                  return var7 <= 68.0 && var3 >= var5 + 1.0 ? AutoMace.I_f.SURE : AutoMace.I_f.MAYBE;
               }
            }
         }
      }
   }

   private double f(LivingEntity var1, Vec3 var2) {
      double var3 = Math.toRadians(var1.getYHeadRot());
      Vec3 var5 = new Vec3(-Math.sin(var3), 0.0, Math.cos(var3));
      Vec3 var6 = var2.subtract(this.q(var1));
      Vec3 var7 = new Vec3(var6.x, 0.0, var6.z).normalize();
      return Math.toDegrees(Math.acos(Mth.clamp(var7.dot(var5), -1.0, 1.0)));
   }

   private int S() {
      LocalPlayer var1 = this.mc.player;
      int var2 = var1.getInventory().getSelectedSlot();
      if (var1.getInventory().getItem(var2).is(ItemTags.AXES)) {
         return var2;
      }

      for (int var3 = 0; var3 <= 8; var3++) {
         if (var1.getInventory().getItem(var3).is(ItemTags.AXES)) {
            return var3;
         }
      }

      return -1;
   }

   private int x(LivingEntity var1) {
      LocalPlayer var2 = this.mc.player;
      int var3 = this.G() ? 35 : 8;
      AutoMace.I_c var4 = this.f_M.get();
      double var5 = Math.max(1.5, this.B());
      int var7 = -1;
      double var8 = -1.0;
      int var10 = var2.getInventory().getSelectedSlot();

      for (int var11 = 0; var11 <= var3; var11++) {
         ItemStack var12 = var2.getInventory().getItem(var11);
         if (!var12.isEmpty() && var12.is(Items.MACE)) {
            double var13 = switch (var4) {
               case Auto -> this.a(var12, var1, var5);
               case Density -> a(var12, "density") * 10.0 + a(var12, "breach");
               case Breach -> a(var12, "breach") * 10.0 + a(var12, "density");
            };
            var13 += var11 == var10 ? 0.002 : (var11 <= 8 ? 0.001 : 0.0);
            if (var13 > var8) {
               var8 = var13;
               var7 = var11;
            }
         }
      }

      return var7;
   }

   private double a(ItemStack var1, LivingEntity var2, double var3) {
      double var5 = 6.0 + a(var3) + 0.5 * a(var1, "density") * var3;
      double[] var7 = y(var2);
      double var8 = 2.0 + var7[1] / 4.0;
      double var10 = Mth.clamp(var7[0] - var5 / var8, var7[0] * 0.2, 20.0) / 25.0;
      double var12 = Mth.clamp(var10 - 0.15 * a(var1, "breach"), 0.0, 1.0);
      return var5 * (1.0 - var12);
   }

   private static double a(double var0) {
      return var0 <= 3.0 ? 4.0 * var0 : (var0 <= 8.0 ? 12.0 + 2.0 * (var0 - 3.0) : 22.0 + (var0 - 8.0));
   }

   private static double[] y(LivingEntity var0) {
      double var1 = 0.0;
      double var3 = 0.0;
      EquipmentSlot[] var5 = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

      for (EquipmentSlot var9 : var5) {
         ItemStack var10 = var0.getItemBySlot(var9);
         if (!var10.isEmpty()) {
            ItemAttributeModifiers var11 = (ItemAttributeModifiers)var10.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);

            for (Entry var13 : var11.modifiers()) {
               if (var13.modifier().operation() == Operation.ADD_VALUE) {
                  if (var13.attribute().equals(Attributes.ARMOR)) {
                     var1 += var13.modifier().amount();
                  } else if (var13.attribute().equals(Attributes.ARMOR_TOUGHNESS)) {
                     var3 += var13.modifier().amount();
                  }
               }
            }
         }
      }

      try {
         var1 = Math.max(var1, var0.getAttributeValue(Attributes.ARMOR));
         var3 = Math.max(var3, var0.getAttributeValue(Attributes.ARMOR_TOUGHNESS));
      } catch (RuntimeException var14) {
      }

      return new double[]{var1, var3};
   }

   private static int a(ItemStack var0, String var1) {
      ItemEnchantments var2 = (ItemEnchantments)var0.get(DataComponents.ENCHANTMENTS);
      if (var2 != null && !var2.isEmpty()) {
         for (Holder<net.minecraft.world.item.enchantment.Enchantment> var4 : var2.keySet()) {
            String var5 = var4.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("");
            if (var5.equals(var1)) {
               return var2.getLevel(var4);
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   private enum I_a {
      SMASH,
      STUN_SLAM,
      WAIT;
   }

   public enum I_b {
      MaxDamage("Max Damage"),
      Earliest("Earliest");

      private final String display;

      I_b(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_c {
      Auto,
      Density,
      Breach;
   }

   public enum I_d {
      Axe,
      Charged,
      Off;
   }

   private static final class I_e {
      final AutoMace.I_a f_a;
      final int f_b;
      final int f_c;
      final boolean f_d;
      final double f_e;

      I_e(AutoMace.I_a var1, int var2, int var3, boolean var4, double var5) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
         this.f_e = var5;
      }
   }

   private enum I_f {
      NONE,
      MAYBE,
      SURE;
   }

   public enum I_g {
      Silent,
      Normal,
      Inventory;
   }

   private static final class I_h {
      Vec3 f_a;
      Vec3 f_b = Vec3.ZERO;
      long f_c;
      long f_d;

      I_h(Vec3 var1, long var2) {
         this.f_a = var1;
         this.f_c = var2;
         this.f_d = var2;
      }
   }

   public enum I_i {
      Toggle,
      Hold;
   }
}
