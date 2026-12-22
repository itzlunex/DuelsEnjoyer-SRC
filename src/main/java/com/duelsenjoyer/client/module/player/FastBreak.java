package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.BreakProgressAccessor;
import com.duelsenjoyer.client.mixin.ClientPlayerInteractionManagerAccessor;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;

public final class FastBreak extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.RangeSetting f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("delay")
            .c("Delay between blocks")
            .d("Ticks to wait after a block broke before mining the next one, random inside the span. Vanilla = 5, 0 = none.")
            .a(0.0, 0.0)
            .b(0.0, 5.0)
            .c(0.0, 5.0)
            .a("ticks")
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("finish-early")
            .d("Sends 'block broken' before the crack animation is full. A vanilla server accepts it from 70% on.")
            .a(true)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("finish-at")
            .d(
               "Progress in % at which the block is broken. Lower = faster; below ~78% a lag spike can make the server refuse it - then the block flickers back and breaks a moment later when the server's own timer is done."
            )
            .a(Integer.valueOf(85))
            .a(70, 100)
            .b(70, 100)
            .a(this.f_o::get)
            .a()
      );
   private int f_q;
   private int f_r;

   public FastBreak() {
      super(
         com.duelsenjoyer.client.module.Category.f_c,
         "fast-break",
         "Mine faster: no pause between blocks and (optionally) blocks break a bit before the crack animation finishes - still accepted by the server."
      );
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      MultiPlayerGameMode var2 = this.f_a.gameMode;
      if (var2 != null && this.f_a.player != null) {
         ClientPlayerInteractionManagerAccessor var3 = (ClientPlayerInteractionManagerAccessor)var2;
         int var4 = var3.ismet$getBlockBreakingCooldown();
         if (var4 > this.f_q) {
            this.f_r = this.f_n.e();
         }

         if (var4 > this.f_r) {
            var4 = this.f_r;
            var3.ismet$setBlockBreakingCooldown(var4);
         }

         this.f_q = var4;
         if (this.f_o.get() && var2.isDestroying() && !this.f_a.player.isCreative()) {
            BreakProgressAccessor var5 = (BreakProgressAccessor)var2;
            float var6 = var5.duelsenjoyer$getBreakProgress();
            if (var6 < 1.0F && var6 >= this.f_p.get().intValue() / 100.0F) {
               var5.duelsenjoyer$setBreakProgress(1.0F);
            }
         }
      }
   }
}
