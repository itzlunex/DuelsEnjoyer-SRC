package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.module.social.NotificationToastRenderer;
import com.duelsenjoyer.client.setting.StringSetting;
import com.duelsenjoyer.client.util.Render2DUtil;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public final class AutoRtp extends com.duelsenjoyer.client.module.Module {
   private static final long f_m = 30000L;
   private static final double f_n = 48.0;
   private static final long f_o = 15000L;
   private final com.duelsenjoyer.client.setting.Setting<String> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x;
   private AutoRtp.I_a f_y = AutoRtp.I_a.SEND;
   private int f_z;
   private long f_A;
   private long f_B;
   private long f_C;
   private double f_D;
   private double f_E;
   private ClientLevel f_F;
   private float f_G = -1.0F;

   public AutoRtp() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "auto-rtp",
         "Auto RTP",
         "Types /rtp for you again and again. After every teleport it waits until the area is loaded and looks around for a few seconds. It stops by itself as soon as it finds something you picked below, for example player traces."
      );
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Stop when");
      this.f_p = var1.add(new StringSetting.Builder().name("command").title("Command").description("The command that teleports you, without the slash. Usually rtp.").defaultValue("rtp").build());
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("delay")
            .title("Wait between teleports (s)")
            .description("Seconds between two commands. Set it to the server's cooldown, otherwise the server says \"please wait\".")
            .defaultValue(Integer.valueOf(12))
            .range(3, 300)
            .sliderRange(3, 60)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("look-time")
            .title("Look time (s)")
            .description("After the area is loaded, look this many seconds before the next teleport.")
            .defaultValue(Integer.valueOf(5))
            .range(1, 60)
            .sliderRange(1, 30)
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stop-on-activity")
            .title("Player Bypass finds something")
            .description("Stops when Player Bypass finds a player or fresh traces. Turns Player Bypass on if it is off.")
            .defaultValue(true)
            .build()
      );
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("stop-on-hole").title("Hole found").description("Stops when HoleESP+ finds a hole. It must be on.").defaultValue(false).build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("stop-on-player").title("Player nearby").description("Stops when another player is in your render distance.").defaultValue(true).build()
      );
      this.f_v = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("stop-on-damage").title("I take damage").description("Stops as soon as you lose health.").defaultValue(true).build());
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stop-on-low-health")
            .title("Low health")
            .description("Stops when your health is at or below the value below.")
            .defaultValue(true)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("low-health")
            .title("Low health (HP)")
            .description("20 HP = full health, 10 HP = 5 hearts.")
            .defaultValue(Integer.valueOf(10))
            .range(1, 19)
            .sliderRange(1, 19)
            .visible(() -> this.f_w.get())
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.f_y = AutoRtp.I_a.SEND;
      this.f_z = 0;
      this.f_A = 0L;
      this.f_B = System.currentTimeMillis();
      this.f_G = -1.0F;
      this.a();
   }

   private void a() {
      com.duelsenjoyer.client.module.ModuleManager var1 = com.duelsenjoyer.client.module.ModuleManager.a();
      if (this.f_s.get()) {
         PlayerBypass var2 = var1.a(PlayerBypass.class);
         if (var2 != null && !var2.isActive()) {
            var2.enable();
            NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a("Auto RTP"), com.duelsenjoyer.client.Lang.a("Player Bypass turned on"), com.duelsenjoyer.client.theme.ThemeManager.k());
         }
      }

      if (this.f_t.get() && !a(var1.a(HoleEsp.class))) {
         NotificationToastRenderer.a(
            com.duelsenjoyer.client.Lang.a("Auto RTP"),
            com.duelsenjoyer.client.Lang.a("Turn on %s, otherwise it cannot stop for it", com.duelsenjoyer.client.Lang.a("HoleESP+")),
            com.duelsenjoyer.client.theme.ThemeManager.k()
         );
      }
   }

   private static boolean a(com.duelsenjoyer.client.module.Module var0) {
      return var0 != null && var0.isActive();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null && this.mc.getConnection() != null) {
         long var4 = System.currentTimeMillis();
         String var6 = this.b(var2, var3);
         if (var6 != null) {
            this.a(var6);
         } else {
            switch (this.f_y) {
               case SEND:
                  if (this.f_s.get() && !a(com.duelsenjoyer.client.module.ModuleManager.a().a(PlayerBypass.class))) {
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
                     this.a(com.duelsenjoyer.client.Lang.a("No command set"));
                     return;
                  }

                  var2.connection.sendCommand(var11);
                  this.f_A = var4;
                  this.f_D = var2.getX();
                  this.f_E = var2.getZ();
                  this.f_F = var3;
                  this.f_y = AutoRtp.I_a.TELEPORT;
                  break;
               case TELEPORT:
                  double var7 = var2.getX() - this.f_D;
                  double var9 = var2.getZ() - this.f_E;
                  if (var3 != this.f_F || var7 * var7 + var9 * var9 > 2304.0) {
                     this.f_z++;
                     this.f_B = var4;
                     this.f_G = var2.getHealth();
                     this.f_y = AutoRtp.I_a.LOADING;
                  } else if (var4 - this.f_A > 30000L) {
                     this.f_y = AutoRtp.I_a.SEND;
                  }
                  break;
               case LOADING:
                  if (this.a(var2, var3) || var4 - this.f_B > 15000L) {
                     this.f_C = var4;
                     this.f_y = AutoRtp.I_a.LOOK;
                  }
                  break;
               case LOOK:
                  if (var4 - this.f_C >= this.f_r.get().intValue() * 1000L && var4 - this.f_A >= this.f_q.get().intValue() * 1000L) {
                     this.f_y = AutoRtp.I_a.SEND;
                  }
            }
         }
      }
   }

   private boolean a(Player var1, ClientLevel var2) {
      int var3 = Math.min(4, this.mc.options.getEffectiveRenderDistance());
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
         return com.duelsenjoyer.client.Lang.a("You took damage");
      }

      this.f_G = var3;
      if (this.f_w.get() && var3 > 0.0F && var3 <= this.f_x.get().intValue()) {
         return com.duelsenjoyer.client.Lang.a("Low health");
      }

      if (this.f_z != 0 && this.f_y != AutoRtp.I_a.TELEPORT) {
         if (this.f_u.get()) {
            for (Player var5 : var2.players()) {
               if (var5 != var1 && !var5.isSpectator() && !PlayerBypass.a(var5)) {
                  return com.duelsenjoyer.client.Lang.a("Player nearby: %s", var5.getName().getString());
               }
            }
         }

         long var7 = this.f_B;
         if (this.f_s.get() && PlayerBypass.a(var7)) {
            String var6 = PlayerBypass.a();
            return com.duelsenjoyer.client.Lang.a("Player Bypass found something") + (var6.isEmpty() ? "" : ": " + var6);
         } else {
            return this.f_t.get() && HoleEsp.a(var7) ? com.duelsenjoyer.client.Lang.a("Hole found") : null;
         }
      } else {
         return null;
      }
   }

   private void a(String var1) {
      LocalPlayer var2 = this.mc.player;
      String var3 = var2 == null ? "" : " · " + var2.getBlockX() + " " + var2.getBlockY() + " " + var2.getBlockZ();
      NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a("Auto RTP stopped after #%d", this.f_z), var1 + var3, com.duelsenjoyer.client.theme.ThemeManager.k());
      com.duelsenjoyer.client.module.social.MentionSound.Client.play("on", 1.0F, 1.0F);
      this.disable();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null && !this.mc.gui.hud.isHidden()) {
         long var2 = System.currentTimeMillis();

         String var4 = switch (this.f_y) {
            case SEND, LOOK -> {
               long var5 = Math.max(0L, this.f_q.get().intValue() * 1000L - (var2 - this.f_A));
               if (this.f_y == AutoRtp.I_a.LOOK && var2 - this.f_C < this.f_r.get().intValue() * 1000L) {
                  var5 = Math.max(var5, this.f_r.get().intValue() * 1000L - (var2 - this.f_C));
               }

               yield com.duelsenjoyer.client.Lang.a("next in %ds", (var5 + 999L) / 1000L);
            }
            case TELEPORT -> com.duelsenjoyer.client.Lang.a("teleporting…");
            case LOADING -> com.duelsenjoyer.client.Lang.a("loading chunks…");
         };
         String var8 = com.duelsenjoyer.client.Lang.a("RTP #%d", this.f_z) + " – " + var4;
         float var6 = this.mc.getWindow().getGuiScaledWidth();
         float var7 = PlayerBypass.b() ? 22.0F : 8.0F;
         Render2DUtil.a(var1.f_a, var8, var6 / 2.0F, var7, 0.85F, -723976, com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000, 1.0F);
      }
   }

   private enum I_a {
      SEND,
      TELEPORT,
      LOADING,
      LOOK;
   }
}
