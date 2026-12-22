package com.duelsenjoyer.client.module.social;

import com.duelsenjoyer.client.util.Render2DUtil;
import com.duelsenjoyer.client.mixin.KeyPressCountAccessor;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.util.Mth;

public final class Macro extends com.duelsenjoyer.client.module.Module {
   private static Macro f_m;
   private static final int f_n = 36000;
   private static final int f_o = -42390;
   private final com.duelsenjoyer.client.setting.SettingGroup f_p = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_r;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_s;
   private final com.duelsenjoyer.client.setting.Setting<String> f_t;
   private final com.duelsenjoyer.client.setting.SettingGroup f_u = this.settings.createGroup("Recording");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.SettingGroup f_w = this.settings.createGroup("Playback");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private Macro.I_a f_E = Macro.I_a.Idle;
   private int f_F;
   private com.duelsenjoyer.client.util.macro.MacroA f_G;
   private int f_H;
   private int f_I;
   private int f_J;
   private int f_K;
   private final List<String> f_L = new ArrayList<>();
   private int f_M = -1;
   private com.duelsenjoyer.client.util.macro.MacroA f_N;
   private int f_O;
   private int f_P;
   private float f_Q;
   private float f_R;
   private float f_S;
   private float f_T;
   private float f_U;
   private float f_V;
   private int f_W;
   private int f_X;
   private float f_Y = -1.0F;
   private int f_Z;
   private boolean f_aa;
   private boolean f_ab;
   private float f_ac;
   private long f_ad;

   public Macro() {
      super(com.duelsenjoyer.client.module.Category.MISC, "macro", "Record what you do and let the client repeat it perfectly.");
      f_m = this;
      this.chatFeedback = false;
      this.f_q = this.f_p
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("open-editor")
               .title("Open Macro Editor")
               .description("Click to open the macro editor: record, play, rename and delete your macros.")
               .defaultValue(false)
               .onChanged(var1 -> {
                  if (var1) {
                     this.mc.execute(() -> {
                        this.F().set(false);
                        com.duelsenjoyer.client.gui.MacrosPanel.l();
                     });
                  }
               })
               .build()
         );
      this.f_r = this.f_p
         .add(
            new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
               .name("record-key")
               .title("Record key")
               .description("Starts a new recording; press again to stop and save it.")
               .defaultValue(com.duelsenjoyer.client.util.Keybind.a())
               .onPress(this::G)
               .build()
         );
      this.f_s = this.f_p
         .add(
            new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
               .name("play-key")
               .title("Play key")
               .description("Plays the selected macro; press again to stop.")
               .defaultValue(com.duelsenjoyer.client.util.Keybind.a())
               .onPress(this::H)
               .build()
         );
      this.f_t = this.f_p.add(new com.duelsenjoyer.client.setting.StringSetting.Builder().name("selected-macro").description("Name of the macro the play key starts.").defaultValue("").visible(() -> false).build());
      this.f_v = this.f_u
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("record-commands")
               .title("Record commands")
               .description("Also records chat commands (/...) you type while recording and sends them again on playback.")
               .defaultValue(true)
               .build()
         );
      this.f_x = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("relative-camera")
               .title("Relative camera")
               .description("On: the camera turns by the recorded amounts from where you look now. Off: it looks exactly where you looked while recording.")
               .defaultValue(false)
               .build()
         );
      this.f_y = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("position-check")
               .title("Start position check")
               .description("Before every run, stops when you are too far away from where the macro was recorded.")
               .defaultValue(true)
               .build()
         );
      this.f_z = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
               .name("max-drift")
               .title("Max distance")
               .description("Blocks you may be away from the recorded start position.")
               .defaultValue(Double.valueOf(1.5))
               .range(0.1, 64.0)
               .sliderRange(0.25, 10.0)
               .decimalPlaces(2)
               .visible(this.f_y::get)
               .build()
         );
      this.f_A = this.f_w
         .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("stop-on-damage").title("Stop on damage").description("Stops the macro as soon as you take damage.").defaultValue(true).build());
      this.f_B = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("stop-on-input")
               .title("Stop on input")
               .description("Stops the macro when you press any key or mouse button yourself.")
               .defaultValue(true)
               .build()
         );
      this.f_C = this.f_w
         .add(
            new com.duelsenjoyer.client.setting.BoolSetting.Builder()
               .name("stop-on-screen")
               .title("Stop when a screen opens")
               .description("Stops the macro when a menu, chat or inventory opens.")
               .defaultValue(true)
               .build()
         );
      this.f_D = this.f_w
         .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hud-indicator").title("HUD indicator").description("Shows a small badge while recording or playing.").defaultValue(true).build());
   }

   public static Macro a() {
      return f_m;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> F() {
      return this.f_q;
   }

   public Macro.I_a b() {
      return this.f_E;
   }

   public boolean c() {
      return this.f_E == Macro.I_a.RecordWait || this.f_E == Macro.I_a.Recording;
   }

   public boolean d() {
      return this.f_E == Macro.I_a.PlayWait || this.f_E == Macro.I_a.Align || this.f_E == Macro.I_a.Playing;
   }

   public com.duelsenjoyer.client.util.macro.MacroA e() {
      return this.d() ? this.f_N : null;
   }

   public int t() {
      return this.f_G == null ? 0 : this.f_G.a();
   }

   public int u() {
      return this.f_O;
   }

   public int v() {
      return this.f_P;
   }

   public com.duelsenjoyer.client.util.macro.MacroA w() {
      com.duelsenjoyer.client.util.macro.MacroA var1 = com.duelsenjoyer.client.util.macro.MacroB.a(this.f_t.get());
      if (var1 == null && !com.duelsenjoyer.client.util.macro.MacroB.b().isEmpty()) {
         var1 = com.duelsenjoyer.client.util.macro.MacroB.b().get(0);
      }

      return var1;
   }

   public void a(com.duelsenjoyer.client.util.macro.MacroA var1) {
      this.f_t.set(var1 == null ? "" : var1.f_j);
   }

   public String x() {
      return this.f_r.get().toString();
   }

   public String y() {
      return this.f_s.get().toString();
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> z() {
      return this.f_x;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> A() {
      return this.f_y;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> B() {
      return this.f_A;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> C() {
      return this.f_B;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> D() {
      return this.f_C;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> E() {
      return this.f_v;
   }

   public void a(int var1) {
      if (!this.isActive()) {
         this.toggle();
      }

      this.a((String)null);
      this.f_E = var1 > 0 ? Macro.I_a.RecordWait : Macro.I_a.Recording;
      this.f_F = var1;
      if (this.f_E == Macro.I_a.Recording) {
         this.I();
      }
   }

   public void a(com.duelsenjoyer.client.util.macro.MacroA var1, int var2) {
      if (var1 != null && var1.a() != 0) {
         if (!this.isActive()) {
            this.toggle();
         }

         this.a((String)null);
         this.a(var1);
         this.f_N = var1;
         this.f_P = 0;
         this.f_E = Macro.I_a.PlayWait;
         this.f_F = Math.max(0, var2);
         this.f_Y = -1.0F;
      }
   }

   public void a(String var1) {
      if (this.c()) {
         this.J();
      } else if (this.d()) {
         this.b(var1);
      }

      this.f_E = Macro.I_a.Idle;
   }

   private void G() {
      if (this.c()) {
         this.a((String)null);
      } else if (!this.d()) {
         this.a(0);
      }
   }

   private void H() {
      if (this.d()) {
         this.a(com.duelsenjoyer.client.Lang.a("Stopped"));
      } else if (!this.c()) {
         com.duelsenjoyer.client.util.macro.MacroA var1 = this.w();
         if (var1 == null) {
            this.a(Component.literal(com.duelsenjoyer.client.Lang.a("No macro yet. Record one first.")).withColor(16734826));
            return;
         }

         this.a(var1, 0);
      }
   }

   @Override
   public void onActivate() {
      this.f_E = Macro.I_a.Idle;
   }

   @Override
   public void onDeactivate() {
      this.a((String)null);
      this.f_ac = 0.0F;
   }

   private void I() {
      LocalPlayer var1 = this.mc.player;
      if (var1 == null) {
         this.f_E = Macro.I_a.Idle;
      } else {
         this.f_G = new com.duelsenjoyer.client.util.macro.MacroA(com.duelsenjoyer.client.util.macro.MacroB.b(com.duelsenjoyer.client.Lang.a("Macro")));
         this.f_G.f_n = var1.getX();
         this.f_G.f_o = var1.getY();
         this.f_G.f_p = var1.getZ();
         this.f_G.f_q = var1.getYRot();
         this.f_G.f_r = var1.getXRot();
         this.f_H = this.f_I = this.f_J = this.f_K = 0;
         synchronized (this.f_L) {
            this.f_L.clear();
         }

         this.f_M = -1;
         ChatSoundHelper.b("on", 1.0F, 0.8F);
      }
   }

   private void a(LocalPlayer var1) {
      com.duelsenjoyer.client.util.macro.MacroA var2 = this.f_G;
      if (var2 != null) {
         Options var3 = this.mc.options;
         boolean var4 = this.mc.gui.screen() == null;
         if (!var4 && this.f_M < 0) {
            this.f_M = var2.a();
         } else if (var4) {
            this.f_M = -1;
         }

         short var5 = 0;
         if (var3.keyUp.isDown()) {
            var5 |= 1;
         }

         if (var3.keyDown.isDown()) {
            var5 |= 2;
         }

         if (var3.keyLeft.isDown()) {
            var5 |= 4;
         }

         if (var3.keyRight.isDown()) {
            var5 |= 8;
         }

         if (var3.keyJump.isDown()) {
            var5 |= 16;
         }

         if (var3.keyShift.isDown()) {
            var5 |= 32;
         }

         if (var3.keySprint.isDown()) {
            var5 |= 64;
         }

         if (var4 && var3.keyAttack.isDown()) {
            var5 |= 128;
         }

         if (var4 && var3.keyUse.isDown()) {
            var5 |= 256;
         }

         int var6 = var2.a();
         var2.f_l
            .add(
               new com.duelsenjoyer.client.util.macro.MacroA.I_b(
                  var5, var1.getYRot(), var1.getXRot(), var1.getInventory().getSelectedSlot(), this.f_H, this.f_I, this.f_J, this.f_K
               )
            );
         this.f_H = this.f_I = this.f_J = this.f_K = 0;
         synchronized (this.f_L) {
            for (String var9 : this.f_L) {
               var2.f_m.add(new com.duelsenjoyer.client.util.macro.MacroA.I_a(var6, var9));
            }

            this.f_L.clear();
         }

         if (var2.a() >= 36000) {
            this.a(Component.literal(com.duelsenjoyer.client.Lang.a("Recording reached 30 minutes and was stopped.")));
            this.a((String)null);
         }
      }
   }

   private void J() {
      com.duelsenjoyer.client.util.macro.MacroA var1 = this.f_G;
      this.f_G = null;
      if (var1 != null) {
         if (this.mc.gui.screen() != null && this.f_M >= 0 && this.f_M < var1.a()) {
            int var2 = this.f_M;
            var1.f_l.subList(var2, var1.f_l.size()).clear();
            var1.f_m.removeIf(var1x -> var1x.f_a >= var2);
         }

         if (var1.a() < 2) {
            this.a(Component.literal(com.duelsenjoyer.client.Lang.a("Recording was too short and was not saved.")));
            ChatSoundHelper.b("off", 1.0F, 0.8F);
         } else {
            com.duelsenjoyer.client.util.macro.MacroB.a(var1);
            this.a(var1);
            this.a(Component.literal(com.duelsenjoyer.client.Lang.a("Saved macro '%s' (%.1fs).", var1.f_j, var1.b())));
            ChatSoundHelper.b("off", 1.0F, 0.8F);
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      if (var1.f_d == 1) {
         boolean var2 = this.f_r.get().a(var1.f_a, var1.f_b) || this.f_s.get().a(var1.f_a, var1.f_b);
         if (this.f_E == Macro.I_a.Recording && this.mc.gui.screen() == null && !var2) {
            Options var3 = this.mc.options;
            if (a(var3.keyAttack, var1)) {
               this.f_H++;
            }

            if (a(var3.keyUse, var1)) {
               this.f_I++;
            }

            if (a(var3.keyDrop, var1)) {
               if ((var1.f_c & 192) != 0) {
                  this.f_K++;
               } else {
                  this.f_J++;
               }
            }
         }

         if (this.d() && this.f_B.get() && !var2 && this.mc.gui.screen() == null) {
            this.a(com.duelsenjoyer.client.Lang.a("You pressed a key"));
         }
      }
   }

   private static boolean a(KeyMapping var0, com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      Key var2 = KeyMappingHelper.getBoundKeyOf(var0);
      if (var2 != null && var2.getValue() == var1.f_b) {
         return var1.f_a ? var2.getType() == Type.KEYBOARD : var2.getType() == Type.MOUSE;
      } else {
         return false;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_b var1) {
      if (this.f_E == Macro.I_a.Recording && this.f_v.get()) {
         String var2 = null;
         if (var1.f_a instanceof ServerboundChatCommandPacket var3) {
            var2 = var3.command();
         } else if (var1.f_a instanceof ServerboundChatCommandSignedPacket var4) {
            var2 = var4.command();
         }

         if (var2 != null && !var2.isBlank()) {
            synchronized (this.f_L) {
               this.f_L.add(var2);
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 == null) {
         if (this.f_E != Macro.I_a.Idle) {
            this.a(com.duelsenjoyer.client.Lang.a("You left the world"));
         }
      } else {
         switch (this.f_E) {
            case Idle:
            default:
               break;
            case RecordWait:
               if (this.mc.gui.screen() == null && --this.f_F <= 0) {
                  this.f_E = Macro.I_a.Recording;
                  this.I();
               }
               break;
            case Recording:
               this.a(var2);
               break;
            case PlayWait:
               if (this.mc.gui.screen() == null && --this.f_F <= 0) {
                  this.a(var2, true);
               }
               break;
            case Align:
            case Playing:
               this.b(var2);
         }
      }
   }

   private void a(LocalPlayer var1, boolean var2) {
      com.duelsenjoyer.client.util.macro.MacroA var3 = this.f_N;
      if (var3 != null && var3.a() != 0) {
         if (this.f_y.get()) {
            double var4 = Math.sqrt(var1.distanceToSqr(var3.f_n, var3.f_o, var3.f_p));
            if (var4 > this.f_z.get()) {
               this.a(com.duelsenjoyer.client.Lang.a("%.1f blocks away from the start position", var4));
               return;
            }
         }

         if (var2) {
            ChatSoundHelper.b("on", 1.1F, 0.8F);
         }

         com.duelsenjoyer.client.util.macro.MacroA.I_b var6 = var3.f_l.get(0);
         if (this.f_x.get()) {
            this.f_Q = var1.getYRot() - var6.f_b;
            this.f_R = var1.getXRot() - var6.f_c;
         } else {
            float var5 = var1.getYRot() - var6.f_b;
            this.f_Q = var5 - Mth.wrapDegrees(var5);
            this.f_R = 0.0F;
         }

         this.f_O = 0;
         this.f_S = var1.getYRot();
         this.f_T = var1.getXRot();
         this.f_U = var6.f_b + this.f_Q;
         this.f_V = Mth.clamp(var6.f_c + this.f_R, -90.0F, 90.0F);
         float var7 = Math.max(Math.abs(this.f_U - this.f_S), Math.abs(this.f_V - this.f_T));
         if (var7 > 0.5F) {
            this.f_X = Mth.clamp(Math.round(var7 / 18.0F), 3, 12);
            this.f_W = 0;
            this.f_E = Macro.I_a.Align;
         } else {
            this.f_E = Macro.I_a.Playing;
         }

         this.f_Y = var1.getHealth();
         this.f_Z = var1.hurtTime;
      } else {
         this.a((String)null);
      }
   }

   private void b(LocalPlayer var1) {
      if (this.f_C.get() && this.mc.gui.screen() != null) {
         this.a(com.duelsenjoyer.client.Lang.a("A screen opened"));
      } else {
         if (this.f_A.get()) {
            boolean var2 = this.f_Y >= 0.0F && var1.getHealth() < this.f_Y - 0.01F || var1.hurtTime > this.f_Z;
            this.f_Y = var1.getHealth();
            this.f_Z = var1.hurtTime;
            if (var2 || var1.isDeadOrDying()) {
               this.a(com.duelsenjoyer.client.Lang.a("You took damage"));
               return;
            }
         }

         com.duelsenjoyer.client.util.macro.MacroA var8 = this.f_N;
         if (this.f_E == Macro.I_a.Align) {
            com.duelsenjoyer.client.util.pathing.PathingA.a(false);
            if (++this.f_W < this.f_X) {
               this.a(var1, this.a(1.0F), this.b(1.0F));
               return;
            }

            this.f_E = Macro.I_a.Playing;
         }

         if (this.f_O >= var8.a()) {
            this.f_P++;
            if (!var8.f_s && this.f_P >= Math.max(1, var8.f_t)) {
               this.a("done");
               return;
            }

            this.K();
            this.a(var1, false);
            if (this.f_E != Macro.I_a.Playing) {
               if (this.f_E == Macro.I_a.Align) {
                  com.duelsenjoyer.client.util.pathing.PathingA.a(false);
               }

               return;
            }
         }

         com.duelsenjoyer.client.util.macro.MacroA.I_b var3 = var8.f_l.get(this.f_O);
         com.duelsenjoyer.client.util.pathing.PathingA.a(var3.a(1), var3.a(2), var3.a(4), var3.a(8), var3.a(16), var3.a(32), var3.a(64));
         this.a(var1, var3.f_b + this.f_Q, Mth.clamp(var3.f_c + this.f_R, -90.0F, 90.0F));
         if (var3.f_d >= 0 && var3.f_d < 9 && var1.getInventory().getSelectedSlot() != var3.f_d) {
            var1.getInventory().setSelectedSlot(var3.f_d);
         }

         Options var4 = this.mc.options;
         boolean var5 = this.mc.gui.screen() == null;
         this.f_aa = var5 && var3.a(128);
         this.f_ab = var5 && var3.a(256);
         com.duelsenjoyer.client.util.EntityUtil.a(var4.keyAttack, this.f_aa);
         com.duelsenjoyer.client.util.EntityUtil.a(var4.keyUse, this.f_ab);
         if (var5) {
            if (var3.f_e > 0) {
               KeyPressCountAccessor var6 = (KeyPressCountAccessor)var4.keyAttack;
               var6.duelsenjoyer$setTimesPressed(var6.duelsenjoyer$getTimesPressed() + var3.f_e);
            }

            if (var3.f_f > 0) {
               KeyPressCountAccessor var9 = (KeyPressCountAccessor)var4.keyUse;
               var9.duelsenjoyer$setTimesPressed(var9.duelsenjoyer$getTimesPressed() + var3.f_f);
            }

            for (int var10 = 0; var10 < var3.f_g + var3.f_h; var10++) {
               if (!var1.isSpectator()) {
                  com.duelsenjoyer.client.util.EntityUtil.a(var1, var10 >= var3.f_g);
               }
            }
         }

         for (com.duelsenjoyer.client.util.macro.MacroA.I_a var7 : var8.f_m) {
            if (var7.f_a == this.f_O && this.mc.getConnection() != null) {
               this.mc.getConnection().sendCommand(var7.f_b);
            }
         }

         this.f_O++;
      }
   }

   private float a(float var1) {
      float var2 = Render2DUtil.a(Math.min(1.0F, (this.f_W + var1 - 1.0F) / Math.max(1, this.f_X - 1)));
      return Mth.lerp(var2, this.f_S, this.f_U);
   }

   private float b(float var1) {
      float var2 = Render2DUtil.a(Math.min(1.0F, (this.f_W + var1 - 1.0F) / Math.max(1, this.f_X - 1)));
      return Mth.lerp(var2, this.f_T, this.f_V);
   }

   private void a(LocalPlayer var1, float var2, float var3) {
      float var4 = var2 - var1.getYRot();
      float var5 = var3 - var1.getXRot();
      var1.setYRot(var2);
      var1.setXRot(var3);
      var1.yRotO += var4;
      var1.xRotO += var5;
   }

   private void K() {
      Options var1 = this.mc.options;
      if (this.f_aa || this.f_ab) {
         com.duelsenjoyer.client.util.EntityUtil.a(var1.keyAttack, false);
         com.duelsenjoyer.client.util.EntityUtil.a(var1.keyUse, false);
         this.f_aa = this.f_ab = false;
         KeyMapping.setAll();
      }
   }

   private void b(String var1) {
      com.duelsenjoyer.client.util.pathing.PathingA.a();
      this.K();
      com.duelsenjoyer.client.util.macro.MacroA var2 = this.f_N;
      String var3 = var2 == null ? "" : var2.f_j;
      if ("done".equals(var1)) {
         this.a(Component.literal(com.duelsenjoyer.client.Lang.a("Macro '%s' finished.", var3)));
         ChatSoundHelper.b("off", 1.0F, 0.8F);
      } else if (var1 != null) {
         this.a(Component.literal(com.duelsenjoyer.client.Lang.a("Macro '%s' stopped: %s", var3, var1)).withColor(16734826));
         ChatSoundHelper.b("off", 0.8F, 0.8F);
      }

      this.f_N = null;
   }

   private void a(Component var1) {
      ChatSoundHelper.a(com.duelsenjoyer.client.Lang.a(this.title), var1);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderPassEvent var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.f_N != null) {
         float var3 = Mth.clamp(var1.f_a, 0.0F, 1.0F);
         if (this.f_E == Macro.I_a.Align) {
            this.a(var2, this.a(1.0F + var3), this.b(1.0F + var3));
         } else if (this.f_E == Macro.I_a.Playing && this.f_O > 0 && this.f_O < this.f_N.a()) {
            com.duelsenjoyer.client.util.macro.MacroA.I_b var4 = this.f_N.f_l.get(this.f_O - 1);
            com.duelsenjoyer.client.util.macro.MacroA.I_b var5 = this.f_N.f_l.get(this.f_O);
            this.a(var2, Mth.lerp(var3, var4.f_b, var5.f_b) + this.f_Q, Mth.clamp(Mth.lerp(var3, var4.f_c, var5.f_c) + this.f_R, -90.0F, 90.0F));
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_ad == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_ad) / 1.0E9F);
      this.f_ad = var2;
      boolean var5 = this.f_D.get() && this.f_E != Macro.I_a.Idle;
      this.f_ac = Render2DUtil.a(this.f_ac, var5 ? 1.0F : 0.0F, var5 ? 10.0F : 7.0F, var4);
      if (this.f_ac > 0.01F && this.f_E != Macro.I_a.Idle) {
         this.a(var1.f_a, var2);
      }
   }

   private void a(GuiGraphicsExtractor var1, long var2) {
      boolean var4 = this.c();
      float var6 = -1.0F;
      String var5;
      if (this.f_E == Macro.I_a.RecordWait) {
         var5 = com.duelsenjoyer.client.Lang.a("REC in %.1fs", Math.max(0, this.f_F) / 20.0);
      } else if (var4) {
         var5 = String.format(Locale.ROOT, "REC %.1fs", this.t() / 20.0);
      } else {
         com.duelsenjoyer.client.util.macro.MacroA var7 = this.f_N;
         String var8 = var7 == null ? "" : var7.f_j;
         String var9 = var7 == null ? "" : (var7.f_s ? this.f_P + 1 + "/∞" : this.f_P + 1 + "/" + Math.max(1, var7.f_t));
         var5 = this.f_E == Macro.I_a.PlayWait
            ? com.duelsenjoyer.client.Lang.a("Macro '%s' starts…", var8)
            : com.duelsenjoyer.client.Lang.a("Macro '%s' %s", var8, var9);
         if (var7 != null && var7.a() > 0 && this.f_E == Macro.I_a.Playing) {
            var6 = (float)this.f_O / var7.a();
         }
      }

      float var21 = Math.min(1.0F, this.f_ac * 1.4F);
      float var22 = 1.0F - (1.0F - this.f_ac) * (1.0F - this.f_ac);
      int var23 = var4 ? -42390 : com.duelsenjoyer.client.theme.ThemeManager.k();
      float var10 = Render2DUtil.a(var5);
      float var11 = var10 + 30.0F;
      float var12 = var6 >= 0.0F ? 19.0F : 15.0F;
      float var13 = var1.guiWidth() / 2.0F;
      float var14 = 4.0F - (var12 + 8.0F) * (1.0F - var22);
      float var15 = var13 - var11 / 2.0F;
      float var16 = var13 + var11 / 2.0F;
      float var17 = var14 + var12;
      Render2DUtil.b(var1, var15, var14, var16, var17, com.duelsenjoyer.client.theme.ThemeManager.b(7.5F), var23, var21);
      float var18 = var15 + 10.0F;
      float var19 = var14 + 7.5F;
      if (var4) {
         float var20 = 0.55F + 0.45F * (float)Math.cos(var2 / 1.0E9 * 3.141592653589793 * 1.6);
         Render2DUtil.b(var1, var18, var19, 7.0F, Render2DUtil.a(var23, 0.45F * var21 * var20));
         Render2DUtil.a(var1, var18, var19, 2.8F, Render2DUtil.a(Render2DUtil.a(var23, -1, 0.1F), var21 * (0.4F + 0.6F * var20)));
      } else {
         Render2DUtil.b(var1, var18, var19, 7.0F, Render2DUtil.a(var23, 0.35F * var21));
         Render2DUtil.c(var1, var18 - 2.5F, var19 - 3.2F, var18 - 2.5F, var19 + 3.2F, var18 + 3.2F, var19, Render2DUtil.a(Render2DUtil.a(var23, -1, 0.2F), var21));
      }

      Render2DUtil.b(var1, var5, var15 + 19.0F, var14 + 4.0F, 1.0F, Render2DUtil.a(-723976, var21));
      if (var6 >= 0.0F) {
         Render2DUtil.c(
            var1,
            var15 + 8.0F,
            var17 - 4.5F,
            var16 - 8.0F,
            var17 - 3.0F,
            var6,
            com.duelsenjoyer.client.theme.ThemeManager.a(com.duelsenjoyer.client.theme.ThemeManager.k(), com.duelsenjoyer.client.theme.ThemeManager.l(), 0.3F),
            var21
         );
      }
   }

   public enum I_a {
      Idle,
      RecordWait,
      Recording,
      PlayWait,
      Align,
      Playing;
   }
}
