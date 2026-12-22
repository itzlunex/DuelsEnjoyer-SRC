package com.duelsenjoyer.client.module.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.phys.AABB;

public final class AntiMace extends com.duelsenjoyer.client.module.Module {
   private static AntiMace f_m;
   private final com.duelsenjoyer.client.setting.RangeSetting f_n;
   private double f_o = 300.0;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t;
   private final com.duelsenjoyer.client.setting.Setting<AntiMace.I_a> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_A;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B;
   private final Object f_C = new Object();
   private AntiMace.I_b f_D = AntiMace.I_b.Idle;
   private Player f_E;
   private int f_F = -1;
   private boolean f_G;
   private long f_H;
   private int f_I;
   private int f_J = -1;
   private InteractionHand f_K;
   private int f_L = -1;
   private int f_M = -1;
   private int f_N = -1;
   private long f_O;
   private int f_P = -1;
   private Item f_Q;

   public AntiMace() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "anti-mace",
         "Anti Mace",
         "Raises your shield right before a falling enemy's mace smash lands, so it hits the shield. Only works while you stand on the ground; in the air it does nothing."
      );
      f_m = this;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Shield");
      com.duelsenjoyer.client.setting.SettingGroup var3 = this.settings.createGroup("Conditions");
      com.duelsenjoyer.client.setting.SettingGroup var4 = this.settings.createGroup("Feedback");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("lead-time")
            .title("Lead time")
            .description(
               "How long before the predicted hit the shield goes up (random inside the span for each threat). It must cover the shield's raise time (250 ms for a vanilla shield, read from the item) -- lower values are raised to that + 50 ms automatically."
            )
            .defaultValue(280.0, 340.0)
            .range(100.0, 1000.0)
            .sliderRange(150.0, 700.0)
            .unit("ms")
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("ping-compensation")
            .title("Add ping")
            .description("Adds your ping to the lead time, so the shield is already up on the server when the hit arrives. Leave on.")
            .defaultValue(true)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("reach")
            .title("Attacker reach")
            .description("Distance from the attacker's eyes to your hitbox at which the hit is expected. 3 = vanilla; raise it against reach / hitbox cheaters.")
            .defaultValue(Double.valueOf(3.5))
            .range(2.5, 6.0)
            .sliderRange(2.5, 6.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("watch-range")
            .title("Watch range")
            .description("Players further away than this (blocks) are ignored.")
            .defaultValue(Double.valueOf(40.0))
            .range(8.0, 80.0)
            .sliderRange(8.0, 80.0)
            .decimalPlaces(0)
            .build()
      );
      this.f_s = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-mace")
            .title("Only mace holders")
            .description("Only react to players holding a mace. Off = any enemy falling onto you (catches a last-moment switch to the mace).")
            .defaultValue(true)
            .build()
      );
      this.f_t = var1.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-hold")
            .title("Max hold (ms)")
            .description("Lowers the shield after this long even if the hit never came.")
            .defaultValue(Integer.valueOf(1500))
            .range(300, 5000)
            .sliderRange(300, 3000)
            .step(50)
            .build()
      );
      this.f_u = var2.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("source"))
                     .title("Take shield from"))
                  .description(
                     "Only hands = only a shield already in your main hand or offhand. Hotbar = may switch to a hotbar shield (number key). Hotbar + inventory = same as Hotbar: a shield in the inventory cannot be reached without opening it, and with it open the shield cannot be raised. The offhand is never emptied, so Auto Totem's totem stays there."
                  ))
               .defaultValue(AntiMace.I_a.Hotbar))
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("switch-back").title("Switch back").description("Afterwards go back to the slot / item you held before.").defaultValue(true).build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("auto-face")
            .title("Face the attacker")
            .description("Silently turns your head toward the attacker while blocking (a shield only blocks from the front). Your camera does not move.")
            .defaultValue(true)
            .build()
      );
      this.f_x = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("stun-slam")
            .title("Stun slam protection")
            .description("Falling enemy with an axe (shield-disable + mace combo) or your shield is disabled: hold a totem in your main hand instead of the shield.")
            .defaultValue(true)
            .build()
      );
      this.f_y = var3.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("only-low-health")
            .title("Only at low health")
            .description("Only react when your health is at or below the value below.")
            .defaultValue(false)
            .build()
      );
      this.f_z = var3.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("health")
            .title("Health")
            .description("Health limit (with absorption, 20 = full).")
            .defaultValue(Double.valueOf(16.0))
            .range(1.0, 36.0)
            .sliderRange(1.0, 20.0)
            .decimalPlaces(0)
            .visible(this.f_y::get)
            .build()
      );
      this.f_A = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("sound").title("Sound cue").description("Plays a short sound (only for you) when the shield goes up.").defaultValue(true).build()
      );
      this.f_B = var4.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("highlight")
            .title("Highlight attacker")
            .description("Draws a box in your theme color around the attacker while blocking.")
            .defaultValue(true)
            .build()
      );
      this.chatFeedback = false;
   }

   public static boolean a() {
      return f_m != null && f_m.isActive() && f_m.f_D != AntiMace.I_b.Idle;
   }

   @Override
   public void onDeactivate() {
      this.c();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         this.g(var2);
         CrystalDamageTracker.a();
         if (!var2.isSpectator() && var2.isAlive() && var2.onGround()) {
            int var3 = CombatHelper.c(this.c(var2));
            if (this.f_D == AntiMace.I_b.Idle && this.f_E == null) {
               this.f_o = this.f_n.randomDouble();
            }

            double var4 = Math.max(this.f_o, var3 * 50 + 50) + (this.f_p.get() ? com.duelsenjoyer.client.util.RotationUtil.v() * 50.0 : 0.0);
            int var6 = Math.min(80, (int)Math.ceil(var4 / 50.0) + 4);
            this.a(var2, var6);
            switch (this.f_D) {
               case Idle:
                  if (this.f_E != null && this.f_F * 50.0 <= var4 && this.b()) {
                     com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 95, 2);
                     this.a(var2);
                  }
                  break;
               case Shield:
               case Totem:
                  this.a(var2, var4);
            }

            if (this.f_D != AntiMace.I_b.Idle) {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 95, 2);
            } else {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
            }
         } else {
            if (this.f_D != AntiMace.I_b.Idle) {
               this.c();
            } else {
               com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
            }

            this.f_E = null;
         }
      }
   }

   private boolean b() {
      return !this.f_y.get() || CrystalDamageTracker.d() <= this.f_z.get();
   }

   private void a(LocalPlayer var1, int var2) {
      this.f_E = null;
      this.f_F = -1;
      double var3 = this.f_q.get() * this.f_q.get();
      double var5 = this.f_r.get() * this.f_r.get();
      AABB var7 = var1.getBoundingBox();
      double var8 = var1.getDeltaMovement().x;
      double var10 = var1.getDeltaMovement().z;

      for (Player var13 : this.mc.level.players()) {
         if (var13 != var1
            && var13.isAlive()
            && !var13.isSpectator()
            && !var13.isFallFlying()
            && !var13.getAbilities().flying
            && !com.duelsenjoyer.client.util.FriendsManager.a().b(var13)
            && !(var13.distanceToSqr(var1) > var5)) {
            ItemStack var14 = var13.getMainHandItem();
            boolean var15 = var14.is(Items.MACE);
            boolean var16 = a(var14);
            if (!this.f_s.get() || var15 || var16 && this.f_x.get()) {
               int var17 = this.a(var13, var7, var8, var10, var2, var3);
               if (var17 >= 0 && (this.f_F < 0 || var17 < this.f_F)) {
                  this.f_F = var17;
                  this.f_E = var13;
                  this.f_G = var16 && !var15;
               }
            }
         }
      }
   }

   private static boolean a(ItemStack var0) {
      Weapon var1 = var0.isEmpty() ? null : (Weapon)var0.get(DataComponents.WEAPON);
      return var1 != null && var1.disableBlockingForSeconds() > 0.0F;
   }

   private int a(Player var1, AABB var2, double var3, double var5, int var7, double var8) {
      double var10 = var1.getX();
      double var12 = var1.getY();
      double var14 = var1.getZ();
      double var16 = var10 - var1.xo;
      double var18 = var12 - var1.yo;
      double var20 = var14 - var1.zo;
      if (var1.onGround() && var18 >= 0.0) {
         return -1;
      }

      double var22 = var1.getEyeHeight();
      double var24 = CrystalDamageTracker.b(var1);

      for (int var26 = 0; var26 <= var7; var26++) {
         if (var18 >= 0.0) {
            var24 = var12;
         }

         double var27 = var24 - var12;
         double var29 = var3 * var26;
         double var31 = var5 * var26;
         double var33 = var10;
         double var35 = var12 + var22;
         double var37 = var14;
         if (var18 < 0.0 && var27 > 1.5) {
            double var39 = Mth.clamp(var33, var2.minX + var29, var2.maxX + var29) - var33;
            double var41 = Mth.clamp(var35, var2.minY, var2.maxY) - var35;
            double var43 = Mth.clamp(var37, var2.minZ + var31, var2.maxZ + var31) - var37;
            if (var39 * var39 + var41 * var41 + var43 * var43 <= var8) {
               return var26;
            }
         }

         if (var18 < 0.0 && var35 < var2.minY - 0.5) {
            return -1;
         }

         var10 += var16;
         var12 += var18;
         var14 += var20;
         var18 = (var18 - 0.08) * 0.98;
      }

      return -1;
   }

   private void a(LocalPlayer var1) {
      this.f_H = System.nanoTime();
      this.f_I = 0;
      this.f_J = -1;
      boolean var2 = this.f_x.get() && this.f_G;
      if (!var2 && this.d(var1)) {
         float[] var3 = this.b(var1);
         if (this.f_w.get()) {
            com.duelsenjoyer.client.util.RotationUtil.a(this.f_C, var3[0], var3[1], 90, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a);
         }

         if (CombatHelper.a(this, this.f_K, this.f_w.get(), var3[0], var3[1])) {
            this.f_D = AntiMace.I_b.Shield;
            this.d();
            return;
         }

         this.f(var1);
      }

      if (this.f_x.get() && this.e(var1)) {
         this.f_D = AntiMace.I_b.Totem;
         this.d();
      }
   }

   private void a(LocalPlayer var1, double var2) {
      long var4 = (System.nanoTime() - this.f_H) / 1000000L;
      boolean var6 = this.f_E != null && this.f_F * 50.0 <= var2 + 150.0;
      this.f_I = var6 ? 0 : this.f_I + 1;
      if (this.f_J >= 0) {
         this.f_J++;
      }

      if (this.f_I < 3 && this.f_J < 2 && var4 <= this.f_t.get().intValue()) {
         if (this.f_D == AntiMace.I_b.Shield) {
            if (!CombatHelper.a(this.f_K)) {
               ItemStack var7 = var1.getItemInHand(this.f_K);
               if (CombatHelper.b(var7)) {
                  float[] var8 = this.b(var1);
                  CombatHelper.a(this, this.f_K, this.f_w.get(), var8[0], var8[1]);
               } else if (this.f_x.get()) {
                  CombatHelper.b(this);
                  com.duelsenjoyer.client.util.RotationUtil.a(this.f_C);
                  this.f(var1);
                  this.f_D = this.e(var1) ? AntiMace.I_b.Totem : AntiMace.I_b.Idle;
                  return;
               }
            }

            if (this.f_w.get() && this.f_E != null) {
               float[] var9 = this.b(var1);
               com.duelsenjoyer.client.util.RotationUtil.a(this.f_C, var9[0], var9[1], 90, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a);
            }
         } else if (this.f_D == AntiMace.I_b.Totem && !MaceHelper.a(var1.getMainHandItem())) {
            this.e(var1);
         }
      } else {
         this.c();
      }
   }

   private void c() {
      LocalPlayer var1 = this.mc.player;
      CombatHelper.b(this);
      com.duelsenjoyer.client.util.RotationUtil.a(this.f_C);
      if (var1 != null && this.f_D != AntiMace.I_b.Idle) {
         this.f(var1);
      }

      this.f_D = AntiMace.I_b.Idle;
      com.duelsenjoyer.client.util.CombatTimingUtil.a(this);
      this.f_K = null;
      this.f_L = -1;
      this.f_P = -1;
      this.f_Q = null;
   }

   private float[] b(LocalPlayer var1) {
      return this.f_E == null
         ? new float[]{var1.getYRot(), var1.getXRot()}
         : com.duelsenjoyer.client.util.RotationUtil.a(var1.getEyePosition(), this.f_E.getBoundingBox().getCenter());
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (this.f_D == AntiMace.I_b.Shield && var1.f_a instanceof ClientboundSoundPacket var2 && var2.getSound().value() == SoundEvents.SHIELD_BLOCK.value()) {
         double var9 = var2.getX();
         double var5 = var2.getY();
         double var7 = var2.getZ();
         this.mc.execute(() -> {
            LocalPlayer var7x = this.mc.player;
            if (var7x != null && var7x.distanceToSqr(var9, var5, var7) < 4.0 && this.f_J < 0) {
               this.f_J = 0;
            }
         });
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_B.get() && this.f_D != AntiMace.I_b.Idle && this.f_E != null) {
         int var2 = com.duelsenjoyer.client.theme.ThemeManager.k() | 0xFF000000;
         com.duelsenjoyer.client.util.Render3DUtil.a(com.duelsenjoyer.client.util.Render3DUtil.a(this.f_E, var1.f_c), com.duelsenjoyer.client.theme.ThemeManager.a(var2, 64), var2, 2.0F, true);
      }
   }

   private void d() {
      if (this.f_A.get()) {
         this.mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_BELL, 1.7F));
      }
   }

   private ItemStack c(LocalPlayer var1) {
      Inventory var2 = var1.getInventory();
      if (CombatHelper.a(var1.getOffhandItem())) {
         return var1.getOffhandItem();
      }

      if (CombatHelper.a(var1.getMainHandItem())) {
         return var1.getMainHandItem();
      }

      for (int var3 = 0; var3 < 36; var3++) {
         if (CombatHelper.a(var2.getItem(var3))) {
            return var2.getItem(var3);
         }
      }

      return ItemStack.EMPTY;
   }

   private boolean d(LocalPlayer var1) {
      Inventory var2 = var1.getInventory();
      if (CombatHelper.b(var1.getOffhandItem())) {
         this.f_K = InteractionHand.OFF_HAND;
         return true;
      }

      if (CombatHelper.b(var1.getMainHandItem())) {
         this.f_K = InteractionHand.MAIN_HAND;
         return true;
      }

      if (this.f_u.get() != AntiMace.I_a.Hands && this.mc.gui.screen() == null && !MaceHelper.g()) {
         int var3 = var2.getSelectedSlot();

         for (int var4 = 0; var4 < 9; var4++) {
            if (CombatHelper.b(var2.getItem(var4))) {
               this.f_L = com.duelsenjoyer.client.util.CombatTimingUtil.a(var3, var4);
               com.duelsenjoyer.client.util.InventoryUtil.a(var4);
               this.f_K = InteractionHand.MAIN_HAND;
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean e(LocalPlayer var1) {
      Inventory var2 = var1.getInventory();
      if (MaceHelper.a(var1.getMainHandItem())) {
         return true;
      }

      int var3 = var2.getSelectedSlot();
      if (this.mc.gui.screen() == null) {
         if (MaceHelper.g()) {
            return false;
         }

         for (int var6 = 0; var6 < 9; var6++) {
            if (MaceHelper.a(var2.getItem(var6))) {
               int var7 = com.duelsenjoyer.client.util.CombatTimingUtil.a(var3, var6);
               if (this.f_L == -1) {
                  this.f_L = var7;
               }

               com.duelsenjoyer.client.util.InventoryUtil.a(var6);
               return true;
            }
         }

         return false;
      } else {
         if (!MaceHelper.e()) {
            return false;
         }

         int var4 = MaceHelper.a(var3, true, 1);
         if (var4 < 0) {
            return false;
         }

         ItemStack var5 = var2.getItem(var3);
         if (MaceHelper.c(var4, var3, false)) {
            if (this.f_P == -1) {
               this.f_P = var4;
               this.f_Q = var5.getItem();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private void f(LocalPlayer var1) {
      int var2 = this.f_L;
      int var3 = this.f_P;
      Item var4 = this.f_Q;
      this.f_L = -1;
      this.f_P = -1;
      this.f_Q = null;
      if (this.f_v.get()) {
         int var5 = var1.getInventory().getSelectedSlot();
         if (var3 >= 0 && var4 != null && var1.getInventory().getItem(var3).getItem() == var4 && MaceHelper.e()) {
            MaceHelper.c(var3, var5, true);
         }

         if (var2 >= 0 && var2 != var5) {
            this.f_M = var2;
            this.f_N = var5;
            this.f_O = com.duelsenjoyer.client.util.InventoryUtil.b() + 100L;
            this.g(var1);
         }
      }
   }

   private void g(LocalPlayer var1) {
      if (this.f_M >= 0) {
         if (com.duelsenjoyer.client.util.InventoryUtil.b() <= this.f_O && var1.getInventory().getSelectedSlot() == this.f_N && com.duelsenjoyer.client.util.CombatTimingUtil.a(this, 95)) {
            if (this.mc.gui.screen() == null && !MaceHelper.g()) {
               com.duelsenjoyer.client.util.InventoryUtil.a(this.f_M);
               this.f_M = -1;
            }
         } else {
            this.f_M = -1;
         }
      }
   }

   public enum I_a {
      Hands("Only hands"),
      Hotbar("Hotbar"),
      Inventory("Hotbar + inventory");

      private final String label;

      I_a(String var3) {
         this.label = var3;
      }

      @Override
      public String toString() {
         return this.label;
      }
   }

   private enum I_b {
      Idle,
      Shield,
      Totem;
   }
}
