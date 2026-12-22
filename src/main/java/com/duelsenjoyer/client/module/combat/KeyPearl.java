package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class KeyPearl extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<KeyPearl.I_a> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;

   public KeyPearl() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "key-pearl",
         "Key Pearl",
         "Bind a key: one press throws an ender pearl (from hotbar, offhand or inventory) and switches back. Your camera does not move."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_m = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("direction"))
                     .c("Throw Direction"))
                  .d("Crosshair = where you look. Down = straight down at your feet. Escape = away from the closest enemy, upward for distance."))
               .a(KeyPearl.I_a.Crosshair))
            .a()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("escape-angle")
            .c("Escape Angle")
            .d("Escape: how steep upward the pearl is thrown in degrees (about 30-40 = farthest).")
            .a(Double.valueOf(35.0))
            .a(0.0, 80.0)
            .b(0.0, 80.0)
            .a(0)
            .a(() -> this.f_m.get() == KeyPearl.I_a.Escape)
            .c()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("from-inventory")
            .c("Pearls From Inventory")
            .d("Also uses pearls from your main inventory when there are none in the hotbar (swapped in and back).")
            .a(true)
            .a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      try {
         this.a();
      } finally {
         this.m();
      }
   }

   private void a() {
      LocalPlayer var1 = this.f_a.player;
      if (var1 != null && this.f_a.gameMode != null && !var1.isSpectator()) {
         com.duelsenjoyer.client.util.SlotRef var2 = this.b();
         if (!var2.a()) {
            this.c("No ender pearls" + (this.f_o.get() ? "." : " in your hotbar."));
         } else {
            ItemStack var3 = var1.getInventory().getItem(var2.h());
            if (!var1.getCooldowns().isOnCooldown(var3)) {
               float[] var4 = this.a(var1);
               com.duelsenjoyer.client.util.RotationUtil.a(var4[0], var4[1], () -> {
                  LocalPlayer var1x = this.f_a.player;
                  if (var1x != null && this.f_a.gameMode != null) {
                     com.duelsenjoyer.client.util.SlotRef var2x = this.b();
                     if (var2x.a() && !var1x.getCooldowns().isOnCooldown(var1x.getInventory().getItem(var2x.h()))) {
                        com.duelsenjoyer.client.util.InventoryUtil.b(var2x.h(), var2xx -> {
                           this.f_a.gameMode.useItem(var1x, var2xx);
                           com.duelsenjoyer.client.util.EntityUtil.a(var1x, var2xx);
                        });
                     }
                  }
               });
            }
         }
      }
   }

   private com.duelsenjoyer.client.util.SlotRef b() {
      com.duelsenjoyer.client.util.SlotRef var1 = com.duelsenjoyer.client.util.InventoryUtil.a(Items.ENDER_PEARL);
      if (!var1.a() && this.f_o.get() && com.duelsenjoyer.client.util.InventoryUtil.i()) {
         var1 = com.duelsenjoyer.client.util.InventoryUtil.a(var0 -> var0.is(Items.ENDER_PEARL), 9, 35);
      }

      return var1;
   }

   private float[] a(LocalPlayer var1) {
      return switch ((KeyPearl.I_a)this.f_m.get()) {
         case Crosshair -> new float[]{var1.getYRot(), var1.getXRot()};
         case Down -> new float[]{var1.getYRot(), 90.0F};
         case Escape -> {
            Player var2 = null;
            double var3 = 1.7976931348623157E308;

            for (Entity var6 : this.f_a.level.entitiesForRendering()) {
               if (var6 instanceof Player var7 && CrystalHelper.a(var7, com.duelsenjoyer.client.util.FriendsManager.I_a.PROJECTILES, true, false, false, true)) {
                  double var8 = var7.distanceToSqr(var1);
                  if (var8 < var3) {
                     var3 = var8;
                     var2 = var7;
                  }
               }
            }

            float var10 = var1.getYRot();
            if (var2 != null) {
               float[] var11 = com.duelsenjoyer.client.util.RotationUtil.a(var1.getEyePosition(), var2.getEyePosition());
               var10 = var11[0] + 180.0F;
            }

            yield new float[]{var10, -this.f_n.get().floatValue()};
         }
      };
   }

   public enum I_a {
      Crosshair,
      Down,
      Escape;
   }
}
