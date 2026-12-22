package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.awt.Color;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.EndMain;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public final class Cosmetics extends com.duelsenjoyer.client.module.Module {
   private static Cosmetics f_q;
   private static boolean f_r;
   private static RenderType f_s;
   private static RenderType f_t;
   private static RenderType f_u;
   private static final float f_v = 0.05859375F;
   public final com.duelsenjoyer.client.setting.Setting<Cosmetics.I_c> f_m;
   public final com.duelsenjoyer.client.setting.Setting<Cosmetics.I_e> f_n;
   public final com.duelsenjoyer.client.setting.Setting<Cosmetics.I_a> f_o;
   public final com.duelsenjoyer.client.setting.Setting<Cosmetics.I_d> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Cosmetics.I_b> f_w;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.util.combat.CombatB f_G = new com.duelsenjoyer.client.util.combat.CombatB();
   private final com.duelsenjoyer.client.util.combat.CombatA.I_b f_H = new com.duelsenjoyer.client.util.combat.CombatA.I_b();
   private final com.duelsenjoyer.client.util.combat.CombatA.I_a f_I = new com.duelsenjoyer.client.util.combat.CombatA.I_a();
   private final MutableBlockPos f_J = new MutableBlockPos();
   private float f_K = 1.0F;
   private float f_L;
   private long f_M;
   private static final int f_N = 320;
   private final double[] f_O = new double[320];
   private final double[] f_P = new double[320];
   private final double[] f_Q = new double[320];
   private final float[] f_R = new float[320];
   private final float[] f_S = new float[320];
   private final float[] f_T = new float[320];
   private final byte[] f_U = new byte[320];
   private int f_V;
   private static final int f_W = 26;
   private final double[] f_X = new double[26];
   private final double[] f_Y = new double[26];
   private final double[] f_Z = new double[26];
   private int f_aa;
   private double f_ab;
   private boolean f_ac;
   private int f_ad;
   private boolean f_ae;
   private Vec3 f_af;
   private ClientLevel f_ag;
   private static final com.duelsenjoyer.client.util.combat.CombatA.I_b f_ah = new com.duelsenjoyer.client.util.combat.CombatA.I_b();
   private final float[] f_ai = new float[27];
   private final float[] f_aj = new float[27];
   private final float[] f_ak = new float[27];
   private final int[] f_al = new int[16000];

   public Cosmetics() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "cosmetics",
         "Cosmetics",
         "Cosmetics on your body in your theme colours: hats, wings, auras and trails. Only you can see them."
      );
      f_q = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Colours");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Size & Motion");
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("hat"))
                     .title("Hat"))
                  .description("What floats on or above your head."))
               .defaultValue(Cosmetics.I_c.MatchTheme))
            .build()
      );
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("wings"))
                     .title("Wings"))
                  .description("Wings on your back. They flap faster while you fly or fall."))
               .defaultValue(Cosmetics.I_e.None))
            .build()
      );
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("aura"))
                     .title("Aura"))
                  .description("Light around your body."))
               .defaultValue(Cosmetics.I_a.None))
            .build()
      );
      this.f_p = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("trail"))
                     .title("Trail"))
                  .description("What you leave behind when you move."))
               .defaultValue(Cosmetics.I_d.None))
            .build()
      );
      this.f_w = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("color-mode"))
                     .title("Colours"))
                  .description("Theme = your menu theme colours. Custom = the two colours below. Rainbow = slowly cycling hues."))
               .defaultValue(Cosmetics.I_b.Theme))
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("color-1")
            .title("Main Colour")
            .description("Main colour (Custom).")
            .defaultValue(139, 92, 246, 255)
            .visible(() -> this.f_w.get() == Cosmetics.I_b.Custom)
            .build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("color-2")
            .title("Accent Colour")
            .description("Accent colour (Custom).")
            .defaultValue(244, 114, 182, 255)
            .visible(() -> this.f_w.get() == Cosmetics.I_b.Custom)
            .build()
      );
      this.f_z = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("glow")
            .title("Glow")
            .description("Brightness of the glowing parts.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.2, 1.5)
            .sliderRange(0.2, 1.5)
            .decimalPlaces(2)
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("glass-opacity")
            .title("Glass Opacity")
            .description("How clear the glass is: low = almost invisible with bright edges, high = dense coloured glass.")
            .defaultValue(Double.valueOf(0.5))
            .range(0.15, 1.0)
            .sliderRange(0.15, 1.0)
            .decimalPlaces(2)
            .build()
      );
      this.f_B = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("hat-size").title("Hat Size").description("Size of the hat.").defaultValue(Double.valueOf(1.0)).range(0.5, 2.0).sliderRange(0.5, 2.0).decimalPlaces(2).build()
      );
      this.f_C = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("wing-size").title("Wing Size").description("Size of the wings.").defaultValue(Double.valueOf(1.0)).range(0.5, 2.0).sliderRange(0.5, 2.0).decimalPlaces(2).build()
      );
      this.f_D = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("aura-size").title("Aura Size").description("Size of the aura.").defaultValue(Double.valueOf(1.0)).range(0.5, 2.0).sliderRange(0.5, 2.0).decimalPlaces(2).build()
      );
      this.f_E = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("animation-speed")
            .title("Animation Speed")
            .description("Speed of every animation.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.25, 3.0)
            .sliderRange(0.25, 3.0)
            .decimalPlaces(2)
            .build()
      );
      this.f_F = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("first-person")
            .title("Show In First Person")
            .description("Aura and trail stay visible in first person (hat and wings only show in third person).")
            .defaultValue(true)
            .build()
      );
      t();
   }

   @Override
   public void onDeactivate() {
      this.f_ag = null;
   }

   @Override
   public void onActivate() {
      this.f_V = 0;
      this.f_aa = 0;
      this.f_af = null;
   }

   public static int a() {
      return switch (com.duelsenjoyer.client.theme.ThemeManager.i()) {
         case Aurora -> 18;
         case Synthwave -> 10;
         case Rain -> 11;
         case Autumn -> 12;
         case Snowfall -> 7;
         case Haunted -> 8;
         case Sakura -> 9;
         case Fireworks -> 14;
         case DeepSea -> 3;
         case Summer -> 13;
         case Stardust -> 15;
         case Dreamscape -> 16;
         case Media -> 17;
         default -> 1;
      };
   }

   public static int b() {
      return switch (com.duelsenjoyer.client.theme.ThemeManager.i()) {
         case Aurora, Stardust -> 4;
         case Synthwave -> 8;
         case Rain, Sakura, Dreamscape -> 6;
         case Autumn, Summer -> 2;
         case Snowfall, DeepSea -> 3;
         case Haunted -> 5;
         case Fireworks -> 7;
         default -> 1;
      };
   }

   public static int c() {
      return switch (com.duelsenjoyer.client.theme.ThemeManager.i()) {
         case Aurora, Fireworks -> 4;
         case Synthwave -> 3;
         case Rain, DeepSea -> 1;
         default -> 6;
         case Haunted -> 10;
         case Stardust -> 7;
         case Dreamscape -> 2;
         case Media -> 9;
         case None -> 8;
      };
   }

   public static int d() {
      return switch (com.duelsenjoyer.client.theme.ThemeManager.i()) {
         case Rain, DeepSea -> 4;
         case Autumn, Sakura, Summer -> 5;
         case Snowfall -> 7;
         case Haunted -> 6;
         case Fireworks, Stardust, Media -> 1;
         default -> 2;
         case None -> 3;
      };
   }

   public static int e() {
      return switch (com.duelsenjoyer.client.theme.ThemeManager.i()) {
         case Rain -> 7;
         case Autumn -> 2;
         case Snowfall -> 0;
         case Haunted -> 6;
         case Sakura -> 1;
         default -> 5;
         case DeepSea -> 3;
         case Summer -> 4;
      };
   }

   public static int a(Object var0) {
      if (var0 instanceof Cosmetics.I_c var1) {
         return var1 == Cosmetics.I_c.MatchTheme ? a() : (var1 == Cosmetics.I_c.None ? 0 : var1.ordinal() - 1);
      } else if (var0 instanceof Cosmetics.I_e var2) {
         return var2 == Cosmetics.I_e.MatchTheme ? b() : (var2 == Cosmetics.I_e.None ? 0 : var2.ordinal() - 1);
      } else if (var0 instanceof Cosmetics.I_a var3) {
         return var3 == Cosmetics.I_a.MatchTheme ? c() : (var3 == Cosmetics.I_a.None ? 0 : var3.ordinal() - 1);
      } else if (var0 instanceof Cosmetics.I_d var4) {
         return var4 == Cosmetics.I_d.MatchTheme ? d() : (var4 == Cosmetics.I_d.None ? 0 : var4.ordinal() - 1);
      } else {
         return 0;
      }
   }

   public static void a(com.duelsenjoyer.client.util.combat.CombatA.I_a var0) {
      Cosmetics var1 = f_q;
      Cosmetics.I_b var2 = var1 == null ? Cosmetics.I_b.Theme : var1.f_w.get();
      switch (var2) {
         case Custom:
            var0.f_a = var1.f_x.get().b() | 0xFF000000;
            var0.f_b = var1.f_y.get().b() | 0xFF000000;
            break;
         case Rainbow:
            float var3 = (float)(System.currentTimeMillis() % 9000L) / 9000.0F;
            var0.f_a = Color.HSBtoRGB(var3, 0.7F, 1.0F) | 0xFF000000;
            var0.f_b = Color.HSBtoRGB((var3 + 0.18F) % 1.0F, 0.6F, 1.0F) | 0xFF000000;
            break;
         default:
            var0.f_a = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
            var0.f_b = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
      }

      var0.f_c = var1 == null ? 1.0F : var1.f_z.get().floatValue();
      var0.f_d = var1 == null ? 0.5F : var1.f_A.get().floatValue();
   }

   public static String b(Object var0) {
      if (var0 instanceof Cosmetics.I_c var1) {
         return var1.sub;
      } else if (var0 instanceof Cosmetics.I_e var2) {
         return var2.sub;
      } else if (var0 instanceof Cosmetics.I_a var3) {
         return var3.sub;
      } else {
         return var0 instanceof Cosmetics.I_d var4 ? var4.sub : "";
      }
   }

   public static void a(com.duelsenjoyer.client.util.combat.CombatB var0, Object var1, float var2, float var3, boolean var4, com.duelsenjoyer.client.util.combat.CombatA.I_a var5) {
      com.duelsenjoyer.client.util.combat.CombatA.I_b var6 = f_ah;
      var6.f_c = 0.0F;
      var6.f_f = var2;
      var6.f_d = var2 * 6.0F;
      var6.f_e = var1 instanceof Cosmetics.I_d ? 1.0F : (var4 ? 0.5F : 0.0F);
      var6.f_a = 0.25F * (float)Math.sin(var2 * 0.7F);
      var6.f_b = 0.08F * (float)Math.sin(var2 * 0.5F);
      var6.f_g = var4 ? 1.0F : 0.0F;
      var0.a();
      var0.a(-0.5F, 0.75F, 0.6F);
      var0.a(1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F);
      var0.b(0.0F, 0.0F, 90.0F);
      var0.f_j = 1.0F;
      var0.d(!(var1 instanceof Cosmetics.I_a) && !(var1 instanceof Cosmetics.I_d) ? -0.16F : -0.34F);
      var0.c(var3);
      int var7 = a(var1);
      com.duelsenjoyer.client.util.combat.CombatA.f_aa = e();
      com.duelsenjoyer.client.util.combat.CombatA.a(var0, var6, var5);
      if (var1 instanceof Cosmetics.I_c) {
         com.duelsenjoyer.client.util.combat.CombatA.a(var0, var7, var6, var5, 1.0F);
      } else if (var1 instanceof Cosmetics.I_e) {
         com.duelsenjoyer.client.util.combat.CombatA.b(var0, var7, var6, var5, 1.0F);
      } else if (var1 instanceof Cosmetics.I_a) {
         com.duelsenjoyer.client.util.combat.CombatA.a(var0, var7, e(), var6, var5, 1.0F);
      } else if (var1 instanceof Cosmetics.I_d) {
         com.duelsenjoyer.client.util.combat.CombatA.a(var0, var7, var6, var5);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null) {
         int var3 = 0;

         for (int var4 = 0; var4 < this.f_V; var4++) {
            this.f_R[var4]++;
            if (this.f_R[var4] < this.f_S[var4]) {
               if (var3 != var4) {
                  this.f_O[var3] = this.f_O[var4];
                  this.f_P[var3] = this.f_P[var4];
                  this.f_Q[var3] = this.f_Q[var4];
                  this.f_R[var3] = this.f_R[var4];
                  this.f_S[var3] = this.f_S[var4];
                  this.f_T[var3] = this.f_T[var4];
                  this.f_U[var3] = this.f_U[var4];
               }

               if (this.f_U[var3] == 1) {
                  this.f_P[var3] = this.f_P[var3] + 0.018;
               } else if (this.f_U[var3] == 5) {
                  this.f_P[var3] = this.f_P[var3] + (this.f_ae ? 0.03 : -0.028);
               }

               var3++;
            }
         }

         this.f_V = var3;
         Vec3 var16 = var2.position();
         double var5 = this.f_af == null ? 0.0 : Math.hypot(var16.x - this.f_af.x, var16.z - this.f_af.z);
         if (var5 > 8.0 || this.f_af != null && Math.abs(var16.y - this.f_af.y) > 8.0 || this.f_ag != this.mc.level) {
            var5 = 0.0;
            this.f_aa = 0;
            this.f_V = 0;
            this.f_ag = this.mc.level;
         }

         this.f_af = var16;
         int var7 = a(this.f_p.get());
         if (var7 == 1 && var5 > 0.03) {
            int var17 = var5 > 0.2 ? 2 : 1;

            for (int var9 = 0; var9 < var17; var9++) {
               this.a(
                  var16.x + (Math.random() - 0.5) * 0.5,
                  var16.y + 0.05 + Math.random() * 0.35,
                  var16.z + (Math.random() - 0.5) * 0.5,
                  18.0F + (float)Math.random() * 14.0F,
                  this.f_ad++ & 1023,
                  (byte)1
               );
            }
         } else if ((var7 == 3 || var7 == 4) && var2.onGround()) {
            this.f_ab += var5;
            if (this.f_ab > 0.85) {
               this.f_ab = 0.0;
               this.f_ac = !this.f_ac;
               double var8 = Math.toRadians(var2.getYRot());
               double var10 = this.f_ac ? 0.14 : -0.14;
               double var12 = var16.x + Math.cos(var8) * var10;
               double var14 = var16.z + Math.sin(var8) * var10;
               this.a(var12, var16.y + 0.012, var14, var7 == 4 ? 32.0F : 70.0F, var2.getYRot(), (byte)(var7 == 4 ? 3 : (this.f_ac ? 4 : 2)));
            }
         }

         if (var7 == 5 && var5 > 0.03) {
            int var18 = e();
            this.f_ae = var18 == 3 || var18 == 6 || var18 == 4;
            if (var5 > 0.2 || (this.f_ad & 1) == 0) {
               this.a(
                  var16.x + (Math.random() - 0.5) * 0.7,
                  var16.y + 0.3 + Math.random() * 1.3,
                  var16.z + (Math.random() - 0.5) * 0.7,
                  34.0F + (float)Math.random() * 18.0F,
                  this.f_ad & 1023,
                  (byte)5
               );
            }

            this.f_ad++;
         } else if ((var7 == 6 || var7 == 7) && var2.onGround()) {
            this.f_ab += var5;
            if (this.f_ab > (var7 == 6 ? 0.5 : 0.7)) {
               this.f_ab = 0.0;
               this.a(
                  var16.x + (Math.random() - 0.5) * 0.4,
                  var16.y + 0.012,
                  var16.z + (Math.random() - 0.5) * 0.4,
                  var7 == 6 ? 28.0F : 36.0F,
                  this.f_ad++ & 1023,
                  (byte)(var7 == 6 ? 6 : 7)
               );
            }
         }

         if (var7 == 2) {
            System.arraycopy(this.f_X, 0, this.f_X, 1, 25);
            System.arraycopy(this.f_Y, 0, this.f_Y, 1, 25);
            System.arraycopy(this.f_Z, 0, this.f_Z, 1, 25);
            this.f_X[0] = var16.x;
            this.f_Y[0] = var16.y + 0.8;
            this.f_Z[0] = var16.z;
            this.f_aa = Math.min(26, this.f_aa + 1);
         } else {
            this.f_aa = 0;
         }
      }
   }

   private void a(double var1, double var3, double var5, float var7, float var8, byte var9) {
      if (this.f_V < 320) {
         int var10 = this.f_V++;
         this.f_O[var10] = var1;
         this.f_P[var10] = var3;
         this.f_Q[var10] = var5;
         this.f_R[var10] = 0.0F;
         this.f_S[var10] = var7;
         this.f_T[var10] = var8;
         this.f_U[var10] = var9;
      }
   }

   private static void t() {
      if (!f_r) {
         f_r = true;
         LevelRenderEvents.END_MAIN.register((EndMain)var0 -> {
            Cosmetics var1 = f_q;
            if (var1 != null && var1.isActive()) {
               try {
                  var1.v();
               } catch (Throwable var3) {
                  com.duelsenjoyer.client.util.ErrorLogUtil.a("Cosmetics.render", var3);
               }
            }
         });
      }
   }

   private static void u() {
      if (f_s == null) {
         try {
            java.lang.reflect.Field fSnippet = RenderPipelines.class.getDeclaredField("DEBUG_FILLED_SNIPPET");
            fSnippet.setAccessible(true);
            Snippet snippet = (Snippet)fSnippet.get(null);
            RenderPipeline var0 = RenderPipeline.builder(new Snippet[]{snippet})
               .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/cosmetic_solid"))
               .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
               .withCull(false)
               .build();
            RenderPipeline var1 = RenderPipeline.builder(new Snippet[]{snippet})
               .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/cosmetic_glow"))
               .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
               .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
               .withCull(false)
               .build();
            RenderPipeline var2 = RenderPipeline.builder(new Snippet[]{snippet})
               .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/cosmetic_glass"))
               .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
               .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
               .withCull(false)
               .build();
            java.lang.reflect.Method mCreate = RenderType.class.getDeclaredMethod("create", String.class, RenderSetup.class);
            mCreate.setAccessible(true);
            f_u = (RenderType)mCreate.invoke(null, "duelsenjoyer_cosmetic_glass", RenderSetup.builder(var2).sortOnUpload().createRenderSetup());
            f_s = (RenderType)mCreate.invoke(null, "duelsenjoyer_cosmetic_solid", RenderSetup.builder(var0).createRenderSetup());
            f_t = (RenderType)mCreate.invoke(null, "duelsenjoyer_cosmetic_glow", RenderSetup.builder(var1).sortOnUpload().createRenderSetup());
         } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
         }
      }
   }

   private void v() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.mc.level != null && this.mc.options != null) {
         long var2 = System.nanoTime();
         float var4 = this.f_M == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_M) / 1.0E9F);
         this.f_M = var2;
         this.f_L = this.f_L + var4 * this.f_E.get().floatValue();
         boolean var5 = !this.mc.options.getCameraType().isFirstPerson() || Freecam.b() != null;
         boolean var6 = var5 && !var1.isInvisible() && !var1.isSpectator();
         boolean var7 = var6 || this.f_F.get() && !var1.isSpectator();
         if (var6 || var7) {
            float var8 = this.mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            Camera var9 = this.mc.gameRenderer.mainCamera();
            Vec3 var10 = var9.position();
            Vec3 var11 = var1.getPosition(var8);
            a(this.f_I);
            int var12 = this.mc.level.getMaxLocalRawBrightness(this.f_J.set(var11.x, var11.y + 1.0, var11.z));
            float var13 = Math.max(0.25F, (float)Math.pow(var12 / 15.0F, 0.9));
            this.f_K = this.f_K + (var13 - this.f_K) * Math.min(1.0F, var4 * 4.0F);
            com.duelsenjoyer.client.util.combat.CombatB var14 = this.f_G;
            var14.a();
            var14.f_j = this.f_K;
            var14.a(0.3F, 0.9F, 0.25F);
            double var15 = Math.toRadians(var9.yRot());
            double var17 = Math.toRadians(var9.xRot());
            float var19 = (float)(-Math.sin(var15) * Math.cos(var17));
            float var20 = (float)(-Math.sin(var17));
            float var21 = (float)(Math.cos(var15) * Math.cos(var17));
            float var22 = -var21;
            float var23 = var19;
            float var24 = (float)Math.sqrt(var22 * var22 + var23 * var23);
            if (var24 < 1.0E-4F) {
               var22 = 1.0F;
               var23 = 0.0F;
               var24 = 1.0F;
            }

            var22 /= var24;
            var23 /= var24;
            float var25 = -var23 * var20;
            float var26 = var23 * var19 - var22 * var21;
            float var27 = var22 * var20;
            var14.a(var22, 0.0F, var23, var25, var26, var27);
            var14.b(0.0F, 0.0F, 0.0F);
            com.duelsenjoyer.client.util.combat.CombatA.I_b var28 = this.f_H;
            float var29 = Mth.rotLerp(var8, var1.yBodyRotO, var1.yBodyRot);
            float var30 = Mth.rotLerp(var8, var1.yHeadRotO, var1.yHeadRot);
            var28.f_a = (float)Math.toRadians(-Mth.wrapDegrees(var30 - var29));
            var28.f_b = (float)Math.toRadians(var1.getViewXRot(var8));
            var28.f_c = var1.isCrouching() ? 1.0F : 0.0F;
            var28.f_f = this.f_L;
            var28.f_h = true;
            double var31 = var1.getDeltaMovement().y;
            var28.f_g = var1.onGround() || !(var31 < -0.3) && !var1.isFallFlying() && !var1.getAbilities().flying ? 0.0F : 1.0F;
            var14.d();
            var14.c((float)(var11.x - var10.x), (float)(var11.y - var10.y), (float)(var11.z - var10.z));
            var14.c((float)Math.toRadians(-var29));
            var14.b(0.05859375F * var1.getScale());
            Pose var33 = var1.getPose();
            boolean var34 = var33 == Pose.STANDING || var33 == Pose.CROUCHING;
            if (var6 && var34) {
               com.duelsenjoyer.client.util.combat.CombatA.a(var14, a(this.f_m.get()), var28, this.f_I, this.f_B.get().floatValue());
               if (!var1.isFallFlying()) {
                  com.duelsenjoyer.client.util.combat.CombatA.b(var14, a(this.f_n.get()), var28, this.f_I, this.f_C.get().floatValue());
               }
            }

            if (var7) {
               com.duelsenjoyer.client.util.combat.CombatA.a(var14, a(this.f_o.get()), e(), var28, this.f_I, this.f_D.get().floatValue());
            }

            var14.e();
            if (var7) {
               this.a(var14, var10, var8);
            }

            this.w();
         }
      }
   }

   private void a(com.duelsenjoyer.client.util.combat.CombatB var1, Vec3 var2, float var3) {
      int var4 = a(this.f_p.get());
      com.duelsenjoyer.client.util.combat.CombatA.I_a var5 = this.f_I;
      var1.d();
      var1.b(0.05859375F);
      com.duelsenjoyer.client.util.combat.CombatA.a(var1, var5, this.f_L);
      var1.e();
      int var6 = e();

      for (int var7 = 0; var7 < this.f_V; var7++) {
         float var8 = (this.f_R[var7] + var3) / this.f_S[var7];
         if (!(var8 >= 1.0F)) {
            float var9 = (float)(this.f_O[var7] - var2.x);
            float var10 = (float)(this.f_P[var7] - var2.y);
            float var11 = (float)(this.f_Q[var7] - var2.z);
            if (this.f_U[var7] == 1) {
               int var12 = (int)this.f_T[var7];
               int var13 = com.duelsenjoyer.client.util.combat.CombatB.a((var12 & 1) == 0 ? var5.f_a : var5.f_b, -1, 0.3F);
               com.duelsenjoyer.client.util.combat.CombatA.a(var1, var9, var10 + 0.018F * var3, var11, 0.1F, var8, var12, this.f_L, var5, var13);
            } else if (this.f_U[var7] == 2 || this.f_U[var7] == 4) {
               var1.d();
               var1.c(var9, var10, var11);
               var1.c((float)Math.toRadians(-this.f_T[var7]));
               var1.b(0.05859375F);
               com.duelsenjoyer.client.util.combat.CombatA.a(var1, 0.0F, 0.0F, 0.0F, var5, 1.0F - var8 * var8, this.f_U[var7] == 4);
               var1.e();
            } else if (this.f_U[var7] == 3) {
               var1.d();
               var1.c(var9, var10, var11);
               var1.b(0.05859375F);
               com.duelsenjoyer.client.util.combat.CombatA.a(var1, var5, var8, 1.0F);
               var1.e();
            } else if (this.f_U[var7] >= 5 && this.f_U[var7] <= 7) {
               int var15 = (int)this.f_T[var7];
               var1.d();
               var1.c(var9, var10 + (this.f_U[var7] == 5 ? (this.f_ae ? 0.03F : -0.028F) * var3 : 0.0F), var11);
               var1.b(0.05859375F);
               if (this.f_U[var7] == 5) {
                  com.duelsenjoyer.client.util.combat.CombatA.b(var1, var6, var5, var8, var15, this.f_L);
               } else if (this.f_U[var7] == 6) {
                  com.duelsenjoyer.client.util.combat.CombatA.a(var1, var5, var8, var15, this.f_L);
               } else {
                  com.duelsenjoyer.client.util.combat.CombatA.a(var1, var5, var8, var15);
               }

               var1.e();
            }
         }
      }

      if (var4 == 2 && this.f_aa > 2) {
         for (int var14 = 0; var14 < this.f_aa - 1; var14++) {
            this.f_ai[var14] = (float)(Mth.lerp(var3, this.f_X[var14 + 1], this.f_X[var14]) - var2.x);
            this.f_aj[var14] = (float)(Mth.lerp(var3, this.f_Y[var14 + 1], this.f_Y[var14]) - var2.y);
            this.f_ak[var14] = (float)(Mth.lerp(var3, this.f_Z[var14 + 1], this.f_Z[var14]) - var2.z);
         }

         com.duelsenjoyer.client.util.combat.CombatA.a(var1, this.f_ai, this.f_aj, this.f_ak, this.f_aa - 1, 0.16F, this.f_L, var5, true);
      }

      var1.b();
      var1.f_m = false;
   }

   private void w() {
      com.duelsenjoyer.client.util.combat.CombatB var1 = this.f_G;
      if (var1.f_h != 0) {
         u();
         var1.a(this.f_al);

         for (int var2 = 0; var2 < 3; var2++) {
            int var3 = var2 == 0 ? 0 : (var2 == 1 ? 1 : 2);
            VertexConsumer var4 = com.duelsenjoyer.client.util.ImmediateRenderUtil.a(var2 == 0 ? f_s : (var2 == 1 ? f_u : f_t));

            for (int var5 = 0; var5 < var1.f_h; var5++) {
               int var6 = this.f_al[var5];
               if (var1.f_g[var6] == var3) {
                  int var7 = var6 * 12;
                  int var8 = var6 * 4;

                  for (int var9 = 0; var9 < 4; var9++) {
                     var4.addVertex(var1.f_e[var7 + var9 * 3], var1.f_e[var7 + var9 * 3 + 1], var1.f_e[var7 + var9 * 3 + 2]).setColor(var1.f_f[var8 + var9]);
                  }
               }
            }

            com.duelsenjoyer.client.util.ImmediateRenderUtil.a();
         }
      }
   }

   public enum I_a {
      None("None", "No aura."),
      MatchTheme("Match Theme", "The piece that fits your theme."),
      Ripple("Water Ripple", "A pool of light with rings and leaping drops."),
      Orbs("Orbs", "Three glass orbs with a star in each circling you."),
      Rings("Rings", "Two tilted glass rings with gems riding on them."),
      Sparkles("Sparkles", "Cut-glass stars flaring up around you."),
      Flames("Flames", "A ring of glass fire at your feet."),
      ThemeWeather("Theme Weather", "Snow, petals, leaves, bubbles ... from your theme."),
      Galaxy("Galaxy", "A little spiral galaxy turning round your waist."),
      MagicCircle("Magic Circle", "A spell circle of runes and pillars of light."),
      Equalizer("Equalizer", "Glass equalizer bars dancing round your feet."),
      Bats("Bats", "Glass bats flapping round you.");

      public final String display;
      public final String sub;

      I_a(String var3, String var4) {
         this.display = var3;
         this.sub = var4;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_b {
      Theme,
      Custom,
      Rainbow;
   }

   public enum I_c {
      None("None", "No hat."),
      MatchTheme("Match Theme", "The piece that fits your theme."),
      Halo("Halo", "Glass ring with a filament of light and shards circling it."),
      Crown("Crown", "Cut-glass crown with crystal points, gems and pearls."),
      Jellyfish("Jellyfish", "A clear pulsing jellyfish with glowing tentacles."),
      CatEars("Cat Ears", "Hollow glass ears that twitch now and then."),
      Horns("Horns", "Ridged glass horns with a vein of ember light."),
      StarCircle("Star Circle", "Cut-glass stars orbiting your head."),
      Snowflake("Snowflake", "A big ice crystal turning over your head."),
      WitchHat("Witch Hat", "Smoky glass hat with stars caught inside."),
      BlossomCrown("Blossom Crown", "A wreath of glass cherry blossoms."),
      Prism("Prism", "Floating neon prism with a spinning core."),
      RainCloud("Rain Cloud", "A little storm cloud raining on your head."),
      Antlers("Antlers", "Branching glass antlers with glowing tips."),
      Sunburst("Sunburst", "A ring of crystal rays behind your head."),
      Fireworks("Fireworks", "Little fireworks going off over your head."),
      Saturn("Saturn", "A glass planet with rings of ice and a moon."),
      Moon("Moon", "A glass crescent with little stars hanging from it."),
      Laurel("Laurel", "A victor's wreath of glass leaves with a gem."),
      AuroraCrown("Aurora Crown", "A ring of northern lights on your head.");

      public final String display;
      public final String sub;

      I_c(String var3, String var4) {
         this.display = var3;
         this.sub = var4;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_d {
      None("None", "No trail."),
      MatchTheme("Match Theme", "The piece that fits your theme."),
      Stardust("Stardust", "Cut-glass stars where you walk."),
      Ribbon("Ribbon", "A two-coloured glass ribbon following you."),
      Footprints("Footprints", "Glowing steps that slowly fade."),
      Ripples("Ripples", "Water rings where you step."),
      ThemeDrift("Theme Drift", "You leave your theme's weather behind you."),
      EmberPath("Ember Path", "Small flames burn where you stepped."),
      CrystalPath("Crystal Path", "Crystals shoot up where you stepped.");

      public final String display;
      public final String sub;

      I_d(String var3, String var4) {
         this.display = var3;
         this.sub = var4;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_e {
      None("None", "No wings."),
      MatchTheme("Match Theme", "The piece that fits your theme."),
      Angel("Angel", "Three rows of clear glass feathers."),
      Butterfly("Butterfly", "Stained-glass wings with veins and eye spots."),
      Crystal("Crystal", "Floating crystals with a light inside each."),
      Aurora("Aurora", "Waving curtains of northern light."),
      Demon("Demon", "Smoked-glass bat wings with glowing veins."),
      Fairy("Fairy", "Clear dragonfly wings humming fast."),
      Phoenix("Phoenix", "Wings of flickering glass fire."),
      Blades("Light Blades", "A fan of hard-light blades from an emitter.");

      public final String display;
      public final String sub;

      I_e(String var3, String var4) {
         this.display = var3;
         this.sub = var4;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
