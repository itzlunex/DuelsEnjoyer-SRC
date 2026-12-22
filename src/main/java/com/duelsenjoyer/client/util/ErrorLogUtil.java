package com.duelsenjoyer.client.util;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ErrorLogUtil {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final Set<String> f_b = ConcurrentHashMap.newKeySet();

   private ErrorLogUtil() {
   }

   public static void a(String var0, Throwable var1) {
      if (f_b.add(var0)) {
         f_a.error("Hook {} failed (further errors of this hook are not logged)", var0, var1);
      }
   }
}
