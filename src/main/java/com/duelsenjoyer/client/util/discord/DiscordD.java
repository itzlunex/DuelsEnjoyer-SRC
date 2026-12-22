package com.duelsenjoyer.client.util.discord;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DiscordD implements DiscordB.I_b {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer/Discord");
   private static final DiscordD f_b = new DiscordD();
   private static final long f_c = 4500L;
   private static final long f_d = 90L;
   private volatile boolean f_e;
   private volatile String f_f = "";
   private volatile String f_g = "";
   private volatile boolean f_h;
   private DiscordB f_i;
   private volatile String f_j;
   private volatile String f_k = "null";
   private volatile String f_l;
   private volatile long f_m;
   private volatile boolean f_n;
   private volatile DiscordD.I_a f_o = DiscordD.I_a.NONE;
   private volatile String f_p = "";
   private volatile DiscordF.I_e f_q;
   private volatile boolean f_r;
   private volatile int f_s;
   private volatile DiscordF.I_d f_t = DiscordF.I_d.a;
   private volatile boolean f_u;
   private volatile DiscordF.I_a f_v;
   private volatile String f_w = "";
   private final Map<String, DiscordF.I_c> f_x = new ConcurrentHashMap<>();
   private final Map<String, Long> f_y = new ConcurrentHashMap<>();
   private volatile String f_z;
   private volatile String f_A = "";
   private volatile int f_B = -1;
   private volatile List<DiscordF.I_b> f_C = List.of();
   private volatile boolean f_D;
   private final Map<String, List<DiscordF.I_a>> f_E = new ConcurrentHashMap<>();
   private final Set<String> f_F = ConcurrentHashMap.newKeySet();
   private volatile int f_G = -1;
   private volatile int f_H = -1;
   private volatile long f_I;
   private volatile long f_J;
   private volatile long f_K;
   private final Map<String, Integer> f_L = new ConcurrentHashMap<>();
   private final Map<String, Long> f_M = new ConcurrentHashMap<>();
   private volatile DiscordD.I_b f_N = new DiscordD.I_b(0L, "", false);
   private volatile long f_O;

   public static DiscordD a() {
      return f_b;
   }

   private DiscordD() {
      Runtime.getRuntime().addShutdownHook(new Thread(() -> {
         DiscordB var1 = this.f_i;
         if (var1 != null) {
            var1.g();
         }
      }, "DuelsEnjoyer-DiscordExit"));
   }

   public synchronized void a(String var1) {
      this.f_e = true;
      this.f_f = var1 == null ? "" : var1.trim();
      this.E();
   }

   public synchronized void b() {
      this.f_e = false;
      DiscordB var1 = this.f_i;
      this.f_i = null;
      if (var1 != null) {
         if (var1.c()) {
            JsonObject var2 = new JsonObject();
            var2.addProperty("pid", G());
            var1.a("SET_ACTIVITY", var2);
            var1.h();
         } else {
            var1.g();
         }
      }

      this.F();
   }

   public synchronized void b(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (!var2.equals(this.f_f)) {
         this.f_f = var2;
         if (this.f_e) {
            this.E();
         }
      }
   }

   public void c(String var1) {
      this.f_g = var1 == null ? "" : var1.trim();
   }

   public void a(boolean var1) {
      this.f_h = var1;
      DiscordB var2 = this.f_i;
      if (var2 != null) {
         var2.a(var1);
      }
   }

   private void E() {
      DiscordB var1 = this.f_i;
      this.f_i = null;
      if (var1 != null) {
         var1.g();
      }

      this.F();
      this.f_j = null;
      if (this.f_e && d(this.f_f)) {
         DiscordB var2 = new DiscordB(this.f_f, this);
         var2.a(this.f_h);
         this.f_i = var2;
         var2.f();
      }
   }

   private void F() {
      this.f_l = null;
      this.f_n = false;
      this.f_q = null;
      this.f_o = DiscordD.I_a.NONE;
      this.f_s++;
      this.f_u = false;
      this.f_t = DiscordF.I_d.a;
      this.f_v = null;
      this.f_w = "";
      this.f_x.clear();
      this.f_y.clear();
      this.f_z = null;
      this.f_A = "";
      this.f_B = -1;
      this.f_C = List.of();
      this.f_E.clear();
      this.f_F.clear();
      this.f_D = false;
   }

   public static boolean d(String var0) {
      return var0 != null && var0.matches("\\d{15,22}");
   }

   public DiscordD.I_c c() {
      if (!this.f_e) {
         return DiscordD.I_c.OFF;
      } else if (this.f_f.isEmpty()) {
         return DiscordD.I_c.NO_APP_ID;
      } else if (!d(this.f_f)) {
         return DiscordD.I_c.BAD_APP_ID;
      } else {
         DiscordB var1 = this.f_i;
         if (var1 == null) {
            return DiscordD.I_c.SEARCHING;
         } else if (var1.c()) {
            return DiscordD.I_c.CONNECTED;
         } else if (this.f_j != null) {
            return DiscordD.I_c.REJECTED;
         } else {
            return var1.b() == DiscordB.I_d.HANDSHAKE ? DiscordD.I_c.CONNECTING : DiscordD.I_c.SEARCHING;
         }
      }
   }

   public String d() {
      if (this.f_j != null) {
         return this.f_j;
      }

      DiscordB var1 = this.f_i;
      String var2 = var1 == null ? null : var1.d();
      return var2 == null ? "" : var2;
   }

   public boolean e() {
      DiscordB var1 = this.f_i;
      return var1 != null && var1.c();
   }

   public String f() {
      return this.f_f;
   }

   public DiscordF.I_e g() {
      return this.f_q;
   }

   public DiscordD.I_a h() {
      return this.f_o;
   }

   public boolean i() {
      return this.f_o == DiscordD.I_a.LINKED;
   }

   public String j() {
      return this.f_p;
   }

   public boolean k() {
      return DiscordE.a().a(this.f_f);
   }

   public DiscordD.I_b l() {
      return this.f_N;
   }

   private void c(String var1, boolean var2) {
      this.f_N = new DiscordD.I_b(this.f_N.a() + 1L, var1, var2);
   }

   @Override
   public void a(DiscordB var1, JsonObject var2) {
      if (var1 == this.f_i) {
         this.f_j = null;
         this.f_q = DiscordF.I_e.a(DiscordF.b(var2, "user"));
         this.f_l = null;
         this.f_m = 0L;
         f_a.info("[discord] connected{}", this.f_q == null ? "" : " as " + this.f_q.a());
         if (DiscordE.a().a(this.f_f)) {
            this.H();
         }
      }
   }

   @Override
   public void a(DiscordB var1, String var2) {
      DiscordB var3 = this.f_i;
      if (var1 == var3) {
         if (var2 != null && var2.contains("(4")) {
            this.f_j = var2;
         }

         DiscordD.I_a var4 = this.f_o;
         this.F();
         if (var4 == DiscordD.I_a.LINKED && this.f_e && var3 != null) {
            this.c("Lost the connection to Discord. Reconnecting…", true);
         }
      }
   }

   @Override
   public void a(DiscordB var1, String var2, JsonObject var3) {
      if (var1 == this.f_i) {
         switch (var2) {
            case "VOICE_SETTINGS_UPDATE":
               this.b(var3);
               break;
            case "VOICE_CHANNEL_SELECT":
               String var13 = DiscordB.a(var3, "channel_id");
               if (var13.isEmpty()) {
                  this.c((JsonObject)null);
               } else {
                  this.J();
               }
               break;
            case "VOICE_STATE_CREATE":
            case "VOICE_STATE_UPDATE":
               DiscordF.I_c var12 = DiscordF.I_c.a(var3);
               if (var12 != null) {
                  DiscordF.I_c var14 = this.f_x.get(var12.m_c());
                  Long var8 = this.f_M.get(var12.m_c());
                  if (var14 != null && var8 != null && System.currentTimeMillis() < var8) {
                     var12 = var12.a(var14.l());
                  }

                  this.f_x.put(var12.m_c(), var12);
               }
               break;
            case "VOICE_STATE_DELETE":
               DiscordF.I_c var11 = DiscordF.I_c.a(var3);
               if (var11 != null) {
                  this.f_x.remove(var11.m_c());
                  this.f_y.remove(var11.m_c());
                  DiscordF.I_e var7 = this.f_q;
                  if (var7 != null && var7.b().equals(var11.m_c())) {
                     this.c((JsonObject)null);
                  }
               }
               break;
            case "SPEAKING_START":
               String var10 = DiscordB.a(var3, "user_id");
               if (!var10.isEmpty()) {
                  this.f_y.put(var10, System.currentTimeMillis());
               }
               break;
            case "SPEAKING_STOP":
               String var9 = DiscordB.a(var3, "user_id");
               if (!var9.isEmpty()) {
                  this.f_y.remove(var9);
               }
               break;
            case "VOICE_CONNECTION_STATUS":
               this.f_A = DiscordB.a(var3, "state");
               double var6 = DiscordF.a(var3, "average_ping", -1.0);
               if (var6 < 0.0) {
                  var6 = DiscordF.a(var3, "last_ping", -1.0);
               }

               this.f_B = (int)Math.round(var6);
         }
      }
   }

   public void a(JsonObject var1) {
      this.f_k = var1 == null ? "null" : var1.toString();
   }

   public void m() {
      DiscordB var1 = this.f_i;
      if (var1 != null && var1.c()) {
         long var2 = System.currentTimeMillis();
         String var4 = this.f_k;
         if (!this.f_n && !var4.equals(this.f_l) && var2 - this.f_m >= 4500L) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("pid", G());
            if (!"null".equals(var4)) {
               var5.add("activity", DiscordB.a(var4));
            }

            this.f_n = true;
            this.f_m = var2;
            var1.a("SET_ACTIVITY", var5).whenComplete((var2x, var3) -> {
               this.f_n = false;
               if (var3 == null) {
                  this.f_l = var4;
               } else {
                  this.f_l = var4;
                  f_a.warn("[discord] SET_ACTIVITY failed: {}", b(var3));
                  this.c("Discord rejected the presence: " + b(var3), true);
               }
            });
         }

         if (this.f_o == DiscordD.I_a.LINKED && var2 - this.f_I >= 90L) {
            int var11 = this.f_G;
            int var6 = this.f_H;
            if (var11 >= 0 || var6 >= 0) {
               JsonObject var12 = new JsonObject();
               if (var11 >= 0) {
                  JsonObject var13 = new JsonObject();
                  var13.addProperty("volume", var11);
                  var12.add("input", var13);
                  this.f_G = -1;
               }

               if (var6 >= 0) {
                  JsonObject var14 = new JsonObject();
                  var14.addProperty("volume", var6);
                  var12.add("output", var14);
                  this.f_H = -1;
               }

               this.f_I = var2;
               this.a("SET_VOICE_SETTINGS", var12, (Consumer<JsonObject>)null);
            } else if (!this.f_L.isEmpty()) {
               for (String var8 : new ArrayList<>(this.f_L.keySet())) {
                  Integer var9 = this.f_L.remove(var8);
                  if (var9 != null) {
                     JsonObject var10 = new JsonObject();
                     var10.addProperty("user_id", var8);
                     var10.addProperty("volume", var9);
                     this.f_I = var2;
                     this.a("SET_USER_VOICE_SETTINGS", var10, (Consumer<JsonObject>)null);
                  }
               }
            }
         }
      }
   }

   private static long G() {
      try {
         return ProcessHandle.current().pid();
      } catch (Throwable var1) {
         return 0L;
      }
   }

   public void n() {
      DiscordB var1 = this.f_i;
      if (var1 == null || !var1.c()) {
         this.j("Discord is not connected. Start the Discord app first.");
      } else if (this.f_o != DiscordD.I_a.WAITING_USER && this.f_o != DiscordD.I_a.EXCHANGING && this.f_o != DiscordD.I_a.AUTHENTICATING) {
         String var2 = DiscordE.a().g();
         this.a(var1, var2.isBlank(), ++this.f_s);
      }
   }

   private void a(DiscordB var1, boolean var2, int var3) {
      String var4 = var2 ? DiscordC.a() : null;
      JsonObject var5 = new JsonObject();
      var5.addProperty("client_id", this.f_f);
      JsonArray var6 = new JsonArray();

      for (String var10 : DiscordC.f_b) {
         var6.add(var10);
      }

      var5.add("scopes", var6);
      if (var4 != null) {
         var5.addProperty("code_challenge", DiscordC.a(var4));
         var5.addProperty("code_challenge_method", "S256");
      }

      this.f_o = DiscordD.I_a.WAITING_USER;
      this.f_p = "";
      var1.a("AUTHORIZE", var5).whenComplete((var4x, var5x) -> {
         if (var3 == this.f_s) {
            if (var5x != null) {
               String var8 = b(var5x);
               if (var4 != null && var8.toLowerCase().contains("code_challenge")) {
                  this.a(var1, false, var3);
               } else {
                  this.j(c(var5x));
               }
            } else {
               String var6x = DiscordB.a(var4x, "code");
               if (var6x.isEmpty()) {
                  this.j("Discord returned no authorization code.");
               } else {
                  this.f_o = DiscordD.I_a.EXCHANGING;
                  String var7 = DiscordE.a().g();
                  DiscordC.b(DiscordC.a(this.f_f, var7, var6x, this.f_g, var4)).whenComplete((var3xx, var4xx) -> {
                     if (var3 == this.f_s) {
                        if (var4xx != null) {
                           this.j(a(var4xx, var7.isBlank()));
                        } else {
                           DiscordE.a().a(this.f_f, var3xx);
                           this.f_r = false;
                           this.b(var3xx.f_a, var3);
                        }
                     }
                  });
               }
            }
         }
      });
   }

   private void H() {
      int var1 = ++this.f_s;
      this.f_r = false;
      DiscordE var2 = DiscordE.a();
      if (var2.e()) {
         this.b(var2.c(), var1);
      } else {
         this.c(var1);
      }
   }

   private void c(int var1) {
      DiscordE var2 = DiscordE.a();
      String var3 = var2.d();
      if (var3.isEmpty()) {
         var2.h();
         this.j("Your Discord link expired. Link again.");
      } else {
         this.f_r = true;
         this.f_o = DiscordD.I_a.EXCHANGING;
         DiscordC.b(DiscordC.a(this.f_f, var2.g(), var3)).whenComplete((var3x, var4) -> {
            if (var4 == null && var3.equals(DiscordE.a().d())) {
               DiscordE.a().a(this.f_f, var3x);
            }

            if (var1 == this.f_s) {
               if (var4 != null) {
                  String var5 = b(var4);
                  if (var5.contains("invalid_grant")) {
                     DiscordE.a().h();
                     this.j("Your Discord link expired or was removed. Link again.");
                  } else {
                     this.j("Could not refresh the Discord link: " + var5);
                  }
               } else {
                  this.b(var3x.f_a, var1);
               }
            }
         });
      }
   }

   private void b(String var1, int var2) {
      DiscordB var3 = this.f_i;
      if (var3 != null && var3.c()) {
         this.f_o = DiscordD.I_a.AUTHENTICATING;
         JsonObject var4 = new JsonObject();
         var4.addProperty("access_token", var1);
         var3.a("AUTHENTICATE", var4).whenComplete((var2x, var3x) -> {
            if (var2 == this.f_s) {
               if (var3x != null) {
                  int var7 = a(var3x) instanceof DiscordB.I_a var5 ? var5.f_a : 0;
                  if (var7 == 4009 && !this.f_r) {
                     this.c(var2);
                  } else {
                     if (var7 == 4009) {
                        DiscordE.a().h();
                        this.j("Discord did not accept the stored link anymore. Link again.");
                     } else {
                        this.j("Discord refused AUTHENTICATE: " + b(var3x));
                     }
                  }
               } else {
                  DiscordF.I_e var4x = DiscordF.I_e.a(DiscordF.b(var2x, "user"));
                  if (var4x != null && !var4x.b().isEmpty()) {
                     this.f_q = var4x;
                     DiscordE.a().c(var4x.a());
                  }

                  this.f_o = DiscordD.I_a.LINKED;
                  this.f_p = "";
                  this.I();
               }
            }
         });
      } else {
         this.f_o = DiscordD.I_a.NONE;
      }
   }

   public void o() {
      this.f_s++;
      DiscordE.a().h();
      this.K();
      this.f_o = DiscordD.I_a.NONE;
      this.f_p = "";
      this.f_u = false;
      this.f_v = null;
      this.f_x.clear();
      this.f_y.clear();
      this.f_C = List.of();
      this.f_E.clear();
      synchronized (this) {
         if (this.f_e) {
            this.E();
         }
      }

      this.c("Discord unlinked. The stored token was deleted.", false);
   }

   private void j(String var1) {
      this.f_o = DiscordD.I_a.FAILED;
      this.f_p = var1;
      this.c(var1, true);
      f_a.info("[discord] {}", var1);
   }

   private static String c(Throwable var0) {
      int var2 = a(var0) instanceof DiscordB.I_a var3 ? var3.f_a : 0;
      String var4 = b(var0);
      if (var2 == 5000 || var4.toLowerCase().contains("cancel") || var4.toLowerCase().contains("denied")) {
         return "Discord refused the link (" + var4 + "). If you did not cancel: only the app owner and its App Testers may use the rpc scope.";
      } else {
         return var2 != 4007 && var2 != 4000
            ? "Discord AUTHORIZE failed: " + var4 + (var2 != 0 ? " (" + var2 + ")" : "")
            : "Discord rejected the request: " + var4 + " (check the Application ID).";
      }
   }

   private static String a(Throwable var0, boolean var1) {
      String var2 = b(var0);
      String var3 = var2.toLowerCase();
      if (!var1 || !var3.contains("invalid_client") && !var3.contains("client_secret")) {
         return var3.contains("redirect_uri") ? var2 + " — add the redirect URI (Advanced) under OAuth2 → Redirects in the Developer Portal." : var2;
      } else {
         return var2 + " — add the client secret in Advanced, or switch on \"Public Client\" in the Developer Portal.";
      }
   }

   private void I() {
      for (String var4 : new String[]{"VOICE_CHANNEL_SELECT", "VOICE_SETTINGS_UPDATE", "VOICE_CONNECTION_STATUS"}) {
         this.a(var4, (String)null);
      }

      this.a("GET_VOICE_SETTINGS", null, this::b);
      this.J();
   }

   private void J() {
      this.a("GET_SELECTED_VOICE_CHANNEL", null, var1 -> this.c(var1 != null && var1.has("id") ? var1 : null));
   }

   private void b(JsonObject var1) {
      if (var1 != null) {
         DiscordF.I_d var2 = this.f_t;
         DiscordF.I_d var3 = var2.a(var1);
         long var4 = System.currentTimeMillis();
         if (var4 < this.f_J) {
            var3 = var3.a(var2.b());
         }

         if (var4 < this.f_K) {
            var3 = var3.b(var2.c());
         }

         this.f_t = var3;
         this.f_u = true;
      }
   }

   private void c(JsonObject var1) {
      DiscordF.I_a var2 = DiscordF.I_a.a(var1);
      String var3 = this.f_z;
      if (var2 == null) {
         this.K();
         this.f_v = null;
         this.f_x.clear();
         this.f_y.clear();
         this.f_B = -1;
      } else {
         if (var3 != null && !var3.equals(var2.c())) {
            this.K();
         }

         this.f_v = var2;
         this.f_x.clear();
         this.f_y.clear();

         for (DiscordF.I_c var5 : DiscordF.a(var1)) {
            this.f_x.put(var5.m_c(), var5);
         }

         this.f_w = this.k(var2.e());
         if (!var2.c().equals(this.f_z)) {
            this.f_z = var2.c();

            for (String var7 : new String[]{"VOICE_STATE_CREATE", "VOICE_STATE_UPDATE", "VOICE_STATE_DELETE", "SPEAKING_START", "SPEAKING_STOP"}) {
               this.a(var7, var2.c());
            }
         }

         if (this.f_w.isEmpty() && !var2.e().isEmpty() && !var2.m_b()) {
            JsonObject var9 = new JsonObject();
            var9.addProperty("guild_id", var2.e());
            this.a("GET_GUILD", var9, var2x -> {
               DiscordF.I_a var3x = this.f_v;
               if (var2x != null && var3x != null && var3x.e().equals(var2.e())) {
                  this.f_w = DiscordB.a(var2x, "name");
               }
            });
         }
      }
   }

   private String k(String var1) {
      for (DiscordF.I_b var3 : this.f_C) {
         if (var3.a().equals(var1)) {
            return var3.b();
         }
      }

      return "";
   }

   private void K() {
      String var1 = this.f_z;
      this.f_z = null;
      if (var1 != null) {
         DiscordB var2 = this.f_i;
         if (var2 != null && var2.c()) {
            for (String var6 : new String[]{"VOICE_STATE_CREATE", "VOICE_STATE_UPDATE", "VOICE_STATE_DELETE", "SPEAKING_START", "SPEAKING_STOP"}) {
               JsonObject var7 = new JsonObject();
               var7.addProperty("channel_id", var1);
               var2.a("UNSUBSCRIBE", var7, var6);
            }
         }
      }
   }

   private void a(String var1, String var2) {
      DiscordB var3 = this.f_i;
      if (var3 != null && var3.c()) {
         JsonObject var4 = new JsonObject();
         if (var2 != null) {
            var4.addProperty("channel_id", var2);
         }

         var3.a("SUBSCRIBE", var4, var1).whenComplete((var1x, var2x) -> {
            if (var2x != null) {
               f_a.info("[discord] SUBSCRIBE {} failed: {}", var1, b(var2x));
            }
         });
      }
   }

   private void a(String var1, JsonObject var2, Consumer<JsonObject> var3) {
      DiscordB var4 = this.f_i;
      if (var4 != null && var4.c() && this.f_o == DiscordD.I_a.LINKED) {
         var4.a(var1, var2).whenComplete((var3x, var4x) -> {
            if (var4x != null) {
               String var5 = b(var4x);
               this.c(var1 + ": " + var5, true);
               if (var3 != null && var1.startsWith("GET_SELECTED")) {
                  var3.accept(null);
               }
            } else {
               if (var3 != null) {
                  var3.accept(var3x);
               }
            }
         });
      }
   }

   public boolean p() {
      return this.f_o == DiscordD.I_a.LINKED && this.f_u;
   }

   public DiscordF.I_d q() {
      return this.f_t;
   }

   public DiscordF.I_a r() {
      return this.f_v;
   }

   public String s() {
      return this.f_w;
   }

   public String t() {
      return this.f_A;
   }

   public int u() {
      return this.f_B;
   }

   public List<DiscordF.I_c> v() {
      ArrayList var1 = new ArrayList<>(this.f_x.values());
      DiscordF.I_e var2 = this.f_q;
      String var3 = var2 == null ? "" : var2.b();
      var1.sort(Comparator.<DiscordF.I_c>comparingInt(var1x -> var1x.m_c().equals(var3) ? 0 : 1).thenComparing(var0 -> var0.m_d().toLowerCase()));
      return var1;
   }

   public boolean e(String var1) {
      return this.f_y.containsKey(var1);
   }

   public boolean f(String var1) {
      DiscordF.I_e var2 = this.f_q;
      return var2 != null && var2.b().equals(var1);
   }

   public void b(boolean var1) {
      if (this.p()) {
         this.f_t = this.f_t.a(var1);
         JsonObject var2 = new JsonObject();
         var2.addProperty("mute", var1);
         this.a("SET_VOICE_SETTINGS", var2, this::b);
      }
   }

   public void c(boolean var1) {
      if (this.p()) {
         this.f_t = this.f_t.b(var1);
         JsonObject var2 = new JsonObject();
         var2.addProperty("deaf", var1);
         this.a("SET_VOICE_SETTINGS", var2, this::b);
      }
   }

   public boolean w() {
      boolean var1 = !this.f_t.d();
      this.b(var1);
      return var1;
   }

   public boolean x() {
      boolean var1 = !this.f_t.e();
      this.c(var1);
      return var1;
   }

   public void a(int var1) {
      var1 = Math.max(0, Math.min(100, var1));
      this.f_t = this.f_t.a(var1);
      this.f_G = var1;
      this.f_J = System.currentTimeMillis() + 1500L;
   }

   public void b(int var1) {
      var1 = Math.max(0, Math.min(200, var1));
      this.f_t = this.f_t.b(var1);
      this.f_H = var1;
      this.f_K = System.currentTimeMillis() + 1500L;
   }

   public void d(boolean var1) {
      if (this.p()) {
         String var2 = var1 ? "PUSH_TO_TALK" : "VOICE_ACTIVITY";
         this.f_t = this.f_t.a(var2);
         JsonObject var3 = new JsonObject();
         var3.addProperty("type", var2);
         JsonObject var4 = new JsonObject();
         var4.add("mode", var3);
         this.a("SET_VOICE_SETTINGS", var4, this::b);
      }
   }

   public void a(String var1, boolean var2) {
      if (this.p()) {
         this.f_t = this.f_t.a(var1, var2);
         JsonObject var3 = new JsonObject();
         var3.addProperty(var1, var2);
         this.a("SET_VOICE_SETTINGS", var3, this::b);
      }
   }

   public void a(String var1, int var2) {
      var2 = Math.max(0, Math.min(200, var2));
      DiscordF.I_c var3 = this.f_x.get(var1);
      if (var3 != null) {
         this.f_x.put(var1, var3.a(var2));
      }

      this.f_L.put(var1, var2);
      this.f_M.put(var1, System.currentTimeMillis() + 1500L);
   }

   public void b(String var1, boolean var2) {
      DiscordF.I_c var3 = this.f_x.get(var1);
      if (var3 != null) {
         this.f_x.put(var1, var3.a(var2));
      }

      JsonObject var4 = new JsonObject();
      var4.addProperty("user_id", var1);
      var4.addProperty("mute", var2);
      this.a("SET_USER_VOICE_SETTINGS", var4, (Consumer<JsonObject>)null);
   }

   public void y() {
      JsonObject var1 = new JsonObject();
      var1.add("channel_id", JsonNull.INSTANCE);
      this.a("SELECT_VOICE_CHANNEL", var1, var1x -> this.c((JsonObject)null));
   }

   public void g(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("channel_id", var1);
      var2.addProperty("force", true);
      this.a("SELECT_VOICE_CHANNEL", var2, var1x -> this.c(var1x != null && var1x.has("id") ? var1x : null));
   }

   public List<DiscordF.I_b> z() {
      return this.f_C;
   }

   public boolean A() {
      return this.f_D;
   }

   public boolean B() {
      return System.currentTimeMillis() - this.f_O > 10000L;
   }

   public void C() {
      if (!this.f_D && this.p()) {
         this.f_D = true;
         DiscordB var1 = this.f_i;
         if (var1 == null) {
            this.f_D = false;
         } else {
            var1.a("GET_GUILDS", null).whenComplete((var1x, var2) -> {
               this.f_O = System.currentTimeMillis();
               this.f_D = false;
               if (var2 != null) {
                  this.c("GET_GUILDS: " + b(var2), true);
               } else {
                  List<DiscordF.I_b> var3 = DiscordF.b(var1x);
                  var3.sort(Comparator.comparing(var0 -> var0.b().toLowerCase()));
                  this.f_C = List.copyOf(var3);
                  DiscordF.I_a var4 = this.f_v;
                  if (var4 != null && this.f_w.isEmpty()) {
                     this.f_w = this.k(var4.e());
                  }
               }
            });
         }
      }
   }

   public List<DiscordF.I_a> h(String var1) {
      return this.f_E.get(var1);
   }

   public void i(String var1) {
      if (var1 != null && !this.f_E.containsKey(var1) && this.f_F.add(var1)) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("guild_id", var1);
         DiscordB var3 = this.f_i;
         if (var3 != null && this.p()) {
            var3.a("GET_CHANNELS", var2).whenComplete((var2x, var3x) -> {
               this.f_F.remove(var1);
               if (var3x != null) {
                  this.c("GET_CHANNELS: " + b(var3x), true);
                  this.f_E.put(var1, List.of());
               } else {
                  this.f_E.put(var1, List.copyOf(DiscordF.a(var2x, var1)));
               }
            });
         } else {
            this.f_F.remove(var1);
         }
      }
   }

   public static Path D() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("discord");
   }

   public static CompletableFuture<Path> a(int var0, int var1) {
      return CompletableFuture.supplyAsync(() -> {
         try {
            Path var2 = D();
            Files.createDirectories(var2);

            int[] var3;
            int var4;
            int var5;
            try (InputStream var6 = DiscordD.class.getResourceAsStream("/assets/duelsenjoyer/textures/gui/logo.png")) {
               if (var6 == null) {
                  throw new IllegalStateException("logo.png missing in the mod jar");
               }

               NativeImage var7 = NativeImage.read(var6);

               try {
                  var4 = var7.getWidth();
                  var5 = var7.getHeight();
                  var3 = new int[var4 * var5];

                  for (int var8 = 0; var8 < var5; var8++) {
                     for (int var9 = 0; var9 < var4; var9++) {
                        var3[var8 * var4 + var9] = var7.getPixel(var9, var8);
                     }
                  }
               } catch (Throwable var14) {
                  if (var7 != null) {
                     try {
                        var7.close();
                     } catch (Throwable var13) {
                        var14.addSuppressed(var13);
                     }
                  }

                  throw var14;
               }

               if (var7 != null) {
                  var7.close();
               }
            }

            int var17 = var0 & 16777215;
            int var18 = var1 & 16777215;
            a(DiscordA.a(var3, var4, var5, 1024, var17, var18), 1024, var2.resolve("logo.png"));

            for (String var11 : DiscordA.f_a) {
               a(DiscordA.a(var11, 512, var17, var18), 512, var2.resolve(var11 + ".png"));
            }

            return var2;
         } catch (Exception var16) {
            throw new CompletionException(var16);
         }
      });
   }

   private static void a(int[] var0, int var1, Path var2) throws Exception {
      NativeImage var3 = new NativeImage(var1, var1, false);

      try {
         for (int var4 = 0; var4 < var1; var4++) {
            for (int var5 = 0; var5 < var1; var5++) {
               var3.setPixel(var5, var4, var0[var4 * var1 + var5]);
            }
         }

         var3.writeToFile(var2);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
   }

   static Throwable a(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1 && !(var1 instanceof DiscordB.I_a) && !(var1 instanceof DiscordC.I_a)) {
         var1 = var1.getCause();
      }

      return var1;
   }

   public static String b(Throwable var0) {
      Throwable var1 = a(var0);
      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   public enum I_a {
      NONE,
      WAITING_USER,
      EXCHANGING,
      AUTHENTICATING,
      LINKED,
      FAILED;
   }

   public record I_b(long a, String b, boolean c) {
   }

   public enum I_c {
      OFF,
      NO_APP_ID,
      BAD_APP_ID,
      SEARCHING,
      CONNECTING,
      REJECTED,
      CONNECTED;
   }
}
