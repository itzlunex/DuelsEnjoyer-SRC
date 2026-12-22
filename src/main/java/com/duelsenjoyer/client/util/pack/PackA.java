package com.duelsenjoyer.client.util.pack;

import com.duelsenjoyer.client.util.ErrorLogUtil;
import com.duelsenjoyer.client.util.ServerUtil;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;

public final class PackA {
   public static final String f_a = "duelsenjoyer_";

   private PackA() {
   }

   public static byte[] a(PackD var0) {
      return PackG.a(var0, PackF.b(), PackI::a);
   }

   public static byte[] b(PackD var0) {
      return PackB.a(a(var0));
   }

   private static Path b() {
      return FabricLoader.getInstance().getGameDir().resolve("resourcepacks");
   }

   public static Path c(PackD var0) {
      try {
         Path var1 = b();
         Files.createDirectories(var1);
         Path var2 = var1.resolve(var0.f_b + ".zip");
         a(var2, a(var0));
         return var2;
      } catch (Throwable var3) {
         ErrorLogUtil.a("PackApply.exportStandard", var3);
         return null;
      }
   }

   public static Path d(PackD var0) {
      try {
         Path var1 = PackF.a();
         Files.createDirectories(var1);
         Path var2 = var1.resolve(var0.f_b + ".dep");
         a(var2, b(var0));
         return var2;
      } catch (Throwable var3) {
         ErrorLogUtil.a("PackApply.writeClientOnly", var3);
         return null;
      }
   }

   public static boolean e(PackD var0) {
      try {
         d(var0);
         byte[] var1 = b(var0);
         byte[] var2 = PackB.b(var1);
         return var2 == null ? false : a(var2, var0.f_b);
      } catch (Throwable var3) {
         ErrorLogUtil.a("PackApply.apply", var3);
         return false;
      }
   }

   public static boolean a(String var0, String var1, byte[] var2) {
      try {
         if (var2 != null && var2.length != 0) {
            byte[] var3 = PackB.c(var2) ? PackB.b(var2) : var2;
            if (var3 == null) {
               ErrorLogUtil.a("PackApply.installFromBytes", new IllegalStateException("corrupt or unreadable pack container"));
               return false;
            }

            String var4 = PackD.a(var0 != null && !var0.isBlank() ? var0 : "pack");
            if (var1 != null && !var1.isEmpty()) {
               var4 = (var4.length() > 30 ? var4.substring(0, 30) : var4) + "-" + Integer.toHexString(var1.hashCode());
            }

            return a(var3, var4);
         } else {
            return false;
         }
      } catch (Throwable var5) {
         ErrorLogUtil.a("PackApply.installFromBytes", var5);
         return false;
      }
   }

   private static boolean a(byte[] var0, String var1) throws IOException {
      Minecraft var2 = Minecraft.getInstance();
      Path var3 = b();
      Files.createDirectories(var3);
      PackRepository var4 = var2.getResourcePackRepository();
      String[] var5 = b(var1);
      boolean var6 = var4.getSelectedIds().contains("file/" + var5[0]);
      String var7 = var5[var6 ? 1 : 0];
      String var8 = var5[var6 ? 0 : 1];
      a(var3.resolve(var7), var0);
      var4.reload();
      String var9 = a(var4, var7);
      if (var9 == null) {
         return false;
      }

      ArrayList var10 = new ArrayList(var2.options.resourcePacks);
      var10.remove("file/" + var8);
      var10.remove(var9);
      var10.add(var9);
      var2.options.resourcePacks.clear();
      var2.options.resourcePacks.addAll(var10);
      ArrayList var11 = new ArrayList(var4.getSelectedIds());
      var11.remove("file/" + var8);
      if (!var11.contains(var9)) {
         var11.add(var9);
      }

      var4.setSelected(var11);
      var2.options.updateResourcePacks(var4);
      var2.reloadResourcePacks().whenComplete((var2x, var3x) -> a(var3.resolve(var8)));
      return true;
   }

   private static String[] b(String var0) {
      return new String[]{"duelsenjoyer_" + var0 + ".zip", "duelsenjoyer_" + var0 + "~2.zip"};
   }

   private static void a(Path var0) {
      try {
         Files.deleteIfExists(var0);
      } catch (IOException var2) {
      }
   }

   public static boolean f(PackD var0) {
      Minecraft var1 = Minecraft.getInstance();

      try {
         PackRepository var2 = var1.getResourcePackRepository();
         Path var3 = b();
         ArrayList var4 = new ArrayList(var2.getSelectedIds());
         boolean var5 = false;

         for (String var9 : b(var0.f_b)) {
            var5 |= var4.remove("file/" + var9);
            var1.options.resourcePacks.remove("file/" + var9);
         }

         Runnable var11 = () -> {
            for (String var5x : b(var0.f_b)) {
               a(var3.resolve(var5x));
            }
         };
         if (var5) {
            var2.setSelected(var4);
            var1.options.updateResourcePacks(var2);
            var1.reloadResourcePacks().whenComplete((var1x, var2x) -> var11.run());
         } else {
            var11.run();
         }

         return true;
      } catch (Throwable var10) {
         ErrorLogUtil.a("PackApply.unapply", var10);
         return false;
      }
   }

   public static boolean g(PackD var0) {
      return a(var0.f_b);
   }

   public static boolean a(String var0) {
      try {
         Collection var1 = Minecraft.getInstance().getResourcePackRepository().getSelectedIds();

         for (String var5 : b(var0)) {
            if (var1.contains("file/" + var5)) {
               return true;
            }
         }

         return false;
      } catch (Throwable var6) {
         return false;
      }
   }

   public static Path a() {
      return b();
   }

   private static String a(PackRepository var0, String var1) {
      for (Pack var3 : var0.getAvailablePacks()) {
         String var4 = var3.getId();
         if (("file/" + var1).equals(var4)) {
            return var4;
         }
      }

      return null;
   }

   private static void a(Path var0, byte[] var1) throws IOException {
      Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
      Files.write(var2, var1);

      try {
         ServerUtil.a(var2, var0);
      } finally {
         a(var2);
      }
   }
}
