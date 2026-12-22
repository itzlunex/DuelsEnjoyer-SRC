package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.module.social.NotificationToastRenderer;
import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.Render3DUtil;
import com.duelsenjoyer.client.util.RotationUtil;
import com.duelsenjoyer.client.util.Keybind;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoMineout extends com.duelsenjoyer.client.module.Module {
   private static final Pattern f_m = Pattern.compile("(-?\\d+)\\s*[ ,;]\\s*(-?\\d+)\\s*[ ,;]\\s*(-?\\d+)");
   private static final int f_n = 262144;
   private static final int f_o = 16384;
   private static final int f_p = 900;
   private final com.duelsenjoyer.client.setting.SettingGroup f_q = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.SettingGroup f_r = this.settings.createGroup("Bot");
   private final com.duelsenjoyer.client.setting.SettingGroup f_s = this.settings.createGroup("Tools");
   private final com.duelsenjoyer.client.setting.SettingGroup f_t = this.settings.createGroup("Safety");
   private final com.duelsenjoyer.client.setting.SettingGroup f_u = this.settings.createGroup("Display");
   private final com.duelsenjoyer.client.setting.Setting<String> f_v = this.f_q
      .add(new StringSetting.Builder().name("corner-a").description("First corner as \"x y z\". Set it with the key below or type the coordinates.").defaultValue("").onChanged(var1 -> this.d()).build());
   private final com.duelsenjoyer.client.setting.Setting<String> f_w = this.f_q
      .add(
         new StringSetting.Builder()
            .name("corner-b")
            .description("Opposite corner as \"x y z\". Every block in the box between A and B (inclusive) gets mined.")
            .defaultValue("")
            .onChanged(var1 -> this.d())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoMineout.I_a> f_x = this.f_q
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("corner-from"))
                     .title("Corner Keys Use"))
                  .description("Looked At Block = the block under your crosshair (falls back to the block you stand on). Standing Block = the block under your feet."))
               .defaultValue(AutoMineout.I_a.LookedAtBlock))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Keybind> f_y = this.f_q
      .add(new com.duelsenjoyer.client.setting.KeybindSetting.Builder().name("set-corner-a-key").title("Set Corner A Key").description("Sets corner A (module must be on).").onPress(() -> this.a(true)).build());
   private final com.duelsenjoyer.client.setting.Setting<Keybind> f_z = this.f_q
      .add(new com.duelsenjoyer.client.setting.KeybindSetting.Builder().name("set-corner-b-key").title("Set Corner B Key").description("Sets corner B (module must be on).").onPress(() -> this.a(false)).build());
   private final com.duelsenjoyer.client.setting.Setting<Keybind> f_A = this.f_q
      .add(new com.duelsenjoyer.client.setting.KeybindSetting.Builder().name("pause-key").title("Start / Pause Key").description("Starts, pauses and resumes the bot.").onPress((Runnable)this::c).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("auto-start")
            .description("Starts right away when the module is turned on (and when both corners are set). Off = wait for the Start / Pause key.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("3x3-mode")
            .title("3x3 Mode")
            .description(
               "Only mines the middle block of every 3x3 cell (cells counted from the lowest x/z corner) - for a 3x3 tool or another client that removes the 8 blocks around it. Make the area a multiple of 3 wide."
            )
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("3x3-hit-from-above")
            .title("3x3: Hit From Above")
            .description("Hits the middle block on its top face, so a 3x3 tool clears a flat 3x3 layer (from the side it would clear a wall).")
            .defaultValue(true)
            .visible(this.f_C::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Block>> f_E = this.f_q
      .add(new com.duelsenjoyer.client.setting.BlockListSetting.Builder().name("ignore-blocks").description("Blocks in the area that are left alone (e.g. torches, chests).").buildSetting());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("human-mode")
            .description("Moves like a person: slower, shaky rotations with small overshoots and corrections, varied walking, short random pauses.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_G = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("rotation-speed")
            .description("How fast the head turns to the next block, degrees per tick (random inside the span). Human mode uses about 60% of it.")
            .defaultValue(30.0, 50.0)
            .range(5.0, 180.0)
            .sliderRange(5.0, 120.0)
            .unit("°/t")
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_H = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("block-delay")
            .title("Delay Between Blocks")
            .description("Ticks to wait after each block (random inside the span).")
            .defaultValue(1.0, 3.0)
            .range(0.0, 40.0)
            .sliderRange(0.0, 20.0)
            .unit("ticks")
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_I = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("human-pauses")
            .description("Human mode: now and then (about every 4th block) it stops for this long, like someone looking around.")
            .defaultValue(8.0, 30.0)
            .range(0.0, 200.0)
            .sliderRange(0.0, 100.0)
            .unit("ticks")
            .visible(this.f_F::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J = this.f_r
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("sprint").description("Sprints on longer walks.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_K = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-drop")
            .description("Highest drop the bot walks down. 3 = still no fall damage.")
            .defaultValue(Integer.valueOf(3))
            .range(1, 3)
            .sliderRange(1, 3)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("tools-from-inventory")
            .description("Also takes tools from the main inventory (swapped into the hand slot).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_M = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-durability")
            .title("Stop At Durability")
            .description("Never uses a tool with this little durability left; stops when only such a tool could mine the block.")
            .defaultValue(Integer.valueOf(10))
            .range(0, 200)
            .sliderRange(0, 50)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_N = this.f_t
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("min-health")
            .description("Stops when health + absorption drops to this many hearts.")
            .defaultValue(Double.valueOf(5.0))
            .range(0.0, 20.0)
            .sliderRange(0.0, 10.0)
            .decimalPlaces(1)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O = this.f_t
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("stop-when-full").title("Stop When Inventory Full").description("Stops when no inventory slot is free.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<AutoMineout.I_b> f_P = this.f_t
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("player-nearby"))
                  .description("What to do while another (non-friend) player is close: Pause = waits until they are gone, Stop = stops the bot."))
               .defaultValue(AutoMineout.I_b.Pause))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_Q = this.f_t
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("player-range")
            .description("How close a player must be.")
            .defaultValue(Double.valueOf(24.0))
            .range(4.0, 128.0)
            .sliderRange(4.0, 64.0)
            .decimalPlaces(0)
            .visible(() -> this.f_P.get() != AutoMineout.I_b.Ignore)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_R = this.f_t
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pause-in-menus").description("Pauses while a menu, chat or inventory is open.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_S = this.f_u
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-area").description("Draws the area, the current block and the walking path.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_T = this.f_u
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("progress-hud").description("Small progress card on screen.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_U = this.f_u
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("hud-x")
            .description("Horizontal position of the card in % of the screen width.")
            .defaultValue(Integer.valueOf(1))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(this.f_T::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_V = this.f_u
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("hud-y")
            .description("Vertical position of the card in % of the screen height.")
            .defaultValue(Integer.valueOf(35))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(this.f_T::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_W = this.f_u
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("toasts").description("Notification cards for start, finish and stops.").defaultValue(true).build());
   private final com.duelsenjoyer.client.util.pathing.PathingC f_X = new com.duelsenjoyer.client.util.pathing.PathingC(this);
   private final com.duelsenjoyer.client.util.pathing.PathingD f_Y = new com.duelsenjoyer.client.util.pathing.PathingD();
   private BlockPos f_Z;
   private BlockPos f_aa;
   private List<BlockPos>[] f_ab;
   private boolean[] f_ac;
   private final LongOpenHashSet f_ad = new LongOpenHashSet();
   private final Long2IntOpenHashMap f_ae = new Long2IntOpenHashMap();
   private AutoMineout.I_c f_af = AutoMineout.I_c.Idle;
   private boolean f_ag;
   private boolean f_ah;
   private String f_ai = "Set corner A and B";
   private String f_aj = "";
   private int f_ak;
   private int f_al;
   private int f_am;
   private int f_an;
   private int f_ao;
   private BlockPos f_ap;
   private int f_aq;
   private int f_ar;
   private int f_as;
   private int f_at;
   private boolean f_au;

   public AutoMineout() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "auto-mineout",
         "Auto Mineout",
         "Bot that mines out an area you mark with two corners: walks and positions itself, mines layer by layer with rotations. 3x3 and Human modes."
      );
   }

   @Override
   public void onActivate() {
      this.f_af = AutoMineout.I_c.Idle;
      this.f_ag = false;
      this.f_ah = false;
      if (this.e()) {
         if (this.f_B.get()) {
            this.a();
         } else {
            this.f_ai = "Ready - press the Start / Pause key";
         }
      } else {
         this.f_ai = "Set corner A and B";
         this.a(com.duelsenjoyer.client.Lang.a("Set corner A and B (keys in the settings) or type the coordinates."));
      }
   }

   @Override
   public void onDeactivate() {
      this.b();
      this.f_ag = false;
      this.f_af = AutoMineout.I_c.Idle;
   }

   private void a() {
      if (!this.e()) {
         this.f_ai = "Set corner A and B";
      } else {
         long var1 = (long)(this.f_aa.getX() - this.f_Z.getX() + 1) * (this.f_aa.getY() - this.f_Z.getY() + 1) * (this.f_aa.getZ() - this.f_Z.getZ() + 1);
         if (var1 > 262144L) {
            this.error(com.duelsenjoyer.client.Lang.a("Area too big (%d blocks, max %d). Split it into smaller parts."), var1, 262144);
            this.f_ai = "Area too big";
         } else {
            int var3 = this.f_aa.getY() - this.f_Z.getY() + 1;
            List[] var4 = new List[var3];

            for (int var5 = 0; var5 < var3; var5++) {
               var4[var5] = new ArrayList();
            }

            this.f_ab = var4;
            this.f_ac = new boolean[var3];
            this.f_ad.clear();
            this.f_ae.clear();
            this.f_ak = 0;
            this.f_al = 0;
            this.f_am = 0;
            this.f_an = 0;
            this.f_ao = var3 - 1;
            this.f_ap = null;
            this.f_as = 0;
            this.f_ag = true;
            this.f_ah = false;
            this.f_af = AutoMineout.I_c.Scan;
            this.f_ai = "Scanning area";
            this.a(
               "Started",
               String.format(
                  Locale.ROOT,
                  "%d x %d x %d%s",
                  this.f_aa.getX() - this.f_Z.getX() + 1,
                  var3,
                  this.f_aa.getZ() - this.f_Z.getZ() + 1,
                  this.f_C.get() ? " - 3x3" : ""
               )
            );
         }
      }
   }

   private void a(String var1) {
      this.b();
      this.f_ag = false;
      this.f_af = AutoMineout.I_c.Idle;
      this.f_ai = "Stopped";
      this.f_aj = var1;
      this.warning(com.duelsenjoyer.client.Lang.a("Stopped: %s"), com.duelsenjoyer.client.Lang.a(var1));
      this.a("Stopped", com.duelsenjoyer.client.Lang.a(var1));
   }

   private void b() {
      this.f_X.c();
      this.f_Y.e();
      com.duelsenjoyer.client.util.pathing.PathingA.a();
   }

   private void c() {
      if (!this.f_ag) {
         this.a();
      } else {
         this.f_ah = !this.f_ah;
         if (this.f_ah) {
            this.b();
            this.f_ai = "Paused";
         } else {
            this.f_af = this.f_af == AutoMineout.I_c.Scan ? AutoMineout.I_c.Scan : AutoMineout.I_c.Plan;
            this.f_as = 0;
         }

         this.a(com.duelsenjoyer.client.Lang.a(this.f_ah ? "Paused." : "Resumed."));
      }
   }

   private void d() {
      if (this.f_ag) {
         this.b();
         this.f_ag = false;
         this.f_af = AutoMineout.I_c.Idle;
         this.f_ai = "Area changed";
      }
   }

   private void a(boolean var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.gui.screen() == null) {
         BlockPos var3 = null;
         if (this.f_x.get() == AutoMineout.I_a.LookedAtBlock && this.mc.hitResult instanceof BlockHitResult var4 && var4.getType() == Type.BLOCK) {
            var3 = var4.getBlockPos();
         }

         if (var3 == null) {
            var3 = com.duelsenjoyer.client.util.pathing.PathingD.a(var2).below();
         }

         String var6 = var3.getX() + " " + var3.getY() + " " + var3.getZ();
         (var1 ? this.f_v : this.f_w).set(var6);
         this.info(com.duelsenjoyer.client.Lang.a("Corner %s = %s"), var1 ? "A" : "B", var6);
         if (!this.f_ag && this.e() && this.f_B.get()) {
            this.a();
         }
      }
   }

   private boolean e() {
      BlockPos var1 = b(this.f_v.get());
      BlockPos var2 = b(this.f_w.get());
      if (var1 != null && var2 != null) {
         this.f_Z = new BlockPos(Math.min(var1.getX(), var2.getX()), Math.min(var1.getY(), var2.getY()), Math.min(var1.getZ(), var2.getZ()));
         this.f_aa = new BlockPos(Math.max(var1.getX(), var2.getX()), Math.max(var1.getY(), var2.getY()), Math.max(var1.getZ(), var2.getZ()));
         return true;
      } else {
         this.f_Z = var1;
         this.f_aa = var2;
         return false;
      }
   }

   private static BlockPos b(String var0) {
      if (var0 == null) {
         return null;
      }

      Matcher var1 = f_m.matcher(var0.trim());
      if (!var1.find()) {
         return null;
      }

      try {
         return new BlockPos(Integer.parseInt(var1.group(1)), Integer.parseInt(var1.group(2)), Integer.parseInt(var1.group(3)));
      } catch (NumberFormatException var3) {
         return null;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         this.f_Y.f_g.e();
         if (this.f_ag && !this.f_ah) {
            if (this.f_af != AutoMineout.I_c.Done) {
               if (com.duelsenjoyer.client.util.pathing.PathingF.a((float)(this.f_N.get() * 2.0))) {
                  this.a("low health");
               } else if (com.duelsenjoyer.client.util.pathing.PathingF.a()) {
                  this.a("lava next to you");
               } else if (com.duelsenjoyer.client.util.pathing.PathingF.b(this.f_K.get().intValue() + 1.5)) {
                  this.a("falling");
               } else {
                  if (--this.f_at <= 0) {
                     this.f_at = 10;
                     if (this.f_O.get() && com.duelsenjoyer.client.util.pathing.PathingG.b()) {
                        this.a("inventory full");
                        return;
                     }

                     Player var3 = this.f_P.get() == AutoMineout.I_b.Ignore ? null : com.duelsenjoyer.client.util.pathing.PathingF.a(this.f_Q.get());
                     if (var3 != null && this.f_P.get() == AutoMineout.I_b.Stop) {
                        this.a("a player came close");
                        return;
                     }

                     if (var3 != null != this.f_au) {
                        this.f_au = var3 != null;
                        if (this.f_au) {
                           this.a(com.duelsenjoyer.client.Lang.a("%s is close - waiting."), var3.getName().getString());
                        }
                     }
                  }

                  if (this.f_au || this.f_R.get() && this.mc.gui.screen() != null) {
                     this.b();
                     if (this.f_af == AutoMineout.I_c.Move || this.f_af == AutoMineout.I_c.Mine || this.f_af == AutoMineout.I_c.Settle) {
                        this.f_af = AutoMineout.I_c.Plan;
                     }

                     this.f_ai = this.f_au ? "Waiting - player nearby" : "Paused in menu";
                  } else if (++this.f_as > 900) {
                     this.a("no progress for 45 s");
                  } else {
                     switch (this.f_af) {
                        case Scan:
                           this.t();
                           break;
                        case Plan:
                           this.a(var2);
                           break;
                        case Move:
                           this.b(var2);
                           break;
                        case Settle:
                           this.c(var2);
                           break;
                        case Mine:
                           this.d(var2);
                           break;
                        case Wait:
                           com.duelsenjoyer.client.util.pathing.PathingA.a(false);
                           if (--this.f_aq <= 0) {
                              this.f_af = AutoMineout.I_c.Plan;
                           }
                     }
                  }
               }
            }
         }
      }
   }

   private void t() {
      int var1 = this.f_aa.getX() - this.f_Z.getX() + 1;
      int var2 = this.f_aa.getZ() - this.f_Z.getZ() + 1;
      int var3 = this.f_ab.length;
      int var4 = var1 * var2 * var3;
      int var5 = Math.min(var4, this.f_ak + 16384);
      MutableBlockPos var6 = new MutableBlockPos();

      for (int var7 = this.f_ak; var7 < var5; var7++) {
         if (this.f_al < 100
            && com.duelsenjoyer.client.util.pathing.PathingH.b(
                  var6.set(this.f_Z.getX() + var7 % (var1 * var2) % var1, this.f_Z.getY() + var7 / (var1 * var2), this.f_Z.getZ() + var7 % (var1 * var2) / var1)
               )
               == null) {
            this.f_al++;
            var5 = var7;
            break;
         }

         int var8 = var7 / (var1 * var2);
         int var9 = var7 % (var1 * var2);
         var6.set(this.f_Z.getX() + var9 % var1, this.f_Z.getY() + var8, this.f_Z.getZ() + var9 / var1);
         if (this.a(var6)) {
            this.f_ab[var8].add(var6.immutable());
            this.f_am++;
         }
      }

      this.f_ak = var5;
      this.f_ai = "Scanning area";
      if (var5 >= var4) {
         this.f_af = AutoMineout.I_c.Plan;
         if (this.f_am == 0) {
            this.x();
         }
      }
   }

   private boolean a(BlockPos var1) {
      if (!this.f_C.get() || Math.floorMod(var1.getX() - this.f_Z.getX(), 3) == 1 && Math.floorMod(var1.getZ() - this.f_Z.getZ(), 3) == 1) {
         BlockState var2 = com.duelsenjoyer.client.util.pathing.PathingH.b(var1);
         return var2 != null && !var2.isAir() && var2.getFluidState().isEmpty() && !(var2.getDestroySpeed(this.mc.level, var1) < 0.0F)
            ? !this.f_E.get().contains(var2.getBlock())
            : false;
      } else {
         return false;
      }
   }

   private void a(LocalPlayer var1) {
      com.duelsenjoyer.client.util.pathing.PathingA.a(false);
      if (!var1.onGround()) {
         this.f_ai = "Landing";
      } else {
         List var2 = null;

         while (this.f_ao >= 0) {
            var2 = this.f_ab[this.f_ao];
            this.a(var2);
            if (this.b(var2)) {
               break;
            }

            if (!this.f_ac[this.f_ao]) {
               this.f_ac[this.f_ao] = true;
               boolean var3 = this.y();
               this.a(this.f_ao);
               if (this.b(var2)) {
                  this.f_ac[this.f_ao] = !var3;
                  break;
               }
            }

            this.f_ao--;
            this.f_as = 0;
         }

         if (this.f_ao < 0) {
            this.x();
         } else {
            Vec3 var9 = var1.getEyePosition();
            List<BlockPos> var4 = this.a(var2, var9, 12);

            for (BlockPos var6 : var4) {
               if (com.duelsenjoyer.client.util.pathing.PathingH.h(var6)) {
                  if (com.duelsenjoyer.client.util.pathing.PathingH.g(var6)) {
                     this.a(var6, "fluid");
                  } else if (this.a(var1, var6)) {
                     this.c(var6);
                     return;
                  }
               }
            }

            int var10 = 0;

            for (BlockPos var7 : var4) {
               if (!this.f_ad.contains(var7.asLong())) {
                  if (++var10 > 2) {
                     break;
                  }

                  this.v();
                  BlockPos var8 = var7;
                  if (this.f_Y.a(var2x -> this.a(var2x, var8), var7)) {
                     this.f_ap = var7;
                     this.f_af = AutoMineout.I_c.Move;
                     this.f_ai = "Walking";
                     return;
                  }

                  this.b(var7);
               }
            }

            this.f_ai = "Searching a way";
            this.f_aq = 5;
            this.f_af = AutoMineout.I_c.Wait;
         }
      }
   }

   private void a(List<BlockPos> var1) {
      for (int var2 = var1.size() - 1; var2 >= 0; var2--) {
         BlockPos var3 = (BlockPos)var1.get(var2);
         BlockState var4 = com.duelsenjoyer.client.util.pathing.PathingH.b(var3);
         if (var4 != null && (var4.isAir() || !var4.getFluidState().isEmpty() || this.f_E.get().contains(var4.getBlock()))) {
            var1.remove(var2);
            if (!this.f_ad.contains(var3.asLong())) {
               this.f_an++;
            }

            this.f_as = 0;
         }
      }
   }

   private boolean b(List<BlockPos> var1) {
      for (BlockPos var3 : var1) {
         if (!this.f_ad.contains(var3.asLong())) {
            return true;
         }
      }

      return false;
   }

   private void a(int var1) {
      List<BlockPos> var2 = this.f_ab[var1];
      LongOpenHashSet var3 = new LongOpenHashSet();

      for (BlockPos var5 : var2) {
         var3.add(var5.asLong());
      }

      MutableBlockPos var8 = new MutableBlockPos();
      int var9 = this.f_Z.getY() + var1;

      for (int var6 = this.f_Z.getX(); var6 <= this.f_aa.getX(); var6++) {
         for (int var7 = this.f_Z.getZ(); var7 <= this.f_aa.getZ(); var7++) {
            var8.set(var6, var9, var7);
            if (!var3.contains(var8.asLong()) && !this.f_ad.contains(var8.asLong()) && this.a(var8)) {
               var2.add(var8.immutable());
               this.f_am++;
            }
         }
      }
   }

   private List<BlockPos> a(List<BlockPos> var1, Vec3 var2, int var3) {
      ArrayList var4 = new ArrayList(var3);
      double[] var5 = new double[var3];

      for (BlockPos var7 : var1) {
         if (!this.f_ad.contains(var7.asLong())) {
            double var8 = var2.distanceToSqr(var7.getX() + 0.5, var7.getY() + 0.5, var7.getZ() + 0.5);
            int var10 = var4.size();
            if (var10 != var3 || !(var8 >= var5[var3 - 1])) {
               if (var10 == var3) {
                  var4.remove(var3 - 1);
                  var10--;
               }

               while (var10 > 0 && var5[var10 - 1] > var8) {
                  var5[var10] = var5[var10 - 1];
                  var10--;
               }

               var5[var10] = var8;
               var4.add(var10, var7);
            }
         }
      }

      return var4;
   }

   private void a(BlockPos var1, String var2) {
      if (this.f_ad.add(var1.asLong()) && !"fluid".equals(var2)) {
         this.warning(com.duelsenjoyer.client.Lang.a("Skipped %s (%s)."), d(var1), com.duelsenjoyer.client.Lang.a(var2));
      }
   }

   private void b(BlockPos var1) {
      int var2 = this.f_ae.addTo(var1.asLong(), 1) + 1;
      if (var2 >= 3) {
         this.a(var1, "can't reach it safely");
      }
   }

   private boolean a(BlockPos var1, BlockPos var2) {
      int var3 = var1.getX();
      int var4 = var1.getY();
      int var5 = var1.getZ();
      if (var3 != var2.getX() || var5 != var2.getZ() || var4 - 1 != var2.getY() && var4 != var2.getY() && var4 + 1 != var2.getY()) {
         if (this.f_C.get() && var4 - 1 == var2.getY() && this.a(var3, var5, var2)) {
            return false;
         }

         if (var3 == var2.getX() && var5 == var2.getZ() && com.duelsenjoyer.client.util.pathing.PathingH.i(var2)) {
            return false;
         }

         double var6 = var3 + 0.5;
         double var8 = var4 + 1.62;
         double var10 = var5 + 0.5;
         double var12 = com.duelsenjoyer.client.util.pathing.PathingC.a() - 0.3;
         double var14 = var6 - (var2.getX() + 0.5);
         double var16 = var8 - (var2.getY() + 0.5);
         double var18 = var10 - (var2.getZ() + 0.5);
         return var14 * var14 + var16 * var16 + var18 * var18 > (var12 + 0.6) * (var12 + 0.6)
            ? false
            : com.duelsenjoyer.client.util.pathing.PathingC.a(new Vec3(var6, var8, var10), var2, var12, false, this.u()) != null;
      } else {
         return false;
      }
   }

   private boolean a(LocalPlayer var1, BlockPos var2) {
      if (!var1.onGround()) {
         return false;
      }

      AABB var3 = var1.getBoundingBox();
      int var4 = Mth.floor(var3.minY - 0.05);
      int var5 = Mth.floor(var3.minX + 0.001);
      int var6 = Mth.floor(var3.maxX - 0.001);
      int var7 = Mth.floor(var3.minZ + 0.001);
      int var8 = Mth.floor(var3.maxZ - 0.001);

      for (int var9 = var5; var9 <= var6; var9++) {
         for (int var10 = var7; var10 <= var8; var10++) {
            if (var9 == var2.getX() && var10 == var2.getZ() && var4 == var2.getY()) {
               return false;
            }

            if (this.f_C.get() && var4 == var2.getY() && this.a(var9, var10, var2)) {
               return false;
            }

            if (var9 == var2.getX() && var10 == var2.getZ() && var2.getY() > var4 && com.duelsenjoyer.client.util.pathing.PathingH.i(var2)) {
               return false;
            }
         }
      }

      return var2.getY() > var4 && var2.getY() <= var4 + 2 && var2.getX() >= var5 && var2.getX() <= var6 && var2.getZ() >= var7 && var2.getZ() <= var8
         ? false
         : com.duelsenjoyer.client.util.pathing.PathingC.a(var1.getEyePosition(), var2, com.duelsenjoyer.client.util.pathing.PathingC.a() - 0.1, false, this.u()) != null;
   }

   private Direction u() {
      return this.f_C.get() && this.f_D.get() ? Direction.UP : null;
   }

   private boolean a(int var1, int var2, BlockPos var3) {
      return Math.floorDiv(var1 - this.f_Z.getX(), 3) == Math.floorDiv(var3.getX() - this.f_Z.getX(), 3)
         && Math.floorDiv(var2 - this.f_Z.getZ(), 3) == Math.floorDiv(var3.getZ() - this.f_Z.getZ(), 3);
   }

   private void v() {
      boolean var1 = this.f_F.get();
      this.f_Y.f_b = var1;
      this.f_Y.f_c = this.f_J.get();
      this.f_Y.f_d = var1 ? 360.0F : 600.0F;
      this.f_Y.f_a.f_a = this.f_K.get();
      this.f_Y.f_a.f_c = 3000;
      this.f_Y.f_a.f_f = com.duelsenjoyer.client.util.pathing.PathingC.a() + 0.6;
   }

   private void b(LocalPlayer var1) {
      if (this.f_ap != null && this.a(this.f_ap)) {
         com.duelsenjoyer.client.util.pathing.PathingD.I_a var2 = this.f_Y.g();
         switch (var2) {
            case ARRIVED:
               this.f_af = AutoMineout.I_c.Settle;
               this.f_ar = 2 + (this.f_F.get() ? ThreadLocalRandom.current().nextInt(5) : 0);
               this.f_ai = "Positioning";
               break;
            case STUCK:
               this.b(this.f_ap);
               this.f_af = AutoMineout.I_c.Plan;
               break;
            case FAILED:
               this.a(this.f_Y.f_h.isEmpty() ? "lost footing" : this.f_Y.f_h);
               break;
            case IDLE:
               this.f_af = AutoMineout.I_c.Plan;
         }
      } else {
         this.f_Y.e();
         this.f_af = AutoMineout.I_c.Plan;
      }
   }

   private void c(LocalPlayer var1) {
      com.duelsenjoyer.client.util.pathing.PathingA.a(false);
      if (--this.f_ar <= 0) {
         if (this.f_ap != null && this.a(var1, this.f_ap)) {
            this.c(this.f_ap);
         } else {
            if (this.f_ap != null) {
               this.b(this.f_ap);
            }

            this.f_af = AutoMineout.I_c.Plan;
         }
      }
   }

   private void c(BlockPos var1) {
      this.f_ap = var1;
      this.f_af = AutoMineout.I_c.Mine;
      this.f_ai = "Mining";
      boolean var2 = this.f_F.get();
      this.f_X.f_g = var2;
      this.f_X.f_j = this.u();
      this.f_X.f_d = true;
      this.f_X.f_e = this.f_L.get();
      this.f_X.f_f = this.f_M.get();
      float var3 = (float)this.f_G.randomDouble();
      this.f_X.f_a = var2 ? RotationUtil.I_f.a(var3 * 0.6F, 0.45F) : new RotationUtil.I_f(var3, 1.0F, 0.0F, true, false, true);
   }

   private void d(LocalPlayer var1) {
      com.duelsenjoyer.client.util.pathing.PathingA.a(false);
      if (this.f_ap == null) {
         this.f_af = AutoMineout.I_c.Plan;
      } else if (!this.a(this.f_ap)) {
         this.w();
      } else if (!this.b(var1, this.f_ap)) {
         this.f_X.c();
         this.f_af = AutoMineout.I_c.Plan;
      } else {
         com.duelsenjoyer.client.util.pathing.PathingC.I_b var2 = this.f_X.a(this.f_ap);
         if (var2 == com.duelsenjoyer.client.util.pathing.PathingC.I_b.DONE) {
            this.w();
         } else if (var2 == com.duelsenjoyer.client.util.pathing.PathingC.I_b.FAILED) {
            if (this.f_X.f_m) {
               this.a("tool about to break");
               return;
            }

            this.b(this.f_ap);
            this.f_X.c();
            this.f_af = AutoMineout.I_c.Plan;
         }
      }
   }

   private boolean b(LocalPlayer var1, BlockPos var2) {
      AABB var3 = var1.getBoundingBox();
      int var4 = Mth.floor(var3.minY - 0.05);
      if (var2.getY() == var4 || this.f_C.get() && var2.getY() == var4) {
         for (int var5 = Mth.floor(var3.minX + 0.001); var5 <= Mth.floor(var3.maxX - 0.001); var5++) {
            for (int var6 = Mth.floor(var3.minZ + 0.001); var6 <= Mth.floor(var3.maxZ - 0.001); var6++) {
               if (var5 == var2.getX() && var6 == var2.getZ() || this.f_C.get() && this.a(var5, var6, var2)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return true;
      }
   }

   private void w() {
      this.f_as = 0;
      BlockPos var1 = this.f_ap;
      this.f_ap = null;
      if (var1 != null && this.f_ao >= 0) {
         this.a(this.f_ab[this.f_ao]);
      }

      this.f_aq = this.f_H.randomInt();
      if (this.f_F.get() && ThreadLocalRandom.current().nextFloat() < 0.25F) {
         this.f_aq = this.f_aq + this.f_I.randomInt();
      }

      this.f_af = this.f_aq > 0 ? AutoMineout.I_c.Wait : AutoMineout.I_c.Plan;
      if (this.f_af == AutoMineout.I_c.Plan) {
         this.f_X.c();
      } else {
         RotationUtil.a(this);
      }
   }

   private void x() {
      this.b();
      this.f_ag = false;
      this.f_af = AutoMineout.I_c.Done;
      this.f_ai = "Done";
      String var1 = this.f_ad.isEmpty()
         ? com.duelsenjoyer.client.Lang.a("%d blocks mined", this.f_an)
         : com.duelsenjoyer.client.Lang.a("%d mined, %d skipped", this.f_an, this.f_ad.size());
      this.a(com.duelsenjoyer.client.Lang.a("Area done: %s."), var1);
      this.a("Done", var1);
      if (this.y()) {
         this.b("Part of the area was not loaded and could not be checked. Go closer and start again.");
      }
   }

   private boolean y() {
      if (this.f_Z != null && this.f_aa != null && this.mc.level != null) {
         for (int var1 = this.f_Z.getX() >> 4; var1 <= this.f_aa.getX() >> 4; var1++) {
            for (int var2 = this.f_Z.getZ() >> 4; var2 <= this.f_aa.getZ() >> 4; var2++) {
               if (!this.mc.level.hasChunk(var1, var2)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void a(String var1, String var2) {
      if (this.f_W.get()) {
         NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a(this.title) + " - " + com.duelsenjoyer.client.Lang.a(var1), var2, com.duelsenjoyer.client.theme.ThemeManager.f_b);
      }
   }

   private static String d(BlockPos var0) {
      return var0.getX() + " " + var0.getY() + " " + var0.getZ();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      this.f_Y.f();
      if (this.f_S.get()) {
         BlockPos var2 = b(this.f_v.get());
         BlockPos var3 = b(this.f_w.get());
         int var4 = com.duelsenjoyer.client.theme.ThemeManager.f_b;
         if (var2 != null && var3 != null) {
            AABB var5 = new AABB(
               Math.min(var2.getX(), var3.getX()),
               Math.min(var2.getY(), var3.getY()),
               Math.min(var2.getZ(), var3.getZ()),
               Math.max(var2.getX(), var3.getX()) + 1,
               Math.max(var2.getY(), var3.getY()) + 1,
               Math.max(var2.getZ(), var3.getZ()) + 1
            );
            Render3DUtil.a(var5, Render2DUtil.a(var4, 0.06F), Render2DUtil.a(var4, 0.9F), 2.0F, true);
            if (this.f_ag && this.f_ab != null && this.f_ao >= 0) {
               int var6 = this.f_Z.getY() + this.f_ao;
               AABB var7 = new AABB(var5.minX, var6, var5.minZ, var5.maxX, var6 + 1, var5.maxZ);
               Render3DUtil.a(var7, 0, Render2DUtil.a(-1, 0.35F), 1.0F, true);
            }
         } else {
            if (var2 != null) {
               Render3DUtil.a(new AABB(var2), Render2DUtil.a(var4, 0.25F), var4, 2.0F, true);
            }

            if (var3 != null) {
               Render3DUtil.a(new AABB(var3), Render2DUtil.a(var4, 0.25F), var4, 2.0F, true);
            }
         }

         if (this.f_ag && this.f_ap != null) {
            Render3DUtil.a(new AABB(this.f_ap), 1090506816, -12224, 2.0F, true);
         }

         List var10 = this.f_Y.c();
         if (this.f_ag && var10 != null && !var10.isEmpty()) {
            Vec3 var11 = null;

            for (int var12 = Math.max(0, this.f_Y.d() - 1); var12 < var10.size(); var12++) {
               BlockPos var8 = (BlockPos)var10.get(var12);
               Vec3 var9 = new Vec3(var8.getX() + 0.5, var8.getY() + 0.1, var8.getZ() + 0.5);
               if (var11 != null) {
                  Render3DUtil.a(var11, var9, -1056964609, 2.0F, true);
               }

               var11 = var9;
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_T.get() && !this.mc.gui.hud.isHidden()) {
         GuiGraphicsExtractor var2 = var1.f_a;
         float var3 = var2.guiWidth();
         float var4 = var2.guiHeight();
         float var5 = 150.0F;
         float var6 = 40.0F;
         float var7 = Mth.clamp(var3 * this.f_U.get().intValue() / 100.0F, 2.0F, var3 - var5 - 2.0F);
         float var8 = Mth.clamp(var4 * this.f_V.get().intValue() / 100.0F, 2.0F, var4 - var6 - 2.0F);
         int var9 = com.duelsenjoyer.client.theme.ThemeManager.f_b;
         Render2DUtil.b(var2, var7, var8, var7 + var5, var8 + var6, 6.0F, var9, 1.0F);
         String var10 = com.duelsenjoyer.client.Lang.a(this.title) + (this.f_ah ? "  (" + com.duelsenjoyer.client.Lang.a("paused") + ")" : "");
         Render2DUtil.a(var2, var10, var7 + 7.0F, var8 + 5.0F, -723976);
         float var11 = this.f_am <= 0 ? 0.0F : Math.min(1.0F, (float)this.f_an / this.f_am);
         String var12 = this.f_am <= 0 ? "" : String.format(Locale.ROOT, "%d/%d", this.f_an, this.f_am);
         Render2DUtil.a(var2, var12, var7 + var5 - 7.0F - Render2DUtil.a(var12), var8 + 5.0F, -6514261);
         Render2DUtil.c(var2, var7 + 7.0F, var8 + 17.0F, var7 + var5 - 7.0F, var8 + 20.0F, var11, var9, 1.0F);
         String var13 = com.duelsenjoyer.client.Lang.a(this.f_ai);
         if ("Stopped".equals(this.f_ai)) {
            var13 = var13 + ": " + com.duelsenjoyer.client.Lang.a(this.f_aj);
         } else if (this.f_ag && this.f_ab != null && this.f_ao >= 0) {
            var13 = "y " + (this.f_Z.getY() + this.f_ao) + " · " + var13;
         }

         while (var13.length() > 4 && Render2DUtil.a(var13) > var5 - 14.0F) {
            var13 = var13.substring(0, var13.length() - 2);
         }

         Render2DUtil.a(var2, var13, var7 + 7.0F, var8 + 26.0F, -6514261);
      }
   }

   public enum I_a {
      LookedAtBlock,
      StandingBlock;
   }

   public enum I_b {
      Ignore,
      Pause,
      Stop;
   }

   private enum I_c {
      Idle,
      Scan,
      Plan,
      Move,
      Settle,
      Mine,
      Wait,
      Done;
   }
}
