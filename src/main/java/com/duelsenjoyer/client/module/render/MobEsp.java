package com.duelsenjoyer.client.module.render;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class MobEsp extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 300;
   private static MobEsp f_n;
   private final com.duelsenjoyer.client.setting.Setting<MobEsp.I_b> f_o;
   private final com.duelsenjoyer.client.setting.Setting<List<EntityType<?>>> f_p;
   private final com.duelsenjoyer.client.setting.Setting<List<EntityType<?>>> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<MobEsp.I_c> f_t;
   private final com.duelsenjoyer.client.setting.Setting<MobEsp.I_a> f_u;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_v;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_w;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_x;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_F;
   private final List<LivingEntity> f_G = new ArrayList<>();
   private final Int2IntOpenHashMap f_H = new Int2IntOpenHashMap();
   private final Set<EntityType<?>> f_I = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Set<EntityType<?>> f_J = Collections.newSetFromMap(new IdentityHashMap<>());

   public MobEsp() {
      super(
         com.duelsenjoyer.client.module.Category.VISUALS,
         "mob-esp",
         "Highlights mobs through walls. Choose which mobs: hostile, passive, all or your own list; box, glow outline, tracers and labels with health."
      );
      f_n = this;
      this.f_H.defaultReturnValue(-1);
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Tracers & labels");
      this.f_o = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("mobs"))
                     .title("Show"))
                  .description("Hostile = monsters. Passive = animals, villagers and golems. All = every mob. Custom = only the mobs in the list below."))
               .defaultValue(MobEsp.I_b.Hostile))
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.EntityTypeListSetting.Builder()
            .name("custom-mobs")
            .title("Mob list")
            .description("Mobs shown in Custom mode. Type a name to add one, e.g. creeper.")
            .filter((java.util.function.Predicate<EntityType<?>>)MobEsp::a)
            .defaultValue(EntityTypes.CREEPER, EntityTypes.ZOMBIE, EntityTypes.SKELETON, EntityTypes.SPIDER, EntityTypes.ENDERMAN)
            .visible(() -> this.f_o.get() == MobEsp.I_b.Custom)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.EntityTypeListSetting.Builder()
            .name("hidden-mobs")
            .title("Never show")
            .description("These mobs are never highlighted, whatever is picked above.")
            .filter((java.util.function.Predicate<EntityType<?>>)MobEsp::a)
            .defaultValue(EntityTypes.BAT)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("range")
            .description("Mobs further away than this (blocks) are not shown.")
            .defaultValue(Integer.valueOf(64))
            .range(8, 256)
            .sliderRange(8, 160)
            .build()
      );
      this.f_s = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ignore-own-pets").description("Hides your own tamed wolves, cats and parrots.").defaultValue(true).build());
      this.f_t = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("style"))
                  .description("Box = a box around the mob. Glow outline = the mob itself glows through walls. Box + glow = both."))
               .defaultValue(MobEsp.I_c.Both))
            .build()
      );
      this.f_u = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("color-mode"))
                  .description("By type = hostile, neutral and passive colours below. Health = green to red. Theme = your accent colour. Custom = one colour."))
               .defaultValue(MobEsp.I_a.Type))
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("hostile-color")
            .description("Colour of hostile mobs.")
            .defaultValue(255, 70, 80, 255)
            .visible(() -> this.f_u.get() == MobEsp.I_a.Type)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("neutral-color")
            .description("Colour of neutral mobs (endermen, wolves, piglins, bees...).")
            .defaultValue(255, 200, 70, 255)
            .visible(() -> this.f_u.get() == MobEsp.I_a.Type)
            .build()
      );
      this.f_x = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("passive-color")
            .description("Colour of passive mobs.")
            .defaultValue(90, 230, 120, 255)
            .visible(() -> this.f_u.get() == MobEsp.I_a.Type)
            .build()
      );
      this.f_y = var2.add(
         new com.duelsenjoyer.client.setting.ColorSetting.Builder()
            .name("custom-color")
            .description("Colour in Custom mode.")
            .defaultValue(180, 120, 255, 255)
            .visible(() -> this.f_u.get() == MobEsp.I_a.Custom)
            .build()
      );
      this.f_z = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("fill-opacity")
            .description("Strength of the box filling in percent.")
            .defaultValue(Integer.valueOf(12))
            .range(0, 100)
            .sliderRange(0, 60)
            .visible(() -> this.f_t.get() != MobEsp.I_c.Outline)
            .build()
      );
      this.f_A = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("line-width")
            .description("Thickness of the box lines.")
            .defaultValue(Double.valueOf(1.6))
            .range(0.5, 5.0)
            .sliderRange(0.5, 4.0)
            .decimalPlaces(1)
            .visible(() -> this.f_t.get() != MobEsp.I_c.Outline)
            .build()
      );
      this.f_B = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("through-walls")
            .description("Boxes stay visible behind blocks (the glow outline always is).")
            .defaultValue(true)
            .visible(() -> this.f_t.get() != MobEsp.I_c.Outline)
            .build()
      );
      this.f_C = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("tracers").description("Draws a line from your crosshair to every mob.").defaultValue(false).build());
      this.f_D = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("tracer-opacity")
            .description("Strength of the tracer lines in percent.")
            .defaultValue(Integer.valueOf(50))
            .range(5, 100)
            .sliderRange(5, 100)
            .visible(() -> this.f_C.get())
            .build()
      );
      this.f_E = var3.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("labels").description("Name tag above every mob with its name, health and distance.").defaultValue(true).build());
      this.f_F = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("label-scale")
            .description("Size of the name tags.")
            .defaultValue(Double.valueOf(0.8))
            .range(0.4, 2.0)
            .sliderRange(0.5, 1.6)
            .decimalPlaces(1)
            .visible(() -> this.f_E.get())
            .build()
      );
   }

   private static boolean a(EntityType<?> var0) {
      return var0 != EntityTypes.PLAYER
         && var0 != EntityTypes.ARMOR_STAND
         && (
            var0.getCategory() != MobCategory.MISC
               || var0 == EntityTypes.VILLAGER
               || var0 == EntityTypes.IRON_GOLEM
               || var0 == EntityTypes.SNOW_GOLEM
               || var0 == EntityTypes.COPPER_GOLEM
               || var0 == EntityTypes.WANDERING_TRADER
         );
   }

   @Override
   public void onActivate() {
      this.f_G.clear();
      this.f_H.clear();
   }

   @Override
   public void onDeactivate() {
      this.f_G.clear();
      this.f_H.clear();
   }

   public static int a(Entity var0) {
      MobEsp var1 = f_n;
      return var1 != null && var1.isActive() && var1.f_t.get() != MobEsp.I_c.Box && var0 instanceof LivingEntity && var0.level().isClientSide()
         ? var1.f_H.get(var0.getId())
         : -1;
   }

   private boolean a(LivingEntity var1) {
      EntityType var2 = var1.getType();
      if (this.f_J.contains(var2)) {
         return false;
      }

      return switch ((MobEsp.I_b)this.f_o.get()) {
         case Hostile -> var1 instanceof Enemy;
         case Passive -> !(var1 instanceof Enemy);
         case All -> true;
         case Custom -> this.f_I.contains(var2);
      };
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      this.f_G.clear();
      this.f_H.clear();
      if (this.mc.level != null && this.mc.player != null) {
         this.f_I.clear();
         this.f_I.addAll(this.f_p.get());
         this.f_J.clear();
         this.f_J.addAll(this.f_q.get());
         double var2 = (double)this.f_r.get().intValue() * this.f_r.get().intValue();
         boolean var4 = this.f_s.get();

         for (Entity var6 : this.mc.level.entitiesForRendering()) {
            if (var6 instanceof LivingEntity var7
               && !(var7 instanceof Player)
               && !(var7 instanceof ArmorStand)
               && var7.isAlive()
               && !(var7.distanceToSqr(this.mc.player) > var2)
               && this.a(var7)
               && (!(var4 && var7 instanceof TamableAnimal var8) || !var8.isTame() || !var8.isOwnedBy(this.mc.player))) {
               this.f_G.add(var7);
               this.f_H.put(var7.getId(), this.b(var7) & 16777215);
               if (this.f_G.size() >= 300) {
                  break;
               }
            }
         }
      }
   }

   private int b(LivingEntity var1) {
      return switch ((MobEsp.I_a)this.f_u.get()) {
         case Type -> (!(var1 instanceof NeutralMob) && !(var1 instanceof Piglin) ? (var1 instanceof Enemy ? this.f_v.get() : this.f_x.get()) : this.f_w.get())
               .b()
            | 0xFF000000;
         case Health -> com.duelsenjoyer.client.util.Render2DUtil.d(Math.max(0.0F, Math.min(1.0F, var1.getHealth() / Math.max(1.0F, var1.getMaxHealth()))));
         case Theme -> com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         case Custom -> this.f_y.get().b() | 0xFF000000;
      };
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (!this.f_G.isEmpty() && this.mc.player != null) {
         boolean var2 = this.f_t.get() != MobEsp.I_c.Outline;
         boolean var3 = this.f_B.get();
         float var4 = this.f_z.get().intValue() / 100.0F;
         float var5 = this.f_A.get().floatValue();
         Vec3 var6 = null;
         if (this.f_C.get()) {
            Camera var7 = this.mc.gameRenderer.mainCamera();
            var6 = var1.f_b.add(Vec3.directionFromRotation(var7.xRot(), var7.yRot()));
         }

         float var13 = this.f_D.get().intValue() / 100.0F;
         int var8 = 0;

         for (int var9 = this.f_G.size(); var8 < var9; var8++) {
            LivingEntity var10 = this.f_G.get(var8);
            if (!var10.isRemoved()) {
               int var11 = this.b(var10);
               AABB var12 = com.duelsenjoyer.client.util.Render3DUtil.a(var10, var1.f_c);
               if (var2 && var1.f_a.isVisible(var12.inflate(0.3))) {
                  com.duelsenjoyer.client.util.Render3DUtil.a(
                     var12.inflate(0.03),
                     var4 > 0.004F ? com.duelsenjoyer.client.util.Render2DUtil.a(var11, var4) : 0,
                     com.duelsenjoyer.client.util.Render2DUtil.a(var11, 0.9F),
                     var5,
                     var3
                  );
               }

               if (var6 != null) {
                  com.duelsenjoyer.client.util.Render3DUtil.a(var6, var12.getCenter(), com.duelsenjoyer.client.util.Render2DUtil.a(var11, var13), 1.2F, true);
               }
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_E.get() && !this.f_G.isEmpty() && this.mc.player != null && !this.mc.gui.hud.isHidden()) {
         float var2 = this.f_F.get().floatValue();
         int var3 = 0;

         for (int var4 = this.f_G.size(); var3 < var4; var3++) {
            LivingEntity var5 = this.f_G.get(var3);
            if (!var5.isRemoved()) {
               Vec3 var6 = com.duelsenjoyer.client.util.Render3DUtil.b(var5, var1.f_b).add(0.0, var5.getBbHeight() + 0.45, 0.0);
               double[] var7 = com.duelsenjoyer.client.util.Render2DUtil.a(var6);
               if (var7 != null) {
                  float var8 = var5.getHealth() + var5.getAbsorptionAmount();
                  int var9 = (int)Math.round(Math.sqrt(var5.distanceToSqr(this.mc.player)));
                  String var10 = var5.getName().getString() + "  " + a(var8) + "❤  " + var9 + "m";
                  com.duelsenjoyer.client.util.Render2DUtil.a(var1.f_a, var10, (float)var7[0], (float)var7[1], var2, -723976, this.b(var5), 0.95F);
               }
            }
         }
      }
   }

   private static String a(float var0) {
      return !(var0 >= 10.0F) && var0 != Math.round(var0) ? String.format(Locale.ROOT, "%.1f", var0) : Integer.toString(Math.round(var0));
   }

   public enum I_a {
      Type("By type"),
      Health("Health"),
      Theme("Theme"),
      Custom("Custom");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   public enum I_b {
      Hostile,
      Passive,
      All,
      Custom;
   }

   public enum I_c {
      Box,
      Outline("Glow outline"),
      Both("Box + glow");

      private final String display;

      I_c() {
         this.display = null;
      }

      I_c(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display == null ? this.name() : this.display;
      }
   }
}
