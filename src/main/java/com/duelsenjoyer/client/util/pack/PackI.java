package com.duelsenjoyer.client.util.pack;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.Resource;

public final class PackI {
   private static final Map<String, Boolean> f_a = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> f_b = new ConcurrentHashMap<>();

   private PackI() {
   }

   private static InputStream a(Identifier var0) {
      Minecraft var1 = Minecraft.getInstance();

      try {
         IoSupplier var2 = var1.getVanillaPackResources().fullResources().getResource(PackType.CLIENT_RESOURCES, var0);
         if (var2 != null) {
            return (InputStream)var2.get();
         }
      } catch (Throwable var4) {
      }

      try {
         if (var1.getResourceManager() != null) {
            Optional var5 = var1.getResourceManager().getResource(var0);
            if (var5.isPresent()) {
               return ((Resource)var5.get()).open();
            }
         }
      } catch (Throwable var3) {
      }

      return null;
   }

   private static Identifier a(String var0, String var1, String var2) {
      return Identifier.fromNamespaceAndPath("minecraft", "textures/" + var0 + "/" + var1 + var2);
   }

   public static PackI.I_a a(String var0, String var1) {
      try (InputStream var2 = a(a(var0, var1, ".png"))) {
         if (var2 == null) {
            return null;
         }

         NativeImage var3 = NativeImage.read(var2);

         Object var15;
         label136: {
            PackI.I_a var16;
            try {
               int var4 = var3.getWidth();
               int var5 = var3.getHeight();
               if (var4 <= 0 || var5 <= 0 || var4 > 64 || (long)var4 * var5 > 262144L) {
                  var15 = null;
                  break label136;
               }

               int[] var6 = new int[var4 * var5];

               for (int var7 = 0; var7 < var5; var7++) {
                  for (int var8 = 0; var8 < var4; var8++) {
                     var6[var7 * var4 + var8] = var3.getPixel(var8, var7);
                  }
               }

               var16 = new PackI.I_a(var6, var4, var5);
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

            return var16;
         }

         if (var3 != null) {
            var3.close();
         }

         return (PackI.I_a)var15;
      } catch (Throwable var13) {
         return null;
      }
   }

   public static boolean b(String var0, String var1) {
      return f_a.computeIfAbsent(var0 + "/" + var1, var2 -> {
         try (InputStream var3 = a(a(var0, var1, ".png"))) {
            return var3 != null;
         } catch (Throwable var8) {
            return false;
         }
      });
   }

   public static int a(String var0, String var1, int var2) {
      try (InputStream var3 = a(a(var0, var1, ".png.mcmeta"))) {
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = JsonParser.parseString(new String(var3.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
         JsonObject var5 = var4.getAsJsonObject("animation");
         return var5 != null && var5.has("frametime") ? Math.max(1, var5.get("frametime").getAsInt()) : 1;
      } catch (Throwable var9) {
         return var2;
      }
   }

   public static boolean a(String var0) {
      return f_b.computeIfAbsent(var0, PackI::b);
   }

   private static boolean b(String var0) {
      try (InputStream var1 = a(Identifier.fromNamespaceAndPath("minecraft", "items/" + var0 + ".json"))) {
         if (var1 == null) {
            return false;
         } else {
            JsonObject var2 = JsonParser.parseString(new String(var1.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
            JsonObject var3 = var2.getAsJsonObject("model");
            if (var3 != null && !var3.has("tints") && var3.has("model") && var3.has("type")) {
               String var11 = var3.get("type").getAsString();
               String var5 = var3.get("model").getAsString();
               return ("minecraft:model".equals(var11) || "model".equals(var11))
                  && ("minecraft:item/" + var0).equals(var5.contains(":") ? var5 : "minecraft:" + var5);
            } else {
               return false;
            }
         }
      } catch (Throwable var9) {
         return false;
      }
   }

   public static final class I_a {
      public final int[] f_a;
      public final int f_b;
      public final int f_c;

      I_a(int[] var1, int var2, int var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }
   }
}
