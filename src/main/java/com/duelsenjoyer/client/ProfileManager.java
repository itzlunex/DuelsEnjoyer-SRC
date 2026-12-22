package com.duelsenjoyer.client;

import com.duelsenjoyer.client.util.ServerUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ProfileManager {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final Gson f_b = new GsonBuilder().setPrettyPrinting().create();
   private static String f_c;
   private static List<String> f_d;
   private static final Set<String> f_e = Set.of(
      "proxy", "discord", "chat-macros", "auto-message", "anti-afk", "twitch-notifications", "skin-protect", "nick-hider", "streamer-mode", "macro"
   );

   private ProfileManager() {
   }

   private static Path c() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("configs");
   }

   private static String h(String var0) {
      String var1 = (var0 == null ? "" : var0).replaceAll("[^A-Za-z0-9 _-]", "").replace('_', ' ').trim();
      if (var1.length() > 32) {
         var1 = var1.substring(0, 32).trim();
      }

      return var1.isEmpty() ? "Config" : var1;
   }

   private static JsonObject a(JsonObject var0) {
      JsonObject var1 = new JsonObject();

      for (Entry var3 : var0.entrySet()) {
         if (!f_e.contains(var3.getKey())) {
            var1.add((String)var3.getKey(), (JsonElement)var3.getValue());
         }
      }

      return var1;
   }

   public static JsonObject a(String var0) {
      JsonObject var1 = f(var0);
      if (var1 != null && var1.has("modules") && var1.get("modules").isJsonObject()) {
         var1.add("modules", a(var1.getAsJsonObject("modules")));
      }

      return var1;
   }

   private static String a(Path var0) {
      String var1 = var0.getFileName().toString();
      var1 = h(var1.substring(0, var1.length() - 5));
      if (i(var1).equals(var0)) {
         return var1;
      }

      String var2 = var1;

      for (int var3 = 2; Files.exists(i(var2)) && var3 < 1000; var3++) {
         String var4 = " " + var3;
         var2 = (var1.length() + var4.length() > 32 ? var1.substring(0, 32 - var4.length()) : var1) + var4;
      }

      try {
         Files.move(var0, i(var2));
         return var2;
      } catch (IOException var5) {
         f_a.warn("Could not rename {}", var0, var5);
         return null;
      }
   }

   private static Path i(String var0) {
      return c().resolve(h(var0).replace(' ', '_') + ".json");
   }

   public static String a() {
      return f_c;
   }

   public static List<String> b() {
      if (f_d != null) {
         return f_d;
      }

      ArrayList var0 = new ArrayList();
      Path var1 = c();
      if (Files.isDirectory(var1)) {
         try (DirectoryStream<Path> var2 = Files.newDirectoryStream(var1, "*.json")) {
            ArrayList<Path> var3 = new ArrayList<>();
            var2.forEach(var3::add);

            for (Path var5 : var3) {
               String var6 = a(var5);
               if (var6 != null) {
                  var0.add(var6);
               }
            }
         } catch (IOException var9) {
            f_a.warn("Could not read {}", var1, var9);
         }
      }

      var0.sort(String.CASE_INSENSITIVE_ORDER);
      f_d = var0;
      return var0;
   }

   public static boolean b(String var0) {
      return Files.exists(i(var0));
   }

   public static boolean c(String var0) {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();

      for (com.duelsenjoyer.client.module.Module var4 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
         var2.add(var4.name, var4.toJson());
      }

      var1.add("modules", var2);
      Path var6 = i(var0);

      try {
         Files.createDirectories(var6.getParent());
         Path var7 = var6.resolveSibling(var6.getFileName() + ".tmp");
         Files.writeString(var7, f_b.toJson(var1), StandardCharsets.UTF_8);
         ServerUtil.a(var7, var6);
         f_d = null;
         return true;
      } catch (IOException var5) {
         f_a.error("Could not save config {}", var0, var5);
         return false;
      }
   }

   public static boolean d(String var0) {
      Path var1 = i(var0);
      if (!Files.exists(var1)) {
         return false;
      }

      JsonObject var2;
      try {
         var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject();
      } catch (IOException | RuntimeException var7) {
         var2 = new JsonObject();
      }

      JsonObject var3 = new JsonObject();

      for (com.duelsenjoyer.client.module.Module var5 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
         var3.add(var5.name, var5.toJson());
      }

      var2.add("modules", var3);

      try {
         Path var8 = var1.resolveSibling(var1.getFileName() + ".tmp");
         Files.writeString(var8, f_b.toJson(var2), StandardCharsets.UTF_8);
         ServerUtil.a(var8, var1);
         f_d = null;
         return true;
      } catch (IOException var6) {
         f_a.error("Could not update config {}", var0, var6);
         return false;
      }
   }

   public static boolean e(String var0) {
      Path var1 = i(var0);
      if (!Files.exists(var1)) {
         return false;
      }

      try {
         JsonObject var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject();
         if (var2.has("modules")) {
            com.duelsenjoyer.client.module.ModuleManager.a(var2.getAsJsonObject("modules"));

            for (Entry var4 : var2.getAsJsonObject("modules").entrySet()) {
               com.duelsenjoyer.client.module.Module var5 = com.duelsenjoyer.client.module.ModuleManager.a().a((String)var4.getKey());
               if (var5 != null) {
                  try {
                     var5.fromJson(((JsonElement)var4.getValue()).getAsJsonObject(), true);
                  } catch (RuntimeException var7) {
                     f_a.warn("Could not load settings of {}", var4.getKey(), var7);
                  }
               }
            }
         }

         f_c = h(var0);
         f_d = null;
         ConfigManager.b();
         return true;
      } catch (IOException | RuntimeException var8) {
         f_a.error("Could not read config {}", var0, var8);
         return false;
      }
   }

   public static JsonObject f(String var0) {
      Path var1 = i(var0);

      try {
         return Files.exists(var1) ? JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject() : null;
      } catch (IOException | RuntimeException var3) {
         f_a.warn("Could not read config {}", var0, var3);
         return null;
      }
   }

   public static String a(String var0, JsonObject var1) {
      if (var1 != null && var1.has("modules") && var1.get("modules").isJsonObject()) {
         String var2 = h(var0);
         String var3 = var2;

         for (int var4 = 2; Files.exists(i(var3)) && var4 < 1000; var4++) {
            String var5 = " " + var4;
            var3 = (var2.length() + var5.length() > 32 ? var2.substring(0, 32 - var5.length()) : var2) + var5;
         }

         JsonObject var8 = new JsonObject();
         var8.add("modules", a(var1.getAsJsonObject("modules")));
         Path var9 = i(var3);

         try {
            Files.createDirectories(var9.getParent());
            Path var6 = var9.resolveSibling(var9.getFileName() + ".tmp");
            Files.writeString(var6, f_b.toJson(var8), StandardCharsets.UTF_8);
            ServerUtil.a(var6, var9);
            f_d = null;
            return var3;
         } catch (IOException var7) {
            f_a.error("Could not save config {}", var3, var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean g(String var0) {
      try {
         boolean var1 = Files.deleteIfExists(i(var0));
         f_d = null;
         if (f_c != null && f_c.toLowerCase(Locale.ROOT).equals(h(var0).toLowerCase(Locale.ROOT))) {
            f_c = null;
         }

         return var1;
      } catch (IOException var2) {
         f_a.error("Could not delete config {}", var0, var2);
         return false;
      }
   }
}
