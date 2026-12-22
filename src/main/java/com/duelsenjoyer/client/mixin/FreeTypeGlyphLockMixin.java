package com.duelsenjoyer.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.font.TrueTypeGlyphProvider;
import com.mojang.blaze3d.font.UnbakedGlyph;
import net.minecraft.client.gui.font.providers.FreeTypeUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TrueTypeGlyphProvider.class)
public abstract class FreeTypeGlyphLockMixin {
   @WrapMethod(method = "loadGlyph")
   private UnbakedGlyph duelsenjoyer$lockedLoad(int var1, FT_Face var2, int var3, Operation<UnbakedGlyph> var4) {
      synchronized (FreeTypeUtil.LIBRARY_LOCK) {
         return (UnbakedGlyph)var4.call(new Object[]{var1, var2, var3});
      }
   }
}
