package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.event.TickEvent;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;

public final class MovementKeyHelper {
   private MovementKeyHelper() {
   }

   static boolean a(KeyMapping var0) {
      Minecraft var1 = Minecraft.getInstance();
      Key var2 = KeyMappingHelper.getBoundKeyOf(var0);
      if (var2 != null && var2.getValue() != InputConstants.UNKNOWN.getValue()) {
         long var3 = var1.getWindow().handle();
         if (var2.getType() == Type.MOUSE) {
            return com.duelsenjoyer.client.util.EntityUtil.b(var2.getValue());
         } else {
            return var2.getType() == Type.KEYBOARD ? com.duelsenjoyer.client.util.EntityUtil.a(var2.getValue()) : false;
         }
      } else {
         return false;
      }
   }

   static boolean a(int var0) {
      return com.duelsenjoyer.client.util.EntityUtil.a(var0);
   }

   public static void b(KeyMapping var0) {
      com.duelsenjoyer.client.util.EntityUtil.a(var0, a(var0));
      if (Minecraft.getInstance().gui.screen() != null && com.duelsenjoyer.client.util.EntityUtil.a(var0)) {
         com.duelsenjoyer.client.event.EventBus.subscribe(new MovementKeyHelper.I_a(var0));
      }
   }

   public static boolean a(Screen var0) {
      if (var0 == null) {
         return false;
      }

      if (!(var0 instanceof ChatScreen)
         && !(var0 instanceof AbstractSignEditScreen)
         && !(var0 instanceof BookEditScreen)
         && !(var0 instanceof AnvilScreen)
         && !(var0 instanceof AbstractRecipeBookScreen var1 && var1.isInputCaptured())) {
         GuiEventListener var4 = var0.getFocused();
         if (!(var4 instanceof EditBox) && !(var4 instanceof MultiLineEditBox)) {
            for (GuiEventListener var3 : var0.children()) {
               if ((var3 instanceof EditBox || var3 instanceof MultiLineEditBox) && var3.isFocused()) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static final class I_a {
      private final KeyMapping f_a;

      I_a(KeyMapping var1) {
         this.f_a = var1;
      }

      @com.duelsenjoyer.client.event.EventHandler
      private void a(TickEvent.PreInventory var1) {
         if (Minecraft.getInstance().gui.screen() == null) {
            com.duelsenjoyer.client.event.EventBus.unsubscribe(this);
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_a, MovementKeyHelper.a(this.f_a));
         }
      }
   }
}
