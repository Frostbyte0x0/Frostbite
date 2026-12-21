package org.exodusstudio.frostbite.neoforge.client;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.client.gui.WeavingScreen;
import org.exodusstudio.frostbite.client.gui.scribing.ContractTableScreen;
import org.exodusstudio.frostbite.client.overlays.*;
import org.exodusstudio.frostbite.common.event.ClientBusEvents;
import org.exodusstudio.frostbite.common.event.ClientEvents;
import org.exodusstudio.frostbite.common.particle.*;
import org.exodusstudio.frostbite.common.registry.KeyMappingRegistry;
import org.exodusstudio.frostbite.common.registry.MenuTypeRegistry;
import org.exodusstudio.frostbite.common.registry.ParticleRegistry;

@EventBusSubscriber(modid = Frostbite.MOD_ID, value = Dist.CLIENT)
public class FrostbiteNeoForgeClient {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ClientBusEvents.init();
        });
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerRenderers(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.BLOCK_ENTITY_TYPE)) {
            ClientBusEvents.registerRenderers();
        }
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        ClientBusEvents.registerLayers(event::registerLayerDefinition);
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(KeyMappingRegistry.CODEX);
        event.register(KeyMappingRegistry.PARRY);
        event.registerCategory(KeyMappingRegistry.FROSTBITE);
    }

    @SubscribeEvent
    public static void registerOverlayEvent(RegisterHudLayersEvent event) {
        event.registerAboveAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "thermometer_overlay"),
                ThermometerOverlay::render);
        event.registerAboveAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "fire_overlay"),
                FireOverlay::render);
        event.registerAboveAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "combo_overlay"),
                ComboOverlay::render);
//        event.registerAboveAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "gun_overlay"),
//                GunOverlay::render);
        event.registerAboveAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "rage_overlay"),
                RageOverlay::render);
        event.registerAboveAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lining_bar"),
                LiningBarOverlay::render);
        event.registerBelowAll(Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "thermal_lens_overlay"),
                ThermalLensOverlay::render);
    }

    @SubscribeEvent
    public static void comboCharge(RenderHudLayerEvent.Post event) {
        if (event.getName().equals(Identifier.withDefaultNamespace("hotbar"))) {
            ClientEvents.comboCharge(event.getGuiGraphics());
        }
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterEvent event) {
        event.register(ClientRegistries.PARTICLE_PROVIDER, helper -> {
            registerSpriteSet(helper, ParticleRegistry.WHIRLPOOL_PARTICLE.get(), WhirlpoolParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.SHOCKWAVE_PARTICLE.get(), ShockwaveParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.CONFETTI_PARTICLE.get(), ConfettiParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.EXPANDING_CIRCLE_PARTICLE.get(), ExpandingCircleParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.BUTTERFLY_PARTICLE.get(), ButterflyParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.SWIRLING_LEAF_PARTICLE.get(), SwirlingLeafParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.SNOWFLAKE_PARTICLE.get(), SnowflakeParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.ICY_BREATH_PARTICLE.get(), IcyBreathParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.ROAMING_BLIZZARD_PARTICLE.get(), RoamingBlizzardParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.DEBUG_PARTICLE.get(), DebugParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.HEAL_PARTICLE.get(), HealParticle.Provider::new);
            registerSpriteSet(helper, ParticleRegistry.AMBIENT_SNOW_PARTICLE.get(), AmbientSnowParticle.Provider::new);
            registerSpecial(helper, ParticleRegistry.DAMAGE_PARTICLE.get(), new DamageParticle.Provider());
            registerSpriteSet(helper, ParticleRegistry.SLASH_PARTICLE.get(), SlashParticle.Provider::new);
        });
    }

    @SubscribeEvent
    public static void registerParticleGroups(RegisterParticleGroupsEvent event) {
        event.register(DamageParticle.RENDER_TYPE, TextParticleGroup::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterEvent event) {
        event.register(ClientRegistries.MENU_SCREEN, helper -> {
            registerScreen(helper, MenuTypeRegistry.WEAVING_MENU.get(), WeavingScreen::new);
            registerScreen(helper, MenuTypeRegistry.CONTRACT_TABLE_MENU.get(), ContractTableScreen::new);
        });
    }

    private static <T extends ParticleOptions> void registerSpriteSet(RegisterEvent.RegisterHelper<ParticleProvider<?>> helper, ParticleType<T> type, ParticleResources.SpriteParticleRegistration<T> registration) {
        helper.register(BuiltInRegistries.PARTICLE_TYPE.getKey(type), ParticleResources.instantiateSpriteParticleRegistration(type, registration));
    }

    private static <T extends ParticleOptions> void registerSpecial(RegisterEvent.RegisterHelper<ParticleProvider<?>> helper, ParticleType<T> type, ParticleProvider<T> provider) {
        helper.register(BuiltInRegistries.PARTICLE_TYPE.getKey(type), provider);
    }

    private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void registerScreen(RegisterEvent.RegisterHelper<MenuScreens.ScreenConstructor<?, ?>> helper, MenuType<? extends M> type, MenuScreens.ScreenConstructor<M, U> constructor) {
        helper.register(BuiltInRegistries.MENU.getKey(type), constructor);
    }
}
