package com.duelsenjoyer.client.module.render;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class NickHider extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 4000;
   private static NickHider f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<String> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<String> f_r;
   private final com.duelsenjoyer.client.setting.Setting<String> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final Map<String, Integer> f_w = new LinkedHashMap<>();
   private volatile NickHider.I_a f_x = new NickHider.I_a(0);
   private int f_y;
   private static final ClassValue<Boolean> f_z = new ClassValue<Boolean>() {
      @Override
      protected Boolean computeValue(Class<?> var1) {
         return !var1.isHidden() && var1.getName().startsWith(StringSplitter.class.getName() + "$");
      }
   };

   public NickHider() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "nick-hider",
         "Nick Hider",
         "Hides your name and the names of other players for clips and montages: name tags, tab list, chat, scoreboard, titles. Only on your screen."
      );
      f_n = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Other players");
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hide-own-name").title("Hide My Name").description("Shows your alias instead of your name.").defaultValue(true).build());
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder().name("own-alias").title("My Alias").description("Shown instead of your name.").defaultValue("Me").visible(() -> this.f_o.get()).build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("replace-everywhere")
            .title("Replace Everywhere")
            .description("Also replaces the names in chat, scoreboard, titles, boss bars, signs and menus. Off = only name tags and tab list.")
            .defaultValue(true)
            .build()
      );
      this.f_q = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-other-names")
            .title("Hide Enemy Names")
            .description("Shows an alias instead of the names of other players.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("enemy-alias")
            .title("Enemy Alias")
            .description("Shown instead of the name of every player who is not your friend.")
            .defaultValue("Enemy")
            .visible(() -> this.f_q.get())
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("friend-alias")
            .title("Friend Alias")
            .description("Shown instead of the names of your friends. Empty = friends keep their name.")
            .defaultValue("Friend")
            .visible(() -> this.f_q.get())
            .build()
      );
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("number-players")
            .title("Number Players")
            .description("Adds a number so you can tell players apart: Enemy 1, Enemy 2 ...")
            .defaultValue(false)
            .visible(() -> this.f_q.get())
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("no-name-tags")
            .title("No Name Tags")
            .description("Other players get no name tag at all (Player Tags included).")
            .defaultValue(false)
            .build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_w.clear();
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.f_w.clear();
      this.f_x = new NickHider.I_a(0);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      if (++this.f_y % 10 == 0) {
         this.a();
      }
   }

   private void a() {
      if (this.mc.getConnection() != null) {
         if (this.f_w.size() > 4000) {
            this.f_w.clear();
         }

         String var1 = this.mc.getUser().getName();

         for (PlayerInfo var3 : this.mc.getConnection().getOnlinePlayers()) {
            String var4 = var3.getProfile().name();
            if (c(var4) && !var4.equalsIgnoreCase(var1) && !this.f_w.containsKey(var4)) {
               this.f_w.put(var4, this.f_w.size() + 1);
            }
         }

         NickHider.I_a var5 = new NickHider.I_a(this.f_w.size());

         for (Entry var7 : this.f_w.entrySet()) {
            var5.a((String)var7.getKey(), this.a((String)var7.getKey(), (Integer)var7.getValue()));
         }

         this.f_x = var5;
      }
   }

   private static boolean c(String var0) {
      if (var0 != null && var0.length() >= 3 && var0.length() <= 16) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            if (!a(var0.charAt(var1))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private String a(String var1, int var2) {
      boolean var3 = com.duelsenjoyer.client.util.FriendsManager.a().a(var1);
      String var4 = var3 ? this.f_s.get() : this.f_r.get();
      if (var4 != null && !var4.isBlank()) {
         return this.f_t.get() && var2 > 0 ? var4 + " " + var2 : var4;
      } else {
         return var3 ? var1 : "Enemy";
      }
   }

   private String b() {
      String var1 = this.f_p.get();
      return var1 != null && !var1.isBlank() ? var1 : "Me";
   }

   private static NickHider c() {
      NickHider var0 = f_n;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   private static boolean a(char var0) {
      return var0 == '_' || var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z';
   }

   public static String a(String var0) {
      NickHider var1 = c();
      if (var1 == null || var0 == null) {
         return null;
      }

      if (var0.equalsIgnoreCase(Minecraft.getInstance().getUser().getName())) {
         return var1.f_o.get() ? var1.b() : null;
      }

      if (var1.f_q.get() && c(var0)) {
         String var2 = var1.f_x.a(var0, 0, var0.length());
         if (var2 == null) {
            var2 = var1.a(var0, 0);
         }

         return var2.equals(var0) ? null : var2;
      } else {
         return null;
      }
   }

   public static Component a(Component var0, String var1, boolean var2) {
      String var3 = var0 == null ? null : a(var1);
      if (var3 == null) {
         return var0;
      } else {
         MutableComponent var4 = Component.empty();
         boolean[] var5 = new boolean[]{false};
         var0.visit((var4x, var5x) -> {
            int var6 = var5x.indexOf(var1);
            if (var6 < 0) {
               var4.append(Component.literal(var5x).setStyle(var4x));
            } else {
               var5[0] = true;
               var4.append(Component.literal(var5x.substring(0, var6) + var3 + var5x.substring(var6 + var1.length())).setStyle(var4x));
            }

            return Optional.empty();
         }, Style.EMPTY);
         if (var5[0]) {
            return var4;
         } else {
            return (Component)(!var2 && !var0.getString().contains(var1) ? var0 : Component.literal(var3).setStyle(var0.getStyle()));
         }
      }
   }

   public static boolean a(Entity var0) {
      NickHider var1 = c();
      return var1 != null && var1.f_v.get() && var0 instanceof Player && var0 != Minecraft.getInstance().player;
   }

   public static boolean a(FormattedCharSink var0) {
      return var0 != null && f_z.get(var0.getClass());
   }

   public static String b(String var0) {
      NickHider var1 = c();
      if (var1 != null && var0 != null && var0.length() >= 2 && var1.f_u.get()) {
         Minecraft var2 = Minecraft.getInstance();
         if (var1.f_o.get() && var2.getUser() != null) {
            var0 = StreamerMode.a(var0, var2.getUser().getName(), var1.b());
         }

         NickHider.I_a var3 = var1.f_x;
         if (var3.f_d != 0 && var1.f_q.get() && (var2.gui.screen() == null || !var2.gui.screen().getClass().getName().startsWith("com.duelsenjoyer.client."))) {
            StringBuilder var4 = null;
            int var5 = 0;
            int var6 = var0.length();

            for (int var7 = 0; var7 < var6; var7++) {
               char var8 = var0.charAt(var7);
               if (var8 == 167) {
                  var7++;
               } else if (a(var8)) {
                  int var9 = var7;

                  while (var7 < var6 && a(var0.charAt(var7))) {
                     var7++;
                  }

                  if (var7 - var9 >= 3 && var7 - var9 <= 16) {
                     String var10 = var3.a(var0, var9, var7);
                     if (var10 != null) {
                        if (var4 == null) {
                           var4 = new StringBuilder(var6 + 8);
                        }

                        var4.append(var0, var5, var9).append(var10);
                        var5 = var7;
                     }
                  }

                  var7--;
               }
            }

            return var4 == null ? var0 : var4.append(var0, var5, var6).toString();
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static final class I_a {
      final String[] f_a;
      final String[] f_b;
      final int f_c;
      int f_d;

      I_a(int var1) {
         int var2 = Integer.highestOneBit(Math.max(8, var1 * 2)) << 1;
         this.f_a = new String[var2];
         this.f_b = new String[var2];
         this.f_c = var2 - 1;
      }

      private static int b(String var0, int var1, int var2) {
         int var3 = 0;

         for (int var4 = var1; var4 < var2; var4++) {
            var3 = var3 * 31 + var0.charAt(var4);
         }

         return var3 ^ var3 >>> 15;
      }

      void a(String var1, String var2) {
         int var3 = b(var1, 0, var1.length()) & this.f_c;

         while (this.f_a[var3] != null) {
            var3 = var3 + 1 & this.f_c;
         }

         this.f_a[var3] = var1;
         this.f_b[var3] = var2;
         this.f_d++;
      }

      String a(String var1, int var2, int var3) {
         String var5;
         for (int var4 = b(var1, var2, var3) & this.f_c; (var5 = this.f_a[var4]) != null; var4 = var4 + 1 & this.f_c) {
            if (var5.length() == var3 - var2 && var1.startsWith(var5, var2)) {
               return this.f_b[var4];
            }
         }

         return null;
      }
   }
}
