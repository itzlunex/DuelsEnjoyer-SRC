package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.IntStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;

final class SkyTextureGenerator {
   static final float f_a = -20.0F;
   static final int f_b = 2048;
   static final int f_c = 512;
   static final int f_d = 4096;
   static final int f_e = 1024;
   static final int f_f = 3072;
   static final int f_g = 768;
   private static final int f_h = 5;
   private static final ExecutorService f_i = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer-Sky");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final ForkJoinPool f_j = new ForkJoinPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2), var0 -> {
      ForkJoinWorkerThread var1 = ForkJoinPool.defaultForkJoinWorkerThreadFactory.newThread(var0);
      var1.setName("DuelsEnjoyer-Sky-Worker");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   }, null, false);
   private static final float f_k = 1.0F;
   private static SkyTextureGenerator.I_a f_l;
   private static SkyTextureGenerator.I_a f_m;
   private static long f_n;
   private static volatile com.duelsenjoyer.client.theme.ThemePreset f_o;
   private static volatile com.duelsenjoyer.client.theme.ThemePreset f_p;
   private static volatile long f_q;
   private static volatile com.duelsenjoyer.client.theme.ThemePreset f_r;
   private static volatile Object[] f_s;
   private static volatile Object[] f_t;
   private static SkyTextureGenerator.I_a f_u;
   private static Object[] f_v;
   private static int f_w;

   static float a(float var0) {
      return SkyColorMath.a(var0);
   }

   static float b(float var0) {
      return SkyColorMath.b(var0);
   }

   private SkyTextureGenerator() {
   }

   static SkyTextureGenerator.I_a a(com.duelsenjoyer.client.theme.ThemePreset var0) {
      f_r = var0;
      if (f_u != null) {
         d();
      } else {
         Object[] var1 = f_s;
         if (var1 != null) {
            f_s = null;
            f_u = new SkyTextureGenerator.I_a((com.duelsenjoyer.client.theme.ThemePreset)var1[0]);
            f_v = var1;
            f_w = 0;
            d();
         }
      }

      Object[] var3 = f_t;
      if (var3 != null && f_u == null) {
         f_t = null;
         com.duelsenjoyer.client.theme.ThemePreset var2 = (com.duelsenjoyer.client.theme.ThemePreset)var3[0];
         if (f_l != null && f_l.f_a == var2 && f_l.f_f == null) {
            f_l.f_f = com.duelsenjoyer.client.util.FxTextureRenderer.a("sky/" + b(var2) + "/clouds2", (NativeImage[])var3[1], true);
            f_l.f_g = System.currentTimeMillis();
         } else {
            com.duelsenjoyer.client.util.FxTextureRenderer.a((NativeImage[])var3[1]);
         }
      }

      if ((f_l == null || f_l.f_a != var0) && f_o == null && f_u == null && (f_p != var0 || System.currentTimeMillis() - f_q > 30000L)) {
         f_o = var0;
         f_i.execute(() -> c(var0));
      }

      return f_l;
   }

   private static String b(com.duelsenjoyer.client.theme.ThemePreset var0) {
      return var0.name().toLowerCase(Locale.ROOT);
   }

   private static void d() {
      SkyTextureGenerator.I_a var0 = f_u;
      Object[] var1 = f_v;
      String var2 = "sky/" + b(var0.f_a) + "/";
      switch (f_w++) {
         case 0:
            var0.f_c = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2 + "bg", (NativeImage[])var1[1], true);
            break;
         case 1:
            var0.f_d = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2 + "clouds", (NativeImage[])var1[2], true);
            break;
         default:
            var0.f_e = com.duelsenjoyer.client.util.FxTextureRenderer.a(var2 + "high", (NativeImage[])var1[3], true);
            f_u = null;
            f_v = null;
            SkyTextureGenerator.I_a var3 = f_m;
            f_m = f_l;
            f_l = var0;
            a(var3);
            f_n = System.currentTimeMillis();
            f_o = null;
      }
   }

   static SkyTextureGenerator.I_a a() {
      if (f_m == null) {
         return null;
      } else if (b() >= 1.0F) {
         SkyTextureGenerator.I_a var0 = f_m;
         f_m = null;
         a(var0);
         return null;
      } else {
         return f_m;
      }
   }

   static float b() {
      return Math.min(1.0F, (float)(System.currentTimeMillis() - f_n) / 1800.0F);
   }

   private static void a(SkyTextureGenerator.I_a var0) {
      if (var0 != null && var0 != f_l && var0 != f_m) {
         TextureManager var1 = Minecraft.getInstance().getTextureManager();

         for (Identifier var5 : new Identifier[]{var0.f_c, var0.f_d, var0.f_e, var0.f_f}) {
            if (var5 != null && !a(f_l, var5) && !a(f_m, var5) && !a(f_u, var5)) {
               var1.release(var5);
            }
         }
      }
   }

   static void c() {
      Object[] var0 = f_s;
      if (var0 != null) {
         f_s = null;
         f_o = null;
         a(var0, 1);
      }

      if (f_u != null) {
         SkyTextureGenerator.I_a var1 = f_u;
         Object[] var2 = f_v;
         int var3 = f_w;
         f_u = null;
         f_v = null;
         f_o = null;
         a(var2, 1 + var3);
         TextureManager var4 = Minecraft.getInstance().getTextureManager();

         for (Identifier var8 : new Identifier[]{var1.f_c, var1.f_d}) {
            if (var8 != null && !a(f_l, var8) && !a(f_m, var8)) {
               var4.release(var8);
            }
         }
      }

      Object[] var9 = f_t;
      if (var9 != null) {
         f_t = null;
         com.duelsenjoyer.client.util.FxTextureRenderer.a((NativeImage[])var9[1]);
      }

      f_r = null;
      if (f_l != null || f_m != null) {
         SkyTextureGenerator.I_a var10 = f_l;
         SkyTextureGenerator.I_a var11 = f_m;
         f_l = null;
         f_m = null;
         a(var10);
         a(var11);
      }
   }

   private static void a(Object[] var0, int var1) {
      for (int var2 = var1; var2 < var0.length; var2++) {
         if (var0[var2] instanceof NativeImage[] var3) {
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var3);
         }
      }
   }

   private static boolean a(SkyTextureGenerator.I_a var0, Identifier var1) {
      return var0 != null && (var1.equals(var0.f_c) || var1.equals(var0.f_d) || var1.equals(var0.f_e) || var1.equals(var0.f_f));
   }

   private static void c(com.duelsenjoyer.client.theme.ThemePreset var0) {
      SkyColorMath.I_a var1;
      try {
         var1 = SkyColorMath.I_a.a(var0);
         int[] var2 = new int[1048576];
         int[] var3 = new int[4194304];
         int[] var4 = new int[2359296];
         f_j.submit(() -> {
            IntStream.range(0, 512).parallel().forEach(var2xx -> SkyColorMath.a(var1, var2, 2048, 512, var2xx));
            IntStream.range(0, 1024).parallel().forEach(var2xx -> SkyColorMath.a(var1, var3, 4096, 1024, var2xx, 0.0F));
            IntStream.range(0, 768).parallel().forEach(var2xx -> SkyColorMath.b(var1, var4, 3072, 768, var2xx));
         }).get();
         f_s = new Object[]{
            var0,
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var2, 2048, 512, 5),
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var3, 4096, 1024, 5),
            com.duelsenjoyer.client.util.FxTextureRenderer.a(var4, 3072, 768, 5)
         };
      } catch (Throwable var6) {
         com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyTextures.build", var6);
         f_q = System.currentTimeMillis();
         f_p = var0;
         f_o = null;
         return;
      }

      if (!(var1.f_K <= 0.0F)) {
         try {
            int[] var7 = new int[4194304];
            AtomicBoolean var8 = new AtomicBoolean();
            f_j.submit(() -> IntStream.range(0, 1024).parallel().forEach(var4x -> {
               com.duelsenjoyer.client.theme.ThemePreset var5x = f_r;
               if (var5x != null && var5x != var0) {
                  var8.set(true);
               }

               if (!var8.get()) {
                  SkyColorMath.a(var1, var7, 4096, 1024, var4x, 1.0F);
               }
            })).get();
            if (!var8.get() && f_r == var0) {
               f_t = new Object[]{var0, com.duelsenjoyer.client.util.FxTextureRenderer.a(var7, 4096, 1024, 5)};
            }
         } catch (Throwable var5) {
            com.duelsenjoyer.client.util.ErrorLogUtil.a("SkyTextures.build2", var5);
         }
      }
   }

   static final class I_a {
      final com.duelsenjoyer.client.theme.ThemePreset f_a;
      final SkyColorMath.I_a f_b;
      Identifier f_c;
      Identifier f_d;
      Identifier f_e;
      Identifier f_f;
      long f_g;

      I_a(com.duelsenjoyer.client.theme.ThemePreset var1) {
         this.f_a = var1;
         this.f_b = SkyColorMath.I_a.a(var1);
      }
   }
}
