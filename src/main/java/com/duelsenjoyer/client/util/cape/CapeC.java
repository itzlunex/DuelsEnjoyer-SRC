package com.duelsenjoyer.client.util.cape;

public final class CapeC {
   public static final String[] f_a = new String[]{
      "Aurora Night",
      "Synthwave",
      "Rainy Night",
      "Cozy Autumn",
      "Deep Sea",
      "Sakura",
      "Christmas",
      "Halloween",
      "New Year",
      "Summer",
      "Stardust",
      "Dreamscape",
      "Media Theme"
   };

   private CapeC() {
   }

   public static boolean a(String var0) {
      for (String var4 : f_a) {
         if (var4.equals(var0)) {
            return true;
         }
      }

      return false;
   }

   public static int a(String var0, int var1) {
      int var2 = switch (var0) {
         case "Aurora Night" -> -16049626;
         case "Synthwave" -> -14808530;
         case "Rainy Night" -> -15985630;
         case "Cozy Autumn" -> -14019060;
         case "Deep Sea" -> -16374726;
         case "Sakura" -> -13954010;
         case "Christmas" -> -15848932;
         case "Halloween" -> -14938072;
         case "New Year" -> -15723730;
         case "Summer" -> -12969430;
         case "Stardust" -> -16053218;
         case "Media Theme" -> -14806986;
         default -> -14936522;
      };
      return var1 != 0 && var1 != 15 ? CapeA.a(var2, 1.0F + 0.15F * (1.0F - var1 / 15.0F)) : CapeA.a(var2, 0.75F);
   }

   private static long a(int var0, int var1, int var2) {
      long var3 = var0 * 374761393L + var1 * 668265263L + var2 * 2147483647L;
      var3 = (var3 ^ var3 >>> 13) * 1274126177L;
      return var3 ^ var3 >>> 16;
   }

   private static float b(int var0, int var1, int var2) {
      return (float)(a(var0, var1, var2) & 65535L) / 65535.0F;
   }

   private static float a(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   public static int a(String var0, int var1, int var2) {
      float var3 = var2 / 15.0F;
      float var4 = var1 - 4.5F;
      boolean var5 = var1 == 0 || var1 == 9 || var2 == 15;
      switch (var0) {
         case "Aurora Night":
            int var31 = CapeA.a(-16512492, -15982028, var3);
            int var43 = 11 + Math.abs(var1 - 3) / 2 - (var1 >= 6 ? 1 - Math.abs(var1 - 7) / 2 : 0);
            if (var2 < var43) {
               float var56 = 5.5F + 1.6F * (float)Math.sin(var1 * 0.75F);
               float var65 = 3.0F + 1.2F * (float)Math.sin(var1 * 0.6F + 2.0F);
               float var72 = 0.75F + 0.25F * (float)Math.sin(var1 * 2.3F);
               float var77 = a(1.0F - Math.abs(var2 - var56) / 2.4F) * var72;
               float var78 = a(1.0F - Math.abs(var2 - var65) / 1.8F) * var72;
               int var79 = CapeA.a(var31, -13315175, var77 * 0.95F);
               var79 = CapeA.a(var79, -5796870, var78 * 0.85F);
               if (var77 > 0.8F) {
                  var79 = CapeA.a(var79, -3015963, (var77 - 0.8F) * 2.0F);
               }

               if (var77 + var78 < 0.1F && b(var1, var2, 9) > 0.9F) {
                  return -1379585;
               }

               return var79;
            }

            boolean var55 = var2 == var43 || var2 == var43 + 1 && b(var1, var2, 3) > 0.5F;
            return var55 ? -1641729 : CapeA.a(-15522252, -16116192, (var2 - var43) / 4.0F);
         case "Synthwave":
            if (var2 <= 9) {
               int var30 = CapeA.a(-15071696, -7724427, var2 / 9.0F);
               float var42 = var2 - 9.0F;
               if (var4 * var4 + var42 * var42 <= 17.0F) {
                  if (var2 >= 7 && var2 % 2 == 0) {
                     return CapeA.a(var30, -16777216, 0.2F);
                  }

                  return CapeA.a(-8090, -41054, a((var2 - 4.0F) / 5.0F));
               }

               return b(var1, var2, 4) > 0.93F && var2 < 5 ? -10507 : var30;
            } else if (var2 == 10) {
               return -14494738;
            } else {
               float var29 = (var2 - 10) / 5.0F;
               float var41 = Math.abs(var4);
               boolean var54 = Math.abs(var41 - (0.5F + 0.9F * var29)) < 0.5F;
               boolean var64 = Math.abs(var41 - (1.6F + 3.0F * var29)) < 0.5F;
               if (var2 != 12 && var2 != 15) {
                  return !var54 && !var64 ? -15464662 : CapeA.a(-14494738, -15464662, 0.25F);
               }

               return -757066;
            }
         case "Rainy Night":
            int var28 = CapeA.a(-16117216, -15062460, var3);
            int[] var40 = new int[]{10, 8, 8, 11, 6, 6, 9, 7, 7, 10};
            if (var2 >= var40[var1]) {
               if (var2 == var40[var1]) {
                  return -14272945;
               }

               boolean var53 = (var2 - var40[var1]) % 2 == 0 && (var1 + var2) % 2 == 0 && b(var1, var2, 2) > 0.35F && var2 < 15;
               return var53 ? -278748 : -15722458;
            } else {
               if ((var1 * 3 + var2) % 7 == 0 && b(var1, 0, 7) > 0.3F) {
                  return CapeA.a(var28, -7092739, 0.45F);
               }

               float var52 = a(1.0F - ((var1 - 6.5F) * (var1 - 6.5F) + (var2 - 2.5F) * (var2 - 2.5F)) / 7.0F);
               return CapeA.a(var28, -137590, var52 * 0.55F);
            }
         case "Cozy Autumn":
            int var27 = CapeA.a(-11918318, -14807288, var3);
            float var39 = var4;
            float var51 = var2 - 12.5F;
            if (var39 * var39 / 7.0F + var51 * var51 / 4.0F <= 1.0F) {
               if ((var2 < 12 || var2 > 13 || var1 != 3 && var1 != 6) && (var2 != 14 || var1 < 4 || var1 > 5)) {
                  return var1 != 3 && var1 != 6 ? -429290 : -2531313;
               }

               return -12969466;
            } else {
               if (var2 != 10 || var1 != 4 && var1 != 5) {
                  float var63 = b(var1, var2, 11);
                  if (var2 < 10 && var63 > 0.8F) {
                     return var63 > 0.94F ? -278748 : (var63 > 0.87F ? -2349530 : -429290);
                  }

                  return var5 ? CapeA.a(var27, 0.75F) : var27;
               }

               return -11699185;
            }
         case "Deep Sea":
            int var26 = CapeA.a(-15836546, -16576486, var3);
            if ((var1 * 2 - var2 + 20) % 7 < 2 && var2 < 11) {
               var26 = CapeA.a(var26, -9967367, 0.18F * (1.0F - var3));
            }

            int[] var38 = new int[]{0, 0, 0, 2, 3, 3, 3};
            if (var2 >= 2 && var2 <= 6 && Math.abs(var4) <= var38[var2] + 0.5F && var38[var2] > 0) {
               boolean var50 = var2 == 6 || Math.abs(var4) > var38[var2] - 0.5F || var2 == 3;
               return var50 ? -9967367 : CapeA.a(-14494738, -5901316, 0.35F);
            } else {
               if (var2 >= 7 && var2 <= 11) {
                  int[] var49 = new int[]{3, 4, 5};

                  for (int var62 = 0; var62 < 3; var62++) {
                     int var71 = var49[var62] + ((var2 + var62) % 2 == 0 ? 0 : (var62 == 1 ? 1 : 0));
                     if (var1 == var71) {
                        return CapeA.a(-9967367, var26, (var2 - 7) / 6.0F);
                     }
                  }
               }

               if (b(var1, var2, 5) > 0.93F) {
                  return -4528387;
               } else {
                  if (var2 >= 14) {
                     return b(var1, var2, 8) > 0.5F ? -16045510 : -15582385;
                  }

                  return var26;
               }
            }
         case "Sakura":
            int var25 = CapeA.a(-11919548, -15070184, var3);
            float var37 = var1 - var2 * 0.55F - 1.0F;
            boolean var48 = Math.abs(var37) < 0.7F && var2 < 12;
            boolean var61 = var2 >= 4 && var2 <= 6 && var1 >= 4 && var1 <= 6 && Math.abs(var1 - (var2 - 0.5F)) < 0.6F;
            if (!var48 && !var61) {
               float var70 = Math.abs(var37);
               float var76 = b(var1, var2, 13);
               if (var70 < 2.2F && var2 < 12 && var76 > 0.35F) {
                  return var76 > 0.8F ? -134408 : (var76 > 0.55F ? -274456 : -757066);
               }

               if (b(var1, var2, 17) > 0.9F) {
                  return -274456;
               }

               return var25;
            }

            return -12901352;
         case "Christmas":
            int var24 = CapeA.a(-16045538, -16377840, var3);
            if (var5) {
               return (var1 + var2 & 1) == 0 ? -1096636 : -460036;
            } else {
               int var36 = (var2 - 2) / 2;
               if (var2 >= 3 && var2 <= 12 && Math.abs(var4) <= var36 * 0.9F + 0.6F) {
                  float var47 = b(var1, var2, 21);
                  if (var47 > 0.8F) {
                     return var47 > 0.9F ? -208051 : -1096636;
                  }

                  return var2 % 3 == 0 ? -15293622 : -15368131;
               } else {
                  if (var2 < 13 || var2 > 14 || var1 != 4 && var1 != 5) {
                     if ((var2 != 2 || var1 != 4 && var1 != 5) && (var2 != 1 || var1 != 4 && var1 != 5)) {
                        return b(var1, var2, 23) > 0.9F ? -920071 : var24;
                     }

                     return -208051;
                  }

                  return -9749986;
               }
            }
         case "Halloween":
            int var23 = CapeA.a(-14019520, -15922926, var3);
            float var35 = var1 - 6.5F;
            float var46 = var2 - 3.0F;
            if (var35 * var35 + var46 * var46 <= 5.0F) {
               return (var35 + 1.0F) * (var35 + 1.0F) + (var46 + 0.5F) * (var46 + 0.5F) <= 2.0F ? -137590 : -68665;
            } else {
               if ((var2 != 6 || var1 != 1 && var1 != 3) && (var2 != 5 || var1 != 2) && (var2 != 9 || var1 != 6 && var1 != 8) && (var2 != 8 || var1 != 7)) {
                  float var60 = var4;
                  float var69 = var2 - 12.6F;
                  if (var60 * var60 / 8.0F + var69 * var69 / 3.6F <= 1.0F) {
                     boolean var75 = var2 == 12 && (var1 == 3 || var1 == 6) || var2 == 13 && var1 >= 3 && var1 <= 6 && (var1 & 1) == 1;
                     return var75 ? -139193 : -429290;
                  }

                  if (var2 != 10 || var1 != 4 && var1 != 5) {
                     return b(var1, var2, 29) > 0.95F ? -4160260 : var23;
                  }

                  return -11699185;
               }

               return -16120304;
            }
         case "New Year":
            int var22 = CapeA.a(-16052956, -15065008, var3);
            int var34 = var22;
            float var45 = (float)Math.hypot(var1 - 3.0F, var2 - 4.0F);
            float var59 = (float)Math.hypot(var1 - 7.0F, var2 - 9.0F);
            float var68 = (float)Math.atan2(var2 - 4.0F, var1 - 3.0F);
            float var74 = (float)Math.atan2(var2 - 9.0F, var1 - 7.0F);
            boolean var14 = var45 <= 3.2F && Math.abs(Math.sin(var68 * 4.0)) < 0.35;
            boolean var15 = var59 <= 2.6F && Math.abs(Math.sin(var74 * 4.0 + 0.7)) < 0.35;
            if (var14) {
               var34 = var45 < 1.2F ? -1045 : -340971;
            } else if (var15) {
               var34 = var59 < 1.0F ? -1 : -2037761;
            } else if (b(var1, var2, 31) > 0.92F) {
               var34 = b(var1, var2, 37) > 0.5F ? -340971 : -757066;
            }

            return var5 ? -3503612 : var34;
         case "Summer":
            if (var2 <= 9) {
               int var21 = var2 < 4 ? CapeA.a(-8639142, -28821, var2 / 4.0F) : CapeA.a(-28821, -15750, (var2 - 4) / 5.0F);
               float var33 = var2 - 9.5F;
               if (var4 * var4 + var33 * var33 <= 9.0F) {
                  return CapeA.a(-3656, -11930, a(-var33 / 3.0F));
               } else {
                  if ((var1 != 1 || var2 < 4) && (var2 != 3 || var1 > 3) && (var2 != 4 || var1 != 0 && var1 != 3)) {
                     return var21;
                  }

                  return -12969430;
               }
            } else {
               int var20 = CapeA.a(-13773633, -15770010, (var2 - 10) / 5.0F);
               if ((var1 + var2) % 4 == 0 && b(var1, var2, 41) > 0.3F) {
                  return CapeA.a(var20, -6972, 0.45F);
               }

               return var20;
            }
         case "Stardust":
            int var19 = CapeA.a(-16447985, -15921104, var3);
            float var32 = a(1.0F - ((var1 - 3.0F) * (var1 - 3.0F) * 0.3F + (var2 - 5.0F) * (var2 - 5.0F) * 0.12F));
            float var44 = a(1.0F - ((var1 - 7.0F) * (var1 - 7.0F) * 0.35F + (var2 - 10.0F) * (var2 - 10.0F) * 0.15F));
            float var58 = 0.65F + 0.35F * b(var1, var2, 43);
            int var66 = CapeA.a(var19, -5917444, var32 * 0.75F * var58);
            var66 = CapeA.a(var66, -415532, var44 * 0.75F * var58);
            float var73 = b(var1, var2, 47);
            if (var73 > 0.93F) {
               return var73 > 0.975F ? -1 : -2037761;
            }

            return var66;
         case "Media Theme":
            int var16 = CapeA.a(-14019504, -15792096, var3);
            var16 = CapeA.a(var16, -5214977, a(1.0F - Math.abs(var2 - 3.0F - 1.4F * (float)Math.sin(var1 * 0.6F)) / 1.8F) * 0.7F);
            var16 = CapeA.a(var16, -36952, a(1.0F - Math.abs(var2 - 12.0F - 1.2F * (float)Math.sin(var1 * 0.7F + 1.0F)) / 1.8F) * 0.6F);
            if (var1 >= 3 && var1 <= 6 && Math.abs(var2 - 7.5F) <= (7 - var1) * 0.8F + 0.1F) {
               return CapeA.a(-5712, -16051, (var1 - 3) / 3.0F);
            } else {
               if (var2 != 15 && var2 != 0) {
                  return b(var1, var2, 59) > 0.94F ? -5960 : var16;
               }

               return var1 % 2 == 0 ? -11654 : -2056136;
            }
         default:
            int var8 = CapeA.a(-14936512, -15856865, var3);
            float var9 = 3.5F + 1.3F * (float)Math.sin(var1 * 0.7F);
            float var10 = 6.5F + 1.0F * (float)Math.sin(var1 * 0.55F + 1.5F);
            int var11 = CapeA.a(var8, -10556716, a(1.0F - Math.abs(var2 - var9) / 1.8F) * 0.8F);
            var11 = CapeA.a(var11, -1004548, a(1.0F - Math.abs(var2 - var10) / 1.8F) * 0.75F);
            float var12 = (var1 - 2.5F) * (var1 - 2.5F) + (var2 - 11.0F) * (var2 - 11.0F);
            float var13 = (var1 - 7.0F) * (var1 - 7.0F) + (var2 - 13.0F) * (var2 - 13.0F);
            if (var12 <= 2.5F) {
               return var12 <= 0.8F ? -133889 : -1004548;
            } else if (var13 <= 1.5F) {
               return var13 <= 0.5F ? -1245441 : -10556716;
            } else {
               return b(var1, var2, 53) > 0.94F ? -1 : var11;
            }
      }
   }
}
