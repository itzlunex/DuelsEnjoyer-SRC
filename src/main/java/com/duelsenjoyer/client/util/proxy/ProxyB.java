package com.duelsenjoyer.client.util.proxy;

import com.duelsenjoyer.client.util.ServerUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Base64;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ProxyB {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer/Proxy");
   private static final Gson f_b = new Gson();
   private static final ProxyB f_c = new ProxyB();
   private final byte[] f_d = f();
   private volatile String f_e = "";
   private boolean f_f;

   private ProxyB() {
   }

   public static ProxyB a() {
      return f_c;
   }

   private static Path c() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("proxy.json");
   }

   public synchronized String b() {
      if (!this.f_f) {
         this.d();
      }

      return this.f_e;
   }

   public synchronized void a(String var1) {
      this.f_e = var1 == null ? "" : var1;
      this.e();
   }

   private void d() {
      this.f_f = true;
      Path var1 = c();
      if (Files.exists(var1)) {
         try {
            JsonObject var2 = (JsonObject)f_b.fromJson(Files.readString(var1, StandardCharsets.UTF_8), JsonObject.class);
            if (var2 != null && var2.has("pw")) {
               this.f_e = this.c(var2.get("pw").getAsString());
            }
         } catch (Exception var3) {
            f_a.warn("Could not read proxy.json ({})", var3.toString());
         }
      }
   }

   private void e() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("pw", this.b(this.f_e));
      Path var2 = c();

      try {
         Files.createDirectories(var2.getParent());
         Path var3 = var2.resolveSibling("proxy.json.tmp");
         Files.writeString(var3, f_b.toJson(var1), StandardCharsets.UTF_8);
         ServerUtil.a(var3, var2);
      } catch (Exception var4) {
         f_a.warn("Could not write proxy.json: {}", var4.toString());
      }
   }

   private String b(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         byte[] var2 = var1.getBytes(StandardCharsets.UTF_8);
         byte[] var3 = new byte[var2.length];

         for (int var4 = 0; var4 < var2.length; var4++) {
            var3[var4] = (byte)(var2[var4] ^ this.f_d[var4 % this.f_d.length]);
         }

         return Base64.getEncoder().encodeToString(var3);
      } else {
         return "";
      }
   }

   private String c(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         try {
            byte[] var2 = Base64.getDecoder().decode(var1);
            byte[] var3 = new byte[var2.length];

            for (int var4 = 0; var4 < var2.length; var4++) {
               var3[var4] = (byte)(var2[var4] ^ this.f_d[var4 % this.f_d.length]);
            }

            return new String(var3, StandardCharsets.UTF_8);
         } catch (Exception var5) {
            return "";
         }
      } else {
         return "";
      }
   }

   private static byte[] f() {
      String var0 = "dej-proxy|" + System.getProperty("user.name", "?") + "|" + System.getProperty("user.home", "?") + "|" + System.getProperty("os.name", "?");

      try {
         return MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8));
      } catch (Exception var2) {
         return var0.getBytes(StandardCharsets.UTF_8);
      }
   }
}
