package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class SilentAim extends com.duelsenjoyer.client.module.Module {
   private static SilentAim f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private final com.duelsenjoyer.client.setting.Setting<SilentAim.I_c> f_p;
   private final com.duelsenjoyer.client.setting.Setting<SilentAim.I_a> f_q;
   private final com.duelsenjoyer.client.setting.RangeSetting f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.RangeSetting f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<SilentAim.I_b> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A;
   private final com.duelsenjoyer.client.setting.RangeSetting f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private LivingEntity f_I;
   private final com.duelsenjoyer.client.util.RotationUtil.I_c f_J = new com.duelsenjoyer.client.util.RotationUtil.I_c();
   private LivingEntity f_K;
   private long f_L;
   private double f_M;
   private double f_N;
   private float f_O;
   private int f_P;
   private final Object f_Q = new Object();

   public SilentAim() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "silent-aim",
         "Turns your head to the best opponent for the server only. Your camera stays still, others (and you in third person) see the head turn. Your clicks hit the aimed target."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Rotation");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Targets");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .description("Aims at targets up to this far away (blocks).")
            .defaultValue(Double.valueOf(4.5))
            .range(1.0, 8.0)
            .sliderRange(1.0, 8.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fov")
            .description("Only targets within this angle around your crosshair (360 = all around).")
            .defaultValue(Double.valueOf(180.0))
            .range(10.0, 360.0)
            .sliderRange(10.0, 360.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_p = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("priority"))
                  .description("Which target is picked first: closest, lowest health, or closest to your crosshair."))
               .defaultValue(SilentAim.I_c.Distance))
            .build()
      );
      this.f_q = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("aim-at"))
                  .description("Closest = the nearest point of the hitbox (smallest head turn), Eyes = head height, Chest = upper body."))
               .defaultValue(SilentAim.I_a.Closest))
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("prediction")
            .description(
               "Aims ahead of moving targets by this many ticks (velocity, acceleration, jumps and gravity are simulated). A new value inside the span is picked for every target and drifts slowly."
            )
            .defaultValue(0.5, 1.5)
            .range(0.0, 6.0)
            .sliderRange(0.0, 4.0)
            .decimalPlaces(1)
            .unit("ticks")
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ping-prediction")
            .description("Adds half of your ping on top of the prediction (what the server sees when your rotation arrives).")
            .defaultValue(true)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("reaction-time")
            .description("Pause before the head starts turning to a NEW target, like a human reaction. Random inside the span. 0 = instant.")
            .defaultValue(50.0, 120.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 300.0)
            .unit("ms")
            .build()
      );
      this.f_u = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("line-of-sight").description("Only targets you can see (no aiming through walls).").defaultValue(true).build());
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-with-weapon").description("Only while you hold a sword, axe, mace, spear or trident.").defaultValue(false).build()
      );
      this.f_w = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-when-close").description("Only turns your head when the target is really close.").defaultValue(false).build());
      this.f_x = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("close-range")
            .description("Distance for \"only when close\" (blocks).")
            .defaultValue(Double.valueOf(3.5))
            .range(1.0, 6.0)
            .sliderRange(1.0, 6.0)
            .decimalPlaces(1)
            .visible(() -> this.f_w.get())
            .build()
      );
      this.f_y = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("redirect-clicks")
            .description("Your left click hits the aimed target when it is in reach, even if your crosshair is next to it.")
            .defaultValue(true)
            .build()
      );
      this.f_z = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mode"))
                  .description("Legit = turns smoothly like a real mouse. Instant = snaps to the target every tick."))
               .defaultValue(SilentAim.I_b.Legit))
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("turn-speed")
            .description("Fastest head turn in degrees per tick (Legit). Big turns still speed up and slow down smoothly like a hand; small ones are short corrections.")
            .defaultValue(Double.valueOf(45.0))
            .range(5.0, 180.0)
            .sliderRange(5.0, 180.0)
            .decimalPlaces(0)
            .visible(() -> this.f_z.get() == SilentAim.I_b.Legit)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("randomize")
            .description("Hand tremor in degrees (Legit): a slow, natural wobble, not jitter. Random inside the span for each target. 0 = none.")
            .defaultValue(0.15, 0.4)
            .range(0.0, 2.0)
            .sliderRange(0.0, 2.0)
            .decimalPlaces(2)
            .unit("°")
            .visible(() -> this.f_z.get() == SilentAim.I_b.Legit)
            .build()
      );
      this.f_C = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("move-fix")
            .description("Keeps you walking where you look while the head points elsewhere (needed on strict anti-cheats).")
            .defaultValue(false)
            .build()
      );
      this.f_D = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("free-camera")
            .title("Free Camera While Locked")
            .description(
               "While the aim is locked on a target, your mouse only turns your view: your body follows the aim and WASD still walks where you look (the keys are turned into the aimed direction, so the server sees normal movement and you do not rubberband). When the lock ends, the aim turns back to your view without the view jumping."
            )
            .defaultValue(true)
            .build()
      );
      this.f_E = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("players").description("Aim at players (never at friends).").defaultValue(true).build());
      this.f_F = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hostiles").description("Aim at hostile mobs.").defaultValue(false).build());
      this.f_G = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("animals").description("Aim at animals and other passive mobs.").defaultValue(false).build());
      this.f_H = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("invisibles").description("Also aim at invisible targets.").defaultValue(true).build());
   }

   public static LivingEntity a() {
      SilentAim var0 = f_m != null ? f_m : com.duelsenjoyer.client.module.ModuleManager.a().a(SilentAim.class);
      return var0 != null && var0.isActive() ? var0.f_I : null;
   }

   @Override
   public void onDeactivate() {
      this.f_I = null;
      this.f_K = null;
      this.f_J.a();
      com.duelsenjoyer.client.util.RotationUtil.a(this);
      com.duelsenjoyer.client.util.RotationUtil.a(this.f_Q);
      com.duelsenjoyer.client.util.RotationUtil.d(this);
      com.duelsenjoyer.client.util.RotationUtil.d(this.f_Q);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.level != null
         && !var2.isSpectator()
         && !(this.mc.gui.screen() instanceof AbstractContainerScreen)
         && (!this.f_v.get() || Hitboxes.a(var2))) {
         this.f_I = this.e();
         if (this.f_I == null) {
            this.f_K = null;
         } else {
            long var3 = System.currentTimeMillis();
            if (this.f_I != this.f_K) {
               this.f_K = this.f_I;
               this.f_L = var3 + (this.f_z.get() == SilentAim.I_b.Legit ? (long)this.f_t.randomDouble() : 0L);
               this.f_M = this.f_r.randomDouble();
               this.f_N = this.f_M;
               this.f_O = (float)this.f_B.randomDouble();
               this.f_P = 20 + (int)(Math.random() * 30.0);
               this.f_J.a();
            } else if (--this.f_P <= 0) {
               this.f_M = this.f_r.randomDouble();
               this.f_P = 20 + (int)(Math.random() * 30.0);
            }

            this.f_N = this.f_N + (this.f_M - this.f_N) * 0.1;
            if (var3 >= this.f_L) {
               com.duelsenjoyer.client.util.RotationUtil.a(this, this.a(this.f_I), 10, this.d());
               if (this.f_D.get()) {
                  com.duelsenjoyer.client.util.RotationUtil.c(this);
               }
            }
         }
      } else {
         this.f_I = null;
      }
   }

   private double b() {
      return this.f_N + (this.f_s.get() ? com.duelsenjoyer.client.util.RotationUtil.v() * 0.5 : 0.0);
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_b c() {
      return switch ((SilentAim.I_a)this.f_q.get()) {
         case Closest -> com.duelsenjoyer.client.util.RotationUtil.I_b.Closest;
         case Eyes -> com.duelsenjoyer.client.util.RotationUtil.I_b.Eyes;
         case Chest -> com.duelsenjoyer.client.util.RotationUtil.I_b.Chest;
      };
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_a a(LivingEntity var1) {
      return this.f_J.c(var1, this.c(), this.b(), 0.0);
   }

   private com.duelsenjoyer.client.util.RotationUtil.I_f d() {
      return this.f_z.get() == SilentAim.I_b.Instant
         ? com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.b(this.f_C.get())
         : com.duelsenjoyer.client.util.RotationUtil.I_f.a(this.f_A.get().floatValue(), this.f_O).b(this.f_C.get());
   }

   private float[] b(LivingEntity var1) {
      return com.duelsenjoyer.client.util.RotationUtil.c(var1, this.c(), 0.0F, 0.0);
   }

   private LivingEntity e() {
      LivingEntity var1 = null;
      double var2 = 1.7976931348623157E308;

      for (Entity var5 : this.mc.level.entitiesForRendering()) {
         if (var5 instanceof LivingEntity var6 && this.d(var6)) {
            double var7 = this.c(var6);
            if (var7 < var2) {
               var2 = var7;
               var1 = var6;
            }
         }
      }

      if (this.f_I != null && var1 != null && var1 != this.f_I && this.d(this.f_I)) {
         double var9 = switch ((SilentAim.I_c)this.f_p.get()) {
            case Distance -> 1.0;
            case Health -> 4.0;
            case Angle -> 15.0;
         };
         if (this.c(this.f_I) <= var2 + var9) {
            return this.f_I;
         }
      }

      return var1;
   }

   private double c(LivingEntity var1) {
      return switch ((SilentAim.I_c)this.f_p.get()) {
         case Distance -> com.duelsenjoyer.client.util.RotationUtil.a(var1, 0.0);
         case Health -> var1.getHealth() + var1.getAbsorptionAmount();
         case Angle -> {
            float[] var2 = this.b(var1);
            yield com.duelsenjoyer.client.util.RotationUtil.c(var2[0], var2[1]);
         }
      };
   }

   private boolean d(LivingEntity var1) {
      LocalPlayer var2 = this.mc.player;
      if (var1 != var2 && var1.isAlive() && !var1.isRemoved() && !(var1.getHealth() <= 0.0F) && !(var1 instanceof ArmorStand)) {
         if (var1 instanceof Player var3) {
            if (!this.f_E.get() || var3.isSpectator() || var3.isCreative() || com.duelsenjoyer.client.util.FriendsManager.a(var3, com.duelsenjoyer.client.util.FriendsManager.I_a.AIM)) {
               return false;
            }
         } else if (var1 instanceof Enemy) {
            if (!this.f_F.get()) {
               return false;
            }
         } else if (!this.f_G.get()) {
            return false;
         }

         if (var1.isInvisible() && !this.f_H.get()) {
            return false;
         }

         double var6 = com.duelsenjoyer.client.util.RotationUtil.a(var1, Hitboxes.a(var1));
         if (!(var6 > this.f_n.get()) && (!this.f_w.get() || !(var6 > this.f_x.get()))) {
            if (this.f_o.get() < 360.0) {
               float[] var5 = this.b(var1);
               if (com.duelsenjoyer.client.util.RotationUtil.c(var5[0], var5[1]) > this.f_o.get() / 2.0) {
                  return false;
               }
            }

            return !this.f_u.get() || com.duelsenjoyer.client.util.RotationUtil.b(var1);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static SilentAim.I_d a(HitResult var0) {
      SilentAim var1 = f_m;
      LocalPlayer var2 = var1 == null ? null : var1.mc.player;
      if (var1 == null || var2 == null || !var1.isActive() || !var1.f_y.get() || var1.mc.gameMode == null) {
         return null;
      }

      if (var0 instanceof EntityHitResult) {
         return null;
      }

      if (WebHit.a(var0) != null) {
         return null;
      }

      LivingEntity var3 = var1.f_I;
      if (var3 != null && var3.isAlive() && !var3.isRemoved() && !com.duelsenjoyer.client.util.FriendsManager.a(var3, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER)) {
         double var4 = var2.entityInteractionRange();
         AABB var6 = Hitboxes.c(var3);
         Vec3 var7 = var2.getEyePosition();
         if (Math.sqrt(var6.distanceToSqr(var7)) > var4) {
            return null;
         }

         if (com.duelsenjoyer.client.util.RotationUtil.a(var7, com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h, var6, var4)) {
            Vec3 var8 = var7.add(com.duelsenjoyer.client.util.RotationUtil.d(com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h).scale(var4));
            Vec3 var9 = var6.contains(var7) ? var7 : var6.clip(var7, var8).orElse(com.duelsenjoyer.client.util.RotationUtil.a(var6, var7));
            return new SilentAim.I_d(new EntityHitResult(var3, var9), false);
         }

         if (var1.f_z.get() != SilentAim.I_b.Instant) {
            return null;
         }

         if (var1.f_D.get()) {
            com.duelsenjoyer.client.util.RotationUtil.c(var1.f_Q);
         }

         com.duelsenjoyer.client.util.RotationUtil.a(
            var1.f_Q,
            var1.a(var3),
            50,
            com.duelsenjoyer.client.util.RotationUtil.I_f.f_a.b(var1.f_C.get()),
            0.5F,
            2,
            () -> {
               LocalPlayer var2x = var1.mc.player;
               if (var2x != null
                  && var1.mc.gameMode != null
                  && var3.isAlive()
                  && !var3.isRemoved()
                  && Math.sqrt(Hitboxes.c(var3).distanceToSqr(var2x.getEyePosition())) <= var2x.entityInteractionRange()) {
                  CrystalHelper.a(true);

                  try {
                     CrystalHelper.a(var2x, var3);
                  } finally {
                     CrystalHelper.a(false);
                  }
               }
            }
         );
         return new SilentAim.I_d(null, true);
      } else {
         return null;
      }
   }

   public enum I_a {
      Closest,
      Eyes,
      Chest;
   }

   public enum I_b {
      Legit,
      Instant;
   }

   public enum I_c {
      Distance,
      Health,
      Angle;
   }

   public record I_d(EntityHitResult a, boolean b) {
   }
}
