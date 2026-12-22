package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.KeyPressCountAccessor;
import com.duelsenjoyer.client.mixin.MinecraftClientAccessor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class GhostHand extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<GhostHand.I_a> f_n = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("works-with"))
                  .description(
                     "Empty Hand = only with an empty main hand (eating, pearls, building stay untouched). No Blocks = with anything except blocks (right-click with food/pearls may open a container instead). Anything = always."
                  ))
               .defaultValue(GhostHand.I_a.EmptyHand))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("swing").description("Swings your hand like a normal click.").defaultValue(true).build());

   public GhostHand() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "ghost-hand",
         "Open chests, shulkers, barrels and other containers through walls: right-click opens the first container along your view (within reach), even behind blocks."
      );
   }

   private boolean a(LocalPlayer var1) {
      return switch ((GhostHand.I_a)this.f_n.get()) {
         case EmptyHand -> var1.getMainHandItem().isEmpty();
         case NoBlocks -> !(var1.getMainHandItem().getItem() instanceof BlockItem) && !(var1.getOffhandItem().getItem() instanceof BlockItem);
         case Anything -> true;
      };
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      KeyPressCountAccessor var4 = (KeyPressCountAccessor)this.mc.options.keyUse;
      boolean var5 = var4.duelsenjoyer$getTimesPressed() > 0;
      if (var5
         && var2 != null
         && var3 != null
         && this.mc.gameMode != null
         && this.mc.gui.screen() == null
         && !var2.isShiftKeyDown()
         && !var2.isSpectator()
         && !var2.isUsingItem()) {
         if (this.a(var2)) {
            HitResult var6 = this.mc.hitResult;
            if (var6 == null || var6.getType() != Type.ENTITY) {
               if (!(var6 instanceof BlockHitResult var7 && var6.getType() == Type.BLOCK && a(var3, var7.getBlockPos()))) {
                  Vec3 var14 = var2.getEyePosition();
                  Vec3 var8 = var14.add(var2.getViewVector(1.0F).scale(var2.blockInteractionRange()));
                  BlockPos var9 = (BlockPos)BlockGetter.traverseBlocks(
                     var14, var8, var3, (var0, var1x) -> a(var0, var1x) ? var1x.immutable() : null, var0 -> null
                  );
                  if (var9 != null) {
                     Vec3 var10 = Vec3.atCenterOf(var9);
                     Direction var11 = Direction.getApproximateNearest(var14.x - var10.x, var14.y - var10.y, var14.z - var10.z);
                     BlockHitResult var12 = new BlockHitResult(
                        var10.add(var11.getStepX() * 0.5, var11.getStepY() * 0.5, var11.getStepZ() * 0.5), var11, var9, false
                     );
                     InteractionResult var13 = this.mc.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var12);
                     if (var13.consumesAction() && this.f_o.get()) {
                        com.duelsenjoyer.client.util.EntityUtil.a(var2, InteractionHand.MAIN_HAND);
                     }

                     var4.duelsenjoyer$setTimesPressed(0);
                     ((MinecraftClientAccessor)this.mc).ismet$setItemUseCooldown(4);
                  }
               }
            }
         }
      }
   }

   private static boolean a(ClientLevel var0, BlockPos var1) {
      BlockEntity var2 = var0.getBlockEntity(var1);
      return var2 instanceof BaseContainerBlockEntity || var2 instanceof EnderChestBlockEntity;
   }

   public enum I_a {
      EmptyHand,
      NoBlocks,
      Anything;
   }
}
