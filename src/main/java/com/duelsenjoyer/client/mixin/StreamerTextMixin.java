package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.module.render.StreamerMode;
import com.duelsenjoyer.client.module.render.NickHider;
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
      return var2 == 0 && !NickHider.a(var5) ? NickHider.b(StreamerMode.a(var0)) : var0;
   }

   @ModifyVariable(method = "iterate", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static String duelsenjoyer$hideNameForwards(String var0, String var1, Style var2, FormattedCharSink var3) {
      return NickHider.a(var3) ? var0 : NickHider.b(StreamerMode.a(var0));
   }

   @ModifyVariable(method = "iterateBackwards", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static String duelsenjoyer$hideNameBackwards(String var0, String var1, Style var2, FormattedCharSink var3) {
      return NickHider.a(var3) ? var0 : NickHider.b(StreamerMode.a(var0));
   }
}
