package com.duelsenjoyer.client.e;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class C_t extends C_o<String> {
   private C_t(String var1, String var2, String var3, String var4, Consumer<String> var5, C_o.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k);
   }

   @Override
   public void a(JsonElement var1) {
      this.e(var1.getAsString());
   }

   public static final class I_a extends C_o.I_b<C_t.I_a, String, C_t> {
      public I_a() {
         super("");
      }

      public C_t.I_a a() {
         return this;
      }

      public C_t c() {
         return new C_t(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public C_t b() {
         return this.c();
      }
   }
}
