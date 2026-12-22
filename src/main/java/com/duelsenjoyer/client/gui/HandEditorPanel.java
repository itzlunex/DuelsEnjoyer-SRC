package com.duelsenjoyer.client.gui;

import com.duelsenjoyer.client.util.Render2DUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public final class HandEditorPanel extends BaseGuiScreen {
   private static final float f_p = 214.0F;
   private final com.duelsenjoyer.client.module.render.HandAnimations f_q;
   private int f_r;
   private boolean f_s;

   public HandEditorPanel(Screen var1, com.duelsenjoyer.client.module.render.HandAnimations var2) {
      super("Hand Editor", var1);
      this.f_q = var2;
   }

   @Override
   protected int b() {
      return 560;
   }

   @Override
   protected int c() {
      return 440;
   }

   private InteractionHand l() {
      return this.f_r == 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, double var2, double var4, float var6) {
      LocalPlayer var7 = this.minecraft.player;
      if (var7 == null) {
         this.onClose();
      } else {
         if (this.f_s && this.f_q.isActive() && !var7.isSwinging()) {
            com.duelsenjoyer.client.util.EntityUtil.b(var7, this.l());
         }

         HumanoidArm var8 = this.f_r == 0 ? var7.getMainArm() : var7.getMainArm().getOpposite();
         float var9 = var8 == HumanoidArm.RIGHT ? 12.0F : this.f_d - 12.0F - 214.0F;
         float var10 = 410.0F;
         float var11 = Math.max(8.0F, (this.f_e - var10) / 2.0F);
         float var12 = var9 + 214.0F;
         float var13 = var11 + var10;
         this.b(var1, var9, var11, var12, var13);
         float var14 = var9 + 12.0F;
         float var15 = 190.0F;
         float var16 = var11 + 10.0F;
         this.b(var1, com.duelsenjoyer.client.Lang.a("Hand Editor"), var14, var16, e());
         String var17 = this.f_q.isActive() ? com.duelsenjoyer.client.Lang.a("Live preview") : com.duelsenjoyer.client.Lang.a("Module is off");
         this.a(var1, var17, (float)(var12 - 12.0F - this.b(var17)), var16, this.f_q.isActive() ? -6514261 : -38278);
         var16 += 16.0F;
         if (!this.f_q.isActive()) {
            this.a(var1, var14, var16, var15, 16.0F, com.duelsenjoyer.client.Lang.a("Enable Hand Animations"), true, this.f_q::toggle);
            var16 += 20.0F;
         }

         float var18 = (var15 - 4.0F) / 2.0F;
         this.a(var1, var14, var16, var18, 16.0F, com.duelsenjoyer.client.Lang.a("Main Hand"), this.f_r == 0, () -> this.f_r = 0);
         this.a(var1, var14 + var18 + 4.0F, var16, var18, 16.0F, com.duelsenjoyer.client.Lang.a("Offhand"), this.f_r == 1, () -> this.f_r = 1);
         var16 += 24.0F;
         com.duelsenjoyer.client.module.render.HandAnimations.I_a var19 = this.f_q.a(this.f_r);
         var16 = this.a(var1, var14, var16, var15, var19.f_a, 2, "");
         var16 = this.a(var1, var14, var16, var15, var19.f_b, 2, "");
         var16 = this.a(var1, var14, var16, var15, var19.f_c, 2, "");
         var16 = this.a(var1, var14, var16, var15, var19.f_d, 0, "°");
         var16 = this.a(var1, var14, var16, var15, var19.f_e, 0, "°");
         var16 = this.a(var1, var14, var16, var15, var19.f_f, 0, "°");
         var16 = this.a(var1, var14, var16, var15, var19.f_g, 2, "×");
         this.a(var1, var14, var16, var18, 16.0F, com.duelsenjoyer.client.Lang.a("Reset hand"), false, () -> {
            var19.b();
            this.k();
         });
         this.a(
            var1,
            var14 + var18 + 4.0F,
            var16,
            var18,
            16.0F,
            com.duelsenjoyer.client.Lang.a(this.f_r == 0 ? "Mirror offhand" : "Mirror main hand"),
            false,
            () -> {
               var19.a(this.f_q.a(1 - this.f_r));
               this.k();
            }
         );
         var16 += 24.0F;
         this.a(var1, "Animation", var14, var16);
         var16 += 14.0F;
         var16 = this.a(var1, var14, var16, var15, this.f_q.b());
         if (this.f_q.b().get()) {
            com.duelsenjoyer.client.setting.Setting var20 = this.f_q.c();
            this.a(
               var1,
               var14,
               var16,
               var15,
               "Swing duration",
               ((Integer)var20.get()).intValue(),
               2.0,
               40.0,
               0,
               " " + com.duelsenjoyer.client.Lang.a("ticks"),
               var1x -> var20.set((int)Math.round(var1x)),
               6.0
            );
            var16 += 24.0F;
         }

         var16 = this.a(var1, var14, var16, var15, this.f_q.d());
         var16 = this.a(var1, var14, var16, var15, this.f_q.e());
         var16 = this.a(var1, var14, var16, var15, this.f_q.t());
         this.b(var1, var14, var16, var15, "Preview swing", this.f_s, () -> this.f_s = !this.f_s);
         float var37 = var13 - 26.0F;
         this.a(var1, var14, var37, var18, 16.0F, com.duelsenjoyer.client.Lang.a("Reset all"), false, () -> {
            this.f_q.a(0).b();
            this.f_q.a(1).b();
            this.k();
         });
         this.a(var1, var14 + var18 + 4.0F, var37, var18, 16.0F, com.duelsenjoyer.client.Lang.a("Done"), true, this::onClose);
         String var21 = com.duelsenjoyer.client.Lang.a("Drag the sliders · right click = default · the hand behind is the live preview");
         this.a(var1, var21, (float)((this.f_d - this.b(var21)) / 2.0F), this.f_e - 14.0F, Render2DUtil.a(-1, 0.55F));
      }
   }

   private float a(GuiGraphicsExtractor var1, float var2, float var3, float var4, com.duelsenjoyer.client.setting.Setting<Double> var5, int var6, String var7) {
      double var8 = var5.title.startsWith("Rotation") ? -180.0 : (var5.title.equals("Scale") ? 0.1 : -1.0);
      double var10 = var5.title.startsWith("Rotation") ? 180.0 : (var5.title.equals("Scale") ? 2.0 : 1.0);
      this.a(var1, var2, var3, var4, var5.title, (Double)var5.get(), var8, var10, var6, var7, var5::set, (Double)var5.getDefaultValue());
      return var3 + 24.0F;
   }

   private float a(GuiGraphicsExtractor var1, float var2, float var3, float var4, com.duelsenjoyer.client.setting.Setting<Boolean> var5) {
      this.b(var1, var2, var3, var4, var5.title, (Boolean)var5.get(), () -> {
         var5.set(!(Boolean)var5.get());
         this.k();
      });
      return var3 + 16.0F;
   }
}
