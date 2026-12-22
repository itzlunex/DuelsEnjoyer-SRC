package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class BlockListSetting extends CollectionSetting<Block, List<Block>> {
   public final Predicate<Block> f_a;

   private BlockListSetting(String var1, String var2, String var3, List<Block> var4, Consumer<List<Block>> var5, Setting.I_a var6, Predicate<Block> var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected List<Block> a(List<Block> var1) {
      return new ArrayList<>(var1);
   }

   public String a(Block var1) {
      return BuiltInRegistries.BLOCK.getKey(var1).toString();
   }

   public Block b(String var1) {
      Identifier var2 = Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT).replace(' ', '_'));
      if (var2 != null && BuiltInRegistries.BLOCK.containsKey(var2)) {
         Block var3 = (Block)BuiltInRegistries.BLOCK.getValue(var2);
         return var3 == Blocks.AIR || this.f_a != null && !this.f_a.test(var3) ? null : var3;
      } else {
         return null;
      }
   }

   @Override
   public Block a(String var1) {
      return this.b(var1);
   }

   @Override
   public List<Block> a() {
      ArrayList<Block> var1 = new ArrayList<>();
      Stream<Block> var2 = BuiltInRegistries.BLOCK.stream();

      for (Block var4 : (Iterable<Block>)var2::iterator) {
         if (var4 != Blocks.AIR && (this.f_a == null || this.f_a.test(var4))) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static final class I_a extends Setting.I_b<BlockListSetting.I_a, List<Block>, BlockListSetting> {
      private Predicate<Block> f_g;

      public I_a() {
         super(new ArrayList<>());
      }

      public BlockListSetting.I_a a(Block... var1) {
         return this.a(new ArrayList<>(Arrays.asList(var1)));
      }

      public BlockListSetting.I_a a(Predicate<Block> var1) {
         this.f_g = var1;
         return this;
      }

      public BlockListSetting a() {
         return new BlockListSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public BlockListSetting b() {
         return this.a();
      }
   }
}
