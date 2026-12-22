package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public final class SkinProtect extends com.duelsenjoyer.client.module.Module {
   public static final Identifier f_m = Identifier.fromNamespaceAndPath("duelsenjoyer", "skin/protect");
   private static final Texture f_n = new ResourceTexture(f_m, f_m);
   private static final Texture f_o = new ResourceTexture(Identifier.withDefaultNamespace("entity/player/wide/steve"));
   private static final Texture f_p = new ResourceTexture(Identifier.withDefaultNamespace("entity/player/slim/steve"));
   private static SkinProtect f_q;
   private final com.duelsenjoyer.client.setting.Setting<SkinProtect.I_a> f_r;
   private final com.duelsenjoyer.client.setting.Setting<SkinProtect.I_b> f_s;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<String> f_u;
   private com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private static int[] f_w;
   private static boolean f_x;
   private static int f_y;
   private static int f_z;
   private static DynamicTexture f_A;
   private static NativeImage f_B;
   private static String f_C;
   private static String f_D;
   private static long f_E;
   private PlayerSkin f_F;
   private PlayerSkin f_G;
   private int f_H = -1;

   public SkinProtect() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "skin-protect",
         "Skin Protect",
         "Hides your real skin: you see Steve, a built-in DuelsEnjoyer skin, a PNG of your choice or another player's skin instead (hand, third person, tab list, inventory). Purely local: other players still see your real skin."
      );
      f_q = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_r = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("mode"))
                        .title("Skin"))
                     .description("Steve = the default skin. Custom = built-in DuelsEnjoyer skin. File = a PNG you upload. Name = the skin of a Minecraft account."))
                  .defaultValue(SkinProtect.I_a.Steve))
               .onChanged(var1x -> this.b()))
            .build()
      );
      this.f_s = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("model"))
                        .title("Arm model"))
                     .description("Wide (Steve, 4 px arms) or Slim (Alex, 3 px arms). Auto = Wide, for Name the account's own model."))
                  .defaultValue(SkinProtect.I_b.Auto))
               .onChanged(var1x -> this.b()))
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("choose-file")
            .title("Choose PNG…")
            .description("Pick a skin PNG (64x64 or 64x32). It is copied to duelsenjoyer/skins/file.png.")
            .defaultValue(false)
            .visible(() -> this.f_r.get() == SkinProtect.I_a.File)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.f_t.set(false);
                     this.e();
                  });
               }
            })
            .build()
      );
      this.f_u = var1.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder()
            .name("player-name")
            .title("Player name")
            .description("Minecraft name whose skin you want to wear (downloaded from Mojang, cached in duelsenjoyer/skins/name/).")
            .defaultValue("")
            .visible(() -> this.f_r.get() == SkinProtect.I_a.Name)
            .onChanged(var1x -> {
               f_E = System.currentTimeMillis();
               this.b();
            })
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("refresh-skin")
            .title("Download again")
            .description("Fetches the skin of this name again (after the player changed it).")
            .defaultValue(false)
            .visible(() -> this.f_r.get() == SkinProtect.I_a.Name)
            .onChanged(var1x -> {
               if (var1x) {
                  this.mc.execute(() -> {
                     this.f_v.set(false);
                     this.a(true);
                  });
               }
            })
            .build()
      );
      this.chatFeedback = false;
   }

   public static SkinProtect a() {
      return f_q;
   }

   private void b() {
      f_C = null;
      f_D = null;
      this.f_G = null;
   }

   private String c() {
      return switch ((SkinProtect.I_a)this.f_r.get()) {
         case Steve -> "steve";
         case Custom -> "custom:" + (this.f_s.get() == SkinProtect.I_b.Slim ? "slim" : "wide");
         case File -> "file";
         case Name -> "name:" + this.f_u.get().trim().toLowerCase(Locale.ROOT);
      };
   }

   private void d() {
      String var1 = this.c();
      if (!var1.equals(f_C) && !var1.equals(f_D) && !var1.equals("steve")) {
         switch ((SkinProtect.I_a)this.f_r.get()) {
            case Custom:
               a(var1, com.duelsenjoyer.client.util.skin.SkinA.a(this.f_s.get() == SkinProtect.I_b.Slim), false);
               break;
            case File:
               f_D = var1;
               com.duelsenjoyer.client.util.skin.SkinB.a(var2 -> {
                  if (var1.equals(f_D)) {
                     f_D = null;
                     if (var2.a() != null) {
                        a(var1, var2.a(), false);
                     } else {
                        f_C = var1;
                        f_w = null;
                        if (var2.c() != null) {
                           this.a(var2.c());
                        }
                     }
                  }
               });
               break;
            case Name:
               if (System.currentTimeMillis() - f_E > 900L) {
                  this.a(false);
               }
         }
      }
   }

   private void a(boolean var1) {
      String var2 = this.f_u.get().trim();
      String var3 = "name:" + var2.toLowerCase(Locale.ROOT);
      if (!com.duelsenjoyer.client.util.skin.SkinB.a(var2)) {
         f_C = var3;
         f_w = null;
         if (!var2.isEmpty()) {
            this.a(com.duelsenjoyer.client.Lang.a("That is not a valid Minecraft name."));
         }
      } else {
         f_D = var3;
         com.duelsenjoyer.client.util.skin.SkinB.a(var2, var1, var4 -> {
            if (var3.equals(f_D)) {
               f_D = null;
               if (var4.a() != null) {
                  a(var3, var4.a(), var4.b());
                  if (var1) {
                     this.a(com.duelsenjoyer.client.Lang.a("Skin of %s downloaded.", var2));
                  }
               } else {
                  f_C = var3;
                  f_w = null;
                  this.a(var4.c());
               }
            }
         });
      }
   }

   private void e() {
      com.duelsenjoyer.client.util.skin.SkinB.b(var1 -> {
         if (var1.a() != null) {
            if (this.f_r.get() == SkinProtect.I_a.File) {
               a("file", var1.a(), false);
            }

            this.a(com.duelsenjoyer.client.Lang.a("Skin loaded."));
         } else if (var1.c() != null) {
            this.a(var1.c());
         }
      });
   }

   private static void a(String var0, int[] var1, boolean var2) {
      f_w = var1;
      f_x = var2;
      f_C = var0;
      f_y++;
      if (f_q != null) {
         f_q.f_G = null;
      }
   }

   private void a(String var1) {
      if (var1 != null) {
         com.duelsenjoyer.client.module.social.NotificationToastRenderer.a(com.duelsenjoyer.client.Lang.a(this.title), var1, com.duelsenjoyer.client.theme.ThemeManager.k());
      }
   }

   private static void t() {
      if (f_w != null && (f_z != f_y || f_A == null)) {
         try {
            if (f_A == null) {
               f_B = new NativeImage(64, 64, false);
               f_A = new DynamicTexture(() -> "duelsenjoyer skin protect", f_B);
               Minecraft.getInstance().getTextureManager().register(f_m, f_A);
            }

            for (int var0 = 0; var0 < 64; var0++) {
               for (int var1 = 0; var1 < 64; var1++) {
                  f_B.setPixel(var1, var0, f_w[var0 * 64 + var1]);
               }
            }

            f_A.upload();
            f_z = f_y;
         } catch (Throwable var2) {
            f_A = null;
            f_B = null;
         }
      }
   }

   @Override
   public void onActivate() {
      this.b();
      this.d();
      t();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      this.d();
      t();
   }

   private static UUID u() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.player != null) {
         return var0.player.getUUID();
      } else {
         return var0.getUser() == null ? null : var0.getUser().getProfileId();
      }
   }

   public static PlayerSkin a(UUID var0, PlayerSkin var1) {
      SkinProtect var2 = f_q;
      return var2 != null && var2.isActive() && var1 != null && var0 != null && var0.equals(u()) ? var2.a(var1) : var1;
   }

   public static PlayerSkin a(Object var0, PlayerSkin var1) {
      SkinProtect var2 = f_q;
      return var2 != null && var2.isActive() && var1 != null && var0 == Minecraft.getInstance().player ? var2.a(var1) : var1;
   }

   private PlayerSkin a(PlayerSkin var1) {
      if (var1 == this.f_G) {
         return var1;
      }

      Minecraft var2 = Minecraft.getInstance();
      if (var2.isSameThread()) {
         t();
      }

      boolean var3 = this.f_r.get() != SkinProtect.I_a.Steve && f_w != null && f_A != null && f_z == f_y && this.c().equals(f_C);

      boolean var4 = switch ((SkinProtect.I_b)this.f_s.get()) {
         case Auto -> var3 && f_x;
         case Wide -> false;
         case Slim -> true;
      };
      int var5 = (var3 ? 1 : 0) | (var4 ? 2 : 0) | f_y << 2;
      if (var1 != this.f_F || var5 != this.f_H || this.f_G == null) {
         Texture var6 = var3 ? f_n : (var4 ? f_p : f_o);
         this.f_G = new PlayerSkin(var6, var1.cape(), var1.elytra(), var4 ? PlayerModelType.SLIM : PlayerModelType.WIDE, var1.secure());
         this.f_F = var1;
         this.f_H = var5;
      }

      return this.f_G;
   }

   public enum I_a {
      Steve,
      Custom,
      File,
      Name;
   }

   public enum I_b {
      Auto,
      Wide,
      Slim;
   }
}
