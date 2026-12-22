package com.duelsenjoyer.client.event;

import net.minecraft.client.gui.screens.Screen;

public final class ScreenOpenEvent extends CancellableEvent {
   public final Screen f_a;

   public ScreenOpenEvent(Screen var1) {
      this.f_a = var1;
   }
}
