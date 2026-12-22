package com.duelsenjoyer.client.setting;

import com.google.gson.JsonElement;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class Setting<T> implements Supplier<T> {
   public final String name;
   public final String title;
   public final String description;
   private final Setting.VisibleCondition visible;
   private final Consumer<T> onChanged;
   protected final T defaultValue;
   protected T value;

   protected Setting(String var1, String var2, T var3, Consumer<T> var4, Setting.VisibleCondition var5) {
      this(null, var1, var2, (T)var3, var4, var5);
   }

   protected Setting(String var1, String var2, String var3, T var4, Consumer<T> var5, Setting.VisibleCondition var6) {
      this.name = var2;
      this.title = var1 != null && !var1.isBlank() ? var1 : Settings.nameToTitle(var2);
      this.description = var3 == null ? "" : var3;
      this.defaultValue = (T)var4;
      this.onChanged = var5;
      this.visible = var6;
      this.value = this.parseImpl((T)var4);
   }

   @Override
   public T get() {
      return this.value;
   }

   public boolean set(T var1) {
      if (var1 != null && this.isValueValid((T)var1)) {
         this.value = (T)var1;
         this.onChanged();
         return true;
      } else {
         return false;
      }
   }

   public void reset() {
      this.value = this.parseImpl(this.defaultValue);
      this.onChanged();
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }

   public boolean isVisible() {
      return this.visible == null || this.visible.isVisible();
   }

   public void onChanged() {
      if (this.onChanged != null) {
         this.onChanged.accept(this.value);
      }
   }

   protected boolean isValueValid(T var1) {
      return true;
   }

   protected T parseImpl(T var1) {
      return (T)var1;
   }

   public abstract JsonElement toJson();

   public abstract void fromJson(JsonElement var1);

   @FunctionalInterface
   public interface VisibleCondition {
      boolean isVisible();
   }

   public abstract static class Builder<B, V, S> {
      protected String name = "undefined";
      protected String title;
      protected String description = "";
      protected V defaultValue;
      protected Setting.VisibleCondition visible;
      protected Consumer<V> onChanged;

      protected Builder(V var1) {
         this.defaultValue = (V)var1;
      }

      public B name(String var1) {
         this.name = var1;
         return (B)this;
      }

      public B title(String var1) {
         this.title = var1;
         return (B)this;
      }

      public B description(String var1) {
         this.description = var1;
         return (B)this;
      }

      public B defaultValue(V var1) {
         this.defaultValue = (V)var1;
         return (B)this;
      }

      public B visible(Setting.VisibleCondition var1) {
         this.visible = var1;
         return (B)this;
      }

      public B onChanged(Consumer<V> var1) {
         this.onChanged = var1;
         return (B)this;
      }

      public abstract S buildSetting();
   }
}
