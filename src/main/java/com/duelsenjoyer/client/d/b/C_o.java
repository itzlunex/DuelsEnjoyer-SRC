package com.duelsenjoyer.client.d.b;

public final class C_o extends com.duelsenjoyer.client.d.C_b {
   private com.duelsenjoyer.client.e.C_o<Boolean> f_m;

   public C_o() {
      super(
         com.duelsenjoyer.client.d.C_a.f_a,
         "pack-creator",
         "Pack Creator",
         "Create custom resource packs in the client: paint any block/item texture, add animations, change the item GUI scale, then export, apply (client-only) or publish the pack."
      );
      this.f_j = false;
      this.f_k = true;
      com.duelsenjoyer.client.g.g.C_e.f_a.f_b.f_Q = (var0, var1x) -> com.duelsenjoyer.client.g.l.C_a.a(var0.f_b, var0.f_a, var1x);
      com.duelsenjoyer.client.e.C_q var1 = this.f_f.a();
      this.f_m = var1.a(
         new com.duelsenjoyer.client.e.C_c.I_a()
            .b("open-editor")
            .c("Open Pack Creator")
            .d("Opens the resource-pack editor: searchable block/item picker, pixel paint, animations, GUI scale, export / apply / publish.")
            .a(false)
            .a(var1x -> {
               if (var1x) {
                  this.f_a.execute(() -> {
                     this.f_m.e(false);
                     com.duelsenjoyer.client.b.C_m.l();
                  });
               }
            })
            .a()
      );
   }

   @Override
   public void g() {
      this.f_a.execute(() -> com.duelsenjoyer.client.b.C_m.l());
      this.j();
   }
}
