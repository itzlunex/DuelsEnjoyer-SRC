package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.a.C_g;
import com.duelsenjoyer.client.a.C_i;
import com.duelsenjoyer.client.d.C_c;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseMixin {
   @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
   private void ismet$onMouseButton(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()) {
         C_g var6 = C_d.c(new C_g(false, var3.button(), var3.modifiers(), var4));
         if (var6.b()) {
            var5.cancel();
         } else {
            C_c.a().a(var6);
         }
      }
   }

   @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
   private void ismet$onScroll(long var1, double var3, double var5, CallbackInfo var7) {
      Minecraft var8 = Minecraft.getInstance();
      if (var1 == var8.getWindow().handle() && var8.gui.screen() == null && C_d.c(new C_i(var5)).b()) {
         var7.cancel();
      }
   }
}
