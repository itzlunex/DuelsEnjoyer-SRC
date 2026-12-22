package com.duelsenjoyer.client.module.render;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.joml.Matrix3x2fStack;

public final class HudModule extends com.duelsenjoyer.client.module.Module {
   public static final int f_m = 0;
   public static final int f_n = 1;
   public static final int f_o = 2;
   public static final int f_p = 3;
   public static final int f_q = 4;
   public static final int f_r = 5;
   public static final String[] f_s = new String[]{"Watermark", "Info", "Module List", "Armor", "Effects"};
   private static final String[] f_t = new String[]{"watermark", "info", "modules", "armor", "effects"};
   private static final double[][] f_u = new double[][]{{0.006, 0.01}, {0.006, 0.075}, {0.994, 0.01}, {0.994, 0.99}, {0.994, 0.86}};
   private static final String f_v = a(f_u);
   private static final double[][] f_w = new double[5][2];
   private static final int[][] f_x = new int[5][4];
   private static final String[] f_y = new String[]{"", "", " II", " III", " IV", " V", " VI", " VII", " VIII", " IX", " X"};
   private static final EquipmentSlot[] f_z = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private static final DateTimeFormatter f_A = DateTimeFormatter.ofPattern("HH:mm");
   private static final String f_B = FabricLoader.getInstance()
      .getModContainer("duelsenjoyer")
      .map(var0x -> var0x.getMetadata().getVersion().getFriendlyString())
      .orElse("1.0.0");
   private static final float f_C = 10.0F;
   private static final float f_D = 5.0F;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<String> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_K;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_L;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_N;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_O;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_P;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_R;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_S;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_T;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_U;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_V;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_W;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_X;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_Z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_aa;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ab;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_ac;
   private long f_ad;
   private float f_ae;
   private final float[] f_af = new float[5];
   private final float[] f_ag = new float[5];
   private final Map<com.duelsenjoyer.client.module.Module, HudModule.I_a> f_ah = new IdentityHashMap<>();
   private final List<HudModule.I_a> f_ai = new ArrayList<>();
   private final List<MobEffectInstance> f_aj = new ArrayList<>();
   private final Map<Holder<MobEffect>, Integer> f_ak = new HashMap<>();
   private final List<String> f_al = new ArrayList<>();
   private final List<String> f_am = new ArrayList<>();
   private final List<Integer> f_an = new ArrayList<>();
   private volatile double f_ao = -1.0;
   private volatile long f_ap;
   private volatile long f_aq;
   private double f_ar = 0.0 / 0.0;
   private double f_as;
   private float f_at;
   private float f_au;
   private final float[] f_av = new float[]{0.0F / 0.0F, 0.0F / 0.0F, 0.0F / 0.0F, 0.0F / 0.0F};
   private final float[] f_aw = new float[]{-1.0F, -1.0F, -1.0F, -1.0F};
   private float f_ax;
   private int f_ay = -1;
   private float f_az;
   private long f_aA = -1L;
   private String f_aB = "";
   private static final int f_aC = -10686310;
   private static final int f_aD = -11699;
   private static final int f_aE = -42390;
   private static ItemStack f_aF;

   public HudModule() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "hud",
         "Clean, minimal in-game HUD: watermark, stats, module list, armor and effects as glass cards. Drag every block in the HUD editor."
      );
      this.setActiveDirect();
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Watermark");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Info");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Module List");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.settings.createGroup("Armor");
      com.duelsenjoyer.client.setting.SettingGroup var6 = this.settings.createGroup("Effects");
      this.f_E = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder().name("scale").description("Size of the whole HUD in percent.").defaultValue(Integer.valueOf(100)).range(50, 200).sliderRange(60, 160).build()
      );
      this.f_F = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("background-opacity")
            .description("Opacity of the panels behind each block in percent (0 = text only).")
            .defaultValue(Integer.valueOf(70))
            .range(0, 100)
            .sliderRange(0, 100)
            .build()
      );
      this.f_G = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("text-shadow").description("Draws a soft shadow under every text.").defaultValue(true).build());
      this.f_H = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("animations").description("Smooth slide-ins and size changes. Off = everything snaps instantly.").defaultValue(true).build()
      );
      this.f_I = var1.add(new com.duelsenjoyer.client.setting.StringSetting.Builder().name("layout").description("Saved block positions. Change them in the HUD editor.").defaultValue(f_v).onChanged((java.util.function.Consumer<String>)HudModule::a).build());
      var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("editor-key")
            .description("Opens the drag-and-drop HUD editor.")
            .defaultValue(com.duelsenjoyer.client.util.Keybind.a())
            .onPress(() -> Minecraft.getInstance().gui.setScreen(new com.duelsenjoyer.client.gui.HudEditorScreen()))
            .build()
      );
      this.f_J = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("watermark").description("Client name with an animated accent gradient.").defaultValue(true).build());
      this.f_K = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("version").description("Shows the client version next to the name.").defaultValue(true).visible(() -> this.f_J.get()).build()
      );
      this.f_L = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("clock").description("Shows the current time in the watermark.").defaultValue(true).visible(() -> this.f_J.get()).build());
      this.f_M = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("info-panel").description("Panel with the stats below.").defaultValue(true).build());
      this.f_N = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("fps").description("Frames per second.").defaultValue(true).visible(() -> this.f_M.get()).build());
      this.f_O = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ping").description("Your latency to the server.").defaultValue(true).visible(() -> this.f_M.get()).build());
      this.f_P = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tps").description("Estimated server ticks per second (20 = no lag).").defaultValue(true).visible(() -> this.f_M.get()).build()
      );
      this.f_Q = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("speed").description("Your horizontal speed in blocks per second.").defaultValue(true).visible(() -> this.f_M.get()).build());
      this.f_R = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("direction").description("The direction you are facing and its axis.").defaultValue(true).visible(() -> this.f_M.get()).build()
      );
      this.f_S = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("coordinates").description("Your position.").defaultValue(true).visible(() -> this.f_M.get()).build());
      this.f_T = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("nether-coords")
            .description("Adds the matching Nether (or Overworld) coordinates.")
            .defaultValue(true)
            .visible(() -> this.f_M.get() && this.f_S.get())
            .build()
      );
      this.f_U = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("streamer-safe")
            .description("Masks all coordinates, so you can record or stream safely.")
            .defaultValue(false)
            .visible(() -> this.f_M.get() && this.f_S.get())
            .build()
      );
      this.f_V = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("combat-target")
            .description("Name, health and totem pops of the current Kill Aura / Silent Aim target (only while there is one).")
            .defaultValue(true)
            .visible(() -> this.f_M.get())
            .build()
      );
      this.f_W = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("module-list").description("Every enabled module, sorted by width, sliding in and out.").defaultValue(true).build());
      this.f_X = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-client-modules")
            .description("Hides theme, HUD and menu modules from the list.")
            .defaultValue(true)
            .visible(() -> this.f_W.get())
            .build()
      );
      this.f_Y = var5.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("armor").description("Your armor pieces with durability bars.").defaultValue(true).build());
      this.f_Z = var5.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("durability-percent")
            .description("Shows the durability in percent under each piece.")
            .defaultValue(false)
            .visible(() -> this.f_Y.get())
            .build()
      );
      this.f_aa = var5.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("totems").description("How many totems you carry.").defaultValue(true).visible(() -> this.f_Y.get()).build());
      this.f_ab = var6.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("effects").description("Active potion effects with their remaining time.").defaultValue(true).build());
      this.f_ac = var6.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("effect-bars")
            .description("A thin bar under each effect that drains with the time.")
            .defaultValue(true)
            .visible(() -> this.f_ab.get())
            .build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      a(this.f_I.get());
      this.d();
   }

   @Override
   public void onDeactivate() {
      this.d();
   }

   private void d() {
      this.f_ah.clear();
      this.f_ai.clear();
      this.f_aj.clear();
      this.f_ak.clear();
      this.f_ao = -1.0;
      this.f_ap = 0L;
      this.f_ar = 0.0 / 0.0;
      this.f_at = 0.0F;
      this.f_au = 0.0F;
      this.f_ad = 0L;
      Arrays.fill(this.f_av, 0.0F / 0.0F);
      Arrays.fill(this.f_aw, -1.0F);
      this.f_ay = -1;

      for (int var1 = 0; var1 < 5; var1++) {
         this.f_af[var1] = 0.0F;
         this.f_ag[var1] = 0.0F;
      }
   }

   private static String a(double[][] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < 5; var2++) {
         if (var2 > 0) {
            var1.append(';');
         }

         var1.append(f_t[var2]).append(':').append(String.format(Locale.ROOT, "%.4f,%.4f", var0[var2][0], var0[var2][1]));
      }

      return var1.toString();
   }

   private static void a(String var0) {
      if (var0 != null) {
         for (String var4 : var0.split(";")) {
            String[] var5 = var4.split(":");
            if (var5.length == 2) {
               int var6 = -1;

               for (int var7 = 0; var7 < 5; var7++) {
                  if (f_t[var7].equals(var5[0].trim())) {
                     var6 = var7;
                  }
               }

               String[] var10 = var5[1].split(",");
               if (var6 >= 0 && var10.length == 2) {
                  try {
                     a(var6, Double.parseDouble(var10[0].trim()), Double.parseDouble(var10[1].trim()));
                  } catch (NumberFormatException var9) {
                  }
               }
            }
         }
      }
   }

   public static String a() {
      return a(f_w);
   }

   public void b() {
      this.f_I.set(a());
   }

   public static void c() {
      for (int var0 = 0; var0 < 5; var0++) {
         a(var0, f_u[var0][0], f_u[var0][1]);
      }
   }

   public static double[] a(int var0) {
      return f_w[var0];
   }

   public static void a(int var0, double var1, double var3) {
      f_w[var0][0] = Math.max(0.0, Math.min(1.0, var1));
      f_w[var0][1] = Math.max(0.0, Math.min(1.0, var3));
   }

   public static void a(int var0, double var1, double var3, int var5, int var6) {
      int[] var7 = f_x[var0];
      double var8 = var7[2] - var7[0];
      double var10 = var7[3] - var7[1];
      var1 = Math.max(0.0, Math.min(var5 - var8, var1));
      var3 = Math.max(0.0, Math.min(var6 - var10, var3));
      double var12 = var1 + var8 / 2.0 > var5 / 2.0 ? var1 + var8 : var1;
      double var14 = var3 + var10 / 2.0 > var6 / 2.0 ? var3 + var10 : var3;
      a(var0, var12 / Math.max(1, var5), var14 / Math.max(1, var6));
   }

   public static int[] b(int var0) {
      return f_x[var0];
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundSetTimePacket var2) {
         long var15 = System.nanoTime();
         long var5 = this.f_ap;
         long var7 = var2.gameTime() - this.f_aq;
         this.f_ap = var15;
         this.f_aq = var2.gameTime();
         if (var5 != 0L && var7 > 0L && var7 < 400L) {
            double var9 = (var15 - var5) / 1.0E9;
            if (var9 > 0.25) {
               double var11 = Math.max(0.0, Math.min(20.0, var7 / var9));
               double var13 = this.f_ao;
               this.f_ao = var13 < 0.0 ? var11 : var13 * 0.7 + var11 * 0.3;
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null) {
         if (!Double.isNaN(this.f_ar)) {
            double var3 = var2.getX() - this.f_ar;
            double var5 = var2.getZ() - this.f_as;
            double var7 = Math.sqrt(var3 * var3 + var5 * var5);
            this.f_at = var7 > 10.0 ? this.f_at : (float)(var7 * 20.0);
         }

         this.f_ar = var2.getX();
         this.f_as = var2.getZ();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null
         && this.mc.level != null
         && !this.mc.gui.hud.isHidden()
         && !(this.mc.gui.screen() instanceof com.duelsenjoyer.client.gui.HudEditorScreen)) {
         this.a(var1.f_a, this.mc, false);
      }
   }

   public void a(GuiGraphicsExtractor var1, Minecraft var2, boolean var3) {
      for (int[] var7 : f_x) {
         var7[0] = var7[1] = var7[2] = var7[3] = 0;
      }

      if (var2.player != null && var2.level != null) {
         long var8 = System.nanoTime();
         this.f_ae = this.f_ad == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - this.f_ad) / 1.0E9F);
         this.f_ad = var8;
         this.f_au = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_au, this.f_at, 8.0F, this.f_ae);
         float var9 = this.f_E.get().intValue() / 100.0F;
         if (this.f_J.get()) {
            this.a(var1, var9);
         }

         if (this.f_M.get()) {
            this.a(var1, var2, var9);
         }

         if (this.f_W.get()) {
            this.a(var1, var9, var3);
         } else {
            this.f_ah.clear();
         }

         if (this.f_Y.get()) {
            this.a(var1, var2.player, var9);
         }

         if (this.f_ab.get()) {
            this.a(var1, var2.player, var9, var3);
         }
      }
   }

   private float a(float var1, float var2, float var3) {
      return this.f_H.get() && var1 != 0.0F ? com.duelsenjoyer.client.util.Render2DUtil.a(var1, var2, var3, this.f_ae) : var2;
   }

   private float a(int var1, float var2) {
      float var3 = this.f_av[var1];
      if (this.f_H.get() && !Float.isNaN(var3) && !(Math.abs(var2 - var3) > Math.max(50.0F, Math.abs(var2) * 0.8F))) {
         var3 = com.duelsenjoyer.client.util.Render2DUtil.a(var3, var2, 10.0F, this.f_ae);
         this.f_av[var1] = var3;
         return var3;
      } else {
         this.f_av[var1] = var2;
         return var2;
      }
   }

   private boolean a(GuiGraphicsExtractor var1, int var2, float var3, float var4, float var5) {
      this.f_af[var2] = this.a(this.f_af[var2], var3, 16.0F);
      this.f_ag[var2] = this.a(this.f_ag[var2], var4, 16.0F);
      float var6 = this.f_af[var2];
      float var7 = this.f_ag[var2];
      if (!(var6 < 0.5F) && !(var7 < 0.5F)) {
         int var8 = this.mc.getWindow().getGuiScaledWidth();
         int var9 = this.mc.getWindow().getGuiScaledHeight();
         float var10 = var6 * var5;
         float var11 = var7 * var5;
         float var12 = (float)(f_w[var2][0] * var8);
         float var13 = (float)(f_w[var2][1] * var9);
         float var14 = f_w[var2][0] > 0.5 ? var12 - var10 : var12;
         float var15 = f_w[var2][1] > 0.5 ? var13 - var11 : var13;
         var14 = Math.max(2.0F, Math.min(var8 - var10 - 2.0F, var14));
         var15 = Math.max(2.0F, Math.min(var9 - var11 - 2.0F, var15));
         f_x[var2][0] = Math.round(var14);
         f_x[var2][1] = Math.round(var15);
         f_x[var2][2] = Math.round(var14 + var10);
         f_x[var2][3] = Math.round(var15 + var11);
         Matrix3x2fStack var16 = var1.pose();
         var16.pushMatrix();
         var16.translate(var14, var15);
         var16.scale(var5, var5);
         return true;
      } else {
         return false;
      }
   }

   private static void a(GuiGraphicsExtractor var0) {
      var0.pose().popMatrix();
   }

   private static boolean c(int var0) {
      return f_w[var0][0] > 0.5;
   }

   private float e() {
      return this.f_F.get().intValue() / 100.0F;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = this.e();
      if (!(var7 <= 0.0F)) {
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var2, var3, var4, var5, 5.0F, 0.3F * var7);
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var2, var3, var4, var5, var6, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.82F * var7)
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var2, var3, var4, var5, var6, 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.07F * var7));
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5) {
      if (var5 >>> 24 >= 5) {
         Matrix3x2fStack var6 = var1.pose();
         var6.pushMatrix();
         var6.translate(var3, var4);
         var1.text(this.mc.font, var2, 0, 0, var5, this.f_G.get() && this.e() < 0.35F);
         var6.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, int var6) {
      Matrix3x2fStack var7 = var1.pose();
      var7.pushMatrix();
      var7.translate(var3, var4);
      var7.scale(var5, var5);
      this.a(var1, var2, 0.0F, 0.0F, var6);
      var7.popMatrix();
   }

   private static int b(String var0) {
      return com.duelsenjoyer.client.util.Render2DUtil.a(var0);
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, int var3) {
      com.duelsenjoyer.client.util.Render2DUtil.b(var0, var1, var2, 4.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var3, 0.35F));
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var1, var2, 1.6F, var3 | 0xFF000000);
   }

   private void a(GuiGraphicsExtractor var1, float var2) {
      String var3 = "DuelsEnjoyer";
      String var4 = this.f_K.get() ? "v" + f_B : "";
      String var5 = "";
      if (this.f_L.get()) {
         long var6 = System.currentTimeMillis() / 1000L;
         if (var6 != this.f_aA) {
            this.f_aA = var6;
            this.f_aB = LocalTime.now().format(f_A);
         }

         var5 = this.f_aB;
      }

      float var22 = 16.0F;
      float var7 = 11.0F;
      float var8 = 9.0F;
      float var9 = 7.0F + var7 + b(var3) + (var4.isEmpty() ? 0 : 4 + b(var4)) + (var5.isEmpty() ? 0.0F : var8 + b(var5)) + 8.0F;
      if (this.a(var1, 0, var9, var22, var2)) {
         float var10 = this.f_af[0];
         this.a(var1, 0.0F, 0.0F, var10, var22, var22 / 2.0F);
         int var11 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         int var12 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         double var13 = System.currentTimeMillis() / 1000.0;
         float var15 = 0.5F + 0.5F * (float)Math.sin(var13 * 2.0);
         float var16 = 9.0F;
         float var17 = var22 / 2.0F;
         float var18 = (float)Math.cos(var13 * 1.4) * 1.3F;
         float var19 = (float)Math.sin(var13 * 1.4) * 1.3F;
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1, var16, var17, 7.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var11, (0.3F + 0.15F * var15) * com.duelsenjoyer.client.theme.ThemeManager.e())
         );
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var16 - var18, var17 - var19, 2.3F, com.duelsenjoyer.client.util.Render2DUtil.a(var12, 0.9F));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var16 + var18, var17 + var19, 2.3F, var11);
         float var20 = 7.0F + var7;
         float var21 = (var22 - 8.0F) / 2.0F + 0.5F;
         this.a(var1, "Duels", var20, var21, -723976);
         var20 += b("Duels");
         this.a(var1, "Enjoyer", var20, var21, com.duelsenjoyer.client.theme.ThemeManager.a(var11, var12, var15) | 0xFF000000);
         var20 += b("Enjoyer");
         if (!var4.isEmpty()) {
            var20 += 4.0F;
            this.a(var1, var4, var20, var21, -6514261);
            var20 += b(var4);
         }

         if (!var5.isEmpty()) {
            com.duelsenjoyer.client.util.Render2DUtil.a(var1, var20 + var8 / 2.0F, var22 / 2.0F, 0.9F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.35F));
            var20 += var8;
            this.a(var1, var5, var20, var21, -723976);
         }

         a(var1);
      }
   }

   private void a(String var1, String var2, int var3) {
      this.f_al.add(var1);
      this.f_am.add(var2);
      this.f_an.add(var3);
   }

   private void a(GuiGraphicsExtractor var1, Minecraft var2, float var3) {
      this.f_al.clear();
      this.f_am.clear();
      this.f_an.clear();
      LocalPlayer var4 = var2.player;
      if (this.f_N.get()) {
         int var5 = var2.getFps();
         this.a("FPS", Integer.toString(Math.round(this.a(0, var5))), var5 >= 60 ? -10686310 : (var5 >= 30 ? -11699 : -42390));
      }

      if (this.f_O.get()) {
         PlayerInfo var21 = var2.getConnection() == null ? null : var2.getConnection().getPlayerInfo(var4.getUUID());
         int var6 = var21 == null ? 0 : var21.getLatency();
         this.a(com.duelsenjoyer.client.Lang.a("Ping"), Math.round(this.a(1, var6)) + " ms", var6 < 80 ? -10686310 : (var6 < 180 ? -11699 : -42390));
      }

      if (this.f_P.get()) {
         double var22 = this.f_ao;
         this.a(
            "TPS",
            var22 < 0.0 ? "--" : String.format(Locale.ROOT, "%.1f", this.a(2, (float)var22)),
            !(var22 < 0.0) && !(var22 >= 18.0) ? (var22 >= 14.0 ? -11699 : -42390) : -10686310
         );
      }

      if (this.f_Q.get()) {
         this.a(com.duelsenjoyer.client.Lang.a("Speed"), String.format(Locale.ROOT, "%.1f b/s", this.f_au), 0);
      }

      if (this.f_R.get()) {
         this.a(com.duelsenjoyer.client.Lang.a("Facing"), a(var4.getYRot()), 0);
      }

      if (this.f_S.get()) {
         boolean var23 = this.f_U.get() || StreamerMode.d();
         int var25 = (int)Math.floor(var4.getX());
         int var7 = (int)Math.floor(var4.getY());
         int var8 = (int)Math.floor(var4.getZ());
         this.a("XYZ", var23 ? "•••  ••  •••" : var25 + "  " + var7 + "  " + var8, 0);
         if (this.f_T.get()) {
            boolean var9 = var2.level.dimension() == Level.NETHER;
            boolean var10 = var2.level.dimension() == Level.OVERWORLD;
            if (var9 || var10) {
               String var11 = var9 ? com.duelsenjoyer.client.Lang.a("Overworld") : com.duelsenjoyer.client.Lang.a("Nether");
               int var12 = var9 ? var25 * 8 : Math.floorDiv(var25, 8);
               int var13 = var9 ? var8 * 8 : Math.floorDiv(var8, 8);
               this.a(var11, var23 ? "•••  •••" : var12 + "  " + var13, var9 ? -8585308 : -34214);
            }
         }
      }

      boolean var24 = false;
      if (this.f_V.get()) {
         LivingEntity var26 = EspRenderHelper.a();
         if (var26 != null) {
            float var28 = var26.getHealth() + var26.getAbsorptionAmount();
            int var30 = com.duelsenjoyer.client.module.social.PopCounter.a(var26.getUUID());
            String var32 = var26.getName().getString() + "  " + String.format(Locale.ROOT, "%.1f", this.a(3, var28)) + (var30 > 0 ? "  ×" + var30 : "");
            this.a(com.duelsenjoyer.client.Lang.a("Target"), var32, com.duelsenjoyer.client.util.Render2DUtil.d(var26.getHealth() / Math.max(1.0F, var26.getMaxHealth())));
            var24 = true;
            this.f_ax = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_ax, Math.min(1.0F, var26.getHealth() / Math.max(1.0F, var26.getMaxHealth())), 9.0F, this.f_ae);
         }
      }

      int var27 = this.f_al.size();
      if (var27 != 0) {
         float var29 = 0.0F;
         float var31 = 0.0F;

         for (int var33 = 0; var33 < var27; var33++) {
            var29 = Math.max(var29, b(this.f_al.get(var33)));
            var31 = Math.max(var31, b(this.f_am.get(var33)));
         }

         float var34 = 11.0F;
         float var35 = 6.0F;
         float var36 = 7.0F;
         float var37 = 12.0F;
         float var38 = var35 + var36 + var29 + var37 + var31 + var35;
         float var14 = var35 + var27 * var34 + var35 - 3.0F + (var24 ? 4.0F : 0.0F);
         if (this.a(var1, 1, var38, var14, var3)) {
            float var15 = this.f_af[1];
            this.a(var1, 0.0F, 0.0F, var15, this.f_ag[1], com.duelsenjoyer.client.theme.ThemeManager.b(6.0F));
            int var16 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;

            for (int var17 = 0; var17 < var27; var17++) {
               float var18 = var35 + var17 * var34;
               int var19 = this.f_an.get(var17);
               if (var19 != 0) {
                  a(var1, var35 + 2.0F, var18 + 3.5F, var19);
               } else {
                  com.duelsenjoyer.client.util.Render2DUtil.a(var1, var35 + 2.0F, var18 + 3.5F, 1.2F, com.duelsenjoyer.client.util.Render2DUtil.a(var16, 0.75F));
               }

               this.a(var1, this.f_al.get(var17), var35 + var36, var18, -6514261);
               String var20 = this.f_am.get(var17);
               this.a(var1, var20, var15 - var35 - b(var20), var18, -723976);
            }

            if (var24) {
               float var39 = var35 + var27 * var34 - 1.0F;
               com.duelsenjoyer.client.util.Render2DUtil.c(
                  var1, var35 + var36, var39, var15 - var35, var39 + 2.0F, this.f_ax, com.duelsenjoyer.client.util.Render2DUtil.d(this.f_ax), 1.0F
               );
            }

            a(var1);
         }
      }
   }

   private static String a(float var0) {
      int var1 = Math.floorMod((int)Math.floor((var0 + 45.0F) / 90.0F), 4);

      return switch (var1) {
         case 0 -> com.duelsenjoyer.client.Lang.a("South") + "  +Z";
         case 1 -> com.duelsenjoyer.client.Lang.a("West") + "  -X";
         case 2 -> com.duelsenjoyer.client.Lang.a("North") + "  -Z";
         default -> com.duelsenjoyer.client.Lang.a("East") + "  +X";
      };
   }

   private boolean a(com.duelsenjoyer.client.module.Module var1) {
      return var1 != this && var1.isActive() ? !this.f_X.get() || var1.category != com.duelsenjoyer.client.module.Category.GUI_AND_THEME && !"duels-gui".equals(var1.name) : false;
   }

   private void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      boolean var4 = this.f_H.get();
      this.f_ai.clear();

      for (com.duelsenjoyer.client.module.Module var6 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
         boolean var7 = this.a(var6);
         HudModule.I_a var8 = this.f_ah.get(var6);
         if (var8 == null) {
            if (!var7) {
               continue;
            }

            var8 = new HudModule.I_a(var6);
            this.f_ah.put(var6, var8);
         }

         float var9 = var7 ? 1.0F : 0.0F;
         var8.f_b = var4 ? com.duelsenjoyer.client.util.Render2DUtil.a(var8.f_b, var9, var7 ? 10.0F : 13.0F, this.f_ae) : var9;
         if (Math.abs(var8.f_b - var9) < 0.002F) {
            var8.f_b = var9;
         }

         if (!(var8.f_b <= 0.0F)) {
            var8.f_c = b(var8.f_a.title);
            this.f_ai.add(var8);
         }
      }

      this.f_ai.sort((var0, var1x) -> var0.f_c != var1x.f_c ? Float.compare(var1x.f_c, var0.f_c) : var0.f_a.title.compareTo(var1x.f_a.title));
      boolean var32 = c(2);
      boolean var33 = f_w[2][1] > 0.5;
      int var34 = this.f_ai.size();
      if (var34 == 0) {
         if (var3) {
            this.a(var1, 2, com.duelsenjoyer.client.Lang.a("Module List"), var2);
         } else {
            this.f_af[2] = 0.0F;
            this.f_ag[2] = 0.0F;
         }
      } else {
         float var35 = 13.0F;
         float var36 = 6.0F;
         float var10 = 2.0F;
         float var11 = 0.0F;
         float var12 = 0.0F;

         for (HudModule.I_a var14 : this.f_ai) {
            var11 = Math.max(var11, var14.f_c + var36 * 2.0F + var10 + 2.0F);
            var12 += (var35 + 1.0F) * b(var14.f_b);
         }

         this.f_af[2] = var11;
         this.f_ag[2] = var12;
         if (this.a(var1, 2, var11, var12, var2)) {
            float var37 = this.e();
            int var38 = com.duelsenjoyer.client.theme.ThemeManager.k();
            int var15 = com.duelsenjoyer.client.theme.ThemeManager.l();
            double var16 = System.currentTimeMillis() / 1000.0;
            float var18 = 0.0F;

            for (int var19 = 0; var19 < var34; var19++) {
               int var20 = var33 ? var34 - 1 - var19 : var19;
               HudModule.I_a var21 = this.f_ai.get(var20);
               float var22 = b(var21.f_b);
               float var23 = var21.f_c + var36 * 2.0F + var10;
               float var24 = (1.0F - var22) * (var23 * 0.6F + 8.0F);
               float var25 = var32 ? var11 - var23 + var24 : -var24;
               float var26 = var25 + var23;
               float var27 = 0.5F + 0.5F * (float)Math.sin(var16 * 1.4 - var20 * 0.32);
               int var28 = com.duelsenjoyer.client.theme.ThemeManager.a(var38, var15, var27) | 0xFF000000;
               float var29 = Math.min(1.0F, var22 * 1.4F);
               if (var37 > 0.0F) {
                  com.duelsenjoyer.client.util.Render2DUtil.a(
                     var1,
                     var25,
                     var18,
                     var26,
                     var18 + var35,
                     var35 / 2.0F,
                     com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.78F * var37 * var29)
                  );
               }

               float var30 = var32 ? var26 - var10 - 3.0F : var25 + 3.0F;
               com.duelsenjoyer.client.util.Render2DUtil.a(
                  var1, var30, var18 + 3.5F, var30 + var10, var18 + var35 - 3.5F, var10 / 2.0F, com.duelsenjoyer.client.util.Render2DUtil.b(var28, var29)
               );
               float var31 = var32 ? var25 + var36 : var25 + var36 + var10 + 1.0F;
               this.a(
                  var1,
                  var21.f_a.title,
                  var31,
                  var18 + (var35 - 8.0F) / 2.0F + 0.5F,
                  com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(-723976, var28, 0.25F), var29)
               );
               var18 += (var35 + 1.0F) * var22;
            }

            a(var1);
         }
      }
   }

   private static float b(float var0) {
      float var1 = 1.0F - Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - var1 * var1 * var1;
   }

   private void a(GuiGraphicsExtractor var1, int var2, String var3, float var4) {
      float var5 = b(var3) + 14.0F;
      float var6 = 16.0F;
      if (this.a(var1, var2, var5, var6, var4)) {
         this.a(var1, 0.0F, 0.0F, this.f_af[var2], var6, var6 / 2.0F);
         this.a(var1, var3, 7.0F, 4.5F, -6514261);
         a(var1);
      }
   }

   private void a(GuiGraphicsExtractor var1, LocalPlayer var2, float var3) {
      boolean var4 = this.f_Z.get();
      boolean var5 = this.f_aa.get();
      float var6 = 19.0F;
      float var7 = 5.0F;
      float var8 = var7 + var6 * 4.0F + (var5 ? 6.0F + var6 + 4.0F : 0.0F) + var7 - 3.0F;
      float var9 = var7 + 16.0F + 5.0F + (var4 ? 6.0F : 0.0F) + var7 - 2.0F;
      if (this.a(var1, 3, var8, var9, var3)) {
         this.a(var1, 0.0F, 0.0F, this.f_af[3], this.f_ag[3], com.duelsenjoyer.client.theme.ThemeManager.b(6.0F));
         float var10 = var7;
         float var11 = var7;

         for (int var12 = 0; var12 < f_z.length; var12++) {
            ItemStack var13 = var2.getItemBySlot(f_z[var12]);
            if (var13.isEmpty()) {
               com.duelsenjoyer.client.util.Render2DUtil.a(
                  var1, var10 + 2.0F, var11 + 2.0F, var10 + 14.0F, var11 + 14.0F, 3.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.05F)
               );
               this.f_aw[var12] = -1.0F;
            } else {
               var1.item(var13, Math.round(var10), Math.round(var11));
               if (var13.isDamageableItem() && var13.getMaxDamage() > 0) {
                  float var14 = 1.0F - (float)var13.getDamageValue() / var13.getMaxDamage();
                  this.f_aw[var12] = this.f_aw[var12] < 0.0F ? var14 : com.duelsenjoyer.client.util.Render2DUtil.a(this.f_aw[var12], var14, 8.0F, this.f_ae);
                  float var15 = this.f_aw[var12];
                  int var16 = com.duelsenjoyer.client.util.Render2DUtil.d(var15);
                  float var17 = var11 + 17.5F;
                  com.duelsenjoyer.client.util.Render2DUtil.c(var1, var10 + 2.0F, var17, var10 + 14.0F, var17 + 1.6F, var15, var16, 1.0F);
                  if (var4) {
                     String var18 = Math.round(var14 * 100.0F) + "%";
                     this.a(var1, var18, var10 + 8.0F - b(var18) * 0.25F, var17 + 3.2F, 0.5F, var16);
                  }
               }
            }

            var10 += var6;
         }

         if (var5) {
            int var20 = com.duelsenjoyer.client.module.combat.MaceHelper.b();
            com.duelsenjoyer.client.util.Render2DUtil.a(var1, var10 + 0.5F, var11 + 3.0F, var10 + 1.0F, var11 + 13.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.1F));
            var10 += 6.0F;
            if (var20 != this.f_ay) {
               this.f_az = var20 < this.f_ay ? 1.0F : 0.6F;
               this.f_ay = var20;
            }

            this.f_az = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_az, 0.0F, 6.0F, this.f_ae);
            if (var20 > 0) {
               if (f_aF == null) {
                  f_aF = new ItemStack(Items.TOTEM_OF_UNDYING);
               }

               float var21 = 1.0F + 0.18F * this.f_az;
               Matrix3x2fStack var23 = var1.pose();
               var23.pushMatrix();
               var23.translate(var10 + 8.0F, var11 + 8.0F);
               var23.scale(var21, var21);
               var1.item(f_aF, -8, -8);
               var23.popMatrix();
            } else {
               com.duelsenjoyer.client.util.Render2DUtil.a(
                  var1, var10 + 2.0F, var11 + 2.0F, var10 + 14.0F, var11 + 14.0F, 3.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-42390, 0.14F)
               );
            }

            String var22 = Integer.toString(var20);
            int var24 = var20 == 0 ? -42390 : (var20 < 3 ? -11699 : -723976);
            float var25 = b(var22) * 0.75F + 4.0F;
            float var26 = var10 + 18.0F;
            float var27 = var11 + 17.0F;
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1, var26 - var25, var27 - 3.0F, var26, var27 + 4.0F, 3.5F, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.9F)
            );
            this.a(var1, var22, var26 - var25 + 2.0F, var27 - 2.2F, 0.75F, var24);
         }

         a(var1);
      }
   }

   private void a(GuiGraphicsExtractor var1, LocalPlayer var2, float var3, boolean var4) {
      this.f_aj.clear();
      this.f_aj.addAll(var2.getActiveEffects());
      this.f_ak.keySet().retainAll(var2.getActiveEffectsMap().keySet());
      if (this.f_aj.isEmpty()) {
         if (var4) {
            this.a(var1, 4, com.duelsenjoyer.client.Lang.a("Effects"), var3);
         } else {
            this.f_af[4] = this.a(this.f_af[4], 0.0F, 16.0F);
            this.f_ag[4] = 0.0F;
         }
      } else {
         this.f_aj.sort((var0, var1x) -> {
            if (var0.isInfiniteDuration() != var1x.isInfiniteDuration()) {
               return var0.isInfiniteDuration() ? -1 : 1;
            } else {
               return Integer.compare(var1x.getDuration(), var0.getDuration());
            }
         });
         boolean var5 = this.f_ac.get();
         float var6 = var5 ? 14.0F : 11.0F;
         float var7 = 6.0F;
         float var8 = 0.0F;
         float var9 = 0.0F;
         int var10 = this.f_aj.size();

         for (MobEffectInstance var12 : this.f_aj) {
            var8 = Math.max(var8, b(a(var12)));
            var9 = Math.max(var9, b(b(var12)));
            Integer var13 = this.f_ak.get(var12.getEffect());
            if (var13 == null || var12.getDuration() > var13) {
               this.f_ak.put(var12.getEffect(), var12.getDuration());
            }
         }

         float var24 = var7 + 8.0F + var8 + 12.0F + var9 + var7;
         float var25 = var7 + var10 * var6 + var7 - (var5 ? 4.0F : 3.0F);
         if (this.a(var1, 4, var24, var25, var3)) {
            float var26 = this.f_af[4];
            this.a(var1, 0.0F, 0.0F, var26, this.f_ag[4], com.duelsenjoyer.client.theme.ThemeManager.b(6.0F));
            long var14 = System.currentTimeMillis();

            for (int var16 = 0; var16 < var10; var16++) {
               MobEffectInstance var17 = this.f_aj.get(var16);
               int var18 = ((MobEffect)var17.getEffect().value()).getColor() | 0xFF000000;
               float var19 = var7 + var16 * var6;
               a(var1, var7 + 2.0F, var19 + 3.5F, var18);
               this.a(var1, a(var17), var7 + 8.0F, var19, -723976);
               String var20 = b(var17);
               int var21 = -6514261;
               if (!var17.isInfiniteDuration() && var17.getDuration() < 200) {
                  float var22 = 0.5F + 0.5F * (float)Math.sin(var14 / 160.0);
                  var21 = com.duelsenjoyer.client.util.Render2DUtil.a(var21, -42390, 0.4F + 0.6F * var22);
               }

               this.a(var1, var20, var26 - var7 - b(var20), var19, var21);
               if (var5) {
                  Integer var27 = this.f_ak.get(var17.getEffect());
                  float var23 = !var17.isInfiniteDuration() && var27 != null && var27 > 0
                     ? Math.min(1.0F, (float)var17.getDuration() / var27.intValue())
                     : 1.0F;
                  com.duelsenjoyer.client.util.Render2DUtil.c(var1, var7 + 8.0F, var19 + 9.5F, var26 - var7, var19 + 11.0F, var23, var18, 0.85F);
               }
            }

            a(var1);
         }
      }
   }

   private static String a(MobEffectInstance var0) {
      int var1 = var0.getAmplifier() + 1;
      String var2 = var1 < f_y.length ? f_y[var1] : " " + var1;
      return ((MobEffect)var0.getEffect().value()).getDisplayName().getString() + var2;
   }

   private static String b(MobEffectInstance var0) {
      if (var0.isInfiniteDuration()) {
         return "∞";
      }

      int var1 = var0.getDuration() / 20;
      return var1 >= 3600
         ? String.format(Locale.ROOT, "%d:%02d:%02d", var1 / 3600, var1 / 60 % 60, var1 % 60)
         : String.format(Locale.ROOT, "%d:%02d", var1 / 60, var1 % 60);
   }

   static {
      for (int var0 = 0; var0 < 5; var0++) {
         f_w[var0][0] = f_u[var0][0];
         f_w[var0][1] = f_u[var0][1];
      }
   }

   private static final class I_a {
      final com.duelsenjoyer.client.module.Module f_a;
      float f_b;
      float f_c;

      I_a(com.duelsenjoyer.client.module.Module var1) {
         this.f_a = var1;
      }
   }
}
