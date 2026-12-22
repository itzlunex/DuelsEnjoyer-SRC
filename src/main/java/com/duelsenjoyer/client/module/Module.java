package com.duelsenjoyer.client.module;

import com.duelsenjoyer.client.event.EventBus;
import com.duelsenjoyer.client.setting.Settings;
import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.ChatUtil;
import com.duelsenjoyer.client.util.Keybind;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;

public abstract class Module {
   protected final Minecraft mc = Minecraft.getInstance();
   public final Category category;
   public final String name;
   public final String title;
   public final String description;
   public final Settings settings = new Settings();
   public final Keybind keybind = Keybind.a();
   public boolean toggleOnBindRelease;
   public boolean toggleSound = true;
   public boolean chatFeedback = true;
   public boolean runInMainMenu;
   private boolean active;
   private boolean subscribed;
   protected boolean toggling;

   protected Module(Category var1, String var2, String var3) {
      this.category = var1;
      this.name = var2;
      this.title = Settings.nameToTitle(var2);
      this.description = var3;
   }

   protected Module(Category var1, String var2, String var3, String var4) {
      this.category = var1;
      this.name = var2;
      this.title = var3 != null && !var3.isBlank() ? var3 : Settings.nameToTitle(var2);
      this.description = var4;
   }

   protected void setActiveDirect() {
      this.active = true;
   }

   public void onActivate() {
   }

   public void onDeactivate() {
   }

   public boolean isActive() {
      return this.active && com.duelsenjoyer.client.license.LicenseManager.a();
   }

   public void toggle() {
      this.toggling = true;

      try {
         this.a();
      } finally {
         this.toggling = false;
      }
   }

   private void a() {
      if (!this.active) {
         this.active = true;
         if (this.b()) {
            this.c();
         }
      } else {
         if (this.subscribed) {
            this.d();
         }

         this.active = false;
      }
   }

   public void toggleWithSound() {
      boolean var1 = this.active;
      this.toggle();
      if (this.toggleSound && var1 != this.active) {
         com.duelsenjoyer.client.gui.GuiLayoutHelper.a(this.active);
      }
   }

   private boolean b() {
      return !com.duelsenjoyer.client.license.LicenseManager.a() ? false : this.runInMainMenu && this.mc.options != null || canUpdate();
   }

   private void c() {
      this.subscribed = true;
      EventBus.subscribe(this);

      try {
         this.onActivate();
      } catch (RuntimeException var2) {
         ErrorLogUtil.a(this.name + " onActivate", var2);
      }
   }

   private void d() {
      this.subscribed = false;
      EventBus.unsubscribe(this);

      try {
         this.onDeactivate();
      } catch (RuntimeException var2) {
         ErrorLogUtil.a(this.name + " onDeactivate", var2);
      }
   }

   public void enable() {
      if (!this.active) {
         this.toggle();
      }
   }

   public void disable() {
      if (this.active) {
         this.toggle();
      }
   }

   void activateIfReady() {
      if (this.active && !this.subscribed && com.duelsenjoyer.client.license.LicenseManager.a()) {
         this.c();
      }
   }

   void deactivateOnLeave() {
      if (this.active && this.subscribed && !this.runInMainMenu) {
         this.d();
      }
   }

   void activateOnJoin() {
      if (this.active && !this.subscribed && this.b()) {
         this.c();
      }
   }

   public void onConfigLoaded() {
   }

   public void info(String var1, Object... var2) {
      ChatUtil.a(this.title, ChatUtil.a(var1, var2));
   }

   public void warning(String var1, Object... var2) {
      ChatUtil.b(this.title, ChatUtil.a(var1, var2));
   }

   public void error(String var1, Object... var2) {
      ChatUtil.c(this.title, ChatUtil.a(var1, var2));
   }

   protected static boolean canUpdate() {
      Minecraft var0 = Minecraft.getInstance();
      return var0.level != null && var0.player != null;
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("active", this.active);
      var1.add("keybind", this.keybind.h());
      var1.addProperty("toggleOnBindRelease", this.toggleOnBindRelease);
      var1.addProperty("chatFeedback", this.chatFeedback);
      var1.addProperty("toggleSound", this.toggleSound);
      var1.add("settings", this.settings.toJson());
      return var1;
   }

   public void fromJson(JsonObject var1, boolean var2) {
      if (var1.has("keybind")) {
         this.keybind.a(var1.get("keybind"));
      }

      if (var1.has("toggleOnBindRelease")) {
         this.toggleOnBindRelease = var1.get("toggleOnBindRelease").getAsBoolean();
      }

      if (var1.has("chatFeedback")) {
         this.chatFeedback = var1.get("chatFeedback").getAsBoolean();
      }

      if (var1.has("toggleSound")) {
         this.toggleSound = var1.get("toggleSound").getAsBoolean();
      }

      if (var1.has("settings")) {
         this.settings.fromJson(var1.getAsJsonObject("settings"));
      }

      if (var2 && var1.has("active") && var1.get("active").getAsBoolean() != this.active) {
         this.toggle();
      }
   }
}
