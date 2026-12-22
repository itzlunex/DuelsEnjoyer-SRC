package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.EndMain;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.chicken.ChickenSoundVariant;
import net.minecraft.world.entity.animal.feline.CatSoundVariant;
import net.minecraft.world.entity.animal.feline.CatSoundVariants.SoundSet;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class Pets extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 1.1;
   private static Pets f_n;
   private static boolean f_o;
   private static RenderType f_p;
   private static RenderType f_q;
   private final com.duelsenjoyer.client.setting.Setting<Pets.I_a> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<String> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.util.pet.PetD f_A = new com.duelsenjoyer.client.util.pet.PetD(1234);
   private final com.duelsenjoyer.client.util.pet.PetC f_B = new com.duelsenjoyer.client.util.pet.PetC();
   private com.duelsenjoyer.client.util.pet.PetA f_C;
   private boolean f_D;
   private double f_E;
   private double f_F;
   private double f_G;
   private double f_H;
   private double f_I;
   private double f_J;
   private double f_K;
   private double f_L;
   private double f_M;
   private float f_N;
   private float f_O;
   private boolean f_P;
   private boolean f_Q;
   private int f_R;
   private boolean f_S;
   private int f_T;
   private int f_U = -1;
   private boolean f_V;
   private int f_W;
   private int f_X;
   private ClientLevel f_Y;
   private int f_Z = -1;
   private int f_aa;
   private int f_ab = 400;
   private int f_ac;
   private float f_ad = 1.0F;
   private long f_ae;
   private final MutableBlockPos f_af = new MutableBlockPos();

   public Pets() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "pets", "Pets", "A cute animated pet follows you around. Only you can see it.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Sound");
      this.f_r = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                           .name("pet-kind"))
                        .title("Pet"))
                     .description("Your pet. Every card shows it live; click one to adopt it. \"Match Theme\" follows your menu theme."))
                  .defaultValue(Pets.I_a.Cat))
               .onChanged(var1x -> this.a()))
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("follow-distance")
            .title("Follow distance")
            .description("How close the pet stays to you, in blocks.")
            .defaultValue(Double.valueOf(2.5))
            .range(1.0, 8.0)
            .sliderRange(1.5, 6.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_y = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("third-person-only")
            .title("Hide in first person")
            .description("Only show the pet while you are in third person (F5).")
            .defaultValue(false)
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder().name("size").title("Size").description("How big your pet is.").defaultValue(Double.valueOf(1.0)).range(0.5, 2.0).sliderRange(0.5, 1.6).decimalPlaces(2).build()
      );
      this.f_u = var2.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("name-tag").title("Name tag").description("Shows a name above your pet.").defaultValue(false).build());
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.StringSetting.Builder().name("pet-name").title("Name").description("Your pet's name (empty = its kind).").defaultValue("").visible(() -> this.f_u.get()).build()
      );
      this.f_z = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hearts")
            .title("Hearts when you crouch")
            .description("Crouch next to your pet and look at it: it gets happy and shows little hearts.")
            .defaultValue(true)
            .build()
      );
      this.f_w = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("sounds").title("Sounds").description("Quiet vanilla animal sounds now and then (only you hear them).").defaultValue(true).build()
      );
      this.f_x = var3.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("volume")
            .title("Volume")
            .description("How loud the pet sounds are.")
            .defaultValue(Integer.valueOf(35))
            .range(0, 100)
            .sliderRange(0, 100)
            .visible(() -> this.f_w.get())
            .build()
      );
      this.chatFeedback = false;
      f_n = this;
      x();
   }

   public static com.duelsenjoyer.client.util.pet.PetA a(Pets.I_a var0) {
      if (var0 == null) {
         return com.duelsenjoyer.client.util.pet.PetB.f_a[0];
      }

      if (var0 == Pets.I_a.MatchTheme) {
         try {
            com.duelsenjoyer.client.theme.ThemeManager.I_e var8 = com.duelsenjoyer.client.theme.ThemeManager.i();

            for (com.duelsenjoyer.client.theme.ThemePreset var5 : com.duelsenjoyer.client.theme.ThemePreset.values()) {
               if (var5.pattern == var8) {
                  com.duelsenjoyer.client.util.pet.PetA var6 = com.duelsenjoyer.client.util.pet.PetB.a(
                     var5 == com.duelsenjoyer.client.theme.ThemePreset.Media ? "Stardust" : var5.name()
                  );
                  if (var6 != null) {
                     return var6;
                  }
               }
            }
         } catch (Throwable var7) {
         }

         return com.duelsenjoyer.client.util.pet.PetB.a("AuroraNight");
      } else {
         int var1 = var0.ordinal();
         return var1 < com.duelsenjoyer.client.util.pet.PetB.f_a.length ? com.duelsenjoyer.client.util.pet.PetB.f_a[var1] : com.duelsenjoyer.client.util.pet.PetB.f_a[0];
      }
   }

   private void a() {
      this.f_A.c();
      this.f_A.f_aa = 0.0F;
      this.f_A.f_ab = 2;
   }

   @Override
   public void onActivate() {
      this.f_D = false;
      this.f_A.c();
      this.f_ae = 0L;
   }

   @Override
   public void onDeactivate() {
      this.f_Y = null;
      this.f_D = false;
   }

   private float b() {
      return this.f_s.get().floatValue() * 0.045F * this.f_C.f_aw;
   }

   private double c() {
      return Mth.clamp(this.f_C.f_aF * this.b() * 0.7, 0.12, 0.45);
   }

   private double d() {
      return Mth.clamp(this.f_C.f_aE * this.b() * 0.8, 0.25, 1.2);
   }

   private AABB a(double var1, double var3, double var5) {
      double var7 = this.c();
      return new AABB(var1 - var7, var3, var5 - var7, var1 + var7, var3 + this.d(), var5 + var7);
   }

   private boolean e() {
      return this.f_C.f_ao == 2 || this.f_C.f_ao == 3;
   }

   private boolean a(Player var1) {
      ClientLevel var2 = this.mc.level;
      double var3 = Math.toRadians(var1.getYRot());
      double var5 = -Math.sin(var3);
      double var7 = Math.cos(var3);
      double var9 = Math.min(this.f_t.get(), 2.5);

      for (int var11 = 0; var11 < 12; var11++) {
         double var12 = 3.141592653589793 + (var11 % 2 == 0 ? 1 : -1) * (var11 / 2) * 0.55;
         double var14 = var5 * Math.cos(var12) - var7 * Math.sin(var12);
         double var16 = var5 * Math.sin(var12) + var7 * Math.cos(var12);
         double var18 = var1.getX() + var14 * var9;
         double var20 = var1.getZ() + var16 * var9;

         for (int var22 = 2; var22 >= -3; var22--) {
            double var23 = Math.floor(var1.getY()) + var22;
            AABB var25 = this.a(var18, var23, var20);
            if (var2.noCollision(var25)) {
               boolean var26 = !var2.noCollision(var25.move(0.0, -0.3, 0.0).contract(0.0, 0.0, 0.0));
               boolean var27 = !var26 && var2.getFluidState(BlockPos.containing(var18, var23 + 0.2, var20)).is(FluidTags.WATER);
               if (this.e() || var26 || var27) {
                  this.f_E = var18;
                  this.f_F = this.e() ? var23 + Math.max(0.6, this.f_C.f_as * 0.7) : var23;
                  this.f_G = var20;
                  if (this.e() && !var2.noCollision(this.a(this.f_E, this.f_F, this.f_G))) {
                     this.f_F = var23;
                  }

                  this.a(var2);
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void b(Player var1) {
      this.f_E = var1.getX();
      this.f_F = var1.getY();
      this.f_G = var1.getZ();
   }

   private boolean a(Player var1, double var2) {
      return var1.isAutoSpinAttack() || var2 > 1.25 || var1.isFallFlying() && !this.e();
   }

   private boolean c(Player var1) {
      return this.e() || var1.onGround() || var1.isInWater() || var1.isPassenger() || var1.onClimbable() || var1.getAbilities().flying;
   }

   private void t() {
      if (!this.f_V) {
         this.f_V = true;
         this.f_W = 0;
         this.f_U = -1;
         this.f_K = this.f_L = this.f_M = 0.0;
         if (this.f_A.f_aa > 0.05F) {
            this.v();
         }

         this.f_A.f_ab = 1;
      }
   }

   private static boolean a(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   private void a(ClientLevel var1) {
      if (!this.e()) {
         AABB var2 = this.a(this.f_E, this.f_F, this.f_G);
         Vec3 var3 = Entity.collideBoundingBox((Entity)null, new Vec3(0.0, -3.0, 0.0), var2, var1, List.of());
         this.f_F = this.f_F + var3.y;
      }
   }

   private void d(Player var1) {
      this.f_C = a(this.f_r.get());
      this.f_V = false;
      this.f_X = 0;
      if (!this.a(var1)) {
         this.b(var1);
      }

      this.f_H = this.f_E;
      this.f_I = this.f_F;
      this.f_J = this.f_G;
      this.f_K = this.f_L = this.f_M = 0.0;
      this.f_N = this.f_O = var1.getYRot() + 180.0F;
      this.f_D = true;
      this.f_R = 0;
      this.f_U = -1;
      this.f_A.c();
      this.f_A.f_aa = 0.0F;
      this.f_A.f_ab = 2;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      LocalPlayer var2 = this.mc.player;
      ClientLevel var3 = this.mc.level;
      if (var2 != null && var3 != null) {
         com.duelsenjoyer.client.util.pet.PetA var4 = a(this.f_r.get());
         if (var4 != this.f_C) {
            this.f_C = var4;
            this.a();
         }

         if (this.f_D && var3 == this.f_Y) {
            this.f_H = this.f_E;
            this.f_I = this.f_F;
            this.f_J = this.f_G;
            this.f_O = this.f_N;
            if (a(this.f_E, this.f_F, this.f_G, this.f_K, this.f_L, this.f_M) && Float.isFinite(this.f_N)) {
               Vec3 var5 = var2.getDeltaMovement();
               double var6 = Math.sqrt(var5.x * var5.x + var5.z * var5.z);
               boolean var8 = this.a(var2, var6);
               this.f_X = var8 ? 0 : this.f_X + 1;
               if (this.f_V) {
                  this.f_W++;
                  this.f_A.f_ab = 1;
                  if (this.f_X >= 6 && this.c(var2)) {
                     boolean var67 = this.a(var2);
                     if (!var67 && this.f_W > 200) {
                        this.b(var2);
                        var67 = true;
                     }

                     if (var67) {
                        this.f_V = false;
                        this.f_H = this.f_E;
                        this.f_I = this.f_F;
                        this.f_J = this.f_G;
                        this.f_K = this.f_L = this.f_M = 0.0;
                        this.f_N = this.f_O = var2.getYRot() + 180.0F;
                        this.f_R = 0;
                        this.f_S = false;
                        this.f_A.f_ab = 2;
                        this.v();
                     }
                  }
               } else if (this.f_U >= 0) {
                  if (--this.f_U <= 0) {
                     this.f_U = -1;
                     if (!this.a(var2)) {
                        if (!this.e() && !this.c(var2)) {
                           this.t();
                           return;
                        }

                        this.b(var2);
                     }

                     this.f_H = this.f_E;
                     this.f_I = this.f_F;
                     this.f_J = this.f_G;
                     this.f_K = this.f_L = this.f_M = 0.0;
                     this.f_R = 0;
                     this.f_A.f_ab = 2;
                     this.v();
                  }
               } else {
                  double var9 = var2.getX() - this.f_E;
                  double var11 = var2.getZ() - this.f_G;
                  double var13 = var2.getY() - this.f_F;
                  double var15 = Math.sqrt(var9 * var9 + var11 * var11);
                  if (!var8 || !var2.isAutoSpinAttack() && !(var15 > this.f_t.get() + 3.0)) {
                     if (!(var15 > 22.0) && !(Math.abs(var13) > 10.0) && this.f_R <= 50) {
                        if (!var3.noCollision(this.a(this.f_E, this.f_F, this.f_G))) {
                           if (!var3.noCollision(this.a(this.f_E, this.f_F + 0.6, this.f_G))) {
                              this.u();
                              return;
                           }

                           this.f_F += 0.6;
                        }

                        double var17 = Math.toRadians(var2.getYRot());
                        double var19 = -Math.sin(var17);
                        double var21 = Math.cos(var17);
                        double var23 = this.f_t.get();
                        double var25 = var2.getX() - var19 * var23 * 0.75 + var21 * 0.9;
                        double var27 = var2.getZ() - var21 * var23 * 0.75 - var19 * 0.9;
                        double var29 = var25 - this.f_E;
                        double var31 = var27 - this.f_G;
                        double var33 = Math.sqrt(var29 * var29 + var31 * var31);
                        boolean var35 = this.f_S ? var15 > var23 + 0.2 || var33 > 0.6 && var15 > var23 * 0.5 : var15 > var23 + 0.9 || var33 > 3.2;
                        this.f_S = var35;
                        double var36 = Math.max(0.2, var6 * 1.2) + (var15 > 7.0 ? 0.25 : 0.0);
                        if (var2.isFallFlying()) {
                           var36 = Math.max(var36, var6 * 1.1);
                        }

                        var36 = Math.min(var36, 1.1);
                        double var38 = var35 ? Math.min(var36, Math.max(var33, var15 - var23) * 0.22) : 0.0;
                        double var40 = var33 > 1.0E-4 ? var29 / var33 : 0.0;
                        double var42 = var33 > 1.0E-4 ? var31 / var33 : 0.0;
                        double var44 = var40 * var38;
                        double var46 = var42 * var38;
                        boolean var48 = this.e();
                        boolean var49 = var3.getFluidState(BlockPos.containing(this.f_E, this.f_F + 0.2, this.f_G)).is(FluidTags.WATER);
                        if (var48) {
                           double var50 = this.b(var3, 6.0);
                           double var52 = Math.max(var50 + this.f_C.f_as, var2.getY() + 0.4);
                           var52 = Math.min(var52, var2.getY() + this.f_C.f_as + 1.5);
                           var52 = Math.min(var52, this.a(var3, this.f_C.f_as + 1.5) - 0.2);
                           double var54 = Mth.clamp((var52 - this.f_F) * 0.12, -0.25, 0.25);
                           this.f_K = this.f_K + (var44 - this.f_K) * 0.18;
                           this.f_M = this.f_M + (var46 - this.f_M) * 0.18;
                           this.f_L = this.f_L + (var54 - this.f_L) * 0.2;
                        } else {
                           double var69 = !this.f_P && !var49 ? 0.06 : 0.28;
                           if (this.f_C.f_ao == 1) {
                              if (this.f_P) {
                                 this.f_K *= 0.4;
                                 this.f_M *= 0.4;
                                 if (--this.f_T <= 0 && var38 > 0.02) {
                                    double var73 = Math.max(0.16, Math.min(var38 * 1.4, 0.42));
                                    this.f_K = var40 * var73;
                                    this.f_M = var42 * var73;
                                    this.f_L = 0.36 + Math.min(0.1, var73 * 0.15);
                                    this.f_P = false;
                                    this.f_A.b();
                                    this.f_T = 3;
                                 }
                              }
                           } else {
                              this.f_K = this.f_K + (var44 - this.f_K) * var69;
                              this.f_M = this.f_M + (var46 - this.f_M) * var69;
                           }

                           if (var49) {
                              this.f_L = Math.min(this.f_L + 0.06, 0.1);
                              this.f_K *= 0.9;
                              this.f_M *= 0.9;
                           } else {
                              this.f_L -= 0.08;
                              this.f_L *= 0.98;
                           }
                        }

                        double var70 = Math.sqrt(this.f_K * this.f_K + this.f_M * this.f_M);
                        if (var70 > 1.1) {
                           this.f_K *= 1.1 / var70;
                           this.f_M *= 1.1 / var70;
                        }

                        this.f_L = Mth.clamp(this.f_L, -2.5, 0.8);
                        AABB var74 = this.a(this.f_E, this.f_F, this.f_G);
                        Vec3 var53 = new Vec3(this.f_K, this.f_L, this.f_M);
                        Vec3 var75 = Entity.collideBoundingBox((Entity)null, var53, var74, var3, List.of());
                        boolean var55 = Math.abs(var75.x - var53.x) > 1.0E-5;
                        boolean var56 = Math.abs(var75.z - var53.z) > 1.0E-5;
                        boolean var57 = Math.abs(var75.y - var53.y) > 1.0E-5;
                        this.f_Q = this.f_P;
                        this.f_P = !var48 && var57 && var53.y < 0.0;
                        double var58 = -this.f_L;
                        this.f_E = this.f_E + var75.x;
                        this.f_F = this.f_F + var75.y;
                        this.f_G = this.f_G + var75.z;
                        if (var57) {
                           this.f_L = 0.0;
                        }

                        if (var55 || var56) {
                           if (var48) {
                              this.f_L = Math.max(this.f_L, 0.15);
                           } else if (this.f_P && this.f_C.f_ao != 1) {
                              this.f_L = 0.42;
                              this.f_P = false;
                           }

                           if (var55) {
                              this.f_K *= 0.2;
                           }

                           if (var56) {
                              this.f_M *= 0.2;
                           }
                        }

                        if (this.f_P && !this.f_Q) {
                           this.f_A.a((float)Math.max(0.0, var58) * 20.0F);
                           this.f_T = Math.max(this.f_T, 2);
                        }

                        double var60 = Math.sqrt(var75.x * var75.x + var75.z * var75.z);
                        this.f_R = var35 && var15 > 4.0 && var60 < 0.01 ? this.f_R + 1 : Math.max(0, this.f_R - 2);
                        double var63 = Math.sqrt(this.f_K * this.f_K + this.f_M * this.f_M);
                        float var62;
                        if (var63 > 0.025) {
                           var62 = (float)Math.toDegrees(Math.atan2(-this.f_K, this.f_M));
                           if (this.f_C.f_az) {
                              var62 += 90.0F;
                           }
                        } else {
                           var62 = (float)Math.toDegrees(Math.atan2(-var9, var11));
                           if (this.f_C.f_az) {
                              var62 = this.f_N + Mth.wrapDegrees(var62 - this.f_N) * 0.25F;
                           }
                        }

                        float var65 = Mth.wrapDegrees(var62 - this.f_N);
                        float var66 = var63 > 0.025 ? 22.0F : 9.0F;
                        if (this.f_A.f_S > 0.5F || this.f_A.f_R > 0.5F) {
                           var66 = 0.0F;
                        }

                        this.f_N = this.f_N + Mth.clamp(var65, -var66, var66);
                        this.f_A.f_i = (float)Math.min(var60 * 20.0, 30.0);
                        this.f_A.f_j = (float)Mth.clamp(var75.y * 20.0, -40.0, 20.0);
                        this.f_A.f_k = this.f_P || var48 || var49;
                        this.f_A.f_l = (float)Math.toRadians(Mth.wrapDegrees(this.f_N - this.f_O)) * 20.0F;
                        this.f_A.f_o = var35;
                        this.a(var2, var3);
                        this.e(var2);
                     } else {
                        this.u();
                     }
                  } else {
                     this.t();
                  }
               }
            } else {
               this.d(var2);
            }
         } else {
            this.f_Y = var3;
            this.d(var2);
         }
      } else {
         this.f_D = false;
         this.f_Y = null;
      }
   }

   private double a(ClientLevel var1, double var2) {
      AABB var4 = this.a(this.f_E, this.f_F, this.f_G);
      Vec3 var5 = Entity.collideBoundingBox((Entity)null, new Vec3(0.0, var2, 0.0), var4, var1, List.of());
      return this.f_F + var5.y;
   }

   private double b(ClientLevel var1, double var2) {
      AABB var4 = this.a(this.f_E, this.f_F, this.f_G);
      Vec3 var5 = Entity.collideBoundingBox((Entity)null, new Vec3(0.0, -var2, 0.0), var4, var1, List.of());
      return this.f_F + var5.y;
   }

   private void u() {
      this.f_U = 4;
      this.f_A.f_ab = 1;
      this.v();
   }

   private void v() {
      if (this.mc.level != null) {
         for (int var1 = 0; var1 < 6; var1++) {
            double var2 = var1 * 3.141592653589793 / 3.0;
            this.mc
               .level
               .addParticle(
                  ParticleTypes.POOF,
                  this.f_E + Math.cos(var2) * 0.2,
                  this.f_F + 0.2,
                  this.f_G + Math.sin(var2) * 0.2,
                  Math.cos(var2) * 0.04,
                  0.03,
                  Math.sin(var2) * 0.04
               );
         }
      }
   }

   private void a(Player var1, ClientLevel var2) {
      double var3 = this.f_F + this.d() * 0.75;
      Entity var5 = var1;
      if (--this.f_aa <= 0) {
         this.f_aa = 40 + (int)(this.f_A.a() * 80.0F);
         this.f_Z = -1;
         if (this.f_A.a() < 0.35F) {
            double var6 = 36.0;

            for (Entity var9 : var2.entitiesForRendering()) {
               if (var9 != var1 && var9 instanceof LivingEntity && var9.isAlive()) {
                  double var10 = var9.distanceToSqr(this.f_E, this.f_F, this.f_G);
                  if (var10 < var6) {
                     var6 = var10;
                     this.f_Z = var9.getId();
                  }
               }
            }
         }
      }

      if (this.f_Z >= 0) {
         Entity var16 = var2.getEntity(this.f_Z);
         if (var16 != null && var16.isAlive()) {
            var5 = var16;
         } else {
            this.f_Z = -1;
         }
      }

      double var17 = var5.getX() - this.f_E;
      double var18 = var5.getEyeY() - var3;
      double var19 = var5.getZ() - this.f_G;
      double var12 = Math.sqrt(var17 * var17 + var19 * var19);
      float var14 = (float)Math.toDegrees(Math.atan2(-var17, var19));
      float var15 = Mth.wrapDegrees(var14 - this.f_N);
      this.f_A.f_m = (float)Math.toRadians(-var15);
      this.f_A.f_n = (float)(-Math.atan2(var18, Math.max(0.3, var12)));
      if (this.f_A.f_i > 2.5F) {
         this.f_A.f_m *= 0.3F;
         this.f_A.f_n *= 0.3F;
      }
   }

   private void e(Player var1) {
      double var2 = this.f_E - var1.getX();
      double var4 = this.f_F + this.d() * 0.5 - var1.getEyeY();
      double var6 = this.f_G - var1.getZ();
      double var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      Vec3 var10 = var1.getViewVector(1.0F);
      boolean var11 = var8 < 4.0 && (var10.x * var2 + var10.y * var4 + var10.z * var6) / Math.max(1.0E-4, var8) > 0.93;
      boolean var12 = var11 && var1.isShiftKeyDown() && var8 < 3.0;
      this.f_A.f_p = var11 && var8 < this.f_t.get() + 1.5;
      if (var12 && this.f_z.get() && --this.f_ac <= 0 && this.mc.level != null) {
         this.f_ac = 14;
         this.mc
            .level
            .addParticle(
               ParticleTypes.HEART, this.f_E + (this.f_A.a() - 0.5) * 0.3, this.f_F + this.d() + 0.15, this.f_G + (this.f_A.a() - 0.5) * 0.3, 0.0, 0.02, 0.0
            );
         if (this.f_A.a() < 0.12F) {
            this.f_A.f_ag = true;
         }
      }

      if (this.f_A.f_ac == 0 && !this.f_A.f_o && --this.f_ab <= 0) {
         this.f_ab = 500 + (int)(this.f_A.a() * 900.0F);
         if (this.f_A.f_S < 0.5F) {
            this.f_A.f_ag = true;
         }
      }

      if (this.f_A.f_ag) {
         this.f_A.f_ag = false;
         this.w();
      }
   }

   private void w() {
      if (this.f_w.get() && this.mc.level != null && this.f_x.get() > 0) {
         SoundEvent var1 = a(this.f_C.f_aq);
         if (var1 != null) {
            float var2 = this.f_x.get().intValue() / 100.0F * 0.5F;
            float var3 = this.f_C.f_ar * (0.92F + this.f_A.a() * 0.16F) * (float)(1.0 / Math.sqrt(this.f_s.get()));
            this.mc.level.playLocalSound(this.f_E, this.f_F + 0.3, this.f_G, var1, SoundSource.NEUTRAL, var2, var3, false);
         }
      }
   }

   private static SoundEvent a(int var0) {
      try {
         return switch (var0) {
            case 0 -> (SoundEvent)((CatSoundVariant)SoundEvents.CAT_SOUNDS.get(SoundSet.CLASSIC)).adultSounds().ambientSound().value();
            case 1 -> (SoundEvent)((WolfSoundVariant)SoundEvents.WOLF_SOUNDS.get(net.minecraft.world.entity.animal.wolf.WolfSoundVariants.SoundSet.CLASSIC))
               .adultSounds()
               .ambientSound()
               .value();
            case 2 -> SoundEvents.PANDA_AMBIENT;
            case 3 -> SoundEvents.FOX_AMBIENT;
            case 4 -> (SoundEvent)((ChickenSoundVariant)SoundEvents.CHICKEN_SOUNDS
                  .get(net.minecraft.world.entity.animal.chicken.ChickenSoundVariants.SoundSet.CLASSIC))
               .adultSounds()
               .ambientSound()
               .value();
            case 5 -> SoundEvents.BEE_POLLINATE;
            case 6 -> SoundEvents.GOAT_AMBIENT;
            case 7 -> SoundEvents.AXOLOTL_IDLE_AIR;
            case 8 -> SoundEvents.FROG_AMBIENT;
            case 9 -> SoundEvents.RABBIT_AMBIENT;
            case 10 -> SoundEvents.BAT_AMBIENT;
            case 11 -> SoundEvents.PARROT_AMBIENT;
            case 12 -> SoundEvents.SHEEP_AMBIENT;
            case 13 -> SoundEvents.DOLPHIN_AMBIENT;
            case 14 -> SoundEvents.AMETHYST_BLOCK_CHIME;
            case 15 -> SoundEvents.ARMADILLO_AMBIENT;
            case 16 -> SoundEvents.TURTLE_AMBIENT_LAND;
            default -> SoundEvents.ALLAY_ITEM_TAKEN;
            case 18 -> SoundEvents.FIREWORK_ROCKET_TWINKLE_FAR;
         };
      } catch (Throwable var2) {
         return null;
      }
   }

   private static void x() {
      if (!f_o) {
         f_o = true;
         LevelRenderEvents.END_MAIN.register((EndMain)var0 -> {
            Pets var1 = f_n;
            if (var1 != null && var1.isActive() && var1.f_D) {
               try {
                  var1.A();
               } catch (Throwable var3) {
                  com.duelsenjoyer.client.util.ErrorLogUtil.a("Pets.render", var3);
               }
            }
         });
      }
   }

   private boolean y() {
      return this.mc.options != null && this.mc.player != null ? this.f_y.get() && this.mc.options.getCameraType().isFirstPerson() && Freecam.b() == null : true;
   }

   private static void z() {
      if (f_p == null) {
         try {
            java.lang.reflect.Field fSnippet = RenderPipelines.class.getDeclaredField("DEBUG_FILLED_SNIPPET");
            fSnippet.setAccessible(true);
            Snippet snippet = (Snippet)fSnippet.get(null);
            RenderPipeline var0 = RenderPipeline.builder(new Snippet[]{snippet})
               .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/pet_solid"))
               .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
               .withCull(true)
               .build();
            RenderPipeline var1 = RenderPipeline.builder(new Snippet[]{snippet})
               .withLocation(Identifier.fromNamespaceAndPath("duelsenjoyer", "pipeline/pet_glow"))
               .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
               .withCull(true)
               .build();
            java.lang.reflect.Method mCreate = RenderType.class.getDeclaredMethod("create", String.class, RenderSetup.class);
            mCreate.setAccessible(true);
            f_p = (RenderType)mCreate.invoke(null, "duelsenjoyer_pet_solid", RenderSetup.builder(var0).createRenderSetup());
            f_q = (RenderType)mCreate.invoke(null, "duelsenjoyer_pet_glow", RenderSetup.builder(var1).sortOnUpload().createRenderSetup());
         } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
         }
      }
   }

   private void A() {
      if (this.mc.level != null && this.f_C != null && !this.y()) {
         long var1 = System.nanoTime();
         float var3 = this.f_ae == 0L ? 0.016F : Math.min(0.1F, (float)(var1 - this.f_ae) / 1.0E9F);
         this.f_ae = var1;
         this.f_A.a(this.f_C, var3);
         if (!(this.f_A.f_aa <= 0.001F)) {
            float var4 = this.mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            Camera var5 = this.mc.gameRenderer.mainCamera();
            Vec3 var6 = var5.position();
            double var7 = Mth.lerp(var4, this.f_H, this.f_E);
            double var9 = Mth.lerp(var4, this.f_I, this.f_F);
            double var11 = Mth.lerp(var4, this.f_J, this.f_G);
            float var13 = this.f_O + Mth.wrapDegrees(this.f_N - this.f_O) * var4;
            float var14 = (float)(var7 - var6.x);
            float var15 = (float)(var9 - var6.y);
            float var16 = (float)(var11 - var6.z);
            if (!(var14 * var14 + var15 * var15 + var16 * var16 > 9216.0F)) {
               int var17 = this.mc.level.getMaxLocalRawBrightness(this.f_af.set(var7, var9 + 0.3, var11));
               float var18 = Math.max(0.14F, (float)Math.pow(var17 / 15.0F, 1.1));
               this.f_ad = this.f_ad + (var18 - this.f_ad) * Math.min(1.0F, var3 * 4.0F);
               double var19 = Math.toRadians(var5.yRot());
               float var21 = (float)(-Math.cos(var19));
               float var22 = (float)(-Math.sin(var19));
               float var23 = -var14;
               float var24 = -var15;
               float var25 = -var16;
               float var26 = (float)Math.sqrt(var23 * var23 + var24 * var24 + var25 * var25);
               if (var26 < 0.001F) {
                  var26 = 1.0F;
               }

               var23 /= var26;
               var24 /= var26;
               var25 /= var26;
               this.f_B.a(var23 * 0.45F - var21 * 0.35F, 0.8F + var24 * 0.2F, var25 * 0.45F - var22 * 0.35F, var23, var24, var25);
               this.f_B.f_i = this.f_ad;
               this.f_B.f_j = 0.2F;
               float var27 = (float)Math.toRadians(var13);
               float var28 = this.f_s.get().floatValue() * 0.045F;
               this.f_B.a(this.f_C, this.f_A, var14, var15, var16, var27, var28);
               z();
               VertexConsumer var29 = com.duelsenjoyer.client.util.ImmediateRenderUtil.a(f_p);
               this.a(var29, 0, this.f_B.f_g);
               com.duelsenjoyer.client.util.ImmediateRenderUtil.a();
               var29 = com.duelsenjoyer.client.util.ImmediateRenderUtil.a(f_q);
               this.a(var29, var14, var16, (float)(this.b(var7, var9, var11) - var6.y), var28);
               this.a(var29, this.f_B.f_g, this.f_B.f_h);
               com.duelsenjoyer.client.util.ImmediateRenderUtil.a();
            }
         }
      }
   }

   private void a(VertexConsumer var1, int var2, int var3) {
      float[] var4 = this.f_B.f_b;
      int[] var5 = this.f_B.f_c;

      for (int var6 = var2; var6 < var3; var6++) {
         int var7 = var6 * 24;
         int var8 = this.f_B.f_e[var6];

         for (int var9 = 0; var9 < 6; var9++) {
            if ((var8 & 1 << var9) == 0) {
               for (int var10 = 0; var10 < 4; var10++) {
                  int var11 = com.duelsenjoyer.client.util.pet.PetC.a(var9, var10);
                  var1.addVertex(var4[var7 + var11 * 3], var4[var7 + var11 * 3 + 1], var4[var7 + var11 * 3 + 2]).setColor(var5[var7 + var9 * 4 + var10]);
               }
            }
         }
      }
   }

   private double b(double var1, double var3, double var5) {
      if (!this.e()) {
         return var3;
      }

      ClientLevel var7 = this.mc.level;
      MutableBlockPos var8 = this.f_af;

      for (int var9 = 0; var9 < 6; var9++) {
         var8.set(Mth.floor(var1), Mth.floor(var3) - var9, Mth.floor(var5));
         if (!var7.getBlockState(var8).getCollisionShape(var7, var8).isEmpty()) {
            double var10 = var7.getBlockState(var8).getCollisionShape(var7, var8).max(Axis.Y);
            return var8.getY() + var10;
         }
      }

      return var3 - 64.0;
   }

   private void a(VertexConsumer var1, float var2, float var3, float var4, float var5) {
      float var6 = (float)(this.f_F - (var4 + this.mc.gameRenderer.mainCamera().position().y));
      if (!(var6 > 5.0F)) {
         float var7 = this.f_C.f_aF * 1.25F * var5 * this.f_C.f_aw * this.f_A.f_aa;
         float var8 = 0.36F * (1.0F - Math.max(0.0F, var6) / 5.0F) * (0.5F + 0.5F * this.f_ad);
         if (!(var7 <= 0.01F) && !(var8 <= 0.01F)) {
            float var9 = var4 + 0.015F;
            int var10 = Math.round(var8 * 255.0F) << 24;
            byte var11 = 0;
            byte var12 = 16;
            float var13 = var2 + var7 * 0.55F;
            float var14 = var3;
            float var15 = var2 + var7;
            float var16 = var3;

            for (int var17 = 1; var17 <= var12; var17++) {
               double var18 = 6.283185307179586 * var17 / var12;
               float var20 = (float)Math.cos(var18);
               float var21 = (float)Math.sin(var18);
               float var22 = var2 + var20 * var7 * 0.55F;
               float var23 = var3 + var21 * var7 * 0.55F;
               float var24 = var2 + var20 * var7;
               float var25 = var3 + var21 * var7;
               var1.addVertex(var2, var9, var3).setColor(var10);
               var1.addVertex(var22, var9, var23).setColor(var10);
               var1.addVertex(var13, var9, var14).setColor(var10);
               var1.addVertex(var2, var9, var3).setColor(var10);
               var1.addVertex(var13, var9, var14).setColor(var10);
               var1.addVertex(var22, var9, var23).setColor(var10);
               var1.addVertex(var24, var9, var25).setColor(var11);
               var1.addVertex(var15, var9, var16).setColor(var11);
               var13 = var22;
               var14 = var23;
               var15 = var24;
               var16 = var25;
            }
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_D && this.f_u.get() && this.f_C != null && !this.y() && !(this.f_A.f_aa < 0.5F)) {
         String var2 = this.f_v.get();
         if (var2 == null || var2.isBlank()) {
            var2 = com.duelsenjoyer.client.Lang.a(this.f_C.f_al);
         }

         float var3 = var1.f_c;
         double var4 = Mth.lerp(var3, this.f_H, this.f_E);
         double var6 = Mth.lerp(var3, this.f_I, this.f_F);
         double var8 = Mth.lerp(var3, this.f_J, this.f_G);
         double var10 = this.f_C.f_aE * this.f_s.get() * 0.045 * this.f_C.f_aw + 0.25;
         if (this.e()) {
            var10 += 0.1;
         }

         com.duelsenjoyer.client.util.Render3DUtil.a(var2, new Vec3(var4, var6 + var10, var8), -1, 0.36F, false);
      }
   }

   public enum I_a {
      Cat,
      Corgi,
      Panda,
      RedPanda,
      Duckling,
      Bee,
      Capybara,
      Axolotl,
      AuroraFox,
      SynthCat,
      RainFrog,
      AutumnHedgehog,
      GlowJelly,
      SakuraBunny,
      HolidayPenguin,
      PumpkinBat,
      FireworkDragon,
      BeachCrab,
      StarWhale,
      CloudSheep,
      MatchTheme;

      @Override
      public String toString() {
         return this == MatchTheme ? "Match Theme" : com.duelsenjoyer.client.util.pet.PetB.f_a[this.ordinal()].f_al;
      }
   }
}
