package com.duelsenjoyer.client.module.social;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

public enum MentionSound {
   Client,
   Pling,
   Bell,
   Chime,
   Xylophone,
   Bit,
   Hat,
   Orb,
   Amethyst,
   Crit,
   Strong,
   Firework,
   Levelup,
   None;

   public void play(String var1, float var2, float var3) {
      switch (this) {
         case Client:
            ChatSoundHelper.a(var1, var2, var3);
         case None:
            break;
         default:
            ChatSoundHelper.a(this.vanilla(), var2, var3);
      }
   }

   private SoundEvent vanilla() {
      return switch (this) {
         case Pling -> (SoundEvent)SoundEvents.NOTE_BLOCK_PLING.value();
         case Bell -> (SoundEvent)SoundEvents.NOTE_BLOCK_BELL.value();
         case Chime -> (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value();
         case Xylophone -> (SoundEvent)SoundEvents.NOTE_BLOCK_XYLOPHONE.value();
         case Bit -> (SoundEvent)SoundEvents.NOTE_BLOCK_BIT.value();
         case Hat -> (SoundEvent)SoundEvents.NOTE_BLOCK_HAT.value();
         case Orb -> SoundEvents.EXPERIENCE_ORB_PICKUP;
         case Amethyst -> SoundEvents.AMETHYST_BLOCK_CHIME;
         case Crit -> SoundEvents.PLAYER_ATTACK_CRIT;
         case Strong -> SoundEvents.PLAYER_ATTACK_STRONG;
         case Firework -> SoundEvents.FIREWORK_ROCKET_BLAST;
         case Levelup -> SoundEvents.PLAYER_LEVELUP;
         default -> null;
      };
   }
}
