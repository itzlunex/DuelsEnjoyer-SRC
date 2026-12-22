package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class BoolSetting extends Setting<Boolean> {
   private BoolSetting(String var1, String var2, String var3, Boolean var4, Consumer<Boolean> var5, Setting.VisibleCondition var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void fromJson(JsonElement var1) {
      this.set(var1.getAsBoolean());
   }

   public static final class Builder extends Setting.Builder<BoolSetting.Builder, Boolean, BoolSetting> {
      public Builder() {
         super(false);
      }

      public BoolSetting build() {
         return new BoolSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }

      @Override
      public BoolSetting buildSetting() {
         return this.build();
      }
   }
}
