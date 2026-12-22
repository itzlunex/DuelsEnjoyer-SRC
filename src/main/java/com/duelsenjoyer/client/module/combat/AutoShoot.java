package com.duelsenjoyer.client.module.combat;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

public final class AutoShoot extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 3;
   private final com.duelsenjoyer.client.setting.Setting<AutoShoot.I_a> f_n;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_o;
   private final com.duelsenjoyer.client.setting.RangeSetting f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private int f_t = -1;
   private boolean f_u;
   private int f_v = -1;
   private int f_w = -1;

   public AutoShoot() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "auto-shoot",
         "Auto Shoot",
         "While you hold the key with a bow, it draws and shoots by itself again and again. Only normal shots: real draw and release like a player."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description("Hold Right Click = while you hold your use button. Hold Key = while you hold the key below."))
               .defaultValue(AutoShoot.I_a.HoldRightClick))
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("hold-key")
            .title("Hold Key")
            .description("Key you hold to shoot (Hold Key).")
            .defaultValue(com.duelsenjoyer.client.util.Keybind.a())
            .visible(() -> this.f_n.get() == AutoShoot.I_a.HoldKey)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("draw-time")
            .title("Draw Time")
            .description("How long the bow is drawn before each shot (random inside the span). 3 = shortest draw the server still shoots, 20 = full power.")
            .defaultValue(20.0, 21.0)
            .range(3.0, 40.0)
            .sliderRange(3.0, 30.0)
            .unit("ticks")
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("crossbow").title("Crossbow").description("Also works with a crossbow: loads it fully, then fires.").defaultValue(false).build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("switch-to-bow")
            .title("Switch To Bow")
            .description("Selects a bow from your hotbar when you hold the key without one.")
            .defaultValue(false)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("switch-back")
            .title("Switch Back")
            .description("Goes back to your old slot when you let go of the key.")
            .defaultValue(true)
            .visible(this.f_r::get)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.f_t = -1;
      this.f_u = false;
      this.f_v = -1;
      this.f_w = -1;
   }

   @Override
   public void onDeactivate() {
      this.e();
      this.c();
      com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         if (this.mc.gui.screen() != null || !var2.isAlive() || var2.isSpectator()) {
            this.e();
         } else if (!this.b()) {
            this.e();
            this.f_t = -1;
            if (!var2.isUsingItem()) {
               this.c();
            }
         } else {
            InteractionHand var3 = this.a(var2);
            if (var3 == null) {
               if (this.f_r.get() && !var2.isUsingItem()) {
                  int var7 = this.b(var2);
                  if (var7 >= 0 && com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 30, 4)) {
                     if (this.f_v < 0) {
                        this.f_v = var2.getInventory().getSelectedSlot();
                     }

                     this.f_w = var7;
                     com.duelsenjoyer.client.util.InventoryUtil.a(var7);
                  }
               }
            } else {
               if (this.f_w >= 0) {
                  com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 30, 4);
               }

               ItemStack var4 = var2.getItemInHand(var3);
               boolean var5 = var4.getItem() instanceof CrossbowItem;
               if (var2.isUsingItem()) {
                  if (var2.getUsedItemHand() == var3) {
                     int var6;
                     if (var5) {
                        var6 = CrossbowItem.getChargeDuration(var4, var2) + 1;
                     } else {
                        if (this.f_t < 0) {
                           this.f_t = Math.max(3, this.f_p.randomInt());
                        }

                        var6 = this.f_t;
                     }

                     if (var2.getTicksUsingItem() >= var6) {
                        this.e();
                        this.mc.gameMode.releaseUsingItem(var2);
                        this.f_t = -1;
                     } else {
                        this.d();
                     }
                  }
               } else {
                  this.f_t = -1;
                  if (var5 && CrossbowItem.isCharged(var4) || !var2.getProjectile(var4).isEmpty() || var2.hasInfiniteMaterials()) {
                     this.mc.gameMode.useItem(var2, var3);
                     if (var2.isUsingItem()) {
                        this.d();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean b() {
      return switch ((AutoShoot.I_a)this.f_n.get()) {
         case HoldRightClick -> a();
         case HoldKey -> this.f_o.get().g();
      };
   }

   private boolean a(ItemStack var1) {
      return var1.getItem() instanceof BowItem || this.f_q.get() && var1.getItem() instanceof CrossbowItem;
   }

   private InteractionHand a(LocalPlayer var1) {
      if (this.a(var1.getMainHandItem())) {
         return InteractionHand.MAIN_HAND;
      } else {
         return this.a(var1.getOffhandItem()) && !com.duelsenjoyer.client.util.BlockUseUtil.a(var1.getMainHandItem()) ? InteractionHand.OFF_HAND : null;
      }
   }

   private int b(LocalPlayer var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.getInventory().getItem(var2).getItem() instanceof BowItem) {
            return var2;
         }
      }

      if (this.f_q.get()) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (var1.getInventory().getItem(var3).getItem() instanceof CrossbowItem) {
               return var3;
            }
         }
      }

      return -1;
   }

   private void c() {
      LocalPlayer var1 = this.mc.player;
      if (this.f_v >= 0 && var1 != null && this.f_s.get() && var1.getInventory().getSelectedSlot() == this.f_w) {
         com.duelsenjoyer.client.util.InventoryUtil.a(this.f_v);
      }

      if (this.f_v >= 0 || this.f_w >= 0) {
         com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
      }

      this.f_v = -1;
      this.f_w = -1;
   }

   private void d() {
      if (this.f_n.get() == AutoShoot.I_a.HoldKey && !this.f_u) {
         com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, true);
         this.f_u = true;
      }
   }

   private void e() {
      if (this.f_u) {
         this.f_u = false;
         com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, a());
      }
   }

   static boolean a() {
      Minecraft var0 = Minecraft.getInstance();
      Key var1 = KeyMappingHelper.getBoundKeyOf(var0.options.keyUse);
      if (var1 == null || var1.getValue() == InputConstants.UNKNOWN.getValue()) {
         return false;
      } else {
         return var1.getType() == Type.MOUSE
            ? com.duelsenjoyer.client.util.EntityUtil.b(var1.getValue())
            : var1.getType() == Type.KEYBOARD && com.duelsenjoyer.client.util.EntityUtil.a(var1.getValue());
      }
   }

   public enum I_a {
      HoldRightClick,
      HoldKey;
   }
}
