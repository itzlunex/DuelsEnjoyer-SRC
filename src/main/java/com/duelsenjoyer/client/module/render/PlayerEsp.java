package com.duelsenjoyer.client.module.render;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PlayerEsp extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<PlayerEsp.I_c> f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<PlayerEsp.I_a> f_p;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_C;
   private final Map<UUID, float[]> f_D = new HashMap<>();
   private final Map<UUID, PlayerEsp.I_b> f_E = new HashMap<>();
   private final Set<UUID> f_F = new HashSet<>();
   private ClientLevel f_G;
   private long f_H;
   private static PlayerEsp f_I;

   public PlayerEsp() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "player-esp",
         "Shows every player through walls, as far as the server sends them: glowing outline, 3D box, corner brackets or a soft glow. Can also mark where players were last seen."
      );
      f_I = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Colors");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Style");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Far players");
      this.f_m = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mode"))
                  .description(
                     "Outline = glowing silhouette of the player's real shape. Box = 3D outline with a faint fill. Corners = 2D brackets on screen. Glow = soft layered aura."
                  ))
               .defaultValue(PlayerEsp.I_c.Outline))
            .build()
      );
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("through-walls")
            .description("Draws the 3D shapes on top of blocks.")
            .defaultValue(true)
            .visible(() -> this.f_m.get() == PlayerEsp.I_c.Box || this.f_m.get() == PlayerEsp.I_c.Glow)
            .build()
      );
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("invisibles").description("Also outlines invisible players.").defaultValue(true).build());
      this.f_p = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("Theme = your GUI accent. Health = green to red by remaining health. Custom = the colour below."))
               .defaultValue(PlayerEsp.I_a.Theme))
            .build()
      );
      this.f_q = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("custom-color")
            .description("Outline colour in Custom mode.")
            .defaultValue(255, 255, 255, 255)
            .visible(() -> this.f_p.get() == PlayerEsp.I_a.Custom)
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("fill-opacity")
            .description("Strength of the translucent fill in percent (Box mode).")
            .defaultValue(Integer.valueOf(14))
            .range(0, 100)
            .sliderRange(0, 60)
            .visible(() -> this.f_m.get() == PlayerEsp.I_c.Box)
            .build()
      );
      this.f_s = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("hit-flash").description("Briefly flashes red when the player takes damage.").defaultValue(true).build());
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("target-highlight")
            .description("Marks the current Kill Aura / Silent Aim target with a pulsing colour and a ring that glides along its body.")
            .defaultValue(true)
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("target-color").description("Colour of the combat target highlight.").defaultValue(255, 77, 94, 255).visible(() -> this.f_t.get()).build()
      );
      this.f_v = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("line-width").description("Thickness of the outlines.").defaultValue(Double.valueOf(2.0)).range(0.5, 6.0).sliderRange(0.5, 4.0).decimalPlaces(1).build()
      );
      this.f_w = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("glow-layers")
            .description("How many soft layers build the glow (more = smoother, a bit slower).")
            .defaultValue(Integer.valueOf(5))
            .range(2, 10)
            .sliderRange(2, 8)
            .visible(() -> this.f_m.get() == PlayerEsp.I_c.Glow)
            .build()
      );
      this.f_x = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("corner-length")
            .description("Length of the corner brackets relative to the box size.")
            .defaultValue(Double.valueOf(0.25))
            .range(0.1, 0.5)
            .sliderRange(0.1, 0.5)
            .decimalPlaces(2)
            .visible(() -> this.f_m.get() == PlayerEsp.I_c.Corners)
            .build()
      );
      this.f_y = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("health-bar")
            .description("Shows an animated health bar next to the corner box.")
            .defaultValue(true)
            .visible(() -> this.f_m.get() == PlayerEsp.I_c.Corners)
            .build()
      );
      this.f_z = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("last-seen")
            .title("Last seen marks")
            .description("When a player gets too far away for the server to send him, a faint box stays where he was last seen and slowly fades.")
            .defaultValue(true)
            .build()
      );
      this.f_A = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("last-seen-time")
            .title("Last seen time (s)")
            .description("How long the last seen mark stays.")
            .defaultValue(Integer.valueOf(60))
            .range(5, 300)
            .sliderRange(10, 180)
            .visible(() -> this.f_z.get())
            .build()
      );
      this.f_B = var4.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").description("Line from your crosshair to every player.").defaultValue(false).build());
      this.f_C = var4.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tracer-opacity")
            .description("Strength of the tracer lines in percent.")
            .defaultValue(Integer.valueOf(55))
            .range(5, 100)
            .sliderRange(5, 100)
            .visible(() -> this.f_B.get())
            .build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_D.clear();
      this.f_E.clear();
      this.f_F.clear();
      this.f_G = null;
      this.f_H = System.nanoTime();
   }

   @Override
   public void onDeactivate() {
      this.f_D.clear();
      this.f_E.clear();
      this.f_F.clear();
      this.f_G = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (var2 != this.f_G) {
            this.f_G = var2;
            this.f_E.clear();
         }

         long var3 = System.currentTimeMillis();
         this.f_F.clear();

         for (AbstractClientPlayer var6 : var2.players()) {
            if (var6 != this.mc.player && !var6.isSpectator() && !com.duelsenjoyer.client.module.utility.PlayerBypass.a(var6)) {
               UUID var7 = var6.getUUID();
               this.f_F.add(var7);
               PlayerEsp.I_b var8 = this.f_E.get(var7);
               if (var8 == null) {
                  if (this.f_E.size() >= 256) {
                     continue;
                  }

                  var8 = new PlayerEsp.I_b();
                  this.f_E.put(var7, var8);
               }

               var8.f_a = var6.getName().getString();
               var8.f_b = var6.getBoundingBox();
               var8.f_d = var6.isDeadOrDying();
               var8.f_e = com.duelsenjoyer.client.util.FriendsManager.a().b(var6);
               var8.f_c = var3;
            }
         }

         long var9 = this.f_A.get().intValue() * 1000L;
         this.f_E.entrySet().removeIf(var5 -> !this.f_F.contains(var5.getKey()) && (var5.getValue().f_d || var3 - var5.getValue().f_c > var9));
      }
   }

   public static int a(Entity var0) {
      PlayerEsp var1 = f_I;
      boolean var2 = var1 != null
         && var1.isActive()
         && var1.f_m.get() == PlayerEsp.I_c.Outline
         && var1.mc.player != null
         && var0 instanceof AbstractClientPlayer var3
         && !var1.a(var3);
      return var2 ? var1.b((AbstractClientPlayer)var0) & 16777215 : -1;
   }

   private boolean a(AbstractClientPlayer var1) {
      return var1 == this.mc.player
         || var1.isDeadOrDying()
         || var1.isSpectator()
         || !this.f_o.get() && var1.isInvisible()
         || com.duelsenjoyer.client.module.utility.PlayerBypass.a(var1);
   }

   private int b(AbstractClientPlayer var1) {
      int var2;
      if (com.duelsenjoyer.client.util.FriendsManager.c() && com.duelsenjoyer.client.util.FriendsManager.a().b(var1)) {
         var2 = com.duelsenjoyer.client.util.FriendsManager.b();
      } else {
         var2 = switch ((PlayerEsp.I_a)this.f_p.get()) {
            case Theme -> com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
            case Health -> com.duelsenjoyer.client.util.Render2DUtil.d(c(var1));
            case Custom -> this.f_q.get().b() | 0xFF000000;
         };
      }

      if (this.f_t.get() && EspRenderHelper.a(var1)) {
         var2 = com.duelsenjoyer.client.util.Render2DUtil.a(var2, this.f_u.get().b() | 0xFF000000, 0.55F + 0.45F * EspRenderHelper.b());
      }

      if (this.f_s.get() && var1.hurtTime > 0) {
         var2 = com.duelsenjoyer.client.util.Render2DUtil.a(var2, -50354, var1.hurtTime / 10.0F);
      }

      return var2;
   }

   private static float c(AbstractClientPlayer var0) {
      return Math.max(0.0F, Math.min(1.0F, var0.getHealth() / Math.max(1.0F, var0.getMaxHealth())));
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.mc.player != null && this.mc.level != null) {
         if (this.f_t.get()) {
            this.b(var1);
         }

         if (this.f_z.get()) {
            this.c(var1);
         }

         Vec3 var2 = null;
         if (this.f_B.get()) {
            Camera var3 = this.mc.gameRenderer.mainCamera();
            var2 = var1.f_b.add(Vec3.directionFromRotation(var3.xRot(), var3.yRot()));
         }

         float var15 = this.f_C.get().intValue() / 100.0F;
         PlayerEsp.I_c var4 = this.f_m.get();
         boolean var5 = this.f_n.get();
         float var6 = this.f_v.get().floatValue();

         for (AbstractClientPlayer var8 : this.mc.level.players()) {
            if (!this.a(var8)) {
               AABB var9 = com.duelsenjoyer.client.module.combat.Hitboxes.a(var8, var1.f_c);
               int var10 = this.b(var8);
               if (var2 != null) {
                  com.duelsenjoyer.client.util.Render3DUtil.a(var2, var9.getCenter(), com.duelsenjoyer.client.util.Render2DUtil.a(var10, var15), 1.2F, true);
               }

               if (var4 != PlayerEsp.I_c.Corners && var1.f_a.isVisible(var9.inflate(0.5))) {
                  if (var4 == PlayerEsp.I_c.Outline) {
                     if (!var8.shouldRender(var1.f_b.x, var1.f_b.y, var1.f_b.z)) {
                        com.duelsenjoyer.client.util.Render3DUtil.a(
                           var9.inflate(0.04), com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.12F), com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.95F), var6, true
                        );
                     }
                  } else if (var4 == PlayerEsp.I_c.Box) {
                     int var16 = com.duelsenjoyer.client.util.Render2DUtil.a(var10, this.f_r.get().intValue() / 100.0F);
                     com.duelsenjoyer.client.util.Render3DUtil.a(var9.inflate(0.04), var16 >>> 24 == 0 ? 0 : var16, var10, var6, var5);
                  } else {
                     int var11 = this.f_w.get();

                     for (int var12 = var11; var12 >= 1; var12--) {
                        float var13 = (float)var12 / var11;
                        float var14 = 0.16F * (1.0F - var13 * 0.75F);
                        com.duelsenjoyer.client.util.Render3DUtil.a(var9.inflate(0.02 + 0.07 * var12), com.duelsenjoyer.client.util.Render2DUtil.a(var10, var14), 0, var6, var5);
                     }

                     com.duelsenjoyer.client.util.Render3DUtil.a(var9.inflate(0.02), 0, com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.85F), var6 * 0.75F, var5);
                  }
               }
            }
         }
      }
   }

   private void b(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      LivingEntity var2 = EspRenderHelper.a();
      if (var2 != null && var2 != this.mc.player) {
         AABB var3 = com.duelsenjoyer.client.module.combat.Hitboxes.a(var2, var1.f_c);
         if (var1.f_a.isVisible(var3.inflate(0.5))) {
            double var4 = 0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 420.0);
            double var6 = var3.minY + 0.05 + (var3.getYsize() - 0.1) * var4;
            double var8 = Math.max(var3.getXsize(), var3.getZsize()) * 0.5 + 0.12;
            int var10 = this.f_u.get().b() | 0xFF000000;
            Vec3 var11 = new Vec3((var3.minX + var3.maxX) * 0.5, var6, (var3.minZ + var3.maxZ) * 0.5);
            float var12 = this.f_v.get().floatValue();
            com.duelsenjoyer.client.util.Render3DUtil.a(var11, var8 + 0.06, 36, com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.22F), var12 + 1.5F, true);
            com.duelsenjoyer.client.util.Render3DUtil.a(var11, var8, 36, com.duelsenjoyer.client.util.Render2DUtil.a(var10, 0.85F), var12, true);
         }
      }
   }

   private void c(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_E.isEmpty()) {
         long var2 = System.currentTimeMillis();
         float var4 = this.f_A.get().intValue() * 1000.0F;
         int var5 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         int var6 = com.duelsenjoyer.client.util.FriendsManager.c() ? com.duelsenjoyer.client.util.FriendsManager.b() | 0xFF000000 : var5;
         float var7 = Math.max(1.0F, this.f_v.get().floatValue() * 0.75F);

         for (Entry var9 : this.f_E.entrySet()) {
            PlayerEsp.I_b var10 = (PlayerEsp.I_b)var9.getValue();
            if (!this.f_F.contains(var9.getKey()) && var10.f_b != null) {
               float var11 = Mth.clamp((float)(var2 - var10.f_c) / var4, 0.0F, 1.0F);
               float var12 = (1.0F - var11) * (1.0F - var11 * 0.4F);
               if (!(var12 <= 0.02F)) {
                  int var13 = var10.f_e ? var6 : var5;
                  AABB var14 = var10.f_b;
                  if (var1.f_a.isVisible(var14.inflate(0.5))) {
                     com.duelsenjoyer.client.util.Render3DUtil.a(
                        var14, com.duelsenjoyer.client.util.Render2DUtil.a(var13, 0.08F * var12), com.duelsenjoyer.client.util.Render2DUtil.a(var13, 0.7F * var12), var7, true
                     );
                  }

                  Vec3 var15 = new Vec3((var14.minX + var14.maxX) * 0.5, var14.maxY + 0.5, (var14.minZ + var14.maxZ) * 0.5);
                  double var16 = Math.sqrt(var1.f_b.distanceToSqr(var15));
                  float var18 = (float)Mth.clamp(var16 * 0.012, 0.3, 2.0);
                  long var19 = Math.max(0L, (var2 - var10.f_c) / 1000L);
                  String var21 = var10.f_a + " · " + com.duelsenjoyer.client.Lang.a("last seen %ds ago", var19);
                  com.duelsenjoyer.client.util.Render3DUtil.a(
                     var21,
                     var15.add(0.0, var16 * 0.01, 0.0),
                     com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.a(var13, -1, 0.5F), 0.95F * var12),
                     var18,
                     true
                  );
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.mc.player != null && this.mc.level != null && this.f_m.get() == PlayerEsp.I_c.Corners) {
         long var2 = System.nanoTime();
         float var4 = Math.min(0.1F, (float)(var2 - this.f_H) / 1.0E9F);
         this.f_H = var2;
         GuiGraphicsExtractor var5 = var1.f_a;
         float var6 = Math.max(0.75F, this.f_v.get().floatValue() * 0.6F);

         for (AbstractClientPlayer var8 : this.mc.level.players()) {
            if (!this.a(var8)) {
               float var9 = 1.0F;
               float[] var10 = a(com.duelsenjoyer.client.module.combat.Hitboxes.a(var8, var1.f_b).inflate(0.05));
               if (var10 != null) {
                  int var11 = this.b(var8);
                  this.a(var5, var10[0], var10[1], var10[2], var10[3], var6, var11, var9);
                  if (this.f_y.get()) {
                     float[] var12 = this.f_D.computeIfAbsent(var8.getUUID(), var1x -> new float[]{c(var8)});
                     var12[0] = com.duelsenjoyer.client.util.Render2DUtil.a(var12[0], c(var8), 9.0F, var4);
                     float var13 = var10[0] - 2.5F;
                     float var14 = var13 - 2.0F;
                     float var15 = var10[1];
                     float var16 = var10[3];
                     com.duelsenjoyer.client.util.Render2DUtil.a(
                        var5, var14 - 0.5F, var15 - 0.5F, var13 + 0.5F, var16 + 0.5F, com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.55F * var9)
                     );
                     float var17 = var16 - (var16 - var15) * var12[0];
                     com.duelsenjoyer.client.util.Render2DUtil.a(
                        var5,
                        var14,
                        var17,
                        var13,
                        var16,
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.d(var12[0]), var9),
                        com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.d(var12[0] * 0.6F), var9)
                     );
                     float var18 = var8.getAbsorptionAmount();
                     if (var18 > 0.0F) {
                        float var19 = Math.min(1.0F, var18 / Math.max(1.0F, var8.getMaxHealth()));
                        com.duelsenjoyer.client.util.Render2DUtil.a(
                           var5, var14, var16 - (var16 - var15) * var19, var13, var16, com.duelsenjoyer.client.util.Render2DUtil.a(-14275, 0.75F * var9)
                        );
                     }
                  }
               }
            }
         }

         if (this.f_D.size() > 64) {
            this.f_D.clear();
         }
      }
   }

   private static float[] a(AABB var0) {
      float var1 = 3.4028235E38F;
      float var2 = 3.4028235E38F;
      float var3 = -3.4028235E38F;
      float var4 = -3.4028235E38F;

      for (int var5 = 0; var5 < 8; var5++) {
         double[] var6 = com.duelsenjoyer.client.util.Render2DUtil.a(
            new Vec3((var5 & 1) == 0 ? var0.minX : var0.maxX, (var5 & 2) == 0 ? var0.minY : var0.maxY, (var5 & 4) == 0 ? var0.minZ : var0.maxZ)
         );
         if (var6 == null) {
            return null;
         }

         var1 = Math.min(var1, (float)var6[0]);
         var2 = Math.min(var2, (float)var6[1]);
         var3 = Math.max(var3, (float)var6[0]);
         var4 = Math.max(var4, (float)var6[1]);
      }

      return !(var3 - var1 < 1.0F) && !(var4 - var2 < 1.0F) ? new float[]{var1, var2, var3, var4} : null;
   }

   private void a(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8) {
      float var9 = (float)Math.max(3.0, Math.min(var4 - var2, var5 - var3) * this.f_x.get());
      int var10 = com.duelsenjoyer.client.util.Render2DUtil.a(-16777216, 0.6F * var8);
      a(var1, var2, var3, var4, var5, var9, var6 + 1.0F, -0.5F, var10);
      a(var1, var2, var3, var4, var5, var9, var6, 0.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var7, var8));
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      var1 += var7;
      var2 += var7;
      var3 -= var7;
      var4 -= var7;
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var1, var2, var1 + var5, var2 + var6, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var1, var2 + var6, var1 + var6, var2 + var5, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var3 - var5, var2, var3, var2 + var6, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var3 - var6, var2 + var6, var3, var2 + var5, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var1, var4 - var6, var1 + var5, var4, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var1, var4 - var5, var1 + var6, var4 - var6, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var3 - var5, var4 - var6, var3, var4, var8);
      com.duelsenjoyer.client.util.Render2DUtil.a(var0, var3 - var6, var4 - var5, var3, var4 - var6, var8);
   }

   public enum I_a {
      Theme,
      Health,
      Custom;
   }

   private static final class I_b {
      String f_a = "";
      AABB f_b;
      long f_c;
      boolean f_d;
      boolean f_e;
   }

   public enum I_c {
      Box,
      Corners,
      Glow,
      Outline;
   }
}
