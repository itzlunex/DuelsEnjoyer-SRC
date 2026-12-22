package com.duelsenjoyer.client.util.pack;

import java.io.ByteArrayOutputStream;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public final class PackB {
   private static final byte[] f_a = new byte[]{68, 69, 80, 49};
   private static final long f_b = 4932960483319049834L;

   private PackB() {
   }

   public static byte[] a(byte[] var0) {
      byte[] var1 = e(var0);
      CRC32 var2 = new CRC32();
      var2.update(var0);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(var1.length + 24);
      var3.writeBytes(f_a);
      a(var3, 1);
      a(var3, var0.length);
      a(var3, var2.getValue());
      byte[] var4 = d(var1);
      var3.writeBytes(var4);
      return var3.toByteArray();
   }

   public static byte[] b(byte[] var0) {
      try {
         if (var0 != null && var0.length >= 20) {
            for (int var1 = 0; var1 < f_a.length; var1++) {
               if (var0[var1] != f_a[var1]) {
                  return null;
               }
            }

            int var11 = 4;
            int var2 = b(var0, var11);
            var11 += 4;
            int var3 = b(var0, var11);
            var11 += 4;
            long var4 = c(var0, var11);
            var11 += 8;
            if (var2 == 1 && var3 >= 0 && var3 <= 134217728) {
               byte[] var6 = new byte[var0.length - var11];
               System.arraycopy(var0, var11, var6, 0, var6.length);
               byte[] var7 = d(var6);
               byte[] var8 = a(var7, var3);
               CRC32 var9 = new CRC32();
               var9.update(var8);
               return var9.getValue() == var4 ? var8 : null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } catch (Throwable var10) {
         return null;
      }
   }

   public static boolean c(byte[] var0) {
      if (var0 != null && var0.length >= f_a.length) {
         for (int var1 = 0; var1 < f_a.length; var1++) {
            if (var0[var1] != f_a[var1]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static byte[] d(byte[] var0) {
      byte[] var1 = new byte[var0.length];
      long var2 = 4932960483319049834L;

      for (int var4 = 0; var4 < var0.length; var4++) {
         long var5 = var2 ^ var2 << 13;
         long var6 = var5 ^ var5 >>> 7;
         var2 = var6 ^ var6 << 17;
         var1[var4] = (byte)(var0[var4] ^ (byte)(var2 >>> (var4 & 7) * 8) ^ (byte)(var4 * 31));
      }

      return var1;
   }

   private static byte[] e(byte[] var0) {
      Deflater var1 = new Deflater(9);
      var1.setInput(var0);
      var1.finish();
      ByteArrayOutputStream var2 = new ByteArrayOutputStream(Math.max(64, var0.length / 2));
      byte[] var3 = new byte[8192];

      while (!var1.finished()) {
         int var4 = var1.deflate(var3);
         var2.write(var3, 0, var4);
      }

      var1.end();
      return var2.toByteArray();
   }

   private static byte[] a(byte[] var0, int var1) throws DataFormatException {
      Inflater var2 = new Inflater();
      var2.setInput(var0);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(Math.max(64, var1));
      byte[] var4 = new byte[8192];

      while (!var2.finished()) {
         int var5 = var2.inflate(var4);
         if (var5 == 0 && (var2.needsInput() || var2.needsDictionary())) {
            break;
         }

         var3.write(var4, 0, var5);
         if (var3.size() > var1) {
            var2.end();
            throw new DataFormatException("payload larger than declared");
         }
      }

      var2.end();
      return var3.toByteArray();
   }

   private static void a(ByteArrayOutputStream var0, int var1) {
      var0.write(var1 & 0xFF);
      var0.write(var1 >>> 8 & 0xFF);
      var0.write(var1 >>> 16 & 0xFF);
      var0.write(var1 >>> 24 & 0xFF);
   }

   private static void a(ByteArrayOutputStream var0, long var1) {
      for (int var3 = 0; var3 < 8; var3++) {
         var0.write((int)(var1 >>> var3 * 8 & 255L));
      }
   }

   private static int b(byte[] var0, int var1) {
      return var0[var1] & 0xFF | (var0[var1 + 1] & 0xFF) << 8 | (var0[var1 + 2] & 0xFF) << 16 | (var0[var1 + 3] & 0xFF) << 24;
   }

   private static long c(byte[] var0, int var1) {
      long var2 = 0L;

      for (int var4 = 0; var4 < 8; var4++) {
         var2 |= (long)(var0[var1 + var4] & 0xFF) << var4 * 8;
      }

      return var2;
   }
}
