package com.duelsenjoyer.client.event;

public final class MouseButtonEvent extends CancellableEvent {
   public final boolean f_a;
   public final int f_b;
   public final int f_c;
   public final int f_d;

   public MouseButtonEvent(boolean var1, int var2, int var3, int var4) {
      this.f_a = var1;
      this.f_b = var2;
      this.f_c = var3;
      this.f_d = var4;
   }
}
