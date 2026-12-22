package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class AnchorHelper extends CrystalCombatUtil {
   public AnchorHelper() {
      super(
         "auto-cart",
         "Auto Cart",
         "Shoot your bow and it instantly works out where the arrow flies, then places a rail and a TNT minecart on that path so your arrow sets it off. Needs a Flame bow (only burning arrows blow up a TNT cart)."
      );
   }

   @Override
   protected CrystalCombatUtil.I_b a(LocalPlayer var1, com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var2) {
      if (var2.f_a instanceof ServerboundPlayerActionPacket var3 && var3.getAction() == Action.RELEASE_USE_ITEM) {
         ItemStack var9 = var1.getUseItem();
         if (var1.isUsingItem() && var9.is(Items.BOW)) {
            float var5 = BowItem.getPowerForTime(var1.getTicksUsingItem());
            if (var5 < 0.1F) {
               return null;
            }

            Vec3 var6 = var1.getDeltaMovement();
            Vec3 var7 = a(a(), b()).scale(var5 * 3.0F).add(var6.x, var1.onGround() ? 0.0 : var6.y, var6.z);
            Vec3 var8 = new Vec3(var1.getX(), var1.getEyeY() - 0.10000000149011612, var1.getZ());
            return new CrystalCombatUtil.I_b(var8, var7, a(var9) || var1.isOnFire());
         } else {
            return null;
         }
      } else {
         return null;
      }
   }
}
