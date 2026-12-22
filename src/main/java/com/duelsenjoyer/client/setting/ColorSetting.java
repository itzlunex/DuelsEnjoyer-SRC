package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class ColorSetting extends Setting<SettingColor> {
   private ColorSetting(String var1, String var2, String var3, SettingColor var4, Consumer<SettingColor> var5, Setting.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   protected SettingColor a(SettingColor var1) {
      return var1.a();
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(String.format("%08X", this.f_k.b()));
   }

   @Override
   public void a(JsonElement var1) {
      int var2 = (int)Long.parseLong(var1.getAsString(), 16);
      this.e(new SettingColor(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, var2 >>> 24));
   }

   public static final class I_a extends Setting.I_b<ColorSetting.I_a, SettingColor, ColorSetting> {
      public I_a() {
         super(new SettingColor(255, 255, 255));
      }

      public ColorSetting.I_a a(int var1, int var2, int var3, int var4) {
         return this.a(new SettingColor(var1, var2, var3, var4));
      }

      public ColorSetting a() {
         return new ColorSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public ColorSetting b() {
         return this.a();
      }
   }
}
