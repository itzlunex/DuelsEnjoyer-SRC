package com.duelsenjoyer.client.event;

public abstract class CancellableEvent {
   private boolean f_a;

   public void a() {
      this.f_a = true;
   }

   public void a(boolean var1) {
      this.f_a = var1;
   }

   public boolean b() {
      return this.f_a;
   }
}
