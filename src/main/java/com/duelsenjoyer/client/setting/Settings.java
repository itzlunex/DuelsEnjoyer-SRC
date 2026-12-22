package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import org.slf4j.LoggerFactory;

public final class Settings implements Iterable<SettingGroup> {
   private final List<SettingGroup> f_a = new ArrayList<>();
   private SettingGroup f_b;

   public SettingGroup a() {
      if (this.f_b == null) {
         this.f_b = this.a("General");
      }

      return this.f_b;
   }

   public SettingGroup a(String var1) {
      SettingGroup var2 = new SettingGroup(var1);
      this.f_a.add(var2);
      return var2;
   }

   public Setting<?> b(String var1) {
      for (SettingGroup var3 : this.f_a) {
         Setting var4 = var3.a(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   public boolean b() {
      for (SettingGroup var2 : this.f_a) {
         if (!var2.f_b.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public Iterator<SettingGroup> iterator() {
      return this.f_a.iterator();
   }

   public JsonObject c() {
      JsonObject var1 = new JsonObject();

      for (SettingGroup var3 : this.f_a) {
         for (Setting var5 : var3) {
            JsonElement var6 = var5.b_();
            if (var6 != null) {
               var1.add(var5.f_g, var6);
            }
         }
      }

      return var1;
   }

   public void a(JsonObject var1) {
      for (Entry var3 : var1.entrySet()) {
         Setting var4 = this.b((String)var3.getKey());
         if (var4 != null) {
            try {
               var4.a((JsonElement)var3.getValue());
            } catch (RuntimeException var6) {
               LoggerFactory.getLogger("DuelsEnjoyer").warn("Setting {} could not be loaded", var3.getKey(), var6);
            }
         }
      }
   }

   public static String c(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var5 : var0.split("-")) {
         if (!var5.isEmpty()) {
            if (var1.length() > 0) {
               var1.append(' ');
            }

            if (!var5.equals("esp")
               && !var5.equals("hud")
               && !var5.equals("afk")
               && !var5.equals("tps")
               && !var5.equals("fps")
               && !var5.equals("ui")
               && !var5.equals("gui")
               && !var5.equals("id")
               && !var5.equals("url")) {
               var1.append(var5.substring(0, 1).toUpperCase(Locale.ROOT)).append(var5.substring(1));
            } else {
               var1.append(var5.toUpperCase(Locale.ROOT));
            }
         }
      }

      return var1.toString();
   }
}
