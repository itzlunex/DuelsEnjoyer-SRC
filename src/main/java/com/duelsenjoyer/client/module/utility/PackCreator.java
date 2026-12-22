package com.duelsenjoyer.client.module.utility;

public final class PackCreator extends com.duelsenjoyer.client.module.Module {
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_m;

   public PackCreator() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "pack-creator",
         "Pack Creator",
         "Create custom resource packs in the client: paint any block/item texture, add animations, change the item GUI scale, then export, apply (client-only) or publish the pack."
      );
      this.chatFeedback = false;
      this.runInMainMenu = true;
      com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f_Q = (var0, var1x) -> com.duelsenjoyer.client.util.pack.PackA.a(var0.f_b, var0.f_a, var1x);
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_m = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-editor")
            .title("Open Pack Creator")
            .description("Opens the resource-pack editor: searchable block/item picker, pixel paint, animations, GUI scale, export / apply / publish.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.f_m.set(false);
                     com.duelsenjoyer.client.gui.PackCreatorPanel.l();
                  });
               }
            })
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.mc.execute(() -> com.duelsenjoyer.client.gui.PackCreatorPanel.l());
      this.toggle();
   }
}
