package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.movement.RubberBand;
import com.duelsenjoyer.client.module.render.Freecam;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.pathing.PathingA;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {
   @Inject(method = "tick", at = @At("TAIL"))
   private void ismet$onTick(CallbackInfo var1) {
      boolean var2 = false;

      try {
         var2 = PathingA.a(this);
      } catch (Throwable var5) {
         ErrorLogUtil.a("BotInput.apply", var5);
      }

      try {
         RubberBand.a(this);
      } catch (Throwable var4) {
         ErrorLogUtil.a("RubberBand.filterInput", var4);
      }

      Input var3 = var2 ? null : Freecam.c();
      if (var3 != null) {
         this.keyPresses = var3;
         this.moveVector = Vec2.ZERO;
      }
   }
}
