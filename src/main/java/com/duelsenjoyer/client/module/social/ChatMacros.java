package com.duelsenjoyer.client.module.social;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;

public final class ChatMacros extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 5;
   private static final long f_n = 400L;
   private final List<com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind>> f_o = new ArrayList<>();
   private final List<com.duelsenjoyer.client.setting.Setting<String>> f_p = new ArrayList<>();
   private final long[] f_q = new long[5];
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;

   public ChatMacros() {
      super(com.duelsenjoyer.client.module.Category.MISC, "chat-macros", "Bind messages or /commands to keys (up to 5).");
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("click-sound").description("Soft click when a macro is sent (menu sound pack).").defaultValue(true).build());

      for (int var2 = 0; var2 < 5; var2++) {
         int var3 = var2;
         com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Macro " + (var2 + 1));
         this.f_o
            .add(
               var4.add(
                  new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
                     .name("key-" + (var2 + 1))
                     .description("Key or mouse button that sends this macro.")
                     .visible(() -> this.a(var3))
                     .onPress(() -> this.b(var3))
                     .build()
               )
            );
         this.f_p
            .add(
               var4.add(
                  new com.duelsenjoyer.client.setting.StringSetting.Builder()
                     .name("message-" + (var2 + 1))
                     .description("Text or /command, e.g. /home or \"I'm at {coords}\".")
                     .defaultValue("")
                     .visible(() -> this.a(var3))
                     .build()
               )
            );
      }
   }

   private boolean a(int var1) {
      return var1 == 0 ? true : !this.f_p.get(var1 - 1).get().isBlank() || this.f_o.get(var1).get().d() || !this.f_p.get(var1).get().isBlank();
   }

   private void b(int var1) {
      long var2 = System.currentTimeMillis();
      if (var2 - this.f_q[var1] >= 400L) {
         String var4 = this.f_p.get(var1).get().trim();
         if (!var4.isEmpty()) {
            if (ChatSoundHelper.b(this.a(var4))) {
               this.f_q[var1] = var2;
               if (this.f_r.get()) {
                  ChatSoundHelper.b("click", 1.1F, 0.7F);
               }
            }
         }
      }
   }

   private String a(String var1) {
      if (var1.indexOf(123) < 0) {
         return var1;
      }

      LocalPlayer var2 = this.mc.player;
      if (var2 == null) {
         return var1;
      }

      BlockPos var3 = var2.blockPosition();
      return var1.replace("{coords}", var3.getX() + " " + var3.getY() + " " + var3.getZ())
         .replace("{x}", Integer.toString(var3.getX()))
         .replace("{y}", Integer.toString(var3.getY()))
         .replace("{z}", Integer.toString(var3.getZ()))
         .replace("{health}", Integer.toString(Math.round(var2.getHealth() + var2.getAbsorptionAmount())));
   }
}
