package com.duelsenjoyer.client.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public abstract class CollectionSetting<E, C extends Collection<E>> extends Setting<C> {
   protected CollectionSetting(String var1, String var2, C var3, Consumer<C> var4, Setting.VisibleCondition var5) {
      super(var1, var2, (C)var3, var4, var5);
   }

   protected CollectionSetting(String var1, String var2, String var3, C var4, Consumer<C> var5, Setting.VisibleCondition var6) {
      super(var1, var2, var3, (C)var4, var5, var6);
   }

   public abstract String a(E var1);

   public abstract E a(String var1);

   public abstract List<E> a();

   public boolean b(E var1) {
      if (var1 != null && !this.value.contains(var1)) {
         this.value.add((E)var1);
         this.onChanged();
         return true;
      } else {
         return false;
      }
   }

   public void c(E var1) {
      if (this.value.remove(var1)) {
         this.onChanged();
      }
   }

   @Override
   public JsonElement toJson() {
      JsonArray var1 = new JsonArray();

      for (Object var3 : (Collection)this.value) {
         var1.add(new JsonPrimitive(this.a((E)var3)));
      }

      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var1.getAsJsonArray()) {
         Object var5 = this.a(var4.getAsString());
         if (var5 != null) {
            var2.add(var5);
         }
      }

      this.value.clear();
      this.value.addAll(var2);
      this.onChanged();
   }
}
