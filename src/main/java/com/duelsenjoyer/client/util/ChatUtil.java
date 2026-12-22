package com.duelsenjoyer.client.util;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ChatUtil {
   private ChatUtil() {
   }

   public static void a(String var0, String var1) {
      if (com.duelsenjoyer.client.module.social.ChatNotifications.a(com.duelsenjoyer.client.module.social.ChatNotifications.I_a.Info)) {
         a(var0, var1, ChatFormatting.GRAY, true);
      }
   }

   public static void b(String var0, String var1) {
      if (com.duelsenjoyer.client.module.social.ChatNotifications.a(com.duelsenjoyer.client.module.social.ChatNotifications.I_a.Warning)) {
         a(var0, var1, ChatFormatting.YELLOW, true);
      }
   }

   public static void c(String var0, String var1) {
      if (com.duelsenjoyer.client.module.social.ChatNotifications.a(com.duelsenjoyer.client.module.social.ChatNotifications.I_a.Error)) {
         a(var0, var1, ChatFormatting.RED, true);
      }
   }

   public static void a(String var0) {
      a((String)null, var0, ChatFormatting.GRAY, true);
   }

   public static void b(String var0) {
      a((String)null, var0, ChatFormatting.YELLOW, true);
   }

   public static void c(String var0) {
      a((String)null, var0, ChatFormatting.RED, true);
   }

   public static void a(String var0, String var1, ChatFormatting var2, boolean var3) {
      Minecraft var4 = Minecraft.getInstance();
      var4.execute(() -> {
         if (var4.gui != null) {
            MutableComponent var4x = Component.literal("[DuelsEnjoyer] ").withStyle(ChatFormatting.WHITE);
            if (var0 != null) {
               var4x.append(Component.literal("[" + var0 + "] ").withStyle(ChatFormatting.DARK_GRAY));
            }

            var4x.append(Component.literal(var1).withStyle(var2));
            var4.gui.hud.getChat().addClientSystemMessage(var4x);
         }
      });
   }

   public static String a(String var0, Object... var1) {
      return var1 != null && var1.length != 0 ? String.format(var0, var1) : var0;
   }
}
