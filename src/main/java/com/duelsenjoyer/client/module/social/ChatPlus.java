package com.duelsenjoyer.client.module.social;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ChatPlus extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.f_f.a("Timestamps");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("timestamps").d("Puts the time in front of every chat line.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<ChatPlus.I_a> f_o = this.f_m
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("time-format"))
                     .d("H24 = 14:05, H24Seconds = 14:05:09, H12 = 2:05 PM."))
                  .a(ChatPlus.I_a.H24))
               .a(this.f_n::get))
            .a()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_p = this.f_f.a("Mentions");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_p
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("highlight-mentions").d("Marks messages that contain your name (but not your own messages).").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_r = this.f_p
      .a(new com.duelsenjoyer.client.setting.StringListSetting.I_a().b("keywords").d("Extra words that also count as a mention (not case sensitive).").a(this.f_q::get).a());
   private final com.duelsenjoyer.client.setting.Setting<ClassH> f_s = this.f_p
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("mention-sound"))
                     .d("Sound played when you are mentioned. Client uses the menu sound pack."))
                  .a(ClassH.Pling))
               .a(this.f_q::get))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t = this.f_p
      .a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("volume")
            .d("Volume of the mention sound.")
            .a(Double.valueOf(0.7))
            .a(0.0, 1.0)
            .b(0.0, 1.0)
            .a(2)
            .a(() -> this.f_q.get() && this.f_s.get() != ClassH.None)
            .c()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_u = this.f_f.a("Anti Spam");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_u
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("stack-duplicates")
            .d("Hides identical messages that arrive right after each other and shows how often they repeated.")
            .a(true)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w = this.f_u
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("stack-window")
            .d("Seconds within which an identical message counts as a repeat.")
            .a(Integer.valueOf(10))
            .a(1, 120)
            .b(2, 60)
            .a(this.f_v::get)
            .a()
      );
   private static final int f_x = 7237242;
   private static final long f_y = 1500L;
   private boolean f_z;
   private DateTimeFormatter f_A;
   private ChatPlus.I_a f_B;
   private String f_C;
   private long f_D;
   private int f_E;
   private String f_F;
   private Pattern f_G;
   private long f_H;

   public ChatPlus() {
      super(com.duelsenjoyer.client.module.Category.f_g, "chat-plus", "Chat timestamps, highlighted mentions with a sound, and stacking of repeated messages.");
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_C = null;
      this.f_E = 0;
   }

   @Override
   public void h() {
      this.a();
      this.f_C = null;
   }

   @com.duelsenjoyer.client.event.EventHandler(a = -1000)
   private void a(com.duelsenjoyer.client.event.ActionEvent var1) {
      if (!this.f_z) {
         Component var2 = var1.c();
         String var3 = var2.getString();
         long var4 = System.currentTimeMillis();
         if (this.f_v.get() && var3.equals(this.f_C) && var4 - this.f_D <= this.f_w.get().intValue() * 1000L) {
            var1.a();
            this.f_E++;
            this.f_D = var4;
         } else {
            this.a();
            this.f_C = var3;
            this.f_D = var4;
            boolean var6 = this.f_q.get() && this.a(var3);
            if (this.f_n.get() || var6) {
               MutableComponent var7 = Component.empty();
               if (this.f_n.get()) {
                  var7.append(ClassM.a("[" + this.b() + "] ", 7237242));
               }

               if (var6) {
                  var7.append(Component.literal("▍ ").withColor(com.duelsenjoyer.client.theme.ThemeManager.k() & 16777215));
                  if (var4 - this.f_H > 1000L) {
                     this.f_H = var4;
                     this.f_s.get().play("on", 1.25F, this.f_t.get().floatValue());
                  }
               }

               var7.append(var2);
               var1.a();
               this.a(var7);
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      if (this.f_E > 0 && System.currentTimeMillis() - this.f_D > 1500L) {
         this.a();
      }
   }

   private void a() {
      if (this.f_E > 0) {
         int var1 = this.f_E;
         this.f_E = 0;
         String var2 = com.duelsenjoyer.client.Lang.a(var1 == 1 ? "↳ repeated %d more time" : "↳ repeated %d more times", var1);
         MutableComponent var3 = Component.empty();
         if (this.f_n.get()) {
            var3.append(ClassM.a("[" + this.b() + "] ", 7237242));
         }

         this.a(var3.append(ClassM.a(var2, -7697770)));
      }
   }

   private void a(Component var1) {
      if (this.f_a.gui != null) {
         this.f_z = true;

         try {
            this.f_a.gui.hud.getChat().addClientSystemMessage(var1);
         } finally {
            this.f_z = false;
         }
      }
   }

   private String b() {
      ChatPlus.I_a var1 = this.f_o.get();
      if (this.f_A == null || this.f_B != var1) {
         this.f_B = var1;

         this.f_A = DateTimeFormatter.ofPattern(switch (var1) {
            case H24 -> "HH:mm";
            case H24Seconds -> "HH:mm:ss";
            case H12 -> "h:mm a";
         }, Locale.ENGLISH);
      }

      return LocalTime.now().format(this.f_A);
   }

   private boolean a(String var1) {
      String var2 = this.f_a.player != null ? this.f_a.player.getName().getString() : this.f_a.getUser().getName();
      if (var2 != null && !var2.isEmpty()) {
         if (!var2.equals(this.f_F)) {
            this.f_F = var2;
            this.f_G = Pattern.compile("(?<![A-Za-z0-9_])" + Pattern.quote(var2) + "(?![A-Za-z0-9_])", 2);
         }

         Matcher var3 = this.f_G.matcher(var1);
         if (var3.find()) {
            return !this.a(var1, var3);
         }
      }

      List<String> var7 = this.f_r.get();
      if (!var7.isEmpty()) {
         String var4 = var1.toLowerCase(Locale.ROOT);

         for (String var6 : var7) {
            if (!var6.isBlank() && var4.contains(var6.toLowerCase(Locale.ROOT))) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean a(String var1, Matcher var2) {
      if (var2.start() > 32) {
         return false;
      }

      int var3 = var2.end();

      while (var3 < var1.length() && var1.charAt(var3) == ' ') {
         var3++;
      }

      if (var3 >= var1.length()) {
         return false;
      }

      char var4 = var1.charAt(var3);
      return var4 == '>' || var4 == ':' || var4 == 187 || var4 == ']';
   }

   public enum I_a {
      H24,
      H24Seconds,
      H12;
   }
}
