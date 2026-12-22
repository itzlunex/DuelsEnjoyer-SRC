package com.duelsenjoyer.client.util.discord;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DiscordB {
   private static final Logger f_b = LoggerFactory.getLogger("DuelsEnjoyer/Discord");
   private static final long f_c = 15000000000L;
   private static final long f_d = 10000000000L;
   static volatile Supplier<DiscordH> f_a = DiscordH::d;
   private final String f_e;
   private final DiscordB.I_b f_f;
   private volatile boolean f_g;
   private volatile boolean f_h;
   private volatile boolean f_i;
   private volatile DiscordB.I_d f_j = DiscordB.I_d.STOPPED;
   private volatile String f_k;
   private volatile String f_l;
   private Thread f_m;
   private final ArrayBlockingQueue<byte[]> f_n = new ArrayBlockingQueue<>(64);
   private final Map<String, DiscordB.I_c> f_o = new ConcurrentHashMap<>();
   private boolean f_p;

   public DiscordB(String var1, DiscordB.I_b var2) {
      this.f_e = var1;
      this.f_f = var2;
   }

   public String a() {
      return this.f_e;
   }

   public DiscordB.I_d b() {
      return this.f_j;
   }

   public boolean c() {
      return this.f_j == DiscordB.I_d.READY;
   }

   public String d() {
      return this.f_k;
   }

   public String e() {
      return this.f_l;
   }

   public void a(boolean var1) {
      this.f_g = var1;
   }

   public synchronized void f() {
      if (!this.f_h) {
         this.f_h = true;
         this.f_i = false;
         this.f_j = DiscordB.I_d.SEARCHING;
         this.f_m = new Thread(this::i, "DuelsEnjoyer-DiscordIPC");
         this.f_m.setDaemon(true);
         this.f_m.setPriority(2);
         this.f_m.start();
      }
   }

   public synchronized void g() {
      this.f_h = false;
      Thread var1 = this.f_m;
      if (var1 != null) {
         var1.interrupt();
      }

      this.f_m = null;
   }

   public synchronized void h() {
      if (this.f_h) {
         if (this.f_j != DiscordB.I_d.READY) {
            this.g();
         } else {
            this.f_i = true;
         }
      }
   }

   public CompletableFuture<JsonObject> a(String var1, JsonObject var2) {
      return this.a(var1, var2, null);
   }

   public CompletableFuture<JsonObject> a(String var1, JsonObject var2, String var3) {
      if (this.f_j == DiscordB.I_d.READY && !this.f_i) {
         String var4 = UUID.randomUUID().toString();
         JsonObject var5 = new JsonObject();
         var5.addProperty("cmd", var1);
         var5.add("args", var2 == null ? new JsonObject() : var2);
         if (var3 != null) {
            var5.addProperty("evt", var3);
         }

         var5.addProperty("nonce", var4);
         DiscordB.I_c var6 = new DiscordB.I_c(var1);
         this.f_o.put(var4, var6);
         if (!this.f_n.offer(DiscordG.a(1, var5.toString()))) {
            this.f_o.remove(var4);
            var6.f_a.completeExceptionally(new DiscordB.I_a(0, "Too many Discord requests at once"));
         } else if (this.f_g) {
            f_b.info("[discord] >> {}", b(var5.toString()));
         }

         return var6.f_a;
      } else {
         return CompletableFuture.failedFuture(new DiscordB.I_a(0, "Not connected to Discord"));
      }
   }

   private void i() {
      long var1 = 1000L;

      while (this.f_h) {
         this.f_j = DiscordB.I_d.SEARCHING;
         DiscordH var3 = f_a.get();
         if (var3 == null) {
            this.f_k = "Discord is not running";
            this.f_l = null;
            if (!this.b(var1)) {
               break;
            }

            var1 = Math.min(30000L, var1 * 2L);
         } else {
            this.f_l = var3.b();
            String var4 = null;
            boolean var5 = false;

            try {
               var4 = this.a(var3);
               if (var4 != null && var4.startsWith("!")) {
                  var5 = true;
                  var4 = var4.substring(1);
               }

               if (this.f_p) {
                  var1 = 1000L;
               }
            } catch (IOException var19) {
               var4 = var19.getMessage() == null ? var19.getClass().getSimpleName() : var19.getMessage();
            } catch (RuntimeException var20) {
               var4 = var20.toString();
               f_b.warn("[discord] IPC loop error", var20);
            } finally {
               var3.a();
               boolean var9 = this.f_p;
               this.f_p = false;
               this.f_j = this.f_h ? DiscordB.I_d.SEARCHING : DiscordB.I_d.STOPPED;
               this.f_n.clear();
               this.c(var4 == null ? "Connection to Discord closed" : var4);
               if (var4 != null) {
                  this.f_k = var4;
               }

               if (var9 || var5) {
                  try {
                     this.f_f.a(this, var4);
                  } catch (RuntimeException var18) {
                     f_b.warn("[discord] listener failed", var18);
                  }
               }
            }

            if (this.f_i) {
               this.f_h = false;
               break;
            }

            if (!this.f_h) {
               break;
            }

            long var6 = var5 ? 60000L : var1;
            if (!this.b(var6)) {
               break;
            }

            var1 = Math.min(30000L, var1 * 2L);
         }
      }

      this.f_j = DiscordB.I_d.STOPPED;
      this.c("Discord connection stopped");
   }

   private String a(DiscordH var1) throws IOException {
      JsonObject var2 = new JsonObject();
      var2.addProperty("v", 1);
      var2.addProperty("client_id", this.f_e);
      var1.a(DiscordG.a(0, var2.toString()));
      this.f_j = DiscordB.I_d.HANDSHAKE;
      long var3 = System.nanoTime();
      long var5 = var3;
      long var7 = var3;
      DiscordG.I_a var9 = new DiscordG.I_a();
      byte[] var10 = new byte[16384];

      while (this.f_h) {
         boolean var11 = false;
         int var12 = var1.a(var10, 0, var10.length);
         if (var12 < 0) {
            return "Discord closed the connection";
         }

         if (var12 > 0) {
            var11 = true;
            var9.a(var10, 0, var12);

            DiscordG var13;
            while ((var13 = var9.a()) != null) {
               String var14 = this.a(var1, var13);
               if (var14 != null) {
                  return var14;
               }
            }
         }

         long var19 = System.nanoTime();
         if (this.f_j == DiscordB.I_d.HANDSHAKE && var19 - var3 > 15000000000L) {
            return "Discord did not answer the handshake";
         }

         if (this.f_j == DiscordB.I_d.READY) {
            byte[] var15;
            while ((var15 = this.f_n.poll()) != null) {
               var1.a(var15);
               var11 = true;
            }

            if (this.f_i) {
               this.b(150L);

               try {
                  var1.a(DiscordG.a(2, "{}"));
               } catch (IOException var17) {
               }

               return "Closed";
            }

            if (var19 - var5 > 10000000000L) {
               var5 = var19;
               var1.a(DiscordG.a(3, "{\"t\":" + System.currentTimeMillis() + "}"));
            }
         }

         if (var19 - var7 > 1000000000L) {
            var7 = var19;
            this.a(var19);
         }

         if (!var11) {
            try {
               byte[] var20 = this.f_j == DiscordB.I_d.READY ? this.f_n.poll(12L, TimeUnit.MILLISECONDS) : null;
               if (var20 == null && this.f_j != DiscordB.I_d.READY) {
                  Thread.sleep(12L);
               }

               if (var20 != null) {
                  var1.a(var20);
               }
            } catch (InterruptedException var18) {
               if (!this.f_h) {
                  return null;
               }
            }
         }
      }

      return null;
   }

   private String a(DiscordH var1, DiscordG var2) throws IOException {
      switch (var2.f_g) {
         case 1:
            JsonObject var11 = a(var2.f_h);
            if (var11 == null) {
               return null;
            } else {
               if (this.f_g) {
                  f_b.info("[discord] << {}", b(var2.f_h));
               }

               String var12 = a(var11, "cmd");
               String var13 = a(var11, "evt");
               JsonObject var14 = var11.has("data") && var11.get("data").isJsonObject() ? var11.getAsJsonObject("data") : new JsonObject();
               String var7 = a(var11, "nonce");
               if ("DISPATCH".equals(var12) && "READY".equals(var13)) {
                  this.f_j = DiscordB.I_d.READY;
                  this.f_p = true;
                  this.f_k = null;
                  this.f_f.a(this, var14);
                  return null;
               } else {
                  if (!var7.isEmpty()) {
                     DiscordB.I_c var8 = this.f_o.remove(var7);
                     if (var8 != null) {
                        if ("ERROR".equals(var13)) {
                           int var9 = var14.has("code") ? a(var14.get("code")) : 0;
                           String var10 = a(var14, "message");
                           f_b.info("[discord] {} failed: {} {}", new Object[]{var8.f_c, var9, var10});
                           var8.f_a.completeExceptionally(new DiscordB.I_a(var9, var10));
                        } else {
                           var8.f_a.complete(var14);
                        }

                        return null;
                     }
                  }

                  if ("DISPATCH".equals(var12) && !var13.isEmpty()) {
                     this.f_f.a(this, var13, var14);
                  } else if ("ERROR".equals(var13)) {
                     f_b.info("[discord] error without request: {}", b(var2.f_h));
                     if (this.f_j == DiscordB.I_d.HANDSHAKE) {
                        return "!" + a(var14, "message");
                     }
                  }

                  return null;
               }
            }
         case 2:
            JsonObject var3 = a(var2.f_h);
            int var4 = var3 != null && var3.has("code") ? a(var3.get("code")) : 0;
            String var5 = var3 != null && var3.has("message") ? a(var3, "message") : "";
            f_b.info("[discord] closed by Discord: {} {}", var4, var5);
            String var6 = "Discord closed the connection" + (var5.isEmpty() ? "" : ": " + var5) + (var4 != 0 ? " (" + var4 + ")" : "");
            return var4 >= 4000 && var4 < 5000 ? "!" + var6 : var6;
         case 3:
            var1.a(DiscordG.a(4, var2.f_h));
            return null;
         case 4:
            return null;
         default:
            return null;
      }
   }

   private void a(long var1) {
      Iterator var3 = this.f_o.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         long var5 = "AUTHORIZE".equals(((DiscordB.I_c)var4.getValue()).f_c) ? 180000000000L : 15000000000L;
         if (var1 - ((DiscordB.I_c)var4.getValue()).f_b > var5) {
            var3.remove();
            ((DiscordB.I_c)var4.getValue()).f_a.completeExceptionally(new DiscordB.I_a(0, "Discord did not answer (" + ((DiscordB.I_c)var4.getValue()).f_c + ")"));
         }
      }
   }

   private void c(String var1) {
      ArrayList<DiscordB.I_c> var2 = new ArrayList<>(this.f_o.values());
      this.f_o.clear();

      for (DiscordB.I_c var4 : var2) {
         var4.f_a.completeExceptionally(new DiscordB.I_a(0, var1));
      }
   }

   private boolean b(long var1) {
      try {
         Thread.sleep(var1);
         return this.f_h;
      } catch (InterruptedException var4) {
         return this.f_h;
      }
   }

   static JsonObject a(String var0) {
      try {
         JsonElement var1 = JsonParser.parseString(var0);
         return var1 != null && var1.isJsonObject() ? var1.getAsJsonObject() : null;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   static String a(JsonObject var0, String var1) {
      if (var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull()) {
         try {
            return var0.get(var1).getAsString();
         } catch (RuntimeException var3) {
            return "";
         }
      } else {
         return "";
      }
   }

   static int a(JsonElement var0) {
      try {
         return var0.getAsInt();
      } catch (RuntimeException var2) {
         return 0;
      }
   }

   static String b(String var0) {
      return var0.replaceAll("(\"(?:access_token|code|refresh_token|code_verifier)\"\\s*:\\s*\")[^\"]*\"", "$1***\"");
   }

   public static final class I_a extends RuntimeException {
      public final int f_a;

      public I_a(int var1, String var2) {
         super(var2 != null && !var2.isBlank() ? var2 : "Unknown Discord error");
         this.f_a = var1;
      }
   }

   public interface I_b {
      void a(DiscordB var1, JsonObject var2);

      void a(DiscordB var1, String var2, JsonObject var3);

      void a(DiscordB var1, String var2);
   }

   private static final class I_c {
      final CompletableFuture<JsonObject> f_a = new CompletableFuture<>();
      final long f_b = System.nanoTime();
      final String f_c;

      I_c(String var1) {
         this.f_c = var1;
      }
   }

   public enum I_d {
      STOPPED,
      SEARCHING,
      HANDSHAKE,
      READY;
   }
}
