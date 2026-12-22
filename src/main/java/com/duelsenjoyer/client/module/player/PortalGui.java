package com.duelsenjoyer.client.module.player;

public final class PortalGui extends com.duelsenjoyer.client.module.Module {
   private static PortalGui f_m;

   public PortalGui() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "portal-gui",
         "Portal GUI",
         "Lets you keep your inventory, chests and chat open while standing in a nether portal (vanilla closes them)."
      );
      f_m = this;
   }

   public static boolean a() {
      return f_m != null && f_m.isActive();
   }
}
