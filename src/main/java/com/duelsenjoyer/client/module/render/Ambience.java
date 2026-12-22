package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class Ambience extends com.duelsenjoyer.client.module.Module {
   private static Ambience f_m;
   private static final int f_n = 5200;
   private static final int f_o = 512;
   private static final int f_p = 80;
   private static final int f_q = 44;
   private static final int f_r = 9;
   private static final int f_s = 420;
   private static final float f_t = 3.4028235E38F;
   private final com.duelsenjoyer.client.setting.Setting<Ambience.I_b> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_K;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_P;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_Q;
   private final double[] f_R = new double[5200];
   private final double[] f_S = new double[5200];
   private final float[] f_T = new float[5200];
   private final float[] f_U = new float[5200];
   private final float[] f_V = new float[5200];
   private final float[] f_W = new float[5200];
   private final float[] f_X = new float[5200];
   private final float[] f_Y = new float[5200];
   private final float[] f_Z = new float[5200];
   private final float[] f_aa = new float[5200];
   private final float[] f_ab = new float[5200];
   private final float[] f_ac = new float[5200];
   private final byte[] f_ad = new byte[5200];
   private final byte[] f_ae = new byte[5200];
   private final byte[] f_af = new byte[5200];
   private int f_ag;
   private Ambience.I_b f_ah = Ambience.I_b.None;
   private float f_ai;
   private ClientLevel f_aj;
   private Vec3 f_ak;
   private int f_al;
   private int f_am;
   private final double[] f_an = new double[512];
   private final double[] f_ao = new double[512];
   private final float[] f_ap = new float[512];
   private final float[] f_aq = new float[512];
   private final float[] f_ar = new float[512];
   private final boolean[] f_as = new boolean[512];
   private int f_at;
   private final double[] f_au = new double[80];
   private final double[] f_av = new double[80];
   private final float[] f_aw = new float[80];
   private final float[] f_ax = new float[80];
   private int f_ay;
   private final double[] f_az = new double[44];
   private final double[] f_aA = new double[44];
   private final float[] f_aB = new float[44];
   private final float[] f_aC = new float[44];
   private final float[] f_aD = new float[44];
   private final float[] f_aE = new float[44];
   private int f_aF;
   private final double[] f_aG = new double[9];
   private final double[] f_aH = new double[9];
   private final float[] f_aI = new float[9];
   private final float[] f_aJ = new float[9];
   private final float[] f_aK = new float[9];
   private int f_aL;
   private final Random f_aM = new Random();
   private final double[] f_aN = new double[2940];
   private int f_aO;
   private long f_aP;
   private long f_aQ = -100000L;
   private double f_aR;
   private double f_aS;
   private double f_aT;
   private long f_aU = -1L;
   private float f_aV = 1.0F;
   private boolean f_aW;
   private boolean f_aX;
   private boolean f_aY;
   private boolean f_aZ;
   private int f_ba = -4930856;
   private float f_bb = 1.0F;
   private float f_bc;
   private float f_bd = 1.0F;
   private float f_be = 1.0F;
   private boolean f_bf;
   private long f_bg;
   private float f_bh;
   private float f_bi = 0.94F;
   private float f_bj = 0.33F;
   private final float[] f_bk = new float[3];
   private final float[] f_bl = new float[3];
   private final float[] f_bm = new float[3];
   private final float[] f_bn = new float[3];
   private final float[] f_bo = new float[3];
   private final MutableBlockPos f_bp = new MutableBlockPos();
   private Ambience.I_a f_bq;
   private Ambience.I_a f_br;
   private long f_bs;
   private long f_bt;
   private long f_bu;
   private long f_bv;
   private long f_bw;
   private int f_bx;
   private long f_by;
   private int f_bz;
   private static final float[] f_bA = new float[]{0.5F, 0.5612F, 0.63F, 0.7492F, 0.8409F, 1.0F, 1.1225F, 1.2599F, 1.4983F, 1.6818F, 2.0F};
   private static volatile NativeImage[] f_bB;
   private static Identifier f_bC;
   private static boolean f_bD;
   private float f_bE;
   private float f_bF;
   private float f_bG;
   private float f_bH;
   private float f_bI;
   private float f_bJ;
   private float f_bK;
   private float f_bL;
   private float f_bM;
   private static final int[][] f_bN = new int[][]{
      {-875718, -1550068, -680192}, {-3568853, -4889315, -3109828}, {-670440, -2052064, -2506166}, {-11193, -539599, -8598}
   };
   private static final int[][] f_bO = new int[][]{
      {-2674657, -4645860, -1550068}, {-7714014, -6530518, -4889315}, {-2057728, -870651, -1531113}, {-870651, -1529856, -670440}
   };
   private static final int[] f_bP = new int[]{-16166, -10520, -415532, -6929};
   private static final int[] f_bQ = new int[]{-11930, -37990, -8658958, -4745994, -1, -9508937, -14006};
   private static final int[] f_bR = new int[]{-11654, -5712, -19641, -2858};
   private static final int[] f_bS = new int[]{-1906448, -5917444, -3615489, -1, -6464};
   private static final int[] f_bT = new int[]{-8388634, -20240, -3623681, -10056, -10556716, -1004548};
   private static final int[] f_bU = new int[]{-45096, -14494738, -5157377, -25624};
   private static final int[] f_bV = new int[]{-14494738, -13773633, -10424065, -8530948};
   private static final int[] f_bW = new int[]{14, 15, 16, 17};

   public Ambience() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "ambience",
         "Ambience",
         "Beautiful client-side weather that matches your theme: tumbling autumn leaves, snow with glinting flakes, rain with ripples and mist, petals, fireflies, embers, dream orbs, quiet cozy sounds and more."
      );
      f_m = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Ground");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Sound");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Thunder");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.settings.createGroup("Fireflies");
      com.duelsenjoyer.client.setting.SettingGroup var6 = this.settings.createGroup("Fog");
      this.f_u = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("weather-type"))
                     .title("Weather"))
                  .description(
                     "Theme = picks the weather of your GUI theme (Cozy Autumn = falling leaves, Christmas = snow, Rainy Night = rain, Sakura = petals, Deep Sea = plankton + bubbles, ...). Or choose one yourself."
                  ))
               .defaultValue(Ambience.I_b.Theme))
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("intensity").description("How many particles. 1 = normal.").defaultValue(Double.valueOf(1.0)).range(0.1, 2.5).sliderRange(0.1, 2.0).decimalPlaces(2).build()
      );
      this.f_w = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("reach")
            .description("How far around you the weather reaches, in blocks. Particles get fewer with distance.")
            .defaultValue(Double.valueOf(64.0))
            .range(16.0, 96.0)
            .sliderRange(16.0, 96.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_x = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("wind")
            .description("How strong the wind is. It slowly changes direction, pushes leaves, snow and rain sideways and carries them along with it.")
            .defaultValue(Double.valueOf(0.35))
            .range(0.0, 2.0)
            .sliderRange(0.0, 1.5)
            .decimalPlaces(2)
            .build()
      );
      this.f_y = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("gusts")
            .description("The wind comes and goes in soft gusts that roll through the area, so neighbouring particles sway together.")
            .defaultValue(true)
            .build()
      );
      this.f_z = var1.add(new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("size").description("Particle size.").defaultValue(Double.valueOf(1.0)).range(0.4, 2.5).sliderRange(0.5, 2.0).decimalPlaces(2).build());
      this.f_D = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ground-mist")
            .description("Soft fog wisps drifting just above the ground (Theme mode adds them by itself to rain and Halloween).")
            .defaultValue(false)
            .visible(() -> this.f_u.get() != Ambience.I_b.Theme)
            .build()
      );
      this.f_E = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-real-weather")
            .description(
               "Hides the real rain and snow (and its splashes and sound) while Ambience shows its own weather, so a cozy autumn evening never turns into snow. Only on your screen."
            )
            .defaultValue(true)
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ground-settling")
            .description(
               "Leaves, petals, snow flakes and confetti land on the ground (also on roofs and water), lie there for a moment and slowly fade away. Off = they vanish when they touch the ground."
            )
            .defaultValue(true)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("lie-time")
            .description("How long a landed leaf or petal stays on the ground before it fades, in seconds.")
            .defaultValue(Double.valueOf(5.0))
            .range(1.0, 20.0)
            .sliderRange(1.0, 15.0)
            .decimalPlaces(1)
            .visible(() -> this.f_A.get())
            .build()
      );
      this.f_C = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("splashes")
            .description("Raindrops leave ripples and tiny crowns of droplets on the ground near you (bigger rings on water).")
            .defaultValue(true)
            .build()
      );
      this.f_F = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("sound-volume")
            .description(
               "Quiet, cozy sounds that fit the weather and fade in and out: wind that follows the gusts, rain (muffled under a roof), crackling fire, soft chimes, fireflies at night, the deep sea. Vanilla sounds only. 0 = off."
            )
            .defaultValue(Double.valueOf(0.25))
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(2)
            .build()
      );
      this.f_G = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("thunder")
            .description("Lightning bolts in the distance with a sky flash (only for you).")
            .defaultValue(false)
            .visible(() -> this.f_u.get() != Ambience.I_b.Theme)
            .build()
      );
      this.f_H = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("thunder-every")
            .description("Average seconds between two lightning strikes.")
            .defaultValue(Double.valueOf(18.0))
            .range(3.0, 120.0)
            .sliderRange(4.0, 60.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_I = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("flash").description("How bright the sky flashes.").defaultValue(Double.valueOf(0.7)).range(0.0, 1.0).sliderRange(0.0, 1.0).decimalPlaces(2).build()
      );
      this.f_J = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("thunder-sound").description("A rumble follows the flash (delayed by the distance).").defaultValue(true).build());
      this.f_K = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("thunder-volume")
            .description("Volume of the rumble.")
            .defaultValue(Double.valueOf(0.5))
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(2)
            .visible(() -> this.f_J.get())
            .build()
      );
      this.f_L = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("fireflies")
            .description("Little glowing lights floating near the ground around you.")
            .defaultValue(false)
            .visible(() -> this.f_u.get() != Ambience.I_b.Theme)
            .build()
      );
      this.f_M = var5.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("firefly-count").description("Number of fireflies.").defaultValue(Double.valueOf(40.0)).range(4.0, 80.0).sliderRange(4.0, 80.0).decimalPlaces(0).build()
      );
      this.f_N = var5.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("night-only").description("Fireflies only come out in the evening and at night.").defaultValue(true).build());
      this.f_O = var6.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("fog-tint").description("Tints the fog (in Theme mode: in the theme colour).").defaultValue(false).build());
      this.f_P = var6.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("fog-color")
            .description("Fog colour (when the weather is not Theme).")
            .defaultValue(120, 90, 200, 255)
            .visible(() -> this.f_O.get() && this.f_u.get() != Ambience.I_b.Theme)
            .build()
      );
      this.f_Q = var6.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("fog-strength")
            .description("How strongly the fog is tinted.")
            .defaultValue(Double.valueOf(0.3))
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(2)
            .visible(() -> this.f_O.get())
            .build()
      );
   }

   private com.duelsenjoyer.client.theme.ThemePreset b() {
      return com.duelsenjoyer.client.theme.ThemePreset.get(com.duelsenjoyer.client.theme.ThemeManager.f_o);
   }

   private boolean c() {
      return this.f_u.get() == Ambience.I_b.Theme;
   }

   private Ambience.I_b d() {
      Ambience.I_b var1 = this.f_u.get();
      if (var1 != Ambience.I_b.Theme) {
         return var1;
      }

      return switch (this.b()) {
         case AuroraNight -> Ambience.I_b.IceCrystals;
         case Synthwave -> Ambience.I_b.NeonDust;
         case RainyNight -> Ambience.I_b.Rain;
         case CozyAutumn -> Ambience.I_b.Leaves;
         case DeepSea -> Ambience.I_b.Bubbles;
         case Sakura -> Ambience.I_b.Petals;
         case Christmas -> Ambience.I_b.Snow;
         case Halloween -> Ambience.I_b.Embers;
         case NewYear -> Ambience.I_b.Confetti;
         case Summer -> Ambience.I_b.SunMotes;
         case Stardust -> Ambience.I_b.Stardust;
         case Dreamscape, Media -> Ambience.I_b.DreamOrbs;
      };
   }

   private void a(Ambience.I_b var1) {
      if (this.c()) {
         com.duelsenjoyer.client.theme.ThemePreset var2 = this.b();
         this.f_aW = var2 == com.duelsenjoyer.client.theme.ThemePreset.RainyNight || var2 == com.duelsenjoyer.client.theme.ThemePreset.Halloween;
         this.f_aX = var2 == com.duelsenjoyer.client.theme.ThemePreset.Halloween;
         this.f_aZ = var2 == com.duelsenjoyer.client.theme.ThemePreset.RainyNight || var2 == com.duelsenjoyer.client.theme.ThemePreset.Halloween;
         this.f_aY = var2 == com.duelsenjoyer.client.theme.ThemePreset.CozyAutumn
            || var2 == com.duelsenjoyer.client.theme.ThemePreset.Summer
            || var2 == com.duelsenjoyer.client.theme.ThemePreset.Halloween
            || var2 == com.duelsenjoyer.client.theme.ThemePreset.Dreamscape
            || var2 == com.duelsenjoyer.client.theme.ThemePreset.Media;
      } else {
         this.f_aW = this.f_D.get();
         this.f_aX = var1 == Ambience.I_b.Embers;
         this.f_aZ = this.f_G.get();
         this.f_aY = this.f_L.get();
      }

      this.f_ba = var1 == Ambience.I_b.Embers ? -4675879 : (var1 == Ambience.I_b.Rain ? -5259050 : (var1 == Ambience.I_b.Leaves ? -1649992 : -3616032));
   }

   private int a(int var1) {
      com.duelsenjoyer.client.theme.ThemePreset var2 = this.b();
      if (!this.c()) {
         return -2556054;
      }

      return switch (var2) {
         case CozyAutumn -> var1 % 3 == 0 ? -20406 : -11414;
         default -> com.duelsenjoyer.client.util.FxTextureRenderer.a(-2556054, var2.primary, 0.5F);
         case Halloween -> var1 % 3 == 0 ? var2.secondary : -23494;
         case Summer -> var1 % 4 == 0 ? -4653190 : -1507446;
         case Dreamscape, Media -> var1 % 2 == 0 ? var2.primary : var2.secondary;
      };
   }

   private int e() {
      if (!this.c()) {
         return this.f_P.get().b();
      }

      com.duelsenjoyer.client.theme.ThemePreset var1 = this.b();

      return switch (var1) {
         case Summer -> com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.secondary, -6456, 0.45F);
         case Stardust -> com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.primary, var1.base, 0.6F);
         case Dreamscape -> com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.secondary, var1.primary, 0.35F);
         case Media -> com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.primary, var1.secondary, 0.25F);
         default -> com.duelsenjoyer.client.util.FxTextureRenderer.a(var1.primary, var1.base, 0.35F);
      };
   }

   private int b(Ambience.I_b var1) {
      short var2 = switch (var1) {
         case Theme, None -> 0;
         case Snow -> 2600;
         case Rain -> 3000;
         case Leaves -> 700;
         case Petals -> 950;
         case IceCrystals -> 1700;
         case NeonDust -> 950;
         case Bubbles -> 1300;
         case Embers -> 700;
         case Confetti -> 1000;
         case SunMotes -> 950;
         case Stardust -> 1500;
         case DreamOrbs -> 800;
      };
      float var3 = (float)Math.sqrt(this.f_w.get() / 64.0);
      return Math.min(5200, Math.round(var2 * var3 * this.f_v.get().floatValue()));
   }

   private static int a(Ambience.I_b var0, float var1, float var2) {
      return switch (var0) {
         case Snow -> var1 < 0.45F ? 0 : 1 + (int)(var2 * 2.999F);
         default -> 0;
         case Leaves -> (var1 < 0.36F ? 0 : (var1 < 0.6F ? 1 : (var1 < 0.86F ? 2 : 3))) | (var2 < 0.32F ? 4 : 0);
         case Petals -> var1 < 0.62F ? 0 : 1;
         case IceCrystals -> var1 < 0.64F ? 0 : (var1 < 0.9F ? 1 : 2);
         case NeonDust -> var1 < 0.82F ? 0 : 1;
         case Bubbles -> var1 < 0.6F ? 0 : (var1 < 0.84F ? 1 : 2);
         case Confetti -> var1 < 0.56F ? 0 : (var1 < 0.8F ? 1 : 2);
         case SunMotes -> var1 < 0.8F ? 0 : 1;
         case Stardust -> var1 < 0.88F ? 0 : 1;
         case DreamOrbs -> var1 < 0.8F ? 0 : 1;
      };
   }

   private static boolean a(Ambience.I_b var0, int var1) {
      return switch (var0) {
         case Snow -> true;
         default -> false;
         case Leaves, Petals -> true;
         case Confetti -> var1 != 2;
      };
   }

   private static boolean b(Ambience.I_b var0, int var1) {
      return switch (var0) {
         case Snow, Rain, Leaves, Petals, IceCrystals, Confetti, Stardust -> true;
         default -> false;
         case Bubbles -> var1 == 2;
      };
   }

   private float b(int var1) {
      float var2 = this.f_ai;
      return var1 == 0 ? Math.max(9.0F, var2 * 0.2F) : (var1 == 1 ? Math.max(16.0F, var2 * 0.48F) : var2);
   }

   private static float c(int var0) {
      return var0 == 0 ? -7.0F : (var0 == 1 ? -12.0F : -18.0F);
   }

   private static float d(int var0) {
      return var0 == 0 ? 14.0F : (var0 == 1 ? 26.0F : 40.0F);
   }

   @Override
   public void onActivate() {
      this.f_ag = 0;
      this.f_ay = 0;
      this.f_aF = 0;
      this.f_aL = 0;
      this.f_ah = Ambience.I_b.None;
      this.f_bg = 0L;
      this.f_aP = System.currentTimeMillis() + 4000L;
      this.f_aQ = -100000L;
      this.f_aU = -1L;
      this.f_aO = 0;

      for (int var1 = 0; var1 < 512; var1++) {
         this.f_aq[var1] = 9.0F;
      }
   }

   @Override
   public void onDeactivate() {
      this.f_ag = 0;
      this.f_ay = 0;
      this.f_aF = 0;
      this.f_aL = 0;
      this.f_aj = null;
      this.f_ak = null;
      a(this.f_bq);
      a(this.f_br);
      this.f_bq = null;
      this.f_br = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null && a(var2)) {
         Vec3 var3 = this.mc.gameRenderer.mainCamera().position();
         Ambience.I_b var4 = this.d();
         this.a(var4);
         this.a(var2, var3);
         float var5 = this.f_w.get().floatValue();
         int var6 = this.b(var4);
         boolean var7 = var2 != this.f_aj || this.f_ak == null || this.f_ak.distanceToSqr(var3) > 2304.0;
         this.f_aj = var2;
         this.f_ak = var3;
         if (var4 != this.f_ah || var5 != this.f_ai || var7) {
            this.f_ah = var4;
            this.f_ai = var5;
            this.f_ag = 0;
            this.f_aF = 0;
            this.f_aL = 0;
            if (var7) {
               this.f_ay = 0;
            }
         }

         int var8 = Math.min(var6 - this.f_ag, 260);

         for (int var9 = 0; var9 < var8; var9++) {
            this.a(this.f_ag++, var3, var2, false);
         }

         if (this.f_ag > var6) {
            this.f_ag = var6;
         }

         this.f_am++;

         for (int var15 = 0; var15 < this.f_ag; var15++) {
            float var10 = this.f_Y[var15];
            int var11 = var2.getHeight(Types.MOTION_BLOCKING, (int)Math.floor(this.f_R[var15]), (int)Math.floor(this.f_S[var15]));
            float var12;
            if (this.f_ad[var15] >= 2) {
               var12 = var11;
            } else if (var10 != 3.4028235E38F && !(var10 > var11) && !(var10 <= var11 - 1) && (var15 + this.f_am & 3) != 0) {
               var12 = var10;
            } else {
               var12 = this.a(var2, this.f_R[var15], this.f_S[var15], true);
            }

            if (this.f_af[var15] == 1 && Math.abs(var12 - this.f_T[var15]) > 0.45F) {
               this.f_af[var15] = 0;
               this.f_aa[var15] = 1.0F;
            }

            this.f_Y[var15] = var12;
         }

         int var16 = Math.min(this.f_ag, 900);

         for (int var17 = 0; var17 < var16; var17++) {
            if (this.f_al >= this.f_ag) {
               this.f_al = 0;
            }

            int var19 = this.f_al++;
            float var20 = this.a(var2, this.f_R[var19], this.f_T[var19], this.f_S[var19]);
            this.f_Z[var19] = this.f_Z[var19] + (var20 - this.f_Z[var19]) * 0.6F;
         }

         this.b(var2, var3);
         this.c(var2, var3);
         this.b(var3);
         long var18 = System.currentTimeMillis();
         if (this.f_aZ) {
            if (var18 >= this.f_aP) {
               this.a(var3, var2);
               double var21 = this.f_H.get() * 1000.0 * (this.c() && this.b() == com.duelsenjoyer.client.theme.ThemePreset.Halloween ? 1.8 : 1.0);
               this.f_aP = var18 + (long)(var21 * (0.35 + this.f_aM.nextDouble() * 1.3));
            }
         } else {
            this.f_aP = var18 + 3000L;
         }

         if (this.f_aU > 0L && var18 >= this.f_aU) {
            this.f_aU = -1L;
            float var22 = this.f_K.get().floatValue();
            if (this.f_J.get() && var22 > 0.0F) {
               this.mc.getSoundManager().play(SimpleSoundInstance.forLocalAmbience(SoundEvents.LIGHTNING_BOLT_THUNDER, this.f_aV, var22));
            }
         }

         try {
            this.a(var2, var3, var4, var18);
         } catch (Throwable var14) {
            com.duelsenjoyer.client.util.ErrorLogUtil.a("Ambience.sound", var14);
         }
      } else {
         this.f_aj = null;
         a(this.f_bq);
         a(this.f_br);
      }
   }

   private void a(ClientLevel var1, Vec3 var2) {
      long var3 = Math.floorMod(var1.getOverworldClockTime(), 24000L);
      float var5 = (float)Math.sin(var3 / 24000.0 * 3.141592653589793 * 2.0);
      this.f_bb = Math.max(0.34F, Math.min(1.0F, 0.62F + var5 * 1.6F));
      this.f_bc = var3 < 11500L
         ? 0.0F
         : (var3 < 13000L ? (float)(var3 - 11500L) / 1500.0F : (var3 < 22500L ? 1.0F : (var3 < 23500L ? (float)(23500L - var3) / 1000.0F : 0.0F)));
      this.f_bp.set(var2.x, var2.y, var2.z);
      int var6 = var1.getBrightness(LightLayer.SKY, this.f_bp);
      this.f_bd = this.f_bd + (var6 / 15.0F - this.f_bd) * 0.15F;
      int var7 = var1.getHeight(Types.MOTION_BLOCKING, this.f_bp.getX(), this.f_bp.getZ());
      this.f_bf = var7 > var2.y + 0.5;
      float var8 = var6 <= 0 && !(var2.y > var7 - 6.0) ? 0.0F : 1.0F;
      this.f_be = this.f_be + (var8 - this.f_be) * 0.08F;
   }

   private float a(ClientLevel var1, double var2, double var4, boolean var6) {
      int var7 = (int)Math.floor(var2);
      int var8 = (int)Math.floor(var4);
      int var9 = var1.getHeight(Types.MOTION_BLOCKING, var7, var8);
      if (var6 && var9 > var1.getMinY()) {
         this.f_bp.set(var7, var9 - 1, var8);
         BlockState var10 = var1.getBlockState(this.f_bp);
         float var11 = 0.0F;
         VoxelShape var12 = var10.getCollisionShape(var1, this.f_bp);
         if (!var12.isEmpty()) {
            var11 = (float)var12.max(Axis.Y);
         }

         FluidState var13 = var10.getFluidState();
         if (!var13.isEmpty()) {
            var11 = Math.max(var11, var13.getHeight(var1, this.f_bp));
         }

         return !(var11 <= 0.0F) && !(var11 > 1.0F) ? var9 - 1 + var11 : var9;
      } else {
         return var9;
      }
   }

   private float a(ClientLevel var1, double var2, double var4, double var6) {
      this.f_bp.set(var2, var4, var6);
      int var8 = var1.getBrightness(LightLayer.SKY, this.f_bp);
      int var9 = var1.getBrightness(LightLayer.BLOCK, this.f_bp);
      float var10 = Math.max(var8 / 15.0F * this.f_bb, var9 / 15.0F * 0.92F);
      var10 = var10 * var10 * (3.0F - 2.0F * var10) * 0.35F + var10 * 0.65F;
      return 0.14F + 0.86F * var10;
   }

   private void a(int var1, Vec3 var2, ClientLevel var3, boolean var4) {
      float var5 = this.f_aM.nextFloat();
      int var6 = var5 < 0.45F ? 0 : (var5 < 0.8F ? 1 : 2);
      this.f_ad[var1] = (byte)var6;
      float var7 = this.b(var6);
      this.f_R[var1] = var2.x + (this.f_aM.nextFloat() * 2.0F - 1.0F) * var7;
      this.f_S[var1] = var2.z + (this.f_aM.nextFloat() * 2.0F - 1.0F) * var7;
      float var8 = c(var6);
      float var9 = d(var6);
      this.f_T[var1] = var4 ? (float)var2.y + var9 - this.f_aM.nextFloat() * 3.0F : (float)(var2.y + var8 + this.f_aM.nextFloat() * (var9 - var8));
      this.f_X[var1] = this.f_aM.nextFloat();
      this.f_ae[var1] = (byte)a(this.f_ah, this.f_aM.nextFloat(), this.f_aM.nextFloat());
      this.f_af[var1] = 0;
      this.f_aa[var1] = 0.0F;
      this.f_ac[var1] = this.f_aM.nextFloat() * 6.2832F;
      this.f_U[var1] = 0.0F;
      this.f_V[var1] = 0.0F;
      this.f_W[var1] = 0.0F;
      this.f_Y[var1] = var3 != null ? this.a(var3, this.f_R[var1], this.f_S[var1], false) : 3.4028235E38F;
      this.f_Z[var1] = 0.14F + 0.86F * this.f_bb * Math.max(0.6F, this.f_bd);
   }

   private void b(ClientLevel var1, Vec3 var2) {
      int var3 = this.f_aY ? (int)Math.round(this.f_M.get()) : 0;

      while (this.f_ay < var3) {
         this.a(this.f_ay++, var2, var1);
      }

      if (this.f_ay > var3) {
         this.f_ay = var3;
      }

      for (int var4 = 0; var4 < this.f_ay; var4++) {
         double var5 = this.f_au[var4] - var2.x;
         double var7 = this.f_av[var4] - var2.z;
         if (var5 * var5 + var7 * var7 > 676.0) {
            this.a(var4, var2, var1);
         }

         this.f_ax[var4] = var1.getHeight(Types.MOTION_BLOCKING, (int)Math.floor(this.f_au[var4]), (int)Math.floor(this.f_av[var4]));
      }
   }

   private void a(int var1, Vec3 var2, ClientLevel var3) {
      double var4 = this.f_aM.nextDouble() * 3.141592653589793 * 2.0;
      double var6 = 3.0 + this.f_aM.nextDouble() * 20.0;
      this.f_au[var1] = var2.x + Math.cos(var4) * var6;
      this.f_av[var1] = var2.z + Math.sin(var4) * var6;
      int var8 = var3.getHeight(Types.MOTION_BLOCKING, (int)Math.floor(this.f_au[var1]), (int)Math.floor(this.f_av[var1]));
      this.f_ax[var1] = var8;
      this.f_aw[var1] = var8 + 0.4F + this.f_aM.nextFloat() * 2.6F;
   }

   private void c(ClientLevel var1, Vec3 var2) {
      int var3 = this.f_aW ? Math.round(44.0F * Math.min(1.0F, 0.5F + 0.5F * this.f_v.get().floatValue())) : 0;

      while (this.f_aF < var3) {
         this.b(this.f_aF++, var2, var1, true);
      }

      if (this.f_aF > var3) {
         this.f_aF = var3;
      }

      for (int var4 = 0; var4 < this.f_aF; var4++) {
         double var5 = this.f_az[var4] - var2.x;
         double var7 = this.f_aA[var4] - var2.z;
         if (this.f_aC[var4] >= this.f_aD[var4] || var5 * var5 + var7 * var7 > 1296.0) {
            this.b(var4, var2, var1, false);
         }
      }
   }

   private void b(int var1, Vec3 var2, ClientLevel var3, boolean var4) {
      double var5 = this.f_aM.nextDouble() * 3.141592653589793 * 2.0;
      double var7 = 4.0 + this.f_aM.nextDouble() * 26.0;
      this.f_az[var1] = var2.x + Math.cos(var5) * var7;
      this.f_aA[var1] = var2.z + Math.sin(var5) * var7;
      float var9 = var3.getHeight(Types.MOTION_BLOCKING, (int)Math.floor(this.f_az[var1]), (int)Math.floor(this.f_aA[var1]));
      this.f_aB[var1] = var9 + 0.5F + this.f_aM.nextFloat() * 0.9F;
      this.f_aD[var1] = 14.0F + this.f_aM.nextFloat() * 14.0F;
      this.f_aC[var1] = var4 ? this.f_aM.nextFloat() * this.f_aD[var1] * 0.6F : 0.0F;
      this.f_aE[var1] = 2.2F + this.f_aM.nextFloat() * 2.6F;
   }

   private void b(Vec3 var1) {
      int var2 = this.f_aX ? 9 : 0;

      while (this.f_aL < var2) {
         int var3 = this.f_aL++;
         double var4 = this.f_aM.nextDouble() * 3.141592653589793 * 2.0;
         double var6 = 42.0 + this.f_aM.nextDouble() * 40.0;
         if (var3 % 3 == 0) {
            this.f_aG[var3] = var1.x + Math.cos(var4) * var6;
            this.f_aH[var3] = var1.z + Math.sin(var4) * var6;
            this.f_aK[var3] = (float)var1.y + 16.0F + this.f_aM.nextFloat() * 22.0F;
         } else {
            int var8 = var3 - var3 % 3;
            this.f_aG[var3] = this.f_aG[var8] + (this.f_aM.nextFloat() - 0.5F) * 6.0F;
            this.f_aH[var3] = this.f_aH[var8] + (this.f_aM.nextFloat() - 0.5F) * 6.0F;
            this.f_aK[var3] = this.f_aK[var8] + (this.f_aM.nextFloat() - 0.5F) * 4.0F;
         }

         this.f_aI[var3] = 5.0F + this.f_aM.nextFloat() * 9.0F;
         this.f_aJ[var3] = this.f_aM.nextFloat() * 6.2832F;
      }

      if (this.f_aL > var2) {
         this.f_aL = var2;
      }

      for (int var9 = 0; var9 < this.f_aL; var9++) {
         double var10 = this.f_aG[var9] - var1.x;
         double var11 = this.f_aH[var9] - var1.z;
         if (var10 * var10 + var11 * var11 > 14400.0) {
            this.f_aL = Math.min(this.f_aL, var9);
            break;
         }
      }
   }

   private void a(Vec3 var1, ClientLevel var2) {
      double var3 = this.f_aM.nextDouble() * 3.141592653589793 * 2.0;
      double var5 = 60.0 + this.f_aM.nextDouble() * 100.0;
      double var7 = var1.x + Math.cos(var3) * var5;
      double var9 = var1.z + Math.sin(var3) * var5;
      double var11 = var2.getHeight(Types.MOTION_BLOCKING, (int)Math.floor(var7), (int)Math.floor(var9));
      double var13 = Math.max(var11 + 70.0, var1.y + 80.0);
      this.f_aO = 0;
      this.f_aR = var7;
      this.f_aS = var11;
      this.f_aT = var9;
      this.a(var7 + (this.f_aM.nextDouble() - 0.5) * 24.0, var13, var9 + (this.f_aM.nextDouble() - 0.5) * 24.0, var7, var11, var9, 1.0F, 0);
      long var15 = System.currentTimeMillis();
      this.f_aQ = var15;
      this.f_aU = var15 + 250L + (long)(var5 * 6.0);
      this.f_aV = 0.75F + this.f_aM.nextFloat() * 0.25F;
   }

   private void a(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14) {
      int var15 = var14 == 0 ? 22 : 9;
      float var16 = (float)Math.sqrt((var7 - var1) * (var7 - var1) + (var9 - var3) * (var9 - var3) + (var11 - var5) * (var11 - var5));
      float var17 = var16 / var15 * 0.9F;
      double var18 = var1;
      double var20 = var3;
      double var22 = var5;

      for (int var24 = 1; var24 <= var15; var24++) {
         float var25 = (float)var24 / var15;
         double var26 = var1 + (var7 - var1) * var25;
         double var28 = var3 + (var9 - var3) * var25;
         double var30 = var5 + (var11 - var5) * var25;
         if (var24 < var15) {
            var26 += (this.f_aM.nextFloat() - 0.5F) * 2.0F * var17;
            var28 += (this.f_aM.nextFloat() - 0.5F) * var17 * 0.6F;
            var30 += (this.f_aM.nextFloat() - 0.5F) * 2.0F * var17;
         }

         if (this.f_aO >= 420) {
            return;
         }

         int var32 = this.f_aO++ * 7;
         this.f_aN[var32] = var18;
         this.f_aN[var32 + 1] = var20;
         this.f_aN[var32 + 2] = var22;
         this.f_aN[var32 + 3] = var26;
         this.f_aN[var32 + 4] = var28;
         this.f_aN[var32 + 5] = var30;
         this.f_aN[var32 + 6] = var13 * (1.0F - var25 * 0.35F);
         if (var14 < 2 && var24 > 1 && var24 < var15 - 2 && this.f_aM.nextFloat() < (var14 == 0 ? 0.3F : 0.18F)) {
            float var33 = var16 * (var14 == 0 ? 0.32F : 0.4F) * (0.5F + this.f_aM.nextFloat() * 0.5F) * (1.0F - var25 * 0.5F);
            float var34 = (this.f_aM.nextFloat() - 0.5F) * 2.0F;
            float var35 = (this.f_aM.nextFloat() - 0.5F) * 2.0F;
            float var36 = (float)Math.sqrt(var34 * var34 + var35 * var35) + 1.0E-4F;
            this.a(
               var26, var28, var30, var26 + var34 / var36 * var33 * 0.7F, var28 - var33 * 0.75F, var30 + var35 / var36 * var33 * 0.7F, var13 * 0.45F, var14 + 1
            );
         }

         var18 = var26;
         var20 = var28;
         var22 = var30;
      }
   }

   private float t() {
      float var1 = (float)(System.currentTimeMillis() - this.f_aQ) / 1000.0F;
      if (!(var1 < 0.0F) && !(var1 > 1.2F)) {
         float var2 = Math.max(0.0F, 1.0F - var1 / 0.16F)
            + 0.7F * Math.max(0.0F, 1.0F - Math.abs(var1 - 0.26F) / 0.08F)
            + 0.45F * Math.max(0.0F, 1.0F - Math.abs(var1 - 0.5F) / 0.12F);
         return Math.min(1.0F, var2);
      } else {
         return 0.0F;
      }
   }

   private static void a(Ambience.I_a var0) {
      if (var0 != null) {
         var0.f_a = 0.0F;
      }
   }

   private Ambience.I_a a(Ambience.I_a var1, SoundEvent var2, float var3, float var4, long var5) {
      if (var3 > 0.002F && (var1 == null || var1.isStopped() || !this.mc.getSoundManager().isActive(var1)) && var5 >= this.f_bw) {
         if (var1 != null && !var1.isStopped()) {
            var1.f_a = 0.0F;
         }

         this.f_bw = var5 + 1500L;
         var1 = new Ambience.I_a(var2, var4);
         this.mc.getSoundManager().play(var1);
      }

      if (var1 != null) {
         var1.f_a = var3;
         var1.f_b = var4;
      }

      return var1;
   }

   private void a(ClientLevel var1, Vec3 var2, Ambience.I_b var3, long var4) {
      float var6 = this.f_F.get().floatValue() * this.f_be;
      if (!(var6 <= 0.001F) && var3 != Ambience.I_b.None) {
         float var7 = 0.35F + 0.65F * this.f_bd;
         boolean var8 = var3 == Ambience.I_b.Snow
            || var3 == Ambience.I_b.Leaves
            || var3 == Ambience.I_b.Petals
            || var3 == Ambience.I_b.IceCrystals
            || var3 == Ambience.I_b.Embers
            || var3 == Ambience.I_b.Rain
            || var3 == Ambience.I_b.Stardust;
         float var9 = this.a((float)var2.x, (float)var2.z, this.f_y.get());
         float var10 = Math.min(1.6F, this.v() * var9);
         float var11 = var8 ? var6 * (0.025F + 0.075F * var10) * var7 : 0.0F;
         this.f_bq = this.a(this.f_bq, SoundEvents.ELYTRA_FLYING, var11, 0.5F + 0.12F * Math.min(1.0F, var10), var4);
         SoundEvent var12 = var3 == Ambience.I_b.Bubbles ? SoundEvents.AMBIENT_UNDERWATER_LOOP : (var3 == Ambience.I_b.NeonDust ? SoundEvents.BEACON_AMBIENT : null);
         if (this.f_br != null && (var12 == null || !this.f_br.getIdentifier().equals(var12.location()))) {
            this.f_br.f_a = 0.0F;
            this.f_br = null;
         }

         if (var12 != null) {
            float var13 = (var3 == Ambience.I_b.Bubbles ? 0.32F : 0.07F) * var6 * var7;
            this.f_br = this.a(this.f_br, var12, var13, var3 == Ambience.I_b.Bubbles ? 1.0F : 0.5F, var4);
         }

         if (var3 == Ambience.I_b.Rain && var4 >= this.f_bt) {
            this.f_bt = var4 + 260L + this.f_aM.nextInt(320);
            if (this.f_bf) {
               this.a(SoundEvents.WEATHER_RAIN_ABOVE, SoundSource.WEATHER, var2, 4.0F, 0.12F * var6, 0.5F);
            } else {
               this.a(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, var2, 5.0F, 0.2F * var6, 0.85F + this.f_aM.nextFloat() * 0.15F);
            }
         }

         if (this.f_bx > 0 && var4 >= this.f_by) {
            this.f_bx--;
            this.f_bz = Math.max(0, Math.min(f_bA.length - 1, this.f_bz + (this.f_aM.nextBoolean() ? 1 : -1) * (1 + this.f_aM.nextInt(2))));
            this.f_by = var4 + 220L + this.f_aM.nextInt(200);
            this.a(SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.AMBIENT, var2, 6.0F, 0.11F * var6, f_bA[this.f_bz]);
         }

         if (var4 >= this.f_bs) {
            this.f_bs = var4 + 4000L + this.f_aM.nextInt(6000);
            boolean var14 = this.f_bc > 0.5F;
            switch (var3) {
               case Snow:
               case IceCrystals:
               case Stardust:
               case DreamOrbs:
                  if (this.f_aM.nextFloat() < (var3 == Ambience.I_b.Snow ? 0.45F : 0.7F)) {
                     this.f_bx = 2 + this.f_aM.nextInt(3);
                     this.f_bz = var3 == Ambience.I_b.IceCrystals ? 7 + this.f_aM.nextInt(3) : 4 + this.f_aM.nextInt(4);
                     this.f_by = var4;
                  }
               case Rain:
               default:
                  break;
               case Leaves:
                  this.a(SoundEvents.CAMPFIRE_CRACKLE, SoundSource.AMBIENT, var2, 7.0F, 0.35F * var6, 0.85F + this.f_aM.nextFloat() * 0.25F);
                  break;
               case Petals:
                  if (this.f_aM.nextFloat() < 0.4F) {
                     this.f_bx = 2 + this.f_aM.nextInt(2);
                     this.f_bz = 5 + this.f_aM.nextInt(3);
                     this.f_by = var4;
                  }
                  break;
               case NeonDust:
                  if (this.f_aM.nextFloat() < 0.5F) {
                     this.f_bx = 2 + this.f_aM.nextInt(2);
                     this.f_bz = 2 + this.f_aM.nextInt(3);
                     this.f_by = var4;
                  }
                  break;
               case Bubbles:
                  if (this.f_aM.nextFloat() < 0.4F) {
                     this.a(SoundEvents.AMBIENT_UNDERWATER_LOOP_ADDITIONS, 0.25F * var6, 1.0F);
                  } else {
                     this.a(SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.AMBIENT, var2, 4.0F, 0.15F * var6, 0.8F + this.f_aM.nextFloat() * 0.4F);
                  }
                  break;
               case Embers:
                  if (this.f_aM.nextBoolean()) {
                     this.a(SoundEvents.CAMPFIRE_CRACKLE, SoundSource.AMBIENT, var2, 7.0F, 0.35F * var6, 0.8F + this.f_aM.nextFloat() * 0.2F);
                  } else {
                     this.a(SoundEvents.FIRE_AMBIENT, SoundSource.AMBIENT, var2, 6.0F, 0.18F * var6, 0.7F + this.f_aM.nextFloat() * 0.2F);
                  }
                  break;
               case Confetti:
                  if (this.f_aM.nextFloat() < 0.65F) {
                     this.a(SoundEvents.FIREWORK_ROCKET_TWINKLE_FAR, 0.3F * var6, 0.9F + this.f_aM.nextFloat() * 0.2F);
                  } else {
                     this.a(SoundEvents.FIREWORK_ROCKET_LARGE_BLAST_FAR, 0.22F * var6, 0.9F + this.f_aM.nextFloat() * 0.15F);
                  }
                  break;
               case SunMotes:
                  if (!var14) {
                     this.a(SoundEvents.DRY_GRASS, SoundSource.AMBIENT, var2, 6.0F, 0.35F * var6, 0.9F + this.f_aM.nextFloat() * 0.2F);
                  }
            }
         }

         if (var4 >= this.f_bu) {
            this.f_bu = var4 + 3000L + this.f_aM.nextInt(5000);
            if (this.f_ay > 0 && this.f_bc > 0.5F) {
               this.a(SoundEvents.FIREFLY_BUSH_IDLE, SoundSource.AMBIENT, var2, 6.0F, 0.5F * var6, 0.9F + this.f_aM.nextFloat() * 0.2F);
            } else if (this.f_aL > 0 && this.f_aM.nextFloat() < 0.3F) {
               this.a(SoundEvents.BAT_AMBIENT, SoundSource.AMBIENT, var2, 12.0F, 0.05F * var6, 0.8F + this.f_aM.nextFloat() * 0.2F);
            }
         }
      } else {
         a(this.f_bq);
         a(this.f_br);
      }
   }

   private void a(SoundEvent var1, SoundSource var2, Vec3 var3, float var4, float var5, float var6) {
      if (!(var5 <= 0.001F)) {
         double var7 = this.f_aM.nextDouble() * 3.141592653589793 * 2.0;
         double var9 = var4 * (0.5 + this.f_aM.nextDouble() * 0.6);
         this.mc
            .getSoundManager()
            .play(
               new SimpleSoundInstance(
                  var1,
                  var2,
                  var5,
                  var6,
                  SoundInstance.createUnseededRandom(),
                  var3.x + Math.cos(var7) * var9,
                  var3.y - 1.0 + this.f_aM.nextDouble() * 2.0,
                  var3.z + Math.sin(var7) * var9
               )
            );
      }
   }

   private void a(SoundEvent var1, float var2, float var3) {
      if (var2 > 0.001F) {
         this.mc.getSoundManager().play(SimpleSoundInstance.forLocalAmbience(var1, var3, var2));
      }
   }

   private void a(double var1, double var3, double var5) {
      float var7 = this.f_F.get().floatValue() * this.f_be;
      long var8 = System.currentTimeMillis();
      if (!(var7 <= 0.001F) && var8 >= this.f_bv) {
         this.f_bv = var8 + 600L + this.f_aM.nextInt(900);
         SoundEvent var10 = this.f_ah == Ambience.I_b.Leaves ? SoundEvents.LEAF_LITTER_STEP : SoundEvents.CHERRY_LEAVES_STEP;
         this.mc
            .getSoundManager()
            .play(
               new SimpleSoundInstance(
                  var10, SoundSource.AMBIENT, 0.12F * var7, 1.2F + this.f_aM.nextFloat() * 0.3F, SoundInstance.createUnseededRandom(), var1, var3, var5
               )
            );
      }
   }

   private static Identifier u() {
      if (!f_bD) {
         f_bD = true;
         Thread var0 = new Thread(() -> {
            try {
               f_bB = com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.BlockPlaceUtil.a(), 2048, 1024, 6);
            } catch (Throwable var1x) {
               com.duelsenjoyer.client.util.ErrorLogUtil.a("AmbienceArt.build", var1x);
            }
         }, "DuelsEnjoyer-AmbienceArt");
         var0.setDaemon(true);
         var0.setPriority(1);
         var0.start();
      }

      NativeImage[] var1 = f_bB;
      if (var1 != null) {
         f_bB = null;
         f_bC = com.duelsenjoyer.client.util.FxTextureRenderer.a("fx/ambience", var1, false);
      }

      return f_bC;
   }

   public static void a(Vec3 var0) {
      Ambience var1 = f_m;
      if (var1 != null && var1.isActive() && var1.mc.level != null && a(var1.mc.level)) {
         var1.c(var0);
      }
   }

   public static boolean a() {
      Ambience var0 = f_m;
      return var0 != null && var0.isActive() && var0.f_E.get() && var0.f_ah != Ambience.I_b.None && var0.f_aj != null;
   }

   private static boolean a(ClientLevel var0) {
      return var0.dimensionType().hasSkyLight() && !var0.dimensionType().hasCeiling();
   }

   private void c(Vec3 var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_bg == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_bg) / 1.0E9F);
      this.f_bg = var2;
      this.f_bh = (this.f_bh + var4) % 36000.0F;
      Identifier var5 = u();
      Camera var6 = this.mc.gameRenderer.mainCamera();
      double var7 = Math.toRadians(var6.yRot());
      double var9 = Math.toRadians(var6.xRot());
      this.f_bE = (float)(-Math.cos(var7));
      this.f_bF = 0.0F;
      this.f_bG = (float)(-Math.sin(var7));
      this.f_bK = (float)(-Math.sin(var7) * Math.cos(var9));
      this.f_bL = (float)(-Math.sin(var9));
      this.f_bM = (float)(Math.cos(var7) * Math.cos(var9));
      this.f_bH = this.f_bF * this.f_bM - this.f_bG * this.f_bL;
      this.f_bI = this.f_bG * this.f_bK - this.f_bE * this.f_bM;
      this.f_bJ = this.f_bE * this.f_bL - this.f_bF * this.f_bK;
      float var11 = 0.35F + 0.6F * (float)Math.sin(this.f_bh * 0.013F) + 0.25F * (float)Math.sin(this.f_bh * 0.037F + 1.0F);
      this.f_bi = (float)Math.cos(var11);
      this.f_bj = (float)Math.sin(var11);
      this.a(var4, var1);
      if (var5 != null && !(this.f_be < 0.02F)) {
         Ambience.I_b var12 = this.f_ah;
         com.duelsenjoyer.client.util.FxTextureRenderer.a();
         this.e(var1);
         this.a(var12, var1, false);
         this.d(var1);
         this.f(var1);
         com.duelsenjoyer.client.util.FxTextureRenderer.a(var5, 0, true);
         com.duelsenjoyer.client.util.FxTextureRenderer.a();
         this.a(var12, var1, true);
         this.g(var1);
         this.h(var1);
         com.duelsenjoyer.client.util.FxTextureRenderer.a(var5, 1, true);
      }
   }

   private float v() {
      float var1 = this.f_x.get().floatValue();
      if (!this.f_y.get()) {
         return var1;
      }

      float var2 = this.f_bh;
      float var3 = 0.5F + 0.5F * (float)(Math.sin(var2 * 0.21) * 0.6 + Math.sin(var2 * 0.53 + 1.3) * 0.3 + Math.sin(var2 * 1.27 + 0.4) * 0.1);
      return var1 * (0.55F + 0.9F * var3 * var3);
   }

   private float a(double var1, double var3, boolean var5) {
      if (!var5) {
         return 1.0F;
      }

      float var6 = this.f_bh;
      double var7 = var1 * this.f_bi + var3 * this.f_bj;
      float var9 = 0.5F
         + 0.5F
            * (float)Math.sin(
               var7 * 0.10999999940395355
                  - var6 * 1.25F
                  + Math.sin(var3 * 0.07000000029802322 - var1 * 0.029999999329447746 + var6 * 0.21F) * 1.600000023841858
            );
      return 0.55F + 0.9F * var9 * var9 * var9;
   }

   private void a(float var1, Vec3 var2) {
      Ambience.I_b var3 = this.f_ah;
      float var4 = this.v();
      float var5 = this.f_bh;
      boolean var6 = this.f_y.get();
      boolean var7 = this.f_A.get();
      float var8 = this.f_B.get().floatValue();
      ClientLevel var9 = this.f_aj;

      for (int var10 = 0; var10 < this.f_ag; var10++) {
         float var11 = this.f_X[var10];
         byte var12 = this.f_ae[var10];
         float var13 = this.a(this.f_R[var10], this.f_S[var10], var6);
         float var14 = var4 * var13;
         float var15 = this.f_bi * var14;
         float var16 = this.f_bj * var14;
         if (this.f_af[var10] == 1) {
            this.f_aa[var10] = this.f_aa[var10] + var1;
            if (var14 > 0.7F && var3 != Ambience.I_b.Snow) {
               float var17 = (var14 - 0.7F) * 0.35F * (0.5F + var11);
               this.f_R[var10] = this.f_R[var10] + var15 * var17 * var1;
               this.f_S[var10] = this.f_S[var10] + var16 * var17 * var1;
            }

            float var41 = var3 == Ambience.I_b.Snow ? var8 * 0.4F : var8;
            if (this.f_aa[var10] > var41 + 1.6F || !this.a(var10, var2)) {
               this.a(var10, var2, var9, true);
            }
         } else {
            this.f_aa[var10] = this.f_aa[var10] + var1;
            float var42 = 0.75F + var11 * 0.5F;
            float var22 = 0.0F;
            float var23 = 0.0F;
            float var24 = 0.0F;
            float var18;
            float var19;
            float var20;
            float var21;
            switch (var3) {
               case Snow:
                  var18 = var15 * 1.5F;
                  var19 = -1.15F * var42 + Math.max(0.0F, var13 - 1.0F) * var4 * 0.5F;
                  var20 = var16 * 1.5F;
                  var21 = 1.3F;
                  var22 = (float)Math.sin(var5 * (0.6F + var11) + var11 * 40.0F) * 0.5F;
                  var24 = (float)Math.cos(var5 * (0.5F + var11 * 0.8F) + var11 * 23.0F) * 0.42F;
                  break;
               case Rain:
                  var18 = var15 * 3.4F;
                  var19 = -13.5F * var42;
                  var20 = var16 * 3.4F;
                  var21 = 6.0F;
                  break;
               case Leaves:
                  boolean var45 = (var12 & 4) != 0;
                  this.f_ac[var10] = this.f_ac[var10] + var1 * 0.25F * (var11 - 0.5F);
                  float var47 = (float)Math.cos(this.f_ac[var10]);
                  float var49 = (float)Math.sin(this.f_ac[var10]);
                  var18 = var15 * 2.0F;
                  var20 = var16 * 2.0F;
                  var21 = 1.1F;
                  if (var45) {
                     var19 = -1.9F * var42;
                     float var28 = this.a(var10, var5);
                     float var29 = 0.55F + 0.45F * (float)Math.sin(2.0F * var28);
                     var22 = var47 * var29;
                     var24 = var49 * var29;
                  } else {
                     float var51 = 1.7F + var11 * 1.0F;
                     float var53 = var5 * var51 + var11 * 40.0F;
                     float var30 = (float)Math.cos(var53) * 0.55F * var51;
                     float var31 = (float)Math.sin(var53);
                     var19 = -1.05F * var42;
                     var22 = var47 * var30;
                     var24 = var49 * var30;
                     var23 = 0.75F * (var31 * var31 - 0.5F) * var42;
                  }

                  var19 += Math.max(0.0F, var13 - 1.0F) * var4 * 1.1F;
                  break;
               case Petals:
                  float var44 = (1.2F + var11 * 1.0F) * (var11 > 0.5F ? 1.0F : -1.0F);
                  float var26 = 0.35F + var11 * 0.4F;
                  float var27 = var5 * var44 + var11 * 30.0F;
                  var18 = var15 * 1.9F;
                  var19 = -0.85F * var42 + Math.max(0.0F, var13 - 1.0F) * var4 * 0.9F;
                  var20 = var16 * 1.9F;
                  var21 = 1.2F;
                  var22 = -((float)Math.sin(var27)) * var26 * var44;
                  var24 = (float)Math.cos(var27) * var26 * var44;
                  var23 = (float)Math.sin(var27 * 2.0F) * 0.18F;
                  break;
               case IceCrystals:
                  var18 = var15 * 0.9F;
                  var19 = -0.22F * var42;
                  var20 = var16 * 0.9F;
                  var21 = 0.9F;
                  var22 = (float)Math.sin(var5 * (0.3F + var11 * 0.4F) + var11 * 23.0F) * 0.3F;
                  var24 = (float)Math.cos(var5 * (0.28F + var11 * 0.5F) + var11 * 13.0F) * 0.3F;
                  break;
               case NeonDust:
                  var18 = (float)Math.sin(this.f_S[var10] * 0.07999999821186066 + var5 * 0.3F) * 0.6F + var15 * 0.8F;
                  var19 = 0.12F * var42 + (float)Math.sin(var5 * 0.6F + var11 * 9.0F) * 0.12F;
                  var20 = (float)Math.cos(this.f_R[var10] * 0.07999999821186066 - var5 * 0.25F) * 0.6F + var16 * 0.8F;
                  var21 = 1.2F;
                  break;
               case Bubbles:
                  if (var12 == 1) {
                     var18 = var15 * 0.25F;
                     var19 = 0.9F * var42;
                     var20 = var16 * 0.25F;
                     var22 = (float)Math.sin(var5 * (3.2F + var11) + var11 * 19.0F) * 0.3F;
                     var24 = (float)Math.cos(var5 * (2.7F + var11) + var11 * 11.0F) * 0.3F;
                  } else if (var12 == 2) {
                     var18 = var15 * 0.3F;
                     var19 = -0.22F * var42;
                     var20 = var16 * 0.3F;
                  } else {
                     var18 = (float)Math.sin(this.f_S[var10] * 0.09000000357627869 + var5 * 0.2F) * 0.35F + var15 * 0.3F;
                     var19 = (float)Math.sin(this.f_R[var10] * 0.07000000029802322 + var5 * 0.17F + var11 * 4.0F) * 0.15F;
                     var20 = (float)Math.cos(this.f_R[var10] * 0.07999999821186066 - var5 * 0.18F) * 0.35F + var16 * 0.3F;
                  }

                  var21 = 1.0F;
                  break;
               case Embers:
                  var18 = var15 * 1.2F;
                  var19 = 1.3F * var42;
                  var20 = var16 * 1.2F;
                  var21 = 2.0F;
                  var22 = (float)Math.sin(var5 * (1.6F + var11 * 2.0F) + var11 * 13.0F) * 0.6F;
                  var23 = (float)Math.sin(var5 * 2.3F + var11 * 7.0F) * 0.35F;
                  var24 = (float)Math.cos(var5 * (1.4F + var11 * 1.5F) + var11 * 29.0F) * 0.6F;
                  break;
               case Confetti:
                  boolean var25 = var12 == 2;
                  var18 = var15 * 1.3F;
                  var19 = (var25 ? -0.35F : -1.0F) * var42;
                  var20 = var16 * 1.3F;
                  var21 = 1.5F;
                  var22 = (float)Math.sin(var5 * (2.0F + var11) + var11 * 9.0F) * 0.5F;
                  var24 = (float)Math.cos(var5 * (1.7F + var11) + var11 * 5.0F) * 0.5F;
                  break;
               case SunMotes:
                  var18 = var15 * 0.8F;
                  var19 = (var12 == 1 ? 0.12F : 0.2F) * var42;
                  var20 = var16 * 0.8F;
                  var21 = 0.8F;
                  var22 = (float)Math.sin(var5 * (0.5F + var11 * 0.6F) + var11 * 37.0F) * 0.4F;
                  var23 = (float)Math.sin(var5 * (0.7F + var11) + var11 * 13.0F) * 0.25F;
                  var24 = (float)Math.cos(var5 * (0.45F + var11 * 0.5F) + var11 * 21.0F) * 0.4F;
                  break;
               case Stardust:
                  var18 = var15 * 0.7F;
                  var19 = -0.5F * var42;
                  var20 = var16 * 0.7F;
                  var21 = 1.0F;
                  var22 = (float)Math.sin(var5 * (0.4F + var11 * 0.5F) + var11 * 29.0F) * 0.35F;
                  var24 = (float)Math.cos(var5 * (0.35F + var11 * 0.6F) + var11 * 17.0F) * 0.35F;
                  break;
               case DreamOrbs:
                  var18 = var15 * 0.5F + (float)Math.sin(var5 * (0.25F + var11 * 0.3F) + var11 * 23.0F) * 0.3F;
                  var19 = (var12 == 1 ? 0.12F : 0.22F) * var42 + (float)Math.sin(var5 * (0.5F + var11 * 0.4F) + var11 * 7.0F) * 0.15F;
                  var20 = var16 * 0.5F + (float)Math.cos(var5 * (0.22F + var11 * 0.3F) + var11 * 31.0F) * 0.3F;
                  var21 = 0.7F;
                  break;
               default:
                  var18 = 0.0F;
                  var19 = 0.0F;
                  var20 = 0.0F;
                  var21 = 1.0F;
            }

            float var46 = Math.min(1.0F, var21 * var1);
            this.f_U[var10] = this.f_U[var10] + (var18 - this.f_U[var10]) * var46;
            this.f_V[var10] = this.f_V[var10] + (var19 - this.f_V[var10]) * var46;
            this.f_W[var10] = this.f_W[var10] + (var20 - this.f_W[var10]) * var46;
            this.f_R[var10] = this.f_R[var10] + (this.f_U[var10] + var22) * var1;
            this.f_T[var10] = this.f_T[var10] + (this.f_V[var10] + var23) * var1;
            this.f_S[var10] = this.f_S[var10] + (this.f_W[var10] + var24) * var1;
            byte var48 = this.f_ad[var10];
            float var50 = this.b(var48);
            float var52 = (float)(this.f_R[var10] - var2.x);
            float var54 = (float)(this.f_S[var10] - var2.z);
            float var55 = (float)(this.f_T[var10] - var2.y);
            if (var52 > var50) {
               this.f_R[var10] = this.f_R[var10] - 2.0F * var50;
            } else if (var52 < -var50) {
               this.f_R[var10] = this.f_R[var10] + 2.0F * var50;
            }

            if (var54 > var50) {
               this.f_S[var10] = this.f_S[var10] - 2.0F * var50;
            } else if (var54 < -var50) {
               this.f_S[var10] = this.f_S[var10] + 2.0F * var50;
            }

            float var56 = c(var48);
            float var32 = d(var48);
            float var33 = this.f_Y[var10];
            boolean var34 = b(var3, var12);
            if (var34 && var33 != 3.4028235E38F && this.f_T[var10] <= var33 && this.f_T[var10] > var33 - 3.0F) {
               this.a(var10, var3, var12, var33, var2, var7, var9);
            } else if (var55 < var56) {
               if (var34) {
                  this.a(var10, var2, var9, true);
               } else {
                  this.f_T[var10] = this.f_T[var10] + (var32 - var56);
                  this.f_aa[var10] = 0.0F;
               }
            } else if (var55 > var32) {
               this.f_T[var10] = this.f_T[var10] - (var32 - var56);
               this.f_aa[var10] = 0.0F;
            }
         }
      }

      for (int var35 = 0; var35 < 512; var35++) {
         this.f_aq[var35] = this.f_aq[var35] + var1;
      }

      for (int var36 = 0; var36 < this.f_ay; var36++) {
         float var39 = var36 * 1.7F;
         this.f_au[var36] = this.f_au[var36] + ((float)Math.sin(var5 * 0.6F + var39) * 0.6F + (float)Math.sin(var5 * 1.7F + var39 * 2.3F) * 0.25F) * var1;
         this.f_av[var36] = this.f_av[var36]
            + ((float)Math.cos(var5 * 0.5F + var39 * 1.3F) * 0.6F + (float)Math.cos(var5 * 1.5F + var39 * 0.7F) * 0.25F) * var1;
         this.f_aw[var36] = this.f_aw[var36] + (float)Math.sin(var5 * 0.9F + var39 * 0.7F) * 0.3F * var1;
         float var40 = this.f_ax[var36];
         if (this.f_aw[var36] < var40 + 0.3F) {
            this.f_aw[var36] = var40 + 0.3F;
         } else if (this.f_aw[var36] > var40 + 4.0F) {
            this.f_aw[var36] = var40 + 4.0F;
         }
      }

      for (int var37 = 0; var37 < this.f_aF; var37++) {
         this.f_aC[var37] = this.f_aC[var37] + var1;
         this.f_az[var37] = this.f_az[var37] + this.f_bi * var4 * 0.35F * var1;
         this.f_aA[var37] = this.f_aA[var37] + this.f_bj * var4 * 0.35F * var1;
      }

      for (int var38 = 0; var38 < this.f_aL; var38++) {
         this.f_aJ[var38] = this.f_aJ[var38] + var1 * (0.45F + var38 % 3 * 0.08F) * (var38 % 2 == 0 ? 1.0F : -1.0F) * 6.0F / this.f_aI[var38];
      }
   }

   private boolean a(int var1, Vec3 var2) {
      float var3 = this.b(this.f_ad[var1]);
      return Math.abs(this.f_R[var1] - var2.x) < var3 && Math.abs(this.f_S[var1] - var2.z) < var3;
   }

   private void a(int var1, Ambience.I_b var2, int var3, float var4, Vec3 var5, boolean var6, ClientLevel var7) {
      if (var6 && a(var2, var3) && this.f_ad[var1] < 2) {
         if (var7 != null) {
            var4 = this.a(var7, this.f_R[var1], this.f_S[var1], true);
            this.f_Y[var1] = var4;
         }

         this.f_af[var1] = 1;
         this.f_ab[var1] = this.f_bh;
         this.f_aa[var1] = 0.0F;
         this.f_T[var1] = var4 + 0.012F + var1 % 5 * 0.004F;
         float var11 = (float)(this.f_R[var1] - var5.x);
         float var12 = (float)(this.f_S[var1] - var5.z);
         float var10 = (float)(this.f_T[var1] - var5.y);
         if ((var2 == Ambience.I_b.Leaves || var2 == Ambience.I_b.Petals) && var11 * var11 + var10 * var10 + var12 * var12 < 49.0F && this.f_aM.nextFloat() < 0.35F) {
            this.a(this.f_R[var1], this.f_T[var1], this.f_S[var1]);
         }
      } else {
         if (var2 == Ambience.I_b.Rain && this.f_C.get() && this.f_ad[var1] < 2) {
            float var8 = (float)(this.f_R[var1] - var5.x);
            float var9 = (float)(this.f_S[var1] - var5.z);
            if (var8 * var8 + var9 * var9 < 676.0F && this.f_aM.nextFloat() < 0.75F) {
               this.a(this.f_R[var1], var4, this.f_S[var1], var7);
            }
         }

         this.a(var1, var5, var7, true);
      }
   }

   private void a(double var1, float var3, double var4, ClientLevel var6) {
      int var7 = this.f_at;
      this.f_at = (this.f_at + 1) % 512;
      this.f_an[var7] = var1;
      this.f_ap[var7] = var3 + 0.02F;
      this.f_ao[var7] = var4;
      this.f_aq[var7] = 0.0F;
      this.f_ar[var7] = this.f_aM.nextFloat();
      boolean var8 = false;
      if (var6 != null) {
         this.f_bp.set(var1, var3 - 0.2F, var4);
         var8 = !var6.getFluidState(this.f_bp).isEmpty();
      }

      this.f_as[var7] = var8;
   }

   private float a(int var1, float var2) {
      float var3 = this.f_X[var1];
      return var2 * (3.5F + var3 * 4.0F) * (var3 > 0.5F ? 1.0F : -1.0F) + var3 * 50.0F;
   }

   private void a(int var1, float var2, float[] var3, float[] var4) {
      float var5 = this.f_X[var1];
      float var6 = this.f_ac[var1];
      float var7 = (float)Math.cos(var6);
      float var8 = (float)Math.sin(var6);
      float var9 = -var8;
      float var10 = var7;
      float var11;
      if ((this.f_ae[var1] & 4) != 0) {
         var11 = this.a(var1, var2);
      } else {
         float var12 = 1.7F + var5 * 1.0F;
         var11 = 0.85F * (float)Math.sin(var2 * var12 + var5 * 40.0F);
      }

      float var20 = (float)Math.cos(var11);
      float var13 = (float)Math.sin(var11);
      float var14 = var20 * var7;
      float var15 = var13;
      float var16 = var20 * var8;
      float var17 = var5 * 6.0F + var2 * 0.35F * (var5 - 0.5F);
      float var18 = (float)Math.cos(var17);
      float var19 = (float)Math.sin(var17);
      var3[0] = var18 * var14 + var19 * var9;
      var3[1] = var18 * var15;
      var3[2] = var18 * var16 + var19 * var10;
      var4[0] = -var19 * var14 + var18 * var9;
      var4[1] = -var19 * var15;
      var4[2] = -var19 * var16 + var18 * var10;
   }

   private void a(int var1, float var2, float var3, float[] var4, float[] var5) {
      float var6 = this.f_X[var1];
      float var7 = var6 * 40.0F + var2 * 0.25F * (var6 - 0.5F);
      float var8 = var6 * 17.0F + var2 * 0.3F;
      float var9 = (float)Math.cos(var7);
      float var10 = 0.45F * (float)Math.sin(var8);
      float var11 = (float)Math.sin(var7);
      float var12 = (float)Math.sqrt(var9 * var9 + var10 * var10 + var11 * var11);
      var9 /= var12;
      var10 /= var12;
      var11 /= var12;
      float var13 = var2 * var3 * (var6 > 0.5F ? 1.0F : -1.0F) + var6 * 60.0F;
      float var14 = (float)Math.cos(var13);
      float var15 = (float)Math.sin(var13);
      float var16 = 1.0F - var14;
      var4[0] = var14 + var9 * var9 * var16;
      var4[1] = var11 * var15 + var9 * var10 * var16;
      var4[2] = -var10 * var15 + var9 * var11 * var16;
      var5[0] = var10 * var15 + var11 * var9 * var16;
      var5[1] = -var9 * var15 + var11 * var10 * var16;
      var5[2] = var14 + var11 * var11 * var16;
   }

   private void a(int var1, boolean var2, float var3, float[] var4, float[] var5) {
      float var6 = this.f_X[var1] * 37.0F;
      float var7 = (float)Math.cos(var6);
      float var8 = (float)Math.sin(var6);
      float var9 = Math.min(1.0F, this.f_aa[var1] / 0.3F);
      if (var9 >= 1.0F) {
         var4[0] = var7;
         var4[1] = 0.0F;
         var4[2] = var8;
         var5[0] = -var8;
         var5[1] = 0.0F;
         var5[2] = var7;
      } else {
         if (var2) {
            this.a(var1, this.f_ab[var1], this.f_bn, this.f_bo);
         } else {
            this.a(var1, this.f_ab[var1], var3, this.f_bn, this.f_bo);
         }

         var9 = var9 * var9 * (3.0F - 2.0F * var9);
         var4[0] = this.f_bn[0] + (var7 - this.f_bn[0]) * var9;
         var4[1] = this.f_bn[1] * (1.0F - var9);
         var4[2] = this.f_bn[2] + (var8 - this.f_bn[2]) * var9;
         var5[0] = this.f_bo[0] + (-var8 - this.f_bo[0]) * var9;
         var5[1] = this.f_bo[1] * (1.0F - var9);
         var5[2] = this.f_bo[2] + (var7 - this.f_bo[2]) * var9;
         a(var4);
         a(var5);
      }
   }

   private static void a(float[] var0) {
      float var1 = (float)Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      if (var1 > 1.0E-5F) {
         var0[0] /= var1;
         var0[1] /= var1;
         var0[2] /= var1;
      }
   }

   private static int a(int[] var0, float var1, int var2) {
      float var3 = var1 * (7.31F + var2) * 13.17F;
      var3 -= (float)Math.floor(var3);
      return var0[Math.min(var0.length - 1, (int)(var3 * var0.length))];
   }

   private void a(Ambience.I_b var1, Vec3 var2, boolean var3) {
      if (var1 != Ambience.I_b.None && this.f_ag != 0) {
         float var4 = this.f_z.get().floatValue();
         float var5 = this.f_bh;
         float var6 = this.f_be;
         float var7 = 1.0F + this.t() * this.f_I.get().floatValue() * 0.6F;
         float var8 = this.f_B.get().floatValue();
         boolean var9 = this.c();
         com.duelsenjoyer.client.theme.ThemePreset var10 = this.b();
         int var11 = var9 ? var10.primary : -13315175;
         int var12 = var9 ? var10.secondary : -5796870;
         float var13 = 1.0F - 0.65F * this.f_bc;

         for (int var14 = 0; var14 < this.f_ag; var14++) {
            boolean var15 = this.f_af[var14] == 1;
            if (var15 || !(this.f_T[var14] < this.f_Y[var14] - 0.02F)) {
               float var16 = (float)(this.f_R[var14] - var2.x);
               float var17 = (float)(this.f_T[var14] - var2.y);
               float var18 = (float)(this.f_S[var14] - var2.z);
               float var19 = var16 * this.f_bK + var17 * this.f_bL + var18 * this.f_bM;
               if (!(var19 < -1.5F)) {
                  float var20 = var16 * var16 + var17 * var17 + var18 * var18;
                  float var21 = (float)Math.sqrt(var20) + 1.0E-4F;
                  byte var22 = this.f_ad[var14];
                  float var23 = this.b(var22);
                  float var24 = Math.max(Math.abs(var16), Math.abs(var18)) / var23;
                  float var25 = c(var22);
                  float var26 = d(var22);
                  float var27 = Math.min(1.0F, (1.0F - var24) / 0.2F) * (1.0F - 0.45F * Math.min(1.0F, var21 / this.f_ai));
                  if (!var15) {
                     var27 *= Math.min(1.0F, (var26 - var17) / 3.0F) * Math.min(1.0F, (var17 - var25) / 3.0F) * Math.min(1.0F, this.f_aa[var14] / 0.7F);
                  } else {
                     float var28 = var1 == Ambience.I_b.Snow ? var8 * 0.4F : var8;
                     var27 *= 1.0F - Math.max(0.0F, Math.min(1.0F, (this.f_aa[var14] - var28) / 1.6F));
                  }

                  var27 *= var6;
                  if (!(var27 <= 0.02F)) {
                     float var45 = this.f_X[var14];
                     byte var29 = this.f_ae[var14];
                     float var30 = Math.min(1.2F, this.f_Z[var14] * var7);
                     float var31 = 0.7F + 0.3F * Math.min(1.0F, var30);
                     float var32 = 1.0F + var21 / 30.0F;
                     boolean var33 = var21 < 30.0F;
                     switch (var1) {
                        case Snow:
                           this.a(var14, var16, var17, var18, var21, var45, var29, var15, var27, var30, var4, var32, var3, var5);
                           break;
                        case Rain:
                           if (!var3 && !(var21 < 1.2F)) {
                              float var58 = 0.045F * Math.min(2.0F, var32);
                              float var76 = var16;
                              float var92 = var17;
                              float var103 = var18;
                              float var113 = var16 - this.f_U[var14] * var58;
                              float var119 = var17 - this.f_V[var14] * var58;
                              float var122 = var18 - this.f_W[var14] * var58;
                              int var124 = com.duelsenjoyer.client.util.FxTextureRenderer.a(b(-3613441, var30), 0.42F * var27 * Math.min(1.0F, (var21 - 1.2F) / 2.0F));
                              this.a(var76, var92, var103, var113, var119, var122, 0.028F * var4 * Math.min(2.4F, var32), 7, var124, var124);
                           }
                           break;
                        case Leaves:
                           if (!var3) {
                              int var57 = var29 & 3;
                              float var75 = 0.16F * var4 * (0.8F + 0.4F * var45) * Math.min(1.8F, var32);
                              int var91 = a(f_bN[var57], var45, 1);
                              int var102 = a(f_bO[var57], var45, 2);
                              if (var45 > 0.94F) {
                                 var91 = -6506438;
                              }

                              if (var33) {
                                 if (var15) {
                                    this.a(var14, true, 0.0F, this.f_bl, this.f_bm);
                                 } else {
                                    this.a(var14, var5, this.f_bl, this.f_bm);
                                 }

                                 this.a(
                                    var16, var17, var18, var21, this.f_bl, this.f_bm, var75 * 0.72F, var75, f_bW[var57], var91, var102, var30, var27, -1518936
                                 );
                              } else {
                                 float var112 = (float)Math.cos(var5 * (1.1F + var45) + var45 * 7.0F);
                                 int var118 = com.duelsenjoyer.client.util.FxTextureRenderer.a(
                                    b(com.duelsenjoyer.client.util.FxTextureRenderer.a(var91, var102, 0.5F), var30 * (0.75F + 0.25F * Math.abs(var112))), var27
                                 );
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var75 * 0.72F * (0.25F + 0.75F * Math.abs(var112)),
                                    var75,
                                    var45 * 6.0F + var5 * 0.4F * (var45 - 0.5F),
                                    f_bW[var57],
                                    var118
                                 );
                              }
                           }
                           break;
                        case Petals:
                           if (!var3) {
                              float var56 = 0.1F * var4 * (0.85F + 0.3F * var45) * Math.min(1.9F, var32);
                              int var74 = a(f_bP, var45, 3);
                              int var90 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var74, -2072422, 0.35F);
                              int var101 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var74, -1, 0.35F);
                              int var111 = var29 == 0 ? 12 : 13;
                              if (var33) {
                                 if (var15) {
                                    this.a(var14, false, 2.6F + var45 * 1.5F, this.f_bl, this.f_bm);
                                 } else {
                                    this.a(var14, var5, 2.6F + var45 * 1.5F, this.f_bl, this.f_bm);
                                 }

                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var21,
                                    this.f_bl,
                                    this.f_bm,
                                    var56 * 0.8F,
                                    var56,
                                    var111,
                                    var90,
                                    var101,
                                    Math.max(0.55F, var30),
                                    var27,
                                    -3850
                                 );
                              } else {
                                 float var117 = (float)Math.cos(var5 * (1.6F + var45 * 1.2F) + var45 * 9.0F);
                                 int var121 = com.duelsenjoyer.client.util.FxTextureRenderer.a(
                                    b(var74, Math.max(0.55F, var30) * (0.8F + 0.2F * Math.abs(var117))), 0.95F * var27
                                 );
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var56 * 0.8F * (0.2F + 0.8F * Math.abs(var117)),
                                    var56,
                                    var5 * (0.9F + var45 * 1.4F) + var45 * 20.0F,
                                    var111,
                                    var121
                                 );
                              }
                           }
                           break;
                        case IceCrystals:
                           if (var3) {
                              if (var29 != 0 && var33) {
                                 this.a(var14, var5, 1.2F + var45, this.f_bl, this.f_bm);
                                 float var55 = this.f_bl[1] * this.f_bm[2] - this.f_bl[2] * this.f_bm[1];
                                 float var73 = this.f_bl[2] * this.f_bm[0] - this.f_bl[0] * this.f_bm[2];
                                 float var89 = this.f_bl[0] * this.f_bm[1] - this.f_bl[1] * this.f_bm[0];
                                 float var100 = Math.abs((var55 * var16 + var73 * var17 + var89 * var18) / var21);
                                 float var110 = (float)Math.pow(var100, 18.0);
                                 float var116 = (var29 == 1 ? 0.05F : 0.06F) * var4 * Math.min(2.0F, var32);
                                 int var120 = com.duelsenjoyer.client.util.FxTextureRenderer.a(-1378561, var45 > 0.5F ? var11 : var12, 0.25F + 0.5F * var110);
                                 int var123 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var120, (0.35F + 0.65F * var100) * var27 * var31);
                                 int var42 = var29 == 1 ? 11 : 30;
                                 com.duelsenjoyer.client.util.FxTextureRenderer.a(
                                    var16,
                                    var17,
                                    var18,
                                    this.f_bm[0],
                                    this.f_bm[1],
                                    this.f_bm[2],
                                    this.f_bl[0],
                                    this.f_bl[1],
                                    this.f_bl[2],
                                    var29 == 1 ? var116 : var116 * 0.5F,
                                    var116,
                                    e(var42),
                                    f(var42),
                                    g(var42),
                                    h(var42),
                                    var123
                                 );
                                 if (var110 > 0.08F) {
                                    this.a(
                                       var16,
                                       var17,
                                       var18,
                                       var116 * 3.0F,
                                       var116 * 3.0F,
                                       var45 * 3.0F,
                                       3,
                                       com.duelsenjoyer.client.util.FxTextureRenderer.a(var120, var110 * var27 * var31)
                                    );
                                 }
                              } else {
                                 float var54 = (float)Math.pow(0.5 + 0.5 * Math.sin(var5 * (1.6F + var45 * 3.0F) + var45 * 90.0F), 6.0);
                                 float var72 = (0.014F + var45 * 0.016F) * var4 * Math.min(2.8F, var32);
                                 int var88 = var54 > 0.6F ? com.duelsenjoyer.client.util.FxTextureRenderer.a(-722177, var45 > 0.5F ? var11 : var12, 0.45F) : -1510145;
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var72 * (1.0F + 2.0F * var54),
                                    var72 * (1.0F + 2.0F * var54),
                                    var45 * 4.0F,
                                    var54 > 0.4F ? 3 : 2,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var88, (0.25F + 0.75F * var54) * var27 * var31)
                                 );
                              }
                           }
                           break;
                        case NeonDust:
                           if (var3) {
                              int var53 = var9 ? (var45 < 0.45F ? var10.primary : (var45 < 0.9F ? var10.secondary : -1)) : a(f_bU, var45, 8);
                              float var71 = 0.55F + 0.45F * (float)Math.sin(var5 * (1.3F + var45 * 1.7F) + var45 * 40.0F);
                              float var87 = (0.025F + var45 * 0.03F) * var4 * Math.min(2.6F, var32);
                              float var99 = var71 * var27 * var31;
                              if (var29 == 1 && var33) {
                                 float var109 = 0.9F;
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var16 - this.f_U[var14] * var109,
                                    var17 - this.f_V[var14] * var109,
                                    var18 - this.f_W[var14] * var109,
                                    var87 * 1.4F,
                                    7,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var53, var99 * 0.8F),
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var53, 0.0F)
                                 );
                              }

                              this.a(var16, var17, var18, var87 * 4.0F, var87 * 4.0F, 0.0F, 0, com.duelsenjoyer.client.util.FxTextureRenderer.a(var53, 0.25F * var99));
                              this.a(
                                 var16,
                                 var17,
                                 var18,
                                 var87,
                                 var87,
                                 0.0F,
                                 2,
                                 com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var53, -1, 0.35F), var99)
                              );
                           }
                           break;
                        case Bubbles:
                           float var52 = 0.5F + 0.5F * (float)Math.sin(var5 * 1.1F - (this.f_R[var14] + this.f_S[var14]) * 0.11999999731779099 + var45 * 2.0F);
                           if (var29 == 0) {
                              if (var3) {
                                 int var68 = var9
                                    ? (var45 > 0.7F ? var10.secondary : com.duelsenjoyer.client.util.FxTextureRenderer.a(var10.primary, a(f_bV, var45, 5), 0.4F))
                                    : a(f_bV, var45, 5);
                                 float var85 = 0.25F + 0.75F * var52 * var52;
                                 float var97 = (0.025F + var45 * 0.03F) * var4 * Math.min(2.6F, var32);
                                 this.a(var16, var17, var18, var97 * 3.5F, var97 * 3.5F, 0.0F, 0, com.duelsenjoyer.client.util.FxTextureRenderer.a(var68, 0.22F * var85 * var27));
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var97,
                                    var97,
                                    0.0F,
                                    2,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var68, -1, 0.4F), 0.9F * var85 * var27)
                                 );
                              }
                           } else if (var29 == 1) {
                              if (!var3) {
                                 float var69 = Math.max(0.0F, Math.min(1.0F, (var17 - var25) / (var26 - var25)));
                                 float var86 = (0.05F + var45 * 0.07F) * (1.0F + 0.35F * var69) * var4 * Math.min(2.0F, var32);
                                 float var98 = 1.0F + 0.1F * (float)Math.sin(var5 * (6.0F + var45 * 3.0F) + var45 * 20.0F);
                                 int var108 = b(var9 ? com.duelsenjoyer.client.util.FxTextureRenderer.a(-1639425, var10.primary, 0.25F) : -1639425, Math.max(0.6F, var30));
                                 this.a(var16, var17, var18, var86 * var98, var86 / var98, 0.0F, 5, com.duelsenjoyer.client.util.FxTextureRenderer.a(var108, 0.75F * var27));
                              }
                           } else if (!var3) {
                              float var70 = (0.012F + var45 * 0.015F) * var4 * Math.min(2.6F, var32);
                              this.a(
                                 var16, var17, var18, var70, var70, 0.0F, 1, com.duelsenjoyer.client.util.FxTextureRenderer.a(b(-2233360, Math.max(0.5F, var30)), 0.55F * var27)
                              );
                           }
                           break;
                        case Embers:
                           if (var3) {
                              float var51 = 0.55F
                                 + 0.45F
                                    * (float)Math.sin(var5 * (7.0F + var45 * 6.0F) + var45 * 50.0F)
                                    * (float)Math.sin(var5 * (3.1F + var45) + var45 * 9.0F);
                              float var67 = Math.max(0.0F, Math.min(1.0F, (var17 - var25) / (var26 - var25)));
                              int var84 = var67 < 0.5F
                                 ? com.duelsenjoyer.client.util.FxTextureRenderer.a(-5728, -30166, var67 * 2.0F)
                                 : com.duelsenjoyer.client.util.FxTextureRenderer.a(-30166, -5036514, (var67 - 0.5F) * 2.0F);
                              float var96 = (0.05F + var45 * 0.05F) * var4 * Math.min(2.5F, var32);
                              float var107 = var27 * var51 * (1.0F - 0.55F * var67);
                              this.a(var16, var17, var18, var96, var96 * 1.15F, 0.0F, 20, com.duelsenjoyer.client.util.FxTextureRenderer.a(var84, var107));
                              if (var33) {
                                 float var115 = 0.18F;
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var16 - this.f_U[var14] * var115,
                                    var17 - this.f_V[var14] * var115,
                                    var18 - this.f_W[var14] * var115,
                                    var96 * 0.8F,
                                    7,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var84, var107 * 0.5F),
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var84, 0.0F)
                                 );
                              }
                           }
                           break;
                        case Confetti:
                           if (var29 == 2) {
                              if (var3) {
                                 float var49 = (float)Math.pow(0.5 + 0.5 * Math.sin(var5 * (2.0F + var45 * 3.0F) + var45 * 70.0F), 4.0);
                                 float var65 = (0.05F + var45 * 0.05F) * var4 * Math.min(2.4F, var32) * (0.6F + 0.6F * var49);
                                 int var81 = var45 > 0.5F ? -8054 : -2344;
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var65 * 2.2F,
                                    var65 * 2.2F,
                                    var5 * 0.4F,
                                    3,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var81, (0.25F + 0.75F * var49) * var27 * var31)
                                 );
                              }
                           } else {
                              int var50 = var14 % 7 == 0 && var9 ? var10.primary : a(f_bQ, var45, 4);
                              boolean var66 = var45 > 0.66F;
                              if (!var3) {
                                 float var82 = (var29 == 0 ? 0.075F : 0.05F) * var4 * Math.min(2.0F, var32);
                                 int var94 = var29 == 0 ? 18 : 19;
                                 if (var33) {
                                    if (var15) {
                                       this.a(var14, false, 6.0F + var45 * 4.0F, this.f_bl, this.f_bm);
                                    } else {
                                       this.a(var14, var5, 6.0F + var45 * 4.0F, this.f_bl, this.f_bm);
                                    }

                                    float var104 = var29 == 0 ? var82 * 0.42F : var82;
                                    this.a(
                                       var16, var17, var18, var21, this.f_bl, this.f_bm, var104, var82, var94, var50, var50, Math.max(0.6F, var30), var27, -1
                                    );
                                 } else {
                                    float var105 = (float)Math.cos(var5 * (4.0F + var45 * 3.0F) + var45 * 11.0F);
                                    int var39 = com.duelsenjoyer.client.util.FxTextureRenderer.a(b(var50, Math.max(0.6F, var30) * (var105 > 0.0F ? 1.0F : 0.7F)), 0.97F * var27);
                                    this.a(
                                       var16,
                                       var17,
                                       var18,
                                       var82 * 0.42F,
                                       var82 * Math.max(0.08F, Math.abs(var105)),
                                       var5 * (2.0F + var45 * 3.0F) + var45 * 30.0F,
                                       var94,
                                       var39
                                    );
                                 }
                              } else if (var66 && var33 && !var15) {
                                 this.a(var14, var5, 6.0F + var45 * 4.0F, this.f_bl, this.f_bm);
                                 float var83 = this.f_bl[1] * this.f_bm[2] - this.f_bl[2] * this.f_bm[1];
                                 float var95 = this.f_bl[2] * this.f_bm[0] - this.f_bl[0] * this.f_bm[2];
                                 float var106 = this.f_bl[0] * this.f_bm[1] - this.f_bl[1] * this.f_bm[0];
                                 float var114 = Math.abs((var83 * var16 + var95 * var17 + var106 * var18) / var21);
                                 float var40 = (float)Math.pow(var114, 24.0);
                                 if (var40 > 0.05F) {
                                    float var41 = 0.12F * var4 * Math.min(2.0F, var32);
                                    this.a(
                                       var16,
                                       var17,
                                       var18,
                                       var41,
                                       var41,
                                       var45 * 3.0F,
                                       3,
                                       com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var50, -1, 0.6F), var40 * var27 * var31)
                                    );
                                 }
                              }
                           }
                           break;
                        case SunMotes:
                           if (var29 == 1) {
                              if (!var3) {
                                 float var47 = (float)Math.sin(var5 * (1.1F + var45) + var45 * 40.0F) * 0.35F;
                                 float var63 = 0.14F * var4 * Math.min(2.0F, var32);
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var63,
                                    var63,
                                    var47,
                                    23,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(b(-522, Math.max(0.5F, var30)), 0.85F * var27)
                                 );
                              }
                           } else if (var3) {
                              float var48 = 0.6F + 0.4F * (float)Math.sin(var5 * (1.5F + var45 * 2.0F) + var45 * 60.0F);
                              float var64 = (0.035F + var45 * 0.04F) * var4 * Math.min(2.5F, var32);
                              int var80 = a(f_bR, var45, 6);
                              float var93 = var27 * var48 * var13 * var31;
                              this.a(var16, var17, var18, var64 * 3.0F, var64 * 3.0F, 0.0F, 0, com.duelsenjoyer.client.util.FxTextureRenderer.a(var80, 0.3F * var93));
                              this.a(
                                 var16,
                                 var17,
                                 var18,
                                 var64,
                                 var64,
                                 var45 * 6.0F,
                                 29,
                                 com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var80, -1, 0.4F), 0.85F * var93)
                              );
                           }
                           break;
                        case Stardust:
                           if (var3) {
                              int var46 = var9 ? (var45 > 0.6F ? var10.primary : a(f_bS, var45, 7)) : a(f_bS, var45, 7);
                              if (var29 == 1) {
                                 float var60 = (float)Math.pow(Math.max(0.0, Math.sin(var5 * (0.9F + var45) + var45 * 50.0F)), 5.0);
                                 float var78 = (0.12F + var45 * 0.1F) * var4 * Math.min(2.5F, var32);
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var78 * (0.5F + 0.5F * var60),
                                    var78 * (0.5F + 0.5F * var60),
                                    var5 * 0.3F,
                                    3,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var46, (0.2F + 0.8F * var60) * var27 * var31)
                                 );
                              } else {
                                 float var61 = 0.5F + 0.5F * (float)Math.sin(var5 * (2.0F + var45 * 5.0F) + var45 * 80.0F);
                                 var61 *= var61;
                                 float var79 = (0.02F + var45 * 0.025F) * var4 * Math.min(2.5F, var32);
                                 float var37 = (0.3F + 0.7F * var61) * var27 * var31;
                                 this.a(var16, var17, var18, var79, var79, 0.0F, 2, com.duelsenjoyer.client.util.FxTextureRenderer.a(var46, var37));
                                 if (var33) {
                                    float var38 = 0.5F;
                                    this.a(
                                       var16,
                                       var17,
                                       var18,
                                       var16 - this.f_U[var14] * var38,
                                       var17 - this.f_V[var14] * var38,
                                       var18 - this.f_W[var14] * var38,
                                       var79 * 0.9F,
                                       7,
                                       com.duelsenjoyer.client.util.FxTextureRenderer.a(var46, var37 * 0.45F),
                                       com.duelsenjoyer.client.util.FxTextureRenderer.a(var46, 0.0F)
                                    );
                                 }
                              }
                           }
                           break;
                        case DreamOrbs:
                           if (var3) {
                              int var34 = var9 ? (var45 < 0.4F ? var10.primary : (var45 < 0.8F ? var10.secondary : a(f_bT, var45, 9))) : a(f_bT, var45, 9);
                              if (var29 == 1) {
                                 float var35 = 0.6F + 0.4F * (float)Math.sin(var5 * (0.5F + var45 * 0.4F) + var45 * 30.0F);
                                 float var36 = (0.16F + var45 * 0.2F) * var4 * Math.min(1.8F, var32);
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var36 * (0.92F + 0.08F * var35),
                                    var36 * (0.92F + 0.08F * var35),
                                    0.0F,
                                    27,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var34, 0.5F * var35 * var27 * var31)
                                 );
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var36 * 2.2F,
                                    var36 * 2.2F,
                                    0.0F,
                                    0,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var34, 0.12F * var35 * var27 * var31)
                                 );
                              } else {
                                 float var59 = (float)Math.pow(0.5 + 0.5 * Math.sin(var5 * (1.2F + var45 * 2.0F) + var45 * 70.0F), 3.0);
                                 float var77 = (0.05F + var45 * 0.06F) * var4 * Math.min(2.2F, var32);
                                 this.a(
                                    var16,
                                    var17,
                                    var18,
                                    var77 * (0.6F + 0.4F * var59),
                                    var77 * (0.6F + 0.4F * var59),
                                    var45 * 6.0F + var5 * 0.2F * (var45 - 0.5F),
                                    3,
                                    com.duelsenjoyer.client.util.FxTextureRenderer.a(var34, (0.2F + 0.8F * var59) * var27 * var31)
                                 );
                              }
                           }
                     }
                  }
               }
            }
         }
      }
   }

   private void a(
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      boolean var8,
      float var9,
      float var10,
      float var11,
      float var12,
      boolean var13,
      float var14
   ) {
      float var15 = Math.max(0.42F, var10);
      if (var13) {
         if (!var8 && var7 != 0 && !(var5 > 22.0F) && !(var5 < 1.5F)) {
            float var26 = (float)Math.pow(Math.max(0.0, Math.sin(var14 * (1.3F + var6 * 2.5F) + var6 * 90.0F)), 48.0);
            if (!(var26 < 0.03F)) {
               float var27 = (0.07F + var6 * 0.05F) * var11 * Math.min(2.0F, var12);
               this.a(
                  var2,
                  var3,
                  var4,
                  var27 * 2.4F,
                  var27 * 2.4F,
                  var6 * 3.0F,
                  3,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(-722689, var26 * var9 * 0.9F * Math.min(1.0F, var15))
               );
            }
         }
      } else {
         float var16 = (0.045F + var6 * 0.05F) * var11 * var12;
         int var17 = b(-722689, var15);
         if (var8) {
            com.duelsenjoyer.client.util.FxTextureRenderer.a(
               var2,
               var3,
               var4,
               1.0F,
               0.0F,
               0.0F,
               0.0F,
               0.0F,
               1.0F,
               var16 * 0.9F,
               var16 * 0.9F,
               e(1),
               f(1),
               g(1),
               h(1),
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var17, 0.8F * var9)
            );
         } else if (var5 < 2.6F) {
            float var28 = Math.max(0.0F, (var5 - 0.5F) / 2.1F);
            float var29 = var16 * (3.2F - 1.6F * var28);
            this.a(var2, var3, var4, var29, var29, 0.0F, 4, com.duelsenjoyer.client.util.FxTextureRenderer.a(var17, (0.16F + 0.2F * var28) * var9));
         } else if (var7 != 0 && var5 < 12.0F) {
            int var18 = var7 == 1 ? 8 : (var7 == 2 ? 9 : 10);
            float var19 = var16 * 1.5F;
            this.a(var1, var14, 0.9F + var6, this.f_bl, this.f_bm);
            float var20 = this.f_bl[0] * 0.55F + this.f_bE * 0.45F;
            float var21 = this.f_bl[1] * 0.55F + this.f_bF * 0.45F;
            float var22 = this.f_bl[2] * 0.55F + this.f_bG * 0.45F;
            float var23 = this.f_bm[0] * 0.55F + this.f_bH * 0.45F;
            float var24 = this.f_bm[1] * 0.55F + this.f_bI * 0.45F;
            float var25 = this.f_bm[2] * 0.55F + this.f_bJ * 0.45F;
            com.duelsenjoyer.client.util.FxTextureRenderer.a(
               var2,
               var3,
               var4,
               var20,
               var21,
               var22,
               var23,
               var24,
               var25,
               var19,
               var19,
               e(var18),
               f(var18),
               g(var18),
               h(var18),
               com.duelsenjoyer.client.util.FxTextureRenderer.a(var17, 0.95F * var9)
            );
         } else {
            this.a(var2, var3, var4, var16, var16, 0.0F, 1, com.duelsenjoyer.client.util.FxTextureRenderer.a(var17, 0.9F * var9));
         }
      }
   }

   private void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float[] var5,
      float[] var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      float var12,
      float var13,
      int var14
   ) {
      float var15 = var5[1] * var6[2] - var5[2] * var6[1];
      float var16 = var5[2] * var6[0] - var5[0] * var6[2];
      float var17 = var5[0] * var6[1] - var5[1] * var6[0];
      float var18 = -(var15 * var1 + var16 * var2 + var17 * var3) / var4;
      float var19 = var12 * (0.7F + 0.3F * Math.abs(var16)) * (0.82F + 0.18F * Math.abs(var18));
      if (var18 < 0.0F) {
         var10 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var10, var14, 0.28F);
         var11 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var11, var14, 0.28F);
         var19 *= 0.88F;
      }

      int var20 = com.duelsenjoyer.client.util.FxTextureRenderer.a(b(var10, var19), var13);
      int var21 = com.duelsenjoyer.client.util.FxTextureRenderer.a(b(var11, var19), var13);
      float var22 = var5[0] * var8;
      float var23 = var5[1] * var8;
      float var24 = var5[2] * var8;
      float var25 = var6[0] * var7;
      float var26 = var6[1] * var7;
      float var27 = var6[2] * var7;
      float[] var28 = com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var9];
      com.duelsenjoyer.client.util.FxTextureRenderer.a(
         var1 - var25 + var22,
         var2 - var26 + var23,
         var3 - var27 + var24,
         var28[0],
         var28[1],
         var21,
         var1 - var25 - var22,
         var2 - var26 - var23,
         var3 - var27 - var24,
         var28[0],
         var28[3],
         var20,
         var1 + var25 - var22,
         var2 + var26 - var23,
         var3 + var27 - var24,
         var28[2],
         var28[3],
         var20,
         var1 + var25 + var22,
         var2 + var26 + var23,
         var3 + var27 + var24,
         var28[2],
         var28[1],
         var21
      );
   }

   private static float e(int var0) {
      return com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var0][0];
   }

   private static float f(int var0) {
      return com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var0][1];
   }

   private static float g(int var0) {
      return com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var0][2];
   }

   private static float h(int var0) {
      return com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var0][3];
   }

   private void a(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = (float)Math.cos(var6);
      float var10 = (float)Math.sin(var6);
      float var11 = this.f_bE * var9 + this.f_bH * var10;
      float var12 = this.f_bF * var9 + this.f_bI * var10;
      float var13 = this.f_bG * var9 + this.f_bJ * var10;
      float var14 = this.f_bH * var9 - this.f_bE * var10;
      float var15 = this.f_bI * var9 - this.f_bF * var10;
      float var16 = this.f_bJ * var9 - this.f_bG * var10;
      float[] var17 = com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var7];
      com.duelsenjoyer.client.util.FxTextureRenderer.a(var1, var2, var3, var11, var12, var13, var14, var15, var16, var4, var5, var17[0], var17[1], var17[2], var17[3], var8);
   }

   private void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10) {
      float var11 = (var1 + var4) * 0.5F;
      float var12 = (var2 + var5) * 0.5F;
      float var13 = (var3 + var6) * 0.5F;
      float var14 = (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      if (!(var14 < 1.0E-4F)) {
         float[] var15 = this.f_bk;
         var15[0] = var11 / var14;
         var15[1] = var12 / var14;
         var15[2] = var13 / var14;
         float var16 = var4 - var1;
         float var17 = var5 - var2;
         float var18 = var6 - var3;
         float var19 = var17 * var15[2] - var18 * var15[1];
         float var20 = var18 * var15[0] - var16 * var15[2];
         float var21 = var16 * var15[1] - var17 * var15[0];
         float var22 = (float)Math.sqrt(var19 * var19 + var20 * var20 + var21 * var21);
         if (!(var22 < 1.0E-6F)) {
            float var23 = var7 * 0.5F / var22;
            var19 *= var23;
            var20 *= var23;
            var21 *= var23;
            float[] var24 = com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var8];
            com.duelsenjoyer.client.util.FxTextureRenderer.a(
               var1 - var19,
               var2 - var20,
               var3 - var21,
               var24[0],
               var24[3],
               var9,
               var1 + var19,
               var2 + var20,
               var3 + var21,
               var24[2],
               var24[3],
               var9,
               var4 + var19,
               var5 + var20,
               var6 + var21,
               var24[2],
               var24[1],
               var10,
               var4 - var19,
               var5 - var20,
               var6 - var21,
               var24[0],
               var24[1],
               var10
            );
         }
      }
   }

   private void d(Vec3 var1) {
      if (this.f_ah == Ambience.I_b.Rain) {
         float var2 = this.f_be;

         for (int var3 = 0; var3 < 512; var3++) {
            float var4 = this.f_aq[var3];
            boolean var5 = this.f_as[var3];
            float var6 = var5 ? 0.9F : 0.45F;
            if (!(var4 > var6)) {
               float var7 = var4 / var6;
               float var8 = (float)(this.f_an[var3] - var1.x);
               float var9 = (float)(this.f_ap[var3] - var1.y);
               float var10 = (float)(this.f_ao[var3] - var1.z);
               float var11 = this.f_bb;
               float var12 = var5 ? 0.05F + 0.42F * (float)Math.sqrt(var7) : 0.04F + 0.2F * (float)Math.sqrt(var7);
               int var13 = com.duelsenjoyer.client.util.FxTextureRenderer.a(b(-2693377, var11), (var5 ? 0.45F : 0.5F) * (1.0F - var7) * var2);
               float[] var14 = com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[6];
               com.duelsenjoyer.client.util.FxTextureRenderer.a(
                  var8, var9, var10, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, var12, var12, var14[0], var14[1], var14[2], var14[3], var13
               );
               if (!var5 && var4 < 0.32F) {
                  float var15 = this.f_ar[var3];

                  for (int var16 = 0; var16 < 3; var16++) {
                     float var17 = var15 * 40.0F + var16 * 2.094F;
                     float var18 = 0.35F * var4;
                     float var19 = 1.4F * var4 - 4.9F * var4 * var4;
                     if (!(var19 < 0.0F)) {
                        float var20 = (float)Math.cos(var17) * var18;
                        float var21 = (float)Math.sin(var17) * var18;
                        this.a(
                           var8 + var20,
                           var9 + var19,
                           var10 + var21,
                           0.012F,
                           0.018F,
                           0.0F,
                           1,
                           com.duelsenjoyer.client.util.FxTextureRenderer.a(b(-1642241, var11), 0.7F * (1.0F - var4 / 0.32F) * var2)
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private void e(Vec3 var1) {
      if (this.f_aF != 0) {
         float var2 = (float)Math.sqrt(this.f_bE * this.f_bE + this.f_bG * this.f_bG) + 1.0E-4F;
         float var3 = this.f_bE / var2;
         float var4 = this.f_bG / var2;
         float var5 = Math.max(0.3F, this.f_bb) * (1.0F + this.t() * this.f_I.get().floatValue() * 0.5F);

         for (int var6 = 0; var6 < this.f_aF; var6++) {
            float var7 = (float)(this.f_az[var6] - var1.x);
            float var8 = (float)(this.f_aB[var6] - var1.y);
            float var9 = (float)(this.f_aA[var6] - var1.z);
            float var10 = (float)Math.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
            float var11 = this.f_aC[var6] / this.f_aD[var6];
            float var12 = (float)Math.sin(3.141592653589793 * Math.min(1.0F, var11))
               * 0.15F
               * Math.min(1.0F, (var10 - 2.0F) / 5.0F)
               * Math.min(1.0F, (36.0F - var10) / 8.0F);
            if (!(var12 <= 0.005F)) {
               float var13 = this.f_aE[var6];
               int var14 = (var6 & 1) == 0 ? 21 : 22;
               float[] var15 = com.duelsenjoyer.client.util.BlockPlaceUtil.f_J[var14];
               com.duelsenjoyer.client.util.FxTextureRenderer.a(
                  var7,
                  var8,
                  var9,
                  var3,
                  0.0F,
                  var4,
                  0.0F,
                  1.0F,
                  0.0F,
                  var13,
                  var13 * 0.38F,
                  var15[0],
                  var15[1],
                  var15[2],
                  var15[3],
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(b(this.f_ba, var5), var12 * this.f_be)
               );
            }
         }
      }
   }

   private void f(Vec3 var1) {
      if (this.f_aL != 0) {
         float var2 = this.f_bh;

         for (int var3 = 0; var3 < this.f_aL; var3++) {
            float var4 = this.f_aJ[var3];
            float var5 = (float)(this.f_aG[var3] + Math.cos(var4) * this.f_aI[var3] - var1.x);
            float var6 = (float)(this.f_aH[var3] + Math.sin(var4) * this.f_aI[var3] - var1.z);
            float var7 = (float)(this.f_aK[var3] + Math.sin(var2 * 0.8F + var3) * 1.5 - var1.y);
            float var8 = var2 * (8.0F + var3 % 3) + var3 * 1.3F;
            float var9 = (float)Math.sin(var2 * 0.35F + var3 * 2.0F);
            int var10;
            if (var9 > 0.75F) {
               var10 = 1;
            } else {
               int var11 = (int)Math.floor(var8) & 3;
               var10 = var11 == 0 ? 0 : (var11 == 2 ? 2 : 1);
            }

            float var12 = 0.55F + var3 % 3 * 0.1F;
            this.a(
               var5, var7, var6, var12, var12, (float)Math.sin(var8 * 0.25F) * 0.15F, 24 + var10, com.duelsenjoyer.client.util.FxTextureRenderer.a(-15594214, 0.85F * this.f_be)
            );
         }
      }
   }

   private void g(Vec3 var1) {
      if (this.f_ay != 0) {
         float var2 = this.f_N.get() ? this.f_bc : 1.0F;
         if (!(var2 <= 0.01F)) {
            float var3 = this.f_z.get().floatValue();
            float var4 = this.f_bh;

            for (int var5 = 0; var5 < this.f_ay; var5++) {
               float var6 = (float)(this.f_au[var5] - var1.x);
               float var7 = (float)(this.f_aw[var5] - var1.y);
               float var8 = (float)(this.f_av[var5] - var1.z);
               float var9 = 0.35F + var5 % 7 * 0.05F;
               float var10 = var4 * var9 + var5 * 0.37F;
               var10 -= (float)Math.floor(var10);
               float var11 = var10 < 0.16F ? (float)Math.pow(Math.sin(3.141592653589793 * var10 / 0.1599999964237213), 2.0) : 0.0F;
               float var12 = var2 * (0.07F + 0.93F * var11) * this.f_be;
               int var13 = this.a(var5);
               this.a(var6, var7, var8, 0.45F * var3, 0.45F * var3, 0.0F, 0, com.duelsenjoyer.client.util.FxTextureRenderer.a(var13, 0.42F * var12));
               this.a(
                  var6,
                  var7,
                  var8,
                  0.06F * var3,
                  0.06F * var3,
                  0.0F,
                  2,
                  com.duelsenjoyer.client.util.FxTextureRenderer.a(com.duelsenjoyer.client.util.FxTextureRenderer.a(var13, -1, 0.6F), Math.min(1.0F, var12 + 0.1F * var2))
               );
            }
         }
      }
   }

   private void h(Vec3 var1) {
      float var2 = (float)(System.currentTimeMillis() - this.f_aQ) / 1000.0F;
      if (!(var2 < 0.0F) && !(var2 > 0.8F) && this.f_aO != 0) {
         float var3 = this.t();
         float var4 = Math.min(1.0F, 0.2F + var3) * (1.0F - var2 / 0.8F);
         double[] var5 = this.f_aN;

         for (int var6 = 0; var6 < this.f_aO; var6++) {
            int var7 = var6 * 7;
            float var8 = (float)(var5[var7] - var1.x);
            float var9 = (float)(var5[var7 + 1] - var1.y);
            float var10 = (float)(var5[var7 + 2] - var1.z);
            float var11 = (float)(var5[var7 + 3] - var1.x);
            float var12 = (float)(var5[var7 + 4] - var1.y);
            float var13 = (float)(var5[var7 + 5] - var1.z);
            float var14 = (float)var5[var7 + 6];
            int var15 = com.duelsenjoyer.client.util.FxTextureRenderer.a(-6506241, 0.35F * var4);
            int var16 = com.duelsenjoyer.client.util.FxTextureRenderer.a(-722689, var4);
            this.a(var8, var9, var10, var11, var12, var13, var14 * 6.0F, 28, var15, var15);
            this.a(var8, var9, var10, var11, var12, var13, var14 * 1.6F, 28, var16, var16);
         }

         float var17 = (float)(this.f_aR - var1.x);
         float var18 = (float)(this.f_aS - var1.y);
         float var19 = (float)(this.f_aT - var1.z);
         this.a(var17, var18 + 2.0F, var19, 14.0F, 9.0F, 0.0F, 0, com.duelsenjoyer.client.util.FxTextureRenderer.a(-4666113, 0.5F * var4));
      }
   }

   private static int b(int var0, float var1) {
      var1 = Math.max(0.0F, Math.min(1.0F, var1));
      return var0 & 0xFF000000 | Math.round((var0 >> 16 & 0xFF) * var1) << 16 | Math.round((var0 >> 8 & 0xFF) * var1) << 8 | Math.round((var0 & 0xFF) * var1);
   }

   public static Object a(EnvironmentAttribute<?> var0, Object var1) {
      Ambience var2 = f_m;
      if (var2 != null && var2.isActive() && var1 instanceof Integer var3 && var2.mc.level != null && a(var2.mc.level)) {
         int var4 = var3;
         if (var0 == EnvironmentAttributes.FOG_COLOR && var2.f_O.get()) {
            var4 = a(var4, var2.e(), var2.f_Q.get().floatValue());
         }

         float var5 = var2.t() * var2.f_I.get().floatValue();
         if (var5 > 0.001F
            && (
               var0 == EnvironmentAttributes.SKY_COLOR
                  || var0 == EnvironmentAttributes.FOG_COLOR
                  || var0 == EnvironmentAttributes.SKY_LIGHT_COLOR
                  || var0 == EnvironmentAttributes.CLOUD_COLOR
            )) {
            var4 = a(var4, -1511681, var5 * (var0 == EnvironmentAttributes.SKY_LIGHT_COLOR ? 0.6F : 0.85F));
         }

         return var4 == var3 ? var1 : var4;
      } else {
         return var1;
      }
   }

   private static int a(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var0 & 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static final class I_a extends AbstractTickableSoundInstance {
      float f_a;
      float f_b;

      I_a(SoundEvent var1, float var2) {
         super(var1, SoundSource.AMBIENT, SoundInstance.createUnseededRandom());
         this.looping = true;
         this.delay = 0;
         this.relative = true;
         this.attenuation = Attenuation.NONE;
         this.volume = 0.001F;
         this.pitch = var2;
         this.f_b = var2;
      }

      public void tick() {
         this.volume = this.volume + (this.f_a - this.volume) * 0.035F;
         this.pitch = this.pitch + (this.f_b - this.pitch) * 0.05F;
         if (this.f_a <= 0.0F && this.volume < 0.002F) {
            this.stop();
         }
      }
   }

   public enum I_b {
      Theme,
      None,
      Snow,
      Rain,
      Leaves,
      Petals,
      IceCrystals,
      NeonDust,
      Bubbles,
      Embers,
      Confetti,
      SunMotes,
      Stardust,
      DreamOrbs;
   }
}
