package com.duelsenjoyer.client.util.streamproof;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.event.RenderHudEvent;
import com.duelsenjoyer.client.module.utility.StreamProof;
import com.duelsenjoyer.client.util.ChatUtil;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.backend.opengl.GlTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;
import org.joml.Vector4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StreamProofB {
   private static final Logger f_a = LoggerFactory.getLogger("duelsenjoyer/stream-proof");
   private static final Minecraft f_b = Minecraft.getInstance();
   private static StreamProofA f_c;
   private static String f_d;
   private static boolean f_e;
   private static boolean f_f;
   private static Screen f_g;
   private static int f_h;
   private static int f_i;
   private static float f_j;
   private static boolean f_k;
   private static TextureTarget f_l;
   private static GuiGraphicsExtractor f_m;

   private StreamProofB() {
   }

   public static void a() {
      f_g = null;
      GuiGraphicsExtractor var0 = f_m;
      f_m = null;
      f_f = false;
      if (StreamProof.a()) {
         if (Util.getPlatform() == OS.WINDOWS) {
            Window var1 = f_b.getWindow();
            if (var1.isExclusiveFullscreen()) {
               e();
               if (!f_e) {
                  f_e = true;
                  ChatUtil.b("Stream Proof", "Paused in fullscreen: use windowed or borderless mode.");
               }
            } else {
               f_e = false;
               if (var1.isIconified() || var1.getWidth() <= 0 || var1.getHeight() <= 0) {
                  e();
               } else {
                  label33:
                  if (f_c != null) {
                     f_f = true;
                     f_m = var0;
                  } else if (f_d == null) {
                     try {
                        f_c = StreamProofA.a(var1.handle());
                        f_a.info("capture-excluded overlay window created");
                        break label33;
                     } catch (Throwable var3) {
                        f_d = String.valueOf(var3.getMessage());
                        f_a.warn("Stream Proof overlay unavailable: {}", f_d, var3);
                        ChatUtil.b("Stream Proof", "Not available here: " + f_d);
                     }
                  }
               }
            }
         }
      } else {
         if (f_c != null || f_l != null) {
            d();
         }

         f_d = null;
         f_e = false;
      }
   }

   public static boolean a(Screen var0, int var1, int var2, float var3) {
      if (f_f && var0 != null && var0.getClass().getName().startsWith("com.duelsenjoyer.client.")) {
         f_g = var0;
         f_h = var1;
         f_i = var2;
         f_j = var3;
         return true;
      } else {
         return false;
      }
   }

   public static boolean b() {
      return f_f && StreamProof.b();
   }

   public static void a(GuiRenderer var0, GuiRenderState var1) {
      if (f_f) {
         f_m = null;
         boolean var2 = StreamProof.b() && f_b.level != null && !f_b.gui.hud.isHidden();
         if (f_g == null && !var2) {
            e();
         } else {
            Window var3 = f_b.getWindow();
            int var4 = var3.getWidth();
            int var5 = var3.getHeight();
            if (f_l == null) {
               f_l = new TextureTarget("duelsenjoyer stream proof", var4, var5, GpuFormat.RGBA8_UNORM, GpuFormat.D32_FLOAT);
            } else if (f_l.width != var4 || f_l.height != var5) {
               f_l.resize(var4, var5);
            }

            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(f_l.getColorTexture(), new Vector4f(0.0F), f_l.getDepthTexture(), 0.0);
            Screen var6 = f_g;
            f_g = null;
            GuiGraphicsExtractor var7 = new GuiGraphicsExtractor(f_b, var1, var6 != null ? f_h : -1, var6 != null ? f_i : -1);
            if (var2) {
               EventBus.post(new RenderHudEvent(var7, f_b.getDeltaTracker().getGameTimeDeltaPartialTick(false)));
            }

            if (var6 != null) {
               var6.extractRenderStateWithTooltipAndSubtitles(var7, f_h, f_i, f_j);
               f_m = var7;
            }

            f_k = true;

            try {
               var0.render();
            } finally {
               f_k = false;
            }

            try {
               if (!(f_l.getColorTexture() instanceof GlTexture var8)) {
                  throw new IllegalStateException("unsupported render backend");
               }

               f_c.a(var8.glId());
            } catch (Throwable var12) {
               f_d = String.valueOf(var12.getMessage());
               f_a.warn("Stream Proof overlay failed: {}", f_d, var12);
               ChatUtil.b("Stream Proof", "Overlay failed: " + f_d);
               f();
            }
         }
      }
   }

   public static RenderTarget a(RenderTarget var0) {
      return (RenderTarget)(f_k && f_l != null ? f_l : var0);
   }

   public static boolean c() {
      return f_k;
   }

   public static GuiGraphicsExtractor a(GuiGraphicsExtractor var0) {
      return f_m != null ? f_m : var0;
   }

   private static void e() {
      if (f_c != null) {
         f_c.a();
      }
   }

   private static void f() {
      if (f_c != null) {
         try {
            f_c.b();
         } catch (Throwable var1) {
            f_a.warn("Stream Proof overlay cleanup failed", var1);
         }

         f_c = null;
      }
   }

   public static void d() {
      f_f = false;
      f_g = null;
      f_m = null;
      f();
      if (f_l != null) {
         f_l.destroyBuffers();
         f_l = null;
      }
   }
}
