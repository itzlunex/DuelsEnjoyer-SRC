package com.duelsenjoyer.client.util.proxy;

import com.duelsenjoyer.client.module.social.Proxy;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.ScheduledFuture;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.concurrent.TimeUnit;

public final class ProxyA {
   private ProxyA() {
   }

   public static ChannelHandler a(final ChannelHandler var0) {
      final ProxyA.I_a var1 = Proxy.a();
      return (ChannelHandler)(var1 != null && var1.a() ? new ChannelInitializer<Channel>() {
         protected void initChannel(Channel var1x) {
            var1x.pipeline().addFirst("duelsenjoyer_proxy", new ProxyA.I_b(var1));
            var1x.pipeline().addLast("duelsenjoyer_mc_init", var0);
         }
      } : var0);
   }

   static byte[] a(InetSocketAddress var0, boolean var1) {
      String var2 = var0.getHostString();
      boolean var3 = var1 && var2 != null && a(var2);
      byte[] var4;
      int var5;
      if (var3) {
         byte[] var6 = var2.getBytes(StandardCharsets.US_ASCII);
         var4 = new byte[var6.length + 1];
         var4[0] = (byte)var6.length;
         System.arraycopy(var6, 0, var4, 1, var6.length);
         var5 = 3;
      } else {
         InetAddress var8 = var0.getAddress();
         byte[] var7 = var8 != null ? var8.getAddress() : new byte[]{0, 0, 0, 0};
         var4 = var7;
         var5 = var7.length == 16 ? 4 : 1;
      }

      byte[] var9 = new byte[4 + var4.length + 2];
      var9[0] = 5;
      var9[1] = 1;
      var9[2] = 0;
      var9[3] = (byte)var5;
      System.arraycopy(var4, 0, var9, 4, var4.length);
      int var10 = var0.getPort();
      var9[var9.length - 2] = (byte)(var10 >> 8 & 0xFF);
      var9[var9.length - 1] = (byte)(var10 & 0xFF);
      return var9;
   }

   static String b(InetSocketAddress var0, boolean var1) {
      String var2 = var0.getHostString();
      if ((!var1 || var2 == null || !a(var2)) && var0.getAddress() != null) {
         var2 = var0.getAddress().getHostAddress();
      }

      if (var2 != null && var2.indexOf(58) >= 0) {
         int var3 = var2.indexOf(37);
         var2 = "[" + (var3 < 0 ? var2 : var2.substring(0, var3)) + "]";
      }

      return var2 + ":" + var0.getPort();
   }

   private static boolean a(String var0) {
      if (var0.indexOf(58) >= 0) {
         return false;
      }

      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var2 = var0.charAt(var1);
         if ((var2 < '0' || var2 > '9') && var2 != '.' && var2 != ':') {
            return true;
         }
      }

      return false;
   }

   private static int a(ByteBuf var0) {
      int var1 = var0.readableBytes();
      int var2 = var0.readerIndex();

      for (int var3 = 0; var3 + 3 < var1; var3++) {
         if (var0.getByte(var2 + var3) == 13
            && var0.getByte(var2 + var3 + 1) == 10
            && var0.getByte(var2 + var3 + 2) == 13
            && var0.getByte(var2 + var3 + 3) == 10) {
            return var3;
         }
      }

      return -1;
   }

   public static Socket a(ProxyA.I_a var0, String var1, int var2) throws IOException {
      Socket var3 = new Socket();

      try {
         if (var0 != null && var0.a()) {
            var3.connect(new InetSocketAddress(var0.f_b, var0.f_c), 10000);
            var3.setSoTimeout(10000);
            if (var0.f_a == ProxyA.I_c.HTTP) {
               b(var3.getInputStream(), var3.getOutputStream(), var0, var1, var2);
            } else {
               a(var3.getInputStream(), var3.getOutputStream(), var0, var1, var2);
            }

            return var3;
         } else {
            var3.connect(new InetSocketAddress(var1, var2), 10000);
            var3.setSoTimeout(10000);
            return var3;
         }
      } catch (IOException var7) {
         try {
            var3.close();
         } catch (IOException var6) {
         }

         throw var7;
      }
   }

   private static void a(InputStream var0, OutputStream var1, ProxyA.I_a var2, String var3, int var4) throws IOException {
      var1.write(var2.b() ? new byte[]{5, 2, 0, 2} : new byte[]{5, 1, 0});
      var1.flush();
      int var5 = var0.read();
      int var6 = var0.read();
      if (var5 != 5) {
         throw new IOException("Not a SOCKS5 proxy");
      }

      if (var6 == 2) {
         if (!var2.b()) {
            throw new IOException("Proxy needs a username/password");
         }

         byte[] var7 = var2.f_d.getBytes(StandardCharsets.UTF_8);
         byte[] var8 = var2.f_e.getBytes(StandardCharsets.UTF_8);
         byte[] var9 = new byte[3 + var7.length + var8.length];
         var9[0] = 1;
         var9[1] = (byte)var7.length;
         System.arraycopy(var7, 0, var9, 2, var7.length);
         var9[2 + var7.length] = (byte)var8.length;
         System.arraycopy(var8, 0, var9, 3 + var7.length, var8.length);
         var1.write(var9);
         var1.flush();
         var0.read();
         if (var0.read() != 0) {
            throw new IOException("Username/password rejected");
         }
      } else if (var6 != 0) {
         throw new IOException(var6 == 255 ? "Proxy rejected our auth methods" : "Proxy needs authentication");
      }

      byte[] var12 = var3.getBytes(StandardCharsets.US_ASCII);
      byte[] var13 = new byte[7 + var12.length];
      var13[0] = 5;
      var13[1] = 1;
      var13[2] = 0;
      var13[3] = 3;
      var13[4] = (byte)var12.length;
      System.arraycopy(var12, 0, var13, 5, var12.length);
      var13[var13.length - 2] = (byte)(var4 >> 8 & 0xFF);
      var13[var13.length - 1] = (byte)(var4 & 0xFF);
      var1.write(var13);
      var1.flush();
      var0.read();
      int var14 = var0.read();
      var0.read();
      int var10 = var0.read();

      int var11 = switch (var10) {
         case 1 -> 4;
         default -> -1;
         case 3 -> var0.read();
         case 4 -> 16;
      };
      if (var11 < 0) {
         throw new IOException("Proxy sent an unknown address type");
      }

      var0.skipNBytes(var11 + 2);
      if (var14 != 0) {
         throw new IOException("Proxy refused the connection (code " + var14 + ")");
      }
   }

   private static void b(InputStream var0, OutputStream var1, ProxyA.I_a var2, String var3, int var4) throws IOException {
      StringBuilder var5 = new StringBuilder("CONNECT ")
         .append(var3)
         .append(":")
         .append(var4)
         .append(" HTTP/1.1\r\nHost: ")
         .append(var3)
         .append(":")
         .append(var4)
         .append("\r\n");
      if (var2.b()) {
         var5.append("Proxy-Authorization: Basic ")
            .append(Base64.getEncoder().encodeToString((var2.f_d + ":" + var2.f_e).getBytes(StandardCharsets.UTF_8)))
            .append("\r\n");
      }

      var5.append("Proxy-Connection: keep-alive\r\n\r\n");
      var1.write(var5.toString().getBytes(StandardCharsets.US_ASCII));
      var1.flush();
      String var6 = a(var0);
      if (var6 != null && (var6.contains(" 200 ") || var6.endsWith(" 200"))) {
         String var7;
         while ((var7 = a(var0)) != null && !var7.isEmpty()) {
         }
      } else {
         throw new IOException("CONNECT failed: " + var6);
      }
   }

   public static String a(ProxyA.I_a var0, long[] var1) {
      if (!var0.a()) {
         return "No proxy host set";
      }

      long var2 = System.currentTimeMillis();
      InetSocketAddress var4 = InetSocketAddress.createUnresolved("example.com", 443);

      try (Socket var5 = new Socket()) {
         var5.connect(new InetSocketAddress(var0.f_b, var0.f_c), 10000);
         var5.setSoTimeout(10000);
         InputStream var6 = var5.getInputStream();
         OutputStream var7 = var5.getOutputStream();
         if (var0.f_a == ProxyA.I_c.HTTP) {
            StringBuilder var17 = new StringBuilder("CONNECT example.com:443 HTTP/1.1\r\nHost: example.com:443\r\n");
            if (var0.b()) {
               var17.append("Proxy-Authorization: Basic ")
                  .append(Base64.getEncoder().encodeToString((var0.f_d + ":" + var0.f_e).getBytes(StandardCharsets.UTF_8)))
                  .append("\r\n");
            }

            var17.append("Proxy-Connection: keep-alive\r\n\r\n");
            var7.write(var17.toString().getBytes(StandardCharsets.US_ASCII));
            var7.flush();
            String var19 = a(var6);
            if (var19 == null || !var19.contains(" 200 ") && !var19.endsWith(" 200")) {
               return "CONNECT failed: " + var19;
            }
         } else {
            var7.write(var0.b() ? new byte[]{5, 2, 0, 2} : new byte[]{5, 1, 0});
            var7.flush();
            int var8 = var6.read();
            int var9 = var6.read();
            if (var8 != 5) {
               return "Not a SOCKS5 proxy";
            }

            if (var9 == 2) {
               if (!var0.b()) {
                  return "Proxy needs a username/password";
               }

               byte[] var10 = var0.f_d.getBytes(StandardCharsets.UTF_8);
               byte[] var11 = var0.f_e.getBytes(StandardCharsets.UTF_8);
               byte[] var12 = new byte[3 + var10.length + var11.length];
               var12[0] = 1;
               var12[1] = (byte)var10.length;
               System.arraycopy(var10, 0, var12, 2, var10.length);
               var12[2 + var10.length] = (byte)var11.length;
               System.arraycopy(var11, 0, var12, 3 + var10.length, var11.length);
               var7.write(var12);
               var7.flush();
               var6.read();
               if (var6.read() != 0) {
                  return "Username/password rejected";
               }
            } else if (var9 != 0) {
               return var9 == 255 ? "Proxy rejected our auth methods" : "Proxy needs authentication";
            }

            var7.write(a(var4, true));
            var7.flush();
            var6.read();
            int var21 = var6.read();
            var6.read();
            int var25 = var6.read();

            int var26 = switch (var25) {
               case 1 -> 4;
               default -> -1;
               case 3 -> var6.read();
               case 4 -> 16;
            };
            if (var26 < 0) {
               return "Proxy sent an unknown address type";
            }

            var6.skipNBytes(var26 + 2);
            if (var21 != 0) {
               return "Proxy refused the test connection (code " + var21 + ")";
            }
         }

         var1[0] = System.currentTimeMillis() - var2;
         return null;
      } catch (Exception var16) {
         return var16.getClass().getSimpleName() + ": " + var16.getMessage();
      }
   }

   private static String a(InputStream var0) throws IOException {
      StringBuilder var1 = new StringBuilder();

      int var2;
      while ((var2 = var0.read()) != -1 && var2 != 10) {
         if (var2 != 13) {
            var1.append((char)var2);
         }
      }

      return var1.length() == 0 && var2 == -1 ? null : var1.toString();
   }

   public static final class I_a {
      public final ProxyA.I_c f_a;
      public final String f_b;
      public final int f_c;
      public final String f_d;
      public final String f_e;
      public final boolean f_f;

      public I_a(ProxyA.I_c var1, String var2, int var3, String var4, String var5, boolean var6) {
         this.f_a = var1;
         this.f_b = var2 == null ? "" : var2.trim();
         this.f_c = var3;
         this.f_d = var4 == null ? "" : var4.trim();
         this.f_e = var5 == null ? "" : var5;
         this.f_f = var6;
      }

      public boolean a() {
         return !this.f_b.isEmpty() && this.f_c > 0 && this.f_c <= 65535;
      }

      public boolean b() {
         return !this.f_d.isEmpty();
      }
   }

   private static final class I_b extends ChannelDuplexHandler {
      private static final int f_a = 12000;
      private final ProxyA.I_a f_b;
      private InetSocketAddress f_c;
      private ChannelPromise f_d;
      private ByteBuf f_e;
      private int f_f;
      private boolean f_g;
      private final ArrayDeque<Object[]> f_h = new ArrayDeque<>();
      private ScheduledFuture<?> f_i;

      I_b(ProxyA.I_a var1) {
         this.f_b = var1;
      }

      public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) {
         this.f_c = (InetSocketAddress)var2;
         this.f_d = var4;
         InetSocketAddress var5 = new InetSocketAddress(this.f_b.f_b, this.f_b.f_c);
         ChannelPromise var6 = var1.newPromise();
         var6.addListener(var2x -> {
            if (!var2x.isSuccess()) {
               this.a(var1, var2x.cause());
            }
         });
         var1.connect(var5, var3, var6);
         this.f_i = var1.executor().schedule(() -> {
            if (!this.f_g) {
               this.a(var1, new IOException("Proxy handshake timed out"));
            }
         }, 12000L, TimeUnit.MILLISECONDS);
      }

      public void channelActive(ChannelHandlerContext var1) {
         this.f_e = var1.alloc().buffer();
         if (this.f_b.f_a == ProxyA.I_c.HTTP) {
            this.f_f = 10;
            var1.writeAndFlush(Unpooled.wrappedBuffer(this.d()));
         } else {
            this.f_f = 0;
            var1.writeAndFlush(Unpooled.wrappedBuffer(this.a()));
         }
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) {
         if (!this.f_g && var2 instanceof ByteBuf var3) {
            this.f_e.writeBytes(var3);
            var3.release();

            try {
               if (this.f_b.f_a == ProxyA.I_c.HTTP) {
                  this.b(var1);
               } else {
                  this.a(var1);
               }
            } catch (Exception var5) {
               this.a(var1, var5);
            }
         } else {
            var1.fireChannelRead(var2);
         }
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
         if (this.f_g) {
            var1.write(var2, var3);
         } else {
            this.f_h.add(new Object[]{var2, var3});
         }
      }

      public void channelInactive(ChannelHandlerContext var1) {
         if (!this.f_g) {
            this.a(var1, new IOException("Proxy closed the connection during handshake"));
         }

         var1.fireChannelInactive();
      }

      private void a(ChannelHandlerContext var1) {
         if (this.f_f == 0) {
            if (this.f_e.readableBytes() < 2) {
               return;
            }

            int var2 = this.f_e.readByte() & 255;
            int var3 = this.f_e.readByte() & 255;
            if (var2 != 5) {
               throw new IllegalStateException("Not a SOCKS5 proxy");
            }

            if (var3 == 0) {
               this.f_f = 2;
               var1.writeAndFlush(Unpooled.wrappedBuffer(this.c()));
            } else {
               if (var3 != 2 || !this.f_b.b()) {
                  throw new IllegalStateException(var3 == 255 ? "Proxy rejected our auth methods" : "Proxy needs authentication");
               }

               this.f_f = 1;
               var1.writeAndFlush(Unpooled.wrappedBuffer(this.b()));
            }
         }

         if (this.f_f == 1) {
            if (this.f_e.readableBytes() < 2) {
               return;
            }

            this.f_e.readByte();
            if ((this.f_e.readByte() & 255) != 0) {
               throw new IllegalStateException("Proxy username/password rejected");
            }

            this.f_f = 2;
            var1.writeAndFlush(Unpooled.wrappedBuffer(this.c()));
         }

         if (this.f_f == 2) {
            if (this.f_e.readableBytes() < 5) {
               return;
            }

            this.f_e.markReaderIndex();
            this.f_e.readByte();
            int var5 = this.f_e.readByte() & 255;
            this.f_e.readByte();
            int var6 = this.f_e.readByte() & 255;

            int var4 = switch (var6) {
               case 1 -> 4;
               default -> -2;
               case 3 -> this.f_e.readableBytes() >= 1 ? this.f_e.readByte() & 0xFF : -1;
               case 4 -> 16;
            };
            if (var4 == -2) {
               throw new IllegalStateException("Proxy sent an unknown address type");
            }

            if (var4 == -1 || this.f_e.readableBytes() < var4 + 2) {
               this.f_e.resetReaderIndex();
               return;
            }

            this.f_e.skipBytes(var4 + 2);
            if (var5 != 0) {
               throw new IllegalStateException("Proxy refused the connection (code " + var5 + ")");
            }

            this.c(var1);
         }
      }

      private void b(ChannelHandlerContext var1) {
         int var2 = ProxyA.a(this.f_e);
         if (var2 < 0) {
            if (this.f_e.readableBytes() > 8192) {
               throw new IllegalStateException("Proxy sent an oversized HTTP reply");
            }
         } else {
            byte[] var3 = new byte[var2];
            this.f_e.readBytes(var3);
            this.f_e.skipBytes(4);
            String var4 = new String(var3, StandardCharsets.US_ASCII);
            String var5 = var4.split("\r\n", 2)[0];
            if (!var5.contains(" 200 ") && !var5.endsWith(" 200")) {
               throw new IllegalStateException("Proxy CONNECT failed: " + var5);
            }

            this.c(var1);
         }
      }

      private void c(ChannelHandlerContext var1) {
         this.f_g = true;
         if (this.f_i != null) {
            this.f_i.cancel(false);
         }

         if (this.f_e.isReadable()) {
            ByteBuf var2 = this.f_e.readSlice(this.f_e.readableBytes()).retain();
            var1.fireChannelRead(var2);
         }

         this.f_e.release();
         this.f_e = null;
         var1.pipeline().remove(this);
         if (this.f_d != null && !this.f_d.isDone()) {
            this.f_d.setSuccess();
         }

         Object[] var3;
         while ((var3 = this.f_h.poll()) != null) {
            var1.write(var3[0], (ChannelPromise)var3[1]);
         }

         var1.flush();
         var1.fireChannelActive();
      }

      private void a(ChannelHandlerContext var1, Throwable var2) {
         if (!this.f_g) {
            this.f_g = true;
            if (this.f_i != null) {
               this.f_i.cancel(false);
            }

            if (this.f_e != null) {
               this.f_e.release();
               this.f_e = null;
            }

            Object[] var3;
            while ((var3 = this.f_h.poll()) != null) {
               ((ChannelPromise)var3[1]).tryFailure(var2);
               ReferenceCountUtil.release(var3[0]);
            }

            if (this.f_d != null && !this.f_d.isDone()) {
               this.f_d.setFailure(var2);
            }

            var1.close();
         }
      }

      private byte[] a() {
         return this.f_b.b() ? new byte[]{5, 2, 0, 2} : new byte[]{5, 1, 0};
      }

      private byte[] b() {
         byte[] var1 = this.f_b.f_d.getBytes(StandardCharsets.UTF_8);
         byte[] var2 = this.f_b.f_e.getBytes(StandardCharsets.UTF_8);
         byte[] var3 = new byte[3 + var1.length + var2.length];
         var3[0] = 1;
         var3[1] = (byte)var1.length;
         System.arraycopy(var1, 0, var3, 2, var1.length);
         var3[2 + var1.length] = (byte)var2.length;
         System.arraycopy(var2, 0, var3, 3 + var1.length, var2.length);
         return var3;
      }

      private byte[] c() {
         return ProxyA.a(this.f_c, this.f_b.f_f);
      }

      private byte[] d() {
         String var1 = ProxyA.b(this.f_c, this.f_b.f_f);
         StringBuilder var2 = new StringBuilder();
         var2.append("CONNECT ").append(var1).append(" HTTP/1.1\r\n");
         var2.append("Host: ").append(var1).append("\r\n");
         if (this.f_b.b()) {
            String var3 = Base64.getEncoder().encodeToString((this.f_b.f_d + ":" + this.f_b.f_e).getBytes(StandardCharsets.UTF_8));
            var2.append("Proxy-Authorization: Basic ").append(var3).append("\r\n");
         }

         var2.append("Proxy-Connection: keep-alive\r\n\r\n");
         return var2.toString().getBytes(StandardCharsets.US_ASCII);
      }
   }

   public enum I_c {
      SOCKS5,
      HTTP;
   }
}
