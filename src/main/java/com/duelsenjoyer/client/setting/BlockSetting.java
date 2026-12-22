package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class BlockSetting extends Setting<Block> {
   public final Predicate<Block> f_a;

   private BlockSetting(String var1, String var2, String var3, Block var4, Consumer<Block> var5, Setting.VisibleCondition var6, Predicate<Block> var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected boolean a(Block var1) {
      return this.f_a == null || this.f_a.test(var1);
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(BuiltInRegistries.BLOCK.getKey(this.value).toString());
   }

   @Override
   public void fromJson(JsonElement var1) {
      Identifier var2 = Identifier.tryParse(var1.getAsString());
      if (var2 != null && BuiltInRegistries.BLOCK.containsKey(var2)) {
         this.set((Block)BuiltInRegistries.BLOCK.getValue(var2));
      }
   }

   public static final class Builder extends Setting.Builder<BlockSetting.Builder, Block, BlockSetting> {
      private Predicate<Block> f_g;

      public Builder() {
         super(Blocks.AIR);
      }

      public BlockSetting.Builder filter(Predicate<Block> var1) {
         this.f_g = var1;
         return this;
      }

      public BlockSetting build() {
         return new BlockSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible, this.f_g);
      }

      @Override
      public BlockSetting buildSetting() {
         return this.build();
      }
   }
}
