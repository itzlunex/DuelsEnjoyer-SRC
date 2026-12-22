package com.duelsenjoyer.client.util.account;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AccountC {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer/Accounts");
   private static final String f_b = "00000000402b5328";
   private static final String f_c = "service::user.auth.xboxlive.com::MBI_SSL";
   private static final String f_d = "https://login.live.com/oauth20_connect.srf";
   private static final String f_e = "https://login.live.com/oauth20_token.srf";
   private static final String f_f = "https://user.auth.xboxlive.com/user/authenticate";
   private static final String f_g = "https://xsts.auth.xboxlive.com/xsts/authorize";
   private static final String f_h = "https://api.minecraftservices.com/authentication/login_with_xbox";
   private static final String f_i = "https://api.minecraftservices.com/minecraft/profile";
   private static final HttpClient f_j = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).followRedirects(Redirect.NORMAL).build();
   private static final ExecutorService f_k = Executors.newCachedThreadPool(new ThreadFactory() {
      private final AtomicInteger f_a = new AtomicInteger();

      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, "dej-msauth-" + this.f_a.incrementAndGet());
         var2.setDaemon(true);
         return var2;
      }
   });

   private AccountC() {
   }

   public static AccountC.I_a a() {
      AccountC.I_a var0 = new AccountC.I_a();
      f_k.execute(() -> a(var0));
      return var0;
   }

   private static void a(AccountC.I_a var0) {
      try {
         String var1 = a("client_id", "00000000402b5328", "scope", "service::user.auth.xboxlive.com::MBI_SSL", "response_type", "device_code");
         JsonObject var2 = a("https://login.live.com/oauth20_connect.srf", var1);
         var0.f_a = a(var2, "user_code");
         if (var2.has("verification_uri")) {
            var0.f_b = a(var2, "verification_uri");
         }

         long var3 = var2.has("interval") ? var2.get("interval").getAsLong() : 5L;
         long var5 = var2.has("expires_in") ? var2.get("expires_in").getAsLong() : 900L;
         String var7 = a(var2, "device_code");
         var0.f_c = "Enter the code at " + var0.f_b;
         long var8 = System.currentTimeMillis() + var5 * 1000L;
         String var10 = a("client_id", "00000000402b5328", "device_code", var7, "grant_type", "urn:ietf:params:oauth:grant-type:device_code");

         while (!var0.f_g && System.currentTimeMillis() < var8) {
            Thread.sleep(Math.max(1000L, var3 * 1000L));
            if (var0.f_g) {
               return;
            }

            HttpResponse var11;
            try {
               var11 = b("https://login.live.com/oauth20_token.srf", var10);
            } catch (IOException var14) {
               continue;
            }

            if (var11.statusCode() / 100 != 5) {
               JsonObject var12 = c((String)var11.body());
               if (var11.statusCode() / 100 == 2 && var12.has("access_token")) {
                  var0.f_c = "Signing in to Minecraft...";
                  AccountA var16 = a(a(var12, "access_token"), b(var12, "refresh_token"), var12.has("expires_in") ? var12.get("expires_in").getAsLong() : 86400L);
                  var0.f_f = var16;
                  var0.f_c = "Added " + var16.f_b;
                  var0.f_e = true;
                  return;
               }

               String var13 = b(var12, "error");
               if (!"authorization_pending".equals(var13)) {
                  if (!"slow_down".equals(var13)) {
                     var0.f_d = c(var13, b(var12, "error_description"));
                     var0.f_e = true;
                     return;
                  }

                  var3 += 5L;
               }
            }
         }

         if (!var0.f_g) {
            var0.f_d = "The code expired before you signed in. Try again.";
         }

         var0.f_e = true;
      } catch (Exception var15) {
         f_a.warn("Device login failed", var15);
         var0.f_d = a(var15);
         var0.f_e = true;
      }
   }

   public static CompletableFuture<AccountA> a(String var0) {
      return CompletableFuture.supplyAsync(() -> {
         String var1 = var0 == null ? "" : var0.trim();
         if (var1.toLowerCase().startsWith("bearer ")) {
            var1 = var1.substring(7).trim();
         }

         if (var1.isEmpty()) {
            throw new RuntimeException("No token in the clipboard.");
         }

         try {
            JsonObject var2 = b(var1);
            AccountA var3 = new AccountA(AccountA.I_a.TOKEN, a(var2, "name"), d(a(var2, "id")));
            var3.f_d = var1;
            var3.f_g = 0L;
            return var3;
         } catch (RuntimeException var4) {
            throw var4;
         } catch (Exception var5) {
            throw new RuntimeException(a(var5), var5);
         }
      }, f_k);
   }

   public static CompletableFuture<AccountA> a(AccountA var0) {
      return CompletableFuture.supplyAsync(
         () -> {
            if (!var0.b()) {
               throw new RuntimeException("This account cannot be refreshed; add it again through the browser.");
            }

            try {
               String var1 = a(
                  "client_id",
                  "00000000402b5328",
                  "scope",
                  "service::user.auth.xboxlive.com::MBI_SSL",
                  "grant_type",
                  "refresh_token",
                  "refresh_token",
                  var0.f_e
               );
               JsonObject var2 = a("https://login.live.com/oauth20_token.srf", var1);
               AccountA var3 = a(a(var2, "access_token"), b(var2, "refresh_token"), var2.has("expires_in") ? var2.get("expires_in").getAsLong() : 86400L);
               if (var3.f_e == null || var3.f_e.isEmpty()) {
                  var3.f_e = var0.f_e;
               }

               return var3;
            } catch (Exception var4) {
               throw new RuntimeException(a(var4), var4);
            }
         },
         f_k
      );
   }

   private static AccountA a(String var0, String var1, long var2) throws Exception {
      JsonObject var4 = new JsonObject();
      JsonObject var5 = new JsonObject();
      var5.addProperty("AuthMethod", "RPS");
      var5.addProperty("SiteName", "user.auth.xboxlive.com");
      var5.addProperty("RpsTicket", var0);
      var4.add("Properties", var5);
      var4.addProperty("RelyingParty", "http://auth.xboxlive.com");
      var4.addProperty("TokenType", "JWT");
      JsonObject var6 = a("https://user.auth.xboxlive.com/user/authenticate", var4.toString(), null);
      String var7 = a(var6, "Token");
      JsonObject var8 = new JsonObject();
      JsonObject var9 = new JsonObject();
      var9.addProperty("SandboxId", "RETAIL");
      JsonArray var10 = new JsonArray();
      var10.add(var7);
      var9.add("UserTokens", var10);
      var8.add("Properties", var9);
      var8.addProperty("RelyingParty", "rp://api.minecraftservices.com/");
      var8.addProperty("TokenType", "JWT");
      HttpResponse var11 = b("https://xsts.auth.xboxlive.com/xsts/authorize", var8.toString(), null);
      if (var11.statusCode() == 401) {
         throw new RuntimeException(a(c((String)var11.body())));
      }

      JsonObject var12 = c((String)var11.body());
      String var13 = a(var12, "Token");
      String var14 = "";
      String var15 = "";
      if (var12.has("DisplayClaims")) {
         JsonArray var16 = var12.getAsJsonObject("DisplayClaims").getAsJsonArray("xui");
         if (var16 != null && var16.size() > 0) {
            JsonObject var17 = var16.get(0).getAsJsonObject();
            var14 = b(var17, "uhs");
            var15 = b(var17, "xid");
         }
      }

      JsonObject var23 = new JsonObject();
      var23.addProperty("identityToken", "XBL3.0 x=" + var14 + ";" + var13);
      JsonObject var24 = a("https://api.minecraftservices.com/authentication/login_with_xbox", var23.toString(), null);
      String var18 = a(var24, "access_token");
      long var19 = var24.has("expires_in") ? var24.get("expires_in").getAsLong() : 86400L;
      JsonObject var21 = b(var18);
      AccountA var22 = new AccountA(AccountA.I_a.MICROSOFT, a(var21, "name"), d(a(var21, "id")));
      var22.f_d = var18;
      var22.f_f = var15;
      var22.f_e = var1 == null ? "" : var1;
      var22.f_g = System.currentTimeMillis() + Math.max(var19, 60L) * 1000L;
      return var22;
   }

   private static JsonObject b(String var0) throws Exception {
      HttpResponse var1 = f_j.send(
         HttpRequest.newBuilder(URI.create("https://api.minecraftservices.com/minecraft/profile"))
            .header("Authorization", "Bearer " + var0)
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(20L))
            .GET()
            .build(),
         BodyHandlers.ofString()
      );
      if (var1.statusCode() == 404) {
         throw new RuntimeException("This account does not own Minecraft: Java Edition.");
      } else if (var1.statusCode() / 100 != 2) {
         throw new RuntimeException("Minecraft rejected the login (" + var1.statusCode() + ").");
      } else {
         JsonObject var2 = c((String)var1.body());
         if (var2.has("id") && var2.has("name")) {
            return var2;
         } else {
            throw new RuntimeException("Could not read the Minecraft profile.");
         }
      }
   }

   private static JsonObject a(String var0, String var1) throws Exception {
      HttpResponse var2 = b(var0, var1);
      if (var2.statusCode() / 100 != 2) {
         JsonObject var3 = c((String)var2.body());
         throw new RuntimeException(c(b(var3, "error"), b(var3, "error_description")));
      } else {
         return c((String)var2.body());
      }
   }

   private static HttpResponse<String> b(String var0, String var1) throws Exception {
      return f_j.send(
         HttpRequest.newBuilder(URI.create(var0))
            .header("Content-Type", "application/x-www-form-urlencoded")
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(20L))
            .POST(BodyPublishers.ofString(var1, StandardCharsets.UTF_8))
            .build(),
         BodyHandlers.ofString()
      );
   }

   private static JsonObject a(String var0, String var1, String var2) throws Exception {
      HttpResponse var3 = b(var0, var1, var2);
      if (var3.statusCode() / 100 != 2) {
         throw new RuntimeException("Xbox/Minecraft login failed (" + var3.statusCode() + ").");
      } else {
         return c((String)var3.body());
      }
   }

   private static HttpResponse<String> b(String var0, String var1, String var2) throws Exception {
      return f_j.send(
         HttpRequest.newBuilder(URI.create(var0))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(20L))
            .POST(BodyPublishers.ofString(var1, StandardCharsets.UTF_8))
            .build(),
         BodyHandlers.ofString()
      );
   }

   private static String a(String... var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 + 1 < var0.length; var2 += 2) {
         if (var1.length() > 0) {
            var1.append('&');
         }

         var1.append(URLEncoder.encode(var0[var2], StandardCharsets.UTF_8)).append('=').append(URLEncoder.encode(var0[var2 + 1], StandardCharsets.UTF_8));
      }

      return var1.toString();
   }

   private static JsonObject c(String var0) {
      try {
         return JsonParser.parseString(var0 != null && !var0.isEmpty() ? var0 : "{}").getAsJsonObject();
      } catch (Exception var2) {
         return new JsonObject();
      }
   }

   private static String a(JsonObject var0, String var1) {
      if (var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull()) {
         return var0.get(var1).getAsString();
      } else {
         throw new RuntimeException("Login response missing '" + var1 + "'.");
      }
   }

   private static String b(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   private static UUID d(String var0) {
      if (var0.length() == 32) {
         var0 = var0.substring(0, 8) + "-" + var0.substring(8, 12) + "-" + var0.substring(12, 16) + "-" + var0.substring(16, 20) + "-" + var0.substring(20);
      }

      return UUID.fromString(var0);
   }

   private static String a(JsonObject var0) {
      long var1 = var0.has("XErr") ? var0.get("XErr").getAsLong() : 0L;

      return switch ((int)var1) {
         case -2146051063 -> "This Microsoft account has no Xbox profile. Create one once at xbox.com, then try again.";
         default -> "Xbox Live sign-in was refused (XErr " + var1 + ").";
         case -2146051061 -> "Xbox Live is not available in this account's country/region.";
         case -2146051060, -2146051059 -> "This account needs adult verification (South Korea).";
         case -2146051058 -> "This is a child account; add it to a Microsoft Family to use Xbox Live.";
      };
   }

   private static String c(String var0, String var1) {
      if (var0 != null && !var0.isEmpty()) {
         return switch (var0) {
            case "authorization_declined" -> "You declined the sign-in.";
            case "expired_token" -> "The code expired. Try again.";
            case "invalid_grant" -> "The saved Microsoft login is no longer valid; add the account again.";
            default -> "Microsoft sign-in failed: " + var0;
         };
      } else {
         return var1 != null && !var1.isEmpty() ? var1 : "Microsoft sign-in failed.";
      }
   }

   private static String a(Throwable var0) {
      String var1 = var0.getMessage();
      if (!(var0 instanceof UnknownHostException) && !(var0 instanceof ConnectException)) {
         return var1 != null && !var1.isEmpty() ? var1 : var0.getClass().getSimpleName();
      } else {
         return "No connection to Microsoft. Check your internet and try again.";
      }
   }

   public static final class I_a {
      public volatile String f_a = "";
      public volatile String f_b = "https://www.microsoft.com/link";
      public volatile String f_c = "Starting...";
      public volatile String f_d;
      public volatile boolean f_e;
      public volatile AccountA f_f;
      volatile boolean f_g;

      public void a() {
         this.f_g = true;
      }
   }
}
