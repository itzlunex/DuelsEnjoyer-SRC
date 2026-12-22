package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class EnumSetting<T extends Enum<?>> extends Setting<T> {
   private EnumSetting(String var1, String var2, String var3, T var4, Consumer<T> var5, Setting.VisibleCondition var6) {
      super(var1, var2, var3, (T)var4, var5, var6);
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.value.name());
   }

   @Override
   public void fromJson(JsonElement var1) {
      String var2 = var1.getAsString();

      for (Enum var6 : (Enum[])this.defaultValue.getDeclaringClass().getEnumConstants()) {
         Enum var7 = var6;
         if (var7.name().equals(var2)) {
            this.set((T)var7);
            return;
         }
      }

      this.reset();
   }

   public static final class Builder<T extends Enum<?>> extends Setting.Builder<EnumSetting.Builder<T>, T, EnumSetting<T>> {
      public Builder() {
         super(null);
      }

      public EnumSetting<T> build() {
         return new EnumSetting<>(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }

      @Override
      public EnumSetting<T> buildSetting() {
         return this.build();
      }
   }
}
