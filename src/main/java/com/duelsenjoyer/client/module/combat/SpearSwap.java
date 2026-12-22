package com.duelsenjoyer.client.module.combat;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class SpearSwap extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.Setting<com.duelsenjoyer.client.util.Keybind> f_m;
   private final com.duelsenjoyer.client.setting.Setting<SpearSwap.I_b> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.RangeSetting f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<SpearSwap.I_a> f_r;
   private final com.duelsenjoyer.client.setting.Setting<SpearSwap.I_c> f_s;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private boolean f_w;
   private long f_x;
   private int f_y = -1;
   private int f_z = -1;
   private long f_A;
   private long f_B;
   private final Object f_C = new Object();

   public SpearSwap() {
      super(
         com.duelsenjoyer.client.module.Category.COMBAT,
         "spear-swap",
         "Spear Swap",
         "Press a key: instantly jabs (and lunges) with your spear using attribute swapping, no waiting for the spear to charge."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Spear");
      this.f_m = var1.add(
         new com.duelsenjoyer.client.setting.KeybindSetting.Builder()
            .name("lunge-key")
            .title("Lunge Key")
            .description("Press it to jab and lunge with your spear right away. Hold it to keep lunging when Chain Lunges is on.")
            .build()
      );
      this.f_n = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("swap-mode"))
                     .title("Swap Mode"))
                  .description(
                     "Silent = the spear is only selected for the jab itself, your hand never changes. Visible = the spear really stays in your hand after the jab."
                  ))
               .defaultValue(SpearSwap.I_b.Silent))
            .build()
      );
      this.f_s = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("only-when"))
                     .title("Only When"))
                  .description("Anywhere = always. On Ground = only while you stand. In Air = only while you jump or fall."))
               .defaultValue(SpearSwap.I_c.Anywhere))
            .build()
      );
      this.f_r = var1.add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("lunge-direction"))
                     .title("Lunge Direction"))
                  .description(
                     "Camera = jab and lunge where you look (even if another module turns your head). Level = where you look, but held level: the strongest push forward. Server = wherever your head currently points (for example at the Silent Aim target)."
                  ))
               .defaultValue(SpearSwap.I_a.Camera))
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("chain-lunges")
            .title("Chain Lunges")
            .description("While you hold the key, it lunges again every time it is charged.")
            .defaultValue(true)
            .build()
      );
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("swap-back")
            .title("Swap Back")
            .description("Visible: switches back to the item you held before after the lunge.")
            .defaultValue(true)
            .visible(() -> this.f_n.get() == SpearSwap.I_b.Visible)
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("return-delay")
            .title("Return Delay")
            .description("Visible: time between the jab and the swap back, random inside the span.")
            .defaultValue(60.0, 120.0)
            .range(0.0, 1500.0)
            .sliderRange(0.0, 600.0)
            .unit("ms")
            .visible(() -> this.f_n.get() == SpearSwap.I_b.Visible && this.f_o.get())
            .build()
      );
      this.f_v = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("hints")
            .title("Hints")
            .description("Short message above the hotbar when it cannot work (no spear, too hungry for Lunge, in water ...).")
            .defaultValue(true)
            .build()
      );
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("prefer-lunge")
            .title("Prefer Lunge")
            .description("Picks the spear with the highest Lunge level when you have several.")
            .defaultValue(true)
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("require-lunge").title("Only Lunge Spears").description("Ignores spears without the Lunge enchantment.").defaultValue(false).build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_w = false;
      this.f_x = 0L;
      this.f_y = -1;
      this.f_z = -1;
   }

   @Override
   public void onDeactivate() {
      this.a();
      com.duelsenjoyer.client.util.RotationUtil.a(this.f_C);
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         boolean var3 = this.mc.gui.screen() == null || this.mc.gui.screen() instanceof ChatScreen;
         boolean var4 = this.mc.gui.screen() == null && this.f_m.get().g();
         boolean var5 = var4 && !this.f_w;
         this.f_w = var4;
         long var6 = System.currentTimeMillis();
         if (this.f_y >= 0 && var2.getInventory().getSelectedSlot() != this.f_y) {
            this.f_y = -1;
            this.f_z = -1;
         }

         if (var3 && !var2.isDeadOrDying()) {
            if (var5) {
               this.f_x = var6 + 1500L;
            } else if (var4 && this.f_q.get() && this.f_x == 0L) {
               this.f_x = var6 + 1500L;
            }

            if (this.f_x != 0L) {
               if (var6 > this.f_x) {
                  this.f_x = 0L;
               } else if (this.a(var2, var5)) {
                  this.f_x = 0L;
                  this.f_A = var6 + (long)this.f_p.randomDouble();
               }
            }

            if (this.f_y >= 0 && this.f_x == 0L && (!var4 || !this.f_q.get()) && var6 >= this.f_A) {
               this.a();
            }
         } else {
            this.f_x = 0L;
         }
      } else {
         this.f_w = false;
         this.f_x = 0L;
         this.f_y = -1;
      }
   }

   private boolean a(LocalPlayer var1, boolean var2) {
      if (var1.isSpectator() || !this.a(var1) || var1.isUsingItem()) {
         return false;
      }

      if (var1.isPassenger()) {
         if (var2) {
            this.a("Spear Swap: you cannot jab while riding");
         }

         this.f_x = 0L;
         return false;
      } else {
         int var3 = com.duelsenjoyer.client.util.WeaponUtil.a(var1, this.f_t.get() ? 1 : 0, this.f_u.get());
         if (var3 < 0) {
            this.a(this.f_u.get() ? "Spear Swap: no Lunge spear in your hotbar" : "Spear Swap: no spear in your hotbar");
            this.f_x = 0L;
            return false;
         }

         ItemStack var4 = var1.getInventory().getItem(var3);
         if (!com.duelsenjoyer.client.util.WeaponUtil.a(var1, var4)) {
            return false;
         }

         if (var2) {
            this.a(var1, var4);
         }

         boolean var5 = this.f_n.get() == SpearSwap.I_b.Silent;
         int var6 = var1.getInventory().getSelectedSlot();
         if (!var5 && var6 != var3 && this.f_y < 0) {
            this.f_z = var6;
         }

         Runnable var7 = () -> {
            LocalPlayer var3x = this.mc.player;
            if (var3x != null && this.mc.gameMode != null && com.duelsenjoyer.client.util.WeaponUtil.a(var3x.getInventory().getItem(var3))) {
               if (var5) {
                  com.duelsenjoyer.client.util.WeaponUtil.a(var3);
               } else {
                  if (var3x.getInventory().getSelectedSlot() != var3) {
                     com.duelsenjoyer.client.util.InventoryUtil.a(var3);
                  }

                  this.f_y = var3;
                  com.duelsenjoyer.client.util.WeaponUtil.a();
               }
            }
         };
         switch ((SpearSwap.I_a)this.f_r.get()) {
            case Camera:
               com.duelsenjoyer.client.util.RotationUtil.a(this.f_C, var1.getYRot(), var1.getXRot(), 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.5F, 2, var7);
               break;
            case Level:
               com.duelsenjoyer.client.util.RotationUtil.a(this.f_C, var1.getYRot(), 0.0F, 70, com.duelsenjoyer.client.util.RotationUtil.I_f.f_a, 0.5F, 2, var7);
               break;
            case Server:
               var7.run();
         }

         return true;
      }
   }

   private void a() {
      LocalPlayer var1 = this.mc.player;
      if (var1 != null && this.f_o.get() && this.f_z >= 0 && this.f_y >= 0 && var1.getInventory().getSelectedSlot() == this.f_y) {
         com.duelsenjoyer.client.util.InventoryUtil.a(this.f_z);
      }

      this.f_z = -1;
      this.f_y = -1;
   }

   private boolean a(LocalPlayer var1) {
      return switch ((SpearSwap.I_c)this.f_s.get()) {
         case Anywhere -> true;
         case OnGround -> var1.onGround();
         case InAir -> !var1.onGround();
      };
   }

   private void a(LocalPlayer var1, ItemStack var2) {
      if (com.duelsenjoyer.client.util.WeaponUtil.b(var2) > 0) {
         if (var1.getFoodData().getFoodLevel() <= 6 && !var1.getAbilities().mayfly) {
            this.a("Spear Swap: too hungry to lunge (needs more than 3 food bars)");
         } else if (var1.isInWater()) {
            this.a("Spear Swap: no lunge in water");
         } else if (var1.isFallFlying()) {
            this.a("Spear Swap: no lunge while gliding");
         }
      }
   }

   private void a(String var1) {
      long var2 = System.currentTimeMillis();
      if (this.f_v.get() && var2 - this.f_B >= 1500L && this.mc.gui != null) {
         this.f_B = var2;
         this.mc.gui.hud.setOverlayMessage(Component.literal(com.duelsenjoyer.client.Lang.a(var1)).withStyle(ChatFormatting.GOLD), false);
      }
   }

   public enum I_a {
      Camera,
      Level,
      Server;
   }

   public enum I_b {
      Silent,
      Visible;
   }

   public enum I_c {
      Anywhere,
      OnGround,
      InAir;
   }
}
