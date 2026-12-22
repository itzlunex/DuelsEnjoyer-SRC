package com.duelsenjoyer.client;

import com.duelsenjoyer.client.gui.LicenseScreen;
import com.duelsenjoyer.client.util.ChatUtil;
import com.duelsenjoyer.client.util.FriendsManager;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class CommandManager {
   public static final String f_a = ".";

   private CommandManager() {
   }

   public static boolean a(String var0) {
      if (var0.length() >= 2 && var0.charAt(0) == '.' && Character.isLetter(var0.charAt(1))) {
         String[] var1 = var0.substring(".".length()).trim().split("\\s+");
         switch (var1[0].toLowerCase(Locale.ROOT)) {
            case "friend":
            case "f":
               a(var1);
               break;
            case "friends":
               a();
               break;
            case "t":
            case "toggle":
               b(var1);
               break;
            case "gui":
            case "menu":
               Minecraft var4 = Minecraft.getInstance();
               var4.execute(() -> var4.gui.setScreen(com.duelsenjoyer.client.license.LicenseManager.a() ? new com.duelsenjoyer.client.gui.ClickGuiScreen() : new LicenseScreen((Screen)null)));
               break;
            default:
               ChatUtil.c("Unknown command. Commands: .gui, .friend add/del <name>, .friends, .t <module>");
         }

         return true;
      } else {
         return false;
      }
   }

   private static void a(String[] var0) {
      if (var0.length < 3) {
         ChatUtil.c("Usage: .friend add <name>  /  .friend del <name>");
      } else {
         String var1 = var0[2];
         switch (var0[1].toLowerCase(Locale.ROOT)) {
            case "add":
               if (FriendsManager.a().b(var1)) {
                  ChatUtil.a("Added " + var1 + " to friends.");
               } else {
                  ChatUtil.b(var1 + " is already a friend.");
               }
               break;
            case "del":
            case "remove":
            case "rem":
               if (FriendsManager.a().c(var1)) {
                  ChatUtil.a("Removed " + var1 + " from friends.");
               } else {
                  ChatUtil.b(var1 + " is not a friend.");
               }
               break;
            default:
               ChatUtil.c("Usage: .friend add <name>  /  .friend del <name>");
         }

         ConfigManager.b();
      }
   }

   private static void a() {
      if (FriendsManager.a().f_a.get().isEmpty()) {
         ChatUtil.a("No friends yet. Add one with .friend add <name>");
      } else {
         ChatUtil.a("Friends: " + String.join(", ", FriendsManager.a().f_a.get()));
      }
   }

   private static void b(String[] var0) {
      if (var0.length < 2) {
         ChatUtil.c("Usage: .t <module>");
      } else {
         com.duelsenjoyer.client.module.Module var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(var0[1]);
         if (var1 == null) {
            ChatUtil.c("No module called " + var0[1] + ".");
         } else {
            var1.toggleWithSound();
            ChatUtil.a(Lang.a(var1.isActive() ? "Toggled %s on." : "Toggled %s off.", var1.title));
         }
      }
   }
}
