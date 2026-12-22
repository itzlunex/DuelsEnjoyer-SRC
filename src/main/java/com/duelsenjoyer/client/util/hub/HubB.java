package com.duelsenjoyer.client.util.hub;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class HubB {
   public final String f_a;
   public String f_b;
   public String f_c;
   public List<String> f_d;
   public String f_e;
   public boolean f_f;
   public boolean f_g;
   public boolean f_h;
   public int f_i;
   public int f_j;
   public int f_k;
   public int f_l;
   public boolean f_m;
   public String f_n;
   public List<String> f_o = List.of();
   public long f_p;
   public long f_q;

   private HubB(String var1) {
      this.f_a = var1;
   }

   public static HubB a(String var0) {
      HubB var1 = new HubB(var0);
      var1.f_b = "";
      var1.f_c = "";
      var1.f_d = List.of();
      return var1;
   }

   static List<String> a(JsonObject var0, String var1) {
      ArrayList var2 = new ArrayList();
      JsonElement var3 = var0.get(var1);
      if (var3 != null && var3.isJsonArray()) {
         for (JsonElement var5 : (JsonArray)var3) {
            if (var5.isJsonPrimitive()) {
               var2.add(var5.getAsString());
            }
         }
      }

      return Collections.unmodifiableList(var2);
   }

   static HubB a(JsonObject var0) {
      HubB var1 = new HubB(a(var0, "id", ""));
      var1.f_b = a(var0, "name", "Config");
      var1.f_c = a(var0, "description", "");
      ArrayList var2 = new ArrayList();
      JsonElement var3 = var0.get("tags");
      if (var3 != null && var3.isJsonArray()) {
         for (JsonElement var5 : (JsonArray)var3) {
            if (var5.isJsonPrimitive()) {
               var2.add(var5.getAsString());
            }
         }
      }

      var1.f_d = Collections.unmodifiableList(var2);
      String var6 = a(var0, "author", null);
      var1.f_e = var6 != null && !var6.isBlank() ? var6 : null;
      var1.f_f = !"private".equals(a(var0, "visibility", "public"));
      var1.f_g = d(var0, "hasPassword");
      var1.f_h = d(var0, "media");
      var1.f_i = b(var0, "likes");
      var1.f_j = b(var0, "views");
      var1.f_k = b(var0, "uses");
      var1.f_l = b(var0, "authorFollowers");
      var1.f_m = d(var0, "liked");
      String var7 = a(var0, "image", null);
      var1.f_n = var7 != null && !var7.isBlank() ? var7 : null;
      var1.f_o = a(var0, "modules");
      var1.f_p = c(var0, "createdAt");
      var1.f_q = c(var0, "updatedAt");
      return var1;
   }

   static String a(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() ? var3.getAsString() : var2;
   }

   static int b(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);

      try {
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsInt() : 0;
      } catch (RuntimeException var4) {
         return 0;
      }
   }

   static long c(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);

      try {
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsLong() : 0L;
      } catch (RuntimeException var4) {
         return 0L;
      }
   }

   static boolean d(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);

      try {
         return var2 != null && var2.isJsonPrimitive() && var2.getAsBoolean();
      } catch (RuntimeException var4) {
         return false;
      }
   }

   void a(HubB var1) {
      this.f_b = var1.f_b;
      this.f_c = var1.f_c;
      this.f_d = var1.f_d;
      this.f_e = var1.f_e;
      this.f_f = var1.f_f;
      this.f_g = var1.f_g;
      this.f_h = var1.f_h;
      this.f_i = var1.f_i;
      this.f_j = var1.f_j;
      this.f_k = var1.f_k;
      this.f_l = var1.f_l;
      this.f_m = var1.f_m;
      this.f_n = var1.f_n;
      this.f_o = var1.f_o;
      this.f_q = var1.f_q;
   }
}
