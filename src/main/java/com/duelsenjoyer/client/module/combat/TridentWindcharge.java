package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TridentWindcharge extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Double> f_m;
   private final com.duelsenjoyer.client.setting.RangeSetting f_n;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_o;
   private boolean f_p;
   private int f_q = -1;

   public TridentWindcharge() {
      super(com.duelsenjoyer.client.module.Category.COMBAT, "trident-windcharge", "After you riptide upwards, throws a wind charge upwards to boost you higher.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_m = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("min-look-up")
            .description("Only when you look at least this many degrees upwards while launching.")
            .defaultValue(Double.valueOf(45.0))
            .range(0.0, 90.0)
            .sliderRange(0.0, 90.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("throw-delay")
            .description("Ticks after the riptide launch until the wind charge is thrown, random inside the span (0 = the next tick).")
            .defaultValue(0.0, 0.0)
            .range(0.0, 20.0)
            .sliderRange(0.0, 10.0)
            .unit("ticks")
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("throw-pitch")
            .description("Throw direction: -90 = straight up, 0 = straight ahead, 90 = straight down. Your camera does not move.")
            .defaultValue(Double.valueOf(-90.0))
            .range(-90.0, 90.0)
            .sliderRange(-90.0, 90.0)
            .decimalPlaces(0)
            .build()
      );
   }

   @Override
   public void onDeactivate() {
      this.f_q = -1;
      this.f_p = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         boolean var3 = var2.isAutoSpinAttack();
         if (var3 && !this.f_p && -var2.getXRot() >= this.f_m.get() && var2.getDeltaMovement().y > 0.0) {
            this.f_q = this.f_n.randomInt();
         }

         this.f_p = var3;
         if (this.f_q >= 0) {
            if (this.f_q > 0) {
               this.f_q--;
            } else {
               if (this.mc.gui.screen() == null && this.a(var2)) {
                  this.f_q = -1;
               } else if (!var3) {
                  this.f_q = -1;
               }
            }
         }
      } else {
         this.f_q = -1;
         this.f_p = false;
      }
   }

   private boolean a(LocalPlayer var1) {
      if (var1.isUsingItem()) {
         return false;
      }

      if (this.a(var1.getOffhandItem())) {
         this.a(var1, InteractionHand.OFF_HAND);
         return true;
      }

      if (this.a(var1.getMainHandItem())) {
         this.a(var1, InteractionHand.MAIN_HAND);
         return true;
      }

      for (int var2 = 0; var2 < 36; var2++) {
         if (this.a(var1.getInventory().getItem(var2))) {
            return com.duelsenjoyer.client.util.InventoryUtil.b(var2, var2x -> this.a(var1, var2x));
         }
      }

      return false;
   }

   private void a(LocalPlayer var1, InteractionHand var2) {
      float var3 = var1.getYRot();
      float var4 = var1.getXRot();
      var1.setXRot(this.f_o.get().floatValue());
      this.mc.gameMode.useItem(var1, var2);
      var1.setYRot(var3);
      var1.setXRot(var4);
   }

   private boolean a(ItemStack var1) {
      return var1.is(Items.WIND_CHARGE) && !this.mc.player.getCooldowns().isOnCooldown(var1);
   }
}
