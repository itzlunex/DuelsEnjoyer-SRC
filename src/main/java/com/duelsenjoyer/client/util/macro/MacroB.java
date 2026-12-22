package com.duelsenjoyer.client.util.macro;

import com.duelsenjoyer.client.util.ServerUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MacroB {
   private static final Logger f_a = LoggerFactory.getLogger("duelsenjoyer-macros");
   private static final Gson f_b = new Gson();
   private static final List<MacroA> f_c = new ArrayList<>();
   private static final ExecutorService f_d = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer-Macros");
      var1.setDaemon(true);
      return var1;
   });
   private static boolean f_e;

   private MacroB() {
   }

   public static Path a() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("macros");
   }

   public static List<MacroA> b() {
      if (!f_e) {
         f_e = true;
         c();
      }

      return f_c;
   }

   public static MacroA a(String var0) {
      if (var0 == null) {
         return null;
      }

      for (MacroA var2 : b()) {
         if (var2.f_j.equalsIgnoreCase(var0)) {
            return var2;
         }
      }

      return null;
   }

   public static String b(String var0) {
      String var1 = var0;

      for (int var2 = 2; a(var1) != null; var2++) {
         var1 = var0 + " " + var2;
      }

      return var1;
   }

   private static boolean a(String var0, MacroA var1) {
      for (MacroA var3 : b()) {
         if (var3 != var1 && var0.equalsIgnoreCase(var3.f_k == null ? c(var3.f_j) : var3.f_k)) {
            return true;
         }
      }

      return false;
   }

   public static String c(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.trim().toCharArray()) {
         var1.append((!Character.isLetterOrDigit(var5) || var5 >= 128) && var5 != '-' && var5 != '_' ? '_' : var5);
      }

      String var6 = var1.toString();
      if (var6.isEmpty()) {
         var6 = "macro";
      }

      var6 = var6.toLowerCase(Locale.ROOT);
      return var6.length() > 48 ? var6.substring(0, 48) : var6;
   }

   public static void a(MacroA var0) {
      b().add(0, var0);
      b(var0);
   }

   public static void b(MacroA var0) {
      b(var0, null);
   }

   private static void b(MacroA var0, String var1) {
      if (var0.f_k == null) {
         String var2 = c(var0.f_j);
         String var3 = var2;

         for (int var4 = 2; a(var2, var0) || !var2.equalsIgnoreCase(var1) && Files.exists(a().resolve(var2 + ".json")); var4++) {
            var2 = var3 + "_" + var4;
         }

         var0.f_k = var2;
      }

      String var5 = f_b.toJson(var0.c());
      Path var6 = a().resolve(var0.f_k + ".json");
      f_d.execute(() -> {
         try {
            Files.createDirectories(var6.getParent());
            Path var2x = var6.resolveSibling(var6.getFileName() + ".tmp");
            Files.writeString(var2x, var5, StandardCharsets.UTF_8);
            ServerUtil.a(var2x, var6);
         } catch (IOException var3x) {
            f_a.warn("Could not save macro {}: {}", var6, var3x.toString());
         }
      });
   }

   public static boolean a(MacroA var0, String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (var2.isEmpty()) {
         return false;
      }

      if (var2.equals(var0.f_j)) {
         return true;
      }

      MacroA var3 = a(var2);
      if (var3 != null && var3 != var0) {
         return false;
      }

      String var4 = var0.f_k;
      var0.f_j = var2;
      var0.f_k = null;
      b(var0, var4);
      if (var4 != null && !var4.equalsIgnoreCase(var0.f_k)) {
         d(var4);
      }

      return true;
   }

   public static void c(MacroA var0) {
      b().remove(var0);
      if (var0.f_k != null) {
         d(var0.f_k);
      }
   }

   private static void d(String var0) {
      Path var1 = a().resolve(var0 + ".json");
      f_d.execute(() -> {
         try {
            Files.deleteIfExists(var1);
         } catch (IOException var2) {
            f_a.warn("Could not delete macro {}: {}", var1, var2.toString());
         }
      });
   }

   private static void c() {
      f_c.clear();
      Path var0 = a();
      if (Files.isDirectory(var0)) {
         try (Stream var1 = Files.list(var0)) {
            for (Path var3 : (Iterable<Path>)var1::iterator) {
               String var4 = var3.getFileName().toString();
               if (var4.endsWith(".json")) {
                  String var5 = var4.substring(0, var4.length() - 5);

                  try {
                     JsonObject var6 = JsonParser.parseString(Files.readString(var3, StandardCharsets.UTF_8)).getAsJsonObject();
                     MacroA var7 = MacroA.a(var6, var5);
                     if (var7 != null) {
                        var7.f_k = var5;
                        f_c.add(var7);
                     }
                  } catch (Throwable var9) {
                     f_a.warn("Skipping broken macro {}: {}", var3, var9.toString());
                  }
               }
            }
         } catch (IOException var11) {
            f_a.warn("Could not list macros: {}", var11.toString());
         }

         f_c.sort(Comparator.<MacroA>comparingLong(var0x -> var0x.f_u).reversed());
      }
   }
}
