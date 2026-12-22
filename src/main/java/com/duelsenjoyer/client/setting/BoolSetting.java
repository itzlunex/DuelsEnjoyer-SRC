package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;

public final class BoolSetting extends Setting<Boolean> {
   private BoolSetting(String var1, String var2, String var3, Boolean var4, Consumer<Boolean> var5, Setting.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public JsonElement b_() {
      return new JsonPrimitive(this.f_k);
   }

   @Override
   public void a(JsonElement var1) {
      this.e(var1.getAsBoolean());
   }

   public static final class I_a extends Setting.I_b<BoolSetting.I_a, Boolean, BoolSetting> {
      public I_a() {
         super(false);
      }

      public BoolSetting a() {
         return new BoolSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public BoolSetting b() {
         return this.a();
      }
   }
}
