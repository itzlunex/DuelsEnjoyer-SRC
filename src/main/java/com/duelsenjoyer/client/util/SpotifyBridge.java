package com.duelsenjoyer.client.util;

import com.duelsenjoyer.client.DuelsenjoyerClient;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.lang.ProcessBuilder.Redirect;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import javax.imageio.ImageIO;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class SpotifyBridge {
   private static final SpotifyBridge.I_d f_a = a(SpotifyBridge.I_e.OFF);
   private static final String f_b = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
   private static final boolean f_c = f_b.contains("win");
   private static final boolean f_d = !f_c && (f_b.contains("mac") || f_b.contains("darwin"));
   private static final long f_e = 180000L;
   private static final long f_f = 4000L;
   private static final long f_g = 9000L;
   private static final long f_h = 120000L;
   private static final long f_i = 1800000L;
   private static final long f_j = 1000L;
   private static final long f_k = 30000L;
   private static final long f_l = 60000L;
   private static final long f_m = 20000L;
   private static final long f_n = 600000L;
   private static final int f_o = 256;
   private static final Object f_p = new Object();
   private static final BlockingQueue<String> f_q = new LinkedBlockingQueue<>(16);
   private static final AtomicBoolean f_r = new AtomicBoolean();
   private static volatile SpotifyBridge.I_d f_s = f_a;
   private static final Object f_t = new Object();
   private static volatile SpotifyBridge.I_c f_u;
   private static final long f_v = 50L;
   private static final long f_w = 150L;
   private static final long f_x = 1500L;
   private static volatile long f_y;
   private static volatile boolean f_z;
   private static volatile String f_A = "";
   private static volatile int f_B;
   private static volatile int f_C;
   private static volatile Identifier f_D;
   private static volatile int f_E;
   private static int f_F;
   private static Identifier f_G;
   private static String f_H = "";
   private static long f_I;
   private static long f_J;
   private static long f_K;
   private static boolean f_L;
   private static SpotifyBridge.I_d f_M;
   private static SpotifyBridge.I_d f_N;
   private static long f_O;
   private static final long f_P = 100L;
   private static final long f_Q = 600000000L;
   private static String f_R = "";
   private static int f_S;
   private static boolean f_T;
   private static volatile Thread f_U;
   private static volatile Process f_V;
   private static volatile Writer f_W;
   private static volatile boolean f_X;
   private static volatile String f_Y = "";
   private static volatile String f_Z = "";
   private static volatile String f_aa = "";
   private static volatile SpotifyBridge.I_a f_ab = new SpotifyBridge.I_a();
   private static volatile long f_ac;
   private static boolean f_ad;
   private static volatile long f_ae;
   private static long f_af = 1000L;
   private static long f_ag;
   private static volatile long f_ah;
   private static volatile int f_ai = -1;
   private static int f_aj;
   private static final SpotifyBridge.I_b f_ak = new SpotifyBridge.I_b();
   private static final String f_al = "org.mpris.MediaPlayer2.spotify";
   private static volatile String f_am = "";
   private static volatile long f_an;
   private static volatile int f_ao;
   private static volatile ExecutorService f_ap;
   private static volatile HttpClient f_aq;
   private static final int f_ar = 16777216;

   private SpotifyBridge() {
   }

   private static SpotifyBridge.I_d a(SpotifyBridge.I_e var0) {
      return new SpotifyBridge.I_d(var0, "", "", "", false, 0L, 0L, 0L, "", System.nanoTime());
   }

   public static void a() {
      a(false);
   }

   public static void a(boolean var0) {
      long var1 = System.currentTimeMillis();
      boolean var3 = var1 - f_y >= 180000L;
      boolean var4 = f_z != var0;
      f_y = var1;
      f_z = var0;
      if (f_U == null || !f_U.isAlive()) {
         synchronized (f_p) {
            if (f_U == null || !f_U.isAlive()) {
               boolean var6 = f_U == null;
               Thread var7 = new Thread(SpotifyBridge::u, "DuelsEnjoyer-Spotify");
               var7.setDaemon(true);
               var7.setUncaughtExceptionHandler((var0x, var1x) -> DuelsenjoyerClient.LOG.warn("[Spotify] supervisor died, restarting on next request", var1x));
               var7.start();
               f_U = var7;
               if (var6) {
                  Runtime.getRuntime().addShutdownHook(new Thread(SpotifyBridge::x, "DuelsEnjoyer-Spotify-Shutdown"));
               }
            }
         }
      }

      if (var3 && f_V == null) {
         f_ae = 0L;
      }

      if (var3 || var4) {
         r();
      }
   }

   public static void b() {
      f_y = Math.min(f_y, System.currentTimeMillis() - 180000L + 4000L);
   }

   public static SpotifyBridge.I_d c() {
      return a(System.nanoTime());
   }

   static SpotifyBridge.I_d a(long var0) {
      return f_X ? a(SpotifyBridge.I_e.UNSUPPORTED) : c(var0);
   }

   private static SpotifyBridge.I_d q() {
      return c(System.nanoTime());
   }

   private static SpotifyBridge.I_d c(long var0) {
      SpotifyBridge.I_c var2 = f_u;
      if (var2 != null && var0 - var2.b >= 0L) {
         synchronized (f_t) {
            if (f_u == var2) {
               f_s = var2.a;
               f_u = null;
            }
         }
      }

      return f_s;
   }

   private static void a(SpotifyBridge.I_d var0) {
      synchronized (f_t) {
         f_u = null;
         f_s = var0;
      }
   }

   private static boolean a(SpotifyBridge.I_d var0, long var1, long var3) {
      synchronized (f_t) {
         SpotifyBridge.I_c var6 = f_u;
         long var7 = var6 != null ? var6.b : var1 + var3 * 1000000L;
         if (var1 - var7 >= 0L) {
            return false;
         }

         f_u = new SpotifyBridge.I_c(var0, var7);
         return true;
      }
   }

   public static boolean d() {
      return !f_X;
   }

   public static long e() {
      long var0 = System.nanoTime();
      return f_ak.a(a(var0), var0);
   }

   public static void f() {
      SpotifyBridge.I_d var0 = q();
      if (var0.m_c()) {
         a(new SpotifyBridge.I_d(var0.a, var0.b, var0.c, var0.d, !var0.e, var0.m_a(), var0.g, System.currentTimeMillis(), var0.i, System.nanoTime()));
      }

      b("toggle");
   }

   public static void g() {
      f();
   }

   public static void h() {
      s();
      b("next");
   }

   public static void i() {
      s();
      b("prev");
   }

   private static void b(String var0) {
      if (!f_q.offer(var0)) {
         f_q.poll();
         f_q.offer(var0);
      }

      r();
   }

   private static void r() {
      f_r.set(true);
      Thread var0 = f_U;
      if (var0 != null) {
         LockSupport.unpark(var0);
      }
   }

   private static void s() {
      SpotifyBridge.I_d var0 = q();
      if (var0.m_c()) {
         a(new SpotifyBridge.I_d(var0.a, var0.b, var0.c, var0.d, true, 0L, var0.g, System.currentTimeMillis(), var0.i, System.nanoTime()));
      }
   }

   public static Identifier j() {
      SpotifyBridge.I_d var0 = q();
      Identifier var1 = f_D;
      return var1 != null && var0.m_c() && var0.i.equals(f_A) ? var1 : null;
   }

   public static int k() {
      return 256;
   }

   public static int l() {
      return f_C;
   }

   public static int m() {
      SpotifyBridge.I_d var0 = q();
      return f_D != null && var0.m_c() && var0.i.equals(f_A) ? f_B : 0;
   }

   public static Identifier n() {
      if (f_G == null) {
         byte var0 = 64;
         NativeImage var1 = new NativeImage(var0, var0, false);
         float var2 = var0 / 2.0F;
         float var3 = var0 * 0.18F;
         float var4 = var0 * 0.3F;

         for (int var5 = 0; var5 < var0; var5++) {
            for (int var6 = 0; var6 < var0; var6++) {
               float var7 = Math.max(0.0F, Math.abs(var6 + 0.5F - var2) - var3);
               float var8 = Math.max(0.0F, Math.abs(var5 + 0.5F - var2) - var3);
               float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8) / var4;
               float var10 = var9 >= 1.0F ? 0.0F : (1.0F - var9) * (1.0F - var9) * (1.0F - var9 * 0.5F);
               var1.setPixel(var6, var5, Math.round(var10 * 255.0F) << 24 | 16777215);
            }
         }

         f_G = Identifier.fromNamespaceAndPath("duelsenjoyer", "spotify/glow");
         Minecraft.getInstance().getTextureManager().register(f_G, new SpotifyBridge.I_f("spotify glow", var1));
      }

      return f_G;
   }

   public static String b(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      return var2 >= 3600L
         ? String.format(Locale.ROOT, "%d:%02d:%02d", var2 / 3600L, var2 / 60L % 60L, var2 % 60L)
         : String.format(Locale.ROOT, "%d:%02d", var2 / 60L, var2 % 60L);
   }

   private static Path t() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("cache");
   }

   private static void u() {
      while (true) {
         try {
            if (!f_r.getAndSet(false)) {
               LockSupport.parkNanos(250000000L);
               f_r.set(false);
            }

            if (Thread.interrupted()) {
               return;
            }

            v();
         } catch (Throwable var1) {
            DuelsenjoyerClient.LOG.warn("[Spotify] supervisor error: {}", var1.toString());
         }
      }
   }

   private static void v() {
      long var0 = System.currentTimeMillis();
      if (f_X && var0 - f_ac > 600000L) {
         f_X = false;
         a(f_a);
      }

      boolean var2 = var0 - f_y < 180000L;
      Process var3 = f_V;
      boolean var4 = var3 != null && var3.isAlive();
      if (var2 && !f_X) {
         if (var4 && f_ad != f_z) {
            x();
            var3 = null;
            var4 = false;
            f_ae = 0L;
         }

         if (var4) {
            long var5 = var0 - Math.max(f_ah, f_ag);
            if (var5 > ("mac".equals(f_Y) ? 120000L : 9000L)) {
               DuelsenjoyerClient.LOG.info("[Spotify] helper silent for {} s, restarting", var5 / 1000L);
               x();
               var3 = null;
               var4 = false;
               f_ae = var0 + f_af;
               f_af = Math.min(30000L, f_af * 2L);
            } else if (var0 - f_ag > 1800000L && var0 - f_ah < 5000L) {
               x();
               var3 = null;
               var4 = false;
               f_ae = 0L;
            } else if (var0 - f_ag > 60000L && var0 - f_ah < 5000L) {
               f_af = 1000L;
            }
         }

         if (!var4) {
            if (var3 != null) {
               f_V = null;
               if (f_ah < f_ag) {
                  a(a(SpotifyBridge.I_e.ERROR));
               }

               f_W = null;
               f_ae = var0 + f_af;
               f_af = Math.min(30000L, f_af * 2L);
            }

            if (q().a != SpotifyBridge.I_e.OFF && q().a != SpotifyBridge.I_e.STARTING && q().a != SpotifyBridge.I_e.ERROR && var0 - f_ah > 20000L) {
               a(a(SpotifyBridge.I_e.ERROR));
            }

            if (var0 >= f_ae) {
               w();
            }
         } else {
            String var9;
            while ((var9 = f_q.poll()) != null) {
               if (!"ps".equals(f_Y)) {
                  d(var9);
               } else {
                  Writer var6 = f_W;
                  if (var6 == null) {
                     break;
                  }

                  try {
                     var6.write(var9 + "\n");
                     var6.flush();
                  } catch (IOException var8) {
                     break;
                  }
               }
            }
         }
      } else {
         if (var3 != null) {
            x();
         }

         f_q.clear();
         if (q() != f_a && !f_X) {
            a(f_a);
         }

         f_af = 1000L;
      }
   }

   private static Path a(Path var0, String var1, String var2, boolean var3) throws IOException {
      Path var4 = var0.resolve(var2);

      try (InputStream var5 = SpotifyBridge.class.getResourceAsStream("/assets/duelsenjoyer/spotify/" + var1)) {
         if (var5 == null) {
            throw new IOException("bridge script missing");
         }

         byte[] var6 = var5.readAllBytes();
         if (var3) {
            var6 = new String(var6, StandardCharsets.UTF_8).replace("\r", "").getBytes(StandardCharsets.UTF_8);
         }

         if (!Files.exists(var4) || !Arrays.equals(Files.readAllBytes(var4), var6)) {
            Path var7 = var0.resolve(var2 + ".tmp");
            Files.write(var7, var6);
            ServerUtil.a(var7, var4);
         }
      }

      return var4;
   }

   static String a(String var0) {
      String var1 = System.getenv("PATH");
      LinkedHashSet<String> var2 = new LinkedHashSet<>();
      if (var1 != null) {
         var2.addAll(Arrays.asList(var1.split(File.pathSeparator)));
      }

      var2.addAll(Arrays.asList("/usr/bin", "/bin", "/usr/local/bin", "/opt/homebrew/bin", "/run/current-system/sw/bin", "/snap/bin"));

      for (String var4 : var2) {
         if (!var4.isEmpty()) {
            try {
               Path var5 = Path.of(var4, var0);
               if (Files.isRegularFile(var5) && Files.isExecutable(var5)) {
                  return var5.toString();
               }
            } catch (RuntimeException var6) {
            }
         }
      }

      return null;
   }

   private static void c(String var0) {
      f_Z = var0;
      f_ac = System.currentTimeMillis();
      f_X = true;
      a(a(SpotifyBridge.I_e.UNSUPPORTED));
   }

   private static ProcessBuilder a(Path var0, boolean var1) throws IOException {
      if (f_c) {
         Path var9 = a(var0, "bridge.ps1", "spotify-bridge.ps1", false);
         Path var11 = var0.resolve("spotify-cover.img");
         f_Y = "ps";
         return var1
            ? new ProcessBuilder(
               "powershell.exe",
               "-NoProfile",
               "-NonInteractive",
               "-ExecutionPolicy",
               "Bypass",
               "-File",
               var9.toString(),
               "-CoverPath",
               var11.toString(),
               "-AnyApp"
            )
            : new ProcessBuilder(
               "powershell.exe", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-File", var9.toString(), "-CoverPath", var11.toString()
            );
      }

      if (f_d) {
         String var8 = a("osascript");
         if (var8 == null) {
            c("mac");
            return null;
         } else {
            Path var10 = a(var0, "bridge-mac.js", "spotify-bridge.js", false);
            f_Y = "mac";
            return var1
               ? new ProcessBuilder(var8, "-l", "JavaScript", var10.toString(), "-AnyApp")
               : new ProcessBuilder(var8, "-l", "JavaScript", var10.toString());
         }
      } else {
         String var2 = a("sh");
         String var3 = null;

         for (String var7 : new String[]{"playerctl", "gdbus", "dbus-send"}) {
            if (a(var7) != null) {
               var3 = var7;
               break;
            }
         }

         if (var2 != null && var3 != null) {
            Path var12 = a(var0, "bridge-linux.sh", "spotify-bridge.sh", true);
            f_Y = var3;
            return new ProcessBuilder(var2, var12.toString(), var3, var1 ? "spotify,%any" : "spotify", Long.toString(ProcessHandle.current().pid()));
         } else {
            c("linux");
            return null;
         }
      }
   }

   private static void w() {
      try {
         Path var0 = t();
         Files.createDirectories(var0);
         boolean var1 = f_z;
         ProcessBuilder var2 = a(var0, var1);
         if (var2 == null) {
            return;
         }

         var2.redirectError(Redirect.DISCARD);
         f_ab = new SpotifyBridge.I_a();
         Process var3 = var2.start();
         f_ad = var1;
         f_ai = -1;
         f_ag = System.currentTimeMillis();
         f_W = new OutputStreamWriter(var3.getOutputStream(), StandardCharsets.UTF_8);
         f_V = var3;
         if (++f_aj > 1 && f_aj % 10 == 0) {
            DuelsenjoyerClient.LOG.info("[Spotify] helper started {} times this session", f_aj);
         }

         if (q().a == SpotifyBridge.I_e.OFF || q().a == SpotifyBridge.I_e.ERROR) {
            a(a(SpotifyBridge.I_e.STARTING));
         }

         Thread var4 = new Thread(() -> a(var3), "DuelsEnjoyer-Spotify-Reader");
         var4.setDaemon(true);
         var4.start();
      } catch (Throwable var5) {
         f_ae = System.currentTimeMillis() + f_af;
         f_af = Math.min(30000L, f_af * 2L);
         a(a(SpotifyBridge.I_e.ERROR));
         DuelsenjoyerClient.LOG.warn("[Spotify] helper start failed: {}", var5.toString());
      }
   }

   private static void x() {
      Process var0 = f_V;
      f_V = null;
      Writer var1 = f_W;
      f_W = null;
      if (var1 != null) {
         try {
            var1.write("quit\n");
            var1.close();
         } catch (IOException var4) {
         }
      }

      if (var0 != null) {
         try {
            var0.descendants().forEach(ProcessHandle::destroy);
         } catch (RuntimeException var3) {
         }

         var0.destroy();
      }
   }

   public static String o() {
      return switch (f_Z) {
         case "linux" -> "Install playerctl";
         case "mac" -> "osascript not found";
         case "windows" -> "Windows media controls missing";
         case "denied" -> "Allow control of Spotify: System Settings › Privacy › Automation";
         default -> "";
      };
   }

   public static boolean p() {
      return "denied".equals(f_Z) && q().a == SpotifyBridge.I_e.NO_SESSION;
   }

   private static void d(String var0) {
      String var1 = f_Y;
      ArrayList var2 = new ArrayList();

      String var3 = switch (var0) {
         case "toggle" -> "PlayPause";
         case "next" -> "Next";
         case "prev" -> "Previous";
         default -> null;
      };
      if (var3 != null) {
         switch (var1) {
            case "mac":
               String var15 = "Music".equals(f_aa) ? "Music" : "Spotify";

               String var16 = switch (var0) {
                  case "toggle" -> "playpause";
                  case "next" -> "next track";
                  default -> "previous track";
               };
               var2.addAll(
                  Arrays.asList(e("osascript"), "-e", "if application \"" + var15 + "\" is running then tell application \"" + var15 + "\" to " + var16)
               );
               break;
            case "playerctl":
               String[] var10001 = new String[]{e("playerctl"), "-p", f_aa.isEmpty() ? (f_ad ? "spotify,%any" : "spotify") : f_aa, null};

               var10001[3] = switch (var0) {
                  case "toggle" -> "play-pause";
                  case "next" -> "next";
                  default -> "previous";
               };
               var2.addAll(Arrays.asList(var10001));
               break;
            case "gdbus":
               var2.addAll(
                  Arrays.asList(
                     e("gdbus"),
                     "call",
                     "--session",
                     "--dest",
                     "org.mpris.MediaPlayer2.spotify",
                     "--object-path",
                     "/org/mpris/MediaPlayer2",
                     "--method",
                     "org.mpris.MediaPlayer2.Player." + var3
                  )
               );
               break;
            case "dbus-send":
               var2.addAll(
                  Arrays.asList(
                     e("dbus-send"),
                     "--session",
                     "--type=method_call",
                     "--dest=org.mpris.MediaPlayer2.spotify",
                     "/org/mpris/MediaPlayer2",
                     "org.mpris.MediaPlayer2.Player." + var3
                  )
               );
               break;
            default:
               return;
         }

         try {
            ProcessBuilder var12 = new ProcessBuilder(var2);
            var12.redirectOutput(Redirect.DISCARD);
            var12.redirectError(Redirect.DISCARD);
            Process var14 = var12.start();
            var14.getOutputStream().close();
            var14.onExit().completeOnTimeout(var14, 5L, TimeUnit.SECONDS).thenAccept(var0x -> {
               if (var0x.isAlive()) {
                  var0x.destroyForcibly();
               }
            });
         } catch (IOException | RuntimeException var10) {
         }
      }
   }

   private static String e(String var0) {
      String var1 = a(var0);
      return var1 != null ? var1 : var0;
   }

   static JsonObject a(String var0, long var1) {
      JsonObject var3 = new JsonObject();
      if (var0.equals("none")) {
         var3.addProperty("s", "none");
         return var3;
      }

      int var4 = var0.indexOf(31);
      if (var4 < 0) {
         return null;
      }

      String var5 = var0.substring(0, var4);
      String var6 = var0.substring(var4 + 1);
      String var12 = "";
      String var7;
      String var8;
      String var9;
      String var10;
      String var11;
      long var13;
      long var15;
      switch (var5) {
         case "playerctl":
            String[] var19 = var6.split("\u001f", -1);
            if (var19.length < 7) {
               return null;
            }

            var7 = var19[0].trim();
            var13 = f(var19[1]);
            var15 = f(var19[2]);
            var8 = var19[3].trim();
            var9 = var19[4].trim();
            var10 = var19[5].trim();
            var11 = var19[6].trim();
            var12 = var19.length > 7 ? var19[7].trim() : "";
            break;
         case "gdbus":
            var7 = a(var6, "PlaybackStatus");
            var13 = f(a(var6, "Position"));
            var15 = f(a(var6, "mpris:length"));
            var8 = a(var6, "xesam:title");
            var9 = a(var6, "xesam:artist");
            var10 = a(var6, "xesam:album");
            var11 = a(var6, "mpris:artUrl");
            break;
         case "dbus-send":
            var7 = b(var6, "PlaybackStatus");
            var13 = f(b(var6, "Position"));
            var15 = f(b(var6, "mpris:length"));
            var8 = b(var6, "xesam:title");
            var9 = b(var6, "xesam:artist");
            var10 = b(var6, "xesam:album");
            var11 = b(var6, "mpris:artUrl");
            break;
         default:
            return null;
      }

      if (!var7.isEmpty() && !var7.equalsIgnoreCase("Stopped") && !var8.isEmpty()) {
         var3.addProperty("s", "raw");
         var3.addProperty("title", var8);
         var3.addProperty("artist", var9);
         var3.addProperty("album", var10);
         var3.addProperty("playing", var7.equalsIgnoreCase("Playing"));
         var3.addProperty("pos", Math.max(0L, var13 / 1000L));
         var3.addProperty("dur", Math.max(0L, var15 / 1000L));
         var3.addProperty("at", var1);
         var3.addProperty("coverUrl", var11);
         if (!var12.isEmpty()) {
            var3.addProperty("app", var12);
         }

         return var3;
      } else {
         var3.addProperty("s", "none");
         return var3;
      }
   }

   private static long f(String var0) {
      try {
         var0 = var0.trim();
         int var1 = var0.indexOf(46);
         return Long.parseLong(var1 >= 0 ? var0.substring(0, var1) : var0);
      } catch (RuntimeException var2) {
         return 0L;
      }
   }

   private static boolean g(String var0) {
      return switch (var0) {
         case "byte", "int16", "uint16", "int32", "uint32", "int64", "uint64", "double", "boolean", "string", "objectpath", "object", "path", "variant", "array", "handle", "signature" -> true;
         default -> var0.startsWith("@");
      };
   }

   static String a(String var0, String var1) {
      int var2 = var0.indexOf("'" + var1 + "': <");
      if (var2 < 0) {
         var2 = var0.indexOf("\"" + var1 + "\": <");
      }

      if (var2 < 0) {
         return "";
      }

      var2 = var0.indexOf(60, var2) + 1;
      int var3 = var0.length();

      while (var2 < var3) {
         char var4 = var0.charAt(var2);
         if (var4 != ' ' && var4 != '[' && var4 != '<') {
            if (var4 != ']' && var4 != '>') {
               if (var4 != '\'' && var4 != '"') {
                  int var10 = var2;

                  while (var10 < var3 && " ,>]".indexOf(var0.charAt(var10)) < 0) {
                     var10++;
                  }

                  String var11 = var0.substring(var2, var10);
                  if (var10 < var3 && var0.charAt(var10) == ' ' && g(var11)) {
                     var2 = var10;
                     continue;
                  }

                  return var11;
               }

               StringBuilder var5 = new StringBuilder();

               for (int var6 = var2 + 1; var6 < var3; var6++) {
                  char var7 = var0.charAt(var6);
                  if (var7 == '\\' && var6 + 1 < var3) {
                     char var8 = var0.charAt(++var6);
                     var5.append(var8 != 'n' && var8 != 't' && var8 != 'r' ? var8 : ' ');
                  } else {
                     if (var7 == var4) {
                        break;
                     }

                     var5.append(var7);
                  }
               }

               return var5.toString();
            }

            return "";
         } else {
            var2++;
         }
      }

      return "";
   }

   static String b(String var0, String var1) {
      int var2 = var0.indexOf("string \"" + var1 + "\"");
      if (var2 < 0) {
         return "";
      }

      var2 = var0.indexOf("variant", var2 + var1.length() + 9);
      if (var2 < 0) {
         return "";
      }

      var2 += 7;
      int var3 = var0.length();

      while (var2 < var3) {
         char var4 = var0.charAt(var2);
         if (var4 != ' ' && var4 != '[') {
            if (var4 == ']' || var4 == ')') {
               return "";
            }

            if (var4 == '"') {
               int var9 = var2 + 1;

               while (var9 < var3 && (var0.charAt(var9) != '"' || var9 + 1 != var3 && var0.charAt(var9 + 1) != ' ')) {
                  var9++;
               }

               return var0.substring(var2 + 1, Math.min(var9, var3));
            }

            int var5 = var2;

            while (var5 < var3 && var0.charAt(var5) != ' ') {
               var5++;
            }

            String var6 = var0.substring(var2, var5);
            if (!g(var6)) {
               return var6;
            }

            var2 = var5;
         } else {
            var2++;
         }
      }

      return "";
   }

   private static void c(String var0, String var1) {
      String var2 = var1 + var0;
      long var3 = System.currentTimeMillis();
      if (!var2.equals(f_am) || f_an != 0L && var3 >= f_an) {
         if (!var2.equals(f_am)) {
            f_ao = 0;
         }

         f_am = var2;
         f_an = 0L;
         ExecutorService var5 = f_ap;
         if (var5 == null) {
            synchronized (f_p) {
               var5 = f_ap;
               if (var5 == null) {
                  var5 = Executors.newSingleThreadExecutor(var0x -> {
                     Thread var1x = new Thread(var0x, "DuelsEnjoyer-Spotify-Cover");
                     var1x.setDaemon(true);
                     return var1x;
                  });
                  f_ap = var5;
               }
            }
         }

         var5.execute(() -> {
            if (var2.equals(f_am)) {
               byte[] var3x = h(var0);
               boolean var4 = var3x != null && var2.equals(f_am) && a(var3x, var1);
               if (!var4 && var2.equals(f_am)) {
                  int var5x = ++f_ao;
                  f_an = var5x < 4 ? System.currentTimeMillis() + 4000L * var5x : 9223372036854775807L;
               }
            }
         });
      }
   }

   private static byte[] h(String var0) {
      try {
         if (var0.startsWith("file:")) {
            Path var8 = Path.of(URI.create(var0));
            return Files.size(var8) > 16777216L ? null : Files.readAllBytes(var8);
         }

         String var1 = "https://open.spotify.com/image/";
         if (var0.startsWith(var1)) {
            var0 = "https://i.scdn.co/image/" + var0.substring(var1.length());
         }

         if (!var0.startsWith("https://") && !var0.startsWith("http://")) {
            return null;
         }

         HttpClient var2 = f_aq;
         if (var2 == null) {
            var2 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(java.net.http.HttpClient.Redirect.NORMAL).build();
            f_aq = var2;
         }

         HttpRequest var3 = HttpRequest.newBuilder(URI.create(var0)).timeout(Duration.ofSeconds(8L)).GET().build();
         HttpResponse var4 = var2.send(var3, BodyHandlers.ofByteArray());
         byte[] var5 = (byte[])var4.body();
         return var4.statusCode() == 200 && var5 != null && var5.length <= 16777216 ? var5 : null;
      } catch (InterruptedException var6) {
         Thread.currentThread().interrupt();
         return null;
      } catch (Exception var7) {
         return null;
      }
   }

   private static void a(Process var0) {
      try {
         String var2;
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(var0.getInputStream(), StandardCharsets.UTF_8))) {
            while ((var2 = var1.readLine()) != null) {
               if (f_V != var0) {
                  return;
               }

               var2 = var2.trim();
               if (!var2.isEmpty()) {
                  long var3 = System.currentTimeMillis();
                  long var5 = System.nanoTime();

                  try {
                     JsonObject var7;
                     if (var2.charAt(0) == '{') {
                        var7 = JsonParser.parseString(var2).getAsJsonObject();
                     } else {
                        if ("ps".equals(f_Y)) {
                           continue;
                        }

                        var7 = a(var2, var3);
                        if (var7 == null) {
                           continue;
                        }
                     }

                     f_ah = var3;
                     if ("raw".equals(b(var7, "s"))) {
                        if (var7.has("app")) {
                           f_aa = b(var7, "app");
                        }

                        f_ab.a(var7, var3);
                     }

                     a(var7, var3, var5);
                  } catch (Throwable var15) {
                     if (!f_T) {
                        f_T = true;
                        DuelsenjoyerClient.LOG.warn("[Spotify] could not handle an update: {}", var15.toString());
                     }
                  }
               }
            }
         } catch (Throwable var17) {
            if (!(var17 instanceof IOException)) {
               DuelsenjoyerClient.LOG.warn("[Spotify] reader error: {}", var17.toString());
               return;
            }
         }
      } finally {
         if (var0.isAlive()) {
            var0.destroy();
         }
      }
   }

   static void a(JsonObject var0, long var1, long var3) {
      String var5 = b(var0, "s");
      switch (var5) {
         case "unsupported":
            c(f_c ? "windows" : (f_d ? "mac" : "linux"));
            break;
         case "none":
            f_Z = "";
            a(a(SpotifyBridge.I_e.NO_SESSION));
            break;
         case "denied":
            f_Z = "denied";
            a(a(SpotifyBridge.I_e.NO_SESSION));
            break;
         case "ok":
            f_Z = "";
            String var8 = b(var0, "title");
            String var9 = b(var0, "artist");
            String var10 = b(var0, "album");
            String var11 = var8 + var9 + var10;
            boolean var12 = var0.has("playing") && var0.get("playing").getAsBoolean();
            long var13 = c(var0, "pos");
            long var15 = c(var0, "dur");
            long var17 = c(var0, "at");
            SpotifyBridge.I_d var19 = c(var3);
            long var20 = var0.has("now") ? c(var0, "now") : var1;
            boolean var22 = var11.equals(f_H) && var13 == f_I && var17 == f_J && var15 == f_K;
            boolean var23 = f_L;
            f_H = var11;
            f_I = var13;
            f_J = var17;
            f_K = var15;
            f_L = var12;
            boolean var24 = var19.m_c() && var11.equals(var19.i);
            if (var22 && var12 == var23 && var19 == f_M && f_u == null) {
               a(var0, var11);
               return;
            }

            long var25 = var13;
            long var27;
            if (var22 && var24 && !var12 && var23) {
               long var34 = a(var20 - 50L, var1, var3);
               var25 = var19.a(Math.min(var3, var34));
               var27 = var3;
               f_O = var3;
               f_N = var19.e && var19 == f_M ? var19 : null;
            } else if (var22 && var24 && var12 && !var23) {
               SpotifyBridge.I_d var29 = f_N;
               if (var29 != null && var3 - f_O < 600000000L) {
                  var25 = var29.f;
                  var27 = var29.j;
               } else {
                  var25 = var19.a(var3);
                  var27 = var19.e ? var3 : a(var20 - 50L, var1, var3);
               }

               f_N = null;
            } else {
               var27 = a(var17, var1, var3);
               f_N = null;
            }

            SpotifyBridge.I_d var35 = new SpotifyBridge.I_d(SpotifyBridge.I_e.PLAYING, var8, var9, var10, var12, var25, var15, var17, var11, var27);
            f_M = var35;
            long var30 = 0L;
            if (var19.m_c() && var11.equals(var19.i) && var13 < 3000L) {
               long var32 = Math.abs(var15 - var19.g);
               if (var32 > 1500L) {
                  var30 = 1500L;
               } else if (var32 > 50L && var19.g > 0L && var19.a(var3) >= var19.g - 1500L) {
                  var30 = 150L;
               }
            }

            if (var30 > 0L && a(var35, var3, var30)) {
               return;
            }

            a(var35);
            a(var0, var11);
      }
   }

   private static long a(long var0, long var2, long var4) {
      return var4 - Math.max(0L, var2 - var0) * 1000000L;
   }

   private static void a(JsonObject var0, String var1) {
      String var2 = b(var0, "coverUrl");
      if (!var2.isEmpty()) {
         c(var2, var1);
      } else {
         int var3 = (int)c(var0, "coverId");
         String var4 = b(var0, "cover");
         if (!var4.isEmpty() && (var3 != f_ai || !var1.equals(f_A))) {
            f_ai = var3;
            if (!a(Path.of(var4), var1)) {
               f_ai = -1;
            }
         }
      }
   }

   private static String b(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   private static long c(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsLong() : 0L;
      } catch (RuntimeException var3) {
         return 0L;
      }
   }

   private static boolean a(Path var0, String var1) {
      if (var1.equals(f_R) && f_S >= 4) {
         return true;
      }

      byte[] var2 = null;

      for (int var3 = 0; var3 < 4 && var2 == null; var3++) {
         try {
            var2 = Files.readAllBytes(var0);
         } catch (IOException var7) {
            try {
               Thread.sleep(60L);
            } catch (InterruptedException var6) {
               return false;
            }
         }
      }

      return a(var2, var1);
   }

   private static boolean a(byte[] var0, String var1) {
      if (var1.equals(f_R) && f_S >= 4) {
         return true;
      }

      if (var0 != null && var0.length >= 32) {
         int var2 = Arrays.hashCode(var0);
         if (var2 == f_E && f_D != null) {
            f_A = var1;
            return true;
         }

         BufferedImage var6 = null;
         String var7 = "null";

         try {
            var6 = ImageIO.read(new ByteArrayInputStream(var0));
         } catch (IOException | RuntimeException var36) {
            var7 = var36.getClass().getSimpleName();
         }

         int var3;
         int var4;
         int[] var5;
         if (var6 != null) {
            var3 = var6.getWidth();
            var4 = var6.getHeight();
            var5 = var6.getRGB(0, 0, var3, var4, null, 0, var3);
         } else {
            try {
               NativeImage var8 = NativeImage.read(var0);

               try {
                  var3 = var8.getWidth();
                  var4 = var8.getHeight();
                  var5 = new int[var3 * var4];

                  for (int var9 = 0; var9 < var4; var9++) {
                     for (int var10 = 0; var10 < var3; var10++) {
                        var5[var9 * var3 + var10] = var8.getPixel(var10, var9);
                     }
                  }
               } catch (Throwable var37) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var35) {
                        var37.addSuppressed(var35);
                     }
                  }

                  throw var37;
               }

               if (var8 != null) {
                  var8.close();
               }
            } catch (IOException | RuntimeException var38) {
               return a(var1, var0, var7 + "/" + var38.getClass().getSimpleName());
            }
         }

         if (var3 >= 1 && var4 >= 1) {
            short var39 = 256;
            int var40 = Math.min(var3, var4);
            int var41 = (var3 - var40) / 2;
            int var11 = (var4 - var40) / 2;
            NativeImage var12 = new NativeImage(var39, var39, false);
            float var13 = var39 * 0.12F;
            double var14 = 0.0;
            double var16 = 0.0;
            double var18 = 0.0;
            double var20 = 0.0;

            for (int var22 = 0; var22 < var39; var22++) {
               for (int var23 = 0; var23 < var39; var23++) {
                  int var24 = a(var5, var3, var41, var11, var40, var39, var23, var22) | 0xFF000000;
                  float var25 = a(var23, var22, var39, var13);
                  var12.setPixel(var23, var22, Math.round(var25 * 255.0F) << 24 | var24 & 16777215);
                  if ((var23 & 3) == 0 && (var22 & 3) == 0) {
                     int var26 = var24 >> 16 & 0xFF;
                     int var27 = var24 >> 8 & 0xFF;
                     int var28 = var24 & 0xFF;
                     int var29 = Math.max(var26, Math.max(var27, var28));
                     int var30 = Math.min(var26, Math.min(var27, var28));
                     double var31 = var29 == 0 ? 0.0 : (double)(var29 - var30) / var29;
                     double var33 = 0.08 + var31 * var31 * (var29 / 255.0);
                     var14 += var26 * var33;
                     var16 += var27 * var33;
                     var18 += var28 * var33;
                     var20 += var33;
                  }
               }
            }

            int var42 = 0xFF000000 | a((int)(var14 / var20), (int)(var16 / var20), (int)(var18 / var20));
            Minecraft.getInstance().execute(() -> a(var12, var1, var42, var2));
            return true;
         } else {
            return a(var1, var0, "empty");
         }
      } else {
         return a(var1, var0, "unreadable");
      }
   }

   private static boolean a(String var0, byte[] var1, String var2) {
      if (!var0.equals(f_R)) {
         f_R = var0;
         f_S = 0;
      }

      if (++f_S == 4) {
         String var3 = "";
         if (var1 != null) {
            StringBuilder var4 = new StringBuilder();

            for (int var5 = 0; var5 < Math.min(4, var1.length); var5++) {
               var4.append(String.format(Locale.ROOT, "%02X", var1[var5] & 255));
            }

            var3 = var4.toString();
         }

         DuelsenjoyerClient.LOG.info("[Spotify] cover not decodable ({} bytes, magic {}, {})", new Object[]{var1 == null ? -1 : var1.length, var3, var2});
      }

      return false;
   }

   private static int a(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      float var8 = (float)var4 / var5;
      if (var8 > 1.0F) {
         int var25 = var2 + (int)(var6 * var8);
         int var26 = Math.max(var25 + 1, var2 + (int)((var6 + 1) * var8));
         int var27 = var3 + (int)(var7 * var8);
         int var28 = Math.max(var27 + 1, var3 + (int)((var7 + 1) * var8));
         long var29 = 0L;
         long var30 = 0L;
         long var31 = 0L;
         long var32 = 0L;
         int var33 = 0;

         for (int var34 = var27; var34 < var28; var34++) {
            for (int var35 = var25; var35 < var26; var35++) {
               int var36 = var0[var34 * var1 + var35];
               var29 += var36 >>> 24;
               var30 += var36 >> 16 & 0xFF;
               var31 += var36 >> 8 & 0xFF;
               var32 += var36 & 0xFF;
               var33++;
            }
         }

         return (int)(var29 / var33) << 24 | (int)(var30 / var33) << 16 | (int)(var31 / var33) << 8 | (int)(var32 / var33);
      } else {
         float var9 = Math.max(0.0F, Math.min(var4 - 1.0F, (var6 + 0.5F) * var8 - 0.5F));
         float var10 = Math.max(0.0F, Math.min(var4 - 1.0F, (var7 + 0.5F) * var8 - 0.5F));
         int var11 = (int)var9;
         int var12 = (int)var10;
         int var13 = Math.min(var4 - 1, var11 + 1);
         int var14 = Math.min(var4 - 1, var12 + 1);
         float var15 = var9 - var11;
         float var16 = var10 - var12;
         int var17 = var0[(var3 + var12) * var1 + var2 + var11];
         int var18 = var0[(var3 + var12) * var1 + var2 + var13];
         int var19 = var0[(var3 + var14) * var1 + var2 + var11];
         int var20 = var0[(var3 + var14) * var1 + var2 + var13];
         int var21 = 0;

         for (int var22 = 0; var22 <= 24; var22 += 8) {
            float var23 = (var17 >>> var22 & 0xFF) * (1.0F - var15) + (var18 >>> var22 & 0xFF) * var15;
            float var24 = (var19 >>> var22 & 0xFF) * (1.0F - var15) + (var20 >>> var22 & 0xFF) * var15;
            var21 |= Math.round(var23 * (1.0F - var16) + var24 * var16) << var22;
         }

         return var21;
      }
   }

   private static int a(int var0, int var1, int var2) {
      float[] var3 = Color.RGBtoHSB(var0, var1, var2, null);
      float var4 = Math.max(0.78F, var3[2]);
      float var5 = Math.min(0.85F, var3[1] * 1.25F);
      return Color.HSBtoRGB(var3[0], var5, var4) & 16777215;
   }

   private static float a(int var0, int var1, int var2, float var3) {
      float var4 = var0 + 0.5F;
      float var5 = var1 + 0.5F;
      float var6 = var4 < var3 ? var3 : (var4 > var2 - var3 ? var2 - var3 : var4);
      float var7 = var5 < var3 ? var3 : (var5 > var2 - var3 ? var2 - var3 : var5);
      float var8 = (float)Math.hypot(var4 - var6, var5 - var7);
      return Math.max(0.0F, Math.min(1.0F, var3 - var8 + 0.5F));
   }

   private static void a(NativeImage var0, String var1, int var2, int var3) {
      Minecraft var4 = Minecraft.getInstance();
      Identifier var5 = f_D;
      Identifier var6 = Identifier.fromNamespaceAndPath("duelsenjoyer", "spotify/cover_" + ++f_F);

      try {
         var4.getTextureManager().register(var6, new SpotifyBridge.I_f("spotify cover", var0));
      } catch (Throwable var8) {
         var0.close();
         return;
      }

      f_B = var2;
      f_E = var3;
      f_A = var1;
      f_D = var6;
      f_C++;
      if (var5 != null) {
         var4.getTextureManager().release(var5);
      }
   }

   static final class I_a {
      static final long f_a = 180L;
      private String f_b = "";
      private boolean f_c;
      private long f_d;
      private long f_e;
      private long f_f;

      void a(JsonObject var1, long var2) {
         String var4 = SpotifyBridge.b(var1, "title") + SpotifyBridge.b(var1, "artist") + SpotifyBridge.b(var1, "album");
         boolean var5 = var1.has("playing") && var1.get("playing").getAsBoolean();
         long var6 = SpotifyBridge.c(var1, "pos");
         long var8 = SpotifyBridge.c(var1, "dur");
         long var10 = var1.has("at") ? SpotifyBridge.c(var1, "at") : var2;
         boolean var12 = var4.equals(this.f_b) && var8 == this.f_f && var5 == this.f_c;
         long var13 = this.f_c ? this.f_d + Math.max(0L, var10 - this.f_e) : this.f_d;
         boolean var15 = var12 && Math.abs(var6 - var13) <= 180L;
         if (var12 && var5 && var6 == 0L && var13 > 180L) {
            var15 = true;
         }

         if (!var15) {
            this.f_b = var4;
            this.f_c = var5;
            this.f_d = var6;
            this.f_e = var10;
            this.f_f = var8;
         }

         var1.addProperty("s", "ok");
         var1.addProperty("pos", this.f_d);
         var1.addProperty("at", this.f_e);
         if (!var1.has("now")) {
            var1.addProperty("now", var2);
         }
      }
   }

   static final class I_b {
      private String f_a = "";
      private double f_b;
      private long f_c;
      private boolean f_d;

      long a(SpotifyBridge.I_d var1, long var2) {
         if (!var1.m_c()) {
            this.f_c = 0L;
            this.f_a = "";
            return 0L;
         }

         double var4 = var1.a(var2);
         double var6 = this.f_c == 0L ? 0.0 : (var2 - this.f_c) / 1000000.0;
         double var8 = this.f_b + var6;
         boolean var10 = !this.f_d;
         this.f_d = var1.m_h();
         double var11 = var4 - var8;
         if (this.f_c == 0L || !var1.m_h() || var10 || !var1.l().equals(this.f_a) || var6 > 250.0 || Math.abs(var11) > 300.0) {
            this.f_b = var4;
         } else if (Math.abs(var11) > 20.0) {
            this.f_b = Math.max(this.f_b, var4);
         } else {
            this.f_b = Math.max(this.f_b, var8 + var11 * Math.min(1.0, var6 / 450.0));
         }

         if (var1.j() > 0L) {
            this.f_b = Math.min(this.f_b, var1.j());
         }

         this.f_a = var1.l();
         this.f_c = var2;
         return Math.round(this.f_b);
      }
   }

   private record I_c(SpotifyBridge.I_d a, long b) {
   }

   public record I_d(SpotifyBridge.I_e a, String b, String c, String d, boolean e, long f, long g, long h, String i, long j) {
      public long m_a() {
         return this.a(System.nanoTime());
      }

      public long a(long var1) {
         long var3 = this.e ? this.f + Math.max(0L, (var1 - this.j) / 1000000L) : this.f;
         return this.g > 0L ? Math.max(0L, Math.min(this.g, var3)) : Math.max(0L, var3);
      }

      public float m_b() {
         return this.g > 0L ? (float)this.m_a() / (float)this.g : 0.0F;
      }

      public boolean m_c() {
         return this.a == SpotifyBridge.I_e.PLAYING && !this.b.isEmpty();
      }

      public SpotifyBridge.I_e m_d() {
         return this.a;
      }

      public String m_e() {
         return this.b;
      }

      public String m_f() {
         return this.c;
      }

      public String m_g() {
         return this.d;
      }

      public boolean m_h() {
         return this.e;
      }

      public long m_i() {
         return this.f;
      }

      public long j() {
         return this.g;
      }

      public long k() {
         return this.h;
      }

      public String l() {
         return this.i;
      }

      public long m() {
         return this.j;
      }
   }

   public enum I_e {
      OFF,
      STARTING,
      NO_SESSION,
      PLAYING,
      UNSUPPORTED,
      ERROR;
   }

   private static final class I_f extends DynamicTexture {
      I_f(String var1, NativeImage var2) {
         super(() -> "duelsenjoyer " + var1, var2);

         try {
            this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
         } catch (Throwable var4) {
         }
      }
   }
}
