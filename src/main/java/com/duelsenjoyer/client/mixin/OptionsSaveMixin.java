package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.C_c;
import com.duelsenjoyer.client.d.f.C_ap;
import com.duelsenjoyer.client.d.f.C_o;
import com.duelsenjoyer.client.g.C_ah;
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
         C_o.b();
      } catch (Throwable var4) {
         C_ah.a("Fullbright.beforeOptionsSave", var4);
      }

      try {
         C_ap var2 = C_c.a().a(C_ap.class);
         if (var2 != null) {
            var2.a();
         }
      } catch (Throwable var3) {
         C_ah.a("SmoothZoom.beforeOptionsSave", var3);
      }
   }

   @Inject(method = "save", at = @At("RETURN"))
   private void duelsenjoyer$afterSave(CallbackInfo var1) {
      try {
         C_o.c();
      } catch (Throwable var3) {
         C_ah.a("Fullbright.afterOptionsSave", var3);
      }
   }
}
