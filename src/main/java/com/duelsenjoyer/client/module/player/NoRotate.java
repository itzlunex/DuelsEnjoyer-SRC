package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.ClientPlayerEntityAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class NoRotate extends com.duelsenjoyer.client.module.Module {
   private static NoRotate f_m;
   private static boolean f_n;
   private static float f_o;
   private static float f_p;
   private static final double f_q = 8.0;
   private static LocalPlayer f_r;
   private static boolean f_s;
   private static boolean f_t;
   private static double f_u;
   private static double f_v;
   private static double f_w;
   private final SettingGroup f_x = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y = this.f_x
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("teleports")
            .description("Keep your rotation when the server teleports you (lag-backs, /tpa, pearls). The new position is still applied.")
            .defaultValue(true)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z = this.f_x
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("rotate-packets")
            .title("Look commands")
            .description("Also keep your rotation when the server only turns your head (e.g. /rotate or plugins).")
            .defaultValue(true)
            .build()
      );

   public NoRotate() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "no-rotate",
         "Stops the server from turning your camera on teleports and lag-backs. The teleport itself is still confirmed, so nothing gets out of sync."
      );
      f_m = this;
   }

   public static void a(boolean var0) {
      f_n = false;
      f_t = false;
      NoRotate var1 = f_m;
      Minecraft var2 = Minecraft.getInstance();
      LocalPlayer var3 = var2.player;
      if (var1 != null && var3 != null) {
         boolean var4 = f_r != var3;
         if (!var0) {
            f_r = var3;
         }

         if (!var4) {
            f_t = !var0;
            f_u = var3.getX();
            f_v = var3.getY();
            f_w = var3.getZ();
            boolean var5 = var1.isActive() && var0 ? var1.f_z.get() : var1.f_y.get();
            if (var5 || !var0) {
               f_s = !var5;
               f_o = var3.getYRot();
               f_p = var3.getXRot();
               f_n = true;
            }
         }
      }
   }

   public static void a() {
      LocalPlayer var0 = Minecraft.getInstance().player;
      if (f_t && var0 != null) {
         f_t = false;
         com.duelsenjoyer.client.module.movement.NoPush.a(Math.sqrt(var0.distanceToSqr(f_u, f_v, f_w)));
      }

      if (f_n) {
         f_n = false;
         LocalPlayer var1 = Minecraft.getInstance().player;
         if (var1 != null) {
            if (!f_s || !(var1.distanceToSqr(f_u, f_v, f_w) > 64.0)) {
               float var2 = var1.getYRot();
               float var3 = var1.getXRot();
               if (var2 != f_o || var3 != f_p) {
                  var1.setYRot(f_o);
                  var1.setXRot(f_p);
                  var1.yRotO = f_o;
                  var1.xRotO = f_p;
                  var1.setYHeadRot(f_o);
                  ClientPlayerEntityAccessor var4 = (ClientPlayerEntityAccessor)var1;
                  var4.duelsenjoyer$setLastYawClient(var2);
                  var4.duelsenjoyer$setLastPitchClient(var3);
               }
            }
         }
      }
   }
}
