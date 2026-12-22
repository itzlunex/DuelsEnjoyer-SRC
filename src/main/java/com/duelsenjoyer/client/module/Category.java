package com.duelsenjoyer.client.module;

public final class Category {
   public static final Category f_a = new Category("DuelsEnjoyer");
   public static final Category f_b = new Category("Combat");
   public static final Category f_c = new Category("Player");
   public static final Category f_d = new Category("Movement");
   public static final Category f_e = new Category("Visuals");
   public static final Category f_f = new Category("GUI & Theme");
   public static final Category f_g = new Category("Misc");
   public static final Category[] f_h = new Category[]{f_a, f_b, f_c, f_d, f_e, f_f, f_g};
   public final String f_i;

   private Category(String var1) {
      this.f_i = var1;
   }

   @Override
   public String toString() {
      return this.f_i;
   }
}
