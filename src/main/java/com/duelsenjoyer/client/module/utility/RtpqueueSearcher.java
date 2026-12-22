package com.duelsenjoyer.client.module.utility;

import com.duelsenjoyer.client.setting.StringSetting;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;

public final class RtpqueueSearcher extends com.duelsenjoyer.client.module.Module {
   private final com.duelsenjoyer.client.setting.SettingGroup f_m = this.f_f.a();
   private final com.duelsenjoyer.client.setting.SettingGroup f_n = this.f_f.a("Commands");
   private final com.duelsenjoyer.client.setting.SettingGroup f_o = this.f_f.a("Webhook");
   private final com.duelsenjoyer.client.setting.Setting<List<Item>> f_p = this.f_m
      .a(new com.duelsenjoyer.client.setting.ItemListSetting.I_a().b("wanted-items").d("Stops when the opponent has at least one of these items.").b());
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_q = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("check-shulkers").d("Also looks inside shulker boxes in the opponent's inventory.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<Item> f_r = this.f_m
      .a(new com.duelsenjoyer.client.setting.ItemSetting.I_a().b("queue-click-item").d("Item clicked in the queue menu (the first one found).").a(Items.PAPER).a());
   private final com.duelsenjoyer.client.setting.Setting<String> f_s = this.f_m
      .a(new StringSetting.I_a().b("queue-click-name").d("Only click a queue item whose name contains this text (e.g. Normal World). Empty = first one.").a("").c());
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_t = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("queue-timeout")
            .d("Seconds to wait for an opponent before queueing again. 0 waits forever.")
            .a(Integer.valueOf(120))
            .a(0)
            .b(0, 600)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_u = this.f_m
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("invsee-delay")
            .d("Ticks to wait after the opponent was found before running /invsee (20 ticks = 1 second). The server teleports after 3 seconds, so keep it low.")
            .a(Integer.valueOf(2))
            .a(0)
            .b(0, 100)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_v = this.f_m
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("sound").d("Plays a sound when a matching opponent is found.").a(true).a());
   private final com.duelsenjoyer.client.setting.Setting<String> f_w = this.f_n
      .a(new StringSetting.I_a().b("queue-command").d("Command used to join the queue (without /).").a("rtpqueue").c());
   private final com.duelsenjoyer.client.setting.Setting<String> f_x = this.f_n
      .a(new StringSetting.I_a().b("invsee-command").d("Command used to view the opponent's inventory. {name} is replaced with the opponent.").a("invsee {name}").c());
   private final com.duelsenjoyer.client.setting.Setting<String> f_y = this.f_n
      .a(
         new StringSetting.I_a()
            .b("cancel-command")
            .d("Sent right after an opponent without the wanted item, to cancel the match before queueing again. Empty = none.")
            .a("rtpqueue")
            .c()
      );
   private final com.duelsenjoyer.client.setting.Setting<String> f_z = this.f_n
      .a(
         new StringSetting.I_a()
            .b("opponent-regex")
            .d("Chat pattern announcing the opponent. Group 1 must be the player name.")
            .a("(?i)opponent found:?\\s*([A-Za-z0-9_]{3,16})")
            .c()
      );
   private final com.duelsenjoyer.client.setting.Setting<Integer> f_A = this.f_n
      .a(
         new com.duelsenjoyer.client.setting.IntSetting.I_a()
            .b("command-delay")
            .d("Minimum ticks between commands (20 ticks = 1 second). Too low gets you kicked for spamming.")
            .a(Integer.valueOf(30))
            .a(20)
            .b(20, 100)
            .a()
      );
   private final com.duelsenjoyer.client.setting.Setting<Boolean> f_B = this.f_o
      .a(new com.duelsenjoyer.client.setting.BoolSetting.I_a().b("webhook-enabled").d("Sends a Discord message when a matching opponent is found.").a(false).a());
   private final com.duelsenjoyer.client.setting.Setting<String> f_C;
   private final com.duelsenjoyer.client.setting.Setting<String> f_D;
   private final HttpClient f_E;
   private Pattern f_F;
   private RtpqueueSearcher.I_a f_G;
   private String f_H;
   private int f_I;
   private int f_J;
   private int f_K;
   private int f_L;
   private boolean f_M;
   private int f_N;

   public RtpqueueSearcher() {
      super(com.duelsenjoyer.client.module.Category.f_a, "rtpqueue-searcher", "RTPQueue Searcher", "Queues /rtpqueue until an opponent carries one of the wanted items.");
      com.duelsenjoyer.client.setting.SettingGroup var1 = this.f_o;
      StringSetting.I_a var2 = new StringSetting.I_a().b("webhook-url").d("Discord webhook URL.").a("");
      com.duelsenjoyer.client.setting.Setting var3 = this.f_B;
      this.f_C = var1.a(var2.a(() -> this.f_B.get()).a().c());
      var1 = this.f_o;
      var2 = new StringSetting.I_a().b("discord-id").d("Discord user ID to mention. Empty = no ping.").a("");
      var3 = this.f_B;
      this.f_D = var1.a(var2.a(() -> this.f_B.get()).c());
      this.f_E = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
      this.f_G = RtpqueueSearcher.I_a.Queue;
      this.f_H = "";
      this.f_K = -1;
   }

   @Override
   public void g() {
      if (this.f_a.player == null) {
         this.c("Join a server first.");
         this.j();
      } else if (this.f_p.get().isEmpty()) {
         this.c("Select at least one wanted item.");
         this.j();
      } else {
         try {
            this.f_F = Pattern.compile(this.f_z.get());
         } catch (PatternSyntaxException var2) {
            this.c("Invalid opponent-regex: %s", var2.getDescription());
            this.j();
            return;
         }

         this.f_H = "";
         this.f_J = 0;
         this.f_M = false;
         this.a(RtpqueueSearcher.I_a.Queue);
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.TickEvent.I_c var1) {
      if (this.f_a.player != null && this.f_a.getConnection() != null) {
         if (this.f_J > 0) {
            this.f_J--;
         }

         this.f_I++;
         switch (this.f_G) {
            case Queue:
               if (this.c()) {
                  this.b();
               }

               String var2 = this.f_y.get().trim();
               if (!var2.isEmpty() && this.f_M) {
                  this.b();
                  this.a(var2);
                  this.f_M = false;
                  return;
               }

               if (this.f_J > 0) {
                  return;
               }

               this.b();
               this.f_H = "";
               this.a(this.f_w.get());
               this.f_M = true;
               this.a(RtpqueueSearcher.I_a.WaitQueueMenu);
               break;
            case WaitQueueMenu:
               AbstractContainerMenu var3 = this.a();
               if (var3 != null) {
                  int var6 = this.a(var3, this.f_r.get());
                  if (var6 >= 0) {
                     this.f_a.gameMode.handleContainerInput(var3.containerId, var6, 0, ContainerInput.PICKUP, this.f_a.player);
                     this.a(RtpqueueSearcher.I_a.WaitOpponent);
                     return;
                  }
               }

               if (this.f_I >= 60) {
                  this.a(RtpqueueSearcher.I_a.WaitOpponent);
               }
               break;
            case WaitOpponent:
               int var4 = this.f_t.get();
               if (var4 > 0 && this.f_I >= var4 * 20) {
                  this.a("No opponent after %d seconds, queueing again.", var4);
                  this.a(RtpqueueSearcher.I_a.Queue);
               }
               break;
            case Invsee:
               if (this.f_I < this.f_u.get()) {
                  return;
               }

               this.b();
               this.a(this.f_x.get().replace("{name}", this.f_H));
               this.f_K = -1;
               this.f_L = 0;
               this.a(RtpqueueSearcher.I_a.WaitInvsee);
               break;
            case WaitInvsee:
               AbstractContainerMenu var5 = this.a();
               this.f_L = var5 == null ? 0 : this.f_L + 1;
               if (var5 != null && (var5.containerId == this.f_K || this.f_L >= 6)) {
                  this.a(var5);
                  return;
               }

               if (this.f_I >= 40) {
                  this.b("Could not open the inventory of %s, queueing again.", this.f_H);
                  this.a(RtpqueueSearcher.I_a.Queue);
               }
               break;
            case Closing:
               if (this.c()) {
                  this.b();
                  this.f_N = 0;
               } else {
                  this.f_N++;
               }

               if (this.f_N >= 5 || this.f_I >= 60) {
                  this.a(RtpqueueSearcher.I_a.Done);
                  this.j();
               }
            case Done:
         }
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.ContainerContentEvent var1) {
      if (this.f_G == RtpqueueSearcher.I_a.WaitInvsee) {
         this.f_K = var1.f_a.containerId();
      }
   }

   @com.duelsenjoyer.client.event.EventHandler
   private void a(com.duelsenjoyer.client.event.ActionEvent var1) {
      if (this.f_G == RtpqueueSearcher.I_a.WaitOpponent || this.f_G == RtpqueueSearcher.I_a.WaitQueueMenu) {
         String var2 = var1.c().getString();
         if (!var2.contains("[" + this.f_d + "]")) {
            Matcher var3 = this.f_F.matcher(var2);
            if (var3.find() && var3.groupCount() >= 1) {
               String var4 = var3.group(1);
               if (this.f_a.player != null && var4.equalsIgnoreCase(this.f_a.player.getName().getString())) {
                  return;
               }

               this.f_H = var4;
               this.a(RtpqueueSearcher.I_a.Invsee);
               this.a("Checking inventory of %s.", var4);
            }
         }
      }
   }

   private void a(AbstractContainerMenu var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      int var3 = this.b(var1);

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getItem();
         if (!var5.isEmpty()) {
            for (Item var7 : this.f_p.get()) {
               if (var5.is(var7)) {
                  int var8 = var5.getCount();
                  var2.add(var8 + "x " + var5.getHoverName().getString());
               } else if (this.f_q.get() && this.a(var5, var7) > 0) {
                  int var10 = this.a(var5, var7);
                  var2.add(var10 + "x " + this.a(var7) + " (in " + var5.getHoverName().getString() + ")");
               }
            }
         }
      }

      if (var2.isEmpty()) {
         this.a("%s does not have a wanted item, cancelling and queueing again.", this.f_H);
         this.b();
         this.a(RtpqueueSearcher.I_a.Queue);
      } else {
         String var9 = String.join(", ", var2);
         this.a("Found %s with: %s", this.f_H, var9);
         if (this.f_v.get() && this.f_a.level != null) {
            this.f_a.level.playSound(this.f_a.player, this.f_a.player.blockPosition(), SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 1.0F, 1.0F);
         }

         this.a(this.f_H, var9);
         this.b();
         this.a(RtpqueueSearcher.I_a.Closing);
      }
   }

   private AbstractContainerMenu a() {
      AbstractContainerMenu var1 = this.f_a.player.containerMenu;
      return var1 == this.f_a.player.inventoryMenu ? null : var1;
   }

   private int b(AbstractContainerMenu var1) {
      int var2;
      if (var1 instanceof ChestMenu var3) {
         var2 = Math.min(var3.getRowCount() * 9, var1.slots.size());
      } else {
         var2 = Math.max(0, var1.slots.size() - 36);
      }

      return var2;
   }

   private int a(AbstractContainerMenu var1, Item var2) {
      int var3 = this.b(var1);
      String var4 = this.f_s.get().trim().toLowerCase(Locale.ROOT);

      for (int var5 = 0; var5 < var3; var5++) {
         ItemStack var6 = var1.getSlot(var5).getItem();
         if (var6.is(var2) && (var4.isEmpty() || this.a(var6).contains(var4))) {
            return var5;
         }
      }

      return -1;
   }

   private String a(ItemStack var1) {
      StringBuilder var2 = new StringBuilder(var1.getHoverName().getString());

      for (Component var4 : var1.getTooltipLines(TooltipContext.of(this.f_a.level), this.f_a.player, TooltipFlag.NORMAL)) {
         var2.append('\n').append(var4.getString());
      }

      return var2.toString().toLowerCase(Locale.ROOT);
   }

   private int a(ItemStack var1, Item var2) {
      if (var1.getItem() instanceof BlockItem var4 && var4.getBlock() instanceof ShulkerBoxBlock) {
         ItemContainerContents var5 = (ItemContainerContents)var1.get(DataComponents.CONTAINER);
         if (var5 == null) {
            return 0;
         }

         int var6 = 0;

         for (ItemStack var8 : (Iterable<ItemStack>)var5.nonEmptyItemCopyStream()::iterator) {
            if (var8.is(var2)) {
               var6 += var8.getCount();
            }
         }

         return var6;
      } else {
         return 0;
      }
   }

   private String a(Item var1) {
      return BuiltInRegistries.ITEM.getKey(var1).getPath().replace('_', ' ');
   }

   private void a(String var1) {
      String var2 = var1.trim();
      if (var2.startsWith("/")) {
         var2 = var2.substring(1);
      }

      this.f_a.getConnection().sendCommand(var2);
      this.f_J = this.f_A.get();
   }

   private void b() {
      if (this.f_a.gui.screen() instanceof AbstractContainerScreen) {
         this.f_a.gui.screen().onClose();
      } else if (this.f_a.player != null && this.f_a.player.containerMenu != this.f_a.player.inventoryMenu) {
         this.f_a.player.closeContainer();
      }
   }

   private boolean c() {
      return this.f_a.gui.screen() instanceof AbstractContainerScreen || this.a() != null;
   }

   private void a(RtpqueueSearcher.I_a var1) {
      this.f_G = var1;
      this.f_I = 0;
   }

   private void a(String var1, String var2) {
      if (this.f_B.get() && !this.f_C.get().isBlank()) {
         String var3 = this.f_D.get().trim();
         String var4 = var3.isEmpty() ? "" : "<@" + var3 + ">";
         String var5 = "\ud83c\udfaf Opponent: " + var1 + "\n\ud83c\udf92 Items: " + var2;
         String var6 = String.format(
            Locale.ROOT,
            "{\"content\":\"%s\",\"embeds\":[{\"title\":\"%s\",\"description\":\"%s\",\"color\":%d,\"timestamp\":\"%s\"}]}",
            this.b(var4),
            "RTP Hunter - Target found",
            this.b(var5),
            5763719,
            Instant.now()
         );

         try {
            HttpRequest var7 = HttpRequest.newBuilder()
               .uri(URI.create(this.f_C.get()))
               .timeout(Duration.ofSeconds(10L))
               .header("Content-Type", "application/json")
               .POST(BodyPublishers.ofString(var6, StandardCharsets.UTF_8))
               .build();
            this.f_E.sendAsync(var7, BodyHandlers.discarding());
         } catch (IllegalArgumentException var8) {
            this.c("Invalid webhook URL.");
         }
      }
   }

   private String b(String var1) {
      return var1.replace("\\", "\\\\").replace("\"", "\\\"").replace("\r", "\\r").replace("\n", "\\n");
   }

   private enum I_a {
      Queue,
      WaitQueueMenu,
      WaitOpponent,
      Invsee,
      WaitInvsee,
      Closing,
      Done;

      private static RtpqueueSearcher.I_a[] $values() {
         return new RtpqueueSearcher.I_a[]{Queue, WaitQueueMenu, WaitOpponent, Invsee, WaitInvsee, Closing, Done};
      }
   }
}
