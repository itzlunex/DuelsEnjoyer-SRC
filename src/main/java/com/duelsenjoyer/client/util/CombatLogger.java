package com.duelsenjoyer.client.util;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BooleanSupplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class CombatLogger {
   private static final Minecraft f_b = Minecraft.getInstance();
   private static final CombatLogger f_c = new CombatLogger();
   private static final long f_d = 1000L;
   private static final long f_e = 2097152L;
   private static final DateTimeFormatter f_f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
   private static final ExecutorService f_g = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer WallProbe log");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static BooleanSupplier f_h = () -> false;
   static boolean f_a;
   private final List<CombatLogger.I_a> f_i = new ArrayList<>();

   private CombatLogger() {
   }

   public static void a(BooleanSupplier var0) {
      f_h = var0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundAttackPacket var2 && f_h.getAsBoolean() && f_b.isSameThread()) {
         LocalPlayer var15 = f_b.player;
         if (var15 != null && f_b.level != null) {
            Entity var4 = f_b.level.getEntity(var2.entityId());
            CombatLogger.I_a var5 = new CombatLogger.I_a(var2.entityId());
            if (var4 == null) {
               var5.f_c = "target ? id " + var2.entityId();
            } else {
               Vec3 var6 = var15.getEyePosition();
               AABB var7 = var4.getBoundingBox();
               Vec3 var8 = var7.contains(var6) ? var6 : RotationUtil.a(var7, var6);
               boolean var9 = !TimerUtil.a(var6, var8);
               boolean var10 = !TimerUtil.a(var6, var7.getCenter());
               Vec3 var11 = RotationUtil.d(RotationUtil.f_g, RotationUtil.f_h);
               Vec3 var12 = (Vec3)var7.clip(var6, var6.add(var11.scale(8.0))).orElse(null);
               var5.f_c = String.format(
                  Locale.ROOT,
                  "%s | %s | box %.3f | entry %s | center %.3f | wall %s | rot %.1f/%.1f | ground %s | via %s | nudge %.2f | slot %d",
                  a(),
                  var4.getType().toShortString(),
                  Math.sqrt(var7.distanceToSqr(var6)),
                  var12 == null ? "miss" : String.format(Locale.ROOT, "%.3f", var12.distanceTo(var6)),
                  var6.distanceTo(var7.getCenter()),
                  var9 && var10 ? "yes" : (!var9 && !var10 ? "no" : "part"),
                  RotationUtil.f_g,
                  RotationUtil.f_h,
                  var15.onGround(),
                  f_a ? "wallstrike" : "vanilla",
                  TimerUtil.f_a,
                  var15.getInventory().getSelectedSlot()
               );
            }

            synchronized (this.f_i) {
               this.f_i.add(var5);
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (f_h.getAsBoolean()) {
         Packet var2 = var1.f_a;
         LocalPlayer var3 = f_b.player;
         synchronized (this.f_i) {
            if (!this.f_i.isEmpty()) {
               long var5 = System.currentTimeMillis();

               for (CombatLogger.I_a var8 : this.f_i) {
                  if (var2 instanceof ClientboundDamageEventPacket var9
                     && var9.entityId() == var8.f_b
                     && var8.f_d < 0L
                     && (var3 == null || var9.sourceCauseId() == var3.getId() || var9.sourceDirectId() == var3.getId())) {
                     var8.f_d = var5 - var8.f_a;
                  } else if (var2 instanceof ClientboundPlayerPositionPacket) {
                     var8.f_e = true;
                  } else if (var2 instanceof ClientboundSystemChatPacket var10 && !var10.overlay() && var8.f_f.length() < 200) {
                     var8.f_f.append(" «").append(var10.content().getString().replace('\n', ' ')).append('»');
                  }
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      ArrayList<CombatLogger.I_a> var2 = null;
      synchronized (this.f_i) {
         long var4 = System.currentTimeMillis();
         Iterator var6 = this.f_i.iterator();

         while (var6.hasNext()) {
            CombatLogger.I_a var7 = (CombatLogger.I_a)var6.next();
            if (var4 - var7.f_a > 1000L) {
               var6.remove();
               (var2 == null ? (var2 = new ArrayList()) : var2).add(var7);
            }
         }
      }

      if (var2 != null) {
         for (CombatLogger.I_a var11 : var2) {
            a(var11);
         }
      }
   }

   private static void a(CombatLogger.I_a var0) {
      String var1 = LocalDateTime.ofInstant(Instant.ofEpochMilli(var0.f_a), ZoneId.systemDefault()).format(f_f);
      String var2 = String.format(
         Locale.ROOT, "%s | %s | %s | setback %s |%s%n", var1, var0.f_c, var0.f_d >= 0L ? "HIT " + var0.f_d + "ms" : "MISS", var0.f_e ? "yes" : "no", var0.f_f
      );
      f_g.execute(() -> {
         try {
            Path var1x = FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("logs");
            Files.createDirectories(var1x);
            Path var2x = var1x.resolve("wallhits.log");
            if (Files.exists(var2x) && Files.size(var2x) > 2097152L) {
               Files.move(var2x, var1x.resolve("wallhits.old.log"), StandardCopyOption.REPLACE_EXISTING);
            }

            Files.writeString(var2x, var2, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (Throwable var3) {
         }
      });
   }

   private static String a() {
      ServerData var0 = f_b.getCurrentServer();
      return var0 != null ? var0.ip.toLowerCase(Locale.ROOT) : (f_b.isLocalServer() ? "singleplayer" : "?");
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_c);
   }

   private static final class I_a {
      final long f_a = System.currentTimeMillis();
      final int f_b;
      String f_c;
      long f_d = -1L;
      boolean f_e;
      final StringBuilder f_f = new StringBuilder();

      I_a(int var1) {
         this.f_b = var1;
      }
   }
}
