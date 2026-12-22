package com.duelsenjoyer.client.e;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class C_b extends C_o<Block> {
   public final Predicate<Block> f_a;

   private C_b(String var1, String var2, String var3, Block var4, Consumer<Block> var5, C_o.I_a var6, Predicate<Block> var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected boolean a(Block var1) {
      return this.f_a == null || this.f_a.test(var1);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(BuiltInRegistries.BLOCK.getKey(this.f_k).toString());
   }

   @Override
   public void a(JsonElement var1) {
      Identifier var2 = Identifier.tryParse(var1.getAsString());
      if (var2 != null && BuiltInRegistries.BLOCK.containsKey(var2)) {
         this.e((Block)BuiltInRegistries.BLOCK.getValue(var2));
      }
   }

   public static final class I_a extends C_o.I_b<C_b.I_a, Block, C_b> {
      private Predicate<Block> f_g;

      public I_a() {
         super(Blocks.AIR);
      }

      public C_b.I_a a(Predicate<Block> var1) {
         this.f_g = var1;
         return this;
      }

      public C_b a() {
         return new C_b(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public C_b b() {
         return this.a();
      }
   }
}
