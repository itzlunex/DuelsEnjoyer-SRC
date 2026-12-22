package com.duelsenjoyer.client.module.render;

import com.duelsenjoyer.client.mixin.LivingEntityAccessor;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class EffectEsp extends com.duelsenjoyer.client.module.Module {
   private static EffectEsp f_m;
   private static final int f_n = 12;
   private static final int f_o = 1;
   private static final int f_p = 2;
   private static final int f_q = 4;
   private static final int f_r = 8;
   private static final int f_s = 16;
   private static final int f_t = 32;
   private static final int f_u = 64;
   private static final int f_v = 128;
   private static final int f_w = 8;
   private static final String[] f_x = new String[]{"Turtle", "Strength", "Resistance", "Slow Fall", "Speed", "Fire Res", "Weakness", "Invis"};
   private static Map<Integer, MobEffect> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean>[] f_z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor>[] f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final com.duelsenjoyer.client.setting.Setting<EffectEsp.I_a> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_K;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_L;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_P;
   private final com.duelsenjoyer.client.setting.Setting<EffectEsp.I_b> f_Q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_R;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_S;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_T;
   private final Int2ObjectOpenHashMap<EffectEsp.I_c> f_U = new Int2ObjectOpenHashMap();
   private final int[] f_V = new int[8];
   private ClientLevel f_W;
   private long f_X;

   public EffectEsp() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "effect-esp",
         "Players with chosen effects (Strength, Turtle Master, ...) glow through walls in the effect's colour, even behind you."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Off-screen");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Effects");
      this.f_B = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("outline").description("Glowing silhouette through walls in the effect's colour.").defaultValue(true).build());
      this.f_C = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hitbox-glow").description("Soft glowing hitbox through walls around affected players.").defaultValue(false).build());
      this.f_D = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("labels").description("Small chips above the head that name the effects.").defaultValue(true).build());
      this.f_E = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tint").description("Also tints the player model in the effect's colour.").defaultValue(false).build());
      this.f_F = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder().name("range").description("Players farther away are ignored.").defaultValue(Integer.valueOf(96)).range(8, 256).sliderRange(16, 192).build()
      );
      this.f_G = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("mobs").description("Also mark mobs.").defaultValue(false).build());
      this.f_H = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("self").description("Also mark yourself (third person).").defaultValue(false).build());
      this.f_I = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("reveal-invisible")
            .description("Invisible players are drawn as a faint ghost so you still see where they are.")
            .defaultValue(true)
            .build()
      );
      this.f_J = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("Per Effect = each effect has its own colour (below). Theme = your GUI accent colour for every effect."))
               .defaultValue(EffectEsp.I_a.PerEffect))
            .build()
      );
      this.f_K = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("cycle-time")
            .description("Seconds per colour when a player has several effects.")
            .defaultValue(Double.valueOf(1.2))
            .range(0.3, 5.0)
            .sliderRange(0.4, 3.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_L = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("glow-strength")
            .description("Strength of the hitbox glow in percent.")
            .defaultValue(Integer.valueOf(60))
            .range(10, 100)
            .sliderRange(10, 100)
            .visible(() -> this.f_C.get())
            .build()
      );
      this.f_M = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("label-scale")
            .description("Size of the effect chips.")
            .defaultValue(Double.valueOf(0.8))
            .range(0.5, 1.6)
            .sliderRange(0.5, 1.4)
            .decimalPlaces(1)
            .visible(() -> this.f_D.get())
            .build()
      );
      this.f_N = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("intensity")
            .description("How strong the model tint is (0 = normal skin, 100 = fully coloured).")
            .defaultValue(Integer.valueOf(55))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_E.get())
            .build()
      );
      this.f_O = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pulse").description("The glow softly breathes.").defaultValue(true).build());
      this.f_P = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("offscreen")
            .description("Small chips at the edge of the screen point at affected players you can't see (behind you or off to the side).")
            .defaultValue(true)
            .build()
      );
      this.f_Q = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("offscreen-style"))
                     .description("Edge = chips sit at the screen edge. Ring = chips circle around the crosshair."))
                  .defaultValue(EffectEsp.I_b.Edge))
               .visible(() -> this.f_P.get()))
            .build()
      );
      this.f_R = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("offscreen-radius")
            .description("Distance of the chips from the crosshair (Ring).")
            .defaultValue(Double.valueOf(70.0))
            .range(20.0, 240.0)
            .sliderRange(30.0, 160.0)
            .decimalPlaces(0)
            .visible(() -> this.f_P.get() && this.f_Q.get() == EffectEsp.I_b.Ring)
            .build()
      );
      this.f_S = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("offscreen-range")
            .description("Only players closer than this get an off-screen chip.")
            .defaultValue(Integer.valueOf(64))
            .range(8, 256)
            .sliderRange(8, 192)
            .visible(() -> this.f_P.get())
            .build()
      );
      this.f_T = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("offscreen-distance").description("Show the distance in the off-screen chip.").defaultValue(true).visible(() -> this.f_P.get()).build()
      );
      this.f_z = new com.duelsenjoyer.client.setting.Setting[8];
      this.f_A = new com.duelsenjoyer.client.setting.Setting[8];
      this.a(var4, 0, "turtle-master", "Slowness + Resistance (Turtle Master potion).", true, 40, 110, 255);
      this.a(var4, 1, "strength", "Strength.", true, 255, 176, 32);
      this.a(var4, 2, "resistance", "Resistance without Slowness (e.g. golden apples).", false, 160, 170, 255);
      this.a(var4, 3, "slow-falling", "Slow Falling.", true, 235, 240, 255);
      this.a(var4, 4, "speed", "Speed.", false, 80, 220, 255);
      this.a(var4, 5, "fire-resistance", "Fire Resistance.", false, 255, 120, 40);
      this.a(var4, 6, "weakness", "Weakness: they deal less damage.", true, 120, 120, 130);
      this.a(var4, 7, "invisibility", "Invisibility (colours the ghost when reveal invisible is on).", true, 190, 120, 255);
      this.chatFeedback = false;
   }

   private void a(com.duelsenjoyer.client.setting.SettingGroup var1, int var2, String var3, String var4, boolean var5, int var6, int var7, int var8) {
      this.f_z[var2] = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name(var3).description("Mark players with " + var4).defaultValue(var5).build());
      com.duelsenjoyer.client.setting.Setting var9 = this.f_z[var2];
      this.f_A[var2] = var1.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name(var3 + "-color")
            .description("Colour for this effect.")
            .defaultValue(var6, var7, var8, 255)
            .visible(() -> (Boolean)var9.get() && this.f_J.get() == EffectEsp.I_a.PerEffect)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.f_U.clear();
      this.f_W = null;
      this.f_X = 0L;
   }

   @Override
   public void onDeactivate() {
      this.f_U.clear();
   }

   public static int a(Entity var0) {
      EffectEsp var1 = f_m;
      if (var1 != null && var1.isActive() && var1.f_B.get() && var0 instanceof LivingEntity var2) {
         EffectEsp.I_c var3 = (EffectEsp.I_c)var1.f_U.get(var0.getId());
         if (var3 != null && var3.f_a == var2) {
            int var4 = var1.a(var3, System.nanoTime());
            return var4 == 0 ? -1 : var4 & 16777215;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int a(LivingEntity var0) {
      EffectEsp var1 = f_m;
      if (var1 != null && var1.isActive() && var1.f_E.get() && var0 != null) {
         EffectEsp.I_c var2 = (EffectEsp.I_c)var1.f_U.get(var0.getId());
         if (var2 != null && var2.f_a == var0) {
            long var3 = System.nanoTime();
            int var5 = var1.a(var2, var3);
            if (var5 == 0) {
               return 0;
            }

            float var6 = var1.f_N.get().intValue() / 100.0F;
            float var7 = (float)(var3 - var2.f_c) / 1.0E9F;
            float var8 = Math.min(1.0F, var7 / 0.4F);
            float var9 = var7 < 0.6F ? (1.0F - var7 / 0.6F) * 0.35F : 0.0F;
            if (var1.f_O.get()) {
               var6 *= 0.8F + 0.2F * (float)Math.sin(var3 / 1.0E9 * 3.2 + var0.getId() * 0.7);
            }

            var6 = Math.min(1.0F, var6 * var8 + var9);
            return com.duelsenjoyer.client.util.Render2DUtil.a(-1, var5, var6) | 0xFF000000;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public static boolean b(LivingEntity var0) {
      EffectEsp var1 = f_m;
      return var1 != null
         && var1.isActive()
         && var1.f_I.get()
         && var0 != null
         && var0.isInvisible()
         && var0 != Minecraft.getInstance().player
         && (var0 instanceof Player || var1.f_G.get() && var0 instanceof Mob);
   }

   private int a(EffectEsp.I_c var1, long var2) {
      return this.a(var1.f_b, var2);
   }

   private int a(int var1, long var2) {
      int var4 = 0;
      boolean var5 = this.f_J.get() == EffectEsp.I_a.Theme;

      for (int var6 = 0; var6 < 8; var6++) {
         if ((var1 & 1 << var6) != 0 && this.f_z[var6].get()) {
            this.f_V[var4++] = var5
               ? (var4 % 2 == 1 ? com.duelsenjoyer.client.theme.ThemeManager.k() : com.duelsenjoyer.client.theme.ThemeManager.l()) | 0xFF000000
               : this.f_A[var6].get().b() | 0xFF000000;
         }
      }

      if (var4 == 0) {
         return 0;
      }

      if (var4 == 1) {
         return this.f_V[0];
      }

      double var10 = var2 / 1.0E9 / this.f_K.get();
      int var8 = (int)Math.floor(var10) % var4;
      float var9 = (float)(var10 - Math.floor(var10));
      var9 = var9 < 0.7F ? 0.0F : com.duelsenjoyer.client.util.Render2DUtil.a((var9 - 0.7F) / 0.3F);
      return com.duelsenjoyer.client.util.Render2DUtil.a(this.f_V[var8], this.f_V[(var8 + 1) % var4], var9);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      if (this.mc.level != null && this.mc.player != null) {
         if (this.mc.level != this.f_W) {
            this.f_U.clear();
            this.f_W = this.mc.level;
         }

         long var2 = System.nanoTime();
         double var4 = (double)this.f_F.get().intValue() * this.f_F.get().intValue();

         for (Entity var7 : this.mc.level.entitiesForRendering()) {
            if (var7 instanceof LivingEntity var8 && this.c(var8)) {
               int var9 = var8 != this.mc.player && !(var8.distanceToSqr(this.mc.player) <= var4) ? 0 : this.a(d(var8));
               EffectEsp.I_c var10 = (EffectEsp.I_c)this.f_U.get(var8.getId());
               if (var9 == 0) {
                  if (var10 != null) {
                     if (this.f_P.get() && var10.f_a == var8 && var10.f_f > 0.01F) {
                        var10.f_b = 0;
                        var10.f_d = null;
                     } else {
                        this.f_U.remove(var8.getId());
                     }
                  }
               } else {
                  if (var10 == null || var10.f_a != var8) {
                     var10 = new EffectEsp.I_c();
                     var10.f_a = var8;
                     var10.f_c = var2;
                     this.f_U.put(var8.getId(), var10);
                  } else if ((var9 & ~var10.f_b) != 0) {
                     var10.f_c = var2;
                  }

                  if (var9 != var10.f_b) {
                     var10.f_b = var9;
                     var10.f_d = null;
                  }

                  var10.f_e = var9;
               }
            }
         }

         ObjectIterator var11 = this.f_U.values().iterator();

         while (var11.hasNext()) {
            EffectEsp.I_c var12 = (EffectEsp.I_c)var11.next();
            if (var12.f_a.isRemoved() || this.mc.level.getEntity(var12.f_a.getId()) != var12.f_a || !this.c(var12.f_a)) {
               var11.remove();
            }
         }
      }
   }

   private int a(int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 8; var3++) {
         if ((var1 & 1 << var3) != 0 && this.f_z[var3].get()) {
            var2 |= 1 << var3;
         }
      }

      return var2;
   }

   private boolean c(LivingEntity var1) {
      return var1 == this.mc.player ? this.f_H.get() : var1 instanceof Player || this.f_G.get() && var1 instanceof Mob;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_C.get() && !this.f_U.isEmpty() && this.mc.player != null) {
         long var2 = System.nanoTime();
         float var4 = this.f_L.get().intValue() / 100.0F;
         ObjectIterator var5 = this.f_U.values().iterator();

         while (var5.hasNext()) {
            EffectEsp.I_c var6 = (EffectEsp.I_c)var5.next();
            LivingEntity var7 = var6.f_a;
            if (var7 != this.mc.player || !this.mc.options.getCameraType().isFirstPerson()) {
               AABB var8 = com.duelsenjoyer.client.util.Render3DUtil.a(var7, var1.f_c);
               if (var1.f_a.isVisible(var8.inflate(0.6))) {
                  int var9 = this.a(var6, var2);
                  if (var9 != 0) {
                     float var10 = Math.min(1.0F, (float)(var2 - var6.f_c) / 4.0E8F);
                     float var11 = this.f_O.get() ? 0.75F + 0.25F * (float)Math.sin(var2 / 1.0E9 * 3.0 + var7.getId()) : 1.0F;
                     float var12 = var4 * var10 * var11;
                     com.duelsenjoyer.client.util.Render3DUtil.a(var8.inflate(0.22), com.duelsenjoyer.client.util.Render2DUtil.a(var9, 0.05F * var12), 0, 1.0F, true);
                     com.duelsenjoyer.client.util.Render3DUtil.a(var8.inflate(0.13), com.duelsenjoyer.client.util.Render2DUtil.a(var9, 0.08F * var12), 0, 1.0F, true);
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var8.inflate(0.05),
                        com.duelsenjoyer.client.util.Render2DUtil.a(var9, 0.1F * var12),
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var9, -1, 0.25F), 0.85F * var12),
                        1.6F,
                        true
                     );
                  }
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null && !this.mc.gui.hud.isHidden()) {
         long var2 = System.nanoTime();
         float var4 = this.f_X == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_X) / 1.0E9F);
         this.f_X = var2;
         if (!this.f_U.isEmpty()) {
            if (this.f_D.get()) {
               this.a(var1, var2);
            }

            if (this.f_P.get()) {
               this.a(var1, var2, var4);
            }
         }
      } else {
         this.f_X = 0L;
      }
   }

   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1, long var2, float var4) {
      GuiGraphicsExtractor var5 = var1.f_a;
      float var6 = var5.guiWidth();
      float var7 = var5.guiHeight();
      float var8 = var6 / 2.0F;
      float var9 = var7 / 2.0F;
      boolean var10 = this.f_Q.get() == EffectEsp.I_b.Ring;
      boolean var11 = this.f_T.get();
      double var12 = (double)this.f_S.get().intValue() * this.f_S.get().intValue();
      float var14 = (float)(var2 % 100000000000L) / 1.0E9F;
      boolean var15 = this.f_J.get() == EffectEsp.I_a.Theme;
      int var16 = 0;
      ObjectIterator var17 = this.f_U.values().iterator();

      while (var17.hasNext()) {
         EffectEsp.I_c var18 = (EffectEsp.I_c)var17.next();
         LivingEntity var19 = var18.f_a;
         if (var19 != this.mc.player) {
            double var20 = var19.distanceToSqr(this.mc.player);
            boolean var22 = false;
            if (var18.f_b != 0 && var20 <= var12 && var19.isAlive()) {
               Vec3 var23 = var19.getPosition(var1.f_b).add(0.0, var19.getBbHeight() * 0.6, 0.0);
               double[] var24 = com.duelsenjoyer.client.util.Render2DUtil.a(var23);
               var22 = var24 == null || var24[0] < 0.0 || var24[0] > var6 || var24[1] < 0.0 || var24[1] > var7;
               if (var22 || var18.f_f > 0.0F) {
                  float var25 = (float)com.duelsenjoyer.client.util.Render2DUtil.b(var23);
                  if (var18.f_f <= 0.0F) {
                     var18.f_g = var25;
                  } else {
                     float var26 = (float)Math.atan2(Math.sin(var25 - var18.f_g), Math.cos(var25 - var18.f_g));
                     var18.f_g = var18.f_g + var26 * (1.0F - (float)Math.exp(-16.0F * var4));
                  }
               }
            }

            var18.f_f = com.duelsenjoyer.client.util.Render2DUtil.a(var18.f_f, var22 ? 1.0F : 0.0F, var22 ? 7.0F : 10.0F, var4);
            if (var18.f_f < 0.01F) {
               var18.f_f = 0.0F;
            } else {
               float var27 = (float)Math.sqrt(var20);
               var18.f_h = var18.f_h < 0.0F ? var27 : com.duelsenjoyer.client.util.Render2DUtil.a(var18.f_h, var27, 6.0F, var4);
               if (var11 && var18.f_i != Math.round(var18.f_h)) {
                  var18.f_i = Math.round(var18.f_h);
                  var18.f_j = var18.f_i + "m";
               }

               if (var16 < 12) {
                  var16++;
                  this.a(var5, var18, var8, var9, var10, var11, var15, var2, var14);
               }
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, EffectEsp.I_c var2, float var3, float var4, boolean var5, boolean var6, boolean var7, long var8, float var10) {
      int var11 = var2.f_e;
      int var12 = Integer.bitCount(var11);
      if (var12 != 0) {
         float var13 = var2.f_f;
         float var14 = 0.55F + 0.45F * com.duelsenjoyer.client.util.Render2DUtil.c(Math.min(1.0F, var13 * 1.15F));
         float var15 = 2.3F * var14;
         float var16 = 6.4F * var14;
         float var17 = 4.2F * var14;
         float var18 = 0.6F * var14;
         float var19 = var6 && var2.f_j != null ? com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_j) * var18 : 0.0F;
         float var20 = (var12 - 1) * var16 + var15 * 2.0F + (var19 > 0.0F ? 3.5F * var14 + var19 : 0.0F);
         float var21 = var20 / 2.0F + var17;
         float var22 = 5.6F * var14;
         float var23 = 5.0F * var14;
         float var24 = 3.4F * var14;
         float var25 = (float)Math.cos(var2.f_g);
         float var26 = (float)Math.sin(var2.f_g);
         float var27;
         if (var5) {
            var27 = this.f_R.get().floatValue();
         } else {
            float var28 = var3 - var21 - var23 - 8.0F;
            float var29 = var4 - var22 - var23 - 8.0F;
            var27 = Math.min(var28 / Math.max(1.0E-4F, Math.abs(var25)), var29 / Math.max(1.0E-4F, Math.abs(var26)));
         }

         var27 -= (1.0F - var13) * 14.0F;
         float var44 = var3 + var25 * var27;
         float var45 = var4 + var26 * var27;
         int var30 = this.a(var11, var8);
         if (var30 == 0) {
            var30 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         }

         boolean var31 = var2.f_h >= 0.0F && var2.f_h < 8.0F;
         float var32 = var31 && this.f_O.get() ? 0.5F + 0.5F * (float)Math.sin(var10 * 8.0F) : 0.0F;
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1,
            var44,
            var45,
            var21 + 7.0F + var32 * 3.0F,
            com.duelsenjoyer.client.util.Render2DUtil.a(var30, (0.28F + 0.18F * var32) * var13 * com.duelsenjoyer.client.theme.ThemeManager.e())
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var44 - var21, var45 - var22, var44 + var21, var45 + var22, 3.0F, 0.35F * var13);
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1,
            var44 - var21,
            var45 - var22,
            var44 + var21,
            var45 + var22,
            var22,
            com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.84F * var13)
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1,
            var44 - var21,
            var45 - var22,
            var44 + var21,
            var45 + var22,
            var22,
            1.0F,
            com.duelsenjoyer.client.util.Render2DUtil.a(var30, (0.55F + 0.3F * var32) * var13)
         );
         float var33 = var44 - var20 / 2.0F + var15;
         int var34 = 0;

         for (int var35 = 0; var35 < 8; var35++) {
            if ((var11 & 1 << var35) != 0) {
               int var36 = var7
                  ? (var34 % 2 == 0 ? com.duelsenjoyer.client.theme.ThemeManager.k() : com.duelsenjoyer.client.theme.ThemeManager.l()) | 0xFF000000
                  : this.f_A[var35].get().b() | 0xFF000000;
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, var33, var45, var15, com.duelsenjoyer.client.util.Render2DUtil.a(var36, var13));
               com.duelsenjoyer.client.util.Render2DUtil.a(
                  var1, var33 - var15 * 0.3F, var45 - var15 * 0.3F, var15 * 0.38F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.4F * var13)
               );
               var33 += var16;
               var34++;
            }
         }

         if (var19 > 0.0F) {
            float var46 = var44 + var20 / 2.0F - var19;
            com.duelsenjoyer.client.util.Render2DUtil.b(
               var1,
               var2.f_j,
               var46,
               var45 - 3.6F * var18 * 1.3F + 0.4F,
               var18,
               com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(-723976, var30, 0.2F), 0.92F * var13)
            );
         }

         float var47 = Math.abs(var25) * var21 + Math.abs(var26) * var22 + 1.6F * var14;
         float var48 = var44 + var25 * var47;
         float var37 = var45 + var26 * var47;
         float var38 = var48 + var25 * var23;
         float var39 = var37 + var26 * var23;
         float var40 = -var26 * var24;
         float var41 = var25 * var24;
         float var42 = 0.8F;
         com.duelsenjoyer.client.util.Render2DUtil.c(
            var1,
            var38 + var25 * var42,
            var39 + var26 * var42,
            var48 + var40 * 1.25F - var25 * var42,
            var37 + var41 * 1.25F - var26 * var42,
            var48 - var40 * 1.25F - var25 * var42,
            var37 - var41 * 1.25F - var26 * var42,
            com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.35F * var13)
         );
         com.duelsenjoyer.client.util.Render2DUtil.c(
            var1,
            var38,
            var39,
            var48 + var40,
            var37 + var41,
            var48,
            var37,
            com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var30, -1, 0.25F), var13)
         );
         com.duelsenjoyer.client.util.Render2DUtil.c(
            var1,
            var38,
            var39,
            var48,
            var37,
            var48 - var40,
            var37 - var41,
            com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var30, -16777216, 0.18F), var13)
         );
      }
   }

   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1, long var2) {
      float var4 = this.f_M.get().floatValue();
      boolean var5 = this.f_J.get() == EffectEsp.I_a.Theme;
      ObjectIterator var6 = this.f_U.values().iterator();

      while (var6.hasNext()) {
         EffectEsp.I_c var7 = (EffectEsp.I_c)var6.next();
         LivingEntity var8 = var7.f_a;
         if (var8 != this.mc.player) {
            Vec3 var9 = com.duelsenjoyer.client.util.Render3DUtil.b(var8, var1.f_b);
            double[] var10 = com.duelsenjoyer.client.util.Render2DUtil.a(new Vec3(var9.x, var9.y + var8.getBbHeight() + 0.95, var9.z));
            if (var10 != null) {
               float var11 = com.duelsenjoyer.client.util.Render2DUtil.b(Math.min(1.0F, (float)(var2 - var7.f_c) / 3.5E8F));
               float var12 = 1.0F - 0.5F * Math.min(1.0F, (float)(var10[2] / this.f_F.get().intValue()));
               float var13 = var4 * Math.max(0.6F, 1.0F - (float)var10[2] / 120.0F);
               float var14 = 0.0F;
               int var15 = 0;

               for (int var16 = 0; var16 < 8; var16++) {
                  if ((var7.f_b & 1 << var16) != 0) {
                     var14 += com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.Lang.a(f_x[var16]), var13) + 2.0F * var13;
                     var15++;
                  }
               }

               if (var15 != 0) {
                  float var23 = (float)var10[0] - var14 / 2.0F;
                  float var17 = (float)var10[1] + (1.0F - var11) * 6.0F;
                  int var18 = 0;

                  for (int var19 = 0; var19 < 8; var19++) {
                     if ((var7.f_b & 1 << var19) != 0) {
                        String var20 = com.duelsenjoyer.client.Lang.a(f_x[var19]);
                        float var21 = com.duelsenjoyer.client.util.Render2DUtil.a(var20, var13);
                        int var22 = var5
                           ? (var18 % 2 == 0 ? com.duelsenjoyer.client.theme.ThemeManager.k() : com.duelsenjoyer.client.theme.ThemeManager.l()) | 0xFF000000
                           : this.f_A[var19].get().b() | 0xFF000000;
                        com.duelsenjoyer.client.util.Render2DUtil.a(var1.f_a, var20, var23 + var21 / 2.0F, var17, var13, -723976, var22, var11 * var12);
                        var23 += var21 + 2.0F * var13;
                        var18++;
                     }
                  }
               }
            }
         }
      }
   }

   private static int d(LivingEntity var0) {
      List<ParticleOptions> var1 = (List<ParticleOptions>)var0.getEntityData().get(LivingEntityAccessor.ismet$getPotionSwirls());
      if (var1 != null && !var1.isEmpty()) {
         if (f_y == null) {
            HashMap var2 = new HashMap();

            for (MobEffect var4 : BuiltInRegistries.MOB_EFFECT) {
               var2.putIfAbsent(var4.getColor() & 16777215, var4);
            }

            f_y = var2;
         }

         boolean var10 = false;
         boolean var11 = false;
         short var12 = 0;

         for (ParticleOptions var6 : var1) {
            if (var6 instanceof ColorParticleOption var7) {
               int var8 = Math.round(var7.getRed() * 255.0F) << 16 | Math.round(var7.getGreen() * 255.0F) << 8 | Math.round(var7.getBlue() * 255.0F);
               MobEffect var9 = f_y.get(var8);
               if (var9 != null) {
                  if (var9 == MobEffects.SLOWNESS.value()) {
                     var10 = true;
                  } else if (var9 == MobEffects.RESISTANCE.value()) {
                     var11 = true;
                  } else if (var9 == MobEffects.STRENGTH.value()) {
                     var12 |= 2;
                  } else if (var9 == MobEffects.SLOW_FALLING.value()) {
                     var12 |= 8;
                  } else if (var9 == MobEffects.SPEED.value()) {
                     var12 |= 16;
                  } else if (var9 == MobEffects.FIRE_RESISTANCE.value()) {
                     var12 |= 32;
                  } else if (var9 == MobEffects.WEAKNESS.value()) {
                     var12 |= 64;
                  } else if (var9 == MobEffects.INVISIBILITY.value()) {
                     var12 |= 128;
                  }
               }
            }
         }

         if (var10 && var11) {
            var12 |= 1;
         } else if (var11) {
            var12 |= 4;
         }

         return var12;
      } else {
         return 0;
      }
   }

   public enum I_a {
      PerEffect("Per Effect"),
      Theme("Theme");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_b {
      Edge,
      Ring;
   }

   private static final class I_c {
      LivingEntity f_a;
      int f_b;
      long f_c;
      String f_d;
      int f_e;
      float f_f;
      float f_g;
      float f_h = -1.0F;
      int f_i = -1;
      String f_j;
   }
}
