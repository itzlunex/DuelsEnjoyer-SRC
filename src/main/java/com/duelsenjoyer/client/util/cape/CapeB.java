package com.duelsenjoyer.client.util.cape;

import com.duelsenjoyer.client.util.ServerUtil;
import com.duelsenjoyer.client.util.FileUtil;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CapeB {
   private static final Logger f_b = LoggerFactory.getLogger("duelsenjoyer-capes");
   private static final ExecutorService f_c = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "DuelsEnjoyer-Capes");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   public static final String f_a = "current";
   private static volatile List<CapeB.I_a> f_d = List.of();
   private static volatile boolean f_e;

   private CapeB() {
   }

   public static Path a() {
      return FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("capes");
   }

   public static void a(String var0, Consumer<int[]> var1) {
      f_c.execute(() -> {
         int[] var2 = a(a().resolve(var0 + ".png"));
         Minecraft.getInstance().execute(() -> var1.accept(var2));
      });
   }

   public static void a(String var0, int[] var1, Runnable var2) {
      int[] var3 = (int[])var1.clone();
      f_c.execute(() -> {
         a(a().resolve(var0 + ".png"), var3);
         if (var2 != null) {
            Minecraft.getInstance().execute(var2);
         }
      });
   }

   public static void a(int[] var0, Runnable var1) {
      int[] var2 = (int[])var0.clone();
      f_c.execute(() -> {
         a(a().resolve(d() + ".png"), var2);
         f_e = false;
         c();
         if (var1 != null) {
            Minecraft.getInstance().execute(var1);
         }
      });
   }

   public static void a(String var0, Runnable var1) {
      f_c.execute(() -> {
         try {
            Files.deleteIfExists(a().resolve(var0 + ".png"));
         } catch (Exception var3) {
            f_b.warn("Could not delete cape {}: {}", var0, var3.toString());
         }

         if (var1 != null) {
            Minecraft.getInstance().execute(var1);
         }
      });
   }

   public static List<CapeB.I_a> b() {
      return f_d;
   }

   public static void c() {
      if (!f_e) {
         f_e = true;
         f_c.execute(
            () -> {
               ArrayList var0 = new ArrayList();
               Path var1 = a();
               if (Files.isDirectory(var1)) {
                  ArrayList<Path> var2 = new ArrayList<>();

                  try (Stream<Path> var3 = Files.list(var1)) {
                     var3.filter(
                           var0x -> var0x.getFileName().toString().endsWith(".png")
                              && !var0x.getFileName().toString().equals("current.png")
                              && !var0x.getFileName().toString().endsWith(".broken.png")
                        )
                        .forEach(var2::add);
                  } catch (Exception var9) {
                     f_b.warn("Could not list capes: {}", var9.toString());
                  }

                  var2.sort((var0x, var1x) -> {
                     try {
                        return Files.getLastModifiedTime(var1x).compareTo(Files.getLastModifiedTime(var0x));
                     } catch (Exception var3x) {
                        return 0;
                     }
                  });

                  for (Path var4 : var2) {
                     if (var0.size() >= 48) {
                        break;
                     }

                     int[] var5 = a(var4);
                     if (var5 != null) {
                        String var6 = var4.getFileName().toString();
                        var0.add(new CapeB.I_a(var6.substring(0, var6.length() - 4), var5));
                     }
                  }
               }

               f_d = Collections.unmodifiableList(var0);
               f_e = false;
            }
         );
      }
   }

   public static String d() {
      for (int var0 = 1; var0 < 10000; var0++) {
         String var1 = "cape-" + var0;
         if (!Files.exists(a().resolve(var1 + ".png"))) {
            return var1;
         }
      }

      return "cape-" + System.currentTimeMillis();
   }

   private static int[] a(Path var0) {
      if (!Files.isRegularFile(var0)) {
         return null;
      }

      try {
         int var14 = 0;
         try (InputStream var1 = Files.newInputStream(var0)) {
            NativeImage var2 = NativeImage.read(var1);

            label126: {
               int[] var15;
               try {
                  int var3 = var2.getWidth();
                  int var4 = var2.getHeight();
                  if (var3 < 64 || var4 < 32 || var3 * 32 != var4 * 64) {
                     return null;
                  }

                  var14 = var3 / 64;
                  int[] var6 = new int[2048];

                  for (int var7 = 0; var7 < 32; var7++) {
                     for (int var8 = 0; var8 < 64; var8++) {
                        var6[var7 * 64 + var8] = var2.getPixel(var8 * var14, var7 * var14) | 0xFF000000;
                     }
                  }

                  var15 = var6;
               } catch (Throwable var11) {
                  if (var2 != null) {
                     try {
                        var2.close();
                     } catch (Throwable var10) {
                        var11.addSuppressed(var10);
                     }
                  }

                  throw var11;
               }

               if (var2 != null) {
                  var2.close();
               }

               return var15;
            }
         }
      } catch (Exception var13) {
         f_b.warn("Could not read cape {}: {}", var0.getFileName(), var13.toString());
         if (var0.getFileName().toString().equals("current.png")) {
            FileUtil.a(var0);
         }

         return null;
      }
   }

   private static void a(Path var0, int[] var1) {
      try {
         Files.createDirectories(var0.getParent());
         Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
         NativeImage var3 = new NativeImage(64, 32, false);

         try {
            for (int var4 = 0; var4 < 32; var4++) {
               for (int var5 = 0; var5 < 64; var5++) {
                  var3.setPixel(var5, var4, var1[var4 * 64 + var5]);
               }
            }

            var3.writeToFile(var2);
         } catch (Throwable var7) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var3.close();
         ServerUtil.a(var2, var0);
      } catch (Exception var8) {
         f_b.warn("Could not save cape {}: {}", var0.getFileName(), var8.toString());
      }
   }

   public record I_a(String a, int[] b) {
   }
}
