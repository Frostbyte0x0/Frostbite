package org.exodusstudio.frostbite.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.PlainSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.exodusstudio.frostbite.Frostbite;

public class FrostbiteEditSignScreen extends SignEditScreen {
    private final int displayedHeight;
    private final Identifier texture =
            Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "textures/gui/signs/" + this.woodType.name() + ".png");

    public FrostbiteEditSignScreen(SignBlockEntity sign, SignTextSlot slot, boolean shouldFilter) {
        super(sign, slot, shouldFilter);
        boolean isWallSign = PlainSignBlock.getAttachmentPoint(sign.getBlockState()) == PlainSignBlock.Attachment.WALL;
        this.displayedHeight = isWallSign ? 12 : 26;
    }

    @Override
    protected void extractSignBackground(final GuiGraphicsExtractor graphics) {
        graphics.pose().scale(3.9F, 3.9F);
        graphics.blit(GuiPipeline.TEXTURED, this.texture, -12, -13, 0.0F, 0.0F, 24, this.displayedHeight, 24, 26);
    }
}
