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
   private final ClassAK.I_c f_E = new ClassAK.I_c();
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
      super(com.duelsenjoyer.client.module.Category.f_e, "spotify", "Spotify", "Spotify song lyrics in the sky, synced word by word.");
      f_n = this;
      this.f_j = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a("Spotify");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Lyrics Style");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Lyrics Placement");
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("online-lyrics")
            .d(
               "Sends the song title, artist, album and length to lrclib.net (free lyrics database) to download the synced lyrics. Nothing else is sent. Without it nothing is shown."
            )
            .a(true)
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("audio-latency")
            .d(
               "The only sync knob you may ever need: the delay of your audio output in milliseconds. Everything else syncs automatically. Leave it at 50 for speakers or wired headphones; set about 150-250 for Bluetooth, if the words feel a touch early."
            )
            .a(Double.valueOf(50.0))
            .a(0.0, 400.0)
            .b(0.0, 300.0)
            .a(0)
            .c()
      );
      this.f_r = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("lyrics-animation"))
                  .d(
                     "How the words appear. Every style shows tilted 3D words composed in the sky, each word arriving exactly when it is sung. Word Cloud = words fly and spin into a scattered cluster. Constellation = words are born from stars joined by faint lines. Spiral Galaxy = words orbit in on a tilted disc. Cascade = words tumble down from different depths and bounce. Sticker Pile = words slap down like stickers. Hyperspace = words fly in from behind you with speed lines. Ripple Pond = words rise out of water, every word sends a ripple. Petal Drift = words float down like petals."
                  ))
               .a(Spotify.I_a.Scatter))
            .a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("lyrics-theme-colour")
            .c("Match Theme")
            .d(
               "Match your GUI theme: letters, glow, 3D depth, shadows, stars and sparkles use the colours of the active theme (primary, secondary and its dark base) instead of the album cover colour. Off = album cover colour (the theme is used while no cover colour is known)."
            )
            .a(false)
            .a()
      );
      this.f_s = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("spotify-size")
            .d("How big the lyrics are in the sky.")
            .a(Double.valueOf(16.0))
            .a(4.0, 60.0)
            .b(6.0, 40.0)
            .a(0)
            .c()
      );
      this.f_t = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("lyrics-weight"))
                  .d("Thickness of the letters."))
               .a(Spotify.I_b.ExtraBold))
            .a()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("spotify-next-line").d("Shows the next line small and faint below the current one.").a(false).a()
      );
      this.f_w = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("spotify-glow")
            .d("A soft glow around the letters in the colour of the album cover (or the theme).")
            .a(true)
            .a()
      );
      this.f_x = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("spotify-depth").d("Gives the letters a little 3D depth.").a(true).a());
      this.f_y = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("spotify-follow-camera")
            .d("Follow my view: the lyrics slowly drift to wherever you look. Off = they hang fixed at one spot in the sky (direction + height below).")
            .a(false)
            .a()
      );
      this.f_z = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("spotify-direction")
            .d("Compass direction of the lyrics in degrees: 0 = south, 90 = west, 180 = north, 270 = east.")
            .a(Double.valueOf(180.0))
            .a(0.0, 360.0)
            .b(0.0, 360.0)
            .a(0)
            .a(() -> !this.f_y.get())
            .c()
      );
      this.f_A = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("spotify-height")
            .d("How high above the horizon the lyrics hang, in degrees.")
            .a(Double.valueOf(28.0))
            .a(0.0, 85.0)
            .b(0.0, 80.0)
            .a(0)
            .c()
      );
   }

   @Override
   public void g() {
      this.a(1.0F);
      this.f_F = 0.0F / 0.0F;
      this.f_J = 0L;
      if (this.b() < 0.01F) {
         this.f_G = 0.0F;
         ClassAK.a();
      }

      com.duelsenjoyer.client.util.SpotifyBridge.a();
   }

   @Override
   public void h() {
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
      return !this.i() && this.f_C == 0.0F && System.currentTimeMillis() - this.f_D >= 1200L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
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
         if (!var0.i() && var0.c()) {
            ClassAK.b();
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
         ClassAK.I_c var13 = this.f_E;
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
         ClassAK.a(var13);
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
