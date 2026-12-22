package com.duelsenjoyer.client.util;

public enum StringUtil {
   Head,
   Body,
   Feet;

   private static StringUtil[] $values() {
      return new StringUtil[]{Head, Body, Feet};
   }
}
