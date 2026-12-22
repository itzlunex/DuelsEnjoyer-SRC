package com.duelsenjoyer.client.d.d;

import com.duelsenjoyer.client.e.C_o;
import com.duelsenjoyer.client.e.C_q;
import net.minecraft.client.player.LocalPlayer;

public final class C_c extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final C_o<Boolean> f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("jump-over-obstacles")
            .d("Jumps when you walk into a block, so you don't get stuck on one-block steps.")
            .a(true)
            .a()
      );
   private final C_o<Boolean> f_o = this.f_m
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("pause-in-menus").d("Stops walking while a menu or inventory is open.").a(true).a());
   private final C_o<Boolean> f_p = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("stop-at-drops")
            .d("Stops walking in front of drops of 4+ blocks (fall damage) instead of walking off.")
            .a(false)
            .a()
      );
   private boolean f_q;

   public C_c() {
      super(com.duelsenjoyer.client.d.C_a.f_d, "auto-walk", "Walks forward for you. Steer with the mouse.");
      this.f_j = false;
   }

   @Override
   public void h() {
      this.a();
   }

   @com.duelsenjoyer.client.a.C_e(a = -10)
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && (this.f_a.gui.screen() == null || !this.f_o.get())) {
         if (this.f_p.get() && var2.onGround() && this.a(var2)) {
            this.a();
         } else {
            this.f_a.options.keyUp.setDown(true);
            this.f_q = true;
            if (this.f_n.get() && var2.horizontalCollision && var2.onGround() && !var2.isShiftKeyDown()) {
               var2.jumpFromGround();
            }
         }
      } else {
         this.a();
      }
   }

   private boolean a(LocalPlayer var1) {
      double var2 = Math.toRadians(var1.getYRot());
      return C_i.a(var1, -Math.sin(var2) * 0.5, Math.cos(var2) * 0.5, 4);
   }

   private void a() {
      if (this.f_q) {
         this.f_q = false;
         C_f.b(this.f_a.options.keyUp);
      }
   }
}
