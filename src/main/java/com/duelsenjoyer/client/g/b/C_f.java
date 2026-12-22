package com.duelsenjoyer.client.g.b;

import com.duelsenjoyer.client.g.C_o;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public final class C_f {
   private static final Minecraft f_a = Minecraft.getInstance();

   private C_f() {
   }

   public static Player a(double var0) {
      LocalPlayer var2 = f_a.player;
      if (var2 != null && f_a.level != null) {
         Player var3 = null;
         double var4 = var0 * var0;

         for (Player var7 : f_a.level.players()) {
            if (var7 != var2 && var7.isAlive() && !var7.isSpectator() && !C_o.a(var7)) {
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
      return var0 != null && (var0.isInLava() || C_h.d(C_d.a(var0)));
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
