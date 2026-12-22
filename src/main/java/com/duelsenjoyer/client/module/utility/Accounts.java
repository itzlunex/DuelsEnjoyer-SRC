package com.duelsenjoyer.client.module.utility;

public final class Accounts extends com.duelsenjoyer.client.module.Module {
   public Accounts() {
      super(com.duelsenjoyer.client.module.Category.f_a, "accounts", "Add and switch Minecraft accounts. Opens the account manager.");
      this.f_j = false;
      this.f_k = true;
   }

   @Override
   public void g() {
      com.duelsenjoyer.client.gui.AccountsPanel.a();
      this.j();
   }
}
