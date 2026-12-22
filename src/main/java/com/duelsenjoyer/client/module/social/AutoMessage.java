package com.duelsenjoyer.client.module.social;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class AutoMessage extends com.duelsenjoyer.client.module.Module {
   private static final String f_m = "abcdefghijkmnopqrstuvwxyz23456789";
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_o = this.f_n
      .a(new com.duelsenjoyer.client.setting.StringListSetting.I_a().b("messages").d("Messages or /commands to send.").a("DuelsEnjoyer on top!").a());
   private final com.duelsenjoyer.client.setting.RangeSetting f_p = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("delay")
            .d("Seconds between messages (random inside the span each time).")
            .a(60.0, 60.0)
            .b(1.0, 3600.0)
            .c(5.0, 600.0)
            .a("s")
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoMessage.I_a> f_q = this.f_n
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("order"))
                  .d("InOrder goes down the list, Random picks one (never the same one twice in a row)."))
               .a(AutoMessage.I_a.InOrder))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("random-suffix")
            .d("Adds a few random characters so the server does not block repeated messages.")
            .a(false)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("suffix-length")
            .d("How many random characters to add.")
            .a(Integer.valueOf(4))
            .a(1, 16)
            .b(2, 8)
            .a(this.f_r::get)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_n
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("send-on-enable").d("Sends the first message right away instead of waiting one delay.").a(false).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_n
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("disable-on-leave").d("Turns off when you leave the server.").a(true).a());
   private int f_v;
   private int f_w;
   private int f_x = -1;

   public AutoMessage() {
      super(com.duelsenjoyer.client.module.Category.f_g, "auto-message", "Sends chat messages from a list on a timer.");
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_v = this.f_t.get() ? 0 : this.f_p.e() * 20;
      this.f_w = 0;
      this.f_x = -1;
   }

   @Override
   public void h() {
      if (this.f_u.get()) {
         this.f_a.execute(this::m);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      List var2 = this.f_o.get();
      if (this.f_a.getConnection() != null && !var2.isEmpty()) {
         if (--this.f_v <= 0) {
            this.f_v = this.f_p.e() * 20;
            String var3;
            if (this.f_q.get() == AutoMessage.I_a.Random) {
               int var4 = ThreadLocalRandom.current().nextInt(var2.size());
               if (var2.size() > 1 && var4 == this.f_x) {
                  var4 = (var4 + 1 + ThreadLocalRandom.current().nextInt(var2.size() - 1)) % var2.size();
               }

               this.f_x = var4;
               var3 = (String)var2.get(var4);
            } else {
               if (this.f_w >= var2.size()) {
                  this.f_w = 0;
               }

               var3 = (String)var2.get(this.f_w++);
            }

            if (this.f_r.get() && !var3.startsWith("/")) {
               var3 = var3 + " " + this.a(this.f_s.get());
            }

            ClassM.b(var3);
         }
      }
   }

   private String a(int var1) {
      StringBuilder var2 = new StringBuilder(var1);
      ThreadLocalRandom var3 = ThreadLocalRandom.current();

      for (int var4 = 0; var4 < var1; var4++) {
         var2.append("abcdefghijkmnopqrstuvwxyz23456789".charAt(var3.nextInt("abcdefghijkmnopqrstuvwxyz23456789".length())));
      }

      return var2.toString();
   }

   public enum I_a {
      InOrder,
      Random;
   }
}
