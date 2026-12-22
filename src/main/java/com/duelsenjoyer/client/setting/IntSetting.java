package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class IntSetting extends Setting<Integer> {
   public final int f_a;
   public final int f_b;
   public final int f_c;
   public final int f_d;
   public final int f_e;

   private IntSetting(String var1, String var2, String var3, Integer var4, Consumer<Integer> var5, Setting.I_a var6, int var7, int var8, int var9, int var10, int var11) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
      this.f_b = var8;
      this.f_c = var9;
      this.f_d = var10;
      this.f_e = Math.max(1, var11);
   }

   protected boolean a(Integer var1) {
      return var1 >= this.f_a && var1 <= this.f_b;
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k);
   }

   @Override
   public void a(JsonElement var1) {
      this.e(Math.max(this.f_a, Math.min(this.f_b, var1.getAsInt())));
   }

   public static final class I_a extends Setting.I_b<IntSetting.I_a, Integer, IntSetting> {
      private int f_g = -2147483648;
      private int f_h = 2147483647;
      private int f_i = 0;
      private int f_j = 10;
      private int f_k = 1;

      public I_a() {
         super(0);
      }

      public IntSetting.I_a a(int var1) {
         this.f_g = var1;
         return this;
      }

      public IntSetting.I_a b(int var1) {
         this.f_h = var1;
         return this;
      }

      public IntSetting.I_a a(int var1, int var2) {
         this.f_g = Math.min(var1, var2);
         this.f_h = Math.max(var1, var2);
         return this;
      }

      public IntSetting.I_a c(int var1) {
         this.f_i = var1;
         return this;
      }

      public IntSetting.I_a d(int var1) {
         this.f_j = var1;
         return this;
      }

      public IntSetting.I_a e(int var1) {
         this.f_k = var1;
         return this;
      }

      public IntSetting.I_a b(int var1, int var2) {
         this.f_i = var1;
         this.f_j = var2;
         return this;
      }

      public IntSetting a() {
         return new IntSetting(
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
            this.f_k
         );
      }

      @Override
      public IntSetting b() {
         return this.a();
      }
   }
}
