package com.duelsenjoyer.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;

public record SlotRef(int b, int c) {
   public static final int a = 40;

   public boolean a() {
      return this.b != -1;
   }

   public boolean m_b() {
      return this.b >= 0 && this.b <= 8;
   }

   public boolean m_c() {
      return this.b >= 9 && this.b <= 35;
   }

   public boolean d() {
      return this.b == 40;
   }

   public boolean e() {
      return this.m_b() && Minecraft.getInstance().player.getInventory().getSelectedSlot() == this.b;
   }

   public boolean f() {
      return this.e() || this.d();
   }

   public InteractionHand g() {
      if (this.d()) {
         return InteractionHand.OFF_HAND;
      } else {
         return this.e() ? InteractionHand.MAIN_HAND : null;
      }
   }

   public int h() {
      return this.b;
   }

   public int i() {
      return this.c;
   }
}
