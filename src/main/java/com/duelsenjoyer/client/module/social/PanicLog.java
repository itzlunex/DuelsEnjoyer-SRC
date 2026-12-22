package com.duelsenjoyer.client.module.social;

import com.duelsenjoyer.client.module.combat.MaceHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

public final class PanicLog extends com.duelsenjoyer.client.module.Module {
   private static volatile boolean f_m;
   private static boolean f_n;
   private final com.duelsenjoyer.client.setting.SettingGroup f_o = this.settings.createGroup("Health");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_o
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("low-health").description("Disconnects when your health drops to the threshold or below.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("health")
            .description("Health threshold in half-hearts (20 = full health).")
            .defaultValue(Double.valueOf(6.0))
            .range(1.0, 19.0)
            .sliderRange(1.0, 19.0)
            .decimalPlaces(1)
            .visible(this.f_p::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_o
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("count-absorption").description("Counts golden absorption hearts as health.").defaultValue(true).visible(this.f_p::get).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_s = this.settings.createGroup("Players");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_s
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("player-nearby").description("Disconnects when a player who is not your friend comes close.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .description("Distance in blocks that counts as close.")
            .defaultValue(Double.valueOf(8.0))
            .range(1.0, 128.0)
            .sliderRange(2.0, 64.0)
            .decimalPlaces(0)
            .visible(this.f_t::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_v = this.settings.createGroup("Totems");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_v
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("no-totems")
            .description("Disconnects when your last totem is used up (only after you had at least one).")
            .defaultValue(false)
            .build()
      );
   private int f_x;
   private boolean f_y;
   private ClientLevel f_z;

   public PanicLog() {
      super(com.duelsenjoyer.client.module.Category.MISC, "panic-log", "Disconnects on low health, a nearby enemy or no totems left, then turns itself off.");
      this.chatFeedback = false;
      if (!f_n) {
         f_n = true;
         ClientPlayConnectionEvents.JOIN.register((Join)(var0, var1, var2) -> f_m = false);
      }
   }

   public static boolean a() {
      return f_m;
   }

   @Override
   public void onActivate() {
      this.f_x = 40;
      this.f_y = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && !this.mc.isLocalServer()) {
         if (this.mc.level != this.f_z) {
            this.f_z = this.mc.level;
            this.f_x = 40;
            this.f_y = false;
         }

         if (this.f_x > 0) {
            this.f_x--;
         } else if (!var2.isDeadOrDying() && !var2.isCreative() && !var2.isSpectator()) {
            if (this.f_p.get()) {
               float var3 = var2.getHealth() + (this.f_r.get() ? var2.getAbsorptionAmount() : 0.0F);
               if (var3 <= this.f_q.get()) {
                  this.a(com.duelsenjoyer.client.Lang.a("health %.1f (limit %.1f)", var3, this.f_q.get()));
                  return;
               }
            }

            if (this.f_t.get()) {
               double var7 = this.f_u.get() * this.f_u.get();

               for (AbstractClientPlayer var6 : this.mc.level.players()) {
                  if (var6 != var2
                     && !var6.isSpectator()
                     && !com.duelsenjoyer.client.util.FriendsManager.a().b(var6)
                     && !com.duelsenjoyer.client.module.utility.PlayerBypass.a(var6)
                     && var2.distanceToSqr(var6) <= var7) {
                     this.a(com.duelsenjoyer.client.Lang.a("%s came within %.0f blocks", var6.getName().getString(), Math.sqrt(var2.distanceToSqr(var6))));
                     return;
                  }
               }
            }

            if (this.f_w.get()) {
               int var8 = MaceHelper.b();
               if (var8 > 0) {
                  this.f_y = true;
               } else if (this.f_y) {
                  this.a(com.duelsenjoyer.client.Lang.a("no totems left"));
               }
            }
         }
      }
   }

   private void a(String var1) {
      ClientPacketListener var2 = this.mc.getConnection();
      if (var2 != null) {
         f_m = true;
         var2.getConnection().disconnect(Component.literal("[DuelsEnjoyer] " + com.duelsenjoyer.client.Lang.a("Panic Log") + ": " + var1));
         this.disable();
      }
   }
}
