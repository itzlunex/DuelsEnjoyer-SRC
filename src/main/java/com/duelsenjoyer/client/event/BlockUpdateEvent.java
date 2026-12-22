package com.duelsenjoyer.client.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class BlockUpdateEvent {
   public final BlockPos f_a;
   public final BlockState f_b;

   public BlockUpdateEvent(BlockPos var1, BlockState var2) {
      this.f_a = var1;
      this.f_b = var2;
   }
}
