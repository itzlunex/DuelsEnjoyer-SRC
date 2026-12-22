package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.EndMain;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class KillEffects extends com.duelsenjoyer.client.module.Module {
   private static final byte f_m = 3;
   private static final byte f_n = 35;
   private static KillEffects f_o;
   private static boolean f_p;
   private final com.duelsenjoyer.client.setting.Setting<KillEffects.I_b> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_y;
   private final com.duelsenjoyer.client.setting.Setting<KillEffects.I_a> f_z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_A;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_D;
   private final Int2LongOpenHashMap f_E = new Int2LongOpenHashMap();
   private final Int2LongOpenHashMap f_F = new Int2LongOpenHashMap();
   private final IntArrayList f_G = new IntArrayList();
   private final ConcurrentLinkedQueue<Object> f_H = new ConcurrentLinkedQueue<>();
   private final long[] f_I = new long[8];
   private final double[] f_J = new double[24];
   private final int[] f_K = new int[8];
   private int f_L;
   private ClientLevel f_M;
   private int f_N = -1;

   public KillEffects() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "kill-effects", "Kill Effects", "A themed animation where the players you kill die.");
      com.duelsenjoyer.client.event.EventBus.subscribe(new KillEffects.I_c());
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Sound");
      this.f_q = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("kill-effect"))
                     .title("Effect"))
                  .description("The animation that plays where your victim died. Each card shows it live; click one to pick it."))
               .defaultValue(KillEffects.I_b.Lightning))
            .build()
      );
      var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("kill-preview")
            .title("Preview")
            .description("Closes the menu and plays the selected effect a few blocks in front of you.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     if (this.settings.get("kill-preview") instanceof com.duelsenjoyer.client.setting.BoolSetting var2x) {
                        var2x.set(false);
                     }

                     this.a();
                  });
               }
            })
            .build()
      );
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("players").title("Players").description("Play the effect when you kill a player.").defaultValue(true).build());
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hostiles").title("Hostile mobs").description("Also for monsters like zombies and creepers.").defaultValue(false).build());
      this.f_t = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("animals").title("Animals & other mobs").description("Also for animals and every other mob.").defaultValue(false).build());
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("totem-pops").title("Totem pops").description("A small burst when someone you hit pops a totem.").defaultValue(true).build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hide-body")
            .title("Hide the body")
            .description("Removes the falling body on your screen, so only the effect is left.")
            .defaultValue(false)
            .build()
      );
      this.f_w = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("kill-time")
            .title("Kill credit time")
            .description("Seconds after your last hit in which their death still counts as your kill.")
            .defaultValue(Integer.valueOf(8))
            .range(1, 30)
            .sliderRange(2, 20)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("size").title("Size").description("How big the effect is.").defaultValue(Double.valueOf(1.0)).range(0.5, 2.5).sliderRange(0.5, 2.0).decimalPlaces(2).build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("duration")
            .title("Length")
            .description("Longer or shorter animations (1 = normal).")
            .defaultValue(Double.valueOf(1.0))
            .range(0.5, 2.0)
            .sliderRange(0.5, 2.0)
            .decimalPlaces(2)
            .build()
      );
      this.f_z = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("color-mode"))
                     .title("Colours"))
                  .description("Theme = the colours of your menu theme. Custom = pick your own."))
               .defaultValue(KillEffects.I_a.Theme))
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("color-1")
            .title("Main colour")
            .description("Main colour of the effect.")
            .defaultValue(139, 92, 246, 255)
            .visible(() -> this.f_z.get() == KillEffects.I_a.Custom)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("color-2")
            .title("Second colour")
            .description("Second colour of the effect.")
            .defaultValue(52, 211, 153, 255)
            .visible(() -> this.f_z.get() == KillEffects.I_a.Custom)
            .build()
      );
      this.f_C = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("sound").title("Sound").description("Play a sound with the effect.").defaultValue(true).build());
      this.f_D = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("volume")
            .title("Volume")
            .description("How loud the effect sounds are.")
            .defaultValue(Integer.valueOf(70))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_C.get())
            .build()
      );
      this.chatFeedback = false;
      f_o = this;
      b();
   }

   private static void b() {
      if (!f_p) {
         f_p = true;
         LevelRenderEvents.END_MAIN.register((EndMain)var0 -> {
            if (com.duelsenjoyer.client.util.shader.ShaderA.a()) {
               try {
                  c();
               } catch (Throwable var2) {
                  com.duelsenjoyer.client.util.ErrorLogUtil.a("KillEffects.render", var2);
               }
            }
         });
      }
   }

   private static void c() {
      KillEffects var0 = f_o;
      if (var0 != null && var0.mc.level != null) {
         var0.d();
         com.duelsenjoyer.client.util.shader.ShaderA.a(var0.mc.gameRenderer.mainCamera().position());
      } else {
         com.duelsenjoyer.client.util.shader.ShaderA.b();
      }
   }

   private void d() {
      if (this.f_z.get() == KillEffects.I_a.Custom) {
         com.duelsenjoyer.client.util.shader.ShaderA.f_n = this.f_A.get().b() | 0xFF000000;
         com.duelsenjoyer.client.util.shader.ShaderA.f_o = this.f_B.get().b() | 0xFF000000;
      } else {
         com.duelsenjoyer.client.util.shader.ShaderA.f_n = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         com.duelsenjoyer.client.util.shader.ShaderA.f_o = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
      }

      com.duelsenjoyer.client.util.shader.ShaderA.f_m = this.f_C.get() ? this.f_D.get().intValue() / 100.0F : 0.0F;
   }

   @Override
   public void onActivate() {
      this.e();
   }

   @Override
   public void onDeactivate() {
      this.e();
      com.duelsenjoyer.client.util.shader.ShaderA.b();
   }

   private void e() {
      this.f_E.clear();
      this.f_F.clear();
      this.f_H.clear();
      Arrays.fill(this.f_I, 0L);
      this.f_M = null;
   }

   private boolean a(LivingEntity var1) {
      if (var1 == this.mc.player || var1 instanceof ArmorStand) {
         return false;
      } else if (var1 instanceof Player) {
         return this.f_r.get();
      } else {
         return var1 instanceof Enemy ? this.f_s.get() : this.f_t.get();
      }
   }

   private void a(int var1) {
      this.f_E.put(var1, System.nanoTime());
   }

   private void a(double var1, double var3, double var5, int var7) {
      int var8 = this.f_L;
      this.f_L = (var8 + 1) % this.f_I.length;
      this.f_I[var8] = System.nanoTime();
      this.f_J[var8 * 3] = var1;
      this.f_J[var8 * 3 + 1] = var3;
      this.f_J[var8 * 3 + 2] = var5;
      this.f_K[var8] = var7;
   }

   private boolean a(Vec3 var1, int var2) {
      long var3 = System.nanoTime();

      for (int var5 = 0; var5 < this.f_I.length; var5++) {
         if (this.f_I[var5] != 0L && var3 - this.f_I[var5] <= 1500000000L) {
            if (var2 >= 0 && this.f_K[var5] == var2) {
               return true;
            }

            if (var1 != null) {
               double var6 = var1.x - this.f_J[var5 * 3];
               double var8 = var1.y - this.f_J[var5 * 3 + 1];
               double var10 = var1.z - this.f_J[var5 * 3 + 2];
               if (var6 * var6 + var8 * var8 + var10 * var10 < 4.0) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      if (var1.f_a instanceof LivingEntity) {
         this.a(var1.f_a.getId());
      } else if (var1.f_a instanceof EndCrystal var2) {
         this.a(var2.getX(), var2.getY(), var2.getZ(), var2.getId());
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (var1.f_a instanceof ServerboundUseItemOnPacket var2) {
         this.f_H.add(var2.hitResult().getBlockPos().immutable());
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundDamageEventPacket) {
         this.f_H.add(var1.f_a);
      } else if (var1.f_a instanceof ClientboundEntityEventPacket var2 && (var2.getEventId() == 3 || var2.getEventId() == 35)) {
         this.f_H.add(var2);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      if (this.mc.level != null && this.mc.player != null) {
         if (this.mc.level != this.f_M) {
            this.e();
            com.duelsenjoyer.client.util.shader.ShaderA.b();
            this.f_M = this.mc.level;
         }

         this.d();
         int var2 = this.mc.player.getId();

         Object var3;
         while ((var3 = this.f_H.poll()) != null) {
            if (var3 instanceof BlockPos var4) {
               BlockState var15 = this.mc.level.getBlockState(var4);
               if (var15.is(Blocks.RESPAWN_ANCHOR) || var15.getBlock() instanceof BedBlock) {
                  this.a(var4.getX() + 0.5, var4.getY() + 0.5, var4.getZ() + 0.5, -1);
               }
            } else if (var3 instanceof ClientboundDamageEventPacket var5) {
               if (var5.entityId() != var2
                  && (
                     var5.sourceCauseId() == var2
                        || var5.sourceDirectId() == var2
                        || var5.sourceCauseId() < 0 && this.a((Vec3)var5.sourcePosition().orElse(null), var5.sourceDirectId())
                  )) {
                  this.a(var5.entityId());
               }
            } else if (var3 instanceof ClientboundEntityEventPacket var6 && var6.getEntity(this.mc.level) instanceof LivingEntity var8) {
               if (var6.getEventId() == 3) {
                  this.b(var8);
               } else if (this.f_u.get() && this.a(var8) && this.b(var8.getId())) {
                  com.duelsenjoyer.client.util.shader.ShaderA.a(
                     10,
                     var8.getX(),
                     var8.getY(),
                     var8.getZ(),
                     var8.getBbHeight(),
                     var8.getVisualRotationYInDegrees(),
                     "",
                     this.f_x.get().floatValue(),
                     this.f_y.get().floatValue(),
                     0
                  );
               }
            }
         }

         if (!this.f_E.isEmpty()) {
            this.f_G.clear();
            this.f_G.addAll(this.f_E.keySet());
            long var12 = System.nanoTime();
            long var14 = this.f_w.get().intValue() * 1000000000L;

            for (int var16 = 0; var16 < this.f_G.size(); var16++) {
               int var9 = this.f_G.getInt(var16);
               if (this.mc.level.getEntity(var9) instanceof LivingEntity var11 && (var11.isDeadOrDying() || var11.getHealth() <= 0.0F)) {
                  this.b(var11);
               } else if (var12 - this.f_E.get(var9) > var14 + 1000000000L) {
                  this.f_E.remove(var9);
               }
            }
         }

         if (!this.f_F.isEmpty() && this.mc.level.getGameTime() % 40L == 0L) {
            long var13 = System.nanoTime();
            this.f_F.values().removeIf(var2x -> var13 - var2x > 10000000000L);
         }
      }
   }

   private boolean b(int var1) {
      return !this.f_E.containsKey(var1) ? false : System.nanoTime() - this.f_E.get(var1) <= this.f_w.get().intValue() * 1000000000L;
   }

   private void b(LivingEntity var1) {
      int var2 = var1.getId();
      if (this.b(var2)) {
         this.f_E.remove(var2);
         if (this.a(var1) && !this.f_F.containsKey(var2)) {
            this.f_F.put(var2, System.nanoTime());
            this.a(var1.getX(), var1.getY(), var1.getZ(), var1.getBbHeight(), var1.getVisualRotationYInDegrees(), var1.getName().getString());
            if (this.f_v.get() && this.mc.level != null) {
               this.mc.level.removeEntity(var2, RemovalReason.DISCARDED);
            }
         }
      }
   }

   private void a(double var1, double var3, double var5, float var7, float var8, String var9) {
      this.d();
      com.duelsenjoyer.client.util.shader.ShaderA.a(
         this.t(), var1, var3, var5, var7, var8, var9, this.f_x.get().floatValue(), this.f_y.get().floatValue(), com.duelsenjoyer.client.theme.ThemeManager.i().ordinal()
      );
   }

   private int t() {
      KillEffects.I_b var1 = this.f_q.get();
      if (var1 != KillEffects.I_b.Random) {
         return var1.ordinal();
      }

      byte var2 = 10;
      int var3 = ThreadLocalRandom.current().nextInt(var2 - 1);
      if (var3 >= this.f_N && this.f_N >= 0) {
         var3++;
      }

      this.f_N = Math.min(var2 - 1, var3);
      return this.f_N;
   }

   public void a() {
      if (this.mc.player != null && this.mc.level != null) {
         if (this.mc.gui.screen() != null) {
            this.mc.gui.setScreen(null);
         }

         double var1 = Math.toRadians(this.mc.player.getYRot());
         double var3 = this.mc.player.getX() - Math.sin(var1) * 4.0;
         double var5 = this.mc.player.getZ() + Math.cos(var1) * 4.0;
         this.a(var3, this.mc.player.getY(), var5, 1.8F, this.mc.player.getYRot() + 180.0F, this.mc.player.getName().getString());
      }
   }

   public enum I_a {
      Theme,
      Custom;
   }

   public enum I_b {
      Lightning("Lightning Strike"),
      SoulAscend("Soul Ascend"),
      Shatter("Shatter"),
      Firework("Firework Burst"),
      BlackHole("Black Hole"),
      PetalStorm("Petal Storm"),
      Disintegrate("Pixel Disintegrate"),
      Eliminated("Eliminated"),
      HaloWings("Halo & Wings"),
      ThemeSpecial("Theme Special"),
      Random("Random");

      private final String label;

      I_b(String var3) {
         this.label = var3;
      }

      @Override
      public String toString() {
         return this.label;
      }
   }

   private static final class I_c {
      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
         com.duelsenjoyer.client.util.shader.ShaderA.a(var1.f_a);
      }
   }
}
