package com.duelsenjoyer.client.module.utility;

public final class Accounts extends com.duelsenjoyer.client.module.Module {
   public Accounts() {
      super(com.duelsenjoyer.client.module.Category.DUELS_ENJOYER, "accounts", "Add and switch Minecraft accounts. Opens the account manager.");
      this.chatFeedback = false;
      this.runInMainMenu = true;
   }

   @Override
   public void onActivate() {
      com.duelsenjoyer.client.gui.AccountsPanel.a();
      this.toggle();
   }
}
