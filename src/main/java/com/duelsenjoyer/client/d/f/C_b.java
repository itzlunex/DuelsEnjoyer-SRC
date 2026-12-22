package com.duelsenjoyer.client.d.f;

public final class C_b extends com.duelsenjoyer.client.d.C_b {
   private static final float f_m = 4.0F;
   private final com.duelsenjoyer.client.e.C_o<Double> f_n;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private float f_p = 1.0F;
   private long f_q;

   public C_b() {
      super(
         com.duelsenjoyer.client.d.C_a.f_e,
         "better-f5",
         "Better F5",
         "Third person camera goes through blocks, e.g. to watch yourself while building or digging down."
      );
      this.f_j = false;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a("Camera");
      this.f_n = var1.a(
         new com.duelsenjoyer.client.e.C_e.I_a()
            .b("distance")
            .d("Camera distance in blocks in third person. 4 = vanilla.")
            .a(Double.valueOf(4.0))
            .a(1.0, 20.0)
            .b(1.0, 20.0)
            .a(1)
            .c()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("only-with-freelook").d("Only works while FreeLook controls the camera.").a(false).a());
   }

   @Override
   public void g() {
      this.f_p = (float)(this.f_n.get() / 4.0);
      this.f_q = System.nanoTime();
   }

   private boolean b() {
      return !this.f_o.get() || C_m.b() != null;
   }

   private static C_b c() {
      C_b var0 = com.duelsenjoyer.client.d.C_c.a().a(C_b.class);
      return var0 != null && var0.i() && var0.b() ? var0 : null;
   }

   public static boolean a() {
      return c() != null;
   }

   public static float a(float var0) {
      C_b var1 = c();
      return var1 == null ? var0 : var0 * var1.d();
   }

   private float d() {
      float var1 = (float)(this.f_n.get() / 4.0);
      long var2 = System.nanoTime();
      float var4 = Math.min(0.1F, (float)(var2 - this.f_q) / 1.0E9F);
      this.f_q = var2;
      this.f_p = this.f_p + (var1 - this.f_p) * (1.0F - (float)Math.exp(-14.0F * var4));
      if (Math.abs(var1 - this.f_p) < 0.001F) {
         this.f_p = var1;
      }

      return this.f_p;
   }
}
