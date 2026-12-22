package com.duelsenjoyer.client.util.hub;

import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.ServerUtil;
import com.duelsenjoyer.client.util.FileUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HubA {
   private static final Logger f_f = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final Gson f_g = new GsonBuilder().setPrettyPrinting().create();
   public static final String f_a = "http://duelsenjoyer.duckdns.org:7331/hub/api";
   public static final String f_b = "http://127.0.0.1:7331/hub/api";
   public static final int f_c = 2;
   static final ExecutorService f_d = Executors.newFixedThreadPool(3, var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer hub");
      var1.setDaemon(true);
      return var1;
   });
   private static final HttpClient f_h = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4L)).followRedirects(Redirect.NORMAL).executor(f_d).build();
   private static boolean f_i;
   private static String f_j;
   private static final Map<String, String> f_k = new LinkedHashMap<>();
   private static final Map<String, String> f_l = new LinkedHashMap<>();
   public static final StringSetting f_e = new StringSetting.Builder()
      .name("hub-url")
      .title("Hub address")
      .description("Base URL of the config hub API. Public sharing needs a server everybody can reach.")
      .defaultValue("http://duelsenjoyer.duckdns.org:7331/hub/api")
      .onChanged(var0 -> i())
      .build();
   private static boolean f_m;
   private static boolean f_n;

   private HubA() {
   }

   private static Path h() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("hub.json");
   }

   static synchronized void a() {
      if (!f_i && !f_m) {
         f_m = true;
         Path var0 = h();

         try {
            if (Files.exists(var0)) {
               JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
               if (var1.has("clientId")) {
                  f_j = var1.get("clientId").getAsString();
               }

               if (var1.has("url") && var1.get("url").isJsonPrimitive()) {
                  boolean var2 = !var1.has("urlVersion") && "http://127.0.0.1:7331/hub/api".equals(var1.get("url").getAsString().trim());
                  if (!var2) {
                     f_e.fromJson(var1.get("url"));
                  }
               }

               if (var1.has("tokens") && var1.get("tokens").isJsonObject()) {
                  for (Entry var3 : var1.getAsJsonObject("tokens").entrySet()) {
                     if (((JsonElement)var3.getValue()).isJsonPrimitive()) {
                        f_k.put((String)var3.getKey(), ((JsonElement)var3.getValue()).getAsString());
                     }
                  }
               }

               if (var1.has("gameTokens") && var1.get("gameTokens").isJsonObject()) {
                  for (Entry var7 : var1.getAsJsonObject("gameTokens").entrySet()) {
                     if (((JsonElement)var7.getValue()).isJsonPrimitive()) {
                        f_l.put((String)var7.getKey(), ((JsonElement)var7.getValue()).getAsString());
                     }
                  }
               }
            }
         } catch (IOException | RuntimeException var4) {
            f_f.warn("Could not read {}", var0, var4);
            f_n = !FileUtil.a(var0);
         }

         f_m = false;
         f_i = true;
         if (f_j == null || f_j.isBlank()) {
            f_j = UUID.randomUUID().toString();
            i();
         }
      }
   }

   private static synchronized void i() {
      if (f_i && !f_n) {
         JsonObject var0 = new JsonObject();
         var0.addProperty("clientId", f_j);
         var0.addProperty("url", f_e.get());
         var0.addProperty("urlVersion", 2);
         JsonObject var1 = new JsonObject();
         f_k.forEach(var1::addProperty);
         var0.add("tokens", var1);
         JsonObject var2 = new JsonObject();
         f_l.forEach(var2::addProperty);
         var0.add("gameTokens", var2);
         String var3 = f_g.toJson(var0);
         Path var4 = h();
         f_d.execute(() -> {
            synchronized (HubA.class) {
               try {
                  Files.createDirectories(var4.getParent());
                  Path var3x = var4.resolveSibling("hub.json.tmp");
                  Files.writeString(var3x, var3, StandardCharsets.UTF_8);
                  ServerUtil.a(var3x, var4);
               } catch (IOException var5) {
                  f_f.error("Could not save {}", var4, var5);
               }
            }
         });
      }
   }

   public static String b() {
      a();
      return f_j;
   }

   public static synchronized boolean a(String var0) {
      a();
      return f_k.containsKey(var0);
   }

   public static synchronized int c() {
      a();
      return f_k.size();
   }

   public static synchronized boolean b(String var0) {
      a();
      return f_l.containsKey(var0);
   }

   public static synchronized int d() {
      a();
      return f_l.size();
   }

   static String e() {
      return "";
   }

   static URI c(String var0) {
      return !var0.startsWith("http://") && !var0.startsWith("https://") ? URI.create(e() + "/").resolve(var0) : URI.create(var0);
   }

   private static String n(String var0) {
      return URLEncoder.encode(var0 == null ? "" : var0, StandardCharsets.UTF_8);
   }

   public static HubA.I_c a(Throwable var0) {
      while ((var0 instanceof CompletionException || var0 instanceof ExecutionException) && var0.getCause() != null) {
         var0 = var0.getCause();
      }

      return var0 instanceof HubA.I_c var1 ? var1 : new HubA.I_c(0, "offline");
   }

   private static CompletableFuture<JsonElement> a(String var0, String var1, JsonObject var2, String var3) {
      return CompletableFuture.failedFuture(new IOException("offline"));
   }

   private static List<HubB> a(JsonElement var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null && var0.isJsonObject() && var0.getAsJsonObject().has("items")) {
         for (JsonElement var3 : var0.getAsJsonObject().getAsJsonArray("items")) {
            if (var3.isJsonObject()) {
               var1.add(HubB.a(var3.getAsJsonObject()));
            }
         }
      }

      return var1;
   }

   private static List<HubC> b(JsonElement var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null && var0.isJsonObject() && var0.getAsJsonObject().has("items")) {
         for (JsonElement var3 : var0.getAsJsonObject().getAsJsonArray("items")) {
            if (var3.isJsonObject()) {
               var1.add(HubC.a(var3.getAsJsonObject()));
            }
         }
      }

      return var1;
   }

   public static CompletableFuture<HubA.I_d> a(String var0, String var1, String var2, int var3, int var4) {
      StringBuilder var5 = new StringBuilder("/configs?sort=")
         .append(n(var0))
         .append("&clientId=")
         .append(n(b()))
         .append("&limit=")
         .append(var4)
         .append("&offset=")
         .append(var3);
      if (var1 != null && !var1.isBlank()) {
         var5.append("&q=").append(n(var1.trim()));
      }

      if (var2 != null && !var2.isBlank()) {
         var5.append("&tag=").append(n(var2));
      }

      return a("GET", var5.toString(), null, null).thenApply(var0x -> {
         List var1x = a(var0x);
         int var2x = var0x.isJsonObject() ? HubB.b(var0x.getAsJsonObject(), "total") : var1x.size();
         return new HubA.I_d(var1x, Math.max(var2x, var1x.size()));
      });
   }

   public static CompletableFuture<JsonObject> d(String var0) {
      return CompletableFuture.<JsonObject>supplyAsync(() -> {
         JsonObject var1 = com.duelsenjoyer.client.license.LicenseManager.e();
         if (var1 == null) {
            throw new HubA.I_c(403, "license required");
         }

         var1.addProperty("clientId", b());
         if (var0 != null) {
            var1.addProperty("name", var0);
         }

         return var1;
      }).thenCompose(var0x -> a("POST", "/badges/sync", var0x, null)).thenApply(JsonElement::getAsJsonObject);
   }

   public static CompletableFuture<HubB> e(String var0) {
      return a("GET", "/configs/" + n(var0) + "?clientId=" + n(b()), null, o(var0)).thenApply(var0x -> HubB.a(var0x.getAsJsonObject()));
   }

   public static CompletableFuture<JsonObject> a(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("clientId", b());
      if (var1 != null && !var1.isEmpty()) {
         var2.addProperty("password", var1);
      }

      return a("POST", "/configs/" + n(var0) + "/download", var2, o(var0)).thenApply(var0x -> {
         JsonObject var1x = var0x.getAsJsonObject();
         if (var1x.has("data") && var1x.get("data").isJsonObject()) {
            return var1x.getAsJsonObject("data");
         } else {
            throw new HubA.I_c(500, "no data");
         }
      });
   }

   public static CompletableFuture<String> a(HubA.I_e var0) {
      return a("POST", "/configs", var0.a(true), null).thenApply(var0x -> {
         JsonObject var1 = var0x.getAsJsonObject();
         String var2 = HubB.a(var1, "id", null);
         String var3 = HubB.a(var1, "editToken", null);
         if (var2 != null && var3 != null) {
            synchronized (HubA.class) {
               f_k.put(var2, var3);
               i();
               return var2;
            }
         } else {
            throw new HubA.I_c(500, "bad response");
         }
      });
   }

   public static CompletableFuture<HubB> a(String var0, HubA.I_e var1) {
      String var2 = o(var0);
      return var2 == null
         ? CompletableFuture.failedFuture(new HubA.I_c(403, "not yours"))
         : a("PUT", "/configs/" + n(var0), var1.a(false), var2).thenApply(var0x -> HubB.a(var0x.getAsJsonObject()));
   }

   public static CompletableFuture<Boolean> f(String var0) {
      String var1 = o(var0);
      return var1 == null
         ? CompletableFuture.failedFuture(new HubA.I_c(403, "not yours"))
         : a("DELETE", "/configs/" + n(var0), null, var1).handle((var1x, var2) -> {
            HubA.I_c var3 = var2 == null ? null : a(var2);
            if (var3 != null && var3.f_a != 404) {
               throw var3;
            }

            synchronized (HubA.class) {
               f_k.remove(var0);
               i();
            }

            return true;
         });
   }

   public static CompletableFuture<int[]> g(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("clientId", b());
      return a("POST", "/configs/" + n(var0) + "/like", var1, null).thenApply(var0x -> {
         JsonObject var1x = var0x.getAsJsonObject();
         return new int[]{HubB.d(var1x, "liked") ? 1 : 0, HubB.b(var1x, "likes")};
      });
   }

   public static CompletableFuture<int[]> h(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("clientId", b());
      return a("POST", "/authors/" + n(var0).replace("+", "%20") + "/follow", var1, null).thenApply(var0x -> {
         JsonObject var1x = var0x.getAsJsonObject();
         return new int[]{HubB.d(var1x, "following") ? 1 : 0, HubB.b(var1x, "followers")};
      });
   }

   public static CompletableFuture<int[]> i(String var0) {
      return a("GET", "/authors/" + n(var0).replace("+", "%20") + "?clientId=" + n(b()), null, null).thenApply(var0x -> {
         JsonObject var1 = var0x.getAsJsonObject();
         return new int[]{HubB.d(var1, "following") ? 1 : 0, HubB.b(var1, "followers")};
      });
   }

   public static CompletableFuture<List<HubB>> f() {
      String var0;
      synchronized (HubA.class) {
         a();
         var0 = String.join(",", f_k.values());
      }

      return var0.isEmpty()
         ? CompletableFuture.completedFuture(new ArrayList<>())
         : a("GET", "/mine?tokens=" + n(var0) + "&clientId=" + n(b()), null, null).thenApply(HubA::a);
   }

   private static synchronized String o(String var0) {
      a();
      return f_k.get(var0);
   }

   private static synchronized String p(String var0) {
      a();
      return f_l.get(var0);
   }

   public static CompletableFuture<HubA.I_a> b(String var0, String var1, String var2, int var3, int var4) {
      StringBuilder var5 = new StringBuilder("/games?sort=")
         .append(n(var0))
         .append("&clientId=")
         .append(n(b()))
         .append("&limit=")
         .append(var4)
         .append("&offset=")
         .append(var3);
      if (var1 != null && !var1.isBlank()) {
         var5.append("&q=").append(n(var1.trim()));
      }

      if (var2 != null && !var2.isBlank()) {
         var5.append("&tag=").append(n(var2));
      }

      return a("GET", var5.toString(), null, null).thenApply(var0x -> {
         List var1x = b(var0x);
         int var2x = var0x.isJsonObject() ? HubB.b(var0x.getAsJsonObject(), "total") : var1x.size();
         return new HubA.I_a(var1x, Math.max(var2x, var1x.size()));
      });
   }

   public static CompletableFuture<HubC> j(String var0) {
      return a("GET", "/games/" + n(var0) + "?clientId=" + n(b()), null, p(var0)).thenApply(var0x -> HubC.a(var0x.getAsJsonObject()));
   }

   public static CompletableFuture<byte[]> b(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("clientId", b());
      if (var1 != null && !var1.isEmpty()) {
         var2.addProperty("password", var1);
      }

      return a("POST", "/games/" + n(var0) + "/download", var2, p(var0)).thenApply(var0x -> {
         JsonObject var1x = var0x.getAsJsonObject();
         if (var1x.has("data") && var1x.get("data").isJsonObject()) {
            JsonObject var2x = var1x.getAsJsonObject("data");
            String var3 = HubB.a(var2x, "pack", null);
            if (var3 == null) {
               throw new HubA.I_c(500, "no pack");
            }

            try {
               return Base64.getDecoder().decode(var3);
            } catch (IllegalArgumentException var5) {
               throw new HubA.I_c(500, "bad pack");
            }
         } else {
            throw new HubA.I_c(500, "no data");
         }
      });
   }

   public static CompletableFuture<String> a(HubA.I_b var0) {
      return a("POST", "/games", var0.a(true), null).thenApply(var0x -> {
         JsonObject var1 = var0x.getAsJsonObject();
         String var2 = HubB.a(var1, "id", null);
         String var3 = HubB.a(var1, "editToken", null);
         if (var2 != null && var3 != null) {
            synchronized (HubA.class) {
               f_l.put(var2, var3);
               i();
               return var2;
            }
         } else {
            throw new HubA.I_c(500, "bad response");
         }
      });
   }

   public static CompletableFuture<HubC> a(String var0, HubA.I_b var1) {
      String var2 = p(var0);
      return var2 == null
         ? CompletableFuture.failedFuture(new HubA.I_c(403, "not yours"))
         : a("PUT", "/games/" + n(var0), var1.a(false), var2).thenApply(var0x -> HubC.a(var0x.getAsJsonObject()));
   }

   public static CompletableFuture<Boolean> k(String var0) {
      String var1 = p(var0);
      return var1 == null
         ? CompletableFuture.failedFuture(new HubA.I_c(403, "not yours"))
         : a("DELETE", "/games/" + n(var0), null, var1).handle((var1x, var2) -> {
            HubA.I_c var3 = var2 == null ? null : a(var2);
            if (var3 != null && var3.f_a != 404) {
               throw var3;
            }

            synchronized (HubA.class) {
               f_l.remove(var0);
               i();
            }

            return true;
         });
   }

   public static CompletableFuture<int[]> l(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("clientId", b());
      return a("POST", "/games/" + n(var0) + "/like", var1, null).thenApply(var0x -> {
         JsonObject var1x = var0x.getAsJsonObject();
         return new int[]{HubB.d(var1x, "liked") ? 1 : 0, HubB.b(var1x, "likes")};
      });
   }

   public static CompletableFuture<List<HubC>> g() {
      String var0;
      synchronized (HubA.class) {
         a();
         var0 = String.join(",", f_l.values());
      }

      return var0.isEmpty()
         ? CompletableFuture.completedFuture(new ArrayList<>())
         : a("GET", "/mine?kind=games&tokens=" + n(var0) + "&clientId=" + n(b()), null, null).thenApply(HubA::b);
   }

   private static String q(String var0) {
      String var1 = var0;
      int var2 = var1.indexOf(63);
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      int var3 = var1.lastIndexOf(47);
      if (var3 >= 0 && var3 != var1.length() - 1) {
         String var4 = var1.substring(var3 + 1);
         String var5 = var1.substring(0, var3);
         if (var5.endsWith("/games-images")) {
            return p(var4);
         } else {
            return var5.endsWith("/images") ? o(var4) : null;
         }
      } else {
         return null;
      }
   }

   static CompletableFuture<byte[]> m(String var0) {
      HttpRequest var1;
      try {
         Builder var2 = HttpRequest.newBuilder(c(var0)).timeout(Duration.ofSeconds(10L)).GET();
         String var3 = q(var0);
         if (var3 != null) {
            var2.header("X-Edit-Token", var3);
         }

         var1 = var2.build();
      } catch (IllegalArgumentException var4) {
         return CompletableFuture.failedFuture(new HubA.I_c(0, "bad url"));
      }

      return f_h.sendAsync(var1, BodyHandlers.ofByteArray()).thenApply(var0x -> {
         if (var0x.statusCode() < 400 && var0x.body() != null && var0x.body().length <= 2097152) {
            return var0x.body();
         } else {
            throw new HubA.I_c(var0x.statusCode(), "image");
         }
      });
   }

   public record I_a(List<HubC> a, int b) {
   }

   public record I_b(String a, String b, List<String> c, boolean d, String e, boolean f, String g, String h, byte[] i, int j, int k) {
      JsonObject a(boolean var1) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("name", this.a);
         var2.addProperty("description", this.b);
         JsonArray var3 = new JsonArray();
         this.c.forEach(var3::add);
         var2.add("tags", var3);
         var2.addProperty("visibility", this.d ? "public" : "private");
         if (this.e != null) {
            var2.addProperty("password", this.e);
         }

         if (this.j > 0) {
            var2.addProperty("resolution", this.j);
         }

         if (this.k > 0) {
            var2.addProperty("textures", this.k);
         }

         var2.addProperty("anonymous", this.f);
         if (!this.f && this.g != null) {
            var2.addProperty("author", this.g);
         }

         if (this.h != null) {
            var2.addProperty("image", this.h);
         }

         if (this.i != null) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("pack", Base64.getEncoder().encodeToString(this.i));
            var2.add("data", var4);
         }

         if (var1) {
            var2.addProperty("clientId", HubA.b());
         }

         return var2;
      }
   }

   public static final class I_c extends RuntimeException {
      public final int f_a;

      I_c(int var1, String var2) {
         super(var2);
         this.f_a = var1;
      }
   }

   public record I_d(List<HubB> a, int b) {
   }

   public record I_e(String a, String b, List<String> c, boolean d, String e, boolean f, String g, String h, JsonObject i) {
      JsonObject a(boolean var1) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("name", this.a);
         var2.addProperty("description", this.b);
         JsonArray var3 = new JsonArray();
         this.c.forEach(var3::add);
         var2.add("tags", var3);
         var2.addProperty("visibility", this.d ? "public" : "private");
         if (this.e != null) {
            var2.addProperty("password", this.e);
         }

         var2.addProperty("anonymous", this.f);
         if (!this.f && this.g != null) {
            var2.addProperty("author", this.g);
         }

         if (this.h != null) {
            var2.addProperty("image", this.h);
         }

         if (this.i != null) {
            var2.add("data", this.i);
         }

         if (var1) {
            var2.addProperty("clientId", HubA.b());
         }

         return var2;
      }
   }
}
