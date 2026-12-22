package com.duelsenjoyer.client.event;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EventBus {
   private static final Logger f_a = LoggerFactory.getLogger("DuelsEnjoyer");
   private static final MethodType f_b = MethodType.methodType(void.class, Object.class);
   private static final EventBus.I_b[] f_c = new EventBus.I_b[0];
   private static final Map<Class<?>, List<Method>> f_d = new ConcurrentHashMap<>();
   private static final Map<Class<?>, EventBus.I_b[]> f_e = new ConcurrentHashMap<>();
   private static final Map<EventBus.I_a, long[]> f_f = new ConcurrentHashMap<>();

   private EventBus() {
   }

   public static synchronized void subscribe(Object var0) {
      for (Method var2 : a(var0.getClass())) {
         Class var3 = var2.getParameterTypes()[0];
         EventBus.I_b[] var4 = f_e.getOrDefault(var3, f_c);
         boolean var5 = false;

         for (EventBus.I_b var9 : var4) {
            if (var9.a == var0 && var9.b.equals(var2)) {
               var5 = true;
               break;
            }
         }

         if (!var5) {
            int var11 = var2.getAnnotation(EventHandler.class).priority();

            MethodHandle var12;
            try {
               var12 = MethodHandles.lookup().unreflect(var2).bindTo(var0).asType(f_b);
            } catch (IllegalAccessException var10) {
               throw new RuntimeException(var10);
            }

            int var13 = 0;

            while (var13 < var4.length && var4[var13].d >= var11) {
               var13++;
            }

            EventBus.I_b[] var14 = new EventBus.I_b[var4.length + 1];
            System.arraycopy(var4, 0, var14, 0, var13);
            var14[var13] = new EventBus.I_b(var0, var2, var12, var11);
            System.arraycopy(var4, var13, var14, var13 + 1, var4.length - var13);
            f_e.put(var3, var14);
         }
      }
   }

   public static synchronized void unsubscribe(Object var0) {
      for (Entry var2 : f_e.entrySet()) {
         EventBus.I_b[] var3 = (EventBus.I_b[])var2.getValue();
         int var4 = 0;

         for (EventBus.I_b var8 : var3) {
            if (var8.a != var0) {
               var4++;
            }
         }

         if (var4 != var3.length) {
            EventBus.I_b[] var11 = var4 == 0 ? f_c : new EventBus.I_b[var4];
            int var12 = 0;

            for (EventBus.I_b var10 : var3) {
               if (var10.a != var0) {
                  var11[var12++] = var10;
               }
            }

            var2.setValue(var11);
         }
      }
   }

   public static <T> T post(T var0) {
      EventBus.I_b[] var1 = f_e.get(var0.getClass());
      if (var1 != null && var1.length != 0) {
         CancellableEvent var2 = var0 instanceof CancellableEvent var3 ? var3 : null;

         for (EventBus.I_b var6 : var1) {
            try {
               var6.c.invokeExact((Object)var0);
            } catch (Throwable var8) {
               a(var6, var0, var8);
            }

            if (var2 != null && var2.isCancelled()) {
               break;
            }
         }

         return (T)var0;
      } else {
         return (T)var0;
      }
   }

   private static void a(EventBus.I_b var0, Object var1, Throwable var2) {
      long[] var3 = f_f.computeIfAbsent(new EventBus.I_a(var0.a, var0.b), var0x -> new long[2]);
      long var4 = System.currentTimeMillis();
      long var6 = ++var3[0];
      if (var6 <= 3L) {
         f_a.error("Error in {} while handling {}", new Object[]{var0.a.getClass().getSimpleName(), var1.getClass().getSimpleName(), var2});
      } else {
         if (var4 - var3[1] < 30000L) {
            return;
         }

         f_a.error(
            "Error in {} while handling {} ({} times so far): {}",
            new Object[]{var0.a.getClass().getSimpleName(), var1.getClass().getSimpleName(), var6, var2.toString()}
         );
      }

      var3[1] = var4;
   }

   private static List<Method> a(Class<?> var0) {
      return f_d.computeIfAbsent(var0, var0x -> {
         ArrayList var1 = new ArrayList();

         for (Class var2 = var0x; var2 != null && var2 != Object.class; var2 = var2.getSuperclass()) {
            for (Method var6 : var2.getDeclaredMethods()) {
               if (var6.isAnnotationPresent(EventHandler.class) && var6.getParameterCount() == 1) {
                  var6.setAccessible(true);
                  var1.add(var6);
               }
            }
         }

         return var1;
      });
   }

   private record I_a(Object a, Method b) {
   }

   private record I_b(Object a, Method b, MethodHandle c, int d) {
   }
}
