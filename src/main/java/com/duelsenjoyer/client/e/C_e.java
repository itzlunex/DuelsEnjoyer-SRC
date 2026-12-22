package com.duelsenjoyer.client.e;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class C_e extends C_o<Double> {
   public final double f_a;
   public final double f_b;
   public final double f_c;
   public final double f_d;
   public final int f_e;
   public final boolean f_f;

   private C_e(
      String var1,
      String var2,
      String var3,
      Double var4,
      Consumer<Double> var5,
      C_o.I_a var6,
      double var7,
      double var9,
      double var11,
      double var13,
      int var15,
      boolean var16
   ) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
      this.f_b = var9;
      this.f_c = var11;
      this.f_d = var13;
      this.f_e = var15;
      this.f_f = var16;
   }

   protected boolean a(Double var1) {
      return var1 >= this.f_a && var1 <= this.f_b;
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k);
   }

   @Override
   public void a(JsonElement var1) {
      this.e(Math.max(this.f_a, Math.min(this.f_b, var1.getAsDouble())));
   }

   public static final class I_a extends C_o.I_b<C_e.I_a, Double, C_e> {
      private double f_g = -1.0 / 0.0;
      private double f_h = 1.0 / 0.0;
      private double f_i = 0.0;
      private double f_j = 10.0;
      private int f_k = 2;
      private boolean f_l;

      public I_a() {
         super(0.0);
      }

      public C_e.I_a a(double var1) {
         this.f_g = var1;
         return this;
      }

      public C_e.I_a b(double var1) {
         this.f_h = var1;
         return this;
      }

      public C_e.I_a a(double var1, double var3) {
         this.f_g = Math.min(var1, var3);
         this.f_h = Math.max(var1, var3);
         return this;
      }

      public C_e.I_a c(double var1) {
         this.f_i = var1;
         return this;
      }

      public C_e.I_a d(double var1) {
         this.f_j = var1;
         return this;
      }

      public C_e.I_a b(double var1, double var3) {
         this.f_i = var1;
         this.f_j = var3;
         return this;
      }

      public C_e.I_a a(int var1) {
         this.f_k = var1;
         return this;
      }

      public C_e.I_a a() {
         this.f_l = true;
         return this;
      }

      public C_e c() {
         return new C_e(
            this.f_b,
            this.f_a,
            this.f_c,
            this.f_d,
            this.f_f,
            this.f_e,
            this.f_g,
            this.f_h,
            Math.max(this.f_i, this.f_g),
            Math.min(this.f_j, this.f_h),
            this.f_k,
            this.f_l
         );
      }

      @Override
      public C_e b() {
         return this.c();
      }
   }
}
