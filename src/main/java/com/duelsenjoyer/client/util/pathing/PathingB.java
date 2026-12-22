package com.duelsenjoyer.client.util.pathing;

import com.duelsenjoyer.client.util.MusicPlayerUtil;
import com.duelsenjoyer.client.util.RotationUtil;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class PathingB {
   private static final Minecraft f_b = Minecraft.getInstance();
   private boolean f_c;
   private float f_d;
   private float f_e;
   private float f_f = 360.0F;
   private boolean f_g;
   private float f_h;
   private float f_i;
   private long f_j;
   private long f_k;
   private float f_l;
   private float f_m;
   private final int f_n = ThreadLocalRandom.current().nextInt(1000);
   public float f_a = 12.0F;

   public void a(float var1, float var2, float var3, boolean var4) {
      LocalPlayer var5 = f_b.player;
      if (var5 != null) {
         float var6 = Math.abs(Mth.wrapDegrees(var1 - this.f_d)) + Math.abs(var2 - this.f_e);
         if (var4 && (!this.f_c || var6 > 25.0F)) {
            float var7 = Mth.wrapDegrees(var1 - var5.getYRot());
            ThreadLocalRandom var8 = ThreadLocalRandom.current();
            if (Math.abs(var7) > 20.0F && var8.nextFloat() < 0.45F) {
               this.f_h = Math.signum(var7) * (1.5F + var8.nextFloat() * 2.5F);
               this.f_i = (var8.nextFloat() - 0.5F) * 2.0F;
            } else {
               this.f_h = 0.0F;
               this.f_i = 0.0F;
            }
         }

         if (!this.f_c) {
            this.f_j = System.nanoTime();
         }

         this.f_d = var1;
         this.f_e = Mth.clamp(var2, -90.0F, 90.0F);
         this.f_f = Math.max(10.0F, var3);
         this.f_g = var4;
         this.f_c = true;
      }
   }

   public void a() {
      this.f_c = false;
      this.f_h = 0.0F;
      this.f_i = 0.0F;
   }

   public boolean b() {
      return this.f_c;
   }

   public float c() {
      LocalPlayer var1 = f_b.player;
      return var1 == null ? 0.0F : Math.abs(Mth.wrapDegrees(this.f_d - var1.getYRot())) + Math.abs(this.f_e - var1.getXRot());
   }

   public void d() {
      this.f_k = System.nanoTime();
      this.f();
   }

   public void e() {
      if (System.nanoTime() - this.f_k > 150000000L) {
         this.f();
      }
   }

   private void f() {
      LocalPlayer var1 = f_b.player;
      long var2 = System.nanoTime();
      float var4 = Mth.clamp((float)(var2 - this.f_j) / 1.0E9F, 0.0F, 0.1F);
      this.f_j = var2;
      if (this.f_c && var1 != null && !(var4 <= 0.0F)) {
         float var5 = this.f_d + this.f_h;
         float var6 = Mth.clamp(this.f_e + this.f_i, -90.0F, 90.0F);
         float var7 = Mth.wrapDegrees(var5 - var1.getYRot());
         float var8 = var6 - var1.getXRot();
         float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
         if (this.f_g && (this.f_h != 0.0F || this.f_i != 0.0F) && var9 < 0.8F) {
            this.f_h = 0.0F;
            this.f_i = 0.0F;
         } else if (!(var9 < 0.02F)) {
            float var10 = (float)var2 / 1.0E9F;
            float var11 = this.f_f * var4;
            float var12 = this.f_a;
            if (this.f_g) {
               var11 *= 0.7F + 0.6F * (MusicPlayerUtil.a(var10 * 1.3F, 0.5F, this.f_n) * 0.5F + 0.5F);
               var12 = 7.0F + 4.0F * (MusicPlayerUtil.a(var10 * 0.7F, 2.5F, this.f_n) * 0.5F + 0.5F);
            }

            float var13 = Math.min(var9, Math.max(var9 * (1.0F - (float)Math.exp(-var12 * var4)), Math.min(var9, 25.0F * var4)));
            var13 = Math.min(var13, var11);
            float var14 = var7 / var9 * var13;
            float var15 = var8 / var9 * var13;
            if (this.f_g) {
               var14 += MusicPlayerUtil.a(var10 * 6.0F, 7.0F, this.f_n) * 0.04F;
               var15 += MusicPlayerUtil.a(var10 * 6.0F, 9.0F, this.f_n) * 0.03F;
               float var16 = RotationUtil.o();
               if (var16 > 0.0F) {
                  this.f_l += var14;
                  this.f_m += var15;
                  var14 = Math.round(this.f_l / var16) * var16;
                  var15 = Math.round(this.f_m / var16) * var16;
                  this.f_l -= var14;
                  this.f_m -= var15;
               }
            }

            float var18 = var1.getXRot();
            var1.setYRot(var1.getYRot() + var14);
            var1.setXRot(Mth.clamp(var18 + var15, -90.0F, 90.0F));
            var1.yRotO += var14;
            var1.xRotO = var1.xRotO + (var1.getXRot() - var18);
         }
      }
   }
}
