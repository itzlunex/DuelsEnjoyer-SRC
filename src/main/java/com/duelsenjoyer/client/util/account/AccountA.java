package com.duelsenjoyer.client.util.account;

import java.util.UUID;

public final class AccountA {
   public AccountA.I_a f_a;
   public String f_b;
   public UUID f_c;
   public String f_d = "";
   public String f_e = "";
   public String f_f = "";
   public long f_g;
   public long f_h = System.currentTimeMillis();

   public AccountA() {
   }

   public AccountA(AccountA.I_a var1, String var2, UUID var3) {
      this.f_a = var1;
      this.f_b = var2;
      this.f_c = var3;
   }

   public boolean a() {
      return this.f_g != 0L && System.currentTimeMillis() > this.f_g - 60000L;
   }

   public boolean b() {
      return this.f_a == AccountA.I_a.MICROSOFT && this.f_e != null && !this.f_e.isEmpty();
   }

   public String c() {
      return switch (this.f_a) {
         case MICROSOFT -> "Microsoft";
         case TOKEN -> "Token";
         case OFFLINE -> "Offline";
      };
   }

   public enum I_a {
      MICROSOFT,
      TOKEN,
      OFFLINE;
   }
}
