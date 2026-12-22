package com.duelsenjoyer.client.mixin;

import com.duelsenjoyer.client.a.C_d;
import com.duelsenjoyer.client.a.C_k;
import com.duelsenjoyer.client.g.C_j;
import com.duelsenjoyer.client.g.k.C_a;
import io.netty.bootstrap.AbstractBootstrap;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelHandler;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Connection.class)
public abstract class ClientConnectionMixin {
   @Inject(method = "genericsFtw", at = @At("HEAD"), cancellable = true)
   private static void ismet$onReceive(Packet<?> var0, PacketListener var1, CallbackInfo var2) {
      if (C_d.c(new C_k.I_a(var0, var1)).b()) {
         var2.cancel();
      }
   }

   @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"), cancellable = true)
   private void ismet$onSend(Packet<?> var1, CallbackInfo var2) {
      if (C_j.a(var1)) {
         var2.cancel();
      } else {
         if (C_d.c(new C_k.I_b(var1)).b()) {
            var2.cancel();
         }
      }
   }

   @Redirect(
      method = "connect(Ljava/net/InetSocketAddress;Lnet/minecraft/server/network/EventLoopGroupHolder;Lnet/minecraft/network/Connection;)Lio/netty/channel/ChannelFuture;",
      at = @At(value = "INVOKE", target = "Lio/netty/bootstrap/Bootstrap;handler(Lio/netty/channel/ChannelHandler;)Lio/netty/bootstrap/AbstractBootstrap;")
   )
   private static AbstractBootstrap duelsenjoyer$proxy(Bootstrap var0, ChannelHandler var1) {
      return var0.handler(C_a.a(var1));
   }
}
