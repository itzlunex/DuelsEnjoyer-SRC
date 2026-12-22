package com.duelsenjoyer.client.d.d;

import com.duelsenjoyer.client.a.C_n;
import com.duelsenjoyer.client.e.C_o;
import com.duelsenjoyer.client.e.C_q;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class C_d extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final C_o<Boolean> f_n = this.f_m.a(new com.duelsenjoyer.client.e.C_c.I_a().b("jump").d("Jumping works in menus too.").a(true).a());
   private final C_o<Boolean> f_o = this.f_m.a(new com.duelsenjoyer.client.e.C_c.I_a().b("sprint").d("The sprint key works in menus too.").a(true).a());
   private final C_o<Boolean> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("sneak")
            .d("The sneak key works in menus too. Off: shift-clicking items never makes you sneak.")
            .a(false)
            .a()
      );
   private final C_o<Boolean> f_q = this.f_m
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("arrow-keys-look").d("Turn your view with the arrow keys while a menu is open.").a(true).a());
   private final C_o<Integer> f_r = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("look-speed")
            .d("How fast the arrow keys turn you, in degrees per second.")
            .a(Integer.valueOf(240))
            .a(30, 1080)
            .b(60, 720)
            .a(() -> this.f_q.get())
            .a()
      );
   private final C_o<Boolean> f_s = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("in-click-gui")
            .d("Also move while this client's menu is open. Off by default because typing in its search would make you walk.")
            .a(false)
            .a()
      );
   private boolean f_t;
   private long f_u;

   public C_d() {
      super(com.duelsenjoyer.client.d.C_a.f_d, "inventory-move", "Walk and look around while menus are open. Pauses while you type.");
      this.f_j = false;
   }

   @Override
   public void h() {
      this.a();
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      Screen var2 = this.f_a.gui.screen();
      if (this.f_a.player == null || var2 == null) {
         this.a();
      } else if (!this.a(var2)) {
         if (this.f_t) {
            for (KeyMapping var6 : this.b()) {
               if (!com.duelsenjoyer.client.g.C_j.a(var6)) {
                  var6.setDown(false);
               }
            }

            this.f_t = false;
         }
      } else {
         this.f_t = true;
         Options var3 = this.f_a.options;
         var3.keyUp.setDown(C_f.a(var3.keyUp));
         var3.keyDown.setDown(C_f.a(var3.keyDown));
         var3.keyLeft.setDown(C_f.a(var3.keyLeft));
         var3.keyRight.setDown(C_f.a(var3.keyRight));
         var3.keyJump.setDown(this.f_n.get() && C_f.a(var3.keyJump));
         if (!com.duelsenjoyer.client.g.C_j.a(var3.keySprint)) {
            var3.keySprint.setDown(this.f_o.get() && C_f.a(var3.keySprint));
         }

         if (this.f_p.get() && !com.duelsenjoyer.client.g.C_j.a(var3.keyShift)) {
            var3.keyShift.setDown(C_f.a(var3.keyShift));
         }
      }
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(C_n var1) {
      long var2 = System.nanoTime();
      float var4 = this.f_u == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - this.f_u) / 1.0E9F);
      this.f_u = var2;
      LocalPlayer var5 = this.f_a.player;
      Screen var6 = this.f_a.gui.screen();
      if (var5 != null && var6 != null && this.f_q.get() && this.a(var6)) {
         float var7 = this.f_r.get().intValue() * var4;
         float var8 = 0.0F;
         float var9 = 0.0F;
         if (C_f.a(80)) {
            var8 -= var7;
         }

         if (C_f.a(79)) {
            var8 += var7;
         }

         if (C_f.a(82)) {
            var9 -= var7;
         }

         if (C_f.a(81)) {
            var9 += var7;
         }

         if (var8 != 0.0F || var9 != 0.0F) {
            var5.setYRot(var5.getYRot() + var8);
            var5.setXRot(Mth.clamp(var5.getXRot() + var9, -90.0F, 90.0F));
         }
      }
   }

   private boolean a(Screen var1) {
      return C_f.a(var1) ? false : !(var1 instanceof com.duelsenjoyer.client.b.C_e) || this.f_s.get();
   }

   private void a() {
      if (this.f_t) {
         this.f_t = false;

         for (KeyMapping var4 : this.b()) {
            if (!com.duelsenjoyer.client.g.C_j.a(var4)) {
               C_f.b(var4);
            }
         }
      }
   }

   private KeyMapping[] b() {
      Options var1 = this.f_a.options;
      return new KeyMapping[]{var1.keyUp, var1.keyDown, var1.keyLeft, var1.keyRight, var1.keyJump, var1.keySprint, var1.keyShift};
   }
}
