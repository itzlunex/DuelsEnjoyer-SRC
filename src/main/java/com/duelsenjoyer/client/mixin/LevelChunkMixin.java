package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.event.BlockUpdateEvent;
import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {
   @Shadow
   @Final
   private Level level;

   @Inject(method = "setBlockState", at = @At("RETURN"))
   private void duelsenjoyer$changed(BlockPos var1, BlockState var2, int var3, CallbackInfoReturnable<BlockState> var4) {
      if (var4.getReturnValue() != null && this.level.isClientSide()) {
         try {
            EventBus.post(new BlockUpdateEvent(var1, var2));
         } catch (Throwable var6) {
            ErrorLogUtil.a("BlockChange", var6);
         }
      }
   }
}
