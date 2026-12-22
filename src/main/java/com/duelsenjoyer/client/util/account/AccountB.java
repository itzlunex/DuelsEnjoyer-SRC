package com.duelsenjoyer.client.util.account;

import com.duelsenjoyer.client.util.ServerUtil;
import com.duelsenjoyer.client.util.FileUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AccountB {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer/Accounts");
   private static final Gson f_b = new GsonBuilder().setPrettyPrinting().create();
   private static AccountB f_c;
   private final List<AccountA> f_d = new ArrayList<>();
   private UUID f_e;
   private final byte[] f_f = h();
   private boolean f_g;

   private AccountB() {
      this.f();
   }

   public static synchronized AccountB a() {
      if (f_c == null) {
         f_c = new AccountB();
      }

      return f_c;
   }

   private static Path e() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("accounts.json");
   }

   public synchronized List<AccountA> b() {
      return new ArrayList<>(this.f_d);
   }

   public synchronized int c() {
      return this.f_d.size();
   }

   public synchronized UUID d() {
      return this.f_e;
   }

   public synchronized void a(UUID var1) {
      this.f_e = var1;
      this.g();
   }

   public synchronized void a(AccountA var1) {
      if (var1 != null && var1.f_c != null) {
         this.f_d.removeIf(var1x -> var1x.f_c.equals(var1.f_c));
         this.f_d.add(var1);
         this.g();
      }
   }

   public synchronized void b(AccountA var1) {
      if (var1 != null && var1.f_c != null) {
         this.f_d.removeIf(var1x -> var1x.f_c.equals(var1.f_c));
         if (var1.f_c.equals(this.f_e)) {
            this.f_e = null;
         }

         this.g();
      }
   }

   public synchronized AccountA b(UUID var1) {
      for (AccountA var3 : this.f_d) {
         if (var3.f_c != null && var3.f_c.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private void f() {
      Path var1 = e();
      if (Files.exists(var1)) {
         try {
            JsonObject var2 = (JsonObject)f_b.fromJson(Files.readString(var1, StandardCharsets.UTF_8), JsonObject.class);
            if (var2 == null) {
               return;
            }

            if (var2.has("active") && !var2.get("active").isJsonNull()) {
               try {
                  this.f_e = UUID.fromString(var2.get("active").getAsString());
               } catch (Exception var6) {
               }
            }

            JsonArray var3 = var2.getAsJsonArray("accounts");
            if (var3 != null) {
               for (int var4 = 0; var4 < var3.size(); var4++) {
                  if (var3.get(var4).isJsonObject()) {
                     AccountA var5 = this.a(var3.get(var4).getAsJsonObject());
                     if (var5 != null && var5.f_c != null) {
                        this.f_d.add(var5);
                     }
                  }
               }
            }
         } catch (Exception var7) {
            f_a.warn("Could not read accounts.json ({}), starting empty", var7.toString());
            this.f_g = !FileUtil.a(var1);
         }
      }
   }

   private void g() {
      if (!this.f_g) {
         JsonObject var1 = new JsonObject();
         if (this.f_e != null) {
            var1.addProperty("active", this.f_e.toString());
         }

         JsonArray var2 = new JsonArray();

         for (AccountA var4 : this.f_d) {
            var2.add(this.c(var4));
         }

         var1.add("accounts", var2);
         Path var6 = e();

         try {
            Files.createDirectories(var6.getParent());
            Path var7 = var6.resolveSibling("accounts.json.tmp");
            Files.writeString(var7, f_b.toJson(var1), StandardCharsets.UTF_8);
            ServerUtil.a(var7, var6);
         } catch (IOException var5) {
            f_a.warn("Could not write accounts.json: {}", var5.toString());
         }
      }
   }

   private JsonObject c(AccountA var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("kind", var1.f_a.name());
      var2.addProperty("username", var1.f_b);
      var2.addProperty("uuid", var1.f_c.toString());
      var2.addProperty("xuid", var1.f_f == null ? "" : var1.f_f);
      var2.addProperty("expiresAt", var1.f_g);
      var2.addProperty("addedAt", var1.f_h);
      var2.addProperty("mcToken", this.a(var1.f_d));
      var2.addProperty("msRefresh", this.a(var1.f_e));
      return var2;
   }

   private AccountA a(JsonObject var1) {
      try {
         AccountA var2 = new AccountA();
         var2.f_a = AccountA.I_a.valueOf(var1.get("kind").getAsString());
         var2.f_b = var1.get("username").getAsString();
         var2.f_c = UUID.fromString(var1.get("uuid").getAsString());
         var2.f_f = var1.has("xuid") ? var1.get("xuid").getAsString() : "";
         var2.f_g = var1.has("expiresAt") ? var1.get("expiresAt").getAsLong() : 0L;
         var2.f_h = var1.has("addedAt") ? var1.get("addedAt").getAsLong() : System.currentTimeMillis();
         var2.f_d = this.b(var1.has("mcToken") ? var1.get("mcToken").getAsString() : "");
         var2.f_e = this.b(var1.has("msRefresh") ? var1.get("msRefresh").getAsString() : "");
         return var2;
      } catch (Exception var3) {
         return null;
      }
   }

   private String a(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         byte[] var2 = var1.getBytes(StandardCharsets.UTF_8);
         byte[] var3 = new byte[var2.length];

         for (int var4 = 0; var4 < var2.length; var4++) {
            var3[var4] = (byte)(var2[var4] ^ this.f_f[var4 % this.f_f.length]);
         }

         return Base64.getEncoder().encodeToString(var3);
      } else {
         return "";
      }
   }

   private String b(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         try {
            byte[] var2 = Base64.getDecoder().decode(var1);
            byte[] var3 = new byte[var2.length];

            for (int var4 = 0; var4 < var2.length; var4++) {
               var3[var4] = (byte)(var2[var4] ^ this.f_f[var4 % this.f_f.length]);
            }

            return new String(var3, StandardCharsets.UTF_8);
         } catch (Exception var5) {
            return "";
         }
      } else {
         return "";
      }
   }

   private static byte[] h() {
      String var0 = "dej-acct|" + System.getProperty("user.name", "?") + "|" + System.getProperty("user.home", "?") + "|" + System.getProperty("os.name", "?");

      try {
         return MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8));
      } catch (Exception var2) {
         return var0.getBytes(StandardCharsets.UTF_8);
      }
   }
}
