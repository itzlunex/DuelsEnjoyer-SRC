package com.duelsenjoyer.client.util;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.FireChargeItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DragonEggBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.GrindstoneBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LoomBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class BlockUseUtil {
   private static final ClassValue<Boolean> f_a = new ClassValue<Boolean>() {
      @Override
      protected Boolean computeValue(Class<?> var1) {
         try {
            return var1.getMethod("use", Level.class, Player.class, InteractionHand.class).getDeclaringClass() != Item.class;
         } catch (ReflectiveOperationException | LinkageError var3) {
            return false;
         }
      }
   };

   private BlockUseUtil() {
   }

   public static boolean a(BlockState var0) {
      Block var1 = var0.getBlock();
      return var0.hasBlockEntity()
         || var1 instanceof DoorBlock
         || var1 instanceof TrapDoorBlock
         || var1 instanceof FenceGateBlock
         || var1 instanceof ButtonBlock
         || var1 instanceof LeverBlock
         || var1 instanceof BedBlock
         || var1 instanceof CraftingTableBlock
         || var1 instanceof AnvilBlock
         || var1 instanceof NoteBlock
         || var1 instanceof DiodeBlock
         || var1 instanceof CakeBlock
         || var1 instanceof GrindstoneBlock
         || var1 instanceof StonecutterBlock
         || var1 instanceof LoomBlock
         || var1 instanceof CartographyTableBlock
         || var1 instanceof DragonEggBlock
         || var1 instanceof RespawnAnchorBlock && (Integer)var0.getValue(RespawnAnchorBlock.CHARGE) > 0;
   }

   public static boolean a(ItemStack var0) {
      return !var0.isEmpty()
         && (
            var0.getItem() instanceof BlockItem
               || var0.getItem() instanceof FlintAndSteelItem
               || var0.getItem() instanceof FireChargeItem
               || var0.has(DataComponents.CONSUMABLE)
               || var0.has(DataComponents.BLOCKS_ATTACKS)
               || var0.has(DataComponents.KINETIC_WEAPON)
               || f_a.get(var0.getItem().getClass())
         );
   }
}
