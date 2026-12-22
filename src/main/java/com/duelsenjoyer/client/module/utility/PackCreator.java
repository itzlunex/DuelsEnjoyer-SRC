package com.duelsenjoyer.client.module.utility;

public final class PackCreator extends com.duelsenjoyer.client.module.Module {
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_m;

   public PackCreator() {
      super(
         com.duelsenjoyer.client.module.Category.f_a,
         "pack-creator",
         "Pack Creator",
         "Create custom resource packs in the client: paint any block/item texture, add animations, change the item GUI scale, then export, apply (client-only) or publish the pack."
      );
      this.f_j = false;
      this.f_k = true;
      com.duelsenjoyer.client.util.hub.HubE.f_a.f_b.f_Q = (var0, var1x) -> com.duelsenjoyer.client.util.pack.PackA.a(var0.f_b, var0.f_a, var1x);
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      this.f_m = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("open-editor")
            .c("Open Pack Creator")
            .d("Opens the resource-pack editor: searchable block/item picker, pixel paint, animations, GUI scale, export / apply / publish.")
            .a(false)
            .a(var1x -> {
               if (var1x) {
                  this.f_a.execute(() -> {
                     this.f_m.e(false);
                     com.duelsenjoyer.client.gui.PackCreatorPanel.l();
                  });
               }
            })
            .a()
      );
   }

   @Override
   public void g() {
      this.f_a.execute(() -> com.duelsenjoyer.client.gui.PackCreatorPanel.l());
      this.j();
   }
}
