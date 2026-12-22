package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.player.LocalPlayer;

public final class AutoWalk extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final Setting<Boolean> f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("jump-over-obstacles")
            .description("Jumps when you walk into a block, so you don't get stuck on one-block steps.")
            .defaultValue(true)
            .build()
      );
   private final Setting<Boolean> f_o = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pause-in-menus").description("Stops walking while a menu or inventory is open.").defaultValue(true).build());
   private final Setting<Boolean> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stop-at-drops")
            .description("Stops walking in front of drops of 4+ blocks (fall damage) instead of walking off.")
            .defaultValue(false)
            .build()
      );
   private boolean f_q;

   public AutoWalk() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "auto-walk", "Walks forward for you. Steer with the mouse.");
      this.chatFeedback = false;
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler(priority = -10)
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && (this.mc.gui.screen() == null || !this.f_o.get())) {
         if (this.f_p.get() && var2.onGround() && this.a(var2)) {
            this.a();
         } else {
            this.mc.options.keyUp.setDown(true);
            this.f_q = true;
            if (this.f_n.get() && var2.horizontalCollision && var2.onGround() && !var2.isShiftKeyDown()) {
               var2.jumpFromGround();
            }
         }
      } else {
         this.a();
      }
   }

   private boolean a(LocalPlayer var1) {
      double var2 = Math.toRadians(var1.getYRot());
      return SafeWalk.a(var1, -Math.sin(var2) * 0.5, Math.cos(var2) * 0.5, 4);
   }

   private void a() {
      if (this.f_q) {
         this.f_q = false;
         MovementKeyHelper.b(this.mc.options.keyUp);
      }
   }
}
