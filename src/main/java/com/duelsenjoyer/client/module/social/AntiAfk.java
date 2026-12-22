package com.duelsenjoyer.client.module.social;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class AntiAfk extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n = this.f_m
      .a(new com.duelsenjoyer.client.setting.IntSetting.I_a().b("interval").d("Seconds between actions.").a(Integer.valueOf(15)).a(2, 600).b(5, 120).a());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("jitter")
            .d("Up to this many seconds are randomly added or removed each time, so it never looks robotic.")
            .a(Integer.valueOf(5))
            .a(0, 120)
            .b(0, 30)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("only-when-idle").d("Waits until you have not pressed any key or mouse button for a while.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("idle-time")
            .d("Seconds without input that count as idle.")
            .a(Integer.valueOf(20))
            .a(1, 600)
            .b(5, 120)
            .a(this.f_p::get)
            .a()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_r = this.f_f.a("Actions");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_r
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("look-around").d("Turns your head smoothly by a random amount.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_r.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("jump").d("Jumps once.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_r.a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("swing").d("Swings your hand.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_r
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("sneak").d("Taps sneak briefly (skipped when sneak is set to toggle).").a(false).a());
   private final com.duelsenjoyer.client.setting.SettingGroup f_w = this.f_f.a("Chat");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x = this.f_w
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("chat").d("Also sends a random message from the list now and then.").a(false).a());
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_y = this.f_w
      .a(new com.duelsenjoyer.client.setting.StringListSetting.I_a().b("messages").d("Messages or /commands to pick from.").a("still here", "brb").a(this.f_x::get).a());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z = this.f_w
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("chat-interval")
            .d("Seconds between chat messages (jitter applies too).")
            .a(Integer.valueOf(180))
            .a(10, 3600)
            .b(30, 900)
            .a(this.f_x::get)
            .a()
      );
   private final AntiAfk.I_a[] f_A = new AntiAfk.I_a[AntiAfk.I_a.values().length];
   private int f_B;
   private int f_C;
   private long f_D;
   private int f_E;
   private float f_F;
   private float f_G;
   private KeyMapping f_H;
   private int f_I;

   public AntiAfk() {
      super(com.duelsenjoyer.client.module.Category.f_g, "anti-afk", "Keeps you from being kicked for being AFK with small random actions.");
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_B = this.a(this.f_n.get());
      this.f_C = this.a(this.f_z.get());
      this.f_D = System.currentTimeMillis();
      this.f_E = 0;
   }

   @Override
   public void h() {
      this.a();
      this.f_E = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      this.f_D = System.currentTimeMillis();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null) {
         if (this.f_H != null && --this.f_I <= 0) {
            this.a();
         }

         if (this.f_E > 0) {
            this.f_E--;
            var2.setYRot(var2.getYRot() + this.f_F);
            var2.setXRot(Mth.clamp(var2.getXRot() + this.f_G, -90.0F, 90.0F));
         }

         boolean var3 = !this.f_p.get() || System.currentTimeMillis() - this.f_D >= this.f_q.get().intValue() * 1000L;
         if (this.f_x.get() && --this.f_C <= 0) {
            this.f_C = this.a(this.f_z.get());
            List var4 = this.f_y.get();
            if (var3 && !var4.isEmpty()) {
               ClassM.b((String)var4.get(ThreadLocalRandom.current().nextInt(var4.size())));
            }
         }

         if (--this.f_B <= 0) {
            this.f_B = this.a(this.f_n.get());
            if (var3 && this.f_a.gui.screen() == null) {
               this.a(var2);
            }
         }
      }
   }

   private void a(LocalPlayer var1) {
      int var2 = 0;
      if (this.f_s.get()) {
         this.f_A[var2++] = AntiAfk.I_a.Look;
      }

      if (this.f_t.get() && var1.onGround()) {
         this.f_A[var2++] = AntiAfk.I_a.Jump;
      }

      if (this.f_u.get()) {
         this.f_A[var2++] = AntiAfk.I_a.Swing;
      }

      if (this.f_v.get() && !(Boolean)this.f_a.options.toggleCrouch().get()) {
         this.f_A[var2++] = AntiAfk.I_a.Sneak;
      }

      if (var2 != 0) {
         ThreadLocalRandom var3 = ThreadLocalRandom.current();
         switch (this.f_A[var3.nextInt(var2)]) {
            case Look:
               float var4 = (20.0F + var3.nextFloat() * 50.0F) * (var3.nextBoolean() ? 1.0F : -1.0F);
               float var5 = Mth.clamp(var1.getXRot() + (var3.nextFloat() - 0.5F) * 20.0F, -35.0F, 35.0F);
               this.f_E = 8 + var3.nextInt(9);
               this.f_F = var4 / this.f_E;
               this.f_G = (var5 - var1.getXRot()) / this.f_E;
               break;
            case Jump:
               this.a(this.f_a.options.keyJump, 2);
               break;
            case Swing:
               com.duelsenjoyer.client.util.EntityUtil.a(var1);
               break;
            case Sneak:
               this.a(this.f_a.options.keyShift, 3 + var3.nextInt(4));
         }
      }
   }

   private void a(KeyMapping var1, int var2) {
      this.a();
      com.duelsenjoyer.client.util.EntityUtil.a(var1, true);
      this.f_H = var1;
      this.f_I = var2;
   }

   private void a() {
      if (this.f_H != null) {
         com.duelsenjoyer.client.util.EntityUtil.a(this.f_H, false);
         this.f_H = null;
         KeyMapping.setAll();
      }
   }

   private int a(int var1) {
      int var2 = this.f_o.get();
      int var3 = var1 + (var2 > 0 ? ThreadLocalRandom.current().nextInt(-var2, var2 + 1) : 0);
      return Math.max(1, var3) * 20;
   }

   private enum I_a {
      Look,
      Jump,
      Swing,
      Sneak;
   }
}
