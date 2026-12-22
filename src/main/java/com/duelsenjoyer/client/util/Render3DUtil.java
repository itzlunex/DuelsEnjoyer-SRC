package com.duelsenjoyer.client.util;

import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.TextGizmo.Style;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class Render3DUtil {
   private Render3DUtil() {
   }

   private static void a(GizmoProperties var0, boolean var1) {
      if (var1) {
         var0.setAlwaysOnTop();
      }
   }

   public static void a(AABB var0, int var1, int var2, float var3, boolean var4) {
      GizmoStyle var5;
      if (var1 != 0 && var2 != 0) {
         var5 = GizmoStyle.strokeAndFill(var2, var3, var1);
      } else if (var1 != 0) {
         var5 = GizmoStyle.fill(var1);
      } else {
         if (var2 == 0) {
            return;
         }

         var5 = GizmoStyle.stroke(var2, var3);
      }

      a(Gizmos.cuboid(var0, var5), var4);
   }

   public static void a(Vec3 var0, Vec3 var1, int var2, float var3, boolean var4) {
      if (var2 >>> 24 != 0) {
         a(Gizmos.line(var0, var1, var2, var3), var4);
      }
   }

   public static void a(Vec3 var0, Vec3 var1, Vec3 var2, Vec3 var3, int var4, int var5, float var6, boolean var7) {
      GizmoStyle var8;
      if (var4 != 0 && var5 != 0) {
         var8 = GizmoStyle.strokeAndFill(var5, var6, var4);
      } else if (var4 != 0) {
         var8 = GizmoStyle.fill(var4);
      } else {
         if (var5 == 0) {
            return;
         }

         var8 = GizmoStyle.stroke(var5, var6);
      }

      a(Gizmos.rect(var0, var1, var2, var3, var8), var7);
   }

   public static void a(Vec3 var0, double var1, int var3, int var4, float var5, boolean var6) {
      Vec3 var7 = null;

      for (int var8 = 0; var8 <= var3; var8++) {
         double var9 = 6.283185307179586 * var8 / var3;
         Vec3 var11 = var0.add(Math.cos(var9) * var1, 0.0, Math.sin(var9) * var1);
         if (var7 != null) {
            a(var7, var11, var4, var5, var6);
         }

         var7 = var11;
      }
   }

   public static void a(String var0, Vec3 var1, int var2, float var3, boolean var4) {
      a(Gizmos.billboardText(var0, var1, Style.forColor(var2).withScale(var3)), var4);
   }

   public static AABB a(Entity var0, float var1) {
      return com.duelsenjoyer.client.module.combat.Hitboxes.a(var0, var1);
   }

   public static Vec3 b(Entity var0, float var1) {
      return var0.getPosition(var1);
   }
}
