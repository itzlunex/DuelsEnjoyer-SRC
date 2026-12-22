package com.duelsenjoyer.client.d.e;

public final class C_p extends com.duelsenjoyer.client.d.C_b {
   private static C_p f_m;

   public C_p() {
      super(
         com.duelsenjoyer.client.d.C_a.f_c,
         "portal-gui",
         "Portal GUI",
         "Lets you keep your inventory, chests and chat open while standing in a nether portal (vanilla closes them)."
      );
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.i();
   }
}
