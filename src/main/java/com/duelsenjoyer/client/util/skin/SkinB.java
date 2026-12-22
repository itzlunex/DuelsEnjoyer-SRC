package com.duelsenjoyer.client.util.skin;

import com.duelsenjoyer.client.Lang;
import com.duelsenjoyer.client.util.ServerUtil;
import com.duelsenjoyer.client.util.EntityUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SkinB {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final ExecutorService f_b = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer-Skins");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final Map<String, SkinB.I_b> f_c = new HashMap<>();
   private static HttpClient f_d;

   private SkinB() {
   }

   private static Path a() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("skins");
   }

   private static void a(SkinB.I_b var0, SkinB.I_a var1) {
      Minecraft.getInstance().execute(() -> var1.done(var0));
   }

   public static void a(SkinB.I_a var0) {
      f_b.execute(() -> {
         Path var1 = a().resolve("file.png");

         SkinB.I_b var2;
         try {
            var2 = Files.isRegularFile(var1) ? a(Files.readAllBytes(var1), false) : new SkinB.I_b(null, false, null);
         } catch (Exception var4) {
            var2 = new SkinB.I_b(null, false, Lang.a("Could not read the skin file."));
         }

         a(var2, var0);
      });
   }

   public static void b(SkinB.I_a var0) {
      Thread var1 = new Thread(
         () -> {
            String var1x = null;

            try {
               var1x = EntityUtil.a(Lang.a("Choose a skin (PNG, 64x64 or 64x32)"), "PNG", "png");
            } catch (Throwable var3) {
            }

            if (var1x == null) {
               a(new SkinB.I_b(null, false, null), var0);
            } else {
               String var2 = var1x;
               f_b.execute(
                  () -> {
                     SkinB.I_b var2x;
                     try {
                        Path var3x = Path.of(var2);
                        var2x = Files.size(var3x) > 1000000L
                           ? new SkinB.I_b(null, false, Lang.a("The file is too large for a skin."))
                           : a(Files.readAllBytes(var3x), false);
                        if (var2x.a() != null) {
                           a(a().resolve("file.png"), var2x.a());
                        }
                     } catch (Exception var4) {
                        var2x = new SkinB.I_b(null, false, Lang.a("Could not read the skin file."));
                     }

                     a(var2x, var0);
                  }
               );
            }
         },
         "DuelsEnjoyer-SkinPick"
      );
      var1.setDaemon(true);
      var1.start();
   }

   public static boolean a(String var0) {
      return var0 != null && var0.matches("[A-Za-z0-9_]{1,16}");
   }

   public static void a(String var0, boolean var1, SkinB.I_a var2) {
      String var3 = var0.toLowerCase(Locale.ROOT);
      SkinB.I_b var4 = var1 ? null : f_c.get(var3);
      if (var4 != null) {
         var2.done(var4);
      } else {
         f_b.execute(() -> {
            Path var4x = a().resolve("name").resolve(var3 + ".png");
            Path var5 = a().resolve("name").resolve(var3 + ".slim");
            SkinB.I_b var6 = null;
            if (!var1 && Files.isRegularFile(var4x)) {
               try {
                  var6 = a(Files.readAllBytes(var4x), Files.exists(var5));
               } catch (Exception var9) {
               }
            }

            if (var6 == null || var6.a() == null) {
               var6 = c(var0);
               if (var6.a() != null) {
                  try {
                     a(var4x, var6.a());
                     if (var6.b()) {
                        Files.writeString(var5, "slim");
                     } else {
                        Files.deleteIfExists(var5);
                     }
                  } catch (Exception var8) {
                     f_a.warn("Could not cache skin of {}: {}", var0, var8.toString());
                  }
               }
            }

            SkinB.I_b var7 = var6;
            Minecraft.getInstance().execute(() -> {
               if (var7.a() != null) {
                  f_c.put(var3, var7);
               }

               var2.done(var7);
            });
         });
      }
   }

   private static HttpClient b() {
      if (f_d == null) {
         f_d = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NORMAL).build();
      }

      return f_d;
   }

   private static HttpResponse<byte[]> b(String var0) throws Exception {
      HttpRequest var1 = HttpRequest.newBuilder(URI.create(var0)).timeout(Duration.ofSeconds(10L)).header("User-Agent", "Minecraft-Client").GET().build();
      return b().send(var1, BodyHandlers.ofByteArray());
   }

   private static SkinB.I_b c(String var0) {
      try {
         HttpResponse var1 = b("https://api.mojang.com/users/profiles/minecraft/" + var0);
         if (var1.statusCode() != 204 && var1.statusCode() != 404) {
            if (var1.statusCode() != 200) {
               return new SkinB.I_b(null, false, Lang.a("Mojang API error (%s).", var1.statusCode()));
            }

            String var2 = JsonParser.parseString(new String((byte[])var1.body(), StandardCharsets.UTF_8)).getAsJsonObject().get("id").getAsString();
            HttpResponse var3 = b("https://sessionserver.mojang.com/session/minecraft/profile/" + var2);
            if (var3.statusCode() != 200) {
               return new SkinB.I_b(null, false, Lang.a("Mojang API error (%s).", var3.statusCode()));
            }

            JsonObject var4 = JsonParser.parseString(new String((byte[])var3.body(), StandardCharsets.UTF_8)).getAsJsonObject();
            String var5 = null;
            boolean var6 = false;

            for (JsonElement var8 : var4.getAsJsonArray("properties")) {
               JsonObject var9 = var8.getAsJsonObject();
               if ("textures".equals(var9.get("name").getAsString())) {
                  JsonObject var10 = JsonParser.parseString(new String(Base64.getDecoder().decode(var9.get("value").getAsString()), StandardCharsets.UTF_8))
                     .getAsJsonObject()
                     .getAsJsonObject("textures");
                  if (var10 != null && var10.has("SKIN")) {
                     JsonObject var11 = var10.getAsJsonObject("SKIN");
                     var5 = var11.get("url").getAsString();
                     var6 = var11.has("metadata")
                        && var11.getAsJsonObject("metadata").has("model")
                        && "slim".equals(var11.getAsJsonObject("metadata").get("model").getAsString());
                  }
               }
            }

            if (var5 == null) {
               return new SkinB.I_b(null, false, Lang.a("\"%s\" uses a default skin.", var0));
            }

            if (var5.startsWith("http://textures.minecraft.net/")) {
               var5 = "https://" + var5.substring(7);
            }

            HttpResponse var13 = b(var5);
            return var13.statusCode() != 200 ? new SkinB.I_b(null, false, Lang.a("Mojang API error (%s).", var13.statusCode())) : a((byte[])var13.body(), var6);
         } else {
            return new SkinB.I_b(null, false, Lang.a("No Minecraft account is called \"%s\".", var0));
         }
      } catch (Exception var12) {
         f_a.warn("Skin download for {} failed: {}", var0, var12.toString());
         return new SkinB.I_b(null, false, Lang.a("Could not reach the Mojang API."));
      }
   }

   private static SkinB.I_b a(byte[] var0, boolean var1) {
      try (ByteArrayInputStream var2 = new ByteArrayInputStream(var0)) {
         NativeImage var3 = NativeImage.read(var2);

         SkinB.I_b var16;
         label113: {
            SkinB.I_b var6;
            try {
               int var4 = var3.getWidth();
               int var5 = var3.getHeight();
               if (var4 == 64 && (var5 == 64 || var5 == 32)) {
                  int[] var14 = new int[64 * var5];

                  for (int var7 = 0; var7 < var5; var7++) {
                     for (int var8 = 0; var8 < 64; var8++) {
                        var14[var7 * 64 + var8] = var3.getPixel(var8, var7);
                     }
                  }

                  int[] var15 = var5 == 32 ? SkinA.a(var14) : var14;
                  SkinA.b(var15);
                  var16 = new SkinB.I_b(var15, var1, null);
                  break label113;
               }

               var6 = new SkinB.I_b(null, false, Lang.a("A skin must be 64x64 or 64x32 pixels (this one is %sx%s).", var4, var5));
            } catch (Throwable var11) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var10) {
                     var11.addSuppressed(var10);
                  }
               }

               throw var11;
            }

            if (var3 != null) {
               var3.close();
            }

            return var6;
         }

         if (var3 != null) {
            var3.close();
         }

         return var16;
      } catch (Exception var13) {
         return new SkinB.I_b(null, false, Lang.a("That file is not a valid PNG skin."));
      }
   }

   private static void a(Path var0, int[] var1) throws Exception {
      Files.createDirectories(var0.getParent());
      Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
      NativeImage var3 = new NativeImage(64, 64, false);

      try {
         for (int var4 = 0; var4 < 64; var4++) {
            for (int var5 = 0; var5 < 64; var5++) {
               var3.setPixel(var5, var4, var1[var4 * 64 + var5]);
            }
         }

         var3.writeToFile(var2);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      ServerUtil.a(var2, var0);
   }

   public interface I_a {
      void done(SkinB.I_b var1);
   }

   public record I_b(int[] a, boolean b, String c) {
   }
}
