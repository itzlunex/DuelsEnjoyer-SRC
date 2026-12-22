package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class StringSetting extends Setting<String> {
   private StringSetting(String var1, String var2, String var3, String var4, Consumer<String> var5, Setting.VisibleCondition var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void fromJson(JsonElement var1) {
      this.set(var1.getAsString());
   }

   public static final class Builder extends Setting.Builder<StringSetting.Builder, String, StringSetting> {
      public Builder() {
         super("");
      }

      public StringSetting.Builder multiline() {
         return this;
      }

      public StringSetting build() {
         return new StringSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }

      @Override
      public StringSetting buildSetting() {
         return this.build();
      }
   }
}
