package com.duelsenjoyer.client.module.social;

public final class ChatNotifications extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("toggle-messages").d("\"Toggled X on/off\" when you use a keybind.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("info").d("Status messages from modules (e.g. \"Delivered to order #3\").").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("warnings").d("Warnings from modules.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("errors").d("Errors from modules (e.g. \"No cobwebs in your hotbar\").").a(true).a());

   public ChatNotifications() {
      super(com.duelsenjoyer.client.module.Category.f_g, "chat-notifications", "Shows DuelsEnjoyer messages in chat. Turn off for a clean chat.");
      this.f_j = false;
      this.f();
   }

   public static boolean a(ChatNotifications.I_a var0) {
      ChatNotifications var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(ChatNotifications.class);
      if (var1 == null) {
         return true;
      }

      if (!var1.i()) {
         return true;
      }

      return switch (var0) {
         case Toggle -> var1.f_n.get();
         case Info -> var1.f_o.get();
         case Warning -> var1.f_p.get();
         case Error -> var1.f_q.get();
      };
   }

   public enum I_a {
      Toggle,
      Info,
      Warning,
      Error;

      private static ChatNotifications.I_a[] $values() {
         return new ChatNotifications.I_a[]{Toggle, Info, Warning, Error};
      }
   }
}
