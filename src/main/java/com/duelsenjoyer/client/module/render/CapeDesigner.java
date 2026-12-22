package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.PlayerSkin;

public final class CapeDesigner extends com.duelsenjoyer.client.module.Module {
   public static final Identifier f_m = Identifier.fromNamespaceAndPath("duelsenjoyer", "cape/custom");
   private static final Texture f_n = new ResourceTexture(f_m, f_m);
   private static final Texture f_o = new ResourceTexture(
      Identifier.withDefaultNamespace("elytra"), Identifier.withDefaultNamespace("textures/entity/equipment/wings/elytra.png")
   );
   private static CapeDesigner f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private static final int[] f_v = com.duelsenjoyer.client.util.cape.CapeA.a("Theme Gradient", -7643914, -5796870);
   private static int f_w = 1;
   private static int f_x;
   private static DynamicTexture f_y;
   private static NativeImage f_z;
   private static boolean f_A;
   private static boolean f_B;
   private static long f_C;
   private PlayerSkin f_D;
   private PlayerSkin f_E;
   private int f_F;

   public CapeDesigner() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "cape-designer",
         "Cape Designer",
         "Paint your own cape (and elytra) and wear it. Client side only: you see it, other players don't."
      );
      f_p = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("open-editor")
            .title("Open Cape Editor")
            .description("Click to open the cape editor: paint pixel by pixel, fill, mirror, presets and a live 3D preview.")
            .defaultValue(false)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.y().set(false);
                     this.mc.gui.setScreen(new com.duelsenjoyer.client.gui.CapeDesignerPanel(this.mc.gui.screen(), this));
                  });
               }
            })
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("elytra")
            .title("Use on elytra")
            .description("Your elytra uses the painted design too (like a real cape). Off = the normal elytra.")
            .defaultValue(true)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("always-show")
            .title("Show even if capes are off")
            .description("Shows the cape even when \"Cape\" is switched off in Skin Customization.")
            .defaultValue(true)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("auto-edges")
            .title("Edges follow the outside")
            .description("The cape's thin rims copy the edge pixels of the outside.")
            .defaultValue(true)
            .visible(() -> false)
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("elytra-follows")
            .title("Elytra follows the cape")
            .description("The elytra part of the texture is generated from the cape's outside.")
            .defaultValue(true)
            .visible(() -> false)
            .build()
      );
      this.chatFeedback = false;
   }

   public static CapeDesigner a() {
      return f_p;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> y() {
      return this.f_q;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> b() {
      return this.f_r;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> c() {
      return this.f_s;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> d() {
      return this.f_t;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> e() {
      return this.f_u;
   }

   public static int[] t() {
      z();
      return f_v;
   }

   public static void u() {
      CapeDesigner var0 = f_p;
      if (var0 != null) {
         if (var0.f_t.get()) {
            com.duelsenjoyer.client.util.cape.CapeA.a(f_v);
         }

         if (var0.f_u.get()) {
            com.duelsenjoyer.client.util.cape.CapeA.b(f_v);
         }
      }

      com.duelsenjoyer.client.util.cape.CapeA.c(f_v);
      f_w++;
      f_B = true;
      f_C = System.currentTimeMillis();
   }

   public static void a(int[] var0) {
      z();
      if (var0 != null && var0.length == f_v.length) {
         System.arraycopy(var0, 0, f_v, 0, f_v.length);
         u();
      }
   }

   public static int[] a(String var0) {
      return com.duelsenjoyer.client.util.cape.CapeA.a(var0, com.duelsenjoyer.client.theme.ThemeManager.f_b, com.duelsenjoyer.client.theme.ThemeManager.f_c);
   }

   public static void v() {
      if (f_B) {
         f_B = false;
         com.duelsenjoyer.client.util.cape.CapeB.a("current", f_v, null);
      }
   }

   private static void z() {
      if (!f_A) {
         f_A = true;
         int[] var0 = com.duelsenjoyer.client.util.cape.CapeA.a("Theme Gradient", com.duelsenjoyer.client.theme.ThemeManager.f_b, com.duelsenjoyer.client.theme.ThemeManager.f_c);
         System.arraycopy(var0, 0, f_v, 0, f_v.length);
         f_w++;
         int var1 = f_w;
         com.duelsenjoyer.client.util.cape.CapeB.a("current", var1x -> {
            if (var1x != null && f_w == var1) {
               System.arraycopy(var1x, 0, f_v, 0, f_v.length);
               f_w++;
            }
         });
      }
   }

   public static void w() {
      z();
      if (f_x != f_w || f_y == null) {
         try {
            if (f_y == null) {
               f_z = new NativeImage(64, 32, false);
               f_y = new DynamicTexture(() -> "duelsenjoyer cape", f_z);
               Minecraft.getInstance().getTextureManager().register(f_m, f_y);
            }

            for (int var0 = 0; var0 < 32; var0++) {
               for (int var1 = 0; var1 < 64; var1++) {
                  f_z.setPixel(var1, var0, f_v[var0 * 64 + var1]);
               }
            }

            f_y.upload();
            f_x = f_w;
         } catch (Throwable var2) {
            f_y = null;
            f_z = null;
         }
      }
   }

   public static boolean x() {
      return f_y != null && f_x != 0;
   }

   @Override
   public void onActivate() {
      w();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      w();
      if (f_B && System.currentTimeMillis() - f_C > 2000L && !(this.mc.gui.screen() instanceof com.duelsenjoyer.client.gui.CapeDesignerPanel)) {
         v();
      }
   }

   public static void a(Avatar var0, AvatarRenderState var1) {
      CapeDesigner var2 = f_p;
      if (var2 != null && var2.isActive() && var0 != null && var0 == Minecraft.getInstance().player && x()) {
         PlayerSkin var3 = var1.skin;
         if (var3 != null) {
            boolean var4 = var1.showCape;
            if (var2.f_s.get()) {
               var1.showCape = true;
            }

            if (var1.showCape) {
               int var5 = (var2.f_r.get() ? 1 : 0) | (var4 ? 2 : 0);
               if (var3 != var2.f_D || var5 != var2.f_F || var2.f_E == null) {
                  Texture var6;
                  if (var2.f_r.get()) {
                     var6 = f_n;
                  } else if (var3.elytra() != null) {
                     var6 = var3.elytra();
                  } else if (var3.cape() != null && var4) {
                     var6 = var3.cape();
                  } else {
                     var6 = f_o;
                  }

                  var2.f_E = new PlayerSkin(var3.body(), f_n, var6, var3.model(), var3.secure());
                  var2.f_D = var3;
                  var2.f_F = var5;
               }

               var1.skin = var2.f_E;
            }
         }
      }
   }
}
