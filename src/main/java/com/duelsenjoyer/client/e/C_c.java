package com.duelsenjoyer.client.e;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class C_c extends C_o<Boolean> {
   private C_c(String var1, String var2, String var3, Boolean var4, Consumer<Boolean> var5, C_o.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k);
   }

   @Override
   public void a(JsonElement var1) {
      this.e(var1.getAsBoolean());
   }

   public static final class I_a extends C_o.I_b<C_c.I_a, Boolean, C_c> {
      public I_a() {
         super(false);
      }

      public C_c a() {
         return new C_c(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public C_c b() {
         return this.a();
      }
   }
}
