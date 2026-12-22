package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.module.social.NotificationToastRenderer;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class NoPush extends com.duelsenjoyer.client.module.Module {
   private static NoPush f_m;
   private final SettingGroup f_n = this.settings.getDefaultGroup();
   private final Setting<Boolean> f_o = this.f_n.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("entities").description("Players and mobs can't push you.").defaultValue(true).build());
   private final Setting<Boolean> f_p = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("liquids")
            .description("Water currents can't push you. Servers with a strict anticheat set you back for it: then it pauses on that server.")
            .defaultValue(true)
            .build()
      );
   private final Setting<Boolean> f_q = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("blocks").description("You aren't pushed out of blocks you are stuck in.").defaultValue(true).build());
   private final Setting<Boolean> f_r = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("knockback").description("Reduce the knockback you take from hits (the velocity the server sends you).").defaultValue(false).build());
   private final Setting<Integer> f_s = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("knockback-horizontal")
            .description("Percent of HORIZONTAL knockback you keep. 0 = you aren't pushed back at all; 100 = normal.")
            .defaultValue(Integer.valueOf(0))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_r.get())
            .build()
      );
   private final Setting<Integer> f_t = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("knockback-vertical")
            .description("Percent of VERTICAL knockback you keep. 100 = normal up/down (you can still be juggled but not shoved away).")
            .defaultValue(Integer.valueOf(100))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_r.get())
            .build()
      );
   private volatile int f_u = -2147483648;
   private static Object f_v;
   private static Object f_w;
   private static volatile long f_x;
   private static long f_y;

   public NoPush() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "no-push", "Entities, water and blocks can't push you, and hits knock you back less.");
      f_m = this;
   }

   @com.duelsenjoyer.client.event.EventHandler(priority = -2000)
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (this.f_r.get() && var1.f_a instanceof ClientboundSetEntityMotionPacket var2) {
         int var6 = this.f_u;
         if (this.mc.player != null) {
            var6 = this.mc.player.getId();
            this.f_u = var6;
         }

         if (var2.id() == var6 && var1.f_b instanceof ClientGamePacketListener var4) {
            var1.cancel();
            this.mc.packetProcessor().scheduleIfPossible(var4, this.a(var2));
         }
      }
   }

   private ClientboundSetEntityMotionPacket a(ClientboundSetEntityMotionPacket var1) {
      double var2 = this.f_s.get().intValue() / 100.0;
      double var4 = this.f_t.get().intValue() / 100.0;
      Vec3 var6 = var1.movement();
      return new ClientboundSetEntityMotionPacket(var1.id(), new Vec3(var6.x * var2, var6.y * var4, var6.z * var2));
   }

   public static ClientboundSetEntityMotionPacket a(ClientboundSetEntityMotionPacket var0, int var1) {
      NoPush var2 = f_m;
      return var2 != null && var2.isActive() && var2.f_r.get() && var0.id() == var1 ? var2.a(var0) : var0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemPacket
         && this.mc.player != null
         && (
            this.mc.player.getMainHandItem().is(Items.ENDER_PEARL)
               || this.mc.player.getOffhandItem().is(Items.ENDER_PEARL)
               || this.mc.player.getCooldowns().isOnCooldown(Items.ENDER_PEARL.getDefaultInstance())
         )) {
         f_x = System.nanoTime();
      }
   }

   @Override
   public void onActivate() {
      f_v = null;
      f_w = null;
      f_y = 0L;
   }

   public static void a(double var0) {
      NoPush var2 = f_m;
      if (!(var0 > 8.0) && var2 != null && var2.mc.player != null && var2.isActive() && f_w != var2.mc.getConnection()) {
         long var3 = System.nanoTime();
         if (f_x == 0L || var3 - f_x >= 8000000000L) {
            boolean var5 = a(NoPush.I_a.Liquids) && (var2.mc.player.isInWater() || var2.mc.player.isInLava());
            if (!var5) {
               if (f_y != 0L && var3 - f_y < 3000000000L) {
                  f_w = var2.mc.getConnection();
                  f_y = 0L;
                  NotificationToastRenderer.a(
                     com.duelsenjoyer.client.Lang.a("No Push"),
                     com.duelsenjoyer.client.Lang.a("Paused: this server keeps setting you back"),
                     com.duelsenjoyer.client.theme.ThemeManager.k()
                  );
               } else {
                  f_y = var3;
               }
            } else {
               if (f_y != 0L && var3 - f_y < 3000000000L) {
                  f_v = var2.mc.getConnection();
                  f_y = 0L;
                  NotificationToastRenderer.a(
                     com.duelsenjoyer.client.Lang.a("No Push"),
                     com.duelsenjoyer.client.Lang.a("Water part paused: this server sets you back for it"),
                     com.duelsenjoyer.client.theme.ThemeManager.k()
                  );
               } else {
                  f_y = var3;
               }
            }
         }
      }
   }

   private static boolean a() {
      return f_v != null && f_v == f_m.mc.getConnection();
   }

   public static boolean a(NoPush.I_a var0) {
      NoPush var1 = f_m;
      if (var1 != null && var1.isActive() && (f_w == null || f_w != var1.mc.getConnection())) {
         return switch (var0) {
            case Entities -> var1.f_o.get();
            case Liquids -> var1.f_p.get() && !a();
            case Blocks -> var1.f_q.get();
         };
      } else {
         return false;
      }
   }

   public enum I_a {
      Entities,
      Liquids,
      Blocks;
   }
}
