package org.exodusstudio.frostbite.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.exodusstudio.frostbite.client.gui.FrostbiteEditSignScreen;
import org.exodusstudio.frostbite.client.gui.FrostbiteHangingSignEditScreen;
import org.exodusstudio.frostbite.common.block.block_entities.FrostbiteHangingSignBlockEntity;
import org.exodusstudio.frostbite.common.block.block_entities.FrostbiteSignBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
    @Inject(at = @At("HEAD"), method = "openTextEdit", cancellable = true)
    private void renderArmor(SignBlockEntity sign, SignTextSlot slot, CallbackInfo ci) {
        if (sign instanceof FrostbiteHangingSignBlockEntity hangingSign) {
            Minecraft.getInstance().gui.setScreen(new FrostbiteHangingSignEditScreen(
                    hangingSign, slot, Minecraft.getInstance().isTextFilteringEnabled()));
            ci.cancel();
        } else if (sign instanceof FrostbiteSignBlockEntity signBlockEntity) {
            Minecraft.getInstance().gui.setScreen(new FrostbiteEditSignScreen(
                    signBlockEntity, slot, Minecraft.getInstance().isTextFilteringEnabled()));
            ci.cancel();
        }
    }
}