package com.duelsenjoyer.client.license;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Base64.Encoder;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class LicenseKeyCodec {
   public static final String f_a = "DUE";
   public static final char f_b = '.';
   public static final int f_c = 32;

   private LicenseKeyCodec() {
   }

   public static String a(String var0, long var1, String var3) {
      String var4 = var3 == null ? "" : var3.replace(':', ' ').replace('\r', ' ').replace('\n', ' ');
      String var5 = var0 + ":" + var1 + ":" + var4;
      Encoder var6 = Base64.getUrlEncoder().withoutPadding();
      return "DUE." + var6.encodeToString(var5.getBytes(StandardCharsets.UTF_8)) + "." + var6.encodeToString(c(var5));
   }

   public static LicenseKeyCodec.I_c a(String var0, String var1) {
      return a(var0, var1, System.currentTimeMillis() / 1000L);
   }

   public static LicenseKeyCodec.I_c a(String var0, String var1, long var2) {
      if (var0 != null && var1 != null) {
         String var4 = var0.trim().replaceAll("\\s", "");
         List<LicenseKeyCodec.I_a> var5 = a(var4);
         if (var5.isEmpty()) {
            return LicenseKeyCodec.I_c.MALFORMED;
         }

         String var6 = var1.trim();

         for (LicenseKeyCodec.I_a var8 : var5) {
            int var9 = MessageDigest.isEqual(c(var8.a), var8.b) ? 1 : 0;
            if (var9 != 0) {
               LicenseKeyCodec.I_b var10 = b(var8.a);
               if (var10 == null) {
                  var9 = 4;
               } else if (!var10.a().equalsIgnoreCase(var6)) {
                  var9 = 2;
               } else if (var10.b() != 0L && var10.b() <= var2) {
                  var9 = 3;
               }

               switch (var9) {
                  case 1:
                     return LicenseKeyCodec.I_c.f_OK;
                  case 2:
                     return LicenseKeyCodec.I_c.WRONG_HWID;
                  case 3:
                     return LicenseKeyCodec.I_c.EXPIRED;
                  default:
                     return LicenseKeyCodec.I_c.MALFORMED;
               }
            }
         }

         return LicenseKeyCodec.I_c.BAD_SIGNATURE;
      } else {
         return LicenseKeyCodec.I_c.MALFORMED;
      }
   }

   public static LicenseKeyCodec.I_b b(String var0, String var1) {
      if (a(var0, var1) != LicenseKeyCodec.I_c.f_OK) {
         return null;
      }

      for (LicenseKeyCodec.I_a var3 : a(var0.trim().replaceAll("\\s", ""))) {
         if (MessageDigest.isEqual(c(var3.a), var3.b)) {
            return b(var3.a);
         }
      }

      return null;
   }

   private static List<LicenseKeyCodec.I_a> a(String var0) {
      ArrayList var1 = new ArrayList(4);
      String var2 = "DUE.";
      if (var0.startsWith(var2)) {
         String var6 = var0.substring(var2.length());
         int var7 = var6.indexOf(46);
         if (var7 > 0 && var7 < var6.length() - 1) {
            a(var1, var6.substring(0, var7), var6.substring(var7 + 1));
         }

         return var1;
      } else {
         String var3 = "DUE-";
         if (var0.startsWith(var3)) {
            String var4 = var0.substring(var3.length());

            for (int var5 = 0; var5 < var4.length(); var5++) {
               if (var4.charAt(var5) == '-') {
                  a(var1, var4.substring(0, var5), var4.substring(var5 + 1));
               }
            }
         }

         return var1;
      }
   }

   private static void a(List<LicenseKeyCodec.I_a> var0, String var1, String var2) {
      try {
         byte[] var3 = Base64.getUrlDecoder().decode(var2);
         if (var3.length != 32) {
            return;
         }

         String var4 = new String(Base64.getUrlDecoder().decode(var1), StandardCharsets.UTF_8);
         if (var4.indexOf(58) < 0) {
            return;
         }

         var0.add(new LicenseKeyCodec.I_a(var4, var3));
      } catch (IllegalArgumentException var5) {
      }
   }

   private static LicenseKeyCodec.I_b b(String var0) {
      String[] var1 = var0.split(":", 3);
      if (var1.length < 2) {
         return null;
      }

      try {
         long var2 = Long.parseLong(var1[1].trim());
         return var2 < 0L ? null : new LicenseKeyCodec.I_b(var1[0].trim(), var2, var1.length > 2 ? var1[2] : "");
      } catch (NumberFormatException var4) {
         return null;
      }
   }

   private static byte[] c(String var0) {
      try {
         String var1 = LicenseStrings.a(LicenseStrings.I_a.HMAC);
         Mac var2 = Mac.getInstance(var1);
         var2.init(new SecretKeySpec(LicenseStrings.a(), var1));
         return var2.doFinal(var0.getBytes(StandardCharsets.UTF_8));
      } catch (Exception var3) {
         throw new IllegalStateException("mac unavailable", var3);
      }
   }

   private record I_a(String a, byte[] b) {
   }

   public record I_b(String a, long b, String c) {
   }

   public enum I_c {
      f_OK,
      MALFORMED,
      BAD_SIGNATURE,
      WRONG_HWID,
      EXPIRED,
      REVOKED;
   }
}
