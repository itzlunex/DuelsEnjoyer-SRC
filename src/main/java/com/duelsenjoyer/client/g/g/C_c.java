package com.duelsenjoyer.client.g.g;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class C_c {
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
   public int f_n;
   public int f_o;
   public int f_p;
   public String f_q;
   public long f_r;
   public long f_s;

   private C_c(String var1) {
      this.f_a = var1;
   }

   public static C_c a(String var0) {
      C_c var1 = new C_c(var0);
      var1.f_b = "";
      var1.f_c = "";
      var1.f_d = List.of();
      return var1;
   }

   static C_c a(JsonObject var0) {
      C_c var1 = new C_c(C_b.a(var0, "id", ""));
      var1.f_b = C_b.a(var0, "name", "Pack");
      var1.f_c = C_b.a(var0, "description", "");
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
      String var6 = C_b.a(var0, "author", null);
      var1.f_e = var6 != null && !var6.isBlank() ? var6 : null;
      var1.f_f = !"private".equals(C_b.a(var0, "visibility", "public"));
      var1.f_g = C_b.d(var0, "hasPassword");
      var1.f_h = C_b.d(var0, "media");
      var1.f_i = C_b.b(var0, "likes");
      var1.f_j = C_b.b(var0, "views");
      var1.f_k = C_b.b(var0, "uses");
      var1.f_l = C_b.b(var0, "authorFollowers");
      var1.f_m = C_b.d(var0, "liked");
      var1.f_n = C_b.b(var0, "resolution");
      var1.f_o = C_b.b(var0, "packSize");
      var1.f_p = C_b.b(var0, "textures");
      String var7 = C_b.a(var0, "image", null);
      var1.f_q = var7 != null && !var7.isBlank() ? var7 : null;
      var1.f_r = C_b.c(var0, "createdAt");
      var1.f_s = C_b.c(var0, "updatedAt");
      return var1;
   }

   void a(C_c var1) {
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
      this.f_p = var1.f_p;
      this.f_q = var1.f_q;
      this.f_s = var1.f_s;
   }
}
