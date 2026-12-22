package com.duelsenjoyer.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Lang {
   private static volatile Lang.I_a f_a = Lang.I_a.English;
   private static final Pattern f_b = Pattern.compile("\\d+");
   private static final int f_c = 2048;
   private static final Map<String, String>[] f_d = new Map[Lang.I_a.values().length];
   private static final Map<String, String> f_e = new ConcurrentHashMap<>();

   private Lang() {
   }

   public static Lang.I_a a() {
      return f_a;
   }

   public static void a(Lang.I_a var0) {
      if (var0 != null && var0 != f_a) {
         f_a = var0;
         f_e.clear();
      }
   }

   public static void b() {
      Lang.I_a[] var0 = Lang.I_a.values();
      a(var0[(f_a.ordinal() + 1) % var0.length]);
   }

   public static String a(String var0) {
      Lang.I_a var1 = f_a;
      if (var1 != Lang.I_a.English && var0 != null) {
         Map var2 = b(var1);
         String var3 = (String)var2.get(var0);
         if (var3 != null) {
            return var3;
         }

         String var4 = f_e.get(var0);
         if (var4 != null) {
            return var4;
         }

         Matcher var5 = f_b.matcher(var0);
         String var6;
         if (!var5.find()) {
            var6 = var0;
         } else {
            String var7 = (String)var2.get(var5.replaceFirst("#"));
            var6 = var7 == null ? var0 : var7.replace("#", var5.group());
         }

         if (var1 != f_a) {
            return var6;
         }

         if (f_e.size() >= 2048) {
            f_e.clear();
         }

         f_e.put(var0, var6);
         return var6;
      } else {
         return var0;
      }
   }

   public static String a(String var0, Object... var1) {
      String var2 = a(var0);

      try {
         return String.format(var2, var1);
      } catch (IllegalFormatException var4) {
         return var2 == var0 ? var0 : String.format(var0, var1);
      }
   }

   private static Map<String, String> b(Lang.I_a var0) {
      Map<String, String> var1 = f_d[var0.ordinal()];
      if (var1 != null) {
         return var1;
      }

      var1 = new HashMap<>();
      String var2 = "/assets/duelsenjoyer/lang/" + var0.code.toLowerCase(Locale.ROOT) + ".tsv";

      try (InputStream var3 = Lang.class.getResourceAsStream(var2)) {
         if (var3 != null) {
            BufferedReader var4 = new BufferedReader(new InputStreamReader(var3, StandardCharsets.UTF_8));

            String var5;
            while ((var5 = var4.readLine()) != null) {
               int var6 = var5.indexOf(9);
               if (var6 > 0 && !var5.startsWith("#")) {
                  var1.put(var5.substring(0, var6), var5.substring(var6 + 1));
               }
            }
         }
      } catch (IOException var9) {
         DuelsenjoyerClient.LOG.warn("Could not read the {} translation", var0.label, var9);
      }

      f_d[var0.ordinal()] = var1;
      return var1;
   }

   public enum I_a {
      English("EN", "English"),
      Deutsch("DE", "Deutsch"),
      Russian("RU", "Русский"),
      Spanish("ES", "Español"),
      French("FR", "Français"),
      Italian("IT", "Italiano"),
      Portuguese("PT", "Português"),
      Polish("PL", "Polski");

      public final String code;
      public final String label;

      I_a(String var3, String var4) {
         this.code = var3;
         this.label = var4;
      }

      @Override
      public String toString() {
         return this.label;
      }
   }
}
