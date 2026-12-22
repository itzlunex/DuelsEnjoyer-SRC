package com.duelsenjoyer.client.module.combat;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class CrystalOptimizer extends com.duelsenjoyer.client.module.Module {
   private static CrystalOptimizer f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final Int2ObjectOpenHashMap<CrystalOptimizer.I_a> f_p = new Int2ObjectOpenHashMap();
   private ClientLevel f_q;
   private int f_r = -1;
   private long f_s;
   private int f_t = -1;
   private EndCrystal f_u;
   private long f_v;

   public CrystalOptimizer() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "crystal-optimizer",
         "Crystal Optimizer",
         "Crystals vanish the moment you hit them, so your next right click places a new one right away. Plus anti weakness. Vanilla actions only."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("instant-break")
            .title("Instant break")
            .description(
               "Removes a crystal on your screen the moment you hit it (if the hit can break it), so your next right click places a new one without waiting for your ping. Put back automatically if the server did not break it."
            )
            .defaultValue(true)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("anti-weakness")
            .title("Anti weakness")
            .description(
               "With Weakness your hand does no damage to crystals: switches to your best hotbar weapon, hits one tick later (the server needs that tick) and switches back the tick after."
            )
            .defaultValue(true)
            .build()
      );
   }

   private static CrystalOptimizer c() {
      CrystalOptimizer var0 = f_m != null ? f_m : com.duelsenjoyer.client.module.ModuleManager.a().a(CrystalOptimizer.class);
      return var0 != null && var0.isActive() ? var0 : null;
   }

   @Override
   public void onDeactivate() {
      this.a(true);
      if (this.f_r >= 0 && this.mc.player != null && this.mc.player.getInventory().getSelectedSlot() == this.f_t) {
         com.duelsenjoyer.client.util.InventoryUtil.a(this.f_r);
      }

      this.f_r = -1;
      this.f_u = null;
   }

   public static boolean a() {
      CrystalOptimizer var0 = c();
      return var0 != null && var0.f_o.get();
   }

   public static boolean b() {
      CrystalOptimizer var0 = c();
      return var0 != null && (var0.f_u != null || var0.f_r >= 0);
   }

   public static boolean a(LocalPlayer var0, float var1, float var2, Entity var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var4.level != null && var3 != null) {
         Vec3 var5 = var0.getEyePosition();
         double var6 = var0.entityInteractionRange();
         AABB var8 = var3.getBoundingBox();
         Vec3 var9 = com.duelsenjoyer.client.util.RotationUtil.d(var1, var2);
         Vec3 var10 = var5.add(var9.scale(var6));
         Vec3 var11 = var8.contains(var5) ? var5 : (Vec3)var8.clip(var5, var10).orElse(null);
         if (var11 == null) {
            return false;
         }

         BlockHitResult var12 = var4.level.clip(new ClipContext(var5, var5.add(var9.scale(var0.blockInteractionRange())), Block.OUTLINE, Fluid.NONE, var0));
         return var12.getType() == Type.MISS || var12.getLocation().distanceToSqr(var5) >= var11.distanceToSqr(var5);
      } else {
         return false;
      }
   }

   public static boolean a(Player var0, Entity var1) {
      CrystalOptimizer var2 = c();
      Minecraft var3 = Minecraft.getInstance();
      if (!(var2 != null && var1 instanceof EndCrystal var4) || var0 != var3.player || !var2.f_o.get()) {
         return false;
      } else {
         if (var2.f_u != null) {
            return true;
         }

         if (var0.hasEffect(MobEffects.WEAKNESS) && !(a(var0) > 0.0) && !a(var0.getMainHandItem())) {
            int var5 = a(var0.getInventory());
            if (var5 < 0) {
               return false;
            }

            if (var2.f_r < 0 || var0.getInventory().getSelectedSlot() != var2.f_t) {
               var2.f_r = var0.getInventory().getSelectedSlot();
            }

            var2.f_t = var5;
            var2.f_u = var4;
            var2.f_v = com.duelsenjoyer.client.util.InventoryUtil.b() + 1L;
            com.duelsenjoyer.client.util.InventoryUtil.a(var5);
            return true;
         } else {
            return false;
         }
      }
   }

   public static void b(Player var0, Entity var1) {
      CrystalOptimizer var2 = c();
      Minecraft var3 = Minecraft.getInstance();
      if (var2 != null && var0 == var3.player && var3.level != null) {
         if (var2.f_n.get() && var1 instanceof EndCrystal var4 && !var4.isRemoved() && var2.a(var3.player, var4)) {
            if (var2.f_q != var3.level) {
               var2.f_p.clear();
               var2.f_q = var3.level;
            }

            long var5 = com.duelsenjoyer.client.util.InventoryUtil.b() + (long)Math.ceil(com.duelsenjoyer.client.util.RotationUtil.v()) + 10L;
            var2.f_p.put(var4.getId(), new CrystalOptimizer.I_a(var4.getUUID(), var4.getX(), var4.getY(), var4.getZ(), var4.showsBottom(), var5));
            var3.level.removeEntity(var4.getId(), RemovalReason.KILLED);
         }
      }
   }

   private boolean a(LocalPlayer var1, EndCrystal var2) {
      if (this.mc.gameMode == null || this.mc.gameMode.getPlayerMode() == GameType.SPECTATOR) {
         return false;
      }

      if (a((Player)var1) <= 0.0 && !a(var1.getMainHandItem())) {
         return false;
      }

      double var3 = var1.entityInteractionRange();
      return var2.getBoundingBox().distanceToSqr(var1.getEyePosition()) <= var3 * var3;
   }

   private static double a(Player var0) {
      return var0.getAttributeValue(Attributes.ATTACK_DAMAGE);
   }

   private static boolean a(ItemStack var0) {
      return var0.is(ItemTags.SWORDS) || var0.is(ItemTags.AXES) || var0.is(Items.MACE) || var0.is(Items.TRIDENT);
   }

   private static int a(Inventory var0) {
      int var1 = -1;
      int var2 = 0;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.getItem(var3);
         int var5 = var4.is(ItemTags.SWORDS) ? 3 : (var4.is(ItemTags.AXES) ? 2 : (!var4.is(Items.MACE) && !var4.is(Items.TRIDENT) ? 0 : 1));
         if (var5 > var2) {
            var2 = var5;
            var1 = var3;
         }
      }

      return var1;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (var1.f_a instanceof ClientboundRemoveEntitiesPacket var2) {
         IntList var4 = var2.entityIds();
         this.mc.execute(() -> {
            if (!this.f_p.isEmpty()) {
               for (int var2x = 0; var2x < var4.size(); var2x++) {
                  this.f_p.remove(var4.getInt(var2x));
               }
            }
         });
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null) {
         if (this.f_q != this.mc.level) {
            this.f_p.clear();
            this.f_q = this.mc.level;
         }

         this.a(false);
         this.a(var2);
      }
   }

   private void a(LocalPlayer var1) {
      long var2 = com.duelsenjoyer.client.util.InventoryUtil.b();
      if ((this.f_u != null || this.f_r >= 0) && var1.getInventory().getSelectedSlot() != this.f_t) {
         this.f_u = null;
         this.f_r = -1;
      } else if (this.f_u == null) {
         if (this.f_r >= 0 && var2 >= this.f_s) {
            int var5 = this.f_r;
            this.f_r = -1;
            com.duelsenjoyer.client.util.InventoryUtil.a(var5);
         }
      } else if (var2 >= this.f_v) {
         EndCrystal var4 = this.f_u;
         this.f_u = null;
         this.f_s = var2 + 1L;
         if (this.mc.gameMode != null
            && this.mc.gui.screen() == null
            && !var1.isUsingItem()
            && var4.isAlive()
            && !var4.isRemoved()
            && a(var1, com.duelsenjoyer.client.util.RotationUtil.f_g, com.duelsenjoyer.client.util.RotationUtil.f_h, var4)) {
            this.mc.gameMode.attack(var1, var4);
            com.duelsenjoyer.client.util.EntityUtil.a(var1);
         }
      }
   }

   private void a(boolean var1) {
      if (!this.f_p.isEmpty()) {
         ClientLevel var2 = this.mc.level;
         long var3 = com.duelsenjoyer.client.util.InventoryUtil.b();
         ObjectIterator var5 = this.f_p.int2ObjectEntrySet().fastIterator();

         while (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            CrystalOptimizer.I_a var7 = (CrystalOptimizer.I_a)var6.getValue();
            if (var1 || var3 >= var7.f) {
               int var8 = var6.getIntKey();
               var5.remove();
               if (var2 != null && var2 == this.f_q && var2.getEntity(var8) == null) {
                  EndCrystal var9 = new EndCrystal(var2, var7.b, var7.c, var7.d);
                  var9.setId(var8);
                  var9.setUUID(var7.a);
                  var9.setShowBottom(var7.e);
                  var2.addEntity(var9);
               }
            }
         }
      }
   }

   private record I_a(UUID a, double b, double c, double d, boolean e, long f) {
   }
}
