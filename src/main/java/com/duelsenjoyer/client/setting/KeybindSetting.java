package com.duelsenjoyer.client.setting;

import com.duelsenjoyer.client.util.Keybind;
import com.google.gson.JsonElement;
import java.util.function.Consumer;

public final class KeybindSetting extends Setting<Keybind> {
   private final Runnable f_a;

   private KeybindSetting(String var1, String var2, String var3, Keybind var4, Consumer<Keybind> var5, Setting.VisibleCondition var6, Runnable var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected Keybind a(Keybind var1) {
      return var1.b();
   }

   public void a(boolean var1, int var2, int var3) {
      if (var3 == 1 && this.f_a != null && this.value.a(var1, var2)) {
         this.f_a.run();
      }
   }

   @Override
   public JsonElement toJson() {
      return this.value.h();
   }

   @Override
   public void fromJson(JsonElement var1) {
      this.value.a(var1);
      this.onChanged();
   }

   public static final class Builder extends Setting.Builder<KeybindSetting.Builder, Keybind, KeybindSetting> {
      private Runnable f_g;

      public Builder() {
         super(Keybind.a());
      }

      public KeybindSetting.Builder onPress(Runnable var1) {
         this.f_g = var1;
         return this;
      }

      public KeybindSetting build() {
         return new KeybindSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible, this.f_g);
      }

      @Override
      public KeybindSetting buildSetting() {
         return this.build();
      }
   }
}
