package com.duelsenjoyer.client.module.social;

import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public final class QuickRespawn extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.RangeSetting f_n = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Ticks the death screen stays open before respawning (0 = instantly, 20 = 1 second). Random inside the span for each death.")
            .defaultValue(0.0, 0.0)
            .range(0.0, 100.0)
            .sliderRange(0.0, 40.0)
            .unit("ticks")
            .build()
      );
   private int f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("death-position").description("Shows where you died in chat. Only you can see it.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_q = this.settings.createGroup("Reminder");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("way-back-reminder")
            .description("Reminds you how far away your death point is until you get back there.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("interval")
            .description("Seconds between reminders.")
            .defaultValue(Integer.valueOf(60))
            .range(10, 600)
            .sliderRange(15, 300)
            .visible(this.f_r::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("remind-for")
            .description("Stops reminding after this many minutes.")
            .defaultValue(Integer.valueOf(5))
            .range(1, 60)
            .sliderRange(1, 30)
            .visible(this.f_r::get)
            .build()
      );
   private boolean f_u;
   private int f_v;
   private int f_w;
   private BlockPos f_x;
   private ResourceKey<Level> f_y;
   private int f_z;
   private int f_A;

   public QuickRespawn() {
      super(com.duelsenjoyer.client.module.Category.MISC, "quick-respawn", "Respawns instantly and tells you where you died.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_u = false;
      this.f_v = 0;
      this.f_w = 0;
      this.f_A = 0;
   }

   @Override
   public void onDeactivate() {
      this.f_x = null;
      this.f_A = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null) {
         boolean var3 = var2.isDeadOrDying() || var2.getHealth() <= 0.0F || this.mc.gui.screen() instanceof DeathScreen;
         if (var3) {
            if (!this.f_u) {
               this.f_u = true;
               this.f_v = 0;
               this.f_o = this.f_n.randomInt();
               this.f_x = var2.blockPosition();
               this.f_y = this.mc.level.dimension();
               this.f_A = 0;
            }

            if (++this.f_v > this.f_o) {
               if (this.f_w > 0) {
                  this.f_w--;
               } else {
                  this.f_w = 10;
                  var2.respawn();
                  if (this.mc.gui.screen() instanceof DeathScreen) {
                     this.mc.gui.setScreen(null);
                  }
               }
            }
         } else {
            if (this.f_u) {
               this.f_u = false;
               this.f_w = 0;
               this.a();
            }

            this.a(var2);
         }
      }
   }

   private void a() {
      if (this.f_x != null) {
         if (this.f_p.get()) {
            MutableComponent var1 = Component.literal(com.duelsenjoyer.client.Lang.a("You died at") + " ")
               .withColor(12566463)
               .append(ChatSoundHelper.a(this.f_x.getX() + ", " + this.f_x.getY() + ", " + this.f_x.getZ(), 16777215))
               .append(ChatSoundHelper.a(" (" + a(this.f_y) + ")", -7697770));
            ChatSoundHelper.a(this.title, var1);
         }

         if (this.f_r.get()) {
            this.f_A = this.f_t.get() * 60 * 20;
            this.f_z = this.f_s.get() * 20;
         }
      }
   }

   private void a(LocalPlayer var1) {
      if (this.f_A > 0 && this.f_x != null && this.f_r.get()) {
         this.f_A--;
         boolean var2 = this.mc.level.dimension() == this.f_y;
         double var3 = var2 ? Math.sqrt(var1.blockPosition().distSqr(this.f_x)) : -1.0;
         if (var2 && var3 < 12.0) {
            this.f_A = 0;
            ChatSoundHelper.a(this.title, ChatSoundHelper.a(com.duelsenjoyer.client.Lang.a("You are back at your death point."), 8191904));
            ChatSoundHelper.a("on", 1.2F, 0.6F);
         } else if (--this.f_z <= 0) {
            this.f_z = this.f_s.get() * 20;
            String var5 = this.f_x.getX() + ", " + this.f_x.getY() + ", " + this.f_x.getZ();
            MutableComponent var6 = var2
               ? Component.literal(com.duelsenjoyer.client.Lang.a("Death point: %d blocks away", Math.round(var3)) + " ").withColor(12566463)
               : Component.literal(com.duelsenjoyer.client.Lang.a("Death point is in the %s", a(this.f_y)) + " ").withColor(12566463);
            ChatSoundHelper.a(this.title, var6.append(ChatSoundHelper.a("(" + var5 + ")", -7697770)));
         }
      }
   }

   private static String a(ResourceKey<Level> var0) {
      if (var0 == Level.NETHER) {
         return com.duelsenjoyer.client.Lang.a("Nether");
      } else if (var0 == Level.END) {
         return com.duelsenjoyer.client.Lang.a("End");
      } else if (var0 == Level.OVERWORLD) {
         return com.duelsenjoyer.client.Lang.a("Overworld");
      } else {
         return var0 == null ? "?" : var0.identifier().getPath();
      }
   }
}
