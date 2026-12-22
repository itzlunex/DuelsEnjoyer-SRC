package com.duelsenjoyer.client.util.world;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public final class WorldF {
   private static final Direction[] f_a = Direction.values();
   private ClientLevel f_b;
   private LevelChunk f_c;
   private int f_d = -2147483648;
   private int f_e = -2147483648;
   private final MutableBlockPos f_f = new MutableBlockPos();

   public void a(ClientLevel var1) {
      if (var1 != this.f_b) {
         this.f_b = var1;
         this.f_c = null;
         this.f_d = -2147483648;
      }
   }

   public ClientLevel a() {
      return this.f_b;
   }

   public void b() {
      this.f_c = null;
      this.f_d = -2147483648;
   }

   private LevelChunk a(int var1, int var2) {
      if (var1 == this.f_d && var2 == this.f_e) {
         return this.f_c;
      }

      LevelChunk var3 = this.f_b == null ? null : this.f_b.getChunkSource().getChunk(var1, var2, ChunkStatus.FULL, false);
      this.f_c = var3;
      this.f_d = var1;
      this.f_e = var2;
      return var3;
   }

   public BlockState a(int var1, int var2, int var3) {
      if (this.f_b != null && var2 >= this.f_b.getMinY() && var2 < this.f_b.getMinY() + this.f_b.getHeight()) {
         LevelChunk var4 = this.a(var1 >> 4, var3 >> 4);
         return var4 == null ? null : var4.getBlockState(this.f_f.set(var1, var2, var3));
      } else {
         return null;
      }
   }

   public BlockState a(BlockPos var1) {
      return this.a(var1.getX(), var1.getY(), var1.getZ());
   }

   public static boolean a(BlockState var0) {
      return var0 != null && var0.getFluidState().is(FluidTags.LAVA);
   }

   public static boolean b(BlockState var0) {
      return var0 != null && !var0.getFluidState().isEmpty();
   }

   public static boolean c(BlockState var0) {
      Block var1 = var0.getBlock();
      return var1 instanceof BaseFireBlock
         || var1 instanceof CampfireBlock
         || var1 == Blocks.COBWEB
         || var1 == Blocks.SWEET_BERRY_BUSH
         || var1 == Blocks.WITHER_ROSE
         || var1 == Blocks.CACTUS
         || var1 == Blocks.POWDER_SNOW
         || var1 == Blocks.MAGMA_BLOCK
         || var1 == Blocks.LAVA_CAULDRON
         || var1 == Blocks.POINTED_DRIPSTONE
         || var1 == Blocks.NETHER_PORTAL
         || var1 == Blocks.END_PORTAL;
   }

   public static boolean d(BlockState var0) {
      Block var1 = var0.getBlock();
      return var1 == Blocks.BEDROCK
         || var1 == Blocks.BARRIER
         || var1 == Blocks.END_PORTAL_FRAME
         || var1 == Blocks.NETHER_PORTAL
         || var1 == Blocks.SPAWNER
         || var1 == Blocks.CHEST
         || var1 == Blocks.TRAPPED_CHEST
         || var1 == Blocks.ENDER_CHEST
         || var1 == Blocks.BARREL
         || var1 == Blocks.RESPAWN_ANCHOR
         || var1 == Blocks.REINFORCED_DEEPSLATE
         || var1 == Blocks.LODESTONE
         || var1 instanceof ShulkerBoxBlock;
   }

   public boolean b(int var1, int var2, int var3) {
      BlockState var4 = this.a(var1, var2, var3);
      return var4 != null && a(var4, this.f_b, this.f_f.set(var1, var2, var3));
   }

   public static boolean a(BlockState var0, ClientLevel var1, BlockPos var2) {
      return var0.getFluidState().isEmpty() && !c(var0) && var0.getCollisionShape(var1, var2).isEmpty();
   }

   public boolean a(BlockState var1, int var2, int var3, int var4) {
      if (!var1.isAir() && var1.getFluidState().isEmpty() && !d(var1)) {
         float var5 = var1.getDestroySpeed(this.f_b, this.f_f.set(var2, var3, var4));
         return var5 >= 0.0F && var5 < 60.0F;
      } else {
         return false;
      }
   }

   public boolean c(int var1, int var2, int var3) {
      for (Direction var7 : f_a) {
         BlockState var8 = this.a(var1 + var7.getStepX(), var2 + var7.getStepY(), var3 + var7.getStepZ());
         if (var8 == null || a(var8)) {
            return false;
         }
      }

      return true;
   }

   public int d(int var1, int var2, int var3) {
      int var4 = 0;

      for (Direction var8 : f_a) {
         BlockState var9 = this.a(var1 + var8.getStepX(), var2 + var8.getStepY(), var3 + var8.getStepZ());
         if (var9 == null) {
            return -1;
         }

         if (a(var9)) {
            var4++;
         }
      }

      return var4;
   }

   public boolean e(int var1, int var2, int var3) {
      BlockState var4 = this.a(var1, var2 + 1, var3);
      return var4 != null && var4.getBlock() instanceof FallingBlock;
   }

   public boolean f(int var1, int var2, int var3) {
      BlockState var4 = this.a(var1, var2 - 1, var3);
      return var4 != null && !c(var4) && var4.getFluidState().isEmpty() ? var4.isFaceSturdy(this.f_b, this.f_f.set(var1, var2 - 1, var3), Direction.UP) : false;
   }
}
