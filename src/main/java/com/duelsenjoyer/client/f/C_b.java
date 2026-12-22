package com.duelsenjoyer.client.f;

public enum C_b {
   AuroraNight("Aurora Night", "Polar night, emerald + violet northern lights", -13315175, -5796870, -16446700, true, C_a.I_e.Aurora, C_a.I_c.Beanie),
   Synthwave("Synthwave", "Neon magenta + cyan over a retro grid", -757066, -14494738, -15857896, true, C_a.I_e.Synthwave, C_a.I_c.Shades),
   RainyNight("Rainy Night", "Wet asphalt blue + streetlight amber", -10443270, -278748, -16315630, true, C_a.I_e.Rain, C_a.I_c.Umbrella),
   CozyAutumn("Cozy Autumn", "Maple red + pumpkin gold on warm cocoa", -429290, -278748, -15594745, true, C_a.I_e.Autumn, C_a.I_c.Leaf),
   DeepSea("Deep Sea", "Abyss blue + glowing cyan", -14494738, -12877066, -16576486, true, C_a.I_e.DeepSea, C_a.I_c.Fish),
   Sakura("Sakura", "Blossom pink on dusk plum", -757066, -274456, -15463662, true, C_a.I_e.Sakura, C_a.I_c.Blossom),
   Christmas("Christmas", "Pine night, candy red + candle gold", -1096636, -208051, -16314099, true, C_a.I_e.Snowfall, C_a.I_c.SantaHat),
   Halloween("Halloween", "Pumpkin orange + witchy purple", -429290, -4160260, -15922926, true, C_a.I_e.Haunted, C_a.I_c.WitchHat),
   NewYear("New Year", "Midnight blue + champagne gold", -340971, -2037761, -16184810, true, C_a.I_e.Fireworks, C_a.I_c.PartyHat),
   Summer("Summer", "Sunset coral + lagoon teal on warm dusk", -28821, -13773633, -15594990, true, C_a.I_e.Summer, C_a.I_c.SunHat),
   Stardust("Stardust", "Deep space nebula, periwinkle + rose starlight", -5917444, -415532, -16447985, true, C_a.I_e.Stardust, C_a.I_c.Planet),
   Dreamscape("Dreamscape", "Pastel aurora + floating orbs on twilight violet", -10556716, -1004548, -15856865, true, C_a.I_e.Dreamscape, C_a.I_c.Sparkle),
   Media(
      "Media Theme",
      "Studio lights, liquid gold and silk in violet and rose. Only for Medias of our Discord",
      -5214977,
      -16051,
      -16054508,
      true,
      C_a.I_e.Media,
      C_a.I_c.Crown
   );

   public final String display;
   public final String description;
   public final int primary;
   public final int secondary;
   public final int base;
   public final boolean glass;
   public final C_a.I_e pattern;
   public final C_a.I_c decor;
   public static final C_b[] ALL = values();

   C_b(String var3, String var4, int var5, int var6, int var7, boolean var8, C_a.I_e var9, C_a.I_c var10) {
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

   public static C_b get(int var0) {
      C_b[] var1 = ALL;
      return var1[Math.max(0, Math.min(var1.length - 1, var0))];
   }

   public int panelBg() {
      return C_a.a(C_a.a(this.base, this.primary, 0.05F), this.glass ? 0.84F : 0.97F);
   }

   public int headerBg() {
      return C_a.a(C_a.a(C_a.a(this.base, -16777216, 0.35F), this.primary, 0.06F), this.glass ? 0.8F : 0.98F);
   }

   public int moduleBg() {
      return C_a.a(C_a.a(this.base, -1, 0.05F), this.primary, 0.05F);
   }

   public int moduleHover() {
      return C_a.a(C_a.a(this.base, -1, 0.09F), this.primary, 0.1F);
   }

   public int moduleActiveBg() {
      return C_a.a(this.base, this.primary, 0.3F);
   }

   public void apply() {
      C_a.f_o = this.ordinal();
      C_a.f_b = this.primary;
      C_a.f_c = this.secondary;
      C_a.f_d = this.panelBg();
      C_a.f_e = this.headerBg();
      C_a.f_f = this.moduleBg();
      C_a.f_g = this.moduleHover();
      C_a.f_h = this.moduleActiveBg();
   }
}
