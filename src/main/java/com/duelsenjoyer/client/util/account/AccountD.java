package com.duelsenjoyer.client.util.account;

import com.duelsenjoyer.client.Lang;
import com.duelsenjoyer.client.mixin.MinecraftClientSessionAccessor;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletionException;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;

public final class AccountD {
   private AccountD() {
   }

   public static void a(AccountA var0, Consumer<String> var1) {
      if (var0 == null) {
         a(var1, "No account selected.");
      } else {
         if (var0.f_a == AccountA.I_a.MICROSOFT && var0.a() && var0.b()) {
            AccountC.a(var0).whenComplete((var2, var3) -> {
               if (var3 == null && var2 != null) {
                  var2.f_h = var0.f_h;
                  AccountB.a().a(var2);
                  b(var2, var1);
               } else {
                  a(var1, Lang.a("Could not refresh %s: %s", var0.f_b, Lang.a(var3 == null ? "unknown error" : a(var3))));
               }
            });
         } else {
            b(var0, var1);
         }
      }
   }

   private static void b(AccountA var0, Consumer<String> var1) {
      Minecraft var2 = Minecraft.getInstance();
      var2.execute(() -> {
         try {
            User var3 = a(var0);
            ((MinecraftClientSessionAccessor)var2).duelsenjoyer$setSession(var3);
            AccountB.a().a(var0.f_c);
            if (var1 != null) {
               var1.accept(null);
            }
         } catch (Throwable var4) {
            if (var1 != null) {
               var1.accept(Lang.a("Could not switch account: %s", String.valueOf(var4.getMessage())));
            }
         }
      });
   }

   private static User a(AccountA var0) {
      String var1 = var0.f_a != AccountA.I_a.OFFLINE && var0.f_d != null && !var0.f_d.isEmpty() ? var0.f_d : "0";
      UUID var2 = var0.f_c != null ? var0.f_c : a(var0.f_b);
      Optional var3 = var0.f_f != null && !var0.f_f.isEmpty() ? Optional.of(var0.f_f) : Optional.empty();
      return new User(var0.f_b, var2, var1, var3, Optional.empty());
   }

   public static UUID a(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   private static String a(Throwable var0) {
      while (var0 instanceof CompletionException && var0.getCause() != null) {
         var0 = var0.getCause();
      }

      String var1 = var0.getMessage();
      return var1 != null && !var1.isEmpty() ? var1 : var0.getClass().getSimpleName();
   }

   private static void a(Consumer<String> var0, String var1) {
      Minecraft.getInstance().execute(() -> {
         if (var0 != null) {
            var0.accept(var1);
         }
      });
   }
}
