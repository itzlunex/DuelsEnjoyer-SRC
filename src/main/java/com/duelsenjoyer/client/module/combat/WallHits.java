package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class WallHits extends com.duelsenjoyer.client.module.Module {
   private static WallHits f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<WallHits.I_c> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<WallHits.I_b> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<WallHits.I_a> f_z;

   public WallHits() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "wall-hits",
         "Wall Hits",
         "Hit enemies through walls: if an enemy stands behind the block you look at (in reach), your click hits the enemy. Your head turns exactly onto the hitbox; 1 click = at most 1 packet."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("max-distance")
            .c("Max Distance")
            .d("Max distance from your eyes to the enemy's real hitbox (capped at your reach). 3.0 is accepted by every server.")
            .a(Double.valueOf(3.0))
            .a(1.0, 6.0)
            .b(1.0, 4.5)
            .a(2)
            .c()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("only-with-weapon")
            .c("Only With Weapon")
            .d("Only while you hold a sword, axe, mace, spear or trident, so you can still mine with tools.")
            .a(false)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("aim-help")
            .c("Aim Help")
            .d("The hidden enemy only has to be within this many degrees of your crosshair. 0 = you aim exactly at it through the wall.")
            .a(Double.valueOf(20.0))
            .a(0.0, 60.0)
            .b(0.0, 60.0)
            .a(0)
            .c()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("stop-mining")
            .c("Don't Mine When Enemy Behind")
            .d("While you hold attack, the block in front is not mined when an enemy stands behind it.")
            .a(true)
            .a()
      );
      this.f_r = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("players").c("Players").d("Hit players behind blocks (never friends).").a(true).a());
      this.f_s = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("mobs").c("Mobs").d("Also hit mobs behind blocks.").a(false).a());
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("debug-log")
            .c("Debug log (for support)")
            .d(
               "Writes every attack packet to duelsenjoyer/logs/wallhits.log: distance, wall yes/no, server rotation and whether the server counted the hit. Sends nothing extra."
            )
            .a(false)
            .a()
      );
      com.duelsenjoyer.client.util.CombatLogger.a(() -> this.f_t.get());
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Wall bypass");
      this.f_u = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("wall-mode"))
                     .c("Wall Mode"))
                  .d(
                     "Only when a block is between you and the enemy. Normal = head turn + hit, no extra position. Nudge = the movement packet of the aim tick moves you a little towards the enemy, the next one puts you back (still 1 position packet per tick)."
                  ))
               .a(WallHits.I_c.Normal))
            .a()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("nudge-distance")
            .c("Nudge Distance")
            .d("How far (blocks) the position moves towards the enemy, horizontally.")
            .a(Double.valueOf(0.25))
            .a(0.05, 0.6)
            .b(0.05, 0.6)
            .a(2)
            .a(() -> this.f_u.get() == WallHits.I_c.Nudge)
            .c()
      );
      this.f_w = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                           .b("nudge-timing"))
                        .c("Nudge Timing"))
                     .d(
                        "Tick Before = nudged packet, hit at the start of the next tick (before that tick's packet). Same Tick = hit right after the nudged packet in the same tick."
                     ))
                  .a(WallHits.I_b.TickBefore))
               .a(() -> this.f_u.get() == WallHits.I_c.Nudge))
            .a()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("nudge-into-wall")
            .c("Nudge Into Wall")
            .d("Off = the nudge stops before your hitbox would touch a block. On = it may move into the wall.")
            .a(false)
            .a(() -> this.f_u.get() == WallHits.I_c.Nudge)
            .a()
      );
      this.f_y = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("nudge-off-ground")
            .c("Nudge Off Ground")
            .d("The nudged packet says you are not on the ground.")
            .a(false)
            .a(() -> this.f_u.get() == WallHits.I_c.Nudge)
            .a()
      );
      this.f_z = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("aim-point"))
                     .c("Aim Point"))
                  .d("Center = middle of the hitbox shrunk by 0.1. Nearest Face = the closest point of the real hitbox (shortest reach)."))
               .a(WallHits.I_a.Center))
            .a()
      );
      this.f_j = false;
   }

   public static double a() {
      WallHits var0 = u();
      return var0 != null && var0.i() && var0.f_u.get() == WallHits.I_c.Nudge ? var0.f_v.get() : 0.0;
   }

   public static boolean b() {
      WallHits var0 = u();
      return var0 != null && var0.f_w.get() == WallHits.I_b.SameTick;
   }

   public static boolean c() {
      WallHits var0 = u();
      return var0 != null && var0.f_x.get();
   }

   public static boolean d() {
      WallHits var0 = u();
      return var0 != null && var0.f_y.get();
   }

   public static boolean e() {
      WallHits var0 = u();
      return var0 != null && var0.i() && var0.f_z.get() == WallHits.I_a.NearestFace;
   }

   private static WallHits u() {
      WallHits var0 = f_m;
      return var0 != null ? var0 : com.duelsenjoyer.client.module.ModuleManager.a().a(WallHits.class);
   }

   private double v() {
      return Math.min(this.f_n.get(), this.f_a.player.entityInteractionRange());
   }

   public static double t() {
      WallHits var0 = u();
      return var0 == null ? 20.0 : var0.f_o.get();
   }

   public static boolean a(HitResult var0) {
      WallHits var1 = u();
      if (var1 != null && var1.f_a.player != null && var0 != null && var0.getType() == Type.BLOCK) {
         com.duelsenjoyer.client.util.TimerUtil.I_a var2 = var1.i() ? var1.w() : null;
         double var3 = var2 != null ? var1.v() : 3.0;
         if (var2 == null) {
            var2 = com.duelsenjoyer.client.module.utility.AutoMace.c(var0);
         }

         if (var2 == null) {
            return false;
         }

         if (var2.d()
            && com.duelsenjoyer.client.util.TimerUtil.a(var1.f_a.player) < 0
            && com.duelsenjoyer.client.util.TimerUtil.b(var2.m_b(), var3)
            && !com.duelsenjoyer.client.util.TimerUtil.a(var2.m_b())) {
            return false;
         }

         com.duelsenjoyer.client.util.TimerUtil.a(var2.m_b(), var3);
         return true;
      } else {
         return false;
      }
   }

   public static EntityHitResult b(HitResult var0) {
      WallHits var1 = u();
      if (var1 != null && var1.i() && var0 != null && var0.getType() == Type.BLOCK) {
         com.duelsenjoyer.client.util.TimerUtil.I_a var2 = var1.w();
         return var2 != null && var2.d() ? var2.m_a() : null;
      } else {
         return null;
      }
   }

   public static boolean c(HitResult var0) {
      WallHits var1 = u();
      return var1 != null && var1.i() && var1.f_q.get() && var0 != null && var0.getType() == Type.BLOCK && var1.w() != null;
   }

   private com.duelsenjoyer.client.util.TimerUtil.I_a w() {
      LocalPlayer var1 = this.f_a.player;
      return var1 != null && this.f_a.level != null && !var1.isSpectator() && (!this.f_p.get() || CrystalHelper.b(var1.getMainHandItem()))
         ? com.duelsenjoyer.client.util.TimerUtil.a(this.v(), this.f_o.get(), this.f_r.get(), this.f_s.get())
         : null;
   }

   public enum I_a {
      Center,
      NearestFace;
   }

   public enum I_b {
      TickBefore,
      SameTick;
   }

   public enum I_c {
      Normal,
      Nudge;
   }
}
