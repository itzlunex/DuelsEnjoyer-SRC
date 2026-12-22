package com.duelsenjoyer.client.d;

import com.duelsenjoyer.client.a.C_g;
import com.duelsenjoyer.client.b.C_k;
import com.duelsenjoyer.client.d.b.C_h;
import com.duelsenjoyer.client.d.f.C_as;
import com.duelsenjoyer.client.e.C_l;
import com.duelsenjoyer.client.e.C_o;
import com.duelsenjoyer.client.e.C_q;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;

public final class C_c {
   private static final C_c f_a = new C_c();
   private final List<C_b> f_b = new ArrayList<>();
   private final Map<Class<? extends C_b>, C_b> f_c = new HashMap<>();
   private final Map<C_a, List<C_b>> f_d = new HashMap<>();
   private final Set<C_b> f_e = new HashSet<>();

   private C_c() {
      for (C_a var4 : C_a.f_h) {
         this.f_d.put(var4, new ArrayList<>());
      }
   }

   public static C_c a() {
      return f_a;
   }

   public void a(C_b var1) {
      this.f_b.add(var1);
      this.f_c.put((Class<? extends C_b>)var1.getClass(), var1);
      this.f_d.get(var1.f_b).add(var1);
   }

   public <T extends C_b> T a(Class<T> var1) {
      return (T)this.f_c.get(var1);
   }

   public C_b a(String var1) {
      for (C_b var3 : this.f_b) {
         if (var3.f_c.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      String var4 = b(var1);
      return var4 != null ? this.a(var4) : null;
   }

   private static String b(String var0) {
      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "rtp-hunter" -> "rtpqueue-searcher";
         case "clear-view" -> "optimization";
         case "buff-tint" -> "effect-esp";
         case "info-hud" -> "hud";
         case "loot-glow" -> "loot-esp";
         case "reticle" -> "crosshair";
         case "luminance" -> "fullbright";
         case "arc-predict" -> "flight-path-predict";
         default -> null;
      };
   }

   public static void a(JsonObject var0) {
      if (var0 != null) {
         b(var0);
         if (!var0.has("storage-esp") && var0.has("block-esp")) {
            JsonElement var1 = var0.get("block-esp");
            if (var1.toString().contains("\"stash-finder\"")) {
               var0.remove("block-esp");
               var0.add("storage-esp", var1);
            }
         }
      }
   }

   private static void b(JsonObject var0) {
      if (var0.get("sky-painter") instanceof JsonObject var1) {
         JsonObject var10 = var0.get("spotify") instanceof JsonObject var3 ? var3 : null;
         if (var10 == null || !(var10.get("settings") instanceof JsonObject var11 && !var11.isEmpty())) {
            JsonObject var12 = var1.get("settings") instanceof JsonObject var14 ? var14 : new JsonObject();
            JsonObject var15 = new JsonObject();

            for (String var8 : C_as.f_m) {
               if (var12.has(var8)) {
                  var15.add(var8, var12.get(var8).deepCopy());
               }
            }

            boolean var17 = false;

            try {
               var17 = var1.has("active") && var1.get("active").getAsBoolean() && var12.has("spotify-sky") && var12.get("spotify-sky").getAsBoolean();
            } catch (RuntimeException var9) {
            }

            JsonObject var18 = var10 != null ? var10 : new JsonObject();
            if (var10 == null || !var10.has("active")) {
               var18.addProperty("active", var17);
            }

            var18.add("settings", var15);
            var0.add("spotify", var18);
         }
      }
   }

   public Collection<C_b> b() {
      return this.f_b;
   }

   public List<C_b> a(C_a var1) {
      return this.f_d.get(var1);
   }

   public static Iterable<C_a> c() {
      return Arrays.asList(C_a.f_h);
   }

   @SafeVarargs
   public final void a(Class<? extends C_b>... var1) {
      for (C_b var3 : this.f_b) {
         boolean var4 = false;

         for (Class var8 : var1) {
            if (var8 == var3.getClass()) {
               var4 = true;
               break;
            }
         }

         if (!var4) {
            var3.m();
         }
      }
   }

   public void d() {
      for (C_b var2 : this.f_b) {
         var2.n();
      }
   }

   public void e() {
      for (C_b var2 : this.f_b) {
         var2.o();
      }
   }

   public void f() {
      for (C_b var2 : this.f_b) {
         var2.p();
      }
   }

   public void a(C_g var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.gui.screen() instanceof TitleScreen && var1.f_d == 1 && !com.duelsenjoyer.client.c.C_b.a() && this.a(C_h.class).f_g.a(var1.f_a, var1.f_b)) {
         var2.gui.setScreen(new C_k(var2.gui.screen()));
      } else {
         if (var2.gui.screen() != null && var1.f_d == 0 && !this.f_e.isEmpty()) {
            for (C_b var4 : new ArrayList<>(this.f_e)) {
               if (var4.f_g.a(var1.f_a, var1.f_b)) {
                  this.f_e.remove(var4);
                  if (var4.f_h && var4.i()) {
                     var4.k();
                  }
               }
            }
         }

         if (var2.gui.screen() == null && var1.f_d != -1) {
            if (!com.duelsenjoyer.client.c.C_b.a()) {
               if (var1.f_d == 1 && this.a(C_h.class).f_g.a(var1.f_a, var1.f_b)) {
                  var2.gui.setScreen(new C_k((Screen)null));
               }
            } else {
               boolean var11 = var2.level != null && var2.player != null;
               if (var1.f_d == 1 && this.a(C_h.class).a(var1.f_a, var1.f_b)) {
                  this.a(C_h.class).l();
                  return;
               }

               for (C_b var5 : this.f_b) {
                  if (var11 || var5.f_k) {
                     if (var5.f_g.a(var1.f_a, var1.f_b)) {
                        if (var1.f_d == 1) {
                           var5.k();
                           var5.q();
                           if (var5.f_h && var5.i()) {
                              this.f_e.add(var5);
                           }
                        } else if (var1.f_d == 0 && var5.f_h && var5.i()) {
                           this.f_e.remove(var5);
                           var5.k();
                           var5.q();
                        }
                     }

                     if (var5.i() && var11) {
                        for (C_q var7 : var5.f_f) {
                           for (C_o var9 : var7) {
                              if (var9 instanceof C_l var10) {
                                 var10.a(var1.f_a, var1.f_b, var1.f_d);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
