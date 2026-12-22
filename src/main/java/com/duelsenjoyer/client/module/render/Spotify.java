package com.duelsenjoyer.client.module.render;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public final class Spotify extends com.duelsenjoyer.client.module.Module {
   public static final String[] f_m = new String[]{
      "online-lyrics",
      "audio-latency",
      "lyrics-animation",
      "spotify-size",
      "lyrics-weight",
      "lyrics-theme-colour",
      "spotify-next-line",
      "spotify-glow",
      "spotify-depth",
      "spotify-follow-camera",
      "spotify-direction",
      "spotify-height"
   };
   private static Spotify f_n;
   private static final long f_o = 1200L;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Spotify.I_a> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Spotify.I_b> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A;
   private float f_B;
   private float f_C;
   private long f_D;
   private final SkyLabelRenderer.I_c f_E = new SkyLabelRenderer.I_c();
   private float f_F = 0.0F / 0.0F;
   private float f_G;
   private int f_H;
   private static float f_I;
   private long f_J;
   private final int[] f_K = new int[3];

   private static int a(int var0, int var1, float var2) {
      if (var0 == var1) {
         f_I = 0.0F;
         return var1;
      }

      f_I += var2;
      int var3 = Math.max(
         Math.abs((var0 >> 16 & 0xFF) - (var1 >> 16 & 0xFF)),
         Math.max(Math.abs((var0 >> 8 & 0xFF) - (var1 >> 8 & 0xFF)), Math.abs((var0 & 0xFF) - (var1 & 0xFF)))
      );
      if (f_I * var3 < 1.0F && f_I < 1.0F) {
         return var0;
      }

      float var4 = Math.min(1.0F, f_I);
      f_I = 0.0F;
      int var5 = b(var0 >> 16 & 0xFF, var1 >> 16 & 0xFF, var4);
      int var6 = b(var0 >> 8 & 0xFF, var1 >> 8 & 0xFF, var4);
      int var7 = b(var0 & 0xFF, var1 & 0xFF, var4);
      return var1 & 0xFF000000 | var5 << 16 | var6 << 8 | var7;
   }

   private static int b(int var0, int var1, float var2) {
      float var3 = (var1 - var0) * var2;
      return var0 + (var3 > 0.0F ? (int)Math.ceil(var3) : (int)Math.floor(var3));
   }

   public Spotify() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "spotify", "Spotify", "Spotify song lyrics in the sky, synced word by word.");
      f_n = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.createGroup("Spotify");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Lyrics Style");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Lyrics Placement");
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("online-lyrics")
            .description(
               "Sends the song title, artist, album and length to lrclib.net (free lyrics database) to download the synced lyrics. Nothing else is sent. Without it nothing is shown."
            )
            .defaultValue(true)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("audio-latency")
            .description(
               "The only sync knob you may ever need: the delay of your audio output in milliseconds. Everything else syncs automatically. Leave it at 50 for speakers or wired headphones; set about 150-250 for Bluetooth, if the words feel a touch early."
            )
            .defaultValue(Double.valueOf(50.0))
            .range(0.0, 400.0)
            .sliderRange(0.0, 300.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_r = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("lyrics-animation"))
                  .description(
                     "How the words appear. Every style shows tilted 3D words composed in the sky, each word arriving exactly when it is sung. Word Cloud = words fly and spin into a scattered cluster. Constellation = words are born from stars joined by faint lines. Spiral Galaxy = words orbit in on a tilted disc. Cascade = words tumble down from different depths and bounce. Sticker Pile = words slap down like stickers. Hyperspace = words fly in from behind you with speed lines. Ripple Pond = words rise out of water, every word sends a ripple. Petal Drift = words float down like petals."
                  ))
               .defaultValue(Spotify.I_a.Scatter))
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("lyrics-theme-colour")
            .title("Match Theme")
            .description(
               "Match your GUI theme: letters, glow, 3D depth, shadows, stars and sparkles use the colours of the active theme (primary, secondary and its dark base) instead of the album cover colour. Off = album cover colour (the theme is used while no cover colour is known)."
            )
            .defaultValue(false)
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("spotify-size")
            .description("How big the lyrics are in the sky.")
            .defaultValue(Double.valueOf(16.0))
            .range(4.0, 60.0)
            .sliderRange(6.0, 40.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_t = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("lyrics-weight"))
                  .description("Thickness of the letters."))
               .defaultValue(Spotify.I_b.ExtraBold))
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("spotify-next-line").description("Shows the next line small and faint below the current one.").defaultValue(false).build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("spotify-glow")
            .description("A soft glow around the letters in the colour of the album cover (or the theme).")
            .defaultValue(true)
            .build()
      );
      this.f_x = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("spotify-depth").description("Gives the letters a little 3D depth.").defaultValue(true).build());
      this.f_y = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("spotify-follow-camera")
            .description("Follow my view: the lyrics slowly drift to wherever you look. Off = they hang fixed at one spot in the sky (direction + height below).")
            .defaultValue(false)
            .build()
      );
      this.f_z = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("spotify-direction")
            .description("Compass direction of the lyrics in degrees: 0 = south, 90 = west, 180 = north, 270 = east.")
            .defaultValue(Double.valueOf(180.0))
            .range(0.0, 360.0)
            .sliderRange(0.0, 360.0)
            .decimalPlaces(0)
            .visible(() -> !this.f_y.get())
            .build()
      );
      this.f_A = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("spotify-height")
            .description("How high above the horizon the lyrics hang, in degrees.")
            .defaultValue(Double.valueOf(28.0))
            .range(0.0, 85.0)
            .sliderRange(0.0, 80.0)
            .decimalPlaces(0)
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.a(1.0F);
      this.f_F = 0.0F / 0.0F;
      this.f_J = 0L;
      if (this.b() < 0.01F) {
         this.f_G = 0.0F;
         SkyLabelRenderer.a();
      }

      com.duelsenjoyer.client.util.SpotifyBridge.a();
   }

   @Override
   public void onDeactivate() {
      this.a(0.0F);
      com.duelsenjoyer.client.util.SpotifyBridge.b();
   }

   private void a(float var1) {
      this.f_B = this.b();
      this.f_C = var1;
      this.f_D = System.currentTimeMillis();
   }

   private float b() {
      float var1 = Math.min(1.0F, (float)(System.currentTimeMillis() - this.f_D) / 1200.0F);
      return this.f_B + (this.f_C - this.f_B) * var1 * var1 * (3.0F - 2.0F * var1);
   }

   private boolean c() {
      return !this.isActive() && this.f_C == 0.0F && System.currentTimeMillis() - this.f_D >= 1200L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      com.duelsenjoyer.client.util.SpotifyBridge.a();
   }

   private boolean b(int[] var1) {
      int var2 = com.duelsenjoyer.client.util.SpotifyBridge.m();
      if (!this.f_u.get() && var2 != 0) {
         var1[0] = var2 | 0xFF000000;
         var1[1] = 0;
         var1[2] = 0;
         return false;
      }

      com.duelsenjoyer.client.theme.ThemePreset var3 = com.duelsenjoyer.client.theme.ThemePreset.get(com.duelsenjoyer.client.theme.ThemeManager.f_o);
      int var4 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
      int var5 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
      int var6 = var3.base | 0xFF000000;
      com.duelsenjoyer.client.theme.ThemePreset var7 = SkyPainter.e();
      if (var7 != null && var7 != var3) {
         float var8 = Math.min(1.0F, SkyPainter.t());
         var4 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var4, var7.primary | 0xFF000000, var8);
         var5 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var5, var7.secondary | 0xFF000000, var8);
         var6 = com.duelsenjoyer.client.util.FxTextureRenderer.a(var6, var7.base | 0xFF000000, var8);
      }

      var1[0] = var4;
      var1[1] = var5;
      var1[2] = var6;
      return true;
   }

   public static boolean a(int[] var0) {
      Spotify var1 = f_n;
      boolean var2;
      if (var1 == null) {
         var0[0] = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         var0[1] = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         var0[2] = com.duelsenjoyer.client.theme.ThemePreset.get(com.duelsenjoyer.client.theme.ThemeManager.f_o).base | 0xFF000000;
         var2 = true;
      } else {
         var2 = var1.b(var0);
      }

      if (var0[1] == 0) {
         var0[1] = a(var0[0]);
      }

      var0[2] = var0[2] != 0 ? com.duelsenjoyer.client.util.FxTextureRenderer.a(var0[2] | 0xFF000000, var0[0], 0.3F) : com.duelsenjoyer.client.util.FxTextureRenderer.a(var0[0], -16777216, 0.8F);
      return var2;
   }

   public static int a(int var0) {
      float[] var1 = Color.RGBtoHSB(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, null);
      float var2 = var1[0] + 0.12F;
      return Color.HSBtoRGB(var2 - (float)Math.floor(var2), Math.max(0.35F, var1[1]), Math.max(0.6F, var1[2])) | 0xFF000000;
   }

   public static void a() {
      Spotify var0 = f_n;
      if (var0 != null) {
         if (!var0.isActive() && var0.c()) {
            SkyLabelRenderer.b();
         } else {
            try {
               var0.d();
            } catch (Throwable var2) {
               com.duelsenjoyer.client.util.FxTextureRenderer.a(null, 0, false);
               com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyLyrics.render", var2);
            }
         }
      }
   }

   private void d() {
      long var1 = System.nanoTime();
      float var3 = this.f_J == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - this.f_J) / 1.0E9F);
      this.f_J = var1;
      Minecraft var4 = Minecraft.getInstance();
      com.duelsenjoyer.client.util.SpotifyBridge.I_d var5 = com.duelsenjoyer.client.util.SpotifyBridge.c();
      com.duelsenjoyer.client.util.LyricsUtil.I_c var6 = var5.m_c() && this.f_p.get() ? com.duelsenjoyer.client.util.LyricsUtil.a(var5) : null;
      boolean var7 = var6 != null && var6.f_a == com.duelsenjoyer.client.util.LyricsUtil.I_e.READY && !var6.f_b.isEmpty();
      float var8 = var7 ? (var5.m_h() ? 1.0F : 0.6F) : 0.0F;
      this.f_G = this.f_G + (var8 - this.f_G) * (1.0F - (float)Math.exp(-3.0F * var3));
      if (var7 && !(this.f_G < 0.01F) && !var4.gui.hud.isHidden()) {
         float var9 = this.f_y.get() ? var4.gameRenderer.mainCamera().yRot() : this.f_z.get().floatValue();
         if (!Float.isNaN(this.f_F) && this.f_y.get()) {
            float var10 = Mth.wrapDegrees(var9 - this.f_F);
            this.f_F = this.f_F + var10 * (1.0F - (float)Math.exp(-1.4F * var3));
         } else {
            this.f_F = var9;
         }

         int[] var14 = this.f_K;
         boolean var11 = this.b(var14);
         int var12 = var14[0];
         this.f_H = this.f_H == 0 ? var12 : a(this.f_H, var12, 1.0F - (float)Math.exp(-3.0F * var3));
         SkyLabelRenderer.I_c var13 = this.f_E;
         var13.f_a = var6.f_b;
         var13.f_b = com.duelsenjoyer.client.util.SpotifyBridge.e() - Math.round(this.f_q.get());
         var13.f_c = this.f_F;
         var13.f_d = this.f_A.get().floatValue();
         var13.f_e = this.f_s.get().floatValue() * 0.3F;
         var13.f_f = this.f_G * this.b();
         var13.f_g = this.f_H;
         var13.f_h = var11 ? var14[1] : 0;
         var13.f_i = var11 ? var14[2] : 0;
         var13.f_j = var11;
         var13.f_k = this.f_w.get();
         var13.f_l = this.f_x.get();
         var13.f_m = this.f_v.get();
         var13.f_n = this.f_r.get().ordinal();
         var13.f_o = this.f_t.get() == Spotify.I_b.ExtraBold ? 1 : 0;
         SkyLabelRenderer.a(var13);
      }
   }

   public enum I_a {
      Scatter("Word Cloud"),
      Constellation("Constellation"),
      Galaxy("Spiral Galaxy"),
      Cascade("Cascade"),
      Stickers("Sticker Pile"),
      Warp("Hyperspace"),
      Ripple("Ripple Pond"),
      Petals("Petal Drift");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_b {
      Bold("Bold"),
      ExtraBold("Extra Bold");

      private final String display;

      I_b(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
