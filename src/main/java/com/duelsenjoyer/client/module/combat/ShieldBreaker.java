package com.duelsenjoyer.client.module.combat;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ShieldBreaker extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<ShieldBreaker.I_a> f_q;
   private final Map<Integer, Long> f_r = new HashMap<>();
   private boolean f_s;
   private LivingEntity f_t;
   private long f_u;

   public ShieldBreaker() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "shield-breaker",
         "Breaks raised shields with an axe: any hit on a blocking opponent (your click, Kill Aura, Trigger Bot) becomes a silent axe hit that disables the shield for 5 seconds."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Automatic");
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("axe-from-inventory")
            .c("Axe From Inventory")
            .d("Also uses an axe from your main inventory (swapped in and back for the hit). Off = hotbar only.")
            .a(true)
            .a()
      );
      this.f_q = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("follow-up"))
                     .c("Follow-Up Hit"))
                  .d(
                     "After the shield is down: Off = nothing; Instant = hits again with your weapon right away (low damage, attack not recharged); When Charged = hits with your weapon as soon as it is recharged (only when Kill Aura / Trigger Bot are off, they do it themselves)."
                  ))
               .a(ShieldBreaker.I_a.WhenCharged))
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("rotate")
            .c("Silent Rotate")
            .d("Turns your head to the target (server only, camera stays) before automatic axe hits.")
            .a(true)
            .a()
      );
      this.f_m = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("auto-break")
            .c("Break By Itself")
            .d("Also breaks shields of blocking players in range without you clicking.")
            .a(false)
            .a()
      );
      this.f_n = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("range")
            .c("Range")
            .d("Max distance from your eyes to the opponent's hitbox for automatic breaks (blocks).")
            .a(Double.valueOf(3.0))
            .a(1.0, 4.5)
            .b(1.0, 4.5)
            .a(1)
            .a(() -> this.f_m.get())
            .c()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_r.clear();
      this.f_t = null;
      this.f_s = false;
   }

   @Override
   public void h() {
      this.f_r.clear();
      this.f_t = null;
      com.duelsenjoyer.client.util.RotationUtil.a(this);
   }

   @com.duelsenjoyer.client.event.EventHandler
   void a(com.duelsenjoyer.client.event.AttackEntityEvent var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.gameMode != null && var1.f_a instanceof LivingEntity var3) {
         if (CrystalHelper.a(var2.getMainHandItem()) > 0.0F) {
            this.b(var3);
         } else if (!this.f_s && !CrystalHelper.a() && !com.duelsenjoyer.client.util.FriendsManager.a(var3, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER) && this.a(var3)) {
            int var5 = this.a();
            if (var5 >= 0) {
               var1.a();
               this.a(var5, var3, false);
            }
         }
      }
   }

   private boolean a(LivingEntity var1) {
      if (var1 instanceof Player && CrystalHelper.a(var1)) {
         Long var2 = this.f_r.get(var1.getId());
         return var2 == null || var2 < com.duelsenjoyer.client.util.InventoryUtil.b();
      } else {
         return false;
      }
   }

   private void b(LivingEntity var1) {
      this.f_r.put(var1.getId(), com.duelsenjoyer.client.util.InventoryUtil.b() + 8L + (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()));
   }

   private void a(int var1, LivingEntity var2, boolean var3) {
      LocalPlayer var4 = this.f_a.player;
      this.f_s = true;

      try {
         boolean[] var5 = new boolean[1];
         CrystalHelper.a(() -> var5[0] = com.duelsenjoyer.client.util.InventoryUtil.a(var1, var4xx -> {
            this.f_a.gameMode.attack(var4, var2);
            if (var3) {
               com.duelsenjoyer.client.util.EntityUtil.a(var4);
            } else {
               com.duelsenjoyer.client.util.EntityUtil.a();
            }
         }));
         if (!var5[0]) {
            return;
         }

         this.b(var2);
         switch ((ShieldBreaker.I_a)this.f_q.get()) {
            case Instant:
               CrystalHelper.a(() -> CrystalHelper.a(var4, var2));
               break;
            case WhenCharged:
               this.f_t = var2;
               this.f_u = com.duelsenjoyer.client.util.InventoryUtil.b() + 80L;
         }
      } finally {
         this.f_s = false;
      }
   }

   private int a() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 == null) {
         return -1;
      }

      int var2 = var1.getInventory().getSelectedSlot();
      if (CrystalHelper.a(var1.getInventory().getItem(var2)) > 0.0F) {
         return var2;
      }

      com.duelsenjoyer.client.util.SlotRef var3 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> CrystalHelper.a(var0) > 0.0F, 0, 8);
      if (!var3.a() && this.f_p.get() && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         var3 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> CrystalHelper.a(var0) > 0.0F, 9, 35);
      }

      return var3.a() ? var3.h() : -1;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null && this.f_a.gameMode != null) {
         if (!this.f_r.isEmpty()) {
            long var3 = com.duelsenjoyer.client.util.InventoryUtil.b();
            Iterator var5 = this.f_r.entrySet().iterator();

            while (var5.hasNext()) {
               if ((Long)((Entry)var5.next()).getValue() < var3 - 200L) {
                  var5.remove();
               }
            }
         }

         if (!(this.f_a.gui.screen() instanceof AbstractContainerScreen) && !var2.isUsingItem() && !var2.isSpectator()) {
            this.a(var2);
            if (this.f_m.get()) {
               Player var11 = null;
               double var4 = 1.7976931348623157E308;

               for (Entity var7 : this.f_a.level.entitiesForRendering()) {
                  if (var7 instanceof Player var8 && CrystalHelper.a(var8, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, true, false, false, true) && this.a(var8)) {
                     double var9 = com.duelsenjoyer.client.util.RotationUtil.a(var8, 0.0);
                     if (var9 <= Math.min(this.f_n.get(), var2.entityInteractionRange()) && var9 < var4) {
                        var11 = var8;
                        var4 = var9;
                     }
                  }
               }

               if (var11 != null) {
                  int var12 = this.a();
                  if (var12 >= 0) {
                     Player var13 = var11;
                     this.b(var13);
                     Runnable var14 = () -> {
                        LocalPlayer var2x = this.f_a.player;
                        if (var2x != null
                           && this.f_a.gameMode != null
                           && var13.isAlive()
                           && !var13.isRemoved()
                           && !(com.duelsenjoyer.client.util.RotationUtil.a(var13, 0.0) > var2x.entityInteractionRange())) {
                           int var3x = this.a();
                           if (var3x >= 0) {
                              this.a(var3x, var13, true);
                           } else {
                              this.f_r.remove(var13.getId());
                           }
                        } else {
                           this.f_r.remove(var13.getId());
                        }
                     };
                     if (this.f_o.get()) {
                        com.duelsenjoyer.client.util.RotationUtil.a(
                           this,
                           com.duelsenjoyer.client.util.RotationUtil.a(var13, com.duelsenjoyer.client.util.RotationUtil.I_b.Closest, 0.0F, 0.0),
                           55,
                           com.duelsenjoyer.client.util.RotationUtil.I_f.f_a,
                           0.5F,
                           3,
                           var14
                        );
                     } else {
                        var14.run();
                     }
                  }
               }
            }
         }
      }
   }

   private void a(LocalPlayer var1) {
      LivingEntity var2 = this.f_t;
      if (var2 != null) {
         if (com.duelsenjoyer.client.util.InventoryUtil.b() > this.f_u
            || !var2.isAlive()
            || var2.isRemoved()
            || com.duelsenjoyer.client.util.RotationUtil.a(var2, 0.0) > var1.entityInteractionRange() + 1.0) {
            this.f_t = null;
         } else if (!a(KillAura.class) && !a(TriggerBot.class)) {
            ItemStack var3 = var1.getMainHandItem();
            if (CrystalHelper.a(var3) > 0.0F && !CrystalHelper.b(var3)) {
               this.f_t = null;
            } else if (!(CrystalHelper.c(var1) < 92.0F) && !(com.duelsenjoyer.client.util.RotationUtil.a(var2, 0.0) > var1.entityInteractionRange())) {
               this.f_t = null;
               this.f_s = true;

               try {
                  CrystalHelper.a(() -> CrystalHelper.a(var1, var2));
               } finally {
                  this.f_s = false;
               }
            }
         } else {
            this.f_t = null;
         }
      }
   }

   private static boolean a(Class<? extends com.duelsenjoyer.client.module.Module> var0) {
      com.duelsenjoyer.client.module.Module var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(var0);
      return var1 != null && var1.i();
   }

   public enum I_a {
      Off,
      Instant,
      WhenCharged;
   }
}
