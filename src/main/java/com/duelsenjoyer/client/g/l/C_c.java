package com.duelsenjoyer.client.g.l;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class C_c {
   private C_c() {
   }

   public static boolean a() {
      return true;
   }

   public static CompletableFuture<String> a(
      C_d var0, String var1, String var2, List<String> var3, boolean var4, String var5, boolean var6, String var7, String var8, int[] var9
   ) {
      byte[] var10;
      int var11;
      int var12;
      try {
         var10 = C_a.b(var0);
         var11 = a(var0);
         var12 = var0.f_e.size();
      } catch (Throwable var14) {
         return CompletableFuture.failedFuture(new IllegalStateException("Could not build the pack: " + var14.getMessage()));
      }

      return CompletableFuture.<String>supplyAsync(() -> var8 != null ? var8 : (var9 == null ? null : C_e.a(var9)))
         .thenCompose(
            var10x -> com.duelsenjoyer.client.g.g.C_a.a(
               new com.duelsenjoyer.client.g.g.C_a.I_b(var1, var2, var3, var4, var5, var6, var6 ? null : var7, var10x, var10, var11, var12)
            )
         );
   }

   static int a(C_d var0) {
      int var1 = 16;
      if (var0 != null) {
         for (C_d.I_a var3 : var0.f_e) {
            if (var3 != null && var3.f_c > var1) {
               var1 = var3.f_c;
            }
         }
      }

      return var1;
   }
}
