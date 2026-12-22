package com.duelsenjoyer.client.util.macro;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public final class MacroA {
   public static final int f_a = 1;
   public static final int f_b = 2;
   public static final int f_c = 4;
   public static final int f_d = 8;
   public static final int f_e = 16;
   public static final int f_f = 32;
   public static final int f_g = 64;
   public static final int f_h = 128;
   public static final int f_i = 256;
   public String f_j;
   public String f_k;
   public final List<MacroA.I_b> f_l = new ArrayList<>();
   public final List<MacroA.I_a> f_m = new ArrayList<>();
   public double f_n;
   public double f_o;
   public double f_p;
   public float f_q;
   public float f_r;
   public boolean f_s;
   public int f_t = 1;
   public long f_u = System.currentTimeMillis();

   public MacroA(String var1) {
      this.f_j = var1;
   }

   public int a() {
      return this.f_l.size();
   }

   public float b() {
      return this.f_l.size() / 20.0F;
   }

   public JsonObject c() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("version", 1);
      var1.addProperty("name", this.f_j);
      var1.addProperty("created", this.f_u);
      var1.addProperty("loop", this.f_s);
      var1.addProperty("repeat", this.f_t);
      JsonObject var2 = new JsonObject();
      var2.addProperty("x", this.f_n);
      var2.addProperty("y", this.f_o);
      var2.addProperty("z", this.f_p);
      var2.addProperty("yaw", this.f_q);
      var2.addProperty("pitch", this.f_r);
      var1.add("start", var2);
      JsonArray var3 = new JsonArray();

      for (MacroA.I_b var5 : this.f_l) {
         JsonArray var6 = new JsonArray();
         var6.add(var5.f_a);
         var6.add(a(var5.f_b));
         var6.add(a(var5.f_c));
         var6.add(var5.f_d);
         var6.add(var5.f_e);
         var6.add(var5.f_f);
         var6.add(var5.f_g);
         var6.add(var5.f_h);
         var3.add(var6);
      }

      var1.add("frames", var3);
      JsonArray var8 = new JsonArray();

      for (MacroA.I_a var10 : this.f_m) {
         JsonObject var7 = new JsonObject();
         var7.addProperty("tick", var10.f_a);
         var7.addProperty("command", var10.f_b);
         var8.add(var7);
      }

      var1.add("commands", var8);
      return var1;
   }

   private static float a(float var0) {
      return Math.round(var0 * 10000.0F) / 10000.0F;
   }

   public static MacroA a(JsonObject var0, String var1) {
      try {
         String var2 = var0.has("name") ? var0.get("name").getAsString() : var1;
         MacroA var3 = new MacroA(var2 != null && !var2.isBlank() ? var2 : var1);
         if (var0.has("created")) {
            var3.f_u = var0.get("created").getAsLong();
         }

         if (var0.has("loop")) {
            var3.f_s = var0.get("loop").getAsBoolean();
         }

         if (var0.has("repeat")) {
            var3.f_t = Math.max(1, Math.min(9999, var0.get("repeat").getAsInt()));
         }

         if (var0.has("start")) {
            JsonObject var4 = var0.getAsJsonObject("start");
            var3.f_n = var4.get("x").getAsDouble();
            var3.f_o = var4.get("y").getAsDouble();
            var3.f_p = var4.get("z").getAsDouble();
            var3.f_q = var4.get("yaw").getAsFloat();
            var3.f_r = var4.get("pitch").getAsFloat();
         }

         if (var0.has("frames")) {
            for (JsonElement var5 : var0.getAsJsonArray("frames")) {
               JsonArray var6 = var5.getAsJsonArray();
               var3.f_l
                  .add(
                     new MacroA.I_b(
                        var6.get(0).getAsInt(),
                        var6.get(1).getAsFloat(),
                        var6.get(2).getAsFloat(),
                        var6.get(3).getAsInt(),
                        var6.size() > 4 ? var6.get(4).getAsInt() : 0,
                        var6.size() > 5 ? var6.get(5).getAsInt() : 0,
                        var6.size() > 6 ? var6.get(6).getAsInt() : 0,
                        var6.size() > 7 ? var6.get(7).getAsInt() : 0
                     )
                  );
            }
         }

         if (var0.has("commands")) {
            for (JsonElement var10 : var0.getAsJsonArray("commands")) {
               JsonObject var11 = var10.getAsJsonObject();
               var3.f_m.add(new MacroA.I_a(var11.get("tick").getAsInt(), var11.get("command").getAsString()));
            }
         }

         return var3;
      } catch (Throwable var7) {
         return null;
      }
   }

   public static final class I_a {
      public final int f_a;
      public final String f_b;

      public I_a(int var1, String var2) {
         this.f_a = var1;
         this.f_b = var2;
      }
   }

   public static final class I_b {
      public final int f_a;
      public final float f_b;
      public final float f_c;
      public final int f_d;
      public final int f_e;
      public final int f_f;
      public final int f_g;
      public final int f_h;

      public I_b(int var1, float var2, float var3, int var4, int var5, int var6, int var7, int var8) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var4;
         this.f_e = var5;
         this.f_f = var6;
         this.f_g = var7;
         this.f_h = var8;
      }

      public boolean a(int var1) {
         return (this.f_a & var1) != 0;
      }
   }
}
