package com.duelsenjoyer.client.module.render;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class PlayerTags extends com.duelsenjoyer.client.module.Module {
   private static PlayerTags f_m;
   private static final EquipmentSlot[] f_n = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private static final Comparator<PlayerTags.I_b> f_o = (var0, var1) -> Double.compare(var1.f_y, var0.f_y);
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.setting.SettingColor> f_C;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_F;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_G;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_H;
   private final com.duelsenjoyer.client.setting.Setting<PlayerTags.I_a> f_I;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_J;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_K;
   private final Map<Integer, PlayerTags.I_b> f_L = new HashMap<>();
   private final List<PlayerTags.I_b> f_M = new ArrayList<>();
   private ClientLevel f_N;
   private long f_O;
   private long f_P;
   private LivingEntity f_Q;
   private final ItemStack[] f_R = new ItemStack[6];

   public PlayerTags() {
      super(com.duelsenjoyer.client.module.Category.f_e, "player-tags", "Clean info cards above players: health, absorption, ping, distance, totem pops and gear.");
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_f.a();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.f_f.a("Look");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.f_f.a("Info");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.f_f.a("Gear");
      this.f_p = var1.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a().b("range").d("Maximum distance in blocks for a card.").a(Integer.valueOf(128)).a(8, 512).b(16, 256).a()
      );
      this.f_q = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("self").d("Also show your own card in third person.").a(false).a());
      this.f_r = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("mobs").d("Also show cards above mobs.").a(false).a());
      this.f_s = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("invisible").d("Also show cards above invisible players.").a(true).a());
      this.f_t = var1.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("through-walls").d("Show cards even when the player is behind blocks.").a(true).a());
      this.f_u = var2.a(new com.duelsenjoyer.client.setting.DoubleSetting.I_a().b("scale").d("Base size of the cards.").a(Double.valueOf(1.0)).a(0.4, 3.0).b(0.5, 2.0).a(2).c());
      this.f_v = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("distance-scaling").d("Cards get smaller the further away the player is.").a(true).a());
      this.f_w = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("min-scale")
            .d("Smallest size far away (x scale).")
            .a(Double.valueOf(0.55))
            .a(0.2, 1.0)
            .b(0.2, 1.0)
            .a(2)
            .a(() -> this.f_v.get())
            .c()
      );
      this.f_x = var2.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("max-scale")
            .d("Largest size up close (x scale).")
            .a(Double.valueOf(1.2))
            .a(1.0, 2.5)
            .b(1.0, 2.0)
            .a(2)
            .a(() -> this.f_v.get())
            .c()
      );
      this.f_y = var2.a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a().b("background").d("Opacity of the card background.").a(Integer.valueOf(72)).a(0, 100).b(0, 100).a()
      );
      this.f_z = var2.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("accent-line").d("Thin line in your theme colour along the card's top edge.").a(true).a());
      this.f_A = var2.a(new com.duelsenjoyer.client.setting.ColorSetting.I_a().b("name-color").d("Name colour of everyone else.").a(245, 245, 245, 255).a());
      this.f_B = var2.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("target-highlight")
            .d("Pulsing frame around the card of your current Kill Aura / Silent Aim target.")
            .a(true)
            .a()
      );
      this.f_C = var2.a(
         new com.duelsenjoyer.client.setting.ColorSetting.I_a().b("target-color").d("Colour of the target frame.").a(255, 77, 94, 255).a(() -> this.f_B.get()).a()
      );
      this.f_D = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("health-bar").d("Animated health bar with absorption.").a(true).a());
      this.f_E = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("health-number").d("Health + absorption as a number next to the name.").a(true).a());
      this.f_F = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("ping").d("Latency from the tab list.").a(true).a());
      this.f_G = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("distance").d("Distance to you in blocks.").a(true).a());
      this.f_H = var3.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("totem-pops").d("Counts how many totems the player popped (resets on death).").a(true).a());
      this.f_I = var4.a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("gear"))
                  .d("Which items are shown above the card."))
               .a(PlayerTags.I_a.All))
            .a()
      );
      this.f_J = var4.a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("durability")
            .d("Small coloured durability bars under the items.")
            .a(true)
            .a(() -> this.f_I.get() != PlayerTags.I_a.None)
            .a()
      );
      this.f_K = var4.a(
         new com.duelsenjoyer.client.setting.DoubleSetting.I_a()
            .b("gear-scale")
            .d("Size of the item icons.")
            .a(Double.valueOf(0.8))
            .a(0.4, 1.5)
            .b(0.4, 1.2)
            .a(2)
            .a(() -> this.f_I.get() != PlayerTags.I_a.None)
            .c()
      );
      this.f_j = false;
   }

   public static boolean a(Entity var0) {
      PlayerTags var1 = f_m;
      if (var1 != null && var1.i() && var0 instanceof LivingEntity var2 && var1.f_a.player != null && var1.a(var2)) {
         double var3 = var1.f_p.get().intValue();
         return var1.f_a.player.distanceToSqr(var2) <= var3 * var3;
      } else {
         return false;
      }
   }

   @Override
   public void g() {
      this.a();
   }

   @Override
   public void h() {
      this.a();
   }

   private void a() {
      this.f_L.clear();
      this.f_M.clear();
      this.f_N = null;
      this.f_O = 0L;
   }

   private boolean a(LivingEntity var1) {
      if (var1 == this.f_a.player) {
         return this.f_q.get();
      } else {
         return var1 instanceof Player ? !NickHider.a(var1) && !var1.isSpectator() && (this.f_s.get() || !var1.isInvisible()) : this.f_r.get() && var1 instanceof Mob;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      if (this.f_a.level != null && this.f_a.player != null) {
         if (this.f_a.level != this.f_N) {
            this.a();
            this.f_N = this.f_a.level;
         }

         this.f_P++;
         double var2 = (double)this.f_p.get().intValue() * this.f_p.get().intValue();

         for (Entity var5 : this.f_a.level.entitiesForRendering()) {
            if (var5 instanceof LivingEntity var6 && this.a(var6) && !(this.f_a.player.distanceToSqr(var6) > var2)) {
               PlayerTags.I_b var7 = this.f_L.get(var6.getId());
               if (var7 == null) {
                  var7 = new PlayerTags.I_b(var6);
                  this.f_L.put(var6.getId(), var7);
               }

               var7.f_a = var6;
               var7.f_b = this.f_P;
               this.a(var7, var6);
            }
         }

         Iterator var8 = this.f_L.values().iterator();

         while (var8.hasNext()) {
            PlayerTags.I_b var9 = (PlayerTags.I_b)var8.next();
            if (this.f_P - var9.f_b > 40L || var9.f_a.isRemoved() && this.f_P - var9.f_b > 5L) {
               var8.remove();
            }
         }
      }
   }

   private void a(PlayerTags.I_b var1, LivingEntity var2) {
      String var3 = var2 == this.f_a.player && StreamerMode.a(var2) ? StreamerMode.b().getString() : var2.getName().getString();
      if (var2 instanceof Player var4) {
         String var5 = NickHider.a(var4.getGameProfile().name());
         var3 = var5 == null ? var3 : var5;
      }

      var1.f_f = var3;
      var1.f_e = var2 instanceof Player var7 ? com.duelsenjoyer.client.util.BadgeManager.a(var7.getGameProfile().name()) : 0;
      var1.f_d = var2 instanceof Player var8 && com.duelsenjoyer.client.util.FriendsManager.a().b(var8);
      float var9 = var2.getHealth() + var2.getAbsorptionAmount();
      var1.f_g = this.f_E.get() ? a(var9) : "";
      var1.f_h = com.duelsenjoyer.client.util.Render2DUtil.d(var2.getHealth() / Math.max(1.0F, var2.getMaxHealth()));
      var1.f_i = this.f_G.get() && var2 != this.f_a.player ? Math.round(this.f_a.player.distanceTo(var2)) + "m" : "";
      var1.f_j = "";
      var1.f_k = -4934464;
      if (this.f_F.get() && var2 instanceof Player && this.f_a.getConnection() != null) {
         PlayerInfo var10 = this.f_a.getConnection().getPlayerInfo(var2.getUUID());
         if (var10 != null) {
            int var6 = var10.getLatency();
            var1.f_j = var6 + "ms";
            var1.f_k = var6 < 80 ? -9508960 : (var6 < 160 ? -11930 : -38037);
         }
      }

      int var11 = this.f_H.get() ? com.duelsenjoyer.client.module.social.PopCounter.a(var2.getUUID()) : 0;
      if (var11 != var1.f_n) {
         if (var1.f_n >= 0 && var11 > var1.f_n) {
            var1.f_v = 1.0F;
         }

         var1.f_n = var11;
         var1.f_o = var11 > 0 ? "×" + var11 : "";
      }

      if (var1.f_j.isEmpty()) {
         var1.f_l = var1.f_i;
      } else {
         var1.f_l = var1.f_i.isEmpty() ? var1.f_j : var1.f_j + "  ·  " + var1.f_i;
      }

      var1.f_m = var1.f_j.isEmpty() ? 0 : var1.f_k;
      var1.f_c = this.f_t.get() || var2 == this.f_a.player || this.f_a.player.hasLineOfSight(var2);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_a.level != null && this.f_a.player != null && !this.f_L.isEmpty()) {
         long var2 = System.nanoTime();
         float var4 = this.f_O == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_O) / 1.0E9F);
         this.f_O = var2;
         boolean var5 = this.f_a.options.getCameraType().isFirstPerson();
         this.f_Q = this.f_B.get() ? EspRenderHelper.a() : null;
         this.f_M.clear();

         for (PlayerTags.I_b var7 : this.f_L.values()) {
            LivingEntity var8 = var7.f_a;
            boolean var9 = !var8.isRemoved() && this.f_P - var7.f_b <= 1L && var7.f_c && (var8 != this.f_a.player || !var5);
            var7.f_p = com.duelsenjoyer.client.util.Render2DUtil.a(var7.f_p, var9 ? 1.0F : 0.0F, var9 ? 9.0F : 14.0F, var4);
            float var10 = Math.max(1.0F, var8.getMaxHealth());
            float var11 = Math.max(0.0F, Math.min(1.0F, var8.getHealth() / var10));
            float var12 = Math.max(0.0F, var8.getAbsorptionAmount() / var10);
            var7.f_q = com.duelsenjoyer.client.util.Render2DUtil.a(var7.f_q, var11, 12.0F, var4);
            var7.f_r = com.duelsenjoyer.client.util.Render2DUtil.a(var7.f_r, var12, 10.0F, var4);
            if (var11 >= var7.f_s) {
               var7.f_s = var7.f_q;
               var7.f_t = 0.0F;
            } else if ((var7.f_t += var4) > 0.35F) {
               var7.f_s = com.duelsenjoyer.client.util.Render2DUtil.a(var7.f_s, var11, 4.0F, var4);
            }

            var7.f_u = var8.hurtTime > 0 ? 1.0F : com.duelsenjoyer.client.util.Render2DUtil.a(var7.f_u, 0.0F, 6.0F, var4);
            var7.f_v = com.duelsenjoyer.client.util.Render2DUtil.a(var7.f_v, 0.0F, 2.5F, var4);
            if (!(var7.f_p < 0.02F)) {
               Vec3 var13 = var8.getPosition(var1.f_b);
               double[] var14 = com.duelsenjoyer.client.util.Render2DUtil.a(new Vec3(var13.x, var13.y + var8.getBbHeight() + 0.45, var13.z));
               if (var14 != null) {
                  var7.f_w = (float)var14[0];
                  var7.f_x = (float)var14[1];
                  var7.f_y = var14[2];
                  this.f_M.add(var7);
               }
            }
         }

         this.f_M.sort(f_o);

         for (PlayerTags.I_b var16 : this.f_M) {
            this.a(var1.f_a, var16);
         }
      }
   }

   private float a(double var1) {
      float var3 = this.f_u.get().floatValue();
      if (this.f_v.get()) {
         float var4 = (float)Math.sqrt(10.0 / Math.max(1.0, var1));
         var3 *= Math.max(this.f_w.get().floatValue(), Math.min(this.f_x.get().floatValue(), var4));
      }

      return var3;
   }

   private void a(GuiGraphicsExtractor var1, PlayerTags.I_b var2) {
      float var3 = var2.f_p;
      float var4 = this.a(var2.f_y) * (0.88F + 0.12F * com.duelsenjoyer.client.util.Render2DUtil.b(var3));
      Matrix3x2fStack var5 = var1.pose();
      var5.pushMatrix();
      var5.translate(var2.f_w, var2.f_x + (1.0F - var3) * 4.0F);
      var5.scale(var4, var4);
      float var6 = 6.0F;
      float var7 = 5.0F;
      boolean var8 = var2.f_d && com.duelsenjoyer.client.util.FriendsManager.i();
      float var9 = (var8 ? 7.0F : 0.0F) + (var2.f_e > 0 ? 12.0F : 0.0F);
      int var10 = com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_f);
      int var11 = var2.f_g.isEmpty() ? 0 : com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_g);
      float var12 = 0.72F;
      String var13 = var2.f_l;
      float var14 = var13.isEmpty() ? 0.0F : com.duelsenjoyer.client.util.Render2DUtil.a(var13) * var12;
      float var15 = var2.f_o.isEmpty() ? 0.0F : com.duelsenjoyer.client.util.Render2DUtil.a(var2.f_o) * var12 + 9.0F;
      float var16 = var9 + var10 + (var11 > 0 ? 5.0F + var11 : 0.0F);
      boolean var17 = this.f_D.get();
      float var18 = Math.max(50.0F, Math.max(var16, var14) + 12.0F);
      float var19 = 14.0F + (var14 > 0.0F ? 7.0F : 0.0F) + (var17 ? 4.0F : 0.0F);
      float var20 = -var18 / 2.0F;
      float var21 = var18 / 2.0F;
      float var22 = 0.0F;
      float var23 = -var19;
      float var24 = 5.0F;
      float var25 = this.f_y.get().intValue() / 100.0F;
      boolean var26 = this.f_Q != null && var2.f_a == this.f_Q;
      int var27 = this.f_C.get().b() | 0xFF000000;
      if (var25 > 0.0F) {
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var20, var23, var21, var22, 5.0F, 0.3F * var25 * var3);
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var20, var23, var21, var22, var24, com.duelsenjoyer.client.util.Render2DUtil.a(com.duelsenjoyer.client.util.Render2DUtil.b(), 0.85F * var25 * var3)
         );
      }

      if (var2.f_u > 0.01F) {
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var20, var23, var21, var22, var24, com.duelsenjoyer.client.util.Render2DUtil.a(-50354, 0.18F * var2.f_u * var3));
      }

      int var28 = var26 ? var27 : (var2.f_d && com.duelsenjoyer.client.util.FriendsManager.c() ? com.duelsenjoyer.client.util.FriendsManager.b() : -1);
      float var29 = var26 ? 0.55F + 0.45F * EspRenderHelper.b() : (var2.f_d ? 0.45F : 0.07F);
      if (var26) {
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, 0.0F, (var23 + var22) / 2.0F, var18 * 0.75F, com.duelsenjoyer.client.util.Render2DUtil.a(var27, 0.16F * var3));
      }

      com.duelsenjoyer.client.util.Render2DUtil.a(var1, var20, var23, var21, var22, var24, var26 ? 1.0F : 0.6F, com.duelsenjoyer.client.util.Render2DUtil.a(var28, var29 * var3));
      if (var2.f_v > 0.01F) {
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, var20 - 1.5F, var23 - 1.5F, var21 + 1.5F, var22 + 1.5F, var24 + 1.5F, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-15043, var2.f_v * var3)
         );
      }

      if (this.f_z.get()) {
         int var30 = var2.f_d && com.duelsenjoyer.client.util.FriendsManager.e() ? com.duelsenjoyer.client.util.FriendsManager.d() : com.duelsenjoyer.client.theme.ThemeManager.k();
         float var31 = Math.min(18.0F, var18 * 0.3F);
         com.duelsenjoyer.client.util.Render2DUtil.a(
            var1, -var31 / 2.0F, var23 - 0.5F, var31 / 2.0F, var23 + 1.0F, 0.75F, com.duelsenjoyer.client.util.Render2DUtil.b(var30 | 0xFF000000, 0.95F * var3)
         );
      }

      float var41 = -var16 / 2.0F;
      float var43 = var23 + 4.0F;
      if (var8) {
         int var32 = com.duelsenjoyer.client.util.FriendsManager.b();
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var41 + 2.5F, var43 + 3.5F, 5.0F, com.duelsenjoyer.client.util.Render2DUtil.a(var32, 0.45F * var3));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var41 + 2.5F, var43 + 3.5F, 2.0F, com.duelsenjoyer.client.util.Render2DUtil.b(var32 | 0xFF000000, var3));
         var41 += 7.0F;
      }

      if (var2.f_e > 0) {
         var1.text(
            this.f_a.font, com.duelsenjoyer.client.util.BadgeManager.a(var2.f_e), Math.round(var41), Math.round(var43), com.duelsenjoyer.client.util.Render2DUtil.a(-1, var3), false
         );
         var41 += 12.0F;
      }

      int var44 = var2.f_d && com.duelsenjoyer.client.util.FriendsManager.e() ? com.duelsenjoyer.client.util.FriendsManager.d() : this.f_A.get().b();
      if (var2.f_e == 2 && com.duelsenjoyer.client.module.social.Badges.c()) {
         float var33 = var41;

         for (int var34 = 0; var34 < var2.f_f.length(); var34++) {
            String var35 = var2.f_f.substring(var34, var34 + 1);
            com.duelsenjoyer.client.util.Render2DUtil.b(
               var1, var35, var33, var43, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.b(com.duelsenjoyer.client.util.BadgeManager.a(var34 * 0.075F), var3)
            );
            var33 += com.duelsenjoyer.client.util.Render2DUtil.a(var35);
         }
      } else {
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var2.f_f, var41, var43, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.b(var44 | 0xFF000000, var3));
      }

      var41 += var10;
      if (var11 > 0) {
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var2.f_g, var41 + 5.0F, var43, 1.0F, com.duelsenjoyer.client.util.Render2DUtil.b(var2.f_h, var3));
      }

      if (var14 > 0.0F) {
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var13, -var14 / 2.0F, var43 + 10.0F, var12, com.duelsenjoyer.client.util.Render2DUtil.a(-6514261, var3));
         if (var2.f_m != 0) {
            com.duelsenjoyer.client.util.Render2DUtil.a(var1, -var14 / 2.0F - 3.5F, var43 + 12.5F, 1.3F, com.duelsenjoyer.client.util.Render2DUtil.b(var2.f_m, var3));
         }
      }

      if (var17) {
         float var45 = var20 + 6.0F;
         float var47 = var21 - 6.0F;
         float var49 = var22 - 5.0F;
         float var36 = var22 - 3.2F;
         float var37 = var47 - var45;
         float var38 = var36 - var49;
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, var45, var49, var47, var36, var38 / 2.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-1, 0.08F * var3));
         float var39 = Math.min(1.0F, var2.f_s);
         if (var39 > var2.f_q + 0.002F) {
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1, var45, var49, var45 + Math.max(var38, var37 * var39), var36, var38 / 2.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-6938, 0.6F * var3)
            );
         }

         if (var2.f_q > 0.002F) {
            int var40 = com.duelsenjoyer.client.util.Render2DUtil.d(var2.f_q);
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1,
               var45,
               var49,
               var45 + Math.max(var38, var37 * Math.min(1.0F, var2.f_q)),
               var36,
               var38 / 2.0F,
               com.duelsenjoyer.client.util.Render2DUtil.b(var40, var3)
            );
         }

         if (var2.f_r > 0.002F) {
            com.duelsenjoyer.client.util.Render2DUtil.a(
               var1,
               var45,
               var49 - 1.4F,
               var45 + Math.max(var38, var37 * Math.min(1.0F, var2.f_r)),
               var49 - 0.4F,
               0.5F,
               com.duelsenjoyer.client.util.Render2DUtil.a(-15043, var3)
            );
         }
      }

      if (var15 > 0.0F) {
         float var46 = var21 + 3.0F + var15 / 2.0F;
         float var48 = (var23 + var22) / 2.0F;
         float var50 = 1.0F + 0.28F * com.duelsenjoyer.client.util.Render2DUtil.b(var2.f_v);
         var5.pushMatrix();
         var5.translate(var46, var48);
         var5.scale(var50, var50);
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, 0.0F, 0.0F, var15, com.duelsenjoyer.client.util.Render2DUtil.a(-15043, (0.18F + 0.35F * var2.f_v) * var3));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, -var15 / 2.0F, -5.0F, var15 / 2.0F, 5.0F, 5.0F, com.duelsenjoyer.client.util.Render2DUtil.a(-14016760, 0.9F * var3));
         com.duelsenjoyer.client.util.Render2DUtil.a(var1, -var15 / 2.0F, -5.0F, var15 / 2.0F, 5.0F, 5.0F, 0.6F, com.duelsenjoyer.client.util.Render2DUtil.a(-15043, 0.75F * var3));
         com.duelsenjoyer.client.util.Render2DUtil.b(var1, var2.f_o, -var15 / 2.0F + 4.5F, -2.6F, var12, com.duelsenjoyer.client.util.Render2DUtil.a(-10645, var3));
         var5.popMatrix();
      }

      if (this.f_I.get() != PlayerTags.I_a.None && var3 > 0.4F) {
         this.a(var1, var2.f_a, var23 - 3.0F);
      }

      var5.popMatrix();
   }

   private void a(GuiGraphicsExtractor var1, LivingEntity var2, float var3) {
      PlayerTags.I_a var4 = this.f_I.get();
      ItemStack[] var5 = this.f_R;
      int var6 = 0;
      if (var4 == PlayerTags.I_a.Hands || var4 == PlayerTags.I_a.All) {
         var5[var6++] = var2.getMainHandItem();
      }

      if (var4 == PlayerTags.I_a.Armor || var4 == PlayerTags.I_a.All) {
         for (EquipmentSlot var10 : f_n) {
            var5[var6++] = var2.getItemBySlot(var10);
         }
      }

      if (var4 == PlayerTags.I_a.Hands || var4 == PlayerTags.I_a.All) {
         var5[var6++] = var2.getOffhandItem();
      }

      int var17 = 0;

      for (int var18 = 0; var18 < var6; var18++) {
         if (!var5[var18].isEmpty()) {
            var5[var17++] = var5[var18];
         }
      }

      if (var17 != 0) {
         float var19 = this.f_K.get().floatValue();
         float var20 = 17.0F;
         float var21 = var17 * var20;
         Matrix3x2fStack var11 = var1.pose();
         var11.pushMatrix();
         var11.translate(0.0F, var3);
         var11.scale(var19, var19);
         float var12 = -var21 / 2.0F;

         for (int var13 = 0; var13 < var17; var13++) {
            ItemStack var14 = var5[var13];
            int var15 = Math.round(var12 + 0.5F);
            var1.item(var14, var15, -19);
            if (var14.getCount() > 1) {
               String var16 = String.valueOf(var14.getCount());
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, var16, var15 + 17 - com.duelsenjoyer.client.util.Render2DUtil.a(var16), -10.0F, -1);
            }

            if (this.f_J.get() && var14.isBarVisible()) {
               float var22 = var14.getBarWidth() / 13.0F;
               com.duelsenjoyer.client.util.Render2DUtil.a(var1, var15 + 2.0F, -2.6F, var15 + 14.0F, -1.0F, 0.8F, -1342177280);
               com.duelsenjoyer.client.util.Render2DUtil.a(
                  var1, var15 + 2.0F, -2.6F, var15 + 2.0F + Math.max(1.6F, 12.0F * var22), -1.0F, 0.8F, var14.getBarColor() | 0xFF000000
               );
            }

            var12 += var20;
            var5[var13] = null;
         }

         var11.popMatrix();
      }
   }

   private static String a(float var0) {
      float var1 = Math.round(var0 * 2.0F) / 2.0F;
      return var1 == (int)var1 ? String.valueOf((int)var1) : String.format(Locale.ROOT, "%.1f", var1);
   }

   public enum I_a {
      None,
      Hands,
      Armor,
      All;

      @Override
      public String toString() {
         return this == Hands ? "Hands" : (this == Armor ? "Armor" : (this == All ? "Hands + Armor" : "None"));
      }
   }

   private static final class I_b {
      LivingEntity f_a;
      long f_b;
      boolean f_c = true;
      boolean f_d;
      int f_e;
      String f_f = "";
      String f_g = "";
      int f_h = -1;
      String f_i = "";
      String f_j = "";
      int f_k;
      String f_l = "";
      int f_m;
      int f_n = -1;
      String f_o = "";
      float f_p;
      float f_q;
      float f_r;
      float f_s;
      float f_t;
      float f_u;
      float f_v;
      float f_w;
      float f_x;
      double f_y;

      I_b(LivingEntity var1) {
         this.f_a = var1;
         float var2 = Math.max(1.0F, var1.getMaxHealth());
         this.f_q = Math.min(1.0F, var1.getHealth() / var2);
         this.f_s = this.f_q;
         this.f_r = var1.getAbsorptionAmount() / var2;
      }
   }
}
