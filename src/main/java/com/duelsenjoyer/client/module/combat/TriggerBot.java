package com.duelsenjoyer.client.module.combat;

import com.duelsenjoyer.client.mixin.KeyPressCountAccessor;
import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;

public final class TriggerBot extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<TriggerBot.I_a> f_m;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o;
   private final com.duelsenjoyer.client.setting.RangeSetting f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private LivingEntity f_A;
   private long f_B;

   public TriggerBot() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "trigger-bot",
         "Trigger Bot",
         "Hits the enemy in your crosshair as soon as your attack is charged, after a short random reaction delay like a human."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Targets");
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("activation"))
                     .title("Activation"))
                  .description(
                     "Always = hits on its own. Hold Left Click / Hold Right Click / Hold Key = only hits while you hold that button (your attack / use binding or the key below)."
                  ))
               .defaultValue(TriggerBot.I_a.Always))
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("hold-key")
            .title("Hold Key")
            .description("Trigger Bot only hits while this key or mouse button is held.")
            .defaultValue(com.duelsenjoyer.client.util.Keybind.a())
            .visible(() -> this.f_m.get() == TriggerBot.I_a.HoldKey)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("attack-at")
            .title("Attack At Charge %")
            .description("Hits when your attack charge reaches this percent. 100 = full damage.")
            .defaultValue(Integer.valueOf(100))
            .range(50, 100)
            .sliderRange(50, 100)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("reaction-delay")
            .title("Reaction Delay")
            .description("Wait between 'target in crosshair and charged' and the hit. Each hit picks a random delay inside the span.")
            .defaultValue(30.0, 90.0)
            .range(0.0, 500.0)
            .sliderRange(0.0, 300.0)
            .unit("ms")
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("crits-only")
            .title("Only Critical Hits")
            .description("Only hits while you are falling, so every hit is a critical hit (jump to attack).")
            .defaultValue(false)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-with-weapon")
            .title("Only With Weapon")
            .description("Only while you hold a sword, axe, mace, spear or trident.")
            .defaultValue(true)
            .visible(() -> !this.f_s.get())
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-with-items")
            .title("Only With Chosen Items")
            .description("Only hits while your main hand holds one of the items in the list below (replaces 'Only With Weapon').")
            .defaultValue(false)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("items")
            .title("Items")
            .description("Trigger Bot only hits while you hold one of these items.")
            .defaultValue(
               Items.WOODEN_SWORD,
               Items.STONE_SWORD,
               Items.COPPER_SWORD,
               Items.IRON_SWORD,
               Items.GOLDEN_SWORD,
               Items.DIAMOND_SWORD,
               Items.NETHERITE_SWORD,
               Items.WOODEN_AXE,
               Items.STONE_AXE,
               Items.COPPER_AXE,
               Items.IRON_AXE,
               Items.GOLDEN_AXE,
               Items.DIAMOND_AXE,
               Items.NETHERITE_AXE,
               Items.MACE
            )
            .visible(() -> this.f_s.get())
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("silent-aim-target")
            .title("Use Silent Aim Target")
            .description("Also hits the Silent Aim target when your server-side head points at it, even if your crosshair is next to it.")
            .defaultValue(true)
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("pause-while-using")
            .title("Pause While Using Items")
            .description("No hits while you eat, drink, block or draw a bow.")
            .defaultValue(true)
            .build()
      );
      this.f_w = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("players").title("Players").description("Hit players (never friends).").defaultValue(true).build());
      this.f_x = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hostiles").title("Hostile Mobs").description("Hit hostile mobs.").defaultValue(false).build());
      this.f_y = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("animals").title("Animals").description("Hit animals and other passive mobs.").defaultValue(false).build());
      this.f_z = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("invisibles").title("Invisible").description("Also hit invisible targets.").defaultValue(true).build());
   }

   @Override
   public void onActivate() {
      this.f_A = null;
      this.f_B = 0L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.level != null
         && this.mc.gameMode != null
         && !var2.isSpectator()
         && var2.isAlive()
         && (this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen)
         && (!this.f_v.get() || !OffhandUse.b(var2))
         && this.a()
         && this.b(var2)) {
         LivingEntity var3 = this.c(var2);
         if (var3 != null
            && !(CrystalHelper.c(var2) < (this.f_q.get() ? Math.max(92, this.f_o.get()) : this.f_o.get()))
            && (!this.f_q.get() || CrystalHelper.a(var2) && var2.getDeltaMovement().y < 0.0)) {
            long var4 = System.currentTimeMillis();
            if (this.f_A != var3) {
               this.f_A = var3;
               this.f_B = var4 + this.f_p.randomInt();
            }

            if (var4 >= this.f_B) {
               if (!this.a(var2)) {
                  this.f_A = null;
                  CrystalHelper.a(var2, var3);
               }
            }
         } else {
            this.f_A = null;
         }
      } else {
         this.f_A = null;
      }
   }

   private boolean a(LocalPlayer var1) {
      if (var1.isUsingItem()) {
         return false;
      }

      boolean var2 = ((KeyPressCountAccessor)this.mc.options.keyUse).duelsenjoyer$getTimesPressed() > 0 || this.mc.options.keyUse.isDown();
      return var2 && (a(var1, var1.getOffhandItem()) || a(var1, var1.getMainHandItem()));
   }

   private static boolean a(LocalPlayer var0, ItemStack var1) {
      if (var1.isEmpty() || var0.getCooldowns().isOnCooldown(var1)) {
         return false;
      }

      if (var1.has(DataComponents.BLOCKS_ATTACKS)) {
         return true;
      }

      FoodProperties var2 = (FoodProperties)var1.get(DataComponents.FOOD);
      return var2 != null ? var0.canEat(var2.canAlwaysEat()) : var1.has(DataComponents.CONSUMABLE);
   }

   private boolean a() {
      return switch ((TriggerBot.I_a)this.f_m.get()) {
         case Always -> true;
         case HoldLeftClick -> this.mc.options.keyAttack.isDown();
         case HoldRightClick -> this.mc.options.keyUse.isDown();
         case HoldKey -> this.f_n.get().g();
      };
   }

   private boolean b(LocalPlayer var1) {
      return this.f_s.get() ? this.f_t.get().contains(var1.getMainHandItem().getItem()) : !this.f_r.get() || CrystalHelper.b(var1.getMainHandItem());
   }

   private LivingEntity c(LocalPlayer var1) {
      if (WebHit.b(this.mc.hitResult) instanceof EntityHitResult var2 && var2.getEntity() instanceof LivingEntity var3 && this.a(var3)) {
         return var3;
      } else {
         if (this.f_u.get()) {
            LivingEntity var5 = SilentAim.a();
            double var6 = var1.entityInteractionRange();
            if (var5 != null
               && this.a(var5)
               && com.duelsenjoyer.client.util.RotationUtil.a(var5, 0.0) <= var6
               && com.duelsenjoyer.client.util.RotationUtil.a(var5, var6, Hitboxes.a(var5))) {
               return var5;
            }
         }

         return null;
      }
   }

   private boolean a(Entity var1) {
      return CrystalHelper.a(var1, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, this.f_w.get(), this.f_x.get(), this.f_y.get(), this.f_z.get());
   }

   public enum I_a {
      Always,
      HoldLeftClick,
      HoldRightClick,
      HoldKey;
   }
}
