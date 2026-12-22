package com.duelsenjoyer.client.d.a;

public final class C_ab extends com.duelsenjoyer.client.d.C_b {
   private static C_ab f_m;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_n;

   public C_ab() {
      super(
         com.duelsenjoyer.client.d.C_a.f_b,
         "no-hit-delay",
         "No Hit Delay",
         "Removes the delay after missing a hit: you can click again instantly, and a miss no longer resets your attack charge (the server does not reset it either)."
      );
      f_m = this;
      this.f_n = this.f_f
         .a()
         .a(
            new com.duelsenjoyer.client.e.C_c.I_a()
               .b("keep-charge-on-miss")
               .c("Keep Charge On Miss")
               .d("A swing into air does not reset your attack charge (matches the server, which never learns about the miss).")
               .a(true)
               .a()
         );
      this.f_j = false;
   }

   private static C_ab c() {
      C_ab var0 = f_m;
      return var0 != null ? var0 : com.duelsenjoyer.client.d.C_c.a().a(C_ab.class);
   }

   public static boolean a() {
      C_ab var0 = c();
      return var0 != null && var0.i();
   }

   public static boolean b() {
      C_ab var0 = c();
      return var0 != null && var0.i() && var0.f_n.get();
   }
}
