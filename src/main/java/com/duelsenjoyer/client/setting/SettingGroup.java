package com.duelsenjoyer.client.setting;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class SettingGroup implements Iterable<Setting<?>> {
   public final String f_a;
   final List<Setting<?>> f_b = new ArrayList<>();

   SettingGroup(String var1) {
      this.f_a = var1;
   }

   public <T> Setting<T> a(Setting<T> var1) {
      this.f_b.add(var1);
      return var1;
   }

   public RangeSetting a(RangeSetting var1) {
      this.f_b.add(var1);
      return var1;
   }

   public Setting<?> a(String var1) {
      for (Setting var3 : this.f_b) {
         if (var3.f_g.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public Iterator<Setting<?>> iterator() {
      return this.f_b.iterator();
   }
}
