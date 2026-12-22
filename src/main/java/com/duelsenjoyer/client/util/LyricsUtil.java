package com.duelsenjoyer.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LyricsUtil {
   private static final String f_a = "https://lrclib.net/api/";
   private static final String f_b = "DuelsEnjoyerClient/1.0 (Minecraft mod; synced lyrics)";
   private static final Pattern f_c = Pattern.compile("\\[(\\d{1,3}):(\\d{1,2}(?:[.:]\\d{1,3})?)]");
   private static final Pattern f_d = Pattern.compile("<(\\d{1,3}):(\\d{1,2}(?:[.:]\\d{1,3})?)>");
   private static final Pattern f_e = Pattern.compile("\\s*\\[offset:\\s*([+-]?\\d+)\\s*]\\s*", 2);
   private static final long f_f = 15000L;
   private static final long f_g = 600000L;
   private static final int f_h = 4000;
   private static final int f_i = 6000;
   private static final Map<String, LyricsUtil.I_c> f_j = Collections.synchronizedMap(new LinkedHashMap<String, LyricsUtil.I_c>(64, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<String, LyricsUtil.I_c> var1) {
         return this.size() > 48;
      }
   });
   private static final Object f_k = new Object();
   private static LyricsUtil.I_a f_l;
   private static volatile String f_m = "";
   private static Thread f_n;

   private LyricsUtil() {
   }

   public static LyricsUtil.I_c a(SpotifyBridge.I_d var0) {
      String var1 = var0.l();
      f_m = var1;
      LyricsUtil.I_c var2 = f_j.get(var1);
      if (var2 != null) {
         if (var2.f_a != LyricsUtil.I_e.NONE || var2.f_d == 0L || System.currentTimeMillis() < var2.f_d) {
            return var2;
         }

         var2.f_d = 0L;
      } else {
         var2 = new LyricsUtil.I_c();
         f_j.put(var1, var2);
      }

      a(new LyricsUtil.I_a(var1, var0.m_e(), var0.m_f(), var0.m_g(), var0.j(), var2));
      return var2;
   }

   private static void a(LyricsUtil.I_a var0) {
      LyricsUtil.I_a var1;
      synchronized (f_k) {
         var1 = f_l;
         f_l = var0;
         if (f_n == null) {
            f_n = new Thread(LyricsUtil::a, "DuelsEnjoyer-Lyrics");
            f_n.setDaemon(true);
            f_n.setPriority(1);
            f_n.start();
         }

         f_k.notifyAll();
      }

      if (var1 != null && var1.f != var0.f) {
         b(var1);
      }
   }

   private static void b(LyricsUtil.I_a var0) {
      if (var0.f.f_a == LyricsUtil.I_e.LOADING) {
         f_j.remove(var0.a, var0.f);
      } else {
         var0.f.f_d = 1L;
      }
   }

   private static void a() {
      while (true) {
         LyricsUtil.I_a var0;
         try {
            synchronized (f_k) {
               while (f_l == null) {
                  f_k.wait();
               }

               var0 = f_l;
               f_l = null;
            }
         } catch (InterruptedException var8) {
            LyricsUtil.I_a var2;
            synchronized (f_k) {
               f_n = null;
               var2 = f_l;
               f_l = null;
            }

            if (var2 != null) {
               b(var2);
            }

            return;
         }

         try {
            if (!var0.a.equals(f_m)) {
               b(var0);
            } else {
               d(var0);
            }
         } catch (Throwable var6) {
         }
      }
   }

   private static void c(LyricsUtil.I_a var0) {
      if (!var0.a.equals(f_m)) {
         throw new LyricsUtil.I_d();
      }
   }

   public static int a(List<LyricsUtil.I_b> var0, long var1) {
      int var3 = 0;
      int var4 = var0.size() - 1;
      int var5 = -1;

      while (var3 <= var4) {
         int var6 = var3 + var4 >>> 1;
         if (((LyricsUtil.I_b)var0.get(var6)).a() <= var1) {
            var5 = var6;
            var3 = var6 + 1;
         } else {
            var4 = var6 - 1;
         }
      }

      return var5;
   }

   private static void d(LyricsUtil.I_a var0) {
      LyricsUtil.I_c var1 = var0.f;
      String var2 = var0.b;
      String var3 = var0.c;
      String var4 = var0.d;

      try {
         long var5 = Math.round(var0.e / 1000.0);
         JsonObject var7 = null;
         if (!var4.isEmpty() && var5 > 0L) {
            JsonElement var8 = d("get?track_name=" + e(var2) + "&artist_name=" + e(var3) + "&album_name=" + e(var4) + "&duration=" + var5);
            if (var8 != null && var8.isJsonObject()) {
               var7 = var8.getAsJsonObject();
            }
         }

         if (!a(var7)) {
            c(var0);
            JsonObject var12 = a("track_name=" + e(var2) + (var3.isEmpty() ? "" : "&artist_name=" + e(var3)), var5, var3);
            if (var12 != null) {
               var7 = var12;
            }
         }

         String var13 = a(var2);
         if (!a(var7) && !var13.equalsIgnoreCase(var2)) {
            c(var0);
            JsonObject var9 = a("track_name=" + e(var13) + (var3.isEmpty() ? "" : "&artist_name=" + e(var3)), var5, var3);
            if (var9 != null) {
               var7 = var9;
            }
         }

         if (var7 != null && var7.has("instrumental") && var7.get("instrumental").getAsBoolean()) {
            var1.f_c = true;
         }

         var1.f_e = 0;
         var1.f_d = 0L;
         if (a(var7)) {
            List var14 = b(var7.get("syncedLyrics").getAsString());
            if (!var14.isEmpty()) {
               var1.f_b = var14;
               var1.f_a = LyricsUtil.I_e.READY;
               return;
            }
         }

         var1.f_a = LyricsUtil.I_e.NONE;
      } catch (LyricsUtil.I_d var10) {
         b(var0);
      } catch (Throwable var11) {
         int var6 = Math.min(16, var1.f_e + 1);
         var1.f_e = var6;
         var1.f_d = System.currentTimeMillis() + Math.min(600000L, 15000L << Math.min(10, var6 - 1));
         var1.f_a = LyricsUtil.I_e.NONE;
      }
   }

   private static JsonObject a(String var0, long var1, String var3) throws Exception {
      JsonElement var4 = d("search?" + var0);
      if (var4 != null && var4.isJsonArray()) {
         JsonArray var5 = var4.getAsJsonArray();
         JsonObject var6 = null;
         double var7 = 1.7976931348623157E308;

         for (JsonElement var10 : var5) {
            if (var10.isJsonObject()) {
               JsonObject var11 = var10.getAsJsonObject();
               if (a(var11)) {
                  double var12 = var11.has("duration") && !var11.get("duration").isJsonNull() ? var11.get("duration").getAsDouble() : 0.0;
                  double var14 = var1 > 0L && var12 > 0.0 ? Math.abs(var12 - var1) : 4.0;
                  if (var1 <= 0L || !(var12 > 0.0) || !(var14 > 8.0)) {
                     String var16 = var11.has("artistName") && !var11.get("artistName").isJsonNull() ? c(var11.get("artistName").getAsString()) : "";
                     if (!var3.isEmpty() && !var16.isEmpty() && !var16.contains(c(var3).split(",")[0].trim()) && !c(var3).contains(var16)) {
                        var14 += 3.0;
                     }

                     if (var14 < var7) {
                        var7 = var14;
                        var6 = var11;
                     }
                  }
               }
            }
         }

         return var6;
      } else {
         return null;
      }
   }

   private static boolean a(JsonObject var0) {
      return var0 != null && var0.has("syncedLyrics") && !var0.get("syncedLyrics").isJsonNull() && !var0.get("syncedLyrics").getAsString().isBlank();
   }

   private static JsonElement d(String var0) throws Exception {
      HttpURLConnection var1 = (HttpURLConnection)URI.create("https://lrclib.net/api/" + var0).toURL().openConnection();
      var1.setConnectTimeout(4000);
      var1.setReadTimeout(6000);
      var1.setRequestProperty("User-Agent", "DuelsEnjoyerClient/1.0 (Minecraft mod; synced lyrics)");
      var1.setRequestProperty("Accept", "application/json");

      try {
         int var2 = var1.getResponseCode();
         if (var2 == 404) {
            return null;
         }

         if (var2 != 200) {
            throw new IllegalStateException("HTTP " + var2);
         }

         try (InputStream var3 = var1.getInputStream()) {
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();
            byte[] var5 = new byte[8192];

            int var6;
            while ((var6 = var3.read(var5)) > 0 && var4.size() < 2000000) {
               var4.write(var5, 0, var6);
            }

            return JsonParser.parseString(var4.toString(StandardCharsets.UTF_8));
         }
      } finally {
         var1.disconnect();
      }
   }

   private static String e(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   static String a(String var0) {
      String var1 = var0.replaceAll("\\s*[(\\[][^)\\]]*[)\\]]", "");
      int var2 = var1.indexOf(" - ");
      if (var2 > 0) {
         var1 = var1.substring(0, var2);
      }

      return var1.trim().isEmpty() ? var0 : var1.trim();
   }

   static List<LyricsUtil.I_b> b(String var0) {
      ArrayList<LyricsUtil.I_b> var1 = new ArrayList<>();
      long var2 = 0L;

      for (String var7 : var0.split("\\r?\\n")) {
         Matcher var8 = f_e.matcher(var7);
         if (var8.matches()) {
            var2 = Long.parseLong(var8.group(1).replace("+", ""));
         } else {
            Matcher var9 = f_c.matcher(var7);
            ArrayList<Long> var10 = new ArrayList<>();

            int var11;
            for (var11 = 0; var9.find() && var9.start() == var11; var11 = var9.end()) {
               var10.add(a(var9.group(1), var9.group(2)));
            }

            if (!var10.isEmpty()) {
               String var12 = var7.substring(var11);

               for (long var14 : var10) {
                  var1.add(a(var14, var12));
               }
            }
         }
      }

      if (var2 != 0L) {
         long var16 = var2;
         var1.replaceAll(var2x -> new LyricsUtil.I_b(Math.max(0L, var2x.a() - var16), var2x.b(), a(var2x.c(), -var16)));
      }

      var1.sort((var0x, var1x) -> Long.compare(var0x.a(), var1x.a()));
      return List.copyOf(var1);
   }

   private static long a(String var0, String var1) {
      return Long.parseLong(var0) * 60000L + Math.round(Double.parseDouble(var1.replace(':', '.')) * 1000.0);
   }

   private static long[] a(long[] var0, long var1) {
      if (var0 == null) {
         return null;
      }

      long[] var3 = new long[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         var3[var4] = Math.max(0L, var0[var4] + var1);
      }

      return var3;
   }

   static LyricsUtil.I_b a(long var0, String var2) {
      Matcher var3 = f_d.matcher(var2);
      if (!var3.find()) {
         return new LyricsUtil.I_b(var0, var2.trim().replaceAll("\\s+", " "));
      }

      var3.reset();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      int var6 = 0;
      long var7 = var0;

      while (var3.find()) {
         var4.add(var2.substring(var6, var3.start()));
         var5.add(var7);
         var7 = a(var3.group(1), var3.group(2));
         var6 = var3.end();
      }

      var4.add(var2.substring(var6));
      var5.add(var7);
      StringBuilder var9 = new StringBuilder();
      ArrayList var10 = new ArrayList();
      boolean var11 = true;

      for (int var12 = 0; var12 < var4.size(); var12++) {
         String var13 = (String)var4.get(var12);
         long var14 = (Long)var5.get(var12);
         long var16 = var12 + 1 < var5.size() ? Math.max(var14, (Long)var5.get(var12 + 1)) : var14;
         int var18 = Math.max(1, var13.length());

         for (int var19 = 0; var19 < var13.length(); var19++) {
            char var20 = var13.charAt(var19);
            if (Character.isWhitespace(var20)) {
               var11 = true;
            } else {
               if (var11) {
                  if (var9.length() > 0) {
                     var9.append(' ');
                  }

                  var10.add(var14 + (var16 - var14) * var19 / var18);
                  var11 = false;
               }

               var9.append(var20);
            }
         }
      }

      long[] var21 = new long[var10.size()];

      for (int var22 = 0; var22 < var21.length; var22++) {
         var21[var22] = (Long)var10.get(var22);
      }

      return new LyricsUtil.I_b(var0, var9.toString(), var21.length > 0 ? var21 : null);
   }

   static String c(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   private record I_a(String a, String b, String c, String d, long e, LyricsUtil.I_c f) {
   }

   public record I_b(long a, String b, long[] c) {
      public I_b(long var1, String var3) {
         this(var1, var3, null);
      }
   }

   public static final class I_c {
      public volatile LyricsUtil.I_e f_a = LyricsUtil.I_e.LOADING;
      public volatile List<LyricsUtil.I_b> f_b = List.of();
      public volatile boolean f_c;
      volatile long f_d;
      volatile int f_e;
   }

   private static final class I_d extends RuntimeException {
      I_d() {
         super(null, null, false, false);
      }
   }

   public enum I_e {
      LOADING,
      READY,
      NONE;
   }
}
