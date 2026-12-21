package org.exodusstudio.frostbite.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import org.exodusstudio.frostbite.common.registry.AttachmentRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractRecipeBookScreen<InventoryMenu> {
    @Unique
    InventoryScreen frostbite$screen = (InventoryScreen) ((Object) this);
    @Unique
    CycleButton<Boolean> frostbite$cycleButton;

    public InventoryScreenMixin(InventoryMenu menu, RecipeBookComponent<?> recipeBookComponent, Inventory inventory, Component title) {
        super(menu, recipeBookComponent, inventory, title);
    }

    @Override
    protected void init() {
        if (!frostbite$setScreen()) {
            frostbite$refreshButton();
            frostbite$screen.addRenderableWidget(frostbite$cycleButton);
        }
        super.init();
    }

    @Inject(at = @At("HEAD"), method = "extractBackground")
    private void render(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        frostbite$cycleButton.setX(frostbite$screen.leftPos + 76);
        frostbite$cycleButton.setY(frostbite$screen.topPos + 44);
    }

    @Unique
    private boolean frostbite$setScreen() {
        frostbite$screen = (InventoryScreen) ((Object) this);
        return frostbite$screen == null;
    }

    @Unique
    private void frostbite$refreshButton() {
        frostbite$cycleButton = CycleButton
                .booleanBuilder(Component.literal("A"), Component.literal("L"), !Minecraft.getInstance().player.getData(AttachmentRegistry.SHOW_LINING))
                .displayOnlyValue()
                .create(frostbite$screen.leftPos + 468, frostbite$screen.topPos + 208, 16, 16,
                        Component.literal("A"), (button, bool) -> Minecraft.getInstance().player.setData(AttachmentRegistry.SHOW_LINING, !bool));
    }
}
