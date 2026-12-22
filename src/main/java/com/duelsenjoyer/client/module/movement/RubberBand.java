package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.event.RenderHudEvent;
import com.duelsenjoyer.client.module.social.NotificationToastRenderer;
import com.duelsenjoyer.client.module.render.Freecam;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.util.RotationUtil;
import com.duelsenjoyer.client.mixin.InputAccessor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class RubberBand extends com.duelsenjoyer.client.module.Module {
   private static RubberBand f_m;
   private static final double f_n = 8.0;
   private static final double f_o = 0.02;
   private static final double f_p = 6.0;
   private static final long f_q = 3000L;
   private final SettingGroup f_r = this.settings.getDefaultGroup();
   private final SettingGroup f_s = this.settings.createGroup("Server Lag");
   private final SettingGroup f_t = this.settings.createGroup("Display");
   private final Setting<Boolean> f_u = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stop-sprint-on-setback")
            .description(
               "After a setback: stops sprinting and briefly lets go of the movement keys so the server can resync. 3 setbacks in a row = a few seconds without sprinting."
            )
            .defaultValue(true)
            .build()
      );
   private final Setting<Integer> f_v = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("settle-ticks")
            .description("How long movement is released after a setback (20 ticks = 1 second). 0 = only stop sprinting.")
            .defaultValue(Integer.valueOf(2))
            .range(0, 10)
            .sliderRange(0, 6)
            .visible(this.f_u::get)
            .build()
      );
   private final Setting<Integer> f_w = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("cooldown")
            .description("Seconds without sprinting after 3 setbacks within 3 seconds.")
            .defaultValue(Integer.valueOf(3))
            .range(1, 15)
            .sliderRange(1, 8)
            .visible(this.f_u::get)
            .build()
      );
   private final Setting<Boolean> f_x = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-modules")
            .description(
               "After a setback: bots stop for the settle time, aiming modules hold your camera rotation for a moment and Velocity's held packets are applied at once."
            )
            .defaultValue(true)
            .build()
      );
   private final Setting<Boolean> f_y = this.f_r
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("smooth-camera").description("Purely visual: the camera glides to the new position instead of jumping.").defaultValue(true).build());
   private final Setting<Integer> f_z = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("smooth-time")
            .description("Milliseconds the camera needs to glide to the new position.")
            .defaultValue(Integer.valueOf(160))
            .range(40, 500)
            .sliderRange(60, 350)
            .visible(this.f_y::get)
            .build()
      );
   private final Setting<Boolean> f_A = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-on-lag")
            .description("While the server does not answer or runs slow, you stop sprinting until it catches up, so you do not run ahead and get pulled back.")
            .defaultValue(true)
            .build()
      );
   private final Setting<Integer> f_B = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("lag-threshold")
            .description("Milliseconds without any packet from the server before it counts as lag.")
            .defaultValue(Integer.valueOf(1200))
            .range(300, 5000)
            .sliderRange(500, 3000)
            .build()
      );
   private final Setting<Integer> f_C = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tps-limit")
            .description("Below this many ticks per second the server counts as slow (20 = perfect). 0 = ignore TPS.")
            .defaultValue(Integer.valueOf(14))
            .range(0, 19)
            .sliderRange(0, 19)
            .build()
      );
   private final Setting<Boolean> f_D = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stand-still-on-freeze")
            .description("During a full freeze (twice the lag threshold without packets) you also stop walking. Not while flying with an elytra or riding.")
            .defaultValue(false)
            .visible(this.f_A::get)
            .build()
      );
   private final Setting<Boolean> f_E = this.f_t
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("notify").description("Shows a toast \"Rubberband! (x3)\" when the server pulls you back.").defaultValue(true).build());
   private final Setting<Boolean> f_F = this.f_t
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("lag-indicator").description("Small badge at the top of the screen: setbacks, server lag and low TPS.").defaultValue(true).build());
   private final Setting<Integer> f_G = this.f_t
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("y-offset")
            .description("Distance of the badge from the top of the screen.")
            .defaultValue(Integer.valueOf(26))
            .range(0, 200)
            .sliderRange(0, 100)
            .visible(this.f_F::get)
            .build()
      );
   private volatile long f_H = System.nanoTime();
   private volatile float f_I = 20.0F;
   private long f_J = -1L;
   private long f_K;
   private long f_L;
   private ClientLevel f_M;
   private long f_N;
   private long f_O;
   private Vec3 f_P;
   private Vec3 f_Q = Vec3.ZERO;
   private Vec3 f_R;
   private Vec3 f_S;
   private boolean f_T;
   private int f_U;
   private int f_V;
   private long f_W;
   private long f_X;
   private long f_Y;
   private int f_Z;
   private long f_aa;
   private long f_ab;
   private boolean f_ac;
   private Vec3 f_ad;
   private long f_ae;
   private float f_af;
   private long f_ag;
   private String f_ah = "";
   private int f_ai;

   public RubberBand() {
      super(
         com.duelsenjoyer.client.module.Category.MOVEMENT,
         "rubber-band",
         "Makes server setbacks rarer and softer: resyncs cleanly after a pull-back, stops sprinting while the server lags and smooths the camera. No bypass, every teleport is accepted."
      );
      this.chatFeedback = false;
      f_m = this;
   }

   private static RubberBand d() {
      RubberBand var0 = f_m;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   @Override
   public void onActivate() {
      this.e();
   }

   @Override
   public void onDeactivate() {
      this.f_ad = null;
      this.f_U = 0;
      this.f_V = 0;
      RotationUtil.a(this);
   }

   private void e() {
      this.f_H = System.nanoTime();
      this.f_I = 20.0F;
      this.f_J = -1L;
      this.f_P = null;
      this.f_Q = Vec3.ZERO;
      this.f_U = 0;
      this.f_V = 0;
      this.f_W = 0L;
      this.f_X = 0L;
      this.f_Z = 0;
      this.f_ad = null;
      this.f_ac = false;
      this.f_N = this.f_L + 60L;
   }

   private long t() {
      return (System.nanoTime() - this.f_H) / 1000000L;
   }

   private boolean u() {
      return this.mc.isLocalServer() && this.mc.isPaused();
   }

   private boolean v() {
      return !this.u() && this.mc.level != null && this.t() > this.f_B.get().intValue();
   }

   private boolean w() {
      int var1 = this.f_C.get();
      return var1 > 0 && !this.u() && this.f_I < var1;
   }

   private boolean x() {
      return !this.u() && this.mc.level != null && this.t() > 2L * this.f_B.get().intValue();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      long var2 = System.nanoTime();
      this.f_H = var2;
      if (var1.f_a instanceof ClientboundSetTimePacket var4) {
         long var10 = var4.gameTime();
         if (this.f_J >= 0L && var10 > this.f_J) {
            double var7 = (var2 - this.f_K) / 1.0E9;
            if (var7 > 0.05) {
               float var9 = (float)Math.min(20.0, (var10 - this.f_J) / var7);
               this.f_I = this.f_I + (var9 - this.f_I) * 0.35F;
            }
         }

         this.f_J = var10;
         this.f_K = var2;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemPacket var2 && this.mc.player != null && this.mc.player.getItemInHand(var2.hand()).is(Items.ENDER_PEARL)) {
         this.f_O = System.currentTimeMillis();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler(priority = -1000)
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.f_L++;
      ClientLevel var2 = this.mc.level;
      LocalPlayer var3 = this.mc.player;
      if (var2 != this.f_M) {
         this.f_M = var2;
         this.e();
      } else if (var3 != null && var2 != null) {
         if (var3.isDeadOrDying() || var3.tickCount < 40) {
            this.f_N = Math.max(this.f_N, this.f_L + 40L);
         }

         long var4 = System.currentTimeMillis();
         boolean var6 = this.f_A.get() && (this.v() || this.w());
         if (var6) {
            this.f_ac = true;
         } else if (this.f_ac) {
            this.f_ac = false;
            this.f_ab = var4;
         }

         if (this.a(var4) && var3.isSprinting() && !var3.isFallFlying() && !var3.isPassenger()) {
            var3.setSprinting(false);
         }

         if (this.f_V > 0) {
            this.f_V--;
            if (this.f_x.get()) {
               RotationUtil.a(this, var3.getYRot(), var3.getXRot(), 90, RotationUtil.I_f.a(45.0F).b(true), 1);
            }

            if (this.f_V == 0) {
               RotationUtil.a(this);
            }
         }

         if (this.f_x.get() && var4 < this.f_X && com.duelsenjoyer.client.util.PacketQueueUtil.b() > 0) {
            com.duelsenjoyer.client.util.PacketQueueUtil.a();
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 == null) {
         this.f_P = null;
      } else {
         Vec3 var3 = new Vec3(var2.getX(), var2.getY(), var2.getZ());
         this.f_Q = this.f_P == null ? Vec3.ZERO : var3.subtract(this.f_P);
         this.f_P = var3;
         if (this.f_U > 0) {
            this.f_U--;
         }
      }
   }

   private boolean a(long var1) {
      return var1 >= this.f_W && var1 >= this.f_X ? this.f_A.get() && (this.f_ac || var1 - this.f_ab < 500L) : true;
   }

   public static void a() {
      RubberBand var0 = d();
      if (var0 != null) {
         LocalPlayer var1 = var0.mc.player;
         var0.f_T = var1 != null && !var1.isPassenger();
         if (var0.f_T) {
            float var2 = var0.mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            var0.f_R = new Vec3(var1.getX(), var1.getY(), var1.getZ());
            var0.f_S = var1.getPosition(var2);
         }
      }
   }

   public static void b() {
      RubberBand var0 = d();
      if (var0 != null && var0.f_T) {
         var0.f_T = false;
         LocalPlayer var1 = var0.mc.player;
         if (var1 != null) {
            Vec3 var2 = new Vec3(var1.getX(), var1.getY(), var1.getZ());
            Vec3 var3 = var2.subtract(var0.f_R);
            double var4 = var3.length();
            if (var0.f_y.get() && var4 <= 6.0 && var4 > 0.001) {
               float var6 = var0.mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
               Vec3 var7 = var0.f_S.subtract(var1.getPosition(var6));
               Vec3 var8 = c();
               var0.f_ad = var8 == null ? var7 : var8.add(var7);
               var0.f_ae = System.nanoTime();
            }

            if (var0.a(var1, var3, var4)) {
               var0.a(var1, var4);
            }
         }
      }
   }

   private boolean a(LocalPlayer var1, Vec3 var2, double var3) {
      if (!(var3 < 0.02) && !(var3 > 8.0) && this.f_L >= this.f_N) {
         if (System.currentTimeMillis() - this.f_O < 8000L) {
            return false;
         } else {
            Vec3 var5 = this.f_Q;
            Vec3 var6 = var1.getDeltaMovement();
            boolean var7 = var5.lengthSqr() > 4.0E-4 || var6.lengthSqr() > 4.0E-4 || var1.isFallFlying();
            if (!var7) {
               return false;
            } else {
               double var8 = var5.x;
               double var10 = var5.z;
               double var12 = Math.sqrt(var8 * var8 + var10 * var10);
               double var14 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
               if (var12 > 0.001 && var14 > 1.0) {
                  double var16 = (var8 * var2.x + var10 * var2.z) / (var12 * var14);
                  return var16 < 0.5;
               } else {
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private void a(LocalPlayer var1, double var2) {
      long var4 = System.currentTimeMillis();
      this.f_Z = var4 - this.f_Y < 3000L ? this.f_Z + 1 : 1;
      this.f_Y = var4;
      boolean var6 = var1.isFallFlying() || var1.isPassenger();
      if (this.f_u.get() && !var6) {
         var1.setSprinting(false);
         this.f_W = Math.max(this.f_W, var4 + 400L);
         this.f_U = Math.max(this.f_U, this.f_v.get());
         if (this.f_Z >= 3) {
            this.f_X = var4 + this.f_w.get().intValue() * 1000L;
         }
      }

      if (this.f_x.get()) {
         if (com.duelsenjoyer.client.util.PacketQueueUtil.b() > 0) {
            com.duelsenjoyer.client.util.PacketQueueUtil.a();
         }

         this.f_V = Math.max(this.f_V, 6);
         if (!this.f_u.get() && !var6) {
            this.f_U = Math.max(this.f_U, 2);
         }
      }

      if (this.f_E.get() && var4 - this.f_aa > 1200L) {
         this.f_aa = var4;
         String var7 = this.f_Z > 1 ? com.duelsenjoyer.client.Lang.a("Rubberband! (x%d)", this.f_Z) : com.duelsenjoyer.client.Lang.a("Rubberband!");
         String var8 = var4 < this.f_X
            ? com.duelsenjoyer.client.Lang.a("Several in a row: no sprint for a moment")
            : com.duelsenjoyer.client.Lang.a("Pulled back %.1f blocks", var2);
         NotificationToastRenderer.a(var7, var8, com.duelsenjoyer.client.theme.ThemeManager.k());
      }
   }

   public static void a(ClientInput var0) {
      RubberBand var1 = d();
      if (var1 != null) {
         LocalPlayer var2 = var1.mc.player;
         if (var2 != null && !var2.isPassenger()) {
            long var3 = System.currentTimeMillis();
            Input var5 = var0.keyPresses;
            boolean var6 = !var2.isFallFlying() && (var1.f_U > 0 || var1.f_A.get() && var1.f_D.get() && var1.x());
            if (var6) {
               var0.keyPresses = new Input(false, false, false, false, false, var5.shift(), false);
               ((InputAccessor)var0).duelsenjoyer$setMovementVector(Vec2.ZERO);
            } else if (var5.sprint() && var1.a(var3)) {
               var0.keyPresses = new Input(var5.forward(), var5.backward(), var5.left(), var5.right(), var5.jump(), var5.shift(), false);
            }
         }
      }
   }

   public static Vec3 c() {
      RubberBand var0 = d();
      if (var0 == null || var0.f_ad == null) {
         return null;
      }

      if (Freecam.b() == null && var0.f_y.get()) {
         float var1 = (float)(System.nanoTime() - var0.f_ae) / (var0.f_z.get().intValue() * 1000000.0F);
         if (var1 >= 1.0F) {
            var0.f_ad = null;
            return null;
         } else {
            float var2 = (1.0F - var1) * (1.0F - var1) * (1.0F - var1);
            return var0.f_ad.scale(var2);
         }
      } else {
         var0.f_ad = null;
         return null;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(RenderHudEvent var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_ag == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_ag) / 1.0E9F);
      this.f_ag = var2;
      if (this.f_F.get() && this.mc.level != null && !this.mc.gui.hud.isHidden()) {
         long var5 = System.currentTimeMillis();
         boolean var7 = var5 - this.f_Y < 2500L && this.f_Y > 0L;
         boolean var8 = this.v();
         boolean var9 = !var8 && this.w();
         boolean var10 = var7 || var8 || var9;
         this.f_af = Render2DUtil.a(this.f_af, var10 ? 1.0F : 0.0F, var10 ? 12.0F : 8.0F, var4);
         if (!(this.f_af < 0.01F)) {
            if (var10) {
               if (var8) {
                  this.f_ah = com.duelsenjoyer.client.Lang.a("Server lag · %.1fs", this.t() / 1000.0);
                  this.f_ai = com.duelsenjoyer.client.theme.ThemeManager.l();
               } else if (var7) {
                  String var11 = this.f_Z > 1 ? com.duelsenjoyer.client.Lang.a("Rubberband! (x%d)", this.f_Z) : com.duelsenjoyer.client.Lang.a("Rubberband!");
                  this.f_ah = var5 < this.f_X ? var11 + " · " + com.duelsenjoyer.client.Lang.a("cooldown") : var11;
                  this.f_ai = com.duelsenjoyer.client.theme.ThemeManager.k();
               } else {
                  this.f_ah = com.duelsenjoyer.client.Lang.a("Low TPS · %.1f", this.f_I);
                  this.f_ai = com.duelsenjoyer.client.theme.ThemeManager.l();
               }
            }

            this.a(var1.f_a, var2);
         }
      } else {
         this.f_af = 0.0F;
      }
   }

   private void a(GuiGraphicsExtractor var1, long var2) {
      float var4 = 1.0F - (1.0F - this.f_af) * (1.0F - this.f_af);
      float var5 = Math.min(1.0F, this.f_af * 1.4F);
      float var6 = Render2DUtil.a(this.f_ah);
      float var7 = 7.0F;
      float var8 = 9.0F;
      float var9 = var6 + var7 * 2.0F + var8;
      float var10 = 15.0F;
      float var11 = var1.guiWidth() / 2.0F;
      float var12 = this.f_G.get().intValue() - (var10 + this.f_G.get().intValue() + 4.0F) * (1.0F - var4);
      float var13 = var11 - var9 / 2.0F;
      float var14 = com.duelsenjoyer.client.theme.ThemeManager.b(var10 / 2.0F);
      int var15 = this.f_ai | 0xFF000000;
      Render2DUtil.b(var1, var13, var12, var13 + var9, var12 + var10, var14, var15, var5);
      float var16 = (float)(var2 / 1.0E9 * 1.4 % 1.0);
      float var17 = var13 + var7 + 2.5F;
      float var18 = var12 + var10 / 2.0F;
      Render2DUtil.b(var1, var17, var18, 6.0F, Render2DUtil.a(var15, (0.25F + 0.2F * (1.0F - var16)) * var5));
      Render2DUtil.a(var1, var17, var18, 2.3F, Render2DUtil.a(Render2DUtil.a(var15, -1, 0.15F), var5));
      Render2DUtil.b(var1, this.f_ah, var13 + var7 + var8, var12 + (var10 - 8.0F) / 2.0F + 0.5F, 1.0F, Render2DUtil.a(-723976, var5));
   }
}
