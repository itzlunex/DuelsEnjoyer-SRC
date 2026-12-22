package com.duelsenjoyer.client.d.c;

public final class C_j extends com.duelsenjoyer.client.d.C_b {
   private static final String[] f_m = new String[]{"api.ipify.org", "checkip.amazonaws.com"};
   private com.duelsenjoyer.client.e.C_o<Boolean> f_n;
   private com.duelsenjoyer.client.e.C_o<Boolean> f_o;
   private volatile String f_p;
   private volatile boolean f_q;
   private boolean f_r;

   public C_j() {
      super(
         com.duelsenjoyer.client.d.C_a.f_g,
         "ip",
         "IP",
         "Shows your own public IP - the one servers like 6b6t see when you connect. With the Proxy module on it shows the proxy's IP. The address stays on your screen and is never uploaded."
      );
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_n = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("refresh").c("Refresh").d("Look up your public IP again.").a(false).a(var1x -> {
         if (var1x) {
            this.a(this.f_n);
            this.a();
         }
      }).a());
      this.f_o = var1.a(new com.duelsenjoyer.client.e.C_c.I_a().b("copy").c("Copy").d("Copy the last looked-up IP to your clipboard.").a(false).a(var1x -> {
         if (var1x) {
            this.a(this.f_o);
            if (this.f_p != null && this.f_a.keyboardHandler != null) {
               this.f_a.keyboardHandler.setClipboard(this.f_p);
               this.a("Copied %s to clipboard.", this.f_p);
            } else {
               this.a("No IP yet - press Refresh first.");
            }
         }
      }).a());
   }

   @Override
   public void g() {
      if (this.f_l) {
         this.a();
      }
   }

   private void a(com.duelsenjoyer.client.e.C_o<Boolean> var1) {
      this.f_r = true;
      var1.e(false);
      this.f_r = false;
   }

   private void a() {
   }

   private static String a(com.duelsenjoyer.client.g.k.C_a.I_a var0, String var1) throws Exception {
      return null;
   }

   private static boolean a(String var0) {
      if (!var0.isEmpty() && var0.length() <= 45) {
         boolean var1 = false;
         boolean var2 = false;

         for (int var3 = 0; var3 < var0.length(); var3++) {
            char var4 = var0.charAt(var3);
            if (var4 >= '0' && var4 <= '9') {
               var1 = true;
            } else if (var4 == '.' || var4 == ':') {
               var2 = true;
            } else if ((var4 < 'a' || var4 > 'f') && (var4 < 'A' || var4 > 'F')) {
               return false;
            }
         }

         return var1 && var2;
      } else {
         return false;
      }
   }
}
