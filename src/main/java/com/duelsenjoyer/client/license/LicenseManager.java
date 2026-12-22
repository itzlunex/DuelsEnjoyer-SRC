package com.duelsenjoyer.client.license;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;

public final class LicenseManager {
   private static volatile boolean f_a = true;
   private static volatile String f_b = "Licence active.";
   private static volatile long f_c = 0L;
   private static String f_d;
   private static volatile HttpClient f_e;

   private LicenseManager() {
   }

   public static boolean a() {
      return f_a;
   }

   public static String b() {
      return f_b;
   }

   public static String c() {
      if (!f_a) {
         return "—";
      }

      if (f_c == 0L) {
         return "Lifetime";
      }

      long var0 = f_c - Instant.now().getEpochSecond();
      if (var0 <= 0L) {
         return "expired";
      }

      long var2 = var0 / 86400L;
      long var4 = var0 % 86400L / 3600L;
      long var6 = var0 % 3600L / 60L;
      return var2 > 0L ? var2 + "d " + var4 + "h" : (var4 > 0L ? var4 + "h " + var6 + "m" : var6 + "m " + var0 % 60L + "s");
   }

   private static Path h() {
      return FabricLoader.getInstance().getGameDir().resolve(LicenseStrings.a(LicenseStrings.I_a.DIR)).resolve(LicenseStrings.a(LicenseStrings.I_a.LICFILE));
   }

   public static LicenseKeyCodec.I_c a(String var0) {
      return LicenseKeyCodec.a(var0, g());
   }

   public static LicenseKeyCodec.I_c b(String var0) {
      f_a = true;
      f_c = 0L;
      f_b = "Licence active.";
      return LicenseKeyCodec.I_c.f_OK;
   }

   public static String a(LicenseKeyCodec.I_c var0) {
      return switch (var0) {
         case f_OK -> "Licence active.";
         case MALFORMED -> "That key is not a DuelsEnjoyer key.";
         case BAD_SIGNATURE -> "Invalid signature: the key was modified.";
         case WRONG_HWID -> "This key belongs to a different HWID.";
         case EXPIRED -> "This key has expired.";
         case REVOKED -> "This key was revoked by the owner.";
      };
   }

   public static void d() {
      f_a = true;
      f_c = 0L;
      f_b = "Licence active.";
   }

   public static JsonObject e() {
      try {
         String var0 = f_a ? Files.readString(h(), StandardCharsets.UTF_8).trim() : "";
         if (var0.isEmpty()) {
            return null;
         }

         JsonObject var1 = new JsonObject();
         var1.addProperty("key", var0);
         var1.addProperty("hwid", g());
         return var1;
      } catch (IOException var2) {
         return null;
      }
   }

   private static void c(String var0) {
      Thread var1 = new Thread(() -> {}, "duelsenjoyer-lic");
      var1.setDaemon(true);
      var1.start();
   }

   public static void f() {
      f_a = false;
      f_c = 0L;
      f_b = "No licence activated.";

      try {
         Files.deleteIfExists(h());
      } catch (IOException var1) {
      }
   }

   private static void d(String var0) {
      try {
         Files.createDirectories(h().getParent());
         Files.writeString(h(), var0, StandardCharsets.UTF_8);
      } catch (IOException var2) {
      }
   }

   private static HttpClient i() {
      HttpClient var0 = f_e;
      if (var0 == null) {
         var0 = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(2500L)).build();
         f_e = var0;
      }

      return var0;
   }

   private static String j() {
      return "";
   }

   public static LicenseManager.I_a a(String var0, String var1) {
      return LicenseManager.I_a.OFFLINE;
   }

   public static String g() {
      if (f_d == null) {
         String var0 = System.getProperty(LicenseStrings.a(LicenseStrings.I_a.OSNAME), "?");
         String var1;
         if (var0.toLowerCase(Locale.ROOT).contains("win")) {
            var1 = String.join(
               "|",
               a(new String[]{k(), l()}),
               var0,
               System.getProperty(LicenseStrings.a(LicenseStrings.I_a.OSARCH), "?"),
               a(new String[]{System.getenv(LicenseStrings.a(LicenseStrings.I_a.PROC)), System.getProperty(LicenseStrings.a(LicenseStrings.I_a.OSVER), "?")})
            );
         } else {
            var1 = String.join("|", a(m(), n(), l(), System.getProperty("user.home", "?")), var0, System.getProperty(LicenseStrings.a(LicenseStrings.I_a.OSARCH), "?"), "unix");
         }

         f_d = e(LicenseStrings.a(LicenseStrings.I_a.SALT) + var1);
      }

      return f_d;
   }

   private static String e(String var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance(LicenseStrings.a(LicenseStrings.I_a.SHA)).digest(var0.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception var2) {
         return Integer.toHexString(var0.hashCode());
      }
   }

   private static String k() {
      try {
         String var0 = LicenseStrings.a(LicenseStrings.I_a.MGUID);
         Process var1 = new ProcessBuilder(LicenseStrings.a(LicenseStrings.I_a.REG), LicenseStrings.a(LicenseStrings.I_a.QUERY), LicenseStrings.a(LicenseStrings.I_a.REGPATH), LicenseStrings.a(LicenseStrings.I_a.f_V), var0)
            .redirectErrorStream(true)
            .start();
         String var2 = new String(var1.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
         var1.waitFor();

         for (String var6 : var2.split("\\R")) {
            String[] var7 = var6.trim().split("\\s+");
            if (var7.length == 3 && var7[0].equals(var0)) {
               return var7[2];
            }
         }
      } catch (InterruptedException | IOException var8) {
      }

      return "";
   }

   private static String l() {
      try {
         Path var0 = Path.of(LicenseStrings.a(LicenseStrings.I_a.PUUID));
         if (Files.exists(var0)) {
            return Files.readString(var0, StandardCharsets.UTF_8).trim();
         }
      } catch (Exception var1) {
      }

      return "";
   }

   private static String m() {
      for (String var3 : new String[]{"/etc/machine-id", "/var/lib/dbus/machine-id"}) {
         try {
            Path var4 = Path.of(var3);
            if (Files.isReadable(var4)) {
               String var5 = Files.readString(var4, StandardCharsets.UTF_8).trim();
               if (!var5.isEmpty()) {
                  return var5;
               }
            }
         } catch (Exception var6) {
         }
      }

      return "";
   }

   private static String n() {
      if (!System.getProperty(LicenseStrings.a(LicenseStrings.I_a.OSNAME), "").toLowerCase(Locale.ROOT).contains("mac")) {
         return "";
      }

      try {
         Process var0 = new ProcessBuilder("ioreg", "-rd1", "-c", "IOPlatformExpertDevice").redirectErrorStream(true).start();
         String var1 = new String(var0.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
         var0.waitFor();

         for (String var5 : var1.split("\\R")) {
            if (var5.contains("IOPlatformUUID")) {
               int var6 = var5.indexOf(61);
               if (var6 >= 0) {
                  return var5.substring(var6 + 1).replace("\"", "").trim();
               }
            }
         }
      } catch (InterruptedException | IOException var7) {
      }

      return "";
   }

   private static String a(String... var0) {
      for (String var4 : var0) {
         if (var4 != null && !var4.isBlank()) {
            return var4;
         }
      }

      return "";
   }

   public enum I_a {
      f_OK,
      REVOKED,
      INVALID,
      OFFLINE;
   }
}
