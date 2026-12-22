package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.BreakProgressAccessor;
import com.duelsenjoyer.client.mixin.ClientPlayerInteractionManagerAccessor;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;

public final class FastBreak extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.RangeSetting f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Delay between blocks")
            .description("Ticks to wait after a block broke before mining the next one, random inside the span. Vanilla = 5, 0 = none.")
            .defaultValue(0.0, 0.0)
            .range(0.0, 5.0)
            .sliderRange(0.0, 5.0)
            .unit("ticks")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("finish-early")
            .description("Sends 'block broken' before the crack animation is full. A vanilla server accepts it from 70% on.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("finish-at")
            .description(
               "Progress in % at which the block is broken. Lower = faster; below ~78% a lag spike can make the server refuse it - then the block flickers back and breaks a moment later when the server's own timer is done."
            )
            .defaultValue(Integer.valueOf(85))
            .range(70, 100)
            .sliderRange(70, 100)
            .visible(this.f_o::get)
            .build()
      );
   private int f_q;
   private int f_r;

   public FastBreak() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "fast-break",
         "Mine faster: no pause between blocks and (optionally) blocks break a bit before the crack animation finishes - still accepted by the server."
      );
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      MultiPlayerGameMode var2 = this.mc.gameMode;
      if (var2 != null && this.mc.player != null) {
         ClientPlayerInteractionManagerAccessor var3 = (ClientPlayerInteractionManagerAccessor)var2;
         int var4 = var3.ismet$getBlockBreakingCooldown();
         if (var4 > this.f_q) {
            this.f_r = this.f_n.randomInt();
         }

         if (var4 > this.f_r) {
            var4 = this.f_r;
            var3.ismet$setBlockBreakingCooldown(var4);
         }

         this.f_q = var4;
         if (this.f_o.get() && var2.isDestroying() && !this.mc.player.isCreative()) {
            BreakProgressAccessor var5 = (BreakProgressAccessor)var2;
            float var6 = var5.duelsenjoyer$getBreakProgress();
            if (var6 < 1.0F && var6 >= this.f_p.get().intValue() / 100.0F) {
               var5.duelsenjoyer$setBreakProgress(1.0F);
            }
         }
      }
   }
}
