package com.duelsenjoyer.client.module.render;

import java.util.Arrays;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix3x2fStack;

public final class Crosshair extends com.duelsenjoyer.client.module.Module {
   private static Crosshair f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<String> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Crosshair.I_b> f_t;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_y;
   private float f_z;
   private int f_A;
   private long f_B;
   private String f_C;
   private Crosshair.I_a f_D;

   public Crosshair() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "crosshair",
         "Custom Crosshair",
         "Paint your own pixel crosshair and place it anywhere on the screen. Theme colour, invert and outline."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Colors");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-editor")
            .title("Open Crosshair Editor")
            .description("Click to open the pixel editor: paint your crosshair and drag it to any spot on the screen.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.w().set(false);
                     this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.CrosshairEditorScreen(this.mc.gui.screen(), this));
                  });
               }
            })
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("pixels")
            .description("Your painted crosshair (edited in the pixel editor).")
            .defaultValue(Crosshair.I_a.a("Cross gap", 15).d())
            .visible(() -> false)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("pixel-size")
            .description("Size of one painted pixel in real screen pixels (the same at every GUI scale).")
            .defaultValue(Integer.valueOf(2))
            .range(1, 6)
            .sliderRange(1, 6)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("offset-x")
            .description("Horizontal position in screen pixels from the centre (drag it in the editor).")
            .defaultValue(Integer.valueOf(0))
            .range(-8000, 8000)
            .sliderRange(-200, 200)
            .visible(() -> false)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("offset-y")
            .description("Vertical position in screen pixels from the centre (drag it in the editor).")
            .defaultValue(Integer.valueOf(0))
            .range(-8000, 8000)
            .sliderRange(-200, 200)
            .visible(() -> false)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("reset-position")
            .description("Click to put the crosshair back into the centre of the screen.")
            .defaultValue(false)
            .visible(() -> this.f_q.get() != 0 || this.f_r.get() != 0)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.x().set(false);
                     this.a(0, 0);
                  });
               }
            })
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("invert")
            .description("Inverts the colours behind the crosshair like the vanilla one - always readable on any background.")
            .defaultValue(false)
            .build()
      );
      this.f_w = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("outline")
            .description("Dark outline so the crosshair is visible on bright blocks.")
            .defaultValue(true)
            .visible(() -> !this.f_v.get())
            .build()
      );
      this.f_t = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("color-mode"))
                     .description("Theme = your GUI accent colour (match theme). Custom = the colour below."))
                  .defaultValue(Crosshair.I_b.Theme))
               .visible(() -> !this.f_v.get()))
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("color")
            .description("Crosshair colour (Custom).")
            .defaultValue(255, 255, 255, 255)
            .visible(() -> !this.f_v.get() && this.f_t.get() == Crosshair.I_b.Custom)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("target-color")
            .description("Changes colour while you aim at a living entity or Kill Aura / Silent Aim has a target.")
            .defaultValue(true)
            .visible(() -> !this.f_v.get())
            .build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("enemy-color")
            .description("Colour while aiming at an enemy or mob.")
            .defaultValue(255, 77, 94, 255)
            .visible(() -> !this.f_v.get() && this.f_x.get())
            .build()
      );
      this.chatFeedback = false;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> w() {
      return this.f_n;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> x() {
      return this.f_s;
   }

   public static boolean a() {
      Crosshair var0 = f_m;
      return var0 != null && var0.isActive();
   }

   public Crosshair.I_a b() {
      String var1 = this.f_o.get();
      if (this.f_D == null || !var1.equals(this.f_C)) {
         this.f_C = var1;
         this.f_D = Crosshair.I_a.a(var1);
      }

      return this.f_D;
   }

   public void a(Crosshair.I_a var1) {
      this.f_D = var1.c();
      this.f_C = var1.d();
      this.f_o.set(this.f_C);
   }

   public int c() {
      return this.f_p.get();
   }

   public void a(int var1) {
      this.f_p.set(Math.max(1, Math.min(6, var1)));
   }

   public int d() {
      return this.f_q.get();
   }

   public int e() {
      return this.f_r.get();
   }

   public void a(int var1, int var2) {
      this.f_q.set(Math.max(-8000, Math.min(8000, var1)));
      this.f_r.set(Math.max(-8000, Math.min(8000, var2)));
   }

   public int t() {
      return this.f_t.get() == Crosshair.I_b.Theme ? com.duelsenjoyer.client.theme.ThemeManager.f_b | 0xFF000000 : this.f_u.get().b();
   }

   public boolean u() {
      return this.f_v.get();
   }

   public boolean v() {
      return this.f_w.get() && !this.f_v.get();
   }

   public int[] b(int var1, int var2) {
      int var3 = var1 / 2 + this.f_q.get();
      int var4 = var2 / 2 + this.f_r.get();
      return new int[]{Math.max(0, Math.min(var1 - 1, var3)), Math.max(0, Math.min(var2 - 1, var4))};
   }

   @Override
   public void onActivate() {
      this.f_z = 0.0F;
      this.f_B = 0L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null
         && this.mc.options.getCameraType().isFirstPerson()
         && !var2.isSpectator()
         && !(this.mc.gui.screen() instanceof com.duelsenjoyer.client.gui.CrosshairEditorScreen)) {
         long var3 = System.nanoTime();
         float var5 = this.f_B == 0L ? 0.016F : Math.min(0.1F, (float)(var3 - this.f_B) / 1.0E9F);
         this.f_B = var3;
         int var6 = this.t();
         int var7 = this.y();
         if (var7 != 0) {
            this.f_A = var7;
         }

         this.f_z = com.duelsenjoyer.client.util.Render2DUtil.a(this.f_z, var7 != 0 ? 1.0F : 0.0F, 14.0F, var5);
         int var8 = this.f_z > 0.001F ? com.duelsenjoyer.client.util.Render2DUtil.a(var6, this.f_A, this.f_z) : var6;
         int var9 = this.mc.getWindow().getWidth();
         int var10 = this.mc.getWindow().getHeight();
         int[] var11 = this.b(var9, var10);
         a(var1.f_a, this.b(), var11[0], var11[1], this.mc.getWindow().getGuiScale(), this.f_p.get(), var8, this.v(), this.f_v.get());
      }
   }

   public static void a(GuiGraphicsExtractor var0, Crosshair.I_a var1, int var2, int var3, float var4, int var5, int var6, boolean var7, boolean var8) {
      int var9 = var1.f_b;
      int var10 = var2 - var9 * var5 / 2;
      int var11 = var3 - var9 * var5 / 2;
      Matrix3x2fStack var12 = var0.pose();
      var12.pushMatrix();
      var12.scale(1.0F / var4, 1.0F / var4);
      if (var7 && !var8) {
         int var13 = com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.62F * ((var6 >>> 24) / 255.0F));

         for (int var14 = -1; var14 <= var9; var14++) {
            for (int var15 = -1; var15 <= var9; var15++) {
               if (!var1.a(var15, var14) && var1.b(var15, var14)) {
                  int var16 = var10 + var15 * var5;
                  int var17 = var11 + var14 * var5;
                  var0.fill(var16, var17, var16 + var5, var17 + var5, var13);
               }
            }
         }
      }

      for (int var18 = 0; var18 < var9; var18++) {
         for (int var19 = 0; var19 < var9; var19++) {
            if (var1.a(var19, var18)) {
               int var20 = var10 + var19 * var5;
               int var21 = var11 + var18 * var5;
               if (var8) {
                  var0.fill(RenderPipelines.GUI_INVERT, var20, var21, var20 + var5, var21 + var5, -1);
               } else {
                  var0.fill(var20, var21, var20 + var5, var21 + var5, var6);
               }
            }
         }
      }

      var12.popMatrix();
   }

   private int y() {
      if (this.f_x.get() && !this.f_v.get()) {
         net.minecraft.world.entity.Entity var1 = this.mc.crosshairPickEntity;
         if (!(var1 instanceof LivingEntity) || !var1.isAlive()) {
            var1 = EspRenderHelper.a();
            if (var1 == null) {
               return 0;
            }
         }

         return var1 instanceof Player var2 && com.duelsenjoyer.client.util.FriendsManager.a().b(var2) ? com.duelsenjoyer.client.util.FriendsManager.a(0) : this.f_y.get().b() | 0xFF000000;
      } else {
         return 0;
      }
   }

   public static final class I_a {
      public static final String[] f_a = new String[]{"Cross gap", "Plus", "Dot", "Circle", "X", "T", "Chevron", "Square", "Diamond", "Cross dot"};
      public final int f_b;
      private final boolean[] f_c;

      public I_a(int var1) {
         this.f_b = var1;
         this.f_c = new boolean[var1 * var1];
      }

      public boolean a(int var1, int var2) {
         return var1 >= 0 && var2 >= 0 && var1 < this.f_b && var2 < this.f_b && this.f_c[var2 * this.f_b + var1];
      }

      public void a(int var1, int var2, boolean var3) {
         if (var1 >= 0 && var2 >= 0 && var1 < this.f_b && var2 < this.f_b) {
            this.f_c[var2 * this.f_b + var1] = var3;
         }
      }

      boolean b(int var1, int var2) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               if ((var4 != 0 || var3 != 0) && this.a(var1 + var4, var2 + var3)) {
                  return true;
               }
            }
         }

         return false;
      }

      public void a() {
         Arrays.fill(this.f_c, false);
      }

      public void b() {
         for (int var1 = 0; var1 < this.f_c.length; var1++) {
            this.f_c[var1] = !this.f_c[var1];
         }
      }

      public Crosshair.I_a c() {
         Crosshair.I_a var1 = new Crosshair.I_a(this.f_b);
         System.arraycopy(this.f_c, 0, var1.f_c, 0, this.f_c.length);
         return var1;
      }

      public Crosshair.I_a a(int var1) {
         Crosshair.I_a var2 = new Crosshair.I_a(var1);
         int var3 = (var1 - this.f_b) / 2;

         for (int var4 = 0; var4 < this.f_b; var4++) {
            for (int var5 = 0; var5 < this.f_b; var5++) {
               if (this.a(var5, var4)) {
                  var2.a(var5 + var3, var4 + var3, true);
               }
            }
         }

         return var2;
      }

      public String d() {
         StringBuilder var1 = new StringBuilder().append(this.f_b).append(':');

         for (int var2 = 0; var2 < this.f_c.length; var2 += 4) {
            int var3 = 0;

            for (int var4 = 0; var4 < 4; var4++) {
               if (var2 + var4 < this.f_c.length && this.f_c[var2 + var4]) {
                  var3 |= 8 >> var4;
               }
            }

            var1.append(Character.forDigit(var3, 16));
         }

         return var1.toString();
      }

      public static Crosshair.I_a a(String var0) {
         try {
            int var1 = var0.indexOf(58);
            int var2 = Integer.parseInt(var0.substring(0, var1).trim());
            if (var2 >= 5 && var2 <= 31) {
               Crosshair.I_a var3 = new Crosshair.I_a(var2);
               String var4 = var0.substring(var1 + 1);

               for (int var5 = 0; var5 < var4.length(); var5++) {
                  int var6 = Character.digit(var4.charAt(var5), 16);

                  for (int var7 = 0; var7 < 4; var7++) {
                     int var8 = var5 * 4 + var7;
                     if (var6 > 0 && var8 < var3.f_c.length && (var6 & 8 >> var7) != 0) {
                        var3.f_c[var8] = true;
                     }
                  }
               }

               return var3;
            } else {
               return a("Cross gap", 15);
            }
         } catch (RuntimeException var9) {
            return a("Cross gap", 15);
         }
      }

      public static Crosshair.I_a a(String var0, int var1) {
         Crosshair.I_a var2 = new Crosshair.I_a(var1);
         int var3 = var1 / 2;
         switch (var0) {
            case "Plus":
               for (int var20 = var3 - 4; var20 <= var3 + 4; var20++) {
                  var2.a(var20, var3, true);
                  var2.a(var3, var20, true);
               }
               break;
            case "Dot":
               for (int var19 = var3 - 1; var19 <= var3 + 1; var19++) {
                  for (int var7 = var3 - 1; var7 <= var3 + 1; var7++) {
                     var2.a(var7, var19, true);
                  }
               }
               break;
            case "Circle":
               double var18 = Math.min(5.0, var3 - 1.0);

               for (int var8 = 0; var8 < var1; var8++) {
                  for (int var9 = 0; var9 < var1; var9++) {
                     double var10 = Math.sqrt((var9 - var3) * (var9 - var3) + (var8 - var3) * (var8 - var3));
                     if (Math.abs(var10 - var18) < 0.55) {
                        var2.a(var9, var8, true);
                     }
                  }
               }

               var2.a(var3, var3, true);
               break;
            case "X":
               for (int var17 = 2; var17 <= 5; var17++) {
                  var2.a(var3 - var17, var3 - var17, true);
                  var2.a(var3 + var17, var3 - var17, true);
                  var2.a(var3 - var17, var3 + var17, true);
                  var2.a(var3 + var17, var3 + var17, true);
               }
               break;
            case "T":
               for (int var16 = 2; var16 <= 6; var16++) {
                  var2.a(var3 - var16, var3, true);
                  var2.a(var3 + var16, var3, true);
                  var2.a(var3, var3 + var16, true);
               }

               var2.a(var3, var3, true);
               break;
            case "Chevron":
               for (int var15 = 0; var15 <= 4; var15++) {
                  var2.a(var3 - var15, var3 + var15, true);
                  var2.a(var3 + var15, var3 + var15, true);
               }
               break;
            case "Square":
               for (int var14 = var3 - 4; var14 <= var3 + 4; var14++) {
                  if (Math.abs(var14 - var3) >= 2) {
                     var2.a(var14, var3 - 4, true);
                     var2.a(var14, var3 + 4, true);
                     var2.a(var3 - 4, var14, true);
                     var2.a(var3 + 4, var14, true);
                  }
               }

               var2.a(var3, var3, true);
               break;
            case "Diamond":
               for (int var13 = 0; var13 <= 4; var13++) {
                  var2.a(var3 - 4 + var13, var3 - var13, true);
                  var2.a(var3 + 4 - var13, var3 - var13, true);
                  var2.a(var3 - 4 + var13, var3 + var13, true);
                  var2.a(var3 + 4 - var13, var3 + var13, true);
               }
               break;
            case "Cross dot":
               for (int var12 = 3; var12 <= 6; var12++) {
                  var2.a(var3 - var12, var3, true);
                  var2.a(var3 + var12, var3, true);
                  var2.a(var3, var3 - var12, true);
                  var2.a(var3, var3 + var12, true);
               }

               var2.a(var3, var3, true);
               break;
            default:
               for (int var6 = 2; var6 <= 5; var6++) {
                  var2.a(var3 - var6, var3, true);
                  var2.a(var3 + var6, var3, true);
                  var2.a(var3, var3 - var6, true);
                  var2.a(var3, var3 + var6, true);
               }
         }

         return var2;
      }
   }

   public enum I_b {
      Theme,
      Custom;
   }
}
