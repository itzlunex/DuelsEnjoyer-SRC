package com.duelsenjoyer.client.module.theme;

import com.duelsenjoyer.client.Lang;
import com.duelsenjoyer.client.module.Module;
import com.duelsenjoyer.client.setting.BoolSetting;
import com.duelsenjoyer.client.setting.ColorSetting;
import com.duelsenjoyer.client.setting.EnumSetting;
import com.duelsenjoyer.client.setting.IntSetting;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingColor;
import com.duelsenjoyer.client.setting.SettingGroup;
import com.google.gson.JsonObject;

public final class Theme extends Module {
   private final SettingGroup f_m;
   private final SettingGroup f_n;
   private final SettingGroup f_o;
   private final SettingGroup f_p;
   private final Setting<com.duelsenjoyer.client.theme.ThemePreset> f_q;
   private final Setting<SettingColor> f_r;
   private final Setting<SettingColor> f_s;
   private final Setting<com.duelsenjoyer.client.theme.ThemeManager.I_a> f_t;
   private final Setting<SettingColor> f_u;
   private final Setting<SettingColor> f_v;
   private final Setting<SettingColor> f_w;
   private final Setting<SettingColor> f_x;
   private final Setting<SettingColor> f_y;
   private final Setting<SettingColor> f_z;
   private final Setting<SettingColor> f_A;
   private final Setting<SettingColor> f_B;
   private final Setting<com.duelsenjoyer.client.theme.ThemeManager.I_e> f_C;
   private final Setting<Boolean> f_D;
   private final Setting<Boolean> f_E;
   private final Setting<Integer> f_F;
   private final Setting<Integer> f_G;
   private final Setting<Integer> f_H;
   private final Setting<Integer> f_I;
   private final Setting<com.duelsenjoyer.client.theme.ThemeManager.I_f> f_J;
   private final Setting<Boolean> f_K;
   private final Setting<Integer> f_L;
   private final Setting<Integer> f_M;
   private final Setting<Boolean> f_N;
   private final Setting<Integer> f_O;
   private final Setting<com.duelsenjoyer.client.theme.ThemeManager.I_g> f_P;
   private final Setting<com.duelsenjoyer.client.theme.ThemeManager.I_b> f_Q;
   private final Setting<Integer> f_R;
   private final Setting<com.duelsenjoyer.client.theme.ThemeManager.I_d> f_S;
   private final Setting<Lang.I_a> f_T;

   public Theme() {
      super(com.duelsenjoyer.client.module.Category.GUI_AND_THEME, "theme", "Colours, gradients, background patterns and animations of the DuelsEnjoyer UI.");
      this.setActiveDirect();
      this.chatFeedback = false;
      this.runInMainMenu = true;
      SettingGroup var1 = this.settings.createGroup("Language");
      this.f_T = var1.add(
         new EnumSetting.Builder<Lang.I_a>().name("language").description("Language of the whole client: menu, modules, settings, HUD and messages.")
               .defaultValue(Lang.I_a.English)
               .onChanged((java.util.function.Consumer<Lang.I_a>)Lang::a)
            .build()
      );
      this.f_m = this.settings.createGroup("Accent");
      this.f_n = this.settings.createGroup("Panels");
      this.f_o = this.settings.createGroup("Text");
      this.f_p = this.settings.createGroup("Background & Shape");
      this.f_q = this.f_m
         .add(
            new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemePreset>().name("theme")
                     .description("Scene themes: each has its own palette, animated background and logo touch. Picking one overwrites the colours below.")
                     .defaultValue(com.duelsenjoyer.client.theme.ThemePreset.AuroraNight)
                  .onChanged(var1x -> {
                     if (var1x.locked()) {
                        this.d();
                     } else {
                        this.c(var1x);
                        this.b(var1x);
                     }
                  })
               .build()
         );
      this.f_r = this.f_m
         .add(
            new ColorSetting.Builder()
               .name("primary-accent")
               .description("Active modules, slider fill, highlights. This is the main brand colour.")
               .defaultValue(139, 92, 246, 255)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_b = var0.b())
               .build()
         );
      this.f_s = this.f_m
         .add(
            new ColorSetting.Builder()
               .name("secondary-accent")
               .description("Second colour of gradients (bars, glow, array list).")
               .defaultValue(167, 139, 250, 255)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_c = var0.b())
               .build()
         );
      this.f_t = this.f_m
         .add(
            new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemeManager.I_a>().name("accent-animation")
                     .description("Static = your colours. Rainbow = hue cycle. Pulse = breathing brightness.")
                     .defaultValue(com.duelsenjoyer.client.theme.ThemeManager.I_a.Static)
                  .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_m = var0.ordinal())
               .build()
         );
      this.f_G = this.f_m
         .add(
            new IntSetting.Builder()
               .name("rainbow-speed")
               .description("How fast the rainbow cycles, in percent.")
               .defaultValue(Integer.valueOf(35))
               .range(1, 200)
               .sliderRange(5, 100)
               .visible(() -> com.duelsenjoyer.client.theme.ThemeManager.j() == com.duelsenjoyer.client.theme.ThemeManager.I_a.Rainbow)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_p = var0.intValue() / 100.0F)
               .build()
         );
      this.f_H = this.f_m
         .add(
            new IntSetting.Builder()
               .name("pulse-speed")
               .description("Breathing speed of the pulse animation, in percent.")
               .defaultValue(Integer.valueOf(160))
               .range(10, 400)
               .sliderRange(20, 300)
               .visible(() -> com.duelsenjoyer.client.theme.ThemeManager.j() == com.duelsenjoyer.client.theme.ThemeManager.I_a.Pulse)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_q = var0.intValue() / 100.0F)
               .build()
         );
      this.f_u = this.f_n
         .add(
            new ColorSetting.Builder()
               .name("panel-background")
               .description("Main window background (alpha = transparency).")
               .defaultValue(14, 15, 19, 230)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_d = var0.b())
               .build()
         );
      this.f_v = this.f_n
         .add(
            new ColorSetting.Builder()
               .name("header-background")
               .description("Sidebar / header of the window.")
               .defaultValue(9, 10, 13, 235)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_e = var0.b())
               .build()
         );
      this.f_w = this.f_n
         .add(
            new ColorSetting.Builder()
               .name("module-background")
               .description("Background of every module card and setting row.")
               .defaultValue(22, 24, 29, 255)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_f = var0.b())
               .build()
         );
      this.f_x = this.f_n
         .add(
            new ColorSetting.Builder()
               .name("module-hover")
               .description("Card colour while the mouse is over it.")
               .defaultValue(30, 33, 40, 255)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_g = var0.b())
               .build()
         );
      this.f_y = this.f_n
         .add(
            new ColorSetting.Builder()
               .name("module-active")
               .description("Card colour of enabled modules.")
               .defaultValue(48, 32, 15, 255)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_h = var0.b())
               .build()
         );
      this.f_z = this.f_o
         .add(
            new ColorSetting.Builder()
               .name("text-color")
               .description("Main text (module names, titles).")
               .defaultValue(245, 245, 245, 255)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_i = var0.b())
               .build()
         );
      this.f_A = this.f_o.add(new ColorSetting.Builder().name("sub-text-color").description("Descriptions, values and hints.").defaultValue(191, 191, 191, 255).onChanged(var0 -> {
         com.duelsenjoyer.client.theme.ThemeManager.f_j = var0.b();
         com.duelsenjoyer.client.theme.ThemeManager.f_k = com.duelsenjoyer.client.theme.ThemeManager.a(var0.b(), com.duelsenjoyer.client.theme.ThemeManager.f_d, 0.35F);
      }).build());
      this.f_B = this.f_o
         .add(new ColorSetting.Builder().name("outline-color").description("Borders and separators.").defaultValue(255, 255, 255, 44).onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_l = var0.b()).build());
      this.f_C = this.f_p
         .add(
            new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemeManager.I_e>().name("background-animation").description("Animated background behind the menu.")
                     .defaultValue(com.duelsenjoyer.client.theme.ThemeManager.I_e.Aurora)
                  .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_n = var0.ordinal())
               .build()
         );
      this.f_E = this.f_p
         .add(
            new BoolSetting.Builder()
               .name("background-blur")
               .description("Blurs the game behind the menu (GPU cost, off by default).")
               .defaultValue(false)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_s = var0)
               .build()
         );
      this.f_F = this.f_p
         .add(
            new IntSetting.Builder()
               .name("background-dim")
               .description("How strongly the game behind the menu is darkened.")
               .defaultValue(Integer.valueOf(45))
               .range(0, 90)
               .sliderRange(0, 90)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_t = var0)
               .build()
         );
      this.f_D = this.f_p
         .add(
            new BoolSetting.Builder()
               .name("rounded-corners")
               .description("Rounded panels and cards instead of sharp rectangles.")
               .defaultValue(true)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_r = var0)
               .build()
         );
      this.f_I = this.f_p
         .add(new IntSetting.Builder().name("theme-version").description("Internal: colour preset version.").defaultValue(Integer.valueOf(0)).range(0, 9).visible(() -> false).onChanged(var0 -> {}).build());
      SettingGroup var2 = this.settings.createGroup("Sounds & Motion");
      this.f_J = var2.add(
         new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemeManager.I_f>().name("sound-pack")
                  .description("Sound set of the menu: hover, click, toggles, tabs, sliders, open and close.")
                  .defaultValue(com.duelsenjoyer.client.theme.ThemeManager.I_f.Creamy)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_u = var0.ordinal())
            .build()
      );
      this.f_K = var2.add(
         new BoolSetting.Builder().name("hover-sounds").description("Soft tap when the mouse moves onto a button.").defaultValue(true).onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_v = var0).build()
      );
      this.f_O = var2.add(
         new IntSetting.Builder()
            .name("ui-volume")
            .description("Volume of the menu sounds, in percent.")
            .defaultValue(Integer.valueOf(70))
            .range(0, 100)
            .sliderRange(0, 100)
            .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_w = var0)
            .build()
      );
      this.f_S = var2.add(
         new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemeManager.I_d>().name("animation-style")
                  .description("Feel of every menu animation: Smooth, Snappy, Bouncy, Calm or Reduced (almost instant).")
                  .defaultValue(com.duelsenjoyer.client.theme.ThemeManager.I_d.Smooth)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_D = var0.ordinal())
            .build()
      );
      this.f_P = var2.add(
         new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemeManager.I_g>().name("page-transition").description("How a page appears when you switch tabs.")
                  .defaultValue(com.duelsenjoyer.client.theme.ThemeManager.I_g.Slide)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_x = var0.ordinal())
            .build()
      );
      this.f_Q = var2.add(
         new EnumSetting.Builder<com.duelsenjoyer.client.theme.ThemeManager.I_b>().name("click-effect").description("Ripple or pulse where you click a button.")
                  .defaultValue(com.duelsenjoyer.client.theme.ThemeManager.I_b.Ripple)
               .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_y = var0.ordinal())
            .build()
      );
      this.f_R = var2.add(
         new IntSetting.Builder()
            .name("animation-speed")
            .description("Speed of every menu animation, in percent.")
            .defaultValue(Integer.valueOf(100))
            .range(25, 300)
            .sliderRange(50, 200)
            .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_z = var0)
            .build()
      );
      this.f_L = var2.add(
         new IntSetting.Builder()
            .name("glow-strength")
            .description("How strongly accents, toggles and the window glow, in percent.")
            .defaultValue(Integer.valueOf(100))
            .range(0, 200)
            .sliderRange(0, 200)
            .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_A = var0)
            .build()
      );
      this.f_M = var2.add(
         new IntSetting.Builder()
            .name("window-scenery")
            .description("How visible the theme picture inside the menu window is (Christmas tree, skyline ...), in percent. 0 = off.")
            .defaultValue(Integer.valueOf(100))
            .range(0, 200)
            .sliderRange(0, 200)
            .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_B = var0)
            .build()
      );
      this.f_N = var2.add(
         new BoolSetting.Builder()
            .name("window-decor")
            .description("Theme decorations around the menu window (lights, garlands, charms ...).")
            .defaultValue(true)
            .onChanged(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_C = var0)
            .build()
      );
   }

   public void a() {
      if (this.f_I.get() < 5) {
         this.f_q.reset();
         this.f_r.reset();
         this.f_s.reset();
         this.f_t.reset();
         this.f_u.reset();
         this.f_v.reset();
         this.f_w.reset();
         this.f_x.reset();
         this.f_y.reset();
         this.f_z.reset();
         this.f_A.reset();
         this.f_B.reset();
         this.f_C.reset();
         this.f_E.reset();
         this.f_F.reset();
         this.f_D.reset();
         this.f_I.set(5);
         this.c(this.f_q.get());
         com.duelsenjoyer.client.ConfigManager.b();
      }

      if (this.f_I.get() < 6) {
         this.f_O.reset();
         this.f_I.set(6);
         com.duelsenjoyer.client.ConfigManager.b();
      }

      if (this.f_I.get() < 7) {
         com.duelsenjoyer.client.theme.ThemePreset var1 = this.f_q.get();
         this.c(var1);
         this.f_C.set(var1.pattern);
         this.f_I.set(7);
         com.duelsenjoyer.client.ConfigManager.b();
      }

      if (this.f_I.get() < 8) {
         com.duelsenjoyer.client.theme.ThemePreset var3 = this.f_q.get();

         int var2 = switch (var3) {
            case Summer -> -13773633;
            case Stardust, Dreamscape -> var3.primary;
            default -> 0;
         };
         if (var2 != 0 && (this.f_r.get().b() | 0xFF000000) == var2) {
            this.c(var3);
         }

         this.f_I.set(8);
         com.duelsenjoyer.client.ConfigManager.b();
      }

      com.duelsenjoyer.client.theme.ThemeManager.f_b = this.f_r.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_c = this.f_s.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_m = this.f_t.get().ordinal();
      com.duelsenjoyer.client.theme.ThemeManager.f_d = this.f_u.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_e = this.f_v.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_f = this.f_w.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_g = this.f_x.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_h = this.f_y.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_i = this.f_z.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_j = this.f_A.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_l = this.f_B.get().b();
      com.duelsenjoyer.client.theme.ThemeManager.f_n = this.f_C.get().ordinal();
      com.duelsenjoyer.client.theme.ThemeManager.f_s = this.f_E.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_t = this.f_F.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_r = this.f_D.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_k = com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.f_j, com.duelsenjoyer.client.theme.ThemeManager.f_d, 0.35F);
      com.duelsenjoyer.client.theme.ThemeManager.f_p = this.f_G.get().intValue() / 100.0F;
      com.duelsenjoyer.client.theme.ThemeManager.f_q = this.f_H.get().intValue() / 100.0F;
      com.duelsenjoyer.client.theme.ThemeManager.f_o = this.f_q.get().ordinal();
      com.duelsenjoyer.client.theme.ThemeManager.f_u = this.f_J.get().ordinal();
      com.duelsenjoyer.client.theme.ThemeManager.f_v = this.f_K.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_A = this.f_L.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_B = this.f_M.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_C = this.f_N.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_w = this.f_O.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_x = this.f_P.get().ordinal();
      com.duelsenjoyer.client.theme.ThemeManager.f_y = this.f_Q.get().ordinal();
      com.duelsenjoyer.client.theme.ThemeManager.f_z = this.f_R.get();
      com.duelsenjoyer.client.theme.ThemeManager.f_D = this.f_S.get().ordinal();
      if (this.f_q.get().locked() || this.f_C.get() == com.duelsenjoyer.client.theme.ThemeManager.I_e.Media && com.duelsenjoyer.client.theme.ThemePreset.Media.locked()) {
         this.b();
      }
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_d var1) {
      this.f_S.set(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private void d() {
      this.f_q.reset();
   }

   public void b() {
      if (this.f_q.get().locked() || com.duelsenjoyer.client.theme.ThemeManager.f_o == com.duelsenjoyer.client.theme.ThemePreset.Media.ordinal()) {
         this.a(com.duelsenjoyer.client.theme.ThemePreset.AuroraNight);
      }

      if (this.f_C.get() == com.duelsenjoyer.client.theme.ThemeManager.I_e.Media) {
         this.a(com.duelsenjoyer.client.theme.ThemeManager.I_e.Aurora);
      }
   }

   public void a(com.duelsenjoyer.client.theme.ThemePreset var1) {
      if (!var1.locked()) {
         this.f_q.set(var1);
         this.c(var1);
         com.duelsenjoyer.client.ConfigManager.b();
      }
   }

   public com.duelsenjoyer.client.theme.ThemePreset c() {
      return this.f_q.get();
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_e var1) {
      this.f_C.set(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void a(int var1) {
      this.f_r.set(new SettingColor(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, 255));
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_f var1) {
      this.f_J.set(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void a(boolean var1) {
      this.f_D.set(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void b(boolean var1) {
      this.f_E.set(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void c(boolean var1) {
      this.f_t.set(var1 ? com.duelsenjoyer.client.theme.ThemeManager.I_a.Pulse : com.duelsenjoyer.client.theme.ThemeManager.I_a.Static);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_e var1, boolean var2) {
      this.f_C.set(var1);
      this.f_E.set(var2);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private void b(com.duelsenjoyer.client.theme.ThemePreset var1) {
      if (this.f_C != null) {
         this.f_C.set(var1.pattern);
      }
   }

   private void c(com.duelsenjoyer.client.theme.ThemePreset var1) {
      com.duelsenjoyer.client.theme.ThemeManager.f_o = var1.ordinal();
      this.f_r.set(b(var1.primary));
      this.f_s.set(b(var1.secondary));
      this.f_u.set(b(var1.panelBg()));
      this.f_v.set(b(var1.headerBg()));
      this.f_w.set(b(var1.moduleBg()));
      this.f_x.set(b(var1.moduleHover()));
      this.f_y.set(b(var1.moduleActiveBg()));
   }

   private static SettingColor b(int var0) {
      return new SettingColor(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >>> 24);
   }

   @Override
   public void fromJson(JsonObject var1, boolean var2) {
      Lang.I_a var3 = Lang.a();

      try {
         super.fromJson(var1, var2);
      } finally {
         this.f_T.set(var3);
      }
   }
}
