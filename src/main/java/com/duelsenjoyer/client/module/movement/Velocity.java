package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.RangeSetting;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class Velocity extends com.duelsenjoyer.client.module.Module {
   private static Velocity f_m;
   private final SettingGroup f_n = this.settings.getDefaultGroup();
   private final SettingGroup f_o = this.settings.createGroup("Delay");
   private final SettingGroup f_p = this.settings.createGroup("Flush");
   private final SettingGroup f_q = this.settings.createGroup("Knockback");
   private final Setting<Velocity.I_b> f_r = this.f_n
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mode"))
                  .description(
                     "On Hit: when you take a hit, everything the server sends is held for the delay, then applied at once (late knockback). Always: every packet arrives this much later (constant fake ping). In Combat: like Always, but only shortly after you hit or got hit."
                  ))
               .defaultValue(Velocity.I_b.OnHit))
            .build()
      );
   private final Setting<Boolean> f_s = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("extend-on-rehit")
            .description("Another hit while already holding restarts the delay (up to the max hold time).")
            .defaultValue(false)
            .visible(() -> this.f_r.get() == Velocity.I_b.OnHit)
            .build()
      );
   private final Setting<Integer> f_t = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-hold")
            .description("Longest time in milliseconds a single hold may last when it gets extended by more hits.")
            .defaultValue(Integer.valueOf(800))
            .range(50, 3000)
            .sliderRange(100, 2000)
            .visible(() -> this.f_r.get() == Velocity.I_b.OnHit && this.f_s.get())
            .build()
      );
   private final Setting<Integer> f_u = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("combat-time")
            .description("Seconds after your last hit (given or taken) that still count as combat.")
            .defaultValue(Integer.valueOf(4))
            .range(1, 30)
            .sliderRange(1, 15)
            .visible(() -> this.f_r.get() == Velocity.I_b.InCombat)
            .build()
      );
   private final Setting<Boolean> f_v = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-near-enemy").description("Only lag while another player is close to you.").defaultValue(true).build());
   private final Setting<Double> f_w = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("enemy-range")
            .description("How close (in blocks) a player has to be.")
            .defaultValue(Double.valueOf(8.0))
            .range(2.0, 64.0)
            .sliderRange(3.0, 24.0)
            .visible(() -> this.f_v.get())
            .build()
      );
   private final Setting<Velocity.I_a> f_x = this.f_o
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("delay-from"))
                  .description(
                     "How long packets are held. Ping × Factor: your real ping times the factor, plus a small random extra (scales with your connection). Target Ping: holds just enough that your ping looks like the target (bad connection = less extra). Fixed: the fixed span below."
                  ))
               .defaultValue(Velocity.I_a.PingFactor))
            .build()
      );
   private final Setting<Double> f_y = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("ping-factor")
            .description("Hold = your real ping × this. 1.0 = your ping looks doubled.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.1, 4.0)
            .sliderRange(0.25, 3.0)
            .decimalPlaces(2)
            .visible(() -> this.f_x.get() == Velocity.I_a.PingFactor)
            .build()
      );
   private final RangeSetting f_z = this.f_o
      .add(
         new RangeSetting.Builder()
            .name("extra-delay")
            .description("Random milliseconds added on top of ping × factor.")
            .defaultValue(20.0, 60.0)
            .range(0.0, 1000.0)
            .sliderRange(0.0, 300.0)
            .unit("ms")
            .visible(() -> this.f_x.get() == Velocity.I_a.PingFactor)
            .build()
      );
   private final RangeSetting f_A = this.f_o
      .add(
         new RangeSetting.Builder()
            .name("target-ping")
            .description("The ping you want the server to see (ms, random inside the span). Hold = target - your real ping.")
            .defaultValue(250.0, 300.0)
            .range(50.0, 2000.0)
            .sliderRange(100.0, 1000.0)
            .unit("ms")
            .visible(() -> this.f_x.get() == Velocity.I_a.TargetPing)
            .build()
      );
   private final RangeSetting f_B = this.f_o
      .add(
         new RangeSetting.Builder()
            .name("delay")
            .description("Milliseconds the server's packets are held (random inside the span), independent of your ping.")
            .defaultValue(200.0, 280.0)
            .range(20.0, 2000.0)
            .sliderRange(50.0, 1000.0)
            .unit("ms")
            .visible(() -> this.f_x.get() == Velocity.I_a.Fixed)
            .build()
      );
   private final Setting<Boolean> f_C = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("flush-on-attack")
            .description("Applies everything held right after you hit someone, so you fight against the real positions.")
            .defaultValue(false)
            .build()
      );
   private final Setting<Boolean> f_D = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("modify-knockback")
            .description("Additionally scales the knockback the server sends you (applied when it finally arrives).")
            .defaultValue(false)
            .build()
      );
   private final Setting<Integer> f_E = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("horizontal")
            .description("Percent of horizontal knockback you keep. 100 = normal.")
            .defaultValue(Integer.valueOf(100))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_D.get())
            .build()
      );
   private final Setting<Integer> f_F = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("vertical")
            .description("Percent of vertical knockback you keep. 100 = normal.")
            .defaultValue(Integer.valueOf(100))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_D.get())
            .build()
      );
   private volatile long f_G;
   private volatile long f_H;
   private volatile long f_I;
   private volatile boolean f_J;
   private volatile long f_K = 200L;
   private int f_L;
   private final com.duelsenjoyer.client.util.PacketQueueUtil.I_c f_M = this::a;

   public Velocity() {
      super(
         com.duelsenjoyer.client.module.Category.MOVEMENT,
         "velocity",
         "Fake lag: holds back what the server sends you so knockback hits you late and your ping looks higher. The delay follows your real ping. Never drops or reorders packets."
      );
      this.chatFeedback = false;
      f_m = this;
   }

   @Override
   public void onActivate() {
      this.f_I = 0L;
      this.f_G = 0L;
      this.f_L = 0;
      this.c();
      com.duelsenjoyer.client.util.PacketQueueUtil.a(this.f_M);
   }

   @Override
   public void onDeactivate() {
      com.duelsenjoyer.client.util.PacketQueueUtil.b(this.f_M);
      com.duelsenjoyer.client.util.PacketQueueUtil.a();
   }

   public int a() {
      return com.duelsenjoyer.client.util.PacketQueueUtil.b();
   }

   public static ClientboundSetEntityMotionPacket a(ClientboundSetEntityMotionPacket var0) {
      Velocity var1 = f_m;
      if (var1 != null && var1.isActive() && var1.f_D.get()) {
         double var2 = var1.f_E.get().intValue() / 100.0;
         double var4 = var1.f_F.get().intValue() / 100.0;
         Vec3 var6 = var0.movement();
         return new ClientboundSetEntityMotionPacket(var0.id(), new Vec3(var6.x * var2, var6.y * var4, var6.z * var2));
      } else {
         return var0;
      }
   }

   private long a(Packet<?> var1, boolean var2, long var3) {
      if (var2) {
         this.f_I = var3;
      }

      if (this.f_v.get() && !this.f_J) {
         return 0L;
      }

      long var5 = this.f_K;

      return switch ((Velocity.I_b)this.f_r.get()) {
         case OnHit -> {
            if (var2) {
               if (var3 >= this.f_G) {
                  this.f_H = var3;
                  this.f_G = var3 + var5;
                  this.f_L = 0;
               } else if (this.f_s.get()) {
                  this.f_G = Math.max(this.f_G, Math.min(var3 + var5, this.f_H + this.f_t.get().intValue()));
               }
            }

            yield Math.max(0L, this.f_G - var3);
         }
         case Always -> var5;
         case InCombat -> var3 - this.f_I <= this.f_u.get().intValue() * 1000L ? var5 : 0L;
      };
   }

   private long b() {
      double var1 = com.duelsenjoyer.client.util.PacketQueueUtil.c();

      double var3 = switch ((Velocity.I_a)this.f_x.get()) {
         case PingFactor -> var1 * this.f_y.get() + this.f_z.randomDouble();
         case TargetPing -> this.f_A.randomDouble() - var1;
         case Fixed -> this.f_B.randomDouble();
      };
      return Math.max(0L, Math.min(3000L, Math.round(var3)));
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      boolean var2 = this.f_J;
      this.c();
      if (var2 && !this.f_J && this.f_v.get()) {
         com.duelsenjoyer.client.util.PacketQueueUtil.a();
      }

      if (--this.f_L <= 0) {
         this.f_K = this.b();
         this.f_L = 20;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      if (var1.f_a instanceof Player) {
         this.f_I = System.currentTimeMillis();
      }

      if (this.f_C.get()) {
         com.duelsenjoyer.client.util.PacketQueueUtil.a();
      }
   }

   private void c() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.mc.level != null) {
         boolean var2 = false;
         double var3 = this.f_w.get();
         double var5 = var3 * var3;

         for (Player var8 : this.mc.level.players()) {
            if (var8 != var1 && var8.isAlive() && !var8.isSpectator() && var8.distanceToSqr(var1) <= var5) {
               var2 = true;
               break;
            }
         }

         this.f_J = var2;
      } else {
         this.f_J = false;
      }
   }

   public enum I_a {
      PingFactor("Ping × Factor"),
      TargetPing("Target Ping"),
      Fixed("Fixed");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_b {
      OnHit("On Hit"),
      Always("Always"),
      InCombat("In Combat");

      private final String display;

      I_b(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
