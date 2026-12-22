package com.duelsenjoyer.client.d.e;

import com.duelsenjoyer.client.e.C_q;
import com.duelsenjoyer.client.mixin.MinecraftClientAccessor;
import java.util.List;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class C_h extends com.duelsenjoyer.client.d.C_b {
   private final C_q f_m = this.f_f.a();
   private final com.duelsenjoyer.client.e.C_o<C_h.I_a> f_n = this.f_m
      .a(
         ((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)((com.duelsenjoyer.client.e.C_h.I_a)new com.duelsenjoyer.client.e.C_h.I_a()
                     .b("mode"))
                  .d("All = every item. List = only the items in the list below (and blocks if enabled)."))
               .a(C_h.I_a.List))
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<List<Item>> f_o = this.f_m
      .a(new com.duelsenjoyer.client.e.C_j.I_a().b("items").d("Items this works for in List mode.").a(Items.EXPERIENCE_BOTTLE, Items.END_CRYSTAL).a());
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p = this.f_m
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("blocks").d("In List mode also every block (= fast place).").a(false).a());
   private final com.duelsenjoyer.client.e.C_n f_q = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("cooldown")
            .d("Ticks between uses, random inside the span. 0 = fastest, 4 = vanilla, above 4 = slower than vanilla (20 ticks = 1 second).")
            .a(0.0, 0.0)
            .b(0.0, 40.0)
            .c(0.0, 20.0)
            .a("ticks")
            .a()
      );
   private int f_r;

   public C_h() {
      super(com.duelsenjoyer.client.d.C_a.f_c, "fast-use", "Changes how fast you can use items (faster or slower). Does not work on servers with an anticheat.");
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_c var1) {
      if (this.f_a.player != null) {
         MinecraftClientAccessor var2 = (MinecraftClientAccessor)this.f_a;
         int var3 = var2.ismet$getItemUseCooldown();
         if (var3 > this.f_r && this.a()) {
            var3 = this.f_q.e();
            var2.ismet$setItemUseCooldown(var3);
         }

         this.f_r = var3;
      }
   }

   private boolean a() {
      return this.f_n.get() == C_h.I_a.All ? true : this.a(this.f_a.player.getMainHandItem()) || this.a(this.f_a.player.getOffhandItem());
   }

   private boolean a(ItemStack var1) {
      return var1.isEmpty() ? false : this.f_o.get().contains(var1.getItem()) || this.f_p.get() && var1.getItem() instanceof BlockItem;
   }

   public enum I_a {
      All,
      List;

      private static C_h.I_a[] $values() {
         return new C_h.I_a[]{All, List};
      }
   }
}
