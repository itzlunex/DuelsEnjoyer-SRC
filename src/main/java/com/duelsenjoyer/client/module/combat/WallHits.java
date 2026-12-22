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
         com.duelsenjoyer.client.module.Category.COMBAT,
         "wall-hits",
         "Wall Hits",
         "Hit enemies through walls: if an enemy stands behind the block you look at (in reach), your click hits the enemy. Your head turns exactly onto the hitbox; 1 click = at most 1 packet."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("max-distance")
            .title("Max Distance")
            .description("Max distance from your eyes to the enemy's real hitbox (capped at your reach). 3.0 is accepted by every server.")
            .defaultValue(Double.valueOf(3.0))
            .range(1.0, 6.0)
            .sliderRange(1.0, 4.5)
            .decimalPlaces(2)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-with-weapon")
            .title("Only With Weapon")
            .description("Only while you hold a sword, axe, mace, spear or trident, so you can still mine with tools.")
            .defaultValue(false)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("aim-help")
            .title("Aim Help")
            .description("The hidden enemy only has to be within this many degrees of your crosshair. 0 = you aim exactly at it through the wall.")
            .defaultValue(Double.valueOf(20.0))
            .range(0.0, 60.0)
            .sliderRange(0.0, 60.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stop-mining")
            .title("Don't Mine When Enemy Behind")
            .description("While you hold attack, the block in front is not mined when an enemy stands behind it.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("players").title("Players").description("Hit players behind blocks (never friends).").defaultValue(true).build());
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("mobs").title("Mobs").description("Also hit mobs behind blocks.").defaultValue(false).build());
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("debug-log")
            .title("Debug log (for support)")
            .description(
               "Writes every attack packet to duelsenjoyer/logs/wallhits.log: distance, wall yes/no, server rotation and whether the server counted the hit. Sends nothing extra."
            )
            .defaultValue(false)
            .build()
      );
      com.duelsenjoyer.client.util.CombatLogger.a(() -> this.f_t.get());
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Wall bypass");
      this.f_u = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("wall-mode"))
                     .title("Wall Mode"))
                  .description(
                     "Only when a block is between you and the enemy. Normal = head turn + hit, no extra position. Nudge = the movement packet of the aim tick moves you a little towards the enemy, the next one puts you back (still 1 position packet per tick)."
                  ))
               .defaultValue(WallHits.I_c.Normal))
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("nudge-distance")
            .title("Nudge Distance")
            .description("How far (blocks) the position moves towards the enemy, horizontally.")
            .defaultValue(Double.valueOf(0.25))
            .range(0.05, 0.6)
            .sliderRange(0.05, 0.6)
            .decimalPlaces(2)
            .visible(() -> this.f_u.get() == WallHits.I_c.Nudge)
            .build()
      );
      this.f_w = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("nudge-timing"))
                        .title("Nudge Timing"))
                     .description(
                        "Tick Before = nudged packet, hit at the start of the next tick (before that tick's packet). Same Tick = hit right after the nudged packet in the same tick."
                     ))
                  .defaultValue(WallHits.I_b.TickBefore))
               .visible(() -> this.f_u.get() == WallHits.I_c.Nudge))
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("nudge-into-wall")
            .title("Nudge Into Wall")
            .description("Off = the nudge stops before your hitbox would touch a block. On = it may move into the wall.")
            .defaultValue(false)
            .visible(() -> this.f_u.get() == WallHits.I_c.Nudge)
            .build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("nudge-off-ground")
            .title("Nudge Off Ground")
            .description("The nudged packet says you are not on the ground.")
            .defaultValue(false)
            .visible(() -> this.f_u.get() == WallHits.I_c.Nudge)
            .build()
      );
      this.f_z = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("aim-point"))
                     .title("Aim Point"))
                  .description("Center = middle of the hitbox shrunk by 0.1. Nearest Face = the closest point of the real hitbox (shortest reach)."))
               .defaultValue(WallHits.I_a.Center))
            .build()
      );
      this.chatFeedback = false;
   }

   public static double a() {
      WallHits var0 = u();
      return var0 != null && var0.isActive() && var0.f_u.get() == WallHits.I_c.Nudge ? var0.f_v.get() : 0.0;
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
      return var0 != null && var0.isActive() && var0.f_z.get() == WallHits.I_a.NearestFace;
   }

   private static WallHits u() {
      WallHits var0 = f_m;
      return var0 != null ? var0 : com.duelsenjoyer.client.module.ModuleManager.a().a(WallHits.class);
   }

   private double v() {
      return Math.min(this.f_n.get(), this.mc.player.entityInteractionRange());
   }

   public static double t() {
      WallHits var0 = u();
      return var0 == null ? 20.0 : var0.f_o.get();
   }

   public static boolean a(HitResult var0) {
      WallHits var1 = u();
      if (var1 != null && var1.mc.player != null && var0 != null && var0.getType() == Type.BLOCK) {
         com.duelsenjoyer.client.util.TimerUtil.I_a var2 = var1.isActive() ? var1.w() : null;
         double var3 = var2 != null ? var1.v() : 3.0;
         if (var2 == null) {
            var2 = com.duelsenjoyer.client.module.utility.AutoMace.c(var0);
         }

         if (var2 == null) {
            return false;
         }

         if (var2.d()
            && com.duelsenjoyer.client.util.TimerUtil.a(var1.mc.player) < 0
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
      if (var1 != null && var1.isActive() && var0 != null && var0.getType() == Type.BLOCK) {
         com.duelsenjoyer.client.util.TimerUtil.I_a var2 = var1.w();
         return var2 != null && var2.d() ? var2.m_a() : null;
      } else {
         return null;
      }
   }

   public static boolean c(HitResult var0) {
      WallHits var1 = u();
      return var1 != null && var1.isActive() && var1.f_q.get() && var0 != null && var0.getType() == Type.BLOCK && var1.w() != null;
   }

   private com.duelsenjoyer.client.util.TimerUtil.I_a w() {
      LocalPlayer var1 = this.mc.player;
      return var1 != null && this.mc.level != null && !var1.isSpectator() && (!this.f_p.get() || CrystalHelper.b(var1.getMainHandItem()))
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
