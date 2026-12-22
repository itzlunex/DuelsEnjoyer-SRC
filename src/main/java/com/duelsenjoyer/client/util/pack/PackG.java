package com.duelsenjoyer.client.util.pack;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public final class PackG {
   private PackG() {
   }

   public static byte[] a(PackD var0, int var1) {
      return a(var0, var1, var0x -> false);
   }

   public static byte[] a(PackD var0, int var1, Predicate<String> var2) {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(65536);

      try (ZipOutputStream var4 = new ZipOutputStream(var3)) {
         var4.setLevel(9);
         a(var4, "pack.mcmeta", b(var0, var1).getBytes(StandardCharsets.UTF_8));

         for (PackD.I_a var6 : var0.f_e) {
            if (var6.f_f != null && var6.f_c > 0 && var6.f_d > 0 && var6.f_f.length >= var6.f_c * var6.a()) {
               String var7 = "assets/minecraft/textures/" + var6.f_a + "/" + var6.f_b;
               boolean var8 = var6.f_g && var6.f_e > 1;
               a(var4, var7 + ".png", PackH.a(var6.f_f, var6.f_c, var8 ? var6.a() : var6.f_d));
               if (var8) {
                  a(var4, var7 + ".png.mcmeta", a(var6).getBytes(StandardCharsets.UTF_8));
               }

               if ("item".equals(var6.f_a) && Math.abs(var6.f_j - 1.0) > 1.0E-4 && var2.test(var6.f_b)) {
                  a(var4, var6);
               }
            }
         }
      } catch (IOException var11) {
         throw new RuntimeException("zip build failed", var11);
      }

      return var3.toByteArray();
   }

   private static void a(ZipOutputStream var0, PackD.I_a var1) throws IOException {
      String var2 = a(Math.max(0.05, Math.min(4.0, var1.f_j)));
      String var3 = "{\n  \"parent\": \"minecraft:item/"
         + var1.f_b
         + "\",\n  \"display\": {\n    \"gui\": {\n      \"scale\": [ "
         + var2
         + ", "
         + var2
         + ", "
         + var2
         + " ]\n    }\n  }\n}\n";
      a(var0, "assets/minecraft/models/item/duelsenjoyer_gui/" + var1.f_b + ".json", var3.getBytes(StandardCharsets.UTF_8));
      String var4 = "{\n  \"model\": {\n    \"type\": \"minecraft:model\",\n    \"model\": \"minecraft:item/duelsenjoyer_gui/" + var1.f_b + "\"\n  }\n}\n";
      a(var0, "assets/minecraft/items/" + var1.f_b + ".json", var4.getBytes(StandardCharsets.UTF_8));
   }

   private static String b(PackD var0, int var1) {
      String var2 = var0.f_d != null && !var0.f_d.isBlank() ? var0.f_d : var0.f_c + " · DuelsEnjoyer";
      return "{\n  \"pack\": {\n    \"pack_format\": "
         + var1
         + ",\n    \"min_format\": "
         + var1
         + ",\n    \"max_format\": "
         + var1
         + ",\n    \"description\": \""
         + a(var2)
         + "\"\n  }\n}\n";
   }

   private static String a(PackD.I_a var0) {
      return "{\n  \"animation\": {\n    \"frametime\": " + Math.max(1, var0.f_h) + ",\n    \"interpolate\": " + var0.f_i + "\n  }\n}\n";
   }

   private static String a(double var0) {
      return var0 == Math.rint(var0) ? Integer.toString((int)var0) : String.format(Locale.ROOT, "%.3f", var0);
   }

   private static String a(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length() + 8);

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         switch (var3) {
            case '\t':
               var1.append("\\t");
               break;
            case '\n':
               var1.append("\\n");
               break;
            case '\r':
               var1.append("\\r");
               break;
            case '"':
               var1.append("\\\"");
               break;
            case '\\':
               var1.append("\\\\");
               break;
            default:
               if (var3 < ' ') {
                  var1.append(String.format("\\u%04x", Integer.valueOf(var3)));
               } else {
                  var1.append(var3);
               }
         }
      }

      return var1.toString();
   }

   private static void a(ZipOutputStream var0, String var1, byte[] var2) throws IOException {
      ZipEntry var3 = new ZipEntry(var1);
      var0.putNextEntry(var3);
      var0.write(var2);
      var0.closeEntry();
   }
}
