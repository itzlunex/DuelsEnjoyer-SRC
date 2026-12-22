package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.util.TextureUtil;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
public abstract class LivingEntityRenderStateMixin implements TextureUtil {
   @Unique
   private int ismet$tint;

   @Override
   public int ismet$getTint() {
      return this.ismet$tint;
   }

   @Override
   public void ismet$setTint(int var1) {
      this.ismet$tint = var1;
   }
}
