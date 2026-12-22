package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class OffhandUse extends com.duelsenjoyer.client.module.Module {
   private static OffhandUse f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;

   public OffhandUse() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "offhand-use",
         "Offhand Use",
         "Hit while you use your offhand: shield held up, eating a gapple or drinking from the offhand no longer blocks your attacks (vanilla throws those clicks away)."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("while-blocking").title("While Blocking").description("Attack while a shield in your offhand is up.").defaultValue(true).build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("while-eating")
            .title("While Eating / Drinking")
            .description("Attack while you eat or drink something from your offhand (gapple, potion).")
            .defaultValue(true)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("other-items")
            .title("Other Offhand Items")
            .description("Attack while using any other offhand item (bow, crossbow, trident, spyglass...).")
            .defaultValue(false)
            .build()
      );
      this.chatFeedback = false;
   }

   private static OffhandUse a() {
      OffhandUse var0 = f_m;
      return var0 != null ? var0 : com.duelsenjoyer.client.module.ModuleManager.a().a(OffhandUse.class);
   }

   public static boolean a(LocalPlayer var0) {
      OffhandUse var1 = a();
      if (var1 != null && var1.isActive() && var0 != null && var0.isUsingItem() && var0.getUsedItemHand() == InteractionHand.OFF_HAND) {
         ItemStack var2 = var0.getUseItem();
         if (var2.isEmpty()) {
            return false;
         } else if (var2.has(DataComponents.BLOCKS_ATTACKS)) {
            return var1.f_n.get();
         } else {
            return var2.has(DataComponents.CONSUMABLE) ? var1.f_o.get() : var1.f_p.get();
         }
      } else {
         return false;
      }
   }

   public static boolean b(LocalPlayer var0) {
      return var0 != null && var0.isUsingItem() && !a(var0);
   }

   public static boolean a(HitResult var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0.getType() != Type.BLOCK ? true : WebHit.a(var0) != null || WallHits.b(var0) != null || com.duelsenjoyer.client.module.utility.AutoMace.a(var0) != null;
      }
   }
}
