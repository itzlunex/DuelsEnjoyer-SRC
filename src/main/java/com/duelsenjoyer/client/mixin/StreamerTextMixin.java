package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.d.f.C_av;
import com.duelsenjoyer.client.d.f.C_z;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(StringDecomposer.class)
public abstract class StreamerTextMixin {
   @ModifyVariable(
      method = "iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private static String duelsenjoyer$hideNameFormatted(String var0, String var1, int var2, Style var3, Style var4, FormattedCharSink var5) {
      return var2 == 0 && !C_z.a(var5) ? C_z.b(C_av.a(var0)) : var0;
   }

   @ModifyVariable(method = "iterate", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static String duelsenjoyer$hideNameForwards(String var0, String var1, Style var2, FormattedCharSink var3) {
      return C_z.a(var3) ? var0 : C_z.b(C_av.a(var0));
   }

   @ModifyVariable(method = "iterateBackwards", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static String duelsenjoyer$hideNameBackwards(String var0, String var1, Style var2, FormattedCharSink var3) {
      return C_z.a(var3) ? var0 : C_z.b(C_av.a(var0));
   }
}
