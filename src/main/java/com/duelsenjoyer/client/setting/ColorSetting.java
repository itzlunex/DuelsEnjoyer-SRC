package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class ColorSetting extends Setting<SettingColor> {
   private ColorSetting(String var1, String var2, String var3, SettingColor var4, Consumer<SettingColor> var5, Setting.VisibleCondition var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   protected SettingColor a(SettingColor var1) {
      return var1.a();
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(String.format("%08X", this.value.b()));
   }

   @Override
   public void fromJson(JsonElement var1) {
      int var2 = (int)Long.parseLong(var1.getAsString(), 16);
      this.set(new SettingColor(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, var2 >>> 24));
   }

   public static final class Builder extends Setting.Builder<ColorSetting.Builder, SettingColor, ColorSetting> {
      public Builder() {
         super(new SettingColor(255, 255, 255));
      }

      public ColorSetting.Builder defaultValue(int var1, int var2, int var3, int var4) {
         return this.defaultValue(new SettingColor(var1, var2, var3, var4));
      }

      public ColorSetting build() {
         return new ColorSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }

      @Override
      public ColorSetting buildSetting() {
         return this.build();
      }
   }
}
