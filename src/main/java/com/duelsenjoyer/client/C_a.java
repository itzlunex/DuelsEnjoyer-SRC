package com.duelsenjoyer.client;

import com.duelsenjoyer.client.b.C_k;
import com.duelsenjoyer.client.g.C_h;
import com.duelsenjoyer.client.g.C_o;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class C_a {
   public static final String f_a = ".";

   private C_a() {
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
               var4.execute(() -> var4.gui.setScreen(com.duelsenjoyer.client.c.C_b.a() ? new com.duelsenjoyer.client.b.C_e() : new C_k((Screen)null)));
               break;
            default:
               C_h.c("Unknown command. Commands: .gui, .friend add/del <name>, .friends, .t <module>");
         }

         return true;
      } else {
         return false;
      }
   }

   private static void a(String[] var0) {
      if (var0.length < 3) {
         C_h.c("Usage: .friend add <name>  /  .friend del <name>");
      } else {
         String var1 = var0[2];
         switch (var0[1].toLowerCase(Locale.ROOT)) {
            case "add":
               if (C_o.a().b(var1)) {
                  C_h.a("Added " + var1 + " to friends.");
               } else {
                  C_h.b(var1 + " is already a friend.");
               }
               break;
            case "del":
            case "remove":
            case "rem":
               if (C_o.a().c(var1)) {
                  C_h.a("Removed " + var1 + " from friends.");
               } else {
                  C_h.b(var1 + " is not a friend.");
               }
               break;
            default:
               C_h.c("Usage: .friend add <name>  /  .friend del <name>");
         }

         C_b.b();
      }
   }

   private static void a() {
      if (C_o.a().f_a.get().isEmpty()) {
         C_h.a("No friends yet. Add one with .friend add <name>");
      } else {
         C_h.a("Friends: " + String.join(", ", C_o.a().f_a.get()));
      }
   }

   private static void b(String[] var0) {
      if (var0.length < 2) {
         C_h.c("Usage: .t <module>");
      } else {
         com.duelsenjoyer.client.d.C_b var1 = com.duelsenjoyer.client.d.C_c.a().a(var0[1]);
         if (var1 == null) {
            C_h.c("No module called " + var0[1] + ".");
         } else {
            var1.k();
            C_h.a(C_e.a(var1.i() ? "Toggled %s on." : "Toggled %s off.", var1.f_d));
         }
      }
   }
}
