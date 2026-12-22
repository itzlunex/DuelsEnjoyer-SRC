package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import com.duelsenjoyer.client.mixin.MinecraftClientAccessor;
import java.util.List;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class FastUse extends com.duelsenjoyer.client.module.Module {
   private final SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<FastUse.I_a> f_n = this.f_m
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                     .b("mode"))
                  .d("All = every item. List = only the items in the list below (and blocks if enabled)."))
               .a(FastUse.I_a.List))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_o = this.f_m
      .a(new com.duelsenjoyer.client.setting.ItemListSetting.I_a().b("items").d("Items this works for in List mode.").a(Items.EXPERIENCE_BOTTLE, Items.END_CRYSTAL).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_p = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("blocks").d("In List mode also every block (= fast place).").a(false).a());
   private final com.duelsenjoyer.client.setting.RangeSetting f_q = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.RangeSetting.I_a()
            .b("cooldown")
            .d("Ticks between uses, random inside the span. 0 = fastest, 4 = vanilla, above 4 = slower than vanilla (20 ticks = 1 second).")
            .a(0.0, 0.0)
            .b(0.0, 40.0)
            .c(0.0, 20.0)
            .a("ticks")
            .a()
      );
   private int f_r;

   public FastUse() {
      super(com.duelsenjoyer.client.module.Category.f_c, "fast-use", "Changes how fast you can use items (faster or slower). Does not work on servers with an anticheat.");
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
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
      return this.f_n.get() == FastUse.I_a.All ? true : this.a(this.f_a.player.getMainHandItem()) || this.a(this.f_a.player.getOffhandItem());
   }

   private boolean a(ItemStack var1) {
      return var1.isEmpty() ? false : this.f_o.get().contains(var1.getItem()) || this.f_p.get() && var1.getItem() instanceof BlockItem;
   }

   public enum I_a {
      All,
      List;

      private static FastUse.I_a[] $values() {
         return new FastUse.I_a[]{All, List};
      }
   }
}
