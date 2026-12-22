package com.duelsenjoyer.client.module.social;

import com.duelsenjoyer.client.util.Render2DUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class PopCounter extends com.duelsenjoyer.client.module.Module {
   static final byte f_m = 35;
   static final byte f_n = 3;
   private static PopCounter f_o;
   private final com.duelsenjoyer.client.setting.SettingGroup f_p = this.settings.getDefaultGroup();
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("announce-pops").description("Chat line every time someone pops a totem.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("announce-deaths").description("Chat line when a player dies, with how many totems they popped.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("count-self").description("Also counts your own pops.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("ignore-friends").description("Does not report pops of your friends.").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pop-sound").description("Soft sound when an enemy pops (menu sound pack).").defaultValue(false).build());
   private final com.duelsenjoyer.client.setting.SettingGroup f_v = this.settings.createGroup("Badge");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_v
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("badge").description("A small totem counter floats next to every player who popped.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<PopCounter.I_a> f_x = this.f_v
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                        .name("anchor"))
                     .description("Where the counter sits around the player. Offsets below move it further (blocks, relative to your view)."))
                  .defaultValue(PopCounter.I_a.Right))
               .visible(() -> this.f_w.get()))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_y = this.f_v
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("offset-x")
            .description("Sideways offset in blocks (+ = to the right on your screen).")
            .defaultValue(Double.valueOf(0.0))
            .range(-3.0, 3.0)
            .sliderRange(-2.0, 2.0)
            .decimalPlaces(2)
            .visible(() -> this.f_w.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_z = this.f_v
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("offset-y")
            .description("Height offset in blocks.")
            .defaultValue(Double.valueOf(0.0))
            .range(-3.0, 3.0)
            .sliderRange(-2.0, 2.0)
            .decimalPlaces(2)
            .visible(() -> this.f_w.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_A = this.f_v
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("offset-z")
            .description("Depth offset in blocks (+ = towards you).")
            .defaultValue(Double.valueOf(0.0))
            .range(-3.0, 3.0)
            .sliderRange(-2.0, 2.0)
            .decimalPlaces(2)
            .visible(() -> this.f_w.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Double> f_B = this.f_v
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("badge-scale")
            .description("Size of the counter.")
            .defaultValue(Double.valueOf(1.0))
            .range(0.4, 2.5)
            .sliderRange(0.5, 2.0)
            .decimalPlaces(2)
            .visible(() -> this.f_w.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_C = this.f_v
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("badge-range")
            .description("Players farther away get no counter.")
            .defaultValue(Integer.valueOf(64))
            .range(4, 256)
            .sliderRange(8, 160)
            .visible(() -> this.f_w.get())
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_D = this.f_v
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("badge-self").description("Also shows your own counter in third person.").defaultValue(false).visible(() -> this.f_w.get()).build());
   private static final Map<UUID, Integer> f_E = new HashMap<>();
   private static ClientLevel f_F;
   private static int f_G;
   private static final Object f_H = new Object() {
      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
         if (var1.f_a instanceof ClientboundEntityEventPacket var2 && (var2.getEventId() == 35 || var2.getEventId() == 3)) {
            Minecraft.getInstance().execute(() -> PopCounter.a(var2));
         }
      }

      @com.duelsenjoyer.client.event.EventHandler
      private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.level != PopCounter.f_F) {
            PopCounter.f_E.clear();
            PopCounter.f_F = var2.level;
         }

         if (++PopCounter.f_G >= 20 && !PopCounter.f_E.isEmpty()) {
            PopCounter.f_G = 0;
            ClientPacketListener var3 = var2.getConnection();
            ClientLevel var4 = var2.level;
            if (var3 != null && var4 != null) {
               PopCounter.f_E.keySet().removeIf(var2x -> var3.getPlayerInfo(var2x) == null && var4.getEntity(var2x) == null);
            }
         }
      }
   };
   private final Map<UUID, PopCounter.I_b> f_I = new HashMap<>();
   private long f_J;
   private long f_K;
   private static ItemStack f_L;

   public PopCounter() {
      super(
         com.duelsenjoyer.client.module.Category.MISC,
         "pop-counter",
         "Counts totem pops per player: a smooth counter floats next to them (place it anywhere around the player) and chat lines only you see."
      );
      this.chatFeedback = false;
      f_o = this;
   }

   public static int a(UUID var0) {
      Integer var1 = f_E.get(var0);
      return var1 == null ? 0 : var1;
   }

   private static void a(ClientboundEntityEventPacket var0) {
      ClientLevel var1 = Minecraft.getInstance().level;
      if (var1 != null) {
         Entity var2 = var0.getEntity(var1);
         if (var2 instanceof LivingEntity) {
            UUID var3 = var2.getUUID();
            int var4;
            if (var0.getEventId() == 35) {
               var4 = f_E.merge(var3, 1, Integer::sum);
            } else {
               Integer var5 = f_E.remove(var3);
               var4 = var5 == null ? 0 : var5;
            }

            PopCounter var7 = f_o;
            if (var7 != null && var7.isActive() && var2 instanceof Player var6) {
               var7.a(var6, var0.getEventId(), var4);
            }
         }
      }
   }

   private void a(Player var1, byte var2, int var3) {
      boolean var4 = var1 == this.mc.player;
      if (!var4 || this.f_s.get()) {
         String var5 = var1.getName().getString();
         boolean var6 = !var4 && com.duelsenjoyer.client.util.FriendsManager.a().a(var5);
         if (!var6 || !this.f_t.get()) {
            if (var2 == 35) {
               if (this.f_q.get()) {
                  String var7 = var4
                     ? com.duelsenjoyer.client.Lang.a(var3 == 1 ? "You popped %d totem" : "You popped %d totems", var3)
                     : com.duelsenjoyer.client.Lang.a(var3 == 1 ? "%s popped %d totem" : "%s popped %d totems", var5, var3);
                  ChatSoundHelper.a(this.title, this.a(var7, var5, var4, var6));
               }

               if (this.f_u.get() && !var4 && !var6) {
                  ChatSoundHelper.a("tab", 0.85F + 0.06F * Math.min(8, var3), 0.7F);
               }
            } else if (this.f_r.get() && var3 > 0) {
               String var8 = var4
                  ? com.duelsenjoyer.client.Lang.a(var3 == 1 ? "You died after popping %d totem" : "You died after popping %d totems", var3)
                  : com.duelsenjoyer.client.Lang.a(var3 == 1 ? "%s died after popping %d totem" : "%s died after popping %d totems", var5, var3);
               ChatSoundHelper.a(this.title, this.a(var8, var5, var4, var6));
            }
         }
      }
   }

   private MutableComponent a(String var1, String var2, boolean var3, boolean var4) {
      int var5 = var3 ? 16765517 : (var4 ? 6094730 : 16739179);
      int var6 = var3 ? -1 : var1.indexOf(var2);
      return var6 < 0
         ? ChatSoundHelper.a(var1, 12566463)
         : ChatSoundHelper.a(var1.substring(0, var6), 12566463).append(ChatSoundHelper.a(var2, var5)).append(ChatSoundHelper.a(var1.substring(var6 + var2.length()), 12566463));
   }

   @Override
   public void onDeactivate() {
      this.f_I.clear();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderHudEvent var1) {
      if (this.f_w.get() && this.mc.level != null && this.mc.player != null && !this.mc.gui.hud.isHidden()) {
         if (!f_E.isEmpty() || !this.f_I.isEmpty()) {
            long var2 = System.nanoTime();
            float var4 = this.f_K == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - this.f_K) / 1.0E9F);
            this.f_K = var2;
            this.f_J++;
            double var5 = (double)this.f_C.get().intValue() * this.f_C.get().intValue();
            boolean var7 = this.mc.options.getCameraType().isFirstPerson();
            GuiGraphicsExtractor var8 = var1.f_a;
            Camera var9 = this.mc.gameRenderer.mainCamera();
            double var10 = Math.toRadians(var9.yRot());
            double var12 = -Math.cos(var10);
            double var14 = -Math.sin(var10);

            for (Player var17 : this.mc.level.players()) {
               int var18 = a(var17.getUUID());
               PopCounter.I_b var19 = this.f_I.get(var17.getUUID());
               if (var18 > 0 || var19 != null) {
                  boolean var20 = var17 == this.mc.player;
                  boolean var21 = var18 > 0
                     && var17.isAlive()
                     && (!var20 || this.f_D.get() && !var7)
                     && (var20 || this.mc.player.distanceToSqr(var17) <= var5);
                  if (var19 == null) {
                     var19 = new PopCounter.I_b();
                     var19.f_a = var18;
                     var19.f_b = var18;
                     var19.f_c = var2;
                     this.f_I.put(var17.getUUID(), var19);
                  } else if (var18 != var19.f_a) {
                     var19.f_b = var19.f_a;
                     var19.f_a = var18;
                     var19.f_c = var2;
                  }

                  var19.f_e = this.f_J;
                  var19.f_d = Render2DUtil.a(var19.f_d, var21 ? 1.0F : 0.0F, var21 ? 10.0F : 8.0F, var4);
                  if (!(var19.f_d < 0.01F) && (var19.f_a > 0 || var21)) {
                     Vec3 var22 = var17.getPosition(var1.f_b);
                     double var23 = var17.getBbHeight();
                     double var25 = var17.getBbWidth();
                     double var27;
                     double var29;
                     switch ((PopCounter.I_a)this.f_x.get()) {
                        case Above:
                           var27 = 0.0;
                           var29 = var23 + 0.55;
                           break;
                        case Below:
                           var27 = 0.0;
                           var29 = -0.25;
                           break;
                        case Left:
                           var27 = -(var25 * 0.5 + 0.45);
                           var29 = var23 * 0.62;
                           break;
                        case Right:
                           var27 = var25 * 0.5 + 0.45;
                           var29 = var23 * 0.62;
                           break;
                        default:
                           var27 = 0.0;
                           var29 = var23 * 0.5;
                     }

                     var27 += this.f_y.get();
                     var29 += this.f_z.get();
                     Vec3 var31 = var9.position();
                     double var32 = var31.x - var22.x;
                     double var34 = var31.z - var22.z;
                     double var36 = Math.max(1.0E-4, Math.hypot(var32, var34));
                     double var38 = this.f_A.get();
                     Vec3 var40 = new Vec3(var22.x + var12 * var27 + var32 / var36 * var38, var22.y + var29, var22.z + var14 * var27 + var34 / var36 * var38);
                     double[] var41 = Render2DUtil.a(var40);
                     if (var41 != null) {
                        float var42 = (float)var41[2];
                        float var43 = this.f_B.get().floatValue() * Math.max(0.55F, Math.min(1.25F, (float)Math.sqrt(8.0 / Math.max(1.0, var42))));
                        this.a(var8, var19, (float)var41[0], (float)var41[1], var43, var2, com.duelsenjoyer.client.util.FriendsManager.a().b(var17));
                     }
                  }
               }
            }

            if (this.f_J % 40L == 0L) {
               this.f_I.values().removeIf(var1x -> this.f_J - var1x.f_e > 40L);
            }
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, PopCounter.I_b var2, float var3, float var4, float var5, long var6, boolean var8) {
      float var9 = (float)(var6 - var2.f_c) / 1.0E9F;
      float var10 = var9 < 0.45F ? 1.0F + 0.35F * (1.0F - Render2DUtil.b(var9 / 0.45F)) : 1.0F;
      float var11 = Math.max(0.0F, 1.0F - var9 / 0.9F);
      float var12 = Render2DUtil.c(Math.min(1.0F, var9 / 0.35F));
      float var13 = var2.f_d;
      short var14 = -15043;
      int var15 = var8 && com.duelsenjoyer.client.util.FriendsManager.c() ? com.duelsenjoyer.client.util.FriendsManager.b() | 0xFF000000 : var14;
      String var16 = "×" + var2.f_a;
      String var17 = "×" + var2.f_b;
      float var18 = Math.max(Render2DUtil.a(var16), Render2DUtil.a(var17));
      float var19 = 10.0F;
      float var20 = 4.0F + var19 + 3.0F + var18 + 6.0F;
      float var21 = 13.0F;
      Matrix3x2fStack var22 = var1.pose();
      var22.pushMatrix();
      var22.translate(var3, var4);
      float var23 = var5 * var10 * (0.85F + 0.15F * var13);
      var22.scale(var23, var23);
      float var24 = -var20 / 2.0F;
      float var25 = -var21 / 2.0F;
      float var26 = var20 / 2.0F;
      float var27 = var21 / 2.0F;
      if (var11 > 0.01F) {
         Render2DUtil.b(var1, 0.0F, 0.0F, var20 * 0.9F, Render2DUtil.a(var14, 0.45F * var11 * var13));
      }

      Render2DUtil.b(var1, var24, var25, var26, var27, var21 / 2.0F, var15, var13);
      if (f_L == null) {
         f_L = new ItemStack(Items.TOTEM_OF_UNDYING);
      }

      var22.pushMatrix();
      var22.translate(var24 + 4.0F, -var19 / 2.0F);
      var22.scale(var19 / 16.0F, var19 / 16.0F);
      if (var13 > 0.3F) {
         var1.item(f_L, 0, 0);
      }

      var22.popMatrix();
      float var28 = var24 + 4.0F + var19 + 3.0F;
      float var29 = -4.0F;
      if (var12 < 1.0F && var2.f_b != var2.f_a && var2.f_b > 0) {
         Render2DUtil.b(var1, var17, var28, var29 - 6.0F * var12, 1.0F, Render2DUtil.a(-6232, var13 * (1.0F - var12)));
      }

      int var30 = Render2DUtil.a(-6232, -1, var11);
      Render2DUtil.b(var1, var16, var28, var29 + 6.0F * (1.0F - Math.min(1.0F, var12)), 1.0F, Render2DUtil.a(var30, var13 * Math.min(1.0F, var12 * 1.5F)));
      var22.popMatrix();
   }

   static {
      com.duelsenjoyer.client.event.EventBus.subscribe(f_H);
   }

   public enum I_a {
      Above("Above head"),
      Below("Below feet"),
      Left("Left"),
      Right("Right"),
      Custom("Custom (offsets only)");

      private final String display;

      I_a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }

   private static final class I_b {
      int f_a;
      int f_b;
      long f_c;
      float f_d;
      long f_e;
   }
}
