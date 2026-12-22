package com.duelsenjoyer.client.module.social;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class PlayerAlert extends com.duelsenjoyer.client.module.Module {
   private static final int f_m = 6094730;
   private static final int f_n = 16739179;
   private static final int f_o = 12566463;
   private static final int f_p = 4;
   private final com.duelsenjoyer.client.setting.SettingGroup f_q = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_q
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("announce-leave").description("Also tells you when a player leaves your render distance or logs out.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_q
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ignore-friends").description("No alerts for players on your friends list.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_q
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ignore-npcs").description("Skips players that are not on the tab list (server NPCs and bots).").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("cooldown")
            .description("Seconds before the same player can trigger another alert.")
            .defaultValue(Integer.valueOf(10))
            .range(0, 600)
            .sliderRange(0, 60)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_q
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("coordinates")
            .description("Adds the player's coordinates to the message. Careful when streaming or sharing screenshots.")
            .defaultValue(false)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_q
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("toast").description("Also shows a small card in the top right corner of the screen.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_x = this.settings.createGroup("Sound");
   private final com.duelsenjoyer.client.setting.Setting<MentionSound> f_y = this.f_x
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("sound"))
                  .description("Sound played when a player enters. Client uses the menu sound pack."))
               .defaultValue(MentionSound.Client))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_z = this.f_x
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("friend-sound").description("Also plays the sound for friends (brighter pitch).").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A = this.f_x
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("volume")
            .description("Volume of the alert sound.")
            .defaultValue(Double.valueOf(0.8))
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(2)
            .visible(() -> this.f_y.get() != MentionSound.None)
            .build()
      );
   private final Map<UUID, String> f_B = new HashMap<>();
   private final Set<UUID> f_C = new HashSet<>();
   private final Map<UUID, Long> f_D = new HashMap<>();
   private ClientLevel f_E;
   private int f_F;

   public PlayerAlert() {
      super(com.duelsenjoyer.client.module.Category.MISC, "player-alert", "Chat alert, on-screen toast and sound when a player enters or leaves your render distance.");
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.a();
   }

   @Override
   public void onDeactivate() {
      this.a();
   }

   private void a() {
      this.f_B.clear();
      this.f_C.clear();
      this.f_D.clear();
      this.f_E = null;
      this.f_F = 0;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      ClientLevel var2 = this.mc.level;
      if (var2 != null && this.mc.player != null) {
         if (++this.f_F >= 5) {
            this.f_F = 0;
            boolean var3 = var2 != this.f_E;
            if (var3) {
               this.f_B.clear();
               this.f_E = var2;
            }

            ClientPacketListener var4 = this.mc.getConnection();
            long var5 = System.currentTimeMillis();
            int var7 = 0;
            int var8 = 0;
            this.f_C.clear();

            for (AbstractClientPlayer var10 : var2.players()) {
               if (var10 != this.mc.player) {
                  UUID var11 = var10.getUUID();
                  if ((!this.f_t.get() || var4 == null || var4.getPlayerInfo(var11) != null) && !com.duelsenjoyer.client.module.utility.PlayerBypass.b(var10)) {
                     this.f_C.add(var11);
                     if (!this.f_B.containsKey(var11)) {
                        String var12 = var10.getName().getString();
                        this.f_B.put(var11, var12);
                        if (!var3 && this.a(var11, var12, var5)) {
                           if (++var7 > 4) {
                              var8++;
                           } else {
                              boolean var13 = com.duelsenjoyer.client.util.FriendsManager.a().a(var12);
                              MutableComponent var14 = this.a(var12, var13)
                                 .append(ChatSoundHelper.a(" " + com.duelsenjoyer.client.Lang.a("entered your render distance") + " ", 12566463))
                                 .append(ChatSoundHelper.a("(" + Math.round(Math.sqrt(this.mc.player.distanceToSqr(var10))) + "m)", -7697770));
                              if (this.f_v.get()) {
                                 var14.append(
                                    ChatSoundHelper.a(
                                       " "
                                          + com.duelsenjoyer.client.Lang.a("at")
                                          + " "
                                          + var10.blockPosition().getX()
                                          + ", "
                                          + var10.blockPosition().getY()
                                          + ", "
                                          + var10.blockPosition().getZ(),
                                       -7697770
                                    )
                                 );
                              }

                              ChatSoundHelper.a(this.title, var14);
                              if (this.f_w.get()) {
                                 NotificationToastRenderer.a(
                                    var12,
                                    com.duelsenjoyer.client.Lang.a("entered your render distance")
                                       + " · "
                                       + Math.round(Math.sqrt(this.mc.player.distanceToSqr(var10)))
                                       + "m",
                                    var13 ? 6094730 : 16739179
                                 );
                              }

                              if (var7 == 1 && (!var13 || this.f_z.get())) {
                                 this.f_y.get().play("on", var13 ? 1.35F : 1.0F, this.f_A.get().floatValue());
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (var8 > 0) {
               ChatSoundHelper.a(this.title, ChatSoundHelper.a(com.duelsenjoyer.client.Lang.a("+%d more players entered", var8), 12566463));
            }

            Iterator var15 = this.f_B.entrySet().iterator();

            while (var15.hasNext()) {
               Entry var16 = (Entry)var15.next();
               if (!this.f_C.contains(var16.getKey())) {
                  var15.remove();
                  if (this.f_r.get() && !var3 && this.a((UUID)var16.getKey(), (String)var16.getValue(), var5)) {
                     boolean var18 = var4 != null && var4.getPlayerInfo((UUID)var16.getKey()) == null;
                     boolean var19 = com.duelsenjoyer.client.util.FriendsManager.a().a((String)var16.getValue());
                     ChatSoundHelper.a(
                        this.title,
                        this.a((String)var16.getValue(), var19)
                           .append(ChatSoundHelper.a(" " + com.duelsenjoyer.client.Lang.a(var18 ? "logged out" : "left your render distance"), 12566463))
                     );
                     if (this.f_w.get()) {
                        NotificationToastRenderer.a(
                           (String)var16.getValue(),
                           com.duelsenjoyer.client.Lang.a(var18 ? "logged out" : "left your render distance"),
                           var19 ? 6094730 : 10262955
                        );
                     }
                  }
               }
            }

            if (this.f_D.size() > 64) {
               long var17 = this.f_u.get().intValue() * 1000L;
               this.f_D.values().removeIf(var4x -> var5 - var4x > var17);
            }
         }
      }
   }

   private boolean a(UUID var1, String var2, long var3) {
      if (this.f_s.get() && com.duelsenjoyer.client.util.FriendsManager.a().a(var2)) {
         return false;
      }

      Long var5 = this.f_D.get(var1);
      if (var5 != null && var3 - var5 < this.f_u.get().intValue() * 1000L) {
         return false;
      }

      this.f_D.put(var1, var3);
      return true;
   }

   private MutableComponent a(String var1, boolean var2) {
      MutableComponent var3 = Component.literal(var1).withColor(var2 ? 6094730 : 16739179);
      if (var2) {
         var3.append(ChatSoundHelper.a(" [" + com.duelsenjoyer.client.Lang.a("friend") + "]", 6094730));
      }

      return var3;
   }
}
