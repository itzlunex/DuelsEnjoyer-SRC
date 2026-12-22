package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SafeSpots extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 4;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t;
   private final com.duelsenjoyer.client.setting.Setting<SafeSpots.I_d> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<SafeSpots.I_a> f_A;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_B;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_C;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_D;
   private final Long2ObjectOpenHashMap<SafeSpots.I_b> f_E = new Long2ObjectOpenHashMap();
   private int f_F;
   private long f_G;
   private ClientLevel f_H;

   public SafeSpots() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "safe-spots", "Shows nearby holes to hide in as clean glowing floor plates, coloured by how safe they are.");
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Colors");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder().name("range").description("How far around you holes are searched.").defaultValue(Integer.valueOf(8)).range(2, 24).sliderRange(2, 16).build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("vertical-range")
            .description("How many blocks up and down holes are searched.")
            .defaultValue(Integer.valueOf(4))
            .range(1, 12)
            .sliderRange(1, 8)
            .build()
      );
      this.f_p = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("single-holes").description("Shows 1x1 holes.").defaultValue(true).build());
      this.f_q = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("double-holes").description("Shows 2x2 holes.").defaultValue(true).build());
      this.f_r = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-semi").description("Also shows holes where some walls are not blast resistant.").defaultValue(true).build());
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("refresh-ticks")
            .description("Ticks between searches (20 = once a second).")
            .defaultValue(Integer.valueOf(4))
            .range(1, 40)
            .sliderRange(1, 20)
            .build()
      );
      this.f_t = var1.add(new com.duelsenjoyer.client.setting.IntSetting.Builder().name("max-holes").description("Most holes shown at once.").defaultValue(Integer.valueOf(48)).range(4, 256).sliderRange(4, 128).build());
      this.f_u = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("style"))
                  .description("Gradient = walls that fade upwards. Lines = stacked fading outlines. Flat = only the floor plate."))
               .defaultValue(SafeSpots.I_d.Gradient))
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("height")
            .description("How high the walls reach in blocks.")
            .defaultValue(Double.valueOf(0.5))
            .range(0.1, 2.0)
            .sliderRange(0.1, 2.0)
            .decimalPlaces(2)
            .visible(() -> this.f_u.get() != SafeSpots.I_d.Flat)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("fill-opacity")
            .description("Strength of the floor and walls in percent.")
            .defaultValue(Integer.valueOf(35))
            .range(0, 100)
            .sliderRange(0, 100)
            .build()
      );
      this.f_x = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("outline").description("Draws a crisp line around the floor.").defaultValue(true).build());
      this.f_y = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("through-walls").description("Holes stay visible behind blocks.").defaultValue(false).build());
      this.f_z = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("highlight-own").description("The hole you stand in glows brighter and pulses.").defaultValue(true).build());
      this.f_A = var3.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("Theme = bedrock holes in your accent colour, obsidian holes in your second accent. Safety = the colours below."))
               .defaultValue(SafeSpots.I_a.Theme))
            .build()
      );
      this.f_B = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("bedrock-color")
            .description("Holes made only of bedrock.")
            .defaultValue(70, 255, 140, 255)
            .visible(() -> this.f_A.get() == SafeSpots.I_a.Safety)
            .build()
      );
      this.f_C = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("safe-color")
            .description("Holes made of obsidian or other blast resistant blocks.")
            .defaultValue(255, 205, 70, 255)
            .visible(() -> this.f_A.get() == SafeSpots.I_a.Safety)
            .build()
      );
      this.f_D = var3.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder().name("semi-color").description("Holes where some walls can be blown up.").defaultValue(255, 80, 90, 255).visible(() -> this.f_r.get()).build()
      );
   }

   @Override
   public void onActivate() {
      this.f_E.clear();
      this.f_F = 0;
      this.f_G = 0L;
   }

   @Override
   public void onDeactivate() {
      this.f_E.clear();
      this.f_H = null;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (var2 != this.f_H) {
            this.f_H = var2;
            this.f_E.clear();
            this.f_F = 0;
         }

         if (--this.f_F <= 0) {
            this.f_F = this.f_s.get();
            List<com.duelsenjoyer.client.util.HoleUtil.I_a> var3 = com.duelsenjoyer.client.util.HoleUtil.a(
               var2, this.mc.player.blockPosition(), this.f_n.get(), this.f_o.get(), this.f_p.get(), this.f_q.get(), !this.f_r.get(), this.f_t.get()
            );
            ObjectIterator var4 = this.f_E.values().iterator();

            while (var4.hasNext()) {
               SafeSpots.I_b var5 = (SafeSpots.I_b)var4.next();
               var5.f_d = false;
            }

            for (com.duelsenjoyer.client.util.HoleUtil.I_a var10 : var3) {
               long var6 = var10.a().asLong();
               SafeSpots.I_b var8 = (SafeSpots.I_b)this.f_E.get(var6);
               if (var8 == null || var8.f_b != var10.b()) {
                  var8 = new SafeSpots.I_b(var10.a(), var10.b());
                  this.f_E.put(var6, var8);
               }

               var8.f_d = true;
               var8.f_c = !var10.c() ? SafeSpots.I_c.Semi : (a(var2, var10.a(), var10.b()) ? SafeSpots.I_c.Bedrock : SafeSpots.I_c.Safe);
            }
         }
      }
   }

   private static boolean a(ClientLevel var0, BlockPos var1, boolean var2) {
      int var3 = var2 ? 2 : 1;
      MutableBlockPos var4 = new MutableBlockPos();

      for (int var5 = 0; var5 < var3; var5++) {
         for (int var6 = 0; var6 < var3; var6++) {
            if (!var0.getBlockState(var4.set(var1.getX() + var5, var1.getY() - 1, var1.getZ() + var6)).is(Blocks.BEDROCK)) {
               return false;
            }
         }
      }

      for (int var7 = 0; var7 < var3; var7++) {
         if (!var0.getBlockState(var4.set(var1.getX() + var7, var1.getY(), var1.getZ() - 1)).is(Blocks.BEDROCK)
            || !var0.getBlockState(var4.set(var1.getX() + var7, var1.getY(), var1.getZ() + var3)).is(Blocks.BEDROCK)
            || !var0.getBlockState(var4.set(var1.getX() - 1, var1.getY(), var1.getZ() + var7)).is(Blocks.BEDROCK)
            || !var0.getBlockState(var4.set(var1.getX() + var3, var1.getY(), var1.getZ() + var7)).is(Blocks.BEDROCK)) {
            return false;
         }
      }

      return true;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_E.isEmpty() && this.mc.player != null) {
         long var2 = System.nanoTime();
         float var4 = this.f_G == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_G) / 1.0E9F);
         this.f_G = var2;
         double var5 = System.currentTimeMillis() / 1000.0;
         SafeSpots.I_d var7 = this.f_u.get();
         double var8 = this.f_v.get();
         float var10 = this.f_w.get().intValue() / 100.0F;
         boolean var11 = this.f_y.get();
         boolean var12 = this.f_x.get();
         boolean var13 = this.f_z.get();
         double var14 = this.f_n.get().intValue() + 1.0;
         Vec3 var16 = com.duelsenjoyer.client.util.Render3DUtil.b(this.mc.player, var1.f_c);
         ObjectIterator var17 = this.f_E.values().iterator();

         while (var17.hasNext()) {
            SafeSpots.I_b var18 = (SafeSpots.I_b)var17.next();
            var18.f_e = com.duelsenjoyer.client.util.Render2DUtil.a(var18.f_e, var18.f_d ? 1.0F : 0.0F, var18.f_d ? 9.0F : 7.0F, var4);
            if (!var18.f_d && var18.f_e < 0.01F) {
               var17.remove();
            } else {
               int var19 = var18.f_b ? 2 : 1;
               double var20 = var18.f_a.getX();
               double var22 = var18.f_a.getY();
               double var24 = var18.f_a.getZ();
               double var26 = var20 + var19;
               double var28 = var24 + var19;
               AABB var30 = new AABB(var20, var22, var24, var26, var22 + Math.max(var8, 0.1), var28);
               if (var1.f_a.isVisible(var30)) {
                  double var31 = (var20 + var26) * 0.5;
                  double var33 = (var24 + var28) * 0.5;
                  double var35 = Math.sqrt((var31 - var16.x) * (var31 - var16.x) + (var33 - var16.z) * (var33 - var16.z));
                  float var37 = var18.f_e * (1.0F - 0.5F * (float)Math.max(0.0, Math.min(1.0, (var35 - var14 * 0.6) / (var14 * 0.4))));
                  boolean var38 = var13
                     && var16.x > var20
                     && var16.x < var26
                     && var16.z > var24
                     && var16.z < var28
                     && var16.y >= var22 - 0.1
                     && var16.y < var22 + 1.0;
                  float var39 = 1.0F;
                  if (var38) {
                     var39 = 1.3F + 0.15F * (float)Math.sin(var5 * 2.5);
                  }

                  int var40 = this.a(var18.f_c);
                  this.a(var20, var22, var24, var26, var28, var8, var7, var40, var10 * var37 * var39, var37, var12, var11);
                  if (var38) {
                     float var41 = (float)(var5 * 0.6 % 1.0);
                     double var42 = var22 + 0.02 + var41 * Math.max(0.2, var8);
                     int var44 = com.duelsenjoyer.client.util.Render2DUtil.a(
                        com.duelsenjoyer.client.util.Render2DUtil.a(var40, -1, 0.4F), (1.0F - var41) * (1.0F - var41) * 0.8F * var37
                     );
                     a(var20 + 0.06, var42, var24 + 0.06, var26 - 0.06, var28 - 0.06, var44, 1.5F, var11);
                  }
               }
            }
         }
      }
   }

   private void a(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      SafeSpots.I_d var13,
      int var14,
      float var15,
      float var16,
      boolean var17,
      boolean var18
   ) {
      double var19 = 0.75 + 0.25 * com.duelsenjoyer.client.util.Render2DUtil.b(var16);
      double var21 = (var1 + var7) * 0.5;
      double var23 = (var5 + var9) * 0.5;
      double var25 = ((var7 - var1) * 0.5 - 0.04) * var19;
      double var27 = ((var9 - var5) * 0.5 - 0.04) * var19;
      var1 = var21 - var25;
      var7 = var21 + var25;
      var5 = var23 - var27;
      var9 = var23 + var27;
      double var29 = var3 + 0.01;
      if (var15 > 0.0F) {
         int var31 = com.duelsenjoyer.client.util.Render2DUtil.a(var14, Math.min(1.0F, var15 * 0.9F));
         Vec3 var32 = new Vec3(var1, var29, var5);
         Vec3 var33 = new Vec3(var7, var29, var5);
         Vec3 var34 = new Vec3(var7, var29, var9);
         Vec3 var35 = new Vec3(var1, var29, var9);
         com.duelsenjoyer.client.util.Render3DUtil.a(var32, var33, var34, var35, var31, 0, 1.0F, var18);
         com.duelsenjoyer.client.util.Render3DUtil.a(var35, var34, var33, var32, var31, 0, 1.0F, var18);
      }

      if (var17) {
         int var42 = com.duelsenjoyer.client.util.Render2DUtil.a(var14, -1, 0.25F);
         a(var1, var29, var5, var7, var9, com.duelsenjoyer.client.util.Render2DUtil.a(var14, 0.35F * var16), 1.5F, var18);
         double var45 = (var7 - var1) * 0.24;
         double var49 = (var9 - var5) * 0.24;
         int var36 = com.duelsenjoyer.client.util.Render2DUtil.a(var42, Math.min(1.0F, 0.95F * var16));
         a(var1, var29, var5, var45, var49, var36, var18);
         a(var7, var29, var5, -var45, var49, var36, var18);
         a(var7, var29, var9, -var45, -var49, var36, var18);
         a(var1, var29, var9, var45, -var49, var36, var18);
      }

      if (var13 == SafeSpots.I_d.Gradient && var15 > 0.0F) {
         for (int var44 = 0; var44 < 4; var44++) {
            double var47 = var3 + var11 * var44 / 4.0;
            double var51 = var3 + var11 * (var44 + 1) / 4.0;
            float var52 = 1.0F - (var44 + 0.5F) / 4.0F;
            int var37 = com.duelsenjoyer.client.util.Render2DUtil.a(var14, Math.min(1.0F, var15 * 0.7F * var52 * var52));
            if (var37 >>> 24 != 0) {
               a(var1, var5, var7, var5, var47, var51, var37, var18);
               a(var7, var5, var7, var9, var47, var51, var37, var18);
               a(var7, var9, var1, var9, var47, var51, var37, var18);
               a(var1, var9, var1, var5, var47, var51, var37, var18);
            }
         }
      } else if (var13 == SafeSpots.I_d.Lines) {
         byte var43 = 3;

         for (int var46 = 1; var46 <= var43; var46++) {
            float var48 = 1.0F - (float)var46 / (var43 + 1);
            double var50 = var3 + var11 * var46 / var43;
            a(var1, var50, var5, var7, var9, com.duelsenjoyer.client.util.Render2DUtil.a(var14, 0.7F * var16 * var48 * var48), 1.5F, var18);
         }
      }
   }

   private static void a(double var0, double var2, double var4, double var6, double var8, int var10, boolean var11) {
      Vec3 var12 = new Vec3(var0, var2, var4);
      com.duelsenjoyer.client.util.Render3DUtil.a(var12, new Vec3(var0 + var6, var2, var4), var10, 2.5F, var11);
      com.duelsenjoyer.client.util.Render3DUtil.a(var12, new Vec3(var0, var2, var4 + var8), var10, 2.5F, var11);
   }

   private static void a(double var0, double var2, double var4, double var6, double var8, double var10, int var12, boolean var13) {
      Vec3 var14 = new Vec3(var0, var8, var2);
      Vec3 var15 = new Vec3(var4, var8, var6);
      Vec3 var16 = new Vec3(var4, var10, var6);
      Vec3 var17 = new Vec3(var0, var10, var2);
      com.duelsenjoyer.client.util.Render3DUtil.a(var14, var15, var16, var17, var12, 0, 1.0F, var13);
      com.duelsenjoyer.client.util.Render3DUtil.a(var17, var16, var15, var14, var12, 0, 1.0F, var13);
   }

   private static void a(double var0, double var2, double var4, double var6, int var8, boolean var9) {
      com.duelsenjoyer.client.util.Render3DUtil.a(new Vec3(var0, var4, var2), new Vec3(var0, var6, var2), var8, 1.5F, var9);
   }

   private static void a(double var0, double var2, double var4, double var6, double var8, int var10, float var11, boolean var12) {
      Vec3 var13 = new Vec3(var0, var2, var4);
      Vec3 var14 = new Vec3(var6, var2, var4);
      Vec3 var15 = new Vec3(var6, var2, var8);
      Vec3 var16 = new Vec3(var0, var2, var8);
      com.duelsenjoyer.client.util.Render3DUtil.a(var13, var14, var10, var11, var12);
      com.duelsenjoyer.client.util.Render3DUtil.a(var14, var15, var10, var11, var12);
      com.duelsenjoyer.client.util.Render3DUtil.a(var15, var16, var10, var11, var12);
      com.duelsenjoyer.client.util.Render3DUtil.a(var16, var13, var10, var11, var12);
   }

   private int a(SafeSpots.I_c var1) {
      boolean var2 = this.f_A.get() == SafeSpots.I_a.Theme;

      return switch (var1) {
         case Bedrock -> (var2 ? com.duelsenjoyer.client.theme.ThemeManager.k() : this.f_B.get().b()) | 0xFF000000;
         case Safe -> (var2 ? com.duelsenjoyer.client.theme.ThemeManager.l() : this.f_C.get().b()) | 0xFF000000;
         case Semi -> this.f_D.get().b() | 0xFF000000;
      };
   }

   public enum I_a {
      Theme("Theme"),
      Safety("Safety");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_b {
      final BlockPos f_a;
      final boolean f_b;
      SafeSpots.I_c f_c = SafeSpots.I_c.Safe;
      boolean f_d;
      float f_e;

      I_b(BlockPos var1, boolean var2) {
         this.f_a = var1;
         this.f_b = var2;
      }
   }

   private enum I_c {
      Bedrock,
      Safe,
      Semi;
   }

   public enum I_d {
      Gradient("Gradient"),
      Lines("Lines"),
      Flat("Flat");

      private final String display;

      I_d(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
