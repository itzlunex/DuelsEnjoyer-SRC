package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.util.RotationUtil;
import com.duelsenjoyer.client.util.InventoryUtil;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class ArmorStandCheat extends com.duelsenjoyer.client.module.Module {
   private static final double f_m = 1.0E-4;
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_n;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private final com.duelsenjoyer.client.setting.Setting<Double> f_s;
   private final com.duelsenjoyer.client.setting.RangeSetting f_t;
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w;
   private final Int2LongOpenHashMap f_x = new Int2LongOpenHashMap();
   private final BlockPos[] f_y = new BlockPos[2];
   private int f_z;
   private long f_A;
   private long f_B = -1L;
   private boolean f_C;
   private volatile boolean f_D;

   public ArmorStandCheat() {
      super(
         com.duelsenjoyer.client.module.Category.DUELS_ENJOYER,
         "armor-stand-cheat",
         "Armor Stand Cheat",
         "Places armor stands right in front of players holding chosen items (crystals, mace, ...). Silent aim, your camera never moves."
      );
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      com.duelsenjoyer.client.setting.SettingGroup var2 = this.settings.createGroup("Placing");
      this.f_n = var1.add(
         new com.duelsenjoyer.client.setting.ItemListSetting.Builder()
            .name("items")
            .title("Trigger items")
            .description("Place in front of players holding one of these.")
            .defaultValue(Items.END_CRYSTAL, Items.MACE)
            .build()
      );
      this.f_o = var1.add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("check-offhand").title("Check offhand").description("Also react to the item in their offhand.").defaultValue(true).build());
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("target-range")
            .title("Target range")
            .description("Players further away than this (blocks) are ignored.")
            .defaultValue(Double.valueOf(6.0))
            .range(1.0, 10.0)
            .sliderRange(1.0, 10.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("instant-scan")
            .title("Instant reaction")
            .description("Reacts the moment a player switches to a trigger item (equipment packet) instead of on the next tick.")
            .defaultValue(true)
            .build()
      );
      this.f_r = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("both-blocks")
            .title("Cover both blocks")
            .description("Player stands between two blocks: place in front of both.")
            .defaultValue(true)
            .build()
      );
      this.f_s = var2.add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("place-range")
            .title("Place range")
            .description("Your reach for placing (blocks). Vanilla allows about 4.5.")
            .defaultValue(Double.valueOf(4.5))
            .range(1.0, 6.0)
            .sliderRange(1.0, 6.0)
            .decimalPlaces(1)
            .build()
      );
      this.f_t = var2.add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Delay")
            .description("Ticks between two placements (20 = 1 second), random inside the span. 0 = as fast as possible.")
            .defaultValue(0.0, 0.0)
            .range(0.0, 40.0)
            .sliderRange(0.0, 20.0)
            .unit("ticks")
            .build()
      );
      this.f_u = var2.add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("target-cooldown")
            .title("Same player again after (ticks)")
            .description("Ticks before placing in front of the same player again.")
            .defaultValue(Integer.valueOf(5))
            .range(0, 100)
            .sliderRange(0, 60)
            .build()
      );
      this.f_v = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("from-inventory")
            .title("Take from inventory")
            .description("Also use armor stands from the main inventory (swapped into your hand for the click and back).")
            .defaultValue(true)
            .build()
      );
      this.f_w = var2.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("rotate")
            .title("Rotate")
            .description("Silently looks at the spot for the placement (server only, camera stays). Off = no rotation at all (more obvious to anti-cheats).")
            .defaultValue(true)
            .build()
      );
      this.chatFeedback = false;
   }

   @Override
   public void onActivate() {
      this.f_x.clear();
      this.f_A = 0L;
      this.f_B = -1L;
      this.f_C = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      this.a();
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.PacketReceiveEvent.I_a var1) {
      if (this.f_q.get() && !this.f_D && var1.f_a instanceof ClientboundSetEquipmentPacket) {
         this.f_D = true;
         this.mc.execute(() -> this.mc.execute(() -> {
            this.f_D = false;
            this.a();
         }));
      }
   }

   private void a() {
      LocalPlayer var1 = this.mc.player;
      if (this.isActive() && var1 != null && this.mc.level != null && this.mc.gameMode != null && this.mc.gui.screen() == null) {
         long var2 = InventoryUtil.b();
         if (var2 >= this.f_A && (this.f_B == -1L || var2 > this.f_B)) {
            this.f_B = -1L;
            if ((var2 & 255L) == 0L && !this.f_x.isEmpty()) {
               ClientLevel var4 = this.mc.level;
               this.f_x.keySet().removeIf(var1x -> var4.getEntity(var1x) == null);
            }

            com.duelsenjoyer.client.util.SlotRef var9 = this.b();
            if (!var9.a()) {
               if (!this.f_C) {
                  this.f_C = true;
                  this.warning("No armor stands found.");
               }
            } else {
               this.f_C = false;
               double var5 = this.f_p.get() * this.f_p.get();

               for (Player var8 : this.mc.level.players()) {
                  if (this.a(var1, var8, var5, var2)) {
                     this.a(var1, var8);
                     if (this.f_z != 0) {
                        this.f_x.put(var8.getId(), var2);
                        this.f_A = var2 + this.f_t.randomInt();
                        this.a(var9);
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private com.duelsenjoyer.client.util.SlotRef b() {
      com.duelsenjoyer.client.util.SlotRef var1 = InventoryUtil.a(Items.ARMOR_STAND);
      if (!var1.a() && this.f_v.get()) {
         var1 = InventoryUtil.a(var0 -> var0.is(Items.ARMOR_STAND), 9, 35);
      }

      return var1;
   }

   private boolean a(LocalPlayer var1, Player var2, double var3, long var5) {
      if (var2 == var1 || !var2.isAlive() || var2.isSpectator() || var1.distanceToSqr(var2) > var3) {
         return false;
      }

      if (com.duelsenjoyer.client.util.FriendsManager.a(var2, com.duelsenjoyer.client.util.FriendsManager.I_a.BLOCKING)) {
         return false;
      }

      long var7 = this.f_x.getOrDefault(var2.getId(), -9223372036854775808L);
      if (var7 != -9223372036854775808L && var5 - var7 < this.f_u.get().intValue()) {
         return false;
      }

      List var9 = this.f_n.get();

      for (int var10 = 0; var10 < var9.size(); var10++) {
         Item var11 = (Item)var9.get(var10);
         if (var2.getMainHandItem().is(var11) || this.f_o.get() && var2.getOffhandItem().is(var11)) {
            return true;
         }
      }

      return false;
   }

   private void a(LocalPlayer var1, Player var2) {
      this.f_z = 0;
      Direction var3 = Direction.fromYRot(var2.getYHeadRot());
      AABB var4 = var2.getBoundingBox();
      int var5 = (int)Math.floor(var4.minY + 1.0E-4);
      boolean var6 = this.f_r.get();
      if (var3.getStepX() != 0) {
         int var7 = var3.getStepX() > 0 ? (int)Math.floor(var4.maxX - 1.0E-4) + 1 : (int)Math.floor(var4.minX + 1.0E-4) - 1;
         int var8 = var6 ? (int)Math.floor(var4.minZ + 1.0E-4) : (int)Math.floor(var2.getZ());
         int var9 = var6 ? (int)Math.floor(var4.maxZ - 1.0E-4) : var8;

         for (int var10 = var8; var10 <= var9 && this.f_z < 2; var10++) {
            this.a(var1, new BlockPos(var7, var5, var10));
         }
      } else {
         int var11 = var3.getStepZ() > 0 ? (int)Math.floor(var4.maxZ - 1.0E-4) + 1 : (int)Math.floor(var4.minZ + 1.0E-4) - 1;
         int var12 = var6 ? (int)Math.floor(var4.minX + 1.0E-4) : (int)Math.floor(var2.getX());
         int var13 = var6 ? (int)Math.floor(var4.maxX - 1.0E-4) : var12;

         for (int var14 = var12; var14 <= var13 && this.f_z < 2; var14++) {
            this.a(var1, new BlockPos(var14, var5, var11));
         }
      }
   }

   private void a(LocalPlayer var1, BlockPos var2) {
      BlockPos var3 = var2.below();
      Vec3 var4 = new Vec3(var3.getX() + 0.5, var3.getY() + 1.0, var3.getZ() + 0.5);
      double var5 = this.f_s.get();
      if (!(var1.getEyePosition().distanceToSqr(var4) > var5 * var5)) {
         if (this.mc.level.getBlockState(var3).isRedstoneConductor(this.mc.level, var3)) {
            if (var1.isShiftKeyDown() || !com.duelsenjoyer.client.util.ChunkCacheUtil.a(this.mc.level.getBlockState(var3).getBlock())) {
               AABB var7 = EntityTypes.ARMOR_STAND.getDimensions().makeBoundingBox(Vec3.atBottomCenterOf(var2));
               if (this.mc.level.noCollision(null, var7) && this.mc.level.getEntities(null, var7).isEmpty()) {
                  this.f_y[this.f_z++] = var3;
               }
            }
         }
      }
   }

   private void a(com.duelsenjoyer.client.util.SlotRef var1) {
      int var2 = this.f_z;
      BlockPos var3 = this.f_y[0];
      BlockPos var4 = var2 > 1 ? this.f_y[1] : null;
      Runnable var5 = () -> {
         this.f_B = -1L;
         if (this.isActive() && this.mc.player != null && this.mc.gameMode != null) {
            com.duelsenjoyer.client.util.SlotRef var3x = this.b();
            if (var3x.a()) {
               InventoryUtil.b(var3x.h(), var3xx -> {
                  this.a(var3xx, var3);
                  if (var4 != null) {
                     this.a(var3xx, var4);
                  }
               });
            }
         }
      };
      if (!this.f_w.get()) {
         var5.run();
      } else {
         Vec3 var6 = new Vec3(var3.getX() + 0.5, var3.getY() + 1.0, var3.getZ() + 0.5);
         if (var4 != null) {
            var6 = var6.add(var4.getX() + 0.5, var4.getY() + 1.0, var4.getZ() + 0.5).scale(0.5);
         }

         this.f_B = InventoryUtil.b() + 4L;
         RotationUtil.a(var6, 70, var5);
      }
   }

   private void a(InteractionHand var1, BlockPos var2) {
      BlockHitResult var3 = new BlockHitResult(new Vec3(var2.getX() + 0.5, var2.getY() + 1.0, var2.getZ() + 0.5), Direction.UP, var2, false);
      this.mc.gameMode.useItemOn(this.mc.player, var1, var3);
      com.duelsenjoyer.client.util.EntityUtil.a(this.mc.player, var1);
   }
}
