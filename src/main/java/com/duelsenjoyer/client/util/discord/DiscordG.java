package com.duelsenjoyer.client.util.discord;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;

public final class DiscordG {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;
   public static final int f_e = 4;
   public static final int f_f = 8388608;
   public final int f_g;
   public final String f_h;

   public DiscordG(int var1, String var2) {
      this.f_g = var1;
      this.f_h = var2 == null ? "" : var2;
   }

   public static byte[] a(int var0, String var1) {
      byte[] var2 = (var1 == null ? "" : var1).getBytes(StandardCharsets.UTF_8);
      byte[] var3 = new byte[8 + var2.length];
      a(var3, 0, var0);
      a(var3, 4, var2.length);
      System.arraycopy(var2, 0, var3, 8, var2.length);
      return var3;
   }

   static void a(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)var2;
      var0[var1 + 1] = (byte)(var2 >>> 8);
      var0[var1 + 2] = (byte)(var2 >>> 16);
      var0[var1 + 3] = (byte)(var2 >>> 24);
   }

   static int a(byte[] var0, int var1) {
      return var0[var1] & 0xFF | (var0[var1 + 1] & 0xFF) << 8 | (var0[var1 + 2] & 0xFF) << 16 | (var0[var1 + 3] & 0xFF) << 24;
   }

   @Override
   public String toString() {
      return "op" + this.f_g + " " + this.f_h;
   }

   public static final class I_a {
      private byte[] f_a = new byte[4096];
      private int f_b;
      private final ArrayDeque<DiscordG> f_c = new ArrayDeque<>();

      public void a(byte[] var1, int var2, int var3) throws IOException {
         if (var3 > 0) {
            if (this.f_b + var3 > this.f_a.length) {
               int var4 = this.f_a.length;

               while (var4 < this.f_b + var3) {
                  var4 *= 2;
               }

               byte[] var5 = new byte[var4];
               System.arraycopy(this.f_a, 0, var5, 0, this.f_b);
               this.f_a = var5;
            }

            System.arraycopy(var1, var2, this.f_a, this.f_b, var3);
            this.f_b += var3;
            this.c();
         }
      }

      private void c() throws IOException {
         int var1 = 0;

         while (this.f_b - var1 >= 8) {
            int var2 = DiscordG.a(this.f_a, var1);
            int var3 = DiscordG.a(this.f_a, var1 + 4);
            if (var3 < 0 || var3 > 8388608 || var2 < 0 || var2 > 16) {
               throw new IOException("Bad IPC frame header (op " + var2 + ", length " + var3 + ")");
            }

            if (this.f_b - var1 - 8 < var3) {
               break;
            }

            this.f_c.add(new DiscordG(var2, new String(this.f_a, var1 + 8, var3, StandardCharsets.UTF_8)));
            var1 += 8 + var3;
         }

         if (var1 > 0) {
            System.arraycopy(this.f_a, var1, this.f_a, 0, this.f_b - var1);
            this.f_b -= var1;
         }
      }

      public DiscordG a() {
         return this.f_c.poll();
      }

      public void b() {
         this.f_b = 0;
         this.f_c.clear();
      }
   }
}
