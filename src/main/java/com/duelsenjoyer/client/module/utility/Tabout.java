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
         com.duelsenjoyer.client.module.Category.f_a,
         "tabout",
         "Tabout",
         "Hotkey: frees your mouse cursor without opening a menu, so you can tab out while the game keeps running (no pause menu, modules keep working). Hotkey again or click into the game to come back."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("keep-held-keys")
            .c("Keep held keys")
            .d(
               "Keys you hold when you tab out (walk, sneak, jump, attack, use ...) stay held while you are tabbed out, even after you let go or switch windows."
            )
            .a(true)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hold-attack")
            .c("Hold attack")
            .d("Keeps the attack button held while tabbed out (keeps mining the block you look at).")
            .a(false)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hold-use")
            .c("Hold use")
            .d("Keeps the use button held while tabbed out (keeps eating, placing, using the item in your hand).")
            .a(false)
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("background-fps")
            .c("FPS while unfocused")
            .d("Frame limit while the game window is not focused (saves your PC while you do other things). 0 = no limit.")
            .a(Integer.valueOf(30))
            .a(0, 240)
            .b(0, 120)
            .a()
      );
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.i();
   }

   public static int b() {
      return a() ? f_m.f_q.get() : 0;
   }

   public static boolean c() {
      return a() && f_m.f_a.gui.screen() == null;
   }

   @Override
   public void g() {
      this.f_s = 0;
      this.f_t = false;
      if (this.f_a.player != null && this.f_a.level != null && this.f_a.gui.screen() == null && this.f_a.player.tickCount >= 40) {
         if (this.f_n.get()) {
            Options var1 = this.f_a.options;
            KeyMapping[] var2 = new KeyMapping[]{
               var1.keyUp, var1.keyDown, var1.keyLeft, var1.keyRight, var1.keyJump, var1.keyShift, var1.keySprint, var1.keyAttack, var1.keyUse
            };

            for (KeyMapping var6 : var2) {
               if (var6.isDown() && this.f_s < this.f_r.length) {
                  this.f_r[this.f_s++] = var6;
               }
            }
         }

         this.f_a.mouseHandler.releaseMouse();
         this.f_t = !this.f_a.mouseHandler.isMouseGrabbed();
      } else {
         this.j();
      }
   }

   @Override
   public void h() {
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
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyAttack, false);
         }

         if (this.f_v) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyUse, false);
         }

         this.f_u = this.f_v = false;
         KeyMapping.setAll();
      }

      if (this.f_a.player != null && this.f_a.gui.screen() == null && this.f_a.isWindowActive()) {
         this.f_a.mouseHandler.grabMouse();
      }

      this.f_t = false;
      if (this.i()) {
         this.j();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      if (this.f_a.player == null || this.f_a.level == null) {
         this.j();
      } else if (this.f_a.gui.screen() == null) {
         if (this.f_a.mouseHandler.isMouseGrabbed()) {
            if (this.f_t) {
               this.j();
               this.q();
               return;
            }

            this.f_a.mouseHandler.releaseMouse();
            this.f_t = !this.f_a.mouseHandler.isMouseGrabbed();
         }

         for (int var2 = 0; var2 < this.f_s; var2++) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_r[var2], true);
         }

         if (this.f_o.get() || this.f_u) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyAttack, this.f_u = this.f_o.get());
         }

         if (this.f_p.get() || this.f_v) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyUse, this.f_v = this.f_p.get());
         }
      }
   }
}
