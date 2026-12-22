package com.duelsenjoyer.client.util.discord;

import com.duelsenjoyer.client.util.ServerUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Base64;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DiscordE {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer/Discord");
   private static final Gson f_b = new GsonBuilder().setPrettyPrinting().create();
   private static DiscordE f_c;
   private final byte[] f_d = k();
   private String f_e = "";
   private String f_f = "";
   private String f_g = "";
   private long f_h;
   private String f_i = "";
   private String f_j = "";
   private String f_k = "";
   private boolean f_l;

   private DiscordE() {
      this.i();
   }

   public static synchronized DiscordE a() {
      if (f_c == null) {
         f_c = new DiscordE();
      }

      return f_c;
   }

   static Path b() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("discord.json");
   }

   public synchronized boolean a(String var1) {
      return this.f_g.isEmpty() && this.f_f.isEmpty() ? false : this.f_e.equals(var1);
   }

   public synchronized String c() {
      return this.f_f;
   }

   public synchronized String d() {
      return this.f_g;
   }

   public synchronized boolean e() {
      return !this.f_f.isEmpty() && System.currentTimeMillis() < this.f_h - 300000L;
   }

   public synchronized String f() {
      return this.f_j;
   }

   public synchronized String g() {
      return this.f_k;
   }

   public synchronized void b(String var1) {
      this.f_k = var1 == null ? "" : var1.trim();
      this.j();
   }

   public synchronized void c(String var1) {
      if (var1 != null && !var1.equals(this.f_j)) {
         this.f_j = var1;
         this.j();
      }
   }

   public synchronized void a(String var1, DiscordC.I_b var2) {
      this.f_e = var1 == null ? "" : var1;
      this.f_f = var2.f_a == null ? "" : var2.f_a;
      if (var2.f_b != null && !var2.f_b.isEmpty()) {
         this.f_g = var2.f_b;
      }

      this.f_h = var2.f_c;
      this.f_i = var2.f_d == null ? "" : var2.f_d;
      this.j();
   }

   public synchronized void h() {
      this.f_e = "";
      this.f_f = "";
      this.f_g = "";
      this.f_h = 0L;
      this.f_i = "";
      this.f_j = "";
      this.j();
   }

   private void i() {
      Path var1 = b();
      if (Files.exists(var1)) {
         try {
            JsonObject var2 = (JsonObject)f_b.fromJson(Files.readString(var1, StandardCharsets.UTF_8), JsonObject.class);
            if (var2 == null) {
               return;
            }

            this.f_e = DiscordB.a(var2, "clientId");
            this.f_f = this.e(DiscordB.a(var2, "accessToken"));
            this.f_g = this.e(DiscordB.a(var2, "refreshToken"));
            this.f_k = this.e(DiscordB.a(var2, "clientSecret"));
            this.f_i = DiscordB.a(var2, "scope");
            this.f_j = DiscordB.a(var2, "userName");

            try {
               this.f_h = var2.has("expiresAt") ? var2.get("expiresAt").getAsLong() : 0L;
            } catch (RuntimeException var4) {
            }
         } catch (Exception var5) {
            f_a.warn("Could not read discord.json ({}), starting unlinked", var5.toString());
            this.f_l = !com.duelsenjoyer.client.util.FileUtil.a(var1);
         }
      }
   }

   private void j() {
      if (!this.f_l) {
         JsonObject var1 = new JsonObject();
         var1.addProperty("clientId", this.f_e);
         var1.addProperty("accessToken", this.d(this.f_f));
         var1.addProperty("refreshToken", this.d(this.f_g));
         var1.addProperty("expiresAt", this.f_h);
         var1.addProperty("scope", this.f_i);
         var1.addProperty("userName", this.f_j);
         var1.addProperty("clientSecret", this.d(this.f_k));
         Path var2 = b();

         try {
            Files.createDirectories(var2.getParent());
            Path var3 = var2.resolveSibling("discord.json.tmp");
            Files.writeString(var3, f_b.toJson(var1), StandardCharsets.UTF_8);
            ServerUtil.a(var3, var2);
         } catch (IOException var4) {
            f_a.warn("Could not write discord.json: {}", var4.toString());
         }
      }
   }

   private String d(String var1) {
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

   private String e(String var1) {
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

   private static byte[] k() {
      String var0 = "dej-discord|"
         + System.getProperty("user.name", "?")
         + "|"
         + System.getProperty("user.home", "?")
         + "|"
         + System.getProperty("os.name", "?");

      try {
         return MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8));
      } catch (Exception var2) {
         return var0.getBytes(StandardCharsets.UTF_8);
      }
   }
}
