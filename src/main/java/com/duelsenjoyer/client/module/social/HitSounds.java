package com.duelsenjoyer.client.module.social;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class HitSounds extends com.duelsenjoyer.client.module.Module {
   private static final long f_m = 4000L;
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("players-only").description("Only reacts to players, not mobs.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p = this.f_n
      .add(new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("volume").description("Volume of all hit sounds.").defaultValue(Double.valueOf(0.8)).range(0.0, 1.0).sliderRange(0.0, 1.0).decimalPlaces(2).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q = this.f_n
      .add(new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("pitch").description("Base pitch (1 = normal).").defaultValue(Double.valueOf(1.0)).range(0.5, 2.0).sliderRange(0.5, 2.0).decimalPlaces(2).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pitch-variation").description("Slightly varies the pitch so fast hits do not sound robotic.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_s = this.settings.createGroup("Events");
   private final com.duelsenjoyer.client.setting.Setting<MentionSound> f_t = this.f_s
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("hit"))
                  .description("Sound when you hit. Client uses the menu sound pack. None = off."))
               .defaultValue(MentionSound.Client))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<MentionSound> f_u = this.f_s
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("totem-pop"))
                  .description("Sound when someone you hit pops a totem."))
               .defaultValue(MentionSound.Amethyst))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<MentionSound> f_v = this.f_s
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("kill"))
                  .description("Sound when someone you hit dies."))
               .defaultValue(MentionSound.Levelup))
            .build()
      );
   private final Map<Integer, Long> f_w = new HashMap<>();

   public HitSounds() {
      super(com.duelsenjoyer.client.module.Category.MISC, "hit-sounds", "Plays a satisfying sound when you hit a player, pop a totem or get a kill.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_w.clear();
   }

   @Override
   public void onDeactivate() {
      this.f_w.clear();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      if (this.a(var1.f_a)) {
         long var2 = System.currentTimeMillis();
         if (this.f_w.size() > 32) {
            this.f_w.values().removeIf(var2x -> var2 - var2x > 4000L);
         }

         this.f_w.put(var1.f_a.getId(), var2);
         this.f_t.get().play("click", this.a(1.0F), this.f_p.get().floatValue());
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
                  if (var4x != null && System.currentTimeMillis() - this.f_w.getOrDefault(var4x.getId(), 0L) <= 4000L) {
                     if (var4 == 35) {
                        this.f_u.get().play("tab", this.a(1.1F), this.f_p.get().floatValue());
                     } else {
                        this.f_v.get().play("on", this.a(1.0F), this.f_p.get().floatValue());
                        this.f_w.remove(var4x.getId());
                     }
                  }
               }
            });
         }
      }
   }

   private boolean a(Entity var1) {
      if (var1 != null && var1 != this.mc.player) {
         return this.f_o.get() ? var1 instanceof Player : var1 instanceof LivingEntity;
      } else {
         return false;
      }
   }

   private float a(float var1) {
      float var2 = this.f_q.get().floatValue() * var1;
      if (this.f_r.get()) {
         var2 *= 1.0F + (ThreadLocalRandom.current().nextFloat() - 0.5F) * 0.08F;
      }

      return var2;
   }
}
