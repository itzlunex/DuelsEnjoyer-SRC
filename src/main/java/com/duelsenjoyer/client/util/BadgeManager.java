package com.duelsenjoyer.client.util;

import com.duelsenjoyer.client.module.render.StreamerMode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;

public final class BadgeManager {
   public static final int f_a = -5214977;
   public static final int f_b = -36952;
   public static final int f_c = -16051;
   private static final long f_d = 1209600000L;
   private static final Style f_e = Style.EMPTY.withFont(new Resource(Identifier.fromNamespaceAndPath("duelsenjoyer", "badge"))).withColor(16777215);
   private static final String f_f = "\ue000";
   private static final String f_g = "\ue001";
   private static volatile Map<String, Boolean> f_h = Map.of();
   private static final Map<String, String> f_i = new ConcurrentHashMap<>();
   private static volatile Boolean f_j;
   private static volatile boolean f_k;
   private static volatile String f_l;
   private static volatile boolean f_m;
   private static long f_n;
   private static boolean f_o;

   private BadgeManager() {
   }

   public static boolean a() {
      return true;
   }

   public static boolean b() {
      return f_k;
   }

   public static String c() {
      return f_l;
   }

   public static boolean d() {
      return f_m;
   }

   public static void e() {
      f_n = Math.min(f_n, System.currentTimeMillis() + 500L);
   }

   public static void f() {
      long var0 = System.currentTimeMillis();
      if (!f_o && var0 >= f_n && com.duelsenjoyer.client.license.LicenseManager.a()) {
         com.duelsenjoyer.client.module.social.Badges var2 = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.social.Badges.class);
         boolean var3 = var2 != null && var2.isActive();
         f_n = var0 + (var3 ? 60000L : 600000L);
         f_o = true;
         String var4 = var3 && var2.a() ? Minecraft.getInstance().getUser().getName() : null;
         com.duelsenjoyer.client.util.hub.HubA.d(var4).whenComplete((var0x, var1) -> {
            boolean var2x = var1 == null && var0x != null;
            if (var2x) {
               try {
                  a(var0x);
               } catch (RuntimeException var4x) {
                  var2x = false;
               }
            }

            if (!var2x) {
               f_m = false;
            }

            boolean var3x = var2x;
            Minecraft.getInstance().execute(() -> {
               f_o = false;
               if (var3x && !a()) {
                  com.duelsenjoyer.client.module.theme.Theme var1x = com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class);
                  if (var1x != null) {
                     var1x.b();
                  }
               }
            });
         });
      }
   }

   private static void a(JsonObject var0) {
      HashMap var1 = new HashMap();
      if (var0.has("badges") && var0.get("badges").isJsonObject()) {
         for (Entry var3 : var0.getAsJsonObject("badges").entrySet()) {
            var1.put((String)var3.getKey(), ((JsonElement)var3.getValue()).getAsInt() == 1);
         }
      }

      f_h = var1;
      f_k = var0.has("linked") && var0.get("linked").getAsBoolean();
      f_l = var0.has("code") && !var0.get("code").isJsonNull() ? var0.get("code").getAsString() : null;
      boolean var4 = var0.has("media") && var0.get("media").getAsBoolean();
      f_j = var4;
      f_m = true;
      a(var4);
   }

   public static int a(String var0) {
      Map var1 = f_h;
      if (!var1.isEmpty() && var0 != null && com.duelsenjoyer.client.module.social.Badges.b()) {
         if (f_i.size() > 4096) {
            f_i.clear();
         }

         Boolean var2 = (Boolean)var1.get(f_i.computeIfAbsent(var0, var0x -> b("badge:" + var0x.toLowerCase(Locale.ROOT)).substring(0, 20)));
         return var2 == null ? 0 : (var2 ? 2 : 1);
      } else {
         return 0;
      }
   }

   public static MutableComponent a(int var0) {
      return Component.literal(var0 == 2 ? "\ue001" : "\ue000").setStyle(f_e);
   }

   public static Component a(Component var0, String var1) {
      int var2 = var0 == null ? 0 : a(var1);
      if (var2 == 0) {
         return var0;
      } else {
         MutableComponent var3 = Component.empty().append(a(var2)).append(" ");
         boolean var4 = var1.equalsIgnoreCase(Minecraft.getInstance().getUser().getName()) && StreamerMode.a();
         if (var2 != 1 && !var4 && com.duelsenjoyer.client.module.social.Badges.c()) {
            var0.visit((var2x, var3x) -> {
               int var4x = var3x.indexOf(var1);
               if (var4x < 0) {
                  var3.append(Component.literal(var3x).setStyle(var2x));
               } else {
                  var3.append(Component.literal(var3x.substring(0, var4x)).setStyle(var2x));

                  for (int var5 = 0; var5 < var1.length(); var5++) {
                     var3.append(Component.literal(var1.substring(var5, var5 + 1)).setStyle(var2x.withColor(a(var5 * 0.075F) & 16777215)));
                  }

                  var3.append(Component.literal(var3x.substring(var4x + var1.length())).setStyle(var2x));
               }

               return Optional.empty();
            }, Style.EMPTY);
            return var3;
         } else {
            return var3.append(var0);
         }
      }
   }

   public static int a(float var0) {
      double var1 = var0 - System.currentTimeMillis() % 3600L / 3600.0;
      var1 = (var1 - Math.floor(var1)) * 4.0;
      int var3 = var1 < 1.0
         ? com.duelsenjoyer.client.theme.ThemeManager.a(-5214977, -36952, (float)var1)
         : (
            var1 < 2.0
               ? com.duelsenjoyer.client.theme.ThemeManager.a(-36952, -16051, (float)var1 - 1.0F)
               : (
                  var1 < 3.0
                     ? com.duelsenjoyer.client.theme.ThemeManager.a(-16051, -36952, (float)var1 - 2.0F)
                     : com.duelsenjoyer.client.theme.ThemeManager.a(-36952, -5214977, (float)var1 - 3.0F)
               )
         );
      return 0xFF000000 | var3;
   }

   private static Path g() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("media.dat");
   }

   private static boolean h() {
      try {
         String[] var0 = Files.readString(g(), StandardCharsets.UTF_8).trim().split(":");
         long var1 = Long.parseLong(var0[0]);
         long var3 = System.currentTimeMillis();
         return var1 > var3 && var1 <= var3 + 1209600000L && var0[1].equals(a(var1));
      } catch (Exception var5) {
         return false;
      }
   }

   private static void a(boolean var0) {
      try {
         if (var0) {
            long var1 = System.currentTimeMillis() + 1209600000L;
            Files.createDirectories(g().getParent());
            Files.writeString(g(), var1 + ":" + a(var1), StandardCharsets.UTF_8);
         } else {
            Files.deleteIfExists(g());
         }
      } catch (Exception var3) {
      }
   }

   private static String a(long var0) {
      return b("media|" + com.duelsenjoyer.client.license.LicenseManager.g() + "|" + var0);
   }

   private static String b(String var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }
}
