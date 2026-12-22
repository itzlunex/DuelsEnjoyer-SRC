package com.duelsenjoyer.client.module;

public final class Category {
   public static final Category DUELS_ENJOYER = new Category("DuelsEnjoyer");
   public static final Category COMBAT = new Category("Combat");
   public static final Category PLAYER = new Category("Player");
   public static final Category MOVEMENT = new Category("Movement");
   public static final Category VISUALS = new Category("Visuals");
   public static final Category GUI_AND_THEME = new Category("GUI & Theme");
   public static final Category MISC = new Category("Misc");
   public static final Category[] VALUES = new Category[]{DUELS_ENJOYER, COMBAT, PLAYER, MOVEMENT, VISUALS, GUI_AND_THEME, MISC};
   public final String name;

   private Category(String var1) {
      this.name = var1;
   }

   @Override
   public String toString() {
      return this.name;
   }
}
