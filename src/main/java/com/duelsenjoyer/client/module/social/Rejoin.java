package com.duelsenjoyer.client.module.social;

import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;

public final class Rejoin extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 4;
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.RangeSetting f_o = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .description("Seconds to wait on the disconnect screen before rejoining (random inside the span each time).")
            .defaultValue(5.0, 5.0)
            .range(0.5, 120.0)
            .sliderRange(1.0, 30.0)
            .decimalPlaces(1)
            .unit("s")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_p = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("max-attempts")
            .description("Gives up after this many rejoins in a row (0 = never give up).")
            .defaultValue(Integer.valueOf(5))
            .range(0, 100)
            .sliderRange(0, 20)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_q = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("reset-after")
            .description("Seconds you must stay online before the attempt counter starts over.")
            .defaultValue(Integer.valueOf(60))
            .range(5, 600)
            .sliderRange(10, 300)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("countdown-sound").description("Soft tick every second of the countdown (uses the menu sound pack).").defaultValue(true).build());
   private ServerData f_s;
   private int f_t;
   private int f_u;
   private int f_v = -1;
   private boolean f_w;
   private Screen f_x;
   private Button f_y;
   private Button f_z;

   public static void a(ServerData var0) {
      Rejoin var1 = com.duelsenjoyer.client.module.ModuleManager.a().a(Rejoin.class);
      if (var1 != null && var0 != null) {
         var1.f_s = var0;
      }
   }

   public Rejoin() {
      super(com.duelsenjoyer.client.module.Category.MISC, "rejoin", "Rejoins the last server after a kick, with a countdown on the disconnect screen.");
      this.chatFeedback = false;
      this.runInMainMenu = true;
   }

   @Override
   public void onActivate() {
      this.f_v = -1;
      this.f_w = false;
      this.f_t = 0;
   }

   @Override
   public void onDeactivate() {
      this.b();
      this.f_v = -1;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      if (this.mc.level != null) {
         ServerData var6 = this.mc.getCurrentServer();
         if (var6 != null && !this.mc.isLocalServer()) {
            this.f_s = var6;
         }

         if (++this.f_u >= this.f_q.get() * 20) {
            this.f_t = 0;
         }

         this.f_v = -1;
         this.f_x = null;
      } else {
         this.f_u = 0;
         Screen var2 = this.mc.gui.screen();
         if (var2 instanceof DisconnectedScreen && this.f_s != null) {
            if (var2 != this.f_x) {
               this.f_x = var2;
               this.f_w = false;
               this.f_v = -1;
            }

            this.a(var2);
            boolean var3 = this.f_p.get() > 0 && this.f_t >= this.f_p.get();
            if (!this.f_w && !var3 && !PanicLog.a()) {
               if (this.f_v < 0) {
                  this.f_v = Math.max(1, (int)Math.round(this.f_o.randomDouble() * 20.0));
               }

               int var4 = (this.f_v + 19) / 20;
               this.f_v--;
               int var5 = (this.f_v + 19) / 20;
               if (this.f_r.get() && var5 != var4 && var5 > 0) {
                  ChatSoundHelper.b("tick", 0.9F + 0.08F * Math.min(5, var5), 0.7F);
               }

               this.f_y.setMessage(Component.literal(com.duelsenjoyer.client.Lang.a("Rejoin in %ds", Math.max(1, var5))));
               this.f_z.active = true;
               if (this.f_v <= 0) {
                  this.f_t++;
                  this.a();
               }
            } else {
               this.f_v = -1;
               this.f_y.setMessage(Component.literal(com.duelsenjoyer.client.Lang.a(PanicLog.a() ? "Rejoin (panic log)" : "Rejoin now")));
               this.f_z.active = false;
            }
         } else {
            this.f_v = -1;
            this.f_x = null;
         }
      }
   }

   private void a() {
      ServerData var1 = this.f_s;
      if (var1 != null) {
         this.f_v = -1;
         if (this.f_r.get()) {
            ChatSoundHelper.b("open", 1.0F, 0.8F);
         }

         ConnectScreen.startConnecting(new JoinMultiplayerScreen(new TitleScreen()), this.mc, ServerAddress.parseString(var1.ip), var1, false, null);
      }
   }

   private void a(Screen var1) {
      List<AbstractWidget> var2 = Screens.getWidgets(var1);
      if (this.f_y == null) {
         this.f_y = Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Rejoin now")), var1x -> {
            this.f_t++;
            this.a();
         }).size(150, 20).build();
         this.f_z = Button.builder(Component.literal(com.duelsenjoyer.client.Lang.a("Cancel")), var1x -> {
            this.f_w = true;
            this.f_v = -1;
            ChatSoundHelper.b("off", 1.0F, 0.8F);
         }).size(70, 20).build();
      }

      int var3 = var1.height / 2;

      for (AbstractWidget var5 : var2) {
         if (var5 != this.f_y && var5 != this.f_z && var5.visible) {
            var3 = Math.max(var3, var5.getBottom());
         }
      }

      int var7 = this.f_y.getWidth() + 4 + this.f_z.getWidth();
      int var8 = var1.width / 2 - var7 / 2;
      int var6 = Math.min(var1.height - 24, var3 + 6);
      this.f_y.setX(var8);
      this.f_y.setY(var6);
      this.f_z.setX(var8 + this.f_y.getWidth() + 4);
      this.f_z.setY(var6);
      if (!var2.contains(this.f_y)) {
         var2.add(this.f_y);
      }

      if (!var2.contains(this.f_z)) {
         var2.add(this.f_z);
      }
   }

   private void b() {
      Screen var1 = this.mc.gui.screen();
      if (var1 != null && this.f_y != null) {
         List<AbstractWidget> var2 = Screens.getWidgets(var1);
         var2.remove(this.f_y);
         var2.remove(this.f_z);
      }
   }
}
