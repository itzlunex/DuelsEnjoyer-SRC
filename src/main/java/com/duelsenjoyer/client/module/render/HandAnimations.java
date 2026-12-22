package com.duelsenjoyer.client.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Matrix4f;

public final class HandAnimations extends com.duelsenjoyer.client.module.Module {
   private static HandAnimations f_m;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final HandAnimations.I_a[] f_t = new HandAnimations.I_a[2];

   public HandAnimations() {
      super(
         com.duelsenjoyer.client.module.Category.f_e,
         "hand-animations",
         "Hand Animations",
         "Slows the hand swing down (mining and hitting) and lets you move, rotate and scale your hands and items in the hand editor. Only visual."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Main Hand");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Offhand");
      this.f_s = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("open-editor")
            .c("Open Hand Editor")
            .d("Click to open the hand editor: position, rotation and scale of both hands with a live preview.")
            .a(false)
            .a(var1x -> {
               if (var1x) {
                  this.f_a.execute(() -> {
                     this.w().e(false);
                     if (this.f_a.player != null) {
                        this.f_a.gui.setScreen(new com.duelsenjoyer.client.gui.HandEditorPanel(this.f_a.gui.screen(), this));
                     }
                  });
               }
            })
            .a()
      );
      this.f_n = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("slow-swing")
            .d("Plays the swing animation slower and smoother when you mine or hit. The real attack and mining speed stay the same.")
            .a(true)
            .a()
      );
      this.f_o = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("swing-duration")
            .d("Length of one swing in ticks. 6 = vanilla, higher = slower. Haste and items with their own swing speed are scaled along.")
            .a(Integer.valueOf(14))
            .a(2, 40)
            .b(4, 30)
            .a(this.f_n::get)
            .a()
      );
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("no-equip-animation")
            .d("The new item is in your hand instantly when you switch slots (no lowering and raising).")
            .a(false)
            .a()
      );
      this.f_q = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("no-hand-bob")
            .d("Your hand does not bob while you walk (the camera still does, if view bobbing is on).")
            .a(false)
            .a()
      );
      this.f_r = var1.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("move-empty-hand")
            .d("The position, rotation and scale also move your bare arm when you hold nothing.")
            .a(true)
            .a()
      );
      this.f_t[0] = new HandAnimations.I_a(var2, "main");
      this.f_t[1] = new HandAnimations.I_a(var3, "off");
      this.f_j = false;
   }

   private com.duelsenjoyer.client.setting.Setting<Boolean> w() {
      return this.f_s;
   }

   public static HandAnimations a() {
      return f_m;
   }

   public HandAnimations.I_a a(int var1) {
      return this.f_t[var1];
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> b() {
      return this.f_n;
   }

   public com.duelsenjoyer.client.setting.Setting<Integer> c() {
      return this.f_o;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> d() {
      return this.f_p;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> e() {
      return this.f_q;
   }

   public com.duelsenjoyer.client.setting.Setting<Boolean> t() {
      return this.f_r;
   }

   public static int a(LivingEntity var0, int var1) {
      HandAnimations var2 = f_m;
      return var2 != null && var0 == Minecraft.getInstance().player && var2.i() && var2.f_n.get()
         ? Math.max(1, Math.round(var1 * var2.f_o.get() / 6.0F))
         : var1;
   }

   public static boolean u() {
      HandAnimations var0 = f_m;
      return var0 != null && var0.i() && var0.f_p.get();
   }

   public static boolean v() {
      HandAnimations var0 = f_m;
      return var0 != null && var0.i() && var0.f_q.get();
   }

   public static void a(InteractionHand var0, PoseStack var1, boolean var2) {
      HandAnimations var3 = f_m;
      if (var3 != null && var3.i() && (!var2 || var3.f_r.get())) {
         HandAnimations.I_a var4 = var3.f_t[var0 == InteractionHand.MAIN_HAND ? 0 : 1];
         if (!var4.a()) {
            var1.translate(var4.f_a.get().floatValue(), var4.f_b.get().floatValue(), var4.f_c.get().floatValue());
            float var5 = var4.f_d.get().floatValue();
            float var6 = var4.f_e.get().floatValue();
            float var7 = var4.f_f.get().floatValue();
            if (var5 != 0.0F) {
               var1.mulPose(new Matrix4f().rotation(Axis.XP.rotationDegrees(var5)));
            }

            if (var6 != 0.0F) {
               var1.mulPose(new Matrix4f().rotation(Axis.YP.rotationDegrees(var6)));
            }

            if (var7 != 0.0F) {
               var1.mulPose(new Matrix4f().rotation(Axis.ZP.rotationDegrees(var7)));
            }

            float var8 = var4.f_g.get().floatValue();
            if (var8 != 1.0F) {
               var1.scale(var8, var8, var8);
            }
         }
      }
   }

   public static final class I_a {
      public final com.duelsenjoyer.client.setting.Setting<Double> f_a;
      public final com.duelsenjoyer.client.setting.Setting<Double> f_b;
      public final com.duelsenjoyer.client.setting.Setting<Double> f_c;
      public final com.duelsenjoyer.client.setting.Setting<Double> f_d;
      public final com.duelsenjoyer.client.setting.Setting<Double> f_e;
      public final com.duelsenjoyer.client.setting.Setting<Double> f_f;
      public final com.duelsenjoyer.client.setting.Setting<Double> f_g;

      I_a(com.duelsenjoyer.client.setting.SettingGroup var1, String var2) {
         this.f_a = a(var1, var2 + "-x", "Position X", "Moves the hand left (-) or right (+).");
         this.f_b = a(var1, var2 + "-y", "Position Y", "Moves the hand down (-) or up (+).");
         this.f_c = a(var1, var2 + "-z", "Position Z", "Moves the hand towards you (+) or away (-).");
         this.f_d = b(var1, var2 + "-rot-x", "Rotation X", "Tilts the item forwards / backwards.");
         this.f_e = b(var1, var2 + "-rot-y", "Rotation Y", "Turns the item left / right.");
         this.f_f = b(var1, var2 + "-rot-z", "Rotation Z", "Rolls the item sideways.");
         this.f_g = var1.a(
            new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
               .b(var2 + "-scale")
               .c("Scale")
               .d("Size of the item in this hand. 1 = vanilla.")
               .a(Double.valueOf(1.0))
               .a(0.1, 3.0)
               .b(0.2, 2.0)
               .a(2)
               .c()
         );
      }

      private static com.duelsenjoyer.client.setting.Setting<Double> a(com.duelsenjoyer.client.setting.SettingGroup var0, String var1, String var2, String var3) {
         return var0.a(new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b(var1).c(var2).d(var3).a(Double.valueOf(0.0)).a(-2.0, 2.0).b(-1.0, 1.0).a(2).c());
      }

      private static com.duelsenjoyer.client.setting.Setting<Double> b(com.duelsenjoyer.client.setting.SettingGroup var0, String var1, String var2, String var3) {
         return var0.a(new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b(var1).c(var2).d(var3).a(Double.valueOf(0.0)).a(-180.0, 180.0).b(-180.0, 180.0).a(0).c());
      }

      public boolean a() {
         return this.f_a.get() == 0.0
            && this.f_b.get() == 0.0
            && this.f_c.get() == 0.0
            && this.f_d.get() == 0.0
            && this.f_e.get() == 0.0
            && this.f_f.get() == 0.0
            && this.f_g.get() == 1.0;
      }

      public void b() {
         this.f_a.f();
         this.f_b.f();
         this.f_c.f();
         this.f_d.f();
         this.f_e.f();
         this.f_f.f();
         this.f_g.f();
      }

      public void a(HandAnimations.I_a var1) {
         this.f_a.e(-var1.f_a.get());
         this.f_b.e(var1.f_b.get());
         this.f_c.e(var1.f_c.get());
         this.f_d.e(var1.f_d.get());
         this.f_e.e(-var1.f_e.get());
         this.f_f.e(-var1.f_f.get());
         this.f_g.e(var1.f_g.get());
      }
   }
}
