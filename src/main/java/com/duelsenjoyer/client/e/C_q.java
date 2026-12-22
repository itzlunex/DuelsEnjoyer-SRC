package com.duelsenjoyer.client.e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class C_q implements Iterable<C_o<?>> {
   public final String f_a;
   final List<C_o<?>> f_b = new ArrayList<>();

   C_q(String var1) {
      this.f_a = var1;
   }

   public <T> C_o<T> a(C_o<T> var1) {
      this.f_b.add(var1);
      return var1;
   }

   public C_n a(C_n var1) {
      this.f_b.add(var1);
      return var1;
   }

   public C_o<?> a(String var1) {
      for (C_o var3 : this.f_b) {
         if (var3.f_g.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public Iterator<C_o<?>> iterator() {
      return this.f_b.iterator();
   }
}
