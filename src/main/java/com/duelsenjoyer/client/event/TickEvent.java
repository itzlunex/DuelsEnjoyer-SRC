package com.duelsenjoyer.client.event;

public final class TickEvent {
   private TickEvent() {
   }

   public static final class Pre {
      public static final TickEvent.Pre INSTANCE = new TickEvent.Pre();
   }

   public static final class PlayerPre {
      public static final TickEvent.PlayerPre INSTANCE = new TickEvent.PlayerPre();
   }

   public static final class Post {
      public static final TickEvent.Post INSTANCE = new TickEvent.Post();
   }

   public static final class PreInventory {
      public static final TickEvent.PreInventory INSTANCE = new TickEvent.PreInventory();
   }
}
