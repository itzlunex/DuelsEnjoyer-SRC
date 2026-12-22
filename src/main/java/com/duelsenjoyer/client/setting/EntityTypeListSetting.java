package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;

public final class EntityTypeListSetting extends CollectionSetting<EntityType<?>, List<EntityType<?>>> {
   public final Predicate<EntityType<?>> f_a;

   private EntityTypeListSetting(String var1, String var2, String var3, List<EntityType<?>> var4, Consumer<List<EntityType<?>>> var5, Setting.I_a var6, Predicate<EntityType<?>> var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected List<EntityType<?>> a(List<EntityType<?>> var1) {
      return new ArrayList<>(var1);
   }

   public String a(EntityType<?> var1) {
      return BuiltInRegistries.ENTITY_TYPE.getKey(var1).toString();
   }

   public EntityType<?> b(String var1) {
      Identifier var2 = Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT).replace(' ', '_'));
      if (var2 != null && BuiltInRegistries.ENTITY_TYPE.containsKey(var2)) {
         EntityType var3 = (EntityType)BuiltInRegistries.ENTITY_TYPE.getValue(var2);
         return this.f_a != null && !this.f_a.test(var3) ? null : var3;
      } else {
         return null;
      }
   }

   @Override
   public EntityType<?> a(String var1) {
      return this.b(var1);
   }

   @Override
   public List<EntityType<?>> a() {
      ArrayList var1 = new ArrayList();

      for (EntityType var3 : BuiltInRegistries.ENTITY_TYPE) {
         if (this.f_a == null || this.f_a.test(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public static final class I_a extends Setting.I_b<EntityTypeListSetting.I_a, List<EntityType<?>>, EntityTypeListSetting> {
      private Predicate<EntityType<?>> f_g;

      public I_a() {
         super(new ArrayList<>());
      }

      public EntityTypeListSetting.I_a a(EntityType<?>... var1) {
         return this.a(new ArrayList<>(Arrays.asList(var1)));
      }

      public EntityTypeListSetting.I_a a(Predicate<EntityType<?>> var1) {
         this.f_g = var1;
         return this;
      }

      public EntityTypeListSetting a() {
         return new EntityTypeListSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public EntityTypeListSetting b() {
         return this.a();
      }
   }
}
