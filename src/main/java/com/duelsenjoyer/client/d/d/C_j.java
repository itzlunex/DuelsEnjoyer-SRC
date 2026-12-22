package com.duelsenjoyer.client.d.d;

import com.duelsenjoyer.client.e.C_o;
import com.duelsenjoyer.client.e.C_q;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.entity.player.Input;

public final class C_j extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final C_o<C_j.I_a> f_n = this.f_m
      .a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                        .b("mode"))
                     .d(
                        "Legit: holds the sneak key, so you really sneak (slow, safe at edges). Packet: only the server thinks you sneak; you keep full speed, but still stop at ledges (the server would set you back there)."
                     ))
                  .a(C_j.I_a.Legit))
               .a(var1 -> this.b()))
            .a()
      );
   private final C_o<Boolean> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("while-in-screens")
            .c("Keep In Menus")
            .d("Keeps sneaking while a menu or inventory is open.")
            .a(true)
            .a(() -> this.f_n.get() == C_j.I_a.Legit)
            .a()
      );
   private boolean f_p;
   private LocalPlayer f_q;
   private static C_j f_r;

   public C_j() {
      super(com.duelsenjoyer.client.d.C_a.f_d, "sneak", "Sneaks for you: really (Legit) or only for the server and other players (Packet).");
      this.f_j = false;
      f_r = this;
   }

   public static boolean a() {
      C_j var0 = f_r;
      return var0 != null && var0.i() && var0.f_n.get() == C_j.I_a.Packet;
   }

   @Override
   public void g() {
      this.f_q = this.f_a.player;
      this.b();
   }

   @Override
   public void h() {
      C_f.b(this.f_a.options.keyShift);
      this.a(false);
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      if (this.f_a.player != this.f_q) {
         this.f_q = this.f_a.player;
         if (this.f_a.player != null && this.f_n.get() == C_j.I_a.Packet) {
            this.a(true);
         }
      }

      if (this.f_a.player != null && this.f_n.get() == C_j.I_a.Legit) {
         if (this.f_a.gui.screen() == null || this.f_o.get()) {
            com.duelsenjoyer.client.g.C_j.a(this.f_a.options.keyShift, true);
         }
      }
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_k.I_b var1) {
      if (!this.f_p && this.f_n.get() == C_j.I_a.Packet && var1.f_a instanceof ServerboundPlayerInputPacket var2 && !var2.input().shift()) {
         var1.a();
         this.a(a(var2.input(), true));
      }
   }

   private void b() {
      if (this.i()) {
         if (this.f_n.get() == C_j.I_a.Packet) {
            C_f.b(this.f_a.options.keyShift);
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
