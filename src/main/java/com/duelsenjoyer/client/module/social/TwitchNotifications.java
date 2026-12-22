package com.duelsenjoyer.client.module.social;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent.OpenUrl;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TwitchNotifications extends com.duelsenjoyer.client.module.Module {
   private static final Pattern f_m = Pattern.compile("[a-z0-9_]{3,25}");
   private static final ExecutorService f_n = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "duelsenjoyer-twitch");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final HttpClient f_o = HttpClient.newBuilder().followRedirects(Redirect.NEVER).connectTimeout(Duration.ofSeconds(8L)).build();
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final Map<String, TwitchNotifications.I_a> f_u = new HashMap<>();
   private final Map<String, Long> f_v = new HashMap<>();
   private final ConcurrentLinkedQueue<String[]> f_w = new ConcurrentLinkedQueue<>();
   private volatile boolean f_x;
   private long f_y;
   private int f_z;

   public TwitchNotifications() {
      super(
         com.duelsenjoyer.client.module.Category.f_g,
         "twitch-notifications",
         "Twitch Notifications",
         "Tells you when streamers on your list go live on Twitch, with a big notification that also shows on your stream."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.StringListSetting.I_a()
            .b("streamers")
            .c("Streamers")
            .d("Twitch names to watch. Type the channel name (as in twitch.tv/name) and add as many as you like.")
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("check-every")
            .c("Check Every")
            .d("Seconds between two checks of the same streamer.")
            .a(Integer.valueOf(60))
            .a(20, 600)
            .b(20, 300)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("already-live")
            .c("Show Already Live")
            .d("When you turn the module on or add a streamer who is live right now, shows a small notice too.")
            .a(true)
            .a()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("chat-link")
            .c("Chat Link")
            .d("Also writes a chat line with a clickable link to the stream (only you see it).")
            .a(true)
            .a()
      );
      this.f_t = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("sound").c("Sound").d("Plays the announcement sound.").a(true).a());
      this.f_j = false;
   }

   @Override
   public void g() {
      if (this.f_l) {
         this.f_u.clear();
         this.f_v.clear();
         this.f_w.clear();
         this.f_y = 0L;
      }
   }

   static String a(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      int var2 = var1.lastIndexOf(47);
      if (var2 >= 0) {
         var1 = var1.substring(var2 + 1);
      }

      if (var1.startsWith("@")) {
         var1 = var1.substring(1);
      }

      int var3 = var1.indexOf(63);
      if (var3 >= 0) {
         var1 = var1.substring(0, var3);
      }

      return f_m.matcher(var1).matches() ? var1 : null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      String[] var2;
      while ((var2 = this.f_w.poll()) != null) {
         this.a(var2[0], var2[1], var2.length > 2 ? var2[2] : null);
      }

      long var3 = System.currentTimeMillis();
      if (!this.f_x && var3 >= this.f_y) {
         ArrayList var5 = new ArrayList();

         for (String var7 : this.f_p.get()) {
            String var8 = a(var7);
            if (var8 != null && !var5.contains(var8)) {
               var5.add(var8);
            }
         }

         this.f_u.keySet().retainAll(var5);
         if (!var5.isEmpty()) {
            long var11 = this.f_q.get().intValue() * 1000L;

            for (int var12 = 0; var12 < var5.size(); var12++) {
               String var9 = (String)var5.get((this.f_z + var12) % var5.size());
               Long var10 = this.f_v.get(var9);
               if (var10 == null || var3 - var10 >= var11) {
                  this.f_z = (this.f_z + var12 + 1) % var5.size();
                  this.f_v.put(var9, var3);
                  this.f_x = true;
                  this.f_y = var3 + 1500L;
                  f_n.execute(() -> {
                     try {
                        this.f_w.add(b(var9));
                     } finally {
                        this.f_x = false;
                     }
                  });
                  return;
               }
            }
         }
      }
   }

   private static String[] b(String var0) {
      try {
         HttpRequest var1 = HttpRequest.newBuilder(URI.create("https://static-cdn.jtvnw.net/previews-ttv/live_user_" + var0 + "-80x45.jpg"))
            .timeout(Duration.ofSeconds(10L))
            .header("User-Agent", "Mozilla/5.0")
            .method("HEAD", BodyPublishers.noBody())
            .build();
         int var2 = f_o.send(var1, BodyHandlers.discarding()).statusCode();
         if (var2 == 200) {
            return new String[]{var0, "live"};
         }

         if (var2 >= 300 && var2 < 400) {
            return new String[]{var0, "offline"};
         }
      } catch (Exception var4) {
      }

      try {
         HttpRequest var5 = HttpRequest.newBuilder(URI.create("https://www.twitch.tv/" + var0))
            .timeout(Duration.ofSeconds(15L))
            .header("User-Agent", "Mozilla/5.0")
            .GET()
            .build();
         HttpResponse var6 = f_o.send(var5, BodyHandlers.ofString());
         if (var6.statusCode() == 200) {
            return new String[]{var0, ((String)var6.body()).contains("\"isLiveBroadcast\":true") ? "live" : "offline"};
         }
      } catch (Exception var3) {
      }

      return new String[]{var0, "error"};
   }

   private void a(String var1, String var2, String var3) {
      if (this.i() && !"error".equals(var2)) {
         boolean var4 = false;

         for (String var6 : this.f_p.get()) {
            if (var1.equals(a(var6))) {
               var4 = true;
               break;
            }
         }

         if (var4) {
            TwitchNotifications.I_a var10 = this.f_u.getOrDefault(var1, TwitchNotifications.I_a.UNKNOWN);
            TwitchNotifications.I_a var11 = "live".equals(var2) ? TwitchNotifications.I_a.LIVE : TwitchNotifications.I_a.OFFLINE;
            this.f_u.put(var1, var11);
            if (var11 == TwitchNotifications.I_a.LIVE && var10 != TwitchNotifications.I_a.LIVE) {
               ItemStack var7 = new ItemStack(Items.AMETHYST_SHARD);
               if (var10 == TwitchNotifications.I_a.OFFLINE) {
                  com.duelsenjoyer.client.util.HudToast.a("LIVE ON TWITCH!", var1 + " " + com.duelsenjoyer.client.Lang.a("is live now"), var7, this.f_t.get());
               } else {
                  if (!this.f_r.get()) {
                     return;
                  }

                  com.duelsenjoyer.client.util.HudToast.a(var1 + " · " + com.duelsenjoyer.client.Lang.a("live on Twitch"), var7, this.f_t.get());
               }

               if (this.f_s.get() && this.f_a.gui != null) {
                  String var8 = "https://twitch.tv/" + var1;
                  MutableComponent var9 = Component.literal(var8)
                     .setStyle(
                        Style.EMPTY
                           .withColor(ChatFormatting.LIGHT_PURPLE)
                           .withUnderlined(true)
                           .withClickEvent(new OpenUrl(URI.create(var8)))
                           .withHoverEvent(new ShowText(Component.literal(var8)))
                     );
                  this.f_a
                     .gui
                     .hud
                     .getChat()
                     .addClientSystemMessage(
                        Component.literal("[Twitch] ")
                           .withStyle(ChatFormatting.DARK_PURPLE)
                           .append(Component.literal(var1 + " " + com.duelsenjoyer.client.Lang.a("is live now") + " ").withStyle(ChatFormatting.WHITE))
                           .append(var9)
                     );
               }
            }
         }
      }
   }

   private enum I_a {
      UNKNOWN,
      LIVE,
      OFFLINE;
   }
}
