package com.duelsenjoyer.client.module.combat;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class WindChargeAura extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 70;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final Map<Integer, Long> f_v = new HashMap<>();
   private AbstractWindCharge f_w;
   private boolean f_x;
   private long f_y;

   public WindChargeAura() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "wind-charge-aura",
         "Wind Charge Deflect",
         "Protects you from wind charges: an enemy's wind charge flying at you is hit away before it reaches you (your head turns only for the server, the camera stays)."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Feedback");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("range")
            .title("Range")
            .description("How close a wind charge has to be before it's hit (blocks). 3 = normal reach.")
            .defaultValue(Double.valueOf(3.0))
            .range(1.0, 6.0)
            .sliderRange(1.0, 4.5)
            .decimalPlaces(1)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("react-within")
            .title("React Within")
            .description("Only charges that would reach you within this many ticks count as incoming (20 ticks = 1 second).")
            .defaultValue(Integer.valueOf(8))
            .range(2, 20)
            .sliderRange(2, 20)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("danger-zone")
            .title("Danger Zone")
            .description("How close to you a charge has to fly (or burst) to count as dangerous (blocks). Charges passing further away are left alone.")
            .defaultValue(Double.valueOf(1.5))
            .range(0.3, 3.0)
            .sliderRange(0.3, 3.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("silent-aim")
            .title("Silent Aim")
            .description(
               "Turns your head to the charge for the server only (camera stays), so it flies back the way it came. Off = hits without turning, the charge flies where you look."
            )
            .defaultValue(true)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("prediction")
            .title("Prediction")
            .description("Calculates where the charge will be when your hit reaches the server (uses your ping). Leave on.")
            .defaultValue(true)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-when-charged")
            .title("Only When Recharged")
            .description("Only hits a charge when your attack is fully recharged, so it never costs you a sword hit. Off = always protects you.")
            .defaultValue(false)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-while-using")
            .title("Pause While Using Items")
            .description("Does nothing while you eat, drink, block or draw a bow.")
            .defaultValue(true)
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("highlight").title("Highlight").description("Marks incoming wind charges in your theme colors.").defaultValue(true).build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_v.clear();
      this.f_w = null;
      this.f_x = false;
   }

   @Override
   public void onDeactivate() {
      this.f_v.clear();
      this.f_w = null;
      this.f_x = false;
      com.duelsenjoyer.client.util.RotationUtil.a(this);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      this.f_w = null;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         long var3 = com.duelsenjoyer.client.util.InventoryUtil.b();
         this.f_v.values().removeIf(var2x -> var3 - var2x > 100L);
         if (this.f_x && var3 - this.f_y > 3L) {
            this.f_x = false;
         }

         if (!var2.isSpectator() && var2.isAlive()) {
            double var5 = this.f_r.get() ? com.duelsenjoyer.client.util.RotationUtil.v() + 1.0 : 0.0;
            double var7 = Math.min(this.f_n.get(), var2.entityInteractionRange() + 3.0) - 0.1;
            Vec3 var9 = com.duelsenjoyer.client.util.RotationUtil.c();
            AbstractWindCharge var10 = null;
            double var11 = 1.7976931348623157E308;

            for (Entity var14 : this.mc.level.entitiesForRendering()) {
               if (var14 instanceof AbstractWindCharge var15 && !var15.isRemoved() && var15.getOwner() != var2) {
                  double var16 = this.a(var2, var15);
                  if (!(var16 < 0.0) && (!this.f_r.get() || !(var16 <= var5 - 0.5)) && var16 < var11) {
                     var11 = var16;
                     var10 = var15;
                  }
               }
            }

            this.f_w = var10;
            if (var10 != null && !this.f_x) {
               Long var18 = this.f_v.get(var10.getId());
               if (var18 == null || var3 - var18 > (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 3L) {
                  if ((this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen)
                     && (!this.f_t.get() || !var2.isUsingItem())
                     && (!this.f_s.get() || !(CrystalHelper.c(var2) < 90.0F))) {
                     AbstractWindCharge var19 = var10;
                     AABB var20 = this.a(var19, var5);
                     if (!(Math.sqrt(var20.distanceToSqr(var9)) > var7)) {
                        this.f_x = true;
                        this.f_y = var3;
                        this.f_v.put(var19.getId(), var3);
                        Runnable var21 = () -> {
                           this.f_x = false;
                           LocalPlayer var6 = this.mc.player;
                           if (var6 != null && this.mc.gameMode != null && this.isActive() && !var19.isRemoved()) {
                              if (Math.sqrt(this.a(var19, var5).distanceToSqr(var6.getEyePosition())) > var7 + 0.5) {
                                 this.f_v.remove(var19.getId());
                              } else {
                                 CrystalHelper.a(() -> CrystalHelper.b(var6, var19));
                              }
                           }
                        };
                        if (this.f_q.get()) {
                           com.duelsenjoyer.client.util.RotationUtil.a(
                              this,
                              var4 -> com.duelsenjoyer.client.util.RotationUtil.a(var4, this.a(var19, var5).getCenter()),
                              70,
                              com.duelsenjoyer.client.util.RotationUtil.I_f.f_a,
                              2.0F,
                              2,
                              var21
                           );
                        } else {
                           var21.run();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private AABB a(AbstractWindCharge var1, double var2) {
      Vec3 var4 = a(var1);
      return var1.getBoundingBox().move(var4.scale(var2));
   }

   private static Vec3 a(Entity var0) {
      Vec3 var1 = var0.getDeltaMovement();
      if (var1.lengthSqr() < 1.0E-6) {
         var1 = com.duelsenjoyer.client.util.RotationUtil.a(var0);
      }

      return var1;
   }

   private double a(LocalPlayer var1, AbstractWindCharge var2) {
      Vec3 var3 = a(var2);
      if (var3.lengthSqr() < 1.0E-4) {
         return -1.0;
      }

      Vec3 var4 = var2.getBoundingBox().getCenter();
      AABB var5 = var1.getBoundingBox();
      Vec3 var6 = var5.getCenter().subtract(var4);
      if (var6.dot(var3) <= 0.0) {
         return -1.0;
      }

      int var7 = this.f_o.get();
      double var8 = this.f_p.get();
      double var10 = var2.getBoundingBox().getXsize() * 0.5;
      Vec3 var12 = var1.getDeltaMovement();
      Vec3 var13 = var4.add(var3.scale(var7));
      BlockHitResult var14 = this.mc.level.clip(new ClipContext(var4, var13, Block.COLLIDER, Fluid.NONE, var2));
      double var15 = var7;
      if (var14.getType() != Type.MISS) {
         var15 = var14.getLocation().distanceTo(var4) / var3.length();
      }

      double var17 = 0.25;

      for (double var19 = 0.0; var19 <= var15 + 1.0E-6; var19 += var17) {
         Vec3 var21 = var4.add(var3.scale(var19));
         AABB var22 = var5.move(var12.x * var19, 0.0, var12.z * var19);
         double var23 = Math.sqrt(var22.distanceToSqr(var21)) - var10;
         if (var23 <= var8) {
            return var19;
         }
      }

      if (var15 < var7) {
         Vec3 var25 = var14.getLocation();
         AABB var20 = var5.move(var12.x * var15, 0.0, var12.z * var15);
         if (Math.sqrt(var20.distanceToSqr(var25)) <= var8) {
            return var15;
         }
      }

      return -1.0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      AbstractWindCharge var2 = this.f_w;
      if (this.f_u.get() && var2 != null && !var2.isRemoved()) {
         int var3 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         com.duelsenjoyer.client.util.Render3DUtil.a(
            com.duelsenjoyer.client.util.Render3DUtil.a(var2, var1.f_c).inflate(0.08), com.duelsenjoyer.client.theme.ThemeManager.a(var3, 80), var3, 2.0F, true
         );
      }
   }
}
