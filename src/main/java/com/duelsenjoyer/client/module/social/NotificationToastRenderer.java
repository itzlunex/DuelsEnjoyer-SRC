package com.duelsenjoyer.client.module.social;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class NotificationToastRenderer {
   private static final int f_a = 4;
   private static final float f_b = 4.5F;
   private static final List<NotificationToastRenderer.I_a> f_c = new ArrayList<>();
   private static long f_d;
   private static final Object f_e = new Object() {
      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
         if (NotificationToastRenderer.f_c.isEmpty()) {
            NotificationToastRenderer.f_d = 0L;
         } else {
            Minecraft var2 = Minecraft.getInstance();
            if (!var2.gui.hud.isHidden()) {
               long var3 = System.nanoTime();
               float var5 = NotificationToastRenderer.f_d == 0L ? 0.016F : Math.min(0.1F, (float)(var3 - NotificationToastRenderer.f_d) / 1.0E9F);
               NotificationToastRenderer.f_d = var3;
               GuiGraphicsExtractor var6 = var1.f_a;
               float var7 = var6.guiWidth();
               float var8 = 6.0F;

               for (int var9 = 0; var9 < NotificationToastRenderer.f_c.size(); var9++) {
                  NotificationToastRenderer.I_a var10 = NotificationToastRenderer.f_c.get(var9);
                  float var11 = (float)(var3 - var10.f_d) / 1.0E9F;
                  if (var11 > 4.5F) {
                     var10.f_f = Render2DUtil.a(var10.f_f, 1.0F, 9.0F, var5);
                  }

                  if (var10.f_f > 0.98F) {
                     NotificationToastRenderer.f_c.remove(var9--);
                  } else {
                     var10.f_e = var10.f_e < 0.0F ? var8 : Render2DUtil.a(var10.f_e, var8, 12.0F, var5);
                     float var12 = NotificationToastRenderer.a(var6, var10, var7, var10.f_e, var11);
                     var8 += (var12 + 4.0F) * (1.0F - var10.f_f);
                  }
               }
            }
         }
      }
   };

   private NotificationToastRenderer() {
   }

   public static void a(String var0, String var1, int var2) {
      for (int var3 = 0; var3 < f_c.size(); var3++) {
         NotificationToastRenderer.I_a var4 = f_c.get(var3);
         if (var4.f_a.equals(var0) && var4.f_b.equals(var1)) {
            f_c.remove(var3);
            break;
         }
      }

      f_c.add(0, new NotificationToastRenderer.I_a(var0, var1, var2 | 0xFF000000));

      while (f_c.size() > 4) {
         f_c.remove(f_c.size() - 1);
      }
   }

   private static float a(GuiGraphicsExtractor var0, NotificationToastRenderer.I_a var1, float var2, float var3, float var4) {
      float var5 = Render2DUtil.c(Math.min(1.0F, var4 / 0.38F));
      float var6 = Math.min(1.0F, var4 / 0.15F) * (1.0F - var1.f_f);
      float var7 = Math.max(Render2DUtil.a(var1.f_a), Render2DUtil.a(var1.f_b) * 0.8F);
      float var8 = 18.0F + var7 + 10.0F;
      float var9 = 25.0F;
      float var10 = var2 - 6.0F + (1.0F - var5) * (var8 + 12.0F) + var1.f_f * 18.0F;
      float var11 = var10 - var8;
      float var12 = var3;
      float var13 = var3 + var9;
      Render2DUtil.b(var0, var11, var12, var10, var13, 7.0F, var1.f_c, var6);
      float var14 = var11 + 9.0F;
      float var15 = var12 + 8.5F;
      Render2DUtil.b(var0, var14, var15, 6.0F, Render2DUtil.a(var1.f_c, 0.45F * var6));
      Render2DUtil.a(var0, var14, var15, 2.2F, Render2DUtil.a(var1.f_c, var6));
      Render2DUtil.b(var0, var1.f_a, var11 + 16.0F, var12 + 5.0F, 1.0F, Render2DUtil.a(-723976, var6));
      Render2DUtil.b(var0, var1.f_b, var11 + 16.0F, var12 + 15.0F, 0.8F, Render2DUtil.a(-6514261, var6));
      float var16 = 1.0F - Math.min(1.0F, var4 / 4.5F);
      Render2DUtil.a(var0, var11 + 7.0F, var13 - 2.2F, var11 + 7.0F + (var8 - 14.0F) * var16, var13 - 1.2F, 0.5F, Render2DUtil.a(var1.f_c, 0.55F * var6));
      return var9;
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_e);
   }

   private static final class I_a {
      final String f_a;
      final String f_b;
      final int f_c;
      final long f_d = System.nanoTime();
      float f_e = -1.0F;
      float f_f;

      I_a(String var1, String var2, int var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }
   }
}
