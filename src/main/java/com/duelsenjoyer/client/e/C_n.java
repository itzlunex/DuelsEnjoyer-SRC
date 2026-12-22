package com.duelsenjoyer.client.e;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

public final class C_n extends C_o<C_n.I_b> {
   public final double f_a;
   public final double f_b;
   public final double f_c;
   public final double f_d;
   public final int f_e;
   public final String f_f;

   private C_n(
      String var1,
      String var2,
      String var3,
      C_n.I_b var4,
      Consumer<C_n.I_b> var5,
      C_o.I_a var6,
      double var7,
      double var9,
      double var11,
      double var13,
      int var15,
      String var16
   ) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
      this.f_b = var9;
      this.f_c = var11;
      this.f_d = var13;
      this.f_e = var15;
      this.f_f = var16 == null ? "" : var16;
   }

   public double b() {
      return this.f_k.d();
   }

   public double c() {
      return this.f_k.e();
   }

   public double d() {
      return this.f_k.a();
   }

   public int e() {
      return this.f_k.m_b();
   }

   public boolean a(double var1, double var3) {
      return this.e(new C_n.I_b(var1, var3));
   }

   protected boolean a(C_n.I_b var1) {
      return var1 != null && var1.d() >= this.f_a && var1.e() <= this.f_b;
   }

   private double a(double var1) {
      return Math.max(this.f_a, Math.min(this.f_b, var1));
   }

   @Override
   public JsonElement b_() {
      JsonArray var1 = new JsonArray();
      var1.add(this.f_k.d());
      var1.add(this.f_k.e());
      return var1;
   }

   @Override
   public void a(JsonElement var1) {
      try {
         if (var1.isJsonArray() && var1.getAsJsonArray().size() >= 2) {
            JsonArray var5 = var1.getAsJsonArray();
            this.e(new C_n.I_b(this.a(var5.get(0).getAsDouble()), this.a(var5.get(1).getAsDouble())));
         } else if (var1.isJsonPrimitive()) {
            double var2 = this.a(var1.getAsDouble());
            this.e(new C_n.I_b(var2, var2));
         }
      } catch (RuntimeException var4) {
      }
   }

   public static final class I_a extends C_o.I_b<C_n.I_a, C_n.I_b, C_n> {
      private double f_g = 0.0;
      private double f_h = 1.7976931348623157E308;
      private double f_i = 0.0;
      private double f_j = 10.0;
      private int f_k = 0;
      private String f_l = "";

      public I_a() {
         super(new C_n.I_b(0.0, 0.0));
      }

      public C_n.I_a a(double var1, double var3) {
         return this.a(new C_n.I_b(var1, var3));
      }

      public C_n.I_a b(double var1, double var3) {
         this.f_g = Math.min(var1, var3);
         this.f_h = Math.max(var1, var3);
         return this;
      }

      public C_n.I_a c(double var1, double var3) {
         this.f_i = var1;
         this.f_j = var3;
         return this;
      }

      public C_n.I_a a(int var1) {
         this.f_k = var1;
         return this;
      }

      public C_n.I_a a(String var1) {
         this.f_l = var1;
         return this;
      }

      public C_n a() {
         double var1 = Math.max(this.f_i, this.f_g);
         double var3 = Math.min(this.f_j, this.f_h);
         return new C_n(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g, this.f_h, var1, var3, this.f_k, this.f_l);
      }

      @Override
      public C_n b() {
         return this.a();
      }
   }

   public record I_b(double a, double b) {
      public I_b(double a, double b) {
         if (a > b) {
            double var5 = a;
            a = b;
            b = var5;
         }

         this.a = a;
         this.b = b;
      }

      public double a() {
         return this.b <= this.a ? this.a : ThreadLocalRandom.current().nextDouble(this.a, this.b);
      }

      public int m_b() {
         int var1 = (int)Math.round(this.a);
         int var2 = (int)Math.round(this.b);
         return var2 <= var1 ? var1 : ThreadLocalRandom.current().nextInt(var1, var2 + 1);
      }

      public double c() {
         return (this.a + this.b) * 0.5;
      }

      public double d() {
         return this.a;
      }

      public double e() {
         return this.b;
      }
   }
}
