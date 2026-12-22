package com.duelsenjoyer.client.setting;

import com.duelsenjoyer.client.util.Keybind;
import com.google.gson.JsonElement;
import java.util.function.Consumer;

public final class KeybindSetting extends Setting<Keybind> {
   private final Runnable f_a;

   private KeybindSetting(String var1, String var2, String var3, Keybind var4, Consumer<Keybind> var5, Setting.I_a var6, Runnable var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
   }

   protected Keybind a(Keybind var1) {
      return var1.b();
   }

   public void a(boolean var1, int var2, int var3) {
      if (var3 == 1 && this.f_a != null && this.f_k.a(var1, var2)) {
         this.f_a.run();
      }
   }

   @Override
   public JsonElement b_() {
      return this.f_k.h();
   }

   @Override
   public void a(JsonElement var1) {
      this.f_k.a(var1);
      this.i();
   }

   public static final class I_a extends Setting.I_b<KeybindSetting.I_a, Keybind, KeybindSetting> {
      private Runnable f_g;

      public I_a() {
         super(Keybind.a());
      }

      public KeybindSetting.I_a a(Runnable var1) {
         this.f_g = var1;
         return this;
      }

      public KeybindSetting a() {
         return new KeybindSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e, this.f_g);
      }

      @Override
      public KeybindSetting b() {
         return this.a();
      }
   }
}
