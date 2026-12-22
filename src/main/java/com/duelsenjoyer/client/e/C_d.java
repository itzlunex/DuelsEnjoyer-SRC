package com.duelsenjoyer.client.e;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class C_d extends C_o<C_p> {
   private C_d(String var1, String var2, String var3, C_p var4, Consumer<C_p> var5, C_o.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   protected C_p a(C_p var1) {
      return var1.a();
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(String.format("%08X", this.f_k.b()));
   }

   @Override
   public void a(JsonElement var1) {
      int var2 = (int)Long.parseLong(var1.getAsString(), 16);
      this.e(new C_p(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, var2 >>> 24));
   }

   public static final class I_a extends C_o.I_b<C_d.I_a, C_p, C_d> {
      public I_a() {
         super(new C_p(255, 255, 255));
      }

      public C_d.I_a a(int var1, int var2, int var3, int var4) {
         return this.a(new C_p(var1, var2, var3, var4));
      }

      public C_d a() {
         return new C_d(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public C_d b() {
         return this.a();
      }
   }
}
