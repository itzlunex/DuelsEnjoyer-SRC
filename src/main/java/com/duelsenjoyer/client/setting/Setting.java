package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class Setting<T> implements Supplier<T> {
   public final String f_g;
   public final String f_h;
   public final String f_i;
   private final Setting.I_a f_a;
   private final Consumer<T> f_b;
   protected final T f_j;
   protected T f_k;

   protected Setting(String var1, String var2, T var3, Consumer<T> var4, Setting.I_a var5) {
      this(null, var1, var2, (T)var3, var4, var5);
   }

   protected Setting(String var1, String var2, String var3, T var4, Consumer<T> var5, Setting.I_a var6) {
      this.f_g = var2;
      this.f_h = var1 != null && !var1.isBlank() ? var1 : Settings.c(var2);
      this.f_i = var3 == null ? "" : var3;
      this.f_j = (T)var4;
      this.f_b = var5;
      this.f_a = var6;
      this.f_k = this.d((T)var4);
   }

   @Override
   public T get() {
      return this.f_k;
   }

   public boolean e(T var1) {
      if (var1 != null && this.a_((T)var1)) {
         this.f_k = (T)var1;
         this.i();
         return true;
      } else {
         return false;
      }
   }

   public void f() {
      this.f_k = this.d(this.f_j);
      this.i();
   }

   public T g() {
      return this.f_j;
   }

   public boolean h() {
      return this.f_a == null || this.f_a.isVisible();
   }

   public void i() {
      if (this.f_b != null) {
         this.f_b.accept(this.f_k);
      }
   }

   protected boolean a_(T var1) {
      return true;
   }

   protected T d(T var1) {
      return (T)var1;
   }

   public abstract JsonElement b_();

   public abstract void a(JsonElement var1);

   @FunctionalInterface
   public interface I_a {
      boolean isVisible();
   }

   public abstract static class I_b<B, V, S> {
      protected String f_a = "undefined";
      protected String f_b;
      protected String f_c = "";
      protected V f_d;
      protected Setting.I_a f_e;
      protected Consumer<V> f_f;

      protected I_b(V var1) {
         this.f_d = (V)var1;
      }

      public B b(String var1) {
         this.f_a = var1;
         return (B)this;
      }

      public B c(String var1) {
         this.f_b = var1;
         return (B)this;
      }

      public B d(String var1) {
         this.f_c = var1;
         return (B)this;
      }

      public B a(V var1) {
         this.f_d = (V)var1;
         return (B)this;
      }

      public B a(Setting.I_a var1) {
         this.f_e = var1;
         return (B)this;
      }

      public B a(Consumer<V> var1) {
         this.f_f = var1;
         return (B)this;
      }

      public abstract S b();
   }
}
