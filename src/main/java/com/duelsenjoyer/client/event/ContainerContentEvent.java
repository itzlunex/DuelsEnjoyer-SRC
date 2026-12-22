package com.duelsenjoyer.client.event;

import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;

public final class ContainerContentEvent {
   public final ClientboundContainerSetContentPacket f_a;

   public ContainerContentEvent(ClientboundContainerSetContentPacket var1) {
      this.f_a = var1;
   }
}
