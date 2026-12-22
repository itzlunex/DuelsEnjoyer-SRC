package com.duelsenjoyer.client.module.render;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

public final class XRay extends com.duelsenjoyer.client.module.Module {
   private static XRay f_n;
   static final ThreadLocal<Boolean> f_m = ThreadLocal.withInitial(() -> Boolean.FALSE);
   private final com.duelsenjoyer.client.setting.Setting<List<Block>> f_o;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q;
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r;
   private volatile Set<Block> f_s = Set.of();
   private int f_t;
   private int f_u = -1;

   public XRay() {
      super(com.duelsenjoyer.client.module.Category.VISUALS, "xray", "X-Ray", "See only the blocks you choose (ores, chests, ...) - everything else becomes invisible.");
      f_n = this;
      this.chatFeedback = false;
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.settings.getDefaultGroup();
      this.f_o = var1.add(
         new com.duelsenjoyer.client.setting.BlockListSetting.Builder()
            .name("blocks")
            .description("Blocks that stay visible. Every other block is hidden.")
            .defaultValue(
               Blocks.DIAMOND_ORE,
               Blocks.DEEPSLATE_DIAMOND_ORE,
               Blocks.ANCIENT_DEBRIS,
               Blocks.EMERALD_ORE,
               Blocks.DEEPSLATE_EMERALD_ORE,
               Blocks.GOLD_ORE,
               Blocks.DEEPSLATE_GOLD_ORE,
               Blocks.NETHER_GOLD_ORE,
               Blocks.IRON_ORE,
               Blocks.DEEPSLATE_IRON_ORE,
               Blocks.REDSTONE_ORE,
               Blocks.DEEPSLATE_REDSTONE_ORE,
               Blocks.LAPIS_ORE,
               Blocks.DEEPSLATE_LAPIS_ORE,
               Blocks.COAL_ORE,
               Blocks.DEEPSLATE_COAL_ORE,
               Blocks.COPPER_ORE,
               Blocks.DEEPSLATE_COPPER_ORE,
               Blocks.NETHER_QUARTZ_ORE,
               Blocks.SPAWNER,
               Blocks.CHEST,
               Blocks.TRAPPED_CHEST,
               Blocks.BARREL,
               Blocks.ENDER_CHEST,
               Blocks.LAVA,
               Blocks.WATER
            )
            .build()
      );
      this.f_p = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("full-bright")
            .description("Visible blocks are lit at full brightness, even deep in dark caves.")
            .defaultValue(true)
            .onChanged(var1x -> this.e())
            .build()
      );
      this.f_q = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder().name("show-fluids").description("Water and lava stay visible when they are in the list.").defaultValue(true).onChanged(var1x -> this.e()).build()
      );
      this.f_r = var1.add(
         new com.duelsenjoyer.client.setting.BoolSetting.Builder()
            .name("no-cave-culling")
            .description("Keeps rendering chunks behind solid stone (needed to see ores through the ground). Costs a little FPS.")
            .defaultValue(true)
            .onChanged(var1x -> this.e())
            .build()
      );
   }

   @Override
   public void onActivate() {
      this.t();
      this.u();
   }

   @Override
   public void onDeactivate() {
      this.u();
   }

   private void e() {
      if (this.isActive()) {
         this.f_u = 4;
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.Post var1) {
      int var2 = this.f_o.get().hashCode();
      if (var2 != this.f_t) {
         this.t();
         this.e();
      }

      if (this.f_u >= 0 && --this.f_u < 0) {
         this.u();
      }
   }

   private void t() {
      List var1 = this.f_o.get();
      this.f_t = var1.hashCode();
      Set var2 = Collections.newSetFromMap(new IdentityHashMap());
      var2.addAll(var1);
      this.f_s = var2;
   }

   private void u() {
      if (this.mc.levelRenderer != null && this.mc.level != null) {
         this.mc.levelRenderer.invalidateCompiledGeometry(this.mc.level, this.mc.options, this.mc.gameRenderer.mainCamera(), this.mc.getBlockColors());
      }
   }

   private static XRay v() {
      XRay var0 = f_n;
      return var0 != null && var0.isActive() ? var0 : null;
   }

   private static XRay w() {
      XRay var0 = v();
      return var0 != null && f_m.get() ? var0 : null;
   }

   public static void a() {
      if (f_n != null && f_n.isActive()) {
         f_m.set(Boolean.TRUE);
      }
   }

   public static void b() {
      f_m.set(Boolean.FALSE);
   }

   public static boolean a(BlockState var0) {
      XRay var1 = f_n;
      return var1 != null && var1.f_s.contains(var0.getBlock());
   }

   public static boolean b(BlockState var0) {
      XRay var1 = w();
      return var1 != null && !var1.f_s.contains(var0.getBlock());
   }

   public static Boolean c(BlockState var0) {
      XRay var1 = w();
      return var1 == null ? null : var1.f_s.contains(var0.getBlock());
   }

   public static boolean a(BlockState var0, FluidState var1) {
      XRay var2 = w();
      if (var2 == null) {
         return false;
      } else {
         return !var2.f_q.get() ? true : !var2.f_s.contains(var1.createLegacyBlock().getBlock()) && !var2.f_s.contains(var0.getBlock());
      }
   }

   public static boolean c() {
      XRay var0 = w();
      return var0 != null && var0.f_p.get();
   }

   public static boolean d() {
      XRay var0 = w();
      return var0 != null && var0.f_r.get();
   }
}
