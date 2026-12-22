package com.duelsenjoyer.client.util.pack;

import com.duelsenjoyer.client.util.ServerUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.SharedConstants;
import net.minecraft.server.packs.PackType;

public final class PackF {
   private static final Gson f_a = new GsonBuilder().setPrettyPrinting().create();

   private PackF() {
   }

   public static Path a() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("packs");
   }

   private static Path e(String var0) {
      return a().resolve(var0);
   }

   public static int b() {
      try {
         return SharedConstants.getCurrentVersion().packVersion(PackType.CLIENT_RESOURCES).major();
      } catch (Throwable var1) {
         return 42;
      }
   }

   public static List<String> c() {
      ArrayList var0 = new ArrayList();
      Path var1 = a();
      if (!Files.isDirectory(var1)) {
         return var0;
      }

      try (Stream<Path> var2 = Files.list(var1)) {
         var2.filter(var0x -> Files.isDirectory(var0x))
            .filter(var0x -> Files.exists(var0x.resolve("pack.json")))
            .sorted(Comparator.comparing(var0x -> var0x.getFileName().toString()))
            .forEach(var1x -> var0.add(var1x.getFileName().toString()));
      } catch (IOException var7) {
      }

      return var0;
   }

   public static boolean a(String var0) {
      return Files.exists(e(var0).resolve("pack.json"));
   }

   public static PackF.I_a b(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(Files.readString(e(var0).resolve("pack.json"), StandardCharsets.UTF_8)).getAsJsonObject();
         int var2 = var1.has("textures") && var1.get("textures").isJsonArray() ? var1.getAsJsonArray("textures").size() : 0;
         return new PackF.I_a(var0, a(var1, "name", var0), var2);
      } catch (Throwable var3) {
         return new PackF.I_a(var0, var0, 0);
      }
   }

   public static PackD c(String var0) {
      Path var1 = e(var0).resolve("pack.json");

      try {
         JsonObject var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject();
         PackD var3 = new PackD();
         var3.f_b = var0;
         var3.f_c = a(var2, "name", var0);
         var3.f_d = a(var2, "description", "");
         if (var2.has("textures") && var2.get("textures").isJsonArray()) {
            for (JsonElement var5 : var2.getAsJsonArray("textures")) {
               if (var5.isJsonObject()) {
                  JsonObject var6 = var5.getAsJsonObject();
                  PackD.I_a var7 = new PackD.I_a();
                  var7.f_a = a(var6, "category", "block");
                  var7.f_b = a(var6, "id", "stone");
                  var7.f_c = a(var6, "w", 16);
                  var7.f_d = a(var6, "h", 16);
                  var7.f_e = Math.max(1, a(var6, "frames", 1));
                  var7.f_g = a(var6, "animated", false);
                  var7.f_h = Math.max(1, a(var6, "frametime", 4));
                  var7.f_i = a(var6, "interpolate", false);
                  var7.f_j = var6.has("guiScale") ? var6.get("guiScale").getAsDouble() : 1.0;
                  var7.f_f = a(var0, var7);
                  if (var7.f_f == null) {
                     var7.f_f = new int[var7.f_c * var7.a()];
                  }

                  int var8 = var7.f_c * var7.a();
                  if (var7.f_f.length != var8) {
                     int[] var9 = new int[var8];
                     System.arraycopy(var7.f_f, 0, var9, 0, Math.min(var8, var7.f_f.length));
                     var7.f_f = var9;
                  }

                  var3.f_e.add(var7);
               }
            }
         }

         return var3;
      } catch (Throwable var10) {
         return null;
      }
   }

   private static int[] a(String var0, PackD.I_a var1) {
      Path var2 = e(var0).resolve("tex").resolve(var1.f_a).resolve(var1.f_b + ".png");
      if (!Files.exists(var2)) {
         return null;
      }

      try (InputStream var3 = Files.newInputStream(var2)) {
         NativeImage var4 = NativeImage.read(var3);

         int[] var15;
         try {
            int var5 = var4.getWidth();
            int var6 = var4.getHeight();
            int[] var7 = new int[var5 * var6];

            for (int var8 = 0; var8 < var6; var8++) {
               for (int var9 = 0; var9 < var5; var9++) {
                  var7[var8 * var5 + var9] = var4.getPixel(var9, var8);
               }
            }

            var1.f_c = var5;
            var1.f_d = Math.max(1, var6 / Math.max(1, var1.f_e));
            var15 = var7;
         } catch (Throwable var12) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var4 != null) {
            var4.close();
         }

         return var15;
      } catch (Throwable var14) {
         var1.f_l = true;
         return null;
      }
   }

   public static boolean a(PackD var0) {
      if (var0 != null && var0.f_b != null) {
         Path var1 = e(var0.f_b);

         try {
            Files.createDirectories(var1.resolve("tex").resolve("block"));
            Files.createDirectories(var1.resolve("tex").resolve("item"));
            JsonObject var2 = new JsonObject();
            var2.addProperty("name", var0.f_c);
            var2.addProperty("description", var0.f_d == null ? "" : var0.f_d);
            JsonArray var3 = new JsonArray();

            for (PackD.I_a var5 : var0.f_e) {
               JsonObject var6 = new JsonObject();
               var6.addProperty("category", var5.f_a);
               var6.addProperty("id", var5.f_b);
               var6.addProperty("w", var5.f_c);
               var6.addProperty("h", var5.f_d);
               var6.addProperty("frames", var5.f_e);
               var6.addProperty("animated", var5.f_g);
               var6.addProperty("frametime", var5.f_h);
               var6.addProperty("interpolate", var5.f_i);
               var6.addProperty("guiScale", var5.f_j);
               var3.add(var6);
               if (var5.f_f != null && !var5.f_l) {
                  Path var7 = var1.resolve("tex").resolve(var5.f_a).resolve(var5.f_b + ".png");
                  Files.createDirectories(var7.getParent());
                  Path var8 = var7.resolveSibling(var7.getFileName() + ".tmp");
                  Files.write(var8, PackH.a(var5.f_f, var5.f_c, var5.a()));
                  ServerUtil.a(var8, var7);
               }

               var5.f_k = false;
            }

            var2.add("textures", var3);
            Path var10 = var1.resolve("pack.json");
            Path var11 = var1.resolve("pack.json.tmp");
            Files.writeString(var11, f_a.toJson(var2), StandardCharsets.UTF_8);
            ServerUtil.a(var11, var10);
            return true;
         } catch (Throwable var9) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(String var0) {
      Path var1 = e(var0);
      if (!Files.exists(var1)) {
         return true;
      }

      try (Stream<Path> var2 = Files.walk(var1)) {
         var2.sorted(Comparator.reverseOrder()).forEach(var0x -> {
            try {
               Files.deleteIfExists(var0x);
            } catch (IOException var2x) {
            }
         });
         return true;
      } catch (IOException var7) {
         return false;
      }
   }

   private static String a(JsonObject var0, String var1, String var2) {
      return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : var2;
   }

   private static int a(JsonObject var0, String var1, int var2) {
      try {
         return var0.has(var1) ? var0.get(var1).getAsInt() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private static boolean a(JsonObject var0, String var1, boolean var2) {
      try {
         return var0.has(var1) ? var0.get(var1).getAsBoolean() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   public static final class I_a {
      public final String f_a;
      public final String f_b;
      public final int f_c;

      I_a(String var1, String var2, int var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }
   }
}
