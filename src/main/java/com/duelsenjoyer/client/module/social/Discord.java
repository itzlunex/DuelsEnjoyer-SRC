package com.duelsenjoyer.client.module.social;

import com.duelsenjoyer.client.util.Render2DUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.joml.Matrix3x2fStack;

public final class Discord extends com.duelsenjoyer.client.module.Module implements com.duelsenjoyer.client.gui.HudEditorScreen.I_a {
   public static final String f_m = "";
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<String> f_v;
   private final com.duelsenjoyer.client.setting.Setting<String> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_y;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_K;
   private final com.duelsenjoyer.client.setting.Setting<String> f_L;
   private final com.duelsenjoyer.client.setting.Setting<String> f_M;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_N;
   private final int[] f_O = new int[4];
   private int f_P;
   private long f_Q = System.currentTimeMillis();
   private String f_R = "";
   private boolean f_S;
   private final Map<String, Float> f_T = new HashMap<>();
   private long f_U;
   private static final float f_V = 14.0F;
   private static final float f_W = 128.0F;
   private static final float f_X = 5.0F;

   public Discord() {
      super(
         com.duelsenjoyer.client.module.Category.f_g,
         "discord",
         "Discord",
         "Shows DuelsEnjoyer Client on your Discord profile and lets you control Discord voice in game: mute, deafen, volumes, who is talking."
      );
      this.f_j = false;
      this.f_k = true;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a("Presence");
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Voice");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("HUD");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.f_f.a("Advanced");
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("rich-presence").d("Shows on your Discord profile that you are playing DuelsEnjoyer Client.").a(true).a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-server").d("Shows where you play: server, singleplayer or main menu.").a(true).a(this.f_n::get).a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("hide-address")
            .d("Hides the server address and only says that you play multiplayer.")
            .a(false)
            .a(() -> this.f_n.get() && this.f_o.get())
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-dimension").d("Adds the dimension you are in (Overworld, Nether, End).").a(false).a(this.f_n::get).a()
      );
      this.f_r = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-modules").d("Adds how many modules are turned on.").a(false).a(this.f_n::get).a());
      this.f_s = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-elapsed").d("Shows how long you have been playing.").a(true).a(this.f_n::get).a());
      this.f_t = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("timer-per-server")
            .d("Restarts the timer when you join another server or world.")
            .a(true)
            .a(() -> this.f_n.get() && this.f_s.get())
            .a()
      );
      this.f_u = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-button").d("Adds a button to your profile that opens a link.").a(false).a(this.f_n::get).a()
      );
      this.f_v = var1.a(
         new com.duelsenjoyer.client.setting.StringSetting.I_a()
            .b("button-label")
            .d("Text on the button (up to 32 characters).")
            .a("DuelsEnjoyer Client")
            .a(() -> this.f_n.get() && this.f_u.get())
            .c()
      );
      this.f_w = var1.a(
         new com.duelsenjoyer.client.setting.StringSetting.I_a()
            .b("button-url")
            .d("Link the button opens (must start with https://).")
            .a("")
            .a(() -> this.f_n.get() && this.f_u.get())
            .c()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("open-editor")
            .c("Open Discord Overlay")
            .d("Opens the Discord overlay: link your account, mute, deafen, volumes and voice channels.")
            .a(false)
            .a(var1x -> {
               if (var1x) {
                  this.f_a.execute(() -> {
                     this.z().e(false);
                     com.duelsenjoyer.client.gui.DiscordPanel.a();
                  });
               }
            })
            .a()
      );
      this.f_y = var2.a(
         new com.duelsenjoyer.client.setting.KeybindSetting.I_a()
            .b("overlay-key")
            .d("Key that opens the Discord overlay in game.")
            .a(() -> this.f_a.execute(com.duelsenjoyer.client.gui.DiscordPanel::a))
            .a()
      );
      this.f_z = var2.a(new com.duelsenjoyer.client.setting.KeybindSetting.I_a().b("mute-key").d("Key that mutes or unmutes your microphone in Discord.").a(this::E).a());
      this.f_A = var2.a(new com.duelsenjoyer.client.setting.KeybindSetting.I_a().b("deafen-key").d("Key that deafens or undeafens you in Discord.").a(this::F).a());
      this.f_B = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("action-sounds").d("Plays a soft sound when you mute or deafen.").a(true).a());
      this.f_C = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("hotkey-toasts").d("Shows a small notification when a hotkey changes mute or deafen.").a(true).a()
      );
      this.f_D = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("voice-hud").d("Shows your voice channel and who is talking on the screen.").a(true).a());
      this.f_E = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("only-speaking").d("Only lists people while they are talking.").a(false).a(this.f_D::get).a());
      this.f_F = var3.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("max-members")
            .d("How many people the list shows at most.")
            .a(Integer.valueOf(8))
            .a(1, 25)
            .b(1, 15)
            .a(this.f_D::get)
            .a()
      );
      this.f_G = var3.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("hud-scale")
            .d("Size of the voice HUD in percent.")
            .a(Integer.valueOf(100))
            .a(50, 200)
            .b(50, 150)
            .a(this.f_D::get)
            .a()
      );
      this.f_H = var3.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("hud-opacity")
            .d("Opacity of the HUD background in percent.")
            .a(Integer.valueOf(70))
            .a(0, 100)
            .b(0, 100)
            .a(this.f_D::get)
            .a()
      );
      this.f_I = var3.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("open-hud-editor")
            .c("Open HUD Editor")
            .d("Click to open the HUD editor and drag the voice HUD anywhere.")
            .a(false)
            .a(this.f_D::get)
            .a(var1x -> {
               if (var1x) {
                  this.f_a.execute(() -> {
                     this.A().e(false);
                     if (this.f_a.player != null) {
                        this.f_a.gui.setScreen(new com.duelsenjoyer.client.gui.HudEditorScreen());
                     }
                  });
               }
            })
            .a()
      );
      this.f_J = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("position-x")
            .d("Horizontal anchor in percent of the screen (right half grows to the left).")
            .a(Double.valueOf(0.6))
            .a(0.0, 100.0)
            .b(0.0, 100.0)
            .a(1)
            .a(this.f_D::get)
            .c()
      );
      this.f_K = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("position-y")
            .d("Vertical anchor in percent of the screen (bottom half grows upwards).")
            .a(Double.valueOf(22.0))
            .a(0.0, 100.0)
            .b(0.0, 100.0)
            .a(1)
            .a(this.f_D::get)
            .c()
      );
      this.f_L = var4.a(
         new com.duelsenjoyer.client.setting.StringSetting.I_a()
            .b("app-id")
            .c("App ID")
            .d("Application ID of your own Discord app. Empty = the client's built-in one.")
            .a("")
            .a(var1x -> this.B())
            .c()
      );
      this.f_M = var4.a(
         new com.duelsenjoyer.client.setting.StringSetting.I_a()
            .b("redirect-uri")
            .c("Redirect URI")
            .d("Redirect URI registered under OAuth2 in your Discord app (used for the voice link).")
            .a("http://127.0.0.1")
            .a(var1x -> this.B())
            .c()
      );
      this.f_N = var4.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("debug-log")
            .d("Writes the raw Discord messages to the game log (tokens are hidden).")
            .a(false)
            .a(var1x -> this.B())
            .a()
      );
      com.duelsenjoyer.client.gui.HudEditorScreen.a(this);
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> z() {
      return this.f_x;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> A() {
      return this.f_I;
   }

   public String t() {
      String var1 = this.f_L.get() == null ? "" : this.f_L.get().trim();
      return var1.isEmpty() ? "" : var1;
   }

   public void a(String var1) {
      this.f_L.e(var1 == null ? "" : var1.trim());
      com.duelsenjoyer.client.ConfigManager.b();
   }

   public String u() {
      return this.f_M.get();
   }

   public boolean v() {
      return this.f_B.get();
   }

   public static Discord w() {
      return com.duelsenjoyer.client.module.ModuleManager.a().a(Discord.class);
   }

   private void B() {
      com.duelsenjoyer.client.util.discord.DiscordD var1 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      var1.c(this.f_M.get());
      var1.a(this.f_N.get());
      if (this.i()) {
         var1.b(this.t());
      }
   }

   @Override
   public void g() {
      com.duelsenjoyer.client.util.discord.DiscordD var1 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      var1.c(this.f_M.get());
      var1.a(this.f_N.get());
      var1.a(this.t());
      this.f_Q = System.currentTimeMillis();
      this.f_R = this.C();
      this.f_P = 0;
      if (this.t().isEmpty() && !this.f_S) {
         this.f_S = true;
         ClassV.a(
            "Discord", com.duelsenjoyer.client.Lang.a("No Application ID yet. Open the Discord overlay for the setup steps."), com.duelsenjoyer.client.theme.ThemeManager.k()
         );
      }
   }

   @Override
   public void h() {
      com.duelsenjoyer.client.util.discord.DiscordD.a().b();
      this.f_O[0] = this.f_O[1] = this.f_O[2] = this.f_O[3] = 0;
      this.f_T.clear();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      com.duelsenjoyer.client.util.discord.DiscordD var2 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      if (++this.f_P >= 20) {
         this.f_P = 0;
         var2.a(this.f_n.get() ? this.D() : null);
      }

      var2.m();
   }

   public JsonObject x() {
      return this.f_n.get() ? this.D() : null;
   }

   private String C() {
      if (this.f_a.level == null) {
         return "";
      }

      if (this.f_a.isLocalServer()) {
         return "sp";
      }

      ServerData var1 = this.f_a.getCurrentServer();
      return var1 != null && var1.ip != null ? var1.ip.toLowerCase(Locale.ROOT) : "mp";
   }

   private JsonObject D() {
      String var1 = this.C();
      if (!var1.equals(this.f_R)) {
         this.f_R = var1;
         if (this.f_t.get()) {
            this.f_Q = System.currentTimeMillis();
         }
      }

      boolean var2 = this.f_a.level == null;
      boolean var3 = !var2 && this.f_a.isLocalServer();
      String var4;
      String var5;
      String var6;
      if (var2) {
         var4 = com.duelsenjoyer.client.Lang.a("In the main menu");
         var5 = "menu";
         var6 = com.duelsenjoyer.client.Lang.a("Main menu");
      } else if (var3) {
         var4 = this.f_o.get() ? com.duelsenjoyer.client.Lang.a("Singleplayer") : com.duelsenjoyer.client.Lang.a("In game");
         var5 = "world";
         var6 = com.duelsenjoyer.client.Lang.a("Singleplayer");
      } else {
         if (!this.f_o.get()) {
            var4 = com.duelsenjoyer.client.Lang.a("In game");
         } else if (this.f_p.get()) {
            var4 = com.duelsenjoyer.client.Lang.a("Playing multiplayer");
         } else {
            var4 = com.duelsenjoyer.client.Lang.a("Playing on %s", d(var1));
         }

         var5 = "sword";
         var6 = com.duelsenjoyer.client.Lang.a("Multiplayer");
      }

      ArrayList var7 = new ArrayList();
      if (!var2 && this.f_q.get() && this.f_a.level != null) {
         var7.add(a(this.f_a.level.dimension()));
      }

      if (this.f_r.get()) {
         int var8 = 0;

         for (com.duelsenjoyer.client.module.Module var10 : com.duelsenjoyer.client.module.ModuleManager.a().b()) {
            if (var10.i()) {
               var8++;
            }
         }

         var7.add(var8 == 1 ? com.duelsenjoyer.client.Lang.a("1 module on") : com.duelsenjoyer.client.Lang.a("%s modules on", var8));
      }

      JsonObject var14 = new JsonObject();
      var14.addProperty("type", 0);
      var14.addProperty("details", a(var4, 128));
      if (!var7.isEmpty()) {
         var14.addProperty("state", a(String.join(" · ", var7), 128));
      }

      if (this.f_s.get()) {
         JsonObject var15 = new JsonObject();
         var15.addProperty("start", this.f_Q);
         var14.add("timestamps", var15);
      }

      JsonObject var16 = new JsonObject();
      var16.addProperty("large_image", "logo");
      var16.addProperty("large_text", "DuelsEnjoyer Client");
      var16.addProperty("small_image", var5);
      var16.addProperty("small_text", var6);
      var14.add("assets", var16);
      String var17 = this.f_w.get() == null ? "" : this.f_w.get().trim();
      if (this.f_u.get() && var17.matches("(?i)https?://\\S{3,500}")) {
         String var11 = this.f_v.get() != null && !this.f_v.get().isBlank() ? this.f_v.get().trim() : "DuelsEnjoyer Client";
         JsonObject var12 = new JsonObject();
         var12.addProperty("label", a(var11, 32));
         var12.addProperty("url", var17);
         JsonArray var13 = new JsonArray();
         var13.add(var12);
         var14.add("buttons", var13);
      }

      return var14;
   }

   private static String d(String var0) {
      String var1 = var0;
      if (var1.endsWith(":25565")) {
         var1 = var1.substring(0, var1.length() - 6);
      }

      return var1.isEmpty() ? "?" : var1;
   }

   private static String a(ResourceKey<Level> var0) {
      if (Level.OVERWORLD.equals(var0)) {
         return com.duelsenjoyer.client.Lang.a("Overworld");
      }

      if (Level.NETHER.equals(var0)) {
         return com.duelsenjoyer.client.Lang.a("Nether");
      }

      if (Level.END.equals(var0)) {
         return com.duelsenjoyer.client.Lang.a("The End");
      }

      String var1 = var0.identifier().getPath().replace('_', ' ');
      return var1.isEmpty() ? "?" : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   private static String a(String var0, int var1) {
      String var2 = var0 == null ? "" : var0.strip();
      if (var2.length() < 2) {
         var2 = (var2 + "  ").substring(0, 2);
      }

      return var2.length() > var1 ? var2.substring(0, var1 - 1) + "…" : var2;
   }

   private void E() {
      com.duelsenjoyer.client.util.discord.DiscordD var1 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      if (!var1.p()) {
         this.G();
      } else {
         boolean var2 = var1.w();
         this.a(var2 ? com.duelsenjoyer.client.Lang.a("Microphone muted") : com.duelsenjoyer.client.Lang.a("Microphone on"), var2);
      }
   }

   private void F() {
      com.duelsenjoyer.client.util.discord.DiscordD var1 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      if (!var1.p()) {
         this.G();
      } else {
         boolean var2 = var1.x();
         this.a(var2 ? com.duelsenjoyer.client.Lang.a("Deafened") : com.duelsenjoyer.client.Lang.a("Undeafened"), var2);
      }
   }

   private void a(String var1, boolean var2) {
      if (this.f_B.get()) {
         ClassM.b(var2 ? "off" : "on", var2 ? 0.9F : 1.1F, 0.8F);
      }

      if (this.f_C.get()) {
         ClassV.a("Discord", var1, var2 ? -42406 : -11870592);
      }
   }

   private void G() {
      ClassV.a(
         "Discord",
         com.duelsenjoyer.client.util.discord.DiscordD.a().e()
            ? com.duelsenjoyer.client.Lang.a("Link Discord in the overlay first.")
            : com.duelsenjoyer.client.Lang.a("Discord is not connected."),
         -42406
      );
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_D.get() && this.f_a.player != null && !this.f_a.gui.hud.isHidden() && !(this.f_a.gui.screen() instanceof com.duelsenjoyer.client.gui.HudEditorScreen)) {
         com.duelsenjoyer.client.util.discord.DiscordD var2 = com.duelsenjoyer.client.util.discord.DiscordD.a();
         if (var2.p() && var2.r() != null) {
            this.a(var1.f_a, false);
         } else {
            this.f_O[0] = this.f_O[1] = this.f_O[2] = this.f_O[3] = 0;
         }
      }
   }

   @Override
   public boolean a() {
      return this.i() && this.f_D.get();
   }

   @Override
   public String b() {
      return "Voice HUD";
   }

   @Override
   public void a(GuiGraphicsExtractor var1) {
      this.a(var1, true);
   }

   @Override
   public int[] c() {
      return this.f_O;
   }

   @Override
   public void a(double var1, double var3, int var5, int var6) {
      double var7 = this.f_O[2] - this.f_O[0];
      double var9 = this.f_O[3] - this.f_O[1];
      var1 = Math.max(0.0, Math.min(var5 - var7, var1));
      var3 = Math.max(0.0, Math.min(var6 - var9, var3));
      double var11 = var1 + var7 / 2.0 > var5 / 2.0 ? var1 + var7 : var1;
      double var13 = var3 + var9 / 2.0 > var6 / 2.0 ? var3 + var9 : var3;
      this.f_J.e(Math.max(0.0, Math.min(100.0, var11 * 100.0 / Math.max(1, var5))));
      this.f_K.e(Math.max(0.0, Math.min(100.0, var13 * 100.0 / Math.max(1, var6))));
   }

   @Override
   public void d() {
      this.f_J.f();
      this.f_K.f();
   }

   @Override
   public void e() {
      com.duelsenjoyer.client.ConfigManager.b();
   }

   private void a(GuiGraphicsExtractor var1, boolean var2) {
      com.duelsenjoyer.client.util.discord.DiscordD var3 = com.duelsenjoyer.client.util.discord.DiscordD.a();
      long var4 = System.nanoTime();
      float var6 = this.f_U == 0L ? 0.016F : Math.min(0.1F, (float)(var4 - this.f_U) / 1.0E9F);
      this.f_U = var4;
      String var7;
      List<com.duelsenjoyer.client.util.discord.DiscordF.I_c> var8;
      boolean var9;
      boolean var10;
      if (var3.p() && var3.r() != null) {
         var7 = var3.r().m_d();
         var8 = var3.v();
         var9 = var3.q().d();
         var10 = var3.q().e();
      } else {
         if (!var2) {
            return;
         }

         var7 = com.duelsenjoyer.client.Lang.a("Voice channel");
         var8 = List.of(
            new com.duelsenjoyer.client.util.discord.DiscordF.I_c("p1", "You", false, false, false, false, false, false, false, 100),
            new com.duelsenjoyer.client.util.discord.DiscordF.I_c("p2", "Friend", false, false, false, false, false, false, false, 100),
            new com.duelsenjoyer.client.util.discord.DiscordF.I_c("p3", "Teammate", false, true, false, false, false, false, false, 100)
         );
         var9 = false;
         var10 = false;
      }

      List<com.duelsenjoyer.client.util.discord.DiscordF.I_c> var11 = new ArrayList<>();

      for (com.duelsenjoyer.client.util.discord.DiscordF.I_c var13 : var8) {
         boolean var14 = var2 && !var3.p() ? var13.m_c().equals("p2") : var3.e(var13.m_c());
         if (!this.f_E.get() || var14) {
            var11.add(var13);
         }
      }

      int var51 = this.f_F.get();
      int var52 = Math.max(0, var11.size() - var51);
      if (var52 > 0) {
         var11 = var11.subList(0, var51);
      }

      float var53 = this.f_G.get().intValue() / 100.0F;
      float var15 = 14.0F;
      float var16 = 5.0F + var15 + var11.size() * 14.0F + (var52 > 0 ? 10.0F : 0.0F) + 5.0F - (var11.isEmpty() ? 2.0F : 0.0F);
      int var17 = var1.guiWidth();
      int var18 = var1.guiHeight();
      float var19 = 128.0F * var53;
      float var20 = var16 * var53;
      double var21 = this.f_J.get() / 100.0;
      double var23 = this.f_K.get() / 100.0;
      float var25 = (float)(var21 * var17);
      float var26 = (float)(var23 * var18);
      float var27 = var21 > 0.5 ? var25 - var19 : var25;
      float var28 = var23 > 0.5 ? var26 - var20 : var26;
      var27 = Math.max(2.0F, Math.min(var17 - var19 - 2.0F, var27));
      var28 = Math.max(2.0F, Math.min(var18 - var20 - 2.0F, var28));
      this.f_O[0] = Math.round(var27);
      this.f_O[1] = Math.round(var28);
      this.f_O[2] = Math.round(var27 + var19);
      this.f_O[3] = Math.round(var28 + var20);
      Matrix3x2fStack var29 = var1.pose();
      var29.pushMatrix();
      var29.translate(var27, var28);
      var29.scale(var53, var53);
      float var30 = this.f_H.get().intValue() / 100.0F;
      int var31 = y();
      float var32 = com.duelsenjoyer.client.theme.ThemeManager.b(6.0F);
      if (var30 > 0.0F) {
         Render2DUtil.a(var1, 0.0F, 0.0F, 128.0F, var16, 5.0F, 0.3F * var30);
         Render2DUtil.a(var1, 0.0F, 0.0F, 128.0F, var16, var32, Render2DUtil.a(Render2DUtil.b(), 0.82F * var30));
         Render2DUtil.a(var1, 0.0F, 0.0F, 128.0F, var16, var32, 0.5F, Render2DUtil.a(Render2DUtil.a(var31, -1, 0.3F), 0.18F * var30));
      }

      float var33 = 6.0F;
      com.duelsenjoyer.client.util.discord.DiscordI.a(var1, 9.0F, var33 + 4.0F, 8.0F, Render2DUtil.a(var31, -1, 0.35F), 1.0F);
      float var34 = 22.0F;
      String var35 = a(var7, 106.0F - var34);
      Render2DUtil.b(var1, var35, 16.0F, var33, 1.0F, -723976);
      int var36 = -42390;
      com.duelsenjoyer.client.util.discord.DiscordI.a(var1, 108.0F, var33 + 4.0F, 8.0F, var9 ? var36 : -6514261, var9 ? 1.0F : 0.0F, var36);
      com.duelsenjoyer.client.util.discord.DiscordI.b(var1, 119.0F, var33 + 4.0F, 8.0F, var10 ? var36 : -6514261, var10 ? 1.0F : 0.0F, var36);
      float var37 = 5.0F + var15;

      for (com.duelsenjoyer.client.util.discord.DiscordF.I_c var39 : var11) {
         boolean var40 = var2 && !var3.p() ? var39.m_c().equals("p2") : var3.e(var39.m_c());
         float var41 = this.f_T.getOrDefault(var39.m_c(), 0.0F);
         var41 = Render2DUtil.a(var41, var40 ? 1.0F : 0.0F, var40 ? 18.0F : 6.0F, var6);
         this.f_T.put(var39.m_c(), var41);
         float var42 = 10.5F;
         float var43 = var37 + 7.0F;
         int var44 = -12868259;
         if (var41 > 0.01F) {
            Render2DUtil.b(var1, var42, var43, 9.0F, Render2DUtil.a(var44, 0.45F * var41));
         }

         Render2DUtil.a(var1, var42, var43, 5.0F, c(var39.m_c()));
         String var45 = b(var39.m_d());
         Render2DUtil.b(var1, var45, var42 - Render2DUtil.a(var45) * 0.35F, var43 - 2.8F, 0.7F, -1);
         if (var41 > 0.01F) {
            Render2DUtil.b(var1, var42, var43, 6.0F, 1.0F, Render2DUtil.a(var44, var41));
         }

         boolean var46 = var39.m_a();
         boolean var47 = var39.m_b();
         float var48 = 123.0F;
         if (var47) {
            com.duelsenjoyer.client.util.discord.DiscordI.b(var1, var48 - 3.5F, var43, 7.0F, var36, 1.0F, var36);
            var48 -= 9.0F;
         }

         if (var46) {
            com.duelsenjoyer.client.util.discord.DiscordI.a(var1, var48 - 3.5F, var43, 7.0F, var36, 1.0F, var36);
            var48 -= 9.0F;
         }

         String var49 = a(var39.m_d(), var48 - 19.0F - 2.0F);
         int var50 = Render2DUtil.a(var3.f(var39.m_c()) ? -723976 : Render2DUtil.a(-723976, -6514261, 0.25F), -1, var41);
         Render2DUtil.b(var1, var49, 19.0F, var43 - 3.5F, 1.0F, var50);
         var37 += 14.0F;
      }

      if (var52 > 0) {
         Render2DUtil.b(var1, com.duelsenjoyer.client.Lang.a("+%s more", var52), 19.0F, var37 + 1.0F, 0.8F, -6514261);
      }

      var29.popMatrix();
   }

   private static String a(String var0, float var1) {
      if (var0 == null) {
         return "";
      }

      if (Render2DUtil.a(var0) <= var1) {
         return var0;
      }

      String var2 = var0;

      while (var2.length() > 1 && Render2DUtil.a(var2 + "…") > var1) {
         var2 = var2.substring(0, var2.length() - 1);
      }

      return var2 + "…";
   }

   public static int y() {
      return com.duelsenjoyer.client.theme.ThemeManager.a(-10983950, com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000, 0.3F);
   }

   public static String b(String var0) {
      if (var0 != null && !var0.isBlank()) {
         int var1 = var0.strip().codePointAt(0);
         return new String(Character.toChars(Character.toUpperCase(var1)));
      } else {
         return "?";
      }
   }

   public static int c(String var0) {
      int var1 = var0 == null ? 0 : var0.hashCode();
      float var2 = (var1 >>> 8 & 65535) / 65535.0F * 6.0F;
      float var3 = 0.55F;
      float var4 = 0.78F;
      int var5 = (int)var2 % 6;
      float var6 = var2 - (int)var2;
      float var7 = var4 * (1.0F - var3);
      float var8 = var4 * (1.0F - var3 * var6);
      float var9 = var4 * (1.0F - var3 * (1.0F - var6));
      float var10;
      float var11;
      float var12;
      switch (var5) {
         case 0:
            var10 = var4;
            var11 = var9;
            var12 = var7;
            break;
         case 1:
            var10 = var8;
            var11 = var4;
            var12 = var7;
            break;
         case 2:
            var10 = var7;
            var11 = var4;
            var12 = var9;
            break;
         case 3:
            var10 = var7;
            var11 = var8;
            var12 = var4;
            break;
         case 4:
            var10 = var9;
            var11 = var7;
            var12 = var4;
            break;
         default:
            var10 = var4;
            var11 = var7;
            var12 = var8;
      }

      return 0xFF000000 | Math.round(var10 * 255.0F) << 16 | Math.round(var11 * 255.0F) << 8 | Math.round(var12 * 255.0F);
   }
}
