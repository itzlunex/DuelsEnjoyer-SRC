package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.module.combat.MaceHelper;
import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.CombatTimingUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.List;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class AutoEat extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("hunger")
            .title("Eat at hunger")
            .description("Eats when your food bar is at or below this (20 = full, 1 drumstick = 2). Below 18 you stop regenerating health, below 7 you can't sprint.")
            .defaultValue(Integer.valueOf(16))
            .range(1, 19)
            .sliderRange(1, 19)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("on-low-health")
            .description("Also eats when your health is low and you are not full (eating keeps natural regeneration going).")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("health")
            .description("Health (in half hearts, 20 = full) at or below which it eats.")
            .defaultValue(Integer.valueOf(10))
            .range(1, 19)
            .sliderRange(1, 19)
            .visible(this.f_o::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoEat.I_a> f_q = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("prefer"))
                  .description(
                     "Saturation = food that keeps you full longest. Hunger = food that fills the bar most. Least Valuable = weakest food first, saves the good stuff."
                  ))
               .defaultValue(AutoEat.I_a.Saturation))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_r = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("blacklist")
            .title("Never eat")
            .description("Foods that are never eaten (bad effects, or items you want to keep for fights).")
            .defaultValue(
               Items.ROTTEN_FLESH,
               Items.SPIDER_EYE,
               Items.POISONOUS_POTATO,
               Items.PUFFERFISH,
               Items.CHICKEN,
               Items.SUSPICIOUS_STEW,
               Items.CHORUS_FRUIT,
               Items.GOLDEN_APPLE,
               Items.ENCHANTED_GOLDEN_APPLE
            )
            .filter((java.util.function.Predicate<Item>)var0 -> var0.components().has(DataComponents.FOOD))
            .build()
      );
   private final SettingGroup f_s = this.settings.createGroup("Behaviour");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("from-inventory")
            .description("If there is no food in your hotbar, temporarily swaps food from the inventory into your hand (and back).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-in-combat")
            .description("Does not start eating while you are fighting (you hit or got hurt recently).")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_v = this.f_s
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("combat-time")
            .description("Seconds after the last hit (dealt or taken) that still count as combat.")
            .defaultValue(Integer.valueOf(3))
            .range(1, 30)
            .sliderRange(1, 10)
            .visible(this.f_u::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_s
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("switch-back").description("Go back to the slot you had before eating.").defaultValue(true).build());
   private boolean f_x;
   private InteractionHand f_y;
   private int f_z = -1;
   private int f_A = -1;
   private int f_B = -1;
   private Item f_C = Items.AIR;
   private int f_D = -100000;
   private int f_E;
   private int f_F;
   private static final int f_G = 20;
   private int f_H = -100000;

   public AutoEat() {
      super(com.duelsenjoyer.client.module.Category.PLAYER, "auto-eat", "Eats automatically when your hunger (or health) is low, then switches back to your previous item.");
   }

   @Override
   public void onActivate() {
      this.f_x = false;
      this.f_z = -1;
      this.f_A = -1;
   }

   @Override
   public void onDeactivate() {
      if (this.f_x) {
         this.d();
      }
   }

   public boolean a() {
      return this.f_x;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      this.f_D = this.f_E;
   }

   private static boolean a(KeyMapping var0, com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      Key var2 = KeyMappingHelper.getBoundKeyOf(var0);
      if (var2 != null && var2.getValue() == var1.f_b) {
         return var1.f_a ? var2.getType() == Type.KEYBOARD : var2.getType() == Type.MOUSE;
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      if (var1.f_d == 1 && this.mc.player != null && this.mc.gui.screen() == null) {
         Options var2 = this.mc.options;
         boolean var3 = a(var2.keyUse, var1);
         boolean var4 = false;

         for (KeyMapping var8 : var2.keyHotbarSlots) {
            var4 |= a(var8, var1);
         }

         if (var3 || var4 || a(var2.keyAttack, var1) || a(var2.keySwapOffhand, var1) || a(var2.keyDrop, var1)) {
            this.f_H = this.f_E;
            if (this.f_x) {
               boolean var9 = this.f_z == -1 && this.f_A == -1 && this.f_y == InteractionHand.MAIN_HAND;
               if (!var3 || !var9) {
                  this.a(!var4);
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseScrollEvent var1) {
      if (this.mc.player != null && this.mc.gui.screen() == null) {
         this.f_H = this.f_E;
         if (this.f_x) {
            this.a(false);
         }
      }
   }

   private void a(boolean var1) {
      LocalPlayer var2 = this.mc.player;
      if (!var1) {
         this.f_z = -1;
      }

      if (var2 != null && this.mc.gameMode != null && var2.isUsingItem() && var2.getUseItem().has(DataComponents.FOOD)) {
         this.mc.gameMode.releaseUsingItem(var2);
      }

      this.d();
   }

   private boolean b() {
      return this.f_E - this.f_H < 20 || PlayerActionHelper.a(this.mc.options.keyUse) || PlayerActionHelper.a(this.mc.options.keyAttack);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      this.f_E++;
      if (var2 != null && this.mc.gameMode != null) {
         if (var2.hurtTime > 0 && var2.getLastDamageSource() != null && var2.getLastDamageSource().getEntity() != null) {
            this.f_D = this.f_E;
         }

         if (this.f_x) {
            this.c(var2);
         } else if (this.f_A != -1) {
            this.d(var2);
         } else if (--this.f_F <= 0
            && this.mc.gui.screen() == null
            && !var2.isCreative()
            && !var2.isSpectator()
            && !var2.isUsingItem()
            && this.a(var2)
            && !this.c()
            && !this.b()) {
            this.f_F = 5;
            this.b(var2);
         }
      } else {
         if (this.f_x || this.f_A != -1) {
            this.d();
         }
      }
   }

   private boolean c() {
      return this.f_u.get() && this.f_E - this.f_D < this.f_v.get() * 20;
   }

   private boolean a(LocalPlayer var1) {
      int var2 = var1.getFoodData().getFoodLevel();
      return var2 >= 20 ? false : var2 <= this.f_n.get() || this.f_o.get() && var1.getHealth() <= this.f_p.get().intValue();
   }

   private void b(LocalPlayer var1) {
      int var2 = this.e(var1);
      if (var2 != -1) {
         int var3 = var1.getInventory().getSelectedSlot();
         this.f_A = -1;
         if (var2 == 40 || CombatTimingUtil.a(this, 50, 2)) {
            if (var2 == 40) {
               this.f_y = InteractionHand.OFF_HAND;
            } else if (var2 == var3) {
               this.f_y = InteractionHand.MAIN_HAND;
            } else if (var2 < 9) {
               this.f_z = CombatTimingUtil.a(var3, var2);
               InventoryUtil.a(var2);
               this.f_y = InteractionHand.MAIN_HAND;
            } else {
               if (!PlayerActionHelper.a() || !InventoryUtil.a(var2, var3, ContainerInput.SWAP)) {
                  CombatTimingUtil.a(this);
                  return;
               }

               this.f_A = var2;
               this.f_B = var3;
               this.f_C = var1.getInventory().getItem(var2).getItem();
               this.f_y = InteractionHand.MAIN_HAND;
            }

            this.f_x = true;
         }
      }
   }

   private void c(LocalPlayer var1) {
      if (this.f_y == InteractionHand.MAIN_HAND && !CombatTimingUtil.a(this, 50, 2)) {
         this.f_z = -1;
         this.d();
      } else {
         ItemStack var2 = var1.getItemInHand(this.f_y);
         boolean var3 = var2.has(DataComponents.FOOD) && !this.f_r.get().contains(var2.getItem());
         if (var3 && (this.a(var1) || var1.isUsingItem()) && this.mc.gui.screen() == null) {
            com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, true);
            if (!var1.isUsingItem()) {
               FoodProperties var4 = (FoodProperties)var2.get(DataComponents.FOOD);
               if (var4 == null || !var1.canEat(var4.canAlwaysEat())) {
                  this.d();
                  return;
               }

               InteractionResult var5 = this.mc.gameMode.useItem(var1, this.f_y);
               if (!var5.consumesAction()) {
                  this.d();
               }
            }
         } else {
            this.d();
         }
      }
   }

   private void d() {
      this.f_x = false;
      boolean var1 = PlayerActionHelper.a(this.mc.options.keyUse);
      com.duelsenjoyer.client.util.EntityUtil.a(this.mc.options.keyUse, var1);
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.gameMode != null) {
         if (var2.isUsingItem() && !var1) {
            this.mc.gameMode.releaseUsingItem(var2);
         }

         this.d(var2);
         if (this.f_z != -1) {
            if (this.f_w.get() && CombatTimingUtil.a(this, 50) && !MaceHelper.g()) {
               InventoryUtil.a(this.f_z);
            }

            this.f_z = -1;
         }

         this.f_F = 10;
         CombatTimingUtil.a(this);
      } else {
         this.f_z = -1;
         this.f_A = -1;
         this.f_B = -1;
         CombatTimingUtil.a(this);
      }
   }

   private void d(LocalPlayer var1) {
      if (this.f_A != -1) {
         int var2 = this.f_B >= 0 ? this.f_B : var1.getInventory().getSelectedSlot();
         ItemStack var3 = var1.getInventory().getItem(var2);
         boolean var4 = var3.isEmpty() || var3.has(DataComponents.FOOD) || var3.is(Items.BOWL) || var3.is(Items.GLASS_BOTTLE);
         if (var4 && var1.getInventory().getItem(this.f_A).is(this.f_C)) {
            if (!PlayerActionHelper.a() || InventoryUtil.f_b.a() < 1) {
               return;
            }

            InventoryUtil.a(this.f_A, var2, ContainerInput.SWAP);
         }

         this.f_A = -1;
         this.f_B = -1;
      }
   }

   private int e(LocalPlayer var1) {
      if (this.a(var1.getOffhandItem())) {
         return 40;
      }

      int var2 = -1;
      double var3 = -1.0 / 0.0;
      int var5 = this.f_t.get() ? 35 : 8;

      for (int var6 = 0; var6 <= var5 && (var6 != 9 || var2 == -1); var6++) {
         ItemStack var7 = var1.getInventory().getItem(var6);
         if (this.a(var7)) {
            FoodProperties var8 = (FoodProperties)var7.get(DataComponents.FOOD);

            double var9 = switch ((AutoEat.I_a)this.f_q.get()) {
               case Saturation -> var8.saturation() + var8.nutrition() * 0.01;
               case Hunger -> var8.nutrition() + var8.saturation() * 0.01;
               case LeastValuable -> -(var8.nutrition() + var8.saturation());
            };
            if (var9 > var3) {
               var3 = var9;
               var2 = var6;
            }
         }
      }

      return var2;
   }

   private boolean a(ItemStack var1) {
      return !var1.isEmpty() && var1.has(DataComponents.FOOD) && !this.f_r.get().contains(var1.getItem());
   }

   public enum I_a {
      Saturation,
      Hunger,
      LeastValuable;
   }
}
