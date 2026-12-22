package com.duelsenjoyer.client.module.social;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class AntiAfk extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_n = this.f_m
      .add(new com.duelsenjoyer.client.setting.IntSetting.Builder().name("interval").description("Seconds between actions.").defaultValue(Integer.valueOf(15)).range(2, 600).sliderRange(5, 120).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_o = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("jitter")
            .description("Up to this many seconds are randomly added or removed each time, so it never looks robotic.")
            .defaultValue(Integer.valueOf(5))
            .range(0, 120)
            .sliderRange(0, 30)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("only-when-idle").description("Waits until you have not pressed any key or mouse button for a while.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("idle-time")
            .description("Seconds without input that count as idle.")
            .defaultValue(Integer.valueOf(20))
            .range(1, 600)
            .sliderRange(5, 120)
            .visible(this.f_p::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.SettingGroup f_r = this.settings.createGroup("Actions");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_r
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("look-around").description("Turns your head smoothly by a random amount.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_r.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("jump").description("Jumps once.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_r.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("swing").description("Swings your hand.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_r
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("sneak").description("Taps sneak briefly (skipped when sneak is set to toggle).").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_w = this.settings.createGroup("Chat");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x = this.f_w
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("chat").description("Also sends a random message from the list now and then.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<List<String>> f_y = this.f_w
      .add(new com.duelsenjoyer.client.setting.StringListSetting.Builder().name("messages").description("Messages or /commands to pick from.").defaultValue("still here", "brb").visible(this.f_x::get).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z = this.f_w
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("chat-interval")
            .description("Seconds between chat messages (jitter applies too).")
            .defaultValue(Integer.valueOf(180))
            .range(10, 3600)
            .sliderRange(30, 900)
            .visible(this.f_x::get)
            .build()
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
      super(com.duelsenjoyer.client.module.Category.MISC, "anti-afk", "Keeps you from being kicked for being AFK with small random actions.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_B = this.a(this.f_n.get());
      this.f_C = this.a(this.f_z.get());
      this.f_D = System.currentTimeMillis();
      this.f_E = 0;
   }

   @Override
   public void onDeactivate() {
      this.a();
      this.f_E = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.MouseButtonEvent var1) {
      this.f_D = System.currentTimeMillis();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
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
               ChatSoundHelper.b((String)var4.get(ThreadLocalRandom.current().nextInt(var4.size())));
            }
         }

         if (--this.f_B <= 0) {
            this.f_B = this.a(this.f_n.get());
            if (var3 && this.mc.gui.screen() == null) {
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

      if (this.f_v.get() && !(Boolean)this.mc.options.toggleCrouch().get()) {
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
               this.a(this.mc.options.keyJump, 2);
               break;
            case Swing:
               com.duelsenjoyer.client.util.EntityUtil.a(var1);
               break;
            case Sneak:
               this.a(this.mc.options.keyShift, 3 + var3.nextInt(4));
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
