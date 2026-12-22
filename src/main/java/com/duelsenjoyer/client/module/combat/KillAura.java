package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class KillAura extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 1.5;
   private static KillAura f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<KillAura.I_e> f_q;
   private final com.duelsenjoyer.client.setting.Setting<KillAura.I_c> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x;
   private final com.duelsenjoyer.client.setting.Setting<KillAura.I_b> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.RangeSetting f_A;
   private final com.duelsenjoyer.client.setting.Setting<KillAura.I_d> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_C;
   private final com.duelsenjoyer.client.setting.RangeSetting f_D;
   private final com.duelsenjoyer.client.setting.RangeSetting f_E;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_F;
   private final com.duelsenjoyer.client.setting.Setting<KillAura.I_a> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_K;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L;
   private final Object f_M = new Object();
   private final com.duelsenjoyer.client.util.RotationUtil.I_c f_N = new com.duelsenjoyer.client.util.RotationUtil.I_c();
   private LivingEntity f_O;
   private float f_P;
   private double f_Q;
   private LivingEntity f_R;
   private LivingEntity f_S;
   private int f_T;
   private boolean f_U;
   private long f_V;
   private LivingEntity f_W;
   private static final double f_X = 0.0625;

   public KillAura() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "kill-aura",
         "Kill Aura",
         "Attacks enemies around you whenever your attack is charged. Your head turns to them for the server only, your camera never moves."
      );
      f_n = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Timing");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Rotation");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.f_f.a("Targets");
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("range")
            .c("Range")
            .d("Max distance from your eyes to the target's hitbox (blocks). Vanilla reach is 3.0.")
            .a(Double.valueOf(3.0))
            .a(1.0, 6.0)
            .b(1.0, 6.0)
            .a(2)
            .c()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("wall-range")
            .c("Range Through Walls")
            .d("Max distance for targets you cannot see (behind blocks). 0 = only visible targets.")
            .a(Double.valueOf(3.0))
            .a(0.0, 6.0)
            .b(0.0, 6.0)
            .a(2)
            .c()
      );
      this.f_q = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("target-mode"))
                     .c("Target Mode"))
                  .d("Single = stays on one target until it is gone. Switch = hits the next target after every hit (spreads damage)."))
               .a(KillAura.I_e.Single))
            .a()
      );
      this.f_r = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("priority"))
                     .c("Priority"))
                  .d("Which target is picked first: closest, lowest health, or closest to your crosshair."))
               .a(KillAura.I_c.Distance))
            .a()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("auto-weapon")
            .c("Auto Weapon")
            .d("Selects your best sword or axe from the hotbar when a target is in range (normal switch, the attack then recharges).")
            .a(false)
            .a()
      );
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("only-with-weapon")
            .c("Only With Weapon")
            .d("Only attacks while you hold a sword, axe, mace, spear or trident.")
            .a(false)
            .a()
      );
      this.f_u = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("pause-while-using")
            .c("Pause While Using Items")
            .d("No attacks while you eat, drink, block or draw a bow.")
            .a(true)
            .a()
      );
      this.f_v = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("pause-in-menus")
            .c("Pause In Menus")
            .d("No attacks while an inventory or menu is open (chat does not pause).")
            .a(true)
            .a()
      );
      this.f_w = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("catch-riptide")
            .c("Catch Riptide")
            .d(
               "Players riptiding at you are hit on their predicted flight (launch speed of their trident, drag, gravity, your ping) instead of where you still see them. Uses your normal range."
            )
            .a(true)
            .a()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("attack-at")
            .c("Attack At Charge %")
            .d("Attacks when your attack charge reaches this percent. 100 = full damage. Lower = faster but weaker hits.")
            .a(Integer.valueOf(100))
            .a(50, 100)
            .b(50, 100)
            .a()
      );
      this.f_y = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("crit-timing"))
                     .c("Crit Timing"))
                  .d(
                     "Off = attack whenever charged. Smart = when you jump, waits until you fall so the hit is a critical (on the ground it attacks normally). Only = only critical hits (you have to jump). Crits also need you not sprinting."
                  ))
               .a(KillAura.I_b.Smart))
            .a()
      );
      this.f_z = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("web-crits")
            .c("Crits In Cobwebs")
            .d(
               "Inside a cobweb every charged hit is a critical: right before the hit a tiny hop (up and back down) is sent so the server counts a fall. Only while you are in a cobweb."
            )
            .a(false)
            .a()
      );
      this.f_A = var2.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("random-delay")
            .c("Extra Delay")
            .d("Extra ticks waited after each hit before the next one (random inside the span) so the rhythm is not perfect. 0 = none.")
            .a(0.0, 1.0)
            .b(0.0, 10.0)
            .c(0.0, 6.0)
            .a("ticks")
            .a()
      );
      this.f_B = var3.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("rotation"))
                     .c("Rotation Mode"))
                  .d(
                     "Blatant = head snaps to the target for every hit (always hits). Legit = head turns smoothly like a mouse and only hits once it is on the target. None = no head turn (vanilla servers do not check it)."
                  ))
               .a(KillAura.I_d.Blatant))
            .a()
      );
      this.f_C = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("turn-speed")
            .c("Turn Speed")
            .d("Fastest head turn in degrees per tick (Legit). Turns speed up and slow down smoothly like a hand.")
            .a(Double.valueOf(40.0))
            .a(5.0, 180.0)
            .b(5.0, 180.0)
            .a(0)
            .a(() -> this.f_B.get() == KillAura.I_d.Legit)
            .c()
      );
      this.f_D = var3.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("randomize")
            .c("Randomize")
            .d("Hand tremor in degrees (Legit): a slow natural wobble, random inside the span for each target. 0 = none.")
            .a(0.15, 0.4)
            .b(0.0, 2.0)
            .c(0.0, 2.0)
            .a(2)
            .a("°")
            .a(() -> this.f_B.get() == KillAura.I_d.Legit)
            .a()
      );
      this.f_E = var3.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("prediction")
            .c("Prediction")
            .d("Legit: aims this many ticks ahead of moving targets (plus half your ping). Random inside the span for each target.")
            .a(0.5, 1.5)
            .b(0.0, 4.0)
            .c(0.0, 4.0)
            .a(1)
            .a("ticks")
            .a(() -> this.f_B.get() == KillAura.I_d.Legit)
            .a()
      );
      this.f_F = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("fov")
            .c("Aim FOV")
            .d("Legit: only targets within this angle around your crosshair (360 = all around).")
            .a(Double.valueOf(180.0))
            .a(10.0, 360.0)
            .b(10.0, 360.0)
            .a(0)
            .a(() -> this.f_B.get() == KillAura.I_d.Legit)
            .c()
      );
      this.f_G = var3.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                           .b("aim-at"))
                        .c("Aim At"))
                     .d("Closest = nearest point of the hitbox (smallest head turn), Chest = upper body, Eyes = head."))
                  .a(KillAura.I_a.Closest))
               .a(() -> this.f_B.get() != KillAura.I_d.None))
            .a()
      );
      this.f_H = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("move-fix")
            .c("Movement Fix")
            .d("Keeps you walking where your camera looks while the head points elsewhere (for strict anti-cheats).")
            .a(true)
            .a(() -> this.f_B.get() != KillAura.I_d.None)
            .a()
      );
      this.f_I = var4.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("players").c("Players").d("Attack players (never friends).").a(true).a());
      this.f_J = var4.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("hostiles").c("Hostile Mobs").d("Attack hostile mobs.").a(false).a());
      this.f_K = var4.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("animals").c("Animals").d("Attack animals and other passive mobs.").a(false).a());
      this.f_L = var4.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("invisibles").c("Invisible").d("Also attack invisible targets.").a(true).a());
   }

   public static LivingEntity a() {
      KillAura var0 = f_n != null ? f_n : com.duelsenjoyer.client.module.ModuleManager.a().a(KillAura.class);
      return var0 != null && var0.i() ? var0.f_R : null;
   }

   @Override
   public void g() {
      this.f_R = null;
      this.f_S = null;
      this.f_T = 0;
      this.f_U = false;
   }

   @Override
   public void h() {
      this.f_R = null;
      this.f_W = null;
      this.f_O = null;
      this.f_N.a();
      this.f_U = false;
      com.duelsenjoyer.client.util.RotationUtil.a(this);
      com.duelsenjoyer.client.util.RotationUtil.a(this.f_M);
      com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      this.f_W = null;
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null && this.f_a.gameMode != null) {
         if (this.f_U && com.duelsenjoyer.client.util.InventoryUtil.b() - this.f_V > 4L) {
            this.f_U = false;
         }

         if (var2.isAlive() && !var2.isSpectator() && !this.b(var2)) {
            if (this.f_w.get()) {
               com.duelsenjoyer.client.util.PlayerMotionUtil.a();
               LivingEntity var3 = this.a(var2);
               if (var3 != null) {
                  this.f_R = var3;
                  this.a(var2, var3);
                  return;
               }
            }

            this.f_R = this.g(var2);
            LivingEntity var8 = this.f_R;
            if (var8 != null) {
               if (this.f_s.get()) {
                  if (!CrystalHelper.b(var2.getMainHandItem())) {
                     int var4 = CrystalHelper.d();
                     if (var4 >= 0 && var4 != var2.getInventory().getSelectedSlot() && com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 30, 2)) {
                        com.duelsenjoyer.client.util.InventoryUtil.a(var4);
                     }
                  } else if (com.duelsenjoyer.client.util.CombatTimingUtil.b(this)) {
                     com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 30, 2);
                  }
               }

               if (!this.f_t.get() || CrystalHelper.b(var2.getMainHandItem())) {
                  if (var8 != this.f_O) {
                     this.f_O = var8;
                     this.f_P = (float)this.f_D.d();
                     this.f_Q = this.f_E.d();
                     this.f_N.a();
                  }

                  com.duelsenjoyer.client.util.RotationUtil.I_a var9 = this.b(var8);
                  KillAura.I_d var5 = this.f_B.get();
                  if (var5 != KillAura.I_d.None) {
                     com.duelsenjoyer.client.util.RotationUtil.a(this, var9, 50, this.c());
                  }

                  if (!this.f_U) {
                     if (this.f_T > 0) {
                        this.f_T--;
                     } else if (this.c(var2)) {
                        double var6 = this.c(var8);
                        switch (var5) {
                           case Legit:
                              if (com.duelsenjoyer.client.util.RotationUtil.a(var8, var6 + 0.5, 0.0)) {
                                 this.a(var8);
                              }
                              break;
                           case Blatant:
                              if (com.duelsenjoyer.client.util.RotationUtil.a(var8, var6 + 0.5, 0.0)) {
                                 this.a(var8);
                              } else {
                                 this.f_U = true;
                                 this.f_V = com.duelsenjoyer.client.util.InventoryUtil.b();
                                 com.duelsenjoyer.client.util.RotationUtil.a(
                                    this.f_M,
                                    var9,
                                    50,
                                    com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.b(this.f_H.get()),
                                    0.5F,
                                    2,
                                    () -> {
                                       this.f_U = false;
                                       LocalPlayer var2x = this.f_a.player;
                                       if (this.i()
                                          && var2x != null
                                          && !this.b(var2x)
                                          && this.c(var2x)
                                          && this.d(var8)
                                          && com.duelsenjoyer.client.util.RotationUtil.a(var8, 0.0) <= this.c(var8)) {
                                          this.a(var8);
                                       }
                                    }
                                 );
                              }
                              break;
                           case None:
                              this.a(var8);
                        }
                     }
                  }
               }
            }
         } else {
            this.f_R = null;
         }
      }
   }

   private double b() {
      return this.f_o.get();
   }

   private LivingEntity a(LocalPlayer var1) {
      Vec3 var2 = com.duelsenjoyer.client.util.RotationUtil.c();
      Player var3 = null;
      double var4 = this.b() + 4.0;

      for (Player var7 : this.f_a.level.players()) {
         if (var7 != var1
            && com.duelsenjoyer.client.util.PlayerMotionUtil.c(var7)
            && !com.duelsenjoyer.client.module.utility.AutoMace.b(var7)
            && CrystalHelper.a(var7, com.duelsenjoyer.client.util.FriendsManager.I_a.AURA, this.f_I.get(), this.f_J.get(), this.f_K.get(), this.f_L.get())) {
            com.duelsenjoyer.client.util.PlayerMotionUtil.I_b var8 = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var7, var2, 0.0, 1.5);
            if (var8 != null && var8.f_b < var4) {
               var4 = var8.f_b;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private void a(LocalPlayer var1, LivingEntity var2) {
      if (!this.f_t.get() || CrystalHelper.b(var1.getMainHandItem())) {
         if (this.f_B.get() != KillAura.I_d.None) {
            com.duelsenjoyer.client.util.RotationUtil.I_a var3 = var1x -> {
               com.duelsenjoyer.client.util.PlayerMotionUtil.I_b var2x = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var2, var1x, 0.0, 1.5);
               return com.duelsenjoyer.client.util.RotationUtil.a(var1x, (var2x != null ? var2x.f_a : var2.getBoundingBox()).getCenter());
            };
            com.duelsenjoyer.client.util.RotationUtil.a(this, var3, 50, this.c());
         }

         if (!this.f_U && !(CrystalHelper.c(var1) < Math.min(this.f_x.get(), 60))) {
            com.duelsenjoyer.client.util.PlayerMotionUtil.I_b var4 = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var2, com.duelsenjoyer.client.util.RotationUtil.c(), 0.0, 1.5);
            if (var4 != null && var4.f_b <= this.b() + 0.5) {
               this.f_W = var2;
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_a var1) {
      LivingEntity var2 = this.f_W;
      this.f_W = null;
      LocalPlayer var3 = this.f_a.player;
      if (var2 != null
         && var3 != null
         && this.f_a.level != null
         && this.f_a.gameMode != null
         && this.i()
         && !this.b(var3)
         && var2.isAlive()
         && !var2.isRemoved()) {
         Vec3 var4 = var3.getEyePosition();
         com.duelsenjoyer.client.util.PlayerMotionUtil.I_b var5 = com.duelsenjoyer.client.util.PlayerMotionUtil.a(var2, var4, 0.0, 1.5);
         if (var5 != null && !(var5.f_b > this.b())) {
            if (!(var5.f_b > this.f_p.get()) || com.duelsenjoyer.client.util.RotationUtil.c(var5.f_a.getCenter())) {
               if (this.f_B.get() != KillAura.I_d.Legit || a(var5.f_a.inflate(0.5), var4, this.b() + 1.5)) {
                  this.a(var2);
               }
            }
         }
      }
   }

   private static boolean a(AABB var0, Vec3 var1, double var2) {
      if (var0.contains(var1)) {
         return true;
      }

      double var4 = Math.toRadians(com.duelsenjoyer.client.util.RotationUtil.f_g);
      double var6 = Math.toRadians(com.duelsenjoyer.client.util.RotationUtil.f_h);
      Vec3 var8 = new Vec3(-Math.sin(var4) * Math.cos(var6), -Math.sin(var6), Math.cos(var4) * Math.cos(var6));
      return var0.clip(var1, var1.add(var8.scale(var2))).isPresent();
   }

   private boolean b(LocalPlayer var1) {
      return this.f_u.get() && OffhandUse.b(var1) ? true : this.f_v.get() && this.f_a.gui.screen() != null && !(this.f_a.gui.screen() instanceof ChatScreen);
   }

   private boolean c(LocalPlayer var1) {
      float var2 = CrystalHelper.c(var1);
      if (this.d(var1)) {
         return var2 >= Math.max(this.f_x.get(), 92);
      }

      KillAura.I_b var3 = this.f_y.get();
      float var4 = var3 == KillAura.I_b.Off ? this.f_x.get().intValue() : Math.max(this.f_x.get(), 92);
      if (var2 < var4) {
         return false;
      }

      return switch (var3) {
         case Off -> true;
         case Smart -> !CrystalHelper.b(var1) || CrystalHelper.a(var1) && var1.getDeltaMovement().y < 0.0;
         case Only -> CrystalHelper.a(var1) && var1.getDeltaMovement().y < 0.0;
      };
   }

   private void a(LivingEntity var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.gameMode != null && var1.isAlive() && !var1.isRemoved()) {
         if (com.duelsenjoyer.client.util.WeaponUtil.a(var2.getMainHandItem())) {
            if (CrystalHelper.a(var2, var1)) {
               this.f_S = var1;
               this.f_T = this.f_A.e();
            }
         } else {
            boolean var3 = CrystalHelper.c(var2) > 90.0F && this.d(var2);
            boolean var4 = false;
            if (var3) {
               var4 = this.f(var2);
            }

            this.f_a.gameMode.attack(var2, var1);
            com.duelsenjoyer.client.util.EntityUtil.a(var2);
            if (var3) {
               this.a(var2, var4);
            }

            this.f_S = var1;
            this.f_T = this.f_A.e();
         }
      }
   }

   private boolean d(LocalPlayer var1) {
      return this.f_z.get()
            && !var1.onClimbable()
            && !var1.isInWater()
            && !var1.isInLava()
            && !var1.isMobilityRestricted()
            && !var1.isPassenger()
            && !var1.getAbilities().flying
            && !var1.isFallFlying()
            && e(var1)
         ? this.f_a.level.noCollision(var1, var1.getBoundingBox().expandTowards(0.0, 0.0625, 0.0))
         : false;
   }

   private static boolean e(LocalPlayer var0) {
      AABB var1 = var0.getBoundingBox().deflate(0.001);

      for (BlockPos var3 : BlockPos.betweenClosed(
         Mth.floor(var1.minX), Mth.floor(var1.minY), Mth.floor(var1.minZ), Mth.floor(var1.maxX), Mth.floor(var1.maxY), Mth.floor(var1.maxZ)
      )) {
         if (var0.level().getBlockState(var3).is(Blocks.COBWEB)) {
            return true;
         }
      }

      return false;
   }

   private boolean f(LocalPlayer var1) {
      ClientPacketListener var2 = this.f_a.getConnection();
      if (var2 == null) {
         return false;
      }

      boolean var3 = var1.isSprinting();
      if (var3) {
         var2.send(new ServerboundPlayerCommandPacket(var1, Action.STOP_SPRINTING));
      }

      double var4 = var1.getX();
      double var6 = var1.getY();
      double var8 = var1.getZ();
      var2.send(new Pos(var4, var6 + 0.0625, var8, false, var1.horizontalCollision));
      var2.send(new Pos(var4, var6, var8, false, var1.horizontalCollision));
      return var3;
   }

   private void a(LocalPlayer var1, boolean var2) {
      ClientPacketListener var3 = this.f_a.getConnection();
      if (var3 != null) {
         if (var1.onGround()) {
            var3.send(new StatusOnly(true, var1.horizontalCollision));
         }

         if (var2 && var1.isSprinting()) {
            var3.send(new ServerboundPlayerCommandPacket(var1, Action.START_SPRINTING));
         }
      }
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_f c() {
      return this.f_B.get() == KillAura.I_d.Legit
         ? com.duelsenjoyer.client.util.RotationUtil.I_f.a(this.f_C.get().floatValue(), this.f_P).b(this.f_H.get())
         : com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.b(this.f_H.get());
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_a b(LivingEntity var1) {
      com.duelsenjoyer.client.util.RotationUtil.I_b var2 = switch ((KillAura.I_a)this.f_G.get()) {
         case Closest -> com.duelsenjoyer.client.util.RotationUtil.I_b.Closest;
         case Chest -> com.duelsenjoyer.client.util.RotationUtil.I_b.Chest;
         case Eyes -> com.duelsenjoyer.client.util.RotationUtil.I_b.Eyes;
      };
      return this.f_B.get() == KillAura.I_d.Legit
         ? this.f_N.c(var1, var2, this.f_Q + com.duelsenjoyer.client.util.RotationUtil.v() * 0.5, 0.0)
         : com.duelsenjoyer.client.util.RotationUtil.a(var1, var2, 0.0F, 0.0);
   }

   private double c(LivingEntity var1) {
      return com.duelsenjoyer.client.util.RotationUtil.b(var1) ? this.f_o.get() : this.f_p.get();
   }

   private boolean d(LivingEntity var1) {
      if (!CrystalHelper.a(var1, com.duelsenjoyer.client.util.FriendsManager.I_a.AURA, this.f_I.get(), this.f_J.get(), this.f_K.get(), this.f_L.get())) {
         return false;
      } else {
         double var2 = com.duelsenjoyer.client.util.RotationUtil.a(var1, 0.0);
         if (var2 > Math.max(this.f_o.get(), this.f_p.get())) {
            return false;
         } else if (var2 > Math.min(this.f_o.get(), this.f_p.get()) && var2 > (com.duelsenjoyer.client.util.RotationUtil.b(var1) ? this.f_o.get() : this.f_p.get())) {
            return false;
         } else if (this.f_B.get() == KillAura.I_d.Legit && this.f_F.get() < 360.0) {
            float[] var4 = com.duelsenjoyer.client.util.RotationUtil.c(var1, com.duelsenjoyer.client.util.RotationUtil.I_b.Closest, 0.0F, 0.0);
            return com.duelsenjoyer.client.util.RotationUtil.c(var4[0], var4[1]) <= this.f_F.get() / 2.0;
         } else {
            return true;
         }
      }
   }

   private double e(LivingEntity var1) {
      return switch ((KillAura.I_c)this.f_r.get()) {
         case Distance -> com.duelsenjoyer.client.util.RotationUtil.a(var1, 0.0);
         case Health -> var1.getHealth() + var1.getAbsorptionAmount();
         case Angle -> {
            float[] var2 = com.duelsenjoyer.client.util.RotationUtil.c(var1, com.duelsenjoyer.client.util.RotationUtil.I_b.Chest, 0.0F, 0.0);
            yield com.duelsenjoyer.client.util.RotationUtil.c(var2[0], var2[1]);
         }
      };
   }

   private LivingEntity g(LocalPlayer var1) {
      boolean var2 = this.f_q.get() == KillAura.I_e.Single;
      if (var2 && this.f_R != null && this.d(this.f_R)) {
         return this.f_R;
      }

      LivingEntity var3 = null;
      double var4 = 1.7976931348623157E308;
      LivingEntity var6 = null;

      for (Entity var8 : this.f_a.level.entitiesForRendering()) {
         if (var8 instanceof LivingEntity var9 && var8 != var1 && this.d(var9)) {
            if (!var2 && var9 == this.f_S) {
               var6 = var9;
            } else {
               double var10 = this.e(var9);
               if (var10 < var4) {
                  var4 = var10;
                  var3 = var9;
               }
            }
         }
      }

      return var3 != null ? var3 : var6;
   }

   public enum I_a {
      Closest,
      Chest,
      Eyes;
   }

   public enum I_b {
      Off,
      Smart,
      Only;
   }

   public enum I_c {
      Distance,
      Health,
      Angle;
   }

   public enum I_d {
      Legit,
      Blatant,
      None;
   }

   public enum I_e {
      Single,
      Switch;
   }
}
