package org.exodusstudio.frostbite.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.HangingSignEditScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.exodusstudio.frostbite.Frostbite;

public class FrostbiteHangingSignEditScreen extends HangingSignEditScreen {
    private final Identifier texture =
            Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "textures/gui/hanging_signs/" + this.woodType.name() + ".png");

    public FrostbiteHangingSignEditScreen(SignBlockEntity sign, SignTextSlot slot, boolean shouldFilter) {
        super(sign, slot, shouldFilter);
    }

    @Override
    protected void extractSignBackground(final GuiGraphicsExtractor graphics) {
        graphics.pose().scale(4.5F, 4.5F);
        graphics.blit(GuiPipeline.TEXTURED, this.texture, -8, -16, 0.0F, 0.0F, 16, 16, 16, 16);
    }
}
