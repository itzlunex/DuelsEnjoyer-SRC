package com.duelsenjoyer.client.module.combat;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public abstract class CrystalCombatUtil extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 0.0625;
   private static final double f_n = 0.7625;
   private static final int f_o = 60;
   private final com.duelsenjoyer.client.setting.Setting<CrystalCombatUtil.I_a> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private CrystalCombatUtil.I_b f_v;
   private long f_w;

   protected CrystalCombatUtil(String var1, String var2, String var3) {
      super(com.duelsenjoyer.client.module.Category.COMBAT, var1, var2, var3);
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.getDefaultGroup();
      this.f_p = var4.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("rail-type"))
                     .title("Rail Type"))
                  .description("Which rail is placed under the TNT cart. Any = the first rail found in your hotbar / inventory."))
               .defaultValue(CrystalCombatUtil.I_a.Any))
            .build()
      );
      this.f_q = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("safe-cart")
            .title("Safe Cart")
            .description("Also places a block between you and the rail / cart as cover against the explosion (never on the arrow's path).")
            .defaultValue(true)
            .build()
      );
      this.f_r = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-near-enemy")
            .title("Only Near Enemy")
            .description("Only places the cart when an enemy player is near the arrow's path (no cart for every random shot).")
            .defaultValue(true)
            .build()
      );
      this.f_s = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("enemy-range")
            .title("Enemy Range")
            .description("How close (blocks) an enemy has to be to the cart spot.")
            .defaultValue(Double.valueOf(4.0))
            .range(1.0, 8.0)
            .sliderRange(1.0, 8.0)
            .decimalPlaces(1)
            .visible(this.f_r::get)
            .build()
      );
      this.f_t = var4.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("min-distance")
            .title("Min Distance")
            .description("Never places the cart closer to you than this (blocks), so you are not standing in the blast.")
            .defaultValue(Double.valueOf(2.5))
            .range(0.0, 4.0)
            .sliderRange(0.0, 4.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_u = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hints")
            .title("Hints")
            .description("Short message above the hotbar when something is missing (rail, TNT cart, Flame) or no spot was found.")
            .defaultValue(true)
            .build()
      );
      this.chatFeedback = false;
   }

   protected abstract CrystalCombatUtil.I_b a(LocalPlayer var1, com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var2);

   @Override
   public void onActivate() {
      this.f_v = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.isSameThread()) {
         CrystalCombatUtil.I_b var3 = this.a(var2, var1);
         if (var3 != null) {
            this.f_v = var3;
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PlayerPre var1) {
      CrystalCombatUtil.I_b var2 = this.f_v;
      this.f_v = null;
      LocalPlayer var3 = this.mc.player;
      if (var2 != null && var3 != null && this.mc.level != null && this.mc.gameMode != null) {
         try {
            this.a(var3, this.mc.level, var2);
         } catch (RuntimeException var5) {
         }
      }
   }

   protected static Vec3 a(float var0, float var1) {
      float var2 = 0.017453292F;
      return new Vec3(-Mth.sin(var0 * var2) * Mth.cos(var1 * var2), -Mth.sin(var1 * var2), Mth.cos(var0 * var2) * Mth.cos(var1 * var2));
   }

   protected static boolean a(ItemStack var0) {
      for (Holder var2 : var0.getEnchantments().keySet()) {
         if (var2.is(Enchantments.FLAME)) {
            return true;
         }
      }

      return false;
   }

   private static List<Vec3> a(ClientLevel var0, LocalPlayer var1, CrystalCombatUtil.I_b var2) {
      ArrayList var3 = new ArrayList();
      Vec3 var4 = var2.a();
      Vec3 var5 = var2.b();
      var3.add(var4);

      for (int var6 = 0; var6 < 60; var6++) {
         Vec3 var7 = var4.add(var5);
         BlockHitResult var8 = var0.clip(new ClipContext(var4, var7, Block.COLLIDER, Fluid.NONE, var1));
         if (var8.getType() != Type.MISS) {
            var3.add(var8.getLocation());
            break;
         }

         var4 = var7;
         var3.add(var4);
         if (var0.getBlockState(BlockPos.containing(var4)).getFluidState().isEmpty()) {
            var5 = var5.scale(0.99);
         } else {
            var5 = var5.scale(0.6);
         }

         var5 = var5.add(0.0, -0.05, 0.0);
      }

      return var3;
   }

   private void a(LocalPlayer var1, ClientLevel var2, CrystalCombatUtil.I_b var3) {
      int var4 = this.a(var1);
      int var5 = a(Items.TNT_MINECART);
      if (var4 >= 0 && var5 >= 0) {
         if (!var3.c()) {
            this.a("Cart: the arrow does not burn (Flame) - a normal arrow only breaks the TNT cart");
         }

         List var6 = a(var2, var1, var3);
         Vec3 var7 = var1.getEyePosition();
         double var8 = var1.blockInteractionRange();
         ArrayList var10 = new ArrayList();

         for (Player var12 : var2.players()) {
            if (var12 != var1 && var12.isAlive() && CrystalHelper.a(var12, com.duelsenjoyer.client.util.FriendsManager.I_a.TRIGGER, true, false, false, true)) {
               var10.add(var12);
            }
         }

         BlockPos var31 = null;
         double var32 = 1.7976931348623157E308;
         int var14 = -1;

         for (int var15 = 0; var15 + 1 < var6.size(); var15++) {
            Vec3 var16 = (Vec3)var6.get(var15);
            Vec3 var17 = (Vec3)var6.get(var15 + 1);
            int var18 = Mth.floor(Math.min(var16.x, var17.x));
            int var19 = Mth.floor(Math.max(var16.x, var17.x));
            int var20 = Mth.floor(Math.min(var16.y, var17.y)) - 1;
            int var21 = Mth.floor(Math.max(var16.y, var17.y));
            int var22 = Mth.floor(Math.min(var16.z, var17.z));
            int var23 = Mth.floor(Math.max(var16.z, var17.z));

            for (int var24 = var18; var24 <= var19; var24++) {
               for (int var25 = var20; var25 <= var21; var25++) {
                  for (int var26 = var22; var26 <= var23; var26++) {
                     AABB var27 = new AABB(var24 + 0.01, var25 + 0.0625, var26 + 0.01, var24 + 0.99, var25 + 0.7625, var26 + 0.99);
                     if (var27.contains(var16) || !var27.clip(var16, var17).isEmpty()) {
                        BlockPos var28 = new BlockPos(var24, var25, var26);
                        if (this.a(var2, var1, var28, var7, var8)) {
                           double var29 = this.a(var28, var7, var10);
                           if (var29 < var32) {
                              var32 = var29;
                              var31 = var28;
                              var14 = var15;
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var31 == null) {
            this.a("Cart: no free spot on the arrow's path in reach");
         } else {
            BlockPos var33 = var31.below();
            boolean var34 = var2.getBlockState(var31).is(BlockTags.RAILS);
            if (!var34) {
               BlockHitResult var35 = new BlockHitResult(new Vec3(var31.getX() + 0.5, var31.getY(), var31.getZ() + 0.5), Direction.UP, var33, false);
               if (!this.a(var1, var4, var35)) {
                  return;
               }
            }

            BlockHitResult var36 = new BlockHitResult(new Vec3(var31.getX() + 0.5, var31.getY() + 0.1, var31.getZ() + 0.5), Direction.UP, var31, false);
            this.a(var1, var5, var36);
            if (this.f_q.get()) {
               this.a(var1, var2, var31, var7, var8, var6, var14);
            }
         }
      } else {
         this.a(var4 < 0 ? "Cart: no rail in your inventory" : "Cart: no TNT minecart in your inventory");
      }
   }

   private boolean a(ClientLevel var1, LocalPlayer var2, BlockPos var3, Vec3 var4, double var5) {
      BlockState var7 = var1.getBlockState(var3);
      boolean var8 = var7.is(BlockTags.RAILS);
      if (!var8 && !var7.canBeReplaced()) {
         return false;
      }

      if (!var8 && !var1.getBlockState(var3.below()).isFaceSturdy(var1, var3.below(), Direction.UP)) {
         return false;
      }

      Vec3 var9 = new Vec3(var3.getX() + 0.5, var3.getY(), var3.getZ() + 0.5);
      if (var4.distanceTo(var9) > var5 - 0.1) {
         return false;
      }

      if (Math.sqrt(new AABB(var3).distanceToSqr(var2.position())) < this.f_t.get()) {
         return false;
      }

      AABB var10 = new AABB(var3);

      for (Entity var12 : var1.getEntities(var2, var10)) {
         if (var12 instanceof AbstractMinecart) {
            return false;
         }
      }

      return !var2.getBoundingBox().intersects(var10);
   }

   private double a(BlockPos var1, Vec3 var2, List<Player> var3) {
      Vec3 var4 = new Vec3(var1.getX() + 0.5, var1.getY() + 0.4, var1.getZ() + 0.5);
      double var5 = 1.7976931348623157E308;

      for (Player var8 : var3) {
         var5 = Math.min(var5, Math.sqrt(var8.getBoundingBox().distanceToSqr(var4)));
      }

      if (this.f_r.get()) {
         return var5 <= this.f_s.get() ? var5 : 1.7976931348623157E308;
      } else {
         return var5 < 1.7976931348623157E308 ? var5 : 100.0 - var4.distanceTo(var2);
      }
   }

   private void a(LocalPlayer var1, ClientLevel var2, BlockPos var3, Vec3 var4, double var5, List<Vec3> var7, int var8) {
      int var9 = this.b(var1);
      if (var9 < 0) {
         this.a("Safe Cart: no block to place as cover");
      } else {
         Vec3 var10 = new Vec3(var1.getX() - (var3.getX() + 0.5), 0.0, var1.getZ() - (var3.getZ() + 0.5));
         Direction var11 = Direction.getApproximateNearest(var10.x, 0.0, var10.z);
         BlockPos[] var12 = new BlockPos[]{
            var3.relative(var11), var3.relative(var11).above(), var3.relative(var11.getClockWise()), var3.relative(var11.getCounterClockWise())
         };

         for (BlockPos var16 : var12) {
            if (var2.getBlockState(var16).canBeReplaced() && !var1.getBoundingBox().intersects(new AABB(var16)) && !a(var7, new AABB(var16).inflate(0.05))) {
               BlockHitResult var17 = a(var2, var16, var4, var5);
               if (var17 != null && this.a(var1, var9, var17)) {
                  return;
               }
            }
         }
      }
   }

   private static boolean a(List<Vec3> var0, AABB var1) {
      for (int var2 = 0; var2 + 1 < var0.size(); var2++) {
         Vec3 var3 = (Vec3)var0.get(var2);
         Vec3 var4 = (Vec3)var0.get(var2 + 1);
         if (var1.contains(var3) || var1.clip(var3, var4).isPresent()) {
            return true;
         }
      }

      return false;
   }

   private static BlockHitResult a(ClientLevel var0, BlockPos var1, Vec3 var2, double var3) {
      for (Direction var8 : new Direction[]{Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.UP}) {
         BlockPos var9 = var1.relative(var8);
         BlockState var10 = var0.getBlockState(var9);
         if (!var10.isAir() && !var10.canBeReplaced() && !var10.getShape(var0, var9).isEmpty()) {
            Direction var11 = var8.getOpposite();
            Vec3 var12 = Vec3.atCenterOf(var9).add(var11.getStepX() * 0.5, var11.getStepY() * 0.5, var11.getStepZ() * 0.5);
            if (var2.distanceTo(var12) <= var3 - 0.1) {
               return new BlockHitResult(var12, var11, var9, false);
            }
         }
      }

      return null;
   }

   private boolean a(LocalPlayer var1, int var2, BlockHitResult var3) {
      boolean[] var4 = new boolean[1];
      com.duelsenjoyer.client.util.InventoryUtil.a(var2, var4x -> {
         InteractionResult var5 = this.mc.gameMode.useItemOn(var1, var4x, var3);
         if (var5.consumesAction()) {
            com.duelsenjoyer.client.util.EntityUtil.a(var1, var4x);
            var4[0] = true;
         }
      });
      return var4[0];
   }

   private int a(LocalPlayer var1) {
      CrystalCombatUtil.I_a var2 = this.f_p.get();

      Item var3 = switch (var2) {
         case Any -> null;
         case Rail -> Items.RAIL;
         case PoweredRail -> Items.POWERED_RAIL;
         case DetectorRail -> Items.DETECTOR_RAIL;
         case ActivatorRail -> Items.ACTIVATOR_RAIL;
      };
      if (var3 != null) {
         return a(var3);
      }

      for (Item var7 : new Item[]{Items.RAIL, Items.POWERED_RAIL, Items.DETECTOR_RAIL, Items.ACTIVATOR_RAIL}) {
         int var8 = a(var7);
         if (var8 >= 0) {
            return var8;
         }
      }

      return -1;
   }

   private static int a(Item var0) {
      LocalPlayer var1 = Minecraft.getInstance().player;
      if (var1 == null) {
         return -1;
      }

      for (int var2 = 0; var2 <= 35; var2++) {
         if (var1.getInventory().getItem(var2).is(var0)) {
            return var2;
         }
      }

      return var1.getOffhandItem().is(var0) ? 40 : -1;
   }

   private int b(LocalPlayer var1) {
      int var2 = a(Items.OBSIDIAN);
      if (var2 >= 0) {
         return var2;
      }

      for (int var3 = 0; var3 <= 35; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4.getItem() instanceof BlockItem var5
            && var5.getBlock().defaultBlockState().isCollisionShapeFullBlock(this.mc.level, BlockPos.ZERO)
            && !var5.getBlock().defaultBlockState().is(BlockTags.RAILS)
            && !var4.is(Items.TNT)) {
            return var3;
         }
      }

      return -1;
   }

   protected void a(String var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_u.get() && var2 - this.f_w >= 2000L && this.mc.gui != null) {
         this.f_w = var2;
         this.mc.gui.hud.setOverlayMessage(Component.literal(com.duelsenjoyer.client.Lang.a(var1)).withStyle(ChatFormatting.GOLD), false);
      }
   }

   protected static float a() {
      return com.duelsenjoyer.client.util.RotationUtil.f_g;
   }

   protected static float b() {
      return com.duelsenjoyer.client.util.RotationUtil.f_h;
   }

   public enum I_a {
      Any,
      Rail,
      PoweredRail,
      DetectorRail,
      ActivatorRail;
   }

   protected record I_b(Vec3 a, Vec3 b, boolean c) {
   }
}
