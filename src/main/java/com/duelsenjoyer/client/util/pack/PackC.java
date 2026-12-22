package com.duelsenjoyer.client.util.pack;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class PackC {
   private PackC() {
   }

   public static boolean a() {
      return true;
   }

   public static CompletableFuture<String> a(
      PackD var0, String var1, String var2, List<String> var3, boolean var4, String var5, boolean var6, String var7, String var8, int[] var9
   ) {
      byte[] var10;
      int var11;
      int var12;
      try {
         var10 = PackA.b(var0);
         var11 = a(var0);
         var12 = var0.f_e.size();
      } catch (Throwable var14) {
         return CompletableFuture.failedFuture(new IllegalStateException("Could not build the pack: " + var14.getMessage()));
      }

      return CompletableFuture.<String>supplyAsync(() -> var8 != null ? var8 : (var9 == null ? null : PackE.a(var9)))
         .thenCompose(
            var10x -> com.duelsenjoyer.client.util.hub.HubA.a(
               new com.duelsenjoyer.client.util.hub.HubA.I_b(var1, var2, var3, var4, var5, var6, var6 ? null : var7, var10x, var10, var11, var12)
            )
         );
   }

   static int a(PackD var0) {
      int var1 = 16;
      if (var0 != null) {
         for (PackD.I_a var3 : var0.f_e) {
            if (var3 != null && var3.f_c > var1) {
               var1 = var3.f_c;
            }
         }
      }

      return var1;
   }
}
