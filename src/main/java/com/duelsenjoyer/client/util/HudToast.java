package com.duelsenjoyer.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix3x2fStack;

public final class HudToast {
   private static final Minecraft f_a = Minecraft.getInstance();
   private static final float f_b = 0.55F;
   private static final float f_c = 2.0F;
   private static final float f_d = 0.5F;
   private static final float f_e = 3.05F;
   private static final int f_f = 6;
   private static final int f_g = 34;
   private static final int f_h = -15043;
   private static final ConcurrentLinkedQueue<HudToast.I_a> f_i = new ConcurrentLinkedQueue<>();
   private static final ArrayDeque<HudToast.I_a> f_j = new ArrayDeque<>();
   private static final AtomicLong f_k = new AtomicLong(-7046029254386353131L);
   private static final Style f_l = Style.EMPTY.withBold(true);
   private static final String[] f_m = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
   private static HudToast.I_a f_n;
   private static long f_o;
   private static final float f_p = 1.6F;
   private static final int f_q = 3;
   private static final ConcurrentLinkedQueue<HudToast.I_c> f_r = new ConcurrentLinkedQueue<>();
   private static final List<HudToast.I_c> f_s = new ArrayList<>();
   private static float f_t;
   private static float f_u = -1.0F;
   private static final String[] f_v = new String[]{"##.....", "######.", "#######", "######.", "#......", "#......", "##....."};
   private static final String[] f_w = new String[]{"..###..", ".#...#.", "#..#..#", "#.###.#", "#..#..#", ".#...#.", "..###.."};
   private static final String[] f_x = new String[]{"...#...", "..###..", "#######", ".#####.", "..###..", ".##.##.", ".#...#."};
   private static QuadBatchRenderer f_y;

   private HudToast() {
   }

   public static void a(String var0, String var1) {
      a(var0, var1, null, true);
   }

   public static void a(String var0, String var1, boolean var2) {
      a(var0, var1, null, var2);
   }

   public static void a(String var0, String var1, ItemStack var2) {
      a(var0, var1, var2, true);
   }

   public static void a(String var0, String var1, ItemStack var2, boolean var3) {
      a(var0, var1, var2, var3, false, 0.0, 0.0);
   }

   public static void a(String var0, String var1, ItemStack var2, boolean var3, double var4, double var6) {
      a(var0, var1, var2, var3, true, var4, var6);
   }

   private static void a(String var0, String var1, ItemStack var2, boolean var3, boolean var4, double var5, double var7) {
      if (var0 != null && !var0.isEmpty()) {
         String var9 = var0.toUpperCase(Locale.ROOT);
         HudToast.I_b var10 = var9.startsWith("BASE") ? HudToast.I_b.BASE : (var9.startsWith("PLAYER") ? HudToast.I_b.PLAYER : HudToast.I_b.OTHER);
         ItemStack var11 = var2 != null && !var2.isEmpty() ? var2.copy() : a(var10);
         f_i.add(new HudToast.I_a(var0, var1 == null ? "" : var1, var11, var3, f_k.addAndGet(7146057691288625177L), var10, var4, var5, var7));
      }
   }

   public static void a(String var0, ItemStack var1) {
      a(var0, var1, true);
   }

   public static void a(String var0, ItemStack var1, boolean var2) {
      if (var0 != null && !var0.isEmpty()) {
         HudToast.I_c var3 = new HudToast.I_c(var2 ? var0 : "\u0000" + var0, var1 != null && !var1.isEmpty() ? var1.copy() : null, f_k.addAndGet(7146057691288625177L));
         f_r.add(var3);
      }
   }

   private static ItemStack a(HudToast.I_b var0) {
      try {
         if (var0 == HudToast.I_b.PLAYER) {
            return new ItemStack(Items.PLAYER_HEAD);
         }

         if (var0 == HudToast.I_b.BASE) {
            return new ItemStack(Items.CHEST);
         }
      } catch (Throwable var2) {
      }

      return null;
   }

   public static boolean a() {
      return f_n != null || !f_j.isEmpty() || !f_i.isEmpty() || !f_s.isEmpty() || !f_r.isEmpty();
   }

   public static void a(GuiGraphicsExtractor var0) {
      if (!f_s.isEmpty() || !f_r.isEmpty()) {
         b(var0);
      }

      if (f_n != null || !f_j.isEmpty() || !f_i.isEmpty()) {
         HudToast.I_a var1;
         while ((var1 = f_i.poll()) != null) {
            HudToast.I_a var2 = var1;
            if (f_j.stream().noneMatch(var1x -> var1x.a.equals(var2.a) && var1x.b.equals(var2.b))) {
               f_j.add(var2);
            }

            while (f_j.size() > 6) {
               f_j.pollFirst();
            }
         }

         long var13 = System.nanoTime();
         if (f_n == null) {
            f_n = f_j.pollFirst();
            if (f_n == null) {
               return;
            }

            f_o = var13;
            if (f_n.d) {
               b(f_n.f);
            }
         }

         float var4 = (float)(var13 - f_o) / 1.0E9F;
         float var5 = f_j.isEmpty() ? 3.05F : 2.4499998F;
         if (var4 >= var5) {
            f_n = null;
         } else if (!f_a.gui.hud.isHidden()) {
            Matrix3x2fStack var6 = var0.pose();
            var6.pushMatrix();

            try {
               a(var0, f_n, var4, var5);
            } catch (Throwable var11) {
            } finally {
               c(var0);
               var6.popMatrix();
            }
         }
      }
   }

   private static void b(HudToast.I_b var0) {
      try {
         float var1 = var0 == HudToast.I_b.PLAYER ? 1.1F : (var0 == HudToast.I_b.BASE ? 1.35F : 1.25F);
         f_a.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.PLAYER_LEVELUP, var1, 0.5F));
         f_a.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_TOAST_IN, 1.0F, 0.9F));
      } catch (Throwable var2) {
      }
   }

   private static boolean b() {
      return com.duelsenjoyer.client.theme.ThemeManager.b() == com.duelsenjoyer.client.theme.ThemeManager.I_d.Reduced;
   }

   private static void a(GuiGraphicsExtractor var0, HudToast.I_a var1, float var2, float var3) {
      float var4 = f_a.getWindow().getGuiScale();
      int var5 = Math.round(var0.guiWidth() * var4);
      int var6 = Math.round(var0.guiHeight() * var4);
      float var7 = a((var2 - (var3 - 0.5F)) / 0.5F);
      float var8 = b(a(var2 / 0.18F)) * (1.0F - b(var7));
      if (!(var8 <= 0.01F)) {
         boolean var9 = b();
         int var10 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         int var11 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
         int var12;
         int var13;
         switch (var1.f) {
            case BASE:
               var12 = Render2DUtil.a(var10, -15043, 0.5F);
               var13 = Render2DUtil.a(var10, var11, 0.35F);
               break;
            case PLAYER:
               var12 = var11;
               var13 = var10;
               break;
            default:
               var12 = var10;
               var13 = var11;
         }

         String var14 = com.duelsenjoyer.client.Lang.a(var1.a);
         MutableComponent var15 = Component.literal(var14).setStyle(f_l);
         int var16 = f_a.font.width(var15);
         float var17 = var0.guiHeight();
         int var18 = Math.round(var4 * Math.max(1.5F, Math.min(3.5F, var17 * 0.05F / 8.0F)));
         var18 = Math.max(2, Math.min(var18, (int)(var5 * 0.86F / Math.max(1, var16 + 24))));
         int var19 = Math.max(1, Math.round(var18 * 0.55F));
         int var20 = Math.round(3.0F * var18 * b(var7));
         int var21 = var5 / 2;
         boolean var22 = var1.c != null;
         int var23 = 26 * var19;
         int var24 = Math.round(var6 * 0.11F) - var20;
         int var25 = var22 ? var24 + var23 + 3 * var18 : Math.round(var6 * 0.2F) - var20;
         int var26 = 8 * var18;
         int var27 = var25 + var26 + 2 * var18;
         int var28 = Math.max(1, Math.round(var18 * 0.5F));
         int var29 = var27 + var18 + 2 * var18;
         int var30 = var29 + 9 * var28;
         f_t = (var30 + 4 * var18) / var4;
         float var31 = 1.0F / var4;
         float var32 = (var25 - 2 * var18) * var31;
         float var33 = (var30 + 2 * var18) * var31;
         float var34 = (var16 * var18 * 0.5F + 40 * var18) * var31;
         float var35 = var21 * var31;
         int var36 = Render2DUtil.a(-16777216, 0.34F * var8);
         c(var0);
         Render2DUtil.b(var0, var35 - var34, var32, var35, var33, Render2DUtil.a(-16777216, 0.0F), var36);
         c(var0);
         Render2DUtil.b(var0, var35, var32, var35 + var34, var33, var36, Render2DUtil.a(-16777216, 0.0F));
         float var37 = a(var2 / 0.55F);
         int var38 = Math.round((1.0F - d(var37)) * -(var23 + 6 * var19));
         int var39 = var21 - var23 / 2;
         int var40 = var24 + var38;
         float var41 = 0.3025F;
         int var42 = var39 + var23 / 2;
         int var43 = var40 + var23 / 2;
         if (var22) {
            float var44 = var42 * var31;
            float var45 = var43 * var31;
            float var46 = b((var2 - var41) / 0.45F) * var8;
            if (var46 > 0.01F) {
               float var47 = var23 * var31 * 1.85F;
               float var48 = var9 ? 0.0F : var2 * 0.35F;
               byte var49 = 10;

               for (int var50 = 0; var50 < var49; var50++) {
                  double var51 = var48 + 6.283185307179586 * var50 / var49;
                  double var53 = 0.1;
                  int var55 = Render2DUtil.a(var50 % 2 == 0 ? var12 : var13, 0.11F * var46 * Math.min(1.5F, com.duelsenjoyer.client.theme.ThemeManager.e()));
                  a(
                     var0,
                     var44,
                     var45,
                     var44 + (float)Math.cos(var51 - var53) * var47,
                     var45 + (float)Math.sin(var51 - var53) * var47,
                     var44 + (float)Math.cos(var51 + var53) * var47,
                     var45 + (float)Math.sin(var51 + var53) * var47,
                     var55
                  );
               }
            }

            float var80 = 0.8F + 0.2F * (float)Math.sin(var2 * 3.0F);
            c(var0);
            Render2DUtil.b(var0, var44, var45, var23 * 0.95F * var31 * var80, Render2DUtil.a(var12, 0.28F * var8));
            float var84 = a((var2 - var41) / 0.5F);
            if (var84 > 0.0F && var84 < 1.0F) {
               c(var0);
               Render2DUtil.b(var0, var44, var45, var23 * var31 * (0.55F + 0.9F * c(var84)), 1.5F, Render2DUtil.a(var13, 0.4F * (1.0F - var84) * var8));
            }
         }

         Matrix3x2fStack var74 = var0.pose();
         var74.pushMatrix();
         var74.scale(var31, var31);
         float var75 = var8 * b((var2 - 0.15F) / 0.5F);
         if (var75 > 0.01F) {
            int var76 = Math.round(var34 * var4);
            int var81 = var21 - var76;
            int var85 = var21 + var76;
            int var87 = (var22 ? var24 : var25) - 8 * var19;
            int var89 = var30 + 6 * var18;
            a(
               var0,
               com.duelsenjoyer.client.theme.ThemeManager.i(),
               var1.e,
               var81,
               var87,
               var85,
               var89,
               var19,
               var21,
               var22 ? var43 : var25 + 4 * var18,
               var25 - 2 * var18,
               var30 + 2 * var18,
               var2,
               var75,
               var12,
               var13,
               var9
            );
         }

         if (var22) {
            a(var0, var42, var43, var23, var19, var12, var13, var2 - var41, var8);
            a(var0, var39, var40, var19, var12, var13, var8, var2 - var41);
            if (var37 > 0.25F && var7 < 0.9F) {
               float var77 = var2 > var41 ? 1.0F + 0.25F * (float)Math.exp(-(var2 - var41) * 9.0F) : 1.0F;
               float var82 = var2 > var41 + 0.4F ? var19 : var19 * var77;
               if (var7 > 0.0F) {
                  var82 = var19 * (1.0F - b(var7 / 0.9F));
               }

               var74.pushMatrix();
               var74.translate(var42, var43);
               var74.scale(var82, var82);
               a(var0, var1.c, -8, -8);
               var74.popMatrix();
            }

            a(var0, var1.e, var42, var43, var19, var12, var13, var2 - var41, var8);
         }

         int var78 = var21 - var16 * var18 / 2;
         var78 -= Math.floorMod(var78, var18);
         int var83 = Render2DUtil.a(var12, -16777216, 0.8F);
         int var86 = Render2DUtil.a(-1, Render2DUtil.a(var12, var13, 0.5F), 0.12F);
         int[] var88 = var14.codePoints().toArray();
         StringBuilder var90 = new StringBuilder();
         float var91 = 0.0F;

         for (int var52 = 0; var52 < var88.length; var52++) {
            String var94 = new String(Character.toChars(var88[var52]));
            int var54 = f_a.font.width(Component.literal(var90.toString()).setStyle(f_l));
            var90.append(var94);
            float var98 = var9 ? 0.12F : 0.12F + var52 * 0.035F;
            float var56 = a((var2 - var98) / (var9 ? 0.2F : 0.38F));
            if (var52 == var88.length - 1) {
               var91 = var56;
            }

            if (var52 == 0) {
               float var57 = var56;
               if (var57 > 0.0F) {
                  a(
                     var0,
                     c(var1.f),
                     var78 - 11 * var18,
                     var25 + Math.round((1.0F - d(var57)) * -6.0F) * var18,
                     var18,
                     var12,
                     var83,
                     var8 * b(var57 * 2.0F),
                     false
                  );
               }
            }

            if (!(var56 <= 0.0F) && !var94.isBlank()) {
               float var103 = var8 * b(a(var56 * 2.2F));
               int var58 = var9 ? 0 : Math.round((1.0F - d(var56)) * -7.0F);
               MutableComponent var59 = Component.literal(var94).setStyle(f_l);
               var74.pushMatrix();
               var74.translate(var78 + var54 * var18, var25 + var58 * var18);
               var74.scale(var18, var18);
               int var60 = var9 ? 0 : Math.round((1.0F - b(var56)) * 3.0F);
               if (var60 > 0) {
                  a(var0, f_a.font, var59, -var60, 0, Render2DUtil.a(var12, 0.8F * var103), false);
                  a(var0, f_a.font, var59, var60, 0, Render2DUtil.a(var13, 0.8F * var103), false);
               }

               a(var0, f_a.font, var59, 1, 1, Render2DUtil.a(var83, 0.95F * var103), false);
               float var61 = a(1.0F - Math.abs(var2 - (0.85F + var52 * 0.03F)) / 0.12F);
               int var62 = Render2DUtil.a(var86, Render2DUtil.a(var12, -1, 0.45F), 0.7F * var61);
               a(var0, f_a.font, var59, 0, 0, Render2DUtil.a(var62, var103), false);
               var74.popMatrix();
            }
         }

         if (var91 > 0.0F) {
            float var92 = a((float)Math.sin(var2 * 2.3F) * 3.0F - 2.0F);
            int var95 = Render2DUtil.a(var13, -1, 0.6F * var92);
            a(
               var0,
               f_x,
               var78 + var16 * var18 + 4 * var18,
               var25 + Math.round((1.0F - d(var91)) * -6.0F) * var18,
               var18,
               var95,
               Render2DUtil.a(var13, -16777216, 0.8F),
               var8 * b(var91 * 2.0F),
               false
            );
         }

         float var93 = c(a((var2 - 0.3F) / 0.55F));
         int var96 = var16 * var18 / 2 + 3 * var18;
         int var97 = Math.max(1, var96 / var18);
         int var99 = Math.round(var97 * var93);

         for (int var100 = 0; var100 < var99; var100++) {
            float var104 = (float)var100 / var97;
            float var107 = var104 < 0.62F ? 1.0F : (var104 < 0.78F ? 0.66F : (var104 < 0.9F ? 0.38F : 0.18F));
            boolean var110 = var100 == var99 - 1 && var93 < 0.999F;
            float var112 = var8 * var107;
            int var114 = var110 ? -1 : Render2DUtil.a(Render2DUtil.a(var12, -1, 0.2F), var12, var104);
            int var116 = var110 ? -1 : Render2DUtil.a(Render2DUtil.a(var13, -1, 0.2F), var13, var104);
            int var63 = var21 + var100 * var18;
            a(var0, var63, var27, var63 + var18, var27 + var18, Render2DUtil.a(var116, var112));
            a(var0, var21 - (var100 + 1) * var18, var27, var21 - var100 * var18, var27 + var18, Render2DUtil.a(var114, var112));
            a(var0, var63 + var19 / 2, var27 + var18, var63 + var18 + var19 / 2, var27 + var18 + Math.max(1, var18 / 3), Render2DUtil.a(-16777216, 0.35F * var112));
            a(
               var0,
               var21 - (var100 + 1) * var18 + var19 / 2,
               var27 + var18,
               var21 - var100 * var18 + var19 / 2,
               var27 + var18 + Math.max(1, var18 / 3),
               Render2DUtil.a(-16777216, 0.35F * var112)
            );
         }

         if (var93 >= 0.999F) {
            float var101 = (var2 - 0.85F) * 0.55F % 1.0F;
            int var105 = Math.round(var101 * var97 * 1.6F);
            if (var105 < var97) {
               float var108 = var8 * 0.55F * (1.0F - (float)var105 / var97);
               a(var0, var21 + var105 * var18, var27, var21 + (var105 + 1) * var18, var27 + var18, Render2DUtil.a(-1, var108));
               a(var0, var21 - (var105 + 1) * var18, var27, var21 - var105 * var18, var27 + var18, Render2DUtil.a(-1, var108));
            }
         }

         String var102 = var1.b.isEmpty() ? "" : com.duelsenjoyer.client.Lang.a(var1.b);
         float var106 = a((var2 - 0.5F) / 0.3F);
         float var109 = var8 * b(var106);
         if (!var102.isEmpty() && var109 > 0.01F) {
            MutableComponent var111 = Component.literal(var102);
            int var113 = f_a.font.width(var111);
            Float var115 = a(var1, var102);
            int var117 = var115 != null ? 12 : 0;
            int var118 = (var113 + var117) * var28;
            int var64 = var21 - var118 / 2;
            var64 -= Math.floorMod(var64, var28);
            int var65 = var29 + Math.round((1.0F - c(var106)) * 3.0F) * var28;
            int var66 = Render2DUtil.a(var13, -1, 0.6F);
            int var67 = Render2DUtil.a(var13, -16777216, 0.8F);
            if (var115 != null) {
               a(var0, var64 + 4 * var28, var65 + 4 * var28, var28, var115, Render2DUtil.a(Render2DUtil.a(var12, -1, 0.25F), var109), Render2DUtil.a(var67, 0.9F * var109));
            }

            int var68 = var102.codePointCount(0, var102.length());
            int var69 = var9 ? var68 : Math.min(var68, Math.max(0, (int)((var2 - 0.55F) * 48.0F)));
            String var70 = var102.substring(0, var102.offsetByCodePoints(0, var69));
            var74.pushMatrix();
            var74.translate(var64 + var117 * var28, var65);
            var74.scale(var28, var28);
            MutableComponent var71 = Component.literal(var70);
            a(var0, f_a.font, var71, 1, 1, Render2DUtil.a(var67, 0.9F * var109), false);
            a(var0, f_a.font, var71, 0, 0, Render2DUtil.a(var66, var109), false);
            if (var69 < var68 && ((int)(var2 * 8.0F) & 1) == 0) {
               int var72 = f_a.font.width(var71);
               a(var0, var72 + 1, 0, var72 + 6, 8, Render2DUtil.a(var12, var109));
            }

            var74.popMatrix();
         }

         var74.popMatrix();
      }
   }

   private static String[] c(HudToast.I_b var0) {
      return var0 == HudToast.I_b.BASE ? f_v : (var0 == HudToast.I_b.PLAYER ? f_w : f_x);
   }

   private static void a(GuiGraphicsExtractor var0, String[] var1, int var2, int var3, int var4, int var5, int var6, float var7, boolean var8) {
      if (!(var7 <= 0.01F)) {
         int var9 = Render2DUtil.a(var6, 0.9F * var7);

         for (int var10 = 0; var10 < 2; var10++) {
            for (int var11 = 0; var11 < var1.length; var11++) {
               String var12 = var1[var11];
               int var13 = var10 == 0 ? var9 : Render2DUtil.a(var11 < 2 ? Render2DUtil.a(var5, -1, 0.3F) : var5, var7);

               for (int var14 = 0; var14 < var12.length(); var14++) {
                  if (var12.charAt(var14) == '#') {
                     int var15 = var8 ? var12.length() - 1 - var14 : var14;
                     int var16 = var2 + var15 * var4 + (var10 == 0 ? var4 : 0);
                     int var17 = var3 + var11 * var4 + (var10 == 0 ? var4 : 0);
                     a(var0, var16, var17, var16 + var4, var17 + var4, var13);
                  }
               }
            }
         }
      }
   }

   private static Float a(HudToast.I_a var0, String var1) {
      if (f_a.player != null && f_a.gameRenderer != null) {
         double var2;
         double var4;
         if (var0.g) {
            var2 = var0.h - f_a.player.getX();
            var4 = var0.i - f_a.player.getZ();
            if (var2 * var2 + var4 * var4 < 1.0) {
               return null;
            }
         } else {
            int var6 = a(var1);
            if (var6 < 0) {
               var6 = a(var0.b);
            }

            if (var6 < 0) {
               return null;
            }

            double var7 = Math.toRadians(var6 * 45.0);
            var2 = Math.sin(var7);
            var4 = -Math.cos(var7);
         }

         float var9 = f_a.gameRenderer.mainCamera().yRot();
         double var10 = Math.toDegrees(Math.atan2(-var2, var4));
         return (float)Math.toRadians(var10 - var9) - 1.5707964F;
      } else {
         return null;
      }
   }

   private static int a(String var0) {
      int var1 = -1;

      for (String var5 : var0.split("[^\\p{L}]+")) {
         if (!var5.isEmpty() && var5.length() <= 3) {
            for (int var6 = 0; var6 < f_m.length; var6++) {
               if (var5.equals(f_m[var6]) || var5.equals(com.duelsenjoyer.client.Lang.a(f_m[var6]))) {
                  var1 = var6;
                  break;
               }
            }
         }
      }

      return var1;
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, float var4, int var5, int var6) {
      float var7 = (float)Math.cos(var4);
      float var8 = (float)Math.sin(var4);

      for (int var9 = 0; var9 < 2; var9++) {
         int var10 = var9 == 0 ? var6 : var5;
         int var11 = var9 == 0 ? var3 : 0;

         for (int var12 = -4; var12 <= 4; var12++) {
            for (int var13 = -4; var13 <= 4; var13++) {
               float var14 = var13 * var7 + var12 * var8;
               float var15 = -var13 * var8 + var12 * var7;
               boolean var16 = var14 >= -0.6F && var14 <= 3.9F && Math.abs(var15) <= (3.9F - var14) * 0.85F;
               boolean var17 = var14 >= -3.9F && var14 < -0.6F && Math.abs(var15) <= 0.75F;
               if (var16 || var17) {
                  int var18 = var1 + var13 * var3 + var11;
                  int var19 = var2 + var12 * var3 + var11;
                  a(var0, var18, var19, var18 + var3, var19 + var3, var10);
               }
            }
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      int var8 = Render2DUtil.a(Render2DUtil.a(var4, -16777216, 0.72F), 0.95F * var6);
      int var9 = Render2DUtil.a(Render2DUtil.a(var4, -1, 0.45F), var6);
      int var10 = Render2DUtil.a(var4, var6);
      int var11 = Render2DUtil.a(Render2DUtil.a(var5, -16777216, 0.25F), var6);
      int var12 = Render2DUtil.a(Render2DUtil.a(var5, -16777216, 0.82F), 0.92F * var6);
      a(var0, var1, var2, var3, 2, 0, 22, 1, var8);
      a(var0, var1, var2, var3, 2, 25, 22, 1, var8);
      a(var0, var1, var2, var3, 0, 2, 1, 22, var8);
      a(var0, var1, var2, var3, 25, 2, 1, 22, var8);
      a(var0, var1, var2, var3, 1, 1, 1, 1, var8);
      a(var0, var1, var2, var3, 24, 1, 1, 1, var8);
      a(var0, var1, var2, var3, 1, 24, 1, 1, var8);
      a(var0, var1, var2, var3, 24, 24, 1, 1, var8);
      a(var0, var1, var2, var3, 2, 1, 22, 2, var9);
      a(var0, var1, var2, var3, 1, 2, 2, 22, var9);
      a(var0, var1, var2, var3, 2, 23, 22, 2, var11);
      a(var0, var1, var2, var3, 23, 2, 2, 22, var11);
      a(var0, var1, var2, var3, 3, 3, 20, 1, var10);
      a(var0, var1, var2, var3, 3, 22, 20, 1, var10);
      a(var0, var1, var2, var3, 3, 4, 1, 18, var10);
      a(var0, var1, var2, var3, 22, 4, 1, 18, var10);
      a(var0, var1, var2, var3, 4, 4, 18, 18, var12);
      a(var0, var1, var2, var3, 4, 4, 18, 1, Render2DUtil.a(-16777216, 0.35F * var6));
      a(var0, var1, var2, var3, 4, 5, 1, 17, Render2DUtil.a(-16777216, 0.35F * var6));
      int var13 = Render2DUtil.a(-1, 0.85F * var6);
      a(var0, var1, var2, var3, 2, 2, 1, 1, var13);
      a(var0, var1, var2, var3, 23, 2, 1, 1, Render2DUtil.a(Render2DUtil.a(var5, -1, 0.5F), var6));
      float var14 = (var7 - 0.15F) / 0.6F;
      if (var14 > 0.0F && var14 < 1.0F) {
         int var15 = Math.round(-6.0F + var14 * 58.0F);
         int var16 = Render2DUtil.a(-1, 0.55F * var6 * (float)Math.sin(var14 * 3.141592653589793));

         for (int var17 = 0; var17 < 26; var17++) {
            int var18 = var15 - var17;
            if (var18 >= 1 && var18 <= 24 && (var17 <= 3 || var17 >= 22 || var18 <= 3 || var18 >= 22)) {
               a(var0, var1, var2, var3, var18, var17, 1, 1, var16);
               if (var18 + 1 <= 24) {
                  a(var0, var1, var2, var3, var18 + 1, var17, 1, 1, var16);
               }
            }
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (var8 >>> 24 != 0) {
         a(var0, var1 + var4 * var3, var2 + var5 * var3, var1 + (var4 + var6) * var3, var2 + (var5 + var7) * var3, var8);
      }
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8) {
      for (int var9 = 0; var9 < 2; var9++) {
         float var10 = a((var7 - var9 * 0.12F) / 0.55F);
         if (!(var10 <= 0.0F) && !(var10 >= 1.0F)) {
            float var11 = var3 * (0.6F + 1.5F * c(var10));
            int var12 = Render2DUtil.a(Render2DUtil.a(var9 == 0 ? var5 : var6, -1, 0.3F), 0.75F * (1.0F - var10) * (1.0F - var10) * var8);
            int var13 = Math.max(16, Math.min(360, (int)(6.283185307179586 * var11 / (var4 * 1.3F))));
            int var14 = -2147483648;
            int var15 = -2147483648;

            for (int var16 = 0; var16 < var13; var16++) {
               double var17 = 6.283185307179586 * var16 / var13;
               int var19 = Math.round((var1 + (float)Math.cos(var17) * var11) / var4) * var4;
               int var20 = Math.round((var2 + (float)Math.sin(var17) * var11) / var4) * var4;
               if (var19 != var14 || var20 != var15) {
                  var14 = var19;
                  var15 = var20;
                  a(var0, var19, var20, var19 + var4, var20 + var4, var12);
               }
            }
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, long var1, int var3, int var4, int var5, int var6, int var7, float var8, float var9) {
      if (!(var8 <= 0.0F) && !(var8 > 1.4F)) {
         long var10 = var1;
         float var12 = 260.0F * var5;

         for (int var13 = 0; var13 < 34; var13++) {
            var10 = var10 * 6364136223846793005L + 1442695040888963407L;
            float var14 = (float)(var10 >>> 40 & 65535L) / 65535.0F;
            float var15 = (float)(var10 >>> 24 & 65535L) / 65535.0F;
            float var16 = (float)(var10 >>> 8 & 65535L) / 65535.0F;
            float var17 = 0.65F + 0.6F * var16;
            if (!(var8 >= var17)) {
               double var18 = 6.283185307179586 * (var13 + var14 * 0.8) / 34.0;
               float var20 = (70.0F + 150.0F * var15) * var5;
               float var21 = (float)Math.cos(var18) * var20;
               float var22 = (float)Math.sin(var18) * var20 - 70.0F * var5;
               float var23 = var3 + var21 * var8;
               float var24 = var4 + var22 * var8 + 0.5F * var12 * var8 * var8;
               int var25 = var5 * (var16 > 0.7F ? 2 : 1);
               int var26 = Math.round(var23 / var5) * var5;
               int var27 = Math.round(var24 / var5) * var5;
               int var28 = var14 < 0.4F ? var6 : (var14 < 0.8F ? var7 : -1);
               float var29 = var9 * (1.0F - b(var8 / var17));
               a(
                  var0,
                  var26 + var5 / 2,
                  var27 + var5 / 2,
                  var26 + var25 + var5 / 2,
                  var27 + var25 + var5 / 2,
                  Render2DUtil.a(Render2DUtil.a(var28, -16777216, 0.75F), 0.6F * var29)
               );
               a(var0, var26, var27, var26 + var25, var27 + var25, Render2DUtil.a(var28, var29));
            }
         }
      }
   }

   private static void a(
      GuiGraphicsExtractor var0,
      com.duelsenjoyer.client.theme.ThemeManager.I_e var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      float var13,
      float var14,
      int var15,
      int var16,
      boolean var17
   ) {
      float var18 = var6 - var4;
      float var19 = var7 - var5;
      if (!(var18 <= 0.0F) && !(var19 <= 0.0F)) {
         int var20 = var17 ? 12 : 28;
         switch (var1) {
            case Snowfall:
               for (int var48 = 0; var48 < var20; var48++) {
                  float var65 = a(var2, var48, 1);
                  float var81 = a(var2, var48, 2);
                  float var97 = a(var2, var48, 3);
                  float var113 = a(var2, var48, 4);
                  float var132 = var5 + a(var65 * var19 + var13 * (10.0F + 14.0F * var97) * var8, var19);
                  float var151 = var4 + var81 * var18 + (float)Math.sin(var13 * (0.8F + var113) + var65 * 6.28F) * 3.0F * var8;
                  float var170 = a(var151, var132, var4, var5, var6, var7, var8) * var14;
                  if (var113 > 0.65F) {
                     b(var0, var151, var132, var8, Render2DUtil.a(-1379073, 0.7F * var170), Render2DUtil.a(-1, 0.95F * var170));
                  } else {
                     a(var0, var151, var132, var8, var8, Render2DUtil.a(-1, 0.75F * var170));
                  }
               }
               break;
            case Sakura:
               int[] var47 = new int[]{-415532, -274456, var15};

               for (int var64 = 0; var64 < var20; var64++) {
                  float var80 = a(var2, var64, 1);
                  float var96 = a(var2, var64, 2);
                  float var112 = a(var2, var64, 3);
                  float var131 = a(var2, var64, 4);
                  float var150 = var4 + a(var80 * var18 + var13 * (8.0F + 10.0F * var112) * var8, var18);
                  float var169 = var5
                     + a(var96 * var19 + var13 * (6.0F + 8.0F * var131) * var8, var19)
                     + (float)Math.sin(var13 * 2.0F + var80 * 9.0F) * 2.0F * var8;
                  float var185 = a(var150, var169, var4, var5, var6, var7, var8) * var14;
                  int var198 = Render2DUtil.a(var47[(int)(var131 * 2.99F)], 0.85F * var185);
                  boolean var205 = Math.sin(var13 * (3.0F + var112 * 2.0F) + var96 * 7.0F) > 0.0;
                  int var210 = a(var150, var8);
                  int var214 = a(var169, var8);
                  a(var0, var210, var214, var210 + (var205 ? 2 * var8 : var8), var214 + (var205 ? var8 : 2 * var8), var198);
                  a(var0, var210, var214, var210 + var8, var214 + var8, Render2DUtil.a(-1, 0.35F * var185));
               }
               break;
            case Autumn:
               int[] var46 = new int[]{-429290, -1096636, -278748, -4959479};

               for (int var63 = 0; var63 < var20 * 3 / 4; var63++) {
                  float var79 = a(var2, var63, 1);
                  float var95 = a(var2, var63, 2);
                  float var111 = a(var2, var63, 3);
                  float var130 = a(var2, var63, 4);
                  float var149 = var5 + a(var79 * var19 + var13 * (8.0F + 8.0F * var111) * var8, var19);
                  float var168 = var4 + a(var95 * var18 + var13 * 4.0F * var8, var18) + (float)Math.sin(var13 * (1.2F + var130) + var79 * 6.0F) * 4.0F * var8;
                  float var184 = a(var168, var149, var4, var5, var6, var7, var8) * var14;
                  int var197 = Render2DUtil.a(var46[(int)(var130 * 3.99F)], 0.9F * var184);
                  int var204 = a(var168, var8);
                  int var209 = a(var149, var8);
                  boolean var213 = Math.sin(var13 * (2.0F + var111 * 2.0F) + var95 * 5.0F) > 0.0;
                  a(var0, var204, var209, var204 + 2 * var8, var209 + 2 * var8, var197);
                  int var217 = var213 ? var204 + 2 * var8 : var204 - var8;
                  a(
                     var0,
                     var217,
                     var209 + 2 * var8,
                     var217 + var8,
                     var209 + 3 * var8,
                     Render2DUtil.a(Render2DUtil.a(var46[(int)(var130 * 3.99F)], -16777216, 0.4F), 0.9F * var184)
                  );
                  a(var0, var213 ? var204 : var204 + var8, var209, (var213 ? var204 : var204 + var8) + var8, var209 + var8, Render2DUtil.a(-1, 0.25F * var184));
               }
               break;
            case Haunted:
               int[] var45 = new int[]{-429290, -148876, -4160260};

               for (int var62 = 0; var62 < var20; var62++) {
                  float var78 = a(var2, var62, 1);
                  float var94 = a(var2, var62, 2);
                  float var110 = a(var2, var62, 3);
                  float var129 = a(var2, var62, 4);
                  float var148 = var7 - a(var78 * var19 + var13 * (10.0F + 16.0F * var110) * var8, var19);
                  float var167 = var4 + var94 * var18 + (float)Math.sin(var13 * 1.7F + var129 * 6.0F) * 2.0F * var8;
                  float var183 = 0.45F + 0.55F * (0.5F + 0.5F * (float)Math.sin(var13 * 12.0F + var78 * 30.0F));
                  float var196 = a(var167, var148, var4, var5, var6, var7, var8) * var14 * var183;
                  int var203 = var45[(int)(var129 * 2.99F)];
                  if (var129 > 0.85F) {
                     b(var0, var167, var148, var8, Render2DUtil.a(var203, 0.55F * var196), Render2DUtil.a(-3646, 0.9F * var196));
                  } else {
                     a(var0, var167, var148, var8, var8, Render2DUtil.a(var203, 0.9F * var196));
                  }
               }
               break;
            case Fireworks:
               int[] var44 = new int[]{var15, var16, -340971, -757066, -10443270, -1};

               for (int var60 = 0; var60 < var20; var60++) {
                  float var76 = a(var2, var60, 1);
                  float var92 = a(var2, var60, 2);
                  float var108 = a(var2, var60, 3);
                  float var127 = a(var2, var60, 4);
                  float var146 = var5 + a(var76 * var19 + var13 * (12.0F + 10.0F * var108) * var8, var19);
                  float var165 = var4 + var92 * var18 + (float)Math.sin(var13 * 2.2F + var127 * 7.0F) * 2.0F * var8;
                  float var181 = a(var165, var146, var4, var5, var6, var7, var8) * var14;
                  int var194 = Render2DUtil.a(var44[(int)(var127 * 5.99F)], 0.9F * var181);
                  double var201 = Math.sin(var13 * 6.0F + var76 * 20.0F);
                  int var211 = a(var165, var8);
                  int var215 = a(var146, var8);
                  a(var0, var211, var215, var211 + (var201 > 0.3 ? 2 * var8 : var8), var215 + (var201 < -0.3 ? 2 * var8 : var8), var194);
               }

               int var61 = var17 ? 1 : 3;

               for (int var77 = 0; var77 < var61; var77++) {
                  float var93 = 1.4F;
                  float var109 = var13 + var77 * 0.47F;
                  int var128 = (int)Math.floor(var109 / var93);
                  float var147 = var109 / var93 - var128;
                  float var166 = var4 + var18 * (0.1F + 0.8F * a(var2, var128 * 7 + var77, 11));
                  float var182 = var5 + var19 * (0.1F + 0.5F * a(var2, var128 * 7 + var77, 12));
                  int var195 = var44[Math.floorMod(var128 + var77, var44.length)];
                  float var202 = (float)Math.pow(1.0F - var147, 1.5) * var14;
                  float var208 = c(var147) * 9.0F * var8;

                  for (int var212 = 0; var212 < 10; var212++) {
                     double var216 = 6.283185307179586 * var212 / 10.0;
                     a(
                        var0,
                        var166 + (float)Math.cos(var216) * var208,
                        var182 + (float)Math.sin(var216) * var208 + var147 * var147 * 3.0F * var8,
                        var8,
                        var8,
                        Render2DUtil.a(var195, var202)
                     );
                  }
               }
               break;
            case DeepSea:
               int var43 = Render2DUtil.a(var15, -1, 0.45F);

               for (int var59 = 0; var59 < var20; var59++) {
                  float var75 = a(var2, var59, 1);
                  float var91 = a(var2, var59, 2);
                  float var107 = a(var2, var59, 3);
                  float var126 = a(var2, var59, 4);
                  float var145 = var7 - a(var75 * var19 + var13 * (9.0F + 12.0F * var107) * var8, var19);
                  float var164 = var4 + var91 * var18 + (float)Math.sin(var13 * (2.0F + var126) + var75 * 8.0F) * 2.0F * var8;
                  float var180 = a(var164, var145, var4, var5, var6, var7, var8) * var14;
                  int var193 = a(var164, var8);
                  int var200 = a(var145, var8);
                  if (var126 > 0.6F) {
                     int var207 = Render2DUtil.a(var43, 0.6F * var180);
                     a(var0, var193 + var8, var200, var193 + 2 * var8, var200 + var8, var207);
                     a(var0, var193, var200 + var8, var193 + var8, var200 + 2 * var8, var207);
                     a(var0, var193 + 2 * var8, var200 + var8, var193 + 3 * var8, var200 + 2 * var8, var207);
                     a(var0, var193 + var8, var200 + 2 * var8, var193 + 2 * var8, var200 + 3 * var8, var207);
                     a(var0, var193, var200, var193 + var8, var200 + var8, Render2DUtil.a(-1, 0.3F * var180));
                  } else {
                     a(var0, var193, var200, var193 + var8, var200 + var8, Render2DUtil.a(var43, 0.55F * var180));
                  }
               }
               break;
            case Summer:
               for (int var42 = 0; var42 < var20 / 2 + 4; var42++) {
                  float var58 = a(var2, var42, 1);
                  float var74 = a(var2, var42, 2);
                  float var90 = a(var2, var42, 3);
                  float var106 = a(var2, var42, 4);
                  float var125 = var4 + var58 * var18 + (float)Math.sin(var13 * (0.5F + var90 * 0.5F) + var74 * 6.0F) * 6.0F * var8;
                  float var144 = var5 + var74 * var19 + (float)Math.cos(var13 * (0.6F + var106 * 0.4F) + var58 * 6.0F) * 4.0F * var8;
                  float var162 = Math.max(0.0F, (float)Math.sin(var13 * (1.5F + var90) + var106 * 20.0F));
                  var162 *= var162;
                  float var179 = a(var125, var144, var4, var5, var6, var7, var8) * var14 * var162;
                  if (!(var179 <= 0.01F)) {
                     c(var0);
                     Render2DUtil.b(var0, a(var125, var8) + var8 / 2.0F, a(var144, var8) + var8 / 2.0F, 4.0F * var8, Render2DUtil.a(-137590, 0.35F * var179));
                     a(var0, var125, var144, var8, var8, Render2DUtil.a(-2095, var179));
                  }
               }
               break;
            case Stardust:
               for (int var40 = 0; var40 < var20; var40++) {
                  float var56 = a(var2, var40, 1);
                  float var72 = a(var2, var40, 2);
                  float var88 = a(var2, var40, 3);
                  float var104 = a(var2, var40, 4);
                  float var123 = var4 + var56 * var18;
                  float var142 = var5 + var72 * var19 + (float)Math.sin(var13 * 0.3F + var88) * var8;
                  float var160 = 0.5F + 0.5F * (float)Math.sin(var13 * (2.0F + 3.0F * var88) + var104 * 20.0F);
                  float var177 = a(var123, var142, var4, var5, var6, var7, var8) * var14;
                  int var191 = var104 < 0.6F ? -1 : (var104 < 0.8F ? var15 : var16);
                  if (var160 > 0.8F && var88 > 0.5F) {
                     b(var0, var123, var142, var8, Render2DUtil.a(var191, 0.55F * var177), Render2DUtil.a(-1, var177));
                  } else {
                     a(var0, var123, var142, var8, var8, Render2DUtil.a(var191, (0.25F + 0.6F * var160) * var177));
                  }
               }

               float var41 = 1.7F;
               int var57 = (int)Math.floor(var13 / var41);
               float var73 = var13 / var41 - var57;
               if (var73 < 0.35F) {
                  float var89 = var73 / 0.35F;
                  float var105 = var4 + var18 * (0.1F + 0.5F * a(var2, var57, 21));
                  float var124 = var5 + var19 * 0.08F;
                  float var143 = var105 + var89 * var18 * 0.4F;
                  float var161 = var124 + var89 * var18 * 0.4F * 0.4F;
                  float var178 = var14 * (float)Math.sin(var89 * 3.141592653589793);

                  for (int var192 = 0; var192 < 9; var192++) {
                     a(
                        var0,
                        var143 - var192 * var8 * 1.0F,
                        var161 - var192 * var8 * 0.4F,
                        var8,
                        var8,
                        Render2DUtil.a(var192 == 0 ? -1 : Render2DUtil.a(-1, var15, var192 / 9.0F), var178 * (1.0F - var192 / 9.0F))
                     );
                  }
               }
               break;
            case Dreamscape:
            case Media:
               int[] var39 = var1 == com.duelsenjoyer.client.theme.ThemeManager.I_e.Media
                  ? new int[]{var15, var16, -11654, -36952}
                  : new int[]{var15, var16, -1004548, -7092739};

               for (int var54 = 0; var54 < var20 / 2; var54++) {
                  float var70 = a(var2, var54, 1);
                  float var86 = a(var2, var54, 2);
                  float var102 = a(var2, var54, 3);
                  float var121 = a(var2, var54, 4);
                  float var140 = var4 + var70 * var18 + (float)Math.sin(var13 * 0.6F + var102 * 6.0F) * 3.0F * var8;
                  float var158 = var7 - a(var86 * var19 + var13 * (3.0F + 4.0F * var102) * var8, var19);
                  float var175 = a(var140, var158, var4, var5, var6, var7, var8) * var14;
                  float var190 = 0.7F + 0.3F * (float)Math.sin(var13 * 1.5F + var121 * 9.0F);
                  c(var0);
                  Render2DUtil.b(var0, var140, var158, (5.0F + 8.0F * var121) * var8, Render2DUtil.a(var39[(int)(var121 * 3.99F)], 0.2F * var175 * var190));
               }

               for (int var55 = 0; var55 < var20 / 3; var55++) {
                  float var71 = a(var2, var55, 5);
                  float var87 = a(var2, var55, 6);
                  float var103 = a(var2, var55, 7);
                  float var122 = Math.max(0.0F, (float)Math.sin(var13 * (1.5F + var103 * 2.0F) + var71 * 20.0F));
                  float var141 = var4 + var71 * var18;
                  float var159 = var5 + var87 * var19;
                  float var176 = a(var141, var159, var4, var5, var6, var7, var8) * var14 * var122;
                  b(var0, var141, var159, var8, Render2DUtil.a(var39[2], 0.5F * var176), Render2DUtil.a(-1, 0.9F * var176));
               }
               break;
            case Aurora:
               int var38 = 2 * var8;

               for (int var52 = var4; var52 < var6; var52 += var38) {
                  float var68 = var52 - var4;
                  float var84 = var10
                     + ((float)Math.sin(var68 / (40.0F * var8) + var13 * 1.1F) * 5.0F + (float)Math.sin(var68 / (17.0F * var8) - var13 * 0.8F) * 2.0F) * var8;
                  float var100 = (4.0F + 3.0F * (0.5F + 0.5F * (float)Math.sin(var68 / (23.0F * var8) + var13 * 1.7F))) * var8;
                  int var119 = Render2DUtil.a(var15, var16, 0.5F + 0.5F * (float)Math.sin(var68 / (60.0F * var8) - var13 * 0.6F));
                  float var138 = Math.min(1.0F, Math.min(var52 - var4, var6 - var52) / (24.0F * var8)) * var14;
                  int var156 = a(var84, var8);
                  int var174 = a(var84 - var100, var8);
                  int var189 = a(var84 + var100 * 0.5F, var8);
                  var0.fillGradient(var52, var174, var52 + var38, var156, Render2DUtil.a(var119, 0.0F), Render2DUtil.a(var119, 0.3F * var138));
                  var0.fillGradient(var52, var156, var52 + var38, var189, Render2DUtil.a(var119, 0.3F * var138), Render2DUtil.a(var119, 0.0F));
               }

               for (int var53 = 0; var53 < var20 / 2; var53++) {
                  float var69 = a(var2, var53, 1);
                  float var85 = a(var2, var53, 2);
                  float var101 = a(var2, var53, 3);
                  float var120 = 0.5F + 0.5F * (float)Math.sin(var13 * (2.0F + 2.0F * var101) + var69 * 20.0F);
                  float var139 = var4 + var69 * var18;
                  float var157 = var5 + var85 * var19;
                  a(var0, var139, var157, var8, var8, Render2DUtil.a(-1, (0.2F + 0.55F * var120) * a(var139, var157, var4, var5, var6, var7, var8) * var14));
               }
               break;
            case Synthwave:
               int var37 = Render2DUtil.a(-16777216, 0.1F * var14);
               int var50 = var11;

               while (var50 < var12) {
                  a(var0, var4 + 8 * var8, var50, var6 - 8 * var8, var50 + Math.max(1, var8 / 2), var37);
                  var50 += 3 * var8;
               }

               var50 = var12 + var8;
               int var67 = Math.min(var7 + 10 * var8, var50 + 16 * var8);
               int var83 = var67 - var50;
               int var99 = 4 * var8;

               for (int var115 = var4; var115 < var6; var115 += var99) {
                  float var134 = Math.min(1.0F, Math.min(var115 - var4, var6 - var115) / (30.0F * var8)) * var14;
                  a(var0, var115, var50, var115 + var99, var50 + var8, Render2DUtil.a(var15, 0.75F * var134));
               }

               for (int var116 = 0; var116 < 5; var116++) {
                  float var135 = (var116 + (var17 ? 0.0F : a(var13 * 0.9F, 1.0F))) / 5.0F;
                  int var153 = var50 + a(var135 * var135 * var83, var8);

                  for (int var171 = var4; var171 < var6; var171 += var99) {
                     float var186 = Math.min(1.0F, Math.min(var171 - var4, var6 - var171) / (30.0F * var8)) * var14;
                     a(var0, var171, var153, var171 + var99, var153 + var8, Render2DUtil.a(var15, 0.45F * var135 * var186));
                  }
               }

               for (int var117 = -7; var117 <= 7; var117++) {
                  float var136 = var18 * 0.075F * var117;
                  float var154 = (1.0F - Math.abs(var117) / 8.0F) * var14;

                  for (int var172 = var50; var172 < var67; var172 += var8) {
                     float var187 = (float)(var172 - var50) / var83;
                     a(
                        var0,
                        var9 + var117 * 2.0F * var8 + (var136 - var117 * 2.0F * var8) * var187,
                        var172,
                        var8,
                        var8,
                        Render2DUtil.a(var16, 0.5F * var154 * (0.3F + 0.7F * var187))
                     );
                  }
               }

               for (int var118 = 0; var118 < var20 / 3; var118++) {
                  float var137 = a(var2, var118, 1);
                  float var155 = a(var2, var118, 2);
                  float var173 = a(var2, var118, 3);
                  float var188 = Math.max(0.0F, (float)Math.sin(var13 * (2.0F + var173 * 2.0F) + var137 * 20.0F));
                  float var199 = var4 + var137 * var18;
                  float var206 = var5 + var155 * (var11 - var5);
                  a(
                     var0,
                     var199,
                     var206,
                     var8,
                     var8,
                     Render2DUtil.a(var173 > 0.5F ? var15 : var16, 0.8F * var188 * a(var199, var206, var4, var5, var6, var7, var8) * var14)
                  );
               }
               break;
            case Rain:
               int var36 = Render2DUtil.a(var15, -1, 0.5F);

               for (int var49 = 0; var49 < var20; var49++) {
                  float var66 = a(var2, var49, 1);
                  float var82 = a(var2, var49, 2);
                  float var98 = a(var2, var49, 3);
                  float var114 = (55.0F + 35.0F * var98) * var8;
                  float var133 = -0.35F * var114;
                  float var152 = var4 + a(var66 * var18 + var13 * var133, var18);
                  float var29 = var5 + a(var82 * var19 + var13 * var114, var19);
                  int var30 = 4 + (int)(var98 * 3.0F);

                  for (int var31 = 0; var31 < var30; var31++) {
                     float var32 = var152 + var31 * 0.35F * var8;
                     float var33 = var29 - var31 * var8;
                     float var34 = a(var32, var33, var4, var5, var6, var7, var8) * var14;
                     a(var0, var32, var33, var8, var8, Render2DUtil.a(var36, 0.42F * var34 * (1.0F - (float)var31 / var30)));
                  }
               }
               break;
            default:
               for (int var21 = 0; var21 < var20 / 2; var21++) {
                  float var22 = a(var2, var21, 1);
                  float var23 = a(var2, var21, 2);
                  float var24 = a(var2, var21, 3);
                  float var25 = Math.max(0.0F, (float)Math.sin(var13 * (1.8F + var24 * 2.0F) + var22 * 20.0F));
                  float var26 = var4 + var22 * var18;
                  float var27 = var5 + var23 * var19;
                  float var28 = a(var26, var27, var4, var5, var6, var7, var8) * var14 * var25;
                  b(var0, var26, var27, var8, Render2DUtil.a(var24 > 0.5F ? var15 : var16, 0.6F * var28), Render2DUtil.a(-1, 0.9F * var28));
               }
         }
      }
   }

   private static int a(float var0, int var1) {
      return Math.round(var0 / var1) * var1;
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, int var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         int var6 = a(var1, var3);
         int var7 = a(var2, var3);
         a(var0, var6, var7, var6 + var4, var7 + var4, var5);
      }
   }

   private static void b(GuiGraphicsExtractor var0, float var1, float var2, int var3, int var4, int var5) {
      if (var5 >>> 24 != 0) {
         int var6 = a(var1, var3);
         int var7 = a(var2, var3);
         a(var0, var6 - var3, var7, var6, var7 + var3, var4);
         a(var0, var6 + var3, var7, var6 + 2 * var3, var7 + var3, var4);
         a(var0, var6, var7 - var3, var6 + var3, var7, var4);
         a(var0, var6, var7 + var3, var6 + var3, var7 + 2 * var3, var4);
         a(var0, var6, var7, var6 + var3, var7 + var3, var5);
      }
   }

   private static float a(float var0, float var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = Math.min(Math.min(var0 - var2, var4 - var0), Math.min(var1 - var3, var5 - var1));
      return a(var7 / (8.0F * var6));
   }

   private static float a(float var0, float var1) {
      return var0 - (float)Math.floor(var0 / var1) * var1;
   }

   private static float a(long var0, int var2, int var3) {
      long var4 = var0 + var2 * -7046029254386353131L + var3 * -4417276706812531889L;
      var4 = (var4 ^ var4 >>> 30) * -4658895280553007687L;
      var4 = (var4 ^ var4 >>> 27) * -7723592293110705685L;
      var4 ^= var4 >>> 31;
      return (float)(var4 >>> 40) / 1.6777216E7F;
   }

   private static void b(GuiGraphicsExtractor var0) {
      long var1 = System.nanoTime();

      HudToast.I_c var3;
      while ((var3 = f_r.poll()) != null) {
         boolean var4 = !var3.f_a.startsWith("\u0000");
         String var5 = var4 ? var3.f_a : var3.f_a.substring(1);
         HudToast.I_c var6 = null;

         for (HudToast.I_c var8 : f_s) {
            if (var8.f_a.equals(var5)) {
               var6 = var8;
               break;
            }
         }

         if (var6 != null) {
            var6.f_d = Math.max(var6.f_d, var1 - 350000000L);
         } else {
            HudToast.I_c var24 = new HudToast.I_c(var5, var3.f_b, var3.f_c);
            var24.f_d = var1;
            f_s.add(0, var24);

            while (f_s.size() > 3) {
               f_s.remove(f_s.size() - 1);
            }

            if (var4) {
               try {
                  f_a.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.9F, 0.22F));
               } catch (Throwable var18) {
               }
            }
         }
      }

      f_s.removeIf(var2 -> (float)(var1 - var2.f_d) / 1.0E9F >= 1.6F);
      if (!f_s.isEmpty() && !f_a.gui.hud.isHidden()) {
         Matrix3x2fStack var21 = var0.pose();
         var21.pushMatrix();

         try {
            int var22 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
            int var23 = com.duelsenjoyer.client.theme.ThemeManager.l() | 0xFF000000;
            boolean var25 = b();
            int var26 = var0.guiWidth();
            float var9 = f_n != null ? Math.max(24.0F, f_t) : 24.0F;
            f_u = f_u < 0.0F ? var9 : f_u + (var9 - f_u) * 0.2F;
            float var10 = f_u;

            for (int var11 = 0; var11 < f_s.size(); var11++) {
               HudToast.I_c var12 = f_s.get(var11);
               if (var12.f_e < 0.0F) {
                  var12.f_e = var11;
               }

               var12.f_e = var12.f_e + (var11 - var12.f_e) * 0.25F;
               float var13 = (float)(var1 - var12.f_d) / 1.0E9F;
               a(var0, var12, var13, var26 / 2, var10 + var12.f_e * 22.0F, var22, var23, var25);
            }
         } catch (Throwable var19) {
         } finally {
            c(var0);
            var21.popMatrix();
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, HudToast.I_c var1, float var2, int var3, float var4, int var5, int var6, boolean var7) {
      float var8 = a((var2 - 1.3F) / 0.3F);
      float var9 = a(var2 / 0.22F);
      float var10 = b(a(var2 / 0.12F)) * (1.0F - b(var8));
      if (!(var10 <= 0.01F)) {
         MutableComponent var11 = Component.literal(com.duelsenjoyer.client.Lang.a(var1.f_a));
         int var12 = f_a.font.width(var11);
         boolean var13 = var1.f_b != null;
         byte var14 = 18;
         int var15 = (var13 ? 20 : 6) + var12 + 7;
         int var16 = var3 - var15 / 2;
         int var17 = Math.round(var4 - (var7 ? 0.0F : (1.0F - c(var9)) * 6.0F) - var8 * 4.0F);
         float var18 = var7 ? 1.0F : 0.75F + 0.25F * d(var9);
         Matrix3x2fStack var19 = var0.pose();
         var19.pushMatrix();
         if (var18 != 1.0F) {
            var19.translate(var3, var17 + var14 / 2.0F);
            var19.scale(var18, var18);
            var19.translate(-var3, -(var17 + var14 / 2.0F));
         }

         int var20 = Render2DUtil.a(Render2DUtil.a(var5, -16777216, 0.55F), 0.9F * var10);
         int var21 = Render2DUtil.a(Render2DUtil.a(Render2DUtil.b(), -16777216, 0.2F), 0.86F * var10);
         int var22 = Render2DUtil.a(var5, 0.85F * var10);
         a(var0, var16 + 1, var17, var16 + var15 - 1, var17 + var14, var20);
         a(var0, var16, var17 + 1, var16 + var15, var17 + var14 - 1, var20);
         a(var0, var16 + 1, var17 + 1, var16 + var15 - 1, var17 + var14 - 1, var21);
         a(var0, var16 + 2, var17 + 1, var16 + var15 - 2, var17 + 2, var22);
         a(var0, var16 + 2, var17 + var14 - 2, var16 + var15 - 2, var17 + var14 - 1, Render2DUtil.a(Render2DUtil.a(var6, -16777216, 0.5F), 0.8F * var10));
         float var23 = 1.0F - a(var2 / 0.35F);
         if (var23 > 0.0F) {
            a(var0, var16 + 1, var17 + 1, var16 + var15 - 1, var17 + var14 - 1, Render2DUtil.a(-1, 0.18F * var23 * var10));
         }

         int var24 = var16 + 6;
         if (var13) {
            if (var10 > 0.45F) {
               a(var0, var1.f_b, var16 + 2, var17 + 1);
            }

            var24 = var16 + 20;
            if (!var7 && var2 < 0.6F) {
               for (int var25 = 0; var25 < 3; var25++) {
                  float var26 = a(var2 / 0.6F);
                  double var27 = -1.5707963267948966 + (var25 - 1) * 0.9 + a(var1.f_c, var25, 3) * 0.3;
                  float var29 = 4.0F + 9.0F * c(var26);
                  int var30 = Math.round(var16 + 10 + (float)Math.cos(var27) * var29);
                  int var31 = Math.round(var17 + 9 + (float)Math.sin(var27) * var29);
                  a(var0, var30, var31, var30 + 1, var31 + 1, Render2DUtil.a(var25 == 1 ? -1 : (var25 == 0 ? var5 : var6), (1.0F - var26) * var10));
               }
            }
         }

         int var32 = Render2DUtil.a(-1, var5, 0.15F);
         a(var0, f_a.font, var11, var24 + 1, var17 + 6, Render2DUtil.a(Render2DUtil.a(var5, -16777216, 0.8F), 0.9F * var10), false);
         a(var0, f_a.font, var11, var24, var17 + 5, Render2DUtil.a(var32, var10), false);
         float var33 = 1.0F - a(var2 / 1.6F);
         int var34 = Math.round((var15 - 6) * var33);
         if (var34 > 0) {
            a(var0, var16 + 3, var17 + var14 - 3, var16 + 3 + var34, var17 + var14 - 2, Render2DUtil.a(var6, 0.55F * var10));
         }

         var19.popMatrix();
      }
   }

   private static float a(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static float b(float var0) {
      var0 = a(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float c(float var0) {
      var0 = a(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float d(float var0) {
      var0 = a(var0);
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   private static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      if (f_y == null) {
         f_y = QuadBatchRenderer.a(var0, 512);
      }

      f_y.a(var0, var1, var2, var3, var4, var5);
   }

   private static void c(GuiGraphicsExtractor var0) {
      QuadBatchRenderer var1 = f_y;
      if (var1 != null) {
         f_y = null;
         var1.b(var0);
      }
   }

   private static void a(GuiGraphicsExtractor var0, Font var1, Component var2, int var3, int var4, int var5, boolean var6) {
      c(var0);
      var0.text(var1, var2, var3, var4, var5, var6);
   }

   private static void a(GuiGraphicsExtractor var0, ItemStack var1, int var2, int var3) {
      c(var0);
      var0.item(var1, var2, var3);
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      c(var0);
      Render2DUtil.c(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private record I_a(String a, String b, ItemStack c, boolean d, long e, HudToast.I_b f, boolean g, double h, double i) {
   }

   private enum I_b {
      BASE,
      PLAYER,
      OTHER;
   }

   private static final class I_c {
      final String f_a;
      final ItemStack f_b;
      final long f_c;
      long f_d;
      float f_e = -1.0F;

      I_c(String var1, ItemStack var2, long var3) {
         this.f_a = var1;
         this.f_b = var2;
         this.f_c = var3;
      }
   }
}
