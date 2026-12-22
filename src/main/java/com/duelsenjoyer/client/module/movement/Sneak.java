package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.entity.player.Input;

public final class Sneak extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final Setting<Sneak.I_a> f_n = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mode"))
                     .description(
                        "Legit: holds the sneak key, so you really sneak (slow, safe at edges). Packet: only the server thinks you sneak; you keep full speed, but still stop at ledges (the server would set you back there)."
                     ))
                  .defaultValue(Sneak.I_a.Legit))
               .onChanged(var1 -> this.b()))
            .build()
      );
   private final Setting<Boolean> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("while-in-screens")
            .title("Keep In Menus")
            .description("Keeps sneaking while a menu or inventory is open.")
            .defaultValue(true)
            .visible(() -> this.f_n.get() == Sneak.I_a.Legit)
            .build()
      );
   private boolean f_p;
   private LocalPlayer f_q;
   private static Sneak f_r;

   public Sneak() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "sneak", "Sneaks for you: really (Legit) or only for the server and other players (Packet).");
      this.chatFeedback = false;
      f_r = this;
   }

   public static boolean a() {
      Sneak var0 = f_r;
      return var0 != null && var0.isActive() && var0.f_n.get() == Sneak.I_a.Packet;
   }

   @Override
   public void onActivate() {
      this.f_q = this.mc.player;
      this.b();
   }

   @Override
   public void onDeactivate() {
      MovementKeyHelper.b(this.mc.options.keyShift);
      this.a(false);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      if (this.mc.player != this.f_q) {
         this.f_q = this.mc.player;
         if (this.mc.player != null && this.f_n.get() == Sneak.I_a.Packet) {
            this.a(true);
         }
      }

      if (this.mc.player != null && this.f_n.get() == Sneak.I_a.Legit) {
         if (this.mc.gui.screen() == null || this.f_o.get()) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyShift, true);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (!this.f_p && this.f_n.get() == Sneak.I_a.Packet && var1.f_a instanceof ServerboundPlayerInputPacket var2 && !var2.input().shift()) {
         var1.cancel();
         this.a(a(var2.input(), true));
      }
   }

   private void b() {
      if (this.isActive()) {
         if (this.f_n.get() == Sneak.I_a.Packet) {
            MovementKeyHelper.b(this.mc.options.keyShift);
            this.a(true);
         } else {
            this.a(false);
         }
      }
   }

   private void a(boolean var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && var2.input != null && this.mc.getConnection() != null) {
         Input var3 = var2.input.keyPresses;
         this.a(var1 ? a(var3, true) : var3);
      }
   }

   private void a(Input var1) {
      if (this.mc.getConnection() != null) {
         this.f_p = true;

         try {
            this.mc.getConnection().send(new ServerboundPlayerInputPacket(var1));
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
