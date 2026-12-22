package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AntiVoid extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final Setting<AntiVoid.I_a> f_n = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mode"))
                  .description("Hover: you stop falling and float until you move back over solid ground. Bounce: you are bounced back up."))
               .defaultValue(AntiVoid.I_a.Hover))
            .build()
      );
   private final Setting<Integer> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("trigger-height")
            .description("Kicks in this many blocks above the bottom of the world (End: Y 0, Overworld: Y -64). Void damage starts 64 blocks below it.")
            .defaultValue(Integer.valueOf(0))
            .range(-60, 64)
            .sliderRange(-30, 30)
            .build()
      );

   public AntiVoid() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "anti-void", "Catches you before you fall into the void.");
      this.chatFeedback = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && !var2.getAbilities().flying && !var2.isFallFlying() && !var2.isPassenger() && !var2.isSpectator()) {
         int var3 = this.mc.level.getMinY();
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
