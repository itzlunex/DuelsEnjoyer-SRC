package com.duelsenjoyer.client.module.utility;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;

public final class Tabout extends com.duelsenjoyer.client.module.Module {
   private static Tabout f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final KeyMapping[] f_r = new KeyMapping[16];
   private int f_s;
   private boolean f_t;
   private boolean f_u;
   private boolean f_v;

   public Tabout() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "tabout",
         "Tabout",
         "Hotkey: frees your mouse cursor without opening a menu, so you can tab out while the game keeps running (no pause menu, modules keep working). Hotkey again or click into the game to come back."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("keep-held-keys")
            .title("Keep held keys")
            .description(
               "Keys you hold when you tab out (walk, sneak, jump, attack, use ...) stay held while you are tabbed out, even after you let go or switch windows."
            )
            .defaultValue(true)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hold-attack")
            .title("Hold attack")
            .description("Keeps the attack button held while tabbed out (keeps mining the block you look at).")
            .defaultValue(false)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hold-use")
            .title("Hold use")
            .description("Keeps the use button held while tabbed out (keeps eating, placing, using the item in your hand).")
            .defaultValue(false)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("background-fps")
            .title("FPS while unfocused")
            .description("Frame limit while the game window is not focused (saves your PC while you do other things). 0 = no limit.")
            .defaultValue(Integer.valueOf(30))
            .range(0, 240)
            .sliderRange(0, 120)
            .build()
      );
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.isActive();
   }

   public static int b() {
      return a() ? f_m.f_q.get() : 0;
   }

   public static boolean c() {
      return a() && f_m.mc.gui.screen() == null;
   }

   @Override
   public void onActivate() {
      this.f_s = 0;
      this.f_t = false;
      if (this.mc.player != null && this.mc.level != null && this.mc.gui.screen() == null && this.mc.player.tickCount >= 40) {
         if (this.f_n.get()) {
            Options var1 = this.mc.options;
            KeyMapping[] var2 = new KeyMapping[]{
               var1.keyUp, var1.keyDown, var1.keyLeft, var1.keyRight, var1.keyJump, var1.keyShift, var1.keySprint, var1.keyAttack, var1.keyUse
            };

            for (KeyMapping var6 : var2) {
               if (var6.isDown() && this.f_s < this.f_r.length) {
                  this.f_r[this.f_s++] = var6;
               }
            }
         }

         this.mc.mouseHandler.releaseMouse();
         this.f_t = !this.mc.mouseHandler.isMouseGrabbed();
      } else {
         this.toggle();
      }
   }

   @Override
   public void onDeactivate() {
      boolean var1 = this.f_s > 0 || this.f_u || this.f_v;

      for (int var2 = 0; var2 < this.f_s; var2++) {
         if (!com.duelsenjoyer.client.util.EntityUtil.a(this.f_r[var2])) {
            this.f_r[var2].setDown(false);
         }

         this.f_r[var2] = null;
      }

      this.f_s = 0;
      if (var1) {
         if (this.f_u) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyAttack, false);
         }

         if (this.f_v) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, false);
         }

         this.f_u = this.f_v = false;
         KeyMapping.setAll();
      }

      if (this.mc.player != null && this.mc.gui.screen() == null && this.mc.isWindowActive()) {
         this.mc.mouseHandler.grabMouse();
      }

      this.f_t = false;
      if (this.isActive()) {
         this.toggle();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      if (this.mc.player == null || this.mc.level == null) {
         this.toggle();
      } else if (this.mc.gui.screen() == null) {
         if (this.mc.mouseHandler.isMouseGrabbed()) {
            if (this.f_t) {
               this.toggle();
               this.onConfigLoaded();
               return;
            }

            this.mc.mouseHandler.releaseMouse();
            this.f_t = !this.mc.mouseHandler.isMouseGrabbed();
         }

         for (int var2 = 0; var2 < this.f_s; var2++) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_r[var2], true);
         }

         if (this.f_o.get() || this.f_u) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyAttack, this.f_u = this.f_o.get());
         }

         if (this.f_p.get() || this.f_v) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, this.f_v = this.f_p.get());
         }
      }
   }
}
