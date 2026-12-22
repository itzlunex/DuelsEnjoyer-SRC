package com.duelsenjoyer.client.util;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.mojang.renderpearl.api.commands.RenderPass;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class ImmediateRenderUtil {
   private static StagedVertexBuffer f_a;
   private static Draw f_b;
   private static RenderType f_c;
   private static boolean f_d;

   private ImmediateRenderUtil() {
   }

   private static StagedVertexBuffer d() {
      if (f_a == null) {
         f_a = new StagedVertexBuffer(() -> "duelsenjoyer immediate", 786432);
      }

      return f_a;
   }

   public static VertexConsumer a(RenderType var0) {
      if (f_b != null) {
         a();
      }

      StagedVertexBuffer var1 = d();
      VertexSorting var2 = var0.sortOnUpload() ? RenderSystem.getProjectionType().vertexSorting() : null;
      f_c = var0;
      f_b = var1.appendDraw(var0.format(), var0.primitiveTopology(), var2);
      f_d = true;
      return var1.getVertexBuilder(f_b);
   }

   public static void a() {
      Draw var0 = f_b;
      RenderType var1 = f_c;
      f_b = null;
      f_c = null;
      if (var0 != null && var1 != null) {
         StagedVertexBuffer var2 = d();

         try {
            var2.upload();
            ExecuteInfo var3 = var2.getExecuteInfo(var0);
            if (var3 != null) {
               RenderTarget var4 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               RenderPass var5 = RenderSystem.getDevice()
                  .createCommandEncoder()
                  .createRenderPass(
                     () -> "duelsenjoyer immediate",
                     var4.getColorTextureView(),
                     Optional.empty(),
                     var4.hasDepth() ? var4.getDepthTextureView() : null,
                     OptionalDouble.empty()
                  );

               try {
                  var1.prepare().drawFromBuffer(var3, var5);
               } catch (Throwable var13) {
                  if (var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var12) {
                        var13.addSuppressed(var12);
                     }
                  }

                  throw var13;
               }

               if (var5 != null) {
                  var5.close();
               }
            }
         } finally {
            var2.endDraw();
         }
      }
   }

   public static void b() {
      if (f_b != null) {
         f_b = null;
         f_c = null;
         d().endDraw();
      }
   }

   public static void c() {
      if (f_a != null && f_d) {
         b();
         f_a.endFrame();
         f_d = false;
      }
   }
}
