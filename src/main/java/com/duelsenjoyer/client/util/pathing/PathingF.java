package com.duelsenjoyer.client.util.pathing;

import com.duelsenjoyer.client.util.FriendsManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public final class PathingF {
   private static final Minecraft f_a = Minecraft.getInstance();

   private PathingF() {
   }

   public static Player a(double var0) {
      LocalPlayer var2 = f_a.player;
      if (var2 != null && f_a.level != null) {
         Player var3 = null;
         double var4 = var0 * var0;

         for (Player var7 : f_a.level.players()) {
            if (var7 != var2 && var7.isAlive() && !var7.isSpectator() && !FriendsManager.a(var7)) {
               double var8 = var7.distanceToSqr(var2);
               if (var8 <= var4) {
                  var4 = var8;
                  var3 = var7;
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   public static boolean a(float var0) {
      LocalPlayer var1 = f_a.player;
      return var1 != null && var1.getHealth() + var1.getAbsorptionAmount() <= var0;
   }

   public static boolean a() {
      LocalPlayer var0 = f_a.player;
      return var0 != null && (var0.isInLava() || PathingH.d(PathingD.a(var0)));
   }

   public static boolean b(double var0) {
      LocalPlayer var2 = f_a.player;
      return var2 != null && !var2.onGround() && var2.fallDistance > var0;
   }

   public static int b() {
      LocalPlayer var0 = f_a.player;
      return var0 == null ? 20 : var0.getFoodData().getFoodLevel();
   }
}
