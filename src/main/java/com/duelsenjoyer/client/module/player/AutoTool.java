package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.module.combat.SilentAim;
import com.duelsenjoyer.client.module.combat.CrystalHelper;
import com.duelsenjoyer.client.module.combat.WallHits;
import com.duelsenjoyer.client.module.combat.WebHit;
import com.duelsenjoyer.client.module.combat.KillAura;
import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.CombatTimingUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoTool extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("switch-back").description("Go back to the slot you had before once you stop mining.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<AutoTool.I_a> f_o = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("prefer"))
                  .description("Speed = always the fastest tool. Silk Touch / Fortune = a tool with that enchantment wins if it can mine the block properly."))
               .defaultValue(AutoTool.I_a.Speed))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("anti-break")
            .title("Save tools")
            .description("Never uses a tool that is about to break (also switches away from your held tool if it is).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-durability")
            .description("Durability points a tool must keep.")
            .defaultValue(Integer.valueOf(10))
            .range(1, 200)
            .sliderRange(1, 50)
            .visible(this.f_p::get)
            .build()
      );
   private int f_r = -1;
   private BlockPos f_s;
   private int f_t = -1;
   private int f_u;

   public AutoTool() {
      super(com.duelsenjoyer.client.module.Category.PLAYER, "auto-tool", "Automatically holds the best hotbar tool while you mine a block and switches back afterwards.");
   }

   @Override
   public void onActivate() {
      this.f_r = -1;
      this.f_s = null;
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         boolean var3 = this.mc.gui.screen() == null
            && !var2.isCreative()
            && !var2.isSpectator()
            && this.mc.options.keyAttack.isDown()
            && this.mc.hitResult instanceof BlockHitResult var4
            && var4.getType() == Type.BLOCK
            && !this.a(var2);
         if (!var3) {
            this.f_s = null;
            if (!this.mc.gameMode.isDestroying()) {
               this.a();
            }
         } else {
            BlockPos var7 = ((BlockHitResult)this.mc.hitResult).getBlockPos();
            if (!var7.equals(this.f_s) || --this.f_u <= 0) {
               this.f_s = var7.immutable();
               this.f_u = 10;
               BlockState var8 = this.mc.level.getBlockState(var7);
               this.f_t = !var8.isAir() && !(var8.getDestroySpeed(this.mc.level, var7) < 0.0F) ? this.a(var8) : -1;
            }

            int var9 = var2.getInventory().getSelectedSlot();
            if (this.f_t != -1 && this.f_t != var9) {
               if (!CombatTimingUtil.a(this, 20, 2)) {
                  return;
               }

               int var6 = CombatTimingUtil.a(var9, this.f_t);
               if (this.f_r == -1) {
                  this.f_r = var6;
               }

               InventoryUtil.a(this.f_t);
            } else if (this.f_r != -1) {
               CombatTimingUtil.a(this, 20, 2);
            }
         }
      }
   }

   private boolean a(LocalPlayer var1) {
      return !WallHits.c(this.mc.hitResult) && !WebHit.c(this.mc.hitResult) ? CrystalHelper.b(var1.getMainHandItem()) && (SilentAim.a() != null || KillAura.a() != null) : true;
   }

   private void a() {
      if (this.f_r != -1 && this.mc.player != null && this.f_n.get() && this.f_r != this.mc.player.getInventory().getSelectedSlot() && CombatTimingUtil.a(this, 20)) {
         InventoryUtil.a(this.f_r);
      }

      this.f_r = -1;
      CombatTimingUtil.a(this);
   }

   private int a(BlockState var1) {
      LocalPlayer var2 = this.mc.player;
      int var3 = var2.getInventory().getSelectedSlot();
      double var4 = this.a(var2.getInventory().getItem(var3), var1);
      int var6 = -1;
      double var7 = var4;
      if (var4 < 0.0) {
         var7 = -1.0;
      }

      for (int var9 = 0; var9 < 9; var9++) {
         if (var9 != var3) {
            double var10 = this.a(var2.getInventory().getItem(var9), var1);
            if (var10 > var7 + 0.001) {
               var7 = var10;
               var6 = var9;
            }
         }
      }

      return var6;
   }

   private double a(ItemStack var1, BlockState var2) {
      if (var1.isEmpty()) {
         return 1.0 + (var2.requiresCorrectToolForDrops() ? 0.0 : 1000.0);
      }

      if (this.f_p.get() && var1.isDamageableItem() && PlayerActionHelper.a(var1) <= this.f_q.get()) {
         return -1.0;
      }

      double var3 = var1.getDestroySpeed(var2);
      if (var3 > 1.0) {
         int var5 = PlayerActionHelper.a(var1, Enchantments.EFFICIENCY);
         if (var5 > 0) {
            var3 += var5 * var5 + 1;
         }
      }

      boolean var8 = !var2.requiresCorrectToolForDrops() || var1.isCorrectToolForDrops(var2);
      double var6 = var3 + (var8 ? 1000.0 : 0.0);
      if (var8 && var3 > 1.0) {
         if (this.f_o.get() == AutoTool.I_a.SilkTouch && PlayerActionHelper.a(var1, Enchantments.SILK_TOUCH) > 0) {
            var6 += 10000.0;
         } else if (this.f_o.get() == AutoTool.I_a.Fortune) {
            var6 += 10000.0 * PlayerActionHelper.a(var1, Enchantments.FORTUNE) / 3.0;
         }
      }

      return var3 <= 1.0 && !var1.isDamageableItem() ? 1.0 + (var8 ? 1000.0 : 0.0) : var6;
   }

   public enum I_a {
      Speed,
      SilkTouch,
      Fortune;
   }
}
