package com.duelsenjoyer.client.module.movement;

import com.duelsenjoyer.client.event.RenderWorldEvent;
import com.duelsenjoyer.client.setting.Setting;
import com.duelsenjoyer.client.setting.SettingGroup;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class InventoryMove extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final Setting<Boolean> f_n = this.f_m.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("jump").description("Jumping works in menus too.").defaultValue(true).build());
   private final Setting<Boolean> f_o = this.f_m.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("sprint").description("The sprint key works in menus too.").defaultValue(true).build());
   private final Setting<Boolean> f_p = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("sneak")
            .description("The sneak key works in menus too. Off: shift-clicking items never makes you sneak.")
            .defaultValue(false)
            .build()
      );
   private final Setting<Boolean> f_q = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("arrow-keys-look").description("Turn your view with the arrow keys while a menu is open.").defaultValue(true).build());
   private final Setting<Integer> f_r = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("look-speed")
            .description("How fast the arrow keys turn you, in degrees per second.")
            .defaultValue(Integer.valueOf(240))
            .range(30, 1080)
            .sliderRange(60, 720)
            .visible(() -> this.f_q.get())
            .build()
      );
   private final Setting<Boolean> f_s = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("in-click-gui")
            .description("Also move while this client's menu is open. Off by default because typing in its search would make you walk.")
            .defaultValue(false)
            .build()
      );
   private boolean f_t;
   private long f_u;

   public InventoryMove() {
      super(com.duelsenjoyer.client.module.Category.MOVEMENT, "inventory-move", "Walk and look around while menus are open. Pauses while you type.");
      this.chatFeedback = false;
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      Screen var2 = this.mc.gui.screen();
      if (this.mc.player == null || var2 == null) {
         this.a();
      } else if (!this.a(var2)) {
         if (this.f_t) {
            for (KeyMapping var6 : this.b()) {
               if (!com.duelsenjoyer.client.util.EntityUtil.a(var6)) {
                  var6.setDown(false);
               }
            }

            this.f_t = false;
         }
      } else {
         this.f_t = true;
         Options var3 = this.mc.options;
         var3.keyUp.setDown(MovementKeyHelper.a(var3.keyUp));
         var3.keyDown.setDown(MovementKeyHelper.a(var3.keyDown));
         var3.keyLeft.setDown(MovementKeyHelper.a(var3.keyLeft));
         var3.keyRight.setDown(MovementKeyHelper.a(var3.keyRight));
         var3.keyJump.setDown(this.f_n.get() && MovementKeyHelper.a(var3.keyJump));
         if (!com.duelsenjoyer.client.util.EntityUtil.a(var3.keySprint)) {
            var3.keySprint.setDown(this.f_o.get() && MovementKeyHelper.a(var3.keySprint));
         }

         if (this.f_p.get() && !com.duelsenjoyer.client.util.EntityUtil.a(var3.keyShift)) {
            var3.keyShift.setDown(MovementKeyHelper.a(var3.keyShift));
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(RenderWorldEvent var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_u == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - this.f_u) / 1.0E9F);
      this.f_u = var2;
      LocalPlayer var5 = this.mc.player;
      Screen var6 = this.mc.gui.screen();
      if (var5 != null && var6 != null && this.f_q.get() && this.a(var6)) {
         float var7 = this.f_r.get().intValue() * var4;
         float var8 = 0.0F;
         float var9 = 0.0F;
         if (MovementKeyHelper.a(80)) {
            var8 -= var7;
         }

         if (MovementKeyHelper.a(79)) {
            var8 += var7;
         }

         if (MovementKeyHelper.a(82)) {
            var9 -= var7;
         }

         if (MovementKeyHelper.a(81)) {
            var9 += var7;
         }

         if (var8 != 0.0F || var9 != 0.0F) {
            var5.setYRot(var5.getYRot() + var8);
            var5.setXRot(Mth.clamp(var5.getXRot() + var9, -90.0F, 90.0F));
         }
      }
   }

   private boolean a(Screen var1) {
      return MovementKeyHelper.a(var1) ? false : !(var1 instanceof com.duelsenjoyer.client.gui.ClickGuiScreen) || this.f_s.get();
   }

   private void a() {
      if (this.f_t) {
         this.f_t = false;

         for (KeyMapping var4 : this.b()) {
            if (!com.duelsenjoyer.client.util.EntityUtil.a(var4)) {
               MovementKeyHelper.b(var4);
            }
         }
      }
   }

   private KeyMapping[] b() {
      Options var1 = this.mc.options;
      return new KeyMapping[]{var1.keyUp, var1.keyDown, var1.keyLeft, var1.keyRight, var1.keyJump, var1.keySprint, var1.keyShift};
   }
}
