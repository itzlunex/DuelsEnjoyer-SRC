package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.entity.player.Input;

public final class Sneak extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final Setting<Sneak.I_a> f_n = this.f_m
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("mode"))
                     .d(
                        "Legit: holds the sneak key, so you really sneak (slow, safe at edges). Packet: only the server thinks you sneak; you keep full speed, but still stop at ledges (the server would set you back there)."
                     ))
                  .a(Sneak.I_a.Legit))
               .a(var1 -> this.b()))
            .a()
      );
   private final Setting<Boolean> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("while-in-screens")
            .c("Keep In Menus")
            .d("Keeps sneaking while a menu or inventory is open.")
            .a(true)
            .a(() -> this.f_n.get() == Sneak.I_a.Legit)
            .a()
      );
   private boolean f_p;
   private LocalPlayer f_q;
   private static Sneak f_r;

   public Sneak() {
      super(com.duelsenjoyer.client.module.Category.f_d, "sneak", "Sneaks for you: really (Legit) or only for the server and other players (Packet).");
      this.f_j = false;
      f_r = this;
   }

   public static boolean a() {
      Sneak var0 = f_r;
      return var0 != null && var0.i() && var0.f_n.get() == Sneak.I_a.Packet;
   }

   @Override
   public void g() {
      this.f_q = this.f_a.player;
      this.b();
   }

   @Override
   public void h() {
      ClassF.b(this.f_a.options.keyShift);
      this.a(false);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      if (this.f_a.player != this.f_q) {
         this.f_q = this.f_a.player;
         if (this.f_a.player != null && this.f_n.get() == Sneak.I_a.Packet) {
            this.a(true);
         }
      }

      if (this.f_a.player != null && this.f_n.get() == Sneak.I_a.Legit) {
         if (this.f_a.gui.screen() == null || this.f_o.get()) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.f_a.options.keyShift, true);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (!this.f_p && this.f_n.get() == Sneak.I_a.Packet && var1.f_a instanceof ServerboundPlayerInputPacket var2 && !var2.input().shift()) {
         var1.a();
         this.a(a(var2.input(), true));
      }
   }

   private void b() {
      if (this.i()) {
         if (this.f_n.get() == Sneak.I_a.Packet) {
            ClassF.b(this.f_a.options.keyShift);
            this.a(true);
         } else {
            this.a(false);
         }
      }
   }

   private void a(boolean var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && var2.input != null && this.f_a.getConnection() != null) {
         Input var3 = var2.input.keyPresses;
         this.a(var1 ? a(var3, true) : var3);
      }
   }

   private void a(Input var1) {
      if (this.f_a.getConnection() != null) {
         this.f_p = true;

         try {
            this.f_a.getConnection().send(new ServerboundPlayerInputPacket(var1));
         } finally {
            this.f_p = false;
         }
      }
   }

   private static Input a(Input var0, boolean var1) {
      return new Input(var0.forward(), var0.backward(), var0.left(), var0.right(), var0.jump(), var1, var0.sprint());
   }

   public enum I_a {
      Legit("Legit"),
      Packet("Packet");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
