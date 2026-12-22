package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SafeWalk extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final Setting<Integer> f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-drop")
            .description("Only guards edges with a drop of at least this many blocks. 1 = every edge; 3+ lets you walk down stairs and small steps.")
            .defaultValue(Integer.valueOf(1))
            .range(1, 64)
            .sliderRange(1, 10)
            .build()
      );
   private boolean f_o;

   public SafeWalk() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "safe-walk", "Sneaks for you right before an edge so you do not walk off (optionally only above deeper drops).");
      this.chatFeedback = false;
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null) {
         boolean var3 = false;
         if (var2.onGround() && !var2.getAbilities().flying) {
            Vec3 var4 = var2.getDeltaMovement();
            double var5 = var4.x * 2.0;
            double var7 = var4.z * 2.0;
            var3 = (Math.abs(var5) > 0.001 || Math.abs(var7) > 0.001) && a(var2, var5, var7, this.f_n.get());
            if (!var3) {
               Options var9 = this.mc.options;
               double var10 = (var9.keyUp.isDown() ? 1 : 0) - (var9.keyDown.isDown() ? 1 : 0);
               double var12 = (var9.keyLeft.isDown() ? 1 : 0) - (var9.keyRight.isDown() ? 1 : 0);
               double var14 = Math.sqrt(var10 * var10 + var12 * var12);
               if (var14 > 0.0) {
                  double var16 = Math.toRadians(var2.getYRot());
                  double var18 = Math.sin(var16);
                  double var20 = Math.cos(var16);
                  var3 = a(var2, var4.x + (var12 * var20 - var10 * var18) / var14 * 0.2, var4.z + (var10 * var20 + var12 * var18) / var14 * 0.2, this.f_n.get());
               }
            }
         }

         if (var3) {
            if (!this.mc.options.keyShift.isDown()) {
               com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyShift, true);
               this.f_o = true;
            }
         } else {
            this.a();
         }
      }
   }

   private void a() {
      if (this.f_o) {
         this.f_o = false;
         MovementKeyHelper.b(this.mc.options.keyShift);
      }
   }

   static boolean a(Player var0, double var1, double var3, int var5) {
      AABB var6 = var0.getBoundingBox().move(var1, 0.0, var3);

      for (int var7 = 1; var7 <= var5; var7++) {
         double var8 = var7 == 1 ? var6.minY : var6.minY - (var7 - 1);
         double var10 = var7 == 1 ? var6.minY - 0.6 : var6.minY - var7;
         AABB var12 = new AABB(var6.minX, var10, var6.minZ, var6.maxX, var8, var6.maxZ);
         if (!var0.level().noCollision(var0, var12)) {
            return false;
         }
      }

      return true;
   }
}
