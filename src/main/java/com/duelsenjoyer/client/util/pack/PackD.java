package com.duelsenjoyer.client.util.pack;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PackD {
   public static final int f_a = 64;
   public String f_b;
   public String f_c;
   public String f_d = "";
   public final List<PackD.I_a> f_e = new ArrayList<>();

   public PackD() {
   }

   public PackD(String var1, String var2) {
      this.f_b = var1;
      this.f_c = var2;
   }

   public PackD.I_a a(String var1, String var2) {
      for (PackD.I_a var4 : this.f_e) {
         if (var4.f_a.equals(var1) && var4.f_b.equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   public void a(PackD.I_a var1) {
      this.f_e.remove(var1);
   }

   public static String a(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toLowerCase(Locale.ROOT).toCharArray()) {
         if ((var5 < 'a' || var5 > 'z') && (var5 < '0' || var5 > '9')) {
            if ((var5 == ' ' || var5 == '-' || var5 == '_') && var1.length() > 0 && var1.charAt(var1.length() - 1) != '_') {
               var1.append('_');
            }
         } else {
            var1.append(var5);
         }
      }

      while (var1.length() > 0 && var1.charAt(var1.length() - 1) == '_') {
         var1.setLength(var1.length() - 1);
      }

      String var6 = var1.toString();
      return var6.isEmpty() ? "pack" : (var6.length() > 40 ? var6.substring(0, 40) : var6);
   }

   public static final class I_a {
      public String f_a;
      public String f_b;
      public int f_c = 16;
      public int f_d = 16;
      public int f_e = 1;
      public int[] f_f;
      public boolean f_g;
      public int f_h = 4;
      public boolean f_i;
      public double f_j = 1.0;
      public transient boolean f_k;
      public transient boolean f_l;
      public transient int f_m;

      public int a() {
         return this.f_d * Math.max(1, this.f_e);
      }

      public void b() {
         this.f_k = true;
         this.f_l = false;
         this.f_m++;
      }

      public int a(int var1, int var2) {
         int var3 = var2 * this.f_c + var1;
         return this.f_f != null && var1 >= 0 && var2 >= 0 && var1 < this.f_c && var2 < this.a() && var3 < this.f_f.length ? this.f_f[var3] : 0;
      }

      public void a(int var1, int var2, int var3) {
         int var4 = var2 * this.f_c + var1;
         if (this.f_f != null && var1 >= 0 && var2 >= 0 && var1 < this.f_c && var2 < this.a() && var4 < this.f_f.length) {
            this.f_f[var4] = var3;
         }
      }

      public void b(int var1, int var2) {
         int var3 = Math.max(1, this.f_e);
         int[] var4 = new int[var1 * var2 * var3];

         for (int var5 = 0; var5 < var3; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
               for (int var7 = 0; var7 < var1; var7++) {
                  int var8 = var7 * this.f_c / var1;
                  int var9 = var6 * this.f_d / var2;
                  var4[(var5 * var2 + var6) * var1 + var7] = this.a(var8, var5 * this.f_d + var9);
               }
            }
         }

         this.f_c = var1;
         this.f_d = var2;
         this.f_f = var4;
         this.b();
      }

      public void a(int var1) {
         var1 = Math.max(1, Math.min(64, var1));
         if (this.f_f == null) {
            this.f_f = new int[this.f_c * this.f_d * Math.max(1, this.f_e)];
         }

         if (var1 != this.f_e) {
            int var2 = this.f_c * this.f_d;
            int[] var3 = new int[var2 * var1];

            for (int var4 = 0; var4 < var1; var4++) {
               byte var5 = (byte)(var4 < this.f_e ? var4 : 0);
               System.arraycopy(this.f_f, var5 * var2, var3, var4 * var2, var2);
            }

            this.f_e = var1;
            this.f_f = var3;
            this.f_g = var1 > 1;
            this.b();
         }
      }

      public int b(int var1) {
         if (this.f_e < 64 && var1 >= 0 && var1 < this.f_e) {
            int var2 = this.f_c * this.f_d;
            int[] var3 = new int[var2 * (this.f_e + 1)];
            System.arraycopy(this.f_f, 0, var3, 0, (var1 + 1) * var2);
            System.arraycopy(this.f_f, var1 * var2, var3, (var1 + 1) * var2, var2);
            System.arraycopy(this.f_f, (var1 + 1) * var2, var3, (var1 + 2) * var2, (this.f_e - var1 - 1) * var2);
            this.f_f = var3;
            this.f_e++;
            this.f_g = true;
            this.b();
            return var1 + 1;
         } else {
            return -1;
         }
      }

      public void c(int var1) {
         if (this.f_e > 1 && var1 >= 0 && var1 < this.f_e) {
            int var2 = this.f_c * this.f_d;
            int[] var3 = new int[var2 * (this.f_e - 1)];
            System.arraycopy(this.f_f, 0, var3, 0, var1 * var2);
            System.arraycopy(this.f_f, (var1 + 1) * var2, var3, var1 * var2, (this.f_e - var1 - 1) * var2);
            this.f_f = var3;
            this.f_e--;
            if (this.f_e < 2) {
               this.f_g = false;
            }

            this.b();
         }
      }

      public void c(int var1, int var2) {
         if (var1 != var2 && var1 >= 0 && var2 >= 0 && var1 < this.f_e && var2 < this.f_e) {
            int var3 = this.f_c * this.f_d;
            int[] var4 = new int[var3];
            System.arraycopy(this.f_f, var1 * var3, var4, 0, var3);
            System.arraycopy(this.f_f, var2 * var3, this.f_f, var1 * var3, var3);
            System.arraycopy(var4, 0, this.f_f, var2 * var3, var3);
            this.b();
         }
      }

      public String c() {
         return this.f_a + "/" + this.f_b;
      }
   }
}
