package com.duelsenjoyer.client.util.pet;

public final class PetD {
   public static final int f_a = 0;
   public static final int f_b = 1;
   public static final int f_c = 2;
   public static final int f_d = 3;
   public static final int f_e = 4;
   public static final int f_f = 5;
   public static final int f_g = 6;
   public static final int f_h = 7;
   public float f_i;
   public float f_j;
   public boolean f_k = true;
   public float f_l;
   public float f_m;
   public float f_n;
   public boolean f_o;
   public boolean f_p;
   public boolean f_q = true;
   public float f_r;
   public float f_s;
   public float f_t;
   public float f_u;
   public float f_v;
   public float f_w;
   public float f_x;
   public float f_y;
   public float f_z;
   public float f_A;
   public float f_B;
   public float f_C;
   public float f_D;
   public float f_E;
   public float f_F;
   public float f_G;
   public float f_H;
   public float f_I;
   public float f_J;
   public float f_K;
   public float f_L;
   public float f_M;
   public float f_N;
   public float f_O;
   public float f_P;
   public float f_Q = 1.0F;
   public float f_R;
   public float f_S;
   public float f_T;
   public float f_U;
   public float f_V;
   public float f_W;
   public float f_X;
   public float f_Y;
   public float f_Z;
   public float f_aa = 1.0F;
   public int f_ab;
   public int f_ac;
   public float f_ad;
   public float f_ae;
   public float f_af;
   private float f_ah = 3.0F;
   private float f_ai = 2.0F;
   private float f_aj = -1.0F;
   private boolean f_ak;
   private float f_al = 3.0F;
   private int f_am = 625341585;
   public boolean f_ag;

   public PetD() {
   }

   public PetD(int var1) {
      this.f_am = var1 * -1640531535 | 1;
      this.f_ah = 2.0F + this.a() * 3.0F;
      this.f_ai = 1.0F + this.a() * 2.0F;
   }

   public float a() {
      int var1 = this.f_am;
      var1 ^= var1 << 13;
      var1 ^= var1 >>> 17;
      var1 ^= var1 << 5;
      this.f_am = var1;
      return (var1 >>> 8) / 1.6777216E7F;
   }

   public void a(float var1) {
      float var2 = Math.min(1.0F, var1 / 6.0F);
      this.f_x += 2.4F + 7.0F * var2;
      this.f_B += 4.0F + 8.0F * var2;
      this.f_L += 2.0F + 4.0F * var2;
      this.f_P += 3.0F * var2;
   }

   public void b() {
      this.f_x -= 3.2F;
      this.f_B -= 3.0F;
   }

   public void a(int var1, float var2) {
      this.f_ac = var1;
      this.f_ad = 0.0F;
      this.f_ae = var2;
      if (var1 == 3 || var1 == 5 || var1 == 7) {
         this.f_ag = true;
      }
   }

   private static float a(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 * var3));
   }

   private static float a(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   private static float b(float var0, float var1, float var2) {
      if (!(var0 <= 0.0F) && !(var0 >= var1)) {
         float var3 = Math.min(1.0F, var0 / var2);
         float var4 = Math.min(1.0F, (var1 - var0) / var2);
         float var5 = Math.min(var3, var4);
         return var5 * var5 * (3.0F - 2.0F * var5);
      } else {
         return 0.0F;
      }
   }

   public void a(PetA var1, float var2) {
      if (!(var2 <= 0.0F)) {
         var2 = Math.min(var2, 0.1F);
         this.f_r += var2;
         boolean var3 = var1.f_ao == 2 || var1.f_ao == 3;
         float var4 = a(this.f_i / 2.2F, 0.0F, 1.0F);
         this.f_u = a(this.f_u, !this.f_k && !var3 ? this.f_u * 0.6F : var4, 10.0F, var2);
         float var5 = 1.15F * var1.f_aw;
         this.f_s = this.f_s + var2 * Math.max(this.f_i, 0.0F) / var5 * 3.1415927F * var1.f_at;
         if (this.f_s > 1000.0F) {
            this.f_s -= 942.4778F;
         }

         float var6 = var1.f_au * (0.75F + 0.35F * var4 + (this.f_S > 0.5F ? -0.4F : 0.0F));
         this.f_t += var2 * var6;
         if (this.f_t > 1000.0F) {
            this.f_t -= 942.4778F;
         }

         this.f_v = a(this.f_v, !this.f_k && !var3 ? 1.0F : 0.0F, 14.0F, var2);
         float var7 = !this.f_k && !var3 ? a(-this.f_j * 0.03F, -0.16F, 0.08F) : 0.0F;
         this.f_x = this.f_x + (-170.0F * (this.f_w - var7) - 11.0F * this.f_x) * var2;
         this.f_w = this.f_w + this.f_x * var2;
         this.f_w = a(this.f_w, -0.3F, 0.38F);
         boolean var8 = this.f_o || this.f_i > 0.6F;
         if (var8) {
            this.f_af = 0.0F;
            if (this.f_ac != 0 && this.f_ac != 7) {
               this.f_ac = 0;
            }
         } else {
            this.f_af += var2;
         }

         if (this.f_ac != 0) {
            this.f_ad += var2;
            if (this.f_ac != 6 && this.f_ad >= this.f_ae) {
               this.f_ac = 0;
               this.f_ah = 1.5F + this.a() * 4.5F;
               this.f_af = Math.min(this.f_af, 40.0F);
            }
         } else if (this.f_q && !var8) {
            this.f_ah -= var2;
            if (!(this.f_af > 45.0F) || !this.f_k && !var3) {
               if (this.f_ah <= 0.0F && (this.f_k || var3)) {
                  this.b(var1);
               }
            } else {
               this.a(6, 1.0E9F);
            }
         }

         float var9 = this.f_ac == 1 && var1.f_ay ? 1.0F : 0.0F;
         float var10 = this.f_ac == 6 ? 1.0F : 0.0F;
         this.f_R = a(this.f_R, var9, 5.0F, var2);
         this.f_S = a(this.f_S, var10, var10 > 0.0F ? 1.6F : 6.0F, var2);
         this.f_T = this.f_ac == 3 ? b(this.f_ad, this.f_ae, 0.45F) : a(this.f_T, 0.0F, 8.0F, var2);
         this.f_U = this.f_ac == 2 ? b(this.f_ad, this.f_ae, 0.3F) : a(this.f_U, 0.0F, 8.0F, var2);
         this.f_V = this.f_ac == 4 ? b(this.f_ad, this.f_ae, 0.4F) : a(this.f_V, 0.0F, 8.0F, var2);
         this.f_X = this.f_ac == 7 ? b(this.f_ad, this.f_ae, 0.2F) : a(this.f_X, 0.0F, 8.0F, var2);
         if (this.f_ac == 5) {
            this.f_W = b(this.f_ad, this.f_ae, 0.25F);
            this.f_Z = a(this.f_ad / this.f_ae, 0.0F, 1.0F);
         } else {
            this.f_Z = Math.min(1.0F, this.f_Z + var2 * 2.5F);
            this.f_W = a(this.f_W, 0.0F, 8.0F, var2);
         }

         this.f_Y = a(this.f_Y, this.f_p ? 1.0F : 0.0F, 4.0F, var2);
         float var11 = 1.0F - this.f_S;
         float var12 = a(this.f_m, -1.1F, 1.1F) * var11;
         float var13 = a(this.f_n, -0.6F, 0.5F) * var11;
         this.f_y = a(this.f_y, var12, 7.0F, var2);
         this.f_z = a(this.f_z, var13, 7.0F, var2);
         if (this.f_aj >= 0.0F) {
            this.f_aj += var2;
            if (this.f_aj > 0.16F) {
               this.f_aj = -1.0F;
               if (this.f_ak) {
                  this.f_ak = false;
                  this.f_ai = 0.12F;
               } else {
                  this.f_ai = 1.8F + this.a() * 3.6F;
                  this.f_ak = this.a() < 0.22F;
               }
            }
         } else {
            this.f_ai -= var2;
            if (this.f_ai <= 0.0F) {
               this.f_aj = 0.0F;
            }
         }

         float var14 = this.f_aj >= 0.0F ? (float)Math.sin(Math.min(1.0F, this.f_aj / 0.16F) * 3.141592653589793) : 0.0F;
         float var15 = Math.max(var14, Math.max(a((this.f_S - 0.3F) * 2.0F, 0.0F, 1.0F), a((this.f_T - 0.55F) * 3.0F, 0.0F, 1.0F)));
         float var16 = this.f_Y * 0.35F * (1.0F - var4);
         this.f_Q = a(1.0F - Math.max(var15, var16), 0.0F, 1.0F);
         float var17 = -0.45F * this.f_u * var1.f_aA + 0.18F * this.f_Y - 0.25F * this.f_S;
         this.f_B = this.f_B + (-120.0F * (this.f_A - var17) - 7.5F * this.f_B) * var2;
         this.f_A = this.f_A + this.f_B * var2;
         this.f_al -= var2;
         if (this.f_al <= 0.0F) {
            this.f_al = 2.0F + this.a() * 5.0F;
            if (this.f_S < 0.5F) {
               if (this.a() < 0.5F) {
                  this.f_D += 9.0F;
               } else {
                  this.f_F += 9.0F;
               }
            }
         }

         float var18 = a(this.f_l, -6.0F, 6.0F);
         this.f_D = this.f_D + (-150.0F * (this.f_C - var18 * 0.04F) - 8.0F * this.f_D) * var2;
         this.f_C = this.f_C + this.f_D * var2;
         this.f_F = this.f_F + (-150.0F * (this.f_E - var18 * 0.04F) - 8.0F * this.f_F) * var2;
         this.f_E = this.f_E + this.f_F * var2;
         float var19 = (float)Math.sin(this.f_r * var1.f_aC * (5.0F + 9.0F * this.f_Y)) * (0.12F + 0.38F * this.f_Y) * var11;
         float var20 = -var18 * 0.09F + var19;
         this.f_H = this.f_H + (-60.0F * (this.f_G - var20) - 6.0F * this.f_H) * var2;
         this.f_G = this.f_G + this.f_H * var2;
         float var21 = 0.1F * this.f_u + 0.15F * this.f_Y - 0.35F * this.f_S - this.f_j * 0.03F;
         this.f_J = this.f_J + (-60.0F * (this.f_I - var21) - 6.0F * this.f_J) * var2;
         this.f_I = this.f_I + this.f_J * var2;
         float var22 = this.f_u * 0.8F - this.f_j * 0.04F;
         this.f_L = this.f_L + (-55.0F * (this.f_K - var22) - 5.0F * this.f_L) * var2;
         this.f_K = this.f_K + this.f_L * var2;
         float var23 = -var18 * 0.06F + (float)Math.sin(this.f_r * 1.3F) * 0.05F;
         this.f_N = this.f_N + (-55.0F * (this.f_M - var23) - 5.0F * this.f_N) * var2;
         this.f_M = this.f_M + this.f_N * var2;
         float var24 = this.f_u * 0.5F;
         this.f_P = this.f_P + (-70.0F * (this.f_O - var24) - 7.0F * this.f_P) * var2;
         this.f_O = this.f_O + this.f_P * var2;
         if (this.f_ab == 1) {
            this.f_aa = Math.max(0.0F, this.f_aa - var2 * 6.0F);
         } else if (this.f_ab == 2) {
            this.f_aa = Math.min(1.0F, this.f_aa + var2 * 4.0F);
            if (this.f_aa >= 1.0F) {
               this.f_ab = 0;
            }
         }
      }
   }

   private void b(PetA var1) {
      float var2 = this.a();
      if (var2 < 0.24F && var1.f_ay) {
         this.a(1, 4.0F + this.a() * 5.0F);
      } else if (var2 < 0.4F) {
         this.a(2, 1.6F + this.a() * 0.8F);
      } else if (var2 < 0.52F) {
         this.a(3, 1.9F);
      } else if (var2 < 0.7F) {
         this.a(4, 2.4F + this.a());
      } else if (var2 < 0.86F) {
         this.a(5, a(var1));
      } else {
         this.a(7, 1.3F);
      }
   }

   public static float a(PetA var0) {
      return switch (var0.f_ap) {
         case 0 -> 1.3F;
         default -> 1.6F;
         case 2 -> 1.8F;
         case 4 -> 3.0F;
         case 6 -> 1.6F;
         case 8 -> 2.0F;
         case 9 -> 2.2F;
         case 10 -> 2.6F;
      };
   }

   public void c() {
      this.f_ac = 0;
      this.f_R = this.f_S = this.f_T = this.f_U = this.f_V = this.f_W = this.f_X = 0.0F;
      this.f_w = this.f_x = 0.0F;
      this.f_af = 0.0F;
      this.f_aa = 1.0F;
      this.f_ab = 0;
   }
}
