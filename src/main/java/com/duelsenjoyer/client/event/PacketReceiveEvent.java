package com.duelsenjoyer.client.event;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

public final class PacketReceiveEvent {
   private PacketReceiveEvent() {
   }

   public static final class I_a extends CancellableEvent {
      public final Packet<?> f_a;
      public final PacketListener f_b;

      public I_a(Packet<?> var1) {
         this(var1, null);
      }

      public I_a(Packet<?> var1, PacketListener var2) {
         this.f_a = var1;
         this.f_b = var2;
      }
   }

   public static final class I_b extends CancellableEvent {
      public final Packet<?> f_a;

      public I_b(Packet<?> var1) {
         this.f_a = var1;
      }
   }
}
