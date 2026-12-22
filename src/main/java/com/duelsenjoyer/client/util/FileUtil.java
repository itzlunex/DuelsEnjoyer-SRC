package com.duelsenjoyer.client.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class FileUtil {
   private FileUtil() {
   }

   public static boolean a(Path var0) {
      String var1 = var0.getFileName().toString();
      int var2 = var1.lastIndexOf(46);
      Path var3 = var0.resolveSibling(var2 < 0 ? var1 + ".broken" : var1.substring(0, var2) + ".broken" + var1.substring(var2));

      try {
         Files.copy(var0, var3, StandardCopyOption.REPLACE_EXISTING);
         return true;
      } catch (IOException var5) {
         return false;
      }
   }
}
