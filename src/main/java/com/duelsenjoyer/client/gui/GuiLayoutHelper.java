package com.duelsenjoyer.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

public final class GuiLayoutHelper {
   private GuiLayoutHelper() {
   }

   public static void a(boolean var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1 != null) {
         if (!var1.isSameThread()) {
            var1.execute(() -> a(var0));
         } else {
            try {
               if (var1.getSoundManager() == null) {
                  return;
               }

               com.duelsenjoyer.client.theme.ThemeManager.I_f var2 = com.duelsenjoyer.client.theme.ThemeManager.c();
               if (var2 != null && !var2.f_id.isEmpty() && com.duelsenjoyer.client.theme.ThemeManager.f_w > 0) {
                  ClickGuiScreen.a(var2, var0 ? "on" : "off", var0 ? 1.06F : 0.94F, 1.35F);
               } else {
                  var1.getSoundManager().play(SimpleSoundInstance.forUI((SoundEvent)SoundEvents.NOTE_BLOCK_PLING.value(), var0 ? 1.6F : 1.05F, 0.55F));
               }
            } catch (Throwable var3) {
            }
         }
      }
   }
}
