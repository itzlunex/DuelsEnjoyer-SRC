package com.duelsenjoyer.client.module.player;

import com.duelsenjoyer.client.setting.SettingGroup;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class NoEntityInteract extends com.duelsenjoyer.client.module.Module {
   private static NoEntityInteract f_m;
   private final SettingGroup f_n = this.f_f.a();
   private final com.duelsenjoyer.client.setting.Setting<NoEntityInteract.I_b> f_o = this.f_n
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("when"))
                     .c("Active when"))
                  .d(
                     "Holding Items = only while one of your hands holds an item from the lists below. Always = every item (you can then never hit an entity that stands in front of a block)."
                  ))
               .a(NoEntityInteract.I_b.HoldingItems))
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<NoEntityInteract.I_a> f_p = this.f_n
      .a(
         ((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)((com.duelsenjoyer.client.setting.EnumSetting.I_a)new com.duelsenjoyer.client.setting.EnumSetting.I_a()
                        .b("targets"))
                     .c("Ignore"))
                  .d(
                     "Which entities the crosshair looks through. Players = only players. Living = players and mobs. All = every entity except end crystals (so you can still break crystals)."
                  ))
               .a(NoEntityInteract.I_a.Players))
            .a()
      );
   private final SettingGroup f_q = this.f_f.a("Items");
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_r = this.f_q
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("pickaxes").d("Any pickaxe.").a(true).a((com.duelsenjoyer.client.setting.Setting.I_a)this::b).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_s = this.f_q
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("shovels").d("Any shovel.").a(true).a((com.duelsenjoyer.client.setting.Setting.I_a)this::b).a());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_t = this.f_q
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("axes")
            .d("Any axe. Off by default because axes are also weapons (shield breaking).")
            .a(false)
            .a((com.duelsenjoyer.client.setting.Setting.I_a)this::b)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_u = this.f_q
      .a(
         new com.duelsenjoyer.client.setting.BoolSetting.I_a()
            .b("blocks")
            .c("All blocks")
            .d(
               "Any block item. Note: the server refuses a solid block (obsidian, stone...) whose spot is inside an entity; levers, buttons, torches, carpets and other non-solid blocks always work."
            )
            .a(true)
            .a((com.duelsenjoyer.client.setting.Setting.I_a)this::b)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_v = this.f_q
      .a(
         new com.duelsenjoyer.client.setting.ItemListSetting.I_a()
            .b("items")
            .c("Other items")
            .d("Extra items that also count (crystals, buckets, flint and steel...).")
            .a(
               Items.END_CRYSTAL,
               Items.OBSIDIAN,
               Items.LEVER,
               Items.RESPAWN_ANCHOR,
               Items.GLOWSTONE,
               Items.BUCKET,
               Items.WATER_BUCKET,
               Items.LAVA_BUCKET,
               Items.FLINT_AND_STEEL,
               Items.FIRE_CHARGE,
               Items.TNT,
               Items.STONE_BUTTON
            )
            .a((com.duelsenjoyer.client.setting.Setting.I_a)this::b)
            .a()
      );

   public NoEntityInteract() {
      super(
         com.duelsenjoyer.client.module.Category.f_c,
         "no-entity-interact",
         "Mine and place through entities: when someone stands in front of a block, your crosshair targets the block behind them (only while holding the chosen items). Solid blocks still can't be placed inside an entity, non-solid ones (levers, buttons, torches) can."
      );
      f_m = this;
   }

   private boolean b() {
      return this.f_o.get() == NoEntityInteract.I_b.HoldingItems;
   }

   public static boolean a() {
      return f_m != null && f_m.i();
   }

   public static boolean a(Entity var0) {
      return a() && f_m.b(var0) && f_m.c();
   }

   public static void a(float var0) {
      if (a()) {
         Minecraft var1 = Minecraft.getInstance();
         if (var1.player != null && var1.level != null && var1.hitResult instanceof EntityHitResult var2) {
            if (f_m.b(var2.getEntity()) && f_m.c()) {
               Entity var5 = var1.getCameraEntity();
               if (var5 != null) {
                  HitResult var4 = var5.pick(var1.player.blockInteractionRange(), var0, false);
                  if (var4.getType() == Type.BLOCK) {
                     var1.hitResult = var4;
                     var1.crosshairPickEntity = null;
                  }
               }
            }
         }
      }
   }

   private boolean b(Entity var1) {
      if (var1 == null) {
         return false;
      }

      return switch ((NoEntityInteract.I_a)this.f_p.get()) {
         case Players -> var1 instanceof Player;
         case Living -> var1 instanceof LivingEntity;
         case All -> !(var1 instanceof EndCrystal);
      };
   }

   private boolean c() {
      if (this.f_o.get() == NoEntityInteract.I_b.Always) {
         return true;
      }

      Minecraft var1 = Minecraft.getInstance();
      if (var1.player == null) {
         return false;
      }

      ItemStack var2 = var1.player.getMainHandItem();
      return this.a(var2) || var2.isEmpty() && this.a(var1.player.getOffhandItem());
   }

   public static BlockHitResult a(HitResult var0) {
      if (a() && var0 instanceof EntityHitResult var1 && f_m.b(var1.getEntity())) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player != null && var2.level != null && f_m.f_o.get() != NoEntityInteract.I_b.Always && f_m.a(var2.player.getOffhandItem())) {
            Entity var3 = var2.getCameraEntity();
            if (var3 == null) {
               return null;
            }

            HitResult var4 = var3.pick(var2.player.blockInteractionRange(), 1.0F, false);
            return var4 instanceof BlockHitResult var5 && var4.getType() == Type.BLOCK ? var5 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean a(ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      } else if (this.f_r.get() && var1.is(ItemTags.PICKAXES)) {
         return true;
      } else if (this.f_s.get() && var1.is(ItemTags.SHOVELS)) {
         return true;
      } else if (this.f_t.get() && var1.is(ItemTags.AXES)) {
         return true;
      } else {
         return this.f_u.get() && var1.getItem() instanceof BlockItem ? true : this.f_v.get().contains(var1.getItem());
      }
   }

   public enum I_a {
      Players,
      Living,
      All;
   }

   public enum I_b {
      HoldingItems,
      Always;
   }
}
