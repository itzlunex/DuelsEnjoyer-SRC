package com.duelsenjoyer.client.util.hub;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class HubD {
   public static final int f_a = 320;
   public static final int f_b = 160;
   private static final int f_c = 14;
   private static final int f_d = 40;
   private static final Map<String, HubD.I_a> f_e = new LinkedHashMap<>(16, 0.75F, true);
   private static int f_f;

   private HubD() {
   }

   public static Identifier a(String var0) {
      if (var0 == null) {
         return null;
      } else {
         HubD.I_a var1 = f_e.get(var0);
         if (var0.startsWith("local:")) {
            return var1 == null ? null : var1.f_a;
         } else if (var1 == null || var1.f_b && System.currentTimeMillis() - var1.f_c > 30000L) {
            HubD.I_a var2 = var1 == null ? new HubD.I_a() : var1;
            var2.f_b = false;
            f_e.put(var0, var2);
            b();
            HubA.m(var0).thenApplyAsync(HubD::a, HubA.f_d).whenComplete((var2x, var3) -> Minecraft.getInstance().execute(() -> {
               if (var3 == null && var2x != null) {
                  a(var0, var2, var2x);
               } else {
                  var2.f_b = true;
                  var2.f_c = System.currentTimeMillis();
               }
            }));
            return null;
         } else {
            return var1.f_a;
         }
      }
   }

   public static long b(String var0) {
      HubD.I_a var1 = var0 == null ? null : f_e.get(var0);
      return var1 != null && var1.f_a != null ? var1.f_d : 0L;
   }

   public static boolean a(String var0, byte[] var1) {
      int[] var2 = a(var1);
      if (var2 == null) {
         return false;
      }

      Minecraft.getInstance().execute(() -> {
         HubD.I_a var2x = f_e.get(var0);
         if (var2x == null) {
            var2x = new HubD.I_a();
            f_e.put(var0, var2x);
         }

         a(var0, var2x, var2);
      });
      return true;
   }

   public static void c(String var0) {
      HubD.I_a var1 = f_e.remove(var0);
      if (var1 != null && var1.f_a != null) {
         Minecraft.getInstance().getTextureManager().release(var1.f_a);
      }
   }

   public static void a() {
      Iterator var0 = f_e.entrySet().iterator();

      while (var0.hasNext()) {
         Entry var1 = (Entry)var0.next();
         if (!((String)var1.getKey()).startsWith("local:")) {
            if (((HubD.I_a)var1.getValue()).f_a != null) {
               Minecraft.getInstance().getTextureManager().release(((HubD.I_a)var1.getValue()).f_a);
            }

            var0.remove();
         }
      }
   }

   private static void b() {
      Iterator var0 = f_e.entrySet().iterator();

      while (f_e.size() > 40 && var0.hasNext()) {
         Entry var1 = (Entry)var0.next();
         if (!((String)var1.getKey()).startsWith("local:")) {
            HubD.I_a var2 = (HubD.I_a)var1.getValue();
            if (var2.f_a != null) {
               Minecraft.getInstance().getTextureManager().release(var2.f_a);
            }

            var0.remove();
         }
      }
   }

   static int[] a(byte[] var0) {
      try {
         BufferedImage var1 = ImageIO.read(new ByteArrayInputStream(var0));
         if (var1 != null && var1.getWidth() >= 2 && var1.getHeight() >= 2) {
            int var2 = var1.getWidth();
            int var3 = var1.getHeight();
            int var4 = var2;
            int var5 = var2 * 160 / 320;
            if (var5 > var3) {
               var5 = var3;
               var4 = var3 * 320 / 160;
            }

            int var6 = (var2 - var4) / 2;
            int var7 = (var3 - var5) / 2;
            BufferedImage var8 = var1.getSubimage(var6, var7, var4, var5);
            if (var4 > 640) {
               BufferedImage var9 = new BufferedImage(640, 320, 2);
               Graphics2D var10 = var9.createGraphics();
               var10.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
               var10.drawImage(var8, 0, 0, 640, 320, null);
               var10.dispose();
               var8 = var9;
            }

            BufferedImage var18 = new BufferedImage(320, 160, 2);
            Graphics2D var19 = var18.createGraphics();
            var19.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            var19.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            var19.drawImage(var8, 0, 0, 320, 160, null);
            var19.dispose();
            int[] var11 = var18.getRGB(0, 0, 320, 160, null, 0, 320);

            for (int var12 = 0; var12 < 160; var12++) {
               for (int var13 = 0; var13 < 320; var13++) {
                  float var14 = a(var13, var12);
                  if (var14 < 1.0F) {
                     int var15 = var12 * 320 + var13;
                     int var16 = Math.round((var11[var15] >>> 24) * var14);
                     var11[var15] = var16 << 24 | var11[var15] & 16777215;
                  }
               }
            }

            return var11;
         } else {
            return null;
         }
      } catch (Exception | OutOfMemoryError var17) {
         return null;
      }
   }

   private static float a(int var0, int var1) {
      float var2 = 14.0F;
      float var3 = var0 + 0.5F;
      float var4 = var1 + 0.5F;
      float var5 = var3 < var2 ? var2 : (var3 > 320.0F - var2 ? 320.0F - var2 : var3);
      float var6 = var4 < var2 ? var2 : (var4 > 160.0F - var2 ? 160.0F - var2 : var4);
      float var7 = (float)Math.hypot(var3 - var5, var4 - var6);
      return Math.max(0.0F, Math.min(1.0F, var2 - var7 + 0.5F));
   }

   private static void a(String var0, HubD.I_a var1, int[] var2) {
      NativeImage var3 = new NativeImage(320, 160, false);

      for (int var4 = 0; var4 < 160; var4++) {
         for (int var5 = 0; var5 < 320; var5++) {
            var3.setPixel(var5, var4, var2[var4 * 320 + var5]);
         }
      }

      Identifier var7 = Identifier.fromNamespaceAndPath("duelsenjoyer", "hub/img_" + ++f_f);

      try {
         Minecraft.getInstance().getTextureManager().register(var7, new HubD.I_b(var3));
      } catch (Throwable var6) {
         var3.close();
         var1.f_b = true;
         var1.f_c = System.currentTimeMillis();
         return;
      }

      if (var1.f_a != null) {
         Minecraft.getInstance().getTextureManager().release(var1.f_a);
      }

      var1.f_a = var7;
      var1.f_d = System.currentTimeMillis();
      if (f_e.get(var0) != var1) {
         Minecraft.getInstance().getTextureManager().release(var7);
         var1.f_a = null;
      }
   }

   private static final class I_a {
      Identifier f_a;
      boolean f_b;
      long f_c;
      long f_d;
   }

   private static final class I_b extends DynamicTexture {
      I_b(NativeImage var1) {
         super(() -> "duelsenjoyer hub image", var1);

         try {
            this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
         } catch (Throwable var3) {
         }
      }
   }
}
