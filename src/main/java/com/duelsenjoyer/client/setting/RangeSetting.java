package com.duelsenjoyer.client.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

public final class RangeSetting extends Setting<RangeSetting.Range> {
   public final double f_a;
   public final double f_b;
   public final double f_c;
   public final double f_d;
   public final int f_e;
   public final String f_f;

   private RangeSetting(
      String var1,
      String var2,
      String var3,
      RangeSetting.Range var4,
      Consumer<RangeSetting.Range> var5,
      Setting.VisibleCondition var6,
      double var7,
      double var9,
      double var11,
      double var13,
      int var15,
      String var16
   ) {
      super(var1, var2, var3, var4, var5, var6);
      this.f_a = var7;
      this.f_b = var9;
      this.f_c = var11;
      this.f_d = var13;
      this.f_e = var15;
      this.f_f = var16 == null ? "" : var16;
   }

   public double getMin() {
      return this.value.min();
   }

   public double getMax() {
      return this.value.max();
   }

   public double randomDouble() {
      return this.value.randomDouble();
   }

   public int randomInt() {
      return this.value.randomInt();
   }

   public boolean set(double var1, double var3) {
      return this.set(new RangeSetting.Range(var1, var3));
   }

   protected boolean a(RangeSetting.Range var1) {
      return var1 != null && var1.min() >= this.f_a && var1.max() <= this.f_b;
   }

   private double a(double var1) {
      return Math.max(this.f_a, Math.min(this.f_b, var1));
   }

   @Override
   public JsonElement toJson() {
      JsonArray var1 = new JsonArray();
      var1.add(this.value.min());
      var1.add(this.value.max());
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      try {
         if (var1.isJsonArray() && var1.getAsJsonArray().size() >= 2) {
            JsonArray var5 = var1.getAsJsonArray();
            this.set(new RangeSetting.Range(this.a(var5.get(0).getAsDouble()), this.a(var5.get(1).getAsDouble())));
         } else if (var1.isJsonPrimitive()) {
            double var2 = this.a(var1.getAsDouble());
            this.set(new RangeSetting.Range(var2, var2));
         }
      } catch (RuntimeException var4) {
      }
   }

   public static final class Builder extends Setting.Builder<RangeSetting.Builder, RangeSetting.Range, RangeSetting> {
      private double f_g = 0.0;
      private double f_h = 1.7976931348623157E308;
      private double f_i = 0.0;
      private double f_j = 10.0;
      private int f_k = 0;
      private String f_l = "";

      public Builder() {
         super(new RangeSetting.Range(0.0, 0.0));
      }

      public RangeSetting.Builder defaultValue(double var1, double var3) {
         return this.defaultValue(new RangeSetting.Range(var1, var3));
      }

      public RangeSetting.Builder range(double var1, double var3) {
         this.f_g = Math.min(var1, var3);
         this.f_h = Math.max(var1, var3);
         return this;
      }

      public RangeSetting.Builder sliderRange(double var1, double var3) {
         this.f_i = var1;
         this.f_j = var3;
         return this;
      }

      public RangeSetting.Builder decimalPlaces(int var1) {
         this.f_k = var1;
         return this;
      }

      public RangeSetting.Builder unit(String var1) {
         this.f_l = var1;
         return this;
      }

      public RangeSetting build() {
         double var1 = Math.max(this.f_i, this.f_g);
         double var3 = Math.min(this.f_j, this.f_h);
         return new RangeSetting(this.title, this.name, this.description, this.defaultValue, this.onChanged, this.visible, this.f_g, this.f_h, var1, var3, this.f_k, this.f_l);
      }

      @Override
      public RangeSetting buildSetting() {
         return this.build();
      }
   }

   public record Range(double a, double b) {
      public Range(double a, double b) {
         if (a > b) {
            double var5 = a;
            a = b;
            b = var5;
         }

         this.a = a;
         this.b = b;
      }

      public double randomDouble() {
         return this.b <= this.a ? this.a : ThreadLocalRandom.current().nextDouble(this.a, this.b);
      }

      public int randomInt() {
         int var1 = (int)Math.round(this.a);
         int var2 = (int)Math.round(this.b);
         return var2 <= var1 ? var1 : ThreadLocalRandom.current().nextInt(var1, var2 + 1);
      }

      public double c() {
         return (this.a + this.b) * 0.5;
      }

      public double min() {
         return this.a;
      }

      public double max() {
         return this.b;
      }
   }
}
