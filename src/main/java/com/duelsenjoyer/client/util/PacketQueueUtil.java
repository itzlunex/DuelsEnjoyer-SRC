package com.duelsenjoyer.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.ping.ClientboundPongResponsePacket;
import net.minecraft.network.protocol.ping.ServerboundPingRequestPacket;
import net.minecraft.server.RunningOnDifferentThreadException;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PacketQueueUtil {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final Minecraft f_b = Minecraft.getInstance();
   private static final int f_c = 4000;
   private static final long f_d = 5000L;
   private static final Object f_e = new Object();
   private static final ArrayDeque<PacketQueueUtil.I_a> f_f = new ArrayDeque<>();
   private static final List<PacketQueueUtil.I_c> f_g = new CopyOnWriteArrayList<>();
   private static volatile boolean f_h;
   private static volatile boolean f_i;
   private static volatile int f_j = -2147483648;
   private static volatile long f_k;
   private static volatile double f_l = -1.0;
   private static volatile long f_m;
   private static long f_n;
   private static double f_o;
   private static final PacketQueueUtil.I_b f_p = new PacketQueueUtil.I_b();

   private PacketQueueUtil() {
   }

   public static void a(PacketQueueUtil.I_c var0) {
      if (!f_g.contains(var0)) {
         f_g.add(var0);
      }
   }

   public static void b(PacketQueueUtil.I_c var0) {
      f_g.remove(var0);
      if (f_g.isEmpty()) {
         a();
      }
   }

   public static void a() {
      f_h = true;
      if (f_b.isSameThread()) {
         f();
      } else {
         d();
      }
   }

   public static int b() {
      synchronized (f_e) {
         return f_f.size();
      }
   }

   public static double c() {
      if (f_b.getConnection() != null && !f_b.isLocalServer()) {
         return f_l >= 0.0 && System.currentTimeMillis() - f_m < 15000L ? f_l : Math.max(0.0, RotationUtil.v() * 50.0 - f_o);
      } else {
         return 0.0;
      }
   }

   private static void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var0) {
      if (var0.f_b instanceof ClientPacketListener) {
         Packet var1 = var0.f_a;
         long var2 = System.currentTimeMillis();
         if (var1 instanceof ClientboundPongResponsePacket var16) {
            long var18 = Util.getMillis() - var16.time();
            if (var18 >= 0L && var18 < 10000L) {
               double var20 = f_l;
               f_l = var20 < 0.0 ? var18 : var20 + (var18 - var20) * 0.3;
               f_m = var2;
            }
         } else {
            boolean var4 = a(var1);
            long var5 = 0L;

            for (PacketQueueUtil.I_c var8 : f_g) {
               try {
                  var5 = Math.max(var5, var8.delayFor(var1, var4, var2));
               } catch (RuntimeException var14) {
                  f_a.error("FakeLag source failed", var14);
               }
            }

            var5 = Math.min(var5, 5000L);
            boolean var19 = b(var1);
            boolean var21 = false;
            synchronized (f_e) {
               if (f_f.isEmpty() && (var5 <= 0L || var19 || f_g.isEmpty())) {
                  b(var0);
                  return;
               }

               PacketQueueUtil.I_a var10 = f_f.peekLast();
               long var11 = Math.max(var2 + Math.max(0L, var5), var10 != null ? var10.d : 0L);
               f_f.addLast(new PacketQueueUtil.I_a(var1, var0.f_b, var2, var11));
               var0.cancel();
               if (var19 || f_f.size() >= 4000) {
                  f_h = true;
                  var21 = true;
               }
            }

            if (var21) {
               d();
            }
         }
      }
   }

   private static void b(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var0) {
      if (var0.f_a instanceof ClientboundSetEntityMotionPacket var1 && var1.id() == f_j) {
         ClientboundSetEntityMotionPacket var3 = com.duelsenjoyer.client.module.movement.Velocity.a(var1);
         if (var3 != var1) {
            var0.cancel();
            f_b.packetProcessor().scheduleIfPossible((ClientGamePacketListener)var0.f_b, com.duelsenjoyer.client.module.movement.NoPush.a(var3, f_j));
         }
      }
   }

   private static boolean a(Packet<?> var0) {
      int var1 = f_j;
      if (var0 instanceof ClientboundDamageEventPacket var4) {
         return var4.entityId() == var1;
      } else {
         return var0 instanceof ClientboundSetEntityMotionPacket var3
            ? var3.id() == var1 && !a(var3)
            : var0 instanceof ClientboundExplodePacket var2 && var2.playerKnockback().isPresent() && !a(var2);
      }
   }

   private static boolean a(ClientboundExplodePacket var0) {
      LocalPlayer var1 = f_b.player;
      return var1 != null && System.currentTimeMillis() <= f_k && var0.center().distanceToSqr(var1.getX(), var1.getY(), var1.getZ()) < 16.0;
   }

   private static boolean a(ClientboundSetEntityMotionPacket var0) {
      return Math.abs(var0.movement().y - 0.01) < 0.002;
   }

   private static void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var0) {
      if (var0.f_a instanceof ServerboundUseItemPacket var1 && f_b.player != null) {
         ItemStack var3 = f_b.player.getItemInHand(var1.hand());
         if (var3.is(Items.WIND_CHARGE) || var3.isEmpty() && f_b.player.getCooldowns().getCooldownPercent(Items.WIND_CHARGE.getDefaultInstance(), 0.0F) > 0.95F
            )
          {
            f_k = System.currentTimeMillis() + 1500L;
         }
      }
   }

   private static boolean b(Packet<?> var0) {
      return var0 instanceof ClientboundPlayerPositionPacket
         || var0 instanceof ClientboundRespawnPacket
         || var0 instanceof ClientboundLoginPacket
         || var0 instanceof ClientboundDisconnectPacket
         || var0.isTerminal();
   }

   private static void d() {
      if (!f_i) {
         f_i = true;
         f_b.execute(() -> {
            f_i = false;
            f();
         });
      }
   }

   private static void e() {
      f_j = f_b.player != null ? f_b.player.getId() : -2147483648;
      ClientPacketListener var0 = f_b.getConnection();
      long var1 = System.currentTimeMillis();
      if (!f_g.isEmpty() && var0 != null && f_b.player != null && !f_b.isLocalServer() && var1 - f_n > 1000L) {
         f_n = var1;
         var0.send(new ServerboundPingRequestPacket(Util.getMillis()));
      }

      PacketQueueUtil.I_a var3;
      synchronized (f_e) {
         var3 = f_f.peekFirst();
      }

      f_o = f_o + ((var3 == null ? 0.0 : var1 - var3.c) - f_o) * 0.02;
      f();
   }

   private static void f() {
      if (!f_b.isSameThread()) {
         d();
      } else {
         synchronized (f_e) {
            if (f_f.isEmpty()) {
               f_h = false;
               return;
            }
         }

         f_b.packetProcessor().processQueuedPackets();
         ArrayList<PacketQueueUtil.I_a> var9 = new ArrayList<>();
         synchronized (f_e) {
            long var2 = System.currentTimeMillis();
            boolean var4 = f_h || f_g.isEmpty() || f_b.player == null || f_f.size() >= 4000;
            f_h = false;

            while (!f_f.isEmpty()) {
               PacketQueueUtil.I_a var5 = f_f.peekFirst();
               if (!var4 && var2 < var5.d && var2 - var5.c < 5000L) {
                  break;
               }

               var9.add(f_f.pollFirst());
            }
         }

         for (PacketQueueUtil.I_a var11 : var9) {
            a(var11);
         }
      }
   }

   private static void a(PacketQueueUtil.I_a var0) {
      PacketListener var1 = var0.b;
      if (var1.isAcceptingMessages()) {
         Object var2 = var0.a;
         if (var2 instanceof ClientboundSetEntityMotionPacket var3 && var3.id() == f_j) {
            var2 = com.duelsenjoyer.client.module.movement.NoPush.a(com.duelsenjoyer.client.module.movement.Velocity.a(var3), f_j);
         }

         try {
            if (var1.shouldHandleMessage((Packet)var2)) {
               ((Packet)var2).handle(var1);
            }
         } catch (RunningOnDifferentThreadException var6) {
         } catch (Exception var7) {
            Exception var8 = var7;

            try {
               var1.onPacketError((Packet)var2, var8);
            } catch (Throwable var5) {
               f_a.error("FakeLag: error while replaying {}", var2.getClass().getSimpleName(), var5);
            }
         }
      }
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_p);
   }

   private record I_a(Packet<?> a, PacketListener b, long c, long d) {
   }

   private static final class I_b {
      @com.duelsenjoyer.client.event.EventHandler(priority = -1000)
      private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
         PacketQueueUtil.a(var1);
      }

      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
         PacketQueueUtil.e();
      }

      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
         PacketQueueUtil.a(var1);
      }

      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
         boolean var2;
         synchronized (PacketQueueUtil.f_e) {
            var2 = !PacketQueueUtil.f_f.isEmpty();
         }

         if (var2) {
            PacketQueueUtil.d();
         }
      }
   }

   public interface I_c {
      long delayFor(Packet<?> var1, boolean var2, long var3);
   }
}
