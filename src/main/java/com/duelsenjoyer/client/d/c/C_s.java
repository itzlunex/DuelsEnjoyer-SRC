package com.duelsenjoyer.client.d.c;

import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public final class C_s extends com.duelsenjoyer.client.d.C_b {
   private final com.duelsenjoyer.client.e.C_q f_m = this.f_f.a();
   private final com.duelsenjoyer.client.e.C_n f_n = this.f_m
      .a(
         new com.duelsenjoyer.client.e.C_n.I_a()
            .b("delay")
            .d("Ticks the death screen stays open before respawning (0 = instantly, 20 = 1 second). Random inside the span for each death.")
            .a(0.0, 0.0)
            .b(0.0, 100.0)
            .c(0.0, 40.0)
            .a("ticks")
            .a()
      );
   private int f_o;
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_p = this.f_m
      .a(new com.duelsenjoyer.client.e.C_c.I_a().b("death-position").d("Shows where you died in chat. Only you can see it.").a(true).a());
   private final com.duelsenjoyer.client.e.C_q f_q = this.f_f.a("Reminder");
   private final com.duelsenjoyer.client.e.C_o<Boolean> f_r = this.f_q
      .a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("way-back-reminder")
            .d("Reminds you how far away your death point is until you get back there.")
            .a(false)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Integer> f_s = this.f_q
      .a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("interval")
            .d("Seconds between reminders.")
            .a(Integer.valueOf(60))
            .a(10, 600)
            .b(15, 300)
            .a(this.f_r::get)
            .a()
      );
   private final com.duelsenjoyer.client.e.C_o<Integer> f_t = this.f_q
      .a(
         new com.duelsenjoyer.client.e.C_i.I_a()
            .b("remind-for")
            .d("Stops reminding after this many minutes.")
            .a(Integer.valueOf(5))
            .a(1, 60)
            .b(1, 30)
            .a(this.f_r::get)
            .a()
      );
   private boolean f_u;
   private int f_v;
   private int f_w;
   private BlockPos f_x;
   private ResourceKey<Level> f_y;
   private int f_z;
   private int f_A;

   public C_s() {
      super(com.duelsenjoyer.client.d.C_a.f_g, "quick-respawn", "Respawns instantly and tells you where you died.");
      this.f_j = false;
   }

   @Override
   public void g() {
      this.f_u = false;
      this.f_v = 0;
      this.f_w = 0;
      this.f_A = 0;
   }

   @Override
   public void h() {
      this.f_x = null;
      this.f_A = 0;
   }

   @com.duelsenjoyer.client.a.C_e
   private void a(com.duelsenjoyer.client.a.C_o.I_d var1) {
      LocalPlayer var2 = this.f_a.player;
      if (var2 != null && this.f_a.level != null) {
         boolean var3 = var2.isDeadOrDying() || var2.getHealth() <= 0.0F || this.f_a.gui.screen() instanceof DeathScreen;
         if (var3) {
            if (!this.f_u) {
               this.f_u = true;
               this.f_v = 0;
               this.f_o = this.f_n.e();
               this.f_x = var2.blockPosition();
               this.f_y = this.f_a.level.dimension();
               this.f_A = 0;
            }

            if (++this.f_v > this.f_o) {
               if (this.f_w > 0) {
                  this.f_w--;
               } else {
                  this.f_w = 10;
                  var2.respawn();
                  if (this.f_a.gui.screen() instanceof DeathScreen) {
                     this.f_a.gui.setScreen(null);
                  }
               }
            }
         } else {
            if (this.f_u) {
               this.f_u = false;
               this.f_w = 0;
               this.a();
            }

            this.a(var2);
         }
      }
   }

   private void a() {
      if (this.f_x != null) {
         if (this.f_p.get()) {
            MutableComponent var1 = Component.literal(com.duelsenjoyer.client.C_e.a("You died at") + " ")
               .withColor(12566463)
               .append(C_m.a(this.f_x.getX() + ", " + this.f_x.getY() + ", " + this.f_x.getZ(), 16777215))
               .append(C_m.a(" (" + a(this.f_y) + ")", -7697770));
            C_m.a(this.f_d, var1);
         }

         if (this.f_r.get()) {
            this.f_A = this.f_t.get() * 60 * 20;
            this.f_z = this.f_s.get() * 20;
         }
      }
   }

   private void a(LocalPlayer var1) {
      if (this.f_A > 0 && this.f_x != null && this.f_r.get()) {
         this.f_A--;
         boolean var2 = this.f_a.level.dimension() == this.f_y;
         double var3 = var2 ? Math.sqrt(var1.blockPosition().distSqr(this.f_x)) : -1.0;
         if (var2 && var3 < 12.0) {
            this.f_A = 0;
            C_m.a(this.f_d, C_m.a(com.duelsenjoyer.client.C_e.a("You are back at your death point."), 8191904));
            C_m.a("on", 1.2F, 0.6F);
         } else if (--this.f_z <= 0) {
            this.f_z = this.f_s.get() * 20;
            String var5 = this.f_x.getX() + ", " + this.f_x.getY() + ", " + this.f_x.getZ();
            MutableComponent var6 = var2
               ? Component.literal(com.duelsenjoyer.client.C_e.a("Death point: %d blocks away", Math.round(var3)) + " ").withColor(12566463)
               : Component.literal(com.duelsenjoyer.client.C_e.a("Death point is in the %s", a(this.f_y)) + " ").withColor(12566463);
            C_m.a(this.f_d, var6.append(C_m.a("(" + var5 + ")", -7697770)));
         }
      }
   }

   private static String a(ResourceKey<Level> var0) {
      if (var0 == Level.NETHER) {
         return com.duelsenjoyer.client.C_e.a("Nether");
      } else if (var0 == Level.END) {
         return com.duelsenjoyer.client.C_e.a("End");
      } else if (var0 == Level.OVERWORLD) {
         return com.duelsenjoyer.client.C_e.a("Overworld");
      } else {
         return var0 == null ? "?" : var0.identifier().getPath();
      }
   }
}
