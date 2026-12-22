package com.duelsenjoyer.client.module.social;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class AutoMessage extends com.duelsenjoyer.client.module.Module {
   private static final String f_m = "abcdefghijkmnopqrstuvwxyz23456789";
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_o = this.f_n
      .add(new com.duelsenjoyer.client.setting.StringListSetting.Builder().name("messages").description("Messages or /commands to send.").defaultValue("DuelsEnjoyer on top!").build());
   private final com.duelsenjoyer.client.setting.RangeSetting f_p = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Seconds between messages (random inside the span each time).")
            .defaultValue(60.0, 60.0)
            .range(1.0, 3600.0)
            .sliderRange(5.0, 600.0)
            .unit("s")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoMessage.I_a> f_q = this.f_n
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("order"))
                  .description("InOrder goes down the list, Random picks one (never the same one twice in a row)."))
               .defaultValue(AutoMessage.I_a.InOrder))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("random-suffix")
            .description("Adds a few random characters so the server does not block repeated messages.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("suffix-length")
            .description("How many random characters to add.")
            .defaultValue(Integer.valueOf(4))
            .range(1, 16)
            .sliderRange(2, 8)
            .visible(this.f_r::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("send-on-enable").description("Sends the first message right away instead of waiting one delay.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("disable-on-leave").description("Turns off when you leave the server.").defaultValue(true).build());
   private int f_v;
   private int f_w;
   private int f_x = -1;

   public AutoMessage() {
      super(com.duelsenjoyer.client.module.Category.MISC, "auto-message", "Sends chat messages from a list on a timer.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_v = this.f_t.get() ? 0 : this.f_p.randomInt() * 20;
      this.f_w = 0;
      this.f_x = -1;
   }

   @Override
   public void onDeactivate() {
      if (this.f_u.get()) {
         this.mc.execute(this::disable);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      List var2 = this.f_o.get();
      if (this.mc.getConnection() != null && !var2.isEmpty()) {
         if (--this.f_v <= 0) {
            this.f_v = this.f_p.randomInt() * 20;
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

            ChatSoundHelper.b(var3);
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
