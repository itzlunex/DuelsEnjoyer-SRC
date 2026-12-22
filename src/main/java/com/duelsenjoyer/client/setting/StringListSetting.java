package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public final class StringListSetting extends CollectionSetting<String, List<String>> {
   private StringListSetting(String var1, String var2, String var3, List<String> var4, Consumer<List<String>> var5, Setting.VisibleCondition var6) {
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

   public static final class Builder extends Setting.Builder<StringListSetting.Builder, List<String>, StringListSetting> {
      public Builder() {
         super(new ArrayList<>());
      }

      public StringListSetting.Builder defaultValue(String... var1) {
         return this.defaultValue(new ArrayList<>(Arrays.asList(var1)));
      }

      public StringListSetting build() {
         return new StringListSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }

      @Override
      public StringListSetting buildSetting() {
         return this.build();
      }
   }
}
