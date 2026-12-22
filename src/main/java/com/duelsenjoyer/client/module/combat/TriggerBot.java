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
         com.duelsenjoyer.client.module.Category.f_b,
         "trigger-bot",
         "Trigger Bot",
         "Hits the enemy in your crosshair as soon as your attack is charged, after a short random reaction delay like a human."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Targets");
      this.f_m = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("activation"))
                     .c("Activation"))
                  .d(
                     "Always = hits on its own. Hold Left Click / Hold Right Click / Hold Key = only hits while you hold that button (your attack / use binding or the key below)."
                  ))
               .a(TriggerBot.I_a.Always))
            .a()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.KeybindSetting.I_a()
            .b("hold-key")
            .c("Hold Key")
            .d("Trigger Bot only hits while this key or mouse button is held.")
            .a(com.duelsenjoyer.client.util.Keybind.a())
            .a(() -> this.f_m.get() == TriggerBot.I_a.HoldKey)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("attack-at")
            .c("Attack At Charge %")
            .d("Hits when your attack charge reaches this percent. 100 = full damage.")
            .a(Integer.valueOf(100))
            .a(50, 100)
            .b(50, 100)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("reaction-delay")
            .c("Reaction Delay")
            .d("Wait between 'target in crosshair and charged' and the hit. Each hit picks a random delay inside the span.")
            .a(30.0, 90.0)
            .b(0.0, 500.0)
            .c(0.0, 300.0)
            .a("ms")
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("crits-only")
            .c("Only Critical Hits")
            .d("Only hits while you are falling, so every hit is a critical hit (jump to attack).")
            .a(false)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("only-with-weapon")
            .c("Only With Weapon")
            .d("Only while you hold a sword, axe, mace, spear or trident.")
            .a(true)
            .a(() -> !this.f_s.get())
            .a()
      );
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("only-with-items")
            .c("Only With Chosen Items")
            .d("Only hits while your main hand holds one of the items in the list below (replaces 'Only With Weapon').")
            .a(false)
            .a()
      );
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.ItemListSetting.I_a()
            .b("items")
            .c("Items")
            .d("Trigger Bot only hits while you hold one of these items.")
            .a(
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
            .a(() -> this.f_s.get())
            .a()
      );
      this.f_u = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("silent-aim-target")
            .c("Use Silent Aim Target")
            .d("Also hits the Silent Aim target when your server-side head points at it, even if your crosshair is next to it.")
            .a(true)
            .a()
      );
      this.f_v = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("pause-while-using")
            .c("Pause While Using Items")
            .d("No hits while you eat, drink, block or draw a bow.")
            .a(true)
            .a()
      );
      this.f_w = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("players").c("Players").d("Hit players (never friends).").a(true).a());
      this.f_x = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("hostiles").c("Hostile Mobs").d("Hit hostile mobs.").a(false).a());
      this.f_y = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("animals").c("Animals").d("Hit animals and other passive mobs.").a(false).a());
      this.f_z = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("invisibles").c("Invisible").d("Also hit invisible targets.").a(true).a());
   }

   @Override
   public void g() {
      this.f_A = null;
      this.f_B = 0L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null
         && this.f_a.level != null
         && this.f_a.gameMode != null
         && !var2.isSpectator()
         && var2.isAlive()
         && (this.f_a.gui.screen() == null || this.f_a.gui.screen() instanceof ChatScreen)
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
               this.f_B = var4 + this.f_p.e();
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

      boolean var2 = ((KeyPressCountAccessor)this.f_a.options.keyUse).duelsenjoyer$getTimesPressed() > 0 || this.f_a.options.keyUse.isDown();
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
         case HoldLeftClick -> this.f_a.options.keyAttack.isDown();
         case HoldRightClick -> this.f_a.options.keyUse.isDown();
         case HoldKey -> this.f_n.get().g();
      };
   }

   private boolean b(LocalPlayer var1) {
      return this.f_s.get() ? this.f_t.get().contains(var1.getMainHandItem().getItem()) : !this.f_r.get() || CrystalHelper.b(var1.getMainHandItem());
   }

   private LivingEntity c(LocalPlayer var1) {
      if (WebHit.b(this.f_a.hitResult) instanceof EntityHitResult var2 && var2.getEntity() instanceof LivingEntity var3 && this.a(var3)) {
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
