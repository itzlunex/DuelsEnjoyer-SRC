package com.duelsenjoyer.client.module;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.setting.Settings;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.ChatUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;

public abstract class Module {
   protected final Minecraft f_a = Minecraft.getInstance();
   public final Category f_b;
   public final String f_c;
   public final String f_d;
   public final String f_e;
   public final Settings f_f = new Settings();
   public final Keybind f_g = Keybind.a();
   public boolean f_h;
   public boolean f_i = true;
   public boolean f_j = true;
   public boolean f_k;
   private boolean f_m;
   private boolean f_n;
   protected boolean f_l;

   protected Module(Category var1, String var2, String var3) {
      this.f_b = var1;
      this.f_c = var2;
      this.f_d = Settings.c(var2);
      this.f_e = var3;
   }

   protected Module(Category var1, String var2, String var3, String var4) {
      this.f_b = var1;
      this.f_c = var2;
      this.f_d = var3 != null && !var3.isBlank() ? var3 : Settings.c(var2);
      this.f_e = var4;
   }

   protected void f() {
      this.f_m = true;
   }

   public void g() {
   }

   public void h() {
   }

   public boolean i() {
      return this.f_m && com.duelsenjoyer.client.license.LicenseManager.a();
   }

   public void j() {
      this.f_l = true;

      try {
         this.a();
      } finally {
         this.f_l = false;
      }
   }

   private void a() {
      if (!this.f_m) {
         this.f_m = true;
         if (this.b()) {
            this.c();
         }
      } else {
         if (this.f_n) {
            this.d();
         }

         this.f_m = false;
      }
   }

   public void k() {
      boolean var1 = this.f_m;
      this.j();
      if (this.f_i && var1 != this.f_m) {
         com.duelsenjoyer.client.gui.GuiLayoutHelper.a(this.f_m);
      }
   }

   private boolean b() {
      return !com.duelsenjoyer.client.license.LicenseManager.a() ? false : this.f_k && this.f_a.options != null || r();
   }

   private void c() {
      this.f_n = true;
      EventBus.a(this);

      try {
         this.g();
      } catch (RuntimeException var2) {
         ErrorLogUtil.a(this.f_c + " onActivate", var2);
      }
   }

   private void d() {
      this.f_n = false;
      EventBus.b(this);

      try {
         this.h();
      } catch (RuntimeException var2) {
         ErrorLogUtil.a(this.f_c + " onDeactivate", var2);
      }
   }

   public void l() {
      if (!this.f_m) {
         this.j();
      }
   }

   public void m() {
      if (this.f_m) {
         this.j();
      }
   }

   void n() {
      if (this.f_m && !this.f_n && com.duelsenjoyer.client.license.LicenseManager.a()) {
         this.c();
      }
   }

   void o() {
      if (this.f_m && this.f_n && !this.f_k) {
         this.d();
      }
   }

   void p() {
      if (this.f_m && !this.f_n && this.b()) {
         this.c();
      }
   }

   public void q() {
   }

   public void a(String var1, Object... var2) {
      ChatUtil.a(this.f_d, ChatUtil.a(var1, var2));
   }

   public void b(String var1, Object... var2) {
      ChatUtil.b(this.f_d, ChatUtil.a(var1, var2));
   }

   public void c(String var1, Object... var2) {
      ChatUtil.c(this.f_d, ChatUtil.a(var1, var2));
   }

   protected static boolean r() {
      Minecraft var0 = Minecraft.getInstance();
      return var0.level != null && var0.player != null;
   }

   public JsonObject s() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("active", this.f_m);
      var1.add("keybind", this.f_g.h());
      var1.addProperty("toggleOnBindRelease", this.f_h);
      var1.addProperty("chatFeedback", this.f_j);
      var1.addProperty("toggleSound", this.f_i);
      var1.add("settings", this.f_f.c());
      return var1;
   }

   public void a(JsonObject var1, boolean var2) {
      if (var1.has("keybind")) {
         this.f_g.a(var1.get("keybind"));
      }

      if (var1.has("toggleOnBindRelease")) {
         this.f_h = var1.get("toggleOnBindRelease").getAsBoolean();
      }

      if (var1.has("chatFeedback")) {
         this.f_j = var1.get("chatFeedback").getAsBoolean();
      }

      if (var1.has("toggleSound")) {
         this.f_i = var1.get("toggleSound").getAsBoolean();
      }

      if (var1.has("settings")) {
         this.f_f.a(var1.getAsJsonObject("settings"));
      }

      if (var2 && var1.has("active") && var1.get("active").getAsBoolean() != this.f_m) {
         this.j();
      }
   }
}
