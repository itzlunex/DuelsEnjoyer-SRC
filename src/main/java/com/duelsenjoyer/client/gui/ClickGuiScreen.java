package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.module.social.NotificationToastRenderer;
import com.duelsenjoyer.client.module.render.Pets;
import com.duelsenjoyer.client.module.render.Spotify;
import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.SpotifyBridge;
import com.duelsenjoyer.client.util.Keybind;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.awt.Color;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.InputQuirks;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.joml.Matrix3x2fStack;

public class ClickGuiScreen extends Screen {
   public static int f_a = -435023342;
   private static int f_e = -15066598;
   private static int f_f = -14474461;
   private static int f_g = -14017731;
   private static int f_h = -14013910;
   private static int f_i = -657931;
   private static int f_j = -4210753;
   private static int f_k = -7697782;
   private static int f_l = -7697782;
   public static int f_b = -5745161;
   private static int f_m = -14494738;
   private static int f_n = 1090519039;
   private static com.duelsenjoyer.client.util.QuadBatchRenderer f_o;
   private static int f_p;
   private static com.duelsenjoyer.client.module.Category f_q;
   private final List<com.duelsenjoyer.client.module.Category> f_r;
   private final List<ClickGuiScreen.I_c> f_s;
   private com.duelsenjoyer.client.module.Category f_t;
   private String f_u;
   private float f_v;
   private float f_w;
   private long f_x;
   private com.duelsenjoyer.client.setting.CollectionSetting<?, ?> f_y;
   private String f_z;
   private com.duelsenjoyer.client.module.Module f_A;
   private com.duelsenjoyer.client.setting.Setting<?> f_B;
   private int f_C;
   private int f_D;
   private Double f_E;
   private Object f_F;
   private StringSetting f_G;
   private String f_H;
   private String f_I;
   private float f_J;
   private float f_K = 1.0F;
   private int f_L = 2;
   private int f_M = 960;
   private int f_N = 540;
   private static final int f_O = 700;
   private static final int f_P = 400;
   private static final float f_Q = 0.88F;
   static final float[] f_c = new float[]{
      1.0F,
      1.125F,
      1.25F,
      1.375F,
      1.5F,
      1.625F,
      1.75F,
      1.875F,
      2.0F,
      2.125F,
      2.25F,
      2.375F,
      2.5F,
      2.625F,
      2.75F,
      2.875F,
      3.0F,
      3.125F,
      3.25F,
      3.375F,
      3.5F,
      3.625F,
      3.75F,
      3.875F,
      4.0F,
      4.5F,
      5.0F,
      5.5F,
      6.0F
   };
   private Style f_R = Style.EMPTY;
   private Style f_S = Style.EMPTY;
   private int f_T = -1;
   private Style f_U = Style.EMPTY;
   private final Map<Object, float[]> f_V = new HashMap<>();
   private final Map<Object, ClickGuiScreen.I_o> f_W = new HashMap<>();
   private boolean f_X;
   private long f_Y;
   private final ClickGuiScreen.I_o f_Z = new ClickGuiScreen.I_o();
   private float f_aa;
   private float f_ab;
   private float f_ac;
   private float f_ad;
   private final Map<com.duelsenjoyer.client.module.Module, Long> f_ae = new HashMap<>();
   private long f_af;
   private long f_ag;
   private final List<com.duelsenjoyer.client.module.Module> f_ah = new ArrayList<>();
   private final List<com.duelsenjoyer.client.module.Module> f_ai = new ArrayList<>();
   private final List<Object> f_aj = new ArrayList<>();
   private final List<Object> f_ak = new ArrayList<>();
   private int[] f_al = new int[0];
   private int[] f_am = new int[0];
   private final List<com.duelsenjoyer.client.module.Module> f_an = new ArrayList<>();
   private com.duelsenjoyer.client.module.Category f_ao;
   private String f_ap;
   private int f_aq = -1;
   private int f_ar;
   private int f_as;
   private int f_at = -1;
   private final Map<String, Map<Integer, String>> f_au = new HashMap<>();
   private com.duelsenjoyer.client.Lang.I_a f_av;
   private final Map<String, Component> f_aw = new HashMap<>();
   private final Map<String, Component> f_ax = new HashMap<>();
   private final Map<String, Component> f_ay = new HashMap<>();
   private final Map<String, Integer> f_az = new HashMap<>();
   private final Map<Integer, String> f_aA = new HashMap<>();
   private static final String[] f_aB = new String[1000];
   private static final Comparator<com.duelsenjoyer.client.module.Module> f_aC = (var0, var1) -> var0.title.compareToIgnoreCase(var1.title);
   private long f_aD;
   private float f_aE = 0.016666668F;
   private int f_aF;
   private int f_aG;
   private long f_aH;
   private boolean f_aI;
   private final ClickGuiScreen.I_o f_aJ = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_aK = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_aL = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_aM = new ClickGuiScreen.I_o();
   private float f_aN;
   private long f_aO;
   private final ClickGuiScreen.I_o f_aP = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_aQ = new ClickGuiScreen.I_o();
   private float f_aR;
   private float f_aS;
   private int f_aT;
   private final Map<Object, Long> f_aU = new HashMap<>();
   private final Map<Object, long[]> f_aV = new HashMap<>();
   private final Map<Object, long[]> f_aW = new HashMap<>();
   private final List<ClickGuiScreen.I_j> f_aX = new ArrayList<>();
   private String f_aY;
   private String f_aZ;
   private long f_ba;
   private long f_bb;
   private boolean f_bc;
   private long f_bd;
   private static int f_be;
   private final Map<String, Integer> f_bf = new HashMap<>();
   private static long f_bg;
   private static Identifier f_bh;
   private float f_bi;
   private float f_bj;
   private ClickGuiScreen.I_r f_bk;
   private String f_bl;
   private String f_bm;
   private String f_bn;
   private long f_bo;
   private String f_bp;
   private long f_bq;
   private String f_br;
   private long f_bs;
   private int f_bt;
   private int f_bu;
   private int f_bv;
   private int f_bw;
   private int f_bx;
   private int f_by;
   private int f_bz;
   private int f_bA;
   private int f_bB;
   private int f_bC;
   private String f_bD = "";
   private int f_bE;
   private long f_bF;
   private float f_bG = 1.0F;
   private long f_bH = -9223372036854775808L;
   private long f_bI;
   private final List<ClickGuiScreen.I_m> f_bJ = new ArrayList<>();
   private static final Map<String, float[][]> f_bK = new HashMap<>();
   private static final Map<Integer, Identifier> f_bL = new HashMap<>();
   private static final Map<Integer, Identifier> f_bM = new HashMap<>();
   private static final Map<Integer, Identifier> f_bN = new HashMap<>();
   private static NativeImage f_bO;
   private static boolean f_bP;
   private static final float[][] f_bQ = new float[][]{
      {13.0F, 0.78F, 15.0F, 11.0F, 0.9F, 15.0F, 0.82F, 26.0F, 0.955F, 10.0F},
      {20.0F, 0.9F, 24.0F, 18.0F, 0.95F, 24.0F, 0.92F, 34.0F, 0.965F, 7.0F},
      {13.0F, 0.5F, 15.0F, 12.0F, 0.62F, 16.0F, 0.55F, 26.0F, 0.94F, 12.0F},
      {8.5F, 1.0F, 9.5F, 7.5F, 1.0F, 9.5F, 1.0F, 20.0F, 0.965F, 8.0F},
      {40.0F, 1.0F, 30.0F, 40.0F, 1.0F, 60.0F, 1.0F, 40.0F, 1.0F, 0.0F}
   };
   private float f_bR;
   private boolean f_bS = true;
   private boolean f_bT;
   private final ClickGuiScreen.I_o f_bU = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_bV = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_bW = new ClickGuiScreen.I_o();
   private final ClickGuiScreen.I_o f_bX = new ClickGuiScreen.I_o();
   private float f_bY = 1.0F;
   private float f_bZ;
   private float f_ca = 1.0F;
   private float f_cb = 1.0F;
   private float f_cc = 1.0F;
   private float f_cd = 1.0F;
   private double f_ce;
   private static float f_cf = -1.0F;
   private static boolean f_cg;
   private static final int f_ch = 28;
   private static final int f_ci = 42;
   private static final int f_cj = 6;
   private final Map<String, ClickGuiScreen.I_s> f_ck = new HashMap<>();
   private final Map<String, ClickGuiScreen.I_s> f_cl = new HashMap<>();
   public static boolean f_d;
   private static long f_cm;
   private static long f_cn;
   private int f_co;
   private long f_cp;
   private static Identifier f_cq;
   private static Identifier f_cr;
   private static long f_cs = -9223372036854775808L;
   private static final int f_ct = 1;
   private static Future<NativeImage[]> f_cu;
   private static final int f_cv = 19;
   private static final int f_cw = -14829228;
   private long f_cx;
   private long f_cy;
   private long f_cz;
   private long f_cA;
   private String f_cB = "";
   private int f_cC = -1;
   private long f_cD;
   private static final long f_cE = 340L;
   private boolean f_cF;
   private Screen f_cG;
   private String f_cH = "";
   private int f_cI;
   private long f_cJ;
   private String f_cK = "";
   private long f_cL;
   private long f_cM;
   private float f_cN;
   private float f_cO;
   private final ClickGuiScreen.I_o f_cP = new ClickGuiScreen.I_o();
   private static final Map<String, Long> f_cQ = new HashMap<>();
   private static long f_cR;
   private static double f_cS = 0.0 / 0.0;
   private static double f_cT = 0.0 / 0.0;
   private Object f_cU;
   private Object f_cV;
   private int f_cW;
   private int f_cX;
   private int f_cY;
   private int f_cZ;
   private long f_da;
   private final int[] f_db = new int[5];
   private final Map<String, String> f_dc = new HashMap<>();
   private com.duelsenjoyer.client.Lang.I_a f_dd;
   private static final Map<String, String> f_de = new HashMap<>();
   private static final String[][] f_df = new String[][]{
      {"totem", "totem"},
      {"pearl", "orb"},
      {"mace", "mace"},
      {"shield", "shield"},
      {"lever", "lever"},
      {"crystal", "diamond"},
      {"anchor", "anchor"},
      {"wind", "tornado"},
      {"pickaxe", "pickaxe"},
      {"invis", "eye"},
      {"entity", "user-x"},
      {"aura", "target"},
      {"=kill", "target"},
      {"target", "target"},
      {"=aim", "crosshair"},
      {"trigger", "crosshair"},
      {"hitbox", "crosshair"},
      {"=hit", "sword"},
      {"crit", "sword"},
      {"combo", "sword"},
      {"reach", "sword"},
      {"sword", "sword"},
      {"=tap", "sword"},
      {"click", "cursor"},
      {"velocity", "bolt"},
      {"knock", "bolt"},
      {"antikb", "bolt"},
      {"sprint", "speed"},
      {"speed", "gauge"},
      {"timer", "gauge"},
      {"elytra", "feather"},
      {"glide", "feather"},
      {"sneak", "chevrons-down"},
      {"crouch", "chevrons-down"},
      {"=slow", "snail"},
      {"=web", "snail"},
      {"jump", "jump"},
      {"edge", "stairs"},
      {"walk", "footprints"},
      {"trail", "footprints"},
      {"armor", "shirt"},
      {"inventory", "chest"},
      {"=inv", "chest"},
      {"chest", "chest"},
      {"steal", "chest"},
      {"loot", "chest"},
      {"order", "chest"},
      {"drop", "chest"},
      {"refill", "chest"},
      {"replenish", "chest"},
      {"hotbar", "chest"},
      {"swap", "chest"},
      {"sort", "chest"},
      {"stash", "chest"},
      {"shulker", "chest"},
      {"=eat", "apple"},
      {"food", "apple"},
      {"=gap", "apple"},
      {"apple", "apple"},
      {"tool", "pickaxe"},
      {"break", "pickaxe"},
      {"=mine", "pickaxe"},
      {"miner", "pickaxe"},
      {"nuker", "pickaxe"},
      {"=dig", "pickaxe"},
      {"tunnel", "pickaxe"},
      {"excavat", "pickaxe"},
      {"place", "cube"},
      {"scaffold", "cube"},
      {"build", "cube"},
      {"surround", "cube"},
      {"trap", "cube"},
      {"block", "cube"},
      {"fill", "cube"},
      {"hole", "cube"},
      {"=box", "cube"},
      {"potion", "flask"},
      {"buff", "flask"},
      {"effect", "flask"},
      {"=bow", "trajectory"},
      {"arrow", "trajectory"},
      {"projectile", "trajectory"},
      {"traject", "trajectory"},
      {"predict", "trajectory"},
      {"respawn", "refresh"},
      {"rejoin", "refresh"},
      {"reconnect", "refresh"},
      {"chat", "chat"},
      {"spam", "chat"},
      {"message", "chat"},
      {"announce", "chat"},
      {"=msg", "chat"},
      {"music", "music"},
      {"spotify", "music"},
      {"sound", "volume"},
      {"friend", "users"},
      {"player", "user"},
      {"radar", "radar"},
      {"esp", "eye"},
      {"tracer", "eye"},
      {"nametag", "tag"},
      {"xray", "xray"},
      {"finder", "eye"},
      {"marker", "eye"},
      {"search", "eye"},
      {"weather", "snow"},
      {"storage", "archive"},
      {"zoom", "zoom"},
      {"fov", "fov"},
      {"cam", "monitor"},
      {"notif", "bell"},
      {"alert", "bell"},
      {"afk", "clock"},
      {"clock", "clock"},
      {"macro", "keyboard"},
      {"bind", "keyboard"},
      {"theme", "palette"},
      {"color", "palette"},
      {"paint", "palette"},
      {"hud", "layout"},
      {"overlay", "layout"},
      {"panic", "power"},
      {"=bot", "activity"}
   };
   private static final int f_dg = 102;
   private static final int f_dh = 8;
   private String f_di;
   private int f_dj = -1;
   private final List<String> f_dk = new ArrayList<>();
   private static final int f_dl = 104;
   private static final int f_dm = 8;
   private static final Map<Integer, Identifier> f_dn = new HashMap<>();
   private ClickGuiScreen.I_e f_do = ClickGuiScreen.I_e.LOCAL;
   private ClickGuiScreen.I_e f_dp = ClickGuiScreen.I_e.BROWSE;
   private boolean f_dq;
   private ClickGuiScreen.I_b f_dr = ClickGuiScreen.I_b.BROWSE;
   private ClickGuiScreen.I_b f_ds = ClickGuiScreen.I_b.BROWSE;
   private boolean f_dt;
   private final List<Object> f_du = new ArrayList<>();
   private final Map<String, List<String>> f_dv = new HashMap<>();
   private static final int f_dw = -41862;
   private static final int f_dx = -11870592;
   private static final int f_dy = -278748;
   private final com.duelsenjoyer.client.util.hub.HubB f_dz = com.duelsenjoyer.client.util.hub.HubB.a("draft");
   private final com.duelsenjoyer.client.util.hub.HubC f_dA = com.duelsenjoyer.client.util.hub.HubC.a("draft");
   private long f_dB;
   private long f_dC;
   private String f_dD = "";
   private String f_dE = "";
   private String f_dF = "";
   private String f_dG = "";
   private boolean f_dH;
   private boolean f_dI;
   private final Map<List<String>, List<com.duelsenjoyer.client.module.Module>> f_dJ = new IdentityHashMap<>();
   private static final int f_dK = 8;
   private static final int f_dL = 90;
   private static final int f_dM = 74;
   private int f_dN;
   private int f_dO;
   private double f_dP;
   private double f_dQ;
   private double f_dR;
   private com.duelsenjoyer.client.setting.Setting<?> f_dS;
   private StringSetting f_dT;
   private String f_dU = "";
   private static final Pattern f_dV = Pattern.compile("(?<![0-9.,])-?[0-9]+(?:[.,][0-9]+)?|(?<![0-9])-?[.,][0-9]+");
   private static final int[] f_dW = new int[]{-13315175, -13773633, -5796870};
   private static final int[] f_dX = new int[]{-7934036, -9967367, -1004548};
   private static final int[] f_dY = new int[]{-278748, -10443270, -757066, -1710101, -290244};
   private static final int[] f_dZ = new int[]{-1419252, -2349530, -680437, -4959479, -278748};
   private static final ClickGuiScreen.I_p f_ea = new ClickGuiScreen.I_p(
      "leaf",
      0.8F,
      (var0, var1) -> {
         float var2 = Math.abs(var0 - 0.5F);
         if (!(var1 > 0.84F)) {
            float var3 = (var1 - 0.04F) / 0.8F;
            if (var3 < 0.0F) {
               return 0;
            }

            float var4 = 0.44F
               * (float)Math.pow(Math.sin(3.141592653589793 * Math.min(1.0, var3 * 0.92 + 0.04)), 0.75)
               * (1.0F + 0.1F * (float)Math.sin(var3 * 38.0));
            if (var2 > var4) {
               return 0;
            }

            if (var2 < 0.018F) {
               return -3160388;
            }

            int var5 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, -2699321, c(var2 / Math.max(0.01F, var4)) * 0.6F);
            float var6 = (var1 + var2 * 0.9F) * 11.0F;
            return Math.abs(var6 - Math.round(var6)) < 0.07F && var2 < var4 * 0.85F ? com.duelsenjoyer.client.theme.ThemeManager.a(var5, -4344920, 0.7F) : var5;
         } else {
            return var1 < 0.99F && var2 < 0.022F ? -4673368 : 0;
         }
      }
   );
   private static final ExecutorService f_eb = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer sprites");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final Future<NativeImage> f_ec = CompletableFuture.completedFuture(null);
   private static final ExecutorService f_ed = Executors.newFixedThreadPool(2, var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer textures");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private static final Map<String, Future<NativeImage>> f_ee = new HashMap<>();
   private static final ClickGuiScreen.I_p[] f_ef = new ClickGuiScreen.I_p[]{
      new ClickGuiScreen.I_p("flake_dendrite", 1.0F, (var0, var1) -> b(0, var0, var1)),
      new ClickGuiScreen.I_p("flake_plate", 1.0F, (var0, var1) -> b(1, var0, var1)),
      new ClickGuiScreen.I_p("flake_star", 1.0F, (var0, var1) -> b(2, var0, var1)),
      new ClickGuiScreen.I_p("flake_soft", 1.0F, (var0, var1) -> {
         float var2 = (float)a((double)(var0 - 0.5F), (double)(var1 - 0.5F)) / 0.5F;
         float var3 = c(1.0F - var2);
         return Math.round(var3 * var3 * (3.0F - 2.0F * var3) * 255.0F) << 24 | 16777215;
      })
   };
   private static final ClickGuiScreen.I_p f_eg = new ClickGuiScreen.I_p("petal", 0.78F, (var0, var1) -> {
      float var2 = (0.96F - var1) / 0.9F;
      if (!(var2 < 0.0F) && !(var2 > 1.0F)) {
         float var3 = 0.47F * (float)Math.pow(Math.sin(3.141592653589793 * Math.min(1.0, var2 * 0.62 + 0.08)), 0.85);
         float var4 = Math.abs(var0 - 0.5F);
         if (var4 > var3) {
            return 0;
         }

         if (var2 > 0.86F && var4 < (var2 - 0.86F) * 1.1F) {
            return 0;
         }

         int var5 = com.duelsenjoyer.client.theme.ThemeManager.a(-1811814, -11290, var2 * 0.9F);
         var5 = com.duelsenjoyer.client.theme.ThemeManager.a(var5, -3593, 0.35F * c(1.0F - var4 / 0.05F) * var2);
         return b(var5, -0.18F * c(var4 / var3 - 0.6F));
      } else {
         return 0;
      }
   });
   private static final ClickGuiScreen.I_p[] f_eh = new ClickGuiScreen.I_p[]{
      new ClickGuiScreen.I_p("bat0", 2.0F, (var0, var1) -> c(-1.0F, var0, var1)),
      new ClickGuiScreen.I_p("bat1", 2.0F, (var0, var1) -> c(-0.35F, var0, var1)),
      new ClickGuiScreen.I_p("bat2", 2.0F, (var0, var1) -> c(0.35F, var0, var1)),
      new ClickGuiScreen.I_p("bat3", 2.0F, (var0, var1) -> c(1.0F, var0, var1))
   };
   private static final ClickGuiScreen.I_p f_ei = new ClickGuiScreen.I_p(
      "pumpkin",
      1.1428572F,
      (var0, var1) -> {
         float var2 = var0 * 64.0F;
         float var3 = var1 * 56.0F;
         boolean var4 = b(var2, var3, 32.0F, 34.0F, 21.0F, 19.0F) || b(var2, var3, 20.0F, 35.0F, 13.0F, 17.0F) || b(var2, var3, 44.0F, 35.0F, 13.0F, 17.0F);
         if (!var4) {
            return var3 > 9.0F && var3 < 18.0F && Math.abs(var2 - 32.0F - (18.0F - var3) * 0.25F) < 2.8F
               ? com.duelsenjoyer.client.theme.ThemeManager.a(-11699158, -13678052, (var2 - 29.0F) / 6.0F)
               : 0;
         }

         boolean var5 = a(var2, var3, 18.0F, 29.0F, 27.0F, 29.0F, 23.0F, 21.5F)
            || a(var2, var3, 37.0F, 29.0F, 46.0F, 29.0F, 41.0F, 21.5F)
            || a(var2, var3, 29.5F, 35.5F, 34.5F, 35.5F, 32.0F, 31.0F);
         float var6 = var2 - 32.0F;
         float var7 = 38.0F + var6 * var6 * 0.01F;
         float var8 = 45.5F - var6 * var6 * 0.014F;
         if (Math.abs(var6) < 14.0F && var3 > var7 && var3 < var8) {
            boolean var9 = var6 > -8.0F && var6 < -4.5F && var3 < var7 + 3.0F || var6 > 4.0F && var6 < 7.5F && var3 > var8 - 3.0F;
            var5 |= !var9;
         }

         if (var5) {
            float var13 = c(1.0F - (float)a((double)var6, (double)(var3 - 35.0F)) / 18.0F);
            return com.duelsenjoyer.client.theme.ThemeManager.a(-24804, -3672, var13);
         } else {
            float var12 = 0.5F + 0.5F * (float)Math.cos((var2 - 32.0F) / 11.0 * 3.141592653589793);
            int var10 = com.duelsenjoyer.client.theme.ThemeManager.a(-4046580, -680437, 0.35F + 0.5F * var12);
            float var11 = c(((float)a((double)((var2 - 32.0F) / 30.0F), (double)((var3 - 34.0F) / 19.0F)) - 0.7F) / 0.35F);
            var10 = b(var10, -0.35F * var11);
            return b(var10, 0.18F * c((30.0F - var3) / 14.0F) * c(1.0F - Math.abs(var2 - 26.0F) / 10.0F));
         }
      }
   );
   private static final ClickGuiScreen.I_p f_ej = new ClickGuiScreen.I_p("ray", 0.25F, (var0, var1) -> {
      float var2 = (float)Math.exp(-Math.pow((var0 - 0.5F) / 0.2F, 2.0));
      float var3 = (float)Math.pow(1.0F - var1, 1.4) * c(var1 / 0.06F);
      return Math.round(c(var2 * var3) * 255.0F) << 24 | 16777215;
   });
   private static final ClickGuiScreen.I_p f_ek = new ClickGuiScreen.I_p("santa_hat", 1.0F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 64.0F;
      float var4 = (float)a((double)(var2 - 55.0F), (double)(var3 - 27.0F));
      if (var4 < 6.6F) {
         return b(-460036, -0.22F * c((var2 - 52.0F + var3 - 24.0F) / 12.0F));
      }

      boolean var5 = var2 > 9.0F && var2 < 53.0F && var3 > 42.0F && var3 < 54.0F;

      for (int var6 = 0; var6 < 8 && !var5; var6++) {
         float var7 = 10.5F + var6 * 6.0F;
         var5 = a((double)(var2 - var7), (double)(var3 - 42.5F)) < 3.6 || a((double)(var2 - var7 - 3.0F), (double)(var3 - 53.5F)) < 3.2;
      }

      if (var5 && var2 > 6.0F && var2 < 57.0F) {
         return com.duelsenjoyer.client.theme.ThemeManager.a(-1, -3549469, c((var3 - 44.0F) / 12.0F));
      } else {
         float var8 = a(var2, var3, 31.0F, 46.0F, 25.0F, 4.0F, 53.0F, 24.0F, 20.0F, 3.0F);
         if (var8 >= 0.0F) {
            int var9 = com.duelsenjoyer.client.theme.ThemeManager.a(-1951161, -7400414, c((var2 - 22.0F) / 34.0F + var8 * 0.25F));
            return b(var9, 0.16F * c(1.0F - Math.abs(var2 - 20.0F) / 6.0F) * (1.0F - var8));
         } else {
            return 0;
         }
      }
   });
   private static final ClickGuiScreen.I_p f_el = new ClickGuiScreen.I_p("witch_hat", 1.0F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 64.0F;
      float var4 = a(var2, var3, 32.0F, 50.0F, 29.0F, 16.0F, 48.0F, 5.0F, 15.0F, 1.6F);
      if (!(var4 >= 0.0F)) {
         return b(var2, var3, 32.0F, 51.5F, 30.0F, 6.0F) ? com.duelsenjoyer.client.theme.ThemeManager.a(-12902048, -15069397, c((var3 - 48.0F) / 8.0F)) : 0;
      } else if (var4 > 0.06F && var4 < 0.17F) {
         float var5 = (var4 - 0.06F) / 0.11F;
         boolean var6 = Math.abs(var2 - 32.0F) < 4.2F && (Math.abs(var2 - 32.0F) > 2.2F || var5 < 0.22F || var5 > 0.78F);
         return var6 ? -340971 : com.duelsenjoyer.client.theme.ThemeManager.a(-429290, -4046580, c((var2 - 24.0F) / 18.0F));
      } else {
         return com.duelsenjoyer.client.theme.ThemeManager.a(-11785608, -14544328, c((var2 - 22.0F) / 26.0F + var4 * 0.2F));
      }
   });
   private static final ClickGuiScreen.I_p f_em = new ClickGuiScreen.I_p("party_hat", 1.0F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 64.0F;
      float var4 = (float)a((double)(var2 - 32.0F), (double)(var3 - 8.0F));
      if (var4 < 6.0F) {
         return b(-137590, 0.35F * c(1.0F - var4 / 4.0F));
      }

      if (var3 > 51.0F && var3 < 58.0F && var2 > 13.0F && var2 < 51.0F) {
         float var5 = 54.5F + 2.2F * (float)Math.sin(var2 * 1.1);
         if (Math.abs(var3 - var5) < 2.6F) {
            return -1;
         }
      }

      if (a(var2, var3, 32.0F, 8.0F, 14.0F, 55.0F, 50.0F, 55.0F)) {
         int var8 = Math.floorMod((int)Math.floor((var2 * 0.9F + var3) / 9.0F), 3);
         int var6 = var8 == 0 ? -340971 : (var8 == 1 ? -757066 : -14494738);
         var6 = b(var6, -0.25F * c((var2 - 32.0F) / 18.0F));
         float var7 = (float)a((double)(Math.floorMod((int)var2, 10) - 5.0F), (double)(Math.floorMod((int)var3 + 3, 10) - 5.0F));
         return var7 < 1.2F && var3 > 18.0F ? -1 : var6;
      } else {
         return 0;
      }
   });
   private static final ClickGuiScreen.I_p f_en = new ClickGuiScreen.I_p("blossom", 1.0F, (var0, var1) -> {
      float var2 = var0 - 0.5F;
      float var3 = var1 - 0.5F;
      float var4 = (float)a((double)var2, (double)var3);
      if (var4 < 0.1F) {
         return var4 < 0.045F ? -278748 : -139193;
      }

      for (int var5 = 0; var5 < 5; var5++) {
         double var6 = Math.toRadians(-90.0 + 72.0 * var5);
         float var8 = (float)Math.cos(var6);
         float var9 = (float)Math.sin(var6);
         float var10 = var2 * var8 + var3 * var9;
         float var11 = -var2 * var9 + var3 * var8;
         float var12 = (var10 - 0.24F) / 0.24F;
         float var13 = var11 / 0.17F;
         if (var12 * var12 + var13 * var13 <= 1.0F && (!(var10 > 0.4F) || !(Math.abs(var11) < (var10 - 0.4F) * 0.9F))) {
            int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(-757066, -6927, c(var10 / 0.46F));
            return Math.abs(var11) < 0.012F && var10 < 0.3F ? com.duelsenjoyer.client.theme.ThemeManager.a(var14, -2024076, 0.35F) : var14;
         }
      }

      return 0;
   });
   private static final ClickGuiScreen.I_p f_eo = new ClickGuiScreen.I_p("penguin", 0.8F, (var0, var1) -> {
      float var2 = var0 * 48.0F;
      float var3 = var1 * 60.0F;

      for (int var4 = -1; var4 <= 1; var4 += 2) {
         float var5 = 24.0F + var4 * 4.6F;
         float var6 = (float)a((double)(var2 - var5), (double)(var3 - 20.5F));
         if (var6 < 1.3F) {
            return -16051680;
         }

         if (var6 < 2.9F) {
            return -1;
         }
      }

      if (a(var2, var3, 21.0F, 25.0F, 27.0F, 25.0F, 24.0F, 29.5F)) {
         return com.duelsenjoyer.client.theme.ThemeManager.a(-278748, -680437, (var3 - 25.0F) / 4.5F);
      }

      boolean var7 = b(var2, var3, 24.0F, 20.0F, 11.5F, 10.5F);
      boolean var8 = b(var2, var3, 24.0F, 37.0F, 15.0F, 19.0F);
      if ((!var7 && !var8 || !(var3 > 28.0F) || !(var3 < 32.5F)) && (!(var2 > 28.0F) || !(var2 < 33.0F) || !(var3 >= 32.5F) || !(var3 < 41.0F))) {
         if ((!b(var2, var3, 24.0F, 21.0F, 6.5F, 5.5F) || !(var3 > 23.0F)) && !b(var2, var3, 24.0F, 41.0F, 10.0F, 14.0F)) {
            if (b(var2, var3, 9.5F, 37.0F, 3.6F, 10.0F) || b(var2, var3, 38.5F, 37.0F, 3.6F, 10.0F) || var7 || var8) {
               return com.duelsenjoyer.client.theme.ThemeManager.a(-13418155, -15788246, c((var2 - 12.0F) / 26.0F));
            } else {
               return !b(var2, var3, 17.0F, 56.5F, 5.5F, 2.6F) && !b(var2, var3, 31.0F, 56.5F, 5.5F, 2.6F) ? 0 : -680437;
            }
         } else {
            return com.duelsenjoyer.client.theme.ThemeManager.a(-460036, -3418655, c((var2 - 16.0F) / 16.0F) * 0.6F);
         }
      } else {
         return Math.floorMod((int)Math.floor((var2 + var3) / 3.0), 2) == 0 ? -13773633 : -5796870;
      }
   });
   private static final ClickGuiScreen.I_p f_ep = new ClickGuiScreen.I_p("beanie", 1.0F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 64.0F;
      float var4 = (float)a((double)(var2 - 32.0F), (double)(var3 - 12.0F));
      if (var4 < 8.5F) {
         float var9 = 0.18F * (float)Math.sin(var2 * 2.1F + var3 * 1.7F);
         return b(-920071, -0.25F * c((var2 - 28.0F + var3 - 8.0F) / 14.0F) + var9 * 0.3F);
      } else if (var2 > 7.0F && var2 < 57.0F && var3 > 39.0F && var3 < 51.0F) {
         boolean var8 = Math.floorMod((int)Math.floor(var2 / 3.0), 2) == 0;
         return b(var8 ? -15419226 : -15887224, -0.2F * c((var2 - 30.0F) / 26.0F));
      } else if (b(var2, var3, 32.0F, 41.0F, 24.0F, 25.0F) && var3 <= 41.0F) {
         int var5 = Math.floorMod((int)Math.floor(var3 / 6.0), 3);
         int var6 = var5 == 0 ? -13315175 : (var5 == 1 ? -5796870 : -13773633);
         float var7 = Math.abs((var2 % 4.0F + 4.0F) % 4.0F - 2.0F) - (var3 % 3.0F + 3.0F) % 3.0F * 0.6F;
         var6 = b(var6, var7 > 0.4F ? 0.08F : -0.04F);
         return b(var6, -0.28F * c((var2 - 32.0F) / 24.0F));
      } else {
         return 0;
      }
   });
   private static final ClickGuiScreen.I_p f_eq = new ClickGuiScreen.I_p("shades", 2.2F, (var0, var1) -> {
      float var2 = var0 * 88.0F;
      float var3 = var1 * 40.0F;

      for (int var4 = 0; var4 < 2; var4++) {
         float var5 = var4 == 0 ? 5.0F : 48.0F;
         float var6 = var5 + 35.0F;
         if (b(var2, var3, var5 + 2.5F, 11.5F, var6 - 2.5F, 33.5F, 7.0F) <= 0.0F) {
            int var7 = com.duelsenjoyer.client.theme.ThemeManager.a(-757066, -14494738, c((var3 - 11.0F) / 22.0F));
            float var8 = var2 - var5 - (var3 - 11.0F) * 0.7F;
            if (var8 > 7.0F && var8 < 11.0F || var8 > 14.0F && var8 < 15.5F) {
               var7 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, -1, 0.75F);
            }

            return com.duelsenjoyer.client.theme.ThemeManager.a(var7, -15070418, 0.25F);
         }

         if (b(var2, var3, var5, 9.0F, var6, 36.0F, 9.0F) <= 0.0F) {
            return -15595487;
         }
      }

      return var2 > 38.0F && var2 < 50.0F && var3 > 13.0F && var3 < 17.5F ? -15595487 : 0;
   });
   private static final ClickGuiScreen.I_p f_er = new ClickGuiScreen.I_p("umbrella", 1.0F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 64.0F;
      if (var3 < 31.0F && b(var2, var3, 32.0F, 31.0F, 29.0F, 22.0F)) {
         boolean var4 = false;

         for (int var5 = 0; var5 < 4; var5++) {
            float var6 = 10.75F + 14.5F * var5;
            if (var3 > 26.0F && a((double)(var2 - var6), (double)(var3 - 34.5F)) < 7.8) {
               var4 = true;
            }
         }

         if (!var4) {
            double var10 = Math.atan2(var3 - 31.0F, var2 - 32.0F);
            int var7 = (int)Math.floor((var10 + 3.141592653589793) / 0.7853981633974483);
            int var8 = var7 % 2 == 0 ? -12877066 : -10443270;
            if (var7 == 3 || var7 == 4) {
               var8 = -278748;
            }

            return b(var8, 0.22F * c((22.0F - var3) / 16.0F) - 0.15F * c((var2 - 40.0F) / 20.0F));
         }
      }

      if (Math.abs(var2 - 32.0F) < 1.6F && var3 >= 6.0F && var3 < 12.0F) {
         return -3418655;
      }

      if (Math.abs(var2 - 32.0F) < 1.3F && var3 >= 28.0F && var3 < 54.0F) {
         return -7035976;
      }

      float var9 = (float)a((double)(var2 - 28.0F), (double)(var3 - 54.0F));
      return var3 >= 54.0F && var9 > 2.6F && var9 < 5.4F ? -7192562 : 0;
   });
   private static final ClickGuiScreen.I_p f_es = new ClickGuiScreen.I_p("fish", 1.6F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 40.0F;
      float var4 = (float)a((double)(var2 - 15.0F), (double)(var3 - 17.5F));
      if (var4 < 1.5F) {
         return -16051680;
      }

      if (var4 < 3.3F) {
         return -1;
      }

      if (b(var2, var3, 28.0F, 20.0F, 20.0F, 12.0F)) {
         int var5 = com.duelsenjoyer.client.theme.ThemeManager.a(-9967367, -14326805, c((var3 - 9.0F) / 22.0F));
         float var6 = Math.abs(var2 - 31.0F - (var3 - 20.0F) * 0.25F);
         if (var6 < 2.0F) {
            var5 = com.duelsenjoyer.client.theme.ThemeManager.a(var5, -137590, 0.85F);
         }

         return b(var5, 0.2F * c((20.0F - var3) / 10.0F) * c((40.0F - var2) / 20.0F));
      } else if (!a(var2, var3, 44.0F, 20.0F, 61.0F, 7.0F, 61.0F, 33.0F) || var2 > 55.0F && Math.abs(var3 - 20.0F) < (var2 - 55.0F) * 1.2F) {
         return a(var2, var3, 22.0F, 9.0F, 36.0F, 9.5F, 33.0F, 2.0F) ? -13058568 : 0;
      } else {
         return com.duelsenjoyer.client.theme.ThemeManager.a(-14494738, -12877066, c((var2 - 44.0F) / 17.0F));
      }
   });
   private static final ClickGuiScreen.I_p f_et = new ClickGuiScreen.I_p("jelly", 0.8F, (var0, var1) -> {
      float var2 = var0 * 48.0F;
      float var3 = var1 * 60.0F;
      if (var3 <= 22.0F && b(var2, var3, 24.0F, 22.0F, 19.0F, 17.0F)) {
         float var7 = c(1.0F - (float)a((double)((var2 - 24.0F) / 19.0F), (double)((var3 - 22.0F) / 17.0F)));
         int var8 = com.duelsenjoyer.client.theme.ThemeManager.a(-1004548, -3885571, c((var2 - 10.0F) / 28.0F));
         int var6 = Math.round(255.0F * (0.95F - 0.45F * var7));
         return var6 << 24 | com.duelsenjoyer.client.theme.ThemeManager.a(var8, -1, 0.3F * c((14.0F - var3) / 10.0F)) & 16777215;
      }

      if (var3 > 21.0F && var3 < 25.0F && Math.abs(var2 - 24.0F) < 19.0F && Math.sin(var2 * 1.3) > -0.3) {
         return -789196546;
      }

      for (int var4 = 0; var4 < 5; var4++) {
         float var5 = 12.0F + 6.0F * var4 + 2.6F * (float)Math.sin(var3 * 0.32 + var4 * 1.4);
         if (var3 > 23.0F && var3 < 48.0F + 6.0F * (var4 % 2) && Math.abs(var2 - var5) < 1.1F) {
            return -1595288065;
         }
      }

      return 0;
   });
   private static final ClickGuiScreen.I_p f_eu = new ClickGuiScreen.I_p(
      "mug",
      1.1F,
      (var0, var1) -> {
         float var2 = var0 * 64.0F;
         float var3 = var1 * 58.0F;
         if (b(var2, var3, 28.0F, 19.0F, 17.0F, 4.2F)) {
            return !(b(var2, var3, 19.0F, 15.5F, 24.0F, 20.0F, 1.2F) <= 0.0F) && !(b(var2, var3, 29.0F, 16.0F, 34.0F, 20.5F, 1.2F) <= 0.0F)
               ? com.duelsenjoyer.client.theme.ThemeManager.a(-8631763, -11916776, c((var3 - 15.0F) / 8.0F))
               : -2067;
         }

         float var4 = (float)a((double)(var2 - 47.0F), (double)(var3 - 34.0F));
         if (var2 > 44.0F && var4 > 5.5F && var4 < 10.0F) {
            return -4645860;
         }

         if (b(var2, var3, 10.0F, 18.0F, 46.0F, 54.0F, 6.0F) <= 0.0F) {
            int var5 = com.duelsenjoyer.client.theme.ThemeManager.a(-1096636, -6743269, c((var2 - 12.0F) / 34.0F));
            if (var3 > 33.0F && var3 < 38.0F) {
               var5 = -137590;
            }

            return b(var5, 0.2F * c(1.0F - Math.abs(var2 - 17.0F) / 4.0F));
         } else {
            return 0;
         }
      }
   );
   private static final ClickGuiScreen.I_p f_ev = new ClickGuiScreen.I_p(
      "palm",
      0.8F,
      (var0, var1) -> {
         float var2 = var0 * 64.0F;
         float var3 = var1 * 80.0F;
         if (a(var2, var3, 34.0F, 80.0F, 28.0F, 50.0F, 37.0F, 22.0F, 3.8F, 2.2F) >= 0.0F) {
            return -15464929;
         }

         float[][] var4 = new float[][]{
            {6.0F, 32.0F, 18.0F, 14.0F},
            {14.0F, 10.0F, 26.0F, 8.0F},
            {42.0F, 4.0F, 38.0F, 6.0F},
            {60.0F, 12.0F, 50.0F, 10.0F},
            {62.0F, 36.0F, 54.0F, 18.0F},
            {24.0F, 40.0F, 26.0F, 24.0F}
         };

         for (float[] var8 : var4) {
            if (a(var2, var3, 37.0F, 22.0F, var8[2], var8[3], var8[0], var8[1], 3.2F, 0.6F) >= 0.0F) {
               return -15464929;
            }
         }

         return 0;
      }
   );
   private static final ClickGuiScreen.I_p f_ew = new ClickGuiScreen.I_p(
      "branch",
      1.5F,
      (var0, var1) -> {
         float var2 = var0 * 96.0F;
         float var3 = var1 * 64.0F;
         float[][] var4 = new float[][]{
            {30.0F, 13.0F, 5.5F},
            {48.0F, 23.0F, 6.5F},
            {63.0F, 23.0F, 4.8F},
            {80.0F, 30.0F, 5.5F},
            {57.0F, 41.0F, 5.5F},
            {71.0F, 52.0F, 4.8F},
            {16.0F, 8.0F, 4.5F},
            {90.0F, 34.0F, 3.6F}
         };

         for (float[] var8 : var4) {
            float var9 = var2 - var8[0];
            float var10 = var3 - var8[1];
            float var11 = (float)a((double)var9, (double)var10);
            if (var11 < var8[2] * 0.28F) {
               return -278748;
            }

            float var12 = (float)Math.atan2(var10, var9) + var8[0];
            float var13 = var8[2] * (0.78F + 0.22F * (float)Math.cos(var12 * 5.0F));
            if (var11 < var13) {
               return com.duelsenjoyer.client.theme.ThemeManager.a(-6927, -757066, c(var11 / var13) * 0.75F);
            }
         }

         return !(a(var2, var3, 0.0F, 4.0F, 40.0F, 14.0F, 94.0F, 31.0F, 4.5F, 1.2F) >= 0.0F)
               && !(a(var2, var3, 42.0F, 20.0F, 54.0F, 38.0F, 72.0F, 53.0F, 2.4F, 0.9F) >= 0.0F)
            ? 0
            : -12901840;
      }
   );
   private static final float[][] f_ex = new float[][]{
      {0.0F, -3.0F, 0.0F, 1.0F, 5.5F}, {1.0F, 2.0F, 0.0F, -1.0F, 4.5F}, {0.6F, 0.0F, 0.0F, -5.0F, 3.2F}, {0.3F, 0.0F, 1.0F, 1.5F, 3.0F}
   };
   private static Identifier f_ey;
   private static int f_ez;
   private static final int f_eA = 5;
   private static final int f_eB = 10;
   private static final int[] f_eC = new int[]{-45730, -11930, -11870592, -10443270, -757066};
   private static final int[] f_eD = new int[]{-137590, -757066, -9967367, -5770288, -3885571, -148876};
   private float f_eE;
   private float f_eF;
   private boolean f_eG;
   private float f_eH;
   private float f_eI;
   private long f_eJ;
   private float f_eK;
   private float f_eL;
   private static final ClickGuiScreen.I_p f_eM = new ClickGuiScreen.I_p("sparkle", 1.0F, (var0, var1) -> {
      float var2 = Math.abs(var0 - 0.5F) * 2.0F;
      float var3 = Math.abs(var1 - 0.5F) * 2.0F;
      float var4 = 1.0F - ((float)Math.sqrt(var2) + (float)Math.sqrt(var3));
      float var5 = (float)a((double)var2, (double)var3);
      float var6 = c(1.0F - var5 / 0.42F);
      float var7 = Math.max(c(var4 * 3.5F), 0.55F * var6 * var6);
      return Math.round(var7 * 255.0F) << 24 | 16777215;
   });
   private static final ClickGuiScreen.I_p f_eN = new ClickGuiScreen.I_p("planet", 1.6F, (var0, var1) -> {
      float var2 = var0 * 64.0F - 32.0F;
      float var3 = var1 * 40.0F - 20.0F;
      float var4 = 11.5F;
      float var5 = (float)a((double)var2, (double)var3);
      float var6 = var2 * 0.94F + var3 * 0.34F;
      float var7 = -var2 * 0.34F + var3 * 0.94F;
      float var8 = (float)a((double)var6, (double)(var7 / 0.3F));
      boolean var9 = var8 > 15.0F && var8 < 24.0F && (!(var8 > 19.2F) || !(var8 < 20.2F));
      if (!var9 || !(var7 > 0.0F) && !(var5 > var4)) {
         if (var5 <= var4) {
            float var13 = (float)Math.sin(var3 * 0.85F + 0.6 * Math.sin(var2 * 0.25F));
            int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(-3681538, -8286984, 0.5F + 0.5F * var13);
            float var12 = c(0.5F - 0.5F * (var2 * 0.6F + var3 * 0.8F) / var4);
            return b(var14, 0.22F * var12 - 0.55F * c(var5 / var4 - 0.55F) * (1.0F - var12));
         } else {
            return 0;
         }
      } else {
         float var10 = (var8 - 15.0F) / 9.0F;
         int var11 = com.duelsenjoyer.client.theme.ThemeManager.a(-920071, -7035976, var10 * 0.7F + (var8 < 17.0F ? 0.3F : 0.0F));
         return (var7 > 0.0F ? 235 : 190) << 24 | var11 & 16777215;
      }
   });
   private static final ClickGuiScreen.I_p f_eO = new ClickGuiScreen.I_p("whale", 2.6F, (var0, var1) -> a(false, var0, var1));
   private static final ClickGuiScreen.I_p f_eP = new ClickGuiScreen.I_p("sun_hat", 1.0F, (var0, var1) -> {
      float var2 = var0 * 64.0F;
      float var3 = var1 * 64.0F;
      boolean var4 = b(var2, var3, 32.0F, 44.0F, 30.5F, 9.5F);
      boolean var5 = b(var2, var3, 32.0F, 39.0F, 15.0F, 17.0F) && var3 <= 43.0F;
      float var6 = (float)a((double)(var2 - 41.5F), (double)(var3 - 35.5F));
      if (var6 < 1.7F) {
         return -139193;
      }

      if (var6 < 4.8F) {
         double var7 = Math.atan2(var3 - 35.5F, var2 - 41.5F);
         if (var6 < 3.2F + 1.6F * (float)Math.abs(Math.cos(var7 * 2.5))) {
            return com.duelsenjoyer.client.theme.ThemeManager.a(-757066, -274456, var6 / 4.8F);
         }
      }

      if (!var5 && a(var2, var3, 46.0F, 37.0F, 52.0F, 42.0F, 50.0F, 53.0F, 1.8F, 1.1F) >= 0.0F) {
         return -15419226;
      }

      if (var5 && var3 > 32.5F && var3 < 38.5F) {
         return b(-13773633, -0.25F * c((var2 - 30.0F) / 16.0F));
      }

      if (!var5 && !var4) {
         return 0;
      }

      float var9 = (float)Math.sin(var2 * 1.6F) * (float)Math.sin(var3 * 1.6F);
      int var8 = com.duelsenjoyer.client.theme.ThemeManager.a(-468594, -2512805, c((var2 - 20.0F) / 30.0F) * 0.6F + (var5 ? 0.0F : 0.12F));
      if (!var5 && var3 > 47.0F) {
         var8 = b(var8, -0.18F);
      }

      return b(var8, var9 > 0.3F ? 0.1F : (var9 < -0.3F ? -0.08F : 0.0F));
   });
   private static final float f_eQ = 0.7F;
   private static final int[] f_eR = new int[]{-10262799, -757066, -14494738, -7643914};
   private static final int[] f_eS = new int[]{-1, -3681538, -1906448, -274456, -4528387};
   private static final int[] f_eT = new int[]{-5214977, -36952, -16051};
   private static final ClickGuiScreen.I_p[] f_eU = new ClickGuiScreen.I_p[]{
      new ClickGuiScreen.I_p("foil_star", 1.0F, (var0, var1) -> b(var0, var1, 0.5F, 0.53F, 0.48F) ? (var0 + var1 < 0.95F ? -1 : -2302756) : 0),
      new ClickGuiScreen.I_p("foil_heart", 1.0F, (var0, var1) -> a(var0, var1, 0.5F, 0.5F, 0.46F) ? (var0 < 0.5F ? -1 : -2302756) : 0),
      new ClickGuiScreen.I_p("foil_play", 1.0F, (var0, var1) -> a(var0, var1, 0.16F, 0.06F, 0.16F, 0.94F, 0.94F, 0.5F) ? (var1 < 0.5F ? -1 : -2302756) : 0),
      new ClickGuiScreen.I_p("foil_note", 1.0F, (var0, var1) -> g(var0, var1) ? -1 : 0)
   };
   private static final ClickGuiScreen.I_p[] f_eV = new ClickGuiScreen.I_p[]{
      new ClickGuiScreen.I_p("charm_play", 1.3F, (var0, var1) -> {
         float var2 = var0 * 1.3F;
         if (!a(var2, var1, 0.02F, 0.08F, 1.28F, 0.96F, 0.24F)) {
            return 0;
         } else {
            return a(var2, var1, 0.48F, 0.29F, 0.48F, 0.75F, 0.92F, 0.52F) ? -1 : a(a(var2, var1, 0.11F, 0.17F, 1.19F, 0.87F, 0.17F), var1, -34146, -2613417);
         }
      }),
      new ClickGuiScreen.I_p("charm_heart", 1.0F, (var0, var1) -> {
         if (!a(var0, var1, 0.5F, 0.54F, 0.47F)) {
            return 0;
         } else {
            return b(var0, var1, 0.3F, 0.34F, 0.08F, 0.06F) ? -1 : a(a(var0, var1, 0.5F, 0.53F, 0.375F), var1, -25404, -1885570);
         }
      }),
      new ClickGuiScreen.I_p(
         "charm_camera",
         1.25F,
         (var0, var1) -> {
            float var2 = var0 * 1.25F;
            if (!a(var2, var1, 0.02F, 0.2F, 1.23F, 0.96F, 0.13F) && !a(var2, var1, 0.4F, 0.04F, 0.85F, 0.4F, 0.08F)) {
               return 0;
            } else {
               float var3 = (float)a((double)(var2 - 0.625F), (double)(var1 - 0.59F));
               if (var3 < 0.28F) {
                  return a((double)(var2 - 0.55F), (double)(var1 - 0.5F)) < 0.06
                     ? -1
                     : (var3 < 0.2F ? com.duelsenjoyer.client.theme.ThemeManager.a(-8399617, -14013318, var3 / 0.2F) : -7520);
               } else {
                  return a(var2, var1, 0.96F, 0.3F, 1.12F, 0.41F, 0.03F)
                     ? -2346
                     : a(a(var2, var1, 0.1F, 0.28F, 1.15F, 0.88F, 0.08F) || a(var2, var1, 0.48F, 0.12F, 0.77F, 0.4F, 0.04F), var1, -3695617, -9751095);
               }
            }
         }
      ),
      new ClickGuiScreen.I_p(
         "charm_star",
         1.0F,
         (var0, var1) -> {
            if (!b(var0, var1, 0.5F, 0.53F, 0.5F)) {
               return 0;
            } else {
               return b(var0, var1, 0.5F, 0.53F, 0.36F)
                  ? com.duelsenjoyer.client.theme.ThemeManager.a(-3132, -19154, var1)
                  : com.duelsenjoyer.client.theme.ThemeManager.a(-1529542, -4885484, var1);
            }
         }
      ),
      new ClickGuiScreen.I_p(
         "charm_clapper",
         1.2F,
         (var0, var1) -> {
            float var2 = var0 * 1.2F;
            if (a(var2, var1, 0.03F, 0.42F, 1.17F, 0.97F, 0.07F)) {
               return a(var2, var1, 0.48F, 0.54F, 0.48F, 0.85F, 0.78F, 0.695F)
                  ? -11654
                  : a(a(var2, var1, 0.11F, 0.48F, 1.09F, 0.89F, 0.04F), var1, -10861168, -14214583);
            } else {
               float var3 = var1 + (var2 - 0.05F) * 0.22F;
               if (var2 > 0.05F && var2 < 1.15F && var3 > 0.2F && var3 < 0.4F) {
                  return Math.floorMod((int)Math.floor((var2 + var1 * 0.8F) / 0.18F), 2) == 0 ? -2852 : -12965786;
               } else {
                  return 0;
               }
            }
         }
      ),
      new ClickGuiScreen.I_p("charm_note", 1.0F, (var0, var1) -> g(var0, var1) ? com.duelsenjoyer.client.theme.ThemeManager.a(-3905, -20434, var1) : 0)
   };
   private static final ClickGuiScreen.I_p f_eW = new ClickGuiScreen.I_p("media_reel", 1.0F, (var0, var1) -> {
      float var2 = var0 - 0.5F;
      float var3 = var1 - 0.5F;
      float var4 = (float)a((double)var2, (double)var3);
      if (var4 > 0.49F) {
         return 0;
      }

      if (var4 > 0.42F) {
         return com.duelsenjoyer.client.theme.ThemeManager.a(-5714, -3569118, var1);
      }

      if (var4 < 0.055F) {
         return -14017459;
      }

      for (int var5 = 0; var5 < 5; var5++) {
         double var6 = 6.283185307179586 * var5 / 5.0;
         if (a(var2 - Math.cos(var6) * 0.255, var3 - Math.sin(var6) * 0.255) < 0.105) {
            return -1340469453;
         }
      }

      return com.duelsenjoyer.client.theme.ThemeManager.a(-2508545, -8763946, var1);
   });
   private static Identifier f_eX;
   private static int f_eY;
   private static final int f_eZ = 12;
   private static final float[] f_fa = new float[2];
   private float[] f_fb = new float[0];
   private float[] f_fc = new float[0];
   private float[] f_fd = new float[0];
   private long f_fe = -9223372036854775808L;
   private static final int[] f_ff = new int[]{-429290, -2349530, -340971, -4959479, -680437};
   private static final int[] f_fg = new int[]{-340971, -757066, -10443270, -11870592, -298619};
   private static final int[] f_fh = new int[]{-19641, -33185, -8054, -24918};
   private final float[] f_fi = new float[32];
   private final float[] f_fj = new float[32];
   private long f_fk;
   private static final int[] f_fl = new int[]{-10556716, -9967367, -1004548};
   private static final int[] f_fm = new int[]{-3343375, -3147010, -333569};
   private static final int[] f_fn = new int[]{-10556716, -1004548, -3885571, -5901316, -274456};
   private static final ClickGuiScreen.I_p f_fo = new ClickGuiScreen.I_p(
      "synth_car",
      3.0F,
      (var0, var1) -> {
         float var2 = var0 * 90.0F;
         float var3 = var1 * 30.0F;
         boolean var4 = a((double)(var2 - 20.0F), (double)(var3 - 23.0F)) < 5.5 || a((double)(var2 - 70.0F), (double)(var3 - 23.0F)) < 5.5;
         if (var4) {
            float var7 = (float)Math.min(a((double)(var2 - 20.0F), (double)(var3 - 23.0F)), a((double)(var2 - 70.0F), (double)(var3 - 23.0F)));
            return var7 < 2.4F ? -9967367 : -16317683;
         } else {
            boolean var5 = var3 > 13.0F
               && var3 < 23.5F
               && var2 > 3.0F + (var3 < 17.0F ? (17.0F - var3) * 0.6F : 0.0F)
               && var2 < 88.0F - (var3 < 18.0F ? (18.0F - var3) * 2.6F : 0.0F);
            boolean var6 = a(var2, var3, 26.0F, 13.5F, 40.0F, 5.0F, 62.0F, 13.5F) || a(var2, var3, 40.0F, 5.0F, 58.0F, 5.5F, 62.0F, 13.5F);
            if (!var5 && !var6) {
               return 0;
            } else if (var6 && var3 < 12.8F && (var2 > 29.0F && var2 < 47.0F || var2 > 49.0F && var2 < 60.0F) && var3 > 6.2F) {
               return com.duelsenjoyer.client.theme.ThemeManager.a(-9967367, -13554047, c((var3 - 6.0F) / 7.0F));
            } else {
               return var5 && Math.abs(var3 - 16.5F) < 0.6F ? -757066 : com.duelsenjoyer.client.theme.ThemeManager.a(-14020536, -16055274, c((var3 - 8.0F) / 16.0F));
            }
         }
      }
   );
   private static final ClickGuiScreen.I_p f_fp = new ClickGuiScreen.I_p(
      "sleigh",
      3.2F,
      (var0, var1) -> {
         float var2 = var0 * 96.0F;
         float var3 = var1 * 30.0F;
         if (a(var2, var3, 4.0F, 26.0F, 20.0F, 29.0F, 32.0F, 22.0F, 0.9F, 0.9F) >= 0.0F) {
            return -1720197;
         }

         if (!a(var2, var3, 6.0F, 14.0F, 6.0F, 24.0F, 30.0F, 24.0F) && !a(var2, var3, 6.0F, 14.0F, 30.0F, 24.0F, 28.0F, 16.0F)) {
            if (b(var2, var3, 10.0F, 11.0F, 5.5F, 5.0F)) {
               return -7644629;
            }

            if (b(var2, var3, 20.0F, 12.0F, 4.0F, 4.5F)) {
               return -4645860;
            }

            if (b(var2, var3, 21.0F, 6.5F, 2.4F, 2.4F)) {
               return -138552;
            }

            if (a(var2, var3, 18.5F, 5.0F, 23.5F, 5.0F, 17.0F, 1.0F)) {
               return -4645860;
            }

            if (m_a_6f(var2, var3, 30.0F, 18.0F, 86.0F, 13.0F) < 0.5F) {
               return -7035976;
            }

            int var4 = 0;

            while (var4 < 2) {
               float var5 = 46.0F + var4 * 25.0F;
               if (!b(var2, var3, var5 + 7.0F, 14.0F, 7.5F, 3.6F)
                  && !(a(var2, var3, var5 + 13.0F, 13.0F, var5 + 16.0F, 9.0F, var5 + 17.0F, 6.5F, 1.6F, 1.3F) >= 0.0F)
                  && !b(var2, var3, var5 + 18.5F, 6.0F, 2.6F, 1.6F)) {
                  if (!(m_a_6f(var2, var3, var5 + 2.0F, 16.0F, var5 - 1.0F, 22.0F) < 0.8F)
                     && !(m_a_6f(var2, var3, var5 + 4.0F, 16.0F, var5 + 6.0F, 22.5F) < 0.8F)
                     && !(m_a_6f(var2, var3, var5 + 10.0F, 16.0F, var5 + 14.0F, 21.0F) < 0.8F)
                     && !(m_a_6f(var2, var3, var5 + 12.0F, 16.0F, var5 + 11.0F, 22.5F) < 0.8F)) {
                     if (!(m_a_6f(var2, var3, var5 + 17.0F, 5.0F, var5 + 15.0F, 1.0F) < 0.5F)
                        && !(m_a_6f(var2, var3, var5 + 16.0F, 2.5F, var5 + 13.5F, 1.5F) < 0.45F)
                        && !(m_a_6f(var2, var3, var5 + 18.5F, 5.0F, var5 + 20.0F, 1.2F) < 0.5F)) {
                        var4++;
                        continue;
                     }

                     return -2702427;
                  }

                  return -11915750;
               }

               return var4 == 1 && a((double)(var2 - var5 - 21.0F), (double)(var3 - 6.0F)) < 1.2 ? -45747 : -9747930;
            }

            return 0;
         } else {
            return com.duelsenjoyer.client.theme.ThemeManager.a(-2349530, -8446691, c((var3 - 14.0F) / 10.0F));
         }
      }
   );
   private static final ClickGuiScreen.I_p f_fq = new ClickGuiScreen.I_p("witch", 2.0F, (var0, var1) -> {
      float var2 = var0 * 60.0F;
      float var3 = var1 * 30.0F;
      if (m_a_6f(var2, var3, 6.0F, 22.0F, 56.0F, 18.0F) < 0.9F) {
         return -10798562;
      } else if (a(var2, var3, 0.0F, 18.0F, 0.0F, 27.0F, 10.0F, 22.0F)) {
         return -5207984;
      } else if (a(var2, var3, 22.0F, 22.0F, 38.0F, 20.5F, 30.0F, 9.0F)) {
         return -14805712;
      } else if (a(var2, var3, 14.0F, 20.0F, 26.0F, 21.0F, 26.0F, 11.0F)) {
         return -9623335;
      } else if (b(var2, var3, 32.0F, 8.5F, 2.6F, 2.6F)) {
         return -7934036;
      } else if (!a(var2, var3, 28.0F, 6.5F, 37.0F, 6.5F, 29.0F, -2.0F) && !b(var2, var3, 32.5F, 6.6F, 6.5F, 1.0F)) {
         return m_a_6f(var2, var3, 33.0F, 13.0F, 42.0F, 19.0F) < 1.0F ? -14805712 : 0;
      } else {
         return -15594721;
      }
   });
   private static final int f_fr = 192;
   private static final int f_fs = 0;
   private static final int f_ft = 1;
   private static final int f_fu = 2;
   private static final int f_fv = 3;
   private static final int f_fw = 4;
   private static final int f_fx = 5;
   private static final int f_fy = 6;
   private static final int f_fz = 7;
   private static final int f_fA = 8;
   private static final int f_fB = 9;
   private static final int f_fC = 10;
   private final float[] f_fD = new float[192];
   private final float[] f_fE = new float[192];
   private final float[] f_fF = new float[192];
   private final float[] f_fG = new float[192];
   private final float[] f_fH = new float[192];
   private final float[] f_fI = new float[192];
   private final float[] f_fJ = new float[192];
   private final float[] f_fK = new float[192];
   private final int[] f_fL = new int[192];
   private final int[] f_fM = new int[192];
   private int f_fN;
   private long f_fO;
   private static final float f_fP = 4.408125F;
   private static final int f_fQ = 256;
   private static final Map<String, Identifier[]> f_fR = new HashMap<>();
   private String f_fS;
   private long f_fT;
   private static final Map<Integer, Identifier> f_fU = new HashMap<>();
   private static final int f_fV = 78;
   private static final int f_fW = 6;
   private static final int f_fX = 24;
   private static final float f_fY = 4.2F;
   private static final String[] f_fZ = new String[]{"Feel", "the", "night", "sky"};
   private static final float[][] f_ga = new float[][]{
      {-0.62F, -3.0F, -0.16F, 1.0F}, {-0.08F, 8.0F, 0.12F, 0.85F}, {0.22F, -7.0F, 0.06F, 1.12F}, {0.74F, 7.0F, -0.18F, 1.0F}
   };
   private static final float[] f_gb = new float[]{
      0.1F, 0.22F, 0.28F, 0.78F, 0.47F, 0.14F, 0.66F, 0.7F, 0.84F, 0.24F, 0.93F, 0.82F, 0.19F, 0.52F, 0.58F, 0.88F
   };
   private final float[] f_gc = new float[f_fZ.length];
   private final float[] f_gd = new float[f_fZ.length];
   private float f_ge = 1.0F;
   private Class<?> f_gf;
   private Object[] f_gg = new Object[0];
   private final Map<Object, Object[]> f_gh = new HashMap<>();
   private final int[] f_gi = new int[3];
   private boolean f_gj;
   private static final float[] f_gk = new float[]{0.25F, 0.9F, 0.5F, 0.75F};
   private static final int f_gl = 108;
   private static final int f_gm = 78;
   private final com.duelsenjoyer.client.util.pet.PetD[] f_gn = new com.duelsenjoyer.client.util.pet.PetD[Pets.I_a.values().length];
   private final boolean[] f_go = new boolean[this.f_gn.length];
   private final com.duelsenjoyer.client.util.pet.PetC f_gp = new com.duelsenjoyer.client.util.pet.PetC();
   private final ClickGuiScreen.I_k f_gq = new ClickGuiScreen.I_k();
   private final Map<Object, Object[]> f_gr = new HashMap<>();
   private static final int f_gs = 112;
   private static final int f_gt = 82;
   private final com.duelsenjoyer.client.util.combat.CombatB f_gu = new com.duelsenjoyer.client.util.combat.CombatB();
   private final com.duelsenjoyer.client.util.combat.CombatA.I_a f_gv = new com.duelsenjoyer.client.util.combat.CombatA.I_a();
   private final ClickGuiScreen.I_a f_gw = new ClickGuiScreen.I_a();
   private final Map<Object, Object[]> f_gx = new HashMap<>();
   private final Map<Object, float[]> f_gy = new HashMap<>();
   private static final int f_gz = 92;
   private static final int f_gA = 6;
   private static final int f_gB = 24;
   private static final int f_gC = 60;
   private static final float f_gD = 3.4F;
   private static final float f_gE = 0.55F;
   private static final String[] f_gF = new String[]{
      "Lightning", "SoulAscend", "Shatter", "Firework", "BlackHole", "PetalStorm", "Disintegrate", "Eliminated", "HaloWings", "ThemeSpecial"
   };
   private final Map<Object, Object[]> f_gG = new HashMap<>();
   private Class<?> f_gH;
   private Object[] f_gI = new Object[0];
   private static final Map<Object, String> f_gJ = new HashMap<>();
   private static final Map<Integer, Identifier> f_gK = new HashMap<>();
   private final Map<Object, ClickGuiScreen.I_t> f_gL = new HashMap<>();
   private boolean f_gM;
   private boolean f_gN;
   private float f_gO;
   private boolean f_gP;
   private boolean f_gQ;
   private boolean f_gR;

   private static void c() {
      long var0 = Util.getMillis();
      float var2 = f_bg == 0L ? 1.0F : Math.min(0.12F, (float)(var0 - f_bg) / 1000.0F);
      f_bg = var0;
      float var3 = 1.0F - (float)Math.exp(-var2 * 13.0F);
      f_a = a(f_a, com.duelsenjoyer.client.theme.ThemeManager.f_d, var3);
      f_e = a(f_e, com.duelsenjoyer.client.theme.ThemeManager.f_f, var3);
      f_f = a(f_f, com.duelsenjoyer.client.theme.ThemeManager.f_g, var3);
      f_g = a(f_g, com.duelsenjoyer.client.theme.ThemeManager.f_h, var3);
      f_h = a(f_h, com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.f_f, com.duelsenjoyer.client.theme.ThemeManager.f_e, 0.45F), var3);
      f_i = a(f_i, com.duelsenjoyer.client.theme.ThemeManager.f_i, var3);
      f_j = a(f_j, com.duelsenjoyer.client.theme.ThemeManager.f_j, var3);
      f_k = a(f_k, com.duelsenjoyer.client.theme.ThemeManager.f_k, var3);
      f_l = a(f_l, com.duelsenjoyer.client.theme.ThemeManager.f_k, var3);
      f_b = a(f_b, com.duelsenjoyer.client.theme.ThemeManager.k(), var3);
      f_m = a(f_m, com.duelsenjoyer.client.theme.ThemeManager.l(), var3);
      f_n = a(f_n, com.duelsenjoyer.client.theme.ThemeManager.f_l, var3);
   }

   private static int a(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = Math.round((var0 >>> 24 & 0xFF) + ((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var3);
      int var5 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3);
      int var6 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3);
      int var7 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   private static void b(GuiGraphicsExtractor var0) {
      e(var0).blurBeforeThisStratum();
   }

   private static void d() {
      f_p++;
   }

   private static void c(GuiGraphicsExtractor var0) {
      if (f_p > 0) {
         f_p--;
      }

      if (f_p == 0) {
         d(var0);
      }
   }

   private static void d(GuiGraphicsExtractor var0) {
      com.duelsenjoyer.client.util.QuadBatchRenderer var1 = f_o;
      if (var1 != null) {
         f_o = null;
         var1.b(var0);
      }
   }

   private static GuiGraphicsExtractor e(GuiGraphicsExtractor var0) {
      if (f_o != null) {
         d(var0);
      }

      return var0;
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      if (f_p > 0) {
         if (f_o == null) {
            f_o = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 8);
         }

         f_o.a(var0, var1, var2, var3, var4, var5);
      } else {
         var0.fill(var1, var2, var3, var4, var5);
      }
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (f_p > 0) {
         if (f_o == null) {
            f_o = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 8);
         }

         f_o.a(var0, var1, var2, var3, var4, var5, var6);
      } else {
         var0.fillGradient(var1, var2, var3, var4, var5, var6);
      }
   }

   static String a(float var0) {
      int var1 = (int)var0;
      int var2 = Math.round((var0 - var1) * 1000.0F);
      if (var2 == 0) {
         return Integer.toString(var1);
      }

      while (var2 % 10 == 0) {
         var2 /= 10;
      }

      return var1 + "_" + var2;
   }

   public ClickGuiScreen() {
      this((com.duelsenjoyer.client.module.Module)null);
   }

   public ClickGuiScreen(com.duelsenjoyer.client.module.Module var1) {
      super(Component.literal("DuelsEnjoyer"));
      this.f_r = new ArrayList<>();
      this.f_s = new ArrayList<>();
      this.f_u = "";
      this.f_x = Util.getMillis();
      this.f_z = "";
      this.f_H = "";
      this.f_J = 2.0F;
      this.f_bk = ClickGuiScreen.I_r.Modules;
      this.f_bl = "";
      this.f_bm = "";

      for (com.duelsenjoyer.client.module.Category var3 : com.duelsenjoyer.client.module.ModuleManager.c()) {
         for (com.duelsenjoyer.client.module.Module var5 : com.duelsenjoyer.client.module.ModuleManager.a().a(var3)) {
            if (!(var5 instanceof com.duelsenjoyer.client.module.utility.DuelsGui)) {
               this.f_r.add(var3);
               break;
            }
         }
      }

      if (this.f_r.remove(com.duelsenjoyer.client.module.Category.GUI_AND_THEME)) {
         this.f_r.add(com.duelsenjoyer.client.module.Category.GUI_AND_THEME);
      }

      this.f_ak.addAll(this.f_r);
      this.f_ak.add(ClickGuiScreen.I_r.Configs);
      this.f_ak.add(ClickGuiScreen.I_r.Games);
      this.f_ak.add(ClickGuiScreen.I_r.Friends);
      if (com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.utility.DuelsGui.class) != null) {
         this.f_ak.add(ClickGuiScreen.I_r.Menu);
      }

      this.f_al = new int[this.f_ak.size()];
      this.f_am = new int[this.f_ak.size()];
      com.duelsenjoyer.client.module.Category var6 = !this.f_r.contains(com.duelsenjoyer.client.module.Category.DUELS_ENJOYER) && !this.f_r.isEmpty()
         ? this.f_r.get(0)
         : com.duelsenjoyer.client.module.Category.DUELS_ENJOYER;
      this.f_t = f_q != null && this.f_r.contains(f_q) ? f_q : var6;
      if (var1 != null && !(var1 instanceof com.duelsenjoyer.client.module.utility.DuelsGui)) {
         this.f_t = var1.category;
      }

      this.f_A = var1;
   }

   protected void init() {
      if (!this.f_aI) {
         this.f_aI = true;
         this.f_x = Util.getMillis();
         this.f_aH = 0L;
         this.f_bR = 0.0F;
         this.f_bS = true;
         this.f_bU.a(0.0F);
         this.f_bV.a(0.0F);
         this.f_bW.a(0.0F);
         this.f_bX.a(0.0F);
         this.f_ce = this.f_x;
         this.f_cc = 0.0F;
         this.f_cd = 0.0F;
         this.f_bY = f_bQ[e()][8];
         this.f_bZ = f_bQ[e()][9];
         this.f_ca = 0.0F;
         this.f_cb = 0.0F;
         a("open");
      }
   }

   private static int e() {
      return Math.max(0, Math.min(f_bQ.length - 1, com.duelsenjoyer.client.theme.ThemeManager.b().ordinal()));
   }

   private static float a(float var0, float var1, float var2) {
      if (var0 <= 0.0F) {
         return 0.0F;
      }

      float var3 = var1 * var0;
      if (var3 > 14.0F) {
         return 1.0F;
      }

      if (var2 >= 0.999F) {
         return 1.0F - (1.0F + var3) * (float)Math.exp(-var3);
      }

      float var4 = var1 * (float)Math.sqrt(1.0F - var2 * var2);
      float var5 = (float)Math.exp(-var2 * var3);
      return 1.0F - var5 * ((float)Math.cos(var4 * var0) + var2 * var1 / var4 * (float)Math.sin(var4 * var0));
   }

   private static float g(int var0) {
      float var1 = ((var0 * 37 + 11) % 11 - 5) * 1.8F;
      return 55.0F + 300.0F * (1.0F - (float)Math.exp(-0.17F * var0)) + var1;
   }

   private float a(int var1, float var2, float var3) {
      if (this.f_bT) {
         return 1.0F;
      }

      float[] var4 = f_bQ[e()];
      float var5 = (this.f_bR - com.duelsenjoyer.client.theme.ThemeManager.a(g(var1) + var2)) / 1000.0F * i();
      return a(var5, var4[5], Math.min(1.0F, var4[6] * var3));
   }

   private float a(int var1, long var2) {
      return c(this.a(var1, 0.0F, 1.0F) * 1.35F);
   }

   private float h(int var1) {
      return 1.0F - this.a(var1, 0.0F, 1.0F);
   }

   private boolean f() {
      return this.f_aH == 0L && !this.f_bS && this.f_bY >= 0.993F && this.f_bZ < 1.5F && this.f_ca > 0.6F;
   }

   private boolean g() {
      return this.f_aH == 0L && !this.f_bS ? this.f() || this.f_ca > 0.6F || Util.getMillis() - this.f_x >= 180L : false;
   }

   private void h() {
      float[] var1 = f_bQ[e()];
      float var2 = var1[8];
      float var3 = var1[9];
      boolean var4 = this.f_bS;
      float var5 = var4 ? 0.0F : this.f_aE * i();
      float var6;
      float var7;
      float var8;
      float var9;
      if (this.f_aH == 0L) {
         if (!var4) {
            this.f_bR = this.f_bR + this.f_aE * 1000.0F;
         }

         float var10 = var1[0] * 1.0F;
         var6 = this.f_bU.b(1.0F, var10 * var10, 2.0F * var1[1] * var10, var5);
         float var11 = var1[3];
         var7 = this.f_bV.b(1.0F, var11 * var11, 2.0F * var1[4] * var11, var5);
         float var12 = var1[2];
         var8 = this.f_bW.b(1.0F, var12 * var12, 2.0F * var12, var5);
         float var13 = var12 * 1.15F;
         var9 = this.f_bX.b(1.0F, var13 * var13, 2.0F * var13, var5);
         this.f_cc = c(a((this.f_bR - com.duelsenjoyer.client.theme.ThemeManager.a(110.0F)) / 1000.0F * i(), var1[5] * 0.5F, 1.0F));
         this.f_cd = com.duelsenjoyer.client.theme.ThemeManager.b() == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced
            ? 1.0F
            : c(a(this.f_bR / 1000.0F * i(), var1[0] * 0.42F, 1.0F));
      } else {
         float var14 = var1[7];
         float var15 = var14 * var14;
         float var16 = 2.0F * var14;
         var6 = this.f_bU.b(var2 < 1.0F ? (0.97F - var2) / (1.0F - var2) : 1.0F, var15, var16, var5);
         var7 = this.f_bV.b(var3 > 0.0F ? 1.0F - 4.0F / var3 : 1.0F, var15, var16, var5);
         var8 = this.f_bW.b(0.0F, var15, var16, var5);
         float var17 = var14 * 0.85F;
         var9 = this.f_bX.b(0.0F, var17 * var17, 2.0F * var17, var5);
      }

      this.f_bY = var2 + (1.0F - var2) * var6;
      this.f_bZ = var3 * (1.0F - var7);
      this.f_ca = c(var8);
      this.f_cb = c(Math.max(var9, var8));
      if (!var4) {
         this.f_ce = this.f_ce + this.f_aE * 1000.0F * this.f_cd;
      }

      this.f_bS = false;
   }

   private boolean a(long var1) {
      return this.f_aH != 0L && (this.f_ca <= 0.02F || var1 - this.f_aH > 1000L);
   }

   private void a(GuiGraphicsExtractor var1, long var2) {
      if (f_cf != this.f_J && !this.f_cF) {
         f_cf = this.f_J;
         this.q();
         e(var1).enableScissor(0, 0, this.width, this.height);
         e(var1).enableScissor(-4, -4, -2, -2);
         this.f_bT = true;
         this.a(var1, var2, 1.0F);
         this.a(var1, -10000, -10000, var2, 1.0F);
         if (this.f_bC < this.f_bz) {
            this.b(var1, -10000, -10000, var2, 1.0F);
         }

         this.d(var1, -10000, -10000, 1.0F);
         this.d(var1, -10000, -10000, var2, 1.0F);
         this.f_bT = false;
         e(var1).disableScissor();
         e(var1).disableScissor();
         this.f_s.clear();
         this.f_I = null;
         this.f_aD = Util.getMillis();
      }
   }

   public static void a(GuiGraphicsExtractor var0) {
      if (!f_cg) {
         f_cg = true;

         try {
            Minecraft var1 = Minecraft.getInstance();
            ClickGuiScreen var2 = new ClickGuiScreen();
            var2.width = var1.getWindow().getGuiScaledWidth();
            var2.height = var1.getWindow().getGuiScaledHeight();
            long var3 = System.nanoTime();
            var2.f(var0);
            if (f_d) {
               System.out.println("[prof] warm pass " + (System.nanoTime() - var3) / 1000000L + " ms");
            }
         } catch (Throwable var5) {
            if (f_d) {
               var5.printStackTrace();
            }
         }
      }
   }

   private void f(GuiGraphicsExtractor var1) {
      this.p();
      int var2 = this.width;
      int var3 = this.height;
      Matrix3x2fStack var4 = var1.pose();
      var4.pushMatrix();
      var4.scale(this.f_K, this.f_K);
      this.width = this.f_M;
      this.height = this.f_N;
      f_p = 0;
      f_o = null;

      try {
         c();
         this.q();
         this.a(var1, Util.getMillis());
      } finally {
         f_p = 0;
         d(var1);
         this.width = var2;
         this.height = var3;
         var4.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2) {
      if (com.duelsenjoyer.client.theme.ThemeManager.b() != com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced && !(com.duelsenjoyer.client.theme.ThemeManager.e() <= 0.0F)) {
         float var3 = this.f_bR / com.duelsenjoyer.client.theme.ThemeManager.a(760.0F);
         if (!(var3 <= 0.0F) && !(var3 >= 1.0F)) {
            float var4 = (float)Math.sin(3.141592653589793 * var3);
            var4 *= var4;
            float var5 = (this.f_bx + this.f_bz) / 2.0F;
            float var6 = (this.f_by + this.f_bA) / 2.0F + this.f_bZ;
            float var7 = Math.max(this.f_bz - this.f_bx, this.f_bA - this.f_by) * (0.62F + 0.1F * var3);
            this.a(var1, var5, var6, var7, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.4F), 0.13F * var4), var2));
         }
      }
   }

   public void onClose() {
      if (this.f_aH == 0L) {
         this.ac();
         this.ab();
         this.f_aH = Util.getMillis();
         a("close");
      }
   }

   private static float i() {
      return Math.max(0.25F, com.duelsenjoyer.client.theme.ThemeManager.f_z / 100.0F);
   }

   private float b(float var1) {
      return 1.0F - (float)Math.exp(-var1 * com.duelsenjoyer.client.theme.ThemeManager.b().rate * this.f_aE * i());
   }

   private static float c(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   private float d(float var1) {
      return Math.round(var1 * this.f_J) / this.f_J;
   }

   private static float e(float var0) {
      float var1 = 1.0F - c(var0);
      return 1.0F - var1 * var1 * var1;
   }

   private static float f(float var0) {
      float var1 = 1.0F - c(var0);
      return 1.0F - var1 * var1 * var1 * var1 * var1;
   }

   private static float a(long var0, long var2) {
      float var4 = (float)(var2 - var0) / 1000.0F * i() / com.duelsenjoyer.client.theme.ThemeManager.b().duration;
      return !(var4 < 0.0F) && !(var4 > 0.9F) ? (float)(Math.exp(-var4 * 7.0F) * Math.sin(var4 * 21.0F)) : 0.0F;
   }

   private float m_a_obj(Object var1, int var2, long var3) {
      long[] var5 = this.f_aV.get(var1);
      if (var5 == null) {
         this.f_aV.put(var1, new long[]{var2, 0L});
         return 1.0F;
      }

      if (var5[0] != var2) {
         var5[0] = var2;
         var5[1] = var3;
      }

      return var5[1] == 0L ? 1.0F : 1.0F + 0.32F * a(var5[1], var3);
   }

   private ClickGuiScreen.I_o a(Object var1) {
      return this.f_W.computeIfAbsent(var1, var0 -> new ClickGuiScreen.I_o());
   }

   private int j() {
      return this.f_bt;
   }

   private int k() {
      return this.f_bv;
   }

   private int l() {
      return this.f_bu;
   }

   private int m() {
      return this.f_bw;
   }

   private List<com.duelsenjoyer.client.module.Module> n() {
      int var1 = com.duelsenjoyer.client.module.ModuleManager.a().b().size();
      if (this.f_ao == this.f_t && this.f_u.equals(this.f_ap) && this.f_aq == var1 && this.f_at == com.duelsenjoyer.client.theme.ThemeManager.f_F) {
         return this.f_an;
      }

      this.f_an.clear();
      this.f_ar = 0;
      this.f_as = 0;
      if (this.f_u.isEmpty()) {
         for (com.duelsenjoyer.client.module.Module var3 : com.duelsenjoyer.client.module.ModuleManager.a().a(this.f_t)) {
            if (!(var3 instanceof com.duelsenjoyer.client.module.utility.DuelsGui)) {
               this.f_an.add(var3);
            }
         }

         this.f_an.sort(f_aC);
         int var6 = 0;

         for (int var8 = 0; var8 < this.f_an.size(); var8++) {
            com.duelsenjoyer.client.module.Module var4 = this.f_an.get(var8);
            if (com.duelsenjoyer.client.theme.ThemeManager.a(var4.name)) {
               this.f_an.remove(var8);
               this.f_an.add(var6++, var4);
            }
         }

         int var9 = var6;

         for (int var12 = var6; var12 < this.f_an.size(); var12++) {
            com.duelsenjoyer.client.module.Module var5 = this.f_an.get(var12);
            if (var5.isActive()) {
               this.f_an.remove(var12);
               this.f_an.add(var9++, var5);
            }
         }

         this.f_as = var6;
         this.f_ar = var9 - var6;
      } else {
         String var7 = this.f_u.toLowerCase(Locale.ROOT);

         for (com.duelsenjoyer.client.module.Module var13 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
            if (!(var13 instanceof com.duelsenjoyer.client.module.utility.DuelsGui) && (var13.title.toLowerCase(Locale.ROOT).contains(var7) || var13.name.contains(var7))) {
               this.f_an.add(var13);
            }
         }

         this.f_an.sort(f_aC);
         int var11 = 0;

         for (int var14 = 0; var14 < this.f_an.size(); var14++) {
            com.duelsenjoyer.client.module.Module var15 = this.f_an.get(var14);
            if (com.duelsenjoyer.client.theme.ThemeManager.a(var15.name)) {
               this.f_an.remove(var14);
               this.f_an.add(var11++, var15);
            }
         }
      }

      this.f_ao = this.f_t;
      this.f_at = com.duelsenjoyer.client.theme.ThemeManager.f_F;
      this.f_ap = this.f_u;
      this.f_aq = var1;
      return this.f_an;
   }

   private List<Object> o() {
      List var1 = this.f_aj;
      var1.clear();
      var1.add("about");
      var1.add("h:Keybind");
      var1.add("bind");
      if (!(this.f_A instanceof com.duelsenjoyer.client.module.utility.DuelsGui)) {
         var1.add("release");
         var1.add("tsound");
      }

      for (com.duelsenjoyer.client.setting.SettingGroup var3 : this.f_A.settings) {
         int var4 = var1.size();
         var1.add(var3);

         for (com.duelsenjoyer.client.setting.Setting var6 : var3) {
            if (var6.isVisible()) {
               var1.add(var6);
            }
         }

         if (var1.size() == var4 + 1) {
            var1.remove(var4);
         }
      }

      return var1;
   }

   private String a(String var1, int var2) {
      if (this.f_av != com.duelsenjoyer.client.Lang.a()) {
         this.f_av = com.duelsenjoyer.client.Lang.a();
         this.f_au.clear();
      }

      Map var3 = this.f_au.computeIfAbsent(var1, var0 -> new HashMap<>());
      String var4 = (String)var3.get(var2);
      if (var4 == null) {
         if (var3.size() > 256) {
            var3.clear();
         }

         var4 = com.duelsenjoyer.client.Lang.a(var1, var2);
         var3.put(var2, var4);
      }

      return var4;
   }

   private static String i(int var0) {
      if (var0 >= 0 && var0 < f_aB.length) {
         String var1 = f_aB[var0];
         if (var1 == null) {
            var1 = f_aB[var0] = String.valueOf(var0);
         }

         return var1;
      } else {
         return String.valueOf(var0);
      }
   }

   private String a(Keybind var1) {
      int var2 = (var1.f() * 2 + (var1.e() ? 1 : 0)) * 64 + com.duelsenjoyer.client.Lang.a().ordinal();
      String var3 = this.f_aA.get(var2);
      if (var3 == null) {
         String var4 = var1.toString();
         var3 = var4.startsWith("Mouse ") && Character.isDigit(var4.charAt(6))
            ? com.duelsenjoyer.client.Lang.a("Mouse") + var4.substring(5)
            : com.duelsenjoyer.client.Lang.a(var4);
         this.f_aA.put(var2, var3);
      }

      return var3;
   }

   private static int b(Object var0) {
      return var0 instanceof com.duelsenjoyer.client.setting.SettingGroup ? 26 : 24;
   }

   private void p() {
      Window var1 = this.minecraft.getWindow();
      this.f_L = Math.max(1, var1.getGuiScale());
      int var2 = Math.max(1, var1.getWidth());
      int var3 = Math.max(1, var1.getHeight());
      float var4 = Math.min(var2 * 0.88F / 700.0F, var3 * 0.88F / 400.0F);
      int var5 = 0;

      for (int var6 = 0; var6 < f_c.length; var6++) {
         if (f_c[var6] <= var4 + 0.001F) {
            var5 = var6;
         }
      }

      this.f_J = f_c[var5];
      this.f_K = this.f_J / this.f_L;
      this.f_M = (int)Math.ceil(var2 / this.f_J);
      this.f_N = (int)Math.ceil(var3 / this.f_J);
      int var8 = var5;
      if (var8 != this.f_T || this.f_R == Style.EMPTY) {
         this.f_T = var8;
         String var7 = a(f_c[var5]);
         this.f_R = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "ui" + var7)));
         this.f_S = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "bold" + var7)));
         this.f_U = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "title" + var7)));
         this.f_bf.clear();
         this.f_az.clear();
         this.f_ck.clear();
         this.f_cl.clear();
         this.f_aw.clear();
         this.f_ax.clear();
         this.f_ay.clear();
      }
   }

   private double a(double var1) {
      return var1 / this.f_K;
   }

   private double b(double var1) {
      return var1 / this.f_K;
   }

   private void a(GuiGraphicsExtractor var1, Component var2, float var3, float var4, int var5) {
      Matrix3x2fStack var6 = var1.pose();
      float var7 = var6.m00();
      float var8 = var6.m11();
      if (var6.m01() == 0.0F && var6.m10() == 0.0F && var7 > 0.0F && var8 > 0.0F) {
         float var9 = this.f_L;
         float var10 = (var7 * var3 + var6.m20()) * var9;
         float var11 = (var8 * var4 + var6.m21()) * var9;
         var3 += (Math.round(var10) - var10) / (var7 * var9);
         var4 += (Math.round(var11) - var11) / (var8 * var9);
      }

      int var13 = (int)Math.floor(var3);
      int var14 = (int)Math.floor(var4);
      float var15 = var3 - var13;
      float var12 = var4 - var14;
      if (var15 == 0.0F && var12 == 0.0F) {
         e(var1).text(this.font, var2, var13, var14, var5, false);
      } else {
         var6.pushMatrix();
         var6.translate(var15, var12);
         e(var1).text(this.font, var2, var13, var14, var5, false);
         var6.popMatrix();
      }
   }

   private static Component a(Map<String, Component> var0, String var1, Style var2) {
      Component var3 = var0.get(var1);
      if (var3 == null) {
         if (var0.size() > 3000) {
            var0.clear();
         }

         var3 = Component.literal(var1).setStyle(var2);
         var0.put(var1, var3);
      }

      return var3;
   }

   private void a(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         this.a(var1, a(this.f_aw, var2, this.f_R), var3, var4, var5);
      }
   }

   private void b(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
      this.a(var1, var2, var3 - this.b(var2), var4, var5);
   }

   private void c(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         this.a(var1, a(this.f_ax, var2, this.f_S), var3, var4, var5);
      }
   }

   private int b(String var1) {
      Integer var2 = this.f_bf.get(var1);
      if (var2 == null) {
         var2 = this.font.width(Component.literal(var1).setStyle(this.f_R));
         if (this.f_bf.size() > 4096) {
            this.f_bf.clear();
         }

         this.f_bf.put(var1, var2);
      }

      return var2;
   }

   private String b(String var1, int var2) {
      return this.a(var1, var2, false);
   }

   private String c(String var1, int var2) {
      return this.a(var1, var2, true);
   }

   private String a(String var1, int var2, boolean var3) {
      if (var1 == null) {
         return "";
      }

      if ((var3 ? this.a(var1, true) : this.b(var1)) <= var2) {
         return var1;
      }

      Map var4 = var3 ? this.f_cl : this.f_ck;
      ClickGuiScreen.I_s var5 = (ClickGuiScreen.I_s)var4.get(var1);
      if (var5 != null && var5.f_a == var2) {
         return var5.f_b;
      }

      if (var5 == null) {
         if (var4.size() > 2048) {
            var4.clear();
         }

         var5 = new ClickGuiScreen.I_s();
         var4.put(var1, var5);
      }

      var5.f_a = var2;
      var5.f_b = this.a(var1, var2, var3 ? this.f_S : this.f_R);
      return var5.f_b;
   }

   private String a(String var1, int var2, Style var3) {
      int var4 = 0;
      int var5 = var1.length();

      while (var4 < var5) {
         int var6 = (var4 + var5 + 1) / 2;
         if (this.font.width(Component.literal(var1.substring(0, var6) + "…").setStyle(var3)) <= var2) {
            var4 = var6;
         } else {
            var5 = var6 - 1;
         }
      }

      if (var4 > 0 && var4 < var1.length() && Character.isHighSurrogate(var1.charAt(var4 - 1))) {
         var4--;
      }

      String var7 = var1.substring(0, var4).stripTrailing();

      while (!var7.isEmpty() && ",.;:-–—·/|(".indexOf(var7.charAt(var7.length() - 1)) >= 0) {
         var7 = var7.substring(0, var7.length() - 1).stripTrailing();
      }

      return var7 + "…";
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (f_d && this.f_co < 14) {
         long var5 = System.nanoTime();
         f_cm = 0L;
         f_cn = 0L;
         this.a(var1, var2, var3, var4);
         long var7 = System.nanoTime();
         System.out
            .println(
               String.format(
                  "[prof] frame %d gap %.1f ms, menu %.1f ms (warm-up %.1f, backdrop %.1f)",
                  this.f_co,
                  this.f_cp == 0L ? 0.0 : (var5 - this.f_cp) / 1000000.0,
                  (var7 - var5) / 1000000.0,
                  f_cm / 1000000.0,
                  f_cn / 1000000.0
               )
            );
         this.f_cp = var5;
         this.f_co++;
      } else {
         this.a(var1, var2, var3, var4);
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.p();
      int var5 = this.width;
      int var6 = this.height;
      double var7 = var2;
      double var9 = var3;
      Window var11 = this.minecraft.getWindow();
      if (this.minecraft.mouseHandler != null && var11.getScreenWidth() > 0 && var11.getScreenHeight() > 0) {
         var7 = this.minecraft.mouseHandler.xpos() * var11.getWidth() / var11.getScreenWidth() / this.f_L;
         var9 = this.minecraft.mouseHandler.ypos() * var11.getHeight() / var11.getScreenHeight() / this.f_L;
      }

      if (this.f_cF && this.minecraft.level == null) {
         this.extractPanorama(var1, var4);
      }

      Matrix3x2fStack var12 = var1.pose();
      var12.pushMatrix();
      var12.scale(this.f_K, this.f_K);
      this.width = this.f_M;
      this.height = this.f_N;
      f_p = 0;
      f_o = null;

      try {
         this.b(var1, (int)Math.floor(this.a(var7)), (int)Math.floor(this.b(var9)), var4);
      } finally {
         f_p = 0;
         d(var1);
         this.width = var5;
         this.height = var6;
         var12.popMatrix();
      }
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long var5 = Util.getMillis();
      this.f_aE = this.f_aD == 0L ? 0.016666668F : Math.max(0.001F, Math.min(0.05F, (float)(var5 - this.f_aD) / 1000.0F));
      this.f_aD = var5;
      this.h();
      if (this.a(var5)) {
         if (this.f_cF) {
            this.minecraft.gui.setScreen(this.f_cG);
         } else {
            super.onClose();
         }
      } else {
         this.f_aF = var2;
         this.f_aG = var3;
         com.duelsenjoyer.client.util.EntityUtil.a(this, this.f_aH == 0L);
         c();
         this.f_s.clear();
         this.f_I = null;
         this.X();
         if (this.f_B != null) {
            int var7 = var2;
            if (!this.f_cF && !this.f() && this.f_bY > 0.05F) {
               double var8 = (this.f_bx + this.f_bz) / 2.0;
               var7 = (int)Math.floor((var2 - var8) / this.f_bY + var8);
            }

            this.x(var7);
         }

         float var21 = this.f_cb;
         float var22 = this.f_ca;
         a(
            var1,
            0,
            0,
            this.width,
            this.height,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, Math.max(0.25F, com.duelsenjoyer.client.theme.ThemeManager.f_t / 100.0F)), var21)
         );
         if (com.duelsenjoyer.client.theme.ThemeManager.f_s) {
            b(var1);
         }

         if (com.duelsenjoyer.client.theme.ThemeManager.h() != com.duelsenjoyer.client.theme.ThemeManager.I_e.None) {
            long var9 = f_d ? System.nanoTime() : 0L;
            e(var1).enableScissor(0, 0, this.width, this.height);
            this.f((float)var2, (float)var3);
            this.f_eG = true;

            try {
               this.a(var1, com.duelsenjoyer.client.theme.ThemeManager.h(), 0, 0, this.width, this.height, (long)this.f_ce, var21);
            } finally {
               this.f_eG = false;
            }

            e(var1).disableScissor();
            if (f_d) {
               f_cn = System.nanoTime() - var9;
            }
         }

         d();
         a(var1, 0, 0, this.width, Math.max(1, this.height / 3), c(1207959552, var21), 0);
         a(var1, 0, this.height - Math.max(1, this.height / 3), this.width, this.height, 0, c(1610612736, var21));
         int var23 = Math.max(1, this.width / 6);
         this.c(var1, 0.0F, 0.0F, var23, this.height, 0.0F, c(939524096, var21), 0);
         this.c(var1, this.width - var23, 0.0F, this.width, this.height, 0.0F, 0, c(939524096, var21));
         c(var1);
         if (this.f_cF) {
            this.e(var1, var2, var3, var5, var22);
         } else {
            this.q();
            long var10 = f_d ? System.nanoTime() : 0L;
            this.a(var1, var5);
            if (f_d) {
               f_cm = System.nanoTime() - var10;
            }

            this.a(var1, var22);
            Matrix3x2fStack var12 = var1.pose();
            var12.pushMatrix();
            float var13 = this.f_bY;
            float var14 = this.d(this.f_bZ);
            if (Math.abs(var13 - 1.0F) > 1.0E-4F || Math.abs(var14) > 0.001F) {
               float var15 = (this.f_bx + this.f_bz) / 2.0F;
               float var16 = (this.f_by + this.f_bA) / 2.0F;
               var12.translate(var15, var16 + var14);
               var12.scale(var13, var13);
               var12.translate(-var15, -var16);
            }

            this.a(var1, var5, var22);
            this.c(var1, var2, var3, var22);
            int var24 = this.f_X ? -10000 : var2;
            int var25 = this.f_X ? -10000 : var3;
            this.f_aF = var24;
            this.f_aG = var25;
            this.a(var1, var24, var25, var5, var22);
            if (this.f_bC < this.f_bz) {
               this.b(var1, var24, var25, var5, var22);
            } else if (this.f_X) {
               this.f_X = false;
            }

            this.d(var1, var24, var25, var22);
            this.d(var1, var24, var25, var5, var22);
            if (com.duelsenjoyer.client.theme.ThemeManager.f_C) {
               if (com.duelsenjoyer.client.theme.ThemeManager.h() == com.duelsenjoyer.client.theme.ThemeManager.I_e.Snowfall) {
                  this.e(var1, var5, var22);
               } else if (com.duelsenjoyer.client.theme.ThemeManager.h() == com.duelsenjoyer.client.theme.ThemeManager.I_e.Media) {
                  this.g(var1, var5, var22);
               } else {
                  this.a(var1, com.duelsenjoyer.client.theme.ThemeManager.h(), var5, var22);
               }
            }

            this.b(var1, var5, var22);
            this.f_aF = var2;
            this.f_aG = var3;
            this.c(var1, var2, var3, var5, var22);
            boolean var17 = this.f();
            this.a(var1, var2, var3, var5, var17, var22);
            this.c(var1, var5, var22);
            this.d(var1, var5, var22);
            var12.popMatrix();
            if (var17) {
               this.a(var2, var3, var5);
            }

            String var18 = this.f_I != null
               ? this.f_I
               : (
                  this.f_bk == ClickGuiScreen.I_r.Modules && this.f_A == null && this.f_y == null
                     ? com.duelsenjoyer.client.Lang.a("Left click toggle  ·  Right click settings  ·  Type to search")
                     : null
               );
            this.a(var1, var18, var5, var22);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, long var3, float var5) {
      if (!Objects.equals(var2, this.f_aY)) {
         this.f_aZ = this.f_aY;
         this.f_aY = var2;
         this.f_ba = var3;
      }

      float var6 = e((float)(var3 - this.f_ba) / com.duelsenjoyer.client.theme.ThemeManager.a(220.0F));
      int var7 = Math.min(this.height - 11, this.f_bA + 8);
      int var8 = d(f_j, 0.8F);
      Matrix3x2fStack var9 = var1.pose();
      if (this.f_aZ != null && var6 < 1.0F) {
         var9.pushMatrix();
         var9.translate(0.0F, this.d(-3.0F * var6));
         this.d(var1, this.b(this.f_aZ, this.width - 24), this.width / 2, var7, c(var8, var5 * (1.0F - var6)));
         var9.popMatrix();
      }

      if (this.f_aY != null) {
         var9.pushMatrix();
         var9.translate(0.0F, this.d(3.0F * (1.0F - var6)));
         this.d(var1, this.b(this.f_aY, this.width - 24), this.width / 2, var7, c(var8, var5 * var6));
         var9.popMatrix();
      }
   }

   private void q() {
      int var1 = Math.min(700, this.width - 24);
      int var2 = Math.min(400, this.height - 36);
      this.f_bx = (this.width - var1) / 2;
      this.f_bz = this.f_bx + var1;
      this.f_by = Math.max(6, (this.height - var2) / 2 - 6);
      this.f_bA = this.f_by + var2;
      this.f_bB = this.f_bx + (var1 >= 520 ? 132 : 108);
      this.f_bC = var1 >= 580 ? this.f_bz - 146 : this.f_bz;
   }

   private int r() {
      return this.f_bB + 16;
   }

   private int s() {
      return this.f_bC - 16;
   }

   private int t() {
      return this.f_bC >= this.f_bz ? this.f_bz - 36 : this.s();
   }

   private int u() {
      return this.f_by + 60;
   }

   private void a(int var1, int var2, int var3, int var4) {
      this.f_bt = var1;
      this.f_bu = var2;
      this.f_bv = var3;
      this.f_bw = var4;
   }

   private static float g(float var0) {
      return com.duelsenjoyer.client.theme.ThemeManager.f_r ? var0 : Math.min(var0, 2.0F);
   }

   private static int j(int var0) {
      return com.duelsenjoyer.client.theme.ThemeManager.a(var0, -1, 0.3F);
   }

   private float a(Object var1, boolean var2) {
      return this.a(var1, var2, 16.0F, 9.0F);
   }

   private float a(Object var1, boolean var2, float var3, float var4) {
      float var5 = var2 ? 1.0F : 0.0F;
      float[] var6 = this.f_V.get(var1);
      if (var6 == null) {
         var6 = new float[]{var5};
         this.f_V.put(var1, var6);
         return var5;
      }

      float var7 = var6[0];
      if (var7 != var5) {
         var7 += (var5 - var7) * this.b(var2 ? var3 : var4);
         if (Math.abs(var5 - var7) < 0.003F) {
            var7 = var5;
         }

         var6[0] = var7;
      }

      return var7;
   }

   private float a(Object var1, float var2, float var3) {
      float[] var4 = this.f_V.get(var1);
      if (var4 == null) {
         var4 = new float[]{var2};
         this.f_V.put(var1, var4);
         return var2;
      }

      float var5 = var4[0];
      if (var5 != var2) {
         var5 += (var2 - var5) * this.b(var3);
         if (Math.abs(var2 - var5) < 5.0E-4F) {
            var5 = var2;
         }

         var4[0] = var5;
      }

      return var5;
   }

   private int h(float var1) {
      float var2 = c((var1 - this.f_by) / Math.max(1, this.f_bA - this.f_by));
      return com.duelsenjoyer.client.theme.ThemeManager.a(this.v(), this.w(), var2);
   }

   private int v() {
      return com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_a, f_b, 0.07F), d(-1, (f_a >>> 24) / 255.0F), 0.025F);
   }

   private int w() {
      return com.duelsenjoyer.client.theme.ThemeManager.a(f_a, d(-16777216, (f_a >>> 24) / 255.0F), 0.22F);
   }

   private void a(GuiGraphicsExtractor var1, long var2, float var4) {
      int var5 = this.f_bx;
      int var6 = this.f_by;
      int var7 = this.f_bz;
      int var8 = this.f_bA;
      float var9 = g(16.0F);
      float var10 = com.duelsenjoyer.client.theme.ThemeManager.e();
      this.f(var1, var5 + var9, var6 + var9 + 6.0F, var7 - var9, var8 + 2.0F, 34.0F, c(d(-16777216, 0.3F), var4));
      if (var10 > 0.0F) {
         float var11 = 0.75F + 0.25F * (float)Math.sin(var2 / 1900.0);
         float var12 = Math.max(4.0F, var9 * 0.65F);
         float var13 = this.f_bT ? 1.0F : this.f_cc * (1.0F + 0.35F * (float)Math.sin(3.141592653589793 * this.f_cc));
         this.f(
            var1,
            var5 + var12,
            var6 + var12,
            var7 - var12,
            var8 - var12,
            12.0F + var12,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.35F), Math.min(1.0F, 0.16F * var10 * var11 * var13)), var4)
         );
      }

      this.a(var1, var5, var6, var7, var8, var9, c(this.v(), var4), c(this.w(), var4));
      this.a(var1, var5, var6, this.f_bB, var8, var9, true, false, true, false, c(d(com.duelsenjoyer.client.theme.ThemeManager.f_e, 0.6F), var4));
      if (this.f_bC < var7) {
         this.a(var1, this.f_bC, var6, var7, var8, var9, false, true, false, true, c(d(-16777216, 0.14F), var4));
      }

      this.b(var1, var4);
      if (this.f_bB > var5) {
         this.a(var1, this.f_bB, var6 + 1, this.f_bB + 1.0F / this.f_J, var8 - 1, 0.0F, c(d(-1, 0.09F), var4), c(d(-1, 0.02F), var4));
      }

      if (this.f_bC < var7) {
         this.a(var1, this.f_bC, var6 + 1, this.f_bC + 1.0F / this.f_J, var8 - 1, 0.0F, c(d(-1, 0.09F), var4), c(d(-1, 0.02F), var4));
      }

      this.d(var1, var5, var6, var7, var8, var9, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.3F), 0.12F), var4));
      float var14 = 1.0F / this.f_J;
      int var15 = (var5 + var7) / 2;
      this.c(var1, var5 + 18, var6, var15, var6 + var14, 0.0F, 0, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.25F), 0.3F), var4));
      this.c(var1, var15, var6, var7 - 18, var6 + var14, 0.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.25F), 0.3F), var4), 0);
      ClickGuiThemeHelper.a(this.f_aF, this.f_aG);
      ClickGuiThemeHelper.a(e(var1), var5, var6, var7, var8, var9, this.f_cF ? 40.0F : 52.0F, var14, var2, var4);
   }

   private void b(GuiGraphicsExtractor var1, float var2) {
      int var3 = this.f_bz - this.f_bx;
      int var4 = this.f_bA - this.f_by;
      if (var3 >= 8 && var4 >= 8) {
         float var5 = g(16.0F);
         int var6 = this.f_bB - this.f_bx;
         long var7 = ((var3 * 4099L + var4) * 509L + var6) * 64L + Math.round(var5 * 2.0F);
         if (f_cu != null && f_cu.isDone()) {
            try {
               NativeImage[] var9 = f_cu.get();
               f_cq = a("winglow_a", var9[0]);
               f_cr = a("winglow_b", var9[1]);
            } catch (Exception var10) {
            }

            f_cu = null;
         }

         if (var7 != f_cs && f_cu == null) {
            f_cs = var7;
            f_cu = f_ed.submit(() -> a(var3, var4, var6, var5));
         }

         if (f_cq != null) {
            this.a(var1, var2, var3, var4);
         }
      }
   }

   private static NativeImage[] a(int var0, int var1, int var2, float var3) {
      int var4 = var0 * 1;
      int var5 = var1 * 1;
      NativeImage var6 = new NativeImage(var4, var5, false);
      NativeImage var7 = new NativeImage(var4, var5, false);

      for (int var8 = 0; var8 < var5; var8++) {
         for (int var9 = 0; var9 < var4; var9++) {
            float var10 = (var9 + 0.5F) / 1.0F;
            float var11 = (var8 + 0.5F) / 1.0F;
            float var12 = Math.max(0.0F, Math.max(var3 - var10, var10 - (var0 - var3)));
            float var13 = Math.max(0.0F, Math.max(var3 - var11, var11 - (var1 - var3)));
            float var14 = (float)Math.sqrt(var12 * var12 + var13 * var13) - var3;
            float var15 = c(0.5F - var14 * 1.0F);
            if (var15 <= 0.0F) {
               var6.setPixel(var9, var8, 0);
               var7.setPixel(var9, var8, 0);
            } else {
               float var16 = b(var10 - (var2 + 90), var11 - 6.0F, 160.0F);
               float var17 = Math.min(1.0F, b(var10 - (var0 - 30), var11 - var1, 140.0F) + 0.625F * b(var10 - 20.0F, var11 - (var1 - 10), 90.0F));
               var6.setPixel(var9, var8, Math.round(var16 * var15 * 255.0F) << 24 | 16777215);
               var7.setPixel(var9, var8, Math.round(var17 * var15 * 255.0F) << 24 | 16777215);
            }
         }
      }

      return new NativeImage[]{var6, var7};
   }

   private void a(GuiGraphicsExtractor var1, float var2, int var3, int var4) {
      float var5 = com.duelsenjoyer.client.theme.ThemeManager.e() * (this.f_bT ? 1.0F : 0.35F + 0.65F * this.f_cc);
      int var6 = var3 * 1;
      int var7 = var4 * 1;
      int var8 = c(d(f_b, Math.min(1.0F, 0.14F * var5)), var2);
      int var9 = c(d(f_m, Math.min(1.0F, 0.08F * var5)), var2);
      if (var8 >>> 24 != 0) {
         e(var1).blit(RenderPipelines.GUI_TEXTURED, f_cq, this.f_bx, this.f_by, 0.0F, 0.0F, var3, var4, var6, var7, var6, var7, var8);
      }

      if (var9 >>> 24 != 0) {
         e(var1).blit(RenderPipelines.GUI_TEXTURED, f_cr, this.f_bx, this.f_by, 0.0F, 0.0F, var3, var4, var6, var7, var6, var7, var9);
      }
   }

   private static float b(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, 1.0F - (float)Math.sqrt(var0 * var0 + var1 * var1) / var2);
      float var4 = var3 * var3 * (3.0F - 2.0F * var3);
      return var4 * var4;
   }

   private void c(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      boolean var5 = a(var2, var3, this.f_bx, this.f_by, this.f_bz, this.f_bA) && !this.f_X;
      float var6 = this.a("cglow", var5, 6.0F, 4.0F);
      float var7 = this.a((Object)"cglowx", var2, 9.0F);
      float var8 = this.a((Object)"cglowy", var3, 9.0F);
      if (!(var6 < 0.01F) && !(com.duelsenjoyer.client.theme.ThemeManager.e() <= 0.0F)) {
         int var9 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.3F), 0.075F * var6), var4);
         int var10 = c(d(j(f_b), 0.045F * var6), var4);
         this.a(var1, this.f_bx, this.f_by, this.f_bz, this.f_bA, g(16.0F), var7, var8, 130.0F, var9);
         this.a(var1, this.f_bx, this.f_by, this.f_bz, this.f_bA, g(16.0F), var7, var8, 46.0F, var10);
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      int var11 = Math.min(255, Math.round((var10 >>> 24) * com.duelsenjoyer.client.theme.ThemeManager.e()));
      if (var11 > 0) {
         GuiWidgetHelper.a(e(var1), var2, var3, var4, var5, var6, var7, var8, var9, var11 << 24 | var10 & 16777215, 1.0F / this.f_J);
      }
   }

   private void b(GuiGraphicsExtractor var1, long var2, float var4) {
      if (this.f_aH == 0L && com.duelsenjoyer.client.theme.ThemeManager.b() != com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced) {
         float var5 = (this.f_bR - com.duelsenjoyer.client.theme.ThemeManager.a(170.0F)) / com.duelsenjoyer.client.theme.ThemeManager.a(1100.0F);
         if (!(var5 <= 0.0F) && !(var5 >= 1.0F)) {
            float var6 = var5 * var5 * (3.0F - 2.0F * var5);
            float var7 = this.f_bz - this.f_bx;
            float var8 = this.f_bA - this.f_by;
            float var9 = (float)Math.sin(3.141592653589793 * var5);
            float var10 = this.f_bx - 140.0F + (var7 + 280.0F) * var6;
            float var11 = (this.f_by + this.f_bA) / 2.0F;
            int var12 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.35F), 0.05F * var9 * var9), var4);
            float var13 = var12 >>> 24;
            if (!(var13 < 0.5F)) {
               int var14 = var12 & 16777215;
               float var15 = 0.9397F;
               float var16 = 0.342F;
               float var17 = var10 + (-80.0F - var16 * var8 / 2.0F) / var15;
               float var18 = var10 + (80.0F + var16 * var8 / 2.0F) / var15;
               GuiWidgetHelper.a(
                  e(var1),
                  this.f_bx,
                  this.f_by,
                  this.f_bz,
                  this.f_bA,
                  g(16.0F),
                  var17,
                  this.f_by,
                  var18,
                  this.f_bA,
                  1.0F / this.f_J,
                  10.0F,
                  (var6x, var7x) -> {
                     float var8x = Math.abs(var15 * (var6x - var10) + var16 * (var7x - var11));
                     float var9x = 0.5F * (Math.max(0.0F, 1.0F - var8x / 80.0F) + Math.max(0.0F, 1.0F - var8x / 40.0F));
                     return Math.round(var13 * var9x) << 24 | var14;
                  }
               );
            }
         }
      }
   }

   private void d(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      int var5 = this.f_bz - 18;
      int var6 = this.f_by + 18;
      boolean var7 = a(var2, var3, var5 - 10, var6 - 10, var5 + 10, var6 + 10);
      float var8 = this.a((Object)"close", var7);
      if (var8 > 0.01F) {
         this.a(var1, var5, var6, 16.0F, c(d(-45730, 0.3F * var8), var4));
         this.b(var1, var5, var6, 8.0F + 1.5F * var8, c(d(-45730, 0.22F * var8), var4));
      }

      Matrix3x2fStack var9 = var1.pose();
      var9.pushMatrix();
      var9.translate(var5, var6);
      var9.rotate(var8 * 3.1415927F / 2.0F);
      var9.translate(-var5, -var6);
      this.a(var1, "close", var5 - 5.0F, var6 - 5.0F, 10.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -25948, var8), var4));
      var9.popMatrix();
      this.a(var5 - 10, var6 - 10, var5 + 10, var6 + 10, 10.0F, var1x -> this.onClose());
   }

   private String a(com.duelsenjoyer.client.module.Category var1) {
      if (var1 == com.duelsenjoyer.client.module.Category.DUELS_ENJOYER) {
         return com.duelsenjoyer.client.Lang.a("Client");
      } else {
         return var1 == com.duelsenjoyer.client.module.Category.GUI_AND_THEME ? com.duelsenjoyer.client.Lang.a("Themes") : com.duelsenjoyer.client.Lang.a(var1.name);
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      int var7 = this.f_bx;
      int var8 = this.f_bB;
      float var9 = (var7 + var8) / 2.0F;
      int var10 = this.f_by + 18;
      byte var11 = 20;
      float var12 = d(Math.round(var11 * this.f_J)) / this.f_J;
      float var13 = 0.85F + 0.15F * (float)Math.sin(var4 / 1400.0);
      float var14 = var6;
      float var15 = this.a(0, var4);
      float var16 = this.f_bT ? 1.0F : this.a(0, 0.0F, 0.7F);
      var6 = var14 * var15;
      Matrix3x2fStack var17 = var1.pose();
      var17.pushMatrix();
      if (Math.abs(var16 - 1.0F) > 0.002F) {
         float var18 = 0.84F + 0.16F * var16;
         var17.translate(var9, var10 + 20.0F);
         var17.scale(var18, var18);
         var17.translate(-var9, -(var10 + 20.0F));
      }

      float var70 = this.f_bT ? 1.0F : (this.f_bR - com.duelsenjoyer.client.theme.ThemeManager.a(g(0))) / com.duelsenjoyer.client.theme.ThemeManager.a(700.0F);
      float var19 = var70 > 0.0F && var70 < 1.0F ? (float)Math.sin(3.141592653589793 * var70) : 0.0F;
      this.a(var1, var9, var10 + var11 / 2.0F, 42.0F + 16.0F * var19, c(d(f_b, 0.22F * var13 + 0.26F * var19), var6));
      this.a(var1, var9 - var12 / 2.0F, var10, var11, var6);
      this.a(var1, var9 - var12 / 2.0F, var10, var12, var11, var4, var6);
      var10 += var11 + 9;
      this.c(var1, "DuelsEnjoyer", Math.round(var9) - this.j("DuelsEnjoyer") / 2, var10, c(f_i, var6));
      var10 += 11;
      this.d(var1, com.duelsenjoyer.client.Lang.a("Anarchy Client"), Math.round(var9), var10, c(f_k, var6));
      var17.popMatrix();
      var6 = var14;
      var10 += 18;
      List var20 = this.f_ak;
      int var21 = this.f_r.size();
      int var22 = this.f_bA - 14;
      byte var23 = 3;
      byte var24 = 12;
      int var25 = Math.max(14, Math.min(24, (var22 - var10 - var24) / var20.size() - var23));
      int[] var26 = this.f_al;

      for (int var27 = 0; var27 < var26.length; var27++) {
         var26[var27] = var10 + var27 * (var25 + var23) + (var27 >= var21 ? var24 : 0);
      }

      int var71 = var26.length > 0 ? var26[var26.length - 1] + var25 : var10;
      this.f_aT = Math.max(0, var71 - var22);
      this.f_aS = Math.max(0.0F, Math.min(this.f_aT, this.f_aS));
      this.f_aR = this.f_aR + (this.f_aS - this.f_aR) * this.b(16.0F);
      if (Math.abs(this.f_aS - this.f_aR) < 0.05F) {
         this.f_aR = this.f_aS;
      }

      boolean var28 = this.f_aT > 0 || this.f_aR > 0.01F;
      float var29 = var28 ? this.f_aR : 0.0F;
      int var30 = Math.round(var29);
      int var31 = var10 - 6;
      int var32 = this.f_bA - 3;
      int var33 = !var28 || var3 >= var31 && var3 < var32 ? var3 + var30 : -10000;
      if (var28) {
         e(var1).enableScissor(var7, var31, var8, var32);
         var1.pose().pushMatrix();
         var1.pose().translate(0.0F, -this.d(var29));
      }

      int[] var34 = this.f_am;
      Arrays.fill(var34, 0);

      for (com.duelsenjoyer.client.module.Module var36 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
         if (var36.isActive() && !(var36 instanceof com.duelsenjoyer.client.module.theme.Theme) && !(var36 instanceof com.duelsenjoyer.client.module.utility.DuelsGui)) {
            int var37 = this.f_r.indexOf(var36.category);
            if (var37 >= 0) {
               var34[var37]++;
            }
         }
      }

      Object var72 = this.f_A instanceof com.duelsenjoyer.client.module.utility.DuelsGui
         ? ClickGuiScreen.I_r.Menu
         : (this.f_bk != ClickGuiScreen.I_r.Modules ? this.f_bk : (!this.f_u.isEmpty() && this.f_A == null ? null : this.f_t));
      int var73 = var20.indexOf(var72);
      if (var73 >= 0) {
         float var74 = var26[var73];
         float var38 = this.f_aE * i();
         boolean var39 = var74 > this.f_aP.f_a;
         float var40 = this.f_aP.a(var74, var39 ? 210.0F : 520.0F, var39 ? 25.0F : 38.0F, var38);
         float var41 = this.f_aQ.a(var74 + var25, var39 ? 520.0F : 210.0F, var39 ? 38.0F : 25.0F, var38);
         if (var41 - var40 < 6.0F) {
            var41 = var40 + 6.0F;
         }

         float var42 = this.f_bT ? 1.0F : this.a(1 + var73, 70.0F, 0.85F);
         var6 = var14 * c(var42 * 1.4F);
         boolean var43 = Math.abs(var42 - 1.0F) > 0.002F;
         if (var43) {
            float var44 = (var40 + var41) / 2.0F;
            float var45 = 0.55F + 0.45F * c(var42);
            var40 = var44 + (var40 - var44) * var45;
            var41 = var44 + (var41 - var44) * var45;
            var1.pose().pushMatrix();
            var1.pose().translate(this.d(-16.0F * (1.0F - var42)), 0.0F);
         }

         this.a(var1, var7 + 26, (var40 + var41) / 2.0F, 32.0F, c(d(f_b, 0.22F), var6));
         this.c(var1, var7 + 9, var40, var8 - 9, var41, g(8.0F), c(d(f_b, 0.3F), var6), c(d(f_m, 0.07F), var6));
         this.d(var1, var7 + 9, var40, var8 - 9, var41, g(8.0F), c(d(j(f_b), 0.34F), var6));
         this.a(var1, var7 + 10, (var40 + var41) / 2.0F, 10.0F, c(d(f_b, 0.55F), var6));
         this.a(var1, var7 + 9, var40 + 5.0F, var7 + 11, var41 - 5.0F, 1.0F, c(j(f_b), var6), c(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.5F), var6));
         ClickGuiThemeHelper.a(e(var1), var7 + 9, var40, var8 - 9, var41, g(8.0F), 1.0F / this.f_J, var4, var6, 0);
         if (var43) {
            var1.pose().popMatrix();
         }

         var6 = var14;
      }

      if (var21 < var20.size()) {
         this.a(var1, var7 + 18, var8 - 18, var26[var21] - var24 / 2 - 1, c(d(-1, 0.07F), var6));
      }

      for (int var75 = 0; var75 < var20.size(); var75++) {
         Object var77 = var20.get(var75);
         int var79 = var26[var75];
         float var81 = this.a(1 + var75, var4);
         float var83 = this.f_bT ? 0.0F : this.h(1 + var75);
         var6 = var14 * var81;
         if (var28) {
            float var85 = var79 + var25 / 2.0F - var29;
            var6 *= c((var85 - var31) / 12.0F) * c((var32 - var85) / 12.0F);
         }

         boolean var86 = Math.abs(var83) > 0.002F;
         if (var86) {
            var1.pose().pushMatrix();
            var1.pose().translate(this.d(-11.0F * var83), this.d(3.0F * var83));
         }

         boolean var88 = var77 == var72;
         boolean var91 = a(var2, var33, var7 + 9, var79, var8 - 9, var79 + var25);
         float var92 = this.a(var77, var91);
         if (!var88 && var92 > 0.01F) {
            this.c(var1, var7 + 9, var79, var8 - 9, var79 + var25, g(8.0F), c(d(-1, 0.06F * var92), var6), c(d(-1, 0.015F * var92), var6));
         }

         int var48 = 0;
         String var46;
         String var47;
         if (var77 instanceof com.duelsenjoyer.client.module.Category var49) {
            var46 = this.a(var49);
            var47 = d(var49);
            var48 = var34[var75];
         } else if (var77 == ClickGuiScreen.I_r.Configs) {
            var46 = com.duelsenjoyer.client.Lang.a("Configs");
            var47 = "cube";
         } else if (var77 == ClickGuiScreen.I_r.Games) {
            var46 = com.duelsenjoyer.client.Lang.a("Packs");
            var47 = "layers";
            if (var91) {
               this.f_I = com.duelsenjoyer.client.Lang.a("Browse, download and publish resource packs.");
            }
         } else if (var77 == ClickGuiScreen.I_r.Menu) {
            var46 = com.duelsenjoyer.client.Lang.a("Menu");
            var47 = "keyboard";
            if (var91) {
               this.f_I = com.duelsenjoyer.client.Lang.a("Keybind and options of this menu.");
            }
         } else {
            var46 = com.duelsenjoyer.client.Lang.a("Friends");
            var47 = "users";
         }

         int var93 = var88 ? f_i : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var92);
         float var50 = 2.0F * var92;
         Long var51 = this.f_aU.get(var77);
         float var52 = 1.0F + 0.08F * var92 + (var51 == null ? 0.0F : 0.3F * a(var51.longValue(), var4));
         float var53 = var7 + 24 + var50;
         float var54 = var79 + var25 / 2.0F;
         this.b(var1, var47, var53, var54, 12.0F, var52, c(var88 ? j(f_b) : var93, var6));
         float var55 = var48 > 0 ? this.r(var48) : 0.0F;
         this.a(var1, this.b(var46, var8 - var7 - 50 - (var48 > 0 ? Math.round(var55) + 4 : 0)), var7 + 36 + var50, var79 + (var25 - 8) / 2, c(var93, var6));
         float var56 = this.m_a_obj(new ClickGuiScreen.I_g("navcount", var77), var48, var4);
         if (var48 > 0) {
            this.a(var1, var8 - 15 - var55 / 2.0F, var79 + var25 / 2.0F, var48, var56, var88 ? 0.45F : 0.24F, var6);
         }

         if (var86) {
            var1.pose().popMatrix();
         }

         Object var57 = var77;
         IntConsumer var58 = var2x -> {
            if (var57 instanceof com.duelsenjoyer.client.module.Category var3x) {
               this.c(var3x);
            } else if (var57 == ClickGuiScreen.I_r.Menu) {
               this.x();
            } else {
               this.a((ClickGuiScreen.I_r)var57);
            }
         };
         if (!var28) {
            this.a(var7 + 9, var79, var8 - 9, var79 + var25, g(8.0F), var58);
         } else {
            int var59 = var79 - var30;
            int var60 = var59 + var25;
            int var61 = Math.max(var59, var31);
            int var62 = Math.min(var60, var32);
            if (var62 - var61 >= 4) {
               if (var61 == var59 && var62 == var60) {
                  this.a(var7 + 9, var59, var8 - 9, var60, g(8.0F), var58);
               } else {
                  this.a(var7 + 9, var61, var8 - 9, var62, var7 + 9, var61, var8 - 9, var62, g(4.0F), var58);
               }
            }
         }
      }

      if (var28) {
         var1.pose().popMatrix();
         e(var1).disableScissor();
         if (this.f_aT > 0) {
            float var76 = this.a((Object)"navbar", this.f_gN || a(var2, var3, var7, var31, var8, var32));
            boolean var78 = this.f_gN || a(var2, var3, var8 - 9, var31, var8 + 3, var32);
            float var80 = this.a((Object)"navbarw", var78);
            float var82 = var32 - var31 - 8;
            float var84 = Math.max(14.0F, var82 * var82 / (var82 + this.f_aT));
            float var87 = var31 + 4 + (var82 - var84) * (var29 / this.f_aT);
            if (this.f_gN) {
               float var89 = var82 > var84 ? c(((float)var3 - (var31 + 4) - this.f_gO) / (var82 - var84)) : 0.0F;
               this.f_aS = var89 * this.f_aT;
               this.f_aR = this.f_aS;
               var87 = var31 + 4 + (var82 - var84) * var89;
            }

            float var90 = var87;
            if (this.f_gQ && var78 && !this.f_gN) {
               this.b(true, var90, var84);
            }

            this.c(var8 - 9, var31, var8 + 3, var32, var3x -> {
               if (var3x == 0) {
                  this.b(true, var90, var84);
               }
            });
            this.g(var1, var8 - 5 - var80, var87, var8 - 3 + 0.5F * var80, var87 + var84, g(1.0F), c(d(-1, 0.1F + 0.14F * var76 + 0.2F * var80), var14));
         }
      }
   }

   private void x() {
      com.duelsenjoyer.client.module.utility.DuelsGui var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.utility.DuelsGui.class);
      if (var1 != null && (this.f_A != var1 || this.f_y != null)) {
         this.f_aU.put(ClickGuiScreen.I_r.Menu, Util.getMillis());
         this.f_bk = ClickGuiScreen.I_r.Modules;
         this.f_u = "";
         this.f_y = null;
         this.f_B = null;
         this.c(var1);
      }
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      int var7 = this.f_bC + 12;
      int var8 = this.f_bz - 12;
      int var9 = this.f_by + 36;
      int var10 = this.f_bA - 12;
      byte var11 = 48;
      byte var12 = 100;
      boolean var13 = var10 - var9 - var11 - var12 - 18 >= 96;
      int var14 = var13 ? var10 - var12 - 9 - var11 : var10 - var11;
      Matrix3x2fStack var15 = var1.pose();
      float var16 = this.b(var1, 2, var7, var9, var8, var14 - 9);
      this.a(var1, var7, var9, var8, var14 - 9, var2, var3, var4, var6 * var16);
      var15.popMatrix();
      float var17 = this.b(var1, 5, var7, var14, var8, var14 + var11);
      this.a(var1, var7, var14, var8, var14 + var11, var2, var3, var6 * var17);
      var15.popMatrix();
      if (var13) {
         float var18 = this.b(var1, 7, var7, var10 - var12, var8, var10);
         this.b(var1, var7, var10 - var12, var8, var10, var2, var3, var4, var6 * var18);
         var15.popMatrix();
      }
   }

   private float b(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      Matrix3x2fStack var7 = var1.pose();
      var7.pushMatrix();
      float var8 = this.h(var2);
      if (Math.abs(var8) > 0.002F) {
         float var9 = 1.0F - 0.025F * var8;
         float var10 = (var3 + var5) / 2.0F;
         float var11 = (var4 + var6) / 2.0F;
         var7.translate(var10, var11 + this.d(9.0F * var8));
         var7.scale(var9, var9);
         var7.translate(-var10, -var11);
      }

      return this.a(var2, 0L);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
      this.a(var1, var2, var3, var4, var5, var8);
      this.a(var1, "user", var2 + 9, var3 + 8, 10.0F, c(j(f_b), var8));
      this.c(var1, com.duelsenjoyer.client.Lang.a("Profile"), var2 + 24, var3 + 9, c(f_i, var8));
      int var9 = var3 + 24;
      int var10 = var3 + 41;
      boolean var11 = a(var6, var7, var2 + 7, var9, var4 - 7, var10);
      float var12 = this.a((Object)"cfgfield", var11);
      float var13 = g(4.0F);
      this.a(var1, var2 + 7, var9, var4 - 7, var10, var13, c(d(-16777216, 0.3F + 0.1F * var12), var8), c(d(-16777216, 0.2F + 0.1F * var12), var8));
      this.d(var1, var2 + 7, var9, var4 - 7, var10, var13, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var12), 0.07F + 0.4F * var12), var8));
      String var14 = com.duelsenjoyer.client.ProfileManager.a();
      this.a(
         var1,
         this.b(var14 != null ? var14 : com.duelsenjoyer.client.Lang.a("Default"), var4 - var2 - 36),
         var2 + 13,
         var9 + 5,
         c(var14 != null ? f_i : f_j, var8)
      );
      this.a(var1, "chevron", var4 - 20, var9 + 4.5F + var12, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var12), var8));
      this.a(var2 + 7, var9, var4 - 7, var10, var13, var1x -> this.a(ClickGuiScreen.I_r.Configs));
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      if (var5 - var3 >= 34) {
         List var11 = this.y();
         boolean var12 = !this.f_X && a(var6, var7, var2, var3, var4, var5);
         float var13 = this.a((Object)"activecard", var12 || this.f_X);
         this.a(var1, var2, var3, var4, var5, var10);
         if (var13 > 0.01F) {
            this.d(var1, var2, var3, var4, var5, g(11.0F), c(d(f_b, 0.32F * var13), var10));
         }

         this.a(var1, "bolt", var2 + 9, var3 + 8, 10.0F, c(j(f_b), var10));
         this.c(var1, com.duelsenjoyer.client.Lang.a("Active"), var2 + 24, var3 + 9, c(f_i, var10));
         float var14 = this.m_a_obj("activecount", var11.size(), var8);
         float var15 = var3 + 9 + 4.408125F;
         this.a(var1, var4 - 22 - this.r(var11.size()) / 2.0F, var15, var11.size(), var14, 0.24F, var10);
         this.b(var1, "chevron-right", var4 - 11 + 1.5F * var13, var15, 8.0F, 1.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var13), var10));
         this.a(var1, var2 + 9, var4 - 9, var3 + 24, 0.07F, var10);
         int var16 = var3 + 29;
         int var17 = Math.max(0, (var5 - 6 - var16) / 19);
         if (var11.isEmpty()) {
            float var18 = (var16 + var5) / 2.0F - 4.0F;
            float var19 = (float)Math.sin(var8 / 900.0) * 1.2F;
            this.b(var1, "moon", (var2 + var4) / 2.0F, var18 - 8.0F + var19, 14.0F, 1.0F, c(d(f_k, 0.7F), var10));
            String var20 = com.duelsenjoyer.client.Lang.a("Nothing enabled.");
            this.a(var1, var20, (var2 + var4) / 2 - this.b(var20) / 2, Math.round(var18 + 4.0F), c(f_k, var10));
         }

         int var27 = Math.min(var11.size(), var17);
         float var28 = 0.55F + 0.45F * (float)Math.sin(var8 / 650.0);

         for (int var29 = 0; var29 < var27; var29++) {
            float var21 = var16 + 8.0F;
            if (var29 == var17 - 1 && var11.size() > var17) {
               String var32 = this.a("+%d more", var11.size() - var29);
               this.g(var1, var2 + 7, var16, var4 - 7, var16 + 19 - 3, g(4.0F), c(d(f_b, 0.06F + 0.08F * var13), var10));
               this.a(var1, var32, (var2 + var4) / 2.0F, var21, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, j(f_b), var13), var10), false);
               break;
            }

            com.duelsenjoyer.client.module.Module var22 = (com.duelsenjoyer.client.module.Module)var11.get(var29);
            float var23 = c(this.a(3 + Math.min(var29, 14), 40.0F, 1.0F) * 1.2F);
            float var24 = this.d((1.0F - var23) * 8.0F);
            float var25 = var2 + 7 + var24;
            this.g(var1, var25, var21 - 6.5F, var25 + 13.0F, var21 + 6.5F, g(4.0F), c(d(f_b, 0.16F * var23), var10));
            this.b(var1, a(var22), var25 + 6.5F, var21, 8.5F, 1.0F, c(d(j(f_b), var23), var10));
            this.a(
               var1,
               this.b(var22.title, var4 - var2 - 40),
               var25 + 18.0F,
               Math.round(var21 - 4.408125F),
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var13), var23), var10)
            );
            float var26 = var4 - 12;
            this.a(var1, var26, var21, 4.5F, c(d(-11870592, 0.35F * var28 * var23), var10));
            this.b(var1, this.d(var26), this.d(var21), 1.8F, c(d(-11870592, 0.9F * var23), var10));
            var16 += 19;
         }

         if (var12) {
            this.f_I = com.duelsenjoyer.client.Lang.a("Click to see and switch off your active modules.");
         }

         float var30 = var2;
         float var31 = (var3 + var5) / 2.0F;
         this.a(var2, var3, var4, var5, g(11.0F), var3x -> this.a(var30, var31));
      }
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      SpotifyBridge.a();
      SpotifyBridge.I_d var11 = SpotifyBridge.c();
      boolean var12 = var11.m_c();
      boolean var13 = var12 && var11.m_h();
      this.a(var1, var2, var3, var4, var5, var10);
      float var14 = var3 + 9 + 4.408125F;
      float var15 = this.a("spplaying", var13, 6.0F, 4.0F);
      int var16 = var12
         ? com.duelsenjoyer.client.theme.ThemeManager.a(-7696488, -14829228, var15)
         : (var11.m_d() != SpotifyBridge.I_e.NO_SESSION && var11.m_d() != SpotifyBridge.I_e.ERROR ? -9735552 : -4957596);
      if (var15 > 0.01F) {
         float var17 = 0.6F + 0.4F * (float)Math.sin(var8 / 520.0);
         this.a(var1, var2 + 13, var14, 8.0F, c(d(-14829228, 0.55F * var15 * var17), var10));
      }

      this.b(var1, this.d((float)(var2 + 13)), this.d(var14), 2.6F, c(var16, var10));
      this.c(var1, "Spotify", var2 + 21, var3 + 9, c(f_i, var10));

      String var37 = switch (var11.m_d()) {
         case PLAYING -> var12 ? (var11.m_h() ? com.duelsenjoyer.client.Lang.a("Playing") : com.duelsenjoyer.client.Lang.a("Paused")) : "";
         case OFF, STARTING -> com.duelsenjoyer.client.Lang.a("Connecting…");
         default -> "";
      };
      if (!var37.isEmpty()) {
         this.b(var1, this.b(var37, var4 - var2 - 70), var4 - 9, var3 + 9, c(f_k, var10));
      }

      byte var18 = 34;
      int var19 = var2 + 9;
      int var20 = var3 + 24;
      Identifier var21 = SpotifyBridge.j();
      int var22 = SpotifyBridge.m();
      int var23 = var22 != 0 ? 0xFF000000 | var22 : -14829228;
      int var24 = SpotifyBridge.l();
      if (var24 != this.f_cC) {
         this.f_cC = var24;
         this.f_cD = var8;
      }

      if (!var11.l().equals(this.f_cB)) {
         this.f_cB = var11.l();
         this.f_cA = var8;
         this.f_V.remove("spprog");
      }

      this.a(var1, var19 + var18 / 2.0F, var20 + var18 / 2.0F + 2.0F, var18 * 0.9F, c(d(var23, var12 ? 0.22F : 0.08F), var10));
      this.a(
         var1,
         var19,
         var20,
         var19 + var18,
         var20 + var18,
         g(7.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var23, -16777216, 0.35F), 0.55F), var10),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var23, -16777216, 0.7F), 0.55F), var10)
      );
      this.b(var1, "music", var19 + var18 / 2.0F, var20 + var18 / 2.0F, 14.0F, 1.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var23, -1, 0.5F), 0.75F), var10));
      if (var21 != null) {
         float var25 = e((float)(var8 - this.f_cD) / com.duelsenjoyer.client.theme.ThemeManager.a(380.0F));
         float var26 = this.f_J;
         int var27 = Math.round(var19 * var26);
         int var28 = Math.round(var20 * var26);
         int var29 = Math.round(var18 * var26);
         Matrix3x2fStack var30 = var1.pose();
         var30.pushMatrix();
         var30.translate(var27 / var26, var28 / var26);
         var30.scale(var29 / 256.0F / var26, var29 / 256.0F / var26);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var21, 0, 0, 0.0F, 0.0F, 256, 256, 256, 256, 256, 256, c(-1, var10 * var25));
         var30.popMatrix();
      }

      this.d(var1, var19, var20, var19 + var18, var20 + var18, g(7.0F), c(d(-1, 0.1F), var10));
      int var38 = var19 + var18 + 8;
      int var39 = var4 - 9 - var38;
      float var40 = e((float)(var8 - this.f_cA) / com.duelsenjoyer.client.theme.ThemeManager.a(320.0F));
      String var41;
      String var42;
      if (var12) {
         var41 = var11.m_e();
         var42 = var11.m_f().isEmpty() ? var11.m_g() : var11.m_f();
      } else {
         switch (var11.m_d()) {
            case OFF:
            case STARTING:
               var41 = com.duelsenjoyer.client.Lang.a("Connecting…");
               var42 = com.duelsenjoyer.client.Lang.a("Looking for Spotify");
               break;
            case UNSUPPORTED:
               var41 = com.duelsenjoyer.client.Lang.a("Not available");
               String var43 = SpotifyBridge.o();
               var42 = com.duelsenjoyer.client.Lang.a(var43.isEmpty() ? "Not supported on this system" : var43);
               break;
            case ERROR:
               var41 = com.duelsenjoyer.client.Lang.a("Spotify unavailable");
               var42 = com.duelsenjoyer.client.Lang.a("Retrying soon…");
               break;
            case NO_SESSION:
               if (SpotifyBridge.p()) {
                  var41 = com.duelsenjoyer.client.Lang.a("No permission");
                  var42 = com.duelsenjoyer.client.Lang.a(SpotifyBridge.o());
               } else {
                  var41 = com.duelsenjoyer.client.Lang.a("Spotify not running");
                  var42 = com.duelsenjoyer.client.Lang.a("Open Spotify to see it here");
               }
               break;
            default:
               var41 = com.duelsenjoyer.client.Lang.a("Nothing playing");
               var42 = com.duelsenjoyer.client.Lang.a("Play a song in Spotify");
         }
      }

      Matrix3x2fStack var44 = var1.pose();
      var44.pushMatrix();
      var44.translate(0.0F, this.d(3.0F * (1.0F - var40)));
      this.a(var1, var41, var38, var20 + 6, var39, true, c(var12 ? f_i : f_j, var10 * var40), var8);
      this.a(var1, var42, var38, var20 + 19, var39, false, c(f_k, var10 * var40), var8);
      var44.popMatrix();
      float var31 = var3 + 66;
      float var32 = var12 ? this.a((Object)"spprog", (float)var11.m_b(), (float)10.0F) : 0.0F;
      int var33 = var2 + 9;
      int var34 = var4 - 9;
      this.g(var1, var33, var31, var34, var31 + 3.0F, 1.5F, c(d(-1, 0.08F), var10));
      if (var12 && var32 > 0.001F) {
         float var35 = var33 + (var34 - var33) * c(var32);
         this.c(
            var1, var33, var31, Math.max(var33 + 3.0F, var35), var31 + 3.0F, 1.5F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var23, -1, 0.35F), var10), c(var23, var10)
         );
      }

      if (var12 && a(var6, var7, var33, var3 + 60, var34, var3 + 72)) {
         this.f_I = SpotifyBridge.b(var11.m_a()) + "  /  " + SpotifyBridge.b(var11.j());
      }

      float var45 = var3 + 86;
      float var36 = (var2 + var4) / 2.0F;
      this.a(var1, "skip-back", var36 - 28.0F, var45, 9.0F, false, var12, this.f_cx, var6, var7, var8, var10, () -> {
         this.f_cx = Util.getMillis();
         SpotifyBridge.i();
         a("click", 0.92F, 1.0F);
      });
      this.a(var1, var13 ? "pause" : "play", var36, var45, 11.0F, true, var12, this.f_cy, var6, var7, var8, var10, () -> {
         this.f_cy = Util.getMillis();
         boolean var1x = SpotifyBridge.c().m_h();
         SpotifyBridge.f();
         a(var1x ? "off" : "on");
      });
      this.a(var1, "skip-forward", var36 + 28.0F, var45, 9.0F, false, var12, this.f_cz, var6, var7, var8, var10, () -> {
         this.f_cz = Util.getMillis();
         SpotifyBridge.h();
         a("click", 1.08F, 1.0F);
      });
   }

   private void a(
      GuiGraphicsExtractor var1,
      String var2,
      float var3,
      float var4,
      float var5,
      boolean var6,
      boolean var7,
      long var8,
      int var10,
      int var11,
      long var12,
      float var14,
      Runnable var15
   ) {
      int var16 = Math.round(var3 - 12.0F);
      int var17 = Math.round(var4 - 11.0F);
      int var18 = Math.round(var3 + 12.0F);
      int var19 = Math.round(var4 + 11.0F);
      boolean var20 = var7 && a(var10, var11, var16, var17, var18, var19);
      float var21 = this.a(new ClickGuiScreen.I_g("spbtn", var2.startsWith("p") ? "play" : var2), var20);
      float var22 = 1.0F - 0.16F * Math.max(0.0F, a(var8, var12)) + 0.1F * Math.max(0.0F, -a(var8, var12)) + 0.06F * var21;
      float var23 = var7 ? 1.0F : 0.4F;
      float var24 = this.d(var3);
      float var25 = this.d(var4);
      Matrix3x2fStack var26 = var1.pose();
      var26.pushMatrix();
      var26.translate(var24, var25);
      var26.scale(var22, var22);
      var26.translate(-var24, -var25);
      if (var6) {
         this.a(var1, var24, var25 + 1.0F, 16.0F + 3.0F * var21, c(d(f_b, (0.2F + 0.2F * var21) * var23), var14));
         this.b(var1, var24, var25, var5, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, j(f_b), 0.15F * var21), 0.92F * var23 + 0.08F * var21), var14));
         float var27 = "play".equals(var2) ? 0.6F : 0.0F;
         this.b(var1, var2, var24 + var27, var25, 10.0F, 1.0F, c(d(-15724524, var23), var14));
      } else {
         this.b(var1, var2, var24, var25, 10.0F, 1.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var21), var23), var14));
      }

      var26.popMatrix();
      if (var7) {
         float var28 = var6 ? var5 + 2.0F : 10.0F;
         this.a(var16, var17, var18, var19, var24 - var28, var25 - var28, var24 + var28, var25 + var28, var28, var1x -> var15.run());
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5, boolean var6, int var7, long var8) {
      if (var7 >>> 24 != 0 && !var2.isEmpty() && var5 > 4) {
         float var10 = this.a(var2, var6);
         if (var10 <= var5) {
            if (var6) {
               this.c(var1, var2, var3, var4, var7);
            } else {
               this.a(var1, var2, var3, var4, var7);
            }
         } else {
            float var11 = 28.0F;
            float var12 = var10 + var11;
            float var13 = 16.0F;
            float var14 = var12 / var13 * 1000.0F;
            float var15 = 1800.0F;
            float var16 = (float)(var8 % (long)(var14 + var15));
            float var17 = var16 < var15 ? 0.0F : (var16 - var15) / var14;
            float var18 = var17 < 0.08F ? var17 * var17 / 0.16F : (var17 > 0.92F ? 0.92F - (1.0F - var17) * (1.0F - var17) / 0.16F : var17 - 0.04F);
            float var19 = this.d(var12 * Math.max(0.0F, Math.min(1.0F, var18 / 0.92F)));
            float var20 = Math.min(12.0F, var5 * 0.2F);
            float var21 = c(Math.min(var19, var12 - var19) / var20);
            int var22 = var7 >>> 24;
            int var23 = var7 & 16777215;
            e(var1).enableScissor(var3, var4 - 3, var3 + var5, var4 + 12);

            for (int var24 = 0; var24 < 2; var24++) {
               float var25 = var3 - var19 + var24 * var12;
               if (!(var25 > var3 + var5) && !(var25 + var10 < var3)) {
                  int var26 = 0;

                  while (var26 < var2.length()) {
                     int var27 = var2.codePointAt(var26);
                     int var28 = Character.charCount(var27);
                     String var29 = var2.substring(var26, var26 + var28);
                     var26 += var28;
                     float var30 = this.a(var29, var6);
                     if (var25 + var30 >= var3 && var25 <= var3 + var5 && !Character.isWhitespace(var27)) {
                        float var31 = var25 + var30 / 2.0F;
                        float var32 = c((var31 - var3) / var20);
                        float var33 = c((var3 + var5 - var31) / var20);
                        var32 = var32 * var32 * (3.0F - 2.0F * var32);
                        var33 = var33 * var33 * (3.0F - 2.0F * var33);
                        float var34 = (1.0F - var21 + var21 * var32) * var33;
                        int var35 = Math.round(var22 * var34);
                        if (var35 > 0) {
                           if (var6) {
                              this.b(var1, var29, var25, var4, var35 << 24 | var23);
                           } else {
                              this.a(var1, var29, var25, var4, var35 << 24 | var23);
                           }
                        }
                     }

                     var25 += var30;
                  }
               }
            }

            e(var1).disableScissor();
         }
      }
   }

   private List<com.duelsenjoyer.client.module.Module> y() {
      List var1 = this.f_ah;
      var1.clear();

      for (com.duelsenjoyer.client.module.Module var3 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
         if (var3.isActive() && !(var3 instanceof com.duelsenjoyer.client.module.theme.Theme) && !(var3 instanceof com.duelsenjoyer.client.module.utility.DuelsGui)) {
            var1.add(var3);
         }
      }

      var1.sort(f_aC);
      return var1;
   }

   private void a(float var1, float var2) {
      if (!this.f_X) {
         this.f_X = true;
         this.f_Y = Util.getMillis();
         this.f_ac = var1;
         this.f_ad = var2;
         this.f_aa = 0.0F;
         this.f_ab = 0.0F;
         this.f_af = 0L;
         this.ac();
         a("tab", 1.12F, 0.95F);
      }
   }

   private void z() {
      if (this.f_X) {
         this.f_X = false;
         this.f_af = 0L;
         a("tab", 0.9F, 0.9F);
      }
   }

   private float a(com.duelsenjoyer.client.module.Module var1, long var2) {
      Long var4 = this.f_ae.get(var1);
      return var4 == null ? 0.0F : c((float)(var2 - var4) / com.duelsenjoyer.client.theme.ThemeManager.a(340.0F));
   }

   private void c(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      float var7 = this.f_Z.a(this.f_X ? 1.0F : 0.0F, 300.0F, 25.0F, this.f_aE * i());
      if (!this.f_X && var7 < 0.01F) {
         this.f_Z.a(0.0F);
         this.f_ae.clear();
      } else {
         float var8 = c(var7);
         float var9 = var6 * var8;
         List<com.duelsenjoyer.client.module.Module> var10 = this.f_ai;
         var10.clear();
         var10.addAll(this.y());
         Iterator var11 = this.f_ae.entrySet().iterator();

         while (var11.hasNext()) {
            Entry var12 = (Entry)var11.next();
            com.duelsenjoyer.client.module.Module var13 = (com.duelsenjoyer.client.module.Module)var12.getKey();
            if (var13.isActive() || var4 - (Long)var12.getValue() > (long)com.duelsenjoyer.client.theme.ThemeManager.a(340.0F) + 40L) {
               var11.remove();
            } else if (!var10.contains(var13)) {
               var10.add(var13);
            }
         }

         var10.sort(f_aC);
         int var50 = this.f_ah.size();
         byte var51 = 32;
         byte var14 = 46;
         byte var15 = 48;
         float var16 = 0.0F;

         for (com.duelsenjoyer.client.module.Module var18 : var10) {
            var16 += var51 * (1.0F - e(this.a(var18, var4)));
         }

         int var52 = Math.min(260, this.f_bz - this.f_bx - 40);
         int var53 = this.f_bA - this.f_by - 36;
         int var19 = Math.max(var10.isEmpty() ? 92 : var51, Math.round(var16));
         int var20 = Math.min(var53, var14 + var19 + var15 + 6);
         int var21 = (this.f_bC < this.f_bz ? this.f_bC : this.f_bz) - 10;
         int var22 = var21 - var52;
         int var23 = (this.f_by + this.f_bA) / 2 - var20 / 2;
         int var24 = var23 + var20;
         int var25 = var23 + var14;
         int var26 = var24 - var15;
         this.g(var1, this.f_bx, this.f_by, this.f_bz, this.f_bA, g(16.0F), c(d(-16777216, 0.4F), var9));
         Matrix3x2fStack var27 = var1.pose();
         var27.pushMatrix();
         float var28 = 0.9F + 0.1F * var7;
         float var29 = this.f_ac;
         float var30 = Math.max(var23, Math.min(var24, this.f_ad));
         if (Math.abs(var28 - 1.0F) > 5.0E-4F) {
            var27.translate(var29, var30);
            var27.scale(var28, var28);
            var27.translate(-var29, -var30);
         }

         this.f(var1, var22 + 4, var23 + 10, var21 - 4, var24 + 6, 22.0F, c(d(-16777216, 0.45F), var9));
         this.a(var1, (var22 + var21) / 2.0F, var23, var52 * 0.7F, c(d(f_b, 0.1F), var9));
         int var31 = 0xFF000000 | com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_a, f_b, 0.06F), -16777216, 0.1F) & 16777215;
         int var32 = 0xFF000000 | com.duelsenjoyer.client.theme.ThemeManager.a(f_a, -16777216, 0.32F) & 16777215;
         this.a(var1, var22, var23, var21, var24, g(14.0F), c(d(var31, 0.97F), var9), c(d(var32, 0.97F), var9));
         this.d(var1, var22, var23, var21, var24, g(14.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.35F), 0.16F), var9));
         float var33 = 1.0F / this.f_J;
         int var34 = (var22 + var21) / 2;
         this.c(var1, var22 + 16, var23, var34, var23 + var33, 0.0F, 0, c(d(-1, 0.22F), var9));
         this.c(var1, var34, var23, var21 - 16, var23 + var33, 0.0F, c(d(-1, 0.22F), var9), 0);
         boolean var35 = this.f_X;
         if (var35) {
            this.c(0, 0, this.width, this.height, var1x -> this.z());
            this.c(var22, var23, var21, var24, var0 -> {});
         }

         int var36 = var22 + 12;
         int var37 = var23 + 11;
         this.a(var1, var36 + 12, var37 + 12, 20.0F, c(d(f_b, 0.25F), var9));
         this.a(var1, var36, var37, var36 + 24, var37 + 24, g(8.0F), c(d(f_b, 0.3F), var9), c(d(f_m, 0.1F), var9));
         this.d(var1, var36, var37, var36 + 24, var37 + 24, g(8.0F), c(d(j(f_b), 0.4F), var9));
         this.a(var1, "bolt", var36 + 6, var37 + 6, 12.0F, c(j(f_b), var9));
         this.c(var1, com.duelsenjoyer.client.Lang.a("Active modules"), var36 + 32, var37 + 3, c(f_i, var9));
         this.a(var1, var50 == 0 ? com.duelsenjoyer.client.Lang.a("Nothing is running.") : this.a("%d running", var50), var36 + 32, var37 + 14, c(f_k, var9));
         int var38 = var21 - 18;
         int var39 = var23 + 23;
         boolean var40 = var35 && a(var2, var3, var38 - 9, var39 - 9, var38 + 9, var39 + 9);
         float var41 = this.a((Object)"popclose", var40);
         if (var41 > 0.01F) {
            this.b(var1, var38, var39, 8.0F, c(d(-45730, 0.2F * var41), var9));
         }

         this.b(var1, "close", var38, var39, 9.0F, 1.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -25948, var41), var9));
         if (var35) {
            this.a(var38 - 9, var39 - 9, var38 + 9, var39 + 9, 9.0F, var1x -> this.z());
         }

         this.c(var1, var22 + 12, var25 - 1, var21 - 12, var25 - 1 + var33, 0.0F, c(d(-1, 0.03F), var9), c(d(-1, 0.08F), var9));
         float var42 = Math.max(0.0F, var16 - (var26 - var25));
         this.f_ab = Math.max(0.0F, Math.min(this.f_ab, var42));
         this.f_aa = this.f_aa + (this.f_ab - this.f_aa) * this.b(16.0F);
         if (Math.abs(this.f_ab - this.f_aa) < 0.05F) {
            this.f_aa = this.f_ab;
         }

         e(var1).enableScissor(var22 + 2, var25, var21 - 2, var26);
         float var43 = var25 + 3.0F - this.f_aa;
         int var44 = 0;

         for (com.duelsenjoyer.client.module.Module var46 : var10) {
            float var47 = e(this.a(var46, var4));
            float var48 = var51 * (1.0F - var47);
            if (var43 + var48 >= var25 && var43 <= var26 && var47 < 0.999F) {
               float var49 = e(((float)(var4 - this.f_Y) - 28.0F * Math.min(var44, 10)) / com.duelsenjoyer.client.theme.ThemeManager.a(320.0F));
               this.a(
                  var1,
                  var46,
                  var22 + 8,
                  Math.round(var43),
                  var21 - 8,
                  var51,
                  var25,
                  var26,
                  var2,
                  var3,
                  var4,
                  var9 * (1.0F - var47) * var49,
                  14.0F * var47 + 10.0F * (1.0F - var49),
                  var35 && var47 <= 0.0F
               );
            }

            var43 += var48;
            var44++;
         }

         if (var10.isEmpty()) {
            float var54 = (float)Math.sin(var4 / 800.0) * 1.5F;
            int var56 = (var22 + var21) / 2;
            float var58 = var25 + 26 + var54;
            this.a(var1, var56, var58, 26.0F, c(d(f_b, 0.16F), var9));
            this.b(var1, "moon", var56, var58, 20.0F, 1.0F, c(j(f_b), var9));
            String var59 = com.duelsenjoyer.client.Lang.a("All quiet");
            this.c(var1, var59, var56 - this.j(var59) / 2, var25 + 46, c(f_i, var9));
            this.d(var1, com.duelsenjoyer.client.Lang.a("Every module is switched off."), var56, var25 + 58, c(f_k, var9));
         }

         e(var1).disableScissor();
         if (var42 > 0.0F) {
            float var55 = c(this.f_aa / 12.0F);
            float var57 = c((var42 - this.f_aa) / 12.0F);
            this.a(var1, var22 + 2, var25, var21 - 2, var25 + 10, 0.0F, c(d(var31, 0.97F), var9 * var55), 0);
            this.a(var1, var22 + 2, var26 - 10, var21 - 2, var26, 0.0F, 0, c(d(var32, 0.97F), var9 * var57));
         }

         this.a(var1, var22 + 10, var26 + 10, var21 - 10, var24 - 12, var50, var2, var3, var4, var9, var35);
         var27.popMatrix();
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      com.duelsenjoyer.client.module.Module var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      long var11,
      float var13,
      float var14,
      boolean var15
   ) {
      if (!(var13 <= 0.003F)) {
         Matrix3x2fStack var16 = var1.pose();
         var16.pushMatrix();
         if (var14 > 0.01F) {
            var16.translate(this.d(var14), 0.0F);
         }

         int var17 = var4 + var6 - 4;
         boolean var18 = var10 >= var7 && var10 < var8;
         boolean var19 = var15 && var18 && a(var9, var10, var3, var4, var5, var17);
         float var20 = this.a(new ClickGuiScreen.I_g("pa", var2), var19);
         this.a(var1, var3, var4, var5, var17, g(9.0F), c(d(-1, 0.035F + 0.04F * var20), var13), c(d(-1, 0.015F + 0.03F * var20), var13));
         this.d(var1, var3, var4, var5, var17, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var20), 0.05F + 0.14F * var20), var13));
         boolean var21 = var2.isActive();
         int var22 = com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_b, var21 ? 1.0F : 0.0F);
         this.a(var1, var3 + 5, var4 + 4, var3 + 25, var4 + 24, g(7.0F), c(d(var22, 0.24F), var13), c(d(var22, 0.08F), var13));
         this.b(var1, a(var2), var3 + 15, var4 + 14, 12.0F, 1.0F + 0.08F * var20, c(var21 ? j(f_b) : f_k, var13));
         int var23 = var5 - 40;
         if (var2.keybind.d()) {
            String var24 = this.a(var2.keybind);
            int var25 = Math.min(54, this.b(var24) + 9);
            this.a(var1, var23 - var25, var4 + 8, var23, var4 + 20, g(4.0F), c(d(-16777216, 0.32F), var13), c(d(-16777216, 0.22F), var13));
            this.d(var1, var23 - var25, var4 + 8, var23, var4 + 20, g(4.0F), c(d(-1, 0.08F), var13));
            this.a(var1, this.b(var24, var25 - 8), var23 - var25 + 4, var4 + 10, c(f_j, var13));
            var23 -= var25 + 5;
         }

         int var27 = var3 + 31;
         this.c(var1, this.c(var2.title, var23 - var27 - 2), var27, var4 + 5, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var21 ? 1.0F : 0.4F), var13));
         this.a(var1, this.b(this.a(var2.category), var23 - var27 - 2), var27, var4 + 16, c(f_k, var13));
         this.a(var1, var2, var21, var5 - 33, var4 + 7, var11, var13);
         var16.popMatrix();
         if (var15) {
            int var28 = Math.max(var4, var7);
            int var26 = Math.min(var17, var8);
            if (var26 > var28) {
               this.a(var5 - 38, var28, var5, var26, var5 - 37, Math.max(var4 + 4, var7), var5 - 3, Math.min(var4 + 24, var8), 10.0F, var2x -> {
                  if (var2.isActive()) {
                     var2.toggle();
                     this.f_ae.put(var2, Util.getMillis());
                     a("off");
                  }
               });
               this.a(var3, var28, var5 - 38, var26, var3, var28, var5, var26, g(9.0F), var2x -> {
                  this.f_X = false;
                  this.b(var2);
               });
            }

            if (var19) {
               this.f_I = a(var9, var10, var5 - 38, var4, var5, var17)
                  ? com.duelsenjoyer.client.Lang.a("Switch it off")
                  : com.duelsenjoyer.client.Lang.a("Open its settings");
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, long var9, float var11, boolean var12) {
      int var13 = -42390;
      long var14 = var9 - this.f_af;
      long var16 = 2600L;
      boolean var18 = this.f_af != 0L && var14 < var16 && var6 > 0;
      if (this.f_af != 0L && !var18) {
         this.f_af = 0L;
      }

      boolean var19 = var9 - this.f_ag < 900L;
      boolean var20 = var12 && a(var7, var8, var2, var3, var4, var5);
      float var21 = this.a((Object)"panic", var20 && var6 > 0);
      float var22 = this.a("panicArmed", var18, 18.0F, 7.0F);
      float var23 = this.a("panicDone", var19, 20.0F, 4.0F);
      float var24 = var6 == 0 && !var19 ? 1.0F : 0.0F;
      float var25 = (var3 + var5) / 2.0F;
      if (var22 > 0.01F) {
         float var26 = 0.75F + 0.25F * (float)Math.sin(var9 / 130.0);
         this.a(var1, (var2 + var4) / 2.0F, var25, (var4 - var2) * 0.55F, c(d(var13, 0.3F * var22 * var26), var11));
      }

      int var35 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var13, 0.55F + 0.45F * var21), -11870592, var23);
      float var27 = (0.07F + 0.07F * var21) * (1.0F - var22) + 0.85F * var22;
      this.a(
         var1,
         var2,
         var3,
         var4,
         var5,
         g(10.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var35, var13, var22), var27 * (1.0F - 0.6F * var24)), var11),
         c(
            d(com.duelsenjoyer.client.theme.ThemeManager.a(var35, com.duelsenjoyer.client.theme.ThemeManager.a(var13, -16777216, 0.25F), var22), var27 * 0.7F * (1.0F - 0.6F * var24)),
            var11
         )
      );
      this.d(
         var1,
         var2,
         var3,
         var4,
         var5,
         g(10.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var35, -1, 0.3F * var22), (0.2F + 0.35F * var21 + 0.4F * var22) * (1.0F - 0.6F * var24)), var11)
      );
      if (var18) {
         float var28 = 1.0F - (float)var14 / (float)var16;
         float var29 = var2 + 8.0F + (var4 - var2 - 16) * var28;
         this.g(var1, var2 + 8, var5 - 4, var29, var5 - 2.5F, 0.75F, c(d(-1, 0.65F), var11));
      }

      int var30;
      String var36;
      String var37;
      if (var19) {
         var36 = com.duelsenjoyer.client.Lang.a("All switched off");
         var37 = "check";
         var30 = com.duelsenjoyer.client.theme.ThemeManager.a(-11870592, -1, 0.3F);
      } else if (var6 == 0) {
         var36 = com.duelsenjoyer.client.Lang.a("Nothing to disable");
         var37 = "power";
         var30 = f_k;
      } else if (var18) {
         var36 = com.duelsenjoyer.client.Lang.a("Click again to confirm");
         var37 = "power";
         var30 = -1;
      } else {
         var36 = com.duelsenjoyer.client.Lang.a("Disable all") + "  ·  " + i(var6);
         var37 = "power";
         var30 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var13, 0.35F), -1, var21);
      }

      int var31 = this.j(var36) + 16;
      int var32 = (var2 + var4) / 2 - var31 / 2;
      float var33 = var18 ? (float)Math.sin(var14 / 18.0) * 1.2F * (float)Math.exp(-var14 / 160.0) : 0.0F;
      Matrix3x2fStack var34 = var1.pose();
      var34.pushMatrix();
      if (Math.abs(var33) > 0.01F) {
         var34.translate(this.d(var33), 0.0F);
      }

      this.b(var1, var37, var32 + 5.0F, var25, 11.0F, 1.0F + 0.25F * a(this.f_ag, var9), c(var30, var11));
      this.a(var1, var36, var32 + 16 + this.a(var36, true) / 2.0F, var25, c(var30, var11), true);
      var34.popMatrix();
      if (var12) {
         this.a(var2, var3, var4, var5, g(10.0F), var7x -> {
            if (var6 == 0) {
               a("off", 0.7F, 0.6F);
            } else if (this.f_af != 0L && Util.getMillis() - this.f_af < var16) {
               this.b((var2 + var4) / 2.0F, var25);
            } else {
               this.f_af = Util.getMillis();
               a("click", 0.8F, 1.0F);
            }
         });
         if (var20 && var6 > 0) {
            this.f_I = var18
               ? com.duelsenjoyer.client.Lang.a("Click again: every module turns off.")
               : com.duelsenjoyer.client.Lang.a("Turns every module off at once.");
         }
      }
   }

   private void b(float var1, float var2) {
      long var3 = Util.getMillis();
      ArrayList var5 = new ArrayList<>(this.y());

      for (int var6 = 0; var6 < var5.size(); var6++) {
         this.f_ae.put((com.duelsenjoyer.client.module.Module)var5.get(var6), var3 + Math.min(var6, 14) * 32L);
      }

      com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class, com.duelsenjoyer.client.module.utility.DuelsGui.class);
      this.f_af = 0L;
      this.f_ag = var3;
      this.c(var1, var2);
      this.c(var1 - 30.0F, var2);
      this.c(var1 + 30.0F, var2);
      a("off", 0.8F, 1.0F);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, float var6) {
      this.a(var1, var2, var3, var4, var5, g(11.0F), c(d(-1, 0.05F), var6), c(d(-1, 0.02F), var6));
      this.d(var1, var2, var3, var4, var5, g(11.0F), c(d(-1, 0.075F), var6));
      float var7 = 1.0F / this.f_J;
      int var8 = (var2 + var4) / 2;
      this.c(var1, var2 + 10, var3, var8, var3 + var7, 0.0F, 0, c(d(-1, 0.1F), var6));
      this.c(var1, var8, var3, var4 - 10, var3 + var7, 0.0F, c(d(-1, 0.1F), var6), 0);
   }

   private void b(long var1) {
      String var3;
      int var4;
      if (this.f_y != null) {
         var3 = "list:" + this.f_y.name;
         var4 = 1002;
      } else if (this.f_A != null) {
         var3 = "set:" + this.f_A.name;
         var4 = 1001;
      } else if (this.f_bk != ClickGuiScreen.I_r.Modules) {
         var3 = this.f_bk.name() + this.M();
         var4 = this.f_r.size() + this.f_bk.ordinal();
      } else if (!this.f_u.isEmpty()) {
         var3 = com.duelsenjoyer.client.theme.ThemeManager.f_G == 1 ? "search#grid" : "search";
         var4 = -1;
      } else {
         var3 = "cat:" + this.f_t.name + (com.duelsenjoyer.client.theme.ThemeManager.f_G == 1 ? "#grid" : "");
         var4 = this.f_r.indexOf(this.f_t);
      }

      if (!var3.equals(this.f_bD)) {
         boolean var5 = this.f_bD.isEmpty();
         this.f_bG = var4 >= this.f_bE ? 1.0F : -1.0F;
         this.f_bD = var3;
         this.f_bE = var4;
         this.f_bF = var1;
         this.f_bc = !var5;
         this.f_bJ.removeIf(var1x -> var1x.a() >= this.f_bB && var1x.c() <= this.f_bC);
      }
   }

   private float b(int var1, long var2) {
      if (this.f_bF == 0L || com.duelsenjoyer.client.theme.ThemeManager.f() == com.duelsenjoyer.client.theme.ThemeManager.I_g.None) {
         return 1.0F;
      }

      if (!this.f_bc) {
         return c(this.a(2 + Math.min(var1, 14), 30.0F, 1.0F) * 1.2F);
      }

      float var4 = com.duelsenjoyer.client.theme.ThemeManager.a(24.0F) * Math.min(var1, 12);
      return e(((float)(var2 - this.f_bF) - var4) / com.duelsenjoyer.client.theme.ThemeManager.a(300.0F));
   }

   private float a(GuiGraphicsExtractor var1, int var2, long var3) {
      float var5 = this.b(var2, var3);
      var1.pose().pushMatrix();
      if (var5 < 1.0F) {
         float var6 = Math.round((1.0F - var5) * 9.0F * this.f_J) / this.f_J;
         var1.pose().translate(0.0F, var6);
      }

      return var5;
   }

   private void d(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      this.b(var4);
      float var7 = this.f_bF != 0L && this.f_bc ? Math.min(1.0F, (float)(var4 - this.f_bF) / com.duelsenjoyer.client.theme.ThemeManager.a(380.0F)) : 1.0F;
      float var8 = f(var7);
      com.duelsenjoyer.client.theme.ThemeManager.I_g var9 = com.duelsenjoyer.client.theme.ThemeManager.f();
      float var10 = var6 * (var9 == com.duelsenjoyer.client.theme.ThemeManager.I_g.None ? 1.0F : e(var7 * 1.25F));
      e(var1).enableScissor(this.f_bB + 1, this.f_by + 1, this.f_bC - 1, this.f_bA - 1);
      Matrix3x2fStack var11 = var1.pose();
      var11.pushMatrix();
      if (var7 < 1.0F) {
         if (var9 == com.duelsenjoyer.client.theme.ThemeManager.I_g.Slide) {
            float var12 = Math.round((1.0F - var8) * 16.0F * this.f_bG * this.f_J) / this.f_J;
            var11.translate(0.0F, var12);
         } else if (var9 == com.duelsenjoyer.client.theme.ThemeManager.I_g.Zoom) {
            float var15 = 0.96F + 0.04F * var8;
            float var13 = (this.f_bB + this.f_bC) / 2.0F;
            float var14 = (this.f_by + this.f_bA) / 2.0F;
            var11.translate(var13, var14);
            var11.scale(var15, var15);
            var11.translate(-var13, -var14);
         }
      }

      if (this.f_y != null) {
         this.h(var1, var2, var3, var4, var10);
      } else if (this.f_A != null) {
         this.g(var1, var2, var3, var4, var10);
      } else if (this.f_bk == ClickGuiScreen.I_r.Configs) {
         this.j(var1, var2, var3, var4, var10);
      } else if (this.f_bk == ClickGuiScreen.I_r.Games) {
         this.i(var1, var2, var3, var4, var10);
      } else if (this.f_bk == ClickGuiScreen.I_r.Friends) {
         this.l(var1, var2, var3, var4, var10);
      } else {
         this.f(var1, var2, var3, var4, var10);
      }

      var11.popMatrix();
      e(var1).disableScissor();
   }

   ClickGuiScreen(Screen var1, boolean var2) {
      this((com.duelsenjoyer.client.module.Module)null);
      this.f_cF = var2;
      this.f_cG = var1;
   }

   private static String c(String var0) {
      return var0.length() <= 32 ? var0 : var0.substring(0, 16) + "…" + var0.substring(var0.length() - 12);
   }

   private void A() {
      if (this.f_cI != 1) {
         if (this.f_cI == 2) {
            this.onClose();
         } else if (this.f_cH.isBlank()) {
            this.d(com.duelsenjoyer.client.Lang.a("Paste your licence key first."));
         } else {
            this.f_cI = 1;
            this.f_cJ = Util.getMillis();
            a("click", 1.05F, 0.9F);
         }
      }
   }

   private void d(String var1) {
      this.f_cI = 3;
      this.f_cJ = Util.getMillis();
      this.f_cK = var1;
      a("off", 0.8F, 1.0F);
   }

   private void B() {
      if (this.f_cI != 1 && this.f_cI != 2) {
         String var1 = this.minecraft == null ? null : this.minecraft.keyboardHandler.getClipboard();
         if (var1 != null) {
            var1 = var1.replaceAll("\\s", "");
            if (!var1.isEmpty()) {
               this.f_cH = var1.substring(0, Math.min(512, var1.length()));
               this.f_cM = Util.getMillis();
               this.f_bb = this.f_cM;
               if (this.f_cI == 3) {
                  this.f_cI = 0;
               }

               a("tick", 1.15F, 0.9F);
            }
         }
      }
   }

   private void C() {
      if (this.minecraft != null) {
         this.minecraft.keyboardHandler.setClipboard(com.duelsenjoyer.client.license.LicenseManager.g());
         this.f_cL = Util.getMillis();
         a("on", 1.2F, 0.8F);
      }
   }

   private boolean a(KeyEvent var1) {
      int var2 = var1.key();
      boolean var3 = var1.hasControlDownWithQuirk();
      this.f_bb = Util.getMillis();
      if (var2 == 41) {
         if (this.f_cU != null) {
            this.f_cU = null;
            a("tick", 0.85F, 0.5F);
         } else {
            this.onClose();
         }
      } else if (var2 == 40 || var2 == 88) {
         this.A();
      } else if (var1.isPaste()) {
         this.B();
         this.e((Object)"lic");
      } else if (var2 == 42 && !this.f_cH.isEmpty() && this.f_cI != 1) {
         this.e((Object)"lic");
         this.f_cH = var3 ? "" : this.f_cH.substring(0, this.f_cH.length() - 1);
         if (this.f_cI == 3) {
            this.f_cI = 0;
         }
      }

      return true;
   }

   private void e(String var1) {
      if (this.f_cI != 1 && this.f_cI != 2) {
         for (int var2 = 0; var2 < var1.length(); var2++) {
            char var3 = var1.charAt(var2);
            if (!Character.isWhitespace(var3) && !Character.isISOControl(var3) && this.f_cH.length() < 512) {
               this.f_cH = this.f_cH + var3;
            }
         }

         if (this.f_cI == 3) {
            this.f_cI = 0;
         }
      }
   }

   private void e(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      if (this.f_cI == 1 && var4 - this.f_cJ > 560L) {
         com.duelsenjoyer.client.license.LicenseKeyCodec.I_c var7 = com.duelsenjoyer.client.license.LicenseManager.b(this.f_cH.trim());
         if (var7 == com.duelsenjoyer.client.license.LicenseKeyCodec.I_c.f_OK) {
            this.f_cI = 2;
            this.f_cJ = var4;
            this.f_cH = "";
            this.c(this.f_cN, this.f_cO);
            this.c(this.f_cN - 40.0F, this.f_cO);
            this.c(this.f_cN + 40.0F, this.f_cO);
            a("on", 1.0F, 1.0F);
         } else {
            this.d(com.duelsenjoyer.client.Lang.a(com.duelsenjoyer.client.license.LicenseManager.a(var7)));
         }
      }

      int var89 = Math.min(330, this.width - 24);
      int var8 = Math.min(272, this.height - 20);
      this.f_bx = (this.width - var89) / 2;
      this.f_bz = this.f_bx + var89;
      this.f_by = Math.max(6, (this.height - var8) / 2 - 4);
      this.f_bA = this.f_by + var8;
      this.f_bB = this.f_bx;
      this.f_bC = this.f_bz;
      int var9 = this.f_bx;
      int var10 = this.f_bz;
      int var11 = this.f_by;
      Matrix3x2fStack var12 = var1.pose();
      var12.pushMatrix();
      float var13 = this.f_bY;
      float var14 = this.d(this.f_bZ);
      float var15 = 0.0F;
      if (this.f_cI == 3) {
         float var16 = (float)(var4 - this.f_cJ) / com.duelsenjoyer.client.theme.ThemeManager.a(460.0F);
         if (var16 < 1.0F) {
            var15 = (float)Math.sin(var16 * 3.141592653589793 * 7.0) * 7.0F * (1.0F - var16) * (1.0F - var16);
         }
      }

      float var90 = (var9 + var10) / 2.0F;
      float var17 = (var11 + this.f_bA) / 2.0F;
      var12.translate(var90 + this.d(var15), var17 + var14);
      var12.scale(var13, var13);
      var12.translate(-var90, -var17);
      this.a(var1, var4, var6);
      this.c(var1, var2, var3, var6);
      boolean var18 = this.f();
      int var19 = var18 ? var2 : -10000;
      int var20 = var18 ? var3 : -10000;
      this.f_aF = var19;
      this.f_aG = var20;
      this.d(var1, var19, var20, var6);
      float var21 = this.a(0, var4);
      float var22 = var6 * var21;
      byte var23 = 22;
      float var24 = d(Math.round(var23 * this.f_J)) / this.f_J;
      int var25 = var11 + 20;
      float var26 = 0.85F + 0.15F * (float)Math.sin(var4 / 1400.0);
      var12.pushMatrix();
      var12.translate(var90, var25 + 11.0F);
      float var27 = 0.85F + 0.15F * var21;
      var12.scale(var27, var27);
      var12.translate(-var90, -(var25 + 11.0F));
      this.a(var1, var90, var25 + 11.0F, 50.0F, c(d(f_b, 0.26F * var26), var22));
      this.a(var1, var90 - var24 / 2.0F, var25, var23, var22);
      this.a(var1, var90 - var24 / 2.0F, var25, var24, var23, var4, var22);
      var12.popMatrix();
      String var28 = "DuelsEnjoyer";
      float var29 = this.a(1, var4);
      int var30 = var11 + 50 + Math.round(6.0F * (1.0F - var29));
      this.e(var1, var28, Math.round(var90) - this.k(var28) / 2, var30, c(f_i, var6 * var29));
      String var31 = this.b(com.duelsenjoyer.client.Lang.a("Activate your licence to unlock the client."), var89 - 40);
      this.d(var1, var31, Math.round(var90), var30 + 17, c(f_k, var6 * var29));
      int var32 = var9 + 20;
      int var33 = var10 - 20;
      float var34 = this.a(2, var4);
      float var35 = var6 * var34;
      int var36 = var11 + 92 + Math.round(6.0F * (1.0F - var34));
      this.c(var1, com.duelsenjoyer.client.Lang.a("Your HWID"), var32 + 2, var36, c(f_j, var35));
      int var37 = var36 + 12;
      int var38 = var37 + 22;
      float var39 = (var37 + var38) / 2.0F;
      this.a(var1, var32, var37, var33, var38, g(9.0F), c(d(-16777216, 0.3F), var35), c(d(-16777216, 0.2F), var35));
      this.d(var1, var32, var37, var33, var38, g(9.0F), c(d(-1, 0.08F), var35));
      this.b(var1, "cpu", var32 + 13, var39, 10.0F, 1.0F, c(d(j(f_b), 0.85F), var35));
      this.a(var1, this.b(c(com.duelsenjoyer.client.license.LicenseManager.g()), var33 - var32 - 52), var32 + 25, Math.round(var39 - 4.408125F), c(f_j, var35));
      float var40 = var33 - 13.0F;
      boolean var41 = a(var19, var20, var33 - 24, var37, var33, var38);
      float var42 = this.a((Object)"liccopy", var41);
      float var43 = var4 - this.f_cL < 1600L ? 1.0F : 0.0F;
      float var44 = this.a("liccopied", var43 > 0.5F, 18.0F, 6.0F);
      this.a(
         var1,
         var44 > 0.5F ? "check" : "copy",
         var40,
         var39,
         9.0F,
         var44 > 0.5F ? -11870592 : f_b,
         var44 > 0.5F ? -7934036 : j(f_b),
         Math.max(var42, var44),
         0.3F,
         var35
      );
      if (var44 > 0.01F) {
         this.b(var1, com.duelsenjoyer.client.Lang.a("Copied"), var33 - 28, Math.round(var39 - 4.408125F), c(-7934036, var35 * var44));
      }

      this.a(var33 - 24, var37, var33, var38, var40 - 9.0F, var39 - 9.0F, var40 + 9.0F, var39 + 9.0F, 9.0F, var1x -> this.C());
      if (var41) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Copy your HWID and send it to the admin");
      }

      float var45 = this.a(3, var4);
      float var46 = var6 * var45;
      int var47 = var38 + 14 + Math.round(6.0F * (1.0F - var45));
      this.c(var1, com.duelsenjoyer.client.Lang.a("Licence key"), var32 + 2, var47, c(f_j, var46));
      int var48 = var47 + 12;
      int var49 = var48 + 24;
      float var50 = (var48 + var49) / 2.0F;
      boolean var51 = a(var19, var20, var32, var48, var33, var49);
      boolean var52 = this.f_cI == 3;
      boolean var53 = this.c((Object)"lic");
      float var54 = this.a("lichov", var51, 18.0F, 8.0F);
      float var55 = this.a("licfocus", var53, 14.0F, 7.0F);
      float var56 = this.a("licerr", var52, 14.0F, 5.0F);
      float var57 = this.a(new ClickGuiScreen.I_g("fieldr", "lic")).a(var53 ? 1.0F : 0.0F, 300.0F, 20.0F, this.f_aE * i());
      int var58 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.4F + 0.6F * var55), -41862, var56);
      this.a(
         var1,
         var90,
         var50,
         (var33 - var32) * (0.42F + 0.04F * var55),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, -41862, var56), 0.05F + 0.05F * var54 + 0.12F * var55), var46)
      );
      this.a(var1, var32, var48, var33, var49, g(10.0F), c(d(-16777216, 0.34F), var46), c(d(-16777216, 0.24F), var46));
      float var59 = 0.035F * var54 + 0.05F * var55;
      if (var59 > 0.002F) {
         this.a(
            var1,
            var32,
            var48,
            var33,
            var49,
            g(10.0F),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.35F * var55), var59), var46),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.5F * var55), var59 * 0.4F), var46)
         );
      }

      this.d(var1, var32, var48, var33, var49, g(10.0F), c(d(var58, 0.16F + 0.12F * var54 + 0.38F * var55 + 0.3F * var56), var46));
      float var60 = 0.5F + 2.0F * Math.max(var57, var56 * 0.75F);
      this.d(var1, var32 - var60, var48 - var60, var33 + var60, var49 + var60, g(10.0F) + var60, c(d(var58, 0.28F * c(var57) + 0.15F * var56), var46));
      if (var55 > 0.01F) {
         float var61 = Math.max(0.0F, (var33 - var32) / 2.0F - g(10.0F) * 0.8F) * e(var55);
         float var62 = Math.max(1, Math.round(this.f_J / 2.0F)) / this.f_J;
         int var63 = c(d(j(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, -41862, var56)), 0.85F * var55), var46);
         this.c(var1, var90 - var61, var49 - var62 * 2.0F, var90, var49 - var62, 0.0F, 0, var63);
         this.c(var1, var90, var49 - var62 * 2.0F, var90 + var61, var49 - var62, 0.0F, var63, 0);
      }

      float var91 = (float)(var4 - this.f_cM) / com.duelsenjoyer.client.theme.ThemeManager.a(520.0F);
      if (var91 >= 0.0F && var91 < 1.0F) {
         float var92 = var32 + (var33 - var32) * e(var91);
         float var94 = (float)Math.sin(3.141592653589793 * var91);
         int var64 = c(d(j(f_b), 0.3F * var94), var46);
         float var65 = var64 >>> 24;
         int var66 = var64 & 16777215;
         GuiWidgetHelper.a(e(var1), var32, var48, var33, var49, g(10.0F), var92 - 40.0F, var48, var92 + 12.0F, var49, 1.0F / this.f_J, 4.0F, (var3x, var4x) -> {
            float var5 = var3x < var92 ? 1.0F - (var92 - var3x) / 40.0F : 1.0F - (var3x - var92) / 12.0F;
            return Math.round(var65 * Math.max(0.0F, var5)) << 24 | var66;
         });
      }

      this.b(var1, "key", var32 + 13, var50, 10.0F, 1.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var55), var46));
      String var93 = com.duelsenjoyer.client.Lang.a("Paste");
      int var95 = this.j(var93) + 26;
      int var96 = var33 - 4;
      int var97 = var96 - var95;
      int var98 = Math.round(var50 - 8.5F);
      boolean var67 = a(var19, var20, var97, var98, var96, var98 + 17);
      float var68 = this.a((Object)"licpaste", var67);
      this.a(
         var1,
         var97,
         var98,
         var96,
         var98 + 17,
         g(8.5F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var68), 0.07F + 0.12F * var68), var46),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var68), 0.03F + 0.08F * var68), var46)
      );
      this.d(var1, var97, var98, var96, var98 + 17, g(8.5F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var68), 0.1F + 0.3F * var68), var46));
      this.b(var1, "clipboard", var97 + 10, var50, 8.0F, 1.0F + 0.08F * var68, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, j(f_b), var68), var46));
      this.a(var1, var93, var97 + 17 + this.j(var93) / 2.0F, var50, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var68), var46), true);
      this.c(var32, var48, var97 - 2, var49, var1x -> this.d((Object)"lic"));
      this.a(var97, var98, var96, var98 + 17, g(8.5F), var1x -> {
         this.B();
         this.d((Object)"lic");
      });
      int var69 = var32 + 25;
      int var70 = var97 - 8 - var69;
      boolean var71 = this.f_cI != 1 && this.f_cI != 2;
      this.a(
         var1,
         "lic",
         this.f_cH.isEmpty() ? "" : this.g(this.f_cH, var70 - 4),
         this.b(com.duelsenjoyer.client.Lang.a("Paste your key here…"), var70),
         var69,
         Math.round(var50 - 4.408125F),
         var71 ? var55 : 0.0F,
         c(f_i, var46),
         c(f_k, var46),
         var46
      );
      float var72 = this.a(4, var4);
      float var73 = var6 * var72;
      int var74 = var49 + 14 + Math.round(6.0F * (1.0F - var72));
      int var75 = var74 + 26;
      this.f_cN = var90;
      this.f_cO = (var74 + var75) / 2.0F;
      boolean var76 = a(var19, var20, var32, var74, var33, var75);
      float var77 = this.a((Object)"licbtn", var76);
      float var78 = this.a("licok", this.f_cI == 2, 10.0F, 10.0F);
      if (var78 < 0.99F) {
         String var79 = this.f_cI == 1 ? "" : (this.f_cI == 3 ? com.duelsenjoyer.client.Lang.a("Try again") : com.duelsenjoyer.client.Lang.a("Redeem key"));
         this.a(var1, var32, var74, var33, var75, var79, var77, var73 * (1.0F - var78));
         if (this.f_cI == 1) {
            String var80 = com.duelsenjoyer.client.Lang.a("Checking");
            float var81 = this.a(var80, true);
            float var82 = var90 - (var81 + 22.0F) / 2.0F;
            this.a(var1, var80, var82 + var81 / 2.0F, this.f_cO, c(-1, var73), true);

            for (int var83 = 0; var83 < 3; var83++) {
               float var84 = 0.5F + 0.5F * (float)Math.sin(var4 / 150.0 - var83 * 0.9);
               this.b(var1, var82 + var81 + 7.0F + var83 * 6.0F, this.f_cO + 1.0F - 1.5F * var84, 1.6F, c(d(-1, 0.35F + 0.65F * var84), var73));
            }

            float var108 = (float)((var4 - this.f_cJ) % 900L) / 900.0F;
            float var111 = var32 + (var33 - var32) * var108;
            this.a(var1, var32, var74, var33, var75, g(9.0F), var111, var75, 26.0F, c(d(-1, 0.35F), var73));
         }

         if (this.f_cI == 3) {
            float var101 = (float)(var4 - this.f_cJ) / com.duelsenjoyer.client.theme.ThemeManager.a(700.0F);
            if (var101 < 1.0F) {
               this.g(var1, var32, var74, var33, var75, g(9.0F), c(d(-45730, 0.55F * (1.0F - var101) * (1.0F - var101)), var73));
            }
         }
      }

      if (var78 > 0.01F) {
         int var99 = -11870592;
         int var102 = -15293622;
         this.a(var1, var90, this.f_cO + 2.0F, (var33 - var32) * 0.6F, c(d(var99, 0.3F * var78), var73));
         this.a(
            var1, var32, var74, var33, var75, g(9.0F), c(com.duelsenjoyer.client.theme.ThemeManager.a(var99, -1, 0.12F * var77), var73 * var78), c(var102, var73 * var78)
         );
         this.d(var1, var32, var74, var33, var75, g(9.0F), c(d(-4458544, 0.55F), var73 * var78));
         boolean var104 = var4 - this.f_cJ > 900L;
         String var106 = var104 ? com.duelsenjoyer.client.Lang.a("Continue") : com.duelsenjoyer.client.Lang.a("Licence activated");
         float var109 = this.a(var106, true);
         float var112 = var90 - (var109 + 16.0F) / 2.0F;
         Long var85 = this.f_cJ;
         float var86 = this.f_cI == 2 ? a(var85.longValue(), var4) : 0.0F;
         this.b(var1, var104 ? "chevron-right" : "check", var112 + 5.0F, this.f_cO, 10.0F, 1.0F + 0.5F * var86, c(-1, var73 * var78));
         this.a(var1, var106, var112 + 16.0F + var109 / 2.0F, this.f_cO, c(-1, var73 * var78), true);
      }

      this.a(var32, var74, var33, var75, g(9.0F), var1x -> this.A());
      float var100 = this.a(5, var4);
      float var103 = var6 * var100;
      int var105 = var75 + 13;
      String var107;
      String var110;
      int var113;
      if (this.f_cI == 3) {
         var107 = this.f_cK;
         var110 = "alert";
         var113 = -30059;
      } else if (com.duelsenjoyer.client.license.LicenseManager.a()) {
         var107 = com.duelsenjoyer.client.Lang.a("Licence active") + "  ·  " + com.duelsenjoyer.client.license.LicenseManager.c();
         var110 = "check";
         var113 = -7934036;
      } else {
         var107 = com.duelsenjoyer.client.Lang.a("No licence activated yet.");
         var110 = "lock";
         var113 = f_k;
      }

      String var114 = this.b(var107, var89 - 60);
      float var115 = this.b(var114) + 14.0F;
      float var87 = var90 - var115 / 2.0F;
      float var88 = this.f_cI == 3 ? this.a((Object)"licmsg", true) : 1.0F;
      this.b(var1, var110, var87 + 4.5F, var105 + 4.408125F, 9.0F, 1.0F, c(var113, var103 * var88));
      this.a(var1, var114, var87 + 14.0F, var105, c(var113, var103 * var88));
      if (this.f_cI != 3) {
         this.f_V.remove("licmsg");
      }

      this.a(var1, var9 + 20, var10 - 20, this.f_bA - 26, 0.08F, var103);
      this.d(
         var1,
         this.b(com.duelsenjoyer.client.Lang.a("The key is bound to this PC. Send your HWID to the admin."), var89 - 30),
         Math.round(var90),
         this.f_bA - 17,
         c(d(f_k, 0.8F), var103)
      );
      this.b(var1, var4, var6);
      this.f_aF = var2;
      this.f_aG = var3;
      this.a(var1, var2, var3, var4, var18, var6);
      this.c(var1, var4, var6);
      this.d(var1, var4, var6);
      var12.popMatrix();
      if (var18) {
         this.a(var2, var3, var4);
      }

      if (this.f_I != null) {
         this.a(var1, this.f_I, var4, var6);
      } else {
         this.a(var1, (String)null, (long)var4, (float)var6);
      }
   }

   private ClickGuiScreen.I_c b(int var1, int var2) {
      for (int var3 = this.f_s.size() - 1; var3 >= 0; var3--) {
         ClickGuiScreen.I_c var4 = this.f_s.get(var3);
         if (a(var1, var2, var4.a(), var4.b(), var4.c(), var4.d())) {
            return var4;
         }
      }

      return null;
   }

   private void a(int var1, int var2, long var3) {
      ClickGuiScreen.I_c var5 = this.b(var1, var2);
      if (var5 != null && var5.f()) {
         var5 = null;
      }

      long var6 = var5 == null ? -9223372036854775808L : var5.a() * 73856093L ^ var5.b() * 19349663L ^ var5.c() * 83492791L ^ var5.d();
      if (var6 != this.f_bH) {
         boolean var8 = Math.abs(this.f_w - this.f_v) > 0.5F;
         if (var5 != null && !var8 && this.f_B == null && var3 - this.f_bI > 45L) {
            a();
            this.f_bI = var3;
         }

         this.f_bH = var6;
      }
   }

   private static float a(ClickGuiScreen.I_c var0) {
      float var1 = (var0.j() - var0.h()) / 2.0F;
      float var2 = (var0.i() - var0.g()) / 2.0F;
      float var3 = var0.k() >= 0.0F ? var0.k() : g(9.0F);
      return Math.max(0.0F, Math.min(var3, Math.min(var1, var2)));
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, long var4, boolean var6, float var7) {
      ClickGuiScreen.I_c var8 = var6 && this.f_B == null ? this.b(var2, var3) : null;
      if (var8 != null && var8.f()) {
         var8 = null;
      }

      boolean var9 = var8 != null;
      if (var9) {
         float var10 = var8.g();
         float var11 = var8.h();
         float var12 = var8.i();
         float var13 = var8.j();
         float var14 = a(var8);
         float var15 = Math.abs((var10 + var12) / 2.0F - (this.f_aJ.f_a + this.f_aL.f_a) / 2.0F);
         float var16 = Math.abs((var11 + var13) / 2.0F - (this.f_aK.f_a + this.f_aM.f_a) / 2.0F);
         if (this.f_aJ.f_c && !(this.f_aN < 0.06F) && !(var15 > 170.0F) && !(var16 > 130.0F)) {
            float var17 = this.f_aE * i();
            this.f_aJ.a(var10, 460.0F, 36.0F, var17);
            this.f_aK.a(var11, 460.0F, 36.0F, var17);
            this.f_aL.a(var12, 460.0F, 36.0F, var17);
            this.f_aM.a(var13, 460.0F, 36.0F, var17);
            this.f_cP.a(var14, 460.0F, 40.0F, var17);
         } else {
            this.f_aJ.a(var10);
            this.f_aK.a(var11);
            this.f_aL.a(var12);
            this.f_aM.a(var13);
            this.f_cP.a(var14);
         }
      }

      this.f_aN = this.f_aN + ((var9 ? 1.0F : 0.0F) - this.f_aN) * this.b(var9 ? 20.0F : 9.0F);
      if (!(this.f_aN < 0.01F) && this.f_aJ.f_c) {
         float var20 = this.f_aJ.f_a;
         float var22 = this.f_aK.f_a;
         float var24 = this.f_aL.f_a;
         float var26 = this.f_aM.f_a;
         if (!(var24 - var20 < 2.0F) && !(var26 - var22 < 2.0F)) {
            float var28 = 0.0F;
            if (this.f_aO != 0L) {
               float var29 = (float)(var4 - this.f_aO) / 1000.0F * i() / com.duelsenjoyer.client.theme.ThemeManager.b().duration;
               var28 = var29 < 0.05F ? var29 / 0.05F : (float)Math.exp(-(var29 - 0.05F) * 11.0F);
               if (var28 < 0.01F && var29 > 0.05F) {
                  this.f_aO = 0L;
                  var28 = 0.0F;
               }
            }

            float var30 = var28 * Math.min(1.5F, (var26 - var22) * 0.06F);
            var20 += var30;
            var22 += var30;
            var24 -= var30;
            var26 -= var30;
            float var31 = this.f_aN * var7;
            float var32 = Math.max(0.0F, Math.min(this.f_cP.f_a - var30, Math.min(var24 - var20, var26 - var22) / 2.0F));
            this.a(var1, var20, var22, var24, var26, var32, c(d(-1, 0.05F + 0.06F * var28), var31), c(d(-1, 0.02F + 0.05F * var28), var31));
            float var18 = c((var2 - var20) / Math.max(1.0F, var24 - var20));
            float var19 = 0.1F + 0.1F * var28;
            this.c(
               var1,
               var20,
               var22,
               var24,
               var26,
               var32,
               c(d(f_b, var19 * (0.25F + 0.75F * (1.0F - var18))), var31),
               c(d(f_b, var19 * (0.25F + 0.75F * var18)), var31)
            );
            this.d(var1, var20, var22, var24, var26, var32, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.55F), 0.2F + 0.35F * var28), var31));
         }
      }
   }

   private void c(GuiGraphicsExtractor var1, long var2, float var4) {
      com.duelsenjoyer.client.theme.ThemeManager.I_b var5 = com.duelsenjoyer.client.theme.ThemeManager.g();
      Iterator var6 = this.f_bJ.iterator();

      while (var6.hasNext()) {
         ClickGuiScreen.I_m var7 = (ClickGuiScreen.I_m)var6.next();
         float var8 = (float)(var2 - var7.h()) / com.duelsenjoyer.client.theme.ThemeManager.a(560.0F);
         boolean var9 = var7.j() == this.f_cW && var7.k() == this.f_cX && var7.l() == this.f_cY && var7.m() == this.f_cZ && var2 - this.f_da < 250L;
         float var10 = !Float.isNaN(var7.i()) && var9 ? var7.i() - this.f_v : 0.0F;
         if (!(var8 >= 1.0F) && var5 != com.duelsenjoyer.client.theme.ThemeManager.I_b.None && !(Math.abs(var10) > 400.0F)) {
            float var11 = var7.a();
            float var12 = var7.b() + var10;
            float var13 = var7.c();
            float var14 = var7.d() + var10;
            float var15 = var7.f();
            float var16 = var7.g() + var10;
            boolean var17 = !Float.isNaN(var7.i());
            if (var17) {
               e(var1).enableScissor(var7.j() - 4, var7.k(), var7.l() + 4, var7.m());
            }

            float var18 = e(var8);
            float var19 = (1.0F - var8) * (1.0F - var8);
            if (var5 == com.duelsenjoyer.client.theme.ThemeManager.I_b.Ripple) {
               double var20 = a((double)(var15 - var11), (double)(var16 - var12));
               double var22 = a((double)(var15 - var13), (double)(var16 - var12));
               double var24 = a((double)(var15 - var11), (double)(var16 - var14));
               double var26 = a((double)(var15 - var13), (double)(var16 - var14));
               float var28 = (float)Math.max(Math.max(var20, var22), Math.max(var24, var26));
               int var29 = c(d(j(f_b), 0.3F * var19), var4);
               int var30 = c(d(-1, 0.35F * var19), var4);
               float var31 = Math.max(4.0F, var28 * 1.35F * var18);
               float var32 = 10.0F + 14.0F * var18;
               float var33 = Math.max(var11, Math.min(var13, var15));
               float var34 = Math.max(var12, Math.min(var14, var16));
               this.a(var1, var11, var12, var13, var14, var7.e(), var33, var34, var31, var29);
               this.a(var1, var11, var12, var13, var14, var7.e(), var33, var34, var32, var30);
            } else {
               float var35 = 4.0F * var18;
               this.d(var1, var11 - var35, var12 - var35, var13 + var35, var14 + var35, var7.e() + var35, c(d(f_b, 0.75F * (1.0F - var8)), var4));
               this.g(var1, var11, var12, var13, var14, var7.e(), c(d(-1, 0.09F * var19), var4));
            }

            if (var17) {
               e(var1).disableScissor();
            }
         } else {
            var6.remove();
         }
      }
   }

   private void c(float var1, float var2) {
      if (com.duelsenjoyer.client.theme.ThemeManager.g() != com.duelsenjoyer.client.theme.ThemeManager.I_b.None) {
         long var3 = Util.getMillis();
         ThreadLocalRandom var5 = ThreadLocalRandom.current();
         byte var6 = 12;

         for (int var7 = 0; var7 < var6; var7++) {
            double var8 = (double)var7 / var6 * 3.141592653589793 * 2.0 + var5.nextDouble(-0.25, 0.25);
            float var10 = 11.0F + var5.nextFloat() * 9.0F;
            this.f_aX
               .add(
                  new ClickGuiScreen.I_j(
                     var1, var2, (float)Math.cos(var8) * var10, (float)Math.sin(var8) * var10 * 0.75F, 0.8F + var5.nextFloat() * 0.7F, var7 % 3 == 0, var3
                  )
               );
         }

         if (this.f_aX.size() > 120) {
            this.f_aX.subList(0, this.f_aX.size() - 120).clear();
         }
      }
   }

   private void d(GuiGraphicsExtractor var1, long var2, float var4) {
      Iterator var5 = this.f_aX.iterator();

      while (var5.hasNext()) {
         ClickGuiScreen.I_j var6 = (ClickGuiScreen.I_j)var5.next();
         float var7 = (float)(var2 - var6.g()) / com.duelsenjoyer.client.theme.ThemeManager.a(560.0F);
         if (var7 >= 1.0F) {
            var5.remove();
         } else {
            float var8 = e(var7);
            float var9 = var6.a() + var6.c() * var8;
            float var10 = var6.b() + var6.d() * var8 + 5.0F * var7 * var7;
            float var11 = (1.0F - var7) * (1.0F - var7);
            int var12 = var6.f() ? j(f_m) : j(f_b);
            this.a(var1, var9, var10, 4.5F * var6.e(), c(d(var12, 0.45F * var11), var4));
            this.b(var1, var9, var10, var6.e() * (1.0F - 0.5F * var7), c(d(var12, var11), var4));
         }
      }
   }

   static void a(String var0) {
      a(var0, 1.0F, 1.0F);
   }

   static void a(String var0, float var1, float var2) {
      a(com.duelsenjoyer.client.theme.ThemeManager.c(), var0, var1, var2);
   }

   private static String f(String var0) {
      switch (var0) {
         case "on":
         case "off":
            return "toggle";
         case "open":
         case "close":
            return "panel";
         default:
            return var0;
      }
   }

   private static long g(String var0) {
      switch (var0) {
         case "hover":
            return 45L;
         case "tick":
            return 40L;
         case "click":
            return 40L;
         case "toggle":
            return 50L;
         case "tab":
            return 60L;
         case "panel":
            return 150L;
         default:
            return 40L;
      }
   }

   static void a(com.duelsenjoyer.client.theme.ThemeManager.I_f var0, String var1, float var2, float var3) {
      f_be++;
      if (var0 != null && var1 != null && !var0.f_id.isEmpty() && com.duelsenjoyer.client.theme.ThemeManager.f_w > 0) {
         boolean var4 = "hover".equals(var1);
         if (!var4 || com.duelsenjoyer.client.theme.ThemeManager.f_v) {
            try {
               Minecraft var5 = Minecraft.getInstance();
               if (var5 == null || var5.getSoundManager() == null) {
                  return;
               }

               long var6 = Util.getMillis();
               if (var4) {
                  double var8 = var5.mouseHandler != null ? var5.mouseHandler.xpos() : 0.0;
                  double var10 = var5.mouseHandler != null ? var5.mouseHandler.ypos() : 0.0;
                  if (!Double.isNaN(f_cS) && Math.abs(var8 - f_cS) + Math.abs(var10 - f_cT) < 1.5) {
                     return;
                  }

                  if (var6 - f_cR < 80L) {
                     return;
                  }
               }

               String var18 = f(var1);
               Long var9 = f_cQ.get(var18);
               long var19 = var9 == null ? 9223372036854775807L : var6 - var9;
               if (var19 < g(var18)) {
                  return;
               }

               float var12 = var3 * com.duelsenjoyer.client.theme.ThemeManager.f_w / 100.0F;
               if (var19 < 160L && (var4 || "tick".equals(var1))) {
                  var12 *= 0.8F;
               }

               var12 = Math.max(0.0F, Math.min(1.0F, var12));
               if (var12 < 0.002F) {
                  return;
               }

               float var13 = "tick".equals(var1) ? 0.03F : (var4 ? 0.06F : 0.045F);
               float var14 = 1.0F + (ThreadLocalRandom.current().nextFloat() - 0.5F) * var13;
               float var15 = Math.max(0.5F, Math.min(2.0F, var2 * var14));
               SoundEvent var16 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("duelsenjoyer", "ui." + var0.f_id + "_" + var1));
               var5.getSoundManager().play(SimpleSoundInstance.forUI(var16, var15, var12));
               f_cQ.put(var18, var6);
               if (var4) {
                  f_cS = var5.mouseHandler != null ? var5.mouseHandler.xpos() : 0.0;
                  f_cT = var5.mouseHandler != null ? var5.mouseHandler.ypos() : 0.0;
               } else {
                  f_cR = var6;
               }
            } catch (Throwable var17) {
            }
         }
      }
   }

   static void a() {
      if (com.duelsenjoyer.client.theme.ThemeManager.f_v) {
         a("hover", 1.0F, 0.8F);
      }
   }

   private void i(float var1) {
      long var2 = Util.getMillis();
      if (var2 - this.f_bd >= 32L) {
         this.f_bd = var2;
         a("tick", 0.8F + 0.55F * c(var1), 0.85F);
      }
   }

   private void a(com.duelsenjoyer.client.module.Module var1, float var2, float var3) {
      var1.toggle();
      this.f_aU.put(var1, Util.getMillis());
      if (var1.isActive()) {
         a("on");
         this.c(var2, var3);
      } else {
         a("off");
      }
   }

   private static void b(boolean var0) {
      a(var0 ? "on" : "off");
   }

   private void a(GuiGraphicsExtractor var1, String var2, String var3, String var4, int var5, float var6) {
      int var7 = this.r();
      int var8 = this.f_by + 15;
      long var9 = Util.getMillis();
      float var11 = !this.f_bc && this.f_bF != 0L ? 0.0F : a(this.f_bF, var9);
      this.a(var1, var7 + 14, var8 + 14, 28.0F, c(d(f_b, 0.28F), var6));
      this.a(var1, var7, var8, var7 + 28, var8 + 28, g(9.0F), c(d(f_b, 0.28F), var6), c(d(f_m, 0.1F), var6));
      this.d(var1, var7, var8, var7 + 28, var8 + 28, g(9.0F), c(d(j(f_b), 0.42F), var6));
      this.b(var1, var2, var7 + 14, var8 + 14, 14.0F, 1.0F + 0.22F * var11, c(j(f_b), var6));
      this.e(var1, var3, var7 + 38, var8 + 2, c(f_i, var6));
      this.a(var1, this.b(var4, var5 - var7 - 40), var7 + 38, var8 + 18, c(f_k, var6));
      this.a(var1, this.r(), this.s(), this.f_by + 51, 0.09F, var6);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, float var5, float var6) {
      this.c(var1, var2, var4, var3, var4 + 1.0F / this.f_J, 0.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.3F), var5), var6), 0);
   }

   private boolean c(Object var1) {
      return var1 != null && var1.equals(this.f_cU);
   }

   private void d(Object var1) {
      if (!var1.equals(this.f_cU) && !var1.equals(this.f_cV)) {
         a("tick", 1.3F, 0.5F);
      }

      if (!var1.equals(this.f_cU)) {
         this.f_bb = Util.getMillis();
      }

      this.f_cU = var1;
   }

   private void e(Object var1) {
      if (!var1.equals(this.f_cU)) {
         this.f_cU = var1;
         this.f_bb = Util.getMillis();
      }
   }

   private String f(Object var1) {
      if ("search".equals(var1)) {
         return this.f_u;
      } else if ("hubq".equals(var1)) {
         return com.duelsenjoyer.client.util.hub.HubE.f_a.f_l;
      } else if ("gameq".equals(var1)) {
         return com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f_i;
      } else if ("cfgname".equals(var1)) {
         return this.f_bl;
      } else if ("friend".equals(var1)) {
         return this.f_bm;
      } else if ("list".equals(var1)) {
         return this.f_z;
      } else {
         return "lic".equals(var1) ? this.f_cH : "";
      }
   }

   private float a(GuiGraphicsExtractor var1, Object var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9, float var10) {
      float var11 = this.a(new ClickGuiScreen.I_g("fieldh", var2), var8, 18.0F, 8.0F);
      float var12 = this.a(new ClickGuiScreen.I_g("fieldf", var2), var9, 14.0F, 7.0F);
      float var13 = this.a(new ClickGuiScreen.I_g("fieldr", var2)).a(var9 ? 1.0F : 0.0F, 300.0F, 20.0F, this.f_aE * i());
      float var14 = (var3 + var5) / 2.0F;
      float var15 = (var4 + var6) / 2.0F;
      if (var12 > 0.01F) {
         this.a(var1, var14, var15, (var5 - var3) * 0.5F, c(d(f_b, 0.13F * var12), var10));
      }

      this.a(var1, var3, var4, var5, var6, var7, c(d(-16777216, 0.32F + 0.04F * var11), var10), c(d(-16777216, 0.22F + 0.04F * var11), var10));
      float var16 = 0.035F * var11 + 0.05F * var12;
      if (var16 > 0.002F) {
         this.a(
            var1,
            var3,
            var4,
            var5,
            var6,
            var7,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.35F * var12), var16), var10),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.5F * var12), var16 * 0.4F), var10)
         );
      }

      this.d(var1, var3, var4, var5, var6, var7, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, j(f_b), var12), 0.09F + 0.12F * var11 + 0.55F * var12), var10));
      if (var13 > 0.01F) {
         float var17 = 0.5F + 2.0F * var13;
         this.d(var1, var3 - var17, var4 - var17, var5 + var17, var6 + var17, var7 + var17, c(d(f_b, 0.28F * c(var13)), var10));
      }

      if (var12 > 0.01F) {
         float var20 = Math.max(0.0F, (var5 - var3) / 2.0F - var7 * 0.8F) * e(var12);
         float var18 = Math.max(1, Math.round(this.f_J / 2.0F)) / this.f_J;
         int var19 = c(d(j(f_b), 0.85F * var12), var10);
         this.c(var1, var14 - var20, var6 - var18 * 2.0F, var14, var6 - var18, 0.0F, 0, var19);
         this.c(var1, var14, var6 - var18 * 2.0F, var14 + var20, var6 - var18, 0.0F, var19, 0);
      }

      return var12;
   }

   private void a(GuiGraphicsExtractor var1, Object var2, String var3, String var4, int var5, int var6, float var7, int var8, int var9, float var10) {
      boolean var11 = var3.isEmpty();
      if (!var11) {
         this.a(var1, var3, var5, var6, var8);
      } else if (var4 != null) {
         this.a(var1, var4, var5 + 4.0F * var7, var6, c(var9, 1.0F - 0.55F * var7));
      }

      float var12 = this.a(new ClickGuiScreen.I_g("caret", var2), var11 ? 0.0F : this.b(var3) + 1.0F, 38.0F);
      if (var7 > 0.01F) {
         long var13 = Util.getMillis() - this.f_bb;
         float var15 = var13 < 500L ? 1.0F : 0.5F + 0.5F * (float)Math.cos((var13 - 500L) / 530.0 * 3.141592653589793);
         var15 = var15 * var15 * (3.0F - 2.0F * var15) * var7;
         float var16 = var5 + var12;
         float var17 = Math.max(1, Math.round(this.f_J / 2.0F)) / this.f_J;
         this.a(var1, var16, var6 + 4.0F, 5.0F, c(d(f_b, 0.22F * var15), var10));
         this.g(var1, var16, var6 - 1.5F, var16 + var17, var6 + 9.5F, 0.0F, c(d(j(f_b), var15), var10));
      }
   }

   private int e(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      int var5 = this.t();
      boolean var6 = !this.f_u.isEmpty();
      boolean var7 = this.c((Object)"search");
      int var8 = Math.min(140, Math.max(86, (var5 - this.r()) / 3));
      int var9 = Math.round(var8 + 26.0F * this.a((Object)"searchw", (float)(!var6 && !var7 ? 0.0F : 1.0F), (float)14.0F));
      int var10 = var5 - var9;
      int var11 = this.f_by + 19;
      int var12 = var11 + 20;
      boolean var13 = a(var2, var3, var10, var11, var5, var12);
      float var14 = this.a((Object)"search", var13 || var6 || var7);
      float var15 = this.a(var1, "search", var10, var11, var5, var12, g(10.0F), var13, var7, var4);
      float var16 = Math.max(var15, this.a((Object)"searchact", var6));
      this.a(
         var1,
         "search",
         var10 + 7,
         var11 + 5.5F,
         9.0F,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var14), j(f_b), var16), var4)
      );
      this.a(
         var1,
         "search",
         var6 ? this.g(this.f_u, var9 - 38) : "",
         this.g(com.duelsenjoyer.client.Lang.a("lunexsolutions.lol"), var9 - 26),
         var10 + 21,
         var11 + 6,
         var15,
         c(f_i, var4),
         c(f_k, var4),
         var4
      );
      this.c(var10, var11, var5, var12, var1x -> this.d((Object)"search"));
      if (var6) {
         boolean var17 = a(var2, var3, var5 - 17, var11, var5, var12);
         float var18 = this.a((Object)"searchclear", var17);
         this.a(var1, "close", var5 - 14, var11 + 6, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -25948, var18), var4));
         this.a(var5 - 17, var11, var5, var12, var5 - 17, var11 + 3, var5 - 3, var12 - 3, 7.0F, var1x -> {
            this.f_u = "";
            this.aa();
            this.d((Object)"search");
            a("off", 1.1F, 0.8F);
         });
      }

      return var10;
   }

   private void f(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      boolean var7 = !this.f_u.isEmpty();
      List var8 = this.n();
      int var9 = this.b(var1, this.e(var1, var2, var3, var6) - 6, this.f_by + 19, var2, var3, var6);
      this.a(
         var1,
         var7 ? "search" : d(this.f_t),
         var7 ? com.duelsenjoyer.client.Lang.a("lunexsolutions.lol") : this.a(this.f_t),
         var7 ? this.a("%d results", var8.size()) : com.duelsenjoyer.client.Lang.a(e(this.f_t)),
         var9 - 10,
         var6
      );
      this.a(this.r(), this.u(), this.s(), this.f_bA - 12);
      List var10 = this.f_aj;
      var10.clear();
      if (!var7 && this.f_t == com.duelsenjoyer.client.module.Category.GUI_AND_THEME) {
         this.a(var10);
         if (!var8.isEmpty()) {
            var10.add("h:Modules");
         }

         this.a(var10, var8, 0, var8.size());
      } else if (!var8.isEmpty()) {
         if (var7) {
            this.f_db[0] = var8.size();
            var10.add("h:Results");
            this.a(var10, var8, 0, var8.size());
         } else if (this.f_as <= 0 && this.f_ar <= 0) {
            this.f_db[3] = var8.size();
            var10.add("h:All modules");
            this.a(var10, var8, 0, var8.size());
         } else {
            int var11 = this.f_as;
            int var12 = var11 + this.f_ar;
            if (var11 > 0) {
               this.f_db[4] = var11;
               var10.add("h:Favorites");
               this.a(var10, var8, 0, var11);
            }

            if (var12 > var11) {
               this.f_db[1] = var12 - var11;
               var10.add("h:Enabled");
               this.a(var10, var8, var11, var12);
            }

            if (var12 < var8.size()) {
               this.f_db[2] = var8.size() - var12;
               var10.add("h:More modules");
               this.a(var10, var8, var12, var8.size());
            }
         }
      }

      if (var10.isEmpty()) {
         this.a(var1, "search", com.duelsenjoyer.client.Lang.a("No modules found."), var4, var6);
      } else {
         this.a(var1, var10, var2, var3, var4, var6);
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, String var3, long var4, float var6) {
      float var7 = this.b(0, var4);
      float var8 = (float)Math.sin(var4 / 700.0) * 2.0F;
      int var9 = (this.f_bt + this.f_bv) / 2;
      float var10 = this.f_bu + 22 + var8 + (1.0F - var7) * 8.0F;
      this.a(var1, var9, var10 + 10.0F, 26.0F, c(d(f_b, 0.12F), var6 * var7));
      this.a(var1, var2, var9 - 10, var10, 20.0F, c(d(f_k, 0.7F), var6 * var7));
      this.d(var1, var3, var9, this.f_bu + 52, c(f_k, var6 * var7));
   }

   private void a(List<Object> var1) {
      com.duelsenjoyer.client.module.theme.Theme var2 = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class);
      var1.add("h:Themes");
      var1.add("presets");
      if (var2 != null) {
         var1.add("h:Accent");
         a(var1, var2, "primary-accent");
         a(var1, var2, "secondary-accent");
         a(var1, var2, "accent-animation");
         a(var1, var2, "rainbow-speed");
         a(var1, var2, "pulse-speed");
         var1.add("h:Background animation");
         var1.add("patterns");
         a(var1, var2, "background-blur");
         a(var1, var2, "background-dim");
         var1.add("h:Sounds");
         var1.add("sounds");
         a(var1, var2, "hover-sounds");
         a(var1, var2, "ui-volume");
         var1.add("h:Motion");
         var1.add("motions");
         a(var1, var2, "page-transition");
         a(var1, var2, "click-effect");
         a(var1, var2, "animation-speed");
         var1.add("h:Interface");
         a(var1, var2, "glow-strength");
         a(var1, var2, "rounded-corners");
      }
   }

   private static void a(List<Object> var0, com.duelsenjoyer.client.module.Module var1, String var2) {
      com.duelsenjoyer.client.setting.Setting var3 = var1.settings.get(var2);
      if (var3 != null && var3.isVisible()) {
         var0.add(var3);
      }
   }

   private int D() {
      return this.f_bv - this.f_bt >= 330 ? 3 : 2;
   }

   private void E() {
      this.f_da = Util.getMillis();
      this.f_cW = this.f_bt;
      this.f_cX = this.f_bu;
      this.f_cY = this.f_bv;
      this.f_cZ = this.f_bw;
      this.f_v = this.f_v + (this.f_w - this.f_v) * this.b(16.0F);
      if (Math.abs(this.f_w - this.f_v) < 0.05F) {
         this.f_v = this.f_w;
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, float var3) {
      float var4 = this.w(var2);
      if (!(var4 <= 0.0F)) {
         int var5 = this.f_bt - 4;
         int var6 = this.f_bv + 4;
         float var7 = c(this.f_v / 14.0F);
         float var8 = c((var4 - this.f_v) / 14.0F);
         if (var7 > 0.01F) {
            this.a(var1, var5, this.f_bu, var6, this.f_bu + 12, 0.0F, c(this.h((float)this.f_bu), var3 * var7), 0);
         }

         if (var8 > 0.01F) {
            this.a(var1, var5, this.f_bw - 12, var6, this.f_bw, 0.0F, 0, c(this.h((float)this.f_bw), var3 * var8));
         }

         if (var7 > 0.01F || var8 > 0.01F) {
            GuiGraphicsExtractor var9 = e(var1);

            for (int var10 = 0; var10 < 6; var10++) {
               float var11 = (var10 + 0.5F) / 6.0F;
               if (var7 > 0.01F) {
                  SceneryRenderer.a(var9, var5 - 1, this.f_bu + var10 * 2, var6 + 1, this.f_bu + var10 * 2 + 2, var7 * (1.0F - var11));
               }

               if (var8 > 0.01F) {
                  SceneryRenderer.a(var9, var5 - 1, this.f_bw - 12 + var10 * 2, var6 + 1, this.f_bw - 10 + var10 * 2, var8 * var11);
               }
            }
         }
      }
   }

   private boolean g(Object var1) {
      return this.f_y == null
         && (
            this.f_A != null && (var1 instanceof com.duelsenjoyer.client.setting.Setting || "bind".equals(var1) || "release".equals(var1) || "tsound".equals(var1))
               || this.f_A == null
                  && var1 instanceof com.duelsenjoyer.client.setting.Setting
                  && (
                     this.f_bk == ClickGuiScreen.I_r.Friends && this.f_dt
                        || this.f_bk == ClickGuiScreen.I_r.Configs && this.f_do == ClickGuiScreen.I_e.PUBLISH
                        || this.f_bk == ClickGuiScreen.I_r.Games && this.f_dr == ClickGuiScreen.I_b.PUBLISH
                  )
         );
   }

   private void a(GuiGraphicsExtractor var1, List<Object> var2, int var3, int var4, long var5, float var7) {
      int var8 = 0;

      for (int var9 = 0; var9 < var2.size(); var9++) {
         var8 += this.h(var2.get(var9));
      }

      this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var8)));
      this.E();
      e(var1).enableScissor(this.f_bt - 4, this.f_bu, this.f_bv + 4, this.f_bw);
      int var19 = (int)Math.floor(this.f_v);
      var1.pose().pushMatrix();
      var1.pose().translate(0.0F, -this.d(this.f_v - var19));
      int var10 = this.f_bu - var19;
      int var11 = -2147483648;
      float var12 = var7 * this.b(0, var5);

      for (int var13 = 0; var13 < var2.size(); var13++) {
         Object var14 = var2.get(var13);
         int var15 = this.h(var14);
         if (this.g(var14)) {
            if (var11 == -2147483648) {
               var11 = var10;
            }

            if (var13 + 1 >= var2.size() || !this.g(var2.get(var13 + 1))) {
               if (var10 + var15 >= this.f_bu && var11 <= this.f_bw) {
                  float var16 = g(12.0F);
                  this.a(var1, this.f_bt, var11, this.f_bv, var10 + var15, var16, c(d(-1, 0.05F), var12), c(d(-1, 0.022F), var12));
                  this.d(var1, this.f_bt, var11, this.f_bv, var10 + var15, var16, c(d(-1, 0.08F), var12));
               }

               var11 = -2147483648;
            }
         }

         var10 += var15;
      }

      var10 = this.f_bu - var19;
      int var21 = 0;

      for (int var22 = 0; var22 < var2.size(); var22++) {
         Object var23 = var2.get(var22);
         int var24 = this.h(var23);
         if (var10 + var24 >= this.f_bu && var10 <= this.f_bw) {
            boolean var17 = this.g(var23) && var22 + 1 < var2.size() && this.g(var2.get(var22 + 1));
            float var18 = this.a(var1, var21++, var5);
            this.a(var1, var23, this.f_bt, var10, this.f_bv, var3, var4, var5, var7 * var18, var17);
            var1.pose().popMatrix();
         }

         var10 += var24;
      }

      var1.pose().popMatrix();
      e(var1).disableScissor();
      this.a(var1, var8, var7);
      this.b(var1, var8, var7);
   }

   private int h(Object var1) {
      if (var1 instanceof com.duelsenjoyer.client.module.Module) {
         return 48;
      } else if (var1 instanceof ClickGuiScreen.I_h) {
         return 110;
      } else if ("presets".equals(var1)) {
         int var6 = this.D();
         return (com.duelsenjoyer.client.theme.ThemePreset.ALL.length + var6 - 1) / var6 * 112 + 4;
      } else if ("patterns".equals(var1)) {
         int var5 = this.D();
         return (com.duelsenjoyer.client.theme.ThemeManager.f_H.length + var5 - 1) / var5 * 68 + 2;
      } else if ("motions".equals(var1)) {
         int var4 = this.D();
         return (com.duelsenjoyer.client.theme.ThemeManager.f_I.length + var4 - 1) / var4 * 58 + 4;
      } else if ("sounds".equals(var1)) {
         int var3 = this.D();
         return (com.duelsenjoyer.client.theme.ThemeManager.I_f.values().length + var3 - 1) / var3 * 50 + 4;
      } else if ("about".equals(var1)) {
         return this.F();
      } else if ("hub:image".equals(var1) || "game:image".equals(var1)) {
         return 90;
      } else if ("friend:preview".equals(var1)) {
         return 74;
      } else if (var1 instanceof String var2 && var2.startsWith("h:")) {
         return 26;
      } else if (m(var1)) {
         return this.h((com.duelsenjoyer.client.setting.Setting<?>)var1);
      } else if (k(var1)) {
         return this.d((com.duelsenjoyer.client.setting.Setting<?>)var1);
      } else if (l(var1)) {
         return this.f((com.duelsenjoyer.client.setting.Setting<?>)var1);
      } else if (n(var1)) {
         return 28;
      } else if (j(var1)) {
         return this.c((com.duelsenjoyer.client.setting.Setting<?>)var1);
      } else {
         return this.g(var1) ? 28 : b(var1);
      }
   }

   private void a(GuiGraphicsExtractor var1, Object var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10, boolean var11) {
      if (var2 instanceof com.duelsenjoyer.client.module.Module var12) {
         this.a(var1, var12, var3, var4, var5, var6, var7, var8, var10);
      } else if (var2 instanceof ClickGuiScreen.I_h var13) {
         this.a(var1, var13, var3, var4, var5, var6, var7, var8, var10);
      } else if ("presets".equals(var2)) {
         this.a(var1, var3, var4, var5, var6, var7, var8, var10);
      } else if ("patterns".equals(var2)) {
         this.b(var1, var3, var4, var5, var6, var7, var8, var10);
      } else if ("motions".equals(var2)) {
         this.c(var1, var3, var4, var5, var6, var7, var8, var10);
      } else if ("sounds".equals(var2)) {
         this.d(var1, var3, var4, var5, var6, var7, var8, var10);
      } else if ("about".equals(var2)) {
         this.a(var1, var3, var4, var5, var8, var10);
      } else if ("hub:image".equals(var2)) {
         this.f(var1, var3, var4, var5, var6, var7, var8, var10);
      } else if ("game:image".equals(var2)) {
         this.e(var1, var3, var4, var5, var6, var7, var8, var10);
      } else if ("friend:preview".equals(var2)) {
         this.b(var1, var3, var4, var5, var8, var10);
      } else if (var2 instanceof String var14 && var14.startsWith("h:")) {
         this.a(var1, var14, this.h(var14), this.i(var14), var3, var4, var5, var8, var10);
      } else if (var2 instanceof com.duelsenjoyer.client.setting.SettingGroup var15) {
         this.a(var1, var15, com.duelsenjoyer.client.Lang.a(var15.name), -1, var3, var4, var5, var8, var10);
      } else if (k(var2)) {
         this.b(var1, (com.duelsenjoyer.client.setting.Setting<?>)var2, var3 + 6, var4 + 4, var5 - 6, var6, var7, var8, var10);
         if (var11) {
            int var16 = this.d((com.duelsenjoyer.client.setting.Setting<?>)var2);
            float var17 = var4 + var16 - 0.5F / this.f_J;
            this.c(var1, var3 + 14, var17, (var3 + var5) / 2, var17 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.015F), var10), c(d(-1, 0.06F), var10));
            this.c(var1, (var3 + var5) / 2, var17, var5 - 14, var17 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.06F), var10), c(d(-1, 0.015F), var10));
         }
      } else if (l(var2)) {
         this.c(var1, (com.duelsenjoyer.client.setting.Setting<?>)var2, var3 + 6, var4 + 4, var5 - 6, var6, var7, var8, var10);
         if (var11) {
            int var18 = this.f((com.duelsenjoyer.client.setting.Setting<?>)var2);
            float var23 = var4 + var18 - 0.5F / this.f_J;
            this.c(var1, var3 + 14, var23, (var3 + var5) / 2, var23 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.015F), var10), c(d(-1, 0.06F), var10));
            this.c(var1, (var3 + var5) / 2, var23, var5 - 14, var23 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.06F), var10), c(d(-1, 0.015F), var10));
         }
      } else if (m(var2)) {
         this.d(var1, (com.duelsenjoyer.client.setting.Setting<?>)var2, var3 + 6, var4 + 4, var5 - 6, var6, var7, var8, var10);
         if (var11) {
            int var19 = this.h((com.duelsenjoyer.client.setting.Setting<?>)var2);
            float var24 = var4 + var19 - 0.5F / this.f_J;
            this.c(var1, var3 + 14, var24, (var3 + var5) / 2, var24 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.015F), var10), c(d(-1, 0.06F), var10));
            this.c(var1, (var3 + var5) / 2, var24, var5 - 14, var24 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.06F), var10), c(d(-1, 0.015F), var10));
         }
      } else if (n(var2)) {
         this.a(var1, (com.duelsenjoyer.client.setting.BoolSetting)var2, var3 + 6, var4 + 4, var5 - 6, var6, var7, var8, var10);
         if (var11) {
            float var20 = var4 + 28 - 0.5F / this.f_J;
            this.c(var1, var3 + 14, var20, (var3 + var5) / 2, var20 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.015F), var10), c(d(-1, 0.06F), var10));
            this.c(var1, (var3 + var5) / 2, var20, var5 - 14, var20 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.06F), var10), c(d(-1, 0.015F), var10));
         }
      } else if (j(var2)) {
         this.a(var1, (com.duelsenjoyer.client.setting.Setting<?>)var2, var3 + 6, var4 + 4, var5 - 6, var6, var7, var8, var10);
         if (var11) {
            int var21 = this.c((com.duelsenjoyer.client.setting.Setting<?>)var2);
            float var25 = var4 + var21 - 0.5F / this.f_J;
            this.c(var1, var3 + 14, var25, (var3 + var5) / 2, var25 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.015F), var10), c(d(-1, 0.06F), var10));
            this.c(var1, (var3 + var5) / 2, var25, var5 - 14, var25 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.06F), var10), c(d(-1, 0.015F), var10));
         }
      } else if (this.g(var2)) {
         this.a(var1, var2, var3 + 6, var4 + 4, var5 - 6, var6, var7, var8, var10);
         if (var11) {
            float var22 = var4 + 28 - 0.5F / this.f_J;
            this.c(var1, var3 + 14, var22, (var3 + var5) / 2, var22 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.015F), var10), c(d(-1, 0.06F), var10));
            this.c(var1, (var3 + var5) / 2, var22, var5 - 14, var22 + 1.0F / this.f_J, 0.0F, c(d(-1, 0.06F), var10), c(d(-1, 0.015F), var10));
         }
      } else {
         this.a(var1, var2, var3, var4, var5, var6, var7, var8, var10);
      }
   }

   private String h(String var1) {
      if (this.f_dd != com.duelsenjoyer.client.Lang.a()) {
         this.f_dd = com.duelsenjoyer.client.Lang.a();
         this.f_dc.clear();
      }

      String var2 = this.f_dc.get(var1);
      if (var2 == null) {
         var2 = com.duelsenjoyer.client.Lang.a(var1.substring(2));
         this.f_dc.put(var1, var2);
      }

      return var2;
   }

   private int i(String var1) {
      return switch (var1) {
         case "h:Results" -> this.f_db[0];
         case "h:Enabled" -> this.f_db[1];
         case "h:More modules" -> this.f_db[2];
         case "h:All modules" -> this.f_db[3];
         case "h:Favorites" -> this.f_db[4];
         default -> -1;
      };
   }

   private void a(GuiGraphicsExtractor var1, Object var2, String var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      this.a(var1, var5 + 4, var6 + 14, 6.0F, c(d(f_b, 0.5F), var10));
      this.b(var1, var5 + 4, var6 + 14, 1.8F, c(j(f_b), var10));
      this.c(var1, var3, var5 + 11, var6 + 10, c(f_i, var10));
      int var11 = var5 + 11 + this.j(var3) + 8;
      if (var4 >= 0) {
         float var12 = this.r(var4);
         float var13 = this.m_a_obj(var2, var4, var8);
         this.a(var1, var11 + var12 / 2.0F, var6 + 10 + 4.408125F, var4, var13, 0.18F, var10);
         var11 += Math.round(var12) + 8;
      }

      this.a(var1, var11, var7, var6 + 14, 0.1F, var10);
   }

   private static String a(com.duelsenjoyer.client.module.Module var0) {
      String var1 = f_de.get(var0.name);
      if (var1 == null) {
         var1 = a(var0.name.toLowerCase(Locale.ROOT), var0.category);
         f_de.put(var0.name, var1);
      }

      return var1;
   }

   private static String a(String var0, com.duelsenjoyer.client.module.Category var1) {
      String var2 = switch (var0) {
         case "kill-aura" -> "target";
         case "silent-aim" -> "crosshair";
         case "trigger-bot" -> "mouse-click";
         case "knockback-triggerbot" -> "knock-push";
         case "legit-stunslam" -> "shield-crack";
         case "windcharge-triggerbot" -> "wind-orb";
         case "hitboxes" -> "scan";
         case "wall-hits" -> "brick-wall";
         case "web-hit" -> "web-slash";
         case "no-hit-delay" -> "timer";
         case "crystal-optimizer" -> "diamond";
         case "auto-totem" -> "totem";
         case "auto-inventory-totem" -> "totem-cursor";
         case "hover-totem" -> "totem-slot";
         case "auto-double-hand" -> "copy";
         case "gui-double-hand" -> "app-window";
         case "instant-shield" -> "shield";
         case "shield-breaker" -> "shield-off";
         case "offhand-use" -> "shield-sword";
         case "anti-mace" -> "shield-alert";
         case "auto-mace" -> "mace";
         case "auto-lever" -> "lever";
         case "web-replace" -> "web-drop";
         case "key-pearl" -> "orb";
         case "pearl-catch" -> "orb-catch";
         case "diagonal-pearl-catch" -> "orb-arrow";
         case "spear-swap" -> "spear";
         case "kill-effects" -> "skull";
         case "pets" -> "paw";
         case "cape-designer" -> "cape";
         case "cosmetics" -> "crown";
         case "skin-protect" -> "skin-mask";
         case "auto-shoot" -> "bow";
         case "auto-trap" -> "cage";
         case "auto-cart" -> "tnt-cart";
         case "xbow-cart" -> "xbow-cart";
         case "spawner-esp" -> "spawner-grid";
         case "spear-double-tap" -> "spear-tap";
         case "spear-anti-mace" -> "spear-up";
         case "extended-reach" -> "reach-arrow";
         case "badges" -> "badge-star";
         case "discord" -> "headset";
         case "auto-slowfall" -> "feather";
         case "wind-charge-aura" -> "tornado";
         case "trident-windcharge" -> "trident";
         case "anchor-macro" -> "anchor-block";
         case "auto-crystal" -> "end-crystal";
         case "auto-clicker" -> "mouse";
         case "bed-restock" -> "bed-refresh";
         case "water-drainer" -> "drop-drain";
         case "auto-eat" -> "apple";
         case "auto-armor" -> "shirt";
         case "auto-replenish" -> "layers";
         case "auto-tool" -> "wrench";
         case "chest-stealer" -> "chest";
         case "inventory-cleaner" -> "trash";
         case "fast-break" -> "pickaxe";
         case "auto-mine" -> "pickaxe-spark";
         case "fast-use" -> "gauge";
         case "ghost-hand" -> "ghost";
         case "no-entity-interact" -> "user-x";
         case "no-rotate" -> "lock";
         case "portal-gui" -> "portal";
         case "anti-void" -> "rise";
         case "sprint" -> "speed";
         case "sneak" -> "chevrons-down";
         case "no-push" -> "anchor";
         case "auto-walk" -> "footprints";
         case "inventory-move" -> "move";
         case "velocity" -> "bolt";
         case "jump-delay" -> "jump";
         case "auto-jump" -> "spring";
         case "safe-walk" -> "stairs";
         case "rubber-band" -> "rubber-band";
         case "hud" -> "layout";
         case "fullbright" -> "sun";
         case "mitte-duels" -> "beacon";
         case "optimization" -> "cpu";
         case "sky-painter" -> "moon";
         case "spotify" -> "lyrics";
         case "ambience" -> "snow";
         case "effect-esp" -> "flask";
         case "freecam" -> "video";
         case "freelook" -> "eye";
         case "better-f5" -> "cam-through";
         case "no-overlay" -> "head-clear";
         case "clear-water" -> "water-clear";
         case "smooth-zoom" -> "zoom";
         case "static-fov" -> "fov";
         case "player-tags" -> "tag";
         case "player-esp" -> "users";
         case "threads" -> "tracers";
         case "compass-arrows" -> "compass";
         case "ore-radar" -> "radar";
         case "sound-esp" -> "volume";
         case "storage-esp" -> "archive";
         case "block-esp" -> "cube";
         case "loot-esp" -> "sparkles";
         case "xray" -> "xray";
         case "safe-spots" -> "shield-check";
         case "flight-path-predict" -> "trajectory";
         case "ghost-trail" -> "trail";
         case "logout-spots" -> "pin";
         case "damage-pops" -> "burst";
         case "crosshair" -> "pixel-cross";
         case "hand-animations" -> "hand-swing";
         case "shader-hands" -> "hand-glow";
         case "inventory-hud" -> "slots";
         case "inventory-summary" -> "sigma-list";
         case "mob-esp" -> "creeper";
         case "streamer-mode" -> "eye-off";
         case "nick-hider" -> "tag-hidden";
         case "stream-proof" -> "cast-off";
         case "theme" -> "palette";
         case "rejoin" -> "refresh";
         case "quick-respawn" -> "heart";
         case "no-loading-screen" -> "skip-load";
         case "player-alert" -> "user";
         case "pop-counter" -> "hash";
         case "panic-log" -> "power";
         case "anti-afk" -> "clock";
         case "chat-plus" -> "chat";
         case "auto-message" -> "send";
         case "chat-macros" -> "keyboard";
         case "hit-sounds" -> "music";
         case "lag-alert" -> "activity";
         case "session-stats" -> "chart";
         case "chat-notifications" -> "bell";
         case "twitch-notifications" -> "live";
         case "proxy" -> "proxy-shield";
         case "ip" -> "ip-globe";
         case "macro" -> "macro-loop";
         case "armor-stand-cheat" -> "armor-stand";
         case "order-filler" -> "clipboard";
         case "order-dropper" -> "download";
         case "sell-macro" -> "coins";
         case "rtpqueue-searcher" -> "search";
         case "duels-gui" -> "sliders";
         case "tabout" -> "window-exit";
         case "fast-craft" -> "craft-bolt";
         case "anti-armorstand" -> "armor-stand-off";
         case "auto-mineout" -> "pit";
         case "ancient-debris-farmer" -> "debris";
         case "hole-esp" -> "shaft";
         case "player-bypass" -> "drop-beacon";
         case "auto-rtp" -> "rtp-jump";
         case "pack-creator" -> "grid";
         case "item-lock" -> "key";
         case "inventory-preset" -> "list";
         case "accounts" -> "id-card";
         default -> null;
      };
      if (var2 != null) {
         return var2;
      }

      String[] var14 = var0.split("-");

      for (String[] var7 : f_df) {
         String var8 = var7[0];
         if (var8.charAt(0) == '=') {
            String var9 = var8.substring(1);

            for (String var13 : var14) {
               if (var13.equals(var9) || var13.endsWith(var9) || var13.startsWith(var9) && var13.length() <= var9.length() + 1) {
                  return var7[1];
               }
            }
         } else if (var0.contains(var8)) {
            return var7[1];
         }
      }

      return d(var1);
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.Module var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      int var11 = var4;
      int var12 = var4 + 42;
      int var13 = var11 + 21;
      boolean var14 = var7 >= this.f_bu && var7 < this.f_bw;
      boolean var15 = var14 && a(var6, var7, var3, var11, var5, var12);
      boolean var16 = var2.isActive();
      float var17 = this.a(new ClickGuiScreen.I_g("mh", var2), var15, 18.0F, 8.0F);
      float var18 = this.a(new ClickGuiScreen.I_g("msel", var2)).a(var16 ? 1.0F : 0.0F, 260.0F, 18.0F, this.f_aE * i());
      float var19 = c(var18);
      float var20 = g(13.0F);
      float var21 = this.d(1.5F * var17);
      this.a(var1, var3, var11 - var21, var5, var12 - var21, var20, var17, var10);
      Matrix3x2fStack var22 = var1.pose();
      var22.pushMatrix();
      var22.translate(0.0F, -var21);
      int var23 = var3 + 7;
      int var24 = var13 - 14;
      int var25 = var23 + 28;
      int var26 = var24 + 28;
      float var27 = (var23 + var25) / 2.0F;
      float var28 = (var24 + var26) / 2.0F;
      if (var19 > 0.01F) {
         this.a(var1, var27, var28, 34.0F, c(d(f_b, 0.16F * var19), var10));
         float var29 = 0.5F + 1.0F * var18;
         this.d(var1, var3 - var29, var11 - var29, var5 + var29, var12 + var29, var20 + var29, c(d(j(f_b), 0.26F * var19), var10));
      }

      this.a(
         var1,
         var3,
         var11,
         var5,
         var12,
         var20,
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.55F * var19), 0.05F + 0.035F * var17 + 0.05F * var19), var10),
         c(d(-1, 0.02F + 0.025F * var17), var10)
      );
      if (var19 > 0.01F) {
         this.c(var1, var3, var11, var5, var12, var20, c(d(f_b, 0.1F * var19), var10), c(d(f_b, 0.0F), var10));
      }

      this.d(
         var1,
         var3,
         var11,
         var5,
         var12,
         var20,
         c(d(var19 > 0.5F ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var17), 0.07F + 0.14F * var17 + 0.36F * var19), var10)
      );
      float var47 = Math.max(0.6F * var17, var19);
      this.a(var1, var23, var24, var25, var26, g(6.0F), c(d(f_b, 0.1F + 0.2F * var47), var10), c(d(f_m, 0.04F + 0.09F * var47), var10));
      this.d(var1, var23, var24, var25, var26, g(6.0F), c(d(j(f_b), 0.08F + 0.3F * var19), var10));
      Long var30 = this.f_aU.get(var2);
      float var31 = 1.0F + 0.08F * var17 + (var30 == null ? 0.0F : 0.3F * a(var30.longValue(), var8));
      this.b(
         var1, a(var2), var27, var28, 14.0F, var31, c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var17), j(f_b), var19), var10)
      );
      int var32 = var5 - 7;
      int var33 = var32 - 28;
      int var34 = var13 - 14;
      int var35 = var13 + 14;
      boolean var36 = var14 && a(var6, var7, var33 - 4, var11, var5, var12);
      float var37 = this.a(new ClickGuiScreen.I_g("dots", var2), var36);
      this.a(var1, var33, var34, var32, var35, g(6.0F), c(d(-1, 0.04F + 0.06F * var37), var10), c(d(-1, 0.015F + 0.03F * var37), var10));
      this.d(var1, var33, var34, var32, var35, g(6.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var37), 0.06F + 0.22F * var37), var10));
      this.b(
         var1,
         "sliders",
         (var33 + var32) / 2.0F,
         (var34 + var35) / 2.0F,
         12.0F,
         1.0F,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, Math.max(var37, 0.5F * var17)), var10)
      );
      int var38 = var33 - 9 - 26;
      this.a(var1, var2, var16, var38, var13 - 7, var8, var10);
      float var39 = var38 - 15.0F;
      this.a(var1, var2, var39, var13, var17, var14, var10, var8);
      int var40 = var38 - 26;
      if (var2.keybind.d()) {
         String var41 = this.a(var2.keybind);
         int var42 = var40 - (this.b(var41) + 12);
         this.g(var1, var42, var13 - 7 + 1.5F, var40, var13 + 7 + 1.5F, g(5.0F), c(d(-16777216, 0.3F), var10));
         this.a(var1, var42, var13 - 7, var40, var13 + 7, g(5.0F), c(d(-1, 0.09F + 0.03F * var17), var10), c(d(-1, 0.045F), var10));
         this.d(var1, var42, var13 - 7, var40, var13 + 7, g(5.0F), c(d(-1, 0.1F + 0.05F * var17), var10));
         this.a(var1, var41, (var42 + var40) / 2.0F, var13, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, 0.5F + 0.5F * var17), var10), false);
         var40 = var42 - 8;
      }

      int var48 = var25 + 10;
      int var49 = var40 - var48 - 2;
      this.c(var1, this.c(var2.title, var49), var48, var11 + 10, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_i, j(f_b), 0.25F * var19), var10));
      this.a(var1, this.b(com.duelsenjoyer.client.Lang.a(var2.description), var49), var48, var11 + 23, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, 0.5F * var17), var10));
      var22.popMatrix();
      float var43 = var38 + 13.0F;
      float var44 = var13;
      float var45 = var11 - var21;
      float var46 = var12 - var21;
      this.b(var3, var11, var33 - 4, var12, var3, var45, var5, var46, var20, var4x -> {
         if (var4x == 1) {
            this.c(var2);
         } else {
            this.a(var2, var43, var44);
         }
      });
      this.b(var33 - 4, var11, var5, var12, var33, var34 - var21, var32, var35 - var21, g(6.0F), var2x -> this.c(var2));
      this.a(var2, var39, var13 - var21, var17);
   }

   private void a(List<Object> var1, List<com.duelsenjoyer.client.module.Module> var2, int var3, int var4) {
      if (com.duelsenjoyer.client.theme.ThemeManager.f_G == 1) {
         for (int var6 = var3; var6 < var4; var6 += 2) {
            var1.add(new ClickGuiScreen.I_h((com.duelsenjoyer.client.module.Module)var2.get(var6), var6 + 1 < var4 ? (com.duelsenjoyer.client.module.Module)var2.get(var6 + 1) : null));
         }
      } else {
         for (int var5 = var3; var5 < var4; var5++) {
            var1.add(var2.get(var5));
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.Module var2, float var3, float var4, float var5, boolean var6, float var7, long var8) {
      boolean var10 = com.duelsenjoyer.client.theme.ThemeManager.a(var2.name);
      boolean var11 = var6 && a(this.f_aF, this.f_aG, Math.round(var3 - 9.0F), Math.round(var4 - 9.0F), Math.round(var3 + 9.0F), Math.round(var4 + 9.0F));
      float var12 = this.a(new ClickGuiScreen.I_g("favh", var2), var11);
      float var13 = this.a(new ClickGuiScreen.I_g("fav", var2), var10, 14.0F, 10.0F);
      float var14 = Math.max(Math.max(var5, var13), var12);
      if (!(var14 < 0.01F)) {
         Long var15 = this.f_aU.get(new ClickGuiScreen.I_g("favpop", var2));
         float var16 = var15 == null ? 0.0F : a(var15.longValue(), var8);
         int var17 = com.duelsenjoyer.client.theme.ThemeManager.a(-14249, j(f_b), 0.25F);
         if (var12 > 0.01F) {
            this.b(var1, var3, var4, 9.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var17, var13), 0.08F + 0.1F * var12), var7 * var14));
         }

         if (var13 > 0.01F) {
            this.a(var1, var3, var4, 10.0F + 4.0F * var16, c(d(var17, 0.3F * var13), var7));
         }

         float var18 = 1.0F + 0.45F * var16 + 0.08F * var12;
         if (var13 < 0.99F) {
            this.b(var1, "star", var3, var4, 10.0F, var18, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var12), var7 * var14 * (1.0F - var13)));
         }

         if (var13 > 0.01F) {
            this.b(var1, "star-fill", var3, var4, 10.0F, var18 * (0.6F + 0.4F * var13), c(var17, var7 * var13));
         }
      }
   }

   private void a(com.duelsenjoyer.client.module.Module var1, float var2, float var3, float var4) {
      if (!(var4 < 0.05F) || com.duelsenjoyer.client.theme.ThemeManager.a(var1.name)) {
         int var5 = Math.round(var2 - 9.0F);
         int var6 = Math.round(var3 - 9.0F);
         this.b(var5, var6, var5 + 18, var6 + 18, var2 - 9.0F, var3 - 9.0F, var2 + 9.0F, var3 + 9.0F, 9.0F, var4x -> {
            com.duelsenjoyer.client.theme.ThemeManager.b(var1.name);
            boolean var5x = com.duelsenjoyer.client.theme.ThemeManager.a(var1.name);
            this.f_aU.put(new ClickGuiScreen.I_g("favpop", var1), Util.getMillis());
            if (var5x) {
               this.c(var2, var3);
            }

            a(var5x ? "on" : "off", 1.2F, 0.85F);
            com.duelsenjoyer.client.ConfigManager.b();
         });
         if (a(this.f_aF, this.f_aG, var5, var6, var5 + 18, var6 + 18)) {
            this.f_I = com.duelsenjoyer.client.theme.ThemeManager.a(var1.name)
               ? com.duelsenjoyer.client.Lang.a("Remove from favorites")
               : com.duelsenjoyer.client.Lang.a("Add to favorites (shown first)");
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, ClickGuiScreen.I_h var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      int var11 = (var5 - var3 - 8) / 2;
      this.b(var1, var2.a(), var3, var4, var3 + var11, var6, var7, var8, var10);
      if (var2.b() != null) {
         this.b(var1, var2.b(), var5 - var11, var4, var5, var6, var7, var8, var10);
      }
   }

   private void b(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.Module var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      int var11 = var4;
      int var12 = var4 + 102;
      boolean var13 = var7 >= this.f_bu && var7 < this.f_bw;
      boolean var14 = var13 && a(var6, var7, var3, var11, var5, var12);
      boolean var15 = var2.isActive();
      float var16 = this.a(new ClickGuiScreen.I_g("mh", var2), var14, 18.0F, 8.0F);
      float var17 = this.a(new ClickGuiScreen.I_g("msel", var2)).a(var15 ? 1.0F : 0.0F, 260.0F, 18.0F, this.f_aE * i());
      float var18 = c(var17);
      float var19 = g(14.0F);
      float var20 = this.d(2.0F * var16);
      this.a(var1, var3, var11 - var20, var5, var12 - var20, var19, var16, var10);
      Matrix3x2fStack var21 = var1.pose();
      var21.pushMatrix();
      var21.translate(0.0F, -var20);
      int var22 = var3 + 10;
      int var23 = var11 + 10;
      int var24 = var22 + 28;
      int var25 = var23 + 28;
      float var26 = (var22 + var24) / 2.0F;
      float var27 = (var23 + var25) / 2.0F;
      if (var18 > 0.01F) {
         this.a(var1, var26, var27, 40.0F, c(d(f_b, 0.18F * var18), var10));
         float var28 = 0.5F + 1.0F * var17;
         this.d(var1, var3 - var28, var11 - var28, var5 + var28, var12 + var28, var19 + var28, c(d(j(f_b), 0.26F * var18), var10));
      }

      this.a(
         var1,
         var3,
         var11,
         var5,
         var12,
         var19,
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.55F * var18), 0.05F + 0.035F * var16 + 0.05F * var18), var10),
         c(d(-1, 0.02F + 0.025F * var16), var10)
      );
      if (var18 > 0.01F) {
         this.a(var1, var3, var11, var5, var12, var19, c(d(f_b, 0.12F * var18), var10), c(d(f_m, 0.03F * var18), var10));
      }

      this.d(
         var1,
         var3,
         var11,
         var5,
         var12,
         var19,
         c(d(var18 > 0.5F ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var16), 0.07F + 0.14F * var16 + 0.36F * var18), var10)
      );
      float var48 = 1.0F / this.f_J;
      float var29 = (var3 + var5) / 2.0F;
      this.c(var1, var3 + 12, var11, var29, var11 + var48, 0.0F, 0, c(d(-1, 0.1F + 0.06F * var16), var10));
      this.c(var1, var29, var11, var5 - 12, var11 + var48, 0.0F, c(d(-1, 0.1F + 0.06F * var16), var10), 0);
      float var30 = Math.max(0.6F * var16, var18);
      this.a(var1, var22, var23, var24, var25, g(8.0F), c(d(f_b, 0.12F + 0.22F * var30), var10), c(d(f_m, 0.05F + 0.1F * var30), var10));
      this.d(var1, var22, var23, var24, var25, g(8.0F), c(d(j(f_b), 0.1F + 0.3F * var18), var10));
      Long var31 = this.f_aU.get(var2);
      float var32 = 1.0F + 0.08F * var16 + (var31 == null ? 0.0F : 0.3F * a(var31.longValue(), var8));
      this.b(
         var1, a(var2), var26, var27, 14.0F, var32, c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var16), j(f_b), var18), var10)
      );
      int var33 = var5 - 10 - 26;
      this.a(var1, var2, var15, var33, Math.round(var27) - 7, var8, var10);
      int var34 = var5 - var3 - 20;
      this.c(var1, this.c(var2.title, var34), var3 + 10, var11 + 46, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_i, j(f_b), 0.25F * var18), var10));
      List var35 = this.d(com.duelsenjoyer.client.Lang.a(var2.description), var34);
      int var36 = c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, 0.5F * var16), var10);
      if (!var35.isEmpty()) {
         this.a(var1, (String)var35.get(0), var3 + 10, var11 + 59, var36);
      }

      if (var35.size() > 1) {
         String var37 = var35.size() == 2 ? (String)var35.get(1) : this.a(var35, 1);
         this.a(var1, this.b(var37, var34), var3 + 10, var11 + 70, var36);
      }

      float var49 = var12 - 13;
      float var38 = var5 - 19;
      float var39 = var38 - 22.0F;
      if (var2.keybind.d()) {
         String var40 = this.a(var2.keybind);
         int var41 = var3 + 10;
         int var42 = var41 + this.b(var40) + 12;
         int var43 = Math.round(var49) - 7;
         this.a(var1, var41, var43, var42, var43 + 14, g(5.0F), c(d(-1, 0.09F + 0.03F * var16), var10), c(d(-1, 0.045F), var10));
         this.d(var1, var41, var43, var42, var43 + 14, g(5.0F), c(d(-1, 0.1F + 0.05F * var16), var10));
         this.a(var1, var40, (var41 + var42) / 2.0F, var43 + 7.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, 0.5F + 0.5F * var16), var10), false);
      }

      this.a(var1, var2, var39, var49, var16, var13, var10, var8);
      int var50 = Math.round(var38 - 9.0F);
      int var51 = Math.round(var49 - 9.0F);
      boolean var52 = var13 && a(var6, var7, var50, var51, var50 + 18, var51 + 18);
      float var53 = this.a(new ClickGuiScreen.I_g("dots", var2), var52);
      this.b(var1, var38, var49, 9.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var53), 0.05F + 0.1F * var53), var10));
      this.b(var1, "sliders", var38, var49, 10.0F, 1.0F + 0.08F * var53, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, Math.max(var53, 0.5F * var16)), var10));
      var21.popMatrix();
      float var44 = var33 + 13.0F;
      float var45 = var27 - var20;
      float var46 = var11 - var20;
      float var47 = var12 - var20;
      this.b(var3, var11, var5, var12, var3, var46, var5, var47, var19, var4x -> {
         if (var4x == 1) {
            this.c(var2);
         } else {
            this.a(var2, var44, var45);
         }
      });
      this.b(var50, var51, var50 + 18, var51 + 18, var38 - 9.0F, var49 - 9.0F - var20, var38 + 9.0F, var49 + 9.0F - var20, 9.0F, var2x -> this.c(var2));
      this.a(var2, var39, var49 - var20, var16);
   }

   private String a(List<String> var1, int var2) {
      StringBuilder var3 = new StringBuilder((String)var1.get(var2));

      for (int var4 = var2 + 1; var4 < var1.size(); var4++) {
         var3.append(' ').append((String)var1.get(var4));
      }

      return var3.toString();
   }

   private int b(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, float var6) {
      byte var7 = 20;
      byte var8 = 22;
      int var9 = var2 - 2 * var8 - 4;
      this.a(var1, var9, var3, var2, var3 + var7, g(10.0F), c(d(-16777216, 0.3F), var6), c(d(-16777216, 0.2F), var6));
      this.d(var1, var9, var3, var2, var3 + var7, g(10.0F), c(d(-1, 0.08F), var6));
      int var10 = com.duelsenjoyer.client.theme.ThemeManager.f_G == 1 ? 1 : 0;
      float var11 = this.a((Object)"viewsw", var9 + 2 + var10 * var8, 18.0F);
      this.a(var1, var11 + var8 / 2.0F, var3 + var7 / 2.0F + 1.0F, var8 * 0.7F, c(d(f_b, 0.22F), var6));
      this.c(
         var1,
         var11,
         var3 + 2,
         var11 + var8,
         var3 + var7 - 2,
         g(8.0F),
         c(d(f_b, 0.55F), var6),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.6F), 0.42F), var6)
      );
      this.d(var1, var11, var3 + 2, var11 + var8, var3 + var7 - 2, g(8.0F), c(d(j(f_b), 0.45F), var6));

      for (int var12 = 0; var12 < 2; var12++) {
         int var13 = var9 + 2 + var12 * var8;
         boolean var14 = a(var4, var5, var13, var3, var13 + var8, var3 + var7);
         float var15 = this.a(new ClickGuiScreen.I_g("viewsw", var12), var14);
         this.b(
            var1,
            var12 == 0 ? "list" : "grid",
            var13 + var8 / 2.0F,
            var3 + var7 / 2.0F,
            10.0F,
            1.0F + 0.08F * var15,
            c(var12 == var10 ? -1 : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var15), var6)
         );
         int var16 = var12;
         this.a(var13, var3 + 2, var13 + var8, var3 + var7 - 2, g(8.0F), var2x -> {
            if (com.duelsenjoyer.client.theme.ThemeManager.f_G != var16) {
               com.duelsenjoyer.client.theme.ThemeManager.f_G = var16;
               this.Z();
               a("tab");
               com.duelsenjoyer.client.ConfigManager.b();
            }
         });
         if (var14) {
            this.f_I = var12 == 0 ? com.duelsenjoyer.client.Lang.a("List view") : com.duelsenjoyer.client.Lang.a("Grid view");
         }
      }

      return var9;
   }

   private List<String> k(int var1) {
      String var2 = this.f_A == null ? "" : com.duelsenjoyer.client.Lang.a(this.f_A.description);
      if (var1 != this.f_dj || !var2.equals(this.f_di)) {
         this.f_di = var2;
         this.f_dj = var1;
         this.f_dk.clear();
         StringBuilder var3 = new StringBuilder();
         String[] var4 = var2.trim().split("\\s+");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            if (!var6.isEmpty()) {
               String var7 = var3.length() == 0 ? var6 : var3 + " " + var6;
               if (var3.length() > 0 && this.b(var7) > var1) {
                  if (this.f_dk.size() == 2) {
                     StringBuilder var8 = new StringBuilder(var3);

                     for (int var9 = var5; var9 < var4.length; var9++) {
                        var8.append(' ').append(var4[var9]);
                     }

                     this.f_dk.add(this.a(var8.toString(), var1, this.f_R));
                     var3.setLength(0);
                     break;
                  }

                  this.f_dk.add(this.b(var3.toString(), var1));
                  var3.setLength(0);
                  var3.append(var6);
               } else {
                  var3.setLength(0);
                  var3.append(var7);
               }
            }
         }

         if (var3.length() > 0) {
            this.f_dk.add(this.b(var3.toString(), var1));
         }
      }

      return this.f_dk;
   }

   private int F() {
      int var1 = this.k(this.f_bv - this.f_bt - 62).size();
      return Math.max(54, 12 + var1 * 11 + 4 + 12 + 10);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, long var5, float var7) {
      com.duelsenjoyer.client.module.Module var8 = this.f_A;
      if (var8 != null) {
         boolean var9 = var8 instanceof com.duelsenjoyer.client.module.utility.DuelsGui;
         int var10 = this.F();
         int var11 = var3 + var10 - 4;
         float var12 = this.a(new ClickGuiScreen.I_g("about", var8), var8.isActive() || var9, 12.0F, 9.0F);
         float var13 = g(12.0F);
         this.a(var1, var2 + 26, var3 + 26, 40.0F, c(d(f_b, 0.1F + 0.08F * var12), var7));
         this.a(var1, var2, var3, var4, var11, var13, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.5F), 0.06F + 0.03F * var12), var7), c(d(-1, 0.02F), var7));
         this.c(var1, var2, var3, var4, var11, var13, c(d(f_b, 0.08F + 0.06F * var12), var7), c(d(f_b, 0.0F), var7));
         this.d(var1, var2, var3, var4, var11, var13, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.4F + 0.4F * var12), 0.1F + 0.12F * var12), var7));
         int var14 = var2 + 10;
         int var15 = var3 + 10;
         this.a(var1, var14, var15, var14 + 32, var15 + 32, g(9.0F), c(d(f_b, 0.22F + 0.12F * var12), var7), c(d(f_m, 0.08F + 0.06F * var12), var7));
         this.d(var1, var14, var15, var14 + 32, var15 + 32, g(9.0F), c(d(j(f_b), 0.18F + 0.25F * var12), var7));
         float var16 = !this.f_bc && this.f_bF != 0L ? 0.0F : a(this.f_bF, var5);
         this.b(var1, a(var8), var14 + 16.0F, var15 + 16.0F, 16.0F, 1.0F + 0.2F * var16, c(j(f_b), var7));
         int var17 = var2 + 52;
         List var18 = this.k(var4 - var2 - 62);
         int var19 = var3 + 11;

         for (int var20 = 0; var20 < var18.size(); var20++) {
            this.a(var1, (String)var18.get(var20), var17, var19, c(f_j, var7));
            var19 += 11;
         }

         int var25 = var19 + 4;
         float var21 = var25 + 4.408125F;
         int var22 = var17;
         if (!var9) {
            int var23 = com.duelsenjoyer.client.theme.ThemeManager.a(-6511697, -11870592, var12);
            this.a(var1, var22 + 2.5F, var21, 6.0F, c(d(var23, 0.5F * var12), var7));
            this.b(var1, this.d(var22 + 2.5F), this.d(var21), 2.4F, c(var23, var7));
            String var24 = var8.isActive() ? com.duelsenjoyer.client.Lang.a("Enabled") : com.duelsenjoyer.client.Lang.a("Disabled");
            this.a(var1, var24, var22 + 9, var25, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var12), var7));
            var22 += 9 + this.b(var24) + 10;
            this.b(var1, this.d(var22 - 5.0F), this.d(var21), 0.9F, c(f_k, var7));
         }

         this.a(var1, "keyboard", var22, var21 - 5.0F, 10.0F, c(f_k, var7));
         this.a(var1, var8.keybind.d() ? this.a(var8.keybind) : com.duelsenjoyer.client.Lang.a("No keybind"), var22 + 14, var25, c(var8.keybind.d() ? f_j : f_k, var7));
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var7 > 0.01F) {
         this.g(var1, var2 + 1.0F, var3 + 3.0F, var4 - 1.0F, var5 + 3.0F, var6, c(d(-16777216, 0.22F * var7), var8));
         this.g(var1, var2 - 1.0F, var3 + 1.5F, var4 + 1.0F, var5 + 4.5F, var6 + 1.0F, c(d(-16777216, 0.1F * var7), var8));
      }
   }

   private void a(GuiGraphicsExtractor var1, Object var2, boolean var3, float var4, float var5, int var6, float var7) {
      float var8 = this.a(new ClickGuiScreen.I_g("chk", var2)).a(var3 ? 1.0F : 0.0F, 420.0F, 17.0F, this.f_aE * i());
      if (var8 > 0.02F) {
         this.a(var1, var4, var5, 12.0F * var8, c(d(var6, 0.45F * c(var8)), var7));
         Matrix3x2fStack var9 = var1.pose();
         var9.pushMatrix();
         var9.translate(var4, var5);
         var9.scale(Math.max(0.0F, var8), Math.max(0.0F, var8));
         var9.translate(-var4, -var5);
         this.b(var1, var4, var5, 6.5F, c(d(var6, c(var8)), var7));
         var9.popMatrix();
         this.b(var1, "check", var4, var5, 9.0F, Math.max(0.0F, var8), c(d(-1, c(var8)), var7));
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      com.duelsenjoyer.client.theme.ThemePreset[] var10 = com.duelsenjoyer.client.theme.ThemePreset.ALL;
      int var11 = this.D();
      byte var12 = 8;
      float var13 = (float)(var4 - var2 - (var11 - 1) * var12) / var11;
      byte var14 = 104;
      boolean var15 = var6 >= this.f_bu && var6 < this.f_bw;

      for (int var16 = 0; var16 < var10.length; var16++) {
         com.duelsenjoyer.client.theme.ThemePreset var17 = var10[var16];
         float var18 = var2 + var16 % var11 * (var13 + var12);
         int var19 = var3 + 2 + var16 / var11 * (var14 + var12);
         float var20 = var18 + var13;
         if (var19 + var14 >= this.f_bu - 4 && var19 <= this.f_bw + 4) {
            boolean var21 = com.duelsenjoyer.client.theme.ThemeManager.f_o == var16;
            boolean var22 = var15 && a(var5, var6, Math.round(var18), var19, Math.round(var20), var19 + var14);
            float var23 = this.a(var17, var22, 18.0F, 8.0F);
            float var24 = this.a(new ClickGuiScreen.I_g("thsel", var17)).a(var21 ? 1.0F : 0.0F, 260.0F, 18.0F, this.f_aE * i());
            float var25 = c(var24);
            float var26 = this.d(2.5F * var23);
            float var27 = var19 - var26;
            float var28 = var27 + var14;
            float var29 = g(12.0F);
            this.a(var1, var18, var27, var20, var28, var29, var23, var9);
            if (var25 > 0.01F) {
               this.a(var1, (var18 + var20) / 2.0F, (var27 + var28) / 2.0F, var13 * 0.62F, c(d(var17.primary, 0.2F * var25), var9));
               float var30 = 1.0F + 2.0F * var24;
               this.d(var1, var18 - var30, var27 - var30, var20 + var30, var28 + var30, var29 + var30, c(d(j(var17.primary), 0.85F * var25), var9));
            }

            int var38 = 0xFF000000
               | com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(var17.base, -1, 0.06F + 0.03F * var23), var17.primary, 0.05F) & 16777215;
            this.g(var1, var18, var27, var20, var28, var29, c(var38, var9));
            float var31 = var18 + 5.0F;
            float var32 = var27 + 5.0F;
            float var33 = var20 - 5.0F;
            float var34 = var27 + 71.0F;
            this.a(var1, var17, var31, var32, var33, var34, var38, var23, var7, var9);
            this.d(
               var1,
               var18,
               var27,
               var20,
               var28,
               var29,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var17.primary, Math.max(var23, var25)), 0.08F + 0.14F * var23 + 0.35F * var25), var9)
            );
            int var35 = Math.round(var27) + 79;
            float var36 = var20 - 12.0F;
            float var37 = var35 + 4.408125F;
            this.b(var1, this.d(var36), this.d(var37), 3.4F, c(var17.secondary, var9));
            this.b(var1, this.d(var36 - 7.0F), this.d(var37), 3.4F, c(var17.primary, var9));
            this.b(var1, this.d(var36 - 14.0F), this.d(var37), 3.4F, c(0xFF000000 | com.duelsenjoyer.client.theme.ThemeManager.a(var17.base, -1, 0.25F) & 16777215, var9));
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(var17.display), Math.round(var13) - 40),
               Math.round(var18) + 9,
               var35,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, Math.max(var23, var25)), var9)
            );
            this.a(
               var1,
               this.b(com.duelsenjoyer.client.Lang.a(var17.pattern.display), Math.round(var13) - 18),
               Math.round(var18) + 9,
               var35 + 12,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var23), var9)
            );
            this.a(var1, var17, var21, var33 - 9.0F, var32 + 9.0F, var17.primary, var9);
            if (var17 == com.duelsenjoyer.client.theme.ThemePreset.Media) {
               this.c(var1, var18, var27, var20, var28, var29, var23, var9);
            }

            if (var17.locked()) {
               this.b(var1, var31, var32, var33, var34, 13.0F, var23, var9);
            }

            if (var22) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var17.description);
            }

            this.b(Math.round(var18), var19, Math.round(var20), var19 + var14, var18, var27, var20, var28, var29, var5x -> {
               com.duelsenjoyer.client.module.theme.Theme var6x = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class);
               if (var17.locked()) {
                  G();
               } else {
                  if (var6x != null && com.duelsenjoyer.client.theme.ThemeManager.f_o != var17.ordinal()) {
                     var6x.a(var17);
                     var6x.a(var17.pattern);
                     this.c((var18 + var20) / 2.0F, var19 + 38.0F);
                     a("on");
                  }
               }
            });
         }
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      com.duelsenjoyer.client.theme.ThemePreset var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      long var9,
      float var11
   ) {
      float var12 = g(8.0F);
      int var13 = 0xFF000000 | var2.base & 16777215;
      this.a(
         var1,
         var3,
         var4,
         var5,
         var6,
         0.0F,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(var13, var2.primary, 0.1F), var11),
         c(com.duelsenjoyer.client.theme.ThemeManager.a(var13, -16777216, 0.35F), var11)
      );
      int var14 = Math.round(var3);
      int var15 = Math.round(var4);
      int var16 = Math.round(var5);
      int var17 = Math.round(var6);
      int var18 = f_b;
      int var19 = f_m;
      f_b = var2.primary;
      f_m = var2.secondary;
      e(var1).enableScissor(var14, var15, var16, var17);
      this.a(var1, var2.pattern, var14, var15, var16 - var14, var17 - var15, var9, var11);
      f_b = var18;
      f_m = var19;
      float var20 = var3 + 9.0F;
      float var21 = var4 + 9.0F;
      float var22 = var3 + (var5 - var3) * 0.7F;
      float var23 = var6 - 9.0F;
      float var24 = g(5.0F);
      this.g(var1, var20, var21 + 1.5F, var22, var23 + 1.5F, var24, c(d(-16777216, 0.35F), var11));
      this.g(var1, var20, var21, var22, var23, var24, c(d(var2.panelBg(), 0.86F), var11));
      float var25 = var20 + (var22 - var20) * 0.27F;
      this.a(var1, var20, var21, var25, var23, var24, true, false, true, false, c(d(var2.headerBg(), 0.7F), var11));
      ClickGuiThemeHelper.a(e(var1), var2.pattern, var2.primary, var2.secondary, var20, var21, var22, var23, var24, 1.0F / this.f_J, var9, var11);
      this.d(var1, var20, var21, var22, var23, var24, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var2.primary, 0.3F), 0.16F), var11));
      float var26 = (var20 + var25) / 2.0F;
      this.a(var1, var26, var21 + 6.0F, 6.0F, c(d(var2.primary, 0.45F), var11));
      this.b(var1, var26, var21 + 6.0F, 1.8F, c(j(var2.primary), var11));

      for (int var27 = 0; var27 < 4; var27++) {
         float var28 = var21 + 13.0F + var27 * 7.0F;
         if (var28 + 5.0F > var23 - 2.0F) {
            break;
         }

         if (var27 == 0) {
            this.c(var1, var20 + 2.0F, var28 - 1.0F, var25 - 2.0F, var28 + 4.0F, 2.0F, c(d(var2.primary, 0.45F), var11), c(d(var2.secondary, 0.12F), var11));
         }

         this.g(
            var1,
            var20 + 4.5F,
            var28 + 1.0F,
            var20 + 4.5F + (var25 - var20 - 9.0F) * (var27 == 0 ? 0.9F : 0.7F - 0.1F * var27),
            var28 + 2.2F,
            0.6F,
            c(d(var27 == 0 ? -1 : var2.secondary, var27 == 0 ? 0.85F : 0.35F), var11)
         );
      }

      float var36 = var25 + 4.0F;
      float var37 = var22 - 4.0F;
      float var29 = 9.0F;

      for (int var30 = 0; var30 < 3; var30++) {
         float var31 = var21 + 6.0F + var30 * (var29 + 3.0F);
         if (var31 + var29 > var23 - 2.0F) {
            break;
         }

         float var32 = var30 == 0 ? 1.0F : (var30 == 1 ? var8 : 0.0F);
         this.g(
            var1, var36, var31, var37, var31 + var29, 2.5F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var2.moduleBg(), var2.primary, 0.18F * var32), 0.85F), var11)
         );
         this.g(var1, var36 + 3.0F, var31 + 2.5F, var36 + 3.0F + (var37 - var36) * (0.42F - 0.08F * var30), var31 + 3.7F, 0.6F, c(d(-1, 0.7F), var11));
         this.g(var1, var36 + 3.0F, var31 + 5.5F, var36 + 3.0F + (var37 - var36) * 0.3F, var31 + 6.5F, 0.5F, c(d(-1, 0.28F), var11));
         float var33 = var37 - 2.5F;
         float var34 = var33 - 10.0F;
         float var35 = var31 + var29 / 2.0F;
         this.g(var1, var34, var35 - 2.5F, var33, var35 + 2.5F, 2.5F, c(d(-16777216, 0.45F * (1.0F - var32)), var11));
         if (var32 > 0.01F) {
            this.c(var1, var34, var35 - 2.5F, var33, var35 + 2.5F, 2.5F, c(d(j(var2.primary), var32), var11), c(d(var2.secondary, var32), var11));
         }

         this.b(var1, var34 + 2.5F + 5.0F * var32, var35, 1.9F, c(com.duelsenjoyer.client.theme.ThemeManager.a(-6511697, -1, var32), var11));
      }

      e(var1).disableScissor();
      this.a(var1, var3, var4, var5, var6, var12, c(var7, var11));
      this.d(var1, var3, var4, var5, var6, var12, c(d(-1, 0.07F), var11));
   }

   static Identifier a(int var0) {
      return f_dn.computeIfAbsent(var0, var0x -> {
         int var1 = var0x * 2;
         NativeImage var2 = new NativeImage(var1, var1, false);

         for (int var3 = 0; var3 < var1; var3++) {
            for (int var4 = 0; var4 < var1; var4++) {
               float var5 = var4 + 0.5F - var0x.intValue();
               float var6 = var3 + 0.5F - var0x.intValue();
               float var7 = j(var0x.intValue(), (float)Math.sqrt(var5 * var5 + var6 * var6));
               var2.setPixel(var4, var3, Math.round((1.0F - var7) * 255.0F) << 24 | 16777215);
            }
         }

         return a("invcorner_" + var0x, var2);
      });
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (var7 >>> 24 != 0) {
         float var8 = this.f_J;
         int var9 = Math.round(var2 * var8);
         int var10 = Math.round(var3 * var8);
         int var11 = Math.round(var4 * var8);
         int var12 = Math.round(var5 * var8);
         if (var11 > var9 && var12 > var10) {
            int var13 = Math.min(Math.round(var6 * var8), Math.min(var11 - var9, var12 - var10) / 2);
            if (var13 >= 1) {
               Identifier var14 = a(var13);
               int var15 = var13 * 2;
               Matrix3x2fStack var16 = var1.pose();
               var16.pushMatrix();
               var16.scale(1.0F / var8, 1.0F / var8);
               this.a(var1, true, var14, var9, var10, 0, 0, var13, var15, var7);
               this.a(var1, true, var14, var11 - var13, var10, var13, 0, var13, var15, var7);
               this.a(var1, true, var14, var9, var12 - var13, 0, var13, var13, var15, var7);
               this.a(var1, true, var14, var11 - var13, var12 - var13, var13, var13, var13, var15, var7);
               var16.popMatrix();
            }
         }
      }
   }

   private int d(float var1, float var2) {
      return 0xFF000000 | com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(this.h(var1), -1, 0.05F + 0.03F * var2), f_b, 0.03F) & 16777215;
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (var2 + var4) / 2.0F;
      float var10 = (var3 + var5) / 2.0F;
      this.g(var1, var2, var3, var4, var5, g(8.0F), c(d(-16317426, 0.56F - 0.14F * var7), var8));
      this.a(var1, var9, var10, var6 * 2.0F, c(d(-16051, 0.26F + 0.14F * var7), var8));
      this.b(var1, var9, var10, var6, c(d(-15332060, 0.92F), var8));
      this.a(var1, var9, var10, var6, 1.0F, c(d(-16051, 0.9F), var8));
      this.b(var1, "lock", var9, var10, var6, 1.0F + 0.12F * var7, c(-11654, var8));
   }

   private static void G() {
      a("off");
      NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a("Media Theme"), com.duelsenjoyer.client.Lang.a("Only for Medias of our Discord"), -16051);
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      com.duelsenjoyer.client.theme.ThemeManager.I_e[] var10 = com.duelsenjoyer.client.theme.ThemeManager.f_H;
      int var11 = this.D();
      byte var12 = 8;
      float var13 = (float)(var4 - var2 - (var11 - 1) * var12) / var11;
      byte var14 = 60;
      boolean var15 = var6 >= this.f_bu && var6 < this.f_bw;

      for (int var16 = 0; var16 < var10.length; var16++) {
         com.duelsenjoyer.client.theme.ThemeManager.I_e var17 = var10[var16];
         float var18 = var2 + var16 % var11 * (var13 + var12);
         float var19 = var18 + var13;
         int var20 = var3 + 2 + var16 / var11 * (var14 + var12);
         int var21 = var20 + var14;
         if (var21 >= this.f_bu - 4 && var20 <= this.f_bw + 4) {
            boolean var22 = com.duelsenjoyer.client.theme.ThemeManager.h() == var17;
            boolean var23 = var15 && a(var5, var6, Math.round(var18), var20, Math.round(var19), var21);
            float var24 = this.a(var17, var23, 18.0F, 8.0F);
            float var25 = this.a(new ClickGuiScreen.I_g("pat", var17), var22);
            float var26 = this.d(2.0F * var24);
            float var27 = g(11.0F);
            float var28 = var20 - var26;
            float var29 = var21 - var26;
            this.a(var1, var18, var28, var19, var29, var27, var24, var9);
            int var30 = this.d(var28, var24);
            this.g(var1, var18, var28, var19, var29, var27, c(var30, var9));
            float var31 = var18 + 5.0F;
            float var32 = var28 + 5.0F;
            float var33 = var19 - 5.0F;
            float var34 = var28 + 40.0F;
            int var35 = 0xFF000000 | com.duelsenjoyer.client.theme.ThemeManager.a(f_a, -16777216, 0.35F) & 16777215;
            this.g(var1, var31, var32, var33, var34, 0.0F, c(var35, var9));
            if (var17 == com.duelsenjoyer.client.theme.ThemeManager.I_e.None) {
               this.a(var1, com.duelsenjoyer.client.Lang.a("Off"), (var31 + var33) / 2.0F, (var32 + var34) / 2.0F, c(f_k, var9), false);
            } else {
               e(var1).enableScissor(Math.round(var31), Math.round(var32), Math.round(var33), Math.round(var34));
               this.a(
                  var1,
                  var17,
                  Math.round(var31),
                  Math.round(var32),
                  Math.round(var33) - Math.round(var31),
                  Math.round(var34) - Math.round(var32),
                  var7,
                  var9 * (0.75F + 0.25F * Math.max(var24, var25))
               );
               e(var1).disableScissor();
            }

            this.a(var1, var31, var32, var33, var34, g(7.0F), c(var30, var9));
            this.d(var1, var31, var32, var33, var34, g(7.0F), c(d(-1, 0.06F), var9));
            this.d(
               var1,
               var18,
               var28,
               var19,
               var29,
               var27,
               c(d(var25 > 0.5F ? f_b : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var24), 0.07F + 0.18F * var24 + 0.75F * var25), var9)
            );
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(var17.display), Math.round(var13) - 26),
               Math.round(var18) + 8,
               Math.round(var28) + 46,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var24), f_i, var25), var9)
            );
            boolean var36 = var17 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Media && com.duelsenjoyer.client.theme.ThemePreset.Media.locked();
            if (var36) {
               this.b(var1, var31, var32, var33, var34, 9.0F, var24, var9);
            }

            if (var25 > 0.01F) {
               float var37 = this.d(var28 + 46.0F + 4.408125F);
               this.a(var1, var19 - 11.0F, var37, 8.0F, c(d(f_b, 0.55F * var25), var9));
               this.b(var1, this.d(var19 - 11.0F), var37, 2.4F * var25, c(d(j(f_b), var25), var9));
            }

            if (var23) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var17.description);
            }

            this.b(Math.round(var18), var20, Math.round(var19), var21, var18, var28, var19, var29, var27, var2x -> {
               com.duelsenjoyer.client.module.theme.Theme var3x = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class);
               if (var36) {
                  G();
               } else if (var3x != null) {
                  var3x.a(var17);
                  a("tab", 1.12F, 1.0F);
               }
            });
         }
      }
   }

   private void c(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      com.duelsenjoyer.client.theme.ThemeManager.I_d[] var10 = com.duelsenjoyer.client.theme.ThemeManager.f_I;
      int var11 = this.D();
      byte var12 = 8;
      float var13 = (float)(var4 - var2 - (var11 - 1) * var12) / var11;
      byte var14 = 50;
      boolean var15 = var6 >= this.f_bu && var6 < this.f_bw;
      boolean var16 = var7 / 1300L % 2L == 1L;

      for (int var17 = 0; var17 < var10.length; var17++) {
         com.duelsenjoyer.client.theme.ThemeManager.I_d var18 = var10[var17];
         float var19 = var2 + var17 % var11 * (var13 + var12);
         float var20 = var19 + var13;
         int var21 = var3 + 2 + var17 / var11 * (var14 + var12);
         int var22 = var21 + var14;
         if (var22 >= this.f_bu - 4 && var21 <= this.f_bw + 4) {
            boolean var23 = com.duelsenjoyer.client.theme.ThemeManager.b() == var18;
            boolean var24 = var15 && a(var5, var6, Math.round(var19), var21, Math.round(var20), var22);
            float var25 = this.a(new ClickGuiScreen.I_g("mot", var18), var24, 18.0F, 8.0F);
            float var26 = this.a(new ClickGuiScreen.I_g("motsel", var18), var23);
            float var27 = this.d(2.0F * var25);
            float var28 = g(11.0F);
            float var29 = var21 - var27;
            float var30 = var22 - var27;
            this.a(var1, var19, var29, var20, var30, var28, var25, var9);
            if (var26 > 0.01F) {
               this.a(var1, (var19 + var20) / 2.0F, (var29 + var30) / 2.0F, var13 * 0.5F, c(d(f_b, 0.12F * var26), var9));
            }

            this.a(
               var1,
               var19,
               var29,
               var20,
               var30,
               var28,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var26), 0.05F + 0.04F * var25 + 0.06F * var26), var9),
               c(d(-1, 0.02F + 0.03F * var25), var9)
            );
            this.d(
               var1,
               var19,
               var29,
               var20,
               var30,
               var28,
               c(d(var26 > 0.5F ? f_b : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var25), 0.07F + 0.18F * var25 + 0.7F * var26), var9)
            );
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(var18.display), Math.round(var13) - 34),
               Math.round(var19) + 10,
               Math.round(var29) + 9,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var25), f_i, var26), var9)
            );
            this.a(var1, var18, var23, var20 - 13.0F, var29 + 13.0F, f_b, var9);
            float var31 = var19 + 14.0F;
            float var32 = var20 - 14.0F;
            float var33 = var29 + 34.0F;
            ClickGuiScreen.I_o var34 = this.a(new ClickGuiScreen.I_g("motdemo", var18));
            float var35 = var16 ? 1.0F : 0.0F;
            float var36;
            if (var18 == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced) {
               var34.a(var35);
               var36 = var35;
            } else {
               float var37 = 240.0F;
               float var38 = 26.0F;
               var36 = var34.b(var35, var18.stiffness(var37), var18.damping(var37, var38), this.f_aE * i());
            }

            this.g(var1, var31, var33 - 1.0F, var32, var33 + 1.0F, 1.0F, c(d(-1, 0.1F), var9));
            float var41 = var31 + (var32 - var31) * var36;
            float var42 = Math.min(var31, var41);
            this.c(
               var1,
               var42,
               var33 - 1.0F,
               Math.max(var42 + 2.0F, Math.min(var32, var41)),
               var33 + 1.0F,
               1.0F,
               c(d(j(f_b), 0.55F + 0.3F * var26), var9),
               c(d(f_m, 0.55F + 0.3F * var26), var9)
            );
            float var39 = Math.min(4.0F, Math.abs(var34.f_b) * (var32 - var31) * 0.004F);
            float var40 = 4.0F;
            this.a(var1, var41, var33, 9.0F, c(d(f_b, 0.35F + 0.2F * var25), var9));
            this.a(
               var1,
               var41 - var40 - var39 / 2.0F,
               var33 - var40 + var39 * 0.15F,
               var41 + var40 + var39 / 2.0F,
               var33 + var40 - var39 * 0.15F,
               var40 - var39 * 0.15F,
               c(-1, var9),
               c(-1776404, var9)
            );
            if (var24) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var18.description);
            }

            this.b(Math.round(var19), var21, Math.round(var20), var22, var19, var29, var20, var30, var28, var1x -> {
               com.duelsenjoyer.client.module.theme.Theme var2x = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class);
               if (var2x != null) {
                  var2x.a(var18);
                  a("tab", 1.08F, 1.0F);
               }
            });
         }
      }
   }

   private void d(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      com.duelsenjoyer.client.theme.ThemeManager.I_f[] var10 = com.duelsenjoyer.client.theme.ThemeManager.I_f.values();
      int var11 = this.D();
      byte var12 = 8;
      float var13 = (float)(var4 - var2 - (var11 - 1) * var12) / var11;
      byte var14 = 42;
      boolean var15 = var6 >= this.f_bu && var6 < this.f_bw;

      for (int var16 = 0; var16 < var10.length; var16++) {
         com.duelsenjoyer.client.theme.ThemeManager.I_f var17 = var10[var16];
         int var18 = Math.round(var2 + var16 % var11 * (var13 + var12));
         int var19 = Math.round(var18 + var13);
         int var20 = var3 + 2 + var16 / var11 * (var14 + var12);
         int var21 = var20 + var14;
         boolean var22 = com.duelsenjoyer.client.theme.ThemeManager.c() == var17;
         boolean var23 = var15 && a(var5, var6, var18, var20, var19, var21);
         float var24 = this.a(new ClickGuiScreen.I_g("snd", var17), var23, 18.0F, 8.0F);
         float var25 = this.a(new ClickGuiScreen.I_g("sndsel", var17), var22);
         float var26 = this.d(2.0F * var24);
         this.a(var1, var18, var20 - var26, var19, var21 - var26, g(11.0F), var24, var9);
         Matrix3x2fStack var27 = var1.pose();
         var27.pushMatrix();
         var27.translate(0.0F, -var26);
         if (var25 > 0.01F) {
            this.a(var1, (var18 + var19) / 2.0F, (var20 + var21) / 2.0F, var13 * 0.5F, c(d(f_b, 0.12F * var25), var9));
         }

         this.a(
            var1,
            var18,
            var20,
            var19,
            var21,
            g(11.0F),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var25), 0.05F + 0.04F * var24 + 0.06F * var25), var9),
            c(d(-1, 0.02F + 0.03F * var24), var9)
         );
         this.d(
            var1,
            var18,
            var20,
            var19,
            var21,
            g(11.0F),
            c(d(var25 > 0.5F ? f_b : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var24), 0.07F + 0.18F * var24 + 0.7F * var25), var9)
         );
         int var28 = var18 + 7;
         int var29 = var20 + 8;
         int var30 = var28 + 26;
         int var31 = var29 + 26;
         float var32 = Math.max(var24, var25 * 0.45F);
         this.a(var1, var28, var29, var30, var31, g(8.0F), c(d(f_b, 0.12F + 0.16F * var32), var9), c(d(f_m, 0.05F + 0.08F * var32), var9));
         if (var17 == com.duelsenjoyer.client.theme.ThemeManager.I_f.None) {
            this.a(var1, "mute", var28 + 6, var29 + 6, 14.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var24), var9));
         } else {
            for (int var33 = 0; var33 < 4; var33++) {
               double var34 = 0.0045 + 0.0012 * var33 + 7.0E-4 * var16;
               float var36 = 0.5F + 0.5F * (float)Math.sin(var7 * var34 + (var33 * 1.7F + var16));
               float var37 = 3.0F + (2.0F + 9.0F * var36) * var32;
               float var38 = var28 + 6 + var33 * 4;
               float var39 = (var29 + var31) / 2.0F;
               this.a(
                  var1,
                  var38,
                  var39 - var37 / 2.0F,
                  var38 + 2.0F,
                  var39 + var37 / 2.0F,
                  1.0F,
                  c(j(f_b), var9),
                  c(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.7F), var9)
               );
            }
         }

         int var40 = var30 + 8;
         this.c(
            var1,
            this.c(com.duelsenjoyer.client.Lang.a(var17.display), var19 - var40 - 20),
            var40,
            var20 + 10,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var24), f_i, var25), var9)
         );
         this.a(
            var1,
            this.b(com.duelsenjoyer.client.Lang.a(var17.description), var19 - var40 - (var25 > 0.5F ? 22 : 8)),
            var40,
            var20 + 23,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var24), var9)
         );
         this.a(var1, var17, var22, (float)(var19 - 12), (float)(var20 + 14), f_b, var9);
         var27.popMatrix();
         if (var23) {
            this.f_I = com.duelsenjoyer.client.Lang.a("Click to select and preview this sound pack.");
         }

         this.b(var18, var20, var19, var21, var18, var20 - var26, var19, var21 - var26, g(11.0F), var1x -> {
            com.duelsenjoyer.client.module.theme.Theme var2x = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class);
            if (var2x != null) {
               var2x.a(var17);
            }

            a(var17, "on", 1.0F, 1.0F);
         });
      }
   }

   private void g(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      com.duelsenjoyer.client.module.Module var7 = this.f_A;
      int var8 = this.r();
      int var9 = this.f_by + 15;
      boolean var10 = a(var2, var3, var8, var9, var8 + 28, var9 + 28);
      float var11 = this.a((Object)"back", var10);
      this.a(
         var1,
         var8,
         var9,
         var8 + 28,
         var9 + 28,
         g(9.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var11), 0.09F + 0.2F * var11), var6),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_m, var11), 0.04F + 0.1F * var11), var6)
      );
      this.d(var1, var8, var9, var8 + 28, var9 + 28, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var11), 0.08F + 0.35F * var11), var6));
      this.a(var1, "back", var8 + 7 - 2.0F * var11, var9 + 7, 14.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var11), var6));
      this.a(var8, var9, var8 + 28, var9 + 28, g(9.0F), var1x -> this.Y());
      int var12 = this.t();
      boolean var13 = var7 instanceof com.duelsenjoyer.client.module.utility.DuelsGui;
      this.e(var1, var13 ? com.duelsenjoyer.client.Lang.a("Menu") : var7.title, var8 + 38, var9 + 2, c(f_i, var6));
      String var14 = var13 ? com.duelsenjoyer.client.Lang.a("Keybind and options of this menu.") : this.a(var7.category);
      int var15 = var8 + 38;
      if (!var13) {
         this.a(var1, d(var7.category), var15, var9 + 18 + 4.408125F - 4.5F, 9.0F, c(f_k, var6));
         var15 += 13;
      }

      this.a(var1, this.b(var14, var12 - var15 - (var13 ? 4 : 44)), var15, var9 + 18, c(f_k, var6));
      if (!var13) {
         this.a(var1, var7, var7.isActive(), var12 - 28, var9 + 7, var4, var6);
         float var16 = var12 - 15;
         float var17 = var9 + 14;
         this.a(var12 - 32, var9, var12, var9 + 28, var12 - 31, var9 + 4, var12 + 1, var9 + 24, 10.0F, var4x -> this.a(var7, var16, var17));
      }

      this.a(var1, this.r(), this.s(), this.f_by + 51, 0.09F, var6);
      this.a(this.r(), this.u(), this.s(), this.f_bA - 12);
      this.a(var1, this.o(), var2, var3, var4, var6);
   }

   private void h(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      this.a(this.r(), this.f_by + 54, this.s(), this.f_bA - 12);
      this.n(var1, var2, var3, var4, var6);
   }

   private void a(
      GuiGraphicsExtractor var1,
      Object var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      String var8,
      String var9,
      String var10,
      Runnable var11,
      float var12
   ) {
      int var13 = Math.max(56, this.j(var10) + 24);
      int var14 = var7 - var13 - 6;
      boolean var15 = this.c(var2);
      boolean var16 = a(var3, var4, var5, var6, var14, var6 + 22);
      float var17 = this.a(var1, var2, var5, var6, var14, var6 + 22, g(9.0F), var16, var15, var12);
      this.a(var1, var2, this.g(var8, var14 - var5 - 18), var9, var5 + 9, var6 + 7, var17, c(f_i, var12), c(f_k, var12), var12);
      this.c(var5, var6, var14, var6 + 22, var2x -> this.d(var2));
      boolean var18 = a(var3, var4, var7 - var13, var6, var7, var6 + 22);
      float var19 = this.a(new ClickGuiScreen.I_g("btn", var10), var18);
      this.a(var1, var7 - var13, var6, var7, var6 + 22, var10, var19, var12);
      this.a(var7 - var13, var6, var7, var6 + 22, g(9.0F), var1x -> var11.run());
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, String var6, float var7, float var8) {
      this.a(var1, (var2 + var4) / 2.0F, (var3 + var5) / 2.0F + 2.0F, (var4 - var2) * (0.6F + 0.15F * var7), c(d(f_b, 0.18F + 0.22F * var7), var8));
      int var9 = com.duelsenjoyer.client.theme.ThemeManager.a(j(f_b), -1, 0.12F * var7);
      int var10 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.45F), -1, 0.08F * var7);
      this.a(var1, var2, var3, var4, var5, g(9.0F), c(var9, var8), c(var10, var8));
      float var11 = 1.0F / this.f_J;
      this.c(var1, var2 + g(9.0F) * 0.6F, var3 + var11, (var2 + var4) / 2.0F, var3 + 2.0F * var11, 0.0F, 0, c(d(-1, 0.45F), var8));
      this.c(var1, (var2 + var4) / 2.0F, var3 + var11, var4 - g(9.0F) * 0.6F, var3 + 2.0F * var11, 0.0F, c(d(-1, 0.45F), var8), 0);
      this.d(var1, var2, var3, var4, var5, g(9.0F), c(d(j(f_b), 0.5F), var8));
      float var12 = (var2 + var4) / 2.0F;
      float var13 = (var3 + var5) / 2.0F;
      this.a(var1, var6, var12, var13 + 1.0F, c(d(-16777216, 0.25F), var8), true);
      this.a(var1, var6, var12, var13, c(-1, var8), true);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6, float var7, float var8) {
      if (var6) {
         this.c(var1, var2, var3, var4, var5, g(9.0F), c(d(f_b, 0.22F), var8), c(d(f_m, 0.06F), var8));
      } else {
         this.a(var1, var2, var3, var4, var5, g(9.0F), c(d(-1, 0.045F + 0.04F * var7), var8), c(d(-1, 0.02F + 0.03F * var7), var8));
      }

      this.d(
         var1, var2, var3, var4, var5, g(9.0F), c(d(var6 ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var7), var6 ? 0.5F : 0.07F + 0.12F * var7), var8)
      );
   }

   private static int a(int var0, boolean var1) {
      return (var0 - 8) / 2 + (var1 ? 58 : 80);
   }

   private boolean H() {
      try {
         return com.duelsenjoyer.client.util.EntityUtil.b(1);
      } catch (Throwable var2) {
         return false;
      }
   }

   private static float j(float var0) {
      var0 = c(var0);
      float var1 = 1.70158F;
      float var2 = var0 - 1.0F;
      return 1.0F + (var1 + 1.0F) * var2 * var2 * var2 + var1 * var2 * var2;
   }

   private int a(Object var1, int var2) {
      float[] var3 = this.f_V.get(var1);
      if (var3 == null) {
         var3 = new float[]{0.0F};
         this.f_V.put(var1, var3);
      }

      float var4 = var3[0];
      if (var4 != var2) {
         var4 += (var2 - var4) * this.b(7.0F);
         if (Math.abs(var2 - var4) < 0.5F) {
            var4 = var2;
         }

         var3[0] = var4;
      }

      return Math.round(var4);
   }

   private List<com.duelsenjoyer.client.module.Module> b(List<String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         List<com.duelsenjoyer.client.module.Module> var2 = this.f_dJ.get(var1);
         if (var2 == null) {
            if (this.f_dJ.size() > 256) {
               this.f_dJ.clear();
            }

            var2 = new ArrayList<>();

            for (String var4 : var1) {
               com.duelsenjoyer.client.module.Module var5;
               try {
                  var5 = com.duelsenjoyer.client.module.ModuleManager.a().a(var4);
               } catch (RuntimeException var7) {
                  var5 = null;
               }

               if (var5 != null && !var2.contains(var5)) {
                  var2.add(var5);
               }
            }

            List var8 = List.of(com.duelsenjoyer.client.module.Category.VALUES);
            var2.sort((var1x, var2x) -> {
               int var3 = var8.indexOf(var1x.category) - var8.indexOf(var2x.category);
               return var3 != 0 ? var3 : var1x.name.compareTo(var2x.name);
            });
            this.f_dJ.put(var1, var2);
         }

         return var2;
      } else {
         return List.of();
      }
   }

   private int b(com.duelsenjoyer.client.module.Category var1) {
      int var2 = var1 == com.duelsenjoyer.client.module.Category.COMBAT
         ? -38022
         : (
            var1 == com.duelsenjoyer.client.module.Category.PLAYER
               ? -11870592
               : (
                  var1 == com.duelsenjoyer.client.module.Category.MOVEMENT
                     ? -13058568
                     : (
                        var1 == com.duelsenjoyer.client.module.Category.VISUALS
                           ? -4160260
                           : (var1 == com.duelsenjoyer.client.module.Category.GUI_AND_THEME ? -757066 : (var1 == com.duelsenjoyer.client.module.Category.MISC ? -278748 : f_b))
                     )
               )
         );
      return com.duelsenjoyer.client.theme.ThemeManager.a(var2, f_b, 0.22F);
   }

   private static com.duelsenjoyer.client.module.Category b(List<com.duelsenjoyer.client.module.Module> var0, int var1) {
      int[] var2 = new int[com.duelsenjoyer.client.module.Category.VALUES.length];

      for (com.duelsenjoyer.client.module.Module var4 : var0) {
         for (int var5 = 0; var5 < com.duelsenjoyer.client.module.Category.VALUES.length; var5++) {
            if (com.duelsenjoyer.client.module.Category.VALUES[var5] == var4.category) {
               var2[var5]++;
            }
         }
      }

      int var6 = -1;
      int var7 = -1;

      for (int var8 = 0; var8 < var2.length; var8++) {
         if (var2[var8] != 0) {
            if (var6 < 0 || var2[var8] > var2[var6]) {
               var7 = var6;
               var6 = var8;
            } else if (var7 < 0 || var2[var8] > var2[var7]) {
               var7 = var8;
            }
         }
      }

      byte var9 = (byte)(var1 == 0 ? var6 : var7);
      return var9 < 0 ? null : com.duelsenjoyer.client.module.Category.VALUES[var9];
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, long var8, float var10) {
      float var11 = (var5 - var3) * 0.5F;
      float var12 = Math.max(10.0F, (var4 - var2) * 0.08F);
      float var13 = var4 - var2 - 2.0F * (var6 + 1.0F) - var11 - var12;
      if (!(var13 <= 4.0F) && !(var7 <= 0.01F)) {
         float var14 = (float)(var8 % 2600L) / 1100.0F;
         if (!(var14 >= 1.0F)) {
            float var15 = var14 * var14 * (3.0F - 2.0F * var14);
            float var16 = var2 + var6 + 1.0F + var13 * var15;
            float var17 = Math.min(1.0F, Math.min(var15, 1.0F - var15) * 6.0F);
            int var18 = c(d(-1, Math.min(0.32F, 0.18F * var7) * var17), var10);
            int var19 = var18 & 16777215;
            float var20 = var3 + 1.0F;
            float var21 = var5 - 1.0F;
            float var22 = var12 / 2.0F;
            a(var1, var16 + var11, var20, var16, var21, var16 + var22, var21, var16 + var11 + var22, var20, var19, var19, var18, var18);
            a(var1, var16 + var11 + var22, var20, var16 + var22, var21, var16 + var12, var21, var16 + var11 + var12, var20, var18, var18, var19, var19);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, long var5, int var7) {
      float var8 = (var7 >>> 24) / 255.0F;

      for (int var9 = 0; var9 < 8; var9++) {
         double var10 = var9 / 8.0 * 3.141592653589793 * 2.0 + var5 / 150.0;
         float var12 = (var9 + 1) / 8.0F;
         this.b(
            var1, var2 + (float)Math.cos(var10) * var4, var3 + (float)Math.sin(var10) * var4, 0.55F + 0.75F * var12, d(var7, var8 * (0.12F + 0.88F * var12))
         );
      }
   }

   private float a(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5, float var6) {
      float var7 = this.b(var2) + 10.0F;
      boolean var8 = var5 != 0;
      this.g(var1, var3, var4, var3 + var7, var4 + 12.0F, 6.0F, c(var8 ? d(var5, 0.82F) : d(-16777216, 0.52F), var6));
      this.d(var1, var3, var4, var3 + var7, var4 + 12.0F, 6.0F, c(d(-1, var8 ? 0.25F : 0.12F), var6));
      this.a(var1, var2, Math.round(var3 + 5.0F), Math.round(var4 + 2.0F), c(var8 ? -15068155 : d(-1, 0.92F), var6));
      return var3 + var7;
   }

   private void a(
      GuiGraphicsExtractor var1,
      Object var2,
      String var3,
      String var4,
      String var5,
      String var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      boolean var12,
      boolean var13,
      long var14,
      long var16,
      boolean var18,
      int var19,
      int var20,
      long var21,
      float var23,
      IntConsumer var24
   ) {
      boolean var25 = a(var19, var20, var7, var8, var9, var10) && (!var18 || var20 >= this.f_bu && var20 < this.f_bw);
      float var26 = this.a(new ClickGuiScreen.I_g("hero", var2), var25 && !var13);
      float var27 = this.a(new ClickGuiScreen.I_g("herop", var2), var25 && !var13 && this.H(), 34.0F, 14.0F);
      long var28 = System.currentTimeMillis();
      float var30 = var14 <= 0L ? 1.0F : (float)(var28 - var14) / 1700.0F;
      float var31 = var30 >= 1.0F || var30 < 0.0F ? 0.0F : (var30 < 0.1F ? var30 / 0.1F : (var30 > 0.82F ? (1.0F - var30) / 0.18F : 1.0F));
      float var32 = var16 <= 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(var28 - var16) / 480.0F);
      float var33 = var32 <= 0.0F ? 0.0F : (float)Math.sin((var28 - var16) / 24.0) * 4.0F * var32 * var32;
      float var34 = var10 - var8;
      float var35 = g(Math.min(var34 / 2.0F, 10.0F));
      float var36 = 3.0F;
      float var37 = 1.5F * var26 * (1.0F - var27);
      float var38 = var7 + var33;
      float var39 = var9 + var33;
      float var40 = var8 - var37 + var36 * 0.85F * var27;
      float var41 = var40 + var34;
      float var42 = !var12 && !var13 && var31 <= 0.0F ? 0.5F : 0.0F;
      int var43 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(var11, -11870592, var31), -8749172, var42);
      this.a(
         var1,
         (var38 + var39) / 2.0F,
         var8 + var34 / 2.0F + 4.0F,
         (var9 - var7) * (0.52F + 0.1F * var26),
         c(d(var43, 0.14F + 0.24F * var26 + 0.35F * var31), var23 * (1.0F - var42))
      );
      this.g(var1, var38, var8 + var36, var39, var10 + var36, var35, c(com.duelsenjoyer.client.theme.ThemeManager.a(var43, -16777216, 0.55F), var23));
      int var44 = com.duelsenjoyer.client.theme.ThemeManager.a(j(var43), -1, 0.1F * var26);
      int var45 = com.duelsenjoyer.client.theme.ThemeManager.a(
         com.duelsenjoyer.client.theme.ThemeManager.a(var43, !(var31 > 0.0F) && !(var42 > 0.0F) ? f_m : var43, 0.45F), -16777216, 0.08F
      );
      this.a(var1, var38, var40, var39, var41, var35, c(var44, var23), c(var45, var23));
      float var46 = 1.0F / this.f_J;
      this.c(var1, var38 + var35 * 0.6F, var40 + var46, (var38 + var39) / 2.0F, var40 + 2.0F * var46, 0.0F, 0, c(d(-1, 0.5F), var23));
      this.c(var1, (var38 + var39) / 2.0F, var40 + var46, var39 - var35 * 0.6F, var40 + 2.0F * var46, 0.0F, c(d(-1, 0.5F), var23), 0);
      this.d(var1, var38, var40, var39, var41, var35, c(d(j(var43), 0.55F), var23));
      if (var26 > 0.02F && !var13 && var31 <= 0.0F && var42 <= 0.0F) {
         this.a(var1, var38, var40, var39, var41, var35, 1.4F * var26, var21, var23);
      }

      float var47 = (var38 + var39) / 2.0F;
      float var48 = (var40 + var41) / 2.0F;
      if (var13) {
         float var49 = this.a(var5, true);
         float var50 = var47 - (var49 + 15.0F) / 2.0F;
         this.a(var1, var50 + 5.0F, var48, 4.5F, var21, c(d(-1, 0.95F), var23));
         this.a(var1, var5, var50 + 15.0F + var49 / 2.0F, var48, c(-1, var23), true);
         float var51 = var38 + var35;
         float var52 = var39 - var35;
         float var53 = (var52 - var51) * 0.32F;
         float var54 = (float)(var21 % 1300L) / 1300.0F;
         float var55 = var51 + (var52 - var51 - var53) * (0.5F - 0.5F * (float)Math.cos(var54 * 3.141592653589793 * 2.0));
         this.g(var1, var51, var41 - 4.5F, var52, var41 - 3.0F, 0.75F, c(d(-1, 0.18F), var23));
         this.g(var1, var55, var41 - 4.5F, var55 + var53, var41 - 3.0F, 0.75F, c(d(-1, 0.9F), var23));
      } else if (var31 > 0.0F) {
         float var56 = var30 < 0.25F ? j(var30 / 0.25F) : 1.0F;
         if (var30 < 0.6F) {
            float var58 = var30 / 0.6F;
            this.a(var1, var47, var48, var34 * 0.5F + 26.0F * e(var58), 1.4F * (1.0F - var58) + 0.3F, c(d(-11870592, 0.7F * (1.0F - var58)), var23));
         }

         float var59 = this.a(var6, true);
         float var61 = var47 - (var59 + 16.0F) / 2.0F;
         this.b(var1, "check", var61 + 5.5F, var48, 11.0F, Math.max(0.0F, var56), c(d(-1, var31), var23));
         this.a(var1, var6, var61 + 16.0F + var59 / 2.0F, var48, c(d(-1, var31), var23), true);
      } else {
         float var57 = this.a(var4, true);
         float var60 = var3 == null ? 0.0F : 10.0F;
         float var62 = var3 == null ? 0.0F : var60 + 6.0F;
         float var63 = var47 - (var57 + var62) / 2.0F;
         if (var3 != null) {
            this.b(var1, var3, var63 + var60 / 2.0F + 1.5F * var26, var48, var60, 1.0F + 0.08F * var26, c(-1, var23));
         }

         this.a(var1, var4, var63 + var62 + var57 / 2.0F, var48 + 1.0F, c(d(-16777216, 0.28F), var23), true);
         this.a(var1, var4, var63 + var62 + var57 / 2.0F, var48, c(-1, var23 * (1.0F - 0.25F * var42)), true);
      }

      if (!var13 && var24 != null) {
         if (var18) {
            this.b(var7, var8, var9, var10 + 3, var38, var40, var39, var41, var35, var24);
         } else {
            this.a(var7, var8, var9, var10 + 3, var38, var40, var39, var41, var35, var24);
         }
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      ClickGuiScreen.I_d var2,
      List<com.duelsenjoyer.client.module.Module> var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      long var12,
      float var14
   ) {
      float var15 = (var4 + var6) / 2.0F;
      float var16 = (var5 + var7) / 2.0F;
      float var17 = Math.max(-1.0F, Math.min(1.0F, (var10 - var15) / Math.max(1.0F, (var6 - var4) / 2.0F))) * 2.5F * var9;
      float var18 = Math.max(-1.0F, Math.min(1.0F, (var11 - var16) / Math.max(1.0F, (var7 - var5) / 2.0F))) * 1.5F * var9;
      float var19 = 1.0F + 0.03F * var9;
      Matrix3x2fStack var20 = var1.pose();
      var20.pushMatrix();
      var20.translate(var15 + var17, var16 + var18);
      var20.scale(var19, var19);
      var20.translate(-var15, -var16);
      if (var2.m_o() != null) {
         this.a(var1, var2.m_o(), var2.c(), var4, var5, var6, var7, var9, var8, var14);
      } else if (var2.m_b()) {
         this.a(var1, var2.c(), var4, var5, var6, var7, var8, var9, var14);
      } else {
         this.a(var1, var3, var4, var5, var6, var7, var8, var9, var12, var14);
      }

      var20.popMatrix();
      if (var9 > 0.02F) {
         this.a(var1, var4, var5, var6, var7, var8, var9, var12, var14);
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      List<com.duelsenjoyer.client.module.Module> var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      long var9,
      float var11
   ) {
      com.duelsenjoyer.client.module.Category var12 = b(var2, 0);
      com.duelsenjoyer.client.module.Category var13 = b(var2, 1);
      int var14 = var12 == null ? f_b : this.b(var12);
      int var15 = var13 == null ? f_m : this.b(var13);
      float var16 = var5 - var3;
      float var17 = var6 - var4;
      this.a(
         var1,
         var3,
         var4,
         var5,
         var6,
         var7,
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var14, -16777216, 0.45F), 0.9F), var11),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, -16777216, 0.7F), 0.9F), var11)
      );
      float var18 = (var3 + var5) / 2.0F;
      float var19 = (var4 + var6) / 2.0F;
      this.a(var1, var18, var19, var17 * 0.75F, c(d(var14, 0.3F + 0.1F * var8), var11));
      if (var2.isEmpty()) {
         this.b(var1, "cube", var18, var19, Math.min(24.0F, var17 * 0.4F), 1.0F + 0.06F * var8, c(d(-1, 0.6F), var11));
      } else {
         int var20 = Math.min(var2.size(), 9);
         float var21 = var16 * 0.34F;
         float var22 = var17 * 0.3F;
         float var23 = Math.min(11.0F, var17 * 0.13F);

         for (int var24 = 1; var24 < var20; var24++) {
            double var25 = (double)(var24 - 1) / (var20 - 1) * 3.141592653589793 * 2.0 + var9 / 9000.0;
            float var27 = (float)Math.sin(var9 / 820.0 + var24 * 1.7) * 1.2F;
            float var28 = var18 + (float)Math.cos(var25) * var21;
            float var29 = var19 + (float)Math.sin(var25) * var22 + var27;
            int var30 = this.b(((com.duelsenjoyer.client.module.Module)var2.get(var24)).category);
            this.b(var1, var28, var29, var23 * 0.95F, c(d(-16777216, 0.32F), var11));
            this.b(var1, var28, var29, var23 * 0.85F, c(d(var30, 0.3F), var11));
            this.b(var1, a((com.duelsenjoyer.client.module.Module)var2.get(var24)), var28, var29, var23, 1.0F, c(d(j(var30), 0.95F), var11));
         }

         float var31 = Math.min(26.0F, var17 * 0.3F);
         this.a(var1, var18, var19, var31 * 1.4F, c(d(var14, 0.45F), var11));
         this.b(var1, var18, var19, var31 * 0.95F, c(d(-16777216, 0.35F), var11));
         this.a(var1, var18, var19, var31 * 0.95F, 1.0F, c(d(j(var14), 0.45F), var11));
         this.b(var1, a((com.duelsenjoyer.client.module.Module)var2.get(0)), var18, var19, var31, 1.0F + 0.06F * var8, c(-1, var11));
      }

      this.d(var1, var3, var4, var5, var6, var7, c(d(-1, 0.07F + 0.06F * var8), var11));
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      int var10 = var2.hashCode();
      float var11 = (var10 & 65535) / 65535.0F;
      int var12 = 0xFF000000 | Color.HSBtoRGB(var11, 0.45F, 0.55F);
      this.a(
         var1,
         var3,
         var4,
         var5,
         var6,
         var7,
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var12, -15724008, 0.55F), 0.95F), var9),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var12, -16316404, 0.8F), 0.95F), var9)
      );
      this.a(var1, (var3 + var5) / 2.0F, (var4 + var6) / 2.0F, (var6 - var4) * 0.7F, c(d(var12, 0.35F), var9));
      float var13 = var6 - var4;
      float var14 = Math.min(var13 * 0.36F, (var5 - var3 - 40.0F) / 4.0F - 8.0F);
      float var15 = 8.0F;
      float var16 = var14 * 4.0F + var15 * 3.0F;
      float var17 = (var3 + var5) / 2.0F - var16 / 2.0F;
      float var18 = (var4 + var6) / 2.0F - var14 / 2.0F;

      for (int var19 = 0; var19 < 4; var19++) {
         float var20 = var17 + var19 * (var14 + var15);
         this.g(var1, var20 - 2.0F, var18 - 2.0F, var20 + var14 + 2.0F, var18 + var14 + 2.0F, 3.0F, c(d(-1, 0.07F), var9));
         float var21 = var14 / 3.0F;

         for (int var22 = 0; var22 < 9; var22++) {
            int var23 = var10 * 31 + var19 * 977 + var22 * 131;
            var23 ^= var23 >>> 13;
            float var24 = var11 + ((var23 & 63) - 32) / 640.0F;
            float var25 = 0.35F + (var23 >>> 6 & 63) / 120.0F;
            int var26 = 0xFF000000 | Color.HSBtoRGB(var24, 0.5F, Math.min(1.0F, var25));
            float var27 = var20 + var22 % 3 * var21;
            float var28 = var18 + var22 / 3 * var21;
            this.g(var1, var27, var28, var27 + var21, var28 + var21, 0.0F, c(var26, var9));
         }
      }

      this.d(var1, var3, var4, var5, var6, var7, c(d(-1, 0.07F + 0.06F * var8), var9));
   }

   private void a(GuiGraphicsExtractor var1, List<com.duelsenjoyer.client.module.Module> var2, float var3, float var4, float var5, float var6, float var7) {
      int[] var8 = new int[com.duelsenjoyer.client.module.Category.VALUES.length];

      for (com.duelsenjoyer.client.module.Module var10 : var2) {
         for (int var11 = 0; var11 < var8.length; var11++) {
            if (com.duelsenjoyer.client.module.Category.VALUES[var11] == var10.category) {
               var8[var11]++;
            }
         }
      }

      this.g(var1, var3, var4, var5, var4 + var6, var6 / 2.0F, c(d(-1, 0.06F), var7));
      float var13 = var3;
      float var14 = var5 - var3;

      for (int var15 = 0; var15 < var8.length; var15++) {
         if (var8[var15] != 0) {
            float var12 = var14 * var8[var15] / var2.size();
            this.g(
               var1,
               var13,
               var4,
               Math.max(var13 + var6, var13 + var12 - 1.0F),
               var4 + var6,
               var6 / 2.0F,
               c(d(this.b(com.duelsenjoyer.client.module.Category.VALUES[var15]), 0.9F), var7)
            );
            var13 += var12;
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, List<com.duelsenjoyer.client.module.Module> var2, int var3, int var4, int var5, int var6, float var7, float var8) {
      byte var9 = 3;
      int var10 = Math.max(1, (var5 - var3 + var9) / (var6 + var9));
      boolean var11 = var2.size() > var10;
      int var12 = var11 ? Math.max(0, var10 - 2) : var2.size();
      int var13 = var3;

      for (int var14 = 0; var14 < var12; var14++) {
         com.duelsenjoyer.client.module.Module var15 = (com.duelsenjoyer.client.module.Module)var2.get(var14);
         int var16 = this.b(var15.category);
         this.g(var1, var13, var4, var13 + var6, var4 + var6, g(4.0F), c(d(var16, 0.16F + 0.08F * var7), var8));
         this.d(var1, var13, var4, var13 + var6, var4 + var6, g(4.0F), c(d(var16, 0.3F), var8));
         this.b(var1, a(var15), var13 + var6 / 2.0F, var4 + var6 / 2.0F, var6 * 0.62F, 1.0F, c(j(var16), var8));
         var13 += var6 + var9;
      }

      if (var11) {
         String var17 = "+" + (var2.size() - var12);
         int var18 = Math.max(var6, this.b(var17) + 6);
         this.g(var1, var13, var4, var13 + var18, var4 + var6, g(4.0F), c(d(-1, 0.07F), var8));
         this.a(var1, var17, var13 + var18 / 2.0F, var4 + var6 / 2.0F, c(f_j, var8), false);
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, boolean var3, float var4, float var5, float var6, float var7, float var8, long var9, float var11) {
      Long var12 = this.f_aU.get(new ClickGuiScreen.I_g("like", var2));
      float var13 = var12 == null ? 0.0F : a(var12.longValue(), var9);
      float var14 = var12 == null ? 1.0F : (float)(var9 - var12) / com.duelsenjoyer.client.theme.ThemeManager.a(520.0F);
      if (var3 && var14 < 1.0F) {
         float var15 = e(var14);
         this.a(var1, var4, var5, var6 * (0.55F + 0.9F * var15), 1.2F * (1.0F - var15) + 0.3F, c(d(-41862, 0.65F * (1.0F - var14)), var11));
      }

      float var16 = 1.0F + 0.45F * var13 + 0.06F * var7;
      if (var8 < 0.99F) {
         this.b(
            var1,
            "heart",
            var4,
            var5,
            var6,
            var16,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var7), -41862, var8), var11 * (1.0F - var8))
         );
      }

      if (var8 > 0.01F) {
         this.b(var1, "heart-fill", var4, var5, var6, var16 * (0.7F + 0.3F * var8), c(com.duelsenjoyer.client.theme.ThemeManager.a(-41862, -1, 0.08F * var7), var11 * var8));
      }
   }

   private int a(GuiGraphicsExtractor var1, ClickGuiScreen.I_d var2, int var3, int var4, int var5, int var6, long var7, float var9, Runnable var10) {
      String var11 = var2.m_a();
      String var12 = o(this.a(new ClickGuiScreen.I_g("cl", var11), var2.k()));
      int var13 = 13 + this.b(var12);
      boolean var14 = var10 != null && a(var5, var6, var3 - 3, var4 - 4, var3 + var13 + 3, var4 + 12);
      float var15 = this.a(new ClickGuiScreen.I_g("likeh", var11), var14);
      float var16 = this.a(new ClickGuiScreen.I_g("liked", var11), var2.m_n());
      if (var16 > 0.01F) {
         this.a(var1, var3 + 4.5F, var4 + 4.0F, 8.0F, c(d(-41862, 0.35F * var16), var9));
      }

      float var17 = var4 + 4.408125F;
      this.a(var1, var11, var2.m_n(), var3 + 4.5F, var17, 9.0F, var15, var16, var7, var9);
      this.a(var1, var12, var3 + 13, var4, c(var16 > 0.5F ? -19519 : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var15), var9));
      if (var10 != null) {
         this.b(var3 - 3, var4 - 4, var3 + var13 + 3, var4 + 12, var3 - 3, var4 - 4, var3 + var13 + 3, var4 + 12, 6.0F, var6x -> {
            boolean var7x = var2.m_n();
            var10.run();
            this.f_aU.put(new ClickGuiScreen.I_g("like", var11), Util.getMillis());
            if (!var7x) {
               this.c(var3 + 4.5F, var17);
            }

            a(var7x ? "off" : "on", 1.15F, 0.9F);
         });
      }

      return var3 + var13 + 10;
   }

   private int b(GuiGraphicsExtractor var1, ClickGuiScreen.I_d var2, int var3, int var4, int var5, int var6, long var7, float var9, Runnable var10) {
      String var11 = var2.m_a();
      String var12 = o(this.a(new ClickGuiScreen.I_g("cl", var11), var2.k()));
      float var13 = this.a(var12, true);
      float var14 = 15.0F + var13;
      int var15 = Math.round(var14 + 24.0F);
      byte var16 = 24;
      boolean var17 = a(var5, var6, var3, var4, var3 + var15, var4 + var16) && var6 >= this.f_bu && var6 < this.f_bw;
      float var18 = this.a(new ClickGuiScreen.I_g("likepill", var11), var17);
      float var19 = this.a(new ClickGuiScreen.I_g("liked", var11), var2.m_n());
      float var20 = var3 + (var15 - var14) / 2.0F;
      float var21 = this.d(var20 + 5.0F);
      float var22 = var4 + var16 / 2.0F;
      if (var19 > 0.01F) {
         this.a(var1, var3 + var15 / 2.0F, var22 + 1.0F, var15 * 0.7F, c(d(-41862, 0.25F * var19), var9));
      }

      this.a(
         var1,
         var3,
         var4,
         var3 + var15,
         var4 + var16,
         g(12.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, -41862, Math.max(var19, var18 * 0.5F)), 0.07F + 0.18F * var19 + 0.05F * var18), var9),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, -41862, var19), 0.03F + 0.1F * var19), var9)
      );
      this.d(
         var1,
         var3,
         var4,
         var3 + var15,
         var4 + var16,
         g(12.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, -41862, Math.max(var19, var18)), 0.1F + 0.35F * Math.max(var19, var18)), var9)
      );
      this.a(var1, var11, var2.m_n(), var21, var22, 10.0F, var18, var19, var7, var9);
      this.a(var1, var12, var20 + 15.0F + var13 / 2.0F, var22, c(var19 > 0.5F ? -11814 : f_i, var9), true);
      this.b(var3, var4, var3 + var15, var4 + var16, var3, var4, var3 + var15, var4 + var16, g(12.0F), var6x -> {
         boolean var7x = var2.m_n();
         var10.run();
         this.f_aU.put(new ClickGuiScreen.I_g("like", var11), Util.getMillis());
         if (!var7x) {
            this.c(var21, var22);
         }

         a(var7x ? "off" : "on", 1.15F, 0.9F);
      });
      return var3 + var15;
   }

   private void a(
      GuiGraphicsExtractor var1,
      ClickGuiScreen.I_d var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      long var9,
      float var11,
      boolean var12,
      Runnable var13,
      Runnable var14
   ) {
      String var15 = var2.m_a();
      boolean var16 = a(var7, var8, var3, var4, var5, var6) && (var12 || var8 >= this.f_bu && var8 < this.f_bw);
      float var17 = this.a(new ClickGuiScreen.I_g("icard", var15 + (var12 ? "#live" : "")), var16);
      float var18 = 2.0F * var17;
      float var19 = var4 - var18;
      float var20 = var6 - var18;
      float var21 = g(11.0F);
      List var22 = var2.m_b() ? List.of() : this.b(var2.t());
      com.duelsenjoyer.client.module.Category var23 = b(var22, 0);
      int var24 = var23 == null ? f_b : this.b(var23);
      this.a(var1, (var3 + var5) / 2.0F, var19 + (var6 - var4) * 0.35F, (var5 - var3) * 0.55F, c(d(var24, 0.04F + 0.1F * var17), var11));
      this.a(var1, var3, var19, var5, var20, var21, var17, var11);
      this.a(var1, var3, var19, var5, var20, var21, c(d(-1, 0.06F + 0.035F * var17), var11), c(d(-1, 0.025F + 0.025F * var17), var11));
      this.d(var1, var3, var19, var5, var20, var21, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var17), 0.08F + 0.26F * var17), var11));
      float var25 = var3 + 4;
      float var26 = var19 + 4.0F;
      float var27 = var5 - 4;
      float var28 = var26 + (var5 - var3 - 8) / 2;
      this.a(var1, var2, var22, var25, var26, var27, var28, g(8.0F), var17, var7, var8, var9, var11);
      float var29 = var25 + 5.0F;
      if (var2.m_b() && var2.q() > 0) {
         var29 = this.a(var1, l(var2.q()), var29, var28 - 17.0F, 0, var11) + 4.0F;
      }

      for (int var30 = 0; var30 < var2.m_f().size() && var30 < 2; var30++) {
         String var31 = "#" + var2.m_f().get(var30);
         if (var29 + this.b(var31) + 10.0F > var27 - 6.0F) {
            break;
         }

         var29 = this.a(var1, var31, var29, var28 - 17.0F, 0, var11) + 4.0F;
      }

      if (var2.m_j()) {
         this.b(var1, var27 - 11.0F, var26 + 11.0F, 7.5F, c(d(-16777216, 0.55F), var11));
         this.b(var1, "lock", var27 - 11.0F, var26 + 11.0F, 8.0F, 1.0F, c(-1, var11));
      }

      if (!var2.h()) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("Private"), var25 + 5.0F, var26 + 5.0F, -278748, var11);
      }

      if (var2.i()) {
         this.c(var1, var3, var19, var5, var20, var21, var17, var11);
         if (var2.h()) {
            this.a(var1, "Media", var25 + 5.0F, var26 + 5.0F, -16051, var11);
         }
      }

      int var37 = Math.round(var28) + 6;
      String var38 = var2.d() != null && !var2.d().isBlank() ? var2.d() : com.duelsenjoyer.client.Lang.a("Untitled");
      this.c(var1, this.b(var38, var5 - var3 - 14), var3 + 7, var37, c(var2.d() != null && !var2.d().isBlank() ? f_i : f_k, var11));
      String var32 = var2.m_g() != null ? var2.m_g() : com.duelsenjoyer.client.Lang.a("Anonymous");
      String var33 = var12 ? com.duelsenjoyer.client.Lang.a("now") : c(var2.m_p());
      this.a(var1, var2.m_g() != null ? "user" : "ghost", var3 + 7, var37 + 12 + 0.5F, 8.0F, c(f_k, var11));
      this.a(var1, this.b(var32, var5 - var3 - 30 - this.b(var33)), var3 + 18, var37 + 13, c(var2.m_g() != null ? f_j : f_k, var11));
      this.b(var1, var33, var5 - 7, var37 + 13, c(d(f_k, 0.8F), var11));
      int var34 = var37 + 28;
      if (!var2.m_b()) {
         if (!var22.isEmpty()) {
            this.a(var1, var22, var3 + 7, var37 + 26, var5 - 7, 3.0F, var11);
            this.a(var1, var22, var3 + 7, var37 + 33, var5 - 7, 13, var17, var11);
         } else {
            this.a(
               var1,
               this.b(
                  var2.t() != null && !var2.t().isEmpty()
                     ? com.duelsenjoyer.client.Lang.a("Modules of another version")
                     : com.duelsenjoyer.client.Lang.a("Module list not available"),
                  var5 - var3 - 14
               ),
               var3 + 7,
               var37 + 33,
               c(d(f_k, 0.7F), var11)
            );
         }

         var34 = var37 + 52;
      }

      if (!var12 && var13 != null) {
         this.b(var3, var4, var5, var6, var3, var19, var5, var20, var21, var1x -> var13.run());
      }

      int var35 = this.a(var1, var2, var3 + 7, var34, var7, var8, var9, var11, var12 ? null : var14);
      var35 = this.a(var1, "eye", o(this.a(new ClickGuiScreen.I_g("cv", var15), var2.l())), var35, var34, f_k, var11);
      var35 = this.a(var1, "download", o(this.a(new ClickGuiScreen.I_g("cu", var15), var2.m_m())), var35, var34, f_k, var11);
      if (var2.m_b()) {
         String var36 = var2.m_s() > 0 ? com.duelsenjoyer.client.Lang.a("%d textures", var2.m_s()) : m(var2.r());
         if (!var36.isEmpty() && var35 + 11 + this.b(var36) < var5 - 4) {
            this.a(var1, var2.m_s() > 0 ? "grid" : "archive", var36, var35, var34, f_k, var11);
         }
      }

      if (var16 && !var12) {
         this.f_I = var2.m_e() != null && !var2.m_e().isEmpty()
            ? this.b(var2.m_e().replace('\n', ' '), 400)
            : com.duelsenjoyer.client.Lang.a("Click for details");
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6, int var7, long var8, float var10) {
      float var11 = 0.5F + 0.5F * (float)Math.sin(var8 / 320.0 - var7 * 0.7);
      float var12 = g(11.0F);
      this.a(var1, var2, var3, var4, var5, var12, c(d(-1, 0.04F + 0.025F * var11), var10), c(d(-1, 0.018F + 0.012F * var11), var10));
      int var13 = (var4 - var2 - 8) / 2;
      this.g(var1, var2 + 4, var3 + 4, var4 - 4, var3 + 4 + var13, g(8.0F), c(d(-1, 0.035F + 0.03F * var11), var10));
      int var14 = var3 + 4 + var13 + 8;
      this.g(var1, var2 + 7, var14, var2 + 7 + (var4 - var2) / 2, var14 + 7, 3.5F, c(d(-1, 0.06F + 0.03F * var11), var10));
      this.g(var1, var2 + 7, var14 + 13, var2 + 7 + (var4 - var2) / 3, var14 + 19, 3.0F, c(d(-1, 0.04F + 0.03F * var11), var10));
      if (!var6) {
         for (int var15 = 0; var15 < 6; var15++) {
            float var16 = var2 + 7 + var15 * 16;
            this.g(var1, var16, var14 + 27, var16 + 13.0F, var14 + 40, g(4.0F), c(d(-1, 0.035F + 0.02F * var11), var10));
         }
      }

      this.a(var1, var2, var3, var4, var5, var12, 0.55F, var8 + var7 * 180L, var10);
   }

   private <T> void a(
      GuiGraphicsExtractor var1,
      List<T> var2,
      Function<T, ClickGuiScreen.I_d> var3,
      boolean var4,
      boolean var5,
      boolean var6,
      String var7,
      Runnable var8,
      boolean var9,
      boolean var10,
      Runnable var11,
      String var12,
      String var13,
      Runnable var14,
      String var15,
      Consumer<T> var16,
      Consumer<T> var17,
      int var18,
      int var19,
      int var20,
      long var21,
      float var23
   ) {
      int var24 = var2.size();
      int var25 = this.r();
      int var26 = this.s();
      this.a(var25, var18, var26, this.f_bA - 24);
      int var27 = var26 - var25 >= 320 ? 2 : 1;
      int var28 = (var26 - var25 - 8 * (var27 - 1)) / var27;
      int var29 = a(var28, var4);
      int var30 = (var24 + var27 - 1) / var27;
      boolean var31 = var9 || var10;
      int var32 = var30 * (var29 + 8) + (var31 ? 26 : 0);
      this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var32)));
      this.E();
      if (var24 != 0) {
         e(var1).enableScissor(var25 - 4, this.f_bu, var26 + 4, this.f_bw);
         int var41 = 0;

         for (int var43 = 0; var43 < var24; var43++) {
            int var45 = var25 + var43 % var27 * (var28 + 8);
            int var36 = this.f_bu + var43 / var27 * (var29 + 8) - Math.round(this.f_v);
            if (var36 + var29 >= this.f_bu - 4 && var36 <= this.f_bw + 4) {
               T var37 = var2.get(var43);
               ClickGuiScreen.I_d var38 = (ClickGuiScreen.I_d)var3.apply(var37);
               float var39 = var23 * this.a(var1, var41++, var21);
               this.a(var1, var38, var45, var36, var45 + var28, var36 + var29, var19, var20, var21, var39, false, () -> {
                  var16.accept(var37);
                  a("tab", 1.08F, 0.95F);
               }, () -> var17.accept(var37));
               var1.pose().popMatrix();
            }
         }

         if (var31) {
            int var44 = this.f_bu + var30 * (var29 + 8) - Math.round(this.f_v) + 8;
            this.a(var1, (var25 + var26) / 2.0F, var44 + 4.0F, var21, var23);
            if (this.w(var32) - this.f_v < 80.0F) {
               var11.run();
            }
         }

         e(var1).disableScissor();
         this.a(var1, var32, var23);
         this.b(var1, var32, var23);
         if (var5) {
            this.a(var1, var26 - 10, this.u() - 11, 4.0F, var21, c(j(f_b), var23));
         }
      } else {
         if (var5 || !var6) {
            e(var1).enableScissor(var25 - 4, this.f_bu, var26 + 4, this.f_bw);

            for (int var40 = 0; var40 < var27 * 2; var40++) {
               int var42 = var25 + var40 % var27 * (var28 + 8);
               int var35 = this.f_bu + var40 / var27 * (var29 + 8);
               this.a(var1, var42, var35, var42 + var28, var35 + var29, var4, var40, var21, var23);
            }

            e(var1).disableScissor();
         } else if (var7 != null) {
            this.a(var1, var7, var8, var19, var20, var21, var23);
         } else {
            this.a(var1, var12, var13, var21, var23);
            if (var14 != null) {
               int var33 = (var25 + var26) / 2;
               int var34 = Math.max(150, this.j(var15) + 50);
               this.a(
                  var1,
                  "emptycta" + var4,
                  var4 ? "palette" : "send",
                  var15,
                  "",
                  "",
                  var33 - var34 / 2,
                  this.f_bu + 68,
                  var33 + var34 / 2,
                  this.f_bu + 94,
                  f_b,
                  true,
                  false,
                  0L,
                  0L,
                  false,
                  var19,
                  var20,
                  var21,
                  var23 * this.b(1, var21),
                  var1x -> {
                     var14.run();
                     a("tab", 1.08F, 0.95F);
                  }
               );
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, String[] var3, String[] var4, int[] var5, String[] var6, int var7, int var8, int var9, float var10) {
      int var11 = var3.length;
      byte var12 = 6;
      float var13 = (float)(var9 - var7 - var12 * (var11 - 1)) / var11;

      for (int var14 = 0; var14 < var11; var14++) {
         float var15 = var7 + var14 * (var13 + var12);
         int var16 = var14 == 0 ? -41862 : f_b;
         this.a(var1, var15, var8, var15 + var13, var8 + 38, g(10.0F), c(d(-1, 0.06F), var10), c(d(-1, 0.025F), var10));
         this.d(var1, var15, var8, var15 + var13, var8 + 38, g(10.0F), c(d(-1, 0.075F), var10));
         this.a(var1, var15 + 14.0F, var8 + 19.0F, 12.0F, c(d(var16, 0.18F), var10));
         this.b(var1, var15 + 14.0F, var8 + 19.0F, 8.5F, c(d(var16, 0.18F), var10));
         this.b(var1, var3[var14], var15 + 14.0F, var8 + 19.0F, 9.0F, 1.0F, c(j(var16), var10));
         String var17 = var6 != null && var6[var14] != null ? var6[var14] : o(this.a(new ClickGuiScreen.I_g("tile" + var14, var2), var5[var14]));
         int var18 = Math.round(var15 + 27.0F);
         int var19 = Math.round(var13 - 30.0F);
         this.c(var1, this.b(var17, var19), var18, var8 + 9, c(f_i, var10));
         this.a(var1, this.b(var4[var14], var19), var18, var8 + 22, c(f_k, var10));
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      ClickGuiScreen.I_d var2,
      boolean var3,
      boolean var4,
      boolean var5,
      long var6,
      long var8,
      Boolean var10,
      int var11,
      StringSetting var12,
      boolean var13,
      int var14,
      int var15,
      long var16,
      float var18,
      Runnable var19,
      Runnable var20,
      Runnable var21,
      Runnable var22,
      Runnable var23,
      Runnable var24,
      Consumer<String> var25
   ) {
      String var26 = var2.m_a();
      String var27 = var2.m_g() != null ? com.duelsenjoyer.client.Lang.a("by %s", var2.m_g()) : com.duelsenjoyer.client.Lang.a("by Anonymous");
      this.a(var1, var2.d(), var27 + "  ·  " + c(var2.m_p()), this.t(), var14, var15, var18, var19);
      int var28 = this.r();
      int var29 = this.s();
      this.a(var28, this.u() - 4, var29, this.f_bA - 24);
      int var30 = var29 - var28;
      List var31 = var2.m_b() ? List.of() : this.b(var2.t());
      int var32 = Math.min(var30 / 2, 190);
      int var33 = var32 * 2;
      List<String> var34 = this.d(var2.m_e() != null && !var2.m_e().isEmpty() ? var2.m_e() : com.duelsenjoyer.client.Lang.a("No description."), var30 - 16);
      boolean var35 = var2.m_j() && !var3;
      int var36 = var30 >= 300 ? 3 : 2;
      int var37 = (var31.size() + var36 - 1) / var36;
      int var38 = var32
         + 10
         + 32
         + 46
         + (var2.m_f().isEmpty() ? 0 : 22)
         + (var31.isEmpty() ? 0 : 18 + var37 * 22 + 6)
         + 16
         + var34.size() * 11
         + 14
         + (var35 ? 40 : 0)
         + 36
         + 16
         + (var3 ? 32 : 0);
      this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var38)));
      this.E();
      e(var1).enableScissor(var28 - 4, this.f_bu, var29 + 4, this.f_bw);
      int var39 = this.f_bu - Math.round(this.f_v);
      float var40 = this.b(0, var16);
      float var41 = var18 * var40;
      int var42 = var28 + (var30 - var33) / 2;
      boolean var43 = a(var14, var15, var42, var39, var42 + var33, var39 + var32) && var15 >= this.f_bu && var15 < this.f_bw;
      float var44 = this.a(new ClickGuiScreen.I_g("dhero", var26), var43);
      com.duelsenjoyer.client.module.Category var45 = b(var31, 0);
      int var46 = var45 == null ? f_b : this.b(var45);
      this.a(var1, (var28 + var29) / 2.0F, var39 + var32 / 2.0F + 8.0F, var33 * 0.62F, c(d(var46, 0.12F + 0.06F * var44), var41));
      float var47 = (1.0F - var40) * 6.0F;
      float var48 = var39 + var47;
      float var49 = var39 + var32 + var47;
      this.a(var1, var42, var48, var42 + var33, var49, g(12.0F), 0.6F + 0.4F * var44, var41);
      this.a(var1, var2, var31, var42, var48, var42 + var33, var49, g(12.0F), var44, var14, var15, var16, var41);
      float var50 = var42 + 8.0F;
      if (var2.m_b() && var2.q() > 0) {
         var50 = this.a(var1, l(var2.q()), var50, var49 - 20.0F, 0, var41) + 4.0F;
      }

      if (var2.m_b() && var2.m_s() > 0) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("%d textures", var2.m_s()), var50, var49 - 20.0F, 0, var41);
      }

      if (var2.m_j()) {
         this.b(var1, var42 + var33 - 13, var48 + 13.0F, 9.0F, c(d(-16777216, 0.55F), var41));
         this.b(var1, "lock", var42 + var33 - 13, var48 + 13.0F, 9.0F, 1.0F, c(-1, var41));
      }

      if (!var2.h()) {
         this.a(var1, com.duelsenjoyer.client.Lang.a("Private"), var42 + 8.0F, var48 + 8.0F, -278748, var41);
      }

      var39 += var32 + 10;
      float var51 = var18 * this.b(1, var16);
      int var52 = this.b(var1, var2, var28, var39, var14, var15, var16, var51, var20);
      if (var2.m_g() != null) {
         boolean var53 = Boolean.TRUE.equals(var10);
         String var54 = (var53 ? com.duelsenjoyer.client.Lang.a("Following") : com.duelsenjoyer.client.Lang.a("Follow"))
            + "  ·  "
            + o(this.a(new ClickGuiScreen.I_g("fol", var2.m_g()), var11));
         int var55 = this.j(var54) + 30;
         this.a(
            var1,
            "hubfollow" + var26,
            var53 ? "check" : "plus",
            var54,
            var52 + 6,
            var39,
            var52 + 6 + var55,
            var39 + 24,
            var53 ? -11870592 : f_b,
            var14,
            var15,
            var51,
            var2x -> {
               var21.run();
               a(var53 ? "off" : "on");
            }
         );
      }

      if (var4) {
         this.a(var1, var29 - 10, var39 + 12.0F, 4.0F, var16, c(j(f_b), var51));
      }

      var39 += 32;
      String[] var73 = new String[]{"heart", "eye", "download", var2.m_b() ? (var2.m_s() > 0 ? "grid" : "archive") : "cube"};
      String[] var74 = new String[]{
         com.duelsenjoyer.client.Lang.a("Likes"),
         com.duelsenjoyer.client.Lang.a("Views"),
         com.duelsenjoyer.client.Lang.a("Downloads"),
         var2.m_b()
            ? (var2.m_s() > 0 ? com.duelsenjoyer.client.Lang.a("Textures") : com.duelsenjoyer.client.Lang.a("Size"))
            : com.duelsenjoyer.client.Lang.a("Modules")
      };
      int[] var75 = new int[]{var2.k(), var2.l(), var2.m_m(), var2.m_b() ? var2.m_s() : var31.size()};
      String[] var56 = new String[]{null, null, null, var2.m_b() && var2.m_s() <= 0 ? (var2.r() > 0 ? m(var2.r()) : "–") : null};
      this.a(var1, var26, var73, var74, var75, var56, var28, var39, var29, var18 * this.b(2, var16));
      var39 += 46;
      if (!var2.m_f().isEmpty()) {
         float var57 = var18 * this.b(3, var16);
         int var58 = var28;

         for (String var60 : var2.m_f()) {
            int var61 = this.a(var1, "d#" + var26 + var60, "#" + var60, false, var58, var39, var29, var14, var15, var57, () -> {
               var25.accept(var60);
               a("tab");
            });
            if (var61 == var58) {
               break;
            }

            var58 = var61;
         }

         var39 += 22;
      }

      if (!var31.isEmpty()) {
         float var76 = var18 * this.b(4, var16);
         this.c(var1, com.duelsenjoyer.client.Lang.a("Modules"), var28 + 2, var39, c(f_j, var76));
         this.a(var1, String.valueOf(var31.size()), var28 + 8 + this.j(com.duelsenjoyer.client.Lang.a("Modules")), var39, c(d(j(f_b), 0.85F), var76));
         var39 += 16;
         int var78 = (var30 - (var36 - 1) * 5) / var36;

         for (int var81 = 0; var81 < var31.size(); var81++) {
            com.duelsenjoyer.client.module.Module var84 = (com.duelsenjoyer.client.module.Module)var31.get(var81);
            int var85 = var28 + var81 % var36 * (var78 + 5);
            int var62 = var39 + var81 / var36 * 22;
            if (var62 + 18 >= this.f_bu && var62 <= this.f_bw) {
               int var63 = this.b(var84.category);
               this.c(var1, var85, var62, var85 + var78, var62 + 18, g(7.0F), c(d(var63, 0.16F), var76), c(d(-1, 0.03F), var76));
               this.d(var1, var85, var62, var85 + var78, var62 + 18, g(7.0F), c(d(var63, 0.22F), var76));
               this.b(var1, a(var84), var85 + 10, var62 + 9.0F, 9.0F, 1.0F, c(j(var63), var76));
               this.a(var1, this.b(com.duelsenjoyer.client.Lang.a(var84.title), var78 - 24), var85 + 19, var62 + 5, c(f_j, var76));
            }
         }

         var39 += var37 * 22 + 6;
      }

      float var77 = var18 * this.b(5, var16);
      this.c(var1, com.duelsenjoyer.client.Lang.a("About"), var28 + 2, var39, c(f_j, var77));
      var39 += 16;

      for (String var82 : var34) {
         this.a(var1, var82, var28 + 2, var39, c(var2.m_e() != null && !var2.m_e().isEmpty() ? f_i : f_k, var77));
         var39 += 11;
      }

      var39 += 14;
      float var80 = var18 * this.b(6, var16);
      long var83 = System.currentTimeMillis();
      if (var35) {
         float var86 = var8 <= 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(var83 - var8) / 480.0F);
         float var88 = var86 <= 0.0F ? 0.0F : (float)Math.sin((var83 - var8) / 24.0) * 4.0F * var86 * var86;
         Matrix3x2fStack var90 = var1.pose();
         var90.pushMatrix();
         var90.translate(this.d(var88), 0.0F);
         boolean var64 = var8 > 0L;
         this.a(var1, var28, var39, var29, var39 + 28, g(12.0F), c(d(var64 ? -41862 : -1, var64 ? 0.08F : 0.05F), var80), c(d(-1, 0.022F), var80));
         this.d(var1, var28, var39, var29, var39 + 28, g(12.0F), c(var64 ? d(-41862, 0.6F) : d(-1, 0.08F), var80));
         this.a(var1, var12, var28 + 6, var39 + 4, var29 - 6, var14, var15, var16, var80);
         var90.popMatrix();
         var39 += 40;
      }

      boolean var87 = !var35 || !var12.get().isEmpty();
      String var89 = var2.m_b() ? com.duelsenjoyer.client.Lang.a("Load pack") : com.duelsenjoyer.client.Lang.a("Load config");
      this.a(
         var1,
         "load" + var26,
         "download",
         var89,
         com.duelsenjoyer.client.Lang.a("Loading…"),
         var2.m_b() ? com.duelsenjoyer.client.Lang.a("Pack enabled!") : com.duelsenjoyer.client.Lang.a("Config loaded!"),
         var28,
         var39,
         var29,
         var39 + 30,
         f_b,
         var87,
         var5,
         var6,
         var8,
         true,
         var14,
         var15,
         var16,
         var80,
         var1x -> {
            var22.run();
            a("click", 1.05F, 0.9F);
         }
      );
      var39 += 36;
      String var91 = var2.m_b()
         ? com.duelsenjoyer.client.Lang.a("Installed and enabled through the client.")
         : com.duelsenjoyer.client.Lang.a("Saved as a new local config, then loaded.");
      this.d(
         var1,
         this.b(var35 && !var87 ? com.duelsenjoyer.client.Lang.a("Enter the password to unlock the download.") : var91, var30 - 10),
         (var28 + var29) / 2,
         var39,
         c(f_k, var80)
      );
      var39 += 16;
      if (var3) {
         int var92 = (var30 - 6) / 2;
         this.a(
            var1,
            "hubedit" + var26,
            "wrench",
            com.duelsenjoyer.client.Lang.a("Edit"),
            var28,
            var39,
            var28 + var92,
            var39 + 24,
            f_b,
            var14,
            var15,
            var80,
            var1x -> {
               var23.run();
               a("tab", 1.08F, 0.95F);
            }
         );
         this.a(
            var1,
            "hubdel" + var26,
            "trash",
            var13 ? com.duelsenjoyer.client.Lang.a("Click again to delete") : com.duelsenjoyer.client.Lang.a("Delete"),
            var29 - var92,
            var39,
            var29,
            var39 + 24,
            -41862,
            var14,
            var15,
            var80,
            var1x -> var24.run()
         );
      }

      e(var1).disableScissor();
      this.a(var1, var38, var18);
      this.b(var1, var38, var18);
   }

   private <T> void a(
      GuiGraphicsExtractor var1,
      List<T> var2,
      Function<T, ClickGuiScreen.I_d> var3,
      boolean var4,
      String var5,
      Runnable var6,
      String var7,
      long var8,
      String var10,
      String var11,
      Runnable var12,
      String var13,
      String var14,
      String var15,
      Consumer<T> var16,
      Consumer<T> var17,
      Consumer<T> var18,
      int var19,
      int var20,
      long var21,
      float var23
   ) {
      int var24 = var2.size();
      int var25 = this.r();
      int var26 = this.s();
      int var27 = this.u();
      boolean var28 = false;
      int var29 = 0;
      int var30 = 0;
      int var31 = 0;

      for (int var32 = 0; var32 < var24; var32++) {
         ClickGuiScreen.I_d var33 = (ClickGuiScreen.I_d)var3.apply(var2.get(var32));
         var28 = var33.m_b();
         var29 += var33.k();
         var30 += var33.m_m();
         var31 += var33.l();
      }

      if (var24 > 0) {
         String var59 = var28 ? "g" : "c";
         int var61 = var25 + 2;
         this.c(var1, com.duelsenjoyer.client.Lang.a("%d uploads", var24), var61, var27 + 7, c(f_i, var23));
         var61 += this.j(com.duelsenjoyer.client.Lang.a("%d uploads", var24)) + 12;
         var61 = this.a(var1, "heart", o(this.a(new ClickGuiScreen.I_g("mineL", var59), var29)), var61, var27 + 7, f_j, var23);
         var61 = this.a(var1, "eye", o(this.a(new ClickGuiScreen.I_g("mineV", var59), var31)), var61, var27 + 7, f_j, var23);
         this.a(var1, "download", o(this.a(new ClickGuiScreen.I_g("mineU", var59), var30)), var61, var27 + 7, f_j, var23);
         int var34 = this.j(var11) + 30;
         this.a(var1, "minecta" + var59, var10, var11, var26 - var34, var27, var26, var27 + 22, f_b, var19, var20, var23, var1x -> {
            var12.run();
            a("tab", 1.08F, 0.95F);
         });
         var27 += 30;
      }

      byte var60 = 64;
      this.a(var25, var27, var26, this.f_bA - 24);
      this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var24 * var60)));
      this.E();
      if (var24 == 0) {
         if (var4) {
            e(var1).enableScissor(var25 - 2, this.f_bu, var26 + 2, this.f_bw);

            for (int var66 = 0; var66 < 3; var66++) {
               int var69 = this.f_bu + var66 * var60;
               float var35 = 0.5F + 0.5F * (float)Math.sin(var21 / 320.0 - var66 * 0.7);
               this.a(var1, var25, var69, var26, var69 + var60 - 6, g(10.0F), c(d(-1, 0.04F + 0.025F * var35), var23), c(d(-1, 0.018F), var23));
               this.g(var1, var25 + 5, var69 + 5, var25 + 105, var69 + 55, g(7.0F), c(d(-1, 0.04F + 0.03F * var35), var23));
               this.g(var1, var25 + 114, var69 + 12, var25 + 114 + (var26 - var25) / 4, var69 + 19, 3.5F, c(d(-1, 0.06F), var23));
               this.g(var1, var25 + 114, var69 + 30, var25 + 114 + (var26 - var25) / 6, var69 + 36, 3.0F, c(d(-1, 0.04F), var23));
               this.a(var1, var25, var69, var26, var69 + var60 - 6, g(10.0F), 0.5F, var21 + var66 * 200L, var23);
            }

            e(var1).disableScissor();
         } else if (var5 != null) {
            this.a(var1, var5, var6, var19, var20, var21, var23);
         } else {
            this.a(var1, var13, var14, var21, var23);
            this.d(var1, this.b(var15, var26 - var25 - 20), (var25 + var26) / 2, this.f_bu + 66, c(d(f_k, 0.7F), var23));
            int var67 = (var25 + var26) / 2;
            int var70 = Math.max(150, this.j(var11) + 50);
            this.a(
               var1,
               "minehero",
               var10,
               var11,
               "",
               "",
               var67 - var70 / 2,
               this.f_bu + 84,
               var67 + var70 / 2,
               this.f_bu + 110,
               f_b,
               true,
               false,
               0L,
               0L,
               false,
               var19,
               var20,
               var21,
               var23 * this.b(1, var21),
               var1x -> {
                  var12.run();
                  a("tab", 1.08F, 0.95F);
               }
            );
         }
      } else {
         e(var1).enableScissor(var25 - 2, this.f_bu, var26 + 2, this.f_bw);
         int var65 = 0;
         long var68 = System.currentTimeMillis();

         for (int var36 = 0; var36 < var24; var36++) {
            int var37 = this.f_bu + var36 * var60 - Math.round(this.f_v);
            int var38 = var37 + var60 - 6;
            if (var38 >= this.f_bu && var37 <= this.f_bw) {
               @SuppressWarnings("unchecked") T var39 = (T)var2.get(var36);
               ClickGuiScreen.I_d var40 = (ClickGuiScreen.I_d)var3.apply(var39);
               String var41 = var40.m_a();
               float var42 = var23 * this.a(var1, var65++, var21);
               boolean var43 = a(var19, var20, var25, var37, var26, var38) && var20 >= this.f_bu && var20 < this.f_bw;
               float var44 = this.a(new ClickGuiScreen.I_g("mine", var41), var43);
               this.a(var1, var25, var37, var26, var38, g(10.0F), var44 * 0.7F, var42);
               this.a(var1, var25, var37, var26, var38, false, var44, var42);
               List var45 = var40.m_b() ? List.of() : this.b(var40.t());
               this.a(var1, var40, var45, var25 + 5, var37 + 5, var25 + 105, var37 + 55, g(7.0F), var44, var19, var20, var21, var42);
               int var46 = var25 + 114;
               this.c(var1, this.b(var40.d(), var26 - var46 - 64), var46, var37 + 8, c(var43 ? f_i : f_j, var42));
               int var47 = var46;
               int var48 = var40.h() ? -11870592 : -278748;
               String var49 = var40.h() ? com.duelsenjoyer.client.Lang.a("Public") : com.duelsenjoyer.client.Lang.a("Private");
               int var50 = this.b(var49) + 10;
               this.g(var1, var47, var37 + 21, var47 + var50, var37 + 33, 6.0F, c(d(var48, 0.16F), var42));
               this.a(var1, var49, var47 + 5, var37 + 23, c(com.duelsenjoyer.client.theme.ThemeManager.a(var48, -1, 0.3F), var42));
               var47 += var50 + 6;
               if (var40.m_b() && var40.q() > 0) {
                  String var51 = l(var40.q());
                  this.a(var1, var51, var47, var37 + 23, c(d(j(f_b), 0.85F), var42));
                  var47 += this.b(var51) + 8;
               }

               if (var40.m_j()) {
                  this.a(var1, "lock", var47, var37 + 22 + 0.5F, 8.0F, c(f_k, var42));
                  var47 += 13;
               }

               if (!var45.isEmpty() && var47 + 40 < var26 - 56) {
                  this.a(var1, var45, var47, var37 + 20, Math.min(var26 - 56, var47 + 120), 12, var44, var42);
               }

               int var72 = this.a(var1, "heart", o(this.a(new ClickGuiScreen.I_g("cl", var41), var40.k())), var46, var37 + 40, f_k, var42);
               var72 = this.a(var1, "eye", o(this.a(new ClickGuiScreen.I_g("cv", var41), var40.l())), var72, var37 + 40, f_k, var42);
               this.a(var1, "download", o(this.a(new ClickGuiScreen.I_g("cu", var41), var40.m_m())), var72, var37 + 40, f_k, var42);
               boolean var52 = var40.c().equals(var7) && var68 - var8 < 3000L;
               boolean var53 = a(var19, var20, var26 - 50, var37, var26 - 26, var38);
               float var54 = this.a(new ClickGuiScreen.I_g("mineedit", var41), var53);
               boolean var55 = a(var19, var20, var26 - 26, var37, var26, var38);
               float var56 = this.a(new ClickGuiScreen.I_g("minedel", var41), var55 || var52);
               int var57 = var37 + (var38 - var37) / 2;
               this.b(var1, var26 - 38, var57, 10.0F, c(d(f_b, 0.06F + 0.18F * var54), var42));
               this.b(var1, var26 - 14, var57, 10.0F + (var52 ? 1.0F : 0.0F), c(d(-45730, 0.05F + (var52 ? 0.38F : 0.18F) * var56), var42));
               if (var52) {
                  float var58 = 0.5F + 0.5F * (float)Math.sin(var68 / 120.0);
                  this.a(var1, var26 - 14, var57, 11.5F + 1.5F * var58, 0.8F, c(d(-30059, 0.5F), var42));
               }

               this.b(var1, "wrench", var26 - 38, var57, 9.0F, 1.0F + 0.1F * var54, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var54), var42));
               this.b(var1, "trash", var26 - 14, var57, 9.0F, 1.0F + 0.1F * var56, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -30059, var56), var42));
               if (var55) {
                  this.f_I = var52
                     ? com.duelsenjoyer.client.Lang.a("Click again to delete it from the hub")
                     : com.duelsenjoyer.client.Lang.a("Delete from the hub");
               } else if (var53) {
                  this.f_I = com.duelsenjoyer.client.Lang.a("Edit name, description, tags, picture and visibility");
               }

               var1.pose().popMatrix();
               this.b(var25, var37, var26 - 50, var38, var25, var37, var26, var38, g(9.0F), var2x -> {
                  var16.accept(var39);
                  a("tab", 1.08F, 0.95F);
               });
               this.b(var26 - 50, var37, var26 - 26, var38, var26 - 48, var57 - 10, var26 - 28, var57 + 10, 10.0F, var2x -> {
                  var17.accept(var39);
                  a("tab", 1.08F, 0.95F);
               });
               this.b(var26 - 26, var37, var26, var38, var26 - 24, var57 - 10, var26 - 4, var57 + 10, 10.0F, var2x -> var18.accept(var39));
            }
         }

         e(var1).disableScissor();
         this.a(var1, var24 * var60, var23);
         this.b(var1, var24 * var60, var23);
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      com.duelsenjoyer.client.util.hub.HubE var2,
      String var3,
      String var4,
      Runnable var5,
      List<Object> var6,
      ClickGuiScreen.I_d var7,
      List<String> var8,
      boolean var9,
      long var10,
      long var12,
      boolean var14,
      Runnable var15,
      int var16,
      int var17,
      long var18,
      float var20
   ) {
      this.a(var1, var3, var4, this.t(), var16, var17, var20, var5);
      int var21 = this.r();
      int var22 = this.s();
      int var23 = var22 - var21;
      int var24 = Math.max(150, Math.min(190, Math.round(var23 * 0.42F)));
      int var25 = var22 - var24 - 12;
      this.a(var21, this.u() - 4, var25, this.f_bA - 24);
      this.a(var1, var6, var16, var17, var18, var20);
      int var26 = var25 + 12;
      int var27 = this.u() - 4;
      float var28 = var20 * this.b(1, var18);
      this.c(var1, com.duelsenjoyer.client.Lang.a("Live preview"), var26 + 2, var27, c(f_j, var28));
      float var29 = 0.5F + 0.5F * (float)Math.sin(var18 / 420.0);
      this.a(var1, var22 - 5, var27 + 4.0F, 6.0F, c(d(-11870592, 0.35F * var29), var28));
      this.b(var1, var22 - 5, var27 + 4.0F, 2.0F, c(-11870592, var28));
      var27 += 14;
      int var30 = a(var24, var7.m_b());
      this.a(var1, var7, var26, var27, var22, var27 + var30, var16, var17, var18, var28, true, null, null);
      var27 += var30 + 10;
      int var31 = this.f_bA - 42;
      float var32 = var20 * this.b(2, var18);
      long var33 = System.currentTimeMillis();
      boolean var35 = var10 > 0L && var33 - var10 < 1700L;
      if (var35) {
         this.b(var1, "check", var26 + 6, var27 + 4.0F, 9.0F, 1.0F, c(-11870592, var32));
         this.a(
            var1,
            this.b(
               var14
                  ? com.duelsenjoyer.client.Lang.a("Saved – opening your uploads…")
                  : com.duelsenjoyer.client.Lang.a("Live on the hub – opening your uploads…"),
               var24 - 16
            ),
            var26 + 14,
            var27,
            c(f_i, var32)
         );
      } else if (var8.isEmpty()) {
         this.b(var1, var26 + 6, var27 + 4.0F, 4.5F, c(d(-11870592, 0.9F), var32));
         this.b(var1, "check", var26 + 6, var27 + 4.0F, 6.0F, 1.0F, c(-16045547, var32));
         this.a(var1, com.duelsenjoyer.client.Lang.a("Ready to publish"), var26 + 14, var27, c(f_i, var32));
      } else {
         int var36 = var27;

         for (int var37 = 0; var37 < var8.size() && var36 < var31 - 14; var37++) {
            this.b(var1, var26 + 6, var36 + 4.0F, 4.5F, c(d(-41862, 0.85F), var32));
            this.b(var1, "close", var26 + 6, var36 + 4.0F, 5.5F, 1.0F, c(-14021870, var32));
            this.a(var1, this.b((String)var8.get(var37), var24 - 16), var26 + 14, var36, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_i, -41862, 0.45F), var32));
            var36 += 12;
         }
      }

      String var40 = var14 ? com.duelsenjoyer.client.Lang.a("Save changes") : com.duelsenjoyer.client.Lang.a("Publish");
      this.a(
         var1,
         "publish" + var7.m_b(),
         var14 ? "check" : "send",
         var40,
         var14 ? com.duelsenjoyer.client.Lang.a("Saving…") : com.duelsenjoyer.client.Lang.a("Publishing…"),
         var14 ? com.duelsenjoyer.client.Lang.a("Saved!") : com.duelsenjoyer.client.Lang.a("Published!"),
         var26,
         var31,
         var22,
         var31 + 28,
         f_b,
         var8.isEmpty(),
         var9,
         var10,
         var12,
         false,
         var16,
         var17,
         var18,
         var20,
         var2x -> {
            if (!var35) {
               var15.run();
            }
         }
      );
      this.a(var1, var2, var21, this.f_bA - 18, var25, var18, var20);
   }

   private ClickGuiScreen.I_d a(com.duelsenjoyer.client.util.hub.HubE var1) {
      com.duelsenjoyer.client.util.hub.HubB var2 = this.f_dz;
      if (var1.f_E <= 0L || System.currentTimeMillis() - var1.f_E >= 1700L) {
         var2.f_b = var1.f_J.get().trim();
         var2.f_c = var1.f_K.get().trim();
         var2.f_d = com.duelsenjoyer.client.util.hub.HubE.e(var1.f_L.get());
         var2.f_e = var1.f_N.get() ? null : this.I();
         var2.f_f = var1.f_M.get();
         var2.f_g = var1.f_O.get();
         var2.f_n = var1.f_S;
         var2.f_o = var1.f_D;
         var2.f_i = 0;
         var2.f_j = 0;
         var2.f_k = 0;
         var2.f_m = false;
         if (var1.f_G != null) {
            for (com.duelsenjoyer.client.util.hub.HubB var4 : var1.f_x) {
               if (var4.f_a.equals(var1.f_G)) {
                  var2.f_i = var4.f_i;
                  var2.f_j = var4.f_j;
                  var2.f_k = var4.f_k;
                  var2.f_m = var4.f_m;
               }
            }
         }
      }

      return ClickGuiScreen.I_d.a(var2);
   }

   private ClickGuiScreen.I_d a(com.duelsenjoyer.client.util.hub.HubE.I_a var1) {
      com.duelsenjoyer.client.util.hub.HubC var2 = this.f_dA;
      if (var1.f_C <= 0L || System.currentTimeMillis() - var1.f_C >= 1700L) {
         var2.f_b = var1.f_F.get().trim();
         var2.f_c = var1.f_G.get().trim();
         var2.f_d = com.duelsenjoyer.client.util.hub.HubE.e(var1.f_H.get());
         var2.f_e = var1.f_J.get() ? null : this.I();
         var2.f_f = var1.f_I.get();
         var2.f_g = var1.f_K.get();
         var2.f_q = var1.f_O;
         var2.f_p = var1.f_E;
         var2.f_i = 0;
         var2.f_j = 0;
         var2.f_k = 0;
         var2.f_m = false;
         var2.f_n = 0;
         var2.f_o = 0;
         if (var1.f_z != null) {
            for (com.duelsenjoyer.client.util.hub.HubC var4 : var1.f_u) {
               if (var4.f_a.equals(var1.f_z)) {
                  var2.f_i = var4.f_i;
                  var2.f_j = var4.f_j;
                  var2.f_k = var4.f_k;
                  var2.f_m = var4.f_m;
                  var2.f_n = var4.f_n;
                  var2.f_o = var4.f_o;
               }
            }
         }
      }

      return ClickGuiScreen.I_d.a(var2);
   }

   private String I() {
      try {
         return Minecraft.getInstance().getUser().getName();
      } catch (RuntimeException var2) {
         return "?";
      }
   }

   private void a(ClickGuiScreen.I_e var1) {
      this.ac();
      this.f_B = null;
      this.f_dB = 0L;
      if ((var1 == ClickGuiScreen.I_e.DETAIL || var1 == ClickGuiScreen.I_e.PUBLISH) && this.f_do != ClickGuiScreen.I_e.DETAIL && this.f_do != ClickGuiScreen.I_e.PUBLISH) {
         this.f_dp = this.f_do;
      }

      if (var1 == ClickGuiScreen.I_e.MINE) {
         com.duelsenjoyer.client.util.hub.HubE.f_a.f();
      }

      this.f_do = var1;
      this.Z();
   }

   private void J() {
      a("tab", 0.9F, 0.95F);
      this.a(this.f_dp);
   }

   private void a(ClickGuiScreen.I_b var1) {
      this.ac();
      this.f_B = null;
      this.f_dC = 0L;
      if ((var1 == ClickGuiScreen.I_b.DETAIL || var1 == ClickGuiScreen.I_b.PUBLISH) && this.f_dr != ClickGuiScreen.I_b.DETAIL && this.f_dr != ClickGuiScreen.I_b.PUBLISH) {
         this.f_ds = this.f_dr;
      }

      if (var1 == ClickGuiScreen.I_b.MINE) {
         com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f();
      }

      this.f_dr = var1;
      this.Z();
   }

   private void K() {
      a("tab", 0.9F, 0.95F);
      this.a(this.f_ds);
   }

   private static String l(int var0) {
      return var0 > 0 ? var0 + "×" : "";
   }

   private static String m(int var0) {
      if (var0 <= 0) {
         return "";
      } else if (var0 < 1024) {
         return var0 + " B";
      } else {
         return var0 < 1048576 ? Math.round(var0 / 1024.0) + " KB" : String.format(Locale.ROOT, "%.1f MB", var0 / 1048576.0);
      }
   }

   private void i(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      com.duelsenjoyer.client.util.hub.HubE var7 = com.duelsenjoyer.client.util.hub.HubE.f_a;
      com.duelsenjoyer.client.util.hub.HubE.I_a var8 = var7.f_b;
      if (this.f_dr == ClickGuiScreen.I_b.DETAIL && var8.f_k == null) {
         this.f_dr = this.f_ds;
      }

      if (this.f_dr == ClickGuiScreen.I_b.DETAIL) {
         this.c(var1, var7, var8, var2, var3, var4, var6);
      } else if (this.f_dr == ClickGuiScreen.I_b.PUBLISH) {
         this.d(var1, var7, var8, var2, var3, var4, var6);
      } else {
         String[] var9 = new String[]{com.duelsenjoyer.client.Lang.a("Community"), com.duelsenjoyer.client.Lang.a("My uploads")};
         int var10 = this.f_dr == ClickGuiScreen.I_b.BROWSE ? 0 : 1;
         int var11 = this.a(
            var1, "gameseg", var9, var10, this.t(), this.f_by + 19, var2, var3, var6, var1x -> this.a(var1x == 0 ? ClickGuiScreen.I_b.BROWSE : ClickGuiScreen.I_b.MINE)
         );
         String var12 = this.f_dr == ClickGuiScreen.I_b.BROWSE
            ? com.duelsenjoyer.client.Lang.a("Resource packs shared by the community.")
            : com.duelsenjoyer.client.Lang.a("Packs you published.");
         String var13 = this.f_dr == ClickGuiScreen.I_b.BROWSE ? "users" : "send";
         this.a(var1, var13, com.duelsenjoyer.client.Lang.a("Packs"), var12, var11 - 8, var6);
         if (this.f_dr == ClickGuiScreen.I_b.BROWSE) {
            this.a(var1, var7, var8, var2, var3, var4, var6);
         } else {
            this.b(var1, var7, var8, var2, var3, var4, var6);
         }
      }

      if (this.f_dr != ClickGuiScreen.I_b.PUBLISH) {
         this.a(var1, var7, this.r(), this.f_bA - 18, this.s(), var4, var6);
      }
   }

   private void a(
      GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, com.duelsenjoyer.client.util.hub.HubE.I_a var3, int var4, int var5, long var6, float var8
   ) {
      var3.a();
      int var9 = this.r();
      int var10 = this.s();
      int var11 = this.u();
      int var12 = this.a(var1, var3, var10, var11, var4, var5, var6, var8);
      this.a(var1, var3, var9, var11, var12 - 6, var4, var5, var6, var8);
      var11 += 28;
      if (!var3.f_b.isEmpty() || var3.f_j != null) {
         this.a(var9, var11, var10, var11 + 16);
         int var13 = this.a(var1, "g#all", com.duelsenjoyer.client.Lang.a("All"), var3.f_j == null, var9, var11, var10, var4, var5, var8, () -> {
            if (var3.f_j != null) {
               var3.b((String)null);
               this.Z();
               a("tab");
            }
         });

         for (String var15 : var3.f_b) {
            int var16 = this.a(var1, "g#" + var15, "#" + var15, var15.equals(var3.f_j), var13, var11, var10, var4, var5, var8, () -> {
               var3.b(var15);
               this.Z();
               a("tab");
            });
            if (var16 == var13) {
               break;
            }

            var13 = var16;
         }

         var11 += 22;
      }

      boolean var18 = var3.f_i.isEmpty() && var3.f_j == null;
      this.a(
         var1,
         var3.f_a,
         ClickGuiScreen.I_d::a,
         true,
         var3.f_d,
         var3.b(),
         var3.f_f,
         var3::c,
         var3.d(),
         var3.f_e,
         var3::e,
         "layers",
         var18 ? com.duelsenjoyer.client.Lang.a("No packs shared yet – be the first!") : com.duelsenjoyer.client.Lang.a("No packs found."),
         var18 ? PackCreatorPanel::l : null,
         com.duelsenjoyer.client.Lang.a("Open Pack Creator"),
         var2x -> {
            var3.a(var2x);
            this.a(ClickGuiScreen.I_b.DETAIL);
         },
         var3::b,
         var11,
         var4,
         var5,
         var6,
         var8
      );
   }

   private int a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE.I_a var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      String var10 = com.duelsenjoyer.client.Lang.a(var2.f_h.label);
      int var11 = this.b(var10) + 36;
      int var12 = var3 - var11;
      boolean var13 = a(var5, var6, var12, var4, var3, var4 + 22);
      float var14 = this.a((Object)"gamesort", var13);
      this.a(
         var1,
         var12,
         var4,
         var3,
         var4 + 22,
         g(9.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_b, 0.3F * var14), 0.3F), var9),
         c(d(-16777216, 0.2F), var9)
      );
      this.d(var1, var12, var4, var3, var4 + 22, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var14), 0.08F + 0.32F * var14), var9));
      this.a(var1, "chart", var12 + 7, var4 + 6.5F, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), 0.5F + 0.5F * var14), var9));
      long[] var15 = this.f_aW.get("gamesort");
      float var16 = var15 == null ? 1.0F : e(c((float)(var7 - var15[0]) / com.duelsenjoyer.client.theme.ThemeManager.a(220.0F)));
      float var17 = var15 == null ? 1.0F : (float)var15[1];
      if (var16 < 1.0F) {
         this.d(var1, var12, var4, var3, var4 + 22, g(9.0F), c(d(j(f_b), 0.6F * (1.0F - var16)), var9));
      }

      this.a(
         var1,
         var10,
         var12 + 20 + Math.round((1.0F - var16) * 6.0F * var17),
         var4 + 7,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var14), var9 * (0.3F + 0.7F * var16))
      );
      this.a(var1, "chevron", var3 - 13, var4 + 7, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var14), var9));
      if (var13) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click: next sort order  ·  Right click: previous");
      }

      this.a(var12, var4, var3, var4 + 22, g(9.0F), var2x -> {
         int var3x = var2x == 1 ? -1 : 1;
         com.duelsenjoyer.client.util.hub.HubE.I_c[] var4x = com.duelsenjoyer.client.util.hub.HubE.I_c.values();
         var2.a(var4x[(var2.f_h.ordinal() + var3x + var4x.length) % var4x.length]);
         this.f_aW.put("gamesort", new long[]{Util.getMillis(), var3x});
         this.Z();
         a("tab", var3x > 0 ? 1.05F : 0.95F, 0.85F);
      });
      return var12;
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE.I_a var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      boolean var11 = !var2.f_i.isEmpty();
      boolean var12 = this.c((Object)"gameq");
      float var13 = this.a(var1, "gameq", var3, var4, var5, var4 + 22, g(9.0F), a(var6, var7, var3, var4, var5, var4 + 22), var12, var10);
      float var14 = Math.max(var13, this.a((Object)"gameq", var11));
      this.a(var1, "search", var3 + 8, var4 + 6.5F, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var14), var10));
      this.a(
         var1,
         "gameq",
         var11 ? this.g(var2.f_i, var5 - var3 - 44) : "",
         this.b(com.duelsenjoyer.client.Lang.a("Type to search name, tag or author…"), var5 - var3 - 30),
         var3 + 22,
         var4 + 7,
         var13,
         c(f_i, var10),
         c(f_k, var10),
         var10
      );
      this.c(var3, var4, var5, var4 + 22, var1x -> this.d((Object)"gameq"));
      if (var11) {
         boolean var15 = a(var6, var7, var5 - 19, var4, var5, var4 + 22);
         float var16 = this.a((Object)"gameqclear", var15);
         this.a(var1, "close", var5 - 15, var4 + 7, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -25948, var16), var10));
         this.a(var5 - 19, var4, var5, var4 + 22, var5 - 18, var4 + 4, var5 - 4, var4 + 18, 7.0F, var2x -> {
            var2.a("");
            this.aa();
            this.d((Object)"gameq");
            a("off", 1.1F, 0.8F);
         });
      }
   }

   private void b(
      GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, com.duelsenjoyer.client.util.hub.HubE.I_a var3, int var4, int var5, long var6, float var8
   ) {
      var3.g();
      this.a(
         var1,
         var3.f_u,
         ClickGuiScreen.I_d::a,
         var3.f_v,
         var3.f_w,
         var3::f,
         var3.f_x,
         var3.f_y,
         "palette",
         com.duelsenjoyer.client.Lang.a("Open Pack Creator"),
         PackCreatorPanel::l,
         "send",
         com.duelsenjoyer.client.Lang.a("You haven't published a pack yet."),
         com.duelsenjoyer.client.Lang.a("Make one in the Pack Creator, then publish it."),
         var2x -> {
            var3.a(var2x);
            this.a(ClickGuiScreen.I_b.DETAIL);
         },
         var2x -> {
            var3.e(var2x);
            this.a(ClickGuiScreen.I_b.PUBLISH);
         },
         var1x -> {
            if (var3.d(var1x)) {
               a("off", 0.8F, 1.0F);
            } else {
               a("tick", 0.7F, 0.9F);
            }
         },
         var4,
         var5,
         var6,
         var8
      );
   }

   private void c(
      GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, com.duelsenjoyer.client.util.hub.HubE.I_a var3, int var4, int var5, long var6, float var8
   ) {
      com.duelsenjoyer.client.util.hub.HubC var9 = var3.f_k;
      boolean var10 = com.duelsenjoyer.client.util.hub.HubA.b(var9.f_a);
      boolean var11 = var9.f_a.equals(var3.f_x) && System.currentTimeMillis() - var3.f_y < 3000L;
      long var12 = var9.f_a.equals(var3.f_s) ? var3.f_r : 0L;
      long var14 = var3.f_q ? var2.f_W : 0L;
      this.a(
         var1,
         ClickGuiScreen.I_d.a(var9),
         var10,
         var3.f_m,
         var3.f_p,
         var12,
         var14,
         var3.f_n,
         var3.f_o,
         var3.f_t,
         var11,
         var4,
         var5,
         var6,
         var8,
         this::K,
         () -> var3.b(var9),
         () -> var3.c(var9.f_e),
         () -> var3.c(var9),
         () -> {
            var3.e(var9);
            this.a(ClickGuiScreen.I_b.PUBLISH);
         },
         () -> {
            if (var3.d(var9)) {
               a("off", 0.8F, 1.0F);
            } else {
               a("tick", 0.7F, 0.9F);
            }
         },
         var2x -> {
            var3.b(var2x);
            this.a(ClickGuiScreen.I_b.BROWSE);
         }
      );
   }

   private void d(
      GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, com.duelsenjoyer.client.util.hub.HubE.I_a var3, int var4, int var5, long var6, float var8
   ) {
      long var9 = System.currentTimeMillis();
      if (this.f_dC != 0L && var9 >= this.f_dC) {
         this.a(ClickGuiScreen.I_b.MINE);
      } else {
         if (this.f_dC == 0L) {
            this.f_dI = var3.f_z != null;
            this.f_dF = this.f_dI ? com.duelsenjoyer.client.Lang.a("Edit pack") : com.duelsenjoyer.client.Lang.a("Publish pack");
            this.f_dG = this.f_dI
               ? com.duelsenjoyer.client.Lang.a("Change how your pack looks on the hub.")
               : com.duelsenjoyer.client.Lang.a("Share this resource pack with the community.");
         }

         List var11 = this.f_du;
         var11.clear();
         var11.add("game:image");

         for (com.duelsenjoyer.client.setting.Setting var13 : var3.f_M) {
            if (var13.isVisible()) {
               var11.add(var13);
            }
         }

         this.a(var1, var2, this.f_dF, this.f_dG, this::K, var11, this.a(var3), var3.i(), var3.f_B, var3.f_C, var3.f_D, this.f_dI, () -> var3.a(() -> {
            this.f_dC = System.currentTimeMillis() + 1300L;
            a("on", 1.1F, 1.0F);
         }), var4, var5, var6, var8);
      }
   }

   private void e(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      com.duelsenjoyer.client.util.hub.HubE.I_a var10 = com.duelsenjoyer.client.util.hub.HubE.f_a.f_b;
      int var11 = var3 + 90 - 8;
      this.a(var1, var2, var3, var4, var11, g(12.0F), c(d(-1, 0.05F), var9), c(d(-1, 0.022F), var9));
      this.d(var1, var2, var3, var4, var11, g(12.0F), c(d(-1, 0.08F), var9));
      int var12 = Math.min((var11 - var3 - 12) * 2, (var4 - var2) / 2);
      int var13 = var12 / 2;
      int var14 = var2 + 6;
      int var15 = var3 + (var11 - var3 - var13) / 2;
      boolean var16 = var10.f_O != null;
      boolean var17 = a(var5, var6, var14, var15, var14 + var12, var15 + var13) && var6 >= this.f_bu && var6 < this.f_bw;
      float var18 = this.a((Object)"gameimgbox", var17);
      if (var16) {
         this.a(var1, var10.f_O, "gpreview", var14, var15, var14 + var12, var15 + var13, var18, g(7.0F), var9);
      } else {
         this.a(
            var1,
            var14,
            var15,
            var14 + var12,
            var15 + var13,
            g(7.0F),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var18), 0.04F + 0.05F * var18), var9),
            c(d(-1, 0.02F), var9)
         );
         this.d(var1, var14, var15, var14 + var12, var15 + var13, g(7.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var18), 0.1F + 0.25F * var18), var9));
         this.b(
            var1,
            "palette",
            var14 + var12 / 2.0F,
            var15 + var13 / 2.0F - 5.0F,
            16.0F,
            1.0F + 0.08F * var18,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var18), var9)
         );
         this.a(
            var1,
            com.duelsenjoyer.client.Lang.a("Add picture"),
            var14 + var12 / 2.0F,
            var15 + var13 / 2.0F + 12.0F,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var18), var9),
            false
         );
      }

      this.b(var14, var15, var14 + var12, var15 + var13, var14, var15, var14 + var12, var15 + var13, g(7.0F), var1x -> {
         if (var1x == 1 && var10.f_O != null) {
            var10.j();
            a("off", 0.85F, 0.9F);
         } else {
            var10.k();
         }
      });
      int var19 = var14 + var12 + 10;
      int var20 = var4 - var19 - 8;
      this.c(var1, com.duelsenjoyer.client.Lang.a("Picture"), var19, var15 + 2, c(f_i, var9));
      this.a(var1, this.b(com.duelsenjoyer.client.Lang.a("PNG or JPG, max 1 MB. Shown 2:1."), var20), var19, var15 + 15, c(f_k, var9));
      int var21 = var15 + var13 - 20;
      String var22 = var10.f_P
         ? com.duelsenjoyer.client.Lang.a("Opening…")
         : (var16 ? com.duelsenjoyer.client.Lang.a("Change…") : com.duelsenjoyer.client.Lang.a("Choose…"));
      int var23 = this.j(var22) + 26;
      if (var19 + var23 <= var4 - 6) {
         this.a(var1, "gamepick", null, var22, var19, var21, var19 + var23, var21 + 20, f_b, var5, var6, var9, var1x -> var10.k());
         if (var16) {
            String var24 = com.duelsenjoyer.client.Lang.a("Remove");
            int var25 = this.j(var24) + 22;
            if (var19 + var23 + 6 + var25 <= var4 - 6) {
               this.a(var1, "gameunpick", null, var24, var19 + var23 + 6, var21, var19 + var23 + 6 + var25, var21 + 20, -41862, var5, var6, var9, var1x -> {
                  var10.j();
                  a("off", 0.85F, 0.9F);
               });
            }
         }
      }

      if (var17) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click: choose a picture  ·  Right click: remove it");
      }
   }

   private boolean L() {
      return switch (this.f_bk) {
         case Configs -> this.f_do == ClickGuiScreen.I_e.LOCAL
            ? this.f_bp == null
            : this.f_do != ClickGuiScreen.I_e.DETAIL && this.f_do != ClickGuiScreen.I_e.PUBLISH && (this.f_do != ClickGuiScreen.I_e.BROWSE || com.duelsenjoyer.client.util.hub.HubE.f_a.f_l.isEmpty());
         case Games -> this.f_dr == ClickGuiScreen.I_b.MINE || this.f_dr == ClickGuiScreen.I_b.BROWSE && com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f_i.isEmpty();
         case Friends -> !this.f_dt;
         default -> false;
      };
   }

   private void n(int var1) {
      com.duelsenjoyer.client.util.hub.HubE.I_a var2 = com.duelsenjoyer.client.util.hub.HubE.f_a.f_b;
      if (this.f_dr != ClickGuiScreen.I_b.DETAIL && this.f_dr != ClickGuiScreen.I_b.PUBLISH) {
         if (this.f_dr == ClickGuiScreen.I_b.BROWSE) {
            if (var1 == 42 && !var2.f_i.isEmpty()) {
               var2.a(p(var2.f_i));
               this.aa();
            } else if (var1 == 41 && !var2.f_i.isEmpty()) {
               var2.a("");
               this.aa();
            } else if (var1 == 40 || var1 == 88) {
               var2.c();
            }
         }
      } else if (var1 == 41) {
         this.K();
      } else if ((var1 == 40 || var1 == 88) && this.f_dr == ClickGuiScreen.I_b.DETAIL && var2.f_k != null) {
         var2.c(var2.f_k);
      }
   }

   private void j(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      com.duelsenjoyer.client.util.hub.HubE var7 = com.duelsenjoyer.client.util.hub.HubE.f_a;
      if (this.f_do == ClickGuiScreen.I_e.DETAIL && var7.f_n == null) {
         this.f_do = this.f_dp;
      }

      if (this.f_do == ClickGuiScreen.I_e.DETAIL) {
         this.c(var1, var7, var2, var3, var4, var6);
      } else if (this.f_do == ClickGuiScreen.I_e.PUBLISH) {
         this.d(var1, var7, var2, var3, var4, var6);
      } else {
         String[] var8 = new String[]{
            com.duelsenjoyer.client.Lang.a("Local"), com.duelsenjoyer.client.Lang.a("Community"), com.duelsenjoyer.client.Lang.a("My uploads")
         };
         int var9 = this.f_do == ClickGuiScreen.I_e.LOCAL ? 0 : (this.f_do == ClickGuiScreen.I_e.BROWSE ? 1 : 2);
         int var10 = this.a(
            var1,
            "cfgseg",
            var8,
            var9,
            this.t(),
            this.f_by + 19,
            var2,
            var3,
            var6,
            var1x -> this.a(var1x == 0 ? ClickGuiScreen.I_e.LOCAL : (var1x == 1 ? ClickGuiScreen.I_e.BROWSE : ClickGuiScreen.I_e.MINE))
         );
         String var11 = this.f_do == ClickGuiScreen.I_e.LOCAL
            ? com.duelsenjoyer.client.Lang.a("Save and load your module setups.")
            : (
               this.f_do == ClickGuiScreen.I_e.BROWSE
                  ? com.duelsenjoyer.client.Lang.a("Configs shared by the community.")
                  : com.duelsenjoyer.client.Lang.a("Configs you published.")
            );
         String var12 = this.f_do == ClickGuiScreen.I_e.LOCAL ? "cube" : (this.f_do == ClickGuiScreen.I_e.BROWSE ? "users" : "send");
         this.a(var1, var12, com.duelsenjoyer.client.Lang.a("Configs"), var11, var10 - 8, var6);
         if (this.f_do == ClickGuiScreen.I_e.LOCAL) {
            this.k(var1, var2, var3, var4, var6);
         } else if (this.f_do == ClickGuiScreen.I_e.BROWSE) {
            this.a(var1, var7, var2, var3, var4, var6);
         } else {
            this.b(var1, var7, var2, var3, var4, var6);
         }
      }

      if (this.f_do != ClickGuiScreen.I_e.LOCAL && this.f_do != ClickGuiScreen.I_e.PUBLISH) {
         this.a(var1, var7, this.r(), this.f_bA - 18, this.s(), var4, var6);
      }
   }

   private void k(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      int var7 = this.r();
      int var8 = this.s();
      int var9 = this.u();
      this.a(
         var1,
         "cfgname",
         var2,
         var3,
         var7,
         var9,
         var8,
         this.f_bl,
         com.duelsenjoyer.client.Lang.a("Config name…"),
         com.duelsenjoyer.client.Lang.a("Save"),
         this::Q,
         var6
      );
      List var10 = com.duelsenjoyer.client.ProfileManager.b();
      byte var11 = 30;
      this.a(var7, var9 + 32, var8, this.f_bA - 24);
      this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var10.size() * var11)));
      this.E();
      e(var1).enableScissor(var7 - 2, this.f_bu, var8 + 2, this.f_bw);
      int var12 = 0;

      for (int var13 = 0; var13 < var10.size(); var13++) {
         String var14 = (String)var10.get(var13);
         int var15 = this.f_bu + var13 * var11 - Math.round(this.f_v);
         int var16 = var15 + var11 - 5;
         if (var16 >= this.f_bu && var15 <= this.f_bw) {
            float var17 = var6 * this.a(var1, var12++, var4);
            boolean var18 = a(var2, var3, var7, var15, var8, var16) && var3 >= this.f_bu && var3 < this.f_bw;
            float var19 = this.a(new ClickGuiScreen.I_g("cfg", var14), var18);
            boolean var20 = com.duelsenjoyer.client.ProfileManager.a() != null && com.duelsenjoyer.client.ProfileManager.a().equalsIgnoreCase(var14);
            boolean var21 = var14.equals(this.f_bp);
            float var22 = this.a(new ClickGuiScreen.I_g("cfgconf", var14), var21, 14.0F, 12.0F);
            float var23 = var15 + (var16 - var15) / 2.0F;
            int var24 = Math.round(var23 - 4.408125F);
            float var25 = var8 - 14.0F;
            float var26 = var25 - 22.0F;
            float var27 = var26 - 22.0F;
            boolean var28 = var14.equals(this.f_br) && Util.getMillis() - this.f_bs < 1400L;
            int var29 = this.j(com.duelsenjoyer.client.Lang.a("No")) + 16;
            int var30 = this.j(com.duelsenjoyer.client.Lang.a("Delete")) + 16;
            int var31 = var8 - 5;
            int var32 = var31 - var29;
            int var33 = var32 - 4;
            int var34 = var33 - var30;
            int var35 = Math.round(var23 - 8.5F);
            int var36 = var35 + 17;
            int var37 = Math.round(
               var8 - var7 - 162 + (var34 - 18 - this.b(com.duelsenjoyer.client.Lang.a("Delete this config?")) - (var7 + 28) - (var8 - var7 - 162)) * var22
            );
            this.a(var1, var7, var15, var8, var16, var20, var19, var17);
            if (var22 > 0.01F) {
               this.c(var1, var7, var15, var8, var16, g(9.0F), c(d(-45730, 0.04F * var22), var17), c(d(-45730, 0.16F * var22), var17));
               this.d(var1, var7, var15, var8, var16, g(9.0F), c(d(-30059, 0.35F * var22), var17));
            }

            if (var20) {
               this.a(var1, var7 + 15, var23, 12.0F, c(d(f_b, 0.45F), var17));
            }

            this.b(var1, "cube", var7 + 15 + 1.5F * var19, var23, 12.0F, 1.0F, c(var20 ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var19), var17));
            this.a(var1, this.b(var14, Math.max(20, var37)), var7 + 28 + Math.round(1.5F * var19), var24, c(!var20 && !var18 ? f_j : f_i, var17));
            float var38 = var17 * (1.0F - var22);
            float var39 = this.d(10.0F * var22);
            Matrix3x2fStack var40 = var1.pose();
            if (var38 > 0.004F) {
               var40.pushMatrix();
               var40.translate(-var39, 0.0F);
               boolean var41 = !var21 && a(var2, var3, Math.round(var26 - 11.0F), var15, Math.round(var26 + 11.0F), var16);
               float var42 = this.a(new ClickGuiScreen.I_g("cfgshare", var14), var41);
               this.a(var1, "send", var26, var23, 9.0F, f_b, j(f_b), var42, 0.35F * var19, var38);
               boolean var43 = !var21 && a(var2, var3, Math.round(var25 - 11.0F), var15, var8, var16);
               float var44 = this.a(new ClickGuiScreen.I_g("cfgdel", var14), var43);
               this.a(var1, "close", var25, var23, 9.0F, -45730, -30059, var44, 0.0F, var38);
               boolean var45 = !var21 && a(var2, var3, Math.round(var27 - 11.0F), var15, Math.round(var27 + 11.0F), var16);
               float var46 = this.a(new ClickGuiScreen.I_g("cfgupd", var14), var45 || var28);
               this.a(var1, var28 ? "check" : "refresh", var27, var23, 9.0F, f_m, j(f_m), var46, 0.35F * var19, var38);
               this.b(
                  var1,
                  com.duelsenjoyer.client.Lang.a(var20 ? "loaded" : "load"),
                  Math.round(var27 - 9.0F - 8.0F),
                  var24,
                  c(var20 ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var19), var38)
               );
               var40.popMatrix();
               if (var45) {
                  this.f_I = com.duelsenjoyer.client.Lang.a("Update this config with your current settings");
               } else if (var41) {
                  this.f_I = com.duelsenjoyer.client.Lang.a("Publish this config to the community hub");
               } else if (var43) {
                  this.f_I = com.duelsenjoyer.client.Lang.a("Delete this config");
               }
            }

            if (var22 > 0.01F) {
               float var49 = var17 * var22;
               var40.pushMatrix();
               var40.translate(this.d(12.0F * (1.0F - var22)), 0.0F);
               boolean var51 = var21 && a(var2, var3, var34, var35, var33, var36);
               boolean var53 = var21 && a(var2, var3, var32, var35, var31, var36);
               float var55 = this.a(new ClickGuiScreen.I_g("cfgyes", var14), var51);
               float var56 = this.a(new ClickGuiScreen.I_g("cfgno", var14), var53);
               this.a(var1, var34, var35, var33, var36, g(8.5F), c(d(-41874, 0.55F + 0.25F * var55), var49), c(d(-1950896, 0.55F + 0.25F * var55), var49));
               this.d(var1, var34, var35, var33, var36, g(8.5F), c(d(-20295, 0.45F + 0.3F * var55), var49));
               this.a(var1, com.duelsenjoyer.client.Lang.a("Delete"), (var34 + var33) / 2.0F, var23, c(-1, var49), true);
               this.a(var1, var32, var35, var31, var36, g(8.5F), c(d(-1, 0.07F + 0.07F * var56), var49), c(d(-1, 0.03F + 0.05F * var56), var49));
               this.d(var1, var32, var35, var31, var36, g(8.5F), c(d(-1, 0.12F + 0.2F * var56), var49));
               this.a(
                  var1, com.duelsenjoyer.client.Lang.a("No"), (var32 + var31) / 2.0F, var23, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var56), var49), true
               );
               this.b(var1, com.duelsenjoyer.client.Lang.a("Delete this config?"), var34 - 8, var24, c(-23635, var49));
               var40.popMatrix();
            }

            var1.pose().popMatrix();
            if (var21) {
               this.b(var34, var35, var33, var36, var34, var35, var33, var36, g(8.5F), var2x -> {
                  this.f_bp = null;
                  com.duelsenjoyer.client.ProfileManager.g(var14);
                  this.f_bn = com.duelsenjoyer.client.Lang.a("Deleted \"%s\".", var14);
                  this.f_bo = Util.getMillis();
                  a("off", 0.85F, 1.0F);
               });
               this.b(var32, var35, var31, var36, var32, var35, var31, var36, g(8.5F), var1x -> {
                  this.f_bp = null;
                  a("tab", 0.9F, 0.9F);
               });
               this.b(var7, var15, var34 - 4, var16, var1x -> this.f_bp = null);
            } else {
               int var50 = Math.round(var27 - 11.0F);
               int var52 = Math.round(var26 - 11.0F);
               int var54 = Math.round(var25 - 11.0F);
               this.b(var7, var15, var50, var16, var7, var15, var8, var16, g(9.0F), var2x -> this.m(var14));
               this.b(var50, var15, var52, var16, var27 - 9.0F, var23 - 9.0F, var27 + 9.0F, var23 + 9.0F, 9.0F, var2x -> this.l(var14));
               this.b(var52, var15, var54, var16, var26 - 9.0F, var23 - 9.0F, var26 + 9.0F, var23 + 9.0F, 9.0F, var2x -> {
                  com.duelsenjoyer.client.util.hub.HubE.f_a.d(var14);
                  this.a(ClickGuiScreen.I_e.PUBLISH);
                  a("tab", 1.08F, 0.95F);
               });
               this.b(var54, var15, var8, var16, var25 - 9.0F, var23 - 9.0F, var25 + 9.0F, var23 + 9.0F, 9.0F, var2x -> {
                  this.f_bp = var14;
                  this.f_bq = Util.getMillis();
                  a("tick", 0.8F, 0.9F);
               });
            }
         }
      }

      if (this.f_bp != null && (Util.getMillis() - this.f_bq > 6000L || !var10.contains(this.f_bp))) {
         this.f_bp = null;
      }

      if (var10.isEmpty()) {
         this.a(var1, "cube", com.duelsenjoyer.client.Lang.a("No saved configs yet."), var4, var6);
      }

      e(var1).disableScissor();
      this.a(var1, var10.size() * var11, var6);
      this.b(var1, var10.size() * var11, var6);
      long var47 = Util.getMillis() - this.f_bo;
      if (this.f_bn != null && var47 < 4000L) {
         float var48 = Math.min(1.0F, (float)var47 / 150.0F) * Math.min(1.0F, (float)(4000L - var47) / 600.0F);
         this.a(
            var1,
            this.b(this.f_bn, var8 - var7),
            var7 + 2,
            this.f_bA - 18 + Math.round(3.0F * (1.0F - Math.min(1.0F, (float)var47 / 150.0F))),
            c(f_j, var6 * var48)
         );
      }
   }

   private static String a(com.duelsenjoyer.client.setting.Setting<?> var0) {
      if (!(var0 instanceof com.duelsenjoyer.client.setting.BoolSetting) || var0.name == null) {
         return null;
      } else if (!var0.name.equals("open-editor") && !var0.name.equals("open-hud-editor")) {
         return null;
      } else {
         String var1 = (var0.title == null ? "" : var0.title).toLowerCase(Locale.ROOT);
         if (var1.contains("crosshair")) {
            return "crosshair";
         } else if (var1.contains("cape")) {
            return "cape";
         } else if (var1.contains("hand")) {
            return "hand";
         } else if (var1.contains("craft")) {
            return "craft";
         } else if (var1.contains("hud")) {
            return "hud";
         } else if (var1.contains("preset") || var1.contains("inventory")) {
            return "inv";
         } else if (var1.contains("builder")) {
            return "build";
         } else if (var1.contains("discord")) {
            return "discord";
         } else if (var1.contains("macro")) {
            return "macro";
         } else {
            return !var1.contains("pack") && !var1.contains("resource") && !var1.contains("creator") && !var1.contains("texture") ? "edit" : "pack";
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      switch (var2) {
         case "crosshair":
            float var21 = var5 * 0.22F;
            float var26 = var5 * 0.5F;
            this.g(var1, var3 - 0.6F, var4 - var26, var3 + 0.6F, var4 - var21, 0.4F, c(var6, var8));
            this.g(var1, var3 - 0.6F, var4 + var21, var3 + 0.6F, var4 + var26, 0.4F, c(var6, var8));
            this.g(var1, var3 - var26, var4 - 0.6F, var3 - var21, var4 + 0.6F, 0.4F, c(var6, var8));
            this.g(var1, var3 + var21, var4 - 0.6F, var3 + var26, var4 + 0.6F, 0.4F, c(var6, var8));
            this.b(var1, var3, var4, 0.8F, c(var6, var8));
            break;
         case "cape":
            this.g(var1, var3 - var5 * 0.32F, var4 - var5 * 0.48F, var3 + var5 * 0.32F, var4 - var5 * 0.38F, var5 * 0.04F, c(var7, var8));
            this.g(var1, var3 - var5 * 0.3F, var4 - var5 * 0.38F, var3 + var5 * 0.3F, var4 + var5 * 0.02F, var5 * 0.04F, c(var7, var8));
            this.g(var1, var3 - var5 * 0.3F, var4 + var5 * 0.02F, var3 + var5 * 0.3F, var4 + var5 * 0.48F, var5 * 0.06F, c(var6, var8));
            break;
         case "hand":
            this.g(var1, var3 - var5 * 0.34F, var4 - var5 * 0.05F, var3 + var5 * 0.18F, var4 + var5 * 0.45F, var5 * 0.14F, c(var6, var8));
            this.g(var1, var3 + var5 * 0.02F, var4 - var5 * 0.45F, var3 + var5 * 0.18F, var4 + var5 * 0.08F, var5 * 0.08F, c(var6, var8));
            this.g(var1, var3 - var5 * 0.2F, var4 - var5 * 0.3F, var3 - var5 * 0.04F, var4 + var5 * 0.05F, var5 * 0.08F, c(var7, var8));
            break;
         case "craft":
            for (int var20 = 0; var20 < 9; var20++) {
               float var25 = var3 + (var20 % 3 - 1) * var5 * 0.34F;
               float var29 = var4 + (var20 / 3 - 1) * var5 * 0.34F;
               this.g(
                  var1,
                  var25 - var5 * 0.13F,
                  var29 - var5 * 0.13F,
                  var25 + var5 * 0.13F,
                  var29 + var5 * 0.13F,
                  var5 * 0.05F,
                  c(var20 % 2 == 0 ? var6 : var7, var8)
               );
            }
            break;
         case "build":
            for (int var19 = 0; var19 < 3; var19++) {
               float var24 = var4 + var5 * (0.3F - 0.28F * var19);
               float var28 = var5 * (0.46F - 0.12F * var19);
               this.g(var1, var3 - var28, var24 - var5 * 0.11F, var3 + var28, var24 + var5 * 0.11F, var5 * 0.04F, c(var19 == 2 ? var6 : var7, var8));
            }
            break;
         case "macro":
            this.g(var1, var3 - var5 * 0.5F, var4 - var5 * 0.36F, var3 - var5 * 0.02F, var4 - var5 * 0.2F, var5 * 0.06F, c(var6, var8));
            this.g(var1, var3 - var5 * 0.24F, var4 - var5 * 0.08F, var3 + var5 * 0.3F, var4 + var5 * 0.08F, var5 * 0.06F, c(var7, var8));
            this.g(var1, var3 - var5 * 0.5F, var4 + var5 * 0.2F, var3 + var5 * 0.1F, var4 + var5 * 0.36F, var5 * 0.06F, c(var6, var8));
            this.b(var1, var3 + var5 * 0.36F, var4 - var5 * 0.28F, var5 * 0.13F, c(-42390, var8));
            break;
         case "discord":
            this.g(var1, var3 - var5 * 0.46F, var4 - var5 * 0.02F, var3 - var5 * 0.22F, var4 + var5 * 0.36F, var5 * 0.08F, c(var6, var8));
            this.g(var1, var3 + var5 * 0.22F, var4 - var5 * 0.02F, var3 + var5 * 0.46F, var4 + var5 * 0.36F, var5 * 0.08F, c(var6, var8));
            this.g(var1, var3 - var5 * 0.4F, var4 - var5 * 0.4F, var3 + var5 * 0.4F, var4 - var5 * 0.26F, var5 * 0.07F, c(var7, var8));
            this.g(var1, var3 - var5 * 0.46F, var4 - var5 * 0.3F, var3 - var5 * 0.36F, var4 + var5 * 0.02F, var5 * 0.04F, c(var7, var8));
            this.g(var1, var3 + var5 * 0.36F, var4 - var5 * 0.3F, var3 + var5 * 0.46F, var4 + var5 * 0.02F, var5 * 0.04F, c(var7, var8));
            break;
         case "hud":
            for (int var18 = 0; var18 < 3; var18++) {
               float var23 = var4 + (var18 - 1) * var5 * 0.34F;
               this.g(
                  var1,
                  var3 - var5 * 0.5F,
                  var23 - var5 * 0.1F,
                  var3 + var5 * (0.5F - 0.18F * var18),
                  var23 + var5 * 0.1F,
                  var5 * 0.08F,
                  c(var18 == 0 ? var6 : var7, var8)
               );
            }
            break;
         case "inv":
            for (int var17 = 0; var17 < 8; var17++) {
               float var22 = var3 + (var17 % 4 - 1.5F) * var5 * 0.3F;
               float var27 = var4 + (var17 / 4 - 0.5F) * var5 * 0.34F;
               this.g(
                  var1, var22 - var5 * 0.11F, var27 - var5 * 0.13F, var22 + var5 * 0.11F, var27 + var5 * 0.13F, var5 * 0.04F, c(var17 == 2 ? var6 : var7, var8)
               );
            }
            break;
         case "pack":
            for (int var11 = 0; var11 < 16; var11++) {
               int var12 = var11 % 4;
               int var13 = var11 / 4;
               float var14 = var3 + (var12 - 1.5F) * var5 * 0.26F;
               float var15 = var4 + (var13 - 1.5F) * var5 * 0.26F;
               boolean var16 = (var12 + var13 & 1) == 0;
               this.g(
                  var1,
                  var14 - var5 * 0.13F,
                  var15 - var5 * 0.13F,
                  var14 + var5 * 0.13F,
                  var15 + var5 * 0.13F,
                  0.3F,
                  c((var12 != 1 || var13 != 1) && (var12 != 2 || var13 != 2) ? (var16 ? var7 : com.duelsenjoyer.client.theme.ThemeManager.a(var7, var6, 0.25F)) : var6, var8)
               );
            }
            break;
         default:
            this.g(var1, var3 - var5 * 0.1F, var4 - var5 * 0.5F, var3 + var5 * 0.1F, var4 + var5 * 0.3F, var5 * 0.06F, c(var6, var8));
            this.b(var1, var3, var4 + var5 * 0.44F, var5 * 0.1F, c(var7, var8));
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.BoolSetting var2, String var3, int var4, int var5, int var6, int var7, boolean var8, float var9) {
      float var10 = this.a(new ClickGuiScreen.I_g("edbtn", var2), var8, 16.0F, 7.0F);
      this.a(
         var1,
         var4,
         var5,
         var6,
         var7,
         g(8.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_b, 0.25F + 0.25F * var10), 0.3F + 0.08F * var10), var9),
         c(d(-16777216, 0.22F), var9)
      );
      this.d(var1, var4, var5, var6, var7, g(8.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, 0.4F + 0.6F * var10), 0.14F + 0.4F * var10), var9));
      float var11 = var7 - var5 - 4.0F;
      float var12 = var4 + 3.0F;
      float var13 = var5 + 2.0F;
      this.a(var1, var12, var13, var12 + var11, var13 + var11, g(5.0F), c(d(-16777216, 0.35F), var9), c(d(-16777216, 0.25F), var9));
      this.d(var1, var12, var13, var12 + var11, var13 + var11, g(5.0F), c(d(j(f_b), 0.18F + 0.2F * var10), var9));
      int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(j(f_b), -1, 0.3F * var10);
      this.a(var1, var3, var12 + var11 / 2.0F, var13 + var11 / 2.0F, var11 * 0.62F, var14, a(f_j, 0.6F), var9);
      float var15 = var12 + var11 + 7.0F;
      this.c(
         var1,
         com.duelsenjoyer.client.Lang.a("Open"),
         Math.round(var15),
         (var5 + var7) / 2 - 3,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, 0.4F + 0.6F * var10), var9)
      );
      this.a(var1, "edit", var6 - 8.0F, (var5 + var7) / 2.0F, 7.0F, a(j(f_b), 0.7F + 0.3F * var10), a(f_b, 0.5F), var9);
   }

   private static int a(int var0, float var1) {
      return d(var0, (var0 >>> 24) / 255.0F * Math.max(0.0F, Math.min(1.0F, var1)));
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10) {
      if (var8 > 0.01F) {
         this.b(var1, var3, var4, 9.0F, c(d(var6, 0.2F * var8), var10));
      }

      this.b(var1, var2, var3, var4, var5, 1.0F + 0.1F * var8, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, var7, Math.max(var8, var9)), var10));
   }

   private int a(GuiGraphicsExtractor var1, String var2, String[] var3, int var4, int var5, int var6, int var7, int var8, float var9, IntConsumer var10) {
      byte var11 = 20;
      int[] var12 = new int[var3.length];
      int var13 = 4;

      for (int var14 = 0; var14 < var3.length; var14++) {
         var12[var14] = this.b(var3[var14]) + 18;
         var13 += var12[var14];
      }

      int var25 = var5 - var13;
      this.a(var1, var25, var6, var5, var6 + var11, g(10.0F), c(d(-16777216, 0.3F), var9), c(d(-16777216, 0.2F), var9));
      this.d(var1, var25, var6, var5, var6 + var11, g(10.0F), c(d(-1, 0.08F), var9));
      int var15 = var25 + 2;

      for (int var16 = 0; var16 < var4; var16++) {
         var15 += var12[var16];
      }

      float var26 = this.a(new ClickGuiScreen.I_g("segx", var2), var15, 18.0F);
      float var17 = this.a(new ClickGuiScreen.I_g("segw", var2), var12[var4], 18.0F);
      this.a(var1, var26 + var17 / 2.0F, var6 + var11 / 2.0F + 1.0F, var17 * 0.55F, c(d(f_b, 0.22F), var9));
      this.c(
         var1,
         var26,
         var6 + 2,
         var26 + var17,
         var6 + var11 - 2,
         g(8.0F),
         c(d(f_b, 0.55F), var9),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.6F), 0.42F), var9)
      );
      this.d(var1, var26, var6 + 2, var26 + var17, var6 + var11 - 2, g(8.0F), c(d(j(f_b), 0.45F), var9));
      int var18 = var25 + 2;

      for (int var19 = 0; var19 < var3.length; var19++) {
         int var20 = var18;
         int var21 = var12[var19];
         boolean var22 = a(var7, var8, var20, var6, var20 + var21, var6 + var11);
         float var23 = this.a(new ClickGuiScreen.I_g("seg" + var19, var2), var22);
         this.a(
            var1,
            var3[var19],
            var20 + var21 / 2.0F,
            var6 + var11 / 2.0F,
            c(var19 == var4 ? -1 : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var23), var9),
            var19 == var4
         );
         int var24 = var19;
         this.a(var20, var6 + 2, var20 + var21, var6 + var11 - 2, g(8.0F), var3x -> {
            if (var24 != var4) {
               var10.accept(var24);
               a("tab");
            }
         });
         var18 += var21;
      }

      return var25;
   }

   private void a(
      GuiGraphicsExtractor var1, String var2, String var3, int var4, int var5, int var6, boolean var7, int var8, int var9, float var10, IntConsumer var11
   ) {
      boolean var12 = a(var8, var9, var4, var5, var4 + var6, var5 + var6);
      float var13 = this.a(new ClickGuiScreen.I_g("ib", var2), var12);
      float var14 = this.a(new ClickGuiScreen.I_g("ibon", var2), var7);
      float var15 = Math.max(var13, var14);
      this.a(
         var1,
         var4,
         var5,
         var4 + var6,
         var5 + var6,
         g(9.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_b, 0.5F * var14), 0.28F + 0.1F * var14), var10),
         c(d(-16777216, 0.2F), var10)
      );
      this.d(var1, var4, var5, var4 + var6, var5 + var6, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var15), 0.08F + 0.32F * var15), var10));
      this.b(var1, var3, var4 + var6 / 2.0F, var5 + var6 / 2.0F, 10.0F, 1.0F + 0.08F * var13, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var15), var10));
      this.a(var4, var5, var4 + var6, var5 + var6, g(9.0F), var11);
   }

   private void a(
      GuiGraphicsExtractor var1,
      String var2,
      String var3,
      String var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      float var12,
      IntConsumer var13
   ) {
      boolean var14 = a(var10, var11, var5, var6, var7, var8);
      float var15 = this.a(new ClickGuiScreen.I_g("sb", var2), var14);
      this.a(
         var1,
         var5,
         var6,
         var7,
         var8,
         g(9.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var9, var15), 0.06F + 0.08F * var15), var12),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var9, var15), 0.03F + 0.05F * var15), var12)
      );
      this.d(var1, var5, var6, var7, var8, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var9, var15), 0.1F + 0.3F * var15), var12));
      int var16 = this.j(var4) + (var3 != null ? 14 : 0);
      float var17 = (var5 + var7) / 2.0F - var16 / 2.0F;
      if (var3 != null) {
         this.a(var1, var3, var17, (var6 + var8) / 2.0F - 4.5F, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, j(var9), var15), var12));
         var17 += 14.0F;
      }

      this.a(var1, var4, var17 + this.j(var4) / 2.0F, (var6 + var8) / 2.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var15), var12), true);
      this.a(var5, var6, var7, var8, g(9.0F), var13);
   }

   private int a(
      GuiGraphicsExtractor var1, String var2, String var3, boolean var4, int var5, int var6, int var7, int var8, int var9, float var10, Runnable var11
   ) {
      int var12 = this.b(var3) + 14;
      if (var5 + var12 > var7) {
         return var5;
      }

      boolean var13 = a(var8, var9, var5, var6, var5 + var12, var6 + 16);
      float var14 = this.a(new ClickGuiScreen.I_g("chip", var2), var13);
      float var15 = this.a(new ClickGuiScreen.I_g("chipsel", var2), var4);
      if (var15 > 0.01F) {
         this.c(var1, var5, var6, var5 + var12, var6 + 16, g(8.0F), c(d(f_b, 0.5F * var15), var10), c(d(f_m, 0.32F * var15), var10));
      }

      this.a(
         var1,
         var5,
         var6,
         var5 + var12,
         var6 + 16,
         g(8.0F),
         c(d(-1, (0.05F + 0.05F * var14) * (1.0F - var15)), var10),
         c(d(-1, (0.025F + 0.03F * var14) * (1.0F - var15)), var10)
      );
      this.d(
         var1,
         var5,
         var6,
         var5 + var12,
         var6 + 16,
         g(8.0F),
         c(d(var15 > 0.5F ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var14), 0.08F + 0.25F * Math.max(var14, var15)), var10)
      );
      this.a(var1, var3, var5 + var12 / 2.0F, var6 + 8.0F, c(var4 ? -1 : com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var14), var10), false);
      if (var11 != null) {
         this.b(var5, var6, var5 + var12, var6 + 16, var5, var6, var5 + var12, var6 + 16, g(8.0F), var1x -> var11.run());
      }

      return var5 + var12 + 5;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, long var4, float var6) {
      for (int var7 = 0; var7 < 3; var7++) {
         float var8 = 0.5F + 0.5F * (float)Math.sin(var4 / 170.0 - var7 * 0.9);
         this.b(var1, var2 + (var7 - 1) * 6.0F, var3 - 1.5F * var8, 1.7F, c(d(j(f_b), 0.3F + 0.7F * var8), var6));
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, String var3, int var4, int var5, int var6, float var7, Runnable var8) {
      int var9 = this.r();
      int var10 = this.f_by + 15;
      boolean var11 = a(var5, var6, var9, var10, var9 + 28, var10 + 28);
      float var12 = this.a((Object)"back", var11);
      this.a(
         var1,
         var9,
         var10,
         var9 + 28,
         var10 + 28,
         g(9.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var12), 0.09F + 0.2F * var12), var7),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_m, var12), 0.04F + 0.1F * var12), var7)
      );
      this.d(var1, var9, var10, var9 + 28, var10 + 28, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var12), 0.08F + 0.35F * var12), var7));
      this.a(var1, "back", var9 + 7 - 2.0F * var12, var10 + 7, 14.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var12), var7));
      this.a(var9, var10, var9 + 28, var10 + 28, g(9.0F), var1x -> var8.run());
      int var13 = var4 - var9 - 42;
      String var14 = var2;

      while (var14.length() > 1 && this.k(var14) > var13) {
         var14 = var14.substring(0, var14.length() - 2) + "…";
         if (var14.length() <= 2) {
            break;
         }
      }

      this.e(var1, var14, var9 + 38, var10 + 2, c(f_i, var7));
      this.a(var1, this.b(var3, var13), var9 + 38, var10 + 18, c(f_k, var7));
      this.a(var1, this.r(), this.s(), this.f_by + 51, 0.09F, var7);
   }

   private boolean a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, int var5, long var6, float var8) {
      long var9 = System.currentTimeMillis() - var2.f_W;
      if (var2.f_U != null && var9 <= 4500L && var9 >= 0L) {
         float var11 = Math.min(1.0F, (float)var9 / 180.0F);
         float var12 = e(var11) * Math.min(1.0F, (float)(4500L - var9) / 600.0F);
         int var13 = var4 + Math.round(3.0F * (1.0F - var11));
         int var14 = var2.f_V ? -34168 : j(f_b);
         this.a(var1, var3 + 4, var13 + 4.0F, 7.0F, c(d(var14, 0.5F), var8 * var12));
         this.b(var1, var3 + 4, var13 + 4.0F, 2.0F, c(var14, var8 * var12));
         this.a(var1, this.b(var2.f_U, var5 - var3 - 14), var3 + 11, var13, c(var2.f_V ? -18240 : f_j, var8 * var12));
         return true;
      } else {
         return false;
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, Runnable var3, int var4, int var5, long var6, float var8) {
      boolean var9 = "offline".equals(var2);
      float var10 = this.b(0, var6);
      float var11 = var8 * var10;
      int var12 = (this.f_bt + this.f_bv) / 2;
      float var13 = (float)Math.sin(var6 / 700.0) * 2.0F;
      float var14 = this.f_bu + 14 + var13 + (1.0F - var10) * 8.0F;
      this.a(var1, var12, var14 + 10.0F, 28.0F, c(d(-41862, 0.13F), var11));
      this.a(var1, var9 ? "power" : "shield-alert", var12 - 10, var14, 20.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -30059, 0.35F), 0.85F), var11));
      int var15 = this.f_bu + 44;
      this.a(var1, var9 ? com.duelsenjoyer.client.Lang.a("Hub offline") : com.duelsenjoyer.client.Lang.a("Hub error"), var12, var15 + 4.0F, c(f_i, var11), true);
      String var16 = var9 ? com.duelsenjoyer.client.Lang.a("The hub can't be reached right now.") : var2;
      this.a(var1, this.b(var16, this.f_bv - this.f_bt - 20), var12, var15 + 18.0F, c(f_k, var11), false);
      this.a(var1, this.b(com.duelsenjoyer.client.util.hub.HubA.f_e.get(), this.f_bv - this.f_bt - 20), var12, var15 + 30.0F, c(d(f_k, 0.55F), var11), false);
      int var17 = Math.max(120, this.j(com.duelsenjoyer.client.Lang.a("Retry")) + 50);
      int var18 = var15 + 44;
      this.a(
         var1,
         "hubretry",
         "refresh",
         com.duelsenjoyer.client.Lang.a("Retry"),
         "",
         "",
         var12 - var17 / 2,
         var18,
         var12 + var17 / 2,
         var18 + 26,
         f_b,
         true,
         false,
         0L,
         0L,
         false,
         var4,
         var5,
         var6,
         var11,
         var1x -> {
            var3.run();
            a("tab");
         }
      );
   }

   private void a(GuiGraphicsExtractor var1, String var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      Identifier var11 = com.duelsenjoyer.client.util.hub.HubD.a(var2);
      float var12 = (var3.hashCode() & 65535) / 65535.0F;
      int var13 = 0xFF000000 | Color.HSBtoRGB(var12, 0.55F, 0.8F);
      int var14 = 0xFF000000 | Color.HSBtoRGB(var12 + 0.13F, 0.6F, 0.42F);
      long var15 = com.duelsenjoyer.client.util.hub.HubD.b(var2);
      float var17 = var11 == null ? 0.0F : e((float)(System.currentTimeMillis() - var15) / com.duelsenjoyer.client.theme.ThemeManager.a(380.0F));
      if (var17 < 1.0F) {
         this.a(
            var1,
            var4,
            var5,
            var6,
            var7,
            var9,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var13, f_b, 0.35F), 0.5F), var10),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var14, f_m, 0.3F), 0.42F), var10)
         );
         float var18 = Math.min(22.0F, (var7 - var5) * 0.45F);
         this.b(
            var1,
            var2 == null ? "layers" : "palette",
            (var4 + var6) / 2.0F,
            (var5 + var7) / 2.0F,
            var18,
            1.0F + 0.06F * var8,
            c(d(-1, 0.55F * (1.0F - var17)), var10)
         );
      }

      if (var11 != null) {
         float var24 = this.f_J;
         float var19 = Math.round(var4 * var24) / var24;
         float var20 = Math.round(var5 * var24) / var24;
         float var21 = Math.round(var6 * var24) / var24;
         float var22 = Math.round(var7 * var24) / var24;
         Matrix3x2fStack var23 = var1.pose();
         var23.pushMatrix();
         var23.translate(var19, var20);
         var23.scale((var21 - var19) / 320.0F, (var22 - var20) / 160.0F);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var11, 0, 0, 0.0F, 0.0F, 320, 160, 320, 160, 320, 160, c(d(-1, var17), var10));
         var23.popMatrix();
      }

      this.d(var1, var4, var5, var6, var7, var9, c(d(-1, 0.07F + 0.06F * var8), var10));
   }

   private static String o(int var0) {
      if (var0 < 1000) {
         return i(Math.max(0, var0));
      } else {
         return var0 < 1000000 ? String.format(Locale.ROOT, "%.1fk", var0 / 1000.0) : String.format(Locale.ROOT, "%.1fM", var0 / 1000000.0);
      }
   }

   private static String c(long var0) {
      if (var0 <= 0L) {
         return "";
      } else {
         long var2 = Math.max(0L, (System.currentTimeMillis() - var0) / 1000L);
         if (var2 < 60L) {
            return com.duelsenjoyer.client.Lang.a("now");
         } else if (var2 < 3600L) {
            return var2 / 60L + "m";
         } else if (var2 < 86400L) {
            return var2 / 3600L + "h";
         } else if (var2 < 2592000L) {
            return var2 / 86400L + "d";
         } else {
            return var2 < 31536000L ? var2 / 2592000L + "mo" : var2 / 31536000L + "y";
         }
      }
   }

   private List<String> d(String var1, int var2) {
      String var3 = var2 + "|" + var1;
      List<String> var4 = this.f_dv.get(var3);
      if (var4 != null) {
         return var4;
      }

      var4 = new ArrayList<>();

      for (String var8 : var1.split("\n")) {
         String var9 = "";

         for (String var13 : var8.split(" ")) {
            String var14 = var9.isEmpty() ? var13 : var9 + " " + var13;
            if (this.b(var14) <= var2) {
               var9 = var14;
            } else {
               if (!var9.isEmpty()) {
                  var4.add(var9);
               }

               var9 = var13;

               while (var9.length() > 1 && this.b(var9) > var2) {
                  int var15 = var9.length() - 1;

                  while (var15 > 1 && this.b(var9.substring(0, var15)) > var2) {
                     var15--;
                  }

                  var4.add(var9.substring(0, var15));
                  var9 = var9.substring(var15);
               }
            }
         }

         var4.add(var9);
      }

      if (this.f_dv.size() > 64) {
         this.f_dv.clear();
      }

      this.f_dv.put(var3, var4);
      return var4;
   }

   private int a(GuiGraphicsExtractor var1, String var2, String var3, int var4, int var5, int var6, float var7) {
      this.a(var1, var2, var4, var5 - 0.5F, 8.0F, c(var6, var7));
      this.a(var1, var3, var4 + 11, var5, c(var6, var7));
      return var4 + 11 + this.b(var3) + 9;
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, long var5, float var7) {
      var2.a();
      int var8 = this.r();
      int var9 = this.s();
      int var10 = this.u();
      this.a(var1, "hubgear", "gear", var9 - 22, var10, 22, this.f_dq, var3, var4, var7, var1x -> {
         this.f_dq = !this.f_dq;
         a(this.f_dq ? "on" : "off", 1.1F, 0.8F);
      });
      int var11 = this.a(var1, var2, var9 - 28, var10, var3, var4, var5, var7);
      this.a(var1, var2, var8, var10, var11 - 6, var3, var4, var5, var7);
      var10 += 28;
      float var12 = this.a((Object)"hubgearopen", this.f_dq);
      if (var12 > 0.01F) {
         int var13 = Math.round(48.0F * e(var12));
         e(var1).enableScissor(var8 - 4, var10, var9 + 4, var10 + var13);
         this.a(var8, var10, var9, var10 + var13);
         float var14 = var7 * var12;
         this.a(var1, var8, var10, var9, var10 + 44, g(12.0F), c(d(-1, 0.05F), var14), c(d(-1, 0.022F), var14));
         this.d(var1, var8, var10, var9, var10 + 44, g(12.0F), c(d(-1, 0.08F), var14));
         this.a(var1, com.duelsenjoyer.client.util.hub.HubA.f_e, var8 + 6, var10 + 2, var9 - 6, var3, var4, var5, var14);
         this.a(
            var1,
            this.b(com.duelsenjoyer.client.Lang.a("Public sharing needs this server reachable from the internet."), var9 - var8 - 22),
            var8 + 16,
            var10 + 29,
            c(f_k, var14)
         );
         e(var1).disableScissor();
         var10 += var13 + (var12 > 0.5F ? 6 : 0);
      }

      if (!var2.f_e.isEmpty() || var2.f_m != null) {
         this.a(var8, var10, var9, var10 + 16);
         int var18 = this.a(var1, "#all", com.duelsenjoyer.client.Lang.a("All"), var2.f_m == null, var8, var10, var9, var3, var4, var7, () -> {
            if (var2.f_m != null) {
               var2.b((String)null);
               this.Z();
               a("tab");
            }
         });

         for (String var15 : var2.f_e) {
            int var16 = this.a(var1, "#" + var15, "#" + var15, var15.equals(var2.f_m), var18, var10, var9, var3, var4, var7, () -> {
               var2.b(var15);
               this.Z();
               a("tab");
            });
            if (var16 == var18) {
               break;
            }

            var18 = var16;
         }

         var10 += 22;
      }

      boolean var19 = var2.f_l.isEmpty() && var2.f_m == null;
      this.a(
         var1,
         var2.f_d,
         ClickGuiScreen.I_d::a,
         false,
         var2.f_g,
         var2.b(),
         var2.f_i,
         var2::c,
         var2.d(),
         var2.f_h,
         var2::e,
         "users",
         var19 ? com.duelsenjoyer.client.Lang.a("No configs shared yet – be the first!") : com.duelsenjoyer.client.Lang.a("No configs found."),
         var19 ? () -> this.a(ClickGuiScreen.I_e.LOCAL) : null,
         com.duelsenjoyer.client.Lang.a("Share one of your configs"),
         var2x -> {
            var2.a(var2x);
            this.a(ClickGuiScreen.I_e.DETAIL);
         },
         var2::b,
         var10,
         var3,
         var4,
         var5,
         var7
      );
   }

   private int a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      String var10 = com.duelsenjoyer.client.Lang.a(var2.f_k.label);
      int var11 = this.b(var10) + 36;
      int var12 = var3 - var11;
      boolean var13 = a(var5, var6, var12, var4, var3, var4 + 22);
      float var14 = this.a((Object)"hubsort", var13);
      this.a(
         var1,
         var12,
         var4,
         var3,
         var4 + 22,
         g(9.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_b, 0.3F * var14), 0.3F), var9),
         c(d(-16777216, 0.2F), var9)
      );
      this.d(var1, var12, var4, var3, var4 + 22, g(9.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var14), 0.08F + 0.32F * var14), var9));
      this.a(var1, "chart", var12 + 7, var4 + 6.5F, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), 0.5F + 0.5F * var14), var9));
      long[] var15 = this.f_aW.get("hubsort");
      float var16 = var15 == null ? 1.0F : e(c((float)(var7 - var15[0]) / com.duelsenjoyer.client.theme.ThemeManager.a(220.0F)));
      float var17 = var15 == null ? 1.0F : (float)var15[1];
      if (var16 < 1.0F) {
         this.d(var1, var12, var4, var3, var4 + 22, g(9.0F), c(d(j(f_b), 0.6F * (1.0F - var16)), var9));
      }

      this.a(
         var1,
         var10,
         var12 + 20 + Math.round((1.0F - var16) * 6.0F * var17),
         var4 + 7,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var14), var9 * (0.3F + 0.7F * var16))
      );
      this.a(var1, "chevron", var3 - 13, var4 + 7, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var14), var9));
      if (var13) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click: next sort order  ·  Right click: previous");
      }

      this.a(var12, var4, var3, var4 + 22, g(9.0F), var2x -> {
         int var3x = var2x == 1 ? -1 : 1;
         com.duelsenjoyer.client.util.hub.HubE.I_c[] var4x = com.duelsenjoyer.client.util.hub.HubE.I_c.values();
         var2.a(var4x[(var2.f_k.ordinal() + var3x + var4x.length) % var4x.length]);
         this.f_aW.put("hubsort", new long[]{Util.getMillis(), var3x});
         this.Z();
         a("tab", var3x > 0 ? 1.05F : 0.95F, 0.85F);
      });
      return var12;
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      boolean var11 = !var2.f_l.isEmpty();
      boolean var12 = this.c((Object)"hubq");
      float var13 = this.a(var1, "hubq", var3, var4, var5, var4 + 22, g(9.0F), a(var6, var7, var3, var4, var5, var4 + 22), var12, var10);
      float var14 = Math.max(var13, this.a((Object)"hubq", var11));
      this.a(var1, "search", var3 + 8, var4 + 6.5F, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var14), var10));
      this.a(
         var1,
         "hubq",
         var11 ? this.g(var2.f_l, var5 - var3 - 44) : "",
         this.b(com.duelsenjoyer.client.Lang.a("Type to search name, tag or author…"), var5 - var3 - 30),
         var3 + 22,
         var4 + 7,
         var13,
         c(f_i, var10),
         c(f_k, var10),
         var10
      );
      this.c(var3, var4, var5, var4 + 22, var1x -> this.d((Object)"hubq"));
      if (var11) {
         boolean var15 = a(var6, var7, var5 - 19, var4, var5, var4 + 22);
         float var16 = this.a((Object)"hubqclear", var15);
         this.a(var1, "close", var5 - 15, var4 + 7, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -25948, var16), var10));
         this.a(var5 - 19, var4, var5, var4 + 22, var5 - 18, var4 + 4, var5 - 4, var4 + 18, 7.0F, var2x -> {
            var2.a("");
            this.aa();
            this.d((Object)"hubq");
            a("off", 1.1F, 0.8F);
         });
      }
   }

   private void b(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, long var5, float var7) {
      var2.g();
      this.a(
         var1,
         var2.f_x,
         ClickGuiScreen.I_d::a,
         var2.f_y,
         var2.f_z,
         var2::f,
         var2.f_A,
         var2.f_B,
         "send",
         com.duelsenjoyer.client.Lang.a("Publish a config"),
         () -> this.a(ClickGuiScreen.I_e.LOCAL),
         "send",
         com.duelsenjoyer.client.Lang.a("You haven't published a config yet."),
         com.duelsenjoyer.client.Lang.a("Use the send icon next to a local config."),
         var2x -> {
            var2.a(var2x);
            this.a(ClickGuiScreen.I_e.DETAIL);
         },
         var2x -> {
            var2.e(var2x);
            this.a(ClickGuiScreen.I_e.PUBLISH);
         },
         var1x -> {
            if (var2.d(var1x)) {
               a("off", 0.8F, 1.0F);
            } else {
               a("tick", 0.7F, 0.9F);
            }
         },
         var3,
         var4,
         var5,
         var7
      );
   }

   private void c(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, long var5, float var7) {
      com.duelsenjoyer.client.util.hub.HubB var8 = var2.f_n;
      boolean var9 = com.duelsenjoyer.client.util.hub.HubA.a(var8.f_a);
      boolean var10 = var8.f_a.equals(var2.f_A) && System.currentTimeMillis() - var2.f_B < 3000L;
      long var11 = var8.f_a.equals(var2.f_v) ? var2.f_u : 0L;
      long var13 = var2.f_t ? var2.f_W : 0L;
      this.a(
         var1,
         ClickGuiScreen.I_d.a(var8),
         var9,
         var2.f_p,
         var2.f_s,
         var11,
         var13,
         var2.f_q,
         var2.f_r,
         var2.f_w,
         var10,
         var3,
         var4,
         var5,
         var7,
         this::J,
         () -> var2.b(var8),
         () -> var2.c(var8.f_e),
         () -> var2.c(var8),
         () -> {
            var2.e(var8);
            this.a(ClickGuiScreen.I_e.PUBLISH);
         },
         () -> {
            if (var2.d(var8)) {
               a("off", 0.8F, 1.0F);
            } else {
               a("tick", 0.7F, 0.9F);
            }
         },
         var2x -> {
            var2.b(var2x);
            this.a(ClickGuiScreen.I_e.BROWSE);
         }
      );
   }

   private void d(GuiGraphicsExtractor var1, com.duelsenjoyer.client.util.hub.HubE var2, int var3, int var4, long var5, float var7) {
      long var8 = System.currentTimeMillis();
      if (this.f_dB != 0L && var8 >= this.f_dB) {
         this.a(ClickGuiScreen.I_e.MINE);
      } else {
         if (this.f_dB == 0L) {
            this.f_dH = var2.f_G != null;
            this.f_dD = this.f_dH ? com.duelsenjoyer.client.Lang.a("Edit upload") : com.duelsenjoyer.client.Lang.a("Publish config");
            this.f_dE = this.f_dH
               ? com.duelsenjoyer.client.Lang.a("Change how your upload looks on the hub.")
               : com.duelsenjoyer.client.Lang.a("Share \"%s\" with the community.", var2.f_C == null ? "" : var2.f_C);
         }

         List var10 = this.f_du;
         var10.clear();
         var10.add("hub:image");

         for (com.duelsenjoyer.client.setting.Setting var12 : var2.f_Q) {
            if (var12.isVisible()) {
               var10.add(var12);
            }
         }

         this.a(var1, var2, this.f_dD, this.f_dE, this::J, var10, this.a(var2), var2.h(), var2.f_I, var2.f_E, var2.f_F, this.f_dH, () -> var2.a(() -> {
            this.f_dB = System.currentTimeMillis() + 1300L;
            a("on", 1.1F, 1.0F);
         }), var3, var4, var5, var7);
      }
   }

   private void f(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      com.duelsenjoyer.client.util.hub.HubE var10 = com.duelsenjoyer.client.util.hub.HubE.f_a;
      int var11 = var3 + 90 - 8;
      this.a(var1, var2, var3, var4, var11, g(12.0F), c(d(-1, 0.05F), var9), c(d(-1, 0.022F), var9));
      this.d(var1, var2, var3, var4, var11, g(12.0F), c(d(-1, 0.08F), var9));
      int var12 = Math.min((var11 - var3 - 12) * 2, (var4 - var2) / 2);
      int var13 = var12 / 2;
      int var14 = var2 + 6;
      int var15 = var3 + (var11 - var3 - var13) / 2;
      boolean var16 = var10.f_S != null;
      boolean var17 = a(var5, var6, var14, var15, var14 + var12, var15 + var13) && var6 >= this.f_bu && var6 < this.f_bw;
      float var18 = this.a((Object)"hubimgbox", var17);
      if (var16) {
         this.a(var1, var10.f_S, "preview", var14, var15, var14 + var12, var15 + var13, var18, g(7.0F), var9);
      } else {
         this.a(
            var1,
            var14,
            var15,
            var14 + var12,
            var15 + var13,
            g(7.0F),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var18), 0.04F + 0.05F * var18), var9),
            c(d(-1, 0.02F), var9)
         );
         this.d(var1, var14, var15, var14 + var12, var15 + var13, g(7.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var18), 0.1F + 0.25F * var18), var9));
         this.b(
            var1,
            "palette",
            var14 + var12 / 2.0F,
            var15 + var13 / 2.0F - 5.0F,
            16.0F,
            1.0F + 0.08F * var18,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var18), var9)
         );
         this.a(
            var1,
            com.duelsenjoyer.client.Lang.a("Add picture"),
            var14 + var12 / 2.0F,
            var15 + var13 / 2.0F + 12.0F,
            c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_i, var18), var9),
            false
         );
      }

      this.b(var14, var15, var14 + var12, var15 + var13, var14, var15, var14 + var12, var15 + var13, g(7.0F), var1x -> {
         if (var1x == 1 && var10.f_S != null) {
            var10.i();
            a("off", 0.85F, 0.9F);
         } else {
            var10.j();
         }
      });
      int var19 = var14 + var12 + 10;
      int var20 = var4 - var19 - 8;
      this.c(var1, com.duelsenjoyer.client.Lang.a("Picture"), var19, var15 + 2, c(f_i, var9));
      this.a(var1, this.b(com.duelsenjoyer.client.Lang.a("PNG or JPG, max 1 MB. Shown 2:1."), var20), var19, var15 + 15, c(f_k, var9));
      int var21 = var15 + var13 - 20;
      String var22 = var10.f_T
         ? com.duelsenjoyer.client.Lang.a("Opening…")
         : (var16 ? com.duelsenjoyer.client.Lang.a("Change…") : com.duelsenjoyer.client.Lang.a("Choose…"));
      int var23 = this.j(var22) + 26;
      if (var19 + var23 <= var4 - 6) {
         this.a(var1, "hubpick", null, var22, var19, var21, var19 + var23, var21 + 20, f_b, var5, var6, var9, var1x -> var10.j());
         if (var16) {
            String var24 = com.duelsenjoyer.client.Lang.a("Remove");
            int var25 = this.j(var24) + 22;
            if (var19 + var23 + 6 + var25 <= var4 - 6) {
               this.a(var1, "hubunpick", null, var24, var19 + var23 + 6, var21, var19 + var23 + 6 + var25, var21 + 20, -41862, var5, var6, var9, var1x -> {
                  var10.i();
                  a("off", 0.85F, 0.9F);
               });
            }
         }
      }

      if (var17) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click: choose a picture  ·  Right click: remove it");
      }
   }

   private void l(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      if (this.f_dt) {
         this.m(var1, var2, var3, var4, var6);
      } else {
         this.a(var1, "users", com.duelsenjoyer.client.Lang.a("Friends"), com.duelsenjoyer.client.Lang.a("Players your modules leave alone."), this.t(), var6);
         int var7 = this.r();
         int var8 = this.s();
         int var9 = this.u();
         this.a(
            var1,
            "friend",
            var2,
            var3,
            var7,
            var9,
            var8,
            this.f_bm,
            com.duelsenjoyer.client.Lang.a("Name…"),
            com.duelsenjoyer.client.Lang.a("Add"),
            this::P,
            var6
         );
         List var10 = com.duelsenjoyer.client.util.FriendsManager.a().f_a.get();
         byte var11 = 30;
         this.a(var7, var9 + 32, var8, this.f_bA - 42);
         this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var10.size() * var11)));
         this.E();
         e(var1).enableScissor(var7 - 2, this.f_bu, var8 + 2, this.f_bw);
         int var12 = 0;
         int var13 = com.duelsenjoyer.client.util.FriendsManager.e() ? com.duelsenjoyer.client.util.FriendsManager.d() : j(f_b);

         for (int var14 = 0; var14 < var10.size(); var14++) {
            String var15 = String.valueOf(var10.get(var14));
            int var16 = this.f_bu + var14 * var11 - Math.round(this.f_v);
            int var17 = var16 + var11 - 5;
            if (var17 >= this.f_bu && var16 <= this.f_bw) {
               float var18 = var6 * this.a(var1, var12++, var4);
               boolean var19 = a(var2, var3, var7, var16, var8, var17) && var3 >= this.f_bu && var3 < this.f_bw;
               float var20 = this.a(new ClickGuiScreen.I_g("fr", var15), var19);
               this.a(var1, var7, var16, var8, var17, false, var20, var18);
               float var21 = var16 + (var17 - var16) / 2.0F;
               float var22 = var8 - 14.0F;
               if (com.duelsenjoyer.client.util.FriendsManager.c()) {
                  this.a(var1, var7 + 15, var21, 10.0F, c(d(com.duelsenjoyer.client.util.FriendsManager.b(), 0.3F + 0.15F * var20), var18));
               }

               this.b(var1, "user", var7 + 15 + 1.5F * var20, var21, 12.0F, 1.0F, c(var13, var18));
               this.a(var1, this.b(var15, var8 - var7 - 56), var7 + 28 + Math.round(1.5F * var20), Math.round(var21 - 4.408125F), c(var19 ? f_i : f_j, var18));
               boolean var23 = a(var2, var3, Math.round(var22 - 11.0F), var16, var8, var17);
               float var24 = this.a(new ClickGuiScreen.I_g("frdel", var15), var23);
               this.a(var1, "close", var22, var21, 9.0F, -45730, -30059, var24, 0.0F, var18);
               var1.pose().popMatrix();
               this.b(Math.round(var22 - 11.0F), var16, var8, var17, var22 - 9.0F, var21 - 9.0F, var22 + 9.0F, var21 + 9.0F, 9.0F, var1x -> {
                  com.duelsenjoyer.client.util.FriendsManager.a().f_a.c(var15);
                  com.duelsenjoyer.client.ConfigManager.b();
                  a("off", 0.85F, 1.0F);
               });
            }
         }

         if (var10.isEmpty()) {
            this.a(var1, "users", com.duelsenjoyer.client.Lang.a("No friends added yet."), var4, var6);
         }

         e(var1).disableScissor();
         this.a(var1, var10.size() * var11, var6);
         this.b(var1, var10.size() * var11, var6);
         int var25 = this.f_bA - 34;
         int var26 = 0;

         for (com.duelsenjoyer.client.util.FriendsManager.I_a var33 : com.duelsenjoyer.client.util.FriendsManager.I_a.values()) {
            if (com.duelsenjoyer.client.util.FriendsManager.a(var33)) {
               var26++;
            }
         }

         int var28 = com.duelsenjoyer.client.util.FriendsManager.I_a.values().length;
         String var30 = com.duelsenjoyer.client.Lang.a("Friend settings");
         int var32 = this.j(var30) + 40;
         this.b(
            var1,
            var26 == var28 ? "shield" : (var26 == 0 ? "shield-off" : "shield-alert"),
            var7 + 4.5F,
            var25 + 11.0F,
            9.0F,
            1.0F,
            c(var26 == var28 ? j(f_b) : f_k, var6)
         );
         this.a(
            var1,
            this.b(com.duelsenjoyer.client.Lang.a("Protected from %s of %s things", var26, var28), var8 - var32 - var7 - 24),
            var7 + 13,
            var25 + 7,
            c(f_k, var6)
         );
         this.a(var1, "friendopts", "sliders", var30, var8 - var32, var25, var8, var25 + 22, f_b, var2, var3, var6, var1x -> {
            this.ac();
            this.f_dt = true;
            this.Z();
            a("tab", 1.08F, 0.95F);
         });
      }
   }

   private void m(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      this.a(
         var1,
         com.duelsenjoyer.client.Lang.a("Friend settings"),
         com.duelsenjoyer.client.Lang.a("How friends look and what never targets them."),
         this.t(),
         var2,
         var3,
         var6,
         () -> {
            this.ac();
            this.f_B = null;
            this.f_dt = false;
            this.Z();
            a("tab", 0.9F, 0.95F);
         }
      );
      List var7 = this.f_du;
      var7.clear();
      var7.add("friend:preview");

      for (com.duelsenjoyer.client.setting.SettingGroup var9 : com.duelsenjoyer.client.util.FriendsManager.f_b) {
         int var10 = var7.size();
         var7.add(var9);

         for (com.duelsenjoyer.client.setting.Setting var12 : var9) {
            if (var12.isVisible()) {
               var7.add(var12);
            }
         }

         if (var7.size() == var10 + 1) {
            var7.remove(var10);
         }
      }

      this.a(this.r(), this.u() - 4, this.s(), this.f_bA - 12);
      this.a(var1, var7, var2, var3, var4, var6);
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, int var4, long var5, float var7) {
      int var8 = var3 + 74 - 8;
      List var9 = com.duelsenjoyer.client.util.FriendsManager.a().f_a.get();
      String var10 = var9.isEmpty() ? "Friend" : String.valueOf(var9.get(0));
      float var11 = (var2 + var4) / 2.0F;
      float var12 = var3 + 24;
      float var13 = var8 - 6;
      float var14 = 0.5F + 0.5F * (float)Math.sin(var5 / 900.0);
      float var15 = this.d(1.2F * (float)Math.sin(var5 / 1100.0));
      float var16 = (var12 + var13) / 2.0F + var15;
      if (com.duelsenjoyer.client.util.FriendsManager.c()) {
         this.a(var1, var11, var16, (var13 - var12) * (1.05F + 0.12F * var14), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.35F), 0.4F), var7));
         this.a(var1, var11, var16, (var13 - var12) * 0.55F, c(d(j(f_b), 0.22F + 0.08F * var14), var7));
      }

      this.a(var1, var11, var13 + 2.0F, (var13 - var12) * 0.42F, c(d(f_m, 0.18F), var7));
      this.b(var1, "user", var11, var16, (var13 - var12) * 0.8F, 1.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(j(f_b), f_m, 0.25F * var14), var7));
      int var17 = this.b(var10) + 12;
      float var18 = var3 + 6;
      this.g(var1, var11 - var17 / 2.0F, var18, var11 + var17 / 2.0F, var18 + 13.0F, g(6.5F), c(d(-16777216, 0.4F), var7));
      this.d(var1, var11 - var17 / 2.0F, var18, var11 + var17 / 2.0F, var18 + 13.0F, g(6.5F), c(d(j(f_b), 0.18F), var7));
      this.a(var1, var10, var11, var18 + 6.5F, c(com.duelsenjoyer.client.util.FriendsManager.e() ? com.duelsenjoyer.client.util.FriendsManager.d() : -1, var7), false);
      if (com.duelsenjoyer.client.util.FriendsManager.i()) {
         float var19 = var11 + var17 / 2.0F + 9.0F;
         float var20 = 1.0F + 0.1F * var14;
         this.a(var1, var19, var18 + 6.5F, 9.0F, c(d(f_m, 0.35F), var7));
         this.b(var1, "heart-fill", var19, var18 + 6.5F, 8.0F, var20, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.5F + 0.5F * var14), var7));
      }
   }

   private String a(com.duelsenjoyer.client.setting.RangeSetting var1, double var2) {
      return this.a(new ClickGuiScreen.I_g("rangev", var1), var2, Math.max(0, var1.f_e));
   }

   private String a(com.duelsenjoyer.client.setting.RangeSetting var1) {
      String var2 = var1.f_f.isEmpty() ? "" : (var1.f_f.equals("%") ? "%" : " " + var1.f_f);
      String var3 = this.a(new ClickGuiScreen.I_g("rlo", var1), var1.getMin(), Math.max(0, var1.f_e));
      String var4 = this.a(new ClickGuiScreen.I_g("rhi", var1), var1.getMax(), Math.max(0, var1.f_e));
      return var3.equals(var4) ? var3 + var2 : var3 + " – " + var4 + var2;
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.RangeSetting var2, int var3, int var4, int var5, int var6, boolean var7, float var8) {
      String var9 = var2.f_f.isEmpty() ? "" : (var2.f_f.equals("%") ? "%" : " " + var2.f_f);
      String var10 = this.a(var2, var2.f_d);
      int var11 = Math.min(84, this.b(var10 + " – " + var10 + var9) + 8);
      int var12 = var4 - var11;
      double var13 = var2.f_d - var2.f_c;
      float var15 = var13 > 0.0 ? (float)Math.max(0.0, Math.min(1.0, (var2.getMin() - var2.f_c) / var13)) : 0.0F;
      float var16 = var13 > 0.0 ? (float)Math.max(0.0, Math.min(1.0, (var2.getMax() - var2.f_c) / var13)) : 0.0F;
      boolean var17 = this.f_B == var2;
      float var18 = this.a(new ClickGuiScreen.I_g("rlo", var2), var15, var17 ? 45.0F : 16.0F);
      float var19 = this.a(new ClickGuiScreen.I_g("rhi", var2), var16, var17 ? 45.0F : 16.0F);
      float var20 = (var5 + var6) / 2.0F;
      float var21 = var3 + (var12 - var3) * var18;
      float var22 = var3 + (var12 - var3) * var19;
      float var23 = this.a(new ClickGuiScreen.I_g("rangeh", var2), var7 || var17);
      int var24 = this.f_aF;
      boolean var25 = var7 && Math.abs(var24 - var21) <= Math.abs(var24 - var22) && var24 < (var21 + var22) / 2.0F + 0.5F;
      float var26 = this.a(new ClickGuiScreen.I_g("rk0", var2), var17 ? this.f_dN == 0 || this.f_dN == 2 || this.f_dN == 3 : var25 && Math.abs(var24 - var21) < 10.0F);
      float var27 = this.a(
         new ClickGuiScreen.I_g("rk1", var2), var17 ? this.f_dN == 1 || this.f_dN == 2 || this.f_dN == 3 : !var25 && var7 && Math.abs(var24 - var22) < 10.0F
      );
      float var28 = 2.0F + 0.5F * var23;
      this.a(var1, var3, var20 - var28, var12, var20 + var28, var28, c(d(-16777216, 0.35F), var8), c(d(-1, 0.08F), var8));
      if (var22 - var21 > 0.5F) {
         float var29 = this.a(new ClickGuiScreen.I_g("rspan", var2), var17 && this.f_dN == 2);
         if (var29 > 0.01F) {
            this.a(var1, (var21 + var22) / 2.0F, var20, Math.max(8.0F, (var22 - var21) * 0.6F), c(d(f_b, 0.35F * var29), var8));
         }

         this.c(var1, var21, var20 - var28, var22, var20 + var28, var28, c(j(f_b), var8), c(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.8F), var8));
      }

      if (var26 >= var27) {
         this.a(var1, var22, var20, Math.max(var23 * 0.35F, var27), var8);
         this.a(var1, var21, var20, Math.max(var23 * 0.35F, var26), var8);
      } else {
         this.a(var1, var21, var20, Math.max(var23 * 0.35F, var26), var8);
         this.a(var1, var22, var20, Math.max(var23 * 0.35F, var27), var8);
      }

      boolean var32 = var7 && var24 > var12 + 8;
      if (!this.a(var1, (com.duelsenjoyer.client.setting.Setting<?>)var2, var12 + 8, var4, var5, var6, var32, var8)) {
         this.b(var1, this.a(var2), var4, var5 + 6, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, var32 ? f_i : j(f_b), var23), var8));
      }

      if (var32) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click the number to type an exact value  ·  Right click reset");
      } else if (var7) {
         this.f_I = com.duelsenjoyer.client.Lang.a(var2.description)
            + "  ·  "
            + com.duelsenjoyer.client.Lang.a("Drag a handle or the bar between them  ·  Right click reset");
      }

      int var30 = var3;
      int var31 = var12;
      this.d(this.j(), var5, this.k(), var6, var6x -> {
         if (var6x == 1) {
            var2.reset();
            a("off", 0.85F, 0.9F);
         } else {
            int var7x = this.f_aF;
            if (var6x == 0 && var7x >= var30 - 8) {
               if (var7x > var31 + 8) {
                  this.a(var2, this.a(var2, var2.getMin()) + " - " + this.a(var2, var2.getMax()), var2xx -> this.a(var2, var2xx));
               } else {
                  float var8x = var30 + (var31 - var30) * var15;
                  float var9x = var30 + (var31 - var30) * var16;
                  if (var9x - var8x < 3.0F && Math.abs(var7x - (var8x + var9x) / 2.0F) < 8.0F) {
                     this.f_dN = 3;
                  } else if (var7x > var8x + 5.0F && var7x < var9x - 5.0F) {
                     this.f_dN = 2;
                  } else {
                     this.f_dN = Math.abs(var7x - var8x) <= Math.abs(var7x - var9x) ? 0 : 1;
                  }

                  this.f_dO = var7x;
                  this.f_dQ = var2.getMin();
                  this.f_dR = var2.getMax();
                  float var10x = var31 > var30 ? c((float)(var7x - var30) / (var31 - var30)) : 0.0F;
                  this.f_dP = var2.f_c + var10x * (var2.f_d - var2.f_c);
                  this.f_B = var2;
                  this.f_C = var30;
                  this.f_D = var31;
                  this.f_E = null;
                  a("tick", 0.8F + 0.55F * (this.f_dN == 1 ? var16 : var15), 0.9F);
               }
            }
         }
      });
   }

   private void a(com.duelsenjoyer.client.setting.Setting<?> var1, String var2, Consumer<String> var3) {
      this.ac();
      this.f_dT = new StringSetting.Builder().name("value").description("").defaultValue("").onChanged(var1x -> {
         if (var1x != null && !var1x.isBlank()) {
            var3.accept(var1x.trim());
         }
      }).build();
      this.f_dS = var1;
      this.f_dU = var2;
      this.f_G = this.f_dT;
      this.f_H = "";
      this.f_bb = Util.getMillis();
      a("click", 1.06F, 0.9F);
   }

   private boolean a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, boolean var7, float var8) {
      if (this.f_G != null && this.f_G == this.f_dT && this.f_dS == var2) {
         float var9 = this.a(var1, new ClickGuiScreen.I_g("valuef", var2), var3, var5 + 3, var4 + 4, var6 - 3, g(6.0F), var7, true, var8);
         this.a(
            var1,
            new ClickGuiScreen.I_g("valuef", var2),
            this.g(this.f_H, var4 - var3 - 6),
            this.b(this.f_dU, var4 - var3 - 6),
            var3 + 5,
            var5 + 6,
            var9,
            c(f_i, var8),
            c(f_l, var8),
            var8
         );
         return true;
      } else {
         return false;
      }
   }

   private static double[] a(String var0, double var1) {
      Matcher var3 = f_dV.matcher(var0);
      double[] var4 = new double[2];
      int var5 = 0;

      while (var5 < 2 && var3.find()) {
         double var6 = Double.parseDouble(var3.group().replace(',', '.'));
         var4[var5++] = var1 >= 0.0 ? Math.abs(var6) : var6;
      }

      return Arrays.copyOf(var4, var5);
   }

   private void a(com.duelsenjoyer.client.setting.Setting<?> var1, String var2) {
      double var3 = var1 instanceof com.duelsenjoyer.client.setting.IntSetting var5 ? var5.f_a : ((com.duelsenjoyer.client.setting.DoubleSetting)var1).f_a;
      double var12 = var1 instanceof com.duelsenjoyer.client.setting.IntSetting var7 ? var7.f_b : ((com.duelsenjoyer.client.setting.DoubleSetting)var1).f_b;
      double[] var13 = a(var2, var3);
      if (var13.length == 0) {
         a("off", 0.75F, 0.9F);
      } else {
         if (var1 instanceof com.duelsenjoyer.client.setting.IntSetting var8) {
            var8.set((int)Math.max(var3, Math.min(var12, Math.round(var13[0]))));
         } else {
            com.duelsenjoyer.client.setting.DoubleSetting var9 = (com.duelsenjoyer.client.setting.DoubleSetting)var1;
            double var10 = Math.pow(10.0, Math.max(0, var9.f_e));
            var9.set(Math.max(var3, Math.min(var12, Math.round(var13[0] * var10) / var10)));
         }

         a("on", 1.1F, 0.9F);
      }
   }

   private void a(com.duelsenjoyer.client.setting.RangeSetting var1, String var2) {
      double[] var3 = a(var2, var1.f_a);
      if (var3.length == 0) {
         a("off", 0.75F, 0.9F);
      } else {
         double var4 = Math.pow(10.0, Math.max(0, var1.f_e));
         double var6 = Math.max(var1.f_a, Math.min(var1.f_b, Math.round(var3[0] * var4) / var4));
         double var8 = var3.length > 1 ? Math.max(var1.f_a, Math.min(var1.f_b, Math.round(var3[1] * var4) / var4)) : var6;
         var1.set(Math.min(var6, var8), Math.max(var6, var8));
         a("on", 1.1F, 0.9F);
      }
   }

   private void a(com.duelsenjoyer.client.setting.ColorSetting var1, String var2) {
      String var3 = var2.startsWith("#") ? var2.substring(1) : var2;
      if (!var3.matches("[0-9a-fA-F]{6}|[0-9a-fA-F]{8}")) {
         a("off", 0.75F, 0.9F);
      } else {
         long var4 = Long.parseLong(var3, 16);
         int var6 = var3.length() == 8 ? (int)(var4 >> 24 & 255L) : var1.get().f_d;
         var1.set(new com.duelsenjoyer.client.setting.SettingColor((int)(var4 >> 16 & 255L), (int)(var4 >> 8 & 255L), (int)(var4 & 255L), var6));
         a("on", 1.1F, 0.9F);
      }
   }

   private static String a(com.duelsenjoyer.client.setting.SettingColor var0) {
      return var0.f_d == 255
         ? String.format(Locale.ROOT, "#%02X%02X%02X", var0.f_a, var0.f_b, var0.f_c)
         : String.format(Locale.ROOT, "#%02X%02X%02X%02X", var0.f_d, var0.f_a, var0.f_b, var0.f_c);
   }

   private void a(com.duelsenjoyer.client.setting.RangeSetting var1, float var2, int var3) {
      double var4 = Math.pow(10.0, Math.max(0, var1.f_e));
      double var6 = Math.round((var1.f_c + var2 * (var1.f_d - var1.f_c)) * var4) / var4;
      double var8 = var1.getMin();
      double var10 = var1.getMax();
      if (this.f_dN == 3) {
         if (Math.abs(var3 - this.f_dO) < 2) {
            return;
         }

         this.f_dN = var3 < this.f_dO ? 0 : 1;
      }

      if (this.f_dN == 0) {
         if (var6 > var10) {
            this.f_dN = 1;
            var8 = var10;
            var10 = var6;
         } else {
            var8 = var6;
         }
      } else if (this.f_dN == 1) {
         if (var6 < var8) {
            this.f_dN = 0;
            var10 = var8;
            var8 = var6;
         } else {
            var10 = var6;
         }
      } else {
         double var12 = this.f_dR - this.f_dQ;
         double var14 = this.f_dQ + (var6 - this.f_dP);
         var14 = Math.max(Math.max(var1.f_c, var1.f_a), Math.min(Math.min(var1.f_d, var1.f_b) - var12, var14));
         var8 = Math.round(var14 * var4) / var4;
         var10 = Math.round((var14 + var12) * var4) / var4;
      }

      var8 = Math.max(var1.f_a, Math.min(var1.f_b, var8));
      var10 = Math.max(var1.f_a, Math.min(var1.f_b, var10));
      if (var8 != var1.getMin() || var10 != var1.getMax()) {
         var1.set(var8, var10);
         this.i(var2);
      }
   }

   private static String a(StringSetting var0, String var1) {
      return var1 == null || var0.name == null || !var0.name.endsWith("password") && !var0.name.endsWith("passphrase") ? var1 : "•".repeat(var1.length());
   }

   private String M() {
      if (this.f_bk == ClickGuiScreen.I_r.Configs) {
         return ":" + this.f_do.name();
      } else if (this.f_bk == ClickGuiScreen.I_r.Games) {
         return ":g" + this.f_dr.name();
      } else {
         return this.f_bk == ClickGuiScreen.I_r.Friends && this.f_dt ? ":opts" : "";
      }
   }

   private void p(int var1) {
      com.duelsenjoyer.client.util.hub.HubE var2 = com.duelsenjoyer.client.util.hub.HubE.f_a;
      if (this.f_do != ClickGuiScreen.I_e.DETAIL && this.f_do != ClickGuiScreen.I_e.PUBLISH) {
         if (this.f_do == ClickGuiScreen.I_e.BROWSE) {
            if (var1 == 42 && !var2.f_l.isEmpty()) {
               var2.a(p(var2.f_l));
               this.aa();
            } else if (var1 == 41 && !var2.f_l.isEmpty()) {
               var2.a("");
               this.aa();
            } else if (var1 == 40 || var1 == 88) {
               var2.c();
            }
         }
      } else if (var1 == 41) {
         this.J();
      } else if ((var1 == 40 || var1 == 88) && this.f_do == ClickGuiScreen.I_e.DETAIL && var2.f_n != null) {
         var2.c(var2.f_n);
      }
   }

   private static double c(int var0, int var1) {
      double var2 = Math.sin(var0 * 127.1 + var1 * 311.7) * 43758.5453;
      return var2 - Math.floor(var2);
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.theme.ThemeManager.I_e var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      d();

      try {
         this.b(var1, var2, var3, var4, var5, var6, var7, var9);
         if (this.f_eG) {
            this.c(var1, var9);
         }
      } finally {
         c(var1);
      }
   }

   private void b(GuiGraphicsExtractor var1, com.duelsenjoyer.client.theme.ThemeManager.I_e var2, int var3, int var4, int var5, int var6, long var7, float var9) {
      if (var5 > 2 && var6 > 2 && var9 > 0.0F) {
         switch (var2) {
            case Aurora:
               this.a(var1, var3, var4, var5, var6, var7, var9);
               this.e(var1, var3, var4, var5, var6, var7, var9);
               this.z(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Synthwave:
               this.b(var1, var3, var4, var5, var6, var7, var9);
               this.f(var1, var3, var4, var5, var6, var7, var9);
               this.A(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Rain:
               this.c(var1, var3, var4, var5, var6, var7, var9);
               this.g(var1, var3, var4, var5, var6, var7, var9);
               this.B(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Autumn:
               this.d(var1, var3, var4, var5, var6, var7, var9);
               this.h(var1, var3, var4, var5, var6, var7, var9);
               this.C(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Snowfall:
               this.l(var1, var3, var4, var5, var6, var7, var9);
               this.D(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Haunted:
               this.m(var1, var3, var4, var5, var6, var7, var9);
               this.E(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Sakura:
               this.j(var1, var3, var4, var5, var6, var7, var9);
               this.n(var1, var3, var4, var5, var6, var7, var9);
               this.F(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Fireworks:
               this.o(var1, var3, var4, var5, var6, var7, var9);
               this.k(var1, var3, var4, var5, var6, var7, var9);
               this.G(var1, var3, var4, var5, var6, var7, var9);
               break;
            case DeepSea:
               this.H(var1, var3, var4, var5, var6, var7, var9);
               this.p(var1, var3, var4, var5, var6, var7, var9);
               this.i(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Summer:
               this.q(var1, var3, var4, var5, var6, var7, var9);
               this.r(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Stardust:
               this.s(var1, var3, var4, var5, var6, var7, var9);
               this.t(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Media:
               this.u(var1, var3, var4, var5, var6, var7, var9);
               this.v(var1, var3, var4, var5, var6, var7, var9);
               this.w(var1, var3, var4, var5, var6, var7, var9);
               break;
            case Dreamscape:
               this.x(var1, var3, var4, var5, var6, var7, var9);
               this.y(var1, var3, var4, var5, var6, var7, var9);
         }
      }
   }

   private static float q(int var0) {
      return Math.max(0.3F, Math.min(1.0F, var0 / 380.0F));
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-16378838, 0.34F), var8), c(d(-16644596, 0.12F), var8));
      this.a(var1, var2, var3, var4, Math.round(var5 * 0.75F), var6, var8, 0.55F);
      float var11 = this.f_J;
      Matrix3x2fStack var12 = var1.pose();
      var12.pushMatrix();
      var12.scale(1.0F / var11, 1.0F / var11);
      int var13 = Math.round(var2 * var11);
      int var14 = Math.max(36, Math.min(160, var4 / 4));
      float var15 = var4 * var11 / var14;

      for (int var16 = 0; var16 < 3; var16++) {
         for (int var17 = 0; var17 < var14; var17++) {
            double var18 = (var17 + 0.5) / var14;
            float var20 = (float)(
               Math.sin(var18 * 7.0 + var9 * 0.23 + var16 * 1.7) * 0.6
                  + Math.sin(var18 * 13.0 - var9 * 0.31 + var16) * 0.25
                  + Math.sin(var18 * 2.3 + var9 * 0.09 + var16 * 0.6) * 0.9
            );
            float var21 = var3 + var5 * (0.4F + 0.07F * var16) + var20 * var5 * 0.05F;
            float var22 = (float)(0.55 + 0.45 * Math.sin(var18 * 61.0 + var9 * 0.9 + var16 * 2.1) * Math.sin(var18 * 23.0 - var9 * 0.5));
            float var23 = (float)(0.5 + 0.5 * Math.sin(var18 * 3.1 + var9 * 0.17 + var16 * 2.4));
            float var24 = (float)Math.sin(3.141592653589793 * var18);
            float var25 = (0.08F + 0.16F * var23 * var23) * var22 * var24 * (var16 == 2 ? 0.55F : 1.0F);
            if (!(var25 < 0.004F)) {
               float var26 = var5 * (0.2F + 0.16F * var23 + 0.05F * var16);
               int var27 = com.duelsenjoyer.client.theme.ThemeManager.a(f_dW[var16], f_dX[var16], var23 * 0.6F);
               int var28 = var13 + Math.round(var17 * var15);
               int var29 = var13 + Math.round((var17 + 1) * var15);
               int var30 = Math.round((var21 - var26) * var11);
               int var31 = Math.round(var21 * var11);
               a(var1, var28, var30, var29, var31, 0, c(d(var27, var25), var8));
               a(
                  var1,
                  var28,
                  var31,
                  var29,
                  var31 + Math.max(1, Math.round(var5 * 0.035F * var11)),
                  c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var27, -1, 0.35F), var25), var8),
                  0
               );
            }
         }
      }

      for (int var32 = 0; var32 < 2; var32++) {
         int var33 = var32 == 0 ? -16051164 : -16513267;

         for (int var34 = 0; var34 < var14; var34++) {
            double var19 = (var34 + 0.5) / var14;
            float var35 = var5
               * (float)(
                  (var32 == 0 ? 0.15 : 0.09)
                     + 0.05 * Math.sin(var19 * (9.0 + var32 * 4.0) + 1.3 + var32)
                     + 0.03 * Math.sin(var19 * 23.0 + 0.4 + var32 * 2.0)
                     + 0.012 * Math.sin(var19 * 61.0)
               );
            int var36 = var13 + Math.round(var34 * var15);
            int var37 = var13 + Math.round((var34 + 1) * var15);
            a(var1, var36, Math.round((var3 + var5 - var35) * var11), var37, Math.round((var3 + var5) * var11), c(d(var33, var32 == 0 ? 0.55F : 0.8F), var8));
         }
      }

      var12.popMatrix();
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = var3 + var5 * 0.6F;
      int var13 = Math.round(var12);
      a(var1, var2, var3, var2 + var4, var13, c(d(-15464662, 0.36F), var8), c(d(-6482099, 0.24F), var8));
      a(var1, var2, var13, var2 + var4, var3 + var5, c(d(-15596001, 0.45F), var8), c(d(-16449014, 0.5F), var8));
      this.a(var1, var2, var3, var4, Math.max(4, Math.round((var12 - var3) * 0.7F)), var6, var8, 0.35F);
      float var14 = var2 + var4 / 2.0F;
      float var15 = var11 * 0.22F;
      float var16 = var12 - var15 * 0.3F;
      this.a(var1, var14, var16, var15 * 2.8F, c(d(-757066, 0.22F), var8));
      e(var1).enableScissor(var2, var3, var2 + var4, var13);
      this.a(var1, var14 - var15, var16 - var15, var14 + var15, var16 + var15, var15, c(d(-137590, 0.95F), var8), c(d(-770162, 0.95F), var8));
      float var17 = (float)(var9 * 0.22 % 1.0);

      for (int var18 = 0; var18 < 6; var18++) {
         float var19 = 0.06F + 0.17F * (var18 + var17);
         float var20 = var16 + var15 * var19;
         float var21 = var15 * (0.025F + 0.05F * var19);
         float var22 = Math.abs(var20 - var16);
         if (!(var22 >= var15)) {
            float var23 = (float)Math.sqrt(var15 * var15 - var22 * var22) + 1.0F;
            this.g(var1, var14 - var23, var20 - var21, var14 + var23, var20 + var21, 0.0F, c(d(-12907986, 0.92F), var8));
         }
      }

      e(var1).disableScissor();
      float var34 = this.f_J;
      Matrix3x2fStack var35 = var1.pose();
      var35.pushMatrix();
      var35.scale(1.0F / var34, 1.0F / var34);
      int var36 = Math.round(var2 * var34);
      int var37 = Math.round((var2 + var4) * var34);
      int var38 = Math.round(var12 * var34);
      int var39 = Math.round((var3 + var5) * var34);
      int var24 = Math.max(1, Math.round(var34 / 2.0F));
      a(var1, var36, var38 - var24, var37, var38 + var24, c(d(-415532, 0.85F), var8));
      a(var1, var36, var38 - var24 * 6, var37, var38 - var24, 0, c(d(-757066, 0.25F), var8));

      for (int var25 = 0; var25 < 12; var25++) {
         float var26 = (float)((var25 / 12.0 + var9 * 0.3) % 1.0);
         int var27 = var38 + Math.round((var39 - var38) * var26 * var26);
         a(var1, var36, var27, var37, var27 + var24, c(d(-757066, 0.06F + 0.4F * var26), var8));
      }

      byte var40 = 12;
      float var41 = var4 * 0.16F * var34;
      float var42 = var4 * 0.012F * var34;
      float var28 = var14 * var34;
      float var29 = var39 - var38;

      for (int var30 = -var40; var30 <= var40; var30++) {
         float var31 = var28 + var30 * var42;
         float var32 = var30 * (var41 - var42);
         float var33 = (float)Math.sqrt(var32 * var32 + var29 * var29);
         if (var33 >= 1.0F) {
            var35.pushMatrix();
            var35.translate(var31, var38);
            var35.rotate((float)Math.atan2(-var32, var29));
            var35.translate(-var24 / 2.0F, 0.0F);
            a(var1, 0, 0, var24, Math.round(var33), c(d(-14494738, 0.05F), var8), c(d(-14494738, 0.45F), var8));
            var35.popMatrix();
         }
      }

      var35.popMatrix();
   }

   private void c(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-16051680, 0.34F), var8), c(d(-16117990, 0.18F), var8));
      int var13 = Math.max(4, Math.min(26, var4 / 38));

      for (int var14 = 0; var14 < var13; var14++) {
         float var15 = var2 + var4 * (float)c(var14, 71);
         float var16 = var3 + var5 * (0.66F + 0.3F * (float)c(var14, 72));
         float var17 = var11 * (0.025F + 0.05F * (float)c(var14, 73));
         int var18 = f_dY[var14 % f_dY.length];
         float var19 = (float)(0.75 + 0.25 * Math.sin(var9 * (0.4 + c(var14, 76)) + var14));
         this.a(var1, var15, var16, var17 * 3.2F, c(d(var18, 0.13F * var19), var8));
         this.b(var1, var15, var16, var17, c(d(var18, 0.09F * var19), var8));
      }

      float var33 = this.f_J;
      int var34 = Math.max(12, Math.min(170, var4 * var5 / 2000));
      float var35 = 0.17F;
      float var36 = (float)Math.atan2(var35, 1.0);
      Matrix3x2fStack var37 = var1.pose();

      for (int var38 = 0; var38 < var34; var38++) {
         float var20 = (float)c(var38, 74);
         float var21 = (300.0F + 460.0F * var20) * var12;
         float var22 = (7.0F + 18.0F * var20) * var12 + 2.0F;
         float var23 = var5 + var22;
         float var24 = var3 - var22 + (float)(((c(var38, 77) * var23 + var9 * var21) % var23 + var23) % var23);
         float var25 = var2 + (float)(((c(var38, 75) * var4 - (var24 - var3) * var35) % var4 + var4) % var4);
         int var26 = Math.max(1, Math.round(var33 * (0.35F + 0.45F * var20)));
         var37.pushMatrix();
         var37.scale(1.0F / var33, 1.0F / var33);
         var37.translate(var25 * var33, var24 * var33);
         var37.rotate(var36);
         a(var1, 0, 0, var26, Math.round(var22 * var33), 0, c(d(-4203522, 0.1F + 0.28F * var20), var8));
         var37.popMatrix();
      }

      int var39 = Math.max(4, Math.min(38, var4 * var5 / 11000));

      for (int var40 = 0; var40 < var39; var40++) {
         double var41 = 5.0 + 6.0 * c(var40, 78);
         double var42 = var9 + c(var40, 79) * var41;
         int var43 = (int)Math.floor(var42 / var41);
         float var44 = (float)(var42 % var41 / var41);
         float var27 = (1.0F + 2.6F * (float)c(var43, var40 + 80)) * var12 + 0.4F;
         float var28 = var2 + var4 * (float)c(var43, var40 + 81);
         float var29 = var44 < 0.45F ? 0.0F : (var44 - 0.45F) / 0.55F;
         float var30 = var29 * var29 * var5 * 0.35F;
         float var31 = var3 + var5 * (0.08F + 0.6F * (float)c(var43, var40 + 82)) + var30;
         float var32 = Math.min(1.0F, var44 / 0.08F) * (1.0F - var29);
         if (!(var32 <= 0.01F)) {
            if (var30 > 0.5F) {
               this.g(var1, var28 - var27 * 0.22F, var31 - var30, var28 + var27 * 0.22F, var31, var27 * 0.22F, c(d(-2364674, 0.1F * var32), var8));
            }

            this.b(var1, var28, var31, var27, c(d(-7092739, 0.1F * var32), var8));
            this.a(var1, var28, var31, var27, Math.max(0.5F, var27 * 0.2F), c(d(-2364674, 0.38F * var32), var8));
            this.b(var1, var28 - var27 * 0.35F, var31 - var27 * 0.35F, Math.max(0.35F, var27 * 0.28F), c(d(-1, 0.55F * var32), var8));
         }
      }
   }

   private void d(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-14938362, 0.26F), var8), c(d(-14020091, 0.22F), var8));
      this.a(var1, var2 + var4 * 0.82F, var3 + var5 * 0.12F, var11 * 0.85F, c(d(-278748, 0.12F), var8));
      this.a(var1, var2 + var4 * 0.18F, var3 + var5, var11 * 0.75F, c(d(-1419252, 0.1F), var8));
      int var13 = Math.max(4, Math.min(30, var4 * var5 / 14000));

      for (int var14 = 0; var14 < var13; var14++) {
         float var15 = var2 + var4 * (float)c(var14, 91) + (float)Math.sin(var9 * 0.3 + var14) * 8.0F * var12;
         float var16 = var3 + var5 * (float)c(var14, 92) + (float)Math.cos(var9 * 0.25 + var14 * 1.3) * 6.0F * var12;
         float var17 = (float)(0.5 + 0.5 * Math.sin(var9 * 1.4 + var14 * 2.0));
         this.b(var1, var15, var16, 0.6F * var12 + 0.3F, c(d(-137590, 0.25F + 0.35F * var17), var8));
      }

      int var29 = Math.max(6, Math.min(46, var4 * var5 / 5200));

      for (int var30 = 0; var30 < var29; var30++) {
         double var31 = c(var30, 93);
         float var18 = (float)c(var30, 94);
         float var19 = (5.0F + 8.0F * var18) * var12 + 2.0F;
         float var20 = (12.0F + 22.0F * var18) * var12;
         float var21 = var5 + var19 * 2.0F;
         float var22 = var3 - var19 + (float)(((c(var30, 95) * var21 + var9 * var20) % var21 + var21) % var21);
         float var23 = (float)Math.sin(var9 * (0.6 + 0.5 * var31) + var30) * 18.0F * var12;
         float var24 = var2 + (float)(((var31 * var4 + var9 * (6.0F * var12) + var23) % var4 + var4) % var4);
         float var25 = (float)Math.sin(var9 * (0.8 + 0.6 * c(var30, 96)) + var30) * 1.1F + (float)(var9 * 0.25 * (var30 % 2 == 0 ? 1.0 : -1.0)) + var30;
         float var26 = (float)Math.cos(var9 * (0.9 + 1.2 * c(var30, 97)) + var30 * 0.7);
         float var27 = Math.signum(var26) * Math.max(0.25F, Math.abs(var26));
         int var28 = f_dZ[var30 % f_dZ.length];
         this.a(var24, var22, 50.0F, 20.0F * (0.4F + var18));
         var24 += this.f_eK;
         var22 += this.f_eL;
         this.a(
            var1,
            f_ea,
            var24,
            var22,
            var19,
            var25 + this.f_eL * 0.04F,
            var27,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var28, -16777216, 0.25F * (1.0F - var18)), 0.55F + 0.4F * var18), var8)
         );
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8, float var9) {
      double var10 = var6 / 1000.0;
      int var12 = Math.max(6, Math.min(120, Math.round(var4 * var5 / 3200.0F * var9)));
      float var13 = Math.max(0.6F, Math.min(1.0F, Math.min(var4, var5) / 160.0F));

      for (int var14 = 0; var14 < var12; var14++) {
         double var15 = c(var14, 1);
         double var17 = c(var14, 2);
         double var19 = c(var14, 3);
         float var21 = (float)(0.3 + 0.7 * var19);
         double var22 = var10 * (3.0F + 9.0F * var21);
         float var24 = var2 + (float)(((var15 * var4 - var22) % var4 + var4) % var4);
         float var25 = var3 + (float)(var17 * var5);
         float var26 = (float)(0.5 + 0.5 * Math.sin(var10 * (1.2 + var19 * 2.5) + var14));
         float var27 = (0.45F + 0.75F * var21) * var13;
         if (var21 > 0.85F) {
            this.a(var1, var24, var25, var27 * 5.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_m, 0.5F), 0.22F * var26), var8));
         }

         this.b(var1, var24, var25, var27, c(d(-1, (0.25F + 0.6F * var26) * var21), var8));
      }
   }

   private static Identifier a(String var0, Supplier<NativeImage> var1) {
      Future var2 = f_ee.get(var0);
      if (var2 == null) {
         f_ee.put(var0, f_ed.submit(var1::get));
         return null;
      }

      if (var2 != f_ec && var2.isDone()) {
         try {
            Identifier var3 = a(var0, (NativeImage)var2.get());
            f_ee.remove(var0);
            return var3;
         } catch (Exception var4) {
            f_ee.put(var0, f_ec);
            return null;
         }
      } else {
         return null;
      }
   }

   private static double a(double var0, double var2) {
      return Math.sqrt(var0 * var0 + var2 * var2);
   }

   private static NativeImage a(int var0, int var1, ClickGuiScreen.I_i var2) {
      NativeImage var3 = new NativeImage(var0, var1, false);
      int var4 = Math.max(var0, var1) > 40 ? 3 : 5;
      float var5 = 1.0F / (var4 * var4);

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var0; var7++) {
            float var8 = 0.0F;
            float var9 = 0.0F;
            float var10 = 0.0F;
            float var11 = 0.0F;

            for (int var12 = 0; var12 < var4; var12++) {
               for (int var13 = 0; var13 < var4; var13++) {
                  int var14 = var2.at((var7 + (var13 + 0.5F) / var4) / var0, (var6 + (var12 + 0.5F) / var4) / var1);
                  float var15 = (var14 >>> 24) / 255.0F;
                  if (var15 > 0.0F) {
                     var8 += var15;
                     var9 += (var14 >> 16 & 0xFF) * var15;
                     var10 += (var14 >> 8 & 0xFF) * var15;
                     var11 += (var14 & 0xFF) * var15;
                  }
               }
            }

            if (var8 <= 0.0F) {
               var3.setPixel(var7, var6, 0);
            } else {
               int var16 = Math.min(255, Math.round(var9 / var8));
               int var17 = Math.min(255, Math.round(var10 / var8));
               int var18 = Math.min(255, Math.round(var11 / var8));
               int var19 = Math.min(255, Math.round(var8 * var5 * 255.0F));
               var3.setPixel(var7, var6, var19 << 24 | var16 << 16 | var17 << 8 | var18);
            }
         }
      }

      return var3;
   }

   private void a(GuiGraphicsExtractor var1, ClickGuiScreen.I_p var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      if (var8 >>> 24 != 0 && !(var5 <= 0.2F) && !(Math.abs(var7) < 0.02F)) {
         float var9 = this.f_J;
         int var10 = var2.a(Math.round(var5 * var9));
         int var11 = var2.b(var10);
         Identifier var12 = var2.c(var10);
         if (var12 != null) {
            Matrix3x2fStack var13 = var1.pose();
            var13.pushMatrix();
            var13.scale(1.0F / var9, 1.0F / var9);
            var13.translate(var3 * var9, var4 * var9);
            if (var6 != 0.0F) {
               var13.rotate(var6);
            }

            if (var7 != 1.0F) {
               var13.scale(Math.abs(var7), 1.0F);
            }

            boolean var14 = var7 < 0.0F;
            e(var1)
               .blit(
                  RenderPipelines.GUI_TEXTURED,
                  var12,
                  -var11 / 2,
                  -var10 / 2,
                  var14 ? var11 : 0.0F,
                  0.0F,
                  var11,
                  var10,
                  var14 ? -var11 : var11,
                  var10,
                  var11,
                  var10,
                  var8
               );
            var13.popMatrix();
         }
      }
   }

   private static float m_a_6f(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      float var7 = var5 - var3;
      float var8 = var6 * var6 + var7 * var7;
      float var9 = var8 <= 0.0F ? 0.0F : Math.max(0.0F, Math.min(1.0F, ((var0 - var2) * var6 + (var1 - var3) * var7) / var8));
      float var10 = var2 + var9 * var6 - var0;
      float var11 = var3 + var9 * var7 - var1;
      return (float)Math.sqrt(var10 * var10 + var11 * var11);
   }

   private static boolean a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = (var0 - var4) * (var3 - var5) - (var2 - var4) * (var1 - var5);
      float var9 = (var0 - var6) * (var5 - var7) - (var4 - var6) * (var1 - var7);
      float var10 = (var0 - var2) * (var7 - var3) - (var6 - var2) * (var1 - var3);
      boolean var11 = var8 < 0.0F || var9 < 0.0F || var10 < 0.0F;
      boolean var12 = var8 > 0.0F || var9 > 0.0F || var10 > 0.0F;
      return !var11 || !var12;
   }

   private static boolean b(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = (var0 - var2) / var4;
      float var7 = (var1 - var3) / var5;
      return var6 * var6 + var7 * var7 <= 1.0F;
   }

   private static float a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = -1.0F;
      float var11 = 3.4028235E38F;

      for (int var12 = 0; var12 <= 28; var12++) {
         float var13 = var12 / 28.0F;
         float var14 = 1.0F - var13;
         float var15 = var14 * var14 * var2 + 2.0F * var14 * var13 * var4 + var13 * var13 * var6;
         float var16 = var14 * var14 * var3 + 2.0F * var14 * var13 * var5 + var13 * var13 * var7;
         float var17 = var8 + (var9 - var8) * var13;
         float var18 = (float)a((double)(var0 - var15), (double)(var1 - var16)) - var17;
         if (var18 <= 0.0F && var18 < var11) {
            var11 = var18;
            var10 = var13;
         }
      }

      return var10;
   }

   private static int b(int var0, float var1) {
      return com.duelsenjoyer.client.theme.ThemeManager.a(var0, var1 >= 0.0F ? -1 : -16777216, Math.abs(var1));
   }

   private static int b(int var0, float var1, float var2) {
      float var3 = var1 - 0.5F;
      float var4 = var2 - 0.5F;
      float var5 = (float)a((double)var3, (double)var4);
      if (var5 > 0.5F) {
         return 0;
      }

      double var6 = Math.atan2(var4, var3);
      double var8 = 1.0471975511965976;
      double var10 = (var6 % var8 + var8) % var8;
      double var12 = Math.min(var10, var8 - var10);
      float var14 = var5 * (float)Math.cos(var12);
      float var15 = var5 * (float)Math.sin(var12);
      float var16 = 0.5F;
      float var17 = 0.8660254F;
      boolean var18;
      if (var0 == 0) {
         var18 = m_a_6f(var14, var15, 0.0F, 0.0F, 0.45F, 0.0F) < 0.026F
            || m_a_6f(var14, var15, 0.17F, 0.0F, 0.17F + 0.15F * var16, 0.15F * var17) < 0.021F
            || m_a_6f(var14, var15, 0.29F, 0.0F, 0.29F + 0.11F * var16, 0.11F * var17) < 0.019F
            || m_a_6f(var14, var15, 0.39F, 0.0F, 0.39F + 0.055F * var16, 0.055F * var17) < 0.016F
            || var5 < 0.07F;
      } else if (var0 == 1) {
         float var19 = 0.24F;
         var18 = m_a_6f(var14, var15, 0.0F, 0.0F, 0.42F, 0.0F) < 0.03F
            || m_a_6f(var14, var15, var19, 0.0F, var19 * var16, var19 * var17) < 0.024F
            || m_a_6f(var14, var15, 0.33F, 0.0F, 0.33F + 0.08F * var16, 0.08F * var17) < 0.018F
            || a((double)(var14 - 0.43F), (double)var15) < 0.04
            || var5 < 0.05F;
      } else {
         float var20 = 0.045F * (1.0F - var14 * 1.4F) + 0.012F;
         var18 = var14 <= 0.46F && var15 < var20
            || m_a_6f(var14, var15, 0.27F, 0.0F, 0.27F + 0.13F * var16, 0.13F * var17) < 0.02F
            || var5 < 0.1F && var5 > 0.055F;
      }

      return var18 ? -1 : 0;
   }

   private static int c(float var0, float var1, float var2) {
      float var3 = var1 * 64.0F;
      float var4 = var2 * 32.0F;
      int var5 = -15068892;
      int var6 = -12966062;
      if (b(var3, var4, 32.0F, 18.5F, 3.8F, 6.2F) || (float)a((double)(var3 - 32.0F), (double)(var4 - 11.5F)) < 3.4F) {
         return var4 < 14.0F ? var6 : var5;
      }

      if (!a(var3, var4, 29.2F, 10.0F, 30.0F, 5.5F, 31.6F, 9.0F) && !a(var3, var4, 34.8F, 10.0F, 34.0F, 5.5F, 32.4F, 9.0F)) {
         float var7 = Math.abs(var3 - 32.0F);
         if (!(var7 < 3.0F) && !(var7 > 31.0F)) {
            float var8 = (var7 - 3.0F) / 28.0F;
            float var9 = 15.0F - 11.0F * var0 * var8 - 3.5F * (float)Math.sin(3.141592653589793 * var8) * (1.0F - 0.4F * Math.abs(var0));
            float var10 = 9.0F * (float)Math.pow(1.0F - var8, 0.7) + 1.2F;
            float var11 = 3.0F * Math.abs((float)Math.sin(9.42477796076938 * var8)) * (1.0F - var8 * 0.5F);
            float var12 = var9 + Math.max(0.8F, var10 - var11);
            if (var4 >= var9 && var4 <= var12) {
               return var4 < var9 + 1.2F ? var6 : var5;
            } else {
               return 0;
            }
         } else {
            return 0;
         }
      } else {
         return var6;
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8, int var9, int var10) {
      long var11 = 7300L + var9 * 1300L;
      long var13 = var6 + var9 * 2900L;
      int var15 = (int)(var13 / var11);
      float var16 = (float)(var13 % var11) / 1100.0F;
      if (!(var16 >= 1.0F)) {
         float var17 = q(var5);
         float var18 = var2 + var4 * (float)(0.15 + 0.6 * c(var15, var9 + 301));
         float var19 = var3 + var5 * (float)(0.06 + 0.22 * c(var15, var9 + 302));
         float var20 = (70.0F + 50.0F * (float)c(var15, var9 + 303)) * var17;
         float var21 = e(var16);
         float var22 = var18 + var20 * 2.2F * var21;
         float var23 = var19 + var20 * 0.75F * var21;
         float var24 = Math.min(1.0F, var16 * 6.0F) * (1.0F - var16) * (1.0F - var16);
         float var25 = var20 * (0.4F + 0.6F * var21);
         float var26 = (float)Math.sqrt(5.402500000000001);
         this.b(
            var1,
            var22,
            var23,
            var22 - 2.2F / var26 * var25,
            var23 - 0.75F / var26 * var25,
            1.1F * var17 + 0.3F,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.6F), 0.9F * var24), var8)
         );
         this.a(var1, var22, var23, 9.0F * var17 + 2.0F, c(d(var10, 0.55F * var24), var8));
         this.b(var1, var22, var23, 0.9F * var17 + 0.3F, c(d(-1, var24), var8));
      }
   }

   private void e(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      this.a(var1, var2, var3, var4, var5, var6, var8, 1, -7934036);
      float var12 = 20.0F * var11 + 6.0F;
      double var13 = 46.0;
      double var15 = var9 % var13 / var13;
      boolean var17 = var15 < 0.5;
      float var18 = (float)(var17 ? var15 * 2.0 : 2.0 - var15 * 2.0);
      float var19 = var2 + var12 + (var4 - var12 * 2.0F) * var18;
      float var20 = (float)Math.sin(var9 * 7.0);
      float var21 = var3 + var5 - var5 * 0.035F - var12 * 0.5F - Math.abs(var20) * 1.2F * var11;
      this.a(var1, var19, var21 + var12 * 0.45F, var12 * 0.9F, c(d(-16777216, 0.25F), var8));
      this.a(var1, f_eo, var19, var21, var12, var20 * 0.13F, var17 ? 1.0F : -1.0F, c(-1, var8));
   }

   private void f(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = var3 + var5 * 0.6F;
      float var12 = q(var5);
      this.a(var1, var2, var3, var4, var5, var6, var8, 2, -14494738);
      float var13 = var5 * 0.3F;

      for (int var14 = 0; var14 < 4; var14++) {
         boolean var15 = var14 < 2;
         float var16 = var2 + var4 * (var15 ? 0.05F + 0.09F * var14 : 0.95F - 0.09F * (var14 - 2));
         float var17 = var13 * (var14 % 2 == 0 ? 1.0F : 0.72F);
         float var18 = (float)Math.sin(var9 * 0.8 + var14) * 0.03F;
         this.a(var1, f_ev, var16, var11 - var17 * 0.5F + 1.0F, var17, var18, var15 ? 1.0F : -1.0F, c(d(-1, 0.92F), var8));
      }

      for (int var19 = 0; var19 < 3; var19++) {
         float var20 = (float)((var9 * 0.12 + var19 / 3.0) % 1.0);
         this.a(var1, var2 + var4 * var20, var11, 14.0F * var12 + 4.0F, c(d(-415532, 0.35F * (float)Math.sin(3.141592653589793 * var20)), var8));
      }
   }

   private void g(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      long var12 = 11000L;
      float var14 = (float)(var6 % var12) / 1000.0F;
      float var15 = 0.0F;
      if (var14 < 0.12F) {
         var15 = 1.0F - var14 / 0.12F;
      } else if (var14 > 0.2F && var14 < 0.5F) {
         var15 = 0.7F * (1.0F - (var14 - 0.2F) / 0.3F);
      }

      if (var15 > 0.0F) {
         int var16 = (int)(var6 / var12);
         float var17 = var2 + var4 * (float)(0.2 + 0.6 * c(var16, 311));
         a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-2364674, 0.05F * var15), var8));
         this.a(var1, var17, var3 + var5 * 0.1F, Math.min(var4, var5) * 0.8F, c(d(-4203522, 0.22F * var15), var8));
      }

      int var29 = Math.max(3, Math.min(14, var4 / 70));
      Matrix3x2fStack var30 = var1.pose();

      for (int var18 = 0; var18 < var29; var18++) {
         double var19 = 1.6 + 1.4 * c(var18, 312);
         double var21 = var9 + c(var18, 313) * var19;
         int var23 = (int)Math.floor(var21 / var19);
         float var24 = (float)(var21 % var19 / var19);
         float var25 = var2 + var4 * (float)c(var23, var18 + 314);
         float var26 = var3 + var5 - var5 * (0.02F + 0.1F * (float)c(var23, var18 + 315));
         float var27 = (2.0F + 12.0F * var24) * var11 + 1.0F;
         float var28 = (1.0F - var24) * (1.0F - var24);
         var30.pushMatrix();
         var30.translate(var25, var26);
         var30.scale(1.0F, 0.32F);
         this.a(var1, 0.0F, 0.0F, var27, 1.0F, c(d(-4203522, 0.35F * var28), var8));
         var30.popMatrix();
      }
   }

   private void h(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      if (var5 >= 160) {
         double var9 = var6 / 1000.0;
         float var11 = q(var5);
         float var12 = 30.0F * var11 + 8.0F;
         float var13 = var2 + var4 * 0.06F + var12 * 0.6F;
         float var14 = var3 + var5 - var12 * 0.55F - 4.0F;
         this.a(var1, var13, var14, var12 * 1.6F, c(d(-278748, 0.16F), var8));
         this.a(var1, f_eu, var13, var14, var12, 0.0F, 1.0F, c(-1, var8));

         for (int var15 = 0; var15 < 3; var15++) {
            float var16 = (float)((var9 * 0.35 + var15 / 3.0) % 1.0);
            float var17 = var13 - var12 * 0.1F + (float)Math.sin(var9 * 1.7 + var16 * 5.0F + var15) * var12 * 0.12F;
            float var18 = var14 - var12 * 0.35F - var16 * var12 * 1.1F;
            this.a(var1, var17, var18, var12 * (0.15F + 0.25F * var16), c(d(-2067, 0.22F * (float)Math.sin(3.141592653589793 * var16)), var8));
         }
      }
   }

   private void i(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      int var12 = Math.max(2, Math.min(6, var4 / 140));

      for (int var13 = 0; var13 < var12; var13++) {
         double var14 = 26.0 + 10.0 * c(var13, 331);
         double var16 = (var9 + c(var13, 332) * var14) / var14 % 1.0;
         boolean var18 = var13 % 2 == 0;
         float var19 = (9.0F + 6.0F * (float)c(var13, 333)) * var11 + 3.0F;
         float var20 = var2 - 40.0F + (var4 + 80) * (float)(var18 ? var16 : 1.0 - var16);
         float var21 = var3 + var5 * (0.25F + 0.5F * (float)c(var13, 334)) + (float)Math.sin(var9 * 1.3 + var13) * 6.0F * var11;
         float var22 = (float)Math.sin(var9 * 8.0 + var13) * 0.06F;
         this.a(var1, f_es, var20, var21, var19, var22, var18 ? -1.0F : 1.0F, c(d(-1, 0.9F), var8));
      }

      int var23 = var5 < 160 ? 1 : 2;

      for (int var24 = 0; var24 < var23; var24++) {
         double var15 = 34.0 + 8.0 * var24;
         float var17 = (float)((var9 + var24 * 15.0) / var15 % 1.0);
         float var25 = (float)Math.sin(var9 * 2.4 + var24 * 2.0);
         float var26 = (26.0F + 8.0F * var24) * var11 + 6.0F;
         float var27 = var2 + var4 * (0.18F + 0.62F * var24) + (float)Math.sin(var9 * 0.4 + var24) * 12.0F * var11;
         float var28 = var3 + var5 + var26 - var17 * (var5 + var26 * 2.0F);
         this.a(var1, var27, var28 - var26 * 0.2F, var26 * 1.2F, c(d(-1004548, 0.16F), var8));
         this.a(var1, f_et, var27, var28, var26 * (1.0F - 0.06F * var25), 0.0F, 1.0F + 0.08F * var25, c(d(-1, 0.8F), var8));
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, float var9) {
      float var10 = var4 - var2;
      float var11 = var5 - var3;
      float var12 = (float)a((double)var10, (double)var11);
      int var13 = Math.max(2, Math.round(var12 / Math.max(0.8F, (var6 + var7) * 0.3F)));
      int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(var8, -7710094, 0.45F);

      for (int var15 = 0; var15 <= var13; var15++) {
         float var16 = (float)var15 / var13;
         float var17 = var2 + var10 * var16;
         float var18 = var3 + var11 * var16;
         float var19 = var6 + (var7 - var6) * var16;
         this.b(var1, var17, var18, var19, c(d(var8, 0.96F), var9));
         if (var19 > 1.3F) {
            this.b(var1, var17 - var19 * 0.22F, var18 - var19 * 0.3F, var19 * 0.42F, c(d(var14, 0.5F), var9));
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, long var5, int var7, float var8) {
      double var9 = var5 / 1000.0;
      this.a(var1, var2, var3, var4 * 2.0F, c(d(-415532, 0.13F), var8));
      this.a(var1, var2, var3, var4 * 1.1F, c(d(-6927, 0.12F), var8));
      int var11 = 5 + (var7 & 3);

      for (int var12 = 0; var12 < var11; var12++) {
         double var13 = c(var12, var7 + 900) * 3.141592653589793 * 2.0;
         float var15 = var4 * (0.15F + 0.72F * (float)c(var12, var7 + 901));
         float var16 = var2 + (float)Math.cos(var13) * var15;
         float var17 = var3 + (float)Math.sin(var13) * var15;
         float var18 = var4 * (0.48F + 0.5F * (float)c(var12, var7 + 902));
         float var19 = (float)Math.sin(var9 * 1.2 + (var12 + var7)) * 0.12F + (float)(c(var12, var7 + 903) * 6.28);
         int var20 = var12 % 3 == 0 ? -1 : (var12 % 3 == 1 ? -138514 : -415532);
         this.a(var1, f_en, var16, var17, var18, var19, 1.0F, c(d(var20, 0.95F), var8));
      }

      for (int var21 = 0; var21 < 3; var21++) {
         double var22 = c(var21, var7 + 910) * 3.141592653589793 * 2.0;
         float var23 = var2 + (float)Math.cos(var22) * var4 * 0.5F;
         float var24 = var3 + (float)Math.sin(var22) * var4 * 0.5F;
         this.b(var1, var23, var24, var4 * 0.11F + 0.4F, c(d(-3850, 0.9F), var8));
      }
   }

   private void j(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      if (var5 < 150) {
         float var30 = var5 * 0.36F;
         float var31 = (float)Math.sin(var9 * 0.7) * 0.02F;
         this.a(var1, f_ew, var2 + var30 * 0.72F, var3 + var30 * 0.45F, var30, var31, 1.0F, c(d(-1, 0.92F), var8));
         this.a(var1, f_ew, var2 + var4 - var30 * 0.6F, var3 + var30 * 0.32F, var30 * 0.75F, -var31, -1.0F, c(d(-1, 0.75F), var8));
      } else {
         int var12 = -12179398;
         float var13 = (float)Math.sin(var9 * 0.6) * 2.2F * var11;
         float var14 = (float)Math.sin(var9 * 1.7 + 0.8) * 1.1F * var11;
         float var15 = var2 - 6.0F * var11;
         float var16 = var3 + var5 * 0.08F;
         float var17 = var2 + var4 * 0.26F;
         float var18 = var3 + var5 * 0.05F + var13 * 0.4F;
         float var19 = var2 + var4 * 0.52F;
         float var20 = var3 + var5 * 0.14F + var13 * 0.8F;
         float var21 = var2 + var4 * 0.74F;
         float var22 = var3 + var5 * 0.07F + var13 * 1.1F;
         float var23 = var2 + var4 * 0.92F;
         float var24 = var3 + var5 * 0.16F + var13 * 1.4F;
         this.a(var1, var15, var16, var17, var18, 7.2F * var11 + 1.2F, 4.6F * var11 + 0.9F, var12, var8);
         this.a(var1, var17, var18, var19, var20, 4.6F * var11 + 0.9F, 3.2F * var11 + 0.7F, var12, var8);
         this.a(var1, var19, var20, var21, var22, 3.2F * var11 + 0.7F, 2.2F * var11 + 0.5F, var12, var8);
         this.a(var1, var21, var22, var23, var24, 2.2F * var11 + 0.5F, 1.0F * var11 + 0.3F, var12, var8);
         this.a(var1, var17, var18, var17 + 10.0F * var11 + var14, var18 - 20.0F * var11, 2.8F * var11 + 0.6F, 0.8F * var11 + 0.2F, var12, var8);
         this.a(var1, var19, var20, var19 - 6.0F * var11 + var14, var20 - 24.0F * var11, 2.6F * var11 + 0.5F, 0.8F * var11 + 0.2F, var12, var8);
         this.a(var1, var19, var20, var19 + 16.0F * var11, var20 + 14.0F * var11 - var14, 2.2F * var11 + 0.5F, 0.7F * var11 + 0.2F, var12, var8);
         this.a(var1, var21, var22, var21 + 8.0F * var11, var22 - 18.0F * var11 - var14, 2.0F * var11 + 0.5F, 0.7F * var11 + 0.2F, var12, var8);
         float var25 = 10.0F * var11 + 3.0F;
         this.a(var1, var17 + 11.0F * var11 + var14, var18 - 21.0F * var11, var25 * 1.05F, var6, 1, var8);
         this.a(var1, var19 - 6.0F * var11 + var14, var20 - 25.0F * var11, var25, var6, 2, var8);
         this.a(var1, var19 + 17.0F * var11, var20 + 15.0F * var11 - var14, var25 * 0.9F, var6, 3, var8);
         this.a(var1, var21 + 9.0F * var11, var22 - 19.0F * var11 - var14, var25 * 0.95F, var6, 4, var8);
         this.a(var1, var23, var24, var25 * 0.8F, var6, 5, var8);
         this.a(var1, var17 - 2.0F * var11, var18 + 4.0F * var11, var25 * 0.75F, var6, 6, var8);
         float var26 = var2 + var4 + 5.0F * var11;
         float var27 = var3 + var5 * 0.3F;
         float var28 = var2 + var4 - var4 * 0.14F;
         float var29 = var3 + var5 * 0.22F - var13 * 0.6F;
         this.a(var1, var26, var27, var28, var29, 4.2F * var11 + 0.8F, 1.6F * var11 + 0.4F, var12, var8);
         this.a(var1, var28, var29, var28 - 14.0F * var11, var29 - 14.0F * var11 - var14, 1.6F * var11 + 0.4F, 0.6F * var11 + 0.2F, var12, var8);
         this.a(var1, var28 - 14.0F * var11, var29 - 14.0F * var11 - var14, var25 * 0.85F, var6, 7, var8);
         this.a(var1, var28 + 2.0F * var11, var29 + 2.0F * var11, var25 * 0.7F, var6, 8, var8);
      }
   }

   private void k(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      int var12 = Math.max(6, Math.min(26, var4 * var5 / 11000));
      Matrix3x2fStack var13 = var1.pose();

      for (int var14 = 0; var14 < var12; var14++) {
         float var15 = (float)c(var14, 341);
         float var16 = (2.0F + 2.5F * var15) * var11 + 0.8F;
         float var17 = (14.0F + 26.0F * var15) * var11;
         float var18 = var5 + var16 * 4.0F;
         float var19 = var3 - var16 * 2.0F + (float)((c(var14, 342) * var18 + var9 * var17) % var18);
         float var20 = var2 + (float)(c(var14, 343) * var4) + (float)Math.sin(var9 * (0.9 + var15) + var14) * 8.0F * var11;
         float var21 = (float)(var9 * (1.5 + 2.0 * c(var14, 344)) + var14);
         float var22 = (float)Math.cos(var9 * (2.0 + 2.0 * c(var14, 345)) + var14);
         int var23 = f_eD[var14 % f_eD.length];
         var13.pushMatrix();
         var13.translate(var20, var19);
         var13.rotate(var21);
         var13.scale(1.0F, Math.max(0.15F, Math.abs(var22)));
         this.g(
            var1,
            -var16,
            -var16 * 0.45F,
            var16,
            var16 * 0.45F,
            0.0F,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var23, -16777216, var22 < 0.0F ? 0.25F : 0.0F), 0.28F + 0.3F * var15), var8)
         );
         var13.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5, long var6, float var8) {
      if (com.duelsenjoyer.client.theme.ThemeManager.f_o >= 0 && com.duelsenjoyer.client.theme.ThemeManager.f_o < com.duelsenjoyer.client.theme.ThemePreset.ALL.length) {
         com.duelsenjoyer.client.theme.ThemeManager.I_c var9 = com.duelsenjoyer.client.theme.ThemePreset.get(com.duelsenjoyer.client.theme.ThemeManager.f_o).decor;
         if (var9 != com.duelsenjoyer.client.theme.ThemeManager.I_c.None) {
            double var10 = var6 / 1000.0;
            float var12 = (float)Math.sin(var10 * 1.3) * 0.05F;
            int var13 = c(-1, var8);
            switch (var9) {
               case SantaHat:
                  this.a(var1, f_ek, var2 + 6.0F, var3 - 1.5F, 17.0F, -0.32F + var12, 1.0F, var13);
                  break;
               case WitchHat:
                  this.a(var1, f_el, var2 + 6.5F, var3 - 3.0F, 18.0F, -0.26F + var12, 1.0F, var13);
                  break;
               case PartyHat:
                  this.a(var1, f_em, var2 + 5.0F, var3 - 3.0F, 15.0F, -0.3F + var12, 1.0F, var13);
                  float var34 = (float)(var10 % 3.2 / 1.4);
                  if (var34 < 1.0F) {
                     int var41 = (int)(var10 / 3.2);

                     for (int var49 = 0; var49 < 7; var49++) {
                        double var55 = -3.141592653589793 * (0.15 + 0.7 * c(var49, var41 + 351));
                        float var61 = 9.0F + 7.0F * (float)c(var49, var41 + 352);
                        float var63 = e(var34);
                        float var66 = var2 + 1.0F + (float)Math.cos(var55) * var61 * var63;
                        float var69 = var3 - 9.0F + (float)Math.sin(var55) * var61 * var63 + 10.0F * var34 * var34;
                        this.b(var1, var66, var69, 0.9F, c(d(f_eD[var49 % f_eD.length], (1.0F - var34) * 0.95F), var8));
                     }
                  }
                  break;
               case Beanie:
                  this.a(var1, f_ep, var2 + 6.0F, var3 - 1.0F, 15.0F, -0.3F + var12, 1.0F, var13);

                  for (int var33 = 0; var33 < 3; var33++) {
                     float var40 = (float)Math.max(0.0, Math.sin(var10 * 1.7 + var33 * 2.1));
                     float var48 = var2 + var4 * (0.35F + 0.3F * var33);
                     float var54 = var3 - 4.0F - 3.0F * (var33 % 2);
                     this.a(var1, var48, var54, 4.0F, c(d(var33 == 1 ? -5796870 : -7934036, 0.6F * var40), var8));
                     this.b(var1, var48, var54, 0.7F * var40 + 0.1F, c(d(-1, var40), var8));
                  }
                  break;
               case Shades:
                  float var32 = (float)(var10 % 4.0 / 0.6);
                  this.a(var1, f_eq, var2 + 9.0F, var3 + 2.5F, 7.0F, -0.22F + var12 * 0.5F, 1.0F, var13);
                  if (var32 < 1.0F) {
                     this.a(
                        var1, var2 + 4.0F + 10.0F * var32, var3 + 1.5F + 1.5F * var32, 4.0F, c(d(-1, 0.7F * (float)Math.sin(3.141592653589793 * var32)), var8)
                     );
                  }
                  break;
               case Umbrella:
                  this.a(var1, f_er, var2 + 6.0F, var3 - 4.0F, 15.0F, -0.18F + var12, 1.0F, var13);

                  for (int var31 = 0; var31 < 2; var31++) {
                     float var39 = (float)((var10 * 0.9 + var31 * 0.5) % 1.0);
                     float var47 = var2 + (var31 == 0 ? -1.0F : 12.0F);
                     this.b(var1, var47, var3 + 1.0F + var39 * 14.0F, 0.8F, c(d(-4203522, (1.0F - var39) * 0.8F), var8));
                  }
                  break;
               case SunHat:
                  this.a(var1, f_eP, var2 + 6.5F, var3 - 1.5F, 17.0F, -0.28F + var12, 1.0F, var13);
                  float var30 = (float)(var10 % 3.6 / 0.9);
                  if (var30 < 1.0F) {
                     float var38 = (float)Math.sin(3.141592653589793 * var30);
                     this.a(var1, var2 + 12.5F, var3 - 6.0F, 2.4F * var38 + 0.3F, var30 * 1.5F, -6232, var38, var8);
                  }
                  break;
               case Planet:
                  double var29 = var10 * 0.7;
                  float var46 = var2 + var4 / 2.0F + (float)Math.cos(var29) * (var4 / 2.0F + 5.0F);
                  float var53 = var3 + var5 / 2.0F + (float)Math.sin(var29) * (var5 / 2.0F + 3.5F);
                  boolean var58 = Math.sin(var29) > 0.0;
                  this.a(var1, var46, var53, 7.0F, c(d(-5917444, var58 ? 0.35F : 0.18F), var8));
                  this.a(var1, f_eN, var46, var53, 10.0F, -0.2F, 1.0F, c(d(-1, var58 ? 1.0F : 0.5F), var8));
                  double var60 = var10 * 2.3;
                  this.b(
                     var1,
                     var46 + (float)Math.cos(var60) * 9.5F,
                     var53 + (float)Math.sin(var60) * 3.0F,
                     0.8F,
                     c(d(-1906448, Math.sin(var60) > 0.0 ? 0.95F : 0.4F), var8)
                  );

                  for (int var65 = 0; var65 < 3; var65++) {
                     float var68 = (float)Math.max(0.0, Math.sin(var10 * 1.5 + var65 * 2.3));
                     this.a(var1, var2 + var4 * (0.2F + 0.35F * var65), var3 - 3.0F - 2.0F * (var65 % 2), 1.8F * var68, 0.0F, -2037761, var68, var8);
                  }
                  break;
               case Crown:
                  float var28 = var2 + var4 / 2.0F;
                  float var37 = var3 - 2.5F + (float)Math.sin(var10 * 1.4) * 0.7F;
                  this.a(var1, var28, var37 - 2.0F, 11.0F, c(d(-16051, 0.3F), var8));
                  int var45 = c(-11654, var8);
                  int var52 = c(-2057684, var8);
                  a(
                     var1,
                     var28 - 5.5F,
                     var37 - 0.5F,
                     var28 - 5.0F,
                     var37 + 1.5F,
                     var28 + 5.0F,
                     var37 + 1.5F,
                     var28 + 5.5F,
                     var37 - 0.5F,
                     var45,
                     var52,
                     var52,
                     var45
                  );

                  for (int var57 = -1; var57 <= 1; var57++) {
                     float var59 = var28 + var57 * 4.6F;
                     float var62 = var28 + var57 * 3.5F;
                     float var64 = var57 == 0 ? 6.5F : 5.0F;
                     a(
                        var1,
                        var59,
                        var37 - var64,
                        var62 - 2.1F,
                        var37 - 0.4F,
                        var62 + 2.1F,
                        var37 - 0.4F,
                        var59,
                        var37 - var64,
                        c(-3904, var8),
                        var45,
                        var45,
                        c(-3904, var8)
                     );
                     float var67 = (float)Math.max(0.0, Math.sin(var10 * 1.8 - var57 * 1.3));
                     this.b(var1, var59, var37 - var64, 0.9F, c(var57 == 0 ? -36952 : -5214977, var8));
                     this.a(var1, var59, var37 - var64, 2.6F * var67, (float)var10 * 0.5F, -1, var67, var8);
                  }
                  break;
               case Sparkle:
                  for (int var26 = 0; var26 < 4; var26++) {
                     float var36 = (float)((var10 * 0.55 + var26 * 0.27) % 1.0);
                     float var42 = (float)Math.sin(3.141592653589793 * var36);
                     var42 *= var42;
                     float var50 = var2 + var4 * f_ex[var26][0] + f_ex[var26][1];
                     float var56 = var3 + var5 * f_ex[var26][2] + f_ex[var26][3];
                     this.a(
                        var1,
                        var50,
                        var56,
                        f_ex[var26][4] * (0.35F + 0.65F * var42),
                        (float)(var10 * 0.8 + var26),
                        var26 % 2 == 0 ? -10556716 : -1004548,
                        0.25F + 0.75F * var42,
                        var8
                     );
                  }

                  double var27 = var10 * 1.1;
                  float var44 = var2 + var4 / 2.0F + (float)Math.cos(var27) * (var4 / 2.0F + 3.0F);
                  float var51 = var3 + var5 / 2.0F + (float)Math.sin(var27) * (var5 / 2.0F + 2.5F);
                  this.a(var1, var44, var51, 3.5F, c(d(-333569, 0.6F), var8));
                  this.b(var1, var44, var51, 0.7F, c(d(-1, 0.85F), var8));
                  break;
               case Fish:
                  double var25 = var10 * 0.9;
                  float var16 = var2 + var4 / 2.0F + (float)Math.cos(var25) * (var4 / 2.0F + 4.0F);
                  float var17 = var3 + var5 / 2.0F + (float)Math.sin(var25) * (var5 / 2.0F + 3.0F);
                  boolean var18 = Math.sin(var25) > 0.0;
                  float var19 = -((float)Math.sin(var25)) >= 0.0F ? 1.0F : -1.0F;
                  this.a(var1, f_es, var16, var17, 6.0F, (float)Math.cos(var25) * 0.3F * var19, -var19, c(d(-1, var18 ? 1.0F : 0.55F), var8));

                  for (int var20 = 0; var20 < 3; var20++) {
                     float var21 = (float)((var10 * 0.6 + var20 / 3.0) % 1.0);
                     float var22 = var2 + var4 * (0.2F + 0.3F * var20) + (float)Math.sin(var10 * 2.0 + var20) * 1.5F;
                     float var23 = var3 + 2.0F - var21 * 14.0F;
                     this.a(var1, var22, var23, 1.2F + 0.6F * var21, 0.5F, c(d(-3147010, 0.8F * (1.0F - var21)), var8));
                  }
                  break;
               case Leaf:
                  this.a(var1, var2 + var4 - 3.0F, var3 + 1.0F, 10.0F, c(d(-429290, 0.3F), var8));
                  this.a(var1, f_ea, var2 + var4 - 3.0F, var3 + 1.0F, 11.0F, 0.7F + var12 * 2.0F, 1.0F, c(-429290, var8));
                  this.a(var1, f_ea, var2 + 2.0F, var3 + var5 - 1.0F, 7.0F, -0.9F - var12, 1.0F, c(-2349530, var8));
                  float var24 = (float)(var10 % 5.0 / 2.6);
                  if (var24 < 1.0F) {
                     float var35 = var2 + var4 - 3.0F + (float)Math.sin(var24 * 7.0) * 5.0F - var24 * 6.0F;
                     this.a(
                        var1,
                        f_ea,
                        var35,
                        var3 + 2.0F + var24 * 22.0F,
                        6.0F,
                        (float)Math.sin(var24 * 9.0) * 1.2F,
                        (float)Math.cos(var24 * 8.0),
                        c(d(-680437, 1.0F - var24 * var24), var8)
                     );
                  }
                  break;
               case Blossom:
                  this.a(var1, var2 + var4 - 2.0F, var3 + 2.0F, 10.0F, c(d(-757066, 0.35F), var8));
                  this.a(var1, f_en, var2 + var4 - 2.0F, var3 + 2.0F, 10.0F, (float)(var10 * 0.4), 1.0F, var13);
                  this.a(var1, f_en, var2 + 3.0F, var3 + var5 - 1.0F, 6.5F, (float)(-var10 * 0.3), 1.0F, c(d(-1, 0.85F), var8));
                  float var14 = (float)(var10 % 4.0 / 2.4);
                  if (var14 < 1.0F) {
                     float var15 = var2 + var4 - 2.0F + (float)Math.sin(var14 * 6.0) * 4.0F + var14 * 5.0F;
                     this.a(
                        var1,
                        f_eg,
                        var15,
                        var3 + 3.0F + var14 * 20.0F,
                        4.0F,
                        (float)(var14 * 6.0),
                        (float)Math.cos(var14 * 9.0),
                        c(d(-1, 1.0F - var14 * var14), var8)
                     );
                  }
            }
         }
      }
   }

   private void l(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = Math.max(0.35F, Math.min(1.0F, var5 / 380.0F));
      this.a(var1, var2 + var4 * 0.25F, var3, var11 * 0.7F, c(d(-4203522, 0.07F), var8));
      this.a(var1, var2 + var4 * 0.8F, var3 + var5 * 0.1F, var11 * 0.55F, c(d(f_b, 0.07F), var8));

      for (int var13 = 0; var13 < 3; var13++) {
         this.a(var1, var2 + var4 * (0.15F + 0.35F * var13), var3 + var5 + var11 * 0.06F, var11 * (0.32F + 0.06F * var13), c(d(-1050881, 0.08F), var8));
      }

      int var32 = Math.max(10, Math.min(150, var4 * var5 / 2600));
      float var14 = (float)Math.sin(var9 * 0.09) * 0.6F + 0.4F;

      for (int var15 = 0; var15 < var32; var15++) {
         double var16 = c(var15, 11);
         double var18 = c(var15, 12);
         float var20 = (float)c(var15, 13);
         int var21;
         float var22;
         float var23;
         if (var20 < 0.45F) {
            var21 = 3;
            var22 = (1.6F + 1.4F * var20) * var12;
            var23 = 0.3F + 0.25F * var20;
         } else if (var20 < 0.85F) {
            var21 = var15 % 3;
            var22 = (3.5F + 3.0F * (var20 - 0.45F)) * var12 + 1.5F;
            var23 = 0.55F;
         } else {
            var21 = var15 % 3;
            var22 = (6.5F + 6.0F * (var20 - 0.85F)) * var12 + 2.0F;
            var23 = 0.85F;
         }

         float var24 = (7.0F + 26.0F * var20) * var12;
         float var25 = var5 + var22 * 2.0F;
         float var26 = var3 - var22 + (float)(((var18 * var25 + var9 * var24) % var25 + var25) % var25);
         float var27 = (float)Math.sin(var9 * (0.5 + 0.7 * var16) + var15) * (4.0F + 9.0F * var20) * var12;
         float var28 = (float)(var9 * ((3.0F + 10.0F * var20) * var12 * var14));
         float var29 = var2 + (float)(((var16 * var4 + var28 + var27) % var4 + var4) % var4);
         this.a(var29, var26, 46.0F, 18.0F * (0.4F + var20));
         var29 += this.f_eK;
         var26 += this.f_eL;
         int var30 = c(d(-1, var23), var8);
         if (var21 == 3) {
            this.a(var1, f_ef[3], var29, var26, var22, 0.0F, 1.0F, var30);
         } else {
            float var31 = (float)(var9 * (0.25 + 0.6 * c(var15, 14)) * (var15 % 2 == 0 ? 1.0 : -1.0)) + var15;
            this.a(var1, f_ef[var21], var29, var26, var22, var31, 1.0F, var30);
         }
      }
   }

   private void e(GuiGraphicsExtractor var1, long var2, float var4) {
      float var5 = this.f_J;
      int var6 = this.f_bx + 10;
      int var7 = this.f_bz - 10;
      int var8 = Math.round((var7 - var6) * var5);
      int var9 = Math.round(15.0F * var5);
      float var10 = g(16.0F);
      int var11 = (var8 * 31 + Math.round(var5 * 100.0F)) * 64 + Math.round(var10 * 2.0F);
      if (f_ey == null || f_ez != var11) {
         f_ez = var11;
         f_ey = a("snowcap", c(var7 - var6, var5, var10));
      }

      Matrix3x2fStack var12 = var1.pose();
      var12.pushMatrix();
      var12.scale(1.0F / var5, 1.0F / var5);
      e(var1)
         .blit(
            RenderPipelines.GUI_TEXTURED,
            f_ey,
            Math.round(var6 * var5),
            Math.round((this.f_by - 5) * var5),
            0.0F,
            0.0F,
            var8,
            var9,
            var8,
            var9,
            var8,
            var9,
            c(-1, var4)
         );
      var12.popMatrix();
      this.f(var1, var2, var4);
   }

   private static float e(float var0, float var1) {
      float var2 = Math.max(40.0F, (var1 - 20.0F) / Math.max(1.0F, Math.round((var1 - 20.0F) / 62.0F)));
      float var3 = var0 - 10.0F;
      if (!(var3 < 0.0F) && !(var3 > var1 - 20.0F)) {
         float var4 = var3 % var2 / var2;
         return 1.2F + 5.0F * (float)Math.sin(3.141592653589793 * var4);
      } else {
         return -1.0F;
      }
   }

   private static NativeImage c(int var0, float var1, float var2) {
      int var3 = Math.round(var0 * var1);
      int var4 = Math.round(15.0F * var1);
      NativeImage var5 = new NativeImage(var3, var4, false);
      float[] var6 = new float[3];
      float[] var7 = new float[3];
      float[] var8 = new float[3];

      for (int var9 = 0; var9 < var3; var9++) {
         for (int var10 = 0; var10 < 3; var10++) {
            float var11 = (var9 + (var10 + 0.5F) / 3.0F) / var1;
            float var12 = c(var11 / 14.0F) * c((var0 - var11) / 14.0F);
            float var13 = 0.55F * (float)Math.sin(var11 * 0.23 + 1.3) + 0.3F * (float)Math.sin(var11 * 0.61 + 4.1) + 0.15F * (float)Math.sin(var11 * 1.7 + 2.2);
            float var14 = (2.3F + 1.3F * var13) * var12;
            float var15 = (1.1F + 0.5F * (float)Math.sin(var11 * 0.37 + 0.7)) * var12;
            float var16 = var11 / 23.0F;
            int var17 = (int)Math.floor(var16);
            float var18 = var16 - var17;
            float var19 = (float)(2.0 + 4.5 * c(var17, 21));
            float var20 = 0.12F + 0.08F * (float)c(var17, 22);
            float var21 = Math.abs(var18 - 0.5F) / var20;
            if (var21 < 1.0F && c(var17, 23) > 0.35) {
               var15 = Math.max(var15, (1.0F + var19 * (1.0F - var21)) * var12);
            }

            float var22 = Math.min(var11 + 10.0F, var0 + 10.0F - var11);
            float var23 = var22 >= var2 ? 0.0F : var2 - (float)Math.sqrt(Math.max(0.0F, var2 * var2 - (var2 - var22) * (var2 - var22)));
            var6[var10] = (5.0F - var14 + var23) * var1;
            var7[var10] = (5.0F + var15 + var23) * var1;
            float var24 = e(var11, var0);
            var8[var10] = var24 < 0.0F ? -100.0F : (5.0F + var24) * var1;
         }

         for (int var25 = 0; var25 < var4; var25++) {
            float var26 = 0.0F;
            float var28 = 0.0F;

            for (int var30 = 0; var30 < 3; var30++) {
               var26 += c(Math.min(var25 + 1.0F, var7[var30]) - Math.max(var25, var6[var30]));
               float var32 = 0.42F * var1;
               var28 += c(Math.min(var25 + 1.0F, var8[var30] + var32) - Math.max(var25, var8[var30] - var32));
            }

            var26 /= 3.0F;
            var28 /= 3.0F;
            float var31 = c((var25 - var6[1]) / Math.max(1.0F, var7[1] - var6[1]));
            int var33 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, -3154453, var31 * var31);
            int var34 = -14796245;
            float var35 = var26 + var28 * (1.0F - var26);
            if (var35 <= 0.001F) {
               var5.setPixel(var9, var25, 0);
            } else {
               int var36 = com.duelsenjoyer.client.theme.ThemeManager.a(var34, var33, var26 / var35);
               var5.setPixel(var9, var25, Math.round(var35 * 255.0F) << 24 | var36 & 16777215);
            }
         }
      }

      return var5;
   }

   private void f(GuiGraphicsExtractor var1, long var2, float var4) {
      float var5 = this.f_bz - this.f_bx - 20;
      double var6 = var2 / 1000.0;
      float var8 = this.f_bx + 10;
      int var9 = Math.max(4, Math.round((var5 - 20.0F) / 21.0F));

      for (int var10 = 0; var10 < var9; var10++) {
         float var11 = 10.0F + (var5 - 20.0F) * (var10 + 0.5F) / var9;
         float var12 = e(var11, var5);
         if (!(var12 < 0.0F)) {
            float var13 = var8 + var11;
            float var14 = this.f_by + var12 + 2.6F;
            int var15 = f_eC[var10 % f_eC.length];
            float var16 = (float)(0.5 + 0.5 * Math.sin(var6 * (1.1 + 0.37 * (var10 % 4)) + var10 * 2.3));
            var16 = var16 * var16 * (3.0F - 2.0F * var16);
            this.a(var1, var13, var14, 6.0F + 3.0F * var16, c(d(var15, 0.18F + 0.32F * var16), var4));
            this.g(var1, var13 - 0.8F, var14 - 2.4F, var13 + 0.8F, var14 - 1.0F, 0.4F, c(-13809094, var4));
            this.b(
               var1,
               var13,
               var14,
               1.7F,
               c(
                  com.duelsenjoyer.client.theme.ThemeManager.a(
                     com.duelsenjoyer.client.theme.ThemeManager.a(var15, -16777216, 0.35F), com.duelsenjoyer.client.theme.ThemeManager.a(var15, -1, 0.35F), var16
                  ),
                  var4
               )
            );
         }
      }
   }

   private void m(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = Math.max(0.35F, Math.min(1.0F, var5 / 380.0F));
      float var13 = var2 + var4 * 0.8F;
      float var14 = var3 + var5 * 0.2F;
      float var15 = var11 * 0.075F;
      this.a(var1, var13, var14, var15 * 6.0F, c(d(-5968, 0.1F), var8));
      this.a(var1, var13, var14, var15 * 2.6F, c(d(-3639, 0.2F), var8));
      this.b(var1, var13, var14, var15, c(d(-3119, 0.92F), var8));
      this.b(var1, var13 - var15 * 0.3F, var14 - var15 * 0.2F, var15 * 0.22F, c(d(-1451600, 0.7F), var8));
      this.b(var1, var13 + var15 * 0.35F, var14 + var15 * 0.3F, var15 * 0.15F, c(d(-1451600, 0.6F), var8));

      for (int var16 = 0; var16 < 5; var16++) {
         float var17 = (float)((c(var16, 31) * var4 + var9 * (6.0 + 4.0 * var16) * var12) % (var4 + 200) - 100.0);
         float var18 = var3 + var5 - var5 * (0.04F + 0.1F * (float)c(var16, 32));
         this.a(var1, var2 + var17, var18, var11 * (0.3F + 0.1F * (var16 % 3)), c(d(var16 % 2 == 0 ? -8627290 : -6511697, 0.1F), var8));
      }

      int var29 = Math.max(2, Math.min(7, var4 / 120));

      for (int var30 = 0; var30 < var29; var30++) {
         double var32 = 11.0 + 5.0 * c(var30, 33);
         double var20 = (var9 + c(var30, 34) * var32) / var32 % 1.0;
         boolean var22 = var30 % 2 == 0;
         float var23 = var2 - 30.0F + (var4 + 60) * (float)(var22 ? var20 : 1.0 - var20);
         float var24 = var3 + var5 * (0.1F + 0.4F * (float)c(var30, 35)) + (float)Math.sin(var9 * 1.6 + var30) * var5 * 0.04F;
         float var25 = (8.0F + 6.0F * (float)c(var30, 36)) * var12;
         float var26 = (float)Math.sin(var9 * (9.0 + var30) + var30 * 1.7);
         int var27 = Math.max(0, Math.min(3, Math.round((var26 + 1.0F) * 1.5F)));
         float var28 = (float)Math.cos(var9 * 1.6 + var30) * 0.12F;
         this.a(var23, var24, 60.0F, 30.0F);
         this.a(var1, f_eh[var27], var23 + this.f_eK, var24 + this.f_eL, var25, var28 + this.f_eL * 0.01F, var22 ? 1.0F : -1.0F, c(-1, var8));
      }

      int var31 = Math.max(1, Math.min(4, var4 / 200));
      float var33 = Math.max(11.0F, Math.min(46.0F, var5 * 0.11F));

      for (int var19 = 0; var19 < var31; var19++) {
         float var34 = var2 + var4 * (var19 + 0.5F) / var31 + (float)(c(var19, 37) - 0.5) * var4 / var31 * 0.5F;
         float var21 = var3 + var5 - var33 * 0.42F;
         float var35 = (float)(0.78 + 0.22 * Math.sin(var9 * 8.0 + var19) * Math.sin(var9 * 13.3 + var19 * 2.0));
         this.a(var1, var34, var21, var33 * 1.6F, c(d(-30177, 0.2F * var35), var8));
         float var36 = var33 * (0.85F + 0.25F * (float)c(var19, 38));
         this.a(var1, f_ei, var34, var21, var36, (float)(c(var19, 39) - 0.5) * 0.2F, 1.0F, c(-1, var8));
         this.a(var1, var34, var21 + var36 * 0.08F, var36 * 0.45F, c(d(-11930, 0.22F * var35), var8));
      }
   }

   private void n(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = Math.max(0.35F, Math.min(1.0F, var5 / 380.0F));
      this.a(var1, var2 + var4 * 0.2F, var3 + var5 * 0.15F, var11 * 0.7F, c(d(-415532, 0.1F), var8));
      this.a(var1, var2 + var4 * 0.85F, var3 + var5 * 0.7F, var11 * 0.6F, c(d(f_m, 0.07F), var8));
      int var13 = Math.max(6, Math.min(70, var4 * var5 / 4800));

      for (int var14 = 0; var14 < var13; var14++) {
         double var15 = c(var14, 41);
         double var17 = c(var14, 42);
         float var19 = (float)c(var14, 43);
         float var20 = (3.5F + 6.5F * var19) * var12 + 1.0F;
         float var21 = (10.0F + 22.0F * var19) * var12;
         float var22 = (8.0F + 20.0F * var19) * var12;
         float var23 = var5 + var20 * 2.0F;
         float var24 = var3 - var20 + (float)(((var17 * var23 + var9 * var21) % var23 + var23) % var23);
         float var25 = (float)Math.sin(var9 * (0.7 + 0.8 * var15) + var14) * 10.0F * var12;
         float var26 = var2 + (float)(((var15 * var4 + var9 * var22 + var25) % var4 + var4) % var4);
         float var27 = (float)(var9 * (0.6 + 1.2 * c(var14, 44)) * (var14 % 2 == 0 ? 1.0 : -1.0)) + var14;
         float var28 = (float)Math.cos(var9 * (1.2 + 1.5 * c(var14, 45)) + var14 * 0.7);
         float var29 = Math.signum(var28) * Math.max(0.25F, Math.abs(var28));
         this.a(var26, var24, 48.0F, 20.0F * (0.4F + var19));
         this.a(var1, f_eg, var26 + this.f_eK, var24 + this.f_eL, var20, var27 + this.f_eK * 0.05F, var29, c(d(-1, 0.45F + 0.5F * var19), var8));
      }
   }

   private void o(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      this.a(var1, var2, var3, var4, var5, var6, var8, 0.3F);
      float var9 = Math.min(var4, var5);
      float var10 = Math.max(0.35F, Math.min(1.0F, var5 / 380.0F));
      int var11 = Math.max(1, Math.min(4, var4 / 240));
      int var12 = var5 < 120 ? 14 : 26;

      for (int var13 = 0; var13 < var11; var13++) {
         long var14 = 3600L + var13 * 830L;
         long var16 = var6 + var13 * 1711L;
         int var18 = (int)(var16 / var14);
         float var19 = (float)(var16 % var14) / 1000.0F;
         float var20 = var2 + var4 * (float)(0.15 + 0.7 * c(var18, var13 * 5 + 1));
         float var21 = var3 + var5 * (float)(0.14 + 0.32 * c(var18, var13 * 5 + 2));
         int var22 = f_eD[(int)(c(var18, var13 * 5 + 3) * f_eD.length) % f_eD.length];
         float var23 = 0.9F;
         if (!(var19 < var23)) {
            float var38 = (var19 - var23) / 2.0F;
            if (var38 < 1.0F) {
               float var39 = (float)Math.pow(1.0F - var38, 1.6);
               float var40 = var9 * (0.13F + 0.05F * (float)c(var18, var13 * 5 + 4));
               float var41 = e(var38);
               this.a(var1, var20, var21, var40 * 1.5F, c(d(var22, 0.22F * var39 * var39), var8));

               for (int var28 = 0; var28 < var12; var28++) {
                  double var29 = (double)var28 / var12 * 3.141592653589793 * 2.0 + c(var28, var18) * 0.3;
                  float var31 = 0.8F + 0.2F * (float)c(var28 + 7, var18);
                  float var32 = 16.0F * var10 * var38 * var38;
                  float var33 = var20 + (float)Math.cos(var29) * var40 * var31 * var41;
                  float var34 = var21 + (float)Math.sin(var29) * var40 * var31 * var41 + var32;
                  float var35 = var20 + (float)Math.cos(var29) * var40 * var31 * var41 * 0.86F;
                  float var36 = var21 + (float)Math.sin(var29) * var40 * var31 * var41 * 0.86F + var32 * 0.9F;
                  int var37 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, var22, Math.min(1.0F, var38 * 2.0F));
                  this.b(var1, var35, var36, 0.8F * var10 + 0.2F, c(d(var37, 0.35F * var39), var8));
                  this.b(var1, var33, var34, 1.2F * var10 + 0.25F, c(d(var37, var39), var8));
               }
            }
         } else {
            float var24 = e(var19 / var23);
            float var25 = var3 + var5 + (var21 - (var3 + var5)) * var24;

            for (int var26 = 0; var26 < 5; var26++) {
               float var27 = var26 * 4.0F * var10;
               this.b(
                  var1,
                  var20,
                  var25 + var27,
                  (1.1F - 0.15F * var26) * var10 + 0.2F,
                  c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var22, 0.4F), (1.0F - var26 / 5.0F) * 0.8F), var8)
               );
            }

            this.a(var1, var20, var25, 6.0F * var10, c(d(var22, 0.35F), var8));
         }
      }
   }

   private void p(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = Math.max(0.35F, Math.min(1.0F, var5 / 380.0F));
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-15840661, 0.16F), var8), c(d(-16644078, 0.35F), var8));
      this.a(var1, var2 + var4 * 0.45F, var3, var11 * 0.8F, c(d(-9967367, 0.1F), var8));
      int var13 = Math.max(3, Math.min(7, var4 / 110));

      for (int var14 = 0; var14 < var13; var14++) {
         float var15 = var2 + var4 * (var14 + 0.5F) / var13 + (float)(c(var14, 51) - 0.5) * var4 * 0.1F;
         float var16 = -0.28F + 0.1F * (float)Math.sin(var9 * 0.17 + var14 * 1.3);
         float var17 = var5 * (0.9F + 0.3F * (float)c(var14, 52));
         float var18 = (float)(0.55 + 0.45 * Math.sin(var9 * 0.45 + var14 * 1.9));
         float var19 = Math.max(6.0F, var4 * (0.05F + 0.04F * (float)c(var14, 53)));
         float var20 = this.f_J;
         int var21 = Math.max(2, Math.round(var17 * var20));
         Identifier var22 = f_ej.c(128);
         if (var22 == null) {
            break;
         }

         int var23 = f_ej.b(128);
         int var24 = Math.max(2, Math.round(var19 * var20));
         Matrix3x2fStack var25 = var1.pose();
         var25.pushMatrix();
         var25.scale(1.0F / var20, 1.0F / var20);
         var25.translate(var15 * var20, var3 * var20);
         var25.rotate(var16);
         e(var1)
            .blit(RenderPipelines.GUI_TEXTURED, var22, -var24 / 2, 0, 0.0F, 0.0F, var24, var21, var23, 128, var23, 128, c(d(-5901316, 0.09F * var18), var8));
         var25.popMatrix();
      }

      int var26 = Math.max(6, Math.min(40, var4 * var5 / 9000));

      for (int var27 = 0; var27 < var26; var27++) {
         float var29 = var5 + 4.0F;
         float var31 = var3 - 2.0F + (float)(((c(var27, 54) * var29 + var9 * (2.0 + 3.0 * c(var27, 55)) * var12) % var29 + var29) % var29);
         float var33 = var2 + (float)(c(var27, 56) * var4) + (float)Math.sin(var9 * 0.3 + var27) * 5.0F * var12;
         this.b(var1, var33, var31, 0.5F + 0.4F * (float)c(var27, 57), c(d(-3147010, 0.25F), var8));
      }

      int var28 = Math.max(5, Math.min(42, var4 * var5 / 8000));

      for (int var30 = 0; var30 < var28; var30++) {
         float var32 = (float)c(var30, 58);
         float var34 = (1.0F + 3.2F * var32 * var32) * var12 + 0.4F;
         float var35 = (14.0F + 30.0F * var32) * var12;
         float var36 = var5 + var34 * 2.0F;
         float var37 = var3 + var5 + var34 - (float)(((c(var30, 59) * var36 + var9 * var35) % var36 + var36) % var36);
         float var39 = var2 + (float)(c(var30, 60) * var4) + (float)Math.sin(var9 * (1.5 + var32) + var30) * (2.0F + 3.0F * var32) * var12;
         float var41 = 0.25F + 0.35F * var32;
         this.a(var39, var37, 44.0F, 16.0F * (0.4F + var32));
         var39 += this.f_eK;
         var37 += this.f_eL;
         this.b(var1, var39, var37, var34, c(d(-9967367, 0.06F * (0.5F + var32)), var8));
         this.a(var1, var39, var37, var34, Math.max(0.5F, var34 * 0.18F), c(d(-3147010, var41), var8));
         this.b(var1, var39 - var34 * 0.35F, var37 - var34 * 0.38F, Math.max(0.35F, var34 * 0.26F), c(d(-1, var41 * 1.3F), var8));
      }
   }

   private void f(float var1, float var2) {
      this.f_eE = var1;
      this.f_eF = var2;
      long var3 = Util.getMillis();
      float var5 = Math.max(0.0F, Math.min(0.1F, (float)(var3 - this.f_eJ) / 1000.0F));
      this.f_eJ = var3;
      float var6 = Math.max(-1.0F, Math.min(1.0F, (var1 / Math.max(1.0F, this.width) - 0.5F) * 2.0F));
      float var7 = Math.max(-1.0F, Math.min(1.0F, (var2 / Math.max(1.0F, this.height) - 0.5F) * 2.0F));
      float var8 = 1.0F - (float)Math.exp(-var5 * 2.2F);
      this.f_eH = this.f_eH + (var6 - this.f_eH) * var8;
      this.f_eI = this.f_eI + (var7 - this.f_eI) * var8;
   }

   private float a(float var1, int var2) {
      return this.f_eG ? -this.f_eH * var1 * var2 * 0.022F : 0.0F;
   }

   private float b(float var1, int var2) {
      return this.f_eG ? -this.f_eI * var1 * var2 * 0.014F : 0.0F;
   }

   private void a(float var1, float var2, float var3, float var4) {
      this.f_eK = 0.0F;
      this.f_eL = 0.0F;
      if (this.f_eG) {
         float var5 = var1 - this.f_eE;
         float var6 = var2 - this.f_eF;
         float var7 = var5 * var5 + var6 * var6;
         if (var7 < var3 * var3 && var7 > 1.0E-4F) {
            float var8 = (float)Math.sqrt(var7);
            float var9 = 1.0F - var8 / var3;
            float var10 = var9 * var9 * var4;
            this.f_eK = var5 / var8 * var10;
            this.f_eL = var6 / var8 * var10;
         }
      }
   }

   private static float a(double var0, double var2, double var4, int var6) {
      double var7 = ((var0 + c(var6, 991) * var2) % var2 + var2) % var2;
      return var7 < var4 ? (float)(var7 / var4) : -1.0F;
   }

   private static int a(double var0, double var2, int var4) {
      return (int)Math.floor((var0 + c(var4, 991) * var2) / var2);
   }

   private static void a(
      GuiGraphicsExtractor var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      if (f_p > 0) {
         if (f_o == null) {
            f_o = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 8);
         }

         f_o.a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      } else {
         com.duelsenjoyer.client.util.QuadBatchRenderer var13 = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var0, 1);
         var13.a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
         var13.b(var0);
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      float var10 = var4 - var2;
      float var11 = var5 - var3;
      float var12 = (float)Math.sqrt(var10 * var10 + var11 * var11);
      if (!(var12 < 1.0E-4F) && (var8 | var9) >>> 24 != 0) {
         float var13 = 1.0F / this.f_J;
         float var14 = -var11 / var12;
         float var15 = var10 / var12;
         float var16 = var6 * 0.5F + var13 * 0.6F;
         float var17 = var7 * 0.5F + var13 * 0.6F;
         int var18 = var6 < var13 ? d(var8, Math.max(0.15F, var6 / var13)) : var8;
         int var19 = var7 < var13 ? d(var9, Math.max(0.15F, var7 / var13)) : var9;
         int var20 = var18 & 16777215;
         int var21 = var19 & 16777215;
         a(var1, var2 + var14 * var16, var3 + var15 * var16, var2, var3, var4, var5, var4 + var14 * var17, var5 + var15 * var17, var20, var18, var19, var21);
         a(var1, var2, var3, var2 - var14 * var16, var3 - var15 * var16, var4 - var14 * var17, var5 - var15 * var17, var4, var5, var18, var20, var21, var19);
      }
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this.a(var1, var2, var3, var4, var5, var6, 0.0F, var7, var7 & 16777215);
      this.a(var1, var2, var3, var2 + (var4 - var2) * 0.45F, var3 + (var5 - var3) * 0.45F, var6 * 3.0F, 0.0F, d(var7, 0.25F), var7 & 16777215);
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8) {
      if (!(var4 < 0.25F) && !(var7 <= 0.01F)) {
         this.a(var1, var2, var3, var4 * 2.6F, c(d(var6, 0.3F * var7), var8));
         this.a(var1, f_eM, var2, var3, var4 * 2.0F, var5, 1.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var6, -1, 0.5F), var7), var8));
      }
   }

   private void c(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      Matrix3x2fStack var8 = var1.pose();
      var8.pushMatrix();
      var8.translate(var2, var3);
      if (var6 != 0.0F) {
         var8.rotate(var6);
      }

      var8.scale(1.0F, var5);
      this.a(var1, 0.0F, 0.0F, var4, var7);
      var8.popMatrix();
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, double var6, float var8, double var9, int var11, int var12) {
      float var13 = a(var6, var9, 2.6, var11);
      if (!(var13 < 0.0F)) {
         int var14 = a(var6, var9, var11);
         float var15 = q(var5);
         float var16 = var2 + var4 * (0.12F + 0.5F * (float)c(var14, var11 + 1));
         float var17 = var3 + var5 * (0.05F + 0.15F * (float)c(var14, var11 + 2));
         float var18 = var16 + var4 * 0.32F;
         float var19 = var17 + var5 * 0.16F;
         float var20 = Math.min(1.0F, var13 / 0.45F);
         float var21 = e(var20);
         float var22 = var16 + (var18 - var16) * var21;
         float var23 = var17 + (var19 - var17) * var21;
         if (var13 < 0.45F) {
            float var24 = Math.min(1.0F, var20 * 3.0F) * (90.0F * var15 + 20.0F);
            float var25 = var18 - var16;
            float var26 = var19 - var17;
            float var27 = (float)Math.sqrt(var25 * var25 + var26 * var26);
            this.b(
               var1,
               var22,
               var23,
               var22 - var25 / var27 * var24,
               var23 - var26 / var27 * var24,
               1.6F * var15 + 0.5F,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var12, -1, 0.6F), 0.95F), var8)
            );
            this.a(var1, var22, var23, 10.0F * var15 + 3.0F, c(d(var12, 0.6F), var8));
         } else {
            float var32 = (var13 - 0.45F) / 0.55F;
            this.a(var1, var18, var19, (14.0F + 20.0F * var32) * var15 + 3.0F, c(d(var12, 0.45F * (1.0F - var32)), var8));

            for (int var33 = 0; var33 < 9; var33++) {
               double var34 = var33 / 9.0 * 3.141592653589793 * 2.0 + c(var14, var33 + var11) * 0.6;
               float var28 = (6.0F + 16.0F * (float)c(var33, var14 + var11)) * var15 * e(var32);
               float var29 = var18 + (float)Math.cos(var34) * var28;
               float var30 = var19 + (float)Math.sin(var34) * var28 + var32 * var32 * 10.0F * var15;
               float var31 = (float)(0.6 + 0.4 * Math.sin(var6 * 9.0 + var33));
               this.a(
                  var1,
                  var29,
                  var30,
                  (2.2F * var15 + 0.6F) * (1.0F - var32 * 0.6F),
                  (float)(var6 * 1.5 + var33),
                  var33 % 2 == 0 ? var12 : -1,
                  var31 * (1.0F - var32),
                  var8
               );
            }
         }
      }
   }

   private static int a(boolean var0, float var1, float var2) {
      float var3 = var1 * 104.0F;
      float var4 = var2 * 40.0F;
      float var5 = var3 / 104.0F;
      float var6 = 11.0F * (float)Math.pow(Math.sin(3.141592653589793 * Math.min(1.0, 0.08 + var5 * 0.92)), 0.75) * (var5 < 0.25F ? 0.55F + 1.8F * var5 : 1.0F);
      float var7 = 20.0F + 1.5F * (float)Math.sin(var5 * 3.0);
      float var8 = var4 - var7;
      boolean var9 = Math.abs(var8) < var6 && var3 > 10.0F && var3 < 102.0F;
      boolean var10 = a(var3, var4, 14.0F, 19.0F, 1.0F, 8.0F, 4.0F, 20.0F) || a(var3, var4, 14.0F, 21.0F, 1.0F, 32.0F, 4.0F, 20.0F);
      boolean var11 = a(var3, var4, 70.0F, 27.0F, 62.0F, 35.0F, 52.0F, 38.5F, 2.8F, 1.0F) >= 0.0F;
      boolean var12 = a(var3, var4, 36.0F, 12.0F, 44.0F, 11.0F, 42.0F, 7.5F);
      if (!var9 && !var10 && !var11 && !var12) {
         return 0;
      }

      if (var9 && var8 > var6 * 0.25F && var3 > 55.0F) {
         float var14 = (float)Math.sin(var4 * 2.2F);
         return var0 ? (var14 > 0.6F ? -1452545 : -1) : (var14 > 0.6F ? -7563094 : -3550498);
      }

      if (var9 && a((double)(var3 - 92.0F), (double)(var4 - 17.0F)) < 1.2) {
         return -16051680;
      }

      int var13 = var0
         ? com.duelsenjoyer.client.theme.ThemeManager.a(-659201, -3885571, c(0.5F - var8 / 22.0F))
         : com.duelsenjoyer.client.theme.ThemeManager.a(-11904400, -14405567, c(0.5F - var8 / 22.0F));
      return var11 ? com.duelsenjoyer.client.theme.ThemeManager.a(var13, -1, 0.35F) : var13;
   }

   private void q(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      float var13 = this.a(0.15F, var4);
      float var14 = this.b(0.15F, var5);
      int var15 = var3 + Math.round(var5 * 0.7F + var14);
      a(var1, var2, var3, var2 + var4, var15, c(d(-15003600, 0.34F), var8), c(d(-10738878, 0.3F), var8));
      a(var1, var2, var15, var2 + var4, var3 + var5, c(d(-16115678, 0.34F), var8), c(d(-16513010, 0.4F), var8));
      this.a(var1, var2, var3, var4, Math.max(4, Math.round(var5 * 0.38F)), var6, var8, 0.14F);
      float var16 = var2 + var4 * 0.62F + var13;
      float var17 = var15;
      float var18 = (float)(0.5 + 0.5 * Math.sin(var9 * 0.35));
      this.a(var1, var16, var17, var11 * 1.15F, c(d(-34215, 0.085F + 0.02F * var18), var8));
      this.a(var1, var16, var17, var11 * 0.46F, c(d(-19846, 0.12F + 0.03F * var18), var8));
      float var19 = var11 * 0.065F;
      e(var1).enableScissor(var2, var3, var2 + var4, Math.max(var3, var15));
      this.a(var1, var16, var17 - var19 * 0.1F, var19 * 3.2F, c(d(-11616, 0.22F + 0.05F * var18), var8));
      this.a(var1, var16 - var19, var17 - var19 * 0.85F, var16 + var19, var17 + var19 * 1.15F, var19, c(d(-8011, 0.5F), var8), c(d(-34215, 0.42F), var8));
      e(var1).disableScissor();
      this.c(var1, var16, var17, var11 * 0.85F, 0.09F, 0.0F, c(d(-14432, 0.2F + 0.04F * var18), var8));
      int var20 = Math.max(10, Math.min(48, var4 / 14));
      float var21 = var11 * var11 * 0.3F;

      for (int var22 = 0; var22 < 3; var22++) {
         float var23 = var15 - var5 * (0.022F + 0.028F * var22);
         float var24 = 0.0F;
         float var25 = 0.0F;
         int var26 = 0;

         for (int var27 = 0; var27 <= var20; var27++) {
            float var28 = (float)var27 / var20;
            float var29 = var2 + var4 * var28;
            float var30 = var23 + (float)Math.sin(var28 * 21.0 + var9 * (0.8 + 0.3 * var22) + var22 * 2.0) * 1.2F * var12;
            float var31 = (float)Math.exp(-(var29 - var16) * (var29 - var16) / var21);
            int var32 = c(d(-13920, (0.035F + 0.08F * var31) * (1.0F - 0.25F * var22)), var8);
            if (var27 > 0) {
               this.a(var1, var24, var25, var29, var30, 0.6F * var12 + 0.3F, 0.6F * var12 + 0.3F, var26, var32);
            }

            var24 = var29;
            var25 = var30;
            var26 = var32;
         }
      }

      float var33 = var3 + var5 - var15;
      int var34 = Math.max(5, Math.min(28, Math.round(var33 / 4.0F)));

      for (int var35 = 0; var35 < var34; var35++) {
         float var37 = (float)var35 / var34;
         float var39 = var15 + 1.5F + var33 * (float)Math.pow(var37, 1.5) * 0.92F;
         float var41 = (float)(0.5 + 0.5 * Math.sin(var9 * 1.1 + var35 * 1.9) * Math.sin(var9 * 0.7 - var35 * 0.7));
         float var43 = var11 * (0.03F + 0.12F * var37) * (0.45F + 0.55F * var41);
         float var45 = (float)Math.sin(var9 * 0.5 + var35 * 2.1) * var11 * 0.02F * var37;
         float var47 = (0.5F + 1.1F * var37) * var12 + 0.2F;
         int var49 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-11610, -28821, var37), (0.06F + 0.16F * var41) * (1.0F - 0.55F * var37)), var8);
         this.a(var1, var16 + var45 - var43, var39, var16 + var45, var39, var47, var47, var49 & 16777215, var49);
         this.a(var1, var16 + var45, var39, var16 + var45 + var43, var39, var47, var47, var49, var49 & 16777215);
      }

      int var36 = var5 < 160 ? 2 : 6;

      for (int var38 = 0; var38 < var36; var38++) {
         float var40 = (float)(((c(var38, 501) + var9 * (0.01 + 0.006 * c(var38, 502))) % 1.0 + 1.0) % 1.0);
         float var42 = (float)Math.sin(3.141592653589793 * var40);
         float var44 = var2 - var4 * 0.2F + var4 * 1.4F * var40 + var13 * 1.5F;
         float var46 = var15 + var33 * (0.12F + 0.78F * (float)c(var38, 503));
         float var48 = var4 * (0.05F + 0.07F * (float)c(var38, 504));
         float var50 = (0.5F + 0.6F * (float)c(var38, 505)) * var12 + 0.2F;
         int var51 = c(d(-10556716, 0.11F * var42), var8);
         this.a(var1, var44 - var48, var46, var44, var46, var50, var50, var51 & 16777215, var51);
         this.a(var1, var44, var46, var44 + var48, var46, var50, var50, var51, var51 & 16777215);
      }
   }

   private void r(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      int var13 = var3 + Math.round(var5 * 0.7F + this.b(0.15F, var5));
      float var14 = var3 + var5 - var13;
      float var15 = var2 + var4 * 0.62F + this.a(0.15F, var4);
      int var16 = Math.max(2, Math.min(8, var4 * var5 / 26000));

      for (int var17 = 0; var17 < var16; var17++) {
         double var18 = 3.2 + 2.4 * c(var17, 511);
         double var20 = var9 + c(var17, 512) * var18;
         int var22 = (int)Math.floor(var20 / var18);
         float var23 = (float)(var20 % var18 / var18);
         float var24 = (float)Math.sin(3.141592653589793 * var23);
         var24 = var24 * var24 * var24;
         float var25 = var13 + var14 * (0.06F + 0.55F * (float)c(var22, var17 + 514));
         float var26 = var15 + ((float)c(var22, var17 + 513) - 0.5F) * var11 * (0.08F + 0.3F * (var25 - var13) / Math.max(1.0F, var14));
         this.a(var1, var26, var25, (1.0F + 1.2F * (float)c(var22, var17 + 515)) * var12 * (0.6F + 0.4F * var24) + 0.3F, 0.0F, -7496, var24 * 0.5F, var8);
      }

      this.a(var1, var2, var3, var4, var5, var9, var8, var5 < 160 ? 4 : 12, -15253);
   }

   private void s(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      float var13 = Math.max(0.6F, var12);
      float var14 = this.a(0.1F, var4);
      float var15 = this.b(0.1F, var5);
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-16052176, 0.34F), var8), c(d(-16513780, 0.3F), var8));

      for (int var16 = 0; var16 < 7; var16++) {
         float var17 = var16 / 6.0F;
         float var18 = var2 + var4 * (0.06F + 0.88F * var17) + (float)Math.sin(var9 * 0.03 + var16 * 1.7) * var4 * 0.02F + var14 * (0.6F + 0.4F * var17);
         float var19 = var3 + var5 * (0.8F - 0.58F * var17) + (float)Math.cos(var9 * 0.025 + var16 * 2.3) * var5 * 0.03F + var15;
         float var20 = 0.75F + 0.25F * (float)Math.sin(var9 * 0.12 + var16 * 1.3);
         float var21 = var11 * (0.36F + 0.22F * (float)c(var16, 601));
         int var22 = f_eR[var16 % f_eR.length];
         this.c(var1, var18, var19, var21, 0.55F, -0.5F + 0.25F * ((float)c(var16, 602) - 0.5F), c(d(var22, (var16 % 4 == 2 ? 0.04F : 0.07F) * var20), var8));
      }

      this.c(var1, var2 + var4 * 0.52F + var14, var3 + var5 * 0.48F + var15, var11 * 0.55F, 0.28F, -0.5F, c(d(-2037761, 0.045F), var8));
      this.a(var1, var2, var3, var4, var5, var6, var8, 0.7F);
      int var24 = Math.max(4, Math.min(22, var4 * var5 / 14000));

      for (int var25 = 0; var25 < var24; var25++) {
         float var26 = (float)c(var25, 611);
         float var27 = ((float)c(var25, 612) - 0.5F) * var5 * 0.42F;
         float var28 = var2 + var4 * (0.06F + 0.88F * var26) + var14;
         float var30 = var3 + var5 * (0.8F - 0.58F * var26) + var27 + var15;
         this.a(var28, var30, 36.0F, 10.0F);
         var28 += this.f_eK;
         var30 += this.f_eL;
         float var32 = (float)(0.5 + 0.5 * Math.sin(var9 * (0.5 + 1.4 * c(var25, 614)) + var25 * 1.7));
         var32 *= var32;
         int var23 = f_eS[var25 % f_eS.length];
         if (c(var25, 613) > 0.7) {
            this.a(var1, var28, var30, (1.4F + 1.6F * var32) * var13, 0.0F, var23, 0.25F + 0.65F * var32, var8);
         } else {
            this.b(var1, var28, var30, (0.5F + 0.5F * (float)c(var25, 615)) * var13, c(d(var23, 0.3F + 0.6F * var32), var8));
         }
      }
   }

   private void t(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      int var12 = var5 < 160 ? 4 : 12;

      for (int var13 = 0; var13 < var12; var13++) {
         float var14 = var4 + 40.0F;
         float var15 = (float)(((c(var13, 631) * var14 + var9 * ((3.0F + 4.0F * (float)c(var13, 632)) * var11)) % var14 + var14) % var14);
         float var16 = var2 - 20.0F + var15;
         float var17 = var3 + var5 * (0.15F + 0.75F * (float)c(var13, 633)) - var15 * 0.25F;
         var17 = var3 + ((var17 - var3) % var5 + var5) % var5;
         this.a(var16, var17, 40.0F, 14.0F);
         float var18 = (float)(0.5 + 0.5 * Math.sin(var9 * 1.3 + var13 * 1.9));
         int var19 = var13 % 3 == 0 ? -415532 : -3681538;
         this.a(var1, var16 + this.f_eK, var17 + this.f_eL, 2.4F * var11 + 0.8F, c(d(var19, 0.14F * var18), var8));
         this.b(var1, var16 + this.f_eK, var17 + this.f_eL, 0.45F * var11 + 0.3F, c(d(var19, 0.25F + 0.4F * var18), var8));
      }

      this.a(var1, var2, var3, var4, var5, var6, var8, 3, -3681538);
      this.a(var1, var2, var3, var4, var5, var9, var8, 47.0, 53, -415532);
   }

   private static boolean a(float var0, float var1, float var2, float var3, float var4) {
      float var5 = (var0 - var2) / var4 * 1.12F;
      float var6 = -(var1 - var3) / var4 * 1.12F + 0.1F;
      float var7 = var5 * var5 + var6 * var6 - 0.9F;
      return var7 * var7 * var7 - var5 * var5 * var6 * var6 * var6 < 0.0F;
   }

   private static boolean b(float var0, float var1, float var2, float var3, float var4) {
      double var5 = Math.atan2(var0 - var2, var3 - var1);
      double var7 = 1.2566370614359172;
      double var9 = Math.abs(((var5 + var7 / 2.0) % var7 + var7) % var7 - var7 / 2.0);
      double var11 = a((double)(var0 - var2), (double)(var1 - var3)) / var4;
      double var13 = 0.5 * Math.cos(var7 / 2.0);
      double var15 = 0.5 * Math.sin(var7 / 2.0);
      double var17 = var11 * Math.cos(var9);
      double var19 = var11 * Math.sin(var9);
      return (var17 - 1.0) * var15 - var19 * (var13 - 1.0) <= 0.0;
   }

   private static boolean g(float var0, float var1) {
      return b(var0, var1, 0.27F, 0.78F, 0.17F, 0.13F)
         || b(var0, var1, 0.73F, 0.7F, 0.17F, 0.13F)
         || var0 > 0.34F && var0 < 0.44F && var1 > 0.2F && var1 < 0.78F
         || var0 > 0.8F && var0 < 0.9F && var1 > 0.12F && var1 < 0.7F
         || var0 > 0.34F && var0 < 0.9F && var1 > 0.2F - (var0 - 0.34F) * 0.145F && var1 < 0.38F - (var0 - 0.34F) * 0.145F;
   }

   private static boolean a(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = Math.max(0.0F, Math.max(var2 + var6 - var0, var0 - (var4 - var6)));
      float var8 = Math.max(0.0F, Math.max(var3 + var6 - var1, var1 - (var5 - var6)));
      return var7 * var7 + var8 * var8 <= var6 * var6 && var0 >= var2 && var0 <= var4 && var1 >= var3 && var1 <= var5;
   }

   private static int a(boolean var0, float var1, int var2, int var3) {
      return var0 ? com.duelsenjoyer.client.theme.ThemeManager.a(var2, var3, var1) : com.duelsenjoyer.client.theme.ThemeManager.a(-5714, -3569118, var1);
   }

   private void u(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-15070412, 0.42F), var8), c(d(-15596004, 0.4F), var8));
      this.a(var1, var2 + var4 * 0.22F, var3, var11 * 0.7F, c(d(f_eT[0], 0.11F), var8));
      this.a(var1, var2 + var4 * 0.8F, var3 + var5 * 0.08F, var11 * 0.6F, c(d(f_eT[1], 0.08F), var8));
      this.c(var1, var2 + var4 * 0.5F, var3 + var5, var11 * 1.1F, 0.4F, 0.0F, c(d(f_eT[2], 0.13F), var8));

      for (int var13 = 0; var13 < 4; var13++) {
         boolean var14 = var13 % 2 == 0;
         float var15 = var2 + var4 * (var14 ? 0.04F + 0.05F * var13 : 0.96F - 0.05F * (var13 - 1));
         double var16 = -1.5707963267948966 + (var14 ? 1.0 : -1.0) * (0.18 + 0.12 * var13) + 0.13 * Math.sin(var9 * (0.13 + 0.03 * var13) + var13 * 1.9);
         float var18 = var5 * 1.15F;
         float var19 = var3 + var5 + 4.0F;
         float var20 = var15 + (float)Math.cos(var16) * var18;
         float var21 = var19 + (float)Math.sin(var16) * var18;

         for (int var22 = 1; var22 <= 5; var22++) {
            int var23 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_eT[var13 % 3], -1, 0.4F), 0.03F), var8);
            this.a(var1, var15, var19, var20, var21, var22 * 3.0F * var12, (float)var22 * var5 * 0.065F, var23, var23 & 16777215);
         }
      }

      int var24 = Math.max(8, Math.min(46, var4 / 24));

      for (int var25 = 0; var25 < var24; var25++) {
         float var27 = (float)c(var25, 741);
         float var29 = var2 + var4 * (var25 + 0.5F * (float)c(var25, 742)) / var24 + this.a(0.15F + 0.3F * var27, var4);
         float var17 = var3 + var5 - var5 * (0.015F + 0.11F * (float)c(var25, 743) * (float)c(var25, 744));
         float var31 = (float)(0.6 + 0.4 * Math.sin(var9 * (0.25 + 0.5 * c(var25, 745)) + var25 * 1.7));
         float var33 = (3.0F + 7.0F * var27) * var12;
         int var35 = f_eT[(int)(c(var25, 746) * 2.99)];
         this.a(var1, var29, var17, var33 * 2.4F, c(d(var35, 0.1F * var31), var8));
         this.b(var1, var29, var17, var33 * 0.8F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var35, -1, 0.25F), (0.09F + 0.07F * (1.0F - var27)) * var31), var8));
      }

      for (int var26 = 0; var26 < 2; var26++) {
         double var28 = 5.3 + 3.1 * var26;
         int var30 = (int)(var9 / var28 % 100000.0);
         float var32 = (float)(var9 % var28) / 0.9F;
         if (var32 < 1.0F) {
            float var34 = Math.min(1.0F, var32 * 6.0F) * (1.0F - var32) * (1.0F - var32);
            float var36 = var2 + var4 * (float)(0.06 + 0.88 * c(var30, 751 + var26));
            float var37 = var3 + var5 - var5 * (0.03F + 0.07F * (float)c(var30, 753 + var26));
            this.a(var1, var36, var37, 26.0F * var12, c(d(-2848, 0.34F * var34), var8));
            this.a(var1, var36, var37, 8.0F * var12, 0.0F, -1, var34, var8);
         }
      }
   }

   private void v(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      int var12 = Math.max(12, Math.min(130, var4 * var5 / 3000));
      float var13 = (float)Math.sin(var9 * 0.08) * 0.6F + 0.4F;

      for (int var14 = 0; var14 < var12; var14++) {
         double var15 = c(var14, 761);
         float var17 = (float)c(var14, 762);
         boolean var18 = var17 < 0.55F;
         float var19 = var18 ? (1.6F + 1.8F * var17) * var11 : (4.2F + 9.0F * (var17 - 0.55F)) * var11 + 1.0F;
         float var20 = var5 + var19 * 2.0F;
         float var21 = var3 - var19 + (float)((c(var14, 763) * var20 + var9 * ((6.0F + 20.0F * var17) * var11)) % var20);
         float var22 = (float)Math.sin(var9 * (0.5 + 0.6 * var15) + var14) * (4.0F + 9.0F * var17) * var11;
         float var23 = var2 + (float)(((var15 * var4 + var9 * ((2.0F + 5.0F * var17) * var11) + var22 * (0.7F + 0.5F * var13)) % var4 + var4) % var4);
         this.a(var23, var21, 50.0F, 20.0F * (0.4F + var17));
         var23 += this.f_eK;
         var21 += this.f_eL;
         int var24 = f_eT[var14 % 5 == 0 ? 0 : (var14 % 5 == 1 ? 1 : (var14 % 5 == 2 ? var14 / 5 % 3 : 2))];
         if (var18) {
            float var25 = (float)(0.5 + 0.5 * Math.sin(var9 * (1.0 + 1.6 * var15) + var14 * 2.1));
            this.a(var1, f_ef[3], var23, var21, var19 * 1.5F, 0.0F, 1.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var24, -1, 0.35F), 0.3F + 0.45F * var25), var8));
         } else {
            float var30 = (float)Math.cos(var9 * (0.7 + 0.9 * c(var14, 764)) + var14 * 0.7);
            float var26 = var30 * var30;
            float var27 = (float)Math.sin(var9 * (0.5 + 0.5 * c(var14, 765)) + var14) * 0.5F + this.f_eK * 0.04F;
            this.a(
               var1,
               f_eU[var14 % 4],
               var23,
               var21,
               var19,
               var27,
               Math.max(0.22F, Math.abs(var30)),
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var24, -1, 0.1F + 0.45F * var26 * var26), 0.5F + 0.4F * var17), var8)
            );
         }
      }
   }

   private void w(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 55.0, 15.0, 77);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         float var13 = 13.0F * var12 + 3.0F;
         float var14 = var13 * 9.0F;
         float var15 = var4 + var13 * 2.0F + var14;
         float var16 = var3 + var5 * (0.05F + 0.03F * (float)c(a(var9, 55.0, 77) % 10007, 78)) + var13 * 0.5F;
         float var17 = var2 - var13 + var15 * var11;
         float var18 = var16 + (float)Math.sin(var17 * 0.02) * var13 * 0.35F;
         byte var19 = 40;
         float var20 = var13 * 0.42F;
         float var21 = 0.0F;
         float var22 = 0.0F;

         for (int var23 = 0; var23 <= var19; var23++) {
            float var24 = (float)var23 / var19;
            float var25 = var17 - var14 * var24;
            float var26 = (float)Math.sin(var24 * 11.0F - var9 * 1.4 % 6.283185307179586) * var13 * 0.42F * var24;
            float var27 = var18 + var26 + var13 * 0.28F * (1.0F - var24);
            if (var23 > 0) {
               float var28 = (1.0F - var24) * 0.85F;
               int var29 = c(d(-15003600, var28), var8);
               int var30 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_eT[var23 / 4 % 3], -1, 0.25F), var28 * 0.8F), var8);
               int var31 = c(d(-5714, var28 * 0.9F), var8);
               a(var1, var25, var27 - var20, var25, var27 + var20, var21, var22 + var20, var21, var22 - var20, var29, var29, var29, var29);
               if (var23 % 4 != 0) {
                  a(
                     var1,
                     var25,
                     var27 - var20 * 0.55F,
                     var25,
                     var27 + var20 * 0.55F,
                     var21,
                     var22 + var20 * 0.55F,
                     var21,
                     var22 - var20 * 0.55F,
                     var30,
                     var30,
                     var30,
                     var30
                  );
               }

               if (var23 % 2 == 0) {
                  a(
                     var1,
                     var25,
                     var27 - var20 * 0.88F,
                     var25,
                     var27 - var20 * 0.68F,
                     var21,
                     var22 - var20 * 0.68F,
                     var21,
                     var22 - var20 * 0.88F,
                     var31,
                     var31,
                     var31,
                     var31
                  );
                  a(
                     var1,
                     var25,
                     var27 + var20 * 0.68F,
                     var25,
                     var27 + var20 * 0.88F,
                     var21,
                     var22 + var20 * 0.88F,
                     var21,
                     var22 + var20 * 0.68F,
                     var31,
                     var31,
                     var31,
                     var31
                  );
               }
            }

            var21 = var25;
            var22 = var27;
         }

         this.a(var1, var17, var18, var13 * 1.7F, c(d(f_eT[2], 0.16F), var8));
         this.a(var1, f_eW, var17, var18, var13 * 1.5F, var17 / (var13 * 0.75F), 1.0F, c(-1, var8));
      }
   }

   private void g(GuiGraphicsExtractor var1, long var2, float var4) {
      float var5 = this.f_J;
      int var6 = this.f_bx + 10;
      int var7 = this.f_bz - this.f_bx - 20;
      int var8 = Math.round(var7 * var5);
      int var9 = Math.round(17.0F * var5);
      float var10 = g(16.0F);
      int var11 = (var8 * 31 + Math.round(var5 * 100.0F)) * 64 + Math.round(var10 * 2.0F);
      if (f_eX == null || f_eY != var11) {
         f_eY = var11;
         f_eX = a("goldcap", d(var7, var5, var10));
      }

      Matrix3x2fStack var12 = var1.pose();
      var12.pushMatrix();
      var12.scale(1.0F / var5, 1.0F / var5);
      e(var1)
         .blit(
            RenderPipelines.GUI_TEXTURED,
            f_eX,
            Math.round(var6 * var5),
            Math.round((this.f_by - 5) * var5),
            0.0F,
            0.0F,
            var8,
            var9,
            var8,
            var9,
            var8,
            var9,
            c(-1, var4)
         );
      var12.popMatrix();
      double var13 = com.duelsenjoyer.client.theme.ThemeManager.b() == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced ? 37.0 : var2 / 1000.0;

      for (int var15 = 0; var15 < 7; var15++) {
         double var16 = 3.4 + 2.2 * c(var15, 781);
         double var18 = var13 / var16 + c(var15, 782);
         int var20 = (int)(var18 % 100000.0);
         float var21 = (float)(var18 % 1.0);
         float var22 = (float)Math.sin(3.141592653589793 * Math.min(1.0F, var21 * 2.2F));
         if (var22 > 0.02F) {
            this.a(var1, var6 + 16.0F + (var7 - 32) * (float)c(var20 * 7 + var15, 783), this.f_by - 0.8F, 2.6F, 0.0F, -3646, var22 * 0.9F, var4);
         }
      }

      this.a(var1, var13, var4);
   }

   private static void h(float var0, float var1) {
      float var2 = c(var0 / 14.0F) * c((var1 - var0) / 14.0F);
      var2 *= 2.0F - var2;
      float var3 = 1.9F + 0.55F * (float)Math.sin(var0 * 0.11 + 0.6) + 0.35F * (float)Math.sin(var0 * 0.29 + 2.0);
      float var4 = 1.3F + 0.35F * (float)Math.sin(var0 * 0.17 + 1.1);
      int var5 = (int)Math.floor(var0 / 19.0F);

      for (int var6 = var5 - 1; var6 <= var5 + 1; var6++) {
         if (!(c(var6, 791) < 0.3)) {
            float var7 = (var6 + 0.3F + 0.4F * (float)c(var6, 792)) * 19.0F;
            float var8 = 2.2F + 6.2F * (float)(c(var6, 793) * c(var6, 793));
            float var9 = 1.15F + 0.55F * (float)c(var6, 794);
            float var10 = Math.abs(var0 - var7);
            if (var10 < var9) {
               var4 = Math.max(var4, 1.0F + var8 + var9 * (float)Math.sqrt(1.0F - var10 * var10 / (var9 * var9)));
            } else if (var10 < var9 + 2.6F) {
               float var11 = 1.0F - (var10 - var9) / 2.6F;
               var4 = Math.max(var4, 1.2F + Math.min(var8, 2.6F) * var11 * var11);
            }
         }
      }

      f_fa[0] = var3 * var2;
      f_fa[1] = var4 * var2;
   }

   private static NativeImage d(int var0, float var1, float var2) {
      int var3 = Math.round(var0 * var1);
      int var4 = Math.round(17.0F * var1);
      NativeImage var5 = new NativeImage(var3, var4, false);
      float[] var6 = new float[3];
      float[] var7 = new float[3];

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < 3; var9++) {
            float var10 = (var8 + (var9 + 0.5F) / 3.0F) / var1;
            h(var10, var0);
            float var11 = Math.min(var10 + 10.0F, var0 + 10.0F - var10);
            float var12 = var11 >= var2 ? 0.0F : var2 - (float)Math.sqrt(Math.max(0.0F, var2 * var2 - (var2 - var11) * (var2 - var11)));
            var6[var9] = (5.0F - f_fa[0] + var12) * var1;
            var7[var9] = (5.0F + f_fa[1] + var12) * var1;
         }

         float var17 = (var7[2] - var7[0]) * 0.5F;
         float var18 = (float)var8 / var3;
         int var19 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(-24656, -16827, c(var18 * 2.2F)), -8820, c(var18 * 2.2F - 1.2F));

         for (int var20 = 0; var20 < var4; var20++) {
            float var13 = 0.0F;

            for (int var14 = 0; var14 < 3; var14++) {
               var13 += c(Math.min(var20 + 1.0F, var7[var14]) - Math.max(var20, var6[var14]));
            }

            var13 /= 3.0F;
            if (var13 <= 0.001F) {
               var5.setPixel(var8, var20, 0);
            } else {
               float var22 = (var20 + 0.5F - var6[1]) / var1;
               float var15 = (var7[1] - var20 - 0.5F) / var1;
               int var16 = com.duelsenjoyer.client.theme.ThemeManager.a(var19, -5742310, 0.55F * c(1.0F - var15 / 1.1F));
               var16 = com.duelsenjoyer.client.theme.ThemeManager.a(var16, -1825, 0.85F * c(1.0F - Math.abs(var22 - 0.75F) / 0.6F));
               if (var17 > 0.4F) {
                  var16 = com.duelsenjoyer.client.theme.ThemeManager.a(var16, -3124, 0.35F);
               } else if (var17 < -0.4F) {
                  var16 = com.duelsenjoyer.client.theme.ThemeManager.a(var16, -6662890, 0.3F);
               }

               var5.setPixel(var8, var20, Math.min(255, Math.round(var13 * 255.0F)) << 24 | var16 & 16777215);
            }
         }
      }

      return var5;
   }

   private static void a(List<float[]> var0, float var1, float var2, float var3, float var4, float var5) {
      for (int var6 = 0; var6 < 6; var6++) {
         double var7 = Math.toRadians(var4 + (var5 - var4) * var6 / 6.0F);
         var0.add(new float[]{var1 + (float)Math.cos(var7) * var3, var2 + (float)Math.sin(var7) * var3});
      }
   }

   private static float[] c(List<float[]> var0) {
      float[] var1 = new float[var0.size() * 2];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2 * 2] = ((float[])var0.get(var2))[0];
         var1[var2 * 2 + 1] = ((float[])var0.get(var2))[1];
      }

      return var1;
   }

   private void N() {
      float var1 = Math.max(3.0F, g(16.0F));
      long var2 = (((this.f_bx * 8191L + this.f_by) * 8191L + this.f_bz) * 8191L + this.f_bA) * 64L + Math.round(var1 * 2.0F);
      if (var2 != this.f_fe) {
         this.f_fe = var2;
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         float var6 = this.f_bx;
         float var7 = this.f_by;
         float var8 = this.f_bz;
         float var9 = this.f_bA;
         float var10 = 2.2F;
         int var11 = Math.max(2, Math.round((var8 - var6 - var1 * 2.0F) / 66.0F));
         float var12 = (var8 - var6 - var1 * 2.0F) / var11;
         int var13 = Math.max(2, Math.round((var9 - var7 - var1 * 2.0F) / 58.0F));
         float var14 = (var9 - var7 - var1 * 2.0F) / var13;

         for (int var15 = 0; var15 < var11 * 12; var15++) {
            float var16 = var15 % 12 / 12.0F;
            var4.add(new float[]{var6 + var1 + var12 * var15 / 12.0F, var7 - var10 + (var10 + 5.5F) * (float)Math.sin(3.141592653589793 * var16)});
         }

         a(var4, var8 - var1, var7 + var1, var1 + var10, -90.0F, 0.0F);

         for (int var26 = 0; var26 < var13 * 8; var26++) {
            var4.add(new float[]{var8 + var10 + 2.0F * (float)Math.sin(3.141592653589793 * (var26 % 8) / 8.0), var7 + var1 + var14 * var26 / 8.0F});
         }

         a(var4, var8 - var1, var9 - var1, var1 + var10, 0.0F, 90.0F);

         for (int var27 = 0; var27 < var11 * 12; var27++) {
            float var30 = var27 % 12 / 12.0F;
            float var17 = var8 - var1 - var12 * var27 / 12.0F;
            float var18 = var9 + var10 + 4.4F * (float)Math.sin(3.141592653589793 * var30);
            var4.add(new float[]{var17, var18});
            if (var27 % 12 == 6 && Math.abs(var17 - (var6 + var8) / 2.0F) > 150.0F) {
               var5.add(new float[]{var17, var18});
            }
         }

         a(var4, var6 + var1, var9 - var1, var1 + var10, 90.0F, 180.0F);

         for (int var28 = 0; var28 < var13 * 8; var28++) {
            var4.add(new float[]{var6 - var10 - 2.0F * (float)Math.sin(3.141592653589793 * (var28 % 8) / 8.0), var9 - var1 - var14 * var28 / 8.0F});
         }

         a(var4, var6 + var1, var7 + var1, var1 + var10, 180.0F, 270.0F);
         var4.add((float[])var4.get(0));
         this.f_fb = c(var4);
         this.f_fd = c(var5);
         float var29 = 0.0F;

         for (int var31 = 1; var31 < var4.size(); var31++) {
            var29 += (float)a(
               (double)(((float[])var4.get(var31))[0] - ((float[])var4.get(var31 - 1))[0]),
               (double)(((float[])var4.get(var31))[1] - ((float[])var4.get(var31 - 1))[1])
            );
         }

         int var32 = Math.max(12, Math.round(var29 / 23.0F));
         float var33 = var29 / var32;
         float var34 = var33 * 0.5F;
         float var19 = 0.0F;
         ArrayList var20 = new ArrayList();

         for (int var21 = 1; var21 < var4.size(); var21++) {
            float[] var22 = (float[])var4.get(var21 - 1);
            float[] var23 = (float[])var4.get(var21);

            float var24;
            for (var24 = (float)a((double)(var23[0] - var22[0]), (double)(var23[1] - var22[1]));
               var34 <= var19 + var24 && var24 > 0.0F && var20.size() < var32;
               var34 += var33
            ) {
               float var25 = (var34 - var19) / var24;
               var20.add(new float[]{var22[0] + (var23[0] - var22[0]) * var25, var22[1] + (var23[1] - var22[1]) * var25});
            }

            var19 += var24;
         }

         this.f_fc = c(var20);
      }
   }

   private void a(GuiGraphicsExtractor var1, double var2, float var4) {
      this.N();
      boolean var5 = com.duelsenjoyer.client.theme.ThemeManager.b() == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced;
      float var6 = this.f_aF;
      float var7 = this.f_aG;
      int var8 = Math.min(this.f_fi.length, this.f_fd.length / 2);
      long var9 = System.nanoTime();
      float var11 = 1.0F - (float)Math.exp(-Math.min(0.1F, (float)(var9 - this.f_fk) / 1.0E9F) * 7.0F);
      this.f_fk = var9;
      d();

      try {
         int var12 = c(-9812605, var4);

         for (int var13 = 2; var13 < this.f_fb.length; var13 += 2) {
            this.a(var1, this.f_fb[var13 - 2], this.f_fb[var13 - 1], this.f_fb[var13], this.f_fb[var13 + 1], 0.9F, 0.9F, var12, var12);
         }

         int var26 = c(-2513855, var4);

         for (int var14 = 0; var14 < var8; var14++) {
            float var15 = this.f_fd[var14 * 2];
            float var16 = this.f_fd[var14 * 2 + 1];
            float var17 = var15 - var6;
            float var18 = var16 + 9.0F - var7;
            float var19 = var5 ? 0.0F : c(1.0F - (var17 * var17 + var18 * var18) / 900.0F);
            this.f_fi[var14] = this.f_fi[var14] + ((var17 > 0.0F ? -0.75F : 0.75F) * var19 - this.f_fi[var14]) * var11;
            this.f_fj[var14] = (float)Math.sin(var2 * 1.25 + var14 * 1.4) * 0.11F + this.f_fi[var14];
            this.a(
               var1, var15, var16, var15 - (float)Math.sin(this.f_fj[var14]) * 5.5F, var16 + (float)Math.cos(this.f_fj[var14]) * 5.5F, 0.7F, 0.7F, var26, var26
            );
         }
      } finally {
         c(var1);
      }

      for (int var24 = 0; var24 < var8; var24++) {
         float var27 = 11.0F;
         float var29 = 4.2F + var27 * 0.5F;
         float var31 = this.f_fd[var24 * 2] - (float)Math.sin(this.f_fj[var24]) * var29;
         float var33 = this.f_fd[var24 * 2 + 1] + (float)Math.cos(this.f_fj[var24]) * var29;
         this.a(var1, var31, var33, 10.0F, c(d(f_eT[(var24 + 1) % 3], 0.22F), var4));
         this.a(var1, f_eV[var24 % f_eV.length], var31, var33, var27, this.f_fj[var24], 1.0F, c(-1, var4));
      }

      int var25 = this.f_fc.length / 2;
      float var28 = var5 ? 10.0F : ClickGuiThemeHelper.c() / 1.1F;

      for (int var30 = 0; var30 < var25; var30++) {
         float var32 = this.f_fc[var30 * 2];
         float var34 = this.f_fc[var30 * 2 + 1];
         float var35 = (float)var30 / var25;
         float var36 = (float)(0.5 + 0.5 * Math.sin(var35 * 3.141592653589793 * 12.0 - var2 * 1.1));
         float var37 = 0.35F + 0.5F * var36 * var36 + 0.1F * (float)Math.sin(var2 * (1.3 + 0.4 * (var30 % 4)) + var30 * 2.3);
         if (!var5) {
            float var20 = c(1.0F - ((var32 - var6) * (var32 - var6) + (var34 - var7) * (var34 - var7)) / 4900.0F);
            var37 += var20 * var20 * 0.6F;
         }

         if (var28 < 1.0F) {
            float var38 = Math.min(var35, 1.0F - var35) * 2.0F;
            var37 += c(1.0F - Math.abs(var38 - e(var28) * 1.1F) / 0.1F) * 0.9F * (1.0F - var28 * 0.5F);
         }

         float var39 = c(var37);
         int var21 = var30 % 4 == 1 ? f_eT[0] : (var30 % 4 == 3 ? f_eT[1] : f_eT[2]);
         this.a(var1, var32, var34, 6.0F + 4.5F * var39, c(d(var21, 0.12F + 0.42F * var39), var4));
         this.b(var1, var32, var34, 2.05F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var21, -15070420, 0.55F - 0.35F * var39), var4));
         this.b(
            var1,
            var32,
            var34,
            1.45F,
            c(
               com.duelsenjoyer.client.theme.ThemeManager.a(
                  com.duelsenjoyer.client.theme.ThemeManager.a(var21, -16777216, 0.25F), com.duelsenjoyer.client.theme.ThemeManager.a(var21, -1, 0.65F), var39
               ),
               var4
            )
         );
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.theme.ThemeManager.I_e var2, long var3, float var5) {
      if (var2 != null && var2 != com.duelsenjoyer.client.theme.ThemeManager.I_e.None && !(var5 <= 0.01F)) {
         this.N();
         com.duelsenjoyer.client.theme.ThemeManager.I_d var6 = com.duelsenjoyer.client.theme.ThemeManager.b();
         boolean var7 = var6 == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced;
         double var8 = var7 ? 37.0 : var3 / 1000.0 * (var6 == com.duelsenjoyer.client.theme.ThemeManager.I_d.Calm ? 0.7 : 1.0);
         int var10 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         int var11 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         float var12 = this.f_aF;
         float var13 = this.f_aG;
         int var14 = this.f_fc.length / 2;
         int var15 = Math.min(this.f_fi.length, this.f_fd.length / 2);
         float var16 = var7 ? 10.0F : ClickGuiThemeHelper.c() / 1.1F;
         long var17 = System.nanoTime();
         float var19 = 1.0F - (float)Math.exp(-Math.min(0.1F, (float)(var17 - this.f_fk) / 1.0E9F) * 7.0F);
         this.f_fk = var17;
         float var20 = this.f_by + 8.0F;
         float var21 = this.f_bA - 2.0F;
         float var22 = (this.f_bx + this.f_bz) / 2.0F;
         float var24 = 0.9F;
         int var23;
         switch (var2) {
            case Aurora:
               var23 = d(com.duelsenjoyer.client.theme.ThemeManager.a(var10, -16051680, 0.45F), 0.7F);
               break;
            case Synthwave:
               var23 = 0;
               break;
            case Rain:
               var23 = -12826018;
               break;
            case Autumn:
               var23 = -8760784;
               var24 = 1.2F;
               break;
            case Snowfall:
            default:
               var23 = d(com.duelsenjoyer.client.theme.ThemeManager.a(var11, -1, 0.5F), 0.3F);
               var24 = 0.7F;
               break;
            case Haunted:
               var23 = -12899755;
               break;
            case Sakura:
               var23 = -9745862;
               var24 = 1.1F;
               break;
            case Fireworks:
               var23 = -11910056;
               break;
            case DeepSea:
               var23 = d(com.duelsenjoyer.client.theme.ThemeManager.a(var10, -16375766, 0.5F), 0.6F);
               break;
            case Summer:
               var23 = -9744846;
               break;
            case Stardust:
               var23 = d(com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.4F), 0.28F);
               var24 = 0.6F;
         }

         boolean var25 = var2 != com.duelsenjoyer.client.theme.ThemeManager.I_e.Synthwave;
         d();

         try {
            if (var2 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Synthwave) {
               int var52 = this.f_fb.length / 2 - 1;

               for (int var56 = 1; var56 <= var52; var56++) {
                  float var28 = (float)(var56 - 1) / var52;
                  float var29 = (float)var56 / var52;
                  int var30 = com.duelsenjoyer.client.theme.ThemeManager.a(var10, var11, 0.5F + 0.5F * (float)Math.sin(var28 * 3.141592653589793 * 6.0 + var8 * 0.8));
                  int var31 = com.duelsenjoyer.client.theme.ThemeManager.a(var10, var11, 0.5F + 0.5F * (float)Math.sin(var29 * 3.141592653589793 * 6.0 + var8 * 0.8));
                  float var32 = 0.85F + 0.15F * (float)Math.sin(var8 * 2.3 + var28 * 40.0);
                  float var33 = this.f_fb[var56 * 2 - 2];
                  float var34 = this.f_fb[var56 * 2 - 1];
                  float var35 = this.f_fb[var56 * 2];
                  float var36 = this.f_fb[var56 * 2 + 1];
                  this.a(var1, var33, var34, var35, var36, 5.0F, 5.0F, c(d(var30, 0.2F * var32), var5), c(d(var31, 0.2F * var32), var5));
                  this.a(
                     var1,
                     var33,
                     var34,
                     var35,
                     var36,
                     1.0F,
                     1.0F,
                     c(com.duelsenjoyer.client.theme.ThemeManager.a(var30, -1, 0.55F), var5),
                     c(com.duelsenjoyer.client.theme.ThemeManager.a(var31, -1, 0.55F), var5)
                  );
               }
            } else {
               int var26 = c(var23, var5);

               for (int var27 = 2; var27 < this.f_fb.length; var27 += 2) {
                  this.a(var1, this.f_fb[var27 - 2], this.f_fb[var27 - 1], this.f_fb[var27], this.f_fb[var27 + 1], var24, var24, var26, var26);
               }
            }

            int var53 = c(
               var2 != com.duelsenjoyer.client.theme.ThemeManager.I_e.Stardust
                     && var2 != com.duelsenjoyer.client.theme.ThemeManager.I_e.Dreamscape
                     && var2 != com.duelsenjoyer.client.theme.ThemeManager.I_e.Aurora
                     && var2 != com.duelsenjoyer.client.theme.ThemeManager.I_e.DeepSea
                  ? var23
                  : d(var23, 0.6F),
               var5
            );

            for (int var57 = 0; var57 < var15; var57++) {
               float var62 = this.f_fd[var57 * 2];
               float var67 = this.f_fd[var57 * 2 + 1];
               float var72 = var62 - var12;
               float var76 = var67 + 9.0F - var13;
               float var82 = var7 ? 0.0F : c(1.0F - (var72 * var72 + var76 * var76) / 900.0F);
               this.f_fi[var57] = this.f_fi[var57] + ((var72 > 0.0F ? -0.75F : 0.75F) * var82 - this.f_fi[var57]) * var19;
               this.f_fj[var57] = (float)Math.sin(var8 * 1.25 + var57 * 1.4) * 0.11F + this.f_fi[var57];
               if (var25) {
                  this.a(
                     var1,
                     var62,
                     var67,
                     var62 - (float)Math.sin(this.f_fj[var57]) * 5.5F,
                     var67 + (float)Math.cos(this.f_fj[var57]) * 5.5F,
                     0.7F,
                     0.7F,
                     var53,
                     var53
                  );
               }
            }

            if (var2 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Fireworks) {
               for (int var58 = 0; var58 < var14; var58++) {
                  float var63 = this.f_fc[var58 * 2];
                  float var68 = this.f_fc[var58 * 2 + 1];
                  if ((!(var68 > var20) || !(var68 < var21)) && (!(var68 >= var21) || !(Math.abs(var63 - var22) < 150.0F))) {
                     float var73 = (float)Math.sin(var8 * 1.6 + var58 * 0.9) * 1.1F
                        + (
                           var7
                              ? 0.0F
                              : c(1.0F - ((var63 - var12) * (var63 - var12) + (var68 - var13) * (var68 - var13)) / 2500.0F) * (var63 > var12 ? 2.5F : -2.5F)
                        );
                     int var77 = f_fg[var58 % f_fg.length];
                     int var83 = c(com.duelsenjoyer.client.theme.ThemeManager.a(var77, -1, 0.25F), var5);
                     int var87 = c(com.duelsenjoyer.client.theme.ThemeManager.a(var77, -16777216, 0.25F), var5);
                     a(
                        var1,
                        var63 - 3.6F,
                        var68 + 0.3F,
                        var63 + var73,
                        var68 + 9.5F,
                        var63 + var73,
                        var68 + 9.5F,
                        var63 + 3.6F,
                        var68 + 0.3F,
                        var83,
                        var87,
                        var87,
                        var83
                     );
                  }
               }
            } else if (var2 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Rain && !var7) {
               for (int var59 = 0; var59 < var14; var59++) {
                  float var64 = this.f_fc[var59 * 2 + 1];
                  if (!(var64 < var21) && !(c(var59, 911) > 0.6)) {
                     double var69 = 2.6 + 3.0 * c(var59, 912);
                     float var78 = (float)((var8 / var69 + c(var59, 913)) % 1.0);
                     if (!(var78 > 0.45F)) {
                        var78 /= 0.45F;
                        float var84 = this.f_fc[var59 * 2];
                        float var88 = var64 + 2.0F + var78 * var78 * 30.0F;
                        int var96 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.6F), 0.7F * (1.0F - var78)), var5);
                        this.a(var1, var84, var88, var84, var88 - 2.0F - 5.0F * var78, 1.1F, 0.0F, var96, var96 & 16777215);
                     }
                  }
               }
            }
         } finally {
            c(var1);
         }

         for (int var54 = 0; var54 < var15; var54++) {
            float var60 = this.f_fj[var54];
            float var65 = 11.0F;
            float var70 = 4.2F + var65 * 0.5F;
            float var74 = this.f_fd[var54 * 2] - (float)Math.sin(var60) * var70;
            float var80 = this.f_fd[var54 * 2 + 1] + (float)Math.cos(var60) * var70;
            int var85 = c(-1, var5);
            switch (var2) {
               case Aurora:
                  this.a(var1, var74, var80, 9.0F, c(d(var54 % 2 == 0 ? var10 : var11, 0.22F), var5));
                  this.a(
                     var1,
                     f_ef[var54 % f_ef.length],
                     var74,
                     var80,
                     9.0F,
                     var60 + (float)(var8 * 0.15),
                     1.0F,
                     c(com.duelsenjoyer.client.theme.ThemeManager.a(var54 % 2 == 0 ? var10 : var11, -1, 0.6F), var5)
                  );
                  break;
               case Synthwave:
                  int var93 = var54 % 2 == 0 ? var10 : var11;
                  float var97 = (float)Math.cos(var60);
                  float var99 = (float)Math.sin(var60);
                  float var111 = this.f_fd[var54 * 2];
                  float var37 = this.f_fd[var54 * 2 + 1] + 1.0F;
                  float var38 = var111 - var97 * 5.0F - var99 * 2.0F;
                  float var39 = var37 - var99 * 5.0F + var97 * 2.0F;
                  float var40 = var111 + var97 * 5.0F - var99 * 2.0F;
                  float var41 = var37 + var99 * 5.0F + var97 * 2.0F;
                  float var42 = var111 - var99 * 11.0F;
                  float var43 = var37 + var97 * 11.0F;
                  this.a(var1, (var38 + var40 + var42) / 3.0F, (var39 + var41 + var43) / 3.0F, 10.0F, c(d(var93, 0.2F), var5));
                  d();

                  try {
                     int var44 = c(com.duelsenjoyer.client.theme.ThemeManager.a(var93, -1, 0.5F), var5);
                     this.a(var1, var38, var39, var40, var41, 1.0F, 1.0F, var44, var44);
                     this.a(var1, var40, var41, var42, var43, 1.0F, 1.0F, var44, var44);
                     this.a(var1, var42, var43, var38, var39, 1.0F, 1.0F, var44, var44);
                     break;
                  } finally {
                     c(var1);
                  }
               case Rain:
                  this.a(var1, f_er, var74, var80, 12.0F, var60 * 1.4F + 3.1416F, 1.0F, c(d(-1, 0.92F), var5));
                  break;
               case Autumn:
                  this.a(var1, f_ea, var74, var80, 11.0F, 1.57F + var60 * 2.0F, var54 % 2 == 0 ? 1.0F : -1.0F, c(f_ff[var54 % f_ff.length], var5));
                  break;
               case Snowfall:
               default:
                  this.a(var1, var74, var80, 11.0F, c(d(var54 % 2 == 0 ? var10 : var11, 0.24F), var5));
                  this.a(var1, var74, var80 - 1.0F, 4.6F, var60, com.duelsenjoyer.client.theme.ThemeManager.a(var54 % 2 == 0 ? var10 : var11, -1, 0.5F), 0.85F, var5);
                  break;
               case Haunted:
                  if (var54 % 2 == 0) {
                     float var91 = 0.7F + 0.3F * (float)Math.sin(var8 * 6.0 + var54 * 2.0) * (float)Math.sin(var8 * 2.3 + var54);
                     this.a(var1, var74, var80, 11.0F, c(d(-30166, 0.26F * var91), var5));
                     this.a(var1, f_ei, var74, var80, 10.0F, var60, 1.0F, var85);
                  } else {
                     int var92 = var7 ? 1 : Math.max(0, Math.min(3, Math.round(((float)Math.sin(var8 * 5.0 + var54) + 1.0F) * 1.5F)));
                     this.a(var1, f_eh[var92], var74, var80, 8.5F, var60, 1.0F, var85);
                  }
                  break;
               case Sakura:
                  float var90 = 0.8F + 0.2F * (float)Math.sin(var8 * 1.9 + var54 * 1.7);
                  this.a(var1, var74, var80, 12.0F, c(d(-19590, 0.3F * var90), var5));
                  this.g(
                     var1,
                     var74 - 3.2F,
                     var80 - 4.2F,
                     var74 + 3.2F,
                     var80 + 4.2F,
                     2.6F,
                     c(com.duelsenjoyer.client.theme.ThemeManager.a(-1550274, -16246, 0.35F + 0.4F * var90), var5)
                  );
                  this.g(var1, var74 - 2.0F, var80 - 5.2F, var74 + 2.0F, var80 - 4.0F, 0.4F, c(-12966368, var5));
                  this.g(var1, var74 - 2.0F, var80 + 4.0F, var74 + 2.0F, var80 + 5.2F, 0.4F, c(-12966368, var5));
                  this.g(var1, var74 - 0.5F, var80 - 3.0F, var74 + 0.5F, var80 + 3.0F, 0.4F, c(d(-3888, 0.7F), var5));
                  break;
               case Fireworks:
                  this.a(var1, var74, var80 - 2.0F, 4.2F, var60 + (float)(var8 * 0.5), -8054, 0.75F + 0.25F * (float)Math.sin(var8 * 3.0 + var54), var5);
                  break;
               case DeepSea:
                  float var89 = (float)Math.sin(var8 * 1.7 + var54 * 1.3);
                  this.a(var1, var74, var80, 10.0F, c(d(var54 % 2 == 0 ? var10 : var11, 0.2F), var5));
                  if (var54 % 3 == 2) {
                     this.a(var1, f_es, var74, var80, 6.5F, var60, var54 % 2 == 0 ? 1.0F : -1.0F, c(d(-1, 0.92F), var5));
                  } else {
                     this.a(var1, f_et, var74, var80, 12.0F * (1.0F - 0.06F * var89), var60, 1.0F + 0.08F * var89, c(d(-1, 0.85F), var5));
                  }
                  break;
               case Summer:
                  this.a(var1, var54 % 3 == 0 ? f_eP : (var54 % 3 == 1 ? f_eq : f_ev), var74, var80, var54 % 3 == 1 ? 6.0F : 11.0F, var60, 1.0F, var85);
                  break;
               case Stardust:
                  this.a(var1, var74, var80, 10.0F, c(d(var11, 0.2F), var5));
                  this.a(var1, f_eN, var74, var80, 9.0F, -0.2F + var60, 1.0F, var85);
            }
         }

         for (int var55 = 0; var55 < var14; var55++) {
            float var61 = this.f_fc[var55 * 2];
            float var66 = this.f_fc[var55 * 2 + 1];
            if (!(var66 >= var21) || !(Math.abs(var61 - var22) < 150.0F)) {
               float var71 = (float)var55 / var14;
               float var75 = (float)(0.5 + 0.5 * Math.sin(var71 * 3.141592653589793 * 10.0 - var8 * 0.9));
               float var81 = 0.3F + 0.45F * var75 * var75 + 0.12F * (float)Math.sin(var8 * (1.3 + 0.4 * (var55 % 4)) + var55 * 2.3);
               float var86 = 0.0F;
               if (!var7) {
                  var86 = c(1.0F - ((var61 - var12) * (var61 - var12) + (var66 - var13) * (var66 - var13)) / 4900.0F);
                  var81 += var86 * var86 * 0.6F;
               }

               if (var16 < 1.0F) {
                  float var94 = Math.min(var71, 1.0F - var71) * 2.0F;
                  var81 += c(1.0F - Math.abs(var94 - e(var16) * 1.1F) / 0.1F) * 0.9F * (1.0F - var16 * 0.5F);
               }

               float var95 = c(var81);
               float var98 = (float)c(var55, 921);
               switch (var2) {
                  case Aurora:
                     int var110 = com.duelsenjoyer.client.theme.ThemeManager.a(var10, var11, 0.5F + 0.5F * (float)Math.sin(var71 * 3.141592653589793 * 4.0 - var8 * 0.6));
                     this.a(var1, var61, var66, 5.0F + 5.0F * var95, c(d(var110, 0.1F + 0.34F * var95), var5));
                     if (var55 % 3 == 0) {
                        this.a(var1, var61, var66, 2.0F + 1.6F * var95, 0.0F, var110, 0.45F + 0.55F * var95, var5);
                     } else {
                        this.b(var1, var61, var66, 1.25F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var110, -1, 0.2F + 0.6F * var95), var5));
                     }
                     break;
                  case Synthwave:
                     if (var55 % 3 == 0) {
                        int var109 = var55 % 2 == 0 ? var10 : var11;
                        this.a(var1, var61, var66, 5.0F + 6.0F * var95, c(d(var109, 0.12F + 0.4F * var95), var5));
                        this.b(var1, var61, var66, 1.5F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var109, -1, 0.5F + 0.5F * var95), var5));
                     }
                     break;
                  case Rain:
                     int var108 = com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.5F);
                     this.a(var1, var61, var66 + 1.0F, 4.0F + 3.0F * var95, c(d(var108, 0.08F + 0.22F * var95), var5));
                     this.a(var1, f_eg, var61, var66 + 1.6F, 3.6F + 1.4F * var98, 1.5708F, 1.0F, c(d(var108, 0.55F + 0.4F * var95), var5));
                     this.b(var1, var61 - 0.5F, var66 + 1.9F, 0.5F, c(d(-1, 0.5F + 0.5F * var95), var5));
                     break;
                  case Autumn:
                     if (var55 % 4 == 3) {
                        this.a(var1, var61, var66, 6.0F + 4.0F * var95, c(d(-15253, 0.14F + 0.4F * var95), var5));
                        this.b(var1, var61, var66, 1.5F, c(com.duelsenjoyer.client.theme.ThemeManager.a(-4688854, -3896, var95), var5));
                     } else {
                        float var107 = var98 * 6.28F + (float)Math.sin(var8 * 1.3 + var55) * 0.22F + var86 * 0.9F;
                        this.a(
                           var1,
                           f_ea,
                           var61,
                           var66 + 1.0F,
                           6.0F + 3.0F * (float)c(var55, 922),
                           var107,
                           var55 % 2 == 0 ? 1.0F : -1.0F,
                           c(com.duelsenjoyer.client.theme.ThemeManager.a(f_ff[var55 % f_ff.length], -16777216, 0.18F * (1.0F - var95)), var5)
                        );
                     }
                     break;
                  case Snowfall:
                  default:
                     int var106 = var55 % 3 == 0
                        ? com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.3F)
                        : (var55 % 3 == 1 ? com.duelsenjoyer.client.theme.ThemeManager.a(var11, -1, 0.3F) : -4333314);
                     float var116 = 4.0F + 6.0F * var98;
                     this.a(var1, var61, var66, var116 + 3.0F * var95, c(d(var106, 0.13F + 0.24F * var95), var5));
                     this.b(var1, var61, var66, 1.3F, c(d(-1, 0.45F + 0.5F * var95), var5));
                     break;
                  case Haunted:
                     int var105 = var55 % 2 == 0 ? -30166 : com.duelsenjoyer.client.theme.ThemeManager.a(var10, -4883457, 0.5F);
                     float var115 = c(var95 * (0.75F + 0.25F * (float)Math.sin(var8 * 7.0 + var55 * 5.1) * (float)Math.sin(var8 * 2.9 + var55)));
                     this.a(var1, var61, var66, 6.0F + 4.5F * var115, c(d(var105, 0.12F + 0.42F * var115), var5));
                     this.b(var1, var61, var66, 1.9F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var105, -15594978, 0.6F - 0.4F * var115), var5));
                     this.b(
                        var1,
                        var61,
                        var66,
                        1.3F,
                        c(
                           com.duelsenjoyer.client.theme.ThemeManager.a(
                              com.duelsenjoyer.client.theme.ThemeManager.a(var105, -16777216, 0.3F), com.duelsenjoyer.client.theme.ThemeManager.a(var105, -1, 0.55F), var115
                           ),
                           var5
                        )
                     );
                     break;
                  case Sakura:
                     int var104 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, var10, 0.3F * (1.0F - var95));
                     if (var95 > 0.55F) {
                        this.a(var1, var61, var66, 7.0F, c(d(var10, 0.3F * (var95 - 0.55F) / 0.45F), var5));
                     }

                     if (var55 % 3 == 2) {
                        this.a(var1, f_eg, var61, var66 + 1.0F, 4.2F, var98 * 6.28F + (float)Math.sin(var8 + var55) * 0.3F, 1.0F, c(var104, var5));
                     } else {
                        this.a(var1, f_en, var61, var66, 5.6F + 2.2F * var98 + 1.2F * var86, (float)(var8 * 0.2) + var55, 1.0F, c(var104, var5));
                     }

                     if (!var7 && var55 % 5 == 1) {
                        double var114 = 6.0 + 5.0 * c(var55, 923);
                        float var118 = (float)((var8 / var114 + c(var55, 924)) % 1.0) / 0.5F;
                        if (var118 < 1.0F) {
                           this.a(
                              var1,
                              f_eg,
                              var61 + (float)Math.sin(var118 * 7.0 + var55) * 5.0F,
                              var66 + 3.0F + var118 * 24.0F,
                              3.6F,
                              var118 * 6.0F,
                              (float)Math.cos(var118 * 9.0),
                              c(d(-1, 1.0F - var118 * var118), var5)
                           );
                        }
                     }
                     break;
                  case Fireworks:
                     if (var66 > var20 && var66 < var21) {
                        int var103 = f_fg[var55 % f_fg.length];
                        this.a(var1, var61, var66, 6.0F + 4.5F * var95, c(d(var103, 0.12F + 0.4F * var95), var5));
                        this.b(
                           var1,
                           var61,
                           var66,
                           1.5F,
                           c(
                              com.duelsenjoyer.client.theme.ThemeManager.a(
                                 com.duelsenjoyer.client.theme.ThemeManager.a(var103, -16777216, 0.3F), com.duelsenjoyer.client.theme.ThemeManager.a(var103, -1, 0.6F), var95
                              ),
                              var5
                           )
                        );
                     } else if (var95 > 0.7F) {
                        this.a(var1, var61, var66 - 1.0F, 2.6F, 0.0F, -3646, (var95 - 0.7F) / 0.3F, var5);
                     }
                     break;
                  case DeepSea:
                     float var102 = var7 ? 0.0F : (float)Math.sin(var8 * 1.2 + var55 * 1.9) * 1.3F;
                     float var113 = 1.4F + 1.5F * var98;
                     int var117 = com.duelsenjoyer.client.theme.ThemeManager.a(var55 % 2 == 0 ? var10 : var11, -1, 0.45F);
                     this.a(var1, var61, var66 + var102, 4.0F + 4.0F * var95, c(d(var117, 0.08F + 0.26F * var95), var5));
                     this.b(var1, var61, var66 + var102, var113, c(d(var117, 0.3F + 0.3F * var95), var5));
                     this.b(var1, var61 - var113 * 0.35F, var66 + var102 - var113 * 0.35F, var113 * 0.32F, c(d(-1, 0.75F), var5));
                     break;
                  case Summer:
                     int var101 = f_fh[var55 % f_fh.length];
                     this.a(var1, var61, var66 + 1.5F, 7.0F + 5.0F * var95, c(d(var101, 0.14F + 0.38F * var95), var5));
                     this.b(
                        var1,
                        var61,
                        var66 + 1.5F,
                        2.6F,
                        c(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(var101, -14019576, 0.45F), var101, var95), var5)
                     );
                     this.b(var1, var61, var66 + 1.5F, 1.7F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var101, -1, 0.25F + 0.5F * var95), var5));
                     this.g(var1, var61 - 0.9F, var66 - 1.6F, var61 + 0.9F, var66 - 0.4F, 0.3F, c(-11913948, var5));
                     break;
                  case Stardust:
                     float var100 = c(var95 * (0.6F + 0.4F * (float)Math.sin(var8 * (1.5 + 2.0 * var98) + var55 * 3.7)));
                     int var112 = var55 % 5 == 0 ? var11 : com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.6F);
                     this.a(var1, var61, var66, (var55 % 5 == 0 ? 3.0F : 1.5F) + 1.8F * var98 + 1.5F * var100, 0.0F, var112, 0.35F + 0.65F * var100, var5);
               }
            }
         }
      }
   }

   private void c(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.a(var1, (var2 + var4) / 2.0F, (var3 + var5) / 2.0F, (var4 - var2) * 0.75F, c(d(com.duelsenjoyer.client.util.BadgeManager.a(0.0F), 0.09F + 0.08F * var7), var8));
      var6 = Math.max(0.5F, var6);
      double var9 = var4 - var2 - 2.0F * var6;
      double var11 = var5 - var3 - 2.0F * var6;
      double var13 = 1.5707963267948966 * var6;
      double var15 = 2.0 * (var9 + var11) + 4.0 * var13;
      byte var17 = 96;
      double var18 = System.currentTimeMillis() % 4200L / 4200.0;
      float var20 = 0.0F;
      float var21 = 0.0F;
      int var22 = 0;
      float var23 = 0.0F;
      d();

      try {
         for (int var24 = 0; var24 <= var17; var24++) {
            double var25 = (double)var24 / var17;
            double var27 = var25 % 1.0 * var15;
            float var29;
            float var30;
            if (var27 < var9) {
               var29 = var2 + var6 + (float)var27;
               var30 = var3;
            } else if ((var27 = var27 - var9) < var13) {
               double var31 = var27 / var6 - 1.5707963267948966;
               var29 = var4 - var6 + (float)Math.cos(var31) * var6;
               var30 = var3 + var6 + (float)Math.sin(var31) * var6;
            } else if ((var27 = var27 - var13) < var11) {
               var29 = var4;
               var30 = var3 + var6 + (float)var27;
            } else if ((var27 = var27 - var11) < var13) {
               double var48 = var27 / var6;
               var29 = var4 - var6 + (float)Math.cos(var48) * var6;
               var30 = var5 - var6 + (float)Math.sin(var48) * var6;
            } else if ((var27 = var27 - var13) < var9) {
               var29 = var4 - var6 - (float)var27;
               var30 = var5;
            } else if ((var27 = var27 - var9) < var13) {
               double var49 = var27 / var6 + 1.5707963267948966;
               var29 = var2 + var6 + (float)Math.cos(var49) * var6;
               var30 = var5 - var6 + (float)Math.sin(var49) * var6;
            } else if ((var27 = var27 - var13) < var11) {
               var29 = var2;
               var30 = var5 - var6 - (float)var27;
            } else {
               double var50 = (var27 - var11) / var6 + 3.141592653589793;
               var29 = var2 + var6 + (float)Math.cos(var50) * var6;
               var30 = var3 + var6 + (float)Math.sin(var50) * var6;
            }

            double var33 = Math.abs((var25 - var18) * 2.0 - Math.rint((var25 - var18) * 2.0)) * 2.0;
            float var35 = (float)Math.exp(-var33 * var33 * 30.0);
            int var36 = c(
               d(com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.util.BadgeManager.a((float)var25), -1, 0.7F * var35), 0.72F + 0.28F * Math.max(var35, var7)), var8
            );
            float var37 = 1.1F + 0.9F * var35 + 0.3F * var7;
            if (var24 > 0) {
               this.a(var1, var20, var21, var29, var30, var23, var37, var22, var36);
            }

            var20 = var29;
            var21 = var30;
            var22 = var36;
            var23 = var37;
         }
      } finally {
         c(var1);
      }
   }

   private void x(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = Math.min(var4, var5);
      float var12 = q(var5);
      float var13 = this.a(0.1F, var4);
      float var14 = this.b(0.1F, var5);
      a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-14937019, 0.32F), var8), c(d(-16118496, 0.28F), var8));
      this.a(var1, var2, var3, var4, Math.max(4, Math.round(var5 * 0.6F)), var6, var8, 0.2F);

      for (int var15 = 0; var15 < 6; var15++) {
         boolean var16 = var15 < 4;
         float var17 = var4 * 1.5F;
         float var18 = var2 - var4 * 0.25F + (float)(((c(var15, 701) * var17 + var9 * ((2.0F + 1.5F * var15) * var12)) % var17 + var17) % var17);
         float var19 = var3 + var5 * (var16 ? 0.8F + 0.14F * (float)c(var15, 702) : 0.5F + 0.1F * (float)c(var15, 702)) + this.b(var16 ? 0.4F : 0.25F, var5);
         int var20 = f_fn[(var15 + 1) % f_fn.length];
         this.c(
            var1,
            var18 + this.a(var16 ? 0.4F : 0.25F, var4),
            var19,
            var11 * (var16 ? 0.55F : 0.42F),
            0.26F,
            0.0F,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var20, -1, 0.25F), var16 ? 0.085F : 0.05F), var8)
         );
      }

      int var36 = Math.max(40, Math.min(220, var4 / 4));

      for (int var37 = 0; var37 < 3; var37++) {
         float var38 = 0.0F;
         float var39 = 0.0F;
         float var40 = 0.0F;
         int var41 = 0;
         int var21 = 0;

         for (int var22 = 0; var22 <= var36; var22++) {
            double var23 = (double)var22 / var36;
            float var25 = var2 + var4 * (float)var23 + var13 * 1.2F;
            float var26 = var3
               + var5 * (0.24F + 0.08F * var37)
               + var5 * 0.08F * (float)Math.sin(var23 * 3.2 + var9 * 0.12 + var37 * 2.0)
               + var5 * 0.03F * (float)Math.sin(var23 * 9.0 - var9 * 0.25 + var37)
               + ((float)var23 - 0.5F) * var5 * 0.12F * (var37 == 1 ? -1.0F : 1.0F)
               + var14;
            float var27 = (float)(0.6 + 0.4 * Math.sin(var23 * 57.0 + var9 * 0.8 + var37 * 2.1) * Math.sin(var23 * 19.0 - var9 * 0.45));
            float var28 = (float)(0.5 + 0.5 * Math.sin(var23 * 2.7 + var9 * 0.15 + var37 * 2.4));
            float var29 = (float)Math.sin(3.141592653589793 * var23);
            float var30 = (0.05F + 0.08F * var28 * var28) * var27 * var29 * (var37 == 2 ? 0.85F : 1.0F);
            float var31 = var5 * (0.15F + 0.09F * var28);
            int var32 = com.duelsenjoyer.client.theme.ThemeManager.a(f_fl[var37], f_fm[var37], var28 * 0.5F);
            int var33 = c(d(var32, var30), var8);
            int var34 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var32, -1, 0.45F), var30 * 0.9F), var8);
            if (var22 > 0) {
               float var35 = var5 * 0.025F;
               a(var1, var38, var39 - var40, var38, var39, var25, var26, var25, var26 - var31, var41 & 16777215, var41, var33, var33 & 16777215);
               a(var1, var38, var39, var38, var39 + var35, var25, var26 + var35, var25, var26, var21, var21 & 16777215, var34 & 16777215, var34);
            }

            var38 = var25;
            var39 = var26;
            var40 = var31;
            var41 = var33;
            var21 = var34;
         }
      }
   }

   private void y(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = q(var5);
      int var12 = var5 < 160 ? 5 : 14;

      for (int var13 = 0; var13 < var12; var13++) {
         float var14 = (float)c(var13, 741);
         float var15 = (4.0F + 12.0F * var14) * var11 + 1.0F;
         float var16 = var5 + var15 * 4.0F;
         float var17 = (3.0F + 6.0F * var14) * var11;
         float var18 = var3 + var5 + var15 * 2.0F - (float)(((c(var13, 742) * var16 + var9 * var17) % var16 + var16) % var16);
         float var19 = var2
            + var4 * (float)c(var13, 743)
            + (float)Math.sin(var9 * (0.15 + 0.1 * c(var13, 744)) + var13) * 14.0F * var11
            + this.a(0.2F + 0.5F * var14, var4);
         this.a(var19, var18, 60.0F, 24.0F * (0.4F + var14));
         var19 += this.f_eK;
         var18 += this.f_eL;
         float var20 = c((var18 - var3) / (var5 * 0.25F)) * (0.6F + 0.4F * (float)Math.sin(var9 * 0.6 + var13 * 1.3));
         int var21 = f_fn[var13 % f_fn.length];
         this.a(var1, var19, var18, var15 * 2.4F, c(d(var21, 0.1F * var20), var8));
         this.b(var1, var19, var18, var15, c(d(var21, 0.045F * var20), var8));
         this.a(var1, var19, var18, var15, Math.max(0.5F, var15 * 0.06F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var21, -1, 0.5F), 0.16F * var20), var8));
         this.b(var1, var19 - var15 * 0.35F, var18 - var15 * 0.35F, var15 * 0.22F, c(d(-1, 0.1F * var20), var8));
      }

      int var24 = Math.max(3, Math.min(10, var4 * var5 / 20000));

      for (int var25 = 0; var25 < var24; var25++) {
         double var26 = 3.2 + 2.4 * c(var25, 731);
         double var27 = var9 + c(var25, 732) * var26;
         int var30 = (int)Math.floor(var27 / var26);
         float var31 = (float)(var27 % var26 / var26);
         float var32 = (float)Math.sin(3.141592653589793 * var31);
         var32 *= var32;
         float var22 = var2 + var4 * (float)c(var30, var25 + 733);
         float var23 = var3 + var5 * 0.6F * (float)c(var30, var25 + 734);
         this.a(
            var1,
            var22,
            var23,
            ((1.4F + 2.0F * (float)c(var30, var25 + 735)) * var11 + 0.4F) * (0.5F + 0.5F * var32),
            (float)(var9 * 0.4 + var25),
            f_fn[var25 % f_fn.length],
            var32 * 0.8F,
            var8
         );
      }

      this.a(var1, var2, var3, var4, var5, var9, var8, 53.0, 61, -1004548);
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, double var6, float var8, int var9, int var10) {
      float var11 = q(var5);

      for (int var12 = 0; var12 < var9; var12++) {
         float var13 = var2 + var4 * (float)(0.5 + 0.45 * Math.sin(var6 * (0.05 + 0.04 * c(var12, 801)) + c(var12, 802) * 6.28));
         float var14 = var3 + var5 * (float)(0.55 + 0.38 * Math.sin(var6 * (0.07 + 0.05 * c(var12, 803)) + c(var12, 804) * 6.28));
         var13 += (float)Math.sin(var6 * 1.3 + var12 * 2.1) * 6.0F * var11;
         var14 += (float)Math.cos(var6 * 1.1 + var12 * 1.3) * 4.0F * var11;
         this.a(var13, var14, 60.0F, 34.0F);
         var13 += this.f_eK;
         var14 += this.f_eL;
         float var15 = (float)Math.max(0.0, Math.sin(var6 * (1.2 + c(var12, 805)) + var12 * 2.7));
         var15 = 0.25F + 0.75F * var15 * var15;
         this.a(var1, var13, var14, (6.0F * var11 + 2.0F) * (0.6F + 0.4F * var15), c(d(var10, 0.35F * var15), var8));
         this.b(var1, var13, var14, 0.7F * var11 + 0.35F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var10, -1, 0.6F), 0.5F + 0.5F * var15), var8));
      }
   }

   private void z(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      this.a(var1, var2, var3, var4, var5, var6 / 1000.0, var8, 41.0, 43, -7934036);
   }

   private void A(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 45.0, 9.0, 47);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         float var13 = var3 + var5 * 0.6F;
         float var14 = 11.0F * var12 + 4.0F;
         float var15 = var2 - var14 * 3.0F + (var4 + var14 * 6.0F) * var11;
         float var16 = var13 - var14 * 0.5F + 0.5F;
         float var17 = (float)Math.sin(var9 * 18.0) * 0.15F * var12;
         int var18 = c(d(-137590, 0.3F), var8);
         a(
            var1,
            var15 + var14 * 1.4F,
            var16 + var14 * 0.05F,
            var15 + var14 * 1.4F,
            var16 + var14 * 0.25F,
            var15 + var14 * 4.5F,
            var16 + var14 * 0.55F,
            var15 + var14 * 4.5F,
            var16 - var14 * 0.35F,
            var18,
            var18,
            var18 & 16777215,
            var18 & 16777215
         );
         this.b(var1, var15 - var14 * 1.45F, var16 + var14 * 0.12F, var15 - var14 * 6.0F, var16 + var14 * 0.12F, 1.2F * var12 + 0.4F, c(d(-53624, 0.8F), var8));
         this.a(var1, var15 - var14 * 1.45F, var16 + var14 * 0.12F, 4.0F * var12 + 1.5F, c(d(-53624, 0.6F), var8));
         this.a(var1, f_fo, var15, var16 + var17, var14, 0.0F, 1.0F, c(-1, var8));
         this.a(var1, var15, var13, var14 * 3.5F, c(d(-757066, 0.12F), var8));
      }
   }

   private void B(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 27.0, 1.1, 53);
      if (!(var11 < 0.0F)) {
         int var12 = a(var9, 27.0, 53);
         float var13 = q(var5);
         float var14 = var11 < 0.08F
            ? var11 / 0.08F
            : (
               var11 < 0.25F
                  ? 1.0F - (var11 - 0.08F) / 0.17F * 0.7F
                  : (var11 < 0.35F ? 0.3F + (var11 - 0.25F) * 7.0F : Math.max(0.0F, 1.0F - (var11 - 0.35F) / 0.65F))
            );
         var14 = c(var14);
         a(var1, var2, var3, var2 + var4, var3 + var5, c(d(-2364674, 0.12F * var14), var8));
         float var15 = var2 + var4 * (0.15F + 0.7F * (float)c(var12, 54));
         float var16 = var3;
         float var17 = var3 + var5 * (0.55F + 0.2F * (float)c(var12, 55));
         byte var18 = 12;
         int var19 = c(d(-985345, 0.95F * var14), var8);
         int var20 = c(d(-7092739, 0.3F * var14), var8);
         float var21 = var15;
         float var22 = var16;

         for (int var23 = 1; var23 <= var18; var23++) {
            float var24 = var15 + ((float)c(var12 * 31 + var23, 56) - 0.5F) * var4 * 0.06F + (float)var23 * var4 * 0.004F;
            float var25 = var16 + (var17 - var16) * var23 / var18;
            this.a(var1, var21, var22, var24, var25, 5.0F * var13 + 1.5F, 5.0F * var13 + 1.5F, var20, var20);
            this.a(var1, var21, var22, var24, var25, 1.3F * var13 + 0.5F, 1.3F * var13 + 0.5F, var19, var19);
            if (var23 == var18 / 2) {
               float var26 = var24;
               float var27 = var25;

               for (int var28 = 1; var28 <= 4; var28++) {
                  float var29 = var26 + (float)var28 * var4 * 0.018F + ((float)c(var12 + var28, 57) - 0.5F) * var4 * 0.02F;
                  float var30 = var27 + var28 * (var17 - var16) * 0.06F;
                  this.a(var1, var26, var27, var29, var30, 0.8F * var13 + 0.3F, 0.5F * var13 + 0.2F, var19, var19);
                  var26 = var29;
                  var27 = var30;
               }
            }

            var21 = var24;
            var22 = var25;
         }

         this.a(var1, var15, var3 + var5 * 0.05F, Math.min(var4, var5) * 0.5F, c(d(-4203522, 0.25F * var14), var8));
         this.c(var1, var21, var3 + var5 - var5 * 0.04F, var4 * 0.25F, 0.12F, 0.0F, c(d(-2364674, 0.3F * var14), var8));
      }
   }

   private void C(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      this.a(var1, var2, var3, var4, var5, var9, var8, var5 < 160 ? 4 : 12, -208051);
      float var11 = a(var9, 38.0, 6.0, 59);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         int var13 = a(var9, 38.0, 59);

         for (int var14 = 0; var14 < 16; var14++) {
            float var15 = var11 * 1.4F - (float)c(var14, var13 + 60) * 0.4F;
            if (!(var15 < 0.0F) && !(var15 > 1.0F)) {
               float var16 = var2 - 20.0F + (var4 + 40.0F) * var15;
               float var17 = var3 + var5 * (0.25F + 0.5F * (float)c(var14, var13 + 61)) + (float)Math.sin(var15 * 9.0 + var14) * var5 * 0.08F;
               float var18 = (6.0F + 6.0F * (float)c(var14, 62)) * var12 + 2.0F;
               float var19 = (float)(var9 * 6.0 + var14);
               this.a(var1, f_ea, var16, var17, var18, var19, (float)Math.cos(var9 * 5.0 + var14), c(d(f_dZ[var14 % f_dZ.length], 0.9F), var8));
            }
         }
      }
   }

   private void D(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 60.0, 14.0, 61);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         int var13 = a(var9, 60.0, 61);
         float var14 = 16.0F * var12 + 5.0F;
         float var15 = var4 + var14 * 8.0F;
         float var16 = var2 - var14 * 4.0F + var15 * var11;
         float var17 = var3 + var5 * (0.1F + 0.12F * (float)c(var13, 62)) + (float)Math.sin(var11 * 3.141592653589793 * 2.0) * var5 * 0.03F;

         for (int var18 = 1; var18 <= 12; var18++) {
            float var19 = var11 - var18 * 0.006F;
            float var20 = var2 - var14 * 4.0F + var15 * var19 - var14 * 1.2F;
            float var21 = var3
               + var5 * (0.1F + 0.12F * (float)c(var13, 62))
               + (float)Math.sin(var19 * 3.141592653589793 * 2.0) * var5 * 0.03F
               + var14 * 0.3F
               + (float)Math.sin(var9 * 4.0 + var18) * var14 * 0.08F;
            float var22 = (float)(0.5 + 0.5 * Math.sin(var9 * 7.0 + var18 * 1.9));
            this.a(var1, var20, var21, (1.6F * var12 + 0.5F) * (1.0F - var18 / 14.0F), (float)(var9 + var18), -137590, var22 * (1.0F - var18 / 13.0F), var8);
         }

         this.a(var1, var16, var17, var14 * 1.8F, c(d(-137590, 0.1F), var8));
         this.a(var1, f_fp, var16, var17, var14, (float)Math.cos(var11 * 3.141592653589793 * 2.0) * -0.05F, 1.0F, c(-1, var8));
      }
   }

   private void E(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 50.0, 10.0, 67);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         float var13 = 18.0F * var12 + 6.0F;
         float var14 = var4 * 0.6F + var13 * 6.0F;
         float var15 = var2 + var4 * 0.45F - var13 * 3.0F + var14 * var11;
         float var16 = var3 + var5 * 0.23F + (float)Math.sin(var11 * 3.141592653589793 * 2.0 + 1.0) * var5 * 0.05F;
         this.a(var1, f_fq, var15, var16, var13, (float)Math.sin(var9 * 2.0) * 0.06F - 0.08F, 1.0F, c(d(-1, 0.95F), var8));

         for (int var17 = 1; var17 <= 6; var17++) {
            float var18 = (float)(0.5 + 0.5 * Math.sin(var9 * 8.0 + var17));
            this.b(
               var1,
               var15 - var13 * (0.9F + 0.25F * var17),
               var16 + var13 * 0.2F + (float)Math.sin(var9 * 5.0 + var17) * var13 * 0.1F,
               (0.6F * var12 + 0.3F) * (1.0F - var17 / 8.0F),
               c(d(var17 % 2 == 0 ? -7934036 : -3885571, 0.8F * var18), var8)
            );
         }
      }
   }

   private void F(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 34.0, 7.0, 71);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         int var13 = a(var9, 34.0, 71);
         float var14 = var3 + var5 * (0.35F + 0.3F * (float)c(var13, 72));

         for (int var15 = 0; var15 < 24; var15++) {
            float var16 = var11 * 1.5F - var15 / 24.0F * 0.5F;
            if (!(var16 < 0.0F) && !(var16 > 1.0F)) {
               double var17 = var16 * 9.0 + var15 * 0.7;
               float var19 = var5 * (0.06F + 0.08F * (float)c(var15, 73)) * (0.4F + var16);
               float var20 = var2 - 20.0F + (var4 + 40.0F) * var16 + (float)Math.cos(var17) * var19;
               float var21 = var14 + (float)Math.sin(var17) * var19 * 0.6F;
               float var22 = (4.0F + 4.0F * (float)c(var15, 74)) * var12 + 1.5F;
               this.a(
                  var1,
                  f_eg,
                  var20,
                  var21,
                  var22,
                  (float)(var17 * 1.3),
                  (float)Math.cos(var17 * 1.7),
                  c(d(-1, 0.85F * Math.min(1.0F, (1.0F - var16) * 4.0F)), var8)
               );
            }
         }
      }
   }

   private void G(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 40.0, 4.5, 79);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);

         for (int var13 = 0; var13 < 3; var13++) {
            float var14 = (var11 - var13 * 0.18F) / 0.6F;
            if (!(var14 < 0.0F) && !(var14 > 1.0F)) {
               float var15 = var2 + var4 * (0.25F + 0.25F * var13);
               float var16 = var3 + var5 * (0.22F + 0.08F * (var13 % 2));
               float var17 = e(Math.min(1.0F, var14 * 1.6F));
               float var18 = 1.0F - var14;
               this.a(var1, var15, var16, (30.0F + 40.0F * var17) * var12, c(d(-137590, 0.25F * var18), var8));

               for (int var19 = 0; var19 < 28; var19++) {
                  double var20 = var19 / 28.0 * 3.141592653589793 * 2.0;
                  float var22 = (55.0F * var12 + 12.0F) * var17;
                  float var23 = var15 + (float)Math.cos(var20) * var22;
                  float var24 = var16 + (float)Math.sin(var20) * var22 + var14 * var14 * 18.0F * var12;
                  float var25 = var15 + (float)Math.cos(var20) * var22 * 0.75F;
                  float var26 = var16 + (float)Math.sin(var20) * var22 * 0.75F + var14 * var14 * 12.0F * var12;
                  this.b(var1, var23, var24, var25, var26, 1.2F * var12 + 0.4F, c(d(var19 % 2 == 0 ? -137590 : -2090, var18), var8));
               }
            }
         }
      }
   }

   private void H(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, long var6, float var8) {
      double var9 = var6 / 1000.0;
      float var11 = a(var9, 70.0, 26.0, 83);
      if (!(var11 < 0.0F)) {
         float var12 = q(var5);
         float var13 = 70.0F * var12 + 14.0F;
         float var14 = var4 + var13 * 6.0F;
         float var15 = var2 + var4 + var13 * 3.0F - var14 * var11;
         float var16 = var3 + var5 * 0.62F + (float)Math.sin(var11 * 3.141592653589793 * 2.0) * var5 * 0.04F;
         float var17 = Math.min(1.0F, Math.min(var11, 1.0F - var11) * 6.0F);
         this.a(var1, f_eO, var15, var16, var13 * 0.38F, (float)Math.cos(var11 * 3.141592653589793 * 2.0) * 0.04F, -1.0F, c(d(-9728856, 0.35F * var17), var8));
      }
   }

   private void a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      int var9 = this.f_fN;
      this.f_fN = (var9 + 1) % 192;
      this.f_fM[var9] = var1;
      this.f_fD[var9] = var2;
      this.f_fE[var9] = var3;
      this.f_fF[var9] = var4;
      this.f_fG[var9] = var5;
      this.f_fH[var9] = 0.0F;
      this.f_fI[var9] = var6;
      this.f_fJ[var9] = var7;
      this.f_fK[var9] = (float)(ThreadLocalRandom.current().nextDouble() * 3.141592653589793 * 2.0);
      this.f_fL[var9] = var8;
   }

   private void i(float var1, float var2) {
      com.duelsenjoyer.client.theme.ThemeManager.I_e var3 = com.duelsenjoyer.client.theme.ThemeManager.h();
      if (var3 != com.duelsenjoyer.client.theme.ThemeManager.I_e.None) {
         ThreadLocalRandom var4 = ThreadLocalRandom.current();
         byte var7 = 16;
         float var8 = 70.0F;
         int var9 = f_b;
         int[] var5;
         byte var6;
         switch (var3) {
            case Aurora:
               var5 = new int[]{-13315175, -13773633, -5796870, -1};
               var6 = 0;
               break;
            case Synthwave:
               var5 = new int[]{-757066, -14494738, -137590};
               var6 = 6;
               var7 = 18;
               var9 = -757066;
               break;
            case Rain:
               var5 = new int[]{-4203522, -7092739};
               var6 = 9;
               var7 = 12;
               var9 = -4203522;
               break;
            case Autumn:
               var5 = f_dZ;
               var6 = 2;
               var7 = 10;
               var8 = 55.0F;
               var9 = -278748;
               break;
            case Snowfall:
               var5 = new int[]{-1, -2034946};
               var6 = 4;
               var7 = 14;
               var8 = 50.0F;
               var9 = -2034946;
               break;
            case Haunted:
               var5 = new int[]{-1};
               var6 = 8;
               var7 = 5;
               var8 = 60.0F;
               var9 = -4160260;
               break;
            case Sakura:
               var5 = new int[]{-1, -6932};
               var6 = 3;
               var7 = 14;
               var8 = 50.0F;
               var9 = -415532;
               break;
            case Fireworks:
               var5 = f_eD;
               var6 = 10;
               var7 = 34;
               var8 = 110.0F;
               var9 = -137590;
               break;
            case DeepSea:
               var5 = new int[]{-3147010};
               var6 = 5;
               var7 = 14;
               var8 = 40.0F;
               var9 = -9967367;
               break;
            case Summer:
               var5 = new int[]{-15253, -7496, -28821, -10556716};
               var6 = 1;
               var7 = 14;
               var8 = 45.0F;
               var9 = -28821;
               break;
            case Stardust:
               var5 = new int[]{-2037761, -3681538, -1, -415532};
               var6 = 0;
               var7 = 16;
               var9 = -5917444;
               break;
            case Media:
               var5 = new int[]{-16051, -5960, -5214977, -36952};
               var6 = 10;
               var7 = 30;
               var8 = 90.0F;
               var9 = -16051;
               break;
            case Dreamscape:
               var5 = new int[]{-10556716, -1004548, -1, -3885571};
               var6 = 0;
               var7 = 18;
               var9 = -1004548;
               break;
            default:
               var5 = new int[]{f_b, f_m};
               var6 = 1;
         }

         this.a(7, var1, var2, 0.0F, 0.0F, 0.6F, 3.0F, var9);

         for (int var10 = 0; var10 < var7; var10++) {
            double var11 = (double)var10 / var7 * 3.141592653589793 * 2.0 + var4.nextDouble() * 0.5;
            float var13 = var8 * (0.45F + 0.75F * var4.nextFloat());
            float var14 = (float)Math.cos(var11) * var13;
            float var15 = (float)Math.sin(var11) * var13 - (var6 == 9 ? var8 * 0.6F : 0.0F);
            float var16 = var6 != 2 && var6 != 3 && var6 != 4
               ? (var6 == 8 ? 7.0F + 3.0F * var4.nextFloat() : 1.0F + 1.6F * var4.nextFloat())
               : 4.0F + 4.0F * var4.nextFloat();
            float var17 = var6 == 10 ? 1.1F + 0.5F * var4.nextFloat() : 0.9F + 0.8F * var4.nextFloat();
            this.a(var6, var1, var2, var14, var15, var17, var16, var5[var10 % var5.length]);
         }
      }
   }

   private void c(GuiGraphicsExtractor var1, float var2) {
      long var3 = Util.getMillis();
      float var5 = this.f_fO == 0L ? 0.0F : Math.max(0.0F, Math.min(0.05F, (float)(var3 - this.f_fO) / 1000.0F));
      this.f_fO = var3;
      double var6 = var3 / 1000.0;

      for (int var8 = 0; var8 < 192; var8++) {
         if (!(this.f_fI[var8] <= 0.0F)) {
            float var9 = this.f_fH[var8] = this.f_fH[var8] + var5;
            float var10 = this.f_fI[var8];
            if (var9 >= var10) {
               this.f_fI[var8] = 0.0F;
            } else {
               int var11 = this.f_fM[var8];
               float var12;
               float var13;
               switch (var11) {
                  case 1:
                     var12 = -18.0F;
                     var13 = 1.5F;
                     break;
                  case 2:
                  case 3:
                     var12 = 30.0F;
                     var13 = 2.4F;
                     break;
                  case 4:
                     var12 = 14.0F;
                     var13 = 2.6F;
                     break;
                  case 5:
                     var12 = -55.0F;
                     var13 = 1.8F;
                     break;
                  case 6:
                     var12 = 70.0F;
                     var13 = 1.8F;
                     break;
                  case 7:
                  default:
                     var12 = 8.0F;
                     var13 = 2.8F;
                     break;
                  case 8:
                     var12 = -25.0F;
                     var13 = 0.6F;
                     break;
                  case 9:
                     var12 = 190.0F;
                     var13 = 0.6F;
                     break;
                  case 10:
                     var12 = 35.0F;
                     var13 = 1.3F;
               }

               float var14 = (float)Math.exp(-var13 * var5);
               this.f_fF[var8] = this.f_fF[var8] * var14;
               this.f_fG[var8] = this.f_fG[var8] * var14 + var12 * var5;
               if (var11 == 2 || var11 == 3 || var11 == 4 || var11 == 5) {
                  this.f_fF[var8] = this.f_fF[var8] + (float)Math.sin(var6 * 3.0 + var8) * 30.0F * var5;
               }

               this.f_fD[var8] = this.f_fD[var8] + this.f_fF[var8] * var5;
               this.f_fE[var8] = this.f_fE[var8] + this.f_fG[var8] * var5;
               float var15 = var9 / var10;
               float var16 = Math.min(1.0F, (1.0F - var15) * 2.5F);
               float var17 = this.f_fD[var8];
               float var18 = this.f_fE[var8];
               float var19 = this.f_fJ[var8];
               int var20 = this.f_fL[var8];
               float var21 = this.f_fK[var8] + var9 * (2.0F + var8 % 5);
               switch (var11) {
                  case 1:
                     this.a(var1, var17, var18, 4.0F + var19 * 2.0F, c(d(var20, 0.4F * var16), var2));
                     this.b(var1, var17, var18, var19 * 0.6F, c(d(var20, var16), var2));
                     break;
                  case 2:
                     this.a(var1, f_ea, var17, var18, var19 * 1.5F, var21, (float)Math.cos(var21 * 1.3), c(d(var20, var16), var2));
                     break;
                  case 3:
                     this.a(var1, f_eg, var17, var18, var19 * 1.3F, var21, (float)Math.cos(var21 * 1.3), c(d(var20, var16), var2));
                     break;
                  case 4:
                     this.a(var1, f_ef[var8 % 3], var17, var18, var19 * 1.2F, var21 * 0.4F, 1.0F, c(d(var20, var16), var2));
                     break;
                  case 5:
                     float var31 = var19 * 1.6F + 0.6F;
                     this.a(var1, var17, var18, var31, Math.max(0.5F, var31 * 0.18F), c(d(var20, 0.7F * var16), var2));
                     this.b(var1, var17 - var31 * 0.35F, var18 - var31 * 0.38F, Math.max(0.35F, var31 * 0.26F), c(d(-1, var16), var2));
                     break;
                  case 6:
                     float var30 = var19 * 1.6F;
                     float var33 = (float)Math.cos(var21 * 2.0);
                     float var34 = (float)Math.cos(var21);
                     float var25 = (float)Math.sin(var21);
                     int var26 = c(d(var20, var16), var2);
                     this.a(
                        var1,
                        var17 - var34 * var30,
                        var18 - var25 * var30 * var33,
                        var17 + var34 * var30,
                        var18 + var25 * var30 * var33,
                        var19 * 1.2F,
                        var19 * 1.2F,
                        var26,
                        var26
                     );
                     break;
                  case 7:
                     float var29 = var19 + e(var15) * 26.0F;
                     this.a(var1, var17, var18, var29, Math.max(0.5F, 1.6F * (1.0F - var15)), c(d(var20, 0.7F * (1.0F - var15)), var2));
                     this.a(var1, var17, var18, var29 * 0.9F, c(d(var20, 0.18F * (1.0F - var15)), var2));
                     break;
                  case 8:
                     int var28 = Math.max(0, Math.min(3, Math.round(((float)Math.sin(var6 * 14.0 + var8) + 1.0F) * 1.5F)));
                     this.a(var1, f_eh[var28], var17, var18, var19, this.f_fF[var8] * 0.002F, this.f_fF[var8] >= 0.0F ? 1.0F : -1.0F, c(d(-1, var16), var2));
                     break;
                  case 9:
                     float var27 = (float)Math.sqrt(this.f_fF[var8] * this.f_fF[var8] + this.f_fG[var8] * this.f_fG[var8]) + 0.001F;
                     float var32 = Math.min(6.0F, var27 * 0.03F) + var19;
                     this.b(
                        var1,
                        var17,
                        var18,
                        var17 - this.f_fF[var8] / var27 * var32,
                        var18 - this.f_fG[var8] / var27 * var32,
                        var19 * 1.1F,
                        c(d(var20, 0.9F * var16), var2)
                     );
                     break;
                  case 10:
                     float var22 = (float)Math.sqrt(this.f_fF[var8] * this.f_fF[var8] + this.f_fG[var8] * this.f_fG[var8]) + 0.001F;
                     float var23 = Math.min(14.0F, var22 * 0.08F) + 1.0F;
                     float var24 = (float)(0.6 + 0.4 * Math.sin(var6 * 30.0 + var8));
                     this.b(
                        var1,
                        var17,
                        var18,
                        var17 - this.f_fF[var8] / var22 * var23,
                        var18 - this.f_fG[var8] / var22 * var23,
                        var19,
                        c(d(var20, var16 * var24), var2)
                     );
                     this.a(var1, var17, var18, 3.0F + var19, c(d(var20, 0.35F * var16 * var24), var2));
                     break;
                  default:
                     this.a(var1, var17, var18, (2.0F + var19 * 1.4F) * (1.0F - var15 * 0.5F), var21 * 0.3F, var20, var16, var2);
               }
            }
         }
      }
   }

   private void c(com.duelsenjoyer.client.module.Category var1) {
      boolean var2 = this.f_bk == ClickGuiScreen.I_r.Modules && this.f_t == var1 && this.f_A == null && this.f_y == null && this.f_u.isEmpty();
      if (!var2) {
         a("tab");
         this.f_aU.put(var1, Util.getMillis());
         ClickGuiThemeHelper.b();
      }

      this.ac();
      this.f_bk = ClickGuiScreen.I_r.Modules;
      this.f_t = var1;
      f_q = var1;
      this.f_u = "";
      this.f_aq = -1;
      this.f_A = null;
      this.f_y = null;
      this.f_F = null;
      this.f_B = null;
      this.Z();
   }

   private void a(ClickGuiScreen.I_r var1) {
      if (this.f_bk != var1 || this.f_A != null || this.f_y != null) {
         a("tab");
         this.f_aU.put(var1, Util.getMillis());
         ClickGuiThemeHelper.b();
      }

      this.ac();
      this.f_dt = false;
      if (this.f_do == ClickGuiScreen.I_e.DETAIL || this.f_do == ClickGuiScreen.I_e.PUBLISH) {
         this.f_do = this.f_dp;
      }

      if (this.f_dr == ClickGuiScreen.I_b.DETAIL || this.f_dr == ClickGuiScreen.I_b.PUBLISH) {
         this.f_dr = this.f_ds;
      }

      this.f_bk = var1;
      this.f_aq = -1;
      this.f_A = null;
      this.f_y = null;
      this.f_F = null;
      this.f_B = null;
      this.Z();
   }

   private void b(com.duelsenjoyer.client.module.Module var1) {
      this.f_bk = ClickGuiScreen.I_r.Modules;
      this.f_t = var1.category;
      f_q = var1.category;
      this.f_u = "";
      this.f_y = null;
      this.f_A = null;
      this.f_w = 0.0F;
      this.c(var1);
   }

   private static String d(com.duelsenjoyer.client.module.Category var0) {
      if (var0 == com.duelsenjoyer.client.module.Category.COMBAT) {
         return "swords";
      } else if (var0 == com.duelsenjoyer.client.module.Category.PLAYER) {
         return "user";
      } else if (var0 == com.duelsenjoyer.client.module.Category.MOVEMENT) {
         return "speed";
      } else if (var0 == com.duelsenjoyer.client.module.Category.VISUALS) {
         return "monitor";
      } else if (var0 == com.duelsenjoyer.client.module.Category.GUI_AND_THEME) {
         return "palette";
      } else {
         return var0 == com.duelsenjoyer.client.module.Category.MISC ? "gear" : "home";
      }
   }

   private static String e(com.duelsenjoyer.client.module.Category var0) {
      if (var0 == com.duelsenjoyer.client.module.Category.COMBAT) {
         return "Enhance your fighting experience.";
      } else if (var0 == com.duelsenjoyer.client.module.Category.PLAYER) {
         return "Automate and improve your player.";
      } else if (var0 == com.duelsenjoyer.client.module.Category.MOVEMENT) {
         return "Move faster and smarter.";
      } else if (var0 == com.duelsenjoyer.client.module.Category.VISUALS) {
         return "See more than everyone else.";
      } else if (var0 == com.duelsenjoyer.client.module.Category.GUI_AND_THEME) {
         return "Themes, animations and sounds of your client.";
      } else {
         return var0 == com.duelsenjoyer.client.module.Category.MISC ? "Everything else." : "Client tools and utilities.";
      }
   }

   private float a(String var1, boolean var2) {
      return this.font.getSplitter().stringWidth(a(var2 ? this.f_ax : this.f_aw, var1, var2 ? this.f_S : this.f_R));
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5, boolean var6) {
      if (var5 >>> 24 != 0) {
         this.a(var1, a(var6 ? this.f_ax : this.f_aw, var2, var6 ? this.f_S : this.f_R), var3 - this.a(var2, var6) / 2.0F, var4 - 4.408125F, var5);
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         this.a(var1, a(this.f_aw, var2, this.f_R), var3, var4, var5);
      }
   }

   private void b(GuiGraphicsExtractor var1, String var2, float var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         this.a(var1, a(this.f_ax, var2, this.f_S), var3, var4, var5);
      }
   }

   private float r(int var1) {
      float var2 = this.f_J;
      int var3 = 2 * Math.max(1, Math.round(5.5F * var2));
      int var4 = Math.max(var3, Math.round((this.a(i(var1), false) + 6.0F) * var2));
      var4 += var4 - var3 & 1;
      return var4 / var2;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      float var8 = this.f_J;
      int var9 = Math.round(var2 * var8);
      int var10 = Math.round(var3 * var8);
      float var11 = var9 / var8;
      float var12 = var10 / var8;
      int var13 = Math.max(1, Math.round(5.5F * var8));
      int var14 = Math.round(this.r(var4) * var8);
      if (var5 > 1.01F) {
         this.a(var1, var11, var12, 12.0F, c(d(f_b, Math.min(1.0F, 1.5F * (var5 - 1.0F))), var7));
      }

      Matrix3x2fStack var15 = var1.pose();
      boolean var16 = Math.abs(var5 - 1.0F) > 0.002F;
      if (var16) {
         var15.pushMatrix();
         var15.translate(var11, var12);
         var15.scale(var5, var5);
         var15.translate(-var11, -var12);
      }

      float var17 = (var9 - var14 / 2) / var8;
      float var18 = (var10 - var13) / var8;
      float var19 = (var9 - var14 / 2 + var14) / var8;
      float var20 = (var10 + var13) / var8;
      this.g(var1, var17, var18, var19, var20, var13 / var8, c(d(f_b, var6), var7));
      this.a(var1, i(var4), var11, var12, c(j(f_b), var7), false);
      if (var16) {
         var15.popMatrix();
      }
   }

   private void d(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
      this.a(var1, var2, var3 - this.b(var2) / 2, var4, var5);
   }

   private int j(String var1) {
      Integer var2 = this.f_az.get(var1);
      if (var2 == null) {
         var2 = this.font.width(Component.literal(var1).setStyle(this.f_S));
         if (this.f_az.size() > 2048) {
            this.f_az.clear();
         }

         this.f_az.put(var1, var2);
      }

      return var2;
   }

   private int k(String var1) {
      return this.font.width(a(this.f_ay, var1, this.f_U));
   }

   private void e(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         this.a(var1, a(this.f_ay, var2, this.f_U), var3, var4, var5);
      }
   }

   private void a(
      GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8, boolean var9, boolean var10, int var11
   ) {
      if (var11 >>> 24 != 0 && !(var4 <= var2) && !(var5 <= var3)) {
         d();

         try {
            this.b(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         } finally {
            c(var1);
         }
      }
   }

   private void b(
      GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8, boolean var9, boolean var10, int var11
   ) {
      float var12 = this.f_J;
      int var13 = Math.round(var2 * var12);
      int var14 = Math.round(var3 * var12);
      int var15 = Math.round(var4 * var12);
      int var16 = Math.round(var5 * var12);
      if (var15 > var13 && var16 > var14) {
         int var17 = Math.min(Math.round(var6 * var12), Math.min(var15 - var13, var16 - var14) / 2);
         Matrix3x2fStack var18 = var1.pose();
         var18.pushMatrix();
         var18.scale(1.0F / var12, 1.0F / var12);
         if (var17 < 1) {
            a(var1, var13, var14, var15, var16, var11);
         } else {
            Identifier var19 = f(var17);
            int var20 = var17 * 2;
            if (var15 - var17 > var13 + var17) {
               a(var1, var13 + var17, var14, var15 - var17, var16, var11);
            }

            if (var16 - var17 > var14 + var17) {
               a(var1, var13, var14 + var17, var13 + var17, var16 - var17, var11);
               a(var1, var15 - var17, var14 + var17, var15, var16 - var17, var11);
            }

            this.a(var1, var7, var19, var13, var14, 0, 0, var17, var20, var11);
            this.a(var1, var8, var19, var15 - var17, var14, var17, 0, var17, var20, var11);
            this.a(var1, var9, var19, var13, var16 - var17, 0, var17, var17, var20, var11);
            this.a(var1, var10, var19, var15 - var17, var16 - var17, var17, var17, var17, var20, var11);
         }

         var18.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      d();

      try {
         this.b(var1, var2, var3, var4, var5, var6, var7, var8);
      } finally {
         c(var1);
      }
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      if ((var7 >>> 24 != 0 || var8 >>> 24 != 0) && !(var4 <= var2) && !(var5 <= var3)) {
         float var9 = this.f_J;
         int var10 = Math.round(var2 * var9);
         int var11 = Math.round(var3 * var9);
         int var12 = Math.round(var4 * var9);
         int var13 = Math.round(var5 * var9);
         if (var12 > var10 && var13 > var11) {
            int var14 = Math.min(Math.round(var6 * var9), Math.min(var12 - var10, var13 - var11) / 2);
            Matrix3x2fStack var15 = var1.pose();
            var15.pushMatrix();
            var15.scale(1.0F / var9, 1.0F / var9);
            if (var14 < 1) {
               a(var1, var10, var11, var12, var13, var7, var8);
            } else {
               float var16 = var13 - var11;
               int var17 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var8, var14 / var16);
               int var18 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var8, 1.0F - var14 / var16);
               Identifier var19 = f(var14);
               int var20 = var14 * 2;
               if (var12 - var14 > var10 + var14) {
                  a(var1, var10 + var14, var11, var12 - var14, var11 + var14, var7, var17);
                  a(var1, var10 + var14, var13 - var14, var12 - var14, var13, var18, var8);
               }

               if (var13 - var14 > var11 + var14) {
                  a(var1, var10, var11 + var14, var12, var13 - var14, var17, var18);
               }

               int var21 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var17, 0.5F);
               int var22 = com.duelsenjoyer.client.theme.ThemeManager.a(var18, var8, 0.5F);
               this.a(var1, true, var19, var10, var11, 0, 0, var14, var20, var21);
               this.a(var1, true, var19, var12 - var14, var11, var14, 0, var14, var20, var21);
               this.a(var1, true, var19, var10, var13 - var14, 0, var14, var14, var20, var22);
               this.a(var1, true, var19, var12 - var14, var13 - var14, var14, var14, var14, var20, var22);
            }

            var15.popMatrix();
         }
      }
   }

   private void c(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      d();

      try {
         this.d(var1, var2, var3, var4, var5, var6, var7, var8);
      } finally {
         c(var1);
      }
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      if ((var7 >>> 24 != 0 || var8 >>> 24 != 0) && !(var4 <= var2) && !(var5 <= var3)) {
         float var9 = this.f_J;
         int var10 = Math.round(var2 * var9);
         int var11 = Math.round(var3 * var9);
         int var12 = Math.round(var4 * var9);
         int var13 = Math.round(var5 * var9);
         if (var12 > var10 && var13 > var11) {
            int var14 = Math.min(Math.round(var6 * var9), Math.min(var12 - var10, var13 - var11) / 2);
            Matrix3x2fStack var15 = var1.pose();
            var15.pushMatrix();
            var15.scale(1.0F / var9, 1.0F / var9);
            if (var14 < 1) {
               this.b(var1, var10, var11, var12, var13, var7, var8);
            } else {
               float var16 = var12 - var10;
               int var17 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var8, var14 / var16);
               int var18 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var8, 1.0F - var14 / var16);
               Identifier var19 = f(var14);
               int var20 = var14 * 2;
               if (var12 - var14 > var10 + var14) {
                  this.b(var1, var10 + var14, var11, var12 - var14, var13, var17, var18);
               }

               int var21 = com.duelsenjoyer.client.theme.ThemeManager.a(var7, var17, 0.5F);
               int var22 = com.duelsenjoyer.client.theme.ThemeManager.a(var18, var8, 0.5F);
               if (var13 - var14 > var11 + var14) {
                  a(var1, var10, var11 + var14, var10 + var14, var13 - var14, var21);
                  a(var1, var12 - var14, var11 + var14, var12, var13 - var14, var22);
               }

               this.a(var1, true, var19, var10, var11, 0, 0, var14, var20, var21);
               this.a(var1, true, var19, var10, var13 - var14, 0, var14, var14, var20, var21);
               this.a(var1, true, var19, var12 - var14, var11, var14, 0, var14, var20, var22);
               this.a(var1, true, var19, var12 - var14, var13 - var14, var14, var14, var14, var20, var22);
            }

            var15.popMatrix();
         }
      }
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var4 > var2 && var5 > var3) {
         Matrix3x2fStack var8 = var1.pose();
         var8.pushMatrix();
         var8.translate(var2, var5);
         var8.rotate(-1.5707964F);
         a(var1, 0, 0, var5 - var3, var4 - var2, var6, var7);
         var8.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, boolean var2, Identifier var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (var2) {
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var3, var4, var5, var6, var7, var8, var8, var8, var8, var9, var9, var10);
      } else {
         a(var1, var4, var5, var4 + var8, var5 + var8, var10);
      }
   }

   private void d(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      d();

      try {
         this.e(var1, var2, var3, var4, var5, var6, var7);
      } finally {
         c(var1);
      }
   }

   private void e(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (var7 >>> 24 != 0) {
         float var8 = this.f_J;
         int var9 = Math.round(var2 * var8);
         int var10 = Math.round(var3 * var8);
         int var11 = Math.round(var4 * var8);
         int var12 = Math.round(var5 * var8);
         if (var11 - var9 >= 2 && var12 - var10 >= 2) {
            int var13 = Math.min(Math.round(var6 * var8), Math.min(var11 - var9, var12 - var10) / 2);
            Matrix3x2fStack var14 = var1.pose();
            var14.pushMatrix();
            var14.scale(1.0F / var8, 1.0F / var8);
            if (var13 < 2) {
               a(var1, var9, var10, var11, var10 + 1, var7);
               a(var1, var9, var12 - 1, var11, var12, var7);
               a(var1, var9, var10 + 1, var9 + 1, var12 - 1, var7);
               a(var1, var11 - 1, var10 + 1, var11, var12 - 1, var7);
            } else {
               Identifier var15 = b(var13);
               int var16 = var13 * 2;
               if (var11 - var13 > var9 + var13) {
                  a(var1, var9 + var13, var10, var11 - var13, var10 + 1, var7);
                  a(var1, var9 + var13, var12 - 1, var11 - var13, var12, var7);
               }

               if (var12 - var13 > var10 + var13) {
                  a(var1, var9, var10 + var13, var9 + 1, var12 - var13, var7);
                  a(var1, var11 - 1, var10 + var13, var11, var12 - var13, var7);
               }

               this.a(var1, true, var15, var9, var10, 0, 0, var13, var16, var7);
               this.a(var1, true, var15, var11 - var13, var10, var13, 0, var13, var16, var7);
               this.a(var1, true, var15, var9, var12 - var13, 0, var13, var13, var16, var7);
               this.a(var1, true, var15, var11 - var13, var12 - var13, var13, var13, var13, var16, var7);
            }

            var14.popMatrix();
         }
      }
   }

   private static float j(float var0, float var1) {
      return Math.max(0.0F, Math.min(1.0F, var0 - var1 + 0.5F));
   }

   static Identifier b(int var0) {
      return f_bL.computeIfAbsent(var0, var0x -> a("ring_" + var0x, d(var0x, 1)));
   }

   private static NativeImage d(int var0, int var1) {
      int var2 = var0 * 2;
      NativeImage var3 = new NativeImage(var2, var2, false);

      for (int var4 = 0; var4 < var2; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            float var6 = var5 + 0.5F - var0;
            float var7 = var4 + 0.5F - var0;
            float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
            float var9 = j(var0, var8) - j(var0 - var1, var8);
            var3.setPixel(var5, var4, Math.round(Math.max(0.0F, var9) * 255.0F) << 24 | 16777215);
         }
      }

      return var3;
   }

   private void f(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (var7 >>> 24 != 0 && !(var4 <= var2) && !(var5 <= var3)) {
         float var8 = this.f_J;
         int var9 = Math.round(var2 * var8);
         int var10 = Math.round(var3 * var8);
         int var11 = Math.round(var4 * var8);
         int var12 = Math.round(var5 * var8);
         int var13 = Math.max(2, Math.round(var6 * var8));
         short var14 = 128;
         Identifier var15 = b();
         Matrix3x2fStack var16 = var1.pose();
         var16.pushMatrix();
         var16.scale(1.0F / var8, 1.0F / var8);
         a(var1, var9, var10, var11, var12, var7);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var9 - var13, var10 - var13, 0.0F, 0.0F, var13, var13, var14, var14, 256, 256, var7);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var11, var10 - var13, var14, 0.0F, var13, var13, var14, var14, 256, 256, var7);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var9 - var13, var12, 0.0F, var14, var13, var13, var14, var14, 256, 256, var7);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var11, var12, var14, var14, var13, var13, var14, var14, 256, 256, var7);
         if (var11 > var9) {
            e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var9, var10 - var13, var14 - 1, 0.0F, var11 - var9, var13, 2, var14, 256, 256, var7);
            e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var9, var12, var14 - 1, var14, var11 - var9, var13, 2, var14, 256, 256, var7);
         }

         if (var12 > var10) {
            e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var9 - var13, var10, 0.0F, var14 - 1, var13, var12 - var10, var14, 2, 256, 256, var7);
            e(var1).blit(RenderPipelines.GUI_TEXTURED, var15, var11, var10, var14, var14 - 1, var13, var12 - var10, var14, 2, 256, 256, var7);
         }

         var16.popMatrix();
      }
   }

   static Identifier b() {
      if (f_bh == null) {
         short var0 = 256;
         NativeImage var1 = new NativeImage(var0, var0, false);

         for (int var2 = 0; var2 < var0; var2++) {
            for (int var3 = 0; var3 < var0; var3++) {
               double var4 = (var3 + 0.5) / var0 * 2.0 - 1.0;
               double var6 = (var2 + 0.5) / var0 * 2.0 - 1.0;
               double var8 = Math.max(0.0, 1.0 - Math.sqrt(var4 * var4 + var6 * var6));
               double var10 = var8 * var8 * (3.0 - 2.0 * var8);
               var1.setPixel(var3, var2, (int)Math.round(var10 * var10 * 255.0) << 24 | 16777215);
            }
         }

         f_bh = a("glow", var1);
      }

      return f_bh;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5) {
      if (var5 >>> 24 != 0 && !(var4 <= 0.0F)) {
         int var6 = Math.min(255, Math.round((var5 >>> 24) * com.duelsenjoyer.client.theme.ThemeManager.e()));
         if (var6 <= 0) {
            return;
         }

         var5 = var6 << 24 | var5 & 16777215;
         float var7 = this.f_J;
         int var8 = Math.max(2, Math.round(var4 * 2.0F * var7));
         Matrix3x2fStack var9 = var1.pose();
         var9.pushMatrix();
         var9.scale(1.0F / var7, 1.0F / var7);
         e(var1)
            .blit(
               RenderPipelines.GUI_TEXTURED,
               b(),
               Math.round(var2 * var7 - var8 / 2.0F),
               Math.round(var3 * var7 - var8 / 2.0F),
               0.0F,
               0.0F,
               var8,
               var8,
               256,
               256,
               256,
               256,
               var5
            );
         var9.popMatrix();
      }
   }

   public static void a(boolean var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (com.duelsenjoyer.client.license.LicenseManager.a()) {
         ClickGuiScreen var2 = new ClickGuiScreen();
         var2.f_bk = ClickGuiScreen.I_r.Games;
         var2.f_dr = var0 ? ClickGuiScreen.I_b.MINE : ClickGuiScreen.I_b.BROWSE;
         if (var0) {
            com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f();
         }

         var1.gui.setScreen(var2);
      }
   }

   static void a(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> 24 != 0 && !(var5 <= 0.0F)) {
         int var7 = Math.max(4, 2 * Math.round(var4 * var5 / 2.0F));
         Identifier var8 = e(var1, var7);
         if (var8 != null) {
            Matrix3x2fStack var9 = var0.pose();
            var9.pushMatrix();
            var9.scale(1.0F / var5, 1.0F / var5);
            int var10 = Math.round((var2 + var4 / 2.0F) * var5) - var7 / 2;
            int var11 = Math.round((var3 + var4 / 2.0F) * var5) - var7 / 2;
            e(var0).blit(RenderPipelines.GUI_TEXTURED, var8, var10, var11, 0.0F, 0.0F, var7, var7, var7, var7, var7, var7, var6);
            var9.popMatrix();
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> 24 != 0) {
         float var7 = this.f_J;
         int var8 = Math.max(4, 2 * Math.round(var5 * var7 / 2.0F));
         Identifier var9 = e(var2, var8);
         if (var9 != null) {
            Matrix3x2fStack var10 = var1.pose();
            var10.pushMatrix();
            var10.scale(1.0F / var7, 1.0F / var7);
            int var11 = Math.round((var3 + var5 / 2.0F) * var7) - var8 / 2;
            int var12 = Math.round((var4 + var5 / 2.0F) * var7) - var8 / 2;
            e(var1).blit(RenderPipelines.GUI_TEXTURED, var9, var11, var12, 0.0F, 0.0F, var8, var8, var8, var8, var8, var8, var6);
            var10.popMatrix();
         }
      }
   }

   private void b(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, int var7) {
      if (Math.abs(var6 - 1.0F) < 0.004F) {
         this.a(var1, var2, var3 - var5 / 2.0F, var4 - var5 / 2.0F, var5, var7);
      } else if (var6 > 0.01F) {
         Matrix3x2fStack var8 = var1.pose();
         var8.pushMatrix();
         var8.translate(var3, var4);
         var8.scale(var6, var6);
         var8.translate(-var3, -var4);
         this.a(var1, var2, var3 - var5 / 2.0F, var4 - var5 / 2.0F, var5, var7);
         var8.popMatrix();
      }
   }

   private static Identifier e(String var0, int var1) {
      Identifier[] var2 = f_fR.get(var0);
      if (var2 == null) {
         if (O().get(var0) == null) {
            return null;
         }

         var2 = new Identifier[257];
         f_fR.put(var0, var2);
      }

      int var3 = Math.min(256, var1);
      Identifier var4 = var2[var3];
      if (var4 == null) {
         float[][] var5 = O().get(var0);
         var4 = a("icon_" + var0.replace('-', '_') + "_" + var3, () -> a(var5, var3));
         var2[var3] = var4;
      }

      return var4;
   }

   private static NativeImage a(float[][] var0, int var1) {
      NativeImage var2 = new NativeImage(var1, var1, false);
      float var3 = 24.0F / var1;
      float var4 = 0.15F + Math.max(0.0F, 1.2F * var3 - 2.3F) * 0.5F;

      for (int var5 = 0; var5 < var1; var5++) {
         for (int var6 = 0; var6 < var1; var6++) {
            float var7 = (var6 + 0.5F) * var3;
            float var8 = (var5 + 0.5F) * var3;
            float var9 = 3.4028235E38F;

            for (float[] var13 : var0) {
               var9 = Math.min(var9, a(var13, var7, var8, var4));
            }

            float var14 = c(0.5F - var9 / var3);
            if (var14 > 0.0F && var14 < 1.0F) {
               var14 = (float)Math.pow(var14, 0.8);
            }

            var2.setPixel(var6, var5, Math.round(var14 * 255.0F) << 24 | 16777215);
         }
      }

      return var2;
   }

   private static float a(float[] var0, float var1, float var2, float var3) {
      switch ((int)var0[0]) {
         case 0:
            return m_a_6f(var1, var2, var0[1], var0[2], var0[3], var0[4]) - var0[5] * 0.5F - var3;
         case 1:
            return (float)a((double)(var1 - var0[1]), (double)(var2 - var0[2])) - var0[3];
         case 2:
            return Math.abs((float)a((double)(var1 - var0[1]), (double)(var2 - var0[2])) - var0[3]) - var0[4] * 0.5F - var3;
         case 3:
            float var15 = var1 - var0[1];
            float var17 = var2 - var0[2];
            float var18 = (float)Math.toDegrees(Math.atan2(var17, var15));
            if (var18 < 0.0F) {
               var18 += 360.0F;
            }

            boolean var19 = var18 >= var0[5] && var18 <= var0[6] || var18 + 360.0F >= var0[5] && var18 + 360.0F <= var0[6];
            if (var19) {
               return Math.abs((float)a((double)var15, (double)var17) - var0[3]) - var0[4] * 0.5F - var3;
            }

            float var20 = 3.4028235E38F;

            for (int var21 = 5; var21 <= 6; var21++) {
               double var22 = Math.toRadians(var0[var21]);
               float var23 = var0[1] + (float)Math.cos(var22) * var0[3];
               float var13 = var0[2] + (float)Math.sin(var22) * var0[3];
               var20 = Math.min(var20, (float)a((double)(var1 - var23), (double)(var2 - var13)));
            }

            return var20 - var0[4] * 0.5F - var3;
         case 4:
            return b(var1, var2, var0[1], var0[2], var0[3], var0[4], var0[5]);
         case 5:
         default:
            return Math.abs(b(var1, var2, var0[1], var0[2], var0[3], var0[4], var0[5])) - var0[6] * 0.5F - var3;
         case 6:
            boolean var14 = a(var1, var2, var0[1], var0[2], var0[3], var0[4], var0[5], var0[6]);
            float var16 = Math.min(
               m_a_6f(var1, var2, var0[1], var0[2], var0[3], var0[4]),
               Math.min(m_a_6f(var1, var2, var0[3], var0[4], var0[5], var0[6]), m_a_6f(var1, var2, var0[5], var0[6], var0[1], var0[2]))
            );
            return var14 ? -var16 : var16;
         case 7:
            int var4 = (int)var0[1];
            boolean var5 = false;
            float var6 = 3.4028235E38F;
            int var7 = 0;

            for (int var8 = var4 - 1; var7 < var4; var8 = var7++) {
               float var9 = var0[2 + 2 * var7];
               float var10 = var0[3 + 2 * var7];
               float var11 = var0[2 + 2 * var8];
               float var12 = var0[3 + 2 * var8];
               if (var10 > var2 != var12 > var2 && var1 < (var11 - var9) * (var2 - var10) / (var12 - var10) + var9) {
                  var5 = !var5;
               }

               var6 = Math.min(var6, m_a_6f(var1, var2, var9, var10, var11, var12));
            }

            return var5 ? -var6 : var6;
      }
   }

   private static float b(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = (var2 + var4) / 2.0F;
      float var8 = (var3 + var5) / 2.0F;
      float var9 = Math.abs(var0 - var7) - (var4 - var2) / 2.0F + var6;
      float var10 = Math.abs(var1 - var8) - (var5 - var3) / 2.0F + var6;
      float var11 = Math.max(var9, 0.0F);
      float var12 = Math.max(var10, 0.0F);
      return (float)Math.sqrt(var11 * var11 + var12 * var12) + Math.min(Math.max(var9, var10), 0.0F) - var6;
   }

   private static Map<String, float[][]> O() {
      if (f_bK.isEmpty()) {
         float var0 = 2.0F;
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 10.5F, 12.0F, 3.0F, 21.0F, 10.5F)
            .a(var0, 5.5F, 9.0F, 5.5F, 19.5F, 18.5F, 19.5F, 18.5F, 9.0F)
            .a(var0, 10.0F, 19.5F, 10.0F, 14.0F, 14.0F, 14.0F, 14.0F, 19.5F)
            .a("home");
         new ClickGuiScreen.I_f()
            .a(var0, 14.5F, 17.5F, 3.0F, 6.0F, 3.0F, 3.0F, 6.0F, 3.0F, 17.5F, 14.5F)
            .a(var0, 13.0F, 19.0F, 19.0F, 13.0F)
            .a(var0, 16.0F, 16.0F, 20.0F, 20.0F)
            .a(var0, 19.0F, 21.0F, 21.0F, 19.0F)
            .a(var0, 14.5F, 6.5F, 18.0F, 3.0F, 21.0F, 3.0F, 21.0F, 6.0F, 17.5F, 9.5F)
            .a(var0, 5.0F, 14.0F, 9.0F, 18.0F)
            .a(var0, 7.0F, 17.0F, 4.0F, 20.0F)
            .a(var0, 3.0F, 19.0F, 5.0F, 21.0F)
            .a("swords");
         new ClickGuiScreen.I_f()
            .a(12.0F, 7.5F, 4.0F, var0)
            .a(var0, 5.0F, 21.0F, 5.0F, 19.0F)
            .a(9.0F, 19.0F, 4.0F, var0, 180.0F, 270.0F)
            .a(var0, 9.0F, 15.0F, 15.0F, 15.0F)
            .a(15.0F, 19.0F, 4.0F, var0, 270.0F, 360.0F)
            .a(var0, 19.0F, 19.0F, 19.0F, 21.0F)
            .a("user");
         new ClickGuiScreen.I_f()
            .a(9.0F, 7.0F, 4.0F, var0)
            .a(var0, 2.0F, 21.0F, 2.0F, 19.0F)
            .a(6.0F, 19.0F, 4.0F, var0, 180.0F, 270.0F)
            .a(var0, 6.0F, 15.0F, 12.0F, 15.0F)
            .a(12.0F, 19.0F, 4.0F, var0, 270.0F, 360.0F)
            .a(var0, 16.0F, 19.0F, 16.0F, 21.0F)
            .a(15.5F, 7.0F, 4.0F, var0, 285.0F, 435.0F)
            .a(18.0F, 19.0F, 3.5F, var0, 285.0F, 360.0F)
            .a(var0, 21.5F, 19.0F, 21.5F, 21.0F)
            .a("users");
         new ClickGuiScreen.I_f()
            .b(2.5F, 5.5F, 21.5F, 18.5F, 2.5F, var0)
            .a(7.5F, 11.0F, 2.3F, var0)
            .a(7.5F, 17.5F, 3.4F, var0, 200.0F, 340.0F)
            .a(var0, 13.0F, 10.0F, 19.0F, 10.0F)
            .a(var0, 13.0F, 13.0F, 19.0F, 13.0F)
            .a(var0, 13.0F, 16.0F, 17.0F, 16.0F)
            .a("id-card");
         new ClickGuiScreen.I_f()
            .a(var0, 2.0F, 16.0F, 14.0F, 16.0F)
            .a(14.0F, 18.0F, 2.0F, var0, 270.0F, 487.0F)
            .a(var0, 2.0F, 12.0F, 19.5F, 12.0F)
            .a(19.5F, 9.5F, 2.5F, var0, 217.0F, 450.0F)
            .a(var0, 2.0F, 8.0F, 11.0F, 8.0F)
            .a(11.0F, 6.0F, 2.0F, var0, 233.0F, 450.0F)
            .a("speed");
         new ClickGuiScreen.I_f()
            .b(2.5F, 3.5F, 21.5F, 16.5F, 2.5F, var0)
            .a(var0, 8.0F, 21.0F, 16.0F, 21.0F)
            .a(var0, 12.0F, 16.5F, 12.0F, 21.0F)
            .a(1.6F, 6.5F, 13.0F, 9.5F, 9.5F, 12.0F, 12.0F, 17.5F, 7.0F)
            .a("monitor");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.5F, var0).a(13.5F, 6.5F, 1.7F).a(17.5F, 10.5F, 1.7F).a(8.5F, 7.5F, 1.7F).a(6.5F, 12.5F, 1.7F).a("palette");
         ClickGuiScreen.I_f var1 = new ClickGuiScreen.I_f().a(12.0F, 12.0F, 3.0F, var0).a(12.0F, 12.0F, 7.0F, var0);

         for (int var2 = 0; var2 < 8; var2++) {
            double var3 = Math.toRadians(var2 * 45 + 22.5);
            var1.a(
               3.4F,
               12.0F + (float)Math.cos(var3) * 7.6F,
               12.0F + (float)Math.sin(var3) * 7.6F,
               12.0F + (float)Math.cos(var3) * 9.4F,
               12.0F + (float)Math.sin(var3) * 9.4F
            );
         }

         var1.a("gear");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 20.5F, 7.25F, 20.5F, 16.75F, 12.0F, 21.5F, 3.5F, 16.75F, 3.5F, 7.25F, 12.0F, 2.5F)
            .a(var0, 3.5F, 7.25F, 12.0F, 12.0F, 20.5F, 7.25F)
            .a(var0, 12.0F, 12.0F, 12.0F, 21.5F)
            .a(1.6F, 7.75F, 4.9F, 16.25F, 9.6F)
            .a("cube");
         new ClickGuiScreen.I_f().a(11.0F, 11.0F, 7.0F, var0).a(var0, 16.0F, 16.0F, 21.0F, 21.0F).a("search");
         new ClickGuiScreen.I_f()
            .a(11.0F, 11.0F, 7.0F, var0)
            .a(var0, 16.0F, 16.0F, 21.0F, 21.0F)
            .a(var0, 11.0F, 8.0F, 11.0F, 14.0F)
            .a(var0, 8.0F, 11.0F, 14.0F, 11.0F)
            .a("zoom");
         new ClickGuiScreen.I_f().a(var0, 18.0F, 6.0F, 6.0F, 18.0F).a(var0, 6.0F, 6.0F, 18.0F, 18.0F).a("close");
         new ClickGuiScreen.I_f().a(var0, 15.0F, 18.0F, 9.0F, 12.0F, 15.0F, 6.0F).a("back");
         new ClickGuiScreen.I_f().a(var0, 6.0F, 9.0F, 12.0F, 15.0F, 18.0F, 9.0F).a("chevron");
         new ClickGuiScreen.I_f().a(var0, 9.0F, 18.0F, 15.0F, 12.0F, 9.0F, 6.0F).a("chevron-right");
         new ClickGuiScreen.I_f().a(var0, 20.0F, 6.0F, 9.0F, 17.0F, 4.0F, 12.0F).a("check");
         new ClickGuiScreen.I_f().a(var0, 12.0F, 5.0F, 12.0F, 19.0F).a(var0, 5.0F, 12.0F, 19.0F, 12.0F).a("plus");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 3.0F, 3.0F, 21.0F, 21.0F, 21.0F)
            .a(var0, 8.0F, 17.0F, 8.0F, 14.0F)
            .a(var0, 13.0F, 17.0F, 13.0F, 6.0F)
            .a(var0, 18.0F, 17.0F, 18.0F, 10.0F)
            .a("chart");
         new ClickGuiScreen.I_f()
            .a(var0, 4.0F, 6.0F, 10.0F, 12.0F, 4.0F, 18.0F)
            .a(var0, 11.0F, 6.0F, 17.0F, 12.0F, 11.0F, 18.0F)
            .a(var0, 20.0F, 5.0F, 20.0F, 19.0F)
            .a("skip-load");
         new ClickGuiScreen.I_f().a(var0, 22.0F, 12.0F, 18.0F, 12.0F, 15.0F, 21.0F, 9.0F, 3.0F, 6.0F, 12.0F, 2.0F, 12.0F).a("activity");
         new ClickGuiScreen.I_f().a(var0, 13.0F, 2.0F, 4.0F, 14.0F, 12.0F, 14.0F, 11.0F, 22.0F, 20.0F, 10.0F, 12.0F, 10.0F, 13.0F, 2.0F).a("bolt");
         new ClickGuiScreen.I_f().a(var0, 12.0F, 2.0F, 12.0F, 12.0F).a(12.0F, 13.0F, 9.0F, var0, 315.0F, 585.0F).a("power");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.0F, var0, 0.0F, 270.0F).a(16.5F, 7.5F, 6.36F, var0, 45.0F, 225.0F).a("moon");
         ClickGuiScreen.I_f var19 = new ClickGuiScreen.I_f().a(12.0F, 12.0F, 4.0F, var0);

         for (int var20 = 0; var20 < 8; var20++) {
            double var4 = Math.toRadians(var20 * 45);
            var19.a(
               var0,
               12.0F + (float)Math.cos(var4) * 7.5F,
               12.0F + (float)Math.sin(var4) * 7.5F,
               12.0F + (float)Math.cos(var4) * 9.8F,
               12.0F + (float)Math.sin(var4) * 9.8F
            );
         }

         var19.a("sun");
         new ClickGuiScreen.I_f()
            .a(12.0F, 12.0F, 9.5F, var0)
            .a(var0, 22.0F, 12.0F, 18.0F, 12.0F)
            .a(var0, 6.0F, 12.0F, 2.0F, 12.0F)
            .a(var0, 12.0F, 6.0F, 12.0F, 2.0F)
            .a(var0, 12.0F, 22.0F, 12.0F, 18.0F)
            .a(12.0F, 12.0F, 1.4F)
            .a("crosshair");
         new ClickGuiScreen.I_f().a(var0, 4.5F, 4.5F, 20.5F, 11.0F, 14.0F, 12.8F, 12.8F, 14.0F, 11.0F, 20.5F, 4.5F, 4.5F).a("cursor");
         new ClickGuiScreen.I_f().a(12.0F, 19.0F, 13.0F, var0, 212.6F, 327.4F).a(12.0F, 5.0F, 13.0F, var0, 32.6F, 147.4F).a(12.0F, 12.0F, 3.0F, var0).a("eye");
         new ClickGuiScreen.I_f()
            .a(12.0F, 19.0F, 13.0F, var0, 212.6F, 327.4F)
            .a(12.0F, 5.0F, 13.0F, var0, 32.6F, 147.4F)
            .a(12.0F, 12.0F, 3.0F, var0)
            .a(var0, 3.0F, 3.0F, 21.0F, 21.0F)
            .a("eye-off");
         new ClickGuiScreen.I_f()
            .b(3.0F, 4.0F, 21.0F, 16.5F, 2.5F, var0)
            .a(var0, 7.5F, 16.5F, 4.0F, 20.5F, 4.0F, 15.5F)
            .a(1.6F, 8.0F, 10.25F, 8.01F, 10.25F)
            .a(1.6F, 12.0F, 10.25F, 12.01F, 10.25F)
            .a(1.6F, 16.0F, 10.25F, 16.01F, 10.25F)
            .a("chat");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 19.5F, 5.5F, 19.5F, 12.5F)
            .a(var0, 19.5F, 12.5F, 19.5F, 19.0F, 12.0F, 21.8F)
            .a(var0, 12.0F, 21.8F, 4.5F, 19.0F, 4.5F, 12.5F)
            .a(var0, 4.5F, 12.5F, 4.5F, 5.5F, 12.0F, 2.5F)
            .a("shield");
         new ClickGuiScreen.I_f()
            .a(var0, 6.0F, 3.0F, 18.0F, 3.0F, 22.0F, 9.0F, 12.0F, 22.0F, 2.0F, 9.0F, 6.0F, 3.0F)
            .a(1.6F, 11.0F, 3.0F, 8.0F, 9.0F, 12.0F, 22.0F)
            .a(1.6F, 13.0F, 3.0F, 16.0F, 9.0F, 12.0F, 22.0F)
            .a(1.6F, 2.0F, 9.0F, 22.0F, 9.0F)
            .a("diamond");
         new ClickGuiScreen.I_f()
            .b(3.0F, 3.0F, 10.0F, 12.0F, 1.5F, var0)
            .b(14.0F, 3.0F, 21.0F, 8.0F, 1.5F, var0)
            .b(14.0F, 12.0F, 21.0F, 21.0F, 1.5F, var0)
            .b(3.0F, 16.0F, 10.0F, 21.0F, 1.5F, var0)
            .a("layout");
         new ClickGuiScreen.I_f()
            .a(var0, 11.0F, 5.0F, 6.0F, 9.0F, 2.5F, 9.0F, 2.5F, 15.0F, 6.0F, 15.0F, 11.0F, 19.0F, 11.0F, 5.0F)
            .a(var0, 22.0F, 9.0F, 16.0F, 15.0F)
            .a(var0, 16.0F, 9.0F, 22.0F, 15.0F)
            .a("mute");
         new ClickGuiScreen.I_f()
            .a(var0, 11.0F, 5.0F, 6.0F, 9.0F, 2.5F, 9.0F, 2.5F, 15.0F, 6.0F, 15.0F, 11.0F, 19.0F, 11.0F, 5.0F)
            .a(12.0F, 12.0F, 5.0F, var0, 323.0F, 397.0F)
            .a(12.0F, 12.0F, 9.0F, var0, 315.0F, 405.0F)
            .a("volume");
         new ClickGuiScreen.I_f().a(var0, 9.0F, 18.0F, 9.0F, 5.0F, 21.0F, 3.0F, 21.0F, 16.0F).a(6.0F, 18.0F, 3.0F, var0).a(18.0F, 16.0F, 3.0F, var0).a("music");
         new ClickGuiScreen.I_f()
            .a(6.5F, 17.5F, 2.6F, var0)
            .a(var0, 9.0F, 17.5F, 9.0F, 4.0F, 14.0F, 5.5F)
            .a(var0, 13.0F, 11.0F, 21.0F, 11.0F)
            .a(var0, 13.0F, 15.0F, 21.0F, 15.0F)
            .a(var0, 13.0F, 19.0F, 19.0F, 19.0F)
            .a("lyrics");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.0F, 12.0F, 22.0F)
            .a(var0, 2.0F, 12.0F, 22.0F, 12.0F)
            .a(var0, 9.0F, 5.0F, 12.0F, 2.0F, 15.0F, 5.0F)
            .a(var0, 9.0F, 19.0F, 12.0F, 22.0F, 15.0F, 19.0F)
            .a(var0, 5.0F, 9.0F, 2.0F, 12.0F, 5.0F, 15.0F)
            .a(var0, 19.0F, 9.0F, 22.0F, 12.0F, 19.0F, 15.0F)
            .a("move");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.0F, var0, 225.0F, 540.0F).a(var0, 3.0F, 3.0F, 3.0F, 8.0F, 8.0F, 8.0F).a("refresh");
         new ClickGuiScreen.I_f()
            .a(12.0F, 10.0F, 6.0F, var0, 180.0F, 360.0F)
            .a(var0, 6.0F, 10.0F, 6.0F, 14.5F, 4.0F, 17.5F, 20.0F, 17.5F, 18.0F, 14.5F, 18.0F, 10.0F)
            .a(var0, 10.3F, 21.0F, 13.7F, 21.0F)
            .a("bell");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.5F, var0).a(var0, 12.0F, 6.0F, 12.0F, 12.0F, 16.0F, 14.0F).a("clock");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.5F, var0).a(var0, 16.24F, 7.76F, 14.12F, 14.12F, 7.76F, 16.24F, 9.88F, 9.88F, 16.24F, 7.76F).a("compass");
         new ClickGuiScreen.I_f()
            .a(12.0F, 12.0F, 9.5F, var0)
            .a(12.0F, 12.0F, 5.0F, 1.6F)
            .a(var0, 12.0F, 12.0F, 18.5F, 5.5F)
            .a(12.0F, 12.0F, 1.5F)
            .a(15.5F, 15.0F, 1.3F)
            .a("radar");
         new ClickGuiScreen.I_f()
            .a(var0, 10.0F, 4.0F, 11.5F, 11.5F, 19.0F, 13.0F, 11.5F, 14.5F, 10.0F, 22.0F, 8.5F, 14.5F, 1.0F, 13.0F, 8.5F, 11.5F, 10.0F, 4.0F)
            .a(var0, 19.0F, 2.5F, 19.0F, 7.5F)
            .a(var0, 16.5F, 5.0F, 21.5F, 5.0F)
            .a("sparkles");
         new ClickGuiScreen.I_f()
            .a(7.8F, 8.3F, 4.3F, var0, 150.0F, 335.0F)
            .a(16.2F, 8.3F, 4.3F, var0, 205.0F, 390.0F)
            .a(var0, 4.08F, 10.45F, 12.0F, 20.0F, 19.92F, 10.45F)
            .a("heart");
         new ClickGuiScreen.I_f()
            .a(7.8F, 8.3F, 4.3F, var0, 150.0F, 335.0F)
            .a(16.2F, 8.3F, 4.3F, var0, 205.0F, 390.0F)
            .a(var0, 4.08F, 10.45F, 12.0F, 20.0F, 19.92F, 10.45F)
            .a(7.8F, 8.3F, 4.3F)
            .a(16.2F, 8.3F, 4.3F)
            .a(7.8F, 6.5F, 16.2F, 11.0F, 0.0F)
            .b(4.08F, 10.45F, 19.92F, 10.45F, 12.0F, 20.0F, 0.0F)
            .a("heart-fill");
         ClickGuiScreen.I_f var21 = new ClickGuiScreen.I_f();
         ClickGuiScreen.I_f var22 = new ClickGuiScreen.I_f();
         float[] var5 = new float[10];
         float[] var6 = new float[10];

         for (int var7 = 0; var7 < 10; var7++) {
            double var8 = Math.toRadians(var7 * 36 - 90);
            float var10 = var7 % 2 == 0 ? 9.6F : 4.3F;
            var5[var7] = 12.0F + (float)Math.cos(var8) * var10;
            var6[var7] = 12.9F + (float)Math.sin(var8) * var10;
         }

         for (int var23 = 0; var23 < 10; var23++) {
            int var25 = (var23 + 1) % 10;
            var21.a(1.9F, var5[var23], var6[var23], var5[var25], var6[var25]);
            var22.a(1.9F, var5[var23], var6[var23], var5[var25], var6[var25]);
         }

         float[] var24 = new float[20];

         for (int var26 = 0; var26 < 10; var26++) {
            var24[2 * var26] = var5[var26];
            var24[2 * var26 + 1] = var6[var26];
         }

         var22.a(var24);
         var21.a("star");
         var22.a("star-fill");
         new ClickGuiScreen.I_f()
            .a(var0, 9.0F, 6.0F, 20.0F, 6.0F)
            .a(var0, 9.0F, 12.0F, 20.0F, 12.0F)
            .a(var0, 9.0F, 18.0F, 20.0F, 18.0F)
            .a(4.5F, 6.0F, 1.5F)
            .a(4.5F, 12.0F, 1.5F)
            .a(4.5F, 18.0F, 1.5F)
            .a("list");
         new ClickGuiScreen.I_f()
            .b(3.5F, 3.5F, 10.5F, 10.5F, 2.0F, var0)
            .b(13.5F, 3.5F, 20.5F, 10.5F, 2.0F, var0)
            .b(3.5F, 13.5F, 10.5F, 20.5F, 2.0F, var0)
            .b(13.5F, 13.5F, 20.5F, 20.5F, 2.0F, var0)
            .a("grid");
         new ClickGuiScreen.I_f()
            .a(7.5F, 15.5F, 4.5F, var0)
            .a(var0, 10.7F, 12.3F, 20.0F, 3.0F)
            .a(var0, 15.5F, 7.5F, 18.5F, 10.5F)
            .a(var0, 18.0F, 5.0F, 20.5F, 7.5F)
            .a("key");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.5F, var0).a(var0, 12.0F, 7.0F, 12.0F, 13.0F).a(12.0F, 16.8F, 1.3F).a("alert");
         new ClickGuiScreen.I_f()
            .a(12.0F, 10.0F, 7.0F, var0, 180.0F, 360.0F)
            .a(var0, 5.0F, 10.0F, 5.0F, 21.0F, 7.33F, 19.0F, 9.67F, 21.0F, 12.0F, 19.0F, 14.33F, 21.0F, 16.67F, 19.0F, 19.0F, 21.0F, 19.0F, 10.0F)
            .a(9.5F, 10.0F, 1.3F)
            .a(14.5F, 10.0F, 1.3F)
            .a("ghost");
         new ClickGuiScreen.I_f().a(var0, 3.0F, 3.0F, 12.0F, 3.0F, 21.0F, 12.0F, 12.0F, 21.0F, 3.0F, 12.0F, 3.0F, 3.0F).a(7.5F, 7.5F, 1.5F).a("tag");
         new ClickGuiScreen.I_f().a(12.0F, 10.0F, 7.0F, var0, 150.0F, 390.0F).a(var0, 5.94F, 13.5F, 12.0F, 21.5F, 18.06F, 13.5F).a(12.0F, 10.0F, 2.5F, var0).a("pin");
         new ClickGuiScreen.I_f()
            .a(3.5F, 19.5F, 1.7F)
            .a(7.0F, 12.3F, 1.7F)
            .a(11.0F, 9.25F, 1.7F)
            .a(15.0F, 10.8F, 1.7F)
            .a(19.0F, 17.5F, 2.8F, var0)
            .a(19.0F, 17.5F, 0.9F)
            .a("trajectory");
         new ClickGuiScreen.I_f()
            .b(3.0F, 5.5F, 21.0F, 18.5F, 2.5F, var0)
            .a(1.8F, 7.0F, 9.5F, 7.01F, 9.5F)
            .a(1.8F, 11.0F, 9.5F, 11.01F, 9.5F)
            .a(1.8F, 15.0F, 9.5F, 15.01F, 9.5F)
            .a(var0, 8.0F, 14.5F, 16.0F, 14.5F)
            .a("keyboard");
         new ClickGuiScreen.I_f()
            .a(var0, 14.5F, 17.5F, 3.0F, 6.0F, 3.0F, 3.0F, 6.0F, 3.0F, 17.5F, 14.5F)
            .a(var0, 13.0F, 19.0F, 19.0F, 13.0F)
            .a(var0, 16.0F, 16.0F, 20.0F, 20.0F)
            .a(var0, 19.0F, 21.0F, 21.0F, 19.0F)
            .a("sword");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.5F, var0).a(12.0F, 12.0F, 5.5F, var0).a(12.0F, 12.0F, 1.8F).a("target");
         new ClickGuiScreen.I_f().a(var0, 5.5F, 4.5F, 19.5F, 4.5F, 19.5F, 18.5F).a(var0, 3.5F, 20.5F, 15.5F, 8.5F).a("pickaxe");
         new ClickGuiScreen.I_f()
            .a(14.5F, 9.5F, 4.5F, var0)
            .a(var0, 11.3F, 12.7F, 3.5F, 20.5F)
            .a(var0, 14.5F, 3.8F, 14.5F, 1.9F)
            .a(var0, 20.2F, 9.5F, 22.1F, 9.5F)
            .a(var0, 18.5F, 5.5F, 19.9F, 4.1F)
            .a(var0, 8.8F, 9.5F, 6.9F, 9.5F)
            .a(var0, 14.5F, 15.2F, 14.5F, 17.1F)
            .a(var0, 18.5F, 13.5F, 19.9F, 14.9F)
            .a("mace");
         new ClickGuiScreen.I_f().b(4.0F, 16.5F, 20.0F, 21.0F, 1.5F, var0).a(var0, 12.0F, 16.5F, 16.2F, 6.5F).a(17.0F, 5.0F, 2.6F).a("lever");
         new ClickGuiScreen.I_f()
            .b(8.5F, 2.5F, 15.5F, 9.5F, 2.0F, var0)
            .a(10.7F, 6.0F, 1.1F)
            .a(13.3F, 6.0F, 1.1F)
            .b(9.5F, 9.5F, 14.5F, 21.0F, 1.5F, var0)
            .a(var0, 9.5F, 12.0F, 4.0F, 10.0F, 5.0F, 16.0F, 9.5F, 15.5F)
            .a(var0, 14.5F, 12.0F, 20.0F, 10.0F, 19.0F, 16.0F, 14.5F, 15.5F)
            .a("totem");
         new ClickGuiScreen.I_f()
            .b(2.5F, 2.5F, 21.5F, 21.5F, 3.5F, var0)
            .b(9.5F, 6.0F, 14.5F, 10.5F, 1.5F, 1.7F)
            .b(10.0F, 10.5F, 14.0F, 18.0F, 1.2F, 1.7F)
            .a(1.7F, 10.0F, 12.5F, 6.5F, 11.5F, 7.2F, 15.0F)
            .a(1.7F, 14.0F, 12.5F, 17.5F, 11.5F, 16.8F, 15.0F)
            .a("totem-slot");
         new ClickGuiScreen.I_f()
            .a(12.0F, 12.0F, 1.9F)
            .a(12.0F, 12.0F, 5.0F, var0, 140.0F, 220.0F)
            .a(12.0F, 12.0F, 9.0F, var0, 145.0F, 215.0F)
            .a(12.0F, 12.0F, 5.0F, var0, 320.0F, 400.0F)
            .a(12.0F, 12.0F, 9.0F, var0, 325.0F, 395.0F)
            .a(var0, 3.5F, 3.5F, 20.5F, 20.5F)
            .a("cast-off");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 8.5F, var0).a(12.0F, 12.0F, 3.5F, 1.6F).a(12.0F, 12.0F, 6.0F, 1.6F, 200.0F, 250.0F).a("orb");
         new ClickGuiScreen.I_f()
            .a(var0, 4.0F, 20.0F, 15.5F, 8.5F)
            .b(20.5F, 3.5F, 13.0F, 6.5F, 17.5F, 11.0F, 0.8F)
            .a(var0, 3.0F, 14.0F, 7.0F, 14.0F)
            .a(var0, 5.0F, 17.5F, 8.5F, 17.5F)
            .a("spear");
         new ClickGuiScreen.I_f()
            .a(12.0F, 7.5F, 4.0F, var0)
            .a(12.0F, 11.0F, 8.5F, var0, 20.0F, 160.0F)
            .a(var0, 3.5F, 11.0F, 3.5F, 13.0F)
            .a(var0, 20.5F, 11.0F, 20.5F, 13.0F)
            .a("orb-catch");
         new ClickGuiScreen.I_f().a(7.5F, 16.5F, 4.0F, var0).a(var0, 10.5F, 13.5F, 20.0F, 4.0F).a(var0, 13.5F, 4.0F, 20.0F, 4.0F, 20.0F, 10.5F).a("orb-arrow");
         new ClickGuiScreen.I_f()
            .a(12.0F, 13.0F, 8.5F, var0, 180.0F, 360.0F)
            .b(2.5F, 12.5F, 7.0F, 20.5F, 2.0F, var0)
            .b(17.0F, 12.5F, 21.5F, 20.5F, 2.0F, var0)
            .a("headset");
         new ClickGuiScreen.I_f()
            .a(12.0F, 10.5F, 8.0F, var0, 150.0F, 390.0F)
            .b(7.5F, 15.0F, 16.5F, 21.0F, 1.8F, var0)
            .a(9.0F, 11.0F, 2.0F)
            .a(15.0F, 11.0F, 2.0F)
            .a(var0, 12.0F, 17.0F, 12.0F, 21.0F)
            .a("skull");
         new ClickGuiScreen.I_f().b(2.5F, 13.0F, 11.0F, 21.5F, 1.5F, var0).b(13.0F, 13.0F, 21.5F, 21.5F, 1.5F, var0).b(7.5F, 3.0F, 16.5F, 11.5F, 1.5F, var0).a("blocks");
         new ClickGuiScreen.I_f()
            .a(var0, 5.0F, 19.0F, 5.0F, 11.3F, 11.75F, 3.75F)
            .a(16.0F, 8.0F, 6.0F, var0, 225.0F, 405.0F)
            .a(var0, 20.24F, 12.24F, 14.1F, 18.4F, 12.7F, 19.0F, 5.0F, 19.0F)
            .a(var0, 16.0F, 8.0F, 2.0F, 22.0F)
            .a(var0, 17.5F, 15.0F, 9.0F, 15.0F)
            .a("feather");
         new ClickGuiScreen.I_f()
            .a(14.0F, 12.5F, 6.5F, var0)
            .a(14.0F, 12.5F, 3.0F, 1.6F, 0.0F, 270.0F)
            .a(var0, 4.0F, 19.5F, 21.0F, 19.5F)
            .a(var0, 4.0F, 19.5F, 4.0F, 13.5F)
            .a(1.6F, 4.0F, 13.5F, 2.5F, 10.0F)
            .a(1.6F, 4.0F, 13.5F, 6.0F, 10.0F)
            .a("snail");
         new ClickGuiScreen.I_f()
            .a(8.0F, 11.0F, 6.0F, var0, 180.0F, 311.8F)
            .a(16.0F, 11.0F, 6.0F, var0, 228.2F, 360.0F)
            .a(var0, 2.0F, 11.0F, 2.0F, 18.0F, 6.5F, 21.5F)
            .a(var0, 22.0F, 11.0F, 22.0F, 18.0F, 17.5F, 21.5F)
            .a(var0, 6.5F, 21.5F, 12.0F, 19.0F, 17.5F, 21.5F)
            .a(var0, 12.0F, 6.5F, 12.0F, 3.0F, 13.5F, 2.0F)
            .a("apple");
         new ClickGuiScreen.I_f().b(3.0F, 5.0F, 21.0F, 20.0F, 2.0F, var0).a(var0, 3.0F, 11.0F, 21.0F, 11.0F).b(10.5F, 9.0F, 13.5F, 14.0F, 1.0F, 1.6F).a("chest");
         new ClickGuiScreen.I_f()
            .a(12.0F, 2.0F, 4.0F, var0, 0.0F, 180.0F)
            .a(var0, 16.0F, 2.0F, 20.5F, 3.5F, 21.7F, 9.8F, 18.0F, 9.8F, 18.0F, 20.0F, 6.0F, 20.0F, 6.0F, 9.8F, 2.3F, 9.8F, 3.5F, 3.5F, 8.0F, 2.0F)
            .a("shirt");
         new ClickGuiScreen.I_f()
            .b(3.5F, 6.0F, 9.0F, 14.0F, 2.7F, var0)
            .a(var0, 4.5F, 17.5F, 8.0F, 17.5F)
            .b(15.0F, 3.0F, 20.5F, 11.0F, 2.7F, var0)
            .a(var0, 16.0F, 14.5F, 19.5F, 14.5F)
            .a("footprints");
         new ClickGuiScreen.I_f()
            .a(var0, 21.0F, 4.0F, 3.0F, 4.0F)
            .a(var0, 18.0F, 8.0F, 6.0F, 8.0F)
            .a(var0, 19.0F, 12.0F, 9.0F, 12.0F)
            .a(var0, 16.0F, 16.0F, 10.0F, 16.0F)
            .a(var0, 11.0F, 20.0F, 9.0F, 20.0F)
            .a("tornado");
         new ClickGuiScreen.I_f().a(12.0F, 14.0F, 10.0F, var0, 150.0F, 390.0F).a(var0, 12.0F, 14.0F, 16.0F, 10.0F).a("gauge");
         new ClickGuiScreen.I_f().a(var0, 12.0F, 17.0F, 12.0F, 4.0F).a(var0, 7.0F, 9.0F, 12.0F, 4.0F, 17.0F, 9.0F).a(var0, 5.0F, 21.0F, 19.0F, 21.0F).a("jump");
         new ClickGuiScreen.I_f().a(var0, 3.0F, 20.0F, 8.0F, 20.0F, 8.0F, 15.0F, 13.0F, 15.0F, 13.0F, 10.0F, 18.0F, 10.0F, 18.0F, 5.0F, 21.0F, 5.0F).a("stairs");
         new ClickGuiScreen.I_f().a(var0, 7.0F, 6.0F, 12.0F, 11.0F, 17.0F, 6.0F).a(var0, 7.0F, 13.0F, 12.0F, 18.0F, 17.0F, 13.0F).a("chevrons-down");
         new ClickGuiScreen.I_f()
            .a(9.0F, 7.0F, 4.0F, var0)
            .a(var0, 2.0F, 21.0F, 2.0F, 19.0F)
            .a(6.0F, 19.0F, 4.0F, var0, 180.0F, 270.0F)
            .a(var0, 6.0F, 15.0F, 12.0F, 15.0F)
            .a(12.0F, 19.0F, 4.0F, var0, 270.0F, 360.0F)
            .a(var0, 16.0F, 19.0F, 16.0F, 21.0F)
            .a(var0, 17.0F, 8.0F, 22.0F, 13.0F)
            .a(var0, 22.0F, 8.0F, 17.0F, 13.0F)
            .a("user-x");
         new ClickGuiScreen.I_f()
            .a(var0, 10.0F, 2.5F, 10.0F, 8.5F, 4.4F, 18.8F)
            .a(var0, 4.4F, 18.8F, 3.2F, 21.5F, 6.2F, 21.5F)
            .a(var0, 6.2F, 21.5F, 17.8F, 21.5F)
            .a(var0, 17.8F, 21.5F, 20.8F, 21.5F, 19.6F, 18.8F)
            .a(var0, 19.6F, 18.8F, 14.0F, 8.5F, 14.0F, 2.5F)
            .a(var0, 8.5F, 2.5F, 15.5F, 2.5F)
            .a(1.6F, 6.5F, 15.0F, 17.5F, 15.0F)
            .a("flask");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 22.0F, 12.0F, 8.0F)
            .a(12.0F, 5.0F, 3.0F, var0)
            .a(var0, 5.0F, 12.0F, 2.0F, 12.0F)
            .a(12.0F, 12.0F, 10.0F, var0, 0.0F, 180.0F)
            .a(var0, 22.0F, 12.0F, 19.0F, 12.0F)
            .a("anchor");
         new ClickGuiScreen.I_f()
            .a(var0, 10.0F, 5.0F, 3.0F, 5.0F)
            .a(var0, 12.0F, 19.0F, 3.0F, 19.0F)
            .a(var0, 14.0F, 3.0F, 14.0F, 7.0F)
            .a(var0, 16.0F, 17.0F, 16.0F, 21.0F)
            .a(var0, 21.0F, 12.0F, 12.0F, 12.0F)
            .a(var0, 21.0F, 19.0F, 16.0F, 19.0F)
            .a(var0, 21.0F, 5.0F, 14.0F, 5.0F)
            .a(var0, 8.0F, 10.0F, 8.0F, 14.0F)
            .a(var0, 8.0F, 12.0F, 3.0F, 12.0F)
            .a("sliders");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 8.0F, 3.0F, 3.0F, 8.0F, 3.0F)
            .a(var0, 16.0F, 3.0F, 21.0F, 3.0F, 21.0F, 8.0F)
            .a(var0, 21.0F, 16.0F, 21.0F, 21.0F, 16.0F, 21.0F)
            .a(var0, 8.0F, 21.0F, 3.0F, 21.0F, 3.0F, 16.0F)
            .b(8.0F, 8.0F, 16.0F, 16.0F, 1.5F, var0)
            .a("scan");
         new ClickGuiScreen.I_f()
            .a(var0, 9.15F, 9.15F, 20.35F, 13.7F, 15.8F, 14.96F, 14.96F, 15.8F, 13.7F, 20.35F, 9.15F, 9.15F)
            .a(var0, 14.0F, 4.1F, 12.0F, 6.0F)
            .a(var0, 5.1F, 8.0F, 2.2F, 7.2F)
            .a(var0, 6.0F, 12.0F, 4.1F, 14.0F)
            .a(var0, 7.2F, 2.2F, 8.0F, 5.1F)
            .a("mouse-click");
         new ClickGuiScreen.I_f().a(12.0F, 14.0F, 8.0F, var0).a(var0, 10.0F, 2.0F, 14.0F, 2.0F).a(var0, 12.0F, 14.0F, 15.0F, 11.0F).a("timer");
         new ClickGuiScreen.I_f()
            .b(3.0F, 3.0F, 21.0F, 21.0F, 2.0F, var0)
            .a(var0, 3.0F, 9.0F, 21.0F, 9.0F)
            .a(var0, 3.0F, 15.0F, 21.0F, 15.0F)
            .a(var0, 12.0F, 3.0F, 12.0F, 9.0F)
            .a(var0, 8.0F, 9.0F, 8.0F, 15.0F)
            .a(var0, 16.0F, 9.0F, 16.0F, 15.0F)
            .a(var0, 12.0F, 15.0F, 12.0F, 21.0F)
            .a("brick-wall");
         new ClickGuiScreen.I_f()
            .a(10.5F, 14.5F, 7.0F, var0)
            .a(var0, 15.5F, 9.5F, 18.5F, 6.5F)
            .a(1.6F, 19.5F, 2.0F, 19.5F, 3.6F)
            .a(1.6F, 21.2F, 5.5F, 22.8F, 5.5F)
            .a(1.6F, 20.8F, 3.9F, 22.0F, 2.7F)
            .a("bomb");
         new ClickGuiScreen.I_f().a(var0, 12.0F, 22.0F, 12.0F, 3.0F).a(var0, 6.0F, 3.0F, 6.0F, 8.0F, 12.0F, 11.0F, 18.0F, 8.0F, 18.0F, 3.0F).a("trident");
         new ClickGuiScreen.I_f().b(8.0F, 8.0F, 21.0F, 21.0F, 2.0F, var0).a(var0, 4.5F, 16.0F, 3.0F, 16.0F, 3.0F, 3.0F, 16.0F, 3.0F, 16.0F, 4.5F).a("copy");
         new ClickGuiScreen.I_f().b(2.5F, 4.0F, 21.5F, 20.0F, 2.5F, var0).a(var0, 2.5F, 9.0F, 21.5F, 9.0F).a(6.0F, 6.5F, 1.0F).a(9.5F, 6.5F, 1.0F).a("app-window");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 19.5F, 5.5F, 19.5F, 12.5F)
            .a(var0, 19.5F, 12.5F, 19.5F, 19.0F, 12.0F, 21.8F)
            .a(var0, 12.0F, 21.8F, 4.5F, 19.0F, 4.5F, 12.5F)
            .a(var0, 4.5F, 12.5F, 4.5F, 5.5F, 12.0F, 2.5F)
            .a(var0, 3.0F, 3.0F, 21.0F, 21.0F)
            .a("shield-off");
         new ClickGuiScreen.I_f()
            .a(var0, 7.5F, 4.0F, 12.0F, 6.0F, 12.0F, 11.0F)
            .a(var0, 12.0F, 11.0F, 12.0F, 16.0F, 7.5F, 19.5F)
            .a(var0, 7.5F, 19.5F, 3.0F, 16.0F, 3.0F, 11.0F)
            .a(var0, 3.0F, 11.0F, 3.0F, 6.0F, 7.5F, 4.0F)
            .a(var0, 17.0F, 2.5F, 17.0F, 15.0F)
            .a(var0, 14.0F, 15.0F, 20.0F, 15.0F)
            .a(var0, 17.0F, 15.0F, 17.0F, 19.5F)
            .a(17.0F, 21.0F, 1.3F)
            .a("shield-sword");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 19.5F, 5.5F, 19.5F, 12.5F)
            .a(var0, 19.5F, 12.5F, 19.5F, 19.0F, 12.0F, 21.8F)
            .a(var0, 12.0F, 21.8F, 4.5F, 19.0F, 4.5F, 12.5F)
            .a(var0, 4.5F, 12.5F, 4.5F, 5.5F, 12.0F, 2.5F)
            .a(var0, 12.0F, 7.5F, 12.0F, 12.5F)
            .a(12.0F, 16.5F, 1.3F)
            .a("shield-alert");
         new ClickGuiScreen.I_f()
            .a(12.0F, 4.5F, 2.5F, var0)
            .a(var0, 12.0F, 7.0F, 12.0F, 21.0F)
            .a(var0, 6.0F, 10.5F, 18.0F, 10.5F)
            .a(var0, 8.0F, 15.0F, 16.0F, 15.0F)
            .a(var0, 6.0F, 21.0F, 18.0F, 21.0F)
            .a("armor-stand");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.0F, 22.0F, 7.0F, 12.0F, 12.0F, 2.0F, 7.0F, 12.0F, 2.0F)
            .a(var0, 2.0F, 12.0F, 12.0F, 17.0F, 22.0F, 12.0F)
            .a(var0, 2.0F, 17.0F, 12.0F, 22.0F, 22.0F, 17.0F)
            .a("layers");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 6.0F, 21.0F, 6.0F)
            .a(var0, 8.0F, 6.0F, 8.0F, 3.5F, 16.0F, 3.5F, 16.0F, 6.0F)
            .a(var0, 5.0F, 6.0F, 6.0F, 21.0F, 18.0F, 21.0F, 19.0F, 6.0F)
            .a(1.6F, 10.0F, 10.5F, 10.0F, 16.5F)
            .a(1.6F, 14.0F, 10.5F, 14.0F, 16.5F)
            .a("trash");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 3.0F, 12.0F, 15.0F)
            .a(var0, 7.0F, 10.0F, 12.0F, 15.0F, 17.0F, 10.0F)
            .a(var0, 4.0F, 15.0F, 4.0F, 20.0F, 20.0F, 20.0F, 20.0F, 15.0F)
            .a("download");
         new ClickGuiScreen.I_f().a(9.0F, 9.0F, 6.0F, var0).a(15.0F, 15.0F, 6.0F, var0, 270.0F, 540.0F).a("coins");
         new ClickGuiScreen.I_f().a(16.0F, 8.0F, 5.0F, var0, 0.0F, 270.0F).a(var0, 12.46F, 11.54F, 4.0F, 20.0F).a("wrench");
         new ClickGuiScreen.I_f()
            .b(4.5F, 11.0F, 19.5F, 21.0F, 2.0F, var0)
            .a(12.0F, 8.0F, 4.5F, var0, 180.0F, 360.0F)
            .a(var0, 7.5F, 8.0F, 7.5F, 11.0F)
            .a(var0, 16.5F, 8.0F, 16.5F, 11.0F)
            .a("lock");
         new ClickGuiScreen.I_f().b(5.0F, 2.5F, 19.0F, 21.5F, 2.5F, var0).a(12.0F, 12.0F, 3.5F, var0, 0.0F, 280.0F).a("portal");
         new ClickGuiScreen.I_f().a(var0, 12.0F, 21.0F, 12.0F, 8.0F).a(var0, 7.0F, 13.0F, 12.0F, 8.0F, 17.0F, 13.0F).a(var0, 5.0F, 3.0F, 19.0F, 3.0F).a("rise");
         new ClickGuiScreen.I_f().a(var0, 22.0F, 2.0F, 11.0F, 13.0F).a(var0, 22.0F, 2.0F, 15.0F, 22.0F, 11.0F, 13.0F, 2.0F, 9.0F, 22.0F, 2.0F).a("send");
         new ClickGuiScreen.I_f()
            .b(6.5F, 17.0F, 17.5F, 21.5F, 1.5F, var0)
            .a(var0, 12.0F, 17.0F, 12.0F, 2.5F)
            .a(1.6F, 8.5F, 9.0F, 5.5F, 7.0F)
            .a(1.6F, 15.5F, 9.0F, 18.5F, 7.0F)
            .a(1.6F, 8.5F, 13.5F, 5.0F, 13.5F)
            .a(1.6F, 15.5F, 13.5F, 19.0F, 13.5F)
            .a("beacon");
         new ClickGuiScreen.I_f()
            .b(6.0F, 6.0F, 18.0F, 18.0F, 2.0F, var0)
            .b(9.5F, 9.5F, 14.5F, 14.5F, 1.0F, 1.6F)
            .a(1.6F, 9.5F, 2.5F, 9.5F, 6.0F)
            .a(1.6F, 14.5F, 2.5F, 14.5F, 6.0F)
            .a(1.6F, 9.5F, 18.0F, 9.5F, 21.5F)
            .a(1.6F, 14.5F, 18.0F, 14.5F, 21.5F)
            .a(1.6F, 2.5F, 9.5F, 6.0F, 9.5F)
            .a(1.6F, 2.5F, 14.5F, 6.0F, 14.5F)
            .a(1.6F, 18.0F, 9.5F, 21.5F, 9.5F)
            .a(1.6F, 18.0F, 14.5F, 21.5F, 14.5F)
            .a("cpu");
         new ClickGuiScreen.I_f()
            .b(2.5F, 3.5F, 21.5F, 8.5F, 1.5F, var0)
            .a(var0, 4.5F, 8.5F, 4.5F, 19.0F)
            .a(var0, 4.5F, 19.0F, 4.5F, 20.5F, 6.0F, 20.5F)
            .a(var0, 6.0F, 20.5F, 18.0F, 20.5F)
            .a(var0, 18.0F, 20.5F, 19.5F, 20.5F, 19.5F, 19.0F)
            .a(var0, 19.5F, 19.0F, 19.5F, 8.5F)
            .a(var0, 10.0F, 12.5F, 14.0F, 12.5F)
            .a("archive");
         new ClickGuiScreen.I_f()
            .b(4.5F, 4.0F, 19.5F, 21.5F, 2.0F, var0)
            .b(8.5F, 2.5F, 15.5F, 6.0F, 1.2F, var0)
            .a(1.6F, 8.5F, 11.0F, 15.5F, 11.0F)
            .a(1.6F, 8.5F, 15.0F, 13.5F, 15.0F)
            .a("clipboard");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 18.0F, 9.0F, 18.0F, 12.0F, 12.0F)
            .a(var0, 12.0F, 12.0F, 15.0F, 6.0F, 21.0F, 6.0F)
            .a(21.0F, 6.0F, 1.9F)
            .a(7.0F, 18.2F, 1.0F)
            .a(3.5F, 18.0F, 0.7F)
            .a("trail");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 20.0F, 3.5F, 7.0F)
            .a(var0, 12.0F, 20.0F, 20.5F, 7.0F)
            .a(12.0F, 20.0F, 15.5F, var0, 237.0F, 303.0F)
            .a(12.0F, 20.0F, 1.6F)
            .a("fov");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 8.0F, 3.0F, 3.0F, 8.0F, 3.0F)
            .a(var0, 16.0F, 3.0F, 21.0F, 3.0F, 21.0F, 8.0F)
            .a(var0, 21.0F, 16.0F, 21.0F, 21.0F, 16.0F, 21.0F)
            .a(var0, 8.0F, 21.0F, 3.0F, 21.0F, 3.0F, 16.0F)
            .a(12.0F, 17.0F, 8.0F, 1.8F, 218.7F, 321.3F)
            .a(12.0F, 7.0F, 8.0F, 1.8F, 38.7F, 141.3F)
            .a(12.0F, 12.0F, 1.8F)
            .a("xray");
         ClickGuiScreen.I_f var27 = new ClickGuiScreen.I_f();

         for (int var9 = 0; var9 < 3; var9++) {
            double var29 = Math.toRadians(var9 * 60 + 90);
            float var12 = (float)Math.cos(var29);
            float var13 = (float)Math.sin(var29);
            var27.a(var0, 12.0F - var12 * 9.5F, 12.0F - var13 * 9.5F, 12.0F + var12 * 9.5F, 12.0F + var13 * 9.5F);

            for (int var14 = -1; var14 <= 1; var14 += 2) {
               float var15 = 12.0F + var12 * 6.5F * var14;
               float var16 = 12.0F + var13 * 6.5F * var14;
               float var17 = -var13;
               float var18 = var12;
               var27.a(
                  1.6F,
                  var15 + var17 * 2.6F + var12 * 2.6F * var14,
                  var16 + var18 * 2.6F + var13 * 2.6F * var14,
                  var15,
                  var16,
                  var15 - var17 * 2.6F + var12 * 2.6F * var14,
                  var16 - var18 * 2.6F + var13 * 2.6F * var14
               );
            }
         }

         var27.a("snow");
         new ClickGuiScreen.I_f()
            .a(var0, 9.5F, 3.0F, 7.5F, 21.0F)
            .a(var0, 16.5F, 3.0F, 14.5F, 21.0F)
            .a(var0, 4.0F, 9.0F, 20.5F, 9.0F)
            .a(var0, 3.5F, 15.0F, 20.0F, 15.0F)
            .a("hash");
         ClickGuiScreen.I_f var28 = new ClickGuiScreen.I_f().a(12.0F, 12.0F, 2.2F);

         for (int var30 = 0; var30 < 8; var30++) {
            double var11 = Math.toRadians(var30 * 45 + 22.5);
            float var34 = var30 % 2 == 0 ? 5.5F : 6.5F;
            float var35 = var30 % 2 == 0 ? 10.0F : 8.5F;
            var28.a(
               var0,
               12.0F + (float)Math.cos(var11) * var34,
               12.0F + (float)Math.sin(var11) * var34,
               12.0F + (float)Math.cos(var11) * var35,
               12.0F + (float)Math.sin(var11) * var35
            );
         }

         var28.a("burst");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 19.5F, 5.5F, 19.5F, 12.5F)
            .a(var0, 19.5F, 12.5F, 19.5F, 19.0F, 12.0F, 21.8F)
            .a(var0, 12.0F, 21.8F, 4.5F, 19.0F, 4.5F, 12.5F)
            .a(var0, 4.5F, 12.5F, 4.5F, 5.5F, 12.0F, 2.5F)
            .a(var0, 8.5F, 12.0F, 11.0F, 14.5F, 15.5F, 9.5F)
            .a("shield-check");
         new ClickGuiScreen.I_f()
            .a(var0, 18.5F, 7.5F, 18.5F, 6.0F)
            .a(16.0F, 6.0F, 2.5F, var0, 270.0F, 360.0F)
            .a(var0, 16.0F, 3.5F, 5.0F, 3.5F)
            .a(5.0F, 6.0F, 2.5F, var0, 180.0F, 270.0F)
            .a(var0, 2.5F, 6.0F, 2.5F, 18.0F)
            .a(5.0F, 18.0F, 2.5F, var0, 90.0F, 180.0F)
            .a(var0, 5.0F, 20.5F, 16.0F, 20.5F)
            .a(16.0F, 18.0F, 2.5F, var0, 0.0F, 90.0F)
            .a(var0, 18.5F, 18.0F, 18.5F, 16.5F)
            .a(var0, 9.0F, 12.0F, 21.5F, 12.0F)
            .a(var0, 17.5F, 8.0F, 21.5F, 12.0F, 17.5F, 16.0F)
            .a("window-exit");
         new ClickGuiScreen.I_f()
            .b(6.8F, 3.0F, 12.2F, 8.5F, 1.6F, var0)
            .b(7.6F, 8.5F, 11.4F, 17.5F, 1.3F, var0)
            .a(var0, 7.6F, 10.5F, 3.3F, 8.9F, 4.0F, 13.6F, 7.6F, 13.2F)
            .a(var0, 11.4F, 10.5F, 15.7F, 8.9F, 15.0F, 13.6F, 11.4F, 13.2F)
            .a(new float[]{16.0F, 15.8F, 22.4F, 18.4F, 19.5F, 19.3F, 18.6F, 22.2F})
            .a(1.4F, 16.0F, 15.8F, 22.4F, 18.4F, 19.5F, 19.3F, 18.6F, 22.2F, 16.0F, 15.8F)
            .a("totem-cursor");
         new ClickGuiScreen.I_f()
            .a(var0, 5.5F, 21.5F, 18.5F, 21.5F)
            .a(var0, 8.0F, 21.5F, 16.0F, 17.25F, 8.0F, 13.0F)
            .a(var0, 5.5F, 13.0F, 18.5F, 13.0F)
            .a(var0, 12.0F, 9.5F, 12.0F, 2.5F)
            .a(var0, 8.5F, 6.0F, 12.0F, 2.5F, 15.5F, 6.0F)
            .a("spring");
         new ClickGuiScreen.I_f()
            .a(4.0F, 15.0F, 1.9F)
            .a(20.0F, 15.0F, 1.9F)
            .a(var0, 4.0F, 15.0F, 12.0F, 20.0F, 20.0F, 15.0F)
            .a(var0, 19.0F, 7.0F, 5.5F, 7.0F)
            .a(var0, 9.0F, 3.5F, 5.5F, 7.0F, 9.0F, 10.5F)
            .a("rubber-band");
         new ClickGuiScreen.I_f()
            .a(9.0F, 4.5F, 2.5F, var0)
            .a(var0, 9.0F, 7.0F, 9.0F, 21.0F)
            .a(var0, 3.5F, 10.5F, 14.5F, 10.5F)
            .a(var0, 5.0F, 15.0F, 11.5F, 15.0F)
            .a(var0, 3.5F, 21.0F, 12.0F, 21.0F)
            .a(17.5F, 17.5F, 4.5F, var0)
            .a(var0, 14.3F, 20.7F, 20.7F, 14.3F)
            .a("armor-stand-off");
         new ClickGuiScreen.I_f()
            .b(3.0F, 10.5F, 21.0F, 21.5F, 2.2F, var0)
            .a(6.3F, 14.5F, 8.7F, 17.5F, 0.6F)
            .a(9.6F, 14.5F, 11.9F, 17.5F, 0.6F)
            .a(12.1F, 14.5F, 14.4F, 17.5F, 0.6F)
            .a(15.3F, 14.5F, 17.7F, 17.5F, 0.6F)
            .a(new float[]{12.0F, 1.0F, 13.1F, 3.7F, 16.0F, 4.8F, 13.1F, 5.9F, 12.0F, 8.6F, 10.9F, 5.9F, 8.0F, 4.8F, 10.9F, 3.7F})
            .a("anchor-block");
         new ClickGuiScreen.I_f()
            .b(3.0F, 3.0F, 21.0F, 21.0F, 2.5F, var0)
            .a(var0, 12.0F, 6.8F, 17.2F, 12.0F, 12.0F, 17.2F, 6.8F, 12.0F, 12.0F, 6.8F)
            .a(12.0F, 12.0F, 1.5F)
            .a("end-crystal");
         new ClickGuiScreen.I_f()
            .b(7.0F, 8.5F, 17.0F, 21.5F, 5.0F, var0)
            .a(var0, 12.0F, 8.5F, 12.0F, 13.0F)
            .a(var0, 12.0F, 2.5F, 12.0F, 4.5F)
            .a(var0, 6.0F, 3.5F, 7.4F, 5.4F)
            .a(var0, 18.0F, 3.5F, 16.6F, 5.4F)
            .a("mouse");
         new ClickGuiScreen.I_f()
            .a(5.5F, 17.0F, 19.0F, 12.5F, 9.5F)
            .a(17.0F, 19.0F, 11.5F, var0, 190.0F, 222.0F)
            .a(17.0F, 19.0F, 15.5F, 1.6F, 197.0F, 215.0F)
            .a("hand-swing");
         ClickGuiScreen.I_f var31 = new ClickGuiScreen.I_f().b(2.5F, 2.5F, 21.5F, 21.5F, 3.0F, var0);

         for (int var32 = 0; var32 < 3; var32++) {
            for (int var33 = 0; var33 < 3; var33++) {
               var31.a(6.0F + var33 * 4.4F, 6.0F + var32 * 4.4F, 9.2F + var33 * 4.4F, 9.2F + var32 * 4.4F, 0.8F);
            }
         }

         var31.a("slots");
         new ClickGuiScreen.I_f()
            .a(var0, 10.0F, 4.5F, 3.5F, 4.5F, 7.5F, 12.0F, 3.5F, 19.5F, 10.0F, 19.5F)
            .a(var0, 13.5F, 6.0F, 21.0F, 6.0F)
            .a(var0, 13.5F, 12.0F, 21.0F, 12.0F)
            .a(var0, 13.5F, 18.0F, 19.0F, 18.0F)
            .a("sigma-list");
         new ClickGuiScreen.I_f()
            .b(2.5F, 8.5F, 15.5F, 21.5F, 2.0F, var0)
            .a(1.6F, 6.83F, 8.5F, 6.83F, 21.5F)
            .a(1.6F, 11.17F, 8.5F, 11.17F, 21.5F)
            .a(1.6F, 2.5F, 12.83F, 15.5F, 12.83F)
            .a(1.6F, 2.5F, 17.17F, 15.5F, 17.17F)
            .a(new float[]{21.5F, 1.5F, 15.2F, 9.2F, 18.6F, 9.2F, 16.8F, 15.0F, 22.6F, 6.6F, 19.2F, 6.6F})
            .a(1.2F, 21.5F, 1.5F, 15.2F, 9.2F, 18.6F, 9.2F, 16.8F, 15.0F, 22.6F, 6.6F, 19.2F, 6.6F, 21.5F, 1.5F)
            .a("craft-bolt");
         new ClickGuiScreen.I_f()
            .a(var0, 4.5F, 3.8F, 17.0F, 3.8F, 17.0F, 16.3F)
            .a(var0, 2.5F, 19.5F, 13.4F, 8.6F)
            .a(new float[]{19.8F, 15.4F, 20.6F, 18.9F, 23.0F, 19.8F, 20.6F, 20.7F, 19.8F, 24.2F, 19.0F, 20.7F, 16.6F, 19.8F, 19.0F, 18.9F})
            .a("pickaxe-spark");
         new ClickGuiScreen.I_f()
            .a(var0, 2.0F, 9.0F, 5.5F, 9.0F, 5.5F, 14.5F, 9.0F, 14.5F, 9.0F, 20.5F, 15.0F, 20.5F, 15.0F, 14.5F, 18.5F, 14.5F, 18.5F, 9.0F, 22.0F, 9.0F)
            .a(var0, 12.0F, 2.5F, 12.0F, 11.0F)
            .a(var0, 9.0F, 8.0F, 12.0F, 11.0F, 15.0F, 8.0F)
            .a("pit");
         new ClickGuiScreen.I_f()
            .a(var0, 3.8F, 3.4F, 11.9F, 3.4F, 11.9F, 11.4F)
            .a(var0, 2.5F, 13.5F, 9.4F, 6.6F)
            .b(12.5F, 12.5F, 21.5F, 21.5F, 1.8F, var0)
            .a(17.0F, 17.0F, 2.2F, 1.6F, 0.0F, 300.0F)
            .a(17.0F, 17.0F, 0.8F)
            .a("debris");
         new ClickGuiScreen.I_f()
            .a(12.0F, 19.0F, 13.0F, var0, 212.6F, 327.4F)
            .a(12.0F, 5.0F, 13.0F, var0, 32.6F, 147.4F)
            .a(1.7F, 12.0F, 8.0F, 15.5F, 10.0F, 15.5F, 14.0F, 12.0F, 16.0F, 8.5F, 14.0F, 8.5F, 10.0F, 12.0F, 8.0F)
            .a(1.5F, 8.5F, 10.0F, 12.0F, 12.0F, 15.5F, 10.0F)
            .a(1.5F, 12.0F, 12.0F, 12.0F, 16.0F)
            .a("eye-cube");
         new ClickGuiScreen.I_f()
            .a(var0, 2.5F, 6.0F, 7.5F, 6.0F, 7.5F, 21.5F, 16.5F, 21.5F, 16.5F, 6.0F, 21.5F, 6.0F)
            .a(var0, 12.0F, 3.0F, 12.0F, 15.5F)
            .a(var0, 9.5F, 13.0F, 12.0F, 15.5F, 14.5F, 13.0F)
            .a("shaft");
         new ClickGuiScreen.I_f()
            .a(1.7F, 12.0F, 12.0F, 16.0F, 14.2F, 16.0F, 18.4F, 12.0F, 20.6F, 8.0F, 18.4F, 8.0F, 14.2F, 12.0F, 12.0F)
            .a(1.5F, 8.0F, 14.2F, 12.0F, 16.4F, 16.0F, 14.2F)
            .a(1.5F, 12.0F, 16.4F, 12.0F, 20.6F)
            .a(var0, 12.0F, 2.5F, 12.0F, 9.0F)
            .a(var0, 2.5F, 21.5F, 6.0F, 21.5F)
            .a(var0, 18.0F, 21.5F, 21.5F, 21.5F)
            .a(6.5F, 6.5F, 1.3F)
            .a(17.5F, 5.0F, 1.3F)
            .a(19.0F, 10.0F, 0.9F)
            .a("drop-beacon");
         new ClickGuiScreen.I_f()
            .a(4.0F, 19.5F, 1.7F)
            .a(var0, 4.0F, 17.5F, 8.5F, 1.5F, 17.5F, 13.0F)
            .a(var0, 17.8F, 9.0F, 17.5F, 13.0F, 13.6F, 12.0F)
            .a(18.0F, 19.2F, 2.6F, var0)
            .a("rtp-jump");
         new ClickGuiScreen.I_f()
            .a(1.4F, 2.5F, 14.5F, 16.5F, 14.5F)
            .a(1.4F, 9.5F, 7.5F, 9.5F, 21.5F)
            .a(1.4F, 4.5F, 9.5F, 14.5F, 19.5F)
            .a(1.4F, 4.5F, 19.5F, 14.5F, 9.5F)
            .a(1.4F, 5.5F, 14.5F, 6.7F, 11.7F, 9.5F, 10.5F, 12.3F, 11.7F, 13.5F, 14.5F, 12.3F, 17.3F, 9.5F, 18.5F, 6.7F, 17.3F, 5.5F, 14.5F)
            .a(19.0F, 8.2F, 2.5F)
            .b(19.0F, 2.0F, 16.7F, 7.4F, 21.3F, 7.4F, 0.4F)
            .a("web-drop");
         new ClickGuiScreen.I_f()
            .a(12.0F, 10.0F, 3.6F, var0)
            .a(var0, 5.5F, 20.5F, 12.0F, 12.5F, 18.5F, 20.5F)
            .a(var0, 2.5F, 7.0F, 2.5F, 2.5F, 7.0F, 2.5F)
            .a(var0, 17.0F, 2.5F, 21.5F, 2.5F, 21.5F, 7.0F)
            .a(var0, 2.5F, 17.0F, 2.5F, 21.5F, 7.0F, 21.5F)
            .a(var0, 17.0F, 21.5F, 21.5F, 21.5F, 21.5F, 17.0F)
            .a("head-clear");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 7.2F, 9.2F, 6.6F, 12.0F, 8.2F, 14.6F, 12.0F, 15.8F, 15.8F, 14.6F, 17.4F, 12.0F, 16.8F, 9.2F, 12.0F, 2.5F)
            .a(1.4F, 9.6F, 11.4F, 10.6F, 13.0F)
            .a(var0, 3.0F, 19.5F, 7.5F, 16.5F, 12.0F, 19.5F)
            .a(var0, 12.0F, 19.5F, 16.5F, 22.5F, 21.0F, 19.5F)
            .a("water-clear");
         new ClickGuiScreen.I_f()
            .a(new float[]{12.0F, 12.2F, 16.6F, 15.6F, 17.6F, 19.0F, 15.4F, 21.2F, 12.0F, 20.2F, 8.6F, 21.2F, 6.4F, 19.0F, 7.4F, 15.6F})
            .a(5.2F, 11.2F, 2.2F)
            .a(9.4F, 6.4F, 2.4F)
            .a(14.6F, 6.4F, 2.4F)
            .a(18.8F, 11.2F, 2.2F)
            .a("paw");
         new ClickGuiScreen.I_f()
            .a(var0, 7.5F, 3.5F, 16.5F, 3.5F)
            .a(var0, 7.5F, 3.5F, 3.5F, 20.5F, 7.5F, 19.0F, 12.0F, 20.8F, 16.5F, 19.0F, 20.5F, 20.5F, 16.5F, 3.5F)
            .a(var0, 12.0F, 7.5F, 12.0F, 17.0F)
            .a(12.0F, 5.6F, 1.6F)
            .a("cape");
         new ClickGuiScreen.I_f()
            .a(var0, 3.5F, 18.0F, 3.0F, 7.0F, 8.5F, 12.0F, 12.0F, 4.5F, 15.5F, 12.0F, 21.0F, 7.0F, 20.5F, 18.0F, 3.5F, 18.0F)
            .a(var0, 4.0F, 21.5F, 20.0F, 21.5F)
            .a(12.0F, 14.5F, 1.4F)
            .a("crown");
         new ClickGuiScreen.I_f()
            .b(4.0F, 3.0F, 20.0F, 21.0F, 2.5F, var0)
            .b(4.0F, 9.0F, 20.0F, 14.0F, 1.2F, var0)
            .a(7.0F, 10.6F, 10.2F, 12.4F, 0.5F)
            .a(13.8F, 10.6F, 17.0F, 12.4F, 0.5F)
            .a(var0, 9.0F, 17.5F, 15.0F, 17.5F)
            .a("skin-mask");
         new ClickGuiScreen.I_f()
            .a(4.0F, 12.0F, 9.5F, var0, 285.0F, 435.0F)
            .a(1.5F, 6.5F, 2.8F, 6.5F, 21.2F)
            .a(var0, 6.5F, 12.0F, 21.0F, 12.0F)
            .a(var0, 17.5F, 8.5F, 21.0F, 12.0F, 17.5F, 15.5F)
            .a(1.6F, 6.5F, 12.0F, 4.0F, 9.5F)
            .a(1.6F, 6.5F, 12.0F, 4.0F, 14.5F)
            .a("bow");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 11.0F, 21.0F, 11.0F, 19.0F, 17.5F, 5.0F, 17.5F, 3.0F, 11.0F)
            .a(8.0F, 20.0F, 1.8F)
            .a(16.0F, 20.0F, 1.8F)
            .b(8.0F, 3.5F, 16.0F, 9.5F, 1.0F, var0)
            .a(1.4F, 10.5F, 6.5F, 13.5F, 6.5F)
            .a("tnt-cart");
         new ClickGuiScreen.I_f()
            .a(var0, 4.0F, 4.0F, 14.0F, 14.0F)
            .a(var0, 3.5F, 11.5F, 7.5F, 6.0F, 12.0F, 3.5F)
            .a(1.4F, 3.5F, 11.5F, 12.0F, 3.5F)
            .a(var0, 11.0F, 15.0F, 21.0F, 15.0F, 19.5F, 19.0F, 12.5F, 19.0F, 11.0F, 15.0F)
            .a(14.0F, 21.0F, 1.3F)
            .a(18.0F, 21.0F, 1.3F)
            .a("xbow-cart");
         new ClickGuiScreen.I_f()
            .b(3.0F, 3.0F, 21.0F, 21.0F, 2.5F, var0)
            .a(1.5F, 9.0F, 3.0F, 9.0F, 21.0F)
            .a(1.5F, 15.0F, 3.0F, 15.0F, 21.0F)
            .a(1.5F, 3.0F, 9.0F, 21.0F, 9.0F)
            .a(1.5F, 3.0F, 15.0F, 21.0F, 15.0F)
            .a(12.0F, 12.0F, 2.4F)
            .a("spawner-grid");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 3.5F, 21.0F, 3.5F)
            .a(var0, 3.0F, 20.5F, 21.0F, 20.5F)
            .a(var0, 4.5F, 3.5F, 4.5F, 20.5F)
            .a(var0, 9.5F, 3.5F, 9.5F, 20.5F)
            .a(var0, 14.5F, 3.5F, 14.5F, 20.5F)
            .a(var0, 19.5F, 3.5F, 19.5F, 20.5F)
            .a(1.6F, 3.0F, 12.0F, 21.0F, 12.0F)
            .a("cage");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 21.0F, 12.5F, 11.5F)
            .b(19.5F, 4.5F, 12.0F, 7.5F, 16.5F, 12.0F, 0.8F)
            .a(var0, 14.5F, 14.5F, 16.5F, 16.5F)
            .a(18.6F, 18.6F, 2.8F)
            .a("spear-tap");
         new ClickGuiScreen.I_f()
            .a(var0, 4.0F, 21.5F, 20.0F, 21.5F)
            .a(var0, 9.0F, 21.5F, 9.0F, 10.0F)
            .b(9.0F, 3.5F, 5.8F, 10.5F, 12.2F, 10.5F, 0.8F)
            .a(var0, 17.0F, 3.0F, 17.0F, 11.0F)
            .a(var0, 14.2F, 8.6F, 17.0F, 11.6F, 19.8F, 8.6F)
            .a("spear-up");
         new ClickGuiScreen.I_f()
            .b(3.0F, 3.0F, 21.0F, 9.5F, 1.8F, var0)
            .a(var0, 6.5F, 6.25F, 17.5F, 6.25F)
            .b(8.0F, 12.5F, 16.0F, 20.5F, 1.6F, var0)
            .a(var0, 3.5F, 21.0F, 20.5F, 1.8F)
            .a("tag-hidden");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 6.0F, 21.0F, 6.0F, 21.0F, 18.0F, 3.0F, 18.0F, 3.0F, 6.0F)
            .a(8.2F, 12.0F, 2.8F)
            .a(var0, 13.5F, 10.0F, 17.8F, 10.0F)
            .a(var0, 13.5F, 14.0F, 16.5F, 14.0F)
            .a("badge-star");
         new ClickGuiScreen.I_f()
            .a(var0, 3.5F, 7.0F, 3.5F, 17.0F)
            .a(var0, 3.5F, 12.0F, 17.0F, 12.0F)
            .b(21.5F, 12.0F, 16.0F, 8.0F, 16.0F, 16.0F, 0.8F)
            .a(1.4F, 7.5F, 15.5F, 7.5F, 17.5F)
            .a(1.4F, 12.0F, 15.5F, 12.0F, 17.5F)
            .a("reach-arrow");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 20.0F, 5.5F, 20.0F, 11.5F, 12.0F, 21.5F, 4.0F, 11.5F, 4.0F, 5.5F, 12.0F, 2.5F)
            .a(1.6F, 12.0F, 2.5F, 10.3F, 8.5F, 13.6F, 11.5F, 11.2F, 16.5F, 12.0F, 21.5F)
            .a("shield-crack");
         new ClickGuiScreen.I_f()
            .a(1.6F, 3.0F, 3.0F, 21.0F, 3.0F)
            .a(1.6F, 3.0F, 3.0F, 3.0F, 21.0F)
            .a(1.6F, 3.0F, 3.0F, 10.5F, 10.5F)
            .a(1.5F, 9.0F, 3.0F, 7.3F, 7.3F, 3.0F, 9.0F)
            .a(1.5F, 15.5F, 3.0F, 11.8F, 11.8F, 3.0F, 15.5F)
            .a(var0, 10.5F, 10.5F, 20.5F, 20.5F)
            .a(var0, 20.5F, 14.0F, 20.5F, 20.5F, 14.0F, 20.5F)
            .a("web-slash");
         new ClickGuiScreen.I_f()
            .a(6.0F, 5.5F, 2.2F, var0)
            .a(var0, 6.0F, 8.5F, 6.0F, 15.5F)
            .a(var0, 3.0F, 21.5F, 6.0F, 15.5F, 9.0F, 21.5F)
            .a(var0, 3.0F, 11.5F, 9.0F, 11.5F)
            .a(var0, 12.5F, 8.0F, 21.0F, 8.0F)
            .a(var0, 18.0F, 5.0F, 21.0F, 8.0F, 18.0F, 11.0F)
            .a(var0, 12.5F, 15.0F, 19.0F, 15.0F)
            .a(var0, 16.5F, 12.5F, 19.0F, 15.0F, 16.5F, 17.5F)
            .a("knock-push");
         new ClickGuiScreen.I_f()
            .a(8.5F, 12.0F, 5.5F, var0)
            .a(8.5F, 12.0F, 2.4F, var0, 20.0F, 290.0F)
            .a(var0, 16.5F, 7.5F, 21.5F, 7.5F)
            .a(var0, 17.5F, 12.0F, 21.5F, 12.0F)
            .a(var0, 16.5F, 16.5F, 21.5F, 16.5F)
            .a("wind-orb");
         new ClickGuiScreen.I_f()
            .a(12.0F, 12.0F, 9.4F, var0)
            .a(var0, 2.6F, 12.0F, 21.4F, 12.0F)
            .a(var0, 12.0F, 2.6F, 4.5F, 12.0F, 12.0F, 21.4F)
            .a(var0, 12.0F, 2.6F, 19.5F, 12.0F, 12.0F, 21.4F)
            .a(12.0F, 12.0F, 1.1F)
            .a("ip-globe");
         new ClickGuiScreen.I_f()
            .b(6.0F, 10.5F, 16.5F, 21.5F, 3.2F, var0)
            .a(var0, 7.9F, 11.0F, 7.9F, 5.6F)
            .a(var0, 10.6F, 11.0F, 10.6F, 3.5F)
            .a(var0, 13.3F, 11.0F, 13.3F, 4.0F)
            .a(var0, 15.9F, 11.0F, 15.9F, 6.6F)
            .a(var0, 6.0F, 15.5F, 3.0F, 11.8F)
            .a(1.4F, 19.6F, 9.2F, 22.0F, 7.6F)
            .a(1.4F, 19.9F, 13.6F, 22.5F, 13.6F)
            .a(1.4F, 19.6F, 18.0F, 22.0F, 19.6F)
            .a(20.2F, 3.6F, 1.1F)
            .a("hand-glow");
         new ClickGuiScreen.I_f()
            .a(var0, 3.0F, 8.5F, 3.0F, 21.5F)
            .a(var0, 3.0F, 17.5F, 21.0F, 17.5F)
            .a(var0, 21.0F, 14.0F, 21.0F, 21.5F)
            .a(var0, 3.0F, 14.0F, 21.0F, 14.0F)
            .a(5.2F, 10.4F, 9.6F, 13.0F, 1.1F)
            .a(16.0F, 6.3F, 3.6F, var0, 40.0F, 320.0F)
            .b(20.1F, 5.3F, 17.1F, 4.7F, 20.0F, 2.3F, 0.4F)
            .a("bed-refresh");
         new ClickGuiScreen.I_f()
            .a(12.0F, 6.6F, 2.6F)
            .b(12.0F, 1.2F, 9.6F, 5.7F, 14.4F, 5.7F, 0.4F)
            .a(var0, 4.5F, 11.5F, 19.5F, 11.5F)
            .a(var0, 5.8F, 11.5F, 7.6F, 21.5F, 16.4F, 21.5F, 18.2F, 11.5F)
            .a(1.4F, 7.6F, 16.2F, 12.0F, 13.6F, 16.4F, 16.2F)
            .a("drop-drain");
         new ClickGuiScreen.I_f()
            .a(var0, 12.0F, 2.5F, 20.0F, 5.5F, 20.0F, 11.5F, 12.0F, 21.5F, 4.0F, 11.5F, 4.0F, 5.5F, 12.0F, 2.5F)
            .a(var0, 5.5F, 11.0F, 16.0F, 11.0F)
            .a(var0, 13.0F, 8.0F, 16.5F, 11.0F, 13.0F, 14.0F)
            .a(12.0F, 11.0F, 1.3F)
            .a("proxy-shield");
         new ClickGuiScreen.I_f()
            .b(2.5F, 4.5F, 21.5F, 17.0F, 2.2F, var0)
            .a(var0, 8.0F, 21.0F, 16.0F, 21.0F)
            .a(var0, 12.0F, 17.0F, 12.0F, 21.0F)
            .b(9.5F, 7.8F, 9.5F, 13.8F, 15.0F, 10.8F, 0.5F)
            .a(18.2F, 7.6F, 1.3F)
            .a("live");
         new ClickGuiScreen.I_f()
            .b(2.5F, 2.5F, 21.5F, 21.5F, 3.0F, var0)
            .a(6.5F, 7.0F, 10.5F, 11.0F, 0.6F)
            .a(13.5F, 7.0F, 17.5F, 11.0F, 0.6F)
            .a(10.5F, 11.0F, 13.5F, 15.0F, 0.4F)
            .a(8.5F, 13.0F, 15.5F, 16.0F, 0.4F)
            .a(8.5F, 13.0F, 10.5F, 18.0F, 0.4F)
            .a(13.5F, 13.0F, 15.5F, 18.0F, 0.4F)
            .a("creeper");
         new ClickGuiScreen.I_f()
            .a(1.8F, 12.0F, 20.0F, 4.5F, 6.0F)
            .a(1.8F, 12.0F, 20.0F, 12.0F, 4.0F)
            .a(1.8F, 12.0F, 20.0F, 19.5F, 6.0F)
            .a(4.5F, 6.0F, 2.3F)
            .a(12.0F, 4.0F, 2.3F)
            .a(19.5F, 6.0F, 2.3F)
            .a(12.0F, 20.0F, 2.0F)
            .a("tracers");
         new ClickGuiScreen.I_f()
            .a(10.5F, 2.5F, 13.5F, 5.5F, 0.5F)
            .a(10.5F, 6.5F, 13.5F, 9.5F, 0.5F)
            .a(10.5F, 14.5F, 13.5F, 17.5F, 0.5F)
            .a(10.5F, 18.5F, 13.5F, 21.5F, 0.5F)
            .a(2.5F, 10.5F, 5.5F, 13.5F, 0.5F)
            .a(6.5F, 10.5F, 9.5F, 13.5F, 0.5F)
            .a(14.5F, 10.5F, 17.5F, 13.5F, 0.5F)
            .a(18.5F, 10.5F, 21.5F, 13.5F, 0.5F)
            .a(10.75F, 10.75F, 13.25F, 13.25F, 0.5F)
            .a("pixel-cross");
         new ClickGuiScreen.I_f()
            .a(4.0F, 12.0F, 2.6F, var0)
            .b(9.0F, 5.5F, 17.0F, 18.5F, 2.0F, var0)
            .a(11.2F, 12.0F, 0.95F)
            .a(13.0F, 12.0F, 0.95F)
            .a(14.8F, 12.0F, 0.95F)
            .a(20.5F, 12.0F, 2.0F)
            .a("cam-through");
         new ClickGuiScreen.I_f().b(2.5F, 6.0F, 15.5F, 18.0F, 2.5F, var0).a(var0, 15.5F, 10.5F, 21.5F, 7.0F, 21.5F, 17.0F, 15.5F, 13.5F).a("video");
         new ClickGuiScreen.I_f().b(7.5F, 4.5F, 7.5F, 19.5F, 19.5F, 12.0F, 1.6F).a("play");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 9.0F, var0, 225.0F, 520.0F).a(var0, 3.0F, 3.5F, 3.0F, 8.5F, 8.0F, 8.5F).a(12.0F, 12.0F, 3.4F).a("macro-loop");
         new ClickGuiScreen.I_f().a(12.0F, 12.0F, 6.5F).a("record");
         new ClickGuiScreen.I_f().a(6.0F, 6.0F, 18.0F, 18.0F, 2.2F).a("stop");
         new ClickGuiScreen.I_f().a(5.5F, 4.5F, 10.0F, 19.5F, 1.4F).a(14.0F, 4.5F, 18.5F, 19.5F, 1.4F).a("pause");
         new ClickGuiScreen.I_f().b(4.5F, 5.0F, 4.5F, 19.0F, 15.5F, 12.0F, 1.4F).a(16.5F, 5.0F, 19.5F, 19.0F, 1.2F).a("skip-forward");
         new ClickGuiScreen.I_f().b(19.5F, 5.0F, 19.5F, 19.0F, 8.5F, 12.0F, 1.4F).a(4.5F, 5.0F, 7.5F, 19.0F, 1.2F).a("skip-back");
      }

      return f_bK;
   }

   private void P() {
      String var1 = this.f_bm.trim();
      if (!var1.isEmpty()) {
         com.duelsenjoyer.client.util.FriendsManager.a().b(var1);
         this.f_bm = "";
         com.duelsenjoyer.client.ConfigManager.b();
         a("on");
      }
   }

   private void Q() {
      String var1 = this.f_bl.trim();
      if (var1.isEmpty()) {
         this.f_bn = com.duelsenjoyer.client.Lang.a("Type a name first.");
         a("off", 0.75F, 0.9F);
      } else if (!com.duelsenjoyer.client.ProfileManager.b(var1) || var1.equalsIgnoreCase(this.f_fS) && Util.getMillis() - this.f_fT < 6000L) {
         if (com.duelsenjoyer.client.ProfileManager.c(var1)) {
            this.f_fS = null;
            this.f_bn = com.duelsenjoyer.client.Lang.a("Saved \"%s\"  ·  load it when you need it", var1);
            a("on");
         } else {
            this.f_bn = com.duelsenjoyer.client.Lang.a("Could not save the config.");
            a("off", 0.75F, 0.9F);
         }
      } else {
         this.f_fS = var1;
         this.f_fT = Util.getMillis();
         this.f_bn = com.duelsenjoyer.client.Lang.a("\"%s\" already exists  ·  save again to overwrite it", var1);
         a("tab", 0.9F, 0.9F);
      }

      this.f_bo = Util.getMillis();
   }

   private void l(String var1) {
      boolean var2 = com.duelsenjoyer.client.ProfileManager.d(var1);
      this.f_bn = var2
         ? com.duelsenjoyer.client.Lang.a("Updated \"%s\" with your current settings.", var1)
         : com.duelsenjoyer.client.Lang.a("Could not update the config.");
      if (var2) {
         this.f_br = var1;
         this.f_bs = Util.getMillis();
      }

      a(var2 ? "on" : "off", var2 ? 1.1F : 0.75F, var2 ? 1.0F : 0.9F);
      this.f_bo = Util.getMillis();
   }

   private void m(String var1) {
      boolean var2 = com.duelsenjoyer.client.ProfileManager.e(var1);
      this.f_bn = var2 ? com.duelsenjoyer.client.Lang.a("Loaded \"%s\".", var1) : com.duelsenjoyer.client.Lang.a("Could not load the config.");
      a(var2 ? "on" : "off");
      this.f_bo = Util.getMillis();
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5, int var6, float var7) {
      d();

      try {
         this.b(var1, var2, var3, var4, var5, var6, var7);
      } finally {
         c(var1);
      }
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = Math.max(1, Math.round(var4 * this.f_J));
      int var9 = Math.round(var2 * this.f_J);
      int var10 = Math.round(var3 * this.f_J);
      if (!(var7 <= 0.0F)) {
         Matrix3x2fStack var11 = var1.pose();
         var11.pushMatrix();
         var11.scale(1.0F / this.f_J, 1.0F / this.f_J);

         for (int var12 = -var8; var12 < var8; var12++) {
            double var13 = var12 + 0.5;
            double var15 = 1.0 - var13 * var13 / (var8 * var8);
            if (!(var15 <= 0.0)) {
               int var17 = (int)Math.round(Math.sqrt(var15) * var8);
               float var18 = (float)(var12 + var8) / (var8 * 2);
               a(var1, var9 - var17, var10 + var12, var9 + var17, var10 + var12 + 1, d(b(var5, var6, var18), var7));
            }
         }

         var11.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = this.f_J;
      int var8 = Math.max(1, Math.round(var4 * var7));
      int var9 = Math.max(1, Math.round(var5 * var7));
      if (var6 >>> 24 != 0 && var9 < var8) {
         int var10 = Math.round(var2 * var7);
         int var11 = Math.round(var3 * var7);
         int var12 = var8 * 2;
         Matrix3x2fStack var13 = var1.pose();
         var13.pushMatrix();
         var13.scale(1.0F / var7, 1.0F / var7);
         e(var1).blit(RenderPipelines.GUI_TEXTURED, a(var8, var9), var10 - var8, var11 - var8, 0.0F, 0.0F, var12, var12, var12, var12, var12, var12, var6);
         var13.popMatrix();
      }
   }

   static Identifier a(int var0, int var1) {
      return f_fU.computeIfAbsent(var0 * 4096 + var1, var2 -> a("ring_" + var0 + "_" + var1, d(var0, var1)));
   }

   private void a(GuiGraphicsExtractor var1, int var2, float var3, int var4, float var5, float var6) {
      if (var4 > var2 && var6 > 0.0F) {
         float var7 = this.f_J;
         int var8 = Math.round(var2 * var7);
         int var9 = Math.round(var4 * var7);
         int var10 = Math.round(var3 * var7);
         int var11 = Math.round(var5 * var7);
         if (var11 <= var10) {
            return;
         }

         int var12 = Math.max(1, Math.min((var11 - var10) / 2, Math.min(Math.round(3.0F * var7), (var9 - var8) / 2)));
         float var13 = Math.max(1, var9 - var8);
         Matrix3x2fStack var14 = var1.pose();
         var14.pushMatrix();
         var14.scale(1.0F / var7, 1.0F / var7);
         int var15 = var8 + var12;
         int var16 = var9 - var12;
         int var17 = var15;

         for (int var18 = 1; var18 <= 6 && var17 < var16; var18++) {
            int var19 = Math.min(var16, var8 + Math.round(var13 * var18 / 6.0F));
            if (var19 > var17) {
               this.b(var1, var17, var10, var19, var11, c(k((var17 - var8) / var13), var6), c(k((var19 - var8) / var13), var6));
               var17 = var19;
            }
         }

         Identifier var22 = f(var12);
         int var23 = var12 * 2;
         int var20 = c(k(var12 / 2.0F / var13), var6);
         int var21 = c(k(1.0F - var12 / 2.0F / var13), var6);
         if (var11 - var12 > var10 + var12) {
            a(var1, var8, var10 + var12, var15, var11 - var12, var20);
            a(var1, var16, var10 + var12, var9, var11 - var12, var21);
         }

         this.a(var1, true, var22, var8, var10, 0, 0, var12, var23, var20);
         this.a(var1, true, var22, var8, var11 - var12, 0, var12, var12, var23, var20);
         this.a(var1, true, var22, var9 - var12, var10, var12, 0, var12, var23, var21);
         this.a(var1, true, var22, var9 - var12, var11 - var12, var12, var12, var12, var23, var21);
         var14.popMatrix();
      }
   }

   private static int k(float var0) {
      return 0xFF000000 | Color.HSBtoRGB(Math.max(0.0F, Math.min(0.999F, var0)), 0.82F, 1.0F) & 16777215;
   }

   private void a(com.duelsenjoyer.client.setting.CollectionSetting<?, ?> var1) {
      a("tab", 1.12F, 0.95F);
      this.ac();
      this.f_bi = this.f_w;
      this.f_y = var1;
      this.f_z = "";
      this.f_F = null;
      this.Z();
   }

   private void R() {
      a("tab", 0.9F, 0.95F);
      this.f_y = null;
      this.f_z = "";
      this.f_cU = null;
      if (this.f_A != null) {
         this.f_v = this.f_bi;
         this.f_w = this.f_bi;
      } else {
         this.Z();
      }
   }

   private List<Object> S() {
      com.duelsenjoyer.client.setting.CollectionSetting var1 = this.f_y;
      ArrayList var2 = new ArrayList();
      String var3 = this.f_z.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      boolean var4 = var1 instanceof ClickGuiScreen.I_l;
      if (var4) {
         var2.addAll((Collection)var1.get());
      }

      if (var4 || !var3.isEmpty()) {
         int var5 = 0;

         for (Object var7 : var1.a()) {
            if (!(var1.get() instanceof Collection var9 && var9.contains(var7))) {
               String var10 = var1.a(var7);
               if (var3.isEmpty() || var10.contains(var3)) {
                  var2.add(new ClickGuiScreen.I_q(var7));
                  if (!var4) {
                     if (++var5 >= 6) {
                        break;
                     }
                  }
               }
            }
         }
      }

      if (!var4) {
         var2.addAll((Collection)var1.get());
      }

      return var2;
   }

   private void n(GuiGraphicsExtractor var1, int var2, int var3, long var4, float var6) {
      com.duelsenjoyer.client.setting.CollectionSetting var7 = this.f_y;
      int var8 = this.l() - 38;
      int var9 = this.j();
      int var10 = this.k();
      boolean var11 = a(var2, var3, var9, var8 + 12, var9 + 22, var8 + 34);
      float var12 = this.a((Object)"listback", var11);
      this.a(
         var1,
         var9,
         var8 + 12,
         var9 + 22,
         var8 + 34,
         g(7.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var12), 0.08F + 0.18F * var12), var6),
         c(d(-1, 0.03F + 0.08F * var12), var6)
      );
      this.d(var1, var9, var8 + 12, var9 + 22, var8 + 34, g(7.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var12), 0.08F + 0.3F * var12), var6));
      this.a(var1, "back", var9 + 5 - 1.5F * var12, var8 + 17, 12.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var12), var6));
      this.a(var9, var8 + 12, var9 + 22, var8 + 34, g(7.0F), var1x -> this.R());
      boolean var13 = var7 == com.duelsenjoyer.client.util.FriendsManager.a().f_a;
      boolean var14 = var7 instanceof ClickGuiScreen.I_l;
      this.c(var1, com.duelsenjoyer.client.Lang.a(var13 ? "Friends" : var7.title), var9 + 30, var8 + 14, c(f_i, var6));
      this.a(
         var1, var14 ? this.a("%d to choose from", var7.a().size()) : this.a("%d entries", ((Collection)var7.get()).size()), var9 + 30, var8 + 26, c(f_k, var6)
      );
      boolean var15 = var7 instanceof com.duelsenjoyer.client.setting.ItemListSetting || var7 instanceof com.duelsenjoyer.client.setting.BlockListSetting || var14;
      int var16 = var15 ? var10 - 58 : var10;
      int var17 = var10 - 200;
      boolean var18 = this.c((Object)"list");
      float var19 = this.a(var1, "list", var17, var8 + 12, var16, var8 + 34, g(9.0F), a(var2, var3, var17, var8 + 12, var16, var8 + 34), var18, var6);
      this.a(
         var1,
         "list",
         this.g(this.f_z, var16 - var17 - 18),
         this.g(com.duelsenjoyer.client.Lang.a(var13 ? "Type a name…" : (var14 ? "Type to search…" : "Type to add…")), var16 - var17 - 16),
         var17 + 8,
         var8 + 19,
         var19,
         c(f_i, var6),
         c(f_l, var6),
         var6
      );
      this.c(var17, var8 + 12, var16, var8 + 34, var1x -> this.d((Object)"list"));
      if (var15) {
         boolean var20 = a(var2, var3, var10 - 52, var8 + 12, var10, var8 + 34);
         float var21 = this.a((Object)"listhand", var20);
         this.a(var1, var10 - 52, var8 + 12, var10, var8 + 34, com.duelsenjoyer.client.Lang.a("Hand"), var21, var6);
         this.a(var10 - 52, var8 + 12, var10, var8 + 34, g(9.0F), var1x -> this.U());
         if (var20) {
            this.f_I = com.duelsenjoyer.client.Lang.a("Adds the item in your hand.");
         }
      }

      List var38 = this.S();
      this.f_w = Math.max(0.0F, Math.min(this.f_w, this.w(var38.size() * 24)));
      this.E();
      int var39 = this.l();
      int var22 = this.m();
      e(var1).enableScissor(var9 - 2, var39, var10 + 2, var22);
      int var23 = var39 - Math.round(this.f_v);
      int var24 = 0;

      for (Object var26 : var38) {
         if (var23 + 24 >= var39 && var23 <= var22) {
            float var27 = var6 * this.a(var1, var24++, var4);
            int var28 = var23 + 24 - 4;
            boolean var29 = a(var2, var3, var9, var23, var10, var28) && var3 >= var39 && var3 < var22;
            boolean var30 = var26 instanceof ClickGuiScreen.I_q;
            Object var31 = var30 ? ((ClickGuiScreen.I_q)var26).a : var26;
            float var32 = this.a(new ClickGuiScreen.I_g("lrow", var31), var29);
            if (var30) {
               this.c(var1, var9, var23, var10, var28, g(7.0F), c(d(f_b, 0.1F + 0.1F * var32), var27), c(d(f_m, 0.03F + 0.04F * var32), var27));
            } else {
               this.a(var1, var9, var23, var10, var28, g(7.0F), c(d(-1, 0.045F + 0.04F * var32), var27), c(d(-1, 0.02F + 0.03F * var32), var27));
            }

            this.d(var1, var9, var23, var10, var28, g(7.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var32), 0.05F + 0.12F * var32), var27));
            int var33 = var9 + 10;
            ItemStack var34 = this.i(var31);
            if (var34 != null) {
               e(var1).item(var34, var9 + 6, var23 + 2);
               var33 = var9 + 26;
            }

            String var35 = var7.a(var31);
            if (var35.startsWith("minecraft:")) {
               var35 = var35.substring(10);
            }

            this.a(var1, this.b(var35, var10 - var33 - 30), var33 + Math.round(1.5F * var32), var23 + 6, c(var30 ? j(f_b) : f_i, var27));
            if (var30) {
               this.a(var1, var14 ? "chevron-right" : "plus", var10 - 16 + 1.5F * var32, var23 + 5, 10.0F, c(j(f_b), var27));
               var1.pose().popMatrix();
               this.b(var9, var23, var10, var28, var9, var23, var10, var28, g(7.0F), var4x -> {
                  if (var7.b(var31)) {
                     a("on");
                     if (var14) {
                        this.R();
                     }
                  }

                  this.f_z = "";
               });
            } else if (var14) {
               this.b(var1, com.duelsenjoyer.client.Lang.a("selected"), var10 - 10, var23 + 6, c(j(f_b), var27));
               var1.pose().popMatrix();
            } else {
               boolean var36 = a(var2, var3, var10 - 24, var23, var10, var28);
               float var37 = this.a(new ClickGuiScreen.I_g("ldel", var31), var36);
               if (var37 > 0.01F) {
                  this.b(var1, var10 - 11, var23 + 10.0F, 7.5F, c(d(-45730, 0.18F * var37), var27));
               }

               this.a(var1, "close", var10 - 15, var23 + 6, 8.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_l, -30059, var37), var27));
               var1.pose().popMatrix();
               this.b(var10 - 24, var23, var10, var28, var10 - 18.5F, var23 + 2.5F, var10 - 3.5F, var23 + 17.5F, 7.5F, var2x -> {
                  var7.c(var31);
                  a("off", 0.85F, 1.0F);
               });
            }
         }

         var23 += 24;
      }

      if (var38.isEmpty()) {
         this.a(var1, var14 ? "search" : "plus", com.duelsenjoyer.client.Lang.a("Empty."), var4, var6);
      }

      e(var1).disableScissor();
      this.a(var1, var38.size() * 24, var6);
      this.b(var1, var38.size() * 24, var6);
   }

   private ItemStack i(Object var1) {
      if (var1 instanceof Item var2) {
         return new ItemStack(var2);
      } else {
         return var1 instanceof Block var3 ? new ItemStack(var3) : null;
      }
   }

   private void T() {
      com.duelsenjoyer.client.setting.CollectionSetting var1 = this.f_y;
      String var2 = this.f_z.trim();
      if (!var2.isEmpty()) {
         Object var3 = var1.a(var2);
         if (var3 == null) {
            for (Object var5 : this.S()) {
               if (var5 instanceof ClickGuiScreen.I_q var6) {
                  var3 = var6.a;
                  break;
               }
            }
         }

         if (var3 != null && var1.b(var3)) {
            this.f_z = "";
            if (var1 instanceof ClickGuiScreen.I_l) {
               this.R();
            }
         }
      }
   }

   private void U() {
      Item var1 = this.ad();
      if (var1 != null) {
         com.duelsenjoyer.client.setting.CollectionSetting var2 = this.f_y;
         if (var2 instanceof ClickGuiScreen.I_l var3) {
            Object var4 = var1;
            if (var3.a().size() > 0 && var3.a().get(0) instanceof Block) {
               Block var5;
               if (var1 instanceof BlockItem var6) {
                  var5 = var6.getBlock();
               } else {
                  var5 = null;
               }

               var4 = var5;
            }

            if (var4 != null && var3.b(var4)) {
               this.R();
            }
         } else if (var2 instanceof com.duelsenjoyer.client.setting.ItemListSetting var7) {
            if (var7.f_a == null || var7.f_a.test(var1)) {
               ((com.duelsenjoyer.client.setting.CollectionSetting<Item, List<Item>>)var7).b(var1);
            }
         } else if (var2 instanceof com.duelsenjoyer.client.setting.BlockListSetting var8 && var1 instanceof BlockItem var9) {
            Block var10 = var9.getBlock();
            if (var8.f_a == null || var8.f_a.test(var10)) {
               var8.b(var10);
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Object var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      if (!(var2 instanceof com.duelsenjoyer.client.setting.SettingGroup)) {
         int var11 = var4 + 24 - 4;
         boolean var12 = a(var6, var7, var3, var4, var5, var11) && var7 >= this.l() && var7 < this.m();
         float var13 = this.a(new ClickGuiScreen.I_g("row", var2), var12, 18.0F, 8.0F);
         if (var13 > 0.01F) {
            this.c(var1, var3, var4, var5, var11, g(7.0F), c(d(-1, 0.05F * var13), var10), c(d(-1, 0.015F * var13), var10));
         }

         int var14 = var4 + 6;
         int var15 = var5 - Math.min(170, (var5 - var3) * 55 / 100);
         int var16 = var5 - 10;
         com.duelsenjoyer.client.module.Module var17 = this.f_A;
         if (var2 instanceof String var18) {
            switch (var18) {
               case "bind":
                  this.c(
                     var1,
                     var17 instanceof com.duelsenjoyer.client.module.utility.DuelsGui ? com.duelsenjoyer.client.Lang.a("Open menu") : com.duelsenjoyer.client.Lang.a("Keybind"),
                     var3 + 10,
                     var14,
                     c(f_i, var10)
                  );
                  this.a(var1, var17, var17.keybind, var16, var4 + 3, var12, var10);
                  if (var12) {
                     this.f_I = com.duelsenjoyer.client.Lang.a(
                        var17 instanceof com.duelsenjoyer.client.module.utility.DuelsGui
                           ? "Click, then press a key or mouse button  ·  Esc = Right Shift"
                           : "Click, then press a key or mouse button  ·  Esc removes the keybind"
                     );
                  }
                  break;
               case "release":
                  this.c(var1, com.duelsenjoyer.client.Lang.a("Bind Mode"), var3 + 10, var14, c(f_i, var10));
                  int var20 = this.a(var1, var17, var16, var4 + 2, var10);
                  this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var4x -> {
                     boolean var5x;
                     if (this.f_aF >= var20 && this.f_aF <= var16) {
                        var5x = this.f_aF >= (var20 + var16) / 2.0;
                     } else {
                        var5x = !var17.toggleOnBindRelease;
                     }

                     if (var5x != var17.toggleOnBindRelease) {
                        var17.toggleOnBindRelease = var5x;
                        a("tab");
                     }
                  });
                  if (var12) {
                     this.f_I = com.duelsenjoyer.client.Lang.a("Toggle = press the key to turn it on / off. Hold = only on while you hold the key.");
                  }
                  break;
               case "tsound":
                  this.c(var1, com.duelsenjoyer.client.Lang.a("Toggle Sound"), var3 + 10, var14, c(f_i, var10));
                  this.a(var1, new ClickGuiScreen.I_g("tsound", var17), var17.toggleSound, var16 - 24, var4 + 4, var8, var10);
                  this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var1x -> {
                     if (var1x <= 1) {
                        var17.toggleSound = var1x == 0 ? !var17.toggleSound : true;
                        b(var17.toggleSound);
                     }
                  });
                  if (var12) {
                     this.f_I = com.duelsenjoyer.client.Lang.a("Plays a sound when you turn this module on or off with its keybind or a command.");
                  }
            }
         } else {
            com.duelsenjoyer.client.setting.Setting var25 = (com.duelsenjoyer.client.setting.Setting)var2;
            if (var12) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var25.description);
            }

            int var26 = var25 instanceof com.duelsenjoyer.client.setting.BoolSetting var27 && a(var27) == null ? var16 - 24 : var15;
            this.c(var1, this.c(com.duelsenjoyer.client.Lang.a(var25.title), var26 - var3 - 20), var3 + 10, var14, c(f_i, var10));
            if (var25 instanceof com.duelsenjoyer.client.setting.BoolSetting var28) {
               String var21 = a(var28);
               if (var21 != null) {
                  this.a(var1, var28, var21, var15, var4 + 3, var16, var11 - 3, var12, var10);
                  if (var12) {
                     this.f_I = com.duelsenjoyer.client.Lang.a(var25.description);
                  }

                  this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var1x -> {
                     if (var1x == 0) {
                        var28.set(true);
                        a("open");
                     }
                  });
               } else {
                  this.a(var1, var25, var28.get(), var16 - 24, var4 + 4, var8, var10);
                  this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var2x -> {
                     if (var2x == 0) {
                        var28.set(!var28.get());
                        b(var28.get().booleanValue());
                     } else if (var2x == 1) {
                        var25.reset();
                        a("off", 0.85F, 0.9F);
                     }
                  });
               }
            } else if (var25 instanceof com.duelsenjoyer.client.setting.IntSetting || var25 instanceof com.duelsenjoyer.client.setting.DoubleSetting) {
               this.b(var1, var25, var15, var16, var4, var11, var12, var10);
            } else if (var25 instanceof com.duelsenjoyer.client.setting.RangeSetting var29) {
               this.a(var1, var29, var15, var16, var4, var11, var12, var10);
            } else if (var25 instanceof com.duelsenjoyer.client.setting.EnumSetting) {
               this.a(var1, var25, var16, var4, var11, var14, var12, var8, var10);
               this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var2x -> {
                  if (var2x == 0) {
                     a(var25, 1);
                     this.f_aW.put(var25, new long[]{Util.getMillis(), 1L});
                  } else if (var2x == 1) {
                     var25.reset();
                     this.f_aW.put(var25, new long[]{Util.getMillis(), -1L});
                     a("off", 0.85F, 0.9F);
                  } else {
                     a(var25, -1);
                     this.f_aW.put(var25, new long[]{Util.getMillis(), -1L});
                  }
               });
            } else if (var25 instanceof com.duelsenjoyer.client.setting.KeybindSetting var30) {
               this.a(var1, var30, var30.get(), var16, var4 + 3, var12, var10);
            } else if (var25 instanceof StringSetting var31) {
               boolean var22 = this.f_G == var31;
               float var23 = this.a(var1, var31, var15, var4 + 3, var16, var11 - 3, g(6.0F), var12, var22, var10);
               String var24 = var22 ? this.g(a(var31, this.f_H), var16 - var15 - 16) : this.g(a(var31, var31.get()), var16 - var15 - 14);
               this.a(
                  var1,
                  var31,
                  var24,
                  var12 && !var22 ? com.duelsenjoyer.client.Lang.a("Click to type…") : null,
                  var15 + 7,
                  var14,
                  var23,
                  c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var23), var10),
                  c(f_l, var10),
                  var10
               );
               this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var3x -> {
                  if (var3x == 1) {
                     var25.reset();
                     a("off", 0.85F, 0.9F);
                  } else {
                     this.ac();
                     this.f_G = var31;
                     this.f_H = var31.get();
                     this.f_bb = Util.getMillis();
                  }
               });
            } else if (var25 instanceof com.duelsenjoyer.client.setting.ColorSetting var32) {
               this.a(var1, var32, var15, var16, var4, var11, var12, var10);
            } else if (var25 instanceof com.duelsenjoyer.client.setting.ItemSetting var33) {
               this.a(var1, new ItemStack((ItemLike)var33.get()), BuiltInRegistries.ITEM.getKey(var33.get()).getPath(), var16, var4, var10);
               if (var12) {
                  this.f_I = com.duelsenjoyer.client.Lang.a("Click: pick from all items  ·  Right click reset");
               }

               this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var3x -> {
                  if (var3x == 1) {
                     var25.reset();
                     a("off", 0.85F, 0.9F);
                  } else {
                     this.a(ClickGuiScreen.I_l.a(var33));
                  }
               });
            } else if (var25 instanceof com.duelsenjoyer.client.setting.BlockSetting var34) {
               this.a(var1, new ItemStack((ItemLike)var34.get()), BuiltInRegistries.BLOCK.getKey(var34.get()).getPath(), var16, var4, var10);
               if (var12) {
                  this.f_I = com.duelsenjoyer.client.Lang.a("Click: pick from all blocks  ·  Right click reset");
               }

               this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var3x -> {
                  if (var3x == 1) {
                     var25.reset();
                     a("off", 0.85F, 0.9F);
                  } else {
                     this.a(ClickGuiScreen.I_l.a(var34));
                  }
               });
            } else if (var25 instanceof com.duelsenjoyer.client.setting.CollectionSetting var35) {
               String var36 = this.a("%d entries", ((Collection)var35.get()).size());
               int var37 = this.b(var36) + 30;
               float var38 = this.a(new ClickGuiScreen.I_g("listpill", var35), var12);
               this.a(
                  var1,
                  var16 - var37,
                  var4 + 3,
                  var16,
                  var11 - 3,
                  g(6.0F),
                  c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_h, f_b, 0.25F * var38), 1.0F), var10),
                  c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_h, -16777216, 0.2F), 1.0F), var10)
               );
               this.d(
                  var1, var16 - var37, var4 + 3, var16, var11 - 3, g(6.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var38), 0.06F + 0.3F * var38), var10)
               );
               this.a(var1, var36, var16 - var37 + 8, var14, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var38), var10));
               this.a(var1, "chevron-right", var16 - 16 + 1.5F * var38, var4 + 6, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var38), var10));
               this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var3x -> {
                  if (var3x == 1) {
                     var25.reset();
                     a("off", 0.85F, 0.9F);
                  } else {
                     this.a(var35);
                  }
               });
            }
         }
      }
   }

   private static boolean j(Object var0) {
      return var0 instanceof com.duelsenjoyer.client.setting.EnumSetting var1 && "lyrics-animation".equals(var1.name) && var1.get() != null;
   }

   private Object[] b(com.duelsenjoyer.client.setting.Setting<?> var1) {
      Class var2 = ((Enum)var1.get()).getDeclaringClass();
      if (var2 != this.f_gf) {
         this.f_gf = var2;
         Object[] var3 = var2.getEnumConstants();
         this.f_gg = var3 == null ? new Object[0] : var3;
      }

      return this.f_gg;
   }

   private static int s(int var0) {
      return var0 >= 330 ? 3 : 2;
   }

   private int c(com.duelsenjoyer.client.setting.Setting<?> var1) {
      int var2 = s(this.f_bv - this.f_bt - 12);
      int var3 = this.b(var1).length;
      return 24 + (var3 + var2 - 1) / var2 * 84 + 6;
   }

   private static String n(String var0) {
      return switch (var0) {
         case "Scatter" -> "Tilted 3D words, scattered";
         case "Constellation" -> "Words born from linked stars";
         case "Galaxy" -> "Words orbit in on a spiral";
         case "Cascade" -> "Words tumble down and bounce";
         case "Stickers" -> "Slapped down like stickers";
         case "Warp" -> "Words fly in from behind you";
         case "Ripple" -> "Rising out of rippling water";
         case "Petals" -> "Floating down like petals";
         default -> "";
      };
   }

   private void V() {
      float var1 = this.j(" ");
      float var2 = 0.0F;

      for (int var3 = 0; var3 < f_fZ.length; var3++) {
         this.f_gc[var3] = var2;
         this.f_gd[var3] = this.j(f_fZ[var3]);
         var2 += this.f_gd[var3] + (var3 + 1 < f_fZ.length ? var1 : 0.0F);
      }

      this.f_ge = Math.max(1.0F, var2);
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      Object[] var11 = this.b(var2);
      Object var12 = var2.get();
      boolean var13 = var7 >= this.f_bu && var7 < this.f_bw;
      int var14 = var4 + 6;
      this.c(var1, this.c(com.duelsenjoyer.client.Lang.a(var2.title), (var5 - var3) / 2), var3 + 10, var14, c(f_i, var10));
      String var15 = this.c(com.duelsenjoyer.client.Lang.a(o(var12)), (var5 - var3) / 2 - 20);
      this.c(var1, var15, var5 - 10 - this.j(var15), var14, c(j(f_b), var10));
      if (var13 && a(var6, var7, var3, var4, var5, var4 + 24 - 2)) {
         this.f_I = com.duelsenjoyer.client.Lang.a(var2.description);
      }

      this.V();
      this.f_gj = Spotify.a(this.f_gi);
      int var16 = s(var5 - var3);
      byte var17 = 6;
      float var18 = (float)(var5 - var3 - (var16 - 1) * var17) / var16;
      byte var19 = 78;
      int var20 = var4 + 24;
      float var21 = this.f_aE * i();
      Matrix3x2fStack var22 = var1.pose();

      for (int var23 = 0; var23 < var11.length; var23++) {
         Object var24 = var11[var23];
         float var25 = var3 + var23 % var16 * (var18 + var17);
         int var26 = var20 + var23 / var16 * (var19 + var17);
         float var27 = var25 + var18;
         if (var26 + var19 >= this.f_bu - 4 && var26 <= this.f_bw + 4) {
            Object[] var28 = this.f_gh
               .computeIfAbsent(
                  var24, var0 -> new Object[]{new ClickGuiScreen.I_g("lyhov", var0), new ClickGuiScreen.I_g("lysel", var0), new ClickGuiScreen.I_g("lypop", var0), new ClickGuiScreen.I_g("lychk", var0)}
               );
            String var29 = ((Enum)var24).name();
            boolean var30 = var24 == var12;
            boolean var31 = var13 && a(var6, var7, Math.round(var25), var26, Math.round(var27), var26 + var19);
            float var32 = this.a(var28[0], var31, 18.0F, 8.0F);
            float var33 = this.a(var28[1]).a(var30 ? 1.0F : 0.0F, 260.0F, 18.0F, var21);
            float var34 = c(var33);
            ClickGuiScreen.I_o var35 = this.a(var28[2]);
            float var36 = var35.b(0.0F, 320.0F, 13.0F, var21);
            float var37 = this.d(2.5F * var32);
            float var38 = var26 - var37;
            float var39 = var38 + var19;
            float var40 = g(11.0F);
            float var41 = (var25 + var27) / 2.0F;
            float var42 = (var38 + var39) / 2.0F;
            boolean var43 = Math.abs(var36) > 0.002F;
            if (var43) {
               float var44 = 1.0F + 0.07F * var36;
               var22.pushMatrix();
               var22.translate(var41, var42);
               var22.scale(var44, var44);
               var22.translate(-var41, -var42);
            }

            this.a(var1, var25, var38, var27, var39, var40, var32, var10);
            if (var34 > 0.01F) {
               this.a(var1, var41, var42, var18 * 0.62F, c(d(f_b, 0.2F * var34), var10));
               float var57 = 1.0F + 2.0F * var33;
               this.d(var1, var25 - var57, var38 - var57, var27 + var57, var39 + var57, var40 + var57, c(d(j(f_b), 0.85F * var34), var10));
            }

            this.a(
               var1,
               var25,
               var38,
               var27,
               var39,
               var40,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-15987436, f_b, 0.1F + 0.1F * var32 + 0.06F * var34), 0.62F), var10),
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_m, 0.06F), 0.55F), var10)
            );
            float var58 = var25 + 4.0F;
            float var45 = var38 + 4.0F;
            float var46 = var27 - 4.0F;
            float var47 = var38 + 46.0F;
            float var48 = g(8.0F);
            this.a(
               var1,
               var58,
               var45,
               var46,
               var47,
               var48,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16447987, f_b, 0.16F + 0.06F * var32), var10),
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16645627, f_m, 0.1F), var10)
            );
            float var49 = (float)Math.floorMod(var8 + var23 * 263L, 4200L) / 1000.0F;
            float var50 = var46 - var58;
            float var51 = var47 - var45;

            for (int var52 = 0; var52 + 1 < f_gb.length; var52 += 2) {
               float var53 = 0.5F + 0.5F * (float)Math.sin((float)var8 * 0.0021F + var52 * 1.7F + var23);
               this.b(var1, var58 + f_gb[var52] * var50, var45 + f_gb[var52 + 1] * var51, 0.55F, c(d(-1, 0.15F + 0.35F * var53), var10));
            }

            this.a(var1, (var58 + var46) / 2.0F, var47 + 4.0F, var50 * 0.45F, c(d(this.f_gi[0], 0.14F + 0.1F * var32), var10));
            e(var1).enableScissor(Math.round(var58) + 1, Math.round(var45) + 1, Math.round(var46) - 1, Math.round(var47) - 1);
            this.a(var1, var29, var58, var45, var46, var47, var49, var10);
            e(var1).disableScissor();
            this.d(var1, var58, var45, var46, var47, var48, c(d(-1, 0.07F + 0.05F * var32), var10));
            this.d(
               var1,
               var25,
               var38,
               var27,
               var39,
               var40,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, Math.max(var32, var34)), 0.08F + 0.14F * var32 + 0.35F * var34), var10)
            );
            int var59 = Math.round(var38) + 51;
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(o(var24)), Math.round(var18) - 18),
               Math.round(var25) + 8,
               var59,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, Math.max(var32, var34)), var10)
            );
            String var60 = n(var29);
            this.a(
               var1,
               this.b(com.duelsenjoyer.client.Lang.a(var60), Math.round(var18) - 14),
               Math.round(var25) + 8,
               var59 + 12,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var32), var10)
            );
            float var54 = this.a(var28[3]).a(var30 ? 1.0F : 0.0F, 420.0F, 17.0F, var21);
            if (var54 > 0.02F) {
               float var55 = var46 - 8.0F;
               float var56 = var45 + 8.0F;
               this.a(var1, var55, var56, 11.0F * var54, c(d(f_b, 0.45F * c(var54)), var10));
               var22.pushMatrix();
               var22.translate(var55, var56);
               var22.scale(Math.max(0.0F, var54), Math.max(0.0F, var54));
               var22.translate(-var55, -var56);
               this.b(var1, var55, var56, 6.0F, c(d(f_b, c(var54)), var10));
               var22.popMatrix();
               this.b(var1, "check", var55, var56, 8.0F, Math.max(0.0F, var54), c(d(-1, c(var54)), var10));
            }

            if (var43) {
               var22.popMatrix();
            }

            if (var31) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var60);
            }

            this.b(Math.round(var25), var26, Math.round(var27), var26 + var19, var25, var38, var27, var39, var40, var6x -> {
               if (var6x == 1) {
                  var2.reset();
                  a("off", 0.85F, 0.9F);
               } else if (var2.get() != var24) {
                  ((com.duelsenjoyer.client.setting.Setting)var2).set(var24);
                  var35.f_b += 14.0F;
                  this.c(var41, var42);
                  a("on");
               } else {
                  var35.f_b += 7.0F;
                  a("click");
               }
            });
         }
      }
   }

   private static float d(float var0, float var1, float var2) {
      return c((var0 - var1) / var2);
   }

   private static float l(float var0) {
      float var1 = var0 - 1.0F;
      return 1.0F + 2.70158F * var1 * var1 * var1 + 1.70158F * var1 * var1;
   }

   private static float t(int var0) {
      var0 *= 668265261;
      var0 ^= var0 >>> 15;
      var0 *= 374761393;
      var0 ^= var0 >>> 13;
      return (var0 & 65535) / 65535.0F;
   }

   private void c(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, int var7) {
      this.a(var1, var2, var3, var4, var5, var5, var6, var7);
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      if (var8 >>> 24 != 0 && !(var5 <= 0.01F) && !(var6 <= 0.01F)) {
         Matrix3x2fStack var9 = var1.pose();
         var9.pushMatrix();
         var9.translate(var3, var4);
         if (var7 != 0.0F) {
            var9.rotate(var7);
         }

         if (var5 != 1.0F || var6 != 1.0F) {
            var9.scale(var5, var6);
         }

         this.a(var1, a(this.f_ax, var2, this.f_S), -this.j(var2) / 2.0F, -4.408125F, var8);
         var9.popMatrix();
      }
   }

   private void a(
      GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11
   ) {
      if (!(var10 <= 0.01F) && !(var5 <= 0.01F)) {
         int[] var12 = this.f_gi;

         for (int var13 = var9; var13 >= 1; var13--) {
            int var14 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(var8, -16777216, 0.42F), var12[2], 0.6F * var13 / var9);
            this.a(var1, var2, var3 + var13 * 0.5F * var5, var4 + var13 * 0.6F * var5, var5, var5 * var6, var7, c(d(var14, var10), var11));
         }

         int var15 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, this.f_gj ? com.duelsenjoyer.client.theme.ThemeManager.a(var8, var12[1], 0.3F) : var8, this.f_gj ? 0.34F : 0.2F);
         this.a(var1, var2, var3, var4, var5, var5 * var6, var7, c(d(var15, var10), var11));
      }
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = var5 - var3;
      float var10 = (var3 + var5) / 2.0F;
      float var11 = (var4 + var6) / 2.0F + 1.0F;
      float var12 = Math.min(1.0F, (var9 - 18.0F) / this.f_ge);
      float var13 = var8 * (1.0F - c((var7 - 3.6499999F) / 0.45F));
      if (!(var13 <= 0.01F)) {
         int[] var14 = this.f_gi;
         int var15 = f_fZ.length;
         float var16 = var9 * 0.5F - 12.0F;
         switch (var2) {
            case "Constellation":
               float var46 = 0.0F;
               float var55 = 0.0F;

               for (int var64 = 0; var64 < var15; var64++) {
                  float[] var73 = f_ga[var64];
                  float var81 = d(var7, 0.2F + 0.32F * var64, 0.7F);
                  float var88 = var10 + var73[0] * var16 * 1.05F;
                  float var96 = var11 + var73[1] * 1.25F;
                  float var103 = var73[3] * var12;
                  float var111 = var88 - this.f_gd[var64] * var103 * 0.5F - 2.5F;
                  float var118 = var96 - 6.5F * var103;
                  int var122 = com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var64 / (var15 - 1));
                  if (var81 > 0.0F) {
                     float var127 = c(var81 * 2.2F);
                     if (var64 > 0) {
                        float var130 = c(var81 * 1.8F);
                        this.a(
                           var1,
                           var46,
                           var55,
                           var46 + (var111 - var46) * var130,
                           var55 + (var118 - var55) * var130,
                           0.6F,
                           0.6F,
                           c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var122, -1, 0.4F), 0.4F), var13),
                           c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var122, -1, 0.4F), 0.4F), var13)
                        );
                     }

                     float var131 = var7 - (0.2F + 0.32F * var64 + 0.7F);
                     float var133 = var131 >= 0.0F ? (float)Math.exp(-var131 / 0.18F) : 0.0F;
                     this.a(var1, var111, var118, 4.0F + 4.0F * var133, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var122, var14[1], 0.4F), 0.45F * var127), var13));
                     if (var133 > 0.05F) {
                        this.a(var1, var111, var118, 3.5F * var133, 0.0F, var122, var133, var13);
                     }

                     this.b(var1, var111, var118, 0.9F, c(d(-1, var127), var13));
                     float var135 = c((var81 - 0.3F) / 0.7F);
                     float var137 = e(var135);
                     float var139 = var103 * (0.25F + 0.75F * l(var135));
                     float var140 = var96 + (float)Math.sin(var7 * 1.7F + var64 * 1.3F) * 0.8F;
                     this.a(
                        var1,
                        f_fZ[var64],
                        var111 + (var88 - var111) * var137,
                        var118 + (var140 - var118) * var137,
                        var139,
                        1.0F,
                        var73[2] * 0.6F,
                        var122,
                        3,
                        c(var135 * 2.5F),
                        var13
                     );
                  }

                  var46 = var111;
                  var55 = var118;
               }
               break;
            case "Galaxy":
               float var45 = 0.0F;

               for (int var54 = 0; var54 < var15; var54++) {
                  float[] var63 = f_ga[var54];
                  float var72 = d(var7, 0.2F + 0.3F * var54, 0.85F);
                  if (!(var72 <= 0.0F)) {
                     if (var72 < 1.0F) {
                        var45 = Math.max(var45, Math.min(1.0F, var72 * 3.0F));
                     }

                     int var80 = com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var54 / (var15 - 1));

                     for (int var87 = 3; var87 >= 0; var87--) {
                        float var95 = var72 - var87 * 0.06F;
                        if (!(var95 <= 0.0F) && (var87 <= 0 || !(var72 >= 1.0F))) {
                           float var102 = var63[0] * var16;
                           float var110 = var63[1];
                           float var117 = (float)Math.sqrt(var102 * var102 + var110 * var110);
                           float var121 = (float)Math.atan2(var110, var102);
                           float var126 = 1.0F - e(var95);
                           float var129 = var121 + var126 * (3.4F + var54 * 0.3F);
                           float var132 = var117 + var126 * 30.0F;
                           float var134 = var10 + (float)Math.cos(var129) * var132;
                           float var136 = var11 + (float)Math.sin(var129) * var132 * (1.0F - 0.65F * var126);
                           if (var87 > 0) {
                              this.b(
                                 var1,
                                 var134,
                                 var136,
                                 1.1F - 0.2F * var87,
                                 c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var80, -1, 0.4F), 0.5F * (1.0F - var87 * 0.25F) * (1.0F - var72)), var13)
                              );
                           } else {
                              float var138 = var63[3] * var12 * (0.35F + 0.65F * (1.0F - var126));
                              this.a(var1, f_fZ[var54], var134, var136, var138, 1.0F, var63[2] + var126 * 1.6F, var80, 4, c(var72 * 2.4F), var13);
                           }
                        }
                     }
                  }
               }

               if (var45 > 0.01F) {
                  this.c(var1, var10, var11, 16.0F, 0.4F, 0.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], 0.5F), 0.45F * var45), var13));
               }
               break;
            case "Cascade":
               for (int var44 = 0; var44 < var15; var44++) {
                  float[] var53 = f_ga[var44];
                  float var62 = f_gk[var44];
                  float var71 = 0.2F + 0.3F * var44;
                  float var79 = d(var7, var71, 0.6F);
                  if (!(var79 <= 0.0F)) {
                     float var86 = var11 + var53[1] - (24.0F + 10.0F * var62) * (1.0F - var79 * var79);
                     float var94 = 0.15F + 0.85F * Math.abs((float)Math.cos((1.0F - var79) * 3.1415927F * (1.5F + var62)));
                     float var101 = var7 - var71 - 0.6F;
                     if (var101 >= 0.0F && var101 < 0.48F) {
                        float var108 = var101 / 0.48F;
                        var86 -= 3.0F * Math.abs((float)Math.sin(var108 * 3.141592653589793 * 2.0)) * (1.0F - var108) * (1.0F - var108);
                        var94 *= 1.0F - 0.22F * (float)Math.exp(-var101 / 0.06F);
                     }

                     int var109 = com.duelsenjoyer.client.theme.ThemeManager.a(
                        com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var44 / (var15 - 1)), var14[2], (1.0F - var62) * 0.3F
                     );
                     float var116 = var53[3] * var12 * (0.86F + 0.28F * var62);
                     this.a(
                        var1,
                        f_fZ[var44],
                        var10 + var53[0] * var16,
                        var86,
                        var116,
                        var94,
                        var53[2] + (1.0F - var79) * (t(var44 * 97) - 0.5F) * 1.4F,
                        var109,
                        2 + Math.round(var62 * 3.0F),
                        c(var79 * 3.0F),
                        var13
                     );
                  }
               }
               break;
            case "Stickers":
               for (int var43 = 0; var43 < var15; var43++) {
                  float[] var52 = f_ga[var43];
                  float var61 = 0.25F + 0.3F * var43;
                  float var70 = d(var7, var61, 0.4F);
                  if (!(var70 <= 0.0F)) {
                     float var78 = 1.0F - var70;
                     float var85 = var7 - var61 - 0.4F;
                     float var93 = var85 >= 0.0F ? (float)Math.exp(-var85 / 0.07F) * (float)Math.cos(var85 * 50.0F) : 0.0F;
                     float var100 = var52[3] * var12 * (1.0F + 0.9F * var78 * var78) * (1.0F - 0.07F * var93);
                     float var107 = Math.max(-0.34F, Math.min(0.34F, var52[2] * 2.0F + (var52[2] < 0.0F ? -0.05F : 0.05F)))
                        + (t(var43 * 43) - 0.5F) * 0.9F * var78;
                     float var115 = var10 + var52[0] * var16 * 0.86F;
                     float var120 = var11 + var52[1] * 0.8F;
                     float var125 = c(var70 * 3.0F);
                     int var128 = var43 % 3 == 1 ? var14[1] : var14[0];
                     float var32 = 1.0F + 3.0F * var78;
                     this.a(
                        var1,
                        f_fZ[var43],
                        var115 + var32 * 0.6F,
                        var120 + var32,
                        var100,
                        var100,
                        var107,
                        c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, var14[2], 0.4F), 0.45F * var125), var13)
                     );
                     int var33 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var128, 0.1F), var125), var13);
                     float var34 = 1.1F * var100;

                     for (int var35 = 0; var35 < 8; var35++) {
                        double var36 = var35 * 3.141592653589793 / 4.0;
                        this.a(
                           var1, f_fZ[var43], var115 + (float)Math.cos(var36) * var34, var120 + (float)Math.sin(var36) * var34, var100, var100, var107, var33
                        );
                     }

                     if (var85 >= 0.0F && var85 < 0.3F) {
                        this.a(var1, var115, var120, this.f_gd[var43] * var100 * 0.6F + 6.0F, c(d(var128, 0.5F * (1.0F - var85 / 0.3F)), var13));
                     }

                     this.a(var1, f_fZ[var43], var115, var120, var100, var100, var107, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, var128, 0.75F), var125), var13));
                  }
               }
               break;
            case "Warp":
               for (int var42 = 0; var42 < var15; var42++) {
                  float[] var51 = f_ga[var42];
                  float var60 = 0.2F + 0.32F * var42;
                  float var69 = d(var7, var60, 0.55F);
                  if (!(var69 <= 0.0F)) {
                     float var77 = 0.14F + 0.86F * e(var69);
                     float var84 = var51[0] * var16;
                     float var92 = var51[1];
                     float var99 = var10 + var84 / var77;
                     float var106 = var11 + var92 / var77;
                     int var114 = com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var42 / (var15 - 1));
                     float var119 = c(var69 * 2.2F);
                     if (var69 < 1.0F) {
                        float var123 = var119 * Math.min(1.0F, (1.0F - var69) * 2.5F);
                        this.b(
                           var1,
                           var99,
                           var106,
                           var10 + var84 / var77 * 1.8F,
                           var11 + var92 / var77 * 1.8F,
                           1.6F,
                           c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var114, -1, 0.5F), 0.6F * var123), var13)
                        );
                        float var31 = 0.14F + 0.86F * e(Math.max(0.0F, var69 - 0.12F));
                        this.c(
                           var1,
                           f_fZ[var42],
                           var10 + var84 / var31,
                           var11 + var92 / var31,
                           var51[3] * var12 / var31,
                           var51[2],
                           c(d(var114, 0.25F * var123), var13)
                        );
                     }

                     float var124 = var7 - var60 - 0.55F;
                     if (var124 >= 0.0F && var124 < 0.35F) {
                        this.a(var1, var99, var106, this.f_gd[var42] * var12 * 0.7F + 7.0F, c(d(var114, 0.5F * (1.0F - var124 / 0.35F)), var13));
                     }

                     this.a(
                        var1,
                        f_fZ[var42],
                        var99,
                        var106,
                        var51[3] * var12 / var77,
                        1.0F,
                        var51[2] + (t(var42 * 151) - 0.5F) * 0.6F * (1.0F - var77),
                        var114,
                        4,
                        var119,
                        var13
                     );
                  }
               }
               break;
            case "Ripple":
               for (int var40 = 0; var40 < var15; var40++) {
                  float[] var49 = f_ga[var40];
                  float var58 = var7 - (0.25F + 0.3F * var40 + 0.5F);
                  if (var58 >= 0.0F && var58 < 1.7F) {
                     float var67 = var58 / 1.7F;
                     Matrix3x2fStack var75 = var1.pose();
                     var75.pushMatrix();
                     var75.translate(var10 + var49[0] * var16, var11 + var49[1] * 0.72F + 4.0F);
                     var75.scale(1.0F, 0.3F);
                     this.a(
                        var1,
                        0.0F,
                        0.0F,
                        3.0F + var67 * 40.0F,
                        1.6F,
                        c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], -1, 0.35F), 0.55F * (1.0F - var67) * (1.0F - var67)), var13)
                     );
                     var75.popMatrix();
                  }
               }

               for (int var41 = 0; var41 < var15; var41++) {
                  float[] var50 = f_ga[var41];
                  float var59 = d(var7, 0.25F + 0.3F * var41, 0.5F);
                  if (!(var59 <= 0.0F)) {
                     float var68 = var10 + var50[0] * var16;
                     float var76 = var11 + var50[1] * 0.72F;
                     float var83 = 0.0F;

                     for (int var90 = 0; var90 < var15; var90++) {
                        float var97 = var7 - (0.25F + 0.3F * var90 + 0.5F);
                        if (var90 != var41 && var97 >= 0.0F && var97 < 1.7F) {
                           float var104 = (f_ga[var41][0] - f_ga[var90][0]) * var16;
                           float var112 = Math.abs(var104) - (3.0F + var97 / 1.7F * 40.0F);
                           var83 += (float)Math.exp(-var112 * var112 / 30.0F) * (1.0F - var97 / 1.7F);
                        }
                     }

                     float var91 = Math.max(0.02F, l(var59));
                     float var98 = var50[3] * var12 * (1.0F - 0.1F * var50[1] / 8.0F);
                     int var105 = com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var41 / (var15 - 1));
                     float var113 = var76 + (1.0F - var59) * 4.0F - 2.0F * Math.min(1.5F, var83) + (float)Math.sin(var7 * 1.6F + var50[0] * 3.0F) * 0.5F;
                     this.a(
                        var1,
                        f_fZ[var41],
                        var68,
                        var113 + 8.0F * var98 * var91,
                        var98,
                        var98 * var91 * 0.35F,
                        -var50[2] * 0.4F,
                        c(d(var105, 0.18F * c(var59 * 2.5F)), var13)
                     );
                     this.a(var1, f_fZ[var41], var68, var113, var98, var91, var50[2] * 0.4F, var105, 3, c(var59 * 2.5F), var13);
                  }
               }
               break;
            case "Petals":
               for (int var38 = 0; var38 < 5; var38++) {
                  float var47 = (var7 / 4.2F + t(var38 * 313)) % 1.0F;
                  float var56 = var10 + (t(var38 * 571) - 0.5F) * var9 * 0.9F + (float)Math.sin(var47 * 9.0F + var38) * 5.0F;
                  float var65 = var4 + var47 * (var6 - var4);
                  this.c(
                     var1,
                     var56,
                     var65,
                     2.6F,
                     0.45F + 0.4F * Math.abs((float)Math.sin(var47 * 12.0F + var38)),
                     var47 * 7.0F + var38,
                     c(
                        d(com.duelsenjoyer.client.theme.ThemeManager.a(var38 % 2 == 0 ? var14[1] : var14[0], -1, 0.4F), 0.7F * (float)Math.sin(var47 * 3.141592653589793)),
                        var13
                     )
                  );
               }

               for (int var39 = 0; var39 < var15; var39++) {
                  float[] var48 = f_ga[var39];
                  float var57 = d(var7, 0.2F + 0.3F * var39, 0.9F);
                  if (!(var57 <= 0.0F)) {
                     float var66 = t(var39 * 61);
                     float var74 = var66 * 6.283F;
                     float var82 = 1.0F - (1.0F - var57) * (1.0F - var57);
                     float var89 = 1.0F - var82;
                     float var26 = (float)Math.sin(var82 * 3.1415927F * 2.6F + var74);
                     float var27 = var10 + var48[0] * var16 + (var66 - 0.5F) * 30.0F * var89 + var26 * 8.0F * var89;
                     float var28 = var11 + var48[1] - (26.0F + 8.0F * var66) * var89 + (float)Math.sin(var7 * 1.6F + var39 * 1.7F) * 0.6F;
                     float var29 = 1.0F - 0.55F * var89 * Math.abs((float)Math.sin(var82 * 3.1415927F * 3.0F + var74));
                     int var30 = com.duelsenjoyer.client.theme.ThemeManager.a(
                        com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var39 / (var15 - 1)), var14[1], 0.25F
                     );
                     this.a(
                        var1,
                        f_fZ[var39],
                        var27,
                        var28,
                        var48[3] * var12 * (0.75F + 0.25F * var82),
                        var29,
                        var48[2] + var26 * 0.55F * var89,
                        var30,
                        3,
                        c(var57 * 2.2F),
                        var13
                     );
                  }
               }
               break;
            default:
               for (int var19 = 0; var19 < var15; var19++) {
                  float var20 = d(var7, 0.25F + 0.3F * var19, 0.45F);
                  if (!(var20 <= 0.0F)) {
                     float[] var21 = f_ga[var19];
                     float var22 = var10 + var21[0] * var16;
                     float var23 = var11 + var21[1] + (float)Math.sin(var7 * 1.7F + var19 * 1.3F);
                     float var24 = var21[3] * var12 * (0.35F + 0.65F * l(var20));
                     int var25 = com.duelsenjoyer.client.theme.ThemeManager.a(var14[0], var14[1], (float)var19 / (var15 - 1));
                     this.a(var1, f_fZ[var19], var22, var23, var24, 1.0F, var21[2], var25, 4, c(var20 * 3.0F), var13);
                  }
               }
         }
      }
   }

   private static boolean k(Object var0) {
      return var0 instanceof com.duelsenjoyer.client.setting.EnumSetting var1 && "pet-kind".equals(var1.name) && var1.get() instanceof Pets.I_a;
   }

   private static int u(int var0) {
      return var0 >= 440 ? 4 : (var0 >= 300 ? 3 : 2);
   }

   private int d(com.duelsenjoyer.client.setting.Setting<?> var1) {
      int var2 = u(this.f_bv - this.f_bt - 12);
      int var3 = Pets.I_a.values().length;
      return 24 + (var3 + var2 - 1) / var2 * 114 + 6;
   }

   private static String a(Pets.I_a var0) {
      return var0 == Pets.I_a.MatchTheme ? "Follows your menu theme" : Pets.a(var0).f_am;
   }

   private void b(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      Pets.I_a[] var11 = Pets.I_a.values();
      Object var12 = var2.get();
      boolean var13 = var7 >= this.f_bu && var7 < this.f_bw;
      int var14 = var4 + 6;
      this.c(var1, this.c(com.duelsenjoyer.client.Lang.a(var2.title), (var5 - var3) / 2), var3 + 10, var14, c(f_i, var10));
      String var15 = this.c(com.duelsenjoyer.client.Lang.a(o(var12)), (var5 - var3) / 2 - 20);
      this.c(var1, var15, var5 - 10 - this.j(var15), var14, c(j(f_b), var10));
      if (var13 && a(var6, var7, var3, var4, var5, var4 + 24 - 2)) {
         this.f_I = com.duelsenjoyer.client.Lang.a(var2.description);
      }

      int var16 = u(var5 - var3);
      byte var17 = 6;
      float var18 = (float)(var5 - var3 - (var16 - 1) * var17) / var16;
      byte var19 = 108;
      int var20 = var4 + 24;
      float var21 = this.f_aE * i();
      float var22 = Math.min(0.1F, this.f_aE);
      Matrix3x2fStack var23 = var1.pose();
      float var24 = (float)(var8 % 3600000L) / 1000.0F;

      for (int var25 = 0; var25 < var11.length; var25++) {
         Pets.I_a var26 = var11[var25];
         float var27 = var3 + var25 % var16 * (var18 + var17);
         int var28 = var20 + var25 / var16 * (var19 + var17);
         float var29 = var27 + var18;
         if (var28 + var19 >= this.f_bu - 4 && var28 <= this.f_bw + 4) {
            Object[] var30 = this.f_gr
               .computeIfAbsent(
                  var26,
                  var0 -> new Object[]{new ClickGuiScreen.I_g("pethov", var0), new ClickGuiScreen.I_g("petsel", var0), new ClickGuiScreen.I_g("petpop", var0), new ClickGuiScreen.I_g("petchk", var0)}
               );
            com.duelsenjoyer.client.util.pet.PetA var31 = Pets.a(var26);
            boolean var32 = var26 == var12;
            boolean var33 = var13 && a(var6, var7, Math.round(var27), var28, Math.round(var29), var28 + var19);
            float var34 = this.a(var30[0], var33, 18.0F, 8.0F);
            float var35 = this.a(var30[1]).a(var32 ? 1.0F : 0.0F, 260.0F, 18.0F, var21);
            float var36 = c(var35);
            ClickGuiScreen.I_o var37 = this.a(var30[2]);
            float var38 = var37.b(0.0F, 320.0F, 13.0F, var21);
            float var39 = this.d(2.5F * var34);
            float var40 = var28 - var39;
            float var41 = var40 + var19;
            float var42 = g(11.0F);
            float var43 = (var27 + var29) / 2.0F;
            float var44 = (var40 + var41) / 2.0F;
            boolean var45 = Math.abs(var38) > 0.002F;
            if (var45) {
               float var46 = 1.0F + 0.07F * var38;
               var23.pushMatrix();
               var23.translate(var43, var44);
               var23.scale(var46, var46);
               var23.translate(-var43, -var44);
            }

            this.a(var1, var27, var40, var29, var41, var42, var34, var10);
            if (var36 > 0.01F) {
               this.a(var1, var43, var44, var18 * 0.62F, c(d(f_b, 0.2F * var36), var10));
               float var65 = 1.0F + 2.0F * var35;
               this.d(var1, var27 - var65, var40 - var65, var29 + var65, var41 + var65, var42 + var65, c(d(j(f_b), 0.85F * var36), var10));
            }

            this.a(
               var1,
               var27,
               var40,
               var29,
               var41,
               var42,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-15987436, f_b, 0.1F + 0.1F * var34 + 0.06F * var36), 0.62F), var10),
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_m, 0.06F), 0.55F), var10)
            );
            float var66 = var27 + 4.0F;
            float var47 = var40 + 4.0F;
            float var48 = var29 - 4.0F;
            float var49 = var40 + 78.0F;
            float var50 = g(8.0F);
            this.a(
               var1,
               var66,
               var47,
               var48,
               var49,
               var50,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16382193, f_b, 0.14F + 0.06F * var34), var10),
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16645627, f_m, 0.12F), var10)
            );
            int var51 = var31.f_aD != 0 ? var31.f_aD : f_b;
            this.a(
               var1,
               (var66 + var48) / 2.0F,
               (var47 + var49) / 2.0F + 4.0F,
               (var48 - var66) * 0.46F,
               c(d(var51, (var31.f_aD != 0 ? 0.22F : 0.12F) + 0.08F * var34), var10)
            );
            com.duelsenjoyer.client.util.pet.PetD var52 = this.f_gn[var25];
            if (var52 == null) {
               var52 = new com.duelsenjoyer.client.util.pet.PetD(var25 * 7919 + 17);
               var52.f_r = var25 * 1.37F;
               this.f_gn[var25] = var52;
            }

            float var53 = var24 + var25 * 1.7F;
            float var54 = var53 % 15.0F;
            boolean var55 = var54 < 3.4F && !var33;
            var52.f_i = var55 ? 2.8F : 0.0F;
            var52.f_o = var55;
            var52.f_p = var33;
            if (var33 && !this.f_go[var25]) {
               var52.a(5, com.duelsenjoyer.client.util.pet.PetD.a(var31));
            }

            this.f_go[var25] = var33;
            float var56 = var53 * 0.5F;
            float var57 = (float)Math.IEEEremainder(var56, 6.283185307179586);
            float var58 = var33 ? c((var6 - var27) / Math.max(1.0F, var18)) * 1.2F - 0.6F : 0.0F;
            var52.f_m = var57 + var58;
            var52.f_n = var33 ? (c((var7 - var47) / Math.max(1.0F, var49 - var47)) - 0.5F) * 0.6F : -0.1F;
            var52.a(var31, var22);
            e(var1).enableScissor(Math.round(var66) + 1, Math.round(var47) + 1, Math.round(var48) - 1, Math.round(var49) - 1);
            com.duelsenjoyer.client.util.QuadBatchRenderer var59 = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var1, 220);
            this.f_gq.f_a = var59;
            this.f_gq.f_b = var1;
            this.f_gq.f_c = c(var10);
            this.f_gp.a(this.f_gq, var31, var52, var56, (var66 + var48) / 2.0F, (var47 + var49) / 2.0F + 3.0F, (var49 - var47) * 0.96F, 0.34F, 1610612736);
            var59.b(var1);
            this.f_gq.f_a = null;
            this.f_gq.f_b = null;
            e(var1).disableScissor();
            this.d(var1, var66, var47, var48, var49, var50, c(d(-1, 0.07F + 0.05F * var34), var10));
            this.d(
               var1,
               var27,
               var40,
               var29,
               var41,
               var42,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, Math.max(var34, var36)), 0.08F + 0.14F * var34 + 0.35F * var36), var10)
            );
            int var60 = Math.round(var40) + 78 + 5;
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(o(var26)), Math.round(var18) - 18),
               Math.round(var27) + 8,
               var60,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, Math.max(var34, var36)), var10)
            );
            String var61 = a(var26);
            this.a(
               var1,
               this.b(com.duelsenjoyer.client.Lang.a(var61), Math.round(var18) - 14),
               Math.round(var27) + 8,
               var60 + 12,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var34), var10)
            );
            float var62 = this.a(var30[3]).a(var32 ? 1.0F : 0.0F, 420.0F, 17.0F, var21);
            if (var62 > 0.02F) {
               float var63 = var48 - 8.0F;
               float var64 = var47 + 8.0F;
               this.a(var1, var63, var64, 11.0F * var62, c(d(f_b, 0.45F * c(var62)), var10));
               var23.pushMatrix();
               var23.translate(var63, var64);
               var23.scale(Math.max(0.0F, var62), Math.max(0.0F, var62));
               var23.translate(-var63, -var64);
               this.b(var1, var63, var64, 6.0F, c(d(f_b, c(var62)), var10));
               var23.popMatrix();
               this.b(var1, "check", var63, var64, 8.0F, Math.max(0.0F, var62), c(d(-1, c(var62)), var10));
            }

            if (var45) {
               var23.popMatrix();
            }

            if (var33) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var61);
            }

            this.b(Math.round(var27), var28, Math.round(var29), var28 + var19, var27, var40, var29, var41, var42, var6x -> {
               if (var6x == 1) {
                  var2.reset();
                  a("off", 0.85F, 0.9F);
               } else if (var2.get() != var26) {
                  ((com.duelsenjoyer.client.setting.Setting)var2).set(var26);
                  var37.f_b += 14.0F;
                  this.c(var43, var44);
                  a("on");
               } else {
                  var37.f_b += 7.0F;
                  a("click");
               }
            });
         } else {
            this.f_go[var25] = false;
         }
      }
   }

   private static boolean l(Object var0) {
      if (!(var0 instanceof com.duelsenjoyer.client.setting.EnumSetting var1)) {
         return false;
      } else {
         Object var2 = var1.get();
         return var2 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_c
            || var2 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_e
            || var2 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_a
            || var2 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_d;
      }
   }

   private static Object[] e(com.duelsenjoyer.client.setting.Setting<?> var0) {
      return ((Enum)var0.get()).getDeclaringClass().getEnumConstants();
   }

   private int f(com.duelsenjoyer.client.setting.Setting<?> var1) {
      int var2 = u(this.f_bv - this.f_bt - 12);
      int var3 = e(var1).length;
      return 24 + (var3 + var2 - 1) / var2 * 118 + 6;
   }

   private void c(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      Object[] var11 = e(var2);
      Object var12 = var2.get();
      boolean var13 = var7 >= this.f_bu && var7 < this.f_bw;
      int var14 = var4 + 6;
      this.c(var1, this.c(com.duelsenjoyer.client.Lang.a(var2.title), (var5 - var3) / 2), var3 + 10, var14, c(f_i, var10));
      String var15 = this.c(com.duelsenjoyer.client.Lang.a(var12.toString()), (var5 - var3) / 2 - 20);
      this.c(var1, var15, var5 - 10 - this.j(var15), var14, c(j(f_b), var10));
      if (var13 && a(var6, var7, var3, var4, var5, var4 + 24 - 2)) {
         this.f_I = com.duelsenjoyer.client.Lang.a(var2.description);
      }

      com.duelsenjoyer.client.module.render.Cosmetics.a(this.f_gv);
      int var16 = u(var5 - var3);
      byte var17 = 6;
      float var18 = (float)(var5 - var3 - (var16 - 1) * var17) / var16;
      byte var19 = 112;
      int var20 = var4 + 24;
      float var21 = this.f_aE * i();
      Matrix3x2fStack var22 = var1.pose();
      float var23 = (float)(var8 % 3600000L) / 1000.0F;

      for (int var24 = 0; var24 < var11.length; var24++) {
         Object var25 = var11[var24];
         float var26 = var3 + var24 % var16 * (var18 + var17);
         int var27 = var20 + var24 / var16 * (var19 + var17);
         float var28 = var26 + var18;
         if (var27 + var19 >= this.f_bu - 4 && var27 <= this.f_bw + 4) {
            Object[] var29 = this.f_gx
               .computeIfAbsent(
                  var25,
                  var0 -> new Object[]{new ClickGuiScreen.I_g("coshov", var0), new ClickGuiScreen.I_g("cossel", var0), new ClickGuiScreen.I_g("cospop", var0), new ClickGuiScreen.I_g("coschk", var0)}
               );
            boolean var30 = var25 == var12;
            boolean var31 = var13 && a(var6, var7, Math.round(var26), var27, Math.round(var28), var27 + var19);
            float var32 = this.a(var29[0], var31, 18.0F, 8.0F);
            float var33 = this.a(var29[1]).a(var30 ? 1.0F : 0.0F, 260.0F, 18.0F, var21);
            float var34 = c(var33);
            ClickGuiScreen.I_o var35 = this.a(var29[2]);
            float var36 = var35.b(0.0F, 320.0F, 13.0F, var21);
            float var37 = this.d(2.5F * var32);
            float var38 = var27 - var37;
            float var39 = var38 + var19;
            float var40 = g(11.0F);
            float var41 = (var26 + var28) / 2.0F;
            float var42 = (var38 + var39) / 2.0F;
            boolean var43 = Math.abs(var36) > 0.002F;
            if (var43) {
               float var44 = 1.0F + 0.07F * var36;
               var22.pushMatrix();
               var22.translate(var41, var42);
               var22.scale(var44, var44);
               var22.translate(-var41, -var42);
            }

            this.a(var1, var26, var38, var28, var39, var40, var32, var10);
            if (var34 > 0.01F) {
               this.a(var1, var41, var42, var18 * 0.62F, c(d(f_b, 0.2F * var34), var10));
               float var63 = 1.0F + 2.0F * var33;
               this.d(var1, var26 - var63, var38 - var63, var28 + var63, var39 + var63, var40 + var63, c(d(j(f_b), 0.85F * var34), var10));
            }

            this.a(
               var1,
               var26,
               var38,
               var28,
               var39,
               var40,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-15987436, f_b, 0.1F + 0.1F * var32 + 0.06F * var34), 0.62F), var10),
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_m, 0.06F), 0.55F), var10)
            );
            float var64 = var26 + 4.0F;
            float var45 = var38 + 4.0F;
            float var46 = var28 - 4.0F;
            float var47 = var38 + 82.0F;
            float var48 = g(8.0F);
            this.a(
               var1,
               var64,
               var45,
               var46,
               var47,
               var48,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16382193, f_b, 0.14F + 0.06F * var32), var10),
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16645627, f_m, 0.12F), var10)
            );
            this.a(var1, (var64 + var46) / 2.0F, var47 - 10.0F, (var46 - var64) * 0.42F, c(d(this.f_gv.f_a, 0.13F + 0.1F * var32 + 0.06F * var34), var10));
            float[] var49 = this.f_gy.computeIfAbsent(var25, var0 -> new float[]{0.6F});
            boolean var50 = var25 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_d;
            boolean var51 = var25 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_e;
            float var52 = var51 ? 2.576106F + 0.35F * (float)Math.sin(var23 * 0.4F + var24) : (var50 ? 1.25F : 0.55F * (float)Math.sin(var23 * 0.35F + var24));
            float var53 = var31 ? (var51 ? 2.8274333F : (var50 ? 1.1F : 0.25F)) : var52;
            var49[0] += (var53 - var49[0]) * Math.min(1.0F, this.f_aE * 4.0F);
            com.duelsenjoyer.client.module.render.Cosmetics.a(this.f_gu, var25, var23 + var24 * 1.3F, var49[0], var31, this.f_gv);
            float var54 = var47 - var45;
            boolean var55 = var25 instanceof com.duelsenjoyer.client.module.render.Cosmetics.I_c;
            float var56 = var54 / (var55 ? 29.0F : (var50 ? 40.0F : (var51 ? 44.0F : 46.0F)));
            e(var1).enableScissor(Math.round(var64) + 1, Math.round(var45) + 1, Math.round(var46) - 1, Math.round(var47) - 1);
            com.duelsenjoyer.client.util.QuadBatchRenderer var57 = com.duelsenjoyer.client.util.QuadBatchRenderer.a(var1, Math.max(64, this.f_gu.f_h));
            this.f_gw.f_a = var57;
            this.f_gw.f_b = var1;
            this.f_gw.f_c = c(var10);
            this.f_gu.a(this.f_gw, (var64 + var46) / 2.0F, var55 ? var47 + 19.5F * var56 : var47 - var54 * 0.12F, var56);
            var57.b(var1);
            this.f_gw.f_a = null;
            this.f_gw.f_b = null;
            e(var1).disableScissor();
            this.d(var1, var64, var45, var46, var47, var48, c(d(-1, 0.07F + 0.05F * var32), var10));
            this.d(
               var1,
               var26,
               var38,
               var28,
               var39,
               var40,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, Math.max(var32, var34)), 0.08F + 0.14F * var32 + 0.35F * var34), var10)
            );
            int var58 = Math.round(var38) + 82 + 5;
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(var25.toString()), Math.round(var18) - 18),
               Math.round(var26) + 8,
               var58,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, Math.max(var32, var34)), var10)
            );
            String var59 = com.duelsenjoyer.client.module.render.Cosmetics.b(var25);
            this.a(
               var1,
               this.b(com.duelsenjoyer.client.Lang.a(var59), Math.round(var18) - 14),
               Math.round(var26) + 8,
               var58 + 12,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var32), var10)
            );
            float var60 = this.a(var29[3]).a(var30 ? 1.0F : 0.0F, 420.0F, 17.0F, var21);
            if (var60 > 0.02F) {
               float var61 = var46 - 8.0F;
               float var62 = var45 + 8.0F;
               this.a(var1, var61, var62, 11.0F * var60, c(d(f_b, 0.45F * c(var60)), var10));
               var22.pushMatrix();
               var22.translate(var61, var62);
               var22.scale(Math.max(0.0F, var60), Math.max(0.0F, var60));
               var22.translate(-var61, -var62);
               this.b(var1, var61, var62, 6.0F, c(d(f_b, c(var60)), var10));
               var22.popMatrix();
               this.b(var1, "check", var61, var62, 8.0F, Math.max(0.0F, var60), c(d(-1, c(var60)), var10));
            }

            if (var43) {
               var22.popMatrix();
            }

            if (var31) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var59);
            }

            this.b(Math.round(var26), var27, Math.round(var28), var27 + var19, var26, var38, var28, var39, var40, var6x -> {
               if (var6x == 1) {
                  var2.reset();
                  a("off", 0.85F, 0.9F);
               } else if (var2.get() != var25) {
                  ((com.duelsenjoyer.client.setting.Setting)var2).set(var25);
                  var35.f_b += 14.0F;
                  this.c(var41, var42);
                  a("on");
               } else {
                  var35.f_b += 7.0F;
                  a("click");
               }
            });
         }
      }
   }

   private static boolean m(Object var0) {
      return var0 instanceof com.duelsenjoyer.client.setting.EnumSetting var1 && "kill-effect".equals(var1.name) && var1.get() != null;
   }

   private static boolean n(Object var0) {
      return var0 instanceof com.duelsenjoyer.client.setting.BoolSetting var1 && "kill-preview".equals(var1.name);
   }

   private Object[] g(com.duelsenjoyer.client.setting.Setting<?> var1) {
      Class var2 = ((Enum)var1.get()).getDeclaringClass();
      if (var2 != this.f_gH) {
         this.f_gH = var2;
         Object[] var3 = var2.getEnumConstants();
         this.f_gI = var3 == null ? new Object[0] : var3;
      }

      return this.f_gI;
   }

   private int h(com.duelsenjoyer.client.setting.Setting<?> var1) {
      int var2 = s(this.f_bv - this.f_bt - 12);
      int var3 = this.g(var1).length;
      return 24 + (var3 + var2 - 1) / var2 * 98 + 6;
   }

   private static String o(String var0) {
      return switch (var0) {
         case "Lightning" -> "A bolt strikes them down";
         case "SoulAscend" -> "Their spirit drifts upward";
         case "Shatter" -> "Breaks apart like glass";
         case "Firework" -> "Rockets burst in your colours";
         case "BlackHole" -> "Swallowed by a tiny void";
         case "PetalStorm" -> "A rose blooms, petals swirl";
         case "Disintegrate" -> "Crumbles into flying pixels";
         case "Eliminated" -> "Shockwave and their name";
         case "HaloWings" -> "Angel wings carry them off";
         case "ThemeSpecial" -> "Uses your theme's motif";
         case "Random" -> "A different one every kill";
         default -> "";
      };
   }

   private void d(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      Object[] var11 = this.g(var2);
      Object var12 = var2.get();
      boolean var13 = var7 >= this.f_bu && var7 < this.f_bw;
      int var14 = var4 + 6;
      this.c(var1, this.c(com.duelsenjoyer.client.Lang.a(var2.title), (var5 - var3) / 2), var3 + 10, var14, c(f_i, var10));
      String var15 = this.c(com.duelsenjoyer.client.Lang.a(o(var12)), (var5 - var3) / 2 - 20);
      this.c(var1, var15, var5 - 10 - this.j(var15), var14, c(j(f_b), var10));
      if (var13 && a(var6, var7, var3, var4, var5, var4 + 24 - 2)) {
         this.f_I = com.duelsenjoyer.client.Lang.a(var2.description);
      }

      int var16 = s(var5 - var3);
      byte var17 = 6;
      float var18 = (float)(var5 - var3 - (var16 - 1) * var17) / var16;
      byte var19 = 92;
      int var20 = var4 + 24;
      float var21 = this.f_aE * i();
      Matrix3x2fStack var22 = var1.pose();
      long var23 = 3400L;

      for (int var25 = 0; var25 < var11.length; var25++) {
         Object var26 = var11[var25];
         float var27 = var3 + var25 % var16 * (var18 + var17);
         int var28 = var20 + var25 / var16 * (var19 + var17);
         float var29 = var27 + var18;
         if (var28 + var19 >= this.f_bu - 4 && var28 <= this.f_bw + 4) {
            Object[] var30 = this.f_gG
               .computeIfAbsent(
                  var26, var0 -> new Object[]{new ClickGuiScreen.I_g("kfhov", var0), new ClickGuiScreen.I_g("kfsel", var0), new ClickGuiScreen.I_g("kfpop", var0), new ClickGuiScreen.I_g("kfchk", var0)}
               );
            String var31 = ((Enum)var26).name();
            boolean var32 = var26 == var12;
            boolean var33 = var13 && a(var6, var7, Math.round(var27), var28, Math.round(var29), var28 + var19);
            float var34 = this.a(var30[0], var33, 18.0F, 8.0F);
            float var35 = this.a(var30[1]).a(var32 ? 1.0F : 0.0F, 260.0F, 18.0F, var21);
            float var36 = c(var35);
            ClickGuiScreen.I_o var37 = this.a(var30[2]);
            float var38 = var37.b(0.0F, 320.0F, 13.0F, var21);
            float var39 = this.d(2.5F * var34);
            float var40 = var28 - var39;
            float var41 = var40 + var19;
            float var42 = g(11.0F);
            float var43 = (var27 + var29) / 2.0F;
            float var44 = (var40 + var41) / 2.0F;
            boolean var45 = Math.abs(var38) > 0.002F;
            if (var45) {
               float var46 = 1.0F + 0.07F * var38;
               var22.pushMatrix();
               var22.translate(var43, var44);
               var22.scale(var46, var46);
               var22.translate(-var43, -var44);
            }

            this.a(var1, var27, var40, var29, var41, var42, var34, var10);
            if (var36 > 0.01F) {
               this.a(var1, var43, var44, var18 * 0.62F, c(d(f_b, 0.2F * var36), var10));
               float var60 = 1.0F + 2.0F * var35;
               this.d(var1, var27 - var60, var40 - var60, var29 + var60, var41 + var60, var42 + var60, c(d(j(f_b), 0.85F * var36), var10));
            }

            this.a(
               var1,
               var27,
               var40,
               var29,
               var41,
               var42,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-15987436, f_b, 0.1F + 0.1F * var34 + 0.06F * var36), 0.62F), var10),
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-16777216, f_m, 0.06F), 0.55F), var10)
            );
            float var61 = var27 + 4.0F;
            float var47 = var40 + 4.0F;
            float var48 = var29 - 4.0F;
            float var49 = var40 + 60.0F;
            float var50 = g(8.0F);
            this.a(
               var1,
               var61,
               var47,
               var48,
               var49,
               var50,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16382193, f_b, 0.14F + 0.06F * var34), var10),
               c(com.duelsenjoyer.client.theme.ThemeManager.a(-16645627, f_m, 0.12F), var10)
            );
            this.a(var1, (var61 + var48) / 2.0F, var49 - 6.0F, (var48 - var61) * 0.42F, c(d(f_b, 0.12F + 0.08F * var34), var10));
            long var51 = var8 + var25 * 263L;
            float var53 = (float)Math.floorMod(var51, var23) / 1000.0F;
            int var54 = (int)Math.floorDiv(var51, var23);
            e(var1).enableScissor(Math.round(var61) + 1, Math.round(var47) + 1, Math.round(var48) - 1, Math.round(var49) - 1);
            this.a(var1, var31, var61, var47, var48, var49, var53, var10, var25 * 977 + 13, var54);
            e(var1).disableScissor();
            this.d(var1, var61, var47, var48, var49, var50, c(d(-1, 0.07F + 0.05F * var34), var10));
            this.d(
               var1,
               var27,
               var40,
               var29,
               var41,
               var42,
               c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, Math.max(var34, var36)), 0.08F + 0.14F * var34 + 0.35F * var36), var10)
            );
            int var55 = Math.round(var40) + 60 + 5;
            this.c(
               var1,
               this.c(com.duelsenjoyer.client.Lang.a(o(var26)), Math.round(var18) - 18),
               Math.round(var27) + 8,
               var55,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, Math.max(var34, var36)), var10)
            );
            String var56 = o(var31);
            this.a(
               var1,
               this.b(com.duelsenjoyer.client.Lang.a(var56), Math.round(var18) - 14),
               Math.round(var27) + 8,
               var55 + 12,
               c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var34), var10)
            );
            float var57 = this.a(var30[3]).a(var32 ? 1.0F : 0.0F, 420.0F, 17.0F, var21);
            if (var57 > 0.02F) {
               float var58 = var48 - 8.0F;
               float var59 = var47 + 8.0F;
               this.a(var1, var58, var59, 11.0F * var57, c(d(f_b, 0.45F * c(var57)), var10));
               var22.pushMatrix();
               var22.translate(var58, var59);
               var22.scale(Math.max(0.0F, var57), Math.max(0.0F, var57));
               var22.translate(-var58, -var59);
               this.b(var1, var58, var59, 6.0F, c(d(f_b, c(var57)), var10));
               var22.popMatrix();
               this.b(var1, "check", var58, var59, 8.0F, Math.max(0.0F, var57), c(d(-1, c(var57)), var10));
            }

            if (var45) {
               var22.popMatrix();
            }

            if (var33) {
               this.f_I = com.duelsenjoyer.client.Lang.a(var56);
            }

            this.b(Math.round(var27), var28, Math.round(var29), var28 + var19, var27, var40, var29, var41, var42, var6x -> {
               if (var6x == 1) {
                  var2.reset();
                  a("off", 0.85F, 0.9F);
               } else if (var2.get() != var26) {
                  ((com.duelsenjoyer.client.setting.Setting)var2).set(var26);
                  var37.f_b += 14.0F;
                  this.c(var43, var44);
                  a("on");
               } else {
                  var37.f_b += 7.0F;
                  a("click");
               }
            });
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.BoolSetting var2, int var3, int var4, int var5, int var6, int var7, long var8, float var10) {
      int var11 = var4 + 20;
      boolean var12 = a(var6, var7, var3, var4, var5, var11) && var7 >= this.l() && var7 < this.m();
      float var13 = this.a(new ClickGuiScreen.I_g("row", var2), var12, 18.0F, 8.0F);
      if (var13 > 0.01F) {
         this.c(var1, var3, var4, var5, var11, g(7.0F), c(d(-1, 0.05F * var13), var10), c(d(-1, 0.015F * var13), var10));
      }

      this.c(var1, this.c(com.duelsenjoyer.client.Lang.a(var2.title), var5 - var3 - 150), var3 + 10, var4 + 6, c(f_i, var10));
      String var14 = com.duelsenjoyer.client.Lang.a("Play in world");
      int var15 = this.b(var14) + 30;
      int var16 = var5 - 10;
      int var17 = var16 - var15;
      float var18 = this.a(new ClickGuiScreen.I_g("kfplay", var2), var12, 16.0F, 7.0F);
      this.a(var1, (var17 + var16) / 2.0F, var4 + 11.0F, var15 * 0.55F, c(d(f_b, 0.1F + 0.16F * var18), var10));
      this.c(
         var1,
         var17,
         var4 + 1,
         var16,
         var11 - 1,
         g(9.0F),
         c(d(f_b, 0.3F + 0.25F * var18), var10),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.6F), 0.22F + 0.2F * var18), var10)
      );
      this.d(var1, var17, var4 + 1, var16, var11 - 1, g(9.0F), c(d(j(f_b), 0.25F + 0.4F * var18), var10));
      float var19 = var17 + 10.0F + 1.0F * var18;
      float var20 = var4 + 10.0F;
      int var21 = c(com.duelsenjoyer.client.theme.ThemeManager.a(j(f_b), -1, 0.5F + 0.5F * var18), var10);
      a(var1, var19 - 2.5F, var20 - 4.0F, var19 - 2.5F, var20 + 4.0F, var19 + 4.0F, var20, var19 + 4.0F, var20, var21, var21, var21, var21);
      this.a(var1, var14, var17 + 18, var4 + 6, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, 0.5F + 0.5F * var18), var10));
      if (var12) {
         this.f_I = com.duelsenjoyer.client.Lang.a(var2.description);
      }

      this.b(var3, var4, var5, var11, var3, var4, var5, var11, g(7.0F), var1x -> {
         if (var1x == 0) {
            var2.set(true);
            a("open");
         }
      });
   }

   private static float m(float var0) {
      var0 = c(var0);
      return var0 < 0.5F ? 4.0F * var0 * var0 * var0 : 1.0F - (float)Math.pow(-2.0F * var0 + 2.0F, 3.0) / 2.0F;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5, float var6, float var7) {
      if (!(var7 <= 0.01F)) {
         int var8 = c(com.duelsenjoyer.client.theme.ThemeManager.a(-1054217, var5, var6), var7);
         int var9 = c(com.duelsenjoyer.client.theme.ThemeManager.a(-4669482, var5, var6), var7);
         int var10 = c(com.duelsenjoyer.client.theme.ThemeManager.a(-6379841, var5, var6), var7);
         int var11 = c(com.duelsenjoyer.client.theme.ThemeManager.a(-10195832, var5, var6), var7);
         int var12 = c(com.duelsenjoyer.client.theme.ThemeManager.a(-15065814, var5, var6 * 0.5F), var7);
         this.g(var1, var2 - 4.0F * var4, var3 - 12.0F * var4, var2 - 0.3F * var4, var3, 0.6F, var11);
         this.g(var1, var2 + 0.3F * var4, var3 - 12.0F * var4, var2 + 4.0F * var4, var3, 0.6F, var11);
         this.g(var1, var2 - 8.0F * var4, var3 - 24.0F * var4, var2 - 4.4F * var4, var3 - 13.0F * var4, 0.6F, var10);
         this.g(var1, var2 + 4.4F * var4, var3 - 24.0F * var4, var2 + 8.0F * var4, var3 - 13.0F * var4, 0.6F, var10);
         this.g(var1, var2 - 4.0F * var4, var3 - 24.4F * var4, var2 + 4.0F * var4, var3 - 12.0F * var4, 0.6F, var9);
         this.g(var1, var2 - 4.0F * var4, var3 - 32.6F * var4, var2 + 4.0F * var4, var3 - 24.8F * var4, 1.1F, var8);
         this.g(var1, var2 - 2.6F * var4, var3 - 29.4F * var4, var2 - 1.2F * var4, var3 - 27.8F * var4, 0.0F, var12);
         this.g(var1, var2 + 1.2F * var4, var3 - 29.4F * var4, var2 + 2.6F * var4, var3 - 27.8F * var4, 0.0F, var12);
      }
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> 24 != 0) {
         Matrix3x2fStack var7 = var1.pose();
         var7.pushMatrix();
         var7.translate(var2, var3);
         var7.scale(1.0F / (float)Math.sqrt(var5), var5);
         this.g(var1, -4.0F * var4, -12.0F * var4, -0.3F * var4, 0.0F, 0.8F, var6);
         this.g(var1, 0.3F * var4, -12.0F * var4, 4.0F * var4, 0.0F, 0.8F, var6);
         this.g(var1, -8.0F * var4, -24.0F * var4, -4.4F * var4, -13.0F * var4, 0.8F, var6);
         this.g(var1, 4.4F * var4, -24.0F * var4, 8.0F * var4, -13.0F * var4, 0.8F, var6);
         this.g(var1, -4.0F * var4, -24.4F * var4, 4.0F * var4, -12.0F * var4, 0.8F, var6);
         this.g(var1, -4.0F * var4, -32.6F * var4, 4.0F * var4, -24.8F * var4, 1.4F, var6);
         var7.popMatrix();
      }
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      if (!(var4 <= 0.0F) && !(var4 >= var5)) {
         float var11 = var4 / var5;
         float var12 = var6 + (var7 - var6) * e(var11);
         Matrix3x2fStack var13 = var1.pose();
         var13.pushMatrix();
         var13.translate(var2, var3);
         var13.scale(1.0F, var8);
         this.a(var1, 0.0F, 0.0F, var12, 1.3F, c(d(var9, (1.0F - var11) * (1.0F - var11)), var10));
         var13.popMatrix();
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      float var15
   ) {
      if (!(var11 <= 0.0F) && !(var11 >= var12)) {
         float var16 = 2.2F;

         for (int var17 = 0; var17 < var2; var17++) {
            float var18 = t(var3 + var17 * 31);
            float var19 = t(var3 + var17 * 31 + 7);
            float var20 = t(var3 + var17 * 31 + 13);
            float var21 = (float)(6.283185307179586 * (var17 + var18 * 0.6) / var2);
            float var22 = var7 + (var8 - var7) * var19;
            float var23 = (float)Math.cos(var21) * var22;
            float var24 = (float)Math.sin(var21) * var22 - var9;
            float var25 = var11 * (0.85F + 0.3F * var20);
            float var26 = (1.0F - (float)Math.exp(-var16 * var25)) / var16;
            float var27 = var4 + var23 * var26;
            float var28 = var5 + var24 * var26 + 0.5F * var10 * var25 * var25;
            float var29 = (float)Math.exp(-var16 * var25);
            float var30 = var23 * var29;
            float var31 = var24 * var29 + var10 * var25;
            if (var28 > var6) {
               var28 = var6;
               var31 = 0.0F;
            }

            float var32 = 1.0F - var25 / var12;
            if (var32 > 0.01F) {
               this.b(
                  var1,
                  var27,
                  var28,
                  var27 - var30 * 0.035F,
                  var28 - var31 * 0.035F,
                  1.3F,
                  c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var13, var14, var18), var32), var15)
               );
            }
         }
      }
   }

   private static boolean e(int var0, int var1) {
      return var1 >= 4 && var1 < 10 ? true : var0 >= 2 && var0 <= 5;
   }

   private void a(GuiGraphicsExtractor var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      float var11 = (var3 + var5) / 2.0F;
      float var12 = var6 - 9.0F;
      float var13 = 0.92F;
      float var14 = var5 - var3;
      int var15 = f_b;
      int var16 = f_m;
      byte var17 = -1;
      this.a(var1, var11 - var14 * 0.42F, var12 + 0.5F, var11, var12 + 0.5F, 0.8F, 0.8F, c(d(var17, 0.0F), var8), c(d(var17, 0.14F), var8));
      this.a(var1, var11, var12 + 0.5F, var11 + var14 * 0.42F, var12 + 0.5F, 0.8F, 0.8F, c(d(var17, 0.14F), var8), c(d(var17, 0.0F), var8));
      if ("Random".equals(var2)) {
         String var67 = f_gF[Math.floorMod(var10 * 7 + 3, f_gF.length)];
         this.a(var1, var67, var3, var4, var5, var6, var7, var8, var9, var10);
         float var68 = var3 + 9.0F;
         float var70 = var4 + 9.0F;
         this.a(var1, var68, var70, 9.0F, c(d(var16, 0.35F), var8));
         this.b(var1, var68, var70, 5.5F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var16, 0.5F), 0.95F), var8));
         this.c(var1, "?", var68, var70, 0.85F, (float)Math.sin(var7 * 3.0F) * 0.25F, c(var17, var8));
      } else {
         float var18 = var7 - 0.55F;
         float var19 = c((var7 - 2.95F) / 0.4F);
         if (var18 < 0.0F) {
            float var69 = c(1.0F - Math.abs(var18 + 0.07F) / 0.07F);
            this.a(var1, var11, var12, var13, -45730, 0.55F * var69, var8);
         } else {
            switch (var2) {
               case "Lightning":
                  float var78;
                  if (var18 < 0.05F) {
                     var78 = 1.0F;
                  } else if (var18 < 0.09F) {
                     var78 = 0.15F;
                  } else if (var18 < 0.4F) {
                     var78 = (float)Math.exp(-(var18 - 0.09F) * 6.0F);
                  } else if (var18 >= 0.42F && var18 < 0.7F) {
                     var78 = 0.85F * (float)Math.exp(-(var18 - 0.42F) * 9.0F);
                  } else {
                     var78 = 0.0F;
                  }

                  float var86 = (float)Math.exp(-var18 * 7.0F);
                  this.g(var1, var3, var4, var5, var6, 0.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.6F), 0.28F * var86), var8));
                  float var96 = c(var18 / 0.12F);
                  float var105 = c((var18 - 0.55F) / 0.45F);
                  this.a(var1, var11, var12, var13, -15461349, 0.85F * var96, var8 * (1.0F - var105));

                  for (int var114 = 0; var114 < 10; var114++) {
                     float var127 = var18 - 0.55F - var114 * 0.03F;
                     if (var127 > 0.0F && var127 < 1.0F) {
                        float var138 = t(var9 + var114 * 5);
                        float var151 = var11 + (var138 - 0.5F) * 13.0F + var127 * 7.0F * (t(var9 + var114 * 5 + 1) - 0.3F);
                        float var164 = var12 - t(var9 + var114 * 5 + 2) * 28.0F * var13 - var127 * 9.0F;
                        this.g(var1, var151 - 0.7F, var164 - 0.7F, var151 + 0.7F, var164 + 0.7F, 0.0F, c(d(-12961210, 0.9F * (1.0F - var127)), var8));
                     }
                  }

                  float var115 = var12 - 26.0F * var13;
                  if (var78 > 0.01F) {
                     int var128 = var18 >= 0.42F ? 91 : 17;
                     float var139 = var11 + (t(var9 * 7 + var128) - 0.5F) * 18.0F;
                     float var152 = var139;
                     float var165 = var4;

                     for (int var177 = 1; var177 <= 8; var177++) {
                        float var189 = var177 / 8.0F;
                        float var199 = var177 < 8 ? (t(var9 * 13 + var128 + var177) - 0.5F) * 10.0F * (float)Math.sin(3.141592653589793 * var189) : 0.0F;
                        float var206 = var139 + (var11 - var139) * var189 + var199;
                        float var212 = var4 + (var115 - var4) * var189;
                        this.a(var1, var152, var165, var206, var212, 5.5F, 5.5F, c(d(var15, 0.35F * var78), var8), c(d(var15, 0.35F * var78), var8));
                        this.a(var1, var152, var165, var206, var212, 1.5F, 1.5F, c(d(var17, var78), var8), c(d(var17, var78), var8));
                        if (var177 == 3) {
                           float var217 = var206 + (t(var9 + var128 + 40) < 0.5F ? -9.0F : 9.0F);
                           this.a(
                              var1,
                              var206,
                              var212,
                              var217,
                              var212 + 9.0F,
                              1.0F,
                              0.3F,
                              c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var17, var16, 0.4F), 0.8F * var78), var8),
                              c(d(var16, 0.3F * var78), var8)
                           );
                        }

                        var152 = var206;
                        var165 = var212;
                     }

                     this.a(var1, var11, var115, 14.0F, c(d(var15, 0.6F * var78), var8));
                  }

                  this.a(var1, var11, var12, var18, 0.7F, 4.0F, 20.0F, 0.3F, var15, var8);
                  this.a(var1, 12, var9 + 3, var11, var115, var12, 30.0F, 60.0F, 20.0F, 240.0F, var18, 0.8F, var17, var15, var8);
                  break;
               case "SoulAscend":
                  float var77 = c(var18 / 0.5F);
                  this.a(var1, var11, var12, var13, -14013126, 0.6F * var77, var8 * (1.0F - 0.75F * var77) * (1.0F - c((var18 - 1.4F) / 0.5F)));
                  float var85 = m((var18 - 0.1F) / 1.9F) * 30.0F;
                  float var95 = c(var18 / 0.3F);
                  float var104 = 1.0F - c((var18 - 1.2F) / 0.8F);
                  float var113 = var85 / 30.0F;
                  float var126 = (float)Math.sin(var18 * 3.4F) * 1.6F;
                  int var137 = com.duelsenjoyer.client.theme.ThemeManager.a(j(var15), var17, 0.35F);
                  this.a(var1, var11 + var126, var12 - 16.0F * var13 - var85, 22.0F, c(d(var15, 0.35F * var95 * var104), var8));

                  for (int var149 = 2; var149 >= 1; var149--) {
                     this.b(
                        var1,
                        var11 + var126,
                        var12 - var85 + var149 * 4.0F * var113,
                        var13,
                        1.0F + 0.2F * var113,
                        c(d(var137, 0.15F * var95 * var104 / var149), var8)
                     );
                  }

                  this.b(var1, var11 + var126, var12 - var85, var13, 1.0F + 0.22F * var113, c(d(var137, 0.7F * var95 * var104), var8));

                  for (int var150 = 0; var150 < 10; var150++) {
                     float var163 = var18 - var150 * 0.07F;
                     if (var163 > 0.0F && var163 < 1.6F) {
                        float var176 = t(var9 + var150 * 17);
                        float var188 = var150 * 2.3F + var163 * (3.5F + var176 * 2.0F);
                        float var198 = 7.0F + 3.0F * (float)Math.sin(var150);
                        float var205 = var11 + (float)Math.cos(var188) * var198;
                        float var211 = var12 - 6.0F - var163 * (16.0F + 10.0F * var176) - var163 * var163 * 6.0F;
                        float var216 = c(var163 / 0.2F) * (1.0F - var163 / 1.6F);
                        this.a(var1, var205, var211, 3.2F, c(d(var16, 0.5F * var216), var8));
                        this.b(var1, var205, var211, 0.8F, c(d(var17, var216), var8));
                     }
                  }

                  this.a(var1, var11, var12, var18, 1.0F, 3.0F, 16.0F, 0.3F, var16, var8);
                  break;
               case "Shatter":
                  float var76 = 0.25F;
                  float var84 = var12 - 18.0F * var13;
                  if (var18 < var76) {
                     float var93 = var18 / var76;
                     this.a(var1, var11, var12, var13, com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.6F), 0.25F + 0.5F * var93, var8);
                     int var102 = c(d(var17, 0.6F + 0.4F * var93), var8);

                     for (int var111 = 0; var111 < 2; var111++) {
                        float var124 = var11;
                        float var135 = var84;

                        for (int var147 = 0; var147 < 4 && var147 < var93 * 4.0F + 0.5F; var147++) {
                           float var161 = var124 + (var111 == 0 ? 2.2F : -2.2F) + (t(var9 + var111 * 9 + var147) - 0.5F) * 2.0F;
                           float var174 = var135 + (var111 == 0 ? -3.5F : 3.5F);
                           this.a(var1, var124, var135, var161, var174, 0.8F, 0.8F, var102, var102);
                           var124 = var161;
                           var135 = var174;
                        }
                     }
                  } else {
                     float var94 = var18 - var76;
                     this.a(
                        var1,
                        var11,
                        var84,
                        20.0F * (0.6F + 0.4F * c(var94 / 0.3F)),
                        c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.3F), 0.7F * (float)Math.exp(-var94 * 6.0F)), var8)
                     );
                     this.a(var1, var11, var84, var94, 0.6F, 2.0F, 20.0F, 1.0F, j(var15), var8);
                     float var103 = 1.0F - c((var94 - 1.3F) / 0.5F);
                     int var112 = com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.5F);
                     d();

                     try {
                        for (int var125 = 0; var125 < 4; var125++) {
                           for (int var136 = 0; var136 < 8; var136++) {
                              boolean var148 = var136 >= 2 && var136 < 5 ? true : var125 == 1 || var125 == 2;
                              if (var148) {
                                 float var162 = var11 + (var125 * 4.0F - 6.0F) * var13;
                                 float var175 = var12 - (30.0F - var136 * 4.0F) * var13;

                                 for (int var187 = 0; var187 < 2; var187++) {
                                    int var197 = var9 + (var125 * 8 + var136) * 2 + var187;
                                    float var204 = t(var197 * 3);
                                    float var210 = t(var197 * 3 + 1);
                                    float var215 = t(var197 * 3 + 2);
                                    float var219 = var187 == 0 ? -0.67F * var13 : 0.67F * var13;
                                    float var220 = var162 + var219;
                                    float var221 = var175 + var219;
                                    float var222 = var220 - var11;
                                    float var41 = var221 - var84;
                                    float var42 = (float)Math.sqrt(var222 * var222 + var41 * var41) + 0.01F;
                                    float var43 = var222 / var42 * (35.0F + 30.0F * var204) + (var210 - 0.5F) * 20.0F;
                                    float var44 = var41 / var42 * (25.0F + 20.0F * var204) * 0.6F - (40.0F + 40.0F * var215);
                                    float var45 = Math.max(0.0F, var94 - var42 * 0.004F);
                                    float var46 = var220 + var43 * var45;
                                    float var47 = var221 + var44 * var45 + 130.0F * var45 * var45;
                                    float var48 = (var210 - 0.5F) * 14.0F * var45;
                                    if (var47 > var12 - 0.8F) {
                                       var47 = var12 - 0.8F;
                                    }

                                    float var49 = (float)Math.cos(var48) * 2.0F * var13;
                                    float var50 = (float)Math.sin(var48) * 2.0F * var13;
                                    float var51;
                                    float var52;
                                    float var53;
                                    float var54;
                                    float var55;
                                    float var56;
                                    if (var187 == 0) {
                                       var51 = -1.33F;
                                       var52 = -1.33F;
                                       var53 = 0.67F;
                                       var54 = -1.33F;
                                       var55 = -1.33F;
                                       var56 = 0.67F;
                                    } else {
                                       var51 = 1.33F;
                                       var52 = -0.67F;
                                       var53 = 1.33F;
                                       var54 = 1.33F;
                                       var55 = -0.67F;
                                       var56 = 1.33F;
                                    }

                                    float var57 = (float)Math.pow(Math.abs(Math.sin(var48 * 1.3F + var197)), 6.0);
                                    int var58 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var112, var17, 0.6F * var57), 0.82F * var103), var8);
                                    a(
                                       var1,
                                       var46 + var51 * var49 - var52 * var50,
                                       var47 + var51 * var50 + var52 * var49,
                                       var46 + var53 * var49 - var54 * var50,
                                       var47 + var53 * var50 + var54 * var49,
                                       var46 + var55 * var49 - var56 * var50,
                                       var47 + var55 * var50 + var56 * var49,
                                       var46 + var55 * var49 - var56 * var50,
                                       var47 + var55 * var50 + var56 * var49,
                                       var58,
                                       var58,
                                       var58,
                                       var58
                                    );
                                 }
                              }
                           }
                        }
                     } finally {
                        c(var1);
                     }
                  }
                  break;
               case "Firework":
                  float var75 = c(var18 / 0.35F);
                  this.a(var1, var11, var12, var13, var15, 0.6F * var75, var8 * (1.0F - var75));

                  for (int var83 = 0; var83 < 3; var83++) {
                     float var92 = var83 * 0.13F;
                     float var101 = var92 + 0.5F;
                     float var110 = var11 + (var83 - 1) * var14 * 0.26F;
                     float var123 = var4 + 12.0F + var83 % 2 * 6.0F;
                     int var134 = var83 == 0 ? var15 : (var83 == 1 ? var16 : com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.5F));
                     if (var18 > var92 && var18 < var101) {
                        float var145 = e((var18 - var92) / (var101 - var92));
                        float var159 = e(Math.max(0.0F, (var18 - var92 - 0.1F) / (var101 - var92)));
                        float var172 = var12 - 14.0F * var13;
                        float var185 = var11 + (var110 - var11) * var145;
                        float var195 = var172 + (var123 - var172) * var145;
                        float var203 = var11 + (var110 - var11) * var159;
                        float var209 = var172 + (var123 - var172) * var159;
                        this.b(var1, var185, var195, var203, var209, 1.6F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var134, var17, 0.4F), 0.9F), var8));
                        this.a(var1, var185, var195, 2.2F, 0.0F, var134, 1.0F, var8);
                     }

                     float var146 = var18 - var101;
                     if (var146 > 0.0F) {
                        this.a(
                           var1,
                           var110,
                           var123,
                           16.0F,
                           c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var134, var17, 0.3F), 0.7F * (float)Math.exp(-var146 * 6.0F)), var8)
                        );
                        this.a(
                           var1,
                           16,
                           var9 + var83 * 100,
                           var110,
                           var123,
                           9999.0F,
                           26.0F,
                           34.0F,
                           0.0F,
                           18.0F,
                           var146,
                           1.3F,
                           var134,
                           com.duelsenjoyer.client.theme.ThemeManager.a(var134, var17, 0.4F),
                           var8
                        );
                        if (var146 < 1.3F) {
                           float var160 = (1.0F - (float)Math.exp(-var146 * 3.0F)) * 16.0F;

                           for (int var173 = 0; var173 < 6; var173++) {
                              float var186 = var173 * 1.047F + var83;
                              float var196 = 0.5F + 0.5F * (float)Math.sin(var146 * 26.0F + var173 * 2.0F);
                              this.a(
                                 var1,
                                 var110 + (float)Math.cos(var186) * var160,
                                 var123 + (float)Math.sin(var186) * var160 + var146 * var146 * 6.0F,
                                 1.6F,
                                 0.0F,
                                 var17,
                                 var196 * (1.0F - var146 / 1.3F),
                                 var8
                              );
                           }
                        }
                     }
                  }
                  break;
               case "BlackHole":
                  float var74 = 1.3F;
                  float var82 = var12 - 18.0F * var13;
                  float var91 = var18 < var74 ? 7.5F * l(c(var18 / 0.4F)) : 7.5F * Math.max(0.0F, 1.0F - (var18 - var74) / 0.1F);
                  Matrix3x2fStack var100 = var1.pose();
                  if (var91 > 0.2F) {
                     this.a(var1, var11, var82, var91 * 3.2F, c(d(-16777216, 0.65F), var8));
                     var100.pushMatrix();
                     var100.translate(var11, var82);
                     var100.rotate(-0.3F);
                     var100.scale(1.0F, 0.32F);
                     this.a(var1, 0.0F, 0.0F, var91 * 2.6F, c(d(var15, 0.3F), var8));
                     this.a(var1, 0.0F, 0.0F, var91 * 2.1F, 1.6F, c(d(var16, 0.8F), var8));
                     var100.popMatrix();
                  }

                  float var109 = 1.0F - m(var18 / 0.95F);
                  if (var109 > 0.01F) {
                     float var120 = var12 - 16.0F * var13;
                     var100.pushMatrix();
                     var100.translate(var11, var82 + (var120 - var82) * var109);
                     var100.rotate((1.0F - var109) * (1.0F - var109) * 7.0F);
                     var100.scale(var109, var109);
                     this.a(var1, 0.0F, 16.0F * var13, var13, var15, 0.5F * (1.0F - var109), var8 * Math.min(1.0F, var109 * 1.5F));
                     var100.popMatrix();
                  }

                  if (var91 > 0.2F) {
                     this.b(var1, var11, var82, var91, c(-16448760, var8));
                     this.a(var1, var11, var82, var91 * 1.15F, 1.0F, c(d(j(var15), 0.9F), var8));
                  }

                  if (var18 < var74) {
                     for (int var121 = 0; var121 < 14; var121++) {
                        float var133 = (var18 * 1.1F + var121 / 14.0F) % 1.0F;
                        float var144 = 28.0F * (1.0F - var133) + var91;
                        float var158 = var121 * 2.4F + var133 * 5.0F;
                        float var171 = Math.max(0.0F, var133 - 0.06F);
                        float var184 = 28.0F * (1.0F - var171) + var91;
                        float var194 = var121 * 2.4F + var171 * 5.0F;
                        float var202 = c(var133 / 0.2F) * Math.min(1.0F, var18 / 0.3F);
                        this.b(
                           var1,
                           var11 + (float)Math.cos(var158) * var144,
                           var82 + (float)Math.sin(var158) * var144 * 0.55F,
                           var11 + (float)Math.cos(var194) * var184,
                           var82 + (float)Math.sin(var194) * var184 * 0.55F,
                           1.1F,
                           c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var16, var17, 0.3F), 0.85F * var202), var8)
                        );
                     }
                  }

                  float var122 = var18 - var74;
                  if (var122 > 0.0F) {
                     this.a(var1, var11, var82, 24.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.5F), 0.9F * (float)Math.exp(-var122 * 6.0F)), var8));
                     this.a(var1, var11, var82, var122, 0.8F, 3.0F, 30.0F, 1.0F, var15, var8);
                     this.a(var1, var11, var12, var122, 0.9F, 4.0F, 34.0F, 0.3F, var16, var8);
                     this.a(var1, 14, var9, var11, var82, var12, 30.0F, 50.0F, 0.0F, 0.0F, var122, 0.7F, var15, var17, var8);
                  }
                  break;
               case "PetalStorm":
                  float var73 = c(var18 / 0.6F);
                  this.a(var1, var11, var12, var13, var15, 0.7F * var73, var8 * (1.0F - var73));
                  float var81 = l(c(var18 / 0.5F)) * (1.0F - c((var18 - 1.9F) / 0.4F));
                  if (var81 > 0.01F) {
                     this.a(var1, var11, var12 - 2.0F, 12.0F * var81, c(d(var15, 0.4F), var8));
                     this.a(var1, f_en, var11, var12 - 3.5F, 9.0F * var81, var18 * 0.5F, 1.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.25F), var8));
                  }

                  for (int var90 = 0; var90 < 22; var90++) {
                     float var99 = var18 - var90 % 7 * 0.04F;
                     if (var99 > 0.0F && var99 < 2.1F) {
                        float var108 = t(var9 + var90 * 17);
                        float var119 = var90 * 2.4F + var99 * (4.0F + 2.0F * var108);
                        float var132 = 3.0F + var99 * (9.0F + 5.0F * var108);
                        float var143 = var12 - 2.0F - var90 % 5 * 5.5F * var13 - var99 * (12.0F + 8.0F * var108) - var99 * var99 * 5.0F;
                        float var157 = var11 + (float)Math.cos(var119) * var132;
                        float var170 = (float)Math.sin(var119);
                        float var183 = c(var99 / 0.15F) * (1.0F - c((var99 - 1.6F) / 0.5F));
                        this.a(
                           var1,
                           f_eg,
                           var157,
                           var143,
                           3.6F * (0.75F + 0.25F * var170),
                           var99 * 3.0F + var90,
                           (float)Math.cos(var99 * 7.0F + var90),
                           c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var16, var108), var183 * (0.65F + 0.35F * (var170 * 0.5F + 0.5F))), var8)
                        );
                     }
                  }
                  break;
               case "Disintegrate":
                  float var72 = 2.0F * var13;
                  int var80 = -1054217;
                  int var89 = -4669482;
                  int var98 = -6379841;
                  int var107 = -10195832;
                  d();

                  try {
                     for (int var117 = 0; var117 < 8; var117++) {
                        for (int var130 = 0; var130 < 16; var130++) {
                           if (e(var117, var130)) {
                              float var141 = t(var9 + var117 * 31 + var130 * 7);
                              float var155 = 0.1F + (var117 / 7.0F * 0.35F + var130 / 15.0F * 0.65F) * 1.05F + var141 * 0.12F;
                              int var168 = var130 < 4 ? var80 : (var130 < 10 ? (var117 >= 2 && var117 <= 5 ? var89 : var98) : var107);
                              float var181 = c(1.0F - (var155 - var18) / 0.35F);
                              int var192 = com.duelsenjoyer.client.theme.ThemeManager.a(var168, com.duelsenjoyer.client.theme.ThemeManager.a(var15, var16, var130 / 15.0F), var181);
                              if ((var117 + var130 & 1) == 1) {
                                 var192 = com.duelsenjoyer.client.theme.ThemeManager.a(var192, -16777216, 0.12F);
                              }

                              float var201 = var11 + (var117 - 3.5F) * var72;
                              float var208 = var12 - (16.0F - var130 - 0.5F) * var72;
                              float var214 = var72 * 0.48F;
                              if (var18 < var155) {
                                 this.g(var1, var201 - var214, var208 - var214, var201 + var214, var208 + var214, 0.0F, c(var192, var8));
                              } else {
                                 float var218 = var18 - var155;
                                 if (var218 < 0.9F) {
                                    float var38 = var201 + var218 * (16.0F + 10.0F * var141);
                                    float var39 = var208 - var218 * (6.0F + 8.0F * var141) - var218 * var218 * 12.0F;
                                    float var40 = var214 * (1.0F - var218 / 0.9F * 0.7F);
                                    this.g(
                                       var1,
                                       var38 - var40,
                                       var39 - var40,
                                       var38 + var40,
                                       var39 + var40,
                                       0.0F,
                                       c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var192, var17, 0.2F * (1.0F - var218)), 1.0F - var218 / 0.9F), var8)
                                    );
                                 }
                              }
                           }
                        }
                     }
                  } finally {
                     c(var1);
                  }

                  for (int var118 = 0; var118 < 8; var118 += 2) {
                     for (int var131 = 0; var131 < 16; var131 += 2) {
                        if (e(var118, var131)) {
                           float var142 = t(var9 + var118 * 31 + var131 * 7);
                           float var156 = 0.1F + (var118 / 7.0F * 0.35F + var131 / 15.0F * 0.65F) * 1.05F + var142 * 0.12F;
                           float var169 = var18 - var156;
                           if (var169 > 0.0F && var169 < 0.25F) {
                              float var182 = var11 + (var118 - 3.5F) * var72 + var169 * (16.0F + 10.0F * var142);
                              float var193 = var12 - (16.0F - var131 - 0.5F) * var72 - var169 * (6.0F + 8.0F * var142);
                              this.a(
                                 var1, var182, var193, 4.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var15, var17, 0.3F), 0.6F * (1.0F - var169 / 0.25F)), var8)
                              );
                           }
                        }
                     }
                  }
                  break;
               case "Eliminated":
                  float var71 = c(var18 / 0.45F);
                  this.a(var1, var11, var12, var13, var17, 0.8F * (1.0F - var71), var8 * (1.0F - var71));
                  float var79 = 1.0F - var18 / 0.7F;
                  if (var79 > 0.0F) {
                     this.a(var1, var11 - 3.0F * var79, var4, var11 + 3.0F * var79, var12, 0.0F, c(d(var15, 0.0F), var8), c(d(var15, 0.8F * var79), var8));
                     this.a(var1, var11 - 0.6F * var79, var4, var11 + 0.6F * var79, var12, 0.0F, c(d(var17, 0.0F), var8), c(d(var17, 0.9F * var79), var8));
                  }

                  for (int var87 = 0; var87 < 3; var87++) {
                     this.a(var1, var11, var12, var18 - var87 * 0.1F, 0.8F, 3.0F, 30.0F, 0.28F, var87 == 1 ? var16 : var15, var8);
                  }

                  this.a(var1, 12, var9 + 5, var11, var12 - 1.0F, var12, 40.0F, 60.0F, 8.0F, 40.0F, var18, 0.7F, var15, var17, var8);
                  String var88 = com.duelsenjoyer.client.Lang.a("ELIMINATED");
                  float var97 = Math.min(1.0F, (var14 - 14.0F) / Math.max(1, this.j(var88)));
                  float var106 = c(var18 / 0.3F);
                  float var116 = var97 * (2.0F - l(var106));
                  float var129 = var4 + 13.0F;
                  float var140 = c(var18 / 0.08F) * (1.0F - c((var18 - 2.0F) / 0.3F));
                  float var154 = (1.0F - var106) * 5.0F + (var18 < 0.6F ? (float)Math.sin(var18 * 70.0F) * 1.2F * (0.6F - var18) / 0.6F : 0.0F);
                  if (Math.abs(var154) > 0.05F) {
                     this.c(var1, var88, var11 - var154, var129, var116, 0.0F, c(d(var15, 0.7F * var140), var8));
                     this.c(var1, var88, var11 + var154, var129, var116, 0.0F, c(d(var16, 0.7F * var140), var8));
                  }

                  this.c(var1, var88, var11, var129, var116, 0.0F, c(d(var17, var140), var8));
                  float var167 = this.j(var88) * var97 * 0.5F * e(c((var18 - 0.15F) / 0.35F));
                  if (var167 > 0.5F) {
                     this.c(var1, var11 - var167, var129 + 6.0F, var11, var129 + 7.0F, 0.0F, c(d(var15, 0.0F), var8), c(d(var15, var140), var8));
                     this.c(var1, var11, var129 + 6.0F, var11 + var167, var129 + 7.0F, 0.0F, c(d(var16, var140), var8), c(d(var16, 0.0F), var8));
                  }

                  float var180 = var140 * c((var18 - 0.3F) / 0.3F);
                  if (var180 > 0.01F) {
                     String var191 = "Steve";
                     this.a(
                        var1,
                        var191,
                        Math.round(var11 - this.b(var191) / 2.0F),
                        Math.round(var129 + 10.0F),
                        c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var16, var17, 0.5F), var180), var8)
                     );
                  }
                  break;
               case "HaloWings":
                  float var22 = m((var18 - 0.35F) / 1.7F) * 22.0F;
                  float var23 = c(var18 / 0.25F);
                  float var24 = 1.0F - c((var18 - 1.5F) / 0.6F);
                  float var25 = var23 * var24;
                  float var26 = l(c((var18 - 0.12F) / 0.5F));
                  float var27 = (float)Math.sin((var18 - 0.12F) * 9.0F) * 0.28F * c(var26);
                  float var28 = var12 - 22.0F * var13 - var22;
                  int var29 = com.duelsenjoyer.client.theme.ThemeManager.a(var16, var17, 0.7F);
                  this.a(var1, var11 - 9.0F, var4, var11 + 9.0F, var28 + 6.0F, 0.0F, c(d(var16, 0.0F), var8), c(d(var16, 0.18F * var25), var8));
                  if (var26 > 0.01F) {
                     for (int var30 = -1; var30 <= 1; var30 += 2) {
                        float var31 = var11 + var30 * 3.5F * var13;
                        this.a(var1, var31 + var30 * 5.0F, var28 - 1.0F, 6.0F * var26, c(d(var29, 0.35F * var25), var8));

                        for (int var32 = 0; var32 < 5; var32++) {
                           float var33 = -0.6F + var32 * 0.3F - var27;
                           float var34 = (15.0F - var32 * 1.8F) * var26;
                           float var35 = var28 + var32 * 1.2F;
                           float var36 = var31 + var30 * (float)Math.cos(var33) * var34;
                           float var37 = var35 + (float)Math.sin(var33) * var34;
                           this.a(var1, var31, var35, var36, var37, 3.4F - var32 * 0.3F, 0.6F, c(d(var29, 0.9F * var25), var8), c(d(var29, 0.7F * var25), var8));
                        }
                     }
                  }

                  this.a(var1, var11, var12 - 16.0F * var13 - var22, 20.0F, c(d(var16, 0.35F * var25), var8));
                  this.a(var1, var11, var12 - var22, var13, com.duelsenjoyer.client.theme.ThemeManager.a(var16, var17, 0.6F), 0.75F * var23, var8 * var24);
                  float var153 = l(c((var18 - 0.05F) / 0.4F));
                  float var166 = var12 - 36.0F * var13 - var22 + (float)Math.sin(var18 * 4.0F) * 0.6F;
                  if (var153 > 0.01F) {
                     Matrix3x2fStack var178 = var1.pose();
                     var178.pushMatrix();
                     var178.translate(var11, var166);
                     var178.scale(1.0F, 0.34F);
                     this.a(var1, 0.0F, 0.0F, 8.0F * var153, c(d(var16, 0.4F * var25), var8));
                     this.a(var1, 0.0F, 0.0F, 5.5F * var153, 1.6F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var16, -3656, 0.5F), var25), var8));
                     var178.popMatrix();
                  }

                  for (int var179 = 0; var179 < 6; var179++) {
                     float var190 = var18 - 0.6F - var179 * 0.12F;
                     if (var190 > 0.0F && var190 < 1.4F) {
                        float var200 = t(var9 + var179 * 23);
                        float var207 = var11 + (var200 - 0.5F) * 30.0F + (float)Math.sin(var190 * 4.0F + var179) * 3.0F;
                        float var213 = var12 - 22.0F * var13 - 10.0F + var190 * 16.0F;
                        this.a(
                           var1,
                           f_eg,
                           var207,
                           var213,
                           3.2F,
                           (float)Math.sin(var190 * 3.0F + var179) * 0.8F,
                           (float)Math.cos(var190 * 5.0F + var179),
                           c(d(var29, (1.0F - var190 / 1.4F) * 0.9F), var8)
                        );
                     }
                  }
                  break;
               case "ThemeSpecial":
                  this.a(var1, var3, var4, var5, var6, var11, var12, var13, var18, var8, var9);
            }

            if (var19 > 0.0F) {
               this.a(var1, var11, var12 - 16.0F * var13, 16.0F, c(d(var15, 0.25F * var19 * (1.0F - var19)), var8));
               this.a(var1, var11, var12, var13, var15, 0.4F * (1.0F - var19), var8 * var19);
            }
         }
      }
   }

   private void a(
      GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      int var12 = f_b;
      int var13 = f_m;
      byte var14 = -1;
      float var15 = var4 - var2;
      com.duelsenjoyer.client.theme.ThemeManager.I_e var16 = com.duelsenjoyer.client.theme.ThemeManager.i();
      float var17 = c(var9 / 0.5F);
      this.a(var1, var6, var7, var8, var12, 0.6F * var17, var10 * (1.0F - var17));
      float var18 = var7 - 16.0F * var8;
      this.a(var1, var6, var18, 18.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var12, var14, 0.3F), 0.55F * (float)Math.exp(-var9 * 5.0F)), var10));
      this.a(var1, var6, var7, var9, 1.1F, 3.0F, 24.0F, 0.3F, var12, var10);
      float var19 = c(var9 / 0.3F) * (1.0F - c((var9 - 1.8F) / 0.5F));
      switch (var16) {
         case Aurora:
            for (int var32 = 0; var32 < 7; var32++) {
               float var37 = var6 + (var32 - 3.0F) * var15 * 0.1F + (float)Math.sin(var9 * 2.0F + var32) * 2.0F;
               float var41 = var3 + 6.0F + 6.0F * (float)Math.sin(var9 * 3.0F + var32 * 1.7F);
               int var44 = var32 % 2 == 0 ? var12 : var13;
               this.a(var1, var37 - 2.5F, var41, var37 + 2.5F, var7 - 2.0F, 2.5F, c(d(var44, 0.0F), var10), c(d(var44, 0.5F * var19), var10));
            }

            this.a(var1, var16, var11, var6, var18, var7, var9, var10, 12, false);
            break;
         case Synthwave:
            float var31 = e(c((var9 - 0.05F) / 0.6F)) * var19;
            float var36 = var7 - 10.0F - 10.0F * var31;
            this.a(var1, var6, var36, 18.0F * var31, c(d(var12, 0.45F), var10));
            this.b(var1, var6, var36, 9.0F * var31, c(com.duelsenjoyer.client.theme.ThemeManager.a(var12, -11930, 0.35F), var10));

            for (int var39 = 0; var39 < 3; var39++) {
               float var42 = var36 + 1.5F + var39 * 2.6F;
               this.g(var1, var6 - 10.0F, var42, var6 + 10.0F, var42 + 0.6F + var39 * 0.35F, 0.0F, c(-16120300, var10));
            }

            for (int var40 = -4; var40 <= 4; var40++) {
               int var43 = c(d(var40 % 2 == 0 ? var12 : var13, 0.7F * var19), var10);
               this.a(var1, var6 + var40 * 3.0F, var7, var6 + var40 * 12.0F, var5, 0.7F, 0.9F, var43, var43);
            }

            this.a(var1, 14, var11, var6, var18, var7, 30.0F, 55.0F, 10.0F, 60.0F, var9, 1.0F, var12, var13, var10);
            break;
         case Rain:
            float var30 = var9 < 0.06F ? 1.0F : (var9 < 0.4F ? (float)Math.exp(-(var9 - 0.06F) * 8.0F) : 0.0F);
            if (var30 > 0.01F) {
               float var34 = var6 + 6.0F;
               float var38 = var3;

               for (int var23 = 1; var23 <= 6; var23++) {
                  float var24 = var23 / 6.0F;
                  float var25 = var6 + 6.0F * (1.0F - var24) + (var23 < 6 ? (t(var11 + var23) - 0.5F) * 8.0F : 0.0F);
                  float var26 = var3 + (var7 - 26.0F * var8 - var3) * var24;
                  this.a(var1, var34, var38, var25, var26, 4.0F, 4.0F, c(d(var12, 0.3F * var30), var10), c(d(var12, 0.3F * var30), var10));
                  this.a(var1, var34, var38, var25, var26, 1.2F, 1.2F, c(d(var14, var30), var10), c(d(var14, var30), var10));
                  var34 = var25;
                  var38 = var26;
               }
            }

            this.a(var1, var16, var11, var6, var18, var7, var9, var10, 18, false);

            for (int var35 = 0; var35 < 4; var35++) {
               this.a(
                  var1,
                  var6 + (t(var11 + var35 * 3) - 0.5F) * var15 * 0.6F,
                  var7,
                  var9 - 0.2F - var35 * 0.3F,
                  0.6F,
                  1.0F,
                  7.0F,
                  0.3F,
                  com.duelsenjoyer.client.theme.ThemeManager.a(var12, var14, 0.4F),
                  var10
               );
            }
            break;
         case Autumn:
         case Snowfall:
         case Sakura:
         default:
            if (var16 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Stardust || var16 == com.duelsenjoyer.client.theme.ThemeManager.I_e.None) {
               float var29 = c((var9 - 0.15F) / 0.7F);
               if (var29 > 0.0F && var29 < 1.0F) {
                  float var33 = var2 + var15 * (0.15F + 0.7F * var29);
                  float var22 = var3 + 18.0F - 12.0F * var29;
                  this.b(var1, var33, var22, var33 - 12.0F, var22 + 5.0F, 1.6F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var12, var14, 0.5F), 1.0F - var29), var10));
               }
            }

            this.a(
               var1,
               var16,
               var11,
               var6,
               var18,
               var7,
               var9,
               var10,
               var16 != com.duelsenjoyer.client.theme.ThemeManager.I_e.Sakura && var16 != com.duelsenjoyer.client.theme.ThemeManager.I_e.Autumn ? 16 : 20,
               var16 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Dreamscape
            );
            break;
         case Haunted:
            float var28 = l(c((var9 - 0.1F) / 0.4F)) * (1.0F - c((var9 - 1.8F) / 0.4F));
            if (var28 > 0.01F) {
               this.a(var1, var6, var7 - 4.0F, 10.0F * var28, c(d(-429290, 0.5F), var10));
               this.a(var1, f_ei, var6, var7 - 4.0F, 9.0F * var28, 0.0F, 1.0F, c(var14, var10));
            }

            this.a(var1, var16, var11, var6, var18, var7, var9, var10, 9, false);
            break;
         case Fireworks:
            this.a(var1, 14, var11, var6, var3 + 14.0F, 9999.0F, 24.0F, 32.0F, 0.0F, 16.0F, var9 - 0.25F, 1.2F, var12, var13, var10);
            this.a(var1, var16, var11, var6, var18, var7, var9, var10, 22, false);
            break;
         case DeepSea:
            float var27 = c((var9 - 0.2F) / 1.8F);
            if (var27 > 0.0F && var27 < 1.0F) {
               float var21 = var6 - var15 * 0.1F + var27 * var15 * 0.6F;
               this.a(
                  var1,
                  f_es,
                  var21,
                  var18 - 6.0F + (float)Math.sin(var9 * 6.0F) * 1.5F,
                  6.0F,
                  0.0F,
                  -1.0F,
                  c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var12, var14, 0.3F), 1.0F - var27), var10)
               );
            }

            this.a(var1, var16, var11, var6, var18, var7, var9, var10, 16, true);
            break;
         case Summer:
            this.a(var1, var6, var7 - 2.0F, 18.0F * c(var9 / 0.2F) * (1.0F - c((var9 - 0.6F) / 1.2F)), c(d(var12, 0.35F), var10));

            for (int var20 = 0; var20 < 3; var20++) {
               this.a(var1, var6, var7, var9 - 0.05F - var20 * 0.35F, 1.1F, 2.0F, 18.0F, 0.3F, com.duelsenjoyer.client.theme.ThemeManager.a(var13, var14, 0.3F), var10);
            }

            this.a(var1, var16, var11, var6, var18, var7, var9, var10, 16, true);
      }
   }

   private void a(
      GuiGraphicsExtractor var1,
      com.duelsenjoyer.client.theme.ThemeManager.I_e var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      boolean var10
   ) {
      int var11 = f_b;
      int var12 = f_m;
      byte var13 = -1;

      for (int var14 = 0; var14 < var9; var14++) {
         float var15 = t(var3 + var14 * 41);
         float var16 = t(var3 + var14 * 41 + 5);
         float var17 = t(var3 + var14 * 41 + 9);
         float var18 = var7 - var17 * 0.25F;
         if (!(var18 <= 0.0F) && !(var18 > 2.1F)) {
            float var19;
            float var20;
            if (var2 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Rain) {
               var19 = var4 + (var15 - 0.5F) * 50.0F + var18 * 4.0F;
               var20 = var5 - 30.0F + (var18 * 70.0F + var16 * 40.0F) % 50.0F;
            } else if (var10) {
               var19 = var4 + (var15 - 0.5F) * 22.0F + (float)Math.sin(var18 * 4.0F + var14) * 2.5F;
               var20 = var6 - 4.0F - var16 * 20.0F - var18 * (12.0F + 10.0F * var16);
            } else if (var2 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Haunted) {
               float var21 = (float)(3.141592653589793 * (1.1 + 0.8 * var15));
               float var22 = 26.0F + 14.0F * var16;
               var19 = var4 + (float)Math.cos(var21) * var22 * var18;
               var20 = var5 + (float)Math.sin(var21) * var22 * var18 * 0.7F - var18 * 6.0F;
            } else {
               float var28 = (float)(6.283185307179586 * (var14 + var15 * 0.5) / var9);
               float var30 = 22.0F + 16.0F * var16;
               float var23 = (1.0F - (float)Math.exp(-2.4F * var18)) / 2.4F;
               var19 = var4 + (float)Math.cos(var28) * var30 * var23 + (float)Math.sin(var18 * 3.0F + var14) * 2.0F;
               var20 = var5 + ((float)Math.sin(var28) * var30 - 24.0F) * var23 + 9.0F * var18 * var18;
               if (var20 > var6 - 1.0F) {
                  var20 = var6 - 1.0F;
               }
            }

            float var29 = c(var18 / 0.12F) * (1.0F - c((var18 - 1.6F) / 0.5F));
            if (!(var29 <= 0.01F)) {
               float var31 = var18 * (2.0F + 4.0F * var16) + var14;
               int var32 = com.duelsenjoyer.client.theme.ThemeManager.a(var11, var12, var15);
               switch (var2) {
                  case Synthwave:
                     this.a(var1, var19, var20, 1.6F, 0.0F, var14 % 2 == 0 ? var11 : var12, var29, var8);
                     break;
                  case Rain:
                     this.a(
                        var1,
                        var19,
                        var20,
                        var19 - 1.0F,
                        var20 - 5.0F,
                        0.8F,
                        0.4F,
                        c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var11, var13, 0.5F), var29 * 0.8F), var8),
                        c(d(var11, 0.0F), var8)
                     );
                     break;
                  case Autumn:
                     this.a(
                        var1,
                        f_ea,
                        var19,
                        var20,
                        4.4F,
                        var31,
                        (float)Math.cos(var18 * 6.0F + var14),
                        c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var32, -680437, 0.35F), var29), var8)
                     );
                     break;
                  case Snowfall:
                     this.a(var1, var19, var20, 1.6F + var16, var31, var13, var29, var8);
                     break;
                  case Haunted:
                     float var35 = (float)Math.sin(var18 * 26.0F + var14) * 2.2F;
                     int var38 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-15069148, var11, 0.25F), var29), var8);
                     a(
                        var1,
                        var19,
                        var20,
                        var19 - 4.5F,
                        var20 - 1.0F - var35,
                        var19 - 2.0F,
                        var20 + 1.2F,
                        var19 - 2.0F,
                        var20 + 1.2F,
                        var38,
                        var38,
                        var38,
                        var38
                     );
                     a(
                        var1,
                        var19,
                        var20,
                        var19 + 4.5F,
                        var20 - 1.0F - var35,
                        var19 + 2.0F,
                        var20 + 1.2F,
                        var19 + 2.0F,
                        var20 + 1.2F,
                        var38,
                        var38,
                        var38,
                        var38
                     );
                     this.b(var1, var19, var20, 1.2F, var38);
                     break;
                  case Sakura:
                     this.a(var1, f_eg, var19, var20, 3.6F, var31, (float)Math.cos(var18 * 6.0F + var14), c(d(var32, var29), var8));
                     break;
                  case Fireworks:
                     float var34 = (float)Math.cos(var31) * 1.6F;
                     float var37 = (float)Math.sin(var31) * 1.6F;
                     float var26 = 0.35F + 0.65F * Math.abs((float)Math.cos(var18 * 7.0F + var14));
                     int var27 = c(d(var14 % 3 == 0 ? var13 : var32, var29), var8);
                     a(
                        var1,
                        var19 - var34 + var37 * 0.5F * var26,
                        var20 - var37 - var34 * 0.5F * var26,
                        var19 - var34 - var37 * 0.5F * var26,
                        var20 - var37 + var34 * 0.5F * var26,
                        var19 + var34 - var37 * 0.5F * var26,
                        var20 + var37 + var34 * 0.5F * var26,
                        var19 + var34 + var37 * 0.5F * var26,
                        var20 + var37 - var34 * 0.5F * var26,
                        var27,
                        var27,
                        var27,
                        var27
                     );
                     break;
                  case DeepSea:
                     this.a(var1, var19, var20, 1.6F + var16 * 1.4F, 0.6F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var32, var13, 0.5F), var29 * 0.9F), var8));
                     this.b(var1, var19 - 0.6F, var20 - 0.6F, 0.45F, c(d(var13, var29), var8));
                     break;
                  case Summer:
                     int var33 = com.duelsenjoyer.client.theme.ThemeManager.a(-11654, var11, 0.25F);
                     float var36 = 0.55F + 0.45F * (float)Math.sin(var18 * 9.0F + var14 * 2.3F);
                     this.a(var1, var19, var20, 4.5F, c(d(var33, 0.45F * var29 * var36), var8));
                     this.b(var1, var19, var20, 0.8F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(var33, var13, 0.6F), var29), var8));
                     break;
                  case Stardust:
                  case Media:
                  default:
                     this.a(
                        var1,
                        var19,
                        var20,
                        1.5F + 1.2F * var16,
                        var31 * 0.2F,
                        var14 % 2 == 0 ? com.duelsenjoyer.client.theme.ThemeManager.a(var11, var13, 0.4F) : var13,
                        var29,
                        var8
                     );
                     break;
                  case Dreamscape:
                     int var24 = com.duelsenjoyer.client.theme.ThemeManager.a(var32, var13, 0.45F);
                     if (var14 % 3 == 0) {
                        float var25 = 2.2F + 1.6F * var16;
                        this.a(var1, var19, var20, var25 * 2.4F, c(d(var32, 0.22F * var29), var8));
                        this.a(var1, var19, var20, var25, 0.5F, c(d(var24, 0.6F * var29), var8));
                     } else {
                        this.a(var1, var19, var20, 1.5F + var16, var31 * 0.3F, var24, var29, var8);
                     }
               }
            }
         }
      }
   }

   private static String o(Object var0) {
      return var0 instanceof Enum var1 ? f_gJ.computeIfAbsent(var0, var1x -> {
         String var2 = String.valueOf(var1x);
         return var2.equals(var1.name()) ? var2.replaceAll("(?<=[a-z0-9])(?=[A-Z])|(?<=[A-Z])(?=[A-Z][a-z])", " ") : var2;
      }) : String.valueOf(var0);
   }

   private void a(
      GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, boolean var7, long var8, float var10
   ) {
      String var11 = String.valueOf(var2.get());
      String var12 = com.duelsenjoyer.client.Lang.a(var11);
      if (var12.equals(var11)) {
         var12 = com.duelsenjoyer.client.Lang.a(o(var2.get()));
      }

      int var13 = this.b(var12) + 34;
      int var14 = var3 - var13;
      float var15 = this.a(new ClickGuiScreen.I_g("enum", var2), var7);
      this.a(
         var1,
         var14,
         var4 + 3,
         var3,
         var5 - 3,
         g(6.0F),
         c(com.duelsenjoyer.client.theme.ThemeManager.a(f_h, com.duelsenjoyer.client.theme.ThemeManager.a(f_b, -1, 0.1F), 0.22F * var15), var10),
         c(com.duelsenjoyer.client.theme.ThemeManager.a(f_h, -16777216, 0.2F), var10)
      );
      this.d(var1, var14, var4 + 3, var3, var5 - 3, g(6.0F), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var15), 0.06F + 0.3F * var15), var10));
      this.a(var1, "back", var14 + 4 - 1.0F * var15, var4 + 6, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var15), var10));
      this.a(var1, "chevron-right", var3 - 13 + 1.0F * var15, var4 + 6, 9.0F, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, j(f_b), var15), var10));
      long[] var16 = this.f_aW.get(var2);
      float var17 = 0.0F;
      float var18 = 1.0F;
      if (var16 != null) {
         float var19 = (float)(var8 - var16[0]) / com.duelsenjoyer.client.theme.ThemeManager.a(240.0F);
         if (var19 >= 1.0F) {
            this.f_aW.remove(var2);
         } else {
            float var20 = e(var19);
            var17 = (1.0F - var20) * 7.0F * (float)var16[1];
            var18 = var20;
            this.d(var1, var14, var4 + 3, var3, var5 - 3, g(6.0F), c(d(j(f_b), 0.6F * (1.0F - var20)), var10));
            this.a(var1, (var14 + var3) / 2.0F, (var4 + var5) / 2.0F, var13 * 0.45F, c(d(f_b, 0.15F * (1.0F - var20)), var10));
         }
      }

      e(var1).enableScissor(var14 + 13, var4 + 3, var3 - 13, var5 - 3);
      Matrix3x2fStack var21 = var1.pose();
      var21.pushMatrix();
      var21.translate(this.d(var17), 0.0F);
      this.a(var1, var12, var14 + 17, var6, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, var15), var10 * var18));
      var21.popMatrix();
      e(var1).disableScissor();
   }

   private void a(GuiGraphicsExtractor var1, Object var2, boolean var3, int var4, int var5, long var6, float var8) {
      ClickGuiScreen.I_o var9 = this.a(new ClickGuiScreen.I_g("tg", var2));
      float var10 = var9.a(var3 ? 1.0F : 0.0F, 320.0F, 19.0F, this.f_aE * i());
      float var11 = c(var10);
      byte var12 = 26;
      byte var13 = 14;
      float var14 = var5 + var13 / 2.0F;
      boolean var15 = a(this.f_aF, this.f_aG, var4 - 3, var5 - 3, var4 + var12 + 3, var5 + var13 + 3);
      float var16 = this.a(new ClickGuiScreen.I_g("tgh", var2), var15);
      if (var11 > 0.01F) {
         this.a(var1, var4 + var12 / 2.0F, var14, 18.0F + 3.0F * var16, c(d(f_b, 0.3F * var11), var8));
      }

      this.a(
         var1,
         var4,
         var5,
         var4 + var12,
         var5 + var13,
         7.0F,
         c(d(-16777216, 0.34F * (1.0F - var11)), var8),
         c(d(-1, (0.1F + 0.05F * var16) * (1.0F - var11)), var8)
      );
      if (var11 > 0.01F) {
         this.c(
            var1, var4, var5, var4 + var12, var5 + var13, 7.0F, c(d(j(f_b), var11), var8), c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.75F), var11), var8)
         );
      }

      this.d(var1, var4, var5, var4 + var12, var5 + var13, 7.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var11), 0.08F + 0.08F * var16), var8));
      float var17 = Math.max(-0.08F, Math.min(1.08F, var10));
      float var18 = var4 + 7.0F + (var12 - 14) * var17;
      float var19 = Math.min(3.5F, Math.abs(var9.f_b) * 0.32F);
      float var20 = 5.0F + 0.5F * var16;
      float var21 = var20 + var19 / 2.0F;
      this.g(var1, var18 - var21, var14 - var20 + 0.9F, var18 + var21, var14 + var20 + 0.9F, var20, c(d(-16777216, 0.32F), var8));
      this.a(
         var1,
         var18 - var21,
         var14 - var20,
         var18 + var21,
         var14 + var20,
         var20,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(-4934466, -1, var11), var8),
         c(com.duelsenjoyer.client.theme.ThemeManager.a(-7697772, -1776404, var11), var8)
      );
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, int var4, float var5) {
      float var6 = this.f_J;
      int var7 = Math.max(1, Math.round(var4 * var6));
      int var8 = d(var7);
      Identifier var9 = e(var7);
      int var10 = Math.round(var2 * var6);
      int var11 = Math.round(var3 * var6);
      int var12 = com.duelsenjoyer.client.theme.ThemeManager.a(f_b, -1, 0.25F);
      Matrix3x2fStack var13 = var1.pose();
      var13.pushMatrix();
      var13.scale(1.0F / var6, 1.0F / var6);
      e(var1).blit(RenderPipelines.GUI_TEXTURED, var9, var10, var11, 0.0F, 0.0F, var8, var7, var8, var7, var8, var7, c(-1, var5));
      e(var1).blit(RenderPipelines.GUI_TEXTURED, c(var7), var10, var11, 0.0F, 0.0F, var8, var7, var8, var7, var8, var7, c(0xFF000000 | var12 & 16777215, var5));
      var13.popMatrix();
   }

   static Identifier c(int var0) {
      return f_gK.computeIfAbsent(var0, var0x -> {
         int var1 = d(var0x.intValue());
         NativeImage var2 = v(var0x.intValue());
         NativeImage var3 = new NativeImage(var1, var0x, false);

         for (int var4 = 0; var4 < var0x; var4++) {
            for (int var5 = 0; var5 < var1; var5++) {
               float var6 = 1.0F - Math.min(1.0F, (var5 + 0.5F) / var1 * 1.4F);
               int var7 = var2 == null ? 0 : var2.getPixel(var5, var4) >>> 24;
               var3.setPixel(var5, var4, Math.round(var7 * var6) << 24 | 16777215);
            }
         }

         if (var2 != null) {
            var2.close();
         }

         return a("logoramp_" + var0x, var3);
      });
   }

   private static NativeImage W() {
      if (f_bO == null && !f_bP) {
         Identifier var0 = Identifier.fromNamespaceAndPath("duelsenjoyer", "textures/gui/logo.png");

         try (InputStream var1 = ((net.minecraft.server.packs.resources.Resource)Minecraft.getInstance().getResourceManager().getResource(var0).orElseThrow())
               .open()) {
            f_bO = NativeImage.read(var1);
         } catch (Throwable var10) {
            try (InputStream var2 = ClickGuiScreen.class.getResourceAsStream("/assets/duelsenjoyer/textures/gui/logo.png")) {
               if (var2 != null) {
                  f_bO = NativeImage.read(var2);
               } else {
                  f_bP = true;
               }
            } catch (Throwable var8) {
               f_bP = true;
            }
         }
      }

      return f_bO;
   }

   static int d(int var0) {
      NativeImage var1 = W();
      return var1 == null ? Math.round(var0 * 2.11F) : Math.max(1, Math.round((float)var0 * var1.getWidth() / var1.getHeight()));
   }

   static Identifier e(int var0) {
      return f_bM.computeIfAbsent(var0, var0x -> a("logo_" + var0x, v(var0x.intValue())));
   }

   private static NativeImage v(int var0) {
      int var1 = d(var0);
      NativeImage var2 = new NativeImage(var1, var0, false);
      NativeImage var3 = W();
      if (var3 != null) {
         int var4 = var3.getWidth();
         int var5 = var3.getHeight();

         for (int var6 = 0; var6 < var0; var6++) {
            int var7 = var6 * var5 / var0;
            int var8 = Math.max(var7 + 1, (var6 + 1) * var5 / var0);

            for (int var9 = 0; var9 < var1; var9++) {
               int var10 = var9 * var4 / var1;
               int var11 = Math.max(var10 + 1, (var9 + 1) * var4 / var1);
               long var12 = 0L;
               int var14 = 0;

               for (int var15 = var7; var15 < var8 && var15 < var5; var15++) {
                  for (int var16 = var10; var16 < var11 && var16 < var4; var16++) {
                     var12 += var3.getPixel(var16, var15) >>> 24;
                     var14++;
                  }
               }

               int var17 = var14 == 0 ? 0 : (int)(var12 / var14);
               var2.setPixel(var9, var6, var17 << 24 | 16777215);
            }
         }
      }

      return var2;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5) {
      if (var4 > 0.01F) {
         this.a(var1, var2, var3, 11.0F + 3.0F * var4, c(d(f_b, 0.45F * var4), var5));
      }

      float var6 = 4.4F + 0.9F * var4;
      this.b(var1, var2, var3 + 0.8F, var6 + 1.0F, c(d(-16777216, 0.3F), var5));
      this.a(var1, var2, var3, var6 + 0.9F, 1.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, var4), 0.28F + 0.3F * var4), var5));
      this.a(var1, var2, var3, var6, -1, -2434342, var5);
   }

   private void b(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.Setting<?> var2, int var3, int var4, int var5, int var6, boolean var7, float var8) {
      double var9;
      double var11;
      double var13;
      String var15;
      if (var2 instanceof com.duelsenjoyer.client.setting.IntSetting var16) {
         var9 = var16.get().intValue();
         var11 = var16.f_c;
         var13 = var16.f_d;
         var15 = String.valueOf(var16.get());
      } else {
         com.duelsenjoyer.client.setting.DoubleSetting var17 = (com.duelsenjoyer.client.setting.DoubleSetting)var2;
         var9 = this.f_B == var17 && this.f_E != null ? this.f_E : var17.get();
         var11 = var17.f_c;
         var13 = var17.f_d;
         var15 = this.a(var17, var9, Math.max(0, var17.f_e));
      }

      int var25 = var4 - 40;
      float var26 = var13 > var11 ? (float)Math.max(0.0, Math.min(1.0, (var9 - var11) / (var13 - var11))) : 0.0F;
      boolean var18 = this.f_B == var2;
      float var19 = this.a(new ClickGuiScreen.I_g("slider", var2), var26, var18 ? 45.0F : 16.0F);
      float var20 = (var5 + var6) / 2.0F;
      float var21 = var3 + (var25 - var3) * var19;
      float var22 = this.a(new ClickGuiScreen.I_g("sliderh", var2), var7 || var18);
      float var23 = 2.0F + 0.5F * var22;
      this.a(var1, var3, var20 - var23, var25, var20 + var23, var23, c(d(-16777216, 0.35F), var8), c(d(-1, 0.08F), var8));
      if (var21 > var3 + 0.5F) {
         this.c(var1, var3, var20 - var23, var21, var20 + var23, var23, c(j(f_b), var8), c(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.8F), var8));
      }

      this.a(var1, var21, var20, var22, var8);
      boolean var24 = var7 && this.f_aF > var25 + 8;
      if (!this.a(var1, var2, var25 + 8, var4, var5, var6, var24, var8)) {
         this.b(var1, var15, var4, var5 + 6, c(com.duelsenjoyer.client.theme.ThemeManager.a(f_j, var24 ? f_i : j(f_b), var22), var8));
      }

      if (var24) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click the number to type an exact value  ·  Right click reset");
      }

      this.d(this.j(), var5, this.k(), var6, var6x -> {
         if (var6x == 1) {
            var2.reset();
            a("off", 0.85F, 0.9F);
         } else if (var6x == 0 && this.f_aF > var25 + 8) {
            this.a(var2, var15, var2xx -> this.a(var2, var2xx));
         } else if (var6x == 0 && this.f_aF >= var3 - 8) {
            this.f_B = var2;
            this.f_C = var3;
            this.f_D = var25;
            this.f_E = null;
            a("tick", 0.8F + 0.55F * var26, 0.9F);
         }
      });
   }

   private String a(Object var1, double var2, int var4) {
      ClickGuiScreen.I_t var5 = this.f_gL.computeIfAbsent(var1, var0 -> new ClickGuiScreen.I_t());
      if (var5.f_c == null || var5.f_a != var2 || var5.f_b != var4) {
         var5.f_a = var2;
         var5.f_b = var4;
         var5.f_c = String.format(Locale.ROOT, "%." + var4 + "f", var2);
      }

      return var5.f_c;
   }

   private void a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.setting.ColorSetting var2, int var3, int var4, int var5, int var6, boolean var7, float var8) {
      com.duelsenjoyer.client.setting.SettingColor var9 = var2.get();
      float[] var10 = Color.RGBtoHSB(var9.f_a, var9.f_b, var9.f_c, (float[])null);
      int var11 = var4 - 26;
      float var12 = (var5 + var6) / 2.0F - 3.0F;
      float var13 = var12 + 6.0F;
      float var14 = (var12 + var13) / 2.0F;
      boolean var15 = this.f_B == var2;
      float var16 = this.a(new ClickGuiScreen.I_g("colorh", var2), var7 || var15);
      float var17 = this.a(new ClickGuiScreen.I_g("colord", var2), var15, 18.0F, 7.0F);
      boolean var18 = this.a(var1, (com.duelsenjoyer.client.setting.Setting<?>)var2, var11 - 72, var11 - 4, var5, var6, false, var8);
      if (!var18) {
         this.a(var1, var3, var12, var11, var13, var8);
         this.d(var1, var3, var12, var11, var13, 3.0F, c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, j(f_b), var17), 0.1F + 0.1F * var16 + 0.4F * var17), var8));
         if (var17 > 0.01F) {
            this.d(var1, var3 - 1.5F, var12 - 1.5F, var11 + 1.5F, var13 + 1.5F, 4.5F, c(d(f_b, 0.3F * var17), var8));
         }

         float var19 = this.a(new ClickGuiScreen.I_g("hue", var2), var10[0], var15 ? 45.0F : 16.0F);
         float var20 = var3 + (var11 - var3) * var19;
         this.a(var1, var20, var14, var16, var8);
      }

      int var21 = 0xFF000000 | var9.f_a << 16 | var9.f_b << 8 | var9.f_c;
      this.a(var1, var4 - 10, (var5 + var6) / 2.0F, 11.0F, c(d(var21, 0.35F + 0.25F * var16), var8));
      boolean var22 = var7 && this.f_aF > var11 + 6;
      if (var22) {
         this.f_I = com.duelsenjoyer.client.Lang.a("Click the colour to type a hex code (#RRGGBB)  ·  Right click reset");
      }

      this.a(
         var1,
         var4 - 18,
         var5 + 3,
         var4 - 2,
         var6 - 3,
         4.0F,
         c(com.duelsenjoyer.client.theme.ThemeManager.a(var21, -1, 0.12F), var8),
         c(com.duelsenjoyer.client.theme.ThemeManager.a(var21, -16777216, 0.12F), var8)
      );
      this.d(var1, var4 - 18, var5 + 3, var4 - 2, var6 - 3, 4.0F, c(d(-1, var22 ? 0.6F : 0.25F), var8));
      this.d(this.j(), var5, this.k(), var6, var6x -> {
         if (var6x == 1) {
            var2.reset();
            a("off", 0.85F, 0.9F);
         } else if (var6x == 0 && this.f_aF > var11 + 6) {
            this.a(var2, a(var9), var2xx -> this.a(var2, var2xx));
         } else if (var6x == 0 && this.f_aF >= var3 - 8) {
            this.f_B = var2;
            this.f_C = var3;
            this.f_D = var11;
            a("tick", 0.8F + 0.55F * var10[0], 0.9F);
         }
      });
   }

   private void a(GuiGraphicsExtractor var1, ItemStack var2, String var3, int var4, int var5, float var6) {
      int var7 = this.b(var3);
      this.a(var1, var3, var4 - var7, var5 + 6, c(f_j, var6));
      e(var1).item(var2, var4 - var7 - 20, var5 + 2);
   }

   private int a(GuiGraphicsExtractor var1, com.duelsenjoyer.client.module.Module var2, int var3, int var4, float var5) {
      String var6 = com.duelsenjoyer.client.Lang.a("Toggle");
      String var7 = com.duelsenjoyer.client.Lang.a("Hold");
      int var8 = Math.max(this.b(var6), this.b(var7)) + 18;
      byte var9 = 16;
      int var10 = var3 - var8 * 2;
      ClickGuiScreen.I_o var11 = this.a(new ClickGuiScreen.I_g("bmode", var2));
      float var12 = var11.a(var2.toggleOnBindRelease ? 1.0F : 0.0F, 300.0F, 21.0F, this.f_aE * i());
      boolean var13 = a(this.f_aF, this.f_aG, var10 - 2, var4 - 2, var3 + 2, var4 + var9 + 2);
      float var14 = this.a(new ClickGuiScreen.I_g("bmodeh", var2), var13);
      float var15 = var4 + var9 / 2.0F;
      this.a(var1, var10, var4, var3, var4 + var9, 8.0F, c(d(-16777216, 0.36F), var5), c(d(-1, 0.06F + 0.03F * var14), var5));
      this.d(var1, var10, var4, var3, var4 + var9, 8.0F, c(d(-1, 0.07F + 0.07F * var14), var5));
      float var16 = Math.max(-0.06F, Math.min(1.06F, var12));
      float var17 = Math.min(10.0F, Math.abs(var11.f_b) * 0.9F);
      float var18 = var10 + 2 + (var8 - 0) * var16 - var17 * (var11.f_b > 0.0F ? 1.0F : 0.0F);
      float var19 = var10 + var8 - 2 + var8 * var16 + var17 * (var11.f_b < 0.0F ? 1.0F : 0.0F);
      this.a(var1, (var18 + var19) / 2.0F, var15, var8 * 0.55F + 2.0F * var14, c(d(f_b, 0.26F), var5));
      this.g(var1, var18, var4 + 2.8F, var19, var4 + var9 - 1.2F, 6.0F, c(d(-16777216, 0.28F), var5));
      this.c(var1, var18, var4 + 2, var19, var4 + var9 - 2, 6.0F, c(j(f_b), var5), c(com.duelsenjoyer.client.theme.ThemeManager.a(f_b, f_m, 0.75F), var5));
      this.a(var1, var18, var4 + 2, var19, var15, 6.0F, c(d(-1, 0.2F), var5), c(d(-1, 0.0F), var5));
      float var20 = c(var12);
      int var21 = com.duelsenjoyer.client.theme.ThemeManager.a(-1, com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var14), var20);
      int var22 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var14), -1, var20);
      this.a(var1, var6, var10 + (var8 - this.b(var6)) / 2, var4 + 4, c(var21, var5));
      this.a(var1, var7, var10 + var8 + (var8 - this.b(var7)) / 2, var4 + 4, c(var22, var5));
      return var10;
   }

   private void a(GuiGraphicsExtractor var1, Object var2, Keybind var3, int var4, int var5, boolean var6, float var7) {
      boolean var8 = this.f_F == var2;
      boolean var9 = var3.d();
      long var10 = Util.getMillis();
      String var12;
      if (var8) {
         int var13 = (int)(var10 / 350L % 4L);
         var12 = com.duelsenjoyer.client.Lang.a("Press a key") + ".".repeat(var13);
      } else {
         var12 = var9 ? this.a(var3) : com.duelsenjoyer.client.Lang.a("Click to bind");
      }

      String var43 = var8 ? com.duelsenjoyer.client.Lang.a("Press a key") + "..." : var12;
      float var14 = this.a(new ClickGuiScreen.I_g("bind", var2), var6 || var8);
      float var15 = this.a(new ClickGuiScreen.I_g("bindl", var2), var8);
      float var16 = this.a(new ClickGuiScreen.I_g("bindx", var2), var9 && !var8 && var6);
      byte var17 = 12;
      int var18 = this.b(var43) + (var9 && !var8 ? var43.length() / 3 : 0) + var17 + 18 + Math.round(13.0F * var16);
      ClickGuiScreen.I_o var19 = this.a(new ClickGuiScreen.I_g("bindw", var2));
      float var20 = Math.max(30.0F, var19.a(var18, 260.0F, 24.0F, this.f_aE * i()));
      float var21 = var4;
      float var22 = var4 - var20;
      float var23 = var5 - 1;
      float var24 = var5 + 15;
      float var25 = var8 ? 0.5F + 0.5F * (float)Math.sin(var10 / 160.0) : 0.0F;
      float var26 = this.a(new ClickGuiScreen.I_g("bindp", var2), var6 && com.duelsenjoyer.client.util.EntityUtil.b(1), 30.0F, 12.0F);
      float var27 = var26 * 1.0F;
      if (var15 > 0.01F) {
         this.a(var1, (var22 + var21) / 2.0F, (var23 + var24) / 2.0F, var20 * 0.6F, c(d(f_b, (0.2F + 0.18F * var25) * var15), var7));
      }

      int var28 = com.duelsenjoyer.client.theme.ThemeManager.a(f_h, -16777216, 0.45F);
      this.g(var1, var22, var23 + 2.0F, var21, var24 + 2.0F, g(6.0F), c(com.duelsenjoyer.client.theme.ThemeManager.a(var28, f_b, 0.25F * var15), var7));
      int var29 = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.a(f_h, -1, 0.1F + 0.06F * var14), f_b, 0.28F * var15);
      int var30 = com.duelsenjoyer.client.theme.ThemeManager.a(f_h, f_b, 0.12F * var15);
      this.a(var1, var22, var23 + var27, var21, var24 + var27, g(6.0F), c(var29, var7), c(var30, var7));
      this.d(
         var1,
         var22,
         var23 + var27,
         var21,
         var24 + var27,
         g(6.0F),
         c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_b, Math.max(var14 * 0.5F, var15)), 0.1F + 0.14F * var14 + (0.35F + 0.35F * var25) * var15), var7)
      );
      int var31 = c(var8 ? j(f_b) : com.duelsenjoyer.client.theme.ThemeManager.a(f_k, f_j, var14), var7);
      float var32 = var22 + 7.0F;
      float var33 = var23 + var27 + 5.0F;
      if (var9 && !var3.e()) {
         this.d(var1, var32 + 2.0F, var33 - 1.0F, var32 + 8.0F, var33 + 7.0F, 3.0F, var31);
         this.g(var1, var32 + 4.6F, var33, var32 + 5.4F, var33 + 2.5F, 0.4F, var31);
      } else {
         this.d(var1, var32, var33, var32 + 10.0F, var33 + 6.5F, 1.5F, var31);

         for (int var34 = 0; var34 < 3; var34++) {
            this.g(var1, var32 + 2.0F + var34 * 2.5F, var33 + 1.8F, var32 + 3.0F + var34 * 2.5F, var33 + 2.8F, 0.3F, var31);
         }

         this.g(var1, var32 + 3.0F, var33 + 4.0F, var32 + 7.0F, var33 + 5.0F, 0.3F, var31);
      }

      int var44 = var8 ? j(f_b) : (var9 ? com.duelsenjoyer.client.theme.ThemeManager.a(f_j, f_i, 0.6F + 0.4F * var14) : f_k);
      int var35 = Math.round(var22 + var17 + 10.0F);
      int var36 = Math.round(var23 + var27 + 4.0F);
      if (var9 && !var8) {
         this.c(var1, var12, var35, var36, c(var44, var7));
      } else {
         this.a(var1, var12, var35, var36, c(var44, var7));
      }

      float var37 = var21 - 8.0F;
      float var38 = (var23 + var24) / 2.0F + var27;
      boolean var39 = var16 > 0.5F
         && a(this.f_aF, this.f_aG, Math.round(var37 - 6.0F), Math.round(var38 - 6.0F), Math.round(var37 + 6.0F), Math.round(var38 + 6.0F));
      if (var16 > 0.01F) {
         float var40 = this.a(new ClickGuiScreen.I_g("bindxh", var2), var39);
         this.g(
            var1,
            var37 - 5.0F,
            var38 - 5.0F,
            var37 + 5.0F,
            var38 + 5.0F,
            5.0F,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, -42406, var40), (0.08F + 0.22F * var40) * var16), var7)
         );
         int var41 = c(d(com.duelsenjoyer.client.theme.ThemeManager.a(f_k, -1, var40), var16), var7);

         for (int var42 = -2; var42 <= 2; var42++) {
            this.g(var1, var37 + var42 - 0.5F, var38 + var42 - 0.5F, var37 + var42 + 0.5F, var38 + var42 + 0.5F, 0.3F, var41);
            this.g(var1, var37 + var42 - 0.5F, var38 - var42 - 0.5F, var37 + var42 + 0.5F, var38 - var42 + 0.5F, 0.3F, var41);
         }
      }

      this.d(this.j(), var5 - 3, this.k(), var5 + 17, var4x -> {
         if (var4x != 1 && !var39) {
            this.f_F = var2;
            a("click");
         } else {
            if (var3.d()) {
               var3.c();
               this.q(var2);
               a("off", 0.85F, 0.9F);
            }

            if (this.f_F == var2) {
               this.f_F = null;
            }
         }
      });
   }

   private void X() {
      boolean var1 = com.duelsenjoyer.client.util.EntityUtil.b(1) && this.minecraft.isWindowActive();
      this.f_gQ = var1 && !this.f_gP;
      this.f_gP = var1;
      boolean var2 = this.f_gM || this.f_gN || this.f_B != null;
      if (var2 && var1) {
         this.f_gR = true;
      } else if (this.f_gR && !var1) {
         this.f_gR = false;
         if (var2) {
            this.ab();
         }
      }
   }

   private void b(boolean var1, float var2, float var3) {
      boolean var4 = this.f_aG >= var2 && this.f_aG <= var2 + var3;
      this.f_gO = var4 ? this.f_aG - var2 : var3 / 2.0F;
      this.f_gM = !var1;
      this.f_gN = var1;
   }

   private void b(GuiGraphicsExtractor var1, int var2, float var3) {
      float var4 = this.w(var2);
      if (!(var4 <= 0.0F)) {
         boolean var5 = a(this.f_aF, this.f_aG, this.j(), this.l(), this.k() + 10, this.m());
         boolean var6 = this.f_gM || Math.abs(this.f_w - this.f_v) > 0.5F;
         float var7 = this.a("scrollbar", var5 || var6, 14.0F, 4.0F);
         boolean var8 = this.f_gM || a(this.f_aF, this.f_aG, this.k(), this.l(), this.k() + 14, this.m());
         float var9 = this.a((Object)"scrollbarw", var8);
         int var10 = this.m() - this.l();
         float var11 = Math.max(20.0F, var10 * var10 / (var10 + var4));
         float var12 = this.l() + (var10 - var11) * (this.f_v / var4);
         float var13 = this.k() + 4 - var9;
         float var14 = this.k() + 7 + 0.5F * var9;
         if (this.f_gM) {
            float var15 = var10 - var11;
            float var16 = var15 > 0.0F ? c(((float)this.f_aG - this.l() - this.f_gO) / var15) : 0.0F;
            this.f_w = var16 * var4;
            this.f_v = this.f_w;
            var12 = this.l() + var15 * var16;
         }

         float var17 = var12;
         if (this.f_gQ && var8 && !this.f_gM) {
            this.b(false, var17, var11);
         }

         this.c(this.k(), this.l(), this.k() + 14, this.m(), var3x -> {
            if (var3x == 0) {
               this.b(false, var17, var11);
            }
         });
         this.g(var1, var13, this.l(), var14, this.m(), 1.5F + var9, c(d(-1, 0.04F * var7), var3));
         this.a(
            var1,
            var13,
            var12,
            var14,
            var12 + var11,
            1.5F + var9,
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, j(f_b), var7), 0.25F + 0.4F * var7), var3),
            c(d(com.duelsenjoyer.client.theme.ThemeManager.a(-1, f_m, var7), 0.15F + 0.35F * var7), var3)
         );
      }
   }

   private void g(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this.a(var1, var2, var3, var4, var5, var6, true, true, true, true, var7);
   }

   static Identifier f(int var0) {
      return f_bN.computeIfAbsent(var0, var0x -> {
         int var1 = var0x * 2;
         NativeImage var2 = new NativeImage(var1, var1, false);

         for (int var3 = 0; var3 < var1; var3++) {
            for (int var4 = 0; var4 < var1; var4++) {
               float var5 = var4 + 0.5F - var0x.intValue();
               float var6 = var3 + 0.5F - var0x.intValue();
               float var7 = j(var0x.intValue(), (float)Math.sqrt(var5 * var5 + var6 * var6));
               var2.setPixel(var4, var3, Math.round(var7 * 255.0F) << 24 | 16777215);
            }
         }

         return a("circle_" + var0x, var2);
      });
   }

   static Identifier a(String var0, NativeImage var1) {
      Identifier var2 = Identifier.fromNamespaceAndPath("duelsenjoyer", "gui/" + var0);
      ClickGuiScreen.I_n var3 = new ClickGuiScreen.I_n(var0, var1);
      var3.upload();
      var3.a();
      Minecraft.getInstance().getTextureManager().register(var2, var3);
      return var2;
   }

   private void b(GuiGraphicsExtractor var1, float var2, float var3, float var4, int var5) {
      if (var5 >>> 24 != 0 && var4 > 0.0F) {
         float var6 = this.f_J;
         int var7 = Math.round((var2 - var4) * var6);
         int var8 = Math.round((var3 - var4) * var6);
         int var9 = Math.round((var2 + var4) * var6);
         int var10 = Math.round((var3 + var4) * var6);
         int var11 = var9 - var7;
         int var12 = var10 - var8;
         if (var11 > 0 && var12 > 0) {
            int var13 = Math.round(Math.min(var4 * var6, Math.min(var11, var12) / 2.0F));
            Matrix3x2fStack var14 = var1.pose();
            var14.pushMatrix();
            var14.scale(1.0F / var6, 1.0F / var6);
            if (var13 < 1) {
               a(var1, var7, var8, var9, var10, var5);
            } else {
               int var15 = var13 * 2;
               e(var1).blit(RenderPipelines.GUI_TEXTURED, f(var13), var7, var8, 0.0F, 0.0F, var11, var12, var15, var15, var15, var15, var5);
            }

            var14.popMatrix();
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      this.g(var1, var2, var4, var3, var4 + 1.0F / this.f_J, 0.0F, var5);
   }

   private void c(com.duelsenjoyer.client.module.Module var1) {
      a("tab", 1.08F, 0.95F);
      this.ac();
      if (this.f_A == null) {
         this.f_bj = this.f_w;
      }

      this.f_A = var1;
      this.f_F = null;
      this.Z();
   }

   private void Y() {
      a("tab", 0.9F, 0.95F);
      this.ac();
      this.f_A = null;
      this.f_F = null;
      this.f_B = null;
      this.f_v = this.f_bj;
      this.f_w = this.f_bj;
   }

   private void Z() {
      this.aa();
   }

   private void aa() {
      this.f_v = 0.0F;
      this.f_w = 0.0F;
   }

   private float w(int var1) {
      return Math.max(0, var1 - (this.m() - this.l()));
   }

   private void x(int var1) {
      float var2 = this.f_D > this.f_C ? Math.max(0.0F, Math.min(1.0F, (float)(var1 - this.f_C) / (this.f_D - this.f_C))) : 0.0F;
      if (this.f_B instanceof com.duelsenjoyer.client.setting.RangeSetting var15) {
         this.a(var15, var2, var1);
      } else {
         if (this.f_B instanceof com.duelsenjoyer.client.setting.IntSetting var16) {
            int var5 = Math.round(var16.f_c + var2 * (var16.f_d - var16.f_c));
            var5 = (int)Math.round((double)var5 / var16.f_e) * var16.f_e;
            var5 = Math.max(var16.f_a, Math.min(var16.f_b, var5));
            if (var5 != var16.get()) {
               var16.set(var5);
               this.i(var2);
            }
         } else if (this.f_B instanceof com.duelsenjoyer.client.setting.DoubleSetting var19) {
            double var6 = var19.f_c + var2 * (var19.f_d - var19.f_c);
            double var8 = Math.pow(10.0, Math.max(0, var19.f_e));
            var6 = Math.max(var19.f_a, Math.min(var19.f_b, Math.round(var6 * var8) / var8));
            if (var19.f_f) {
               if (this.f_E == null || this.f_E != var6) {
                  this.i(var2);
               }

               this.f_E = var6;
            } else if (var6 != var19.get()) {
               var19.set(var6);
               this.i(var2);
            }
         } else if (this.f_B instanceof com.duelsenjoyer.client.setting.ColorSetting var21) {
            com.duelsenjoyer.client.setting.SettingColor var7 = var21.get();
            float[] var22 = Color.RGBtoHSB(var7.f_a, var7.f_b, var7.f_c, (float[])null);
            float var9 = var22[1] < 0.05F ? 1.0F : var22[1];
            float var10 = var22[2] < 0.05F ? 1.0F : var22[2];
            int var11 = Color.HSBtoRGB(Math.min(var2, 0.999F), var9, var10);
            com.duelsenjoyer.client.setting.SettingColor var12 = new com.duelsenjoyer.client.setting.SettingColor(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, var7.f_d);
            if (var12.f_a != var7.f_a || var12.f_b != var7.f_b || var12.f_c != var7.f_c) {
               var21.set(var12);
               this.i(var2);
            }
         }
      }
   }

   private void ab() {
      this.f_gM = false;
      this.f_gN = false;
      if (this.f_B instanceof com.duelsenjoyer.client.setting.DoubleSetting var2 && this.f_E != null) {
         var2.set(this.f_E);
      }

      this.f_B = null;
      this.f_E = null;
   }

   private void ac() {
      StringSetting var1 = this.f_G;
      String var2 = this.f_H;
      this.f_G = null;
      this.f_H = "";
      this.f_dS = null;
      if (var1 != null) {
         var1.set(var2);
      }
   }

   private Keybind p(Object var1) {
      Keybind var2;
      if (var1 instanceof com.duelsenjoyer.client.setting.KeybindSetting var3) {
         var2 = var3.get();
      } else {
         var2 = ((com.duelsenjoyer.client.module.Module)var1).keybind;
      }

      return var2;
   }

   private void q(Object var1) {
      if (var1 instanceof com.duelsenjoyer.client.setting.KeybindSetting var2) {
         var2.onChanged();
      } else if (var1 instanceof com.duelsenjoyer.client.module.utility.DuelsGui var3) {
         var3.a();
      }
   }

   private Item ad() {
      if (this.minecraft.player == null) {
         return null;
      }

      ItemStack var1 = this.minecraft.player.getMainHandItem();
      return var1.isEmpty() ? null : var1.getItem();
   }

   private static void a(com.duelsenjoyer.client.setting.Setting var0, int var1) {
      Enum var2 = (Enum)var0.get();
      Object[] var3 = var2.getDeclaringClass().getEnumConstants();
      var0.set(var3[Math.floorMod(var2.ordinal() + var1, var3.length)]);
      if ("sound-pack".equals(var0.name)) {
         a(com.duelsenjoyer.client.theme.ThemeManager.c(), "on", 1.0F, 1.0F);
      } else {
         a("click", var1 > 0 ? 1.06F : 0.94F, 1.0F);
      }
   }

   private void a(int var1, int var2, int var3, int var4, IntConsumer var5) {
      this.f_s.add(new ClickGuiScreen.I_c(var1, var2, var3, var4, var5, false, var1, var2, var3, var4, -1.0F));
   }

   private void a(int var1, int var2, int var3, int var4, float var5, IntConsumer var6) {
      this.f_s.add(new ClickGuiScreen.I_c(var1, var2, var3, var4, var6, false, var1, var2, var3, var4, var5));
   }

   private void a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, IntConsumer var10) {
      this.f_s.add(new ClickGuiScreen.I_c(var1, var2, var3, var4, var10, false, var5, var6, var7, var8, var9));
   }

   private void b(int var1, int var2, int var3, int var4, IntConsumer var5) {
      int var6 = Math.max(var2, this.l());
      int var7 = Math.min(var4, this.m());
      if (var7 > var6 && var3 > var1) {
         this.c(var1, var6, var3, var7, var5);
      }
   }

   private void c(int var1, int var2, int var3, int var4, IntConsumer var5) {
      this.f_s.add(new ClickGuiScreen.I_c(var1, var2, var3, var4, var5, true, var1, var2, var3, var4, -1.0F));
   }

   private void d(int var1, int var2, int var3, int var4, IntConsumer var5) {
      int var6 = Math.max(var2, this.l());
      int var7 = Math.min(var4, this.m());
      if (var7 > var6) {
         this.a(var1, var6, var3, var7, var5);
      }
   }

   private void b(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, IntConsumer var10) {
      int var11 = this.l();
      int var12 = this.m();
      int var13 = Math.max(var2, var11);
      int var14 = Math.min(var4, var12);
      if (var14 > var13) {
         this.f_s.add(new ClickGuiScreen.I_c(var1, var13, var3, var14, var10, false, var5, Math.max(var6, var11), var7, Math.min(var8, var12), var9));
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var3 = this.a(var1.x());
      double var5 = this.b(var1.y());
      int var7 = var1.button();
      if (!this.g()) {
         return true;
      }

      if (!this.f()) {
         float var8 = Math.max(0.05F, this.f_bY);
         float var9 = this.d(this.f_bZ);
         double var10 = (this.f_bx + this.f_bz) / 2.0;
         double var12 = (this.f_by + this.f_bA) / 2.0;
         var3 = (var3 - var10) / var8 + var10;
         var5 = (var5 - var12 - var9) / var8 + var12;
      }

      if (this.f_F != null) {
         Keybind var18 = this.p(this.f_F);
         if (var18.b(false, var7, 0)) {
            var18.a(false, var7, 0);
            this.q(this.f_F);
            a("on");
         }

         this.f_F = null;
         return true;
      } else {
         this.f_cV = this.f_cU;
         this.f_cU = null;

         for (int var16 = this.f_s.size() - 1; var16 >= 0; var16--) {
            ClickGuiScreen.I_c var19 = this.f_s.get(var16);
            if (a(var3, var5, var19.a, var19.b, var19.c, var19.d)) {
               if (this.f_G != null) {
                  this.ac();
               }

               int var20 = f_be;
               var19.e.accept(com.duelsenjoyer.client.util.EntityUtil.c(var7));
               this.f_cV = null;
               if (var19.f) {
                  return true;
               }

               long var11 = Util.getMillis();
               float var13 = (var19.g + var19.i) / 2.0F;
               float var14 = (var19.h + var19.j) / 2.0F;
               boolean var15 = !this.f_X
                  && var11 - this.f_da < 250L
                  && this.f_cZ > this.f_cX
                  && var13 >= this.f_cW
                  && var13 <= this.f_cY
                  && var14 >= this.f_cX
                  && var14 <= this.f_cZ;
               this.f_bJ
                  .add(
                     new ClickGuiScreen.I_m(
                        var19.g,
                        var19.h,
                        var19.i,
                        var19.j,
                        a(var19),
                        (float)var3,
                        (float)var5,
                        var11,
                        var15 ? this.f_v : 0.0F / 0.0F,
                        this.f_cW,
                        this.f_cX,
                        this.f_cY,
                        this.f_cZ
                     )
                  );
               this.f_aO = var11;
               if (f_be == var20) {
                  a("click");
               }

               return true;
            }
         }

         this.f_cV = null;
         this.ac();
         double var17 = this.a(var1.x());
         double var21 = this.b(var1.y());
         if (!this.f_cF && !a(var17, var21, this.f_bx, this.f_by, this.f_bz, this.f_bA)) {
            this.i((float)var17, (float)var21);
         }

         return super.mouseClicked(var1, var2);
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      if (this.f_gR && com.duelsenjoyer.client.util.EntityUtil.b(1)) {
         return true;
      } else {
         this.f_gM = false;
         this.f_gN = false;
         if (this.f_B != null) {
            this.ab();
            return true;
         } else {
            return super.mouseReleased(var1);
         }
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (!this.f_X && !this.f_cF && this.f_bB > this.f_bx && a(this.a(var1), this.b(var3), this.f_bx, this.f_by, this.f_bB, this.f_bA)) {
         if (this.f_aT > 0) {
            this.f_aS = Math.max(0.0F, Math.min(this.f_aT, this.f_aS - (float)(var7 * 24.0)));
         }

         return true;
      } else {
         if (this.f_X) {
            this.f_ab -= (float)(var7 * 32.0);
         } else {
            this.f_w -= (float)(var7 * 32.0);
         }

         return true;
      }
   }

   public boolean keyPressed(KeyEvent var1) {
      int var2 = var1.key();
      int var3 = var1.modifiers();
      if (this.f_aH != 0L) {
         return true;
      }

      if (this.f_cF) {
         return this.a(var1);
      }

      if (var2 == 42 || var1.isPaste()) {
         this.f_bb = Util.getMillis();
      }

      if (this.f_F != null) {
         Keybind var8 = this.p(this.f_F);
         if (var2 == 41) {
            var8.c();
            a("off", 0.85F, 0.9F);
         } else if (var8.b(true, var2, var3)) {
            var8.a(true, var2, var3);
            a("on");
         }

         this.q(this.f_F);
         this.f_F = null;
         return true;
      } else if (this.f_X) {
         if (var2 == 41) {
            this.z();
            return true;
         } else {
            return super.keyPressed(var1);
         }
      } else if (var2 == 41 && this.f_cU != null && this.f_G == null) {
         Object var7 = this.f_cU;
         if (this.f(var7).isEmpty()) {
            this.f_cU = null;
            a("tick", 0.85F, 0.5F);
         } else if ("search".equals(var7)) {
            this.f_u = "";
            this.aa();
         } else if ("hubq".equals(var7)) {
            com.duelsenjoyer.client.util.hub.HubE.f_a.a("");
            this.aa();
         } else if ("gameq".equals(var7)) {
            com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.a("");
            this.aa();
         } else if ("cfgname".equals(var7)) {
            this.f_bl = "";
         } else if ("friend".equals(var7)) {
            this.f_bm = "";
         } else if ("list".equals(var7)) {
            this.f_z = "";
            this.aa();
         } else {
            this.f_cU = null;
         }

         return true;
      } else {
         boolean var4 = (var3 & InputQuirks.EDIT_SHORTCUT_KEY_MODIFIER) != 0;
         if (var1.isPaste()) {
            String var5 = this.minecraft.keyboardHandler.getClipboard();
            if (var5 == null) {
               return true;
            }

            var5 = var5.replace("\r", "").replace("\n", "").trim();
            if (this.f_G != null) {
               this.f_H = f(this.f_H + var5, 1024);
            } else if (this.f_y != null) {
               this.f_z = f(this.f_z + var5, 64);
               this.e((Object)"list");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Configs && this.f_do == ClickGuiScreen.I_e.BROWSE) {
               String var12 = com.duelsenjoyer.client.util.hub.HubE.f_a.f_l + var5;
               com.duelsenjoyer.client.util.hub.HubE.f_a.a(f(var12, 40));
               this.aa();
               this.e((Object)"hubq");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Configs && this.f_do == ClickGuiScreen.I_e.LOCAL) {
               String var11 = this.f_bl + var5;
               this.f_bl = f(var11, 32);
               this.e((Object)"cfgname");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Games && this.f_dr == ClickGuiScreen.I_b.BROWSE) {
               String var10 = com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f_i + var5;
               com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.a(f(var10, 40));
               this.aa();
               this.e((Object)"gameq");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Friends && !this.f_dt) {
               String var6 = this.f_bm + var5;
               this.f_bm = f(var6, 32);
               this.e((Object)"friend");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Modules) {
               this.f_u = f(this.f_u + var5, 24);
               this.aa();
               this.e((Object)"search");
            }

            return true;
         } else if (var4 && var2 == 42) {
            if (this.f_G != null) {
               this.f_H = "";
            } else if (this.f_y != null) {
               this.f_z = "";
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Configs && this.f_do == ClickGuiScreen.I_e.BROWSE) {
               com.duelsenjoyer.client.util.hub.HubE.f_a.a("");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Configs && this.f_do == ClickGuiScreen.I_e.LOCAL) {
               this.f_bl = "";
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Games && this.f_dr == ClickGuiScreen.I_b.BROWSE) {
               com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.a("");
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Friends && !this.f_dt) {
               this.f_bm = "";
            } else if (this.f_A == null && this.f_bk == ClickGuiScreen.I_r.Modules) {
               this.f_u = "";
            }

            return true;
         } else {
            if (var2 == 41 && this.f_A == null && this.f_y == null && this.f_G == null && this.L()) {
               return super.keyPressed(var1);
            }

            if (this.f_bk == ClickGuiScreen.I_r.Games && this.f_A == null && this.f_y == null && this.f_G == null) {
               this.n(var2);
               return true;
            }

            if (this.f_bk == ClickGuiScreen.I_r.Configs && this.f_A == null && this.f_y == null && this.f_G == null) {
               if (this.f_do != ClickGuiScreen.I_e.LOCAL) {
                  this.p(var2);
               } else if (var2 == 41 && this.f_bp != null) {
                  this.f_bp = null;
                  a("tab", 0.9F, 0.9F);
               } else if (var2 == 40 || var2 == 88) {
                  this.Q();
               } else if (var2 == 42 && !this.f_bl.isEmpty()) {
                  this.f_bl = p(this.f_bl);
                  this.e((Object)"cfgname");
               }

               return true;
            } else if (this.f_bk == ClickGuiScreen.I_r.Friends && this.f_A == null && this.f_y == null && this.f_G == null) {
               if (this.f_dt) {
                  if (var2 == 41) {
                     this.f_dt = false;
                     this.f_B = null;
                     this.Z();
                     a("tab", 0.9F, 0.95F);
                  }
               } else if (var2 == 40 || var2 == 88) {
                  this.P();
               } else if (var2 == 42 && !this.f_bm.isEmpty()) {
                  this.f_bm = p(this.f_bm);
                  this.e((Object)"friend");
               }

               return true;
            } else if (this.f_G != null) {
               if (var2 == 40 || var2 == 88) {
                  this.ac();
               } else if (var2 == 41) {
                  this.f_G = null;
                  this.f_H = "";
               } else if (var2 == 42 && !this.f_H.isEmpty()) {
                  this.f_H = p(this.f_H);
               }

               return true;
            } else if (this.f_y == null) {
               if (var2 == 41 && this.f_A != null) {
                  this.Y();
                  return true;
               } else if (this.f_A == null && var2 == 41 && !this.f_u.isEmpty()) {
                  this.f_u = "";
                  return true;
               } else if (this.f_A == null && var2 == 42 && !this.f_u.isEmpty()) {
                  this.f_u = p(this.f_u);
                  this.aa();
                  this.e((Object)"search");
                  return true;
               } else {
                  return super.keyPressed(var1);
               }
            } else {
               if (var2 == 40 || var2 == 88) {
                  this.T();
               } else if (var2 == 41) {
                  if (!this.f_z.isEmpty()) {
                     this.f_z = "";
                  } else {
                     this.R();
                  }
               } else if (var2 == 42 && !this.f_z.isEmpty()) {
                  this.f_z = p(this.f_z);
                  this.aa();
                  this.e((Object)"list");
               }

               return true;
            }
         }
      }
   }

   private static String p(String var0) {
      return var0.isEmpty() ? var0 : var0.substring(0, var0.offsetByCodePoints(var0.length(), -1));
   }

   private static String f(String var0, int var1) {
      return var0.length() <= var1 ? var0 : var0.substring(0, Character.isHighSurrogate(var0.charAt(var1 - 1)) ? var1 - 1 : var1);
   }

   public boolean charTyped(CharacterEvent var1) {
      this.f_bb = Util.getMillis();
      String var2 = var1.codepointAsString();
      if (this.f_cF) {
         if (var2 != null && this.f_aH == 0L) {
            this.e(var2);
            this.e((Object)"lic");
         }

         return true;
      } else {
         if (this.f_X) {
            return true;
         }

         if (var2 == null || var2.isEmpty() || Character.isISOControl(var2.charAt(0))) {
            return false;
         }

         if (this.f_bk == ClickGuiScreen.I_r.Configs && this.f_A == null && this.f_y == null && this.f_G == null) {
            if (this.f_do == ClickGuiScreen.I_e.BROWSE) {
               com.duelsenjoyer.client.util.hub.HubE var4 = com.duelsenjoyer.client.util.hub.HubE.f_a;
               if (var4.f_l.length() < 40) {
                  var4.a(var4.f_l + var2);
                  this.aa();
               }

               this.e((Object)"hubq");
            } else if (this.f_do == ClickGuiScreen.I_e.LOCAL && this.f_bl.length() < 32) {
               this.f_bl = this.f_bl + var2;
               this.e((Object)"cfgname");
            }

            return true;
         } else if (this.f_bk == ClickGuiScreen.I_r.Games && this.f_A == null && this.f_y == null && this.f_G == null) {
            if (this.f_dr == ClickGuiScreen.I_b.BROWSE) {
               com.duelsenjoyer.client.util.hub.HubE.I_a var3 = com.duelsenjoyer.client.util.hub.HubE.f_a.f_b;
               if (var3.f_i.length() < 40) {
                  var3.a(var3.f_i + var2);
                  this.aa();
               }

               this.e((Object)"gameq");
            }

            return true;
         } else if (this.f_bk == ClickGuiScreen.I_r.Friends && this.f_A == null && this.f_y == null && this.f_G == null) {
            if (!this.f_dt && this.f_bm.length() < 32) {
               this.f_bm = this.f_bm + var2;
               this.e((Object)"friend");
            }

            return true;
         } else if (this.f_G != null) {
            if (this.f_H.length() < 1024) {
               this.f_H = this.f_H + var2;
            }

            return true;
         } else if (this.f_y != null) {
            if (this.f_z.length() < 64) {
               this.f_z = this.f_z + var2;
            }

            this.e((Object)"list");
            this.aa();
            return true;
         } else if (this.f_bk == ClickGuiScreen.I_r.Modules && this.f_A == null && this.f_u.length() < 24) {
            this.f_u = this.f_u + var2;
            this.aa();
            this.e((Object)"search");
            return true;
         } else {
            return false;
         }
      }
   }

   public void removed() {
      com.duelsenjoyer.client.util.EntityUtil.a(this, false);
      this.ac();
      this.ab();
      com.duelsenjoyer.client.util.hub.HubD.a();
      com.duelsenjoyer.client.ConfigManager.b();
      super.removed();
   }

   public boolean isPauseScreen() {
      return false;
   }

   private String g(String var1, int var2) {
      if (this.b(var1) <= var2) {
         return var1;
      }

      while (!var1.isEmpty() && this.b("…" + var1) > var2) {
         var1 = var1.substring(Character.charCount(var1.codePointAt(0)));
      }

      return "…" + var1;
   }

   private static boolean a(double var0, double var2, int var4, int var5, int var6, int var7) {
      return var0 >= var4 && var0 < var6 && var2 >= var5 && var2 < var7;
   }

   private static int c(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * var1);
      return var2 << 24 | var0 & 16777215;
   }

   private static int d(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   private static int b(int var0, int var1, float var2) {
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static final class I_a implements com.duelsenjoyer.client.util.combat.CombatB.I_a {
      com.duelsenjoyer.client.util.QuadBatchRenderer f_a;
      GuiGraphicsExtractor f_b;
      float f_c = 1.0F;

      @Override
      public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12) {
         if (this.f_c < 0.999F) {
            var9 = Math.round((var9 >>> 24) * this.f_c) << 24 | var9 & 16777215;
            var10 = Math.round((var10 >>> 24) * this.f_c) << 24 | var10 & 16777215;
            var11 = Math.round((var11 >>> 24) * this.f_c) << 24 | var11 & 16777215;
            var12 = Math.round((var12 >>> 24) * this.f_c) << 24 | var12 & 16777215;
         }

         this.f_a.a(this.f_b, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      }
   }

   private enum I_b {
      BROWSE,
      MINE,
      DETAIL,
      PUBLISH;
   }

   private record I_c(int a, int b, int c, int d, IntConsumer e, boolean f, float g, float h, float i, float j, float k) {
   }

   private record I_d(
      boolean a,
      String b,
      String c,
      String d,
      List<String> e,
      String f,
      boolean g,
      boolean h,
      boolean i,
      int j,
      int k,
      int l,
      boolean m,
      String n,
      long o,
      int p,
      int q,
      int r,
      List<String> s
   ) {
      static ClickGuiScreen.I_d a(com.duelsenjoyer.client.util.hub.HubB var0) {
         return new ClickGuiScreen.I_d(
            false,
            var0.f_a,
            var0.f_b,
            var0.f_c,
            var0.f_d,
            var0.f_e,
            var0.f_f,
            var0.f_h,
            var0.f_g,
            var0.f_i,
            var0.f_j,
            var0.f_k,
            var0.f_m,
            var0.f_n,
            var0.f_p,
            0,
            0,
            0,
            var0.f_o
         );
      }

      static ClickGuiScreen.I_d a(com.duelsenjoyer.client.util.hub.HubC var0) {
         return new ClickGuiScreen.I_d(
            true,
            var0.f_a,
            var0.f_b,
            var0.f_c,
            var0.f_d,
            var0.f_e,
            var0.f_f,
            var0.f_h,
            var0.f_g,
            var0.f_i,
            var0.f_j,
            var0.f_k,
            var0.f_m,
            var0.f_q,
            var0.f_r,
            var0.f_n,
            var0.f_o,
            var0.f_p,
            List.of()
         );
      }

      String m_a() {
         return (this.a ? "g:" : "c:") + this.b;
      }

      public boolean m_b() {
         return this.a;
      }

      public String c() {
         return this.b;
      }

      public String d() {
         return this.c;
      }

      public String m_e() {
         return this.d;
      }

      public List<String> m_f() {
         return this.e;
      }

      public String m_g() {
         return this.f;
      }

      public boolean h() {
         return this.g;
      }

      public boolean i() {
         return this.h;
      }

      public boolean m_j() {
         return this.i;
      }

      public int k() {
         return this.j;
      }

      public int l() {
         return this.k;
      }

      public int m_m() {
         return this.l;
      }

      public boolean m_n() {
         return this.m;
      }

      public String m_o() {
         return this.n;
      }

      public long m_p() {
         return this.o;
      }

      public int q() {
         return this.p;
      }

      public int r() {
         return this.q;
      }

      public int m_s() {
         return this.r;
      }

      public List<String> t() {
         return this.s;
      }
   }

   private enum I_e {
      LOCAL,
      BROWSE,
      MINE,
      DETAIL,
      PUBLISH;
   }

   private static final class I_f {
      private final List<float[]> f_a = new ArrayList<>();

      ClickGuiScreen.I_f a(float var1, float... var2) {
         for (int var3 = 0; var3 + 3 < var2.length; var3 += 2) {
            this.f_a.add(new float[]{0.0F, var2[var3], var2[var3 + 1], var2[var3 + 2], var2[var3 + 3], var1});
         }

         return this;
      }

      ClickGuiScreen.I_f a(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         float var8 = var2;
         float var9 = var3;

         for (int var10 = 1; var10 <= 12; var10++) {
            float var11 = var10 / 12.0F;
            float var12 = 1.0F - var11;
            float var13 = var12 * var12 * var2 + 2.0F * var12 * var11 * var4 + var11 * var11 * var6;
            float var14 = var12 * var12 * var3 + 2.0F * var12 * var11 * var5 + var11 * var11 * var7;
            this.f_a.add(new float[]{0.0F, var8, var9, var13, var14, var1});
            var8 = var13;
            var9 = var14;
         }

         return this;
      }

      ClickGuiScreen.I_f a(float var1, float var2, float var3) {
         this.f_a.add(new float[]{1.0F, var1, var2, var3});
         return this;
      }

      ClickGuiScreen.I_f a(float var1, float var2, float var3, float var4) {
         this.f_a.add(new float[]{2.0F, var1, var2, var3, var4});
         return this;
      }

      ClickGuiScreen.I_f a(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.f_a.add(new float[]{3.0F, var1, var2, var3, var4, var5, var6});
         return this;
      }

      ClickGuiScreen.I_f a(float var1, float var2, float var3, float var4, float var5) {
         this.f_a.add(new float[]{4.0F, var1, var2, var3, var4, var5});
         return this;
      }

      ClickGuiScreen.I_f b(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.f_a.add(new float[]{6.0F, var1, var2, var3, var4, var5, var6, var7});
         return this;
      }

      ClickGuiScreen.I_f a(float[] var1) {
         float[] var2 = new float[2 + var1.length];
         var2[0] = 7.0F;
         var2[1] = var1.length / 2;
         System.arraycopy(var1, 0, var2, 2, var1.length);
         this.f_a.add(var2);
         return this;
      }

      ClickGuiScreen.I_f b(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.f_a.add(new float[]{5.0F, var1, var2, var3, var4, var5, var6});
         return this;
      }

      void a(String var1) {
         ClickGuiScreen.f_bK.put(var1, this.f_a.toArray(new float[0][]));
      }
   }

   private record I_g(String a, Object b) {
   }

   private record I_h(com.duelsenjoyer.client.module.Module a, com.duelsenjoyer.client.module.Module b) {
   }

   private interface I_i {
      int at(float var1, float var2);
   }

   private record I_j(float a, float b, float c, float d, float e, boolean f, long g) {
   }

   private static final class I_k implements com.duelsenjoyer.client.util.pet.PetC.I_a {
      com.duelsenjoyer.client.util.QuadBatchRenderer f_a;
      GuiGraphicsExtractor f_b;
      float f_c = 1.0F;

      private int a(int var1) {
         return this.f_c >= 0.999F ? var1 : Math.round((var1 >>> 24) * this.f_c) << 24 | var1 & 16777215;
      }

      @Override
      public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12) {
         this.f_a.a(this.f_b, var1, var2, var3, var4, var5, var6, var7, var8, this.a(var9), this.a(var10), this.a(var11), this.a(var12));
      }
   }

   private static final class I_l extends com.duelsenjoyer.client.setting.CollectionSetting<Object, List<Object>> {
      private final Function<Object, String> f_a;
      private final Supplier<List<Object>> f_b;
      private final Predicate<Object> f_c;
      private List<Object> f_d;

      private I_l(com.duelsenjoyer.client.setting.Setting<?> var1, Object var2, Function<Object, String> var3, Supplier<List<Object>> var4, Predicate<Object> var5) {
         super(var1.name, var1.description, new ArrayList<>(List.of(var2)), (Consumer<List<Object>>)null, (com.duelsenjoyer.client.setting.Setting.VisibleCondition)null);
         this.f_a = var3;
         this.f_b = var4;
         this.f_c = var5;
      }

      static ClickGuiScreen.I_l a(com.duelsenjoyer.client.setting.ItemSetting var0) {
         return new ClickGuiScreen.I_l(var0, var0.get(), var0x -> BuiltInRegistries.ITEM.getKey((Item)var0x).toString(), () -> {
            ArrayList var1 = new ArrayList();
            Stream<Item> var2 = BuiltInRegistries.ITEM.stream();

            for (Item var4 : (Iterable<Item>)var2::iterator) {
               if (var4 != Items.AIR && (var0.f_a == null || var0.f_a.test(var4))) {
                  var1.add(var4);
               }
            }

            return var1;
         }, var1 -> var0.set((Item)var1));
      }

      static ClickGuiScreen.I_l a(com.duelsenjoyer.client.setting.BlockSetting var0) {
         return new ClickGuiScreen.I_l(var0, var0.get(), var0x -> BuiltInRegistries.BLOCK.getKey((Block)var0x).toString(), () -> {
            ArrayList var1 = new ArrayList();
            Stream<Block> var2 = BuiltInRegistries.BLOCK.stream();

            for (Block var4 : (Iterable<Block>)var2::iterator) {
               if (var4 != Blocks.AIR && (var0.f_a == null || var0.f_a.test(var4))) {
                  var1.add(var4);
               }
            }

            return var1;
         }, var1 -> var0.set((Block)var1));
      }

      @Override
      public String a(Object var1) {
         return this.f_a.apply(var1);
      }

      @Override
      public Object a(String var1) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT).replace(' ', '_');

         for (Object var4 : this.a()) {
            String var5 = this.a(var4);
            if (var5.equals(var2) || var5.equals("minecraft:" + var2)) {
               return var4;
            }
         }

         return null;
      }

      @Override
      public List<Object> a() {
         if (this.f_d == null) {
            this.f_d = this.f_b.get();
         }

         return this.f_d;
      }

      @Override
      public boolean b(Object var1) {
         if (!this.f_c.test(var1)) {
            return false;
         }

         this.value.clear();
         this.value.add(var1);
         return true;
      }

      @Override
      public void c(Object var1) {
      }
   }

   private record I_m(float a, float b, float c, float d, float e, float f, float g, long h, float i, int j, int k, int l, int m) {
   }

   private static final class I_n extends DynamicTexture {
      I_n(String var1, NativeImage var2) {
         super(() -> "duelsenjoyer " + var1, var2);
      }

      void a() {
         try {
            this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
         } catch (Throwable var2) {
         }
      }
   }

   private static final class I_o {
      float f_a;
      float f_b;
      boolean f_c;

      float a(float var1, float var2, float var3, float var4) {
         com.duelsenjoyer.client.theme.ThemeManager.I_d var5 = com.duelsenjoyer.client.theme.ThemeManager.b();
         return this.b(var1, var5.stiffness(var2), var5.damping(var2, var3), var4);
      }

      float b(float var1, float var2, float var3, float var4) {
         if (!this.f_c) {
            this.a(var1);
            return this.f_a;
         }

         float var5 = var4;

         while (var5 > 0.0F) {
            float var6 = Math.min(var5, 0.004166667F);
            this.f_b = this.f_b + (var2 * (var1 - this.f_a) - var3 * this.f_b) * var6;
            this.f_a = this.f_a + this.f_b * var6;
            var5 -= var6;
         }

         if (Math.abs(var1 - this.f_a) < 0.002F && Math.abs(this.f_b) < 0.02F) {
            this.f_a = var1;
            this.f_b = 0.0F;
         }

         return this.f_a;
      }

      void a(float var1) {
         this.f_a = var1;
         this.f_b = 0.0F;
         this.f_c = true;
      }
   }

   private static final class I_p {
      final String f_a;
      final float f_b;
      final ClickGuiScreen.I_i f_c;
      final Identifier[] f_d = new Identifier[513];
      final Future<NativeImage>[] f_e = new Future[513];

      I_p(String var1, float var2, ClickGuiScreen.I_i var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }

      int a(int var1) {
         int var2 = Math.max(3, Math.min(512, var1));
         return var2 <= 16 ? var2 : (var2 <= 48 ? var2 + 2 & -4 : var2 + 4 & -8);
      }

      int b(int var1) {
         return Math.max(2, Math.round(var1 * this.f_b));
      }

      Identifier c(int var1) {
         Identifier var2 = this.f_d[var1];
         if (var2 == null) {
            Future var3 = this.f_e[var1];
            if (var3 == null) {
               int var4 = this.b(var1);
               ClickGuiScreen.I_i var5 = this.f_c;
               this.f_e[var1] = ClickGuiScreen.f_eb.submit(() -> ClickGuiScreen.a(var4, var1, var5));
            } else if (var3.isDone() && var3 != ClickGuiScreen.f_ec) {
               try {
                  var2 = ClickGuiScreen.a(this.f_a + "_" + var1, (NativeImage)var3.get());
                  this.f_d[var1] = var2;
                  this.f_e[var1] = null;
               } catch (Exception var6) {
                  this.f_e[var1] = ClickGuiScreen.f_ec;
               }
            }
         }

         return var2;
      }
   }

   private record I_q(Object a) {
   }

   private enum I_r {
      Modules,
      Configs,
      Games,
      Friends,
      Menu;
   }

   private static final class I_s {
      int f_a;
      String f_b;
   }

   private static final class I_t {
      double f_a = 0.0 / 0.0;
      int f_b = -1;
      String f_c;
   }
}
