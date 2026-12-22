package com.duelsenjoyer.client.a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

public final class C_k {
   private C_k() {
   }

   public static final class I_a extends C_c {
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

   public static final class I_b extends C_c {
      public final Packet<?> f_a;

      public I_b(Packet<?> var1) {
         this.f_a = var1;
      }
   }
}
