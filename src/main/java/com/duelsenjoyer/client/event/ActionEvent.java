package com.duelsenjoyer.client.event;

import net.minecraft.network.chat.Component;

public final class ActionEvent extends CancellableEvent {
   private final Component f_a;

   public ActionEvent(Component var1) {
      this.f_a = var1;
   }

   public Component c() {
      return this.f_a;
   }
}
