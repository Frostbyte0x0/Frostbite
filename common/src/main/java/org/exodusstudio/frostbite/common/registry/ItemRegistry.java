package org.exodusstudio.frostbite.common.registry;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.component.DeathProtection;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.exodusstudio.frostbite.common.item.BottleItem;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredItem;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.component.*;
import org.exodusstudio.frostbite.common.contracts.ContractAttributes;
import org.exodusstudio.frostbite.common.contracts.ContractRank;
import org.exodusstudio.frostbite.common.item.*;
import org.exodusstudio.frostbite.common.item.armour.ArmourSets;
import org.exodusstudio.frostbite.common.item.contract.ContractFragmentItem;
import org.exodusstudio.frostbite.common.item.contract.ContractItem;
import org.exodusstudio.frostbite.common.item.contract.PartialContractItem;
import org.exodusstudio.frostbite.common.item.lining.LiningItem;
import org.exodusstudio.frostbite.common.item.lining.LiningMaterials;
import org.exodusstudio.frostbite.common.item.weapons.GaleFanItem;
import org.exodusstudio.frostbite.common.item.weapons.HuntersCatalyst;
import org.exodusstudio.frostbite.common.item.weapons.ShamanStaffItem;
import org.exodusstudio.frostbite.common.item.weapons.elf.ModeWeapon;
import org.exodusstudio.frostbite.common.item.weapons.elf.CastingStaffItem;
import org.exodusstudio.frostbite.common.item.weapons.elf.HealingStaffItem;
import org.exodusstudio.frostbite.common.item.weapons.elf.SummoningStaffItem;
import org.exodusstudio.frostbite.common.item.weapons.goat.Boltsplitter;
import org.exodusstudio.frostbite.common.item.weapons.goat.DaggersItem;
import org.exodusstudio.frostbite.common.item.weapons.goat.NaginataItem;
import org.exodusstudio.frostbite.common.util.CustomArmorMaterials;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Frostbite.MOD_ID);

    public static final DeferredItem<Item> CRYSTALLITE = ITEMS.register("crystallite",
            (id) -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> CRYSTALLITE_SWORD = ITEMS.register("crystallite_sword",
            (id) -> new Item(new Item.Properties()
                    .sword(ToolMaterial.NETHERITE, 3.0F, -2.4F)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CRYSTALLITE_PICKAXE = ITEMS.register("crystallite_pickaxe",
            (id) -> new Item(new Item.Properties()
                    .pickaxe(ToolMaterial.NETHERITE, 1.0F, -2.8F)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CRYSTALLITE_AXE = ITEMS.register("crystallite_axe",
            (id) -> new Item(new Item.Properties()
                    .axe(ToolMaterial.NETHERITE, 5.0F, -3.0F)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CRYSTALLITE_SHOVEL = ITEMS.register("crystallite_shovel",
            (id) -> new Item(new Item.Properties()
                    .shovel(ToolMaterial.NETHERITE, 1.5F, -3.0F)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CRYSTALLITE_HOE = ITEMS.register("crystallite_hoe",
            (id) -> new Item(new Item.Properties()
                    .hoe(ToolMaterial.NETHERITE, -4.0F, 0.0F)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CRYSTALLITE_SPEAR = ITEMS.register("crystallite_spear",
            (id) -> new Item(new Item.Properties()
                    .spear(ToolMaterial.NETHERITE, 1.15F, 1.2F, 0.4F, 2.5F, 9.0F, 5.5F, 5.1F, 8.75F, 4.6F)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> EXPLODING_SNOWBALL = ITEMS.register("exploding_snowball",
            (id) -> new ExplodingSnowballItem(new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HARDENED_SNOWBALL = ITEMS.register("hardened_snowball",
            (id) -> new HardenedSnowballItem(new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> PACKED_HARDENED_SNOWBALL = ITEMS.register("packed_hardened_snowball",
            (id) -> new PackedHardenedSnowballItem(new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BLUE_HARDENED_SNOWBALL = ITEMS.register("blue_hardened_snowball",
            (id) -> new BlueHardenedSnowballItem(new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> WOOL_LINING_HELMET = ITEMS.register("wool_lining_helmet",
            (id) -> new LiningItem(LiningMaterials.WOOL, ArmorType.HELMET,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> WOOL_LINING_CHESTPLATE = ITEMS.register("wool_lining_chestplate",
            (id) -> new LiningItem(LiningMaterials.WOOL, ArmorType.CHESTPLATE,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> WOOL_LINING_LEGGINGS = ITEMS.register("wool_lining_leggings",
            (id) -> new LiningItem(LiningMaterials.WOOL, ArmorType.LEGGINGS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> WOOL_LINING_BOOTS = ITEMS.register("wool_lining_boots",
            (id) -> new LiningItem(LiningMaterials.WOOL, ArmorType.BOOTS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> WOOLLY_WOOL_LINING_HELMET = ITEMS.register("woolly_wool_lining_helmet",
            (id) -> new LiningItem(LiningMaterials.WOOLLY_WOOL, ArmorType.HELMET,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> WOOLLY_WOOL_LINING_CHESTPLATE = ITEMS.register("woolly_wool_lining_chestplate",
            (id) -> new LiningItem(LiningMaterials.WOOLLY_WOOL, ArmorType.CHESTPLATE,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> WOOLLY_WOOL_LINING_LEGGINGS = ITEMS.register("woolly_wool_lining_leggings",
            (id) -> new LiningItem(LiningMaterials.WOOLLY_WOOL, ArmorType.LEGGINGS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> WOOLLY_WOOL_LINING_BOOTS = ITEMS.register("woolly_wool_lining_boots",
            (id) -> new LiningItem(LiningMaterials.WOOLLY_WOOL, ArmorType.BOOTS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> FROZEN_FUR_LINING_HELMET = ITEMS.register("frozen_fur_lining_helmet",
            (id) -> new LiningItem(LiningMaterials.FROZEN_FUR, ArmorType.HELMET,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_FUR_LINING_CHESTPLATE = ITEMS.register("frozen_fur_lining_chestplate",
            (id) -> new LiningItem(LiningMaterials.FROZEN_FUR, ArmorType.CHESTPLATE,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_FUR_LINING_LEGGINGS = ITEMS.register("frozen_fur_lining_leggings",
            (id) -> new LiningItem(LiningMaterials.FROZEN_FUR, ArmorType.LEGGINGS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_FUR_LINING_BOOTS = ITEMS.register("frozen_fur_lining_boots",
            (id) -> new LiningItem(LiningMaterials.FROZEN_FUR, ArmorType.BOOTS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> INSULATED_CLOTH_LINING_HELMET = ITEMS.register("insulated_cloth_lining_helmet",
            (id) -> new LiningItem(LiningMaterials.INSULATED_CLOTH, ArmorType.HELMET,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> INSULATED_CLOTH_LINING_CHESTPLATE = ITEMS.register("insulated_cloth_lining_chestplate",
            (id) -> new LiningItem(LiningMaterials.INSULATED_CLOTH, ArmorType.CHESTPLATE,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> INSULATED_CLOTH_LINING_LEGGINGS = ITEMS.register("insulated_cloth_lining_leggings",
            (id) -> new LiningItem(LiningMaterials.INSULATED_CLOTH, ArmorType.LEGGINGS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> INSULATED_CLOTH_LINING_BOOTS = ITEMS.register("insulated_cloth_lining_boots",
            (id) -> new LiningItem(LiningMaterials.INSULATED_CLOTH, ArmorType.BOOTS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> HEATED_COATING_LINING_HELMET = ITEMS.register("heated_coating_lining_helmet",
            (id) -> new LiningItem(LiningMaterials.HEATED_COATING, ArmorType.HELMET,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HEATED_COATING_LINING_CHESTPLATE = ITEMS.register("heated_coating_lining_chestplate",
            (id) -> new LiningItem(LiningMaterials.HEATED_COATING, ArmorType.CHESTPLATE,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HEATED_COATING_LINING_LEGGINGS = ITEMS.register("heated_coating_lining_leggings",
            (id) -> new LiningItem(LiningMaterials.HEATED_COATING, ArmorType.LEGGINGS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HEATED_COATING_LINING_BOOTS = ITEMS.register("heated_coating_lining_boots",
            (id) -> new LiningItem(LiningMaterials.HEATED_COATING, ArmorType.BOOTS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> FROZEN_PLATING_LINING_HELMET = ITEMS.register("frozen_plating_lining_helmet",
            (id) -> new LiningItem(LiningMaterials.FROZEN_PLATING, ArmorType.HELMET,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_PLATING_LINING_CHESTPLATE = ITEMS.register("frozen_plating_lining_chestplate",
            (id) -> new LiningItem(LiningMaterials.FROZEN_PLATING, ArmorType.CHESTPLATE,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_PLATING_LINING_LEGGINGS = ITEMS.register("frozen_plating_lining_leggings",
            (id) -> new LiningItem(LiningMaterials.FROZEN_PLATING, ArmorType.LEGGINGS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_PLATING_LINING_BOOTS = ITEMS.register("frozen_plating_lining_boots",
            (id) -> new LiningItem(LiningMaterials.FROZEN_PLATING, ArmorType.BOOTS,
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));


    public static final DeferredItem<Item> MAGIC_DUST =
            ITEMS.register("magic_dust", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CLOAK =
            ITEMS.register("cloak", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CASTING_STAFF_ORB =
            ITEMS.register("casting_staff_orb", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> SUMMONING_STAFF_ORB =
            ITEMS.register("summoning_staff_orb", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HEALING_STAFF_ORB =
            ITEMS.register("healing_staff_orb", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> LAST_STAND =
            ITEMS.register("last_stand", (id) -> new LastStandItem(new Item.Properties()
                    .stacksTo(1)
                    .component(DataComponents.DEATH_PROTECTION, new DeathProtection(
                            List.of(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(EffectRegistry.RAGE, 300, 1))))))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> CONFETTI_POPPER =
            ITEMS.register("confetti_popper", (id) -> new ConfettiPopperItem(new Item.Properties()
                    .stacksTo(1)
                    .durability(10)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> THERMAL_LENS =
            ITEMS.register("thermal_lens", (id) -> new ThermalLensItem(new Item.Properties()
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> ADVANCED_THERMAL_LENS =
            ITEMS.register("advanced_thermal_lens", (id) -> new AdvancedThermalLensItem(new Item.Properties()
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> HELMET_WEAVING_PATTERN =
            ITEMS.register("helmet_weaving_pattern", (id) -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .durability(3)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CHESTPLATE_WEAVING_PATTERN =
            ITEMS.register("chestplate_weaving_pattern", (id) -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .durability(3)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> LEGGINGS_WEAVING_PATTERN =
            ITEMS.register("leggings_weaving_pattern", (id) -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .durability(3)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BOOTS_WEAVING_PATTERN =
            ITEMS.register("boots_weaving_pattern", (id) -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .durability(3)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> JELLY =
            ITEMS.register("jelly", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> INSULATING_JELLY =
            ITEMS.register("insulating_jelly", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> POISONOUS_STRING =
            ITEMS.register("poisonous_string", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> TOXIC_JELLY =
            ITEMS.register("toxic_jelly", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> REBOUND_INGOT =
            ITEMS.register("rebound_ingot", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> BEAR_FUR =
            ITEMS.register("bear_fur", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> STRENGTHENED_BEAR_FUR =
            ITEMS.register("strengthened_bear_fur", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> BOTTLE_OF_WARMTH =
            ITEMS.register("bottle_of_warmth", (id) -> new BottleItem(new Item.Properties()
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .food(FoodRegistry.WARMING_BOTTLE, ConsumableRegistry.WARMTH_BOTTLE)
                    .usingConvertsTo(Items.GLASS_BOTTLE)
                    .stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BOTTLE_OF_HEAT =
            ITEMS.register("bottle_of_heat", (id) -> new BottleItem(new Item.Properties()
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .food(FoodRegistry.WARMING_BOTTLE, ConsumableRegistry.HEAT_BOTTLE)
                    .usingConvertsTo(Items.GLASS_BOTTLE)
                    .stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));


    public static final DeferredItem<Item> DAGGERS =
            ITEMS.register("daggers", (id) -> new DaggersItem(new Item.Properties()
                    .component(DataComponents.MINIMUM_ATTACK_CHARGE, 0f)
                    .attributes(DaggersItem.createAttributes())
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> NAGINATA =
            ITEMS.register("naginata", (id) -> new NaginataItem(new Item.Properties()
                    .component(DataComponents.MINIMUM_ATTACK_CHARGE, 0f)
                    .attributes(NaginataItem.createAttributes())
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BOLTSPLITTER =
            ITEMS.register("boltsplitter", (id) -> new Boltsplitter(new Item.Properties()
                    .component(DataComponents.MINIMUM_ATTACK_CHARGE, 0f)
                    .attributes(Boltsplitter.createAttributes())
                    .component(
                            DataComponents.TOOL,
                            new Tool(
                                    List.of(
                                            Tool.Rule.minesAndDrops(HolderSet.direct(Blocks.COBWEB.builtInRegistryHolder()), 15.0F),
                                            Tool.Rule.overrideSpeed(getRegistrationLookup().getOrThrow(BlockTags.SWORD_INSTANTLY_MINES), Float.MAX_VALUE),
                                            Tool.Rule.overrideSpeed(getRegistrationLookup().getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)
                                    ),
                                    1.0F,
                                    2,
                                    false
                            )
                    )
                    .fireResistant()
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));


    public static final DeferredItem<Item> HUNTERS_CATALYST =
            ITEMS.register("hunters_catalyst", (id) -> new HuntersCatalyst(new Item.Properties()
                    .component(DataComponents.MINIMUM_ATTACK_CHARGE, 0f)
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of("ticks_remaining", 100)))
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> FIRE_POWDER = ITEMS.register("fire_powder", (id) -> new Item(new Item.Properties()
            .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CHARGE_PELLET = ITEMS.register("charge_pellet", (id) -> new Item(new Item.Properties()
            .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> IMPACT_PELLET = ITEMS.register("impact_pellet", (id) -> new Item(new Item.Properties()
            .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FLASH_PELLET = ITEMS.register("flash_pellet", (id) -> new Item(new Item.Properties()
            .setId(ResourceKey.create(Registries.ITEM, id))));


    public static final DeferredItem<Item> CASTING_STAFF =
            ITEMS.register("casting_staff", (id) -> new CastingStaffItem(new Item.Properties()
                    .component(DataComponentTypeRegistry.MODE.get(), new ModeData(CastingStaffItem.MODES[0]))
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of(ModeWeapon.STAFF_USES_KEY, 0)))
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> SUMMONING_STAFF =
            ITEMS.register("summoning_staff", (id) -> new SummoningStaffItem(new Item.Properties()
                    .component(DataComponentTypeRegistry.MODE.get(), new ModeData(SummoningStaffItem.MODES[0]))
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of(ModeWeapon.STAFF_USES_KEY, 0)))
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HEALING_STAFF =
            ITEMS.register("healing_staff", (id) -> new HealingStaffItem(new Item.Properties()
                    .component(DataComponentTypeRegistry.MODE.get(), new ModeData(HealingStaffItem.MODES[0]))
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of(ModeWeapon.STAFF_USES_KEY, 0)))
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> SHAMAN_STAFF =
            ITEMS.register("shaman_staff", (id) -> new ShamanStaffItem(new Item.Properties()
                    .component(DataComponentTypeRegistry.MODE.get(), new ModeData(ShamanStaffItem.MODES[0]))
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of(ModeWeapon.STAFF_USES_KEY, 0)))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> GALE_FAN =
            ITEMS.register("gale_fan", (id) -> new GaleFanItem(new Item.Properties()
                    .component(DataComponentTypeRegistry.MODE.get(), new ModeData("firstAttack"))
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of("ticks_since_start", 0)))
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROSTBITTEN_GEM =
            ITEMS.register("frostbitten_gem", (id) -> new FrostbittenGemItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));


    public static final DeferredItem<Item> STARSEEKING_COMPASS =
            ITEMS.register("starseeking_compass", (id) -> new StarseekingCompass(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> WOOLLY_WOOL =
            ITEMS.register("woolly_wool", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_FUR =
            ITEMS.register("frozen_fur", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> INSULATED_CLOTH =
            ITEMS.register("insulated_cloth", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HEATED_COATING =
            ITEMS.register("heated_coating", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROZEN_PLATING =
            ITEMS.register("frozen_plating", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> FROZEN_ARROW =
            ITEMS.register("frozen_arrow", (id) -> new FrozenArrowItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> EMBERS =
            ITEMS.register("embers", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> MIST_BERRY =
            ITEMS.register("mist_berry", (id) -> new Item(new Item.Properties()
                    .food(FoodRegistry.MIST_BERRY)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> RAW_BOAR_MEAT =
            ITEMS.register("raw_boar_meat", (id) -> new Item(new Item.Properties()
                    .food(FoodRegistry.RAW_BOAR)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> COOKED_BOAR_MEAT =
            ITEMS.register("cooked_boar_meat", (id) -> new Item(new Item.Properties()
                    .food(FoodRegistry.COOKED_BOAR)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HIDE =
            ITEMS.register("hide", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HIDE_SHEET =
            ITEMS.register("hide_sheet", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> HELMET_CUTOUT =
            ITEMS.register("helmet_cutout", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CHESTPLATE_CUTOUT =
            ITEMS.register("chestplate_cutout", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> LEGGINGS_CUTOUT =
            ITEMS.register("leggings_cutout", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BOOTS_CUTOUT =
            ITEMS.register("boots_cutout", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> CHILLI_PEPPER =
            ITEMS.register("chilli_pepper", (id) -> new Item(new Item.Properties()
                    .food(FoodRegistry.CHILLI, ConsumableRegistry.CHILLI)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> SPICY_VEGETABLE_STEW =
            ITEMS.register("spicy_vegetable_stew", (id) -> new SpicyStewItem(new Item.Properties()
                    .food(FoodRegistry.SPICY_VEGETABLE_STEW)
                    .stacksTo(1)
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of("spicyness", 3)))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> SPICY_FISH_SOUP =
            ITEMS.register("spicy_fish_soup", (id) -> new SpicyStewItem(new Item.Properties()
                    .food(FoodRegistry.SPICY_FISH_SOUP)
                    .stacksTo(1)
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of("spicyness", 3)))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> SPICY_MEAT_STEW =
            ITEMS.register("spicy_meat_stew", (id) -> new SpicyStewItem(new Item.Properties()
                    .food(FoodRegistry.SPICY_MEAT_STEW)
                    .stacksTo(1)
                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of("spicyness", 3)))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> FIRE =
            ITEMS.register("fire", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> ICE_SHARD =
            ITEMS.register("ice_shard", (id) -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> PARTIAL_CONTRACT =
            ITEMS.register("partial_contract", (id) -> new PartialContractItem(new Item.Properties()
                    .component(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of(), List.of(), List.of("white"), List.of()))
                    .component(DataComponentTypeRegistry.CONTRACT.get(), ContractData.EMPTY)
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CONTRACT =
            ITEMS.register("contract", (id) -> new ContractItem(new Item.Properties()
                    .component(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of(), List.of(), List.of("white"), List.of()))
                    .component(DataComponentTypeRegistry.CONTRACT.get(), ContractData.EMPTY)
                    .stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final Map<String, DeferredItem<Item>> CONTRACT_FRAGMENTS = ContractAttributes.ATTRIBUTES.values().stream()
            .collect(Collectors.toMap(a -> a.id, a -> {
                        if (a.isScalable()) {
                            return ITEMS.register("contract_fragment_" + a.id, (id) -> new ContractFragmentItem(new Item.Properties()
                                    .component(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of(), List.of(), List.of(ContractRank.fromNum(1).name()), List.of()))
                                    .component(DataComponentTypeRegistry.CONTRACT_ATTRIBUTE.get(), new ContractAttributeData(a))
                                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.contract_fragment").withStyle(ChatFormatting.GRAY))
                                    .component(DataComponentTypeRegistry.MAP_STRING_INT.get(), new MapStringIntData(Map.of("level", 1)))
                                    .stacksTo(1)
                                    .setId(ResourceKey.create(Registries.ITEM, id))));
                        } else {
                            return ITEMS.register("contract_fragment_" + a.id, (id) -> new ContractFragmentItem(new Item.Properties()
                                    .component(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of(), List.of(), List.of(a.getRank().name()), List.of()))
                                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.contract_fragment").withStyle(ChatFormatting.GRAY))
                                    .component(DataComponentTypeRegistry.CONTRACT_ATTRIBUTE.get(), new ContractAttributeData(a))
                                    .stacksTo(1)
                                    .setId(ResourceKey.create(Registries.ITEM, id))));
                        }
                    }));


    public static final DeferredItem<Item> MISTY_SIGN = ITEMS.register("misty_sign",
            (id) -> new StandingAndWallBlockItem(
                    BlockRegistry.MISTY_SIGN.get(),
                    BlockRegistry.MISTY_WALL_SIGN.get(),
                    Direction.DOWN,
                    new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CHARM_SIGN = ITEMS.register("charm_sign",
            (id) -> new StandingAndWallBlockItem(
                    BlockRegistry.CHARM_SIGN.get(),
                    BlockRegistry.CHARM_WALL_SIGN.get(),
                    Direction.DOWN,
                    new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> LAVENDER_SIGN = ITEMS.register("lavender_sign",
            (id) -> new StandingAndWallBlockItem(
                    BlockRegistry.LAVENDER_SIGN.get(),
                    BlockRegistry.LAVENDER_WALL_SIGN.get(),
                    Direction.DOWN,
                    new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> MISTY_HANGING_SIGN = ITEMS.register("misty_hanging_sign",
            (id) -> new HangingSignItem(
                    BlockRegistry.MISTY_HANGING_SIGN.get(),
                    BlockRegistry.MISTY_WALL_HANGING_SIGN.get(),
                    new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CHARM_HANGING_SIGN = ITEMS.register("charm_hanging_sign",
            (id) -> new HangingSignItem(
                    BlockRegistry.CHARM_HANGING_SIGN.get(),
                    BlockRegistry.CHARM_WALL_HANGING_SIGN.get(),
                    new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> LAVENDER_HANGING_SIGN = ITEMS.register("lavender_hanging_sign",
            (id) -> new HangingSignItem(
                    BlockRegistry.LAVENDER_HANGING_SIGN.get(),
                    BlockRegistry.LAVENDER_WALL_HANGING_SIGN.get(),
                    new Item.Properties().stacksTo(16)
                    .setId(ResourceKey.create(Registries.ITEM, id))));


    public static final DeferredItem<Item> CURSED_HELMET = ITEMS.register("cursed_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.HELMET)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.cursed_helmet").withStyle(ChatFormatting.LIGHT_PURPLE))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.CURSED))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CURSED_CHESTPLATE = ITEMS.register("cursed_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.CHESTPLATE)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.cursed_chestplate").withStyle(ChatFormatting.LIGHT_PURPLE))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.CURSED))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CURSED_LEGGINGS = ITEMS.register("cursed_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.LEGGINGS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.cursed_leggings").withStyle(ChatFormatting.LIGHT_PURPLE))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.CURSED))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> CURSED_BOOTS = ITEMS.register("cursed_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.BOOTS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.cursed_boots").withStyle(ChatFormatting.LIGHT_PURPLE))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.CURSED))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> TOXIC_HELMET = ITEMS.register("toxic_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.HELMET)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.toxic_helmet").withStyle(ChatFormatting.GREEN))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.TOXIC))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> TOXIC_CHESTPLATE = ITEMS.register("toxic_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.CHESTPLATE)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.toxic_chestplate").withStyle(ChatFormatting.GREEN))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.TOXIC))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> TOXIC_LEGGINGS = ITEMS.register("toxic_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.LEGGINGS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.toxic_leggings").withStyle(ChatFormatting.GREEN))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.TOXIC))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> TOXIC_BOOTS = ITEMS.register("toxic_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.BOOTS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.toxic_boots").withStyle(ChatFormatting.GREEN))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.TOXIC))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> BEAR_HELMET = ITEMS.register("bear_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.HELMET)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.bear_helmet").withStyle(ChatFormatting.AQUA))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.BEAR))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BEAR_CHESTPLATE = ITEMS.register("bear_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.CHESTPLATE)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.bear_chestplate").withStyle(ChatFormatting.AQUA))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.BEAR))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BEAR_LEGGINGS = ITEMS.register("bear_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.LEGGINGS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.bear_leggings").withStyle(ChatFormatting.AQUA))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.BEAR))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BEAR_BOOTS = ITEMS.register("bear_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.BOOTS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.bear_boots").withStyle(ChatFormatting.AQUA))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.BEAR))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> REBOUND_HELMET = ITEMS.register("rebound_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.HELMET)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.rebound_helmet").withStyle(ChatFormatting.YELLOW))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.REBOUND))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> REBOUND_CHESTPLATE = ITEMS.register("rebound_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.CHESTPLATE)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.rebound_chestplate").withStyle(ChatFormatting.YELLOW))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.REBOUND))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> REBOUND_LEGGINGS = ITEMS.register("rebound_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.LEGGINGS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.rebound_leggings").withStyle(ChatFormatting.YELLOW))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.REBOUND))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> REBOUND_BOOTS = ITEMS.register("rebound_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.BOOTS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.rebound_boots").withStyle(ChatFormatting.YELLOW))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.REBOUND))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> MAGE_HELMET = ITEMS.register("mage_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.HELMET)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.mage_helmet").withStyle(ChatFormatting.RED))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.MAGE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> MAGE_CHESTPLATE = ITEMS.register("mage_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.CHESTPLATE)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.mage_chestplate").withStyle(ChatFormatting.RED))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.MAGE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> MAGE_LEGGINGS = ITEMS.register("mage_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.LEGGINGS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.mage_leggings").withStyle(ChatFormatting.RED))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.MAGE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> MAGE_BOOTS = ITEMS.register("mage_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.BOOTS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.mage_boots").withStyle(ChatFormatting.RED))
                    .component(DataComponentTypeRegistry.ARMOUR_SET.get(), new ArmourSetData(ArmourSets.MAGE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> BLACK_ICE_HELMET = ITEMS.register("black_ice_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.HELMET)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.black_ice_helmet").withStyle(ChatFormatting.DARK_BLUE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BLACK_ICE_CHESTPLATE = ITEMS.register("black_ice_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.CHESTPLATE)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.black_ice_chestplate").withStyle(ChatFormatting.DARK_BLUE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BLACK_ICE_LEGGINGS = ITEMS.register("black_ice_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.LEGGINGS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.black_ice_leggings").withStyle(ChatFormatting.DARK_BLUE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> BLACK_ICE_BOOTS = ITEMS.register("black_ice_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.BOOTS)
                    .component(DataComponents.CUSTOM_NAME, Component.translatable("item.frostbite.black_ice_boots").withStyle(ChatFormatting.DARK_BLUE))
                    .setId(ResourceKey.create(Registries.ITEM, id))));

    public static final DeferredItem<Item> FROSTBITTEN_HELMET = ITEMS.register("frostbitten_helmet",
            (id) -> new Item(new Item.Properties().humanoidArmor(CustomArmorMaterials.FROSTBITTEN, ArmorType.HELMET)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROSTBITTEN_CHESTPLATE = ITEMS.register("frostbitten_chestplate",
            (id) -> new Item(new Item.Properties().humanoidArmor(CustomArmorMaterials.FROSTBITTEN, ArmorType.CHESTPLATE)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROSTBITTEN_LEGGINGS = ITEMS.register("frostbitten_leggings",
            (id) -> new Item(new Item.Properties().humanoidArmor(CustomArmorMaterials.FROSTBITTEN, ArmorType.LEGGINGS)
                    .setId(ResourceKey.create(Registries.ITEM, id))));
    public static final DeferredItem<Item> FROSTBITTEN_BOOTS = ITEMS.register("frostbitten_boots",
            (id) -> new Item(new Item.Properties().humanoidArmor(CustomArmorMaterials.FROSTBITTEN, ArmorType.BOOTS)
                    .setId(ResourceKey.create(Registries.ITEM, id))));

//    public static final Map<String, DeferredItem<Item>> SPAWN_EGGS = EntityRegistry.ENTITY_TYPES.getEntries().stream().map(DeferredHolder::value)
//            .filter(t -> t.create(null, (EntitySpawnReason) null) instanceof LivingEntity)
//            .collect(Collectors.toMap(t -> t.getClass().descriptorString().toLowerCase(), a ->
//                    ITEMS.register("spawn_egg_" + a.getClass().descriptorString().toLowerCase(), i -> new SpawnEggItem(new Item.Properties()
//                    .spawnEgg(a)
//                    .component(DataComponents.CUSTOM_NAME, Component.translatable("spawn_egg_" + a.getClass().descriptorString().toLowerCase()).withStyle(ChatFormatting.WHITE))
//                    .setId(ResourceKey.create(Registries.ITEM, i))))
//                    ));

    public static HolderGetter<Block> getRegistrationLookup() {
        return ((WritableRegistry<Block>) BuiltInRegistries.BLOCK).createRegistrationLookup();
    }
}
