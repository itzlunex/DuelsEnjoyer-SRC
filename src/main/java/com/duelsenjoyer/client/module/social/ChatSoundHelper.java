package com.duelsenjoyer.client.module.social;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

final class ChatSoundHelper {
   static final int f_a = -7697770;

   private ChatSoundHelper() {
   }

   static void a(SoundEvent var0, float var1, float var2) {
      if (var0 != null && !(var2 <= 0.0F)) {
         try {
            Minecraft var3 = Minecraft.getInstance();
            var3.getSoundManager().play(SimpleSoundInstance.forUI(var0, Math.max(0.5F, Math.min(2.0F, var1)), Math.min(1.0F, var2)));
         } catch (Throwable var4) {
         }
      }
   }

   static void a(String var0, float var1, float var2) {
      String var3 = com.duelsenjoyer.client.theme.ThemeManager.c().f_id;
      if (var3.isEmpty()) {
         var3 = "creamy";
      }

      a(SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("duelsenjoyer", "ui." + var3 + "_" + var0)), var1, var2);
   }

   static void b(String var0, float var1, float var2) {
      if (com.duelsenjoyer.client.theme.ThemeManager.f_w > 0) {
         a(var0, var1, var2 * com.duelsenjoyer.client.theme.ThemeManager.f_w / 100.0F);
      }
   }

   static MutableComponent a(String var0) {
      MutableComponent var1 = Component.literal("[DuelsEnjoyer] ").withStyle(ChatFormatting.WHITE);
      if (var0 != null) {
         var1.append(Component.literal("[" + var0 + "] ").withStyle(ChatFormatting.DARK_GRAY));
      }

      return var1;
   }

   static void a(String var0, Component var1) {
      if (ChatNotifications.a(ChatNotifications.I_a.Info)) {
         Minecraft var2 = Minecraft.getInstance();
         MutableComponent var3 = a(var0).append(var1);
         var2.execute(() -> {
            if (var2.gui != null) {
               var2.gui.hud.getChat().addClientSystemMessage(var3);
            }
         });
      }
   }

   static MutableComponent a(String var0, int var1) {
      return Component.literal(var0).withColor(var1 & 16777215);
   }

   static boolean b(String var0) {
      Minecraft var1 = Minecraft.getInstance();
      String var2 = var0 == null ? "" : var0.trim();
      ClientPacketListener var3 = var1.getConnection();
      if (!var2.isEmpty() && var3 != null) {
         if (var2.length() > 256) {
            var2 = var2.substring(0, Character.isHighSurrogate(var2.charAt(255)) ? 255 : 256);
         }

         if (var2.startsWith("/")) {
            if (var2.length() > 1) {
               var3.sendCommand(var2.substring(1));
            }
         } else {
            var3.sendChat(var2);
         }

         return true;
      } else {
         return false;
      }
   }

   static String a(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      long var4 = var2 / 3600L;
      long var6 = var2 % 3600L / 60L;
      long var8 = var2 % 60L;
      if (var4 > 0L) {
         return String.format("%dh %02dm", var4, var6);
      } else {
         return var6 > 0L ? String.format("%dm %02ds", var6, var8) : var8 + "s";
      }
   }
}
