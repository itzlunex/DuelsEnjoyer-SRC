package com.duelsenjoyer.client.module.utility;

import com.google.gson.JsonObject;
import net.minecraft.util.Util;

public final class DuelsGui extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 229;
   private static final long f_n = 400L;
   private long f_o;

   public DuelsGui() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER, "duels-gui", "The key that opens this menu. Default: Right Shift. Pressing Right Shift twice always opens it too."
      );
      this.a();
      this.chatFeedback = false;
      this.runInMainMenu = true;
   }

   public void a() {
      if (!this.keybind.d()) {
         this.keybind.a(true, 229, 0);
      }
   }

   public boolean a(boolean var1, int var2) {
      if (var1 && var2 == 229 && !this.keybind.a(true, 229)) {
         long var3 = Util.getMillis();
         boolean var5 = this.f_o != 0L && var3 - this.f_o <= 400L;
         this.f_o = var5 ? 0L : var3;
         return var5;
      } else {
         this.f_o = 0L;
         return false;
      }
   }

   @Override
   public void fromJson(JsonObject var1, boolean var2) {
      if (!var2) {
         try {
            super.fromJson(var1, false);
         } finally {
            this.a();
         }
      }
   }

   @Override
   public void onActivate() {
      try {
         this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.ClickGuiScreen());
      } finally {
         this.toggle();
      }
   }
}
