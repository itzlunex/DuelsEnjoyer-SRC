package com.duelsenjoyer.client.util.discord;

import com.google.gson.JsonObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;

public final class DiscordC {
   public static final String f_a = "https://discord.com/api/oauth2/token";
   public static final String[] f_b = new String[]{"rpc", "identify", "rpc.voice.read", "rpc.voice.write"};
   private static final SecureRandom f_c = new SecureRandom();
   private static volatile HttpClient f_d;

   private DiscordC() {
   }

   public static String a() {
      byte[] var0 = new byte[48];
      f_c.nextBytes(var0);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var0);
   }

   public static String a(String var0) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.US_ASCII));
         return Base64.getUrlEncoder().withoutPadding().encodeToString(var1);
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static HttpClient b() {
      HttpClient var0 = f_d;
      if (var0 == null) {
         synchronized (DiscordC.class) {
            if (f_d == null) {
               f_d = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NEVER).build();
            }

            var0 = f_d;
         }
      }

      return var0;
   }

   public static Map<String, String> a(String var0, String var1, String var2, String var3, String var4) {
      LinkedHashMap var5 = new LinkedHashMap();
      var5.put("client_id", var0);
      if (var1 != null && !var1.isBlank()) {
         var5.put("client_secret", var1.trim());
      }

      var5.put("grant_type", "authorization_code");
      var5.put("code", var2);
      if (var3 != null && !var3.isBlank()) {
         var5.put("redirect_uri", var3.trim());
      }

      if (var4 != null && !var4.isBlank()) {
         var5.put("code_verifier", var4);
      }

      return var5;
   }

   public static Map<String, String> a(String var0, String var1, String var2) {
      LinkedHashMap var3 = new LinkedHashMap();
      var3.put("client_id", var0);
      if (var1 != null && !var1.isBlank()) {
         var3.put("client_secret", var1.trim());
      }

      var3.put("grant_type", "refresh_token");
      var3.put("refresh_token", var2);
      return var3;
   }

   public static String a(Map<String, String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         if (var1.length() > 0) {
            var1.append('&');
         }

         var1.append(URLEncoder.encode((String)var3.getKey(), StandardCharsets.UTF_8))
            .append('=')
            .append(URLEncoder.encode(var3.getValue() == null ? "" : (String)var3.getValue(), StandardCharsets.UTF_8));
      }

      return var1.toString();
   }

   public static CompletableFuture<DiscordC.I_b> b(Map<String, String> var0) {
      HttpRequest var1 = HttpRequest.newBuilder(URI.create("https://discord.com/api/oauth2/token"))
         .timeout(Duration.ofSeconds(20L))
         .header("Content-Type", "application/x-www-form-urlencoded")
         .header("Accept", "application/json")
         .header("User-Agent", "DuelsEnjoyerClient (local RPC link, 1.0)")
         .POST(BodyPublishers.ofString(a(var0)))
         .build();
      return b().sendAsync(var1, BodyHandlers.ofString(StandardCharsets.UTF_8)).thenApply(var0x -> a(var0x.statusCode(), var0x.body()));
   }

   public static DiscordC.I_b a(int var0, String var1) {
      JsonObject var2 = DiscordB.a(var1 == null ? "" : var1);
      if (var0 / 100 == 2 && var2 != null && var2.has("access_token")) {
         DiscordC.I_b var8 = new DiscordC.I_b();
         var8.f_a = DiscordB.a(var2, "access_token");
         var8.f_b = DiscordB.a(var2, "refresh_token");
         var8.f_d = DiscordB.a(var2, "scope");
         long var9 = 604800L;

         try {
            if (var2.has("expires_in")) {
               var9 = var2.get("expires_in").getAsLong();
            }
         } catch (RuntimeException var7) {
         }

         var8.f_c = System.currentTimeMillis() + var9 * 1000L;
         return var8;
      } else {
         String var3 = var2 == null ? "" : DiscordB.a(var2, "error");
         String var4 = var2 == null ? "" : DiscordB.a(var2, "error_description");
         if (var4.isEmpty() && var2 != null) {
            var4 = DiscordB.a(var2, "message");
         }

         String var5;
         if (var3.isEmpty() && var4.isEmpty()) {
            var5 = "HTTP " + var0;
         } else {
            var5 = (var3.isEmpty() ? "" : var3) + (var4.isEmpty() ? "" : (var3.isEmpty() ? "" : ": ") + var4);
         }

         throw new DiscordC.I_a("Discord token endpoint: " + var5 + " (HTTP " + var0 + ")");
      }
   }

   public static final class I_a extends RuntimeException {
      public I_a(String var1) {
         super(var1);
      }
   }

   public static final class I_b {
      public String f_a = "";
      public String f_b = "";
      public long f_c;
      public String f_d = "";
   }
}
