package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class SettingGroup implements Iterable<Setting<?>> {
   public final String name;
   final List<Setting<?>> settings = new ArrayList<>();

   SettingGroup(String var1) {
      this.name = var1;
   }

   public <T> Setting<T> add(Setting<T> var1) {
      this.settings.add(var1);
      return var1;
   }

   public RangeSetting add(RangeSetting var1) {
      this.settings.add(var1);
      return var1;
   }

   public Setting<?> get(String var1) {
      for (Setting var3 : this.settings) {
         if (var3.name.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public Iterator<Setting<?>> iterator() {
      return this.settings.iterator();
   }
}
