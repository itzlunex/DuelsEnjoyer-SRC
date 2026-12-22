package com.duelsenjoyer.client.module.social;

public final class Ip extends com.duelsenjoyer.client.module.Module {
   private static final String[] f_m = new String[]{"api.ipify.org", "checkip.amazonaws.com"};
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private volatile String f_p;
   private volatile boolean f_q;
   private boolean f_r;

   public Ip() {
      super(
         com.duelsenjoyer.client.module.Category.MISC,
         "ip",
         "IP",
         "Shows your own public IP - the one servers like 6b6t see when you connect. With the Proxy module on it shows the proxy's IP. The address stays on your screen and is never uploaded."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("refresh").title("Refresh").description("Look up your public IP again.").defaultValue(false).onChanged(var1x -> {
         if (var1x) {
            this.a(this.f_n);
            this.a();
         }
      }).build());
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("copy").title("Copy").description("Copy the last looked-up IP to your clipboard.").defaultValue(false).onChanged(var1x -> {
         if (var1x) {
            this.a(this.f_o);
            if (this.f_p != null && this.mc.keyboardHandler != null) {
               this.mc.keyboardHandler.setClipboard(this.f_p);
               this.info("Copied %s to clipboard.", this.f_p);
            } else {
               this.a("No IP yet - press Refresh first.");
            }
         }
      }).build());
   }

   @Override
   public void onActivate() {
      if (this.toggling) {
         this.a();
      }
   }

   private void a(com.duelsenjoyer.client.setting.Setting<Boolean> var1) {
      this.f_r = true;
      var1.set(false);
      this.f_r = false;
   }

   private void a() {
   }

   private static String a(com.duelsenjoyer.client.util.proxy.ProxyA.I_a var0, String var1) throws Exception {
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
