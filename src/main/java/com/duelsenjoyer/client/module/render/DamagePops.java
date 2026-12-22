package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class DamagePops extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 0;
   private static final int f_n = 1;
   private static final int f_o = 2;
   private static final byte f_p = 35;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<DamagePops.I_b> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_C;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_D;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_E;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_F;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_G;
   private final List<DamagePops.I_a> f_H = new ArrayList<>();
   private final Int2FloatOpenHashMap f_I = new Int2FloatOpenHashMap();
   private final Map<Integer, Long> f_J = new HashMap<>();
   private final ConcurrentLinkedQueue<ClientboundEntityEventPacket> f_K = new ConcurrentLinkedQueue<>();
   private ClientLevel f_L;
   private long f_M;

   public DamagePops() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "damage-pops", "Satisfying floating numbers for damage, healing and totem pops.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Animation");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Colors");
      this.f_q = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-players").description("Only show numbers for players (no mobs).").defaultValue(true).build());
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("self").description("Also show numbers for your own damage.").defaultValue(false).build());
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.IntSetting.Builder().name("range").description("Maximum distance in blocks.").defaultValue(Integer.valueOf(48)).range(4, 128).sliderRange(8, 96).build());
      this.f_t = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("heals").description("Show green numbers when health goes up.").defaultValue(true).build());
      this.f_u = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("totem-pops").description("Show a gold POP when a totem is used.").defaultValue(true).build());
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("min-change")
            .description("Smallest health change (in health points) that gets a number.")
            .defaultValue(Double.valueOf(0.5))
            .range(0.1, 10.0)
            .sliderRange(0.1, 4.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_w = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("unit"))
                  .description("Health points (20 = full) or hearts (10 = full)."))
               .defaultValue(DamagePops.I_b.Health))
            .build()
      );
      this.f_x = var2.add(new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("scale").description("Size of the numbers.").defaultValue(Double.valueOf(1.0)).range(0.4, 3.0).sliderRange(0.5, 2.0).decimalPlaces(2).build());
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("lifetime")
            .description("How long a number stays, in seconds.")
            .defaultValue(Double.valueOf(1.2))
            .range(0.4, 4.0)
            .sliderRange(0.4, 3.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_z = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("rise").description("How many blocks a number floats up.").defaultValue(Double.valueOf(0.9)).range(0.0, 3.0).sliderRange(0.0, 2.0).decimalPlaces(1).build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("combine")
            .description("Hits within this many milliseconds merge into one number (0 = never).")
            .defaultValue(Integer.valueOf(450))
            .range(0, 2000)
            .sliderRange(0, 1000)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("big-hit")
            .description("Damage (health points) from which a number is shown bigger, like a crit.")
            .defaultValue(Double.valueOf(6.0))
            .range(1.0, 40.0)
            .sliderRange(2.0, 20.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_C = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder().name("max-count").description("Maximum numbers on screen at once.").defaultValue(Integer.valueOf(24)).range(1, 100).sliderRange(4, 60).build()
      );
      this.f_D = var3.add(new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("damage-color").description("Colour of damage numbers.").defaultValue(255, 77, 94, 255).build());
      this.f_E = var3.add(new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("big-color").description("Colour of big hits.").defaultValue(255, 140, 50, 255).build());
      this.f_F = var3.add(new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("heal-color").description("Colour of heal numbers.").defaultValue(110, 231, 160, 255).visible(() -> this.f_t.get()).build());
      this.f_G = var3.add(new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("pop-color").description("Colour of totem pops.").defaultValue(255, 197, 61, 255).visible(() -> this.f_u.get()).build());
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   private void a() {
      this.f_H.clear();
      this.f_I.clear();
      this.f_J.clear();
      this.f_K.clear();
      this.f_L = null;
   }

   private boolean a(Entity var1) {
      if (!(var1 instanceof LivingEntity) || var1 instanceof ArmorStand) {
         return false;
      } else {
         return var1 == this.mc.player ? this.f_r.get() : !this.f_q.get() || var1 instanceof Player;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundEntityEventPacket var2 && var2.getEventId() == 35) {
         this.f_K.add(var2);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      if (this.mc.level != null && this.mc.player != null) {
         if (this.mc.level != this.f_L) {
            this.a();
            this.f_L = this.mc.level;
         }

         this.f_M++;
         long var2 = System.nanoTime();

         ClientboundEntityEventPacket var4;
         while ((var4 = this.f_K.poll()) != null) {
            Entity var5 = var4.getEntity(this.mc.level);
            if (var5 instanceof LivingEntity var6 && this.a(var6) && this.f_u.get() && this.b(var6)) {
               this.a(var6, 2, 1.0F, var2);
            }

            if (var5 != null) {
               this.f_J.put(var5.getId(), this.f_M + 4L);
            }
         }

         float var14 = this.f_v.get().floatValue();

         for (Entity var7 : this.mc.level.entitiesForRendering()) {
            if (this.a(var7)) {
               if (!this.b(var7)) {
                  this.f_I.remove(var7.getId());
               } else {
                  LivingEntity var8 = (LivingEntity)var7;
                  float var9 = var8.isDeadOrDying() ? 0.0F : var8.getHealth() + var8.getAbsorptionAmount();
                  boolean var10 = this.f_I.containsKey(var8.getId());
                  float var11 = this.f_I.put(var8.getId(), var9);
                  if (var10) {
                     float var12 = var9 - var11;
                     if (var12 <= -var14) {
                        this.a(var8, 0, -var12, var2);
                     } else if (var12 >= var14 && this.f_t.get() && var8.isAlive()) {
                        Long var13 = this.f_J.get(var8.getId());
                        if (var13 == null || this.f_M > var13) {
                           this.a(var8, 1, var12, var2);
                        }
                     }
                  }
               }
            }
         }

         if (this.f_M % 40L == 0L) {
            this.f_I.keySet().removeIf(var1x -> this.mc.level.getEntity(var1x) == null);
            this.f_J.values().removeIf(var1x -> var1x < this.f_M);
         }
      }
   }

   private boolean b(Entity var1) {
      double var2 = this.f_s.get().intValue();
      return this.mc.player.distanceToSqr(var1) <= var2 * var2;
   }

   private void a(LivingEntity var1, int var2, float var3, long var4) {
      long var6 = this.f_A.get().intValue() * 1000000L;
      if (var6 > 0L) {
         for (int var8 = this.f_H.size() - 1; var8 >= 0; var8--) {
            DamagePops.I_a var9 = this.f_H.get(var8);
            if (var9.f_a == var1.getId() && var9.f_b == var2 && var4 - var9.f_e < var6) {
               var9.f_c += var3;
               var9.f_e = var4;
               var9.f_f = var4;
               this.a(var9);
               return;
            }
         }
      }

      while (this.f_H.size() >= this.f_C.get()) {
         this.f_H.remove(0);
      }

      ThreadLocalRandom var14 = ThreadLocalRandom.current();
      DamagePops.I_a var15 = new DamagePops.I_a();
      var15.f_a = var1.getId();
      var15.f_b = var2;
      var15.f_c = var3;
      var15.f_d = var4;
      var15.f_e = var4;
      var15.f_f = 0L;
      double var10 = var14.nextDouble() * 3.141592653589793 * 2.0;
      double var12 = var1.getBbWidth() * 0.45;
      var15.f_g = var1.getX() + Math.cos(var10) * var12;
      var15.f_h = var1.getY() + var1.getBbHeight() * (var2 == 2 ? 1.05 : 0.55 + var14.nextDouble() * 0.3);
      var15.f_i = var1.getZ() + Math.sin(var10) * var12;
      var15.f_j = (float)(var14.nextDouble() * 2.0 - 1.0);
      this.a(var15);
      this.f_H.add(var15);
   }

   private void a(DamagePops.I_a var1) {
      float var2 = this.f_w.get() == DamagePops.I_b.Hearts ? var1.f_c / 2.0F : var1.f_c;
      switch (var1.f_b) {
         case 0:
            var1.f_k = var1.f_c >= this.f_B.get();
            var1.f_l = "-" + a(var2);
            var1.f_m = (var1.f_k ? this.f_E.get() : this.f_D.get()).b() | 0xFF000000;
            break;
         case 1:
            var1.f_k = false;
            var1.f_l = "+" + a(var2);
            var1.f_m = this.f_F.get().b() | 0xFF000000;
            break;
         default:
            var1.f_k = true;
            int var3 = Math.round(var1.f_c);
            var1.f_l = var3 > 1 ? "POP ×" + var3 : "POP";
            var1.f_m = this.f_G.get().b() | 0xFF000000;
      }

      if (this.f_w.get() == DamagePops.I_b.Hearts && var1.f_b != 2) {
         var1.f_l = var1.f_l + "❤";
      }
   }

   private static String a(float var0) {
      float var1 = Math.round(var0 * 2.0F) / 2.0F;
      return var1 == (int)var1 ? String.valueOf((int)var1) : String.format(Locale.ROOT, "%.1f", var1);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (!this.f_H.isEmpty() && this.mc.player != null) {
         long var2 = System.nanoTime();
         float var4 = this.f_y.get().floatValue();
         float var5 = this.f_z.get().floatValue();
         float var6 = this.f_x.get().floatValue();
         GuiGraphicsExtractor var7 = var1.f_a;
         Iterator var8 = this.f_H.iterator();

         while (var8.hasNext()) {
            DamagePops.I_a var9 = (DamagePops.I_a)var8.next();
            float var10 = (float)(var2 - var9.f_d) / 1.0E9F;
            float var11 = var9.f_b == 2 ? var4 * 1.4F : var4;
            float var12 = (float)(var2 - var9.f_e) / 1.0E9F / var11;
            if (var12 >= 1.0F) {
               var8.remove();
            } else {
               float var13 = Math.min(1.0F, var10 / var11);
               double var14 = var9.f_h + var5 * b(var13);
               double[] var16 = com.duelsenjoyer.client.util.Render2DUtil.a(new Vec3(var9.f_g, var14, var9.f_i));
               if (var16 != null) {
                  float var17 = (float)Math.max(1.0, var16[2]);
                  float var18 = var6 * Math.max(0.45F, Math.min(1.6F, (float)Math.sqrt(8.0 / var17)));
                  var18 *= c(Math.min(1.0F, var10 / 0.22F));
                  if (var9.f_f != 0L) {
                     float var19 = (float)(var2 - var9.f_f) / 1.0E9F;
                     var18 *= 1.0F + 0.35F * (float)Math.exp(-var19 * 12.0F);
                  }

                  if (var9.f_k) {
                     var18 *= 1.35F;
                  }

                  float var23 = Math.min(1.0F, var10 / 0.06F) * (var12 < 0.65F ? 1.0F : 1.0F - (var12 - 0.65F) / 0.35F);
                  if (!(var23 <= 0.01F) && !(var18 <= 0.01F)) {
                     float var20 = (float)var16[0] + var9.f_j * 10.0F * b(var13);
                     float var21 = (float)var16[1];
                     this.a(var7, var9, var20, var21, var18 * (0.88F + 0.12F * var23), var23, var2);
                  }
               }
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, DamagePops.I_a var2, float var3, float var4, float var5, float var6, long var7) {
      int var9 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_l);
      if (var2.f_k) {
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var3, var4, (var9 * 0.5F + 6.0F) * var5, com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_m, 0.35F * var6));
      }

      Matrix3x2fStack var10 = var1.pose();
      var10.pushMatrix();
      var10.translate(var3, var4);
      var10.scale(var5, var5);
      if (var2.f_b == 2) {
         float var11 = (float)Math.sin((float)(var7 - var2.f_d) / 1.0E9F * 18.0F) * 0.08F * Math.max(0.0F, 1.0F - (float)(var7 - var2.f_d) / 6.0E8F);
         var10.rotate(var11);
      }

      float var13 = -var9 / 2.0F;
      float var12 = -4.0F;
      com.duelsenjoyer.client.util.Render2DUtil.b(var1, 0.0F, 0.0F, var9 * 0.62F + 5.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.42F * var6));
      com.duelsenjoyer.client.util.Render2DUtil.b(var1, var2.f_l, var13 + 0.6F, var12 + 0.6F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.45F * var6));
      com.duelsenjoyer.client.util.Render2DUtil.b(var1, var2.f_l, var13, var12, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.b(var2.f_m, var6));
      var10.popMatrix();
   }

   private static float b(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float c(float var0) {
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   private static final class I_a {
      int f_a;
      int f_b;
      float f_c;
      long f_d;
      long f_e;
      long f_f;
      double f_g;
      double f_h;
      double f_i;
      float f_j;
      boolean f_k;
      String f_l;
      int f_m;
   }

   public enum I_b {
      Health,
      Hearts;

      @Override
      public String toString() {
         return this == Health ? "Health points" : "Hearts";
      }
   }
}
