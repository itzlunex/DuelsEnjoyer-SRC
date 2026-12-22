package com.duelsenjoyer.client.license;

import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

final class LicenseStrings {
   private static final byte[] f_a = "x9Qn2$Lp7!vZ0&mB3#rT8^wE1*cJ5@dH".getBytes(StandardCharsets.UTF_8);

   private LicenseStrings() {
   }

   static String a(LicenseStrings.I_a var0) {
      byte[] var1;
      try {
         var1 = Base64.getDecoder().decode(var0.f_e);
      } catch (RuntimeException var4) {
         return "";
      }

      byte[] var2 = new byte[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = (byte)(var1[var3] ^ f_a[var3 % f_a.length]);
      }

      return new String(var2, StandardCharsets.UTF_8);
   }

   static byte[] a() {
      return a(LicenseStrings.I_a.SECRET).getBytes(StandardCharsets.UTF_8);
   }

   static boolean b() {
      try {
         String var0 = "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef";
         String var1 = LicenseKeyCodec.a(var0, 0L, "selftest");
         if (LicenseKeyCodec.a(var1, var0, 0L) != LicenseKeyCodec.I_c.f_OK) {
            return false;
         } else {
            int var2 = var1.lastIndexOf(46);
            if (var2 > 0 && var2 + 1 < var1.length()) {
               char var3 = var1.charAt(var2 + 1);
               String var4 = var1.substring(0, var2 + 1) + (var3 == 'A' ? 66 : 65) + var1.substring(var2 + 2);
               return LicenseKeyCodec.a(var4, var0, 0L) != LicenseKeyCodec.I_c.f_OK;
            } else {
               return false;
            }
         }
      } catch (Throwable var5) {
         return true;
      }
   }

   static boolean c() {
      try {
         List<String> var0 = ManagementFactory.getRuntimeMXBean().getInputArguments();
         String var1 = a(LicenseStrings.I_a.JDWP);
         String var2 = a(LicenseStrings.I_a.XDEBUG);
         String var3 = a(LicenseStrings.I_a.AGENTLIB);

         for (String var5 : var0) {
            if (var5 != null) {
               String var6 = var5.toLowerCase();
               if (var6.contains(var1) || var6.contains(var2.toLowerCase()) || var6.startsWith(var3) && var6.contains(var1)) {
                  return true;
               }
            }
         }
      } catch (Throwable var7) {
      }

      return false;
   }

   enum I_a {
      SECRET("O3EQIHVhYT1yDBIvVUoeJ11JHS1dLFooUFkXL0dtFy0bSzQaHxZ8QgE="),
      HMAC("MFQwDWFsDUICFw=="),
      SHA("K3EQQwAReg=="),
      SALT("HEw0AkFBIhpYWBMoHU4aK1cOBGUC"),
      DIR("HEw0AkFBIhpYWBMo"),
      LICFILE("FFAyC1xXKV5DWQI="),
      REG("Clw2"),
      QUERY("CUw0HEs="),
      REGPATH("MHIdI253AzZjdjcIdXogK1BRHSdXOAMZclgaOkEvAzoZSTkX"),
      f_V("V08="),
      MGUID("NVgyBltKKTdCSBI="),
      PUUID("V0ooHR1HIBFEUlk+XU9CK1cMAiZXOgImRXUWP1wk"),
      PROC("KGseLXd3Hz9lfj8edWg5C3VqNwY="),
      OSNAME("F0p/AFNJKQ=="),
      OSARCH("F0p/D0BHJA=="),
      OSVER("F0p/GFdWPxlYTw=="),
      JDWP("El0mHg=="),
      XDEBUG("VWE1C1BRKw=="),
      AGENTLIB("VVg2C1xQIBlV"),
      HUBJSON("EEwzQFhXIx4="),
      URLKEY("DUs9"),
      DEFURL("EE0lHggLY0EFFlhqHhZDcwkUQWcJcR8wUwUCOlw="),
      LICPATH("V1U4DVdKPxUYVxc2WUIMNlY="),
      STATUS("C00wGkdX"),
      EXPIRES("HUEhB0BBPzFD"),
      f_OK("F1I="),
      REVOKED("ClwnAVlBKA==");

      private final String f_e;

      I_a(String var3) {
         this.f_e = var3;
      }
   }
}
