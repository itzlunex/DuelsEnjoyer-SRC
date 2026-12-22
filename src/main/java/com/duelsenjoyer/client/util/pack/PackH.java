package com.duelsenjoyer.client.util.pack;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

public final class PackH {
   private static final byte[] f_a = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};

   private PackH() {
   }

   public static byte[] a(int[] var0, int var1, int var2) {
      byte[] var3 = new byte[var2 * (1 + var1 * 4)];
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         var3[var4++] = 0;

         for (int var6 = 0; var6 < var1; var6++) {
            int var7 = var0[var5 * var1 + var6];
            var3[var4++] = (byte)(var7 >>> 16 & 0xFF);
            var3[var4++] = (byte)(var7 >>> 8 & 0xFF);
            var3[var4++] = (byte)(var7 & 0xFF);
            var3[var4++] = (byte)(var7 >>> 24 & 0xFF);
         }
      }

      byte[] var11 = a(var3);
      ByteArrayOutputStream var12 = new ByteArrayOutputStream(var11.length + 64);
      var12.writeBytes(f_a);
      ByteArrayOutputStream var13 = new ByteArrayOutputStream(13);
      a(var13, var1);
      a(var13, var2);
      var13.write(8);
      var13.write(6);
      var13.write(0);
      var13.write(0);
      var13.write(0);
      a(var12, "IHDR", var13.toByteArray());
      a(var12, "IDAT", var11);
      a(var12, "IEND", new byte[0]);
      return var12.toByteArray();
   }

   private static void a(ByteArrayOutputStream var0, String var1, byte[] var2) {
      a(var0, var2.length);
      byte[] var3 = var1.getBytes(StandardCharsets.US_ASCII);
      var0.writeBytes(var3);
      var0.writeBytes(var2);
      CRC32 var4 = new CRC32();
      var4.update(var3);
      var4.update(var2);
      a(var0, (int)var4.getValue());
   }

   private static byte[] a(byte[] var0) {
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

   private static void a(ByteArrayOutputStream var0, int var1) {
      var0.write(var1 >>> 24 & 0xFF);
      var0.write(var1 >>> 16 & 0xFF);
      var0.write(var1 >>> 8 & 0xFF);
      var0.write(var1 & 0xFF);
   }
}
