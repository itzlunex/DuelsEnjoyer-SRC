package com.duelsenjoyer.client.util;

import com.duelsenjoyer.client.mixin.CameraAccessor;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class RaytraceUtil {
   private static final Minecraft f_b = Minecraft.getInstance();
   public static volatile float f_a = 70.0F;

   private RaytraceUtil() {
   }

   public static double[] a(Vec3 var0) {
      Camera var1 = f_b.gameRenderer.mainCamera();
      Vec3 var2 = ((CameraAccessor)var1).ismet$getPos();
      double var3 = Math.toRadians(var1.yRot());
      double var5 = Math.toRadians(var1.xRot());
      double var7 = var0.x - var2.x;
      double var9 = var0.y - var2.y;
      double var11 = var0.z - var2.z;
      double var13 = -Math.sin(var3) * Math.cos(var5);
      double var15 = -Math.sin(var5);
      double var17 = Math.cos(var3) * Math.cos(var5);
      double var19 = -Math.cos(var3);
      double var21 = -Math.sin(var3);
      double var23 = -var21 * var15;
      double var25 = var21 * var13 - var19 * var17;
      double var27 = var19 * var15;
      double var29 = var7 * var13 + var9 * var15 + var11 * var17;
      if (var29 <= 0.05) {
         return null;
      }

      double var31 = var7 * var19 + var11 * var21;
      double var33 = var7 * var23 + var9 * var25 + var11 * var27;
      int var35 = f_b.getWindow().getGuiScaledWidth();
      int var36 = f_b.getWindow().getGuiScaledHeight();
      double var37 = var36 / 2.0 / Math.tan(Math.toRadians(f_a) / 2.0);
      return new double[]{var35 / 2.0 + var31 / var29 * var37, var36 / 2.0 - var33 / var29 * var37};
   }
}
