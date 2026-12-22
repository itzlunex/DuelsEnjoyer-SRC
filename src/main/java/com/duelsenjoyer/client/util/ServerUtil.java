package com.duelsenjoyer.client.util;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class ServerUtil {
   private ServerUtil() {
   }

   public static void a(Path var0, Path var1) throws IOException {
      int var2 = 0;

      while (true) {
         try {
            try {
               Files.move(var0, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var5) {
               Files.move(var0, var1, StandardCopyOption.REPLACE_EXISTING);
            }

            return;
         } catch (FileSystemException var7) {
            if (var2 >= 5 || !Files.exists(var0)) {
               throw var7;
            }

            try {
               Thread.sleep(15L * (var2 + 1) + 20L);
            } catch (InterruptedException var6) {
               Thread.currentThread().interrupt();
               throw var7;
            }

            var2++;
         }
      }
   }
}
