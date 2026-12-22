package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class StringSetting extends Setting<String> {
   private StringSetting(String var1, String var2, String var3, String var4, Consumer<String> var5, Setting.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k);
   }

   @Override
   public void a(JsonElement var1) {
      this.e(var1.getAsString());
   }

   public static final class I_a extends Setting.I_b<StringSetting.I_a, String, StringSetting> {
      public I_a() {
         super("");
      }

      public StringSetting.I_a a() {
         return this;
      }

      public StringSetting c() {
         return new StringSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public StringSetting b() {
         return this.c();
      }
   }
}
