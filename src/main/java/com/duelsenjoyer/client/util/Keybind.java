package com.duelsenjoyer.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.InputConstants.Type;

public final class Keybind {
   private boolean f_a = true;
   private int f_b = -1;
   private int f_c;

   private Keybind() {
   }

   public static Keybind a() {
      return new Keybind();
   }

   public static Keybind a(int var0) {
      Keybind var1 = new Keybind();
      var1.a(true, var0, 0);
      return var1;
   }

   public Keybind b() {
      Keybind var1 = new Keybind();
      var1.a(this.f_a, this.f_b, this.f_c);
      return var1;
   }

   public void a(boolean var1, int var2, int var3) {
      this.f_a = var1;
      this.f_b = var2;
      this.f_c = var3;
   }

   public void c() {
      this.a(true, -1, 0);
   }

   public boolean d() {
      return this.f_b != -1;
   }

   public boolean e() {
      return this.f_a;
   }

   public int f() {
      return this.f_b;
   }

   public boolean b(boolean var1, int var2, int var3) {
      return var1 ? var2 != -1 && var2 != 41 : var2 != 1 && var2 != 3;
   }

   public boolean a(boolean var1, int var2) {
      return this.d() && this.f_a == var1 && this.f_b == var2;
   }

   public boolean g() {
      if (!this.d()) {
         return false;
      } else {
         return this.f_a ? EntityUtil.a(this.f_b) : EntityUtil.b(this.f_b);
      }
   }

   @Override
   public String toString() {
      if (!this.d()) {
         return "None";
      }

      if (!this.f_a) {
         if (this.f_b == 1) {
            return "Mouse Left";
         } else if (this.f_b == 3) {
            return "Mouse Right";
         } else {
            return this.f_b == 2 ? "Mouse Middle" : "Mouse " + EntityUtil.d(this.f_b);
         }
      } else {
         int var1 = this.f_b;
         if (var1 == 225) {
            return "Left Shift";
         } else if (var1 == 224) {
            return "Left Ctrl";
         } else if (var1 == 226) {
            return "Left Alt";
         } else if (var1 == 229) {
            return "Right Shift";
         } else if (var1 == 228) {
            return "Right Ctrl";
         } else {
            return var1 == 230 ? "Right Alt" : Type.KEYBOARD.getOrCreate(var1).getDisplayName().getString();
         }
      }
   }

   public JsonElement h() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("key", this.f_a);
      var1.addProperty("value", this.d() ? EntityUtil.a(this.f_a, this.f_b) : -1);
      return var1;
   }

   public void a(JsonElement var1) {
      JsonObject var2 = var1.getAsJsonObject();
      boolean var3 = var2.get("key").getAsBoolean();
      int var4 = var2.get("value").getAsInt();
      this.a(var3, var4 == -1 ? -1 : EntityUtil.b(var3, var4), 0);
   }
}
