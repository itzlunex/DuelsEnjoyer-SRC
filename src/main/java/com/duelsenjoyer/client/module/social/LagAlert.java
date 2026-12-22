package com.duelsenjoyer.client.module.social;

import com.duelsenjoyer.client.util.Render2DUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;

public final class LagAlert extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = -42390;
   private static final int f_n = -15795;
   private final com.duelsenjoyer.client.setting.SettingGroup f_o = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("threshold")
            .description("Milliseconds without any packet from the server before it counts as lag.")
            .defaultValue(Integer.valueOf(1200))
            .range(250, 10000)
            .sliderRange(500, 5000)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_o
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("low-tps-warning").description("Also shows the badge while the server runs slower than the TPS limit.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("tps-limit")
            .description("Below this many ticks per second the server counts as slow (20 = perfect).")
            .defaultValue(Double.valueOf(15.0))
            .range(1.0, 19.5)
            .sliderRange(5.0, 19.5)
            .decimalPlaces(1)
            .visible(this.f_q::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_o
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("chat-note").description("Writes a short note in chat when the server is back after a lag spike.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t = this.f_o
      .add(new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("scale").description("Size of the badge.").defaultValue(Double.valueOf(1.0)).range(0.5, 2.0).sliderRange(0.5, 2.0).decimalPlaces(2).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("y-offset")
            .description("Distance of the badge from the top of the screen.")
            .defaultValue(Integer.valueOf(6))
            .range(0, 200)
            .sliderRange(0, 100)
            .build()
      );
   private volatile long f_v;
   private volatile float f_w = 20.0F;
   private long f_x = -1L;
   private long f_y;
   private float f_z;
   private long f_A;
   private int f_B = -1;
   private String f_C = "";
   private boolean f_D;
   private int f_E = -42390;
   private long f_F;
   private long f_G;
   private ClientLevel f_H;

   public LagAlert() {
      super(com.duelsenjoyer.client.module.Category.MISC, "lag-alert", "Shows a badge when the server stops responding, and warns about low TPS.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.b();
      this.f_z = 0.0F;
      this.f_A = 0L;
   }

   private void b() {
      this.f_v = System.nanoTime();
      this.f_x = -1L;
      this.f_w = 20.0F;
      this.f_F = 0L;
   }

   public long a() {
      return (System.nanoTime() - this.f_v) / 1000000L;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      long var2 = System.nanoTime();
      this.f_v = var2;
      if (var1.f_a instanceof ClientboundSetTimePacket var4) {
         long var10 = var4.gameTime();
         if (this.f_x >= 0L && var10 > this.f_x) {
            double var7 = (var2 - this.f_y) / 1.0E9;
            if (var7 > 0.05) {
               float var9 = (float)Math.min(20.0, (var10 - this.f_x) / var7);
               this.f_w = this.f_w + (var9 - this.f_w) * 0.35F;
            }
         }

         this.f_x = var10;
         this.f_y = var2;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != this.f_H) {
         this.f_H = var2;
         this.b();
      } else if (var2 != null && !this.c()) {
         long var3 = this.a();
         long var5 = System.currentTimeMillis();
         if (var3 > this.f_p.get().intValue()) {
            if (this.f_F == 0L) {
               this.f_F = var5 - var3;
            }
         } else if (this.f_F != 0L) {
            long var7 = var5 - this.f_F;
            this.f_F = 0L;
            if (this.f_s.get() && var5 - this.f_G > 10000L) {
               this.f_G = var5;
               ChatSoundHelper.a(this.title, ChatSoundHelper.a(com.duelsenjoyer.client.Lang.a("Server is back after %.1fs of lag", var7 / 1000.0), 12566463));
            }
         }
      }
   }

   private boolean c() {
      return this.mc.isLocalServer() && this.mc.isPaused();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_A == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_A) / 1.0E9F);
      this.f_A = var2;
      if (this.mc.level != null && !this.c()) {
         long var5 = this.a();
         boolean var7 = var5 > this.f_p.get().intValue();
         boolean var8 = !var7 && this.f_q.get() && this.f_w < this.f_r.get();
         this.f_z = Render2DUtil.a(this.f_z, !var7 && !var8 ? 0.0F : 1.0F, !var7 && !var8 ? 8.0F : 12.0F, var4);
         if (this.f_z < 0.01F) {
            this.f_B = -1;
         } else {
            if (var7 || var8) {
               int var9 = var7 ? (int)(var5 / 100L) : Math.round(this.f_w * 10.0F);
               if (var9 != this.f_B || var7 != this.f_D) {
                  this.f_B = var9;
                  this.f_D = var7;
                  this.f_C = var7
                     ? com.duelsenjoyer.client.Lang.a("Server not responding · %.1fs", var9 / 10.0)
                     : com.duelsenjoyer.client.Lang.a("Low TPS · %.1f", var9 / 10.0);
                  this.f_E = var7 ? -42390 : -15795;
               }
            }

            this.a(var1.f_a, var2);
         }
      } else {
         this.f_z = 0.0F;
      }
   }

   private void a(GuiGraphicsExtractor var1, long var2) {
      float var4 = this.f_t.get().floatValue();
      float var5 = 1.0F - (1.0F - this.f_z) * (1.0F - this.f_z);
      float var6 = Math.min(1.0F, this.f_z * 1.4F);
      float var7 = Render2DUtil.a(this.f_C) * var4;
      float var8 = 7.0F * var4;
      float var9 = 9.0F * var4;
      float var10 = var7 + var8 * 2.0F + var9;
      float var11 = 15.0F * var4;
      float var12 = var1.guiWidth() / 2.0F;
      float var13 = this.f_u.get().intValue() - (var11 + this.f_u.get().intValue() + 4.0F) * (1.0F - var5);
      float var14 = var12 - var10 / 2.0F;
      float var15 = var12 + var10 / 2.0F;
      float var16 = var13 + var11;
      float var17 = com.duelsenjoyer.client.theme.ThemeManager.b(var11 / 2.0F);
      Render2DUtil.b(var1, var14, var13, var15, var16, var17, this.f_E, var6);
      float var18 = (float)(var2 / 1.0E9 * 1.2 % 1.0);
      float var19 = var14 + var8 + 2.5F * var4;
      float var20 = var13 + var11 / 2.0F;
      Render2DUtil.b(var1, var19, var20, 6.0F * var4, Render2DUtil.a(this.f_E, 0.4F * var6));
      Render2DUtil.b(var1, var19, var20, (2.5F + 3.5F * var18) * var4, 0.8F * var4, Render2DUtil.a(this.f_E, (1.0F - var18) * (1.0F - var18) * 0.8F * var6));
      Render2DUtil.a(var1, var19, var20, 2.3F * var4, Render2DUtil.a(Render2DUtil.a(this.f_E, -1, 0.15F), var6));
      Render2DUtil.b(var1, this.f_C, var14 + var8 + var9, var13 + (var11 - 8.0F * var4) / 2.0F + 0.5F, var4, Render2DUtil.a(-723976, var6));
   }
}
