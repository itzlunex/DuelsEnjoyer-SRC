package com.duelsenjoyer.client.util;

import com.mojang.blaze3d.Blaze3D;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.TextInputManager;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.PositionAndRotation;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPunchPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.sdl.SDLDialog;
import org.lwjgl.sdl.SDLMouse;
import org.lwjgl.sdl.SDL_DialogFileCallback;
import org.lwjgl.sdl.SDL_DialogFileFilter;
import org.lwjgl.sdl.SDL_DialogFileFilter.Buffer;
import org.lwjgl.system.MemoryUtil;

public final class EntityUtil {
   private static final double[] f_a = new double[2];
   private static final int[] f_b = new int[]{
      48,
      39,
      49,
      30,
      50,
      31,
      51,
      32,
      52,
      33,
      53,
      34,
      54,
      35,
      55,
      36,
      56,
      37,
      57,
      38,
      65,
      4,
      66,
      5,
      67,
      6,
      68,
      7,
      69,
      8,
      70,
      9,
      71,
      10,
      72,
      11,
      73,
      12,
      74,
      13,
      75,
      14,
      76,
      15,
      77,
      16,
      78,
      17,
      79,
      18,
      80,
      19,
      81,
      20,
      82,
      21,
      83,
      22,
      84,
      23,
      85,
      24,
      86,
      25,
      87,
      26,
      88,
      27,
      89,
      28,
      90,
      29,
      290,
      58,
      291,
      59,
      292,
      60,
      293,
      61,
      294,
      62,
      295,
      63,
      296,
      64,
      297,
      65,
      298,
      66,
      299,
      67,
      300,
      68,
      301,
      69,
      302,
      104,
      303,
      105,
      304,
      106,
      305,
      107,
      306,
      108,
      307,
      109,
      308,
      110,
      309,
      111,
      310,
      112,
      311,
      113,
      312,
      114,
      313,
      115,
      282,
      83,
      320,
      98,
      321,
      89,
      322,
      90,
      323,
      91,
      324,
      92,
      325,
      93,
      326,
      94,
      327,
      95,
      328,
      96,
      329,
      97,
      330,
      220,
      335,
      88,
      336,
      103,
      264,
      81,
      263,
      80,
      262,
      79,
      265,
      82,
      334,
      87,
      39,
      52,
      92,
      49,
      44,
      54,
      61,
      46,
      96,
      53,
      91,
      47,
      45,
      45,
      332,
      85,
      46,
      55,
      93,
      48,
      59,
      51,
      47,
      56,
      32,
      44,
      258,
      43,
      342,
      226,
      341,
      224,
      340,
      225,
      346,
      230,
      345,
      228,
      344,
      229,
      257,
      40,
      256,
      41,
      259,
      42,
      261,
      76,
      269,
      77,
      268,
      74,
      260,
      73,
      267,
      78,
      266,
      75,
      280,
      57,
      284,
      72,
      281,
      71,
      283,
      70,
      331,
      84,
      333,
      86,
      343,
      227,
      347,
      231,
      348,
      101,
      161,
      50,
      162,
      100
   };
   private static final int f_c = 1000;
   private static final int[] f_d = new int[512];
   private static final int[] f_e = new int[512];
   private static long f_f;

   private EntityUtil() {
   }

   public static void a(LivingEntity var0) {
      var0.swing(InteractionHand.MAIN_HAND, var0.getMainHandItem().getAttackAnimation(), false);
      if (var0 instanceof LocalPlayer var1 && var1.connection != null) {
         var1.connection.send(ServerboundPunchPacket.INSTANCE);
      }
   }

   public static void a() {
      if (Minecraft.getInstance().getConnection() != null) {
         f_f = -1L;
         Minecraft.getInstance().getConnection().send(ServerboundPunchPacket.INSTANCE);
         b();
      }
   }

   public static void b() {
      f_f = InventoryUtil.b();
   }

   public static boolean a(Packet<?> var0) {
      if (f_f >= 0L && var0 == ServerboundPunchPacket.INSTANCE) {
         boolean var1 = f_f == InventoryUtil.b();
         f_f = -1L;
         return var1;
      } else {
         return false;
      }
   }

   public static void a(LivingEntity var0, InteractionHand var1) {
      var0.swing(var1, var0.getItemInHand(var1).getInteractAnimation(), false);
   }

   public static void b(LivingEntity var0, InteractionHand var1) {
      var0.swing(var1, var0.getItemInHand(var1).getAttackAnimation(), false);
   }

   public static void a(LocalPlayer var0, boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.gameMode != null) {
         var2.gameMode.dropItem(var0, var1);
      }
   }

   public static boolean a(Item var0) {
      return var0 instanceof BlockItem var1 && var1.getBlock() instanceof BedBlock;
   }

   public static boolean a(int var0) {
      return var0 >= 0 && InputConstants.isKeyDown(var0);
   }

   public static boolean b(int var0) {
      return var0 >= 1 && var0 <= 32 ? (SDLMouse.SDL_GetMouseState((FloatBuffer)null, (FloatBuffer)null) & 1 << var0 - 1) != 0 : false;
   }

   public static void a(KeyMapping var0, boolean var1) {
      if (var0.isDown() != var1) {
         var0.setDown(var1);
         if (var0.isDown() != var1) {
            var0.setDown(true);
         }
      }
   }

   public static boolean a(KeyMapping var0) {
      Options var1 = Minecraft.getInstance().options;
      return var0 == var1.keyShift && (Boolean)var1.toggleCrouch().get()
         || var0 == var1.keySprint && (Boolean)var1.toggleSprint().get()
         || var0 == var1.keyUse && (Boolean)var1.toggleUse().get()
         || var0 == var1.keyAttack && (Boolean)var1.toggleAttack().get();
   }

   public static double[] c() {
      Minecraft var0 = Minecraft.getInstance();
      f_a[0] = var0.mouseHandler.xpos();
      f_a[1] = var0.mouseHandler.ypos();
      return f_a;
   }

   public static void a(double var0, double var2) {
      SDLMouse.SDL_WarpMouseInWindow(Minecraft.getInstance().getWindow().handle(), (float)var0, (float)var2);
   }

   public static boolean d() {
      return !Minecraft.getInstance().mouseHandler.isMouseGrabbed();
   }

   public static int c(int var0) {
      return var0 == 1 ? 0 : (var0 == 3 ? 1 : (var0 == 2 ? 2 : Math.max(0, var0 - 1)));
   }

   public static int d(int var0) {
      return var0 == 3 ? 2 : (var0 == 2 ? 3 : var0);
   }

   public static void a(String var0) {
      Blaze3D.openUri(URI.create(var0));
   }

   public static void a(Path var0) {
      Blaze3D.openPath(var0);
   }

   public static String a(String var0, String var1, String... var2) {
      CompletableFuture var3 = new CompletableFuture();
      Minecraft var4 = Minecraft.getInstance();
      var4.execute(() -> {
         try {
            ByteBuffer var4x = MemoryUtil.memUTF8(var1);
            ByteBuffer var5 = MemoryUtil.memUTF8(String.join(";", var2));
            Buffer var6x = SDL_DialogFileFilter.calloc(1);
            ((SDL_DialogFileFilter)var6x.get(0)).name(var4x).pattern(var5);
            SDL_DialogFileCallback[] var7 = new SDL_DialogFileCallback[1];
            var7[0] = new SDL_DialogFileCallback() {
               @Override
               public void invoke(long var6xx, long var8x, int var10) {
                  String var11 = null;
                  if (var8x != 0L) {
                     long var12 = MemoryUtil.memGetAddress(var8x);
                     if (var12 != 0L) {
                        var11 = MemoryUtil.memUTF8(var12);
                     }
                  }

                  var3.complete(var11);
                  var4.execute(() -> {
                     var7[0].free();
                     var6x.free();
                     MemoryUtil.memFree(var4x);
                     MemoryUtil.memFree(var5);
                  });
               }
            };
            SDLDialog.SDL_ShowOpenFileDialog(var7[0], 0L, var4.getWindow().handle(), var6x, (CharSequence)null, false);
         } catch (Throwable var8) {
            var3.complete(null);
         }
      });

      try {
         return (String)var3.get(30L, TimeUnit.MINUTES);
      } catch (Exception var6) {
         return null;
      }
   }

   public static int a(boolean var0, int var1) {
      if (!var0) {
         return var1 == 3 ? 1 : (var1 == 2 ? 2 : var1 - 1);
      } else if (var1 < 0) {
         return -1;
      } else {
         return var1 < f_e.length && f_e[var1] >= 0 ? f_e[var1] : 1000 + var1;
      }
   }

   public static int b(boolean var0, int var1) {
      if (!var0) {
         return var1 == 1 ? 3 : (var1 == 2 ? 2 : var1 + 1);
      } else if (var1 >= 1000) {
         return var1 - 1000 < f_e.length ? var1 - 1000 : -1;
      } else {
         return var1 >= 0 && var1 < f_d.length && f_d[var1] >= 0 ? f_d[var1] : -1;
      }
   }

   public static Vec3 a(Entity var0) {
      InterpolationHandler var1 = var0.getInterpolation();
      PositionAndRotation var2 = var1 != null ? var1.target() : null;
      return var2 != null ? var2.position() : var0.position();
   }

   public static float b(Entity var0) {
      InterpolationHandler var1 = var0.getInterpolation();
      PositionAndRotation var2 = var1 != null ? var1.target() : null;
      return var2 != null ? var2.yRot() : var0.getYRot();
   }

   public static String e() {
      Minecraft var0 = Minecraft.getInstance();
      ServerData var1 = var0.getCurrentServer();
      if (var1 != null) {
         return var1.ip.toLowerCase(Locale.ROOT);
      }

      if (!var0.isLocalServer()) {
         return "?";
      }

      try {
         Path var2 = var0.getSingleplayerServer().getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize();
         return "singleplayer/" + var2.getFileName();
      } catch (RuntimeException var3) {
         return "singleplayer";
      }
   }

   public static <V> void a(Map<String, V> var0, String var1) {
      if (var1.startsWith("singleplayer/") && !var0.containsKey(var1)) {
         V var2 = var0.remove("singleplayer" + var1.substring(var1.lastIndexOf(124)));
         if (var2 != null) {
            var0.put(var1, var2);
         }
      }
   }

   public static float c(Entity var0) {
      InterpolationHandler var1 = var0.getInterpolation();
      PositionAndRotation var2 = var1 != null ? var1.target() : null;
      return var2 != null ? var2.xRot() : var0.getXRot();
   }

   public static void a(Object var0, boolean var1) {
      try {
         TextInputManager var2 = Minecraft.getInstance().textInputManager();
         if (var2 == null) {
            return;
         }

         if (var1) {
            var2.startTextInput(var0);
         } else {
            var2.stopTextInput(var0);
         }
      } catch (Throwable var3) {
      }
   }

   static {
      Arrays.fill(f_d, -1);
      Arrays.fill(f_e, -1);

      for (int var0 = 0; var0 < f_b.length; var0 += 2) {
         f_d[f_b[var0]] = f_b[var0 + 1];
         f_e[f_b[var0 + 1]] = f_b[var0];
      }

      f_f = -1L;
   }
}
