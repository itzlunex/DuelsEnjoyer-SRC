package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.ModuleManager;
import com.duelsenjoyer.client.module.render.SmoothZoom;
import com.duelsenjoyer.client.module.render.Fullbright;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Options.class)
public abstract class OptionsSaveMixin {
   @Inject(method = "save", at = @At("HEAD"))
   private void duelsenjoyer$beforeSave(CallbackInfo var1) {
      try {
         Fullbright.b();
      } catch (Throwable var4) {
         ErrorLogUtil.a("Fullbright.beforeOptionsSave", var4);
      }

      try {
         SmoothZoom var2 = ModuleManager.a().a(SmoothZoom.class);
         if (var2 != null) {
            var2.a();
         }
      } catch (Throwable var3) {
         ErrorLogUtil.a("SmoothZoom.beforeOptionsSave", var3);
      }
   }

   @Inject(method = "save", at = @At("RETURN"))
   private void duelsenjoyer$afterSave(CallbackInfo var1) {
      try {
         Fullbright.c();
      } catch (Throwable var3) {
         ErrorLogUtil.a("Fullbright.afterOptionsSave", var3);
      }
   }
}
