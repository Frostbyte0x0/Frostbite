package org.exodusstudio.frostbite.common.event;

import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.monster.creeper.CreeperModel;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.Identifier;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.client.overlays.FlashbangOverlay;
import org.exodusstudio.frostbite.common.block.renderers.*;
import org.exodusstudio.frostbite.common.entity.client.layers.ModModelLayers;
import org.exodusstudio.frostbite.common.entity.client.models.*;
import org.exodusstudio.frostbite.common.entity.client.renderers.*;
import org.exodusstudio.frostbite.common.entity.client.states.StateRenderState;
import org.exodusstudio.frostbite.common.entity.custom.helper.StateMonsterEntity;
import org.exodusstudio.frostbite.common.registry.BlockEntityRegistry;
import org.exodusstudio.frostbite.common.registry.EntityRegistry;

import java.lang.reflect.InvocationTargetException;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class ClientBusEvents {
    public static void init() {
        ClientEvents.init();
        FlashbangOverlay.init();
    }

    public static void registerRenderers() {
        EntityRendererRegistry.register(EntityRegistry.WOOLLY_SHEEP, WoollySheepRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.WHIRLPOOL, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.HAILCOIL, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.LAST_STAND, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ICE_BLOCK, FallingBlockRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ICE_SPIKE, IceSpikeRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.EXPLODING_SNOWBALL_PROJECTILE_ENTITY, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.BLUE_HARDENED_SNOWBALL_PROJECTILE_ENTITY, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.HARDENED_SNOWBALL_PROJECTILE_ENTITY, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.PACKED_HARDENED_SNOWBALL_PROJECTILE_ENTITY, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.IMPACT_PELLET, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.IMPACT_ZONE, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.LEVITATING_JELLYFISH, LevitatingJellyfishRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.FERAL_WOLF, FeralWolfRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.FROZEN_REMNANTS, FrozenRemnantsRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.WIND_CIRCLE, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.HEALING_CIRCLE, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.BOAR, BoarRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ROAMING_BLIZZARD, GenericEntityRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ICED_SKELETON, IcedSkeletonRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ICED_ZOMBIE, IcedZombieRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ICED_CREEPER, IcedCreeperRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.FROZEN_ARROW, FrozenArrowRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.SPECTER, SpecterRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.REVENANT, RevenantRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.BANDIT, BanditRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.TORCH, TorchRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.FIRE_SLICE, FireSliceRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.TANUKI, TanukiRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.HEALER_ELF, c -> new ElfRenderer(c, new HealerElfModel(c.bakeLayer(ModModelLayers.HEALER_ELF)), 0.45f, "healer_elf"));
        EntityRendererRegistry.register(EntityRegistry.CASTER_ELF, c -> new ElfRenderer(c, new CasterElfModel(c.bakeLayer(ModModelLayers.CASTER_ELF)), 0.45f, "caster_elf"));
        EntityRendererRegistry.register(EntityRegistry.SUMMONER_ELF, c -> new ElfRenderer(c, new SummonerElfModel(c.bakeLayer(ModModelLayers.SUMMONER_ELF)), 0.45f, "summoner_elf"));
        EntityRendererRegistry.register(EntityRegistry.BOREAL_BEAR, BorealBearRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.MONK, MonkRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.BIG_LEVITATING_JELLYFISH, BigLevitatingJellyfishRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.SHAMAN, ShamanRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ETHEREAL_SWORD, EtherealSwordRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ETHEREAL_HANDS, EtherealHandsRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.ETHEREAL_HAMMER, EtherealHammerRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.GUARD, renderer(GuardModel.class, "guard", ModModelLayers.GUARD));
        EntityRendererRegistry.register(EntityRegistry.CHIEF_GUARD, renderer(ChiefGuardModel.class, "chief_guard", ModModelLayers.CHIEF_GUARD));
        EntityRendererRegistry.register(EntityRegistry.HEAVY_GUARD, renderer(HeavyGuardModel.class, "heavy_guard", ModModelLayers.HEAVY_GUARD));
        EntityRendererRegistry.register(EntityRegistry.RANGED_GUARD, RangedGuardRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.PLAYER_ILLUSION, PlayerIllusionRenderer::new);
        EntityRendererRegistry.register(EntityRegistry.CURSE_BALL, CurseBallRenderer::new);

        BlockEntityRendererRegistry.register(BlockEntityRegistry.LODESTAR.get(), LodestarRenderer::new);
        BlockEntityRendererRegistry.register(BlockEntityRegistry.RUNE.get(), RuneRenderer::new);
        BlockEntityRendererRegistry.register(BlockEntityRegistry.FROSTBITE_SHELF.get(), FrostbiteShelfRenderer::new);
        BlockEntityRendererRegistry.register(BlockEntityRegistry.FROSTBITE_SIGN.get(), FrostbiteStandingSignRenderer::new);
        BlockEntityRendererRegistry.register(BlockEntityRegistry.FROSTBITE_HANGING_SIGN.get(), FrostbiteHangingSignRenderer::new);
    }

    public static EntityRendererProvider<StateMonsterEntity> renderer(
            Class<? extends HumanoidModel<? extends StateRenderState>> clazz,
            String name,
            ModelLayerLocation modelLayer
    ) {
        return c -> {
            try {
                return new StateMonsterRenderer<>(c, clazz.getConstructor(ModelPart.class).newInstance(c.bakeLayer(modelLayer)), 0.45f,
                        Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "textures/entity/" + name + "/" + name + ".png"));
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        };
    }

    public static void registerLayers(BiConsumer<ModelLayerLocation, Supplier<LayerDefinition>> registrar) {
        registrar.accept(ModModelLayers.ICE_SPIKE, IceSpikeModel::createBodyLayer);
        registrar.accept(ModModelLayers.WOOLLY_SHEEP, WoollySheepModel::createBodyLayer);
        registrar.accept(ModModelLayers.CURSE_BALL, CurseBallModel::createBodyLayer);
        registrar.accept(ModModelLayers.WOOLLY_SHEEP_FUR, WoollySheepFurModel::createFurLayer);
        registrar.accept(ModModelLayers.HEAVY_GUARD, HeavyGuardModel::createBodyLayer);
        registrar.accept(ModModelLayers.RANGED_GUARD, RangedGuardModel::createBodyLayer);
        registrar.accept(ModModelLayers.WOOLLY_SHEEP_BABY, () -> WoollySheepModel.createBodyLayer().apply(WoollySheepModel.BABY_TRANSFORMER));
        registrar.accept(ModModelLayers.WOOLLY_SHEEP_BABY_FUR, () -> WoollySheepFurModel.createFurLayer().apply(WoollySheepModel.BABY_TRANSFORMER));
        registrar.accept(ModModelLayers.GUARD, GuardModel::createBodyLayer);
        registrar.accept(ModModelLayers.CHIEF_GUARD, ChiefGuardModel::createBodyLayer);
        registrar.accept(ModModelLayers.ETHEREAL_HAMMER, EtherealHammerModel::createBodyLayer);
        registrar.accept(ModModelLayers.ETHEREAL_HANDS, EtherealHandsModel::createBodyLayer);
        registrar.accept(ModModelLayers.ETHEREAL_SWORD, EtherealSwordModel::createBodyLayer);
        registrar.accept(ModModelLayers.LEVITATING_JELLYFISH, LevitatingJellyfishModel::createBodyLayer);
        registrar.accept(ModModelLayers.SHAMAN, ShamanModel::createBodyLayer);
        registrar.accept(ModModelLayers.BIG_LEVITATING_JELLYFISH, BigLevitatingJellyfishModel::createBodyLayer);
        registrar.accept(ModModelLayers.FROZEN_REMNANTS, FrozenRemnantsModel::createBodyLayer);
        registrar.accept(ModModelLayers.FERAL_WOLF, FeralWolfModel::createBodyLayer);
        registrar.accept(ModModelLayers.BOAR, BoarModel::createBodyLayer);
        registrar.accept(ModModelLayers.MONK, MonkModel::createBodyLayer);
        registrar.accept(ModModelLayers.BOREAL_BEAR, BorealBearModel::createBodyLayer);
        registrar.accept(ModModelLayers.LODESTAR_CAGE, LodestarRenderer::createCageLayer);
        registrar.accept(ModModelLayers.SUMMONER_ELF, SummonerElfModel::createBodyLayer);
        registrar.accept(ModModelLayers.CASTER_ELF, CasterElfModel::createBodyLayer);
        registrar.accept(ModModelLayers.HEALER_ELF, HealerElfModel::createBodyLayer);
        registrar.accept(ModModelLayers.TANUKI, TanukiModel::createBodyLayer);
        registrar.accept(ModModelLayers.FIRE_SLICE, FireSliceModel::createBodyLayer);
        registrar.accept(ModModelLayers.TORCH, TorchModel::createBodyLayer);
        registrar.accept(ModModelLayers.BANDIT, BanditModel::createBodyLayer);
        registrar.accept(ModModelLayers.REVENANT, RevenantModel::createBodyLayer);
        registrar.accept(ModModelLayers.LODESTAR_EYE, LodestarRenderer::createEyeLayer);
        registrar.accept(ModModelLayers.LODESTAR_SHELL, LodestarRenderer::createShellLayer);
        registrar.accept(ModModelLayers.ICED_CREEPER, () -> CreeperModel.createBodyLayer(CubeDeformation.NONE));
        registrar.accept(ModModelLayers.ICED_ZOMBIE,
                () -> LayerDefinition.create(ZombieModel.createMesh(CubeDeformation.NONE, 0), 64, 64));
        registrar.accept(ModModelLayers.ICED_SKELETON, SkeletonModel::createBodyLayer);
        registrar.accept(ModModelLayers.SPECTER, SpecterModel::createBodyLayer);
    }
}
