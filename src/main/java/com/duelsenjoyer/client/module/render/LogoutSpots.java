package com.duelsenjoyer.client.module.render;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class LogoutSpots extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 40;
   private static final int f_n = 48;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<LogoutSpots.I_a> f_s;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final Map<UUID, LogoutSpots.I_b> f_A = new HashMap<>();
   private final Map<UUID, LogoutSpots.I_c> f_B = new LinkedHashMap<>();
   private ClientLevel f_C;

   public LogoutSpots() {
      super(com.duelsenjoyer.client.module.Category.f_e, "logout-spots", "Leaves a ghost box where a player logged out, with name, time and distance.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Look");
      this.f_o = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("notify").d("Writes a chat message when a player near you logs out.").a(true).a());
      this.f_p = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("notify-rejoin").d("Writes a chat message when a marked player comes back.").a(false).a());
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("max-age")
            .d("Spots disappear after this many minutes (0 = never).")
            .a(Integer.valueOf(15))
            .a(0, 240)
            .b(0, 60)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("max-distance")
            .d("Spots farther away than this are removed (0 = never).")
            .a(Integer.valueOf(0))
            .a(0, 10000)
            .b(0, 1000)
            .a()
      );
      this.f_s = var2.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("color-mode"))
                  .d("Theme = your GUI accent. Custom = the colour below."))
               .a(LogoutSpots.I_a.Theme))
            .a()
      );
      this.f_t = var2.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a()
            .b("custom-color")
            .d("Spot colour in Custom mode.")
            .a(255, 196, 64, 255)
            .a(() -> this.f_s.get() == LogoutSpots.I_a.Custom)
            .a()
      );
      this.f_u = var2.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("fill-opacity")
            .d("Strength of the ghost box fill in percent.")
            .a(Integer.valueOf(16))
            .a(0, 100)
            .b(0, 60)
            .a()
      );
      this.f_v = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("line-width").d("Thickness of the box outline.").a(Double.valueOf(2.0)).a(0.5, 6.0).b(0.5, 4.0).a(1).c()
      );
      this.f_w = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("through-walls").d("Draws the ghost boxes on top of blocks.").a(true).a());
      this.f_x = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("label").d("Shows a card with name, time since logout and distance.").a(true).a());
      this.f_y = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("label-scale")
            .d("Size of the label card.")
            .a(Double.valueOf(1.0))
            .a(0.5, 2.5)
            .b(0.5, 2.0)
            .a(2)
            .a(() -> this.f_x.get())
            .c()
      );
      this.f_z = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("show-health").d("Adds the health the player had when logging out.").a(true).a(() -> this.f_x.get()).a()
      );
      this.f_j = false;
   }

   @Override
   public void g() {
      this.a();
   }

   @Override
   public void h() {
      this.a();
   }

   private void a() {
      this.f_A.clear();
      this.f_B.clear();
      this.f_C = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      ClientPacketListener var2 = this.f_a.getConnection();
      if (this.f_a.player != null && this.f_a.level != null && var2 != null) {
         if (this.f_a.level != this.f_C) {
            this.f_A.clear();
            this.f_B.clear();
            this.f_C = this.f_a.level;
         }

         for (LogoutSpots.I_b var4 : this.f_A.values()) {
            var4.f_f = false;
         }

         for (AbstractClientPlayer var14 : this.f_a.level.players()) {
            if (var14 != this.f_a.player && !com.duelsenjoyer.client.module.utility.PlayerBypass.b(var14)) {
               UUID var5 = var14.getUUID();
               LogoutSpots.I_b var6 = this.f_A.computeIfAbsent(var5, var0 -> new LogoutSpots.I_b());
               var6.f_a = var14.getName().getString();
               var6.f_b = var14.getBoundingBox();
               var6.f_c = var14.getHealth() + var14.getAbsorptionAmount();
               var6.f_d = var14.getMaxHealth();
               var6.f_f = true;
               var6.f_g = 0;
               var6.f_e = var6.f_e | var2.getPlayerInfo(var5) != null;
               if (this.f_B.remove(var5) != null && this.f_p.get()) {
                  this.a(com.duelsenjoyer.client.Lang.a("%s is back."), var6.f_a);
               }
            }
         }

         Iterator var13 = this.f_A.entrySet().iterator();

         while (var13.hasNext()) {
            Entry var15 = (Entry)var13.next();
            LogoutSpots.I_b var17 = (LogoutSpots.I_b)var15.getValue();
            if (!var17.f_f) {
               if (var17.f_e && var17.f_b != null && var2.getPlayerInfo((UUID)var15.getKey()) == null) {
                  this.a((UUID)var15.getKey(), var17);
                  var13.remove();
               } else if (++var17.f_g > 40) {
                  var13.remove();
               }
            }
         }

         long var16 = System.currentTimeMillis();
         long var18 = this.f_q.get().intValue() * 60000L;
         double var8 = this.f_r.get().intValue();
         Iterator var10 = this.f_B.values().iterator();

         while (var10.hasNext()) {
            LogoutSpots.I_c var11 = (LogoutSpots.I_c)var10.next();
            if (var2.getPlayerInfo(var11.f_a) != null) {
               var10.remove();
               if (this.f_p.get()) {
                  this.a(com.duelsenjoyer.client.Lang.a("%s is back."), var11.f_b);
               }
            } else if (var18 > 0L && var16 - var11.f_g > var18 || var8 > 0.0 && this.f_a.player.distanceToSqr(var11.f_d) > var8 * var8) {
               var10.remove();
            }
         }
      }
   }

   private void a(UUID var1, LogoutSpots.I_b var2) {
      if (this.f_B.size() >= 48) {
         Iterator var3 = this.f_B.keySet().iterator();
         var3.next();
         var3.remove();
      }

      LogoutSpots.I_c var4 = new LogoutSpots.I_c(var1, var2.f_a, var2.f_b, var2.f_c, var2.f_d, System.currentTimeMillis());
      this.f_B.put(var1, var4);
      if (this.f_o.get()) {
         this.a(
            com.duelsenjoyer.client.Lang.a("%s logged out at %d, %d, %d."),
            var2.f_a,
            (int)Math.floor(var4.f_d.x),
            (int)Math.floor(var2.f_b.minY),
            (int)Math.floor(var4.f_d.z)
         );
      }
   }

   private int b() {
      return (this.f_s.get() == LogoutSpots.I_a.Theme ? com.duelsenjoyer.client.theme.ThemeManager.k() : this.f_t.get().b()) | 0xFF000000;
   }

   private static float a(LogoutSpots.I_c var0, long var1) {
      float var3 = Math.min(1.0F, (float)(var1 - var0.f_g) / 400.0F);
      return 1.0F - (1.0F - var3) * (1.0F - var3);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_B.isEmpty()) {
         long var2 = System.currentTimeMillis();
         int var4 = this.b();
         boolean var5 = this.f_w.get();
         float var6 = this.f_v.get().floatValue();
         float var7 = 0.5F + 0.5F * (float)Math.sin(var2 / 450.0);

         for (LogoutSpots.I_c var9 : this.f_B.values()) {
            if (var1.f_a.isVisible(var9.f_c.inflate(0.5))) {
               float var10 = a(var9, var2);
               int var11 = com.duelsenjoyer.client.util.Render2DUtil.a(var4, var10 * this.f_u.get().intValue() / 100.0F);
               com.duelsenjoyer.client.util.Render3DUtil.a(var9.f_c, var11 >>> 24 == 0 ? 0 : var11, com.duelsenjoyer.client.util.Render2DUtil.a(var4, var10 * 0.9F), var6, var5);
               com.duelsenjoyer.client.util.Render3DUtil.a(
                  new Vec3(var9.f_d.x, var9.f_c.minY + 0.02, var9.f_d.z),
                  0.55 + 0.12 * var7,
                  28,
                  com.duelsenjoyer.client.util.Render2DUtil.a(var4, var10 * (0.35F + 0.35F * var7)),
                  var6,
                  var5
               );
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_x.get() && !this.f_B.isEmpty() && this.f_a.player != null) {
         GuiGraphicsExtractor var2 = var1.f_a;
         long var3 = System.currentTimeMillis();
         int var5 = this.b();
         float var6 = this.f_y.get().floatValue();
         Vec3 var7 = this.f_a.player.getEyePosition(var1.f_b);

         for (LogoutSpots.I_c var9 : this.f_B.values()) {
            double[] var10 = com.duelsenjoyer.client.util.Render2DUtil.a(new Vec3(var9.f_d.x, var9.f_c.maxY + 0.45, var9.f_d.z));
            if (var10 != null) {
               float var11 = a(var9, var3);
               int var12 = (int)Math.round(var7.distanceTo(var9.f_d));
               long var13 = Math.max(0L, (var3 - var9.f_g) / 1000L);
               if (var9.f_i == null || var9.f_j != var13 || var9.f_k != var12 || var9.f_l != com.duelsenjoyer.client.Lang.a()) {
                  var9.f_i = com.duelsenjoyer.client.Lang.a("Logged out %s ago", a(var3 - var9.f_g)) + "  ·  " + var12 + "m";
                  var9.f_j = var13;
                  var9.f_k = var12;
                  var9.f_l = com.duelsenjoyer.client.Lang.a();
               }

               this.a(var2, var9, var9.f_i, (float)var10[0], (float)var10[1], var6, var5, var11);
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, LogoutSpots.I_c var2, String var3, float var4, float var5, float var6, int var7, float var8) {
      String var9 = this.f_z.get() ? var2.f_h : "";
      float var10 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_b) + (var9.isEmpty() ? 0 : 6 + com.duelsenjoyer.client.util.Render2DUtil.a(var9));
      float var11 = com.duelsenjoyer.client.util.Render2DUtil.a(var3) * 0.75F;
      float var12 = (Math.max(var10, var11) + 14.0F) * var6;
      float var13 = 24.0F * var6;
      float var14 = var4 - var12 / 2.0F;
      float var15 = var5 - var13;
      float var16 = var4 + var12 / 2.0F;
      float var17 = com.duelsenjoyer.client.theme.ThemeManager.b(4.0F) * var6;
      com.duelsenjoyer.client.util.Render2DUtil.b(var1, var14, var15, var16, var5, var17, var7, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(
         var1, var14 + 2.5F * var6, var15 + 4.0F * var6, var14 + 4.0F * var6, var5 - 4.0F * var6, 0.75F * var6, com.duelsenjoyer.client.util.Render2DUtil.a(var7, var8)
      );
      float var18 = var14 + 8.0F * var6;
      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, var2.f_b, var18, var15 + 3.5F * var6, var6, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_i, var8)
      );
      if (!var9.isEmpty()) {
         float var19 = var2.f_e / Math.max(1.0F, var2.f_f);
         com.duelsenjoyer.client.util.Render2DUtil.b(
            var1,
            var9,
            var18 + (com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_b) + 6) * var6,
            var15 + 3.5F * var6,
            var6,
            com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.d(var19), var8)
         );
      }

      com.duelsenjoyer.client.util.Render2DUtil.b(
         var1, var3, var18, var15 + 14.0F * var6, 0.75F * var6, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.theme.ThemeManager.f_j, var8)
      );
   }

   private static String a(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      if (var2 < 60L) {
         return var2 + "s";
      } else {
         return var2 < 3600L
            ? var2 / 60L + "m " + String.format("%02d", var2 % 60L) + "s"
            : var2 / 3600L + "h " + String.format("%02d", var2 / 60L % 60L) + "m";
      }
   }

   public enum I_a {
      Theme,
      Custom;
   }

   private static final class I_b {
      String f_a;
      AABB f_b;
      float f_c;
      float f_d;
      boolean f_e;
      boolean f_f;
      int f_g;
   }

   private static final class I_c {
      final UUID f_a;
      final String f_b;
      final AABB f_c;
      final Vec3 f_d;
      final float f_e;
      final float f_f;
      final long f_g;
      final String f_h;
      String f_i;
      long f_j = -1L;
      int f_k = -2147483648;
      com.duelsenjoyer.client.Lang.I_a f_l;

      I_c(UUID var1, String var2, AABB var3, float var4, float var5, long var6) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
         this.f_d = var3.getCenter();
         this.f_e = var4;
         this.f_f = var5;
         this.f_g = var6;
         this.f_h = String.format("%.1f❤", var4);
      }
   }
}
