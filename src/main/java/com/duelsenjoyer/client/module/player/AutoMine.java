package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.util.Render3DUtil;
import com.duelsenjoyer.client.util.RotationUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoMine extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.settings.getDefaultGroup();
   private final SettingGroup f_n = this.settings.createGroup("Tools");
   private final SettingGroup f_o = this.settings.createGroup("Aim");
   private final SettingGroup f_p = this.settings.createGroup("Pause");
   private final com.duelsenjoyer.client.setting.Setting<AutoMine.I_b> f_q = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("mode"))
                  .description("Look At = mines the block under your crosshair. Vein = also mines every connected block of the same type within reach (whole ore veins)."))
               .defaultValue(AutoMine.I_b.LookAt))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("vein-only-ores")
            .title("Vein Only Ores")
            .description("Vein spreads only through ores, ancient debris and the blocks in your list. Off = through any block type (careful with stone).")
            .defaultValue(true)
            .visible(() -> this.f_q.get() == AutoMine.I_b.Vein)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_s = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("vein-limit")
            .description("Most blocks one vein may add.")
            .defaultValue(Integer.valueOf(24))
            .range(1, 128)
            .sliderRange(1, 64)
            .visible(() -> this.f_q.get() == AutoMine.I_b.Vein)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<AutoMine.I_a> f_t = this.f_m
      .add(
         ((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)((com.duelsenjoyer.client.setting.EnumSetting.Builder)new com.duelsenjoyer.client.setting.EnumSetting.Builder()
                     .name("block-filter"))
                  .description("All = every block. Only Listed = only the blocks in the list. Ignore Listed = everything except them."))
               .defaultValue(AutoMine.I_a.All))
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Block>> f_u = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.BlockListSetting.Builder()
            .name("blocks")
            .description("Blocks for the filter (and extra vein blocks).")
            .defaultValue(Blocks.ANCIENT_DEBRIS, Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE)
            .visible(() -> this.f_t.get() != AutoMine.I_a.All || this.f_q.get() == AutoMine.I_b.Vein)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_v = this.f_m
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("delay")
            .title("Delay Between Blocks")
            .description("Ticks to wait after a block broke before the next one (random inside the span).")
            .defaultValue(0.0, 2.0)
            .range(0.0, 40.0)
            .sliderRange(0.0, 20.0)
            .unit("ticks")
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_w = this.f_m
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-target").description("Outlines the block being mined (and the queued vein).").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_x = this.f_n
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("switch-tool").title("Best Tool").description("Holds the fastest proper tool for each block.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_y = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("tools-from-inventory")
            .description("Also takes tools from the main inventory (swapped into your hand slot).")
            .defaultValue(false)
            .visible(this.f_x::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_z = this.f_n
      .add(
         new com.duelsenjoyer.client.setting.IntSetting.Builder()
            .name("min-durability")
            .title("Save Tools Below")
            .description("Never uses a tool with this little durability left. If only such a tool can harvest the block, it is skipped.")
            .defaultValue(Integer.valueOf(10))
            .range(0, 200)
            .sliderRange(0, 50)
            .build()
      );
   private final com.duelsenjoyer.client.setting.RangeSetting f_A = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.RangeSetting.Builder()
            .name("rotation-speed")
            .description("Vein: how fast your head turns to the next block, degrees per tick (random inside the span).")
            .defaultValue(25.0, 40.0)
            .range(5.0, 180.0)
            .sliderRange(5.0, 120.0)
            .unit("°/t")
            .visible(() -> this.f_q.get() == AutoMine.I_b.Vein)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B = this.f_o
      .add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("human-aim")
            .description("Vein: human motion with hand tremor, small overshoots and a random spot on the block.")
            .defaultValue(true)
            .visible(() -> this.f_q.get() == AutoMine.I_b.Vein)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_C = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pause-near-players").description("Stops mining while another (non-friend) player is close.").defaultValue(true).build());
   private final com.duelsenjoyer.client.setting.Setting<Double> f_D = this.f_p
      .add(
         new com.duelsenjoyer.client.setting.DoubleSetting.Builder()
            .name("player-range")
            .description("How close a player must be to pause.")
            .defaultValue(Double.valueOf(8.0))
            .range(2.0, 64.0)
            .sliderRange(2.0, 32.0)
            .decimalPlaces(0)
            .visible(this.f_C::get)
            .build()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_E = this.f_p
      .add(new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("pause-in-menus").description("Stops mining while a menu, chat or inventory is open.").defaultValue(true).build());
   private final com.duelsenjoyer.client.util.pathing.PathingC f_F = new com.duelsenjoyer.client.util.pathing.PathingC(this);
   private final ArrayDeque<BlockPos> f_G = new ArrayDeque<>();
   private BlockPos f_H;
   private boolean f_I;
   private Block f_J;
   private int f_K;
   private boolean f_L;
   private BlockPos f_M;

   public AutoMine() {
      super(
         com.duelsenjoyer.client.module.Category.PLAYER,
         "auto-mine",
         "Auto Mine",
         "Mines for you: the block under your crosshair (Look At) or whole connected veins (Vein), with the best tool."
      );
   }

   @Override
   public void onActivate() {
      this.f_G.clear();
      this.f_H = null;
      this.f_K = 0;
      this.f_L = false;
   }

   @Override
   public void onDeactivate() {
      this.f_F.c();
      this.f_G.clear();
      this.f_H = null;
      this.f_L = false;
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.PreInventory var1) {
      LocalPlayer var2 = this.mc.player;
      if (var2 != null && this.mc.level != null && this.mc.gameMode != null) {
         boolean var3 = var2.isSpectator()
            || var2.isUsingItem()
            || this.f_E.get() && this.mc.gui.screen() != null
            || this.f_C.get() && com.duelsenjoyer.client.util.pathing.PathingF.a(this.f_D.get()) != null;
         if (var3) {
            this.e();
         } else {
            if (this.f_H != null && this.mc.level.getBlockState(this.f_H).isAir()) {
               this.a(this.f_H);
            }

            if (this.f_K > 0) {
               this.f_K--;
               this.e();
            } else {
               this.b();
               if (this.f_H == null) {
                  this.e();
               } else {
                  this.a();
                  com.duelsenjoyer.client.util.pathing.PathingC.I_b var4 = this.f_F.a(this.f_H);
                  this.f_L = true;
                  if (var4 == com.duelsenjoyer.client.util.pathing.PathingC.I_b.DONE) {
                     this.a(this.f_H);
                  } else if (var4 == com.duelsenjoyer.client.util.pathing.PathingC.I_b.FAILED) {
                     if (this.f_F.f_m && !this.f_H.equals(this.f_M)) {
                        this.f_M = this.f_H;
                        this.warning(com.duelsenjoyer.client.Lang.a("Only a tool that is about to break can harvest this block - skipped."));
                     }

                     if (this.f_I) {
                        this.f_G.remove(this.f_H);
                     }

                     this.f_H = null;
                     this.f_F.c();
                     this.f_L = false;
                     this.f_K = Math.max(this.f_K, 4);
                  }
               }
            }
         }
      }
   }

   private void a(BlockPos var1) {
      this.f_H = null;
      this.f_G.remove(var1);
      if (this.f_q.get() == AutoMine.I_b.Vein) {
         this.b(var1);
      }

      this.f_K = this.f_v.randomInt();
   }

   private void a() {
      this.f_F.f_c = !this.f_I;
      this.f_F.f_d = this.f_x.get();
      this.f_F.f_e = this.f_y.get();
      this.f_F.f_f = this.f_z.get();
      this.f_F.f_g = this.f_B.get();
      float var1 = (float)this.f_A.randomDouble();
      this.f_F.f_a = this.f_B.get() ? RotationUtil.I_f.a(var1, 0.35F).b(true) : new RotationUtil.I_f(var1, 1.0F, 0.0F, true, true, true);
   }

   private void b() {
      BlockPos var1 = this.c();
      if (this.f_H != null) {
         if (!this.f_I) {
            if (var1 == null || !var1.equals(this.f_H)) {
               this.f_H = null;
            }
         } else if (!this.mc.level.getBlockState(this.f_H).is(this.f_J)) {
            this.f_G.remove(this.f_H);
            this.f_H = null;
         }

         if (this.f_H != null) {
            return;
         }
      }

      if (this.f_q.get() == AutoMine.I_b.Vein && !this.f_G.isEmpty()) {
         this.f_H = this.d();
         if (this.f_H != null) {
            this.f_I = true;
            return;
         }
      }

      BlockState var2 = var1 == null ? null : this.mc.level.getBlockState(var1);
      if (var1 != null && this.a(var2, var1)) {
         if (var2.getBlock() != this.f_J) {
            this.f_G.clear();
            this.f_J = var2.getBlock();
         }

         this.f_H = var1;
         this.f_I = false;
      } else {
         if (this.f_q.get() == AutoMine.I_b.Vein) {
            this.f_H = this.d();
            this.f_I = this.f_H != null;
         }
      }
   }

   private BlockPos c() {
      return this.mc.hitResult instanceof BlockHitResult var1 && var1.getType() == Type.BLOCK ? var1.getBlockPos() : null;
   }

   private boolean a(BlockState var1, BlockPos var2) {
      if (!var1.isAir() && var1.getFluidState().isEmpty() && !(var1.getDestroySpeed(this.mc.level, var2) < 0.0F)) {
         return switch ((AutoMine.I_a)this.f_t.get()) {
            case All -> true;
            case OnlyListed -> this.f_u.get().contains(var1.getBlock());
            case IgnoreListed -> !this.f_u.get().contains(var1.getBlock());
         };
      } else {
         return false;
      }
   }

   private boolean a(Block var1) {
      if (!this.f_r.get()) {
         return true;
      } else if (var1 != Blocks.ANCIENT_DEBRIS && !this.f_u.get().contains(var1)) {
         String var2 = BuiltInRegistries.BLOCK.getKey(var1).getPath();
         return var2.endsWith("_ore");
      } else {
         return true;
      }
   }

   private void b(BlockPos var1) {
      Block var2 = this.f_J;
      if (var2 != null && this.a(var2)) {
         LocalPlayer var3 = this.mc.player;
         Vec3 var4 = var3.getEyePosition();
         double var5 = com.duelsenjoyer.client.util.pathing.PathingC.a() + 0.5;
         ArrayDeque var7 = new ArrayDeque();
         ArrayList var8 = new ArrayList();
         var7.add(var1);
         var8.add(var1);
         int var9 = 0;

         while (!var7.isEmpty() && var9 + this.f_G.size() < this.f_s.get()) {
            BlockPos var10 = (BlockPos)var7.poll();

            for (int var11 = -1; var11 <= 1; var11++) {
               for (int var12 = -1; var12 <= 1; var12++) {
                  for (int var13 = -1; var13 <= 1; var13++) {
                     if (var11 != 0 || var12 != 0 || var13 != 0) {
                        BlockPos var14 = var10.offset(var11, var12, var13);
                        if (!var8.contains(var14) && var8.size() <= 256) {
                           var8.add(var14);
                           BlockState var15 = com.duelsenjoyer.client.util.pathing.PathingH.b(var14);
                           if (var15 != null && var15.is(var2) && !(var4.distanceToSqr(Vec3.atCenterOf(var14)) > var5 * var5)) {
                              var7.add(var14);
                              if (!this.f_G.contains(var14) && this.a(var15, var14)) {
                                 this.f_G.add(var14);
                                 var9++;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private BlockPos d() {
      LocalPlayer var1 = this.mc.player;
      Vec3 var2 = var1.getEyePosition();
      double var3 = com.duelsenjoyer.client.util.pathing.PathingC.a();
      BlockPos var5 = null;
      double var6 = 1.7976931348623157E308;
      Iterator var8 = this.f_G.iterator();

      while (var8.hasNext()) {
         BlockPos var9 = (BlockPos)var8.next();
         BlockState var10 = com.duelsenjoyer.client.util.pathing.PathingH.b(var9);
         if (var10 != null && this.f_J != null && var10.is(this.f_J)) {
            double var11 = var2.distanceToSqr(Vec3.atCenterOf(var9));
            if (var11 > (var3 + 1.0) * (var3 + 1.0)) {
               var8.remove();
            } else if (var11 < var6 && com.duelsenjoyer.client.util.pathing.PathingC.a(var2, var9, var3, false) != null) {
               var6 = var11;
               var5 = var9;
            }
         } else {
            var8.remove();
         }
      }

      return var5;
   }

   private void e() {
      if (this.f_L) {
         this.f_L = false;
         this.f_F.c();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.RenderWorldEvent var1) {
      if (this.f_w.get()) {
         if (this.f_H != null) {
            Render3DUtil.a(new AABB(this.f_H), 809558271, -12525313, 2.0F, false);
         }

         for (BlockPos var3 : this.f_G) {
            if (!var3.equals(this.f_H)) {
               Render3DUtil.a(new AABB(var3), 0, -1874796289, 1.0F, true);
            }
         }
      }
   }

   public enum I_a {
      All,
      OnlyListed,
      IgnoreListed;
   }

   public enum I_b {
      LookAt,
      Vein;
   }
}
