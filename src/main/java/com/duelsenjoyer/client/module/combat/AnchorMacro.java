package com.duelsenjoyer.client.module.combat;

import java.util.ArrayDeque;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AnchorMacro extends com.duelsenjoyer.client.module.Module {
   private static AnchorMacro f_m;
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.SettingGroup f_o = this.settings.createGroup("Combo");
   private final com.duelsenjoyer.client.setting.SettingGroup f_p = this.settings.createGroup("Delays");
   private final com.duelsenjoyer.client.setting.SettingGroup f_q = this.settings.createGroup("Safety");
   private final com.duelsenjoyer.client.setting.Setting<AnchorMacro.I_e> f_r = this.f_n
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("trigger"))
                     .title("Trigger"))
                  .description("Right Click = right-click an anchor (or a block while holding an anchor). Key = hold the macro key while aiming at it. Both = either."))
               .defaultValue(AnchorMacro.I_e.RightClick))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_s = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("macro-key")
            .title("Macro Key")
            .description("Hold this key while aiming at an anchor (or a block, to place one) to run the macro.")
            .visible(() -> this.f_r.get() != AnchorMacro.I_e.RightClick)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AnchorMacro.I_b> f_t = this.f_n
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("works-while-holding"))
                     .title("Works While Holding"))
                  .description(
                     "Any Item = every right-click on an anchor is taken over. Anchor Or Totem = only while you hold an anchor, a totem, glowstone or a shield (or block with one); with anything else the click stays normal."
                  ))
               .defaultValue(AnchorMacro.I_b.AnyItem))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("charges")
            .title("Charges")
            .description("How much glowstone goes into the anchor. 1 is enough: the blast is just as strong with 1 as with 4.")
            .defaultValue(Integer.valueOf(1))
            .range(1, 4)
            .sliderRange(1, 4)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("auto-explode")
            .title("Auto Explode")
            .description("Blows the anchor up right after charging it. Off = it only gets charged, your next right-click blows it up.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("click-to-explode")
            .title("Right-Click Explodes")
            .description(
               "Right-clicking an anchor that is already charged blows it up with a silent switch to a non-glowstone item, even if you hold glowstone. Off = normal click."
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AnchorMacro.I_a> f_x = this.f_n
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("explode-with"))
                     .title("Explode With"))
                  .description(
                     "Held Item = your current item (if that is glowstone: the first other hotbar item). Totem = blows it up with a totem in your hand (silent switch to a hotbar totem, or one from your inventory; a totem in the offhand counts too), so a lethal blast pops the totem. Self-damage limits are skipped then."
                  ))
               .defaultValue(AnchorMacro.I_a.HeldItem))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hold-totem-after")
            .title("Hold Totem After")
            .description("After the blast your hotbar visibly switches to the totem and stays there.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("glowstone-from-inventory")
            .title("Glowstone From Inventory")
            .description("No glowstone in the hotbar: moves some from your inventory into the hotbar slot below first.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_A = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("glowstone-slot")
            .title("Glowstone Hotbar Slot")
            .description("Hotbar slot (1-9) the glowstone from your inventory is moved into.")
            .defaultValue(Integer.valueOf(9))
            .range(1, 9)
            .sliderRange(1, 9)
            .visible(() -> this.f_z.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("place-anchor")
            .title("Place Anchor")
            .description("Holding an anchor and right-clicking a normal block: places the anchor first, then charges it.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("glowstone-shield")
            .title("Safe Anchor (Glowstone Shield)")
            .description("Right before the blast a glowstone block is placed on the side of the anchor that faces you: it blocks most of the blast towards you.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("shield-switch")
            .title("Switch To Glowstone")
            .description(
               "Safe Anchor: really switches your hotbar to the glowstone for the shield block (you see it in your hand) and back to your slot after the blast. Off = only a quick silent switch."
            )
            .defaultValue(true)
            .visible(() -> this.f_C.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_E = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("safe-anchor-key")
            .title("Safe Anchor Key")
            .description("Press to switch Safe Anchor on or off (a short note: high = on, low = off).")
            .onPress(this::u)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("double-anchor")
            .title("Double Anchor")
            .description("Right after the first blast, places, charges and blows up a second anchor on the same spot (needs anchors in the hotbar).")
            .defaultValue(false)
            .visible(() -> this.f_B.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("rotate")
            .title("Rotate")
            .description("Looks at blocks the macro clicks that you are not aiming at yourself (shield, second anchor).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("silent")
            .title("Silent Rotation")
            .description("Only the server sees the rotation, your camera stays. Off = your camera turns too.")
            .defaultValue(true)
            .visible(() -> this.f_G.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_I = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("glowstone-delay")
            .title("Glowstone Click Delay")
            .description("Wait between several glowstone clicks (more than 1 charge, shield). The first charge always goes out right away. Random inside the span.")
            .defaultValue(0.0, 50.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 250.0)
            .unit("ms")
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_J = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("explode-delay")
            .title("Explode Click Delay")
            .description("Auto Explode: wait between charging and the click that blows the anchor up. Random inside the span; 0 = same tick.")
            .defaultValue(0.0, 50.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 250.0)
            .unit("ms")
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_K = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("second-anchor-delay")
            .title("Second Anchor Delay")
            .description("Double Anchor: wait after the first blast is gone before the second anchor is placed.")
            .defaultValue(0.0, 50.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 250.0)
            .unit("ms")
            .visible(() -> this.f_F.get() && this.f_B.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_L = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("combo-cooldown")
            .title("Combo Cooldown")
            .description("Pause after a finished combo before the macro can start again.")
            .defaultValue(50.0, 100.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 500.0)
            .unit("ms")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_M = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("self-damage-safety")
            .title("Self-Damage Safety")
            .description(
               "Never blows up an anchor whose blast would hurt you more than the limits below (vanilla damage formula incl. armor, Blast Protection, Resistance and blocks in between). Not used when the blast is done with a totem in your hand."
            )
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_N = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("max-self-damage")
            .title("Max Self Damage")
            .description("Most damage (health points, 2 = one heart) the blast may do to you.")
            .defaultValue(Double.valueOf(10.0))
            .range(0.0, 40.0)
            .sliderRange(0.0, 20.0)
            .decimalPlaces(1)
            .visible(() -> this.f_M.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_O = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("keep-health")
            .title("Keep Health Above")
            .description("Health (incl. absorption) you must have left after the blast. A totem pop counts as a loss.")
            .defaultValue(Double.valueOf(4.0))
            .range(0.0, 36.0)
            .sliderRange(0.0, 20.0)
            .decimalPlaces(1)
            .visible(() -> this.f_M.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_P = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("protect-friends")
            .title("Protect Friends")
            .description("No anchor blast within 8 blocks of a friend (needs the friends option 'No projectiles at friends').")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Q = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-with-target")
            .title("Only With Enemy Near")
            .description("Only blows the anchor up if another player (not a friend) is near it. Charging still works.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_R = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("target-range")
            .title("Enemy Range")
            .description("How close (blocks) to the anchor an enemy has to be.")
            .defaultValue(Double.valueOf(6.0))
            .range(1.0, 12.0)
            .sliderRange(1.0, 12.0)
            .decimalPlaces(1)
            .visible(() -> this.f_Q.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AnchorMacro.I_c> f_S = this.f_p
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("server-timing"))
                     .title("Server Timing"))
                  .description(
                     "Strict = one click per tick and every step waits until the server confirms it (placed, charged) before the next: works on strict servers and anti-cheats. Fast = several clicks per tick on the client's prediction (only for lenient servers)."
                  ))
               .defaultValue(AnchorMacro.I_c.Strict))
            .build()
      );
   private final ArrayDeque<AnchorMacro.I_d> f_T = new ArrayDeque<>();
   private volatile long f_U = -9223372036854775808L;
   private volatile int f_V = -2;
   private int f_W;
   private int f_X;
   private BlockPos f_Y;
   private BlockHitResult f_Z;
   private int f_aa;
   private boolean f_ab;
   private long f_ac;
   private long f_ad;
   private long f_ae;
   private int f_af;
   private boolean f_ag;
   private int f_ah;
   private long f_ai;
   private int f_aj = -1;
   private int f_ak = -1;
   private int f_al;
   private BlockPos f_am;
   private static final Direction[] f_an = new Direction[]{Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP};

   public AnchorMacro() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "anchor-macro",
         "Anchor Macro",
         "Right-click a respawn anchor: it gets charged with glowstone through a silent hotbar switch (your hand never changes) and blown up with a safe item. Optional glowstone shield, double anchor, self-damage and friend safety."
      );
      f_m = this;
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.c();
   }

   @Override
   public void onDeactivate() {
      this.c();
   }

   private void b() {
      int var1 = this.f_aj;
      this.f_aj = -1;
      LocalPlayer var2 = this.mc.player;
      if (var1 >= 0
         && var2 != null
         && (var2.getMainHandItem().is(Items.GLOWSTONE) || var2.getMainHandItem().isEmpty() && var2.getInventory().getSelectedSlot() == this.f_ak)) {
         com.duelsenjoyer.client.util.InventoryUtil.a(var1);
      }
   }

   private void c() {
      this.f_al++;
      this.d();
   }

   private void d() {
      this.b();
      this.f_T.clear();
      this.f_U = -9223372036854775808L;
      this.f_Y = null;
      this.f_Z = null;
      this.f_ab = false;
      this.f_aa = 0;
   }

   public boolean a() {
      return !this.f_T.isEmpty();
   }

   private boolean e() {
      return this.f_S.get() == AnchorMacro.I_c.Strict;
   }

   private void a(BlockPos var1) {
      this.f_U = var1.asLong();
      BlockState var2 = this.mc.level.getBlockState(var1);
      this.f_V = var2.is(Blocks.RESPAWN_ANCHOR) ? (Integer)var2.getValue(RespawnAnchorBlock.CHARGE) : -1;
      this.f_W = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      long var2 = this.f_U;
      if (var2 != -9223372036854775808L) {
         if (var1.f_a instanceof ClientboundBlockUpdatePacket var4) {
            if (var4.getPos().asLong() == var2) {
               this.a(var4.getBlockState());
            }
         } else if (var1.f_a instanceof ClientboundSectionBlocksUpdatePacket var5) {
            var5.runUpdates((var3, var4x) -> {
               if (var3.asLong() == var2) {
                  this.a(var4x);
               }
            });
         }
      }
   }

   private void a(BlockState var1) {
      this.f_V = var1.is(Blocks.RESPAWN_ANCHOR) ? (Integer)var1.getValue(RespawnAnchorBlock.CHARGE) : -1;
   }

   private long t() {
      return (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 6L;
   }

   private void u() {
      if (this.mc.gui.screen() == null) {
         boolean var1 = !this.f_C.get();
         this.f_C.set(var1);

         try {
            this.mc.getSoundManager().play(SimpleSoundInstance.forUI((SoundEvent)SoundEvents.NOTE_BLOCK_PLING.value(), var1 ? 1.6F : 1.05F, 0.45F));
         } catch (RuntimeException var3) {
         }
      }
   }

   private void a(LocalPlayer var1) {
      if (!var1.isUsingItem()
         || !CombatHelper.a(var1.getUseItem())
         || this.mc.gui.screen() != null
         || !this.mc.options.keyUse.isDown()
         || !(
            this.mc.hitResult instanceof BlockHitResult var2
               && var2.getType() == Type.BLOCK
               && this.mc.level.getBlockState(var2.getBlockPos()).is(Blocks.RESPAWN_ANCHOR)
         )) {
         this.f_am = null;
      } else if (!var2.getBlockPos().equals(this.f_am)) {
         this.a(var2, true);
         if (this.a()) {
            this.f_am = var2.getBlockPos().immutable();
         }
      }
   }

   public static boolean a(HitResult var0) {
      AnchorMacro var1 = f_m;
      if (var1 == null || !var1.isActive() || var1.mc.player == null || var1.mc.level == null) {
         return false;
      } else if (var1.a()) {
         return true;
      } else {
         return var1.f_r.get() != AnchorMacro.I_e.Key && var0 instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK ? var1.a(var2, true) : false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 == null || this.mc.level == null || this.mc.gameMode == null) {
         this.c();
      } else if (!this.a()) {
         if (this.f_r.get() != AnchorMacro.I_e.RightClick
            && this.f_s.get().g()
            && this.mc.gui.screen() == null
            && this.mc.hitResult instanceof BlockHitResult var3
            && var3.getType() == Type.BLOCK) {
            this.a(var3, false);
         } else if (this.f_r.get() != AnchorMacro.I_e.Key) {
            this.a(var2);
         }
      } else if ((this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen) && var2.isAlive()) {
         if (this.f_ab) {
            if (com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_ac > 10L) {
               this.c();
            }
         } else if (this.f_aa > 0) {
            this.f_aa--;
         } else {
            this.v();
         }
      } else {
         this.c();
      }
   }

   private void v() {
      long var1 = com.duelsenjoyer.client.util.InventoryUtil.b();
      int var3 = 0;

      while (var3 < 12 && this.a() && !this.f_ab && this.f_aa == 0 && this.a(var1)) {
         var3++;
      }
   }

   private boolean a(BlockHitResult var1, boolean var2) {
      LocalPlayer var3 = this.mc.player;
      if (var3 != null && !this.a()) {
         BlockPos var4 = var1.getBlockPos();
         BlockState var5 = this.mc.level.getBlockState(var4);
         boolean var6 = var5.is(Blocks.RESPAWN_ANCHOR);
         ItemStack var7 = var3.getMainHandItem();
         boolean var8 = var7.is(Items.RESPAWN_ANCHOR) || var3.getOffhandItem().is(Items.RESPAWN_ANCHOR) && !var6 && !com.duelsenjoyer.client.util.BlockUseUtil.a(var7);
         if (var6 || var8 && this.f_B.get() && !com.duelsenjoyer.client.util.BlockUseUtil.a(var5)) {
            if (!var6
               || !var2
               || this.f_t.get() != AnchorMacro.I_b.AnchorOrTotem
               || var7.is(Items.RESPAWN_ANCHOR)
               || var7.is(Items.TOTEM_OF_UNDYING)
               || var7.is(Items.GLOWSTONE)
               || CombatHelper.a(var7)
               || var3.isUsingItem() && CombatHelper.a(var3.getUseItem())) {
               BlockPos var9 = var6 ? var4 : (var5.canBeReplaced() ? var4 : var4.relative(var1.getDirection()));
               if (!this.d(var9)) {
                  return false;
               }

               if (var3.isShiftKeyDown()) {
                  return false;
               }

               if (com.duelsenjoyer.client.util.InventoryUtil.b() < this.f_ae) {
                  return var6 && var2;
               }

               if (!this.c(var3, var9)) {
                  return false;
               }

               this.f_af = var3.getOffhandItem().is(Items.GLOWSTONE) ? 4 : this.f_u.get();
               boolean var10 = false;
               if (var6) {
                  int var11 = (Integer)var5.getValue(RespawnAnchorBlock.CHARGE);
                  if (var11 > 0) {
                     if (!this.f_w.get()) {
                        return false;
                     }

                     if (!this.a(var3, var9)) {
                        return this.a(var3, var11);
                     }
                  } else if (this.a(false) < 0) {
                     return false;
                  }
               } else {
                  if (!com.duelsenjoyer.client.util.InventoryUtil.a(Items.RESPAWN_ANCHOR).a()
                     || !this.mc.level.getBlockState(var9).canBeReplaced()
                     || !this.mc.level.getEntities(null, new AABB(var9)).isEmpty()) {
                     return false;
                  }

                  if (this.a(false) < 0) {
                     return false;
                  }

                  var10 = true;
               }

               this.f_Y = var9;
               this.a(var9);
               this.f_Z = var10 ? var1 : null;
               this.f_ag = false;
               boolean var12 = var6 && (Integer)var5.getValue(RespawnAnchorBlock.CHARGE) > 0;
               if (var10) {
                  this.f_T.add(AnchorMacro.I_d.PLACE);
               }

               if (!var12 || var3.getOffhandItem().is(Items.GLOWSTONE) && (Integer)var5.getValue(RespawnAnchorBlock.CHARGE) < 4) {
                  this.f_T.add(AnchorMacro.I_d.CHARGE);
               }

               if (var12 || this.f_v.get()) {
                  if (this.f_C.get()) {
                     this.f_T.add(AnchorMacro.I_d.SHIELD);
                  }

                  this.f_T.add(AnchorMacro.I_d.EXPLODE);
               }

               this.f_aa = 0;
               this.f_ab = false;
               this.f_ad = com.duelsenjoyer.client.util.InventoryUtil.b();
               this.f_ah = 0;
               this.v();
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return this.a();
      }
   }

   private boolean a(LocalPlayer var1, int var2) {
      boolean var3 = var2 < 4 && (var1.getMainHandItem().is(Items.GLOWSTONE) || var1.getOffhandItem().is(Items.GLOWSTONE));
      return !var3;
   }

   private void w() {
      this.d();
      this.f_ae = com.duelsenjoyer.client.util.InventoryUtil.b() + Math.max(1, a(this.f_L));
   }

   private boolean a(long var1) {
      LocalPlayer var3 = this.mc.player;
      AnchorMacro.I_d var4 = this.f_T.peekFirst();
      if (var4 != null && var3 != null) {
         if (var1 - this.f_ad > 40L) {
            this.w();
            return false;
         }

         int var5 = this.f_ah;

         Boolean var6 = switch (var4) {
            case PLACE -> this.x();
            case CHARGE -> this.b(var3);
            case SHIELD -> this.c(var3);
            case EXPLODE -> this.d(var3);
            case WAIT_GONE -> this.y();
            case TOTEM -> this.z();
         };
         if (var6 == null) {
            this.w();
            return false;
         }

         boolean var7 = this.f_ah != var5;
         if (var6) {
            this.f_T.pollFirst();
            this.f_ad = var1;
            this.f_ah = 0;
            if (this.f_T.isEmpty()) {
               this.w();
               return false;
            }
         }

         if (var7 || var6 && var4 != AnchorMacro.I_d.WAIT_GONE) {
            this.f_aa = this.a(var4, var6 ? this.f_T.peekFirst() : var4, var7);
         }

         if (var7 && this.e()) {
            this.f_aa = Math.max(this.f_aa, 1);
         }

         return var6 || var7;
      } else {
         return false;
      }
   }

   private boolean a(int var1) {
      long var2 = com.duelsenjoyer.client.util.InventoryUtil.b();
      if (this.f_ah >= var1) {
         if (var2 - this.f_ai <= (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 4L) {
            return false;
         }

         this.f_ah = 0;
      }

      return true;
   }

   private Boolean x() {
      BlockState var1 = this.mc.level.getBlockState(this.f_Y);
      if (this.e() && this.f_ah > 0 && var1.is(Blocks.RESPAWN_ANCHOR)) {
         if (this.f_V >= 0) {
            return true;
         } else {
            return com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_ai <= this.t() ? false : null;
         }
      } else {
         if (var1.is(Blocks.RESPAWN_ANCHOR)) {
            return true;
         }

         if (!var1.canBeReplaced()) {
            return null;
         }

         com.duelsenjoyer.client.util.SlotRef var2 = com.duelsenjoyer.client.util.InventoryUtil.a(Items.RESPAWN_ANCHOR);
         BlockHitResult var3 = this.f_Z != null && this.c(this.f_Z.getBlockPos()) ? this.f_Z : this.a(this.f_Y, null);
         if (var2.a() && var3 != null) {
            if (this.a(1)) {
               this.a(var2.h(), var3, var3 == this.f_Z && this.b(var3.getBlockPos()));
            }

            return !this.e() && this.mc.level.getBlockState(this.f_Y).is(Blocks.RESPAWN_ANCHOR);
         } else {
            return null;
         }
      }
   }

   private Boolean b(LocalPlayer var1) {
      BlockState var2 = this.mc.level.getBlockState(this.f_Y);
      if (!var2.is(Blocks.RESPAWN_ANCHOR)) {
         return null;
      }

      int var3 = (Integer)var2.getValue(RespawnAnchorBlock.CHARGE);
      int var4 = Math.min(4, this.f_af);
      if (this.e()) {
         int var5 = this.f_V;
         if (var5 >= var4) {
            return true;
         }

         if (this.f_ah > 0 && var5 > this.f_X) {
            this.f_ad = com.duelsenjoyer.client.util.InventoryUtil.b();
            this.f_ah = 0;
            this.f_W = 0;
         }

         if (this.f_ah > 0 && com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_ai <= this.t()) {
            return false;
         }

         if (this.f_ah > 0) {
            if (++this.f_W > 2) {
               return null;
            }

            this.f_ah = 0;
         }

         var3 = Math.max(0, var5);
      } else if (var3 >= var4) {
         return true;
      }

      int var7 = this.a(true);
      if (var7 < 0) {
         return var3 > 0 && !var1.getOffhandItem().is(Items.GLOWSTONE) ? Boolean.TRUE : null;
      }

      if (this.e()) {
         if (this.f_ah == 0) {
            this.f_X = Math.max(0, this.f_V);
            this.b(var1, var7);
         }

         return false;
      } else {
         if (this.a(Math.max(1, this.f_af))) {
            this.b(var1, var7);
         }

         BlockState var6 = this.mc.level.getBlockState(this.f_Y);
         return var6.is(Blocks.RESPAWN_ANCHOR) && (Integer)var6.getValue(RespawnAnchorBlock.CHARGE) >= Math.min(4, this.f_af);
      }
   }

   private Boolean c(LocalPlayer var1) {
      BlockPos var2 = this.f(var1);
      if (var2 != null && !this.mc.level.getBlockState(var2).is(Blocks.GLOWSTONE)) {
         int var3 = this.a(true);
         BlockHitResult var4 = this.a(var2, this.f_Y);
         if (var3 >= 0 && var4 != null) {
            if (this.a(1)) {
               int var5 = var1.getInventory().getSelectedSlot();
               if (this.f_D.get() && var3 >= 0 && var3 <= 8 && var3 != var5) {
                  if (this.f_aj < 0) {
                     this.f_aj = var5;
                  }

                  this.f_ak = var3;
                  com.duelsenjoyer.client.util.InventoryUtil.a(var3);
               }

               this.a(var3, var4, false);
            }

            return this.mc.level.getBlockState(var2).is(Blocks.GLOWSTONE);
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private Boolean d(LocalPlayer var1) {
      BlockState var2 = this.mc.level.getBlockState(this.f_Y);
      if (!var2.is(Blocks.RESPAWN_ANCHOR) || (Integer)var2.getValue(RespawnAnchorBlock.CHARGE) == 0) {
         return null;
      }

      if (this.e() && this.f_V < 1) {
         this.f_T.addFirst(AnchorMacro.I_d.CHARGE);
         this.f_ah = 0;
         return false;
      }

      if (var1.getOffhandItem().is(Items.GLOWSTONE) && (Integer)var2.getValue(RespawnAnchorBlock.CHARGE) < 4) {
         if (this.a(false) < 0) {
            return null;
         }

         this.f_af = 4;
         this.f_T.addFirst(AnchorMacro.I_d.CHARGE);
         return false;
      } else {
         if (!this.a(var1, this.f_Y)) {
            return null;
         }

         this.b();
         int var3 = this.g(var1);
         if (var3 < 0) {
            return null;
         }

         this.b(var1, var3);
         if (this.f_F.get() && this.f_B.get() && !this.f_ag && com.duelsenjoyer.client.util.InventoryUtil.a(Items.RESPAWN_ANCHOR).a()) {
            this.f_ag = true;
            this.f_T.add(AnchorMacro.I_d.WAIT_GONE);
            this.f_T.add(AnchorMacro.I_d.PLACE);
            this.f_T.add(AnchorMacro.I_d.CHARGE);
            if (this.f_C.get()) {
               this.f_T.add(AnchorMacro.I_d.SHIELD);
            }

            this.f_T.add(AnchorMacro.I_d.EXPLODE);
         } else if (this.f_y.get()) {
            this.f_T.add(AnchorMacro.I_d.TOTEM);
         }

         return true;
      }
   }

   private Boolean y() {
      if (!this.mc.level.getBlockState(this.f_Y).is(Blocks.RESPAWN_ANCHOR) && (!this.e() || this.f_V < 0)) {
         this.f_aa = a(this.f_K);
         this.a(this.f_Y);
         return true;
      } else {
         return false;
      }
   }

   private Boolean z() {
      com.duelsenjoyer.client.util.SlotRef var1 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> var0.is(Items.TOTEM_OF_UNDYING), 0, 8);
      if (var1.a()) {
         com.duelsenjoyer.client.util.InventoryUtil.a(var1.h());
      }

      return true;
   }

   private int a(AnchorMacro.I_d var1, AnchorMacro.I_d var2, boolean var3) {
      if (var2 == null) {
         return 0;
      }

      return switch (var2) {
         case CHARGE -> var1 == AnchorMacro.I_d.CHARGE && var3 ? a(this.f_I) : 0;
         case SHIELD -> a(this.f_I);
         case EXPLODE -> var1 == AnchorMacro.I_d.EXPLODE ? 0 : a(this.f_J);
         default -> 0;
      };
   }

   private static int a(com.duelsenjoyer.client.setting.RangeSetting var0) {
      double var1 = Math.max(0.0, var0.randomDouble()) / 50.0;
      int var3 = (int)Math.floor(var1);
      return var3 + (Math.random() < var1 - var3 ? 1 : 0);
   }

   private void b(LocalPlayer var1, int var2) {
      if (this.mc.hitResult instanceof BlockHitResult var3 && var3.getType() == Type.BLOCK && var3.getBlockPos().equals(this.f_Y)) {
         this.a(var2, var3, true);
      } else {
         this.a(var2, this.b(var1, this.f_Y), false);
      }
   }

   private boolean b(BlockPos var1) {
      return this.mc.hitResult instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK && var2.getBlockPos().equals(var1);
   }

   private void a(int var1, BlockHitResult var2, boolean var3) {
      this.f_ah++;
      this.f_ai = com.duelsenjoyer.client.util.InventoryUtil.b();
      int var4 = this.f_al;
      Runnable var5 = () -> {
         if (var4 == this.f_al) {
            LocalPlayer var4x = this.mc.player;
            this.f_ab = false;
            if (var4x != null && this.mc.gameMode != null) {
               com.duelsenjoyer.client.util.InventoryUtil.a(var1, var3xx -> {
                  this.mc.gameMode.useItemOn(var4x, var3xx, var2);
                  com.duelsenjoyer.client.util.EntityUtil.a(var4x, var3xx);
               });
            }
         }
      };
      LocalPlayer var6 = this.mc.player;
      if (!var3 && this.f_G.get() && var6 != null) {
         float[] var7 = com.duelsenjoyer.client.util.RotationUtil.a(var6.getEyePosition(), var2.getLocation());
         if (!this.f_H.get()) {
            var6.setYRot(var7[0]);
            var6.setXRot(var7[1]);
         }

         if (!com.duelsenjoyer.client.util.RotationUtil.a(var7[0], var7[1], 0.5F)) {
            this.f_ab = true;
            this.f_ac = com.duelsenjoyer.client.util.InventoryUtil.b();
         }

         com.duelsenjoyer.client.util.RotationUtil.a(var7[0], var7[1], 70, var5);
      } else {
         var5.run();
      }
   }

   private int a(boolean var1) {
      com.duelsenjoyer.client.util.SlotRef var2 = com.duelsenjoyer.client.util.InventoryUtil.a(Items.GLOWSTONE);
      if (var2.a()) {
         return var2.h();
      }

      if (!this.f_z.get()) {
         return -1;
      }

      com.duelsenjoyer.client.util.SlotRef var3 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> var0.is(Items.GLOWSTONE), 9, 35);
      if (var3.a() && this.mc.player != null) {
         int var4 = this.f_A.get() - 1;
         if (var1 && var4 != this.mc.player.getInventory().getSelectedSlot()) {
            return com.duelsenjoyer.client.util.InventoryUtil.a(var3.h(), var4) && this.mc.player.getInventory().getItem(var4).is(Items.GLOWSTONE) ? var4 : var3.h();
         } else {
            return var3.h();
         }
      } else {
         return -1;
      }
   }

   private boolean a(LocalPlayer var1, BlockPos var2) {
      if (!this.c(var1, var2)) {
         return false;
      } else {
         Vec3 var3 = Vec3.atCenterOf(var2);
         if (this.f_P.get() && CrystalHelper.a(var3, 8.0, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES)) {
            return false;
         } else if (this.f_Q.get() && !this.a(var3)) {
            return false;
         } else if (this.f_M.get() && !this.e(var1)) {
            float var4 = ExplosionDamageUtil.a(var1, var3, 5.0F, var2);
            return ExplosionDamageUtil.a(var4, this.f_N.get(), this.f_O.get());
         } else {
            return true;
         }
      }
   }

   private boolean e(LocalPlayer var1) {
      int var2 = this.g(var1);
      return var2 >= 0 && var1.getInventory().getItem(var2).is(Items.TOTEM_OF_UNDYING)
         ? true
         : this.f_x.get() == AnchorMacro.I_a.Totem && var1.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
   }

   private boolean a(Vec3 var1) {
      double var2 = this.f_R.get() * this.f_R.get();

      for (Player var5 : this.mc.level.players()) {
         if (var5 != this.mc.player
            && var5.isAlive()
            && !var5.isSpectator()
            && var5.distanceToSqr(var1) <= var2
            && !com.duelsenjoyer.client.util.FriendsManager.a(var5, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES)) {
            return true;
         }
      }

      return false;
   }

   private BlockHitResult b(LocalPlayer var1, BlockPos var2) {
      Vec3 var3 = Vec3.atCenterOf(var2);
      Vec3 var4 = var1.getEyePosition().subtract(var3);
      Direction var5 = Direction.getApproximateNearest(var4.x, var4.y, var4.z);
      Vec3 var6 = var3.add(var5.getStepX() * 0.5, var5.getStepY() * 0.5, var5.getStepZ() * 0.5);
      return new BlockHitResult(var6, var5, var2, false);
   }

   private BlockHitResult a(BlockPos var1, BlockPos var2) {
      for (Direction var6 : f_an) {
         BlockPos var7 = var1.relative(var6);
         if (!var7.equals(var2) && this.c(var7)) {
            Direction var8 = var6.getOpposite();
            Vec3 var9 = Vec3.atCenterOf(var7).add(var8.getStepX() * 0.5, var8.getStepY() * 0.5, var8.getStepZ() * 0.5);
            return new BlockHitResult(var9, var8, var7, false);
         }
      }

      return null;
   }

   private boolean c(BlockPos var1) {
      BlockState var2 = this.mc.level.getBlockState(var1);
      return !var2.isAir()
         && !var2.canBeReplaced()
         && !var2.hasBlockEntity()
         && !var2.is(Blocks.RESPAWN_ANCHOR)
         && !var2.getCollisionShape(this.mc.level, var1).isEmpty();
   }

   private BlockPos f(LocalPlayer var1) {
      Vec3 var2 = Vec3.atCenterOf(this.f_Y);
      Vec3 var3 = var1.position().subtract(var2);
      Direction var4 = Direction.getApproximateNearest(var3.x, 0.0, var3.z);
      BlockPos var5 = this.f_Y.relative(var4);
      BlockState var6 = this.mc.level.getBlockState(var5);
      if (var6.is(Blocks.GLOWSTONE)) {
         return var5;
      } else {
         return var6.canBeReplaced()
               && !var1.getBoundingBox().intersects(new AABB(var5))
               && this.mc.level.getEntities(null, new AABB(var5)).isEmpty()
               && this.c(var1, var5)
            ? var5
            : null;
      }
   }

   private int g(LocalPlayer var1) {
      int var2 = var1.getInventory().getSelectedSlot();
      boolean var3 = this.f_x.get() == AnchorMacro.I_a.Totem;
      if (var3 || this.f_y.get()) {
         if (var1.getInventory().getItem(var2).is(Items.TOTEM_OF_UNDYING)) {
            return var2;
         }

         com.duelsenjoyer.client.util.SlotRef var4 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> var0.is(Items.TOTEM_OF_UNDYING), 0, 8);
         if (var4.a()) {
            return var4.h();
         }

         if (var3 && !var1.getOffhandItem().is(Items.TOTEM_OF_UNDYING) && com.duelsenjoyer.client.util.InventoryUtil.f_b.a() >= 2) {
            com.duelsenjoyer.client.util.SlotRef var5 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> var0.is(Items.TOTEM_OF_UNDYING), 9, 35);
            if (var5.a()) {
               return var5.h();
            }
         }
      }

      if (!var1.getInventory().getItem(var2).is(Items.GLOWSTONE)) {
         return var2;
      }

      int var7 = -1;

      for (int var8 = 0; var8 < 9; var8++) {
         ItemStack var6 = var1.getInventory().getItem(var8);
         if (var6.isEmpty()) {
            return var8;
         }

         if (var7 < 0 && !var6.is(Items.GLOWSTONE)) {
            var7 = var8;
         }
      }

      return var7;
   }

   private boolean c(LocalPlayer var1, BlockPos var2) {
      double var3 = var1.blockInteractionRange();
      return new AABB(var2).distanceToSqr(var1.getEyePosition()) <= var3 * var3;
   }

   private boolean d(BlockPos var1) {
      if (this.mc.level.dimension() == Level.NETHER) {
         return false;
      }

      try {
         boolean var2 = Boolean.TRUE.equals(this.mc.level.environmentAttributes().getValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, var1));
         return !var2 || !this.mc.level.dimensionType().hasCeiling();
      } catch (RuntimeException var3) {
         return true;
      }
   }

   public enum I_a {
      HeldItem,
      Totem;
   }

   public enum I_b {
      AnyItem,
      AnchorOrTotem;
   }

   public enum I_c {
      Strict,
      Fast;
   }

   private enum I_d {
      PLACE,
      CHARGE,
      SHIELD,
      EXPLODE,
      WAIT_GONE,
      TOTEM;
   }

   public enum I_e {
      RightClick,
      Key,
      Both;
   }
}
