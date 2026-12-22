package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AntiVoid extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final Setting<AntiVoid.I_a> f_n = this.f_m
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("mode"))
                  .d("Hover: you stop falling and float until you move back over solid ground. Bounce: you are bounced back up."))
               .a(AntiVoid.I_a.Hover))
            .a()
      );
   private final Setting<Integer> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("trigger-height")
            .d("Kicks in this many blocks above the bottom of the world (End: Y 0, Overworld: Y -64). Void damage starts 64 blocks below it.")
            .a(Integer.valueOf(0))
            .a(-60, 64)
            .b(-30, 30)
            .a()
      );

   public AntiVoid() {
      super(com.duelsenjoyer.client.module.Category.f_d, "anti-void", "Catches you before you fall into the void.");
      this.f_j = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null && !var2.getAbilities().flying && !var2.isFallFlying() && !var2.isPassenger() && !var2.isSpectator()) {
         int var3 = this.f_a.level.getMinY();
         Vec3 var4 = var2.getDeltaMovement();
         if (!(var2.getY() > var3 + this.f_o.get()) && !(var4.y > 0.0) && this.a(var2, var3)) {
            if (this.f_n.get() == AntiVoid.I_a.Hover) {
               var2.setDeltaMovement(var4.x, 0.0, var4.z);
            } else {
               var2.setDeltaMovement(var4.x, 0.9, var4.z);
            }

            var2.fallDistance = 0.0;
         }
      }
   }

   private boolean a(LocalPlayer var1, int var2) {
      AABB var3 = var1.getBoundingBox();
      double var4 = Math.min(var3.minY, var2) - 64.0;
      return var1.level().noCollision(var1, new AABB(var3.minX, var4, var3.minZ, var3.maxX, var3.minY, var3.maxZ));
   }

   public enum I_a {
      Hover("Hover"),
      Bounce("Bounce");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
