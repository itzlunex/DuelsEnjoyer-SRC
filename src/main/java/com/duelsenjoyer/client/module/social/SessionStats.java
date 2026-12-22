package com.duelsenjoyer.client.module.social;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class SessionStats extends com.duelsenjoyer.client.module.Module {
   private static final long f_m = 5000L;
   private static final int f_n = 9079446;
   private static final int f_o = 16119285;
   private static boolean f_p;
   private static volatile boolean f_q;
   private final com.duelsenjoyer.client.setting.SettingGroup f_r = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_r
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("players-only").description("Only counts fights against players, not mobs.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_r
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("summary-after-leave")
            .description("After a disconnect, shows the last session's summary when you join again.")
            .defaultValue(true)
            .build()
      );
   private long f_u;
   private int f_v;
   private int f_w;
   private int f_x;
   private int f_y;
   private int f_z;
   private float f_A;
   private boolean f_B;
   private final Map<Integer, Long> f_C = new HashMap<>();
   private final Map<Integer, Float> f_D = new HashMap<>();
   private MutableComponent f_E;

   public SessionStats() {
      super(com.duelsenjoyer.client.module.Category.MISC, "session-stats", "Tracks kills, deaths, pops and damage this session. Summary in chat when turned off.");
      this.chatFeedback = false;
      if (!f_p) {
         f_p = true;
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> f_q = true);
      }
   }

   @Override
   public void onActivate() {
      f_q = false;
      if (this.f_E != null) {
         ChatSoundHelper.a(this.title, ChatSoundHelper.a(com.duelsenjoyer.client.Lang.a("Last session:") + " ", 9079446).append(this.f_E));
         this.f_E = null;
      }

      this.a();
   }

   @Override
   public void onDeactivate() {
      MutableComponent var1 = this.b();
      if (f_q) {
         this.f_E = this.f_t.get() ? var1 : null;
      } else {
         ChatSoundHelper.a(this.title, var1);
      }

      this.f_C.clear();
      this.f_D.clear();
   }

   private void a() {
      this.f_u = System.currentTimeMillis();
      this.f_v = 0;
      this.f_w = 0;
      this.f_x = 0;
      this.f_y = 0;
      this.f_z = 0;
      this.f_A = 0.0F;
      this.f_B = false;
      this.f_C.clear();
      this.f_D.clear();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      Entity var2 = var1.f_a;
      if (var2 instanceof LivingEntity var3 && var2 != this.mc.player) {
         if (!this.f_s.get() || var2 instanceof Player) {
            this.f_z++;
            this.f_C.put(var2.getId(), System.currentTimeMillis());
            this.f_D.putIfAbsent(var2.getId(), var3.getHealth() + var3.getAbsorptionAmount());
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundEntityEventPacket var2) {
         byte var4 = var2.getEventId();
         if (var4 == 35 || var4 == 3) {
            this.mc.execute(() -> {
               ClientLevel var3 = this.mc.level;
               if (var3 != null && this.isActive()) {
                  Entity var4x = var2.getEntity(var3);
                  if (var4x != null) {
                     if (var4x == this.mc.player) {
                        if (var4 == 35) {
                           this.f_y++;
                        }
                     } else if (this.a(var4x.getId())) {
                        if (var4 == 35) {
                           this.f_x++;
                        } else {
                           this.f_v++;
                           this.f_C.remove(var4x.getId());
                           this.f_D.remove(var4x.getId());
                        }
                     }
                  }
               }
            });
         }
      }
   }

   private boolean a(int var1) {
      Long var2 = this.f_C.get(var1);
      return var2 != null && System.currentTimeMillis() - var2 <= 5000L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null) {
         boolean var4 = var2.isDeadOrDying() || var2.getHealth() <= 0.0F;
         if (var4 && !this.f_B) {
            this.f_w++;
         }

         this.f_B = var4;
         if (!this.f_C.isEmpty()) {
            long var5 = System.currentTimeMillis();
            Iterator var7 = this.f_C.entrySet().iterator();

            while (var7.hasNext()) {
               Entry var8 = (Entry)var7.next();
               int var9 = (Integer)var8.getKey();
               if (var5 - (Long)var8.getValue() <= 5000L && var3.getEntity(var9) instanceof LivingEntity var11) {
                  float var12 = var11.getHealth() + var11.getAbsorptionAmount();
                  Float var13 = this.f_D.put(var9, var12);
                  if (var13 != null && var12 < var13) {
                     this.f_A = this.f_A + (var13 - var12);
                  }
               } else {
                  var7.remove();
                  this.f_D.remove(var9);
               }
            }
         }
      }
   }

   private MutableComponent b() {
      long var1 = System.currentTimeMillis() - this.f_u;
      String var3 = this.f_w == 0 ? Integer.toString(this.f_v) : String.format("%.2f", (double)this.f_v / this.f_w);
      MutableComponent var4 = Component.empty();
      this.a(var4, com.duelsenjoyer.client.Lang.a("Time"), ChatSoundHelper.a(var1), false);
      this.a(var4, com.duelsenjoyer.client.Lang.a("Kills"), Integer.toString(this.f_v), true);
      this.a(var4, com.duelsenjoyer.client.Lang.a("Deaths"), Integer.toString(this.f_w), true);
      this.a(var4, com.duelsenjoyer.client.Lang.a("K/D"), var3, true);
      this.a(var4, com.duelsenjoyer.client.Lang.a("Pops caused"), Integer.toString(this.f_x), true);
      this.a(var4, com.duelsenjoyer.client.Lang.a("Own pops"), Integer.toString(this.f_y), true);
      this.a(var4, com.duelsenjoyer.client.Lang.a("Hits"), Integer.toString(this.f_z), true);
      this.a(var4, com.duelsenjoyer.client.Lang.a("Damage"), "≈" + String.format("%.1f", this.f_A / 2.0F) + " ❤", true);
      return var4;
   }

   private void a(MutableComponent var1, String var2, String var3, boolean var4) {
      if (var4) {
         var1.append(ChatSoundHelper.a("  ·  ", 5592415));
      }

      var1.append(ChatSoundHelper.a(var2 + " ", 9079446)).append(ChatSoundHelper.a(var3, 16119285));
   }
}
