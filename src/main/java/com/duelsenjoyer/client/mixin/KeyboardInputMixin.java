package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.d.C_h;
import com.duelsenjoyer.client.d.f.C_n;
import com.duelsenjoyer.client.g.C_ah;
import com.duelsenjoyer.client.g.b.C_a;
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
         var2 = C_a.a(this);
      } catch (Throwable var5) {
         C_ah.a("BotInput.apply", var5);
      }

      try {
         C_h.a(this);
      } catch (Throwable var4) {
         C_ah.a("RubberBand.filterInput", var4);
      }

      Input var3 = var2 ? null : C_n.c();
      if (var3 != null) {
         this.keyPresses = var3;
         this.moveVector = Vec2.ZERO;
      }
   }
}
