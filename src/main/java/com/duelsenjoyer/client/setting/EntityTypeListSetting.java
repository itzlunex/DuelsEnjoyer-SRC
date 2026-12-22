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

   private EntityTypeListSetting(String var1, String var2, String var3, List<EntityType<?>> var4, Consumer<List<EntityType<?>>> var5, Setting.VisibleCondition var6, Predicate<EntityType<?>> var7) {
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

   public static final class Builder extends Setting.Builder<EntityTypeListSetting.Builder, List<EntityType<?>>, EntityTypeListSetting> {
      private Predicate<EntityType<?>> f_g;

      public Builder() {
         super(new ArrayList<>());
      }

      public EntityTypeListSetting.Builder defaultValue(EntityType<?>... var1) {
         return this.defaultValue(new ArrayList<>(Arrays.asList(var1)));
      }

      public EntityTypeListSetting.Builder filter(Predicate<EntityType<?>> var1) {
         this.f_g = var1;
         return this;
      }

      public EntityTypeListSetting build() {
         return new EntityTypeListSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible, this.f_g);
      }

      @Override
      public EntityTypeListSetting buildSetting() {
         return this.build();
      }
   }
}
