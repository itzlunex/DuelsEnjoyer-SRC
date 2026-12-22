package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class Hitboxes extends com.duelsenjoyer.client.module.Module {
   private static Hitboxes f_m;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_s;

   public Hitboxes() {
      super(
         com.duelsenjoyer.client.module.Category.f_b,
         "hitboxes",
         "Makes other players' hitboxes bigger so they are easier to hit. Everything (F3+B, ESP, aim) uses the bigger box."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("expand")
            .d("Extra size on every side, in blocks. Servers check the real distance, so keep it small (0.1 - 0.3).")
            .a(Double.valueOf(0.15))
            .a(0.0, 1.0)
            .b(0.0, 0.6)
            .a(2)
            .c()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("players").d("Grow the hitboxes of other players.").a(true).a());
      this.f_p = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("mobs").d("Also grow the hitboxes of mobs and animals.").a(false).a());
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("only-with-weapon").d("Only while you hold a sword, axe, mace, spear or trident.").a(false).a()
      );
      this.f_r = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-hitbox").d("Draws the grown hitbox around players and mobs.").a(false).a());
      this.f_s = var1.a(new com.duelsenjoyer.client.setting.ColorSetting.I_a().b("color").d("Color of the shown hitbox.").a(255, 50, 50, 255).a(() -> this.f_r.get()).a());
   }

   private static Hitboxes a() {
      Hitboxes var0 = f_m;
      if (var0 == null) {
         var0 = f_m = com.duelsenjoyer.client.module.ModuleManager.a().a(Hitboxes.class);
      }

      return var0;
   }

   public static double a(Entity var0) {
      Hitboxes var1 = a();
      if (var1 != null && var1.i() && var0 != null && var0 instanceof LivingEntity && !(var0 instanceof ArmorStand)) {
         Minecraft var2 = Minecraft.getInstance();
         if (var0 != var2.player && var2.player != null && var0.level().isClientSide()) {
            if (var0 instanceof Player var3) {
               if (!var1.f_o.get() || com.duelsenjoyer.client.util.FriendsManager.a(var3, com.duelsenjoyer.client.util.FriendsManager.I_a.HITBOX)) {
                  return 0.0;
               }
            } else if (!var1.f_p.get()) {
               return 0.0;
            }

            return var1.f_q.get() && !a(var2.player) ? 0.0 : var1.f_n.get();
         } else {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public static float b(Entity var0) {
      return (float)a(var0);
   }

   public static AABB c(Entity var0) {
      double var1 = a(var0);
      AABB var3 = var0.getBoundingBox();
      return var1 > 0.0 ? var3.inflate(var1) : var3;
   }

   public static AABB a(Entity var0, float var1) {
      Vec3 var2 = var0.getPosition(var1);
      return c(var0).move(var2.x - var0.getX(), var2.y - var0.getY(), var2.z - var0.getZ());
   }

   public static boolean a(Player var0) {
      ItemStack var1 = var0.getMainHandItem();
      return var1.is(ItemTags.SWORDS) || var1.is(ItemTags.AXES) || var1.is(ItemTags.SPEARS) || var1.is(Items.MACE) || var1.is(Items.TRIDENT);
   }

   public static void a(Frustum var0, float var1) {
      Hitboxes var2 = a();
      Minecraft var3 = Minecraft.getInstance();
      if (var2 != null && var2.i() && var2.f_r.get() && var3.level != null) {
         GizmoStyle var4 = GizmoStyle.stroke(var2.f_s.get().b());
         LocalPlayer var5 = var3.player;
         GizmoStyle var6 = null;

         for (Entity var8 : var3.level.entitiesForRendering()) {
            if (var8 != var5 && !var8.isInvisible()) {
               boolean var9 = var8 instanceof Player var10 && com.duelsenjoyer.client.util.FriendsManager.g() && com.duelsenjoyer.client.util.FriendsManager.a().b(var10);
               if (var9 || !(a(var8) <= 0.0)) {
                  AABB var11 = a(var8, var1);
                  if (var0.isVisible(var11)) {
                     if (var9) {
                        if (var6 == null) {
                           var6 = GizmoStyle.stroke(com.duelsenjoyer.client.util.FriendsManager.f());
                        }

                        Gizmos.cuboid(var11, var6);
                     } else {
                        Gizmos.cuboid(var11, var4);
                     }
                  }
               }
            }
         }
      }
   }
}
