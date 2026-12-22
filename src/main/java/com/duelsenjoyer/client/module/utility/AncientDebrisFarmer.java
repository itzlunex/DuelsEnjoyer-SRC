package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.Render3DUtil;
import com.duelsenjoyer.client.util.RotationUtil;
import com.duelsenjoyer.client.util.CombatTimingUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import com.duelsenjoyer.client.mixin.ClientPlayerInteractionManagerAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class AncientDebrisFarmer extends com.duelsenjoyer.client.module.Module {
   private static AncientDebrisFarmer f_m;
   private static final int f_n = -42418;
   private static final int f_o = -9640549;
   private final com.duelsenjoyer.client.setting.SettingGroup f_p = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<AncientDebrisFarmer.I_d> f_q = this.f_p
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mode"))
                  .description(
                     "Legit: digs branch tunnels in random directions and only mines debris a player could really see (max 3 blocks away, max 3 blocks in between). Unlegit: knows every debris in the loaded chunks and digs straight to it."
                  ))
               .defaultValue(AncientDebrisFarmer.I_d.Legit))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("mining-y")
            .title("Mining Height (Y)")
            .description(
               "Feet height of the tunnels (the tunnel is 2 high). Recommended: 15. Ancient debris is most common around Y 13-17 (peak near 16), so at Y 15 the tunnel and the blocks next to it cover the richest band. If you start higher or lower it digs there first."
            )
            .defaultValue(Integer.valueOf(15))
            .range(8, 22)
            .sliderRange(8, 22)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tunnel-height")
            .title("Tunnel Height")
            .description(
               "Height of the straight tunnels. A taller tunnel shows more rock per block walked, so it finds more debris per minute (4 high: about a third more than 2 high), but the pickaxe wears faster. Only used when your pickaxe mines netherrack instantly (Efficiency II or more, or Haste); otherwise the tunnel stays 2 high, because then every extra block costs a full break."
            )
            .defaultValue(Integer.valueOf(4))
            .range(2, 4)
            .sliderRange(2, 4)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-distance")
            .description("Stops once it is this many blocks away from where it started (0 = no limit).")
            .defaultValue(Integer.valueOf(0))
            .range(0, 10000)
            .sliderRange(0, 1000)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("avoid-mined")
            .title("Avoid Mined Areas")
            .description(
               "Treats tunnels other players dug at your height (air with a tunnel shape; below the lava sea there are no natural air caves) as already searched and heads into untouched netherrack instead."
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-path").description("Draws the planned path, the block being mined and the debris it goes for.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_w = this.settings.createGroup("Legit");
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x = this.f_w
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("sight-range")
            .title("Sight Range")
            .description("Debris is only noticed this close to you (blocks, max 3). Further away it is ignored, like a player who does not see it.")
            .defaultValue(Integer.valueOf(3))
            .range(1, 3)
            .sliderRange(1, 3)
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::b)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_y = this.f_w
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-blocks-between")
            .title("Max Blocks In Between")
            .description("Goes for noticed debris only when at most this many blocks are between you and it (max 3). It also needs a visible face (touching air).")
            .defaultValue(Integer.valueOf(3))
            .range(0, 3)
            .sliderRange(0, 3)
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::b)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_z = this.f_w
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("branch-length")
            .title("Tunnel Length")
            .description("Length of each straight tunnel piece before it turns (random inside the span, now and then a short jog).")
            .defaultValue(24.0, 48.0)
            .range(4.0, 64.0)
            .sliderRange(4.0, 48.0)
            .decimalPlaces(0)
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::b)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_A = this.f_w
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("side-branches")
            .title("Side Branch Chance")
            .description("Chance (%) that a tunnel piece gets a short side branch to the left or right.")
            .defaultValue(Integer.valueOf(15))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible((com.duelsenjoyer.client.setting.Setting.VisibleCondition)this::b)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_B = this.f_w
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("side-branch-length")
            .title("Side Branch Length")
            .description("How far a side branch goes before it comes back to the main tunnel.")
            .defaultValue(4.0, 9.0)
            .range(2.0, 32.0)
            .sliderRange(2.0, 20.0)
            .decimalPlaces(0)
            .visible(() -> this.b() && this.f_A.get() > 0)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_C = this.settings.createGroup("Unlegit");
   private final com.duelsenjoyer.client.setting.Setting<AncientDebrisFarmer.I_b> f_D = this.f_C
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("known-debris"))
                     .description(
                        "Exposed Only: goes for debris that touches air (works on servers with anti-xray, which show fake ore inside solid rock). Everything: every debris block your client knows (singleplayer / servers without anti-xray)."
                     ))
                  .defaultValue(AncientDebrisFarmer.I_b.ExposedOnly))
               .visible(() -> !this.b()))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<String> f_E = this.f_C
      .add(
         new StringSetting.Builder()
            .name("world-seed")
            .title("World Seed")
            .description(
               "The Nether seed of the server (a number or the text used to create the world). With it, every debris position is calculated from the world generation, also the ones anti-xray hides in solid rock, and the bot digs straight to them: by far the highest rate. Empty = off. Only right for worlds generated by vanilla 1.18 or newer."
            )
            .defaultValue("")
            .visible(() -> !this.b())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_F = this.f_C
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("debris-range")
            .description("Known debris within this many blocks is mined before tunnelling on.")
            .defaultValue(Integer.valueOf(24))
            .range(4, 64)
            .sliderRange(4, 48)
            .visible(() -> !this.b())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_G = this.f_C
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tunnel-length")
            .description("Length of each straight tunnel before it shifts sideways and comes back (serpentine strip mine).")
            .defaultValue(Integer.valueOf(32))
            .range(8, 256)
            .sliderRange(8, 96)
            .visible(() -> !this.b())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_H = this.f_C
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tunnel-spacing")
            .description("Distance between parallel tunnels. 3 = two blocks of rock in between, every block gets seen from a tunnel.")
            .defaultValue(Integer.valueOf(3))
            .range(2, 8)
            .sliderRange(2, 8)
            .visible(() -> !this.b())
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_I = this.settings.createGroup("Movement");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J = this.f_I
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("wait-for-server")
            .title("Wait For Server")
            .description(
               "Only steps into a freshly mined block after the server confirmed that block (it already mines the next blocks meanwhile). Off: walks on right away, which is fine on normal servers; it switches itself on for a while after a setback or a block the server put back."
            )
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_K = this.f_I
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("smooth-tunnelling")
            .title("Smooth Tunnelling")
            .description("In straight tunnels it keeps walking and leans into the next block while mining it, instead of stopping in every block.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L = this.f_I
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("sprint")
            .description("Sprints through straight tunnels where the way ahead is already open, like a player holding sprint (about 30% faster, uses a bit more food).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_M = this.f_I
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("watchdog")
            .title("Stuck Watchdog (s)")
            .description(
               "When nothing was mined and no new block reached for this many seconds, it plans again; if that does not help it turns, backs off and starts a new branch (and relocates with RTP if that is on)."
            )
            .defaultValue(Integer.valueOf(8))
            .range(3, 60)
            .sliderRange(3, 30)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_N = this.settings.createGroup("Safety");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("seal-lava")
            .description("Places a block into lava that appears next to you (and walls off mobs) instead of only backing off.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_P = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("seal-blocks")
            .description("Blocks used to seal lava and holes (cheap full blocks).")
            .defaultValue(Items.NETHERRACK, Items.COBBLESTONE, Items.COBBLED_DEEPSLATE, Items.BLACKSTONE, Items.BASALT, Items.STONE, Items.DIRT)
            .filter(var0 -> var0 instanceof BlockItem)
            .visible(this.f_O::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_Q = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("keep-blocks")
            .description("Seal blocks that are never dropped when the inventory is full.")
            .defaultValue(Integer.valueOf(64))
            .range(0, 512)
            .sliderRange(0, 256)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_R = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("eat-hunger")
            .description("Eats when the food bar is at or below this (20 = full).")
            .defaultValue(Integer.valueOf(14))
            .range(1, 19)
            .sliderRange(1, 19)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_S = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("golden-apple-health")
            .description("Eats a golden apple at or below this health (half hearts, absorption counts).")
            .defaultValue(Integer.valueOf(12))
            .range(0, 20)
            .sliderRange(0, 20)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_T = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("retreat-health")
            .description("At or below this health it stops, backs off a few blocks through its own tunnel and heals.")
            .defaultValue(Integer.valueOf(10))
            .range(1, 20)
            .sliderRange(1, 20)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_U = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("resume-health")
            .description("Health at which it goes on after retreating.")
            .defaultValue(Integer.valueOf(18))
            .range(2, 20)
            .sliderRange(2, 20)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_V = this.f_N
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("auto-disconnect").description("Leaves the server when health drops very low (and turns itself off).").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_W = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("disconnect-health")
            .description("Health (half hearts) at or below which it disconnects.")
            .defaultValue(Integer.valueOf(5))
            .range(1, 19)
            .sliderRange(1, 19)
            .visible(this.f_V::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AncientDebrisFarmer.I_c> f_X = this.f_N
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mobs"))
                  .description("Fight: hits hostile mobs that come close. Wall Off: blocks the tunnel towards them. Ignore: does nothing (not recommended)."))
               .defaultValue(AncientDebrisFarmer.I_c.Fight))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_Y = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("mob-range")
            .description("Hostile mobs closer than this (and in sight) interrupt the work.")
            .defaultValue(Integer.valueOf(6))
            .range(3, 16)
            .sliderRange(3, 16)
            .visible(() -> this.f_X.get() != AncientDebrisFarmer.I_c.Ignore)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_Z = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("keep-durability")
            .description("A pickaxe with this little durability left is never used (it stops before it breaks).")
            .defaultValue(Integer.valueOf(30))
            .range(1, 500)
            .sliderRange(1, 200)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aa = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("drop-junk")
            .description("When the inventory is full, throws junk (and surplus seal blocks) behind you. Debris is never dropped.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_ab = this.f_N
      .add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("junk-items")
            .description("Items that may be thrown away when the inventory is full.")
            .defaultValue(
               Items.NETHERRACK,
               Items.GRAVEL,
               Items.FLINT,
               Items.SOUL_SAND,
               Items.SOUL_SOIL,
               Items.MAGMA_BLOCK,
               Items.BASALT,
               Items.BLACKSTONE,
               Items.NETHER_BRICK
            )
            .visible(this.f_aa::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_ac = this.settings.createGroup("Pickaxe Repair");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ad = this.f_ac
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("repair-pickaxe")
            .title("Repair With Mending")
            .description(
               "When a Mending pickaxe gets low it repairs it with XP before going on: throws XP bottles at your feet (pickaxe in hand) and mines nether quartz / nether gold ore it sees (they drop XP). Without Mending it switches to a spare pickaxe and stops before the last one breaks."
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ae = this.f_ac
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("repair-below")
            .title("Repair Below")
            .description("Starts repairing when the pickaxe has this much durability left.")
            .defaultValue(Integer.valueOf(200))
            .range(10, 2000)
            .sliderRange(10, 1000)
            .visible(this.f_ad::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_af = this.f_ac
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("repair-until")
            .title("Repair Until (%)")
            .description("Stops repairing at this much durability (percent of the maximum).")
            .defaultValue(Integer.valueOf(90))
            .range(20, 100)
            .sliderRange(20, 100)
            .visible(this.f_ad::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ag = this.f_ac
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("xp-bottles")
            .title("Use XP Bottles")
            .description("Throws Bottles o' Enchanting from the inventory at your feet (pickaxe stays in the hand) to repair it.")
            .defaultValue(true)
            .visible(this.f_ad::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ah = this.f_ac
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("xp-ores")
            .title("Mine XP Ores")
            .description(
               "While repairing it also mines nether quartz and nether gold ore it can see (same sight rules as debris) with the Mending pickaxe and collects the XP. Not with Silk Touch (no XP)."
            )
            .defaultValue(true)
            .visible(this.f_ad::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_ai = this.settings.createGroup("Relocate");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aj = this.f_ai
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("rtp-when-bad")
            .title("RTP When Area Is Bad")
            .description(
               "Sends the RTP command when the area is bad (heavily mined by others, too much lava, no debris for a while, or stuck), then digs down in a safe staircase to the mining height and goes on. Never while in danger."
            )
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<String> f_ak = this.f_ai
      .add(
         new StringSetting.Builder()
            .name("rtp-command")
            .title("RTP Command")
            .description("Command that teleports you to a random place in the Nether, without the slash.")
            .defaultValue("rtp")
            .visible(this.f_aj::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_al = this.f_ai
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("rtp-no-debris")
            .title("No Debris For (min)")
            .description("Relocates when no debris was found for this many minutes.")
            .defaultValue(Integer.valueOf(10))
            .range(1, 120)
            .sliderRange(1, 60)
            .visible(this.f_aj::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_am = this.f_ai
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("rtp-mined")
            .title("Mined Area (%)")
            .description("Relocates when this much of the rock around you (24 blocks) at your height belongs to other players' tunnels.")
            .defaultValue(Integer.valueOf(20))
            .range(5, 90)
            .sliderRange(5, 60)
            .visible(this.f_aj::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_an = this.f_ai
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("rtp-lava")
            .title("Lava (%)")
            .description("Relocates when this much of the area around you at your height is lava.")
            .defaultValue(Integer.valueOf(35))
            .range(5, 90)
            .sliderRange(5, 80)
            .visible(this.f_aj::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_ao = this.f_ai
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("rtp-cooldown")
            .title("RTP Cooldown (s)")
            .description("Minimum time between two RTP commands (the server's cooldown or more).")
            .defaultValue(Integer.valueOf(300))
            .range(10, 3600)
            .sliderRange(10, 900)
            .visible(this.f_aj::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_ap = this.settings.createGroup("Human");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aq = this.f_ap
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("human-mode")
            .description("Moves like a person: eased, slightly shaky turns, reaction times, small pauses, uneven walking speed and little mistakes (glances around).")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_ar = this.f_ap
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("turn-speed")
            .description("How fast it turns in human mode (degrees per tick, a new value per turn).")
            .defaultValue(9.0, 18.0)
            .range(2.0, 60.0)
            .sliderRange(2.0, 40.0)
            .unit("°")
            .visible(this.f_aq::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_as = this.f_ap
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("reaction-time")
            .description("Wait before it starts on the next block or step.")
            .defaultValue(80.0, 220.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 600.0)
            .unit("ms")
            .visible(this.f_aq::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_at = this.f_ap
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("pause-chance")
            .description("Chance (%) per step to stop for a moment.")
            .defaultValue(Integer.valueOf(3))
            .range(0, 50)
            .sliderRange(0, 20)
            .visible(this.f_aq::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_au = this.f_ap
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("pause-time")
            .description("How long such a pause lasts.")
            .defaultValue(400.0, 1600.0)
            .range(0.0, 10000.0)
            .sliderRange(0.0, 4000.0)
            .unit("ms")
            .visible(this.f_aq::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_av = this.f_ap
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("small-mistakes")
            .description("Now and then looks around, stutters while walking or stands slightly off-centre (never anything unsafe).")
            .defaultValue(true)
            .visible(this.f_aq::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_aw = this.settings.createGroup("Delays");
   private final com.duelsenjoyer.client.setting.RangeSetting f_ax = this.f_aw
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("break-delay")
            .description(
               "Wait after a block broke before the next one is started (0 = none, fastest: with an instant-mining pickaxe even a short wait halves the speed)."
            )
            .defaultValue(0.0, 0.0)
            .range(0.0, 2000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_ay = this.f_aw
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("place-delay")
            .description("Wait between two placed blocks (sealing).")
            .defaultValue(60.0, 140.0)
            .range(0.0, 2000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_az = this.settings.createGroup("HUD");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aA = this.f_az
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hud").description("Small panel with status, debris found, time and danger warnings.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<AncientDebrisFarmer.I_a> f_aB = this.f_az
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("hud-corner"))
                     .description("Screen corner of the panel."))
                  .defaultValue(AncientDebrisFarmer.I_a.TopLeft))
               .visible(this.f_aA::get))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_aC = this.f_az
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("hud-x")
            .title("HUD Offset X")
            .description("Distance from the side of the screen.")
            .defaultValue(Integer.valueOf(4))
            .range(0, 2000)
            .sliderRange(0, 400)
            .visible(this.f_aA::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_aD = this.f_az
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("hud-y")
            .title("HUD Offset Y")
            .description("Distance from the top / bottom of the screen.")
            .defaultValue(Integer.valueOf(60))
            .range(0, 2000)
            .sliderRange(0, 400)
            .visible(this.f_aA::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aE = this.f_az
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("toasts").description("Pop-up notes for debris found and dangers.").defaultValue(true).build());
   private final com.duelsenjoyer.client.util.world.WorldF f_aF = new com.duelsenjoyer.client.util.world.WorldF();
   private final com.duelsenjoyer.client.util.world.WorldD f_aG = new com.duelsenjoyer.client.util.world.WorldD();
   private final com.duelsenjoyer.client.util.world.WorldC f_aH = new com.duelsenjoyer.client.util.world.WorldC(this.f_aF);
   private final com.duelsenjoyer.client.util.pathing.PathingB f_aI = new com.duelsenjoyer.client.util.pathing.PathingB();
   private final com.duelsenjoyer.client.util.world.WorldB f_aJ = new com.duelsenjoyer.client.util.world.WorldB(ThreadLocalRandom.current().nextLong());
   private BlockPos f_aK;
   private int f_aL;
   private int f_aM;
   private final LongOpenHashSet f_aN = new LongOpenHashSet();
   private final LongOpenHashSet f_aO = new LongOpenHashSet();
   private final LongOpenHashSet f_aP = new LongOpenHashSet();
   private final ArrayDeque<BlockPos> f_aQ = new ArrayDeque<>();
   private long f_aR;
   private Level f_aS;
   private long f_aT;
   private String f_aU = "Starting";
   private String f_aV;
   private long f_aW;
   private int f_aX;
   private int f_aY = -1;
   private int f_aZ;
   private boolean f_ba;
   private long f_bb;
   private AncientDebrisFarmer.I_f f_bc = AncientDebrisFarmer.I_f.NONE;
   private BlockPos f_bd;
   private boolean f_be;
   private AncientDebrisFarmer.I_f f_bf;
   private BlockPos f_bg;
   private List<com.duelsenjoyer.client.util.world.WorldC.I_f> f_bh;
   private int f_bi;
   private BlockPos f_bj;
   private double f_bk;
   private long f_bl;
   private int f_bm;
   private int f_bn;
   private BlockPos f_bo;
   private BlockPos f_bp;
   private Direction f_bq;
   private Direction f_br;
   private int f_bs;
   private int f_bt;
   private int f_bu;
   private BlockPos f_bv;
   private Direction f_bw;
   private long f_bx = -1L;
   private BlockPos f_by;
   private long f_bz;
   private Vec3 f_bA = Vec3.ZERO;
   private long f_bB;
   private boolean f_bC;
   private long f_bD;
   private long f_bE;
   private BlockPos f_bF;
   private long f_bG;
   private boolean f_bH;
   private boolean f_bI;
   private boolean f_bJ;
   private boolean f_bK;
   private boolean f_bL;
   private boolean f_bM;
   private boolean f_bN;
   private boolean f_bO;
   private boolean f_bP;
   private boolean f_bQ;
   private boolean f_bR;
   private boolean f_bS;
   private int f_bT = -1;
   private int f_bU = -1;
   private long f_bV;
   private int f_bW;
   private int f_bX = -1;
   private long f_bY;
   private boolean f_bZ;
   private long f_ca;
   private long f_cb;
   private float f_cc;
   private float f_cd;
   private int f_ce;
   private double f_cf;
   private double f_cg;
   private float f_ch = 14.0F;
   private volatile int f_ci = -2147483648;
   private volatile int f_cj = -2147483648;
   private volatile boolean f_ck;
   private int f_cl = -2147483648;
   private int f_cm = -2147483648;
   private long f_cn;
   private long f_co;
   private long f_cp;
   private int f_cq;
   private long f_cr;
   private final Long2IntOpenHashMap f_cs = new Long2IntOpenHashMap();
   private int f_ct;
   private final Long2IntOpenHashMap f_cu = new Long2IntOpenHashMap();
   private final Long2LongOpenHashMap f_cv = new Long2LongOpenHashMap();
   private long f_cw = -1L;
   private long f_cx;
   private int f_cy;
   private int f_cz;
   private final ArrayDeque<Long> f_cA = new ArrayDeque<>();
   private final Reference2DoubleOpenHashMap<BlockState> f_cB = new Reference2DoubleOpenHashMap();
   private int f_cC;
   private int f_cD;
   private final LongOpenHashSet f_cE = new LongOpenHashSet();
   private int f_cF;
   private final Long2IntOpenHashMap f_cG = new Long2IntOpenHashMap();
   private boolean f_cH;
   private boolean f_cI;
   private boolean f_cJ;
   private AncientDebrisFarmer.I_e f_cK = AncientDebrisFarmer.I_e.NONE;
   private long f_cL;
   private long f_cM;
   private long f_cN;
   private Vec3 f_cO;
   private Level f_cP;
   private long f_cQ;
   private long f_cR;
   private String f_cS;
   private int f_cT;
   private boolean f_cU;
   private long f_cV;
   private long f_cW;
   private boolean f_cX;
   private static final Direction[] f_cY = new Direction[]{Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
   private int f_cZ;
   private int f_da;
   private final MutableBlockPos f_db = new MutableBlockPos();
   private final com.duelsenjoyer.client.util.world.WorldA.I_b f_dc = (var1, var2, var3) -> {
      BlockState var4 = this.f_aF.a(var1, var2, var3);
      if (var4 == null) {
         return 3;
      } else if (!var4.getFluidState().isEmpty()) {
         return 2;
      } else {
         return com.duelsenjoyer.client.util.world.WorldF.a(var4, this.mc.level, this.f_db.set(var1, var2, var3)) ? 1 : 0;
      }
   };
   private double f_dd;
   private double f_de;
   private final com.duelsenjoyer.client.util.world.WorldG.I_a f_df = new com.duelsenjoyer.client.util.world.WorldG.I_a() {
      private final MutableBlockPos f_b = new MutableBlockPos();

      @Override
      public boolean a(int var1, int var2, int var3) {
         BlockState var4 = AncientDebrisFarmer.this.f_aF.a(var1, var2, var3);
         return var4 == null || !var4.getCollisionShape(AncientDebrisFarmer.this.mc.level, this.f_b.set(var1, var2, var3)).isEmpty();
      }

      @Override
      public boolean b(int var1, int var2, int var3) {
         BlockState var4 = AncientDebrisFarmer.this.f_aF.a(var1, var2, var3);
         return var4 != null && !var4.isSolidRender();
      }
   };
   private long f_dg = -1000L;
   private int f_dh;
   private BlockPos f_di;
   private long f_dj;
   private int f_dk;

   public AncientDebrisFarmer() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "ancient-debris-farmer",
         "Auto Debris Farmer",
         "Bot that mines ancient debris in the Nether. Stand in the Nether with a diamond or netherite pickaxe, food and some netherrack, pick Legit or Unlegit and turn it on: it digs tunnels at the set height (Y 15 recommended) and mines the debris it finds. Avoids lava, falls and mobs, eats, manages pickaxes and the inventory. Keeps working while you are tabbed out (Tabout)."
      );
      f_m = this;
      this.f_aI.f_a = 20.0F;
      this.f_cu.defaultReturnValue(-2147483648);
      this.f_cB.defaultReturnValue(0.0 / 0.0);
      this.f_aJ.f_l = (var1, var2) -> this.f_u.get() && com.duelsenjoyer.client.util.world.WorldA.a(this.f_dc, var1, this.f_cF, var2, 1);
      this.f_aJ.f_m = (var1, var2) -> this.f_aH.b(var1, this.f_cF, var2);
   }

   private boolean b() {
      return this.f_q.get() == AncientDebrisFarmer.I_d.Legit;
   }

   @Override
   public void onActivate() {
      this.f_aT = System.currentTimeMillis();
      this.f_aX = 0;
      this.f_aY = -1;
      this.f_aZ = 0;
      this.f_bb = 0L;
      this.f_aV = null;
      this.f_aU = "Starting";
      this.f_aS = null;
      this.f_cp = this.f_aR;
      this.f_cq = 0;
      this.f_cs.clear();
      this.f_ct = 0;
      this.f_cn = 0L;
      this.f_co = 0L;
      this.f_ck = false;
      this.f_cz = 0;
      this.f_cA.clear();
      this.f_cK = AncientDebrisFarmer.I_e.NONE;
      this.f_cT = 0;
      this.f_cQ = this.f_aT;
      this.f_cS = null;
      this.f_cU = false;
      this.d();
      this.c();
   }

   private void c() {
      LocalPlayer var1 = this.mc.player;
      String var2 = this.b()
         ? com.duelsenjoyer.client.Lang.a(
            "Legit: digs branch tunnels at Y %d and only mines debris it can really see (max %d blocks away).", this.f_r.get(), this.f_x.get()
         )
         : com.duelsenjoyer.client.Lang.a("Unlegit: digs straight to every debris in the loaded chunks, strip-mines at Y %d in between.", this.f_r.get());
      this.a(var2 + " " + com.duelsenjoyer.client.Lang.a("Needs: diamond or netherite pickaxe (spares help), food, netherrack to seal lava."));
      String var3 = null;
      if (var1 != null) {
         if (this.mc.level != null && this.mc.level.dimension() != Level.NETHER) {
            var3 = com.duelsenjoyer.client.Lang.a("Go to the Nether, it starts there");
         } else if (this.c(var1, Blocks.ANCIENT_DEBRIS.defaultBlockState()) < 0) {
            var3 = com.duelsenjoyer.client.Lang.a("No diamond or netherite pickaxe in your inventory");
         } else if (this.b(var1, AncientDebrisFarmer::e, false) < 0 && this.b(var1, var0 -> var0.is(Items.GOLDEN_APPLE), false) < 0) {
            var3 = com.duelsenjoyer.client.Lang.a("No food in your inventory");
         } else if (this.f_O.get() && this.H(var1) < 0) {
            var3 = com.duelsenjoyer.client.Lang.a("No blocks to seal lava (netherrack...)");
         }
      }

      if (var3 != null) {
         this.a(var3);
      } else if (var1 != null && this.l(var1) > 1.0) {
         this.a(
            com.duelsenjoyer.client.Lang.a(
               "Tip: your pickaxe does not mine netherrack instantly. Efficiency II or more (or Haste) makes the bot about 4x faster and lets it dig the taller tunnel."
            )
         );
      }

      this.a(
         this.title,
         var3 != null ? var3 : (this.b() ? com.duelsenjoyer.client.Lang.a("Legit") : com.duelsenjoyer.client.Lang.a("Unlegit")) + " · Y " + this.f_r.get(),
         var3 != null ? -42418 : -9640549
      );
   }

   private void d() {
      this.f_aG.c();
      this.f_aO.clear();
      this.f_aP.clear();
      this.f_aQ.clear();
      this.f_aH.a();
      this.f_bc = AncientDebrisFarmer.I_f.NONE;
      this.f_bd = null;
      this.f_bh = null;
      this.f_be = false;
      this.f_bo = null;
      this.f_bp = null;
      this.f_bv = null;
      this.f_by = null;
      this.f_bC = false;
      this.f_bF = null;
      if (this.f_bS) {
         this.f_bT = -1;
         this.B();
      }

      this.f_bS = false;
      this.f_bZ = false;
      this.f_bX = -1;
      this.f_ba = false;
      this.f_bD = 0L;
      this.f_cb = 0L;
      this.f_ce = 0;
      this.f_bn = 0;
      this.f_aJ.a();
      this.f_aK = null;
      this.f_aL = 0;
      this.f_aM = 0;
      this.f_aN.clear();
      this.f_cu.clear();
      this.f_cv.clear();
      this.f_cE.clear();
      this.f_cG.clear();
      this.f_cC = 0;
      this.f_cD = 0;
      this.f_cW = 0L;
      this.f_cX = false;
      this.f_ci = -2147483648;
      this.f_cj = -2147483648;
      this.f_cl = -2147483648;
      this.f_cm = -2147483648;
      this.f_aI.a();
   }

   @Override
   public void onDeactivate() {
      this.f_bv = null;
      if (this.f_bS) {
         this.B();
      }

      this.z();
      CombatTimingUtil.a(this);
      if (this.mc.gameMode != null && this.mc.gameMode.isDestroying()) {
         this.mc.gameMode.stopDestroyBlock();
      }

      this.f_bh = null;
      this.f_aH.a();
      this.f_aI.a();
      this.y();
      this.f_cK = AncientDebrisFarmer.I_e.NONE;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundPlayerActionPacket var2
         && (var2.getAction() == Action.START_DESTROY_BLOCK || var2.getAction() == Action.STOP_DESTROY_BLOCK)) {
         this.f_ci = Math.max(this.f_ci, var2.getSequence());
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundBlockChangedAckPacket var2) {
         this.f_cj = Math.max(this.f_cj, var2.sequence());
      } else if (var1.f_a instanceof ClientboundPlayerPositionPacket var3) {
         LocalPlayer var7 = this.mc.player;
         boolean var5 = this.f_cK != AncientDebrisFarmer.I_e.NONE
            || var7 != null && !var3.relatives().contains(Relative.X) && var3.change().position().distanceToSqr(var7.position()) > 64.0;
         if (!var5) {
            this.f_ck = true;
         }
      }
   }

   private boolean a(com.duelsenjoyer.client.util.world.WorldC.I_f var1) {
      boolean var2 = this.f_J.get() || this.f_aR < this.f_cn;
      if (!var2) {
         return true;
      }

      for (BlockPos var6 : var1.c()) {
         long var7 = var6.asLong();
         int var9 = this.f_cu.get(var7);
         if (var9 != -2147483648 && this.f_cm < var9 && this.f_aR - this.f_cv.get(var7) <= 30L) {
            return false;
         }
      }

      return true;
   }

   private void e() {
      if (this.f_aR - this.f_cp >= 40L) {
         if (this.f_aR - this.f_cr > 1200L) {
            this.f_cr = this.f_aR;
            this.f_cq = 0;
         }

         this.f_cq++;
         this.f_cn = this.f_aR + 600L;
         this.f_co = this.f_aR + 6L + ThreadLocalRandom.current().nextInt(6);
         this.f_bv = null;
         this.f_bh = null;
         this.f_be = false;
         if (this.f_cq >= 5) {
            this.f_co = this.f_aR + 60L;
            this.b(com.duelsenjoyer.client.Lang.a("Server keeps correcting your position (lag?), pausing a moment"));
         } else {
            this.b(com.duelsenjoyer.client.Lang.a("Server corrected your position, going on carefully"));
         }
      }
   }

   private boolean a(BlockPos var1) {
      long var2 = var1.asLong();
      this.f_aN.remove(var2);
      this.f_cZ = 0;
      if (var1.equals(this.f_bF) && this.f_aX > 0) {
         this.f_aX--;
         this.f_bF = null;
      }

      if (this.f_cs.size() > 512) {
         this.f_cs.clear();
      }

      int var4 = this.f_cs.get(var2) + 1;
      this.f_cs.put(var2, var4);
      this.f_cn = this.f_aR + 600L;
      if (var4 >= 3) {
         this.f_aO.add(var2);
         this.f_aP.add(var2);
         this.f_by = null;
         this.b(com.duelsenjoyer.client.Lang.a("Could not break a block, going around"));
         this.w();
         if (++this.f_ct >= 4) {
            this.f_ct = 0;
            this.f_cC = 1073741823;
         }

         return true;
      } else {
         this.b(com.duelsenjoyer.client.Lang.a("Server put a block back, going on carefully"));
         return false;
      }
   }

   public static boolean a() {
      AncientDebrisFarmer var0 = f_m;
      if (var0 != null && var0.isActive()) {
         Minecraft var1 = Minecraft.getInstance();
         LocalPlayer var2 = var1.player;
         if (var2 == null || var1.gameMode == null || var1.level == null || var2.isUsingItem()) {
            return false;
         }

         if (var0.f_bv != null && var0.f_bx == var0.f_aR) {
            if (var1.level.getBlockState(var0.f_bv).isAir()) {
               return true;
            }

            if (var1.gameMode.continueDestroyBlock(var0.f_bv, var0.f_bw)) {
               com.duelsenjoyer.client.util.EntityUtil.a(var2);
            }

            return true;
         } else {
            if (var0.f_cw == var0.f_aR) {
               ClientPlayerInteractionManagerAccessor var3 = (ClientPlayerInteractionManagerAccessor)var1.gameMode;
               int var4 = var3.ismet$getBlockBreakingCooldown();
               if (var4 > 0) {
                  var3.ismet$setBlockBreakingCooldown(var4 - 1);
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.f_aR++;
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         this.f_bH = this.f_bI = this.f_bJ = this.f_bK = this.f_bL = this.f_bM = false;
         if (this.mc.level != this.f_aS) {
            if (this.f_aS != null) {
               this.d();
            }

            this.f_aS = this.mc.level;
         }

         this.f_cm = this.f_cl;
         this.f_cl = this.f_cj;
         if (this.f_aR % 200L == 0L) {
            this.f_aN.clear();
            if (this.f_cu.size() > 256) {
               this.f_cu.clear();
               this.f_cv.clear();
            }
         }

         try {
            this.f_aF.a(this.mc.level);
            this.f_aF.b();
            this.f_cB.clear();
            this.f_aH.b();
            this.f_cJ = false;
            this.f_cH = false;
            if (this.f_ck) {
               this.f_ck = false;
               this.e();
            }

            this.a(var2);
         } finally {
            this.x();
            this.f_aI.e();
         }
      }
   }

   private void a(LocalPlayer var1) {
      if (!var1.isDeadOrDying() && !(var1.getHealth() <= 0.0F)) {
         if (this.f_ba) {
            this.f_ba = false;
            this.f_bo = null;
            this.f_aQ.clear();
         }

         if (!this.w(var1)) {
            if (this.mc.level.dimension() != Level.NETHER) {
               this.f_aU = "Not in the Nether";
               this.f_bv = null;
               this.f_aI.a();
            } else if (!var1.isCreative() && !var1.isSpectator()) {
               if (this.f_bo == null) {
                  this.c(var1);
               }

               this.C(var1);
               if (!this.D(var1)) {
                  if (!this.f_bS || !this.J(var1)) {
                     if (!this.G(var1)) {
                        if (!this.J(var1)) {
                           if (this.mc.gui.screen() != null) {
                              this.f_aU = "Paused (menu open)";
                              this.f_bv = null;
                              this.f_aI.a();
                           } else if (!this.f_bZ || !this.f_be && (this.f_bh == null || this.f_bc != AncientDebrisFarmer.I_f.RETREAT)) {
                              if (!this.I(var1)) {
                                 if (!this.K(var1)) {
                                    if (this.n(var1)) {
                                       if (this.f_bZ || !this.t(var1)) {
                                          if (!this.b()) {
                                             int var2 = this.f_r.get();
                                             this.f_aG.a(com.duelsenjoyer.client.util.world.WorldE.a(this.f_E.get()));
                                             this.f_aG
                                                .a(
                                                   this.mc.level,
                                                   var1.blockPosition(),
                                                   this.f_aR,
                                                   8,
                                                   Math.max(this.mc.level.getMinY() + 5, var2 - 12),
                                                   var2 + 16,
                                                   3,
                                                   20,
                                                   400
                                                );
                                          } else if (this.f_aG.d() > 0) {
                                             this.f_aG.c();
                                          }

                                          if (this.f_bZ) {
                                             this.F(var1);
                                          } else if (this.f_t.get() > 0
                                             && this.f_bp != null
                                             && Math.sqrt(var1.blockPosition().distSqr(this.f_bp)) > this.f_t.get().intValue()) {
                                             this.a(com.duelsenjoyer.client.Lang.a("Reached the maximum distance"));
                                          } else if (!this.b(var1)) {
                                             if (!this.y(var1)) {
                                                if (this.f_aR < this.f_co) {
                                                   this.f_aU = "Waiting for the server";
                                                   this.f_bv = null;
                                                   this.x(var1);
                                                } else {
                                                   this.e(var1);
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              this.F(var1);
                           }
                        }
                     }
                  }
               }
            } else {
               this.f_aU = "Creative / spectator";
               this.f_bv = null;
               this.f_aI.a();
            }
         }
      } else {
         if (!this.f_ba) {
            this.f_ba = true;
            this.a(com.duelsenjoyer.client.Lang.a("You died"), com.duelsenjoyer.client.Lang.a("Stopped until you respawn"), -42418);
         }

         this.f_aU = "Dead";
         this.f_bv = null;
         this.f_bh = null;
         this.f_be = false;
         this.f_aI.a();
      }
   }

   private boolean b(LocalPlayer var1) {
      AABB var2 = var1.getBoundingBox().deflate(0.02);
      int var3 = Mth.floor(var2.minX);
      int var4 = Mth.floor(var2.maxX);
      int var5 = Mth.floor(var2.minY);
      int var6 = Mth.floor(var2.maxY);
      int var7 = Mth.floor(var2.minZ);
      int var8 = Mth.floor(var2.maxZ);

      for (int var9 = var6; var9 >= var5; var9--) {
         for (int var10 = var3; var10 <= var4; var10++) {
            for (int var11 = var7; var11 <= var8; var11++) {
               BlockState var12 = this.f_aF.a(var10, var9, var11);
               if (var12 != null && var12.getFluidState().isEmpty() && !this.f_aF.b(var10, var9, var11)) {
                  BlockPos var13 = new BlockPos(var10, var9, var11);
                  VoxelShape var14 = var12.getCollisionShape(this.mc.level, var13);
                  if (!var14.isEmpty()
                     && var2.intersects(var14.bounds().move(var13))
                     && this.f_aF.a(var12, var10, var9, var11)
                     && this.f_aF.c(var10, var9, var11)) {
                     this.f_aU = "Digging free";
                     this.f_bh = null;
                     this.f_be = false;
                     this.x(var1);
                     this.f(var1, var13);
                     return true;
                  }
               }
            }
         }
      }

      if (this.f_by != null && "Digging free".equals(this.f_aU) && this.f_aF.b(this.f_by.getX(), this.f_by.getY(), this.f_by.getZ())) {
         this.g(this.f_by);
      }

      return false;
   }

   private void c(LocalPlayer var1) {
      this.f_bo = new BlockPos(var1.getBlockX(), this.f_r.get(), var1.getBlockZ());
      this.f_bp = var1.blockPosition();
      this.f_bs = 0;
      this.f_bt = 0;
      this.f_bu = 0;
      this.f_cF = this.b(this.f(var1));
      this.t();
      int var2 = this.a(var1.getBlockX(), var1.getBlockZ(), a(var1.getDirection()));
      this.f_bq = f_cY[var2];
      this.f_br = this.f_bq.getClockWise();
      this.f_aJ.a(var1.getBlockX(), var1.getBlockZ(), var2);
      this.f_aK = null;
      this.f_aL = 0;
   }

   private static int a(Direction var0) {
      return switch (var0) {
         case NORTH -> 0;
         case EAST -> 1;
         case SOUTH -> 2;
         default -> 3;
      };
   }

   private int a(int var1, int var2, int var3) {
      double var4 = this.f_aJ.a(var1, var2, var3, 3) >= 2 ? this.f_aJ.b(var1, var2, var3) : 0.0;
      if (var4 >= 0.6) {
         return var3;
      }

      int var6 = var3;
      double var7 = var4;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = this.f_aJ.a(var1, var2, var9, 3) >= 2 ? this.f_aJ.b(var1, var2, var9) : 0.0;
         if (var10 > var7 + 0.1) {
            var7 = var10;
            var6 = var9;
         }
      }

      return var6;
   }

   private int b(BlockPos var1) {
      return Math.abs(var1.getY() - this.f_r.get()) <= 1 ? var1.getY() : this.f_r.get();
   }

   private boolean c(BlockPos var1) {
      return Math.abs(var1.getY() - this.f_r.get()) > 2;
   }

   private void t() {
      com.duelsenjoyer.client.setting.RangeSetting.Range var1 = this.f_z.get();
      com.duelsenjoyer.client.setting.RangeSetting.Range var2 = this.f_B.get();
      this.f_aJ.f_f = (int)Math.round(var1.min());
      this.f_aJ.f_g = (int)Math.round(var1.max());
      this.f_aJ.f_h = this.f_A.get();
      this.f_aJ.f_i = (int)Math.round(var2.min());
      this.f_aJ.f_j = (int)Math.round(var2.max());
   }

   private BlockPos u() {
      int[] var1 = this.f_aJ.c();
      return new BlockPos(var1[0], this.f_cF, var1[1]);
   }

   private BlockPos a(int var1) {
      int var2 = var1 / 2;
      boolean var3 = var2 % 2 == 0;
      int var4 = var1 % 2 == 0 == var3 ? 0 : this.f_G.get();
      int var5 = var2 * this.f_H.get();
      return this.f_bo.relative(this.f_bq, var4).relative(this.f_br, var5).atY(this.f_r.get());
   }

   private void d(LocalPlayer var1) {
      this.f_bu++;
      this.f_bo = new BlockPos(var1.getBlockX(), this.f_r.get(), var1.getBlockZ());
      this.f_bq = this.f_bu % 2 == 1 ? this.f_br : this.f_bq.getOpposite();
      this.f_br = this.f_bq.getClockWise();
      this.f_bs = 0;
      this.f_bt = 0;
      this.b(com.duelsenjoyer.client.Lang.a("Way blocked, changing direction"));
   }

   private void e(LocalPlayer var1) {
      if (this.f_by != null && this.f_aF.b(this.f_by.getX(), this.f_by.getY(), this.f_by.getZ())) {
         this.g(this.f_by);
      }

      if (++this.f_cC > this.f_M.get() * 20) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("No progress"));
      } else if (this.f_aR < this.f_cW && this.s(var1)) {
         this.f_aU = "Collecting XP";
         this.f_bv = null;
         this.x(var1);
      } else {
         this.u(var1);
         if (this.f_cK == AncientDebrisFarmer.I_e.NONE) {
            if (this.f_be) {
               this.f_aU = "Planning";
               this.x(var1);
               this.h(var1);
            } else {
               if (this.f_bh == null) {
                  this.g(var1);
                  if (this.f_be || this.f_bh == null) {
                     return;
                  }
               }

               this.i(var1);
               if (this.f_bh == null && !this.f_be && this.f_bv == null && !this.f_bZ && !this.f_bH && !this.f_bI && !this.f_bJ && !this.f_bK) {
                  this.g(var1);
                  if (!this.f_be && this.f_bh != null) {
                     this.i(var1);
                  }
               }
            }
         }
      }
   }

   private BlockPos f(LocalPlayer var1) {
      return BlockPos.containing(var1.getX(), var1.getY() + 0.02, var1.getZ());
   }

   private void g(LocalPlayer var1) {
      this.f_bv = null;
      BlockPos var2 = this.f(var1);
      if (!var1.onGround() && !var1.isInWater()) {
         this.x(var1);
      } else {
         this.f_cF = this.b(var2);
         if (this.f_bc == AncientDebrisFarmer.I_f.COLLECT || this.f_bF != null && this.f_aR < this.f_bG) {
            ItemEntity var3 = this.B(var1);
            if (var3 != null) {
               BlockPos var4 = var3.blockPosition();
               if (!var4.equals(var2)) {
                  this.a(AncientDebrisFarmer.I_f.COLLECT, var4, var2, com.duelsenjoyer.client.util.world.WorldC.a(var4, 0), false, 2500);
                  return;
               }
            }

            this.f_bc = AncientDebrisFarmer.I_f.NONE;
            this.f_bF = null;
         }

         BlockPos var7 = this.b() ? this.A(var1) : this.z(var1);
         if (var7 != null && this.d(var7)) {
            var7 = null;
         }

         if (var7 != null) {
            if (this.b() && this.f_aK == null) {
               this.f_aK = var2;
            }

            if (this.b(var1, var7)) {
               this.a(AncientDebrisFarmer.I_f.DEBRIS, var7, new ArrayList<>());
            } else {
               this.a(AncientDebrisFarmer.I_f.DEBRIS, var7, var2, com.duelsenjoyer.client.util.world.WorldC.a(var7), false, this.b() ? 2500 : 6000);
            }
         } else {
            if (this.f_cU && this.f_ah.get() && this.r(var1)) {
               BlockPos var8 = this.a(var1, AncientDebrisFarmer::a, false);
               if (var8 != null && !this.d(var8)) {
                  if (this.b() && this.f_aK == null) {
                     this.f_aK = var2;
                  }

                  if (this.b(var1, var8)) {
                     this.a(AncientDebrisFarmer.I_f.ORE, var8, new ArrayList<>());
                     return;
                  }

                  this.a(AncientDebrisFarmer.I_f.ORE, var8, var2, com.duelsenjoyer.client.util.world.WorldC.a(var8), false, 1500);
                  return;
               }
            }

            if (this.b()) {
               this.a(var1, var2);
            } else if (this.c(var2)) {
               this.a(var1, var2, a(this.f_bq));
            } else {
               BlockPos var9 = this.a(this.f_bs);
               int var5 = Math.abs(var9.getX() - var2.getX()) + Math.abs(var9.getZ() - var2.getZ());
               if (var5 <= 1 && Math.abs(var9.getY() - var2.getY()) <= 1) {
                  this.f_bs++;
                  this.f_bt = 0;
                  var9 = this.a(this.f_bs);
               }

               if (!this.a(var2, var9)) {
                  BlockPos var6 = new BlockPos(
                     var2.getX() + Mth.clamp(var9.getX() - var2.getX(), -8, 8),
                     var2.getY() + Mth.clamp(var9.getY() - var2.getY(), -3, 3),
                     var2.getZ() + Mth.clamp(var9.getZ() - var2.getZ(), -8, 8)
                  );
                  this.a(AncientDebrisFarmer.I_f.EXPLORE, var9, var2, com.duelsenjoyer.client.util.world.WorldC.a(var6, 1), true, 4000);
               }
            }
         }
      }
   }

   private void a(LocalPlayer var1, BlockPos var2) {
      if (!this.f_aJ.b()) {
         this.c(var1);
      }

      if (this.f_aK != null) {
         if (this.f_aK.distManhattan(var2) > 1) {
            this.a(AncientDebrisFarmer.I_f.EXPLORE, this.f_aK, var2, com.duelsenjoyer.client.util.world.WorldC.a(this.f_aK, 0), false, 3000);
            return;
         }

         this.f_aK = null;
      }

      if (this.c(var2)) {
         this.a(var1, var2, this.f_aJ.d());
      } else {
         BlockPos var3 = this.u();

         for (int var4 = 0; var4 < 4 && var3.getX() == var2.getX() && var3.getZ() == var2.getZ(); var4++) {
            this.f_aJ.i();
            var3 = this.u();
         }

         if (!this.a(var2, var3)) {
            int var9 = Mth.clamp(var3.getX() - var2.getX(), -8, 8);
            int var5 = Mth.clamp(var3.getZ() - var2.getZ(), -8, 8);
            int var6 = Mth.clamp(var3.getY() - var2.getY(), -3, 3);
            BlockPos var7 = var2.offset(var9, var6, var5);
            boolean var8 = var7.getX() == var3.getX() && var7.getZ() == var3.getZ() && var7.getY() == var3.getY();
            this.a(AncientDebrisFarmer.I_f.EXPLORE, var3, var2, com.duelsenjoyer.client.util.world.WorldC.a(var7, var8 ? 0 : 1), true, 4000);
         }
      }
   }

   private void a(LocalPlayer var1, BlockPos var2, int var3) {
      int var4 = Mth.clamp(this.f_r.get() - var2.getY(), -6, 6);
      int var5 = Math.max(3, Math.abs(var4));
      BlockPos var6 = var2.offset(com.duelsenjoyer.client.util.world.WorldB.f_a[var3] * var5, var4, com.duelsenjoyer.client.util.world.WorldB.f_b[var3] * var5);
      this.a(AncientDebrisFarmer.I_f.EXPLORE, var6, var2, com.duelsenjoyer.client.util.world.WorldC.a(var6, 1), true, 4000);
      if (this.f_be || this.f_bh != null) {
         this.f_aU = var4 < 0 ? "Digging down to the mining height" : "Digging up to the mining height";
      }
   }

   private boolean a(BlockPos var1, BlockPos var2) {
      int var3 = var2.getX() - var1.getX();
      int var4 = var2.getZ() - var1.getZ();
      if (var3 != 0 != (var4 != 0) && var2.getY() == var1.getY()) {
         int var5 = Math.abs(var3) + Math.abs(var4);
         this.a(AncientDebrisFarmer.I_f.EXPLORE, 0, false);
         List var6 = this.f_aH.a(var1, Integer.signum(var3), Integer.signum(var4), Math.min(var5, 24));
         if (var6.size() < Math.min(var5, 2)) {
            return false;
         }

         this.a(AncientDebrisFarmer.I_f.EXPLORE, var2, var6);
         return true;
      } else {
         return false;
      }
   }

   private void v() {
      if (this.f_bh != null && !this.f_bh.isEmpty() && this.f_bc == AncientDebrisFarmer.I_f.EXPLORE && this.f_aK == null && !this.f_be && this.f_bi >= this.f_bh.size() - 2) {
         com.duelsenjoyer.client.util.world.WorldC.I_f var1 = this.f_bh.get(this.f_bh.size() - 1);
         if (var1.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT) {
            BlockPos var2 = var1.a();
            BlockPos var3 = this.f_bh.size() >= 2 ? this.f_bh.get(this.f_bh.size() - 2).a() : this.f_bj;
            BlockPos var4 = this.b() && this.f_aJ.b() ? this.u() : this.f_bd;
            if (var4 != null && var3 != null && var4.getY() == var2.getY() && var3.getY() == var2.getY()) {
               int var5 = var4.getX() - var2.getX();
               int var6 = var4.getZ() - var2.getZ();
               if (var5 != 0 != (var6 != 0) && Integer.signum(var5) == var2.getX() - var3.getX() && Integer.signum(var6) == var2.getZ() - var3.getZ()) {
                  this.a(AncientDebrisFarmer.I_f.EXPLORE, 0, false);
                  List var7 = this.f_aH.a(var2, Integer.signum(var5), Integer.signum(var6), Math.min(Math.abs(var5) + Math.abs(var6), 12));
                  if (!var7.isEmpty()) {
                     this.f_bh.addAll(var7);
                  }
               }
            }
         }
      }
   }

   private void a(AncientDebrisFarmer.I_f var1, int var2, boolean var3) {
      LocalPlayer var4 = this.mc.player;
      this.f_aH.f_a = this.f_aO;
      this.f_aH.f_b = this.f_r.get();
      this.f_aH.f_c = var1 == AncientDebrisFarmer.I_f.EXPLORE ? 2.0 : 0.5;
      this.f_aH.f_d = this.mc.level.getMinY() + 6;
      this.f_aH.f_e = 118;
      this.f_aH.f_f = var2;
      this.f_aH.f_i = var3;
      this.f_aH.f_h = 2.0 + this.f_ax.get().c() / 50.0 + (this.f_aq.get() ? this.f_as.get().c() / 50.0 : 0.0);
      this.f_aH.f_j = var2x -> this.a(var4, var2x);
      this.f_aH.f_k = this.f_s.get() > 2 && this.l(var4) <= 1.0 ? this.f_s.get() - 2 : 0;
      this.f_aH.f_l = 1.0;
   }

   private void a(AncientDebrisFarmer.I_f var1, BlockPos var2, List<com.duelsenjoyer.client.util.world.WorldC.I_f> var3) {
      this.f_be = false;
      this.f_bh = var3;
      this.f_bi = 0;
      this.f_bj = this.f(this.mc.player);
      this.f_bc = var1;
      this.f_bd = var2;
      this.f_bk = 1.7976931348623157E308;
      this.f_bl = this.f_aR;
      this.f_bm = 0;
      if (var1 == AncientDebrisFarmer.I_f.EXPLORE) {
         this.f_bt = 0;
      }
   }

   private boolean d(BlockPos var1) {
      long var2 = var1.asLong();
      int var4 = this.f_cG.get(var2) + 1;
      this.f_cG.put(var2, var4);
      if (var4 > 6) {
         this.f_aP.add(var2);
         this.f_cG.remove(var2);
         return true;
      } else {
         return false;
      }
   }

   private boolean b(LocalPlayer var1, BlockPos var2) {
      Vec3 var3 = var1.getEyePosition();
      return var3.distanceToSqr(Vec3.atCenterOf(var2)) <= 18.49 && this.f_aF.c(var2.getX(), var2.getY(), var2.getZ()) && this.a(var1, var3, var2);
   }

   private void a(AncientDebrisFarmer.I_f var1, BlockPos var2, BlockPos var3, com.duelsenjoyer.client.util.world.WorldC.I_b var4, boolean var5, int var6) {
      LocalPlayer var7 = this.mc.player;
      this.a(var1, var6, var5);
      this.f_aH.a(var3, var4);
      this.f_be = true;
      this.f_bf = var1;
      this.f_bg = var2;
      this.f_aU = "Planning";
      this.h(var7);
   }

   private void h(LocalPlayer var1) {
      com.duelsenjoyer.client.util.world.WorldC.I_e var2 = this.f_aH.a(1500);
      if (var2 != com.duelsenjoyer.client.util.world.WorldC.I_e.RUNNING) {
         this.f_be = false;
         if (var2 == com.duelsenjoyer.client.util.world.WorldC.I_e.FOUND) {
            this.a(this.f_bf, this.f_bg, this.f_aH.c());
            if (this.f_bh.isEmpty() && this.f_bc == AncientDebrisFarmer.I_f.EXPLORE && this.b()) {
               this.f_bh = null;
               if (this.f_aK != null) {
                  this.f_aK = null;
               } else {
                  this.f_aJ.i();
               }
            }
         } else {
            this.f_bh = null;
            switch (this.f_bf) {
               case DEBRIS:
               case ORE:
                  this.f_aP.add(this.f_bg.asLong());
                  break;
               case COLLECT:
                  this.f_bc = AncientDebrisFarmer.I_f.NONE;
                  this.f_bF = null;
                  break;
               case RETREAT:
                  this.f_bc = AncientDebrisFarmer.I_f.NONE;
                  break;
               default:
                  if (this.b()) {
                     if (this.f_aK != null && this.f_bg.equals(this.f_aK)) {
                        this.f_aK = null;
                        return;
                     }

                     if (++this.f_bt >= 3) {
                        this.f_bt = 0;
                        BlockPos var3 = this.f(var1);
                        this.f_aJ.e(var3.getX(), var3.getZ());
                        if (++this.f_aL >= 12) {
                           this.f_aL = 0;
                           this.a(var1, com.duelsenjoyer.client.Lang.a("No safe way found"));
                        } else {
                           this.b(com.duelsenjoyer.client.Lang.a("Way blocked, changing direction"));
                        }
                     }

                     return;
                  }

                  this.f_bs++;
                  if (++this.f_bt >= 4) {
                     if (this.f_bu >= 8) {
                        this.f_bu = 0;
                        this.a(var1, com.duelsenjoyer.client.Lang.a("No safe way found"));
                     } else {
                        this.d(var1);
                     }
                  }
            }
         }
      }
   }

   private void w() {
      this.f_bh = null;
      this.f_be = false;
      this.f_bv = null;
      if (++this.f_bn >= 40) {
         this.f_bn = 0;
         this.f_cC = 1073741823;
      }
   }

   private void a(LocalPlayer var1, String var2) {
      this.f_cD++;
      this.f_cZ = 0;
      this.f_cC = 0;
      this.f_bv = null;
      this.f_bh = null;
      this.f_be = false;
      this.f_aH.a();
      switch (this.f_cD) {
         case 1:
            this.b(var2 + ": " + com.duelsenjoyer.client.Lang.a("planning again"));
            break;
         case 2:
            this.f_aO.clear();
            this.c(var1, (BlockPos)null);
            this.b(var2 + ": " + com.duelsenjoyer.client.Lang.a("trying another direction"));
            break;
         case 3:
         case 4:
            this.c(var1, this.a(var1, 6));
            this.b(var2 + ": " + com.duelsenjoyer.client.Lang.a("backing off, new branch"));
            break;
         default:
            if (this.b(var1, var2)) {
               return;
            }

            if (this.f_cD >= 8) {
               this.a(com.duelsenjoyer.client.Lang.a("Stuck for too long, stopped"));
               return;
            }

            this.f_aO.clear();
            this.f_aP.clear();
            this.c(var1, this.a(var1, 10));
            this.b(var2 + ": " + com.duelsenjoyer.client.Lang.a("backing off, new branch"));
      }
   }

   private void a(boolean var1) {
      this.f_cC = 0;
      if (var1 && ++this.f_cZ >= 12) {
         this.f_cD = 0;
         this.f_ct = 0;
      }
   }

   private void c(LocalPlayer var1, BlockPos var2) {
      BlockPos var3 = var2 != null ? var2 : this.f(var1);
      if (this.b()) {
         this.f_aK = null;
         if (this.f_aJ.b()) {
            this.f_aJ.f(var3.getX(), var3.getZ());
         }
      } else {
         this.d(var1);
      }
   }

   private BlockPos a(LocalPlayer var1, int var2) {
      BlockPos var3 = this.f(var1);
      BlockPos var4 = null;
      int var5 = 0;
      Iterator var6 = this.f_aQ.descendingIterator();

      while (var6.hasNext() && var5++ < var2) {
         var4 = (BlockPos)var6.next();
      }

      if (var4 != null && !var4.equals(var3)) {
         this.a(AncientDebrisFarmer.I_f.RETREAT, var4, var3, com.duelsenjoyer.client.util.world.WorldC.a(var4, 0), false, 1500);
         return var4;
      } else {
         return null;
      }
   }

   private void i(LocalPlayer var1) {
      if (this.f_bi >= this.f_bh.size()) {
         this.k(var1);
      } else {
         com.duelsenjoyer.client.util.world.WorldC.I_f var2 = this.f_bh.get(this.f_bi);
         BlockPos var3 = this.f(var1);
         BlockPos var4 = this.f_bi == 0 ? this.f_bj : this.f_bh.get(this.f_bi - 1).a();
         if (!var3.equals(var4) && !var3.equals(var2.a()) && var1.onGround()) {
            if (++this.f_bm > 15) {
               this.w();
               return;
            }
         } else {
            this.f_bm = 0;
         }
         this.f_aU = switch (this.f_bc) {
            case DEBRIS -> "Going to debris";
            case COLLECT -> "Picking up debris";
            case RETREAT -> "Retreating";
            default -> "Tunnelling";
         };

         for (BlockPos var8 : var2.c()) {
            BlockState var9 = this.f_aF.a(var8);
            if (a(var2, var8)) {
               if (this.f_aF.b(var8.getX(), var8.getY(), var8.getZ())) {
                  if (var8.equals(this.f_by)) {
                     this.g(var8);
                  }
               } else if (this.a(var1, var9, var8)) {
                  if (this.a(var1, var4, var2)) {
                     this.a(var1, var2.a(), false, true, false);
                  } else {
                     this.x(var1);
                  }

                  this.f(var1, var8);
                  this.d(var1, var8);
                  return;
               }
            } else {
               if (var9 == null) {
                  this.w();
                  return;
               }

               if (com.duelsenjoyer.client.util.world.WorldF.a(var9) || com.duelsenjoyer.client.util.world.WorldF.b(var9) || com.duelsenjoyer.client.util.world.WorldF.c(var9)) {
                  this.f_aO.add(var8.asLong());
                  this.w();
                  return;
               }

               if (!this.f_aF.b(var8.getX(), var8.getY(), var8.getZ())) {
                  if (this.f_aF.c(var8.getX(), var8.getY(), var8.getZ()) && this.f_aF.a(var9, var8.getX(), var8.getY(), var8.getZ())) {
                     if (this.f_aN.contains(var8.asLong()) && this.a(var8)) {
                        return;
                     }

                     if (var1.getEyePosition().distanceToSqr(Vec3.atCenterOf(var8)) > 18.49) {
                        this.a(var1, var4, false, false, true);
                        return;
                     }

                     if (this.a(var1, var4, var2)) {
                        this.a(var1, var2.a(), false, true, false);
                     } else {
                        this.x(var1);
                     }

                     this.f(var1, var8);
                     this.d(var1, var8);
                     return;
                  }

                  this.f_aO.add(var8.asLong());
                  this.b(com.duelsenjoyer.client.Lang.a("Lava behind a block, going around"));
                  this.w();
                  return;
               }

               if (var8.equals(this.f_by)) {
                  this.g(var8);
               }
            }
         }

         this.f_bv = null;
         boolean var13 = this.j(var1);
         if (this.f_bh != null) {
            if (this.a(var2) && !this.e(var2.a())) {
               boolean var14 = this.f_K.get() && (this.b(var4, var2) || this.a(var4, var2));
               if (this.g(var1, var2.a()) || var14 && this.f(var1).equals(var2.a()) && var1.onGround()) {
                  this.e(var1, var2.a());
                  if (this.f_cy == 0 && this.f_bh != null && this.f_bi < this.f_bh.size() && !this.f_be) {
                     this.f_cy++;

                     try {
                        this.i(var1);
                     } finally {
                        this.f_cy--;
                     }
                  }
               } else if (this.a(var1, var2)) {
                  this.f_cJ = var14 && var2.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT && this.f_bc != AncientDebrisFarmer.I_f.RETREAT;
                  this.a(var1, var2.a(), var2.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.ASCEND, var14, !var13 && !this.b(var1, var2));
                  this.f_cJ = false;
               }
            } else {
               this.x(var1);
               if (!var13) {
                  this.b(var1, var2);
               }
            }
         }
      }
   }

   private boolean a(LocalPlayer var1, com.duelsenjoyer.client.util.world.WorldC.I_f var2) {
      double var3 = this.h(var1, var2.a());
      if (var3 < this.f_bk - 0.03) {
         this.f_bk = var3;
         this.f_bl = this.f_aR;
      } else {
         if (this.f_aR - this.f_bl > 50L) {
            this.b(com.duelsenjoyer.client.Lang.a("Stuck, planning again"));
            this.w();
            return false;
         }

         if (this.f_aR - this.f_bl > 20L && var1.onGround()) {
            this.f_bL = true;
         }
      }

      return true;
   }

   private boolean j(LocalPlayer var1) {
      if (this.f_bh != null && !this.f_bZ && this.f_bc != AncientDebrisFarmer.I_f.RETREAT) {
         Vec3 var2 = var1.getEyePosition();

         for (int var3 = this.f_bi + 1; var3 < this.f_bh.size() && var3 <= this.f_bi + 2; var3++) {
            com.duelsenjoyer.client.util.world.WorldC.I_f var4 = this.f_bh.get(var3);

            for (BlockPos var8 : var4.c()) {
               if (!this.f_aF.b(var8.getX(), var8.getY(), var8.getZ())) {
                  BlockState var9 = this.f_aF.a(var8);
                  if (!a(var4, var8)) {
                     if (var9 != null
                        && !com.duelsenjoyer.client.util.world.WorldF.b(var9)
                        && !com.duelsenjoyer.client.util.world.WorldF.c(var9)
                        && !this.f_aO.contains(var8.asLong())
                        && this.f_aF.a(var9, var8.getX(), var8.getY(), var8.getZ())
                        && this.f_aF.c(var8.getX(), var8.getY(), var8.getZ())) {
                        if (!(var2.distanceToSqr(Vec3.atCenterOf(var8)) > 18.49) && this.a(var1, var2, var8)) {
                           if (this.f_aN.contains(var8.asLong()) && this.a(var8)) {
                              return false;
                           }

                           this.f(var1, var8);
                           this.d(var1, var8);
                           return this.f_by != null && this.f_by.equals(var8);
                        }

                        return false;
                     }

                     return false;
                  }

                  if (this.a(var1, var9, var8)) {
                     this.f(var1, var8);
                     this.d(var1, var8);
                     return this.f_by != null && this.f_by.equals(var8);
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean a(com.duelsenjoyer.client.util.world.WorldC.I_f var0, BlockPos var1) {
      return var0.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT && var1.getY() >= var0.a().getY() + 2;
   }

   private boolean a(LocalPlayer var1, BlockState var2, BlockPos var3) {
      if (var2 != null
         && !com.duelsenjoyer.client.util.world.WorldF.b(var2)
         && !com.duelsenjoyer.client.util.world.WorldF.c(var2)
         && !this.f_aO.contains(var3.asLong())
         && this.f_aF.a(var2, var3.getX(), var3.getY(), var3.getZ())
         && this.f_aF.c(var3.getX(), var3.getY(), var3.getZ())
         && !this.f_aF.e(var3.getX(), var3.getY(), var3.getZ())
         && !(this.a(var1, var2) > 1.0)) {
         Vec3 var4 = var1.getEyePosition();
         return var4.distanceToSqr(Vec3.atCenterOf(var3)) <= 18.49 && this.a(var1, var4, var3);
      } else {
         return false;
      }
   }

   private void d(LocalPlayer var1, BlockPos var2) {
      if (this.f_bv != null && this.f_bv.equals(var2) && this.f_bx == this.f_aR && this.f_bh != null) {
         BlockState var3 = this.f_aF.a(var2);
         if (var3 != null && !(this.a(var1, var3) > 1.0) && ((ClientPlayerInteractionManagerAccessor)this.mc.gameMode).ismet$getBlockBreakingCooldown() <= 0) {
            for (int var4 = this.f_bi; var4 < this.f_bh.size() && var4 <= this.f_bi + 2; var4++) {
               com.duelsenjoyer.client.util.world.WorldC.I_f var5 = this.f_bh.get(var4);

               for (BlockPos var9 : var5.c()) {
                  if (!var9.equals(var2) && !this.f_aF.b(var9.getX(), var9.getY(), var9.getZ())) {
                     BlockState var10 = this.f_aF.a(var9);
                     if (var10 != null && (!a(var5, var9) || !com.duelsenjoyer.client.util.world.WorldF.b(var10) && this.f_aF.c(var9.getX(), var9.getY(), var9.getZ()))) {
                        Vec3 var11 = var1.getEyePosition();
                        if (var11.distanceToSqr(Vec3.atCenterOf(var9)) > 18.49) {
                           return;
                        }

                        float[] var12 = RotationUtil.a(var11, this.a(var11, var9));
                        this.a(var1, var12[0], var12[1]);
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private Vec3 a(Vec3 var1, BlockPos var2) {
      Vec3 var3 = Vec3.atCenterOf(var2);
      Direction var4 = Direction.getApproximateNearest(var1.x - var3.x, var1.y - var3.y, var1.z - var3.z);
      return var3.add(var4.getStepX() * 0.5, var4.getStepY() * 0.5, var4.getStepZ() * 0.5);
   }

   private boolean a(LocalPlayer var1, Vec3 var2, BlockPos var3) {
      BlockHitResult var4 = this.mc.level.clip(new ClipContext(var2, Vec3.atCenterOf(var3), Block.OUTLINE, Fluid.NONE, var1));
      return var4 != null && var4.getType() == Type.BLOCK && var4.getBlockPos().equals(var3);
   }

   private boolean a(BlockPos var1, com.duelsenjoyer.client.util.world.WorldC.I_f var2) {
      if (this.f_bi + 1 >= this.f_bh.size() && this.f_bc == AncientDebrisFarmer.I_f.EXPLORE && var2.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT && this.f_aK == null) {
         BlockPos var3 = var2.a();
         BlockPos var4 = this.b() && this.f_aJ.b() ? this.u() : this.f_bd;
         if (var4 != null && var3.getY() == var1.getY() && var4.getY() == var3.getY()) {
            int var5 = var3.getX() - var1.getX();
            int var6 = var3.getZ() - var1.getZ();
            int var7 = var4.getX() - var3.getX();
            int var8 = var4.getZ() - var3.getZ();
            return var5 != 0 ? var8 == 0 && Integer.signum(var7) == var5 : var6 != 0 && var7 == 0 && Integer.signum(var8) == var6;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(LocalPlayer var1, BlockPos var2, com.duelsenjoyer.client.util.world.WorldC.I_f var3) {
      if (this.f_K.get() && var3.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT && var1.onGround() && this.f(var1).equals(var2)) {
         BlockPos var4 = var3.a();
         return var4.getY() == var2.getY() && Math.abs(var4.getX() - var2.getX()) + Math.abs(var4.getZ() - var2.getZ()) == 1
            ? !this.f_aF.b(var4.getX(), var4.getY(), var4.getZ())
            : false;
      } else {
         return false;
      }
   }

   private boolean b(LocalPlayer var1, com.duelsenjoyer.client.util.world.WorldC.I_f var2) {
      Vec3 var3 = var1.getEyePosition();

      for (int var4 = this.f_bi; var4 < this.f_bh.size() && var4 <= this.f_bi + 2; var4++) {
         for (BlockPos var8 : this.f_bh.get(var4).c()) {
            if (!this.f_aF.b(var8.getX(), var8.getY(), var8.getZ())) {
               Vec3 var9 = Vec3.atCenterOf(var8);
               if (var3.distanceToSqr(var9) > 25.0) {
                  return false;
               }

               float[] var10 = RotationUtil.a(var3, var9);
               BlockPos var11 = var2.a();
               double var12 = var11.getX() + 0.5 - var1.getX();
               double var14 = var11.getZ() + 0.5 - var1.getZ();
               float var16 = (float)(Math.toDegrees(Math.atan2(var14, var12)) - 90.0);
               if (var12 * var12 + var14 * var14 > 0.25 && Math.abs(Mth.wrapDegrees(var10[0] - var16)) > 50.0F) {
                  return false;
               }

               this.a(var1, var10[0], var10[1]);
               return true;
            }
         }
      }

      return false;
   }

   private boolean e(BlockPos var1) {
      AABB var2 = new AABB(var1.getX() - 0.5, var1.getY(), var1.getZ() - 0.5, var1.getX() + 1.5, var1.getY() + 6, var1.getZ() + 1.5);
      return !this.mc.level.getEntitiesOfClass(FallingBlockEntity.class, var2, var0 -> true).isEmpty();
   }

   private boolean b(BlockPos var1, com.duelsenjoyer.client.util.world.WorldC.I_f var2) {
      if (this.f_bi + 1 < this.f_bh.size() && var2.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT) {
         com.duelsenjoyer.client.util.world.WorldC.I_f var3 = this.f_bh.get(this.f_bi + 1);
         BlockPos var4 = var2.a();
         BlockPos var5 = var3.a();
         return var3.b() == com.duelsenjoyer.client.util.world.WorldC.I_c.FLAT
            && var5.getX() - var4.getX() == var4.getX() - var1.getX()
            && var5.getZ() - var4.getZ() == var4.getZ() - var1.getZ()
            && var4.getY() == var1.getY()
            && var5.getY() == var4.getY();
      } else {
         return false;
      }
   }

   private void e(LocalPlayer var1, BlockPos var2) {
      this.f_aQ.addLast(var2);

      while (this.f_aQ.size() > 64) {
         this.f_aQ.removeFirst();
      }

      this.f_bi++;
      this.f_bk = 1.7976931348623157E308;
      this.f_bl = this.f_aR;
      this.f_bn = 0;
      if (this.f_cE.size() > 8192) {
         this.f_cE.clear();
      }

      if (this.f_cE.add(var2.asLong())) {
         this.a(false);
      }

      if ((this.f_bc == AncientDebrisFarmer.I_f.DEBRIS || this.f_bc == AncientDebrisFarmer.I_f.ORE)
         && this.f_bd != null
         && this.f_bh != null
         && this.f_bi < this.f_bh.size()
         && this.b(var1, this.f_bd)) {
         this.f_bi = this.f_bh.size();
      }

      if (this.f_aq.get()) {
         ThreadLocalRandom var3 = ThreadLocalRandom.current();
         if (var3.nextInt(100) < this.f_at.get()) {
            this.f_bD = System.currentTimeMillis() + (long)this.f_au.get().randomDouble();
         }

         if (this.f_av.get()) {
            if (var3.nextInt(100) < 3) {
               this.f_cb = System.currentTimeMillis() + 350L + var3.nextInt(700);
               this.f_cc = var1.getYRot() + (var3.nextBoolean() ? 1 : -1) * (25.0F + var3.nextFloat() * 50.0F);
               this.f_cd = Mth.clamp(var1.getXRot() + (var3.nextFloat() - 0.5F) * 40.0F, -50.0F, 60.0F);
            }

            this.f_cf = (var3.nextDouble() - 0.5) * 0.12;
            this.f_cg = (var3.nextDouble() - 0.5) * 0.12;
         }
      }

      this.f_aJ.a(var2.getX(), var2.getZ());
      if (this.b()) {
         if (this.f_bc == AncientDebrisFarmer.I_f.EXPLORE) {
            if (this.f_aK != null) {
               if (this.f_aK.distManhattan(var2) <= 1) {
                  this.f_aK = null;
                  this.f_bh = null;
               }
            } else if (this.f_aJ.b()) {
               int[] var5 = this.f_aJ.c();
               if (var5[0] == var2.getX() && var5[1] == var2.getZ()) {
                  this.f_aJ.i();
                  this.f_bt = 0;
                  this.f_aL = 0;
                  this.f_bh = null;
               }
            }
         }

         if (this.f_bc != AncientDebrisFarmer.I_f.DEBRIS && this.f_bc != AncientDebrisFarmer.I_f.RETREAT && this.A(var1) != null) {
            this.f_bh = null;
         }

         this.v();
      } else {
         if (this.f_bc == AncientDebrisFarmer.I_f.EXPLORE && this.f_bd != null) {
            int var4 = Math.abs(this.f_bd.getX() - var2.getX()) + Math.abs(this.f_bd.getZ() - var2.getZ());
            if (var4 <= 1 && Math.abs(this.f_bd.getY() - var2.getY()) <= 1) {
               this.f_bs++;
               this.f_bd = null;
               this.f_bt = 0;
            }

            if ((this.f_aR & 3L) == 0L && this.z(var1) != null) {
               this.f_bh = null;
            }

            this.v();
         }
      }
   }

   private void k(LocalPlayer var1) {
      switch (this.f_bc) {
         case DEBRIS:
         case ORE:
            BlockPos var2 = this.f_bd;
            BlockState var3 = this.f_aF.a(var2);
            boolean var4 = this.f_bc == AncientDebrisFarmer.I_f.DEBRIS;
            if (var3 != null && (var4 ? var3.is(Blocks.ANCIENT_DEBRIS) : a(var3))) {
               if (!this.f_aF.c(var2.getX(), var2.getY(), var2.getZ())) {
                  this.f_aP.add(var2.asLong());
                  if (var4) {
                     this.b(com.duelsenjoyer.client.Lang.a("Skipped debris next to lava"));
                  }

                  this.f_bh = null;
                  return;
               }

               if (var1.getEyePosition().distanceToSqr(Vec3.atCenterOf(var2)) > 19.360000000000003) {
                  this.f_bh = null;
                  return;
               }

               if (var4 && this.L(var1) == 0 && this.f_aa.get() && this.f_da++ < 60) {
                  this.f_aU = "Making room";
                  this.f_bv = null;
                  this.x(var1);
                  this.f_cC = 0;
                  return;
               }

               this.f_da = 0;
               this.f_aU = var4 ? "Mining debris" : "Mining ore for XP";
               this.x(var1);
               this.f(var1, var2);
               break;
            }

            if (var3 != null && var2.equals(this.f_by)) {
               this.g(var2);
            }

            this.f_aG.b(var2);
            this.f_bv = null;
            this.f_bh = null;
            return;
         case COLLECT:
         default:
            this.f_bh = null;
            if (this.f_bc == AncientDebrisFarmer.I_f.COLLECT) {
               this.f_bc = AncientDebrisFarmer.I_f.NONE;
            }
            break;
         case RETREAT:
            this.f_bh = null;
            this.f_bc = AncientDebrisFarmer.I_f.NONE;
      }
   }

   private void f(BlockPos var1) {
      this.f_aX++;
      this.f_cQ = System.currentTimeMillis();
      this.f_cG.remove(var1.asLong());
      this.f_aG.b(var1);
      this.f_bF = var1;
      this.f_bG = this.f_aR + 100L;
      this.a(
         com.duelsenjoyer.client.Lang.a("Ancient debris mined"),
         String.format(Locale.ROOT, "#%d · %d %d %d", this.f_aX, var1.getX(), var1.getY(), var1.getZ()),
         -9640549
      );
   }

   private void f(LocalPlayer var1, BlockPos var2) {
      if (!var2.equals(this.f_by)) {
         if (this.f_aN.contains(var2.asLong()) && this.a(var2)) {
            return;
         }

         this.f_by = var2;
         this.f_bz = this.f_aR;
         long var3 = this.f_aq.get() ? (long)(this.f_as.get().randomDouble() * (this.f_aR - this.f_bE > 10L ? 1.0 : 0.25)) : 0L;
         long var5 = (long)this.f_ax.get().randomDouble() + var3;
         this.f_bB = Math.max(this.f_bB, System.currentTimeMillis() + var5);
         ThreadLocalRandom var7 = ThreadLocalRandom.current();
         this.f_bA = this.f_aq.get() ? new Vec3((var7.nextDouble() - 0.5) * 0.5, (var7.nextDouble() - 0.5) * 0.5, (var7.nextDouble() - 0.5) * 0.5) : Vec3.ZERO;
         this.f_ch = (float)this.f_ar.get().randomDouble();
      } else if (this.f_aR - this.f_cx > 1L) {
         this.f_bz = this.f_bz + (this.f_aR - this.f_cx - 1L);
      }

      this.f_cx = this.f_aR;
      BlockState var12 = this.f_aF.a(var2);
      if (var12 != null) {
         this.f_bC = var12.is(Blocks.ANCIENT_DEBRIS);
         this.f_cX = a(var12);
         if (this.d(var1, var12)) {
            this.f_cw = this.f_aR;
            Vec3 var4 = var1.getEyePosition();
            Vec3 var13 = Vec3.atCenterOf(var2);
            Direction var6 = Direction.getApproximateNearest(var4.x - var13.x, var4.y - var13.y, var4.z - var13.z);
            Vec3 var14 = var13.add(var6.getStepX() * 0.5, var6.getStepY() * 0.5, var6.getStepZ() * 0.5)
               .add(this.f_bA.multiply(var6.getStepX() == 0 ? 1.0 : 0.0, var6.getStepY() == 0 ? 1.0 : 0.0, var6.getStepZ() == 0 ? 1.0 : 0.0));
            float[] var8 = RotationUtil.a(var4, var14);
            float var9 = this.a(var1, var8[0], var8[1]);
            if (System.currentTimeMillis() < this.f_bB) {
               this.f_bv = null;
            } else if (var9 > (this.f_aq.get() ? 18.0F : 30.0F)) {
               this.f_bv = null;
            } else {
               long var10 = (long)Math.min(2000.0, this.b(var1, var12));
               if (this.f_aR - this.f_bz > var10 * 3L + 100L) {
                  this.f_aO.add(var2.asLong());
                  this.f_aP.add(var2.asLong());
                  this.b(com.duelsenjoyer.client.Lang.a("Could not break a block, going around"));
                  this.w();
               } else {
                  this.f_bv = var2;
                  this.f_bw = var6;
                  this.f_bx = this.f_aR;
                  this.f_cC = 0;
               }
            }
         }
      }
   }

   private void g(BlockPos var1) {
      this.f_bE = this.f_aR;
      this.f_by = null;
      this.f_bv = null;
      this.f_aN.add(var1.asLong());
      if (this.f_ci != -2147483648) {
         this.f_cu.put(var1.asLong(), this.f_ci);
         this.f_cv.put(var1.asLong(), this.f_aR);
      }

      this.f_cz++;
      this.a(true);
      if (this.f_cX) {
         this.f_cX = false;
         this.f_cW = this.f_aR + 30L;
      }

      long var2 = System.currentTimeMillis();
      this.f_cA.addLast(var2);

      while (!this.f_cA.isEmpty() && var2 - this.f_cA.peekFirst() > 60000L) {
         this.f_cA.removeFirst();
      }

      if (this.f_bC) {
         this.f_bC = false;
         this.f(var1);
      }

      if (this.b()) {
         if (this.f_bc != AncientDebrisFarmer.I_f.DEBRIS && this.f_bc != AncientDebrisFarmer.I_f.RETREAT && !this.f_bZ && this.mc.player != null && this.A(this.mc.player) != null) {
            this.f_bh = null;
            this.f_be = false;
         }
      } else {
         for (Direction var7 : Direction.values()) {
            BlockPos var8 = var1.relative(var7);
            BlockState var9 = this.f_aF.a(var8);
            if (var9 != null && var9.is(Blocks.ANCIENT_DEBRIS)) {
               this.f_aG.a(var8);
            }
         }
      }
   }

   private double a(LocalPlayer var1, BlockState var2) {
      double var3 = this.f_cB.getDouble(var2);
      if (Double.isNaN(var3)) {
         var3 = this.b(var1, var2);
         this.f_cB.put(var2, var3);
      }

      return var3;
   }

   private double b(LocalPlayer var1, BlockState var2) {
      float var3 = var2.getBlock().defaultDestroyTime();
      if (var3 < 0.0F) {
         return 1.0 / 0.0;
      }

      if (var3 == 0.0F) {
         return 1.0;
      }

      int var4 = this.c(var1, var2);
      float var5 = 1.0F;
      boolean var6 = !var2.requiresCorrectToolForDrops();
      if (var4 >= 0) {
         ItemStack var7 = var1.getInventory().getItem(var4);
         var6 = var6 || var7.isCorrectToolForDrops(var2);
         if (var4 == var1.getInventory().getSelectedSlot()) {
            var5 = var1.getDestroySpeed(var2);
         } else {
            var5 = a(var7, var2);
            MobEffectInstance var8 = var1.getEffect(MobEffects.HASTE);
            if (var8 != null) {
               var5 *= 1.0F + 0.2F * (var8.getAmplifier() + 1);
            }
         }
      } else if (var2.is(Blocks.ANCIENT_DEBRIS)) {
         return 1.0 / 0.0;
      }

      double var9 = var5 / var3 / (var6 ? 30.0 : 100.0);
      return var9 >= 1.0 ? 1.0 : Math.ceil(1.0 / var9);
   }

   private static float a(ItemStack var0, BlockState var1) {
      float var2 = var0.getDestroySpeed(var1);
      int var3 = com.duelsenjoyer.client.util.pathing.PathingG.a(var0, Enchantments.EFFICIENCY);
      if (var2 > 1.0F && var3 > 0) {
         var2 += var3 * var3 + 1;
      }

      return var2;
   }

   private double l(LocalPlayer var1) {
      return this.a(var1, Blocks.NETHERRACK.defaultBlockState());
   }

   private static int a(ItemStack var0) {
      return var0.isDamageableItem() ? var0.getMaxDamage() - var0.getDamageValue() : 2147483647;
   }

   private int c(LocalPlayer var1, BlockState var2) {
      int var3 = -1;
      float var4 = 0.0F;
      boolean var5 = var2.is(Blocks.ANCIENT_DEBRIS);

      for (int var6 = 0; var6 < 36; var6++) {
         ItemStack var7 = var1.getInventory().getItem(var6);
         if (!var7.isEmpty() && var7.is(ItemTags.PICKAXES) && a(var7) > this.f_Z.get() && !a(var6, var7) && (!var5 || var7.isCorrectToolForDrops(var2))) {
            float var8 = a(var7, var2)
               + (var7.isEnchanted() ? 0.5F : 0.0F)
               + (var6 == var1.getInventory().getSelectedSlot() ? 0.01F : 0.0F)
               + (var6 < 9 ? 0.005F : 0.0F);
            if (var8 > var4) {
               var4 = var8;
               var3 = var6;
            }
         }
      }

      return var3;
   }

   private boolean d(LocalPlayer var1, BlockState var2) {
      int var3 = this.c(var1, var2);
      if (this.f_cU && a(var2)) {
         int var4 = this.q(var1);
         if (var4 >= 0 && a(var1.getInventory().getItem(var4)) > 5) {
            var3 = var4;
         }
      }

      if (var3 < 0 && this.o(var1)) {
         return false;
      }

      if (var3 < 0) {
         if (var2.is(Blocks.ANCIENT_DEBRIS)) {
            this.a(com.duelsenjoyer.client.Lang.a("No diamond or netherite pickaxe left"));
         } else {
            this.a(com.duelsenjoyer.client.Lang.a("No usable pickaxe left"));
         }

         return false;
      } else if (!CombatTimingUtil.a(this, 20, 5)) {
         return false;
      } else {
         int var6 = var1.getInventory().getSelectedSlot();
         if (var3 == var6) {
            return true;
         } else if (var3 < 9) {
            InventoryUtil.a(var3);
            return true;
         } else {
            int var5 = this.m(var1);
            InventoryUtil.a(var3, var5);
            InventoryUtil.a(var5);
            return false;
         }
      }
   }

   private static boolean a(int var0, ItemStack var1) {
      return var0 >= 9 && com.duelsenjoyer.client.module.player.ItemLock.a(var0, var1);
   }

   private int m(LocalPlayer var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.getInventory().getItem(var2).isEmpty()) {
            return var2;
         }
      }

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var3 = var1.getInventory().getItem(var4);
         if (!var3.has(DataComponents.FOOD)
            && !var3.is(ItemTags.PICKAXES)
            && !this.c(var3)
            && !var3.is(ItemTags.SWORDS)
            && !com.duelsenjoyer.client.module.player.ItemLock.a(var4, var3)) {
            return var4;
         }
      }

      return var1.getInventory().getSelectedSlot();
   }

   private boolean n(LocalPlayer var1) {
      if (this.f_aR % 20L != 0L) {
         return true;
      } else if (this.c(var1, Blocks.NETHERRACK.defaultBlockState()) < 0 && !this.o(var1)) {
         this.a(
            this.p(var1)
               ? com.duelsenjoyer.client.Lang.a("Pickaxe almost broken and nothing left to repair it: stopped before it breaks")
               : com.duelsenjoyer.client.Lang.a("No usable pickaxe left")
         );
         return false;
      } else {
         return true;
      }
   }

   private boolean o(LocalPlayer var1) {
      if (this.f_ad.get() && this.f_ag.get()) {
         int var2 = this.q(var1);
         return var2 >= 0 && a(var1.getInventory().getItem(var2)) <= this.f_Z.get() && this.b(var1, var0 -> var0.is(Items.EXPERIENCE_BOTTLE), false) >= 0;
      } else {
         return false;
      }
   }

   private boolean p(LocalPlayer var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (var1.getInventory().getItem(var2).is(ItemTags.PICKAXES)) {
            return true;
         }
      }

      return false;
   }

   private static boolean a(BlockState var0) {
      return var0 != null && (var0.is(Blocks.NETHER_QUARTZ_ORE) || var0.is(Blocks.NETHER_GOLD_ORE));
   }

   private static boolean b(ItemStack var0) {
      return com.duelsenjoyer.client.util.pathing.PathingG.a(var0, Enchantments.MENDING) > 0;
   }

   private int q(LocalPlayer var1) {
      int var2 = -1;
      double var3 = 2.0;

      for (int var5 = 0; var5 < 36; var5++) {
         ItemStack var6 = var1.getInventory().getItem(var5);
         if (!var6.isEmpty() && var6.is(ItemTags.PICKAXES) && var6.isDamageableItem() && var6.isDamaged() && b(var6) && !a(var5, var6)) {
            double var7 = (double)a(var6) / var6.getMaxDamage();
            if (!(var7 * 100.0 >= this.f_af.get().intValue())) {
               double var9 = var7 - (var5 == var1.getInventory().getSelectedSlot() ? 0.05 : 0.0);
               if (var9 < var3) {
                  var3 = var9;
                  var2 = var5;
               }
            }
         }
      }

      return var2;
   }

   private boolean r(LocalPlayer var1) {
      int var2 = this.q(var1);
      return var2 >= 0 && com.duelsenjoyer.client.util.pathing.PathingG.a(var1.getInventory().getItem(var2), Enchantments.SILK_TOUCH) == 0;
   }

   private boolean s(LocalPlayer var1) {
      return !this.mc.level.getEntitiesOfClass(ExperienceOrb.class, var1.getBoundingBox().inflate(6.0), var0 -> true).isEmpty();
   }

   private boolean b(LocalPlayer var1, int var2) {
      int var3 = var1.getInventory().getSelectedSlot();
      if (var2 == var3) {
         return true;
      } else if (var2 < 9) {
         InventoryUtil.a(var2);
         return true;
      } else {
         int var4 = this.m(var1);
         InventoryUtil.a(var2, var4);
         InventoryUtil.a(var4);
         return false;
      }
   }

   private boolean t(LocalPlayer var1) {
      if (!this.f_ad.get()) {
         this.f_cU = false;
         return false;
      }

      int var2 = !this.f_cU && this.f_aR % 10L != 0L ? -1 : this.q(var1);
      if (!this.f_cU) {
         if (var2 < 0 || a(var1.getInventory().getItem(var2)) > Math.max(this.f_ae.get(), this.f_Z.get())) {
            return false;
         }

         this.f_cU = true;
         ItemStack var3 = var1.getInventory().getItem(var2);
         this.a(com.duelsenjoyer.client.Lang.a("Repairing pickaxe"), a(var3) + "/" + var3.getMaxDamage(), -9640549);
      }

      if (var2 < 0) {
         this.f_cU = false;
         this.a(com.duelsenjoyer.client.Lang.a("Pickaxe repaired"), "", -9640549);
         return false;
      }

      int var5 = this.f_ag.get() ? this.b(var1, var0 -> var0.is(Items.EXPERIENCE_BOTTLE), false) : -1;
      if (var5 >= 0 && var1.onGround() && !var1.isUsingItem()) {
         this.f_aU = "Repairing pickaxe (XP bottles)";
         this.f_bv = null;
         this.f_bh = null;
         this.f_be = false;
         this.x(var1);
         this.f_cC = 0;
         if (CombatTimingUtil.a(this, 20, 5) && this.b(var1, var2)) {
            float var4 = this.a(var1, var1.getYRot(), 82.0F);
            if (var4 < 10.0F && this.f_aR >= this.f_cV) {
               InventoryUtil.a(var5, var2x -> this.mc.gameMode.useItem(var1, var2x));
               this.f_cV = this.f_aR + 3L + ThreadLocalRandom.current().nextInt(3);
            }

            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private void u(LocalPlayer var1) {
      BlockPos var2 = this.f(var1);
      if (this.f_aR - this.f_cR >= 100L && !this.c(var2)) {
         this.f_cR = this.f_aR;
         com.duelsenjoyer.client.util.world.WorldA.I_c var3 = com.duelsenjoyer.client.util.world.WorldA.a(this.f_dc, var2.getX(), this.f_cF, var2.getZ(), 24, 3, this.f_aJ::b);
         this.f_dd = var3.a();
         this.f_de = var3.b();
         if (this.f_aj.get()) {
            String var4 = null;
            long var5 = System.currentTimeMillis();
            if (var5 - this.f_cQ > this.f_al.get().intValue() * 60000L) {
               var4 = com.duelsenjoyer.client.Lang.a("No debris for %d min", this.f_al.get());
            } else if (var3.f_a >= 40 && this.f_dd * 100.0 >= this.f_am.get().intValue()) {
               var4 = com.duelsenjoyer.client.Lang.a("Area heavily mined (%d%%)", Math.round(this.f_dd * 100.0));
            } else if (var3.f_a >= 40 && this.f_de * 100.0 >= this.f_an.get().intValue()) {
               var4 = com.duelsenjoyer.client.Lang.a("Too much lava (%d%%)", Math.round(this.f_de * 100.0));
            }

            if (var4 != null) {
               this.f_cS = var4;
               this.b(var1, var4);
            }
         }
      }
   }

   private boolean v(LocalPlayer var1) {
      float var2 = var1.getHealth() + var1.getAbsorptionAmount();
      BlockPos var3 = this.f(var1);
      return var2 >= Math.max(this.f_T.get() + 4, 14)
         && !this.f_bZ
         && !this.f_bS
         && !var1.isInLava()
         && !var1.isOnFire()
         && var1.onGround()
         && this.k(var3) == null
         && this.k(var3.above()) == null;
   }

   private boolean b(LocalPlayer var1, String var2) {
      long var3 = System.currentTimeMillis();
      if (this.f_aj.get()
         && this.f_cK == AncientDebrisFarmer.I_e.NONE
         && var3 - this.f_cM >= this.f_ao.get().intValue() * 1000L
         && this.v(var1)
         && this.mc.getConnection() != null) {
         String var5 = this.f_ak.get().trim();

         while (var5.startsWith("/")) {
            var5 = var5.substring(1);
         }

         if (var5.isEmpty()) {
            return false;
         }

         this.mc.getConnection().sendCommand(var5);
         this.f_cM = var3;
         this.f_cL = var3;
         this.f_cO = var1.position();
         this.f_cP = this.mc.level;
         this.f_cK = AncientDebrisFarmer.I_e.WAIT;
         this.f_bv = null;
         this.f_bh = null;
         this.f_be = false;
         this.a(com.duelsenjoyer.client.Lang.a("Relocating (RTP)"), var2, -9640549);
         this.a(com.duelsenjoyer.client.Lang.a("Relocating (RTP)") + ": " + var2);
         return true;
      } else {
         return false;
      }
   }

   private boolean w(LocalPlayer var1) {
      if (this.f_cK == AncientDebrisFarmer.I_e.NONE) {
         return false;
      }

      long var2 = System.currentTimeMillis();
      this.f_bv = null;
      this.f_bh = null;
      this.f_be = false;
      this.x(var1);
      if (this.f_cK == AncientDebrisFarmer.I_e.WAIT) {
         this.f_aU = "Teleporting (RTP)";
         if (this.mc.level != this.f_cP || var1.position().distanceToSqr(this.f_cO) > 4096.0) {
            this.f_cK = AncientDebrisFarmer.I_e.ARRIVED;
            this.f_cN = var2;
            this.f_cT++;
            this.d();
            this.f_cQ = var2;
            this.f_cD = 0;
            return true;
         } else if (var2 - this.f_cL > 30000L) {
            this.f_cK = AncientDebrisFarmer.I_e.NONE;
            this.b(com.duelsenjoyer.client.Lang.a("RTP did not teleport you, mining on here"));
            return false;
         } else {
            return true;
         }
      } else {
         this.f_aU = "Arrived, loading chunks";
         if (var2 - this.f_cN < 3000L) {
            return true;
         }

         this.f_cK = AncientDebrisFarmer.I_e.NONE;
         this.f_bo = null;
         if (this.mc.level.dimension() != Level.NETHER) {
            this.b(com.duelsenjoyer.client.Lang.a("RTP took you out of the Nether: set a Nether RTP command"));
         }

         return false;
      }
   }

   private boolean g(LocalPlayer var1, BlockPos var2) {
      return this.f(var1).equals(var2) && var1.onGround() && this.h(var1, var2) < 0.22;
   }

   private double h(LocalPlayer var1, BlockPos var2) {
      double var3 = var2.getX() + 0.5 + this.f_cf - var1.getX();
      double var5 = var2.getZ() + 0.5 + this.f_cg - var1.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }

   private void a(LocalPlayer var1, BlockPos var2, boolean var3) {
      this.a(var1, var2, var3, false, true);
   }

   private void a(LocalPlayer var1, BlockPos var2, boolean var3, boolean var4, boolean var5) {
      double var6 = var2.getX() + 0.5 + this.f_cf - var1.getX();
      double var8 = var2.getZ() + 0.5 + this.f_cg - var1.getZ();
      double var10 = Math.sqrt(var6 * var6 + var8 * var8);
      float var12 = (float)(Math.toDegrees(Math.atan2(var8, var6)) - 90.0);
      if (var5 && var10 > 0.3) {
         float var13 = var2.getY() > var1.getBlockY() ? 5.0F : (var2.getY() < var1.getBlockY() ? 30.0F : 18.0F);
         this.a(var1, var12, var13);
      }

      Vec3 var22 = var1.getDeltaMovement();
      double var14 = Math.sqrt(var22.x * var22.x + var22.z * var22.z);
      double var16 = var4 ? 0.0 : 0.1 + var14 * 1.15;
      if (this.f_aq.get() && this.f_av.get()) {
         if (this.f_ce > 0) {
            this.f_ce--;
            return;
         }

         if (var10 > 1.0 && ThreadLocalRandom.current().nextInt(100) < 2) {
            this.f_ce = 1 + ThreadLocalRandom.current().nextInt(3);
         }
      }

      if (var10 > var16) {
         float var18 = Mth.wrapDegrees(var12 - var1.getYRot());
         float var19 = Math.abs(var18);
         boolean var20 = this.f_bP || this.f_bQ;
         this.f_bH = var19 < (this.f_bN ? 72.5F : 62.5F);
         this.f_bI = var19 > (this.f_bO ? 107.5F : 117.5F);
         boolean var21 = var19 > (var20 ? 17.5F : 27.5F) && var19 < (var20 ? 162.5F : 152.5F);
         this.f_bJ = var21 && var18 < 0.0F;
         this.f_bK = var21 && var18 > 0.0F;
         this.f_cH = this.f_cJ
            && this.f_L.get()
            && this.f_bH
            && !this.f_bI
            && !this.f_bJ
            && !this.f_bK
            && var19 < 20.0F
            && var10 > 0.6
            && var1.onGround()
            && !var1.horizontalCollision
            && var1.getFoodData().getFoodLevel() > 6;
      }

      if (var3 && var1.onGround() && var1.getY() < var2.getY() - 0.3 && (var1.horizontalCollision || var10 < 1.0)) {
         this.f_bL = true;
      }
   }

   private void x(LocalPlayer var1) {
      this.f_bH = this.f_bI = this.f_bJ = this.f_bK = false;
   }

   private float a(LocalPlayer var1, float var2, float var3) {
      boolean var4 = this.f_aq.get();
      float var5 = var4 ? this.f_ch * 20.0F : 720.0F;
      this.f_aI.a(var2, var3, var5, var4);
      return this.f_aI.c();
   }

   private float b(LocalPlayer var1, float var2, float var3) {
      this.f_aI.a(var2, var3, 900.0F, false);
      return this.f_aI.c();
   }

   private boolean y(LocalPlayer var1) {
      long var2 = System.currentTimeMillis();
      if (var2 < this.f_cb) {
         this.f_aU = "Looking around";
         this.f_bv = null;
         this.a(var1, this.f_cc, this.f_cd);
         return true;
      } else if (var2 < this.f_bD) {
         this.f_bv = null;
         this.f_aU = "Short pause";
         return true;
      } else {
         return false;
      }
   }

   private void x() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null) {
         if (this.f_cH) {
            if (!var1.isSprinting()) {
               var1.setSprinting(true);
            }

            this.f_cI = true;
         } else if (this.f_cI) {
            this.y();
         }
      }

      this.f_bN = this.f_bH;
      this.f_bO = this.f_bI;
      this.f_bP = this.f_bJ;
      this.f_bQ = this.f_bK;
      boolean var2 = this.f_bH || this.f_bI || this.f_bJ || this.f_bK || this.f_bL || this.f_bM;
      if (var2 || this.f_bR) {
         this.f_bR = var2;
         this.a(this.mc.options.keyUp, this.f_bH);
         this.a(this.mc.options.keyDown, this.f_bI);
         this.a(this.mc.options.keyLeft, this.f_bJ);
         this.a(this.mc.options.keyRight, this.f_bK);
         this.a(this.mc.options.keyJump, this.f_bL);
         this.a(this.mc.options.keyShift, this.f_bM);
      }
   }

   private void a(KeyMapping var1, boolean var2) {
      com.duelsenjoyer.client.util.EntityUtil.a(var1, var2 || a(var1));
   }

   private void y() {
      LocalPlayer var1 = this.mc.player;
      if (this.f_cI && var1 != null && var1.isSprinting() && !a(this.mc.options.keySprint)) {
         var1.setSprinting(false);
      }

      this.f_cI = false;
   }

   private void z() {
      this.f_bH = this.f_bI = this.f_bJ = this.f_bK = this.f_bL = this.f_bM = false;
      this.f_bR = true;
      this.x();
      this.f_bR = false;
   }

   private static boolean a(KeyMapping var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (!var1.isWindowActive()) {
         return false;
      } else {
         Key var2 = KeyMappingHelper.getBoundKeyOf(var0);
         if (var2 == null || var2.getValue() == InputConstants.UNKNOWN.getValue()) {
            return false;
         } else {
            return var2.getType() == com.mojang.blaze3d.platform.InputConstants.Type.MOUSE
               ? com.duelsenjoyer.client.util.EntityUtil.b(var2.getValue())
               : var2.getType() == com.mojang.blaze3d.platform.InputConstants.Type.KEYBOARD && com.duelsenjoyer.client.util.EntityUtil.a(var2.getValue());
         }
      }
   }

   private BlockPos z(LocalPlayer var1) {
      double var2 = this.f_F.get().intValue();
      double var4 = 1.7976931348623157E308;
      BlockPos var6 = null;
      Vec3 var7 = var1.getEyePosition();
      MutableBlockPos var8 = new MutableBlockPos();
      boolean var9 = this.f_D.get() == AncientDebrisFarmer.I_b.ExposedOnly;
      ObjectIterator var10 = this.f_aG.e().values().iterator();

      while (var10.hasNext()) {
         LongArrayList var11 = (LongArrayList)var10.next();

         for (int var12 = 0; var12 < var11.size(); var12++) {
            long var13 = var11.getLong(var12);
            if (!this.f_aP.contains(var13)) {
               var8.set(BlockPos.getX(var13), BlockPos.getY(var13), BlockPos.getZ(var13));
               double var15 = var8.getX() + 0.5 - var7.x;
               double var17 = var8.getY() + 0.5 - var7.y;
               double var19 = var8.getZ() + 0.5 - var7.z;
               double var21 = Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19);
               if (!(var21 > var2)) {
                  BlockState var23 = this.f_aF.a(var8);
                  boolean var24 = this.f_aG.b(var13);
                  if (var23 != null && (var23.is(Blocks.ANCIENT_DEBRIS) || var24 && com.duelsenjoyer.client.util.world.WorldD.a(this.mc.level, var8))) {
                     int var25 = this.f_aF.d(var8.getX(), var8.getY(), var8.getZ());
                     if (var25 != 0) {
                        if (var25 > 0) {
                           this.f_aP.add(var13);
                        }
                     } else if (!var9 || this.f_aG.a(var13) || this.h(var8)) {
                        double var26 = var21 + Math.abs(var8.getY() - this.f_r.get()) * 0.5;
                        if (var26 < var4) {
                           var4 = var26;
                           var6 = var8.immutable();
                        }
                     }
                  } else if (var24 && var23 != null && !var23.is(BlockTags.BASE_STONE_NETHER)) {
                     this.f_aP.add(var13);
                  }
               }
            }
         }
      }

      return var6;
   }

   private BlockPos A(LocalPlayer var1) {
      return this.a(var1, var0 -> var0.is(Blocks.ANCIENT_DEBRIS), true);
   }

   private BlockPos a(LocalPlayer var1, Predicate<BlockState> var2, boolean var3) {
      BlockPos var4 = this.f(var1);
      Vec3 var5 = var1.getEyePosition();
      int var6 = Math.min(3, this.f_x.get());
      int var7 = Math.min(3, this.f_y.get());
      BlockPos var8 = null;
      double var9 = 1.7976931348623157E308;
      int var11 = 0;

      for (int var12 = -var6; var12 <= var6 + 1; var12++) {
         for (int var13 = -var6; var13 <= var6; var13++) {
            for (int var14 = -var6; var14 <= var6; var14++) {
               int var15 = var4.getX() + var13;
               int var16 = var4.getY() + var12;
               int var17 = var4.getZ() + var14;
               BlockState var18 = this.f_aF.a(var15, var16, var17);
               if (var18 != null
                  && var2.test(var18)
                  && com.duelsenjoyer.client.util.world.WorldG.a(
                     this.f_df, var5.x, var5.y, var5.z, var4.getX(), var4.getY(), var4.getZ(), var15, var16, var17, var6, var7
                  )) {
                  var11++;
                  long var19 = BlockPos.asLong(var15, var16, var17);
                  if (!this.f_aP.contains(var19)) {
                     int var21 = this.f_aF.d(var15, var16, var17);
                     if (var21 != 0) {
                        if (var21 > 0) {
                           this.f_aP.add(var19);
                        }
                     } else {
                        double var22 = com.duelsenjoyer.client.util.world.WorldG.a(var4.getX(), var4.getY(), var4.getZ(), var15, var16, var17);
                        if (var22 < var9) {
                           var9 = var22;
                           var8 = new BlockPos(var15, var16, var17);
                        }
                     }
                  }
               }
            }
         }
      }

      if (var3) {
         this.f_aM = var11;
      }

      return var8;
   }

   private boolean h(BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         BlockState var6 = this.f_aF.a(var1.getX() + var5.getStepX(), var1.getY() + var5.getStepY(), var1.getZ() + var5.getStepZ());
         if (var6 != null && !var6.isSolidRender()) {
            return true;
         }
      }

      return false;
   }

   private ItemEntity B(LocalPlayer var1) {
      ItemEntity var2 = null;
      double var3 = 36.0;

      for (Entity var6 : this.mc.level.entitiesForRendering()) {
         if (var6 instanceof ItemEntity var7 && var7.getItem().is(Items.ANCIENT_DEBRIS)) {
            double var8 = var6.distanceToSqr(var1);
            if (var8 < var3) {
               var3 = var8;
               var2 = var7;
            }
         }
      }

      return var2;
   }

   private void C(LocalPlayer var1) {
      if (this.f_aR % 10L == 0L) {
         int var2 = 0;

         for (int var3 = 0; var3 < var1.getInventory().getContainerSize(); var3++) {
            ItemStack var4 = var1.getInventory().getItem(var3);
            if (var4.is(Items.ANCIENT_DEBRIS)) {
               var2 += var4.getCount();
            }
         }

         this.f_aY = var2;
      }
   }

   private boolean D(LocalPlayer var1) {
      float var2 = var1.getHealth() + var1.getAbsorptionAmount();
      if (this.f_V.get() && var2 <= this.f_W.get().intValue()) {
         ClientPacketListener var3 = this.mc.getConnection();
         this.a(com.duelsenjoyer.client.Lang.a("Disconnected"), com.duelsenjoyer.client.Lang.a("Health too low"), -42418);
         this.disable();
         if (var3 != null) {
            var3.getConnection().disconnect(Component.literal("[DuelsEnjoyer] " + this.title + ": " + com.duelsenjoyer.client.Lang.a("Health too low")));
         }

         return true;
      } else {
         if (!this.f_bZ && var2 <= this.f_T.get().intValue()) {
            this.f_bZ = true;
            this.b(com.duelsenjoyer.client.Lang.a("Low health, retreating"));
            this.E(var1);
         } else if (this.f_bZ && var2 >= Math.max(this.f_U.get(), this.f_T.get() + 1)) {
            this.f_bZ = false;
            this.f_bh = null;
            this.f_bc = AncientDebrisFarmer.I_f.NONE;
         }

         return false;
      }
   }

   private void E(LocalPlayer var1) {
      this.f_bv = null;
      this.f_bh = null;
      this.f_be = false;
      BlockPos var2 = this.f(var1);
      BlockPos var3 = null;
      int var4 = 0;
      Iterator var5 = this.f_aQ.descendingIterator();

      while (var5.hasNext()) {
         BlockPos var6 = (BlockPos)var5.next();
         if (++var4 >= 5) {
            var3 = var6;
            break;
         }

         var3 = var6;
      }

      if (var3 != null && !var3.equals(var2)) {
         this.a(AncientDebrisFarmer.I_f.RETREAT, var3, var2, com.duelsenjoyer.client.util.world.WorldC.a(var3, 0), false, 1500);
      }
   }

   private void F(LocalPlayer var1) {
      if (this.f_be) {
         this.x(var1);
         this.h(var1);
      } else if (this.f_bh != null && this.f_bc == AncientDebrisFarmer.I_f.RETREAT) {
         this.i(var1);
      } else {
         this.f_aU = "Healing";
         this.f_bv = null;
         this.x(var1);
      }
   }

   private boolean G(LocalPlayer var1) {
      if ((var1.isInLava() || var1.isOnFire()) && !var1.hasEffect(MobEffects.FIRE_RESISTANCE)) {
         int var2 = this.b(var1, AncientDebrisFarmer::d, false);
         if (var2 >= 0 && this.a(var1, var2, var1.getFoodData().getFoodLevel())) {
            this.A();
            this.f_aU = "Drinking fire resistance";
            return true;
         }
      }

      if (var1.isInLava()) {
         this.f_dg = this.f_aR;
      }

      if (var1.isInLava() || !var1.onGround() && this.f_aR >= this.f_dg && this.f_aR - this.f_dg <= 12L) {
         this.A();
         this.f_aU = "ESCAPING LAVA";
         this.f_bv = null;
         this.f_bh = null;
         this.f_be = false;
         BlockPos var5 = this.f(var1);
         BlockPos var6 = this.i(var5);
         if (var6 == null) {
            var6 = this.j(var5);
            if (var6 == null && this.f_aR == this.f_dj && !com.duelsenjoyer.client.util.world.WorldF.a(this.f_aF.a(var5.above())) && ++this.f_dh > 40) {
               this.b(com.duelsenjoyer.client.Lang.a("No way out of the lava found"));
            }
         }

         if (var6 != null) {
            this.f_dh = 0;
         }

         if (var6 != null) {
            this.a(var1, var6, true);
            this.f_bL = var6.getY() >= var5.getY() || var1.horizontalCollision;
         } else {
            this.f_bL = true;
         }

         return true;
      } else {
         BlockPos var4 = this.f(var1);
         BlockPos var3 = this.k(var4);
         if (var3 == null) {
            var3 = this.k(var4.above());
         }

         if (var3 == null) {
            return false;
         }

         this.A();
         this.f_aO.add(var3.asLong());
         this.f_bv = null;
         if (this.f_O.get() && this.i(var1, var3)) {
            this.f_aU = "Sealing lava";
            this.x(var1);
            return true;
         }

         if (this.f_bh != null && this.f_bc != AncientDebrisFarmer.I_f.RETREAT) {
            this.f_aO.add(var4.asLong());
            this.f_aO.add(var4.above().asLong());
            this.b(com.duelsenjoyer.client.Lang.a("Lava next to you, backing off"));
            this.E(var1);
         }

         return false;
      }
   }

   private BlockPos i(BlockPos var1) {
      BlockPos var2 = null;
      boolean var3 = false;
      Iterator var4 = this.f_aQ.descendingIterator();

      while (var4.hasNext()) {
         BlockPos var5 = (BlockPos)var4.next();
         if (var3) {
            var2 = var5;
            break;
         }

         if (var5.equals(var1)) {
            var3 = true;
         }
      }

      if (var2 == null && !this.f_aQ.isEmpty()) {
         double var16 = 1.7976931348623157E308;

         for (BlockPos var8 : this.f_aQ) {
            double var9 = var8.distSqr(var1);
            if (var9 < var16 && var9 <= 4.0 && !var8.equals(var1)) {
               var16 = var9;
               var2 = var8;
            }
         }
      }

      if (var2 != null) {
         return var2;
      }

      BlockPos var17 = null;
      double var6 = 1.7976931348623157E308;

      for (int var18 = -2; var18 <= 4; var18++) {
         for (int var19 = -5; var19 <= 5; var19++) {
            for (int var10 = -5; var10 <= 5; var10++) {
               int var11 = var1.getX() + var19;
               int var12 = var1.getY() + var18;
               int var13 = var1.getZ() + var10;
               double var14 = var19 * var19 + var10 * var10 + var18 * var18 * 0.5;
               if (var14 < var6 && this.b(var11, var12, var13)) {
                  var6 = var14;
                  var17 = new BlockPos(var11, var12, var13);
               }
            }
         }
      }

      return var17;
   }

   private BlockPos j(BlockPos var1) {
      if (this.f_aR >= this.f_dj && this.f_aR - this.f_dj < 10L) {
         return this.f_di;
      }

      this.f_dj = this.f_aR;
      this.f_di = null;
      int var2 = var1.getY();
      if (!com.duelsenjoyer.client.util.world.WorldF.a(this.f_aF.a(var1))) {
         var2--;
      }

      if (com.duelsenjoyer.client.util.world.WorldF.a(this.f_aF.a(new BlockPos(var1.getX(), var2, var1.getZ()))) && this.f_aF.b(var1.getX(), var2 + 1, var1.getZ())) {
         byte var3 = 97;
         byte var4 = 48;
         int[] var5 = new int[var3 * var3];
         Arrays.fill(var5, -1);
         int[] var6 = new int[var3 * var3];
         int var7 = 0;
         int var8 = 0;
         int var9 = var4 * var3 + var4;
         var5[var9] = var9;
         var6[var8++] = var9;

         while (var7 < var8) {
            int var10 = var6[var7++];
            int var11 = var10 % var3;
            int var12 = var10 / var3;

            for (int var13 = 0; var13 < 4; var13++) {
               int var14 = var11 + (var13 == 0 ? 1 : (var13 == 1 ? -1 : 0));
               int var15 = var12 + (var13 == 2 ? 1 : (var13 == 3 ? -1 : 0));
               if (var14 >= 0 && var15 >= 0 && var14 < var3 && var15 < var3 && var5[var15 * var3 + var14] < 0) {
                  int var16 = var15 * var3 + var14;
                  int var17 = var1.getX() + var14 - var4;
                  int var18 = var1.getZ() + var15 - var4;
                  if (this.f_aF.b(var17, var2 + 1, var18)) {
                     if ((this.f_aF.f(var17, var2 + 1, var18) || this.f_aF.a(new BlockPos(var17, var2, var18)).is(Blocks.MAGMA_BLOCK))
                        && this.f_aF.b(var17, var2 + 2, var18)) {
                        var5[var16] = var10;
                        int var19 = var16;

                        while (var5[var19] != var9 && var5[var5[var19]] != var9) {
                           var19 = var5[var19];
                        }

                        this.f_di = new BlockPos(var1.getX() + var19 % var3 - var4, var2 + 1, var1.getZ() + var19 / var3 - var4);
                        return this.f_di;
                     }

                     if (com.duelsenjoyer.client.util.world.WorldF.a(this.f_aF.a(new BlockPos(var17, var2, var18)))) {
                        var5[var16] = var10;
                        var6[var8++] = var16;
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private boolean b(int var1, int var2, int var3) {
      return this.f_aF.b(var1, var2, var3)
         && this.f_aF.b(var1, var2 + 1, var3)
         && this.f_aF.f(var1, var2, var3)
         && this.f_aF.d(var1, var2, var3) == 0
         && this.f_aF.d(var1, var2 + 1, var3) == 0;
   }

   private BlockPos k(BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         BlockPos var6 = var1.relative(var5);
         if (com.duelsenjoyer.client.util.world.WorldF.a(this.f_aF.a(var6))) {
            return var6;
         }
      }

      return null;
   }

   private void A() {
      if (this.f_aR > this.f_bb) {
         this.f_aZ++;
         this.b(com.duelsenjoyer.client.Lang.a("Lava exposure"));
      }

      this.f_bb = this.f_aR + 60L;
   }

   private boolean i(LocalPlayer var1, BlockPos var2) {
      long var3 = System.currentTimeMillis();
      if (var3 < this.f_ca) {
         return true;
      }

      int var5 = this.H(var1);
      if (var5 < 0) {
         return false;
      }

      if (var1.getBoundingBox().intersects(new AABB(var2))) {
         return false;
      }

      Vec3 var6 = var1.getEyePosition();

      for (Direction var10 : Direction.values()) {
         BlockPos var11 = var2.relative(var10);
         BlockState var12 = this.f_aF.a(var11);
         if (var12 != null && !var12.canBeReplaced() && var12.getFluidState().isEmpty() && !var12.getShape(this.mc.level, var11).isEmpty()) {
            Vec3 var13 = Vec3.atCenterOf(var2).add(var10.getStepX() * 0.5, var10.getStepY() * 0.5, var10.getStepZ() * 0.5);
            if (!(var6.distanceToSqr(var13) > 19.360000000000003)) {
               BlockHitResult var14 = new BlockHitResult(var13, var10.getOpposite(), var11, false);
               float[] var15 = RotationUtil.a(var6, var13);
               if (this.b(var1, var15[0], var15[1]) > 12.0F) {
                  return true;
               }

               this.f_ca = var3 + (long)this.f_ay.get().randomDouble();
               return InventoryUtil.a(var5, var3x -> {
                  this.mc.gameMode.useItemOn(var1, var3x, var14);
                  com.duelsenjoyer.client.util.EntityUtil.a(var1, var3x);
               });
            }
         }
      }

      return false;
   }

   private boolean c(ItemStack var1) {
      return !var1.isEmpty() && this.f_P.get().contains(var1.getItem());
   }

   private int H(LocalPlayer var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (this.c(var1.getInventory().getItem(var2)) && !a(var2, var1.getInventory().getItem(var2))) {
            return var2;
         }
      }

      return -1;
   }

   private boolean I(LocalPlayer var1) {
      if (this.f_X.get() == AncientDebrisFarmer.I_c.Ignore) {
         return false;
      }

      LivingEntity var2 = null;
      double var3 = this.f_Y.get() * this.f_Y.get();

      for (Entity var6 : this.mc.level.entitiesForRendering()) {
         if (var6 instanceof Enemy && var6 instanceof LivingEntity var7 && var7.isAlive() && !(var6 instanceof Ghast)) {
            boolean var8 = var6 instanceof Mob var9 && var9.isAggressive();
            if ((!(var6 instanceof ZombifiedPiglin) && !(var6 instanceof Enderman) || var8)
               && (!(var6 instanceof Piglin) || !PiglinAi.isWearingSafeArmor(var1) || var8)) {
               double var14 = var6.distanceToSqr(var1);
               if (var14 < var3 && (var14 < 9.0 || var1.hasLineOfSight(var6))) {
                  var3 = var14;
                  var2 = var7;
               }
            }
         }
      }

      if (var2 == null) {
         this.f_dk = 0;
         return false;
      }

      double var11 = var1.entityInteractionRange();
      if (var1.getEyePosition().distanceToSqr(var2.getBoundingBox().getCenter()) > var11 * var11) {
         if (++this.f_dk > 60) {
            if (this.f_dk > 260) {
               this.f_dk = 0;
            }

            return false;
         }
      } else {
         this.f_dk = 0;
      }

      this.b(com.duelsenjoyer.client.Lang.a("Mob nearby") + ": " + var2.getName().getString());
      this.f_bv = null;
      this.x(var1);
      if (this.f_X.get() == AncientDebrisFarmer.I_c.WallOff && this.f_O.get() && this.a(var1, var2)) {
         this.f_aU = "Walling off a mob";
         return true;
      }

      this.f_aU = "Fighting";
      float[] var12 = RotationUtil.a(var1.getEyePosition(), var2.getBoundingBox().getCenter());
      float var13 = this.b(var1, var12[0], var12[1]);
      if (var13 < 25.0F
         && var1.getEyePosition().distanceToSqr(var2.getBoundingBox().getCenter()) <= var11 * var11
         && var1.getAttackStrengthScale(0.5F) >= 0.92F
         && var1.hasLineOfSight(var2)) {
         this.mc.gameMode.attack(var1, var2);
         com.duelsenjoyer.client.util.EntityUtil.a(var1);
      }

      return true;
   }

   private boolean a(LocalPlayer var1, Entity var2) {
      double var3 = var2.getX() - var1.getX();
      double var5 = var2.getZ() - var1.getZ();
      Direction var7 = Math.abs(var3) > Math.abs(var5) ? (var3 > 0.0 ? Direction.EAST : Direction.WEST) : (var5 > 0.0 ? Direction.SOUTH : Direction.NORTH);
      BlockPos var8 = this.f(var1).relative(var7);

      for (BlockPos var12 : new BlockPos[]{var8, var8.above()}) {
         if (this.f_aF.b(var12.getX(), var12.getY(), var12.getZ()) && !var2.getBoundingBox().intersects(new AABB(var12))) {
            return this.i(var1, var12);
         }
      }

      return false;
   }

   private boolean J(LocalPlayer var1) {
      if (this.f_bS) {
         this.f_bv = null;
         this.x(var1);
         this.f_aU = "Eating";
         ItemStack var6 = var1.getMainHandItem();
         boolean var7 = var6.has(DataComponents.POTION_CONTENTS);
         boolean var8 = var1.getFoodData().getFoodLevel() > this.f_bW && !var1.isUsingItem()
            || !var6.has(DataComponents.FOOD) && !var7
            || this.f_aR - this.f_bV > 100L
            || var1.isInLava() && !var7;
         if (!var8 && CombatTimingUtil.a(this, 50, 3)) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, true);
            if (!var1.isUsingItem() && (this.f_aR - this.f_bV) % 5L == 0L) {
               this.mc.gameMode.useItem(var1, InteractionHand.MAIN_HAND);
            }

            return true;
         } else {
            this.B();
            return false;
         }
      } else if (this.f_aR % 5L == 0L && !var1.isUsingItem()) {
         int var2 = var1.getFoodData().getFoodLevel();
         float var3 = var1.getHealth() + var1.getAbsorptionAmount();
         int var4 = -1;
         if (var3 <= this.f_S.get().intValue()) {
            var4 = this.b(var1, var0 -> var0.is(Items.GOLDEN_APPLE) || var0.is(Items.ENCHANTED_GOLDEN_APPLE), var3 <= 6.0F);
         }

         boolean var5 = var2 <= this.f_R.get() || this.f_bZ && var2 < 20;
         if (var4 < 0 && var5 && var2 < 20) {
            var4 = this.b(var1, AncientDebrisFarmer::e, false);
            if (var4 < 0 && var2 <= 6) {
               var4 = this.b(var1, var0 -> var0.is(Items.GOLDEN_APPLE), false);
            }

            if (var4 < 0 && var2 <= 6 && this.f_aR % 600L == 0L) {
               this.b(com.duelsenjoyer.client.Lang.a("No food left"));
            }
         }

         return var4 >= 0 && this.a(var1, var4, var2);
      } else {
         return false;
      }
   }

   private boolean a(LocalPlayer var1, int var2, int var3) {
      if (!CombatTimingUtil.a(this, 50, 3)) {
         return false;
      }

      int var4 = var1.getInventory().getSelectedSlot();
      this.f_bT = -1;
      if (var2 < 9) {
         InventoryUtil.a(var2);
      } else {
         if (!InventoryUtil.a(var2, var4)) {
            CombatTimingUtil.a(this);
            return false;
         }

         this.f_bT = var2;
         this.f_bU = var4;
      }

      this.f_bv = null;
      this.f_bS = true;
      this.f_bV = this.f_aR;
      this.f_bW = var3;
      ItemStack var5 = var1.getMainHandItem();
      if (var5.is(Items.GOLDEN_APPLE) || var5.is(Items.ENCHANTED_GOLDEN_APPLE) || var5.has(DataComponents.POTION_CONTENTS)) {
         this.f_bW = -1;
      }

      com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, true);
      this.mc.gameMode.useItem(var1, InteractionHand.MAIN_HAND);
      return true;
   }

   private static boolean d(ItemStack var0) {
      PotionContents var1 = (PotionContents)var0.get(DataComponents.POTION_CONTENTS);
      if (var1 != null && var0.is(Items.POTION)) {
         for (MobEffectInstance var3 : var1.getAllEffects()) {
            if (var3.getEffect().equals(MobEffects.FIRE_RESISTANCE)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean e(ItemStack var0) {
      if (!var0.has(DataComponents.FOOD)) {
         return false;
      }

      Item var1 = var0.getItem();
      return var1 != Items.GOLDEN_APPLE
         && var1 != Items.ENCHANTED_GOLDEN_APPLE
         && var1 != Items.ROTTEN_FLESH
         && var1 != Items.SPIDER_EYE
         && var1 != Items.POISONOUS_POTATO
         && var1 != Items.PUFFERFISH
         && var1 != Items.CHICKEN
         && var1 != Items.CHORUS_FRUIT
         && var1 != Items.SUSPICIOUS_STEW;
   }

   private int b(LocalPlayer var1, Predicate<ItemStack> var2, boolean var3) {
      int var4 = -1;

      for (int var5 = 0; var5 < 36; var5++) {
         ItemStack var6 = var1.getInventory().getItem(var5);
         if (!var6.isEmpty() && var2.test(var6) && !a(var5, var6)) {
            if (var3 && var6.is(Items.ENCHANTED_GOLDEN_APPLE)) {
               return var5;
            }

            if (var4 < 0) {
               var4 = var5;
            }
         }
      }

      return var4;
   }

   private void B() {
      this.f_bS = false;
      com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, a(this.mc.options.keyUse));
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.mc.gameMode != null) {
         if (var1.isUsingItem()) {
            this.mc.gameMode.releaseUsingItem(var1);
         }

         if (this.f_bT >= 0) {
            InventoryUtil.a(this.f_bT, this.f_bU);
         }
      }

      this.f_bT = -1;
      CombatTimingUtil.a(this);
   }

   private boolean K(LocalPlayer var1) {
      if (this.f_bX >= 0) {
         this.f_aU = "Dropping junk";
         this.f_bv = null;
         this.x(var1);
         float var6 = var1.getYRot();
         if (!this.f_aQ.isEmpty()) {
            BlockPos var8 = this.f_aQ.peekFirst();
            var6 = (float)(Math.toDegrees(Math.atan2(var8.getZ() + 0.5 - var1.getZ(), var8.getX() + 0.5 - var1.getX())) - 90.0);
         }

         this.a(var1, var6, 10.0F);
         if (this.f_aR - this.f_bY >= 4L) {
            InventoryUtil.a(this.f_bX, 1, ContainerInput.THROW);
            this.f_bX = -1;
         }

         return true;
      } else if (this.f_aa.get()
         && this.f_aR % 20L == 0L
         && var1.getInventory().getFreeSlot() < 0
         && this.L(var1) <= 0
         && (this.f_bc == AncientDebrisFarmer.I_f.DEBRIS || this.f_bc == AncientDebrisFarmer.I_f.COLLECT || this.f_aM > 0 || this.B(var1) != null || !this.b() && this.f_aG.d() > 0)) {
         int var2 = 0;

         for (int var3 = 0; var3 < 36; var3++) {
            if (this.c(var1.getInventory().getItem(var3))) {
               var2 += var1.getInventory().getItem(var3).getCount();
            }
         }

         int var7 = -1;

         for (int var4 = 35; var4 >= 0; var4--) {
            ItemStack var5 = var1.getInventory().getItem(var4);
            if (!var5.isEmpty()
               && !var5.is(Items.ANCIENT_DEBRIS)
               && this.f_ab.get().contains(var5.getItem())
               && (!this.c(var5) || var2 - var5.getCount() >= this.f_Q.get())) {
               var7 = var4;
               break;
            }
         }

         if (var7 >= 0) {
            this.f_bX = var7;
            this.f_bY = this.f_aR;
            return true;
         } else if (this.L(var1) == 0) {
            this.a(com.duelsenjoyer.client.Lang.a("Inventory full"));
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private int L(LocalPlayer var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4.isEmpty() || var4.is(Items.ANCIENT_DEBRIS) && var4.getCount() < var4.getMaxStackSize()) {
            var2++;
         }
      }

      return var2;
   }

   private void a(String var1) {
      this.a(com.duelsenjoyer.client.Lang.a("Debris farmer stopped"), var1, -42418);
      this.a(var1);
      this.disable();
   }

   private void b(String var1) {
      if (!var1.equals(this.f_aV) || System.currentTimeMillis() > this.f_aW) {
         this.a(this.title, var1, -42418);
      }

      this.f_aV = var1;
      this.f_aW = System.currentTimeMillis() + 4000L;
   }

   private void a(String var1, String var2, int var3) {
      if (this.f_aE.get()) {
         com.duelsenjoyer.client.module.social.NotificationToastRenderer.a(var1, var2, var3);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.mc.player != null) {
         this.f_aI.d();
      }

      if (this.f_v.get() && this.mc.player != null) {
         if (this.f_bh != null) {
            for (int var2 = this.f_bi; var2 < this.f_bh.size() && var2 < this.f_bi + 24; var2++) {
               com.duelsenjoyer.client.util.world.WorldC.I_f var3 = this.f_bh.get(var2);
               BlockPos var4 = var3.a();
               Render3DUtil.a(
                  new AABB(var4.getX() + 0.3, var4.getY(), var4.getZ() + 0.3, var4.getX() + 0.7, var4.getY() + 0.06, var4.getZ() + 0.7),
                  1432404223,
                  0,
                  0.0F,
                  false
               );
            }
         }

         if (this.f_bv != null) {
            Render3DUtil.a(new AABB(this.f_bv).inflate(0.002), 872393267, -855659981, 2.0F, false);
         }

         if (this.f_bc == AncientDebrisFarmer.I_f.DEBRIS && this.f_bd != null) {
            Render3DUtil.a(new AABB(this.f_bd).inflate(0.004), 587157552, -45008, 2.0F, true);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_aA.get() && !this.mc.gui.hud.isHidden() && this.mc.player != null) {
         GuiGraphicsExtractor var2 = var1.f_a;
         long var3 = (System.currentTimeMillis() - this.f_aT) / 1000L;
         String var5 = com.duelsenjoyer.client.Lang.a(this.f_aU);
         String var6 = com.duelsenjoyer.client.Lang.a("Debris")
            + ": "
            + this.f_aX
            + "  ·  "
            + com.duelsenjoyer.client.Lang.a("in inventory")
            + ": "
            + Math.max(0, this.f_aY);
         String var7 = (
               this.b()
                  ? com.duelsenjoyer.client.Lang.a("Legit")
                     + " · Y "
                     + this.f_r.get()
                     + (this.f_aM > 0 ? " · " + com.duelsenjoyer.client.Lang.a("in sight") + ": " + this.f_aM : "")
                  : com.duelsenjoyer.client.Lang.a("Known") + ": " + this.f_aG.d()
            )
            + "  ·  "
            + String.format(Locale.ROOT, "%d:%02d:%02d", var3 / 3600L, var3 / 60L % 60L, var3 % 60L)
            + (this.f_aZ > 0 ? "  ·  " + com.duelsenjoyer.client.Lang.a("Lava") + ": " + this.f_aZ : "");
         long var8 = System.currentTimeMillis();

         while (!this.f_cA.isEmpty() && var8 - this.f_cA.peekFirst() > 60000L) {
            this.f_cA.removeFirst();
         }

         double var10 = Math.max(0.016666666666666666, Math.min(1.0, (var8 - this.f_aT) / 60000.0));
         double var12 = Math.max(0.016666666666666666, (var8 - this.f_aT) / 3600000.0);
         String var14 = String.format(Locale.ROOT, "%d ", Math.round(this.f_cA.size() / var10))
            + com.duelsenjoyer.client.Lang.a("blocks/min")
            + "  ·  "
            + String.format(Locale.ROOT, "%.1f ", this.f_aX / var12)
            + com.duelsenjoyer.client.Lang.a("debris/h")
            + "  ·  "
            + com.duelsenjoyer.client.Lang.a("mined")
            + ": "
            + this.f_cz;
         ItemStack var15 = this.mc.player.getMainHandItem();
         if (!var15.is(ItemTags.PICKAXES)) {
            int var16 = this.c(this.mc.player, Blocks.NETHERRACK.defaultBlockState());
            var15 = var16 >= 0 ? this.mc.player.getInventory().getItem(var16) : ItemStack.EMPTY;
         }

         String var28 = null;
         int var17 = -6514261;
         if (!var15.isEmpty() && var15.isDamageableItem()) {
            int var18 = a(var15);
            var28 = com.duelsenjoyer.client.Lang.a("Pickaxe")
               + ": "
               + var18
               + "/"
               + var15.getMaxDamage()
               + (b(var15) ? " · " + com.duelsenjoyer.client.Lang.a("Mending") : "")
               + (this.f_cU ? "  ·  " + com.duelsenjoyer.client.Lang.a("repairing") : "")
               + (this.f_dd >= 0.05 ? "  ·  " + com.duelsenjoyer.client.Lang.a("mined around") + ": " + Math.round(this.f_dd * 100.0) + "%" : "")
               + (this.f_cT > 0 ? "  ·  RTP: " + this.f_cT : "");
            if (var18 <= this.f_Z.get() * 2 || var18 <= this.f_ae.get() && !this.f_cU && b(var15)) {
               var17 = -42418;
            }
         }

         boolean var29 = this.f_aV != null && var8 < this.f_aW;
         float var19 = Math.max(Math.max(Render2DUtil.a(this.title), Render2DUtil.a(var5)), Math.max(Math.max(Render2DUtil.a(var6), Render2DUtil.a(var7)), Render2DUtil.a(var14)) * 0.85F);
         if (var28 != null) {
            var19 = Math.max(var19, Render2DUtil.a(var28) * 0.85F);
         }

         if (var29) {
            var19 = Math.max(var19, Render2DUtil.a(this.f_aV) * 0.85F);
         }

         var19 += 20.0F;
         float var20 = var28 != null ? 9.5F : 0.0F;
         float var21 = (var29 ? 67.5F : 56.5F) + var20;
         float var22 = var2.guiWidth();
         float var23 = var2.guiHeight();
         AncientDebrisFarmer.I_a var24 = this.f_aB.get();
         float var25 = var24 != AncientDebrisFarmer.I_a.TopLeft && var24 != AncientDebrisFarmer.I_a.BottomLeft ? var22 - this.f_aC.get().intValue() - var19 : this.f_aC.get().intValue();
         float var26 = var24 != AncientDebrisFarmer.I_a.TopLeft && var24 != AncientDebrisFarmer.I_a.TopRight ? var23 - this.f_aD.get().intValue() - var21 : this.f_aD.get().intValue();
         int var27 = var29 ? -42418 : com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         Render2DUtil.b(var2, var25, var26, var25 + var19, var26 + var21, 6.0F, var27, 0.92F);
         Render2DUtil.a(var2, var25 + 8.0F, var26 + 8.5F, 2.2F, var27);
         Render2DUtil.b(var2, this.title, var25 + 14.0F, var26 + 4.5F, 1.0F, -723976);
         Render2DUtil.b(var2, var5, var25 + 8.0F, var26 + 16.0F, 0.9F, -723976);
         Render2DUtil.b(var2, var6, var25 + 8.0F, var26 + 26.0F, 0.85F, -6514261);
         Render2DUtil.b(var2, var7, var25 + 8.0F, var26 + 35.5F, 0.85F, -6514261);
         Render2DUtil.b(var2, var14, var25 + 8.0F, var26 + 45.0F, 0.85F, com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000);
         if (var28 != null) {
            Render2DUtil.b(var2, var28, var25 + 8.0F, var26 + 54.5F, 0.85F, var17);
         }

         if (var29) {
            Render2DUtil.b(var2, "! " + this.f_aV, var25 + 8.0F, var26 + 55.5F + var20, 0.85F, -42418);
         }
      }
   }

   public enum I_a {
      TopLeft,
      TopRight,
      BottomLeft,
      BottomRight;
   }

   public enum I_b {
      ExposedOnly,
      Everything;
   }

   public enum I_c {
      Fight,
      WallOff,
      Ignore;
   }

   public enum I_d {
      Legit,
      Unlegit;
   }

   private enum I_e {
      NONE,
      WAIT,
      ARRIVED;
   }

   private enum I_f {
      NONE,
      EXPLORE,
      DEBRIS,
      COLLECT,
      RETREAT,
      ORE;
   }
}
