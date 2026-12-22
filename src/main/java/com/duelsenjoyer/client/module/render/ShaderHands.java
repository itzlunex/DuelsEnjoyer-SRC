package com.duelsenjoyer.client.module.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;

public final class ShaderHands extends com.duelsenjoyer.client.module.Module {
   private static ShaderHands f_m;
   private final com.duelsenjoyer.client.setting.Setting<ShaderHands.I_b> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.Setting<ShaderHands.I_d> f_t;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_y;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_z;
   private final com.duelsenjoyer.client.setting.Setting<ShaderHands.I_a> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_C;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_I;
   private final ShaderHands.I_c f_J = new ShaderHands.I_c();
   private final long f_K = System.nanoTime();
   private long f_L;
   private float f_M;
   private float f_N;
   private Item f_O;
   private int f_P = -1;

   public ShaderHands() {
      super(
         com.duelsenjoyer.client.module.Category.f_e,
         "shader-hands",
         "Shader Hands",
         "Gives your hand and held items a glowing outline, a soft glow and stylised colours in your theme. Only visual."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Outline");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Glow");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.f_f.a("Colours");
      com.duelsenjoyer.client.setting.SettingGroup var5 = this.f_f.a("Animation");
      this.f_n = var1.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("hands"))
                     .c("Hands"))
                  .d("Which hands get the effect."))
               .a(ShaderHands.I_b.Both))
            .a()
      );
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("items").c("Held Items").d("Items in your hands get the effect.").a(true).a());
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("empty-hand").c("Bare Hand").d("Your bare arm gets the effect when you hold nothing.").a(true).a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("match-theme")
            .c("Match Theme")
            .d("Glow and fill use your theme colours. Off = the colours below.")
            .a(true)
            .a()
      );
      this.f_r = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("outline").c("Outline").d("A crisp line around the silhouette of your hand and item.").a(true).a()
      );
      this.f_s = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("outline-width")
            .c("Outline Width")
            .d("Thickness of the outline in pixels.")
            .a(Double.valueOf(2.5))
            .a(0.5, 8.0)
            .b(0.5, 6.0)
            .a(1)
            .a(this.f_r::get)
            .c()
      );
      this.f_t = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                           .b("outline-color-mode"))
                        .c("Outline Colour"))
                     .d("White = clean white line. Glow = a light version of the glow colour. Custom = the colour below."))
                  .a(ShaderHands.I_d.White))
               .a(this.f_r::get))
            .a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("outline-color")
            .c("Custom Outline Colour")
            .d("Colour of the outline (Custom).")
            .a(255, 255, 255, 255)
            .a(() -> this.f_r.get() && this.f_t.get() == ShaderHands.I_d.Custom)
            .a()
      );
      this.f_v = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("glow-strength")
            .c("Glow Strength")
            .d("How bright the glow around your hand is. 0 = no glow.")
            .a(Double.valueOf(1.2))
            .a(0.0, 3.0)
            .b(0.0, 3.0)
            .a(2)
            .c()
      );
      this.f_w = var3.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("glow-radius")
            .c("Glow Radius")
            .d("How far the glow reaches, in pixels.")
            .a(Integer.valueOf(18))
            .a(4, 64)
            .b(4, 48)
            .a()
      );
      this.f_x = var3.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("glow-light")
            .c("Glow Lightness")
            .d("0 = the glow tints what is behind it, 1 = it adds light like bloom.")
            .a(Double.valueOf(0.55))
            .a(0.0, 1.0)
            .b(0.0, 1.0)
            .a(2)
            .c()
      );
      this.f_y = var3.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("glow-color")
            .c("Glow Colour")
            .d("First glow colour (when Match Theme is off).")
            .a(139, 92, 246, 255)
            .a(() -> !this.f_q.get())
            .a()
      );
      this.f_z = var3.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("glow-color-2")
            .c("Glow Colour 2")
            .d("Second glow colour, the glow drifts between both (when Match Theme is off).")
            .a(244, 114, 182, 255)
            .a(() -> !this.f_q.get())
            .a()
      );
      this.f_A = var4.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("fill-mode"))
                     .c("Fill"))
                  .d("None = original colours. Tint = tinted. Solid = flat colour with soft shading. Gradient = flat two-colour gradient."))
               .a(ShaderHands.I_a.Tint))
            .a()
      );
      this.f_B = var4.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("fill-strength")
            .c("Fill Strength")
            .d("How strong the fill is mixed over the original colours.")
            .a(Double.valueOf(0.3))
            .a(0.0, 1.0)
            .b(0.0, 1.0)
            .a(2)
            .a(() -> this.f_A.get() != ShaderHands.I_a.None)
            .c()
      );
      this.f_C = var4.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("fill-color")
            .c("Fill Colour")
            .d("Fill colour (when Match Theme is off).")
            .a(139, 92, 246, 255)
            .a(() -> !this.f_q.get() && this.f_A.get() != ShaderHands.I_a.None)
            .a()
      );
      this.f_D = var4.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("fill-color-2")
            .c("Fill Colour 2")
            .d("Second colour of the gradient (when Match Theme is off).")
            .a(34, 211, 238, 255)
            .a(() -> !this.f_q.get() && this.f_A.get() == ShaderHands.I_a.Gradient)
            .a()
      );
      this.f_E = var4.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("saturation")
            .c("Saturation")
            .d("Colour saturation of your hand and items. 1 = original, higher = more vivid.")
            .a(Double.valueOf(1.35))
            .a(0.0, 2.5)
            .b(0.0, 2.0)
            .a(2)
            .c()
      );
      this.f_F = var5.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("animation-speed")
            .c("Animation Speed")
            .d("Speed of the pulse, shimmer and colour drift.")
            .a(Double.valueOf(1.0))
            .a(0.1, 3.0)
            .b(0.1, 3.0)
            .a(2)
            .c()
      );
      this.f_G = var5.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("pulse")
            .c("Pulse")
            .d("The glow slowly breathes. 0 = steady.")
            .a(Double.valueOf(0.25))
            .a(0.0, 1.0)
            .b(0.0, 1.0)
            .a(2)
            .c()
      );
      this.f_H = var5.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("shimmer").c("Shimmer").d("A soft light band sweeps across your hand now and then.").a(true).a()
      );
      this.f_I = var5.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("swing-flare").c("Swing Flare").d("The glow flares up when you swing, hit or switch items.").a(true).a()
      );
      this.f_j = false;
   }

   public static ShaderHands a() {
      return f_m;
   }

   @Override
   public void h() {
      this.f_M = 0.0F;
      Minecraft.getInstance().execute(com.duelsenjoyer.client.util.sound.SoundA::c);
   }

   public boolean b() {
      return this.f_o.get() || this.f_p.get();
   }

   public boolean a(InteractionHand var1) {
      ShaderHands.I_b var2 = this.f_n.get();
      if ((var2 != ShaderHands.I_b.MainHand || var1 == InteractionHand.MAIN_HAND) && (var2 != ShaderHands.I_b.Offhand || var1 == InteractionHand.OFF_HAND)) {
         LocalPlayer var3 = Minecraft.getInstance().player;
         return var3 == null ? false : var3.getItemInHand(var1).isEmpty() ? this.f_p.get() : this.f_o.get();
      } else {
         return false;
      }
   }

   public ShaderHands.I_c c() {
      ShaderHands.I_c var1 = this.f_J;
      long var2 = System.nanoTime();
      float var4 = this.f_L == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - this.f_L) / 1.0E9F);
      this.f_L = var2;
      float var5 = this.f_F.get().floatValue();
      float var6 = (float)(var2 - this.f_K) / 1.0E9F * var5;
      this.a(var4);
      int var7;
      int var8;
      int var9;
      int var10;
      if (this.f_q.get()) {
         var7 = com.duelsenjoyer.client.theme.ThemeManager.k();
         var8 = com.duelsenjoyer.client.theme.ThemeManager.l();
         var9 = var7;
         var10 = var8;
      } else {
         var7 = this.f_y.get().b();
         var8 = this.f_z.get().b();
         var9 = this.f_C.get().b();
         var10 = this.f_D.get().b();
      }

      float var11 = 1.0F + this.f_G.get().floatValue() * 0.45F * (float)Math.sin(var6 * 2.2);
      float var12 = this.f_I.get() ? this.f_M : 0.0F;
      var1.f_a = var7;
      var1.f_b = var8;
      var1.f_f = this.f_v.get().floatValue() * var11 * (1.0F + var12 * 1.1F);
      var1.f_g = this.f_x.get().floatValue();
      var1.f_h = this.f_w.get().intValue() * (1.0F + var12 * 0.25F);
      var1.f_d = var9;
      var1.f_e = var10;
      ShaderHands.I_a var13 = this.f_A.get();
      var1.f_l = var13.ordinal();
      var1.f_k = var13 == ShaderHands.I_a.None ? 0.0F : this.f_B.get().floatValue();
      var1.f_m = this.f_E.get().floatValue();
      var1.f_n = this.f_H.get() ? 0.6F : 0.0F;
      var1.f_o = var6;
      var1.f_p = 0.9F;
      var1.f_q = var12;
      if (this.f_r.get()) {
         var1.f_j = this.f_s.get().floatValue() * (1.0F + var12 * 0.3F);
         switch ((ShaderHands.I_d)this.f_t.get()) {
            case Glow:
               var1.f_c = com.duelsenjoyer.client.theme.ThemeManager.a(var7, -1, 0.4F);
               var1.f_i = 1.0F;
               break;
            case Custom:
               com.duelsenjoyer.client.setting.SettingColor var14 = this.f_u.get();
               var1.f_c = var14.b();
               var1.f_i = var14.f_d / 255.0F;
               break;
            default:
               var1.f_c = -1;
               var1.f_i = 1.0F;
         }
      } else {
         var1.f_j = 0.0F;
         var1.f_i = 0.0F;
      }

      return var1;
   }

   private void a(float var1) {
      this.f_M = this.f_M * (float)Math.exp(-var1 * 3.5F);
      LocalPlayer var2 = Minecraft.getInstance().player;
      if (var2 != null) {
         float var3 = var2.getSwingAnimation(1.0F);
         if (var3 > 0.0F && (this.f_N == 0.0F || var3 < this.f_N - 0.25F)) {
            this.f_M = Math.max(this.f_M, 1.0F);
         }

         this.f_N = var3;
         Item var4 = var2.getMainHandItem().getItem();
         int var5 = var2.getInventory().getSelectedSlot();
         if (this.f_P != -1 && (var5 != this.f_P || var4 != this.f_O)) {
            this.f_M = Math.max(this.f_M, 0.8F);
         }

         this.f_P = var5;
         this.f_O = var4;
      }
   }

   public enum I_a {
      None,
      Tint,
      Solid,
      Gradient;
   }

   public enum I_b {
      Both,
      MainHand,
      Offhand;
   }

   public static final class I_c {
      public int f_a;
      public int f_b;
      public int f_c;
      public int f_d;
      public int f_e;
      public float f_f;
      public float f_g;
      public float f_h;
      public float f_i;
      public float f_j;
      public float f_k;
      public float f_l;
      public float f_m;
      public float f_n;
      public float f_o;
      public float f_p;
      public float f_q;
   }

   public enum I_d {
      White,
      Glow,
      Custom;
   }
}
