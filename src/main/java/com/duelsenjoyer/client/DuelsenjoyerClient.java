package com.duelsenjoyer.client;

import com.duelsenjoyer.client.module.combat.LegitStunslam;
import com.duelsenjoyer.client.module.combat.NoHitDelay;
import com.duelsenjoyer.client.module.combat.OffhandUse;
import com.duelsenjoyer.client.module.combat.PearlCatch;
import com.duelsenjoyer.client.module.combat.ShieldBreaker;
import com.duelsenjoyer.client.module.combat.SilentAim;
import com.duelsenjoyer.client.module.combat.SpearAntiMace;
import com.duelsenjoyer.client.module.combat.SpearDoubleTap;
import com.duelsenjoyer.client.module.combat.SpearSwap;
import com.duelsenjoyer.client.module.combat.TridentWindcharge;
import com.duelsenjoyer.client.module.combat.TriggerBot;
import com.duelsenjoyer.client.module.combat.WallHits;
import com.duelsenjoyer.client.module.combat.WaterDrainer;
import com.duelsenjoyer.client.module.combat.WebHit;
import com.duelsenjoyer.client.module.combat.WebReplace;
import com.duelsenjoyer.client.module.combat.WindChargeAura;
import com.duelsenjoyer.client.module.combat.WindchargeTriggerbot;
import com.duelsenjoyer.client.module.combat.CombatTargetHelper;
import com.duelsenjoyer.client.module.combat.ExtendedReach;
import com.duelsenjoyer.client.module.combat.GuiDoubleHand;
import com.duelsenjoyer.client.module.combat.Hitboxes;
import com.duelsenjoyer.client.module.combat.HoverTotem;
import com.duelsenjoyer.client.module.combat.InstantShield;
import com.duelsenjoyer.client.module.combat.KeyPearl;
import com.duelsenjoyer.client.module.combat.KillAura;
import com.duelsenjoyer.client.module.combat.KnockbackTriggerbot;
import com.duelsenjoyer.client.module.utility.AutoMineout;
import com.duelsenjoyer.client.module.utility.AutoRtp;
import com.duelsenjoyer.client.module.utility.DuelsGui;
import com.duelsenjoyer.client.module.utility.FastCraft;
import com.duelsenjoyer.client.module.utility.HoleEsp;
import com.duelsenjoyer.client.module.utility.OrderDropper;
import com.duelsenjoyer.client.module.utility.OrderFiller;
import com.duelsenjoyer.client.module.utility.PlayerBypass;
import com.duelsenjoyer.client.module.utility.RtpqueueSearcher;
import com.duelsenjoyer.client.module.utility.PackCreator;
import com.duelsenjoyer.client.module.utility.SellMacro;
import com.duelsenjoyer.client.module.utility.StreamProof;
import com.duelsenjoyer.client.module.utility.Tabout;
import com.duelsenjoyer.client.module.render.PlayerEsp;
import com.duelsenjoyer.client.module.render.StreamerMode;
import com.duelsenjoyer.client.module.render.Threads;
import com.duelsenjoyer.client.module.render.XRay;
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
      com.duelsenjoyer.client.module.ModuleManager var1 = com.duelsenjoyer.client.module.ModuleManager.a();
      var1.a(new RtpqueueSearcher());
      var1.a(new OrderFiller());
      var1.a(new OrderDropper());
      var1.a(new SellMacro());
      var1.a(new com.duelsenjoyer.client.module.utility.ArmorStandCheat());
      var1.a(new com.duelsenjoyer.client.module.utility.AutoMace());
      var1.a(new com.duelsenjoyer.client.module.utility.AncientDebrisFarmer());
      var1.a(new AutoMineout());
      var1.a(new DuelsGui());
      var1.a(new com.duelsenjoyer.client.module.utility.Accounts());
      var1.a(new StreamProof());
      var1.a(new Tabout());
      var1.a(new FastCraft());
      var1.a(new com.duelsenjoyer.client.module.utility.AntiArmorstand());
      var1.a(new HoleEsp());
      var1.a(new PlayerBypass());
      var1.a(new AutoRtp());
      var1.a(new PackCreator());
      var1.a(new com.duelsenjoyer.client.module.theme.Theme());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoTotem());
      var1.a(new com.duelsenjoyer.client.module.movement.Velocity());
      var1.a(new com.duelsenjoyer.client.module.player.AutoArmor());
      var1.a(new com.duelsenjoyer.client.module.player.ChestStealer());
      var1.a(new KillAura());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoSlowfall());
      var1.a(new TridentWindcharge());
      var1.a(new TriggerBot());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoShoot());
      var1.a(new KnockbackTriggerbot());
      var1.a(new LegitStunslam());
      var1.a(new KeyPearl());
      var1.a(new Hitboxes());
      var1.a(new SilentAim());
      var1.a(new com.duelsenjoyer.client.module.combat.CrystalOptimizer());
      var1.a(new NoHitDelay());
      var1.a(new WindChargeAura());
      var1.a(new WindchargeTriggerbot());
      var1.a(new PearlCatch());
      var1.a(new com.duelsenjoyer.client.module.combat.DiagonalPearlCatch());
      var1.a(new ShieldBreaker());
      var1.a(new WallHits());
      var1.a(new WebHit());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoLever());
      var1.a(new WaterDrainer());
      var1.a(new com.duelsenjoyer.client.module.combat.BedRestock());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoTrap());
      var1.a(new com.duelsenjoyer.client.module.combat.AnchorHelper());
      var1.a(new CombatTargetHelper());
      var1.a(new WebReplace());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoDoubleHand());
      var1.a(new GuiDoubleHand());
      var1.a(new HoverTotem());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoInventoryTotem());
      var1.a(new com.duelsenjoyer.client.module.combat.AntiMace());
      var1.a(new InstantShield());
      var1.a(new OffhandUse());
      var1.a(new com.duelsenjoyer.client.module.combat.AnchorMacro());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoCrystal());
      var1.a(new com.duelsenjoyer.client.module.combat.AutoClicker());
      var1.a(new SpearSwap());
      var1.a(new SpearDoubleTap());
      var1.a(new SpearAntiMace());
      var1.a(new ExtendedReach());
      var1.a(new com.duelsenjoyer.client.module.player.FastUse());
      var1.a(new com.duelsenjoyer.client.module.player.NoEntityInteract());
      var1.a(new com.duelsenjoyer.client.module.player.FastBreak());
      var1.a(new com.duelsenjoyer.client.module.player.AutoTool());
      var1.a(new com.duelsenjoyer.client.module.player.AutoMine());
      var1.a(new com.duelsenjoyer.client.module.player.AutoEat());
      var1.a(new com.duelsenjoyer.client.module.player.AutoReplenish());
      var1.a(new com.duelsenjoyer.client.module.player.InventoryCleaner());
      var1.a(new com.duelsenjoyer.client.module.player.GhostHand());
      var1.a(new com.duelsenjoyer.client.module.player.PortalGui());
      var1.a(new com.duelsenjoyer.client.module.player.NoRotate());
      var1.a(new com.duelsenjoyer.client.module.player.ItemLock());
      var1.a(new com.duelsenjoyer.client.module.player.InventoryPreset());
      var1.a(new com.duelsenjoyer.client.module.movement.Sneak());
      var1.a(new com.duelsenjoyer.client.module.movement.JumpDelay());
      var1.a(new com.duelsenjoyer.client.module.movement.AutoJump());
      var1.a(new com.duelsenjoyer.client.module.movement.Sprint());
      var1.a(new com.duelsenjoyer.client.module.movement.InventoryMove());
      var1.a(new com.duelsenjoyer.client.module.movement.SafeWalk());
      var1.a(new com.duelsenjoyer.client.module.movement.AntiVoid());
      var1.a(new com.duelsenjoyer.client.module.movement.RubberBand());
      var1.a(new com.duelsenjoyer.client.module.movement.AutoWalk());
      var1.a(new com.duelsenjoyer.client.module.movement.NoPush());
      var1.a(new com.duelsenjoyer.client.module.render.MitteDuels());
      var1.a(new com.duelsenjoyer.client.module.render.HudModule());
      var1.a(new com.duelsenjoyer.client.module.render.Fullbright());
      var1.a(new com.duelsenjoyer.client.module.render.Optimization());
      var1.a(new com.duelsenjoyer.client.module.render.SkyPainter());
      var1.a(new com.duelsenjoyer.client.module.render.Spotify());
      var1.a(new com.duelsenjoyer.client.module.render.Freelook());
      var1.a(new com.duelsenjoyer.client.module.render.BetterF5());
      var1.a(new com.duelsenjoyer.client.module.render.NoOverlay());
      var1.a(new com.duelsenjoyer.client.module.render.ClearWater());
      var1.a(new com.duelsenjoyer.client.module.render.Freecam());
      var1.a(new com.duelsenjoyer.client.module.render.SmoothZoom());
      var1.a(new com.duelsenjoyer.client.module.render.PlayerTags());
      var1.a(new PlayerEsp());
      var1.a(new Threads());
      var1.a(new com.duelsenjoyer.client.module.render.CompassArrows());
      var1.a(new com.duelsenjoyer.client.module.render.OreRadar());
      var1.a(new com.duelsenjoyer.client.module.render.SoundEsp());
      var1.a(new com.duelsenjoyer.client.module.render.StorageEsp());
      var1.a(new com.duelsenjoyer.client.module.render.SpawnerEsp());
      var1.a(new com.duelsenjoyer.client.module.render.BlockEsp());
      var1.a(new com.duelsenjoyer.client.module.render.LootEsp());
      var1.a(new com.duelsenjoyer.client.module.render.MobEsp());
      var1.a(new com.duelsenjoyer.client.module.render.SafeSpots());
      var1.a(new com.duelsenjoyer.client.module.render.FlightPathPredict());
      var1.a(new com.duelsenjoyer.client.module.render.GhostTrail());
      var1.a(new com.duelsenjoyer.client.module.render.LogoutSpots());
      var1.a(new com.duelsenjoyer.client.module.render.DamagePops());
      var1.a(new com.duelsenjoyer.client.module.render.KillEffects());
      var1.a(new com.duelsenjoyer.client.module.render.Pets());
      var1.a(new com.duelsenjoyer.client.module.render.CapeDesigner());
      var1.a(new com.duelsenjoyer.client.module.render.SkinProtect());
      var1.a(new com.duelsenjoyer.client.module.render.Cosmetics());
      var1.a(new com.duelsenjoyer.client.module.render.Crosshair());
      var1.a(new com.duelsenjoyer.client.module.render.HandAnimations());
      var1.a(new com.duelsenjoyer.client.module.render.ShaderHands());
      var1.a(new com.duelsenjoyer.client.module.render.InventoryHud());
      var1.a(new com.duelsenjoyer.client.module.render.InventorySummary());
      var1.a(new XRay());
      var1.a(new com.duelsenjoyer.client.module.render.Ambience());
      var1.a(new com.duelsenjoyer.client.module.render.StaticFov());
      var1.a(new com.duelsenjoyer.client.module.render.EffectEsp());
      var1.a(new StreamerMode());
      var1.a(new com.duelsenjoyer.client.module.render.NickHider());
      var1.a(new com.duelsenjoyer.client.module.social.Rejoin());
      var1.a(new com.duelsenjoyer.client.module.social.QuickRespawn());
      var1.a(new com.duelsenjoyer.client.module.social.NoLoadingScreen());
      var1.a(new com.duelsenjoyer.client.module.social.PlayerAlert());
      var1.a(new com.duelsenjoyer.client.module.social.PopCounter());
      var1.a(new com.duelsenjoyer.client.module.social.PanicLog());
      var1.a(new com.duelsenjoyer.client.module.social.AntiAfk());
      var1.a(new com.duelsenjoyer.client.module.social.ChatPlus());
      var1.a(new com.duelsenjoyer.client.module.social.AutoMessage());
      var1.a(new com.duelsenjoyer.client.module.social.ChatMacros());
      var1.a(new com.duelsenjoyer.client.module.social.HitSounds());
      var1.a(new com.duelsenjoyer.client.module.social.LagAlert());
      var1.a(new com.duelsenjoyer.client.module.social.SessionStats());
      var1.a(new com.duelsenjoyer.client.module.social.ChatNotifications());
      var1.a(new com.duelsenjoyer.client.module.social.Discord());
      var1.a(new com.duelsenjoyer.client.module.social.Badges());
      var1.a(new com.duelsenjoyer.client.module.social.Proxy());
      var1.a(new com.duelsenjoyer.client.module.social.Ip());
      var1.a(new com.duelsenjoyer.client.module.social.TwitchNotifications());
      var1.a(new com.duelsenjoyer.client.module.social.Macro());
      com.duelsenjoyer.client.util.RotationUtil.a();
      com.duelsenjoyer.client.util.TimerUtil.a();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> com.duelsenjoyer.client.util.BadgeManager.f());
      com.duelsenjoyer.client.util.InventoryUtil.a();
      ConfigManager.a();
      com.duelsenjoyer.client.module.ModuleManager.a().a(com.duelsenjoyer.client.module.theme.Theme.class).a();
      com.duelsenjoyer.client.module.ModuleManager.a().a();
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)var0 -> {
         com.duelsenjoyer.client.util.RotationUtil.i();
         com.duelsenjoyer.client.event.EventBus.post(com.duelsenjoyer.client.event.TickEvent.Pre.INSTANCE);
         com.duelsenjoyer.client.util.InventoryUtil.g();
         com.duelsenjoyer.client.event.EventBus.post(com.duelsenjoyer.client.event.TickEvent.PreInventory.INSTANCE);
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         if (!ready) {
            ready = true;
            com.duelsenjoyer.client.module.ModuleManager.a().f();
            var0.getWindow().setTitle("DuelsEnjoyer Client v26.3");
         }

         com.duelsenjoyer.client.event.EventBus.post(com.duelsenjoyer.client.event.TickEvent.Post.INSTANCE);
         if (++autosaveTicks >= 1200) {
            autosaveTicks = 0;
            ConfigManager.b();
         }
      });
      ClientPlayConnectionEvents.JOIN.register((Join)(var0, var1x, var2) -> var2.execute(() -> com.duelsenjoyer.client.module.ModuleManager.a().d()));
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1x) -> var1x.execute(() -> {
         com.duelsenjoyer.client.module.ModuleManager.a().e();
         ConfigManager.b();
      }));
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         ConfigManager.c();
         com.duelsenjoyer.client.util.streamproof.StreamProofB.d();
      });
      LevelRenderEvents.BEFORE_RENDER_PASS.register((BeforeRenderPass)var0 -> {
         com.duelsenjoyer.client.util.ImmediateRenderUtil.c();
         com.duelsenjoyer.client.event.EventBus.post(new com.duelsenjoyer.client.event.RenderPassEvent(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false)));
      });
      LevelRenderEvents.END_MAIN.register((EndMain)var0 -> {
         try {
            com.duelsenjoyer.client.module.render.Ambience.a(Minecraft.getInstance().gameRenderer.mainCamera().position());
         } catch (Throwable var2) {
            com.duelsenjoyer.client.util.ErrorLogUtil.a("Ambience.renderWorld", var2);
         }
      });
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("duelsenjoyer", "hud"), (var0, var1x) -> {
         if (!Minecraft.getInstance().gui.hud.isHidden()) {
            if (!com.duelsenjoyer.client.util.streamproof.StreamProofB.b()) {
               com.duelsenjoyer.client.event.EventBus.post(new com.duelsenjoyer.client.event.RenderHudEvent(var0, var1x.getGameTimeDeltaPartialTick(false)));
            }

            com.duelsenjoyer.client.util.HudToast.a(var0);
            com.duelsenjoyer.client.gui.ClickGuiScreen.a(var0);
         }
      });
      com.duelsenjoyer.client.license.LicenseManager.d();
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
