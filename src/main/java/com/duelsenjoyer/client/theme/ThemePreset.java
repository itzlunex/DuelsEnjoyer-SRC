package com.duelsenjoyer.client.theme;

public enum ThemePreset {
   AuroraNight("Aurora Night", "Polar night, emerald + violet northern lights", -13315175, -5796870, -16446700, true, ThemeManager.I_e.Aurora, ThemeManager.I_c.Beanie),
   Synthwave("Synthwave", "Neon magenta + cyan over a retro grid", -757066, -14494738, -15857896, true, ThemeManager.I_e.Synthwave, ThemeManager.I_c.Shades),
   RainyNight("Rainy Night", "Wet asphalt blue + streetlight amber", -10443270, -278748, -16315630, true, ThemeManager.I_e.Rain, ThemeManager.I_c.Umbrella),
   CozyAutumn("Cozy Autumn", "Maple red + pumpkin gold on warm cocoa", -429290, -278748, -15594745, true, ThemeManager.I_e.Autumn, ThemeManager.I_c.Leaf),
   DeepSea("Deep Sea", "Abyss blue + glowing cyan", -14494738, -12877066, -16576486, true, ThemeManager.I_e.DeepSea, ThemeManager.I_c.Fish),
   Sakura("Sakura", "Blossom pink on dusk plum", -757066, -274456, -15463662, true, ThemeManager.I_e.Sakura, ThemeManager.I_c.Blossom),
   Christmas("Christmas", "Pine night, candy red + candle gold", -1096636, -208051, -16314099, true, ThemeManager.I_e.Snowfall, ThemeManager.I_c.SantaHat),
   Halloween("Halloween", "Pumpkin orange + witchy purple", -429290, -4160260, -15922926, true, ThemeManager.I_e.Haunted, ThemeManager.I_c.WitchHat),
   NewYear("New Year", "Midnight blue + champagne gold", -340971, -2037761, -16184810, true, ThemeManager.I_e.Fireworks, ThemeManager.I_c.PartyHat),
   Summer("Summer", "Sunset coral + lagoon teal on warm dusk", -28821, -13773633, -15594990, true, ThemeManager.I_e.Summer, ThemeManager.I_c.SunHat),
   Stardust("Stardust", "Deep space nebula, periwinkle + rose starlight", -5917444, -415532, -16447985, true, ThemeManager.I_e.Stardust, ThemeManager.I_c.Planet),
   Dreamscape("Dreamscape", "Pastel aurora + floating orbs on twilight violet", -10556716, -1004548, -15856865, true, ThemeManager.I_e.Dreamscape, ThemeManager.I_c.Sparkle),
   Media(
      "Media Theme",
      "Studio lights, liquid gold and silk in violet and rose. Only for Medias of our Discord",
      -5214977,
      -16051,
      -16054508,
      true,
      ThemeManager.I_e.Media,
      ThemeManager.I_c.Crown
   );

   public final String display;
   public final String description;
   public final int primary;
   public final int secondary;
   public final int base;
   public final boolean glass;
   public final ThemeManager.I_e pattern;
   public final ThemeManager.I_c decor;
   public static final ThemePreset[] ALL = values();

   ThemePreset(String var3, String var4, int var5, int var6, int var7, boolean var8, ThemeManager.I_e var9, ThemeManager.I_c var10) {
      this.display = var3;
      this.description = var4;
      this.primary = var5;
      this.secondary = var6;
      this.base = var7;
      this.glass = var8;
      this.pattern = var9;
      this.decor = var10;
   }

   public boolean locked() {
      return false;
   }

   public static ThemePreset get(int var0) {
      ThemePreset[] var1 = ALL;
      return var1[Math.max(0, Math.min(var1.length - 1, var0))];
   }

   public int panelBg() {
      return ThemeManager.a(ThemeManager.a(this.base, this.primary, 0.05F), this.glass ? 0.84F : 0.97F);
   }

   public int headerBg() {
      return ThemeManager.a(ThemeManager.a(ThemeManager.a(this.base, -16777216, 0.35F), this.primary, 0.06F), this.glass ? 0.8F : 0.98F);
   }

   public int moduleBg() {
      return ThemeManager.a(ThemeManager.a(this.base, -1, 0.05F), this.primary, 0.05F);
   }

   public int moduleHover() {
      return ThemeManager.a(ThemeManager.a(this.base, -1, 0.09F), this.primary, 0.1F);
   }

   public int moduleActiveBg() {
      return ThemeManager.a(this.base, this.primary, 0.3F);
   }

   public void apply() {
      ThemeManager.f_o = this.ordinal();
      ThemeManager.f_b = this.primary;
      ThemeManager.f_c = this.secondary;
      ThemeManager.f_d = this.panelBg();
      ThemeManager.f_e = this.headerBg();
      ThemeManager.f_f = this.moduleBg();
      ThemeManager.f_g = this.moduleHover();
      ThemeManager.f_h = this.moduleActiveBg();
   }
}
