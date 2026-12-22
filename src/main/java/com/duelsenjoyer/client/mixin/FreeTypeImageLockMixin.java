package com.duelsenjoyer.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.gui.font.providers.FreeTypeUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(NativeImage.class)
public abstract class FreeTypeImageLockMixin {
   @WrapMethod(method = "copyFromFont")
   private boolean duelsenjoyer$lockedCopy(FT_Face var1, int var2, Operation<Boolean> var3) {
      synchronized (FreeTypeUtil.LIBRARY_LOCK) {
         return (Boolean)var3.call(new Object[]{var1, var2});
      }
   }
}
