package com.duelsenjoyer.client.util.hub;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.EntityUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiPredicate;
import net.minecraft.client.Minecraft;

public final class HubE {
   public static final HubE f_a = new HubE();
   public final HubE.I_a f_b = new HubE.I_a();
   private static final int f_X = 50;
   public static final int f_c = 1048576;
   public final List<HubB> f_d = new ArrayList<>();
   public final List<String> f_e = new ArrayList<>();
   public int f_f;
   public boolean f_g;
   public boolean f_h;
   public String f_i;
   public long f_j;
   public HubE.I_c f_k = HubE.I_c.POPULAR;
   public String f_l = "";
   public String f_m;
   private long f_Y;
   private int f_Z;
   private boolean f_aa;
   public HubB f_n;
   public long f_o;
   public boolean f_p;
   public Boolean f_q;
   public int f_r;
   public boolean f_s;
   public boolean f_t;
   public long f_u;
   public String f_v;
   public final StringSetting f_w = new StringSetting.Builder().name("hub-password").title("Password").description("This config is locked. Enter its password to load it.").build();
   public final List<HubB> f_x = new ArrayList<>();
   public boolean f_y;
   public String f_z;
   public String f_A;
   public long f_B;
   private boolean f_ab;
   public String f_C;
   public List<String> f_D = List.of();
   public long f_E;
   public long f_F;
   public String f_G;
   public boolean f_H;
   public boolean f_I;
   public final StringSetting f_J = new StringSetting.Builder().name("hub-name").title("Name").description("Shown on the card (max 40 characters).").build();
   public final StringSetting f_K = new StringSetting.Builder().name("hub-description").title("Description").description("What is this config for? (max 500 characters)").build();
   public final StringSetting f_L = new StringSetting.Builder().name("hub-tags").title("Tags").description("Comma separated, e.g. pvp, crystal, legit (max 8).").build();
   public final com.duelsenjoyer.client.setting.BoolSetting f_M = new com.duelsenjoyer.client.setting.BoolSetting.Builder()
      .name("hub-public")
      .title("Public")
      .description("Public configs appear in the Community list. Private ones only in your uploads.")
      .defaultValue(true)
      .build();
   public final com.duelsenjoyer.client.setting.BoolSetting f_N = new com.duelsenjoyer.client.setting.BoolSetting.Builder()
      .name("hub-anonymous")
      .title("Anonymous")
      .description("On: no name is sent. Off: your Minecraft name is shown as the author.")
      .defaultValue(true)
      .build();
   public final com.duelsenjoyer.client.setting.BoolSetting f_O = new com.duelsenjoyer.client.setting.BoolSetting.Builder()
      .name("hub-lock")
      .title("Password")
      .description("Only people with the password can load it.")
      .defaultValue(false)
      .build();
   public final StringSetting f_P = new StringSetting.Builder().name("hub-password").title("Password").description("Leave empty to keep the current password when editing.").visible(() -> this.f_O.get()).build();
   public final List<Setting<?>> f_Q = List.of(this.f_J, this.f_K, this.f_L, this.f_M, this.f_N, this.f_O, this.f_P);
   public String f_R;
   public String f_S;
   public boolean f_T;
   public String f_U;
   public boolean f_V;
   public long f_W;
   private final Map<String, Boolean> f_ac = new HashMap<>();
   private int f_ad;
   private static int f_ae;

   private HubE() {
   }

   private static void b(Runnable var0) {
      Minecraft.getInstance().execute(var0);
   }

   private void a(String var1, boolean var2) {
      this.f_U = var1;
      this.f_V = var2;
      this.f_W = System.currentTimeMillis();
   }

   public static String a(HubA.I_c var0) {
      if (var0.f_a == 0) {
         return com.duelsenjoyer.client.Lang.a("Hub offline");
      } else {
         return var0.f_a == 429
            ? com.duelsenjoyer.client.Lang.a("Too many requests, try again in a minute.")
            : com.duelsenjoyer.client.Lang.a("Hub error") + ": " + var0.getMessage();
      }
   }

   public void a() {
      if (!this.f_aa) {
         this.f_aa = true;
         this.c();
      } else if (this.f_Y != 0L && System.currentTimeMillis() - this.f_Y > 380L) {
         this.f_Y = 0L;
         this.c();
      }
   }

   public boolean b() {
      return this.f_aa;
   }

   public void a(String var1) {
      if (!var1.equals(this.f_l)) {
         this.f_l = var1;
         this.f_Y = System.currentTimeMillis();
      }
   }

   public void a(HubE.I_c var1) {
      if (var1 != this.f_k) {
         this.f_k = var1;
         this.c();
      }
   }

   public void b(String var1) {
      this.f_m = var1 != null && !var1.equals(this.f_m) ? var1 : null;
      this.c();
   }

   public void c() {
      int var1 = ++this.f_Z;
      this.f_g = true;
      this.f_Y = 0L;
      HubA.a(this.f_k.key, this.f_l, this.f_m, 0, 50).whenComplete((var2, var3) -> b(() -> {
         if (var1 == this.f_Z) {
            this.f_g = false;
            this.f_j = System.currentTimeMillis();
            if (var3 != null) {
               HubA.I_c var4 = HubA.a(var3);
               this.f_i = var4.f_a == 0 ? "offline" : var4.getMessage();
            } else {
               this.f_i = null;
               this.f_d.clear();
               this.f_d.addAll(var2.a());
               this.f_f = var2.b();
               this.k();
            }
         }
      }));
   }

   public boolean d() {
      return !this.f_g && !this.f_h && this.f_i == null && this.f_d.size() < this.f_f;
   }

   public void e() {
      if (this.d()) {
         int var1 = this.f_Z;
         this.f_h = true;
         HubA.a(this.f_k.key, this.f_l, this.f_m, this.f_d.size(), 50).whenComplete((var2, var3) -> b(() -> {
            this.f_h = false;
            if (var1 == this.f_Z && var3 == null) {
               for (HubB var5 : var2.a()) {
                  if (this.f_d.stream().noneMatch(var1xxx -> var1xxx.f_a.equals(var5.f_a))) {
                     this.f_d.add(var5);
                  }
               }

               this.f_f = var2.b();
               this.k();
            }
         }));
      }
   }

   private void k() {
      HashMap<String, Integer> var1 = new HashMap<>();

      for (HubB var3 : this.f_d) {
         for (String var5 : var3.f_d) {
            var1.merge(var5.toLowerCase(Locale.ROOT), 1, Integer::sum);
         }
      }

      ArrayList<String> var6 = new ArrayList<>();
      if (this.f_m != null) {
         var6.add(this.f_m);
      }

      var1.entrySet()
         .stream()
         .sorted(
            (var0, var1x) -> var1x.getValue() - var0.getValue() != 0
               ? var1x.getValue() - var0.getValue()
               : var0.getKey().compareTo(var1x.getKey())
         )
         .map(Entry::getKey)
         .filter(var1x -> !var1x.equals(this.f_m))
         .limit(8L)
         .forEach(var6::add);
      this.f_e.clear();
      this.f_e.addAll(var6);
   }

   public void a(HubB var1) {
      this.f_n = var1;
      this.f_o = System.currentTimeMillis();
      this.f_p = true;
      this.f_q = null;
      this.f_r = var1.f_l;
      this.f_t = false;
      this.f_w.set("");
      HubA.e(var1.f_a).whenComplete((var2, var3) -> b(() -> {
         if (this.f_n == var1) {
            this.f_p = false;
            if (var2 != null) {
               var1.a(var2);
               this.f_r = var2.f_l;
            }
         }
      }));
      if (var1.f_e != null) {
         HubA.i(var1.f_e).whenComplete((var2, var3) -> b(() -> {
            if (this.f_n == var1 && var2 != null) {
               this.f_q = var2[0] == 1;
               this.f_r = var2[1];
            }
         }));
      }
   }

   public void b(HubB var1) {
      if (!this.f_ac.containsKey(var1.f_a)) {
         boolean var2 = var1.f_m;
         var1.f_m = !var2;
         var1.f_i = Math.max(0, var1.f_i + (var2 ? -1 : 1));
         this.f_ac.put(var1.f_a, Boolean.TRUE);
         HubA.g(var1.f_a).whenComplete((var3, var4) -> b(() -> {
            this.f_ac.remove(var1.f_a);
            if (var3 != null) {
               var1.f_m = var3[0] == 1;
               var1.f_i = var3[1];
            } else {
               var1.f_m = var2;
               var1.f_i = Math.max(0, var1.f_i + (var2 ? 1 : -1));
               this.a(a(HubA.a(var4)), true);
            }
         }));
      }
   }

   public void c(String var1) {
      if (var1 != null) {
         boolean var2 = Boolean.TRUE.equals(this.f_q);
         this.f_q = !var2;
         this.f_r = Math.max(0, this.f_r + (var2 ? -1 : 1));
         HubA.h(var1).whenComplete((var3, var4) -> b(() -> {
            if (var3 != null) {
               this.f_q = var3[0] == 1;
               this.f_r = var3[1];

               for (HubB var6 : this.f_d) {
                  if (var1.equals(var6.f_e)) {
                     var6.f_l = var3[1];
                  }
               }
            } else {
               this.f_q = var2;
               this.f_r = Math.max(0, this.f_r + (var2 ? 1 : -1));
               this.a(a(HubA.a(var4)), true);
            }
         }));
      }
   }

   public void c(HubB var1) {
      if (!this.f_s) {
         if (var1.f_g && !HubA.a(var1.f_a) && this.f_w.get().isEmpty()) {
            this.f_t = false;
            this.a(com.duelsenjoyer.client.Lang.a("Enter the password first."), true);
         } else {
            this.f_s = true;
            this.f_t = false;
            HubA.a(var1.f_a, this.f_w.get()).whenComplete((var2, var3) -> b(() -> {
               this.f_s = false;
               if (var3 != null) {
                  HubA.I_c var5 = HubA.a(var3);
                  if (var5.f_a == 403) {
                     this.f_t = true;
                     this.a(com.duelsenjoyer.client.Lang.a("Wrong password."), true);
                  } else {
                     this.a(a(var5), true);
                  }
               } else {
                  String var4 = com.duelsenjoyer.client.ProfileManager.a(var1.f_b, var2);
                  if (var4 != null && com.duelsenjoyer.client.ProfileManager.e(var4)) {
                     var1.f_k++;
                     this.f_u = System.currentTimeMillis();
                     this.f_v = var1.f_a;
                     this.a(com.duelsenjoyer.client.Lang.a("Loaded \"%s\" – saved as local config.", var4), false);
                  } else {
                     this.a(com.duelsenjoyer.client.Lang.a("This config could not be loaded."), true);
                  }
               }
            }));
         }
      }
   }

   public void f() {
      this.f_y = true;
      HubA.f().whenComplete((var1, var2) -> b(() -> {
         this.f_y = false;
         if (var2 != null) {
            HubA.I_c var3 = HubA.a(var2);
            this.f_z = var3.f_a == 0 ? "offline" : var3.getMessage();
         } else {
            this.f_z = null;
            this.f_ab = true;
            this.f_x.clear();
            this.f_x.addAll(var1);
            this.f_x.sort((var0, var1xx) -> Long.compare(var1xx.f_p, var0.f_p));
         }
      }));
   }

   public void g() {
      if (!this.f_ab && !this.f_y && this.f_z == null) {
         this.f();
      }
   }

   public boolean d(HubB var1) {
      long var2 = System.currentTimeMillis();
      if (var1.f_a.equals(this.f_A) && var2 - this.f_B <= 3000L) {
         this.f_A = null;
         HubA.f(var1.f_a).whenComplete((var2x, var3) -> b(() -> {
            if (var3 != null) {
               this.a(a(HubA.a(var3)), true);
            } else {
               this.f_x.removeIf(var1xxx -> var1xxx.f_a.equals(var1.f_a));
               this.f_d.removeIf(var1xxx -> var1xxx.f_a.equals(var1.f_a));
               if (this.f_n != null && this.f_n.f_a.equals(var1.f_a)) {
                  this.f_n = null;
               }

               this.a(com.duelsenjoyer.client.Lang.a("Deleted \"%s\" from the hub.", var1.f_b), false);
            }
         }));
         return true;
      } else {
         this.f_A = var1.f_a;
         this.f_B = var2;
         return false;
      }
   }

   public void d(String var1) {
      this.l();
      this.f_C = var1;
      this.f_G = null;
      this.f_J.set(var1.length() > 40 ? var1.substring(0, 40) : var1);
      this.f_D = a(com.duelsenjoyer.client.ProfileManager.a(var1));
   }

   public static List<String> a(JsonObject var0) {
      ArrayList var1 = new ArrayList();

      try {
         if (var0 != null && var0.has("modules") && var0.get("modules").isJsonObject()) {
            for (Entry var3 : var0.getAsJsonObject("modules").entrySet()) {
               if (((JsonElement)var3.getValue()).isJsonObject()) {
                  JsonObject var4 = ((JsonElement)var3.getValue()).getAsJsonObject();
                  if (var4.has("active") && var4.get("active").isJsonPrimitive() && var4.get("active").getAsBoolean()) {
                     var1.add((String)var3.getKey());
                  }
               }
            }
         }
      } catch (RuntimeException var5) {
      }

      var1.sort(null);
      return var1;
   }

   public static List<String> a(String var0, String var1, String var2, boolean var3, String var4, boolean var5) {
      ArrayList var6 = new ArrayList();
      String var7 = var0 == null ? "" : var0.trim();
      if (var7.isEmpty()) {
         var6.add(com.duelsenjoyer.client.Lang.a("Give it a name."));
      } else if (var7.length() > 40) {
         var6.add(com.duelsenjoyer.client.Lang.a("Name is too long (%d/40).", var7.length()));
      }

      if (var1 != null && var1.trim().length() > 500) {
         var6.add(com.duelsenjoyer.client.Lang.a("Description is too long (%d/500).", var1.trim().length()));
      }

      int var8 = 0;
      if (var2 != null) {
         for (String var12 : var2.split("[,;#]")) {
            if (!var12.trim().isEmpty()) {
               var8++;
            }
         }
      }

      if (var8 > 8) {
         var6.add(com.duelsenjoyer.client.Lang.a("Too many tags (%d/8).", var8));
      }

      if (var3 && (var4 == null || var4.isEmpty()) && !var5) {
         var6.add(com.duelsenjoyer.client.Lang.a("Enter a password or turn the lock off."));
      }

      return var6;
   }

   public List<String> h() {
      return a(this.f_J.get(), this.f_K.get(), this.f_L.get(), this.f_O.get(), this.f_P.get(), this.f_G != null && this.f_H);
   }

   public void e(HubB var1) {
      this.l();
      this.f_G = var1.f_a;
      this.f_C = null;
      this.f_H = var1.f_g;
      this.f_J.set(var1.f_b);
      this.f_K.set(var1.f_c);
      this.f_L.set(String.join(", ", var1.f_d));
      this.f_M.set(var1.f_f);
      this.f_N.set(var1.f_e == null);
      this.f_O.set(var1.f_g);
      this.f_S = var1.f_n;
      this.f_D = var1.f_o;
   }

   private void l() {
      this.f_ad++;
      if (this.f_S != null && this.f_S.startsWith("local:")) {
         HubD.c(this.f_S);
      }

      this.f_S = null;
      this.f_R = null;
      this.f_H = false;
      this.f_D = List.of();

      for (Setting var2 : this.f_Q) {
         var2.reset();
      }
   }

   public void i() {
      if (this.f_S != null && this.f_S.startsWith("local:")) {
         HubD.c(this.f_S);
      }

      this.f_S = null;
      this.f_R = this.f_G != null ? "" : null;
   }

   public void j() {
      if (!this.f_T) {
         this.f_T = true;
         a("local:c", (var1, var2, var3) -> {
            this.f_T = false;
            if (var3 != null) {
               this.a(var3, true);
            } else if (var1 != null) {
               if (this.f_S != null && this.f_S.startsWith("local:")) {
                  HubD.c(this.f_S);
               }

               this.f_S = var1;
               this.f_R = var2;
            }
         });
      }
   }

   public static void a(String var0, HubE.I_b var1) {
      String var2 = var0 + ++f_ae;
      Thread var3 = new Thread(() -> {
         String var2x = null;

         try {
            var2x = EntityUtil.a(com.duelsenjoyer.client.Lang.a("Choose a picture (PNG / JPG, max 1 MB)"), "PNG / JPG", "png", "jpg", "jpeg");
         } catch (Throwable var9) {
         }

         if (var2x == null) {
            b(() -> var1.done(null, null, null));
         } else {
            byte[] var3x = null;
            String var4 = null;

            try {
               Path var5 = Path.of(var2x);
               if (Files.size(var5) > 1048576L) {
                  var4 = com.duelsenjoyer.client.Lang.a("The picture is larger than 1 MB.");
               } else {
                  var3x = Files.readAllBytes(var5);
               }
            } catch (Exception var8) {
               var4 = com.duelsenjoyer.client.Lang.a("Could not read the picture.");
            }

            String var10 = var3x == null ? null : a(var3x);
            if (var4 == null && var10 == null) {
               var4 = com.duelsenjoyer.client.Lang.a("Only PNG and JPG pictures work.");
            }

            if (var4 == null && !HubD.a(var2, var3x)) {
               var4 = com.duelsenjoyer.client.Lang.a("Could not read the picture.");
            }

            String var6 = var4;
            String var7 = var6 == null ? "data:" + var10 + ";base64," + Base64.getEncoder().encodeToString(var3x) : null;
            b(() -> {
               if (var6 != null) {
                  HubD.c(var2);
                  var1.done(null, null, var6);
               } else {
                  var1.done(var2, var7, null);
               }
            });
         }
      }, "DuelsEnjoyer file dialog");
      var3.setDaemon(true);
      var3.start();
   }

   private static String a(byte[] var0) {
      if (var0.length > 8 && (var0[0] & 255) == 137 && var0[1] == 80 && var0[2] == 78 && var0[3] == 71) {
         return "image/png";
      } else {
         return var0.length > 3 && (var0[0] & 255) == 255 && (var0[1] & 255) == 216 && (var0[2] & 255) == 255 ? "image/jpeg" : null;
      }
   }

   public static List<String> e(String var0) {
      ArrayList var1 = new ArrayList();

      for (String var5 : var0.split("[,;#]")) {
         String var6 = var5.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9 _-]", "").replaceAll("\\s+", "-");
         if (!var6.isEmpty() && !var1.contains(var6)) {
            var1.add(var6.length() > 20 ? var6.substring(0, 20) : var6);
         }

         if (var1.size() >= 8) {
            break;
         }
      }

      return var1;
   }

   public void a(Runnable var1) {
      if (!this.f_I) {
         List var2 = this.h();
         if (!var2.isEmpty()) {
            this.f_F = System.currentTimeMillis();
            this.a((String)var2.get(0), true);
         } else {
            String var3 = this.f_J.get().trim();
            if (var3.length() > 40) {
               var3 = var3.substring(0, 40);
            }

            String var4 = this.f_K.get().trim();
            if (var4.length() > 500) {
               var4 = var4.substring(0, 500);
            }

            String var5;
            if (!this.f_O.get()) {
               var5 = this.f_G != null && this.f_H ? "" : null;
            } else if (this.f_P.get().isEmpty()) {
               if (this.f_G == null || !this.f_H) {
                  this.a(com.duelsenjoyer.client.Lang.a("Enter a password or turn the lock off."), true);
                  return;
               }

               var5 = null;
            } else {
               var5 = this.f_P.get();
            }

            JsonObject var6 = null;
            if (this.f_C != null) {
               var6 = com.duelsenjoyer.client.ProfileManager.a(this.f_C);
               if (var6 == null) {
                  this.a(com.duelsenjoyer.client.Lang.a("This config could not be loaded."), true);
                  return;
               }

               if (var6.toString().length() > 512000) {
                  this.a(com.duelsenjoyer.client.Lang.a("This config is too large for the hub."), true);
                  return;
               }
            }

            boolean var7 = this.f_N.get();
            String var8 = null;
            if (!var7) {
               try {
                  var8 = Minecraft.getInstance().getUser().getName();
               } catch (RuntimeException var14) {
               }
            }

            HubA.I_e var9 = new HubA.I_e(var3, var4, e(this.f_L.get()), this.f_M.get(), var5, var7, var8, this.f_R, var6);
            this.f_I = true;
            String var10 = var3;
            String var11 = this.f_G;
            int var12 = this.f_ad;
            CompletableFuture<?> var13 = var11 == null ? HubA.a(var9) : HubA.a(var11, var9);
            var13.whenComplete((var5x, var6x) -> b(() -> {
               this.f_I = false;
               if (var6x != null) {
                  this.f_F = System.currentTimeMillis();
                  this.a(a(HubA.a(var6x)), true);
               } else {
                  this.f_E = System.currentTimeMillis();
                  this.a(com.duelsenjoyer.client.Lang.a(var11 == null ? "Published \"%s\"." : "Saved \"%s\".", var10), false);
                  if (var12 != this.f_ad) {
                     this.f_aa = false;
                     this.f();
                  } else {
                     this.l();
                     this.f_G = null;
                     this.f_C = null;
                     this.f_aa = false;
                     this.f();
                     var1.run();
                  }
               }
            }));
         }
      }
   }

   public final class I_a {
      public final List<HubC> f_a = new ArrayList<>();
      public final List<String> f_b = new ArrayList<>();
      public int f_c;
      public boolean f_d;
      public boolean f_e;
      public String f_f;
      public long f_g;
      public HubE.I_c f_h = HubE.I_c.POPULAR;
      public String f_i = "";
      public String f_j;
      private long f_S;
      private int f_T;
      private boolean f_U;
      public HubC f_k;
      public long f_l;
      public boolean f_m;
      public Boolean f_n;
      public int f_o;
      public boolean f_p;
      public boolean f_q;
      public long f_r;
      public String f_s;
      public final StringSetting f_t = new StringSetting.Builder().name("gamehub-password").title("Password").description("This resource pack is locked. Enter its password to load it.").build();
      public final List<HubC> f_u = new ArrayList<>();
      public boolean f_v;
      public String f_w;
      public String f_x;
      public long f_y;
      private boolean f_V;
      public String f_z;
      public boolean f_A;
      public boolean f_B;
      public long f_C;
      public long f_D;
      public int f_E;
      private byte[] f_W;
      private int f_X;
      public final StringSetting f_F = new StringSetting.Builder().name("gamehub-name").title("Name").description("Shown on the card (max 40 characters).").build();
      public final StringSetting f_G = new StringSetting.Builder().name("gamehub-description").title("Description").description("What does this pack change? (max 500 characters)").build();
      public final StringSetting f_H = new StringSetting.Builder().name("gamehub-tags").title("Tags").description("Comma separated, e.g. 16x, pvp, blue (max 8).").build();
      public final com.duelsenjoyer.client.setting.BoolSetting f_I = new com.duelsenjoyer.client.setting.BoolSetting.Builder()
         .name("gamehub-public")
         .title("Public")
         .description("Public packs appear in the Packs list. Private ones only in your uploads.")
         .defaultValue(true)
         .build();
      public final com.duelsenjoyer.client.setting.BoolSetting f_J = new com.duelsenjoyer.client.setting.BoolSetting.Builder()
         .name("gamehub-anonymous")
         .title("Anonymous")
         .description("On: no name is sent. Off: your Minecraft name is shown as the author.")
         .defaultValue(true)
         .build();
      public final com.duelsenjoyer.client.setting.BoolSetting f_K = new com.duelsenjoyer.client.setting.BoolSetting.Builder()
         .name("gamehub-lock")
         .title("Password")
         .description("Only people with the password can load it.")
         .defaultValue(false)
         .build();
      public final StringSetting f_L = new StringSetting.Builder()
         .name("gamehub-passphrase")
         .title("Password")
         .description("Leave empty to keep the current password when editing.")
         .visible(() -> this.f_K.get())
         .build();
      public final List<Setting<?>> f_M = List.of(this.f_F, this.f_G, this.f_H, this.f_I, this.f_J, this.f_K, this.f_L);
      public String f_N;
      public String f_O;
      public boolean f_P;
      public BiPredicate<HubC, byte[]> f_Q;
      private final Map<String, Boolean> f_Y = new HashMap<>();
      private int f_Z;

      private I_a() {
      }

      public void a() {
         if (!this.f_U) {
            this.f_U = true;
            this.c();
         } else if (this.f_S != 0L && System.currentTimeMillis() - this.f_S > 380L) {
            this.f_S = 0L;
            this.c();
         }
      }

      public boolean b() {
         return this.f_U;
      }

      public void a(String var1) {
         if (!var1.equals(this.f_i)) {
            this.f_i = var1;
            this.f_S = System.currentTimeMillis();
         }
      }

      public void a(HubE.I_c var1) {
         if (var1 != this.f_h) {
            this.f_h = var1;
            this.c();
         }
      }

      public void b(String var1) {
         this.f_j = var1 != null && !var1.equals(this.f_j) ? var1 : null;
         this.c();
      }

      public void c() {
         int var1 = ++this.f_T;
         this.f_d = true;
         this.f_S = 0L;
         HubA.b(this.f_h.key, this.f_i, this.f_j, 0, 50).whenComplete((var2, var3) -> HubE.b(() -> {
            if (var1 == this.f_T) {
               this.f_d = false;
               this.f_g = System.currentTimeMillis();
               if (var3 != null) {
                  HubA.I_c var4 = HubA.a(var3);
                  this.f_f = var4.f_a == 0 ? "offline" : var4.getMessage();
               } else {
                  this.f_f = null;
                  this.f_a.clear();
                  this.f_a.addAll(var2.a());
                  this.f_c = var2.b();
                  this.l();
               }
            }
         }));
      }

      public boolean d() {
         return !this.f_d && !this.f_e && this.f_f == null && this.f_a.size() < this.f_c;
      }

      public void e() {
         if (this.d()) {
            int var1 = this.f_T;
            this.f_e = true;
            HubA.b(this.f_h.key, this.f_i, this.f_j, this.f_a.size(), 50).whenComplete((var2, var3) -> HubE.b(() -> {
               this.f_e = false;
               if (var1 == this.f_T && var3 == null) {
                  for (HubC var5 : var2.a()) {
                     if (this.f_a.stream().noneMatch(var1xxx -> var1xxx.f_a.equals(var5.f_a))) {
                        this.f_a.add(var5);
                     }
                  }

                  this.f_c = var2.b();
                  this.l();
               }
            }));
         }
      }

      private void l() {
         HashMap<String, Integer> var1 = new HashMap<>();

         for (HubC var3 : this.f_a) {
            for (String var5 : var3.f_d) {
               var1.merge(var5.toLowerCase(Locale.ROOT), 1, Integer::sum);
            }
         }

         ArrayList<String> var6 = new ArrayList<>();
         if (this.f_j != null) {
            var6.add(this.f_j);
         }

         var1.entrySet()
            .stream()
            .sorted(
               (var0, var1x) -> var1x.getValue() - var0.getValue() != 0
                  ? var1x.getValue() - var0.getValue()
                  : var0.getKey().compareTo(var1x.getKey())
            )
            .map(Entry::getKey)
            .filter(var1x -> !var1x.equals(this.f_j))
            .limit(8L)
            .forEach(var6::add);
         this.f_b.clear();
         this.f_b.addAll(var6);
      }

      public void a(HubC var1) {
         this.f_k = var1;
         this.f_l = System.currentTimeMillis();
         this.f_m = true;
         this.f_n = null;
         this.f_o = var1.f_l;
         this.f_q = false;
         this.f_t.set("");
         HubA.j(var1.f_a).whenComplete((var2, var3) -> HubE.b(() -> {
            if (this.f_k == var1) {
               this.f_m = false;
               if (var2 != null) {
                  var1.a(var2);
                  this.f_o = var2.f_l;
               }
            }
         }));
         if (var1.f_e != null) {
            HubA.i(var1.f_e).whenComplete((var2, var3) -> HubE.b(() -> {
               if (this.f_k == var1 && var2 != null) {
                  this.f_n = var2[0] == 1;
                  this.f_o = var2[1];
               }
            }));
         }
      }

      public void b(HubC var1) {
         if (!this.f_Y.containsKey(var1.f_a)) {
            boolean var2 = var1.f_m;
            var1.f_m = !var2;
            var1.f_i = Math.max(0, var1.f_i + (var2 ? -1 : 1));
            this.f_Y.put(var1.f_a, Boolean.TRUE);
            HubA.l(var1.f_a).whenComplete((var3, var4) -> HubE.b(() -> {
               this.f_Y.remove(var1.f_a);
               if (var3 != null) {
                  var1.f_m = var3[0] == 1;
                  var1.f_i = var3[1];
               } else {
                  var1.f_m = var2;
                  var1.f_i = Math.max(0, var1.f_i + (var2 ? 1 : -1));
                  HubE.this.a(HubE.a(HubA.a(var4)), true);
               }
            }));
         }
      }

      public void c(String var1) {
         if (var1 != null) {
            boolean var2 = Boolean.TRUE.equals(this.f_n);
            this.f_n = !var2;
            this.f_o = Math.max(0, this.f_o + (var2 ? -1 : 1));
            HubA.h(var1).whenComplete((var3, var4) -> HubE.b(() -> {
               if (var3 != null) {
                  this.f_n = var3[0] == 1;
                  this.f_o = var3[1];

                  for (HubC var6 : this.f_a) {
                     if (var1.equals(var6.f_e)) {
                        var6.f_l = var3[1];
                     }
                  }
               } else {
                  this.f_n = var2;
                  this.f_o = Math.max(0, this.f_o + (var2 ? 1 : -1));
                  HubE.this.a(HubE.a(HubA.a(var4)), true);
               }
            }));
         }
      }

      public void c(HubC var1) {
         if (!this.f_p) {
            if (var1.f_g && !HubA.b(var1.f_a) && this.f_t.get().isEmpty()) {
               this.f_q = false;
               HubE.this.a(com.duelsenjoyer.client.Lang.a("Enter the password first."), true);
            } else {
               this.f_p = true;
               this.f_q = false;
               HubA.b(var1.f_a, this.f_t.get()).whenComplete((var2, var3) -> HubE.b(() -> {
                  this.f_p = false;
                  if (var3 != null) {
                     HubA.I_c var7 = HubA.a(var3);
                     if (var7.f_a == 403) {
                        this.f_q = true;
                        HubE.this.a(com.duelsenjoyer.client.Lang.a("Wrong password."), true);
                     } else {
                        HubE.this.a(HubE.a(var7), true);
                     }
                  } else {
                     var1.f_k++;
                     if (this.f_Q != null) {
                        boolean var4;
                        try {
                           var4 = this.f_Q.test(var1, var2);
                        } catch (RuntimeException var6) {
                           var4 = false;
                        }

                        if (var4) {
                           this.f_r = System.currentTimeMillis();
                           this.f_s = var1.f_a;
                           HubE.this.a(com.duelsenjoyer.client.Lang.a("Loaded \"%s\" – resource pack ready.", var1.f_b), false);
                        } else {
                           HubE.this.a(com.duelsenjoyer.client.Lang.a("This pack could not be loaded."), true);
                        }
                     } else {
                        HubE.this.a(com.duelsenjoyer.client.Lang.a("Resource Pack Creator is required to load packs."), true);
                     }
                  }
               }));
            }
         }
      }

      public void f() {
         this.f_v = true;
         HubA.g().whenComplete((var1, var2) -> HubE.b(() -> {
            this.f_v = false;
            if (var2 != null) {
               HubA.I_c var3 = HubA.a(var2);
               this.f_w = var3.f_a == 0 ? "offline" : var3.getMessage();
            } else {
               this.f_w = null;
               this.f_V = true;
               this.f_u.clear();
               this.f_u.addAll(var1);
               this.f_u.sort((var0, var1xx) -> Long.compare(var1xx.f_r, var0.f_r));
            }
         }));
      }

      public void g() {
         if (!this.f_V && !this.f_v && this.f_w == null) {
            this.f();
         }
      }

      public void h() {
         this.f_U = false;
         this.f_V = false;
         this.f_w = null;
      }

      public List<String> i() {
         List var1 = HubE.a(this.f_F.get(), this.f_G.get(), this.f_H.get(), this.f_K.get(), this.f_L.get(), this.f_z != null && this.f_A);
         if (this.f_z == null && (this.f_W == null || this.f_W.length == 0)) {
            var1.add(com.duelsenjoyer.client.Lang.a("Export the pack first."));
         }

         return var1;
      }

      public boolean d(HubC var1) {
         long var2 = System.currentTimeMillis();
         if (var1.f_a.equals(this.f_x) && var2 - this.f_y <= 3000L) {
            this.f_x = null;
            HubA.k(var1.f_a).whenComplete((var2x, var3) -> HubE.b(() -> {
               if (var3 != null) {
                  HubE.this.a(HubE.a(HubA.a(var3)), true);
               } else {
                  this.f_u.removeIf(var1xxx -> var1xxx.f_a.equals(var1.f_a));
                  this.f_a.removeIf(var1xxx -> var1xxx.f_a.equals(var1.f_a));
                  if (this.f_k != null && this.f_k.f_a.equals(var1.f_a)) {
                     this.f_k = null;
                  }

                  HubE.this.a(com.duelsenjoyer.client.Lang.a("Deleted \"%s\" from the hub.", var1.f_b), false);
               }
            }));
            return true;
         } else {
            this.f_x = var1.f_a;
            this.f_y = var2;
            return false;
         }
      }

      public void a(byte[] var1, int var2, String var3) {
         this.m();
         this.f_z = null;
         this.f_W = var1;
         this.f_X = var2;
         this.f_E = 0;
         String var4 = var3 == null ? "" : var3;
         this.f_F.set(var4.length() > 40 ? var4.substring(0, 40) : var4);
      }

      public void e(HubC var1) {
         this.m();
         this.f_z = var1.f_a;
         this.f_W = null;
         this.f_X = var1.f_n;
         this.f_E = var1.f_p;
         this.f_A = var1.f_g;
         this.f_F.set(var1.f_b);
         this.f_G.set(var1.f_c);
         this.f_H.set(String.join(", ", var1.f_d));
         this.f_I.set(var1.f_f);
         this.f_J.set(var1.f_e == null);
         this.f_K.set(var1.f_g);
         this.f_O = var1.f_q;
      }

      public void a(byte[] var1, int var2) {
         this.f_W = var1;
         this.f_X = var2;
      }

      private void m() {
         this.f_Z++;
         if (this.f_O != null && this.f_O.startsWith("local:")) {
            HubD.c(this.f_O);
         }

         this.f_O = null;
         this.f_N = null;
         this.f_A = false;
         this.f_W = null;
         this.f_X = 0;
         this.f_E = 0;

         for (Setting var2 : this.f_M) {
            var2.reset();
         }
      }

      public void j() {
         if (this.f_O != null && this.f_O.startsWith("local:")) {
            HubD.c(this.f_O);
         }

         this.f_O = null;
         this.f_N = this.f_z != null ? "" : null;
      }

      public void k() {
         if (!this.f_P) {
            this.f_P = true;
            HubE.a("local:g", (var1, var2, var3) -> {
               this.f_P = false;
               if (var3 != null) {
                  HubE.this.a(var3, true);
               } else if (var1 != null) {
                  if (this.f_O != null && this.f_O.startsWith("local:")) {
                     HubD.c(this.f_O);
                  }

                  this.f_O = var1;
                  this.f_N = var2;
               }
            });
         }
      }

      public void a(Runnable var1) {
         if (!this.f_B) {
            List var2 = this.i();
            if (!var2.isEmpty()) {
               this.f_D = System.currentTimeMillis();
               HubE.this.a((String)var2.get(0), true);
            } else {
               String var3 = this.f_F.get().trim();
               if (var3.length() > 40) {
                  var3 = var3.substring(0, 40);
               }

               String var4 = this.f_G.get().trim();
               if (var4.length() > 500) {
                  var4 = var4.substring(0, 500);
               }

               String var5;
               if (!this.f_K.get()) {
                  var5 = this.f_z != null && this.f_A ? "" : null;
               } else if (this.f_L.get().isEmpty()) {
                  if (this.f_z == null || !this.f_A) {
                     HubE.this.a(com.duelsenjoyer.client.Lang.a("Enter a password or turn the lock off."), true);
                     return;
                  }

                  var5 = null;
               } else {
                  var5 = this.f_L.get();
               }

               boolean var6 = this.f_J.get();
               String var7 = null;
               if (!var6) {
                  try {
                     var7 = Minecraft.getInstance().getUser().getName();
                  } catch (RuntimeException var13) {
                  }
               }

               HubA.I_b var8 = new HubA.I_b(var3, var4, HubE.e(this.f_H.get()), this.f_I.get(), var5, var6, var7, this.f_N, this.f_W, this.f_X, this.f_E);
               this.f_B = true;
               String var9 = var3;
               String var10 = this.f_z;
               int var11 = this.f_Z;
               CompletableFuture<?> var12 = var10 == null ? HubA.a(var8) : HubA.a(var10, var8);
               var12.whenComplete((var5x, var6x) -> HubE.b(() -> {
                  this.f_B = false;
                  if (var6x != null) {
                     this.f_D = System.currentTimeMillis();
                     HubE.this.a(HubE.a(HubA.a(var6x)), true);
                  } else {
                     this.f_C = System.currentTimeMillis();
                     HubE.this.a(com.duelsenjoyer.client.Lang.a(var10 == null ? "Published \"%s\"." : "Saved \"%s\".", var9), false);
                     if (var11 != this.f_Z) {
                        this.f_U = false;
                        this.f();
                     } else {
                        this.m();
                        this.f_z = null;
                        this.f_U = false;
                        this.f();
                        var1.run();
                     }
                  }
               }));
            }
         }
      }
   }

   public interface I_b {
      void done(String var1, String var2, String var3);
   }

   public enum I_c {
      POPULAR("popular", "Popular"),
      LIKES("likes", "Most liked"),
      USES("uses", "Most used"),
      VIEWS("views", "Most viewed"),
      NEW("new", "Newest");

      public final String key;
      public final String label;

      I_c(String var3, String var4) {
         this.key = var3;
         this.label = var4;
      }
   }
}
