package com.duelsenjoyer.client.module;

import com.duelsenjoyer.client.event.MouseButtonEvent;
import com.duelsenjoyer.client.gui.LicenseScreen;
import com.duelsenjoyer.client.module.utility.DuelsGui;
import com.duelsenjoyer.client.module.render.Spotify;
import com.duelsenjoyer.client.setting.KeybindSetting;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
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

public final class ModuleManager {
   private static final ModuleManager f_a = new ModuleManager();
   private final List<Module> f_b = new ArrayList<>();
   private final Map<Class<? extends Module>, Module> f_c = new HashMap<>();
   private final Map<Category, List<Module>> f_d = new HashMap<>();
   private final Set<Module> f_e = new HashSet<>();

   private ModuleManager() {
      for (Category var4 : Category.VALUES) {
         this.f_d.put(var4, new ArrayList<>());
      }
   }

   public static ModuleManager a() {
      return f_a;
   }

   public void a(Module var1) {
      this.f_b.add(var1);
      this.f_c.put((Class<? extends Module>)var1.getClass(), var1);
      this.f_d.get(var1.category).add(var1);
   }

   public <T extends Module> T a(Class<T> var1) {
      return (T)this.f_c.get(var1);
   }

   public Module a(String var1) {
      for (Module var3 : this.f_b) {
         if (var3.name.equalsIgnoreCase(var1)) {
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

            for (String var8 : Spotify.f_m) {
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

   public Collection<Module> b() {
      return this.f_b;
   }

   public List<Module> a(Category var1) {
      return this.f_d.get(var1);
   }

   public static Iterable<Category> c() {
      return Arrays.asList(Category.VALUES);
   }

   @SafeVarargs
   public final void a(Class<? extends Module>... var1) {
      for (Module var3 : this.f_b) {
         boolean var4 = false;

         for (Class var8 : var1) {
            if (var8 == var3.getClass()) {
               var4 = true;
               break;
            }
         }

         if (!var4) {
            var3.disable();
         }
      }
   }

   public void d() {
      for (Module var2 : this.f_b) {
         var2.activateIfReady();
      }
   }

   public void e() {
      for (Module var2 : this.f_b) {
         var2.deactivateOnLeave();
      }
   }

   public void f() {
      for (Module var2 : this.f_b) {
         var2.activateOnJoin();
      }
   }

   public void a(MouseButtonEvent var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.gui.screen() instanceof TitleScreen && var1.f_d == 1 && !com.duelsenjoyer.client.license.LicenseManager.a() && this.a(DuelsGui.class).keybind.a(var1.f_a, var1.f_b)) {
         var2.gui.setScreen(new LicenseScreen(var2.gui.screen()));
      } else {
         if (var2.gui.screen() != null && var1.f_d == 0 && !this.f_e.isEmpty()) {
            for (Module var4 : new ArrayList<>(this.f_e)) {
               if (var4.keybind.a(var1.f_a, var1.f_b)) {
                  this.f_e.remove(var4);
                  if (var4.toggleOnBindRelease && var4.isActive()) {
                     var4.toggleWithSound();
                  }
               }
            }
         }

         if (var2.gui.screen() == null && var1.f_d != -1) {
            if (!com.duelsenjoyer.client.license.LicenseManager.a()) {
               if (var1.f_d == 1 && this.a(DuelsGui.class).keybind.a(var1.f_a, var1.f_b)) {
                  var2.gui.setScreen(new LicenseScreen((Screen)null));
               }
            } else {
               boolean var11 = var2.level != null && var2.player != null;
               if (var1.f_d == 1 && this.a(DuelsGui.class).a(var1.f_a, var1.f_b)) {
                  this.a(DuelsGui.class).enable();
                  return;
               }

               for (Module var5 : this.f_b) {
                  if (var11 || var5.runInMainMenu) {
                     if (var5.keybind.a(var1.f_a, var1.f_b)) {
                        if (var1.f_d == 1) {
                           var5.toggleWithSound();
                           var5.onConfigLoaded();
                           if (var5.toggleOnBindRelease && var5.isActive()) {
                              this.f_e.add(var5);
                           }
                        } else if (var1.f_d == 0 && var5.toggleOnBindRelease && var5.isActive()) {
                           this.f_e.remove(var5);
                           var5.toggleWithSound();
                           var5.onConfigLoaded();
                        }
                     }

                     if (var5.isActive() && var11) {
                        for (SettingGroup var7 : var5.settings) {
                           for (Setting var9 : var7) {
                              if (var9 instanceof KeybindSetting var10) {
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
