package com.duelsenjoyer.client.util.discord;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

interface DiscordH {
   int a(byte[] var1, int var2, int var3) throws IOException;

   void a(byte[] var1) throws IOException;

   void a();

   String b();

   static boolean c() {
      return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   }

   static DiscordH d() {
      if (c()) {
         for (int var5 = 0; var5 < 10; var5++) {
            String var6 = "\\\\.\\pipe\\discord-ipc-" + var5;

            try {
               return new DiscordH.I_b(var6);
            } catch (IOException | SecurityException var4) {
            }
         }

         return null;
      } else {
         for (Path var1 : e()) {
            try {
               if (Files.exists(var1)) {
                  return new DiscordH.I_a(var1);
               }
            } catch (IOException | UnsupportedOperationException | SecurityException var3) {
            }
         }

         return null;
      }
   }

   static List<Path> e() {
      LinkedHashSet<String> var0 = new LinkedHashSet<>();

      for (String var4 : new String[]{"XDG_RUNTIME_DIR", "TMPDIR", "TMP", "TEMP"}) {
         String var5 = System.getenv(var4);
         if (var5 != null && !var5.isBlank()) {
            var0.add(var5);
         }
      }

      try {
         if (Files.getAttribute(Path.of(System.getProperty("user.home", "/")), "unix:uid") instanceof Integer var15
            && Files.isDirectory(Path.of("/run/user", var15.toString()))) {
            var0.add("/run/user/" + var15);
         }
      } catch (IOException | RuntimeException var12) {
      }

      var0.add("/tmp");
      ArrayList var14 = new ArrayList();
      String[] var16 = new String[]{
         "",
         "app/com.discordapp.Discord",
         "app/com.discordapp.DiscordCanary",
         "app/com.discordapp.DiscordPTB",
         "app/dev.vencord.Vesktop",
         "snap.discord",
         "snap.discord-canary",
         ".flatpak/com.discordapp.Discord/xdg-run",
         ".flatpak/dev.vencord.Vesktop/xdg-run"
      };

      for (int var17 = 0; var17 < 10; var17++) {
         for (String var19 : var0) {
            for (String var9 : var16) {
               try {
                  var14.add((var9.isEmpty() ? Path.of(var19) : Path.of(var19, var9)).resolve("discord-ipc-" + var17));
               } catch (RuntimeException var11) {
               }
            }
         }
      }

      return var14;
   }

   final class I_a implements DiscordH {
      private final Path f_a;
      private final SocketChannel f_b;

      I_a(Path var1) throws IOException {
         this.f_a = var1;
         SocketChannel var2 = SocketChannel.open(StandardProtocolFamily.UNIX);

         try {
            var2.connect(UnixDomainSocketAddress.of(var1));
            var2.configureBlocking(false);
         } catch (IOException | RuntimeException var6) {
            try {
               var2.close();
            } catch (IOException var5) {
            }

            throw var6 instanceof IOException var4 ? var4 : new IOException(var6);
         }

         this.f_b = var2;
      }

      @Override
      public int a(byte[] var1, int var2, int var3) throws IOException {
         return this.f_b.read(ByteBuffer.wrap(var1, var2, var3));
      }

      @Override
      public void a(byte[] var1) throws IOException {
         ByteBuffer var2 = ByteBuffer.wrap(var1);
         long var3 = System.nanoTime() + 5000000000L;

         while (var2.hasRemaining()) {
            if (this.f_b.write(var2) == 0) {
               if (System.nanoTime() > var3) {
                  throw new IOException("Discord socket write timed out");
               }

               try {
                  Thread.sleep(2L);
               } catch (InterruptedException var6) {
                  Thread.currentThread().interrupt();
                  throw new IOException("interrupted");
               }
            }
         }
      }

      @Override
      public void a() {
         try {
            this.f_b.close();
         } catch (IOException var2) {
         }
      }

      @Override
      public String b() {
         return this.f_a.toString();
      }
   }

   final class I_b implements DiscordH {
      private final String f_a;
      private final RandomAccessFile f_b;
      private final FileInputStream f_c;

      I_b(String var1) throws IOException {
         this.f_a = var1;
         this.f_b = new RandomAccessFile(var1, "rw");
         this.f_c = new FileInputStream(this.f_b.getFD());
      }

      @Override
      public int a(byte[] var1, int var2, int var3) throws IOException {
         int var4 = this.f_c.available();
         return var4 <= 0 ? 0 : this.f_b.read(var1, var2, Math.min(var3, var4));
      }

      @Override
      public void a(byte[] var1) throws IOException {
         this.f_b.write(var1);
      }

      @Override
      public void a() {
         try {
            this.f_b.close();
         } catch (IOException var2) {
         }
      }

      @Override
      public String b() {
         return this.f_a;
      }
   }
}
