package com.duelsenjoyer.client.d.b;

import com.duelsenjoyer.client.d.c.C_v;
import com.duelsenjoyer.client.e.C_t;
import com.duelsenjoyer.client.g.C_ae;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public final class C_g extends com.duelsenjoyer.client.d.C_b {
   private static final long f_m = 30000L;
   private static final double f_n = 48.0;
   private static final long f_o = 15000L;
   private final com.duelsenjoyer.client.e.C_o<String> f_p;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_q;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_r;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_s;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_t;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_u;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_v;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_w;
   private final com.duelsenjoyer.client.e.C_o<Integer> f_x;
   private C_g.I_a f_y = C_g.I_a.SEND;
   private int f_z;
   private long f_A;
   private long f_B;
   private long f_C;
   private double f_D;
   private double f_E;
   private ClientLevel f_F;
   private float f_G = -1.0F;

   public C_g() {
      super(
         com.duelsenjoyer.client.d.C_a.f_a,
         "auto-rtp",
         "Auto RTP",
         "Types /rtp for you again and again. After every teleport it waits until the area is loaded and looks around for a few seconds. It stops by itself as soon as it finds something you picked below, for example player traces."
      );
      this.f_j = false;
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      com.duelsenjoyer.client.e.C_q var2 = this.f_f.a("Stop when");
      this.f_p = var1.a(new C_t.I_a().b("command").c("Command").d("The command that teleports you, without the slash. Usually rtp.").a("rtp").c());
      this.f_q = var1.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("delay")
            .c("Wait between teleports (s)")
            .d("Seconds between two commands. Set it to the server's cooldown, otherwise the server says \"please wait\".")
            .a(Integer.valueOf(12))
            .a(3, 300)
            .b(3, 60)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("look-time")
            .c("Look time (s)")
            .d("After the area is loaded, look this many seconds before the next teleport.")
            .a(Integer.valueOf(5))
            .a(1, 60)
            .b(1, 30)
            .a()
      );
      this.f_s = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("stop-on-activity")
            .c("Player Bypass finds something")
            .d("Stops when Player Bypass finds a player or fresh traces. Turns Player Bypass on if it is off.")
            .a(true)
            .a()
      );
      this.f_t = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("stop-on-hole").c("Hole found").d("Stops when HoleESP+ finds a hole. It must be on.").a(false).a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a().b("stop-on-player").c("Player nearby").d("Stops when another player is in your render distance.").a(true).a()
      );
      this.f_v = var2.a(new com.duelsenjoyer.client.e.C_c.I_a().b("stop-on-damage").c("I take damage").d("Stops as soon as you lose health.").a(true).a());
      this.f_w = var2.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("stop-on-low-health")
            .c("Low health")
            .d("Stops when your health is at or below the value below.")
            .a(true)
            .a()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("low-health")
            .c("Low health (HP)")
            .d("20 HP = full health, 10 HP = 5 hearts.")
            .a(Integer.valueOf(10))
            .a(1, 19)
            .b(1, 19)
            .a(() -> this.f_w.get())
            .a()
      );
   }

   @Override
   public void g() {
      this.f_y = C_g.I_a.SEND;
      this.f_z = 0;
      this.f_A = 0L;
      this.f_B = System.currentTimeMillis();
      this.f_G = -1.0F;
      this.a();
   }

   private void a() {
      com.duelsenjoyer.client.d.C_c var1 = com.duelsenjoyer.client.d.C_c.a();
      if (this.f_s.get()) {
         C_m var2 = var1.a(C_m.class);
         if (var2 != null && !var2.i()) {
            var2.l();
            C_v.a(com.duelsenjoyer.client.C_e.a("Auto RTP"), com.duelsenjoyer.client.C_e.a("Player Bypass turned on"), com.duelsenjoyer.client.f.C_a.k());
         }
      }

      if (this.f_t.get() && !a(var1.a(C_j.class))) {
         C_v.a(
            com.duelsenjoyer.client.C_e.a("Auto RTP"),
            com.duelsenjoyer.client.C_e.a("Turn on %s, otherwise it cannot stop for it", com.duelsenjoyer.client.C_e.a("HoleESP+")),
            com.duelsenjoyer.client.f.C_a.k()
         );
      }
   }

   private static boolean a(com.duelsenjoyer.client.d.C_b var0) {
      return var0 != null && var0.i();
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_c var1) {
      LocalPlayer var2 = this.f_a.player;
      ClientLevel var3 = this.f_a.level;
      if (var2 != null && var3 != null && this.f_a.getConnection() != null) {
         long var4 = System.currentTimeMillis();
         String var6 = this.b(var2, var3);
         if (var6 != null) {
            this.a(var6);
         } else {
            switch (this.f_y) {
               case SEND:
                  if (this.f_s.get() && !a(com.duelsenjoyer.client.d.C_c.a().a(C_m.class))) {
                     this.a();
                  }

                  if (var4 - this.f_A < this.f_q.get().intValue() * 1000L) {
                     return;
                  }

                  String var11 = this.f_p.get().trim();

                  while (var11.startsWith("/")) {
                     var11 = var11.substring(1);
                  }

                  if (var11.isEmpty()) {
                     this.a(com.duelsenjoyer.client.C_e.a("No command set"));
                     return;
                  }

                  var2.connection.sendCommand(var11);
                  this.f_A = var4;
                  this.f_D = var2.getX();
                  this.f_E = var2.getZ();
                  this.f_F = var3;
                  this.f_y = C_g.I_a.TELEPORT;
                  break;
               case TELEPORT:
                  double var7 = var2.getX() - this.f_D;
                  double var9 = var2.getZ() - this.f_E;
                  if (var3 != this.f_F || var7 * var7 + var9 * var9 > 2304.0) {
                     this.f_z++;
                     this.f_B = var4;
                     this.f_G = var2.getHealth();
                     this.f_y = C_g.I_a.LOADING;
                  } else if (var4 - this.f_A > 30000L) {
                     this.f_y = C_g.I_a.SEND;
                  }
                  break;
               case LOADING:
                  if (this.a(var2, var3) || var4 - this.f_B > 15000L) {
                     this.f_C = var4;
                     this.f_y = C_g.I_a.LOOK;
                  }
                  break;
               case LOOK:
                  if (var4 - this.f_C >= this.f_r.get().intValue() * 1000L && var4 - this.f_A >= this.f_q.get().intValue() * 1000L) {
                     this.f_y = C_g.I_a.SEND;
                  }
            }
         }
      }
   }

   private boolean a(Player var1, ClientLevel var2) {
      int var3 = Math.min(4, this.f_a.options.getEffectiveRenderDistance());
      int var4 = var1.getBlockX() >> 4;
      int var5 = var1.getBlockZ() >> 4;

      for (int var6 = -var3; var6 <= var3; var6++) {
         for (int var7 = -var3; var7 <= var3; var7++) {
            if (!var2.getChunkSource().hasChunk(var4 + var6, var5 + var7)) {
               return false;
            }
         }
      }

      return true;
   }

   private String b(Player var1, ClientLevel var2) {
      float var3 = var1.getHealth();
      if (this.f_v.get() && this.f_G >= 0.0F && var3 < this.f_G - 0.01F) {
         return com.duelsenjoyer.client.C_e.a("You took damage");
      }

      this.f_G = var3;
      if (this.f_w.get() && var3 > 0.0F && var3 <= this.f_x.get().intValue()) {
         return com.duelsenjoyer.client.C_e.a("Low health");
      }

      if (this.f_z != 0 && this.f_y != C_g.I_a.TELEPORT) {
         if (this.f_u.get()) {
            for (Player var5 : var2.players()) {
               if (var5 != var1 && !var5.isSpectator() && !C_m.a(var5)) {
                  return com.duelsenjoyer.client.C_e.a("Player nearby: %s", var5.getName().getString());
               }
            }
         }

         long var7 = this.f_B;
         if (this.f_s.get() && C_m.a(var7)) {
            String var6 = C_m.a();
            return com.duelsenjoyer.client.C_e.a("Player Bypass found something") + (var6.isEmpty() ? "" : ": " + var6);
         } else {
            return this.f_t.get() && C_j.a(var7) ? com.duelsenjoyer.client.C_e.a("Hole found") : null;
         }
      } else {
         return null;
      }
   }

   private void a(String var1) {
      LocalPlayer var2 = this.f_a.player;
      String var3 = var2 == null ? "" : " · " + var2.getBlockX() + " " + var2.getBlockY() + " " + var2.getBlockZ();
      C_v.a(com.duelsenjoyer.client.C_e.a("Auto RTP stopped after #%d", this.f_z), var1 + var3, com.duelsenjoyer.client.f.C_a.k());
      com.duelsenjoyer.client.d.c.C_h.Client.play("on", 1.0F, 1.0F);
      this.m();
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_m var1) {
      if (this.f_a.player != null && !this.f_a.gui.hud.isHidden()) {
         long var2 = System.currentTimeMillis();

         String var4 = switch (this.f_y) {
            case SEND, LOOK -> {
               long var5 = Math.max(0L, this.f_q.get().intValue() * 1000L - (var2 - this.f_A));
               if (this.f_y == C_g.I_a.LOOK && var2 - this.f_C < this.f_r.get().intValue() * 1000L) {
                  var5 = Math.max(var5, this.f_r.get().intValue() * 1000L - (var2 - this.f_C));
               }

               yield com.duelsenjoyer.client.C_e.a("next in %ds", (var5 + 999L) / 1000L);
            }
            case TELEPORT -> com.duelsenjoyer.client.C_e.a("teleporting…");
            case LOADING -> com.duelsenjoyer.client.C_e.a("loading chunks…");
         };
         String var8 = com.duelsenjoyer.client.C_e.a("RTP #%d", this.f_z) + " – " + var4;
         float var6 = this.f_a.getWindow().getGuiScaledWidth();
         float var7 = C_m.b() ? 22.0F : 8.0F;
         C_ae.a(var1.f_a, var8, var6 / 2.0F, var7, 0.85F, -723976, com.duelsenjoyer.client.f.C_a.k() | 0xFF000000, 1.0F);
      }
   }

   private enum I_a {
      SEND,
      TELEPORT,
      LOADING,
      LOOK;
   }
}
