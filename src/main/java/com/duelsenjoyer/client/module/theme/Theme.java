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
      super(com.duelsenjoyer.client.module.Category.f_f, "theme", "Colours, gradients, background patterns and animations of the DuelsEnjoyer UI.");
      this.f();
      this.f_j = false;
      this.f_k = true;
      SettingGroup var1 = this.f_f.a("Language");
      this.f_T = var1.a(
         new EnumSetting.I_a<Lang.I_a>().b("language").d("Language of the whole client: menu, modules, settings, HUD and messages.")
               .a(Lang.I_a.English)
               .a((java.util.function.Consumer<Lang.I_a>)Lang::a)
            .a()
      );
      this.f_m = this.f_f.a("Accent");
      this.f_n = this.f_f.a("Panels");
      this.f_o = this.f_f.a("Text");
      this.f_p = this.f_f.a("Background & Shape");
      this.f_q = this.f_m
         .a(
            new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemePreset>().b("theme")
                     .d("Scene themes: each has its own palette, animated background and logo touch. Picking one overwrites the colours below.")
                     .a(com.duelsenjoyer.client.theme.ThemePreset.AuroraNight)
                  .a(var1x -> {
                     if (var1x.locked()) {
                        this.d();
                     } else {
                        this.c(var1x);
                        this.b(var1x);
                     }
                  })
               .a()
         );
      this.f_r = this.f_m
         .a(
            new ColorSetting.I_a()
               .b("primary-accent")
               .d("Active modules, slider fill, highlights. This is the main brand colour.")
               .a(139, 92, 246, 255)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_b = var0.b())
               .a()
         );
      this.f_s = this.f_m
         .a(
            new ColorSetting.I_a()
               .b("secondary-accent")
               .d("Second colour of gradients (bars, glow, array list).")
               .a(167, 139, 250, 255)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_c = var0.b())
               .a()
         );
      this.f_t = this.f_m
         .a(
            new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemeManager.I_a>().b("accent-animation")
                     .d("Static = your colours. Rainbow = hue cycle. Pulse = breathing brightness.")
                     .a(com.duelsenjoyer.client.theme.ThemeManager.I_a.Static)
                  .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_m = var0.ordinal())
               .a()
         );
      this.f_G = this.f_m
         .a(
            new IntSetting.I_a()
               .b("rainbow-speed")
               .d("How fast the rainbow cycles, in percent.")
               .a(Integer.valueOf(35))
               .a(1, 200)
               .b(5, 100)
               .a(() -> com.duelsenjoyer.client.theme.ThemeManager.j() == com.duelsenjoyer.client.theme.ThemeManager.I_a.Rainbow)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_p = var0.intValue() / 100.0F)
               .a()
         );
      this.f_H = this.f_m
         .a(
            new IntSetting.I_a()
               .b("pulse-speed")
               .d("Breathing speed of the pulse animation, in percent.")
               .a(Integer.valueOf(160))
               .a(10, 400)
               .b(20, 300)
               .a(() -> com.duelsenjoyer.client.theme.ThemeManager.j() == com.duelsenjoyer.client.theme.ThemeManager.I_a.Pulse)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_q = var0.intValue() / 100.0F)
               .a()
         );
      this.f_u = this.f_n
         .a(
            new ColorSetting.I_a()
               .b("panel-background")
               .d("Main window background (alpha = transparency).")
               .a(14, 15, 19, 230)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_d = var0.b())
               .a()
         );
      this.f_v = this.f_n
         .a(
            new ColorSetting.I_a()
               .b("header-background")
               .d("Sidebar / header of the window.")
               .a(9, 10, 13, 235)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_e = var0.b())
               .a()
         );
      this.f_w = this.f_n
         .a(
            new ColorSetting.I_a()
               .b("module-background")
               .d("Background of every module card and setting row.")
               .a(22, 24, 29, 255)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_f = var0.b())
               .a()
         );
      this.f_x = this.f_n
         .a(
            new ColorSetting.I_a()
               .b("module-hover")
               .d("Card colour while the mouse is over it.")
               .a(30, 33, 40, 255)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_g = var0.b())
               .a()
         );
      this.f_y = this.f_n
         .a(
            new ColorSetting.I_a()
               .b("module-active")
               .d("Card colour of enabled modules.")
               .a(48, 32, 15, 255)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_h = var0.b())
               .a()
         );
      this.f_z = this.f_o
         .a(
            new ColorSetting.I_a()
               .b("text-color")
               .d("Main text (module names, titles).")
               .a(245, 245, 245, 255)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_i = var0.b())
               .a()
         );
      this.f_A = this.f_o.a(new ColorSetting.I_a().b("sub-text-color").d("Descriptions, values and hints.").a(191, 191, 191, 255).a(var0 -> {
         com.duelsenjoyer.client.theme.ThemeManager.f_j = var0.b();
         com.duelsenjoyer.client.theme.ThemeManager.f_k = com.duelsenjoyer.client.theme.ThemeManager.a(var0.b(), com.duelsenjoyer.client.theme.ThemeManager.f_d, 0.35F);
      }).a());
      this.f_B = this.f_o
         .a(new ColorSetting.I_a().b("outline-color").d("Borders and separators.").a(255, 255, 255, 44).a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_l = var0.b()).a());
      this.f_C = this.f_p
         .a(
            new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemeManager.I_e>().b("background-animation").d("Animated background behind the menu.")
                     .a(com.duelsenjoyer.client.theme.ThemeManager.I_e.Aurora)
                  .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_n = var0.ordinal())
               .a()
         );
      this.f_E = this.f_p
         .a(
            new BoolSetting.I_a()
               .b("background-blur")
               .d("Blurs the game behind the menu (GPU cost, off by default).")
               .a(false)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_s = var0)
               .a()
         );
      this.f_F = this.f_p
         .a(
            new IntSetting.I_a()
               .b("background-dim")
               .d("How strongly the game behind the menu is darkened.")
               .a(Integer.valueOf(45))
               .a(0, 90)
               .b(0, 90)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_t = var0)
               .a()
         );
      this.f_D = this.f_p
         .a(
            new BoolSetting.I_a()
               .b("rounded-corners")
               .d("Rounded panels and cards instead of sharp rectangles.")
               .a(true)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_r = var0)
               .a()
         );
      this.f_I = this.f_p
         .a(new IntSetting.I_a().b("theme-version").d("Internal: colour preset version.").a(Integer.valueOf(0)).a(0, 9).a(() -> false).a(var0 -> {}).a());
      SettingGroup var2 = this.f_f.a("Sounds & Motion");
      this.f_J = var2.a(
         new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemeManager.I_f>().b("sound-pack")
                  .d("Sound set of the menu: hover, click, toggles, tabs, sliders, open and close.")
                  .a(com.duelsenjoyer.client.theme.ThemeManager.I_f.Creamy)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_u = var0.ordinal())
            .a()
      );
      this.f_K = var2.a(
         new BoolSetting.I_a().b("hover-sounds").d("Soft tap when the mouse moves onto a button.").a(true).a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_v = var0).a()
      );
      this.f_O = var2.a(
         new IntSetting.I_a()
            .b("ui-volume")
            .d("Volume of the menu sounds, in percent.")
            .a(Integer.valueOf(70))
            .a(0, 100)
            .b(0, 100)
            .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_w = var0)
            .a()
      );
      this.f_S = var2.a(
         new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemeManager.I_d>().b("animation-style")
                  .d("Feel of every menu animation: Smooth, Snappy, Bouncy, Calm or Reduced (almost instant).")
                  .a(com.duelsenjoyer.client.theme.ThemeManager.I_d.Smooth)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_D = var0.ordinal())
            .a()
      );
      this.f_P = var2.a(
         new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemeManager.I_g>().b("page-transition").d("How a page appears when you switch tabs.")
                  .a(com.duelsenjoyer.client.theme.ThemeManager.I_g.Slide)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_x = var0.ordinal())
            .a()
      );
      this.f_Q = var2.a(
         new EnumSetting.I_a<com.duelsenjoyer.client.theme.ThemeManager.I_b>().b("click-effect").d("Ripple or pulse where you click a button.")
                  .a(com.duelsenjoyer.client.theme.ThemeManager.I_b.Ripple)
               .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_y = var0.ordinal())
            .a()
      );
      this.f_R = var2.a(
         new IntSetting.I_a()
            .b("animation-speed")
            .d("Speed of every menu animation, in percent.")
            .a(Integer.valueOf(100))
            .a(25, 300)
            .b(50, 200)
            .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_z = var0)
            .a()
      );
      this.f_L = var2.a(
         new IntSetting.I_a()
            .b("glow-strength")
            .d("How strongly accents, toggles and the window glow, in percent.")
            .a(Integer.valueOf(100))
            .a(0, 200)
            .b(0, 200)
            .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_A = var0)
            .a()
      );
      this.f_M = var2.a(
         new IntSetting.I_a()
            .b("window-scenery")
            .d("How visible the theme picture inside the menu window is (Christmas tree, skyline ...), in percent. 0 = off.")
            .a(Integer.valueOf(100))
            .a(0, 200)
            .b(0, 200)
            .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_B = var0)
            .a()
      );
      this.f_N = var2.a(
         new BoolSetting.I_a()
            .b("window-decor")
            .d("Theme decorations around the menu window (lights, garlands, charms ...).")
            .a(true)
            .a(var0 -> com.duelsenjoyer.client.theme.ThemeManager.f_C = var0)
            .a()
      );
   }

   public void a() {
      if (this.f_I.get() < 5) {
         this.f_q.f();
         this.f_r.f();
         this.f_s.f();
         this.f_t.f();
         this.f_u.f();
         this.f_v.f();
         this.f_w.f();
         this.f_x.f();
         this.f_y.f();
         this.f_z.f();
         this.f_A.f();
         this.f_B.f();
         this.f_C.f();
         this.f_E.f();
         this.f_F.f();
         this.f_D.f();
         this.f_I.e(5);
         this.c(this.f_q.get());
         com.duelsenjoyer.client.ConfigManager.b();
      }

      if (this.f_I.get() < 6) {
         this.f_O.f();
         this.f_I.e(6);
         com.duelsenjoyer.client.ConfigManager.b();
      }

      if (this.f_I.get() < 7) {
         com.duelsenjoyer.client.theme.ThemePreset var1 = this.f_q.get();
         this.c(var1);
         this.f_C.e(var1.pattern);
         this.f_I.e(7);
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

         this.f_I.e(8);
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
      this.f_S.e(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private void d() {
      this.f_q.f();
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
         this.f_q.e(var1);
         this.c(var1);
         com.duelsenjoyer.client.ConfigManager.b();
      }
   }

   public com.duelsenjoyer.client.theme.ThemePreset c() {
      return this.f_q.get();
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_e var1) {
      this.f_C.e(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void a(int var1) {
      this.f_r.e(new SettingColor(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, 255));
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_f var1) {
      this.f_J.e(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void a(boolean var1) {
      this.f_D.e(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void b(boolean var1) {
      this.f_E.e(var1);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void c(boolean var1) {
      this.f_t.e(var1 ? com.duelsenjoyer.client.theme.ThemeManager.I_a.Pulse : com.duelsenjoyer.client.theme.ThemeManager.I_a.Static);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public void a(com.duelsenjoyer.client.theme.ThemeManager.I_e var1, boolean var2) {
      this.f_C.e(var1);
      this.f_E.e(var2);
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private void b(com.duelsenjoyer.client.theme.ThemePreset var1) {
      if (this.f_C != null) {
         this.f_C.e(var1.pattern);
      }
   }

   private void c(com.duelsenjoyer.client.theme.ThemePreset var1) {
      com.duelsenjoyer.client.theme.ThemeManager.f_o = var1.ordinal();
      this.f_r.e(b(var1.primary));
      this.f_s.e(b(var1.secondary));
      this.f_u.e(b(var1.panelBg()));
      this.f_v.e(b(var1.headerBg()));
      this.f_w.e(b(var1.moduleBg()));
      this.f_x.e(b(var1.moduleHover()));
      this.f_y.e(b(var1.moduleActiveBg()));
   }

   private static SettingColor b(int var0) {
      return new SettingColor(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >>> 24);
   }

   @Override
   public void a(JsonObject var1, boolean var2) {
      Lang.I_a var3 = Lang.a();

      try {
         super.a(var1, var2);
      } finally {
         this.f_T.e(var3);
      }
   }
}
