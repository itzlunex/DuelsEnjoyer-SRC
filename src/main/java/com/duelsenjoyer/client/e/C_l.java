package com.duelsenjoyer.client.e;

import com.duelsenjoyer.client.g.C_w;
import com.google.gson.JsonElement;
import java.util.function.Consumer;

public final class C_l extends C_o<C_w> {
   private final Runnable f_a;

   private C_l(String var1, String var2, String var3, C_w var4, Consumer<C_w> var5, C_o.I_a var6, Runnable var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected C_w a(C_w var1) {
      return var1.b();
   }

   public void a(boolean var1, int var2, int var3) {
      if (var3 == 1 && this.f_a != null && this.f_k.a(var1, var2)) {
         this.f_a.run();
      }
   }

   @Override
   public JsonElement b_() {
      return this.f_k.h();
   }

   @Override
   public void a(JsonElement var1) {
      this.f_k.a(var1);
      this.i();
   }

   public static final class I_a extends C_o.I_b<C_l.I_a, C_w, C_l> {
      private Runnable f_g;

      public I_a() {
         super(C_w.a());
      }

      public C_l.I_a a(Runnable var1) {
         this.f_g = var1;
         return this;
      }

      public C_l a() {
         return new C_l(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public C_l b() {
         return this.a();
      }
   }
}
