package com.duelsenjoyer.client;

import com.duelsenjoyer.client.d.a.C_aa;
import com.duelsenjoyer.client.d.a.C_ab;
import com.duelsenjoyer.client.d.a.C_ac;
import com.duelsenjoyer.client.d.a.C_ad;
import com.duelsenjoyer.client.d.a.C_ae;
import com.duelsenjoyer.client.d.a.C_ag;
import com.duelsenjoyer.client.d.a.C_ah;
import com.duelsenjoyer.client.d.a.C_ai;
import com.duelsenjoyer.client.d.a.C_aj;
import com.duelsenjoyer.client.d.a.C_am;
import com.duelsenjoyer.client.d.a.C_an;
import com.duelsenjoyer.client.d.a.C_ao;
import com.duelsenjoyer.client.d.a.C_ap;
import com.duelsenjoyer.client.d.a.C_aq;
import com.duelsenjoyer.client.d.a.C_ar;
import com.duelsenjoyer.client.d.a.C_as;
import com.duelsenjoyer.client.d.a.C_at;
import com.duelsenjoyer.client.d.a.C_au;
import com.duelsenjoyer.client.d.a.C_s;
import com.duelsenjoyer.client.d.a.C_t;
import com.duelsenjoyer.client.d.a.C_u;
import com.duelsenjoyer.client.d.a.C_v;
import com.duelsenjoyer.client.d.a.C_w;
import com.duelsenjoyer.client.d.a.C_x;
import com.duelsenjoyer.client.d.a.C_y;
import com.duelsenjoyer.client.d.a.C_z;
import com.duelsenjoyer.client.d.b.C_f;
import com.duelsenjoyer.client.d.b.C_g;
import com.duelsenjoyer.client.d.b.C_h;
import com.duelsenjoyer.client.d.b.C_i;
import com.duelsenjoyer.client.d.b.C_j;
import com.duelsenjoyer.client.d.b.C_k;
import com.duelsenjoyer.client.d.b.C_l;
import com.duelsenjoyer.client.d.b.C_m;
import com.duelsenjoyer.client.d.b.C_n;
import com.duelsenjoyer.client.d.b.C_o;
import com.duelsenjoyer.client.d.b.C_p;
import com.duelsenjoyer.client.d.b.C_q;
import com.duelsenjoyer.client.d.b.C_r;
import com.duelsenjoyer.client.d.f.C_af;
import com.duelsenjoyer.client.d.f.C_av;
import com.duelsenjoyer.client.d.f.C_aw;
import com.duelsenjoyer.client.d.f.C_ax;
import java.nio.file.Files;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeRenderPass;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.EndMain;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DuelsenjoyerClient implements ClientModInitializer {
   public static final Logger LOG = LoggerFactory.getLogger("DuelsEnjoyer");
   private static int autosaveTicks;
   private static boolean ready;

   public void onInitializeClient() {
      com.duelsenjoyer.client.d.C_c var1 = com.duelsenjoyer.client.d.C_c.a();
      var1.a(new C_n());
      var1.a(new C_l());
      var1.a(new C_k());
      var1.a(new C_p());
      var1.a(new com.duelsenjoyer.client.d.b.C_d());
      var1.a(new com.duelsenjoyer.client.d.b.C_e());
      var1.a(new com.duelsenjoyer.client.d.b.C_b());
      var1.a(new C_f());
      var1.a(new C_h());
      var1.a(new com.duelsenjoyer.client.d.b.C_a());
      var1.a(new C_q());
      var1.a(new C_r());
      var1.a(new C_i());
      var1.a(new com.duelsenjoyer.client.d.b.C_c());
      var1.a(new C_j());
      var1.a(new C_m());
      var1.a(new C_g());
      var1.a(new C_o());
      var1.a(new com.duelsenjoyer.client.d.g.C_a());
      var1.a(new com.duelsenjoyer.client.d.a.C_k());
      var1.a(new com.duelsenjoyer.client.d.d.C_l());
      var1.a(new com.duelsenjoyer.client.d.e.C_a());
      var1.a(new com.duelsenjoyer.client.d.e.C_f());
      var1.a(new C_y());
      var1.a(new com.duelsenjoyer.client.d.a.C_j());
      var1.a(new C_am());
      var1.a(new C_an());
      var1.a(new com.duelsenjoyer.client.d.a.C_i());
      var1.a(new C_z());
      var1.a(new C_aa());
      var1.a(new C_x());
      var1.a(new C_u());
      var1.a(new C_ag());
      var1.a(new com.duelsenjoyer.client.d.a.C_o());
      var1.a(new C_ab());
      var1.a(new C_as());
      var1.a(new C_at());
      var1.a(new C_ad());
      var1.a(new com.duelsenjoyer.client.d.a.C_q());
      var1.a(new C_ae());
      var1.a(new C_ao());
      var1.a(new C_aq());
      var1.a(new com.duelsenjoyer.client.d.a.C_h());
      var1.a(new C_ap());
      var1.a(new com.duelsenjoyer.client.d.a.C_m());
      var1.a(new com.duelsenjoyer.client.d.a.C_l());
      var1.a(new com.duelsenjoyer.client.d.a.C_c());
      var1.a(new C_au());
      var1.a(new C_ar());
      var1.a(new com.duelsenjoyer.client.d.a.C_f());
      var1.a(new C_t());
      var1.a(new C_v());
      var1.a(new com.duelsenjoyer.client.d.a.C_g());
      var1.a(new com.duelsenjoyer.client.d.a.C_b());
      var1.a(new C_w());
      var1.a(new C_ac());
      var1.a(new com.duelsenjoyer.client.d.a.C_a());
      var1.a(new com.duelsenjoyer.client.d.a.C_e());
      var1.a(new com.duelsenjoyer.client.d.a.C_d());
      var1.a(new C_aj());
      var1.a(new C_ai());
      var1.a(new C_ah());
      var1.a(new C_s());
      var1.a(new com.duelsenjoyer.client.d.e.C_h());
      var1.a(new com.duelsenjoyer.client.d.e.C_m());
      var1.a(new com.duelsenjoyer.client.d.e.C_g());
      var1.a(new com.duelsenjoyer.client.d.e.C_e());
      var1.a(new com.duelsenjoyer.client.d.e.C_c());
      var1.a(new com.duelsenjoyer.client.d.e.C_b());
      var1.a(new com.duelsenjoyer.client.d.e.C_d());
      var1.a(new com.duelsenjoyer.client.d.e.C_j());
      var1.a(new com.duelsenjoyer.client.d.e.C_i());
      var1.a(new com.duelsenjoyer.client.d.e.C_p());
      var1.a(new com.duelsenjoyer.client.d.e.C_n());
      var1.a(new com.duelsenjoyer.client.d.e.C_l());
      var1.a(new com.duelsenjoyer.client.d.e.C_k());
      var1.a(new com.duelsenjoyer.client.d.d.C_j());
      var1.a(new com.duelsenjoyer.client.d.d.C_e());
      var1.a(new com.duelsenjoyer.client.d.d.C_b());
      var1.a(new com.duelsenjoyer.client.d.d.C_k());
      var1.a(new com.duelsenjoyer.client.d.d.C_d());
      var1.a(new com.duelsenjoyer.client.d.d.C_i());
      var1.a(new com.duelsenjoyer.client.d.d.C_a());
      var1.a(new com.duelsenjoyer.client.d.d.C_h());
      var1.a(new com.duelsenjoyer.client.d.d.C_c());
      var1.a(new com.duelsenjoyer.client.d.d.C_g());
      var1.a(new com.duelsenjoyer.client.d.f.C_x());
      var1.a(new com.duelsenjoyer.client.d.f.C_r());
      var1.a(new com.duelsenjoyer.client.d.f.C_o());
      var1.a(new com.duelsenjoyer.client.d.f.C_ab());
      var1.a(new com.duelsenjoyer.client.d.f.C_am());
      var1.a(new com.duelsenjoyer.client.d.f.C_as());
      var1.a(new com.duelsenjoyer.client.d.f.C_m());
      var1.a(new com.duelsenjoyer.client.d.f.C_b());
      var1.a(new com.duelsenjoyer.client.d.f.C_aa());
      var1.a(new com.duelsenjoyer.client.d.f.C_e());
      var1.a(new com.duelsenjoyer.client.d.f.C_n());
      var1.a(new com.duelsenjoyer.client.d.f.C_ap());
      var1.a(new com.duelsenjoyer.client.d.f.C_ag());
      var1.a(new C_af());
      var1.a(new C_aw());
      var1.a(new com.duelsenjoyer.client.d.f.C_g());
      var1.a(new com.duelsenjoyer.client.d.f.C_ac());
      var1.a(new com.duelsenjoyer.client.d.f.C_aq());
      var1.a(new com.duelsenjoyer.client.d.f.C_au());
      var1.a(new com.duelsenjoyer.client.d.f.C_ar());
      var1.a(new com.duelsenjoyer.client.d.f.C_c());
      var1.a(new com.duelsenjoyer.client.d.f.C_w());
      var1.a(new com.duelsenjoyer.client.d.f.C_y());
      var1.a(new com.duelsenjoyer.client.d.f.C_ah());
      var1.a(new com.duelsenjoyer.client.d.f.C_l());
      var1.a(new com.duelsenjoyer.client.d.f.C_p());
      var1.a(new com.duelsenjoyer.client.d.f.C_v());
      var1.a(new com.duelsenjoyer.client.d.f.C_j());
      var1.a(new com.duelsenjoyer.client.d.f.C_u());
      var1.a(new com.duelsenjoyer.client.d.f.C_ae());
      var1.a(new com.duelsenjoyer.client.d.f.C_d());
      var1.a(new com.duelsenjoyer.client.d.f.C_aj());
      var1.a(new com.duelsenjoyer.client.d.f.C_h());
      var1.a(new com.duelsenjoyer.client.d.f.C_i());
      var1.a(new com.duelsenjoyer.client.d.f.C_q());
      var1.a(new com.duelsenjoyer.client.d.f.C_ai());
      var1.a(new com.duelsenjoyer.client.d.f.C_s());
      var1.a(new com.duelsenjoyer.client.d.f.C_t());
      var1.a(new C_ax());
      var1.a(new com.duelsenjoyer.client.d.f.C_a());
      var1.a(new com.duelsenjoyer.client.d.f.C_at());
      var1.a(new com.duelsenjoyer.client.d.f.C_k());
      var1.a(new C_av());
      var1.a(new com.duelsenjoyer.client.d.f.C_z());
      var1.a(new com.duelsenjoyer.client.d.c.C_t());
      var1.a(new com.duelsenjoyer.client.d.c.C_s());
      var1.a(new com.duelsenjoyer.client.d.c.C_n());
      var1.a(new com.duelsenjoyer.client.d.c.C_p());
      var1.a(new com.duelsenjoyer.client.d.c.C_q());
      var1.a(new com.duelsenjoyer.client.d.c.C_o());
      var1.a(new com.duelsenjoyer.client.d.c.C_a());
      var1.a(new com.duelsenjoyer.client.d.c.C_f());
      var1.a(new com.duelsenjoyer.client.d.c.C_b());
      var1.a(new com.duelsenjoyer.client.d.c.C_d());
      var1.a(new com.duelsenjoyer.client.d.c.C_i());
      var1.a(new com.duelsenjoyer.client.d.c.C_k());
      var1.a(new com.duelsenjoyer.client.d.c.C_u());
      var1.a(new com.duelsenjoyer.client.d.c.C_e());
      var1.a(new com.duelsenjoyer.client.d.c.C_g());
      var1.a(new com.duelsenjoyer.client.d.c.C_c());
      var1.a(new com.duelsenjoyer.client.d.c.C_r());
      var1.a(new com.duelsenjoyer.client.d.c.C_j());
      var1.a(new com.duelsenjoyer.client.d.c.C_w());
      var1.a(new com.duelsenjoyer.client.d.c.C_l());
      com.duelsenjoyer.client.g.C_ag.a();
      com.duelsenjoyer.client.g.C_ap.a();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> com.duelsenjoyer.client.g.C_c.f());
      com.duelsenjoyer.client.g.C_v.a();
      C_b.a();
      com.duelsenjoyer.client.d.C_c.a().a(com.duelsenjoyer.client.d.g.C_a.class).a();
      com.duelsenjoyer.client.d.C_c.a().a();
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)var0 -> {
         com.duelsenjoyer.client.g.C_ag.i();
         com.duelsenjoyer.client.a.C_d.c(com.duelsenjoyer.client.a.C_o.I_a.f_a);
         com.duelsenjoyer.client.g.C_v.g();
         com.duelsenjoyer.client.a.C_d.c(com.duelsenjoyer.client.a.C_o.I_d.f_a);
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         if (!ready) {
            ready = true;
            com.duelsenjoyer.client.d.C_c.a().f();
            var0.getWindow().setTitle("DuelsEnjoyer Client v26.3");
         }

         com.duelsenjoyer.client.a.C_d.c(com.duelsenjoyer.client.a.C_o.I_c.f_a);
         if (++autosaveTicks >= 1200) {
            autosaveTicks = 0;
            C_b.b();
         }
      });
      ClientPlayConnectionEvents.JOIN.register((Join)(var0, var1x, var2) -> var2.execute(() -> com.duelsenjoyer.client.d.C_c.a().d()));
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1x) -> var1x.execute(() -> {
         com.duelsenjoyer.client.d.C_c.a().e();
         C_b.b();
      }));
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         C_b.c();
         com.duelsenjoyer.client.g.o.C_b.d();
      });
      LevelRenderEvents.BEFORE_RENDER_PASS.register((BeforeRenderPass)var0 -> {
         com.duelsenjoyer.client.g.C_u.c();
         com.duelsenjoyer.client.a.C_d.c(new com.duelsenjoyer.client.a.C_f(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false)));
      });
      LevelRenderEvents.END_MAIN.register((EndMain)var0 -> {
         try {
            com.duelsenjoyer.client.d.f.C_a.a(Minecraft.getInstance().gameRenderer.mainCamera().position());
         } catch (Throwable var2) {
            com.duelsenjoyer.client.g.C_ah.a("Ambience.renderWorld", var2);
         }
      });
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("duelsenjoyer", "hud"), (var0, var1x) -> {
         if (!Minecraft.getInstance().gui.hud.isHidden()) {
            if (!com.duelsenjoyer.client.g.o.C_b.b()) {
               com.duelsenjoyer.client.a.C_d.c(new com.duelsenjoyer.client.a.C_m(var0, var1x.getGameTimeDeltaPartialTick(false)));
            }

            com.duelsenjoyer.client.g.C_b.a(var0);
            com.duelsenjoyer.client.b.C_e.a(var0);
         }
      });
      com.duelsenjoyer.client.c.C_b.d();
      LOG.info("DuelsEnjoyer Client loaded with {} modules.", var1.b().size());

      try {
         if (Files.exists(FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("macetest.json"))) {
            Class.forName("com.duelsenjoyer.client.dev.MaceTest").getMethod("init").invoke(null);
         }
      } catch (Throwable var4) {
         LOG.warn("Auto Mace test harness not available: {}", var4.toString());
      }

      try {
         if (Files.exists(FabricLoader.getInstance().getGameDir().resolve("duelsenjoyer").resolve("mixinaudit"))) {
            Class.forName("com.duelsenjoyer.client.dev.MixinAudit").getMethod("run").invoke(null);
         }
      } catch (Throwable var3) {
         LOG.warn("Mixin audit not available: {}", var3.toString());
      }
   }
}
