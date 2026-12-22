package com.duelsenjoyer.client.setting;

public final class SettingColor {
   public int f_a;
   public int f_b;
   public int f_c;
   public int f_d;

   public SettingColor(int var1, int var2, int var3, int var4) {
      this.f_a = var1;
      this.f_b = var2;
      this.f_c = var3;
      this.f_d = var4;
   }

   public SettingColor(int var1, int var2, int var3) {
      this(var1, var2, var3, 255);
   }

   public SettingColor a() {
      return new SettingColor(this.f_a, this.f_b, this.f_c, this.f_d);
   }

   public int b() {
      return (this.f_d & 0xFF) << 24 | (this.f_a & 0xFF) << 16 | (this.f_b & 0xFF) << 8 | this.f_c & 0xFF;
   }

   public int a(int var1) {
      return (var1 & 0xFF) << 24 | this.b() & 16777215;
   }
}
