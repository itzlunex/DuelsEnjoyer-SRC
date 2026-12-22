package com.duelsenjoyer.client.module.social;

public final class Proxy extends com.duelsenjoyer.client.module.Module {
   private static Proxy f_m;
   private final com.duelsenjoyer.client.setting.Setting<Proxy.I_a> f_n;
   private final com.duelsenjoyer.client.setting.Setting<String> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<String> f_q;
   private com.duelsenjoyer.client.setting.Setting<String> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private volatile com.duelsenjoyer.client.util.proxy.ProxyA.I_a f_u;
   private boolean f_v;

   public Proxy() {
      super(
         com.duelsenjoyer.client.module.Category.MISC,
         "proxy",
         "Proxy",
         "Routes your game connection through your own SOCKS5 or HTTP proxy, so the server sees the proxy IP instead of yours. Applies on your next server join."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("type"))
                        .title("Type"))
                     .description("SOCKS5 (recommended, e.g. most paid proxies) or HTTP(S) CONNECT."))
                  .defaultValue(Proxy.I_a.Socks5))
               .onChanged(var1x -> this.b()))
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("host")
            .title("Host")
            .description("Proxy host or IP, e.g. 203.0.113.5 or proxy.example.com.")
            .defaultValue("")
            .onChanged(var1x -> this.b())
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("port")
            .title("Port")
            .description("Proxy port (SOCKS5 is usually 1080, HTTP usually 8080).")
            .defaultValue(Integer.valueOf(1080))
            .range(1, 65535)
            .sliderRange(1, 65535)
            .onChanged(var1x -> this.b())
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder().name("username").title("Username").description("Leave empty if your proxy needs no login.").defaultValue("").onChanged(var1x -> this.b()).build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("password")
            .title("Password")
            .description("Stored masked in duelsenjoyer/proxy.json, never in config.json. Type a password to set it, leave blank to keep the current one.")
            .defaultValue("")
            .onChanged(var1x -> {
               if (!this.f_v) {
                  if (var1x != null && !var1x.isEmpty()) {
                     com.duelsenjoyer.client.util.proxy.ProxyB.a().a(var1x);
                     this.f_v = true;
                     this.f_r.set("");
                     this.f_v = false;
                  }

                  this.b();
               }
            })
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("resolve-dns-at-proxy")
            .title("Resolve DNS at Proxy")
            .description(
               "SOCKS5: the proxy gets the server's name and looks it up itself. Minecraft also looks the name up on your PC before it connects. Off = send the resolved IP."
            )
            .defaultValue(true)
            .onChanged(var1x -> this.b())
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("test-connection")
            .title("Test Connection")
            .description("Connects to the proxy and does a handshake to example.com:443, then reports success and ping. You do not need to be in a world.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.f_v = true;
                  this.f_t.set(false);
                  this.f_v = false;
                  this.d();
               }
            })
            .build()
      );
      this.b();
   }

   @Override
   public void onActivate() {
      this.b();
      if (this.toggling) {
         this.info("Proxy is set - it takes effect on your next server join. Reconnect to route through it.");
      }
   }

   @Override
   public void onDeactivate() {
      if (this.toggling) {
         this.info("Proxy off - reconnect to go back to a direct connection.");
      }
   }

   private void b() {
      this.f_u = new com.duelsenjoyer.client.util.proxy.ProxyA.I_a(
         this.f_n.get() == Proxy.I_a.Http ? com.duelsenjoyer.client.util.proxy.ProxyA.I_c.HTTP : com.duelsenjoyer.client.util.proxy.ProxyA.I_c.SOCKS5,
         this.f_o.get(),
         this.f_p.get(),
         this.f_q.get(),
         com.duelsenjoyer.client.util.proxy.ProxyB.a().b(),
         this.f_s.get()
      );
   }

   private com.duelsenjoyer.client.util.proxy.ProxyA.I_a c() {
      return new com.duelsenjoyer.client.util.proxy.ProxyA.I_a(
         this.f_n.get() == Proxy.I_a.Http ? com.duelsenjoyer.client.util.proxy.ProxyA.I_c.HTTP : com.duelsenjoyer.client.util.proxy.ProxyA.I_c.SOCKS5,
         this.f_o.get(),
         this.f_p.get(),
         this.f_q.get(),
         com.duelsenjoyer.client.util.proxy.ProxyB.a().b(),
         this.f_s.get()
      );
   }

   private void d() {
      com.duelsenjoyer.client.util.proxy.ProxyA.I_a var1 = this.c();
      if (!var1.a()) {
         this.info("Set a proxy host and port first.");
      } else {
         Thread var2 = new Thread(() -> {
            long[] var2x = new long[1];
            String var3 = com.duelsenjoyer.client.util.proxy.ProxyA.a(var1, var2x);
            if (this.mc != null) {
               this.mc.execute(() -> {
                  if (var3 == null) {
                     this.info("Proxy OK (%s, %dms).", var1.f_a, var2x[0]);
                  } else {
                     this.warning("Proxy failed: %s", var3);
                  }
               });
            }
         }, "duelsenjoyer-proxy-test");
         var2.setDaemon(true);
         var2.start();
      }
   }

   public static com.duelsenjoyer.client.util.proxy.ProxyA.I_a a() {
      Proxy var0 = f_m;
      if (var0 != null && var0.isActive()) {
         com.duelsenjoyer.client.util.proxy.ProxyA.I_a var1 = var0.f_u;
         return var1 != null && var1.a() ? var1 : null;
      } else {
         return null;
      }
   }

   public enum I_a {
      Socks5,
      Http;
   }
}
