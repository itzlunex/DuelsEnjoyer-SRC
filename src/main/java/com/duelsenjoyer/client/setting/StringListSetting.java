package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public final class StringListSetting extends CollectionSetting<String, List<String>> {
   private StringListSetting(String var1, String var2, String var3, List<String> var4, Consumer<List<String>> var5, Setting.I_a var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   protected List<String> a(List<String> var1) {
      return new ArrayList<>(var1);
   }

   @Override
   public String a(String var1) {
      return var1;
   }

   @Override
   public List<String> a() {
      return List.of();
   }

   public static final class I_a extends Setting.I_b<StringListSetting.I_a, List<String>, StringListSetting> {
      public I_a() {
         super(new ArrayList<>());
      }

      public StringListSetting.I_a a(String... var1) {
         return this.a(new ArrayList<>(Arrays.asList(var1)));
      }

      public StringListSetting a() {
         return new StringListSetting(this.f_b, this.f_a, this.f_c, this.f_d, this.f_f, this.f_e);
      }

      @Override
      public StringListSetting b() {
         return this.a();
      }
   }
}
