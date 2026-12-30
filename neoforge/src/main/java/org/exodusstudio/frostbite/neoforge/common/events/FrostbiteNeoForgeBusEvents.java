package org.exodusstudio.frostbite.neoforge.common.events;

import net.minecraft.core.Holder;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.registry.AttributeRegistry;
import org.exodusstudio.frostbite.neoforge.datagen.ModLootTableSubProvider;
import org.exodusstudio.frostbite.neoforge.datagen.ModModelProvider;
import org.exodusstudio.frostbite.neoforge.datagen.ModRecipeProvider;

@EventBusSubscriber(modid = Frostbite.MOD_ID)
public class FrostbiteNeoForgeBusEvents {
    @SubscribeEvent
    public static void modifyAttributes(EntityAttributeModificationEvent event) {
        for (Holder<Attribute> holder : AttributeRegistry.ATTRIBUTES.getEntries())
            event.add(EntityTypes.PLAYER, holder);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModModelProvider::new);
    }

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeProvider::new);
        event.lootTable(new LootTableProvider.SubProviderEntry(
                ModLootTableSubProvider::new,
                LootContextParamSets.BLOCK
        ));
    }
}
