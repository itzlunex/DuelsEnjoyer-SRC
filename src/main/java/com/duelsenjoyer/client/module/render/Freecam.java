package com.duelsenjoyer.client.module.render;

import com.duelsenjoyer.client.mixin.BreakProgressAccessor;
import java.util.Locale;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class Freecam extends com.duelsenjoyer.client.module.Module {
   private static final double f_o = 0.15;
   private static final double f_p = 1.15;
   private static final long f_q = 1400L;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private boolean f_z;
   private long f_A = -1400L;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   public float f_m;
   public float f_n;
   private double f_G;
   private double f_H;
   private double f_I;
   private double f_J;
   private double f_K;
   private double f_L;
   private double f_M;
   private double f_N;
   private double f_O;
   private ClientLevel f_P;
   private long f_Q = -1400L;

   public Freecam() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "freecam", "Detach the camera and fly through the world like a ghost while your player stays put.");
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Flight");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Controls");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("View");
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("speed").description("Flying speed in blocks per second.").defaultValue(Double.valueOf(11.0)).range(0.5, 150.0).sliderRange(1.0, 60.0).decimalPlaces(1).build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("vertical-speed")
            .description("Up/down speed relative to the flying speed.")
            .defaultValue(Double.valueOf(0.8))
            .range(0.1, 3.0)
            .sliderRange(0.1, 2.0)
            .decimalPlaces(2)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("sprint-multiplier")
            .description("Speed multiplier while you hold the sprint key.")
            .defaultValue(Double.valueOf(2.0))
            .range(1.0, 8.0)
            .sliderRange(1.0, 5.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("creative-flight")
            .title("Creative flight")
            .description("Flies like creative mode: speeds up and glides out, jump and sneak go up and down, sprint doubles the speed. Flies through blocks.")
            .defaultValue(true)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("smoothness")
            .description("How softly the camera speeds up and glides to a stop. 0 = instant.")
            .defaultValue(Double.valueOf(0.7))
            .range(0.0, 0.95)
            .sliderRange(0.0, 0.95)
            .decimalPlaces(2)
            .visible(() -> !this.f_v.get())
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("look-steering").description("Forward flies exactly where you look, including up and down.").defaultValue(false).build()
      );
      this.f_C = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("scroll-speed").description("Scroll the mouse wheel to change the flying speed.").defaultValue(true).build());
      this.f_D = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("speed-hint").description("Briefly shows the new speed after scrolling.").defaultValue(true).visible(() -> this.f_C.get()).build()
      );
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Your player");
      this.f_w = var4.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("player-sneak-key")
            .title("Player sneak key")
            .description(
               "Press to make your real player sneak or stand up while the camera flies (the sneak key itself moves the camera down). Lets you sneak-place and stay safe on edges."
            )
            .defaultValue(com.duelsenjoyer.client.util.Keybind.a(226))
            .onPress(this::d)
            .build()
      );
      this.f_x = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("keep-sneaking")
            .title("Keep sneaking")
            .description("If you hold sneak while turning Freecam on, your player keeps sneaking.")
            .defaultValue(true)
            .build()
      );
      this.f_y = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("sneak-hint")
            .title("Sneak hint")
            .description("Shows a small note when your player starts or stops sneaking, and a badge while it sneaks.")
            .defaultValue(true)
            .build()
      );
      this.f_E = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("show-hand")
            .description("Keeps your hand and held item (e.g. the pickaxe) on screen while the camera flies.")
            .defaultValue(true)
            .build()
      );
      this.f_F = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("target-highlight")
            .description("Outlines the block your player is looking at / mining - visible through walls, fills up with the mining progress.")
            .defaultValue(true)
            .build()
      );
   }

   public static boolean a() {
      Freecam var0 = b();
      return var0 != null && !var0.f_E.get();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_F.get() && this.mc.level != null && this.mc.hitResult instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK) {
         BlockPos var13 = var2.getBlockPos();
         BlockState var4 = this.mc.level.getBlockState(var13);
         VoxelShape var5 = var4.getShape(this.mc.level, var13);
         AABB var6 = var5.isEmpty() ? new AABB(var13) : var5.bounds().move(var13);
         int var7 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         com.duelsenjoyer.client.util.Render3DUtil.a(var6.inflate(0.002), 0, com.duelsenjoyer.client.util.Render2DUtil.a(var7, 0.9F), 2.0F, true);
         float var8 = this.mc.gameMode != null && this.mc.gameMode.isDestroying()
            ? ((BreakProgressAccessor)this.mc.gameMode).duelsenjoyer$getBreakProgress()
            : 0.0F;
         if (var8 > 0.0F) {
            Vec3 var9 = var6.getCenter();
            double var10 = Math.min(1.0, var8);
            AABB var12 = new AABB(
               var9.x - var6.getXsize() / 2.0 * var10,
               var9.y - var6.getYsize() / 2.0 * var10,
               var9.z - var6.getZsize() / 2.0 * var10,
               var9.x + var6.getXsize() / 2.0 * var10,
               var9.y + var6.getYsize() / 2.0 * var10,
               var9.z + var6.getZsize() / 2.0 * var10
            );
            com.duelsenjoyer.client.util.Render3DUtil.a(var12, com.duelsenjoyer.client.util.Render2DUtil.a(var7, 0.28F), 0, 1.0F, true);
         }
      }
   }

   public static Freecam b() {
      Freecam var0 = com.duelsenjoyer.client.module.ModuleManager.a().a(Freecam.class);
      return var0 != null && var0.isActive() && var0.mc.player != null ? var0 : null;
   }

   @Override
   public void onActivate() {
      if (this.mc.player != null) {
         this.a(this.mc.gameRenderer.mainCamera().position());
         if (this.mc.player.tickCount < 20) {
            this.f_P = null;
         }

         this.f_Q = -1400L;
         this.f_z = this.f_x.get() && this.mc.options.keyShift.isDown();
         this.f_A = -1400L;
      }
   }

   private void a(Vec3 var1) {
      this.f_P = this.mc.level;
      this.f_G = this.f_J = var1.x;
      this.f_H = this.f_K = var1.y;
      this.f_I = this.f_L = var1.z;
      this.f_M = this.f_N = this.f_O = 0.0;
      this.f_m = this.mc.player.getYRot();
      this.f_n = this.mc.player.getXRot();
   }

   @Override
   public void onDeactivate() {
      this.f_P = null;
      this.f_z = false;
   }

   private void d() {
      if (this.isActive() && this.mc.player != null && this.mc.gui.screen() == null) {
         this.f_z = !this.f_z;
         this.f_A = System.currentTimeMillis();
      }
   }

   public static Input c() {
      Freecam var0 = b();
      if (var0 == null) {
         return null;
      } else {
         return var0.f_z ? new Input(false, false, false, false, false, true, false) : Input.EMPTY;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      if (this.mc.player != null) {
         if (this.f_P != this.mc.level) {
            this.a(this.mc.player.getEyePosition());
            this.f_z = false;
         }

         this.f_J = this.f_G;
         this.f_K = this.f_H;
         this.f_L = this.f_I;
         double var2 = 0.0;
         double var4 = 0.0;
         double var6 = 0.0;
         if (this.mc.gui.screen() == null) {
            Options var8 = this.mc.options;
            double var9 = (var8.keyUp.isDown() ? 1 : 0) - (var8.keyDown.isDown() ? 1 : 0);
            double var11 = (var8.keyLeft.isDown() ? 1 : 0) - (var8.keyRight.isDown() ? 1 : 0);
            double var13 = (var8.keyJump.isDown() ? 1 : 0) - (var8.keyShift.isDown() ? 1 : 0);
            double var15 = this.f_r.get() / 20.0 * (var8.keySprint.isDown() ? this.f_t.get() : 1.0);
            double var17 = Math.toRadians(this.f_m);
            double var19 = Math.sin(var17);
            double var21 = Math.cos(var17);
            double var23 = Math.sqrt(var9 * var9 + var11 * var11);
            if (var23 > 0.0) {
               var9 /= var23;
               var11 /= var23;
               if (this.f_B.get()) {
                  double var25 = Math.toRadians(this.f_n);
                  double var27 = Math.cos(var25);
                  var2 = (-var19 * var27 * var9 + var21 * var11) * var15;
                  var6 = (var21 * var27 * var9 + var19 * var11) * var15;
                  var4 = -Math.sin(var25) * var9 * var15;
               } else {
                  var2 = (-var19 * var9 + var21 * var11) * var15;
                  var6 = (var21 * var9 + var19 * var11) * var15;
               }
            }

            var4 += var13 * var15 * this.f_s.get();
         }

         if (this.f_v.get()) {
            this.f_M = (this.f_M + var2 * 0.0989010989010989) * 0.91;
            this.f_O = (this.f_O + var6 * 0.0989010989010989) * 0.91;
            this.f_N = (this.f_N + var4 * 0.6666666666666667) * 0.6;
            if (Math.abs(this.f_M) < 1.0E-4) {
               this.f_M = 0.0;
            }

            if (Math.abs(this.f_N) < 1.0E-4) {
               this.f_N = 0.0;
            }

            if (Math.abs(this.f_O) < 1.0E-4) {
               this.f_O = 0.0;
            }

            this.f_G = this.f_G + this.f_M;
            this.f_H = this.f_H + this.f_N;
            this.f_I = this.f_I + this.f_O;
         } else {
            double var29 = 1.0 - this.f_u.get();
            this.f_M = this.f_M + (var2 - this.f_M) * var29;
            this.f_N = this.f_N + (var4 - this.f_N) * var29;
            this.f_O = this.f_O + (var6 - this.f_O) * var29;
            if (Math.abs(this.f_M) < 1.0E-4) {
               this.f_M = 0.0;
            }

            if (Math.abs(this.f_N) < 1.0E-4) {
               this.f_N = 0.0;
            }

            if (Math.abs(this.f_O) < 1.0E-4) {
               this.f_O = 0.0;
            }

            this.f_G = this.f_G + this.f_M;
            this.f_H = this.f_H + this.f_N;
            this.f_I = this.f_I + this.f_O;
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseScrollEvent var1) {
      if (this.f_C.get() && var1.f_a != 0.0) {
         com.duelsenjoyer.client.setting.DoubleSetting var2 = (com.duelsenjoyer.client.setting.DoubleSetting)this.f_r;
         double var3 = var2.get() * Math.pow(1.15, Math.signum(var1.f_a));
         var3 = Mth.clamp(Math.round(var3 * 10.0) / 10.0, var2.f_a, var2.f_b);
         var2.set(var3);
         this.f_Q = System.currentTimeMillis();
         var1.cancel();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_y.get()) {
         GuiGraphicsExtractor var2 = var1.f_a;
         long var3 = System.currentTimeMillis() - this.f_A;
         float var5 = var2.guiWidth() / 2.0F;
         if (var3 >= 0L && var3 < 1400L) {
            float var6 = (float)var3 / 1400.0F;
            float var7 = Math.min(1.0F, (float)var3 / 120.0F);
            float var8 = var6 < 0.7F ? var7 : 1.0F - (var6 - 0.7F) / 0.3F;
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var2,
               com.duelsenjoyer.client.Lang.a(this.f_z ? "Player sneaks" : "Player stands"),
               var5,
               var2.guiHeight() * 0.66F + (1.0F - var7) * 6.0F,
               1.0F,
               -1,
               com.duelsenjoyer.client.theme.ThemeManager.k(),
               var8
            );
         } else if (this.f_z) {
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var2, com.duelsenjoyer.client.Lang.a("Sneaking"), var5, var2.guiHeight() - 62.0F, 0.85F, -1, com.duelsenjoyer.client.theme.ThemeManager.l(), 0.75F
            );
         }
      }

      if (this.f_D.get() && this.f_C.get()) {
         long var12 = System.currentTimeMillis() - this.f_Q;
         if (var12 >= 0L && var12 < 1400L) {
            float var4 = (float)var12 / 1400.0F;
            float var13 = Math.min(1.0F, (float)var12 / 120.0F);
            float var14 = var4 < 0.7F ? var13 : 1.0F - (var4 - 0.7F) / 0.3F;
            float var15 = (1.0F - var13) * 6.0F;
            GuiGraphicsExtractor var16 = var1.f_a;
            float var9 = var16.guiWidth() / 2.0F;
            float var10 = var16.guiHeight() * 0.72F + var15;
            String var11 = String.format(Locale.ROOT, "Speed  %.1f b/s", this.f_r.get());
            com.duelsenjoyer.client.util.Render2DUtil.a(var16, var11, var9, var10, 1.0F, -1, com.duelsenjoyer.client.theme.ThemeManager.k(), var14);
         }
      }
   }

   public void a(double var1, double var3) {
      this.f_m += (float)(var1 * 0.15);
      this.f_n = Mth.clamp(this.f_n + (float)(var3 * 0.15), -90.0F, 90.0F);
   }

   public Vec3 a(float var1) {
      return new Vec3(Mth.lerp(var1, this.f_J, this.f_G), Mth.lerp(var1, this.f_K, this.f_H), Mth.lerp(var1, this.f_L, this.f_I));
   }
}
