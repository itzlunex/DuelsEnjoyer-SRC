package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.phys.Vec3;

public final class CombatTargetHelper extends CrystalCombatUtil {
   public CombatTargetHelper() {
      super(
         "xbow-cart",
         "Xbow Cart",
         "Shoot a loaded crossbow and it instantly places a rail and a TNT minecart where the arrow will fly, like Auto Cart. The arrow must burn to set the cart off (vanilla: a normal arrow only breaks it)."
      );
   }

   @Override
   protected CrystalCombatUtil.I_b a(LocalPlayer var1, com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var2) {
      if (!(var2.f_a instanceof ServerboundUseItemPacket var3)) {
         return null;
      } else {
         ItemStack var8 = var1.getItemInHand(var3.hand());
         if (var8.is(Items.CROSSBOW) && CrossbowItem.isCharged(var8)) {
            ChargedProjectiles var5 = (ChargedProjectiles)var8.get(DataComponents.CHARGED_PROJECTILES);
            if (var5 != null && !var5.contains(Items.FIREWORK_ROCKET)) {
               Vec3 var6 = a(var3.yRot(), var3.xRot()).scale(3.1500000953674316);
               Vec3 var7 = new Vec3(var1.getX(), var1.getEyeY() - 0.10000000149011612, var1.getZ());
               return new CrystalCombatUtil.I_b(var7, var6, a(var8) || var1.isOnFire());
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }
}
