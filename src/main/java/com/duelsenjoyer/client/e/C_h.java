package com.duelsenjoyer.client.e;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class C_h<T extends Enum<?>> extends C_o<T> {
   private C_h(String var1, String var2, String var3, T var4, Consumer<T> var5, C_o.I_a var6) {
      super(var1, var2, var3, (T)var4, var5, var6);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k.name());
   }

   @Override
   public void a(JsonElement var1) {
      String var2 = var1.getAsString();

      for (Enum var6 : (Enum[])this.f_j.getDeclaringClass().getEnumConstants()) {
         Enum var7 = var6;
         if (var7.name().equals(var2)) {
            this.e((T)var7);
            return;
         }
      }

      this.f();
   }

   public static final class I_a<T extends Enum<?>> extends C_o.I_b<C_h.I_a<T>, T, C_h<T>> {
      public I_a() {
         super(null);
      }

      public C_h<T> a() {
         return new C_h<>(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public C_h<T> b() {
         return this.a();
      }
   }
}
