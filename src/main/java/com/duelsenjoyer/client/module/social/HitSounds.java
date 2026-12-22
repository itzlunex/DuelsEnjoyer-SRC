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
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_n
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("players-only").d("Only reacts to players, not mobs.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p = this.f_n
      .a(new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("volume").d("Volume of all hit sounds.").a(Double.valueOf(0.8)).a(0.0, 1.0).b(0.0, 1.0).a(2).c());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q = this.f_n
      .a(new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("pitch").d("Base pitch (1 = normal).").a(Double.valueOf(1.0)).a(0.5, 2.0).b(0.5, 2.0).a(2).c());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_n
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("pitch-variation").d("Slightly varies the pitch so fast hits do not sound robotic.").a(true).a());
   private final com.duelsenjoyer.client.setting.SettingGroup f_s = this.f_f.a("Events");
   private final com.duelsenjoyer.client.setting.Setting<ClassH> f_t = this.f_s
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("hit"))
                  .d("Sound when you hit. Client uses the menu sound pack. None = off."))
               .a(ClassH.Client))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<ClassH> f_u = this.f_s
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("totem-pop"))
                  .d("Sound when someone you hit pops a totem."))
               .a(ClassH.Amethyst))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<ClassH> f_v = this.f_s
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("kill"))
                  .d("Sound when someone you hit dies."))
               .a(ClassH.Levelup))
            .a()
      );
   private final Map<Integer, Long> f_w = new HashMap<>();

   public HitSounds() {
      super(com.duelsenjoyer.client.module.Category.f_g, "hit-sounds", "Plays a satisfying sound when you hit a player, pop a totem or get a kill.");
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_w.clear();
   }

   @Override
   public void h() {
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
            this.f_a.execute(() -> {
               ClientLevel var3 = this.f_a.level;
               if (var3 != null && this.i()) {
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
      if (var1 != null && var1 != this.f_a.player) {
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
