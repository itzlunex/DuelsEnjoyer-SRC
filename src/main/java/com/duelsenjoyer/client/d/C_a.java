package com.duelsenjoyer.client.d;

public final class C_a {
   public static final C_a f_a = new C_a("DuelsEnjoyer");
   public static final C_a f_b = new C_a("Combat");
   public static final C_a f_c = new C_a("Player");
   public static final C_a f_d = new C_a("Movement");
   public static final C_a f_e = new C_a("Visuals");
   public static final C_a f_f = new C_a("GUI & Theme");
   public static final C_a f_g = new C_a("Misc");
   public static final C_a[] f_h = new C_a[]{f_a, f_b, f_c, f_d, f_e, f_f, f_g};
   public final String f_i;

   private C_a(String var1) {
      this.f_i = var1;
   }

   @Override
   public String toString() {
      return this.f_i;
   }
}
