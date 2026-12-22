package com.duelsenjoyer.client;

import com.duelsenjoyer.client.module.utility.DuelsGui;
import com.duelsenjoyer.client.module.player.InventoryPreset;
import com.duelsenjoyer.client.module.player.ItemLock;
import com.duelsenjoyer.client.util.ServerUtil;
import com.duelsenjoyer.client.util.FriendsManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ConfigManager {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final Gson f_b = new GsonBuilder().setPrettyPrinting().create();
   private static final ExecutorService f_c = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer config writer");
      var1.setDaemon(true);
      return var1;
   });
   private static final AtomicReference<String> f_d = new AtomicReference<>();
   private static String f_e;
   private static volatile boolean f_f;

   private ConfigManager() {
   }

   private static Path d() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("config.json");
   }

   public static void a() {
      Path var0 = d();
      if (!Files.exists(var0)) {
         var0 = FabricLoader.getInstance().getGameDir().resolve("ismet").resolve("config.json");
      }

      if (Files.exists(var0)) {
         var0.toFile().setWritable(true);

         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.has("friends")) {
               FriendsManager.a().f_a.fromJson(var1.get("friends"));
            }

            if (var1.has("friendSettings")) {
               FriendsManager.a(var1.get("friendSettings"));
            }

            if (var1.has("gui")) {
               com.duelsenjoyer.client.theme.ThemeManager.a(var1.get("gui"));
            }

            if (var1.has("language")) {
               for (Lang.I_a var5 : Lang.I_a.values()) {
                  if (var5.code.equals(var1.get("language").getAsString())) {
                     Lang.a(var5);
                  }
               }
            }

            if (var1.has("chatNotifications") && !var1.get("chatNotifications").getAsBoolean()) {
               com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.social.ChatNotifications.class).disable();
            }

            if (var1.has("modules")) {
               com.duelsenjoyer.client.module.ModuleManager.a(var1.getAsJsonObject("modules"));

               for (Entry var10 : var1.getAsJsonObject("modules").entrySet()) {
                  com.duelsenjoyer.client.module.Module var11 = com.duelsenjoyer.client.module.ModuleManager.a().a((String)var10.getKey());
                  if (var11 instanceof com.duelsenjoyer.client.module.theme.Theme || var11 instanceof DuelsGui || var11 instanceof ItemLock || var11 instanceof InventoryPreset) {
                     try {
                        var11.fromJson(((JsonElement)var10.getValue()).getAsJsonObject(), false);
                     } catch (RuntimeException var7) {
                        f_a.warn("Could not load settings of {}", var10.getKey(), var7);
                     }
                  }
               }
            }
         } catch (RuntimeException | IOException var8) {
            f_a.error("Could not read {}", var0, var8);

            try {
               Files.copy(var0, var0.resolveSibling("config.broken.json"), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException var6) {
               f_a.warn("Could not back up {}", var0, var6);
            }
         }
      }
   }

   public static void b() {
      String var0 = e();
      if (f_f) {
         a(var0);
      } else {
         if (f_d.getAndSet(var0) == null) {
            f_c.execute(() -> {
               String var0x = f_d.getAndSet(null);
               if (var0x != null && !f_f) {
                  a(var0x);
               }
            });
         }
      }
   }

   public static void c() {
      f_d.set(null);
      f_f = true;
      a(e());
   }

   private static String e() {
      JsonObject var0 = new JsonObject();
      var0.add("friends", FriendsManager.a().f_a.toJson());
      var0.add("friendSettings", FriendsManager.j());
      var0.addProperty("language", Lang.a().code);
      var0.add("gui", com.duelsenjoyer.client.theme.ThemeManager.a());
      JsonObject var1 = new JsonObject();

      for (com.duelsenjoyer.client.module.Module var3 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
         var1.add(var3.name, var3.toJson());
      }

      var0.add("modules", var1);
      return f_b.toJson(var0);
   }

   private static synchronized void a(String var0) {
      Path var1 = d();
      if (!var0.equals(f_e) || !Files.exists(var1)) {
         try {
            Files.createDirectories(var1.getParent());
            Path var2 = var1.resolveSibling("config.json.tmp");
            Files.writeString(var2, var0, StandardCharsets.UTF_8);
            ServerUtil.a(var2, var1);
            f_e = var0;
         } catch (IOException var3) {
            f_a.error("Could not save {}", var1, var3);
         }
      }
   }
}
