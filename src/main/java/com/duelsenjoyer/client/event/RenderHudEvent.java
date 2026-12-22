package com.duelsenjoyer.client.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class RenderHudEvent {
   public final GuiGraphicsExtractor f_a;
   public final float f_b;

   public RenderHudEvent(GuiGraphicsExtractor var1, float var2) {
      this.f_a = var1;
      this.f_b = var2;
   }
}
