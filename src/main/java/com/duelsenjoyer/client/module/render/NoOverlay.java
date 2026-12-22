package com.duelsenjoyer.client.module.render;

public final class NoOverlay extends com.duelsenjoyer.client.module.Module {
   private static NoOverlay f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;

   public NoOverlay() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "no-overlay",
         "No Overlay",
         "Removes the dark overlay when your head is inside a block, so you can see through it. Optionally also the fire and underwater overlays."
      );
      f_m = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("in-wall")
            .title("In Wall")
            .description("Hides the block texture covering your screen when your head is inside a block.")
            .defaultValue(true)
            .build()
      );
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("fire").title("Fire").description("Hides the flames on your screen while you burn.").defaultValue(false).build());
      this.f_p = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("water").title("Water").description("Hides the underwater overlay texture.").defaultValue(false).build());
   }

   private static NoOverlay d() {
      NoOverlay var0 = f_m;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   public static boolean a() {
      NoOverlay var0 = d();
      return var0 != null && var0.f_n.get();
   }

   public static boolean b() {
      NoOverlay var0 = d();
      return var0 != null && var0.f_o.get();
   }

   public static boolean c() {
      NoOverlay var0 = d();
      return var0 != null && var0.f_p.get();
   }
}
